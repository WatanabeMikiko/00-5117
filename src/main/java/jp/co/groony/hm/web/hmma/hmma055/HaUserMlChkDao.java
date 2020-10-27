package jp.co.groony.hm.web.hmma.hmma055;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 販促ユーザ - メーリングリスト
 * @author shimajiri;2010/06/09
 *
 */
public interface HaUserMlChkDao {

	/**
	 * 会社コードで販促ユーザを取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT ha_user_id ,ha_user_name,ha_user_mail " +
			"FROM hansoku_user " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND ha_user_mail != '' " +
			"ORDER BY ha_user_name "
	)
	@Arguments("companyCd")
	public List<HaUserMlChkDto> selectHaUserList(Integer companyCd);

	/**
	 * 会社コードで責任者
	 * @author shimajiri;2010/07/07
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT ha_user_mail " +
			"FROM hansoku_user " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND ha_user_mail != '' " +
			"AND ha_admin_user_flg = true "
	)
	@Arguments("companyCd")
	public String selectAdminUser(Integer companyCd);
}
