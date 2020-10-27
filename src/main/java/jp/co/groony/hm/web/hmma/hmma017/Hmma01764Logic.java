/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 顧客データインポート ロジック
 * 
 * @author ootsubo
 * 
 */
public class Hmma01764Logic extends Hmma017Logic {

/*----------------------------------------------*/
/* メンバ変数 									*/
/*----------------------------------------------*/
	/**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * 顧客データインポート設定
	 */
	public void importKokyaku( final Hmma01764Page page ) throws IOException {
		
		// 会社コード
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		String haUserId = page.getHansokuUserDto().getHaUserId();
		
		// タスクに渡すパラメータ
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add( companyCd.toString() );								// 会社コード
		dtParamList.add( haUserId );											// 販促ユーザID
		dtParamList.add( GrFile.getFileName( page.uploadedFile.getName() ) );	// アップロードファイル名
		dtParamList.add( page.encode );											// エンコード
		dtParamList.add( page.importType );										// インポートタイプ
		dtParamList.add( GrDate.getSysTimestamp().toString() );					// インポート指示日時
		dtParamList.add( getRefData(page));										// 項目の関連付け

		// 顧客データインポートタスクの登録
		this.hmDynamicTaskLogic.registNonDelayDTask(
				"hmma01791", 
				companyCd,
				"顧客インポート", 
				dtParamList, 
				page.getHansokuUserDto().getHaUserId());
		
		// 顧客データインポートステータスの更新(処理待ち)
		this.companyDao.updateImportStatus(
				companyCd, 
				HmConst.IMPORT_STATUS_INPECTED, 
				page.getHansokuUserDto().getHaUserId());
		// 顧客データインポート処理パーセント設定
		this.companyDao.updateImpPercent(
				companyCd, 
				0, 
				page.getHansokuUserDto().getHaUserId(),
				null );
		
		return;
	}
	
	/**
	 * 顧客項目との関連付け文字列を返す
	 * @param colOrderList
	 * @return
	 */
	private String getRefData( final Hmma01764Page page ) {
		
		String buf = "";
		//引数で受け取った配列は画面に表示されている項目に対しての並び順なので
		//これを汎用マスタに登録されている全項目に対する並び順に変える
		int selIdx = 0;
        for(HanyouMastDto hDto : (List<HanyouMastDto>) page.kyaColumnItems){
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
	 * インポートデータテンポラリフォルダにファイルをアップロードする ※バリデーション含む
	 * @throws IOException、SRuntimeException
	 */
	public void uploadKyaImpTmp( final UploadedFile uploadedFile, final Integer companyCd, final String loginUserId )
	throws IOException {
		
		// バリデーション ※エラーであればSRuntimeExceptionを発生させます
		this.validateUploadFile( uploadedFile );
		
		// インポートデータファイルテンポラリフォルダ
		String kyaImpTmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			companyCd + 
			File.separator +
			HmConst.USER_FOLDER_NAME + 
			File.separator +
			loginUserId + 
			File.separator +
			HmConst.IMPORT_DATA_TEMP_FOLDER_NAME;
		GrFile.del( kyaImpTmpDir );
		GrFile.makeDirectory( kyaImpTmpDir );

		// アップロード先パス（書き込み先）
		String wFilePath = kyaImpTmpDir + File.separator + GrFile.getFileName( uploadedFile.getName() );
		// アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);
	}
	
	/**
	 * アップロードファイルのヴァリデーション
	 * @param page
	 * @throws SRuntimeException
	 */
	private void validateUploadFile(final UploadedFile uploadedFile) {
		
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
