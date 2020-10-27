/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma012;



import jp.co.groony.hm.logic.GyousyaLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma008.Hmma00800Page;
import jp.co.groony.hm.web.hmma.hmma008.Hmma00803Page;
import jp.co.groony.hm.web.hmma.hmma009.Hmma00900Page;
import jp.co.groony.hm.web.hmma.hmma011.Hmma01100Page;
import jp.co.groony.hm.web.hmma.hmma014.Hmma01400Page;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * ページクラスの機能階層スーパークラス
 * [業者機能]
 * @author ikemoto
 *
 */
public abstract class Hmma012Page extends HmmaPage{
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 引継項目
	 */
	public static final String TAKE_OVER_PROPERTIES_012 ="pageNum01200,sortType01200,pageLimit01200,searchType,gySyaMeiCond,gyAddCdCond,gyGyousyuCdCond,gyAddressCond,kashiraMoji,kihonSerchName";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * 存在チェック用の名前（ajaxパラメータ）
	 */
	@PageScope
	public String chkGySyaMei;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 顧客(システム利用者)一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01200;
	/**
	 * 顧客(システム利用者)一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01200;
	/**
	 * 検索タイプ(ソート)
	 */
	@SubapplicationScope
	public int searchType;
	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01200;
//↓↓↓↓↓↓↓↓検索項目↓↓↓↓↓↓↓↓↓
	/**
	 * 検索条件項目（検索社名）
	 */
	@SubapplicationScope
	public String gySyaMeiCond;
	/**
	 * 検索条件項目（都道府県コード）
	 */
	@SubapplicationScope
	public String gyAddCdCond;
	/**
	 * 検索条件項目（業種）
	 */
	@SubapplicationScope
	public String gyGyousyuCdCond;
	/**
	 * 検索条件項目（頭文字）
	 */
	@SubapplicationScope
	public String kashiraMoji;
	/**
	 * 基本検索項目
	 */
	@SubapplicationScope
	public String kihonSerchName;
	
	/**
	 * 検索条件項目（住所）
	 */
	@SubapplicationScope
	public String gyAddressCond;
/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * アプリケーション購入会社共通ロジック
	 */
	public transient GyousyaLogic gyousyaLogic;

	
	/**
	 * POP作成画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma01100() {
		
		//POP作成画面に遷移
		return Hmma01100Page.class;
	}

	/**
	 * ユーザー要望画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma01400() {
	
		return Hmma01400Page.class;
	}
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	
	/**
	 * サブメニューの表面印刷リンクの権限フラグ
	 */
	@PageScope
	public boolean goHmma00800999AuthFlg;
	/**
	 * サブメニューの裏面印刷リンクの権限フラグ
	 */
	@PageScope
	public boolean goHmma00803999AuthFlg;
	/**
	 * サブメニューの差出人の登録リンクの権限フラグ
	 */
	@PageScope
	public boolean goHmma00900999AuthFlg;
	
	/**
	 * 権限設定
	 */
	protected void setAuthority(String pageId){
		this.goHmma00800999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, pageId, "doHmma00800-999");
		this.goHmma00803999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, pageId, "doHmma00803-999");
		this.goHmma00900999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, pageId, "doHmma00900-999");
	}
	
	
	/**
	 * 表面印刷画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma00800() {
	
		return Hmma00800Page.class;
	}
	
	/**
	 * 裏面印刷画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma00803() {
	
		return Hmma00803Page.class;
	}
	
	/**
	 * 差出人の登録画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma00900() {
	
		return Hmma00900Page.class;
	}
	
	/**
	 * 業者検索画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma01202() {
	
		return Hmma01202Page.class;
	}
		
}
