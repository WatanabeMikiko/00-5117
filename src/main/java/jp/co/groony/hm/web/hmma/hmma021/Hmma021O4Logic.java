package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.NetSalesReportDao;
import jp.co.groony.hm.dao.SalesReportTenpoDao;
import jp.co.groony.hm.dto.NetSalesReportDto;
import jp.co.groony.util.GrDate;

/**
 * 担当別 純売上表-日別 ロジック
 *
 * @author y.matsuura
 *
 */
public class Hmma021O4Logic extends Hmma021Logic {


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 商品グループDao
	 */
	public NetSalesReportDao netSalesReportDao;
	/**
	 * 店舗ごと帳票出力用Dao
	 */
	public SalesReportTenpoDao salesTenpoFormDao;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 純売上集計
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startOpenDate
	 * @param endOpenDate
	 * @param isZeinuki
	 * @param isTanten
	 * @return
	 */
	public List<NetSalesReportDto> selectDailyReport(Integer companyCd,Integer tenpoGroupNo,String startOpenDate,String endOpenDate, boolean isZeinuki, boolean isTanten){

		List<NetSalesReportDto> nsrItems = new ArrayList<NetSalesReportDto>();

		//集計取得
		nsrItems = this.netSalesReportDao.selectDailyNetSalesTantouTenpoNo(companyCd,tenpoGroupNo,startOpenDate,endOpenDate,isZeinuki,isTanten,true);

		return nsrItems;
	}

	/**
	 * 担当 コースチケット残高（日単位） 取得
	 *
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo		店舗グループNO
	 * @param startOpenDate	対象日付(開始)
	 * @param endOpenDate		対象日付(開始)
	 * @param isZeinuki		税抜表示判定
	 * @return コースチケット残高
	 */
	public List<NetSalesReportDto> selectCouseRemainingDays(Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki) {

		List<NetSalesReportDto> saleProceeds = this.netSalesReportDao.selectStaffCouseRemainingDays(companyCd,tenpoGroupNo,startOpenDate,endOpenDate, isZeinuki);

		return saleProceeds;
	}

	/**
	 * 店舗 チャージチケット残高（日単位） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return チャージチケット残高
	 */
	public Long selectchargeRemainingDays(Integer companyCd, Integer officeCd, Date date, String haUserId) {

		Timestamp tsDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(date), "HOUR");

		Long saleProceeds = this.netSalesReportDao.selectStaffChargeRemainingDays(companyCd, officeCd, tsDate, haUserId);

		return saleProceeds;
	}

	/**
	 * 小数点以下第2位で四捨五入し文字列へ変換
	 *
	 * @param val
	 *            数値
	 * @param fraction
	 *            表示する小数点以下の桁数
	 * @return
	 */
	public String floatRoundHalfUp(Long totalSales ,Long count) {

		Float price = null;
		if (0 < count && 0 < totalSales) {
			price = (float) (totalSales) / (float) (count);
		}
		return price != null ? roundHalfUp(price.toString(), 1) : roundHalfUp("0.0", 1);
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


}
