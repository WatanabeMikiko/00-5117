package jp.co.groony.hm.dao;

import java.util.List;
import jp.co.groony.hm.dto.ReservationPossibleCountDto;
import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=ReservationPossibleCountDto.class)
public interface ReservationPossibleCountDao {

	/**
	 *
	 * @return
	 */
	public ReservationPossibleCountDto[] selectAll();
	/**
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT * from reservation_possible_count where company_cd = /*companyCd*/ and office_cd = /*officeCd*/"
			)
	@Arguments( { "companyCd", "officeCd"})
	public ReservationPossibleCountDto selectById(Integer companyCd, Integer officeCd);
	/**
	 *
	 * @param dto
	 * @return
	 */
	public int insert(ReservationPossibleCountDto dto);
	/**
	 *
	 * @param dto
	 * @return
	 */
	public int update(ReservationPossibleCountDto dto);
	/**
	 *
	 * @param dto
	 * @return
	 */
	public int delete(ReservationPossibleCountDto dto);

	/**
	 * 店舗一覧の取得
	 * @return
	 */
	@Sql(
			"SELECT " +
			" of.company_cd AS companyCd " +
			",of.office_cd AS officeCd " +
			",of.of_name AS ofName " +
			",COALESCE(rsv.possible_count,0) AS possibleCount " +
			"FROM office AS of " +
			"  LEFT JOIN reservation_possible_count AS rsv " +
			"  ON of.company_cd=rsv.company_cd " +
			"  AND of.office_cd = rsv.office_cd " +
			"WHERE of.company_cd = /*companyCd*/ " +
			"ORDER BY officeCd "
			)
	@Arguments( { "companyCd"})
	public List<ReservationPossibleCountDto> selectListOffice(Integer companyCd);

}
