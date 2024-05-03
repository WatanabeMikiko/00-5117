package jp.co.groony.hm.batch.statical.hmmk.hmmk010;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.ReservationDetailsDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;

/**
 * 予約リマインドメール送信バッチ
 * @author kakuta
 */
public abstract class Hmmk01009STask extends hmmk010STask {

	private static Logger clog = Logger.getLogger(Hmmk01009STask.class);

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
	 * 販売済コースチケット明細 Dao
	 */
	public SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

	/**
	 * メール送信クラス
	 */
	public HmMailSender hmMailSender;

	/**
	 * 会社単位パラメータマスタ
	 */
	public CParamMastDao cParamMastDao;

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
	 * メール送信処理
	 *
	 */
	public void sendMail() throws IOException {
		clog.info("■■■■■予約リマインドメール送信START■■■■■");
		// 対象会社を取得する
		List<Integer> companyCdList = cParamMastDao.selectCompanyCdByParamCdValue(HmConst.HMMK01009_RESERVE_REMIND_MAIL, HmConst.PARAM_ON);
		if (companyCdList != null && companyCdList.size() > 0) {
			String targetcompanyCd = "";
			for (Integer companyCd: companyCdList) {
				if (!"".equals(targetcompanyCd)) {
					targetcompanyCd += ", ";
				}
				targetcompanyCd += String.valueOf(companyCd);
			}
			clog.info("■■■■予約リマインドメール送信対象会社：" + targetcompanyCd + "■■■■");
			sendRemindMail(companyCdList, 1);
			sendRemindMail(companyCdList, 3);
			sendRemindMail(companyCdList, 7);
		}
		clog.info("■■■■■予約リマインドメール送信END  ■■■■■");
	}

	/**
	 *
	 * @param companyCdList
	 * @param days
	 * @throws IOException
	 */
	private void sendRemindMail(List<Integer> companyCdList,Integer days) throws IOException {
		clog.info("■■■■予約" + String.valueOf(days) + "日前メール送信START■■■■");

		//メールを送る予約を取得
		List<ReservationDto> reservationList = this.reservationDao.selectReservationsendRemindMail(companyCdList, days);
		//件名
		String subjectBase = this.hmCommonLogic.getStrParam(null, null, "hmmk01009.kaiin.mail.subject." + String.valueOf(days));
		//本文
		String textBase = this.hmCommonLogic.getStrParam(null, null, "hmmk01009.kaiin.mail.body." + String.valueOf(days));
		//送信者アドレス
		String fromMaddBase = this.hmCommonLogic.getStrParam(null, null, "hmmk01009.mail.from.address");

		ReservationTextManagementDto reservationTextManagementDto = null;
		for(ReservationDto reservationDto : reservationList){

			OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(reservationDto.getCompanyCd(), reservationDto.getOfficeCd());
			KokyakuDto kokyakuDto = this.kokyakuDao.selectByKaiinNo(reservationDto.getCompanyCd(), reservationDto.getKaiinNo());

			List<ReservationDetailsDto> reservationDetailsList =
				this.reservationDetailsDao.selectGoodsByReservation(
						reservationDto.getCompanyCd(),
						reservationDto.getOfficeCd(),
						reservationDto.getTermId(),
						reservationDto.getReservationCd(), true);

			//利用コースチケット
			List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoList =
				this.salesCourseTicketsDetailsDao.selectByreservationCd(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());

			//施術時間、料金の表示設定
        	boolean displayServiceTimeFlg = false;
        	boolean displayServicePriceFlg = false;
			reservationTextManagementDto = this.reservationTextManagementDao.selectById(reservationDto.getCompanyCd(), reservationDto.getOfficeCd());
    		if (reservationTextManagementDto != null) {
            	displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
            	displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
    		} else {
            	displayServiceTimeFlg = false;
            	displayServicePriceFlg = false;
    		}

			//店舗名
			String shopName = this.getShopName(officeDto, reservationTextManagementDto);

			reservationTextManagementDto = null;

			//--------------------
			//メール送信
			//--------------------

			//本システムのSMTPサーバ情報を設定
			this.hmMailSender.setSmtpSvrInfo();

			//送信先
			String sendMadd = reservationDto.getKyaMailAddress();

			//件名
			String subject = subjectBase;
			subject = this.replaceMessage(subject, officeDto, kokyakuDto, reservationDto, reservationDetailsList, salesCourseTicketsDetailsDtoList, false, false, shopName);
			//本文
			String text = textBase;
			text = this.replaceMessage(text, officeDto, kokyakuDto, reservationDto, reservationDetailsList, salesCourseTicketsDetailsDtoList, displayServiceTimeFlg, displayServicePriceFlg, shopName);
			//送信者アドレス
			String fromMadd = fromMaddBase;
			//送信者表示名
			String fromName = shopName;

			//送信先
			List<String> sendToList = new ArrayList<String>();
			sendToList.add(sendMadd);
			try {
				// 送信情報設定
				this.hmMailSender.setSendMailInfo(subject, text, sendToList, fromMadd, fromName, null, null, null);
				// 送信
				this.hmMailSender.sendSimpleMail();
			} catch (Exception e) {
				this.exceptionPrint(e);
			}
		}

		clog.info("■■■■予約" + String.valueOf(days) + "日前メール送信END  ■■■■");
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
