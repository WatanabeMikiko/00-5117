/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;

import jp.co.groony.hm.dto.CtiReceivedHistoryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 着信履歴DAO
 * @author shirokawa
 */
@S2Dao(bean=CtiReceivedHistoryDto.class)
public interface CtiReceivedHistoryDao {

	/**
	 * @return
	 */
	public CtiReceivedHistoryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param crhRecieveTime
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "crh_recieve_time" })
	public CtiReceivedHistoryDto selectById(Integer companyCd,
			Integer officeCd, String termId, Timestamp crhRecieveTime);

	/**
	 * @param ctiReceivedHistoryDto
	 * @return
	 */
	public int insert(CtiReceivedHistoryDto ctiReceivedHistoryDto);

	/**
	 * @param ctiReceivedHistoryDto
	 * @return
	 */
	public int update(CtiReceivedHistoryDto ctiReceivedHistoryDto);

	/**
	 * @param ctiReceivedHistoryDto
	 * @return
	 */
	public int delete(CtiReceivedHistoryDto ctiReceivedHistoryDto);

	/**
	 * 7日前のレコードを削除
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"cti_received_history " +
			"WHERE " +
				"to_char(crh_recieve_time, 'yyyymmddhh24miss') < to_char(current_timestamp + '-7 days', 'yyyymmddhh24miss')")
	public int delete7Day();

}
