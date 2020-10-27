package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.util.GrDate;

/**
 * LMトラッキングタグ ロジック
 */
public class Hmma090I4Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	public transient ReservationTextManagementDao reservationTextManagementDao;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public ReservationTextManagementDto selectById(Integer companyCd, Integer officeCd) {
		return reservationTextManagementDao.selectById(companyCd, officeCd);
	}
	/**
	 * 画面のデータをDBに設定する
	 * @param reservationTextManagementDto
	 * @param userId
	 */
	public void update(ReservationTextManagementDto reservationTextManagementDto, String userId){

		ReservationTextManagementDto reservationTextManagement = reservationTextManagementDao.selectById(reservationTextManagementDto.getCompanyCd(), reservationTextManagementDto.getOfficeCd());

		if(reservationTextManagement == null) {

			reservationTextManagementDto.setRegUser(userId);
			reservationTextManagementDto.setRegDate(GrDate.getSysTimestamp());
			reservationTextManagementDto.setUpdUser(userId);
			reservationTextManagementDto.setTimestamp(GrDate.getSysTimestamp());

			reservationTextManagementDao.insert(reservationTextManagementDto);
			return;
		}
		reservationTextManagementDto.setUpdUser(userId);
		reservationTextManagementDao.updateLiveMembersTruckingTag(reservationTextManagementDto);
		return;
	}

}
