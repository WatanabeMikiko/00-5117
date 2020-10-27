package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.dao.CustomizeReservationReceptDao;
import jp.co.groony.hm.dto.CustomizeReservationReceptDto;

/**
 * 会員番号設定 ロジック
 * @author shirokawa
 */
public class Hmma090H1Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	public transient CustomizeReservationReceptDao customizeReservationReceptDao;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	public CustomizeReservationReceptDto selectById(Integer companyCd) {
		return customizeReservationReceptDao.selectById(companyCd);
	}
	/**
	 * 画面のデータをDBに設定する
	 * @param page
	 */
	public void update(Integer companyCd, Integer seqNo){
		CustomizeReservationReceptDto customizeReservationRecept = new CustomizeReservationReceptDto();
		customizeReservationRecept.setCompanyCd(companyCd);
		customizeReservationRecept.setSeqNo(seqNo);
		CustomizeReservationReceptDto customizeReservationReceptwork = customizeReservationReceptDao.selectById(companyCd);

		if(customizeReservationReceptwork == null) {
			customizeReservationReceptDao.insert(customizeReservationRecept);
			return;
		}
		customizeReservationReceptDao.update(customizeReservationRecept);
		return;
	}
	
}
