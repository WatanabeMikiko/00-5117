package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;

@S2Dao(bean=SalesMonthlyMembershipFeePaymentDto.class)
public interface SalesMonthlyMembershipFeePaymentDao {

	/**
	 * @param salesMonthlyMembershipFeePaymentDto
	 * @return
	 */
	@NoPersistentProperty("smmfpNo")
	public int insert(SalesMonthlyMembershipFeePaymentDto salesMonthlyMembershipFeePaymentDto);

	/**
	 * @param salesMonthlyMembershipFeePaymentDto
	 * @return
	 */
	public int update(SalesMonthlyMembershipFeePaymentDto salesMonthlyMembershipFeePaymentDto);
	/**
	 * SmmfpNoシーケンスネクスト取得
	 *
	 * @return
	 */
	@Sql("SELECT NEXTVAL('sales_monthly_membership_fee_payment_smmfp_no_seq') AS SEQ")
	public int getNextvalSmmfpNoSeq();
	/**
	 * SmmfpNoシーケンスカレント取得
	 *
	 * @return
	 */
	@Sql("SELECT CURRVAL('sales_monthly_membership_fee_payment_smmfp_no_seq') AS SEQ")
	public int getCurrvalSmmfpNoSeq();
	/**
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 * @param registKbn
	 *
	 * @return
	 */
	@Sql("select count(1) from sales_monthly_membership_fee_payment where company_cd = /*companyCd*/ " +
			"/*IF officeCd != null */ and office_cd = /*officeCd*/ /*END*/ " +
			"/*IF termId != null */ and term_id = /*termId*/ /*END*/ " +
			"AND smmfg_no = /*smmfgNo*/ AND delete_flag = false ")
	@Arguments({ "companyCd", "officeCd", "termId", "smmfgNo" })
	public int selCntBySmmfgNo(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo);

	/**
	 * 一覧検索
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @param registKbn
	 *
	 * @return
	 */
	@Sql(
			"select *, case " +
			"when payment_method = 1 and (status = 0 or status = 1) then '口座引落' " +
			"when payment_method = 2 and (status = 0 or status = 1) then 'カード決済'" +
			"when payment_method = 3 and (status = 0 or status = 1) then '振込み'" +
			"end as account_settlement_method, case " +
			"when status = 0 then '継続' " +
			"when status = 1 then '売掛' " +
			"when status = 2 then '休会' " +
			"when status = 3 then '退会' " +
			"when status = 4 then '停止' " +
			"end as accounting_status, case " +
			"when (status = 0 or status = 1) then coalesce(get_receipt_no(company_cd , smmfp_office_cd , smmfp_term_id , smmfp_sales_no)) " +
			"end as receipt_no, case " +
			"when (status = 0 or status = 1) then coalesce(effective_start_date, NULL) " +
			"end as use_start_date, case " +
			"when (status = 0 or status = 1) then coalesce(expiration_date, NULL) " +
			"end as date_of_expiry, case " +
			"when (status = 0 or status = 1) then coalesce(sale_proceeds, NULL) " +
			"end as sales_amount, case  " +
			"when (status = 0 or status = 1) then coalesce(concat(usage_frequency, '回')) " +
			"end as number_of_uses_per_month, case " +
			"when (status = 0 or status = 1) then coalesce(concat(payment_method, NULL)) " +
			"end as account_settlement_method " +
			"from sales_monthly_membership_fee_payment where company_cd = /*companyCd*/ AND smmfg_no = /*smmfgNo*/  AND delete_flag = false " +
			"/*IF officeCd != null */ and office_cd = /*officeCd*/ /*END*/ " +
			"/*IF termId != null */ and term_id = /*termId*/ /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_MONTHLY_MEMBERSHIP_FEE_PAYMENT_SALES_POSTING_DATE_ASC*/ORDER BY sales_posting_date ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_MONTHLY_MEMBERSHIP_FEE_PAYMENT_SALES_POSTING_DATE_DESC*/ORDER BY sales_posting_date DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_USE_START_DATE_ASC*/ORDER BY use_start_date ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_USE_START_DATE_DESC*/ORDER BY use_start_date DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_DATE_OF_EXPIRY_ASC*/ORDER BY date_of_expiry ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_DATE_OF_EXPIRY_DESC*/ORDER BY date_of_expiry DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_AMOUNT_ASC*/ORDER BY sales_amount ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_AMOUNT_DESC*/ORDER BY sales_amount DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_NUMBER_OF_USER_PER_MONTH_ASC*/ORDER BY number_of_uses_per_month ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_NUMBER_OF_USER_PER_MONTH_DESC*/ORDER BY number_of_uses_per_month DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ACCOUNT_SETTLEMENT_METHOD_ASC*/ORDER BY payment_method ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ACCOUNT_SETTLEMENT_METHOD_DESC*/ORDER BY payment_method DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ACCOUNTING_STATUS_ASC*/ORDER BY accounting_status ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ACCOUNTING_STATUS_DESC*/ORDER BY accounting_status DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RECEIPT_NO_ASC*/ORDER BY receipt_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RECEIPT_NO_DESC*/ORDER BY receipt_no DESC/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
		)
	@Arguments({ "companyCd", "officeCd", "termId", "smmfgNo", "sortType", "dispCntFrom", "dispCnt" })
	public List<SalesMonthlyMembershipFeePaymentDto> selMonthlyMembershipSalesPaymentPageBySmmfgNo(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 未使用月会費件数取得
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"sales_monthly_membership_fee_payment smmfp " +
			"LEFT JOIN sales_monthly_membership_fee_goods smmfg " +
				"ON smmfp.company_cd = smmfg.company_cd " +
				"and smmfp.office_cd = smmfg.office_cd " +
				"and smmfp.term_id = smmfg.term_id " +
				"and smmfp.smmfg_no = smmfg.smmfg_no " +
				"and smmfp.company_cd = /*companyCd*/ " +
			"INNER JOIN sales_monthly_membership_fee_tickets smmft " +
				"ON smmfp.company_cd = smmft.company_cd " +
				"and smmfp.office_cd = smmft.office_cd " +
				"and smmfp.term_id = smmft.term_id " +
				"and smmfp.smmfg_no = smmft.smmfg_no " +
				"and smmfp.smmfp_no = smmft.smmfp_no " +
				"and smmfp.regist_kbn = smmft.regist_kbn " +
				"and smmft.company_cd = /*companyCd*/ " +
			"LEFT JOIN kokyaku k " +
				"ON k.company_cd = smmfg.company_cd " +
				"and k.kokyaku_cd = smmfg.kokyaku_cd " +
				"and k.company_cd = /*companyCd*/ " +
			"WHERE " +
				"smmfp.company_cd = /*companyCd*/ " +
				"AND k.kya_kaiin_no = /*kaiinNo*/ " +
				"AND smmfp.delete_flag = false " +
				"AND smmft.used_kbn = '0' " +
				"and ( to_char( smmfp.expiration_date, 'yyyy/MM/dd' ) >= to_char( now(), 'yyyy/MM/dd' ) ) " +
				"AND smmfp.effective_start_date <= current_date + make_interval(days => /*psmAvailableReserveTerm*/) " +
				"and ( smmfp.status = " + HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_CONTINUE +
				" or smmfp.status = " + HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_RECEIVABLE + ") "
		)
	@Arguments( { "companyCd", "kaiinNo", "psmAvailableReserveTerm" })
	public int selectCntAvailableByKaiinNo( Integer companyCd, String kaiinNo, int psmAvailableReserveTerm );

	/**
	 * 顧客が所有する未使用チケット
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
			"select smmfp.*, g.gds_goods_name as goods_name, g.gds_goods_group as goods_group, g.gds_sd_goods_text, g.gds_goods_image, g.gds_goods_id as goods_id " +
			"from " +
				"sales_monthly_membership_fee_payment smmfp " +
			"LEFT JOIN sales_monthly_membership_fee_goods smmfg " +
				"ON smmfp.company_cd = smmfg.company_cd " +
				"and smmfp.office_cd = smmfg.office_cd " +
				"and smmfp.term_id = smmfg.term_id " +
				"and smmfp.smmfg_no = smmfg.smmfg_no " +
				"and smmfp.company_cd = /*companyCd*/ " +
	        "left outer join goods g " +
		        "on g.company_cd = smmfp.company_cd " +
		        "and g.gds_goods_id = smmfg.goods_id " +
				"and g.company_cd = /*companyCd*/ " +
			"LEFT JOIN kokyaku k " +
				"ON k.company_cd = smmfg.company_cd " +
				"and k.kokyaku_cd = smmfg.kokyaku_cd " +
				"and k.company_cd = /*companyCd*/ " +
	        "where " +
	        "exists ( " +
	        "select smmfp_no from sales_monthly_membership_fee_tickets smmft " +
	        "where " +
	        "smmfp.company_cd = smmft.company_cd " +
	        "and smmfp.office_cd = smmft.office_cd " +
	        "and smmfp.term_id = smmft.term_id " +
	        "and smmfp.smmfg_no = smmft.smmfg_no " +
	        "and smmfp.smmfp_no = smmft.smmfp_no " +
	        "and smmfp.regist_kbn = smmft.regist_kbn " +
	        "and smmft.reservation_cd is null " +
	        "and smmft.used_kbn = '0' )" +
	        "and smmfp.company_cd = /*companyCd*/ " +
	        "and k.kya_kaiin_no = /*kaiinNo*/ " +
	        "and smmfp.delete_flag = false " +
			"and ( to_char( smmfp.expiration_date, 'yyyy/MM/dd' ) >= to_char( now(), 'yyyy/MM/dd' ) ) " +
			"AND smmfp.effective_start_date <= current_date + make_interval(days => /*psmAvailableReserveTerm*/) " +
			"and ( smmfp.status = " + HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_CONTINUE +
			" or smmfp.status = " + HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_RECEIVABLE + ") " +
	        "order by smmfp.expiration_date, smmfp.company_cd, smmfp.office_cd, smmfp.term_id, smmfp.smmfp_no"
			)
	@Arguments( { "companyCd", "kaiinNo", "psmAvailableReserveTerm" })
	public List<SalesMonthlyMembershipFeePaymentDto> selectByKaiinNoNotUse(Integer companyCd, String kaiinNo, int psmAvailableReserveTerm);


	/**
	 * 顧客が所有するチケット
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param reservationDate
	 * @return
	 */
	@Sql(
		"SELECT " +
				"smmfp.company_cd , " +
				"smmfp.office_cd , " +
				"smmfp.term_id, " +
				"smmfp.smmfg_no, " +
				"smmfp.smmfp_no, " +
				"smmfg.of_name, " +
				"smmfg.goods_group, " +
				"smmfg.goods_id, " +
				"smmfg.goods_name, " +
				"smmfg.kokyaku_cd, " +
				"smmfg.kya_name, " +
				"smmfp.usage_frequency, " +
				"smmfp.sales_posting_date , " +
				"smmfp.payment_method, " +
				"smmfp.effective_start_date , " +
				"smmfp.expiration_date , " +
				"smmfp.sale_proceeds, " +
				"smmfp.status, " +
				"smmfp.smmfp_office_cd , " +
				"smmfp.smmfp_term_id, " +
				"smmfp.smmfp_sales_no, " +
				"smmfp.smmfp_sales_details_no, " +
				"smmfp.cancel_proc_date , " +
				"smmfp.cancel_proc_office_cd , " +
				"smmfp.cancel_proc_term_id , " +
				"smmfp.cancel_proc_sales_no , " +
				"smmfp.reg_user , " +
				"smmfp.reg_date , " +
				"smmfp.upd_user , " +
				"smmfp.upd_date , " +
				"smmfp.delete_flag  ," +
				"smmfp.regist_kbn " +
		"FROM " +
			"sales_monthly_membership_fee_payment smmfp " +
			"LEFT JOIN sales_monthly_membership_fee_goods smmfg " +
				"ON ( smmfp.company_cd = smmfg.company_cd " +
				"AND smmfp.office_cd = smmfg.office_cd " +
				"AND smmfp.term_id = smmfg.term_id " +
				"AND smmfp.smmfg_no = smmfg.smmfg_no " +
				"AND smmfg.delete_flag = false " +
				") " +
		"WHERE " +
			"smmfp.company_cd = /*companyCd*/ " +
			"AND smmfg.kokyaku_cd = /*kokyakuCd*/ " +
			"AND ( to_char( smmfp.expiration_date, 'yyyyMMdd' ) >= /*reservationDate*/ ) " +
			"AND ( to_char( smmfp.effective_start_date, 'yyyyMMdd' ) <= /*reservationDate*/ ) " +
			"AND ( smmfp.status = " + HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_CONTINUE +
			"OR smmfp.status = " + HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_RECEIVABLE + ") "+
			"AND  smmfp.delete_flag = false " +
		"ORDER BY " +
			"smmfp.expiration_date, " +
			"smmfp.company_cd, " +
			"smmfp.office_cd, " +
			"smmfp.term_id, " +
			"smmfp .smmfp_no "
		)

	@Arguments( { "companyCd", "kokyakuCd", "reservationDate" })
	public List<SalesMonthlyMembershipFeePaymentDto> selectByKokyakuCd(Integer companyCd, Integer kokyakuCd, String reservationDate);

	/**
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 *
	 * @return
	 */
	@Sql("select count(1) from sales_monthly_membership_fee_payment smmfp join sales_monthly_membership_fee_goods smmfg on "
			+ "smmfp.company_cd = smmfg.company_cd "
			+ "and smmfp.office_cd = smmfg.office_cd "
			+ "and smmfp.term_id = smmfg.term_id "
			+ "and smmfp.smmfg_no = smmfg.smmfg_no "
			+ "left join kokyaku k on "
			+ "smmfg.kokyaku_cd = k.kokyaku_cd "
			+ "and smmfg.company_cd = k.company_cd "
			+ "where smmfp.smmfg_no is not null "
			+ "/*IF companyCd != null */ and smmfp.company_cd = /*companyCd*/ /*END*/ "
			+ "/*IF kaiinNo != null */ and k.kya_public_kaiin_no LIKE '%' || /*kaiinNo*/ || '%'/*END*/"
			+ "/*IF kyaName != null*/ and smmfg.kya_name LIKE '%' || /*kyaName*/ || '%'/*END*/"
			+ "/*IF paymentMethod != null*/ and smmfp.payment_method = /*paymentMethod*/ /*END*/ "
			+ "/*IF salesPostingStartFromDate != null*/ and smmfp.sales_posting_date >= /*salesPostingStartFromDate*/ /*END*/ "
			+ "/*IF salesPostingStartToDate != null*/ and smmfp.sales_posting_date <= /*salesPostingStartToDate*/ /*END*/ "
			+ "/*IF officeCd != null*/ and smmfp.office_cd = /*officeCd*/ /*END*/ "
			+ "/*IF goodsName != null */ and smmfg.goods_name LIKE '%' || /*goodsName*/ || '%'/*END*/ ")
	@Arguments({ "companyCd", "kaiinNo", "kyaName", "paymentMethod", "officeCd", "goodsName", "salesPostingStartFromDate", "salesPostingStartToDate" })
	public int selCntBySales(Integer companyCd, String kaiinNo,String kyaName, Integer paymentMethod, Integer officeCd, String goodsName, Timestamp salesPostingStartFromDate, Timestamp salesPostingStartToDate);

	@Sql(	" SELECT " + 
			"  CASE " + 
			"    WHEN smmfp.payment_method = 1 THEN '口座振替' " + 
			"    WHEN smmfp.payment_method = 2 THEN 'カード決済' " + 
			"    WHEN smmfp.payment_method = 3 THEN '振込み' " + 
			"    ELSE '' " + 
			"  END AS payment_method_name, " + 
			"  CASE " + 
			"    WHEN smmfp.status = 0 THEN '継続' " + 
			"    WHEN smmfp.status = 1 THEN '売掛' " + 
			"    WHEN smmfp.status = 2 THEN '休会' " + 
			"    WHEN smmfp.status = 3 THEN '退会' " + 
			"    WHEN smmfp.status = 4 THEN '停止' " + 
			"    ELSE '' " + 
			"  END AS accounting_status, " + 
			"  smmfg.of_name, " + 
			"  smmfg.kya_name, " + 
			"  smmfg.goods_name, " + 
			"  smmfp.*, " + 
			"  k.kya_public_kaiin_no AS kaiin_no, " + 
			"  CASE " + 
			"    WHEN (SELECT " + 
			"        COUNT(1) " + 
			"      FROM sales_monthly_membership_fee_tickets smmft " + 
			"      WHERE smmfp.company_cd = smmft.company_cd " + 
			"      AND smmfp.office_cd = smmft.office_cd " + 
			"      AND smmfp.term_id = smmft.term_id " + 
			"      AND smmfp.regist_kbn = smmft.regist_kbn " + 
			"      AND smmfp.smmfg_no = smmft.smmfg_no " + 
			"      AND smmfp.smmfp_no = smmft.smmfp_no " + 
			"      AND (smmft.used_kbn = 1 " +
			"      OR smmft.reservation_cd IS NOT NULL) " +
			"    ) > 0 THEN TRUE " + 
			"    ELSE FALSE " + 
			"  END use_rsv_flg " + 
			"FROM sales_monthly_membership_fee_payment smmfp "
			+ "left join sales_monthly_membership_fee_goods smmfg on smmfp.company_cd = smmfg.company_cd and smmfp.office_cd = smmfg.office_cd and smmfp.term_id = smmfg.term_id and smmfp.smmfg_no = smmfg.smmfg_no "
			+ "left join kokyaku k on smmfg.kokyaku_cd = k.kokyaku_cd and smmfg.company_cd = k.company_cd where smmfp.smmfg_no is not null "
			+ "/*IF companyCd != null */ and smmfp.company_cd = /*companyCd*/ /*END*/ "
			+ "/*IF officeCd != null */ and smmfp.office_cd = /*officeCd*/ /*END*/ "
			+ "/*IF kaiinNo != null */ and k.kya_public_kaiin_no LIKE '%' || /*kaiinNo*/ || '%'/*END*/"
			+ "/*IF kyaName != null*/ and smmfg.kya_name LIKE '%' || /*kyaName*/ || '%'/*END*/"
			+ "/*IF paymentMethod != null*/ and smmfp.payment_method = /*paymentMethod*/ /*END*/ "
			+ "/*IF salesPostingStartFromDate != null*/ and smmfp.sales_posting_date >= /*salesPostingStartFromDate*/ /*END*/ "
			+ "/*IF salesPostingStartToDate != null*/ and smmfp.sales_posting_date <= /*salesPostingStartToDate*/ /*END*/ "
			+ "/*IF goodsName != null */ and smmfg.goods_name LIKE '%' || /*goodsName*/ || '%'/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_POSTING_DATE_ASC*/ORDER BY smmfp.sales_posting_date ASC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_POSTING_DATE_DESC*/ORDER BY smmfp.sales_posting_date DESC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_EFFECTIVE_START_DATE_ASC*/ORDER BY smmfp.effective_start_date ASC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_EFFECTIVE_START_DATE_DESC*/ORDER BY smmfp.effective_start_date DESC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_EXPIRATION_DATE_ASC*/ORDER BY smmfp.expiration_date ASC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_EXPIRATION_DATE_DESC*/ORDER BY smmfp.expiration_date DESC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KAIIN_NO_ASC*/ORDER BY k.kya_public_kaiin_no ASC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KAIIN_NO_DESC*/ORDER BY k.kya_public_kaiin_no DESC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY smmfg.kya_name ASC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY smmfg.kya_name DESC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_ASC*/ORDER BY smmfg.goods_name ASC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_DESC*/ORDER BY smmfg.goods_name DESC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALE_PROCEEDS_ASC*/ORDER BY smmfg.sale_proceeds ASC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALE_PROCEEDS_DESC*/ORDER BY smmfg.sale_proceeds DESC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ACCOUNTING_STATUS_ASC*/ORDER BY smmfp.status ASC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ACCOUNTING_STATUS_DESC*/ORDER BY smmfp.status DESC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CANCEL_PROC_DATE_ASC*/ORDER BY smmfp.cancel_proc_date ASC/*END*/ "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CANCEL_PROC_DATE_DESC*/ORDER BY smmfp.cancel_proc_date DESC/*END*/ "
			+ "/*IF displayCountFrom!=0*/OFFSET /*displayCount*/0 LIMIT /*displayCountFrom*/10/*END*/"
		)
	@Arguments({ "companyCd","sortType", "kaiinNo", "kyaName", "paymentMethod", "officeCd", "goodsName", "salesPostingStartFromDate", "salesPostingStartToDate", "displayCount", "displayCountFrom" })
	public List<SalesMonthlyMembershipFeePaymentDto> searchSales(Integer companyCd,String sortType,String kaiinNo, String kyaName, Integer paymentMethod, Integer officeCd, String goodsName, Timestamp salesPostingStartFromDate, Timestamp salesPostingStartToDate, Integer displayCount, Integer displayCountFrom);

	/**
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @param psmAvailableReserveTerm
	 *
	 * @return
	 */
	
	@Sql (" SELECT " +
			"DISTINCT(smmfp.*), " +
				"k.kya_public_kaiin_no, " +
				"smmfg.goods_name " +
			"FROM " +
				"sales_monthly_membership_fee_payment smmfp " +
				"join sales_monthly_membership_fee_tickets smmft " +
					"ON smmfp.company_cd = smmft.company_cd " +
					"AND smmfp.office_cd = smmft.office_cd " +
					"AND smmfp.term_id = smmft.term_id " +
					"AND smmfp.smmfg_no = smmft.smmfg_no " +
					"AND smmfp.smmfp_no = smmft.smmfp_no " +
					"AND smmfp.regist_kbn = smmft.regist_kbn " +
					"AND smmft.company_cd = /*companyCd*/ " +
				"left join sales_monthly_membership_fee_goods smmfg " +
					"ON smmfp.company_cd = smmfg.company_cd " +
					"AND smmfp.office_cd = smmfg.office_cd " +
					"AND smmfp.term_id = smmfg.term_id " +
					"AND smmfp.smmfg_no = smmfg.smmfg_no " +
				"left join kokyaku k " +
					"ON smmfg.kokyaku_cd = k.kokyaku_cd " +
					"AND smmfg.company_cd = k.company_cd " +
			"WHERE " +
				"smmfp.company_cd = /*companyCd*/ " +
				"AND smmfg.kokyaku_cd = /*kokyakuCd*/ " +
				"AND smmfp.delete_flag = false " +
				"AND smmfp.smmfp_no in " +
		"(" +
			"SELECT " +
				"smmfp_no " +
		 	"FROM " +
		 		"sales_monthly_membership_fee_tickets " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND used_kbn = '0' ) " +
				"AND ( smmfp.status = " + HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_CONTINUE +
				"OR smmfp.status = " + HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_RECEIVABLE + ") " +
				"AND ( to_char( smmfp.expiration_date, 'yyyy/MM/dd' ) >= to_char( now(), 'yyyy/MM/dd' ) ) " +
				"AND smmfp.effective_start_date <= current_date + make_interval(days => /*psmAvailableReserveTerm*/) " +
			"/*IF sortType == null*/" +
			"ORDER BY smmfp.smmfp_no asc " +
			"/*END*/" +

			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOJYUUON_ASC*/ORDER BY smmfg.goods_name, smmfp.smmfg_no/*END*/ " +

			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_ASC*/ORDER BY ad_check ASC, smmfp.effective_start_date, smmfp.smmfg_no/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_DESC*/ORDER BY ad_check ASC, smmfp.effective_start_date DESC, smmfp.smmfg_no/*END*/ "
			)
	@Arguments( { "companyCd", "kokyakuCd", "psmAvailableReserveTerm", "sortType"})
	public List<SalesMonthlyMembershipFeePaymentDto> selectAvailableByKokyakuCd( Integer companyCd, Integer kokyakuCd, int psmAvailableReserveTerm, String sortType );
}
