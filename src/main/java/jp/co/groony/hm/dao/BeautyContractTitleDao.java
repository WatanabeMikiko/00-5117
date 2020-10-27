/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.BeautyContractTitleDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author T.Ohuchi
 *
 */
@S2Dao(bean=BeautyContractTitleDto.class)
public interface BeautyContractTitleDao {

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"  title.company_cd " +
			", title.office_cd " +
			", title.title_category_cd " +
			", title.title_category_name " +
			", title.title_dsp_order " +
			", title.title_dsp_kbn " +
			", title.reg_user " +
			", title.reg_date " +
			", title.upd_user " +
			", title.upd_date " +
		"FROM " +
			"beauty_contract_title title " +
		"WHERE " +
			"title.company_cd = /*companyCd*/ " +
		"ORDER BY title.company_cd, title.office_cd, title.title_category_cd, title.title_dsp_order "
			)
	@Arguments({ "companyCd" })
	public List<BeautyContractTitleDto> selectByCompanyCd(Integer companyCd);



	/**
	 * @param companyCd
	 * @param officeCd
	 * @param titleCategoryCd
	 * @return
	 */
	@Sql(
        "select count(company_cd) from beauty_contract_title where company_cd = /*companyCd*/ and office_cd = /*officeCd*/  " +
        "and title_category_cd = /*titleCategoryCd*/  "
		)
	@Arguments({ "companyCd", "officeCd", "titleCategoryCd" })
	public Integer selectByTitleUpdateCount(Integer companyCd, Integer officeCd, Integer titleCategoryCd );

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param titleDspOrder
	 * @return
	 */
	@Sql(
        "select count(company_cd) from beauty_contract_title where company_cd = /*companyCd*/ and office_cd = /*officeCd*/  " +
        "and title_dsp_order = /*titleDspOrder*/  "
		)
	@Arguments({ "companyCd", "officeCd", "titleDspOrder" })
	public Integer selectByTitleCount(Integer companyCd, Integer officeCd, Integer titleDspOrder );

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param titleCategoryCd
	 * @return
	 */
	@Sql(
        "select count(company_cd) from beauty_contract_details where company_cd = /*companyCd*/ and office_cd = /*officeCd*/  " +
        "and title_category_cd = /*titleCategoryCd*/  "
		)
	@Arguments({ "companyCd", "officeCd", "titleCategoryCd"})
	public Integer selectBydetailsCount(Integer companyCd, Integer officeCd, Integer titleCategoryCd);

	/**
	 * @param companyCd
	 * @param office_cd
	 * @return
	 */
	@Sql(
		"select  count(company_cd)  from beauty_contract_title where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ "
			)
	@Arguments({ "companyCd", "officeCd" })
	public Integer selectByCount(Integer companyCd, Integer officeCd );


	/**
	 * 契約書タイトル情報を取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"  o.company_cd as company_cd " +
				", o.office_cd as office_cd " +
				", o.of_name as of_name " +
				", title.title_category_cd as title_category_cd " +
				", title.title_category_name as title_category_name " +
				", title.title_dsp_order as title_dsp_order " +
				", title.title_dsp_kbn as title_dsp_kbn " +
				", title.reg_user as reg_user " +
				", title.reg_date as reg_date " +
				", title.upd_user as upd_user " +
				", title.upd_date as upd_date " +
			"FROM " +
				"office o " +
			"INNER JOIN " +
				"beauty_contract_title title " +
			"ON " +
				"o.office_cd = title.office_cd " +
			"AND " +
				"o.company_cd = title.company_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"ORDER BY o.of_sort_no, o.office_cd, title.title_category_cd, title.title_dsp_order ")
	@Arguments( { "companyCd" })
	public List<BeautyContractTitleDto> selectBeautyContractTitleDto(Integer companyCd);

	/**
	 * 会社コードとオフィスコードをキーに契約書タイトル情報を取得する。
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @return BeautyContractTitleDto 契約書タイトル情報DTO
	 */
	@Sql(
			"SELECT " +
				"  o.company_cd as company_cd " +
				", o.office_cd as office_cd " +
				", o.of_name as of_name " +
				", title.title_category_cd as title_category_cd " +
				", title.title_category_name as title_category_name " +
				", title.title_dsp_order as title_dsp_order " +
				", title.title_dsp_kbn as title_dsp_kbn " +
				", title.reg_user as reg_user " +
				", title.reg_date as reg_date " +
				", title.upd_user as upd_user " +
				", title.upd_date as upd_date " +
			"FROM " +
				"office o " +
			"INNER JOIN " +
				"beauty_contract_title title " +
			"ON " +
				"o.office_cd = title.office_cd " +
			"AND " +
				"o.company_cd = title.company_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
				"AND " +
				"o.office_cd = /*officeCd*/ " +
			"ORDER BY o.of_sort_no, o.office_cd, title.title_category_cd, title.title_dsp_order ")
	@Arguments({"companyCd","officeCd"})
	public BeautyContractTitleDto selectByCoOfId(Integer companyCd,Integer officeCd);

	/**
	 * @param companyCd
	 * @param office_cd
	 * @return
	 */
	@Sql(
		"select * from beauty_contract_title where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ order by company_cd, office_cd "
			)
	@Arguments({ "companyCd", "officeCd" })
	public List<BeautyContractTitleDto> selectByBeautyContractTitle(Integer companyCd, Integer officeCd );

	/**
	 * @param beautyContractTitleDto
	 * @return
	 */
	@NoPersistentProperty("titleCategoryCd")
	public int insert(BeautyContractTitleDto beautyContractTitleDto);

	/**
	 * @param beautyContractTitleDto
	 * @return
	 */
	public int update(BeautyContractTitleDto beautyContractTitleDto);

	/**
	 * @param beautyContractTitleDto
	 * @return
	 */
	public int delete(BeautyContractTitleDto beautyContractTitleDto);

}
