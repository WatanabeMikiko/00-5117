/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * 予約チャート画面設定　ロジック
 * @author ikemoto
 *
 */
public class Hmma090B8Logic extends Hmma090Logic {

	/**
	 * POS管理TBL Dao
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * POS管理取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public PosSystemManageDto selectPosSystemManageDto(Integer companyCd,Integer officeCd) {
		return this.posSystemManageDao.selectById2(companyCd, officeCd);
	}

	/**
	 * 予約表の表示形式登録
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationViewKbn
	 * @param reserveViewRatioKbn
	 * @param HaUserId
	 */
	public void insert(Integer companyCd, Integer officeCd, String reservationViewKbn, String reserveViewRatioKbn, String HaUserId) {

		PosSystemManageDto posSystemManageDto = new PosSystemManageDto();
		posSystemManageDto.setCompanyCd(companyCd);
		posSystemManageDto.setOfficeCd(officeCd);
		//予約表の表示形式
		posSystemManageDto.setReservationViewKbn(reservationViewKbn);
		//予約表の表示比率
		posSystemManageDto.setReserveViewRatio(this.reserveViewRatioKbnToRatio(reserveViewRatioKbn));

		posSystemManageDto.setSysInfo(
				HaUserId,
				GrDate.getSysTimestamp(),
				HaUserId,
				GrDate.getSysTimestamp());

		this.posSystemManageDao.insert(posSystemManageDto);
	}

	/**
	 * 予約表の表示形式更新
	 *
	 * @param posSystemManageDto
	 * @param reservationViewKbn
	 * @param reservationViewKbn
	 * @param HaUserId
	 */
	public void update(PosSystemManageDto posSystemManageDto, String reservationViewKbn, String reserveViewRatioKbn, String HaUserId){

		//予約表の表示形式
		posSystemManageDto.setReservationViewKbn(reservationViewKbn);
		//予約表の表示比率
		posSystemManageDto.setReserveViewRatio(this.reserveViewRatioKbnToRatio(reserveViewRatioKbn));

		posSystemManageDto.setUpdUser(HaUserId);
		try{
			this.posSystemManageDao.update(posSystemManageDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}
	}

	/**
	 * 予約表の表示比率区分により比率を返す
	 *
	 * @param reserveViewRatioKbn
	 * @return
	 */
	private double reserveViewRatioKbnToRatio(String reserveViewRatioKbn) {

		if ("0".equals(reserveViewRatioKbn)) {
			return 0.0;
		} else {
			return 0.5;
		}
	}
}