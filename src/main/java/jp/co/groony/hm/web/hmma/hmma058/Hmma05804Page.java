/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma058;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.dto.BbsFavoriteThreadDto;
import jp.co.groony.hm.dto.BbsThreadDto;


/**
 * 掲示板ガジェット
 * @author hamada
 *
 */
public class Hmma05804Page extends Hmma058Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05804Logic hmma05804Logic;
	

/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/
	
	/**
	 * お気に入り一覧
	 */
	public List<BbsFavoriteThreadDto> favoriteItems;
	
	/**
	 * 新着順一覧
	 */
	public List<BbsThreadDto> newPostThreadItems;
	
	/**
	 *  選択されたカテゴリCd
	 */
	public Long selectedCategoryCd;
				 
	/**
	 *  選択されたスレッドCd
	 */
	public Long selectedThreadCd;
	
	
	/**
	 * お気に入りスレッド名（表示用）
	 */
	public String favoriteNameDisplay;
	
	/**
	 * 新着順スレッド名（表示用）
	 */
	public String lastedBbsThreadNameDisplay;
/*----------------------------------------------*/
/* 作業タスク一覧表示項目 						*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 検索項目 									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 入力項目		 								*/
/*----------------------------------------------*/
		
/*----------------------------------------------*/
/* 制御項目 									*/
/*----------------------------------------------*/

	/**
	 * 　お気に入り一覧Index
	 */				
	public Integer favoriteIndex;
					
					
	/**
	 * 新着順一覧Index
	 */
	public Integer newPostThreadIndex;
	
	
	/**
	 * ログインユーザーID
	 */
	public String loginUserId;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 保持項目										*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* リダイレクトスコープ							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
    
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception, IOException  {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// 各初期値等設定
		this.settingInitData();

		
		return null;
	}
	
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// 不要なメッセージを消去
		this.clearMessages();
		
		// 画面に表示する情報を取得
		this.settingDispData();

		return null;
	}		
	
	/**
	 * 各初期値等設定
	 *
	 */
	private void settingInitData() {
		
		// ログインユーザID
		this.loginUserId =
			this.getHansokuUserDto().getHaUserId();
		
	}
	
	/**
	 * 画面に表示する情報を取得
	 *
	 */
	private void settingDispData() {
		
		//お気に入りグループリストを取得
		this.favoriteItems =
			this.hmma05804Logic.getFavoriteThread(this.hansokuUserDto.getCompanyCd(), this.loginUserId);
		
		//新着順グループリストを取得
		this.newPostThreadItems =
			this.hmma05804Logic.getThreadLastedResOrder(this.hansokuUserDto.getCompanyCd());

	}	
	
	
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * お気に入りスレッド名Href設定
	 * @return
	 */
	public String	getdofavoriteNameLinkHref() {
		return 	"../hmma056/hmma05601.html" +
		"?gadgetCategoryCd=" + this.favoriteItems.get(this.favoriteIndex).getBbsCategoryCd()  +
		"&gadgetthreadCd=" + this.favoriteItems.get(this.favoriteIndex).getBbsThreadCd();
	}		

	/**
	 * 新着順スレッド名Href設定
	 * @return
	 */
	public String	getdoLastedThreadLinkHref() {
		return 	"../hmma056/hmma05601.html" +
		"?gadgetCategoryCd=" + this.newPostThreadItems.get(this.newPostThreadIndex).getBbsCategoryCd()  +
		"&gadgetthreadCd=" + this.newPostThreadItems.get(this.newPostThreadIndex).getBbsThreadCd();
	}
	
	/**
	 * お気に入り一覧表示用
	 * @return
	 */
	public String getfavoriteNameDisplay() {
		String strVar = "";
		Long lngVar = 0l;
		if (this.favoriteItems.get(this.favoriteIndex).getFavoriteName() != null) {
			lngVar = this.hmma05804Logic.getResMaxCode(this.hansokuUserDto.getCompanyCd()
					, this.favoriteItems.get(this.favoriteIndex).getBbsCategoryCd()
					, this.favoriteItems.get(this.favoriteIndex).getBbsThreadCd());	
			strVar = this.favoriteItems.get(this.favoriteIndex).getBbsCategoryName() + "：";
			strVar = strVar + this.favoriteItems.get(this.favoriteIndex).getFavoriteName() + "(" + lngVar + ")";
		}
		return strVar;
	}
	
	
	/**
	 * 新着一覧表示用
	 * @return
	 */
	public String getlastedBbsThreadNameDisplay() {
		String strVar = "";
		Long lngVar = 0l;
		if (this.newPostThreadItems.get(this.newPostThreadIndex).getLastedBbsThreadName() != null) {
			lngVar = this.hmma05804Logic.getResMaxCode(this.hansokuUserDto.getCompanyCd()
					, this.newPostThreadItems.get(this.newPostThreadIndex).getBbsCategoryCd()
					, this.newPostThreadItems.get(this.newPostThreadIndex).getBbsThreadCd());	
			strVar = this.newPostThreadItems.get(this.newPostThreadIndex).getBbsCategoryName() + "：";
			strVar = strVar + this.newPostThreadItems.get(this.newPostThreadIndex).getLastedBbsThreadName() + "(" + lngVar + ")";
		}
		return strVar;
	}	
	
}
