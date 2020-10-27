package jp.co.groony.hm.web.hmml.hmml020;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;


/**
 * LiveMembersアプリ LiveMembersとは
 * @author shirokawa
 */
public class Hmml02010Page extends HmmlPage{

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml02010Logic hmml02010Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<?> initialize() {

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {

		//マルチログイン対応後この画面は廃止
		if(this.isLmappMultiLogin()){
			return Hmml02000Page.class;
		}

		this.lmappSetSessionStatus(false, this.hmml02010Logic);

		return null;
	}

	/**
	 * ホーム
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml02003() {
		return Hmml02003Page.class;
	}

	/**
	 * プライバシーポリシー
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml02011() {
		return Hmml02011Page.class;
	}

	/**
	 * HMMLアプリ用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

}