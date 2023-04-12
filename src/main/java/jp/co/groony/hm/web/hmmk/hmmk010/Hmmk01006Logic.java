/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 予約取消確認
 *
 * @author kakuta
 *
 */
public class Hmmk01006Logic extends Hmmk010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	public HmMailSender hmMailSender;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/***
	 * 予約キャンセル処理
	 *
	 * @param reservationDto 予約DTO
	 * @throws Exception
	 */
	public void cancelReservation(Hmmk01006Page page, KokyakuLoginDto kokyakuLoginDto) throws Exception {

		page.reservationDto.setTantouName(page.tantouName);	// 担当スタッフ名を設定 メール送信で使用するため

		List<SalesCourseTicketsDetailsDto> courseTicketList =
				this.salesCourseTicketsDetailsDao.selectByreservationCd(
						page.reservationDto.getCompanyCd(), page.reservationDto.getOfficeCd(), page.reservationDto.getTermId(),
						page.reservationDto.getReservationCd());
		
		// Fetch monthly membership fee tickets by salesReservationCd
		List<SalesMonthlyMembershipFeeTicketsDto> monthlyMembershipFeeTicketsList = 
				this.salesMonthlyMembershipFeeTicketsDao.selectBySalesReservationCd(
						page.reservationDto.getCompanyCd(), page.reservationDto.getOfficeCd(), page.reservationDto.getTermId(),
						page.reservationDto.getReservationCd());

		KokyakuDto kokyakuDto =
			this.kokyakuDao.selectByCompanyKokyaku(kokyakuLoginDto.getCompanyCd(), kokyakuLoginDto.getKokyakuCd());

		//他の顧客の予約取消しないようにシステム会員番号が一致しているかチェック
		if (!kokyakuLoginDto.getKyaKaiinNo().equals(page.reservationDto.getKaiinNo())) {
			throw new SRuntimeException("Eapp5033");
		}

		this.reservationDao.delete(page.reservationDto);

		// コースチケットの予約取り消し
		this.salesCourseTicketsDetailsDao.updateCancelReservation(
				page.reservationDto.getCompanyCd(), page.reservationDto.getOfficeCd(), page.reservationDto.getTermId(), page.reservationDto.getReservationCd());
		
		// Restore monthly membership fee ticket reservation information
		this.salesMonthlyMembershipFeeTicketsDao.updateCancelReservation(
				page.reservationDto.getCompanyCd(), page.reservationDto.getOfficeCd(), page.reservationDto.getTermId(), page.reservationDto.getReservationCd());

		//明細から商品以外のデータを除外（page.serviceItemsに、コースチケット利用も入っているので除外）
		List<ReservationDetailsDto> reservationDetailsList = new ArrayList<ReservationDetailsDto>();
		if (page.serviceItems != null) {
    		for (ReservationDetailsDto reservationDetailsDto : page.serviceItems) {
    			if (reservationDetailsDto.getReservationDetailsCd() != null) {
    				reservationDetailsList.add(reservationDetailsDto);
    			}
    		}
		}

		//予約変更履歴
		this.insertReservationChangeLog(3, page.reservationDto, reservationDetailsList, courseTicketList, kokyakuDto);

		//予約削除を明示的にコミットする。
		page.userTransaction.commit();
		page.userTransaction.begin();

		try {
			Hmmk01006Page.clog.info("予約削除：" +
					" 会社コード = " + page.reservationDto.getCompanyCd() +
					" 店舗コード = " + page.reservationDto.getOfficeCd() +
					" 端末ID = " + page.reservationDto.getTermId() +
					" 予約コード = " + page.reservationDto.getReservationCd() +
					" 開始時間 = " + GrDate.timestampToStr(page.reservationDto.getReservationStartTime(), "yyyy/MM/dd HH:mm") +
					" 顧客コード = " + kokyakuDto.getKokyakuCd() +
					" 会員番号 = " + kokyakuDto.getKyaKaiinNo() );
		} catch (Exception ex) {
			Hmmk01006Page.clog.error("予約登録ログ出力でException発生", ex);
		}

		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(page.reservationDto.getCompanyCd(), page.reservationDto.getOfficeCd());

		ReservationTextManagementDto reservationTextManagementDto = this.reservationTextManagementDao.selectById(page.reservationDto.getCompanyCd(), page.reservationDto.getOfficeCd());

		//メールに表示する店舗名 1:店舗名のみ、2:会社名 店舗名、3:会社名のみ
		int mailTenpoNameKbn = 1;
		if (reservationTextManagementDto != null && reservationTextManagementDto.getMailTenpoNameKbn() != null) {
			mailTenpoNameKbn = reservationTextManagementDto.getMailTenpoNameKbn();
		}

		//店舗名
		String shopName = "";
		String coKaiinSyaMei = "";
		String ofName = "";
		if (officeDto != null) {
			coKaiinSyaMei = GrStr.nullChanged(this.getKaiinSyaMei(officeDto.getCompanyCd()), "");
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

		try {
			//予約取消メール送信（店舗向け）
			this.sendMailTenpo(officeDto,  kokyakuDto, page.reservationDto, page.serviceItems, courseTicketList,
					page.displayServicePriceFlg, page.serviceTotalPrice, page.priceInputFlg, shopName);
		} catch (Exception ex) {
			Hmmk01006Page.clog.error("店舗への予約確認メール送信でException発生", ex);
		}

		//予約取消メール送信（会員向け）
		this.sendMailKaiin(officeDto,  kokyakuDto, page.reservationDto, page.serviceItems, courseTicketList,
				page.displayServiceTimeFlg, page.displayServicePriceFlg, page.serviceTotalPrice, page.priceInputFlg, shopName, page.lmGoodsDispTaxKbn, page.serviceTotalPriceIncludeTax);
	}

	/**
	 * 予約取消メール送信（会員向け）
	 *
	 * @param officeDto
	 * @param kokyakuDto
	 * @param reservationDto
	 * @param reservationDetailsList
	 * @param selectedSalesCourseTicketsDetailsDtoItems
	 * @param displayServiceTimeFlg
	 * @param displayServicePriceFlg
	 * @param priceInputFlg
	 * @param shopName メールに表示する店舗名
	 */
	public void sendMailKaiin(
		OfficeDto officeDto,
		KokyakuDto kokyakuDto,
		ReservationDto reservationDto,
		List<ReservationDetailsDto> reservationDetailsList,
		List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems,
		boolean displayServiceTimeFlg,
		boolean displayServicePriceFlg,
		int serviceTotalPrice,
		boolean priceInputFlg,
		String shopName,
		String lmGoodsDispTaxKbn,
		int serviceTotalPriceIncludeTax
		) {

		if (GrStr.isBlank(kokyakuDto.getKyaMailAddress())) return;

		//--------------------
		//メール送信
		//--------------------
		//本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		//送信先
		String sendMadd = kokyakuDto.getKyaMailAddress();
		//件名
		String subject = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML01003_KAIIN_MAIL_SUBJECT_DELETE); //hmmk01003.kaiin.mail.subject.delete
		subject = this.replaceKaiinMessage(subject, officeDto, kokyakuDto, reservationDto, reservationDetailsList,
				selectedSalesCourseTicketsDetailsDtoItems, displayServiceTimeFlg, displayServicePriceFlg,
				serviceTotalPrice, priceInputFlg, shopName, lmGoodsDispTaxKbn, serviceTotalPriceIncludeTax);
		//本文
		String text = this.hmCommonLogic.getStrParam(null, null, HmConst.HMMK01003_KAIIN_MAIL_BODY_DELETE); //hmmk01003.kaiin.mail.body.delete
		text = this.replaceKaiinMessage(text, officeDto, kokyakuDto, reservationDto, reservationDetailsList,
				selectedSalesCourseTicketsDetailsDtoItems, displayServiceTimeFlg, displayServicePriceFlg,
				serviceTotalPrice, priceInputFlg, shopName, lmGoodsDispTaxKbn, serviceTotalPriceIncludeTax);

		//送信者アドレス
		String fromMadd = this.hmCommonLogic.getStrParam(null, null, HmConst.HMMK01003_MAIL_FROM_ADDRESS); //hmmk01003.mail.from.address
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
	 * 予約取消メール送信（店舗向け）
	 *
	 * @param officeDto
	 * @param kokyakuDto
	 * @param reservationDto
	 * @param reservationDetailsList
	 * @param courseTicketList
	 * @param displayServicePriceFlg true:Livemembers予約画面に料金を表示
	 * @param serviceTotalPrice
	 * @param priceInputFlg
	 * @param shopName メールに表示する店舗名
	 */
	public void sendMailTenpo(
		OfficeDto officeDto,
		KokyakuDto kokyakuDto,
		ReservationDto reservationDto,
		List<ReservationDetailsDto> reservationDetailsList,
		List<SalesCourseTicketsDetailsDto> courseTicketList,
		boolean displayServicePriceFlg,
		int serviceTotalPrice,
		boolean priceInputFlg,
		String shopName
		) {

		if (GrStr.isBlank(officeDto.getOfMail())) return;

		//--------------------
		//メール送信
		//--------------------
		//本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		//送信先
		String sendMadd = officeDto.getOfMail();
		//件名
		String subject = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML01003_TENPO_MAIL_SUBJECT_DELETE); //hmmk01003.tenpo.mail.subject.delete
		//本文
		String text = this.hmCommonLogic.getStrParam(null, null, HmConst.HMMK01003_TENPO_MAIL_BODY_DELETE); //hmmk01003.tenpo.mail.body.delete
		text = this.replaceTenpoMessage(text, officeDto, kokyakuDto, reservationDto, reservationDetailsList, courseTicketList,
				displayServicePriceFlg, serviceTotalPrice, priceInputFlg, shopName);

		//送信者アドレス
		String fromMadd = this.hmCommonLogic.getStrParam(null, null, HmConst.HMMK01003_MAIL_FROM_ADDRESS ); //hmmk01003.mail.from.address
		//送信者表示名
		String fromName = this.hmCommonLogic.getStrParam(null, null, HmConst.HMMK01003_TENPO_MAIL_FROM_NAME_DELETE); //hmmk01003.tenpo.mail.from.name.delete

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

}

