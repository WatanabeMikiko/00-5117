/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesGoodsProcessChargeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=SalesGoodsProcessChargeDto.class)
public interface SalesGoodsProcessChargeDao {

	/**
	 * @param salesGoodsProcessChargeDto
	 * @return
	 */
	public int insert(SalesGoodsProcessChargeDto salesGoodsProcessChargeDto);

	/**
	 * @param salesGoodsProcessChargeDto
	 * @return
	 */
	public int update(SalesGoodsProcessChargeDto salesGoodsProcessChargeDto);

	/**
	 * @param salesGoodsProcessChargeDto
	 * @return
	 */
	public int delete(SalesGoodsProcessChargeDto salesGoodsProcessChargeDto);

	/**
	 * 工程IDから取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(
		"select * from sales_goods_process_charge where " +
		"company_cd = /*companyCd*/ " +
		"and office_cd = /*officeCd*/ " +
		"and term_id = /*termId*/ " +
		"and sales_no = /*salesNo*/ " +
		"and sales_details_no = /*salesDetailsNo*/ " +
		"and goods_id = /*goodsId*/ " +
		"and process_id = /*processId*/ " +
		"and rpc_delete_flg != true " +
		"order by sales_goods_process_charge_no"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "salesNo", "salesDetailsNo", "goodsId", "processId" })
	public List<SalesGoodsProcessChargeDto> selectByProcessId(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo, String goodsId, Integer processId);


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
        "gp.*, sd.reservation_sales_goods_price  " +
        "from sales_goods_process_charge gp " +
        "inner join sales_details sd on (gp.company_cd = sd.company_cd and gp.sales_no = sd.sales_no and gp.sales_details_no = sd.sales_details_no and gp.office_cd = sd.office_cd and gp.term_id = sd.sad_term_id) " +
        "where " +
        "gp.company_cd = /*companyCd*/ " +
        "and gp.office_cd = /*officeCd*/ " +
        "and gp.term_id = /*termId*/ " +
        "and gp.sales_no = /*salesNo*/ " +
        "and gp.sales_details_no = /*salesDetailsNo*/ " +
        "and gp.rpc_delete_flg != true " +
        "order by gp.rpc_master_disp_order, gp.sales_goods_process_charge_no"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "salesNo", "salesDetailsNo" })
	public List<SalesGoodsProcessChargeDto> selectBySalesDetailsNo(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo);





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
    	"sales_goods_process_charge gp " +
    	"inner join " +
    	"(select company_cd, office_cd, term_id, sales_no, sales_details_no, ha_user_id " +
    	"from sales_staff " +
    	"where " +
    	"company_cd = /*companyCd*/ " +
    	"and office_cd = /*officeCd*/ " +
    	"and term_id = /*termId*/ " +
    	"and sales_no = /*salesNo*/ " +
    	"and sales_details_no = /*salesDetailsNo*/ " +
    	"order by allotment_rate desc limit 1) as las " +
    	"on (gp.company_cd = las.company_cd and gp.office_cd = las.office_cd and gp.term_id = las.term_id and gp.sales_no = las.sales_no and gp.sales_details_no = las.sales_details_no and gp.ha_user_id = las.ha_user_id) " +
    	"where " +
    	"gp.company_cd = /*companyCd*/ " +
    	"and gp.office_cd = /*officeCd*/ " +
    	"and gp.term_id = /*termId*/ " +
    	"and gp.sales_no = /*salesNo*/ " +
    	"and gp.sales_details_no = /*salesDetailsNo*/ " +
    	"and gp.rpc_delete_flg != true " +
    	"order by gp.rpc_sale_proceeds desc limit 1"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "salesNo", "salesDetailsNo" })
	public SalesGoodsProcessChargeDto selectLargeSalesGoodsProcessChargeDto(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo);



}
