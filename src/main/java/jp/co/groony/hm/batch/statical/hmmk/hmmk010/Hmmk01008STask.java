package jp.co.groony.hm.batch.statical.hmmk.hmmk010;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmMailSender;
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
 * 予約受付 メール送信バッチ
 * @author kakuta
 */
public abstract class Hmmk01008STask extends hmmk010STask {

	private static Logger clog = Logger.getLogger(Hmmk01008STask.class);

//	/**
//	 * 会社DAO
//	 */
//	public CompanyDao companyDao;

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

//	/**
//	 * 商品明細 Dao
//	 */
//	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 販売済コースチケット明細 Dao
	 */
	public SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

	/**
	 * メール送信クラス
	 */
	public HmMailSender hmMailSender;

//	/**
//	 * システム共通ロジック
//	 */
//	public HmCommonLogic hmCommonLogic;

//	/**
//	 * システム共通プロパティファイルのインスタンス
//	 */
//	public HmProp hmProp;

//	/**
//	 * 商品管理共通ロジック
//	 */
//	public GoodsLogic goodsLogic;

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

//	/**
//	 * メールに表示する店舗名の設定により店舗名を返す
//	 *
//	 * @param officeDto
//	 * @param reservationTextManagementDto
//	 * @return
//	 */
//	private String getShopName(OfficeDto officeDto, ReservationTextManagementDto reservationTextManagementDto) {
//
//		//メールに表示する店舗名 1:店舗名のみ、2:会社名 店舗名、3:会社名のみ
//		int mailTenpoNameKbn = 1;
//		if (reservationTextManagementDto != null && reservationTextManagementDto.getMailTenpoNameKbn() != null) {
//			mailTenpoNameKbn = reservationTextManagementDto.getMailTenpoNameKbn();
//		}
//
//		//店舗名
//		String shopName = "";
//		String coKaiinSyaMei = "";
//		String ofName = "";
//		if (officeDto != null) {
//			coKaiinSyaMei = GrStr.nullChanged(this.getKaiinSyaMei(officeDto.getCompanyCd()), "");
//			ofName = GrStr.nullChanged(officeDto.getOfName(), "");
//		}
//
//		shopName = ofName;
//		switch (mailTenpoNameKbn) {
//		//店舗名のみ
//		case 1:
//			break;
//		//会社名 店舗名
//		case 2:
//			shopName = coKaiinSyaMei + " " + ofName;
//			break;
//		//会社名のみ
//		case 3:
//			shopName = coKaiinSyaMei;
//			break;
//		}
//
//		return shopName;
//	}

	/**
	 * メール送信処理
	 *
	 */
	public void sendMail() throws IOException {
		clog.info("■■■■■予約受付 メール送信START■■■■■");

		//メールを送る予約を取得
		List<ReservationDto> reservationList = this.reservationDao.selectReservationSendMail();
		//件名
		String subjectBase = this.hmCommonLogic.getStrParam(null, null, "hmmk01008.kaiin.mail.subject");
		//本文
		String textBase = this.hmCommonLogic.getStrParam(null, null, "hmmk01008.kaiin.mail.body");
		//送信者アドレス
		String fromMaddBase = this.hmCommonLogic.getStrParam(null, null, "hmmk01008.mail.from.address");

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

		clog.info("■■■■■予約受付 メール送信END■■■■■");
	}

//	/**
//	 * メッセージのキーワード置き換え
//	 * @author shirokawa
//	 *
//	 * @param message
//	 * @param officeDto
//	 * @param kokyakuDto
//	 * @param reservationDto
//	 * @param reservationDetailsList
//	 * @param salesCourseTicketsDetailsDtoList
//	 * @param displayServiceTimeFlg  true:Livemembers予約画面に施術目安時間を表示
//	 * @param displayServicePriceFlg true:Livemembers予約画面に料金を表示
//	 * @param shopName メールに表示する店舗名
//	 * @return
//	 */
//	protected String replaceMessage(
//			String message, OfficeDto officeDto, KokyakuDto kokyakuDto,
//			ReservationDto reservationDto, List<ReservationDetailsDto> reservationDetailsList, List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoList,
//			boolean displayServiceTimeFlg, boolean displayServicePriceFlg, String shopName) throws IOException {
//
//		if (message == null) {
//			return null;
//		}
//
//		message = message.replace("{shopName}", shopName);
//
//		if (officeDto != null) {
//
//			//message = message.replace("{coKaiinSyaMei}", GrStr.nullChanged(this.getKaiinSyaMei(officeDto.getCompanyCd()), ""));
//			//message = message.replace("{ofName}", GrStr.nullChanged(officeDto.getOfName(), ""));
//			message = message.replace("{ofTel1}", GrStr.nullChanged(officeDto.getOfTel1(), ""));
//			message = message.replace("{ofAddName}",
//					GrStr.nullChanged(hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), ""));
//			message = message.replace("{ofAddress1}", GrStr.nullChanged(officeDto.getOfAddress1(), ""));
//			message = message.replace("{ofAddress2}", GrStr.nullChanged(officeDto.getOfAddress2(), ""));
//			message = message.replace("{ofAddress3}", GrStr.nullChanged(officeDto.getOfAddress3(), ""));
//		}
//
//		if (kokyakuDto != null) {
//			message = message.replace("{kyaName}", GrStr.nullChanged(kokyakuDto.getKyaName(), ""));
//			message = message.replace("{kyaNameSei}", GrStr.nullChanged(kokyakuDto.getKyaNameSei(), ""));
//			message = message.replace("{kaiinNo}", GrStr.nullChanged(kokyakuDto.getKyaPublicKaiinNo(), ""));
//
//			String kloginUrl = null;
//			if (kokyakuDto.getCompanyCd() != null && kokyakuDto.getCompanyCd() != null)
//				kloginUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) +
//					"klogin/" + kokyakuDto.getCompanyCd() + "/" + kokyakuDto.getKokyakuCd() + "/";
//			message = message.replace("{kloginUrl}", GrStr.nullChanged(kloginUrl, ""));
//
//		}
//
//		if(reservationDto != null){
//			message = message.replace("{reservationDate}", GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/M/d"));
//
//			//予約開始時間
//			String reservationStartTime = GrDate.timestampToStr(reservationDto.getReservationStartTime(), "H:mm");
//
//			//施術時間、合計金額の表示
//			//合計金額も{reservationStartTime}に表示する。（非表示の時に改行を出さないため）
//			//施術時間の表示
//			if (displayServiceTimeFlg) {
//				reservationStartTime += "-" + GrStr.nullChanged(GrDate.timestampToStr(reservationDto.getReservationEndTime(), "H:mm"),"");
//				reservationStartTime += "\n" + "※終了時間は目安となります";
//			} else {
//				reservationStartTime += "～";
//			}
//
//			//合計金額の表示
//			if (displayServicePriceFlg) {
//
//				List<String> goodsIdList = new ArrayList<String>();
//
//				boolean priceInputFlg = false;
//				if(null != reservationDetailsList) {
//					for(ReservationDetailsDto rsvDetailsDto : reservationDetailsList) {
//
//						//商品のみを追加していく
//						goodsIdList.add(rsvDetailsDto.getGoodsId());
//					}
//				}
//				if (goodsIdList.size() > 0) {
//					priceInputFlg = this.isCountPriceInputFlg(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), goodsIdList);
//				} else {
//					priceInputFlg = false;
//				}
//
//				NumberFormat nfNum = NumberFormat.getNumberInstance();
//				reservationStartTime += "\n\n" + "■合計金額：\n" + nfNum.format(this.getServiceTotalPrice(reservationDetailsList)) + " 円";
//
//				//会計時金額入力の商品有り
//				if (priceInputFlg) {
//					reservationStartTime += "\n※別途追加料金が発生します";
//				}
//			}
//
//			message = message.replace("{reservationStartTime}", reservationStartTime);
//			message = message.replace("{reservationEndTime}", GrDate.timestampToStr(reservationDto.getReservationEndTime(), "H:mm"));
//			message = message.replace("{tantouName}", GrStr.nullChanged(reservationDto.getTantouName(), "指名なし") );
//		}
//
//		if(reservationDetailsList != null){
//			String serviceList = "";
//			if (reservationDetailsList != null) {
//    			for (ReservationDetailsDto reservationDetailsDto : reservationDetailsList) {
//    				serviceList += GrStr.nullChanged(reservationDetailsDto.getGoodsName(), "") + "\n";
//    			}
//			}
//
//			if(salesCourseTicketsDetailsDtoList != null) {
//				for(SalesCourseTicketsDetailsDto ticket : salesCourseTicketsDetailsDtoList) {
//					serviceList += GrStr.nullChanged(ticket.getCtdName(), "") + "\n";
//				}
//			}
//
//			if(GrStr.isBlank(serviceList)) {
//				serviceList = "未定";	// 未定
//			}
//
//			message = message.replace("{serviceList}", serviceList);
//		}
//
//		return message;
//	}

//	/**
//	 * 会社コードから会員向け会社名
//	 *
//	 * @param companyCd
//	 * @return 会員向け会社名（未設定の場合は会社名）
//	 */
//	public String getKaiinSyaMei(Integer companyCd) {
//
//		CompanyDto companyDto = this.companyDao.selectById(companyCd);
//
//		return (companyDto == null || GrStr.isBlank(companyDto.getCoKaiinSyaMei()) ) ? companyDto.getCoSyaMei() : companyDto.getCoKaiinSyaMei();
//	}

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

//	/**
//	 * 合計金額を取得する
//	 * @param rsvDetailsList
//	 * @return
//	 */
//	private Integer getServiceTotalPrice(List<ReservationDetailsDto> rsvDetailsList) {
//		BigDecimal bdPrice = new BigDecimal(0);
//		GoodsDetailsDto dtoGoods  = null;
//
//		if(rsvDetailsList != null){
//			for(ReservationDetailsDto detail : rsvDetailsList) {
//				dtoGoods = goodsDetailsDao.selectById(detail.getCompanyCd(), detail.getGoodsId(), detail.getOfficeCd());
//				if(dtoGoods != null && null != dtoGoods.getGddGoodsPrice()) {
//					// 税込価格を取得
//					Integer value = goodsLogic.getTaxInPrice(detail.getCompanyCd(), detail.getGoodsId(), detail.getOfficeCd());
//					bdPrice = bdPrice.add(new BigDecimal(value));
//				}
//			}
//		}
//		return bdPrice.intValue();
//	}

//	/**
//	 * 引数の商品リストの中で金額が「会計時に入力」の商品があればtrue
//	 *
//	 * @param companyCd
//	 * @param officeCd
//	 * @param goodsIdList
//	 * @return
//	 */
//	private boolean isCountPriceInputFlg(Integer companyCd, Integer officeCd, List<String> goodsIdList) {
//		int cnt = goodsDetailsDao.selectCountPriceInputFlg(companyCd, officeCd, goodsIdList);
//		if (cnt == 0) {
//			return false;
//		} else {
//			return true;
//		}
//	}
}
