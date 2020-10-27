package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 自動送信メール内容 編集
 *
 */
public class Hmma090I2Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	public transient HmCommonLogic hmCommonLogic;

	public transient ReservationTextManagementDao reservationTextManagementDao;
	public class Hmma090I2LogicVo {
		public String preViewPcBodyText;
		public String preViewMobileBodyText;
	}

	public Hmma090I2LogicVo preViewTemplate(Integer companyCd, OfficeDto officeDto,
			KokyakuDto kokyakuDto, ReservationDto reservationDto,
			List<ReservationDetailsDto> reservationDetailsList,
			List<SalesCourseTicketsDetailsDto> courseItem) {

		// メールテンプレートを取得
		MailTemplateVo mailTemplate = getMailTemplateOfPc(companyCd);

		// 予約している対象店舗の会社コードと店舗コードでメール置き換え用データを取得して置き換える
		ReservationTextManagementDto reservationTextManagementDto = reservationTextManagementDao
				.selectById(officeDto.getCompanyCd(), officeDto.getOfficeCd());
		if(reservationTextManagementDto == null) reservationTextManagementDto = new ReservationTextManagementDto();
		String reservationCompleteMailTextForCustomer = reservationTextManagementDto.getReservationCompleteMailTextForCustomer();
		String reservationCompleteMailTextForStaff = reservationTextManagementDto.getReservationCompleteMailTextForStaff();

		//メールに表示する店舗名 1:店舗名のみ、2:会社名 店舗名、3:会社名のみ
		int mailTenpoNameKbn = 1;
		if (reservationTextManagementDto != null && reservationTextManagementDto.getMailTenpoNameKbn() != null) {
			mailTenpoNameKbn = reservationTextManagementDto.getMailTenpoNameKbn();
		}

		String coKaiinSyaMei = GrStr.nullChanged(this.getKaiinSyaMei(officeDto.getCompanyCd()), "");
		String ofName = GrStr.nullChanged(officeDto.getOfName(), "");
		String shopName = ofName;
		switch (mailTenpoNameKbn) {
		//店舗名のみ
		case 1:
			break;
		//会社名 店舗名
		case 2:
			shopName = coKaiinSyaMei + " " + ofName;
			break;
		//会社名のみ
		case 3:
			shopName = coKaiinSyaMei;
			break;
		}

		// PC用メールテンプレートのプレースホルダーに値を設定
		MailReplace replacePc = new MailReplace(mailTemplate.getPc())
			.setKeyValue("{shopName}", shopName)
			//.setKeyValue("{coKaiinSyaMei}", getKaiinSyaMei(officeDto.getCompanyCd()))							//会員向け社名
			//.setKeyValue("{ofName}", officeDto.getOfName())														//店舗名
			.setKeyValue("{ofTel1}", officeDto.getOfTel1())														//電話番号
			.setKeyValue("{ofAddName}", getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()))				//都道府県名
			.setKeyValue("{ofAddress1}", officeDto.getOfAddress1())												//住所1
			.setKeyValue("{ofAddress2}", officeDto.getOfAddress2())												//住所2
			.setKeyValue("{ofAddress3}", officeDto.getOfAddress3())												//住所3
			.setKeyValue("{topPageUrl}", getTopPageUrl(officeDto.getCompanyCd(), officeDto.getOfficeCd()))		//PC Live Members トップページ
			.setKeyValue("{kyaName}", kokyakuDto.getKyaName())													//お客様のお名前
			.setKeyValue("{kaiinNo}", kokyakuDto.getKyaPublicKaiinNo())											//会員番号
			.setKeyValue("{reservationDate}", GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/M/d"))			//ご予約日
			.setKeyValue("{reservationStartTime}", GrDate.timestampToStr(reservationDto.getReservationStartTime(), "H:mm"))		//ご予約の時間(開始)
			.setKeyValue("{reservationEndTime}", GrDate.timestampToStr(reservationDto.getReservationEndTime(), "H:mm"))			//ご予約の時間(終了)
			.setKeyValue("{tantouName}", nullChangedTantouName(reservationDto.getTantouName(), HmConst.NONE_STAFF_NAME))		//担当
			.setKeyValue("{serviceList}", createServiceListOfMail(reservationDetailsList, courseItem))							//ご予約内容
			.setKeyValue("{kyaNameSei}", reservationCompleteMailTextForCustomer)								//予約完了メール(PC)テキスト編集
			.setKeyValue("{serviceBikou}", "")																	//ご要望
			.build();

		// Mobile用メールテンプレートのプレースホルダーに値を設定
		MailReplace replaceMobile = new MailReplace(mailTemplate.getMobile())
			.setKeyValue("{shopName}", shopName)
			//.setKeyValue("{coKaiinSyaMei}", getKaiinSyaMei(officeDto.getCompanyCd()))							//会員向け社名
			//.setKeyValue("{ofName}", officeDto.getOfName())														//店舗名
			.setKeyValue("{ofTel1}", officeDto.getOfTel1())														//電話番号
			.setKeyValue("{ofAddName}", getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()))				//都道府県名
			.setKeyValue("{ofAddress1}", officeDto.getOfAddress1())												//住所1
			.setKeyValue("{ofAddress2}", officeDto.getOfAddress2())												//住所2
			.setKeyValue("{ofAddress3}", officeDto.getOfAddress3())												//住所3
			.setKeyValue("{topPageUrl}", getTopPageUrl(officeDto.getCompanyCd(), officeDto.getOfficeCd()))		//PC Live Members トップページ
			.setKeyValue("{kyaName}", kokyakuDto.getKyaName())													//お客様のお名前
			.setKeyValue("{kaiinNo}", kokyakuDto.getKyaPublicKaiinNo())											//会員番号
			.setKeyValue("{reservationDate}", GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/M/d"))			//ご予約日
			.setKeyValue("{reservationStartTime}", GrDate.timestampToStr(reservationDto.getReservationStartTime(), "H:mm"))		//ご予約の時間(開始)
			.setKeyValue("{reservationEndTime}", GrDate.timestampToStr(reservationDto.getReservationEndTime(), "H:mm"))			//ご予約の時間(終了)
			.setKeyValue("{tantouName}", nullChangedTantouName(reservationDto.getTantouName(), HmConst.NONE_STAFF_NAME))		//担当
			.setKeyValue("{serviceList}", createServiceListOfMail(reservationDetailsList, courseItem))							//ご予約内容
			.setKeyValue("{kyaNameSei}", reservationCompleteMailTextForStaff)									//予約完了メール(携帯)テキスト編集
			.setKeyValue("{kloginUrl}",createKloginUrl(officeDto.getCompanyCd(), kokyakuDto.getKokyakuCd()))	//Mobile Live Members トップページ
			.setKeyValue("{serviceBikou}", "")																	//ご要望
			.build();

		Hmma090I2LogicVo hmCommonLogicVo = new Hmma090I2LogicVo();
		hmCommonLogicVo.preViewPcBodyText = replacePc.getResult();
		hmCommonLogicVo.preViewMobileBodyText = replaceMobile.getResult();
		return hmCommonLogicVo;

	}

	protected String createKloginUrl(Integer companyCd, Integer kokyakuCd) {
		return "http://localhost:8080/klogin/" + companyCd + "/" + kokyakuCd + "/";
	}
	protected String createServiceListOfMail(List<ReservationDetailsDto> reservationDetailsList, List<SalesCourseTicketsDetailsDto> courseItem) {

		String serviceList = "";
		if(reservationDetailsList != null){
			for (ReservationDetailsDto reservationDetailsDto : reservationDetailsList) {
				serviceList += GrStr.nullChanged(reservationDetailsDto.getGoodsGroupName(), "") + "\n";
			}
			if(courseItem != null) {
				for(SalesCourseTicketsDetailsDto ticket : courseItem) {
					serviceList += GrStr.nullChanged(ticket.getCtdName(), "") + "\n";
				}
			}
			if(GrStr.isBlank(serviceList))
				serviceList = HmConst.UNDECIDED_NAME;	// 未定
		}
		return serviceList;
	}

	protected String nullChangedTantouName(String value, String defaultValue) {
		return GrStr.nullChanged(value, defaultValue);
	}

	protected String getItemName(String hanyouCd, String itemCd) {
		return hmCommonLogic.getItemName(hanyouCd, itemCd);
	}

	protected String getKaiinSyaMei(Integer companyCd) {
		return hmCommonLogic.getKaiinSyaMei(companyCd);
	}

	protected String getTopPageUrl(Integer companyCd, Integer officeCd) {
		String result;
		try {
			result = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "llogin/" + companyCd + "/" + officeCd + "/";
		} catch (IOException e) {
			result = "";
		}
		return result;
	}

	/**
	 * テンプレートに対してのプレースホルダーの変換のみを行うクラス
	 *
	 */
	public class MailReplace {
		private String original;
		private String result;
		private List<KeyValue> keyValue = new ArrayList<KeyValue>();

		class KeyValue {
			String key;
			String value;
			public KeyValue(String key, String value) {
				this.key = key;
				this.value = value;
			}
		}

		public MailReplace(String org) {
			this.original = org;
			this.result = "";
		}

		public MailReplace setKeyValue(String key, String value) {
			keyValue.add(new KeyValue(key, value));
			return this;
		}

		public String getResult() {
			return result;
		}
		public MailReplace build() {
			String source = original;
			for(KeyValue m : keyValue) {
				source = source.replace(m.key, GrStr.nullChanged(m.value, ""));
			}
			result = new String(source);
			return this;
		}
	}

	/**
	 *
	 * メールテンプレートを格納するクラス
	 */
	class MailTemplateVo {
		public String getPc() {
			return pc;
		}
		public MailTemplateVo setPc(String pc) {
			this.pc = pc;
			return this;
		}
		public String getMobile() {
			return mobile;
		}
		public MailTemplateVo setMobile(String mobile) {
			this.mobile = mobile;
			return this;
		}
		private String pc;
		private String mobile;
		private String edit;
		public String getEdit() {
			return edit;
		}
		public MailTemplateVo setEdit(String edit) {
			this.edit = edit;
			return this;
		}
	}

	protected MailTemplateVo getMailTemplateOfPc(Integer companyCd) {

		CompanyMailTemplate template = isCustomizeOMG(companyCd);

		MailTemplateVo result = new MailTemplateVo()
			.setMobile(hmCommonLogic.getStrParam(null, null, template.getCompanyTemplateOfMobile()))
			.setPc(hmCommonLogic.getStrParam(null, null, template.getCompanyTemplateOfPc()))
			.setEdit(hmCommonLogic.getStrParam(null, null, template.getCompanyEditTemplateCommon()));
		return result;
	}

	protected CompanyMailTemplate isCustomizeOMG(Integer companyCd) {
		return CompanyMailTemplate.getCompanyTemplate(hmCommonLogic
				.isCustomizeOMG(companyCd));
	}

	public enum CompanyMailTemplate {

		OMG(true, HmConst.HMML01003_MAIL_BODY_OMG, HmConst.HMMK01018_KAIIN_MAIL_BODY_OMG, "hmmk01003.kaiin.mail.body.edit"),
		OTHER(false, HmConst.HMML01003_MAIL_BODY, HmConst.HMMK01003_KAIIN_MAIL_BODY, "hmmk01003.kaiin.mail.body.edit"), ;
		private boolean omgOn;
		private String mailPcTemplateName;
		private String mailMobileTemplateName;
		private String mailCommonEditTemplateName;

		private CompanyMailTemplate(boolean omgOn, String mailPcTemplateName,
				String mailMobileTemplateName, String mailCommonEditTemplateName) {
			this.omgOn = omgOn;
			this.mailPcTemplateName = mailPcTemplateName;
			this.mailMobileTemplateName = mailMobileTemplateName;
			this.mailCommonEditTemplateName = mailCommonEditTemplateName;
		}

		public static CompanyMailTemplate getCompanyTemplate(boolean omgOn) {
			for (CompanyMailTemplate m : values()) {
				if (m.omgOn == omgOn)
					return m;
			}
			return OTHER;
		}

		public String getCompanyTemplateOfPc() {
			return mailPcTemplateName;
		}

		public String getCompanyTemplateOfMobile() {
			return mailMobileTemplateName;
		}

		public String getCompanyEditTemplateCommon() {
			return mailCommonEditTemplateName;
		}
	}
}
