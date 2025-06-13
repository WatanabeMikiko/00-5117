package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;

/**
 * 同期処理 データ削除（アーカイブ） Dao
 * @author shirokawa
 */
public interface PosSyncDataArchiveDao {

	/**
	 * 売上 synk_kbnが9か？
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 *   true:synk_kbnが9
	 *   false:synk_kbnが9以外
	 *   null:データが存在しない
	 */
	@Sql(	"SELECT " +
				"sync_kbn = '9' " +
			"FROM " +
				"sales " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND sal_term_id = /*termId*/ " +
				"AND sales_no = /*salesNo*/ ")
	@Arguments( {"companyCd", "officeCd", "termId", "salesNo"})
	public Boolean selectArchiveSales(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 売上 アーカイブされたデータを戻す（POSに再度同期できるようにする）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(	"UPDATE " +
				"sales " +
			"SET " +
				"sync_kbn = '0', " +
				"upd_user = '" + HmConst.WEB_SYSTEM_USERID + "', " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND sal_term_id = /*termId*/ " +
				"AND sales_no = /*salesNo*/ ")
	@Arguments( {"companyCd", "officeCd", "termId", "salesNo"})
	public int updateUnarchiveSales(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 別会計売上 アーカイブされたデータを戻す（POSに再度同期できるようにする）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(	"UPDATE " +
				"sales_combine_add " +
			"SET " +
				"sync_kbn = '0', " +
				"upd_user = '" + HmConst.WEB_SYSTEM_USERID + "', " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND sales_no = /*salesNo*/ ")
	@Arguments( {"companyCd", "officeCd", "termId", "salesNo"})
	public int updateUnarchiveSalesCombineAdd(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 合算前売上 アーカイブされたデータを戻す（POSに再度同期できるようにする）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(	"UPDATE " +
				"sales_combine_base " +
			"SET " +
				"sync_kbn = '0', " +
				"upd_user = '" + HmConst.WEB_SYSTEM_USERID + "', " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND sales_no = /*salesNo*/ ")
	@Arguments( {"companyCd", "officeCd", "termId", "salesNo"})
	public int updateUnarchiveSalesCombineBaseDao(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 売上明細 アーカイブされたデータを戻す（POSに再度同期できるようにする）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(	"UPDATE " +
				"sales_details " +
			"SET " +
				"sync_kbn = '0', " +
				"upd_user = '" + HmConst.WEB_SYSTEM_USERID + "', " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND sad_term_id = /*termId*/ " +
				"AND sales_no = /*salesNo*/ ")
	@Arguments( {"companyCd", "officeCd", "termId", "salesNo"})
	public int updateUnarchiveSalesDetailsDao(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 別会計売上明細 アーカイブされたデータを戻す（POSに再度同期できるようにする）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(	"UPDATE " +
				"sales_details_combine_add " +
			"SET " +
				"sync_kbn = '0', " +
				"upd_user = '" + HmConst.WEB_SYSTEM_USERID + "', " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND sales_no = /*salesNo*/ ")
	@Arguments( {"companyCd", "officeCd", "termId", "salesNo"})
	public int updateUnarchiveSalesDetailsCombineAdd(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 合算前売上明細 アーカイブされたデータを戻す（POSに再度同期できるようにする）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(	"UPDATE " +
				"sales_details_combine_base " +
			"SET " +
				"sync_kbn = '0', " +
				"upd_user = '" + HmConst.WEB_SYSTEM_USERID + "', " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND sales_no = /*salesNo*/ ")
	@Arguments( {"companyCd", "officeCd", "termId", "salesNo"})
	public int updateUnarchiveSalesDetailsCombineBase(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 売上明細消費税 アーカイブされたデータを戻す（POSに再度同期できるようにする）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(	"UPDATE " +
				"sales_details_tax " +
			"SET " +
				"sync_kbn = '0', " +
				"upd_user = '" + HmConst.WEB_SYSTEM_USERID + "', " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND sales_no = /*salesNo*/ ")
	@Arguments( {"companyCd", "officeCd", "termId", "salesNo"})
	public int updateUnarchiveSalesDetailsTax(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 売上グループ アーカイブされたデータを戻す（POSに再度同期できるようにする）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(	"UPDATE " +
				"sales_group " +
			"SET " +
				"sync_kbn = '0', " +
				"upd_user = '" + HmConst.WEB_SYSTEM_USERID + "', " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND sales_no = /*salesNo*/ ")
	@Arguments( {"companyCd", "officeCd", "termId", "salesNo"})
	public int updateUnarchiveSalesGroup(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * スタッフ売上 アーカイブされたデータを戻す（POSに再度同期できるようにする）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(	"UPDATE " +
				"sales_staff " +
			"SET " +
				"sync_kbn = '0', " +
				"upd_user = '" + HmConst.WEB_SYSTEM_USERID + "', " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND sales_no = /*salesNo*/ ")
	@Arguments( {"companyCd", "officeCd", "termId", "salesNo"})
	public int updateUnarchiveSalesStaff(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * スタッフ売上消費税 アーカイブされたデータを戻す（POSに再度同期できるようにする）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(	"UPDATE " +
				"sales_staff_tax " +
			"SET " +
				"sync_kbn = '0', " +
				"upd_user = '" + HmConst.WEB_SYSTEM_USERID + "', " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"sales_staff " +
					"WHERE " +
						"sales_staff.company_cd = /*companyCd*/ " +
						"AND sales_staff.office_cd = /*officeCd*/ " +
						"AND sales_staff.term_id = /*termId*/ " +
						"AND sales_staff.sales_no = /*salesNo*/ " +
						"AND sales_staff_tax.company_cd = sales_staff.company_cd " +
						"AND sales_staff_tax.office_cd = sales_staff.office_cd " +
						"AND sales_staff_tax.term_id = sales_staff.term_id " +
						"AND sales_staff_tax.sales_staff_no = sales_staff.sales_staff_no " +
						"AND sales_staff_tax.regist_kbn = sales_staff.regist_kbn " +
				") ")
	@Arguments( {"companyCd", "officeCd", "termId", "salesNo"})
	public int updateUnarchiveSalesStaffTax(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 売上消費税 アーカイブされたデータを戻す（POSに再度同期できるようにする）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(	"UPDATE " +
				"sales_tax " +
			"SET " +
				"sync_kbn = '0', " +
				"upd_user = '" + HmConst.WEB_SYSTEM_USERID + "', " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND sales_no = /*salesNo*/ ")
	@Arguments( {"companyCd", "officeCd", "termId", "salesNo"})
	public int updateUnarchiveSalesTax(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * クレジットカード消込 アーカイブされたデータを戻す（POSに再度同期できるようにする）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(	"UPDATE " +
				"card_reconciliation " +
			"SET " +
				"sync_kbn = '0', " +
				"upd_user = '" + HmConst.WEB_SYSTEM_USERID + "', " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND cr_term_id = /*termId*/ " +
				"AND sales_no = /*salesNo*/ ")
	@Arguments( {"companyCd", "officeCd", "termId", "salesNo"})
	public int updateUnarchiveCardReconciliation(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 売上レシートデータ アーカイブされたデータを戻す（POSに再度同期できるようにする）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(	"UPDATE " +
				"sales_receipt_data " +
			"SET " +
				"sync_kbn = '0', " +
				"upd_user = '" + HmConst.WEB_SYSTEM_USERID + "', " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND sales_no = /*salesNo*/ ")
	@Arguments( {"companyCd", "officeCd", "termId", "salesNo"})
	public int updateUnarchiveSalesReceiptData(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

}
