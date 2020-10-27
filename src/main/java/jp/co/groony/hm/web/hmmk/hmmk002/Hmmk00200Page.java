/**
 * 
 */
package jp.co.groony.hm.web.hmmk.hmmk002;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * モバイル－ポイント確認　ページ
 * 
 * 
 * @author fukuie
 *
 */
public class Hmmk00200Page extends HmmkPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	
	
/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/	
    
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	
	/**
	 * ポイント格納用
	 */
	@PageScope
	public SalesDto pointGetItems;
	
	/**
	 * 利用ポイント
	 */
	@PageScope
	public Integer salUsePoint;
	
	/**
	 * 今回発生ポイント
	 */
	@PageScope
	public Integer salAccrualPoint;
	
	/**
	 * 売上時累計ポイント
	 */
	@PageScope
	public Integer salTotalPoint;
	
	/**
	 * セッションID
	 */
	@PageScope
	public String sessionid;

	
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmmk00200Logic hmmk00200Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {
		
		
		this.pointGetItems = this.hmmk00200Logic.getPointValue(this.kokyakuLoginDto.getCompanyCd(),this.kokyakuLoginDto.getKokyakuCd());
		
		if(pointGetItems != null){
			this.salUsePoint = this.pointGetItems.getSalUsePoint();
			this.salAccrualPoint = this.pointGetItems.getSalAccrualPoint();
			this.salTotalPoint = this.pointGetItems.getSalTotalPoint();
		}else{
			this.salUsePoint = 0;
			this.salAccrualPoint = 0;
			this.salTotalPoint = 0;
		}
	
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		this.addUrlParam();
		
		return null;
	}
	
//	/**
//	 * 会員メニュー画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="companyCd,kokyakuCd")
//	public Class doHmmk00101() {
//
//		return Hmmk00101Page.class;
//		
//	}
	
	/**
	 * 会員メニュー画面遷移
	 * @return
	 */
	public String getdoHmmk00101Href()throws IOException {

		// リンク先ページID

		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk001/hmmk00101.html" + this.getUrlParam();
		
	}
	
	

	/**
	 * HMMB用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMK_LAYOUT_HTML;
	}
    
}
