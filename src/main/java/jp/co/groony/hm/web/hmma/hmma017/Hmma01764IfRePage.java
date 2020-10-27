/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma017;


import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * 顧客データインポート処理結果画面
 * @author ootsubo
 *
 */
public class Hmma01764IfRePage extends Hmma017Page {
	
/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * 顧客データインポート処理状況画面ロジック
	 */
	public transient Hmma01764IfReLogic hmma01764IfReLogic;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 再読込フラグ
	 */
	@PageScope
	public boolean nextFlg;
	/**
	 * インポート結果表示フラグ
	 */
	@PageScope
	public boolean resultDspFlg;
		
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// 会社情報取得
		CompanyDto companyDto = 
			this.hmma01764IfReLogic.getCompany( this.hansokuUserDto.getCompanyCd() );
		
		if( null != companyDto.getInportStatus() 
				&& ( HmConst.IMPORT_STATUS_IN.equals( companyDto.getInportStatus() ) 
						|| HmConst.IMPORT_STATUS_INPECTED.equals(companyDto.getInportStatus() ) ) ){
			// インポート処理中の場合に再読込フラグTRUE
			this.nextFlg = true;
		}else{
			// インポート処理中以外は再読込フラグFALSE
			this.nextFlg = false;
		}
		
		// インポート結果ファイルパス
		String retFilePath = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator + 
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator + 
			this.hansokuUserDto.getCompanyCd() + 
			File.separator + 
			HmConst.KKANRI_FOLDER_NAME + 
			File.separator + 
			HmConst.IMPORT_DATA_FOLDER_NAME + 
			File.separator + 
			HmConst.RESULT_TXT_PATH;
		
		// ファイルが存在する場合trueをセット
		this.resultDspFlg = GrFile.isExistFile(retFilePath);
		
		return null;
	}

	
	/**
	 * インポート結果のダイナミックプロパティ
	 * @return
	 * @throws IOException 
	 */
	public String getResultSrc() throws IOException {
		
		// インポート結果ファイルアドレスセット
		String retFilePath = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			"/" + 
			HmConst.COMPANY_FOLDER_NAME + 
			"/" + 
			this.hansokuUserDto.getCompanyCd() + 
			"/" + 
			HmConst.KKANRI_FOLDER_NAME + 
			"/" + 
			HmConst.IMPORT_DATA_FOLDER_NAME + 
			"/" + 
			HmConst.RESULT_TXT_PATH;
		
		return retFilePath;
	}
	
	
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();
		
		return null;
	}
}
			

