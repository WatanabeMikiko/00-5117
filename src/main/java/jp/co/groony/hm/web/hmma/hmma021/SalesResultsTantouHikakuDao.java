/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DiscountTicketDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketGoodsExpDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketTotalDto;
import jp.co.groony.hm.dto.SalesReportTantouDto;

/**
 * 担当別売上実績比較表DAO
 * @author t.yasojima
 *
 */
@S2Dao(bean=SalesResultsTantouHikakuDto.class)
public interface SalesResultsTantouHikakuDao {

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
	 * 店舗別担当一覧取得
	 * @return 店舗別担当一覧情報
	 */
	@Sql(
			"SELECT " +
				"sort_select.thTenpoGroupNo, " +
				"sort_select.thTenpoGroupName, " +
				"sort_select.srthHaUserId, " +
				"sort_select.srthHaUserCutNameDsp, " +
				"sort_select.th_sal_total, " +//総売上
				"sort_select.ticket_uriage, " +//チケット売上
				"sort_select.ticket_kyakusu, " +//チケット客数
				"sort_select.gijutsu_uriage, " +//技術売上
				"sort_select.tenpan_syahannuki_uriage, " +//店販売上（社販抜き）
				"sort_select.syahan_uriage, " +//社販売上
				"sort_select.tenpan_uriage, " +//店販売上
				"sort_select.ranking_no, " +//順位
				"COALESCE(SUM(total_sales_customer_count.head_count),0) AS th_head_count, " + //総客数
				"COALESCE(SUM(total_sales_tech_count.tech_count),0) + sort_select.ticket_kyakusu AS gijutsu_kyakusu, " + //技術客数
				"COALESCE(SUM(total_sales_sell_count.sell_count),0) AS tenpan_syahannuki_kyakusu, " + //店販客数（社販抜き）
				"COALESCE(SUM(company_sales_count.comp_sale_count),0) AS syahan_konyusyasu, " + //社販購入者数
				"COALESCE(SUM(total_sales_nominate.nominate_tech),0) AS shimei_gijutsu_uriage, " + //指名技術売上
				"COALESCE(SUM(total_sales_nominate.nominate_count),0) AS shimei_gijutsu_kyakusu, " + //指名技術客数
				"COALESCE(SUM(total_sales_nominate.nominate_price),0) AS shimeiryoukin_uriage, " + //指名料金売上
				"COALESCE(SUM(total_sales_free.free_tech),0) AS free_gijutsu_uriage, " + //フリー技術売上
				"COALESCE(SUM(total_sales_free.free_count),0) AS free_gijutsu_kyakusu, " + //フリー技術客数
				"COALESCE(SUM(entry_price.entry_price),0) AS nyukaikin_uriage, " + //入会金売上
				"COALESCE(SUM(cancellation.entry_price),0) AS cancellation_fee, " + //解約料
				//"COALESCE(SUM(total_sales_sell_count.sell_count),0) + COALESCE(SUM(company_sales_count.comp_sale_count),0) AS tenpan_kyakusu, " +//店販客数 計算で対応可能のためコメント
				"COALESCE(SUM(main_tantou_count.head_count),0) AS main_tantou_count, " + //主担当者数
				"COALESCE(SUM(tantou_score.score),0) AS score, " + //スコア
				//勤怠簿関連のデータ(勤怠管理)
				"to_char(COALESCE(date_part('hour', MAX(user_attendance.work_start_time)),0),'999') AS work_start_time_hour_disp, " + //出勤時間(時)
				"to_char(COALESCE(date_part('minute', MAX(user_attendance.work_start_time)),0),'09') AS work_start_time_minute_disp, " + //出勤時間(分)
				"to_char(COALESCE(date_part('hour', MAX(user_attendance.work_end_time)),0),'999') AS work_end_time_hour_disp, " + //退勤時間(時)
				"to_char(COALESCE(date_part('minute', MAX(user_attendance.work_end_time)),0),'09') AS work_end_time_minute_disp, " + //退勤時間(分)
				"to_char((COALESCE(SUM(user_attendance.work_time),0) / 60),'999') AS work_time_hour_disp, " + //実働時間(時)
				"to_char((COALESCE(SUM(user_attendance.work_time),0) % 60),'09') AS work_time_minute_disp, " + //実働時間(分)
				"to_char((COALESCE(SUM(user_attendance.rest_time),0) / 60),'999') AS rest_time_hour_disp, " + //休憩時間(時)
				"to_char((COALESCE(SUM(user_attendance.rest_time),0) % 60),'09') AS rest_time_minute_disp, " + //休憩時間(分)
				"to_char((COALESCE(SUM(user_attendance.overtime_work),0) / 60),'999') AS overtime_work_hour_disp, " + //残業時間(時)
				"to_char((COALESCE(SUM(user_attendance.overtime_work),0) % 60),'09') AS overtime_work_minute_disp, " + //残業時間(分)
				"to_char((COALESCE(SUM(user_attendance.other_time),0) / 60),'999') AS other_time_hour_disp, " + //折衝・その他時間(時)
				"to_char((COALESCE(SUM(user_attendance.other_time),0) % 60),'09') AS other_time_minute_disp, " + //折衝・その他時間(分)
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
							"tgm1.tenpo_group_no = sort_select.thTenpoGroupNo " +
							"AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
					") " +
					", " +
						"sort_select.thTenpoGroupName " +
				") AS tenpo_group_name_disp " +
			"FROM sort_select_temp sort_select " +

			//総客数
			"LEFT JOIN ( " +
				"SELECT " +
					"sa.ha_user_id, COALESCE(SUM(sa.head_count), 0) AS head_count " +
				"FROM " +
				"( " +
					// 売上客数(社販を除く)
					"SELECT " +
						"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
						"salkey.ha_user_id, " +
						"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
					"FROM " +
					"( " +
						// 一般売上(社販以外)
						"SELECT " +
							"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sas.ha_user_id AS ha_user_id " +
						"FROM sales_temp sal " +

						"INNER JOIN sales_details_temp sd " +
						"ON sd.company_cd = sal.company_cd " +
						"AND sd.office_cd = sal.office_cd  " +
						"AND sd.sad_term_id = sal.sal_term_id " +
						"AND sd.sales_no = sal.sales_no " +

						"INNER JOIN sales_staff_temp sas " +
						"ON sas.company_cd = sal.company_cd " +
						"AND sas.office_cd = sal.office_cd " +
						"AND sas.term_id = sal.sal_term_id " +
						"AND sas.sales_no = sal.sales_no " +
						"AND sas.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
						"AND sas.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

						"WHERE sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く

						"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sas.ha_user_id " +
					") salkey " +

					"INNER JOIN sales_temp sa " +
					"ON sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +

					"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, salkey.ha_user_id " +

					"UNION ALL " +
					// 社販客数
					"SELECT " +
						"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
						"salkey.ha_user_id, " +
						"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
					"FROM " +
					"( " +
						"SELECT " +
							"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_ha_user_id AS ha_user_id " +
						"FROM sales_temp sal " +

						"INNER JOIN sales_details_temp sad " +
						"ON sad.company_cd = sal.company_cd " +
						"AND sad.sales_no = sal.sales_no " +
						"AND sad.office_cd = sal.office_cd " +
						"AND sad.sad_term_id = sal.sal_term_id " +

						"WHERE sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
						"AND sal.sal_sale_proceeds_cash != 0 " +			// 現金支払い金額が0円以外

						"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_ha_user_id " +
					") salkey " +

					"INNER JOIN  sales_temp sa " +
					"ON sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +

					"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, salkey.ha_user_id " +
				") sa " +
				"GROUP BY sa.ha_user_id " +
			") total_sales_customer_count " +
			"ON total_sales_customer_count.ha_user_id = sort_select.srthHaUserId " +

			//技術客数
			"LEFT JOIN( " +
				"SELECT " +
					"sds.ha_user_id, " +
					"COALESCE(SUM(sal_head_count), 0) AS tech_count " +			// 技術客数
				"FROM " +
				"( " +
					// 売上明細が存在する売上キーを抽出(チケット販売は除く)
					"SELECT " +
						"company_cd, office_cd, term_id, sales_no, ha_user_id, sal_head_count " +
					"FROM " +
						"sales_details_staff_temp " +
					// 売上明細が存在すること
					"WHERE sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
					"AND sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +			// 売上区分：1(技術)
					"AND sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
					"AND use_kbn = '" + HmConst.USE_KBN_SALE + "' " + 						//コースチケット利用分は除く
					"AND sales_details_no IS NOT NULL " +									//コースチケット利用分は除く
					"GROUP BY company_cd, office_cd, term_id, sales_no, ha_user_id, sal_head_count " +
				") sds " +
				"GROUP BY ha_user_id " +
			") total_sales_tech_count " +

			"ON total_sales_tech_count.ha_user_id = sort_select.srthHaUserId " +

			//店販客数（社販抜き）
			"LEFT JOIN( " +
				"SELECT " +
					"sa_head_count.ha_user_id, " +
					"COALESCE(SUM(sa_head_count.head_count),0) AS sell_count " +			// 店販客数
				"FROM " +
				"( " +
					// 売上明細が存在する売上キーを抽出(社販含む)
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales_temp sal " +

					// 売上明細が存在すること
					"INNER JOIN sales_details_temp sad " +
					"ON sad.company_cd = sal.company_cd " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)

					"WHERE sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く

					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"LEFT JOIN " +
				"( " +
					// 店販客数
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
						",salhead.ha_user_id " +
						",COALESCE(SUM(sal.sal_head_count), 0) AS head_count " +
					"FROM " +
					"( " +
						"SELECT " +
							"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
							"staf.ha_user_id AS ha_user_id " +
						"FROM " +
							"sales_details_temp sad " +

						"INNER JOIN sales_temp sal " +
						"ON sal.company_cd = sad.company_cd " +
						"AND sal.office_cd = sad.office_cd " +
						"AND sal.sal_term_id = sad.sad_term_id " +
						"AND sal.sales_no = sad.sales_no " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く

						"INNER JOIN sales_staff_temp staf " +
						"ON staf.company_cd = sad.company_cd " +
						"AND staf.office_cd = sad.office_cd " +
						"AND staf.term_id = sad.sad_term_id " +
						"AND staf.sales_no = sad.sales_no " +
						"AND staf.sales_details_no = sad.sales_details_no " +
						"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
						"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

						"WHERE sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)

						"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, staf.ha_user_id " +
					") salhead " +

					"INNER JOIN sales_temp sal " +
					"ON salhead.company_cd = sal.company_cd " +
					"AND salhead.office_cd = sal.office_cd " +
					"AND salhead.sal_term_id = sal.sal_term_id " +
					"AND salhead.sales_no = sal.sales_no " +

					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, salhead.ha_user_id " +

				") sa_head_count " +
				"ON sa_head_count.company_cd = salkey.company_cd " +
				"AND sa_head_count.office_cd = salkey.office_cd " +
				"AND sa_head_count.sal_term_id = salkey.sal_term_id " +
				"AND sa_head_count.sales_no = salkey.sales_no " +

				"WHERE " +
					"sa_head_count.ha_user_id IS NOT NULL " +
				"GROUP BY " +
					"sa_head_count.ha_user_id " +

			") total_sales_sell_count " +
			"ON total_sales_sell_count.ha_user_id = sort_select.srthHaUserId " +

			//社販購入者数
			"LEFT JOIN( " +
				"SELECT " +
					"comp_sales.ha_user_id, " +
					"COALESCE(SUM(comp_sales.head_count),0) AS comp_sale_count " +
				"FROM (" +
					"SELECT " +
						"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
						"salkey.ha_user_id, " +
						"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
					"FROM " +
					"( " +
						"SELECT " +
							"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
							"sal.sal_ha_user_id AS ha_user_id " +
						"FROM sales_temp sal " +

						"INNER JOIN sales_details_temp sad " +
						"ON sad.company_cd = sal.company_cd " +
						"AND sad.sales_no = sal.sales_no " +
						"AND sad.office_cd = sal.office_cd " +
						"AND sad.sad_term_id = sal.sal_term_id " +

						"WHERE sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
						"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_ha_user_id " +
					") salkey " +

					"INNER JOIN  sales_temp sa " +
					"ON sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +

					"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, salkey.ha_user_id " +
				") comp_sales " +
				"GROUP BY comp_sales.ha_user_id " +
			") company_sales_count " +
			"ON " +
				"company_sales_count.ha_user_id = sort_select.srthHaUserId " +
			//指名技術売上、指名技術客数、指名料金売上
			"LEFT JOIN( " +
				"SELECT " +
					"salkey.ha_user_id " +
					",COALESCE(SUM(sd_nominate_tech.nominate_tech), 0) AS nominate_tech " +		// 指名技術
					",COALESCE(SUM(sd_nominate_price.nominate_price), 0) AS nominate_price " +	// 指名料
					",COALESCE(SUM(sd_nominate_count.nominate_count), 0) AS nominate_count " +	// 指名客数
				"FROM " +
				"( " +
					// 売上明細が存在する売上キーを抽出(チケット販売は除く)
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, rss.ha_user_id " +
					"FROM " +
						"sales_temp sal " +
					// 売上明細が存在すること
					"INNER JOIN reservation_staff_temp rss " +
					"ON rss.company_cd = sal.company_cd " +
					"AND rss.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rss.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rss.sales_no = sal.sales_no " +			// 会計したレシート番号
					"AND rss.nominate_flg = true " +				// 指名フラグ:true(指名)
					"WHERE sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND EXISTS( " +
						"SELECT * " +
						"FROM sales_details_temp sad " +
						"WHERE sad.company_cd = sal.company_cd " +
						"AND sad.office_cd = sal.office_cd " +
						"AND sad.sad_term_id = sal.sal_term_id " +
						"AND sad.sales_no = sal.sales_no " +
						"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
						"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
					") " +
					"AND EXISTS( " +
						"SELECT * " +
						"FROM sales_staff_temp staf " +
						"WHERE staf.company_cd = sal.company_cd " +
						"AND staf.office_cd = sal.office_cd " +
						"AND staf.term_id = sal.sal_term_id " +
						"AND staf.sales_no = sal.sales_no " +
						"AND staf.ha_user_id = rss.ha_user_id " +
						"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
						"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
					") " +
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, rss.ha_user_id " +
				") salkey " +
				"LEFT JOIN " +
				"( " +
					// 技術 指名技術売上
					"SELECT " +
						"sds.company_cd, sds.office_cd, sds.term_id, sds.sales_no, sds.ha_user_id, " +
						"COALESCE(SUM(sds.sale_proceeds - sds.sale_proceeds_charge), 0) AS nominate_tech " +			// 売上金額
					"FROM sales_details_staff_temp sds " +
					"WHERE sds.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
					"AND sds.sal_company_sales_flag = false " + 								// 社販フラグ：false(社販以外)
					"AND sds.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +			// 売上区分：1(技術)
					"AND sds.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
					"AND sds.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
					"AND sds.use_kbn = '" + HmConst.USE_KBN_SALE + "' " +						//コースチケット利用分は除く
					"AND sds.sales_details_no IS NOT NULL " +									//コースチケット利用分は除く
					"AND EXISTS( " +
						"SELECT * " +
						"FROM reservation_staff_temp rss " +
						"WHERE rss.company_cd = sds.company_cd " +
						"AND rss.sal_office_cd = sds.office_cd " +	// 会計したオフィスコード
						"AND rss.sal_term_id = sds.term_id " +		// 会計した端末ID
						"AND rss.sales_no = sds.sales_no " +		// 会計したレシート番号
						"AND rss.ha_user_id = sds.ha_user_id " +
						"AND rss.nominate_flg = true " +			// 指名フラグ:true(指名)
					") " +
					"GROUP BY sds.company_cd, sds.office_cd, sds.term_id, sds.sales_no, sds.ha_user_id " +
				") sd_nominate_tech " +
					"ON sd_nominate_tech.company_cd = salkey.company_cd " +
					"AND sd_nominate_tech.office_cd = salkey.office_cd " +
					"AND sd_nominate_tech.term_id = salkey.sal_term_id " +
					"AND sd_nominate_tech.sales_no = salkey.sales_no " +
					"AND sd_nominate_tech.ha_user_id = salkey.ha_user_id " +
				"LEFT JOIN " +
				"( " +
					// 技術 指名料金
					"SELECT " +
						"sds.company_cd, sds.office_cd, sds.term_id, sds.sales_no, sds.ha_user_id, " +
						"COALESCE(SUM(sds.sad_sale_proceeds), 0) AS nominate_price " +					// 売上金額
					"FROM sales_details_staff_temp sds " +
					"WHERE sds.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
					"AND sds.sal_company_sales_flag = false " + 								// 社販フラグ：false(社販以外)
					"AND sds.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +			// 売上区分：1(技術)
					"AND sds.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
					"AND sds.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +	// 帳票区分：1(指名料)
					"AND sds.use_kbn = '" + HmConst.USE_KBN_SALE + "' " +						//コースチケット利用分は除く
					"AND sds.sales_details_no IS NOT NULL " +									//コースチケット利用分は除く
					"GROUP BY sds.company_cd, sds.office_cd, sds.term_id, sds.sales_no, sds.ha_user_id " +
				") sd_nominate_price " +
					"ON sd_nominate_price.company_cd = salkey.company_cd " +
					"AND sd_nominate_price.office_cd = salkey.office_cd " +
					"AND sd_nominate_price.term_id = salkey.sal_term_id " +
					"AND sd_nominate_price.sales_no = salkey.sales_no " +
					"AND sd_nominate_price.ha_user_id = salkey.ha_user_id " +
				"LEFT JOIN " +
				"( " +
					// 技術 指名客数
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
						",salhead.ha_user_id " +
						",COALESCE(SUM(sal.sal_head_count), 0) AS nominate_count " +
					"FROM " +
					"( " +
						"SELECT " +
							"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no, rss.ha_user_id " +
						"FROM sales_details_temp sad " +

						"INNER JOIN sales_temp sa " +
						"ON sa.company_cd = sad.company_cd " +
						"AND sa.office_cd = sad.office_cd " +
						"AND sa.sal_term_id = sad.sad_term_id " +
						"AND sa.sales_no = sad.sales_no " +
						"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sa.sal_company_sales_flag = false " + 							// 社販フラグ：false(社販以外)

						"INNER JOIN reservation_staff_temp rss " +
						"ON rss.company_cd = sa.company_cd " +
						"AND rss.sal_office_cd = sa.office_cd " +	// 会計したオフィスコード
						"AND rss.sal_term_id = sa.sal_term_id " +	// 会計した端末ID
						"AND rss.sales_no = sa.sales_no " +			// 会計したレシート番号
						"AND rss.nominate_flg = true " +			// 指名フラグ:true(指名)

						"INNER JOIN sales_staff_temp staf " +
						"ON staf.company_cd = sa.company_cd " +
						"AND staf.office_cd = sa.office_cd " +
						"AND staf.term_id = sa.sal_term_id " +
						"AND staf.sales_no = sa.sales_no " +
						"AND staf.sales_details_no = sad.sales_details_no " +
						"AND staf.ha_user_id = rss.ha_user_id " +
						"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " +	//コースチケット利用分は除く
						"AND staf.sales_details_no IS NOT NULL " +				//コースチケット利用分は除く

						"WHERE sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
						"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
						"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no, rss.ha_user_id " +
					") salhead " +

					"INNER JOIN sales_temp sal " +
					"ON salhead.company_cd = sal.company_cd " +
					"AND salhead.office_cd = sal.office_cd " +
					"AND salhead.sal_term_id = sal.sal_term_id " +
					"AND salhead.sales_no = sal.sales_no " +

					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, salhead.ha_user_id " +
				") sd_nominate_count " +
				"ON sd_nominate_count.company_cd = salkey.company_cd " +
				"AND sd_nominate_count.office_cd = salkey.office_cd " +
				"AND sd_nominate_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_count.sales_no = salkey.sales_no " +
				"AND sd_nominate_count.ha_user_id = salkey.ha_user_id " +

				"GROUP BY salkey.ha_user_id " +
			") total_sales_nominate " +
			"ON " +
				"total_sales_nominate.ha_user_id = sort_select.srthHaUserId " +

			//フリー技術売上、フリー技術客数
			"LEFT JOIN total_sales_free_temp total_sales_free " +
			"ON total_sales_free.ha_user_id = sort_select.srthHaUserId " +

			//入会金売上
			"LEFT JOIN( " +
				"SELECT " +
					"ent_pri.ha_user_id, " +
					"COALESCE(SUM(ent_pri.entry_price),0) AS entry_price " +
				"FROM (" +
					"SELECT sal.company_cd AS company_cd, sal.office_cd AS office_cd, " +
						"saf.ha_user_id, " +
						"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS entry_price " +
					"FROM sales_temp sal " +

					"INNER JOIN sales_details_temp sad " +
					"ON  sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
					"AND sad.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +		// 帳票区分：2(入会金)

					"INNER JOIN sales_staff_temp saf " +
					"ON saf.office_cd=sad.office_cd "+
					"AND saf.term_id=sal.sal_term_id " +
					"AND saf.sales_no=sad.sales_no " +
					"AND saf.sales_details_no = sad.sales_details_no " +
					"AND saf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
					"AND saf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

					"WHERE sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)

					"GROUP BY sal.company_cd, sal.office_cd, saf.ha_user_id " +
				") ent_pri " +
				"GROUP BY " +
					"ent_pri.ha_user_id " +
			") entry_price " +
			"ON " +
				"entry_price.ha_user_id = sort_select.srthHaUserId " +
			//解約料
			"LEFT JOIN( " +
				"SELECT " +
					"ent_pri.ha_user_id, " +
					"COALESCE(SUM(ent_pri.entry_price),0) AS entry_price " +
				"FROM (" +
					"SELECT sal.company_cd AS company_cd, sal.office_cd AS office_cd, " +
						"saf.ha_user_id, " +
						"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS entry_price " +
					"FROM " +
						"sales_temp sal " +

					"INNER JOIN sales_details_temp sad " +
					"ON  sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
					"AND sad.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_CANCELLATION_FEE + "' " +		// 帳票区分：3(解約料)

					"INNER JOIN sales_staff_temp saf " +
					"ON saf.office_cd=sad.office_cd "+
					"AND saf.term_id=sal.sal_term_id " +
					"AND saf.sales_no=sad.sales_no " +
					"AND saf.sales_details_no = sad.sales_details_no " +
					"AND saf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
					"AND saf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

					"WHERE sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)

					"GROUP BY sal.company_cd, sal.office_cd, saf.ha_user_id " +
				") ent_pri " +
				"GROUP BY " +
					"ent_pri.ha_user_id" +
			") cancellation " +
			"ON " +
				"cancellation.ha_user_id = sort_select.srthHaUserId " +
			//主担当者数
			"LEFT JOIN( " +
				"SELECT " +
					"sa.ha_user_id, " +
					"COALESCE(SUM(sa.sal_head_count), 0) AS head_count " +
				"FROM " +
				"( " +
					// 売上客数(社販を除く)
					"SELECT " +
						"s.company_cd, s.office_cd, s.term_id, s.sales_no, s.ha_user_id, s.sal_head_count " +
					"FROM " +
					"( " +
						// 一般売上(社販以外)
						"SELECT " +
							"company_cd, office_cd, term_id, sales_no, ha_user_id, sal_head_count " +
						"FROM sales_details_staff_temp " +
						"WHERE sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"GROUP BY company_cd, office_cd, term_id, sales_no, ha_user_id, sal_head_count " +
						"UNION " +	// 一般売上とコースチケット利用の重複分は取り除く
						// コースチケット利用
						"SELECT " +
							"company_cd, office_cd, term_id, sales_no, ha_user_id, sal_head_count " +
						"FROM sales_course_tickets_details_staff_temp " +
						"WHERE sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
						"GROUP BY company_cd, office_cd, term_id, sales_no, ha_user_id, sal_head_count " +
					") s " +
					"GROUP BY s.company_cd, s.office_cd, s.term_id, s.sales_no, s.ha_user_id, s.sal_head_count " +
				") sa " +
				"INNER JOIN reservation_temp r " +
				"ON sa.company_cd = r.company_cd " +
				"AND sa.office_cd = r.sal_office_cd " +
				"AND sa.term_id = r.sal_term_id " +
				"AND sa.sales_no = r.sales_no " +
				"AND sa.ha_user_id = r.tantou_id " +
				"AND delete_flag = false " +

				"GROUP BY sa.ha_user_id " +
			") main_tantou_count " +
			"ON " +
				"main_tantou_count.ha_user_id = sort_select.srthHaUserId " +
			//スコア
			"LEFT JOIN( " +
				"SELECT saf.ha_user_id, SUM(saf.work_point) AS score " +
				"FROM sales_staff_temp saf " +

				"INNER JOIN sales_temp sal " +
				"ON saf.company_cd = sal.company_cd " +
				"AND saf.office_cd=sal.office_cd "+
				"AND saf.term_id=sal.sal_term_id " +
				"AND saf.sales_no=sal.sales_no " +

				"GROUP BY saf.ha_user_id " +
			") tantou_score " +
			"ON " +
				"tantou_score.ha_user_id = sort_select.srthHaUserId " +

			//勤怠簿(勤怠管理)
			"LEFT JOIN ha_user_attendance_temp user_attendance " +
			"ON user_attendance.ha_user_id = sort_select.srthHaUserId " +

			"GROUP BY " +
				"sort_select.thTenpoGroupNo, sort_select.thTenpoGroupName, sort_select.srthHaUserId, sort_select.srthHaUserCutNameDsp, " +
				"sort_select.th_sal_total, sort_select.ticket_uriage, sort_select.ticket_kyakusu, sort_select.gijutsu_uriage, sort_select.tenpan_syahannuki_uriage, sort_select.syahan_uriage, sort_select.tenpan_uriage, sort_select.ranking_no " +
			"ORDER BY " +
				"sort_select.ranking_no ASC ")
	public List<SalesResultsTantouHikakuDto> selectSalesResultsTantouList();

	/**
	 * 主担当者数取得
	 * @param companyCd 会社コード
	 * @param tantouId 販促ユーザID
	 * @param date 売上計上日
	 * @param rangeFlg 範囲指定フラグ
	 * @param startDate 売上計上開始日
	 * @param endDate 売上計上終了日
	 * @return 主担当者数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.head_count), 0) AS head_count " +
		"FROM " +
		"( " +
			// 売上客数(社販を除く)
			"SELECT " +
				"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
				"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
			"FROM " +
			"( " +
				// 一般売上(社販以外)
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"sales sal " +
				"INNER JOIN sales_details sd " +
					"ON sd.company_cd = sal.company_cd " +
					"AND sd.office_cd = sal.office_cd  " +
					"AND sd.sad_term_id = sal.sal_term_id " +
					"AND sd.sales_no = sal.sales_no " +
				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"AND sas.ha_user_id = /*tantouId*/ " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"/*IF rangeFlg == true*/" +		// 範囲指定（月別 ）
					"AND sal.sal_open_date>=/*startDate*/ " +
					"AND sal.sal_open_date<=/*endDate*/ " +
					"--ELSE" +			// 日別
					"AND sal.sal_open_date=/*date*/ " +
					"/*END*/" +

				"UNION " +	// 一般売上とコースチケット利用の重複分は取り除く

				// コースチケット利用
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"sales sal " +
				"INNER JOIN sales_course_tickets_details sctd " +
					"ON sctd.company_cd = sal.company_cd " +
					"AND sctd.used_office_cd = sal.office_cd " +
					"AND sctd.used_term_id = sal.sal_term_id " +
					"AND sctd.used_sales_no = sal.sales_no " +
					"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
					"AND date_trunc('day', sctd.used_date) = date_trunc('day', sal.sal_open_date) " +
				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.ha_user_id = /*tantouId*/ " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"/*IF rangeFlg == true*/" +		// 範囲指定（月別 ）
					"AND sal.sal_open_date>=/*startDate*/ " +
					"AND sal.sal_open_date<=/*endDate*/ " +
					"--ELSE" +			// 日別
					"AND sal.sal_open_date=/*date*/ " +
					"/*END*/" +
			") salkey " +
			"INNER JOIN sales sa " +							//他店舗での売上も含める
				"ON sa.company_cd = salkey.company_cd " +
				"AND sa.office_cd = salkey.office_cd " +
				"AND sa.sal_term_id = salkey.sal_term_id " +
				"AND sa.sales_no = salkey.sales_no " +
//			"WHERE EXISTS ( " +
//				"SELECT 1 " +
//				"FROM tenpo_group_mapping tgm " +
//				"WHERE tgm.company_cd = /*companyCd*/ " +
//				"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
//				"AND tgm.company_cd = salkey.company_cd " +
//				"AND tgm.office_cd = salkey.office_cd " +
//			") " +
			"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +
		") sa " +
		"INNER JOIN reservation r " +
		"ON sa.company_cd = r.company_cd " +
		"AND sa.office_cd = r.sal_office_cd " +
		"AND sa.sal_term_id = r.sal_term_id " +
		"AND sa.sales_no = r.sales_no " +
		"AND r.tantou_id = /*tantouId*/ " +
		"/*IF rangeFlg == true*/" +		// 範囲指定（月別 ）
			"AND r.reservation_date>=/*startDate*/ " +
			"AND r.reservation_date<=/*endDate*/ " +
		"--ELSE" +			// 日別
			"AND r.reservation_date=/*date*/ " +
		"/*END*/" +
		"AND delete_flag = false"
			)
	@Arguments( { "companyCd", "tantouId", "date", "rangeFlg", "startDate", "endDate" })
	public int selectMainTantouCount( Integer companyCd, String tantouId, Timestamp date,  boolean rangeFlg, Timestamp startDate, Timestamp endDate);

	/**
	 * 主担当者数取得
	 * @param companyCd 会社コード
	 * @param tantouId 販促ユーザID
	 * @param date 売上計上日
	 * @param rangeFlg 範囲指定フラグ
	 * @param startDate 売上計上開始日
	 * @param endDate 売上計上終了日
	 * @return 主担当者数
	 */
	@Sql(
		"SELECT " +
			"sa.ha_user_id AS sal_ha_user_id, COALESCE(SUM(sa.head_count), 0) AS sal_head_count " +
		"FROM " +
		"( " +
			// 売上客数(社販を除く)
			"SELECT " +
				"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, salkey.ha_user_id, " +
				"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
			"FROM " +
			"( " +
				// 一般売上(社販以外)
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sas.ha_user_id " +
				"FROM " +
					"sales sal " +
				"INNER JOIN sales_details sd " +
					"ON sd.company_cd = sal.company_cd " +
					"AND sd.office_cd = sal.office_cd  " +
					"AND sd.sad_term_id = sal.sal_term_id " +
					"AND sd.sales_no = sal.sales_no " +
				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"/*IF tantouId != null && tantouId.size() > 0*/ " +
					"AND sas.ha_user_id IN /*tantouId*/('a') " +
					"--ELSE " +
					"AND sas.ha_user_id IN ('') " +
					"/*END*/ " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"/*IF rangeFlg == true*/" +		// 範囲指定（月別 ）
					"AND sal.sal_open_date>=/*startDate*/ " +
					"AND sal.sal_open_date<=/*endDate*/ " +
					"--ELSE" +			// 日別
					"AND sal.sal_open_date=/*date*/ " +
					"/*END*/" +

				"UNION " +	// 一般売上とコースチケット利用の重複分は取り除く

				// コースチケット利用
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, staf.ha_user_id " +
				"FROM " +
					"sales sal " +
				"INNER JOIN sales_course_tickets_details sctd " +
					"ON sctd.company_cd = sal.company_cd " +
					"AND sctd.used_office_cd = sal.office_cd " +
					"AND sctd.used_term_id = sal.sal_term_id " +
					"AND sctd.used_sales_no = sal.sales_no " +
					"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
					"AND date_trunc('day', sctd.used_date) = date_trunc('day', sal.sal_open_date) " +
				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"/*IF tantouId != null && tantouId.size() > 0*/ " +
					"AND staf.ha_user_id IN /*tantouId*/('a') " +
					"--ELSE " +
					"AND staf.ha_user_id IN ('') " +
					"/*END*/ " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"/*IF rangeFlg == true*/" +		// 範囲指定（月別 ）
					"AND sal.sal_open_date>=/*startDate*/ " +
					"AND sal.sal_open_date<=/*endDate*/ " +
					"--ELSE" +			// 日別
					"AND sal.sal_open_date=/*date*/ " +
					"/*END*/" +
			") salkey " +
			"INNER JOIN sales sa " +							//他店舗での売上も含める
				"ON sa.company_cd = salkey.company_cd " +
				"AND sa.office_cd = salkey.office_cd " +
				"AND sa.sal_term_id = salkey.sal_term_id " +
				"AND sa.sales_no = salkey.sales_no " +
			"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, salkey.ha_user_id " +
		") sa " +
		"INNER JOIN reservation r " +
		"ON sa.company_cd = r.company_cd " +
		"AND sa.office_cd = r.sal_office_cd " +
		"AND sa.sal_term_id = r.sal_term_id " +
		"AND sa.sales_no = r.sales_no " +
		"AND sa.ha_user_id = r.tantou_id " +
		"AND r.tantou_id IN /*tantouId*/('a') " +
		"/*IF rangeFlg == true*/" +		// 範囲指定（月別 ）
			"AND r.reservation_date>=/*startDate*/ " +
			"AND r.reservation_date<=/*endDate*/ " +
		"--ELSE" +			// 日別
			"AND r.reservation_date=/*date*/ " +
		"/*END*/" +
		"AND delete_flag = false " +
		"GROUP BY sa.ha_user_id "
			)
	@Arguments( { "companyCd", "tantouId", "date", "rangeFlg", "startDate", "endDate" })
	public List<SalesDto> selectMainTantouCount2( Integer companyCd, List<String> tantouId, Timestamp date,  boolean rangeFlg, Timestamp startDate, Timestamp endDate);

	/**
	 * 主担当者数取得(店舗指定)
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param tantouId 販促ユーザID
	 * @param date 売上計上日
	 * @param rangeFlg 範囲指定フラグ
	 * @param startDate 売上計上開始日
	 * @param endDate 売上計上終了日
	 * @return 主担当者数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.head_count), 0) AS head_count " +
		"FROM " +
		"( " +
			// 売上客数(社販を除く)
			"SELECT " +
				"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
				"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
			"FROM " +
			"( " +
				// 一般売上(社販以外)
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"sales sal " +
				"INNER JOIN sales_details sd " +
					"ON sd.company_cd = sal.company_cd " +
					"AND sd.office_cd = sal.office_cd  " +
					"AND sd.sad_term_id = sal.sal_term_id " +
					"AND sd.sales_no = sal.sales_no " +
				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"AND sas.ha_user_id = /*tantouId*/ " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"/*IF rangeFlg == true*/" +		// 範囲指定（月別 ）
					"AND sal.sal_open_date>=/*startDate*/ " +
					"AND sal.sal_open_date<=/*endDate*/ " +
					"--ELSE" +			// 日別
					"AND sal.sal_open_date=/*date*/ " +
					"/*END*/" +

				"UNION " +	// 一般売上とコースチケット利用の重複分は取り除く

				// コースチケット利用
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"sales sal " +
				"INNER JOIN sales_course_tickets_details sctd " +
					"ON sctd.company_cd = sal.company_cd " +
					"AND sctd.used_office_cd = sal.office_cd " +
					"AND sctd.used_term_id = sal.sal_term_id " +
					"AND sctd.used_sales_no = sal.sales_no " +
					"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
					"AND date_trunc('day', sctd.used_date) = date_trunc('day', sal.sal_open_date) " +
				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.ha_user_id = /*tantouId*/ " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"/*IF rangeFlg == true*/" +		// 範囲指定（月別 ）
					"AND sal.sal_open_date>=/*startDate*/ " +
					"AND sal.sal_open_date<=/*endDate*/ " +
					"--ELSE" +			// 日別
					"AND sal.sal_open_date=/*date*/ " +
					"/*END*/" +
			") salkey " +
			"INNER JOIN sales sa " +
				"ON sa.company_cd = salkey.company_cd " +
				"AND sa.office_cd = salkey.office_cd " +
				"AND sa.sal_term_id = salkey.sal_term_id " +
				"AND sa.sales_no = salkey.sales_no " +
			"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +
		") sa " +
		"INNER JOIN reservation r " +
		"ON sa.company_cd = r.company_cd " +
		"AND sa.office_cd = r.sal_office_cd " +
		"AND sa.sal_term_id = r.sal_term_id " +
		"AND sa.sales_no = r.sales_no " +
		"AND r.tantou_id = /*tantouId*/ " +
		"/*IF rangeFlg == true*/" +		// 範囲指定（月別 ）
			"AND r.reservation_date>=/*startDate*/ " +
			"AND r.reservation_date<=/*endDate*/ " +
		"--ELSE" +			// 日別
			"AND r.reservation_date=/*date*/ " +
		"/*END*/" +
		"AND delete_flag = false"
			)
	@Arguments( { "companyCd", "officeCd", "tantouId", "date", "rangeFlg", "startDate", "endDate" })
	public int selectMainTantouCountOffice( Integer companyCd, Integer officeCd, String tantouId, Timestamp date,  boolean rangeFlg, Timestamp startDate, Timestamp endDate);

	/**
	 * スコア取得
	 * @param companyCd 会社コード
	 * @param tantouId 販促ユーザID
	 * @param date 売上計上日
	 * @param rangeFlg 範囲指定フラグ
	 * @param startDate 売上計上開始日
	 * @param endDate 売上計上終了日
	 * @return スコア
	 */
	@Sql(
		"SELECT SUM(saf.work_point) AS score " +
		"FROM sales_staff saf " +
		"INNER JOIN sales sal " +
		"ON saf.company_cd = sal.company_cd " +
		"AND saf.office_cd=sal.office_cd "+
		"AND saf.term_id=sal.sal_term_id " +
		"AND saf.sales_no=sal.sales_no " +
		"WHERE saf.company_cd=/*companyCd*/ " +
		"AND saf.ha_user_id= /*tantouId*/ " +
		"/*IF rangeFlg == true*/" +		// 範囲指定（月別 ）
			"AND sal.sal_open_date>=/*startDate*/ " +
			"AND sal.sal_open_date<=/*endDate*/ " +
		"--ELSE" +			// 日別
			"AND sal.sal_open_date=/*date*/ " +
		"/*END*/"
			)
	@Arguments( { "companyCd", "tantouId", "date", "rangeFlg", "startDate", "endDate" })
	public int selectTantouScore( Integer companyCd, String tantouId, Timestamp date,  boolean rangeFlg, Timestamp startDate, Timestamp endDate);

	/**
	 * 再来店分析(3ヶ月 と 6ヶ月の違いは指定する分析開始月が異なるだけ)
	 * @param companyCd		会社コード
	 * @param haUserId		販促ユーザID
	 * @param staMonth		分析開始月
	 * @param endMonth		分析終了月
	 * @param monthCount	分析月数
	 * @return 再来店分析データ
	 */
	@Sql(
		"SELECT " +
			// 分析開始月より古い売上データが存在しなければ '0'【新規】、1つだけの場合は '1'【2回目】...
			"kbn.firstVisitKbn AS firstVisitKbn " +
			// 分析開始月の売上データに存在する会員数(firstVisit)
			",COUNT(salpfr.sal_kaiin_no) AS firstVisit " +
			// 会員番号と来店月があれば 1 その他は 0 の合計値 (再来店数)
			",COALESCE(SUM(CASE WHEN salpfr.sal_kaiin_no IS NOT NULL AND salpfr.return_months IS NOT NULL THEN 1 ELSE 0 END) ,0) AS revisitTotalCount " +
			// revisitTotalCountの値 ÷ 分析開始月に来店した会員数 (再来店率)
			",CASE WHEN NOT COALESCE(CAST(COUNT (salpfr.sal_kaiin_no) AS decimal) ,0) = 0 " +
				"THEN COALESCE(CAST(SUM(CASE WHEN salpfr.sal_kaiin_no IS NOT NULL AND salpfr.return_months IS NOT NULL THEN 1 ELSE 0 END ) AS decimal) ,0) " +
								"/ COALESCE (CAST (COUNT (salpfr.sal_kaiin_no) AS decimal) ,0) " +
				"ELSE 0 END AS revisitTotalPercent " +
		"FROM " +
		"( " +
			"SELECT '0' AS firstVisitKbn " +
			"UNION ALL " +
			"SELECT '1' AS firstVisitKbn " +
			"UNION ALL " +
			"SELECT '2' AS firstVisitKbn " +
			"UNION ALL " +
			"SELECT '3' AS firstVisitKbn " +
		") kbn " +
		"LEFT JOIN " +
		"( " +
			"SELECT " +
				// 分析開始月より古い売上から来店回数を選択 0,1,2,3
				// (DISTINCT salf.office_cd || '-' || salf.sal_term_id || '-' || salf.sal_group_no)は組番号を除外する処理(現状組番号は未使用)
				"CASE " +
					"WHEN COUNT (DISTINCT salp.office_cd || '-' || salp.sal_term_id || '-' || salp.sal_group_no) = 0 THEN '0' " +
					"WHEN COUNT (DISTINCT salp.office_cd || '-' || salp.sal_term_id || '-' || salp.sal_group_no) = 1 THEN '1' " +
					"WHEN COUNT (DISTINCT salp.office_cd || '-' || salp.sal_term_id || '-' || salp.sal_group_no) = 2 THEN '2' " +
					"ELSE '3' " +
				"END AS firstVisitKbn " +
				// 分析開始月データ 会員番号
				",salf.sal_kaiin_no " +
				// 分析開始月 から 再来店した年月を作成
				",CASE WHEN COUNT(DISTINCT salf.office_cd || '-' || salf.sal_term_id || '-' || salf.sal_group_no) > 1 " +
					"THEN to_char(to_timestamp (/*startMonth*/,'YYYY-MM-DD') ,'yyyy/MM') " +	// 分析開始月に再来店
					"ELSE MIN(to_char(salr.sal_open_date ,'yyyy/MM')) " +  // 一番古い営業日(分析開始月の翌月以降の来店日 NULLの可能性あり)
				"END AS return_months " +
			"FROM " +
			"( " +
				"SELECT " +
					// 分析開始月データ 会員番号
					"salf.company_cd, salf.office_cd, salf.sal_term_id, salf.sales_no " +
				"FROM " +
					"sales salf " +
				"INNER JOIN " +
						"kokyaku kya " +
					"ON kya.company_cd = /*companyCd*/ " +
					"AND kya.kya_kaiin_no = salf.sal_kaiin_no " +
				"INNER JOIN " +
						"sales_staff ss " +
					"ON ss.company_cd = /*companyCd*/ " +
					"AND ss.term_id = salf.sal_term_id " +
					"AND ss.sales_no = salf.sales_no " +
					"AND ss.ha_user_id = /*haUserId*/ " +
				"WHERE " +
						"salf.company_cd = /*companyCd*/ " +
					"AND salf.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
					"AND tochar(salf.sal_open_date ,'yyyy/MM') = to_char(to_timestamp (/*startMonth*/, 'YYYY-MM-DD') ,'yyyy/MM') " +
					"AND salf.sal_kaiin_no IS NOT NULL " +
				"GROUP BY salf.company_cd, salf.office_cd, salf.sal_term_id, salf.sales_no " +
			") salkey " +
			"INNER JOIN sales salf " +
				"ON salf.company_cd = /*companyCd*/ " +
				"AND salf.office_cd = salkey.office_cd " +
				"AND salf.sal_term_id = salkey.sal_term_id " +
				"AND salf.sales_no = salkey.sales_no " +
			"INNER JOIN kokyaku kya " +
				"ON kya.company_cd = /*companyCd*/ " +
				"AND kya.kya_kaiin_no = salf.sal_kaiin_no " +
			"LEFT JOIN " +
			"( " +
				// 分析開始月 より 古い売上データを検索
				"SELECT " +
					"sales.office_cd, sales.sal_term_id, sales.sal_group_no, sales.sal_kaiin_no " +
				"FROM " +
				"( " +
					"SELECT " +
						"sales.company_cd, sales.office_cd, sales.sal_term_id, sales.sales_no " +
					"FROM " +
						"sales " +
					"INNER JOIN " +
							"sales_staff " +
						"ON sales_staff.company_cd = /*companyCd*/ " +
						"AND sales_staff.office_cd = sales.office_cd " +
						"AND sales_staff.term_id = sales.sal_term_id " +
						"AND sales_staff.sales_no = sales.sales_no " +
						"AND sales_staff.ha_user_id = /*haUserId*/ " +
					"WHERE " +
							"sales.company_cd = /*companyCd*/ " +
						"AND sales.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
						"AND tochar (sales.sal_open_date ,'yyyy/MM') < to_char (to_timestamp (/*startMonth*/ ,'YYYY-MM-DD') ,'yyyy/MM') " +
						"AND sales.sal_kaiin_no IS NOT NULL " +
					"GROUP BY sales.company_cd, sales.office_cd, sales.sal_term_id, sales.sales_no " +
				") sal_staff " +
				"INNER JOIN " +
						"sales " +
					"ON sales.company_cd = /*companyCd*/ " +
					"AND sales.office_cd = sal_staff.office_cd " +
					"AND sales.sal_term_id = sal_staff.sal_term_id " +
					"AND sales.sales_no = sal_staff.sales_no " +
			") salp " +
				"ON salp.sal_kaiin_no = salf.sal_kaiin_no " +
			"LEFT JOIN " +
			"( " +
				// 分析開始月+1月 から 分析終了月 間の売上データを検索
				"SELECT " +
					"sales.office_cd, sales.sal_term_id, sales.sal_group_no, sales.sal_open_date, sales.sal_kaiin_no " +
				"FROM " +
				"( " +
					"SELECT " +
						"sales.company_cd, sales.office_cd, sales.sal_term_id, sales.sales_no " +
					"FROM " +
						"sales " +
					"INNER JOIN " +
							"sales_staff " +
						"ON sales_staff.company_cd = /*companyCd*/ " +
						"AND sales_staff.office_cd = sales.office_cd " +
						"AND sales_staff.term_id = sales.sal_term_id " +
						"AND sales_staff.sales_no = sales.sales_no " +
						"AND sales_staff.ha_user_id = /*haUserId*/ " +
					"WHERE " +
							"sales.company_cd = /*companyCd*/ " +
						"AND sales.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
						"AND tochar(sales.sal_open_date ,'yyyy/MM') " +
							"BETWEEN to_char(to_timestamp (/*startMonth*/ ,'YYYY-MM-DD') + CAST ('1 months' AS INTERVAL) ,'yyyy/MM') " +
								"AND to_char(to_timestamp (/*endMonth*/ ,'YYYY-MM-DD') ,'yyyy/MM') " +
						"AND sales.sal_kaiin_no IS NOT NULL " +
					"GROUP BY sales.company_cd, sales.office_cd, sales.sal_term_id, sales.sales_no " +
				") sal_staff " +
				"INNER JOIN " +
						"sales " +
					"ON sales.company_cd = /*companyCd*/ " +
					"AND sales.office_cd = sal_staff.office_cd " +
					"AND sales.sal_term_id = sal_staff.sal_term_id " +
					"AND sales.sales_no = sal_staff.sales_no " +
			") salr " +
				"ON salr.sal_kaiin_no = salf.sal_kaiin_no " +
			"GROUP BY salf.sal_kaiin_no " +
		") salpfr " +
			"ON kbn.firstVisitKbn = salpfr.firstVisitKbn " +
		"GROUP BY kbn.firstVisitKbn "
	)
	@Arguments( { "companyCd", "startMonth", "endMonth", "haUserId" })
	public List<SalesReportTantouDto> selectRivisitMonths( Integer companyCd, Timestamp startMonth, Timestamp endMonth, String haUserId );

	/**
	 * 再来店分析 ↑の再来店分析を複数ユーザ一括で取得できるようにしたもの + チューニング【更に中間テーブル対応】
	 * @param companyCd		会社コード
	 * @param startMonth	分析開始月
	 * @param endMonth		分析終了月
	 * @param haUserId		販促ユーザID
	 * @return 再来店分析データ
	 */
	@Sql(	"SELECT " +
				"revisit.ha_user_id, " +
				"revisit.visit_kbn, " +
				"SUM(revisit.visit) AS visit_cnt, " +
				"SUM(revisit.revisit) AS revisit_cnt " +
			"FROM( " +
				"SELECT " +
					"visit.ha_user_id, " +
					"visit.sal_kaiin_no, " +
					"CASE MIN(visit.visit_count) " +
						"WHEN 1 THEN '0' " +
						"WHEN 2 THEN '1' " +
						"WHEN 3 THEN '2' " +
						"ELSE '3' " +
					"END AS visit_kbn, " +
					"1 AS visit, " +
					"CASE WHEN NOT MIN(visit.visit_count) = MAX(visit.visit_count) THEN 1 ELSE 0 END AS revisit " +
				"FROM( " +
					"SELECT " +
						"ss.ha_user_id, " +
						"s.sal_kaiin_no, " +
						"s.company_cd, " +
						"s.office_cd, " +
						"s.sal_term_id, " +
						"s.sal_group_no, " +
						"tochar(s.sal_open_date, 'yyyy/MM') AS open_date_month, " +
						"rank() OVER( " +
							"PARTITION BY " +
								"ss.ha_user_id, " +
								"s.sal_kaiin_no " +
							"ORDER BY " +
								"tochar(s.sal_open_date, 'yyyy/MM') ASC, " +
								"s.company_cd ASC, " +
								"s.office_cd ASC, " +
								"s.sal_term_id ASC, " +
								"s.sal_group_no ASC " +
						") AS visit_count " +
					"FROM " +
						"sales s " +
					"INNER JOIN " +
						"sales_staff_temp_rivisit_months2 ss " +
					"ON " +
						"s.company_cd = ss.company_cd " +
						"AND s.office_cd = ss.office_cd " +
						"AND s.sal_term_id = ss.term_id " +
						"AND s.sales_no = ss.sales_no " +
					"WHERE " +
						"s.company_cd = /*companyCd*/ " +
						"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " + // 返品伝票区分(購入データ) 返品は除く
						"AND s.sal_kaiin_no IS NOT NULL " +
						"AND tochar(s.sal_open_date, 'yyyy/MM') <= /*endMonth*/ " +
						"AND EXISTS( " +
							"SELECT " +
								"* " +
							"FROM " +
								"kokyaku k " +
							"WHERE " +
								"k.company_cd = /*companyCd*/ " +
								"AND s.sal_kaiin_no = k.kya_kaiin_no" +
						") " +
					"GROUP BY " +
						"ss.ha_user_id, " +
						"s.sal_kaiin_no, " +
						"s.company_cd, " +
						"s.office_cd, " +
						"s.sal_term_id, " +
						"s.sal_group_no, " +
						"tochar(s.sal_open_date, 'yyyy/MM') " +
				") visit " +
				"WHERE " +
					"visit.open_date_month >= /*startMonth*/ " +
				"GROUP BY " +
					"visit.ha_user_id, " +
					"visit.sal_kaiin_no " +
				"HAVING " +
					"MIN(visit.open_date_month) = /*startMonth*/ " +
			") revisit " +
			"GROUP BY " +
				"revisit.ha_user_id, " +
				"revisit.visit_kbn ")
	@Arguments( { "companyCd", "startMonth", "endMonth", "haUserId" })
	public List<Map<String, Object>> selectRivisitMonths2(Integer companyCd, String startMonth, String endMonth, List<String> haUserId);

	/**
	 * 担当別売上テンポラリ作成
	 *
	 * @param companyCd 会社コード
	 * @param haUserId  販促ユーザID
	 */
	@Sql("CREATE TEMPORARY TABLE sales_staff_temp_rivisit_months2 AS "
			+ "SELECT company_cd, office_cd, term_id, sales_no, ha_user_id FROM sales_staff "
			+ "WHERE company_cd = /*companyCd*/ AND ha_user_id IN /*haUserId*/('a') ")
	@Arguments( { "companyCd", "haUserId" })
	public void createTableSalesStaffTempRivisitMonths2(Integer companyCd, List<String> haUserId);

	/**
	 * 担当別売上テンポラリインデックス作成
	 */
	@Sql("CREATE INDEX idx_sales_staff_temp_idx_rivisit_months2 " + "ON sales_staff_temp_rivisit_months2 "
			+ "USING btree(company_cd, office_cd, term_id, sales_no) ")
	public void createIndexSalesStaffTempRivisitMonths2();

	/**
	 * 担当別売上テンポラリ VACUUM ANALYZE
	 */
	@Sql(
			"VACUUM ANALYZE sales_staff_temp_rivisit_months2"
			)
	public void createVacuumAnalyzeSalesStaffTempRivisitMonths2();

	/**
	 * 担当別売上テンポラリ削除
	 */
	@Sql("DROP TABLE IF EXISTS sales_staff_temp_rivisit_months2;")
	public void deleteTableSalesStaffTempRivisitMonths2();

	/**
	 * リピート客数 取得
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザID
	 * @param startDate 売上計上開始日
	 * @param endDate 売上計上終了日
	 * @return リピート客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(repeatCustomer),0) AS repeatCustomerCount " +
		"FROM " +
		"( " +
			"SELECT " +
				"CASE WHEN salp.first_visit_flg = true THEN COALESCE(salp.sal_head_count,0) ELSE 0 END AS firstCustomer , " +
				"CASE WHEN salp.first_visit_flg = false THEN COALESCE(salp.sal_head_count,0) ELSE 0 END AS repeatCustomer " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.* , " +
					"COALESCE( ( " +
						"SELECT " +
							"CASE WHEN salF.company_cd = sal.company_cd AND salF.office_cd = sal.office_cd AND salF.sales_no = sal.sales_no " +
								"THEN true ELSE false END " +
						"FROM " +
							"sales salF " +
						"WHERE " +
							"salF.company_cd = sal.company_cd " +
							"AND salF.office_cd = sal.office_cd  " +
							"AND salF.sal_returned_flg = sal.sal_returned_flg " +
							"AND salF.sal_kaiin_no = sal.sal_kaiin_no  " +
						"ORDER BY salF.sal_sales_date ASC LIMIT 1) , true) AS first_visit_flg " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"INNER JOIN sales_details sad " +
						"ON  sad.company_cd = sal.company_cd " +
						"AND sad.sales_no = sal.sales_no " +
						"AND sad.office_cd = sal.office_cd " +
						"AND sad.sad_term_id = sal.sal_term_id " +
						"INNER JOIN sales_staff " +
							"ON sales_staff.company_cd = /*companyCd*/ " +
							"AND sales_staff.office_cd = sad.office_cd " +
							"AND sales_staff.term_id = sad.sad_term_id " +
							"AND sales_staff.sales_no = sad.sales_no " +
							"AND sales_staff.ha_user_id = /*haUserId*/ " +
							"AND sales_staff.sales_details_no = sad.sales_details_no " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date >= /*startDate*/ " +
						"AND sal.sal_open_date <= /*endDate*/ " +
						"AND sal.sal_kaiin_no IS NOT NULL " +
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN sales sal " +
					"ON sal.company_cd = salkey.company_cd " +
					"AND sal.office_cd = salkey.office_cd " +
					"AND sal.sal_term_id = salkey.sal_term_id " +
					"AND sal.sales_no = salkey.sales_no " +
			") salp " +
		") sales "
	)
	@Arguments( { "companyCd", "haUserId", "startDate", "endDate" })
	public Integer selectSalesRepeatHeadCountRange( Integer companyCd,  String haUserId, Timestamp startDate, Timestamp endDate );

	/**
	 * 社販売上 取得
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザID
	 * @param date 売上計上日
	 * @param rangeFlg 範囲指定フラグ
	 * @param startDate 売上計上開始日
	 * @param endDate 売上計上終了日
	 * @return 社販売上
	 */
	@Sql(
		"SELECT COALESCE(SUM(comp_sales.sale_proceeds),0) AS comp_sale_proceeds " +
		"FROM (" +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date, " +
				"COALESCE(SUM(sad.sad_sale_proceeds),0) AS sale_proceeds " +
			"FROM " +
				"sales sal " +
			"INNER JOIN sales_details sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = true	" +		// 社販：true
				"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"/*IF rangeFlg == true*/" +		// 範囲指定（月別 ）
					"AND sal.sal_open_date>=/*startDate*/ " +
					"AND sal.sal_open_date<=/*endDate*/ " +
				"--ELSE" +			// 日別
					"AND sal.sal_open_date=/*date*/ " +
				"/*END*/" +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date " +
		") comp_sales "
	)
	@Arguments( { "companyCd", "haUserId", "date", "rangeFlg", "startDate", "endDate" })
	public Long selectCompanySalesRange( Integer companyCd,  String haUserId, Timestamp date,  boolean rangeFlg, Timestamp startDate, Timestamp endDate);

	/**
	 * 社販購入者数 取得
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザID
	 * @param date 売上計上日
	 * @param rangeFlg 範囲指定フラグ
	 * @param startDate 売上計上開始日
	 * @param endDate 売上計上終了日
	 * @return 社販購入者数
	 */
	@Sql(
		"SELECT COALESCE(SUM(comp_sales.head_count),0) AS comp_sale_count " +
		"FROM (" +
			"SELECT " +
				"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
				"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"sales sal " +
				"INNER JOIN sales_details sad " +
					"ON sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"/*IF rangeFlg == true*/" +		// 範囲指定（月別 ）
					"AND sal.sal_open_date>=/*startDate*/ " +
						"AND sal.sal_open_date<=/*endDate*/ " +
					"--ELSE" +			// 日別
						"AND sal.sal_open_date=/*date*/ " +
					"/*END*/" +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
					"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") salkey " +
			"INNER JOIN  sales sa " +
				"ON  sa.company_cd = salkey.company_cd " +
				"AND sa.office_cd = salkey.office_cd " +
				"AND sa.sal_term_id = salkey.sal_term_id " +
				"AND sa.sales_no = salkey.sales_no " +
			"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +
		") comp_sales "
	)
	@Arguments( { "companyCd", "haUserId", "date", "rangeFlg", "startDate", "endDate" })
	public Long selectCompanySalesCountRange( Integer companyCd,  String haUserId, Timestamp date,  boolean rangeFlg, Timestamp startDate, Timestamp endDate);

	/**
	 * 入会金売上 取得
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザID
	 * @param date 売上計上日
	 * @param rangeFlg 範囲指定フラグ
	 * @param startDate 売上計上開始日
	 * @param endDate 売上計上終了日
	 * @return 入会金売上
	 */
	@Sql(
		"SELECT COALESCE(SUM(ent_pri.entry_price),0) AS entry_price " +
		"FROM (" +
			"SELECT sal.company_cd AS company_cd, sal.office_cd AS office_cd,  " +
				"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS entry_price " +
				"FROM " +
				"sales sal " +
			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd = /*companyCd*/ " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
			"INNER JOIN sales_staff saf " +
				"ON saf.company_cd = /*companyCd*/ " +
				"AND saf.office_cd=sad.office_cd "+
				"AND saf.term_id=sal.sal_term_id " +
				"AND saf.sales_no=sad.sales_no " +
				"AND saf.sales_details_no = sad.sales_details_no " +
				"AND saf.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
				"AND saf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND saf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
			"INNER JOIN (" +
				"SELECT gop1.* " +
				"FROM goods_of_period gop1 " +
				"INNER JOIN (" +
					"SELECT company_cd,gds_goods_id,MAX(op_start_date) AS op_start_date " +
					"FROM goods_of_period " +
					"WHERE company_cd = /*companyCd*/ " +
					"GROUP BY company_cd,gds_goods_id " +
					") gop2 " +
					"ON gop1.company_cd = gop2.company_cd " +
					"AND gop1.gds_goods_id = gop2.gds_goods_id " +
					"AND gop1.op_start_date = gop2.op_start_date " +
				") gop " +
				"ON gop.company_cd =/*companyCd*/ " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +		// 帳票区分：2(入会金)
//				"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
//				"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前
			"WHERE " +
				"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"/*IF rangeFlg == true*/" +		// 範囲指定（月別、会計期間別）
					"AND sal.sal_open_date>=/*startdate*/ " +
					"AND sal.sal_open_date<=/*enddate*/ " +
				"--ELSE" +			// 日別
					"AND sal.sal_open_date=/*date*/ " +
				"/*END*/" +
			"GROUP BY sal.company_cd, sal.office_cd " +
		") ent_pri "
	)
	@Arguments( { "companyCd", "haUserId", "date", "rangeFlg", "startDate", "endDate" })
	public Long selectEntryPriceRange( Integer companyCd,  String haUserId, Timestamp date,  boolean rangeFlg, Timestamp startDate, Timestamp endDate);

	/**
	 * 解約料 取得
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザID
	 * @param date 売上計上日
	 * @param rangeFlg 範囲指定フラグ
	 * @param startDate 売上計上開始日
	 * @param endDate 売上計上終了日
	 * @return 解約料
	 */
	@Sql(
		"SELECT COALESCE(SUM(ent_pri.entry_price),0) AS entry_price " +
		"FROM (" +
			"SELECT sal.company_cd AS company_cd, sal.office_cd AS office_cd,  " +
				"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS entry_price " +
				"FROM " +
				"sales sal " +
			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd = /*companyCd*/ " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
			"INNER JOIN sales_staff saf " +
				"ON saf.company_cd = /*companyCd*/ " +
				"AND saf.office_cd=sad.office_cd "+
				"AND saf.term_id=sal.sal_term_id " +
				"AND saf.sales_no=sad.sales_no " +
				"AND saf.sales_details_no = sad.sales_details_no " +
				"AND saf.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
				"AND saf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND saf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
			"INNER JOIN (" +
				"SELECT gop1.* " +
				"FROM goods_of_period gop1 " +
				"INNER JOIN (" +
					"SELECT company_cd,gds_goods_id,MAX(op_start_date) AS op_start_date " +
					"FROM goods_of_period " +
					"WHERE company_cd = /*companyCd*/ " +
					"GROUP BY company_cd,gds_goods_id " +
					") gop2 " +
					"ON gop1.company_cd = gop2.company_cd " +
					"AND gop1.gds_goods_id = gop2.gds_goods_id " +
					"AND gop1.op_start_date = gop2.op_start_date " +
				") gop " +
				"ON gop.company_cd =/*companyCd*/ " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_CANCELLATION_FEE + "' " +		// 帳票区分：3(解約料)
//				"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
//				"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前
			"WHERE " +
				"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"/*IF rangeFlg == true*/" +		// 範囲指定（月別、会計期間別）
					"AND sal.sal_open_date>=/*startdate*/ " +
					"AND sal.sal_open_date<=/*enddate*/ " +
				"--ELSE" +			// 日別
					"AND sal.sal_open_date=/*date*/ " +
				"/*END*/" +
			"GROUP BY sal.company_cd, sal.office_cd " +
		") ent_pri "
	)
	@Arguments( { "companyCd", "haUserId", "date", "rangeFlg", "startDate", "endDate" })
	public Long selectCancellationRange( Integer companyCd,  String haUserId, Timestamp date,  boolean rangeFlg, Timestamp startDate, Timestamp endDate);

	//売上テンポラリ sales_temp
	/**
	 * 売上テンポラリ作成
	 * @param companyCd 会社コード
	 * @param date 売上計上日
	 * @param rangeFlg 範囲指定フラグ
	 * @param startDate 売上計上開始日
	 * @param endDate 売上計上終了日
	 */
	@Sql("CREATE TEMPORARY TABLE sales_temp AS " +
			"SELECT s.* FROM sales s " +
			"WHERE s.company_cd = /*companyCd*/ " +
			"/*IF rangeFlg == true*/" +		// 範囲指定（月別 ）
				"AND s.sal_open_date >= /*startDate*/ " +
				"AND s.sal_open_date <= /*endDate*/ " +
			"--ELSE" +						// 日別
				"AND s.sal_open_date=/*date*/ " +
			"/*END*/"
		)
	@Arguments( { "companyCd", "date", "rangeFlg", "startDate", "endDate" })
	public void createSalesTemp(Integer companyCd, Timestamp date, boolean rangeFlg, Timestamp startDate, Timestamp endDate);

	/**
	 * 売上テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE sales_temp " +
			"ADD CONSTRAINT sales_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sal_term_id, sales_no) ")
	public void createSalesTempPkey();

	/**
	 * 売上テンポラリインデックス作成
	 */
	@Sql("CREATE INDEX idx_sales_temp_1 " +
			"ON sales_temp " +
			"USING btree " +
			"(sal_returned_flg) ")
	public void createIdxSalesTemp1();

	/**
	 * 売上テンポラリ削除
	 */
	@Sql("DROP TABLE sales_temp ")
	public void deleteSalesTemp();

	//商品テンポラリ goods_of_period_temp
	/**
	 * 商品テンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE goods_of_period_temp AS " +
			"SELECT gop1. * " +
			"FROM goods_of_period gop1 " +
			"INNER JOIN (" +
				"SELECT company_cd, " +
					"gds_goods_id, " +
					"MAX(op_start_date) AS op_start_date " +
				"FROM goods_of_period " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd, gds_goods_id" +
			") gop2 " +
			"ON gop1.company_cd = gop2.company_cd " +
			"AND gop1.gds_goods_id = gop2.gds_goods_id " +
			"AND gop1.op_start_date = gop2.op_start_date ")
	@Arguments( { "companyCd" })
	public void createGoodsOfPeriodTemp(Integer companyCd);

	/**
	 * 商品テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE goods_of_period_temp " +
			"ADD CONSTRAINT goods_of_period_temp_pkey " +
			"PRIMARY KEY(company_cd, gds_goods_id, op_start_date) ")
	public void createGoodsOfPeriodTempPkey();

	/**
	 * 商品テンポラリ削除
	 */
	@Sql("DROP TABLE goods_of_period_temp ")
	public void deleteGoodsOfPeriodTemp();

	//売上明細テンポラリ sales_details_temp
	/**
	 * 売上明細テンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE sales_details_temp AS " +
			"SELECT sd.*,gop.gds_report_kbn " +
			"FROM sales_details sd " +
			"INNER JOIN sales_temp s " +
			"ON sd.company_cd = s.company_cd " +
			"AND sd.office_cd = s.office_cd " +
			"AND sd.sad_term_id = s.sal_term_id " +
			"AND sd.sales_no = s.sales_no " +
			"INNER JOIN goods_of_period_temp gop " +
			"ON gop.company_cd = sd.company_cd " +
			"AND gop.gds_goods_id = sd.sad_goods_id "
		)
	public void createSalesDetailsTemp();

	/**
	 * 売上明細テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE sales_details_temp " +
			"ADD CONSTRAINT sales_details_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sad_term_id, sales_no, sales_details_no) ")
	public void createSalesDetailsTempPkey();

	/**
	 * 売上明細テンポラリインデックス作成
	 */
	@Sql("CREATE INDEX idx_sales_details_temp_1 " +
			"ON sales_details_temp " +
			"USING btree " +
			"(sad_sales_kbn, sad_ticket_kbn) ")
	public void createIdxSalesDetailsTemp1();

	/**
	 * 売上明細テンポラリ削除
	 */
	@Sql("DROP TABLE sales_details_temp ")
	public void deleteSalesDetailsTemp();

	//スタッフ売上テンポラリ sales_staff_temp
	/**
	 * スタッフ売上テンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE sales_staff_temp AS " +
			"SELECT ss.* FROM sales_staff ss " +
			"INNER JOIN sales_temp s " +
			"ON ss.company_cd = s.company_cd " +
			"AND ss.office_cd = s.office_cd " +
			"AND ss.term_id = s.sal_term_id " +
			"AND ss.sales_no = s.sales_no "
		)
	public void createSalesStaffTemp();

	/**
	 * スタッフ売上テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE sales_staff_temp " +
			"ADD CONSTRAINT sales_staff_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, term_id, sales_staff_no, regist_kbn) ")
	public void createSalesStaffTempPkey();

	/**
	 * スタッフ売上テンポラリ削除
	 */
	@Sql("DROP TABLE sales_staff_temp ")
	public void deleteSalesStaffTemp();

	//予約テンポラリ reservation_temp
	/**
	 * 予約テンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE reservation_temp AS " +
			"SELECT r.* FROM reservation r " +
			"INNER JOIN sales_temp s " +
			"ON r.company_cd = s.company_cd " +
			"AND r.sal_office_cd = s.office_cd " +
			"AND r.sal_term_id = s.sal_term_id " +
			"AND r.sales_no = s.sales_no "
		)
	public void createReservationTemp();

	/**
	 * 予約テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE reservation_temp " +
			"ADD CONSTRAINT reservation_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, term_id, reservation_cd) ")
	public void createReservationTempPkey();

	/**
	 * 予約テンポラリ削除
	 */
	@Sql("DROP TABLE reservation_temp ")
	public void deleteReservationTemp();

	//スタッフ予約テンポラリ reservation_staff_temp
	/**
	 * スタッフ予約テンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE reservation_staff_temp AS " +
			"SELECT rs.*, r.sal_office_cd, r.sal_term_id, r.sales_no FROM reservation_staff rs " +
			"INNER JOIN reservation_temp r " +
			"ON rs.company_cd = r.company_cd " +
			"AND rs.office_cd = r.office_cd " +
			"AND rs.term_id = r.term_id " +
			"AND rs.reservation_cd = r.reservation_cd ")
	public void createReservationStaffTemp();

	/**
	 * スタッフ予約テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE reservation_staff_temp " +
			"ADD CONSTRAINT reservation_staff_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, term_id, reservation_cd, ha_user_id) ")
	public void createReservationStaffTempPkey();

	/**
	 * スタッフ予約テンポラリインデックス作成
	 */
	@Sql("CREATE INDEX idx_reservation_staff_temp_1 " +
			"ON reservation_staff_temp " +
			"USING btree " +
			"(company_cd, sal_office_cd, sal_term_id, sales_no) ")
	public void createIdxReservationStaffTemp1();

	/**
	 * スタッフ予約テンポラリ削除
	 */
	@Sql("DROP TABLE reservation_staff_temp ")
	public void deleteReservationStaffTemp();

	//売上-売上明細-スタッフ売上連結テンポラリ sales_sales_details_sales_staff_temp
	/**
	 * 売上-売上明細-スタッフ売上連結テンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE sales_sales_details_sales_staff_temp AS " +
			"SELECT " +
				"sal.company_cd, " +
				"sal.office_cd, " +
				"sal.sal_term_id AS term_id, " +
				"sal.sales_no, " +
				"sal.sal_head_count, " +
				"sal.sal_returned_flg, " +
				"sal.sal_company_sales_flag, " +
				"sad.sales_details_no, " +
				"sad.sad_sales_kbn, " +
				"sad.sad_ticket_kbn, " +
				"sad.gds_report_kbn, " +
				"sad.sad_sale_proceeds, " +
				"ss.sales_staff_no, " +
				"ss.regist_kbn, " +
				"ss.use_kbn, " +
				"ss.ha_user_id, " +
				"ss.sale_proceeds, " +
				"ss.sale_proceeds_charge " +
			"FROM " +
				"sales_temp sal " +
			"INNER JOIN " +
				"sales_details_temp sad " +
			"ON " +
				"sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +
			"INNER JOIN " +
				"sales_staff_temp ss " +
			"ON " +
				"ss.company_cd = sad.company_cd " +
				"AND ss.office_cd = sad.office_cd " +
				"AND ss.term_id = sad.sad_term_id " +
				"AND ss.sales_no = sad.sales_no " +
				"AND ss.sales_details_no = sad.sales_details_no ")
	public void createSalesSalesDetailsSalesStaffTemp();

	/**
	 * 売上-売上明細-スタッフ売上連結テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE sales_sales_details_sales_staff_temp " +
			"ADD CONSTRAINT sales_sales_details_sales_staff_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, term_id, sales_no, sales_details_no, sales_staff_no, regist_kbn) ")
	public void createSalesSalesDetailsSalesStaffTempPkey();

	/**
	 * 売上-売上明細-スタッフ売上連結テンポラリ削除
	 */
	@Sql("DROP TABLE sales_sales_details_sales_staff_temp ")
	public void deleteSalesSalesDetailsSalesStaffTemp();

	//売上明細スタッフテンポラリ sales_details_staff_temp
	/**
	 * 売上明細スタッフテンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE sales_details_staff_temp AS " +
			"SELECT ssdss.company_cd,ssdss.office_cd,ssdss.term_id,ssdss.sales_no,ssdss.sal_head_count,ssdss.sal_returned_flg,ssdss.sal_company_sales_flag,ssdss.sales_details_no,ssdss.sad_sales_kbn,ssdss.sad_ticket_kbn,ssdss.gds_report_kbn,ssdss.sad_sale_proceeds,ssdss.sales_staff_no,ssdss.regist_kbn,ssdss.use_kbn,ssdss.ha_user_id,ssdss.sale_proceeds,ssdss.sale_proceeds_charge,COALESCE(rvs.nominate_flg, false) AS nominate_flg " +
			"FROM sales_sales_details_sales_staff_temp ssdss " +
			"LEFT JOIN ( " +
				"SELECT rv.company_cd,rv.sal_office_cd,rv.sal_term_id,rv.sales_no,rs.ha_user_id,rs.nominate_flg " +
				"FROM reservation_temp rv " +
				"LEFT JOIN reservation_staff_temp rs " +
				"ON rs.company_cd = rv.company_cd " +
				"AND rs.office_cd = rv.office_cd " +
				"AND rs.term_id = rv.term_id " +
				"AND rs.reservation_cd = rv.reservation_cd " +
				"GROUP BY rv.company_cd,rv.sal_office_cd,rv.sal_term_id,rv.sales_no,rs.ha_user_id,rs.nominate_flg " +
			") rvs " +
			"ON rvs.company_cd = ssdss.company_cd " +
			"AND rvs.sal_office_cd = ssdss.office_cd " +
			"AND rvs.sal_term_id = ssdss.term_id " +
			"AND rvs.sales_no = ssdss.sales_no " +
			"AND rvs.ha_user_id = ssdss.ha_user_id ")
	public void createSalesDetailsStaffTemp();

	/**
	 * 売上明細スタッフテンポラリ主キー作成
	 */
	@Sql("ALTER TABLE sales_details_staff_temp " +
			"ADD CONSTRAINT sales_details_staff_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, term_id, sales_no, sales_details_no, sales_staff_no, regist_kbn) ")
	public void createSalesDetailsStaffTempPkey();

	/**
	 * 売上明細スタッフテンポラリ削除
	 */
	@Sql("DROP TABLE sales_details_staff_temp ")
	public void deleteSalesDetailsStaffTemp();

	//販売済コースチケット明細スタッフテンポラリ sales_course_tickets_details_staff_temp
	/**
	 * 販売済コースチケット明細スタッフテンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE sales_course_tickets_details_staff_temp AS " +
			"SELECT sal.company_cd,sal.office_cd,sal.sal_term_id AS term_id,sal.sales_no,sal.sal_head_count,sal.sal_returned_flg,sctd.company_cd AS sctd_company_cd,sctd.office_cd AS sctd_office_cd,sctd.term_id AS sctd_term_id,sctd.sales_course_tickets_no,sctd.sales_round_no,sctd.used_kbn,ss.sales_staff_no,ss.regist_kbn,ss.ha_user_id " +
			"FROM sales_temp sal " +
			"INNER JOIN sales_course_tickets_details sctd " +
			"ON sctd.company_cd = sal.company_cd " +
			"AND sctd.used_office_cd = sal.office_cd " +
			"AND sctd.used_term_id = sal.sal_term_id " +
			"AND sctd.used_sales_no = sal.sales_no " +
			"AND date_trunc('day', sctd.used_date) = date_trunc('day', sal.sal_open_date) " +
			"INNER JOIN sales_staff_temp ss " +
			"ON ss.company_cd = sal.company_cd " +
			"AND ss.office_cd = sal.office_cd " +
			"AND ss.term_id = sal.sal_term_id " +
			"AND ss.sales_no = sal.sales_no ")
	public void createSalesCourseTicketsDetailsStaffTemp();

	/**
	 * 販売済コースチケット明細スタッフテンポラリ主キー作成
	 */
	@Sql("ALTER TABLE sales_course_tickets_details_staff_temp " +
			"ADD CONSTRAINT sales_course_tickets_details_staff_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, term_id, sales_no,sctd_company_cd,sctd_office_cd,sctd_term_id,sales_course_tickets_no,sales_round_no,sales_staff_no, regist_kbn) ")
	public void createSalesCourseTicketsDetailsStaffTempPkey();

	/**
	 * 販売済コースチケット明細スタッフテンポラリ削除
	 */
	@Sql("DROP TABLE sales_course_tickets_details_staff_temp ")
	public void deleteSalesCourseTicketsDetailsStaffTemp();

	//スタッフ売上指名フラグ付テンポラリ staf_temp 遅いから廃止 売上明細スタッフテンポラリ(sales_details_staff_temp)に統合
//	/**
//	 * スタッフ売上指名フラグ付テンポラリ作成
//	 */
//	@Sql("CREATE TEMPORARY TABLE staf_temp AS " +
//			"SELECT " +
//				"ss. *, " +
//				"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
//			"FROM sales_temp sal " +
//
//			"INNER JOIN sales_staff_temp ss " +
//			"ON sal.company_cd = ss.company_cd " +
//			"AND sal.office_cd = ss.office_cd " +
//			"AND sal.sal_term_id = ss.term_id " +
//			"AND sal.sales_no = ss.sales_no " +
//
//			"INNER JOIN reservation_temp rv " +
//			"ON rv.company_cd = ss.company_cd " +
//			"AND rv.sal_office_cd = ss.office_cd " +
//			"AND rv.sal_term_id = ss.term_id " +
//			"AND rv.sales_no = ss.sales_no " +
//
//			"LEFT JOIN reservation_staff_temp rs " +
//			"ON rs.company_cd = rv.company_cd " +
//			"AND rs.office_cd = rv.office_cd " +
//			"AND rs.term_id = rv.term_id " +
//			"AND rs.reservation_cd = rv.reservation_cd " +
//			"AND rs.ha_user_id = ss.ha_user_id " +
//
//			"WHERE ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " +
//			"AND ss.sales_details_no IS NOT NULL " +
//
//			"UNION " +
//			"SELECT " +
//				"ss. * , " +
//				"FALSE AS nominate_flg " +
//			"FROM sales_temp sal " +
//
//			"INNER JOIN sales_staff_temp ss " +
//			"ON sal.company_cd = ss.company_cd " +
//			"AND sal.office_cd = ss.office_cd " +
//			"AND sal.sal_term_id = ss.term_id " +
//			"AND sal.sales_no = ss.sales_no " +
//
//			"WHERE ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " +
//			"AND ss.sales_details_no IS NOT NULL " +
//			"AND NOT EXISTS (" +
//				"SELECT * " +
//				"FROM reservation_temp rv " +
//				"WHERE rv.company_cd = ss.company_cd " +
//				"AND rv.sal_office_cd = ss.office_cd " +
//				"AND rv.sal_term_id = ss.term_id " +
//				"AND rv.sales_no = ss.sales_no) ")
//	public void createStafTemp();
//
//	/**
//	 * スタッフ売上指名フラグ付テンポラリ主キー作成
//	 */
//	@Sql("ALTER TABLE staf_temp " +
//			"ADD CONSTRAINT staf_temp_pkey " +
//			"PRIMARY KEY(company_cd, office_cd, term_id, sales_staff_no, regist_kbn) ")
//	public void createStafTempPkey();
//
//	/**
//	 * スタッフ売上指名フラグ付テンポラリ削除
//	 */
//	@Sql("DROP TABLE staf_temp ")
//	public void deleteStafTemp();

	//技術売上テンポラリ sd_sal_proceeds_temp
	/**
	 * 技術売上テンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE sd_sal_proceeds_temp AS " +
			// 技術売上
			"SELECT " +
				"company_cd, office_cd, term_id, sales_no, ha_user_id, " +
				"COALESCE(SUM(sale_proceeds - sale_proceeds_charge), 0) AS sal_proceeds " +			// 売上金額
			"FROM sales_details_staff_temp " +
			"WHERE sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +			// 売上区分：1(技術)
			"AND sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
			"AND use_kbn = '" + HmConst.USE_KBN_SALE + "' " +						 //コースチケット利用分は除く
			"GROUP BY company_cd, office_cd, term_id, sales_no, ha_user_id ")
	public void createSdSalProceedsTemp();

	/**
	 * 技術売上テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE sd_sal_proceeds_temp " +
			"ADD CONSTRAINT sd_sal_proceeds_temp_pkey " +
			"PRIMARY KEY( company_cd, office_cd, term_id, sales_no, ha_user_id) ")
	public void createSdSalProceedsTempPkey();

	/**
	 * 技術売上テンポラリ削除
	 */
	@Sql("DROP TABLE sd_sal_proceeds_temp ")
	public void deleteSdSalProceedsTemp();

	/**
	 * スタッフ売上指名フラグ付テンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE sort_select_temp AS " +
			//ソートに必要な項目のみのSELECT
			"SELECT " +
				"staff.tenpo_group_no AS thTenpoGroupNo, " +
				"staff.tenpo_group_name AS thTenpoGroupName, " +
				"staff.user_id AS srthHaUserId, " +
				"/*IF cutHaUserNameSize!=null */" +
					"CASE WHEN /*cutHaUserNameSize*/15 < CHAR_LENGTH( staff.ha_user_name ) THEN " +
						"SUBSTR( staff.ha_user_name,1,/*cutHaUserNameSize*/15) || '...' " +
					"ELSE " +
						"COALESCE(staff.ha_user_name, '　') " +
					"END AS srthHaUserCutNameDsp " +
				"--ELSE " +
					"staff.ha_user_name AS srthHaUserCutNameDsp " +
				"/*END*/ , " +
				"COALESCE(SUM(total_sales.total_sale_proceeds),0) AS th_sal_total, " + //総売上
				"COALESCE(SUM(total_sales_ticket.ticket_sales ),0) AS ticket_uriage, " + //チケット売上
				"COALESCE(SUM(total_sales_ticket.ticket_count),0) AS ticket_kyakusu, " + //チケット客数
				"COALESCE(SUM(total_sales_tech.tech_proceeds),0) + COALESCE(SUM(total_sales_ticket.ticket_sales ),0) AS gijutsu_uriage, " + //技術売上
				"COALESCE(SUM(total_sales_sell.sell_proceeds),0) AS tenpan_syahannuki_uriage, " + //店販売上（社販抜き）
				"COALESCE(SUM(company_sales.comp_sale_proceeds),0) AS syahan_uriage, " + //社販売上
				"COALESCE(SUM(total_sales_sell.sell_proceeds),0) + COALESCE(SUM(company_sales.comp_sale_proceeds),0) AS tenpan_uriage, " +//店販売上
				"rank() over(ORDER BY " +
					"COALESCE(SUM(total_sales.total_sale_proceeds),0) DESC, " +//th_sal_total
					"COALESCE(SUM(total_sales_tech.tech_proceeds),0) + COALESCE(SUM(total_sales_ticket.ticket_sales ),0) DESC, " +//gijutsu_uriage
					"COALESCE(SUM(total_sales_sell.sell_proceeds),0) + COALESCE(SUM(company_sales.comp_sale_proceeds),0) DESC, " +//tenpan_uriage
					"staff.user_id ASC" +//srthHaUserId
				") AS ranking_no " +//順位
			"FROM " +
			"( " +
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
									"FROM hansoku_user_of_period   " +
									"WHERE company_cd = /*companyCd*/ " +
									"GROUP BY ha_user_id,company_cd   " +
									") huop2   " +
									"ON   " +
									"huop1.company_cd = huop2.company_cd   " +
									"AND huop1.ha_user_id = huop2.ha_user_id   " +
									"AND huop1.op_start_date = huop2.max_op_start_date   " +
								"WHERE huop1.company_cd = /*companyCd*/ " +
									"/*IF capacity0NonDisplayFlg*/ and huop1.reservation_capacity > 0/*END*/ " +
									"AND EXISTS (   " +
										"SELECT   " +
											"*   " +
										"FROM sales_staff_temp saf   " +

										"INNER JOIN sales_temp sal " +
										"ON sal.company_cd=/*companyCd*/  " +
										"AND  saf.sales_no=sal.sales_no " +
										"AND  saf.office_cd=sal.office_cd " +
										"AND  saf.term_id=sal.sal_term_id " +

										"WHERE huop1.company_cd = saf.company_cd   " +
										"AND huop1.ha_user_id = saf.ha_user_id   " +
										"AND saf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
										"AND saf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
									") " +
								"AND NOT EXISTS(   " +
									"SELECT   " +
										"*   " +
									"FROM hansoku_user hu2   " +
									"WHERE hu2.company_cd = /*companyCd*/ " +
									"AND huop1.ha_user_id = hu2.ha_user_id   " +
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
			") staff " + // スタッフ一覧
			//総売上
			"LEFT JOIN ( " +
				"SELECT " +
					"ss.ha_user_id, COALESCE(SUM(ss.sale_proceeds), 0) AS total_sale_proceeds " +
				"FROM " +
				"( " +
					// 社販以外
					"SELECT " +
						"company_cd, office_cd, term_id, sales_no, ha_user_id, " +
						"COALESCE(SUM(sale_proceeds - sale_proceeds_charge),0) AS sale_proceeds " +
					"FROM " +
						"sales_details_staff_temp " +
					"WHERE " +
						"sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal_company_sales_flag = false " +						// 社販：false
						"AND use_kbn = '" + HmConst.USE_KBN_SALE + "' " + 			//コースチケット利用分は除く
					"GROUP BY company_cd, office_cd, term_id, sales_no, ha_user_id " +
					"UNION ALL " +
					// 社販
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
						"sal.sal_ha_user_id AS ha_user_id, " +
						"COALESCE(SUM(sad.sad_sale_proceeds),0) AS sale_proceeds " +
					"FROM sales_temp sal " +

					"INNER JOIN sales_details_temp sad " +
					"ON sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +

					"WHERE sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true	" +		// 社販：true

					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date, sal.sal_ha_user_id " +
				") ss " +
				"GROUP BY ss.ha_user_id " +
			") total_sales " +
			"ON total_sales.ha_user_id = staff.user_id " +

			//チケット売上、チケット客数
			"LEFT JOIN ( " +
				"SELECT " +
					"salkey.ha_user_id, " +
					"COALESCE(SUM(sd_sale_ticket.sale_ticket), 0) AS ticket_sales " +		// 総チケット売上
					",COALESCE(SUM(sd_ticket_count.ticket_count), 0) AS ticket_count " +	// チケット客数
				"FROM ( " +
					// 売上明細が存在する売上キーを抽出
					"SELECT " +
						"company_cd, office_cd, term_id, sales_no, ha_user_id " +
					"FROM sales_details_staff_temp " +
					// 売上明細が存在すること
					"WHERE sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
					"AND sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +			// 売上区分：1(技術)
					"AND sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
					"AND use_kbn = '" + HmConst.USE_KBN_SALE + "' " +						// コースチケット利用分は除く
					"GROUP BY company_cd, office_cd, term_id, sales_no, ha_user_id " +
				") salkey " +
				"LEFT JOIN " +
				"( " +
					// 総チケット売上
					"SELECT " +
						"company_cd, office_cd, term_id, sales_no, ha_user_id, " +
						"COALESCE(SUM(sale_proceeds - sale_proceeds_charge), 0) AS sale_ticket " +	// 売上金額
					"FROM sales_details_staff_temp " +
					"WHERE sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +				// 返品伝票区分(購入データ) 返品は除く
					"AND sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +					// 売上区分：1(技術)
					"AND sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +			// 販売時チケット区分：0(チケット以外)
					"AND use_kbn = '" + HmConst.USE_KBN_SALE + "' " +								// コースチケット利用分は除く
					"GROUP BY company_cd, office_cd, term_id, sales_no, ha_user_id " +
				") sd_sale_ticket " +
				"ON sd_sale_ticket.company_cd = salkey.company_cd " +
				"AND sd_sale_ticket.office_cd = salkey.office_cd " +
				"AND sd_sale_ticket.term_id = salkey.term_id " +
				"AND sd_sale_ticket.sales_no = salkey.sales_no " +
				"AND sd_sale_ticket.ha_user_id = salkey.ha_user_id " +
				"LEFT JOIN ( " +
					// チケット客数
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
						",salhead.ha_user_id AS ha_user_id " +
						",COALESCE(SUM(sal.sal_head_count), 0) AS ticket_count " +
					"FROM ( " +
						"SELECT " +
							"company_cd, office_cd, term_id, sales_no, ha_user_id " +
						"FROM sales_details_staff_temp " +
						"WHERE sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
						"AND sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
						"AND use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
						"GROUP BY company_cd, office_cd, term_id, sales_no, ha_user_id " +
					") salhead " +

					"INNER JOIN sales_temp sal " +
					"ON salhead.company_cd = sal.company_cd " +
					"AND salhead.office_cd = sal.office_cd " +
					"AND salhead.term_id = sal.sal_term_id " +
					"AND salhead.sales_no = sal.sales_no " +

					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, salhead.ha_user_id " +

				") sd_ticket_count " +
				"ON sd_ticket_count.company_cd = salkey.company_cd " +
				"AND sd_ticket_count.office_cd = salkey.office_cd " +
				"AND sd_ticket_count.sal_term_id = salkey.term_id " +
				"AND sd_ticket_count.sales_no = salkey.sales_no " +
				"AND sd_ticket_count.ha_user_id = salkey.ha_user_id " +

				"GROUP BY salkey.ha_user_id " +
			") total_sales_ticket " +
			"ON total_sales_ticket.ha_user_id = staff.user_id " +

			//技術売上
			"LEFT JOIN ( " +
				"SELECT " +
					"sd_sal_proceeds.ha_user_id, " +
					"COALESCE(SUM(sd_sal_proceeds.sal_proceeds),0) AS tech_proceeds " +	// 総技術売上
				"FROM ( " +

					// 売上明細が存在する売上キーを抽出(チケット販売は除く)
					"SELECT " +
						"company_cd, office_cd, term_id, sales_no " +
					"FROM sales_details_staff_temp " +

					// 売上明細が存在すること
					"WHERE sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
					"AND sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +			// 売上区分：1(技術)
					"AND sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)

					"GROUP BY company_cd, office_cd, term_id, sales_no " +

				") salkey " +
				"LEFT JOIN sd_sal_proceeds_temp sd_sal_proceeds " +
				"ON sd_sal_proceeds.company_cd = salkey.company_cd " +
				"AND sd_sal_proceeds.office_cd = salkey.office_cd " +
				"AND sd_sal_proceeds.term_id = salkey.term_id " +
				"AND sd_sal_proceeds.sales_no = salkey.sales_no " +

				"WHERE sd_sal_proceeds.ha_user_id IS NOT NULL " +

				"GROUP BY sd_sal_proceeds.ha_user_id " +

			") total_sales_tech " +
			"ON total_sales_tech.ha_user_id = staff.user_id " +

			//店販売上（社販抜き）
			"LEFT JOIN ( " +
				"SELECT " +
					"sd_sal_proceeds.ha_user_id, " +
					"COALESCE(SUM(sd_sal_proceeds.sal_proceeds),0) AS sell_proceeds " +		// 総店販売上
				"FROM ( " +

					// 売上明細が存在する売上キーを抽出(社販含む)
					"SELECT " +
						"company_cd, office_cd, term_id, sales_no " +
					"FROM sales_details_staff_temp " +
					"WHERE sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
					"GROUP BY company_cd, office_cd, term_id, sales_no " +
				") salkey " +
				"LEFT JOIN ( " +

					// 店販売上
					"SELECT " +
						"company_cd, office_cd, term_id, sales_no, ha_user_id, " +
						"COALESCE(SUM(sale_proceeds - sale_proceeds_charge), 0) AS sal_proceeds " +				// 売上金額
					"FROM sales_details_staff_temp " +
					"WHERE sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
					"AND use_kbn = '" + HmConst.USE_KBN_SALE + "' " +					//コースチケット利用分は除く
					"GROUP BY company_cd, office_cd, term_id, sales_no, ha_user_id " +

				") sd_sal_proceeds " +
				"ON sd_sal_proceeds.company_cd = salkey.company_cd " +
				"AND sd_sal_proceeds.office_cd = salkey.office_cd " +
				"AND sd_sal_proceeds.term_id = salkey.term_id " +
				"AND sd_sal_proceeds.sales_no = salkey.sales_no " +

				"WHERE sd_sal_proceeds.ha_user_id IS NOT NULL " +

				"GROUP BY sd_sal_proceeds.ha_user_id " +

				") total_sales_sell " +
			"ON total_sales_sell.ha_user_id = staff.user_id " +

			//社販売上
			"LEFT JOIN ( " +
				"SELECT " +
					"comp_sales.ha_user_id, " +
					"COALESCE(SUM(comp_sales.sale_proceeds),0) AS comp_sale_proceeds " +
				"FROM (" +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date, " +
						"sal.sal_ha_user_id AS ha_user_id , " +
						"COALESCE(SUM(sad.sad_sale_proceeds),0) AS sale_proceeds " +
					"FROM sales_temp sal " +

					"INNER JOIN sales_details_temp sad " +
					"ON sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +

					"WHERE sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true	" +		// 社販：true

					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date, sal.sal_ha_user_id " +

				") comp_sales " +
				"GROUP BY comp_sales.ha_user_id " +
			") company_sales " +
			"ON company_sales.ha_user_id = staff.user_id " +

			"GROUP BY staff.tenpo_group_no, staff.tenpo_group_name, staff.user_id, staff.ha_user_name " +

			"ORDER BY th_sal_total DESC, gijutsu_uriage DESC, tenpan_uriage DESC, srthHaUserId ASC  " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments( { "companyCd", "tenpoGroupNo", "cutHaUserNameSize", "haUserGrpCd", "capacity0NonDisplayFlg", "tenpoGroupKbn", "dispCntFrom", "dispCnt" })
	public void createSortSelectTemp(Integer companyCd,Integer tenpoGroupNo, Integer cutHaUserNameSize, String haUserGrpCd,
			boolean capacity0NonDisplayFlg, String tenpoGroupKbn, Integer dispCntFrom, Integer dispCnt);

	/**
	 * スタッフ売上指名フラグ付テンポラリ削除
	 */
	@Sql("DROP TABLE sort_select_temp ")
	public void deleteSortSelectTemp();

	/**
	 * フリー技術売上テンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE total_sales_free_temp AS " +
		"SELECT " +
			"salkey.ha_user_id " +
			",COALESCE(SUM(sd_free_tech.free_tech), 0) AS free_tech " +		// フリー技術売上
			",COALESCE(SUM(sd_free_count.free_count), 0) AS free_count " +	// フリー客数
		"FROM ( " +
			// 売上明細が存在する売上キーを抽出(チケット販売は除く)
			"SELECT " +
				"company_cd, office_cd, term_id, sales_no, ha_user_id " +
			"FROM sales_details_staff_temp " +
			"WHERE sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +			// 売上区分：1(技術)
			"AND sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
			"AND nominate_flg = false " +
			"GROUP BY company_cd, office_cd, term_id, sales_no, ha_user_id " +
		") salkey " +

		"LEFT JOIN ( " +
			// 技術 フリー技術売上
			"SELECT " +
				"company_cd, office_cd, term_id, sales_no, ha_user_id, " +
				"COALESCE(SUM(sale_proceeds - sale_proceeds_charge), 0) AS free_tech " +			// 売上金額
			"FROM sales_details_staff_temp " +
			"WHERE sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal_company_sales_flag = false " + 								// 社販フラグ：false(社販以外)
			"AND sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +			// 売上区分：1(技術)
			"AND sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
			"AND gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
			"AND nominate_flg = false " +
			"GROUP BY company_cd, office_cd, term_id, sales_no, ha_user_id " +

		") sd_free_tech " +
		"ON sd_free_tech.company_cd = salkey.company_cd " +
		"AND sd_free_tech.office_cd = salkey.office_cd " +
		"AND sd_free_tech.term_id = salkey.term_id " +
		"AND sd_free_tech.sales_no = salkey.sales_no " +
		"AND sd_free_tech.ha_user_id = salkey.ha_user_id " +

		"LEFT JOIN ( " +
			// 技術 フリー客数
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
				"salhead.ha_user_id " +
				",COALESCE(SUM(sal.sal_head_count), 0) AS free_count " +
			"FROM ( " +
				"SELECT " +
					"company_cd, office_cd, term_id,  sales_no, ha_user_id " +
				"FROM sales_details_staff_temp " +
				"WHERE sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal_company_sales_flag = false " + 							// 社販フラグ：false(社販以外)
				"AND sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
				"AND nominate_flg = false " +
				"GROUP BY company_cd, office_cd, term_id, sales_no, ha_user_id" +

			") salhead " +

			"INNER JOIN sales_temp sal " +
				"ON salhead.company_cd = sal.company_cd " +
				"AND salhead.office_cd = sal.office_cd " +
				"AND salhead.term_id = sal.sal_term_id " +
				"AND salhead.sales_no = sal.sales_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, salhead.ha_user_id " +

		") sd_free_count " +
		"ON sd_free_count.company_cd = salkey.company_cd " +
		"AND sd_free_count.office_cd = salkey.office_cd " +
		"AND sd_free_count.sal_term_id = salkey.term_id " +
		"AND sd_free_count.sales_no = salkey.sales_no " +
		"AND sd_free_count.ha_user_id = salkey.ha_user_id " +

		"GROUP BY salkey.ha_user_id ")
	public void createTotalSalesFreeTemp();

	/**
	 * フリー技術売上テンポラリ削除
	 */
	@Sql("DROP TABLE total_sales_free_temp ")
	public void deleteTotalSalesFreeTemp();

	//勤怠簿テンポラリ ha_user_attendance_temp
	/**
	 * 勤怠簿テンポラリ作成
	 * @param companyCd 会社コード
	 * @param date 売上計上日
	 * @param rangeFlg 範囲指定フラグ
	 * @param startDate 売上計上開始日
	 * @param endDate 売上計上終了日
	 */
	@Sql("CREATE TEMPORARY TABLE ha_user_attendance_temp AS " +
			"SELECT hua.* FROM ha_user_attendance hua " +
			"WHERE hua.company_cd = /*companyCd*/ " +
			"/*IF rangeFlg == true*/" +		// 範囲指定（月別 ）
				"AND hua.work_day >= /*startDate*/ " +
				"AND hua.work_day <= /*endDate*/ " +
			"--ELSE" +						// 日別
				"AND hua.work_day=/*date*/ " +
			"/*END*/"
		)
	@Arguments( { "companyCd", "date", "rangeFlg", "startDate", "endDate" })
	public void createHaUserAttendanceTemp(Integer companyCd, Timestamp date, boolean rangeFlg, Timestamp startDate, Timestamp endDate);

	/**
	 * 勤怠簿テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE ha_user_attendance_temp " +
			"ADD CONSTRAINT ha_user_attendance_temp_pkey " +
			"PRIMARY KEY(company_cd , ha_user_id, work_day) ")
	public void createHaUserAttendanceTempPkey();

	/**
	 * 勤怠簿テンポラリ削除
	 */
	@Sql("DROP TABLE ha_user_attendance_temp ")
	public void deleteHaUserAttendanceTemp();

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
					"END AS srthHaUserCutNameDsp " +
				"--ELSE " +
					"staff.ha_user_name AS srthHaUserCutNameDsp " +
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
					"COALESCE(SUM(ssds.ticket_sales), 0) - COALESCE(SUM(ssds.ticket_sales_tax), 0) AS ticket_uriage, " +//チケット売上 - 消費税
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					"COALESCE(SUM(ssds.ticket_sales), 0) AS ticket_uriage, " +//チケット売上
				"/*END*/" +
				"COALESCE(SUM(ssds.ticket_sales_count), 0) AS ticket_kyakusu, " +//チケット客数
				"/*IF isZeinuki != null && isZeinuki*/ " +
					"(COALESCE(SUM(ssds.nominate_tech_sales), 0) + COALESCE(SUM(ssds.free_tech_sales), 0) + COALESCE(SUM(ssds.ticket_sales), 0)) " +//技術売上 - 消費税
					" - (COALESCE(SUM(ssds.nominate_tech_sales_tax), 0) + COALESCE(SUM(ssds.free_tech_sales_tax), 0) + COALESCE(SUM(ssds.ticket_sales_tax), 0) )" +
					" AS gijutsu_uriage," +
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					"COALESCE(SUM(ssds.nominate_tech_sales), 0) + COALESCE(SUM(ssds.free_tech_sales), 0) + COALESCE(SUM(ssds.ticket_sales), 0) AS gijutsu_uriage, " +//技術売上
				"/*END*/" +

				"/*IF isZeinuki != null && isZeinuki*/ " +
					"COALESCE(SUM(ssds.store_sell_sales), 0) - COALESCE(SUM(ssds.store_sell_sales_tax), 0) AS tenpan_syahannuki_uriage, " +//店販売上（社販抜き） - 消費税
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					"COALESCE(SUM(ssds.store_sell_sales), 0) AS tenpan_syahannuki_uriage, " +//店販売上（社販抜き）
				"/*END*/" +
				"/*IF isZeinuki != null && isZeinuki*/ " +
					"COALESCE(SUM(ssds.company_sales), 0) - COALESCE(SUM(ssds.company_sales_tax), 0) AS syahan_uriage, " +//社販売上 - 消費税
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					"COALESCE(SUM(ssds.company_sales), 0) AS syahan_uriage, " +//社販売上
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
				"COALESCE(SUM(ssds.store_sell_count), 0) AS tenpan_syahannuki_kyakusu, " + //店販客数（社販抜き）
				"COALESCE(SUM(ssds.company_sales_count), 0) AS syahan_konyusyasu, " + //社販購入者数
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
				"/*IF isZeinuki != null && isZeinuki*/ " +
					"COALESCE(SUM(ssds.entrance_price_sales), 0) - COALESCE(SUM(ssds.entrance_price_sales_tax), 0) AS nyukaikin_uriage, " + //入会金売上 - 消費税
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					"COALESCE(SUM(ssds.entrance_price_sales), 0) AS nyukaikin_uriage, " + //入会金売上
				"/*END*/" +

				"/*IF isZeinuki != null && isZeinuki*/ " +
					"COALESCE(SUM(ssds.cancellation_price_sales), 0) - COALESCE(SUM(ssds.cancellation_price_sales_tax), 0) AS cancellation_fee, " + //解約料 - 消費税
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/ " +
					"COALESCE(SUM(ssds.cancellation_price_sales), 0) AS cancellation_fee, " + //解約料
				"/*END*/" +
				"COALESCE(SUM(ssds.main_tantou_count), 0) AS main_tantou_count, " + //主担当者数
				"COALESCE(SUM(ssds.nominate_count), 0) AS nominate_count, " + //指名客数
				"COALESCE(SUM(ssds.work_point_total), 0) AS score, " + //スコア
				//勤怠簿関連のデータ(勤怠管理)
				"to_char(COALESCE(date_part('hour', user_attendance.work_start_time),0),'999') AS work_start_time_hour_disp, " + //出勤時間(時)
				"to_char(COALESCE(date_part('minute', user_attendance.work_start_time),0),'09') AS work_start_time_minute_disp, " + //出勤時間(分)
				"to_char(COALESCE(date_part('hour', user_attendance.work_end_time),0),'999') AS work_end_time_hour_disp, " + //退勤時間(時)
				"to_char(COALESCE(date_part('minute', user_attendance.work_end_time),0),'09') AS work_end_time_minute_disp, " + //退勤時間(分)
				"to_char((COALESCE(user_attendance.work_time,0) / 60),'999') AS work_time_hour_disp, " + //実働時間(時)
				"to_char((COALESCE(user_attendance.work_time,0) % 60),'09') AS work_time_minute_disp, " + //実働時間(分)
				"to_char((COALESCE(user_attendance.rest_time,0) / 60),'999') AS rest_time_hour_disp, " + //休憩時間(時)
				"to_char((COALESCE(user_attendance.rest_time,0) % 60),'09') AS rest_time_minute_disp, " + //休憩時間(分)
				"to_char((COALESCE(user_attendance.overtime_work,0) / 60),'999') AS overtime_work_hour_disp, " + //残業時間(時)
				"to_char((COALESCE(user_attendance.overtime_work,0) % 60),'09') AS overtime_work_minute_disp, " + //残業時間(分)
				"to_char((COALESCE(user_attendance.other_time,0) / 60),'999') AS other_time_hour_disp, " + //折衝・その他時間(時)
				"to_char((COALESCE(user_attendance.other_time,0) % 60),'09') AS other_time_minute_disp, " + //折衝・その他時間(分)
				"COALESCE(tgm.ofShortName, staff.tenpo_group_name) AS tenpo_group_name_disp " +
				",COALESCE(SUM(sctd.sale_proceeds), 0) AS ticketUsed " + //チケット利用額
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
				",COALESCE(SUM(ssds.work_time), 0) AS work_time " + //実働時間（分）
				",COALESCE(SUM(ssds.working_mins), 0) AS working_mins " + //施術時間（分）
				",COALESCE(SUM(ssds.working_count), 0) AS working_count " + //施術回数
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
						"AND sal.sal_open_date BETWEEN to_date(/*startOpenDate*/, 'yyyymmdd') AND to_date(/*endOpenDate*/, 'yyyymmdd') " +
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
			"LEFT JOIN ( " +
				"SELECT " +
					"tgm1.tenpo_group_no, " +
					"of.of_s_name AS ofShortName " +
				"FROM " +
					"tenpo_group_mapping tgm1 " +
				"INNER JOIN office of " +
				"ON tgm1.office_cd = of.office_cd " +
				"INNER JOIN tenpo_group tg " +
				"ON tgm1.tenpo_group_no = tg.tenpo_group_no " +
				"WHERE " +
					"tgm1.company_cd = /*companyCd*/staff.tenpo_group_no " +
				"AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
			") tgm " +
			"ON tgm.tenpo_group_no = staff.tenpo_group_no " +

			"LEFT JOIN ( " +
				"SELECT " +
					"ssds.company_cd, " +
					"ssds.ha_user_id, " +
					"SUM(COALESCE(ssds.cancellation_price_sales, 0)) AS cancellation_price_sales, " +
					"SUM(COALESCE(ssds.cancellation_price_sales_tax, 0)) AS cancellation_price_sales_tax, " +
					"SUM(COALESCE(ssds.company_sales, 0)) AS company_sales, " +
					"SUM(COALESCE(ssds.company_sales_count, 0)) AS company_sales_count, " +
					"SUM(COALESCE(ssds.company_sales_tax, 0)) AS company_sales_tax, " +
					"SUM(COALESCE(ssds.entrance_price_sales, 0)) AS entrance_price_sales, " +
					"SUM(COALESCE(ssds.entrance_price_sales_tax, 0)) AS entrance_price_sales_tax, " +
					"SUM(COALESCE(ssds.free_tech_count, 0)) AS free_tech_count, " +
					"SUM(COALESCE(ssds.free_tech_sales, 0)) AS free_tech_sales, " +
					"SUM(COALESCE(ssds.free_tech_sales_tax, 0)) AS free_tech_sales_tax, " +
					"SUM(COALESCE(ssds.main_tantou_count, 0)) AS main_tantou_count, " +
					"SUM(COALESCE(ssds.nominate_count, 0)) AS nominate_count, " +
					"SUM(COALESCE(ssds.nominate_sales, 0)) AS nominate_sales, " +
					"SUM(COALESCE(ssds.nominate_sales_tax, 0)) AS nominate_sales_tax, " +
					"SUM(COALESCE(ssds.nominate_tech_count, 0)) AS nominate_tech_count, " +
					"SUM(COALESCE(ssds.nominate_tech_sales, 0)) AS nominate_tech_sales, " +
					"SUM(COALESCE(ssds.nominate_tech_sales_tax, 0)) AS nominate_tech_sales_tax, " +
					"SUM(COALESCE(ssds.sales_visitor_count, 0)) AS sales_visitor_count, " +
					"SUM(COALESCE(ssds.store_sell_count, 0)) AS store_sell_count, " +
					"SUM(COALESCE(ssds.store_sell_sales, 0)) AS store_sell_sales, " +
					"SUM(COALESCE(ssds.store_sell_sales_tax, 0)) AS store_sell_sales_tax, " +
					"SUM(COALESCE(ssds.tech_ticket_sell_count, 0)) AS tech_ticket_sell_count, " +
					"SUM(COALESCE(ssds.ticket_sales, 0)) AS ticket_sales, " +
					"SUM(COALESCE(ssds.ticket_sales_count, 0)) AS ticket_sales_count, " +
					"SUM(COALESCE(ssds.ticket_sales_tax, 0)) AS ticket_sales_tax, " +
					"SUM(COALESCE(ssds.total_sales, 0)) AS total_sales, " +
					"SUM(COALESCE(ssds.total_sales_tax, 0)) AS total_sales_tax, " +
					"SUM(COALESCE(work_point_total, 0)) AS work_point_total, " +
					"SUM(COALESCE(man_sales, 0)) AS man_sales, " +
					"SUM(COALESCE(man_count, 0)) AS man_count, " +
					"SUM(COALESCE(woman_sales, 0)) AS woman_sales, " +
					"SUM(COALESCE(woman_count, 0)) AS woman_count, " +
					"SUM(COALESCE(other_sales, 0)) AS other_sales, " +
					"SUM(COALESCE(other_count, 0)) AS other_count, " +
					"SUM(COALESCE(charge_tickets_used, 0)) AS charge_tickets_used, " +
					"SUM(COALESCE(course_tickets_used, 0)) AS course_tickets_used, " +
					"SUM(COALESCE(visit_first_sales, 0)) AS visit_first_sales, " +
					"SUM(COALESCE(visit_first_count, 0)) AS visit_first_count, " +
					"SUM(COALESCE(visit_second_sales, 0)) AS visit_second_sales, " +
					"SUM(COALESCE(visit_second_count, 0)) AS visit_second_count, " +
					"SUM(COALESCE(visit_fix_sales, 0)) AS visit_fix_sales, " +
					"SUM(COALESCE(visit_fix_count, 0)) AS visit_fix_count, " +
					"SUM(COALESCE(visit_silence_sales, 0)) AS visit_silence_sales, " +
					"SUM(COALESCE(visit_silence_count, 0)) AS visit_silence_count " +
				"/*IF isZeinuki != null && isZeinuki*/ " +
					",SUM(COALESCE(man_sales_tax, 0)) AS man_sales_tax" +
					",SUM(COALESCE(woman_sales_tax, 0)) AS woman_sales_tax" +
					",SUM(COALESCE(other_sales_tax, 0)) AS other_sales_tax" +
					",SUM(COALESCE(visit_first_sales_tax, 0)) AS visit_first_sales_tax" +
					",SUM(COALESCE(visit_second_sales_tax, 0)) AS visit_second_sales_tax" +
					",SUM(COALESCE(visit_fix_sales_tax, 0)) AS visit_fix_sales_tax" +
					",SUM(COALESCE(visit_silence_sales_tax, 0)) AS visit_silence_sales_tax" +
					" " +
				"/*END*/" +
				",SUM(COALESCE(work_time, 0)) AS work_time " +
				",SUM(COALESCE(working_mins, 0)) AS working_mins " +
				",SUM(COALESCE(working_count, 0)) AS working_count " +
				"FROM sales_staff_daily_summary ssds " +								//他店舗での売上も含める
				"WHERE ssds.company_cd = /*companyCd*/ " +
				"AND ssds.open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
//				"AND EXISTS ( " +
//					"SELECT 1 " +
//					"FROM tenpo_group_mapping tgm " +
//					"WHERE tgm.company_cd = /*companyCd*/ " +
//					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
//					"AND tgm.company_cd = ssds.company_cd " +
//					"AND tgm.office_cd = ssds.office_cd " +
//				") " +
				"GROUP BY ssds.company_cd, ssds.ha_user_id " +
			") ssds " +
			"ON staff.company_cd = ssds.company_cd " +
			"AND staff.user_id = ssds.ha_user_id " +

			//勤怠簿(勤怠管理)
			"LEFT JOIN ( " +
				"SELECT " +
					"hua.ha_user_id, " +
					//勤怠簿関連のデータ(勤怠管理)
					"MAX(hua.work_start_time) AS work_start_time, " + //出勤時間
					"MAX(hua.work_end_time) AS work_end_time, " + //退勤時間
					"SUM(hua.work_time) AS work_time, " + //実働時間
					"SUM(hua.rest_time) AS rest_time, " + //休憩時間
					"SUM(hua.overtime_work) AS overtime_work, " + //残業時間
					"SUM(hua.other_time) AS other_time " + //折衝・その他時間
				"FROM " +
					"ha_user_attendance hua " +
				"WHERE " +
					"hua.company_cd = /*companyCd*/ " +
					"AND hua.work_day BETWEEN to_date(/*startOpenDate*/, 'yyyymmdd') AND to_date(/*endOpenDate*/, 'yyyymmdd') " +
				"GROUP BY " +
					"hua.ha_user_id " +
			") user_attendance " +
			"ON " +
				"staff.user_id = user_attendance.ha_user_id " +
			// チケット利用
			"LEFT OUTER JOIN (" +
				"SELECT " +
				"   sctd.company_cd " +
				"  ,s.sal_ha_user_id AS user_id " +
				"  ,SUM(sctd.sale_proceeds) AS sale_proceeds " +
				"FROM " +
				"  sales_course_tickets_details sctd " +
				"INNER JOIN sales s ON " +
				"  sctd.company_cd = s.company_cd " +
				"AND sctd.used_office_cd = s.office_cd " +
				"AND sctd.used_term_id = s.sal_term_id " +
				"AND sctd.used_sales_no = s.sales_no " +
				"WHERE " +
				"  sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
				" AND sctd.used_date BETWEEN to_timestamp(/*startOpenDate*/, 'yyyymmdd') AND to_timestamp(/*endOpenDate*/, 'yyyymmdd') " +
				"GROUP BY " +
				"  sctd.company_cd " +
				" ,s.sal_ha_user_id " +
			") sctd ON " +
			"  staff.user_id = sctd.user_id " +
			"AND staff.company_cd = sctd.company_cd " +
			"GROUP BY " +
				"staff.tenpo_group_no, " +
				"staff.tenpo_group_name, " +
				"staff.user_id, " +
				"staff.ha_user_name, " +
				"user_attendance.work_start_time, " +
				"user_attendance.work_end_time, " +
				"user_attendance.work_time, " +
				"user_attendance.rest_time, " +
				"user_attendance.overtime_work, " +
				"user_attendance.other_time, " +
				"COALESCE(tgm.ofShortName, staff.tenpo_group_name) " +
			"ORDER BY ranking_no ASC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "companyCd", "tenpoGroupNo", "cutHaUserNameSize", "haUserGrpCd", "capacity0NonDisplayFlg", "tenpoGroupKbn", "startOpenDate", "endOpenDate", "dispCntFrom", "dispCnt", "isZeinuki" })
	public List<SalesResultsTantouHikakuDto> selectSalesResultsTantouList2(Integer companyCd,Integer tenpoGroupNo, Integer cutHaUserNameSize, String haUserGrpCd,
			boolean capacity0NonDisplayFlg, String tenpoGroupKbn, String startOpenDate, String endOpenDate, Integer dispCntFrom, Integer dispCnt, boolean isZeinuki);

	/**
	 * 担当者別再来店売上集計
	 * @param companyCd		会社コード
	 * @param officeCd		店舗コード
	 * @param startOpenDate	開始営業日
	 * @param endOpenDate	終了営業日
	 * @return 集計結果
	 */
	@Sql(
			"SELECT " +
			"  CASE WHEN visit_count = 1 THEN sal_ha_user_id ELSE prev_ha_user_id END AS ha_user_id " +
			"/*IF isZeinuki != null && isZeinuki*/ " +
			"  ,SUM(CASE WHEN visit_count = 1 THEN sal_sale_proceeds - sal_consumption_tax ELSE 0 END) AS shinkiUriage " +
			"  ,SUM(CASE WHEN visit_count = 2 THEN sal_sale_proceeds - sal_consumption_tax ELSE 0 END) AS sairaiUriage " +
			"  ,SUM(CASE WHEN visit_count > 2 THEN sal_sale_proceeds - sal_consumption_tax ELSE 0 END) AS koteiUriage " +
			"/*END*/" +
			"/*IF isZeinuki == null || !isZeinuki*/ " +
			"  ,SUM(CASE WHEN visit_count = 1 THEN sal_sale_proceeds ELSE 0 END) AS shinkiUriage " +
			"  ,SUM(CASE WHEN visit_count = 2 THEN sal_sale_proceeds ELSE 0 END) AS sairaiUriage " +
			"  ,SUM(CASE WHEN visit_count > 2 THEN sal_sale_proceeds ELSE 0 END) AS koteiUriage " +
			"/*END*/" +
			"FROM ( " +

			"SELECT " +
			"  s1.company_cd, s1.office_cd, s1.sal_term_id, s1.sales_no, s1.sal_kaiin_no, s1.sal_open_date, s1.sal_sales_date " +
			"  ,s1.sal_ha_user_id " +
			"  ,get_prev_ha_user_id(s1.company_cd, s1.office_cd, s1.sal_kaiin_no, s1.sal_open_date, s1.sal_sales_date) AS prev_ha_user_id " +
			"  ,get_visit_count(s1.company_cd, s1.office_cd, s1.sal_kaiin_no, s1.sal_open_date, s1.sal_sales_date) AS visit_count " +
			"  ,s1.sal_sale_proceeds, s1.sal_consumption_tax, s1.sal_group_no " +
			"FROM hmma02103_stask_sales_temp s1 " +
			"WHERE s1.company_cd = /*companyCd*/ " +
			"AND s1.office_cd = /*officeCd*/ " +
			"AND s1.sal_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"AND s1.sal_returned_resheet_no = 0 " +

			"AND NOT EXISTS ( " +
			"  SELECT * FROM sales s2 " +
			"  WHERE s1.company_cd = s2.company_cd " +
			"  AND s1.office_cd = s2.sal_returned_office_cd " +
			"  AND s1.sal_term_id = s2.sal_returned_term_id " +
			"  AND s1.sales_no = s2.sal_returned_resheet_no " +
			"  AND s1.sal_kaiin_no = s2.sal_kaiin_no) " +

			"AND NOT EXISTS ( " +
			"  SELECT * FROM sales s2 " +
			"  WHERE s1.company_cd = s2.company_cd " +
			"  AND s1.office_cd = s2.sal_returned_office_cd " +
			"  AND s1.sal_term_id = s2.sal_returned_term_id " +
			"  AND s1.sal_group_no = s2.sal_group_no " +
			"  AND s1.sal_kaiin_no = s2.sal_kaiin_no " +
			"  AND s1.sales_no != s2.sales_no) " +

			"ORDER BY company_cd, office_cd, sal_term_id, sales_no, sal_kaiin_no, sal_open_date ) ss " +
			"GROUP BY ha_user_id " +
			"ORDER BY ha_user_id;"
		)
	@Arguments( { "companyCd", "officeCd", "startOpenDate", "endOpenDate", "isZeinuki" })
	public List<Map<String, Object>> selectRaitenUriage(Integer companyCd, Integer officeCd, Date startOpenDate,Date endOpenDate, boolean isZeinuki);

	/**
	 * 指定期間で使用された割引券のリスト(集約)
	 * @param companyCd			会社コード
	 * @param officeCd			店舗コード
	 * @param startOpenDate		開始営業日
	 * @param endOpenDate		終了営業日
	 * @param discountTicketSyu	割引種別(1:合計、2:商品)
	 * @return 使用割引券リスト
	 */
	@Sql(
			"SELECT " +
			"	pdt.discount_ticket_id, " +
			"	pdt.discount_ticket_title " +
			"FROM " +
			"	sales sal " +

			"INNER JOIN sales_details sad " +
			"ON  sad.company_cd  = sal.company_cd " +
			"AND sad.office_cd   = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sales_no    = sal.sales_no " +

			"INNER JOIN sales_staff staf " +
			"ON  staf.company_cd       = sal.company_cd " +
			"AND staf.office_cd        = sal.office_cd " +
			"AND staf.term_id          = sal.sal_term_id " +
			"AND staf.sales_no         = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +

			"INNER JOIN p_discount_ticket pdt " +
			"ON  sal.company_cd          = pdt.company_cd " +
			"AND sal.office_cd           = pdt.office_cd " +
			"AND sal.sal_term_id         = pdt.term_id " +
			"AND sal.sales_no            = pdt.sales_no " +
			"AND pdt.discount_ticket_syu = /*discountTicketSyu*/ " +

			"WHERE " +
			"	 sal.company_cd             = /*companyCd*/ " +
			"AND sal.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +									// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date    BETWEEN to_timestamp(/*startOpenDate*/, 'yyyymmdd') AND to_timestamp(/*endOpenDate*/, 'yyyymmdd') " +

			"GROUP BY " +
			"	pdt.discount_ticket_id, " +
			"	pdt.discount_ticket_title " +

			"HAVING " +
			"	SUM(pdt.discount_ticket_all) <> 0 " +

			"ORDER BY " +
			"	pdt.discount_ticket_id "
		)
	@Arguments( { "companyCd", "startOpenDate", "endOpenDate", "discountTicketSyu" })
	public List<DiscountTicketDto> selectDiscountTicketList(Integer companyCd, String startOpenDate,String endOpenDate, String discountTicketSyu);

	/**
	 * 指定期間で使用された割引券(商品)の件数・金額(集計)
	 * @param companyCd			会社コード
	 * @param startOpenDate		開始営業日
	 * @param endOpenDate		終了営業日
	 * @param haUserId			販促ユーザーID
	 * @param discountTicketId	割引券ID
	 * @return 使用割引券(合計)の件数・金額
	 */
	@Sql(
			"WITH " +
			"  Base As ( " +
			"    SELECT DISTINCT " +
			"      sd.company_cd, " +
			"      sd.office_cd, " +
			"      sd.sad_term_id, " +
			"      sd.sales_no, " +
			"      sd.sales_details_no, " +
			"      ss.allotment_rate, " +
			"      s.sal_head_count, " +
			"      ss.ha_user_id, " +
			"	   s.sal_consumption_tax_rate "+
			"    FROM " +
			"      sales s " +

			"    INNER JOIN " +
			"      sales_details sd " +
			"    ON " +
			"      s.company_cd  = sd.company_cd " +
			"    AND " +
			"      s.office_cd   = sd.office_cd " +
			"    AND " +
			"      s.sal_term_id = sd.sad_term_id " +
			"    AND " +
			"      s.sales_no    = sd.sales_no " +

			"    INNER JOIN " +
			"      sales_staff ss " +
			"    ON " +
			"      sd.company_cd       = ss.company_cd " +
			"    AND " +
			"      sd.office_cd        = ss.office_cd " +
			"    AND " +
			"      sd.sad_term_id      = ss.term_id " +
			"    AND " +
			"      sd.sales_no         = ss.sales_no " +
			"    AND " +
			"      sd.sales_details_no = ss.sales_details_no " +
			"    AND " +
			"    /*IF haUserIdList != null && haUserIdList.size() > 0*/  " +
			"      ss.ha_user_id       IN /*haUserIdList*/('user1', 'user2') " +
			"    --ELSE " +
			"      ss.ha_user_id       IN ('user1') " +
			"    /*END*/ " +

			"    WHERE " +
			"      s.company_cd             = /*companyCd*/ " +
			"    AND " +
			"      s.sal_open_date    BETWEEN to_timestamp(/*startOpenDate*/, 'yyyymmdd') AND to_timestamp(/*endOpenDate*/, 'yyyymmdd') " + // 指定日付ごとに検索を行う
			"    AND " +
			"      s.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"    AND " +
			"      s.sal_company_sales_flag = false " + 								// 社販フラグ：false(社販以外)
		//	"    AND " +
		//	"      ss.sale_proceeds        <> 0 " +										// 商品金額全て割り引かれていたら対象外になってしまうので削除
			") " +
			"SELECT " +
			"  hu.ha_user_id AS srdtg_ha_user_id, " +
			"  pdtb.discount_ticket_id, " +
			"  COALESCE(tbl.discount_ticket_goods_sum_cnt, 0) AS discount_ticket_goods_sum_cnt, " +
			"  COALESCE(tbl.discount_ticket_goods_sum_price, 0) AS discount_ticket_goods_sum_price " +
			"FROM hansoku_user hu " +
			"LEFT JOIN ( " +
			"  SELECT " +
			"    s.company_cd, " +
			"    pdt.discount_ticket_id " +
			"  FROM sales s   " +
			"  INNER JOIN p_discount_ticket pdt   " +
			"  ON   " +
			"    s.company_cd = pdt.company_cd " +
			"    AND s.office_cd = pdt.office_cd " +
			"    AND s.sal_term_id = pdt.term_id " +
			"    AND s.sales_no = pdt.sales_no " +
			"  WHERE   " +
			"    s.company_cd = /*companyCd*/ " +
			"    AND s.sal_open_date BETWEEN to_timestamp(/*startOpenDate*/, 'yyyymmdd') AND to_timestamp(/*endOpenDate*/, 'yyyymmdd') " +
			"    /*IF discountTicketIdList != null && discountTicketIdList.size() > 0*/ " +
			"    AND pdt.discount_ticket_id IN /*discountTicketIdList*/(0, 1) " +
			"    --ELSE " +
			"    AND pdt.discount_ticket_id IN ( 0 ) " +
			"   /*END*/ " +
			"  GROUP BY s.company_cd, pdt.discount_ticket_id " +
			") pdtb " +
			"ON   " +
			"hu.company_cd = pdtb.company_cd     " +
			"LEFT JOIN ( " +
			"SELECT " +
			"  b.company_cd, " +
			"  b.ha_user_id AS srdtg_ha_user_id, " +
			"  pdt.discount_ticket_id, " +
			"  SUM(c.sal_head_count) AS discount_ticket_goods_sum_cnt, " +
			"/*IF dispZeinuki == null || !dispZeinuki*/" +
			"  SUM(ROUND(pdt.discount_ticket_all::DECIMAL * b.allotment_rate::DECIMAL, 0)) AS discount_ticket_goods_sum_price " +
			"/*END*/ " +
			"/*IF dispZeinuki != null && dispZeinuki*/" +
			"  SUM(ROUND((pdt.discount_ticket_all::DECIMAL - (pdt.discount_ticket_all::DECIMAL / (1 + b.sal_consumption_tax_rate::DECIMAL))) * b.allotment_rate::DECIMAL, 0)) " +
			"AS discount_ticket_goods_sum_price " +
			"/*END*/" +
			"FROM " +
			"  Base b " +

			"INNER JOIN " +
			"  (SELECT DISTINCT " +
			"     company_cd, " +
			"     office_cd, " +
			"     sad_term_id, " +
			"     sales_no, " +
			"     sal_head_count " +
			"   FROM " +
			"     Base) c " +
			"ON " +
			"  b.company_cd  = c.company_cd " +
			"AND " +
			"  b.office_cd   = c.office_cd " +
			"AND " +
			"  b.sad_term_id = c.sad_term_id " +
			"AND " +
			"  b.sales_no    = c.sales_no " +

			"INNER JOIN " +
			"  p_discount_ticket pdt " +
			"ON " +
			"  b.company_cd            = pdt.company_cd " +
			"AND " +
			"  b.office_cd             = pdt.office_cd " +
			"AND " +
			"  b.sad_term_id           = pdt.term_id " +
			"AND " +
			"  b.sales_no              = pdt.sales_no " +
			"AND " +
			"  b.sales_details_no      = pdt.sales_details_no " +
			"AND " +
			"  pdt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_GOODS + "' " +  // 割引種別：商品
			"AND " +
			"/*IF discountTicketIdList != null && discountTicketIdList.size() > 0*/ " +
			"  pdt.discount_ticket_id  IN /*discountTicketIdList*/(0, 1) " +
			"--ELSE " +
			"  pdt.discount_ticket_id  IN ( 0 ) " +
			"/*END*/ " +

			"GROUP BY " +
			"  b.company_cd, srdtg_ha_user_id, pdt.discount_ticket_id " +
			") tbl " +
			"ON tbl.company_cd = hu.company_cd " +
			"AND tbl.srdtg_ha_user_id = hu.ha_user_id " +
			"AND tbl.discount_ticket_id = pdtb.discount_ticket_id " +
			"WHERE hu.company_cd = /*companyCd*/ " +
			"/*IF haUserIdList != null && haUserIdList.size() > 0*/ " +
			"AND hu.ha_user_id IN /*haUserIdList*/('user1', 'user2') " +
			"--ELSE " +
			"AND hu.ha_user_id IN ('') " +
			"/*END*/ " +
			"AND pdtb.discount_ticket_id IS NOT NULL " +
			"ORDER BY  srdtg_ha_user_id, discount_ticket_id "
		)
	@Arguments( { "companyCd", "startOpenDate", "endOpenDate", "haUserIdList", "discountTicketIdList" ,"dispZeinuki"})
	public List<SalesReportDiscountTicketGoodsExpDto> selectDiscountTicketGoodsCountAndPrice(Integer companyCd, String startOpenDate,String endOpenDate, List<String> haUserIdList, List<Integer> discountTicketIdList,boolean dispZeinuki);


	/**
	 * 指定期間で使用された割引券(商品)の件数・金額(集計)
	 * @param companyCd			会社コード
	 * @param startOpenDate		開始営業日
	 * @param endOpenDate		終了営業日
	 * @param haUserId			販促ユーザーID
	 * @param discountTicketId	割引券ID
	 * @return 使用割引券(合計)の件数・金額
	 */
	@Sql(
			"SELECT " +
			"  hu.ha_user_id AS srdtg_ha_user_id, " +
			"  pdtb.discount_ticket_id, " +
			"  COALESCE(tbl.discount_ticket_goods_sum_cnt, 0) AS discount_ticket_goods_sum_cnt, " +
			"  /*IF dispZeinuki == null || !dispZeinuki*/" +
			"  COALESCE(tbl.discount_ticket_goods_sum_price, 0) AS discount_ticket_goods_sum_price " +
			"  /*END*/ " +
			"  /*IF dispZeinuki != null && dispZeinuki*/" +
			"  COALESCE(tbl.discount_ticket_goods_sum_price_zn, 0) AS discount_ticket_goods_sum_price " +
			"  /*END*/" +
			"FROM hansoku_user hu " +
			"LEFT JOIN ( " +
			"  SELECT " +
			"    s.company_cd, " +
			"    pdt.discount_ticket_id, " +
			"    tochar(s.sal_open_date, 'yyyyMM01') AS sal_open_date " +
			"  FROM sales s   " +
			"  INNER JOIN p_discount_ticket pdt   " +
			"  ON s.company_cd = pdt.company_cd " +
			"  AND s.office_cd = pdt.office_cd " +
			"  AND s.sal_term_id = pdt.term_id " +
			"  AND s.sales_no = pdt.sales_no " +
			"  GROUP BY s.company_cd, pdt.discount_ticket_id, tochar(s.sal_open_date, 'yyyyMM01') " +
			") pdtb " +
			"ON hu.company_cd = pdtb.company_cd " +
			"AND pdtb.company_cd = /*companyCd*/ " +
			"AND pdtb.sal_open_date = /*openMonth*/ " +
			"/*IF discountTicketIdList != null && discountTicketIdList.size() > 0*/ " +
			"AND pdtb.discount_ticket_id IN /*discountTicketIdList*/(0, 1) " +
			"--ELSE " +
			"AND pdtb.discount_ticket_id IN ( 0 ) " +
			"/*END*/ " +
			"LEFT JOIN v_discount_ticket_goods_sum tbl " +
			"ON tbl.company_cd = hu.company_cd " +
			"AND tbl.srdtg_ha_user_id = hu.ha_user_id " +
			"AND tbl.discount_ticket_id = pdtb.discount_ticket_id " +
			"AND tbl.company_cd = /*companyCd*/ " +
			"AND tbl.sal_open_date = /*openMonth*/ " +
			"/*IF discountTicketIdList != null && discountTicketIdList.size() > 0*/ " +
			"AND tbl.discount_ticket_id IN /*discountTicketIdList*/(0, 1) " +
			"--ELSE " +
			"AND tbl.discount_ticket_id IN ( 0 ) " +
			"/*END*/ " +
			"WHERE hu.company_cd = /*companyCd*/ " +
			"/*IF haUserIdList != null && haUserIdList.size() > 0*/ " +
			"AND hu.ha_user_id IN /*haUserIdList*/('user1', 'user2') " +
			"--ELSE " +
			"AND hu.ha_user_id IN ('') " +
			"/*END*/ " +
			"AND pdtb.discount_ticket_id IS NOT NULL " +
			"ORDER BY  srdtg_ha_user_id, discount_ticket_id "
		)
	@Arguments( { "companyCd", "openMonth", "haUserIdList", "discountTicketIdList" ,"dispZeinuki"})
	public List<SalesReportDiscountTicketGoodsExpDto> selectDiscountTicketGoodsCountAndPriceMonth(Integer companyCd, String openMonth, List<String> haUserIdList, List<Integer> discountTicketIdList,boolean dispZeinuki);

	/**
	 * 指定期間で使用された割引券(合計)の件数・金額(集計)
	 * @param companyCd			会社コード
	 * @param startOpenDate		開始営業日
	 * @param endOpenDate		終了営業日
	 * @param haUserId			販促ユーザーID
	 * @param discountTicketId	割引券ID
	 * @return 使用割引券(合計)の件数・金額
	 */
	@Sql(
		"WITH " +
		// 土台
		"  Base AS ( " +
		"SELECT " +
		"  company_cd, " +
		"  office_cd, " +
		"  sal_term_id, " +
		"  sales_no, " +
		"  sal_group_no, " +
		"  sal_head_count " +
		"FROM " +
		"  sales sal " +
		"WHERE " +
		"  sal.company_cd             = /*companyCd*/ " +
		"AND " +
		"  sal.sal_open_date    BETWEEN to_timestamp(/*startOpenDate*/, 'yyyymmdd') AND to_timestamp(/*endOpenDate*/, 'yyyymmdd') " +
		"AND " +
		"  sal.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
		"AND " +
		"  sal.sal_company_sales_flag = false " +								// 社販フラグ：false(社販以外)
		"), " +
		// 組番号で集約
		"  Grp AS ( " +
		"SELECT DISTINCT " +
		"  company_cd, " +
		"  office_cd, " +
		"  sal_term_id, " +
		"  sal_group_no " +
		"FROM " +
		"  Base " +
		"), " +
		// 組番号単位で売上を集計
		"  SumGrp AS ( " +
		"SELECT " +
		"  s.company_cd, " +
		"  s.office_cd, " +
		"  s.sal_term_id, " +
		"  s.sal_group_no, " +
		"  SUM(ss.sale_proceeds) AS sum_grp " +
		"FROM " +
		"  Grp g " +
		"INNER JOIN " +
		"  sales s " +
		"ON " +
		"  g.company_cd   = s.company_cd " +
		"AND " +
		"  g.office_cd    = s.office_cd " +
		"AND " +
		"  g.sal_term_id  = s.sal_term_id " +
		"AND " +
		"  g.sal_group_no = s.sal_group_no " +
		"INNER JOIN " +
		"  sales_staff ss " +
		"ON ss.company_cd = /*companyCd*/ " +
		"AND " +
		"  s.company_cd  = ss.company_cd " +
		"AND " +
		"  s.office_cd   = ss.office_cd " +
		"AND " +
		"  s.sal_term_id = ss.term_id " +
		"AND " +
		"  s.sales_no    = ss.sales_no " +
		"GROUP BY " +
		"  s.company_cd, " +
		"  s.office_cd, " +
		"  s.sal_term_id, " +
		"  s.sal_group_no " +
		"), " +
		// 組番号・担当者ごとの売上合計を算出
		"  SumGrpUsr AS ( " +
		"SELECT " +
		"  s.company_cd, " +
		"  s.office_cd, " +
		"  s.sal_term_id, " +
		"  s.sal_group_no, " +
		"  ss.ha_user_id, " +
		"  SUM(ss.sale_proceeds) AS sum_grp_usr " +
		"FROM " +
		"  Grp g " +
		"INNER JOIN " +
		"  sales s " +
		"ON " +
		"  g.company_cd   = s.company_cd " +
		"AND " +
		"  g.office_cd    = s.office_cd " +
		"AND " +
		"  g.sal_term_id  = s.sal_term_id " +
		"AND " +
		"  g.sal_group_no = s.sal_group_no " +
		"INNER JOIN " +
		"  sales_staff ss " +
		"ON ss.company_cd = /*companyCd*/ " +
		"AND " +
		"  s.company_cd  = ss.company_cd " +
		"AND " +
		"  s.office_cd   = ss.office_cd " +
		"AND " +
		"  s.sal_term_id = ss.term_id " +
		"AND " +
		"  s.sales_no    = ss.sales_no " +
		"GROUP BY " +
		"  s.company_cd, " +
		"  s.office_cd, " +
		"  s.sal_term_id, " +
		"  s.sal_group_no, " +
		"  ss.ha_user_id " +
		"), " +
		// 組番号単位で指定された特定クーポンの合計金額を集計
		"  Dt AS ( " +
		"SELECT " +
		"  b.company_cd, " +
		"  b.office_cd, " +
		"  b.sal_term_id, " +
		"  b.sal_group_no, " +
		"  pdt.discount_ticket_id, " +
		"  pdt.discount_ticket_no, " +
		"  SUM(CASE " +
		"        WHEN pdt.discount_ticket_all < 0 THEN " +
		"          1 " +
		"        ELSE " +
		"          -1 " +
		"      END) AS Use_Count, " +
		"  SUM(pdt.discount_ticket_all) AS discount_ticket_all " +
		"FROM " +
		"  Base b " +
		"INNER JOIN " +
		"  p_discount_ticket pdt " +
		"ON " +
		"  b.company_cd            = pdt.company_cd " +
		"AND " +
		"  b.office_cd             = pdt.office_cd " +
		"AND " +
		"  b.sal_term_id           = pdt.term_id " +
		"AND " +
		"  b.sales_no              = pdt.sales_no " +
		"AND " +
		"  pdt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL + "' " +
		"AND " +
		"  pdt.sales_details_no    = 0 " +
		"AND " +
		"  pdt.discount_ticket_id  = /*discountTicketId*/ " +
		"GROUP BY " +
		"  b.company_cd, " +
		"  b.office_cd, " +
		"  b.sal_term_id, " +
		"  b.sal_group_no, " +
		"  pdt.discount_ticket_id, " +
		"  pdt.discount_ticket_no " +
		") " +

		"SELECT " +
		"  dt.discount_ticket_id, " +
		"  CASE " +
		"    WHEN ROUND(SUM(dt.discount_ticket_all * (CAST(SumGrpUsr.sum_grp_usr AS DECIMAL) / " +
		"                                            CAST(SumGrp.sum_grp AS DECIMAL))), 0) <> 0 THEN " +
		"      SUM(c.sal_head_count) " +
		"    ELSE " +
		"      0 " +
		"  END AS discount_ticket_total_sum_cnt, " +
		"  ROUND(SUM(dt.discount_ticket_all * (CAST(SumGrpUsr.sum_grp_usr AS DECIMAL) / " +
		"                                      CAST(SumGrp.sum_grp AS DECIMAL))), 0) AS discount_ticket_total_sum_price " +
		"FROM " +
		"  SumGrpUsr " +

		"LEFT JOIN " +
		"  SumGrp " +
		"ON " +
		"  SumGrpUsr.company_cd   = SumGrp.company_cd " +
		"AND " +
		"  SumGrpUsr.office_cd    = SumGrp.office_cd " +
		"AND " +
		"  SumGrpUsr.sal_term_id  = SumGrp.sal_term_id " +
		"AND " +
		"  SumGrpUsr.sal_group_no = SumGrp.sal_group_no " +

		"INNER JOIN " +
		"  dt " +
		"ON " +
		"  SumGrpUsr.company_cd   = dt.company_cd " +
		"AND " +
		"  SumGrpUsr.office_cd    = dt.office_cd " +
		"AND " +
		"  SumGrpUsr.sal_term_id  = dt.sal_term_id " +
		"AND " +
		"  SumGrpUsr.sal_group_no = dt.sal_group_no " +

		"INNER JOIN " +
		"  (SELECT DISTINCT " +
		"     company_cd, " +
		"     office_cd, " +
		"     sal_term_id, " +
	//	"     sales_no, " +		// 複数の売上が集約されるとｎ倍される
		"     sal_group_no, " +
		"     sal_head_count " +
		"   FROM " +
		"     Base) c " +
		"ON " +
		"  SumGrpUsr.company_cd   = c.company_cd " +
		"AND " +
		"  SumGrpUsr.office_cd    = c.office_cd " +
		"AND " +
		"  SumGrpUsr.sal_term_id  = c.sal_term_id " +
		"AND " +
		"  SumGrpUsr.sal_group_no = c.sal_group_no " +

		"WHERE " +
		"  SumGrpUsr.ha_user_id = /*haUserId*/ " +
		"AND " + /* ゼロ割対策 */
		"  COALESCE(SumGrp.sum_grp,0) <> 0 " +

		"GROUP BY " +
		"  dt.discount_ticket_id "
		)
	@Arguments( { "companyCd", "startOpenDate", "endOpenDate", "haUserId", "discountTicketId" })
	public SalesReportDiscountTicketTotalDto selectDiscountTicketTotalCountAndPrice(Integer companyCd, String startOpenDate,String endOpenDate, String haUserId, Integer discountTicketId);

	/**
	 * 指定期間で使用された割引券(合計)の件数・金額(集計)：一時テーブルを生成
	 *
	 * @param companyCd
	 *            会社コード
	 * @param startOpenDate
	 *            開始営業日（書式：YYYY/MM/DD）index利用のためこの書式
	 * @param endOpenDate
	 *            終了営業日（書式：YYYY/MM/DD）index利用のためこの書式
	 */
	@Sql(
			"CREATE TEMPORARY TABLE discount_ticket_total_count_and_price AS " +
			"WITH Base AS( " +
			"   SELECT " +
			"       company_cd, " +
			"       office_cd, " +
			"       sal_term_id, " +
			"       sales_no, " +
			"       sal_group_no, " +
			"       sal_head_count, " +
			" 		sal_consumption_tax_rate "+
			"   FROM sales sal " +
			"   WHERE sal.company_cd = /*companyCd*/ " +
			"   AND tochar(sal.sal_open_date, 'yyyy/MM/dd') >= /*startOpenDate*/ " +
			"   AND tochar(sal.sal_open_date, 'yyyy/MM/dd') <= /*endOpenDate*/ " +
			"   AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"   AND sal.sal_company_sales_flag = false " +
			"), Grp AS( " +
			"   SELECT DISTINCT " +
			"       company_cd, " +
			"       office_cd, " +
			"       sal_term_id, " +
			"       sal_group_no " +
			"   FROM Base " +
			"), SumGrp AS( " +
			"   SELECT " +
			"       b.company_cd, " +
			"       b.office_cd, " +
			"       b.sal_term_id, " +
			"       b.sal_group_no, " +
			"       SUM(ss.sale_proceeds) AS sum_grp " +
			"   FROM Base b " +
			"   INNER JOIN sales_staff ss " +
			"   ON ss.company_cd = /*companyCd*/ " +
			"   AND b.company_cd = ss.company_cd " +
			"   AND b.office_cd = ss.office_cd " +
			"   AND b.sal_term_id = ss.term_id " +
			"   AND b.sales_no = ss.sales_no " +
			"   GROUP BY b.company_cd, b.office_cd, b.sal_term_id, b.sal_group_no " +
			"), SumGrpUsr AS( " +
			"   SELECT " +
			"       b.company_cd, " +
			"       b.office_cd, " +
			"       b.sal_term_id, " +
			"       b.sal_group_no, " +
			"       ss.ha_user_id, " +
			"       SUM(ss.sale_proceeds) AS sum_grp_usr " +
			"   FROM Base b " +
			"   INNER JOIN sales_staff ss " +
			"   ON ss.company_cd = /*companyCd*/ " +
			"   AND b.company_cd = ss.company_cd " +
			"   AND b.office_cd = ss.office_cd " +
			"   AND b.sal_term_id = ss.term_id " +
			"   AND b.sales_no = ss.sales_no " +
			"   GROUP BY b.company_cd, b.office_cd, b.sal_term_id, b.sal_group_no, ss.ha_user_id " +
			"), Dt AS( " +
			"   SELECT b.company_cd, " +
			"       b.office_cd, " +
			"       b.sal_term_id, " +
			"       b.sal_group_no, " +
			"       pdt.discount_ticket_id, " +
			"       pdt.discount_ticket_no, " +
			"       SUM(CASE WHEN pdt.discount_ticket_all < 0 THEN 1 ELSE - 1 END) AS Use_Count, " +
			"       SUM(pdt.discount_ticket_all) AS discount_ticket_all " +
			"   FROM Base b " +
			"   INNER JOIN p_discount_ticket pdt " +
			"   ON b.company_cd = pdt.company_cd " +
			"   AND b.office_cd = pdt.office_cd " +
			"   AND b.sal_term_id = pdt.term_id " +
			"   AND b.sales_no = pdt.sales_no " +
			"   AND pdt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL + "' " +
			"   AND pdt.sales_details_no = 0 " +
			"   GROUP BY b.company_cd, b.office_cd, b.sal_term_id, b.sal_group_no, pdt.discount_ticket_id, " +
			"       pdt.discount_ticket_no " +
			") " +
			"SELECT SumGrpUsr.ha_user_id, " +
			"   dt.discount_ticket_id, " +
			"   CASE WHEN ROUND(SUM(dt.discount_ticket_all * (CAST(SumGrpUsr.sum_grp_usr AS " +
			"                   DECIMAL) / CAST(SumGrp.sum_grp AS DECIMAL))), 0) <> 0 THEN SUM(c.sal_head_count) " +
			"   ELSE 0 END AS discount_ticket_total_sum_cnt, " +
			"/*IF dispZeinuki == null || !dispZeinuki*/" +
			"   ROUND(SUM(dt.discount_ticket_all::DECIMAL * (SumGrpUsr.sum_grp_usr::DECIMAL / SumGrp.sum_grp::DECIMAL)), 0) AS discount_ticket_total_sum_price " +
			"/*END*/" +
			"/*IF dispZeinuki != null && dispZeinuki*/" +
			"   ROUND(SUM((dt.discount_ticket_all::DECIMAL - (dt.discount_ticket_all::DECIMAL / (1 + c.sal_consumption_tax_rate::DECIMAL))) * (SumGrpUsr.sum_grp_usr::DECIMAL / SumGrp.sum_grp::DECIMAL)), 0)" +
			" AS discount_ticket_total_sum_price " +
			"/*END*/" +
			"FROM SumGrpUsr " +
			"LEFT JOIN SumGrp " +
			"ON SumGrpUsr.company_cd = SumGrp.company_cd " +
			"AND SumGrpUsr.office_cd = SumGrp.office_cd " +
			"AND SumGrpUsr.sal_term_id = SumGrp.sal_term_id " +
			"AND SumGrpUsr.sal_group_no = SumGrp.sal_group_no " +
			"INNER JOIN dt " +
			"ON SumGrpUsr.company_cd = dt.company_cd " +
			"AND SumGrpUsr.office_cd = dt.office_cd " +
			"AND SumGrpUsr.sal_term_id = dt.sal_term_id " +
			"AND SumGrpUsr.sal_group_no = dt.sal_group_no " +
			"INNER JOIN ( " +
			"   SELECT DISTINCT " +
			"       company_cd, " +
			"       office_cd, " +
			"       sal_term_id, " +
			"       sal_group_no, " +
			"       sal_head_count, " +
			"		sal_consumption_tax_rate " +
			"   FROM Base " +
			") c ON SumGrpUsr.company_cd = c.company_cd " +
			"AND SumGrpUsr.office_cd = c.office_cd " +
			"AND SumGrpUsr.sal_term_id = c.sal_term_id " +
			"AND SumGrpUsr.sal_group_no = c.sal_group_no " +
			"WHERE COALESCE(SumGrp.sum_grp, 0) <> 0 " +
			"GROUP BY SumGrpUsr.ha_user_id, dt.discount_ticket_id; "
		)
	@Arguments( { "companyCd", "startOpenDate", "endOpenDate", "dispZeinuki" })
	public void createTableDiscountTicketTotalCountAndPrice(Integer companyCd, String startOpenDate,String endOpenDate,boolean dispZeinuki);

	/**
	 * 指定期間で使用された割引券(合計)の件数・金額(集計)：一時テーブルを生成
	 *
	 * @param companyCd		会社コード
	 * @param startOpenDate	営業月（書式：YYYY/MM/01）index利用のためこの書式
	 * @param dispZeinuki		true：税抜き、false：税込み
	 */
	@Sql(
			"CREATE TEMPORARY TABLE discount_ticket_total_count_and_price AS " +
			"SELECT " +
			"	ha_user_id, " +
			"	discount_ticket_id, " +
			"	discount_ticket_total_sum_cnt, " +
			"/*IF dispZeinuki == null || !dispZeinuki*/" +
			"	discount_ticket_total_sum_price " +
			"/*END*/" +
			"/*IF dispZeinuki != null && dispZeinuki*/" +
			"	discount_ticket_total_sum_price_zn AS discount_ticket_total_sum_price " +
			"/*END*/" +
			"FROM v_discount_ticket_total_count_and_price " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND sal_open_date = /*openMonth*/ "
		)
	@Arguments( { "companyCd", "openMonth", "dispZeinuki" })
	public void createTableDiscountTicketTotalCountAndPriceMonth(Integer companyCd, String openMonth, boolean dispZeinuki);

	/**
	 * 指定期間で使用された割引券(合計)の件数・金額(集計)：永続化テーブル→一時テーブルを生成
	 *
	 * @param companyCd
	 *            会社コード
	 * @param startOpenDate
	 *            開始営業日（書式：YYYY-MM-DD）
	 * @param endOpenDate
	 *            終了営業日（書式：YYYY-MM-DD）
	 */
	@Sql(
			"CREATE TEMPORARY TABLE discount_ticket_total_count_and_price AS " +
			"SELECT ha_user_id, discount_ticket_id, " +
			"SUM(discount_ticket_total_sum_cnt) AS discount_ticket_total_sum_cnt, " +
			"SUM(discount_ticket_total_sum_price) AS discount_ticket_total_sum_price " +
			"FROM discount_ticket_total_count_and_price_perpetuation " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND sal_open_date >= /*startOpenDate*/ " +
			"AND sal_open_date <= /*endOpenDate*/ " +
			"GROUP BY ha_user_id, discount_ticket_id; "
		)
	@Arguments( { "companyCd", "startOpenDate", "endOpenDate" })
	public void createTableDiscountTicketTotalCountAndPricePerpetuation(Integer companyCd, String startOpenDate,String endOpenDate);

	/**
	 * 指定期間で使用された割引券(合計)の件数・金額(集計)：一時テーブルから取得
	 *
	 * @param haUserId
	 *            販促ユーザーID
	 * @param discountTicketId
	 *            割引券ID
	 * @return 使用割引券(合計)の件数・金額
	 */
	@Sql(
			"SELECT " +
			"  discount_ticket_id, " +
			"  discount_ticket_total_sum_cnt, " +
			"  discount_ticket_total_sum_price " +
			"FROM " +
			"  discount_ticket_total_count_and_price " +
			"WHERE " +
			"  ha_user_id = /*haUserId*/ " +
			"AND " +
			"  discount_ticket_id = /*discountTicketId*/ "
		)
	@Arguments( { "haUserId", "discountTicketId" })
	public SalesReportDiscountTicketTotalDto selectDiscountTicketTotalCountAndPriceTemp(String haUserId, Integer discountTicketId);

	/**
	 * 指定期間で使用された割引券(合計)の件数・金額(集計)：一時テーブルインデックス作成
	 */
	@Sql("CREATE INDEX idx_discount_ticket_total_count_and_price " + "ON discount_ticket_total_count_and_price "
			+ "USING btree(ha_user_id, discount_ticket_id) ")
	public void createIndexDiscountTicketTotalCountAndPrice();

	/**
	 * 担当別売上テンポラリ削除
	 */
	@Sql("DROP TABLE IF EXISTS discount_ticket_total_count_and_price;")
	public void deleteTableDiscountTicketTotalCountAndPrice();

	/**
	 * 期間売上テンポラリ作成 (temp_sal_between)
	 *
	 * @param companyCd
	 *            会社コード
	 * @param startDate
	 *            開始日
	 * @param endDate
	 *            終了日
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"temp_sal_between AS " +
			"SELECT " +
				"* " +
			"FROM " +
				"sales " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ ")
	@Arguments({ "companyCd", "startDate", "endDate" })
	public void createSalBetweenTemp(Integer companyCd, Timestamp startDate, Timestamp endDate);

	/**
	 * 期間売上テンポラリ主キー作成 (temp_sal_between)
	 *
	 */
	@Sql(	"ALTER TABLE temp_sal_between " +
			"ADD CONSTRAINT temp_sal_between_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sal_term_id, sales_no) ")
	public void createSalBetweenTempPkey();

	/**
	 * temp_sal_between VACUUM ANALYZE
	 */
	@Sql(
			"VACUUM ANALYZE temp_sal_between"
			)
	public void createVacuumAnalyzeTempSalBetween();


	/**
	 * 期間売上テンポラリ削除 (temp_sal_between)
	 *
	 */
	@Sql("DROP TABLE IF EXISTS temp_sal_between ")
	public void deleteSalBetweenTemp();

	/**
	 * 店舗別担当件数取得（中間テーブル対応）
	 *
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
									"INNER JOIN temp_sal_between sal " +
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
	public int selectSalesResultsTantouCntTemp(Integer companyCd,Integer tenpoGroupNo, Timestamp date, boolean rangeFlg,
			Timestamp startDate, Timestamp endDate, String haUserGrpCd, boolean capacity0NonDisplayFlg, String tenpoGroupKbn);

	/**
	 * テーブル存在するか？
	 * @param tableName
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(relname) >= 1 " +
			"FROM " +
				"pg_class " +
			"WHERE " +
				"relkind = 'r' " +
				"AND relname = 'discount_ticket_total_count_and_price' ")
	public boolean selectExistTable();
}
