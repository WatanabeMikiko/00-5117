/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ApproachGoodsDto;
import jp.co.groony.hm.dto.GoodsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * アプローチ商品DAO
 * 
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ApproachGoodsDto.class)
public interface ApproachGoodsDao {

	/**
	 * @return
	 */
	public ApproachGoodsDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param approachGoodsNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "approach_goods_no" })
	public ApproachGoodsDto selectById(Integer companyCd, Integer officeCd,
			Integer approachGoodsNo);

	/**
	 * 店舗グループNOを条件にオフィスコードのみの商品明細を取得
	 * @param tenpoGroupNo	店舗グループNO
	 * @return アプローチ商品DTO（配列）
	 */
	@Sql(
		"SELECT " +
			"o.company_cd, " +
			"tgm.office_cd, " +
			"o.of_name, " +
			"o.of_use_pos_term, " +
			"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
		"FROM " +
			"tenpo_group_mapping tgm " +
		"INNER JOIN " +
			"office o " +
		"ON " +
			"tgm.office_cd = o.office_cd " +
		"/*IF sellGoodsId!=null*/" +
		"INNER JOIN goods_details gd ON gd.company_cd = tgm.company_cd AND gd.office_cd = tgm.office_cd AND gd.gdd_goods_id = /*sellGoodsId*/ " +
		"/*END*/" +
		"WHERE " +
			"tenpo_group_no = /*tenpoGroupNo*/ " +
		"order by o.of_sort_no, o.office_cd"
			)
	@Arguments( {"tenpoGroupNo", "sellGoodsId"})
	public List<ApproachGoodsDto> selectByTenpoGroupNo(Integer tenpoGroupNo, String sellGoodsId);

	/**
	 * 店舗グループNOを条件にオフィスコードのみの商品明細を取得
	 * @param companyCd	会社コード
	 * @param officeCd	店舗コード
	 * @param sellGoodsId	アプローチ商品を登録した商品ID
	 * @return 商品DTO（配列）
	 */
	@Sql(
		"select " +
    	"apg.company_cd, " +
    	"apg.approach_goods_id as gds_goods_id, " +
    	"god.tenpo_group_no, " +
    	"god.gds_goods_group, " +
    	"god.gds_goods_name " +
		"from approach_goods apg " +
		"inner join goods god on (apg.company_cd = god.company_cd and apg.approach_goods_id = god.gds_goods_id) " +
		"where " +
		"apg.company_cd = /*companyCd*/ " +
		"and apg.office_cd = /*officeCd*/ " +
		"and apg.sell_goods_id = /*sellGoodsId*/ " +
		"order by apg.approach_goods_no"

			)
	@Arguments( {"companyCd", "officeCd", "sellGoodsId"})
	public List<GoodsDto> selectByOfficeCdAndSellGoodsId(Integer companyCd, Integer officeCd, String sellGoodsId);

	/**
	 * @param approachGoodsDto
	 * @return
	 */
	@NoPersistentProperty("approachGoodsNo")
	public int insert(ApproachGoodsDto approachGoodsDto);

	/**
	 * @param approachGoodsDto
	 * @return
	 */
	public int update(ApproachGoodsDto approachGoodsDto);

	/**
	 * @param approachGoodsDto
	 * @return
	 */
	public int delete(ApproachGoodsDto approachGoodsDto);

	/**
	 *  更新処理前用のDELETE文
	 */
	@Sql(
		" DELETE FROM approach_goods" +
		" WHERE company_cd = /*companyCd*/" +
		" AND sell_goods_id = /*sellGoodsId*/")
	@Arguments({ "companyCd", "sellGoodsId" })
	public int deleteBySellGoodsId(Integer companyCd, String sellGoodsId);

}
