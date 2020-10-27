/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MailTemplateDataTransitionDao;
import jp.co.groony.hm.dto.MailTemplateDataTransitionDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.hm.logic.HmMailTemplateDataIOLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;





/**
 * メールテンプレートデータインポート
 * @author ootsubo
 *
 */
public class Hmma01634Logic extends Hmma016Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * メールテンプレートデータ移行管理TBL DAO
	 */
	public MailTemplateDataTransitionDao mailTemplateDataTransitionDao;
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;
	/**
	 * メールテンプレートデータインポート・エクスポートに関する共通ロジック
	 */
	public transient HmMailTemplateDataIOLogic hmMailTemplateDataIOLogic;
	/**
	 * メールテンプレートデータインポートタスク機能ID
	 */
	public static final String DTASK_MAIL_IMPORT_FID = "hmma01696";
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * インポート処理
	 * @throws IOException 
	 */
	public void mailTemplateImport( final Hmma01634Page page ) throws IOException {
		
		// バリデーション ※エラーであればSRuntimeExceptionを発生させます
		this.validateUploadFile( page.uploadedFile );
		
		// インポートCSVファイルのアップロード
		String wFilePath = 
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			page.getHansokuUserDto().getCompanyCd() + 
			File.separator +
			HmConst.MAIL_FOLDER_NAME + 
			File.separator +
			HmConst.MPT_FOLDER_NAME + 
			File.separator +
			HmConst.MAIL_TEMPLATE_IMPORT_FOLDER_NAME + 
			File.separator +
			GrFile.getFileName(page.uploadedFile.getName());
		//アップロード
		this.hmCommonLogic.uploadFile( page.uploadedFile, wFilePath );
		
		// メールテンプレートデータ移行管理TBLの更新
		MailTemplateDataTransitionDto mailTemplateDataTransitionDto = 
			this.mailTemplateDataTransitionDao.selectById( page.getHansokuUserDto().getCompanyCd() );
		
		if( null == mailTemplateDataTransitionDto ) {
			//はじめてのデータ移行処理の場合は登録
			mailTemplateDataTransitionDto = new MailTemplateDataTransitionDto();
			mailTemplateDataTransitionDto.setCompanyCd( page.getHansokuUserDto().getCompanyCd() );
			mailTemplateDataTransitionDto.setMailTmpImportStatus( HmConst.MAIL_TEMPLATE_IMPEXP_STS_INDICATE );	//処理指示
			mailTemplateDataTransitionDto.setMailTmpImportDatetime( null );
			mailTemplateDataTransitionDto.setMailTmpImportAllcnt( 0 );
			mailTemplateDataTransitionDto.setMailTmpImportCnt( 0 );
			mailTemplateDataTransitionDto.setMailTmpImportErrcnt( 0 );
			mailTemplateDataTransitionDto.setMailTmpImportPercent( 0 );
			mailTemplateDataTransitionDto.setMailTmpImportFile( GrFile.getFileName( page.uploadedFile.getName() ) );
			mailTemplateDataTransitionDto.setRegUser( page.getHansokuUserDto().getHaUserId() );
			mailTemplateDataTransitionDto.setRegDate( GrDate.getSysTimestamp() );
			mailTemplateDataTransitionDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
			mailTemplateDataTransitionDto.setTimestamp( GrDate.getSysTimestamp() );
			this.mailTemplateDataTransitionDao.insert( mailTemplateDataTransitionDto );
		} else {
			//更新
			mailTemplateDataTransitionDto.setMailTmpImportStatus( HmConst.MAIL_TEMPLATE_IMPEXP_STS_INDICATE );	//処理指示
//			mailDataTransitionDto.setMailImportDatetime( null );
			mailTemplateDataTransitionDto.setMailTmpImportAllcnt( 0 );
			mailTemplateDataTransitionDto.setMailTmpImportCnt( 0 );
			mailTemplateDataTransitionDto.setMailTmpImportErrcnt( 0 );
			mailTemplateDataTransitionDto.setMailTmpImportPercent( 0 );
//			mailDataTransitionDto.setMailImportFile( GrFile.getFileName( page.uploadedFile.getName() ) );
			mailTemplateDataTransitionDto.setRegUser( mailTemplateDataTransitionDto.getRegUser() );
			mailTemplateDataTransitionDto.setRegDate( mailTemplateDataTransitionDto.getRegDate() );
			mailTemplateDataTransitionDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
			mailTemplateDataTransitionDto.setTimestamp( mailTemplateDataTransitionDto.getTimestamp() );
			
			this.mailTemplateDataTransitionDao.update( mailTemplateDataTransitionDto );
		}
		
		// 販促ユーザ情報インポートタスク登録
		List<String> dtParamList = new ArrayList<String>();
		// パラメータ１：会社コード
		dtParamList.add( page.getHansokuUserDto().getCompanyCd().toString() );
		// パラメータ２：文字コード
		dtParamList.add( this.hmCommonLogic.getItemName( HmConst.HCD_MAIL_TEMPLATE_IMPORT_CHARSET, page.impCharset ) );
		// パラメータ３：ファイル名
		dtParamList.add( GrFile.getFileName( page.uploadedFile.getName() ) );
		
		this.hmDynamicTaskLogic.registNonDelayDTask(
				DTASK_MAIL_IMPORT_FID, 
				page.getHansokuUserDto().getCompanyCd(), 
				null, 
				dtParamList, 
				page.getHansokuUserDto().getHaUserId() );
		
		// インポート処理結果ファイルの削除
		GrFile.del( this.hmMailTemplateDataIOLogic.getImportResultFilePath( page.getHansokuUserDto().getCompanyCd() ) );
	}
	
	/**
	 * アップロードファイルのヴァリデーション
	 * @param page
	 * @throws SRuntimeException
	 */
	private void validateUploadFile( final UploadedFile uploadedFile ) {
		
		if( null != uploadedFile ) {
			String upfileName = GrFile.getFileName( uploadedFile.getName() );
			// アップロードファイル名チェック
			if( true == GrFile.invalidName( upfileName ) ) {
	    		Object[] args = { upfileName };
	    		throw new SRuntimeException( "Wapp0003", args );
			}
			// アップロードファイル種別チェック
			if( false == GrFile.isCSVFile( upfileName ) ) {
	    		Object[] args = { upfileName };
	    		throw new SRuntimeException( "Wapp1173", args );
			}
		} else {
    		throw new SRuntimeException( "Eapp1162" );
		}
	}
}
