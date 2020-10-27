package jp.co.groony.hm.web.hmml.hmml011;

import javax.faces.internal.ValidatorChain;
import javax.faces.validator.Validator;

import jp.co.groony.hm.HmConst;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.validator.TLengthValidator;
import org.seasar.teeda.extension.validator.TRegularExpressionValidator;
import org.seasar.teeda.extension.validator.TRequiredValidator;

/**
 * セルフ属性登録 顧客電話番号編集
 * @author shirokawa
 */
public class Hmml01105Page extends Hmml011Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 電話番号1
	 * バリデータはダイナミックバリデータで設定する
	 */
	@PageScope
	public String kyaTel1;

	/**
	 * 携帯番号1
	 * バリデータはダイナミックバリデータで設定する
	 */
	@PageScope
	public String kyaMTel1;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmml01105Logic hmml01105Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public Class<?> initialize() {

		if(this.kokyakuSelfRegistrationSettingDto == null){
			this.kokyakuSelfRegistrationSettingDto = this.hmml01105Logic.getKokyakuSelfRegistrationSetting(this.kokyakuDto.getCompanyCd(), this.officeCd);
		}

		this.kyaTel1 = this.kokyakuDto.getKyaTel1();
		this.kyaMTel1 = this.kokyakuDto.getKyaMTel1();

		return null;
	}

	public Class<?> prerender() {

		if(!this.isKokyaku()){
			throw new SRuntimeException("Eapp5001");
		}

		return null;
	}

	/**
	 * 進む
	 * @return
	 */
	public Class<?> doNext(){

		this.kokyakuDto.setKyaTel1(this.kyaTel1);
		this.kokyakuDto.setKyaMTel1(this.kyaMTel1);

		return Hmml01106Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack(){

		this.kokyakuDto.setKyaTel1(this.kyaTel1);
		this.kokyakuDto.setKyaMTel1(this.kyaMTel1);

		return Hmml01104Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックバリデータ						*/
/*----------------------------------------------*/

	/**
	 * 電話番号1バリデータ
	 * @return
	 */
	public Validator getKyaTel1Validator(){

		ValidatorChain validatorChain = new ValidatorChain();

		TLengthValidator length = new TLengthValidator();
		length.setMaximum(30);
		length.setTarget("doNext");
		length.setMaximumMessageId("Wapp5011");
		validatorChain.add(length);

		TRegularExpressionValidator regularExpression = new TRegularExpressionValidator();
		regularExpression.setPattern(HmConst.PATTERN_HANKAKU_EISUJI_KIGOU);
		regularExpression.setTarget("doNext");
		regularExpression.setMessageId("Wapp5012");
		validatorChain.add(regularExpression);

		if(this.isKsrsKyaTel1Required()){
			TRequiredValidator required = new TRequiredValidator();
			required.setTarget("doNext");
			required.setMessageId("Wapp5008");
			validatorChain.add(required);
		}

		return validatorChain;
	}

	/**
	 * 携帯番号1バリデータ
	 * @return
	 */
	public Validator getKyaMTel1Validator(){

		ValidatorChain validatorChain = new ValidatorChain();

		TLengthValidator length = new TLengthValidator();
		length.setMaximum(30);
		length.setTarget("doNext");
		length.setMaximumMessageId("Wapp5011");
		validatorChain.add(length);

		TRegularExpressionValidator regularExpression = new TRegularExpressionValidator();
		regularExpression.setPattern(HmConst.PATTERN_HANKAKU_EISUJI_KIGOU);
		regularExpression.setTarget("doNext");
		regularExpression.setMessageId("Wapp5012");
		validatorChain.add(regularExpression);

		if(this.isKsrsKyaMTel1Required()){
			TRequiredValidator required = new TRequiredValidator();
			required.setTarget("doNext");
			required.setMessageId("Wapp5008");
			validatorChain.add(required);
		}

		return validatorChain;
	}

}
