package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsHistoryDto;

@S2Dao(bean=SalesMonthlyMembershipFeeGoodsHistoryDto.class)
public interface SalesMonthlyMembershipFeeGoodsHistoryDao {

    /**
	 * Inserts into SalesMonthlyMembershipFeeGoodsHistory with instance values, according
	 * to the column mappings
	 * @param salesMonthlyMembershipFeeGoodsHistoryDto
	 * @return 1- Success
	 */
public int insert(SalesMonthlyMembershipFeeGoodsHistoryDto salesMonthlyMembershipFeeGoodsHistoryDto);

/**
 * @param salesMonthlyMembershipFeeGoodsHistoryDto
 * @return
 */
public int update(SalesMonthlyMembershipFeeGoodsHistoryDto salesMonthlyMembershipFeeGoodsHistoryDto);

/**
 * Get SalesMonthlyMembershipFeeGoodsDetailsHistory based on keys
 * @param companyCd
 * @param officeCd
 * @param termId
 * @param smmfgNo
 * @return SalesMonthlyMembershipFeeGoodsDetailsHistory
 */
@Sql(
		"SELECT * FROM sales_monthly_membership_fee_goods_history WHERE company_cd = /*companyCd*/ "
				+ "AND office_cd = /*officeCd*/ AND term_id = /*termId*/ AND smmfg_no = /*smmfgNo*/")
@Arguments({ "companyCd", "officeCd", "termId", "smmfgNo" })
public List<SalesMonthlyMembershipFeeGoodsHistoryDto> selectBySmmfg(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo);

/**
 *  Get SalesMonthlyMembershipFeeGoodsDetailsHistory based on keys
 * @param companyCd
 * @param officeCd
 * @param termId
 * @param smmfgNo
 * @param count
 * @param from
 * @return
 */
@Sql(
		"SELECT smmfh.*,smmfh.kya_name AS customer_names, k.kya_public_kaiin_no, hu.ha_user_name as upd_user_name, "
		+ "CASE WHEN smmfh.payment_method=1 THEN '口座振替' WHEN smmfh.payment_method=2 THEN 'カード決済' END as payment_method_name,"
		+ "CASE when smmfh.status = 0 then '継続' when smmfh.status = 1 then '売掛' when smmfh.status = 2 then '休会' when smmfh.status = 3 then '退会' when smmfh.status = 4 then '停止' END as accounting_status"
		+ " FROM sales_monthly_membership_fee_goods_history smmfh LEFT JOIN kokyaku k ON "
		+ " smmfh.kokyaku_cd=k.kokyaku_cd AND smmfh.company_cd = k.company_cd "
		+ " LEFT JOIN hansoku_user hu on smmfh.company_cd = hu.company_cd AND smmfh.upd_user = hu.ha_user_id"
		+ " WHERE smmfg_no = /*smmfgNo*/  "
		+ "AND office_cd = /*officeCd*/ AND term_id = /*termId*/ AND smmfh.company_cd = /*companyCd*/ "
		+ "/*IF from!=0*/OFFSET /*count*/0 LIMIT /*from*/10/*END*/")
@Arguments({ "companyCd", "officeCd", "termId","smmfgNo","count","from" })
public List<SalesMonthlyMembershipFeeGoodsHistoryDto> selectBySmmfgCount(Integer companyCd, Integer officeCd, String termId,Integer smmfgNo , Integer count,  Integer from );
	/**
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 *
	 * @return
	 */
	@Sql("select count(1) from sales_monthly_membership_fee_goods_history where company_cd = /*companyCd*/ "
			+ "AND office_cd = /*officeCd*/ AND term_id = /*termId*/ AND smmfg_no = /*smmfgNo*/")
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
	 *
	 * @return
	 */
	@Sql(
			"select *, case " +
			"when payment_method = 1 and status!=2 then '口座引落' " +
			"when payment_method = 2 and status!=2 then 'カード決済'" +
			"when payment_method = 3 and status!=2 then '振込み'" +
			"end as account_settlement_method, case " +
			"when status = 0 then '継続' " +
			"when status = 1 then '売掛' " +
			"when status = 2 then '休会' " +
			"when status = 3 then '退会' " +
			"when status = 4 then '停止' " +
			"end as accounting_status, case " +
			"when status != 2 then coalesce(concat(office_cd,'-',term_id,'-',sales_no)) " +
			"end as receipt_no, case " +
			"when status != 2 then coalesce(use_start_date, NULL) " +
			"end as effective_start_date, case " +
			"when status != 2 then coalesce(expiration_date, NULL) " +
			"end as date_of_expiry, case " +
			"when status != 2 then coalesce(sale_proceeds, NULL) " +
			"end as sales_amount, case  " +
			"when status != 2 then coalesce(concat(usage_frequency, '回')) " +
			"end as number_of_uses_per_month " +
			"from sales_monthly_membership_fee_goods_history where company_cd = /*companyCd*/ AND smmfg_no = /*smmfgNo*/ " +
			"AND office_cd = /*officeCd*/ AND term_id = /*termId*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_MONTHLY_MEMBERSHIP_FEE_GOODS_HISTORY_SALES_POSTING_DAY_ASC*/ORDER BY sales_posting_day ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_MONTHLY_MEMBERSHIP_FEE_GOODS_HISTORY_SALES_POSTING_DAY_DESC*/ORDER BY sales_posting_day DESC/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
		)
	@Arguments({ "companyCd", "officeCd", "termId", "smmfgNo", "sortType", "dispCntFrom", "dispCnt" })
	public List<SalesMonthlyMembershipFeeGoodsHistoryDto> selMonthlyMembershipSalesPageBySmmfgNo(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo, String sortType, int dispCntFrom, int dispCnt);
}
