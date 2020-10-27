/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk001;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 会員ページ 初回ログイン ページ
 *
 * @author shirokawa
 *
 */
public class Hmmk00102Page extends HmmkPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 社名
	 */
	@SubapplicationScope
	public String syaMei;

	/**
	 * 会社のロゴ画像のパス
	 */
	public String syaLogoImagePath;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 住所（表示）
	 */
	@SubapplicationScope
	public String ofAddressDisp;

	/**
	 * 電話番号
	 */
	@SubapplicationScope
	public String ofTel1;

	/**
	 * 会員番号
	 */
	@PageScope
	public String kyaKaiinNo;

	/**
	 * 公開会員番号
	 */
	@PageScope
	public String kyaPublicKaiinNo;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 性別
	 */
	@PageScope
	@Required(target="doUpdate")
	public String kyaSex;

	/**
	 * 生年月日 年
	 */
	@PageScope
	@Required(target="doUpdate")
	public Integer kyaBirthdayYear;

	/**
	 * 生年月日 月
	 */
	@PageScope
	@Required(target="doUpdate")
	public Integer kyaBirthdayMonth;

	/**
	 * 生年月日 日
	 */
	@PageScope
	@Required(target="doUpdate")
	public Integer kyaBirthdayDay;

	/**
	 * 生年月日
	 */
	@PageScope
	public String kyaBirthday;

	/**
	 * 電話番号1
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String kyaTel1;

	/**
	 * 携帯番号1
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0008",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String kyaMTel1;

	/**
	 * 性別リスト
	 */
	@PageScope
	public List<FormListDto> kyaSexItems;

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
/* 画面保持項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ログアウトフラグ
	 */
	public boolean logoutFlag = false;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmk00102Logic hmmk00102Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 *
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		if (request.getRequestURL().indexOf(hmProp.rPropStr(HmConst.HM_WEBAPP_ROOT_PROPKEY_HTTPS)) == -1) {
			this.replaceUrlRedirect();
			return null;
		}

		if (this.logoutFlag) return this.doHmmk00100();

		//性別リストの設定
		if(null == this.kyaSexItems) this.kyaSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);

		this.kokyakuLoginDto = this.hmmk00102Logic.getKokyakuData(this.kokyakuLoginDto.getKokyakuCd());

		this.kyaBirthdayYearItems = this.hmmk00102Logic.getYearFormList();
		this.kyaBirthdayYearItems.add(0, new FormListDto("","0"));
		this.kyaBirthdayMonthItems = this.hmmk00102Logic.getMonthFormList();
		this.kyaBirthdayMonthItems.add(0, new FormListDto("","0"));
		this.kyaBirthdayDayItems = this.hmmk00102Logic.getDayFormList();
		this.kyaBirthdayDayItems.add(0, new FormListDto("","0"));

		this.kyaKaiinNo = this.kokyakuLoginDto.getKyaKaiinNo();
		this.kyaPublicKaiinNo = this.kokyakuLoginDto.getKyaPublicKaiinNo();
		this.kyaTel1 = this.kokyakuLoginDto.getKyaTel1();
		this.kyaMTel1 = this.kokyakuLoginDto.getKyaMTel1();
		this.kyaSex = this.kokyakuLoginDto.getKyaSex();

		Calendar calBirthday = GrDate.cnvDate2Calendar(this.kokyakuLoginDto.getKyaBirthday());
		if (calBirthday != null) {
			//生年月日 年
			this.kyaBirthdayYear = calBirthday.get(Calendar.YEAR);
			//生年月日 月
			this.kyaBirthdayMonth = calBirthday.get(Calendar.MONTH) + 1;
			//生年月日 日
			this.kyaBirthdayDay = calBirthday.get(Calendar.DAY_OF_MONTH);
		} else {
			//生年月日 年
			this.kyaBirthdayYear = this.hmCommonLogic.getIntegerParam(null, null, "list.defalt.year");
		}

		return null;
	}

	/**
	 *
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		if (this.replaceUrlRedirectFlg) return null;

		this.logoutFlag = false;

		this.createIco(this.request);

		CompanyDto companyDto = this.hmmk00102Logic.companyDao.selectById(this.kokyakuLoginDto.getCompanyCd());
		this.syaMei = companyDto.getCoKaiinSyaMei();

		this.syaLogoImagePath = this.getCompanyLogoImagePath(companyDto);

		if (this.kokyakuLoginDto.getCompanyCd() != null && this.kokyakuLoginDto.getKyaMyTenpo() != null) {

			OfficeDto officeDto = this.hmmk00102Logic.officeDao.selectByCompanyCdOfficeCd(this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKyaMyTenpo());

			this.ofName = officeDto.getOfName();

			this.ofAddressDisp =
				GrStr.nullChanged(this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), "") +
				GrStr.nullChanged(officeDto.getOfAddress1(), "") +
				GrStr.nullChanged(officeDto.getOfAddress2(), "") +
				GrStr.nullChanged(officeDto.getOfAddress3(), "");

			this.ofTel1 = officeDto.getOfTel1();
		}

		this.addUrlParam();

		return null;
	}

	/**
	 * 変更
	 * @return
	 * @throws UnsupportedEncodingException
	 */
	public Class doUpdate() throws UnsupportedEncodingException{

		//生年月日入力チェック
		if(this.kyaBirthdayYear == 0 || this.kyaBirthdayMonth == 0 || this.kyaBirthdayDay == 0){
			FacesMessageUtil.addInfoComponentMessage(FacesContext.getCurrentInstance(),"hmmk00102Form:kyaBirthdayYear","Wapp4013");
			return null;
		}
		//生年月日整合性チェック
		String kyaBirthday = this.kyaBirthdayYear.toString() + "/" + this.kyaBirthdayMonth.toString() + "/" + this.kyaBirthdayDay.toString();
		if(!GrDate.isParseDate(kyaBirthday, HmConst.FORMAT_YYYYMMDD)){
			String[] args = {kyaBirthday};
			FacesMessageUtil.addInfoComponentMessage(FacesContext.getCurrentInstance(), "hmmk00102Form:kyaBirthdayYear", "Wapp4014", args);
			return null;
		}

		//電話番号か携帯電話番号のどちらかを必ず入力してください。
		if (GrStr.isBlank(this.kyaTel1) && GrStr.isBlank(this.kyaMTel1)) {
			throw new SRuntimeException("Wapp5018");
		}

		return this.hmmk00102Logic.updKokyaku(this);
	}

	/**
	 * ログアウト
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="sessionCompanyCd,sessionKokyakuCd")
	public Class doHmmk00100(){

		this.sessionCompanyCd = this.kokyakuLoginDto.getCompanyCd();
		this.sessionKokyakuCd = this.kokyakuLoginDto.getKokyakuCd();
		this.kokyakuLoginDto = null;

		this.session.setAttribute( "LOGOUT_STATUS", true );

		return Hmmk00100Page.class;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * 会社のロゴ画像表示可否
	 * @return
	 */
	public boolean isSyaLogoImageDisp(){
		return !GrStr.isBlank(this.syaLogoImagePath);
	}

	/**
	 * 店名表示可否
	 * @return
	 */
	public boolean isOfNameNotBlank(){
		return !GrStr.isBlank(this.ofName);
	}

	/**
	 * 住所表示可否
	 * @return
	 */
	public boolean isOfAddressDispNotBlank(){
		return !GrStr.isBlank(this.ofAddressDisp);
	}

	/**
	 * 電話番号表示可否
	 * @return
	 */
	public boolean isOfTel1NotBlank(){
		return !GrStr.isBlank(this.ofTel1);
	}

	/**
	 * 客の名前
	 * @return
	 */
	public String getKyaName(){
		return this.kokyakuLoginDto.getKyaName();
	}

	/**
	 * 客の会員番号
	 * @return
	 */
	public String getKyaKaiinNo(){
		return this.kokyakuLoginDto.getKyaKaiinNo();
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 会社のロゴ画像
	 * @return
	 */
	public String getsyaLogoImageSrc()throws IOException{
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk009/hmmk00900.html?dataPath=" + this.syaLogoImagePath + "&newwindow=true";
	}

	/**
	 * 電話で予約するリンク
	 * @return
	 */
	public String getSendTell1Href()throws IOException {
		// リンク先ページID
		return "tel:" + ((this.ofTel1 != null) ? this.ofTel1.replace("-", "") : "");
	}
}
