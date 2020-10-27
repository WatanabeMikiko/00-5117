/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma000;

import jp.co.groony.hm.util.HmProp;

import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * ログイン画面アクセス時、会社コードを取得できなかった際に当画面に遷移する。
 * @author
 *
 */
public class Hmma00003Page {

    /**
     * FQDN
     */
    @PageScope
    public String fqdn;

    /**
     * login root
     */
    @PageScope
    public String hmLoginRoot;

	/**
	 * 初期処理
	 * @return
	 */
	public String initialize() throws Exception {

		HmProp hmProp = new HmProp();
		this.hmLoginRoot = hmProp.rPropStr("hm.login.root");
		this.fqdn = this.hmLoginRoot.substring(this.hmLoginRoot.indexOf("://")+3, this.hmLoginRoot.length());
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
}
