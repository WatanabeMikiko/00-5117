/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MgTestReciverDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=MgTestReciverDto.class)
public interface MgTestReciverDao {

	/**
	 * @return
	 */
	public MgTestReciverDto[] selectAll();

	/**
	 * @param companyCd
	 * @param mgmsId
	 * @return
	 */
	@Arguments( { "company_cd", "mgtr_mail_address" })
	public MgTestReciverDto selectById(Integer companyCd, String mgtrMailAddress);

	/**
	 * 会社コードで検索
	 * @param companyCd
	 * @return
	 */
	@Query( "company_cd = /*companyCd*/ ORDER BY REG_DATE" )
	@Arguments( { "companyCd" })
	public List<MgTestReciverDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(MgTestReciverDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(MgTestReciverDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(MgTestReciverDto dto);

}
