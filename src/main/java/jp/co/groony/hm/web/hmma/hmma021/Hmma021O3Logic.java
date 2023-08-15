package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.NetSalesReportDao;
import jp.co.groony.hm.dao.SalesReportTenpoDao;
import jp.co.groony.hm.dto.NetSalesReportDto;
import jp.co.groony.util.GrDate;

/**
 * 店舗別 純売上表-月別 ロジック
 *
 * @author y.matsuura
 *
 */
public class Hmma021O3Logic extends Hmma021Logic {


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
		nsrItems = netSalesReportDao.selectMonthlyNetSalesTenpoNo(companyCd,tenpoGroupNo,startOpenDate,endOpenDate,isZeinuki,isTanten,false);

		return nsrItems;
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
	public List<NetSalesReportDto> selectCouseRemainingDays(Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki) {

		List<NetSalesReportDto> saleProceeds = this.netSalesReportDao.selectCouseRemainingDays(companyCd,tenpoGroupNo,startOpenDate,endOpenDate, isZeinuki);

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
	public Long selectchargeRemainingDays(Integer companyCd, Integer officeCd, Date date, String goodsId) {

		Timestamp tsDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(date), "HOUR");

		Long saleProceeds = this.salesTenpoFormDao.selectChargeRemainingDays(companyCd, officeCd, tsDate, goodsId);

		return saleProceeds;
	}


}
