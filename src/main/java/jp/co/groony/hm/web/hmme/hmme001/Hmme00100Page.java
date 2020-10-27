package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmme.HmmePage;
import jp.co.groony.hm.web.hmme.hmme000.Hmme00000Page;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ECサイト － パスワード忘れ画面
 *
 *  @author ikemoto
 *
 */
public class Hmme00100Page extends HmmePage {

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/**
	 * 顧客メールアドレス
	 */
	@PageScope
	@Required(target="doSendPass")
	@Email(pattern=HmConst.EMAIL_VALIDATOR_PATTERN, target="doSendPass")
	public String kyaMailAddress;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmme00100Logic hmme00100Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> initialize() throws IOException {

    	//会社コード、オフィスコードをセッションから取得
    	getCompanyParamFromSession();

		officeName = hmme00100Logic.getOfficeName(eOfficeCd);

    	//タイトル
    	titleValue = "パスワードを忘れた方│" + officeName;

    	//画像の取得
    	hmme00100Logic.setEcProperty(this);

		return null;
	}


	/**
	 * 描画前処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * パスワードの送信
	 * @return
	 */
	public Class doSendPass() throws IOException {

		//パスワードメールの送信
		hmme00100Logic.sendMail(eCompanyCd, eOfficeCd, kyaMailAddress);

		//正常送信完了メッセージ
		FacesMessageUtil.addInfoMessage("Iapp6001");

		return null;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class doHmme00000() {
		return Hmme00000Page.class;
	}

}

