/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.BeautyContractDetailsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author T.Ohuchi
 *
 */
@S2Dao(bean=BeautyContractDetailsDto.class)
public interface BeautyContractDetailsDao {

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param titleCategoryCd
	 * @param detailsCategoryCd
	 * @param detailsDspOrder
	 * @return
	 */
	@Sql(
        "select count(company_cd) from beauty_contract_details where company_cd = /*companyCd*/ and office_cd = /*officeCd*/  " +
        "and details_dsp_order = /*detailsDspOrder*/  " +
        "and title_category_cd = /*titleCategoryCd*/  " +
        "and details_category_cd = /*detailsCategoryCd*/  "
		)
	@Arguments({ "companyCd", "officeCd", "titleCategoryCd", "detailsCategoryCd", "detailsDspOrder" })
	public Integer selectBydetailsUpdateCount(Integer companyCd, Integer officeCd, Integer titleCategoryCd , Integer detailsCategoryCd, Integer detailsDspOrder);

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param titleCategoryCd
	 * @param detailsDspOrder
	 * @return
	 */
	@Sql(
        "select count(company_cd) from beauty_contract_details where company_cd = /*companyCd*/ and office_cd = /*officeCd*/  " +
        "and details_dsp_order = /*detailsDspOrder*/  " +
        "and title_category_cd = /*titleCategoryCd*/  "
		)
	@Arguments({ "companyCd", "officeCd", "titleCategoryCd", "detailsDspOrder" })
	public Integer selectBydetailsUpCount(Integer companyCd, Integer officeCd, Integer titleCategoryCd , Integer detailsDspOrder);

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
	 * 会社コードとオフィスコードをキーに契約書関連情報を取得する。
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param titleCategoryCd	タイトルコード
	 * @return BeautyContractDetailsDto 契約条項情報DTO
	 */
	@Sql(
			"SELECT " +
				"  o.company_cd as company_cd " +
				", o.office_cd as office_cd " +
				", o.of_name as of_name " +
				", details.title_category_cd as title_category_cd " +
				", title.title_category_name as title_category_name " +
				", title.title_dsp_order as title_dsp_order " +
				", details.details_category_cd as details_category_cd " +
				", details.details_category_dsp_no as details_category_dsp_no " +
				", details.details_category_name as details_category_name " +
				", details.details_dsp_order as details_dsp_order " +
				", details.details_dsp_kbn as details_dsp_kbn " +
				", details.reg_user as reg_user " +
				", details.reg_date as reg_date " +
				", details.upd_user as upd_user " +
				", details.upd_date as upd_date " +
			"FROM " +
				"office o " +
			"INNER JOIN " +
				"beauty_contract_title title " +
			"ON " +
				"o.office_cd = title.office_cd " +
			"AND " +
				"o.company_cd = title.company_cd " +
			"INNER JOIN " +
				"beauty_contract_details details " +
			"ON " +
				"title.office_cd = details.office_cd " +
			"AND " +
				"title.company_cd = details.company_cd " +
			"AND " +
				"title.title_category_cd = details.title_category_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
				"AND " +
				"o.office_cd = /*officeCd*/ " +
				"AND " +
				"title.title_category_cd = /*titleCategoryCd*/ " +
				"/*IF titleDspKbn != null*/ AND title.title_dsp_kbn = /*titleDspKbn*//*END*/" +
				"/*IF detailsDspKbn != null*/ AND details.details_dsp_kbn = /*detailsDspKbn*//*END*/" +
			"ORDER BY o.of_sort_no, o.office_cd, title.title_dsp_order, details.title_category_cd, details.details_dsp_order ")
	@Arguments({"companyCd","officeCd", "titleCategoryCd", "titleDspKbn", "detailsDspKbn"})
	public  List<BeautyContractDetailsDto>  selectBeautyContractDto(Integer companyCd, Integer officeCd, Integer titleCategoryCd, String titleDspKbn, String detailsDspKbn);

	/**
	 * @param beautyContractDetailsDto
	 * @return
	 */
	@NoPersistentProperty("detailsCategoryCd")
	public int insert(BeautyContractDetailsDto beautyContractDetailsDto);

	/**
	 * @param beautyContractDetailsDto
	 * @return
	 */
	public int update(BeautyContractDetailsDto beautyContractDetailsDto);

	/**
	 * @param beautyContractDetailsDto
	 * @return
	 */
	public int delete(BeautyContractDetailsDto beautyContractDetailsDto);

}
