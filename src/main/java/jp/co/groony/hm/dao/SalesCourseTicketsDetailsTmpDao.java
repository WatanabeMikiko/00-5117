/**
 *
 */
package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsTmpDto;

/**
 * 販売済コースチケット明細(会計前保存用)
 *
 * @author y.tamura
 *
 */
@S2Dao(bean=SalesCourseTicketsDetailsTmpDto.class)
public interface SalesCourseTicketsDetailsTmpDao {

	/**
	 * 予約が存在しないSalesCourseTicketsDetailsTmpを削除
	 * @return
	 */
	@Sql(
			" delete from sales_course_tickets_details_tmp d " +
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

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE sales_course_tickets_details_tmp tb1 " +
		"SET sync_kbn = '9', " +
			"upd_user = '" + HmConst.BATCH_SYSTEM_USERID + "', " +
			"upd_date = CURRENT_TIMESTAMP " +
		"FROM data_archive_course_tickets tb2 " +
		"WHERE tb1.company_cd = tb2.company_cd " +
			"AND tb1.office_cd = tb2.office_cd " +
			"AND tb1.term_id = tb2.term_id " +
			"AND tb1.sales_course_tickets_no = tb2.sales_course_tickets_no " +
			"AND tb1.sync_key_date != '1900-01-01 00:00:00' AND tb1.sync_kbn != '9' " // 同期外や対処済みを除く
	)
	@Arguments({})
	public void updateDataArchiveSyncKbn();
}
