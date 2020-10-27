package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.StreetGalleryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 街角ギャラリーDao
 * @author k.sekihara
 *
 */
@S2Dao(bean = StreetGalleryDto.class)
public interface StreetGalleryDao {

	/**
	 * 全件検索
	 * @return
	 */
	public StreetGalleryDto[] selectAll();

	/**
	 * 投稿IDを新規採番する
	 * @return
	 */
	@Sql("SELECT NEXTVAL('street_gallery_gallery_id_seq') AS seq")
	public Integer getNextvalGalleryIdSeq();

	/**
	 * 投稿IDの現在値を取得する
	 * @return
	 */
	@Sql("SELECT CURRVAL('street_gallery_gallery_id_seq') AS SEQ")
	public Integer getCurrvalGalleryIdSeq();

	/**
	 * 対象日での街角ギャラリー取得
	 * @param companyCd
	 * @param targetDate
	 * @param limit
	 * @param offset
	 * @param gyaId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"street_gallery " +
			"WHERE " +
				"company_cd=/*companyCd*/ "+
				"/*IF streetId   != null*/AND street_id = /*streetId*//*END*/ " +
				"/*IF targetDate != null*/AND /*targetDate*/ BETWEEN COALESCE(TO_CHAR(release_start,'yyyyMMdd'), '19700101') AND COALESCE(TO_CHAR(release_end,'yyyyMMdd'), '99991231')/*END*/ " +
				"/*IF gyaId      != null*/AND gallery_id = /*gyaId*//*END*/ " +
			"ORDER BY street_id, gallery_id DESC "+
				"/*IF limit  != null*/LIMIT /*limit*//*END*/ " +
				"/*IF offset != null*/OFFSET /*offset*//*END*/ "
			)
	@Arguments( {"companyCd","streetId","targetDate","limit","offset","gyaId"})
	public List<StreetGalleryDto> selectByTargetDate(Integer companyCd, Integer streetId, String targetDate, Integer limit, Integer offset, Integer gyaId);

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param galleryId
	 * @return
	 */
	@Arguments({ "company_cd", "gallery_id" })
	public StreetGalleryDto selectById(Integer companyCd, Integer galleryId);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(StreetGalleryDto streetGalleryDto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(StreetGalleryDto streetGalleryDto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(StreetGalleryDto streetGalleryDto);

}
