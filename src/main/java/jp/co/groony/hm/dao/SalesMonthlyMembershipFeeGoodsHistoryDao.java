package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsHistoryDto;

@S2Dao(bean=SalesMonthlyMembershipFeeGoodsHistoryDto.class)
public interface SalesMonthlyMembershipFeeGoodsHistoryDao {

	/**
	 * Inserts into SalesMonthlyMembershipFeeGoodsHistory with instance values,
	 * according to the column mappings
	 * 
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
	 *  
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 * @param dispCntFrom
	 * @param dispCnt
	 * 
	 * @return list
	 */
	@Sql(" SELECT smmfh.*, " + 
			" smmfh.kya_name AS customer_names, " + 
			" k.kya_public_kaiin_no, " + 
			" hu.ha_user_name AS upd_user_name, " + 
			" CASE " + 
				" WHEN smmfh.payment_method = 1 THEN '口座振替' " + 
				" WHEN smmfh.payment_method = 2 THEN 'カード決済' " + 
			" END AS payment_method_name, " + 
			" CASE " + 
				" WHEN smmfh.status = 0 THEN '継続' " + 
				" WHEN smmfh.status = 1 THEN '売掛' " + 
				" WHEN smmfh.status = 2 THEN '休会' " + 
				" WHEN smmfh.status = 3 THEN '退会' " + 
				" WHEN smmfh.status = 4 THEN '停止' " + 
			" END AS accounting_status " + 
		" FROM sales_monthly_membership_fee_goods_history smmfh " + 
		" LEFT JOIN kokyaku k ON smmfh.kokyaku_cd = k.kokyaku_cd " + 
			" AND smmfh.company_cd = k.company_cd " + 
		" LEFT JOIN hansoku_user hu ON smmfh.company_cd = hu.company_cd " + 
			" AND smmfh.upd_user = hu.ha_user_id " + 
		" WHERE smmfh.smmfg_no = /*smmfgNo*/ " + 
			" AND smmfh.office_cd = /*officeCd*/ " + 
			" AND smmfh.term_id = /*termId*/ " + 
			" AND smmfh.company_cd = /*companyCd*/ " +
		" OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 ")
	@Arguments({ "companyCd", "officeCd", "termId","smmfgNo","dispCntFrom","dispCnt" })
	public List<SalesMonthlyMembershipFeeGoodsHistoryDto> selectBySmmfg(Integer companyCd, Integer officeCd, String termId,Integer smmfgNo , Integer dispCntFrom,  Integer dispCnt );

	/**
	 * Fetch count of history based on keys
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 *
	 * @return count
	 */
	@Sql("SELECT count(1) " + 
		" FROM sales_monthly_membership_fee_goods_history " + 
		" WHERE company_cd = /*companyCd*/ " + 
			" AND office_cd = /*officeCd*/ " + 
			" AND term_id = /*termId*/ " + 
			" AND smmfg_no = /*smmfgNo*/ ")
	@Arguments({ "companyCd", "officeCd", "termId", "smmfgNo" })
	public int selCntBySmmfgNo(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo);
}
