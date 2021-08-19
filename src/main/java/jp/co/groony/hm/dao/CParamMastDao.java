/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CParamMastDto;

/**
 * @author Administrator
 *
 */
@S2Dao(bean=CParamMastDto.class)
public interface CParamMastDao {

	/**
	 * @return
	 */
	@Sql("SELECT * FROM c_param_mast ORDER BY company_cd, param_cd ")
	public List<CParamMastDto> selectAll();

	/**
	 * PKEY検索
	 * @return
	 */
	@Sql("SELECT * FROM c_param_mast WHERE company_cd = /*companyCd*/ and param_cd = /*paramCd*/ ")
	@Arguments( { "companyCd", "paramCd" })
	public CParamMastDto selectById(Integer companyCd, String paramCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(CParamMastDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(CParamMastDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(CParamMastDto dto);

	/**
	 * @param companyCd
	 * @param paramCd
	 * @return
	 */
	@Sql("SELECT COUNT(1) FROM c_param_mast WHERE company_cd = /*companyCd*/ AND param_cd = /*paramCd*/ ")
	@Arguments( { "companyCd", "paramCd" })
	public int selectCount(Integer companyCd, String paramCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql("SELECT * FROM c_param_mast /*IF companyCd != null */WHERE company_cd = /*companyCd*/ /*END*/ ORDER BY company_cd, param_cd ")
	@Arguments({"companyCd"})
	public List<CParamMastDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param companyCd
	 * @param paramCd
	 * @return
	 */
	@Sql("SELECT COUNT(1) FROM c_param_mast /*IF companyCd != null */WHERE company_cd = /*companyCd*/ /*END*/ ")
	@Arguments({"companyCd"})
	public int selectCountByCompanyCd(Integer companyCd);

	/**
	 * @param companyCd
	 * @param paramCd
	 * @return
	 */
	@Sql("SELECT * FROM c_param_mast WHERE param_cd = /*paramCd*/ ")
	@Arguments( { "paramCd" })
	public List<CParamMastDto> selectByParamCd(String paramCd);

	/**
	 * @param companyCd
	 * @param paramCd
	 * @param paramValue
	 * @return
	 */
	@Sql("SELECT * FROM c_param_mast WHERE param_cd = /*paramCd*/ and param_value = /*paramValue*/")
	@Arguments( { "paramCd", "paramValue" })
	public List<CParamMastDto> selectByParamCdValue(String paramCd, String paramValue);


	/**
	 * @param companyCd
	 * @param paramCd
	 * @param paramValue
	 * @return
	 */
	@Sql("SELECT company_cd FROM c_param_mast WHERE param_cd = /*paramCd*/ AND param_value = /*paramValue*/")
	@Arguments( { "paramCd", "paramValue" })
	public List<Integer> selectCompanyCdByParamCdValue(String paramCd, String paramValue);

	/**
	 * @param companyCd
	 * @param paramCd
	 * @return
	 */
	@Sql(
		"DELETE FROM c_param_mast " +
		"WHERE " +
		"  company_cd = /*companyCd*/ " +
		"AND " +
		"  param_cd IN ('" + HmConst.HMMA_REZEPT_LINK_MODE + "' " +
		"              ,'" + HmConst.HMMA_REZEPT_LINK_URL_ROOT + "' " +
		"              ,'" + HmConst.HMMA_REZEPT_LINK_ADDNEW_URL + "' " +
		"              ,'" + HmConst.HMMA_REZEPT_LINK_ECALLOGIN_URL + "' " +
		"              ,'" + HmConst.HMMA_REZEPT_LINK_CASHRECEIPT_URL + "' " +
		"              ,'" + HmConst.HMMA_REZEPT_LINK_ECALIDCHECK_URL + "' " +
		"              ,'" + HmConst.HMMA_REZEPT_LINK_USER_NAME + "' " +
		"              ,'" + HmConst.HMMA_REZEPT_LINK_USER_PASS + "' " +
		"              ,'" + HmConst.HMMA_REZEPT_LINK_ALERT + "' " +
		"              ,'" + HmConst.HMMA_REZEPT_LINK_KAIINNOSETTER_URL + "' " +
		"              ,'" + HmConst.HMMS_ENCRYPT_KEY_REZEPT_LINK_SENDDATA + "') "
	)
	@Arguments( { "companyCd" })
	public int deleteRezeptLink(Integer companyCd);
}
