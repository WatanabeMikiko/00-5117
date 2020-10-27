package jp.co.groony.hm.web.hmms.hmms083;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PosSyncTableDao;
import jp.co.groony.hm.dao.TabletTermDao;
import jp.co.groony.hm.dto.TabletTermDto;
import jp.co.groony.hm.util.FileUtil;

/**
 * 電子カルテ 同期処理 （APKダウンロード） ページクラス
 */
public class Hmms08303Logic extends Hmms083Logic {

	/**
	 * POS同期対象テーブル情報 Dao
	 */
	public PosSyncTableDao posSyncTableDao;

	/**
	 * タブレット端末 Dao
	 */
	public TabletTermDao tabletTermDao;

	/**
	 * 対象の画像ファイルをZIPに圧縮する
	 *
	 * @param companyCd
	 *            会社コード
	 * @param officeCd
	 *            店舗コード
	 * @param serial
	 *            タブレット端末ID
	 * @return ZIP圧縮したファイルパス
	 * @throws IOException
	 */
	public String zipApkFile(final Integer companyCd, final Integer officeCd, final Long serial, final Date baseDate)
			throws IOException {

		TabletTermDto term = this.tabletTermDao.selectByUniqueId(serial);

		if (term == null) {
			return "";
		}

		// APKファイル
		StringBuffer sbCompany = new StringBuffer();
		sbCompany.append(hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
		sbCompany.append(File.separator);
		sbCompany.append(HmConst.SQLITE_DIRECTORY);
		sbCompany.append(File.separator);
		sbCompany.append(HmConst.SQLITE_SUB_DIRECTORY);
		sbCompany.append(File.separator);
		sbCompany.append(HmConst.TABLET_APK_FILE);

		if (!FileUtil.isExistFile(sbCompany.toString())) {
			// APKが無い場合は無し
			return null;
		}

		// 端末を更新中にする
		term.setUpdUser(HmConst.WEB_SYSTEM_USERID);
		term.setSyncDate(getDbCurrentTimestamp());
		term.setUpdateFlag(true);
		this.tabletTermDao.update(term);

		// ファイルパス返却
		return sbCompany.toString();
	}

	/**
	 * DB現在日時取得
	 */
	private Timestamp getDbCurrentTimestamp() {

		return this.posSyncTableDao.selectCurrentTimestamp();
	}
}
