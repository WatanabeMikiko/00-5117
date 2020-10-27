package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.ContractSettingDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * 契約書設定DAO
 * @author shirokawa
 */
@S2Dao(bean=ContractSettingDto.class)
public interface ContractSettingDao {

	/**
	 * @return
	 */
	public ContractSettingDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd" })
	public ContractSettingDto selectById(Integer companyCd, Integer officeCd);

	/**
	 * @param contractSettingDto
	 * @return
	 */
	public int insert(ContractSettingDto contractSettingDto);

	/**
	 * @param contractSettingDto
	 * @return
	 */
	public int update(ContractSettingDto contractSettingDto);

	/**
	 * @param contractSettingDto
	 * @return
	 */
	public int delete(ContractSettingDto contractSettingDto);

}
