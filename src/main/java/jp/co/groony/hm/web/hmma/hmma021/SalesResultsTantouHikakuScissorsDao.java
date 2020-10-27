/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;

/**
 * 担当別売上実績比較表（シザーズ）DAO
 * @author h.yamada
 *
 */
@S2Dao(bean=SalesResultsTantouHikakuScissorsDto.class)
public interface SalesResultsTantouHikakuScissorsDao {

	/**
	 * 店舗別担当件数取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param date
	 * @param rangeFlg
	 * @param startDate
	 * @param endDate
	 * @param haUserGrpCd
	 * @param capacity0NonDisplayFlg
	 * @param tenpoGroupKbn
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) " +
			"FROM ( " +
				"SELECT DISTINCT " +
					"tenpo.company_cd," +
					"tenpo.tenpo_group_no," +
					"tenpo.tenpo_group_name," +
					"husa.ha_user_id AS user_id," +
					"husa.ha_user_name " +
				"FROM " +
				"( " +
					"SELECT DISTINCT " +
						"tg1.company_cd AS company_cd, " +
						"tg1.tenpo_group_no AS tenpo_group_no, " +
						"tg1.tenpo_group_kbn AS tenpo_group_kbn, " +
						"tgm1.office_cd AS office_cd, " +
						"tg1.tenpo_group_name AS tenpo_group_name " +
					"FROM tenpo_group tg1 " +
					"INNER JOIN tenpo_group_mapping tgm1 " +
						"ON tgm1.company_cd=/*companyCd*/ " +
						"AND tg1.company_cd=tgm1.company_cd " +
						"AND tg1.tenpo_group_no=tgm1.tenpo_group_no " +
						"/*IF tenpoGroupKbn!=@jp.co.groony.hm.HmConst@TENPO_GROUP_KBN_ALL */" +
						"AND (tgm1.tenpo_group_no = /*tenpoGroupNo*/ " +
							"OR tgm1.tenpo_group_no = ( " +
							"SELECT tenpo_group_no " +
							"FROM tenpo_group " +
							"WHERE company_cd=/*companyCd*/ " +
							"AND tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ALL + "'))" +
						"/*END*/ " +
					") tenpo " +		// 店舗一覧
					"INNER JOIN " +
						" (   " +
							"SELECT   " +
								"hu1.company_cd,hu1.tenpo_group_no, hu1.ha_user_id,  hu1.ha_user_name,  COALESCE(hu1.ha_user_grp_cd, 0) AS ha_user_grp_cd, " +
								"false AS ob_flg " +
							"FROM " +
								"hansoku_user hu1   " +
							"WHERE   " +
								"hu1.company_cd = /*companyCd*/ " +
								"/*IF capacity0NonDisplayFlg*/ and hu1.reservation_capacity > 0/*END*/ " +
							"UNION ALL   " +
								"SELECT   " +
									"huop1.company_cd, " +
									"huop1.tenpo_group_no, " +
									"huop1.ha_user_id,   " +
									"huop1.ha_user_name,   " +
									"null AS ha_user_grp_cd,   " +
									"true AS ob_flg   " +
							"FROM   " +
								"hansoku_user_of_period huop1   " +
							"INNER JOIN (   " +
								"SELECT   " +
									"company_cd,   " +
									"ha_user_id,   " +
									"MAX(op_start_date) AS max_op_start_date   " +
								"FROM   " +
									"hansoku_user_of_period   " +
								"WHERE company_cd = /*companyCd*/ " +
								"GROUP BY   " +
									"ha_user_id,company_cd   " +
								") huop2   " +
								"ON   " +
								"huop1.company_cd = huop2.company_cd   " +
								"AND huop1.ha_user_id = huop2.ha_user_id   " +
								"AND huop1.op_start_date = huop2.max_op_start_date   " +
							"WHERE   " +
								"huop1.company_cd = /*companyCd*/ " +
								"/*IF capacity0NonDisplayFlg*/ and huop1.reservation_capacity > 0/*END*/ " +
								"AND EXISTS (   " +
									"SELECT   " +
										"*   " +
									"FROM   " +
										"sales_staff saf   " +
									"INNER JOIN sales sal " +
									"ON sal.company_cd=/*companyCd*/  " +
										"AND  saf.sales_no=sal.sales_no " +
										"AND  saf.office_cd=sal.office_cd " +
										"AND  saf.term_id=sal.sal_term_id " +
									"WHERE   " +
										"huop1.company_cd = saf.company_cd   " +
										"AND huop1.ha_user_id = saf.ha_user_id   " +
										"AND saf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
										"AND saf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
										"/*IF rangeFlg == true*/" +		// 範囲指定（月別 ）
											"AND sal.sal_open_date>=/*startDate*/ " +
											"AND sal.sal_open_date<=/*endDate*/ " +
										"--ELSE" +			// 日別
											"AND sal.sal_open_date=/*date*/ " +
										"/*END*/" +
								")   " +
							"AND NOT EXISTS(   " +
								"SELECT   " +
									"*   " +
								"FROM   " +
									"hansoku_user hu2   " +
								"WHERE   " +
									"hu2.company_cd = /*companyCd*/ " +
									"and huop1.ha_user_id = hu2.ha_user_id   " +
								")  " +
						") husa  " +
						"ON husa.company_cd=/*companyCd*/  " +
						"AND husa.tenpo_group_no=tenpo.tenpo_group_no " +
				"/*IF haUserGrpCd != null*/ " +
				"WHERE " +
				"/*IF haUserGrpCd == '" + HmConst.TANGROUP_OB_VALUE + "'*/ " +
					"husa.ob_flg = true " +
				"--ELSE " +
					"husa.ob_flg = false " +
					"/*IF haUserGrpCd == '" + HmConst.TANGROUP_MUSYOZOKU_VALUE + "'*/ " +
						"AND husa.ha_user_grp_cd = " + HmConst.TANGROUP_MUSYOZOKU_CD + " " +
					"--ELSE " +
						"AND husa.ha_user_grp_cd = /*haUserGrpCd*/ " +
					"/*END*/ " +
				"/*END*/ " +
				"/*END*/ " +
				"GROUP BY tenpo.company_cd,tenpo.tenpo_group_no,tenpo.tenpo_group_name,husa.ha_user_id,husa.ha_user_name " +
			") cnt_select ")
	@Arguments( { "companyCd", "tenpoGroupNo", "date", "rangeFlg", "startDate", "endDate", "haUserGrpCd", "capacity0NonDisplayFlg", "tenpoGroupKbn" })
	public int selectSalesResultsTantouCnt(Integer companyCd,Integer tenpoGroupNo, Timestamp date, boolean rangeFlg,
			Timestamp startDate, Timestamp endDate, String haUserGrpCd, boolean capacity0NonDisplayFlg, String tenpoGroupKbn);

	/**
	 * 店舗別担当一覧取得 集計テーブル使用
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param cutHaUserNameSize
	 * @param haUserGrpCd
	 * @param capacity0NonDisplayFlg
	 * @param tenpoGroupKbn
	 * @param startOpenDate
	 * @param endOpenDate
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(	"SELECT " +
				"staff.tenpo_group_no AS thTenpoGroupNo, " +
				"staff.tenpo_group_name AS thTenpoGroupName, " +
				"staff.user_id AS srthHaUserId, " +
				"/*IF cutHaUserNameSize!=null */" +
					"CASE WHEN /*cutHaUserNameSize*/15 < CHAR_LENGTH( staff.ha_user_name ) THEN " +
						"SUBSTR( staff.ha_user_name,1,/*cutHaUserNameSize*/15) || '...' " +
					"ELSE " +
						"COALESCE(staff.ha_user_name, '　') " +
					"END AS srthHaUserName " +
				"--ELSE " +
					"staff.ha_user_name AS srthHaUserName " +
				"/*END*/ , " +
				"rank() over(ORDER BY " +
					"COALESCE(SUM(ssds.total_sales), 0) DESC, " +
					"COALESCE(SUM(ssds.nominate_tech_sales), 0) + COALESCE(SUM(ssds.free_tech_sales), 0) + COALESCE(SUM(ssds.ticket_sales), 0) DESC, " +
					"COALESCE(SUM(ssds.store_sell_sales), 0) + COALESCE(SUM(ssds.company_sales), 0) DESC, " +
					"staff.user_id ASC " +
				") AS ranking_no, " +//順位
				"/*IF isZeinuki != null && isZeinuki*/ " +
					"COALESCE(SUM(ssds.total_sales), 0) - COALESCE(SUM(ssds.total_sales_tax), 0) AS th_sal_total, " +//総売上 - 消費税
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					"COALESCE(SUM(ssds.total_sales), 0) AS th_sal_total, " +//総売上
				"/*END*/" +
				"/*IF isZeinuki != null && isZeinuki*/ " +
					"(COALESCE(SUM(ssds.nominate_tech_sales), 0) + COALESCE(SUM(ssds.free_tech_sales), 0) + COALESCE(SUM(ssds.ticket_sales), 0)) " +//技術売上 - 消費税
					" - (COALESCE(SUM(ssds.nominate_tech_sales_tax), 0) + COALESCE(SUM(ssds.free_tech_sales_tax), 0) + COALESCE(SUM(ssds.ticket_sales_tax), 0) )" +
					" AS gijutsu_uriage," +
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					"COALESCE(SUM(ssds.nominate_tech_sales), 0) + COALESCE(SUM(ssds.free_tech_sales), 0) + COALESCE(SUM(ssds.ticket_sales), 0) AS gijutsu_uriage, " +//技術売上
				"/*END*/" +

				"/*IF isZeinuki != null && isZeinuki*/ " +
					"(COALESCE(SUM(ssds.store_sell_sales), 0) + COALESCE(SUM(ssds.company_sales), 0)) " +//店販売上 - 消費税
					" - (COALESCE(SUM(ssds.store_sell_sales_tax), 0) + COALESCE(SUM(ssds.company_sales_tax), 0)) " +
					" AS tenpan_uriage, " +
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					"COALESCE(SUM(ssds.store_sell_sales), 0) + COALESCE(SUM(ssds.company_sales), 0) AS tenpan_uriage, " +//店販売上
				"/*END*/" +

				"COALESCE(SUM(ssds.sales_visitor_count), 0) AS th_head_count, " + //総客数
				"COALESCE(SUM(ssds.tech_ticket_sell_count), 0) AS gijutsu_kyakusu, " + //技術客数
				"/*IF isZeinuki != null && isZeinuki*/ " +
					"COALESCE(SUM(ssds.nominate_tech_sales), 0) - COALESCE(SUM(ssds.nominate_tech_sales_tax), 0) AS shimei_gijutsu_uriage, " + //指名技術売上 - 消費税
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					"COALESCE(SUM(ssds.nominate_tech_sales), 0) AS shimei_gijutsu_uriage, " + //指名技術売上
				"/*END*/" +

				"COALESCE(SUM(ssds.nominate_tech_count), 0) AS shimei_gijutsu_kyakusu, " + //指名技術客数
				"/*IF isZeinuki != null && isZeinuki*/ " +
					"COALESCE(SUM(ssds.nominate_sales), 0) - COALESCE(SUM(ssds.nominate_sales_tax), 0) AS shimeiryoukin_uriage, " + //指名料金売上 - 消費税
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					"COALESCE(SUM(ssds.nominate_sales), 0) AS shimeiryoukin_uriage, " + //指名料金売上
				"/*END*/" +

				"/*IF isZeinuki != null && isZeinuki*/ " +
					"COALESCE(SUM(ssds.free_tech_sales), 0) - COALESCE(SUM(ssds.free_tech_sales_tax), 0) AS free_gijutsu_uriage, " + //フリー技術売上 - 消費税
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					"COALESCE(SUM(ssds.free_tech_sales), 0) AS free_gijutsu_uriage, " + //フリー技術売上
				"/*END*/" +

				"COALESCE(SUM(ssds.free_tech_count), 0) AS free_gijutsu_kyakusu, " + //フリー技術客数
				"COALESCE(SUM(ssds.store_sell_count), 0) + COALESCE(SUM(ssds.company_sales_count), 0) AS tenpan_kyakusu, " + //店販客数 (店販客数（社販抜き） + 社販購入者数)
				"COALESCE " +
				"( " +
					"( " +
						"SELECT " +
							"of.of_s_name AS ofShortName " +
						"FROM " +
							"tenpo_group_mapping tgm1 " +
							"INNER JOIN office of " +
							"ON tgm1.office_cd = of.office_cd " +
							"INNER JOIN tenpo_group tg " +
							"ON tgm1.tenpo_group_no = tg.tenpo_group_no " +
						"WHERE " +
							"tgm1.tenpo_group_no = staff.tenpo_group_no " +
							"AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
					") " +
					", " +
						"staff.tenpo_group_name " +
				") AS tenpo_group_name_disp " +
				"/*IF isZeinuki != null && isZeinuki*/ " +
					",COALESCE(SUM(ssds.man_sales), 0) - COALESCE(SUM(ssds.man_sales_tax), 0) AS man_uriage " +//男性売上 - 消費税
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					",COALESCE(SUM(ssds.man_sales), 0) AS man_uriage " +//男性売上
				"/*END*/" +
				",COALESCE(SUM(ssds.man_count), 0) AS man_kyakusu " + //男性客数
				"/*IF isZeinuki != null && isZeinuki*/ " +
					",COALESCE(SUM(ssds.woman_sales), 0) - COALESCE(SUM(ssds.woman_sales_tax), 0) AS woman_uriage " +//女性売上 - 消費税
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					",COALESCE(SUM(ssds.woman_sales), 0) AS woman_uriage " +//女性売上
				"/*END*/" +
				",COALESCE(SUM(ssds.woman_count), 0) AS woman_kyakusu " + //女性客数
				"/*IF isZeinuki != null && isZeinuki*/ " +
					",COALESCE(SUM(ssds.other_sales), 0) - COALESCE(SUM(ssds.other_sales_tax), 0) AS other_man_uriage " +//性別不明客売上 - 消費税
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					",COALESCE(SUM(ssds.other_sales), 0) AS other_man_uriage " +//性別不明客売上
				"/*END*/" +
				",COALESCE(SUM(ssds.other_count), 0) AS other_man_kyakusu " + //性別不明客客数
				"/*IF isZeinuki != null && isZeinuki*/ " +
					",COALESCE(SUM(ssds.visit_first_sales), 0) - COALESCE(SUM(ssds.visit_first_sales_tax), 0) AS visit_first_uriage " +//新規客売上 - 消費税
				"/*END*/" +
				",COALESCE(SUM(ssds.charge_tickets_used), 0) AS chargeTicketsUsed " +	//チャージチケット利用
				",COALESCE(SUM(ssds.course_tickets_used), 0) AS courseTicketsUsed " +	//コースチケット利用
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					",COALESCE(SUM(ssds.visit_first_sales), 0) AS visit_first_uriage " +//新規客売上
				"/*END*/" +
				",COALESCE(SUM(ssds.visit_first_count), 0) AS visit_first_kyakusu " + //新規客客数
				"/*IF isZeinuki != null && isZeinuki*/ " +
					",COALESCE(SUM(ssds.visit_second_sales), 0) - COALESCE(SUM(ssds.visit_second_sales_tax), 0) AS visit_second_uriage " +//再来客売上 - 消費税
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					",COALESCE(SUM(ssds.visit_second_sales), 0) AS visit_second_uriage " +//再来客売上
				"/*END*/" +
				",COALESCE(SUM(ssds.visit_second_count), 0) AS visit_second_kyakusu " + //再来客客数
				"/*IF isZeinuki != null && isZeinuki*/ " +
					",COALESCE(SUM(ssds.visit_fix_sales), 0) - COALESCE(SUM(ssds.visit_fix_sales_tax), 0) AS visit_kotei_uriage " +//固定客売上 - 消費税
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					",COALESCE(SUM(ssds.visit_fix_sales), 0) AS visit_kotei_uriage " +//固定客売上
				"/*END*/" +
				",COALESCE(SUM(ssds.visit_fix_count), 0) AS visit_kotei_kyakusu " + //固定客客数
				"/*IF isZeinuki != null && isZeinuki*/ " +
					",COALESCE(SUM(ssds.visit_silence_sales), 0) - COALESCE(SUM(ssds.visit_silence_sales_tax), 0) AS visit_silence_uriage " +//ごぶさた客売上 - 消費税
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					",COALESCE(SUM(ssds.visit_silence_sales), 0) AS visit_silence_uriage " +//ごぶさた客売上
				"/*END*/" +
				",COALESCE(SUM(ssds.visit_silence_count), 0) AS visit_silence_kyakusu " + //ごぶさた客客数
			"FROM ( " +
				"SELECT DISTINCT " +
					"tenpo.company_cd," +
					"tenpo.tenpo_group_no," +
					"tenpo.tenpo_group_name," +
					"husa.ha_user_id AS user_id," +
					"husa.ha_user_name " +
				"FROM ( " +
					"SELECT DISTINCT " +
						"tg1.company_cd AS company_cd, " +
						"tg1.tenpo_group_no AS tenpo_group_no, " +
						"tg1.tenpo_group_kbn AS tenpo_group_kbn, " +
						"tgm1.office_cd AS office_cd, " +
						"tg1.tenpo_group_name AS tenpo_group_name " +
					"FROM tenpo_group tg1 " +

					"INNER JOIN tenpo_group_mapping tgm1 " +
					"ON tgm1.company_cd=/*companyCd*/ " +
					"AND tg1.company_cd=tgm1.company_cd " +
					"AND tg1.tenpo_group_no=tgm1.tenpo_group_no " +
					"/*IF tenpoGroupKbn!=@jp.co.groony.hm.HmConst@TENPO_GROUP_KBN_ALL */" +
					"AND (tgm1.tenpo_group_no = /*tenpoGroupNo*/ " +
						"OR tgm1.tenpo_group_no = ( " +
						"SELECT tenpo_group_no " +
						"FROM tenpo_group " +
						"WHERE company_cd=/*companyCd*/ " +
						"AND tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ALL + "'))" +
					"/*END*/ " +
				") tenpo " +		// 店舗一覧

				"INNER JOIN (   " +
					"SELECT   " +
						"hu1.company_cd,hu1.tenpo_group_no, hu1.ha_user_id,  hu1.ha_user_name,  COALESCE(hu1.ha_user_grp_cd, 0) AS ha_user_grp_cd, " +
						"false AS ob_flg " +
					"FROM hansoku_user hu1   " +
					"WHERE hu1.company_cd = /*companyCd*/ " +

					"/*IF capacity0NonDisplayFlg*/ and hu1.reservation_capacity > 0/*END*/ " +
					"UNION ALL   " +
					"SELECT   " +
						"huop1.company_cd, " +
						"huop1.tenpo_group_no, " +
						"huop1.ha_user_id,   " +
						"huop1.ha_user_name,   " +
						"null AS ha_user_grp_cd,   " +
						"true AS ob_flg   " +
					"FROM hansoku_user_of_period huop1 " +

					"INNER JOIN ( " +
						"SELECT " +
							"company_cd, " +
							"ha_user_id, " +
							"MAX(op_start_date) AS max_op_start_date " +
						"FROM hansoku_user_of_period " +
						"WHERE company_cd = /*companyCd*/ " +
						"GROUP BY ha_user_id,company_cd " +
					") huop2 " +
					"ON huop1.company_cd = huop2.company_cd " +
					"AND huop1.ha_user_id = huop2.ha_user_id " +
					"AND huop1.op_start_date = huop2.max_op_start_date " +

					"WHERE huop1.company_cd = /*companyCd*/ " +
					"/*IF capacity0NonDisplayFlg*/ and huop1.reservation_capacity > 0/*END*/ " +
					"AND EXISTS ( " +
						"SELECT " +
							"* " +
						"FROM sales_staff saf " +

						"INNER JOIN sales sal " +
						"ON sal.company_cd=/*companyCd*/  " +
						"AND sal.sal_open_date BETWEEN to_timestamp(/*startOpenDate*/, 'yyyymmdd') AND to_timestamp(/*endOpenDate*/, 'yyyymmdd') " +
						"AND  saf.sales_no=sal.sales_no " +
						"AND  saf.office_cd=sal.office_cd " +
						"AND  saf.term_id=sal.sal_term_id " +

						"WHERE huop1.company_cd = saf.company_cd " +
						"AND huop1.ha_user_id = saf.ha_user_id " +
						"AND saf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
						"AND saf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
					") " +
					"AND NOT EXISTS(   " +
						"SELECT   " +
							"*   " +
						"FROM hansoku_user hu2   " +
						"WHERE hu2.company_cd = /*companyCd*/ " +
						"AND huop1.ha_user_id = hu2.ha_user_id   " +
					") " +
				") husa  " +
				"ON husa.company_cd=/*companyCd*/  " +
				"AND husa.tenpo_group_no=tenpo.tenpo_group_no " +

				"/*IF haUserGrpCd != null*/ " +
					"WHERE " +
					"/*IF haUserGrpCd == '" + HmConst.TANGROUP_OB_VALUE + "'*/ " +
						"husa.ob_flg = true " +
					"--ELSE " +
						"husa.ob_flg = false " +
						"/*IF haUserGrpCd == '" + HmConst.TANGROUP_MUSYOZOKU_VALUE + "'*/ " +
							"AND husa.ha_user_grp_cd = " + HmConst.TANGROUP_MUSYOZOKU_CD + " " +
						"--ELSE " +
							"AND husa.ha_user_grp_cd = /*haUserGrpCd*/ " +
						"/*END*/ " +
					"/*END*/ " +
				"/*END*/ " +
				"GROUP BY tenpo.company_cd,tenpo.tenpo_group_no,tenpo.tenpo_group_name,husa.ha_user_id,husa.ha_user_name " +
			") staff " + // スタッフ一覧

			"LEFT JOIN sales_staff_daily_summary ssds " +
			"ON ssds.company_cd = /*companyCd*/ " +
			"AND open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"AND staff.company_cd = ssds.company_cd " +
			"AND staff.user_id = ssds.ha_user_id " +

			"GROUP BY " +
				"staff.tenpo_group_no, " +
				"staff.tenpo_group_name, " +
				"staff.user_id, " +
				"staff.ha_user_name " +
			"ORDER BY ranking_no ASC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "companyCd", "tenpoGroupNo", "cutHaUserNameSize", "haUserGrpCd", "capacity0NonDisplayFlg", "tenpoGroupKbn", "startOpenDate", "endOpenDate", "dispCntFrom", "dispCnt", "isZeinuki" })
	public List<SalesResultsTantouHikakuScissorsDto> selectSalesResultsTantouList(Integer companyCd,Integer tenpoGroupNo, Integer cutHaUserNameSize, String haUserGrpCd,
			boolean capacity0NonDisplayFlg, String tenpoGroupKbn, String startOpenDate, String endOpenDate, Integer dispCntFrom, Integer dispCnt, boolean isZeinuki);
}

