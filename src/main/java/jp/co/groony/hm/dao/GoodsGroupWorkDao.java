/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsGroupWorkDto;

/**
 * 業務商品グループDAO
 * @author shirokawa
 */
@S2Dao(bean=GoodsGroupWorkDto.class)
public interface GoodsGroupWorkDao {

	/**
	 * @return
	 */
	public GoodsGroupWorkDto[] selectAll();

	/**
	 * @param companyCd
	 * @param goodsGroupForWork
	 * @return
	 */
	@Arguments({ "company_cd", "goods_group_work" })
	public GoodsGroupWorkDto selectById(Integer companyCd,
			String goodsGroupWork);
	
	/**
	 * 会社コードから取得
	 * @param companyCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"ggw.*, " +
				"true AS editFlg, " +
				"tg.tenpo_group_name, " +
				"COALESCE" +
				"(" +
					"(" +
						"SELECT " +
							"of.of_s_name AS of_short_name " +
						"FROM " +
							" tenpo_group_mapping tgm1 " +
							" INNER JOIN office of " +
								"ON tgm1.office_cd = of.office_cd " +
							" INNER JOIN tenpo_group tg1 " +
								"ON tgm1.tenpo_group_no = tg1.tenpo_group_no " +
						"WHERE " +
							" tgm1.tenpo_group_no = tg.tenpo_group_no " +
							" AND tg1.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' " +
					")" +
					",tg.tenpo_group_name) as tenpo_group_name_disp " +
			"FROM " +
				"goods_group_work ggw " +
			"LEFT JOIN " +
				"tenpo_group tg " +
			"ON " +
				"tg.company_cd = /*companyCd*/ " +
				"AND ggw.tenpo_group_no = tg.tenpo_group_no " +
			"WHERE " +
				"ggw.company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"ggw.dsp_order ASC ")
	@Arguments({ "companyCd" })
	public List<GoodsGroupWorkDto> selectByCompanyCd(Integer companyCd);
	
	/**
	 * 店舗グループNOから取得
	 * @param companyCd
	 * @param parentTenpoGroup
	 * @param childTenpoGroup
	 * @return
	 */
	@Sql(	"SELECT " +
				"ggw.*, " +
				"CASE WHEN ggw.tenpo_group_no IN /*parentTenpoGroup*/(1) " +
					"THEN true " +
					"ELSE false " +
				"END AS edit_flg, " +
				"tg.tenpo_group_name AS tenpo_group_name, " +
				"COALESCE" +
				"(" +
					"(" +
						"SELECT " +
							"of.of_s_name AS of_short_name " +
						"FROM " +
							" tenpo_group_mapping tgm1 " +
							" INNER JOIN office of " +
								"ON tgm1.office_cd = of.office_cd " +
							" INNER JOIN tenpo_group tg1 " +
								"ON tgm1.tenpo_group_no = tg1.tenpo_group_no " +
						"WHERE " +
							" tgm1.tenpo_group_no = tg.tenpo_group_no " +
							" AND tg1.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' " +
					")" +
					",tg.tenpo_group_name) as tenpo_group_name_disp " +
			"FROM " +
				"goods_group_work ggw " +
			"INNER JOIN " +
				"tenpo_group tg " +
			"ON " +
				"tg.company_cd = /*companyCd*/ " +
				"AND ggw.tenpo_group_no = tg.tenpo_group_no " +
			"WHERE " +
				"ggw.company_cd = /*companyCd*/ " +
				"AND (" +
					"ggw.tenpo_group_no IN /*parentTenpoGroup*/(1) " +
					"OR ggw.tenpo_group_no IN /*childTenpoGroup*/(1) " +
				") " +
			"ORDER BY " +
				"ggw.dsp_order ASC ")
	@Arguments( { "companyCd","parentTenpoGroup","childTenpoGroup"})
	public List<GoodsGroupWorkDto> selectByFamCoTenpoNo(Integer companyCd,List<Integer> parentTenpoGroup,List<Integer> childTenpoGroup);
	
	/**
	 * 会社コードと店舗グループNOをキーに取得
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo	店舗グループNO
	 * @return 商品グループリスト
	 */
	@Arguments( { "company_cd", "tenpo_group_no"})
	@Query("ORDER BY dsp_order ASC")
	public List<GoodsGroupWorkDto> selectByTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo);
	
	/**
	 *	店舗グループ（複数）から対象の商品グループをすべて取得
	 *
	 * @param 会社コード
	 * @param 店舗グループリスト
	 * @return 業務商品グループリスト
	 */
	@Sql(
		"SELECT * " +
		"FROM goods_group_work ggw " +
		"WHERE ggw.company_cd = /*companyCd*/ " +
		"AND ggw.tenpo_group_no in /*tenpoGroupNoList*/(1) " +
		"AND EXISTS ( " +
			"SELECT 1 FROM goods_work gw " +
			"WHERE gw.company_cd = ggw.company_cd " +
			"AND gw.gw_goods_group_work = ggw.goods_group_work " +
		") " +
		"ORDER BY ggw.dsp_order ASC "
			)
	@Arguments({ "companyCd", "tenpoGroupNoList" })
	public List<GoodsGroupWorkDto> selectByTenpoGroupList(Integer companyCd, List<Integer> tenpoGroupNoList);

	/**
	 * 会社コードと店舗コードをキーに取得（業務商品が登録されている業務商品グループのみ）
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 *
	 * @return 業務商品グループリスト
	 *
	 */
	@Sql(
			"SELECT * " +
			"FROM goods_group_work ggw " +

			"INNER JOIN tenpo_group_mapping tgm " +
			"ON ggw.tenpo_group_no = tgm.tenpo_group_no " +

			"WHERE ggw.company_cd = /*companyCd*/ " +
			"AND tgm.office_cd = /*officeCd*/ " +
			"AND EXISTS ( " +
				"SELECT 1 FROM goods_work gw " +
				"WHERE gw.company_cd = ggw.company_cd " +
				"AND gw.gw_goods_group_work = ggw.goods_group_work " +
			") " +
			"ORDER BY ggw.dsp_order ASC "
			)
	@Arguments( { "companyCd", "officeCd"})
	public List<GoodsGroupWorkDto> selectExistsGoodsByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 会社コードと順序をキーに更新処理
	 * @param companyCd		会社コード
	 * @param dspOrder		順序
	 */
	@Sql(
			 "UPDATE " +
			 "  goods_group_work " +
			 "SET  " +
			 "  dsp_order = dsp_order + 1  " +
			 "WHERE  " +
			 "  company_cd = /*companyCd*/ AND " +
			 "  dsp_order BETWEEN /*dspOrder*/ AND  " +
			 "  COALESCE(" +
			 "  (SELECT  " +
			 "     ggw1.dsp_order -1  " +
			 "   FROM ( " +
			 "     SELECT  " +
			 "       DISTINCT dsp_order " +
			 "     FROM  " +
			 "       goods_group_work " +
			 "     WHERE " +
			 "       company_cd = /*companyCd*/ " +
			 "   )ggw1 " +
			 "   LEFT JOIN ( " +
			 "     SELECT  " +
			 "       DISTINCT dsp_order + 1 AS add_dsp_order " +
			 "     FROM  " +
			 "       goods_group_work " +
			 "     WHERE " +
			 "       company_cd = /*companyCd*/ " +
			 "   )ggw2 " +
			 "   ON  " +
			 "     ggw1.dsp_order = ggw2.add_dsp_order " +
			 "   WHERE  " +
			 "     ggw2.add_dsp_order IS NULL AND  " +
			 "     ggw1.dsp_order > /*dspOrder*/ " +
			 "   ORDER BY  " +
			 "     ggw1.dsp_order " +
			 "   LIMIT 1 " +
			 "  ), (SELECT MAX(dsp_order) FROM goods_group_work WHERE company_cd = /*companyCd*/), /*dspOrder*/)"
		)
	@Arguments( { "companyCd", "dspOrder"})
	public int updateDspOrderAdd(Integer companyCd, Integer dspOrder);

	/**
	 * @param goodsGroupWorkDto
	 * @return
	 */
	public int insert(GoodsGroupWorkDto goodsGroupWorkDto);

	/**
	 * @param goodsGroupWorkDto
	 * @return
	 */
	public int update(GoodsGroupWorkDto goodsGroupWorkDto);

	/**
	 * @param goodsGroupWorkDto
	 * @return
	 */
	public int delete(GoodsGroupWorkDto goodsGroupWorkDto);

}
