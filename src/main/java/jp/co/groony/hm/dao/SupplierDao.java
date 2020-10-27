/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SupplierDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author shirokawa
 *
 */
@S2Dao(bean=SupplierDto.class)
public interface SupplierDao {

	/**
	 * @return
	 */
	public SupplierDto[] selectAll();

	/**
	 * @param companyCd
	 * @param supplierCd
	 * @return
	 */
	@Arguments({ "company_cd", "supplier_cd" })
	public SupplierDto selectById(Integer companyCd, Integer supplierCd);

	/**
	 * 会社コードから件数取得
	 * @param companyCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"supplier " +
			"WHERE " +
				"company_cd = /*companyCd*/ ")
	@Arguments({ "companyCd" })
	public Integer selectCountByCompanyCd(Integer companyCd);
	
	/**
	 * 会社コードから取得
	 * @param companyCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"s.*, " +
				"gsupcd.supplier_cd IS NOT NULL AS goods_use_flg " +
			"FROM " +
				"supplier s " +
			"LEFT JOIN ( " +
				"SELECT " +
					"gdgwd.supplier_cd " +
				"FROM ( " +
					"SELECT " +
						"gd.gdd_supplier_cd AS supplier_cd " +
					"FROM " +
						"goods_details gd " +
					"WHERE " +
						"gd.company_cd = 191 " +
						"AND gd.gdd_supplier_cd IS NOT NULL " +
					"GROUP BY " +
						"gd.gdd_supplier_cd " +
					"UNION ALL " +
					"SELECT " +
						"gwd.gwd_supplier_cd AS supplier_cd " +
					"FROM " +
						"goods_work_details gwd " +
					"WHERE " +
						"gwd.company_cd = 191 " +
						"AND gwd.gwd_supplier_cd IS NOT NULL " +
					"GROUP BY " +
						"gwd.gwd_supplier_cd " +
				") gdgwd " +
				"GROUP BY " +
					"gdgwd.supplier_cd " +
			") gsupcd " +
			"ON " +
				"s.supplier_cd = gsupcd.supplier_cd " +
			"WHERE " +
				"s.company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"s.supplier_name_kana ASC, " +
				"s.supplier_name ASC, " +
				"s.supplier_cd ASC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ ")
	@Arguments({ "companyCd", "dispCntFrom", "dispCnt" })
	public List<SupplierDto> selectByCompanyCd(Integer companyCd, int dispCntFrom, int dispCnt);

	/**
	 * @param supplierDto
	 * @return
	 */
	@NoPersistentProperty("supplierCd")
	public int insert(SupplierDto supplierDto);

	/**
	 * @param supplierDto
	 * @return
	 */
	public int update(SupplierDto supplierDto);

	/**
	 * @param supplierDto
	 * @return
	 */
	public int delete(SupplierDto supplierDto);

}
