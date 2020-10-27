/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.NewReservationFormTimeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 新規予約フォーム 予約受付時間
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=NewReservationFormTimeDto.class)
public interface NewReservationFormTimeDao {

	/**
	 * @param companyCd
	 * @param formNo
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"select * from new_reservation_form_time where company_cd = /*companyCd*/ and form_no = /*formNo*/ and office_cd = /*officeCd*/ order by start_time, end_time"
		 )
	@Arguments({ "companyCd", "formNo", "officeCd" })
	public List<NewReservationFormTimeDto> selectByOfficeCd(Integer companyCd, Integer formNo, Integer officeCd);

	/**
	 * @param newReservationFormTimeDto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	@NoPersistentProperty("formTimeCd")
	public int insertBatch(List<NewReservationFormTimeDto> newReservationFormTimeDtoList);

	/**
	 * @param companyCd
	 * @param formNo
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"delete from new_reservation_form_time where company_cd = /*companyCd*/ and form_no = /*formNo*/ and office_cd = /*officeCd*/"
		 )
	@Arguments({ "companyCd", "formNo", "officeCd" })
	public int deleteByOfficeCd(Integer companyCd, Integer formNo, Integer officeCd);
}
