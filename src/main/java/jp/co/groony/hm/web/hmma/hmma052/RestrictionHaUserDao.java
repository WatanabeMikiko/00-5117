package jp.co.groony.hm.web.hmma.hmma052;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 
 * @author shimajiri
 *
 */
public interface RestrictionHaUserDao {

	/**
	 * 会社コードで販促ユーザを取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT ha_user_id ,ha_user_name,ha_user_mail " +
			"FROM hansoku_user " +
			"WHERE company_cd = /*companyCd*/ " +
			"ORDER BY ha_user_name "
	)
	@Arguments("companyCd")
	public List<RestrictionHaUserDto> selectHaUserList(Integer companyCd);

}
