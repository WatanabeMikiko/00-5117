/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.SalesGoodsProcessChargeTmpDto;

import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 商品工程施術担当者(会計前保存用)
 *
 * @author y.tamura
 *
 */
@S2Dao(bean=SalesGoodsProcessChargeTmpDto.class)
public interface SalesGoodsProcessChargeTmpDao {

	/**
	 * 予約が存在しないSalesGoodsProcessChargeTmpを削除
	 * @return
	 */
	@Sql(
			" delete from sales_goods_process_charge_tmp d " +
			" where " +
			"   exists " +
			"   (select 'X' from sales_tmp s " +
			"      where " +
			"        not exists ( " +
			"          select 'X' from reservation r " +
			"          where " +
			"                s.company_cd = r.company_cd " +
			"            and s.rsv_office_cd = r.office_cd " +
			"            and s.rsv_term_id = r.term_id " +
			"            and s.sal_reservation_cd = r.reservation_cd " +
			"        ) " +
			"      and d.company_cd  = s.company_cd " +
			"      and d.office_cd   = s.office_cd " +
			"      and d.term_id     = s.sal_term_id " +
			"      and d.sal_save_no = s.sal_save_no " +
			"   ) "
	)
	public int deleteNotExistReservation();
}
