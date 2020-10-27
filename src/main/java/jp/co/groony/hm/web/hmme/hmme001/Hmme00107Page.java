package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;

import javax.faces.internal.ValidatorChain;
import javax.faces.validator.Validator;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmme.HmmePage;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.validator.EmailValidator;
import org.seasar.teeda.extension.validator.TLengthValidator;
import org.seasar.teeda.extension.validator.TRegularExpressionValidator;
import org.seasar.teeda.extension.validator.TRequiredValidator;

/**
 * ECサイト － 会員登録情報編集画面（共通）
 *
 *  @author ikemoto
 *
 */
public abstract class Hmme00107Page extends HmmePage {

	/**
	 * 顧客　姓
	 * （パン屑用。入力項目と同じIDを使うとエラーメッセージが出ない）
	 */
	public String kyaNameSeiLabel;

	/**
	 * 顧客　名
	 * （パン屑用。入力項目と同じIDを使うとエラーメッセージが出ない）
	 */
	public String kyaNameMeiLabel;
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
	public String kyaMailAddress;

	/**
	 * 顧客メールアドレス（変更前）
	 */
	@PageScope
	public String kyaMailAddressOld;

	/**
	 * パスワード
	 */
	@PageScope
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
	 * 社名
	 */
	@PageScope
	public String kyaName;

	/**
	 * 氏名（フリガナ）
	 */
	@PageScope
	public String kyaFurigana;

	/**
	 * 電話番号1
	 */
	@PageScope
	public String kyaTel1;

	/**
	 * 携帯電話番号
	 */
	@PageScope
	public String kyaMTel1;

	/**
	 * 都道府県コード
	 */
	@PageScope
	public String kyaAddCd;

	/**
	 * 住所1
	 */
	@PageScope
	public String kyaAddress1;

	/**
	 * 住所2
	 */
	@PageScope
	public String kyaAddress2;

	/**
	 * 住所3
	 */
	@PageScope
	public String kyaAddress3;

	/**
	 * 郵便番号1
	 */
	@PageScope
	public String kyaPostNo1;


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 */
	public Class<? extends HmmePage> initialize() throws IOException {

		return null;
	}


	/**
	 * 描画前処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> prerender() throws IOException {

		return null;
	}

	/**
	 * 入力項目の初期化
	 *
	 */
	protected void initVal() {

    	//顧客メールアドレス
    	kyaMailAddress = ecKokyakuLoginDto.getKyaMailAddress();
    	kyaMailAddressOld = ecKokyakuLoginDto.getKyaMailAddress();
    	//パスワード
    	kyaPass = ecKokyakuLoginDto.getKyaPass();
    	//顧客　姓
    	kyaNameSei = ecKokyakuLoginDto.getKyaNameSei();
    	//顧客　名
    	kyaNameMei = ecKokyakuLoginDto.getKyaNameMei();
    	//氏名
    	kyaName = ecKokyakuLoginDto.getKyaName();
    	//顧客フリガナ
    	kyaFurigana = ecKokyakuLoginDto.getKyaFurigana();
    	//電話番号1
    	kyaTel1 = ecKokyakuLoginDto.getKyaTel1();
    	//携帯電話番号
    	kyaMTel1 = ecKokyakuLoginDto.getKyaMTel1();
    	//都道府県コード
    	kyaAddCd = ecKokyakuLoginDto.getKyaAddCd();
    	//住所1
    	kyaAddress1 = ecKokyakuLoginDto.getKyaAddress1();
    	//住所2
    	kyaAddress2 = ecKokyakuLoginDto.getKyaAddress2();
    	//住所3
    	kyaAddress3 = ecKokyakuLoginDto.getKyaAddress3();
    	//郵便番号1
    	kyaPostNo1 = ecKokyakuLoginDto.getKyaPostNo1();

	}

	/**
	 * ユーザが個人か否か
	 * @return
	 */
	public boolean isPersonal() {

		if (HmConst.KYA_KBN_KOJIN.equals(ecKokyakuLoginDto.getKyaKbn())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 顧客メールアドレスのバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaMailAddressValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getRequiredEMailValidator("doUpdate", 100, HmConst.EMAIL_VALIDATOR_PATTERN);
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

		return getRequiredStringValidator("doUpdate", 30, HmConst.PATTERN_HNKAKU_EISUJI, "Eapp5019");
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

		return getRequiredStringValidator("doUpdate", 49, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp5020");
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

		return getRequiredStringValidator("doUpdate", 49, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp5021");
    }

	/**
	 * 社名のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaNameValidator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getRequiredStringValidator("doUpdate", 100, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp5021");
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

		return getRequiredStringValidator("doUpdate", 100, HmConst.PATTERN_ZENKAKU_KATAKANA, "Eapp5022");
    }

	/**
	 * 電話番号1のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaTel1Validator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getStringValidator("doUpdate", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp5023");
    }

	/**
	 * 携帯電話番号のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaMTel1Validator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getStringValidator("doUpdate", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp5024");
    }

	/**
	 * 住所1のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaAddress1Validator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getRequiredStringValidator("doUpdate", 50, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp0010");
    }

	/**
	 * 住所2のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaAddress2Validator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getStringValidator("doUpdate", 50, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp0010");
    }

	/**
	 * 住所3のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaAddress3Validator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getStringValidator("doUpdate", 50, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp0010");
    }


	/**
	 * 郵便番号1のバリデータ
	 * プレビュー時はチェック無し
	 *
	 * @return
	 */
	public Validator getKyaPostNo1Validator() {

		if (this.previewLayoutFlg) {
			return null;
		}

		return getRequiredStringValidator("doUpdate", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp0020");
    }

	/**
	 * メールアドレスのバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	private Validator getRequiredEMailValidator(String target, int maximum, String pattern) {

    	ValidatorChain chain = new ValidatorChain();

    	TRequiredValidator tRequiredValidator = new TRequiredValidator();
    	tRequiredValidator.setTarget(target);
        chain.add(tRequiredValidator);

    	TLengthValidator tLengthValidator = new TLengthValidator();
    	tLengthValidator.setTarget(target);
    	tLengthValidator.setMaximum(maximum);
        chain.add(tLengthValidator);

    	EmailValidator emailValidator = new EmailValidator();
    	emailValidator.setTarget(target);
    	emailValidator.setPattern(pattern);
        chain.add(emailValidator);

        return chain;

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

	/**
	 * 文字列項目のバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	private Validator getStringValidator(String target, int maximum, String pattern, String messageId) {

    	ValidatorChain chain = new ValidatorChain();

    	TLengthValidator tLengthValidator = new TLengthValidator();
    	tLengthValidator.setTarget(target);
    	tLengthValidator.setMaximum(maximum);
        chain.add(tLengthValidator);

    	TRegularExpressionValidator tRegularExpressionValidator = new TRegularExpressionValidator();
    	tRegularExpressionValidator.setTarget(target);
    	if (messageId != null) {
    		tRegularExpressionValidator.setMessageId(messageId);
    	}
    	tRegularExpressionValidator.setPattern(pattern);
        chain.add(tRegularExpressionValidator);

        return chain;

	}

}

