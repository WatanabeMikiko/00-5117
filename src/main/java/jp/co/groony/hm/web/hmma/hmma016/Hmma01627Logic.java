/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MailDataTransitionDao;
import jp.co.groony.hm.dto.MailDataTransitionDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.hm.logic.HmMailDataIOLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;





/**
 * メールデータインポート
 * @author ootsubo
 *
 */
public class Hmma01627Logic extends Hmma016Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * メールデータ移行管理TBL DAO
	 */
	public MailDataTransitionDao mailDataTransitionDao;
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;
	/**
	 * メールデータインポート・エクスポートに関する共通ロジック
	 */
	public transient HmMailDataIOLogic hmMailDataIOLogic;
	/**
	 * メールデータインポートタスク機能ID(CSV)
	 */
	public static final String DTASK_MAIL_IMPORT_FID_CSV = "hmma01694";
	/**
	 * メールデータインポートタスク機能ID(EML)
	 */
	public static final String DTASK_MAIL_IMPORT_FID_EML = "hmma01698";
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * インポート処理
	 * @throws IOException 
	 */
	public void mailImport( final Hmma01627Page page ) throws IOException {
		
		// バリデーション ※エラーであればSRuntimeExceptionを発生させます
		this.validateUploadFile( page );
		
		// インポートファイルのアップロード
		String wFilePath = 
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			page.getHansokuUserDto().getCompanyCd() + 
			File.separator +
			HmConst.MAIL_FOLDER_NAME + 
			File.separator +
			HmConst.MAIL_IMPORT_FOLDER_NAME + 
			File.separator +
			GrFile.getFileName(page.uploadedFile.getName());
		//アップロード
		this.hmCommonLogic.uploadFile( page.uploadedFile, wFilePath );
		
		// メールデータ移行管理TBLの更新
		MailDataTransitionDto mailDataTransitionDto = 
			this.mailDataTransitionDao.selectById( page.getHansokuUserDto().getCompanyCd() );
		
		if( null == mailDataTransitionDto ) {
			//はじめてのデータ移行処理の場合は登録
			mailDataTransitionDto = new MailDataTransitionDto();
			mailDataTransitionDto.setCompanyCd( page.getHansokuUserDto().getCompanyCd() );
			mailDataTransitionDto.setMailImportStatus( HmConst.MAIL_IMPEXP_STS_INDICATE );	//処理指示
			mailDataTransitionDto.setMailImportDatetime( null );
			mailDataTransitionDto.setMailImportAllcnt( 0 );
			mailDataTransitionDto.setMailImportCnt( 0 );
			mailDataTransitionDto.setMailImportErrcnt( 0 );
			mailDataTransitionDto.setMailImportPercent( 0 );
			mailDataTransitionDto.setMailImportFile( GrFile.getFileName( page.uploadedFile.getName() ) );
			mailDataTransitionDto.setRegUser( page.getHansokuUserDto().getHaUserId() );
			mailDataTransitionDto.setRegDate( GrDate.getSysTimestamp() );
			mailDataTransitionDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
			mailDataTransitionDto.setTimestamp( GrDate.getSysTimestamp() );
			this.mailDataTransitionDao.insert( mailDataTransitionDto );
		} else {
			//更新
			mailDataTransitionDto.setMailImportStatus( HmConst.MAIL_IMPEXP_STS_INDICATE );	//処理指示
//			mailDataTransitionDto.setMailImportDatetime( null );
			mailDataTransitionDto.setMailImportAllcnt( 0 );
			mailDataTransitionDto.setMailImportCnt( 0 );
			mailDataTransitionDto.setMailImportErrcnt( 0 );
			mailDataTransitionDto.setMailImportPercent( 0 );
//			mailDataTransitionDto.setMailImportFile( GrFile.getFileName( page.uploadedFile.getName() ) );
			mailDataTransitionDto.setRegUser( mailDataTransitionDto.getRegUser() );
			mailDataTransitionDto.setRegDate( mailDataTransitionDto.getRegDate() );
			mailDataTransitionDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
			mailDataTransitionDto.setTimestamp( mailDataTransitionDto.getTimestamp() );
			
			this.mailDataTransitionDao.update( mailDataTransitionDto );
		}
		
		// 販促ユーザ情報インポートタスク登録
		List<String> dtParamList = new ArrayList<String>();
		// パラメータ１：会社コード
		dtParamList.add( page.getHansokuUserDto().getCompanyCd().toString() );
		// パラメータ２：文字コード
		dtParamList.add( this.hmCommonLogic.getItemName( HmConst.HCD_MAIL_IMPORT_CHARSET, page.impCharset ) );
		// パラメータ３：受信・送信
		dtParamList.add( page.impMailFormat );
		// パラメータ４：アプリ番号
		dtParamList.add( page.impMpaNo );
		// パラメータ５：フォルダ番号
		dtParamList.add( page.impMpfNo );
		// パラメータ６：ファイル名
		dtParamList.add( GrFile.getFileName( page.uploadedFile.getName() ) );
		// パラメータ７：インポートデータファイル形式
		dtParamList.add( page.importDataFormat );
		// パラメータ８：状態番号
		dtParamList.add( page.impMpsNo == "NOT_SET" ? null : page.impMpsNo );
		
		String taskId = 
			true == HmConst.IMPORT_DATA_OUT_FORMAT_EML.equals( page.importDataFormat ) ? DTASK_MAIL_IMPORT_FID_EML : DTASK_MAIL_IMPORT_FID_CSV;
		
		this.hmDynamicTaskLogic.registNonDelayDTask(
				taskId, 
				page.getHansokuUserDto().getCompanyCd(), 
				null, 
				dtParamList, 
				page.getHansokuUserDto().getHaUserId() );
		
		// インポート処理結果ファイルの削除
		GrFile.del( this.hmMailDataIOLogic.getImportResultFilePath( page.getHansokuUserDto().getCompanyCd() ) );
	}
	
	/**
	 * アップロードファイルのヴァリデーション
	 * @param page
	 * @throws SRuntimeException
	 */
	private void validateUploadFile( final Hmma01627Page page ) {
		
		if( null != page.uploadedFile ) {
			String upfileName = GrFile.getFileName( page.uploadedFile.getName() );
			// アップロードファイル名チェック
			if( true == GrFile.invalidName( upfileName ) ) {
	    		Object[] args = { upfileName };
	    		throw new SRuntimeException( "Wapp0003", args );
			}
			
			// アップロードファイル種別チェック
			if( true == HmConst.IMPORT_DATA_OUT_FORMAT_EML.equals( page.importDataFormat ) ) {
				// emlの場合
				if( false == GrFile.isParamExtensionFile( upfileName, "[zZ][iI][pP]" ) ) {
		    		throw new SRuntimeException( "Wapp1177" );
				}
			} else if( true == HmConst.IMPORT_DATA_OUT_FORMAT_CSV.equals( page.importDataFormat ) ) {
				// csvの場合
				if( false == GrFile.isCSVFile( upfileName ) ) {
		    		throw new SRuntimeException( "Wapp1173" );
				}
			}

		} else {
    		throw new SRuntimeException( "Eapp1162" );
		}
	}
}
