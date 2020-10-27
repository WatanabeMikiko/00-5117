package jp.co.groony.hm.web.hmml.hmml011;

import javax.faces.internal.ValidatorChain;
import javax.faces.validator.Validator;

import jp.co.groony.hm.HmConst;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.validator.TLengthValidator;
import org.seasar.teeda.extension.validator.TRequiredValidator;

/**
 * セルフ属性登録 顧客名編集
 * @author shirokawa
 */
public class Hmml01103Page extends Hmml011Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客名(姓)
	 */
	@PageScope
	@Required(target="doNext", messageId="Wapp5008")
	@Length(maximum=50, target="doNext", maximumMessageId="Wapp5011")
	public String kyaNameSei;

	/**
	 * 顧客名(名)
	 * バリデータはダイナミックバリデータで設定する
	 */
	@PageScope
	public String kyaNameMei;

	/**
	 * フリガナ
	 */
	@PageScope
	@Required(target="doNext", messageId="Wapp5008")
	@Length(maximum=200, target="doNext", maximumMessageId="Wapp5011")
	@RegularExpression(pattern = HmConst.PATTERN_ZENKAKU_KATAKANA, target="doNext,doBack", messageId="Wapp5010")
	public String kyaFurigana;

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
	public transient Hmml01103Logic hmml01103Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public Class<?> initialize() {

		if(this.kokyakuSelfRegistrationSettingDto == null){
			this.kokyakuSelfRegistrationSettingDto = this.hmml01103Logic.getKokyakuSelfRegistrationSetting(this.kokyakuDto.getCompanyCd(), this.officeCd);
		}

		this.kyaNameSei = this.kokyakuDto.getKyaNameSei();
		this.kyaNameMei = this.kokyakuDto.getKyaNameMei();
		this.kyaFurigana = this.kokyakuDto.getKyaFurigana();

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

		this.kokyakuDto.setKyaNameSei(this.kyaNameSei);
		this.kokyakuDto.setKyaNameMei(this.kyaNameMei);
		this.kokyakuDto.setKyaFurigana(this.kyaFurigana);

		return Hmml01104Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack(){

		this.kokyakuDto.setKyaNameSei(this.kyaNameSei);
		this.kokyakuDto.setKyaNameMei(this.kyaNameMei);
		this.kokyakuDto.setKyaFurigana(this.kyaFurigana);

		return Hmml01102Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックバリデータ						*/
/*----------------------------------------------*/

	/**
	 * 顧客名(名)バリデータ
	 */
	public Validator getKyaNameMeiValidator(){

		ValidatorChain validatorChain = new ValidatorChain();

		TLengthValidator length = new TLengthValidator();
		length.setMaximum(50);
		length.setTarget("doNext");
		length.setMaximumMessageId("Wapp5011");
		validatorChain.add(length);

		if(this.isKsrsKyaNameMeiRequired()){
			TRequiredValidator required = new TRequiredValidator();
			required.setTarget("doNext");
			required.setMessageId("Wapp5008");
			validatorChain.add(required);
		}

		return validatorChain;
	}

}
