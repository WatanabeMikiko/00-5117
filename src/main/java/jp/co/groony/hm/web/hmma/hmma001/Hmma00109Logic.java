/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HaUserDataTransitionDao;
import jp.co.groony.hm.dto.HaUserDataTransitionDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;





/**
 * ユーザ情報インポート
 * @author ootsubo
 *
 */
public class Hmma00109Logic extends Hmma001Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 販促ユーザデータ移行管理TBL DAO
	 */
	public HaUserDataTransitionDao haUserDataTransitionDao;
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;
	/**
	 * 販促ユーザ情報インポートタスク機能ID
	 */
	public static final String DTASK_HAUSER_IMPORT_FID = "hmma00190";
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * インポート処理
	 * @throws IOException 
	 */
	public void haUserImport( final Hmma00109Page page ) throws IOException {
		
		// バリデーション ※エラーであればSRuntimeExceptionを発生させます
		this.validateUploadFile( page.uploadedFile );
		/*
		// インポートCSVファイルのアップロード
		String wFilePath = 
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			page.getHansokuUserDto().getCompanyCd() + 
			File.separator +
			HmConst.USER_FOLDER_NAME + 
			File.separator +
			HmConst.HAUSER_IMPORT_FOLDER_NAME + 
			File.separator +
			GrFile.getFileName(page.uploadedFile.getName());
		//アップロード
		this.hmCommonLogic.uploadFile( page.uploadedFile, wFilePath );
		*/
		
		// 販促ユーザ情報移行管理TBLの更新
		HaUserDataTransitionDto haUserDataTransitionDto = 
			this.haUserDataTransitionDao.selectById( page.getHansokuUserDto().getCompanyCd() );
		
		if( null == haUserDataTransitionDto ) {
			//はじめてのデータ移行処理の場合は登録
			haUserDataTransitionDto = new HaUserDataTransitionDto();
			haUserDataTransitionDto.setCompanyCd( page.getHansokuUserDto().getCompanyCd() );
			haUserDataTransitionDto.setHaImportStatus( HmConst.HAUSER_IMPEXP_STS_INDICATE );	//処理指示
			haUserDataTransitionDto.setHaImportDatetime( null );
			haUserDataTransitionDto.setHaImportAllcnt( 0 );
			haUserDataTransitionDto.setHaImportCnt( 0 );
			haUserDataTransitionDto.setHaImportErrcnt( 0 );
			haUserDataTransitionDto.setHaImportPercent( 0 );
			haUserDataTransitionDto.setHaImportFile( GrFile.getFileName( page.uploadedFile.getName() ) );
			haUserDataTransitionDto.setRegUser( page.getHansokuUserDto().getHaUserId() );
			haUserDataTransitionDto.setRegDate( GrDate.getSysTimestamp() );
			haUserDataTransitionDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
			haUserDataTransitionDto.setTimestamp( GrDate.getSysTimestamp() );
			this.haUserDataTransitionDao.insert( haUserDataTransitionDto );
		} else {
			//更新
			haUserDataTransitionDto.setHaImportStatus( HmConst.HAUSER_IMPEXP_STS_INDICATE );	//処理指示
//			haUserDataTransitionDto.setHaImportDatetime( null );
			haUserDataTransitionDto.setHaImportAllcnt( 0 );
			haUserDataTransitionDto.setHaImportCnt( 0 );
			haUserDataTransitionDto.setHaImportErrcnt( 0 );
			haUserDataTransitionDto.setHaImportPercent( 0 );
//			haUserDataTransitionDto.setHaImportFile( GrFile.getFileName( page.uploadedFile.getName() ) );
			haUserDataTransitionDto.setRegUser( haUserDataTransitionDto.getRegUser() );
			haUserDataTransitionDto.setRegDate( haUserDataTransitionDto.getRegDate() );
			haUserDataTransitionDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
			haUserDataTransitionDto.setTimestamp( haUserDataTransitionDto.getTimestamp() );
			
			this.haUserDataTransitionDao.update( haUserDataTransitionDto );
		}
		
		// 販促ユーザ情報インポートタスク登録
		List<String> dtParamList = new ArrayList<String>();
		// パラメータ１：会社コード
		dtParamList.add( page.getHansokuUserDto().getCompanyCd().toString() );
		// パラメータ２：文字コード
		dtParamList.add( this.hmCommonLogic.getItemName( HmConst.HCD_HAUSER_IMPORT_CHARSET, page.encode ) );
		// パラメータ３：インポートタイプ
		dtParamList.add( page.importType );
		// パラメータ４：ファイル名
		dtParamList.add( GrFile.getFileName( page.uploadedFile.getName() ) );
		dtParamList.add( getRefData(page));										// 項目の関連付け
		// パラメータ６：店舗グループNO
		dtParamList.add( page.getHansokuUserDto().getTenpoGroupNo().toString() );
		//2010/09/01 ikemoto インポートcsvファイルの格納場所を顧客と合わせるためパラメータにユーザIDを追加
		//（インポート画面で前回のインポート結果を表示するようにしたがcsvアップロード時に前回の結果ファイルが消えたため）
		// パラメータ７：ユーザID
		dtParamList.add( page.getHansokuUserDto().getHaUserId() );
		
		this.hmDynamicTaskLogic.registNonDelayDTask(
				DTASK_HAUSER_IMPORT_FID, 
				page.getHansokuUserDto().getCompanyCd(), 
				null, 
				dtParamList, 
				page.getHansokuUserDto().getHaUserId() );
		
		// インポート処理結果ファイルの削除
		GrFile.del( this.hmHansokuUserLogic.getImportResultFilePath( page.getHansokuUserDto().getCompanyCd() ) );
	}
	
	/**
	 * 顧客項目との関連付け文字列を返す
	 * @param colOrderList
	 * @return
	 */
	private String getRefData( final Hmma00109Page page ) {
		
		String buf = "";
		//引数で受け取った配列は画面に表示されている項目に対しての並び順なので
		//これを汎用マスタに登録されている全項目に対する並び順に変える
		int selIdx = 0;
        for(HanyouMastDto hDto : (List<HanyouMastDto>) page.usrColumnItems){
        	if (hDto.isDelflg()) {
        		if (page.colOrderList[selIdx] != null) {
        			buf += page.colOrderList[selIdx].toString() + ",";
        		} else {
        			buf += ",";
        		}
        		selIdx++; 		
        	} else {
        		buf += ",";
        	}
        }
        
        //後の処理で文字列を,でsplitすると空白のカラムが無視されるので最後に適当な文字を入れる
        buf += "#";
        
		return buf;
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
		}
	}
}
