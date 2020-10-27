/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma017;


import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.logic.CompanyLogic;

import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * 顧客データインポートページ
 * @author ootsubo
 *
 */
public class Hmma01764IfPage extends Hmma017Page {
	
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
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * インポートファイル名表示フラグ
	 */
	@PageScope
	public boolean fileNameDspFlg;
	/**
	 * インポート結果表示フラグ
	 */
	@PageScope
	public boolean resultDspFlg;
	/**
	 * インポートステータス
	 */
	@PageScope
	public String importStatus;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01764Logic hmma01764Logic;
	/**
	 * アプリ利用会社共通ロジック
	 */
	public transient CompanyLogic companyLogic;
		
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/


	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize()throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
			
		return null;
	}
	
	
	/**
	 * Ajaxエクスポートパーセント
	 * @return
	 */
	public String ajaxPercent(){
		
		CompanyDto companyDto = 
			this.companyLogic.getCompanyById( this.hansokuUserDto.getCompanyCd() );
		
		String nextPer = companyDto.getInPercent().toString();
		
		return nextPer;
	}
}
			

