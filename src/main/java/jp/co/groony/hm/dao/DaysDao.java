package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 日付作成DAO
 * @author t.kitagawa
 */
public interface DaysDao {

	@Sql(
			 " SELECT TO_CHAR(/*startDate*/ ::date + (cast('1 days' AS INTERVAL) * days_count), 'YYYYMMDD')"
			+  " FROM days"
			+ " WHERE to_char(/*startDate*/ ::date + (cast('1 days' AS INTERVAL) * days_count), 'YYYYMMDD') BETWEEN /*startDate*/ AND /*endDate*/"
			+ " ORDER BY days_count"
		)
	@Arguments({"startDate", "endDate"})
	public List<String> selectDateList(String startDate, String endDate);
}
