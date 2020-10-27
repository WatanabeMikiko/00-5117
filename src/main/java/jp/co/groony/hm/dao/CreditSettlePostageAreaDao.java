/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CreditSettlePostageAreaDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=CreditSettlePostageAreaDto.class)
public interface CreditSettlePostageAreaDao {

	/**
	 * @return
	 */
	public CreditSettlePostageAreaDto[] selectAll();

	/**
	 * @param creditSettlePostageAreaDto
	 * @return
	 */
	public int insert(CreditSettlePostageAreaDto creditSettlePostageAreaDto);

	/**
	 * @param creditSettlePostageAreaDto
	 * @return
	 */
	public int update(CreditSettlePostageAreaDto creditSettlePostageAreaDto);

	/**
	 * @param creditSettlePostageAreaDto
	 * @return
	 */
	public int delete(CreditSettlePostageAreaDto creditSettlePostageAreaDto);

	/**
	 * 空の都道府県リスト
	 * @return
	 */
	@Sql(
        "select " +
        "hm.item_cd as cspa_add_cd, " +
        "hm.item_name as cspa_add_name, " +
        "la.local_area_cd as cspa_local_area_cd, " +
        "la.local_area_name as cspa_local_area_name " +
        "from hanyou_mast hm " +
        "inner join local_area_view la " +
        "on (hm.item_cd = la.item_cd) " +
        "where hm.hanyou_cd = '0000000001' " +
        "order by la.local_area_cd, hm.dsp_order"
			)
	public List<CreditSettlePostageAreaDto> selectEmptyList();

	/**
	 * 都道府県別送料
	 * @return
	 */
	@Sql(
		"select cspa_postage from credit_settle_postage_area where company_cd = /*companyCd*/ and cspa_postage_cd = /*cspaPostageCd*/ and cspa_add_cd = /*cspaAddCd*/"
			)
	@Arguments({ "companyCd", "cspaPostageCd", "cspaAddCd" })
	public Integer selectCspaPostageByAddCd(Integer companyCd, Integer cspaPostageCd, String cspaAddCd);

	/**
	 * 送料コードによる取得
	 * @return
	 */
	@Sql(
            "select aspa.*, " +
            "item_name as cspa_add_name, " +
            "la.local_area_cd as cspa_local_area_cd, " +
            "la.local_area_name as cspa_local_area_name " +
            "from " +
            "credit_settle_postage_area aspa " +
            "inner join hanyou_mast hm " +
            "on (hm.hanyou_cd = '0000000001' and aspa.cspa_add_cd = hm.item_cd)" +
            "inner join local_area_view la " +
            "on (aspa.cspa_add_cd = la.item_cd) " +
            "where aspa.company_cd = /*companyCd*/ " +
            "and aspa.cspa_postage_cd = /*cspaPostageCd*/ " +
            "order by la.local_area_cd, hm.dsp_order"
			)
	@Arguments({ "companyCd", "cspaPostageCd" })
	public List<CreditSettlePostageAreaDto> selectCspaPostageByPostageCd(Integer companyCd, Integer cspaPostageCd);

	/**
	 * 送料コードによる削除
	 * @return
	 */
	@Sql(
            "delete from credit_settle_postage_area where company_cd = /*companyCd*/ and cspa_postage_cd = /*cspaPostageCd*/"
			)
	@Arguments({ "companyCd", "cspaPostageCd" })
	public void deleteCspaPostageByPostageCd(Integer companyCd, Integer cspaPostageCd);

}
