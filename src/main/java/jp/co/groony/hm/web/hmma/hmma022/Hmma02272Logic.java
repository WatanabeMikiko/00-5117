package jp.co.groony.hm.web.hmma.hmma022;


import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.web.hmma.hmma021.Hmma021Logic;
import jp.co.groony.util.GrDate;

/**
 * 予約一覧 ロジック
 * AMサロン様カスタマイズ
 * @author shirokawa
 */
public class Hmma02272Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * Hmma02272予約一覧集計DaoAMサロン様カスタマイズ
	 */
	public Hmma02272ReservationListDao hmma02272ReservationListDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 予約一覧集計
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	public  List<Hmma02272ReservationListDto> selectReservationList(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate){

		List<Hmma02272ReservationListDto> reservationList = this.hmma02272ReservationListDao.selectHmma02272ReservationList(companyCd, officeCd, startDate, endDate);

		for(Hmma02272ReservationListDto dto : reservationList) {

			//表示用予約ID
			dto.setReservationIdDisp(dto.getOfficeCd().toString() + "-" + dto.getTermId() + "-" + dto.getReservationCd().toString());

			//表示用年齢
			if(dto.getKyaBirthday() != null) {
				dto.setKyaAgeDisp(Integer.valueOf(GrDate.getAgeFromBirthDay(dto.getKyaBirthday(), GrDate.getSysDate())).toString());
			}else {
				dto.setKyaAgeDisp("-");
			}

			//表示用入金金額
			dto.setDepositDisp(
					dto.getSadSaleProceedsCash() + dto.getSadSaleProceedsCredit() + dto.getSadSaleProceedsTicket() +
					dto.getReceivableCash() + dto.getReceivableCredit() + dto.getReceivableTicket());

			//表示用来店
			if(dto.isCompletedFlag()) {
				dto.setVisitDisp("〇");
			}else {
				if(GrDate.compareToTimestamp(GrDate.rdownTimestamp(GrDate.getSysTimestamp(), GrDate.HOUR), GrDate.rdownTimestamp(dto.getReservationDate(), GrDate.HOUR)) < 0) {
					dto.setVisitDisp("△");
				}else {
					dto.setVisitDisp("×");
				}
			}

			//表示用支払い状況
			if(dto.getSadSaleProceeds() == 0) {
				dto.setPaymentStatusDisp("-");
			}else {
				if(dto.isReceivableCompletedFlg()) {
					dto.setPaymentStatusDisp("入金済み");
				}else {
					dto.setPaymentStatusDisp("未入金");
				}
			}

			//表示用支払い種別
			if(dto.getSadSaleProceeds() == 0) {
				dto.setPaymentTypeDisp("-");
			}else {
				String paymentTypeDisp = "";
				boolean comma = false;
				if( (dto.getSadSaleProceedsCash() + dto.getReceivableCash()) > 0) {
					comma = true;
					paymentTypeDisp += "現金";
				}
				if( (dto.getSadSaleProceedsCredit() + dto.getReceivableCredit()) > 0) {
					if(comma) paymentTypeDisp += ",";
					else comma = true;
					paymentTypeDisp += "カード";
				}
				if( (dto.getSadSaleProceedsTicket() + dto.getReceivableTicket()) > 0) {
					if(comma) paymentTypeDisp += ",";
					else comma = true;
					paymentTypeDisp += "商品券";
				}
				if(dto.getSadSaleProceedsReceivable() > 0) {
					if(comma) paymentTypeDisp += ",";
					else comma = true;
					paymentTypeDisp += "売掛";
				}
				dto.setPaymentTypeDisp(paymentTypeDisp);
			}
		}

		return reservationList;

	}

}
