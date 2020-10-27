/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SmdLuceneIndexAddDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 送信メールluceneインデックス作成予定データTBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=SmdLuceneIndexAddDto.class)
public interface SmdLuceneIndexAddDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<SmdLuceneIndexAddDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param mpaNo
	 * @param smdNo
	 * @return
	 */
	@Arguments( { "company_cd", "mpa_no", "smd_no" })
	public SmdLuceneIndexAddDto selectById(Integer companyCd, Integer mpaNo,
			Integer smdNo);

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
				"smd_lucene_index_add " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"upd_kbn = /*updKbn*/ "
			)
	@Arguments( { "companyCd", "mpaNo", "updKbn" })
	public List<SmdLuceneIndexAddDto> selectByMpaNo(Integer companyCd, Integer mpaNo, String updKbn);
	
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
				"smd_lucene_index_add " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpf_no = /*mpfNo*/ " +
				"AND " +
				"storage_send_name = /*storageSendName*/ " +
			"ORDER BY " +
				"smd_no ASC "
			)
	@Arguments( { "companyCd", "mpaNo", "mpfNo", "storageSendName" })
	public List<SmdLuceneIndexAddDto> selectByStorageFolderNameOnMpf( Integer companyCd, Integer mpaNo, Integer mpfNo, String storageSendName );
	
	/**
	 * 会社コード・アプリ番号・フォルダ番号・格納フォルダ名でグループ化して一覧取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"company_cd, mpa_no, mpf_no, storage_send_name " +
			"FROM " +
				"smd_lucene_index_add " +
			"GROUP BY " +
				"company_cd, mpa_no, mpf_no, storage_send_name " +
			"ORDER BY " +
				"company_cd, mpa_no, mpf_no "
			)
	public List<SmdLuceneIndexAddDto> selectOnGroupStorageFolder();
	
/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(SmdLuceneIndexAddDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(SmdLuceneIndexAddDto dto);

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(SmdLuceneIndexAddDto dto);
	
	/**
	 * 会社コード・アプリ番号による削除
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"smd_lucene_index_add " +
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
				"smd_lucene_index_add " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpf_no = /*mpfNo*/ " +
				"AND " +
				"storage_send_name = /*storageSendName*/ "
			)
	@Arguments( { "companyCd", "mpaNo", "mpfNo", "storageSendName" })
	public int deleteByStorageFolderName( Integer companyCd, Integer mpaNo, Integer mpfNo, String storageSendName );
}
