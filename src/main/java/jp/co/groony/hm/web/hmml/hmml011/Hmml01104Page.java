package jp.co.groony.hm.web.hmml.hmml011;

import java.sql.Date;
import java.util.Calendar;
import java.util.List;

import javax.faces.internal.ValidatorChain;
import javax.faces.validator.Validator;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.converter.DateListConverter;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.validator.TRequiredValidator;

/**
 * セルフ属性登録 顧客生年月日編集
 * @author shirokawa
 */
public class Hmml01104Page extends Hmml011Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 生年月日 年リスト
	 */
	@PageScope
	public List<FormListDto> kyaBirthdayYearItems;

	/**
	 * 生年月日 月リスト
	 */
	@PageScope
	public List<FormListDto> kyaBirthdayMonthItems;

	/**
	 * 生年月日 日リスト
	 */
	@PageScope
	public List<FormListDto> kyaBirthdayDayItems;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 生年月日 年
	 */
	@Required
	@PageScope
	public Integer kyaBirthdayYear;

	/**
	 * 生年月日 月
	 */
	@Required
	@PageScope
	public Integer kyaBirthdayMonth;

	/**
	 * 生年月日 日
	 */
	@Required
	@PageScope
	public Integer kyaBirthdayDay;

	/**
	 * 生年月日
	 * バリデータはダイナミックバリデータで設定する
	 */
	@PageScope
	@DateListConverter(yearId="kyaBirthdayYear", monthId="kyaBirthdayMonth", dayId="kyaBirthdayDay", pattern="yyyy年MM月dd日", objectMessageId="Wapp5014")
	public Date kyaBirthday;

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
	public transient Hmml01104Logic hmml01104Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public Class<?> initialize() {

		if(this.kokyakuSelfRegistrationSettingDto == null){
			this.kokyakuSelfRegistrationSettingDto = this.hmml01104Logic.getKokyakuSelfRegistrationSetting(this.kokyakuDto.getCompanyCd(), this.officeCd);
		}

		this.kyaBirthdayYearItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_YEAR_CD);
		this.kyaBirthdayYearItems.add(0, new FormListDto("","0"));
		this.kyaBirthdayMonthItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);
		this.kyaBirthdayMonthItems.add(0, new FormListDto("","0"));
		this.kyaBirthdayDayItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_DAY_CD);
		this.kyaBirthdayDayItems.add(0, new FormListDto("","0"));

		Calendar calBirthday = GrDate.cnvDate2Calendar(this.kokyakuDto.getKyaBirthday());
		if (calBirthday != null) {
			//生年月日 年
			this.kyaBirthdayYear = calBirthday.get(Calendar.YEAR);
			//生年月日 月
			this.kyaBirthdayMonth = calBirthday.get(Calendar.MONTH) + 1;
			//生年月日 日
			this.kyaBirthdayDay = calBirthday.get(Calendar.DAY_OF_MONTH);
		}

		this.kyaBirthday = this.kokyakuDto.getKyaBirthday();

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

		this.kokyakuDto.setKyaBirthday(this.kyaBirthday);

		return Hmml01105Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack(){

		this.kokyakuDto.setKyaBirthday(this.kyaBirthday);

		return Hmml01103Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックバリデータ						*/
/*----------------------------------------------*/

	/**
	 * 生年月日バリデータ
	 * @return
	 */
	public Validator getKyaBirthdayValidator(){

		ValidatorChain validatorChain = new ValidatorChain();

		if(this.isKsrsKyaBirthdayRequired()){
			TRequiredValidator required = new TRequiredValidator();
			required.setTarget("doNext");
			required.setMessageId("Wapp5008");
			validatorChain.add(required);
		}

		return validatorChain;
	}

}
