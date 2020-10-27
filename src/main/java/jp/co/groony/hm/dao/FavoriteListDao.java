package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.FavoriteListDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=FavoriteListDto.class)
public interface FavoriteListDao {

	/**
	 * 全件検索
	 * @return
	 */
	public FavoriteListDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param haUserId
	 * @param favoriteId
	 * @return
	 */
	@Arguments({ "company_cd", "ha_user_id", "favorite_id" })
	public FavoriteListDto selectById(Integer companyCd, String haUserId, String favoriteId);
	
	/**
	 * ユーザIDによる検索
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"favorite_list " +
			"WHERE " +
				"company_cd = /*companyCd*/ AND ha_user_id =/*haUserId*/  "+
				"/*IF limit != null*/LIMIT /*limit*//*END*/ " +
				"/*IF offset != null*/OFFSET /*offset*//*END*/ " 
			)
	@Arguments( {"companyCd", "haUserId","limit","offset"})
	public List<FavoriteListDto> selectByUserid(Integer companyCd, String haUserId, Integer limit, Integer offset);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(FavoriteListDto favoriteListDto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(FavoriteListDto favoriteListDto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(FavoriteListDto favoriteListDto);
	
	/**
	 * お気に入り一覧削除<BR/>
	 * <BR/>
	 *
	 * @param companyCd	
	 * @param haUserId
	 * @param favoriteId
	 * @return
	 *
	 */
	@Sql(
		"DELETE FROM favorite_list " +
		"WHERE company_cd = /*companyCd*/ AND ha_user_id = /*haUserId*/ AND favorite_id = /*favoriteId*/"
		)
	@Arguments({ "companyCd", "haUserId", "favoriteId"})
	public int deletefavoriteList(Integer companyCd, String haUserId, String favoriteId);

}
