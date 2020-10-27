/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.BeautyDiagnosisDetailsDto;
import jp.co.groony.hm.dto.BeautyDiagnosisTitleDto;
import jp.co.groony.hm.dto.BeautyThumbnailCatalogDto;

/**
 * @author T.Ohuchi
 *
 */
@S2Dao(bean=BeautyThumbnailCatalogDto.class)
public interface BeautyThumbnailCatalogDao {

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"  catalog.company_cd " +
			", catalog.office_cd " +
			", catalog.catalog_cd " +
			", catalog.catalog_name " +
			", catalog.catalog_path " +
			", catalog.reg_user " +
			", catalog.reg_date " +
			", catalog.upd_user " +
			", catalog.upd_date " +
		"FROM " +
			"beauty_thumbnail_catalog catalog " +
		"WHERE " +
			"catalog.company_cd = /*companyCd*/ " +
		"ORDER BY catalog.company_cd, catalog.office_cd, catalog.catalog_cd "
			)
	@Arguments({ "companyCd" })
	public List<BeautyThumbnailCatalogDto> selectByCompanyCd(Integer companyCd);

	/**
	 * サムネイル画像情報を取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"  o.company_cd as company_cd " +
				", o.office_cd as office_cd " +
				", o.of_name as of_name " +
				", catalog.catalog_cd as catalog_cd " +
				", catalog.catalog_name as catalog_name " +
				", catalog.catalog_path as catalog_path " +
				", catalog.reg_user as reg_user " +
				", catalog.reg_date as reg_date " +
				", catalog.upd_user as upd_user " +
				", catalog.upd_date as upd_date " +
			"FROM " +
				"office o " +
			"INNER JOIN " +
				"beauty_thumbnail_catalog catalog " +
			"ON " +
				"o.office_cd = title.office_cd " +
			"AND " +
				"o.company_cd = title.company_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"ORDER BY o.of_sort_no, o.company_cd, o.office_cd, catalog.catalog_cd ")
	@Arguments( { "companyCd" })
	public List<BeautyThumbnailCatalogDto> selectBeautyThumbnailCatalogDto(Integer companyCd);

	/**
	 * 会社コードとオフィスコードをキーにサムネイル画像情報を取得する。
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @return BeautyThumbnailCatalogDto サムネイル画像情報DTO
	 */
	@Sql(
			"SELECT " +
				"  o.company_cd as company_cd " +
				", o.office_cd as office_cd " +
				", o.of_name as of_name " +
				", catalog.catalog_cd as catalog_cd " +
				", catalog.catalog_name as catalog_name " +
				", catalog.catalog_path as catalog_path " +
				", catalog.reg_user as reg_user " +
				", catalog.reg_date as reg_date " +
				", catalog.upd_user as upd_user " +
				", catalog.upd_date as upd_date " +
			"FROM " +
				"office o " +
			"INNER JOIN " +
			"beauty_thumbnail_catalog catalog " +
			"ON " +
				"o.office_cd = catalog.office_cd " +
			"AND " +
				"o.company_cd = catalog.company_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
				"AND " +
				"o.office_cd = /*officeCd*/ " +
			"ORDER BY o.of_sort_no, o.company_cd, o.office_cd, catalog.catalog_cd ")
	@Arguments({"companyCd","officeCd"})
	public List<BeautyThumbnailCatalogDto> selectByCoOfId(Integer companyCd,Integer officeCd);

	/**
	 * 会社コードとオフィスコードをキーにサムネイル画像情報を取得する。
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param catalogCd	カタログコード
	 * @return BeautyThumbnailCatalogDto サムネイル画像情報DTO
	 */
	@Sql(
			"SELECT " +
				"  catalog.company_cd as company_cd " +
				", catalog.office_cd as office_cd " +
				", catalog.catalog_cd as catalog_cd " +
				", catalog.catalog_name as catalog_name " +
				", catalog.catalog_path as catalog_path " +
				", catalog.reg_user as reg_user " +
				", catalog.reg_date as reg_date " +
				", catalog.upd_user as upd_user " +
				", catalog.upd_date as upd_date " +
			"FROM " +
				"beauty_thumbnail_catalog catalog " +
			"WHERE " +
				"catalog.company_cd = /*companyCd*/ " +
				"AND " +
				"catalog.office_cd = /*officeCd*/ " +
				"AND " +
				"catalog.catalog_cd = /*catalogCd*/ " +
			"ORDER BY catalog.company_cd, catalog.office_cd, catalog.catalog_cd ")
	@Arguments({"companyCd","officeCd", "catalogCd"})
	public BeautyThumbnailCatalogDto selectByCoOfCaId( Integer companyCd, Integer officeCd, Integer catalogCd);


	/**
	 * 会社コードとオフィスコードをキーにBeauty診断項目情報を取得する。
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param titleCategoryCd	タイトルコード
	 * @return FormListDto
	 */
	@Sql(
			"SELECT " +
			"  details.title_category_cd as title_category_cd " +
			", title.title_category_name as title_category_name " +
			", details.details_category_cd as details_category_cd " +
			", details.details_category_name as details_category_name " +
			"FROM " +
				"beauty_diagnosis_title title " +
			"INNER JOIN " +
				"beauty_diagnosis_details details " +
			"ON " +
				"title.office_cd = details.office_cd " +
			"AND " +
				"title.company_cd = details.company_cd " +
			"AND " +
				"title.title_category_cd = details.title_category_cd " +
			"WHERE " +
				"title.company_cd = /*companyCd*/ " +
			"AND " +
				"title.office_cd = /*officeCd*/ " +
			"AND " +
				"title.title_category_cd = /*titleCategoryCd*/ " +
			"ORDER BY title.company_cd, title.office_cd, title.title_dsp_order, details.title_category_cd, details.details_dsp_order, details.details_category_cd ")
	@Arguments({"companyCd","officeCd", "titleCategoryCd"})
	public  List<BeautyDiagnosisDetailsDto>  selectBeautyDiagnosisDetailsDto(Integer companyCd, Integer officeCd, Integer titleCategoryCd);

	/**
	 * 会社コードとオフィスコードをキーにBeauty診断タイトル情報を最大４件取得する。
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @return BeautyDiagnosisTitleDto Beauty診断タイトル情報DTO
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
			"AND " +
				"o.office_cd = /*officeCd*/ " +
			"ORDER BY o.of_sort_no, o.office_cd, title.title_category_cd, title.title_dsp_order " +
			"LIMIT 4 " )
	@Arguments({"companyCd","officeCd"})
	public List<BeautyDiagnosisTitleDto> selectBeautyDiagnosisTitleDto(Integer companyCd, Integer officeCd);

	/**
	 * @param companyCd
	 * @param office_cd
	 * @return
	 */
	@Sql(
		"select * from beauty_thumbnail_catalog where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ order by company_cd, office_cd "
			)
	@Arguments({ "companyCd", "officeCd" })
	public List<BeautyThumbnailCatalogDto> selectByBeautyThumbnailCatalog(Integer companyCd, Integer officeCd );

	/**
	 * 画像ファイル一覧取得
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param baseDate 基準日
	 * @return
	 */
	@Sql(
		"SELECT " +
			" catalog.catalog_name " +
			", catalog.catalog_path " +
		"FROM " +
			"beauty_thumbnail_catalog catalog " +
		"WHERE " +
			"catalog.company_cd = /*companyCd*/ " +
			" /*IF baseDate!=null */ " +
			"AND upd_date > /*baseDate*/ " +
			"/*END*/"
			)
	@Arguments({ "companyCd", "officeCd", "baseDate" })
	public List<BeautyThumbnailCatalogDto> selectByImage(Integer companyCd, Integer officeCd, Timestamp baseDate);

	/**
	 * @param BeautyThumbnailCatalogDto
	 * @return
	 */
	@NoPersistentProperty("catalogCd")
	public int insert(BeautyThumbnailCatalogDto BeautyThumbnailCatalogDto);

	/**
	 * @param BeautyThumbnailCatalogDto
	 * @return
	 */
	@NoPersistentProperty("catalogCd")
	public int update(BeautyThumbnailCatalogDto BeautyThumbnailCatalogDto);

	/**
	 * @param BeautyThumbnailCatalogDto
	 * @return
	 */
	public int delete(BeautyThumbnailCatalogDto BeautyThumbnailCatalogDto);

}
