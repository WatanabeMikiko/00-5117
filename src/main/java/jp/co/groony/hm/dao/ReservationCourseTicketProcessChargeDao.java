/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.ReservationCourseTicketProcessChargeDto;

/**
 * コースチケット商品工程施術担当者（予約時）
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ReservationCourseTicketProcessChargeDto.class)
public interface ReservationCourseTicketProcessChargeDao {

	/**
	 * @param reservationCourseTicketProcessChargeDto
	 * @return
	 */
	public int insert(
			ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto);

	/**
	 * @param reservationCourseTicketProcessChargeDto
	 * @return
	 */
	public int update(
			ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto);

	/**
	 * 予約内でのコースチケット商品工程施術担当者連番を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(
		"SELECT max(reservation_course_ticket_process_charge_no) from reservation_course_ticket_process_charge where " +
		"company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and term_id = /*termId*/ and reservation_cd = /*reservationCd*/"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" } )
	public int selectMaxReservationCourseTicketProcessChargeNo(Integer companyCd, Integer officeCd, String termId, Integer reservationCd);

	/**
	 *
	 * 予約詳細によりコースチケット商品工程担当者を取得
	 *
	 * 最初のselectは予約詳細に紐付くコースチケット商品工程担当
	 * unionのselectは予約時、コースチケット商品工程担当者未設定の商品工程
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param reservationDetailsCd
	 * @return
	 */
	@Sql(
		"select	" +
		"company_cd,	" +
        "office_cd, " +
        "term_id, " +
        "reservation_cd, " +
        "sales_course_tickets_no, " +
        "sales_round_no, " +
        "sales_course_tickets_office_cd, " +
        "sales_course_tickets_term_id, " +
        "goods_id, " +
        "process_id, " +
        "process_name, " +
        "ha_user_id, " +
        "ha_user_name, " +
        "rpc_power_flg, " +
        "rpc_sale_proceeds, " +
        "rpc_work_point, " +
        "rpc_delete_flg, " +
        "reservation_course_ticket_process_charge_no, " +
        "rpc_master_disp_order, " +
        "rpc_master_money_division, " +
        "rpc_master_work_point, " +
        "rpc_master_money_division_kbn, " +
        "ha_user_sex, " +
        "reservation_capacity, " +
        "reg_user, " +
        "reg_date, " +
        "upd_user, " +
        "upd_date " +
        "from " +
		"(select " +
		"ctpc.company_cd, " +
        "ctpc.office_cd, " +
        "ctpc.term_id, " +
        "ctpc.reservation_cd, " +
        "ctpc.sales_course_tickets_no, " +
        "ctpc.sales_round_no, " +
        "ctpc.sales_course_tickets_office_cd, " +
        "ctpc.sales_course_tickets_term_id, " +
        "ctpc.goods_id, " +
        "ctpc.process_id, " +
        "ctpc.process_name, " +
        "ctpc.ha_user_id, " +
        "ctpc.ha_user_name, " +
        "ctpc.rpc_power_flg, " +
        "ctpc.rpc_sale_proceeds, " +
        "ctpc.rpc_work_point, " +
        "ctpc.rpc_delete_flg, " +
        "ctpc.reservation_course_ticket_process_charge_no, " +
        "ctpc.rpc_master_disp_order, " +
        "ctpc.rpc_master_money_division, " +
        "ctpc.rpc_master_work_point, " +
        "ctpc.rpc_master_money_division_kbn, " +
        "usr.ha_user_sex as ha_user_sex, " +
        "usr.reservation_capacity as reservation_capacity, " +
        "ctpc.reg_user as reg_user, " +
        "ctpc.reg_date as reg_date, " +
        "ctpc.upd_user as upd_user, " +
        "ctpc.upd_date as upd_date " +
        "from sales_course_tickets_details sctd " +
        "inner join reservation_course_ticket_process_charge ctpc " +
        "on (sctd.company_cd = ctpc.company_cd and sctd.reserve_office_cd = ctpc.office_cd " +
        "and sctd.reserve_term_id = ctpc.term_id " +
        "and sctd.reservation_cd = ctpc.reservation_cd and sctd.sales_course_tickets_no = ctpc.sales_course_tickets_no and sctd.sales_round_no = ctpc.sales_round_no and ctpc.rpc_delete_flg = false) " +
        "left join hansoku_user usr on (ctpc.company_cd = usr.company_cd and ctpc.ha_user_id = usr.ha_user_id) " +
       	"where " +
       	"sctd.company_cd = /*companyCd*/ " +
       	"/*IF officeCd != null*/" + "and sctd.reserve_office_cd = /*officeCd*/ " + "/*END*/ " +
       	"/*IF termId != null*/" + "and sctd.reserve_term_id = /*termId*/ " + "/*END*/ " +
       	"/*IF reservationCd != null*/" + "and sctd.reservation_cd = /*reservationCd*/ " + "/*END*/ " +
       	"and sctd.sales_course_tickets_no = /*salesCourseTicketsNo*/ " +
       	"and sctd.sales_round_no = /*salesRoundNo*/ " +
       	// "and sctd.delete_flag = false " +
		"union " +
		"select " +
		"sctd.company_cd, " +
        "sctd.reserve_office_cd as office_cd, " +
        "sctd.reserve_term_id as term_id, " +
        "sctd.reservation_cd, " +
        "0 as sales_course_tickets_no, " +
        "0 as sales_round_no, " +
        "0 as sales_course_tickets_office_cd, " +
        "null as sales_course_tickets_term_id, " +
        "sctd.goods_id, " +
        "process.process_id, " +
        "process.process_name, " +
        "null as ha_user_id, " +
        "null as ha_user_name, " +
        "true as rpc_power_flg, " +
        "process.money_division, " +
        "process.work_point, " +
        "false as rpc_delete_flg, " +
        "0 as reservation_course_ticket_process_charge_no, " +
        "process.disp_order as rpc_master_disp_order, " +
        "process.money_division as rpc_master_money_division, " +
        "process.work_point as rpc_master_work_point, " +
        "process.money_division_kbn as rpc_master_money_division_kbn, " +
        "null as ha_user_sex, " +
        "null as reservation_capacity, " +
        "null as reg_user, " +
        "null as reg_date, " +
        "null as upd_user, " +
        "null as upd_date " +
		"from sales_course_tickets_details sctd " +
		"inner join goods_details gd on " +
		"gd.company_cd = sctd.company_cd " +
		"AND gd.gdd_goods_id = sctd.goods_id " +
		"AND gd.office_cd = sctd.office_cd " +
		"inner join (select pro.process_name, prd.* from process pro " +
		"		inner join process_round prd on (pro.company_cd = prd.company_cd and pro.office_cd = prd.office_cd and pro.process_id = prd.process_id and prd.delete_flg = false) where pro.delete_flg = false) process " +
		"on (sctd.company_cd = process.company_cd and sctd.office_cd = process.office_cd and sctd.goods_id = process.prc_goods_id and " +
		"case when gd.gdd_price_input_flg = false then " +
		"sctd.sales_round_no = process.prc_round_no " +
		"else process.prc_round_no = 0 " +
		"end ) " +
		"where " +
       	"sctd.company_cd = /*companyCd*/ " +
       	"/*IF officeCd != null*/" + "and sctd.reserve_office_cd = /*officeCd*/ " + "/*END*/ " +
       	"/*IF termId != null*/" + "and sctd.reserve_term_id = /*termId*/ " + "/*END*/ " +
       	"/*IF reservationCd != null*/" + "and sctd.reservation_cd = /*reservationCd*/ " + "/*END*/ " +
       	"and sctd.sales_course_tickets_no = /*salesCourseTicketsNo*/ " +
       	"and sctd.sales_round_no = /*salesRoundNo*/ " +
       	// "and sctd.delete_flag = false " +
        "and not exists " +
        "(select 1 from reservation_course_ticket_process_charge " +
        "where rpc_delete_flg = false and company_cd = sctd.company_cd and office_cd = sctd.reserve_office_cd " +
        "and term_id = sctd.reserve_term_id " +
        "and reservation_cd = sctd.reservation_cd and sctd.sales_course_tickets_no = sales_course_tickets_no and sctd.sales_round_no = sales_round_no " +
        ")) as t1 " +
        "order by rpc_master_disp_order, reservation_course_ticket_process_charge_no"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd", "salesCourseTicketsNo", "salesRoundNo" } )
	public List<ReservationCourseTicketProcessChargeDto> selectReservationCourseTicketProcessChargeByReservationCourseTicket(Integer companyCd, Integer officeCd, String termId, Long reservationCd, Integer salesCourseTicketsNo, Integer salesRoundNo);

	/**
	 *
	 * 予約詳細によりコースチケット商品工程担当者を取得
	 *
	 * 最初のselectは予約詳細に紐付くコースチケット商品工程担当
	 * unionのselectは予約時、コースチケット商品工程担当者未設定の商品工程
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param reservationDetailsCd
	 * @return
	 */
	@Sql("select " +
            "pr.company_cd as company_cd, " +
            "pr.office_cd as office_cd, " +
            "pr.prc_goods_id as goods_id, " +
            "pr.prc_round_no as sales_round_no, " +
            "pr.process_id as process_id, " +
            "pr.disp_order as rpc_master_disp_order, " +
            "p.process_name as process_name, " +
            "pr.money_division as rpc_sale_proceeds, " +
            "pr.money_division as rpc_master_money_division, " +
            "pr.work_point as rpc_work_point, " +
            "pr.work_point as rpc_master_work_point, " +
            "pr.money_division_kbn as rpc_master_money_division_kbn, " +
            "true as rpc_power_flg, " +
            "0 as reservation_course_ticket_process_charge_no, " +
            "gd.gdd_price_input_flg as gdd_price_input_flg " +
            "from " +
            "process_round pr " +
            "inner join goods_details gd on " +
            "gd.company_cd = pr.company_cd " +
            "AND gd.gdd_goods_id = pr.prc_goods_id " +
            "AND gd.office_cd = pr.office_cd " +
            "inner join process p on " +
            "(pr.company_cd = p.company_cd and pr.office_cd = p.office_cd and pr.process_id = p.process_id and p.delete_flg = false) " +
            "where " +
            "pr.company_cd = /*companyCd*/ " +
            "/*IF officeCd != null*/" + "and pr.office_cd= /*officeCd*/ " + "/*END*/ " +
            "/*IF goodsId != null*/" + "and pr.prc_goods_id= /*goodsId*/ " + "/*END*/ " +
            "/*IF roundNo != null*/" + "and case gd.gdd_price_input_flg when false then pr.prc_round_no = /*roundNo*/ else pr.prc_round_no = 0 end " + "/*END*/ " +
            "and pr.delete_flg = false " +
            "order by pr.disp_order")
	@Arguments( { "companyCd", "officeCd", "goodsId", "roundNo" } )
	public List<ReservationCourseTicketProcessChargeDto> selectCourseTicketProcessRound(Integer companyCd, Integer officeCd, String termId, Integer roundNo);

	/**
	 * 予約の取消し
	 *
	 * @param companyCd
	 * @param salKaiinNo
	 * @return
	 */
	@Sql(
        "update reservation_course_ticket_process_charge set rpc_delete_flg = true " +
        "where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and term_id = /*termId*/ and reservation_cd = /*reservationCd*/"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" })
	public void updateCancelReservation(Integer companyCd, Integer officeCd, String termId, Long reservationCd);
}