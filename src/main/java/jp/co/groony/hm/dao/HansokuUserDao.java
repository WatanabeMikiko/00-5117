/**
 *
 */
package jp.co.groony.hm.dao;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HansokuUserDto;

/**
 * 販促ユーザDAO
 *
 * @author Administrator
 */
@S2Dao(bean=HansokuUserDto.class)
public interface HansokuUserDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public HansokuUserDto[] selectAll();

	/**
	 * @return
	 */
	public List<HansokuUserDto> selectAuthUser();

	/**
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"select * from hansoku_user where company_cd = /*companyCd*/ and ha_user_id = /*haUserId*/"
		)
	@Arguments( { "companyCd", "haUserId" })
	public HansokuUserDto selectById(Integer companyCd, String haUserId);

	/**
	 * ID/パスワードで取得
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"hu.*, " +
				"com.co_sya_mei as coSyaMei " +
			"FROM " +
				"hansoku_user hu " +
				"JOIN company com ON hu.company_cd = com.company_cd " +
			"WHERE " +
				"hu.company_cd = /*companyCd*/ " +
				"/*IF haUserId != null*/AND hu.ha_user_id = /*haUserId*//*END*/ " +
				"/*IF haPass != null*/AND hu.ha_pass = /*haPass*//*END*/ "
		)
	@Arguments( { "companyCd", "haUserId", "haPass" })
	public HansokuUserDto selectByIdPass(Integer companyCd, String haUserId, String haPass);

	/**
	 * 会社コード/権限で取得
	 * @param companyCd
	 * @param roleKbn
	 * @return
	 */
	@Query(
			"company_cd = /*companyCd*/ " +
			"/*IF roleKbn != null*/AND role_Kbn = /*roleKbn*//*END*/ " +
			"ORDER BY " +
				"ha_user_name ASC, ha_user_id ASC "
			)
	@Arguments( { "companyCd", "roleKbn" })
	public List<HansokuUserDto> selectByCompanyCd(Integer companyCd, String roleKbn );

	/**
	 * 会社コード/権限で取得
	 * @param companyCd
	 * @param roleKbn
	 * @return
	 */
	@Sql(
			  " SELECT DISTINCT"
			+        " d.*"
			+   " FROM hansoku_user a"
			+ "  INNER JOIN tenpo_group_mapping b"
			+     " ON b.company_cd = a.company_cd"
			+    " AND b.tenpo_group_no = a.tenpo_group_no"
			+  " INNER JOIN tenpo_group_mapping c"
			+     " ON c.company_cd = b.company_cd"
			+    " AND c.office_cd = b.office_cd"
			+  " INNER JOIN hansoku_user d"
			+     " ON d.company_cd = c.company_cd"
			+    " AND d.tenpo_group_no = c.tenpo_group_no"
			+  " INNER JOIN tenpo_group e"
			+     " ON e.company_cd = d.company_cd"
			+    " AND e.tenpo_group_no = d.tenpo_group_no"
			+  " WHERE a.company_cd = /*companyCd*/"
			+    " AND a.ha_user_id = /*haUserId*/"
			+    " AND (e.tenpo_group_kbn = '1' OR e.tenpo_group_kbn is null)"
			+ " /*IF roleKbn != null*/"
			+    " AND role_Kbn = /*roleKbn*/"
			+ " /*END*/ "
			+  " ORDER BY"
			+        " ha_user_name ASC"
			+       ", ha_user_id ASC"
		)
	@Arguments( { "companyCd", "roleKbn", "haUserId" })
	public List<HansokuUserDto> selectByCompanyCd2(Integer companyCd, String roleKbn, String haUserId);

	/**
	 * 会社コード/権限で取得
	 * @param companyCd
	 * @param roleKbn
	 * @return
	 */
	@Query(
			"company_cd = /*companyCd*/ " +
			"/*IF roleKbn != null*/AND role_Kbn = /*roleKbn*//*END*/ " +
			"ORDER BY " +
				"ha_user_name ASC, ha_user_id ASC "
			)
	@Arguments( { "companyCd", "roleKbn" })
	public List<HansokuUserDto> selectByCompanyCdNameCdSort(Integer companyCd, String roleKbn );

	/**
	 * 会社コード/権限で取得
	 * @param companyCd
	 * @param roleKbn
	 * @return
	 */
	@Query(
			"company_cd = /*companyCd*/ " +
			"/*IF roleKbn != null*/AND role_Kbn = /*roleKbn*//*END*/ " +
			"/*IF adminFlg != null*/AND ha_admin_user_flg = /*adminFlg*//*END*/ "
			)
	@Arguments( { "companyCd", "roleKbn", "adminFlg" })
	public List<HansokuUserDto> selectByRoleKbn(Integer companyCd, String roleKbn, Boolean adminFlg );

	/**
	 * 会社コード/画像登録ユーザーで取得
	 * @param companyCd
	 * @return
	 */
	@Query( "company_cd = /*companyCd*/ " +
			"AND ha_user_image IS NOT NULL " )
	@Arguments( { "companyCd" })
	public List<HansokuUserDto> imgeByCompanyCd( Integer companyCd );

	/**
	 * 会社コードを条件に全件数を取得
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"hansoku_user " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +

				// 2018/5/18 ユーザ検索時、フリガナも検索対象とする
				//	"/*IF haUserName != null*/AND ha_user_name LIKE '%' || /*haUserName*/ || '%' /*END*/ " +
	            "/*IF haUserName !=null*/AND ((replace(replace( " +
	            "translate(lower(ha_user_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
	            ", '　', ''), ' ', '') LIKE '%' || /*haUserName*/ || '%') /*END*/" +
				"/*IF haUserName != null*/ OR (replace(replace(lower(ha_user_furigana), '　', ''), ' ', '') LIKE '%' || /*haUserName*/ || '%')) /*END*/ " +
				"/*IF haUserGrpCd != null*/AND ha_user_grp_cd = /*haUserGrpCd*//*END*/ " +
				"/*IF roleKbn != null*/AND role_Kbn = /*roleKbn*//*END*/ " +
				"/*IF tenpoGroupNo != null*/AND tenpo_group_no = /*tenpoGroupNo*//*END*/ " +
				"/*IF rinxFeedRenpoGroupNo != null*/AND rinx_feed_tenpo_group_no = /*rinxFeedRenpoGroupNo*//*END*/ "+
				"/*IF executiveFlg != null*/AND executive_flg = /*executiveFlg*//*END*/ "
		)
	@Arguments( { "companyCd", "haUserName", "haUserGrpCd", "roleKbn", "tenpoGroupNo", "rinxFeedRenpoGroupNo","executiveFlg" } )
	public int selectCntByCompanyCd(Integer companyCd, String haUserName, Integer haUserGrpCd, String roleKbn, Integer tenpoGroupNo, Integer rinxFeedRenpoGroupNo, Boolean executiveFlg );

	/**
	 * 会社コードで取得
	 * @param companyCd
	 * @param roleKbn
	 * @return
	 */
	@Sql(
			"SELECT " +
				"hu.*, " +
				"get_item_name('" + HmConst.HCD_USER_ROLE + "', hu.role_kbn) AS roleKbnText, " +
				"/*IF cutHaUserNameSize!=null */ CASE WHEN /*cutHaUserNameSize*/15 < CHAR_LENGTH( hu.ha_user_name ) THEN SUBSTR( hu.ha_user_name,1,/*cutHaUserNameSize*/15) || '...' ELSE COALESCE(hu.ha_user_name, '　') END AS haUserCutNameDsp, /*END*/" +
				"(SELECT ha_user_grp_name FROM ha_user_group WHERE ha_user_grp_cd = hu.ha_user_grp_cd) as haUserGrpName, " +
				"(SELECT tenpo_group_name FROM tenpo_group WHERE tenpo_group_no = hu.tenpo_group_no) as tenpo_group_name, " +
				"(SELECT tenpo_group_kbn FROM tenpo_group WHERE tenpo_group_no = hu.tenpo_group_no) as tenpo_group_kbn, " +
				"COALESCE" +
				"(" +
					"(" +
						"SELECT " +
							"of.of_s_name AS of_short_name " +
						"FROM " +
							" tenpo_group_mapping tgm1 " +
							" INNER JOIN office of " +
								"ON tgm1.office_cd = of.office_cd " +
							" INNER JOIN tenpo_group tg " +
								"ON tgm1.tenpo_group_no = tg.tenpo_group_no " +
						"WHERE " +
							" tgm1.tenpo_group_no = hu.tenpo_group_no " +
							" AND tg.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' " +
					")" +
					"," +
					"(" +
						"SELECT " +
							"tenpo_group_name " +
						"FROM " +
							"tenpo_group " +
						"WHERE " +
							"tenpo_group_no = hu.tenpo_group_no" +
					")" +
				") as tenpo_group_name_disp " +
				",(SELECT tenpo_group_name FROM tenpo_group WHERE tenpo_group_no = hu.rinx_feed_tenpo_group_no) as rinx_feed_tenpo_group_name " +
			"FROM " +
				"hansoku_user hu " +
			"LEFT JOIN ha_user_all_dsp_order hua " +
				"ON hu.company_cd = hua.company_cd " +
				"AND hu.ha_user_id = hua.ha_user_id " +
			"WHERE " +
				"hu.company_cd = /*companyCd*/ " +

				// 2018/5/18 ユーザ検索時、フリガナも検索対象とする
				//	"/*IF haUserName != null*/AND hu.ha_user_name LIKE '%' || /*haUserName*/ || '%' /*END*/ " +
				"/*IF haUserName !=null*/AND ((replace(replace( " +
				"translate(lower(hu.ha_user_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
				", '　', ''), ' ', '') LIKE '%' || /*haUserName*/ || '%') /*END*/ " +
				"/*IF haUserName != null*/ OR (replace(replace(lower(hu.ha_user_furigana), '　', ''), ' ', '') LIKE '%' || /*haUserName*/ || '%')) /*END*/ " +

				"/*IF haUserGrpCd != null */AND ha_user_grp_cd = /*haUserGrpCd*//*END*/ " +
				"/*IF roleKbn != null*/AND role_Kbn = /*roleKbn*//*END*/ " +
				"/*IF tenpoGroupNo != null*/AND hu.tenpo_group_no = /*tenpoGroupNo*//*END*/ " +
				"/*IF rinxFeedRenpoGroupNo != null*/AND rinx_feed_tenpo_group_no = /*rinxFeedRenpoGroupNo*//*END*/ " +
				"/*IF executiveFlg != null*/AND executive_flg = /*executiveFlg*//*END*/ "+
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERNAME_ASC*/ORDER BY hu.ha_user_furigana ASC, hu.ha_user_name ASC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERNAME_DESC*/ORDER BY hu.ha_user_furigana DESC, hu.ha_user_name DESC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERGRP_ASC*/ORDER BY haUserGrpName ASC, hu.ha_user_name ASC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERGRP_DESC*/ORDER BY haUserGrpName DESC, hu.ha_user_name ASC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USER_DSP_ORDER_ASC*/ORDER BY hua.dsp_order ASC, hu.ha_user_name ASC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USER_DSP_ORDER_DESC*/ORDER BY hua.dsp_order DESC, hu.ha_user_name ASC/*END*/ " +
			"/*IF dispCntFrom != null*/ OFFSET /*dispCntFrom*/0 /*END*/" +
			"/*IF dispCnt != null*/ LIMIT /*dispCnt*/10 /*END*/"
		)
	@Arguments( { "companyCd", "haUserName", "haUserGrpCd", "roleKbn", "tenpoGroupNo", "sortType", "dispCntFrom", "dispCnt", "cutHaUserNameSize", "rinxFeedRenpoGroupNo" ,"executiveFlg"})
	public List<HansokuUserDto> selectOnCompany(Integer companyCd, String haUserName, Integer haUserGrpCd, String rolKbn, Integer tenpoGroupNo, String sortType, Integer dispCntFrom, Integer dispCnt, Integer cutHaUserNameSize, Integer rinxFeedRenpoGroupNo,Boolean executiveFlg);

	/**
	 * 販促ユーザーグループで取得
	 * @param companyCd
	 * @param haUserGrpCd 　［必須］　0:販促ユーザーグループ所属無し
	 * @return
	 */
	@Sql(
			"SELECT " +
				"hu.*, " +
				"get_item_name('" + HmConst.HCD_USER_ROLE + "', hu.role_kbn) AS roleKbnText, " +
				"/*IF cutHaUserNameSize!=null */ CASE WHEN /*cutHaUserNameSize*/15 < CHAR_LENGTH( hu.ha_user_name ) THEN SUBSTR( hu.ha_user_name,1,/*cutHaUserNameSize*/15) || '...' ELSE COALESCE(hu.ha_user_name, '　') END AS haUserCutNameDsp, /*END*/" +
				"(SELECT ha_user_grp_name FROM ha_user_group WHERE ha_user_grp_cd = hu.ha_user_grp_cd) as haUserGrpName " +
			"FROM " +
				"hansoku_user hu " +
			"WHERE " +
				"hu.company_cd = /*companyCd*/ " +
				"AND /*IF haUserGrpCd == 0 */ ha_user_grp_cd IS NULL " +
				"--ELSE ha_user_grp_cd = /*haUserGrpCd*/ /*END*/ " +
				"/*IF roleKbn != null*/AND role_Kbn = /*roleKbn*//*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERNAME_ASC*/ORDER BY hu.ha_user_name ASC, hu.ha_user_id ASC /*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERNAME_DESC*/ORDER BY hu.ha_user_name DESC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERGRP_ASC*/ORDER BY haUserGrpName ASC, hu.ha_user_name ASC/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERGRP_DESC*/ORDER BY haUserGrpName DESC, hu.ha_user_name ASC/*END*/ "
		)
	@Arguments( { "companyCd", "haUserGrpCd", "roleKbn", "sortType", "cutHaUserNameSize" })
	public List<HansokuUserDto> selectByGroupCd(Integer companyCd, Integer haUserGrpCd, String rolKbn, String sortType, Integer cutHaUserNameSize );


	/**
	 * 会社コードで取得（過去の売上担当者も取得）
	 * @param companyCd
	 * @param haUserGrpCd　null:全担当者　0：過去の担当者のみ
	 * @return
	 */
	@Sql(
			"SELECT " +
				"husa.haUserId, " +
				"husa.haUserName, " +
				"/*IF cutHaUserNameSize!=null */ husa.haUserCutNameDsp, /*END*/ " +
				"husa.tenpoGroupNo " +
			"FROM " +
				"(SELECT " +
					"hu.ha_user_id AS haUserId, " +
					"hu.ha_user_name AS haUserName, " +
					"hu.tenpo_group_no AS tenpoGroupNo " +
					"/*IF cutHaUserNameSize!=null */ , CASE WHEN /*cutHaUserNameSize*/15 < CHAR_LENGTH( hu.ha_user_name ) THEN SUBSTR( hu.ha_user_name,1,/*cutHaUserNameSize*/15) || '...' ELSE COALESCE(hu.ha_user_name, '　') END AS haUserCutNameDsp /*END*/ " +
				 "FROM " +
				 	"hansoku_user hu " +
				 "WHERE " +
				 	"hu.company_cd = /*companyCd*/ " +
				 	"/*IF haUserGrpCd != null*/AND ha_user_grp_cd = /*haUserGrpCd*//*END*/ " +
					"/*IF capacity0NonDisplayFlg*/ and hu.reservation_capacity > 0/*END*/ " +
				 "UNION " +
				 "SELECT " +
				 	"sa.haUserId, " +
				 	"sa.haUserName, " +
				 	"sa.tenpoGroupNo " +
				 	"/*IF cutHaUserNameSize!=null */, CASE WHEN /*cutHaUserNameSize*/15 < CHAR_LENGTH( sa.haUserName ) THEN SUBSTR( sa.haUserName,1,/*cutHaUserNameSize*/15) || '...' ELSE COALESCE(sa.haUserName, '　') END AS haUserCutNameDsp /*END*/ " +
				 "FROM " +
				 	"(SELECT " +
				 		"sa1.sal_ha_user_id AS haUserId, " +
				 		"huop.ha_user_name AS haUserName, " +
				 		"huop.tenpo_group_no AS tenpoGroupNo " +
				 	 "FROM " +
				 	 	"sales sa1 " +
				 	 "INNER JOIN " +
				 	 "(SELECT " +
				 	 	"huop1.* " +
				 	 "FROM " +
				 	 	"hansoku_user_of_period huop1 " +
				 	 "INNER JOIN " +
				 	  	"(SELECT " +
				 	  		"company_cd, " +
				 	  		"ha_user_id, " +
				 	  		"MAX(op_start_date) AS op_start_date " +
				 	  	"FROM " +
				 	  		"hansoku_user_of_period " +
				 	  	"WHERE company_cd = /*companyCd*/ " +
				 	  	"GROUP BY " +
				 	  		"company_cd, ha_user_id " +
				 	  	") huop2 " +
				 	  	"ON huop1.company_cd = huop2.company_cd " +
				 	  	"AND huop1.ha_user_id = huop2.ha_user_id " +
				 	  	"AND huop1.op_start_date = huop2.op_start_date " +
				 	 "WHERE huop1.company_cd = /*companyCd*/ " +
					"/*IF capacity0NonDisplayFlg*/ and huop1.reservation_capacity > 0/*END*/ " +
				 	 ") huop " +
				 	 "ON sa1.company_cd = huop.company_cd " +
				 	 "AND sa1.sal_ha_user_id = huop.ha_user_id " +
				 	 "WHERE " +
				 	 	"sa1.company_cd = /*companyCd*/ " +
				 	 	"AND sa1.sal_ha_user_id IS NOT NULL " +
				 	 "GROUP BY haUserId, haUserName, tenpoGroupNo " +
				 	") AS sa " +
				 "WHERE " +
				 	//過去の担当者指定時に現在登録されている担当者とかぶらないようにNOT EXISTS使用
				 	"NOT EXISTS ( " +
				 	"SELECT 1 FROM hansoku_user hu1 " +
				 	"WHERE hu1.company_cd = /*companyCd*/ " +
				 	"AND hu1.ha_user_id = sa.haUserId " +
					"/*IF capacity0NonDisplayFlg*/ and hu1.reservation_capacity > 0/*END*/ " +
				 	") " +
				 "ORDER BY haUserName ASC, haUserId ASC " +
				") AS husa " +
			"WHERE " +
				"husa.tenpoGroupNo IN " +
				"(SELECT " +
					"DISTINCT(tg2.tenpo_group_no) " +
				 "FROM " +
					"hansoku_user hu2 " +
				 "INNER JOIN " +
				 	"tenpo_group tg1 " +
				 "ON " +
				 	"hu2.company_cd = tg1.company_cd AND " +
				 	"hu2.tenpo_group_no = tg1.tenpo_group_no " +
				 "INNER JOIN " +
				 	"tenpo_group_mapping tgm1 " +
				 "ON " +
				 	"tg1.tenpo_group_no = tgm1.tenpo_group_no " +
				 "INNER JOIN " +
				 	"tenpo_group_mapping tgm2 " +
				 "ON " +
				 	"tgm1.office_cd = tgm2.office_cd " +
				 "INNER JOIN " +
				 	"tenpo_group tg2 " +
				 "ON " +
				 	"tg2.company_cd = /*companyCd*/ AND " +
				 	"tg2.tenpo_group_no = tgm2.tenpo_group_no " +
				 "WHERE " +
				 	"hu2.company_cd = /*companyCd*/ AND " +
				 	"hu2.ha_user_id = /*haUserId*/ AND " +
				 	"( (tg1.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ALL + "') OR " +
				 	"  (tg1.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' AND hu2.tenpo_group_no = tg2.tenpo_group_no) OR " +
				 	"  (tg1.tenpo_group_kbn IS NULL AND " +
				 	"    (hu2.tenpo_group_no = tg2.tenpo_group_no OR " +
				 	"     tg2.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "')" +
				 	"  )" +
				 	")" +
				")"
		)
	@Arguments( { "companyCd", "haUserGrpCd",  "cutHaUserNameSize", "haUserId", "capacity0NonDisplayFlg" })
	public List<HansokuUserDto> selectSalTanByCompanyHaUserId(Integer companyCd, Integer haUserGrpCd, Integer cutHaUserNameSize, String haUserId, boolean capacity0NonDisplayFlg );

	/**
	 * 会社コードで取得
	 * @param companyCd
	 * @param haUserGrpCd 　［必須］　0:販促ユーザーグループ所属無し
	 * @return
	 */
	@Sql(
			"SELECT " +
				"husa.haUserId, " +
				"husa.haUserName, " +
				"/*IF cutHaUserNameSize!=null */ husa.haUserCutNameDsp, /*END*/ " +
				"husa.tenpoGroupNo " +
			"FROM " +
				"(SELECT " +
					"hu.ha_user_id AS haUserId, " +
					"hu.ha_user_name AS haUserName, " +
					"hu.tenpo_group_no AS tenpoGroupNo " +
					"/*IF cutHaUserNameSize!=null */ , CASE WHEN /*cutHaUserNameSize*/15 < CHAR_LENGTH( hu.ha_user_name ) THEN SUBSTR( hu.ha_user_name,1,/*cutHaUserNameSize*/15) || '...' ELSE COALESCE(hu.ha_user_name, '　') END AS haUserCutNameDsp /*END*/ " +
				 "FROM " +
				 	"hansoku_user hu " +
				 "WHERE " +
				 	"hu.company_cd = /*companyCd*/ " +
					"/*IF capacity0NonDisplayFlg*/ and hu.reservation_capacity > 0/*END*/ " +
				 	"AND /*IF haUserGrpCd == 0 */ hu.ha_user_grp_cd IS NULL " +
					"--ELSE ha_user_grp_cd = /*haUserGrpCd*/ /*END*/ " +
				") AS husa " +
			"WHERE " +
				"husa.tenpoGroupNo IN " +
				"(SELECT " +
					"DISTINCT(tg2.tenpo_group_no) " +
				 "FROM " +
					"hansoku_user hu2 " +
				 "INNER JOIN " +
				 	"tenpo_group tg1 " +
				 "ON " +
				 	"hu2.company_cd = tg1.company_cd AND " +
				 	"hu2.tenpo_group_no = tg1.tenpo_group_no " +
				 "INNER JOIN " +
				 	"tenpo_group_mapping tgm1 " +
				 "ON " +
				 	"tg1.tenpo_group_no = tgm1.tenpo_group_no " +
				 "INNER JOIN " +
				 	"tenpo_group_mapping tgm2 " +
				 "ON " +
				 	"tgm1.office_cd = tgm2.office_cd " +
				 "INNER JOIN " +
				 	"tenpo_group tg2 " +
				 "ON " +
				 	"tg2.company_cd = /*companyCd*/ AND " +
				 	"tg2.tenpo_group_no = tgm2.tenpo_group_no " +
				 "WHERE " +
				 	"hu2.company_cd = /*companyCd*/ AND " +
				 	"hu2.ha_user_id = /*haUserId*/ AND " +
				 	"( (tg1.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ALL + "') OR " +
				 	"  (tg1.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' AND hu2.tenpo_group_no = tg2.tenpo_group_no) OR " +
				 	"  (tg1.tenpo_group_kbn IS NULL AND " +
				 	"    (hu2.tenpo_group_no = tg2.tenpo_group_no OR " +
				 	"     tg2.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "')" +
				 	"  )" +
				 	")" +
				")"
		)
	@Arguments( { "companyCd", "haUserGrpCd",  "cutHaUserNameSize", "haUserId", "capacity0NonDisplayFlg" })
	public List<HansokuUserDto> selectByCompanyHaUserId(Integer companyCd, Integer haUserGrpCd, Integer cutHaUserNameSize, String haUserId, boolean capacity0NonDisplayFlg );


	/**
	 * 売上データから販促ユーザーデータ取得（過去の販促ユーザー用）
	 * @param companyCd
	 * @param haUserCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	sal.sal_ha_user_id AS haUserId," +
			"	sal.sal_ha_user_name AS haUserName " +
			"FROM " +
			"	sales sal " +
			"WHERE " +
			"	sal.company_cd = /*companyCd*/ " +
			"	AND sal.sal_ha_user_id = /*haUserId*/ " +
			"ORDER BY sal.reg_date DESC " +
			"LIMIT 1 "
			)
	@Arguments( { "companyCd", "haUserId" } )
	public HansokuUserDto selectSalTanById( Integer companyCd, String haUserId );

	/**
	 * 主キーと更新日付による検索
	 * (ユーザ編集時、そのユーザ以外でIDが重複しているユーザ情報件数を取得)
	 * @param companyCd
	 * @param haUserId
	 * @param timestamp
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"hansoku_user " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"( " +
					"ha_user_id = /*haUserId*/ " +
					"AND " +
					"ha_user_id != /*haUserIdOld*/ " +
				") "
			)
	@Arguments( { "companyCd", "haUserId", "haUserIdOld" })
	public int selectCntByOldId(Integer companyCd, String haUserId, String haUserIdOld);

	/**
	 * 主キーによる検索２
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"hu.*, " +
				"(SELECT ha_user_grp_name FROM ha_user_group WHERE ha_user_grp_cd = hu.ha_user_grp_cd) as haUserGrpName " +
			"FROM " +
				"hansoku_user hu " +
			"WHERE " +
				"hu.company_cd = /*companyCd*/ " +
				"AND " +
				"hu.ha_user_id = /*haUserId*/ "
			)
	@Arguments( { "companyCd", "haUserId" })
	public HansokuUserDto selectById2(Integer companyCd, String haUserId);

	/**
	 * グループコードによる検索
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"hansoku_user " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_grp_cd = /*haUserGrpCd*/ "
			)
	@Arguments( { "companyCd", "haUserGrpCd" })
	public List<HansokuUserDto> selectByGrpCd( Integer companyCd, Integer haUserGrpCd );

	/**
	 * 会社コード・担当者名による検索
	 * @param companyCd
	 * @param haUserName
	 * @return
	 */
	@Sql(
			"SELECT " +
				"hu.* " +
			"FROM " +
				"hansoku_user hu " +
			"WHERE " +
				"hu.company_cd = /*companyCd*/ " +
				"AND " +
				"hu.ha_user_name = /*haUserName*/ "
			)
	@Arguments( { "companyCd", "haUserName" })
	public HansokuUserDto selectByHaUserName(Integer companyCd, String haUserName);

	/**
	 * 会社コード・担当者名による検索
	 * @param companyCd
	 * @param haUserName
	 * @return
	 */
	@Sql(
			"SELECT hu.* " +
			"FROM hansoku_user hu " +
			"WHERE hu.company_cd = /*companyCd*/ " +
			"AND TRANSLATE(hu.ha_user_name, '　 ', '') = TRANSLATE(/*haUserName*/, '　 ', '') " +
//			"AND (hu.reservation_capacity_web != 0 OR hu.reservation_capacity_web IS NULL) " + //LiveMembers限定なのでコメントアウト
			"AND EXISTS (" +
				"SELECT 1 " +
				"FROM tenpo_group tg " +
				"INNER JOIN tenpo_group_mapping tgm " +
				"ON tg.company_cd = tgm.company_cd " +
				"AND tg.tenpo_group_no = tgm.tenpo_group_no " +
				"AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
				"AND tgm.office_cd = /*officeCd*/ " +
				"WHERE tgm.tenpo_group_no = hu.tenpo_group_no " +
				"AND tgm.tenpo_group_no = hu.tenpo_group_no " +
			") "
		)
	@Arguments( { "companyCd", "officeCd", "haUserName" })
	public HansokuUserDto selectByHaUserName2(Integer companyCd, Integer officeCd, String haUserName);

	/**
	 * 販促ユーザグループ内での有無チェック
	 * @param companyCd
	 * @param haUserGrpCd　null:全販促ユーザ対象（過去の担当者を含まない） 0:所属無しのグループ検索
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COUNT( 1 ) " +
			"FROM " +
				"hansoku_user hu " +
			"WHERE " +
				"hu.company_cd = /*companyCd*/ " +
				"/*IF haUserGrpCd != null*/ " +
				"AND /*IF haUserGrpCd == 0 */ hu.ha_user_grp_cd IS NULL " +
				"	--ELSE hu.ha_user_grp_cd = /*haUserGrpCd*/ /*END*/ " +
				"/*END*/ " +
				"AND hu.ha_user_id = /*haUserId*/ "
		)
	@Arguments( { "companyCd", "haUserGrpCd", "haUserId" })
	public int selCheckGroupByHaUserId(Integer companyCd, Integer haUserGrpCd, String haUserId );

	/**
	 * 過去担当者での有無チェック
	 * @param companyCd
	 * @param haUserGrpCd　null:全販促ユーザ対象（過去の担当者を含まない）
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COUNT( 1 ) " +
			"FROM " +
				" sales sal " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.sal_kya_tantou_cd = /*haUserId*/ " +
				"AND NOT EXISTS ( SELECT 1 FROM hansoku_user hu WHERE hu.company_cd = /*companyCd*/ AND hu.ha_user_id = /*haUserId*/) " +
			"LIMIT 1 "
		)
	@Arguments( { "companyCd", "haUserId" })
	public int selCheckObByHaUserId(Integer companyCd, String haUserId );

	/**
	 * ログイン情報保存cookie内文字列による検索
	 * @param haLoginInfoCookieStr
	 * @return
	 */
	@Sql(
			"SELECT " +
				"hu.* " +
			"FROM " +
				"hansoku_user hu " +
			"WHERE " +
				"ha_login_info_cookie_str = /*haLoginInfoCookieStr*/ "
			)
	@Arguments( { "haLoginInfoCookieStr" })
	public HansokuUserDto selectByCookieSaveInfo( String haLoginInfoCookieStr );

	/**
	 * グループコードによる検索
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"CASE " +
					"WHEN hu.ha_user_grp_cd is null " +
					"THEN '' " +
					"ELSE hug.ha_user_grp_name " +
					"END as haUserGrpName " +
			"FROM " +
				"hansoku_user hu " +
				"LEFT OUTER JOIN ha_user_group hug ON hu.ha_user_grp_cd = hug.ha_user_grp_cd " +
			"WHERE " +
				"hu.company_cd = /*companyCd*/ " +
				"/*IF haUserGrpCd != null*/AND hu.ha_user_grp_cd = /*haUserGrpCd*//*END*/ " +
				"/*IF haUserName != null*/AND hu.ha_user_name like '%' || /*haUserName*/ || '%'/*END*/ " +
				"/*IF haUserId != null*/AND hu.ha_user_id != /*haUserId*//*END*/ " +
			"ORDER BY " +
				"hu.ha_user_name ASC, hu.ha_user_id ASC "
			)
	@Arguments( { "companyCd", "haUserGrpCd", "haUserName", "haUserId" })
	public List<HansokuUserDto> selectByHaUserNameGrpCd( Integer companyCd, Integer haUserGrpCd, String haUserName, String haUserId );

	/**
	 * 自動マーケティング期間終了通知の受取先を取得
	 * 会社コード/店舗グループNOで会社の管理者、店舗グループの所属ユーザ、引数のユーザIDのユーザを取得（重複はさせない）
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"hansoku_user " +
			"WHERE " +
				"company_cd = /*companyCd*/ AND " +
				"ha_user_mail IS NOT NULL AND " +
				"( (role_Kbn = '" + HmConst.USER_ROLE_ADMIN + "' AND " +
				   "ha_admin_user_flg = true) OR " +
				  "(tenpo_group_no = /*tenpoGroupNo*/ ) OR " +
				  "(ha_user_id = /*haUserId*/) ) "
			)
	@Arguments( { "companyCd", "tenpoGroupNo", "haUserId" })
	public List<HansokuUserDto> selectAutoMarketingEndSend(Integer companyCd, Integer tenpoGroupNo, String haUserId );

	/**
	 * 店舗の所属ユーザを取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Arguments( { "company_cd", "tenpo_group_no" })
	public List<HansokuUserDto> selectTenpoGroupUser(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * オフィスコードによる検索
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"hansoku_user hu " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"hu.company_cd = tgm.company_cd " +
			"AND " +
				"hu.tenpo_group_no = tgm.tenpo_group_no " +
			"AND " +
				"hu.company_cd = /*companyCd*/ " +
			"AND " +
				"tgm.office_cd = /*officeCd*/ "
			)
	@Arguments( { "companyCd", "officeCd" } )
	public Integer selectCountByOfficeCd( Integer companyCd, Integer officeCd );

	/**
	 * オフィスコードによる検索
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"hansoku_user hu " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"hu.company_cd = tgm.company_cd " +
			"AND " +
				"hu.tenpo_group_no = tgm.tenpo_group_no " +
			"AND " +
				"hu.company_cd = /*companyCd*/ " +
			"AND " +
				"tgm.office_cd = /*officeCd*/ " +
			"ORDER BY " +
				"hu.ha_user_id " +
			"/*IF dispCntFrom != null && dispCnt != null*/ " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/9 " +
			"/*END*/ "
			)
	@Arguments( { "companyCd", "officeCd", "dispCntFrom", "dispCnt" } )
	public List<HansokuUserDto> selectByOfficeCd( Integer companyCd, Integer officeCd, Integer dispCntFrom, Integer dispCnt );

	/**
	 * オフィスコードによる検索 担当スタッフ表示順によるソート<br>
	 * ※LiveMembersの担当フタッフに使用されるため予約管理で使用している権限も使うようにする (refs #370)
	 * @return
	 */
	@Sql(
			"SELECT hu.* " +
			"FROM user_service_part usp " +

			"INNER JOIN hansoku_user hu " +
			"ON hu.company_cd = usp.company_cd " +
			"AND hu.ha_user_id = usp.ha_user_id " +
			"AND hu.reservation_capacity > 0 " +

			"INNER JOIN tenpo_group_mapping tgm " +
			"ON tgm.company_cd = hu.company_cd " +
			"AND tgm.tenpo_group_no = hu.tenpo_group_no " +
			"AND tgm.office_cd = /*officeCd*/ " +

			"LEFT JOIN ha_user_dsp_order ha " +
			"ON ha.company_cd = hu.company_cd " +
			"AND ha.office_cd = tgm.office_cd " +
			"AND ha.ha_user_id = hu.ha_user_id " +

			"LEFT OUTER JOIN user_role ur " +
			"ON (ur.company_cd = hu.company_cd " +
			"AND ur.user_role_cd = hu.user_role_cd) " +

			"WHERE " +
			"usp.service_cd = '" + HmConst.SERVICE_CD_POS + "' " +
			"AND usp.func_cd = '" + HmConst.FUNC_CD_TERMINAL_USE + "' " +
			"AND usp.company_cd = /*companyCd*/ " +
			"AND (ur.reservation_disp is null or ur.reservation_disp = true) " +
			"AND (hu.reservation_capacity_web > 0 or hu.reservation_capacity_web is null)" +
			"AND NOT EXISTS ( " +
				"SELECT * FROM ha_user_not_goods hung " +
				"WHERE hu.company_cd = hung.company_cd " +
				"AND hu.ha_user_id = hung.ha_user_id " +
				"AND hung_goods_id IN /*goodsIdList*/('aaa', 'bbb')) " +
			"ORDER BY ha.dsp_order ASC, hu.ha_user_id ASC " +
			"/*IF dispCntFrom != null && dispCnt != null*/ " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/9 " +
			"/*END*/ "
			)
	@Arguments( { "companyCd", "officeCd", "goodsIdList", "dispCntFrom", "dispCnt"} )
	public List<HansokuUserDto> selectByOfficeCdOrderDsp( Integer companyCd, Integer officeCd, List<String> goodsIdList, Integer dispCntFrom, Integer dispCnt );

	/**
	 * オフィスコードによる検索 担当スタッフ表示順によるソート
	 * 予約排他制御用に対象店舗のスタッフを取得
	 *
	 * @return
	 */
	@Sql(
			"SELECT hu.* " +
			"FROM hansoku_user hu " +
			"INNER JOIN tenpo_group_mapping tgm ON tgm.company_cd = hu.company_cd AND tgm.tenpo_group_no = hu.tenpo_group_no AND tgm.office_cd = /*officeCd*/ " +
			"LEFT JOIN ha_user_dsp_order ha ON ha.company_cd = hu.company_cd AND ha.office_cd = tgm.office_cd AND ha.ha_user_id = hu.ha_user_id " +
			"WHERE hu.company_cd = /*companyCd*/ " +
			"AND hu.reservation_capacity > 0 " +
			"/*IF liveMembersFlg*/" +
				"AND (hu.reservation_capacity_web > 0 or hu.reservation_capacity_web is null)" +
			"/*END*/" +
			"/*IF goodsIdList != null*/" +
			"AND NOT EXISTS ( " +
				"SELECT * FROM ha_user_not_goods hung " +
				"WHERE hu.company_cd = hung.company_cd " +
				"AND hu.ha_user_id = hung.ha_user_id " +
				"AND hung_goods_id IN /*goodsIdList*/('aaa', 'bbb')) " +
			"/*END*/" +
			"ORDER BY ha.dsp_order ASC, hu.ha_user_id ASC "
			)
	@Arguments( { "companyCd", "officeCd", "goodsIdList", "liveMembersFlg"} )
	public List<HansokuUserDto> selectByOfficeCdForExclusiveCheck( Integer companyCd, Integer officeCd, List<String> goodsIdList, boolean liveMembersFlg );


	/**
	 * オフィスコードによる検索 担当スタッフ表示順によるソート(OMG用)
	 * 商品IDによる絞り込みなし
	 * @return
	 */
	@Sql(
			"SELECT hu.* " +
			"FROM hansoku_user hu " +
			"INNER JOIN tenpo_group_mapping tgm ON tgm.company_cd = hu.company_cd AND tgm.tenpo_group_no = hu.tenpo_group_no AND tgm.office_cd = /*officeCd*/ " +
			"LEFT JOIN ha_user_dsp_order ha ON ha.company_cd = hu.company_cd AND ha.office_cd = tgm.office_cd AND ha.ha_user_id = hu.ha_user_id " +
			"LEFT OUTER JOIN user_role ur ON (ur.company_cd = hu.company_cd AND ur.user_role_cd = hu.user_role_cd) " +
			"WHERE hu.company_cd = /*companyCd*/ " +
			"AND (ur.reservation_disp is null or ur.reservation_disp = true) " +
			"AND hu.reservation_capacity > 0 " +
			"AND (hu.reservation_capacity_web > 0 or hu.reservation_capacity_web is null)" +
			"ORDER BY ha.dsp_order ASC, hu.ha_user_id ASC " +
			"/*IF dispCntFrom != null && dispCnt != null*/ " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/9 " +
			"/*END*/ "
			)
	@Arguments( { "companyCd", "officeCd", "goodsIdList", "dispCntFrom", "dispCnt"} )
	public List<HansokuUserDto> selectAllByOfficeCdOrderDsp( Integer companyCd, Integer officeCd, Integer dispCntFrom, Integer dispCnt );

	/**
	 * オフィスコードと販促ユーザIDによる検索
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"hansoku_user hu " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"hu.company_cd = tgm.company_cd " +
			"AND " +
				"hu.tenpo_group_no = tgm.tenpo_group_no " +
			"AND " +
				"hu.company_cd = /*companyCd*/ " +
			"AND " +
				"tgm.office_cd = /*officeCd*/ " +
			"/*IF haUserId != null*/AND hu.ha_user_id = /*haUserId*//*END*/ " +
			"ORDER BY " +
				"hu.ha_user_id " +
			"/*IF dispCntFrom != null && dispCnt != null*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/9/*END*/ "
			)
	@Arguments( { "companyCd", "officeCd", "haUserId", "dispCntFrom", "dispCnt" } )
	public List<HansokuUserDto> selectByCompanyCdOfficeCdHaUserId( Integer companyCd, Integer officeCd, String haUserId, Integer dispCntFrom, Integer dispCnt );

	/**
	 * POS端末使用可能担当者取得
	 * @param 会社コード、オフィスコード、集計月、担当名カットサイズ、担当グループ
	 * @return
	 */
	@Sql(
			"SELECT " +
				"hu.* " +
				"/*IF cutHaUserNameSize!=null */" +
					"," +
					"CASE WHEN /*cutHaUserNameSize*/ < CHAR_LENGTH( hu.ha_user_name ) THEN " +
						"SUBSTR( hu.ha_user_name,1,/*cutHaUserNameSize*/) || '...' " +
					"ELSE " +
						"COALESCE(hu.ha_user_name, '　') " +
					"END AS haUserCutNameDsp " +
				"/*END*/ " +
			"FROM " +
				"user_service_part usp " +
			"INNER JOIN " +
				"hansoku_user hu " +
			"ON " +
				"hu.company_cd = usp.company_cd " +
				"AND hu.ha_user_id = usp.ha_user_id " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"hu.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE " +
				"usp.service_cd = '" + HmConst.SERVICE_CD_POS + "' " +
				"AND usp.func_cd = '" + HmConst.FUNC_CD_TERMINAL_USE + "' " +
				"AND usp.company_cd = /*companyCd*/ " +
				"AND tgm.office_cd = /*officeCd*/ " +
			"ORDER BY " +
				"hu.ha_user_id ASC "
			)
	@Arguments( { "companyCd", "officeCd", "cutHaUserNameSize" })
	public List<HansokuUserDto> selectPosTermTantou( Integer companyCd,Integer officeCd, Integer cutHaUserNameSize);

	/**
	 * POS端末使用可能担当者取得
	 * @param 会社コード、オフィスコード、集計月、担当名カットサイズ、担当グループ
	 * @return
	 */
	@Sql(
			"SELECT " +
				"hu.* " +
				"/*IF cutHaUserNameSize!=null */" +
					"," +
					"CASE WHEN /*cutHaUserNameSize*/ < CHAR_LENGTH( hu.ha_user_name ) THEN " +
						"SUBSTR( hu.ha_user_name,1,/*cutHaUserNameSize*/) || '...' " +
					"ELSE " +
						"COALESCE(hu.ha_user_name, '　') " +
					"END AS haUserCutNameDsp " +
				"/*END*/ " +
			"FROM " +
				"user_service_part usp " +
			"INNER JOIN " +
				"hansoku_user hu " +
			"ON " +
				"hu.company_cd = usp.company_cd " +
				"AND hu.ha_user_id = usp.ha_user_id " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"hu.tenpo_group_no = tgm.tenpo_group_no " +
			"LEFT JOIN ha_user_dsp_order dsp ON dsp.company_cd = hu.company_cd AND dsp.office_cd = tgm.office_cd AND dsp.ha_user_id = hu.ha_user_id " +

//			"LEFT OUTER JOIN user_role ur ON (ur.company_cd = hu.company_cd AND ur.user_role_cd = hu.user_role_cd) " +

			"WHERE " +
				"usp.service_cd = '" + HmConst.SERVICE_CD_POS + "' " +
				"AND usp.func_cd = '" + HmConst.FUNC_CD_TERMINAL_USE + "' " +
				"AND usp.company_cd = /*companyCd*/ " +
				"AND tgm.office_cd = /*officeCd*/ " +
//				"AND (ur.reservation_disp is null or ur.reservation_disp = true) " +

			"ORDER BY " +
				"dsp.dsp_order ASC, hu.ha_user_id ASC "
			)
	@Arguments( { "companyCd", "officeCd", "cutHaUserNameSize" })
	public List<HansokuUserDto> selectPosTermTantouOrderDsp( Integer companyCd,Integer officeCd, Integer cutHaUserNameSize);

	/**
	 * 店舗内で権限を持つユーザ
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param serviceCd
	 * @param funcCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"hu.* " +
			"FROM " +
				"user_service_part usp " +
			"INNER JOIN " +
				"hansoku_user hu " +
			"ON " +
				"hu.company_cd = usp.company_cd " +
				"AND hu.ha_user_id = usp.ha_user_id " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"hu.tenpo_group_no = tgm.tenpo_group_no " +
			"LEFT JOIN ha_user_dsp_order dsp ON dsp.company_cd = hu.company_cd AND dsp.office_cd = tgm.office_cd AND dsp.ha_user_id = hu.ha_user_id " +

//			"LEFT OUTER JOIN user_role ur ON (ur.company_cd = hu.company_cd AND ur.user_role_cd = hu.user_role_cd) " +

			"WHERE " +
				"usp.service_cd = /*serviceCd*/ " +
				"AND usp.func_cd = /*funcCd*/ " +
				"AND usp.company_cd = /*companyCd*/ " +
				"AND tgm.office_cd = /*officeCd*/ " +
//				"AND (ur.reservation_disp is null or ur.reservation_disp = true) " +

			"ORDER BY " +
				"dsp.dsp_order ASC, hu.ha_user_id ASC "
			)
	@Arguments( { "companyCd", "officeCd", "serviceCd", "funcCd" })
	public List<HansokuUserDto> selectAllowUserByOfficeCd( Integer companyCd,Integer officeCd, String serviceCd, String funcCd);


	/**
	 * 最大または最小売上ユーザー取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param maxFlag
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
			"SELECT " +
				"hu.* " +
			"FROM ( " +
				"SELECT " +
					"DISTINCT ON(hup.company_cd,hup.ha_user_id) " +
					"hup.company_cd, " +
					"hup.ha_user_id, " +
					"hup.ha_user_name, " +
					"hup.ha_pass, " +
					"hup.ha_user_mail, " +
					"hup.ha_user_image, " +
					"hup.ha_user_bikou, " +
					"hup.role_kbn, " +
					"hup.init_service_cd, " +
					"hup.init_part_id, " +
					"hup.init_kokyaku_youto_kbn, " +
					"hup.reg_user, " +
					"hup.reg_date, " +
					"hup.upd_user, " +
					"hup.upd_date, " +
					"hup.init_mail_folder, " +
					"hup.init_mail_app, " +
					"hup.ha_pass_upd_date, " +
					"hup.ha_user_grp_cd, " +
					"hup.ha_admin_user_flg, " +
					"hup.ha_user_data_dir, " +
					"hup.ha_user_sex, " +
					"hup.tenpo_group_no, " +
					"hup.ha_login_info_cookie_str, " +
					"hup.ha_todo_takeover_kbn, " +
					"hup.ha_todo_alert_time, " +
					"hup.ha_todo_takeover_confirm_date, " +
					"hup.ha_jmlist_disp_kbn, " +
					"hup.ha_user_furigana " +
				"FROM " +
					"hansoku_user_of_period hup " +
				"WHERE " +
					"hup.company_cd = /*companyCd*/ " +
					"AND to_char(cast(/*startDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') < to_char(hup.op_end_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND to_char(cast(/*endDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') >= to_char(hup.op_start_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
				"ORDER BY " +
					"hup.company_cd ASC,hup.ha_user_id ASC,hup.op_start_date DESC " +
			") hu " +
			"LEFT JOIN ( " +
				"SELECT " +
					"sal1.sal_ha_user_id,SUM(sal1.sal_total) AS total " +
				"FROM " +
					"sales sal1 " +
				"WHERE " +
					"sal1.company_cd = /*companyCd*/ " +
					"AND sal1.sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' " +
					"AND to_char(sal1.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') BETWEEN " +
							"to_char(cast(/*startDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') " +
							"AND to_char(cast(/*endDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND sal1.office_cd = tgm.office_cd " +
					") " +
				"GROUP BY " +
					"sal1.sal_ha_user_id " +
			") sal " +
			"ON " +
				"hu.ha_user_id = sal.sal_ha_user_id " +
			"ORDER BY " +
				"COALESCE(sal.total,0) /*IF maxFlag*/DESC--ELSEASC/*END*/, " +
				"hu.ha_user_id ASC " +
			"LIMIT 1 " +
			"OFFSET 0 ")
	@Arguments({ "companyCd", "tenpoGroupNo", "maxFlag", "startDate", "endDate" })
	public HansokuUserDto selectUserMaxMin(Integer companyCd,Integer tenpoGroupNo,boolean maxFlag,Timestamp startDate,Timestamp endDate);

	/**
	 * 店舗グループに所属する店舗のユーザを取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT hu.* " +
			  "FROM hansoku_user hu " +
		"INNER JOIN ( " +
			  		"SELECT tgm1.company_cd, " +
			  			   "tgm1.tenpo_group_no " +
			  		"FROM tenpo_group_mapping tgm1 " +
			  "INNER JOIN tenpo_group_mapping tgm2 " +
			  		  "ON tgm1.company_cd = tgm2.company_cd " +
			  		 "AND tgm1.office_cd = tgm2.office_cd " +
			  		 "AND tgm2.company_cd = /*companyCd*/ " +
			  		 "AND tgm2.tenpo_group_no = /*tenpoGroupNo*/ " +
			   "GROUP BY tgm1.company_cd, tgm1.tenpo_group_no ) tgm " +
			   "ON  hu.company_cd = tgm.company_cd " +
			  "AND  hu.tenpo_group_no = tgm.tenpo_group_no "
		)
	@Arguments({ "companyCd", "tenpoGroupNo" })
	public List<HansokuUserDto> selectTenpoGroupHaUser(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * スタッフを会社コード、オフィスコードにより検索
	 * @return
	 */
	@Sql(
			"SELECT hu.* " +
			"FROM " +
				"hansoku_user hu " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"hu.company_cd = tgm.company_cd " +
			"AND " +
				"hu.tenpo_group_no = tgm.tenpo_group_no " +
			"AND " +
				"hu.company_cd = /*companyCd*/ " +
			"AND " +
				"tgm.office_cd = /*officeCd*/ "
		)
	@Arguments( { "companyCd", "officeCd" } )
	public List<HansokuUserDto> selectByOfficeCdHoliday( Integer companyCd, Integer officeCd);

	/**
	 * スタッフを会社コード、オフィスコードにより検索
	 * @return
	 */
	@Sql(
					"SELECT "+
					"    T1.* "+
					"FROM "+
					"    ( "+
					"        SELECT "+
					"            hu.*, "+
					"            tgm.office_cd  "+
					"            FROM hansoku_user hu "+
					"            INNER JOIN "+
					"                tenpo_group_mapping tgm "+
					"            ON  hu.company_cd = tgm.company_cd "+
					"            AND hu.tenpo_group_no = tgm.tenpo_group_no "+
					"    ) T1 "+
					"    INNER JOIN "+
					"        ha_user_dsp_order hudo "+
					"    ON  T1.company_cd = hudo.company_cd "+
					"    AND T1.ha_user_id = hudo.ha_user_id "+
					"    AND T1.office_cd = hudo.office_cd "+
					"WHERE "+
					"    T1.company_cd = /*companyCd*/ "+
					"AND T1.office_cd = /*officeCd*/ "+
					"ORDER BY "+
					"    hudo.dsp_order, "+
					"    T1.ha_user_id"
		)
	@Arguments( { "companyCd", "officeCd" } )
	public List<HansokuUserDto> selectByOfficeCdHoliday2( Integer companyCd, Integer officeCd);

	/**
	 * スタッフを会社コード、オフィスコードにより検索(ソート有)
	 * @return
	 */
	@Sql(
			"SELECT hu.* " +
			"FROM hansoku_user hu " +

			"INNER JOIN tenpo_group_mapping tgm " +
			"ON hu.company_cd = tgm.company_cd " +
			"AND hu.tenpo_group_no = tgm.tenpo_group_no " +

			"LEFT JOIN ha_user_dsp_order ha " +
			"ON ha.company_cd = hu.company_cd " +
			"AND ha.office_cd = tgm.office_cd " +
			"AND ha.ha_user_id = hu.ha_user_id " +

			"WHERE hu.company_cd = /*companyCd*/ " +
			"AND tgm.office_cd = /*officeCd*/ " +

			"ORDER BY ha.dsp_order ASC, hu.ha_user_id ASC "
		)
	@Arguments( { "companyCd", "officeCd" } )
	public List<HansokuUserDto> selectByOfficeCdSort( Integer companyCd, Integer officeCd);

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * @param dto
	 * @return
	 */
	public int insert(HansokuUserDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * ユーザIDの更新
	 * @param companyCd
	 * @param haUserId		変更後ユーザID
	 * @param haUserIdOld	変更前ユーザID
	 * @param updDate
	 * @return
	 */
	@Sql(
			"UPDATE hansoku_user SET ha_user_id = /*haUserId*/ WHERE company_cd = /*companyCd*/ AND ha_user_id = /*haUserIdOld*/ AND upd_date = /*timestamp*/ "
			)
	@Arguments({ "companyCd", "haUserId", "haUserIdOld", "timestamp" })
	public int updateHaUserId( Integer companyCd, String haUserId, String haUserIdOld, Timestamp timestamp );

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(HansokuUserDto dto);

	/**
	 * 最初に表示する画面をNULLに更新
	 * @param companyCd
	 * @param haUserId		変更後ユーザID
	 * @return
	 */
	@Sql(
			"UPDATE HANSOKU_USER SET INIT_SERVICE_CD = NULL, INIT_PART_ID = NULL WHERE COMPANY_CD = /*companyCd*/ AND HA_USER_ID = /*haUserId*/"
			)
	@Arguments({ "companyCd", "haUserId" })
	public int updateNullInitPage( Integer companyCd, String haUserId );

	/**
	 * 最初に表示する顧客VIEWをNULLに更新
	 * @param companyCd
	 * @param haUserId		変更後ユーザID
	 * @return
	 */
	@Sql(
			"UPDATE HANSOKU_USER SET INIT_KOKYAKU_YOUTO_KBN = NULL WHERE COMPANY_CD = /*companyCd*/ AND HA_USER_ID = /*haUserId*/"
			)
	@Arguments({ "companyCd", "haUserId" })
	public int updateNullKokyakuYouto( Integer companyCd, String haUserId );

	/**
	 * グループコードをnullに更新
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"hansoku_user " +
			"SET " +
				"ha_user_grp_cd = null " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_grp_cd = /*HaUserGrpCd*/"
			)
	@Arguments({ "companyCd", "HaUserGrpCd" })
	public int updateGrpCd( Integer companyCd, Integer HaUserGrpCd );

	/**
	 * ジョイントメールの表示に関するデータを初期化
	 * @return
	 */
	// 2010/11/29 hamada add
	// hansoku_userテーブルにinit_jm_setting_tabがない為修正
//	@Sql(
//			"UPDATE " +
//				"hansoku_user " +
//			"SET " +
//				"init_mail_folder = null, " +
//				"init_mail_app = null, " +
//				"init_jm_setting_tab = null " +
//			"WHERE " +
//				"company_cd = /*companyCd*/"
//			)
	@Sql(
			"UPDATE " +
				"hansoku_user " +
			"SET " +
				"init_mail_folder = null, " +
				"init_mail_app = null " +
			"WHERE " +
				"company_cd = /*companyCd*/"
			)
	@Arguments({ "companyCd" })
	public int updateClearJMData( Integer companyCd );

	/**
	 * ログイン情報保存cookie内文字列を更新
	 * （旧クッキー内文字列を条件にする）
	 * @param haLoginInfoCookieStr
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"hansoku_user " +
			"SET " +
				"ha_login_info_cookie_str = /*newStr*/ " +
			"WHERE " +
				"ha_login_info_cookie_str = /*oldStr*/ "
			)
	@Arguments( { "newStr", "oldStr" })
	public int updateCookieSaveInfoByRandStr( String newStr, String oldStr );

	/**
	 * ログイン情報保存cookie内文字列を更新
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"hansoku_user " +
			"SET " +
				"ha_login_info_cookie_str = /*newStr*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/ "
			)
	@Arguments( { "newStr", "companyCd", "haUserId" })
	public int updateCookieSaveInfoByHaUserId( String newStr, Integer companyCd, String haUserId );

	/**
	 * ToDoに関する設定情報を更新
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"hansoku_user " +
			"SET " +
				"ha_todo_takeover_kbn = /*haTodoTakeoverKbn*/, " +
				"ha_todo_alert_time = /*haTodoAlertTime*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/ "
			)
	@Arguments( { "haTodoTakeoverKbn", "haTodoAlertTime", "companyCd", "haUserId" })
	public int updateTodoSettingByHaUserId( String haTodoTakeoverKbn, BigDecimal haTodoAlertTime, Integer companyCd, String haUserId );

	/**
	 * 最終繰り越し確認日付更新
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"hansoku_user " +
			"SET " +
				"ha_todo_takeover_confirm_date = /*haTodoTakeoverConfirmDate*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/ "
			)
	@Arguments( { "haTodoTakeoverConfirmDate", "companyCd", "haUserId" })
	public int updateTodoTakeoverConfirmDate( Timestamp haTodoTakeoverConfirmDate, Integer companyCd, String haUserId );

	/**
	 * ユーザIDの更新
	 * @param companyCd
	 * @param haUserId		変更後ユーザID
	 * @param haUserIdOld	変更前ユーザID
	 * @param updDate
	 * @return
	 */
	@Sql(
			"UPDATE hansoku_user SET ha_admin_user_flg = /*afterAdminUserFlg*/ WHERE company_cd = /*companyCd*/ AND ha_admin_user_flg = /*beforeAdminUserFlg*/ "
			)
	@Arguments({ "companyCd", "beforeAdminUserFlg", "afterAdminUserFlg" })
	public int updateAdminUserFlg( Integer companyCd, boolean beforeAdminUserFlg, boolean afterAdminUserFlg );
	/**
	 * ジョイントメール一覧画面における一覧表示方法区分を更新
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"hansoku_user " +
			"SET " +
				"ha_jmlist_disp_kbn = /*haJmlistDispKbn*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/"
			)
	@Arguments({ "companyCd", "haUserId", "haJmlistDispKbn" })
	public int updateJmlistDispKbn( Integer companyCd, String haUserId, String haJmlistDispKbn  );

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 会社コードで削除
	 * @param companyCd
	 * @param roleKbn		NULL区分条件無効
	 * @return@SqlFile
	 */
	@Sql(
			"DELETE " +
			"FROM hansoku_user " +
			"WHERE " +
			"/*IF companyCd!=null*/company_cd =  /*companyCd*/35/*END*/ " +
			"/*IF roleKbn != null*/AND role_Kbn = /*roleKbn*/'2'/*END*/ ")
	@Arguments( { "companyCd", "roleKbn" } )
	public int deleteByCompanyCd(Integer companyCd, String roleKbn );

	/**
	 * @param dto
	 * @return
	 */
	public int delete(HansokuUserDto dto);

	/**
	 * ログインロックフラグの更新
	 * @param companyCd
	 * @param haUserId
	 * @param haLoginLockFlg
	 * @return
	 */
	@Sql(
			"UPDATE hansoku_user SET ha_login_lock_flg = /*haLoginLockFlg*/ WHERE company_cd = /*companyCd*/ AND ha_user_id = /*haUserId*/ "
			)
	@Arguments({ "companyCd", "haUserId", "haLoginLockFlg" })
	public int updateHaLoginLockFlg( Integer companyCd, String haUserId, boolean haLoginLockFlg );

	/**
	 * 責任者ユーザの情報を取得する
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"hansoku_user " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND ha_admin_user_flg = true"

			)
	@Arguments( { "companyCd" } )
	public HansokuUserDto selectAdminUser( Integer companyCd );

	/**
	 * 責任者登録メールアドレスの存在チェック
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"hansoku_user " +
			"WHERE ha_user_mail = /*haUserMail*/ " +
			"AND company_cd = /*companyCd*/ " +
			"AND ha_admin_user_flg = true"
			)
	@Arguments( { "companyCd","haUserMail"} )
	public List<HansokuUserDto> selectAdminUserByMailAdress(Integer companyCd, String haUserMail );

	/**
	 * 職種を含むユーザ属性の取得
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
        "select hu.*, ur.reservation_disp from hansoku_user hu " +
        "left outer join user_role ur on (hu.company_cd = ur.company_cd and hu.user_role_cd = ur.user_role_cd) " +
        "where hu.company_cd = /*companyCd*/ and hu.ha_user_id = /*haUserId*/"
		)
	@Arguments( { "companyCd", "haUserId" })
	public HansokuUserDto selectOnUserRoleById(Integer companyCd, String haUserId);

	/**
	 * 期間化からのユーザ取得
	 *
	 * @param companyCd
	 * @param haUserId
	 * @param targetDate(yyyymmdd)
	 * @return
	 */
	@Sql(
        "select uop.*, ur.user_role_name from hansoku_user_of_period uop " +
        "left outer join user_role ur on (ur.company_cd = uop.company_cd and ur.user_role_cd = uop.user_role_cd) " +
        "where " +
        "uop.company_cd = /*companyCd*/ and uop.ha_user_id = /*haUserId*/ " +
        "and to_char(uop.op_start_date, 'yyyymmdd') <= /*targetDate*/ and to_char(uop.op_end_date, 'yyyymmdd') > /*targetDate*/ "
		)
	@Arguments( { "companyCd", "haUserId", "targetDate" })
	public HansokuUserDto selectByPeriod(Integer companyCd, String haUserId, String targetDate);



	@Sql(
		" SELECT " +
		"   * " +
		" FROM " +
		"     hansoku_user_of_period hup " +
		" WHERE " +
		"     hup.company_cd = /*companyCd*/ " +
		"     AND ha_user_id = /*haUserId*/ " +
		"     AND ( " +
		"                ( op_start_date <= /*startTime*/ AND op_end_date >= /*startTime*/ ) " +
		"             OR ( op_start_date <= /*endTime*/ AND op_end_date >= /*endTime*/ ) " +
		"         ) " +
		" ORDER BY " +
		"     op_end_date desc " +
		" LIMIT 1 OFFSET 0; "
	)
	@Arguments( { "companyCd", "haUserId", "startTime" , "endTime" })
	public HansokuUserDto selectByPeriodLatestUser( Integer companyCd , String haUserId , Timestamp startTime , Timestamp endTime );


	/**
	 * 取得サービス権限からのユーザ取得
	 *
	 * @param companyCd
	 * @param funcCd
	 * @return
	 */
	@Sql(
		"SELECT " +
			"hu.* " +
			",hua.dsp_order " +
		"FROM " +
			"hansoku_user hu " +
		"LEFT JOIN ha_user_all_dsp_order hua " +
			"ON hu.company_cd = hua.company_cd " +
			"AND hu.ha_user_id = hua.ha_user_id " +
		"WHERE " +
			"hu.company_cd = /*companyCd*/ " +
			"AND " +
			"( " +
				"hu.ha_user_id IN ( " +
					"SELECT " +
						"ha_user_id " +
					"FROM " +
						"user_service_part " +
					"WHERE " +
						"company_cd		= /*companyCd*/ " +
						"AND func_cd	= /*funcCd*/ " +
				") " +
				"OR " +
				"hu.ha_user_grp_cd IN ( " +
					"SELECT " +
						"ha_user_grp_cd " +
					"FROM " +
						"user_grp_service_part " +
					"WHERE " +
						"company_cd		= /*companyCd*/ " +
						"AND func_cd	= /*funcCd*/ " +
				") " +
			") " +
		"ORDER BY " +
			"hua.dsp_order, hu.ha_user_id"
	)
	@Arguments( { "companyCd", "funcCd" })
	public List<HansokuUserDto> getAuthUserCst(Integer companyCd, String funcCd);

	/**
	 * 取得サービス権限からのユーザ取得
	 *
	 * @param companyCd
	 * @param funcCd
	 * @return
	 */
	@Sql(
		"SELECT " +
			"* " +
		"FROM " +
			"hansoku_user " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND " +
			"( " +
				"ha_user_id IN ( " +
					"SELECT " +
						"ha_user_id " +
					"FROM " +
						"user_service_part " +
					"WHERE " +
						"company_cd		= /*companyCd*/ " +
						"AND func_cd	= /*funcCd*/ " +
				") " +
				"OR " +
				"ha_user_grp_cd IN ( " +
					"SELECT " +
						"ha_user_grp_cd " +
					"FROM " +
						"user_grp_service_part " +
					"WHERE " +
						"company_cd		= /*companyCd*/ " +
						"AND func_cd	= /*funcCd*/ " +
				") " +
			") " +
		"ORDER BY " +
			"ha_user_id"
	)
	@Arguments( { "companyCd", "funcCd" })
	public List<HansokuUserDto> getAuthUser(Integer companyCd, String funcCd);

	/**
	 * 取得サービス権限からのユーザ取得
	 *
	 * @param companyCd
	 * @param funcCd
	 * @return
	 */
	@Sql(
		"SELECT " +
			"* " +
		"FROM " +
			"hansoku_user " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND ha_admin_user_flg = TRUE " +
			"AND " +
			"( " +
				"ha_user_id IN ( " +
					"SELECT " +
						"ha_user_id " +
					"FROM " +
						"user_service_part " +
					"WHERE " +
						"company_cd		= /*companyCd*/ " +
				") " +
				"OR " +
				"ha_user_grp_cd IN ( " +
					"SELECT " +
						"ha_user_grp_cd " +
					"FROM " +
						"user_grp_service_part " +
					"WHERE " +
						"company_cd		= /*companyCd*/ " +
				") " +
			") " +
		"ORDER BY " +
			"ha_user_id"
	)
	@Arguments( { "companyCd" })
	public List<HansokuUserDto> getAdminUser(Integer companyCd);

	/**
	 * 指定期間にヘルプ設定されているユーザを取得する
	 * @param companyCd
	 * @param officeCd
	 * @param goodsIdList
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
			" SELECT " +
			"  hu.* " +
			" FROM " +
			"  hansoku_user hu " +

			" INNER JOIN  " +
			"  ( SELECT  " +
			"     company_cd " +
			"    ,ha_user_id " +
			"  FROM " +
			"    ha_user_help  " +
			"  WHERE " +
			"      to_char(help_date, '" + HmConst.FORMAT_YYYYMMDD + "') " +
			"  BETWEEN to_char(cast(/*startDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "')  AND " +
			"  to_char(cast(/*endDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "')" +
			"  AND help_office_cd = /*officeCd*/ " +
			"  GROUP BY  " +
			"     company_cd " +
			"    ,ha_user_id " +
			"  ) huh ON " +
			"  hu.company_cd = huh.company_cd " +
			" AND hu.ha_user_id = huh.ha_user_id " +

			" LEFT OUTER JOIN user_role ur ON " +
			"  hu.company_cd = ur.company_cd " +
			" AND hu.user_role_cd = ur.user_role_cd " +

			" WHERE " +
			"  hu.company_cd = /*companyCd*/ " +
			" AND hu.reservation_capacity > 0 " +

			"/*IF liveMembersFlg*/" +
			" AND (ur.reservation_disp is null OR ur.reservation_disp = true) " +
			" AND (hu.reservation_capacity_web > 0 or hu.reservation_capacity_web is null) " +
			"/*END*/ " +

			"/*IF goodsIdList != null*/" +
			" AND NOT EXISTS ( " +
			"   SELECT 'X' FROM ha_user_not_goods hung " +
			"   WHERE hu.company_cd = hung.company_cd  " +
			"   AND hu.ha_user_id = hung.ha_user_id " +
			"   AND hung_goods_id IN /*goodsIdList*/('aaa', 'bbb') " +
			" ) " +
			"/*END*/ " +
			" ORDER BY  " +
			"  hu.ha_user_id ASC  ")
	@Arguments( { "companyCd", "officeCd", "goodsIdList", "startDate", "endDate", "liveMembersFlg" })
	public List<HansokuUserDto> selectHelpUser(Integer companyCd, Integer officeCd, List<String> goodsIdList, Date startDate, Date endDate, boolean liveMembersFlg);


	/**
	 * 指定期間にヘルプ設定されているユーザを取得する
	 * （チケット#2320の対応。LM非表示のスタッフも含む）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsIdList
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
			" SELECT " +
			"  hu.* " +
			" FROM " +
			"  hansoku_user hu " +

			" INNER JOIN  " +
			"  ( SELECT  " +
			"     company_cd " +
			"    ,ha_user_id " +
			"  FROM " +
			"    ha_user_help  " +
			"  WHERE " +
			"      to_char(help_date, '" + HmConst.FORMAT_YYYYMMDD + "') " +
			"  BETWEEN to_char(cast(/*startDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "')  AND " +
			"  to_char(cast(/*endDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "')" +
			"  AND help_office_cd = /*officeCd*/ " +
			"  GROUP BY  " +
			"     company_cd " +
			"    ,ha_user_id " +
			"  ) huh ON " +
			"  hu.company_cd = huh.company_cd " +
			" AND hu.ha_user_id = huh.ha_user_id " +

			" WHERE " +
			"  hu.company_cd = /*companyCd*/ " +
			" AND hu.reservation_capacity > 0 " +

			"/*IF liveMembersFlg*/" +
			" AND (hu.reservation_capacity_web > 0 or hu.reservation_capacity_web is null) " +
			"/*END*/ " +

			"/*IF goodsIdList != null*/" +
			" AND NOT EXISTS ( " +
			"   SELECT 'X' FROM ha_user_not_goods hung " +
			"   WHERE hu.company_cd = hung.company_cd  " +
			"   AND hu.ha_user_id = hung.ha_user_id " +
			"   AND hung_goods_id IN /*goodsIdList*/('aaa', 'bbb') " +
			" ) " +
			"/*END*/ " +
			" ORDER BY  " +
			"  hu.ha_user_id ASC  ")
	@Arguments( { "companyCd", "officeCd", "goodsIdList", "startDate", "endDate", "liveMembersFlg" })
	public List<HansokuUserDto> selectHelpUserContainHideUser(Integer companyCd, Integer officeCd, List<String> goodsIdList, Date startDate, Date endDate, boolean liveMembersFlg);



	/**
	 * 売上のあるヘルプユーザを取得する
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
			" SELECT " +
			"  * " +
			" FROM " +
			"  hansoku_user hu " +
			" INNER JOIN (  " +
			"  SELECT  " +
			"     huh.company_cd " +
			"    ,huh.ha_user_id " +
			"  FROM ha_user_help huh " +
			"  WHERE " +
			"    huh.help_office_cd = /*officeCd*/ " +
			"  AND huh.company_cd = /*companyCd*/ " +
			"  AND EXISTS ( " +
			"    SELECT 'X' FROM sales s " +
			"    WHERE " +
			"      s.sal_ha_user_id = huh.ha_user_id " +
			"    AND to_char(s.sal_open_date, '" + HmConst.FORMAT_YYYYMMDD + "') " +
			"        BETWEEN to_char(cast(/*startDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "')  AND " +
			"                to_char(cast(/*endDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') " +
			"    AND s.company_cd = /*companyCd*/ " +
			"    AND s.office_cd = /*officeCd*/ " +
			"    ) " +
			"  GROUP BY " +
			"     company_cd " +
			"    ,ha_user_id " +
			"   ) huh ON " +
			"  hu.company_cd = huh.company_cd  " +
			" AND hu.ha_user_id = huh.ha_user_id " +
			" ORDER BY " +
			"  hu.ha_user_id ASC  ")
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<HansokuUserDto> selectHelpUserExistSales(Integer companyCd, Integer officeCd, Date startDate, Date endDate);

	/**
	 * 販売促進ユーザ名から担当を特定する
	 * @param companyCd
	 * @param haUserName
	 * @return
	 */
	@Sql(
			" SELECT " +
			"   * " +
			" FROM " +
			"   hansoku_user  " +
			" WHERE " +
			"   company_cd = /*companyCd*/ " +
			" AND ha_user_name = /*haUserName*/ " +
			" ORDER BY " +
			"   ha_user_id "
	)
	@Arguments( { "companyCd", "haUserName" })
	public HansokuUserDto selectByName(Integer companyCd, String haUserName);

	/* Add start n.shinki 担当別営業報告スタッフ表示 */
	/**
	 * 店舗ユーザと売上のあるユーザを取得する
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
			" SELECT " +
			"   hu.ha_user_id  ha_user_id " +
			"  ,hu.ha_user_name ha_user_name " +
			"  ,hu.tenpo_group_no tenpo_group_no " +
			"  ,hu.ha_user_grp_cd  " +
			" FROM " +
			"  hansoku_user hu " +
			" INNER JOIN tenpo_group_mapping tgm " +
			" ON  hu.company_cd = tgm.company_cd " +
			" AND hu.tenpo_group_no = tgm.tenpo_group_no " +
			" AND hu.company_cd = /*companyCd*/ " +
			" AND tgm.office_cd = /*officeCd*/ " +
			" UNION " +
// ▽主担当者(sales.sal_ha_user_id)のみでなく全担当者(sales_staff.ha_user_id)を参照する▽
//			" SELECT " +
//			"   s.sal_ha_user_id  ha_user_id " +
//			"  ,(case coalesce(hu.ha_user_name,'', hu.ha_user_name) " +
//			"   when '' then s.sal_ha_user_name  " +
//			"   else hu.ha_user_name end) as ha_user_name " +
//			"  ,hu.tenpo_group_no tenpo_group_no " +
//			"  ,hu.ha_user_grp_cd AS ha_user_grp_cd " +
//			" FROM( " +
//			"  SELECT DISTINCT ON(sal_ha_user_id) " +
//			"   sal_ha_user_id, sal_ha_user_name " +
			" SELECT " +
			"   s.ha_user_id      AS ha_user_id " +
			"  ,hu.ha_user_name   AS ha_user_name " +
			"  ,hu.tenpo_group_no AS tenpo_group_no " +
			"  ,hu.ha_user_grp_cd AS ha_user_grp_cd " +
			" FROM ( SELECT DISTINCT COALESCE(sas.ha_user_id, sal.ha_user_id) AS ha_user_id FROM ( SELECT company_cd, office_cd, sal_term_id AS term_id, sales_no, sal_ha_user_id AS ha_user_id " +
// △主担当者(sales.sal_ha_user_id)のみでなく全担当者(sales_staff.ha_user_id)を参照する△
			"  FROM " +
			"   hmma02103_stask_sales_temp " +
			"  WHERE " +
			"   to_char(sal_open_date, '" + HmConst.FORMAT_YYYYMMDD + "') " +
			"    BETWEEN to_char(cast(/*startDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND " +
			"            to_char(cast(/*endDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') " +
			"  AND company_cd = /*companyCd*/ " +
			"  AND office_cd = /*officeCd*/ " +
// ▽主担当者(sales.sal_ha_user_id)のみでなく全担当者(sales_staff.ha_user_id)を参照する▽
//			"  ORDER BY " +
//			"   sal_ha_user_id ASC, sal_sales_date DESC " +
			" ) sal LEFT JOIN hmma02103_stask_sales_staff_temp sas USING(company_cd, office_cd, term_id, sales_no) " +
// △主担当者(sales.sal_ha_user_id)のみでなく全担当者(sales_staff.ha_user_id)を参照する△
			" ) s " +
			" LEFT JOIN hansoku_user hu " +
			" ON  hu.company_cd = /*companyCd*/ " +
// ▽主担当者(sales.sal_ha_user_id)のみでなく全担当者(sales_staff.ha_user_id)を参照する▽
//			" AND s.sal_ha_user_id = hu.ha_user_id " +
			" AND s.ha_user_id = hu.ha_user_id " +
// △主担当者(sales.sal_ha_user_id)のみでなく全担当者(sales_staff.ha_user_id)を参照する△
			" ORDER BY ha_user_id ASC " +
			"/*IF dispCntFrom != null && dispCnt != null*/ " +
			" OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/9 " +
			"/*END*/ "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "dispCntFrom", "dispCnt" })
	public List<HansokuUserDto> selectByOfficeCdAndSales(Integer companyCd, Integer officeCd, Date startDate, Date endDate, Integer dispCntFrom, Integer dispCnt );
	/* Add end n.shinki 担当別営業報告スタッフ表示 */


	/**
	 * 店舗ユーザと売上のあるユーザを取得する
	 *
	 * 上記 selectByOfficeCdAndSales()のテンポラリテーブル未使用版
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
			" SELECT " +
			"   hu.ha_user_id  ha_user_id " +
			"  ,hu.ha_user_name ha_user_name " +
			"  ,hu.tenpo_group_no tenpo_group_no " +
			"  ,hu.ha_user_grp_cd  " +
			"  ,hud.dsp_order AS dsp_order " +
			" FROM " +
			"  hansoku_user hu " +
			" INNER JOIN tenpo_group_mapping tgm " +
			" ON  hu.company_cd = tgm.company_cd " +
			" AND hu.tenpo_group_no = tgm.tenpo_group_no " +
			" AND hu.company_cd = /*companyCd*/ " +
			" AND tgm.office_cd = /*officeCd*/ " +
			"LEFT JOIN ha_user_dsp_order hud " +
			"  ON hu.company_cd = hud.company_cd " +
			"  AND hu.ha_user_id = hud.ha_user_id " +
			"  AND tgm.office_cd = hud.office_cd " +
			" UNION " +
// ▽主担当者(sales.sal_ha_user_id)のみでなく全担当者(sales_staff.ha_user_id)を参照する▽
//			" SELECT " +
//			"   s.sal_ha_user_id  ha_user_id " +
//			"  ,(case coalesce(hu.ha_user_name,'', hu.ha_user_name) " +
//			"   when '' then s.sal_ha_user_name  " +
//			"   else hu.ha_user_name end) as ha_user_name " +
//			"  ,hu.tenpo_group_no tenpo_group_no " +
//			"  ,hu.ha_user_grp_cd AS ha_user_grp_cd " +
//			" FROM( " +
//			"  SELECT DISTINCT ON(sal_ha_user_id) " +
//			"   sal_ha_user_id, sal_ha_user_name " +
			" SELECT " +
			"   s.ha_user_id      AS ha_user_id " +
			"  ,hu.ha_user_name   AS ha_user_name " +
			"  ,hu.tenpo_group_no AS tenpo_group_no " +
			"  ,hu.ha_user_grp_cd AS ha_user_grp_cd " +
			"  ,hud.dsp_order AS dsp_order " +
			" FROM ( SELECT DISTINCT ha_user_id FROM ( SELECT company_cd, office_cd, sal_term_id AS term_id, sales_no " +
// △主担当者(sales.sal_ha_user_id)のみでなく全担当者(sales_staff.ha_user_id)を参照する△
			"  FROM " +
			"   sales " +
			"  WHERE " +
			"   to_char(sal_open_date, '" + HmConst.FORMAT_YYYYMMDD + "') " +
			"    BETWEEN to_char(cast(/*startDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') AND " +
			"            to_char(cast(/*endDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') " +
			"  AND company_cd = /*companyCd*/ " +
			"  AND office_cd = /*officeCd*/ " +
// ▽主担当者(sales.sal_ha_user_id)のみでなく全担当者(sales_staff.ha_user_id)を参照する▽
//			"  ORDER BY " +
//			"   sal_ha_user_id ASC, sal_sales_date DESC " +
			" ) sal JOIN sales_staff sas USING(company_cd, office_cd, term_id, sales_no) GROUP BY ha_user_id " +
// △主担当者(sales.sal_ha_user_id)のみでなく全担当者(sales_staff.ha_user_id)を参照する△
			" ) s " +
			" LEFT JOIN hansoku_user hu " +
			" ON  hu.company_cd = /*companyCd*/ " +
// ▽主担当者(sales.sal_ha_user_id)のみでなく全担当者(sales_staff.ha_user_id)を参照する▽
//			" AND s.sal_ha_user_id = hu.ha_user_id " +
			" AND s.ha_user_id = hu.ha_user_id " +
// △主担当者(sales.sal_ha_user_id)のみでなく全担当者(sales_staff.ha_user_id)を参照する△
			" LEFT JOIN ha_user_dsp_order hud " +
			" ON hu.company_cd = hud.company_cd " +
			" AND hu.ha_user_id = hud.ha_user_id " +
			" AND hud.office_cd = /*officeCd*/ " +
			" ORDER BY dsp_order ASC, ha_user_id ASC " +
			"/*IF dispCntFrom != null && dispCnt != null*/ " +
			" OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/9 " +
			"/*END*/ "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "dispCntFrom", "dispCnt" })
	public List<HansokuUserDto> selectByOfficeCdAndSalesReal(Integer companyCd, Integer officeCd, Date startDate, Date endDate, Integer dispCntFrom, Integer dispCnt );



	/**
	 * 画像ファイル一覧取得
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param baseDate 基準日
	 * @return
	 */
	@Sql(
		"SELECT " +
			"hu.ha_user_image, hu.ha_user_data_dir "+
		"FROM " +
			"hansoku_user hu " +
		"INNER JOIN " +
			"tenpo_group_mapping tgm " +
		"ON " +
			"hu.company_cd = tgm.company_cd " +
		"AND " +
			"hu.tenpo_group_no = tgm.tenpo_group_no " +
		"AND " +
			"hu.company_cd = /*companyCd*/ " +
		"AND " +
			"tgm.office_cd = /*officeCd*/ " +
		"WHERE " +
			"hu.company_cd = /*companyCd*/ " +
			"AND hu.ha_user_image IS NOT NULL " +
			" /*IF baseDate!=null */ " +
			"AND hu.upd_date > /*baseDate*/ " +
			"/*END*/"
			)
	@Arguments({ "companyCd", "officeCd", "baseDate" })
	public List<HansokuUserDto> selectByImage(Integer companyCd, Integer officeCd, Timestamp baseDate);

	/**
	 * 商品部門とスタッフの紐付けで「部門全体」で設定されたスタッフ数
	 *
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param baseDate 基準日
	 * @return
	 */
	@Sql(
        "select count(1) from hansoku_user " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "and ha_user_id in /*userIdList*/('1') " +
        "and all_section_attache_flg = true"
			)
	@Arguments({ "companyCd", "userIdList" })
	public int selectCountAllSectionAttache(Integer companyCd, List<String> userIdList);

	/**
	 * 商品部門に紐付くスタッフ

	 *
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param sectionCd
	 * @return
	 */
	@Sql(
        "select * from " +
        "( " +
        //商品部門が設定されたスタッフ
        "select gss.ha_user_id, hudo.dsp_order from goods_section_staff gss " +
        "left outer join ha_user_dsp_order hudo " +
        "on (hudo.company_cd = gss.company_cd and hudo.ha_user_id = gss.ha_user_id and hudo.office_cd = /*officeCd*/) " +
        "where " +
        "gss.company_cd = /*companyCd*/ " +
        "and gss.section_cd = /*sectionCd*/ " +
        "union " +
        //[部門全体]で設定されたスタッフ
        "select hu.ha_user_id, hudo.dsp_order from hansoku_user hu " +
        "left outer join ha_user_dsp_order hudo " +
        "on (hudo.company_cd = hu.company_cd and hudo.ha_user_id = hu.ha_user_id and hudo.office_cd = /*officeCd*/) " +
        "where " +
        "hu.company_cd = /*companyCd*/ " +
        "and hu.all_section_attache_flg = true " +
        ") as t1 " +
        "order by case when dsp_order is null then 0 else 1 end desc, dsp_order, ha_user_id"
			)
	@Arguments({ "companyCd", "officeCd", "sectionCd" })
	public List<HansokuUserDto> selectGoodsSectionStaff(Integer companyCd, Integer officeCd, Integer sectionCd);

	/**
	 * ヘルプスタッフを担当者名による検索
	 * @param companyCd		会社コード
	 * @param helpDate 		ヘルプ日
	 * @param helpOfficeCd	ヘルプ店舗コード
	 * @param haUserName	担当者名
	 * @return 販売促進ユーザDTO
	 */
	@Sql(
			"SELECT hu.* " +
			"FROM hansoku_user hu " +
			"WHERE hu.company_cd = /*companyCd*/327 " +
			"AND TRANSLATE(hu.ha_user_name, '　 ', '') = TRANSLATE(/*haUserName*/'角田８', '　 ', '') " +
			"AND (hu.reservation_capacity_web != 0 OR hu.reservation_capacity_web IS NULL) " +
			"AND EXISTS ( " +
				"SELECT 1 " +
				"FROM ha_user_help huh " +
				"WHERE huh.company_cd = hu.company_cd " +
				"AND huh.help_date = /*helpDate*/'2016/03/08' " +
				"AND huh.help_office_cd = /*helpOfficeCd*/496 " +
				"AND huh.ha_user_id = hu.ha_user_id " +
			") "
		)
	@Arguments( { "companyCd", "helpDate", "helpOfficeCd", "haUserName" })
	public HansokuUserDto selectByHelpHaUserName(Integer companyCd, Date helpDate, Integer helpOfficeCd, String haUserName);

	/**
	 * 販売促進アプリユーザ.施術可能に設定されたスタッフ数
	 *
	 * @param companyCd 会社コード
	 * @param treatment_available_flg 施術可能フラグ
	 * @return
	 */
	@Sql(
		"SELECT COUNT(*) " +
		"FROM( " +
			"SELECT " +
				"* " +
			"FROM hansoku_user hu " +
		"INNER JOIN " +
			"tenpo_group_mapping tgm " +
		"ON " +
			"hu.company_cd = tgm.company_cd " +
		"AND " +
			"hu.tenpo_group_no = tgm.tenpo_group_no " +
		"AND " +
			"hu.company_cd = /*companyCd*/ " +
		"AND " +
			"tgm.office_cd = /*officeCd*/  " +
		"WHERE " +
			"hu.company_cd = /*companyCd*/ " +
			"and hu.treatment_available_flg = true " +
		") a "
		)
	@Arguments({ "companyCd", "officeCd"})
	public Long selectTreatmentAvailable(Integer companyCd, Integer officeCd);

	/**
	 * オフィスコードによる検索 担当スタッフ表示順によるソート
	 * @return
	 */
	@Sql(
			"SELECT hu.*, ur.user_role_name " +
			"FROM hansoku_user hu " +
			"INNER JOIN tenpo_group_mapping tgm ON tgm.company_cd = hu.company_cd AND tgm.tenpo_group_no = hu.tenpo_group_no AND tgm.office_cd = /*officeCd*/ " +
			"INNER JOIN tenpo_group tg ON tg.company_cd = tgm.company_cd AND tg.tenpo_group_no = tgm.tenpo_group_no AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
			"LEFT JOIN ha_user_dsp_order ha ON ha.company_cd = hu.company_cd AND ha.office_cd = tgm.office_cd AND ha.ha_user_id = hu.ha_user_id " +
			"LEFT OUTER JOIN user_role ur ON (ur.company_cd = hu.company_cd AND ur.user_role_cd = hu.user_role_cd) " +
			"WHERE hu.company_cd = /*companyCd*/ " +
			"AND hu.gentle_disp_flg = true " +
			"ORDER BY ha.dsp_order ASC, hu.ha_user_id ASC " +
			"/*IF dispCntFrom != null*/ OFFSET /*dispCntFrom*/0 /*END*/  " +
			"/*IF dispCnt != null*/ LIMIT /*dispCnt*/9 /*END*/"
			)
	@Arguments( { "companyCd", "officeCd", "goodsIdList", "dispCntFrom", "dispCnt"} )
	public List<HansokuUserDto> selectByCompanyCdAndOfficeCdOrderDsp( Integer companyCd, Integer officeCd, Integer dispCntFrom, Integer dispCnt );


	/**
	 * 幹部ユーザの情報取得
	 * @return
	 */
	@Sql(
					"SELECT "+
					"    hu.company_cd, "+
					"    hu.ha_user_id, "+
					"    hu.ha_user_name, "+
					"    tg.tenpo_group_name, "+
					"    ur.user_role_name, "+
					"    hu.ha_user_image, "+
					"    hu.ha_user_data_dir "+
					"FROM "+
					"    hansoku_user hu "+
					"    LEFT JOIN "+
					"        tenpo_group tg "+
					"    ON  hu.tenpo_group_no = tg.tenpo_group_no "+
					"    LEFT JOIN "+
					"        user_role ur "+
					"    ON  hu.company_cd = ur.company_cd "+
					"    AND hu.user_role_cd = ur.user_role_cd "+
					"WHERE "+
					"    hu.company_cd = /*companyCd*/ "+
					"AND hu.executive_flg = true " +
					"AND hu.gentle_disp_flg = true " +
					"/*IF limit != null*/LIMIT /*limit*//*END*/ " +
					"/*IF offset != null*/OFFSET /*offset*//*END*/ "
			)
	@Arguments( { "companyCd","limit","offset"} )
	public List<HansokuUserDto> selectByLeaders( Integer companyCd, Integer limit, Integer offset);

	/**
	 * 主キーでの取得３
	 * @return
	 */
	@Sql(
					"SELECT "+
					"    hu.*, "+
					"    tg.tenpo_group_name, "+
					"    ur.user_role_name "+
					"FROM "+
					"    hansoku_user hu "+
					"    LEFT JOIN "+
					"        tenpo_group tg "+
					"    ON  hu.tenpo_group_no = tg.tenpo_group_no "+
					"    LEFT JOIN "+
					"        user_role ur "+
					"    ON  hu.company_cd = ur.company_cd "+
					"    AND hu.user_role_cd = ur.user_role_cd "+
					"WHERE "+
					"hu.company_cd = /*companyCd*/ AND hu.ha_user_id = /*haUserId*/ "
			)
	@Arguments( { "companyCd", "haUserId" })
	public HansokuUserDto selectById3(Integer companyCd, String haUserId);

	/**
	 * フィード投稿閲覧範囲判定
	 * @author kakuta
	 *
	 * @param 会社コード
	 * @param ユーザID
	 * @param 店舗グループNO
	 */
	@Sql(
		"SELECT COUNT(1) > 0\n" +
		"FROM hansoku_user hu\n" +
		"INNER JOIN tenpo_group_mapping tgm\n" +
		"ON tgm.company_cd = hu.company_cd\n" +
		"AND tgm.tenpo_group_no = COALESCE(hu.rinx_feed_tenpo_group_no, hu.tenpo_group_no)\n" +
		"WHERE hu.company_cd = /*companyCd*/\n" +
		"AND hu.ha_user_id = /*userId*/\n" +
		"AND EXISTS (\n" +
		"	SELECT 1\n" +
		"	FROM tenpo_group tg\n" +
		"	INNER JOIN tenpo_group_mapping tgm2\n" +
		"	ON tgm2.company_cd = tg.company_cd\n" +
		"	AND tgm2.tenpo_group_no = tg.tenpo_group_no\n" +
		"	WHERE tg.company_cd = /*companyCd*/\n" +
		"	AND tg.tenpo_group_no = /*tenpoGroupNo*/\n" +
		"	AND tg.tenpo_group_kbn = '1'\n" +
		"	AND tgm2.company_cd = tgm.company_cd\n" +
		"	AND tgm2.office_cd = tgm.office_cd\n" +
		")"
			)
	@Arguments( { "companyCd", "userId", "tenpoGroupNo" })
	public boolean isRinxFeedTenpoGroup(Integer companyCd, String userId, Integer tenpoGroupNo);

	/**
	 * フィード投稿閲覧範囲店舗コードリスト取得
	 * @author kakuta
	 *
	 * @param 会社コード
	 * @param ユーザID
	 */
	@Sql(
		"SELECT tgm.office_cd\n" +
		"FROM hansoku_user hu\n" +
		"INNER JOIN tenpo_group_mapping tgm\n" +
		"ON tgm.company_cd = hu.company_cd\n" +
		"AND tgm.tenpo_group_no = COALESCE(hu.rinx_feed_tenpo_group_no, hu.tenpo_group_no)\n" +
		"WHERE hu.company_cd = /*companyCd*/\n" +
		"AND hu.ha_user_id = /*userId*/"
			)
	@Arguments( { "companyCd", "userId" })
	public List<Integer> getRinxFeedTenpoGroupOfficeCd(Integer companyCd, String userId);

	/**
	 * ユーザが単独店舗に所属している場合、その店舗コードを返す。
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param userId
	 * @return
	 */
	@Sql(
		"SELECT tgm.office_cd\n" +
		"FROM hansoku_user hu\n" +
		"\n" +
		"INNER JOIN tenpo_group tg\n" +
		"ON tg.company_cd = hu.company_cd\n" +
		"AND tg.tenpo_group_no = hu.tenpo_group_no\n" +
		"AND tg.tenpo_group_kbn = '1'\n" +
		"\n" +
		"INNER JOIN tenpo_group_mapping tgm\n" +
		"ON tgm.company_cd = tg.company_cd\n" +
		"AND tgm.tenpo_group_no = tg.tenpo_group_no\n" +
		"\n" +
		"WHERE hu.company_cd = /*companyCd*/327\n" +
		"AND hu.ha_user_id = /*userId*/'kakuta10';"
			)
	@Arguments( { "companyCd", "userId" })
	public Integer getAloneOfficeCd(String companyCd, String userId);

	/**
	 * 対応不可商品を対応できるスタッフの対応可能人数の合計
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsIdList 対応不可能商品
	 * @param haUserIdList
	 * @return
	 */
	@Sql(
		"select coalesce(sum(case when reservation_capacity_web is not null then reservation_capacity_web else reservation_capacity end), 0) from hansoku_user hu " +
		"where " +
		"hu.company_cd = /*companyCd*/ " +
		"and hu.ha_user_id in /*haUserIdList*/('user1', 'user2') " +
		"and not exists ( " +
		"select 1 from ha_user_not_goods hng " +
		"where " +
		"hu.company_cd = hng.company_cd " +
		"and hu.ha_user_id = hng.ha_user_id " +
		"and hung_goods_id in /*goodsIdList*/('bbb', 'aaa'))"
		)
	@Arguments( { "companyCd", "officeCd", "goodsIdList", "haUserIdList"} )
	public Integer selectSumReservationCapacity( Integer companyCd, Integer officeCd, List<String> goodsIdList, List<String> haUserIdList);

	/**
	 * 会社内の最大WEB予約優先順位を取得
	 * @param companyCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"coalesce(max(reservation_web_priority), 0) " +
			"FROM " +
				"hansoku_user " +
			"WHERE " +
				"company_cd = /*companyCd*/ ")
	@Arguments("companyCd")
	public int selectMaxReservationWebPriorityByCompanyCd(Integer companyCd);


	/**
	 * 責任者ユーザの情報を取得する
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"hansoku_user " +
			"WHERE company_cd = /*companyCd*/ "

			)
	@Arguments( { "companyCd" } )
	public List<HansokuUserDto> selectUser( Integer companyCd );


}
