/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsRecommendDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=GoodsRecommendDto.class)
public interface GoodsRecommendDao {

	/**
	 * @return
	 */
	public GoodsRecommendDto[] selectAll();

	/**
	 * @param companyCd
	 * @param goodsId
	 * @param officeCd
	 * @return
	 */
	@Arguments({ "company_cd", "goods_id", "office_cd" })
	public GoodsRecommendDto selectById(Integer companyCd, String goodsId,
			Integer officeCd);

	/**
	 * 会社コード、オフィスコードを条件に表示順序の昇順でお勧め商品リストを取得
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 * @return お勧め商品 Dto の List
	 */
	@Sql(
		"SELECT gr.*, gd.gds_goods_name goods_name, gd.gds_sales_kbn gds_sales_kbn " +
		"FROM goods_recommend gr " +
		"INNER JOIN goods gd ON gd.company_cd = gr.company_cd AND gd.gds_goods_id = gr.goods_id " +
		"INNER JOIN goods_details gdet ON gdet.company_cd = gr.company_cd AND gdet.gdd_goods_id = gr.goods_id AND gdet.office_cd = gr.office_cd " +
		"WHERE gr.company_cd = /*companyCd*/ AND gr.office_cd = /*officeCd*/ " +
		"ORDER BY gr.dsp_order, gd.gds_goods_name_kana, gd.gds_goods_name ASC;"
		)
	@Arguments({ "companyCd", "officeCd" })
	public List<GoodsRecommendDto> selectByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 会社コード、オフィスコードを条件に表示順序の昇順でお勧め商品リストを取得
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 * @return 商品 Dto の List
	 */
	@Sql(
		"SELECT gd.* " +
		"FROM goods_recommend gr " +
		"INNER JOIN goods gd ON gd.company_cd = gr.company_cd AND gd.gds_goods_id = gr.goods_id AND gd.gds_sales_kbn = /*salesKbn*/ " +
		"WHERE gr.company_cd = /*companyCd*/ AND gr.office_cd = /*officeCd*/ " +
		"ORDER BY gr.dsp_order, gd.gds_goods_name_kana, gd.gds_goods_name ASC;"
		)
	@Arguments({ "companyCd", "officeCd", "salesKbn" })
	public List<GoodsDto> selectByOfficeCdAndSalesKbn(Integer companyCd, Integer officeCd, String salesKbn);

	/**
	 * 会社コード、オフィスコードを条件に該当件数を取得
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 * @return 件数
	 */
	@Sql(
		"SELECT count(1) " +
		"FROM goods_recommend gr " +
		"WHERE gr.company_cd = /*companyCd*/ AND gr.office_cd = /*officeCd*/;"
		)
	@Arguments({ "companyCd", "officeCd" })
	public int selectCountByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 会社コード、オフィスコード、売上区分を条件に該当件数を取得
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 * @param salesKbn		売上区分
	 * @return 件数
	 */
	@Sql(
		"SELECT count(1) " +
		"FROM goods_recommend gr " +
		"INNER JOIN goods gd ON gd.company_cd = gr.company_cd AND gd.gds_goods_id = gr.goods_id AND gd.gds_sales_kbn = /*salesKbn*/ " +
		"WHERE gr.company_cd = /*companyCd*/ AND gr.office_cd = /*officeCd*/;"
		)
	@Arguments({ "companyCd", "officeCd", "salesKbn" })
	public int selectCountByOfficeCdAndSalesKbn(Integer companyCd, Integer officeCd, String salesKbn);

	/**
	 * @param goodsRecommendDto
	 * @return
	 */
	public int insert(GoodsRecommendDto goodsRecommendDto);

	/**
	 * @param goodsRecommendDto
	 * @return
	 */
	public int update(GoodsRecommendDto goodsRecommendDto);

	/**
	 * 会社コード、オフィスコードを条件に削除
	 * @param 会社コード
	 * @param オフィスコード
	 * @return 件数
	 */
	@Sql(
			"DELETE FROM goods_recommend " +
			"WHERE company_cd = /*companyCd*/ AND office_cd = /*officeCd*/;"
		)
		@Arguments({ "companyCd", "officeCd" })
	public int deleteByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * @param goodsRecommendDto
	 * @return
	 */
	public int delete(GoodsRecommendDto goodsRecommendDto);

}
