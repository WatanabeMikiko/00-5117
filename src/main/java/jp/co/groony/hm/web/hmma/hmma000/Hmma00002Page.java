/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma000;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.HmmaPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ログインロック解除メール送信Page
 * @author ikemoto
 *
 */
public class Hmma00002Page extends HmmaPage{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 登録メールアドレス
	 */
	@Required
	@PageScope
	public String haUserMail;

	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;

	/**
	 * FQDN
	 */
	@PageScope
	public String fqdn;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00002Logic hmma00002Logic;

	/**
	 * 初期処理
	 * ※画面を最初に表示したとき、セッションからログイン者情報をremoveする。
	 * @return
	 */
	public String initialize() throws Exception {

		HmProp hmProp = new HmProp();
		this.fqdn = hmProp.rPropStr("hm.login.root");
		this.fqdn = this.fqdn.substring(this.fqdn.indexOf("://")+3, this.fqdn.length());
		this.fqdn = this.fqdn.substring(0, this.fqdn.length()-1);
		hmProp = null;

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public String prerender() {
		return null;
	}

	/**
	 * ログインロック解除メールの送信
	 * @return
	 */
	public String doSend() {

    	//メール送信
    	hmma00002Logic.mailSend(this.companyCd, this.haUserMail);

		FacesMessageUtil.addInfoMessage("Iapp000d");

		return null;

	}

}
