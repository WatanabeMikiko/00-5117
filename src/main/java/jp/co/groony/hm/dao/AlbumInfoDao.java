package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.AlbumInfoDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
* アルバム情報dao
* @author sekihara
*/
@S2Dao(bean=AlbumInfoDto.class)
public interface AlbumInfoDao {

	/**
	 * 全件検索
	 * @return
	 */
	public AlbumInfoDto[] selectAll();
	
	/**
	 * アルバムIDシーケンスを取得する
	 * @return
	 */
	@Sql( "SELECT NEXTVAL('album_info_album_id_seq') AS seq")
	public Integer getNextvalAlbumIdSeq();

	/**
	 * アルバムIDシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('album_info_album_id_seq') AS SEQ")
	public Integer getCurrvalAlbumIdSeq();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param albumId
	 * @return
	 */
	@Arguments({ "company_cd", "album_id" })
	public AlbumInfoDto selectById(Integer companyCd, Integer albumId);
	
	/**
	 * メモリーズIDによるアルバム情報件数取得
	 * @param companyCd
	 * @param memId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"album_info " +
			"WHERE " +
				"company_cd=/*companyCd*/ AND album_id =/*memId*/  "
			)
	@Arguments( {"companyCd","memId"})
	public int selectCntByid(Integer companyCd, Integer memId);
	
	/**
	 * 様々な条件(4種)でアルバム情報取得
	 * @param companyCd
	 * @param postUserId
	 * @param limit
	 * @param offset
	 * @param memId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*" +
			"FROM " +
				"album_info " +
			"WHERE " +
				"company_cd=/*companyCd*/ "+
				"/*IF postUserId != null*/AND reg_user = /*postUserId*//*END*/ " +
				"/*IF memId != null*/AND album_id = /*memId*//*END*/ " +
				"/*IF targetYear != null*/AND EXTRACT(YEAR FROM reg_date) = /*targetYear*//*END*/ " +
			"ORDER BY album_id DESC "+
				"/*IF limit != null*/LIMIT /*limit*//*END*/ " +
				"/*IF offset != null*/OFFSET /*offset*//*END*/ "		 
			)
	@Arguments( {"companyCd","postUserId","limit","offset","memId","targetYear"})
	public List<AlbumInfoDto> selectByVarious(Integer companyCd, String postUserId, Integer limit, Integer offset, Integer memId,Integer targetYear);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(AlbumInfoDto albumInfoDto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(AlbumInfoDto albumInfoDto);
	
	/**
	 * アルバムタイトル更新<BR/>
	 * <BR/>
	 *
	 * @param companyCd		会社コード
	 * @param albumTitle	アルバムタイトル
	 * @param userId		ユーザID
	 * @param albumId		アルバムID
	 * @return
	 *
	 */
	@Sql(
		"UPDATE " +
			"album_info " +
		"SET " +
			"album_title=/*albumTitle*/, " +
			"upd_user=/*userId*/, " +
			"upd_date = CURRENT_TIMESTAMP " +
		"WHERE " +
			"company_cd=/*companyCd*/ AND album_id =/*albumId*/"
		)
	@Arguments({ "companyCd", "albumTitle","userId","albumId"})
	public int updateAlbumTitle(Integer companyCd, String albumTitle, String userId, Integer albumId);

	/**
	 * 背景画像ID更新<BR/>
	 * <BR/>
	 *
	 * @param companyCd		会社コード
	 * @param albumTitle	背景画像ID
	 * @param userId		ユーザID
	 * @param albumId		アルバムID
	 * @return
	 *
	 */
	@Sql(
		"UPDATE " +
			"album_info " +
		"SET " +
			"cover_id = /*coverId*/, " +
			"upd_user = /*userId*/, " +
			"upd_date = CURRENT_TIMESTAMP " +
		"WHERE " +
			"company_cd=/*companyCd*/ AND album_id =/*albumId*/"
		)
	@Arguments({ "companyCd", "coverId","userId","albumId"})
	public int updateCoverId(Integer companyCd, Integer coverId, String userId, Integer albumId);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(AlbumInfoDto albumInfoDto);
	
	/**
	 * アルバム情報削除<BR/>
	 * <BR/>
	 *
	 * @param companyCd		会社コード
	 * @param albumId	　　アルバムID
	 * @return
	 *
	 */
	@Sql(
		"DELETE " +
		"FROM " +
			"album_info " +
		"WHERE " +
			"company_cd = /*companyCd*/ AND album_id = /*albumId*/"
		)
	@Arguments({ "companyCd", "albumId"})
	public int deleteAlbumInfo(Integer companyCd, Integer albumId);

}
