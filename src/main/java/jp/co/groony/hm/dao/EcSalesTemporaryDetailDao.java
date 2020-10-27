/**
 *
 */
package jp.co.groony.hm.dao;

import java.math.BigDecimal;
import java.util.List;

import jp.co.groony.hm.dto.EcSalesTemporaryDetailDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=EcSalesTemporaryDetailDto.class)
public interface EcSalesTemporaryDetailDao {

	/**
	 * @return
	 */
	public EcSalesTemporaryDetailDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param ecstNo
	 * @param ecstdGoodsId
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "ecst_no", "ecstd_goods_id" })
	public EcSalesTemporaryDetailDto selectById(Integer companyCd,
			Integer officeCd, Integer ecstNo, String ecstdGoodsId);

	/**
	 * @param ecSalesTemporaryDetailDto
	 * @return
	 */
	public int insert(EcSalesTemporaryDetailDto ecSalesTemporaryDetailDto);

	/**
	 * @param ecSalesTemporaryDetailDto
	 * @return
	 */
	public int update(EcSalesTemporaryDetailDto ecSalesTemporaryDetailDto);

	/**
	 * @param ecSalesTemporaryDetailDto
	 * @return
	 */
	public int delete(EcSalesTemporaryDetailDto ecSalesTemporaryDetailDto);

	/**
	 * 会社コード、仮売上番号により一覧取得
	 * @return
	 */
	@Sql(
		"select * from ec_sales_temporary_detail where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and ecst_no = /*ecstNo*/ order by ecstd_goods_id"
		)
	@Arguments( { "companyCd", "officeCd", "ecstNo" })
	public List<EcSalesTemporaryDetailDto> selectByEcstNo(Integer companyCd, Integer officeCd, BigDecimal ecstNo);

	/**
	 * 会社コード、仮売上番号により一覧取得(仮売上明細番号でソート)
	 * @return
	 */
	@Sql(
		"select * from ec_sales_temporary_detail where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and ecst_no = /*ecstNo*/ order by ecst_no_seq"
		)
	@Arguments( { "companyCd", "officeCd", "ecstNo" })
	public List<EcSalesTemporaryDetailDto> selectByEcstNoSortEcstNoSeq(Integer companyCd, Integer officeCd, BigDecimal ecstNo);

	/**
	 * 商品グループごと合計
	 * @return
	 */
	@Sql(
        "select " +
        "company_cd, " +
        "office_cd, " +
        "ecst_no, " +
        "ecstd_goods_group, " +
        "ecstd_goods_group_name, " +
        "sum(ecstd_amount) as ecstd_amount, " +
        "sum(ecstd_goods_total) as ecstd_goods_total " +
        "from ec_sales_temporary_detail " +
        "where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and ecst_no = /*ecstNo*/ " +
        "group by company_cd, office_cd, ecst_no, ecstd_goods_group, ecstd_goods_group_name"
		)
	@Arguments( { "companyCd", "officeCd", "ecstNo" })
	public List<EcSalesTemporaryDetailDto> selectByEcstNoGroupByGoodsGroup(Integer companyCd, Integer officeCd, BigDecimal ecstNo);
}
