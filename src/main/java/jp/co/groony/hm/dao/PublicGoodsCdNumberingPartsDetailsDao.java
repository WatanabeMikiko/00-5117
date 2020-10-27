package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PublicGoodsCdNumberingPartsDetailsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 公開商品コード発番部品明細DAO
 * @author shirokawa
 */
@S2Dao(bean=PublicGoodsCdNumberingPartsDetailsDto.class)
public interface PublicGoodsCdNumberingPartsDetailsDao {

	/**
	 * @return
	 */
	public PublicGoodsCdNumberingPartsDetailsDto[] selectAll();

	/**
	 * @param companyCd
	 * @param pgnpdPartsCd
	 * @param goodsGroup
	 * @return
	 */
	@Arguments({ "company_cd", "pgnpd_parts_cd", "goods_group" })
	public PublicGoodsCdNumberingPartsDetailsDto selectById(Integer companyCd,
			Integer pgnpdPartsCd, String goodsGroup);

	/**
	 * 部品コードから取得
	 * @param companyCd
	 * @param pgnpdPartsCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"pgnpd.*, " +
				"CASE WHEN NOT pgnpd.pgnpd_goods_group_work_flg THEN " +
					"gg.goods_group_name " +
				"ELSE " +
					"ggw.goods_group_work_name " +
				"END AS goods_group_name " +
			"FROM " +
				"public_goods_cd_numbering_parts_details pgnpd " +
			"LEFT JOIN " +
				"goods_group gg " +
			"ON " +
				"gg.company_cd = /*companyCd*/ " +
				"AND gg.goods_group =  pgnpd.goods_group " +
				"AND NOT pgnpd.pgnpd_goods_group_work_flg " +
			"LEFT JOIN " +
				"goods_group_work ggw " +
			"ON " +
				"ggw.company_cd = /*companyCd*/ " +
				"AND ggw.goods_group_work =  pgnpd.goods_group " +
				"AND pgnpd.pgnpd_goods_group_work_flg " +
			"WHERE " +
				"pgnpd.company_cd = /*companyCd*/ " +
				"AND pgnpd.pgnpd_parts_cd = /*pgnpdPartsCd*/ " +
			"ORDER BY " +
				"pgnpd.pgnpd_goods_group_work_flg, gg.dsp_order, ggw.dsp_order, pgnpd.goods_group ")
	@Arguments({ "companyCd", "pgnpdPartsCd" })
	public List<PublicGoodsCdNumberingPartsDetailsDto> selectByPgnpdPartsCd(Integer companyCd, Integer pgnpdPartsCd);
	
	/**
	 * 部品コードから足りない商品グループを取得する
	 * @param companyCd
	 * @param pgnpdPartsCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"gg.goods_group " +
			"FROM " +
				"goods_group gg " +
			"WHERE " +
				"gg.company_cd = /*companyCd*/ " +
				"AND NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"public_goods_cd_numbering_parts_details pgnpd " +
					"WHERE " +
						"pgnpd.company_cd = /*companyCd*/ " +
						"AND pgnpd.pgnpd_parts_cd = /*pgnpdPartsCd*/ " +
						"AND pgnpd.goods_group = gg.goods_group " +
						"AND NOT pgnpd_goods_group_work_flg " +
				") ")
	@Arguments({ "companyCd", "pgnpdPartsCd" })
	public List<String> selectNotExistsGoodsGroup(Integer companyCd, Integer pgnpdPartsCd);
	
	/**
	 * 部品コードから足りない業務商品グループを取得する
	 * @param companyCd
	 * @param pgnpdPartsCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"ggw.goods_group_work " +
			"FROM " +
				"goods_group_work ggw " +
			"WHERE " +
				"ggw.company_cd = /*companyCd*/ " +
				"AND NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"public_goods_cd_numbering_parts_details pgnpd " +
					"WHERE " +
						"pgnpd.company_cd = /*companyCd*/ " +
						"AND pgnpd.pgnpd_parts_cd = /*pgnpdPartsCd*/ " +
						"AND pgnpd.goods_group = ggw.goods_group_work " +
						"AND pgnpd_goods_group_work_flg " +
				") ")
	@Arguments({ "companyCd", "pgnpdPartsCd" })
	public List<String> selectNotExistsGoodsGroupWork(Integer companyCd, Integer pgnpdPartsCd);
	
	/**
	 * 商品グループから取得
	 * @param companyCd
	 * @param goodsGroup
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"public_goods_cd_numbering_parts_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND goods_group = /*goodsGroup*/ ")
	@Arguments({ "companyCd", "goodsGroup" })
	public List<PublicGoodsCdNumberingPartsDetailsDto> selectByGoodsGroup(Integer companyCd, String goodsGroup);
	
	/**
	 * @param publicGoodsCdNumberingPartsDetailsDto
	 * @return
	 */
	public int insert(
			PublicGoodsCdNumberingPartsDetailsDto publicGoodsCdNumberingPartsDetailsDto);

	/**
	 * @param publicGoodsCdNumberingPartsDetailsDto
	 * @return
	 */
	public int update(
			PublicGoodsCdNumberingPartsDetailsDto publicGoodsCdNumberingPartsDetailsDto);

	/**
	 * @param publicGoodsCdNumberingPartsDetailsDto
	 * @return
	 */
	public int delete(
			PublicGoodsCdNumberingPartsDetailsDto publicGoodsCdNumberingPartsDetailsDto);

}
