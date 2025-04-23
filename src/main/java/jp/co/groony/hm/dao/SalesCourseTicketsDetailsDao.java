/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;
import java.util.Map;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;

/**
 * 販売済コースチケット明細DAO
 * @author h.ikemoto
 *
 */
@S2Dao(bean=SalesCourseTicketsDetailsDto.class)
public interface SalesCourseTicketsDetailsDao {

	/**
	 * @return
	 */
	public SalesCourseTicketsDetailsDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesCourseTicketsNo
	 * @param salesRoundNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id",
			"sales_course_tickets_no", "sales_round_no" })
	public SalesCourseTicketsDetailsDto selectById(Integer companyCd,
			Integer officeCd, String termId, Integer salesCourseTicketsNo,
			Integer salesRoundNo);

	/**
	 * 利用したチケットを取得
	 *
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"select * from sales_course_tickets_details where company_cd = /*companyCd*/ and used_office_cd = /*usedOfficeCd*/ " +
			"and used_term_id = /*usedTermId*/ and used_sales_no = /*usedSalesNo*/ and sales_course_tickets_no = /*salesCourseTicketsNo*/ and sales_round_no = /*salesRoundNo*/"
		)
	@Arguments( { "companyCd", "usedOfficeCd", "usedTermId", "usedSalesNo", "salesCourseTicketsNo", "salesRoundNo" })
	public SalesCourseTicketsDetailsDto selectUsed(Integer companyCd, Integer usedOfficeCd, String usedTermId, Integer usedSalesNo, Integer salesCourseTicketsNo, Integer salesRoundNo);

	/**
	 * 利用したチケットを取得
	 *
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"select sctd.*, sct.goods_name, sct.goods_group from sales_course_tickets_details sctd " +
			"inner join sales_course_tickets sct on (sctd.company_cd = sct.company_cd and sctd.office_cd = sct.office_cd and sctd.term_id = sct.term_id and sctd.sales_course_tickets_no = sct.sales_course_tickets_no) " +
			"where sctd.company_cd = /*companyCd*/ and sctd.used_office_cd = /*usedOfficeCd*/ " +
			"and sctd.used_term_id = /*usedTermId*/ and sctd.used_sales_no = /*usedSalesNo*/ " +
			"order by sctd.sales_course_tickets_no, sctd.sales_round_no"
		)
	@Arguments( { "companyCd", "usedOfficeCd", "usedTermId", "usedSalesNo" })
	public List<SalesCourseTicketsDetailsDto> selectUsedBySalesNo(Integer companyCd, Integer usedOfficeCd, String usedTermId, Integer usedSalesNo);

	/**
	 * 予約済みかつ未会計のチケットを予約コードリストで一括取得
	 *
	 * @param companyCd
	 * @param reservationCdList
	 * @return
	 */
	@Sql(
			"select sctd.*, sct.goods_name, sct.goods_group from sales_course_tickets_details sctd " +
			"inner join sales_course_tickets sct on (sctd.company_cd = sct.company_cd and sctd.office_cd = sct.office_cd and sctd.term_id = sct.term_id and sctd.sales_course_tickets_no = sct.sales_course_tickets_no) " +
			"where sctd.company_cd = /*companyCd*/ " +
			"and sctd.reserve_office_cd = /*reservationOfficeCd*/ " +
			"and sctd.reservation_cd in /*reservationCdList*/(0,0) " +
			"and sctd.used_sales_no is null " +
			"order by sctd.sales_course_tickets_no, sctd.sales_round_no"
		)
	@Arguments( { "companyCd", "reservationOfficeCd", "reservationCdList" })
	public List<SalesCourseTicketsDetailsDto> selectReservedListByReservationCd(Integer companyCd, Integer reservationOfficeCd, List<Long> reservationCdList);

	/**
	 * 販売済コースチケット（返品）を取得
	 *
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"select * from sales_course_tickets_details where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and term_id = /*termId*/ " +
			"and sales_course_tickets_no = /*salesCourseTicketsNo*/ and sales_round_no = /*salesRoundNo*/ Order By sales_round_no "
		)
	@Arguments( { "companyCd", "officeCd", "termId", "salesCourseTicketsNo", "salesRoundNo" })
	public SalesCourseTicketsDetailsDto selectReturn(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo, Integer salesRoundNo);


	/**
	 * sales_course_ticketsに紐付くレコードをすべて取得
	 *
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"SELECT " +
            "std.company_cd, " +
            "std.office_cd, " +
            "std.term_id, " +
            "std.sales_course_tickets_no, " +
            "std.sales_round_no, " +
            "std.goods_id, " +
            "std.working_mins, " +
            "std.available_price, " +
            "std.sale_proceeds, " +
            "std.sale_proceeds_cash, " +
            "std.sale_proceeds_credit, " +
            "std.sale_proceeds_ticket, " +
            "std.sale_proceeds_receivable, " +
            "case when used_kbn = '1' and (to_char(std.used_date, 'yyyymm') <= /*targetMonth*/ or std.used_date is null) then '1' else '0' end used_kbn, " +
            "std.used_office_cd, " +
            "std.used_term_id, " +
            "std.used_sales_no, " +
            "std.used_kaiin_no, " +
            "std.reg_user, " +
            "std.reg_date, " +
            "std.upd_user, " +
            "std.upd_date, " +
            "case when to_char(r.reg_date, 'yyyymm') <= /*targetMonth*/ then std.reserve_office_cd else null end as reserve_office_cd, " +
            "case when to_char(r.reg_date, 'yyyymm') <= /*targetMonth*/ then std.reserve_term_id else null end as reserve_term_id, " +
            "case when to_char(r.reg_date, 'yyyymm') <= /*targetMonth*/ then std.reservation_cd else null end as reservation_cd, " +
            "std.use_point, " +
            "std.discount, " +
            "std.discount_sales, " +
            "std.discount_goods, " +
            "std.discount_coupon_sales, " +
            "std.discount_coupon_goods, " +
            "std.special_discount_sales, " +
            "std.special_discount_goods, " +
            "std.discount_ticket_sales, " +
            "std.discount_ticket_goods, " +
            "case when used_kbn = '1' and (to_char(std.used_date, 'yyyymm') <= /*targetMonth*/ or std.used_date is null) then " +
            	"case when std.used_date is not null then std.used_date else std.reg_date end " +
            "else null end as used_date, " +
            "std.ctd_name, " +
            "std.abbreviate_ctd_name, " +
            "std.discount_km, " +
            "std.sale_proceeds_remittance, " +
            "std.sale_proceeds_transfer, " +
            "std.sale_proceeds_change, " +
            "std.medical_interval_days, " +
			"sct.goods_name, sct.goods_group, " +
			"case when used_kbn = '1' and (to_char(std.used_date, 'yyyymm') <= /*targetMonth*/ or std.used_date is null) then oop.of_name else null end as used_office_name, " +
			"case when used_kbn = '1' and (to_char(std.used_date, 'yyyymm') <= /*targetMonth*/ or std.used_date is null) then COALESCE(o.of_s_name, oop.of_name) else null end AS used_office_name_disp " +
			",case when used_kbn = '1' and (to_char(std.used_date, 'yyyymm') <= /*targetMonth*/ or std.used_date is null) then get_receipt_no(std.company_cd, std.used_office_cd, std.used_term_id, std.used_sales_no) else null end AS used_receipt_no " +
			",case when to_char(r.reg_date, 'yyyymm') <= /*targetMonth*/ then r.reservation_start_time else null end as reservation_start_time " +
			",r.completed_flag " +
			",std.actual_date " +
		"FROM " +
			"sales_course_tickets_details std " +

		"INNER JOIN sales_course_tickets sct ON (std.company_cd = sct.company_cd and std.office_cd = sct.office_cd and std.term_id = sct.term_id and std.sales_course_tickets_no = sct.sales_course_tickets_no) " +

        "LEFT OUTER JOIN office_of_period oop ON " +
        "(oop.office_cd = std.used_office_cd " +
        "and to_char(oop.op_start_date, 'yyyymmdd') <= to_char(std.upd_date, 'yyyymmdd') and to_char(oop.op_end_date, 'yyyymmdd') > to_char(std.upd_date, 'yyyymmdd')) " +

        "LEFT OUTER JOIN office o ON (std.used_office_cd = o.office_cd) " +

        "LEFT OUTER JOIN reservation r " +
        "ON std.company_cd = r.company_cd " +
        "AND std.reserve_office_cd = r.office_cd " +
        "AND std.reserve_term_id = r.term_id " +
        "AND std.reservation_cd = r.reservation_cd " +
        // "AND r.delete_flag = false " + // 主キーで検索してれば余計な条件

        "WHERE " +
	        "std.company_cd = /*companyCd*/ " +
	        "and std.office_cd = /*officeCd*/ " +
	        "and std.term_id = /*termId*/ " +
	        "and std.sales_course_tickets_no = /*salesCourseTicketsNo*/ " +
	        "ORDER BY std.sales_round_no"

		)
	@Arguments( { "companyCd", "officeCd", "termId", "salesCourseTicketsNo", "targetMonth" })
	public List<SalesCourseTicketsDetailsDto> selectBySalesCourseTicketsNo(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo, String targetMonth);

	/**
	 * sales_course_ticketsに紐付く未使用レコードをすべて取得
	 *
	 * @param companyCd
	 * @return
	 */
	@Sql(
        "select " +
        "std.*, sct.goods_name, sct.goods_group, " +
        "oop.of_name as used_office_name " +
        "from " +
        "sales_course_tickets_details std " +

		"inner join sales_course_tickets sct on (std.company_cd = sct.company_cd and std.office_cd = sct.office_cd and std.term_id = sct.term_id and std.sales_course_tickets_no = sct.sales_course_tickets_no) " +

        "left outer join office_of_period oop on " +
        "(oop.office_cd = std.used_office_cd " +
        "and to_char(oop.op_start_date, 'yyyymmdd') <= to_char(std.upd_date, 'yyyymmdd') and to_char(oop.op_end_date, 'yyyymmdd') > to_char(std.upd_date, 'yyyymmdd')) " +
        "where " +
        "std.company_cd = /*companyCd*/ " +
        "and std.office_cd = /*officeCd*/ " +
        "and std.term_id = /*termId*/ " +
        "and std.sales_course_tickets_no = /*salesCourseTicketsNo*/ " +
        "and std.used_kbn = '0' " +
        "and std.reservation_cd is null " +
        "order by std.sales_round_no"

		)
	@Arguments( { "companyCd", "officeCd", "termId", "salesCourseTicketsNo" })
	public List<SalesCourseTicketsDetailsDto> selectBySalesCourseTicketsNoNotUse(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo);

//	/**
//	 * 会員Noで、売上詳細情報取得（施術履歴で使用）
//	 * @param companyCd
//	 * @param salKaiinNo
//	 * @param sortType
//	 * @param dispCntFrom
//	 * @param dispCnt
//	 * @return
//	 */
//	@Sql(	"SELECT " +
//			"sctd.company_cd, sctd.used_office_cd, sctd.used_term_id, sctd.used_sales_no, " +
//			"sct.goods_name as goods_name, sctd.ctd_name, sctd.working_mins, sctd.available_price, sctd.sales_round_no, " +
//			"sctd.office_cd, sctd.term_id, sctd.sales_course_tickets_no " +
//
//			  "FROM (SELECT s. * " +
//					  "FROM sales s " +
//					 "WHERE s.company_cd = /*companyCd*/ " +
//					   "AND s.sal_kaiin_no = /*salKaiinNo*/ " +
//					   "AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_ASC*/ORDER BY s.sal_sales_date ASC, s.reg_date ASC/*END*/ " +
//			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_DESC*/ORDER BY s.sal_sales_date DESC, s.reg_date DESC/*END*/ " +
//			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ ) s2 " +
//
//			"inner join sales_course_tickets_details sctd on " +
//			"(sctd.company_cd = s2.company_cd and sctd.used_office_cd = s2.office_cd and sctd.used_term_id = s2.sal_term_id and sctd.used_sales_no = s2.sales_no and sctd.used_kbn = '1' ) " +
//			"inner join sales_course_tickets sct on " +
//			"(sctd.company_cd = sct.company_cd and sctd.office_cd = sct.office_cd and sctd.term_id = sct.term_id and sctd.sales_course_tickets_no = sct.sales_course_tickets_no) " +
//
//			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_ASC*/ORDER BY s2.sal_sales_date ASC, s2.reg_date ASC, sctd.sales_course_tickets_no, sctd.sales_round_no/*END*/ " +
//			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_DESC*/ORDER BY s2.sal_sales_date DESC, s2.reg_date DESC, sctd.sales_course_tickets_no, sctd.sales_round_no/*END*/ "
//			)
//	@Arguments( { "companyCd", "salKaiinNo", "sortType", "dispCntFrom", "dispCnt" })
//	public List<SalesCourseTicketsDetailsDto> selectByCompanyCdSalKaiinNo(Integer companyCd, String salKaiinNo, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 販売済コースチケットを利用した売上の件数
	 *
	 * @param companyCd
	 * @param salKaiinNo
	 * @return
	 */
	@Sql(
        "select " +
        "count(1) " +
        "from sales sal " +
        "inner join sales_course_tickets_details sctd on " +
        "(sctd.company_cd = sal.company_cd and sctd.used_office_cd = sal.office_cd and sctd.used_term_id = sal.sal_term_id and sctd.used_sales_no = sal.sales_no and sctd.used_kbn = '1') " +
        "where sal.company_cd = /*companyCd*/ " +
        "and sal.sal_kaiin_no = /*salKaiinNo*/ " +
        "and sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'"
			)
	@Arguments( { "companyCd", "salKaiinNo" })
	public int selectCourseTicketsSalesCntByCompanyCdSalKaiinNo(Integer companyCd, String salKaiinNo);

	/**
	 * 予約したチケットを取得
	 *
	 * @param companyCd
	 * @param salKaiinNo
	 * @return
	 */
	@Sql(

        "select " +
        "sctd.*, " +
        "sct.goods_group, sct.goods_id, sct.goods_name " +
        "from " +
        "sales_course_tickets_details sctd " +
        "inner join sales_course_tickets sct " +
        "on(sctd.company_cd = sct.company_cd and sctd.office_cd = sct.office_cd and sctd.term_id = sct.term_id and sctd.sales_course_tickets_no = sct.sales_course_tickets_no) " +
        "where sctd.company_cd = /*companyCd*/ " +
        "and sctd.reserve_office_cd = /*reserveOfficeCd*/ " +
        "and sctd.reserve_term_id = /*reserveTermId*/ " +
        "and sctd.reservation_cd = /*reservationCd*/ " +
        "order by sctd.company_cd, sctd.office_cd, sctd.term_id, sctd.sales_course_tickets_no, sctd.sales_round_no"

			)
	@Arguments( { "companyCd", "reserveOfficeCd", "reserveTermId", "reservationCd" })
	public List<SalesCourseTicketsDetailsDto> selectByreservationCd(Integer companyCd, Integer reserveOfficeCd, String reserveTermId, Long reservationCd);

	/**
	 * 未使用コースチケット情報取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesCourseTicketsNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"sctd.* " +
			"FROM " +
				"sales_course_tickets_details sctd " +
			"WHERE " +
				"sctd.company_cd = /*companyCd*/ " +
				"AND " +
				"sctd.office_cd = /*officeCd*/ " +
				"AND " +
				"sctd.term_id = /*termId*/ " +
				"AND " +
				"sctd.sales_course_tickets_no = /*salesCourseTicketsNo*/ " +
			"ORDER BY " +
				"sctd.sales_round_no ASC "
		)
	@Arguments( { "companyCd", "officeCd", "termId", "salesCourseTicketsNo" })
	public List<SalesCourseTicketsDetailsDto> selectAvailableBySalesCourseTicketsNo( Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo );

	/**
	 * @param salesCourseTicketsDetailsDto
	 * @return
	 */
	public int insert(SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto);

	/**
	 * @param salesCourseTicketsDetailsDto
	 * @return
	 */
	public int update(SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto);

	/**
	 * 予約の取消し
	 *
	 * @param companyCd
	 * @param salKaiinNo
	 * @return
	 */
	@Sql(
        "update sales_course_tickets_details set reserve_office_cd = null, reserve_term_id = null, reservation_cd = null " +
        "where company_cd = /*companyCd*/ and reserve_office_cd = /*reserveOfficeCd*/ and reserve_term_id = /*reserveTermId*/ and reservation_cd = /*reservationCd*/"
			)
	@Arguments( { "companyCd", "reserveOfficeCd", "reserveTermId", "reservationCd" })
	public void updateCancelReservation(Integer companyCd, Integer reserveOfficeCd, String reserveTermId, Long reservationCd);

	/**
	 * @param salesCourseTicketsDetailsDto
	 * @return
	 */
	public int delete(SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto);

	/**
	 * 使用済みのチケットを取得する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql("  SELECT " +
			"     sctd.company_cd AS company_cd" +
			"    ,sctd.used_office_cd AS used_office_cd " +
			"    ,sctd.used_term_id AS used_term_id " +
			"    ,sctd.used_sales_no AS used_sales_no " +
			"    ,sctd.sales_round_no AS sales_round_no " +
			"    ,sctd.ctd_name AS ctd_name " +
			"    ,sct.goods_name AS goods_name " +
			"  FROM " +
			"    sales_course_tickets sct " +
			"  INNER JOIN sales_course_tickets_details sctd ON " +
			"    sct.company_cd = sctd.company_cd " +
			"  AND sct.office_cd = sctd.office_cd " +
			"  AND sct.term_id = sctd.term_id " +
			"  AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
			"  WHERE " +
			"    sct.delete_flag = false " +
			"  AND sctd.used_kbn = '1' " +
			"  AND sctd.used_office_cd IS NOT NULL " +
			"  AND sctd.company_cd = /*companyCd*/ " +
			"  AND sctd.used_office_cd = /*officeCd*/ " +
			"  AND sctd.used_term_id = /*termId*/ " +
			"  AND sctd.used_sales_no = /*salesNo*/ " +
			"  ORDER BY " +
			"    sctd.sales_course_tickets_no ")
	@Arguments( { "companyCd", "officeCd", "termId", "salesNo" })
	public List<SalesCourseTicketsDetailsDto> selectListUseTicket(Integer companyCd, Integer officeCd, String termId, Integer salesNo);


	/**
	 * 使用済みのチケットを取得する（スタッフ売上と結合して施術担当を取得）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql("  SELECT " +
			"     sctd.company_cd AS company_cd" +
			"    ,sctd.used_office_cd AS used_office_cd " +
			"    ,sctd.used_term_id AS used_term_id " +
			"    ,sctd.used_sales_no AS used_sales_no " +
			"    ,sctd.sales_round_no AS sales_round_no " +
			"    ,sctd.ctd_name AS ctd_name " +
			"    ,sct.goods_name AS goods_name " +

			",sctd.sales_course_tickets_no " +
			",sctd.sales_round_no " +
    		", ss.ha_user_id AS sales_goods_tantou_id " +
    		", hu.ha_user_name AS sales_goods_tantou_name " +
    		", hu.ha_user_sex AS sales_goods_tantou_sex " +

			"  FROM " +
			"    sales_course_tickets sct " +
			"  INNER JOIN sales_course_tickets_details sctd ON " +
			"    sct.company_cd = sctd.company_cd " +
			"  AND sct.office_cd = sctd.office_cd " +
			"  AND sct.term_id = sctd.term_id " +
			"  AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +

    		" left outer join sales_staff ss " +
    		" 	on (ss.company_cd = sctd.company_cd and ss.sct_office_cd = sctd.office_cd and ss.sct_term_id = sctd.term_id " +
    		"		and ss.sales_course_tickets_no = sctd.sales_course_tickets_no and ss.sales_round_no = sctd.sales_round_no " +
    		"		and ss.delete_flg != true and ss.allotment_rate > 0 " +
    				"and not exists ( " +
    					"select " +
    						"1 " +
    					"from " +
    						"sales s " +
    					"where " +
    						"s.company_cd = ss.company_cd " +
    						"and s.sal_returned_office_cd = ss.office_cd " +
    						"and s.sal_returned_term_id = ss.term_id " +
    						"and s.sal_returned_resheet_no = ss.sales_no) " +
    			") " +
    		" LEFT OUTER JOIN hansoku_user hu ON  " +
    		"   hu.company_cd = ss.company_cd " +
    		"   AND hu.ha_user_id = ss.ha_user_id " +

    		"left outer join ha_user_dsp_order udo " +
    		"on (udo.company_cd = ss.company_cd and udo.office_cd = ss.office_cd and udo.ha_user_id = ss.ha_user_id) " +

			"  WHERE " +
			"    sct.delete_flag = false " +
			"  AND sctd.used_kbn = '1' " +
			"  AND sctd.used_office_cd IS NOT NULL " +
			"  AND sctd.company_cd = /*companyCd*/ " +
			"  AND sctd.used_office_cd = /*officeCd*/ " +
			"  AND sctd.used_term_id = /*termId*/ " +
			"  AND sctd.used_sales_no = /*salesNo*/ " +
			"  ORDER BY " +
			"    sctd.sales_course_tickets_no, sctd.sales_round_no, udo.dsp_order, ss.ha_user_id ")
	@Arguments( { "companyCd", "officeCd", "termId", "salesNo" })
	public List<SalesCourseTicketsDetailsDto> selectListUseTicketSalesStaff(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 顧客：全てのコースチケット履歴件数を取得する
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
			"SELECT (\r\n" +
			"	SELECT COUNT(1) cnt\r\n" +
			"	FROM sales_course_tickets sct\r\n" +
			"	WHERE sct.company_cd = /*companyCd*/\r\n" +
			"	and sct.kaiin_no = /*kaiinNo*/\r\n" +
			"	AND sct.delete_flag = false \r\n" +
			") + ( \r\n" +
			"	SELECT COUNT(1) cnt\r\n" +
			"	FROM sales sal\r\n" +
			"\r\n" +
			"	INNER JOIN sales_details sad \r\n" +
			"	ON sad.company_cd = /*companyCd*/\r\n" +
			"	AND sad.sad_ticket_kbn = '1'\r\n" + 			//販売時チケット（回数券）区分
			"	AND sal.company_cd=sad.company_cd \r\n" +
			"	AND sal.office_cd=sad.office_cd \r\n" +
			"	AND sal.sal_term_id=sad.sad_term_id \r\n" +
			"	AND sal.sales_no=sad.sales_no \r\n" +
			"\r\n" +
			"	WHERE sal.company_cd = /*companyCd*/\r\n" +
			"	AND sal.sal_kaiin_no = /*kaiinNo*/\r\n" +
			"	AND sal.minus_sales_flg = true\r\n" + 			//マイナス会計フラグ "
			")"
	)
	@Arguments( { "companyCd","kaiinNo" })
	public int selectUseTicketCount(Integer companyCd, String kaiinNo);

	/**
	 * コースチケット履歴明細を取得する
	 * @param companyCd
	 * @param kaiinNo
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
			"SELECT\r\n" +
			"*\r\n" +
			", coalesce(v.total_round, 0) - used_cnt as rest_cnt\r\n" +
			", coalesce(v.available_price, 0) - used_price as servicesRemainder\r\n" +
			"FROM (\r\n" +
			"SELECT 1 AS REC_KBN \r\n" + 	//購入
			"	, sct.company_cd \r\n" +
			"	, sct.office_cd \r\n" +
			"	, sct.term_id AS term_id \r\n" +
			"	, sct.sales_no \r\n" +
			"	, sct.sales_details_no as sales_details_no \r\n" +
			"	, sct.reg_user as reg_user \r\n" +
			"	, case when sct.reg_user = 'bSysUser' then 5 else sal.sales_tickets_kbn end sales_tickets_kbn \r\n" +
			"	, null as sales_round_no \r\n" +
			"	, sct.total_round as total_round \r\n" +
			"	, cde.used_cnt as used_cnt  \r\n" +
			"	, sct.goods_id as goods_id \r\n" +
			"	, sct.goods_name \r\n" +
			"	, null as working_mins \r\n" +
			"	, sct.sale_proceeds as available_price \r\n" +
			"	, sct.sale_proceeds as sale_proceeds \r\n" +
			"	, '1' as sad_ticket_kbn \r\n" +
			"	, sct.sales_course_tickets_no as salesCourseTicketsNo \r\n" +
			"	, sct.tickets_no_remarks as ticketsNoRemarks \r\n" +
			"	, null as change_company_cd \r\n" +
			"	, null as change_office_cd \r\n" +
			"	, null as change_term_id \r\n" +
			"	, null as change_sales_details_no \r\n" +
			"	, null as change_tickets_kbn \r\n" +
			"	, sct.change_company_cd as change_company_cd \r\n" +
			"	, sct.change_office_cd as change_office_cd \r\n" +
			"	, sct.change_term_id as change_term_id \r\n" +
			"	, sct.change_sales_details_no as change_sales_details_no \r\n" +
			"	, sct.change_sales_kbn as change_sales_kbn \r\n" +
			"	, sal.sal_returned_resheet_no as sal_returned_resheet_no \r\n" +
			"	, sal.sal_returned_open_date as sal_returned_open_date \r\n" +
			"	, sal.sal_returned_office_cd as sal_returned_office_cd \r\n" +
			"	, sal.sal_returned_term_id as sal_returned_term_id \r\n" +
			"	, sal.minus_sales_flg as minus_sales_flg \r\n" +
			"	, null as ctd_name \r\n" +
			"	, null as used_kbn \r\n" +
			"	, COALESCE(sct.actual_date, sct.reg_date, sal.sal_sales_date) as sal_sales_date \r\n" +
			"	, COALESCE(sal.sal_open_date, sct.reg_date) as open_date \r\n" +
			"	, o.of_name as of_name \r\n" +
			"	, 0 as cancel_price \r\n" +
			"	, 0 as minus_price \r\n" +
			"	, 0 as return_sa_price \r\n" +
			"	, chg.sad_goods_name as changeGoodsName \r\n" +
			"	, chg.sad_goods_price as change_sale_proceeds \r\n" +
			"	, 0 as used_available_price \r\n" +
			"	, sct.limit_date \r\n" +
			"	, cde.used_available_price as used_price \r\n" +
			"	,(SELECT ha_user_name FROM hansoku_user hus WHERE hus.company_cd=rr.company_cd AND hus.ha_user_id=rr.tantou_id) AS staffIncharge \r\n" +//ビューティーラッシュ add 2020/12/21
			"FROM sales_course_tickets sct \r\n" +
			"\r\n" +
			"LEFT JOIN sales sal \r\n" +
			"ON sal.company_cd = /*companyCd*/ \r\n" +
			"AND sct.company_cd = sal.company_cd \r\n" +
			"AND sct.sales_office_cd = sal.office_cd \r\n" +
			"AND sct.sales_term_id = sal.sal_term_id \r\n" +
			"AND sct.sales_no = sal.sales_no \r\n" +
			"\r\n" +
			"LEFT JOIN sales_details sad \r\n" +
			"ON sad.company_cd = /*companyCd*/ \r\n" +
			"AND sct.company_cd = sad.company_cd \r\n" +
			"AND sct.sales_office_cd  = sad.office_cd \r\n" +
			"AND sct.sales_term_id = sad.sad_term_id \r\n" +
			"AND sct.sales_no = sad.sales_no \r\n" +
			"AND sct.sales_details_no = sad.sales_details_no \r\n" +
			"\r\n" +
			"LEFT JOIN office o \r\n" +
			"ON o.company_cd = /*companyCd*/ \r\n" +
			"AND o.company_cd = sct.company_cd \r\n" +
			"AND o.office_cd = sct.office_cd \r\n" +
			"\r\n" +
			"LEFT JOIN (\r\n" +
			"	SELECT \r\n" +
			"		company_cd, office_cd, term_id, sales_course_tickets_no, \r\n" +
			"		count(CASE WHEN used_kbn = '1' THEN 1 ELSE NULL END) as used_cnt, \r\n" +
			"		sum (CASE WHEN used_kbn = '1' THEN sale_proceeds ELSE 0 END) as used_available_price \r\n" +
			"		,MIN(sales_course_tickets_details.used_date) as firstDigestionDate \r\n" +
			"	FROM sales_course_tickets_details \r\n" +
			"	WHERE company_cd = /*companyCd*/ \r\n" +
			"	GROUP BY company_cd, office_cd, term_id, sales_course_tickets_no\r\n" +
			") as cde \r\n" +
			"ON sct.company_cd = cde.company_cd \r\n" +
			"AND sct.office_cd = cde.office_cd \r\n" +
			"AND sct.term_id = cde.term_id \r\n" +
			"AND sct.sales_course_tickets_no = cde.sales_course_tickets_no\r\n" +
			"\r\n" +
			"LEFT JOIN sales_details chg \r\n" +
			"ON chg.company_cd = /*companyCd*/ \r\n" +
			"AND chg.change_company_cd = sad.company_cd \r\n" +
			"AND chg.change_office_cd = sad.office_cd \r\n" +
			"AND chg.change_term_id = sad.sad_term_id \r\n" +
			"AND chg.change_sales_details_no = sad.sales_details_no \r\n" +
			"\r\n" +
			"LEFT JOIN reservation rr  \r\n" +//ビューティーラッシュ add 2020/12/21 start
			"ON \r\n" +
			"sal.company_cd = rr.company_cd\r\n" +
			"AND sal.office_cd = rr.office_cd\r\n" +
			"AND sal.sales_no = rr.sales_no\r\n"+//ビューティーラッシュ add 2020/12/21 end
			"WHERE sct.company_cd = /*companyCd*/ \r\n" +
			"AND sct.office_cd = /*officeCd*/ \r\n" +
			"AND sct.term_id = /*termId*/ \r\n" +
			"AND sct.sales_course_tickets_no = /*salesCourseTicketsNo*/ \r\n" +
			"AND (sad.sad_ticket_kbn != '0' OR sad.sad_ticket_kbn IS NULL)\r\n" +
			"\r\n" +
			"UNION ALL \r\n" +
			"SELECT \r\n" +
			"	2 AS REC_KBN \r\n" + 	//消化
			"	, sct.company_cd \r\n" +
			"	, sct.office_cd \r\n" +
			"	, sct.term_id AS term_id \r\n" +
			"	, sct.sales_no \r\n" +
			"	, sct.sales_details_no as sales_details_no \r\n" +
			"	, sct.reg_user as reg_user \r\n" +
			"	, case when sct.reg_user = 'bSysUser' then 5 else sal.sales_tickets_kbn end sales_tickets_kbn \r\n" +
			"	, std.sales_round_no as sales_round_no \r\n" +
			"	, sct.total_round as total_round \r\n" +
			"	, cde.used_cnt as used_cnt \r\n" +
			"	, sct.goods_id as goods_id \r\n" +
			"	, sct.goods_name \r\n" +
			"	, null as working_mins \r\n" +
			"	, sct.sale_proceeds as available_price \r\n" +
			"	, sct.sale_proceeds as sale_proceeds \r\n" +
			"	, '1' as sad_ticket_kbn \r\n" +
			"	, sct.sales_course_tickets_no as salesCourseTicketsNo \r\n" +
			"	, sct.tickets_no_remarks as ticketsNoRemarks \r\n" +
			"	, sad.change_company_cd as change_company_cd \r\n" +
			"	, sad.change_office_cd as change_office_cd \r\n" +
			"	, sad.change_term_id as change_term_id \r\n" +
			"	, sad.change_sales_details_no as change_sales_details_no \r\n" +
			"	, sad.change_tickets_kbn as change_tickets_kbn \r\n" +
			"	, sct.change_company_cd as  change_company_cd \r\n" +
			"	, sct.change_office_cd as change_office_cd \r\n" +
			"	, sct.change_term_id as change_term_id \r\n" +
			"	, sct.change_sales_details_no as change_sales_details_no \r\n" +
			"	, sct.change_sales_kbn as change_sales_kbn \r\n" +
			"	, null as sal_returned_resheet_no \r\n" +
			"	, null as sal_returned_open_date \r\n" +
			"	, null as sal_returned_office_cd \r\n" +
			"	, null as sal_returned_term_id \r\n" +
			"	, null as minus_sales_flg \r\n" +
			"	, std.ctd_name as ctd_name \r\n" +
			"	, std.used_kbn as  used_kbn \r\n" +
			"	, COALESCE(std.actual_date, s_u.sal_sales_date, std.used_date) as sal_sales_date \r\n" +
			"	, COALESCE(std.used_date, sad.sad_open_date) as open_date \r\n" +
			"	, o.of_name as of_name \r\n" +
			"	, 0 as cancel_price \r\n" +
			"	, 0 as minus_price \r\n" +
			"	, 0 as return_sa_price \r\n" +
			"	, null as changeGoodsName \r\n" +
			"	, null as change_sale_proceeds \r\n" +
			"	, std.sale_proceeds as used_available_price \r\n" +
			"	, sct.limit_date \r\n" +
			"	, 0 as used_price \r\n" +
			"	,(SELECT ha_user_name FROM hansoku_user hus WHERE hus.company_cd=rr.company_cd AND hus.ha_user_id=rr.tantou_id) AS staffIncharge \r\n" +//ビューティーラッシュ add 2020/12/21
			"FROM sales_course_tickets sct \r\n" +
			"\r\n" +
			"INNER JOIN sales_course_tickets_details std \r\n" +
			"ON std.company_cd = /*companyCd*/ \r\n" +
			"AND std.used_kbn = '1' \r\n" +
			"AND sct.company_cd = std.company_cd \r\n" +
			"AND sct.office_cd = std.office_cd \r\n" +
			"AND sct.term_id = std.term_id \r\n" +
			"AND sct.sales_course_tickets_no = std.sales_course_tickets_no \r\n" +
			"\r\n" +
			"LEFT JOIN sales sal \r\n" +
			"ON sal.company_cd = /*companyCd*/ \r\n" +
			"AND sct.company_cd = sal.company_cd \r\n" +
			"AND sct.sales_office_cd = sal.office_cd \r\n" +
			"AND sct.sales_term_id = sal.sal_term_id \r\n" +
			"AND sct.sales_no = sal.sales_no\r\n" +
			"\r\n" +
			"LEFT JOIN sales_details sad \r\n" +
			"ON sad.company_cd = /*companyCd*/ \r\n" +
			"AND sct.company_cd = sad.company_cd \r\n" +
			"AND sct.sales_office_cd = sad.office_cd \r\n" +
			"AND sct.sales_term_id = sad.sad_term_id \r\n" +
			"AND sct.sales_no = sad.sales_no\r\n" +
			"AND sct.sales_details_no = sad.sales_details_no \r\n" +
			"\r\n" +
			"LEFT JOIN sales s_u \r\n" +
			"ON s_u.company_cd = /*companyCd*/ \r\n" +
			"AND s_u.office_cd = std.used_office_cd \r\n" +
			"AND s_u.sal_term_id = std.used_term_id \r\n" +
			"AND s_u.sales_no = std.used_sales_no \r\n" +
			"\r\n" +
			"LEFT JOIN office o \r\n" +
			"ON o.company_cd = /*companyCd*/ \r\n" +
			"AND o.company_cd = sct.company_cd \r\n" +
			"AND o.office_cd = std.used_office_cd \r\n" +
			"\r\n" +
			"LEFT JOIN (\r\n" +
			"	SELECT \r\n" +
			"		company_cd, office_cd, term_id, sales_course_tickets_no\r\n" +
			"		,count(case when used_kbn = '1' then 1 else null end) as used_cnt\r\n" +
			"		,sum (case when used_kbn = '1' then sale_proceeds else 0 end) as used_available_price \r\n" +
			"		,MIN(sales_course_tickets_details.used_date) as firstDigestionDate \r\n" +
			"	FROM sales_course_tickets_details \r\n" +
			"	WHERE company_cd = /*companyCd*/ \r\n" +
			"	GROUP BY company_cd, office_cd, term_id, sales_course_tickets_no\r\n" +
			") as cde \r\n" +
			"ON sct.company_cd = cde.company_cd \r\n" +
			"AND sct.office_cd = cde.office_cd \r\n" +
			"AND sct.term_id = cde.term_id \r\n" +
			"AND sct.sales_course_tickets_no = cde.sales_course_tickets_no\r\n" +
			"\r\n" +
			"LEFT JOIN reservation rr  \r\n" +//ビューティーラッシュ add 2020/12/21 start
			"ON \r\n" +
			"sal.company_cd = rr.company_cd\r\n" +
			"AND sal.office_cd = rr.office_cd\r\n" +
			"AND std.used_sales_no = rr.sales_no\r\n"+//ビューティーラッシュ add 2020/12/21 end
			"WHERE sct.company_cd = /*companyCd*/ \r\n" +
			"AND sct.office_cd = /*officeCd*/ \r\n" +
			"AND sct.term_id = /*termId*/ \r\n" +
			"AND sct.sales_course_tickets_no = /*salesCourseTicketsNo*/ \r\n" +
			"AND (sct.sales_cancel_tickets_kbn NOT IN (1, 2) OR sct.sales_cancel_tickets_kbn IS NULL)\r\n" + 	//(解約：1、返品：2)以外
			"\r\n" +
			"UNION ALL \r\n" +
			"SELECT \r\n" +
			"	3 AS REC_KBN \r\n" + 	//解約・返品
			"	, sal.company_cd \r\n" +
			"	, sal.office_cd \r\n" +
			"	, sal.sal_term_id AS term_id \r\n" +
			"	, sal.sales_no \r\n" +
			"	, sad.sales_details_no as sales_details_no \r\n" +
			"	, sct.reg_user as reg_user \r\n" +
			"	, case when sct.reg_user = 'bSysUser' then 5 else COALESCE(sa3.sales_tickets_kbn, 2) end sales_tickets_kbn \r\n" +
			"	, null as sales_round_no \r\n" +
			"	, coalesce(max.maxTotalRound, max2.max2TotalRound) as total_round \r\n" +
			"	, cde.used_cnt as used_cnt  \r\n" +
			"	, sad.sad_goods_id as goods_id \r\n" +
			"	, sad.sad_goods_name \r\n" +
			"	, null as working_mins \r\n" +
			"	, sad.sad_goods_price as available_price \r\n" +
			"	, sad.sad_sale_proceeds as sale_proceeds \r\n" +
			"	, sad.sad_ticket_kbn as sad_ticket_kbn \r\n" +
			"	, COALESCE(max.maxSalesCourseTicketsNo, max2.max2SalesCourseTicketsNo) as salesCourseTicketsNo \r\n" +
			"	, COALESCE(sct.tickets_no_remarks, tcid2.ticketsNoRemarks2) as ticketsNoRemarks \r\n" +
			"	, sad.change_company_cd as change_company_cd \r\n" +
			"	, sad.change_office_cd as change_office_cd \r\n" +
			"	, sad.change_term_id as change_term_id \r\n" +
			"	, sad.change_sales_details_no as change_sales_details_no \r\n" +
			"	, sad.change_tickets_kbn as change_tickets_kbn \r\n" +
			"	, sct.change_company_cd as  change_company_cd \r\n" +
			"	, sct.change_office_cd as change_office_cd \r\n" +
			"	, sct.change_term_id as change_term_id \r\n" +
			"	, sct.change_sales_details_no as change_sales_details_no \r\n" +
			"	, sct.change_sales_kbn as change_sales_kbn \r\n" +
			"	, sal.sal_returned_resheet_no as sal_returned_resheet_no \r\n" +
			"	, sal.sal_returned_open_date as sal_returned_open_date \r\n" +
			"	, sal.sal_returned_office_cd as sal_returned_office_cd \r\n" +
			"	, sal.sal_returned_term_id as sal_returned_term_id \r\n" +
			"	, sal.minus_sales_flg as minus_sales_flg \r\n" +
			"	, null as ctd_name \r\n" +
			"	, null as used_kbn \r\n" +
			"	, COALESCE(sa2.sal_sales_date, COALESCE(sa3.sal_sales_date, sct.reg_date)) as sal_sales_date \r\n" +
			"	, COALESCE(sa2.sal_open_date, COALESCE(sa3.sal_open_date, sct.reg_date)) as open_date \r\n" +
			"	, o.of_name as of_name \r\n" +
			"	, COALESCE(sa3.sal_sale_proceeds, 0) as cancel_price \r\n" +
			"	, 0 as minus_price \r\n" +
			"	, COALESCE(sa2.sal_sale_proceeds, 0) as return_sa_price \r\n" +
			"	, chg.sad_goods_name as changeGoodsName \r\n" +
			"	, chg.sad_goods_price as change_sale_proceeds \r\n" +
			"	, 0 as used_available_price \r\n" +
			"	, sct.limit_date \r\n" +
			"	, 0 as used_price \r\n" +
			"	,(SELECT ha_user_name FROM hansoku_user hus WHERE hus.company_cd=rr.company_cd AND hus.ha_user_id=rr.tantou_id) AS staffIncharge \r\n" +//ビューティーラッシュ add 2020/12/21
			"FROM sales sal \r\n" +
			"\r\n" +
			"INNER JOIN sales_details sad \r\n" +
			"ON sal.company_cd = /*companyCd*/ \r\n" +
			"AND sad.sad_ticket_kbn = '1'\r\n" + 				//販売時チケット（回数券）区分
			"AND sad.company_cd = sal.company_cd \r\n" +
			"AND sad.office_cd = sal.office_cd \r\n" +
			"AND sad.sad_term_id = sal.sal_term_id \r\n" +
			"AND sad.sales_no = sal.sales_no \r\n" +
			"\r\n" +
			"INNER JOIN sales_course_tickets sct \r\n" +
			"ON sct.company_cd = /*companyCd*/ \r\n" +
			"AND sct.office_cd = /*officeCd*/ \r\n" +
			"AND sct.term_id = /*termId*/ \r\n" +
			"AND sct.sales_course_tickets_no = /*salesCourseTicketsNo*/ \r\n" +
			"AND sct.company_cd = sad.company_cd \r\n" +
			"AND sct.office_cd = sad.office_cd \r\n" +
			"AND sct.term_id = sad.sad_term_id \r\n" +
			"AND sct.sales_no = sad.sales_no \r\n" +
			"AND sct.sales_details_no = sad.sales_details_no \r\n" +
			"\r\n" +
			"LEFT JOIN sales sa2 \r\n" +
			"ON sa2.company_cd = /*companyCd*/ \r\n" +
			"AND sa2.company_cd = sct.company_cd \r\n" +
			"AND sa2.sal_returned_office_cd = sct.sales_office_cd \r\n" +
			"AND sa2.sal_returned_term_id = sct.sales_term_id \r\n" +
			"AND sa2.sal_returned_resheet_no = sct.sales_no\r\n" +
			"\r\n" +
			"LEFT JOIN sales sa3 \r\n" +
			"ON sa3.company_cd = /*companyCd*/ \r\n" +
			"AND sa3.company_cd = sct.company_cd \r\n" +
			"AND sa3.office_cd = sct.cancel_office_cd \r\n" +
			"AND sa3.sal_term_id = sct.cancel_term_id \r\n" +
			"AND sa3.sales_no = sct.cancel_sales_no\r\n" +
			"\r\n" +
			"LEFT JOIN office o \r\n" +
			"ON o.company_cd = /*companyCd*/ \r\n" +
			"AND o.company_cd = sal.company_cd \r\n" +
			"AND o.office_cd = sal.office_cd\r\n" +
			"\r\n" +
			"LEFT JOIN sales_details chg \r\n" +
			"ON chg.company_cd = /*companyCd*/ \r\n" +
			"AND chg.company_cd = sad.change_company_cd \r\n" +
			"AND chg.office_cd = sad.change_office_cd \r\n" +
			"AND chg.sad_term_id = sad.change_term_id \r\n" +
			"AND chg.sales_details_no = sad.change_sales_details_no\r\n" +
			"\r\n" +
			"LEFT JOIN (\r\n" +
			"	SELECT \r\n" +
			"		company_cd, office_cd, term_id, sales_course_tickets_no, \r\n" +
			"		count(case when used_kbn = '1' then 1 else null end) as used_cnt, \r\n" +
			"		sum (case when used_kbn = '1' then sale_proceeds else 0 end) as used_available_price \r\n" +
			"		,MIN(sales_course_tickets_details.used_date) as firstDigestionDate \r\n" +
			"	FROM sales_course_tickets_details \r\n" +
			"	WHERE company_cd = /*companyCd*/ \r\n" +
			"	GROUP BY company_cd, office_cd, term_id, sales_course_tickets_no\r\n" +
			") as cde \r\n" +
			"ON sct.company_cd = cde.company_cd \r\n" +
			"AND sct.office_cd = cde.office_cd \r\n" +
			"AND sct.term_id = cde.term_id \r\n" +
			"AND sct.sales_course_tickets_no = cde.sales_course_tickets_no \r\n" +
			"\r\n" +
			"LEFT JOIN reservation rr  \r\n" + //ビューティーラッシュ add 2020/12/21 start
			"ON \r\n" +
			"sal.company_cd = rr.company_cd\r\n" +
			"AND sal.office_cd = rr.office_cd\r\n" +
			"AND sal.sales_no = rr.sales_no\r\n"+ //ビューティーラッシュ add 2020/12/21 end
			"LEFT JOIN (\r\n" +
			"	SELECT \r\n" +
			"		goods_name, cancel_office_cd, cancel_term_id, cancel_sales_no \r\n" +
			"		,MAX(sales_course_tickets_no) as maxSalesCourseTicketsNo \r\n" +
			"		,MAX(total_round) as maxTotalRound \r\n" +
			"	FROM sales_course_tickets \r\n" +
			"	WHERE company_cd = /*companyCd*/ \r\n" +
			"	GROUP BY goods_name, cancel_office_cd, cancel_term_id, cancel_sales_no\r\n" +
			") as max \r\n" +
			"ON max.cancel_office_cd = sad.office_cd \r\n" +
			"AND max.cancel_term_id = sad.sad_term_id \r\n" +
			"AND max.cancel_sales_no = sad.sales_no\r\n" +
			"\r\n" +
			"LEFT JOIN (\r\n" +
			"	SELECT \r\n" +
			"		goods_id, office_cd, term_id, sales_no \r\n" +
			"		,MAX(sales_course_tickets_no) as max2SalesCourseTicketsNo \r\n" +
			"		,MAX(total_round) as max2TotalRound \r\n" +
			"	FROM sales_course_tickets \r\n" +
			"	WHERE company_cd = /*companyCd*/ \r\n" +
			"	GROUP BY goods_id, office_cd, term_id, sales_no\r\n" +
			") as max2 \r\n" +
			"ON max2.goods_id = sad.sad_goods_id \r\n" +
			"AND max2.office_cd = sad.office_cd \r\n" +
			"AND max2.term_id = sad.sad_term_id \r\n" +
			"AND max2.sales_no = sal.sal_returned_resheet_no\r\n" +
			"\r\n" +
			"LEFT JOIN (\r\n" +
			"	SELECT \r\n" +
			"		goods_id, office_cd, term_id, sales_no \r\n" +
			"		,MIN(tickets_no_remarks) as ticketsNoRemarks2 \r\n" +
			"	FROM sales_course_tickets \r\n" +
			"	WHERE company_cd = /*companyCd*/ \r\n" +
			"	GROUP BY goods_id, office_cd, term_id, sales_no\r\n" +
			") as tcid2 \r\n" +
			"ON tcid2.goods_id = sad.sad_goods_id \r\n" +
			"AND tcid2.office_cd = sad.office_cd \r\n" +
			"AND tcid2.term_id = sad.sad_term_id \r\n" +
			"AND tcid2.sales_no = sal.sal_returned_resheet_no\r\n" +
			"\r\n" +
			"WHERE sal.company_cd = /*companyCd*/ \r\n" +
			"AND (sa3.sales_tickets_kbn = 1 OR sct.sales_cancel_tickets_kbn = 2)\r\n" +	//解約：1または返品：2
			"\r\n" +
			"UNION ALL \r\n" +
			"SELECT\r\n" +
			"	4 AS REC_KBN \r\n" +
			"	, sal.company_cd \r\n" +
			"	, sal.office_cd \r\n" +
			"	, sal.sal_term_id AS term_id \r\n" +
			"	, sal.sales_no \r\n" +
			"	, 0 as sales_details_no \r\n" +
			"	, null as reg_user \r\n" +
			"	, null as sales_tickets_kbn \r\n" +
			"	, 0 as sales_round_no \r\n" +
			"	, null as total_round \r\n" +
			"	, null as used_cnt \r\n" +
			"	, sad.sad_goods_id as goods_id \r\n" +
			"	, sad.sad_goods_name \r\n" +
			"	, null as working_mins \r\n" +
			"	, 0 as available_price \r\n" +
			"	, sad.sad_sale_proceeds as sale_proceeds \r\n" +
			"	, sad.sad_ticket_kbn as sad_ticket_kbn \r\n" +
			"	, case when sct.sales_course_tickets_no is null then sal.sales_no else 0 end as salesCourseTicketsNo \r\n" +
			"	, null as ticketsNoRemarks \r\n" +
			"	, sad.change_company_cd \r\n" +
			"	, sad.change_office_cd \r\n" +
			"	, sad.change_term_id \r\n" +
			"	, sad.change_sales_details_no \r\n" +
			"	, sad.change_tickets_kbn \r\n" +
			"	, null as change_company_cd \r\n" +
			"	, null as change_office_cd \r\n" +
			"	, null as change_term_id \r\n" +
			"	, null as change_sales_details_no \r\n" +
			"	, null as change_sales_kbn \r\n" +
			"	, sal.sal_returned_resheet_no \r\n" +
			"	, sal.sal_returned_open_date \r\n" +
			"	, sal.sal_returned_office_cd \r\n" +
			"	, sal.sal_returned_term_id \r\n" +
			"	, sal.minus_sales_flg \r\n" +
			"	, null as ctd_name \r\n" +
			"	, null as used_kbn \r\n" +
			"	, COALESCE(sal.reg_date, sal.sal_sales_date) as sal_sales_date \r\n" +
			"	, COALESCE(sal.sal_open_date, sct.reg_date) as open_date \r\n" +
			"	, o.of_name as of_name \r\n" +
			"	, 0 as cancel_price \r\n" +
			"	, COALESCE(sad.sad_sale_proceeds, 0) as minus_price \r\n" +
			"	, 0 as return_sa_price \r\n" +
			"	, null as changeGoodsName \r\n" +
			"	, null as change_sale_proceeds \r\n" +
			"	, 0 as used_available_price \r\n" +
			"	, sct.limit_date \r\n" +
			"	, 0 as used_price \r\n" +
			"	,(SELECT ha_user_name FROM hansoku_user hus WHERE hus.company_cd=rr.company_cd AND hus.ha_user_id=rr.tantou_id) AS staffIncharge \r\n" + //ビューティーラッシュ add 2020/12/21
			"FROM sales sal \r\n" +
			"\r\n" +
			"INNER JOIN sales_details sad \r\n" +
			"ON sad.company_cd = /*companyCd*/ \r\n" +
			"AND sad.sad_ticket_kbn = '1' \r\n" + 		//販売時チケット（回数券）区分
			"AND sal.company_cd=sad.company_cd \r\n" +
			"AND sal.office_cd=sad.office_cd \r\n" +
			"AND sal.sal_term_id=sad.sad_term_id \r\n" +
			"AND sal.sales_no=sad.sales_no \r\n" +
			"\r\n" +
			"LEFT JOIN office o \r\n" +
			"ON o.company_cd = /*companyCd*/ \r\n" +
			"AND o.company_cd = sal.company_cd\r\n" +
			"AND o.office_cd = sal.office_cd\r\n" +
			"\r\n" +
			"LEFT JOIN sales_course_tickets sct \r\n" +
			"ON sct.company_cd = /*companyCd*/ \r\n" +
			"AND sct.company_cd = sal.company_cd \r\n" +
			"AND sct.office_cd = sal.office_cd \r\n" +
			"AND sct.term_id = sal.sal_term_id \r\n" +
			"AND sct.sales_no = sal.sales_no \r\n" +
			"\r\n" +
			"LEFT JOIN reservation rr  \r\n" + //ビューティーラッシュ add 2020/12/21 start
			"ON \r\n" +
			"sal.company_cd = rr.company_cd\r\n" +
			"AND sal.office_cd = rr.office_cd\r\n" +
			"AND sal.sales_no = rr.sales_no\r\n"+ //ビューティーラッシュ add 2020/12/21 end
			"LEFT JOIN goods g \r\n" +
			"ON g.company_cd = /*companyCd*/ \r\n" +
			"AND g.company_cd = sad.company_cd \r\n" +
			"AND g.gds_goods_id = sad.sad_goods_id \r\n" +
			"\r\n" +
			"WHERE sal.company_cd = /*companyCd*/ \r\n" +
			"AND sal.office_cd = /*officeCd*/ \r\n" +
			"AND sal.sal_term_id = /*termId*/ \r\n" +
			"AND sal.sales_no = /*salesCourseTicketsNo*/ \r\n" +
			"AND sal.minus_sales_flg = true\r\n" +	//マイナス会計フラグ
			") v \r\n" +
			"ORDER BY sal_sales_date, rec_kbn \r\n"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "salesCourseTicketsNo" })
	public List<SalesCourseTicketsDetailsDto> selectHistory(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE sales_course_tickets_details tb1 " +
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



	/**
	 * 次回予約コース名を取得する
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
		" SELECT " +
		"     g1.gds_goods_name, " +
		"     ctd1.ctd_name " +
		" FROM " +
		"     sales_course_tickets_details sctd1 " +
		"     INNER JOIN( " +
		"             SELECT " +
		"                 company_cd " +
		"                 ,office_cd " +
		"                 ,term_id " +
		"                 ,sales_course_tickets_no " +
		"                 ,MAX(sales_round_no) AS sales_round_no " +
		"             FROM " +
		"                 sales_course_tickets_details " +
		"             WHERE " +
		"                 company_cd = /*companyCd*/ " +
		"             AND reserve_office_cd = /*officeCd*/ " +
		"             AND reserve_term_id = /*termId*/ " +
		"             AND reservation_cd = /*reservationCd*/ " +
		"             GROUP BY " +
		"                 company_cd " +
		"                 ,office_cd " +
		"                 ,term_id " +
		"                 ,sales_course_tickets_no " +
		"         ) sctd2 " +
		"     ON  sctd1.company_cd = sctd2.company_cd " +
		"     AND sctd1.office_cd = sctd2.office_cd " +
		"     AND sctd1.term_id = sctd2.term_id " +
		"     AND sctd1.sales_course_tickets_no = sctd2.sales_course_tickets_no " +
		"     AND sctd1.sales_round_no = sctd2.sales_round_no " +
		"     LEFT JOIN goods g1 " +
		"     ON  sctd1.company_cd = g1.company_cd " +
		"     AND sctd1.goods_id = g1.gds_goods_id " +
		"     LEFT JOIN course_tickets_details ctd1 " +
		"     ON  sctd1.company_cd = ctd1.company_cd " +
		"     AND sctd1.goods_id = ctd1.goods_id " +
		"     AND sctd1.sales_round_no = ctd1.round_no " +
		" WHERE " +
		"     sctd1.company_cd = /*companyCd*/ " +
		" AND sctd1.reserve_office_cd = /*officeCd*/ " +
		" AND sctd1.reserve_term_id = /*termId*/ " +
		" AND sctd1.reservation_cd = /*reservationCd*/ "
	)
	@Arguments( { "companyCd","officeCd","termId","reservationCd" })
	public Map<String, String> selectNextCourse(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * 利用したチケットを取得
	 *
	 * @param companyCd
	 * @param userId
	 * @return
	 */
	@Sql(
		" SELECT " +
		"      sct1.company_cd " +
		"     ,gg.goods_group " +
		"     ,gg.goods_group_name " +
		"     ,gg.dsp_order " +
		"     ,ct1.goods_id " +
		"     ,g1.gds_goods_name as goods_name" +
		"     ,g1.gds_goods_image as goods_image" +
		"     ,sct1.total_round " +
		"     ,sct1.limit_date " +
		"     ,sct1.sales_course_tickets_no " +
		"     ,sctd1.sales_round_no " +
		"     ,sctd1.ctd_name " +
		"     ,sctd1.round_banner " +
		"     ,sctd1.used_kbn " +
		"     ,sctd1.used_date " +
		" FROM " +
		"     sales_course_tickets sct1 " +
		"     INNER JOIN course_tickets ct1 " +
		"     ON  sct1.company_cd = ct1.company_cd " +
		"     AND sct1.goods_id = ct1.goods_id " +
		"     INNER JOIN sales_course_tickets_details sctd1 " +
		"     ON  sct1.company_cd = sctd1.company_cd " +
		"     AND sct1.office_cd = sctd1.office_cd " +
		"     AND sct1.term_id = sctd1.term_id " +
		"     AND sct1.sales_course_tickets_no = sctd1.sales_course_tickets_no " +
		"     LEFT JOIN goods g1 " +
		"     ON  sct1.company_cd = g1.company_cd " +
		"     AND sct1.goods_id = g1.gds_goods_id " +
		"     LEFT JOIN goods_group gg " +
		"     ON  g1.company_cd = gg.company_cd " +
		"     AND g1.gds_goods_group = gg.goods_group " +
		" WHERE " +
		"     sct1.company_cd = /*companyCd*/ " +
		" AND sct1.kaiin_no = /*kaiinNo*/ " +
		" /*IF null != ticketsId*/ AND sct1.sales_course_tickets_no = /*ticketsId*/ /*END*/ " +
		" ORDER BY gg.dsp_order, gg.goods_group, g1.gds_goods_name_kana, ct1.goods_id, sct1.sales_course_tickets_no, sctd1.sales_round_no"
		)
	@Arguments( { "companyCd", "ticketsId", "kaiinNo"})
	public List<SalesCourseTicketsDetailsDto> selectCourseTicketsList(Integer companyCd, Integer ticketsId, String kaiinNo);


	/**
	 * 販売済コースチケットを取得
	 *
	 * @param companyCd
	 * @return
	 */
	@Sql(
		" SELECT " +
		"     * " +
		" FROM " +
		"     kokyaku k1 " +
		"     INNER JOIN sales_course_tickets sct1 " +
		"     ON  k1.company_cd = sct1.company_cd " +
		"     AND k1.kya_kaiin_no = sct1.kaiin_no " +
		"     INNER JOIN sales_course_tickets_details sctd1 " +
		"     ON  sct1.company_cd = sctd1.company_cd " +
		"     AND sct1.office_cd = sctd1.office_cd " +
		"     AND sct1.term_id = sctd1.term_id " +
		"     AND sct1.sales_course_tickets_no = sctd1.sales_course_tickets_no " +
		" WHERE " +
		"     k1.company_cd = /*companyCd*/ " +
		" AND k1.kokyaku_cd = /*kokyakuCd*/ " +
		" AND sct1.company_cd = /*companyCd*/ " +
		" AND sct1.sales_course_tickets_no = /*salesCourseTicketsNo*/ " +
		" AND sctd1.company_cd = /*companyCd*/ " +
		" AND sctd1.sales_course_tickets_no = /*salesCourseTicketsNo*/ " +
		" AND sctd1.sales_round_no = /*salesRoundNo*/ " +
		" ORDER BY " +
		"     sctd1.company_cd " +
		"     ,sctd1.office_cd " +
		"     ,sctd1.term_id " +
		"     ,sctd1.sales_course_tickets_no "
		)
	@Arguments( { "companyCd", "salesCourseTicketsNo", "salesRoundNo", "kokyakuCd" })
	public List<SalesCourseTicketsDetailsDto> selectSalesCourseTicketsDetails(Integer companyCd, Integer salesCourseTicketsNo, Integer salesRoundNo, Integer kokyakuCd);

	/**
	 * キャンセル待ち予約時に利用登録した販売済みコースチケット明細を取得
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param salesCourseTicketsNo 販売済みコースチケット番号
	 * @param salesRoundNo 回目
	 * @return
	 */
	@Sql( " SELECT d.*"
		+   " FROM sales_course_tickets_details d"
		+  " INNER JOIN sales_course_tickets t"
		+  " USING (company_cd, office_cd, term_id, sales_course_tickets_no)"
		+  " WHERE t.company_cd = /*companyCd*/"
		+    " AND t.kaiin_no = /*kaiinNo*/"
		+    " AND t.sales_course_tickets_no = /*salesCourseTicketsNo*/"
		+    " AND d.sales_round_no = /*salesRoundNo*/"
		)
	@Arguments({"companyCd", "kaiinNo", "salesCourseTicketsNo", "salesRoundNo"})
	public SalesCourseTicketsDetailsDto selectSalesCourseTicketsDetailsRoundOnce(Integer companyCd, String kaiinNo, Integer salesCourseTicketsNo, Integer salesRoundNo);

	/**
	 * sales_course_ticketsに紐付く未使用レコードをすべて取得(LMアプリ用に予約済み、使用済みも取ってくる)
	 *
	 * @param companyCd
	 * @return
	 */
	@Sql(
        "select " +
        "std.*, sct.goods_name, sct.goods_group, " +
        "oop.of_name as used_office_name " +
        "from " +
        "sales_course_tickets_details std " +

		"inner join sales_course_tickets sct on (std.company_cd = sct.company_cd and std.office_cd = sct.office_cd and std.term_id = sct.term_id and std.sales_course_tickets_no = sct.sales_course_tickets_no) " +

        "left outer join office_of_period oop on " +
        "(oop.office_cd = std.used_office_cd " +
        "and to_char(oop.op_start_date, 'yyyymmdd') <= to_char(std.upd_date, 'yyyymmdd') and to_char(oop.op_end_date, 'yyyymmdd') > to_char(std.upd_date, 'yyyymmdd')) " +
        "where " +
        "std.company_cd = /*companyCd*/ " +
        "and std.office_cd = /*officeCd*/ " +
        "and std.term_id = /*termId*/ " +
        "and std.sales_course_tickets_no = /*salesCourseTicketsNo*/ " +
        "order by std.sales_round_no"

		)
	@Arguments( { "companyCd", "officeCd", "termId", "salesCourseTicketsNo" })
	public List<SalesCourseTicketsDetailsDto> selectBySalesCourseTicketsNoNotUseApp(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo);
}
