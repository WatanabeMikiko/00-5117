/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HaUserDataTransitionDao;
import jp.co.groony.hm.dto.HaUserDataTransitionDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;


/**
 * 販促ユーザ情報エクスポート　ロジック
 * @author ootsubo
 *
 */
public class Hmma00110Logic extends Hmma001Logic {
	
	/**
	 * 販促ユーザデータ移行管理TBL DAO
	 */
	public HaUserDataTransitionDao haUserDataTransitionDao;
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;
	/**
	 * 販促ユーザ情報エクスポートタスク機能ID
	 */
	public static final String DTASK_HAUSER_EXPORT_FID = "hmma00191";
	
	/**
	 * エクスポート処理
	 * @throws IOException 
	 */
	public void haUserExport(final Hmma00110Page page) throws IOException{
		
		// 販促ユーザ情報移行管理TBLの更新
		HaUserDataTransitionDto haUserDataTransitionDto = 
			this.haUserDataTransitionDao.selectById( page.getHansokuUserDto().getCompanyCd() );
		if( null == haUserDataTransitionDto ) {
			// はじめてのデータ移行処理の場合は登録
			haUserDataTransitionDto = new HaUserDataTransitionDto();
			haUserDataTransitionDto.setCompanyCd( page.getHansokuUserDto().getCompanyCd() );
			haUserDataTransitionDto.setHaExportStatus( HmConst.HAUSER_IMPEXP_STS_INDICATE );	//処理指示
			haUserDataTransitionDto.setHaExportDatetime( null );
			haUserDataTransitionDto.setHaExportAllcnt( 0 );
			haUserDataTransitionDto.setHaExportCnt( 0 );
			haUserDataTransitionDto.setHaExportErrcnt( 0 );
			haUserDataTransitionDto.setHaExportPercent( 0 );
			haUserDataTransitionDto.setRegUser( page.getHansokuUserDto().getHaUserId() );
			haUserDataTransitionDto.setRegDate( GrDate.getSysTimestamp() );
			haUserDataTransitionDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
			haUserDataTransitionDto.setTimestamp( GrDate.getSysTimestamp() );
			this.haUserDataTransitionDao.insert( haUserDataTransitionDto );
		}else{
			// 更新
			haUserDataTransitionDto.setHaExportStatus(HmConst.HAUSER_IMPEXP_STS_INDICATE);	//処理指示
//			haUserDataTransitionDto.setHaExportDatetime(null);
			haUserDataTransitionDto.setHaExportAllcnt(0);
			haUserDataTransitionDto.setHaExportCnt(0);
			haUserDataTransitionDto.setHaExportErrcnt(0);
			haUserDataTransitionDto.setHaExportPercent(0);
			haUserDataTransitionDto.setRegUser( haUserDataTransitionDto.getRegUser() );
			haUserDataTransitionDto.setRegDate( haUserDataTransitionDto.getRegDate() );
			haUserDataTransitionDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
			haUserDataTransitionDto.setTimestamp( haUserDataTransitionDto.getTimestamp() );
			this.haUserDataTransitionDao.update( haUserDataTransitionDto );
		}
		
		// 販促ユーザ情報エクスポートタスク登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add( page.getHansokuUserDto().getCompanyCd().toString() );
		// パラメータ→1文字をフラグに見立てる。
		String param2 = "";
		param2 = page.haUserNameChk == true ? param2 + "1" : param2 + "0";
		param2 = page.haUserIdChk == true ? param2 + "1" : param2 + "0";
		param2 = page.haPassChk == true ? param2 + "1" : param2 + "0";
		param2 = page.haUserMailChk == true ? param2 + "1" : param2 + "0";
		param2 = page.haUserBikouChk == true ? param2 + "1" : param2 + "0";
		dtParamList.add(param2);
		
		File file = new File( 
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
				File.separator +
				HmConst.COMPANY_FOLDER_NAME + 
				File.separator +
				page.getHansokuUserDto().getCompanyCd() + 
				File.separator +
				HmConst.USER_FOLDER_NAME + 
				File.separator +
				HmConst.HAUSER_EXPORT_FOLDER_NAME );
		GrFile.makeDirectory( file );

		this.hmDynamicTaskLogic.registNonDelayDTask(
				DTASK_HAUSER_EXPORT_FID, 
				page.getHansokuUserDto().getCompanyCd(), 
				null, 
				dtParamList, page.getHansokuUserDto().getHaUserId());
		
		// エクスポート処理結果ファイルの削除
		GrFile.del( this.hmHansokuUserLogic.getExportResultFilePath( page.getHansokuUserDto().getCompanyCd() ) );

	}
	
}
