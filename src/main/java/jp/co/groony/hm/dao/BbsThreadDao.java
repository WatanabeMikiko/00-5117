package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.BbsThreadDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=BbsThreadDto.class)
public interface BbsThreadDao {

	/**
	 * 会社コードとカテゴリコードによる最大スレッド番号を取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"max(bbs_thread_cd) " +
			"FROM " +
				"bbs_thread " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"bbs_category_cd = /*categoryCd*/"
			)
	@Arguments( { "companyCd","categoryCd" })
	public long selectMaxNo( Integer companyCd, long categoryCd );		
	
	
	/**
	 * 
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"bt.*, bt.bbs_thread_name as lasted_bbs_threadName ,bc.bbs_category_name " + 
			"FROM " +
				"bbs_thread bt " +
				
			"LEFT JOIN " +
				"bbs_category bc " +
			"ON " +
				"bt.company_cd = bc.company_cd " +
			"AND " + 
				"bt.bbs_category_cd = bc.bbs_category_cd " +
			"WHERE " +
				"bt.company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"bt.bbs_latest_res_date DESC"
			
	)
	@Arguments( { "company_cd" } )
	public 	List<BbsThreadDto> selectAllByLastedResOrder(int companyCd);
	
	/**
	 * 
	 * @param companyCd
	 * @param categoryCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"bbs_thread " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"category_cd = /*categoryCd*/" +
			"ORDER BY " +
				"bbs_thread_cd ASC"
			
	)
	@Arguments( { "company_cd","category_cd" } )
	public 	List<BbsThreadDto> selectAllByCoAndCategory(int companyCd, long categoryCd);
	
	
	/**
	 * 
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*  " +
			"FROM " +
				"bbs_thread " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"ha_user_id = /*haUserId*/ " +
			"ORDER BY " +
				"bbs_thread_cd ASC"
	)
	@Arguments( { "company_cd","ha_user_id" } )
	public 	List<BbsThreadDto> selectAllByCoAndUser(int companyCd, String haUserId);
		
	/**
	 * 親テーブル削除時
	 * @param companyCd
	 * @param bbsCategoryCd
	 * @return
	 */
	@Sql(
			"DELETE " +
			"FROM " +
				"bbs_thread " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"bbs_category_cd = /*bbsCategoryCd*/ " 
	)
	@Arguments( { "company_cd","bbs_category_cd" } )
	public 	int deleteAllByCoAndCateogry(int companyCd, long bbsCategoryCd);
	

	
	/**
	 * モバイル - 新規投稿3件取得
	 * @author shimajiri;2010/05/26
	 * @param companyCd
	 * @return
	 */
	@Sql(	
			"SELECT bth.bbs_thread_name,bth.bbs_thread_cd ,COALESCE( MAX (bwd.bbs_write_data_cd),0) AS bbsNewWriteNumber,bth.bbs_category_cd " +
			"FROM bbs_thread AS bth LEFT OUTER JOIN bbs_write_data AS bwd " +
			"ON bth.company_cd = bwd.company_cd " +
			"AND bth.bbs_thread_cd = bwd.bbs_thread_cd " +
			"AND bth.bbs_category_cd =bwd.bbs_category_cd " +
			"WHERE bth.company_cd = /*companyCd*/ " +
			"GROUP BY bth.bbs_thread_name,bth.bbs_thread_cd,bth.bbs_latest_res_date,bth.bbs_category_cd " +
			"ORDER BY bth.bbs_latest_res_date DESC limit 3 "
	)
	@Arguments({"companyCd"})
	public List<BbsThreadDto> selectBYComMobNewBbs(final Integer companyCd);
	
	/**
	 * モバイル - 新規投稿3件取得(カテゴリー別)
	 * @author shimajiri;2010/05/26
	 * @param companyCd
	 * @return
	 */
	@Sql(	
			"SELECT bth.bbs_thread_name,bth.bbs_thread_cd ,COALESCE( MAX (bwd.bbs_write_data_cd),0) AS bbsNewWriteNumber,bth.bbs_category_cd " +
			"FROM bbs_thread AS bth LEFT OUTER JOIN bbs_write_data AS bwd " +
			"ON bth.company_cd = bwd.company_cd " +
			"AND bth.bbs_thread_cd = bwd.bbs_thread_cd " +
			"AND bth.bbs_category_cd =bwd.bbs_category_cd " +
			"WHERE bth.company_cd = /*companyCd*/ " +
			"AND bth.bbs_category_cd = /*bbsCategoryCd*/ " +
			"GROUP BY bth.bbs_thread_name,bth.bbs_thread_cd,bth.bbs_latest_res_date,bth.bbs_category_cd " +
			"ORDER BY bth.bbs_latest_res_date DESC limit 3 "
	)
	@Arguments({"companyCd","bbsCategoryCd"})
	public List<BbsThreadDto> selectBYComAndCategoryNewBbs(final Integer companyCd,final long bbsCategoryCd);

	/**
	 * 選択カテゴリー別スレッド一覧取得
	 * @author shimajiri;2010/08/21
	 * @param companyCd
	 * @param bbsCategoryCd
	 * @return
	 */
	@Sql(
			"SELECT bt.* " + 
			"FROM bbs_thread bt " +
			"LEFT JOIN bbs_category bc " +
			"ON bt.company_cd = bc.company_cd " +
			"AND bt.bbs_category_cd = bc.bbs_category_cd " +
			"WHERE bt.company_cd = /*companyCd*/ " +
			"AND bt.bbs_category_cd = /*bbsCategoryCd*/ " +
			"ORDER BY bt.bbs_latest_res_date DESC"
	)
	@Arguments( { "companyCd","bbsCategoryCd" } )
	public 	List<BbsThreadDto> selectByCoCdAndBbsCateCd(Integer companyCd,long bbsCategoryCd);

	/**
	 * 
	 * @return
	 */
	public BbsThreadDto[] selectAll();

	@Arguments( { "company_cd", "bbs_category_cd", "bbs_thread_cd" })
	public BbsThreadDto selectById(int companyCd, long bbsCategoryCd,
			Long bbsThreadCd);

	/**
	 * 主キーで削除
	 * @author shimajiri;2010/08/21
	 * @param companyCd
	 * @param bbsCategoryCd
	 * @param bbsThreadCd
	 * @return
	 */
	@Sql(
			"DELETE FROM bbs_thread " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND bbs_thread_cd = /*bbsThreadCd*/ " + 
			"AND bbs_category_cd = /*bbsCategoryCd*/ "
	)
	@Arguments({ "companyCd", "bbsCategoryCd", "bbsThreadCd" })
	public int deleteById(int companyCd, long bbsCategoryCd,Long bbsThreadCd);
	
	/**
	 * 
	 * @author shimajiri;2010/05/26
	 * @param dto
	 * @return
	 */
	public int insert(BbsThreadDto dto);
	/**
	 * 
	 * @author shimajiri;2010/05/26
	 * @param dto
	 * @return
	 */
	public int update(BbsThreadDto dto);

	/**
	 * 
	 * @author shimajiri;2010/05/26
	 * @param dto
	 * @return
	 */
	public int delete(BbsThreadDto dto);

}
