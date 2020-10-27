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
 * 顧客データエクスポート処理状況画面
 * @author matuda
 *
 */
public class Hmma01763IfRePage extends Hmma017Page {
	
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/	
	/*----------------------------------------------*/
	/* ロジック										*/
	/*----------------------------------------------*/
	/**
	 * 顧客データエクスポート処理状況画面ロジック
	 */
	public transient Hmma01763IfReLogic hmma01763IfReLogic;
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/	
	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * 再読込フラグ
	 */
	@PageScope
	public boolean nextFlg;
	/**
	 * エクスポート結果表示フラグ
	 */
	@PageScope
	public boolean resultDspFlg;
		
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/


		/**
		 * @return
		 */
		public Class initialize()throws Exception {
			
			//たまに取れないときがあるのでセッションオブジェクトの再設定
			this.setSessionObjects();
			
			//会社情報取得
			CompanyDto coDto = hmma01763IfReLogic.getCompany(this.hansokuUserDto.getCompanyCd());
			
			if( null != coDto.getExportStatus() 
					&& ( HmConst.EXPORT_STATUS_IN.equals(coDto.getExportStatus()) || HmConst.EXPORT_STATUS_EXPECTED.equals(coDto.getExportStatus()) )){
				//エクスポート処理中の場合に再読込フラグTRUE
				this.nextFlg = true;
			}else{
				//エクスポート処理中以外は再読込フラグFALSE
				this.nextFlg = false;
			}
			
			//エクスポート結果ファイルアドレスセット
			String ret = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)
							+ File.separator + HmConst.COMPANY_FOLDER_NAME
							+ File.separator + this.hansokuUserDto.getCompanyCd() + File.separator
							+ HmConst.KKANRI_FOLDER_NAME + File.separator	
							+ HmConst.EXPORT_DATA_FOLDER_NAME + File.separator
							+ HmConst.RESULT_TXT_PATH;
			
			//ファイルが存在数場合trueをセット
			this.resultDspFlg = GrFile.isExistFile(ret);
			
			return null;
		}

		
		/**
		 * エクスポート結果のダイナミックプロパティ
		 * @return
		 * @throws IOException 
		 */
		public String getResultSrc() throws IOException {
			
			//エクスポート結果ファイルアドレスセット
			String ret = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
						HmConst.COMPANY_FOLDER_NAME + "/" +
						this.hansokuUserDto.getCompanyCd() + "/" +
						HmConst.KKANRI_FOLDER_NAME + "/" +
						HmConst.EXPORT_DATA_FOLDER_NAME + "/" +
						HmConst.RESULT_TXT_PATH;
			
			return ret;
		}
		
		
		/**
		 * @return
		 */
		public Class prerender() {
			
			//たまに取れないときがあるのでセッションオブジェクトの再設定
			this.setSessionObjects();

			// 不要なメッセージを消去
			this.clearMessages();
			//レイアウト情報設定
			this.setInfoForLayout();
			
			return null;
		}


		
//		/**
//		 * HMMA用のレイアウトHTML指定
//		 * @return
//		 */
//		public String getLayout(){
//			
//			return HmConst.HMMA_LAYOUT_HTML;
//		}
		

}
			

