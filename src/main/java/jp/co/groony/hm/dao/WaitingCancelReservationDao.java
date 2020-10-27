package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.WaitingCancelReservationDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=WaitingCancelReservationDto.class)
public interface WaitingCancelReservationDao {

	public WaitingCancelReservationDto[] selectAll();

	@Sql("SELECT * FROM waiting_cancel_reservation WHERE w_reservation_cd = /*wReservationCd*/ AND company_cd = /*companyCd*/ AND office_cd = /*officeCd*/ AND term_id = /*termId*/")
	@Arguments({"wReservationCd", "companyCd", "officeCd", "termId"})
	public WaitingCancelReservationDto selectById(Long wReservationCd, Integer companyCd, Integer officeCd, String termId);

	public int insert(WaitingCancelReservationDto dto);

	public int update(WaitingCancelReservationDto dto);

	public int delete(WaitingCancelReservationDto dto);

	@Sql("SELECT * FROM waiting_cancel_reservation WHERE company_cd = /*companyCd*/ AND office_cd = /*officeCd*/ AND NOT complete_flag AND NOT cancel_flag AND NOT delete_flag ORDER BY w_reservation_cd")
	@Arguments({"companyCd", "officeCd"})
	public List<WaitingCancelReservationDto> selectByOfficeCd(Integer companyCd, Integer officeCd);
}
