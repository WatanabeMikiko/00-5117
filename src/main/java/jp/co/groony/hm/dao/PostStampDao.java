package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PostStampDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
* 投稿スタンプdao
* @author sekihara
*/
@S2Dao(bean=PostStampDto.class)
public interface PostStampDao {

	/**
	 * 全件検索
	 * @return
	 */
	public PostStampDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param postId
	 * @param stampType
	 * @param regUser
	 * @return
	 */
	@Arguments({ "company_cd", "post_id", "stamp_type", "reg_user" })
	public PostStampDto selectById(Integer companyCd, Integer postId, String stampType, String regUser);
	
	/**
	 * 投稿IDによる投稿情報件数取得
	 * @param companyCd
	 * @param postId
	 * @param stampType
	 * @param regUser
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"post_stamp " +
			"WHERE " +
				"company_cd=/*companyCd*/ AND post_id =/*postId*/ AND stamp_type =/*stamptype*/ AND reg_user = /*reguser*/ "
			)
	@Arguments({ "companyCd", "postId", "stampType", "regUser" })
	public int selectCntByid(Integer companyCd, Integer postId, String stampType, String regUser);
	
	/**
	 * 投稿スタンプ種ごとのスタンプ数
	 * @param companyCd
	 * @param regUser
	 * @param postId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"stamp_type, COUNT(*) AS stamp_count," +
			    "COALESCE(SUM(CASE WHEN reg_user=/*regUser*/ THEN 1 ELSE 0 END), 0) AS post_user_stamp "+
			"FROM post_stamp " +
			"WHERE post_id = /*postId*/ AND company_cd = /*companyCd*/ " +
			"GROUP BY stamp_type "
			)
	@Arguments({"companyCd" ,"regUser","postId"})
	public List<PostStampDto> selectStampCntByid(Integer companyCd ,String regUser,Integer postId);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(PostStampDto postStamp);

	
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(PostStampDto postStamp);
	

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(PostStampDto postStamp);
	
	/**
	 * 投稿スタンプ削除<BR/>
	 * <BR/>
	 *
	 * @param companyCd	
	 * @param postId
	 * @param stamptype
	 * @param reguser
	 * @return
	 *
	 */
	@Sql(
		"DELETE FROM post_stamp " +
		"WHERE company_cd=/*companyCd*/ AND post_id =/*postId*/ AND stamp_type =/*stamptype*/ AND reg_user =/*reguser*/"
		)
	@Arguments({ "companyCd", "postId","stamptype","reguser"})
	public int deletePostStamp(Integer companyCd, Integer postId, String stamptype, String reguser);

}
