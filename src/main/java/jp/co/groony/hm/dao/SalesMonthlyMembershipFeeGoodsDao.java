package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDto;

@S2Dao(bean=SalesMonthlyMembershipFeeGoodsDto.class)
public interface SalesMonthlyMembershipFeeGoodsDao {

	/**
	 * @return
	 */
	public SalesMonthlyMembershipFeeGoodsDto[] selectAll();

	/**
	 * Inserts into SalesMonthlyMembershipFeeGoods with instance values, according
	 * to the column mappings
	 *
	 * @param salesMonthlyMembershipFeeGoodsDto
	 * @return 1- Success
	 */
	@NoPersistentProperty("smmfgNo")
	public int insert(SalesMonthlyMembershipFeeGoodsDto salesMonthlyMembershipFeeGoodsDto);

	/**
	 * Get MonthlyGoods based on smmfg_num
	 *
	 * @param smmfgNo
	 * @return SalesMonthlyMembershipFeeGoods entry based on smmfg_num
	 */
	@Sql("SELECT smmf.*, ko.kya_public_kaiin_no FROM sales_monthly_membership_fee_goods smmf LEFT JOIN  kokyaku ko "
			+ "ON smmf.company_cd = ko.company_cd AND smmf.kokyaku_cd = ko.kokyaku_cd "
			+ "WHERE smmf.company_cd =/*companyCd*/ "
			+ "/*IF officeCd != null */ AND smmf.office_cd = /*officeCd*/ /*END*/ "
			+ "/*IF termId != null */ AND smmf.term_id= /*termId*/ /*END*/ "
			+ " and smmf.smmfg_no = /*smmfgNo*/ ")
	@Arguments({ "companyCd","officeCd","termId","smmfgNo" })
	public SalesMonthlyMembershipFeeGoodsDto selectMonthlyGoods(Integer companyCd,Integer officeCd,String termId,Integer smmfgNo);
	/**
	 * @param companyCd
	 * @return
	 */
	@Sql("SELECT smmf.*,g.gds_goods_name from  sales_monthly_membership_fee_goods smmf inner join goods g on smmf.goods_id=g.gds_goods_id WHERE smmf.company_cd=/*companyCd*/")
	@Arguments({ "companyCd" })
	public List<SalesMonthlyMembershipFeeGoodsDto> goodsId(Integer companyCd);

	/**
	 * 商品IDシーケンスネクスト取得
	 *
	 * @return
	 */
	@Sql("SELECT NEXTVAL('sales_monthly_membership_fee_goods_smmfg_no_seq') AS SEQ")
	public int getNextvalSmmfgNoSeq();
	/**
	 * 商品IDシーケンスカレント取得
	 *
	 * @return
	 */
	@Sql("SELECT CURRVAL('sales_monthly_membership_fee_goods_smmfg_no_seq') AS SEQ")
	public int getCurrvalSmmfgNoSeq();
	/**
	 * query to fetch SalesMonthlyMembershipFeeGoodsHistory details
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param goodsId
	 * @return
	 */
	@Sql(
			"select smmfg.company_cd, smmfg .office_cd , smmfg .term_id, smmfg.smmfg_no, o.of_name ,hu.ha_user_name as contract_personnel_name, smmfg .contract_date ,smmfg .kya_name ,smmfg .goods_name ," +
			"smmfg .sales_posting_day ,smmfg.sale_proceeds ,smmfg .payment_method ,smmfg .use_start_date ,smmfg .usage_frequency , smmfg .deadline , smmfg.next_sales_posting_date, k.kokyaku_cd , k.kya_public_kaiin_no, " +
			"case when smmfg.payment_method = 1 then '口座引落' " +
			"when smmfg.payment_method = 2 then 'カード決済' " +
			"when smmfg.payment_method = 3 then '振込み' end as account_settlement_method " +
			"from sales_monthly_membership_fee_goods smmfg inner join kokyaku k on smmfg .company_cd = k.company_cd and smmfg.kokyaku_cd = k.kokyaku_cd "+
			"inner join hansoku_user hu on smmfg.company_cd = hu.company_cd and smmfg.contract_personnel = hu.ha_user_id " +
			"inner join office o on smmfg.office_cd = o.office_cd where smmfg.company_cd = /*companyCd*/ " +
			"/*IF officeCd != null */ AND smmfg.office_cd = /*officeCd*/ /*END*/ " +
			"/*IF termId != null */ AND smmfg.term_id = /*termId*/ /*END*/ " +
			" and smmfg.smmfg_no = /*smmfgNo*/"
		)
	@Arguments( { "companyCd", "officeCd", "termId", "smmfgNo"})
	public SalesMonthlyMembershipFeeGoodsDto selectSalesMonthlyMembershipFeeDetails(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo );
	/**
	 *
	 * @return SalesMonthlyMembershipFeeGoods
	 */
	@Sql("SELECT * FROM sales_monthly_membership_fee_goods smmf LEFT JOIN "
			+ "kokyaku k ON smmf.kokyaku_cd = k.kokyaku_cd AND smmf.company_cd=k.company_cd "
			+ "WHERE smmf.smmfg_no IS NOT NULL /*IF companyCd != null */ AND smmf.company_cd = /*companyCd*/ /*END*/ "
			+ "/*IF kokyakuCd != null */ AND smmf.kokyaku_cd= /*kokyakuCd*/ /*END*/ "
			+ "/*IF kyaPublicKaiinNo != null*/ AND k.kya_public_kaiin_no  LIKE '%' || /*kyaPublicKaiinNo*/'1' || '%'/*END*/ "
			+ "/*IF kyaName != null*/ AND smmf.kya_name  LIKE '%' || /*kyaName*/ || '%'/*END*/ "
			+"/*IF schNumberOfDaysElapsed != null*/AND CAST(k.kya_last_purchase_date AS date) + /*schNumberOfDaysElapsed*/ <= current_date/*END*/ "
			+ "/*IF paymentMethod != null*/ AND smmf.payment_method = /*paymentMethod*//*END*/ "
			+ "/*IF contractPersonnel != null*/ AND smmf.contract_personnel  LIKE '%' || /*contractPersonnel*/ || '%'/*END*/ "
			+ "/*IF officeCd != null*/AND smmf.office_cd  = /*officeCd*//*END*/ "
			+ "/*IF expirationFromDate != null*/ AND smmf.expiration_date  >= /*expirationFromDate*//*END*/ "
			+ "/*IF expirationToDate != null*/ AND smmf.expiration_date  <= /*expirationToDate*//*END*/ "
			+ "/*IF goodsName != null*/AND smmf.goods_name  LIKE '%' || /*goodsName*/ || '%'/*END*/ "
			+ "/*IF useStartFromDate != null*/ AND smmf.use_start_date  >= /*useStartFromDate*//*END*/ "
			+ "/*IF useStartToDate != null*/ AND smmf.use_start_date  <= /*useStartToDate*//*END*/ "
			+ "/*IF salesPostingDay != null*/ AND smmf.sales_posting_day  = /*salesPostingDay*//*END*/ "
			+ "/*IF status != null*/ AND smmf.status  = /*status*//*END*/ "
			+ "/*IF nextSalesPostingFromDate != null*/ AND smmf.next_sales_posting_date  >= /*nextSalesPostingFromDate*//*END*/ "
			+ "/*IF nextSalesPostingToDate != null*/ AND smmf.next_sales_posting_date  <= /*nextSalesPostingToDate*//*END*/ "
			+ "/*IF regFromDate != null*/AND smmf.withdrawal_date  >= /*regFromDate*//*END*/ "
			+ "/*IF regToDate != null*/ AND smmf.withdrawal_date  <= /*regToDate*//*END*/ "
			+ "/*IF contractFromDate != null*/ AND smmf.contract_date  >= /*contractFromDate*//*END*/ "
			+ "/*IF contractToDate != null*/ AND smmf.contract_date  <= /*contractToDate*//*END*/  "
			+ "/*IF statusCheck != null && statusCheck == 0*/ AND smmf.status!=3 /*END*/ "
		       +   "AND smmf.delete_flag = false ")
	@Arguments({ "companyCd","kyaPublicKaiinNo", "kyaName","schNumberOfDaysElapsed", "paymentMethod", "contractPersonnel", "officeCd", "expirationFromDate",
			"expirationToDate", "goodsName", "useStartFromDate", "useStartToDate", "salesPostingDay", "status","statusCheck",
			"nextSalesPostingFromDate", "nextSalesPostingToDate", "regFromDate", "regToDate", "contractFromDate",
			"contractToDate","kokyakuCd" })
	public List<SalesMonthlyMembershipFeeGoodsDto> count(Integer companyCd,String kyaPublicKaiinNo,String kyaName,Integer schNumberOfDaysElapsed,
			Integer paymentMethod, String contractPersonnel, Integer officeCd, Timestamp expirationFromDate,
			Timestamp expirationToDate, String goodsName, Timestamp useStartFromDate, Timestamp useStartToDate,
			Integer salesPostingDay, Integer status,Integer statusCheck, Timestamp nextSalesPostingFromDate,
			Timestamp nextSalesPostingToDate, Timestamp regFromDate, Timestamp regToDate, Date contractFromDate,
			Date contractToDate,Integer kokyakuCd);

	/**
	 * @param salesMonthlyMembershipFeeGoodsDto
	 * @return int
	 */
	public int update(SalesMonthlyMembershipFeeGoodsDto salesMonthlyMembershipFeeGoodsDto);


	/**
	 *
	 * @return List of SalesMonthlyMembershipFeeGoods
	 */
	@Sql("SELECT CASE WHEN smmf.payment_method=1 THEN '口座振替' WHEN smmf.payment_method=2 THEN 'カード決済' WHEN smmf.payment_method=3 THEN '振込み' ELSE '' END as payment_method_name, "
			+ " (select ha_user_name from hansoku_user hu where company_cd=smmf.company_cd and ha_user_id= smmf.contract_personnel) as contracter,smmf.*,k.kya_public_kaiin_no  "
			+ "FROM sales_monthly_membership_fee_goods smmf LEFT JOIN kokyaku k ON smmf.kokyaku_cd=k.kokyaku_cd AND smmf.company_cd = k.company_cd "
			+ "WHERE smmfg_no IS NOT NULL /*IF companyCd != null */ AND smmf.company_cd = /*companyCd*/ /*END*/ "
			+"AND delete_flag = false "
			+ "/*IF kyaPublicKaiinNo != null*/ AND k.kya_public_kaiin_no  LIKE '%' || /*kyaPublicKaiinNo*/'1' || '%'/*END*/ "
			+"/*IF schNumberOfDaysElapsed != null*/ AND CAST(k.kya_last_purchase_date AS date) + /*schNumberOfDaysElapsed*/ <= current_date/*END*/ "
			+ "/*IF kyaName != null*/ AND smmf.kya_name  LIKE '%' ||  /*kyaName*/ || '%'/*END*/ "
			+ "/*IF kokyakuCd != null */ AND smmf.kokyaku_cd= /*kokyakuCd*/ /*END*/ "
			+ "/*IF paymentMethod != null*/ AND smmf.payment_method = /*paymentMethod*//*END*/ "
			+ "/*IF contractPersonnel != null*/ AND smmf.contract_personnel  LIKE '%' || /*contractPersonnel*/ || '%'/*END*/ "
			+ "/*IF officeCd != null*/AND smmf.office_cd  = /*officeCd*//*END*/ "
			+ "/*IF expirationFromDate != null*/ AND smmf.expiration_date  >= /*expirationFromDate*//*END*/ "
			+ "/*IF expirationToDate != null*/ AND smmf.expiration_date  <= /*expirationToDate*//*END*/ "
			+ "/*IF goodsName != null*/ AND smmf.goods_name  LIKE '%' || /*goodsName*/ || '%'/*END*/ "
			+ "/*IF useStartFromDate != null*/ AND smmf.use_start_date  >= /*useStartFromDate*//*END*/ "
			+ "/*IF useStartToDate != null*/ AND smmf.use_start_date  <= /*useStartToDate*//*END*/ "
			+ "/*IF salesPostingDay != null*/ AND smmf.sales_posting_day  = /*salesPostingDay*//*END*/ "
			+ "/*IF status != null*/AND smmf.status  = /*status*//*END*/ "
			+ "/*IF nextSalesPostingFromDate != null*/ AND smmf.next_sales_posting_date  >= /*nextSalesPostingFromDate*//*END*/ "
			+ "/*IF nextSalesPostingToDate != null*/ AND smmf.next_sales_posting_date  <= /*nextSalesPostingToDate*//*END*/ "
			+ "/*IF regFromDate != null*/ AND smmf.withdrawal_date  >= /*regFromDate*//*END*/ "
			+ "/*IF regToDate != null*/ AND smmf.withdrawal_date  <= /*regToDate*//*END*/ "
			+ "/*IF contractFromDate != null*/ AND smmf.contract_date  >= /*contractFromDate*//*END*/ "
			+ "/*IF contractToDate != null*/ AND smmf.contract_date  <= /*contractToDate*//*END*/ "
			+ "/*IF statusCheck != null && statusCheck == 0*/ AND smmf.status !=3 /*END*/ "
			+"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_CONTRACT_DATE_ASC*/ORDER BY smmf.contract_date ASC, smmf.reg_date DESC /*END*/"
			+"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_CONTRACT_DATE_DESC*/ORDER BY smmf.contract_date DESC, smmf.reg_date DESC /*END*/"
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_START_DATE_ASC*/ORDER BY smmf.use_start_date ASC, smmf.reg_date DESC /*END*/"
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_START_DATE_DESC*/ORDER BY smmf.use_start_date DESC, smmf.reg_date DESC /*END*/"
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_NEXT_SALES_POSTING_DATE_ASC*/ORDER BY smmf.next_sales_posting_date ASC, smmf.reg_date DESC /*END*/"
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_NEXT_SALES_POSTING_DATE_DESC*/ORDER BY smmf.next_sales_posting_date DESC, smmf.reg_date DESC /*END*/"
			+"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_EXPIRY_DATE_ASC*/ORDER BY smmf.expiration_date ASC, smmf.reg_date DESC /*END*/"
			+"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_EXPIRY_DATE_DESC*/ORDER BY smmf.expiration_date DESC, smmf.reg_date DESC /*END*/"
			+ "/*IF displayCountFrom!=0*/OFFSET /*displayCount*/0 LIMIT /*displayCountFrom*/10/*END*/")
	@Arguments({ "companyCd","kyaPublicKaiinNo","schNumberOfDaysElapsed",  "kyaName", "paymentMethod", "contractPersonnel", "officeCd", "expirationFromDate",
			"expirationToDate", "goodsName", "useStartFromDate", "useStartToDate", "salesPostingDay", "status","statusCheck",
			"nextSalesPostingFromDate", "nextSalesPostingToDate", "regFromDate", "regToDate", "contractFromDate",
			"contractToDate", "displayCount", "displayCountFrom","kokyakuCd", "sortType" })
	public List<SalesMonthlyMembershipFeeGoodsDto> searchGoods(Integer companyCd,String kyaPublicKaiinNo,Integer schNumberOfDaysElapsed,
			String kyaName, Integer paymentMethod, String contractPersonnel, Integer officeCd,
			Timestamp expirationFromDate, Timestamp expirationToDate, String goodsName, Timestamp useStartFromDate,
			Timestamp useStartToDate, Integer salesPostingDay, Integer status,Integer statusCheck,Timestamp nextSalesPostingFromDate,
			Timestamp nextSalesPostingToDate, Timestamp regFromDate, Timestamp regToDate, Date contractFromDate,
			Date contractToDat, Integer displayCount, Integer displayCountFrom,Integer kokyakuCd, String sortType);

	/*
	 * dateParam
	 * @return List of SalesMonthlyMembershipFeeGoods
	 */
	@Sql(
		"SELECT * " +
		"FROM sales_monthly_membership_fee_goods " +
		"WHERE next_sales_posting_date BETWEEN cast(/*dateParam*/ as date) + cast('-1 months' as INTERVAL) + cast('1 days' as INTERVAL) AND /*dateParam*/ " +
		"AND status IN (0, 1) " +
		"AND delete_flag = false " +
		"/*IF displayCountFrom!=0*/OFFSET /*displayCount*/0 LIMIT /*displayCountFrom*/10/*END*/"
	)
	@Arguments({ "dateParam", "displayCountFrom", "displayCount" })
	public SalesMonthlyMembershipFeeGoodsDto[] getSalesMonthlyMembershipFeeGoodsDataUpToDate(Timestamp dateParam, Integer displayCountFrom, Integer displayCount);

	/*
	 * dateParam
	 * @return List of SalesMonthlyMembershipFeeGoods
	 */
	@Sql(
		"SELECT count(*) " +
		"FROM sales_monthly_membership_fee_goods " +
		"WHERE next_sales_posting_date BETWEEN cast(/*dateParam*/ as date) + cast('-1 months' as INTERVAL) + cast('1 days' as INTERVAL) AND /*dateParam*/ " +
		"AND status IN (0, 1) " +
		"AND delete_flag = false " +
		"/*IF displayCountFrom!=0*/OFFSET /*displayCount*/0 LIMIT /*displayCountFrom*/10/*END*/"
	)
	@Arguments({ "dateParam", "displayCountFrom", "displayCount" })
	public int getSalesMonthlyMembershipFeeGoodsDataUpToDateCount(Timestamp dateParam, Integer displayCountFrom, Integer displayCount);

}
