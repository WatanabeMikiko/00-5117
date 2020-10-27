package jp.co.groony.hm.web.hmml.hmml011;

import java.util.ArrayList;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;
import javax.faces.internal.ValidatorChain;
import javax.faces.validator.Validator;
import javax.faces.validator.ValidatorException;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.validator.EmailValidator;
import org.seasar.teeda.extension.validator.TRequiredValidator;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrStr;

/**
 * セルフ属性登録 顧客メールアドレス編集
 * @author shirokawa
 */
public class Hmml01107Page extends Hmml011Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * メールアドレス区分リスト
	 */
	@PageScope
	public List<FormListDto> makKbnItems;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * メールアドレス
	 * バリデータはダイナミックバリデータで設定する
	 */
	@PageScope
	public String kyaMailAddress;

	/**
	 * メールアドレス区分
	 * バリデータはダイナミックバリデータで設定する
	 */
	@PageScope
	public String makKbn;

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
	public transient Hmml01107Logic hmml01107Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public Class<?> initialize() {

		this.makKbnItems = new ArrayList<FormListDto>();
		this.makKbnItems.add(new FormListDto("PC・スマホ", HmConst.MAK_KBN_PC));
		this.makKbnItems.add(new FormListDto("携帯", HmConst.MAK_KBN_MB));

		this.kyaMailAddress = this.kokyakuDto.getKyaMailAddress();
		this.makKbn = this.kokyakuDto.getMakKbn();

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

		this.kokyakuDto.setKyaMailAddress(this.kyaMailAddress);
		this.kokyakuDto.setMakKbn(this.makKbn);

		if(!GrStr.isBlank(this.kokyakuDto.getKyaMailAddress())
				&& this.hmml01107Logic.isExistsKyaMailAddress(this.kokyakuDto.getCompanyCd(), this.kokyakuDto.getKyaMailAddress(), this.kokyakuDto.getKokyakuCd())){
			FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "hmml01107Form:kyaMailAddress", "Wapp5016");
			return null;
		}

		return Hmml01108Page.class;
	}

	/**
	 * 登録内容確認
	 * @return
	 */
	public Class<?> doConfirm(){

		this.kokyakuDto.setKyaMailAddress(this.kyaMailAddress);
		this.kokyakuDto.setMakKbn(this.makKbn);

		if(!GrStr.isBlank(this.kokyakuDto.getKyaMailAddress())
				&& this.hmml01107Logic.isExistsKyaMailAddress(this.kokyakuDto.getCompanyCd(), this.kokyakuDto.getKyaMailAddress(), this.kokyakuDto.getKokyakuCd())){
			FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "hmml01107Form:kyaMailAddress", "Wapp5016");
			return null;
		}

		return Hmml01109Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack(){

		this.kokyakuDto.setKyaMailAddress(this.kyaMailAddress);
		this.kokyakuDto.setMakKbn(this.makKbn);

		return Hmml01106Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックバリデータ						*/
/*----------------------------------------------*/

	/**
	 * メールアドレスバリデータ
	 * @return
	 */
	public Validator getKyaMailAddressValidator(){

		ValidatorChain validatorChain = new ValidatorChain();

		EmailValidator email = new EmailValidator();
		email.setPattern(HmConst.EMAIL_VALIDATOR_PATTERN);
		email.setTarget("doNext,doConfirm");
		email.setMessageId("Wapp5015");
		validatorChain.add(email);

		if(this.liveMembersFlag){
			TRequiredValidator required = new TRequiredValidator();
			required.setTarget("doNext,doConfirm");
			required.setMessageId("Wapp5008");
			validatorChain.add(required);
		}

		return validatorChain;
	}

	/**
	 * メールアドレス区分バリデータ
	 * @return
	 */
	public Validator getMakKbnValidator(){

		ValidatorChain validatorChain = new ValidatorChain();

		TRequiredValidator required;
		if(this.liveMembersFlag){
			//LiveMembers登録する時、常に必須。
			required = new TRequiredValidator();
		}else{
			//LiveMembers登録しない時、メールアドレスが入力されているときだけ必須。
			required = new TRequiredValidator(){
				@Override
				public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {
					//メールアドレスの値を取り出す
					UIInput kyaMailAddressUii = (UIInput)component.findComponent("kyaMailAddress");
					String kyaMailAddress = null;
					if(kyaMailAddressUii.getValue() != null){
						kyaMailAddress = kyaMailAddressUii.getValue().toString();
					}
					//メールアドレスに何か入っているときだけバリデーションを行う
					if(!GrStr.isBlank(kyaMailAddress)){
						super.validate(context, component, value);
					}
				}
			};
		}
		required.setTarget("doNext,doConfirm");
		required.setMessageId("Wapp5009");
		validatorChain.add(required);

		return validatorChain;

	}

}
