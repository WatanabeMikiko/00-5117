/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.SalesCourseTicketProcessChargeDto;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=SalesCourseTicketProcessChargeDto.class)
public interface SalesCourseTicketProcessChargeDao {

	/**
	 * 売上番号から取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Sql(
        "select " +
        "sctpc.*, sctd.available_price  " +
        "from sales_course_ticket_process_charge sctpc " +
        "inner join sales_course_tickets_details sctd on (sctpc.company_cd = sctd.company_cd and sctpc.office_cd = sctd.office_cd and sctpc.term_id = sctd.term_id and sctpc.sales_course_tickets_no = sctd.sales_course_tickets_no and sctpc.sales_round_no = sctd.sales_round_no) " +
        "where " +
        "sctpc.company_cd = /*companyCd*/ " +
        "and sctpc.office_cd = /*officeCd*/ " +
        "and sctpc.term_id = /*termId*/ " +
        "and sctpc.sales_no = /*salesNo*/ " +
        "and sctpc.sales_course_tickets_no = /*salesCourseTicketsNo*/ " +
        "and sctpc.sales_round_no = /*salesRoundNo*/ " +
        "and sctpc.rpc_delete_flg != true " +
        "order by sctpc.rpc_master_disp_order, sctpc.sales_course_ticket_process_charge_no"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "salesNo", "salesCourseTicketsNo", "salesRoundNo" })
	public List<SalesCourseTicketProcessChargeDto> selectBySalesCourseTicketDetailsNo(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesCourseTicketsNo, Integer salesRoundNo);

	/**
	 * sales_staffで最大の分配率のスタッフで、そのスタッフが担当した工程の中での最大の分配率が設定されている工程
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Sql(
    	"select * " +
    	"from " +
    	"sales_course_ticket_process_charge sctpc " +
    	"inner join " +
    	"(select company_cd, office_cd, term_id, sales_no, sales_course_tickets_no, sales_round_no, ha_user_id " +
    	"from sales_staff " +
    	"where " +
    	"company_cd = /*companyCd*/ " +
    	"and office_cd = /*officeCd*/ " +
    	"and term_id = /*termId*/ " +
    	"and sales_no = /*salesNo*/ " +
    	"and sales_course_tickets_no = /*salesCourseTicketsNo*/ " +
    	"and sales_round_no = /*salesRoundNo*/ " +
    	"order by allotment_rate desc limit 1) as las " +
    	"on (sctpc.company_cd = las.company_cd and sctpc.office_cd = las.office_cd and sctpc.term_id = las.term_id and sctpc.sales_no = las.sales_no and sctpc.sales_course_tickets_no = las.sales_course_tickets_no and sctpc.sales_round_no = las.sales_round_no and sctpc.ha_user_id = las.ha_user_id) " +
    	"where " +
    	"sctpc.company_cd = /*companyCd*/ " +
    	"and sctpc.office_cd = /*officeCd*/ " +
    	"and sctpc.term_id = /*termId*/ " +
    	"and sctpc.sales_no = /*salesNo*/ " +
    	"and sctpc.sales_course_tickets_no = /*salesCourseTicketsNo*/ " +
    	"and sctpc.sales_round_no = /*salesRoundNo*/ " +
    	"and sctpc.rpc_delete_flg != true " +
    	"order by sctpc.rpc_sale_proceeds desc limit 1"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "salesNo", "salesCourseTicketsNo", "salesRoundNo" })
	public SalesCourseTicketProcessChargeDto selectLargeSalesCourseTicketProcessChargeDto(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesCourseTicketsNo, Integer salesRoundNo);

}
