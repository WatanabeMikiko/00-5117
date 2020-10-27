/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.dao.SalesDailySummaryDao;
import jp.co.groony.hm.dao.SalesReportTenpoDao;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;


/**
 * 販売チケット（営業日報、営業月報）
 * @author ikemoto
 *
 */
public class Hmma02188Logic extends HmmaLogic {

	/**
	 * 店舗ごと帳票出力用Dao
	 */
	public SalesReportTenpoDao salesTenpoFormDao;

	public SalesDailySummaryDao salesDailySummaryDao;

	/**
	 * 店舗 チケットごと売上（日単位） 件数
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付（開始）
	 * @param 対象日付（終了）
	 * @return チケットごと売上金額
	 */
	public int selectCntTicketSalesDetailsDtoList(Integer companyCd, Integer officeCd, Timestamp s_date, Timestamp e_date, float consumptionTaxRate, long totalSales, String schSellTicketName) {

		return this.salesTenpoFormDao.selectCntTicketSalesDetailsDtoList(companyCd, officeCd,
				GrDate.rdownTimestamp(s_date, "HOUR"), GrDate.rdownTimestamp(e_date, "HOUR"),
				consumptionTaxRate, totalSales, schSellTicketName);

	}

	/**
	 * 店舗 チケットごと売上（日単位） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付（開始）
	 * @param 対象日付（終了）
	 * @return チケットごと売上金額
	 */
	public List<Map<String, Object>> selectTicketSalesDetailsDtoList(Integer companyCd, Integer officeCd, Timestamp s_date, Timestamp e_date, float consumptionTaxRate, long totalSales, String schSellTicketName,
			String sortType, int dispCntFrom, int dispCnt) {

		return this.salesTenpoFormDao.selectTicketSalesDetailsDtoList(companyCd, officeCd,
				GrDate.rdownTimestamp(s_date, "HOUR"), GrDate.rdownTimestamp(e_date, "HOUR"),
				consumptionTaxRate, totalSales, schSellTicketName, sortType, dispCntFrom, dispCnt);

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
}
