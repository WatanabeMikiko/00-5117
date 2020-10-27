/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma058;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.RssDispDto;
import jp.co.groony.hm.dto.RssGadgetDispDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * ポータル RSS
 * @author shimajiri
 *
 */
public class Hmma05805Page extends Hmma058Page{

	/*----------------------------------------------*/
	/*-画面メンバ									*/
	/*----------------------------------------------*/
	/**
	 * RSS インデックス
	 */
	public int rssIndex;

	/**
	 * RSS リスト
	 */
	public List<RssGadgetDispDto> rssItems;

	/**
	 * RSS タイトル
	 */
	public String rssTitle;
	/**
	 * RSS タイトル
	 */
	public String rgdName;

	/**
	 * RSS ページ別更新インデックス
	 */
	public int rssMiniIndex;

	/**
	 * RSS ページ別更新リスト
	 */
	public List<RssDispDto> rssMiniItems;

	/**
	 * RSS ページ別更新内容
	 */
	public String rssText;
	/*----------------------------------------------*/
	/* エラー判断用									*/
	/*----------------------------------------------*/
	
	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ロジック										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	@PageScope
	public Hmma05805Logic hmma05805Logic;
	/*----------------------------------------------*/
	/*-メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri
	 * @return
	 */
	public Class initialize(){
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
//		//画面権限のチェック
//		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}
//		// RSS取得
//		try{
			this.rssItems = this.hmma05805Logic.getRssList(this);
//		}catch(){
//			
//		}
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		// レイアウト情報設定
//		this.setInfoForLayout();
		// 不要なメッセージを消去
		this.clearMessages();
		return null;
	}
	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * RSS内容をクリックすると記事サイトにジャンプするダイナミックプロパティ
	 * @author shimajiri
	 * @return
	 */
	public String getrssSyteUrlOnclick(){
		
		return 
		"window.open('" + 
		this.rssItems.get(this.rssIndex )
		.getRssMiniItems().get(this.rssMiniIndex )
		.getRssUrl().toString() + "');";
	}
	/**
	 * RSSタイトルをクリックするとRSSサイトにジャンプするダイナミックプロパティ
	 * @author shimajiri
	 * @return
	 */
	public String getrssUrlOnclick(){
		
		return 
		"window.open('" + 
		this.rssItems.get( 
				this.rssIndex ).getRgdUrl() + "','window"+this.rssIndex+"');";
	}
	/**
	 * RSSサイトの登録がないとき表示しない
	 * @author shimajiri
	 * @return
	 */
	public String getrssTableStyle(){
		// URLがエラーじゃないとき
		return this.rssItems.size() == 0 ? "display:none;" : "display:inline;";
	}
	/**
	 * RSSサイトの登録がないとき表示する
	 * @author shimajiri
	 * @return
	 */
	public String geturlNoneStyle(){
		// URLがエラーじゃないとき
		return this.rssItems.size() != 0 ? "display:none;" : "display:inline;";
	}

	public String getrssMinirowStyleClass(){
		return (this.rssMiniIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD; 
	}
	
	
	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return null;
	}
}
