package jp.co.groony.hm.web.hmml.hmml011;

import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;
import javax.faces.internal.ValidatorChain;
import javax.faces.validator.Validator;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.validator.TLengthValidator;
import org.seasar.teeda.extension.validator.TRegularExpressionValidator;
import org.seasar.teeda.extension.validator.TRequiredValidator;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrStr;

/**
 * セルフ属性登録 顧客住所編集
 * @author shirokawa
 */
public class Hmml01106Page extends Hmml011Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 都道府県リスト
	 */
	@PageScope
	@Required
	public List<FormListDto> kyaAddCdItems;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 郵便番号
	 * バリデータはダイナミックバリデータで設定する
	 */
	@PageScope
	public String kyaPostNo1;

	/**
	 * 都道府県コード
	 * バリデータはダイナミックバリデータで設定する
	 */
	@PageScope
	public String kyaAddCd;

	/**
	 * 住所1(市町村)
	 * バリデータはダイナミックバリデータで設定する
	 */
	@PageScope
	public String kyaAddress1;

	/**
	 * 住所2(区番地建物)
	 * バリデータはダイナミックバリデータで設定する
	 */
	@PageScope
	public String kyaAddress2;

	/**
	 * 住所3(予備)
	 * バリデータはダイナミックバリデータで設定する
	 */
	@PageScope
	public String kyaAddress3;
	
	@PageScope
	public boolean sjAdditionalMessage ;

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
	public transient Hmml01106Logic hmml01106Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public Class<?> initialize() {

		if(this.kokyakuSelfRegistrationSettingDto == null){
			this.kokyakuSelfRegistrationSettingDto = this.hmml01106Logic.getKokyakuSelfRegistrationSetting(this.kokyakuDto.getCompanyCd(), this.officeCd);
		}

		this.sjAdditionalMessage = hmml01106Logic.isHmml01106AdditionalMessage(this.kokyakuDto.getCompanyCd());
		
		this.kyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);

		this.kyaPostNo1 = this.kokyakuDto.getKyaPostNo1();
		this.kyaAddCd = this.kokyakuDto.getKyaAddCd();
		this.kyaAddress1 = this.kokyakuDto.getKyaAddress1();
		this.kyaAddress2 = this.kokyakuDto.getKyaAddress2();
		this.kyaAddress3 = this.kokyakuDto.getKyaAddress3();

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

		this.kokyakuDto.setKyaPostNo1(this.kyaPostNo1);
		this.kokyakuDto.setKyaAddCd(this.kyaAddCd);
		this.kokyakuDto.setKyaAddress1(GrStr.cnvZenkaku(this.kyaAddress1));
		this.kokyakuDto.setKyaAddress2(GrStr.cnvZenkaku(this.kyaAddress2));
		this.kokyakuDto.setKyaAddress3(GrStr.cnvZenkaku(this.kyaAddress3));

		return Hmml01107Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack(){

		this.kokyakuDto.setKyaPostNo1(this.kyaPostNo1);
		this.kokyakuDto.setKyaAddCd(this.kyaAddCd);
		this.kokyakuDto.setKyaAddress1(GrStr.cnvZenkaku(this.kyaAddress1));
		this.kokyakuDto.setKyaAddress2(GrStr.cnvZenkaku(this.kyaAddress2));
		this.kokyakuDto.setKyaAddress3(GrStr.cnvZenkaku(this.kyaAddress3));

		return Hmml01105Page.class;
	}

	/**
	 * 郵便番号から住所を設定
	 */
	public void doSetAddressByZipCode() {

		String[] address = GrStr.getaddressByZipCode(this.kyaPostNo1);
		if (address != null) {
			//都道府県
			this.kyaAddCd = this.hmCommonLogic.getAreaCode(address[0]);
			//市・区
			this.kyaAddress1 = address[1] + address[2];
		} else {
			this.kyaAddCd = null;
			this.kyaAddress1 = null;
			if (!GrStr.isBlank(this.kyaPostNo1)) {
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "hmml01106Form:kyaPostNo1", "Eapp0047");
			}
		}
	}

/*----------------------------------------------*/
/* ダイナミックバリデータ						*/
/*----------------------------------------------*/

	/**
	 * 郵便番号バリデータ
	 * @return
	 */
	public Validator getKyaPostNo1Validator(){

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

		if(this.isKsrsKyaPostNo1Required()){
			TRequiredValidator required = new TRequiredValidator();
			required.setTarget("doNext");
			required.setMessageId("Wapp5008");
			validatorChain.add(required);
		}

		return validatorChain;
	}

	/**
	 * 都道府県コードバリデータ
	 * @return
	 */
	public Validator getKyaAddCdValidator(){

		ValidatorChain validatorChain = new ValidatorChain();

		if(this.isKsrsKyaAddCdRequired()){
			TRequiredValidator required = new TRequiredValidator();
			required.setTarget("doNext");
			required.setMessageId("Wapp5009");
			validatorChain.add(required);
		}

		return validatorChain;
	}

	/**
	 * 住所1(市町村)バリデータ
	 * @return
	 */
	public Validator getKyaAddress1Validator(){

		ValidatorChain validatorChain = new ValidatorChain();

		TLengthValidator length = new TLengthValidator();
		length.setMaximum(50);
		length.setTarget("doNext");
		length.setMaximumMessageId("Wapp5011");
		validatorChain.add(length);

		if(this.isKsrsKyaAddress1Required()){
			TRequiredValidator required = new TRequiredValidator();
			required.setTarget("doNext");
			required.setMessageId("Wapp5008");
			validatorChain.add(required);
		}

		return validatorChain;
	}

	/**
	 * 住所2(区番地建物)バリデータ
	 * @return
	 */
	public Validator getKyaAddress2Validator(){

		ValidatorChain validatorChain = new ValidatorChain();

		TLengthValidator length = new TLengthValidator();
		length.setMaximum(50);
		length.setTarget("doNext");
		length.setMaximumMessageId("Wapp5011");
		validatorChain.add(length);

		if(this.isKsrsKyaAddress2Required()){
			TRequiredValidator required = new TRequiredValidator();
			required.setTarget("doNext");
			required.setMessageId("Wapp5008");
			validatorChain.add(required);
		}

		return validatorChain;
	}

	/**
	 * 住所3(予備)バリデータ
	 * @return
	 */
	public Validator getKyaAddress3Validator(){

		ValidatorChain validatorChain = new ValidatorChain();

		TLengthValidator length = new TLengthValidator();
		length.setMaximum(50);
		length.setTarget("doNext");
		length.setMaximumMessageId("Wapp5011");
		validatorChain.add(length);

		if(this.isKsrsKyaAddress3Required()){
			TRequiredValidator required = new TRequiredValidator();
			required.setTarget("doNext");
			required.setMessageId("Wapp5008");
			validatorChain.add(required);
		}

		return validatorChain;
	}

}
