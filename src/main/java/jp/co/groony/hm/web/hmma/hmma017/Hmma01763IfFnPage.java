/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma017;


import java.sql.Timestamp;

import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.logic.CompanyLogic;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * 顧客データエクスポート処理日付画面
 * @author matuda
 *
 */
public class Hmma01763IfFnPage extends Hmma017Page {
	
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * エクスポート日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp exportDatetime;	
	/*----------------------------------------------*/
	/* ロジック										*/
	/*----------------------------------------------*/
	/**
	 * アプリ利用会社共通ロジック
	 */
	public transient CompanyLogic companyLogic;
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/	
	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/


		/**
		 * @return
		 */
		public Class initialize()throws Exception {
			
			//たまに取れないときがあるのでセッションオブジェクトの再設定
			this.setSessionObjects();
			
			CompanyDto coDto = this.companyLogic.getCompanyById(this.hansokuUserDto.getCompanyCd());
			
			exportDatetime = coDto.getExportDatetime();
			
			return null;
		}

		
		
		/**
		 * @return
		 */
		public Class prerender() {
			
			//たまに取れないときがあるのでセッションオブジェクトの再設定
			this.setSessionObjects();

			//レイアウト情報設定
			this.setInfoForLayout();
			
			return null;
		}



		

}
			

