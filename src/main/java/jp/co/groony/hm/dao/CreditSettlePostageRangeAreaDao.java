/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CreditSettlePostageAreaDto;
import jp.co.groony.hm.dto.CreditSettlePostageRangeAreaDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=CreditSettlePostageRangeAreaDto.class)
public interface CreditSettlePostageRangeAreaDao {

	/**
	 * @return
	 */
	public CreditSettlePostageRangeAreaDto[] selectAll();

	/**
	 * @param creditSettlePostageRangeAreaDto
	 * @return
	 */
	public int insert(
			CreditSettlePostageRangeAreaDto creditSettlePostageRangeAreaDto);

	/**
	 * @param creditSettlePostageRangeAreaDto
	 * @return
	 */
	public int update(
			CreditSettlePostageRangeAreaDto creditSettlePostageRangeAreaDto);

	/**
	 * @param creditSettlePostageRangeAreaDto
	 * @return
	 */
	public int delete(
			CreditSettlePostageRangeAreaDto creditSettlePostageRangeAreaDto);

	/**
	 * 商品合計金額ごとの都道府県別送料
	 * CreditSettlePostageAreaDtoとして返す
	 *
	 * @return
	 */
	@Sql(
		"select " +
		"company_cd, " +
		"cspra_postage_cd as cspa_postage_cd, " +
		"cspra_add_cd as cspa_add_cd, " +
		"cspra_postage as cspa_postage, " +
		"item_name as cspa_add_name, " +
		"local_area_cd as cspa_local_area_cd, " +
		"local_area_name as cspa_local_area_name " +
		"from credit_settle_postage_range_area aspa " +
		"inner join hanyou_mast hm " +
		"on (hm.hanyou_cd = '0000000001' and aspa.cspra_add_cd = hm.item_cd) " +
		"inner join local_area_view la " +
		"on (aspa.cspra_add_cd = la.item_cd) " +
		"where aspa.company_cd = /*companyCd*/ and aspa.cspra_postage_cd = /*cspraPostageCd*/ and aspa.cspra_from_money = /*cspraFromMoney*/ " +
        "order by la.local_area_cd, hm.dsp_order"
			)
	@Arguments({ "companyCd", "cspraPostageCd", "cspraFromMoney" })
	public List<CreditSettlePostageAreaDto> selectByCspraFromMoneyAsCreditSettlePostageAreaDto(Integer companyCd, Integer cspraPostageCd, Integer cspraFromMoney);

	/**
	 * 料金の取得
	 *
	 * @param companyCd
	 * @param cspraPostageCd
	 * @param cspraFromMoney
	 * @param cspraAddCd
	 * @return
	 */
	@Sql(
		"select cspra_postage from credit_settle_postage_range_area " +
		"where company_cd = /*companyCd*/ and cspra_postage_cd = /*cspraPostageCd*/ and cspra_from_money = /*cspraFromMoney*/ and cspra_add_cd = /*cspraAddCd*/"
			)
	@Arguments({ "companyCd", "cspraPostageCd", "cspraFromMoney", "cspraAddCd" })
	public Integer selectPostageById(Integer companyCd, Integer cspraPostageCd, Integer cspraFromMoney, String cspraAddCd);

}
