/**
 * 売上管理
 * 担当-報告 ロジック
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

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.SalesReportTantouDao;
import jp.co.groony.hm.dao.SalesStaffDao;
import jp.co.groony.hm.dao.SalesStaffHelpDailySummaryDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HaUserAttendanceDto;
import jp.co.groony.hm.dto.SalesReportTantouDto;
import jp.co.groony.hm.dto.SalesStaffHelpDailySummaryDto;
import jp.co.groony.hm.logic.HaUserAttendanceLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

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

/**
 * 担当-報告
 *
 * @author abe
 */

public class Hmma021D2Logic extends Hmma021Logic {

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

	/**
	 * 店舗ごとチケット期限切れ帳票 Dao
	 */
	public SalesReportTicketExpiredDao salesReportTicketExpiredDao;

	/**
	 *
	 */
	public SalesStaffDao salesStaffDao;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 消費税率
	 */
	public ConsumptionTaxRateDao consumptionTaxRateDao;

	/**
	 * 担当ごと帳票出力用Dao
	 */
	public SalesReportTantouDao salesReportTantouDao;

	/**
	 * 店舗グループマッピングDao
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

	// /**
	// * 店舗グループ用Dao
	// */
	// public TenpoGroupDao tenpoGroupDao;

	/**
	 * 日別担当別ヘルプ売上集計DAO
	 */
	public SalesStaffHelpDailySummaryDao salesStaffHelpDailySummaryDao;

	// /*----------------------------------------------*/
	// /* メソッド */
	// /*----------------------------------------------*/
	// /**
	// * ユーザリストをフォーム用リストで作成
	// * @param 会社コード
	// * @param オフィスコード
	// * @param 対象 開始日付(月初日付)
	// * @param 対象 終了日付(月末日付)
	// * @return フォーム用リスト
	// */
	// public List<FormListDto> getHaUserNameFormList(final Integer companyCd,
	// final Integer officeCd, Timestamp startMonth, Timestamp endMonth) {
	//
	// /* Change start n.shinki 担当別営業報告スタッフ表示 */
	//// List<HansokuUserDto> hansokuUserDtoList =
	// hansokuUserDao.selectByOfficeCd(companyCd, officeCd, 0, 99999999);
	//// hansokuUserDtoList.addAll(hansokuUserDao.selectHelpUserExistSales(companyCd,
	// officeCd, startMonth, endMonth));
	// List<HansokuUserDto> hansokuUserDtoList =
	// hansokuUserDao.selectByOfficeCdAndSales(companyCd, officeCd, startMonth,
	// endMonth, 0, 99999999);
	// /* Change start n.shinki 担当別営業報告スタッフ表示 */
	//
	// ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
	// for(HansokuUserDto hansokuUserDto : (List<HansokuUserDto>)
	// hansokuUserDtoList)
	// {
	// TenpoGroupDto tenpoGroupDto =
	// tenpoGroupDao.selectById(hansokuUserDto.getTenpoGroupNo());
	// if(tenpoGroupDto != null && tenpoGroupDto.getOyaTenpoGroupNo() == null) {
	// // ユーザーの所属店舗が店舗グループでない場合
	// final FormListDto fldto = new FormListDto(hansokuUserDto.getHaUserName(),
	// hansokuUserDto.getHaUserId());
	// formList.add(fldto);
	// }
	// }
	//
	// return formList;
	// }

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
	 * ユーザ職種名 取得
	 *
	 * @param 会社コード
	 * @param ユーザID
	 * @return 職種名
	 */
	public String selectUserRoleName(Integer companyCd, String haUserId) {

		String userRoleName = this.salesReportTantouDao.selectUserRoleName(companyCd, haUserId);

		return userRoleName;
	}

	// ### 7.2 売上データ
	/**
	 * 担当者ごとの月次 総売上 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総売上金額
	 */
	public Long selectTotalSalesMonths(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate,
			String haUserId) {

		Long totalSales = this.salesReportTantouDao.selectTotalSalesMonths(companyCd, officeCd, startDate, endDate,
				haUserId);

		return totalSales;
	}

	/**
	 * 担当者ごとの月次 総客数 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総客数
	 */
	public Long selectTotalSalesCustomerCount(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId) {

		Long totalCount = this.salesReportTantouDao.selectTotalSalesCustomerCount(companyCd, officeCd, startDate,
				endDate, haUserId);

		return totalCount;
	}

	/**
	 * 担当者ごとの月次 総割引額 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総割引金額
	 */
	public Long selectTotalSalesDiscount(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate,
			String haUserId) {

		Long totalDiscount = this.salesReportTantouDao.selectTotalSalesDiscount(companyCd, officeCd, startDate, endDate,
				haUserId);

		return totalDiscount;
	}

	/**
	 * 担当者ごとの月次 売掛金残 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 売掛金残額
	 */
	public Long selectTotalSalesReceivable(Integer companyCd, Integer officeCd, Timestamp endDate, String haUserId) {

		Long totalReceivable = this.salesReportTantouDao.selectTotalSalesReceivable(companyCd, officeCd, endDate,
				haUserId);

		return totalReceivable;
	}

	// ### 7.3 チケット利用
	/**
	 * 担当者ごとの月次 総チケット利用額 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総チケット利用額
	 */
	public Long selectTotalSalesUsedTicket(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate,
			String haUserId) {

		Long ticketSaleUsed = this.salesReportTantouDao.selectTotalSalesUsedTicket(companyCd, officeCd, startDate,
				endDate, haUserId);

		return ticketSaleUsed;
	}

	/**
	 * 担当者ごとの月次 指名あり 総チケット利用額 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総チケット利用額
	 */
	public Long selectTotalSalesUsedTicketNominate(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId) {

		Long ticketSaleUsed = this.salesReportTantouDao.selectTotalSalesUsedTicketNominate(companyCd, officeCd,
				startDate, endDate, haUserId);

		return ticketSaleUsed;
	}

	/**
	 * 担当者ごとの月次 指名なし 総チケット利用額 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総チケット利用額
	 */
	public Long selectTotalSalesUsedTicketFree(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId) {

		Long ticketSaleUsed = this.salesReportTantouDao.selectTotalSalesUsedTicketFree(companyCd, officeCd, startDate,
				endDate, haUserId);

		return ticketSaleUsed;
	}

	/**
	 * 担当者ごとの月次 総チケット利用客数 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総チケット利用客数
	 */
	public Long selectTotalSalesUsedTicketCount(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId) {

		Long ticketHeadCount = this.salesReportTantouDao.selectTotalSalesUsedTicketCount(companyCd, officeCd, startDate,
				endDate, haUserId);

		return ticketHeadCount;
	}

	/**
	 * 担当者ごとの月次 指名あり 総チケット利用客数 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総チケット利用客数
	 */
	public Long selectTotalSalesUsedTicketNominateCount(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId) {

		Long ticketHeadCount = this.salesReportTantouDao.selectTotalSalesUsedTicketNominateCount(companyCd, officeCd,
				startDate, endDate, haUserId);

		return ticketHeadCount;
	}

	/**
	 * 担当者ごとの月次 指名なし 総チケット利用客数 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総チケット利用客数
	 */
	public Long selectTotalSalesUsedTicketFreeCount(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId) {

		Long ticketHeadCount = this.salesReportTantouDao.selectTotalSalesUsedTicketFreeCount(companyCd, officeCd,
				startDate, endDate, haUserId);

		return ticketHeadCount;
	}

	// ### 7.4 店販売上
	/**
	 * 担当者ごとの月次 総店販売上, 店販客数 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総店販売上, 店販客数
	 */
	public SalesReportTantouDto selectTotalSalesSellMonths(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId) {

		SalesReportTantouDto salesReportTantouDto = this.salesReportTantouDao.selectTotalSalesSellMonths(companyCd,
				officeCd, startDate, endDate, haUserId);

		return salesReportTantouDto;
	}

	// ### 7.5 技術別
	/**
	 * 担当者ごとの月次 総技術売上, 技術客数 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総技術売上, 技術客数(nullの場合もありえる)
	 */
	public SalesReportTantouDto selectTotalSalesTechMonths(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId) {

		SalesReportTantouDto salesReportTantouDto = this.salesReportTantouDao.selectTotalSalesTechMonths(companyCd,
				officeCd, startDate, endDate, haUserId);

		return salesReportTantouDto;
	}

	// ### 7.6 指名別技術
	/**
	 * 担当者ごとの月次 指名技術売上, 指名料金売上, 指名客数 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 指名技術売上, 指名料金売上, 指名客数
	 */
	public SalesReportTantouDto selectTotalSalesNominateMonths(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId) {

		SalesReportTantouDto salesReportTantouDto = this.salesReportTantouDao.selectTotalSalesNominateMonths(companyCd,
				officeCd, startDate, endDate, haUserId);

		return salesReportTantouDto;
	}

	/**
	 * 入会金または、解約料の取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 担当ユーザID
	 * @param 対象開始日付
	 * @param 対象終了日付
	 * @param 帳票区分
	 * @return 入会金または、解約料
	 */
	public Long selectTotalSalesByReportKbnMonths(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId, String gdsReportKbn) {

		return this.salesReportTantouDao.selectTotalSalesByReportKbnMonths(companyCd, officeCd, startDate, endDate,
				haUserId, gdsReportKbn);

	}

	// ### 7.7 フリー別技術
	/**
	 * 担当者ごとの月次 フリー技術売上, フリー客数 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return フリー技術売上, フリー客数
	 */
	public SalesReportTantouDto selectTotalSalesFreeMonths(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId) {

		SalesReportTantouDto salesReportTantouDto = this.salesReportTantouDao.selectTotalSalesFreeMonths(companyCd,
				officeCd, startDate, endDate, haUserId);

		return salesReportTantouDto;
	}

	// ### 7.8 チケット売上
	/**
	 * 担当者ごとの月次 総チケット売上, チケット客数 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総チケット売上, チケット客数
	 */
	public SalesReportTantouDto selectTotalSalesTicketMonths(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId) {

		SalesReportTantouDto salesReportTantouDto = this.salesReportTantouDao.selectTotalSalesTicketMonths(companyCd,
				officeCd, startDate, endDate, haUserId);

		return salesReportTantouDto;
	}

	// ### 7.9 商品グループ別（全商品グループが対象）
	/**
	 * 担当者ごとの 商品グループ 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 商品グループ
	 */
	public List<GoodsGroupDto> selectTantouGoodsGroup(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId) {

		List<GoodsGroupDto> goodsGroupList = this.salesReportTantouDao.selectTantouGoodsGroup(companyCd, officeCd,
				startDate, endDate, haUserId);

		return goodsGroupList;
	}

	/**
	 * 担当者ごとの月次 商品グループごと売上 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 商品グループごと売上
	 */
	public Long selectGoodsGroupSalesMonths(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate,
			String haUserId, String goodsGroup) {

		Long groupSales = GrNumeric.convNull(this.salesReportTantouDao.selectGoodsGroupSalesMonths(companyCd, officeCd, startDate, endDate,
				haUserId, goodsGroup), 0L);

		return groupSales;
	}

	/**
	 * 担当者ごとの月次 商品グループごと客数 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 商品グループごと客数
	 */
	public Long selectGoodsGroupCountSalesMonths(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate,
			String haUserId, String goodsGroup) {

		Long groupCount = 0L;
		Map<String, Object> map = this.salesReportTantouDao.selectGoodsGroupCountMonths(companyCd, officeCd, startDate, endDate, haUserId, goodsGroup);
		if (map != null && map.get("groupsalescnt") != null) {
			groupCount = (Long)map.get("groupsalescnt");
		}

		return groupCount;
	}

	/**
	 * 担当者ごとの月次 部門ごと売上 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 部門ごと売上
	 */
	public Long selectGoodsSectionSalesMonths(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId, Integer sectionCd) {

		Long groupSales = this.salesReportTantouDao.selectGoodsSectionSalesMonths(companyCd, officeCd, startDate,
				endDate, haUserId, sectionCd);

		return groupSales;
	}

	// ### 7.10 社販 商品グループ別（全商品グループが対象）
	/**
	 * 担当者ごとの 社販 商品グループ 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 社販 商品グループ
	 */
	public List<GoodsGroupDto> selectTantouCompanySalesGoodsGroup(Integer companyCd, Integer officeCd,
			Timestamp startDate, Timestamp endDate, String haUserId) {

		List<GoodsGroupDto> goodsGroupList = this.salesReportTantouDao.selectTantouCompanySalesGoodsGroup(companyCd,
				officeCd, startDate, endDate, haUserId);

		return goodsGroupList;
	}

	/**
	 * 担当者ごとの月次 社販 商品グループごと売上 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 社販 商品グループごと売上
	 */
	public Long selectCompanySalesGoodsGroupSalesMonths(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId, String goodsGroup) {

		Long groupSales = this.salesReportTantouDao.selectCompanySalesGoodsGroupSalesMonths(companyCd, officeCd,
				startDate, endDate, haUserId, goodsGroup);

		return groupSales;
	}

	// ### 7.10.5 次回予約
	/**
	 * 次回予約受付数取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param オフィスコード
	 * @param 対象開始日付
	 * @param 対象終了日付
	 * @param システム日付
	 * @return 次回予約受付数
	 * @author css m.fujiwara
	 * @since 2014.05.27
	 */
	public Integer selectCountNextReserve(Integer companyCd, Integer officeCd, String userId, Date startOpenDate,
			Date endOpenDate) {

		return this.salesReportTantouDao.selectCountNextReserveSalesReport(companyCd, officeCd, userId, startOpenDate,
				endOpenDate);
	}

	/**
	 * 総主担当顧客数取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象開始日付
	 * @param 対象終了日付
	 * @return 総主担当顧客数
	 * @author css m.fujiwara
	 * @since 2014.05.27
	 */
	public Integer selectCountMainTantouSales(Integer companyCd, Integer officeCd, String userId, String startTs,
			String endTs) {

		return this.salesReportTantouDao.selectCountMainTantouSalesSalesReport(companyCd, officeCd, userId, startTs,
				endTs);
	}

	// ### 7.11 再来店率データ
	/**
	 * 再来店分析(3ヶ月 と 12ヶ月の違いは指定する分析開始月が異なるだけ)
	 *
	 * @param companyCd
	 *            会社コード
	 * @param officeCd
	 *            店舗コード
	 * @param haUserId
	 *            販促ユーザID
	 * @param staMonth
	 *            分析開始月
	 * @param endMonth
	 *            分析終了月
	 * @param monthCount
	 *            分析月数
	 * @return 再来店分析データ
	 */
	public List<SalesReportTantouDto> selectRivisitMonths(Integer companyCd, Integer officeCd, Timestamp startMonth,
			Timestamp endMonth, String haUserId) {

		List<SalesReportTantouDto> salesReportTantouList = this.salesReportTantouDao.selectRivisitMonths(companyCd,
				officeCd, startMonth, endMonth, haUserId);

		return salesReportTantouList;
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
	public Integer selectTotalStayTime(Integer companyCd, Integer officeCd, String userId, String startTs,
			String endTs) {

		return this.salesReportTantouDao.selectTotalStayTimeRange(companyCd, officeCd, userId, startTs, endTs);
	}

	/**
	 * 工程のスコア 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 担当コード
	 * @param 集計開始
	 * @param 集計終了
	 * @return スコア
	 */
	public Float getWorkPointTotalMonthly(Integer companyCd, Integer officeCd, String startTs, String endTs,
			String userId) {

		return this.salesStaffDao.getWorkPointTotalMonthly(companyCd, officeCd, userId, startTs, endTs);
	}

	// ### 7.13 ヘルプ売上
	/**
	 * 指定店舗にユーザが所属しているか判定する
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 担当ユーザID
	 * @return 判定結果（True:自店舗/False:他店舗）
	 */
	public boolean getExistUserForSelfOffice(Integer companyCd, Integer officeCd, String haUserId) {

		int existOffice = this.tenpoGroupMappingDao.existByHaUserIdOfficeCd(companyCd, officeCd, haUserId);
		boolean existUserForSelfOffice = existOffice == 0 ? false : true;

		return existUserForSelfOffice;
	}


	/**
	 * ヘルプ日、店舗ごとの売上 取得
	 *
	 * @param 会社コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 日別担当別ヘルプ売上集計リスト
	 */
	public List<SalesStaffHelpDailySummaryDto> selectHelpSalesList(Integer companyCd, Integer officeCd, String stDate,
			String edDate, String haUserId) {
		return this.salesStaffHelpDailySummaryDao.selectList(companyCd, officeCd, stDate, edDate, haUserId);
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
	private String convNumberFormat(Long val) {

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
	 * Floatの数値フォーマット(負数記号は▲を使用)
	 *
	 * @param 変換元数値
	 *            Float
	 * @return フォーマット後の文字列
	 */
	private String convNumberFloatFormat(Float val) {

		boolean minusFlg = false;

		if (0.0F > val) {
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
	 * データ項目セル(数値：Float)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値（Float）
	 * @return PdfPCell
	 */
	private PdfPCell createDataScoreCell(Float num) {
		Float outputNum = num;
		if (null == outputNum)
			outputNum = 0.0F;

		String outputStr = convNumberFloatFormat(outputNum);
		PdfPCell cell = createDataCell(outputStr + "点");
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	/**
	 * PDFファイルの作成(PDFの原点は左下、単位は pixel、解像度は 72dpi(1 inch = 25.4mm)
	 *
	 * @param 帳票タイトル
	 * @param テンプフォルダ
	 * @param 氏名
	 * @param 職種
	 * @param 年月
	 * @param 報告者
	 * @param 作成日
	 * @param 担当者ごと報告データ
	 *
	 * @return テンプフォルダ(絶対パス)
	 * @throws IOException
	 */
	public String createPdf(String title, String tmpFolder, String userName, String userRoleName, String outputMonth,
			String reportUserName, String reportDate, SalesReportDataTantouDto salesReportDataTantouDto,
			HaUserAttendanceDto haUserAttendanceDto, boolean isOutputAttendance, boolean isRestartRateDisable) throws Exception {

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

		// 文章出力開始。
		doc.open();

		// ヘッダー設定
		HeaderFooter headerFooter = new HeaderFooter();
		pdfwriter.setPageEvent(headerFooter);
		headerFooter.setHeader(title);

		// 表紙
		PdfPTable htable = new PdfPTable(2);
		int htable_width[] = { 30, 70 };
		htable.setWidths(htable_width);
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
		PdfPCell hcell4 = new PdfPCell(new Phrase("　" + GrStr.trim(reportUserName), font_m15));
		htable.addCell(hcell4);
		// 担当者名
		PdfPCell hcell5 = new PdfPCell(new Phrase("担当者名", font_g15));
		hcell5.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable.addCell(hcell5);
		PdfPCell hcell6 = new PdfPCell(new Phrase("　" + GrStr.trim(userName), font_m15));
		htable.addCell(hcell6);
		// 職種
		PdfPCell hcell7 = new PdfPCell(new Phrase("職種", font_g15));
		hcell7.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable.addCell(hcell7);
		PdfPCell hcell8 = new PdfPCell(new Phrase("　" + GrStr.trim(userRoleName), font_m15));
		htable.addCell(hcell8);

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

		// タイトル出力
		// PdfPTable titleTable = new PdfPTable(10);
		PdfPTable titleTable = new PdfPTable(8);
		// カラム幅(相対比率 全て同じサイズ)
		// int titleTable_width[] = {1,1,1,1,1,1,1,1,1,1};
		int titleTable_width[] = { 1, 1, 1, 1, 1, 1, 1, 1 };
		titleTable.setWidths(titleTable_width);

		// 背景色
		BaseColor fieldColor = new BaseColor(0xd5, 0xd5, 0xd5);
		BaseColor titleColor = new BaseColor(0x9b, 0x9b, 0x9b);

		// 担当者名
		PdfPCell tCell_1 = new PdfPCell(new Phrase("担当者名", font_gm));
		tCell_1.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_1.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_1);
		PdfPCell tCell_2 = new PdfPCell(new Phrase(GrStr.trim(userName), font_gm));
		tCell_2.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_2);
		// // 職種
		// PdfPCell tCell_3 = new PdfPCell(new Phrase("職種", font_gm));
		// tCell_3.setHorizontalAlignment(Element.ALIGN_CENTER);
		// tCell_3.setBackgroundColor(fieldColor);
		// titleTable.addCell(tCell_3);
		// PdfPCell tCell_4 = new PdfPCell(new Phrase(GrStr.trim( userRoleName
		// ), font_gm));
		// tCell_4.setHorizontalAlignment(Element.ALIGN_CENTER);
		// titleTable.addCell(tCell_4);
		// 年月
		PdfPCell tCell_5 = new PdfPCell(new Phrase("年月", font_gm));
		tCell_5.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_5.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_5);
		PdfPCell tCell_6 = new PdfPCell(new Phrase(GrStr.trim(outputMonth), font_gm));
		tCell_6.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_6);
		// 報告者
		PdfPCell tCell_7 = new PdfPCell(new Phrase("報告者", font_gm));
		tCell_7.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_7.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_7);
		PdfPCell tCell_8 = new PdfPCell(new Phrase(GrStr.trim(reportUserName), font_gm));
		tCell_8.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_8);
		// 作成日
		PdfPCell tCell_9 = new PdfPCell(new Phrase("作成日", font_gm));
		tCell_9.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_9.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_9);
		PdfPCell tCell_10 = new PdfPCell(new Phrase(GrStr.trim(reportDate), font_gm));
		tCell_10.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_10);

		// 表の幅
		titleTable.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
		titleTable.setLockedWidth(true);
		titleTable.setSpacingAfter(TABLE_SPACING_AFTER);

		doc.add(titleTable);

		// 売上データ
		PdfPTable salesDataTable = new PdfPTable(4);
		int salesTable_width[] = { 1, 1, 1, 1 };
		salesDataTable.setWidths(salesTable_width);

		PdfPCell salesDataTitle = createTitleCell("売上データ");
		salesDataTitle.setColspan(4);
		salesDataTitle.setBackgroundColor(titleColor);
		salesDataTable.addCell(salesDataTitle);

		PdfPCell hCell1 = createTitleCell("項目");
		salesDataTable.addCell(hCell1);
		PdfPCell hCell2 = createTitleCell("売上");
		salesDataTable.addCell(hCell2);
		PdfPCell hCell3 = createTitleCell("客数");
		salesDataTable.addCell(hCell3);
		PdfPCell hCell4 = createTitleCell("客単価");
		salesDataTable.addCell(hCell4);

		PdfPCell dR1C1 = createDataFieldCell("総売上");
		salesDataTable.addCell(dR1C1);
		PdfPCell dR1C2 = createDataAmountCell(salesReportDataTantouDto.getTotalSales());
		salesDataTable.addCell(dR1C2);
		PdfPCell dR2C2 = createDataPersonCell(salesReportDataTantouDto.getTotalCount());
		salesDataTable.addCell(dR2C2);
		PdfPCell dR3C2 = createDataUnitPriceCell(salesReportDataTantouDto.getTotalCustomerUnitPrice());
		salesDataTable.addCell(dR3C2);

		PdfPCell hCell5 = createTitleCell("売上区分別売上");
		salesDataTable.addCell(hCell5);
		PdfPCell hCell6 = createTitleCell("売上");
		salesDataTable.addCell(hCell6);
		PdfPCell hCell7 = createTitleCell("客数");
		salesDataTable.addCell(hCell7);
		PdfPCell hCell8 = createTitleCell("客単価");
		salesDataTable.addCell(hCell8);

		PdfPCell nsR1C1 = createDataFieldCell("指名技術売上\n（チケット別）");
		salesDataTable.addCell(nsR1C1);
		PdfPCell nsR1C2 = createDataAmountCell(salesReportDataTantouDto.getTotalNominate());
		salesDataTable.addCell(nsR1C2);
		PdfPCell nsR2C2 = createDataPersonCell(salesReportDataTantouDto.getTotalNominateCount());
		salesDataTable.addCell(nsR2C2);
		PdfPCell nsR3C2 = createDataUnitPriceCell(salesReportDataTantouDto.getTotalNominateUnitPrice());
		salesDataTable.addCell(nsR3C2);

		PdfPCell fsR1C1 = createDataFieldCell("フリー技術売上\n（チケット別）");
		salesDataTable.addCell(fsR1C1);
		PdfPCell fsR1C2 = createDataAmountCell(salesReportDataTantouDto.getTotalFree());
		salesDataTable.addCell(fsR1C2);
		PdfPCell fsR2C2 = createDataPersonCell(salesReportDataTantouDto.getTotalFreeCount());
		salesDataTable.addCell(fsR2C2);
		PdfPCell fsR3C2 = createDataUnitPriceCell(salesReportDataTantouDto.getTotalFreeUnitPrice());
		salesDataTable.addCell(fsR3C2);

		PdfPCell tktR1C1 = createDataFieldCell("チケット販売売上");
		salesDataTable.addCell(tktR1C1);
		PdfPCell tktR1C2 = createDataAmountCell(salesReportDataTantouDto.getTotalTicket());
		salesDataTable.addCell(tktR1C2);
		PdfPCell tktR2C2 = createDataPersonCell(salesReportDataTantouDto.getTotalTicketCount());
		salesDataTable.addCell(tktR2C2);
		PdfPCell tktR3C2 = createDataUnitPriceCell(salesReportDataTantouDto.getTotalTicketUnitPrice());
		salesDataTable.addCell(tktR3C2);

		PdfPCell ssR1C1 = createDataFieldCell("店販売上");
		salesDataTable.addCell(ssR1C1);
		PdfPCell ssR1C2 = createDataAmountCell(salesReportDataTantouDto.getTotalSell());
		salesDataTable.addCell(ssR1C2);
		PdfPCell ssR2C2 = createDataPersonCell(salesReportDataTantouDto.getTotalSellCount());
		salesDataTable.addCell(ssR2C2);
		PdfPCell ssR3C2 = createDataUnitPriceCell(salesReportDataTantouDto.getTotalSellUnitPrice());
		salesDataTable.addCell(ssR3C2);

		PdfPCell ssR4C1 = createDataFieldCell("社販売上");
		salesDataTable.addCell(ssR4C1);
		PdfPCell ssR4C2 = createDataAmountCell(salesReportDataTantouDto.getCompanySales());
		salesDataTable.addCell(ssR4C2);
		PdfPCell ssR5C3 = createDataNoOutputCell();
		ssR5C3.setHorizontalAlignment(Element.ALIGN_LEFT);
		salesDataTable.addCell(ssR5C3);
		PdfPCell ssR5C4 = createDataNoOutputCell();
		ssR5C4.setHorizontalAlignment(Element.ALIGN_LEFT);
		salesDataTable.addCell(ssR5C4);

		PdfPCell nsR4C1 = createDataFieldCell("指名料金売上");
		salesDataTable.addCell(nsR4C1);
		PdfPCell nsR4C2 = createDataAmountCell(salesReportDataTantouDto.getTotalNominatePrice());
		salesDataTable.addCell(nsR4C2);
		PdfPCell nsR4C3 = createDataNoOutputCell();
		nsR4C3.setHorizontalAlignment(Element.ALIGN_LEFT);
		salesDataTable.addCell(nsR4C3);
		PdfPCell nsR4C4 = createDataNoOutputCell();
		nsR4C4.setHorizontalAlignment(Element.ALIGN_LEFT);
		salesDataTable.addCell(nsR4C4);

		PdfPCell nsR5C1 = createDataFieldCell("入会金売上");
		salesDataTable.addCell(nsR5C1);
		PdfPCell nsR5C2 = createDataAmountCell(salesReportDataTantouDto.getNyukaikinUriage());
		salesDataTable.addCell(nsR5C2);
		PdfPCell nsR5C3 = createDataNoOutputCell();
		nsR5C3.setHorizontalAlignment(Element.ALIGN_LEFT);
		salesDataTable.addCell(nsR5C3);
		PdfPCell nsR5C4 = createDataNoOutputCell();
		nsR5C4.setHorizontalAlignment(Element.ALIGN_LEFT);
		salesDataTable.addCell(nsR5C4);

		PdfPCell nsR6C1 = createDataFieldCell("解約料売上");
		salesDataTable.addCell(nsR6C1);
		PdfPCell nsR6C2 = createDataAmountCell(salesReportDataTantouDto.getCancellationFee());
		salesDataTable.addCell(nsR6C2);
		PdfPCell nsR6C3 = createDataNoOutputCell();
		nsR6C3.setHorizontalAlignment(Element.ALIGN_LEFT);
		salesDataTable.addCell(nsR6C3);
		PdfPCell nsR6C4 = createDataNoOutputCell();
		nsR6C4.setHorizontalAlignment(Element.ALIGN_LEFT);
		salesDataTable.addCell(nsR6C4);

		List<SalesReportDataTantouDto.GroupSectionSalesItem> goodsSectionList = salesReportDataTantouDto
				.getGoodsSectionItems();
		if (goodsSectionList.size() > 0) {
			PdfPCell hCellSec1 = createTitleCell("部門別売上");
			salesDataTable.addCell(hCellSec1);
			PdfPCell hCellSec2 = createTitleCell("売上");
			salesDataTable.addCell(hCellSec2);
			PdfPCell hCellSec3 = createTitleCell("");
			salesDataTable.addCell(hCellSec3);
			PdfPCell hCellSec4 = createTitleCell("");
			salesDataTable.addCell(hCellSec4);

			for (SalesReportDataTantouDto.GroupSectionSalesItem grpSecItem : goodsSectionList) {
				PdfPCell gtR1C1 = createDataFieldCell(grpSecItem.getSectionName()); // 部門名
				salesDataTable.addCell(gtR1C1);
				PdfPCell gtR1C2 = createDataAmountCell(grpSecItem.getGoodsSectionSales()); // 売上
				salesDataTable.addCell(gtR1C2);
				PdfPCell gtR1C3 = createDataNoOutputCell();
				gtR1C3.setHorizontalAlignment(Element.ALIGN_LEFT);
				salesDataTable.addCell(gtR1C3);
				PdfPCell gtR1C4 = createDataNoOutputCell();
				gtR1C4.setHorizontalAlignment(Element.ALIGN_LEFT);
				salesDataTable.addCell(gtR1C4);
			}
		}

		salesDataTable.setTotalWidth(REPORT_TABLE_WIDTH);
		salesDataTable.setLockedWidth(true);
		salesDataTable.setSpacingAfter(TABLE_SPACING_AFTER);
		salesDataTable.setHeaderRows(1);

		// 商品グループ別売上
		PdfPTable goodsGroupTable = new PdfPTable(5);
		int goodsGroupTable_width[] = { 2, 1, 1, 1, 1 };
		goodsGroupTable.setWidths(goodsGroupTable_width);

		PdfPCell hCell9 = createTitleCell("商品グループ別売上");
		goodsGroupTable.addCell(hCell9);
		PdfPCell hCell10 = createTitleCell("売上");
		goodsGroupTable.addCell(hCell10);
		PdfPCell hCell10_1 = createTitleCell("客数");
		goodsGroupTable.addCell(hCell10_1);
		PdfPCell hCell10_2 = createTitleCell("客単価");
		goodsGroupTable.addCell(hCell10_2);
		PdfPCell hCell11 = createTitleCell("ﾁｬｰｼﾞﾁｹｯﾄ利用");
		goodsGroupTable.addCell(hCell11);

		// 商品グループごとに繰り返し
		List<SalesReportDataTantouDto.GroupSalesItem> goodsGroupList = salesReportDataTantouDto.getGoodsGroupItems();
		int idx = 0;
		for (SalesReportDataTantouDto.GroupSalesItem grpSalesItem : goodsGroupList) {
			PdfPCell gtR1C1 = createDataFieldCell(grpSalesItem.getSellGroupName()); // 商品グループ名
			goodsGroupTable.addCell(gtR1C1);
			PdfPCell gtR1C2 = createDataAmountCell(grpSalesItem.getSellGroupSales()); // 売上
			goodsGroupTable.addCell(gtR1C2);

			if (idx < goodsGroupList.size()-1) {
    			PdfPCell gtR1C2_1 = createDataPersonCell(grpSalesItem.getCustomersCount()); // 客数
    			goodsGroupTable.addCell(gtR1C2_1);
    			PdfPCell gtR1C2_2 = createDataAmountCell(grpSalesItem.getPerCustomer()); // 客単価
    			goodsGroupTable.addCell(gtR1C2_2);
			} else {
    			PdfPCell gtR1C2_1 = createDataNoOutputCell(); // 客数
    			goodsGroupTable.addCell(gtR1C2_1);
    			PdfPCell gtR1C2_2 = createDataNoOutputCell(); // 客単価
    			goodsGroupTable.addCell(gtR1C2_2);
			}

			PdfPCell gtR1C3 = createDataAmountCell(grpSalesItem.getSellGroupChargeTicketsUsed()); // チャージチケット利用
			goodsGroupTable.addCell(gtR1C3);
			idx++;
		}

		if (0 == goodsGroupList.size()) {
			PdfPCell gtR1C1 = createDataNoOutputCell(); // 商品グループ名
			gtR1C1.setHorizontalAlignment(Element.ALIGN_LEFT);
			goodsGroupTable.addCell(gtR1C1);
			PdfPCell gtR1C2 = createDataNoOutputCell(); // 売上
			gtR1C2.setHorizontalAlignment(Element.ALIGN_RIGHT);
			goodsGroupTable.addCell(gtR1C2);

			PdfPCell gtR1C2_1 = createDataNoOutputCell(); // 客数
			gtR1C2.setHorizontalAlignment(Element.ALIGN_RIGHT);
			goodsGroupTable.addCell(gtR1C2_1);
			PdfPCell gtR1C2_2 = createDataNoOutputCell(); // 客単価
			gtR1C2.setHorizontalAlignment(Element.ALIGN_RIGHT);
			goodsGroupTable.addCell(gtR1C2_2);

			PdfPCell gtR1C3 = createDataNoOutputCell(); // チャージチケット利用
			gtR1C3.setHorizontalAlignment(Element.ALIGN_RIGHT);
			goodsGroupTable.addCell(gtR1C3);
		}

		goodsGroupTable.setTotalWidth(REPORT_TABLE_WIDTH);
		goodsGroupTable.setLockedWidth(true);
		goodsGroupTable.setSpacingAfter(TABLE_SPACING_AFTER);
		goodsGroupTable.setHeaderRows(1);

		// 売掛、割引集計データ
		PdfPTable kake_wari_DataTable = new PdfPTable(2);
		int kake_wari_Tbl_width[] = { 2, 1 };
		kake_wari_DataTable.setWidths(kake_wari_Tbl_width);

		PdfPCell hCell16 = createTitleCell("売掛集計");
		hCell16.setColspan(4);
		kake_wari_DataTable.addCell(hCell16);

		PdfPCell dR5C1 = createDataFieldCell("売掛金");
		kake_wari_DataTable.addCell(dR5C1);
		PdfPCell dR5C2 = createDataAmountCell(salesReportDataTantouDto.getTotalReceivable());
		dR5C2.setColspan(3);
		kake_wari_DataTable.addCell(dR5C2);

		PdfPCell hCell17 = createTitleCell("割引集計");
		hCell17.setColspan(4);
		kake_wari_DataTable.addCell(hCell17);

		PdfPCell dR5C3 = createDataFieldCell("総割引額");
		kake_wari_DataTable.addCell(dR5C3);
		PdfPCell dR5C4 = createDataAmountCell(salesReportDataTantouDto.getTotalDiscount());
		dR5C4.setColspan(3);
		kake_wari_DataTable.addCell(dR5C4);

		kake_wari_DataTable.setTotalWidth(REPORT_TABLE_WIDTH);
		kake_wari_DataTable.setLockedWidth(true);
		kake_wari_DataTable.setSpacingAfter(TABLE_SPACING_AFTER);
		kake_wari_DataTable.setHeaderRows(1);

		// doc.add(salesDataTable);

		// 客数集計テーブル作成
		PdfPTable customerCountSummaryTable = createCustomerCountSummaryTable(
				titleColor, salesReportDataTantouDto);

		// 次回予約 add 2014.05.28 css m.fujiwara
		PdfPTable nextReserveTbl = new PdfPTable(2);
		int nextReserveTbl_width[] = { 1, 1 };
		nextReserveTbl.setWidths(nextReserveTbl_width);

		PdfPCell nextReserveTitle = new PdfPCell(new Phrase("次回予約", font_gm));
		nextReserveTitle.setColspan(2);
		nextReserveTitle.setBackgroundColor(titleColor);
		nextReserveTitle.setHorizontalAlignment(Element.ALIGN_CENTER);
		nextReserveTbl.addCell(nextReserveTitle);

		PdfPCell hnextReserve1 = createTitleCell("次回予約受付数");
		nextReserveTbl.addCell(hnextReserve1);
		PdfPCell hnextReserve2 = createTitleCell("次回予約率");
		nextReserveTbl.addCell(hnextReserve2);

		if (null == salesReportDataTantouDto.getNextReserveCount()) {
			PdfPCell nextReserve1 = createDataNoOutputCell();
			nextReserveTbl.addCell(nextReserve1);
			PdfPCell nextReserve2 = createDataNoOutputCell();
			nextReserveTbl.addCell(nextReserve2);
		} else {
			PdfPCell nextReserve1 = createDataCell(salesReportDataTantouDto.getNextReserveCount().toString());
			nextReserveTbl.addCell(nextReserve1);
			PdfPCell nextReserve2 = createDataCell(salesReportDataTantouDto.getNextReservePercentDisp() + "%");
			nextReserveTbl.addCell(nextReserve2);
		}

		nextReserveTbl.setHeaderRows(2);
		nextReserveTbl.setTotalWidth(REPORT_TABLE_WIDTH);
		nextReserveTbl.setLockedWidth(true);
		nextReserveTbl.setSpacingAfter(TABLE_SPACING_AFTER);

		// 再来店率データ
		PdfPTable revisitCustomerTable = null;
		if (!isRestartRateDisable) {	
			revisitCustomerTable = new PdfPTable(2);
			PdfPCell revisitCustomerTitle = createTitleCell("再来店率データ");
			revisitCustomerTitle.setColspan(2);
			revisitCustomerTitle.setBackgroundColor(titleColor);
			revisitCustomerTable.addCell(revisitCustomerTitle);
	
			PdfPCell rcHeadC1 = createTitleCell("項目");
			revisitCustomerTable.addCell(rcHeadC1);
			PdfPCell rcHeadC2 = createTitleCell("3ヶ月再来店率");
			revisitCustomerTable.addCell(rcHeadC2);
	
			PdfPCell rcR1C1 = new PdfPCell(new Phrase("新規", font_gm));
			revisitCustomerTable.addCell(rcR1C1);
			PdfPCell rcR1C2 = createDataCell(
					GrStr.nullChanged(salesReportDataTantouDto.getVisitFirst3MonthDisp(), "") + "%");
			revisitCustomerTable.addCell(rcR1C2);
	
			PdfPCell rcR2C1 = new PdfPCell(new Phrase("2回目", font_gm));
			rcR1C1.setHorizontalAlignment(Element.ALIGN_CENTER);
			rcR1C1.setBackgroundColor(BaseColor.LIGHT_GRAY);
			revisitCustomerTable.addCell(rcR2C1);
			PdfPCell rcR2C2 = createDataCell(
					GrStr.nullChanged(salesReportDataTantouDto.getVisitSecond3MonthDisp(), "") + "%");
			revisitCustomerTable.addCell(rcR2C2);
	
			PdfPCell rcR3C1 = new PdfPCell(new Phrase("3回目", font_gm));
			rcR1C1.setHorizontalAlignment(Element.ALIGN_CENTER);
			rcR1C1.setBackgroundColor(BaseColor.LIGHT_GRAY);
			revisitCustomerTable.addCell(rcR3C1);
			PdfPCell rcR3C2 = createDataCell(
					GrStr.nullChanged(salesReportDataTantouDto.getVisitThird3MonthDisp(), "") + "%");
			revisitCustomerTable.addCell(rcR3C2);
	
			PdfPCell rcR4C1 = new PdfPCell(new Phrase("4回目以降", font_gm));
			rcR1C1.setHorizontalAlignment(Element.ALIGN_CENTER);
			rcR1C1.setBackgroundColor(BaseColor.LIGHT_GRAY);
			revisitCustomerTable.addCell(rcR4C1);
			PdfPCell rcR4C2 = createDataCell(
					GrStr.nullChanged(salesReportDataTantouDto.getVisitFourth3MonthDisp(), "") + "%");
			revisitCustomerTable.addCell(rcR4C2);
	
			revisitCustomerTable.setTotalWidth(REPORT_TABLE_WIDTH);
			revisitCustomerTable.setLockedWidth(true);
			revisitCustomerTable.setSpacingAfter(TABLE_SPACING_AFTER);
			revisitCustomerTable.setHeaderRows(2);
	
			// doc.add(revisitCustomerTable);
		}

		// アプローチ商品
		PdfPTable aprchTable = new PdfPTable(3);

		PdfPCell aprchTitle = createTitleCell("アプローチ集計");
		aprchTitle.setColspan(3);
		aprchTitle.setBackgroundColor(titleColor);
		aprchTable.addCell(aprchTitle);

		PdfPCell hCell13 = createTitleCell("アプローチ商品");
		aprchTable.addCell(hCell13);
		PdfPCell hCell14 = createTitleCell("成約件数");
		aprchTable.addCell(hCell14);
		PdfPCell hCell15 = createTitleCell("未成約件数");
		aprchTable.addCell(hCell15);

		// 商品グループごとに繰り返し
		List<SalesReportDataTantouDto.ApproachItem> approachList = salesReportDataTantouDto.getApproachItems();
		for (SalesReportDataTantouDto.ApproachItem aprchItem : approachList) {

			PdfPCell apR1C1 = createDataFieldCell(aprchItem.getApproachGoodsName());
			aprchTable.addCell(apR1C1);
			PdfPCell apR1C2 = createDataPersonCell(aprchItem.getApproachContractCount());
			aprchTable.addCell(apR1C2);
			PdfPCell apR2C3 = createDataPersonCell(aprchItem.getApproachNocontractCount());
			aprchTable.addCell(apR2C3);
		}
		if (0 == approachList.size()) {
			PdfPCell apRr1c1 = createDataNoOutputCell(); // アプローチ商品名
			aprchTable.addCell(apRr1c1);
			PdfPCell apRr1c2 = createDataNoOutputCell(); // 成約件数
			aprchTable.addCell(apRr1c2);
			PdfPCell apRr1c3 = createDataNoOutputCell(); // 未成約件数
			aprchTable.addCell(apRr1c3);
		}

		aprchTable.setTotalWidth(REPORT_TABLE_WIDTH);
		aprchTable.setLockedWidth(true);
		aprchTable.setSpacingAfter(TABLE_SPACING_AFTER);
		aprchTable.setHeaderRows(1);

		// doc.add(aprchTable);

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

		if (null == salesReportDataTantouDto.getStayTimeTotal()) {
			PdfPCell stayTimec1 = createDataNoOutputCell();
			stayTimeTbl.addCell(stayTimec1);
			PdfPCell stayTimec2 = createDataNoOutputCell();
			stayTimeTbl.addCell(stayTimec2);
			PdfPCell stayTimec3 = createDataNoOutputCell();
			stayTimeTbl.addCell(stayTimec3);
		} else {
			PdfPCell stayTimec1 = createDataMinutesCell(salesReportDataTantouDto.getStayTimeTotal());
			stayTimeTbl.addCell(stayTimec1);
			PdfPCell stayTimec2 = createDataMinutesCell(salesReportDataTantouDto.getStayTimeStandard());
			stayTimeTbl.addCell(stayTimec2);
			PdfPCell stayTimec3 = createDataMinutesCell(salesReportDataTantouDto.getStayTimeDiff());
			stayTimeTbl.addCell(stayTimec3);
		}

		stayTimeTbl.setHeaderRows(2);
		stayTimeTbl.setTotalWidth(REPORT_TABLE_WIDTH);
		stayTimeTbl.setLockedWidth(true);
		stayTimeTbl.setSpacingAfter(TABLE_SPACING_AFTER);

		// スコア集計
		PdfPTable scoreTbl = new PdfPTable(2);
		int scoreTbl_width[] = { 1, 1 };
		scoreTbl.setWidths(scoreTbl_width);

		PdfPCell scoreTitle = new PdfPCell(new Phrase("スコア集計", font_gm));
		scoreTitle.setColspan(2);
		scoreTitle.setBackgroundColor(titleColor);
		scoreTitle.setHorizontalAlignment(Element.ALIGN_CENTER);
		scoreTbl.addCell(scoreTitle);

		PdfPCell scorec1 = createDataFieldCell("スコア合計");
		scorec1.setHorizontalAlignment(Element.ALIGN_LEFT);
		scoreTbl.addCell(scorec1);
		PdfPCell scorec2 = createDataScoreCell(salesReportDataTantouDto.getMonthlyWorkPoint());
		scoreTbl.addCell(scorec2);

		scoreTbl.setHeaderRows(1);
		scoreTbl.setTotalWidth(REPORT_TABLE_WIDTH);
		scoreTbl.setLockedWidth(true);
		scoreTbl.setSpacingAfter(TABLE_SPACING_AFTER);

		// ヘルプ売上
		PdfPTable helpTable = new PdfPTable(3);
		if (salesReportDataTantouDto.getIsHelpDisp()) {
			PdfPCell helpTitle = createTitleCell("ヘルプ売上");
			helpTitle.setColspan(3);
			helpTitle.setBackgroundColor(titleColor);
			helpTable.addCell(helpTitle);

			PdfPCell helpCell1 = createTitleCell("ヘルプ日");
			helpTable.addCell(helpCell1);
			PdfPCell helpCell2 = createTitleCell("店舗名");
			helpTable.addCell(helpCell2);
			PdfPCell helpCell3 = createTitleCell("売上");
			helpTable.addCell(helpCell3);

			// 売上情報（日付および店舗別）ごとに繰り返し
			List<SalesReportDataTantouDto.HelpItem> helpList = salesReportDataTantouDto.getHelpList();
			for (SalesReportDataTantouDto.HelpItem helpItem : helpList) {

				PdfPCell helpR1C1 = createDataFieldCell(helpItem.getHelpDate());
				helpTable.addCell(helpR1C1);
				PdfPCell helpR1C2 = createDataFieldCell(helpItem.getHelpOfficeName());
				helpTable.addCell(helpR1C2);
				PdfPCell helpR1C3 = createDataAmountCell(helpItem.getHelpSubTotal());
				helpTable.addCell(helpR1C3);
			}
			if (0 == helpList.size()) {
				PdfPCell helpR1C1 = createDataNoOutputCell(); // ヘルプ日
				helpTable.addCell(helpR1C1);
				PdfPCell helpR1C2 = createDataNoOutputCell(); // 店舗名
				helpTable.addCell(helpR1C2);
				PdfPCell helpR1C3 = createDataNoOutputCell(); // 売上
				helpTable.addCell(helpR1C3);
			}

			PdfPCell helpR2C1 = createDataFieldCell("合計");
			helpTable.addCell(helpR2C1);
			PdfPCell helpR2C2 = createDataAmountCell(salesReportDataTantouDto.getHelpTotal());
			helpR2C2.setColspan(2);
			helpTable.addCell(helpR2C2);

			helpTable.setTotalWidth(REPORT_TABLE_WIDTH);
			helpTable.setLockedWidth(true);
			helpTable.setSpacingAfter(TABLE_SPACING_AFTER);
			helpTable.setHeaderRows(1);
		}

		// 勤怠時間の出力
		PdfPTable kintaiTbl = new PdfPTable(4);
		int kintaiTbl_Width[] = { 1, 1, 1, 1 };
		kintaiTbl.setWidths(kintaiTbl_Width);

		PdfPCell kintaiTitle = new PdfPCell(new Phrase("勤怠時間", font_gm));
		kintaiTitle.setColspan(4);
		kintaiTitle.setBackgroundColor(titleColor);
		kintaiTitle.setHorizontalAlignment(Element.ALIGN_CENTER);
		kintaiTbl.addCell(kintaiTitle);

		PdfPCell kintait1 = createTitleCell("実働時間");
		kintait1.setHorizontalAlignment(Element.ALIGN_CENTER);
		kintaiTbl.addCell(kintait1);
		PdfPCell kintait2 = createTitleCell("休憩時間");
		kintait2.setHorizontalAlignment(Element.ALIGN_CENTER);
		kintaiTbl.addCell(kintait2);
		PdfPCell kintait3 = createTitleCell("残業時間");
		kintait3.setHorizontalAlignment(Element.ALIGN_CENTER);
		kintaiTbl.addCell(kintait3);
		PdfPCell kintait4 = createTitleCell("折衝・その他時間");
		kintait4.setHorizontalAlignment(Element.ALIGN_CENTER);
		kintaiTbl.addCell(kintait4);

		// 集計データのセット
		int workTime = haUserAttendanceDto.getWorkTime() != null ? haUserAttendanceDto.getWorkTime() : 0;
		PdfPCell kintaid1 = createDataFieldCell(HaUserAttendanceLogic.convertMinutesToTimeStrJP(workTime));
		kintaid1.setHorizontalAlignment(Element.ALIGN_CENTER);
		kintaiTbl.addCell(kintaid1);

		int restTime = haUserAttendanceDto.getRestTime() != null ? haUserAttendanceDto.getRestTime() : 0;
		PdfPCell kintaid2 = createDataFieldCell(HaUserAttendanceLogic.convertMinutesToTimeStrJP(restTime));
		kintaid2.setHorizontalAlignment(Element.ALIGN_CENTER);
		kintaiTbl.addCell(kintaid2);

		int overTime = haUserAttendanceDto.getOvertimeWork() != null ? haUserAttendanceDto.getOvertimeWork() : 0;
		PdfPCell kintaid3 = createDataFieldCell(HaUserAttendanceLogic.convertMinutesToTimeStrJP(overTime));
		kintaid3.setHorizontalAlignment(Element.ALIGN_CENTER);
		kintaiTbl.addCell(kintaid3);

		int other = haUserAttendanceDto.getOtherTime() != null ? haUserAttendanceDto.getOtherTime() : 0;
		PdfPCell kintaid4 = createDataFieldCell(HaUserAttendanceLogic.convertMinutesToTimeStrJP(other));
		kintaid4.setHorizontalAlignment(Element.ALIGN_CENTER);
		kintaiTbl.addCell(kintaid4);

		kintaiTbl.setHeaderRows(1);
		kintaiTbl.setTotalWidth(REPORT_TABLE_WIDTH);
		kintaiTbl.setLockedWidth(true);
		kintaiTbl.setSpacingAfter(TABLE_SPACING_AFTER);

		// -----------------------------------------------------------------

		ColumnText columnText = new ColumnText(pdfwriter.getDirectContent());
		// Column definition
		float[][] x = { { doc.left(), doc.left() + TABLE_COLUMN_WIDTH },
				{ doc.right() - TABLE_COLUMN_WIDTH, doc.right() } };

		columnText.addElement(salesDataTable); // 売上データ
		columnText.addElement(goodsGroupTable); // 商品グループ別売上
		columnText.addElement(kake_wari_DataTable); // 売掛、割引集計

		columnText.addElement(customerCountSummaryTable); // 客数集計
		columnText.addElement(nextReserveTbl); // 次回予約 add 2014.05.28 css
												// m.fujiwara
		if (!isRestartRateDisable) {
			columnText.addElement(revisitCustomerTable); // 再来店率データ
		}
		columnText.addElement(aprchTable); // アプローチ商品
		columnText.addElement(stayTimeTbl); // 滞在時間管理
		columnText.addElement(scoreTbl); // スコア
		columnText.addElement(helpTable); // ヘルプ売上
		if (isOutputAttendance) {
			columnText.addElement(kintaiTbl); // 勤怠時間
		}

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
	 * 担当者ごとの月次 社販売上 取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象
	 *            開始日付(月始日付)
	 * @param 対象
	 *            終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 社販売上金額
	 */
	public Long selectTotalSalesByUserIdMonths(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId) {

		return this.salesReportTantouDao.selectTotalSalesByUserIdMonths(companyCd, officeCd, startDate, endDate,
				haUserId);
	}

	/**
	 * 担当者ごとの商品グループ チャージチケット利用 取得
	 *
	 * @author kakuta
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 担当ユーザID
	 * @param 商品グループID
	 * @param 対象開始日付(月始日付)
	 * @param 対象終了日付(月末日付)
	 * @return 担当者ごとの商品グループ チャージチケット利用
	 */
	public Long selectGroupChargeTicketsUsedMonths(Integer companyCd, Integer officeCd, Timestamp startDate,
			Timestamp endDate, String haUserId, String goodsGroup) {

		return GrNumeric.convNull(this.salesReportTantouDao.selectGroupChargeTicketsUsedByUserIdMonths(companyCd,
				officeCd, haUserId, goodsGroup, startDate, endDate), 0L);
	}

	/**
	 * 客数集計検索
	 * @param companyCd
	 * @param officeCd
	 * @param schHaUserId
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	public Map<String, Object> selectCustomerCount(Integer companyCd, Integer officeCd, String schHaUserId,
			Timestamp startDate, Timestamp endDate) {
		return this.salesReportTantouDao.selectCustomerCount(companyCd, officeCd, startDate, endDate, schHaUserId);
	}

	/**
	 * 客数集計表作成
	 * @param titleColor
	 * @param salesReportDataTantouDto
	 * @return
	 */
	private PdfPTable createCustomerCountSummaryTable(BaseColor titleColor,
			SalesReportDataTantouDto salesReportDataTantouDto) {
		// 客数集計表
		PdfPTable customerCountSummaryTable = new PdfPTable(3);

		// 客数集計表のレイアウト設定
		customerCountSummaryTable.setTotalWidth(REPORT_TABLE_WIDTH);
		customerCountSummaryTable.setLockedWidth(true);
		customerCountSummaryTable.setSpacingAfter(TABLE_SPACING_AFTER);
		customerCountSummaryTable.setHeaderRows(2);

		// 客数集計ヘッダ
		PdfPCell customerCountSummaryTitle = createTitleCell("客数集計");
		customerCountSummaryTitle.setColspan(3);
		customerCountSummaryTitle.setBackgroundColor(titleColor);
		customerCountSummaryTable.addCell(customerCountSummaryTitle);

		// ヘッダ出力用セル初期化
		PdfPCell hCell = null;
		// データ出力用セルの初期化
		PdfPCell dCell = null;

		// 客数集計ヘッダ(項目、客数、入客比率)
		hCell = createTitleCell("項目");
		customerCountSummaryTable.addCell(hCell);
		hCell = createTitleCell("客数");
		customerCountSummaryTable.addCell(hCell);
		hCell = createTitleCell("入客比率");
		customerCountSummaryTable.addCell(hCell);

		// 客数集計データ(総来店客数：項目名)
		dCell = createDataFieldCell("総来店客数");
		customerCountSummaryTable.addCell(dCell);
		// 客数集計データ(総来店客数：客数)
		dCell = createDataCell(salesReportDataTantouDto.getPastTotalVisitorCount().toString() + "人");
		customerCountSummaryTable.addCell(dCell);
		// 客数集計データ(総来店客数：入客比率)
		dCell = createDataNoOutputCell();
		customerCountSummaryTable.addCell(dCell);

		// 客数集計データ(売上客数：項目名)
		dCell = createDataFieldCell("売上客数(社販含まず)");
		customerCountSummaryTable.addCell(dCell);
		// 客数集計データ(売上客数：客数)
		dCell = createDataCell(salesReportDataTantouDto.getPastSalesVisitorCount().toString() + "人");
		customerCountSummaryTable.addCell(dCell);
		// 客数集計データ(売上客数：入客比率)
		dCell = createDataNoOutputCell();
		customerCountSummaryTable.addCell(dCell);

		// 客数集計ヘッダ(性別別、客数、入客比率)
		hCell = createTitleCell("指名・フリー別");
		customerCountSummaryTable.addCell(hCell);
		hCell = createTitleCell("客数");
		customerCountSummaryTable.addCell(hCell);
		hCell = createTitleCell("入客比率/売上客数(社販含まず)");
		customerCountSummaryTable.addCell(hCell);

		// 客数集計データ(指名客数：項目名)
		dCell = createDataFieldCell("指名客数");
		customerCountSummaryTable.addCell(dCell);
		// 客数集計データ(指名客数：客数)
		dCell = createDataCell(salesReportDataTantouDto.getPastNominateCount().toString() + "人");
		customerCountSummaryTable.addCell(dCell);
		// 客数集計データ(指名客数：入客比率)
		dCell = createDataCell(salesReportDataTantouDto.getPastNominateCountRateDsp() + "%");
		customerCountSummaryTable.addCell(dCell);

		// 客数集計データ(フリー客数：項目名)
		dCell = createDataFieldCell("フリー客数");
		customerCountSummaryTable.addCell(dCell);
		// 客数集計データ(フリー客数：客数)
		dCell = createDataCell(salesReportDataTantouDto.getPastFreeCount().toString() + "人");
		customerCountSummaryTable.addCell(dCell);
		// 客数集計データ(フリー客数：入客比率)
		dCell = createDataCell(salesReportDataTantouDto.getPastFreeCountRateDsp() + "%");
		customerCountSummaryTable.addCell(dCell);

		// 客数集計ヘッダ(性別別、客数、入客比率)
		hCell = createTitleCell("性別別");
		customerCountSummaryTable.addCell(hCell);
		hCell = createTitleCell("客数");
		customerCountSummaryTable.addCell(hCell);
		hCell = createTitleCell("入客比率/売上客数(社販含まず)");
		customerCountSummaryTable.addCell(hCell);

		// 客数集計データ(女性客：項目名)
		dCell = createDataFieldCell("女性客");
		customerCountSummaryTable.addCell(dCell);
		// 客数集計データ(女性客：客数)
		dCell = createDataCell(salesReportDataTantouDto.getPastFemaleCount().toString() + "人");
		customerCountSummaryTable.addCell(dCell);
		// 客数集計データ(女性客：入客比率)
		dCell = createDataCell(salesReportDataTantouDto.getPastFemaleCountRateDsp() + "%");
		customerCountSummaryTable.addCell(dCell);

		// 客数集計データ(男性客：項目名)
		dCell = createDataFieldCell("男性客");
		customerCountSummaryTable.addCell(dCell);
		// 客数集計データ(男性客：客数)
		dCell = createDataCell(salesReportDataTantouDto.getPastMaleCount().toString() + "人");
		customerCountSummaryTable.addCell(dCell);
		// 客数集計データ(男性客：入客比率)
		dCell = createDataCell(salesReportDataTantouDto.getPastMaleCountRateDsp() + "%");
		customerCountSummaryTable.addCell(dCell);

		// 客数集計データ(性別不明客：項目名)
		dCell = createDataFieldCell("性別不明客");
		customerCountSummaryTable.addCell(dCell);
		// 客数集計データ(性別不明客：客数)
		dCell = createDataCell(salesReportDataTantouDto.getPastOtherCount().toString() + "人");
		customerCountSummaryTable.addCell(dCell);
		// 客数集計データ(性別不明客：入客比率)
		dCell = createDataCell(salesReportDataTantouDto.getPastOtherCountRateDsp() + "%");
		customerCountSummaryTable.addCell(dCell);

		return customerCountSummaryTable;
	}

}
