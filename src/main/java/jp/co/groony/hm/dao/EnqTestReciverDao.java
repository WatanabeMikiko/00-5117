/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.EnqTestReciverDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=EnqTestReciverDto.class)
public interface EnqTestReciverDao {

	/**
	 * @return
	 */
	public EnqTestReciverDto[] selectAll();

	/**
	 * @param companyCd
	 * @param mgmsId
	 * @return
	 */
	@Arguments( { "company_cd", "enqtr_mail_address" })
	public EnqTestReciverDto selectById(Integer companyCd, String enqtrMailAddress);

	/**
	 * 会社コードで検索
	 * @param companyCd
	 * @return
	 */
	@Query( "company_cd = /*companyCd*/ ORDER BY REG_DATE" )
	@Arguments( { "companyCd" })
	public List<EnqTestReciverDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(EnqTestReciverDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(EnqTestReciverDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(EnqTestReciverDto dto);

}
