/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma056;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.BbsCategoryDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * 掲示板管理画面
 * @author hamada
 *
 */
public class Hmma05602Page extends Hmma056Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma056_hmma05602";	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05602Logic hmma05602Logic;
	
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
	 * カテゴリリストインデックス
	 */
	public int categoryIndex;	
	
	/**
	 * カテゴリーコード
	 */
	@PageScope
	public Long bbsCategoryCd;	
	
	/**
	 * 選択されたカテゴリーコード
	 */
	@PageScope
	public Long selectedBbsCategoryCd;
	
	/**
	 * 選択されたカテゴリー名
	 */
	@PageScope
	public String selectedBbsCategoryName;
	
	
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
	 * 　新規カテゴリ名
	 */
	@PageScope
	@Required( target="doInsert" )	
	public String newCategoryTitle;
	
	
	/**
	 * 　既存カテゴリ名
	 */
	@PageScope
	@Required( target="doUpdate" )	
	public String bbsCategoryName;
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
	public Class initialize() throws Exception {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		// メッセージ表示
		this.messageId = null;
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
	public Class prerender() {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
		this.setInfoForLayout();
		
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
		// ログインユーザ名
		this.loginUserName = 
			this.getHansokuUserDto().getHaUserName();
		
		this.messageId = "";
	}
	
	/**
	 * 画面に表示する情報を取得
	 *
	 */
	private void settingDispData() {
		
		// カテゴリグループリストを取得
		this.categoryItems = 
			this.hmma05602Logic.getCategoryList( this.hansokuUserDto.getCompanyCd() );		
		
	}
	
	/**
	 * 登録処理
	 * @return
	 */
	public Class doInsert() {
		this.messageId = "";

		if (this.newCategoryTitle != null){
			if (this.newCategoryTitle != "") {
				// 入力値チェック
				if (this.newCategoryTitle.getBytes().length > 100) {
					this.messageId = "カテゴリ名が長すぎます。";
				} else {
					this.hmma05602Logic.insertCategoryInfo(this);

					//this.messageId = "Iapp000a";

					// 入力項目を初期化
					this.newCategoryTitle = null;		
				}
			}
		}
		return null;
	}
	
	
	/**
	 * 更新処理
	 * @return
	 */
	public Class doUpdate() {
		
		this.selectedBbsCategoryCd = this.categoryItems.get(this.categoryIndex).getBbsCategoryCd();
		this.selectedBbsCategoryName = this.categoryItems.get(this.categoryIndex).getBbsCategoryName();
		this.messageId = "";
		
		if (this.selectedBbsCategoryName != null ) {
			if (this.selectedBbsCategoryName != "") {
				// 入力値チェック
				if (this.selectedBbsCategoryName.getBytes().length > 100) {
					this.messageId = "カテゴリ名が長すぎます。";
				} else {				
					this.hmma05602Logic.updateCategoryInfo( this );

					//this.messageId = "Iapp000b";

					// 入力項目を初期化
					this.newCategoryTitle = null;
					this.selectedBbsCategoryCd = null;
					this.selectedBbsCategoryName = null;
				}
			}
		}
		return null;
	}	

	/**
	 * 削除処理
	 * @return
	 */
	public Class doDelete() {
		this.messageId = "";
		
		this.selectedBbsCategoryCd = this.categoryItems.get(this.categoryIndex).getBbsCategoryCd();

		if (this.selectedBbsCategoryCd != null) {
			this.hmma05602Logic.deleteCategoryInfo( this );

			//入力項目を初期化
			this.newCategoryTitle = null;
			this.selectedBbsCategoryCd = null;
		}
		return null;
	}
	

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	
	/**
	 * 掲示板TOP画面ページ遷移
	 * @return
	 */
	public Class doHmma05600() {
		this.messageId = "";
		return Hmma05600Page.class;
	}	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getCategoryrowStyleClass() {
		return (categoryIndex + 1) % 2 == 0 ? "table_alt" : "";
	}
	
	
	/**
	 * 編集するボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException 
	 */
	public boolean getDoUpdateLinkDisabled() {
		boolean blnVar=true;
		if (this.bbsCategoryName != null) {
			if (this.bbsCategoryName != "") {
				blnVar = false;
			}
		}
		return blnVar;
	}	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	
	/**
	 * 編集ボタンオンクリックイベント
	 * @return
	 */
	public String getDoUpdateLinkOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma05602Form:categoryItems:" + this.categoryIndex + ":doUpdate');";
	}			
	
	/**
	 * 削除ボタンオンクリックイベント
	 * @return
	 */
	public String getDoDeleteLinkOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma05602Form:categoryItems:" + this.categoryIndex + ":doDelete');";
	}			
	
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}	
}
