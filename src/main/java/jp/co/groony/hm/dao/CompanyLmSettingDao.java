/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.CompanyLmSettingDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * @author h.takahashi
 *
 */
@S2Dao(bean=CompanyLmSettingDto.class)
public interface CompanyLmSettingDao {

	/**
	 * @return
	 */
	public CompanyLmSettingDto[] selectAll();

	/**
	 * @param companyCd
	 * @return
	 */
	@Arguments("company_cd")
	public CompanyLmSettingDto selectById(Integer companyCd);

	/**
	 * @param companyLmSettingDto
	 * @return
	 */
	public int insert(CompanyLmSettingDto companyLmSettingDto);

	/**
	 * @param companyLmSettingDto
	 * @return
	 */
	public int update(CompanyLmSettingDto companyLmSettingDto);

	/**
	 * @param companyLmSettingDto
	 * @return
	 */
	public int delete(CompanyLmSettingDto companyLmSettingDto);

}
