/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesTaxKbnDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 売上税区分テーブルDAO
 * @author kyoya
 *
 */
@S2Dao(bean=SalesTaxKbnDto.class)
public interface SalesTaxKbnDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<SalesTaxKbnDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param officeCd
	 * @param salesKbn
	 * @return
	 */
	@Arguments( { "company_cd", "office_cd", "sales_kbn" })
	public SalesTaxKbnDto selectById(Integer companyCd, Integer officeCd, String salesKbn);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(SalesTaxKbnDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(SalesTaxKbnDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(SalesTaxKbnDto dto);

	/**
	 * 会社コードで検索
	 * @author ube
	 * @param companyCd
	 * @return
	 */
	@Sql(
			" SELECT " +
			"   stk1.company_cd, " +
			"   stk1.office_cd, " +
			"   stk1.tax_kbn AS tax_kbn_tech, " +
			"   stk2.tax_kbn AS tax_kbn_sell, " +
			"   of1.of_name " +
			" FROM " +
			"   sales_tax_kbn stk1 " +
			"   LEFT JOIN sales_tax_kbn stk2 ON stk1.office_cd = stk2.office_cd  AND stk2.sales_kbn = '2' " +
			"   LEFT JOIN office of1 ON stk1.office_cd = of1.office_cd " +
			" WHERE " +
			"   stk1.company_cd = /*companyCd*/ " +
			" AND " +
			"   stk1.sales_kbn = '1' " +
			" ORDER BY " +
			"   stk1.office_cd ASC ")
	@Arguments({"companyCd"})
	public List<SalesTaxKbnDto> selectListByCompanyCd(Integer companyCd);
}
