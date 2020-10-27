/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma017;


import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.logic.CompanyLogic;

import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * 顧客データエクスポートページ
 * @author matuda
 *
 */
public class Hmma01763IfPage extends Hmma017Page {
	
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01763If";
	
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/	
		
		
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/	
		/**
		 * 処理状況
		 */
		@PageScope
		public String syori;
		/**
		 * プログレスパーセント
		 */
		@PageScope
		public String percent;
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/	
	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
		/**
		 * エクスポートファイル名表示フラグ
		 */
		@PageScope
		public boolean fileNameDspFlg;
		/**
		 * エクスポート結果表示フラグ
		 */
		@PageScope
		public boolean resultDspFlg;
		/**
		 * エクスポートステータス
		 */
		@PageScope
		public String exportStatus;
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
		/**
		 * 画面ロジック
		 */
		public transient Hmma01763Logic hmma01763Logic;
		/**
		 * アプリ利用会社共通ロジック
		 */
		public transient CompanyLogic companyLogic;
		
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/


		/**
		 * @return
		 */
		public Class initialize()throws Exception {
			
			//たまに取れないときがあるのでセッションオブジェクトの再設定
			this.setSessionObjects();
				
			
			//画面権限のチェック
//			if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
//				throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//			}
			//会社情報取得
			CompanyDto coDto = this.companyLogic.getCompanyById(this.hansokuUserDto.getCompanyCd());
//			//エクスポートステータス取得
//			this.exportStatus = coDto.getExportStatus();
//			
//			if( GrStr.isBlank(this.exportStatus) ){
//				this.syori = "指示無し";
//			}else{
//				this.syori = this.hmCommonLogic.getItemName(HmConst.HCD_KOKYAKU_EXPORT_STATUS, this.exportStatus);
//			}			

//			//エクスポート処理パーセント取得
//			if( null == coDto.getExPercent() ){
//				this.percent = "0%";
//			}else{
//				this.percent = coDto.getExPercent() + "%";
//			}
			
			return null;
		}
		
		
		/**
		 * Ajaxエクスポートパーセント
		 * @return
		 */
		public String ajaxPercent(){
			
			CompanyDto coDto = this.companyLogic.getCompanyById(this.hansokuUserDto.getCompanyCd());
			
			String nextPer = coDto.getExPercent().toString();
			
			return nextPer;
		}
		

		/**
		 * @return
		 */
		public Class prerender() {
			
			//たまに取れないときがあるのでセッションオブジェクトの再設定
			this.setSessionObjects();
			
			// 不要なメッセージを消去
			this.clearMessages();
			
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
			

