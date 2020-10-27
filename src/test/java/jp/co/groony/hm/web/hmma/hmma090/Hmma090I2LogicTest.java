package jp.co.groony.hm.web.hmma.hmma090;

import static org.hamcrest.CoreMatchers.*;
import static org.junit.Assert.assertThat;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.web.hmml.hmml010.Hmml010Logic;
import jp.co.groony.util.GrDate;

import org.junit.runner.RunWith;
import org.seasar.framework.unit.Seasar2;

@RunWith(Seasar2.class)
public class Hmma090I2LogicTest extends Hmma090I2Logic {

	private static class ConstantValueAfter {
		static final String COMMON_MAIL_TEMPLATE =
				"お客様のお名前表示様\n"
				+"\n"
				+"いつも「会社名 店舗名」をご利用いただきまして誠にありがとうございます。\n"
				+"\n"
				+"ご変更された内容をお知らせいたします。\n"
				+"\n"
				+"■ご予約日：\n"
				+"2014/7/8\n"
				+"\n"
				+"■ご予約の時間：\n"
				+"12:13～15:16\n"
				+"\n"
				+"■ご予約内容：\n"
				+"商品名１\n商品名２\nコースチケット１\nコースチケット２\n\n"
				+"\n"
				+"■担当：\n"
				+"テスト担当者\n"
				+"\n"
				+"■店舗名：\n"
				+"会社名 店舗名\n"
				+"\n"
				+"■お客様会員番号：\n"
				+"1234567890\n"
				+"\n"
				+"◆ご予約のご変更・キャンセルはこちら\n"
				+"http://localhost:8080/klogin/322/1234567890/\n"
				+"\n"
				+"お客様編集テキストエリア変動部分\n"
				+"\n"
				+"----------------------\n"
				+"※こちらのメールは送信専用のため、直接ご返信いただいてもお問い合わせにはお答えできませんので、あらかじめご了承ください。\n"
				+"----------------------\n"
				+"\n"
				+"━━━━━━━━━━━\n"
				+"会社名 店舗名\n"
				+"TEL:012-3456-7890\n"
				+"北海道札幌市中央区\n"
				+"マンション名\n"
				+"━━━━━━━━━━━";
		static final String OMG_PC_MAIL_TEMPLATE = 
				"お客様のお名前表示様\n\n"
				+ "いつも「会社名 店舗名」をご利用いただきまして誠にありがとうございます。\n"
				+"\n"
				+"ご予約された内容をお知らせいたします。\n"
				+"\n"
				+"■ご予約日：\n"
				+"2014/7/8\n"
				+"\n"
				+"■ご予約の時間：\n"
				+"12:13～15:16\n"
				+"\n"
				+"■ご予約内容：\n"
				+ "商品名１\n商品名２\nコースチケット１\nコースチケット２\n\n"
				+"\n"
				+"■担当：\n"
				+ "テスト担当者\n"
				+"\n"
				+"■店舗名：\n"
				+ "会社名 店舗名\n"
				+"\n"
				+"■お客様会員番号：\n"
				+ "1234567890\n"
				+"\n"
				+"■ご要望\n"
				+ "ご要望表示エリア\n"
				+"\n"
				+"◆ご予約のご変更・キャンセルはこちら\n"
				+ "http://test.com\n"
				+"\n"
				+"お客様編集テキストエリア変動部分\n"
				+"\n"
				+"----------------------\n"
				+ "※こちらのメールは送信専用のため、直接ご返信いただいてもお問い合わせには\n"
				+ "お答えできませんので、あらかじめご了承ください。\n"
				+ "----------------------\n"
				+"\n"
				+"━━━━━━━━━━━\n"
				+ "会社名 店舗名\n"
				+ "TEL:012-3456-7890\n"
				+ "北海道札幌市中央区\n"
				+ "マンション名\n"
				+ "━━━━━━━━━━━";
		static final String OMG_MOBILE_MAIL_TEMPLATE =
				"お客様のお名前表示様\n"
				+"\n"
				+"いつも「会社名 店舗名」をご利用いただきまして誠にありがとうございます。\n"
				+"\n"
				+"ご予約された内容をお知らせいたします。\n"
				+"\n"
				+"■ご予約日：\n"
				+"2014/7/8\n"
				+"\n"
				+"■ご予約の時間：\n"
				+"12:13～15:16\n"
				+"\n"
				+"■ご予約内容：\n"
				+"商品名１\n商品名２\nコースチケット１\nコースチケット２\n\n"
				+"\n"
				+"■担当：\n"
				+"テスト担当者\n"
				+"\n"
				+"■店舗名：\n"
				+"会社名 店舗名\n"
				+"\n"
				+"■お客様会員番号：\n"
				+"1234567890\n"
				+"\n"
				+"■ご要望\n"
				+"ご要望表示エリア\n"
				+"\n"
				+"◆ご予約のご変更・キャンセルはこちら\n"
				+"http://localhost:8080/klogin/322/1234567890/\n"
				+"\n"
				+"お客様編集テキストエリア変動部分\n"
				+"\n"
				+"----------------------\n"
				+"※こちらのメールは送信専用のため、直接ご返信いただいてもお問い合わせにはお答えできませんので、あらかじめご了承ください。\n"
				+"----------------------\n"
				+"\n"
				+"━━━━━━━━━━━\n"
				+"会社名 店舗名\n"
				+"TEL:012-3456-7890\n"
				+"北海道札幌市中央区\n"
				+"マンション名\n"
				+"━━━━━━━━━━━";

		static final String OTEHR_PC_MAIL_TEMPLATE =
				"お客様のお名前表示様\n"
				+"\n"
				+"いつも「会社名 店舗名」をご利用いただきまして誠にありがとうございます。\n"
				+"\n"
				+"ご予約された内容をお知らせいたします。\n"
				+"\n"
				+"■ご予約日：\n"
				+"2014/7/8\n"
				+"\n"
				+"■ご予約の時間：\n"
				+"12:13～15:16\n"
				+"\n"
				+"■ご予約内容：\n"
				+"商品名１\n商品名２\nコースチケット１\nコースチケット２\n\n"
				+"\n"
				+"■担当：\n"
				+"テスト担当者\n"
				+"\n"
				+"■店舗名：\n"
				+"会社名 店舗名\n"
				+"\n"
				+"■お客様会員番号：\n"
				+"1234567890\n"
				+"\n"
				+"◆ご予約のご変更・キャンセルはこちら\n"
				+"http://test.com\n"
				+"\n"
				+"お客様編集テキストエリア変動部分\n"
				+"\n"
				+"----------------------\n"
				+"※こちらのメールは送信専用のため、直接ご返信いただいてもお問い合わせには\n"
				+"お答えできませんので、あらかじめご了承ください。\n"
				+"----------------------\n"
				+"\n"
				+"━━━━━━━━━━━\n"
				+"会社名 店舗名\n"
				+"TEL:012-3456-7890\n"
				+"北海道札幌市中央区\n"
				+"マンション名\n"
				+"━━━━━━━━━━━";
		static final String OTHER_MOBILE_MAIL_TEMPLATE =
				"お客様のお名前表示様\n"
				+"\n"
				+"いつも「会社名 店舗名」をご利用いただきまして誠にありがとうございます。\n"
				+"\n"
				+"ご予約された内容をお知らせいたします。\n"
				+"\n"
				+"■ご予約日：\n"
				+"2014/7/8\n"
				+"\n"
				+"■ご予約の時間：\n"
				+"12:13～15:16\n"
				+"\n"
				+"■ご予約内容：\n"
				+"商品名１\n商品名２\nコースチケット１\nコースチケット２\n\n"
				+"\n"
				+"■担当：\n"
				+"テスト担当者\n"
				+"\n"
				+"■店舗名：\n"
				+"会社名 店舗名\n"
				+"\n"
				+"■お客様会員番号：\n"
				+"1234567890\n"
				+"\n"
				+"◆ご予約のご変更・キャンセルはこちら\n"
				+"http://localhost:8080/klogin/322/1234567890/\n"
				+"\n"
				+"お客様編集テキストエリア変動部分\n"
				+"\n"
				+"----------------------\n"
				+"※こちらのメールは送信専用のため、直接ご返信いただいてもお問い合わせにはお答えできませんので、あらかじめご了承ください。\n"
				+"----------------------\n"
				+"\n"
				+"━━━━━━━━━━━\n"
				+"会社名 店舗名\n"
				+"TEL:012-3456-7890\n"
				+"北海道札幌市中央区\n"
				+"マンション名\n"
				+"━━━━━━━━━━━";
	}

	protected String getKaiinSyaMei(Integer companyCd) {
		return "会社名";
	}
	
	protected String getItemName(String cd, String addCd) {
		return "北海道";
	}

	protected String getTopPageUrl(Integer companyCd, Integer officeCd) {
		return "http://test.com";
	}

	public void OMG判定メソッド呼び出し確認() {
		Integer companyCd = 322;
		boolean actual = hmCommonLogic.isCustomizeOMG(companyCd);
		
		assertThat(actual, is(false));
	}
	public void CompanyTemplate型で戻り値を取得するOMG判定メソッドテスト() {
		Integer companyCd = 322;
		CompanyMailTemplate actual = isCustomizeOMG(companyCd);
		assertThat(actual, is(CompanyMailTemplate.OTHER));
	}
	
	public void メールテンプレートのプレースホルダーに値を設定確認() {
		String expect = "key1:key1Value, key2:key2Value";
		MailReplace actual = new MailReplace("key1:{key1}, key2:{key2}")
			.setKeyValue("{key1}", "key1Value")
			.setKeyValue("{key2}", "key2Value")
			.build();

		assertThat(actual.getResult(), is(expect));
	}
	public void OGM以外のPC用メールテンプレートに対して値を設定確認() {

		OrignalData data = new OrignalData().create();
		OfficeDto officeDto = data.officeDto;
		KokyakuDto kokyakuDto = data.kokyakuDto;
		ReservationDto reservationDto = data.reservationDto;
		List<ReservationDetailsDto> reservationDetailsList = data.reservationDetailsList;
		List<SalesCourseTicketsDetailsDto> courseItem = data.courseItem;

		// テンプレートを取得
		MailTemplateVo templateOTHER = new MailTemplateVo()
		.setMobile(hmCommonLogic.getStrParam(null, null, CompanyMailTemplate.OTHER.getCompanyTemplateOfMobile()))
		.setPc(hmCommonLogic.getStrParam(null, null, CompanyMailTemplate.OTHER.getCompanyTemplateOfPc()));

		MailReplace actual = new MailReplace(templateOTHER.getPc())
		.setKeyValue("{coKaiinSyaMei}", getKaiinSyaMei(officeDto.getCompanyCd()))
		.setKeyValue("{ofName}", officeDto.getOfName())
		.setKeyValue("{ofTel1}", officeDto.getOfTel())
		.setKeyValue("{ofAddName}", getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()))
		.setKeyValue("{ofAddress1}", officeDto.getOfAddress1())
		.setKeyValue("{ofAddress2}", officeDto.getOfAddress2())
		.setKeyValue("{ofAddress3}", officeDto.getOfAddress3())
		.setKeyValue("{topPageUrl}", getTopPageUrl(officeDto.getCompanyCd(), officeDto.getOfficeCd()))
		.setKeyValue("{kyaName}", kokyakuDto.getKyaName())
		.setKeyValue("{kaiinNo}", kokyakuDto.getKyaPublicKaiinNo())
		.setKeyValue("{reservationDate}", GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/M/d"))
		.setKeyValue("{reservationStartTime}", GrDate.timestampToStr(reservationDto.getReservationStartTime(), "H:mm"))
		.setKeyValue("{reservationEndTime}", GrDate.timestampToStr(reservationDto.getReservationEndTime(), "H:mm"))
		.setKeyValue("{tantouName}", nullChangedTantouName(reservationDto.getTantouName(), Hmml010Logic.NONE_STAFF_NAME))
		.setKeyValue("{serviceList}", createServiceListOfMail(reservationDetailsList, courseItem))
		.setKeyValue("{kyaNameSei}", "お客様編集テキストエリア変動部分")
		.setKeyValue("{serviceBikou}", "ご要望表示エリア")
		.build();

		assertThat(actual.getResult(), is(ConstantValueAfter.OTEHR_PC_MAIL_TEMPLATE));
	}
	private class OrignalData {
		public OfficeDto officeDto = new OfficeDto();
		public KokyakuDto kokyakuDto = new KokyakuDto();
		public ReservationDto reservationDto = new ReservationDto();
		public List<ReservationDetailsDto> reservationDetailsList = new ArrayList<ReservationDetailsDto>();
		public List<SalesCourseTicketsDetailsDto> courseItem = new ArrayList<SalesCourseTicketsDetailsDto>();

		public OrignalData create() {
			officeDto.setCompanyCd(322);
			officeDto.setOfficeCd(478);
			officeDto.setOfName("店舗名");
			officeDto.setOfTel("012-3456-7890");
			officeDto.setOfAddCd("1");
			officeDto.setOfAddress1("札幌市");
			officeDto.setOfAddress2("中央区");
			officeDto.setOfAddress3("マンション名");

			kokyakuDto.setKokyakuCd(1234567890);
			kokyakuDto.setKyaName("お客様のお名前表示");
			kokyakuDto.setKyaPublicKaiinNo("1234567890");

			reservationDto.setReservationDate(GrDate.strToTimestamp("2014-07-08 12:13:14", "yyyy-MM-dd hh:mm:ss"));
			reservationDto.setReservationStartTime(GrDate.strToTimestamp("2014-07-08 12:13:14", "yyyy-MM-dd H:mm:ss"));
			reservationDto.setReservationEndTime(GrDate.strToTimestamp("2014-09-10 15:16:17", "yyyy-MM-dd H:mm:ss"));
			reservationDto.setTantouName("テスト担当者");
			reservationDto.setReservBikou("ご要望表示エリア");
			
			ReservationDetailsDto reservationDetailsDto1 = new ReservationDetailsDto();
			ReservationDetailsDto reservationDetailsDto2 = new ReservationDetailsDto();
			reservationDetailsDto1.setGoodsGroupName("商品名１");
			reservationDetailsDto2.setGoodsGroupName("商品名２");
			reservationDetailsList.add(reservationDetailsDto1);
			reservationDetailsList.add(reservationDetailsDto2);

			SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto1 = new SalesCourseTicketsDetailsDto();
			SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto2 = new SalesCourseTicketsDetailsDto();
			salesCourseTicketsDetailsDto1.setCtdName("コースチケット１");
			salesCourseTicketsDetailsDto2.setCtdName("コースチケット２");
			courseItem.add(salesCourseTicketsDetailsDto1);
			courseItem.add(salesCourseTicketsDetailsDto2);
			return this;
			}
	}
	public void OGMのPC用メールテンプレートに対して値を設定確認() {

		OrignalData data = new OrignalData().create();
		OfficeDto officeDto = data.officeDto;
		KokyakuDto kokyakuDto = data.kokyakuDto;
		ReservationDto reservationDto = data.reservationDto;
		List<ReservationDetailsDto> reservationDetailsList = data.reservationDetailsList;
		List<SalesCourseTicketsDetailsDto> courseItem = data.courseItem;

		// テンプレートを取得
		MailTemplateVo templateOMG = new MailTemplateVo()
		.setMobile(hmCommonLogic.getStrParam(null, null, CompanyMailTemplate.OMG.getCompanyTemplateOfMobile()))
		.setPc(hmCommonLogic.getStrParam(null, null, CompanyMailTemplate.OMG.getCompanyTemplateOfPc()));

		MailReplace actual = new MailReplace(templateOMG.getPc())
		.setKeyValue("{coKaiinSyaMei}", getKaiinSyaMei(officeDto.getCompanyCd()))
		.setKeyValue("{ofName}", officeDto.getOfName())
		.setKeyValue("{ofTel1}", officeDto.getOfTel())
		.setKeyValue("{ofAddName}", getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()))
		.setKeyValue("{ofAddress1}", officeDto.getOfAddress1())
		.setKeyValue("{ofAddress2}", officeDto.getOfAddress2())
		.setKeyValue("{ofAddress3}", officeDto.getOfAddress3())
		.setKeyValue("{topPageUrl}", getTopPageUrl(officeDto.getCompanyCd(), officeDto.getOfficeCd()))
		.setKeyValue("{kyaName}", kokyakuDto.getKyaName())
		.setKeyValue("{kaiinNo}", kokyakuDto.getKyaPublicKaiinNo())
		.setKeyValue("{reservationDate}", GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/M/d"))
		.setKeyValue("{reservationStartTime}", GrDate.timestampToStr(reservationDto.getReservationStartTime(), "H:mm"))
		.setKeyValue("{reservationEndTime}", GrDate.timestampToStr(reservationDto.getReservationEndTime(), "H:mm"))
		.setKeyValue("{tantouName}", nullChangedTantouName(reservationDto.getTantouName(), Hmml010Logic.NONE_STAFF_NAME))
		.setKeyValue("{serviceList}", createServiceListOfMail(reservationDetailsList, courseItem))
		.setKeyValue("{kyaNameSei}", "お客様編集テキストエリア変動部分")
		.setKeyValue("{serviceBikou}", "ご要望表示エリア")
		.build();

		assertThat(actual.getResult(), is(ConstantValueAfter.OMG_PC_MAIL_TEMPLATE));
	}
	public void OGMの携帯用メールテンプレートに対して値を設定確認() {

		OrignalData data = new OrignalData().create();
		OfficeDto officeDto = data.officeDto;
		KokyakuDto kokyakuDto = data.kokyakuDto;
		ReservationDto reservationDto = data.reservationDto;
		List<ReservationDetailsDto> reservationDetailsList = data.reservationDetailsList;
		List<SalesCourseTicketsDetailsDto> courseItem = data.courseItem;

		// テンプレートを取得
		MailTemplateVo templateOMG = new MailTemplateVo()
		.setMobile(hmCommonLogic.getStrParam(null, null, CompanyMailTemplate.OMG.getCompanyTemplateOfMobile()))
		.setPc(hmCommonLogic.getStrParam(null, null, CompanyMailTemplate.OMG.getCompanyTemplateOfPc()));

		MailReplace actual = new MailReplace(templateOMG.getMobile())
		.setKeyValue("{coKaiinSyaMei}", getKaiinSyaMei(officeDto.getCompanyCd()))
		.setKeyValue("{ofName}", officeDto.getOfName())
		.setKeyValue("{ofTel1}", officeDto.getOfTel())
		.setKeyValue("{ofAddName}", getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()))
		.setKeyValue("{ofAddress1}", officeDto.getOfAddress1())
		.setKeyValue("{ofAddress2}", officeDto.getOfAddress2())
		.setKeyValue("{ofAddress3}", officeDto.getOfAddress3())
		.setKeyValue("{topPageUrl}", getTopPageUrl(officeDto.getCompanyCd(), officeDto.getOfficeCd()))
		.setKeyValue("{kyaName}", kokyakuDto.getKyaName())
		.setKeyValue("{kaiinNo}", kokyakuDto.getKyaPublicKaiinNo())
		.setKeyValue("{reservationDate}", GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/M/d"))
		.setKeyValue("{reservationStartTime}", GrDate.timestampToStr(reservationDto.getReservationStartTime(), "H:mm"))
		.setKeyValue("{reservationEndTime}", GrDate.timestampToStr(reservationDto.getReservationEndTime(), "H:mm"))
		.setKeyValue("{tantouName}", nullChangedTantouName(reservationDto.getTantouName(), Hmml010Logic.NONE_STAFF_NAME))
		.setKeyValue("{serviceList}", createServiceListOfMail(reservationDetailsList, courseItem))
		.setKeyValue("{kyaNameSei}", "お客様編集テキストエリア変動部分")
		.setKeyValue("{serviceBikou}", "ご要望表示エリア")
		.setKeyValue("{kloginUrl}",createKloginUrl(officeDto.getCompanyCd(), kokyakuDto.getKokyakuCd()))
		.build();

		assertThat(actual.getResult(), is(ConstantValueAfter.OMG_MOBILE_MAIL_TEMPLATE));
	}

	public void OGM以外の携帯用メールテンプレートに対して値を設定確認() {

		OrignalData data = new OrignalData().create();
		OfficeDto officeDto = data.officeDto;
		KokyakuDto kokyakuDto = data.kokyakuDto;
		ReservationDto reservationDto = data.reservationDto;
		List<ReservationDetailsDto> reservationDetailsList = data.reservationDetailsList;
		List<SalesCourseTicketsDetailsDto> courseItem = data.courseItem;

		// テンプレートを取得
		MailTemplateVo templateOTHER = new MailTemplateVo()
		.setMobile(hmCommonLogic.getStrParam(null, null, CompanyMailTemplate.OTHER.getCompanyTemplateOfMobile()))
		.setPc(hmCommonLogic.getStrParam(null, null, CompanyMailTemplate.OTHER.getCompanyTemplateOfPc()));

		MailReplace actual = new MailReplace(templateOTHER.getMobile())
		.setKeyValue("{coKaiinSyaMei}", getKaiinSyaMei(officeDto.getCompanyCd()))
		.setKeyValue("{ofName}", officeDto.getOfName())
		.setKeyValue("{ofTel1}", officeDto.getOfTel())
		.setKeyValue("{ofAddName}", getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()))
		.setKeyValue("{ofAddress1}", officeDto.getOfAddress1())
		.setKeyValue("{ofAddress2}", officeDto.getOfAddress2())
		.setKeyValue("{ofAddress3}", officeDto.getOfAddress3())
		.setKeyValue("{topPageUrl}", getTopPageUrl(officeDto.getCompanyCd(), officeDto.getOfficeCd()))
		.setKeyValue("{kyaName}", kokyakuDto.getKyaName())
		.setKeyValue("{kaiinNo}", kokyakuDto.getKyaPublicKaiinNo())
		.setKeyValue("{reservationDate}", GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/M/d"))
		.setKeyValue("{reservationStartTime}", GrDate.timestampToStr(reservationDto.getReservationStartTime(), "H:mm"))
		.setKeyValue("{reservationEndTime}", GrDate.timestampToStr(reservationDto.getReservationEndTime(), "H:mm"))
		.setKeyValue("{tantouName}", nullChangedTantouName(reservationDto.getTantouName(), Hmml010Logic.NONE_STAFF_NAME))
		.setKeyValue("{serviceList}", createServiceListOfMail(reservationDetailsList, courseItem))
		.setKeyValue("{kyaNameSei}", "お客様編集テキストエリア変動部分")
		.setKeyValue("{serviceBikou}", "ご要望表示エリア")
		.setKeyValue("{kloginUrl}",createKloginUrl(officeDto.getCompanyCd(), kokyakuDto.getKokyakuCd()))
		.build();

		assertThat(actual.getResult(), is(ConstantValueAfter.OTHER_MOBILE_MAIL_TEMPLATE));
	}

	public void OMG_OMG以外共通の携帯用メールテンプレートに対して値を設定確認() {

		OrignalData data = new OrignalData().create();
		OfficeDto officeDto = data.officeDto;
		KokyakuDto kokyakuDto = data.kokyakuDto;
		ReservationDto reservationDto = data.reservationDto;
		List<ReservationDetailsDto> reservationDetailsList = data.reservationDetailsList;
		List<SalesCourseTicketsDetailsDto> courseItem = data.courseItem;

		// テンプレートを取得
		MailTemplateVo templateOTHER = new MailTemplateVo()
		.setMobile(hmCommonLogic.getStrParam(null, null, CompanyMailTemplate.OTHER.getCompanyTemplateOfMobile()))
		.setPc(hmCommonLogic.getStrParam(null, null, CompanyMailTemplate.OTHER.getCompanyTemplateOfPc()))
		.setEdit(hmCommonLogic.getStrParam(null, null, CompanyMailTemplate.OTHER.getCompanyEditTemplateCommon()));
		
		MailReplace actual = new MailReplace(templateOTHER.getEdit())
			.setKeyValue("{coKaiinSyaMei}", getKaiinSyaMei(officeDto.getCompanyCd()))
			.setKeyValue("{ofName}", officeDto.getOfName())
			.setKeyValue("{ofTel1}", officeDto.getOfTel())
			.setKeyValue("{ofAddName}", getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()))
			.setKeyValue("{ofAddress1}", officeDto.getOfAddress1())
			.setKeyValue("{ofAddress2}", officeDto.getOfAddress2())
			.setKeyValue("{ofAddress3}", officeDto.getOfAddress3())
			.setKeyValue("{topPageUrl}", getTopPageUrl(officeDto.getCompanyCd(), officeDto.getOfficeCd()))
			.setKeyValue("{kyaName}", kokyakuDto.getKyaName())
			.setKeyValue("{kaiinNo}", kokyakuDto.getKyaPublicKaiinNo())
			.setKeyValue("{reservationDate}", GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/M/d"))
			.setKeyValue("{reservationStartTime}", GrDate.timestampToStr(reservationDto.getReservationStartTime(), "H:mm"))
			.setKeyValue("{reservationEndTime}", GrDate.timestampToStr(reservationDto.getReservationEndTime(), "H:mm"))
			.setKeyValue("{tantouName}", nullChangedTantouName(reservationDto.getTantouName(), Hmml010Logic.NONE_STAFF_NAME))
			.setKeyValue("{serviceList}", createServiceListOfMail(reservationDetailsList, courseItem))
			.setKeyValue("{kyaNameSei}", "お客様編集テキストエリア変動部分")
			.setKeyValue("{serviceBikou}", "ご要望表示エリア")
			.setKeyValue("{kloginUrl}",createKloginUrl(officeDto.getCompanyCd(), kokyakuDto.getKokyakuCd()))
			.build();
		
		assertThat(actual.getResult(), is(ConstantValueAfter.COMMON_MAIL_TEMPLATE));
	}
}
