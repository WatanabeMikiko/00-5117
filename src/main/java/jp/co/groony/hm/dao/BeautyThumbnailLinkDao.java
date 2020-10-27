/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.BeautyThumbnailLinkDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author T.Ohuchi
 *
 */
@S2Dao(bean=BeautyThumbnailLinkDto.class)
public interface BeautyThumbnailLinkDao {

	/**
	 * カタログコードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('beauty_thumbnail_catalog_catalog_cd_seq') AS catalog_cd")
	public Integer getCurrvalcatalogCdSeq();

	/**
	 * 会社コードとオフィスコードをキーにサムネイル画像LINK情報を取得する。
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @return BeautyThumbnailLinkDto サムネイル画像LINK情報DTO
	 */
	@Sql(
			"SELECT " +
				"  link.company_cd as company_cd " +
				", link.office_cd as office_cd " +
				", link.catalog_cd as catalog_cd " +
				", link.link_seq as link_seq " +
				", link.item_cd1 as item_cd1 " +
				", link.item_cd2 as item_cd2 " +
				", link.office_cd as office_cd " +
			"FROM " +
				"beauty_thumbnail_link link  " +
			"LEFT OUTER JOIN  " +
				"beauty_thumbnail_catalog catalog " +
			"ON " +
				"link.office_cd = catalog.office_cd  " +
			"AND " +
				"link.company_cd = catalog.company_cd " +
			"AND " +
				"link.catalog_cd = catalog.catalog_cd " +
			"WHERE " +
				"link.company_cd = /*companyCd*/ " +
			"AND " +
				"link.office_cd = /*officeCd*/ " +
			"AND " +
				"link.catalog_cd = /*catalogCd*/ " +
			"ORDER BY link.company_cd, link.office_cd, link.catalog_cd, link.item_cd1, link.item_cd2 ")

	@Arguments({"companyCd","officeCd", "catalogCd"})
	public  List<BeautyThumbnailLinkDto> selectByCoOfLinkId(Integer companyCd,Integer officeCd, Integer catalogCd);

	/**
	 * 会社コードとオフィスコード、カタログコードをキーにサムネイル画像LINK情報を削除する。
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param catalogCd	カタログコード
	 * @return BeautyThumbnailLinkDto サムネイル画像LINK情報DTO
	 */
	@Sql(
			" DELETE " +
			" FROM " +
				"beauty_thumbnail_link link  " +
			" WHERE " +
				"link.company_cd = /*companyCd*/ " +
			" AND " +
				"link.office_cd = /*officeCd*/ " +
			" AND " +
				"link.catalog_cd = /*catalogCd*/ ")

	@Arguments({"companyCd","officeCd", "catalogCd"})
	public  int deleteByCoOfLink(Integer companyCd,Integer officeCd, Integer catalogCd);


	/**
	 * @param beautyDiagnosisDetailsDto
	 * @return
	 */
	@NoPersistentProperty("linkSeq")
	public int insert(BeautyThumbnailLinkDto beautyThumbnailLinkDto);

	/**
	 * @param beautyDiagnosisDetailsDto
	 * @return
	 */
	@NoPersistentProperty({"linkSeq", "itemCd1"})
	public int update(BeautyThumbnailLinkDto beautyThumbnailLinkDto);

	/**
	 * @param beautyDiagnosisDetailsDto
	 * @return
	 */
	public int delete(BeautyThumbnailLinkDto beautyThumbnailLinkDto);

}
