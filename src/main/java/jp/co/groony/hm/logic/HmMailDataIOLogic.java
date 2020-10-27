/**
 * 
 */
package jp.co.groony.hm.logic;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MailDataTransitionDao;
import jp.co.groony.hm.dto.MailDataTransitionDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrFile;

/**
 * メールデータインポート・エクスポートに関する共通ロジック
 * @author ootsubo
 *
 */
public class HmMailDataIOLogic {
	
	/**
	 * メールデータ移行管理TBL DAO
	 */
	public MailDataTransitionDao mailDataTransitionDao;
	
	/**
	 * メールデータ移行管理情報取得
	 * @throws IOException 
	 */
	public MailDataTransitionDto selectMailDataTransition( final Integer companyCd ) throws IOException {
		
		MailDataTransitionDto mailDataTransitionDto = 
			this.mailDataTransitionDao.selectById( companyCd );
		
		if( null == mailDataTransitionDto ) {
			mailDataTransitionDto = new MailDataTransitionDto();
		}
		
		// インポート・エクスポート処理結果ファイルの内容を設定
		String impRet = GrFile.readTextFile(this.getImportResultFilePath(companyCd), "UTF-8", true);
		mailDataTransitionDto.setMailImportResult( impRet );
		String expRet = GrFile.readTextFile(this.getExportResultFilePath(companyCd), "UTF-8", true);
		mailDataTransitionDto.setMailExportResult( expRet );
	
		// エクスポートファイル有無の設定
		mailDataTransitionDto.setMailExportExist(this.isExistMailExportFile(companyCd));
		
		return mailDataTransitionDto;
	}
	
	/**
	 * メールデータエクスポートファイルの有無
	 * @throws IOException 
	 */
	public boolean isExistMailExportFile( final Integer companyCd ) throws IOException {
		
		return GrFile.isExistFile( this.getExportFilePath(companyCd) );
		
	}

	/**
	 * メールデータエクスポートファイルパスの取得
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
			HmConst.MAIL_EXPORT_FOLDER_NAME + 
			File.separator +
			HmConst.MAIL_EXPORT_FNAME;

		return ret;
	}
	
	/**
	 * メールデータエクスポート処理結果ファイルパスの取得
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
			HmConst.MAIL_EXPORT_FOLDER_NAME + 
			File.separator +
			HmConst.MAIL_EXPORT_RESULT_FNAME;

		return ret;
	}
	
	/**
	 * メールデータインポートファイルパスの取得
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
			HmConst.MAIL_IMPORT_FOLDER_NAME + 
			File.separator +
			fileName;
		return ret;
	}

	/**
	 * メールデータインポート処理結果ファイルパスの取得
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
			HmConst.MAIL_IMPORT_FOLDER_NAME;
		
		GrFile.makeDirectory( ret );

		return ret + File.separator + HmConst.MAIL_IMPORT_RESULT_FNAME;
	}
}
