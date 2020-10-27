/**
 * 
 */
package jp.co.groony.hm.logic;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MailTemplateDataTransitionDao;
import jp.co.groony.hm.dto.MailTemplateDataTransitionDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrFile;

/**
 * メールテンプレートデータインポート・エクスポートに関する共通ロジック
 * @author ootsubo
 *
 */
public class HmMailTemplateDataIOLogic {
	
	/**
	 * メールテンプレートデータ移行管理TBL DAO
	 */
	public MailTemplateDataTransitionDao mailTemplateDataTransitionDao;
	
	/**
	 * メールテンプレートデータ移行管理情報取得
	 * @throws IOException 
	 */
	public MailTemplateDataTransitionDto selectMailDataTransition( final Integer companyCd ) throws IOException {
		
		MailTemplateDataTransitionDto mailTemplateDataTransitionDto = 
			this.mailTemplateDataTransitionDao.selectById( companyCd );
		
		if( null == mailTemplateDataTransitionDto ) {
			mailTemplateDataTransitionDto = new MailTemplateDataTransitionDto();
		}
		
		// インポート・エクスポート処理結果ファイルの内容を設定
		String impRet = GrFile.readTextFile(this.getImportResultFilePath(companyCd), "UTF-8", true);
		mailTemplateDataTransitionDto.setMailTmpImportResult( impRet );
		String expRet = GrFile.readTextFile(this.getExportResultFilePath(companyCd), "UTF-8", true);
		mailTemplateDataTransitionDto.setMailTmpExportResult( expRet );
	
		// エクスポートファイル有無の設定
		mailTemplateDataTransitionDto.setMailTmpExportExist(this.isExistMailExportFile(companyCd));
		
		return mailTemplateDataTransitionDto;
	}
	
	/**
	 * メールテンプレートデータエクスポートファイルの有無
	 * @throws IOException 
	 */
	public boolean isExistMailExportFile( final Integer companyCd ) throws IOException {
		
		return GrFile.isExistFile( this.getExportFilePath(companyCd) );
		
	}

	/**
	 * メールテンプレートデータエクスポートファイルパスの取得
	 * @throws IOException 
	 */
	public String getExportFilePath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			companyCd + 
			File.separator +
			HmConst.MAIL_FOLDER_NAME + 
			File.separator +
			HmConst.MPT_FOLDER_NAME + 
			File.separator +
			HmConst.MAIL_TEMPLATE_EXPORT_FOLDER_NAME + 
			File.separator +
			HmConst.MAIL_TEMPLATE_EXPORT_FNAME;

		return ret;
	}
	
	/**
	 * メールテンプレートデータエクスポート処理結果ファイルパスの取得
	 * @throws IOException 
	 */
	public String getExportResultFilePath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			companyCd + 
			File.separator +
			HmConst.MAIL_FOLDER_NAME + 
			File.separator +
			HmConst.MPT_FOLDER_NAME + 
			File.separator +
			HmConst.MAIL_TEMPLATE_EXPORT_FOLDER_NAME + 
			File.separator +
			HmConst.MAIL_TEMPLATE_EXPORT_RESULT_FNAME;

		return ret;
	}
	
	/**
	 * メールテンプレートデータインポートファイルパスの取得
	 * @throws IOException 
	 */
	public String getImportFilePath(final Integer companyCd, final String fileName) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			companyCd + 
			File.separator +
			HmConst.MAIL_FOLDER_NAME + 
			File.separator +
			HmConst.MPT_FOLDER_NAME + 
			File.separator +
			HmConst.MAIL_TEMPLATE_IMPORT_FOLDER_NAME + 
			File.separator +
			fileName;
		
		return ret;
	}

	/**
	 * メールテンプレートデータインポート処理結果ファイルパスの取得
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
			HmConst.MAIL_FOLDER_NAME + 
			File.separator +
			HmConst.MPT_FOLDER_NAME + 
			File.separator +
			HmConst.MAIL_TEMPLATE_IMPORT_FOLDER_NAME;

		GrFile.makeDirectory( ret );

		return ret + File.separator + HmConst.MAIL_TEMPLATE_IMPORT_RESULT_FNAME;
	}
}
