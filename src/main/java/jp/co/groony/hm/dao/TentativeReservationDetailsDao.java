/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.TentativeReservationDetailsDto;

/**
 * 仮予約Dao
 * @author mcea-yamada
 *
 */
@S2Dao(bean=TentativeReservationDetailsDto.class)
public interface TentativeReservationDetailsDao {

	/**
	 * @return
	 */
	public TentativeReservationDetailsDto[] selectAll();

	/**
	 *
	 * @param tReservationCd
	 * @return
	 */
	@Arguments( { "t_reservation_cd", "t_reservation_details_cd" } )
	public TentativeReservationDetailsDto selectById(Long tReservationCd, Integer tReservationDetailsCd);

	/**
	 * @param dto
	 * @return
	 */
	public Long insert(TentativeReservationDetailsDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(TentativeReservationDetailsDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(TentativeReservationDetailsDto dto);

	/**
	 * 予約詳細の数を取得する
	 * @param tReservationCd
	 * @return
	 */
	@Sql(
			" SELECT " +
			"   COUNT(t_reservation_cd)  " +
			" FROM " +
			"   tentative_reservation_details  " +
			" WHERE " +
			"   t_reservation_cd = /*t_reservation_cd*/ ")
	@Arguments( { "t_reservation_cd" } )
	public Integer countByReservationCd(Long tReservationCd);

	@Sql(
			"SELECT g.gds_goods_name " +
			"FROM tentative_reservation_details trd " +
			"INNER JOIN goods g " +
			"ON g.company_cd = trd.company_cd " +
			"AND g.gds_goods_id = trd.goods_id " +
			"WHERE trd.company_cd = /*companyCd*/ " +
			"AND trd.office_cd = /*officeCd*/ " +
			"AND trd.t_reservation_cd = /*tReservationCd*/ " +
			"ORDER BY trd.t_reservation_details_cd ")
	@Arguments( { "companyCd", "officeCd", "tReservationCd" } )
	public List<String> selectByTReservationCd(Integer companyCd, Integer officeCd, Long tReservationCd);
}
