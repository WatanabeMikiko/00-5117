/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.GoodsWorkLinkDto;

/**
 * 業務商品紐付DAO
 * @author kakuta
 *
 */
@S2Dao(bean=GoodsWorkLinkDto.class)
public interface GoodsWorkLinkDao {

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	public GoodsWorkLinkDto[] selectAll();

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param goodsId
	 * @param officeCd
	 * @param goodsWorkId
	 * @return
	 */
	@Sql(
		"SELECT * " +
		"FROM goods_work_link " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND goods_id = /*goodsId*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND goods_work_id = /*goodsWorkId*/ "
			)
	@Arguments({ "companyCd", "goodsId", "officeCd", "goodsWorkId" })
	public GoodsWorkLinkDto selectById(Integer companyCd, String goodsId, Integer officeCd, String goodsWorkId);

	/**
	 * @author kakuta
	 *
	 * @param goodsWorkLinkDto
	 * @return
	 */
	public int insert(GoodsWorkLinkDto goodsWorkLinkDto);

	/**
	 * @author kakuta
	 *
	 * @param goodsWorkLinkDto
	 * @return
	 */
	public int update(GoodsWorkLinkDto goodsWorkLinkDto);

	/**
	 * @author kakuta
	 *
	 * @param goodsWorkLinkDto
	 * @return
	 */
	public int delete(GoodsWorkLinkDto goodsWorkLinkDto);

	/**
	 * 店舗グループNOを条件にオフィスコードのみの商品明細を取得
	 * @param tenpoGroupNo	店舗グループNO
	 * @return 業務商品DTO（配列）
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
		"INNER JOIN goods_details gd ON gd.company_cd = tgm.company_cd AND gd.office_cd = tgm.office_cd AND gd.gdd_goods_id = /*goodsWorkId*/ " +
		"/*END*/" +
		"WHERE " +
			"tenpo_group_no = /*tenpoGroupNo*/ " +
		"order by o.of_sort_no, o.office_cd"
			)
	@Arguments( {"tenpoGroupNo", "goodsId"})
	public List<GoodsWorkLinkDto> selectWorkLinkByTenpoGroupNo(Integer tenpoGroupNo, String goodsId);

	/**
	 * 店舗グループNOを条件にオフィスコードのみの商品明細を取得
	 * @param companyCd	会社コード
	 * @param officeCd	店舗コード
	 * @param goodsId	業務商品を登録した商品ID
	 * @return 商品DTO（配列）
	 */
	@Sql(
			"select " +
			"	gwl.company_cd, " +
			"	gwl.goods_id as gds_goods_id, " +
			"	g.tenpo_group_no, " +
			"	g.gds_goods_group, " +
			"	g.gds_goods_name, " +
			"	gw.gw_goods_work_name, " +
			"	gwl.goods_work_id " +
			"from goods_work_link gwl " +
			"inner join goods g on (gwl.company_cd = g.company_cd and gwl.goods_id = g.gds_goods_id) " +
			"inner join goods_work gw on (gwl.company_cd = gw.company_cd and gwl.goods_work_id = gw.gw_goods_work_id) " +
			"where " +
			"	gwl.company_cd = /*companyCd*/ " +
			"	and gwl.office_cd = /*officeCd*/ " +
			"	and gwl.goods_id = /*goodsId*/ "

			)
	@Arguments( {"companyCd", "officeCd", "goodsId"})
	public List<GoodsWorkDto> selectByOfficeCdAndGoodsId(Integer companyCd, Integer officeCd, String goodsId);

	/**
	 *  更新処理前用のDELETE文
	 */
	@Sql(
		" DELETE FROM goods_work_link" +
		" WHERE company_cd = /*companyCd*/" +
		" AND goods_id = /*goodsId*/")
	@Arguments({ "companyCd", "goodsId" })
	public int deleteByGoodsWorkId(Integer companyCd, String goodsId);
}
