/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationPossibleCountDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.ReservationPossibleCountDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.util.GrDate;

/**
 * LiveMembers設定
 * 金額、施術時間の表示
 *
 * @author ikemoto
 */
public class Hmma090M5Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 予約ページ設定Dao
	 */
	public transient ReservationTextManagementDao reservationTextManagementDao;

	/**
	 * 営業所・店舗などDAO
	 */
	public transient OfficeDao officeDao;

	/**
	 * 予約可能数設定
	 */
	public transient ReservationPossibleCountDao reservationPossibleCountDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 店舗数
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public int getOfficeCnt(Integer companyCd, Integer tenpoGroupNo) {
		return this.officeDao.selectCountByTenpoGroupNo2(companyCd, tenpoGroupNo);
	}

	/**
	 * 店舗ごとLiveMembers料金、施術時間表示設定を取得
	 */
	public List<ReservationTextManagementDto> getReservationTextManagementDtoList(Integer companyCd, Integer tenpoGroupNo, int fromCnt, int toCnt){
		return this.reservationTextManagementDao.selectByTenpoGroupNo(companyCd, tenpoGroupNo, fromCnt, toCnt);
	}

	/**
	 * 更新
	 *
	 * @param page
	 */
	public void update(List<ReservationTextManagementDto> reservationTextManagementItems, String haUserId ) {

		for(ReservationTextManagementDto dto:reservationTextManagementItems){

			ReservationTextManagementDto reservationTextManagementDto =
				this.reservationTextManagementDao.selectById(dto.getCompanyCd(), dto.getOfficeCd());

			if(reservationTextManagementDto == null){
				reservationTextManagementDto = new ReservationTextManagementDto();
				reservationTextManagementDto.setCompanyCd(dto.getCompanyCd());
				reservationTextManagementDto.setOfficeCd(dto.getOfficeCd());

				//会員ページ予約受付
				reservationTextManagementDto.setKaiinPageReservationFlag(dto.isKaiinPageReservationFlag());
				//金額の表示設定
                reservationTextManagementDto.setDisplayServicePriceFlg(dto.isDisplayServicePriceFlg());
				//施術時間の表示設定
				reservationTextManagementDto.setDisplayServiceTimeFlg(dto.isDisplayServiceTimeFlg());
				//電話番号登録
				reservationTextManagementDto.setRequiredKokyakuTel(dto.isRequiredKokyakuTel());
				//予約キャンセル締切時間
				reservationTextManagementDto.setCancelLimitTimeHour(dto.getCancelLimitTimeHour());
				//メールに表示する店舗名
				reservationTextManagementDto.setMailTenpoNameKbn(dto.getMailTenpoNameKbn());
				//新規予約フォーム
				reservationTextManagementDto.setNewReservationFormFlg(dto.isNewReservationFormFlgCol());
				//TOPログインフラグ
				reservationTextManagementDto.setTopLoginFlg(dto.isTopLoginFlg());
				//担当者自動振り分けフラグ
				reservationTextManagementDto.setAutoStaffAssignFlg(dto.isAutoStaffAssignFlg());
				//displayHistoryPriceFlg
				reservationTextManagementDto.setDisplayHistoryPriceFlg(dto.isDisplayHistoryPriceFlg());

            	reservationTextManagementDto.setRegUser(haUserId);
            	reservationTextManagementDto.setRegDate(GrDate.getSysTimestamp());
            	reservationTextManagementDto.setUpdUser(haUserId);
            	reservationTextManagementDto.setTimestamp(GrDate.getSysTimestamp());

				try{
					this.reservationTextManagementDao.insert(reservationTextManagementDto);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}else{

				//会員ページ予約受付
				reservationTextManagementDto.setKaiinPageReservationFlag(dto.isKaiinPageReservationFlag());
				//金額の表示設定
                reservationTextManagementDto.setDisplayServicePriceFlg(dto.isDisplayServicePriceFlg());
				//施術時間の表示設定
				reservationTextManagementDto.setDisplayServiceTimeFlg(dto.isDisplayServiceTimeFlg());
				//電話番号登録
				reservationTextManagementDto.setRequiredKokyakuTel(dto.isRequiredKokyakuTel());
				//予約キャンセル締切時間
				reservationTextManagementDto.setCancelLimitTimeHour(dto.getCancelLimitTimeHour());
				//メールに表示する店舗名
				reservationTextManagementDto.setMailTenpoNameKbn(dto.getMailTenpoNameKbn());
				//新規予約フォーム
				reservationTextManagementDto.setNewReservationFormFlg(dto.isNewReservationFormFlgCol());
				//TOPログインフラグ
				reservationTextManagementDto.setTopLoginFlg(dto.isTopLoginFlg());
				//担当者自動振り分けフラグ
				reservationTextManagementDto.setAutoStaffAssignFlg(dto.isAutoStaffAssignFlg());
				//displayHistoryPriceFlg
				reservationTextManagementDto.setDisplayHistoryPriceFlg(dto.isDisplayHistoryPriceFlg());

				reservationTextManagementDto.setUpdUser(haUserId);
				try{
					this.reservationTextManagementDao.update(reservationTextManagementDto);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}

			//税込み
			OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(dto.getCompanyCd(), dto.getOfficeCd());
			if (officeDto != null) {
				//変更があれば更新
				if (!officeDto.getLmGoodsDispTaxKbn().equals(dto.getLmGoodsDispTaxKbn())) {
					this.officeDao.updateLmGoodsDispTaxKbn(dto.getCompanyCd(), dto.getOfficeCd(), dto.getLmGoodsDispTaxKbn(), haUserId);
				}
			}

			//同一顧客予約可能数
			ReservationPossibleCountDto reservationPossibleCountDto = this.reservationPossibleCountDao.selectById(dto.getCompanyCd(), dto.getOfficeCd());
			if(reservationPossibleCountDto == null){
				reservationPossibleCountDto = new ReservationPossibleCountDto();
				reservationPossibleCountDto.setCompanyCd(dto.getCompanyCd());
				reservationPossibleCountDto.setOfficeCd(dto.getOfficeCd());
				reservationPossibleCountDto.setPossibleCount(dto.getPossibleCount());
				reservationPossibleCountDto.setSysInfo(haUserId, GrDate.getSysTimestamp(), haUserId, GrDate.getSysTimestamp());
				try{
					this.reservationPossibleCountDao.insert(reservationPossibleCountDto);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}else{
				reservationPossibleCountDto.setUpdUser(haUserId);
				reservationPossibleCountDto.setPossibleCount(dto.getPossibleCount());
				try{
					this.reservationPossibleCountDao.update(reservationPossibleCountDto);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}

			//予約受付時間
    		PosSystemManageDto psm = this.posSystemManageDao.selectById2(dto.getCompanyCd(), dto.getOfficeCd());
    		if(psm == null){
    			psm = new PosSystemManageDto();
    			psm.setCompanyCd(dto.getCompanyCd());
    			psm.setOfficeCd(dto.getOfficeCd());
    			//オンタイムから予約不可時間
    			psm.setPsmReservationImpossibleOnTime(dto.getPsmReservationImpossibleOnTime());
    			psm.setSysInfo(
    					haUserId,
    					GrDate.getSysTimestamp(),
    					haUserId,
    					GrDate.getSysTimestamp());
    			try{
    				this.posSystemManageDao.insert(psm);
    			}catch (NotSingleRowUpdatedRuntimeException e){
    				//排他エラー
    				throw new SRuntimeException("Wapp0001");
    			}
    		}else{

    			//変更があれば更新
    			if (!psm.getPsmReservationImpossibleOnTime().equals(dto.getPsmReservationImpossibleOnTime())) {

        			//オンタイムから予約不可時間
        			psm.setPsmReservationImpossibleOnTime(dto.getPsmReservationImpossibleOnTime());
        			psm.setUpdUser(haUserId);
        			try{
        				this.posSystemManageDao.update(psm);
        			}catch (NotSingleRowUpdatedRuntimeException e){
        				//排他エラー
        				throw new SRuntimeException("Wapp0001");
        			}
    			}
    		}

		}
	}

}
