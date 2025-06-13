package jp.co.groony.hm.logic;

import org.apache.log4j.Logger;

import jp.co.groony.hm.dao.PosSyncDataArchiveDao;

/**
 * 同期処理 データ削除（アーカイブ） ロジック
 * @author shirokawa
 */
public class PosSyncDataArchiveLogic {

/*----------------------------------------------*/
/* メンバ変数 									*/
/*----------------------------------------------*/

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(PosSyncDataArchiveLogic.class);

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

	/**
	 *同期処理 データ削除（アーカイブ） Dao
	 */
	public PosSyncDataArchiveDao posSyncDataArchiveDao;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 売上データがアーカイブになっているか？
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 *   true:アーカイブ（sync_kbnが9）
	 *   false:それ以外（データなしも含む）
	 */
	public boolean isArchiveSales(Integer companyCd, Integer officeCd, String termId, Integer salesNo) {

		Boolean archive = this.posSyncDataArchiveDao.selectArchiveSales(companyCd, officeCd, termId, salesNo);

		if(archive != null && Boolean.TRUE.equals(archive)) {
			return true;
		}

		return false;
	}

	/**
	 * 売上データをアーカイブから戻す
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	public void unarchiveSales(Integer companyCd, Integer officeCd, String termId, Integer salesNo) {


		Boolean archive = this.posSyncDataArchiveDao.selectArchiveSales(companyCd, officeCd, termId, salesNo);

		clog.info("売上データをアーカイブから戻す companyCd:" + companyCd + " officeCd:" + officeCd + " termId:" + termId + " salesNo:" + salesNo + " archive:" + archive);

		int cnt;

		if(archive != null && Boolean.TRUE.equals(archive)) {

			cnt = this.posSyncDataArchiveDao.updateUnarchiveSales(companyCd, officeCd, termId, salesNo);
			clog.info("updateUnarchiveSales:" + cnt);

			cnt = this.posSyncDataArchiveDao.updateUnarchiveSalesCombineAdd(companyCd, officeCd, termId, salesNo);
			clog.info("updateUnarchiveSalesCombineAdd:" + cnt);

			cnt = this.posSyncDataArchiveDao.updateUnarchiveSalesCombineBaseDao(companyCd, officeCd, termId, salesNo);
			clog.info("updateUnarchiveSalesCombineBaseDao:" + cnt);

			cnt = this.posSyncDataArchiveDao.updateUnarchiveSalesDetailsDao(companyCd, officeCd, termId, salesNo);
			clog.info("updateUnarchiveSalesDetailsDao:" + cnt);

			cnt = this.posSyncDataArchiveDao.updateUnarchiveSalesDetailsCombineAdd(companyCd, officeCd, termId, salesNo);
			clog.info("updateUnarchiveSalesDetailsCombineAdd:" + cnt);

			cnt = this.posSyncDataArchiveDao.updateUnarchiveSalesDetailsCombineBase(companyCd, officeCd, termId, salesNo);
			clog.info("updateUnarchiveSalesDetailsCombineBase:" + cnt);

			cnt = this.posSyncDataArchiveDao.updateUnarchiveSalesDetailsTax(companyCd, officeCd, termId, salesNo);
			clog.info("updateUnarchiveSalesDetailsTax:" + cnt);

			cnt = this.posSyncDataArchiveDao.updateUnarchiveSalesGroup(companyCd, officeCd, termId, salesNo);
			clog.info("updateUnarchiveSalesGroup:" + cnt);

			cnt = this.posSyncDataArchiveDao.updateUnarchiveSalesStaff(companyCd, officeCd, termId, salesNo);
			clog.info("updateUnarchiveSalesStaff:" + cnt);

			cnt = this.posSyncDataArchiveDao.updateUnarchiveSalesStaffTax(companyCd, officeCd, termId, salesNo);
			clog.info("updateUnarchiveSalesStaffTax:" + cnt);

			cnt = this.posSyncDataArchiveDao.updateUnarchiveSalesTax(companyCd, officeCd, termId, salesNo);
			clog.info("updateUnarchiveSalesTax:" + cnt);

			cnt = this.posSyncDataArchiveDao.updateUnarchiveCardReconciliation(companyCd, officeCd, termId, salesNo);
			clog.info("updateUnarchiveCardReconciliation:" + cnt);

			cnt = this.posSyncDataArchiveDao.updateUnarchiveSalesReceiptData(companyCd, officeCd, termId, salesNo);
			clog.info("updateUnarchiveSalesReceiptData:" + cnt);

		}

	}

}
