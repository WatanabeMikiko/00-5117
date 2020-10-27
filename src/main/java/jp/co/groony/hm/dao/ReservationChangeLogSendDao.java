/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.ReservationChangeLogSendDto;

import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * 予約履歴 メール配信済み
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ReservationChangeLogSendDto.class)
public interface ReservationChangeLogSendDao {

	/**
	 * @param reservationChangeLogSendDto
	 * @return
	 */
	public int insert(ReservationChangeLogSendDto reservationChangeLogSendDto);


}
