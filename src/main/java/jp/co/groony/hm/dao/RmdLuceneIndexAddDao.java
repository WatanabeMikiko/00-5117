/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.RmdLuceneIndexAddDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 受信メールluceneインデックス作成予定データTBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=RmdLuceneIndexAddDto.class)
public interface RmdLuceneIndexAddDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<RmdLuceneIndexAddDto> selectAll();
	
	/**
	 * 会社コード・アプリ番号による検索
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"rmd_lucene_index_add " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"upd_kbn = /*updKbn*/ "
			)
	@Arguments( { "companyCd", "mpaNo", "updKbn" })
	public List<RmdLuceneIndexAddDto> selectByMpaNo(Integer companyCd, Integer mpaNo, String updKbn);

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param mpaNo
	 * @param rmdNo
	 * @return
	 */
	@Arguments( { "company_cd", "mpa_no", "rmd_no" })
	public RmdLuceneIndexAddDto selectById(Integer companyCd, Integer mpaNo,
			Integer rmdNo);
	
	/**
	 * 会社コード・アプリ番号・フォルダ番号・格納フォルダ名で一覧取得
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"rmd_lucene_index_add " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpf_no = /*mpfNo*/ " +
				"AND " +
				"storage_recv_name = /*storageRecvName*/ " +
			"ORDER BY " +
				"rmd_no ASC "
			)
	@Arguments( { "companyCd", "mpaNo", "mpfNo", "storageRecvName" })
	public List<RmdLuceneIndexAddDto> selectByStorageFolderNameOnMpf( Integer companyCd, Integer mpaNo, Integer mpfNo, String storageRecvName );
	
	/**
	 * 会社コード・アプリ番号・フォルダ番号・格納フォルダ名でグループ化して一覧取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"company_cd, mpa_no, mpf_no, storage_recv_name " +
			"FROM " +
				"rmd_lucene_index_add " +
			"GROUP BY " +
				"company_cd, mpa_no, mpf_no, storage_recv_name " +
			"ORDER BY " +
				"company_cd, mpa_no, mpf_no "
			)
	public List<RmdLuceneIndexAddDto> selectOnGroupStorageFolder();

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(RmdLuceneIndexAddDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(RmdLuceneIndexAddDto dto);

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(RmdLuceneIndexAddDto dto);

	/**
	 * 会社コード・アプリ番号による削除
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"rmd_lucene_index_add " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ "
			)
	@Arguments( { "companyCd", "mpaNo" })
	public int deleteByMpaNo(Integer companyCd, Integer mpaNo);
	
	/**
	 * 会社コード・アプリ番号・フォルダ番号・格納フォルダ名による削除
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"rmd_lucene_index_add " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpf_no = /*mpfNo*/ " +
				"AND " +
				"storage_recv_name = /*storageRecvName*/ "
			)
	@Arguments( { "companyCd", "mpaNo", "mpfNo", "storageRecvName" })
	public int deleteByStorageFolderName( Integer companyCd, Integer mpaNo, Integer mpfNo, String storageRecvName );
}
