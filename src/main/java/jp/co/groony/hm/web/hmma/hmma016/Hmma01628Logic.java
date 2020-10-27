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


/**
 * メールデータエクスポート　ロジック
 * @author ootsubo
 *
 */
public class Hmma01628Logic extends Hmma016Logic {
	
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
	 * メールデータエクスポートタスク機能ID
	 */
	public static final String DTASK_MAIL_EXPORT_FID = "hmma01695";
	
	/**
	 * エクスポート処理
	 * @throws IOException 
	 */
	public void mailExport(final Hmma01628Page page) throws IOException{
		
		// 販促ユーザ情報移行管理TBLの更新
		MailDataTransitionDto mailDataTransitionDto = 
			this.mailDataTransitionDao.selectById( page.getHansokuUserDto().getCompanyCd() );
		if( null == mailDataTransitionDto ) {
			// はじめてのデータ移行処理の場合は登録
			mailDataTransitionDto = new MailDataTransitionDto();
			mailDataTransitionDto.setCompanyCd( page.getHansokuUserDto().getCompanyCd() );
			mailDataTransitionDto.setMailExportStatus( HmConst.MAIL_IMPEXP_STS_INDICATE );	//処理指示
			mailDataTransitionDto.setMailExportDatetime( null );
			mailDataTransitionDto.setMailExportAllcnt( 0 );
			mailDataTransitionDto.setMailExportCnt( 0 );
			mailDataTransitionDto.setMailExportErrcnt( 0 );
			mailDataTransitionDto.setMailExportPercent( 0 );
			mailDataTransitionDto.setRegUser( page.getHansokuUserDto().getHaUserId() );
			mailDataTransitionDto.setRegDate( GrDate.getSysTimestamp() );
			mailDataTransitionDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
			mailDataTransitionDto.setTimestamp( GrDate.getSysTimestamp() );
			this.mailDataTransitionDao.insert( mailDataTransitionDto );
		}else{
			// 更新
			mailDataTransitionDto.setMailExportStatus(HmConst.MAIL_IMPEXP_STS_INDICATE);	//処理指示
//			mailDataTransitionDto.setMailExportDatetime(null);
			mailDataTransitionDto.setMailExportAllcnt(0);
			mailDataTransitionDto.setMailExportCnt(0);
			mailDataTransitionDto.setMailExportErrcnt(0);
			mailDataTransitionDto.setMailExportPercent(0);
			mailDataTransitionDto.setRegUser( mailDataTransitionDto.getRegUser() );
			mailDataTransitionDto.setRegDate( mailDataTransitionDto.getRegDate() );
			mailDataTransitionDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
			mailDataTransitionDto.setTimestamp( mailDataTransitionDto.getTimestamp() );
			this.mailDataTransitionDao.update( mailDataTransitionDto );
		}
		
		// メールデータエクスポートタスク登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add( page.getHansokuUserDto().getCompanyCd().toString() );
		// パラメータ→1文字をフラグに見立てる。
		String param2 = "";
		param2 = page.dateChk == true ? param2 + "1" : param2 + "0";
		param2 = page.fromChk == true ? param2 + "1" : param2 + "0";
		param2 = page.toChk == true ? param2 + "1" : param2 + "0";
		param2 = page.ccChk == true ? param2 + "1" : param2 + "0";
		param2 = page.bccChk == true ? param2 + "1" : param2 + "0";
		param2 = page.subjectChk == true ? param2 + "1" : param2 + "0";
		param2 = page.bodyChk == true ? param2 + "1" : param2 + "0";
		param2 = page.tantouChk == true ? param2 + "1" : param2 + "0";
		param2 = page.commentChk == true ? param2 + "1" : param2 + "0";
		dtParamList.add(param2);
		// パラメータ３：受信・送信
		dtParamList.add( page.expMailFormat );
		// パラメータ４：アプリ番号
		dtParamList.add( page.expMpaNo );
		// パラメータ５：フォルダ番号
		dtParamList.add( page.expMpfNo );
		
		File file = new File( 
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
				File.separator +
				HmConst.COMPANY_FOLDER_NAME + 
				File.separator +
				page.getHansokuUserDto().getCompanyCd() + 
				File.separator +
				HmConst.MAIL_FOLDER_NAME + 
				File.separator +
				HmConst.MAIL_EXPORT_FOLDER_NAME );
		GrFile.makeDirectory( file );

		this.hmDynamicTaskLogic.registNonDelayDTask(
				DTASK_MAIL_EXPORT_FID, 
				page.getHansokuUserDto().getCompanyCd(), 
				null, 
				dtParamList, page.getHansokuUserDto().getHaUserId());
		
		// エクスポート処理結果ファイルの削除
		GrFile.del( this.hmMailDataIOLogic.getExportResultFilePath( page.getHansokuUserDto().getCompanyCd() ) );

	}
	
}
