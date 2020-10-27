/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ReservationGoodsProcessChargeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 商品工程施術担当者（予約時）
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ReservationGoodsProcessChargeDto.class)
public interface ReservationGoodsProcessChargeDao {

	/**
	 * @param reservationGoodsProcessChargeDto
	 * @return
	 */
	public int insert(
			ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto);

	/**
	 * @param reservationGoodsProcessChargeDto
	 * @return
	 */
	public int update(
			ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto);

	/**
	 * @param reservationGoodsProcessChargeDto
	 * @return
	 */
	public int delete(
			ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto);

	/**
	 * 予約内での商品工程施術担当者連番を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(
		"SELECT max(reservation_goods_process_charge_no) from reservation_goods_process_charge where " +
		"company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and term_id = /*termId*/ and reservation_cd = /*reservationCd*/"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" } )
	public int selectMaxReservationGoodsProcessChargeNo(Integer companyCd, Integer officeCd, String termId, Integer reservationCd);

	/**
	 *
	 * 予約詳細により商品工程担当者を取得
	 *
	 * 最初のselectは予約詳細に紐付く商品工程担当
	 * unionのselectは予約時、商品工程担当者未設定の商品工程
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
        "goods_id, " +
        "process_id, " +
        "process_name, " +
        "ha_user_id, " +
        "ha_user_name, " +
        "rpc_power_flg, " +
        "rpc_sale_proceeds, " +
        "rpc_work_point, " +
        "rpc_delete_flg, " +
        "reservation_details_cd, " +
        "reservation_goods_process_charge_no, " +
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
		"gpc.company_cd, " +
        "gpc.office_cd, " +
        "gpc.term_id, " +
        "gpc.reservation_cd, " +
        "gpc.goods_id, " +
        "gpc.process_id, " +
        "gpc.process_name, " +
        "gpc.ha_user_id, " +
        "gpc.ha_user_name, " +
        "gpc.rpc_power_flg, " +
        "gpc.rpc_sale_proceeds, " +
        "gpc.rpc_work_point, " +
        "gpc.rpc_delete_flg, " +
        "gpc.reservation_details_cd, " +
        "gpc.reservation_goods_process_charge_no, " +
        "gpc.rpc_master_disp_order, " +
        "gpc.rpc_master_money_division, " +
        "gpc.rpc_master_work_point, " +
        "gpc.rpc_master_money_division_kbn, " +
        "usr.ha_user_sex as ha_user_sex, " +
        "usr.reservation_capacity as reservation_capacity, " +
        "gpc.reg_user as reg_user, " +
        "gpc.reg_date as reg_date, " +
        "gpc.upd_user as upd_user, " +
        "gpc.upd_date as upd_date " +
        "from reservation_details rd " +
        "inner join reservation_goods_process_charge gpc " +
        "on (rd.company_cd = gpc.company_cd and rd.office_cd = gpc.office_cd and rd.term_id = gpc.term_id and rd.reservation_cd = gpc.reservation_cd and rd.reservation_details_cd = gpc.reservation_details_cd and gpc.rpc_delete_flg = false) " +
        "left join hansoku_user usr on (gpc.company_cd = usr.company_cd and gpc.ha_user_id = usr.ha_user_id) " +
       	"where " +
       	"rd.company_cd = /*companyCd*/ " +
       	"and rd.office_cd = /*officeCd*/ " +
       	"and rd.term_id = /*termId*/ " +
       	"and rd.reservation_cd = /*reservationCd*/ " +
       	"and rd.reservation_details_cd = /*reservationDetailsCd*/ " +
       	"and rd.delete_flag = false " +
		"union " +
		"select " +
		"rd.company_cd, " +
        "rd.office_cd, " +
        "rd.term_id, " +
        "rd.reservation_cd, " +
        "rd.goods_id, " +
        "process.process_id, " +
        "process.process_name, " +
        "null as ha_user_id, " +
        "null as ha_user_name, " +
        "true as rpc_power_flg, " +
        "process.money_division, " +
        "process.work_point, " +
        "false as rpc_delete_flg, " +
        "rd.reservation_details_cd, " +
        "0 as reservation_goods_process_charge_no, " +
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
		"from reservation_details rd " +
		"inner join (select pro.process_name, prd.* from process pro " +
		"		inner join process_details prd on (pro.company_cd = prd.company_cd and pro.office_cd = prd.office_cd and pro.process_id = prd.process_id and prd.delete_flg = false) where pro.delete_flg = false) process " +
		"on (rd.company_cd = process.company_cd and rd.office_cd = process.office_cd and rd.goods_id = process.prc_goods_id) " +
       	"where " +
       	"rd.company_cd = /*companyCd*/ " +
       	"and rd.office_cd = /*officeCd*/ " +
       	"and rd.term_id = /*termId*/ " +
       	"and rd.reservation_cd = /*reservationCd*/ " +
       	"and rd.reservation_details_cd = /*reservationDetailsCd*/ " +
       	"and rd.delete_flag = false " +
        "and not exists " +
        "(select 1 from reservation_goods_process_charge " +
        "where rpc_delete_flg = false and company_cd = rd.company_cd and office_cd = rd.office_cd and term_id = rd.term_id and reservation_cd = rd.reservation_cd and reservation_details_cd = rd.reservation_details_cd " +
        ")) as t1 " +
        "order by rpc_master_disp_order, reservation_goods_process_charge_no"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd", "reservationDetailsCd" } )
	public List<ReservationGoodsProcessChargeDto> selectReservationGoodsProcessChargeByReservationGoods(Integer companyCd, Integer officeCd, String termId, Integer reservationCd, Integer reservationDetailsCd);

	/**
	 * 予約の取消し
	 *
	 * @param companyCd
	 * @param salKaiinNo
	 * @return
	 */
	@Sql(
        "update reservation_goods_process_charge set rpc_delete_flg = true " +
        "where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and term_id = /*termId*/ and reservation_cd = /*reservationCd*/"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" })
	public void updateCancelReservation(Integer companyCd, Integer officeCd, String termId, Long reservationCd);


}
