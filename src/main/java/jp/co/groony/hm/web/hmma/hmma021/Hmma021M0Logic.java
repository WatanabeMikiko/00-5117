/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Timestamp;

import jp.co.groony.hm.dao.GoodsDailySalesTotaleDao;
import jp.co.groony.hm.dao.GoodsMonthlySalesTotaleDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesStaffDao;
import jp.co.groony.util.GrDate;



/**
 * 営業分析メニュー
 * @author ootsubo
 *
 */
public class Hmma021M0Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 商品別売上月報DAO
	 */
	public SalesGoodsMonthlySalesTotalDao salesGoodsMonthlySalesTotalDao;


	/**
	 * 営業月報DAO
	 */
	public SalesMonthlySalesTotalDao salesMonthlySalesTotalDao;

	/**
	 * 商品別日別売上集計TBL DAO
	 */
	public GoodsDailySalesTotaleDao goodsDailySalesTotaleDao;

	/**
	 * 商品別月別売上集計TBL DAO
	 */
	public GoodsMonthlySalesTotaleDao goodsMonthlySalesTotaleDao;

	/**
	 * スタッフ売上DAO
	 */
	public SalesStaffDao salesStaffDao;

	/**
	 * 商品別日別のリアルタイム集計
	 * @param companyCd
	 */
	public void goodsDailySalesTotal(Integer companyCd) {
		if (hmCommonLogic.isReadOnlySite()) { // 参照専用環境では実行しない
			return;
		}

		//処理対象売上日時
		Timestamp targetUpdDate = salesDetailsDao.getNoCommitGoodsDailyMaxUpdDate(companyCd);
		if (targetUpdDate != null) {
    		String targetUpdDateStr = GrDate.timestampToStr(targetUpdDate, "yyyyMMddHHmmssS");

    		//集計データが存在する未集計売上(当日売上、返品)
    		goodsDailySalesTotaleDao.updateTotal(targetUpdDateStr, companyCd);

    		//集計データが存在しない未集計売上（新規売上）
    		goodsDailySalesTotaleDao.insertTotal(targetUpdDateStr, companyCd);

    		//処理した売上データの集計済みフラグを更新
    		salesDetailsDao.updateGoodsDailySalesTotaleFlg(targetUpdDateStr, companyCd);
		}
	}


	/**
	 * 商品別月別のリアルタイム集計
	 * @param companyCd
	 */
	public void goodsMonthlySalesTotal(Integer companyCd) {

		//処理対象売上日時
		Timestamp targetUpdDate = salesDetailsDao.getNoCommitGoodsMonthlyMaxUpdDate(companyCd);
		if (targetUpdDate != null) {
    		String targetUpdDateStr = GrDate.timestampToStr(targetUpdDate, "yyyyMMddHHmmssS");

    		//集計データが存在する未集計売上(当日売上、返品)
    		goodsMonthlySalesTotaleDao.updateTotal(targetUpdDateStr, companyCd);

    		//集計データが存在しない未集計売上（新規売上）
    		goodsMonthlySalesTotaleDao.insertTotal(targetUpdDateStr, companyCd);

    		//購入客数更新
    		goodsMonthlySalesTotaleDao.updateHeadCount(targetUpdDateStr, companyCd);

    		//処理した売上データの集計済みフラグを更新
    		salesDetailsDao.updateGoodsMonthlySalesTotaleFlg(targetUpdDateStr, companyCd);
		}
	}
}
