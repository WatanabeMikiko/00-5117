/**
 *
 */
package jp.co.groony.hm.web.layout;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * ユーザサービス拡張DAO
 * @author T.Anzawa
 *
 */
@S2Dao(bean=UserServiceExpDto.class)
public interface UserServiceExpDao {

	/**
	 * ユーザサービスグループの表示順序指定でユーザサービスリストを取得する
	 * @param HUserId(必須)
	 * @param companyCd(必須)
	 * @param srvGrpCd(必須)		: ユーザサービスグループコード
	 * @return
	 */
	@SqlFile
	@Arguments( { "HUserId", "companyCd", "srvGrpCd" })
	public List<UserServiceExpDto> selectByUsgDispOrder(String HUserId, Integer companyCd, String srvGrpCd);

//	/**
//	 * 全グループ対象で、表示順序指定でユーザサービスリストを取得する
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"us.*, " +
//				"se.srv_page_id AS srvPageId, " +
//				"se.srv_menu_img AS srvMenuImg, " +
//				"se.service_name AS serviceName " +
//			"FROM " +
//				"(user_service us INNER JOIN user_srv_group usg ON us.ha_user_id = usg.ha_user_id AND us.company_cd = usg.company_cd AND us.srv_grp_cd = usg.srv_grp_cd) " +
//				"INNER JOIN service se ON us.service_cd = se.service_cd " +
//			"WHERE " +
//				"us.active IS TRUE " +
//				"AND " +
//				"us.ha_user_id = /*haUserId*/ " +
//				"AND " +
//				"us.company_cd = /*companyCd*/ " +
//				"AND " +
//				"se.service_url is not null " +
//				"/*IF targetLimit != null*/AND us.us_disp_order <= /*targetLimit*//*END*/ " +
//			"ORDER BY " +
//				"us.us_disp_order, TO_NUMBER(US.SERVICE_CD, '9999999999') " +
//			"OFFSET /*fromIndex*/ LIMIT /*cnt*/ "
//			)
//	@Arguments( { "haUserId", "companyCd", "targetLimit", "fromIndex", "cnt" })
//	public List<UserServiceExpDto> selectByDispOrder( String haUserId, Integer companyCd, Integer targetLimit, Integer fromIndex, Integer cnt );
	/**
	 * 表示順序指定でユーザサービスリストを取得する
	 * @return
	 */
	@Sql(
			"SELECT " +
				"us.*, " +
				"us.upd_date AS timestampSave, " +
				"se.srv_page_id AS srvPageId, " +
				"se.srv_menu_img AS srvMenuImg, " +
				"se.service_name AS serviceName " +
			"FROM " +
				"(user_service us INNER JOIN user_srv_group usg ON us.ha_user_id = usg.ha_user_id AND us.company_cd = usg.company_cd AND us.srv_grp_cd = usg.srv_grp_cd) " +
				"INNER JOIN service se ON us.service_cd = se.service_cd " +
			"WHERE " +
				"us.active IS TRUE " +
				"and not exists (select 1 from exclude_kounyu_service eks where " +
				"eks.company_cd = us.company_cd and eks.service_cd = us.service_cd) " +
				"AND " +
				"us.ha_user_id = /*haUserId*/ " +
				"AND " +
				"us.company_cd = /*companyCd*/ " +
				"AND " +
				"se.service_url is not null " +
				"/*IF srvGrpCd != null*/AND us.srv_grp_cd = /*srvGrpCd*//*END*/ " +
				"/*IF targetLimitFrom != null*/AND us.us_disp_order >= /*targetLimitFrom*//*END*/ " +
				"/*IF targetLimitTo != null*/AND us.us_disp_order <= /*targetLimitTo*//*END*/ " +
			"ORDER BY " +
				"us.us_disp_order, TO_NUMBER(US.SERVICE_CD, '9999999999') "
			)
	@Arguments( { "haUserId", "companyCd", "srvGrpCd", "targetLimitFrom", "targetLimitTo" })
	public List<UserServiceExpDto> selectByDispOrder( String haUserId, Integer companyCd, String srvGrpCd, Integer targetLimitFrom, Integer targetLimitTo );

	/**
	 * ECポータル権限の有無を確認するためにサービスリストを取得する
	 * @return
	 */
	@Sql(
			"SELECT " +
				"us.*, " +
				"se.srv_page_id AS srvPageId, " +
				"se.srv_menu_img AS srvMenuImg, " +
				"se.service_name AS serviceName " +
			"FROM  " +
				"user_service_part us  " +
				"INNER JOIN service se ON us.service_cd = se.service_cd " +
			"WHERE " +
				"not exists (select 1 from exclude_kounyu_service eks where " +
				"eks.company_cd = us.company_cd and eks.service_cd = us.service_cd) " +
				"and " +
				"us.ha_user_id = /*haUserId*/ " +
				"AND " +
				"us.company_cd = /*companyCd*/ " +
				"/*IF funcCd != null*/AND us.func_cd = /*funcCd*//*END*/ "
			)
	@Arguments( { "haUserId", "companyCd", "funcCd" })
	public List<UserServiceExpDto> selectByDisp( String haUserId, Integer companyCd, String funcCd);
}
