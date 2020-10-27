package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PostFilesDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 投稿ファイルDAO
 * @author k.sekihara
 *
 */
@S2Dao(bean=PostFilesDto.class)
public interface PostFilesDao {

	/**
	 * 全件検索
	 * @return
	 */
	public PostFilesDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param postType
	 * @param postId
	 * @param fileId
	 * @param dispOrder
	 * @return
	 */
	@Arguments({ "company_cd", "post_type", "post_id", "file_id", "disp_order" })
	public PostFilesDto selectById(Integer companyCd, String postType, Integer postId, Integer fileId, Integer dispOrder);
	/**
	 * 投稿IDによる検索
	 * @param companyCd
	 * @param postId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"post_files " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"post_type = '1' "+
				"AND " +
				"post_id = /*postId*/ "
			)
	@Arguments( { "companyCd", "postId" })
	public List<PostFilesDto> selectByPostId( Integer companyCd, Integer postId );

	/**
	 * メモリーズIDによる検索
	 * @param companyCd
	 * @param memId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"post_files " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"post_type = '2' "+
				"AND " +
				"post_id = /*memId*/ "+
			"ORDER BY file_id ASC"
			)
	@Arguments( { "companyCd", "memId" })
	public List<PostFilesDto> selectBymemId( Integer companyCd, Integer memId );

	/**
	 * メモリーズIDによる検索(メモリーズ背景)
	 * @param companyCd
	 * @param memId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"post_files " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"post_type = '8' "+
				"AND " +
				"post_id = /*memId*/ "+
				"AND " +
				"file_id = /*fileId*/ "+
			"ORDER BY file_id ASC"
			)
	@Arguments( { "companyCd", "memId", "fileId" })
	public PostFilesDto selectCoverBymemId( Integer companyCd, Integer memId, Integer fileId );

	/**
	 * ギャラリーIDによる検索
	 * @param companyCd
	 * @param postId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"post_files " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"post_type = '3' "+
				"AND " +
				"post_id = /*gyaId*/ " +
			"ORDER BY " +
				" disp_order, file_id"
			)
	@Arguments( { "companyCd", "gyaId" })
	public List<PostFilesDto> selectByGyaId( Integer companyCd, Integer gyaId );



	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(PostFilesDto postFilesDto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(PostFilesDto postFilesDto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(PostFilesDto postFilesDto);

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param postType
	 * @param postId
	 * @param fileId
	 * @param dispOrder
	 * @return
	 */
	@Sql(
		" SELECT " +
		"     * " +
		" FROM " +
		"     post_files pf1 " +
		" WHERE " +
		"     pf1.company_cd = /*companyCd*/ " +
		" AND pf1.post_type = /*postType*/ " +
		" AND pf1.post_id = /*postId*/ " +
		" AND pf1.file_id = /*fileId*/ " +
		" AND EXISTS( " +
		"         SELECT " +
		"             'X' " +
		"         FROM " +
		"             post_files pf2 " +
		"         GROUP BY " +
		"             pf2.company_cd " +
		"             ,pf2.post_type " +
		"             ,pf2.post_id " +
		"             ,pf2.file_id " +
		"         HAVING pf1.company_cd = pf2.company_cd " +
		"     AND pf1.post_type = pf2.post_type " +
		"     AND pf1.post_id = pf2.post_id " +
		"     AND pf1.file_id = pf2.file_id " +
		"     AND pf1.disp_order = MAX(pf2.disp_order) " +
		"     ) "
			)
	@Arguments( { "companyCd", "postType", "postId", "fileId" })
	public PostFilesDto selectByLatestData(Integer companyCd, String postType, Integer postId, Integer fileId);
	
	/**
	 * パーソナルファイルの検索(ファイルID)
	 * @param companyCd
	 * @param postType
	 * @param postId
	 * @param fileId
	 * @return
	 */
	@Sql(
		" SELECT " +
		"     * " +
		" FROM " +
		"     post_files " +
		" WHERE " +
		"     company_cd = /*companyCd*/ " +
		" AND post_type = /*postType*/ " +
		" AND file_id = /*fileId*/ "
			)
	@Arguments( { "companyCd","postType","fileId" })
	public PostFilesDto selectByFileIdDate(Integer companyCd, String postType ,Integer fileId);
	
	/**
	 * パーソナルファイルの検索(投稿者)
	 * @param companyCd
	 * @param postType
	 * @param regUser
	 * @return
	 */
	@Sql(
		" SELECT " +
		"     * " +
		" FROM " +
		"     post_files " +
		" WHERE " +
		"     company_cd = /*companyCd*/ " +
		" AND post_type = /*postType*/ " +
		" AND reg_user = /*regUser*/ "+
		"ORDER BY " +
		" disp_order, file_id"
			)
	@Arguments( { "companyCd","postType","regUser" })
	public List<PostFilesDto> selectByRegUser(Integer companyCd, String postType ,String regUser);
	
	/**
	 * 種々のIDによる検索
	 * @param companyCd
	 * @param postType
	 * @param postId
	 * @return
	 */
	@Sql(
		" SELECT " +
		"     * " +
		" FROM " +
		"     post_files " +
		" WHERE " +
		"     company_cd = /*companyCd*/ " +
		" AND post_type = /*postType*/ " +
		" AND post_id = /*postId*/ " +
		" ORDER BY disp_order "
			)
	@Arguments( { "companyCd","postType","postId" })
	public PostFilesDto selectByPostId2(Integer companyCd, String postType ,Integer postId);

	/**
	 * 表示順最大値取得
	 */
	@Sql(
			" SELECT " +
			"    MAX(pf1.disp_order) " +
			" FROM " +
			"     post_files pf1 " +
			" WHERE " +
			"     pf1.company_cd = /*companyCd*/ " +
			" AND pf1.post_type = /*postType*/ " +
			" AND pf1.post_id = /*postId*/ "
				)
	@Arguments( { "companyCd", "postType", "postId" })
	public int selectMaxDispOrder(Integer companyCd, String postType, Integer postId);
	
	/**
	 * 表示順最大値取得(パーソナルファイル)
	 */
	@Sql(
			" SELECT " +
			"     MAX(pf1.disp_order) " +
			" FROM " +
			"     post_files pf1 " +
			" WHERE " +
			"     pf1.company_cd = /*companyCd*/ " +
			" AND pf1.post_type = /*postType*/ " +
			" AND pf1.reg_user = /*regUser*/ "
				)
	@Arguments( { "companyCd", "postType", "regUser" })
	public int selectMaxDispOrder2(Integer companyCd, String postType, String regUser);


	/**
	 * ファイルIDシーケンスを取得する
	 * @return
	 */
	@Sql( "SELECT NEXTVAL('post_files_file_id_seq') AS seq")
	public Integer getNextvalFileIdSeq();

	/**
	 * ファイルIDシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('post_files_file_id_seq') AS SEQ")
	public Integer getCurrvalFileIdSeq();

}
