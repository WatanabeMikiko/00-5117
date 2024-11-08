/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.HirePurchaseImportDetailsDto;

/**
 * インポート売掛金支払履歴DAO
 * @author k.watabe
 *
 */
@S2Dao(bean=HirePurchaseImportDetailsDto.class)
public interface HirePurchaseImportDetailsDao {

	/**
	 * @return
	 */
	public HirePurchaseImportDetailsDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param hirePurchaseImportNo
	 * @param hpRoundNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "hire_purchase_import_no",
			"hp_round_no" })
	public HirePurchaseImportDetailsDto selectById(Integer companyCd,
			Integer officeCd, Integer hirePurchaseImportNo, Integer hpRoundNo);

	/**
	 * @param hirePurchaseImportDetails
	 * @return
	 */
	public int insert(HirePurchaseImportDetailsDto hirePurchaseImportDetails);

	/**
	 * @param hirePurchaseImportDetails
	 * @return
	 */
	public int update(HirePurchaseImportDetailsDto hirePurchaseImportDetails);

	/**
	 * @param hirePurchaseImportDetails
	 * @return
	 */
	public int delete(HirePurchaseImportDetailsDto hirePurchaseImportDetails);

	/**
	 * 最新支払日を取得
	 * @param companyCd
	 * @param officeCd
	 * @param hirePurchaseImportNo
	 * @return
	 */
	@Sql(
		"SELECT MAX(receivable_date) \r\n" +
		"FROM hire_purchase_import_details \r\n" +
		"WHERE company_cd = /*companyCd*/ \r\n" +
		"AND office_cd = /*officeCd*/ \r\n" +
		"AND hire_purchase_import_no = /*hirePurchaseImportNo*/ \r\n" +
		"AND receivable_date IS NOT NULL \r\n" +
		"AND cancel_from_receivable_flag = FALSE \r\n" +
		"AND cancel_to_receivable_flag = FALSE "
	)
	@Arguments( { "companyCd" , "officeCd" , "hirePurchaseImportNo" })
	public Timestamp getReceivableDateMax(Integer companyCd, Integer officeCd, Integer hirePurchaseImportNo);

	/**
	 * ダミー入金フラグの更新
	 * @param companyCd
	 * @param officeCd
	 * @param hirePurchaseImportNo
	 * @param hpRoundNo
	 * @param dummyPaymentFlag
	 * @return
	 */
	@Sql(
		"UPDATE " +
			"hire_purchase_import_details " +
		"SET " +
			"dummy_payment_flag = /*dummyPaymentFlag*/, " +
			"upd_user = /*haUserId*/, " +
			"upd_date = current_timestamp " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND hire_purchase_import_no = /*hirePurchaseImportNo*/ " +
		"AND hp_round_no =/*hpRoundNo*/ "
	)
	@Arguments({ "companyCd", "officeCd",  "hirePurchaseImportNo", "hpRoundNo", "dummyPaymentFlag", "haUserId"})
	public int updateDummyFlagPayment(Integer companyCd, Integer officeCd, Integer hirePurchaseImportNo, Integer hpRoundNo, boolean dummyPaymentFlag, String haUserId);

}
