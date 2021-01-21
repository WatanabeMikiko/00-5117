package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.GoodsOutListDataDto;
/**
 * 商品出庫保存リストDAO
 * @author y.matsuura
 *
 */
@S2Dao(bean=GoodsOutListDataDto.class)
public interface GoodsOutListDataDao {

	public GoodsOutListDataDto[] selectAll();

	@Arguments({ "company_cd", "office_cd", "goods_id", "goods_sales_kbn" })
	public GoodsOutListDataDto selectById(Integer companyCd, Integer officeCd, String goodsId, String goodsSalesKbn);

	public int insert(GoodsOutListDataDto goodsOutListDataDto);

	public int update(GoodsOutListDataDto goodsOutListDataDto);

	public int delete(GoodsOutListDataDto goodsOutListDataDto);

	/**
	 * 店舗ごとに保存した出庫データの検索
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"SELECT * " +
		"FROM " +
			"goods_out_list_data " +
		"WHERE " +
			"company_cd		= /*companyCd*/ " +
			"AND office_cd	= /*officeCd*/ "
		)
	@Arguments({"companyCd", "officeCd" })
	public List<GoodsOutListDataDto> selectByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 店舗ごとに保存した出庫データの削除
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"DELETE FROM " +
			"goods_out_list_data " +
		"WHERE " +
			"company_cd		= /*companyCd*/ " +
			"AND office_cd	= /*officeCd*/ "
	 )
	@Arguments({"companyCd", "officeCd" })
	public int deleteByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 店舗ごとに保存した出庫データの件数
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"SELECT COUNT(*) " +
		"FROM " +
			"goods_out_list_data " +
		"WHERE " +
			"company_cd		= /*companyCd*/ " +
			"AND office_cd	= /*officeCd*/ "
		)
	@Arguments({"companyCd", "officeCd" })
	public Integer selectCounByOfficeCd(Integer companyCd, Integer officeCd);

}
