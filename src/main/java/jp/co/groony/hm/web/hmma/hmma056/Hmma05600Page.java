/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma056;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.BbsCategoryDto;
import jp.co.groony.hm.dto.BbsFavoriteThreadDto;
import jp.co.groony.hm.dto.BbsThreadDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 掲示板TOP
 * @author hamada
 *
 */
public class Hmma05600Page extends Hmma056Page {

	/*----------------------------------------------*/
	/* 定数		    								*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma056_hmma05600";
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05600Logic hmma05600Logic;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit05600Index;
	/*----------------------------------------------*/
	/* 表示項目 									*/
	/*----------------------------------------------*/

	/**
	 * カテゴリリスト
	 */
	@PageScope
	public List<BbsCategoryDto> categoryItems;

	/**
	 * お気に入りリスト
	 */
	@PageScope
	public List<BbsFavoriteThreadDto> favoriteItems;

	/**
	 * 新着順スレッドリスト
	 */
	@PageScope
	public List<BbsThreadDto> newPostThreadItems;

	/**
	 * 選択カテゴリーのスレッドリスト
	 * @author shimajiri;2010/08/21
	 */
	public List<BbsThreadDto> selectPostThreadItems;

	/**
	 * ログインユーザー名（表示用）
	 */
	@PageScope
	public String userName;

	/**
	 * カテゴリ名リンク
	 */
	@PageScope
	public String bbsCategoryNameLink;

	/**
	 * カテゴリ名
	 */
	@PageScope
	public String bbsCategoryName;

	/**
	 * 選択されたカテゴリコード
	 */
	@SubapplicationScope
	public Long selectedCateogryCd;

	/**
	 * 選択されたスレッドコード
	 */
	@SubapplicationScope
	public Long selectedThreadCd;

	/**
	 * スレッド名（書き込み順）
	 */
	@PageScope
	public String lastedBbsThreadName;

	/**
	 * お気に入りスレッド名
	 */
	@PageScope
	public String favoriteName;

	/**
	 * 選択カテゴリー名（スレッド一覧のタイトル用）
	 * @author shimajiri;2010/08/21
	 */
	@SubapplicationScope
	public String selectCategoryName;
	/*----------------------------------------------*/
	/* 作業タスク一覧表示項目 						*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 検索項目 									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 入力項目		 								*/
	/*----------------------------------------------*/
	/**
	 * スレッドタイトル
	 */
	public String threadTitle;
	/*----------------------------------------------*/
	/* 制御項目 									*/
	/*----------------------------------------------*/
	/**
	 * 画面遷移時に表示するメッセージのID
	 */
	@PageScope
	public String messageId;
	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 保持項目										*/
	/*----------------------------------------------*/
	/**
	 * ログインユーザID
	 */
	@PageScope
	public String loginUserId;

	/**
	 * ログインユーザ名
	 */
	@PageScope
	public String loginUserName;

	/**
	 * カテゴリーコード
	 */
	@PageScope
	public Long bbsCategoryCd;

	/**
	 * カテゴリ一覧Index
	 */
	@PageScope
	public Integer categoryIndex;

	/**
	 * お気に入り一覧Index
	 */
	@PageScope
	public Integer favoriteIndex;

	/**
	 * 新着順スレッド一覧Index
	 */
	public Integer newPostThreadIndex;

	/**
	 * 選択カテゴリーのスレッド一覧Index
	 * @author shimajiri;2010/08/21
	 */
	public Integer selectPostThreadIndex;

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

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// メッセージ表示
		if( false == GrStr.isBlank( this.messageId ) ) {
			FacesMessageUtil.addInfoMessage( this.messageId );
		}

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

		// レイアウト情報設定
		this.setInfoForLayout();

		// 画面に表示する情報を取得
		this.settingDispData();

//		// カテゴリー名
//		if(GrStr.isBlank(this.selectedCategoryNameHidden) == false){
//			this.selectCategoryName = this.selectedCategoryNameHidden;
//		}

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
		// ログインユーザ名
		this.loginUserName =
			this.getHansokuUserDto().getHaUserName();

		// ログインユーザー名（表示用）
		this.userName = "名前：" + this.loginUserName;

		this.messageId = "";
	}

	/**
	 * 画面に表示する情報を取得
	 *
	 */
	private void settingDispData() {

		// カテゴリグループリストを取得
		this.categoryItems =
			this.hmma05600Logic.getCategoryList( this.hansokuUserDto.getCompanyCd() );

		//お気に入りグループリストを取得
		this.favoriteItems =
			this.hmma05600Logic.getFavoriteThread(this.hansokuUserDto.getCompanyCd(), this.loginUserId);

		//新着順グループリストを取得
		this.newPostThreadItems =
			this.hmma05600Logic.getThreadLastedResOrder(this.hansokuUserDto.getCompanyCd());
		// 選択カテゴリーがある時、選択カテゴリー別スレッド一覧取得
		// 2010/08/27 shimajiri
		if(this.selectedCateogryCd != null){
			long bbsCategoryCd = this.selectedCateogryCd;
			this.selectPostThreadItems =
				this.hmma05600Logic.getSelectThreadList(this.getHansokuUserDto().getCompanyCd(), bbsCategoryCd);
		}

	}


	/**
	 * スレッド作成
	 * @return
	 */
	public Class doMakeThread() {
		if (this.threadTitle != null) {
			if (this.threadTitle != "") {
				this.hmma05600Logic.insertThreadInfo(this);
			}
		}
		this.threadTitle = null;
		return null;
	}

	/**
	 * カテゴリ選択
	 * @return
	 */
	public Class doSelectCategory() {

		BbsCategoryDto bbsCategoryDto =
			this.categoryItems.get( this.categoryIndex );

		this.selectCategoryName = bbsCategoryDto.getBbsCategoryName();
		this.selectedCateogryCd = bbsCategoryDto.getBbsCategoryCd();

		return null;
	}

	/**
	 * カテゴリ名オンクリックイベント
	 * @return
	 */
	public String getBbsCategoryNameLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma05600Form:categoryItems:" + this.categoryIndex + ":doSelectCategory');";
	}

	/**
	 * 新着順スレッド名オンクリックイベント
	 * @return
	 */
	public String	getdoLastedThreadLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma05600Form:newPostThreadItems:" + this.newPostThreadIndex + ":doHmma05601l');";
	}

	/**
	 * お気に入りスレッド名オンクリックイベント
	 * @return
	 */
	public String	getdofavoriteNameLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma05600Form:favoriteItems:" + this.favoriteIndex + ":doHmma05601f');";
	}

	/**
	 * 選択カテゴリースレッド名オンクリックイベント
	 * @return
	 */
	public String	getdoSelectThreadLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma05600Form:selectPostThreadItems:" + this.selectPostThreadIndex + ":doHmma05601s');";
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/**
	 * 管理画面ページ遷移
	 * @return
	 */
	public Class doHmma05602() {
		return Hmma05602Page.class;
	}


	/**
	 * スレッドページ遷移
	 * @return
	 */
	public Class doHmma05601l() {
		this.selectedCateogryCd = this.newPostThreadItems.get(this.newPostThreadIndex).getBbsCategoryCd();
		this.selectedThreadCd = this.newPostThreadItems.get(this.newPostThreadIndex).getBbsThreadCd();

		return Hmma05601Page.class;
	}

	/**
	 * スレッドページ遷移
	 * @return
	 */
	public Class doHmma05601f() {
		this.selectedCateogryCd = this.favoriteItems.get(this.favoriteIndex).getBbsCategoryCd();;
		this.selectedThreadCd = this.favoriteItems.get(this.favoriteIndex).getBbsThreadCd();

		return Hmma05601Page.class;
	}

	/**
	 * スレッドページ遷移
	 * @return
	 */
	public Class doHmma05601s() {
		this.selectedCateogryCd = this.selectPostThreadItems.get(this.selectPostThreadIndex).getBbsCategoryCd();
		this.selectedThreadCd = this.selectPostThreadItems.get(this.selectPostThreadIndex).getBbsThreadCd();

		return Hmma05601Page.class;
	}


	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * スレッド作成ボタン活性化
	 */
	public boolean getdoMakeThreadLinkDisabled() {
		boolean blnVar = true;
		if (this.selectCategoryName != null) {
			if (this.selectCategoryName != "") {
				blnVar = false;
			}
		}
		return blnVar;
	}

	/**
	 * 管理ボタン作成活性化
	 * @return
	 */
	public boolean getdoHmma05602LinkDisabled() {
		boolean blnVar = true;
		if (this.hansokuUserDto.getRoleKbn().equals("2")) {
			blnVar = false;
		}
		return blnVar;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getCategoryrowStyleClass() {
		return (this.categoryIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getFavoriterowStyleClass() {
		return (this.favoriteIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getNewPostThreadrowStyleClass() {
		return (this.newPostThreadIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @author shimajiri;2010/08/21
	 * @return　cssのクラス名
	 */
	public String getselectPostThreadrowStyleClass(){
		return (this.selectPostThreadIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 選択カテゴリーのスレッド一覧表示フラグ
	 * @author shimajiri;2010/08/21
	 * @return
	 */
	public boolean isSelectThreadDisp(){

		if(this.selectPostThreadItems == null || this.selectPostThreadItems.size() == 0){

			return false;
		}else{

			return true;
		}
	}

	/**
	 * カテゴリー表示のスクロールボックスの高さ調整
	 * @author shimajiri;2010/08/21
	 * @return
	 */
	public String getcategoryListScrollStyle(){
		if(this.selectPostThreadItems != null && this.selectPostThreadItems.size() != 0){

			return "height:920px;";
		}
		return "height:647px;";
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * お気に入り一覧表示用
	 * @return
	 */
	public String getfavoriteNameDisplay() {
		String strVar = "";
		Long lngVar = 0l;
		if (this.favoriteItems.get(this.favoriteIndex).getFavoriteName() != null) {
			lngVar = this.hmma05600Logic.getResMaxCode(this.hansokuUserDto.getCompanyCd()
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
			lngVar = this.hmma05600Logic.getResMaxCode(this.hansokuUserDto.getCompanyCd()
					, this.newPostThreadItems.get(this.newPostThreadIndex).getBbsCategoryCd()
					, this.newPostThreadItems.get(this.newPostThreadIndex).getBbsThreadCd());
			strVar = this.newPostThreadItems.get(this.newPostThreadIndex).getBbsCategoryName() + "：";
			strVar = strVar + this.newPostThreadItems.get(this.newPostThreadIndex).getLastedBbsThreadName() + "(" + lngVar + ")";
		}
		return strVar;
	}

	/**
	 * 選択カテゴリーのスレッドタイトル
	 * @author shimajiri;2010/08/21
	 * @return
	 */
	public String getselectBbsThreadNameDisplay() {
		String strVar = "";
		Long lngVar = 0l;
		lngVar = this.hmma05600Logic.getResMaxCode(this.hansokuUserDto.getCompanyCd()
				, this.selectPostThreadItems.get(this.selectPostThreadIndex).getBbsCategoryCd()
				, this.selectPostThreadItems.get(this.selectPostThreadIndex).getBbsThreadCd());
		strVar = this.selectPostThreadItems.get(this.selectPostThreadIndex).getBbsThreadName() + "(" + lngVar + ")";
		return strVar;
	}



}
