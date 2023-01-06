/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationDto;

/**
 * 予約Dao
 * @author shirokawa
 *
 */
@S2Dao(bean=ReservationDto.class)
public interface ReservationDao {

	/**
	 * @return
	 */
	public ReservationDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(
			"SELECT * FROM reservation " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND term_id = /*termId*/ " +
			"AND reservation_cd = /*reservationCd*/ "
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" })
	public ReservationDto selectById(Integer companyCd, Integer officeCd,
			String termId, Long reservationCd);

	/**
	 * 予約管理(HMMA028)用SELECT句(FROM句とセットで使用)
	 * 顧客情報は顧客テーブル優先で取得
	 */
	public static final String SELECT_RESERVATION_KOKYAKU =
		"SELECT " +
			"r.company_cd, " +
			"r.office_cd, " +
			"r.term_id, " +
			"r.reservation_cd, " +
			"r.reservation_date, " +

			//複数担当者が登録されている場合は reservation_staffから、複数担当者が登録されていない場合は reservationから取得
			"case when rsf.ha_user_id is not null then rsf.reservation_start_time else r.reservation_start_time end as reservation_start_time, " +
			//複数担当者が登録されている場合は reservation_staffから、複数担当者が登録されていない場合は reservationから取得
			"case when rsf.ha_user_id is not null then rsf.reservation_end_time else r.reservation_end_time end as reservation_end_time, " +

			"r.kaiin_no, " +
			"COALESCE(k.kya_name,r.kya_name) AS kya_name, " +
			"COALESCE(k.kya_name_sei,r.kya_name_sei) AS kya_name_sei, " +
			"COALESCE(k.kya_name_mei,r.kya_name_mei) AS kya_name_mei, " +
			"COALESCE(k.kya_sex,r.kya_sex) AS kya_sex, " +
			"hm.item_name AS kya_sex_disp, " +
			"COALESCE(k.kya_m_tel1,COALESCE(k.kya_tel1,r.kya_tel)) AS kya_tel, " +

			//複数担当者が登録されている場合は reservation_staffから、複数担当者が登録されていない場合は reservationから取得
			"case when rsf.ha_user_id is not null then rsf.ha_user_id else r.tantou_id end as tantou_id, " +
			//複数担当者が登録されている場合は reservation_staffから、複数担当者が登録されていない場合は reservationから取得
			"case when rsf.ha_user_id is not null then phu.ha_user_name else hu.ha_user_name end AS tantou_name, " +

			"r.table_no, " +
			"r.reg_user, " +
			"r.reg_date, " +
			"r.upd_user, " +
			"r.upd_date, " +
			"r.completed_flag, " +
			"r.sal_office_cd, " +
			"r.sal_term_id, " +
			"r.sales_no, " +
			"r.original_tantou_id, " +
			"r.update_flag, " +
			"r.tentative_data_kbn, " +
			"r.manager_reg_flg, " +
			"r.web_reg_flg, " +
			"r.livemem_res_flg, " +
			"r.gaibu_res_flg, " +

			//複数担当者が登録されている場合は reservation_staffから、複数担当者が登録されていない場合は reservationから取得
			"case when rsf.ha_user_id is not null then rsf.nominate_flg else r.nominate_flg end as nominate_flg, " +
			"kv.kvi_visit_count " +
			",r.reserv_bikou "

			// refs #189 「予約を移動すると仮予約との紐付けが切れる」への対応
			+ ",r.t_reservation_cd ";

	// ************************************************************ 最下行付近にHmma02840（複数予約一覧用）
	// SELECT文の箇所あり

	/**
	 * 予約管理(HMMA028)用FROM句(SELECT句とセットで使用)
	 * 顧客情報は顧客テーブル優先で取得
	 */
	public static final String FROM_RESERVATION_KOKYAKU =
		"FROM " +
			"reservation r " +

		//複数担当者
		"left outer join reservation_staff rsf on " +
		"(rsf.company_cd = r.company_cd and rsf.office_cd = r.office_cd and rsf.term_id = r.term_id and rsf.reservation_cd = r.reservation_cd and rsf.delete_flg = false) " +

		"LEFT JOIN " +
			"kokyaku k " +
		"ON " +
			"r.company_cd = k.company_cd " +
			"AND r.kaiin_no = k.kya_kaiin_no " +
		"LEFT JOIN " +
			"hanyou_mast hm " +
		"ON " +
			"hm.hanyou_cd = '" + HmConst.HCD_SEX_CD + "' " +
			"AND COALESCE(k.kya_sex,r.kya_sex) = hm.item_cd " +

		//複数担当者の対応前ユーザ（互換のために残す）
		"LEFT JOIN " +
			"hansoku_user hu " +
		"ON " +
			"r.company_cd = hu.company_cd " +
			"AND r.tantou_id = hu.ha_user_id " +

		//複数担当者の対応ユーザ
		"left outer join hansoku_user phu on (r.company_cd = phu.company_cd AND rsf.ha_user_id = phu.ha_user_id) " +

		"LEFT JOIN " +
			"kokyaku_visit_info kv " +
		"ON " +
			"r.company_cd = kv.company_cd " +
			"AND r.office_cd = kv.office_cd " +
			"AND k.kya_kaiin_no = kv.kvi_kaiin_no ";


	/**
	 * 商品部門の絞込み結合
	 * サービス、コースチケット
	 */
	public static final String LEFT_JOIN_GOODS_SECTION_RESERVATION_SQL =
		"left outer join ( " +

		//サービス
		"select rd.company_cd, rd.office_cd, rd.term_id, rd.reservation_cd from reservation_details rd " +
		"inner join reservation r " +
		"on (r.company_cd = rd.company_cd and r.office_cd = rd.office_cd and r.term_id = rd.term_id and r.reservation_cd = rd.reservation_cd) " +
		"where " +
		"r.company_cd = /*companyCd*/ " +
		"AND r.office_cd = /*officeCd*/ " +
		"AND NOT r.delete_flag " +
		"AND to_char(r.reservation_date,'" + HmConst.FORMAT_YYYYMMDD + "') = to_char(to_timestamp(/*reservationDate*/,'" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMMDD + "') " +
		"and exists ( " +
		"select 1 from goods_group gg " +
		"where " +
		"gg.company_cd = /*companyCd*/ " +
		"and gg.goods_group = rd.goods_group " +
		"and gg.section_cd = /*sectionCd*/ " +
		") " +
		"and rd.delete_flag = false " +
		"group by rd.company_cd, rd.office_cd, rd.term_id, rd.reservation_cd " +

		//コースチケット
		"union " +
		"select sctd.company_cd, sctd.reserve_office_cd, sctd.reserve_term_id, sctd.reservation_cd from sales_course_tickets_details sctd " +
		"inner join goods g " +
		"on (g.company_cd = sctd.company_cd and g.gds_goods_id = sctd.goods_id) " +
		"inner join reservation r " +
		"on (r.company_cd = sctd.company_cd and r.office_cd = sctd.reserve_office_cd and r.term_id = sctd.reserve_term_id and r.reservation_cd = sctd.reservation_cd) " +
		"where " +
		"r.company_cd = /*companyCd*/ " +
		"AND r.office_cd = /*officeCd*/ " +
		"AND NOT r.delete_flag " +
		"AND to_char(r.reservation_date,'" + HmConst.FORMAT_YYYYMMDD + "') = to_char(to_timestamp(/*reservationDate*/,'" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMMDD + "') " +
		"and exists ( " +
		"select 1 from goods_group gg " +
		"where " +
		"gg.company_cd = /*companyCd*/ " +
		"and gg.goods_group = g.gds_goods_group " +
		"and gg.section_cd = /*sectionCd*/ " +
		") " +
		"group by sctd.company_cd, sctd.reserve_office_cd, sctd.reserve_term_id, sctd.reservation_cd " +

		") as goods_section_reservation " +
		"on (goods_section_reservation.company_cd = r.company_cd and goods_section_reservation.office_cd = r.office_cd " +
		"and goods_section_reservation.term_id = r.term_id and goods_section_reservation.reservation_cd = r.reservation_cd) ";

	/**
	 * 商品部門の絞込み結合
	 * 仮予約サービス
	 */
	public static final String LEFT_JOIN_GOODS_SECTION_TENTATIVE_SQL =
		"left outer join ( " +

		"select trd.company_cd, trd.office_cd, trd.t_reservation_cd from tentative_reservation_details trd " +
		"inner join goods g " +
		"on (g.company_cd = trd.company_cd and g.gds_goods_id = trd.goods_id) " +
		"inner join tentative_reservation r " +
		"on (r.company_cd = trd.company_cd and r.office_cd = trd.office_cd and r.t_reservation_cd = trd.t_reservation_cd) " +
		" WHERE " +
		"r.company_cd = /*companyCd*/ " +
		"AND r.office_cd = /*officeCd*/ " +
		"AND NOT r.delete_flag " +
		"AND to_char(r.reservation_date,'" + HmConst.FORMAT_YYYYMMDD + "') = to_char(to_timestamp(/*reservationDate*/,'" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMMDD + "') " +
		"and exists ( " +
		"select 1 from goods_group gg " +
		"where " +
		"gg.company_cd = /*companyCd*/ " +
		"and gg.goods_group = g.gds_goods_group " +
		"and gg.section_cd = /*sectionCd*/ " +
		") " +
		"group by trd.company_cd, trd.office_cd, trd.t_reservation_cd " +

		") as goods_section_tentative " +
		"on (goods_section_tentative.company_cd = r.company_cd and goods_section_tentative.office_cd = r.office_cd and goods_section_tentative.t_reservation_cd = r.t_reservation_cd) ";


	/**
	 * 商品部門の絞込み条件
	 * サービス、コースチケット
	 */
	public static final String WHERE_GOODS_SECTION_RESERVATION_SQL =
		"AND (" +
		//（livemembersで部門不一致）以外のスタッフ予約
		//"(not(r.livemem_res_flg = false and r.gaibu_res_flg = true and goods_section_reservation.reservation_cd is null) and r.tantou_id is not null) or " +
		//スタッフ予約
		"(r.tantou_id is not null) or " +
		//部門一致の指名無し予約
		"(goods_section_reservation.reservation_cd is not null and r.tantou_id is null) " +
		") ";

	/**
	 * 商品部門の絞込み条件
	 * 外部予約
	 *
	 * 注意事項
	 * 担当者ありは全て表示。担当者なしの場合だけ部門が一致した予約を表示する。
	 */
	public static final String WHERE_GOODS_SECTION_TENTATIVE_SQL =
		"AND (" +
		//スタッフ予約
		"(r.tantou_id is not null) or " +
		//部門一致の指名無し予約
		"(goods_section_tentative.t_reservation_cd is not null and r.tantou_id is null) " +
		") ";

	/**
	 * 売上で登録された割引総額の結合
	 * 会計済み予約ならsales、未会計予約ならsales_tmpを参照
	 */
	public static final String LEFT_JOIN_SALES_SQL =
		//売上
		"left outer join sales on (r.completed_flag = true " +
		"and sales.company_cd = r.company_cd and sales.office_cd = r.sal_office_cd and sales.sal_term_id = r.sal_term_id and sales.sales_no = r.sales_no) " +
		//売上 使用割引券の有無
		"left outer join sales as s_ticket on (r.completed_flag = true " +
		"and s_ticket.company_cd = r.company_cd and s_ticket.office_cd = r.sal_office_cd and s_ticket.sal_term_id = r.sal_term_id and s_ticket.sales_no = r.sales_no " +
		"and exists( " +
		"select 1 from p_discount_ticket where " +
		"company_cd = s_ticket.company_cd and office_cd = s_ticket.office_cd and term_id = s_ticket.sal_term_id and sales_no = s_ticket.sales_no " +
		") " +
		") " +

		//売上(会計前保存用)
		"left outer join sales_tmp on (r.completed_flag = false " +
		"and sales_tmp.company_cd = r.company_cd and sales_tmp.rsv_office_cd = r.office_cd and sales_tmp.rsv_term_id = r.term_id and sales_tmp.sal_reservation_cd = r.reservation_cd and sales_tmp.sal_delete_flg = false) " +
		//売上(会計前保存用) 使用割引券の有無
		"left outer join sales_tmp as s_ticket_tmp on (r.completed_flag = false " +
		"and s_ticket_tmp.company_cd = r.company_cd and s_ticket_tmp.rsv_office_cd = r.office_cd and s_ticket_tmp.rsv_term_id = r.term_id and s_ticket_tmp.sal_reservation_cd = r.reservation_cd and s_ticket_tmp.sal_delete_flg = false " +
		"and exists( " +
		"select 1 from p_discount_ticket_tmp where " +
		"company_cd = s_ticket_tmp.company_cd and office_cd = s_ticket_tmp.office_cd and term_id = s_ticket_tmp.sal_term_id and sal_save_no = s_ticket_tmp.sal_save_no and delete_flg = false " +
		") " +
		") ";

	/**
	 * 割引総額
	 */
	public static final String SELECT_R_DISCOUNT_ALL_SQL =
	", case when r.completed_flag = true then sales.sal_discount_all else sales_tmp.sal_discount_all end as r_discount_all ";

	/**
	 * 使用割引券の有無
	 */
	public static final String SELECT_P_DISCOUNT_TICKET_EXISTS_FLG_SQL =
	", case when r.completed_flag = true then " +
	"case when s_ticket.sales_no is null then false else true end " +
	"else " +
	"case when s_ticket_tmp.sal_save_no is null then false else true end " +
	"end as p_discount_ticket_exists_flg ";

	/**
	 * 会社コード、オフィスコード、予約年月日をキーに取得（予約管理TOP用HMMA02800）
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param startTime
	 * @param notSetFlg
	 * @param sectionCd
	 * @param refDiscountFlg true 売上で登録された割引を参照する（Eサロン用）
	 * @param opKarteDispFlag カルテ帯表示フラグ
	 * @return
	 */
	@Sql(
			"select * from (" +
				SELECT_RESERVATION_KOKYAKU +
				", " +
				"case when rsf.ha_user_id is not null then " +
				"EXTRACT(EPOCH FROM date_trunc('minute',rsf.reservation_end_time - rsf.reservation_start_time) ) / 60 " +
				"else " +
				"EXTRACT(EPOCH FROM date_trunc('minute',r.reservation_end_time - r.reservation_start_time) ) / 60 " +
				"end AS reservation_minute, " +
				"case when rsf.ha_user_id is not null then " +
				"EXTRACT(EPOCH FROM date_trunc('minute',rsf.reservation_start_time - to_timestamp(/*startTime*/,'YYYY-MM-DD HH24:MI:SS') ) ) / 60 " +
				"else " +
				"EXTRACT(EPOCH FROM date_trunc('minute',r.reservation_start_time - to_timestamp(/*startTime*/,'YYYY-MM-DD HH24:MI:SS') ) ) / 60 " +
				"end AS relative_start_minute " +
				", r.abbreviate_name " +
				", tr.cancel_flag as cancel_flag " +

				//売上で登録された割引総額を参照
				"/*IF refDiscountFlg*/" +
					//割引総額
					SELECT_R_DISCOUNT_ALL_SQL +
					//使用割引券の有無
					SELECT_P_DISCOUNT_TICKET_EXISTS_FLG_SQL +
				"-- ELSE " +
					", null as r_discount_all " +
					", false as p_discount_ticket_exists_flg " +
				"/*END*/" +

				" , /*IF opKarteDispFlag*/ COALESCE(length(karte.memo_text),0) > 0 -- ELSE false /*END*/ AS karte_memo_flag " +

			FROM_RESERVATION_KOKYAKU +
			"LEFT OUTER JOIN tentative_reservation tr ON " +
			" r.company_cd = tr.company_cd " +
			"AND r.office_cd = tr.office_cd " +
			"AND r.t_reservation_cd = tr.t_reservation_cd " +

			//商品部門の絞込み結合（サービス、コースチケット）
			"/*IF sectionCd != null*/" + LEFT_JOIN_GOODS_SECTION_RESERVATION_SQL + "/*END*/ " +

			//売上で登録された割引総額を参照
			"/*IF refDiscountFlg*/" + LEFT_JOIN_SALES_SQL + "/*END*/ " +

			"/*IF opKarteDispFlag*/ " +
				"LEFT JOIN " +
					"karte " +
				"ON " +
					"karte.company_cd = /*companyCd*/ " +
					"AND r.company_cd = karte.company_cd " +
					"AND r.office_cd = karte.office_cd " +
					"AND r.term_id = karte.term_id " +
					"AND r.reservation_cd = karte.reservation_cd " +
			"/*END*/ " +

			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND NOT r.delete_flag " +
				"AND to_char(r.reservation_date,'" + HmConst.FORMAT_YYYYMMDD + "') = to_char(to_timestamp(/*reservationDate*/,'" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMMDD + "') " +

			//商品部門の絞込み条件（サービス、コースチケット）
			"/*IF sectionCd != null*/" + WHERE_GOODS_SECTION_RESERVATION_SQL + "/*END*/ " +

			") as t1 where " +
				"/*IF notSetFlg*/ " +
				"t1.tantou_id IS NULL " +
				"-- ELSE " +
				"t1.tantou_id IS NOT NULL " +
				"/*END*/ " +
			"ORDER BY " +
				"t1.web_reg_flg desc, " +
				"t1.company_cd ASC, " +
				"t1.office_cd ASC, " +
				"t1.term_id ASC, " +
				"t1.reservation_cd ASC "
			)
	@Arguments( { "companyCd", "officeCd", "reservationDate" , "startTime" , "notSetFlg", "sectionCd", "refDiscountFlg", "opKarteDispFlag" })
	public List<ReservationDto> selectReservation(Integer companyCd, Integer officeCd, Timestamp reservationDate,Timestamp startTime,boolean notSetFlg, Integer sectionCd, boolean refDiscountFlg, boolean opKarteDispFlag);

	/**
	 * 主キーで取得（予約確認・編集用HMMA02803）
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @return
	 */
	@Sql(
			"SELECT " +
				"r.* " +
				",hm.item_name AS kya_sex_disp " +
				",hu.ha_user_name AS tantou_name " +
				",k.kya_name AS kokyaku_kya_name " +
				",k.kya_name_sei AS kokyaku_kya_name_sei " +
				",k.kya_name_mei AS kokyaku_kya_name_mei " +
				",k.kya_sex AS kokyaku_kya_sex " +
				",k.kya_m_tel1 AS kokyaku_kya_m_tel1 " +
				",k.kya_tel1 AS kokyaku_kya_tel1 " +
				",kv.kvi_visit_count " +
			"FROM " +
				"reservation r " +
			"LEFT JOIN " +
				"kokyaku k " +
			"ON " +
				"r.company_cd = k.company_cd " +
				"AND r.kaiin_no = k.kya_kaiin_no " +
			"LEFT JOIN " +
				"hanyou_mast hm " +
			"ON " +
				"hm.hanyou_cd = '" + HmConst.HCD_SEX_CD + "' " +
				"AND COALESCE(k.kya_sex,r.kya_sex) = hm.item_cd " +
			"LEFT JOIN " +
				"hansoku_user hu " +
			"ON " +
				"r.company_cd = hu.company_cd " +
				"AND r.tantou_id = hu.ha_user_id " +
			"LEFT JOIN " +
				"kokyaku_visit_info kv " +
			"ON " +
				"r.company_cd = kv.company_cd " +
				"AND r.office_cd = kv.office_cd " +
				"AND k.kya_kaiin_no = kv.kvi_kaiin_no " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND r.term_id = /*termId*/ " +
				"AND r.reservation_cd = /*reservationCd*/ " +
				"AND NOT r.delete_flag "
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" })
	public ReservationDto selectReservationByPrimaryKey(Integer companyCd, Integer officeCd,String termId, Long reservationCd);

	/**
	 * 指定時間内の担当者の予約取得
	 * @param companyCd
	 * @param officeCd
	 * @param tantouId
	 * @param reservationDate
	 * @param startTime
	 * @param endTime
	 * @return
	 */
	@Sql(
			"select * from (" +
			SELECT_RESERVATION_KOKYAKU +
			FROM_RESERVATION_KOKYAKU +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"/*IF officeCd != null*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"/*END*/ " +
				"AND NOT r.delete_flag " +
				"AND to_char(r.reservation_date,'" + HmConst.FORMAT_YYYYMMDD + "') = to_char(to_timestamp(/*reservationDate*/,'" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMMDD + "') " +
			" ) as t1 " +
			"where " +
			"/*IF tantouId != null*/ " +
			"tantou_id = /*tantouId*/ " +
			"-- ELSE " +
			"tantou_id IS NULL " +
			"/*END*/ " +
			"AND to_timestamp(/*startTime*/,'YYYY-MM-DD HH24:MI:SS') < reservation_end_time " +
			"AND to_timestamp(/*endTime*/,'YYYY-MM-DD HH24:MI:SS') > reservation_start_time "
			)
	@Arguments( { "companyCd", "officeCd", "tantouId", "reservationDate", "startTime", "endTime" })
	public List<ReservationDto> selectReservationByTantouTime(Integer companyCd, Integer officeCd, String tantouId, Timestamp reservationDate,Timestamp startTime, Timestamp endTime);

	/**
	 * 会社コード、オフィスコードをキーに2時間先までの予約を取得（POSポータル用HMMA03000）
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @return
	 */
	@Sql(	"SELECT " +
				"re.*,hu.ha_user_name AS tantou_name,hu.ha_user_sex AS tantou_sex " +
			"FROM " +
				"reservation re " +
			"LEFT JOIN " +
				"hansoku_user hu " +
			"ON " +
				"re.company_cd = hu.company_cd " +
				"AND re.tantou_id = hu.ha_user_id " +
			"WHERE " +
				"re.company_cd = /*companyCd*/ " +
				"AND re.office_cd = /*officeCd*/ " +
				"AND NOT re.delete_flag " +
				"AND ( " +
					"reservation_start_time BETWEEN CURRENT_TIMESTAMP AND CURRENT_TIMESTAMP + '2 hours' " +//2時間以内に開始
					"OR CURRENT_TIMESTAMP BETWEEN reservation_start_time AND reservation_end_time " +//現在予約時間中
				") " +
			"ORDER BY " +
				"reservation_start_time ASC,reservation_end_time ASC " +
			"LIMIT 9 "
			)
	@Arguments( { "companyCd", "officeCd" })
	public List<ReservationDto> selectReservationToday2Hours(Integer companyCd, Integer officeCd );

	/**
	 * 予約日一覧取得
	 * @param companyCd
	 * @param officeCd
	 * @param year
	 * @param month
	 * @return
	 */
	@Sql(	"SELECT " +
				"CAST(to_char(re.reservation_date,'DD') AS decimal) AS reservationDate " +
			"FROM " +
				"reservation re " +
			"WHERE " +
				"re.company_cd = /*companyCd*/ " +
				"AND re.office_cd = /*officeCd*/ " +
				"AND NOT re.delete_flag " +
				"AND CAST(to_char(re.reservation_date,'YYYY') AS decimal) = /*year*/ " +
				"AND CAST(to_char(re.reservation_date,'MM') AS decimal) = /*month*/ " +
			"GROUP BY " +
				"reservationDate "
		)
	@Arguments( { "companyCd", "officeCd", "year" , "month" })
	public List<Integer> selectReservationDate(Integer companyCd,Integer officeCd,Integer year,Integer month);

	/**
	 * 会社コード、オフィスコードをキーに取得
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @return
	 */
	@Sql(	"SELECT " +
				"r.*," +
				"o.of_name as of_name, " +
				"hu.ha_user_name as tantou_name, " +
				"rtm.syoukai_eye_catching_img_url, " +
				"rtm.cancel_limit_time_hour " +
			"FROM " +
				"reservation r " +

				"left outer join hansoku_user hu on (hu.company_cd = r.company_cd AND hu.ha_user_id = r.tantou_id) " +
				"left outer join office o on (o.company_cd = r.company_cd AND o.office_cd = r.office_cd) " +
				"left outer join reservation_text_management rtm on (rtm.company_cd = r.company_cd and rtm.office_cd = r.office_cd) " +

			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
			"AND " +
				"r.kaiin_no = /*kyaKaiinNo*/ " +
			"AND " +
				"r.reservation_end_time > current_timestamp " +
			"AND " +
			"	r.completed_flag != true " +
			"AND " +
				"NOT r.delete_flag " +
			"/*IF sortType == null*/" +
			"ORDER BY reservation_date ASC, reservation_start_time ASC, reservation_end_time ASC " +
			"/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RESERVATION_START_TIME_ASC*/ORDER BY reservation_date ASC, reservation_start_time ASC, reservation_end_time ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RESERVATION_START_TIME_DESC*/ORDER BY reservation_date DESC, reservation_start_time DESC, reservation_end_time DESC/*END*/ "+
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/5 "

			)
	@Arguments( { "companyCd", "kyaKaiinNo", "dispCntFrom", "dispCnt", "sortType" } )
	public List<ReservationDto> selectReservationByKaiinNo(Integer companyCd, String kyaKaiinNo, int dispCntFrom, int dispCnt, String sortType);

	/**
	 * 会社コード、オフィスコードをキーに件数を取得
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"reservation r " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
			"AND " +
				"r.kaiin_no = /*kyaKaiinNo*/ " +
			"AND " +
				"r.reservation_end_time > current_timestamp " +
			"AND " +
				"r.completed_flag != true " +
			"AND " +
				"NOT r.delete_flag "
			)
	@Arguments( { "companyCd", "kyaKaiinNo" } )
	public int selectReservationByKaiinNoAllCnt(Integer companyCd, String kyaKaiinNo);

	/**
	 * 会社コード、オフィスコード、会員番号をキーに件数を取得
	 * @param companyCd
	 * @param officeCd
	 * @param kyaKaiinNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"reservation r " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
			"AND " +
				"r.office_cd = /*officeCd*/ " +
			"AND " +
				"r.kaiin_no = /*kyaKaiinNo*/ " +
			"AND " +
				"r.reservation_end_time > current_timestamp " +
			"AND " +
				"r.completed_flag != true " +
			"AND " +
				"NOT r.delete_flag "
			)
	@Arguments( { "companyCd", "officeCd", "kyaKaiinNo" } )
	public int selectReservationByKaiinNoOfficeCnt(Integer companyCd, Integer officeCd, String kyaKaiinNo);

	/**
	 * 期間内の予約を取得する。
	 * @param companyCd 　    会社コード
	 * @param officeCd        オフィスコード
	 * @param tantouId        担当ID
	 * @param reservationDate 予約日
	 * @param startTime       開始日時
	 * @param endTime         終了日時
	 * @return
	 */
	@Sql(	"SELECT " +
			"case when rs.ha_user_id is null or r.tantou_id = rs.ha_user_id then true else false end as main_reservation_flg, " +
			"case when rs.ha_user_id is not null then rs.ha_user_id else r.tantou_id end as tantou_id, " +
			"r.reservation_start_time as reservation_start_time, " +
			"r.reservation_end_time as reservation_end_time, " +
			"case when rs.reservation_start_time is not null then rs.reservation_start_time else r.reservation_start_time end as staff_start_time, " +
			"case when rs.reservation_end_time is not null then rs.reservation_end_time else r.reservation_end_time end as staff_end_time, " +
			"r.* " +
			  "FROM reservation r "+
			"left outer join reservation_staff rs " +
			"on (r.company_cd = rs.company_cd and r.office_cd = rs.office_cd and r.term_id = rs.term_id and r.reservation_cd = rs.reservation_cd " +
			"and rs.delete_flg != true " +
			"/*IF startTime != null*/AND rs.reservation_end_time > /*startTime*/ /*END*/ " +
			"/*IF endTime != null*/AND rs.reservation_start_time < /*endTime*/ /*END*/ " +
			") " +
			 "WHERE r.company_cd = /*companyCd*/ " +
			   "AND r.office_cd = /*officeCd*/ " +
			  "/*IF tantouId != null*/AND r.tantou_id = /*tantouId*//*END*/ " +
			  "/*IF reservationDate != null*/AND r.reservation_date = /*reservationDate*//*END*/ " +
			  "/*IF startTime != null*/AND r.reservation_end_time > /*startTime*//*END*/ " +
			  "/*IF endTime != null*/AND r.reservation_start_time < /*endTime*//*END*/ " +
			   "AND NOT r.delete_flag " +
		  "ORDER BY r.reservation_start_time ASC, r.reservation_end_time ASC, r.tantou_id ASC "
			)
	@Arguments( { "companyCd", "officeCd", "tantouId", "reservationDate", "startTime", "endTime" } )
	public List<ReservationDto> selectReservationByPeriod(
			Integer companyCd, Integer officeCd, String tantouId, Timestamp reservationDate, Timestamp startTime, Timestamp endTime);

	/**
	 * 予約通知メールを送信するリストを取得する。
	 *
	 * @return 予約リスト
	 */
	@Sql(	"SELECT r.*, " +
				   "k.kya_name, " +
				   "k.kya_mail_address, " +
				   "coalesce(c.co_kaiin_sya_mei, c.co_sya_mei) AS co_kaiin_sya_mei, " +
				   "o.of_name, " +
				   "o.of_mail, " +
				   "hu.ha_user_name AS tantouName " +
			  "FROM reservation r " +
		 "LEFT JOIN kokyaku k " +
				"ON r.company_cd = k.company_cd " +
			   "AND r.kaiin_no = k.kya_kaiin_no " +
			   "AND k.kya_reservation_mail_days > 0 " +
			   "AND k.kya_mail_address IS NOT NULL " +
		 "LEFT JOIN company c " +
				"ON r.company_cd = c.company_cd " +
		 "LEFT JOIN office o " +
				"ON r.company_cd = o.company_cd " +
			   "AND r.office_cd = o.office_cd " +
		 "LEFT JOIN hansoku_user hu " +
		 		"ON r.company_cd = hu.company_cd " +
		 	   "AND r.tantou_id = hu.ha_user_id " +
			 "WHERE (r.reservation_date - CAST(k.kya_reservation_mail_days || ' days' AS INTERVAL)) = current_date " +
			   "AND NOT r.delete_flag " +
		  "ORDER BY r.company_cd, (r.reservation_date - CAST(k.kya_reservation_mail_days || ' days' AS INTERVAL)) "
			)
	public List<ReservationDto> selectReservationSendMail();

	/**
	 * 予約通知メールを送信するリストを取得する。
	 *
	 * @return 予約リスト
	 */
	@Sql(	"SELECT r.*, " +
				   "k.kya_name, " +
				   "k.kya_mail_address, " +
				   "coalesce(c.co_kaiin_sya_mei, c.co_sya_mei) AS co_kaiin_sya_mei, " +
				   "o.of_name, " +
				   "o.of_mail, " +
				   "hu.ha_user_name AS tantouName " +
			  "FROM reservation r " +
		 "INNER JOIN kokyaku k " +
				"ON r.company_cd = k.company_cd " +
			   "AND r.kaiin_no = k.kya_kaiin_no " +
			   "AND k.kya_mail_address IS NOT NULL " +
		 "INNER JOIN company c " +
				"ON r.company_cd = c.company_cd " +
		 "INNER JOIN office o " +
				"ON r.company_cd = o.company_cd " +
			   "AND r.office_cd = o.office_cd " +
		 "LEFT JOIN hansoku_user hu " +
		 		"ON r.company_cd = hu.company_cd " +
		 	   "AND r.tantou_id = hu.ha_user_id " +
			 "WHERE (r.reservation_date - CAST(/*days*/ || ' days' AS INTERVAL)) = current_date " +
			   "AND NOT r.delete_flag " +
			   "AND r.company_cd IN /*companyCdList*/(1,2) " +
		  "ORDER BY r.company_cd, (r.reservation_date - CAST(/*days*/ || ' days' AS INTERVAL)) "
			)
	@Arguments( { "companyCdList", "days"})
	public List<ReservationDto> selectReservationsendRemindMail(List<Integer> companyCdList,Integer days);

	/**
	 * 予約リマインダpush通知 を送信するリストを取得する。
	 *
	 * @return 予約リスト
	 */
	@Sql(	"SELECT " +
                    "r.company_cd, " +
                    "r.office_cd, " +
                    "r.term_id, " +
                    "r.reservation_cd, " +
                    "r.reservation_start_time, " +
				   "o.of_name, " +
				   "k.kokyaku_cd " +
				   "/*IF !lmappMultiLogin*/,kl.fcm_token/*END*/ " +
			  "FROM reservation r " +
		 "LEFT JOIN kokyaku k " +
				"ON r.company_cd = k.company_cd " +
			   "AND r.kaiin_no = k.kya_kaiin_no " +
			   "AND k.kya_reservation_mail_days > 0 " +
		 "LEFT JOIN office o " +
				"ON r.company_cd = o.company_cd " +
			   "AND r.office_cd = o.office_cd " +

		"/*IF !lmappMultiLogin*/inner join kokyaku_lmapp kl on (kl.company_cd = k.company_cd and kl.kokyaku_cd = k.kokyaku_cd and kl.fcm_token is not null)/*END*/ " +

			"WHERE (r.reservation_date - CAST(k.kya_reservation_mail_days || ' days' AS INTERVAL)) = current_date " +
			"AND NOT r.delete_flag " +
			"AND EXISTS ( \r\n" +
			"	SELECT 1 \r\n" +
			"	FROM reservation_text_management rtm \r\n" +
			"	WHERE rtm.company_cd = r.company_cd \r\n" +
			"	AND rtm.office_cd = r.office_cd \r\n" +
			"	AND rtm.push_jizen_tuuchi_flg = true \r\n" +
			") " +

			"/*IF lmappMultiLogin*/AND EXISTS(SELECT 1 FROM kokyaku_lmapp_registration klr WHERE r.company_cd = klr.company_cd AND r.office_cd = klr.office_cd AND k.kokyaku_cd = klr.kokyaku_cd AND NOT klr.delete_flag AND klr.app_status_kbn = '" + HmConst.KOKYAKU_LMAPP_REGISTRATION_USE + "')/*END*/ " +

		  "ORDER BY r.company_cd, (r.reservation_date - CAST(k.kya_reservation_mail_days || ' days' AS INTERVAL)), r.company_cd, r.office_cd, r.term_id, r.reservation_cd " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"

			)
	@Arguments( { "dispCntFrom", "dispCnt", "lmappMultiLogin"})
	public List<ReservationDto> selectReservationReminderPush(int dispCntFrom, int dispCnt, boolean lmappMultiLogin);

	/**
	 * 1日の予約時間（分単位）を取得
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	@Sql(
			"SELECT " +
				"EXTRACT(EPOCH FROM date_trunc('minute',SUM(re.reservation_end_time - re.reservation_start_time)) ) / 60 " +
			"FROM " +
				"reservation re " +
			"WHERE " +
				"re.company_cd = /*companyCd*/ " +
				"AND re.office_cd = /*officeCd*/ " +
				"AND NOT re.delete_flag " +
				"AND to_char(re.reservation_date,'YYYY-MM-DD') = to_char(cast(/*date*/ AS date),'YYYY-MM-DD') "
			)
	@Arguments( { "companyCd", "officeCd", "date" } )
	public Integer selectReservationMinute(Integer companyCd,Integer officeCd,Date date);

	/**
	 * 変更通知メールを送信するリストを取得する。
	 * @return
	 */
	@Sql(
			"SELECT " +
				"re.*, " +
				"kya.kya_name, " +
				"kya.kya_mail_address, " +
				"coalesce(co.co_kaiin_sya_mei, co.co_sya_mei) AS co_kaiin_sya_mei, " +
				"of.of_name, " +
				"of.of_mail, " +
				"hu1.ha_user_name AS tantouName, " +
				"hu2.ha_user_name AS originalTantouName " +
			"FROM " +
				"reservation re " +
			"INNER JOIN " +
				"kokyaku kya " +
			"ON " +
				"re.company_cd = kya.company_cd " +
				"AND re.kaiin_no = kya.kya_kaiin_no " +
				"AND kya.kya_mail_address IS NOT NULL " +
			"LEFT JOIN " +
				"company co " +
			"ON " +
				"re.company_cd = co.company_cd " +
			"LEFT JOIN " +
				"office of " +
			"ON " +
				"re.company_cd = of.company_cd " +
				"AND re.office_cd = of.office_cd " +
			"LEFT JOIN " +
				"hansoku_user hu1 " +
			"ON " +
				"re.company_cd = hu1.company_cd " +
				"AND re.tantou_id = hu1.ha_user_id " +
			"LEFT JOIN " +
					"hansoku_user hu2 " +
			"ON " +
				"re.company_cd = hu2.company_cd " +
				"AND re.original_tantou_id = hu2.ha_user_id " +
			"WHERE " +
				"re.update_flag " +
				"AND NOT re.delete_flag "
			)
	public List<ReservationDto> selectReservationByUpdateFlag();

	/**
	 * 予約コードシーケンスを取得する
	 * @return company_cd
	 */
	@Sql( "SELECT NEXTVAL('reservation_reservation_cd_seq') AS seq")
	public Long getNextvalReservationCdSeq();

	/**
	 * 予約コードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('reservation_reservation_cd_seq') AS SEQ")
	public Long getCurrvalReservationCdSeq();

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("reservationCd")
	public Long insert(ReservationDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(ReservationDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(ReservationDto dto);


	/**
	 * 予約管理(HMMA028)用UNION 仮予約SQL
	 */
	public static final String TENTATIVE_RESERVATION_SQL =
		" SELECT " +
		"    r.company_cd " +
		"  , r.office_cd " +
		"  , r.term_id " +
		"  , r.t_reservation_cd AS reservation_cd " +
		"  , r.reservation_date " +
		"  , r.reservation_start_time " +
		"  , r.reservation_end_time " +
		"  , null AS kaiin_no " +
		"  , r.kokyaku_name AS kya_name " +
		"  , r.kya_last_name AS kya_name_sei " +
		"  , r.kya_first_name AS kya_name_mei " +
		"  , null AS kya_sex " +
		"  , null AS kya_sex_disp " +
		"  , null AS kya_tel " +
		"  , r.tantou_id " +
		"  , hu.ha_user_name AS tantou_name " +
		"  , null AS table_no " +
		"  , r.reg_user " +
		"  , r.reg_date " +
		"  , r.upd_user " +
		"  , r.upd_date " +
		"  , false AS completed_flag " +
		"  , null AS sal_office_cd " +
		"  , null AS sal_term_id " +
		"  , null AS sales_no " +
		"  , null AS original_tantou_id " +
		"  , false AS update_flag " +
		"  , r.data_kbn AS tentative_data_kbn" +
		"  , CASE WHEN r.tantou_id IS NULL THEN false ELSE true END AS nominate_flg " +
		"  , 0 AS kvi_visit_count " +
		"  , true AS tentative_flg " +
		"  , r.delete_flag AS delete_flag " +
		"  , EXTRACT(EPOCH FROM date_trunc('minute',r.reservation_end_time - r.reservation_start_time) ) / 60 AS reservation_minute " +
		"  , EXTRACT(EPOCH FROM date_trunc('minute',r.reservation_start_time - to_timestamp(/*startTime*/,'YYYY-MM-DD HH24:MI:SS') ) ) / 60 AS relative_start_minute " +
//		"  , trd.goods_name AS abbreviate_name " +
		"  , r.cancel_flag AS cancel_flag " +
		"  , false AS karte_memo_flag" +
		" FROM " +
		"  tentative_reservation r " +
//		" LEFT OUTER JOIN ( " +
//		" SELECT " +
//		"     trd.t_reservation_cd " +
//		"   , trd.goods_id " +
//		"   , g.gds_goods_name AS goods_name " +
//		" FROM " +
//		"   tentative_reservation_details trd " +
//		" INNER JOIN  " +
//		" ( SELECT " +
//		"    t_reservation_cd " +
//		"  , MIN(t_reservation_details_cd) " +
//		" FROM " +
//		"  tentative_reservation_details " +
//		" GROUP BY t_reservation_cd " +
//		" ) trdg ON " +
//		" trd.t_reservation_cd = trdg.t_reservation_cd " +
//		" LEFT OUTER JOIN goods g ON " +
//		"  trd.company_cd = g.company_cd " +
//		" AND trd.goods_id = g.gds_goods_id " +
//		" ) trd ON " +
//		"  r.t_reservation_cd = trd.t_reservation_cd " +
		" LEFT OUTER JOIN  " +
		"  hansoku_user hu ON " +
		"  r.company_cd = hu.company_cd " +
		" AND r.tantou_id = hu.ha_user_id ";

	@Sql(
			"SELECT * FROM (" +
			TENTATIVE_RESERVATION_SQL +

			//商品部門の絞込み結合（サービス、コースチケット）
			"/*IF sectionCd != null*/" + LEFT_JOIN_GOODS_SECTION_TENTATIVE_SQL + "/*END*/ " +


			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND NOT r.delete_flag " +
				"AND to_char(r.reservation_date,'" + HmConst.FORMAT_YYYYMMDD + "') = to_char(to_timestamp(/*reservationDate*/,'" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMMDD + "') " +

			//商品部門の絞込み条件（サービス、コースチケット）
			"/*IF sectionCd != null*/" + WHERE_GOODS_SECTION_TENTATIVE_SQL + "/*END*/ " +

			") as t1 where " +
				"/*IF notSetFlg*/ " +
				"t1.tantou_id IS NULL " +
				"-- ELSE " +
				"t1.tantou_id IS NOT NULL " +
				"/*END*/ " +
			"ORDER BY " +
				"t1.company_cd ASC, " +
				"t1.office_cd ASC, " +
				"t1.term_id ASC, " +
				"t1.reservation_cd ASC "
			)
	@Arguments( { "companyCd", "officeCd", "reservationDate" , "startTime" , "notSetFlg", "sectionCd"})
	public List<ReservationDto> selectTentativeReservation(Integer companyCd, Integer officeCd, Timestamp reservationDate,Timestamp startTime,boolean notSetFlg, Integer sectionCd);

	/* Add start n.shinki 予約排他制御 */
	@Sql(
			"SELECT count(*) " +
			"FROM reservation " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND kaiin_no = /*kaiinNo*/ " +
				"AND completed_flag = false " +
				"AND delete_flag = false " +
				"AND to_char(reservation_end_time,'yyyyMMdd hh24miss') >= /*targetDateStr*/"
			)
	@Arguments( { "companyCd", "officeCd", "kaiinNo" , "targetDateStr"})
	public Integer selectCountReservation(Integer companyCd, Integer officeCd, String kaiinNo,String targetDateStr);
	/* Add end n.shinki 予約排他制御 */

	@Sql(
			"select count(*)" +
					"from reservation res " +
					"    join office ofi on (res.office_cd = ofi.office_cd)" +
					"    join kokyaku cst on (res.kaiin_no = cst.kya_kaiin_no)" +
					"where res.company_cd = /*companyCd*/ and res.kaiin_no = /*kaiinNo*/ and accept_flg = true"
			)
	@Arguments( { "companyCd", "kaiinNo"})
	public Integer countKarteReservation(Integer companyCd, String kaiinNo);

	@Sql(
			"select " +
					"    res.reservation_cd as resCode  " +
					"    , res.reservation_date as resDate " +
					"    , res.accept_time as accTime " +
					"    , res.of_name as ofName " +
					"    , gdd.gds_goods_name as goodsName " +
					"    , red.reservation_goods_tantou_name as tantouName " +
					"    , red.reservation_goods_price as goodsPrice  " +
					"    , SUB1.sum_price as sumPrice  " +
					"    , SUB2.res_count as resCount  " +
					"from (" +
					"    select  " +
					"        res.reservation_cd  " +
					"        , res.company_cd" +
					"        , res.office_cd" +
					"        , res.term_id" +
					"        , res.reservation_date" +
					"        , res.accept_time" +
					"        , ofi.of_name " +
					"    from reservation res  " +
					"        join office ofi on (res.office_cd = ofi.office_cd) " +
					"        join kokyaku cst on (res.kaiin_no = cst.kya_kaiin_no) " +
					"    where res.company_cd = /*companyCd*/ and res.kaiin_no = /*kaiinNo*/ and accept_flg = true " +
					"        /*IF limit!=0*/OFFSET /*offset*/0 LIMIT /*limit*/10/*END*/ ) AS res" +
					"    join reservation_details red on  " +
					"        (res.company_cd = red.company_cd  " +
					"         and res.office_cd = red.office_cd  " +
					"         and res.term_id = red.term_id  " +
					"         and res.reservation_cd = red.reservation_cd) " +
					"        join goods gdd on (red.goods_id = gdd.gds_goods_id) " +
					"    join (select reservation_cd, office_cd, term_id, SUM(reservation_goods_price * reservation_goods_amount) as sum_price " +
					"        from reservation_details where company_cd = /*companyCd*/ group by reservation_cd, office_cd, term_id) as SUB1 " +
					"         on (SUB1.reservation_cd = res.reservation_cd and SUB1.office_cd = res.office_cd and SUB1.term_id = res.term_id)  " +
					"    join (select reservation_cd, office_cd, term_id, COUNT(reservation_cd) as res_count " +
					"        from reservation_details where company_cd = /*companyCd*/ group by reservation_cd, office_cd, term_id) as SUB2" +
					"         on (SUB2.reservation_cd = res.reservation_cd and SUB2.office_cd = res.office_cd and SUB2.term_id = res.term_id)  " +
					"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_ASC*/ORDER BY res.accept_time ASC /*END*/ " +
					// 降順
					"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_DESC*/ORDER BY res.accept_time DESC /*END*/ "
					// 件数制限が指定されているときは取得件数を制限する
			)
	@Arguments( { "companyCd", "kaiinNo", "sortType", "offset", "limit" })
	public List<Map<String, Object>> selectKarteReservation(Integer companyCd, String kaiinNo, String sortType, int offset, int limit);

	/**
	 * 会員の予約のある年の一覧を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"DISTINCT cast(to_char(reservation_date,'yyyy') AS integer) " +
			"FROM " +
				"reservation " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kaiin_no = /*kaiinNo*/ " +
				"AND NOT delete_flag " +
			"ORDER BY " +
				"cast(to_char(reservation_date,'yyyy') AS integer) DESC ")
	@Arguments({"companyCd", "kaiinNo"})
	public List<Integer> selectReservationYearByKaiinNo(Integer companyCd, String kaiinNo);

	/**
	 * 店舗毎会員の年毎の予約件数を取得する（電子カルテ用）
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @param year
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"reservation " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"/*IF officeCd!=null*/ AND office_cd = /*officeCd*/ /*END*/ " +
				"AND kaiin_no = /*kaiinNo*/ " +
				"AND cast(to_char(reservation_date,'yyyy') AS integer) = /*year*/ " +
				"AND NOT delete_flag ")
	@Arguments({"companyCd", "officeCd", "kaiinNo", "year"})
	public Integer selectCountYearKarteReservation(Integer companyCd, Integer officeCd, String kaiinNo, Integer year);

	/**
	 * 店舗毎会員の年毎の予約順番を取得する（電子カルテ用）
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @param year
	 * @return
	 */
	@Sql(	"SELECT " +
				"disp_order " +
			"FROM ( " +
				"SELECT " +
					"row_number() OVER(ORDER BY reservation_start_time DESC, reservation_end_time DESC ) AS disp_order, " +
					"office_cd, " +
					"term_id, " +
					"reservation_cd " +
				"FROM " +
					"reservation " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"/*IF schOfficeCd!=null*/ AND office_cd = /*schOfficeCd*/ /*END*/ " +
					"AND kaiin_no = /*kaiinNo*/ " +
					"AND cast(to_char(reservation_date,'yyyy') AS integer) = /*year*/ " +
					"AND NOT delete_flag " +
			") r " +
			"WHERE " +
				"/*IF schOfficeCd!= null*/office_cd = /*schOfficeCd*/ AND /*END*/ " +
				"term_id = /*termId*/ " +
				"AND reservation_cd = /*reservationCd*/ ")
	@Arguments({"companyCd", "schOfficeCd", "kaiinNo", "year", "officeCd", "termId", "reservationCd"})
	public Integer selectDispOrderYearKarteReservation(Integer companyCd, Integer schOfficeCd, String kaiinNo, Integer year, Integer officeCd, String termId, Long reservationCd);

	/**
	 * 店舗毎会員の年毎の予約一覧を取得する（電子カルテ用）
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @param year
	 * @return
	 */
	@Sql(	"SELECT " +
				"row_number() OVER(ORDER BY r.reservation_start_time DESC, r.reservation_end_time DESC ) AS disp_order, " +
				"r.*, " +
				"o.of_name, " +
				"COALESCE(length(k.memo_text),0) > 0 AS karte_memo_flag, " +
				"COALESCE(length(k.image_path1),0) + " +
				"COALESCE(length(k.image_path2),0) + " +
				"COALESCE(length(k.image_path3),0) + " +
				"COALESCE(length(k.image_path4),0) " +
				"> 0 AS karte_image_flag " +
			"FROM " +
				"reservation r " +
			"LEFT JOIN " +
				"karte k " +
			"ON " +
				"k.company_cd = /*companyCd*/ " +
				"AND r.company_cd = k.company_cd " +
				"AND r.office_cd = k.office_cd " +
				"AND r.term_id = k.term_id " +
				"AND r.reservation_cd = k.reservation_cd " +
			"LEFT JOIN " +
				"office o " +
			"ON " +
				"o.company_cd = /*companyCd*/ " +
				"AND r.company_cd = o.company_cd " +
				"AND r.office_cd = o.office_cd  " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"/*IF officeCd!=null*/ AND r.office_cd = /*officeCd*/ /*END*/ " +
				"AND r.kaiin_no = /*kaiinNo*/ " +
				"AND cast(to_char(r.reservation_date,'yyyy') AS integer) = /*year*/ " +
				"AND NOT r.delete_flag " +
			"ORDER BY " +
				"r.reservation_start_time DESC, " +
				"r.reservation_end_time DESC " +
			"/*IF offset!=null*/OFFSET /*offset*/ /*END*/ " +
			"/*IF limit!=null*/LIMIT /*limit*/ /*END*/ ")
	@Arguments({"companyCd", "officeCd", "kaiinNo", "year", "offset", "limit"})
	public List<ReservationDto> selectYearKarteReservation(Integer companyCd, Integer officeCd, String kaiinNo, Integer year, Integer offset, Integer limit);


	public static final String SELECT_RESERVATION_PERIOD_ONE_STAFF =
		SELECT_RESERVATION_KOKYAKU +
			", " +
			"case when rsf.ha_user_id is not null then " +
			"EXTRACT(EPOCH FROM date_trunc('minute',rsf.reservation_end_time - rsf.reservation_start_time) ) / 60 " +
			"else " +
			"EXTRACT(EPOCH FROM date_trunc('minute',r.reservation_end_time - r.reservation_start_time) ) / 60 " +
			"end AS reservation_minute, " +
			"case when rsf.ha_user_id is not null then " +
			"EXTRACT(EPOCH FROM date_trunc('minute',rsf.reservation_start_time - to_timestamp(/*startTime*/,'YYYY-MM-DD HH24:MI:SS') ) ) / 60 " +
			"else " +
			"EXTRACT(EPOCH FROM date_trunc('minute',r.reservation_start_time - to_timestamp(/*startTime*/,'YYYY-MM-DD HH24:MI:SS') ) ) / 60 " +
			"end AS relative_start_minute " +
			", r.abbreviate_name " +
			", tr.cancel_flag as cancel_flag " +

			//売上で登録された割引総額を参照
			"/*IF refDiscountFlg*/" +
				//割引総額
				SELECT_R_DISCOUNT_ALL_SQL +
				//使用割引券の有無
				SELECT_P_DISCOUNT_TICKET_EXISTS_FLG_SQL +
			"-- ELSE " +
				", null as r_discount_all " +
				", false as p_discount_ticket_exists_flg " +
			"/*END*/" +

		FROM_RESERVATION_KOKYAKU +
		"LEFT OUTER JOIN tentative_reservation tr ON " +
		" r.company_cd = tr.company_cd " +
		"AND r.office_cd = tr.office_cd " +
		"AND r.t_reservation_cd = tr.t_reservation_cd " +

		//売上で登録された割引総額を参照
		"/*IF refDiscountFlg*/" + LEFT_JOIN_SALES_SQL + "/*END*/ " +

		"WHERE " +
			"r.company_cd = /*companyCd*/ " +
			"AND r.office_cd = /*officeCd*/ " +
			"AND NOT r.delete_flag " +
			"AND to_char(r.reservation_date, 'yyyymmdd') between /*reservationDateFrom*/ AND /*reservationDateTo*/ ";

	/**
	 * 期間内で対象スタッフの予約件数を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param tantouId
	 * @param reservationDateFrom
	 * @param reservationDateTo
	 * @param startTime 予約表の開始時間
	 * @param refDiscountFlg true 売上で登録された割引を参照する（Eサロン用）
	 * @return
	 */
	@Sql(
		"select count(1) from (" +
		SELECT_RESERVATION_PERIOD_ONE_STAFF +
		") as t1 where " +
			"/*IF tantouId == null*/ " +
			"t1.tantou_id IS NULL " +
			"-- ELSE " +
			"t1.tantou_id = /*tantouId*/ " +
			"/*END*/ "
		)
	@Arguments({"companyCd", "officeCd", "tantouId", "reservationDateFrom" , "reservationDateTo" , "startTime", "refDiscountFlg"})
	public int selectCountReservationPeriodOneStaff(Integer companyCd, Integer officeCd, String tantouId, String reservationDateFrom, String reservationDateTo, Timestamp startTime, boolean refDiscountFlg);

	/**
	 * 期間内で対象スタッフの予約を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param tantouId
	 * @param reservationDateFrom
	 * @param reservationDateTo
	 * @param startTime 予約表の開始時間
	 * @param refDiscountFlg true 売上で登録された割引を参照する（Eサロン用）
	 * @return
	 */
	@Sql(
		"select * from (" +
		SELECT_RESERVATION_PERIOD_ONE_STAFF +
		") as t1 where " +
			"/*IF tantouId == null*/ " +
			"t1.tantou_id IS NULL " +
			"-- ELSE " +
			"t1.tantou_id = /*tantouId*/ " +
			"/*END*/ " +
		"ORDER BY " +
			"t1.web_reg_flg desc, " +
			"t1.company_cd ASC, " +
			"t1.office_cd ASC, " +
			"t1.term_id ASC, " +
			"t1.reservation_cd ASC "
		)
	@Arguments({"companyCd", "officeCd", "tantouId", "reservationDateFrom" , "reservationDateTo" , "startTime", "refDiscountFlg"})
	public List<ReservationDto> selectReservationPeriodOneStaff(Integer companyCd, Integer officeCd, String tantouId, String reservationDateFrom, String reservationDateTo, Timestamp startTime, boolean refDiscountFlg);


	public static final String SELECT_TENTATIVE_RESERVATION_PERIOD_ONE_STAFF =
		TENTATIVE_RESERVATION_SQL +
		"WHERE " +
			"r.company_cd = /*companyCd*/ " +
			"AND r.office_cd = /*officeCd*/ " +
			"AND NOT r.delete_flag " +
			"AND to_char(r.reservation_date,'yyyymmdd') between /*reservationDateFrom*/ and /*reservationDateTo*/ ";

	/**
	 * 期間内で対象スタッフの仮予約件数を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param tantouId
	 * @param reservationDateFrom
	 * @param reservationDateTo
	 * @param startTime 予約表の開始時間
	 * @return
	 */
	@Sql(
		"SELECT count(1) FROM (" +
		SELECT_TENTATIVE_RESERVATION_PERIOD_ONE_STAFF +
		") as t1 where " +
			"/*IF tantouId == null*/ " +
			"t1.tantou_id IS NULL " +
			"-- ELSE " +
			"t1.tantou_id = /*tantouId*/ " +
			"/*END*/ "
		)
	@Arguments( { "companyCd", "officeCd", "tantouId", "reservationDateFrom" , "reservationDateTo" ,"startTime"})
	public int selectCountTentativeReservationPeriodOneStaff(Integer companyCd, Integer officeCd, String tantouId, String reservationDateFrom, String reservationDateTo ,Timestamp startTime);

	/**
	 * 期間内で対象スタッフの仮予約を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param tantouId
	 * @param reservationDateFrom
	 * @param reservationDateTo
	 * @param startTime 予約表の開始時間
	 * @return
	 */
	@Sql(
		"SELECT * FROM (" +
		SELECT_TENTATIVE_RESERVATION_PERIOD_ONE_STAFF +
		") as t1 where " +
			"/*IF tantouId == null*/ " +
			"t1.tantou_id IS NULL " +
			"-- ELSE " +
			"t1.tantou_id = /*tantouId*/ " +
			"/*END*/ " +
		"ORDER BY " +
			"t1.company_cd ASC, " +
			"t1.office_cd ASC, " +
			"t1.term_id ASC, " +
			"t1.reservation_cd ASC "
		)
	@Arguments( { "companyCd", "officeCd", "tantouId", "reservationDateFrom" , "reservationDateTo" ,"startTime"})
	public List<ReservationDto> selectTentativeReservationPeriodOneStaff(Integer companyCd, Integer officeCd, String tantouId, String reservationDateFrom, String reservationDateTo ,Timestamp startTime);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ生成
	 *
	 * @return
	 */
	@Sql(
		"CREATE TEMPORARY TABLE data_archive_reservation AS " +
			"SELECT company_cd, office_cd, term_id, reservation_cd, kaiin_no " +
			"FROM reservation " +
			"JOIN(" +
				"SELECT company_cd, CASE WHEN param_value IS NULL THEN " +
					"(CURRENT_DATE + CAST('-3 months' AS INTERVAL)) " +
				"ELSE " +
					"(CURRENT_DATE + CAST((param_value * -1) || ' months' AS INTERVAL)) " +
				"END AS target_date " +
				"FROM company c " +
				"LEFT JOIN(" +
					"SELECT company_cd, param_value::int4 AS param_value " +
					"FROM c_param_mast WHERE param_cd='pos.data_archive.months'" +
				")p USING(company_cd) " +
			")p USING(company_cd) " +
			"WHERE company_cd IN(" +
				"SELECT company_cd " +
				"FROM(" +
					"SELECT ev.company_cd, ev.env_value, cv.param_value AS com_value, " +
						"COALESCE(cv.param_value, ev.env_value) AS param_value " +
					"FROM(" +
						"SELECT c.company_cd, pm.param_value AS env_value, pm.param_cd " +
						"FROM param_mast pm, company c " +
						"WHERE pm.param_cd = 'pos.data_archive.auto'" + // パラメータコード指定
					")ev " +
					"LEFT JOIN c_param_mast cv " +
						"ON cv.company_cd = ev.company_cd " +
						"AND cv.param_cd = ev.param_cd" +
				")pv " +
				"WHERE param_value = 'on'" +
			") " +
		//	"AND reservation_date <= (CURRENT_DATE + CAST('-3 months' AS INTERVAL)) " + // 3ヶ月以前を対象とする
			"AND reservation_date <= p.target_date " +                                  // ↑パラメータ化
			"AND sync_key_date != '1900-01-01 00:00:00' AND sync_kbn != '9' "           // 同期外や対処済みを除く
	)
	@Arguments({})
	public void createDataArchiveTemp();

	/**
	 * POS側データ削除（アーカイブ）自動化対象インデックス生成
	 *
	 * @return
	 */
	@Sql(
		"CREATE INDEX idx_data_archive_reservation ON data_archive_reservation(" +
			"company_cd, office_cd, term_id, reservation_cd, kaiin_no)"
	)
	@Arguments({})
	public void createDataArchiveIndex();

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE reservation tb1 " +
		"SET sync_kbn = '9', " +
			"upd_user = '" + HmConst.BATCH_SYSTEM_USERID + "', " +
			"upd_date = CURRENT_TIMESTAMP " +
		"FROM data_archive_reservation tb2 " +
		"WHERE tb1.company_cd = tb2.company_cd " +
			"AND tb1.office_cd = tb2.office_cd " +
			"AND tb1.term_id = tb2.term_id " +
			"AND tb1.reservation_cd = tb2.reservation_cd " +
			"AND tb1.sync_key_date != '1900-01-01 00:00:00' AND tb1.sync_kbn != '9' " // 同期外や対処済みを除く
	)
	@Arguments({})
	public void updateDataArchiveSyncKbn();

	/**
	 * 変更前の会員番号から会員番号を更新する
	 * @param companyCd
	 * @param fromSalKaiinNo
	 * @param toSalKaiinNo
	 * @param userId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"reservation " +
			"SET " +
				"kaiin_no = /*toKaiinNo*/ , " +
				"upd_user = /*userId*/ , " +
				"upd_date = current_timestamp " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kaiin_no = /*fromKaiinNo*/ ")
	@Arguments({"companyCd", "fromKaiinNo", "toKaiinNo", "userId"})
	public int updateKaiinNoByKaiinNo(Integer companyCd, String fromKaiinNo, String toKaiinNo, String userId);

	/**
	 * 会計したレシート番号から取得
	 * @param companyCd
	 * @param salOfficeCd
	 * @param salTermId
	 * @param salesNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"reservation " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND sal_office_cd = /*salOfficeCd*/ " +
				"AND sal_term_id = /*salTermId*/ " +
				"AND sales_no = /*salesNo*/ ")
	@Arguments({"companyCd", "salOfficeCd", "salTermId", "salesNo"})
	public ReservationDto selectBySalesNo(Integer companyCd, Integer salOfficeCd, String salTermId, Integer salesNo);

	/**
	 * 直近の予約情報を取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
		" SELECT " +
		"     * " +
		" FROM " +
		"     reservation r1 " +
		" WHERE " +
		"     r1.company_cd = /*companyCd*/ " +
		" AND r1.kaiin_no = /*kaiinNo*/ " +
		" AND EXISTS( " +
		"         SELECT " +
		"             'X' " +
		"         FROM " +
		"             reservation sr1 " +
		"         GROUP BY " +
		"             sr1.company_cd " +
		"             ,sr1.kaiin_no " +
		"         HAVING r1.company_cd = sr1.company_cd " +
		"     AND r1.kaiin_no = sr1.kaiin_no " +
		"     AND r1.reservation_end_time = MAX(sr1.reservation_end_time) " +
		"     ) "
	)
	@Arguments({"companyCd", "kaiinNo"})
	public ReservationDto selectLatestReservation(Integer companyCd, String kaiinNo);

	/**
	 * push結果更新
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param pushResults
	 * @param pushDate
	 * @return
	 */
	@Sql(
        "update reservation set reminder_push_results = /*pushResults*/, reminder_push_date = /*pushDate*/ " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "and office_cd = /*officeCd*/ " +
        "and term_id = /*termId*/ " +
        "and reservation_cd = /*reservationCd*/ "
			)
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd", "pushResults", "pushDate" })
	public int updateReminderPushResults(Integer companyCd, Integer officeCd, String termId, Long reservationCd, String pushResults, Timestamp pushDate);

	/**
	 * 店舗、顧客から直近の予約を取得
	 * @param companyCd
	 * @param officeCd
	 * @param
	 * @return
	 */
	@Sql(	"SELECT " +
				"r.*" +
			"FROM " +
				"reservation r " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND r.kaiin_no = /*kyaKaiinNo*/ " +
				"AND r.reservation_end_time > current_timestamp " +
				"AND NOT r.completed_flag " +
				"AND NOT r.delete_flag " +
			"ORDER BY " +
				"reservation_date ASC, reservation_start_time ASC, reservation_end_time ASC " +
			"LIMIT 1 ")
	@Arguments({"companyCd", "officeCd", "kyaKaiinNo"})
	public ReservationDto selectFirstReservation(Integer companyCd, Integer officeCd, String kyaKaiinNo);

	/**
	 * 会社コード、オフィスコードをキーに取得(LMアプリで使用)
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @return
	 */
	@Sql(	"SELECT " +
				"r.*," +
				"o.of_name as of_name, " +
				"hu.ha_user_name as tantou_name, " +
				"rtm.syoukai_eye_catching_img_url " +
			"FROM " +
				"reservation r " +

				"left outer join hansoku_user hu on (hu.company_cd = r.company_cd AND hu.ha_user_id = r.tantou_id) " +
				"left outer join office o on (o.company_cd = r.company_cd AND o.office_cd = r.office_cd) " +
				"left outer join reservation_text_management rtm on (rtm.company_cd = r.company_cd and rtm.office_cd = r.office_cd) " +

			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
			"AND " +
				"r.kaiin_no = /*kyaKaiinNo*/ " +
			"AND " +
			"	r.completed_flag != true " +
			"AND " +
				"NOT r.delete_flag " +
			"/*IF sortType == null*/" +
			"ORDER BY reservation_date ASC, reservation_start_time ASC, reservation_end_time ASC " +
			"/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RESERVATION_START_TIME_ASC*/ORDER BY reservation_date ASC, reservation_start_time ASC, reservation_end_time ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RESERVATION_START_TIME_DESC*/ORDER BY reservation_date DESC, reservation_start_time DESC, reservation_end_time DESC/*END*/ "+
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/5 "

			)
	@Arguments( { "companyCd", "kyaKaiinNo", "dispCntFrom", "dispCnt", "sortType" } )
	public List<ReservationDto> selectReservationByKaiinNoLM(Integer companyCd, String kyaKaiinNo, int dispCntFrom, int dispCnt, String sortType);

	/**
	 * 対象日付の同じ商品を持つ予約
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate YYYYMMDD
	 * @param goodsIdList
	 * @return
	 */
	@Sql(
		"select coalesce(rs.reservation_start_time, r.reservation_start_time) as reservation_start_time, coalesce(rs.reservation_end_time, r.reservation_end_time) as reservation_end_time from reservation r " +
		"LEFT JOIN " +
			"reservation_staff rs " +
		"ON " +
			"rs.company_cd = r.company_cd " +
			"AND rs.office_cd = r.office_cd " +
			"AND rs.term_id = r.term_id " +
			"AND rs.reservation_cd = r.reservation_cd " +
			"AND rs.delete_flg = false " +
		"where " +
			"r.company_cd = /*companyCd*/ " +
			"and r.office_cd = /*officeCd*/ " +
			"and r.delete_flag != true " +
			"and to_char(reservation_date, 'yyyymmdd') = /*reservationDate*/ " +
			"and exists ( " +
				"select 1 from reservation_details rd " +
				"where " +
				"r.company_cd = rd.company_cd " +
				"and r.office_cd = rd.office_cd " +
				"and r.term_id = rd.term_id " +
				"and r.reservation_cd = rd.reservation_cd " +
				"and rd.goods_id in /*goodsIdList*/('bbb', 'aaa') " +
				"and (rs.ha_user_id = rd.reservation_goods_tantou_id or rd.reservation_goods_tantou_id is null) " +
			") " +
		"order by reservation_start_time, reservation_end_time"
		)
	@Arguments({ "companyCd", "officeCd", "reservationDate", "goodsIdList" })
	public List<ReservationDto> selectReservationByGoodsId(Integer companyCd, Integer officeCd, String reservationDate, List<String> goodsIdList);

	/**
	 * 会社コード、オフィスコード、会員番号をキーに取得
	 * @param companyCd
	 * @param officeCd
	 * @param kyaKaiinNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"r.*," +
				"hu.ha_user_name as tantou_name " +
			"FROM " +
				"reservation r " +
				"left outer join hansoku_user hu on (hu.company_cd = r.company_cd AND hu.ha_user_id = r.tantou_id) " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
			"AND " +
				"r.office_cd = /*officeCd*/ " +
			"AND " +
				"r.kaiin_no = /*kyaKaiinNo*/ " +
			"AND " +
				"r.reservation_end_time > current_timestamp " +
			"AND " +
			"	r.completed_flag != true " +
			"AND " +
				"NOT r.delete_flag "

			)
	@Arguments( { "companyCd", "officeCd", "kyaKaiinNo" } )
	public List<ReservationDto> selectReservationByOfficeCdKaiinNo(Integer companyCd, Integer officeCd, String kyaKaiinNo);


	/**
	 * 会社コード、オフィスコードをキーに当月内の予約を取得（カレンダー）（POSポータル用HMMA02840）2019/8/19
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @param year
	 * @param month
	 * @return
	 */
	@Sql(	"SELECT DISTINCT " +
				"CAST(to_char(reservation_date,'DD') AS decimal) AS reservationDate " +
			"FROM (" +
			SELECT_RESERVATION_KOKYAKU +
			FROM_RESERVATION_KOKYAKU +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"/*IF officeCd != null*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"/*END*/ " +
				"AND NOT r.delete_flag " +
				"AND CAST(to_char(r.reservation_date,'YYYY') AS decimal) = /*year*/ " +
				"AND CAST(to_char(r.reservation_date,'MM') AS decimal) = /*month*/ " +
			" ) as t1 " +
			"where " +
			// "/*IF tantouId != null*/ " +
			"/*IF haUserId != null*/ " +
			// "tantou_id = /*tantouId*/ " +
			"tantou_id = /*haUserId*/ " +
			// "ha_user_id = /*haUserId*/ " +
			"-- ELSE " +
			"tantou_id IS NULL " +
			// "ha_user_id IS NULL " +
			"/*END*/ " +
			// "AND to_timestamp(/*fromYMD*/,'YYYY-MM-DD') <= reservation_end_time " + // 指定年月（開始～終了）
			// "AND to_timestamp(/*toYMD*/,'YYYY-MM-DD') >= reservation_start_time " + // 指定年月（開始～終了）
			// ") " +
			"ORDER BY " +
				"reservationDate ASC " +
			"LIMIT 32 "
			)
	@Arguments( { "companyCd", "officeCd", "haUserId", "year", "month" })
	public List<Integer> selectReservationDateThisMonth(Integer companyCd, Integer officeCd,  String haUserId, Integer year, Integer month);



	/**
	 * 会社コード、オフィスコードをキーに当月内の予約を取得（POSポータル用HMMA02840）2019/8/19
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @param fromYMD
	 * @param toYMD
	 * @param limitCnt
	 * @return
	 */
	@Sql(	"SELECT DISTINCT " +
				"to_char(reservation_date, 'YYYY/MM/DD') || " +
				"'-' || " +
				"to_char(reservation_start_time, 'HH24:MI') || " +
				"'-' || " +
				"to_char(reservation_end_time, 'HH24:MI') as reservationDTString " +
			"FROM (" +
			SELECT_RESERVATION_KOKYAKU +
			FROM_RESERVATION_KOKYAKU +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"/*IF officeCd != null*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"/*END*/ " +
				"AND NOT r.delete_flag " +
				"AND to_timestamp(/*fromYMD*/,'YYYY-MM-DD') <= reservation_date " + // 指定年月（開始～終了）
				"AND to_timestamp(/*toYMD*/,'YYYY-MM-DD') >= reservation_date " + // 指定年月（開始～終了）
			" ) as t1 " +
			"where " +
			// "/*IF tantouId != null*/ " +
			"/*IF haUserId != null*/ " +
			// "tantou_id = /*tantouId*/ " +
			"tantou_id = /*haUserId*/ " +
			// "ha_user_id = /*haUserId*/ " +
			"-- ELSE " +
			"tantou_id IS NULL " +
			// "ha_user_id IS NULL " +
			"/*END*/ " +
			// "AND to_timestamp(/*fromYMD*/,'YYYY-MM-DD') <= reservation_end_time " + // 指定年月（開始～終了）
			// "AND to_timestamp(/*toYMD*/,'YYYY-MM-DD') >= reservation_start_time " + // 指定年月（開始～終了）
			// ") " +
			"ORDER BY " +
				"reservationDTString ASC " +
				// "reservation_start_time ASC,reservation_end_time ASC " +
			"LIMIT /*limitCnt*/ "
				//"LIMIT 100 "
			)
	@Arguments( { "companyCd", "officeCd", "haUserId", "fromYMD", "toYMD", "limitCnt" })
	public List<String> selectReservationFromThisMonth(Integer companyCd, Integer officeCd,  String haUserId, String fromYMD, String toYMD, Integer limitCnt);
	
	
	
	//SQL for getting the interview questions and the answers
	
		/**
		 * 会計データ移行の顧客一覧
		 * @param companyCd
		 * @param fromDate
		 * @param toDate
		 * @param seoarator
		 * @param dispCntFrom
		 * @param dispCnt
		 * @author Amit
		 * @return
		 */
		@Sql("select "
				+ "r.reservation_cd , "
				+ "k.kya_kaiin_no , "
				+ "coalesce(string_agg(distinct(o.office_cd)::text,/*separator*/),'') as officeCds,   "
				+ "coalesce(string_agg(distinct(o.of_name)::text,/*separator*/),'') as officeNames,  "
				+ "to_char(max(kfbd.upd_date),'yyyy/MM/DD HH24:mm:ss') as lastInputDateString, "
				+ "to_char(r.reservation_date,'yyyy/MM/DD HH24:mm:ss') as reservationDateString , "
				+ "k.kokyaku_cd , "
				+ "k.kya_name, "
				+ "(select json_agg(to_json(daa.*))   "
				+ "from (select  "
				+ "q.title_category_cd::text  as q_cd, "
				+ "q.title_category_name as q_text, "
				+ "coalesce(string_agg(a.details_category_cd::text, /*separator*/),'') as answerChoiceCds, "
				+ "(case    "
				+ "	when coalesce(string_agg(c.details_category_name ::text,/*separator*/),'') = '' then coalesce(a.details_text_free_answer,'')  "
				+ "	else coalesce(string_agg(c.details_category_name::text,/*separator*/),'')   "
				+ "end) as answerChoiceTexts    "
				+ "from "
				+ "karte_feature_beauty_diagnosis a "
				+ "inner join beauty_diagnosis_title q on q.title_category_cd = a.title_category_cd  "
				+ "left join beauty_diagnosis_details c on a.details_category_cd = c.details_category_cd  "
				+ "where a.reservation_cd = r.reservation_cd and a.company_cd = r.company_cd and a.term_id = r.term_id and a.office_cd = r.office_cd  "
				+ "group by q.title_category_cd,q.title_category_name,q.title_kbn,a.details_text_free_answer "
				+ "having DATE_TRUNC('day', max(a.upd_date)) between /*fromDate*/ AND /*toDate*/) as daa) as diagnosisAnswerJSON "
				+ "from  "
				+ "reservation r "
				+ "inner join kokyaku k on k.kya_kaiin_no = r.kaiin_no and r.company_cd = k.company_cd  "
				+ "left join office o on o.office_cd = r.office_cd "
				+ "inner JOIN karte_feature_beauty_diagnosis kfbd "
				+ "ON r.company_cd = kfbd.company_cd "
				+ "AND r.office_cd = kfbd.office_cd "
				+ "AND r.term_id = kfbd.term_id "
				+ "AND r.reservation_cd = kfbd.reservation_cd "
				+ "AND NOT r.delete_flag "
				+ "and kfbd.company_cd = /*companyCd*/ and not r.delete_flag "			
				+ "group by r.reservation_cd, k.kokyaku_cd , r.reservation_date,r.company_cd,r.term_id,r.office_cd  "
				+ "having DATE_TRUNC('day', max(kfbd.upd_date)) BETWEEN /*fromDate*/ AND /*toDate*/ "
				+ "order by r.reservation_cd "
				+ "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
		@Arguments({"companyCd", "fromDate", "toDate", "separator", "dispCntFrom","dispCnt"})
		public List<ReservationDto> getBeautyDiagnosisAnswersForCSVExport(Integer companyCd, String fromDate, String toDate,String separator, Integer dispCntFrom, Integer dispCnt);
	
	
	
	
}
