/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.BeautyDiagnosisDetailsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author T.Ohuchi
 *
 */
@S2Dao(bean=BeautyDiagnosisDetailsDto.class)
public interface BeautyDiagnosisDetailsDao {

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param titleCategoryCd
	 * @param detailsCategoryCd
	 * @param detailsDspOrder
	 * @return
	 */
	@Sql(
        "select count(company_cd) from beauty_diagnosis_details where company_cd = /*companyCd*/ and office_cd = /*officeCd*/  " +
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
        "select count(company_cd) from beauty_diagnosis_details where company_cd = /*companyCd*/ and office_cd = /*officeCd*/  " +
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
        "select count(company_cd) from beauty_diagnosis_details where company_cd = /*companyCd*/ and office_cd = /*officeCd*/  " +
        "and title_category_cd = /*titleCategoryCd*/  "
		)
	@Arguments({ "companyCd", "officeCd", "titleCategoryCd"})
	public Integer selectBydetailsCount(Integer companyCd, Integer officeCd, Integer titleCategoryCd);


	/**
	 * 会社コードとオフィスコードをキーにBeauty診断項目情報を取得する。
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param titleCategoryCd	タイトルコード
	 * @return BeautyDiagnosisDetailsDto Beauty診断項目情報DTO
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
				"beauty_diagnosis_title title " +
			"ON " +
				"o.office_cd = title.office_cd " +
			"AND " +
				"o.company_cd = title.company_cd " +
			"INNER JOIN " +
				"beauty_diagnosis_details details " +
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
			"ORDER BY o.of_sort_no, o.office_cd, title.title_dsp_order, details.title_category_cd, details.details_dsp_order ")
	@Arguments({"companyCd","officeCd", "titleCategoryCd"})
	public  List<BeautyDiagnosisDetailsDto>  selectBeautyDiagnosisDetailsDto(Integer companyCd, Integer officeCd, Integer titleCategoryCd);

	/**
	 * 会社コードとオフィスコードと大項目コードから取得
	 * @param companyCd
	 * @param officeCd
	 * @param titleCategoryCd
	 * @param detailsDspKbn
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"beauty_diagnosis_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND title_category_cd = /*titleCategoryCd*/ " +
				"/*IF detailsDspKbn != null*/AND details_dsp_kbn = /*detailsDspKbn*/ /*END*/ ")
	@Arguments({"companyCd", "officeCd", "titleCategoryCd", "detailsDspKbn"})
	public List<BeautyDiagnosisDetailsDto> selectByCompanyCdOfficeCdTitleCategoryCd(Integer companyCd, Integer officeCd, Integer titleCategoryCd, String detailsDspKbn);

	/**
	 * @param beautyDiagnosisDetailsDto
	 * @return
	 */
	@NoPersistentProperty("detailsCategoryCd")
	public int insert(BeautyDiagnosisDetailsDto beautyDiagnosisDetailsDto);

	/**
	 * @param beautyDiagnosisDetailsDto
	 * @return
	 */
	public int update(BeautyDiagnosisDetailsDto beautyDiagnosisDetailsDto);

	/**
	 * @param beautyDiagnosisDetailsDto
	 * @return
	 */
	public int delete(BeautyDiagnosisDetailsDto beautyDiagnosisDetailsDto);

}
