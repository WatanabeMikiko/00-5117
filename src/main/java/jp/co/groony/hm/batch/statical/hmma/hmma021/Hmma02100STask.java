package jp.co.groony.hm.batch.statical.hmma.hmma021;

import java.sql.Timestamp;

import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.GoodsDailySalesTotaleDao;
import jp.co.groony.hm.dao.GoodsMonthlySalesTotaleDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.util.GrDate;

import org.apache.log4j.Logger;




/**
 * 売上集計バッチ
 *
 * @author ikemoto
 *
 */
public abstract class Hmma02100STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma02100STask.class);
    /**
	 * 売上データDAO
	 */
	public SalesDetailsDao salesDetailsDao;

	/**
	 * 商品別日別売上集計テーブルDAO
	 */
	public GoodsDailySalesTotaleDao goodsDailySalesTotaleDao;

	/**
	 * 商品別月別売上集計テーブルDAO
	 */
	public GoodsMonthlySalesTotaleDao goodsMonthlySalesTotaleDao;

    /**
     * バッチ処理の実行
     * @throws Exception
     */
    public void executeTask() {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {
			// 商品別日別
			this.goodsDailySalesTotale();
			// 商品別月別
			this.goodsMonthlySalesTotale();

		} catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

	/**
	 * 商品別日別売上集計
	 *
	 */
	public void goodsDailySalesTotale() throws Exception {

		clog.info("■■■■■商品別日別売上集計START■■■■■");

		//処理対象売上日時
		Timestamp targetUpdDate = salesDetailsDao.getNoCommitGoodsDailyMaxUpdDate(null);
		if (targetUpdDate != null) {
    		String targetUpdDateStr = GrDate.timestampToStr(targetUpdDate, "yyyyMMddHHmmssS");

    		//集計データが存在する未集計売上(当日売上、返品)
    		goodsDailySalesTotaleDao.updateTotal(targetUpdDateStr, null);

    		//集計データが存在しない未集計売上（新規売上）
    		goodsDailySalesTotaleDao.insertTotal(targetUpdDateStr, null);

    		//処理した売上データの集計済みフラグを更新
    		salesDetailsDao.updateGoodsDailySalesTotaleFlg(targetUpdDateStr, null);
		}

		clog.info("■■■■■商品別日別売上集計END■■■■■");
	}

	/**
	 * 商品別月別売上集計
	 *
	 */
	public void goodsMonthlySalesTotale() throws Exception {

		clog.info("■■■■■商品別月別売上集計START■■■■■");

		//処理対象売上日時
		Timestamp targetUpdDate = salesDetailsDao.getNoCommitGoodsMonthlyMaxUpdDate(null);
		if (targetUpdDate != null) {
    		String targetUpdDateStr = GrDate.timestampToStr(targetUpdDate, "yyyyMMddHHmmssS");

    		//集計データが存在する未集計売上(当日売上、返品)
    		goodsMonthlySalesTotaleDao.updateTotal(targetUpdDateStr, null);

    		//集計データが存在しない未集計売上（新規売上）
    		goodsMonthlySalesTotaleDao.insertTotal(targetUpdDateStr, null);

    		//購入客数更新
    		goodsMonthlySalesTotaleDao.updateHeadCount(targetUpdDateStr, null);

    		//処理した売上データの集計済みフラグを更新
    		salesDetailsDao.updateGoodsMonthlySalesTotaleFlg(targetUpdDateStr, null);
		}

		clog.info("■■■■■商品別月別売上集計END■■■■■");
	}

    /**
     * 例外ログ出力
     */
    protected void exceptionPrint( Exception e ){
    	clog.error("############################################################");
    	clog.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
        	clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        clog.error("############################################################");
    }
}
