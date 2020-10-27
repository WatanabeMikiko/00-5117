package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.BbsFavoriteThreadDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=BbsFavoriteThreadDto.class)
public interface BbsFavoriteThreadDao {
	
	
	/**
	 * 親テーブル削除時
	 * @param companyCd
	 * @param bbsCategoryCd
	 * @return
	 */
	@Sql(
			"DELETE " +
			"FROM " +
				"bbs_favorite_thread " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"bbs_category_cd = /*bbsCategoryCd*/ " 
	)
	@Arguments( { "companyDd","bbsCategoryCd" } )
	public 	int deleteAllByCoAndCateogry(int companyCd, long bbsCategoryCd);	
	
	@Sql(
		"SELECT " +
			"bt.* " +
			",bf.* " +
			",bc.bbs_category_name " + 			
		"FROM " +
			"bbs_thread bt " + 
		"LEFT JOIN " +
			"bbs_favorite_thread bf " +
		"ON " +
			"bt.company_cd = bf.company_cd " +
		"AND " +
			"bt.bbs_category_cd = bf.bbs_category_cd " +
		"AND " +
			"bt.bbs_thread_cd = bf.bbs_thread_cd " +
		"LEFT JOIN " +
			"bbs_category bc " +
		"ON " +
			"bt.company_cd = bc.company_cd " +
		"AND " +
			"bt.bbs_category_cd = bc.bbs_category_cd " +
		"WHERE " +
			"bt.company_cd = /*companyCd*/ " +
		"AND " +
			"bf.ha_user_id = /*haUserId*/ " + 
		"ORDER BY " +
			"bt.bbs_category_cd ASC " +			
			",bt.bbs_thread_cd ASC"			
	)
	@Arguments( { "companyCd", "haUserId" } )
	public 	List<BbsFavoriteThreadDto> selectAllByCoAndUser(int companyCd, String haUserId);
	
	/**
	 * お気に入り掲示板 - モバイル
	 * @author shimajiri;2010/05/26
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT bth.bbs_thread_name AS bbsFavoriteThreadName,bth.bbs_thread_cd ," +
			"	COALESCE( MAX (bwd.bbs_write_data_cd),0) AS bbsThreadNumber," +
			"	bft.bbs_category_cd AS bbsCategoryCd " +
			"FROM bbs_favorite_thread AS bft " +
			"LEFT OUTER JOIN bbs_thread AS bth " +
			"ON bft.company_cd = bth.company_cd " +
			"AND bft.bbs_thread_cd = bth.bbs_thread_cd " +
			"AND bft.bbs_category_cd = bth.bbs_category_cd " +
			"LEFT OUTER JOIN bbs_write_data AS bwd " +
			"ON bft.company_cd = bwd.company_cd " +
			"AND bft.bbs_thread_cd = bwd.bbs_thread_cd " +
			"AND bft.bbs_category_cd = bwd.bbs_category_cd " +
			"WHERE bth.company_cd = /*companyCd*/ " +
			"AND bft.ha_user_id = /*haUserId*/ " +
			"GROUP BY bth.bbs_thread_name,bth.bbs_thread_cd,bth.bbs_latest_res_date,bft.bbs_category_cd " +
			"ORDER BY bth.bbs_thread_cd ASC "
	)
	@Arguments( { "companyCd", "haUserId" } )
	public 	List<BbsFavoriteThreadDto> selectAllByComAndUserMob(int companyCd, String haUserId);
	
	/**
	 * お気に入り掲示板 - モバイル(カテゴリー別)
	 * @author shimajiri;2010/05/26
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT bth.bbs_thread_name AS bbsFavoriteThreadName,bth.bbs_thread_cd ,COALESCE( MAX (bwd.bbs_write_data_cd),0) AS bbsThreadNumber " +
			"FROM bbs_favorite_thread AS bft " +
			"LEFT OUTER JOIN bbs_thread AS bth " +
			"ON bft.company_cd = bth.company_cd " +
			"AND bft.bbs_thread_cd = bth.bbs_thread_cd " +
			"AND bft.bbs_category_cd = bth.bbs_category_cd " +
			"LEFT OUTER JOIN bbs_write_data AS bwd " +
			"ON bft.company_cd = bwd.company_cd " +
			"AND bft.bbs_thread_cd = bwd.bbs_thread_cd " +
			"AND bft.bbs_category_cd = bwd.bbs_category_cd " +
			"WHERE bth.company_cd = /*companyCd*/ " +
			"AND bft.ha_user_id = /*haUserId*/ " +
			"AND bft.bbs_category_cd = /*bbsCategoryCd*/ " +
			"GROUP BY bth.bbs_thread_name,bth.bbs_thread_cd,bth.bbs_latest_res_date " +
			"ORDER BY bth.bbs_thread_cd ASC "
	)
	@Arguments( { "companyCd", "haUserId" ,"bbsCategoryCd" } )
	public 	List<BbsFavoriteThreadDto> selectAllByBbsCategoryMob(int companyCd, String haUserId,long bbsCategoryCd);

	/**
	 * 
	 * @return
	 */
	public BbsFavoriteThreadDto[] selectAll();

	/**
	 * 
	 * @param companyCd
	 * @param haUserId
	 * @param bbsCategoryCd
	 * @param bbsThreadCd
	 * @return
	 */
	@Arguments( { "company_cd", "ha_user_id", "bbs_category_cd",
			"bbs_thread_cd" })
	public BbsFavoriteThreadDto selectById(int companyCd, String haUserId,
			long bbsCategoryCd, long bbsThreadCd);

	/**
	 * 
	 * @param dto
	 * @return
	 */
	public int insert(BbsFavoriteThreadDto dto);

	/**
	 * 
	 * @param dto
	 * @return
	 */
	public int update(BbsFavoriteThreadDto dto);

	/**
	 * 
	 * @param dto
	 * @return
	 */
	public int delete(BbsFavoriteThreadDto dto);

}
