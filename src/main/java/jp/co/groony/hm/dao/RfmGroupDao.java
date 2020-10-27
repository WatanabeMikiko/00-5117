/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.RfmGroupDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author shirokawa
 *
 */
@S2Dao(bean=RfmGroupDto.class)
public interface RfmGroupDao {

	/**
	 * @return
	 */
	public RfmGroupDto[] selectAll();

	/**
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param rfgCd
	 * @return
	 */
	@Sql("SELECT * FROM rfm_group WHERE company_cd = /*companyCd*/13 AND tenpo_group_no = /*tenpoGroupNo*/26 AND rfg_cd = /*rfgCd*/1 ")
	@Arguments( { "companyCd", "tenpoGroupNo", "rfgCd" })
	public RfmGroupDto selectById(Integer companyCd, Integer tenpoGroupNo, Integer rfgCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(RfmGroupDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(RfmGroupDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(RfmGroupDto dto);
	
	/**
	 * 会社コードによる削除
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"rfm_group " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments( { "companyCd" })
	public int deleteByCompnayCd( Integer companyCd );
	
	
	/**
	 * @param companyCd
	 * @param rfgCd
	 * @return
	 */
	@Query(	"company_cd = /*companyCd*/ " +
			"and rfg_cd = /*rfgCd*/ " +
			"and tenpo_group_no = /*tenpoGroupNo*/ ")
	@Arguments( { "companyCd", "rfgCd" ,"tenpoGroupNo"})
	public RfmGroupDto selectByTenpoGroupNo(Integer companyCd, Integer rfgCd,Integer tenpoGroupNo);
}
