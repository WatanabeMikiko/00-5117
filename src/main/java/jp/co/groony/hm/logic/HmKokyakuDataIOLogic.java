/**
 *
 */
package jp.co.groony.hm.logic;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 顧客情報インポート・エクスポートに関する共通ロジック 全文検索も追加(ikemoto)
 *
 * @author ootsubo
 *
 */
public class HmKokyakuDataIOLogic {

	/**
	 * 会社TBL DAO
	 */
	public CompanyDao companyDao;

	/**
	 * 顧客TBL DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 顧客情報移行管理情報取得
	 * 
	 * @throws IOException
	 */
	public CompanyDto selectKokyakuDataTransition(final Integer companyCd) throws IOException {

		CompanyDto companyDto = this.companyDao.selectKokyakuIoData(companyCd);

		if (null == companyDto) {
			companyDto = new CompanyDto();
		}

		// インポート・エクスポート処理結果ファイルの内容を設定
		String impRet = GrFile.readTextFile(this.getImportResultFilePath(companyCd), "UTF-8", true, 1000);
		companyDto.setKokyakuImportResult(impRet);
		String expRet = GrFile.readTextFile(this.getExportResultFilePath(companyCd), "UTF-8", true, 1000);
		companyDto.setKokyakuExportResult(expRet);

		// エクスポートファイル有無の設定
		companyDto.setKokyakuExportExist(this.isExistKokyakuExportFile(companyCd));

		return companyDto;
	}

	/**
	 * get the export details for the Ajax request for interview sheet question
	 * export
	 * 
	 * @throws IOException
	 */
	public CompanyDto selectKokyakuDataTransitionIsa(final Integer companyCd) throws IOException {

		CompanyDto companyDto = this.companyDao.selectKokyakuIoDataIsaCsv(companyCd);

		if (null == companyDto) {
			companyDto = new CompanyDto();
		}

		// インポート・エクスポート処理結果ファイルの内容を設定
		String expRet = GrFile.readTextFile(this.getIsaExportResultFilePath(companyCd), "UTF-8", true, 1000);
		companyDto.setKokyakuExportResult(expRet);

		// エクスポートファイル有無の設定
		companyDto.setKokyakuExportExist(this.isExistIsaExportFile(companyCd)); //return the export file path if it exists

		return companyDto;
	}

	/**
	 * get the export details for the Ajax request for beauty diagnosis export
	 * 
	 * @throws IOException
	 */
	public CompanyDto selectKokyakuDataTransitionKfbd(final Integer companyCd) throws IOException {

		CompanyDto companyDto = this.companyDao.selectKokyakuIoDataKfbdCsv(companyCd);
		if (null == companyDto) {
			companyDto = new CompanyDto();
		}
		// インポート・エクスポート処理結果ファイルの内容を設定
		String expRet = GrFile.readTextFile(this.getKfbdExportResultFilePath(companyCd), "UTF-8", true, 1000);
		companyDto.setKokyakuExportResult(expRet);
		// エクスポートファイル有無の設定
		companyDto.setKokyakuExportExist(this.isExistKfbdExportFile(companyCd)); //return the export file path if it exists
		return companyDto;
	}
	
	/**
	 * get the previous export details of the accounting details synergy japan
	 * 
	 * @throws IOException
	 */
	public CompanyDto selectKokyakuDataTransitionSalesDetails(final Integer companyCd) throws IOException {
		CompanyDto companyDto = this.companyDao.selectKokyakuIoDataSalesDetailsCsv(companyCd);
		if (null == companyDto) {
			companyDto = new CompanyDto();
		}
		// インポート・エクスポート処理結果ファイルの内容を設定
		String expRet = GrFile.readTextFile(this.getSalesExportResultFilePath(companyCd), "UTF-8", true, 1000);
		companyDto.setKokyakuExportResult(expRet);
		// エクスポートファイル有無の設定
		companyDto.setKokyakuExportExist(this.isExistSalesExportFile(companyCd)); //return the export file path if it exists
		return companyDto;
	}
	
	
	
	

	/**
	 * 顧客情報エクスポートファイルの有無
	 * 
	 * @throws IOException
	 */
	public boolean isExistKokyakuExportFile(final Integer companyCd) throws IOException {
		return GrFile.isExistFile(this.getExportFilePath(companyCd));
	}
	
	//check if export file exists for interview sheet 
	public boolean isExistIsaExportFile(final Integer companyCd) throws IOException {
		return GrFile.isExistFile(this.getIsaExportFilePath(companyCd));
	}
	
	//check if export file exists for beauty diagnosis
	public boolean isExistKfbdExportFile(final Integer companyCd) throws IOException {
		return GrFile.isExistFile(this.getKfbdExportFilePath(companyCd));
	}
	
	//check if export file exists for account details sales total
	public boolean isExistSalesExportFile(final Integer companyCd) throws IOException {
		return GrFile.isExistFile(this.getSalesExportFilePath(companyCd));
	}

	/**
	 * 顧客情報エクスポートファイルパスの取得
	 * 
	 * @throws IOException
	 */
	public String getExportFilePath(final Integer companyCd) throws IOException {

		HmProp hmProp = new HmProp();
		String ret = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME
				+ File.separator + companyCd + File.separator + HmConst.KKANRI_FOLDER_NAME + File.separator
				+ HmConst.EXPORT_DATA_FOLDER_NAME + File.separator + HmConst.EXPDATA_CSV_PATH;

		return ret;
	}

	/**
	 * get export csv filepath for Interview Sheet Questionnaire
	 * 
	 * @throws IOException
	 */
	public String getIsaExportFilePath(final Integer companyCd) throws IOException {
		HmProp hmProp = new HmProp();
		String ret = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME
				+ File.separator + companyCd + File.separator + HmConst.INTERVIEW_SHEET_FOLDER_NAME + File.separator
				+ HmConst.EXPORT_DATA_FOLDER_NAME + File.separator + HmConst.EXPDATA_CSV_PATH;
		return ret;
	}

	/**
	 * get export csv filepath for beauty diagnosis
	 * 
	 * @throws IOException
	 */
	public String getKfbdExportFilePath(final Integer companyCd) throws IOException {
		HmProp hmProp = new HmProp();
		String ret = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME
				+ File.separator + companyCd + File.separator + HmConst.BEAUTY_DIAGNOSIS_FOLDER_NAME + File.separator
				+ HmConst.EXPORT_DATA_FOLDER_NAME + File.separator + HmConst.EXPDATA_CSV_PATH;
		return ret;
	}

	/**
	 * get export result txt filepath for Interview Sheet Questionnaire
	 * 
	 * @throws IOException
	 */
	public String getIsaExportResultFilePath(final Integer companyCd) throws IOException {

		HmProp hmProp = new HmProp();
		String ret = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME
				+ File.separator + companyCd + File.separator + HmConst.INTERVIEW_SHEET_FOLDER_NAME + File.separator
				+ HmConst.EXPORT_DATA_FOLDER_NAME + File.separator + HmConst.RESULT_TXT_PATH;

		return ret;
	}

	/**
	 * get export result txt filepath for Beauty Diagnosis
	 * 
	 * @throws IOException
	 */
	public String getKfbdExportResultFilePath(final Integer companyCd) throws IOException {

		HmProp hmProp = new HmProp();
		String ret = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME
				+ File.separator + companyCd + File.separator + HmConst.BEAUTY_DIAGNOSIS_FOLDER_NAME + File.separator
				+ HmConst.EXPORT_DATA_FOLDER_NAME + File.separator + HmConst.RESULT_TXT_PATH;

		return ret;
	}
	
	/**
	 * get export csv filepath for beauty diagnosis
	 * 
	 * @throws IOException
	 */
	public String getSalesExportFilePath(final Integer companyCd) throws IOException {
		HmProp hmProp = new HmProp();
		String ret = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME
				+ File.separator + companyCd + File.separator + HmConst.SALES_FOLDER_NAME + File.separator
				+ HmConst.EXPORT_DATA_FOLDER_NAME + File.separator + HmConst.EXPDATA_CSV_PATH;
		return ret;
	}
	
	/**
	 * get export result txt filepath for Account Details sales report export
	 * @throws IOException
	 */
	public String getSalesExportResultFilePath(final Integer companyCd) throws IOException {

		HmProp hmProp = new HmProp();
		String ret = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME
				+ File.separator + companyCd + File.separator + HmConst.SALES_FOLDER_NAME + File.separator
				+ HmConst.EXPORT_DATA_FOLDER_NAME + File.separator + HmConst.RESULT_TXT_PATH;
		return ret;
	}
	
	
	

	/**
	 * 顧客情報エクスポート処理結果ファイルパスの取得
	 * 
	 * @throws IOException
	 */
	public String getExportResultFilePath(final Integer companyCd) throws IOException {

		HmProp hmProp = new HmProp();
		String ret = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME
				+ File.separator + companyCd + File.separator + HmConst.KKANRI_FOLDER_NAME + File.separator
				+ HmConst.EXPORT_DATA_FOLDER_NAME + File.separator + HmConst.RESULT_TXT_PATH;

		return ret;
	}

	/**
	 * 顧客情報インポートファイルパスの取得
	 * 
	 * @throws IOException
	 */
	public String getImportFilePath(final Integer companyCd) throws IOException {

		CompanyDto companyDto = this.companyDao.selectKokyakuIoData(companyCd);
		if (true == GrStr.isBlank(companyDto.getImportFile())) {
			return null;
		}

		HmProp hmProp = new HmProp();
		String ret = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME
				+ File.separator + companyCd + File.separator + HmConst.KKANRI_FOLDER_NAME + File.separator
				+ HmConst.IMPORT_DATA_FOLDER_NAME + File.separator + companyDto.getImportFile();

		return ret;
	}

	/**
	 * 顧客情報インポート処理結果ファイルパスの取得
	 * 
	 * @throws IOException
	 */
	public String getImportResultFilePath(final Integer companyCd) throws IOException {

		HmProp hmProp = new HmProp();
		String ret = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME
				+ File.separator + companyCd + File.separator + HmConst.KKANRI_FOLDER_NAME + File.separator
				+ HmConst.IMPORT_DATA_FOLDER_NAME + File.separator + HmConst.RESULT_TXT_PATH;

		return ret;
	}

}
