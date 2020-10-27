package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.BbsWriteDataDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=BbsWriteDataDto.class)
public interface BbsWriteDataDao {

	/**
	 * スレッドごとによる最大書き込み番号取得
	 * @param companyCd
	 * @param categoryCd
	 * @param threadCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"max(bbs_write_data_cd) " +
			"FROM " +
				"bbs_write_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"bbs_category_cd = /*categoryCd*/ " +
			"AND " +
				"bbs_thread_cd = /*threadCd*/ "
			)
	@Arguments( { "companyCd","categoryCd","threadCd" })
	public Long selectMaxNo( Integer companyCd, Long categoryCd, Long threadCd );		
	
	
	/**
	 * スレッドごとによる書き込み件数取得
	 * @param companyCd
	 * @param categoryCd
	 * @param threadCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(bbs_write_data_cd) " +
			"FROM " +
				"bbs_write_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"bbs_category_cd = /*categoryCd*/ " +
			"AND " +
				"bbs_thread_cd = /*threadCd*/ "
			)
	@Arguments( { "companyCd","categoryCd","threadCd" })
	public Long selectMaxCount( Integer companyCd, Long categoryCd, Long threadCd );			
	
	
	/**
	 * レス内容表示用
	 * @param companyCd
	 * @param bbsCategoryCd
	 * @param bbsThreadCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"bbs_write_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " + 
			"AND " +
				"bbs_category_cd = /*categoryCd*/ " +
			"AND " +
				"bbs_thread_cd = /*threadCd*/ " +
			"ORDER BY bbs_write_data_cd ASC"			
	)
	@Arguments( {"companyCd","categoryCd","threadCd"} )
	public List<BbsWriteDataDto> selectAllDisplayFormat(Integer companyCd, Long categoryCd, Long threadCd);	
	
	
	/**
	 * 親テーブル削除時
	 * @param companyCd
	 * @param bbsCategoryCd
	 * @return
	 */
	@Sql(
			"DELETE " +
			"FROM " +
				"bbs_write_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"bbs_category_cd = /*bbsCategoryCd*/ " 
	)
	@Arguments( { "company_cd","bbs_category_cd" } )
	public 	int deleteAllByCoAndCateogry(int companyCd, long bbsCategoryCd);	
	
	/**
	 * 
	 * @return
	 */
	public BbsWriteDataDto[] selectAll();

	/**
	 * 
	 * @param companyCd
	 * @param bbsCategoryCd
	 * @param bbsThreadCd
	 * @param bbsWriteDataCd
	 * @return
	 */
	@Arguments( { "company_cd", "bbs_category_cd", "bbs_thread_cd",
			"bbs_write_data_cd" })
	public BbsWriteDataDto selectById(int companyCd, long bbsCategoryCd,
			long bbsThreadCd, Long bbsWriteDataCd);
	
	/**
	 * 削除フラグがfalse(削除されていないスレッド）のみ取得
	 * @author shimajiri;2010/05/28
	 * @param companyCd
	 * @param bbsCategoryCd
	 * @param bbsThreadCd
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM bbs_write_data " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND bbs_category_cd = /*bbsCategoryCd*/ " +
			"AND bbs_thread_cd = /*bbsThreadCd*/ " +
			"AND bbs_write_del_flg = false " +
			"AND bbs_write_data_cd BETWEEN /*startCd*/ AND /*endCd*/ " +
			"ORDER BY bbs_write_data_cd "
	)
	@Arguments( { "companyCd", "bbsCategoryCd", "bbsThreadCd" ,"startCd","endCd"})
	public List<BbsWriteDataDto> selectResToMob(int companyCd, long bbsCategoryCd,long bbsThreadCd,long startCd,long endCd);

	/**
	 * 
	 * @param dto
	 * @return
	 */
	public int insert(BbsWriteDataDto dto);

	/**
	 * 
	 * @param dto
	 * @return
	 */
	public int update(BbsWriteDataDto dto);

	/**
	 * 
	 * @param dto
	 * @return
	 */
	public int delete(BbsWriteDataDto dto);

}
