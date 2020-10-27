/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb000;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * ユーザサービス拡張DAO(モバイル用)
 * @author shimajiri
 *
 */
@S2Dao(bean=UserServiceMenyuDto.class)
public interface UserServiceMenyuDao {

	/**
	 * ユーザサービスグループの表示順序指定でユーザサービスリストを取得する
	 * @param HUserId(必須)
	 * @param companyCd(必須)
	 * @param srvGrpCd(必須)		: ユーザサービスグループコード
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	us.*, " +
			"	se.srv_page_id AS srvPageId, " +
			"	se.srv_menu_img AS srvMenuImg, " +
			"	se.service_name AS serviceName " +
			"FROM " +
			" 	(user_service us INNER JOIN user_srv_group usg ON us.ha_user_id = usg.ha_user_id AND us.company_cd = usg.company_cd AND us.srv_grp_cd = usg.srv_grp_cd) " +
			"	INNER JOIN service se ON us.service_cd = se.service_cd " +
			"WHERE us.active IS TRUE " +
			"AND us.ha_user_id = /*HUserId*/ " +
			"AND us.company_cd = /*companyCd*/ " +
			"AND usg.srv_grp_cd = '3' " +
			"AND se.service_url is not null " +
			"AND se.service_name != 'ポータル' " +
			"AND se.service_name != 'プロジェクト管理' " +
			"AND se.service_name != 'メーリングリスト' " +
			"ORDER BY us.us_disp_order, TO_NUMBER(US.SERVICE_CD, '9999999999')"
	)
	@Arguments( { "HUserId", "companyCd", "srvGrpCd" })
	public List<UserServiceMenyuDto> selectByUsgDispOrder(String HUserId, Integer companyCd);

}
