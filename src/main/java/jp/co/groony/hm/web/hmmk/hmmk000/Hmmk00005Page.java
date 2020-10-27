package jp.co.groony.hm.web.hmmk.hmmk000;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;
import javax.faces.internal.ValidatorChain;
import javax.faces.validator.Validator;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.validator.TRequiredValidator;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.converter.DateListConverter;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KaiinMailRegisterDto;
import jp.co.groony.hm.dto.KokyakuSelfRegistrationSettingDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * モバイル－会員規約　ページ
 * @author kakuta
 */
public class Hmmk00005Page extends HmmkPage {

	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * オフィスコード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 端末番号
	 */
	@PageScope
	public String termId;

	/**
	 * 会計番号
	 */
	@PageScope
	public Integer salesNo;

	/**
	 * 顧客　姓
	 */
	@PageScope
	@Required(target="doNext")
	@RegularExpression( messageId="Eapp0009",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doNext")
	public String kyaNameSei;

	/**
	 * 顧客　名
	 */
	@PageScope
//	@Required(target="doNext")
//	@Length(maximum=50, target="doNext")
//	@RegularExpression( messageId="Eapp0009",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doNext")
	public String kyaNameMei;
	/**
	 * 顧客　名必須フラグ
	 */
	@SubapplicationScope
	public boolean kyaNameMeiRequired;

	/**
	 * 顧客フリガナ
	 */
	@PageScope
	@Required(target="doNext")
	@RegularExpression( messageId="Eapp0014",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA, target="doNext")
	public String kyaFurigana;

	/**
	 * 客のパスワード
	 */
	@PageScope
	@Required(target="doNext")
	@Length(maximum=30, target="doNext")
	@RegularExpression( messageId="Eapp0006",pattern = HmConst.PATTERN_HNKAKU_EISUJI, target="doNext")
	public String kyaPass;

	/**
	 * 性別リスト
	 */
	@PageScope
	public List<FormListDto> kyaSexItems;
	/**
	 * 性別
	 */
	@PageScope
	public String kyaSex;
	/**
	 * 性別必須フラグ
	 */
	@SubapplicationScope
	public boolean kyaSexRequired;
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
	 */
	@PageScope
//		@DateTimeConverter(pattern="yyyy/MM/dd", target="doInsert")
	@DateListConverter(yearId="kyaBirthdayYear", monthId="kyaBirthdayMonth", dayId="kyaBirthdayDay", pattern="yyyy年MM月dd日", objectMessageId="Wapp5014")
	public Date kyaBirthday;
	/**
	 * 生年月日フラグ
	 */
	@SubapplicationScope
	public boolean kyaBirthdayRequired;
	/**
	 * 電話番号
	 */
	@PageScope
	public String kyaTel1;
	/**
	 * 電話番号フラグ
	 */
	@SubapplicationScope
	public boolean kyaTel1Required;
	/**
	 * 携帯電話番号
	 */
	@PageScope
	public String kyaMTel1;
	/**
	 * 携帯電話番号フラグ
	 */
	@SubapplicationScope
	public boolean kyaMTel1Required;
	/**
	 * 郵便番号
	 */
	@PageScope
	public String kyaPostNo1;
	/**
	 * 郵便番号必須フラグ
	 */
	@SubapplicationScope
	public boolean kyaPostNo1Required;
	/**
	 * 都道府県リスト
	 */
	@PageScope
	public List<FormListDto> kyaAddCdItems;
	/**
	 * 都道府県
	 */
	@PageScope
	public String kyaAddCd;
	/**
	 * 都道府県必須フラグ
	 */
	@SubapplicationScope
	public boolean kyaAddCdRequired;
	/**
	 * 住所1(市町村)
	 */
	@PageScope
	public String kyaAddress1;
	/**
	 * 住所1(市町村)必須フラグ
	 */
	@SubapplicationScope
	public boolean kyaAddress1Required;
	/**
	 * 住所2(区番地建物)
	 */
	@PageScope
	public String kyaAddress2;
	/**
	 * 住所2(区番地建物)必須フラグ
	 */
	@SubapplicationScope
	public boolean kyaAddress2Required;
	/**
	 * 住所3(予備)
	 */
	@PageScope
	public String kyaAddress3;
	/**
	 * 住所3(予備)必須フラグ
	 */
	@SubapplicationScope
	public boolean kyaAddress3Required;

//	/**
//	 * メールアドレス区分リスト
//	 */
//	@PageScope
//	public List<FormListDto> makKbnItems;
//
//	/**
//	 * メールアドレス
//	 * バリデータはダイナミックバリデータで設定する
//	 */
//	@PageScope
//	public String kyaMailAddress;
//
//	/**
//	 * メールアドレス区分
//	 * バリデータはダイナミックバリデータで設定する
//	 */
//	@PageScope
//	@Required(target="doNext")
//	public String makKbn;

	/**
	 * 店名
	 */
	@SubapplicationScope
	public String kaiinSyamei;

	/**
	 * 会社のロゴ画像のパス
	 */
	@SubapplicationScope
	public String kaiinSyaLogoImagePath;

	/**
	 * URLが正しいか判断するフラグ
	 */
	@PageScope
	public boolean checkUrlFlg;

	/**
	 * 登録したことがあるかどうか
	 */
	@PageScope
	public boolean checkInsFlg;

	/**
	 * 暗号化パラメータ
	 */
	@SubapplicationScope
	public String p1;

	/**
	 * 暗号化パラメータ(16進)
	 */
	@SubapplicationScope
	public String p;

	/**
	 * 会員メール登録番号
	 */
	@SubapplicationScope
	public Integer kaiinMailRegisterNo;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 会員ページ予約受付フラグ（true：有効、false：無効）
	 */
	@PageScope
	public Boolean kaiinPageReservationFlag;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmk00005Logic hmmk00005Logic;

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmmk00005Page.class);

	/**
	 * 初期処理
	 * @return
	 * @throws IOException
	 * @throws Exception
	 */
	public Class initialize() throws IOException {

		if (this.isUrlRedirect()) {
			this.replaceUrlRedirect();
			return null;
		}

		if(this.p == null){
			try{
				clog.info( "[hmmk00005Page]暗号パラメータ(p1)：" + this.p1);
				//暗号化対応
				String strCode[] = this.hmmk00005Logic.decrypt(this.p1).split("-");
				this.companyCd = Integer.valueOf(strCode[0]);
				this.officeCd = Integer.valueOf(strCode[1]);
				this.termId = strCode[2];
				this.salesNo = Integer.valueOf(strCode[3]);
				clog.info( "[hmmk00005Page]復号会社コード：" + this.companyCd + "　復号オフィスコード：" + this.officeCd + "　復号端末ID：" + this.termId + "　復号会計番号：" + this.salesNo);
			}catch(Exception e2){
				clog.warn( "[hmmk00005Page]復号化処理失敗　暗号パラメータ(p1)：" + this.p1);
				this.checkUrlFlg=true;
				FacesMessageUtil.addInfoMessage("Eapp4001");
				return null;
			}
		}else{
			try{
				clog.info( "[hmmk00005Page]暗号パラメータ(p)：" + this.p);
				Integer[] decryptData = this.hmmk00005Logic.decryptHex(this.p);
				this.companyCd = decryptData[0];
				this.officeCd = decryptData[1];
				this.termId = decryptData[2].toString();
				this.salesNo = decryptData[3];
				clog.info( "[hmmk00005Page]復号会社コード：" + this.companyCd + "　復号オフィスコード：" + this.officeCd + "　復号端末ID：" + this.termId + "　復号会計番号：" + this.salesNo);
			}catch(Exception e){
				clog.warn( "[hmmk00005Page]復号化処理失敗　暗号パラメータ(p)：" + this.p);
				this.checkUrlFlg=true;
				FacesMessageUtil.addInfoMessage("Eapp4001");
				return null;
			}
		}

		if(this.salesNo != null){
			int pointAddCnt = this.hmmk00005Logic.getPointAddCnt(this.companyCd, this.officeCd, this.termId, this.salesNo);
			if(pointAddCnt > 0){
				this.checkUrlFlg=true;
				FacesMessageUtil.addInfoMessage("Eapp4002");
				return null;
			}
		}

		if(this.companyCd==null || this.officeCd==null || this.termId==null){
			this.checkUrlFlg=true;
			FacesMessageUtil.addInfoMessage("Eapp4001");
			return null;
		}

		//会員向け会社名設定
		CompanyDto companyDto = this.hmmk00005Logic.selectCompany(this.companyCd);
		this.kaiinSyamei = companyDto.getCoKaiinSyaMei();
		this.kaiinSyaLogoImagePath = this.getCompanyLogoImagePath(companyDto);

		// 追加情報設定
		setExtendedInfo();

		this.pointActiveFlg = this.hmmk00005Logic.getPointActiveFlg(this.companyCd);

		return null;
	}

	/**
	 * 追加顧客情報設定
	 */
	private void setExtendedInfo() {
		// 性別リストの設定
		this.kyaSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);

//		// メールアドレス区分選択肢
//		this.makKbnItems = new ArrayList<FormListDto>();
//		this.makKbnItems.add(new FormListDto("PC・スマホ", HmConst.MAK_KBN_PC));
//		this.makKbnItems.add(new FormListDto("携帯", HmConst.MAK_KBN_MB));

		// 都道府県コンボボックス設定
		this.kyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);

		// 生年月日処理
		this.kyaBirthdayYearItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_YEAR_CD);
		this.kyaBirthdayYearItems.add(0, new FormListDto("","0"));
		this.kyaBirthdayMonthItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);
		this.kyaBirthdayMonthItems.add(0, new FormListDto("","0"));
		this.kyaBirthdayDayItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_DAY_CD);
		this.kyaBirthdayDayItems.add(0, new FormListDto("","0"));

		// 顧客セルフ属性登録設定取得
		KokyakuSelfRegistrationSettingDto kokyakuSelfRegistrationSettingDto = this.hmmk00005Logic.getKokyakuSelfRegistrationSetting(this.companyCd, this.officeCd);
		if (null != kokyakuSelfRegistrationSettingDto) {
			this.kyaNameMeiRequired = kokyakuSelfRegistrationSettingDto.isKsrsKyaNameMeiRequired();
			this.kyaSexRequired = kokyakuSelfRegistrationSettingDto.isKsrsKyaSexRequired();
			this.kyaBirthdayRequired = kokyakuSelfRegistrationSettingDto.isKsrsKyaBirthdayRequired();
			this.kyaTel1Required = kokyakuSelfRegistrationSettingDto.isKsrsKyaTel1Required();
			this.kyaMTel1Required = kokyakuSelfRegistrationSettingDto.isKsrsKyaMTel1Required();
			this.kyaPostNo1Required = kokyakuSelfRegistrationSettingDto.isKsrsKyaPostNo1Required();
			this.kyaAddCdRequired = kokyakuSelfRegistrationSettingDto.isKsrsKyaAddCdRequired();
			this.kyaAddress1Required = kokyakuSelfRegistrationSettingDto.isKsrsKyaAddress1Required();
			this.kyaAddress2Required = kokyakuSelfRegistrationSettingDto.isKsrsKyaAddress2Required();
//			this.kyaAddress3Required = kokyakuSelfRegistrationSettingDto.isKsrsKyaAddress3Required();
		}
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		this.kaiinPageReservationFlag = this.hmmk00005Logic.getkaiinPageReservationFlag(this.companyCd, this.officeCd);

		return null;
	}

	/**
	 * 「同意して次へ」ボタン
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="kaiinMailRegisterNo,kaiinSyamei,kaiinSyaLogoImagePath")
	public Class doNext() {

		KaiinMailRegisterDto kmrDto = new KaiinMailRegisterDto();

		kmrDto.setKaiinMailRegisterKbn(HmConst.KAIIN_MAIL_REGISTER_KBN_NEW);
		kmrDto.setKyaMailAddress(null);
		kmrDto.setCompanyCd(this.companyCd);
		kmrDto.setOfficeCd(this.officeCd);
		kmrDto.setSalTermId(this.termId);
		kmrDto.setSalesNo(this.salesNo);
		kmrDto.setKyaNameSei(this.kyaNameSei);
		kmrDto.setKyaNameMei(GrStr.isBlank(this.kyaNameMei) ? "" : this.kyaNameMei);
		kmrDto.setKyaFurigana(this.kyaFurigana);
		kmrDto.setKyaPass(this.kyaPass);
		kmrDto.setKyaKaiinNo(null);
		kmrDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
		kmrDto.setRegDate(GrDate.getSysTimestamp());
		kmrDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
		kmrDto.setTimestamp(GrDate.getSysTimestamp());

		// 追加情報設定
		setExtendedDtoInfo(kmrDto);

		this.hmmk00005Logic.insertKaiinMailRegister(kmrDto);

		this.kaiinMailRegisterNo = this.hmmk00005Logic.getCurrvalKaiinMailRegisterNo();

		return Hmmk00001Page.class;
	}

	/**
	 * @param kmrDto
	 */
	private void setExtendedDtoInfo(KaiinMailRegisterDto kmrDto) {
		// 性別
		kmrDto.setKyaSex(this.kyaSex);
		// 生年月日
		kmrDto.setKyaBirthday(this.kyaBirthday);
		// 電話番号
		kmrDto.setKyaTel1(this.kyaTel1);
		// 携帯電話番号
		kmrDto.setKyaMTel1(this.kyaMTel1);
		// 郵便番号
		kmrDto.setKyaPostNo1(this.kyaPostNo1);
		// 都道府県
		kmrDto.setKyaAddCd(this.kyaAddCd);
		// 住所１
		kmrDto.setKyaAddress1(this.kyaAddress1);
		// 住所２
		kmrDto.setKyaAddress2(this.kyaAddress2);
		// 住所３
		kmrDto.setKyaAddress3(this.kyaAddress3);
//		// メールアドレス
//		kmrDto.setKyaMailAddress(this.kyaMailAddress);
//		// メールアドレス区分
//		kmrDto.setMakKbn(this.makKbn);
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
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "hmmk00005Form:kyaPostNo1", "Eapp0047");
			}
		}
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 会社のロゴ画像
	 * @return
	 */
	public String getkaiinSyaLogoImageSrc()throws IOException{
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk009/hmmk00900.html?dataPath=" + this.kaiinSyaLogoImagePath + "&newwindow=true";
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * 会社のロゴ画像表示可否
	 * @return
	 */
	public boolean isKaiinSyaLogoImageDisp(){
		return !GrStr.isBlank(this.kaiinSyaLogoImagePath);
	}

/*----------------------------------------------*/
/* ダイナミックバリデータ						*/
/*----------------------------------------------*/

	/**
	 * 性別のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaSexValidator() {
		if (!this.kyaSexRequired) {
			return getNotRequiredStringValidator("doNext", 1, HmConst.PATTERN_HNKAKU_SUJI, "Eapp6037");
		}
		return getRequiredStringValidator("doNext", 1, HmConst.PATTERN_HNKAKU_SUJI, "Eapp6037");
	}

	/**
	 * 氏名（名）のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaNameMeiValidator() {
		if (!this.kyaNameMeiRequired) {
			return getNotRequiredStringValidator("doNext", 50, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp6030");
		}
		return getRequiredStringValidator("doNext", 50, HmConst.PATTERN_ZENKAKU_ALL_SPACE, "Eapp6030");
    }

	/**
	 * 生年月日のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaBirthdayValidator() {
		ValidatorChain validatorChain = new ValidatorChain();

		if(!this.kyaBirthdayRequired){
			return null;
		}

		TRequiredValidator required = new TRequiredValidator();
		required.setTarget("doNext");
//		required.setMessageId("Wapp5008");
		validatorChain.add(required);

		return validatorChain;

    }

	/**
	 * 電話番号1のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaTel1Validator() {
		if (!this.kyaTel1Required) {
			return getNotRequiredStringValidator("doNext", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp0007");
		}
		return getRequiredStringValidator("doNext", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp0007");
    }

	/**
	 * 携帯電話番号のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaMTel1Validator() {
		if (!this.kyaMTel1Required) {
			return getNotRequiredStringValidator("doNext", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp0008");
		}
		return getRequiredStringValidator("doNext", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp0008");
    }

	/**
	 * 郵便番号1のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaPostNo1Validator() {
		if (!this.kyaPostNo1Required) {
			return getNotRequiredStringValidator("doNext", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp0020");
		}
		return getRequiredStringValidator("doNext", 30, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, "Eapp0020");
	}

	/**
	 * 都道府県のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaAddCdValidator() {
		if (!this.kyaAddCdRequired) {
			return getNotRequiredStringValidator("doNext", 0, null, null);
		}
		return getRequiredStringValidator("doNext", 0, null, null);
	}
	/**
	 * 住所1のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaAddress1Validator() {
		if (!this.kyaAddress1Required) {
			return getNotRequiredStringValidator("doNext", 50, null, "Eapp0010");
		}
		return getRequiredStringValidator("doNext", 50, null, "Eapp0010");
    }

	/**
	 * 住所2のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaAddress2Validator() {
		if (!this.kyaAddress2Required) {
			return getNotRequiredStringValidator("doNext", 50, null, "Eapp0010");
		}
		return getRequiredStringValidator("doNext", 50, null, "Eapp0010");
    }

	/**
	 * 住所3のバリデータ
	 *
	 * @return
	 */
	public Validator getKyaAddress3Validator() {
		if (!this.kyaAddress3Required) {
			return getNotRequiredStringValidator("doNext", 50, null, "Eapp0010");
		}
		return getRequiredStringValidator("doNext", 50, null, "Eapp0010");
    }

//	/**
//	 * メールアドレスバリデータ
//	 * @return
//	 */
//	public Validator getKyaMailAddressValidator(){
//
//		ValidatorChain validatorChain = new ValidatorChain();
//
//		EmailValidator email = new EmailValidator();
//		email.setPattern(HmConst.EMAIL_VALIDATOR_PATTERN);
//		email.setTarget("doNext");
//		email.setMessageId("Wapp5015");
//		validatorChain.add(email);
//
//		return validatorChain;
//	}
}
