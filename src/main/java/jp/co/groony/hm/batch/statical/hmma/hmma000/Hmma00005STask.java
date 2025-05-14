package jp.co.groony.hm.batch.statical.hmma.hmma000;

import org.apache.log4j.Logger;

import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CardReconciliationDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.ReservationDetailsDao;
import jp.co.groony.hm.dao.ReservationSpecificEquipmentDao;
import jp.co.groony.hm.dao.ReservationStaffDao;
import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.dao.SalesChargeTicketsHistoryDao;
import jp.co.groony.hm.dao.SalesChargeTicketsUsedHistoryDao;
import jp.co.groony.hm.dao.SalesCombineAddDao;
import jp.co.groony.hm.dao.SalesCombineBaseDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsTmpDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDetailsCombineAddDao;
import jp.co.groony.hm.dao.SalesDetailsCombineBaseDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dao.SalesDetailsTaxDao;
import jp.co.groony.hm.dao.SalesGroupDao;
import jp.co.groony.hm.dao.SalesReceiptDataDao;
import jp.co.groony.hm.dao.SalesStaffDao;
import jp.co.groony.hm.dao.SalesStaffTaxDao;
import jp.co.groony.hm.dao.SalesTaxDao;
import jp.co.groony.hm.dao.TreatmentTimeDao;

/**
 * POS側データ削除（アーカイブ）自動化に伴い対象データを生成
 *
 * @author m.utaka
 */
public class Hmma00005STask extends HmSTask{

	/**
	 * 子クラス用のロガー
	 */
    private static Logger clog = Logger.getLogger(Hmma00005STask.class);

	public ReservationDao reservationDao;																				// 予約
	public ReservationDetailsDao reservationDetailsDao;																	// 予約詳細
	public ReservationStaffDao reservationStaffDao;																		// 予約施術担当者
	public ReservationSpecificEquipmentDao reservationSpecificEquipmentDao;											// 予約特定機材
	public TreatmentTimeDao treatmentTimeDao;																			// 測定施術時間
	public SalesDao salesDao;																							// 売上
	public SalesCombineAddDao salesCombineAddDao;																		// 別会計売上
	public SalesCombineBaseDao salesCombineBaseDao;																		// 合算前売上
	public SalesDetailsDao salesDetailsDao;																				// 売上明細
	public SalesDetailsCombineAddDao salesDetailsCombineAddDao;															// 別会計売上明細
	public SalesDetailsCombineBaseDao salesDetailsCombineBaseDao;														// 合算前売上明細
	public SalesDetailsTaxDao salesDetailsTaxDao;																		// 売上明細消費税
	public SalesGroupDao salesGroupDao;																					// 売上グループ
	public SalesStaffDao salesStaffDao;																					// スタッフ売上
	public SalesStaffTaxDao salesStaffTaxDao;																			// スタッフ売上消費税
	public SalesTaxDao salesTaxDao;																						// 売上消費税
	public SalesChargeTicketsDao salesChargeTicketsDao;																	// 販売済チャージチケット
	public SalesChargeTicketsHistoryDao salesChargeTicketsHistoryDao;													// 販売済チャージチケット履歴
	public SalesChargeTicketsUsedHistoryDao salesChargeTicketsUsedHistoryDao;											// 販売済チャージチケット利用済み履歴
	public SalesCourseTicketsDao salesCourseTicketsDao;																	// 販売済コースチケット
	public SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;													// 販売済コースチケット明細
	public CardReconciliationDao cardReconciliationDao;																	// クレジットカード消込
	public SalesCourseTicketsDetailsTmpDao salesCourseTicketsDetailsTmpDao;											// 販売済コースチケット明細(会計前保存用)
	public SalesReceiptDataDao salesReceiptDataDao;																		//売上レシートデータ

	/**
	 * メインタスク
	 */
	public void executeTask() throws Exception {
		clog.info("[executeTask]タスクのメイン処理を開始します。[Hmma00005STask] ");
		try {

			// 予約関連
			this.reservationDao.createDataArchiveTemp();
			this.reservationDao.createDataArchiveIndex();
			this.reservationDao.updateDataArchiveSyncKbn();
			this.reservationDetailsDao.updateDataArchiveSyncKbn();
			this.reservationStaffDao.updateDataArchiveSyncKbn();
			this.reservationSpecificEquipmentDao.updateDataArchiveSyncKbn();
			this.treatmentTimeDao.updateDataArchiveSyncKbn();

			// 売上関連
			this.salesDao.createDataArchiveTemp();
			this.salesDao.createDataArchiveIndex();
			this.salesDao.updateDataArchiveSyncKbn();
			this.salesCombineAddDao.updateDataArchiveSyncKbn();
			this.salesCombineBaseDao.updateDataArchiveSyncKbn();
			this.salesDetailsDao.updateDataArchiveSyncKbn();
			this.salesDetailsCombineAddDao.updateDataArchiveSyncKbn();
			this.salesDetailsCombineBaseDao.updateDataArchiveSyncKbn();
			this.salesDetailsTaxDao.updateDataArchiveSyncKbn();
			this.salesGroupDao.updateDataArchiveSyncKbn();
			this.salesStaffDao.createDataArchiveTemp();
			this.salesStaffDao.createDataArchiveIndex();
			this.salesStaffDao.updateDataArchiveSyncKbn();
			this.salesStaffTaxDao.updateDataArchiveSyncKbn();
			this.salesTaxDao.updateDataArchiveSyncKbn();
			this.cardReconciliationDao.updateDataArchiveSyncKbn();
			this.salesReceiptDataDao.updateDataArchiveSyncKbn();

			// チケット関連
			this.salesChargeTicketsDao.createDataArchiveTemp();
			this.salesChargeTicketsDao.createDataArchiveIndex();
			this.salesChargeTicketsDao.updateDataArchiveSyncKbn();
			this.salesChargeTicketsHistoryDao.updateDataArchiveSyncKbn();
			this.salesChargeTicketsUsedHistoryDao.updateDataArchiveSyncKbn();
			this.salesCourseTicketsDao.createDataArchiveTemp();
			this.salesCourseTicketsDao.createDataArchiveIndex();
			this.salesCourseTicketsDao.updateDataArchiveSyncKbn();
			this.salesCourseTicketsDetailsDao.updateDataArchiveSyncKbn();
			this.salesCourseTicketsDetailsTmpDao.updateDataArchiveSyncKbn();

		} catch (Exception e) {
			this.exceptionPrint(e);
		}
		clog.info("[executeTask]タスクのメイン処理を終了します。[Hmma00005STask] ");
	}

	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint(Exception e) {
		clog.error("############################################################");
		clog.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i = 0, n = elements.length; i < n; i++) {
			clog.error(elements[i].getFileName() + ":"
					+ elements[i].getLineNumber() + " ==> "
					+ elements[i].getMethodName() + "()");
		}
		clog.error("############################################################");
	}
}
