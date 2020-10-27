package jp.co.groony.hm.web.hmmk.hmmk008;

import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Calendar;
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
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuSelfRegistrationSettingDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * モバイル－会員規約　ページ
 * @author kakuta
 */
public class Hmmk00803Page extends HmmkPage {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 顧客　姓
	 */
	@PageScope
	@Required(target="doNext")
	@Length(maximum=50, target="doNext")
	public String kyaNameSei;

	/**
	 * 顧客　名
	 */
	@PageScope
//	@Required(target="doNext")
//	@Length(maximum=50, target="doNext")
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
	@Length(maximum=200, target="doNext")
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
//	@DateTimeConverter(pattern="yyyy/MM/dd", target="doInsert")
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

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;

	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 会員番号（パラメータ復号化後）
	 */
	@PageScope
	public String pKaiinNo;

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
	 * 会員番号
	 */
	@SubapplicationScope
	public String kyaKaiinNo;

	/**
	 * 公開会員番号
	 */
	@SubapplicationScope
	public String kyaPublicKaiinNo;

	/**
	 * 顧客DtoList（hiddenに保存する用）
	 */
	@PageScope
	public List<KokyakuDto> kokyakuList;

	/**
	 * LiveMembers登録フラグ
	 */
	@PageScope
	public boolean liveMembersFlag;

	/**
	 * LiveMembersID
	 */
	@PageScope
	public String liveMembersId;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 店舗名カナ
	 */
	@PageScope
	public String ofKname;

	/**
	 * 顧客コード
	 */
	@PageScope
	public Integer kokyakuCd;

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/**
	 * 会社コード（パラメータ）
	 */
	@SubapplicationScope
	public String p1;

	/**
	 * オフィスコード（パラメータ）
	 */
	@SubapplicationScope
	public String p2;

	/**
	 * 会員番号（パラメータ）
	 */
	@SubapplicationScope
	public String p3;

	/**
	 * 会社コード、オフィスコード、会員番号（パラメータ）(16進)
	 */
	@SubapplicationScope
	public String p;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 会員ページ予約受付フラグ（true：有効、false：無効）
	 */
	@PageScope
	public Boolean kaiinPageReservationFlag;

	/**
	 * 会員メール登録番号
	 */
	@SubapplicationScope
	public Integer kaiinMailRegisterNo;

	/**
	 * 前画面からの引き継ぎ項目が正しいか判断するフラグ
	 */
	@SubapplicationScope
	public boolean checkTakeOverFlg;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmmk00803Logic hmmk00803Logic;

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmmk00803Page.class);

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
				clog.info( "[hmmk00803Page]暗号会社コード(p1)：" + this.p1 + "　暗号オフィスコード(p2)：" + this.p2 + "　暗号会員番号(p3)：" + this.p3);
				//p1を復号化して会社コードに設定
				this.companyCd = Integer.valueOf(this.hmmk00803Logic.decrypt(this.p1));
				//p2を復号化してオフィスコードに設定
				this.officeCd = Integer.valueOf(this.hmmk00803Logic.decrypt(this.p2));
				//p3を復号化して会員番号（パラメータ復号化後）に設定
				this.pKaiinNo = this.hmmk00803Logic.decrypt(this.p3);
				kyaKaiinNo = pKaiinNo;
				this.checkUrlFlg = false;
				clog.info( "[hmmk00803Page]復号会社コード：" + this.companyCd + "　復号オフィスコード：" + this.officeCd + "　復号会員番号：" + this.pKaiinNo);
			}catch(Exception e2){
				clog.warn( "[hmmk00803Page]復号化処理失敗　暗号会社コード(p1)：" + this.p1 + "　暗号オフィスコード(p2)：" + this.p2 + "　暗号会員番号(p3)：" + this.p3);
				//URLのパラメータを復号化できなければエラーにする
				this.checkUrlFlg = true;
				FacesMessageUtil.addInfoMessage("Eapp4081");
				return null;
			}
		}else{
			try{
				clog.info( "[hmmk00803Page]暗号パラメータ(p)：" + this.p);
				Integer[] decryptData = this.hmmk00803Logic.decryptHex(this.p);
				this.companyCd = decryptData[0];
				this.officeCd = decryptData[1];
				Integer kokyakuCd = decryptData[2];
				this.pKaiinNo = this.hmmk00803Logic.selectKaiinNoByKokyakuCd(this.companyCd, kokyakuCd);
				kyaKaiinNo = pKaiinNo;
				this.checkUrlFlg = false;
				clog.info( "[hmmk00803Page]復号会社コード：" + this.companyCd + "　復号オフィスコード：" + this.officeCd + "　復号会員番号：" + this.pKaiinNo);
			}catch(Exception e){
				clog.warn( "[hmmk00803Page]復号化処理失敗　暗号パラメータ(p)：" + this.p);
				//URLのパラメータを復号化できなければエラーにする
				this.checkUrlFlg = true;
				FacesMessageUtil.addInfoMessage("Eapp4081");
				return null;
			}
		}

		//会員番号が登録されているかチェックする
		int cnt = this.hmmk00803Logic.selectKokyakuCntByKaiinNo(this.companyCd, this.pKaiinNo);
		if(cnt == 0){
			//会員が登録されていないためエラー
			this.checkUrlFlg = true;
			FacesMessageUtil.addInfoMessage("Eapp4082");
			return null;
		}else if(cnt > 1){
			//会員番号が重複しているためエラー
			this.checkUrlFlg = true;
			FacesMessageUtil.addInfoMessage("Eapp4083");
			return null;
		}

		//顧客取得
		KokyakuDto kokyakuDto = this.hmmk00803Logic.selectKokyakuByKaiinNo(this.companyCd, this.pKaiinNo);

		this.kokyakuCd = kokyakuDto.getKokyakuCd();

		this.liveMembersFlag = !(kokyakuDto.getKyaPass() == null || "".equals(kokyakuDto.getKyaPass()));
		this.liveMembersId = this.hmmk00803Logic.getLiveMembersId(kokyakuDto.getKokyakuCd());
		OfficeDto office = this.hmmk00803Logic.getOffice(this.companyCd, this.officeCd);
		this.ofName = office.getOfName();
		this.ofKname = office.getOfKname();

		//パスワード入力済みチェック
		if(!(kokyakuDto.getKyaPass() == null || "".equals(kokyakuDto.getKyaPass()))){
			//パスワード登録済み
			this.checkUrlFlg = true;
			FacesMessageUtil.addInfoMessage("Eapp4085");
			return null;
		}

		//画面保持用リスト
		this.kokyakuList = new ArrayList<KokyakuDto>();
		this.kokyakuList.add(kokyakuDto);

		//顧客Dtoから画面情報へ展開
		this.kyaPublicKaiinNo = kokyakuDto.getKyaPublicKaiinNo();
		this.kyaNameSei = kokyakuDto.getKyaNameSei();
		this.kyaNameMei = kokyakuDto.getKyaNameMei();
		this.kyaFurigana = kokyakuDto.getKyaFurigana();
		this.kyaPass = kokyakuDto.getKyaPass();

		// 追加情報設定
		setExtendedInfo(kokyakuDto);

		this.pointActiveFlg = this.hmmk00803Logic.getPointActiveFlg(this.companyCd);

		return null;
	}

	/**
	 * 追加顧客情報設定
	 * @param kokyakuDto
	 */
	private void setExtendedInfo(KokyakuDto kokyakuDto) {
		// 性別
		this.kyaSex = kokyakuDto.getKyaSex();
		// 生年月日
		this.kyaBirthday = kokyakuDto.getKyaBirthday();
		// 電話番号
		this.kyaTel1 = kokyakuDto.getKyaTel1();
		// 携帯電話番号
		this.kyaMTel1 = kokyakuDto.getKyaMTel1();
		// 郵便番号
		this.kyaPostNo1 = kokyakuDto.getKyaPostNo1();
		// 都道府県コード
		this.kyaAddCd = kokyakuDto.getKyaAddCd();
		// 住所１
		this.kyaAddress1 = kokyakuDto.getKyaAddress1();
		// 住所２
		this.kyaAddress2 = kokyakuDto.getKyaAddress2();
		// 住所３
		this.kyaAddress3 = kokyakuDto.getKyaAddress3();

		// 性別リストの設定
		this.kyaSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);

//		// メールアドレス区分選択肢
//		this.makKbnItems = new ArrayList<FormListDto>();
//		this.makKbnItems.add(new FormListDto("PC・スマホ", HmConst.MAK_KBN_PC));
//		this.makKbnItems.add(new FormListDto("携帯", HmConst.MAK_KBN_MB));

		// 都道府県コンボボックス設定
		this.kyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);

//		// メールアドレス
//		this.kyaMailAddress = kokyakuDto.getKyaMailAddress();
//		// メールアドレス区分
//		this.makKbn = kokyakuDto.getMakKbn();

		// 生年月日処理
		this.kyaBirthdayYearItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_YEAR_CD);
		this.kyaBirthdayYearItems.add(0, new FormListDto("","0"));
		this.kyaBirthdayMonthItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);
		this.kyaBirthdayMonthItems.add(0, new FormListDto("","0"));
		this.kyaBirthdayDayItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_DAY_CD);
		this.kyaBirthdayDayItems.add(0, new FormListDto("","0"));

		Calendar calBirthday = GrDate.cnvDate2Calendar(kokyakuDto.getKyaBirthday());
		if (calBirthday != null) {
			//生年月日 年
			this.kyaBirthdayYear = calBirthday.get(Calendar.YEAR);
			//生年月日 月
			this.kyaBirthdayMonth = calBirthday.get(Calendar.MONTH) + 1;
			//生年月日 日
			this.kyaBirthdayDay = calBirthday.get(Calendar.DAY_OF_MONTH);
		}

		// 生年月日設定
		this.kyaBirthday = kokyakuDto.getKyaBirthday();

		// 顧客セルフ属性登録設定取得
		KokyakuSelfRegistrationSettingDto kokyakuSelfRegistrationSettingDto = this.hmmk00803Logic.getKokyakuSelfRegistrationSetting(kokyakuDto.getCompanyCd(), kokyakuDto.getKokyakuCd());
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
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		//会員向け会社名設定
		CompanyDto companyDto = this.hmmk00803Logic.selectCompany(this.companyCd);
		this.kaiinSyamei = companyDto.getCoKaiinSyaMei();
		this.kaiinSyaLogoImagePath = this.getCompanyLogoImagePath(companyDto);
		this.kaiinPageReservationFlag = this.hmmk00803Logic.getkaiinPageReservationFlag(this.companyCd, this.officeCd);

		return null;
	}

	/**
	 * 「同意して次へ」ボタン
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="kaiinMailRegisterNo,kaiinSyamei,kaiinSyaLogoImagePath")
	public Class doNext() {

		KaiinMailRegisterDto kmrDto = new KaiinMailRegisterDto();

		kmrDto.setKaiinMailRegisterKbn(HmConst.KAIIN_MAIL_REGISTER_KBN_EXISTING);
		kmrDto.setKyaMailAddress(null);
		kmrDto.setCompanyCd(this.companyCd);
		kmrDto.setOfficeCd(this.officeCd);
		kmrDto.setSalTermId(null);
		kmrDto.setSalesNo(null);
		kmrDto.setKyaNameSei(this.kyaNameSei);
		kmrDto.setKyaNameMei(GrStr.isBlank(this.kyaNameMei) ? "" : this.kyaNameMei);
		kmrDto.setKyaFurigana(this.kyaFurigana);
		kmrDto.setKyaPass(this.kyaPass);
		kmrDto.setKyaKaiinNo(this.kyaKaiinNo);
		kmrDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
		kmrDto.setRegDate(GrDate.getSysTimestamp());
		kmrDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
		kmrDto.setTimestamp(GrDate.getSysTimestamp());

		// 追加情報設定
		setExtendedDtoInfo(kmrDto);

		this.hmmk00803Logic.insertKaiinMailRegister(kmrDto);

		this.kaiinMailRegisterNo = this.hmmk00803Logic.getCurrvalKaiinMailRegisterNo();

		return Hmmk00802Page.class;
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
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "hmmk00803Form:kyaPostNo1", "Eapp0047");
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
