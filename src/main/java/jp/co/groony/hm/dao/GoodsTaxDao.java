/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.GoodsTaxDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 商品個別消費税テーブルDAO
 * @author kyoya
 *
 */
@S2Dao(bean=GoodsTaxDto.class)
public interface GoodsTaxDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<GoodsTaxDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param officeCd
	 * @param companyCd
	 * @return
	 */
	@Arguments( { "goods_tax_cd", "company_cd" })
	public GoodsTaxDto selectById(Integer goodsTaxCd, Integer companyCd);

	/**
	 * 会社コード、商品IDから検索
	 * @param officeCd
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"select a.* " +
		"from goods_tax a " +
		"inner join " +
		"(select company_cd, " +
		"        gds_goods_tax_cd " +
		" from goods " +
		" where company_cd = /*company_cd*/ " +
		" and gds_goods_id = /*gds_goods_id*/ " +
		") b " +
		"on a.company_cd = b.company_cd " +
		"and a.goods_tax_cd = b.gds_goods_tax_cd "
	)
	@Arguments( { "company_cd", "gds_goods_id" })
	public GoodsTaxDto selectByCompanyCdGoodsId(Integer companyCd, String gdsGoodsId);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(GoodsTaxDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(GoodsTaxDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(GoodsTaxDto dto);

	/**
	 * 会社コードで検索
	 * @author ube
	 * @param companyCd
	 * @return
	 */
	@Sql(
			" SELECT " +
			"     * " +
			" FROM " +
			"   goods_tax " +
			" WHERE " +
			"   company_cd = /*companyCd*/ " +
			" ORDER BY " +
			"   goods_tax_cd ASC ")
	@Arguments({"companyCd"})
	public List<GoodsTaxDto> selectListByCompanyCd(Integer companyCd);

	/**
	 * シーケンスを取得する
	 * @author ube
	 * @return
	 */
	@Sql( "SELECT NEXTVAL('goods_tax_goods_tax_cd_seq') AS seq ")
	public Integer getNextValGtcSeq();

}
