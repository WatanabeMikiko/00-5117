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


/**
 * メールテンプレートデータエクスポート　ロジック
 * @author ootsubo
 *
 */
public class Hmma01635Logic extends Hmma016Logic {
	
	/**
	 * メールデータ移行管理TBL DAO
	 */
	public MailTemplateDataTransitionDao mailTemplateDataTransitionDao;
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;
	/**
	 * メールデータインポート・エクスポートに関する共通ロジック
	 */
	public transient HmMailTemplateDataIOLogic hmMailTemplateDataIOLogic;
	/**
	 * メールデータエクスポートタスク機能ID
	 */
	public static final String DTASK_MAIL_EXPORT_FID = "hmma01697";
	
	/**
	 * エクスポート処理
	 * @throws IOException 
	 */
	public void mailExport(final Hmma01635Page page) throws IOException{
		
		// 販促ユーザ情報移行管理TBLの更新
		MailTemplateDataTransitionDto mailTemplateDataTransitionDto = 
			this.mailTemplateDataTransitionDao.selectById( page.getHansokuUserDto().getCompanyCd() );
		if( null == mailTemplateDataTransitionDto ) {
			// はじめてのデータ移行処理の場合は登録
			mailTemplateDataTransitionDto = new MailTemplateDataTransitionDto();
			mailTemplateDataTransitionDto.setCompanyCd( page.getHansokuUserDto().getCompanyCd() );
			mailTemplateDataTransitionDto.setMailTmpExportStatus( HmConst.MAIL_TEMPLATE_IMPEXP_STS_INDICATE );	//処理指示
			mailTemplateDataTransitionDto.setMailTmpExportDatetime( null );
			mailTemplateDataTransitionDto.setMailTmpExportAllcnt( 0 );
			mailTemplateDataTransitionDto.setMailTmpExportCnt( 0 );
			mailTemplateDataTransitionDto.setMailTmpExportErrcnt( 0 );
			mailTemplateDataTransitionDto.setMailTmpExportPercent( 0 );
			mailTemplateDataTransitionDto.setRegUser( page.getHansokuUserDto().getHaUserId() );
			mailTemplateDataTransitionDto.setRegDate( GrDate.getSysTimestamp() );
			mailTemplateDataTransitionDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
			mailTemplateDataTransitionDto.setTimestamp( GrDate.getSysTimestamp() );
			this.mailTemplateDataTransitionDao.insert( mailTemplateDataTransitionDto );
		}else{
			// 更新
			mailTemplateDataTransitionDto.setMailTmpExportStatus(HmConst.MAIL_TEMPLATE_IMPEXP_STS_INDICATE);	//処理指示
//			mailDataTransitionDto.setMailExportDatetime(null);
			mailTemplateDataTransitionDto.setMailTmpExportAllcnt(0);
			mailTemplateDataTransitionDto.setMailTmpExportCnt(0);
			mailTemplateDataTransitionDto.setMailTmpExportErrcnt(0);
			mailTemplateDataTransitionDto.setMailTmpExportPercent(0);
			mailTemplateDataTransitionDto.setRegUser( mailTemplateDataTransitionDto.getRegUser() );
			mailTemplateDataTransitionDto.setRegDate( mailTemplateDataTransitionDto.getRegDate() );
			mailTemplateDataTransitionDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
			mailTemplateDataTransitionDto.setTimestamp( mailTemplateDataTransitionDto.getTimestamp() );
			this.mailTemplateDataTransitionDao.update( mailTemplateDataTransitionDto );
		}
		
		// メールテンプレートデータエクスポートタスク登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add( page.getHansokuUserDto().getCompanyCd().toString() );
		// パラメータ→1文字をフラグに見立てる。
		String param2 = "";
		param2 = page.mptNameChk == true ? param2 + "1" : param2 + "0";
		param2 = page.mptTitleChk == true ? param2 + "1" : param2 + "0";
		param2 = page.mptTextChk == true ? param2 + "1" : param2 + "0";
		dtParamList.add(param2);
		
		File file = new File( 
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
				HmConst.MAIL_TEMPLATE_EXPORT_FOLDER_NAME );
		GrFile.makeDirectory( file );

		this.hmDynamicTaskLogic.registNonDelayDTask(
				DTASK_MAIL_EXPORT_FID, 
				page.getHansokuUserDto().getCompanyCd(), 
				null, 
				dtParamList, page.getHansokuUserDto().getHaUserId());
		
		// エクスポート処理結果ファイルの削除
		GrFile.del( this.hmMailTemplateDataIOLogic.getExportResultFilePath( page.getHansokuUserDto().getCompanyCd() ) );

	}
	
}
