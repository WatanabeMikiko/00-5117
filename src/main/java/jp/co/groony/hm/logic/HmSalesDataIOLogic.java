/**
 * 
 */
package jp.co.groony.hm.logic;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.SalesDataTransitionDao;
import jp.co.groony.hm.dto.SalesDataTransitionDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrFile;

/**
 * 売上情報インポートに関する共通ロジック
 * 
 *
 */
public class HmSalesDataIOLogic {
	
	/**
	 * 会社TBL DAO
	 */
	public CompanyDao companyDao;
	
	/**
	 * 顧客TBL DAO
	 */
	public KokyakuDao kokyakuDao;
	
	/**
	 * 売上データ移行管理TBL DAO
	 */
	public SalesDataTransitionDao salesDataTransitionDao;	
	
	
	/**
	 * 売上データ移行管理情報取得
	 * @throws IOException 
	 */
	public SalesDataTransitionDto selSalesDataTransition(final Integer companyCd) throws IOException{
		
		SalesDataTransitionDto sdtDto = this.salesDataTransitionDao.selectSalesIoData(companyCd); 
		
		if( null == sdtDto ) {
			sdtDto = new SalesDataTransitionDto();
		}
		
		// インポート・エクスポート処理結果ファイルの内容を設定
		String impRet = GrFile.readTextFile(this.getImportResultFilePath(companyCd), "UTF-8", true);
		sdtDto.setSdtImportResult( impRet );		
		
		return sdtDto;
	}		

	/**
	 * 売上情報インポート処理結果ファイルパスの取得
	 * @throws IOException 
	 */
	public String getImportResultFilePath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			companyCd + 
			File.separator +
			HmConst.SALES_KANRI_FOLDER_NAME + 
			File.separator +
			HmConst.IMPORT_DATA_FOLDER_NAME + 
			File.separator +
			HmConst.RESULT_TXT_PATH;

		return ret;
	}
	
}
