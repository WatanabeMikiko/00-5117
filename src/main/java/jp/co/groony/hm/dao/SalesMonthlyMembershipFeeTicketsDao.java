package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;

@S2Dao(bean=SalesMonthlyMembershipFeeTicketsDto.class)
public interface SalesMonthlyMembershipFeeTicketsDao {

	/**
	 * @param SalesMonthlyMembershipFeeTicketsDto
	 * @return
	 */
	public int update(SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto);


	/**
	 * 予約の取消し
	 *
	 * @param companyCd
	 * @param reservedOfficeCd
	 * @param reservedTermId
	 * @param reservationCd
	 * @param salesCourseTicketsDetailsDto
	 * @return
	 */
	@Sql("update sales_monthly_membership_fee_tickets set reserve_office_cd = null, reserve_term_id = null, reservation_cd = null "
			+ "where company_cd = /*companyCd*/ and reserve_office_cd = /*reservedOfficeCd*/ and reserve_term_id = /*reservedTermId*/ and reservation_cd = /*reservationCd*/")
	@Arguments({ "companyCd", "reservedOfficeCd", "reservedTermId", "reservationCd" })
	public void updateCancelReservation(Integer companyCd, Integer reservedOfficeCd, String reservedTermId,
			Long reservationCd);
	/**
	 *
	 * @param salesMonthlyMembershipFeeTicketsDto
	 * @return
	 */
	@NoPersistentProperty("smmftNo")
	public int insert(SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto);

	/**
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 * @param smmfpNo
	 * @param registKbn
	 * @return
	 */
	@Sql("select * from sales_monthly_membership_fee_tickets where company_cd = /*companyCd*/ "+
			" AND office_cd = /*officeCd*/ AND term_id = /*termId*/ AND smmfg_no = /*smmfgNo*/  AND regist_kbn = /*registKbn*/  AND smmfp_no = /*smmfpNo*/ AND delete_flag = false ")
	@Arguments({ "companyCd", "officeCd", "termId", "smmfgNo", "smmfpNo" ,"registKbn" })
	public SalesMonthlyMembershipFeeTicketsDto selectById(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo, Integer smmfpNo,String registKbn );

	/**
	 * SmmftNoシーケンスネクスト取得
	 *
	 * @return
	 */
	@Sql("SELECT NEXTVAL('sales_monthly_membership_fee_tickets_smmft_no_seq') AS SEQ")
	public int getNextvalSmmftNoSeq();
	/**
	 *SmmftNoシーケンスカレント取得
	 *
	 * @return
	 */
	@Sql("SELECT CURRVAL('sales_monthly_membership_fee_tickets_smmft_no_seq') AS SEQ")
	public int getCurrvalSmmftNoSeq();

	/**
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 * @param smmfpNo
	 * @param registKbn
	 *
	 * @return
	 */
	@Sql("select count(1) from sales_monthly_membership_fee_tickets smmft"
			+ " left join reservation r on"
			+ "	r.company_cd = smmft.company_cd "
			+ "	and r.office_cd = smmft.reserve_office_cd "
			+ "	and r.term_id = smmft.reserve_term_id "
			+ "	and r.reservation_cd = smmft.reservation_cd "
			+ " left join office o on "
			+ "	smmft.office_cd = o.office_cd "
			+ "	and smmft .company_cd = o.company_cd "
			+ " where smmft.company_cd = /*companyCd*/ "
			+ " AND smmft.office_cd = /*officeCd*/ AND smmft.term_id = /*termId*/ AND smmft.smmfg_no = /*smmfgNo*/ AND smmft.regist_kbn = /*registKbn*/  AND smmft.smmfp_no = /*smmfpNo*/ AND smmft.delete_flag=false ")
	@Arguments({ "companyCd", "officeCd", "termId", "smmfgNo", "smmfpNo" ,"registKbn" })
	public int selCntBySmmfpNo(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo, Integer smmfpNo,String registKbn );

	/**
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 * @param smmfpNo
	 * @param registKbn
	 * @return
	 */
	@Sql("select smmft.*, get_receipt_no(smmft.company_cd,smmft.used_office_cd,smmft.used_term_id,smmft.used_sales_no) as receiptNo, r.reservation_date, r.completed_flag, r.reservation_start_time, o.of_name as store_name from sales_monthly_membership_fee_tickets smmft "
			+ " left join reservation r on"
			+ "	r.company_cd = smmft.company_cd "
			+ "	and r.office_cd = smmft.reserve_office_cd "
			+ "	and r.term_id = smmft.reserve_term_id "
			+ "	and r.reservation_cd = smmft.reservation_cd "
			+ " left join office o on "
			+ "	smmft.office_cd = o.office_cd "
			+ "	and smmft .company_cd = o.company_cd "
			+ " where smmft.company_cd = /*companyCd*/ and smmft.office_cd = /*officeCd*/ and smmft.term_id = /*termId*/ and smmft.smmfg_no = /*smmfgNo*/ AND smmft.delete_flag=false " +
		"and smmft.smmfp_no = /*smmfpNo*/ AND smmft.regist_kbn = /*registKbn*/  order by smmft.round_no " +
		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "companyCd", "officeCd", "termId" , "smmfgNo", "smmfpNo", "sortType", "dispCntFrom", "dispCnt" ,"registKbn" })
	public List<SalesMonthlyMembershipFeeTicketsDto> selMonthlyMembershipSalesTicketPageBySmmfgNo(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo, Integer smmfpNo  , String sortType, int dispCntFrom, int dispCnt,String registKbn);

	/**
	 * Get all unused records associated with sales_minthly_membership_fee_tickets (reserved for LM app, also get used records)
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 * @param registKbn
	 * @return
	 * */
	@Sql(
			"select " +
	        "smmft.*, smmfg.goods_id, smmfg.goods_name, smmfg.goods_group, " +
	        "smmfp.effective_start_date, smmfp.expiration_date, " +
	        "oop.of_name as used_office_name " +
	        "from " +
	        "sales_monthly_membership_fee_tickets smmft " +
	        "inner join sales_monthly_membership_fee_payment smmfp " +
	        "on(smmft.company_cd = smmfp.company_cd and smmft.office_cd = smmfp.office_cd and smmft.term_id = smmfp.term_id and smmft.smmfg_no = smmfp.smmfg_no and smmft.smmfp_no = smmfp.smmfp_no and smmft.regist_kbn = smmfp.regist_kbn) " +
			"inner join sales_monthly_membership_fee_goods smmfg on (smmft.company_cd = smmfg.company_cd and smmft.office_cd = smmfg.office_cd and smmft.term_id = smmfg.term_id and smmft.smmfg_no = smmfg.smmfg_no) " +
	        "left outer join office_of_period oop on " +
	        "(oop.office_cd = smmft.used_office_cd " +
	        "and to_char(oop.op_start_date, 'yyyymmdd') <= to_char(smmft.upd_date, 'yyyymmdd') and to_char(oop.op_end_date, 'yyyymmdd') > to_char(smmft.upd_date, 'yyyymmdd')) " +
	        "where " +
	        "smmft.company_cd = /*companyCd*/ " +
	    	"AND smmft.delete_flag = false " +
	        "and smmft.office_cd = /*officeCd*/ " +
	        "and smmft.term_id = /*termId*/ " +
	        "and smmft.smmfg_no = /*smmfgNo*/ " +
	        "and smmft.smmfp_no = /*smmfpNo*/ "  +
	        "and smmft.regist_kbn = /*registKbn*/ " +
	        "order by smmft.round_no "
		)
	@Arguments( { "companyCd", "officeCd", "termId", "smmfgNo", "smmfpNo" ,"registKbn"} )
	public List<SalesMonthlyMembershipFeeTicketsDto> selectBySalesMonthlyMembershipFeeTicketsNoNotUseApp(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo, Integer smmfpNo,String registKbn );

	/**
	 *  Get unused sales_monthly_membership_fee_tickets
	 *
	 * @param companyCd
	 * @return
	 */
	@Sql(
	        "select " +
	        "smmft.*, smmfg.goods_id, smmfg.goods_name, smmfg.goods_group, " +
	        "smmfp.effective_start_date, smmfp.expiration_date, " +
	        "oop.of_name as used_office_name " +
	        "from " +
	        "sales_monthly_membership_fee_tickets smmft " +
	        "inner join sales_monthly_membership_fee_payment smmfp " +
	        "on(smmft.company_cd = smmfp.company_cd and smmft.office_cd = smmfp.office_cd and smmft.term_id = smmfp.term_id and smmft.smmfg_no = smmfp.smmfg_no and smmft.smmfp_no = smmfp.smmfp_no and smmft.regist_kbn = smmfp.regist_kbn) " +
			"inner join sales_monthly_membership_fee_goods smmfg on (smmft.company_cd = smmfg.company_cd and smmft.office_cd = smmfg.office_cd and smmft.term_id = smmfg.term_id and smmft.smmfg_no = smmfg.smmfg_no) " +
	        "left outer join office_of_period oop on " +
	        "(oop.office_cd = smmft.used_office_cd " +
	        "and to_char(oop.op_start_date, 'yyyymmdd') <= to_char(smmft.upd_date, 'yyyymmdd') and to_char(oop.op_end_date, 'yyyymmdd') > to_char(smmft.upd_date, 'yyyymmdd')) " +
	        "where " +
	        "smmft.company_cd = /*companyCd*/ " +
	        "and smmft.office_cd = /*officeCd*/ " +
	        "and smmft.term_id = /*termId*/ " +
	        "and smmft.smmfg_no = /*smmfgNo*/ " +
	        "and smmft.smmfp_no = /*smmfpNo*/ " +
	        "AND smmft.delete_flag = false " +
	        "and smmft.used_kbn = '0' " +
	        "and smmft.reservation_cd is null " +
	        "and smmft.regist_kbn = /*registKbn*/ " +
	        "order by smmft.round_no "
		)
	@Arguments( { "companyCd", "officeCd", "termId", "smmfgNo", "smmfpNo" ,"registKbn"} )
	public List<SalesMonthlyMembershipFeeTicketsDto> selectBySalesMonthlyMembershipFeeTicketsNoNotUse(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo, Integer smmfpNo,String registKbn );

	/**
	 * 予約したチケットを取得
	 *
	 * @param companyCd
	 * @param reserveOfficeCd
	 * @param reserveTermId
	 * @param reservationCd
	 * @return
	 */
	@Sql(

        "select " +
        "distinct smmft.*, " +
        "smmfg.goods_group, smmfg.goods_id, smmfg.goods_name, " +
    	"smmfp.effective_start_date, " +
    	"smmfp.expiration_date " +
        "from " +
        "sales_monthly_membership_fee_tickets smmft " +
        "inner join sales_monthly_membership_fee_payment smmfp " +
        "on(smmft.company_cd = smmfp.company_cd and smmft.office_cd = smmfp.office_cd and smmft.term_id = smmfp.term_id and smmft.smmfg_no = smmfp.smmfg_no and smmft.smmfp_no = smmfp.smmfp_no and smmft.regist_kbn = smmfp.regist_kbn) " +
        "left join sales_monthly_membership_fee_goods smmfg on " +
        "(smmfp.company_cd = smmfg.company_cd and smmfp.office_cd = smmfg.office_cd and smmfp.term_id = smmfg.term_id and smmfp.smmfg_no = smmfg.smmfg_no) " +
        "where smmft.company_cd = /*companyCd*/ " +
        "and smmft.reserve_office_cd = /*reserveOfficeCd*/ " +
        "and smmft.reserve_term_id = /*reserveTermId*/ " +
        "and smmft.reservation_cd = /*reservationCd*/ AND smmft.delete_flag = false " +
        "order by smmft.company_cd, smmft.office_cd, smmft.term_id, smmft.smmfg_no"

			)
	@Arguments( { "companyCd", "reserveOfficeCd", "reserveTermId", "reservationCd" })
	public List<SalesMonthlyMembershipFeeTicketsDto> selectByreservationCd(Integer companyCd, Integer reserveOfficeCd, String reserveTermId, Long reservationCd);

	/**
	 * 顧客が所有するチケット
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 * @param smmfpNo
	 * @param targetMonth
	 * @param registKbn
	 * @param reservationDate
	 * @return
	 */
	@Sql(
		"(SELECT " +
			"DISTINCT " +
				"smmft.company_cd, " +
				"smmft.office_cd, " +
				"smmft.term_id, " +
				"smmft.smmfg_no, " +
				"smmft.smmfp_no, " +
				"smmft.smmft_no, " +
				"smmft.round_no, " +
				"smmft.smmfg_name, " +
				"smmft.working_mins," +
				"smmft.medical_interval_days," +
				"smmft.sale_proceeds, " +
				"smmfp.expiration_date, " +
				"smmfp.effective_start_date, " +
		"CASE " +
		"WHEN " +
			"smmft.used_kbn = '1' and (to_char(smmft.used_date, 'yyyymm') <= /*targetMonth*/ or smmft.used_date is null) then '1' else '0' end used_kbn, " +
			"smmft.used_office_cd," +
			"smmft.used_term_id," +
			"smmft.used_sales_no," +
			"smmft.reserve_office_cd," +
			"smmft.reserve_term_id," +
			"smmft.reservation_cd," +
			"smmfp.cancel_proc_date," +
			"smmft.reg_user," +
			"smmft.reg_date," +
			"smmft.upd_user," +
			"smmft.regist_kbn," +
			"smmft.org_round_no, " +
			"smmft.abbreviate_smmfg_name, " +
		"CASE " +
		"WHEN to_char(r.reg_date, 'yyyymm') <= /*targetMonth*/ then smmft.reserve_office_cd else null end as reserve_office_cd, " +
		"CASE " +
        "WHEN to_char(r.reg_date, 'yyyymm') <= /*targetMonth*/ then smmft.reserve_term_id else null end as reserve_term_id, " +
        "CASE " +
        "WHEN to_char(r.reg_date, 'yyyymm') <= /*targetMonth*/ then smmft.reservation_cd else null end as reservation_cd, " +
		"smmft.upd_date," +
		"smmft.sync_key_date," +
		"smmft.sync_kbn," +
		"smmfp.status," +
		"CASE " +
    	"WHEN smmft.used_kbn = '1' and (to_char(smmft.used_date, 'yyyymm') <= /*targetMonth*/ or smmft.used_date is null) then " +
    	"CASE " +
    	"WHEN smmft.used_date is not null then smmft.used_date else smmft.reg_date end " +
    	"ELSE null END as used_date, " +
		"smmfg.goods_name, " +
		"smmfp.smmfg_no, " +
		"smmfg.goods_id, " +
		"CASE " +
		"WHEN smmft.used_kbn = '1' and (to_char(smmft.used_date, 'yyyymm') <= /*targetMonth*/ or smmft.used_date is null) then oop.of_name else null end as used_office_name, " +
		"CASE " +
		" WHEN smmft.used_kbn = '1' and (to_char(smmft.used_date, 'yyyymm') <= /*targetMonth*/ or smmft.used_date is null) then COALESCE(o.of_s_name, oop.of_name) else null end AS used_office_name_disp, " +
		"CASE " +
		"WHEN smmft.used_kbn = '1' and (to_char(smmft.used_date, 'yyyymm') <= /*targetMonth*/ or smmft.used_date is null) then get_receipt_no(smmft.company_cd, smmft.used_office_cd, smmft.used_term_id, smmft.used_sales_no) else null end AS used_receipt_no, " +
		"CASE " +
	 	"WHEN to_char(r.reg_date, 'yyyymm') <= /*targetMonth*/ then r.reservation_start_time else null end as reservation_start_time, " +
		"r.completed_flag " +
	"FROM " +
		" sales_monthly_membership_fee_tickets smmft " +
		"INNER JOIN sales_monthly_membership_fee_payment smmfp " +
		"ON (smmft.company_cd = smmfp.company_cd " +
		"AND smmft.office_cd = smmfp.office_cd " +
		"AND smmft.term_id = smmfp.term_id " +
		"AND smmft.smmfg_no = smmfp.smmfg_no " +
		"AND smmft.smmfp_no = smmfp.smmfp_no " +
		"AND smmft.regist_kbn = smmfp.regist_kbn " +
		"AND ( to_char( smmfp.expiration_date, 'yyyyMMdd' ) >= /*reservationDate*/ ) " +
		"AND ( to_char( smmfp.effective_start_date, 'yyyyMMdd' ) <= /*reservationDate*/ ) " +
		"AND ( smmfp.status = " + HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_CONTINUE +
		"OR smmfp.status = " + HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_RECEIVABLE + ") " +
		 ") " +
		"INNER JOIN sales_monthly_membership_fee_goods smmfg " +
		" ON (smmft.company_cd = smmfg.company_cd " +
		"AND smmft.office_cd = smmfg.office_cd " +
		"AND smmft.term_id = smmfg.term_id " +
		"AND smmft.smmfg_no = smmfg.smmfg_no) " +
		"LEFT OUTER JOIN office_of_period oop " +
		"ON " +
		"(oop.office_cd = smmft.used_office_cd and to_char(oop.op_start_date, 'yyyymmdd') <= to_char(smmft.upd_date, 'yyyymmdd') and to_char(oop.op_end_date, 'yyyymmdd') > to_char(smmft.upd_date, 'yyyymmdd'))" +
		"LEFT OUTER JOIN office o on (smmft.used_office_cd = o.office_cd) " +
		"LEFT OUTER JOIN reservation r on smmft.company_cd = r.company_cd " +
		"AND smmft.reserve_office_cd = r.office_cd " +
		"AND smmft.reserve_term_id = r.term_id " +
		"AND smmft.reservation_cd = r.reservation_cd " +
	"WHERE " +
		"smmft.company_cd = /*companyCd*/ " +
		"AND smmft.office_cd = /*officeCd*/ " +
		"AND smmft.term_id = /*termId*/ " +
		"AND smmft.smmfg_no = /*smmfgNo*/ " +
		"AND smmft.smmfp_no = /*smmfpNo*/ " +
		"AND smmft.regist_kbn = /*registKbn*/ AND smmft.delete_flag = false " +
	"ORDER BY " +
		"smmft.round_no" +
		")"
	)
	@Arguments( { "companyCd", "officeCd", "termId", "smmfgNo", "smmfpNo", "targetMonth", "registKbn", "reservationDate" })
	public List<SalesMonthlyMembershipFeeTicketsDto> selectBySalesMonthlyMembershipFeeTicketsSmmfpNo(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo, Integer smmfpNo, String targetMonth, String registKbn, String reservationDate );

	@Sql( "SELECT " +
				"smmft.* " +

		  "FROM " +
				"sales_monthly_membership_fee_tickets smmft " +

		  "WHERE " +
			"smmft.company_cd = /*companyCd*/ " +
			"AND smmft.office_cd = /*officeCd*/ " +
			"AND smmft.term_id = /*termId*/ " +
			"AND smmft.smmfg_no = /*smmfgNo*/ " +
			"AND smmft.smmfp_no = /*smmfpNo*/ " +
			"AND smmft.regist_kbn = /*registKbn*/ AND smmft.delete_flag=false " +

		"ORDER BY " +
			"smmft.round_no ASC "
		)
	@Arguments( { "companyCd", "officeCd", "termId", "smmfgNo", "smmfpNo" ,"registKbn" })
	public List<SalesMonthlyMembershipFeeTicketsDto> selectAvailableBySalesMonthlyTicketsNo( Integer companyCd, Integer officeCd, String termId, Integer smmfgNo, Integer smmfpNo,String registKbn );

	@Sql(

	        "select " +
	        "smmft.*, " +
	        "smmfg.goods_group, smmfg.goods_id, smmfg.goods_name " +
	        "from " +
	        "sales_monthly_membership_fee_tickets smmft " +
	        "inner join sales_monthly_membership_fee_payment smmfp " +
	        "on(smmft.company_cd = smmfp.company_cd and smmft.office_cd = smmfp.office_cd and smmft.term_id = smmfp.term_id and smmft.smmfg_no = smmfp.smmfg_no and smmft.smmfp_no = smmfp.smmfp_no and smmft.regist_kbn = smmfp.regist_kbn) " +
	        "left join sales_monthly_membership_fee_goods smmfg on " +
	        "(smmfp.company_cd = smmfg.company_cd and smmfp.office_cd = smmfg.office_cd and smmfp.term_id = smmfg.term_id and smmfp.smmfg_no = smmfg.smmfg_no) " +
	        "where smmft.company_cd = /*companyCd*/ " +
	        "and smmft.reserve_office_cd = /*reserveOfficeCd*/ " +
	        "and smmft.reserve_term_id = /*reserveTermId*/ " +
	        "and smmft.reservation_cd = /*reservationCd*/ AND smmft.delete_flag = false " +
	        "order by smmft.company_cd, smmft.office_cd, smmft.term_id, smmft.smmfg_no"

				)
		@Arguments( { "companyCd", "reserveOfficeCd", "reserveTermId", "reservationCd" })
		public List<SalesMonthlyMembershipFeeTicketsDto> selectBySalesReservationCd(Integer companyCd, Integer reserveOfficeCd, String reserveTermId, Long reservationCd);
	
	/**
	 * 月額チケットの解約時に販売された月会費チケットの累計。
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @param registKbn
	 * @return
	 */
@Sql( "SELECT  " +
				"COUNT(1) "	 +
			"FROM " +
				"sales_monthly_membership_fee_tickets " +
			"WHERE company_cd = /*companyCd*/ " +
				"AND office_cd = /*OfficeCd*/ " +
				"AND term_id =/*termId*/ " +
				"AND smmfg_no =/*smmfgNo*/ " +
				"AND smmfp_no =/*smmfpNo*/ "  +
				"AND regist_kbn = /*registKbn*/ " 
		)
@Arguments({ "companyCd", "OfficeCd", "termId", "smmfgNo", "smmfpNo", "registKbn"})
public int smmftCountSmmfp(Integer companyCd, Integer OfficeCd, String smmfgNo, Integer salesNo, Integer smmfpNo, String registKbn );

		/**
		 * 購入した月会費商品を解約するとdelete_flagの更新
		 * 
		 * @param companyCd
		 * @param officeCd
		 * @param termId
		 * @param salesNo
		 * @param salesDetailsNo
		 * @param registKbn
		 * @return
		 */
	@Sql( "UPDATE " +
					"sales_monthly_membership_fee_tickets " +
				"SET delete_flag = true " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*OfficeCd*/ " +
					"AND term_id =/*termId*/ " +
					"AND smmfg_no =/*smmfgNo*/ " +
					"AND smmfp_no =/*smmfpNo*/ " +
					"AND regist_kbn = /*registKbn*/ "
			)
	@Arguments({ "companyCd", "OfficeCd", "termId", "smmfgNo", "smmfpNo", "registKbn"})
	public int updateDeleteFlagSmmft(Integer companyCd, Integer OfficeCd, String smmfgNo, Integer salesNo, Integer smmfpNo, String registKbn );

}
