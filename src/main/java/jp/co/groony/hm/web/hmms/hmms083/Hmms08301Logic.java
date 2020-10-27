package jp.co.groony.hm.web.hmms.hmms083;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.BeautyDefaultImagesDao;
import jp.co.groony.hm.dao.BeautyThumbnailCatalogDao;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KarteInfoDao;
import jp.co.groony.hm.dao.PosSyncTableDao;
import jp.co.groony.hm.dao.TabletTermDao;
import jp.co.groony.hm.dto.BeautyDefaultImagesDto;
import jp.co.groony.hm.dto.BeautyThumbnailCatalogDto;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KarteInfoDto;
import jp.co.groony.hm.dto.TabletTermDto;
import jp.co.groony.hm.util.FileUtil;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 電子カルテ 同期処理 （全画像ダウンロード） ページクラス
 * <p/>
 * ※対象の画像ファイルをディレクトリ毎1つのZIPに圧縮してダウンロードする
 */
public class Hmms08301Logic extends Hmms083Logic {

	/**
	 * POS同期対象テーブル情報 Dao
	 */
	public PosSyncTableDao posSyncTableDao;

	/**
	 * タブレット端末 Dao
	 */
	public TabletTermDao tabletTermDao;

	/**
	 * 会社 Dao
	 */
	public CompanyDao companyDao;

	/**
	 * 販促ユーザ Dao
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 商品 Dao
	 */
	public GoodsDao goodsDao;

	/**
	 * 基本カルテ画像 Dao
	 */
	public BeautyDefaultImagesDao beautyDefaultImagesDao;

	/**
	 * サムネイル画像 Dao
	 */
	public BeautyThumbnailCatalogDao beautyThumbnailCatalogDao;

	/**
	 * カルテ履歴画像 Dao
	 */
	public KarteInfoDao karteInfoDao;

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
	public String zipImageFile(final Integer companyCd, final Integer officeCd, final Long serial, final Date baseDate)
			throws IOException {

		TabletTermDto term = this.tabletTermDao.selectByUniqueId(serial);

		if (term == null) {
			return "";
		}

		Timestamp stamp = null;

		if (baseDate != null) {
			stamp = term.getSyncDate();
		}

		CompanyDto company = this.companyDao.selectById(companyCd);
		List<HansokuUserDto> users = this.hansokuUserDao.selectByImage(companyCd, officeCd, stamp);
		List<GoodsDto> goods = this.goodsDao.selectByImage(companyCd, stamp);
		List<BeautyDefaultImagesDto> images = this.beautyDefaultImagesDao.selectByImage(companyCd, officeCd, stamp);
		List<BeautyThumbnailCatalogDto> catalogs = this.beautyThumbnailCatalogDao.selectByImage(companyCd, officeCd,
				stamp);
		List<KarteInfoDto> kartes = this.karteInfoDao.selectByImage(companyCd, officeCd, stamp);

		// 会社フォルダ
		StringBuffer sbCompany = new StringBuffer();
		sbCompany.append(hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
		sbCompany.append(File.separator);
		sbCompany.append(HmConst.COMPANY_FOLDER_NAME);
		sbCompany.append(File.separator);
		sbCompany.append(companyCd);
		sbCompany.append(File.separator);

		// 取得画像フォルダ
		StringBuffer sbImage = new StringBuffer(sbCompany);
		sbImage.append("%1$s");
		sbImage.append(File.separator);
		sbImage.append("%2$s");
		sbImage.append(File.separator);
		sbImage.append("%3$s");
		sbImage.append(File.separator);
		sbImage.append("%4$s");

		// ZIP出力フォルダ
		StringBuffer out = new StringBuffer();
		out.append(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
		out.append(File.separator);
		out.append(HmConst.PUT_TABLET_DIRECTORY);
		out.append(File.separator);
		out.append(HmConst.TEMP_FOLDER_NAME);
		out.append(File.separator);
		out.append(companyCd);
		out.append(File.separator);
		out.append(officeCd);
		out.append(File.separator);
		out.append(serial);
		out.append(File.separator);

		StringBuffer tempPath = new StringBuffer(out);
		tempPath.append("%1$s");
		tempPath.append(File.separator);
		tempPath.append("%2$s");

		String srcPath = null;
		String outPath = null;
		boolean isLogoZIp = false;
		boolean isUserZIp = false;
		boolean isGoodsZIp = false;
		boolean isDefaultZIp = false;
		boolean isTumbnailZIp = false;
		boolean isKareteZIp = false;

		// 会社ロゴ
		if (!GrStr.isBlank(company.getCoLogoImage())) {

			// 出力先ディレクトリ
			String destPath = String.format(tempPath.toString(), HmConst.COMPANY_LOGO_FOLDER_NAME, "");

			GrFile.makeDirectory(destPath);

			srcPath = sbCompany.toString() + HmConst.COMPANY_LOGO_FOLDER_NAME + File.separator + company.getCoLogoImage();

			if (isModified(stamp, srcPath)) {
				outPath = String.format(tempPath.toString(), HmConst.COMPANY_LOGO_FOLDER_NAME, company.getCoLogoImage());
				FileUtil.copyTransfer(srcPath, outPath);
				isLogoZIp = true;
			}
		}

		// スタッフ画像の複写
		for (HansokuUserDto dto : users) {

			// 出力先ディレクトリ
			String destPath = String.format(tempPath.toString(), HmConst.USER_FOLDER_NAME, dto.getHaUserDataDir());

			GrFile.makeDirectory(destPath);

			srcPath = String.format(sbImage.toString(), HmConst.USER_FOLDER_NAME, dto.getHaUserDataDir(),
					HmConst.USER_IMG_FOLDER_NAME, dto.getHaUserImage());

			if (isModified(stamp, srcPath)) {
				outPath = String.format(tempPath.toString() + File.separator + "%3$s", HmConst.USER_FOLDER_NAME,
						dto.getHaUserDataDir(), dto.getHaUserImage());
				FileUtil.copyTransfer(srcPath, outPath);
				isUserZIp = true;
			}
		}

		// 商品画像の複写
		for (GoodsDto dto : goods) {

			// 出力先ディレクトリ
			String destPath = String.format(tempPath.toString(), HmConst.GOODS_FOLDER_NAME, dto.getGdsGoodsId());

			GrFile.makeDirectory(destPath);

			srcPath = String.format(sbImage.toString(), HmConst.GOODS_FOLDER_NAME, dto.getGdsGoodsId(),
					HmConst.USER_IMG_FOLDER_NAME, dto.getGdsGoodsImage());

			if (isModified(stamp, srcPath)) {
				outPath = destPath + File.separator + dto.getGdsGoodsImage();
				FileUtil.copyTransfer(srcPath, outPath);
				isGoodsZIp = true;
			}
		}

		// 基本カルテ画像の複写
		for (BeautyDefaultImagesDto dto : images) {

			// 出力先ディレクトリ
			String destPath = String.format(tempPath.toString(), HmConst.TABLET_KARTE_FOLDER_NAME, "");

			GrFile.makeDirectory(destPath);

			boolean isSeccess = copyFile(sbImage.toString(), tempPath.toString(), HmConst.OFFICE_FOLDER_NAME, officeCd.toString(),
					HmConst.TABLET_KARTE_FOLDER_NAME, dto.getFileName(), stamp);
			if (isSeccess) {
				isDefaultZIp = true;
			}
		}

		// サムネイル画像の複写
		for (BeautyThumbnailCatalogDto dto : catalogs) {

			// 出力先ディレクトリ
			String destPath = String.format(tempPath.toString(), HmConst.TABLET_THUMBNAIL_FOLDER_NAME, "");

			GrFile.makeDirectory(destPath);

			boolean isSeccess = copyFile(sbImage.toString(), tempPath.toString(), HmConst.OFFICE_FOLDER_NAME, officeCd.toString(),
					HmConst.TABLET_THUMBNAIL_FOLDER_NAME, dto.getCatalogName(), stamp);
			if (isSeccess) {
				isTumbnailZIp = true;
			}
		}

		// カルテ履歴画像の複写
		for (KarteInfoDto dto : kartes) {

			// 出力先ディレクトリ
			String destPath = String.format(tempPath.toString(), HmConst.TABLET_HISTORY_FOLDER_NAME, "");

			GrFile.makeDirectory(destPath);

			boolean isSeccess = false;

			// メイン用画像ファイル
			isSeccess = copyFile(sbImage.toString(), tempPath.toString(), HmConst.OFFICE_FOLDER_NAME, officeCd.toString(),
					HmConst.TABLET_HISTORY_FOLDER_NAME, dto.getImagePath1(), stamp);
			if (isSeccess) {
				isKareteZIp = true;
			}
			isSeccess = copyFile(sbImage.toString(), tempPath.toString(), HmConst.OFFICE_FOLDER_NAME, officeCd.toString(),
					HmConst.TABLET_HISTORY_FOLDER_NAME, dto.getImagePath2(), stamp);
			if (isSeccess) {
				isKareteZIp = true;
			}
			isSeccess = copyFile(sbImage.toString(), tempPath.toString(), HmConst.OFFICE_FOLDER_NAME, officeCd.toString(),
					HmConst.TABLET_HISTORY_FOLDER_NAME, dto.getImagePath3(), stamp);
			if (isSeccess) {
				isKareteZIp = true;
			}

			// メモ用画像ファイル
			isSeccess = copyFile(sbImage.toString(), tempPath.toString(), HmConst.OFFICE_FOLDER_NAME, officeCd.toString(),
					HmConst.TABLET_HISTORY_FOLDER_NAME, dto.getMemoPath1(), stamp);
			if (isSeccess) {
				isKareteZIp = true;
			}
			isSeccess = copyFile(sbImage.toString(), tempPath.toString(), HmConst.OFFICE_FOLDER_NAME, officeCd.toString(),
					HmConst.TABLET_HISTORY_FOLDER_NAME, dto.getMemoPath2(), stamp);
			if (isSeccess) {
				isKareteZIp = true;
			}
			isSeccess = copyFile(sbImage.toString(), tempPath.toString(), HmConst.OFFICE_FOLDER_NAME, officeCd.toString(),
					HmConst.TABLET_HISTORY_FOLDER_NAME, dto.getMemoPath3(), stamp);
			if (isSeccess) {
				isKareteZIp = true;
			}
		}

		// ZIP出力リスト
		List<String> zipList = new ArrayList<String>();

		if (isLogoZIp) {
			// 会社ロゴ画像
			zipList.add(String.format(tempPath.toString(), HmConst.COMPANY_LOGO_FOLDER_NAME, ""));
		}
		if (isUserZIp) {
			// スタッフ画像
			zipList.add(String.format(tempPath.toString(), HmConst.USER_FOLDER_NAME, ""));
		}
		if (isGoodsZIp) {
			// 商品画像
			zipList.add(String.format(tempPath.toString(), HmConst.GOODS_FOLDER_NAME, ""));
		}
		if (isDefaultZIp) {
			// カルテデフォルト画像
			zipList.add(String.format(tempPath.toString(), HmConst.TABLET_KARTE_FOLDER_NAME, ""));
		}
		if (isTumbnailZIp) {
			// サムネイル画像
			zipList.add(String.format(tempPath.toString(), HmConst.TABLET_THUMBNAIL_FOLDER_NAME, ""));
		}
		if (isKareteZIp) {
			// カルテ画像
			zipList.add(String.format(tempPath.toString(), HmConst.TABLET_HISTORY_FOLDER_NAME, ""));
		}

		if (zipList.isEmpty()) {
			// ZIPリストに件数が無い場合は何もしない
			return "";
		}

		// ZIPファイルのパスを設定（会社コード_店舗コード_端末ID.zip）
		String zip = out.toString() + String.format("%1$s_%2$s_%3$s_view.zip", companyCd, officeCd, serial);

		File file = new File(zip);

		if (file.exists()) {
			// 既にあったら消す
			file.delete();
		}

		// ファイル圧縮
		boolean isSuccess = FileUtil.compressDirectory(zip, zipList, FileUtil.PASS_WORD);

		term.setUpdUser(HmConst.WEB_SYSTEM_USERID);
		term.setSyncDate(getDbCurrentTimestamp());
		this.tabletTermDao.update(term);

		if (isSuccess) {
			return zip;
		} else {
			return null;
		}
	}

	/**
	 * ファイルの複写処理
	 *
	 * @param src
	 *            コピー元
	 * @param dest
	 *            コピー先
	 * @param arg1
	 *            変数名1
	 * @param arg2
	 *            変数名2
	 * @param arg3
	 *            変数名3
	 * @param val
	 *            出力ファイル名
	 * @return 成否
	 */
	private boolean copyFile(String src, String dest, String arg1, String arg2, String arg3, String val, Timestamp stamp) {
		if (!GrStr.isBlank(val)) {
			String srcPath = String.format(src, arg1, arg2, arg3, val);
			String outPath = String.format(dest, arg3, val);
			if (isModified(stamp, srcPath)) {
				return FileUtil.copyTransfer(srcPath, outPath);
			} else {
				return false;
			}
		} else {
			return false;
		}
	}

	/**
	 * DB現在日時取得
	 */
	private Timestamp getDbCurrentTimestamp() {

		return this.posSyncTableDao.selectCurrentTimestamp();
	}

	/**
	 * ファイルの更新日時取得
	 *
	 * @param stamp 比較日
	 * @param filePath ファイルパス
	 * @return True 更新された False 更新されていない
	 */
	private boolean isModified(Timestamp stamp, String filePath) {

		if (stamp == null) {
			// 比較日がNULLの場合は更新対象
			return true;
		}
		long time = stamp.getTime();
		long modify = getLastModify(filePath);

		if (modify == 0) {
			// 更新日時が取れない場合は更新非対象
			return false;
		}
		if (time < modify) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ファイルの最終更新日時を取得
	 *
	 * @param filePath
	 * @return
	 */
	private long getLastModify(String filePath) {

		//画像の存在チェック
		if (!GrFile.isExistFile(filePath)) {
			return 0;
		}

		File file = new File(filePath);
		return file.lastModified();
	}
}
