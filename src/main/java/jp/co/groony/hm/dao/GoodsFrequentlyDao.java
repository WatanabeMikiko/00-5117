package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsFrequentlyDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=GoodsFrequentlyDto.class)
public interface GoodsFrequentlyDao {

	/**
	 * 全件取得
	 * @return よく使う商品 Dto（配列）
	 */
	public GoodsFrequentlyDto[] selectAll();

	/**
	 * キーを条件に取得
	 * @param companyCd		会社コード
	 * @param gddGoodsId	商品コード
	 * @param officeCd		オフィスコード
	 * @return よく使う商品
	 */
	@Arguments({ "company_cd", "goods_id", "office_cd" })
	public GoodsFrequentlyDto selectById(Integer companyCd, String goodsId, Integer officeCd);

	/**
	 * 会社コード、オフィスコードを条件に表示順序の昇順でよく使う商品リストを取得
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 * @return よく使う商品 Dto の List
	 */
	@Sql(
		"SELECT gf.*, gd.gds_goods_name goods_name, gd.gds_sales_kbn gds_sales_kbn " +
		"FROM goods_frequently gf " +
		"INNER JOIN goods gd ON gd.company_cd = gf.company_cd AND gd.gds_goods_id = gf.goods_id " +
		"INNER JOIN goods_details gdet ON gdet.company_cd = gf.company_cd AND gdet.gdd_goods_id = gf.goods_id AND gdet.office_cd = gf.office_cd " +
		"WHERE gf.company_cd = /*companyCd*/ AND gf.office_cd = /*officeCd*/ " +
		"ORDER BY gf.dsp_order, gd.gds_goods_name_kana, gd.gds_goods_name ASC;"
		)
	@Arguments({ "companyCd", "officeCd" })
	public List<GoodsFrequentlyDto> selectByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 会社コード、オフィスコードを条件に表示順序の昇順でよく使う商品リストを取得
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 * @return 商品 Dto の List
	 */
	@Sql(
		"SELECT gd.*, COALESCE(gdd.working_hours, gg.working_hours) AS workingHours " +
		"FROM goods_frequently gf " +
//		"INNER JOIN goods gd ON gd.company_cd = gf.company_cd AND gd.gds_goods_id = gf.goods_id AND gd.gds_sales_kbn = /*salesKbn*/ " +
		"INNER JOIN goods gd ON gd.company_cd = gf.company_cd AND gd.gds_goods_id = gf.goods_id " +
		"INNER JOIN " +
			"goods_details gdd " +
		"ON " +
			"gf.company_cd = gdd.company_cd " +
		"AND " +
			"gf.goods_id = gdd.gdd_goods_id " +
		"AND " +
			"gf.office_cd = gdd.office_cd " +
		"LEFT JOIN " +
			"goods_group gg " +
		"ON " +
			"gd.company_cd = gg.company_cd " +
		"AND " +
			"gd.gds_goods_group = gg.goods_group " +
		"WHERE gf.company_cd = /*companyCd*/ AND gf.office_cd = /*officeCd*/ " +
		"ORDER BY gf.dsp_order, gd.gds_goods_name_kana, gd.gds_goods_name ASC;"
		)
	@Arguments({ "companyCd", "officeCd" })
	public List<GoodsDto> selectByOfficeCdAndSalesKbn(Integer companyCd, Integer officeCd);

	/**
	 * 会社コード、オフィスコードを条件に該当件数を取得
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 * @return 件数
	 */
	@Sql(
		"SELECT count(1) " +
		"FROM goods_frequently gf " +
		"WHERE gf.company_cd = /*companyCd*/ AND gf.office_cd = /*officeCd*/;"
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
		"FROM goods_frequently gf " +
		"INNER JOIN goods gd ON gd.company_cd = gf.company_cd AND gd.gds_goods_id = gf.goods_id AND gd.gds_sales_kbn = /*salesKbn*/ " +
		"WHERE gf.company_cd = /*companyCd*/ AND gf.office_cd = /*officeCd*/;"
		)
	@Arguments({ "companyCd", "officeCd", "salesKbn" })
	public int selectCountByOfficeCdAndSalesKbn(Integer companyCd, Integer officeCd, String salesKbn);

	/**
	 * INSERT
	 * @param よく使う商品 Dto
	 * @return 件数
	 */
	public int insert(GoodsFrequentlyDto goodsFrequentlyDto);

	/**
	 * UPDATE
	 * @param よく使う商品 Dto
	 * @return 件数
	 */
	public int update(GoodsFrequentlyDto goodsFrequentlyDto);

	/**
	 * 会社コード、オフィスコードを条件に削除
	 * @param 会社コード
	 * @param オフィスコード
	 * @return 件数
	 */
	@Sql(
			"DELETE FROM goods_frequently " +
			"WHERE company_cd = /*companyCd*/ AND office_cd = /*officeCd*/;"
		)
		@Arguments({ "companyCd", "officeCd" })
	public int deleteByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * DELETE
	 * @param よく使う商品 Dto
	 * @return 件数
	 */
	public int delete(GoodsFrequentlyDto goodsFrequentlyDto);

}
