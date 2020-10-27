/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CompanyGroupDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 会社グループDAO
 * @author matuda
 *
 */
@S2Dao(bean=CompanyGroupDto.class)
public interface CompanyGroupDao {

	/**
	 * @return
	 */
	public List<CompanyGroupDto> selectAll();

	/**
	 * @param companyCd
	 * @param grpCompanyCd
	 * @return
	 */
	@Arguments( { "company_cd", "grp_company_cd" })
	public CompanyGroupDto selectById( Integer companyCd,Integer grpCompanyCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(CompanyGroupDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(CompanyGroupDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(CompanyGroupDto dto);
	
	/**
	 * 会社コードによる削除
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"company_group " +
			"WHERE " +
				"company_cd = /*companyCd*/ " 
			)
	@Arguments( { "companyCd" })
	public int deleteByCompanyCd(Integer companyCd);

}
