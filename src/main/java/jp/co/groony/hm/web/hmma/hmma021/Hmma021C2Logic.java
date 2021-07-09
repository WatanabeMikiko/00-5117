/**
 * 売上管理
 * 店舗-営業月報 ロジック
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.text.NumberFormat;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.DailyRegistCountDao;
import jp.co.groony.hm.dao.SalesObjectivesMonthlyDao;
import jp.co.groony.hm.dao.SalesReportTenpoDao;
import jp.co.groony.hm.dto.DailyRegistCountDto;
import jp.co.groony.hm.dto.DiscountTicketDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.SalesCreditDto;
import jp.co.groony.hm.dto.SalesObjectivesMonthlyDto;
import jp.co.groony.hm.dto.SalesReportTenpoDto;
import jp.co.groony.hm.dto.SalesTicketDto;
import jp.co.groony.hm.dto.SpecialDiscountDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

/**
 * 店舗-営業月報 ロジック
 *
 * @author abe
 */
public class Hmma021C2Logic extends Hmma021Logic {

	@SuppressWarnings("unused")
	private static Logger clog = Logger.getLogger(Hmma021C2Logic.class);

	private static final float DOC_A4_WIDTH = 595f; // A4用紙 幅
	private static final float DOC_A4_HEIGHT = 842f; // A4用紙 高さ
	private static final float DOC_MARGIN_LEFT = 50f; // Document Margin Left
	private static final float DOC_MARGIN_RIGHT = 50f; // Document Margin Right
	private static final float DOC_MARGIN_TOP = 50f; // Document Margin Top
	private static final float DOC_MARGIN_BOTTOM = 50f; // Document Margin
														// Bottom
	private static final float REPORT_TABLE_WIDTH = 240f; // Table幅
	private static final float HEADER_HEIGTH = 22f; // Header 高さ
	private static final float COVER_TITLE_WIDTH = 500f; // 表紙 テーブル幅
	private static final float TABLE_SPACING_AFTER = 5f; // TABLE後のスペースサイズ
	private static final float TABLE_COLUMN_WIDTH = 245f; // TABLEの折り返し 列幅

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * ゴシック25pt(太字)
	 */
	private Font font_title;
	/**
	 * ゴシック15pt(太字)
	 */
	private Font font_header;
	/**
	 * ゴシック8pt
	 */
	private Font font_gm;
	/**
	 * ゴシック15pt
	 */
	private Font font_g15;
	/**
	 * 明朝15pt
	 */
	private Font font_m15;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 消費税率
	 */
	public ConsumptionTaxRateDao consumptionTaxRateDao;

	/**
	 * 売上目標（月単位）DAO
	 */
	public SalesObjectivesMonthlyDao salesObjectivesMonthlyDao;

	/**
	 * 店舗ごと帳票出力用Dao
	 */
	public SalesReportTenpoDao salesTenpoFormDao;

	/**
	 * 日別登録数（LiveMembers登録数、メール登録数）DAO
	 */
	public DailyRegistCountDao dailyRegistCountDao;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * 店舗 売上目標（月単位）取得(データが存在しない場合はnullを返す)
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 目標日付
	 * @return 目標金額(月単位)
	 */
	public Long getMonthlyProceeds(Integer companyCd, Integer officeCd, Date date) {

		// 月初めの日付を作成
		Timestamp tsDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(date), "HOUR");
		tsDate = GrDate.beginMonth(tsDate);

		// 売上目標(月単位)取得
		SalesObjectivesMonthlyDto salesObjectivesMonthlyDto = this.salesObjectivesMonthlyDao.selectById(companyCd,
				officeCd, tsDate);

		if (null == salesObjectivesMonthlyDto)
			return null;

		return (long) salesObjectivesMonthlyDto.getObjectivesProceeds();
	}



	/**
	 * 2019/10/01 増税対応時間との比べ
	 *
	 * @param 会社コード
	 * @param 目標日付
	 */
	public boolean isOverChangeDate(Integer companyCd, Timestamp currentDate) {
		String taxChangeDateStr = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA021_TAX_CHANGE_DATE);

		try {
			Timestamp taxChangeDate = GrDate.strToTimestamp(taxChangeDateStr, "yyyy-MM-dd HH:mm:sss");

			if ( null == taxChangeDate) {
				return false;
			}
			if ( null == currentDate) {
				return false;
			}

			if (GrDate.compareToTimestamp(currentDate, taxChangeDate) >= 0) {
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			return false;
		}
	}

	/**
	 * 消費税率の取得
	 *
	 * @param 会社コード
	 * @return 消費税率(5%の場合は5)
	 */
	public Float getConsumptionTaxRate(Integer companyCd, Date date) {

		Timestamp tsDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(date), "HOUR");

		Float ctrRate = consumptionTaxRateDao.selectCtrRateByCompanyCdDate(companyCd, tsDate);

		return ctrRate;

	}

	/**
	 * 店舗 総売上（指定期間）取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 総売上金額
	 */
	public Map<String, Long> getTotalSalesRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		return this.salesTenpoFormDao.selectTotalSalesRange(companyCd, officeCd, startTs, endTs);

	}

	/**
	 * 店舗 指名技術売上（指定期間）取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 指名技術売上金額
	 */
	public Long selectNominateSalesRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long nominateSales = this.salesTenpoFormDao.selectNominateSalesRange(companyCd, officeCd, startTs, endTs);

		return nominateSales;
	}

	/**
	 * 店舗 指名料金売上（指定期間）取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 指名技術売上金額
	 */
	public Long selectNominatePriceRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long nominatePrice = this.salesTenpoFormDao.selectNominatePriceRange(companyCd, officeCd, startTs, endTs);

		return nominatePrice;
	}

	/**
	 * 店舗 フリー料金売上（指定期間）取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return フリー技術売上金額
	 */
	public Long selectFreeSalesRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long freePrice = this.salesTenpoFormDao.selectFreeSalesRange(companyCd, officeCd, startTs, endTs);

		return freePrice;
	}

	/**
	 * 店舗 入会金売上（指定期間）取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 入会金売上金額
	 */
	public Long selectEntryPriceRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long entryPrice = this.salesTenpoFormDao.selectEntryPriceRange(companyCd, officeCd, startTs, endTs);

		return entryPrice;
	}

	/**
	 * 店舗 解約料売上（指定期間）取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 解約料売上金額
	 */
	public Long selectCancellationPriceRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long entryPrice = this.salesTenpoFormDao.selectCancellationPriceRange(companyCd, officeCd, startTs, endTs);

		return entryPrice;
	}

	/**
	 * 店舗 店販売上（指定期間）取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 店販売上金額
	 */
	public Long selectStoreSalesRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long storeSales = this.salesTenpoFormDao.selectStoreSalesRange(companyCd, officeCd, startTs, endTs);

		return storeSales;
	}

	/**
	 * 店舗 チケット販売売上（指定期間）取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チケット販売売上金額
	 */
	public Long selectTicketSalesRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long ticketSales = this.salesTenpoFormDao.selectTicketSalesRange(companyCd, officeCd, startTs, endTs);

		return ticketSales;
	}

	/**
	 * 店舗 社販売上（指定期間）取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 社販売上金額
	 */
	public Long selectCompanySalesRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long companySales = this.salesTenpoFormDao.selectCompanySalesRange(companyCd, officeCd, startTs, endTs);

		return companySales;
	}

	/**
	 * 店舗 新規顧客、リピート顧客売上（指定期間）取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return SalesTenpoFormDto
	 */
	public SalesReportTenpoDto getRepeatSalesRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		// 店舗の日別 新規客,リピート客売上
		SalesReportTenpoDto salesTenpoFormDto = this.salesTenpoFormDao.selectRepeatSalesRange(companyCd, officeCd,
				startTs, endTs);

		return salesTenpoFormDto;
	}

	/**
	 * 店舗 新規顧客、女性客売上（指定期間）取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 女性客売上金額
	 */
	public Long selectSexFemaleSalesRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long sexFemaleSales = this.salesTenpoFormDao.selectSexFemaleSalesRange(companyCd, officeCd, startTs, endTs);

		return sexFemaleSales;
	}

	/**
	 * 店舗 新規顧客、男性客売上（指定期間）取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 男性客売上金額
	 */
	public Long selectSexManSalesRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long sexManSales = this.salesTenpoFormDao.selectSexManSalesRange(companyCd, officeCd, startTs, endTs);

		return sexManSales;
	}

	/**
	 * 店舗 新規顧客、不明客売上（指定期間）取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 不明客売上金額
	 */
	public Long selectSexOtherSalesRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long sexOtherSales = this.salesTenpoFormDao.selectSexOtherSalesRange(companyCd, officeCd, startTs, endTs);

		return sexOtherSales;
	}

	/**
	 * 店舗 商品グループごと売上(社販含まず)（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品グループ
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 商品グループごと売上金額
	 */
	public Long selectGroupSalesRange(Integer companyCd, Integer officeCd, String gdsGroup, Timestamp startTs,
			Timestamp endTs) {

		Long groupSales = GrNumeric.convNull(
				this.salesTenpoFormDao.selectGroupSalesRange(companyCd, officeCd, gdsGroup, startTs, endTs), 0L);

		return groupSales;
	}

	/**
	 * 店舗 商品グループごと客数(社販含まず)（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品グループ
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 商品グループごと客数
	 */
	public Long selectGroupCountSalesRange(Integer companyCd, Integer officeCd, String gdsGroup, Timestamp startTs,
			Timestamp endTs) {

		Long groupCount = 0L;
		Map<String, Long> map = this.salesTenpoFormDao.selectSalesMapGroupSalesRange(companyCd, officeCd, gdsGroup, startTs, endTs);
		if (map != null) {
			groupCount = GrNumeric.convNull(map.get("groupsalescnt"), 0L);
			map.clear();
			map = null;
		}

		return groupCount;
	}

	/**
	 * 店舗 部門ごと売上(社販含まず)（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 部門コード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 商品グループごと売上金額
	 */
	public Long selectGroupSectionSalesRange(Integer companyCd, Integer officeCd, Integer sectionCd, Timestamp startTs,
			Timestamp endTs) {

		Long groupSales = this.salesTenpoFormDao.selectGroupSectionSalesRange(companyCd, officeCd, sectionCd, startTs,
				endTs);

		return groupSales;
	}

	/**
	 * 店舗 社販 商品グループごと売上（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @param 商品グループ
	 * @return 社販 商品グループごと売上金額
	 */
	public Long selectGroupCompanySalesRange(Integer companyCd, Integer officeCd, String gdsGroup, Timestamp startTs,
			Timestamp endTs) {

		Long groupSales = this.salesTenpoFormDao.selectGroupCompanySalesRange(companyCd, officeCd, gdsGroup, startTs,
				endTs);

		return groupSales;
	}

	/**
	 * 店舗 チケットごと売上（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チケットごと売上金額
	 */
	public List<Map<String, Object>> selectTicketSalesDetailsDtoList(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs, float consumptionTaxRate, long totalSales) {

		return this.salesTenpoFormDao.selectTicketSalesDetailsDtoList(companyCd, officeCd, startTs, endTs, consumptionTaxRate, totalSales, null, null, 0, 0);

	}

	/**
	 * 店舗 現金売上（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チケットごと売上金額
	 */
	public Long selectSaleProceedsCashRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long saleProceedsCash = this.salesTenpoFormDao.selectSaleProceedsCashRange(companyCd, officeCd, startTs, endTs);

		return saleProceedsCash;
	}

	/**
	 * 店舗 クレジット売上（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return クレジット売上金額
	 */
	public Long selectSaleProceedsCreditRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long saleProceedsCredit = this.salesTenpoFormDao.selectSaleProceedsCreditRange(companyCd, officeCd, startTs,
				endTs);

		return saleProceedsCredit;
	}

	/**
	 * 店舗 非課税商品券売上（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 商品券売上金額
	 */
	public Long selectSaleProceedsTaxfreeRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long saleProceedsTicket = this.salesTenpoFormDao.selectSaleProceedsTaxfreeRange(companyCd, officeCd, startTs,
				endTs);

		return saleProceedsTicket;
	}

	/**
	 * 店舗 商品券売上（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 商品券売上金額
	 */
	public Long selectSaleProceedsTicketRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long saleProceedsTicket = this.salesTenpoFormDao.selectSaleProceedsTicketRange(companyCd, officeCd, startTs,
				endTs);

		return saleProceedsTicket;
	}

	/**
	 * 店舗 売掛金売上（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金売上金額
	 */
	public Long selectSaleProceedsReceivableRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long saleProceedsCredit = this.salesTenpoFormDao.selectSaleProceedsReceivableRange(companyCd, officeCd, startTs,
				endTs);

		return saleProceedsCredit;
	}

	/**
	 * 店舗 売掛金入金額（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金入金額
	 */
	public Long selectReceivablePaymentRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long receivablePayment = this.salesTenpoFormDao.selectReceivablePaymentRange(companyCd, officeCd, startTs,
				endTs);

		return receivablePayment;
	}

	/**
	 * 店舗 売掛金残金（指定日） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 指定日
	 * @return 売掛金残金
	 */
	public Long selectReceivableRemainingDays(Integer companyCd, Integer officeCd, Date date) {

		Timestamp tsDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(date), "HOUR");

		Long receivable = this.salesTenpoFormDao.selectReceivableRemainingDays(companyCd, officeCd, tsDate);

		return receivable;
	}

	/**
	 * 店舗 売掛金種 現金（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 現金
	 */
	public Long selectReceivableCashMonth(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long receivableCash = this.salesTenpoFormDao.selectReceivableMonthCash(companyCd, officeCd, startTs, endTs);

		return receivableCash;
	}

	/**
	 * 店舗 売掛金種 クレジット（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 クレジット
	 */
	public Long selectReceivableCreditMonth(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long receivableCredit = this.salesTenpoFormDao.selectReceivableMonthCredit(companyCd, officeCd, startTs, endTs);

		return receivableCredit;
	}

	/**
	 * 店舗 売掛金種 金券（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 金券
	 */
	public Long selectReceivableTicketMonth(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long receivableTicket = this.salesTenpoFormDao.selectReceivableMonthTicket(companyCd, officeCd, startTs, endTs);

		return receivableTicket;
	}

	/**
	 * 店舗 売掛金種 送金（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 送金
	 */
	public Long selectReceivableRemittanceMonth(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long receivableRemittance = this.salesTenpoFormDao.selectReceivableMonthRemittance(companyCd, officeCd, startTs,
				endTs);

		return receivableRemittance;
	}

	/**
	 * 店舗 売掛金種 振込（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 振込
	 */
	public Long selectReceivableTransferMonth(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long receivableTransfer = this.salesTenpoFormDao.selectReceivableMonthTransfer(companyCd, officeCd, startTs,
				endTs);

		return receivableTransfer;
	}

	/**
	 * 店舗 売掛金種 振替（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 振替
	 */
	public Long selectReceivableChangeMonth(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long receivableChange = this.salesTenpoFormDao.selectReceivableMonthChange(companyCd, officeCd, startTs, endTs);

		return receivableChange;
	}

	/**
	 * 店舗 売掛金種 現金件数（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 現金件数
	 */
	public Long selectTotalCashCountMonth(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long totalCashCount = this.salesTenpoFormDao.selectTotalMonthCashCount(companyCd, officeCd, startTs, endTs);

		return totalCashCount;
	}

	/**
	 * 店舗 売掛金種 クレジット件数（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 クレジット件数
	 */
	public Long selectTotalCreditCountMonth(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long totalCreditCount = this.salesTenpoFormDao.selectTotalMonthCreditCount(companyCd, officeCd, startTs, endTs);

		return totalCreditCount;
	}

	/**
	 * 店舗 売掛金種 金券件数（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 金券件数
	 */
	public Long selectTotalTicketCountMonth(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long totalTicketCount = this.salesTenpoFormDao.selectTotalMonthTicketCount(companyCd, officeCd, startTs, endTs);

		return totalTicketCount;
	}

	/**
	 * 店舗 売掛金種 送金件数（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 送金件数
	 */
	public Long selectTotalRemittanceCountMonth(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long totalRemittanceCount = this.salesTenpoFormDao.selectTotalMonthRemittanceCount(companyCd, officeCd, startTs,
				endTs);

		return totalRemittanceCount;
	}

	/**
	 * 店舗 売掛金種 振込件数（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 振込件数
	 */
	public Long selectTotalTransferCountMonth(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long totalTransferCount = this.salesTenpoFormDao.selectTotalMonthTransferCount(companyCd, officeCd, startTs,
				endTs);

		return totalTransferCount;
	}

	/**
	 * 店舗 売掛金種 振替件数（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 振替件数
	 */
	public Long selectTotalChangeCountMonth(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long totalChangeCount = this.salesTenpoFormDao.selectTotalMonthChangeCount(companyCd, officeCd, startTs, endTs);

		return totalChangeCount;
	}

	/**
	 * 店舗 コースチケット名取得(未利用分が存在する販売済みチケット) 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return コースチケット名 他
	 */
	public List<GoodsDto> selectCourseTicketsNameRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		List<GoodsDto> goodsDtoList = this.salesTenpoFormDao.selectCourseTicketsNameRange(companyCd, officeCd, startTs,
				endTs);

		return goodsDtoList;
	}

	/**
	 * 店舗 コースチケット利用件数（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return コースチケット利用件数
	 */
	public Long selectCouseUsedCountRange(Integer companyCd, Integer officeCd, String goodsId, Timestamp startTs,
			Timestamp endTs) {

		Long usedCount = this.salesTenpoFormDao.selectCouseUsedCountRange(companyCd, officeCd, null, startTs, endTs);

		return usedCount;
	}

	/**
	 * 店舗 コースチケット利用額（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return コースチケット利用額
	 */
	public Long selectCouseUsedSalesRange(Integer companyCd, Integer officeCd, String goodsId, Timestamp startTs,
			Timestamp endTs) {

		Long saleProceeds = this.salesTenpoFormDao.selectCouseUsedSalesRange(companyCd, officeCd, goodsId, startTs,
				endTs);

		return saleProceeds;
	}

	/**
	 * 店舗 コースチケット残高（日単位） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return コースチケット残高
	 */
	public Long selectCouseRemainingDays(Integer companyCd, Integer officeCd, Date date, String goodsId) {

		Timestamp tsDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(date), "HOUR");

		Long saleProceeds = this.salesTenpoFormDao.selectCouseRemainingDays(companyCd, officeCd, tsDate, goodsId);

		return saleProceeds;
	}

	/**
	 * 店舗 チャージチケット名取得(利用期限が残っているチケット) 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チャージチケット名 他
	 */
	public List<GoodsDto> selectChargeTicketsNameRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		List<GoodsDto> goodsDtoList = this.salesTenpoFormDao.selectChargeTicketsNameRange(companyCd, officeCd, startTs,
				endTs);

		return goodsDtoList;
	}

	/**
	 * 店舗 チャージチケット利用件数（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チャージチケット利用件数
	 */
	public Long selectChargeUsedCountRange(Integer companyCd, Integer officeCd, String goodsId, Timestamp startTs,
			Timestamp endTs) {

		Long usedCount = this.salesTenpoFormDao.selectChargeUsedCountRange(companyCd, officeCd, goodsId, startTs,
				endTs);

		return usedCount;
	}

	/**
	 * 店舗 チャージチケット利用額（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チャージチケット利用額
	 */
	public Long selectChargeUsedSalesRange(Integer companyCd, Integer officeCd, String goodsId, Timestamp startTs,
			Timestamp endTs) {

		Long usedPrice = this.salesTenpoFormDao.selectChargeUsedSalesRange(companyCd, officeCd, goodsId, startTs,
				endTs);

		return usedPrice;
	}

	/**
	 * 店舗 チャージチケット残高（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チャージチケット残高
	 */
	public Long selectChargeRemainingRange(Integer companyCd, Integer officeCd, Timestamp date, String goodsId) {

		Long totalAvailablePrice = this.salesTenpoFormDao.selectChargeRemainingDays(companyCd, officeCd, date, goodsId);
		return totalAvailablePrice;
	}

	/**
	 * 店舗 期限切れコースチケット名(未利用分が存在する販売済みチケット) 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 期限切れコースチケット名 他
	 */
	public List<GoodsDto> selectCourseTimeLimitNameRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		List<GoodsDto> goodsDtoList = this.salesTenpoFormDao.selectCourseTimeLimitNameRange(companyCd, officeCd,
				startTs, endTs);

		return goodsDtoList;
	}

	/**
	 * 店舗 コースチケット期限切れ件数（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return コースチケット期限切れ件数
	 */
	public Long selectCouseTimeLimitCountRange(Integer companyCd, Integer officeCd, String goodsId, Timestamp startTs,
			Timestamp endTs) {

		Long timeLimitCount = this.salesTenpoFormDao.selectCouseTimeLimitCountRange(companyCd, officeCd, goodsId,
				startTs, endTs);

		return timeLimitCount;
	}

	/**
	 * 店舗 コースチケット期限切れ金額（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return コースチケット期限切れ金額
	 */
	public Long selectCouseTimeLimitPriceRange(Integer companyCd, Integer officeCd, String goodsId, Timestamp startTs,
			Timestamp endTs) {

		Long saleProceeds = this.salesTenpoFormDao.selectCouseTimeLimitPriceRange(companyCd, officeCd, goodsId, startTs,
				endTs);

		return saleProceeds;
	}

	/**
	 * 店舗 期限切れチャージチケット名(利用期限が残っているチケット) 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 期限切れチャージチケット名 他
	 */
	public List<GoodsDto> selectChargeTimeLimitNameRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		List<GoodsDto> goodsDtoList = this.salesTenpoFormDao.selectChargeTimeLimitNameRange(companyCd, officeCd,
				startTs, endTs);

		return goodsDtoList;
	}

	/**
	 * 店舗 チャージチケット期限切れ件数（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チャージチケット期限切れ件数
	 */
	public Long selectChargeTimeLimitCountRange(Integer companyCd, Integer officeCd, String goodsId, Timestamp startTs,
			Timestamp endTs) {

		Long timeLimitCount = this.salesTenpoFormDao.selectChargeTimeLimitCountRange(companyCd, officeCd, goodsId,
				startTs, endTs);

		return timeLimitCount;
	}

	/**
	 * 店舗 チャージチケット期限切れ金額（日単位） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チャージチケット期限切れ金額
	 */
	public Long selectChargeTimeLimitPriceRange(Integer companyCd, Integer officeCd, String goodsId, Timestamp startTs,
			Timestamp endTs) {

		Long totalAavailablePrice = this.salesTenpoFormDao.selectChargeTimeLimitPriceRange(companyCd, officeCd, goodsId,
				startTs, endTs);

		return totalAavailablePrice;
	}

	/**
	 * 店舗 一般割引 割引額(合計割引額 + 商品割引額)（日単位） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 一般割引 割引額(合計割引額 + 商品割引額)
	 */
	public Long selectGeneralDiscountPriceRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long discount = this.salesTenpoFormDao.selectGeneralDiscountPriceRange(companyCd, officeCd, startTs, endTs);

		return discount;
	}

	/**
	 * 店舗 一般割引 件数（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 一般割引 件数
	 */
	public Long selectGeneralDiscountCountRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long generalDiscountCount = this.salesTenpoFormDao.selectGeneralDiscountCountRange(companyCd, officeCd, startTs,
				endTs);

		return generalDiscountCount;
	}

	/**
	 * 店舗 POSクーポン割引 割引額(クーポン割引割引額 + 商品クーポン割引額)（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return POSクーポン割引 割引額(クーポン割引割引額 + 商品クーポン割引額)
	 */
	public Long selectPosCouponDiscountPriceRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long discount = this.salesTenpoFormDao.selectPosCouponDiscountPriceRange(companyCd, officeCd, startTs, endTs);

		return discount;
	}

	/**
	 * 店舗 POSクーポン割引 件数（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return POSクーポン割引 件数
	 */
	public Long selectPosCouponDiscountCountRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long couponDiscountCount = this.salesTenpoFormDao.selectPosCouponDiscountCountRange(companyCd, officeCd,
				startTs, endTs);

		return couponDiscountCount;
	}

	/**
	 * 店舗 ポイント割引 割引額（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return ポイント割引 割引額
	 */
	public Long selectPointDiscountPriceRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long discount = this.salesTenpoFormDao.selectPointDiscountPriceRange(companyCd, officeCd, startTs, endTs);

		return discount;
	}

	/**
	 * 店舗 ポイント割引 件数（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return ポイント割引 件数
	 */
	public Long selectPointDiscountCountRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long discount = this.salesTenpoFormDao.selectPointDiscountCountRange(companyCd, officeCd, startTs, endTs);

		return discount;
	}

	/**
	 * 店舗 社販割引 割引額（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 社販割引 割引額
	 */
	public Long selectCompanyDiscountPriceRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long discount = this.salesTenpoFormDao.selectCompanyDiscountPriceRange(companyCd, officeCd, startTs, endTs);

		return discount;
	}

	/**
	 * 店舗 社販割引 件数（指定期間） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 社販割引 件数
	 */
	public Long selectCompanyDiscountCountRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long discount = this.salesTenpoFormDao.selectCompanyDiscountCountRange(companyCd, officeCd, startTs, endTs);

		return discount;
	}

	/**
	 * 店舗 売上(sales) 特定クーポン割引名称 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 特定クーポン割引名称(SpecialDiscountDto)
	 */
	public List<SpecialDiscountDto> selectSalesSpecialDiscountNameRange(Integer companyCd, Integer officeCd,
			Timestamp startTs, Timestamp endTs) {

		List<SpecialDiscountDto> specialDiscountDtoList = this.salesTenpoFormDao
				.selectSalesSpecialDiscountNameRange(companyCd, officeCd, startTs, endTs);

		return specialDiscountDtoList;
	}

	/**
	 * 店舗 売上(sales) 特定クーポン割引 割引額 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 特定クーポン割引ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 特定クーポン割引 割引額
	 */
	public Long selectSalesSpecialDiscountPriceRange(Integer companyCd, Integer officeCd, Integer specialDiscountId,
			Timestamp startTs, Timestamp endTs) {

		Long discount = this.salesTenpoFormDao.selectSalesSpecialDiscountPriceRange(companyCd, officeCd,
				specialDiscountId, startTs, endTs);

		return discount;
	}

	/**
	 * 店舗 売上(sales) 特定クーポン割引 件数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 特定クーポン割引ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 特定クーポン割引 件数
	 */
	public Long selectSalesSpecialDiscountCountRange(Integer companyCd, Integer officeCd, Integer specialDiscountId,
			Timestamp startTs, Timestamp endTs) {

		Long discountCount = this.salesTenpoFormDao.selectSalesSpecialDiscountCountRange(companyCd, officeCd,
				specialDiscountId, startTs, endTs);

		return discountCount;
	}

	/**
	 * 店舗 売上明細(sales_details) 特定クーポン割引名称 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 特定クーポン割引名称(SpecialDiscountDto)
	 */
	public List<SpecialDiscountDto> selectSalesDetailsSpecialDiscountNameRange(Integer companyCd, Integer officeCd,
			Timestamp startTs, Timestamp endTs) {

		List<SpecialDiscountDto> specialDiscountDtoList = this.salesTenpoFormDao
				.selectSalesDetailsSpecialDiscountNameRange(companyCd, officeCd, startTs, endTs);

		return specialDiscountDtoList;
	}

	/**
	 * 店舗 売上明細(sales_details) 特定クーポン割引 割引額 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 特定クーポン割引ID
	 * @return 特定クーポン割引 割引額
	 */
	public Long selectSalesDetailsSpecialDiscountPriceRange(Integer companyCd, Integer officeCd,
			Integer specialDiscountId, Timestamp startTs, Timestamp endTs) {

		Long discount = this.salesTenpoFormDao.selectSalesDetailsSpecialDiscountPriceRange(companyCd, officeCd,
				specialDiscountId, startTs, endTs);

		return discount;
	}

	/**
	 * 店舗 売上明細(sales_details) 特定クーポン割引 件数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @param 特定クーポン割引ID
	 * @return 特定クーポン割引 件数
	 */
	public Long selectSalesDetailsSpecialDiscountCountRange(Integer companyCd, Integer officeCd,
			Integer specialDiscountId, Timestamp startTs, Timestamp endTs) {

		Long discountCount = this.salesTenpoFormDao.selectSalesDetailsSpecialDiscountCountRange(companyCd, officeCd,
				specialDiscountId, startTs, endTs);

		return discountCount;
	}

	/**
	 * 店舗 売上(sales) 割引券割引名称 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 割引券割引名称(DiscountTicketDto)
	 */
	public List<DiscountTicketDto> selectSalesDiscountTicketTitleRange(Integer companyCd, Integer officeCd,
			Timestamp startTs, Timestamp endTs) {

		List<DiscountTicketDto> discountTicketDtoList = this.salesTenpoFormDao
				.selectSalesDiscountTicketTitleRange(companyCd, officeCd, startTs, endTs);

		return discountTicketDtoList;
	}

	/**
	 * 店舗 売上(sales) 割引券割引 割引額 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 割引券ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 割引券割引 割引額
	 */
	public Long selectSalesDiscountTicketPriceRange(Integer companyCd, Integer officeCd, Integer discountTicketId,
			Timestamp startTs, Timestamp endTs) {

		Long discount = this.salesTenpoFormDao.selectSalesDiscountTicketPriceRange(companyCd, officeCd,
				discountTicketId, startTs, endTs);

		return discount;
	}

	/**
	 * 店舗 売上(sales) 割引券割引 件数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 割引券ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 割引券割引 件数
	 */
	public Long selectSalesDiscountTicketCountRange(Integer companyCd, Integer officeCd, Integer discountTicketId,
			Timestamp startTs, Timestamp endTs) {

		Long discountCount = this.salesTenpoFormDao.selectSalesDiscountTicketCountRange(companyCd, officeCd,
				discountTicketId, startTs, endTs);

		return discountCount;
	}

	/**
	 * 店舗 売上明細(sales_details) 割引券割引名称 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 割引券割引名称(DiscountTicketDto)
	 */
	public List<DiscountTicketDto> selectSalesDetailsDiscountTicketTitleRange(Integer companyCd, Integer officeCd,
			Timestamp startTs, Timestamp endTs) {

		List<DiscountTicketDto> discountTicketDtoList = this.salesTenpoFormDao
				.selectSalesDetailsDiscountTicketTitleRange(companyCd, officeCd, startTs, endTs);

		return discountTicketDtoList;
	}

	/**
	 * 店舗 売上明細(sales_details) 割引券割引 割引額 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 割引券ID
	 * @return 割引券割引 割引額
	 */
	public Long selectSalesDetailsDiscountTicketPriceRange(Integer companyCd, Integer officeCd,
			Integer discountTicketId, Timestamp startTs, Timestamp endTs) {

		Long discount = this.salesTenpoFormDao.selectSalesDetailsDiscountTicketPriceRange(companyCd, officeCd,
				discountTicketId, startTs, endTs);

		return discount;
	}

	/**
	 * 店舗 売上明細(sales_details) 割引券割引 件数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @param 割引券ID
	 * @return 割引券割引 件数
	 */
	public Long selectSalesDetailsDiscountTicketCountRange(Integer companyCd, Integer officeCd,
			Integer discountTicketId, Timestamp startTs, Timestamp endTs) {

		Long discountCount = this.salesTenpoFormDao.selectSalesDetailsDiscountTicketCountRange(companyCd, officeCd,
				discountTicketId, startTs, endTs);

		return discountCount;
	}

	/**
	 * 店舗 預かり消費税 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 消費税額
	 */
	public Long selectSalesConsumptionTaxRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long consumptionTax = this.salesTenpoFormDao.selectSalesConsumptionTaxRange(companyCd, officeCd, startTs,
				endTs);

		return consumptionTax;
	}

	/**
	 * 店舗 総来客数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 総来客数
	 */
	public Long selectTotalHeadCountRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long salHeadCount = this.salesTenpoFormDao.selectTotalHeadCountRange(companyCd, officeCd, startTs, endTs);

		return salHeadCount;
	}

	/**
	 * 店舗 売上客数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売上客数
	 */
	public Long selectSalesHeadCountRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long salHeadCount = this.salesTenpoFormDao.selectSalesHeadCountRange(companyCd, officeCd, startTs, endTs);

		return salHeadCount;
	}

	/**
	 * 店舗 チケット利用客数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チケット利用客数
	 */
	public Long selectUsedTicketHeadCountRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long ticketHeadCount = this.salesTenpoFormDao.selectUsedTicketHeadCountRange(companyCd, officeCd, startTs,
				endTs);

		return ticketHeadCount;
	}

	/**
	 * 店舗 チケット販売客数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チケット販売客数
	 */
	public Long selectSalesTicketHeadCountRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long ticketHeadCount = this.salesTenpoFormDao.selectSalesTicketHeadCountRange(companyCd, officeCd, startTs,
				endTs);

		return ticketHeadCount;
	}

	/**
	 * 店舗 指名技術客数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 指名技術客数
	 */
	public Long selectSalesNominateHeadCountRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long ticketHeadCount = this.salesTenpoFormDao.selectSalesNominateHeadCountRange(companyCd, officeCd, startTs,
				endTs);

		return ticketHeadCount;
	}

	/**
	 * 店舗 フリー技術客数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return フリー技術客数
	 */
	public Long selectSalesFreeHeadCountRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long ticketHeadCount = this.salesTenpoFormDao.selectSalesFreeHeadCountRange(companyCd, officeCd, startTs,
				endTs);

		return ticketHeadCount;
	}

	/**
	 * 店舗 店販客数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 店販客数
	 */
	public Long selectSalesSellHeadCountRange(Integer companyCd, Integer officeCd, Timestamp startTs, Timestamp endTs) {

		Long ticketHeadCount = this.salesTenpoFormDao.selectSalesSellHeadCountRange(companyCd, officeCd, startTs,
				endTs);

		return ticketHeadCount;
	}

	/**
	 * 店舗 社販客数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 社販客数
	 */
	public Long selectSalesCompanyHeadCountRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long ticketHeadCount = this.salesTenpoFormDao.selectSalesCompanyHeadCountRange(companyCd, officeCd, startTs,
				endTs);

		return ticketHeadCount;
	}

	/**
	 * 店舗 新規客,リピート客数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 新規客,リピート客数
	 */
	public SalesReportTenpoDto selectSalesRepeatHeadCountRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		SalesReportTenpoDto salesReportTenpoDto = this.salesTenpoFormDao.selectSalesRepeatHeadCountRange(companyCd,
				officeCd, startTs, endTs);

		return salesReportTenpoDto;
	}

	/**
	 * 店舗 女性客数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 女性客数
	 */
	public Long selectSalesSexFemaleHeadCountRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long sexFemaleCount = this.salesTenpoFormDao.selectSalesSexFemaleHeadCountRange(companyCd, officeCd, startTs,
				endTs);

		return sexFemaleCount;
	}

	/**
	 * 店舗 男性客数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 男性客数
	 */
	public Long selectSalesSexManHeadCountRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long sexManCount = this.salesTenpoFormDao.selectSalesSexManHeadCountRange(companyCd, officeCd, startTs, endTs);

		return sexManCount;
	}

	/**
	 * 店舗 不明客数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 不明客数
	 */
	public Long selectSalesSexOtherHeadCountRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		Long sexOtherCount = this.salesTenpoFormDao.selectSalesSexOtherHeadCountRange(companyCd, officeCd, startTs,
				endTs);

		return sexOtherCount;
	}

	/**
	 * 店舗 アプローチ商品名 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return アプローチ商品名
	 */
	public List<GoodsDto> selectApproachGoodsNameRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		List<GoodsDto> goodsDtoList = this.salesTenpoFormDao.selectApproachGoodsNameRange(companyCd, officeCd, startTs,
				endTs);

		return goodsDtoList;
	}

	/**
	 * 店舗 アプローチ成約(成功) 件数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return アプローチ成約件数
	 */
	public Long selectApproachContractsCountRange(Integer companyCd, Integer officeCd, String goodsId,
			Timestamp startTs, Timestamp endTs) {

		Long approachContractsCount = this.salesTenpoFormDao.selectApproachContractsCountRange(companyCd, officeCd,
				goodsId, startTs, endTs);

		return approachContractsCount;
	}

	/**
	 * 店舗 アプローチ未成約(失敗) 件数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return アプローチ未成約件数
	 */
	public Long selectApproachNotContractsCountRange(Integer companyCd, Integer officeCd, String goodsId,
			Timestamp startTs, Timestamp endTs) {

		Long approachNotContractsCount = this.salesTenpoFormDao.selectApproachNotContractsCountRange(companyCd,
				officeCd, goodsId, startTs, endTs);

		return approachNotContractsCount;
	}

	/**
	 * 店舗 アプローチ件数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return アプローチ件数
	 */
	public Long selectApproachCountRange(Integer companyCd, Integer officeCd, String goodsId, Timestamp startTs,
			Timestamp endTs) {

		Long approachCount = this.salesTenpoFormDao.selectApproachCountRange(companyCd, officeCd, goodsId, startTs,
				endTs);

		return approachCount;
	}

	/**
	 * 店舗 カード会社名 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return カード会社名
	 */
	public List<SalesCreditDto> selectSalesCreditNameRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		List<SalesCreditDto> salesCreditDtoList = this.salesTenpoFormDao.selectSalesCreditNameRange(companyCd, officeCd,
				startTs, endTs);

		return salesCreditDtoList;
	}

	/**
	 * 店舗 商品券名 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 商品券名会社名
	 */
	public List<SalesTicketDto> selectSalesTicketNameRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		List<SalesTicketDto> salesTicketDtoList = this.salesTenpoFormDao.selectSalesTicketNameRange(companyCd, officeCd,
				startTs, endTs);

		return salesTicketDtoList;
	}

	/**
	 * 店舗 カード会社ごと金額 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param カード種類コード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return カード会社ごと金額
	 */
	public Long selectSalesCreditDipositRange(Integer companyCd, Integer officeCd, Integer cardTypeCd,
			Timestamp startTs, Timestamp endTs) {

		Long deposit = this.salesTenpoFormDao.selectSalesCreditDipositRange(companyCd, officeCd, cardTypeCd, startTs,
				endTs);

		return deposit;
	}

	/**
	 * 店舗 商品券ごと金額 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品券種類コード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 商品券ごと金額
	 */
	public Long selectSalesTicketDipositRange(Integer companyCd, Integer officeCd, Integer ticketTypeCd,
			Timestamp startTs, Timestamp endTs) {

		Long deposit = this.salesTenpoFormDao.selectSalesTicketDipositRange(companyCd, officeCd, ticketTypeCd, startTs,
				endTs);

		return deposit;
	}

	/**
	 * 店舗 カード会社ごと件数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param カード種類コード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return カード会社ごと件数
	 */
	public Long selectSalesCreditCountRange(Integer companyCd, Integer officeCd, Integer cardTypeCd, Timestamp startTs,
			Timestamp endTs) {

		Long count = this.salesTenpoFormDao.selectSalesCreditCountRange(companyCd, officeCd, cardTypeCd, startTs,
				endTs);

		return count;
	}

	/**
	 * 店舗 商品券ごと件数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品券種類コード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 商品券ごと件数
	 */
	public Long selectSalesTicketCountRange(Integer companyCd, Integer officeCd, Integer ticketTypeCd,
			Timestamp startTs, Timestamp endTs) {

		Long count = this.salesTenpoFormDao.selectSalesTicketCountRange(companyCd, officeCd, ticketTypeCd, startTs,
				endTs);

		return count;
	}

	/**
	 * 総滞在時間 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 総滞在時間
	 */
	public Integer selectTotalStayTime(Integer companyCd, Integer officeCd, String startTs, String endTs) {

		return this.salesTenpoFormDao.selectTotalStayTimeRange(companyCd, officeCd, startTs, endTs);
	}

	/**
	 * 総目安時間 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 総目安時間
	 */
	public Integer selectStandardStayTime(Integer companyCd, Integer officeCd, String startTs, String endTs) {

		return this.salesTenpoFormDao.selectStandardStayTimeRange(companyCd, officeCd, startTs, endTs);
	}

	/**
	 * LiveMembers登録数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return LiveMembers登録数
	 */
	public Integer selectKokyakuRegistCountOfLmRange(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {
		return this.salesTenpoFormDao.selectKokyakuRegistCountOfLmRange(companyCd, officeCd, startTs, endTs);
	}

	/**
	 * LiveMembers登録数(累計) 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @return LiveMembers登録数
	 */
	public Integer selectKokyakuRegistSummaryOfLm(Integer companyCd, Integer officeCd) {
		return this.salesTenpoFormDao.selectKokyakuRegistSummaryOfLm(companyCd, officeCd);
	}

	/**
	 * メール登録数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 指定月の前月の末日
	 * @return メール登録数
	 */
	public Integer selectMailRegistCountRange(Integer companyCd, Integer officeCd, String prevMonth) {

		Integer prevMailRegistCount = this.salesDailySummaryDao.selectMailRegistSummary(companyCd, officeCd, prevMonth);
		if (prevMailRegistCount == null) {
			prevMailRegistCount = 0;
		}

		Integer monthlyMailRegistCount = this.salesTenpoFormDao.selectMailRegistSummary(companyCd, officeCd);
		if (monthlyMailRegistCount == null) {
			monthlyMailRegistCount = 0;
		}

		return monthlyMailRegistCount - prevMailRegistCount;
	}

	/**
	 * メール登録数(累計) 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @return メール登録数(累計)
	 */
	public Integer selectMailRegistSummary(Integer companyCd, Integer officeCd) {

		Integer monthlyMailRegistCount = this.salesTenpoFormDao.selectMailRegistSummary(companyCd, officeCd);
		if (monthlyMailRegistCount == null) {
			monthlyMailRegistCount = 0;
		}

		return monthlyMailRegistCount;
	}

	/**
	 * 営業日の範囲の登録数（LiveMembers登録数、メール登録数）取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param startTs
	 * @param endTs
	 * @return
	 */
	public DailyRegistCountDto selectDailyRegistCountDto(Integer companyCd, Integer officeCd, Timestamp startTs,
			Timestamp endTs) {

		String strStartDate = GrDate.timestampToStr(startTs, "yyyyMMdd");
		String strEndDate = GrDate.timestampToStr(endTs, "yyyyMMdd");

		return this.dailyRegistCountDao.selectOpenDateRange(companyCd, officeCd, strStartDate, strEndDate);

	}

	/**
	 * HeaderFooter
	 *
	 */
	class HeaderFooter extends PdfPageEventHelper {

		int pagenumber = -1;
		Phrase header = null;

		public void setHeader(String h) {
			pagenumber = -1;
			header = new Phrase(h, font_header);
		}

		@Override
		public void onEndPage(PdfWriter writer, Document document) {

			pagenumber++;

			if (pagenumber < 1)
				return;

			PdfPTable table = new PdfPTable(1);
			table.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
			table.setLockedWidth(true);
			table.getDefaultCell().setFixedHeight(HEADER_HEIGTH);
			table.getDefaultCell().setBorder(Rectangle.TOP + Rectangle.BOTTOM);
			table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(header);
			table.writeSelectedRows(0, -1, DOC_MARGIN_LEFT, DOC_A4_HEIGHT - (DOC_MARGIN_TOP / 2),
					writer.getDirectContent());

			Phrase page = new Phrase(String.format("-- %d --", writer.getPageNumber()));

			ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_CENTER, page, DOC_A4_WIDTH / 2,
					DOC_MARGIN_BOTTOM / 2, 0);
		}
	}

	/**
	 * 小数点以下の指定桁数で四捨五入し文字列変換する
	 *
	 * @param val
	 *            数値
	 * @param fraction
	 *            表示する小数点以下の桁数
	 * @return
	 */
	public String roundHalfUp(String val, int fraction) {

		String pattern;

		pattern = "0.0";

		double dblVar = Double.parseDouble(val);

		StringBuffer sb = new StringBuffer();
		FieldPosition fp = new FieldPosition(DecimalFormat.INTEGER_FIELD);
		DecimalFormat df = new DecimalFormat(pattern);
		df.setMaximumFractionDigits(fraction);

		// 四捨五入
		dblVar = new BigDecimal(String.valueOf(dblVar)).setScale(fraction, BigDecimal.ROUND_HALF_UP).floatValue();

		sb = df.format(dblVar, sb, fp);

		return sb.toString();
	}

	/**
	 * 小数点以下第2位で四捨五入し文字列へ変換
	 *
	 * @param val
	 * @return
	 */
	public String floatRoundHalfUp(Float val) {

		return val != null ? roundHalfUp(val.toString(), 1) : roundHalfUp("0.0", 1);
	}

	/**
	 * 数値フォーマット(負数記号は▲を使用)
	 *
	 * @param 変換元数値
	 * @return フォーマット後の文字列
	 */
	public String convNumberFormat(Long val) {

		boolean minusFlg = false;

		if (0 > val) {
			minusFlg = true;
			val = val * -1;
		}

		NumberFormat numFormat = NumberFormat.getNumberInstance();

		String outputStr;

		if (minusFlg)
			outputStr = "▲" + numFormat.format(val);
		else
			outputStr = numFormat.format(val);

		return outputStr;
	}

	/**
	 * 表タイトル用セル作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createTitleCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase(outputStr, font_gm));
		// BaseColor fieldColor = new BaseColor(255,204,153);
		BaseColor fieldColor = new BaseColor(0xd5, 0xd5, 0xd5);
		cell.setBackgroundColor(fieldColor);
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		return cell;
	}

	/**
	 * データ項目タイトル用セル作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createDataFieldCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase(outputStr, font_gm));
		return cell;
	}

	/**
	 * 出力対象外データ項目セル作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createDataNoOutputCell() {
		PdfPCell cell = new PdfPCell(new Phrase("－", font_gm));
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		return cell;
	}

	/**
	 * データ項目セル作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createDataCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase(outputStr, font_gm));
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	/**
	 * データ項目セル(数値)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	@SuppressWarnings("unused")
	private PdfPCell createDataNumberCell(Long num) {
		Long outputNum = num;
		if (null == outputNum)
			outputNum = 0L;

		String outputStr = convNumberFormat(outputNum);
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}

	/**
	 * データ項目セル(浮動小数)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	@SuppressWarnings("unused")
	private PdfPCell createDataFloatCell(Float num) {
		Float outputFloat = num;
		if (null == outputFloat)
			outputFloat = 0f;

		String outputStr = floatRoundHalfUp(outputFloat);
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}

	/**
	 * データ項目セル(単価)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	private PdfPCell createDataUnitPriceCell(Float num) {
		Float outputFloat = num;
		if (null == outputFloat)
			outputFloat = 0f;

		String outputStr = floatRoundHalfUp(outputFloat) + "円";
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}

	/**
	 * データ項目セル(金額)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	private PdfPCell createDataAmountCell(Long num) {
		Long outputNum = num;
		if (null == outputNum)
			outputNum = 0L;

		String outputStr = convNumberFormat(outputNum) + "円";
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}

	/**
	 * データ項目セル(パーセント)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	private PdfPCell createDataPercentCell(Float num) {
		Float outputFloat = num;
		if (null == outputFloat)
			outputFloat = 0f;

		String outputStr = floatRoundHalfUp(outputFloat) + "%";
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}

	/**
	 * データ項目セル(人数)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	private PdfPCell createDataPersonCell(Long num) {
		Long outputNum = num;
		if (null == outputNum)
			outputNum = 0L;

		String outputStr = convNumberFormat(outputNum) + "人";
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}

	/**
	 * データ項目セル(件数)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	private PdfPCell createDataCounterCell(Long num) {
		Long outputNum = num;
		if (null == outputNum)
			outputNum = 0L;

		String outputStr = convNumberFormat(outputNum) + "件";
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}

	/**
	 * データ項目セル(分数)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	private PdfPCell createDataMinutesCell(String outputStr) {

		PdfPCell cell = new PdfPCell(new Phrase(outputStr + "分", font_gm));
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	/**
	 * PDFファイルの作成(PDFの原点は左下、単位は pixel、解像度は 72dpi(1 inch = 25.4mm)
	 *
	 * @param title					帳票タイトル
	 * @param tmpFolder				テンプフォルダ
	 * @param tenpoName				店舗名
	 * @param outputDate				出力対象日
	 * @param userName					報告者名
	 * @param reportDate				作成日
	 * @param salesReportDataTenpoDto	店舗ごと営業日報データ
	 * @param ecSiteAble
	 * @param taxGroupViewFlag
	 *
	 * @return テンプフォルダパス(絶対パス)
	 * @throws IOException
	 */
	public String createPdf(String title, String tmpFolder, String tenpoName, String outputDate, String userName,
			String reportDate, SalesReportDataTenpoDto salesReportDataTenpoDto, boolean ecSiteAble, boolean taxGroupViewFlag) throws Exception {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator
				+ HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		Document doc = new Document(PageSize.A4, DOC_MARGIN_LEFT, DOC_MARGIN_RIGHT, DOC_MARGIN_TOP + 1,
				DOC_MARGIN_BOTTOM);

		PdfWriter pdfwriter = PdfWriter.getInstance(doc,
				new FileOutputStream(dir + File.separator + "sales_total.pdf"));
		pdfwriter.setBoxSize("art", new Rectangle(DOC_A4_WIDTH, DOC_A4_HEIGHT));

		// (ゴシック25pt(太字)
		font_title = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED), 25,
				Font.BOLD);
		// (ゴシック15pt(太字)
		font_header = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED), 15,
				Font.BOLD);
		// ゴシックマスターサイズ
		font_gm = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED), 8);
		// ゴシック15pt
		font_g15 = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED), 15);
		// 明朝15pt
		font_m15 = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED), 15);

		// 数値表記
		NumberFormat numFormat = NumberFormat.getNumberInstance();

		// 文章出力開始。
		doc.open();

		// ヘッダー設定
		HeaderFooter headerFooter = new HeaderFooter();
		pdfwriter.setPageEvent(headerFooter);
		headerFooter.setHeader(title);

		// 表紙
		PdfPTable htable = new PdfPTable(2);
		int htable1_width[] = { 30, 70 };
		htable.setWidths(htable1_width);
		// 表紙タイトル
		// PdfPCell htCell1 = new PdfPCell(new Phrase(GrStr.trim(title) +
		// "\n\n\n\n\n\n\n\n\n\n", font_title));
		PdfPCell htCell1 = new PdfPCell(
				new Phrase(GrStr.trim(title) + "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n", font_title));
		htCell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		htCell1.setColspan(2);
		htCell1.setBorderColor(new BaseColor(255, 255, 255));
		htable.addCell(htCell1);
		// 作成日
		PdfPCell hcell1 = new PdfPCell(new Phrase("作成日", font_g15));
		hcell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable.addCell(hcell1);
		PdfPCell hcell2 = new PdfPCell(new Phrase("　" + GrStr.trim(reportDate), font_m15));
		htable.addCell(hcell2);
		// 作成者
		PdfPCell hcell3 = new PdfPCell(new Phrase("作成者", font_g15));
		hcell3.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable.addCell(hcell3);
		PdfPCell hcell4 = new PdfPCell(new Phrase("　" + GrStr.trim(userName), font_m15));
		htable.addCell(hcell4);
		// 参照店(選択店舗グループ名)
		PdfPCell hcell5 = new PdfPCell(new Phrase("参照店舗", font_g15));
		hcell5.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable.addCell(hcell5);
		PdfPCell hcell6 = new PdfPCell(new Phrase("　" + GrStr.trim(tenpoName), font_m15));
		htable.addCell(hcell6);

		// 表の幅
		htable.setTotalWidth(COVER_TITLE_WIDTH);
		// rowStart - 書き始める0から始まる行目
		// rowEnd - 最後の行目+1。-1のときは、最後の行までかかれます
		// xPos - 書かれるテーブルの左上の x 座標
		// yPos - 書かれるテーブルの左上の y 座標
		// htable.writeSelectedRows(0, -1, (DOC_A4_WIDTH - COVER_TITLE_WIDTH) /
		// 2 , 450, pdfwriter.getDirectContent());
		htable.writeSelectedRows(0, -1, (DOC_A4_WIDTH - COVER_TITLE_WIDTH) / 2, 600, pdfwriter.getDirectContent());

		doc.resetPageCount();

		// 改ページ
		doc.newPage();

		// タイトル
		PdfPTable titleTable = new PdfPTable(8);
		// カラム幅(相対比率 全て同じサイズ)
		int titleTable_width[] = { 1, 1, 1, 1, 1, 1, 1, 1 };
		titleTable.setWidths(titleTable_width);

		// 背景色
		BaseColor fieldColor = new BaseColor(0xd5, 0xd5, 0xd5);
		BaseColor titleColor = new BaseColor(0x9b, 0x9b, 0x9b);

		// 店舗名
		PdfPCell tCell_1 = new PdfPCell(new Phrase("店舗名", font_gm));
		tCell_1.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_1.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_1);
		PdfPCell tCell_2 = new PdfPCell(new Phrase(GrStr.trim(tenpoName), font_gm));
		tCell_2.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_2);
		// 年月日
		PdfPCell tCell_3 = new PdfPCell(new Phrase("年月", font_gm));
		tCell_3.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_3.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_3);
		PdfPCell tCell_4 = new PdfPCell(new Phrase(GrStr.trim(outputDate), font_gm));
		tCell_4.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_4);
		// 報告者
		PdfPCell tCell_5 = new PdfPCell(new Phrase("報告者", font_gm));
		tCell_5.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_5.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_5);
		PdfPCell tCell_6 = new PdfPCell(new Phrase(GrStr.trim(userName), font_gm));
		tCell_6.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_6);
		// 作成日
		PdfPCell tCell_7 = new PdfPCell(new Phrase("作成日", font_gm));
		tCell_7.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_7.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_7);
		PdfPCell tCell_8 = new PdfPCell(new Phrase(GrStr.trim(reportDate), font_gm));
		tCell_8.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_8);

		// 表の幅
		titleTable.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
		titleTable.setLockedWidth(true);
		titleTable.setSpacingAfter(TABLE_SPACING_AFTER);

		doc.add(titleTable);

		// ------------------------------------------------------------------------------------
		// 売上集計
		PdfPTable tableLeft = new PdfPTable(4);
		int tableLeft_width[] = { 2, 1, 1, 1 };
		tableLeft.setWidths(tableLeft_width);

		PdfPCell topTitle = new PdfPCell(new Phrase("売上集計", font_gm));
		topTitle.setColspan(4);
		topTitle.setBackgroundColor(titleColor);
		topTitle.setHorizontalAlignment(Element.ALIGN_CENTER);
		tableLeft.addCell(topTitle);

		PdfPCell hCell1 = createTitleCell("項目");
		tableLeft.addCell(hCell1);
		PdfPCell hCell2 = createTitleCell("売上");
		tableLeft.addCell(hCell2);
		PdfPCell hCell3 = createTitleCell("内税");
		tableLeft.addCell(hCell3);
		PdfPCell hCell4 = createTitleCell("売上比率");
		tableLeft.addCell(hCell4);

		PdfPCell dR1C1 = createDataFieldCell("売上目標");
		tableLeft.addCell(dR1C1);
		PdfPCell dR1C2 = createDataAmountCell(salesReportDataTenpoDto.getObjectsProceeds());
		tableLeft.addCell(dR1C2);
		PdfPCell dR1C3 = createDataAmountCell(salesReportDataTenpoDto.getObjectsProceedsTax());
		tableLeft.addCell(dR1C3);
		PdfPCell dR1C4 = createDataNoOutputCell();
		tableLeft.addCell(dR1C4);

		PdfPCell dR2C1 = createDataFieldCell("総売上");
		tableLeft.addCell(dR2C1);
		PdfPCell dR2C2 = createDataAmountCell(salesReportDataTenpoDto.getTotalSales());
		tableLeft.addCell(dR2C2);
		PdfPCell dR2C3 = createDataAmountCell(salesReportDataTenpoDto.getTotalSalesTax());
		tableLeft.addCell(dR2C3);
		PdfPCell dR2C4 = createDataNoOutputCell();
		tableLeft.addCell(dR2C4);

		PdfPCell dR3C1 = createDataFieldCell("差額");
		tableLeft.addCell(dR3C1);
		PdfPCell dR3C2 = createDataAmountCell(salesReportDataTenpoDto.getDifference());
		tableLeft.addCell(dR3C2);
		PdfPCell dR3C3 = createDataAmountCell(salesReportDataTenpoDto.getDifferenceTax());
		tableLeft.addCell(dR3C3);
		PdfPCell dR3C4 = createDataNoOutputCell();
		tableLeft.addCell(dR3C4);

		PdfPCell hCell5 = createTitleCell("預かり金種売上");
		tableLeft.addCell(hCell5);
		PdfPCell hCell6 = createTitleCell("売上");
		tableLeft.addCell(hCell6);
		PdfPCell hCell7 = createTitleCell("内税");
		tableLeft.addCell(hCell7);
		PdfPCell hCell8 = createTitleCell("売上比率");
		tableLeft.addCell(hCell8);

		PdfPCell dR19C1 = createDataFieldCell("現金売上");
		tableLeft.addCell(dR19C1);
		PdfPCell dR19C2 = createDataAmountCell(salesReportDataTenpoDto.getCashSales());
		tableLeft.addCell(dR19C2);
		PdfPCell dR19C3 = createDataAmountCell(salesReportDataTenpoDto.getCashSalesTax());
		tableLeft.addCell(dR19C3);
		PdfPCell dR19C4 = createDataPercentCell(salesReportDataTenpoDto.getCashSalesRate());
		tableLeft.addCell(dR19C4);

		PdfPCell dR20C1 = createDataFieldCell("クレジット売上");
		tableLeft.addCell(dR20C1);
		PdfPCell dR20C2 = createDataAmountCell(salesReportDataTenpoDto.getCreditSales());
		tableLeft.addCell(dR20C2);
		PdfPCell dR20C3 = createDataAmountCell(salesReportDataTenpoDto.getCreditSalesTax());
		tableLeft.addCell(dR20C3);
		PdfPCell dR20C4 = createDataPercentCell(salesReportDataTenpoDto.getCreditSalesRate());
		tableLeft.addCell(dR20C4);

		PdfPCell dR21C1 = createDataFieldCell("商品券売上");
		tableLeft.addCell(dR21C1);
		PdfPCell dR21C2 = createDataAmountCell(salesReportDataTenpoDto.getTicketSellSales());
		tableLeft.addCell(dR21C2);
		PdfPCell dR21C3 = createDataAmountCell(salesReportDataTenpoDto.getTicketSellSalesTax());
		tableLeft.addCell(dR21C3);
		PdfPCell dR21C4 = createDataPercentCell(salesReportDataTenpoDto.getTicketSellSalesRate());
		tableLeft.addCell(dR21C4);

		PdfPCell dR25C1 = createDataFieldCell("売掛金");
		tableLeft.addCell(dR25C1);
		PdfPCell dR25C2 = createDataAmountCell(salesReportDataTenpoDto.getReceivableSales());
		tableLeft.addCell(dR25C2);
		PdfPCell dR25C3 = createDataAmountCell(salesReportDataTenpoDto.getReceivableSalesTax());
		tableLeft.addCell(dR25C3);
		PdfPCell dR25C4 = createDataPercentCell(salesReportDataTenpoDto.getReceivableSalesRate());
		tableLeft.addCell(dR25C4);

		PdfPCell hCell9 = createTitleCell("売上区分別売上");
		tableLeft.addCell(hCell9);
		PdfPCell hCell10 = createTitleCell("売上");
		tableLeft.addCell(hCell10);
		PdfPCell hCell11 = createTitleCell("内税");
		tableLeft.addCell(hCell11);
		PdfPCell hCell12 = createTitleCell("売上比率");
		tableLeft.addCell(hCell12);

		PdfPCell dR4C1 = createDataFieldCell("指名技術売上\n（チケット別）");
		tableLeft.addCell(dR4C1);
		PdfPCell dR4C2 = createDataAmountCell(salesReportDataTenpoDto.getNominateTechSales());
		tableLeft.addCell(dR4C2);
		PdfPCell dR4C3 = createDataAmountCell(salesReportDataTenpoDto.getNominateTechSalesTax());
		tableLeft.addCell(dR4C3);
		PdfPCell dR4C4 = createDataPercentCell(salesReportDataTenpoDto.getNominateTechSalesRate());
		tableLeft.addCell(dR4C4);

		PdfPCell dR6C1 = createDataFieldCell("フリー技術売上\n（チケット別）");
		tableLeft.addCell(dR6C1);
		PdfPCell dR6C2 = createDataAmountCell(salesReportDataTenpoDto.getFreeTechSales());
		tableLeft.addCell(dR6C2);
		PdfPCell dR6C3 = createDataAmountCell(salesReportDataTenpoDto.getFreeTechSalesTax());
		tableLeft.addCell(dR6C3);
		PdfPCell dR6C4 = createDataPercentCell(salesReportDataTenpoDto.getFreeTechSalesRate());
		tableLeft.addCell(dR6C4);

		PdfPCell dR9C1 = createDataFieldCell("チケット販売売上");
		tableLeft.addCell(dR9C1);
		PdfPCell dR9C2 = createDataAmountCell(salesReportDataTenpoDto.getTicketSales());
		tableLeft.addCell(dR9C2);
		PdfPCell dR9C3 = createDataAmountCell(salesReportDataTenpoDto.getTicketSalesTax());
		tableLeft.addCell(dR9C3);
		PdfPCell dR9C4 = createDataPercentCell(salesReportDataTenpoDto.getTicketSalesRate());
		tableLeft.addCell(dR9C4);

		PdfPCell dR8C1 = createDataFieldCell("店販売上");
		tableLeft.addCell(dR8C1);
		PdfPCell dR8C2 = createDataAmountCell(salesReportDataTenpoDto.getStoreSellSales());
		tableLeft.addCell(dR8C2);
		PdfPCell dR8C3 = createDataAmountCell(salesReportDataTenpoDto.getStoreSellSalesTax());
		tableLeft.addCell(dR8C3);
		PdfPCell dR8C4 = createDataPercentCell(salesReportDataTenpoDto.getStoreSellSalesRate());
		tableLeft.addCell(dR8C4);

		PdfPCell dR10C1 = createDataFieldCell("社販売上");
		tableLeft.addCell(dR10C1);
		PdfPCell dR10C2 = createDataAmountCell(salesReportDataTenpoDto.getCompanySales());
		tableLeft.addCell(dR10C2);
		PdfPCell dR10C3 = createDataAmountCell(salesReportDataTenpoDto.getCompanySalesTax());
		tableLeft.addCell(dR10C3);
		PdfPCell dR10C4 = createDataPercentCell(salesReportDataTenpoDto.getCompanySalesRate());
		tableLeft.addCell(dR10C4);

		PdfPCell dR5C1 = createDataFieldCell("指名料金売上");
		tableLeft.addCell(dR5C1);
		PdfPCell dR5C2 = createDataAmountCell(salesReportDataTenpoDto.getNominateSales());
		tableLeft.addCell(dR5C2);
		PdfPCell dR5C3 = createDataAmountCell(salesReportDataTenpoDto.getNominateSalesTax());
		tableLeft.addCell(dR5C3);
		PdfPCell dR5C4 = createDataPercentCell(salesReportDataTenpoDto.getNominateSalesRate());
		tableLeft.addCell(dR5C4);

		PdfPCell dR7C1 = createDataFieldCell("入会金売上");
		tableLeft.addCell(dR7C1);
		PdfPCell dR7C2 = createDataAmountCell(salesReportDataTenpoDto.getEntrancePriceSales());
		tableLeft.addCell(dR7C2);
		PdfPCell dR7C3 = createDataAmountCell(salesReportDataTenpoDto.getEntrancePriceSalesTax());
		tableLeft.addCell(dR7C3);
		PdfPCell dR7C4 = createDataPercentCell(salesReportDataTenpoDto.getEntrancePriceSalesRate());
		tableLeft.addCell(dR7C4);

		PdfPCell dR22C1 = createDataFieldCell("解約料売上");
		tableLeft.addCell(dR22C1);
		PdfPCell dR22C2 = createDataAmountCell(salesReportDataTenpoDto.getCancellationPriceSales());
		tableLeft.addCell(dR22C2);
		PdfPCell dR22C3 = createDataAmountCell(salesReportDataTenpoDto.getCancellationPriceSalesTax());
		tableLeft.addCell(dR22C3);
		PdfPCell dR22C4 = createDataPercentCell(salesReportDataTenpoDto.getCancellationPriceSalesRate());
		tableLeft.addCell(dR22C4);

		// EC有り
		if (ecSiteAble) {

			PdfPCell dR23C1 = createDataFieldCell("送料");
			tableLeft.addCell(dR23C1);
			PdfPCell dR23C2 = createDataAmountCell(salesReportDataTenpoDto.getTotalPostage());
			tableLeft.addCell(dR23C2);
			PdfPCell dR23C3 = createDataAmountCell(salesReportDataTenpoDto.getTotalPostageTax());
			tableLeft.addCell(dR23C3);
			PdfPCell dR23C4 = createDataPercentCell(salesReportDataTenpoDto.getTotalPostageRate());
			tableLeft.addCell(dR23C4);

			PdfPCell dR24C1 = createDataFieldCell("手数料");
			tableLeft.addCell(dR24C1);
			PdfPCell dR24C2 = createDataAmountCell(salesReportDataTenpoDto.getTotalSettlementFee());
			tableLeft.addCell(dR24C2);
			PdfPCell dR24C3 = createDataAmountCell(salesReportDataTenpoDto.getTotalSettlementFeeTax());
			tableLeft.addCell(dR24C3);
			PdfPCell dR24C4 = createDataPercentCell(salesReportDataTenpoDto.getTotalSettlementFeeRate());
			tableLeft.addCell(dR24C4);

		}

		PdfPCell hCell13 = createTitleCell("新規・リピート別売上");
		tableLeft.addCell(hCell13);
		PdfPCell hCell14 = createTitleCell("売上");
		tableLeft.addCell(hCell14);
		PdfPCell hCell15 = createTitleCell("内税");
		tableLeft.addCell(hCell15);
		PdfPCell hCell16 = createTitleCell("売上比率");
		tableLeft.addCell(hCell16);

		PdfPCell dR11C1 = createDataFieldCell("新規客売上");
		tableLeft.addCell(dR11C1);
		PdfPCell dR11C2 = createDataAmountCell(salesReportDataTenpoDto.getNewCustomertSales());
		tableLeft.addCell(dR11C2);
		PdfPCell dR11C3 = createDataAmountCell(salesReportDataTenpoDto.getNewCustomertSalesTax());
		tableLeft.addCell(dR11C3);
		PdfPCell dR11C4 = createDataPercentCell(salesReportDataTenpoDto.getNewCustomertSalesRate());
		tableLeft.addCell(dR11C4);

		PdfPCell dR12C1 = createDataFieldCell("リピート客売上");
		tableLeft.addCell(dR12C1);
		PdfPCell dR12C2 = createDataAmountCell(salesReportDataTenpoDto.getRepeatCustomertSales());
		tableLeft.addCell(dR12C2);
		PdfPCell dR12C3 = createDataAmountCell(salesReportDataTenpoDto.getRepeatCustomertSalesTax());
		tableLeft.addCell(dR12C3);
		PdfPCell dR12C4 = createDataPercentCell(salesReportDataTenpoDto.getRepeatCustomertSalesRate());
		tableLeft.addCell(dR12C4);

		PdfPCell hCell17 = createTitleCell("性別別売上");
		tableLeft.addCell(hCell17);
		PdfPCell hCell18 = createTitleCell("売上");
		tableLeft.addCell(hCell18);
		PdfPCell hCell19 = createTitleCell("内税");
		tableLeft.addCell(hCell19);
		PdfPCell hCell20 = createTitleCell("売上比率");
		tableLeft.addCell(hCell20);

		PdfPCell dR13C1 = createDataFieldCell("女性客売上");
		tableLeft.addCell(dR13C1);
		PdfPCell dR13C2 = createDataAmountCell(salesReportDataTenpoDto.getSexFemaleCustomerSales());
		tableLeft.addCell(dR13C2);
		PdfPCell dR13C3 = createDataAmountCell(salesReportDataTenpoDto.getSexFemaleCustomerSalesTax());
		tableLeft.addCell(dR13C3);
		PdfPCell dR13C4 = createDataPercentCell(salesReportDataTenpoDto.getSexFemaleCustomerSalesRate());
		tableLeft.addCell(dR13C4);

		PdfPCell dR14C1 = createDataFieldCell("男性客売上");
		tableLeft.addCell(dR14C1);
		PdfPCell dR14C2 = createDataAmountCell(salesReportDataTenpoDto.getSexManCustomerSales());
		tableLeft.addCell(dR14C2);
		PdfPCell dR14C3 = createDataAmountCell(salesReportDataTenpoDto.getSexManCustomerSalesTax());
		tableLeft.addCell(dR14C3);
		PdfPCell dR14C4 = createDataPercentCell(salesReportDataTenpoDto.getSexManCustomerSalesRate());
		tableLeft.addCell(dR14C4);

		PdfPCell dR15C1 = createDataFieldCell("性別不明客売上");
		tableLeft.addCell(dR15C1);
		PdfPCell dR15C2 = createDataAmountCell(salesReportDataTenpoDto.getSexOtherCustomerSales());
		tableLeft.addCell(dR15C2);
		PdfPCell dR15C3 = createDataAmountCell(salesReportDataTenpoDto.getSexOtherCustomerSalesTax());
		tableLeft.addCell(dR15C3);
		PdfPCell dR15C4 = createDataPercentCell(salesReportDataTenpoDto.getSexOtherCustomerSalesRate());
		tableLeft.addCell(dR15C4);

		List<SalesReportDataTenpoDto.GroupSectionSalesItem> goodsGroupSectionList = salesReportDataTenpoDto
				.getGoodsSectionItems();
		if (goodsGroupSectionList.size() > 0) {
			PdfPCell hCellSec1 = createTitleCell("部門別売上");
			tableLeft.addCell(hCellSec1);
			PdfPCell hCellSec2 = createTitleCell("売上");
			tableLeft.addCell(hCellSec2);
			PdfPCell hCellSec3 = createTitleCell("内税");
			tableLeft.addCell(hCellSec3);
			PdfPCell hCellSec4 = createTitleCell("売上比率");
			tableLeft.addCell(hCellSec4);

			for (SalesReportDataTenpoDto.GroupSectionSalesItem secItem : goodsGroupSectionList) {
				PdfPCell dR16C1 = createDataFieldCell(secItem.getSectionName()); // 部門名
				tableLeft.addCell(dR16C1);
				PdfPCell dR16C2 = createDataAmountCell(secItem.getGoodsSectionSales()); // 売上
				tableLeft.addCell(dR16C2);
				PdfPCell dR16C3 = createDataAmountCell(secItem.getGoodsSectionTax()); // 消費税
				tableLeft.addCell(dR16C3);
				PdfPCell dR16C4 = createDataPercentCell(secItem.getGoodsSectionRate()); // 売上比率
				tableLeft.addCell(dR16C4);
			}
		}

		tableLeft.setTotalWidth(REPORT_TABLE_WIDTH);
		tableLeft.setLockedWidth(true);
		// tableLeft.setSpacingAfter(TABLE_SPACING_AFTER);

		// doc.add(tableLeft);

		// 税率グループ別売上
		PdfPTable taxGroupTable = new PdfPTable(2);
		int taxGroupTable_width[] = { 1, 2 };
		taxGroupTable.setWidths(taxGroupTable_width);

		PdfPCell hCell31 = createTitleCell("税率");
		taxGroupTable.addCell(hCell31);
		PdfPCell hCell32 = createTitleCell("税率別売上");
		taxGroupTable.addCell(hCell32);

		// 税率グループごとに繰り返し
		List<SalesReportDataTenpoDto.TaxGroupItem> taxGroupItems = salesReportDataTenpoDto.getTaxGroupItems();

		for (SalesReportDataTenpoDto.TaxGroupItem taxGroupItem : taxGroupItems) {
			PdfPCell dR17C1 = createDataFieldCell(taxGroupItem.getTaxRate() + "%" ); // 商品グループ名
			taxGroupTable.addCell(dR17C1);
			PdfPCell dR17C2 = createDataAmountCell(taxGroupItem.getTaxRateSales()); // 売上
			taxGroupTable.addCell(dR17C2);
		}
		if (0 == taxGroupItems.size()) {
			PdfPCell dR17C1 = createDataFieldCell("-"); // 商品グループ名
			taxGroupTable.addCell(dR17C1);
			PdfPCell dR17C2 = createDataFieldCell("-"); // 売上
			taxGroupTable.addCell(dR17C2);
		}
		taxGroupTable.setHeaderRows(1);
		taxGroupTable.setTotalWidth(REPORT_TABLE_WIDTH);
		taxGroupTable.setLockedWidth(true);

		// 商品グループ別売上
		PdfPTable goodsGroupTable = new PdfPTable(7);
		int goodsGroupTable_width[] = { 2, 1, 1, 1, 1, 1, 1 };
		goodsGroupTable.setWidths(goodsGroupTable_width);

		PdfPCell hCell21 = createTitleCell("商品グループ別売上");
		goodsGroupTable.addCell(hCell21);
		PdfPCell hCell22 = createTitleCell("売上");
		goodsGroupTable.addCell(hCell22);
		PdfPCell hCell22_1 = createTitleCell("客数");
		goodsGroupTable.addCell(hCell22_1);
		PdfPCell hCell22_2 = createTitleCell("客単価");
		goodsGroupTable.addCell(hCell22_2);
		PdfPCell hCell23 = createTitleCell("内税");
		goodsGroupTable.addCell(hCell23);
		PdfPCell hCell24 = createTitleCell("売上比率");
		goodsGroupTable.addCell(hCell24);
		PdfPCell hCell25 = createTitleCell("ﾁｬｰｼﾞﾁｹｯﾄ利用");
		goodsGroupTable.addCell(hCell25);

		// 商品グループごとに繰り返し
		List<SalesReportDataTenpoDto.GroupSalesItem> goodsGroupList = salesReportDataTenpoDto.getGoodsGroupItems();
		int idx = 0;
		for (SalesReportDataTenpoDto.GroupSalesItem grpSalesItem : goodsGroupList) {
			PdfPCell dR16C1 = createDataFieldCell(grpSalesItem.getSellGroupName()); // 商品グループ名
			goodsGroupTable.addCell(dR16C1);
			PdfPCell dR16C2 = createDataAmountCell(grpSalesItem.getSellGroupSales()); // 売上
			goodsGroupTable.addCell(dR16C2);

			if (idx < goodsGroupList.size()-1) {
    			PdfPCell dR16C2_1 = createDataPersonCell(grpSalesItem.getCustomersCount()); // 客数
    			goodsGroupTable.addCell(dR16C2_1);
    			PdfPCell dR16C2_2 = createDataAmountCell(grpSalesItem.getPerCustomer()); //客単価
    			goodsGroupTable.addCell(dR16C2_2);
			} else {
    			PdfPCell dR16C2_1 = createDataNoOutputCell(); // 客数
    			goodsGroupTable.addCell(dR16C2_1);
    			PdfPCell dR16C2_2 = createDataNoOutputCell(); //客単価
    			goodsGroupTable.addCell(dR16C2_2);
			}

			PdfPCell dR16C3 = createDataAmountCell(grpSalesItem.getSellGroupTax()); // 消費税
			goodsGroupTable.addCell(dR16C3);
			PdfPCell dR16C4 = createDataPercentCell(grpSalesItem.getSellGroupRate()); // 売上比率
			goodsGroupTable.addCell(dR16C4);
			PdfPCell dR16C5 = createDataAmountCell(grpSalesItem.getSellGroupChargeTicketsUsed()); // チャージチケット利用
			goodsGroupTable.addCell(dR16C5);
			idx++;
		}

		if (0 == goodsGroupList.size()) {
			PdfPCell dR16C1 = createDataNoOutputCell(); // 商品グループ名
			goodsGroupTable.addCell(dR16C1);
			PdfPCell dR16C2 = createDataNoOutputCell(); // 売上
			goodsGroupTable.addCell(dR16C2);
			PdfPCell dR16C2_1 = createDataNoOutputCell(); // 客数
			goodsGroupTable.addCell(dR16C2_1);
			PdfPCell dR16C2_2 = createDataNoOutputCell(); //客単価
			goodsGroupTable.addCell(dR16C2_2);
			PdfPCell dR16C3 = createDataNoOutputCell(); // 消費税
			goodsGroupTable.addCell(dR16C3);
			PdfPCell dR16C4 = createDataNoOutputCell(); // 売上比率
			goodsGroupTable.addCell(dR16C4);
			PdfPCell dR16C5 = createDataNoOutputCell(); // チャージチケット利用
			goodsGroupTable.addCell(dR16C5);
		}

		goodsGroupTable.setHeaderRows(1);
		goodsGroupTable.setTotalWidth(REPORT_TABLE_WIDTH);
		goodsGroupTable.setLockedWidth(true);
		goodsGroupTable.setSpacingAfter(TABLE_SPACING_AFTER);


		// 売掛集計
		PdfPTable receivableTable = new PdfPTable(4);
		int receivableTable_width[] = { 2, 1, 1, 1 };
		receivableTable.setWidths(receivableTable_width);

		PdfPCell receivableTitle = new PdfPCell(new Phrase("売掛集計", font_gm));
		receivableTitle.setColspan(4);
		receivableTitle.setBackgroundColor(titleColor);
		receivableTitle.setHorizontalAlignment(Element.ALIGN_CENTER);
		receivableTable.addCell(receivableTitle);

		PdfPCell rHead1 = createTitleCell("項目");
		receivableTable.addCell(rHead1);
		PdfPCell rHead2 = createTitleCell("前月残高");
		receivableTable.addCell(rHead2);
		PdfPCell rHead3 = createTitleCell("当月入金");
		receivableTable.addCell(rHead3);
		PdfPCell rHead4 = createTitleCell("当月残高");
		receivableTable.addCell(rHead4);

		PdfPCell rData1 = createDataFieldCell("売掛金");
		receivableTable.addCell(rData1);
		PdfPCell rData2 = createDataAmountCell(salesReportDataTenpoDto.getBeforeReceivable());
		receivableTable.addCell(rData2);
		PdfPCell rData3 = createDataAmountCell(salesReportDataTenpoDto.getPaymentReceivable());
		receivableTable.addCell(rData3);
		PdfPCell rData4 = createDataAmountCell(salesReportDataTenpoDto.getTodayReceivable());
		receivableTable.addCell(rData4);

		receivableTable.setHeaderRows(2);
		receivableTable.setTotalWidth(REPORT_TABLE_WIDTH);
		receivableTable.setLockedWidth(true);
		receivableTable.setSpacingAfter(TABLE_SPACING_AFTER);

		// doc.add(receivableTable);

		// 売掛金入金 金種内訳
		PdfPTable receivablePaymentTable = new PdfPTable(3);
		int receivablePaymentTable_width[] = { 2, 1, 1 };
		receivablePaymentTable.setWidths(receivablePaymentTable_width);

		PdfPCell receivablePaymentTitle = new PdfPCell(new Phrase("売掛金入金 金種内訳", font_gm));
		receivablePaymentTitle.setColspan(4);
		receivablePaymentTitle.setBackgroundColor(titleColor);
		receivablePaymentTitle.setHorizontalAlignment(Element.ALIGN_CENTER);
		receivablePaymentTable.addCell(receivablePaymentTitle);

		PdfPCell rpHead1 = createTitleCell("項目");
		receivablePaymentTable.addCell(rpHead1);
		PdfPCell rpHead2 = createTitleCell("件数");
		receivablePaymentTable.addCell(rpHead2);
		PdfPCell rpHead3 = createTitleCell("金額");
		receivablePaymentTable.addCell(rpHead3);

		PdfPCell rpData1 = createDataFieldCell("現金");
		receivablePaymentTable.addCell(rpData1);
		PdfPCell rpData2 = createDataCounterCell(salesReportDataTenpoDto.getTotalCashCount());
		receivablePaymentTable.addCell(rpData2);
		PdfPCell rpData3 = createDataAmountCell(salesReportDataTenpoDto.getReceivableCash());
		receivablePaymentTable.addCell(rpData3);

		PdfPCell rpData4 = createDataFieldCell("クレジット");
		receivablePaymentTable.addCell(rpData4);
		PdfPCell rpData5 = createDataCounterCell(salesReportDataTenpoDto.getTotalCreditCount());
		receivablePaymentTable.addCell(rpData5);
		PdfPCell rpData6 = createDataAmountCell(salesReportDataTenpoDto.getReceivableCredit());
		receivablePaymentTable.addCell(rpData6);

		PdfPCell rpData7 = createDataFieldCell("金券");
		receivablePaymentTable.addCell(rpData7);
		PdfPCell rpData8 = createDataCounterCell(salesReportDataTenpoDto.getTotalTicketCount());
		receivablePaymentTable.addCell(rpData8);
		PdfPCell rpData9 = createDataAmountCell(salesReportDataTenpoDto.getReceivableTicket());
		receivablePaymentTable.addCell(rpData9);

		PdfPCell rpData10 = createDataFieldCell("送金");
		receivablePaymentTable.addCell(rpData10);
		PdfPCell rpData11 = createDataCounterCell(salesReportDataTenpoDto.getTotalRemittanceCount());
		receivablePaymentTable.addCell(rpData11);
		PdfPCell rpData12 = createDataAmountCell(salesReportDataTenpoDto.getReceivableRemittance());
		receivablePaymentTable.addCell(rpData12);

		PdfPCell rpData13 = createDataFieldCell("振込");
		receivablePaymentTable.addCell(rpData13);
		PdfPCell rpData14 = createDataCounterCell(salesReportDataTenpoDto.getTotalTransferCount());
		receivablePaymentTable.addCell(rpData14);
		PdfPCell rpData15 = createDataAmountCell(salesReportDataTenpoDto.getReceivableTransfer());
		receivablePaymentTable.addCell(rpData15);

		PdfPCell rpData16 = createDataFieldCell("振替");
		receivablePaymentTable.addCell(rpData16);
		PdfPCell rpData17 = createDataCounterCell(salesReportDataTenpoDto.getTotalChangeCount());
		receivablePaymentTable.addCell(rpData17);
		PdfPCell rpData18 = createDataAmountCell(salesReportDataTenpoDto.getReceivableChange());
		receivablePaymentTable.addCell(rpData18);

		receivablePaymentTable.setHeaderRows(2);
		receivablePaymentTable.setTotalWidth(REPORT_TABLE_WIDTH);
		receivablePaymentTable.setLockedWidth(true);
		receivablePaymentTable.setSpacingAfter(TABLE_SPACING_AFTER);

		// 割引集計
		PdfPTable discountTbl = new PdfPTable(3);
		int discountTbl_width[] = { 2, 1, 1 };
		discountTbl.setWidths(discountTbl_width);

		PdfPCell discountTitle = new PdfPCell(new Phrase("割引集計", font_gm));
		discountTitle.setColspan(4);
		discountTitle.setBackgroundColor(titleColor);
		discountTitle.setHorizontalAlignment(Element.ALIGN_CENTER);
		discountTbl.addCell(discountTitle);

		PdfPCell dcHead1 = createTitleCell("項目");
		discountTbl.addCell(dcHead1);
		PdfPCell dcHead2 = createTitleCell("件数");
		discountTbl.addCell(dcHead2);
		PdfPCell dcHead3 = createTitleCell("割引額");
		discountTbl.addCell(dcHead3);

		// 割引ごとに繰り返し
		List<SalesReportDataTenpoDto.TotalDiscountItem> totalDiscountList = salesReportDataTenpoDto
				.getTotalDiscountItems();
		for (SalesReportDataTenpoDto.TotalDiscountItem dsisCountItem : totalDiscountList) {
			PdfPCell dcR1C1 = createDataFieldCell(dsisCountItem.getTotalDiscountName()); // 割引名
			discountTbl.addCell(dcR1C1);
			PdfPCell dcR1C2 = createDataCounterCell(dsisCountItem.getTotalDiscountCount()); // 件数
			discountTbl.addCell(dcR1C2);
			PdfPCell dcR1C3 = createDataAmountCell(dsisCountItem.getTotalDiscountPrice()); // 割引額
			discountTbl.addCell(dcR1C3);
		}

		discountTbl.setHeaderRows(2);
		discountTbl.setTotalWidth(REPORT_TABLE_WIDTH);
		discountTbl.setLockedWidth(true);
		discountTbl.setSpacingAfter(TABLE_SPACING_AFTER);

		// doc.add(discountTbl);

		// アゲイン・キャンセル数
		PdfPTable againcancelTable = null;
		if (!(0 == salesReportDataTenpoDto.getAgainCount() && 0 == salesReportDataTenpoDto.getCancelCount())) {
			againcancelTable = new PdfPTable(2);
			int againcancelTable_width[] = { 1, 1 };
			againcancelTable.setWidths(againcancelTable_width);
			PdfPCell againcancelField = createTitleCell("アゲイン・キャンセル集計");
			againcancelField.setColspan(2);
			againcancelField.setBackgroundColor(titleColor);
			againcancelField.setHorizontalAlignment(Element.ALIGN_CENTER);
			againcancelTable.addCell(againcancelField);

			PdfPCell againcancelRc1 = createTitleCell("アゲイン数");
			againcancelTable.addCell(againcancelRc1);
			PdfPCell againcancelRc2 = createTitleCell("キャンセル数");
			againcancelTable.addCell(againcancelRc2);

			PdfPCell againCell = createDataCell(numFormat.format(salesReportDataTenpoDto.getAgainCount()) + "回");
			againcancelTable.addCell(againCell);
			PdfPCell cancelCell = createDataCell(numFormat.format(salesReportDataTenpoDto.getCancelCount()) + "回");
			againcancelTable.addCell(cancelCell);
		}

		// 消費税
		PdfPTable taxTable = new PdfPTable(4);
		int taxTable_width[] = { 1, 1, 1, 1 };
		taxTable.setWidths(taxTable_width);
		PdfPCell taxField = createTitleCell("預かり消費税");
		taxField.setColspan(4);
		taxField.setBackgroundColor(titleColor);
		taxField.setHorizontalAlignment(Element.ALIGN_CENTER);
		taxTable.addCell(taxField);

		PdfPCell taxRc1 = createTitleCell("税率");
		taxTable.addCell(taxRc1);
		PdfPCell taxRc2 = createTitleCell("内税合計");
		taxTable.addCell(taxRc2);
		PdfPCell taxRc3 = createTitleCell("外税合計");
		taxTable.addCell(taxRc3);
		PdfPCell taxRc4 = createTitleCell("消費税合計");
		taxTable.addCell(taxRc4);

		PdfPCell taxRate = createDataCell(numFormat.format(salesReportDataTenpoDto.getConsumptionTaxRate()) + "%");
		taxTable.addCell(taxRate);
		PdfPCell inTaxTotal = null;
		PdfPCell exTaxTotal = null;
		inTaxTotal = createDataAmountCell(GrNumeric.n2z(salesReportDataTenpoDto.getInConsumptionTax()).longValue());
		exTaxTotal = createDataAmountCell(GrNumeric.n2z(salesReportDataTenpoDto.getExConsumptionTax()).longValue());
		taxTable.addCell(inTaxTotal);
		taxTable.addCell(exTaxTotal);
		PdfPCell taxTotal = createDataAmountCell(salesReportDataTenpoDto.getConsumptionTax());
		taxTable.addCell(taxTotal);

		taxTable.setTotalWidth(REPORT_TABLE_WIDTH);
		taxTable.setLockedWidth(true);
		taxTable.setSpacingAfter(TABLE_SPACING_AFTER);
		taxTable.setHorizontalAlignment(Element.ALIGN_CENTER);

		// doc.add(taxTable);

		// ------------------------------------------------------------------------------------

		// 客数集計
		PdfPTable customerCntTbl = new PdfPTable(4);
		int customerCntTbl_width[] = { 2, 1, 1, 1 };
		customerCntTbl.setWidths(customerCntTbl_width);

		PdfPCell rTitle = new PdfPCell(new Phrase("客数集計", font_gm));
		rTitle.setColspan(4);
		rTitle.setBackgroundColor(titleColor);
		rTitle.setHorizontalAlignment(Element.ALIGN_CENTER);
		customerCntTbl.addCell(rTitle);

		PdfPCell hRc1 = createTitleCell("項目");
		customerCntTbl.addCell(hRc1);
		PdfPCell hRc2 = createTitleCell("客数");
		customerCntTbl.addCell(hRc2);
		PdfPCell hRc3 = createTitleCell("単価");
		customerCntTbl.addCell(hRc3);
		PdfPCell hRc4 = createTitleCell("入客比率");
		customerCntTbl.addCell(hRc4);

		PdfPCell dRr1c1 = createDataFieldCell("総来店客数");
		customerCntTbl.addCell(dRr1c1);
		PdfPCell dRr1c2 = createDataPersonCell(salesReportDataTenpoDto.getTotalVisitorCount());
		customerCntTbl.addCell(dRr1c2);
		PdfPCell dRr1c3 = createDataNoOutputCell();
		customerCntTbl.addCell(dRr1c3);
		PdfPCell dRr1c4 = createDataNoOutputCell();
		customerCntTbl.addCell(dRr1c4);

		PdfPCell dRr2c1 = createDataFieldCell("売上客数");
		customerCntTbl.addCell(dRr2c1);
		PdfPCell dRr2c2 = createDataPersonCell(salesReportDataTenpoDto.getSalesVisitorCount());
		customerCntTbl.addCell(dRr2c2);
		PdfPCell dRr2c3 = createDataUnitPriceCell(salesReportDataTenpoDto.getSalesVisitorUnitPrice());
		customerCntTbl.addCell(dRr2c3);
		PdfPCell dRr2c4 = createDataNoOutputCell();
		customerCntTbl.addCell(dRr2c4);

		PdfPCell dRr21c1 = createDataFieldCell("LiveMembers登録客数");
		customerCntTbl.addCell(dRr21c1);
		PdfPCell dRr21c2 = createDataPersonCell(
				Long.parseLong(salesReportDataTenpoDto.getKokyakuRegistCountOfLm().toString()));
		customerCntTbl.addCell(dRr21c2);
		PdfPCell dRr21c3 = createDataNoOutputCell();
		customerCntTbl.addCell(dRr21c3);
		PdfPCell dRr21c4 = createDataNoOutputCell();
		customerCntTbl.addCell(dRr21c4);

		PdfPCell dRr23c1 = createDataFieldCell("LiveMembers登録客数\n(累計)");
		customerCntTbl.addCell(dRr23c1);
		PdfPCell dRr23c2 = createDataPersonCell(
				Long.parseLong(salesReportDataTenpoDto.getKokyakuRegistSummaryOfLm().toString()));
		customerCntTbl.addCell(dRr23c2);
		PdfPCell dRr23c3 = createDataNoOutputCell();
		customerCntTbl.addCell(dRr23c3);
		PdfPCell dRr23c4 = createDataNoOutputCell();
		customerCntTbl.addCell(dRr23c4);

		PdfPCell dRr22c1 = createDataFieldCell("メール登録客数");
		customerCntTbl.addCell(dRr22c1);
		PdfPCell dRr22c2 = createDataPersonCell(
				Long.parseLong(salesReportDataTenpoDto.getMailRegistCount().toString()));
		customerCntTbl.addCell(dRr22c2);
		PdfPCell dRr22c3 = createDataNoOutputCell();
		customerCntTbl.addCell(dRr22c3);
		PdfPCell dRr22c4 = createDataNoOutputCell();
		customerCntTbl.addCell(dRr22c4);

		PdfPCell dRr24c1 = createDataFieldCell("メール登録客数\n(累計)");
		customerCntTbl.addCell(dRr24c1);
		PdfPCell dRr24c2 = createDataPersonCell(
				Long.parseLong(salesReportDataTenpoDto.getMailRegistSummary().toString()));
		customerCntTbl.addCell(dRr24c2);
		PdfPCell dRr24c3 = createDataNoOutputCell();
		customerCntTbl.addCell(dRr24c3);
		PdfPCell dRr24c4 = createDataNoOutputCell();
		customerCntTbl.addCell(dRr24c4);

		PdfPCell hRc5 = createTitleCell("新規・リピート別");
		customerCntTbl.addCell(hRc5);
		PdfPCell hRc6 = createTitleCell("客数");
		customerCntTbl.addCell(hRc6);
		PdfPCell hRc7 = createTitleCell("単価");
		customerCntTbl.addCell(hRc7);
		PdfPCell hRc8 = createTitleCell("入客比率/総来店客数");
		customerCntTbl.addCell(hRc8);

		PdfPCell dRr9c1 = createDataFieldCell("新規客数");
		customerCntTbl.addCell(dRr9c1);
		PdfPCell dRr9c2 = createDataPersonCell(salesReportDataTenpoDto.getNewCustomertCount());
		customerCntTbl.addCell(dRr9c2);
		PdfPCell dRr9c3 = createDataUnitPriceCell(salesReportDataTenpoDto.getNewCustomertUnitPrice());
		customerCntTbl.addCell(dRr9c3);
		PdfPCell dRr9c4 = createDataPercentCell(salesReportDataTenpoDto.getNewCustomertCountRate());
		customerCntTbl.addCell(dRr9c4);

		PdfPCell dRr10c1 = createDataFieldCell("リピート客数");
		customerCntTbl.addCell(dRr10c1);
		PdfPCell dRr10c2 = createDataPersonCell(salesReportDataTenpoDto.getRepeatCustomertCount());
		customerCntTbl.addCell(dRr10c2);
		PdfPCell dRr10c3 = createDataUnitPriceCell(salesReportDataTenpoDto.getRepeatCustomertUnitPrice());
		customerCntTbl.addCell(dRr10c3);
		PdfPCell dRr10c4 = createDataPercentCell(salesReportDataTenpoDto.getRepeatCustomertCountRate());
		customerCntTbl.addCell(dRr10c4);

		PdfPCell hRc9 = createTitleCell("性別別");
		customerCntTbl.addCell(hRc9);
		PdfPCell hRc10 = createTitleCell("客数");
		customerCntTbl.addCell(hRc10);
		PdfPCell hRc11 = createTitleCell("単価");
		customerCntTbl.addCell(hRc11);
		PdfPCell hRc12 = createTitleCell("入客比率/総来店客数");
		customerCntTbl.addCell(hRc12);

		PdfPCell dRr11c1 = createDataFieldCell("女性客");
		customerCntTbl.addCell(dRr11c1);
		PdfPCell dRr11c2 = createDataPersonCell(salesReportDataTenpoDto.getSexFemaleCount());
		customerCntTbl.addCell(dRr11c2);
		PdfPCell dRr11c3 = createDataUnitPriceCell(salesReportDataTenpoDto.getSexFemaleUnitPrice());
		customerCntTbl.addCell(dRr11c3);
		PdfPCell dRr11c4 = createDataPercentCell(salesReportDataTenpoDto.getSexFemaleCountRate());
		customerCntTbl.addCell(dRr11c4);

		PdfPCell dRr12c1 = createDataFieldCell("男性客");
		customerCntTbl.addCell(dRr12c1);
		PdfPCell dRr12c2 = createDataPersonCell(salesReportDataTenpoDto.getSexManCount());
		customerCntTbl.addCell(dRr12c2);
		PdfPCell dRr12c3 = createDataUnitPriceCell(salesReportDataTenpoDto.getSexManUnitPrice());
		customerCntTbl.addCell(dRr12c3);
		PdfPCell dRr12c4 = createDataPercentCell(salesReportDataTenpoDto.getSexManCountRate());
		customerCntTbl.addCell(dRr12c4);

		PdfPCell dRr13c1 = createDataFieldCell("性別不明客");
		customerCntTbl.addCell(dRr13c1);
		PdfPCell dRr13c2 = createDataPersonCell(salesReportDataTenpoDto.getSexOtherCount());
		customerCntTbl.addCell(dRr13c2);
		PdfPCell dRr13c3 = createDataUnitPriceCell(salesReportDataTenpoDto.getSexOtherUnitPrice());
		customerCntTbl.addCell(dRr13c3);
		PdfPCell dRr13c4 = createDataPercentCell(salesReportDataTenpoDto.getSexOtherCountRate());
		customerCntTbl.addCell(dRr13c4);

		PdfPCell hRc13 = createTitleCell("売上区分別");
		customerCntTbl.addCell(hRc13);
		PdfPCell hRc14 = createTitleCell("客数");
		customerCntTbl.addCell(hRc14);
		PdfPCell hRc15 = createTitleCell("単価");
		customerCntTbl.addCell(hRc15);
		PdfPCell hRc16 = createTitleCell("入客比率/売上客数");
		customerCntTbl.addCell(hRc16);

		PdfPCell dRr5c1 = createDataFieldCell("指名技術客数\n（チケット別）");
		customerCntTbl.addCell(dRr5c1);
		PdfPCell dRr5c2 = createDataPersonCell(salesReportDataTenpoDto.getNominateTechCount());
		customerCntTbl.addCell(dRr5c2);
		PdfPCell dRr5c3 = createDataUnitPriceCell(salesReportDataTenpoDto.getNominateTechUnitPrice());
		customerCntTbl.addCell(dRr5c3);
		PdfPCell dRr5c4 = createDataPercentCell(salesReportDataTenpoDto.getNominateTechCountRate());
		customerCntTbl.addCell(dRr5c4);

		PdfPCell dRr6c1 = createDataFieldCell("フリー技術客数\n（チケット別）");
		customerCntTbl.addCell(dRr6c1);
		PdfPCell dRr6c2 = createDataPersonCell(salesReportDataTenpoDto.getFreeTechCount());
		customerCntTbl.addCell(dRr6c2);
		PdfPCell dRr6c3 = createDataUnitPriceCell(salesReportDataTenpoDto.getFreeTechUnitPrice());
		customerCntTbl.addCell(dRr6c3);
		PdfPCell dRr6c4 = createDataPercentCell(salesReportDataTenpoDto.getFreeTechCountRate());
		customerCntTbl.addCell(dRr6c4);

		PdfPCell dRr7c1 = createDataFieldCell("店販客数");
		customerCntTbl.addCell(dRr7c1);
		PdfPCell dRr7c2 = createDataPersonCell(salesReportDataTenpoDto.getStoreSellCount());
		customerCntTbl.addCell(dRr7c2);
		PdfPCell dRr7c3 = createDataUnitPriceCell(salesReportDataTenpoDto.getStoreSellUnitPrice());
		customerCntTbl.addCell(dRr7c3);
		PdfPCell dRr7c4 = createDataPercentCell(salesReportDataTenpoDto.getStoreSellCountRate());
		customerCntTbl.addCell(dRr7c4);

		PdfPCell dRr8c1 = createDataFieldCell("社販利用スタッフ数");
		customerCntTbl.addCell(dRr8c1);
		PdfPCell dRr8c2 = createDataPersonCell(salesReportDataTenpoDto.getCompanySalesCount());
		customerCntTbl.addCell(dRr8c2);
		PdfPCell dRr8c3 = createDataUnitPriceCell(salesReportDataTenpoDto.getCompanySalesUnitPrice());
		customerCntTbl.addCell(dRr8c3);
		PdfPCell dRr8c4 = createDataPercentCell(salesReportDataTenpoDto.getCompanySalesCountRate());
		customerCntTbl.addCell(dRr8c4);

		PdfPCell dRr4c1 = createDataFieldCell("チケット販売客数");
		customerCntTbl.addCell(dRr4c1);
		PdfPCell dRr4c2 = createDataPersonCell(salesReportDataTenpoDto.getTicketSalesCount());
		customerCntTbl.addCell(dRr4c2);
		PdfPCell dRr4c3 = createDataUnitPriceCell(salesReportDataTenpoDto.getTicketSalesUnitPrice());
		customerCntTbl.addCell(dRr4c3);
		PdfPCell dRr4c4 = createDataPercentCell(salesReportDataTenpoDto.getTicketSalesCountRate());
		customerCntTbl.addCell(dRr4c4);

		PdfPCell dRr3c1 = createDataFieldCell("チケット利用客数");
		customerCntTbl.addCell(dRr3c1);
		PdfPCell dRr3c2 = createDataPersonCell(salesReportDataTenpoDto.getUseTicketCount());
		customerCntTbl.addCell(dRr3c2);
		PdfPCell dRr3c3 = createDataUnitPriceCell(salesReportDataTenpoDto.getUseTicketUnitPrice());
		customerCntTbl.addCell(dRr3c3);
		PdfPCell dRr3c4 = createDataNoOutputCell();
		customerCntTbl.addCell(dRr3c4);

		customerCntTbl.setHeaderRows(1);
		customerCntTbl.setTotalWidth(REPORT_TABLE_WIDTH);
		customerCntTbl.setLockedWidth(true);
		customerCntTbl.setSpacingAfter(TABLE_SPACING_AFTER);

		// doc.add(customerCntTbl);

		// チケット集計
		PdfPTable useTicketTbl = new PdfPTable(3);
		int useTicketTbl_width[] = { 1, 1, 1 };
		useTicketTbl.setWidths(useTicketTbl_width);

		PdfPCell useTicketTitle = new PdfPCell(new Phrase("チケット集計", font_gm));
		useTicketTitle.setColspan(3);
		useTicketTitle.setBackgroundColor(titleColor);
		useTicketTitle.setHorizontalAlignment(Element.ALIGN_CENTER);
		useTicketTbl.addCell(useTicketTitle);

		PdfPCell utHead2 = createTitleCell(salesReportDataTenpoDto.getMaeuke().getTicketTitleOfUriageMaeuke());
		useTicketTbl.addCell(utHead2);
		PdfPCell utHead3 = createTitleCell("内税");
		useTicketTbl.addCell(utHead3);
		PdfPCell utHead4 = createTitleCell("売上比率");
		useTicketTbl.addCell(utHead4);

		PdfPCell dR18C2 = createDataAmountCell(salesReportDataTenpoDto.getSellTicketSalesTotal()); // 売上合計
		useTicketTbl.addCell(dR18C2);
		PdfPCell dR18C3 = createDataAmountCell(salesReportDataTenpoDto.getSellTicketTaxTotal()); // 消費税合計
		useTicketTbl.addCell(dR18C3);
		PdfPCell dR18C4 = createDataPercentCell(salesReportDataTenpoDto.getSellTicketRateTotal()); // 売上比率合計
		useTicketTbl.addCell(dR18C4);

		PdfPCell utHead6 = createTitleCell("当月利用件数");
		useTicketTbl.addCell(utHead6);
		PdfPCell utHead7 = createTitleCell("当月利用額");
		useTicketTbl.addCell(utHead7);
		PdfPCell utHead8 = createTitleCell("未消化残高");
		useTicketTbl.addCell(utHead8);

		PdfPCell utData2 = createDataCounterCell(salesReportDataTenpoDto.getUsedTicketCountTotal()); // 利用件数合計
		useTicketTbl.addCell(utData2);
		PdfPCell utData3 = createDataAmountCell(salesReportDataTenpoDto.getUsedTicketPriceTotal()); // 利用額合計
		useTicketTbl.addCell(utData3);
		PdfPCell utData4 = createDataAmountCell(salesReportDataTenpoDto.getUsedTicketReceivableTotal()); // 本日残高合計
		useTicketTbl.addCell(utData4);

		useTicketTbl.setHeaderRows(1);
		useTicketTbl.setTotalWidth(REPORT_TABLE_WIDTH);
		useTicketTbl.setLockedWidth(true);
		useTicketTbl.setSpacingAfter(TABLE_SPACING_AFTER);

		// doc.add(useTicketTbl);

		// 社販集計
		PdfPTable companyGoodsTbl = new PdfPTable(4);
		int companyGoodsTbl_width[] = { 2, 1, 1, 1 };
		companyGoodsTbl.setWidths(companyGoodsTbl_width);

		PdfPCell companyGoodsTitle = new PdfPCell(new Phrase("社販集計", font_gm));
		companyGoodsTitle.setColspan(4);
		companyGoodsTitle.setBackgroundColor(titleColor);
		companyGoodsTitle.setHorizontalAlignment(Element.ALIGN_CENTER);
		companyGoodsTbl.addCell(companyGoodsTitle);

		PdfPCell hCdType4 = createTitleCell("商品グループ");
		companyGoodsTbl.addCell(hCdType4);
		PdfPCell hCdType5 = createTitleCell("売上");
		companyGoodsTbl.addCell(hCdType5);
		PdfPCell hCdType6 = createTitleCell("内税");
		companyGoodsTbl.addCell(hCdType6);
		PdfPCell hCdType7 = createTitleCell("売上比率");
		companyGoodsTbl.addCell(hCdType7);

		// 社販商品グループごとに繰り返し
		List<SalesReportDataTenpoDto.GroupSalesItem> companyGoodsGroupList = salesReportDataTenpoDto
				.getCompanyGoodsGroupItems();
		for (SalesReportDataTenpoDto.GroupSalesItem grpSalesItem : companyGoodsGroupList) {
			PdfPCell dR17C1 = createDataFieldCell(grpSalesItem.getSellGroupName()); // 社販
																					// 商品グループ名
			companyGoodsTbl.addCell(dR17C1);
			PdfPCell dR17C2 = createDataAmountCell(grpSalesItem.getSellGroupSales()); // 売上
			companyGoodsTbl.addCell(dR17C2);
			PdfPCell dR17C3 = createDataAmountCell(grpSalesItem.getSellGroupTax()); // 消費税
			companyGoodsTbl.addCell(dR17C3);
			PdfPCell dR17C4 = createDataPercentCell(grpSalesItem.getSellGroupRate()); // 売上比率
			companyGoodsTbl.addCell(dR17C4);
		}
		if (0 == companyGoodsGroupList.size()) {
			PdfPCell dR17C1 = createDataNoOutputCell(); // 社販 商品グループ名
			companyGoodsTbl.addCell(dR17C1);
			PdfPCell dR17C2 = createDataNoOutputCell(); // 売上
			companyGoodsTbl.addCell(dR17C2);
			PdfPCell dR17C3 = createDataNoOutputCell(); // 消費税
			companyGoodsTbl.addCell(dR17C3);
			PdfPCell dR17C4 = createDataNoOutputCell(); // 売上比率
			companyGoodsTbl.addCell(dR17C4);
		}

		companyGoodsTbl.setHeaderRows(2);
		companyGoodsTbl.setTotalWidth(REPORT_TABLE_WIDTH);
		companyGoodsTbl.setLockedWidth(true);
		companyGoodsTbl.setSpacingAfter(TABLE_SPACING_AFTER);

		// doc.add(companyGoodsTbl);

		// クレジット・電子マネー会社別売上集計
		PdfPTable cardTypeTbl = new PdfPTable(3);
		int cardTypeTbl_width[] = { 2, 1, 1 };
		cardTypeTbl.setWidths(cardTypeTbl_width);

		PdfPCell cardTitle = new PdfPCell(new Phrase("クレジット・電子マネー会社別売上集計", font_gm));
		cardTitle.setColspan(4);
		cardTitle.setBackgroundColor(titleColor);
		cardTitle.setHorizontalAlignment(Element.ALIGN_CENTER);
		cardTypeTbl.addCell(cardTitle);

		PdfPCell hCdType1 = createTitleCell("会社名");
		cardTypeTbl.addCell(hCdType1);
		PdfPCell hCdType2 = createTitleCell("件数");
		cardTypeTbl.addCell(hCdType2);
		PdfPCell hCdType3 = createTitleCell("金額");
		cardTypeTbl.addCell(hCdType3);

		// カード会社ごとに繰り返し
		List<SalesReportDataTenpoDto.CardItem> cardList = salesReportDataTenpoDto.getCardItems();
		for (SalesReportDataTenpoDto.CardItem cardItem : cardList) {
			PdfPCell cdRr1c1 = createDataFieldCell(cardItem.getUsedCardName()); // カード名
			cardTypeTbl.addCell(cdRr1c1);
			PdfPCell cdRr1c2 = createDataCounterCell(cardItem.getUsedCardCount());
			cardTypeTbl.addCell(cdRr1c2);
			PdfPCell cdRr1c3 = createDataAmountCell(cardItem.getUsedCardPrice());
			cardTypeTbl.addCell(cdRr1c3);
		}
		if (0 == cardList.size()) {
			PdfPCell cdRr1c1 = createDataNoOutputCell(); // カード名
			cardTypeTbl.addCell(cdRr1c1);
			PdfPCell cdRr1c2 = createDataNoOutputCell();
			cardTypeTbl.addCell(cdRr1c2);
			PdfPCell cdRr1c3 = createDataNoOutputCell();
			cardTypeTbl.addCell(cdRr1c3);
		}

		cardTypeTbl.setHeaderRows(2);
		cardTypeTbl.setTotalWidth(REPORT_TABLE_WIDTH);
		cardTypeTbl.setLockedWidth(true);
		cardTypeTbl.setSpacingAfter(TABLE_SPACING_AFTER);

		// doc.add(cardTypeTbl);

		// アプローチ集計
		PdfPTable approachTbl = new PdfPTable(4);
		int approachTbl_width[] = { 2, 1, 1, 1 };
		approachTbl.setWidths(approachTbl_width);

		PdfPCell aprchTitle = new PdfPCell(new Phrase("アプローチ集計", font_gm));
		aprchTitle.setColspan(4);
		aprchTitle.setBackgroundColor(titleColor);
		aprchTitle.setHorizontalAlignment(Element.ALIGN_CENTER);
		approachTbl.addCell(aprchTitle);

		PdfPCell hAprch1 = createTitleCell("アプローチ商品");
		approachTbl.addCell(hAprch1);
		PdfPCell hAprch4 = createTitleCell("アプローチ件数");
		approachTbl.addCell(hAprch4);
		PdfPCell hAprch2 = createTitleCell("成約件数");
		approachTbl.addCell(hAprch2);
		PdfPCell hAprch3 = createTitleCell("未成約件数");
		approachTbl.addCell(hAprch3);

		// アプローチ商品ごとに繰り返し
		List<SalesReportDataTenpoDto.ApproachItem> approachList = salesReportDataTenpoDto.getApproachItems();
		for (SalesReportDataTenpoDto.ApproachItem appItem : approachList) {
			PdfPCell apRr1c1 = createDataFieldCell(appItem.getApproachGoodsName()); // アプローチ商品名
			approachTbl.addCell(apRr1c1);
			PdfPCell apRr1c4 = createDataCounterCell(appItem.getApproachTotalCount()); // アプローチ件数
			approachTbl.addCell(apRr1c4);
			PdfPCell apRr1c2 = createDataCounterCell(appItem.getApproachContractCount()); // 成約件数
			approachTbl.addCell(apRr1c2);
			PdfPCell apRr1c3 = createDataCounterCell(appItem.getApproachNocontractCount()); // 未成約件数
			approachTbl.addCell(apRr1c3);
		}
		if (0 == approachList.size()) {
			PdfPCell apRr1c1 = createDataNoOutputCell(); // アプローチ商品名
			approachTbl.addCell(apRr1c1);
			PdfPCell apRr1c4 = createDataNoOutputCell(); // アプローチ件数
			approachTbl.addCell(apRr1c4);
			PdfPCell apRr1c2 = createDataNoOutputCell(); // 成約件数
			approachTbl.addCell(apRr1c2);
			PdfPCell apRr1c3 = createDataNoOutputCell(); // 未成約件数
			approachTbl.addCell(apRr1c3);
		}

		approachTbl.setHeaderRows(2);
		approachTbl.setTotalWidth(REPORT_TABLE_WIDTH);
		approachTbl.setLockedWidth(true);
		approachTbl.setSpacingAfter(TABLE_SPACING_AFTER);

		// doc.add(approachTbl);

		// 滞在時間集計
		PdfPTable stayTimeTbl = new PdfPTable(3);
		int stayTimeTbl_width[] = { 1, 1, 1 };
		stayTimeTbl.setWidths(stayTimeTbl_width);

		PdfPCell stayTimeTitle = new PdfPCell(new Phrase("滞在時間集計", font_gm));
		stayTimeTitle.setColspan(3);
		stayTimeTitle.setBackgroundColor(titleColor);
		stayTimeTitle.setHorizontalAlignment(Element.ALIGN_CENTER);
		stayTimeTbl.addCell(stayTimeTitle);

		PdfPCell hstayTime1 = createTitleCell("お客様滞在時間合計");
		stayTimeTbl.addCell(hstayTime1);
		PdfPCell hstayTime2 = createTitleCell("施術目安時間合計");
		stayTimeTbl.addCell(hstayTime2);
		PdfPCell hstayTime3 = createTitleCell("滞在時間合計－施術目安時間合計");
		stayTimeTbl.addCell(hstayTime3);

		if (null == salesReportDataTenpoDto.getStayTimeTotal()) {
			PdfPCell stayTimec1 = createDataNoOutputCell();
			stayTimeTbl.addCell(stayTimec1);
			PdfPCell stayTimec2 = createDataNoOutputCell();
			stayTimeTbl.addCell(stayTimec2);
			PdfPCell stayTimec3 = createDataNoOutputCell();
			stayTimeTbl.addCell(stayTimec3);
		} else {
			PdfPCell stayTimec1 = createDataMinutesCell(salesReportDataTenpoDto.getStayTimeTotal());
			stayTimeTbl.addCell(stayTimec1);
			PdfPCell stayTimec2 = createDataMinutesCell(salesReportDataTenpoDto.getStayTimeStandard());
			stayTimeTbl.addCell(stayTimec2);
			PdfPCell stayTimec3 = createDataMinutesCell(salesReportDataTenpoDto.getStayTimeDiff());
			stayTimeTbl.addCell(stayTimec3);
		}

		stayTimeTbl.setHeaderRows(2);
		stayTimeTbl.setTotalWidth(REPORT_TABLE_WIDTH);
		stayTimeTbl.setLockedWidth(true);
		stayTimeTbl.setSpacingAfter(TABLE_SPACING_AFTER);

		// -----------------------------------------------------------------

		ColumnText columnText = new ColumnText(pdfwriter.getDirectContent());
		// Column definition
		float[][] x = { { doc.left(), doc.left() + TABLE_COLUMN_WIDTH },
				{ doc.right() - TABLE_COLUMN_WIDTH, doc.right() } };

		columnText.addElement(tableLeft); // 売上集計
		if (taxGroupViewFlag) {
			columnText.addElement(taxGroupTable); // 税率グループ別売上
		}
		columnText.addElement(goodsGroupTable); // 商品グループ別売上
		columnText.addElement(receivableTable); // 売掛集計
		columnText.addElement(receivablePaymentTable); // 売掛金入金 金種内訳
		columnText.addElement(discountTbl); // 割引集計
		if (null != againcancelTable)
			columnText.addElement(againcancelTable); // アゲイン・キャンセル数
		columnText.addElement(taxTable); // 預かり消費税
		columnText.addElement(customerCntTbl); // 客数集計
		columnText.addElement(useTicketTbl); // チケット利用管理
		columnText.addElement(companyGoodsTbl); // 社販集計
		columnText.addElement(cardTypeTbl); // カード会社別売上
		columnText.addElement(approachTbl); // アプローチ管理
		columnText.addElement(stayTimeTbl); // 滞在時間管理

		int count = 0;
		float height = titleTable.getTotalHeight();

		int status = ColumnText.START_COLUMN;
		// render the column as long as it has content
		while (ColumnText.hasMoreText(status)) {
			// set the dimensions of the current column
			columnText.setSimpleColumn(x[count][0], doc.bottom(), x[count][1],
					doc.top() - height - TABLE_SPACING_AFTER);

			// render as much content as possible
			status = columnText.go();

			// go to a new page if you've reached the last column
			if (++count > 1) {
				count = 0;
				doc.newPage();
			}
		}
		doc.newPage();

		doc.close();

		return dir;
	}

	/**
	 * 商品グループごとチャージチケット利用額取得
	 *
	 * @author kakuta
	 *
	 * @param companyCd
	 *            会社コード
	 * @param officeCd
	 *            店舗コード
	 * @param goodsGroup
	 *            商品グループ
	 * @param startTs
	 *            期間開始日付
	 * @param endTs
	 *            期間終了日付
	 * @return 商品グループごとチャージチケット利用額
	 */
	public Long selectGroupChargeTicketsUsedRange(Integer companyCd, Integer officeCd, String goodsGroup,
			Timestamp startTs, Timestamp endTs) {
		return GrNumeric.convNull(this.salesTenpoFormDao.selectGroupChargeTicketsUsedRange(companyCd, officeCd,
				goodsGroup, startTs, endTs), 0L);
	}

}
