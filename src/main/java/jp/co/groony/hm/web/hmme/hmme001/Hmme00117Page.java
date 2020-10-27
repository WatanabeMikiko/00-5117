/**
 * 会員規約 画面
 */
package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;

import javax.faces.internal.FacesMessageUtil;
import javax.faces.internal.ValidatorChain;
import javax.faces.validator.Validator;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.logic.PublicKaiinNoLogic.PublicKaiinNoLogicException;
import jp.co.groony.hm.web.hmme.HmmePage;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.validator.TLengthValidator;
import org.seasar.teeda.extension.validator.TRegularExpressionValidator;
import org.seasar.teeda.extension.validator.TRequiredValidator;


/**
 * PC用会員ページ － ユーザ登録顧客情報画面
 *
 *  @author ikemoto
 *
 */
public class Hmme00117Page extends HmmePage {

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 顧客メールアドレス
	 */
	@SubapplicationScope
	public String kyaMailAddress;

	/**
	 * メールアドレス区分
	 */
	@SubapplicationScope
	public String makKbn;

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/**
	 * パスワード
	 */
	@SubapplicationScope
	public String kyaPass;

	/**
	 * 氏名（姓）
	 */
	@PageScope
	public String kyaNameSei;

	/**
	 * 氏名（名）
	 */
	@PageScope
	public String kyaNameMei;

	/**
	 * 氏名（フリガナ）
	 */
	@PageScope
	public String kyaFurigana;


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmme00117Logic hmme00117Logic;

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

		officeName = hmme00117Logic.getOfficeName(eOfficeCd);

    	//タイトル
    	titleValue = "新規会員登録│" + officeName;

    	//画像の取得
    	hmme00117Logic.setEcProperty(this);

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
	 * 顧客登録
	 * @return
	 * @throws IOException
	 * @throws PublicKaiinNoLogicException
	 */
	public Class<? extends HmmePage> doInsert() throws IOException, PublicKaiinNoLogicException {

		if (!this.previewLayoutFlg) {

    		// メールアドレスの重複チェック
    		if(this.hmme00117Logic.isNotUniqueMailAddress(this.eCompanyCd, this.kyaMailAddress)) {
    			// メールアドレス重複エラー
    			FacesMessageUtil.addInfoMessage("Eapp5011");
    			return null;
    		}

    		//顧客登録と完了メールの送信
    		this.hmme00117Logic.registKokyakuData(this);
		}

		return Hmme00118Page.class;
	}


	/**
	 * パスワードのバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaPassValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getRequiredStringValidator("doInsert", 30, HmConst.PATTERN_HNKAKU_EISUJI, "Eapp5019");
    }

	/**
	 * 氏名（姓）のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaNameSeiValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getRequiredStringValidator("doInsert", 49, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp5020");
    }

	/**
	 * 氏名（名）のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaNameMeiValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getRequiredStringValidator("doInsert", 49, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp5021");
    }

	/**
	 * 氏名（フリガナ）のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaFuriganaValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getRequiredStringValidator("doInsert", 100, HmConst.PATTERN_ZENKAKU_KATAKANA, "Eapp5022");
    }

	/**
	 * 必須文字列項目のバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	private Validator getRequiredStringValidator(String target, int maximum, String pattern, String messageId) {

    	ValidatorChain chain = new ValidatorChain();

    	TRequiredValidator tRequiredValidator = new TRequiredValidator();
    	tRequiredValidator.setTarget(target);
        chain.add(tRequiredValidator);

    	TLengthValidator tLengthValidator = new TLengthValidator();
    	tLengthValidator.setTarget(target);
    	tLengthValidator.setMaximum(maximum);
        chain.add(tLengthValidator);

    	TRegularExpressionValidator tRegularExpressionValidator = new TRegularExpressionValidator();
    	tRegularExpressionValidator.setTarget(target);
		tRegularExpressionValidator.setMessageId(messageId);
    	tRegularExpressionValidator.setPattern(pattern);
        chain.add(tRegularExpressionValidator);

        return chain;

	}


}

