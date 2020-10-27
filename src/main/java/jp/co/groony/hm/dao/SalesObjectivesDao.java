/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.SalesObjectivesDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author fukuie
 *
 */
@S2Dao(bean=SalesObjectivesDto.class)
public interface SalesObjectivesDao {

	/**
	 * @return
	 */
	public SalesObjectivesDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Arguments( { "company_cd", "office_cd" })
	public SalesObjectivesDto selectById(Integer companyCd, Integer officeCd);
	
	/**
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT objectives_flag " +
			"FROM sales_objectives " +
			"WHERE company_cd=/*companyCd*/ " +
			"AND office_cd=/*officeCd*/ "
	)
	@Arguments( { "companyCd", "officeCd" })
	public String selectByCoOfCdToFlg(Integer companyCd, Integer officeCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(SalesObjectivesDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(SalesObjectivesDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(SalesObjectivesDto dto);

}
