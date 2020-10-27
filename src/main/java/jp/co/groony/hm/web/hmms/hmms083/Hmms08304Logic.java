package jp.co.groony.hm.web.hmms.hmms083;

import java.io.File;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.logic.StorageLimitLogic;
import jp.co.groony.hm.util.FileUtil;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.model.FileHeader;

/**
 * 電子カルテ ファイルアップロード ページクラス
 * <p/>
 * ※圧縮されたZIPファイルを種別に応じたディレクトリに解凍する
 */
public class Hmms08304Logic extends Hmms083Logic {

	/**
	 * アップロード種別：ログ
	 */
	private static final String UPLOAD_TYPE_LOG = "1";

	/**
	 * アップロード種別：商品
	 */
	private static final String UPLOAD_TYPE_GOODS = "2";

	/**
	 * アップロード種別：契約書
	 */
	private static final String UPLOAD_TYPE_CONTRACT = "3";

	/**
	 * 商品 Dao
	 */
	public GoodsDao goodsDao;

	/**
	 * 容量制限 ロジック
	 */
	public StorageLimitLogic storageLimitLogic;

	/**
	 * ファイルアップロード
	 *
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param termId 端末ID
	 * @param upFile アップロードファイルパス
	 * @param upType アップロード種別
	 * @return 成否
	 */
	@SuppressWarnings("unchecked")
	public boolean upload(Integer companyCd, Integer officeCd, Long termId, String upFile, String upType) {

		try {

			// 会社フォルダ
			StringBuffer sbCompany = new StringBuffer();
			sbCompany.append(hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
			sbCompany.append(File.separator);
			sbCompany.append(HmConst.COMPANY_FOLDER_NAME);
			sbCompany.append(File.separator);
			sbCompany.append(companyCd);
			sbCompany.append(File.separator);

			// フォルダ
			StringBuffer sbImage = null;

			// 種別に応じた箇所へアップロード
			if (UPLOAD_TYPE_LOG.equals(upType)) {
				sbImage = new StringBuffer();
				sbImage.append(hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
				sbImage.append(File.separator);
				sbImage.append(HmConst.TABLET_LOG_FOLDER_NAME);
				sbImage.append(File.separator);
				sbImage.append(companyCd);
				sbImage.append(File.separator);
				sbImage.append(officeCd);
				sbImage.append(File.separator);
				sbImage.append(termId);
			} else if (UPLOAD_TYPE_GOODS.equals(upType)) {
				sbImage = new StringBuffer(sbCompany);
				sbImage.append(File.separator);
				sbImage.append(HmConst.GOODS_FOLDER_NAME);
			} else if (UPLOAD_TYPE_CONTRACT.equals(upType)) {
				sbImage = new StringBuffer(sbCompany);
				sbImage.append(HmConst.OFFICE_FOLDER_NAME);
				sbImage.append(File.separator);
				sbImage.append(officeCd);
				sbImage.append(File.separator);
				sbImage.append(HmConst.TABLET_CONTRACT_FOLDER_NAME);
			} else {
				throw new IllegalArgumentException("ファイルアップロード処理で想定外の引数が指定されています。引数:" + upType);
			}

			// 格納先ディレクトリが存在しない場合 作成。
			GrFile.makeDirectory(sbImage.toString());

			if (UPLOAD_TYPE_LOG.equals(upType)) {
				File src = new File(upFile);
				sbImage.append(File.separator);
				sbImage.append(GrDate.getSysDateTimeStr("yyyyMMddhhmmss") + "_" + src.getName());
				File dest = new File(sbImage.toString());
				src.renameTo(dest);
			} else if (UPLOAD_TYPE_GOODS.equals(upType)) {

				ZipFile zipFile = new ZipFile(upFile);
				List<FileHeader> fileHeaderList = zipFile.getFileHeaders();

				for (FileHeader fileHeader : fileHeaderList) {
					if (fileHeader != null && !fileHeader.isDirectory()) {
						String fileName = fileHeader.getFileName();
						fileName = fileName.replace("\\", File.separator);
						String id = fileName.substring(0, fileName.indexOf("/"));
						String name = fileName.substring(fileName.indexOf("/") + 1);

						// ZIPファイルのディレクトリは商品IDなのでそれを元に商品情報を更新する
						GoodsDto dto = goodsDao.selectById(companyCd, id);
						dto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
						dto.setGdsGoodsImage(name);
						goodsDao.update(dto);
						fileHeader.setFileName(id + File.separator + HmConst.GOODS_IMG_FOLDER_NAME + File.separator + name);
						zipFile.extractFile(fileHeader, sbImage.toString());
					}
				}
			} else if (UPLOAD_TYPE_CONTRACT.equals(upType)) {

				ZipFile zipFile = new ZipFile(upFile);

				if (zipFile.isEncrypted()) {
					zipFile.setPassword(FileUtil.PASS_WORD);
				}

				List<FileHeader> fileHeaderList = zipFile.getFileHeaders();

				for (FileHeader fileHeader : fileHeaderList) {
					if (fileHeader != null && !fileHeader.isDirectory()) {
						String fileName = fileHeader.getFileName();
						String regName = sbImage.toString().substring(sbImage.indexOf("hm_data"));
						int st = fileName.indexOf("cds");
						int ed = fileName.indexOf("cde");
						if (st > 0 && ed > 0) {
							String kokyaku = fileName.substring(st, ed).replace("_", "").replaceAll("[a-z]", "");
							regStorageLimit(companyCd, officeCd, Integer.valueOf(kokyaku), regName + File.separator + fileName, fileHeader.getUncompressedSize());
						} else {
							regStorageLimit(companyCd, officeCd, null, regName + File.separator + fileName, fileHeader.getUncompressedSize());
						}
						zipFile.extractFile(fileHeader, sbImage.toString());
					}
				}
			}

			// ZIPファイル削除
			FileUtil.deleteFile(upFile);

		} catch (Exception e) {
			throw new IllegalArgumentException("ファイルアップロード処理で異常が発生しました。\r\n" + e.getMessage());
		}
		return true;
	}

	/**
	 * 容量制限ファイルに追加
	 * @throws Exception
	 */
	private void regStorageLimit(Integer companyCd, Integer officeCd, Integer kokyakuCd, String fpath, long fsize) throws Exception {

		// 容量制限ファイルに追加
		this.storageLimitLogic.regFile(companyCd, officeCd, kokyakuCd, HmConst.HCD_FILE_TYPE_3, fpath, fsize, null, HmConst.WEB_SYSTEM_USERID, null);
	}
}
