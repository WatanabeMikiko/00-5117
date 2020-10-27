/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.CashbookSettingDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * @author s.hanzawa
 *
 */
@S2Dao(bean=CashbookSettingDto.class)
public interface CashbookSettingDao {

	/**
	 * @return
	 */
	public CashbookSettingDto[] selectAll();

	/**
	 * @param companyCd
	 * @return
	 */
	@Arguments("company_cd")
	public CashbookSettingDto selectById(Integer companyCd);

	/**
	 * @param cashbookSettingDto
	 * @return
	 */
	public int insert(CashbookSettingDto cashbookSettingDto);

	/**
	 * @param cashbookSettingDto
	 * @return
	 */
	public int update(CashbookSettingDto cashbookSettingDto);

	/**
	 * @param cashbookSettingDto
	 * @return
	 */
	public int delete(CashbookSettingDto cashbookSettingDto);

}
