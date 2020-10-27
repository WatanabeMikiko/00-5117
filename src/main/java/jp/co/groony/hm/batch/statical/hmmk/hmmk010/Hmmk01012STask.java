package jp.co.groony.hm.batch.statical.hmmk.hmmk010;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.ReservationDetailsDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;

/**
 * 予約変更通知 メール送信バッチ
 * @author shirokawa
 */
public abstract class Hmmk01012STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmmk01012STask.class);

	/**
	 * 会社DAO
	 */
	public CompanyDao companyDao;

	/**
	 * 予約Dao
	 */
	public ReservationDao reservationDao;

	/**
	 * 予約詳細Dao
	 */
	public ReservationDetailsDao reservationDetailsDao;

	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 顧客マスタDao
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 予約ページ設定Dao
	 */
	public ReservationTextManagementDao reservationTextManagementDao;

	/**
	 * メール送信クラス
	 */
	public HmMailSender hmMailSender;

	/**
	 * システム共通ロジック
	 */
	public HmCommonLogic hmCommonLogic;

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public HmProp hmProp;

	/**
	 * バッチ処理の実行
	 * @throws Exception
	 */
	public void executeTask() {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {
			this.sendMail();
		}catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
	}

	/**
	 * ダミーメソッド
	 * DBのトランザクションをautocommitにさせるため
	 *
	 */
	public void dummyProc(){

	}

	/**
	 * メールに表示する店舗名の設定により店舗名を返す
	 *
	 * @param officeDto
	 * @param reservationTextManagementDto
	 * @return
	 */
	private String getShopName(OfficeDto officeDto, ReservationTextManagementDto reservationTextManagementDto) {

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

		return shopName;
	}

	/**
	 * メール送信処理
	 *
	 */
	public void sendMail() throws IOException {
		clog.info("■■■■■予約変更通知 メール送信START■■■■■");

		//メールを送る予約を取得
		List<ReservationDto> reservationList = this.reservationDao.selectReservationByUpdateFlag();

		ReservationTextManagementDto reservationTextManagementDto = null;
		for(ReservationDto reservationDto : reservationList){

			OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(reservationDto.getCompanyCd(), reservationDto.getOfficeCd());
			KokyakuDto kokyakuDto = this.kokyakuDao.selectByKaiinNo(reservationDto.getCompanyCd(), reservationDto.getKaiinNo());

			reservationTextManagementDto = this.reservationTextManagementDao.selectById(reservationDto.getCompanyCd(), reservationDto.getOfficeCd());

			//店舗名
			String shopName = this.getShopName(officeDto, reservationTextManagementDto);

			List<ReservationDetailsDto> reservationDetailsList =
				this.reservationDetailsDao.selectByReservation(
						reservationDto.getCompanyCd(),
						reservationDto.getOfficeCd(),
						reservationDto.getTermId(),
						reservationDto.getReservationCd());

			//--------------------
			//メール送信
			//--------------------

			//本システムのSMTPサーバ情報を設定
			this.hmMailSender.setSmtpSvrInfo();

			//送信先
			String sendMadd = reservationDto.getKyaMailAddress();

			//件名
			String subject = this.hmCommonLogic.getStrParam(null, null, "hmmk01012.kaiin.mail.subject");
			subject = this.replaceMessage(subject, officeDto, kokyakuDto, reservationDto, reservationDetailsList, shopName);
			//本文
			String text = this.hmCommonLogic.getStrParam(null, null, "hmmk01012.kaiin.mail.body");
			text = this.replaceMessage(text, officeDto, kokyakuDto, reservationDto, reservationDetailsList, shopName);
			//送信者アドレス
			String fromMadd = this.hmCommonLogic.getStrParam(null, null, "hmmk01012.mail.from.address");
			//送信者表示名
			String fromName = shopName;

			//送信先
			List<String> sendToList = new ArrayList<String>();
			sendToList.add(sendMadd);

			//送信情報設定
			this.hmMailSender.setSendMailInfo(subject, text, sendToList, fromMadd, fromName, null, null, null);
			//送信
			this.hmMailSender.sendSimpleMail();

			//メール送信後、変更通知フラグをオフにし、変更前の担当者IDに現在の担当者IDを設定する
			reservationDto.setUpdateFlag(false);
			reservationDto.setOriginalTantouId(reservationDto.getTantouId());
			reservationDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
			this.reservationDao.update(reservationDto);
		}

		clog.info("■■■■■予約変更通知 メール送信END■■■■■");
	}

	/**
	 * メッセージのキーワード置き換え
	 * @author shirokawa
	 *
	 * @param message
	 * @param officeDto
	 * @param kokyakuDto
	 * @param reservationDto
	 * @param reservationDetailsList
	 * @param shopName メールに表示する店舗名
	 * @return
	 */
	protected String replaceMessage(
			String message, OfficeDto officeDto, KokyakuDto kokyakuDto,
			ReservationDto reservationDto, List<ReservationDetailsDto> reservationDetailsList, String shopName) throws IOException {

		if (message == null) {
			return null;
		}

		message = message.replace("{shopName}", shopName);

		if (officeDto != null) {

			//message = message.replace("{coKaiinSyaMei}", GrStr.nullChanged(this.getKaiinSyaMei(officeDto.getCompanyCd()), ""));
			//message = message.replace("{ofName}", GrStr.nullChanged(officeDto.getOfName(), ""));
			message = message.replace("{ofTel1}", GrStr.nullChanged(officeDto.getOfTel1(), ""));
			message = message.replace("{ofAddName}",
					GrStr.nullChanged(hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), ""));
			message = message.replace("{ofAddress1}", GrStr.nullChanged(officeDto.getOfAddress1(), ""));
			message = message.replace("{ofAddress2}", GrStr.nullChanged(officeDto.getOfAddress2(), ""));
			message = message.replace("{ofAddress3}", GrStr.nullChanged(officeDto.getOfAddress3(), ""));
		}

		if (kokyakuDto != null) {
			message = message.replace("{kyaName}", GrStr.nullChanged(kokyakuDto.getKyaName(), ""));
//			message = message.replace("{kyaNameSei}", GrStr.nullChanged(kokyakuDto.getKyaNameSei(), ""));
			message = message.replace("{kaiinNo}", GrStr.nullChanged(kokyakuDto.getKyaPublicKaiinNo(), ""));

			String kloginUrl = null;
			if (kokyakuDto.getCompanyCd() != null && kokyakuDto.getCompanyCd() != null)
				kloginUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) +
					"klogin/" + kokyakuDto.getCompanyCd() + "/" + kokyakuDto.getKokyakuCd() + "/";
			message = message.replace("{kloginUrl}", GrStr.nullChanged(kloginUrl, ""));

		}

		if(reservationDto != null){
			message = message.replace("{reservationDate}", GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/M/d"));
			message = message.replace("{reservationStartTime}", GrDate.timestampToStr(reservationDto.getReservationStartTime(), "H:mm"));
			message = message.replace("{reservationEndTime}", GrDate.timestampToStr(reservationDto.getReservationEndTime(), "H:mm"));
			message = message.replace("{tantouName}", GrStr.nullChanged(reservationDto.getTantouName(), "") );
			message = message.replace("{originalTantouName}", GrStr.nullChanged(reservationDto.getOriginalTantouName(), "") );
		}

		if(reservationDetailsList != null){
			String serviceList = "";
			for (ReservationDetailsDto reservationDetailsDto : reservationDetailsList) {
				serviceList += GrStr.nullChanged(reservationDetailsDto.getGoodsGroupName(), "") + "\n";
			}
			message = message.replace("{serviceList}", serviceList);
		}

		return message;
	}

	/**
	 * 会社コードから会員向け会社名
	 *
	 * @param companyCd
	 * @return 会員向け会社名（未設定の場合は会社名）
	 */
	public String getKaiinSyaMei(Integer companyCd) {

		CompanyDto companyDto = this.companyDao.selectById(companyCd);

		return (companyDto == null || GrStr.isBlank(companyDto.getCoKaiinSyaMei()) ) ? companyDto.getCoSyaMei() : companyDto.getCoKaiinSyaMei();
	}

	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint( Exception e ){
		clog.error("############################################################");
		clog.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i=0, n=elements.length; i<n; i++) {
			clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
				elements[i].getMethodName()+"()");
		}
		clog.error("############################################################");
	}

}
