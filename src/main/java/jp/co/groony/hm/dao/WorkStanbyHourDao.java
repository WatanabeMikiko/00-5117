/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.WorkStanbyHourDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 販促ユーザー施術目安時間調整DAO
 * @author kakuta
 */
@S2Dao(bean=WorkStanbyHourDto.class)
public interface WorkStanbyHourDao {

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public WorkStanbyHourDto[] selectAll();

	/**
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param haUserId
	 * @param goodsGroup
	 * @return
	 */
	@Arguments({ "company_cd", "ha_user_id", "goods_group" })
	public WorkStanbyHourDto selectById(Integer companyCd, String haUserId, String goodsGroup);

	/**
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param haUserId
	 * @param goodsGroup
	 * @return
	 */
	@Arguments({ "company_cd", "ha_user_id" })
	public List<WorkStanbyHourDto> selectByIdList(Integer companyCd, String haUserId);

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @return
	 */
	@Arguments({ "company_cd" })
	public List<WorkStanbyHourDto> selectAllList(Integer companyCd);

	/**
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param haUserId
	 * @param goodsGroup
	 * @return
	 */
	@Sql(
		"SELECT " + 
			"gg.company_cd " +
			",/*haUserId*/ AS ha_user_id " +
			",gg.goods_group " +
			",COALESCE(wsh.adjustment_time, 0) AS adjustment_time " +
			",wsh.reg_user " +
			",wsh.reg_date " +
			",wsh.upd_user " +
			",wsh.upd_date " +
			",gg.goods_group_name " +
			",COALESCE(wsh.adjustment_time, 0) AS adjustment_time_copy " +
		"FROM ( " +
			"SELECT * FROM goods_group " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND tenpo_group_no IN ( " +
				"SELECT DISTINCT tenpo_group_no " +
				"FROM tenpo_group_mapping " +
				"WHERE office_cd IN (SELECT office_cd FROM tenpo_group_mapping WHERE tenpo_group_no = /*tenpoGroupNo*/) " +
			"ORDER BY tenpo_group_no)) gg " +
		"LEFT JOIN work_stanby_hour wsh " +
		"ON gg.company_cd = wsh.company_cd " +
		"AND gg.goods_group = wsh.goods_group " +
		"AND wsh.ha_user_id = /*haUserId*/ " +
		"ORDER BY gg.dsp_order, gg.goods_group"
	)
	@Arguments({ "companyCd", "haUserId", "tenpoGroupNo" })
	public List<WorkStanbyHourDto> selectByHaUserId(Integer companyCd, String haUserId, Integer tenpoGroupNo);

	/**
	 * @author kakuta
	 * 
	 * @param workStanbyHourDto
	 * @return
	 */
	public int insert(WorkStanbyHourDto workStanbyHourDto);

	/**
	 * @author kakuta
	 * 
	 * @param workStanbyHourDto
	 * @return
	 */
	public int insertList(List<WorkStanbyHourDto> workStanbyHourDto);

	/**
	 * @author kakuta
	 * 
	 * @param workStanbyHourDto
	 * @return
	 */
	public int update(WorkStanbyHourDto workStanbyHourDto);

	/**
	 * @author kakuta
	 * 
	 * @param workStanbyHourDto
	 * @return
	 */
	public int updateList(List<WorkStanbyHourDto> workStanbyHourDto);

	/**
	 * @author kakuta
	 * 
	 * @param workStanbyHourDto
	 * @return
	 */
	public int delete(WorkStanbyHourDto workStanbyHourDto);

	/**
	 * @author kakuta
	 * 
	 * @param workStanbyHourDto
	 * @return
	 */
	public int deleteList(List<WorkStanbyHourDto> workStanbyHourDto);
}
