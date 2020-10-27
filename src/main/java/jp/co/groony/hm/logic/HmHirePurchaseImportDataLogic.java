/**
 *
 */
package jp.co.groony.hm.logic;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HirePurchaseImportDataTransitionDao;
import jp.co.groony.hm.dto.HirePurchaseImportDataTransitionDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrFile;

import org.seasar.framework.util.StringUtil;

/**
 * 売掛金インポート情報に関する共通ロジック
 *
 * @author k.watabe
 *
 */
public class HmHirePurchaseImportDataLogic {

	/**
	 * 売掛金インポート情報移行管理TBL DAO
	 */
	public HirePurchaseImportDataTransitionDao hirePurchaseImportDataTransitionDao;

	/**
	 * 売掛金インポート情報移行管理情報取得
	 * @param companyCd
	 * @throws IOException
	 */
	public HirePurchaseImportDataTransitionDto selectHirePurchaseImportDataTransition(final Integer companyCd) throws IOException {

		HirePurchaseImportDataTransitionDto hdtDto = this.hirePurchaseImportDataTransitionDao.selectById(companyCd);

		if(null == hdtDto) hdtDto = new HirePurchaseImportDataTransitionDto();

		// インポート処理結果ファイルの内容を設定
		String impRet = GrFile.readTextFile(this.getImportResultFilePath(companyCd, HmConst.RESULT_TXT_PATH), "UTF-8", true, 1000);
		hdtDto.setHdtImportResult(impRet);

		return hdtDto;
	}

	/**
	 * 売掛金情報インポート処理結果ファイルパスの取得
	 * @param companyCd
	 * @param fileName
	 * @throws IOException
	 */
	public String getImportResultFilePath(final Integer companyCd, final String fileName) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator +
			HmConst.RKANRI_FOLDER_NAME +
			File.separator +
			HmConst.IMPORT_DATA_FOLDER_NAME;
		if (StringUtil.isNotEmpty(fileName)) ret += File.separator + HmConst.RESULT_TXT_PATH;

		return ret;
	}

	/**
	 * インポートデータテンポラリフォルダパスを取得
	 * @param companyCd
	 * @param loginUserId
	 * @param fileName
	 * @return アップロード先パス
	 * @throws IOException
	 */
	public String getUploadHirePurchaseImpTmpDir(final Integer companyCd, final String loginUserId) throws IOException {

		HmProp hmProp = new HmProp();
		// インポートデータファイルテンポラリフォルダ
		String salesImpTmpDir =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator +
			HmConst.USER_FOLDER_NAME +
			File.separator +
			loginUserId +
			File.separator +
			HmConst.IMPORT_HIRE_PURCHASE_DATA_TEMP_FOLDER_NAME;

		return salesImpTmpDir;
	}
}