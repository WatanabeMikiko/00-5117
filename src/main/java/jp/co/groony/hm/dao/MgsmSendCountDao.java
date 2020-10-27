/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.MgsmSendCountDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 月別メルマガ送信数
 * @author h.ikemoto
 *
 */
@S2Dao(bean=MgsmSendCountDto.class)
public interface MgsmSendCountDao {

	/**
	 * @return
	 */
	public MgsmSendCountDto[] selectAll();

	/**
	 * @param companyCd
	 * @param mgsmMonth
	 * @return
	 */
	@Arguments( { "company_cd", "mgsm_month" })
	public MgsmSendCountDto selectById(int companyCd, String mgsmMonth);

	/**
	 * @param count
	 * @return
	 */
	public int insert(MgsmSendCountDto count);

	/**
	 * @param count
	 * @return
	 */
	public int update(MgsmSendCountDto count);

	/**
	 * @param count
	 * @return
	 */
	public int delete(MgsmSendCountDto count);

	/**
	 * @param count
	 * @return
	 */
	@Sql( "UPDATE MGSM_SEND_COUNT SET MGSM_COUNT = /*sendCount*/, UPD_USER = /*updUser*/ WHERE COMPANY_CD = /*companyCd*/ AND MGSM_MONTH = /*monthStr*/")
	@Arguments( { "companyCd", "monthStr", "sendCount", "updUser" })
	public int updateCount(Integer companyCd, String monthStr, Integer sendCount, String updUser);

}
