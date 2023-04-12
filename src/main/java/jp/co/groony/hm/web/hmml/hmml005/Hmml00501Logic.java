/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約取消し画面 ロジック
 */
package jp.co.groony.hm.web.hmml.hmml005;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationChangeLogDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.ReservationDetailsChangeLogDao;
import jp.co.groony.hm.dao.ReservationDetailsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsChangeLogDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeTicketsDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationChangeLogDto;
import jp.co.groony.hm.dto.ReservationDetailsChangeLogDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsChangeLogDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.web.hmml.HmmlDataDto;
import jp.co.groony.hm.web.hmml.HmmlLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 *  PC用会員ページ － 予約取消し画面 ロジック
 *
 * @author abe
 *
 */
public class Hmml00501Logic extends HmmlLogic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 予約 Dao
	 */
	public transient ReservationDao reservationDao;

	/**
	 * 予約詳細DAO
	 */
	public transient ReservationDetailsDao reservationDetailsDao;

	/**
	 * 顧客 Dao
	 */
	public transient KokyakuDao kokyakuDao;

	/**
	 * オフィス Dao
	 */
	public transient OfficeDao officeDao;

	/**
	 * 会社 Dao
	 */
	public transient CompanyDao companyDao;

	/**
	 * 販促ユーザー Dao
	 */
	public transient HansokuUserDao hansokuUserDao;

	/**
	 * 販売済みコースチケットDAO
	 */
	public transient SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

	/**
	 * Monthly membership ticket DAO
	 */
	public transient SalesMonthlyMembershipFeeTicketsDao salesMonthlyMembershipFeeTicketsDao;
	/**
	 * 商品明細 Dao
	 */
	public transient GoodsDetailsDao goodsDetailsDao;

	/**
	 * 予約変更履歴 DAO
	 */
	public ReservationChangeLogDao reservationChangeLogDao;

	/**
	 * 予約変更履歴（明細） DAO
	 */
	public ReservationDetailsChangeLogDao reservationDetailsChangeLogDao;

	/**
	 * 予約変更履歴（販売済コースチケット明細） DAO
	 */
	public SalesCourseTicketsDetailsChangeLogDao salesCourseTicketsDetailsChangeLogDao;

	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	public transient HmMailSender hmMailSender;

	/**
	 * HMML共通データ Dto (Session毎にInstance生成と保存)
	 * InstanceType.SESSION
	 */
	public HmmlDataDto hmmlDataDto;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 予約を取得する。
	 * @param 予約 Dto
	 * @return 予約 Dto
	 */
	public ReservationDto getReservationDto(Integer companyCd, Integer officeCd, String termId, Long reservationCd) {
		ReservationDto reservationDto = this.reservationDao.selectById(companyCd, officeCd, termId, reservationCd);

		return reservationDto;
	}

	/**
	 * 予約詳細リストを取得する。
	 * @param 予約 Dto
	 * @return 予約詳細リスト
	 */
	public List<ReservationDetailsDto> getReservationDetailsList(ReservationDto reservationDto) {

		List<ReservationDetailsDto> reservationServiceList =
			this.reservationDetailsDao.selectGoodsByReservation(
					reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd(), false);

		return reservationServiceList;
	}

	/***
	 * 予約キャンセル処理
	 *
	 * @param reservationDto 予約DTO
	 */
	public void cancelReservation(Hmml00501Page page, KokyakuLoginDto kokyakuLoginDto) throws Exception {

		// 予約取得
		ReservationDto reservationDto = this.getReservationDto(page.sCompanyCd, page.rsvOfficeCd, page.termId, page.rsvCode);
		reservationDto.setTantouName(page.rsvStaffName);	// 担当スタッフ名を設定 メール送信で使用するため

		// 予約詳細リスト取得
		List<ReservationDetailsDto> reservationDetailsList = this.getReservationDetailsList(reservationDto);

		List<SalesCourseTicketsDetailsDto> courseTicketList =
			this.salesCourseTicketsDetailsDao.selectByreservationCd(
					reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
		
		// Fetch monthly membership fee tickets by salesReservationCd
		List<SalesMonthlyMembershipFeeTicketsDto> monthlyMembershipFeeTicketsList = 
				this.salesMonthlyMembershipFeeTicketsDao.selectBySalesReservationCd(
						reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());

		KokyakuDto kokyakuDto =
			this.kokyakuDao.selectByCompanyKokyaku(kokyakuLoginDto.getCompanyCd(), kokyakuLoginDto.getKokyakuCd());

		//他の顧客の予約取消しないようにシステム会員番号が一致しているかチェック
		if (!kokyakuLoginDto.getKyaKaiinNo().equals(reservationDto.getKaiinNo())) {
			throw new SRuntimeException("Eapp5033");
		}

		this.reservationDao.delete(reservationDto);

		// コースチケットの予約情報をもとに戻す
		this.salesCourseTicketsDetailsDao.updateCancelReservation(
				reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
		
		// Restore monthly membership fee ticket reservation information
		this.salesMonthlyMembershipFeeTicketsDao.updateCancelReservation(
				reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());

		//予約変更履歴
		this.insertReservationChangeLog(reservationDto, reservationDetailsList, courseTicketList, kokyakuDto);

		//予約削除を明示的にコミットする。
		page.userTransaction.commit();
		page.userTransaction.begin();

		try {
			Hmml00501Page.clog.info("予約削除：" +
					" 会社コード = " + reservationDto.getCompanyCd() +
					" 店舗コード = " + reservationDto.getOfficeCd() +
					" 端末ID = " + reservationDto.getTermId() +
					" 予約コード = " + reservationDto.getReservationCd() +
					" 開始時間 = " + GrDate.timestampToStr(reservationDto.getReservationStartTime(), "yyyy/MM/dd HH:mm") +
					" 顧客コード = " + kokyakuDto.getKokyakuCd() +
					" 会員番号 = " + kokyakuDto.getKyaKaiinNo() );
		} catch (Exception ex) {
			Hmml00501Page.clog.error("予約登録ログ出力でException発生", ex);
		}

		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(reservationDto.getCompanyCd(), reservationDto.getOfficeCd());

		ReservationTextManagementDto reservationTextManagementDto = this.reservationTextManagementDao.selectById(reservationDto.getCompanyCd(), reservationDto.getOfficeCd());

		//メールに表示する店舗名 1:店舗名のみ、2:会社名 店舗名、3:会社名のみ
		int mailTenpoNameKbn = 1;
		if (reservationTextManagementDto != null && reservationTextManagementDto.getMailTenpoNameKbn() != null) {
			mailTenpoNameKbn = reservationTextManagementDto.getMailTenpoNameKbn();
		}

		//店舗名
		String shopName = "";
		String coKaiinSyaMei = "";
		String ofName = "";
		coKaiinSyaMei = GrStr.nullChanged(this.getKaiinSyaMei(reservationDto.getCompanyCd()), "");
		if (officeDto != null) {
			ofName = GrStr.nullChanged(officeDto.getOfName(), "");
		}

		shopName = ofName;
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

		boolean shopMessageConvertFlg = page.isShopMessageConvert();

		try {
			//予約取消メール送信（店舗向け）
			this.sendMailTenpo(officeDto,  kokyakuDto, reservationDto, reservationDetailsList, courseTicketList, page.displayServicePriceFlg, page.rsvDataDto, shopName,shopMessageConvertFlg);
		} catch (Exception ex) {
			Hmml00501Page.clog.error("店舗への予約確認メール送信でException発生", ex);
		}
		//予約取消メール送信（会員向け）
		this.sendMailKaiin(officeDto,  kokyakuDto, reservationDto, reservationDetailsList, courseTicketList, monthlyMembershipFeeTicketsList, 
				page.displayServiceTimeFlg, page.displayServicePriceFlg, page.rsvDataDto, shopName, page.lmGoodsDispTaxKbn, shopMessageConvertFlg);

	}

	/**
	 * 会員向け会社名 取得
	 *
	 * @param 会社コード
	 * @return 会員向け会社名（未設定の場合は会社名）
	 */
	protected  String getKaiinSyaMei(Integer companyCd) {

		CompanyDto companyDto = this.companyDao.selectById(companyCd);

		return (companyDto == null || GrStr.isBlank(companyDto.getCoKaiinSyaMei()) ) ? companyDto.getCoSyaMei() : companyDto.getCoKaiinSyaMei();
	}

	/**
	 * メッセージのキーワード置き換え
	 *
	 * @param message
	 * @param officeDto
	 * @param kokyakuDto
	 * @param reservationDto
	 * @param reservationDetailsList
	 * @param courseTicketList
	 * @param displayServiceTimeFlg  true:Livemembers予約画面に施術目安時間を表示
	 * @param displayServicePriceFlg true:Livemembers予約画面に料金を表示
	 * @param rsvDataDto
	 * @param shopName メールに表示する店舗名
	 * @return
	 */
	protected String replaceMessage(String message, OfficeDto officeDto, KokyakuDto kokyakuDto,
													ReservationDto reservationDto
													, List<ReservationDetailsDto> reservationDetailsList
													,List<SalesCourseTicketsDetailsDto> courseTicketList
													, List<SalesMonthlyMembershipFeeTicketsDto> monthlyMembershipFeeTicketsList
													,boolean displayServiceTimeFlg, boolean displayServicePriceFlg
													, ReservationDataDto rsvDataDto, String shopName, String lmGoodsDispTaxKbn
													, boolean shopMessageConvertFlg) {

		if (message == null) {
			return null;
		}

		message = message.replace("{shopName}", shopName);

		if (officeDto != null) {
			//message = message.replace("{coKaiinSyaMei}", GrStr.nullChanged(this.getKaiinSyaMei(officeDto.getCompanyCd()), ""));
			//message = message.replace("{ofName}", GrStr.nullChanged(officeDto.getOfName(), ""));
			message = message.replace("{ofTel1}", GrStr.nullChanged(officeDto.getOfTel1(), ""));
			message = message.replace("{ofAddName}", GrStr.nullChanged(hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), ""));
			message = message.replace("{ofAddress1}", GrStr.nullChanged(officeDto.getOfAddress1(), ""));
			message = message.replace("{ofAddress2}", GrStr.nullChanged(officeDto.getOfAddress2(), ""));
			message = message.replace("{ofAddress3}", GrStr.nullChanged(officeDto.getOfAddress3(), ""));
		}

		if (kokyakuDto != null) {
			message = message.replace("{kyaName}", GrStr.nullChanged(kokyakuDto.getKyaName(), ""));
			message = message.replace("{kyaNameSei}", GrStr.nullChanged(kokyakuDto.getKyaNameSei(), ""));
			message = message.replace("{kaiinNo}", GrStr.nullChanged(kokyakuDto.getKyaPublicKaiinNo(), ""));
		}

		if(reservationDto != null){
			message = message.replace("{reservationDate}", GrStr.nullChanged(GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/M/d"),""));

			//予約開始時間
			String reservationStartTime = GrStr.nullChanged(GrDate.timestampToStr(reservationDto.getReservationStartTime(), "H:mm"),"");

			//施術時間、合計金額の表示
			//合計金額も{reservationStartTime}に表示する。（非表示の時に改行を出さないため）
			//施術時間の表示
			if (displayServiceTimeFlg) {
				reservationStartTime += "-" + GrStr.nullChanged(GrDate.timestampToStr(reservationDto.getReservationEndTime(), "H:mm"),"");
				reservationStartTime += "\n" + "※終了時間は目安となります";
			} else {
				reservationStartTime += "～";
			}

			//合計金額の表示
			if (displayServicePriceFlg) {

				NumberFormat nfNum = NumberFormat.getNumberInstance();
				reservationStartTime += "\n\n" + "■合計金額：\n" + nfNum.format(rsvDataDto.getServiceTotalPrice()) + " 円";

				if(HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
					reservationStartTime += "\n" + "(税込 " + nfNum.format(rsvDataDto.getServiceTotalPriceIncludeTax()) + " 円)";
				}

				//会計時金額入力の商品有り
				if (rsvDataDto.isPriceInputFlg()) {
					reservationStartTime += "\n※別途追加料金が発生します";
				}
			}

			message = message.replace("{reservationStartTime}", reservationStartTime);
			message = message.replace("{reservationEndTime}", GrStr.nullChanged(GrDate.timestampToStr(reservationDto.getReservationEndTime(), "H:mm"),""));
			if(shopMessageConvertFlg) {
				//カスタマイズ：担当名の削除
				message = message.replace("■担当：\n{tantouName}\n\n", "");
			}
			message = message.replace("{tantouName}", GrStr.nullChanged(reservationDto.getTantouName(), HmConst.NONE_STAFF_NAME) );
		}

		if(reservationDetailsList != null){
			String serviceList = "";
			for (ReservationDetailsDto reservationDetailsDto : reservationDetailsList) {
				serviceList += GrStr.nullChanged(reservationDetailsDto.getGoodsName(), "") + "\n";
			}
			if(null != courseTicketList) {
				for(SalesCourseTicketsDetailsDto ticket : courseTicketList) {
					serviceList += GrStr.nullChanged(ticket.getCtdName(), "") + "\n";
				}
			}
			if(null != monthlyMembershipFeeTicketsList) {
				for(SalesMonthlyMembershipFeeTicketsDto ticket : monthlyMembershipFeeTicketsList) {
					serviceList += GrStr.nullChanged(ticket.getSmmfgName(), "") + "\n";
				}
			}
			if(GrStr.isBlank(serviceList))
				serviceList = Hmml00501Logic.UNDECIDED_NAME;	// 未定
			message = message.replace("{serviceList}", serviceList);
		}

		return message;
	}

	/**
	 * 予約取消メール(ご予約お取消のお知らせメール)送信（会員向け）
	 *
	 * @param officeDto
	 * @param kokyakuDto
	 * @param reservationDto
	 * @param reservationDetailsList
	 * @param courseTicketList 予約したコースチケット明細
	 * @param displayServiceTimeFlg  true:Livemembers予約画面に施術目安時間を表示
	 * @param displayServicePriceFlg true:Livemembers予約画面に料金を表示
	 * @param rsvDataDto
	 * @param shopName メールに表示する店舗名
	 */
	protected void sendMailKaiin(OfficeDto officeDto, KokyakuDto kokyakuDto
			, ReservationDto reservationDto, List<ReservationDetailsDto> reservationDetailsList
			, List<SalesCourseTicketsDetailsDto> courseTicketList
			, List<SalesMonthlyMembershipFeeTicketsDto> monthlyMembershipFeeTicketsList
			,boolean displayServiceTimeFlg, boolean displayServicePriceFlg, ReservationDataDto rsvDataDto, String shopName,
			String lmGoodsDispTaxKbn, boolean shopMessageConvertFlg) {

		if (GrStr.isBlank(kokyakuDto.getKyaMailAddress())) return;

		//--------------------
		//メール送信
		//--------------------
		//本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		//送信先
		String sendMadd = kokyakuDto.getKyaMailAddress();

		//件名
		String subject = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML00501_MAIL_SUBJECT); //hmml00501.mail.subject
		//subject = subject.replace("{coKaiinSyaMei}", GrStr.nullChanged(kaiinSyaMei, ""));
		//subject = subject.replace("{ofName}", GrStr.nullChanged(officeDto.getOfName(), ""));

		subject = subject.replace("{shopName}", shopName);

		//本文
		String text = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML00501_MAIL_BODY); //hmml00501.mail.body
		text = this.replaceMessage(text, officeDto, kokyakuDto, reservationDto, reservationDetailsList, courseTicketList, monthlyMembershipFeeTicketsList,
				displayServiceTimeFlg, displayServicePriceFlg, rsvDataDto, shopName, lmGoodsDispTaxKbn, shopMessageConvertFlg);

		//送信者アドレス
		String fromMadd = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML00501_MAIL_FROM_ADDRESS); //hmml00501.mail.from.address

		//送信者表示名
		String fromName = shopName;

		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(sendMadd);

		//送信情報設定
		this.hmMailSender.setSendMailInfo(subject, text, sendToList, fromMadd, fromName, null, null, null);
		//送信
		this.hmMailSender.sendSimpleMail();
	}

	/**
	 * 店舗向け予約取消しメール本文の置換
	 *
	 * @param text
	 * @param officeDto
	 * @param reservationDto
	 * @param reservationDetailsList
	 * @param displayServicePriceFlg true:Livemembers予約画面に料金を表示
	 *
	 * @param shopName メールに表示する店舗名
	 * @return
	 */
	protected String replaceTenpoMessage(String text, OfficeDto officeDto
			, ReservationDto reservationDto, List<ReservationDetailsDto> reservationDetailsList
			, List<SalesCourseTicketsDetailsDto> courseTicketList,
			KokyakuDto kokyakuDto, boolean displayServicePriceFlg, ReservationDataDto rsvDataDto, String shopName,
			boolean shopMessageConvertFlg) {

		text = text.replace("{shopName}", shopName);

		//会社名
		//text = text.replace("{coKaiinSyaMei}", GrStr.nullChanged(this.getKaiinSyaMei(officeDto.getCompanyCd()), ""));
		//店舗名
		//text = text.replace("{ofName}", officeDto.getOfName());
		//予約年月日
		text = text.replace("{reservationDate}", GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/MM/dd"));
		//開始時間
		text = text.replace("{reservationStartTime}", GrDate.timestampToStr(reservationDto.getReservationStartTime(), "HH:mm"));
		//終了時間
		String reservationEndTime = GrDate.timestampToStr(reservationDto.getReservationEndTime(), "HH:mm");

		//合計金額の表示
		//合計金額も{reservationEndTime}に表示する。（非表示の時に改行を出さないため）
		if (displayServicePriceFlg) {

			NumberFormat nfNum = NumberFormat.getNumberInstance();
			reservationEndTime += "\n" + "合計金額：\n" + nfNum.format(rsvDataDto.getServiceTotalPrice()) + " 円";

			//会計時金額入力の商品有り
			if (rsvDataDto.isPriceInputFlg()) {
				reservationEndTime += "\n※別途追加料金が発生します";
			}
		}

		text = text.replace("{reservationEndTime}", reservationEndTime);

		//担当者名
		String tantouName = reservationDto.getTantouName();
		if(GrStr.isBlank(tantouName))
			tantouName = HmConst.NONE_STAFF_NAME;	// 指名なし
		if(shopMessageConvertFlg) {
			//カスタマイズ：担当名の削除
			text = text.replace("担当者：\n{tantouName}\n", "");
		}
		text = text.replace("{tantouName}", tantouName);
		//会員番号
		text = text.replace("{kaiinNo}",  GrStr.nullChanged(kokyakuDto.getKyaPublicKaiinNo(), ""));
		//顧客名
		text = text.replace("{kyaName}", GrStr.nullChanged(kokyakuDto.getKyaName(), ""));
		//サービス
		String serviceList = "";
		for (ReservationDetailsDto reservationDetailsDto : reservationDetailsList) {
			serviceList += reservationDetailsDto.getGoodsName() + "\n";
		}
		if(null != courseTicketList) {
			for(SalesCourseTicketsDetailsDto courseTicket : courseTicketList) {
				serviceList += courseTicket.getCtdName() + "\n";
			}
		}
		if(GrStr.isBlank(serviceList))
			serviceList = Hmml00501Logic.UNDECIDED_NAME;	// 未定
		text = text.replace("{serviceList}", serviceList);

		return text;
	}

	/**
	 * 予約取消メール送信（店舗向け）
	 *
	 * @param officeDto
	 * @param kokyakuDto
	 * @param reservationDto
	 * @param reservationDetailsList
	 * @param displayServicePriceFlg true:Livemembers予約画面に料金を表示
	 *
	 * @param shopName メールに表示する店舗名
	 */
	protected void sendMailTenpo(
		OfficeDto officeDto, KokyakuDto kokyakuDto,
		ReservationDto reservationDto, List<ReservationDetailsDto> reservationDetailsList
		,List<SalesCourseTicketsDetailsDto> courseTicketList
		,boolean displayServicePriceFlg, ReservationDataDto rsvDataDto, String shopName,
		boolean shopMessageConvertFlg) {

		if (GrStr.isBlank(officeDto.getOfMail())) return;

		//--------------------
		//メール送信
		//--------------------
		//本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		//送信先
		String sendMadd = officeDto.getOfMail();
		//件名
		String subject = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML00501_MAIL_TENPO_SUBJECT); //hmml00501.mail.tenpo.subject

		//本文
		String text = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML00501_MAIL_TENPO_BODY); //hmml00501.mail.tenpo.body
		text = this.replaceTenpoMessage(text, officeDto, reservationDto, reservationDetailsList, courseTicketList, kokyakuDto, displayServicePriceFlg, rsvDataDto, shopName,shopMessageConvertFlg);
		//送信者アドレス
		String fromMadd = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML00501_MAIL_TENPO_FROM_ADDRESS); //hmml00501.mail.tenpo.from.address
		//送信者表示名
		String fromName = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML00501_MAIL_TENPO_FROM_NAME); //hmml00501.mail.tenpo.from.name

		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(sendMadd);
		//宛先に所属しているユーザのメールアドレスを含める
		List<HansokuUserDto> huList = this.hansokuUserDao.selectByOfficeCd(officeDto.getCompanyCd(), officeDto.getOfficeCd(), null, null);
		for (HansokuUserDto huDto: huList) {
			if (!GrStr.isBlank(huDto.getHaUserMail())) {
				sendToList.add(huDto.getHaUserMail());
			}
		}

		//送信情報設定
		this.hmMailSender.setSendMailInfo(subject, text, sendToList, fromMadd, fromName, null, null, null);
		//送信
		this.hmMailSender.sendSimpleMail();
	}

	/**
	 * 予約変更履歴
	 *
	 * @param rDto 予約
	 * @param goodsTantouReservationDetailsDtoItems サービス
	 * @param selectedSalesCourseTicketsDetailsDtoItems コースチケット
	 * @param kokyakuDto 顧客
	 */
	private void insertReservationChangeLog(ReservationDto rDto,
			List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems,
			List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems,
			KokyakuDto kokyakuDto) {

		//予約変更履歴カスタマイズ判定
		if (!this.hmCommonLogic.isCustomizeReservationChangeLog(rDto.getCompanyCd())) {
			return;
		}

		//操作区分 削除
		int operationKbn = 3;

		//次の履歴番号
		int changeLogNo = this.reservationChangeLogDao.selectNextChangeLogNo(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());


		// 予約変更履歴
		ReservationChangeLogDto reservationChangeLogDto = new ReservationChangeLogDto();
		//会社コード
        reservationChangeLogDto.setCompanyCd(rDto.getCompanyCd());
        //店舗コード
        reservationChangeLogDto.setOfficeCd(rDto.getOfficeCd());
        //端末ID
        reservationChangeLogDto.setTermId(rDto.getTermId());
        //予約コード
        reservationChangeLogDto.setReservationCd(rDto.getReservationCd());
        //履歴番号
        reservationChangeLogDto.setReservationChangeLogNo(changeLogNo);
        //予約年月日
        reservationChangeLogDto.setReservationDate(rDto.getReservationDate());
        //開始時間
        reservationChangeLogDto.setReservationStartTime(rDto.getReservationStartTime());
        //終了時間
        reservationChangeLogDto.setReservationEndTime(rDto.getReservationEndTime());
        //会員番号
        reservationChangeLogDto.setKaiinNo(rDto.getKaiinNo());
        //顧客名（姓）
        reservationChangeLogDto.setKyaNameSei(rDto.getKyaNameSei());
        //顧客名（名）
        reservationChangeLogDto.setKyaNameMei(rDto.getKyaNameMei());
        //担当者ID
        reservationChangeLogDto.setTantouId(rDto.getTantouId());
        //担当者名
        HansokuUserDto hansokuUserDto = this.hansokuUserDao.selectById(rDto.getCompanyCd(), rDto.getTantouId());
        if (hansokuUserDto != null && !GrStr.isBlank(hansokuUserDto.getHaUserName())) {
        	reservationChangeLogDto.setTantouName(hansokuUserDto.getHaUserName());
        }
        //登録ユーザ
        reservationChangeLogDto.setRegUser(kokyakuDto.getKokyakuCd().toString());
        //登録日付
        reservationChangeLogDto.setRegDate(GrDate.getSysTimestamp());
        //更新ユーザ
        reservationChangeLogDto.setUpdUser(kokyakuDto.getKokyakuCd().toString());
        //更新日付
        reservationChangeLogDto.setTimestamp(GrDate.getSysTimestamp());

        //操作区分
        reservationChangeLogDto.setOperationKbn(operationKbn);
        //操作端末
        reservationChangeLogDto.setOperationTermId(HmConst.POS_SERVER_TERM_ID);

		this.reservationChangeLogDao.insert(reservationChangeLogDto);


		//予約変更履歴（明細）
		if (goodsTantouReservationDetailsDtoItems != null) {

    		for (ReservationDetailsDto reservationDetailsDto : goodsTantouReservationDetailsDtoItems) {

    			//削除なら登録しない
    			if (reservationDetailsDto.isDeleteFlag()) {
    				continue;
    			}

    			ReservationDetailsChangeLogDto reservationDetailsChangeLogDto = new ReservationDetailsChangeLogDto();

    			//会社コード
                reservationDetailsChangeLogDto.setCompanyCd(rDto.getCompanyCd());
                //店舗コード
                reservationDetailsChangeLogDto.setOfficeCd(rDto.getOfficeCd());
                //端末ID
                reservationDetailsChangeLogDto.setTermId(rDto.getTermId());
                //予約コード
                reservationDetailsChangeLogDto.setReservationCd(rDto.getReservationCd());
                //予約明細コード
                reservationDetailsChangeLogDto.setReservationDetailsCd(reservationDetailsDto.getReservationDetailsCd());
                //履歴番号
                reservationDetailsChangeLogDto.setReservationChangeLogNo(changeLogNo);
                //商品ID
                reservationDetailsChangeLogDto.setGoodsId(reservationDetailsDto.getGoodsId());

                GoodsDetailsDto goodsDetailsDto = this.goodsDetailsDao.selectByGoodsId(rDto.getCompanyCd(), rDto.getOfficeCd(), reservationDetailsDto.getGoodsId());
                if (goodsDetailsDto != null) {
                    //商品名
                    reservationDetailsChangeLogDto.setGoodsName(goodsDetailsDto.getGdsGoodsName());
                    //予約時商品金額(税込)
                    reservationDetailsChangeLogDto.setReservationGoodsPrice(goodsDetailsDto.getGddGoodsPrice());
                    //価格入力フラグ
                    reservationDetailsChangeLogDto.setReservationPriceInputFlg(goodsDetailsDto.isGddPriceInputFlg());
                }

                //その他商品番号
                reservationDetailsChangeLogDto.setReservationOtherGoodsNo(0);
                //数量
                reservationDetailsChangeLogDto.setReservationGoodsAmount(1);
                //登録ユーザ
                reservationDetailsChangeLogDto.setRegUser(kokyakuDto.getKokyakuCd().toString());
                //登録日付
                reservationDetailsChangeLogDto.setRegDate(GrDate.getSysTimestamp());
                //更新ユーザ
                reservationDetailsChangeLogDto.setUpdUser(kokyakuDto.getKokyakuCd().toString());
                //更新日付
                reservationDetailsChangeLogDto.setTimestamp(GrDate.getSysTimestamp());
                //操作端末
                reservationDetailsChangeLogDto.setOperationTermId(HmConst.POS_SERVER_TERM_ID);

                this.reservationDetailsChangeLogDao.insert(reservationDetailsChangeLogDto);
    		}
		}

		//予約変更履歴（販売済コースチケット明細）
		if (selectedSalesCourseTicketsDetailsDtoItems != null) {
    		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItems) {

    			SalesCourseTicketsDetailsChangeLogDto salesCourseTicketsDetailsChangeLogDto = new SalesCourseTicketsDetailsChangeLogDto();

    			//会社コード
                salesCourseTicketsDetailsChangeLogDto.setCompanyCd(rDto.getCompanyCd());
                //予約した店舗コード
                salesCourseTicketsDetailsChangeLogDto.setOfficeCd(rDto.getOfficeCd());
                //予約した端末ID
                salesCourseTicketsDetailsChangeLogDto.setTermId(rDto.getTermId());
                //予約コード
                salesCourseTicketsDetailsChangeLogDto.setReservationCd(rDto.getReservationCd());
                //販売チケット番号
                salesCourseTicketsDetailsChangeLogDto.setSalesCourseTicketsNo(salesCourseTicketsDetailsDto.getSalesCourseTicketsNo());
                //回目
                salesCourseTicketsDetailsChangeLogDto.setSalesRoundNo(salesCourseTicketsDetailsDto.getSalesRoundNo());
                //履歴番号
                salesCourseTicketsDetailsChangeLogDto.setReservationChangeLogNo(changeLogNo);
                //商品ID
                salesCourseTicketsDetailsChangeLogDto.setGoodsId(salesCourseTicketsDetailsDto.getGoodsId());
                //商品名
                salesCourseTicketsDetailsChangeLogDto.setGoodsName(salesCourseTicketsDetailsDto.getGoodsName());
                //販売時施術名称
                salesCourseTicketsDetailsChangeLogDto.setCtdName(salesCourseTicketsDetailsDto.getCtdName());
                //登録ユーザ
                salesCourseTicketsDetailsChangeLogDto.setRegUser(kokyakuDto.getKokyakuCd().toString());
                //登録日付
                salesCourseTicketsDetailsChangeLogDto.setRegDate(GrDate.getSysTimestamp());
                //更新ユーザ
                salesCourseTicketsDetailsChangeLogDto.setUpdUser(kokyakuDto.getKokyakuCd().toString());
                //更新日付
                salesCourseTicketsDetailsChangeLogDto.setTimestamp(GrDate.getSysTimestamp());
                //操作端末
                salesCourseTicketsDetailsChangeLogDto.setOperationTermId(HmConst.POS_SERVER_TERM_ID);

                this.salesCourseTicketsDetailsChangeLogDao.insert(salesCourseTicketsDetailsChangeLogDto);

    		}
		}
	}

	/**
	 * // LiveMembers商品価格表示区分 取得
	 * @param officeCd
	 * @return LiveMembers商品価格表示区分
	 */
	public String getLmGoodsPriceTaxKbn(Integer officeCd) {
		return officeDao.selectById(officeCd).getLmGoodsDispTaxKbn();
	}
}
