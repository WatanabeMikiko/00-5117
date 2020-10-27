package jp.co.groony.hm.web.hmml.hmml011;

import javax.faces.internal.ValidatorChain;
import javax.faces.validator.Validator;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.validator.TRequiredValidator;

/**
 * セルフ属性登録 顧客性別編集
 * @author shirokawa
 */
public class Hmml01102Page extends Hmml011Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 性別
	 * バリデータはダイナミックバリデータで設定する
	 */
	@PageScope
	public String kyaSex;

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
	public transient Hmml01102Logic hmml01102Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public Class<?> initialize() {

		if(this.kokyakuSelfRegistrationSettingDto == null){
			this.kokyakuSelfRegistrationSettingDto = this.hmml01102Logic.getKokyakuSelfRegistrationSetting(this.kokyakuDto.getCompanyCd(), this.officeCd);
		}

		this.kyaSex = this.kokyakuDto.getKyaSex();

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

		this.kokyakuDto.setKyaSex(this.kyaSex);

		return Hmml01103Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack(){

		this.kokyakuDto.setKyaSex(this.kyaSex);

		return Hmml01101Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックバリデータ						*/
/*----------------------------------------------*/

	/**
	 * 性別バリデータ
	 */
	public Validator getkyaSexValidator(){

		ValidatorChain validatorChain = new ValidatorChain();

		if(this.isKsrsKyaSexRequired()){
			TRequiredValidator required = new TRequiredValidator();
			required.setTarget("doNext");
			required.setMessageId("Wapp5009");
			validatorChain.add(required);
		}

		return validatorChain;
	}

}
