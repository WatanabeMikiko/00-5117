package jp.co.groony.hm.batch.statical.hmma.hmma000;

import java.io.IOException;

import javax.mail.internet.ParseException;

import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.AfterFollowMailSendTempDao;
import jp.co.groony.hm.dao.CtiReceivedHistoryDao;
import jp.co.groony.hm.dao.EcSessionCartGoodsAmountDao;
import jp.co.groony.hm.dao.GoodsInOutInputTempDao;
import jp.co.groony.hm.dao.GoodsProperStockTempDao;
import jp.co.groony.hm.dao.HirePurchaseDetailsTmpDao;
import jp.co.groony.hm.dao.HirePurchaseTmpDao;
import jp.co.groony.hm.dao.KoAtoneceTmpIndividualDao;
import jp.co.groony.hm.dao.LetterTmpIndividualDao;
import jp.co.groony.hm.dao.MgBakIndividualDao;
import jp.co.groony.hm.dao.MgTmpIndividualDao;
import jp.co.groony.hm.dao.OrderListInputTempDao;
import jp.co.groony.hm.dao.SalesCourseTicketProcessChargeTmpDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsTmpDao;
import jp.co.groony.hm.dao.SalesDetailsTmpDao;
import jp.co.groony.hm.dao.SalesGoodsProcessChargeTmpDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeGoodsTempDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeTicketsTempDao;
import jp.co.groony.hm.dao.SalesTmpDao;
import jp.co.groony.hm.dao.SendEnqBakKokyakuDao;
import jp.co.groony.hm.dao.SendEnqTmpKokyakuDao;

import org.apache.log4j.Logger;


/**
 * メルマガ、アンケート、簡単宛名でのメール配信リストテンポラリテーブル削除
 * 顧客一括設定でのテンポラリテーブル削除
 *
 * @author ikemoto
*/
public class Hmma00001STask extends HmSTask{

	/**
	 * 子クラス用のロガー
	 */
    private static Logger clog = Logger.getLogger(Hmma00001STask.class);

	public MgBakIndividualDao mgBakIndividualDao;

	public MgTmpIndividualDao mgTmpIndividualDao;

	public SendEnqBakKokyakuDao sendEnqBakKokyakuDao;

	public SendEnqTmpKokyakuDao sendEnqTmpKokyakuDao;

	public LetterTmpIndividualDao letterTmpIndividualDao;

	public KoAtoneceTmpIndividualDao koAtoneceTmpIndividualDao;

	public AfterFollowMailSendTempDao afterFollowMailSendTempDao;

	public GoodsInOutInputTempDao goodsInOutInputTempDao;

	public GoodsProperStockTempDao goodsProperStockTempDao;

	public OrderListInputTempDao orderListInputTempDao;

	public EcSessionCartGoodsAmountDao ecSessionCartGoodsAmountDao;

	public SalesGoodsProcessChargeTmpDao salesGoodsProcessChargeTmpDao;
	
	public SalesCourseTicketProcessChargeTmpDao salesCourseTicketProcessChargeTmpDao;

	public SalesCourseTicketsDetailsTmpDao salesCourseTicketsDetailsTmpDao;
	
	public SalesMonthlyMembershipFeeGoodsTempDao salesMonthlyMembershipFeeGoodsTempDao;
	
	public SalesMonthlyMembershipFeeTicketsTempDao salesMonthlyMembershipFeeTicketsTempDao;
	
	public HirePurchaseDetailsTmpDao hirePurchaseDetailsTmpDao;

	public HirePurchaseTmpDao hirePurchaseTmpDao;

	public SalesDetailsTmpDao salesDetailsTmpDao;

	public SalesTmpDao salesTmpDao;
	
	public CtiReceivedHistoryDao ctiReceivedHistoryDao;

	public void executeTask() throws IOException, ParseException {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

    	//メルマガ
    	this.mgBakIndividualDao.delete5Hour();
    	this.mgTmpIndividualDao.delete5Hour();
    	//アンケート
    	this.sendEnqBakKokyakuDao.delete5Hour();
    	this.sendEnqTmpKokyakuDao.delete5Hour();
    	//簡単宛名
    	this.letterTmpIndividualDao.delete5Hour();
    	//顧客
    	this.koAtoneceTmpIndividualDao.delete5Hour();
    	//アフターフォローメール
    	this.afterFollowMailSendTempDao.delete5Hour();
    	//商品入出庫入力一時テーブル
    	this.goodsInOutInputTempDao.delete5Hour();
    	//適正在庫一時テーブル
    	this.goodsProperStockTempDao.delete5Hour();
    	//注文リスト入力一時テーブル
    	this.orderListInputTempDao.delete5Hour();
    	//セッション買い物カゴ
    	this.ecSessionCartGoodsAmountDao.delete3Hour();
    	//商品工程施術担当者(会計前保存用)
    	this.salesGoodsProcessChargeTmpDao.deleteNotExistReservation();	
    	//コースチケット商品工程施術担当者(会計前保存用)
    	this.salesCourseTicketProcessChargeTmpDao.deleteNotExistReservation();
    	//販売済コースチケット明細(会計前保存用)
    	this.salesCourseTicketsDetailsTmpDao.deleteNotExistReservation(); 	
    	//販売月会費商品明細書（会計前保管用）
    	this.salesMonthlyMembershipFeeGoodsTempDao.deleteNotExistReservation();
    	//販売月会費チケット明細書（会計前保管用）
    	this.salesMonthlyMembershipFeeTicketsTempDao.deleteNotExistReservation();   	
    	//分割払明細（会計前保存用）
    	this.hirePurchaseDetailsTmpDao.deleteNotExistReservation();
    	//分割払（会計前保存用）
    	this.hirePurchaseTmpDao.deleteNotExistReservation();
    	//売上明細（会計前保存用）
    	this.salesDetailsTmpDao.deleteNotExistReservation();
    	//売上（会計前保存用）
    	this.salesTmpDao.deleteNotExistReservation();
    	//着信履歴
    	this.ctiReceivedHistoryDao.delete7Day();

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
	}

}