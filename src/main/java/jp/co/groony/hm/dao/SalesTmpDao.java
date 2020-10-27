/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.SalesTmpDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 売上（会計前保存用）
 *
 * @author y.tamura
 *
 */
@S2Dao(bean=SalesTmpDto.class)
public interface SalesTmpDao {

	/**
	 * 予約が存在しないSalesTmpを削除
	 * @return
	 */
	@Sql(
			" delete from sales_tmp s " +
			" where " +
			" not exists ( " +
			" select 'X' from reservation r " +
			" where " +
			"       s.company_cd = r.company_cd " +
			"   and s.rsv_office_cd = r.office_cd " +
			"   and s.rsv_term_id = r.term_id " +
			"   and s.sal_reservation_cd = r.reservation_cd " +
			" ) "
	)
	public int deleteNotExistReservation();

	/**
	 * 主キーによる検索（売上仕様変更：主キー）
	 * @param companyCd
	 * @param officeCd
	 * @param salTermId
	 * @param salReservationCd
	 * @return
	 */
	@Sql(
			" SELECT  " +
			"   company_cd " +
			" , office_cd " +
			" , sal_term_id " +
			" , sal_save_no " +
			" , rsv_office_cd " +
			" , rsv_term_id " +
			" , sal_reservation_cd " +
			" , sal_sales_date " +
			" , sal_consumer_kbn " +
			" , sal_kaiin_no " +
			" , sal_head_count " +
			" , sal_douki " +
			" , sal_sale_flg " +
			" , sal_ha_user_id " +
			" , sal_consumption_tax_rate " +
			" , sal_subtotal " +
			" , sal_discount_kbn " +
			" , sal_discount_price " +
			" , sal_discount_percent " +
			" , sal_deposit_cash " +
			" , sal_deposit_credit " +
			" , sal_deposit_ticket " +
			" , sal_use_point " +
			" , sal_total " +
			" , sal_change " +
			" , sal_accrual_point " +
			" , sal_total_point " +
			" , sal_returned_flg " +
			" , sal_returned_resheet_no " +
			" , sal_point_target " +
			" , sal_point_create_price " +
			" , reg_user " +
			" , reg_date " +
			" , upd_user " +
			" , upd_date " +
			" , sal_week_cd " +
			" , sal_point_create_percent " +
			" , sal_point_create_kbn " +
			" , sal_point_active " +
			" , sal_point_cash_kbn " +
			" , sal_point_credit_kbn " +
			" , sal_point_ticket_kbn " +
			" , sal_point_point_kbn " +
			" , sal_point_discount_kbn " +
			" , sal_point_coupon_kbn " +
			" , sal_returned_office_cd " +
			" , sal_returned_term_id " +
			" , sal_discount " +
			" , sal_discount_coupon " +
			" , sal_goods_discount_subtotal " +
			" , sal_ha_user_name " +
			" , sal_kya_name " +
			" , sal_kya_tantou_cd " +
			" , sal_kya_tantou_name " +
			" , sal_open_date " +
			" , sal_group_no " +
			" , sal_kya_tenpo_group_no " +
			" , sal_nominate_flg " +
			" , sal_goods_subtotal " +
			" , sal_returned_open_date " +
			" , sal_ticket_change_kbn " +
			" , sal_office_visit_cnt " +
			" , sal_sales_trend_total_flg " +
			" , sync_key_date " +
			" , sync_kbn " +
			" , ec_site_flg " +
			" , sal_kokyaku_cd " +
			" , sal_kya_name_sei " +
			" , sal_kya_name_mei " +
			" , sal_kya_furigana " +
			" , sal_kya_mail_address " +
			" , sal_kya_tel1 " +
			" , sal_kya_m_tel1 " +
			" , sal_kya_add_cd " +
			" , sal_kya_post_no1 " +
			" , sal_kya_address1 " +
			" , sal_kya_address2 " +
			" , sal_kya_address3 " +
			" , sal_settlement_fee " +
			" , sal_postage " +
			" , sal_method_cd " +
			" , sal_method_name " +
			" , sal_postage_cd " +
			" , sal_delivery_company_name " +
			" , sal_ec_order_no " +
			" , sal_ecst_fee_kbn " +
			" , sal_ecst_postage_kbn " +
			" , sal_point_visit " +
			" , sal_point_consumption_tax_kbn " +
			" , sal_gd_postage_free_flg " +
			" , sal_company_sales_flag " +
			" , sal_receivable " +
			" , sal_point_receivable_kbn " +
			" , sal_special_discount_id " +
			" , sal_special_discount_kbn " +
			" , sal_special_discount_price " +
			" , sal_special_discount_percent " +
			" , sal_sale_proceeds " +
			" , sal_sale_proceeds_cash " +
			" , sal_sale_proceeds_credit " +
			" , sal_sale_proceeds_ticket " +
			" , sal_sale_proceeds_receivable " +
			" , sal_discount_all " +
			" , sal_discount_goods " +
			" , sal_discount_coupon_goods " +
			" , sal_consumption_tax " +
			" , sal_use_charge " +
			" , sal_special_discount_sales " +
			" , sal_special_discount_goods " +
			" , sal_special_discount_name " +
			" , sal_point_special_discount_kbn " +
			" , sal_memo " +
			" , sal_delete_flg " +
			" , sal_in_consumption_price " +
			" , sal_in_consumption_tax " +
			" , sal_ex_consumption_price " +
			" , sal_ex_consumption_tax " +
			" , sal_point_km_kbn " +
			" , sal_point_discount_ticket_kbn " +
			" , sal_discount_ticket_sales " +
			" , sal_discount_ticket_goods " +
			" FROM " +
			"   sales_tmp " +
			" WHERE " +
			"   company_cd         = /*company_cd*/ " +
			" AND " +
			"   office_cd          = /*office_cd*/ " +
			" AND " +
			"   rsv_term_id        = /*rsv_term_id*/ " +
			" AND " +
			"   sal_reservation_cd = /*sal_reservation_cd*/ " +
			" ; "
	)
	@Arguments( { "company_cd", "office_cd", "rsv_term_id", "sal_reservation_cd" })
	public SalesTmpDto selectById(Integer companyCd, Integer officeCd, String salTermId, Long salReservationCd);
}
