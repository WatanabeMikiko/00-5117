/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 会員規約 画面
 */
package jp.co.groony.hm.web.hmml.error;

import java.io.IOException;
import java.util.regex.Pattern;

import org.seasar.teeda.extension.annotation.scope.RedirectScope;

import jp.co.groony.hm.HmPage;
import jp.co.groony.hm.web.hmme.HmmePage;
import jp.co.groony.hm.web.hmme.hmme000.Hmme00000Page;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01000Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02000Page;
import jp.co.groony.util.GrFile;


/**
 * 機能IDによりエラーページを表示
 *
 *  @author ikemoto
 *
 */
public class ForwardErrorPage extends HmPage {

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * エラーが遷移先まで引き継がれないのでRedirectScope
	 */
	@RedirectScope
	public Exception exception;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 */
	public Class<?> initialize() {

		if (previousViewId.indexOf("hmme") != -1) {
			return Hmme00000Page.class;

		} else if (previousViewId.indexOf("hmml") != -1) {
			if(this.isLiveMembersApp()){
				return Hmml02000Page.class;
			}else{
				return Hmml01000Page.class;
			}
		}

		return null;
	}


	/**
	 * 描画前処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> prerender() {


		return null;
	}

	/**
	 * LiveMembersアプリか？
	 *  hmml02 hmml03ならLiveMembersアプリ
	 * @return
	 */
	private boolean isLiveMembersApp(){
		String html = GrFile.getFnameFromUrl(this.previousViewId);
		return Pattern.compile("^hmml0[2-3].{3,}\\.html$").matcher(html).find();
	}

}

