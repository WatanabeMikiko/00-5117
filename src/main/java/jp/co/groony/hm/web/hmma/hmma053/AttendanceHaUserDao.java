package jp.co.groony.hm.web.hmma.hmma053;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 
 * @author shimajiri
 *
 */
public interface AttendanceHaUserDao {

	/**
	 * 会社コードで販促ユーザを取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT ha_user_id as haUserChkId ,ha_user_name as haUserChkName " +
			"FROM hansoku_user " +
			"WHERE company_cd = /*companyCd*/ " +
			"ORDER BY ha_user_id "
	)
	@Arguments("companyCd")
	public List<AttendanceHaUserDto> selectHaUserList(Integer companyCd);

}
