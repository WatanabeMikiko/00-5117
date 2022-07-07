/**
 * CardReconciliationDao.java
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CardReconciliationDto;
import jp.co.groony.hm.dto.CardReconciliationForExportDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * クレジットカード消込テーブルDAO
 * @author t.minamikawa
 *
 */
@S2Dao(bean=CardReconciliationDto.class)
public interface CardReconciliationDao {

	/**
	 * 全件検索
	 * @return
	 */
//	public CardReconciliationDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param cardReconciliationNo
	 * @return
	 */
	//
//	@Arguments( { "company_cd", "office_cd", "cr_term_id", "card_reconciliation_no" })
//	public CardReconciliationDto selectById(Integer companyCd, Integer officeCd, String crTermId, Integer cardReconciliationNo);

//	/**
//	 * @param companyCd
//	 * @return
//	 */
//	@Sql(
//		"select " +
//			"reconciliation_date as list_date, " +
//			"sum(paid_amount) as list_paid_amount, " +
//			"sum(deposit_amount) as list_deposit_amount " +
//			"sum(paid_amount) - sum(deposit_amount) as list_zandaka_amount " +
//		"from card_reconciliation " +
//		"where company_cd = /*companyCd*/ " +
//			"and reconciliation_flag = true " +
//		"group by reconciliation_date "
//	)
//	@Arguments( { "company_cd" })
//	public List<CrListByDayDto> selectCrListByCompanyId(Integer companyCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
	        "select * from card_reconciliation where company_cd = /*companyCd*/"
	)
	@Arguments( { "company_cd" })
	public CardReconciliationDto selectByCompanyId(Integer companyCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"SELECT " +
		"    SUM(cnt) AS cnt " +
		"FROM " +
		"( " +
			"SELECT " +
				"count(1) AS cnt " +
			"FROM   " +
				"card_reconciliation cr " +
				"LEFT JOIN (   " +
					"(SELECT kokyaku.company_cd,kokyaku.kya_kaiin_no,kokyaku.kya_furigana,kokyaku.kya_name  " +
					"  FROM kokyaku  " +
					")  " +
				") kname ON  " +
				"kname.company_cd=cr.company_cd " +
				"AND kname.kya_kaiin_no = cr.kaiin_no " +
			"WHERE   " +
				"/*IF companyCd != null*/cr.company_cd = /*companyCd*//*END*/  " +
				"/*IF officeCd != null*/AND office_cd = /*officeCd*//*END*/  " +
//				"/*IF paymentDateSta != null and paymentDateEnd != null*/AND paid_date BETWEEN /*paymentDateSta*/ AND /*paymentDateEnd*//*END*/ " +
				"/*IF paymentDateSta != null*/AND paid_date >= /*paymentDateSta*//*END*/ " +
				"/*IF paymentDateEnd != null*/AND paid_date < /*paymentDateEnd*//*END*/ " +
				"/*IF cardTypeCd != null*/AND card_type_cd = /*cardTypeCd*//*END*/  " +
//				"/*IF schReconciliationFlag != null*/AND reconciliation_flag = /*schReconciliationFlag*//*END*/  " +
				"/*IF reconSearchFlg != null*/" +
					"/*IF reconSearchFlg == 1*/   " +
						"AND reconciliation_flag = false/*END*/   " +
					"/*IF reconSearchFlg == 2*/   " +
						"AND reconciliation_flag = true/*END*/   " +
				"/*END*/" +
				"/*IF schSalesDivision != null*/" +
					"/*IF schSalesDivision == 1*/   " +
						"AND technic_flag = true/*END*/   " +
					"/*IF schSalesDivision == 2*/   " +
						"AND store_sales_flag = true/*END*/   " +
					"/*IF schSalesDivision == 3*/   " +
						"AND course_ticket_flag = true/*END*/   " +
					"/*IF schSalesDivision == 4*/   " +
						"AND charge_ticket_flag = true/*END*/   " +
				"/*END*/" +
				"/*IF kaiinNo != null*/AND kaiin_no = /*kaiinNo*//*END*/  " +
				"/*IF kyaNameCond!=null*/AND ( ( kname.kya_name LIKE '%' || /*kyaNameCond*/ || '%' ) OR " +
				"( kname.kya_furigana LIKE '%' || /*kyaNameCond*/ || '%' ) )/*END*/ " +
				"/*IF reconciliationDate != null*/AND reconciliation_date = /*reconciliationDate*//*END*/  " +
			"UNION ALL " +
			"SELECT " +
				"count(1) AS cnt " +
			"FROM   " +
				"hire_purchase_import_card_reconciliation cr " +
				"LEFT JOIN (   " +
					"(SELECT kokyaku.company_cd,kokyaku.kya_kaiin_no,kokyaku.kya_furigana,kokyaku.kya_name  " +
					"  FROM kokyaku  " +
					")  " +
				") kname ON  " +
				"kname.company_cd=cr.company_cd " +
				"AND kname.kya_kaiin_no = cr.kaiin_no " +
			"WHERE   " +
				"/*IF companyCd != null*/cr.company_cd = /*companyCd*//*END*/  " +
				"/*IF officeCd != null*/AND office_cd = /*officeCd*//*END*/  " +
				"/*IF paymentDateSta != null*/AND paid_date >= /*paymentDateSta*//*END*/ " +
				"/*IF paymentDateEnd != null*/AND paid_date < /*paymentDateEnd*//*END*/ " +
				"/*IF cardTypeCd != null*/AND card_type_cd = /*cardTypeCd*//*END*/  " +
				"/*IF reconSearchFlg != null*/" +
					"/*IF reconSearchFlg == 1*/   " +
						"AND reconciliation_flag = false/*END*/   " +
					"/*IF reconSearchFlg == 2*/   " +
						"AND reconciliation_flag = true/*END*/   " +
				"/*END*/" +
				"/*IF schSalesDivision != null*/" +
					"/*IF schSalesDivision == 1*/   " +
						"AND technic_flag = true/*END*/   " +
					"/*IF schSalesDivision == 2*/   " +
						"AND store_sales_flag = true/*END*/   " +
					"/*IF schSalesDivision == 3*/   " +
						"AND course_ticket_flag = true/*END*/   " +
					"/*IF schSalesDivision == 4*/   " +
						"AND charge_ticket_flag = true/*END*/   " +
				"/*END*/" +
				"/*IF kaiinNo != null*/AND kaiin_no = /*kaiinNo*//*END*/  " +
				"/*IF kyaNameCond!=null*/AND ( ( kname.kya_name LIKE '%' || /*kyaNameCond*/ || '%' ) OR " +
				"( kname.kya_furigana LIKE '%' || /*kyaNameCond*/ || '%' ) )/*END*/ " +
				"/*IF reconciliationDate != null*/AND reconciliation_date = /*reconciliationDate*//*END*/  " +
		") sub "
		)
	@Arguments({
					"companyCd",
					"officeCd",
					"paymentDateSta",
					"paymentDateEnd",
					"cardTypeCd",
					"reconSearchFlg",
					"schSalesDivision",
					"kaiinNo",
					"kyaNameCond",
					"reconciliationDate",
					"dispCntFrom",
					"dispCnt"
					})
	public int selectByCompanyCdCnt(
					Integer companyCd,
					Integer officeCd,
					Timestamp paymentDateSta,
					Timestamp paymentDateEnd,
					Integer cardTypeCd,
					Integer reconSearchFlg,
					Integer schSalesDivision,
					String kaiinNo,
					String kyaNameCond,
					Timestamp reconciliationDate,
					Integer dispCntFrom,
					Integer dispCnt
					);

//	/**
//	 * @param companyCd
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"count(1) " +
//			"FROM   " +
//				"card_reconciliation cr " +
//				"JOIN (   " +
//					"(SELECT kokyaku.company_cd,kokyaku.kya_kaiin_no,kokyaku.kokyaku_cd  " +
//					"  FROM kokyaku  " +
//					")  " +
//				") kname ON  " +
//					"kname.company_cd=cr.company_cd " +
//					"AND kname.kya_kaiin_no = cr.kaiin_no " +
//			"WHERE   " +
//				"/*IF companyCd != null*/cr.company_cd = /*companyCd*//*END*/  " +
//				"/*IF kokyakuCd != null*/AND kname.kokyaku_cd = /*kokyakuCd*//*END*/  "
//		)
//	@Arguments({
//					"companyCd",
//					"kokyakuCd",
//					"dispCntFrom",
//					"dispCnt"
//					})
//	public int selectBykokyakuCdCnt(
//					Integer companyCd,
//					String kokyakuCd,
//					Integer dispCntFrom,
//					Integer dispCnt
//					);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"SELECT " +
		"    SUM(paid_amount) AS paid_amount " +
		"FROM " +
		"( " +
			"SELECT " +
				"SUM(paid_amount) AS paid_amount " +
			"FROM   " +
				"card_reconciliation cr " +
				"LEFT JOIN (   " +
					"(SELECT kokyaku.company_cd,kokyaku.kya_kaiin_no,kokyaku.kya_furigana,kokyaku.kya_name  " +
					"  FROM kokyaku  " +
					")  " +
				") kname ON  " +
				"kname.company_cd=cr.company_cd " +
				"AND kname.kya_kaiin_no = cr.kaiin_no " +
			"WHERE   " +
				"/*IF companyCd != null*/cr.company_cd = /*companyCd*//*END*/  " +
				"/*IF officeCd != null*/AND office_cd = /*officeCd*//*END*/  " +
//				"/*IF paymentDateSta != null and paymentDateEnd != null*/AND paid_date BETWEEN /*paymentDateSta*/ AND /*paymentDateEnd*//*END*/ " +
				"/*IF paymentDateSta != null*/AND paid_date >= /*paymentDateSta*//*END*/ " +
				"/*IF paymentDateEnd != null*/AND paid_date < /*paymentDateEnd*//*END*/ " +
				"/*IF cardTypeCd != null*/AND card_type_cd = /*cardTypeCd*//*END*/  " +
//				"/*IF schReconciliationFlag != null*/AND reconciliation_flag = /*schReconciliationFlag*//*END*/  " +
				"/*IF reconSearchFlg != null*/" +
					"/*IF reconSearchFlg == 1*/   " +
						"AND reconciliation_flag = false/*END*/   " +
					"/*IF reconSearchFlg == 2*/   " +
						"AND reconciliation_flag = true/*END*/   " +
				"/*END*/" +
				"/*IF schSalesDivision != null*/" +
					"/*IF schSalesDivision == 1*/   " +
						"AND technic_flag = true/*END*/   " +
					"/*IF schSalesDivision == 2*/   " +
						"AND store_sales_flag = true/*END*/   " +
					"/*IF schSalesDivision == 3*/   " +
						"AND course_ticket_flag = true/*END*/   " +
					"/*IF schSalesDivision == 4*/   " +
						"AND charge_ticket_flag = true/*END*/   " +
				"/*END*/" +
				"/*IF kyaNameCond!=null*/AND ( ( kname.kya_name LIKE '%' || /*kyaNameCond*/ || '%' ) OR " +
				"( kname.kya_furigana LIKE '%' || /*kyaNameCond*/ || '%' ) )/*END*/ "  +
				"/*IF kaiinNo != null*/AND kaiin_no = /*kaiinNo*//*END*/  " +
				"/*IF reconciliationDate != null*/AND reconciliation_date = /*reconciliationDate*//*END*/  " +
//				"/*IF dispCnt!=0*/ OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
			"UNION ALL " +
			"SELECT " +
				"SUM(paid_amount) AS paid_amount " +
			"FROM   " +
				"hire_purchase_import_card_reconciliation cr " +
				"LEFT JOIN (   " +
					"(SELECT kokyaku.company_cd,kokyaku.kya_kaiin_no,kokyaku.kya_furigana,kokyaku.kya_name  " +
					"  FROM kokyaku  " +
					")  " +
				") kname ON  " +
				"kname.company_cd=cr.company_cd " +
				"AND kname.kya_kaiin_no = cr.kaiin_no " +
			"WHERE   " +
				"/*IF companyCd != null*/cr.company_cd = /*companyCd*//*END*/  " +
				"/*IF officeCd != null*/AND office_cd = /*officeCd*//*END*/  " +
				"/*IF paymentDateSta != null*/AND paid_date >= /*paymentDateSta*//*END*/ " +
				"/*IF paymentDateEnd != null*/AND paid_date < /*paymentDateEnd*//*END*/ " +
				"/*IF cardTypeCd != null*/AND card_type_cd = /*cardTypeCd*//*END*/  " +
				"/*IF reconSearchFlg != null*/" +
					"/*IF reconSearchFlg == 1*/   " +
						"AND reconciliation_flag = false/*END*/   " +
					"/*IF reconSearchFlg == 2*/   " +
						"AND reconciliation_flag = true/*END*/   " +
				"/*END*/" +
				"/*IF schSalesDivision != null*/" +
					"/*IF schSalesDivision == 1*/   " +
						"AND technic_flag = true/*END*/   " +
					"/*IF schSalesDivision == 2*/   " +
						"AND store_sales_flag = true/*END*/   " +
					"/*IF schSalesDivision == 3*/   " +
						"AND course_ticket_flag = true/*END*/   " +
					"/*IF schSalesDivision == 4*/   " +
						"AND charge_ticket_flag = true/*END*/   " +
				"/*END*/" +
				"/*IF kyaNameCond!=null*/AND ( ( kname.kya_name LIKE '%' || /*kyaNameCond*/ || '%' ) OR " +
				"( kname.kya_furigana LIKE '%' || /*kyaNameCond*/ || '%' ) )/*END*/ "  +
				"/*IF kaiinNo != null*/AND kaiin_no = /*kaiinNo*//*END*/  " +
				"/*IF reconciliationDate != null*/AND reconciliation_date = /*reconciliationDate*//*END*/  " +
		") sub "
		)

	@Arguments({
					"companyCd",
					"officeCd",
					"paymentDateSta",
					"paymentDateEnd",
					"cardTypeCd",
					"reconSearchFlg",
					"schSalesDivision",
					"kyaNameCond",
					"kaiinNo",
					"reconciliationDate",
					"dispCntFrom",
					"dispCnt"
					})
	public int getSumPaidAmount(
					Integer companyCd,
					Integer officeCd,
					Timestamp paymentDateSta,
					Timestamp paymentDateEnd,
					Integer cardTypeCd,
					Integer reconSearchFlg,
					Integer schSalesDivision,
					String kyaNameCond,
					String kaiinNo,
					Timestamp reconciliationDate,
					Integer dispCntFrom,
					Integer dispCnt
					);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"SELECT " +
		"    SUM(deposit_amount) AS deposit_amount " +
		"FROM " +
		"( " +
			"SELECT " +
				"SUM(deposit_amount) AS deposit_amount " +
			"FROM   " +
				"card_reconciliation cr " +
				"LEFT JOIN (   " +
					"(SELECT kokyaku.company_cd,kokyaku.kya_kaiin_no,kokyaku.kya_furigana,kokyaku.kya_name  " +
					"  FROM kokyaku  " +
					")  " +
				") kname ON  " +
				"kname.company_cd=cr.company_cd " +
				"AND kname.kya_kaiin_no = cr.kaiin_no " +
			"WHERE " +
				"cr.reconciliation_flag = true " +
				"/*IF companyCd != null*/AND cr.company_cd = /*companyCd*//*END*/  " +
				"/*IF officeCd != null*/AND office_cd = /*officeCd*//*END*/  " +
//				"/*IF paymentDateSta != null and paymentDateEnd != null*/AND paid_date BETWEEN /*paymentDateSta*/ AND /*paymentDateEnd*//*END*/ " +
				"/*IF paymentDateSta != null*/AND paid_date >= /*paymentDateSta*//*END*/ " +
				"/*IF paymentDateEnd != null*/AND paid_date < /*paymentDateEnd*//*END*/ " +
				"/*IF cardTypeCd != null*/AND card_type_cd = /*cardTypeCd*//*END*/  " +
//				"/*IF schReconciliationFlag != null*/AND reconciliation_flag = /*schReconciliationFlag*//*END*/  " +
				"/*IF reconSearchFlg != null*/" +
					"/*IF reconSearchFlg == 1*/   " +
						"AND reconciliation_flag = false/*END*/   " +
					"/*IF reconSearchFlg == 2*/   " +
						"AND reconciliation_flag = true/*END*/   " +
				"/*END*/" +
				"/*IF schSalesDivision != null*/" +
					"/*IF schSalesDivision == 1*/   " +
						"AND technic_flag = true/*END*/   " +
					"/*IF schSalesDivision == 2*/   " +
						"AND store_sales_flag = true/*END*/   " +
					"/*IF schSalesDivision == 3*/   " +
						"AND course_ticket_flag = true/*END*/   " +
					"/*IF schSalesDivision == 4*/   " +
						"AND charge_ticket_flag = true/*END*/   " +
				"/*END*/" +
				"/*IF kyaNameCond!=null*/AND ( ( kname.kya_name LIKE '%' || /*kyaNameCond*/ || '%' ) OR " +
				"( kname.kya_furigana LIKE '%' || /*kyaNameCond*/ || '%' ) )/*END*/ "  +
				"/*IF kaiinNo != null*/AND kaiin_no = /*kaiinNo*//*END*/  " +
				"/*IF reconciliationDate != null*/AND reconciliation_date = /*reconciliationDate*//*END*/  " +
//				"/*IF dispCnt!=0*/ OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
			"UNION ALL " +
			"SELECT " +
				"SUM(deposit_amount) AS deposit_amount " +
			"FROM   " +
				"hire_purchase_import_card_reconciliation cr " +
				"LEFT JOIN (   " +
					"(SELECT kokyaku.company_cd,kokyaku.kya_kaiin_no,kokyaku.kya_furigana,kokyaku.kya_name  " +
					"  FROM kokyaku  " +
					")  " +
				") kname ON  " +
				"kname.company_cd=cr.company_cd " +
				"AND kname.kya_kaiin_no = cr.kaiin_no " +
			"WHERE " +
				"cr.reconciliation_flag = true " +
				"/*IF companyCd != null*/AND cr.company_cd = /*companyCd*//*END*/  " +
				"/*IF officeCd != null*/AND office_cd = /*officeCd*//*END*/  " +
				"/*IF paymentDateSta != null*/AND paid_date >= /*paymentDateSta*//*END*/ " +
				"/*IF paymentDateEnd != null*/AND paid_date < /*paymentDateEnd*//*END*/ " +
				"/*IF cardTypeCd != null*/AND card_type_cd = /*cardTypeCd*//*END*/  " +
				"/*IF reconSearchFlg != null*/" +
					"/*IF reconSearchFlg == 1*/   " +
						"AND reconciliation_flag = false/*END*/   " +
					"/*IF reconSearchFlg == 2*/   " +
						"AND reconciliation_flag = true/*END*/   " +
				"/*END*/" +
				"/*IF schSalesDivision != null*/" +
					"/*IF schSalesDivision == 1*/   " +
						"AND technic_flag = true/*END*/   " +
					"/*IF schSalesDivision == 2*/   " +
						"AND store_sales_flag = true/*END*/   " +
					"/*IF schSalesDivision == 3*/   " +
						"AND course_ticket_flag = true/*END*/   " +
					"/*IF schSalesDivision == 4*/   " +
						"AND charge_ticket_flag = true/*END*/   " +
				"/*END*/" +
				"/*IF kyaNameCond!=null*/AND ( ( kname.kya_name LIKE '%' || /*kyaNameCond*/ || '%' ) OR " +
				"( kname.kya_furigana LIKE '%' || /*kyaNameCond*/ || '%' ) )/*END*/ "  +
				"/*IF kaiinNo != null*/AND kaiin_no = /*kaiinNo*//*END*/  " +
				"/*IF reconciliationDate != null*/AND reconciliation_date = /*reconciliationDate*//*END*/  " +
		") sub "
		)
	@Arguments({
					"companyCd",
					"officeCd",
					"paymentDateSta",
					"paymentDateEnd",
					"cardTypeCd",
					"reconSearchFlg",
					"schSalesDivision",
					"kyaNameCond",
					"kaiinNo",
					"reconciliationDate",
					"dispCntFrom",
					"dispCnt"
					})
	public int getSumDepositAmount(
					Integer companyCd,
					Integer officeCd,
					Timestamp paymentDateSta,
					Timestamp paymentDateEnd,
					Integer cardTypeCd,
					Integer reconSearchFlg,
					Integer schSalesDivision,
					String kyaNameCond,
					String kaiinNo,
					Timestamp reconciliationDate,
					Integer dispCntFrom,
					Integer dispCnt
					);
//	/**
//	* @param companyCd
//	* @param kokyakuCd
//	* @param sortType
//	* @param dispCntFrom
//	* @param dispCnt
//	* @return
//	*/
//	@Sql(
//		"SELECT " +
//			"cr.*,  " +
//			"kname.kokyaku_cd, kname.kya_name, " +
//	    	"cr.paid_amount - cr.deposit_amount  as remainderAmount " +
//		"FROM   " +
//			"card_reconciliation cr " +
//			"JOIN (   " +
//				"(SELECT kokyaku.kokyaku_cd,kokyaku.company_cd,kokyaku.kya_kaiin_no,kokyaku.kya_furigana,kokyaku.kya_name  " +
//				"  FROM kokyaku  " +
//				")  " +
//			") kname ON  " +
//			"kname.company_cd=cr.company_cd " +
//			"AND kname.kya_kaiin_no = cr.kaiin_no " +
//		"WHERE   " +
//			"/*IF companyCd != null*/cr.company_cd = /*companyCd*//*END*/  " +
//			"/*IF kokyakuCd != null*/AND kname.kokyaku_cd = /*kokyakuCd*//*END*/  " +
//			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_NO_DESC*/ORDER BY cr.office_cd DESC,cr.cr_term_id DESC,cr.sales_no DESC/*END*/" +
//			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_NO_ASC*/ORDER BY cr.office_cd ASC,cr.cr_term_id ASC,cr.sales_no ASC/*END*/" +
//			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PAYMENT_DATE_DESC*/ORDER BY paid_date DESC/*END*/" +
//			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PAYMENT_DATE_ASC*/ORDER BY paid_date ASC/*END*/" +
//			"/*IF dispCnt>=0*/ OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
//			)
//	@Arguments({
//					"companyCd",
//					"kokyakuCd",
//					"sortType",
//					"dispCntFrom",
//					"dispCnt"
//				}
//			)
//	public List<CardReconciliationDto> selectListsByKyakuCd(
//					Integer companyCd,
//					String kokyakuCd,
//					String sortType,
//					Integer dispCntFrom,
//					Integer dispCnt
//				);


	/**
	 * @param companyCd
	 * @param officeCd
	 * @param paymentDateSta
	 * @param paymentDateEnd
	 * @param cardTypeCd
	 * @param reconSearchFlg
	 * @param schSalesDivision
	 * @param schSalesDivision
	 * @param kyaNameCond
	 * @return
	 */
	@Sql(
		"SELECT " +
		"    * " +
		"FROM " +
		"( " +
		"SELECT " +
			"cr.*, kname.kya_name, " +
	    	"cr.paid_amount - cr.deposit_amount as remainderAmount, " +
			"hu.ha_user_name as updUserName, " +
			"false as import_receivable_flg " +
		"FROM   " +
			"card_reconciliation cr " +
			"LEFT JOIN (   " +
				"(SELECT kokyaku.company_cd,kokyaku.kya_kaiin_no,kokyaku.kya_furigana,kokyaku.kya_name  " +
				"  FROM kokyaku  " +
				")  " +
				") kname ON  " +
				"kname.company_cd=cr.company_cd " +
				"AND kname.kya_kaiin_no = cr.kaiin_no " +
//使用していないのでコメントアウト
//			"LEFT JOIN (SELECT sales.company_cd,sales.office_cd,sales.sal_term_id,sales.sales_no,sales.sal_ha_user_id,sales.sal_kya_name FROM sales) sa ON   " +
//				"sa.company_cd = cr.company_cd   " +
//				"AND sa.office_cd = cr.office_cd  " +
//				"AND sa.sal_term_id = cr.cr_term_id  " +
//				"AND sa.sales_no = cr.sales_no  " +
			"LEFT JOIN (SELECT hansoku_user.company_cd,hansoku_user.ha_user_name,hansoku_user.ha_user_id FROM hansoku_user) hu ON   " +
				"hu.company_cd = cr.company_cd " +
				"AND hu.ha_user_id = cr.upd_user " +
//				"AND hu.ha_user_id = sa.sal_ha_user_id " +
		"WHERE   " +
			"/*IF companyCd != null*/cr.company_cd = /*companyCd*//*END*/  " +
			"/*IF reconciliationDate != null*/AND reconciliation_date = /*reconciliationDate*//*END*/  " +
			"/*IF officeCd != null*/AND cr.office_cd = /*officeCd*//*END*/  " +
//			"/*IF paymentDateSta != null and paymentDateEnd != null*/AND paid_date BETWEEN /*paymentDateSta*/ AND /*paymentDateEnd*//*END*/ " +
			"/*IF paymentDateSta != null */AND paid_date >= /*paymentDateSta*//*END*/ " +
			"/*IF paymentDateEnd != null*/AND paid_date < /*paymentDateEnd*//*END*/ " +
			"/*IF cardTypeCd != null*/AND card_type_cd = /*cardTypeCd*//*END*/  " +
//			"/*IF schReconciliationFlag != null*/AND reconciliation_flag = /*schReconciliationFlag*//*END*/  " +
			"/*IF reconSearchFlg != null*/" +
				"/*IF reconSearchFlg == 1*/   " +
					"AND reconciliation_flag = false/*END*/   " +
				"/*IF reconSearchFlg == 2*/   " +
					"AND reconciliation_flag = true/*END*/   " +
			"/*END*/" +
			"/*IF schSalesDivision != null*/" +
				"/*IF schSalesDivision == 1*/   " +
					"AND technic_flag = true/*END*/   " +
				"/*IF schSalesDivision == 2*/   " +
					"AND store_sales_flag = true/*END*/   " +
				"/*IF schSalesDivision == 3*/   " +
					"AND course_ticket_flag = true/*END*/   " +
				"/*IF schSalesDivision == 4*/   " +
					"AND charge_ticket_flag = true/*END*/   " +
			"/*END*/" +
			"/*IF kaiinNo != null*/AND kaiin_no = /*kaiinNo*//*END*/  " +
			"/*IF kyaNameCond!=null*/AND ( ( kname.kya_name LIKE '%' || /*kyaNameCond*/ || '%' ) OR " +
			"( kname.kya_furigana LIKE '%' || /*kyaNameCond*/ || '%' ) )/*END*/ " +
		"UNION ALL " +
		"SELECT " +
			"cr.*, kname.kya_name, " +
	    	"cr.paid_amount - cr.deposit_amount as remainderAmount, " +
			"hu.ha_user_name as updUserName, " +
			"true as import_receivable_flg " +
		"FROM   " +
			"hire_purchase_import_card_reconciliation cr " +
			"LEFT JOIN (   " +
				"(SELECT kokyaku.company_cd,kokyaku.kya_kaiin_no,kokyaku.kya_furigana,kokyaku.kya_name  " +
				"  FROM kokyaku  " +
				")  " +
				") kname ON  " +
				"kname.company_cd=cr.company_cd " +
				"AND kname.kya_kaiin_no = cr.kaiin_no " +
//使用していないのでコメントアウト
//			"LEFT JOIN (SELECT sales.company_cd,sales.office_cd,sales.sal_term_id,sales.sales_no,sales.sal_ha_user_id,sales.sal_kya_name FROM sales) sa ON   " +
//				"sa.company_cd = cr.company_cd   " +
//				"AND sa.office_cd = cr.office_cd  " +
//				"AND sa.sal_term_id = cr.cr_term_id  " +
//				"AND sa.sales_no = cr.sales_no  " +
			"LEFT JOIN (SELECT hansoku_user.company_cd,hansoku_user.ha_user_name,hansoku_user.ha_user_id FROM hansoku_user) hu ON   " +
				"hu.company_cd = cr.company_cd " +
				"AND hu.ha_user_id = cr.upd_user " +
		"WHERE   " +
			"/*IF companyCd != null*/cr.company_cd = /*companyCd*//*END*/  " +
			"/*IF reconciliationDate != null*/AND reconciliation_date = /*reconciliationDate*//*END*/  " +
			"/*IF officeCd != null*/AND cr.office_cd = /*officeCd*//*END*/  " +
			"/*IF paymentDateSta != null */AND paid_date >= /*paymentDateSta*//*END*/ " +
			"/*IF paymentDateEnd != null*/AND paid_date < /*paymentDateEnd*//*END*/ " +
			"/*IF cardTypeCd != null*/AND card_type_cd = /*cardTypeCd*//*END*/  " +
			"/*IF reconSearchFlg != null*/" +
				"/*IF reconSearchFlg == 1*/   " +
					"AND reconciliation_flag = false/*END*/   " +
				"/*IF reconSearchFlg == 2*/   " +
					"AND reconciliation_flag = true/*END*/   " +
			"/*END*/" +
			"/*IF schSalesDivision != null*/" +
				"/*IF schSalesDivision == 1*/   " +
					"AND technic_flag = true/*END*/   " +
				"/*IF schSalesDivision == 2*/   " +
					"AND store_sales_flag = true/*END*/   " +
				"/*IF schSalesDivision == 3*/   " +
					"AND course_ticket_flag = true/*END*/   " +
				"/*IF schSalesDivision == 4*/   " +
					"AND charge_ticket_flag = true/*END*/   " +
			"/*END*/" +
			"/*IF kaiinNo != null*/AND kaiin_no = /*kaiinNo*//*END*/  " +
			"/*IF kyaNameCond!=null*/AND ( ( kname.kya_name LIKE '%' || /*kyaNameCond*/ || '%' ) OR " +
			"( kname.kya_furigana LIKE '%' || /*kyaNameCond*/ || '%' ) )/*END*/ " +
		") sub " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_NO_DESC*/ORDER BY office_cd DESC,cr_term_id DESC,sales_no DESC/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_NO_ASC*/ORDER BY office_cd ASC,cr_term_id ASC,sales_no ASC/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PAYMENT_DATE_DESC*/ORDER BY paid_date DESC/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PAYMENT_DATE_ASC*/ORDER BY paid_date ASC/*END*/" +
		"/*IF dispCnt!=0*/ OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
		)
	@Arguments({
					"companyCd",
					"officeCd",
					"paymentDateSta",
					"paymentDateEnd",
					"cardTypeCd",
					"reconSearchFlg",
					"schSalesDivision",
					"kaiinNo",
					"kyaNameCond",
					"reconciliationDate",
					"sortType",
					"dispCntFrom",
					"dispCnt"
				}
			)
	public List<CardReconciliationDto> selectListsBySkey(
					Integer companyCd,
					Integer officeCd,
					Timestamp paymentDateSta,
					Timestamp paymentDateEnd,
					Integer cardTypeCd,
					Integer reconSearchFlg,
					Integer schSalesDivision,
					String kaiinNo,
					String kyaNameCond,
					Timestamp reconciliationDate,
					String sortType,
					Integer dispCntFrom,
					Integer dispCnt
				);

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param paymentDateSta
	 * @param paymentDateEnd
	 * @param cardTypeCd
	 * @param reconSearchFlg
	 * @param schSalesDivision
	 * @param schSalesDivision
	 * @param kyaNameCond
	 * @return
	 */
	@Sql(
		"SELECT " +
		"    sub.*, ct.card_name, o.of_name " +
		"FROM " +
		"( " +
		"SELECT " +
			"cr.*, kname.kya_name, " +
	    	"cr.paid_amount - cr.deposit_amount as remainderAmount, " +
			"hu.ha_user_name as updUserName, " +
			"false as import_receivable_flg " +
		"FROM   " +
			"card_reconciliation cr " +
			"LEFT JOIN (   " +
				"(SELECT kokyaku.company_cd,kokyaku.kya_kaiin_no,kokyaku.kya_furigana,kokyaku.kya_name  " +
				"  FROM kokyaku  " +
				")  " +
				") kname ON  " +
				"kname.company_cd=cr.company_cd " +
				"AND kname.kya_kaiin_no = cr.kaiin_no " +
//使用していないのでコメントアウト
//			"LEFT JOIN (SELECT sales.company_cd,sales.office_cd,sales.sal_term_id,sales.sales_no,sales.sal_ha_user_id,sales.sal_kya_name FROM sales) sa ON   " +
//				"sa.company_cd = cr.company_cd   " +
//				"AND sa.office_cd = cr.office_cd  " +
//				"AND sa.sal_term_id = cr.cr_term_id  " +
//				"AND sa.sales_no = cr.sales_no  " +
			"LEFT JOIN (SELECT hansoku_user.company_cd,hansoku_user.ha_user_name,hansoku_user.ha_user_id FROM hansoku_user) hu ON   " +
				"hu.company_cd = cr.company_cd " +
				"AND hu.ha_user_id = cr.upd_user " +
		"WHERE   " +
			"/*IF companyCd != null*/cr.company_cd = /*companyCd*//*END*/  " +
			"/*IF reconciliationDate != null*/AND reconciliation_date = /*reconciliationDate*//*END*/  " +
			"/*IF officeCd != null*/AND cr.office_cd = /*officeCd*//*END*/  " +
			"/*IF paymentDateSta != null */AND paid_date >= /*paymentDateSta*//*END*/ " +
			"/*IF paymentDateEnd != null*/AND paid_date < /*paymentDateEnd*//*END*/ " +
			"/*IF cardTypeCd != null*/AND card_type_cd = /*cardTypeCd*//*END*/  " +
			"/*IF reconSearchFlg != null*/" +
				"/*IF reconSearchFlg == 1*/   " +
					"AND reconciliation_flag = false/*END*/   " +
				"/*IF reconSearchFlg == 2*/   " +
					"AND reconciliation_flag = true/*END*/   " +
			"/*END*/" +
			"/*IF schSalesDivision != null*/" +
				"/*IF schSalesDivision == 1*/   " +
					"AND technic_flag = true/*END*/   " +
				"/*IF schSalesDivision == 2*/   " +
					"AND store_sales_flag = true/*END*/   " +
				"/*IF schSalesDivision == 3*/   " +
					"AND course_ticket_flag = true/*END*/   " +
				"/*IF schSalesDivision == 4*/   " +
					"AND charge_ticket_flag = true/*END*/   " +
			"/*END*/" +
			"/*IF kaiinNo != null*/AND kaiin_no = /*kaiinNo*//*END*/  " +
			"/*IF kyaNameCond!=null*/AND ( ( kname.kya_name LIKE '%' || /*kyaNameCond*/ || '%' ) OR " +
			"( kname.kya_furigana LIKE '%' || /*kyaNameCond*/ || '%' ) )/*END*/ " +
		"UNION ALL " +
		"SELECT " +
			"cr.*, kname.kya_name, " +
	    	"cr.paid_amount - cr.deposit_amount as remainderAmount, " +
			"hu.ha_user_name as updUserName, " +
			"true as import_receivable_flg " +
		"FROM   " +
			"hire_purchase_import_card_reconciliation cr " +
			"LEFT JOIN (   " +
				"(SELECT kokyaku.company_cd,kokyaku.kya_kaiin_no,kokyaku.kya_furigana,kokyaku.kya_name  " +
				"  FROM kokyaku  " +
				")  " +
				") kname ON  " +
				"kname.company_cd=cr.company_cd " +
				"AND kname.kya_kaiin_no = cr.kaiin_no " +
//使用していないのでコメントアウト
//			"LEFT JOIN (SELECT sales.company_cd,sales.office_cd,sales.sal_term_id,sales.sales_no,sales.sal_ha_user_id,sales.sal_kya_name FROM sales) sa ON   " +
//				"sa.company_cd = cr.company_cd   " +
//				"AND sa.office_cd = cr.office_cd  " +
//				"AND sa.sal_term_id = cr.cr_term_id  " +
//				"AND sa.sales_no = cr.sales_no  " +
			"LEFT JOIN (SELECT hansoku_user.company_cd,hansoku_user.ha_user_name,hansoku_user.ha_user_id FROM hansoku_user) hu ON   " +
				"hu.company_cd = cr.company_cd " +
				"AND hu.ha_user_id = cr.upd_user " +
		"WHERE   " +
			"/*IF companyCd != null*/cr.company_cd = /*companyCd*//*END*/  " +
			"/*IF reconciliationDate != null*/AND reconciliation_date = /*reconciliationDate*//*END*/  " +
			"/*IF officeCd != null*/AND cr.office_cd = /*officeCd*//*END*/  " +
			"/*IF paymentDateSta != null */AND paid_date >= /*paymentDateSta*//*END*/ " +
			"/*IF paymentDateEnd != null*/AND paid_date < /*paymentDateEnd*//*END*/ " +
			"/*IF cardTypeCd != null*/AND card_type_cd = /*cardTypeCd*//*END*/  " +
			"/*IF reconSearchFlg != null*/" +
				"/*IF reconSearchFlg == 1*/   " +
					"AND reconciliation_flag = false/*END*/   " +
				"/*IF reconSearchFlg == 2*/   " +
					"AND reconciliation_flag = true/*END*/   " +
			"/*END*/" +
			"/*IF schSalesDivision != null*/" +
				"/*IF schSalesDivision == 1*/   " +
					"AND technic_flag = true/*END*/   " +
				"/*IF schSalesDivision == 2*/   " +
					"AND store_sales_flag = true/*END*/   " +
				"/*IF schSalesDivision == 3*/   " +
					"AND course_ticket_flag = true/*END*/   " +
				"/*IF schSalesDivision == 4*/   " +
					"AND charge_ticket_flag = true/*END*/   " +
			"/*END*/" +
			"/*IF kaiinNo != null*/AND kaiin_no = /*kaiinNo*//*END*/  " +
			"/*IF kyaNameCond!=null*/AND ( ( kname.kya_name LIKE '%' || /*kyaNameCond*/ || '%' ) OR " +
			"( kname.kya_furigana LIKE '%' || /*kyaNameCond*/ || '%' ) )/*END*/ " +
		") sub " +
		"LEFT OUTER JOIN card_type ct " +
		"ON sub.company_cd = ct.company_cd " +
		"AND sub.card_type_cd = ct.card_type_cd " +
		"LEFT OUTER JOIN office o " +
		"ON sub.company_cd = o.company_cd " +
		"AND sub.office_cd = o.office_cd " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_NO_DESC*/ORDER BY office_cd DESC,cr_term_id DESC,sales_no DESC/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_NO_ASC*/ORDER BY office_cd ASC,cr_term_id ASC,sales_no ASC/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PAYMENT_DATE_DESC*/ORDER BY paid_date DESC/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PAYMENT_DATE_ASC*/ORDER BY paid_date ASC/*END*/"
		)
	@Arguments({
					"companyCd",
					"officeCd",
					"paymentDateSta",
					"paymentDateEnd",
					"cardTypeCd",
					"reconSearchFlg",
					"schSalesDivision",
					"kaiinNo",
					"kyaNameCond",
					"reconciliationDate",
					"sortType"
				}
			)
	public List<CardReconciliationForExportDto> selectListsBySkeyForExport(
					Integer companyCd,
					Integer officeCd,
					Timestamp paymentDateSta,
					Timestamp paymentDateEnd,
					Integer cardTypeCd,
					Integer reconSearchFlg,
					Integer schSalesDivision,
					String kaiinNo,
					String kyaNameCond,
					Timestamp reconciliationDate,
					String sortType
				);

	/**
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"SAL_KYA_NAME " +
			"FROM " +
				"sales " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ AND " +
				"SAL_KAIIN_NO = /*salKaiinNo*/ "
			)
	@Arguments({ "companyCd","salKaiinNo"  })

	public String getKyaName(Integer companyCd, String salKaiinNo);

	/**
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"kya_name " +
			"FROM " +
				"kokyaku " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ AND " +
				"kokyaku_cd = /*kokyakuCd*/ "
			)
	@Arguments({ "companyCd","kokyakuCd"  })

	public String getKyaNameByKyaKokyakuCd(Integer companyCd, Integer kokyakuCd);

	/**
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"kya_kaiin_no " +
			"FROM " +
				"kokyaku " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ AND " +
				"kokyaku_cd = /*kokyakuCd*/ "
			)
	@Arguments({ "companyCd","kokyakuCd"  })
	public String getKaiinNoByKyaKokyakuCd(Integer companyCd, Integer kokyakuCd);

	/**
	 * @param companyCd
	 * @param dispOrder
	 * @return
	 */
	@Sql(
			"SELECT " +
				"CARD_NAME " +
			"FROM " +
				"CARD_TYPE " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ AND " +
				"card_type_cd = /*cardTypeCd*/ " +
			"ORDER BY " +
				"DISP_ORDER"
			)
	@Arguments({ "companyCd","cardTypeCd"  })

	public String getCardTypeCd(Integer companyCd, Integer cardTypeCd);
	/**
	 * @param companyCd
	 * @param cardTypeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"CARD_NAME " +
			"FROM " +
				"CARD_TYPE " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ AND " +
				"CARD_TYPE_CD = /*cardTypeCd*/ " +
			"ORDER BY " +
				"DISP_ORDER"
			)
	@Arguments({ "companyCd","cardTypeCd"  })

	public String getCardTypeName(Integer companyCd, Integer cardTypeCd);


	/**
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"OF_NAME " +
			"FROM " +
				"OFFICE " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ AND " +
				"OFFICE_CD = /*officeCd*/ "
		)
	@Arguments({ "companyCd","officeCd"  })

	public String getOfficeName(Integer companyCd, Integer officeCd);

	/**
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COALESCE(OF_S_NAME, OF_NAME) AS OF_NAME_DISP " +
			"FROM " +
				"OFFICE " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ AND " +
				"OFFICE_CD = /*officeCd*/ "
		)
	@Arguments({ "companyCd","officeCd"  })

	public String getOfficeNameDisp(Integer companyCd, Integer officeCd);

	/**
	 * @param companyCd
	 * @param salesNo
	 * @param cardTypeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"technic_flag " +
			"FROM " +
				"card_reconciliation " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ AND " +
				"SALES_NO = /*salesNo*/ AND " +
				"CARD_TYPE_CD = /*cardTypeCd*/ " +
			"UNION ALL " +
			"SELECT " +
				"technic_flag " +
			"FROM " +
				"hire_purchase_import_card_reconciliation " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ AND " +
				"SALES_NO = /*salesNo*/ AND " +
				"CARD_TYPE_CD = /*cardTypeCd*/ "
			)
	@Arguments({ "companyCd","salesNo","cardTypeCd"  })

	public boolean getTechnicFlag(Integer companyCd, Integer salesNo, Integer cardTypeCd);
	/**
	 * @param companyCd
	 * @param salesNo
	 * @param cardTypeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"store_sales_flag " +
			"FROM " +
				"card_reconciliation " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ AND " +
				"SALES_NO = /*salesNo*/ AND " +
				"CARD_TYPE_CD = /*cardTypeCd*/ " +
			"UNION ALL " +
			"SELECT " +
				"store_sales_flag " +
			"FROM " +
				"hire_purchase_import_card_reconciliation " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ AND " +
				"SALES_NO = /*salesNo*/ AND " +
				"CARD_TYPE_CD = /*cardTypeCd*/ "
			)
	@Arguments({ "companyCd","salesNo","cardTypeCd"  })

	public boolean getStoreSalesFlag(Integer companyCd, Integer salesNo, Integer cardTypeCd);
	/**
	 * @param companyCd
	 * @param salesNo
	 * @param cardTypeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"course_ticket_flag " +
			"FROM " +
				"card_reconciliation " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ AND " +
				"SALES_NO = /*salesNo*/ AND " +
				"CARD_TYPE_CD = /*cardTypeCd*/ " +
			"UNION ALL " +
			"SELECT " +
				"course_ticket_flag " +
			"FROM " +
				"hire_purchase_import_card_reconciliation " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ AND " +
				"SALES_NO = /*salesNo*/ AND " +
				"CARD_TYPE_CD = /*cardTypeCd*/ "
			)
	@Arguments({ "companyCd","salesNo","cardTypeCd"  })

	public boolean getCourseTicketFlag(Integer companyCd, Integer salesNo, Integer cardTypeCd);
	/**
	 * @param companyCd
	 * @param salesNo
	 * @param cardTypeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"charge_ticket_flag " +
			"FROM " +
				"card_reconciliation " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ AND " +
				"SALES_NO = /*salesNo*/ AND " +
				"CARD_TYPE_CD = /*cardTypeCd*/ " +
			"UNION ALL " +
			"SELECT " +
				"course_ticket_flag " +
			"FROM " +
				"hire_purchase_import_card_reconciliation " +
			"WHERE " +
				"COMPANY_CD = /*companyCd*/ AND " +
				"SALES_NO = /*salesNo*/ AND " +
				"CARD_TYPE_CD = /*cardTypeCd*/ "
			)
	@Arguments({ "companyCd","salesNo","cardTypeCd"  })

	public boolean getChargeTicketFlag(Integer companyCd, Integer salesNo, Integer cardTypeCd);



	/**
	 * @param cardReconciliationDto
	 * @return
	 */
	@NoPersistentProperty("cardReconciliationNo")
	public int insert(CardReconciliationDto cardReconciliationDto);

	/**
	 * @param cardReconciliationDto
	 * @return
	 */
	public int update(CardReconciliationDto cardReconciliationDto);

	/**
	 * @param cardReconciliationDto
	 * @return
	 */
	@Sql(
			"UPDATE " +
			"    hire_purchase_import_card_reconciliation " +
			"SET " +
			"    sales_no = /*cardReconciliationDto.salesNo*/, " +
			"    card_type_cd = /*cardReconciliationDto.cardTypeCd*/, " +
			"    kaiin_no = /*cardReconciliationDto.kaiinNo*/, " +
			"    paid_date = /*cardReconciliationDto.paidDate*/, " +
			"    paid_amount = /*cardReconciliationDto.paidAmount*/, " +
			"    deposit_amount = /*cardReconciliationDto.depositAmount*/, " +
			"    note = /*cardReconciliationDto.note*/, " +
			"    shop_operator = /*cardReconciliationDto.shopOperator*/, " +
			"    reconciliation_flag = /*cardReconciliationDto.reconciliationFlag*/, " +
			"    reconciliation_date = /*cardReconciliationDto.reconciliationDate*/, " +
			"    technic_flag = /*cardReconciliationDto.technicFlag*/, " +
			"    store_sales_flag = /*cardReconciliationDto.storeSalesFlag*/, " +
			"    course_ticket_flag = /*cardReconciliationDto.courseTicketFlag*/, " +
			"    charge_ticket_flag = /*cardReconciliationDto.chargeTicketFlag*/, " +
			"    returned_flag = /*cardReconciliationDto.returnedFlag*/ " +
			"WHERE " +
			"    company_cd = /*cardReconciliationDto.companyCd*/ " +
			"AND " +
			"    office_cd = /*cardReconciliationDto.officeCd*/ " +
			"AND " +
			"    cr_term_id = /*cardReconciliationDto.crTermId*/ " +
			"AND " +
			"    card_reconciliation_no = /*cardReconciliationDto.cardReconciliationNo*/ "
			)
	@Arguments({ "cardReconciliationDto"})
	public int updateHirePurchaseImportCardReconciliation(CardReconciliationDto cardReconciliationDto);

	/**
	 * @param cardTypeDto
	 * @return
	 */
	public int delete(CardReconciliationDto cardReconciliationDto);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE card_reconciliation tb1 " +
		"SET sync_kbn = '9', " +
			"upd_user = '" + HmConst.BATCH_SYSTEM_USERID + "', " +
			"upd_date = CURRENT_TIMESTAMP " +
		"FROM data_archive_sales tb2 " +
		"WHERE tb1.company_cd = tb2.company_cd " +
			"AND tb1.office_cd = tb2.office_cd " +
			"AND tb1.cr_term_id = tb2.term_id " +
			"AND tb1.sales_no = tb2.sales_no " +
			"AND tb1.sync_key_date != '1900-01-01 00:00:00' AND tb1.sync_kbn != '9' " // 同期外や対処済みを除く
	)
	@Arguments({})
	public void updateDataArchiveSyncKbn();
}
