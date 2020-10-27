package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

import jp.co.groony.hm.dto.CustomizeReservationReceptDto;

@S2Dao(bean=CustomizeReservationReceptDto.class)
public interface CustomizeReservationReceptDao {

	public CustomizeReservationReceptDto[] selectAll();

	@Arguments("company_cd")
	public CustomizeReservationReceptDto selectById(Integer companyCd);

	public int insert(CustomizeReservationReceptDto customizeReservationRecept);
	
	@Arguments("company_cd")
	public int update(CustomizeReservationReceptDto customizeReservationRecept);

	public int delete(CustomizeReservationReceptDto customizeReservationRecept);

}
