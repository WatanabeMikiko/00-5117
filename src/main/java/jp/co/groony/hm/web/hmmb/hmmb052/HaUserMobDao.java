/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb052;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;


/**
 * 販促ユーザ検索用DAO(モバイル用)
 * @author shimajiri
 *
 */
public interface HaUserMobDao {

	/**
	 * 販促ユーザグループで販促ユーザを検索
	 * @author shimajiri;2010/04/28
	 * @param companyCd
	 * @param haUserGroup
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM  hansoku_user " +
			"WHERE company_cd = /*companyCd*/ " +
			"/*IF NULL!=haUserName*/ AND ha_user_name LIKE '%' || /*haUserName*/ || '%' /*END*/ " +
			"/*IF NULL!=haUserGroup*/ AND ha_user_grp_cd = /*haUserGroup*/ /*END*/ "
	)
	@Arguments({"companyCd","haUserGroup","haUserName"})
	public List<HaUserMobDto> selectByCompanyCd(Integer companyCd,Integer haUserGroup ,String haUserName);

}
