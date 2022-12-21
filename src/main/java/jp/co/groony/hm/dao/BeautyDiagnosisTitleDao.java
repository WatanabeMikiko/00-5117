/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.BeautyDiagnosisTitleDto;
import jp.co.groony.hm.dto.InterviewSheetQuestionDto;

/**
 * @author T.Ohuchi
 *
 */
@S2Dao(bean=BeautyDiagnosisTitleDto.class)
public interface BeautyDiagnosisTitleDao {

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
			", title.title_catalog_kbn " +
			", title.reg_user " +
			", title.reg_date " +
			", title.upd_user " +
			", title.upd_date " +
		"FROM " +
			"beauty_diagnosis_title title " +
		"WHERE " +
			"title.company_cd = /*companyCd*/ " +
		"ORDER BY title.company_cd, title.office_cd, title.title_category_cd, title.title_dsp_order "
			)
	@Arguments({ "companyCd" })
	public List<BeautyDiagnosisTitleDto> selectByCompanyCd(Integer companyCd);



	/**
	 * @param companyCd
	 * @param officeCd
	 * @param titleCategoryCd
	 * @return
	 */
	@Sql(
        "select count(company_cd) from beauty_diagnosis_title where company_cd = /*companyCd*/ and office_cd = /*officeCd*/  " +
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
        "select count(company_cd) from beauty_diagnosis_title where company_cd = /*companyCd*/ and office_cd = /*officeCd*/  " +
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
        "select count(company_cd) from beauty_diagnosis_details where company_cd = /*companyCd*/ and office_cd = /*officeCd*/  " +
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
		"select  count(company_cd)  from beauty_diagnosis_title where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and title_catalog_kbn = '1' "
			)
	@Arguments({ "companyCd", "officeCd" })
	public Integer selectByCount(Integer companyCd, Integer officeCd );


	/**
	 * Beauty診断タイトル情報を取得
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
				", title.title_catalog_kbn as title_catalog_kbn " +
				", title.reg_user as reg_user " +
				", title.reg_date as reg_date " +
				", title.upd_user as upd_user " +
				", title.upd_date as upd_date " +
				", title.title_kbn " +
			"FROM " +
				"office o " +
			"INNER JOIN " +
				"beauty_diagnosis_title title " +
			"ON " +
				"o.office_cd = title.office_cd " +
			"AND " +
				"o.company_cd = title.company_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"ORDER BY o.of_sort_no, o.office_cd, title.title_category_cd, title.title_dsp_order ")
	@Arguments( { "companyCd" })
	public List<BeautyDiagnosisTitleDto> selectBeautyDiagnosisTitleDto(Integer companyCd);

//	/**
//	 * 会社コードとオフィスコードをキーにBeauty診断タイトル情報を取得する。
//	 *
//	 * @param companyCd	会社コード
//	 * @param officeCd	オフィスコード
//	 * @return BeautyDiagnosisTitleDto Beauty診断タイトル情報DTO
//	 */
//	@Sql(
//			"SELECT " +
//				"  o.company_cd as company_cd " +
//				", o.office_cd as office_cd " +
//				", o.of_name as of_name " +
//				", title.title_category_cd as title_category_cd " +
//				", title.title_category_name as title_category_name " +
//				", title.title_dsp_order as title_dsp_order " +
//				", title.title_dsp_kbn as title_dsp_kbn " +
//				", title.title_catalog_kbn as title_catalog_kbn " +
//				", title.reg_user as reg_user " +
//				", title.reg_date as reg_date " +
//				", title.upd_user as upd_user " +
//				", title.upd_date as upd_date " +
//			"FROM " +
//				"office o " +
//			"INNER JOIN " +
//				"beauty_diagnosis_title title " +
//			"ON " +
//				"o.office_cd = title.office_cd " +
//			"AND " +
//				"o.company_cd = title.company_cd " +
//			"WHERE " +
//				"o.company_cd = /*companyCd*/ " +
//				"AND " +
//				"o.office_cd = /*officeCd*/ " +
//			"ORDER BY o.of_sort_no, o.office_cd, title.title_category_cd, title.title_dsp_order ")
//	@Arguments({"companyCd","officeCd"})
//	public BeautyDiagnosisTitleDto selectByCoOfId(Integer companyCd,Integer officeCd);
//
//	/**
//	 * @param companyCd
//	 * @param office_cd
//	 * @return
//	 */
//	@Sql(
//		"select * from beauty_diagnosis_title where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ order by company_cd, office_cd "
//			)
//	@Arguments({ "companyCd", "officeCd" })
//	public List<BeautyDiagnosisTitleDto> selectByBeautyDiagnosisTitle(Integer companyCd, Integer officeCd );

	/**
	 * 会社コードとオフィスコードから取得
	 * @param companyCd
	 * @param officeCd
	 * @param titleDspKbn
	 * @param titleCatalogKbn
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"beauty_diagnosis_title " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"/*IF titleDspKbn != null*/AND title_dsp_kbn = /*titleDspKbn*/ /*END*/ " +
				"/*IF titleCatalogKbn != null*/AND title_catalog_kbn = /*titleCatalogKbn*/ /*END*/ ")
	@Arguments({"companyCd", "officeCd", "titleDspKbn", "titleCatalogKbn"})
	public List<BeautyDiagnosisTitleDto> selectByCompanyCdOfficeCd(Integer companyCd, Integer officeCd, String titleDspKbn, String titleCatalogKbn);

	/**
	 * @param beautyDiagnosisTitleDto
	 * @return
	 */
	@NoPersistentProperty("titleCategoryCd")
	public int insert(BeautyDiagnosisTitleDto beautyDiagnosisTitleDto);

	/**
	 * @param beautyDiagnosisTitleDto
	 * @return
	 */
	public int update(BeautyDiagnosisTitleDto beautyDiagnosisTitleDto);

	/**
	 * @param beautyDiagnosisTitleDto
	 * @return
	 */
	public int delete(BeautyDiagnosisTitleDto beautyDiagnosisTitleDto);
	
	
	/**
	 * 美容診断輸出の質問
	 * @param companyCd 会社コード
	 * @param separator
	 * author Amit
	 */
	@Sql("select  "
			+ "q.title_category_cd,  "
			+ "q.title_category_name ,  "
			+ "string_agg(c.details_category_cd ::text,/*separator*/) as choiceCds,  "
			+ "string_agg(c.details_category_name ::text,/*separator*/) as choiceTexts  "
			+ "from   "
			+ "beauty_diagnosis_title q   "
			+ "left join beauty_diagnosis_details c on c.title_category_cd  = q.title_category_cd "
			+ "where /*IF companyCd != null*/ q.company_cd = /*companyCd*/ /*END*/"
			+ "group by q.title_category_cd,q.title_category_name, q.company_cd  "
			+ "order by q.title_category_cd;"
			)
	@Arguments({ "companyCd","separator"})
	public List<BeautyDiagnosisTitleDto> getBeautyDiagnosisQuestionsWIthChoices(Integer companyCd, String separator );
	
	
	
	
	

}
