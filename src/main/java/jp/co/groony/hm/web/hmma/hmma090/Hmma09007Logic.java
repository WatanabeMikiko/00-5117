package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.NewReservationFormOfficeDao;
import jp.co.groony.hm.dao.NewReservationFormTimeDao;
import jp.co.groony.hm.dto.NewReservationFormTimeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmma.hmma090.dto.WeekTimeDto;

/**
 * 新規予約フォーム 店舗一覧
 */
public class Hmma09007Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 新規予約フォーム 予約受付時間DAO
	 */
	public NewReservationFormTimeDao newReservationFormTimeDao;

	/**
	 * 新規予約フォーム 店舗DAO
	 */
	public NewReservationFormOfficeDao newReservationFormOfficeDao;



/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 新規予約フォーム 予約受付時間
	 */
	public List<WeekTimeDto> getWeekTimeDtoList(Integer companyCd, Integer formNo, Integer officeCd) {

		List<WeekTimeDto> weekTimeDtoList = new ArrayList<WeekTimeDto>();
		WeekTimeDto weekTimeDto = null;
		List<NewReservationFormTimeDto> newReservationFormTimeDtoList = this.newReservationFormTimeDao.selectByOfficeCd(companyCd, formNo, officeCd);
		for (NewReservationFormTimeDto newReservationFormTimeDto : newReservationFormTimeDtoList) {

			weekTimeDto = new WeekTimeDto();

			//月曜
			if (newReservationFormTimeDto.isMonFlg()) {
				weekTimeDto.setMonStartTime(newReservationFormTimeDto.getStartTime());
				weekTimeDto.setMonEndTime(newReservationFormTimeDto.getEndTime());
			}
			//火曜
			if (newReservationFormTimeDto.isTueFlg()) {
				weekTimeDto.setTueStartTime(newReservationFormTimeDto.getStartTime());
				weekTimeDto.setTueEndTime(newReservationFormTimeDto.getEndTime());
			}
			//水曜
			if (newReservationFormTimeDto.isWedFlg()) {
				weekTimeDto.setWedStartTime(newReservationFormTimeDto.getStartTime());
				weekTimeDto.setWedEndTime(newReservationFormTimeDto.getEndTime());
			}
			//木曜
			if (newReservationFormTimeDto.isThursFlg()) {
				weekTimeDto.setThursStartTime(newReservationFormTimeDto.getStartTime());
				weekTimeDto.setThursEndTime(newReservationFormTimeDto.getEndTime());
			}
			//金曜
			if (newReservationFormTimeDto.isFriFlg()) {
				weekTimeDto.setFriStartTime(newReservationFormTimeDto.getStartTime());
				weekTimeDto.setFriEndTime(newReservationFormTimeDto.getEndTime());
			}
			//土曜
			if (newReservationFormTimeDto.isSatFlg()) {
				weekTimeDto.setSatStartTime(newReservationFormTimeDto.getStartTime());
				weekTimeDto.setSatEndTime(newReservationFormTimeDto.getEndTime());
			}
			//日曜
			if (newReservationFormTimeDto.isSunFlg()) {
				weekTimeDto.setSunStartTime(newReservationFormTimeDto.getStartTime());
				weekTimeDto.setSunEndTime(newReservationFormTimeDto.getEndTime());
			}

			weekTimeDtoList.add(weekTimeDto);

		}
		return weekTimeDtoList;
	}

	/**
	 * 新規予約フォーム 店舗の件数
	 *
	 * @param companyCd
	 * @param formNo
	 * @param officeCd
	 * @return
	 */
	public int getCntNewReservationFormOffice(Integer companyCd, Integer formNo, Integer officeCd) {
		return this.newReservationFormOfficeDao.selectCntById(companyCd, formNo, officeCd);
	}

	/**
	 * 新規予約フォーム 店舗の削除
	 *
	 * @param companyCd
	 * @param formNo
	 * @param officeCd
	 * @return
	 */
	public int delete(Integer companyCd, Integer formNo, Integer officeCd) {
		return this.newReservationFormOfficeDao.deleteById(companyCd, formNo, officeCd);
	}

	/**
	 * 新規予約フォームフラグのリスト
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<ReservationTextManagementDto> selectNewFormFlgListByTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo) {
		return this.reservationTextManagementDao.selectListByTenpoGroupNo(companyCd, tenpoGroupNo);
	}
}
