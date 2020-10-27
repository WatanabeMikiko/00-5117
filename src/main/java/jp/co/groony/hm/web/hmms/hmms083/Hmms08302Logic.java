package jp.co.groony.hm.web.hmms.hmms083;

import java.io.File;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.logic.StorageLimitLogic;
import jp.co.groony.hm.util.FileUtil;
import jp.co.groony.util.GrFile;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.model.FileHeader;

/**
 * 電子カルテ 画像アップリンク ページクラス
 * <p/>
 * ※圧縮されたZIPファイルを画像ディレクトリに解凍する
 */
public class Hmms08302Logic extends Hmms083Logic {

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
	 * @return 成否
	 */
	public boolean upload(Integer companyCd, Integer officeCd, Long termId, String upFile) {

		try {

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
			sbImage.append(HmConst.OFFICE_FOLDER_NAME);
			sbImage.append(File.separator);
			sbImage.append(officeCd);
			sbImage.append(File.separator);
			sbImage.append(HmConst.TABLET_HISTORY_FOLDER_NAME);

			// 格納先ディレクトリが存在しない場合 作成。
			GrFile.makeDirectory(sbImage.toString());

			ZipFile zipFile = new ZipFile(upFile);

			if (zipFile.isEncrypted()) {
				zipFile.setPassword(FileUtil.PASS_WORD);
			}

			@SuppressWarnings("unchecked")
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

		} catch (Exception e) {
			return false;
		}
		return true;
	}

	/**
	 * 容量制限ファイルに追加
	 * @throws Exception
	 */
	private void regStorageLimit(Integer companyCd, Integer officeCd, Integer kokyakuCd, String fpath, long fsize) throws Exception {

		// 容量制限ファイルに追加
		this.storageLimitLogic.regFile(companyCd, officeCd, kokyakuCd, HmConst.HCD_FILE_TYPE_1, fpath, fsize, null, HmConst.WEB_SYSTEM_USERID, null);
	}
}
