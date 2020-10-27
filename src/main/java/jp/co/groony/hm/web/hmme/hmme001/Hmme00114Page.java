/**
 * 会員規約 画面
 */
package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;

import javax.faces.internal.ValidatorChain;
import javax.faces.validator.Validator;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmme.HmmePage;
import jp.co.groony.hm.web.hmme.hmme000.Hmme00000Page;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.validator.EmailValidator;
import org.seasar.teeda.extension.validator.TRequiredValidator;


/**
 * PC用会員ページ － ユーザ登録画面
 *
 *  @author ikemoto
 *
 */
public class Hmme00114Page extends HmmePage {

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
	@Required(target="doRegUser")
	@Email(pattern=HmConst.EMAIL_VALIDATOR_PATTERN, target="doRegUser")
	public String kyaMailAddress;

	/**
	 * メールアドレス区分
	 */
	@PageScope
	@Required(target="doRegUser")
	public String makKbn;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmme00114Logic hmme00114Logic;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 */
	public Class<? extends HmmePage> initialize() throws IOException {

    	//会社コード、オフィスコードをセッションから取得
    	getCompanyParamFromSession();

		officeName = hmme00114Logic.getOfficeName(eOfficeCd);

    	//タイトル
    	titleValue = "新規会員登録│" + officeName;

    	//画像の取得
    	hmme00114Logic.setEcProperty(this);

    	//メールアドレス区分
    	makKbn = HmConst.MAK_KBN_PC;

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
	 * 新規登録処理
	 * @return
	 */
	public Class<? extends HmmePage> doRegUser() {

		//プレビューなら顧客登録画面へ遷移
		if (this.previewLayoutFlg) {

    		return Hmme00116Page.class;
		} else {

    		// メールアドレスの重複チェック
    		if(this.hmme00114Logic.isNotUniqueMailAddress(this.eCompanyCd, this.kyaMailAddress)) {
    			throw new SRuntimeException("Eapp6024");
    		}

        	if (!this.hmme00114Logic.sendKaiinMail(eCompanyCd, eOfficeCd, this.kyaMailAddress, this.makKbn)) {
        		Object[] args = { "再度、送信ボタンをクリックしてください。" };
        		throw new SRuntimeException("Eapp0011",args);
        	}

    		return Hmme00115Page.class;
		}
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class doHmme00000() {
		return Hmme00000Page.class;
	}

	/**
	 * メールアドレスのバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaMailAddressValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

    	ValidatorChain chain = new ValidatorChain();

    	TRequiredValidator tRequiredValidator = new TRequiredValidator();
    	tRequiredValidator.setTarget("doRegUser");
        chain.add(tRequiredValidator);

    	EmailValidator emailValidator = new EmailValidator();
    	emailValidator.setTarget("doRegUser");
    	emailValidator.setPattern(HmConst.EMAIL_VALIDATOR_PATTERN);
        chain.add(emailValidator);

        return chain;

    }

}

