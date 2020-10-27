/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.ChangeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 釣銭TBL DAO
 * @author matsuda
 *
 */
@S2Dao(bean=ChangeDto.class)
public interface ChangeDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<ChangeDto> selectAll();

	/**
	 * @param companyCd
	 * @param ptTermId
	 * @param chaStartDate
	 * @param officeCd
	 * @return
	 */
	@Arguments( { "company_cd", "pt_term_id", "cha_start_date", "office_cd" })
	public ChangeDto selectById(int companyCd, String ptTermId,
			Timestamp chaStartDate, int officeCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(ChangeDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(ChangeDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(ChangeDto dto);

	/**
	 *
	 * @return
	 */
	@Sql(" SELECT " +
			"  * " +
			" FROM " +
			"  change " +
			" WHERE " +
			"  company_cd = /*company_cd*/ " +
			" AND office_cd = /*office_cd*/ " +
			" AND cha_start_date >= /*cha_start_date*/ " +
			" AND cha_start_date < cast(/*cha_start_date*/ as date) + cast('1 days' as interval) " +
			" AND NOT cha_end_date IS NULL")
	@Arguments( { "company_cd", "cha_start_date", "office_cd" })
	public List<ChangeDto> selectListByStartDate(Integer companyCd, Date chaStartDate, Integer officeCd);

}
