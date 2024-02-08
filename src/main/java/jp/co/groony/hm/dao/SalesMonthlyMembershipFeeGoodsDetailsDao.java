package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDetailsDto;

@S2Dao(bean=SalesMonthlyMembershipFeeGoodsDetailsDto.class)
public interface SalesMonthlyMembershipFeeGoodsDetailsDao {
	
    /**
	 * 一覧検索件数

     /**
	 * Inserts into SalesMonthlyMembershipFeeGoodsDetails with instance values, according
	 * to the column mappings
	 *
	 * @param salesMonthlyMembershipFeeGoodsDetailsDto
	 * @return 1- Success
	 */
   public int insert(SalesMonthlyMembershipFeeGoodsDetailsDto salesMonthlyMembershipFeeGoodsDetailsDto);
	/**
	 * Updates into SalesMonthlyMembershipFeeGoodsDetails with instance values, according
	 * to the column mappings
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 * @return
	 * @param salesMonthlyMembershipFeeGoodsDetailsDto
	 * @return 1- Success
	 */
   public int update(SalesMonthlyMembershipFeeGoodsDetailsDto salesMonthlyMembershipFeeGoodsDetailsDto);
	/**
	 * Deletes an entry in SalesMonthlyMembershipFeeGoodsDetails
	 *
	 * @param salesMonthlyMembershipFeeGoodsDto
	 * @return 1- Success
	 */
	public int delete(SalesMonthlyMembershipFeeGoodsDetailsDto salesMonthlyMembershipFeeGoodsDetailsDto);

	@Sql(
			"select count(1) from sales_monthly_membership_fee_goods_details where company_cd = /*companyCd*/ " 
			+ "AND office_cd = /*officeCd*/ AND term_id = /*termId*/  AND smmfg_no = /*smmfgNo*/"
		)
    @Arguments({ "companyCd","officeCd", "termId", "smmfgNo" })
	public int selCntDetailsBySmmfgNo(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo);

   /**
    * 引数の回数以降のレコードをすべて削除
    * @param companyCd
    * @param officeCd
    * @param termId
    * @param smmfgNo
    * @param roundNo
    * @return
    */
	@Sql(
		"delete from sales_monthly_membership_fee_goods_details  WHERE company_cd =/*companyCd*/ AND term_id=/*termId*/ "
		+"AND office_cd=/*officeCd*/ AND smmfg_no = /*smmfgNo*/ and round_no >= /*roundNo*/ ")
	@Arguments({ "companyCd","officeCd","termId","smmfgNo","roundNo"})
	public int deleteByAfterRoundNo(Integer companyCd,  Integer officeCd, String termId, Integer smmfgNo, Integer roundNo);
	
   /**
    * Get SalesMonthlyMembershipFeeGoodsDetails based on keys
    * @param companyCd
    * @param officeCd
    * @param termId
    * @param smmfgNo
    * @return SalesMonthlyMembershipFeeGoodsDetails
    */
    @Sql("SELECT * FROM sales_monthly_membership_fee_goods_details  WHERE company_cd =/*companyCd*/ AND term_id=/*termId*/ "
			+ "AND office_cd=/*officeCd*/ AND smmfg_no = /*smmfgNo*/ ")

	@Arguments({ "companyCd","officeCd","termId","smmfgNo","roundNo"})
	public List<SalesMonthlyMembershipFeeGoodsDetailsDto> selectDetailsByIdgoods(Integer companyCd, Integer officeCd,
			String termId,Integer smmfgNo);
    
    /**
     * Get SalesMonthlyMembershipFeeGoodsDetails based on keys
     * @param companyCd
     * @param officeCd
     * @param termId
     * @param smmfgNo
     * @return SalesMonthlyMembershipFeeGoodsDetails
     */
     @Sql("SELECT * FROM sales_monthly_membership_fee_goods_details  WHERE company_cd =/*companyCd*/ AND term_id=/*termId*/ "
 			+ "AND office_cd=/*officeCd*/ AND smmfg_no = /*smmfgNo*/ ")

 	@Arguments({ "companyCd","officeCd","termId","smmfgNo","roundNo"})
 	public SalesMonthlyMembershipFeeGoodsDetailsDto selectDetailsByIdgoodss(Integer companyCd, Integer officeCd,
 			String termId,Integer smmfgNo);

	/**
	 * Get SalesMonthlyMembershipFeeGoodsDetails based on keys
	 *
	 * @param  smmfgNo
	 * @return SalesMonthlyMembershipFeeGoodsDetails
	 */
    @Sql("SELECT * FROM sales_monthly_membership_fee_goods_details  WHERE company_cd =/*companyCd*/ AND term_id=/*termId*/ "
			+ "AND office_cd=/*officeCd*/ AND smmfg_no = /*smmfgNo*/ AND round_no= /*roundNo*/  ")

	@Arguments({ "companyCd","officeCd","termId","smmfgNo","roundNo"})
	public SalesMonthlyMembershipFeeGoodsDetailsDto selectDetailsByIdSingle(Integer companyCd, Integer officeCd,
			String termId,Integer smmfgNo,Integer roundNo);

	/**
	 * Get un-used SalesMonthlyMembershipFeeGoodsDetails based on keys
	 *
	 * @param  smmfgNo
	 * @return SalesMonthlyMembershipFeeGoodsDetails
	 */
    @Sql("SELECT * FROM sales_monthly_membership_fee_goods_details  WHERE company_cd =/*companyCd*/ AND term_id=/*termId*/ "
			+ "AND office_cd=/*officeCd*/ AND smmfg_no = /*smmfgNo*/")

	@Arguments({ "companyCd","officeCd","termId","smmfgNo"})
	public List<SalesMonthlyMembershipFeeGoodsDetailsDto> selectUnusedDetailsById(Integer companyCd, Integer officeCd,
			String termId,Integer smmfgNo);

	/**
	 * Get SalesMonthlyMembershipFeeGoodsDetails based on keys
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 * @return SalesMonthlyMembershipFeeGoodsDetails
	 */
	@Sql("with recursive t ( " + 
			"  company_cd, office_cd, term_id, smmfg_no, round_no, smmfg_name, abbreviate_smmfg_name, working_mins, sale_proceeds, medical_interval_days, reg_user, reg_date, upd_user, upd_date " + 
			") as ( " + 
			"  select " + 
			"    company_cd, office_cd, term_id, smmfg_no, round_no, smmfg_name, abbreviate_smmfg_name, working_mins, sale_proceeds, medical_interval_days, reg_user, reg_date, upd_user, upd_date " + 
			"  from " + 
			"    ( " + 
			"      select " + 
			"        company_cd, office_cd, term_id, smmfg_no, round_no, smmfg_name, abbreviate_smmfg_name, working_mins, sale_proceeds, medical_interval_days, reg_user, reg_date, upd_user, upd_date " + 
			"       from " + 
			"        sales_monthly_membership_fee_goods_details " + 
			"      where " + 
			"        company_cd =/*companyCd*/ " + 
			"        and term_id = /*termId*/  " + 
			"        and office_cd = /*officeCd*/ " + 
			"        and smmfg_no = /*smmfgNo*/  " + 
			"        and round_no <= /*roundNo*/ " + 
			"      order by " + 
			"        round_no desc " + 
			"      limit " + 
			"        1 " + 
			"    ) x " + 
			"  union " + 
			"  select " + 
			"    t.company_cd, t.office_cd, t.term_id, t.smmfg_no, t.round_no + 1 as round_no, t.smmfg_name, t.abbreviate_smmfg_name, t.working_mins, t.sale_proceeds, t.medical_interval_days, t.reg_user, t.reg_date, t.upd_user, t.upd_date " + 
			"  from " + 
			"    t " + 
			"  where " + 
			"    t.round_no <= /*roundNo*/ " + 
			") " + 
			"select " + 
			"  company_cd, office_cd, term_id, smmfg_no, round_no, smmfg_name, abbreviate_smmfg_name, working_mins, sale_proceeds, medical_interval_days, reg_user, reg_date, upd_user, upd_date " + 
			"from " + 
			"  sales_monthly_membership_fee_goods_details " + 
			"where " + 
			"  company_cd =/*companyCd*/ " + 
			"  and term_id = /*termId*/  " + 
			"  and office_cd = /*officeCd*/ " + 
			"  and smmfg_no = /*smmfgNo*/  " + 
			"  and round_no <= /*roundNo*/ " + 
			"union " + 
			"select " + 
			"  * " + 
			"from " + 
			"  t " + 
			"where " + 
			"  company_cd = /*companyCd*/ " + 
			"  and term_id = /*termId*/  " + 
			"  and office_cd = /*officeCd*/ " + 
			"  and smmfg_no = /*smmfgNo*/  " + 
			"  and round_no <= /*roundNo*/ " + 
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_ASC*/ORDER BY round_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MONTHLY_MEMBERSHIP_FEE_GOODS_DETAILS_ROUND_NO_DESC*/ORDER BY round_no DESC/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "companyCd", "officeCd", "termId", "smmfgNo", "roundNo", "sortType", "dispCntFrom", "dispCnt" })
	public List<SalesMonthlyMembershipFeeGoodsDetailsDto> getSMMFGDetails(Integer companyCd, Integer officeCd,
			String termId, Integer smmfgNo, Integer roundNo, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * get last row
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 *
	 * @return SalesMonthlyMembershipFeeGoodsDetails
	 */
	@Sql("select * from sales_monthly_membership_fee_goods_details where company_cd =/*companyCd*/ AND term_id=/*termId*/ "
			+ "AND office_cd=/*officeCd*/ AND smmfg_no = /*smmfgNo*/ order by round_no desc limit 1")
	@Arguments({ "companyCd", "officeCd", "termId", "smmfgNo" })
	public SalesMonthlyMembershipFeeGoodsDetailsDto getLastRow(Integer companyCd, Integer officeCd, String termId,
			Integer smmfgNo);

}


