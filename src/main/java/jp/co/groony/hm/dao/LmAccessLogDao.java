/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.LmAccessLogDto;

/**
 * ライブメンバーズアクセスログDAO
 * @author kakuta
 *
 */
@S2Dao(bean=LmAccessLogDto.class)
public interface LmAccessLogDao {

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public LmAccessLogDto[] selectAll();

	/**
	 * @author kakuta
	 * 
	 * @param lmAccessLogNo
	 * @return
	 */
	@Arguments("lm_access_log_no")
	public LmAccessLogDto selectById(Integer lmAccessLogNo);

	/**
	 * @author kakuta
	 * 
	 * @param lmAccessLogDto
	 * @return
	 */
	@NoPersistentProperty("lmAccessLogNo")
	public int insert(LmAccessLogDto lmAccessLogDto);

	/**
	 * @author kakuta
	 * 
	 * @param lmAccessLogDto
	 * @return
	 */
	public int update(LmAccessLogDto lmAccessLogDto);

	/**
	 * @author kakuta
	 * 
	 * @param lmAccessLogDto
	 * @return
	 */
	public int delete(LmAccessLogDto lmAccessLogDto);

	/**
	 * 24時間以内の登録したセッションIDがあるか判定
	 * @author kakuta
	 * 
	 * @param sessionId
	 * @param regDate
	 * @return true:セッションIDあり、false:セッションIDなし
	 */
	@Sql(
		"SELECT COUNT(1) > 0 \r\n" + 
		"FROM lm_access_log \r\n" + 
		"WHERE session_id = /*sessionId*/'E832041CFA59E67C7B35958DA7751ADD' \r\n" + 
		"AND reg_date + interval '1 day' > /*regDate*/'2018-09-07 19:27:27.369917' \r\n"
	)
	@Arguments({"sessionId", "regDate"})
	public boolean isSessionId(String sessionId, Timestamp regDate);

}
