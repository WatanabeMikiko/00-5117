/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 時間Dao
 * @author shirokawa
 *
 */
@S2Dao(bean=TimelyDto.class)
public interface TimelyDao {
	
	/**
	 * 時間一覧取得
	 * @param 会社コード、オフィスコード、日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"date_trunc('hour',CAST(/*startTime*/ AS timestamp)) + CAST('1 hours' AS INTERVAL) * days_count AS timely " +
			"FROM " +
				"days " +
			"WHERE " +
				"date_trunc('hour',CAST(/*startTime*/ AS timestamp)) + CAST('1 hours' AS INTERVAL) * days_count " +
				"< CAST(/*endTime*/ AS timestamp) " +
			"ORDER BY " +
				"timely "
			)
	@Arguments( { "startTime", "endTime" })
	public List<TimelyDto> selectTimely( Timestamp startTime, Timestamp endTime);

}
