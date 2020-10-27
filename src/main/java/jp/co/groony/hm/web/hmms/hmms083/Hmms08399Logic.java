package jp.co.groony.hm.web.hmms.hmms083;

import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PosSyncTableDao;
import jp.co.groony.hm.dao.TabletSyncManagementDao;
import jp.co.groony.hm.dao.TabletTermDao;
import jp.co.groony.hm.dto.TabletSyncManagementDto;
import jp.co.groony.hm.dto.TabletTermDto;

/**
 * 電子カルテ共通ロジック
 */
public class Hmms08399Logic {

	/**
	 * POS同期対象テーブル情報 Dao
	 */
	public PosSyncTableDao posSyncTableDao;

	/**
	 * タブレット同期管理 Dao
	 */
	public TabletSyncManagementDao tabletSyncManagementDao;

	/**
	 * タブレット端末管理 Dao
	 */
	public TabletTermDao termDao;

	/**
	 * 同期状態検索
	 *
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @return 同期端末有り／無し
	 */
	public boolean checkSync(final Integer companyCd, final Integer officeCd, final Long termId) {
		int cnt = tabletSyncManagementDao.selectByCcount(companyCd, officeCd, termId);
		if (cnt > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 同期状態管理にレコードを登録
	 *
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @return 同期端末有り／無し
	 */
	public void syncUsing(final Integer companyCd, final Integer officeCd, final Long termId) {
		TabletSyncManagementDto dto = new TabletSyncManagementDto();
		dto.setCompanyCd(companyCd);
		dto.setOfficeCd(officeCd);
		dto.setTabTermId(termId);
		dto.setRegUser(HmConst.WEB_SYSTEM_USERID);
		dto.setRegDate(getDbCurrentTimestamp());
		tabletSyncManagementDao.insert(dto);
	}

	/**
	 * 同期状態管理からレコードを削除
	 *
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @return 同期端末有り／無し
	 */
	public void syncRelease(final Integer companyCd, final Integer officeCd, final Long termId) {
		tabletSyncManagementDao.deleteById(companyCd, officeCd, termId);
	}

	/**
	 * 端末を取得
	 *
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @return 同期端末有り／無し
	 */
	public TabletTermDto getTerm(final Long termId) {
		return this.termDao.selectByUniqueId(termId);
	}

	/**
	 * 端末状態を更新
	 *
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @return 同期端末有り／無し
	 */
	public void termSyncUpdate(final Long termId) {

		TabletTermDto term = termDao.selectByUniqueId(termId);

		if (term != null) {
			term.setSyncDate(getDbCurrentTimestamp());
			this.termDao.update(term);
		}
	}

	/**
	 * DB現在日時取得
	 */
	private Timestamp getDbCurrentTimestamp() {

		return this.posSyncTableDao.selectCurrentTimestamp();
	}
}
