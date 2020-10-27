package jp.co.groony.hm.web.hmma.hmma008;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;

/**
 * ユーザ定義用紙新規作成 はがき・封筒／シール選択
 * @author shirokawa
 */
public class Hmma00821Page extends Hmma008Page{

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 裏面フラグ
	 */
	@SubapplicationScope
	public boolean uraFlag;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma008_hmma00820";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public Class<?> initialize(){
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		return null;
	}

	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority(PAGE_ID);
		return null;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doHmma00820() {
		return Hmma00820Page.class;
	}

	/**
	 * はがき・封筒（表面）
	 * @return
	 */
	public Class<?> doHmma00822omote(){
		this.uraFlag = false;
		return Hmma00822Page.class;
	}

	/**
	 * はがき・封筒（裏面）
	 * @return
	 */
	public Class<?> doHmma00822ura(){
		this.uraFlag = true;
		return Hmma00822Page.class;
	}

	/**
	 * シール
	 * @return
	 */
	public Class<?> doHmma00824(){
		return Hmma00824Page.class;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		return HmConst.HMMA_LAYOUT_HTML;
	}

}
