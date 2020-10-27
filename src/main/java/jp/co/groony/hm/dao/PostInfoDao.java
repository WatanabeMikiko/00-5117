package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.PostInfoDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
* 投稿情報dao
* @author sekihara
*/
@S2Dao(bean=PostInfoDto.class)
public interface PostInfoDao {

	/**
	 * 全件検索
	 * @return
	 */
	public PostInfoDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @return
	 */
	@Arguments({ "company_cd", "post_id" })
	public PostInfoDto selectById(Integer companyCd, Integer postId);
	
	/**
	 * 投稿IDシーケンスを取得する
	 * @return
	 */
	@Sql( "SELECT NEXTVAL('post_info_post_id_seq') AS seq")
	public Integer getNextvalPostIdSeq();

	/**
	 * 投稿IDシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('post_info_post_id_seq') AS SEQ")
	public Integer getCurrvalPostIdSeq();
	
	/**
	 * 投稿IDによる投稿情報件数取得
	 * @param companyCd
	 * @param postId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"post_info " +
			"WHERE " +
				"company_cd=/*companyCd*/ AND post_id =/*postId*/  "
			)
	@Arguments( {"companyCd","postId"})
	public int selectCntByid(Integer companyCd, Integer postId);
	
	/**
	 * 投稿情報取得(リンクスフィード用)
	 * @param companyCd
	 * @param posttype
	 * @param targetYear
	 * @param postUserId
	 * @param limit
	 * @param offset
	 * @param postId
	 * @return
	 */
	@Sql(
			"SELECT \r\n"+
			"	pi.* \r\n"+
			"	, hu.ha_user_name \r\n"+
			"	, hu.ha_user_image \r\n"+
			"	, hu.ha_user_data_dir \r\n"+
			"FROM post_info pi \r\n"+

			"INNER JOIN hansoku_user hu \r\n" + 
			"ON hu.company_cd = pi.company_cd \r\n" + 
			"AND hu.ha_user_id = pi.reg_user \r\n" +

			"WHERE pi.tenpo_group_no IN /*tenpoGroupCd*/(1, 2) \r\n"+
			"AND pi.company_cd = /*companyCd*/ AND pi.post_type =/*posttype*/ \r\n"+
			"/*IF targetYear != null*/AND EXTRACT(YEAR FROM pi.reg_date) = /*targetYear*/ \r\n/*END*/ " +
			"/*IF postUserId != null*/AND pi.reg_user = /*postUserId*/ \r\n/*END*/ " +
			"/*IF postId != null*/AND pi.post_id = /*postId*/ \r\n/*END*/ " +

			"ORDER BY pi.reg_date DESC \r\n"+
			"/*IF limit != null*/LIMIT /*limit*/ \r\n/*END*/ " +
			"/*IF offset != null*/OFFSET /*offset*//*END*/ " 
			)
	@Arguments( {"tenpoGroupCd","companyCd","posttype","targetYear","postUserId","limit","offset","postId"})
	public List<PostInfoDto> selectByTenpoGroup(Integer[] tenpoGroupCd,Integer companyCd, String posttype, Integer targetYear, String postUserId, Integer limit, Integer offset, Integer postId);
	
	/**
	 * 様々な条件(6種)投稿情報取得(投稿日で並び替え)
	 * @param companyCd
	 * @param posttype
	 * @param targetYear
	 * @param postUserId
	 * @param limit
	 * @param offset
	 * @param postId
	 * @return
	 */
	@Sql(
			"SELECT \r\n" +
				"pi.* \r\n" +
				", hu.ha_user_name \r\n" +
				", hu.ha_user_image \r\n"+
				", hu.ha_user_data_dir \r\n"+
			"FROM post_info pi \r\n" +

			"INNER JOIN hansoku_user hu \r\n" + 
			"ON hu.company_cd = pi.company_cd \r\n" + 
			"AND hu.ha_user_id = pi.reg_user \r\n" +

			"WHERE pi.company_cd=/*companyCd*/ AND pi.post_type =/*posttype*/ \r\n"+
			"/*IF targetYear != null*/AND EXTRACT(YEAR FROM pi.reg_date) = /*targetYear*/ \r\n/*END*/ " +
			"/*IF postUserId != null*/AND pi.reg_user = /*postUserId*/ \r\n/*END*/ " +
			"/*IF postId != null*/AND pi.post_id = /*postId*/ \r\n/*END*/ " +

			"ORDER BY pi.reg_date DESC \r\n"+
			"/*IF limit != null*/LIMIT /*limit*/ \r\n/*END*/ " +
			"/*IF offset != null*/OFFSET /*offset*//*END*/ " 
			)
	@Arguments( {"companyCd","posttype","targetYear","postUserId","limit","offset","postId"})
	public List<PostInfoDto> selectByVarious(Integer companyCd, String posttype, Integer targetYear, String postUserId, Integer limit, Integer offset, Integer postId);
	
	/**
	 * 様々な条件(6種)投稿情報取得(並び替えなし)
	 * @param companyCd
	 * @param posttype
	 * @param targetYear
	 * @param postUserId
	 * @param limit
	 * @param offset
	 * @param postId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"post_info " +
			"WHERE " +
				"company_cd=/*companyCd*/ AND post_type =/*posttype*/  "+
				"AND (CURRENT_TIMESTAMP > release_date OR release_date IS NULL) "+ 
				"/*IF targetYear != null*/AND EXTRACT(YEAR FROM reg_date) = /*targetYear*//*END*/ " +
				"/*IF postUserId != null*/AND reg_user = /*postUserId*//*END*/ " +
				"/*IF postId != null*/AND post_id = /*postId*//*END*/ " +
				"/*IF limit != null*/LIMIT /*limit*//*END*/ " +
				"/*IF offset != null*/OFFSET /*offset*//*END*/ " 
			)
	@Arguments( {"companyCd","posttype","targetYear","postUserId","limit","offset","postId"})
	public List<PostInfoDto> selectByVarious2(Integer companyCd, String posttype, Integer targetYear, String postUserId, Integer limit, Integer offset, Integer postId);
	
	/**
	 * コメント情報取得
	 * @param companyCd
	 * @param postOwnerId
	 * @return
	 */
	@Sql(
			"SELECT \r\n" +
				"pi.*  \r\n" +
				", hu.ha_user_name \r\n" +
				", hu.ha_user_image \r\n"+
				", hu.ha_user_data_dir \r\n"+
			"FROM post_info pi \r\n" +

			"INNER JOIN hansoku_user hu \r\n" + 
			"ON hu.company_cd = pi.company_cd \r\n" + 
			"AND hu.ha_user_id = pi.reg_user \r\n" +

			"WHERE pi.company_cd=/*companyCd*/ AND pi.post_type = '3' AND pi.post_owner_id =/*postOwnerId*/ \r\n"
			)
	@Arguments( {"companyCd","postOwnerId"})
	public List<PostInfoDto> selectCommentByPostOwnerId(Integer companyCd, Integer postOwnerId);
	
	/**
	 * 会員の所属店舗ニュースフィードの情報を抽出する
	 * @param companyCd
	 * @param kokyakuCd
	 * @param limit
	 * @param offset
	 * @param postId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"T1.reg_date AS reg_date, T1.tenpo_group_name AS tenpo_group_name,T1.post_title AS post_title, T1.post_body AS post_body ,T1.post_id AS post_id " +
			"FROM "+ 
				"(SELECT pi1.reg_date, pi1.post_title, pi1.post_body ,pi1.post_id, pi1.release_date, hu1.tenpo_group_no,tg1.tenpo_group_name FROM post_info pi1 "+
					"INNER JOIN hansoku_user hu1 "+
					"ON  hu1.company_cd = pi1.company_cd "+ 
				    "AND hu1.ha_user_id = pi1.reg_user "+
				    "INNER JOIN tenpo_group tg1 "+
					"ON  tg1.tenpo_group_no = hu1.tenpo_group_no " +
					"WHERE pi1.post_type='4' ) T1 "+
			"INNER JOIN "+
				"(SELECT DISTINCT(tgm1.tenpo_group_no) FROM (SELECT company_cd,office_cd FROM kokyaku_office_mapping WHERE company_cd=/*companyCd*/ AND kokyaku_cd=/*kokyakuCd*/) kom1 "+
					"INNER JOIN tenpo_group_mapping tgm1 "+
					"ON kom1.company_cd = tgm1.company_cd "+ 
					"AND kom1.office_cd = tgm1.office_cd "+
					"INNER JOIN tenpo_group tg2 "+
					"ON  tg2.tenpo_group_no = tgm1.tenpo_group_no) T2 "+
			 "ON T1.tenpo_group_no=T2.tenpo_group_no "+	
			 "WHERE (CURRENT_TIMESTAMP > T1.release_date OR release_date IS NULL) "+ 
			 "/*IF targetYear != null*/AND EXTRACT(YEAR FROM T1.reg_date) = /*targetYear*//*END*/ " +
			 "/*IF postId != null*/AND T1.post_id = /*postId*//*END*/ " +
			 "ORDER BY T1.post_id " +
			 "/*IF limit != null*/LIMIT /*limit*//*END*/ " +
			 "/*IF offset != null*/OFFSET /*offset*//*END*/ " 
			)
	@Arguments( {"companyCd","kokyakuCd","targetYear","limit","offset","postId"})
	public List<PostInfoDto> selectNewsFeedByKokyaku(Integer companyCd, Integer kokyakuCd,Integer targetYear,Integer limit, Integer offset, Integer postId);
	
	/**
	 * 指定店舗グループニュースフィードの情報を抽出する
	* @param companyCd
	 * @param posttype
	 * @param targetYear
	 * @param postUserId
	 * @param limit
	 * @param offset
	 * @param postId
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	T1.reg_date AS reg_date, T1.tenpo_group_name AS tenpo_group_name,T1.post_title AS post_title, T1.post_body AS post_body, T1.post_id AS post_id " +
			"FROM "+ 
				"(SELECT pi1.reg_date, pi1.post_title, pi1.post_body ,pi1.post_id, pi1.release_date, hu1.tenpo_group_no,tg1.tenpo_group_name FROM post_info pi1 "+
					"INNER JOIN hansoku_user hu1 "+
					"ON  hu1.company_cd = pi1.company_cd "+ 
				    "AND hu1.ha_user_id = pi1.reg_user "+
				    "INNER JOIN tenpo_group tg1 "+
					"ON  tg1.tenpo_group_no = hu1.tenpo_group_no " +
					"WHERE pi1.post_type='4' ) T1 "+
			"INNER JOIN "+
				"(SELECT tgm1.tenpo_group_no FROM tenpo_group_mapping tgm1 "+
				    "WHERE office_cd=/*officeCd*/) T2 "+
			 "ON T1.tenpo_group_no=T2.tenpo_group_no "+
			 "WHERE (CURRENT_TIMESTAMP > T1.release_date OR release_date IS NULL) "+ 
			 "/*IF targetYear != null*/AND EXTRACT(YEAR FROM T1.reg_date) = /*targetYear*//*END*/ " +
			 "/*IF postId != null*/AND T1.post_id = /*postId*//*END*/ " +
			 "ORDER BY T1.post_id " +
			 "/*IF limit != null*/LIMIT /*limit*//*END*/ " +
			 "/*IF offset != null*/OFFSET /*offset*//*END*/ "

			)
	@Arguments( {"companyCd","targetYear","limit","offset","postId","officeCd"})
	public List<PostInfoDto> selectNewsFeedByTenpoGroup(Integer companyCd , Integer targetYear, Integer limit, Integer offset, Integer postId,Integer officeCd);
	
	/**
	 * プレスリリース取得日時より後に投稿されたプレスリリースの件数
	 * @param companyCd
	 * @param postOwnerId
	 * @return
	 */
	@Sql(
			"SELECT \r\n" +
				"COUNT(1) \r\n" +
			"FROM post_info pi \r\n" +

			"INNER JOIN hansoku_user hu \r\n" + 
			"ON hu.company_cd = pi.company_cd \r\n" + 
			"AND hu.ha_user_id = pi.reg_user \r\n" + 

			"WHERE pi.company_cd=/*companyCd*/ AND pi.post_type = '1' \r\n" +
			"/*IF prGetDatetime != null*/AND pi.reg_date > /*prGetDatetime*/ \r\n/*END*/"
			)
	@Arguments( {"companyCd","prGetDatetime"})
	public int selectPressReleaseCnt(Integer companyCd, Timestamp prGetDatetime);
	
	


	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(PostInfoDto postInfo);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(PostInfoDto postInfo);
	
	/**
	 * 投稿情報タグ更新<BR/>
	 * <BR/>
	 *
	 * @param companyCd		会社コード
	 * @param postId	投稿ID
	 * @param postTagId	　投稿タグID
	 * @param userId	　投稿ユーザ
	 * @return
	 *
	 */
	@Sql(
		"UPDATE post_info " +
		"SET " +
		"post_tag_id = /*postTagId*/, " +
		"upd_user = /*userId*/, " +
		"upd_date = CURRENT_TIMESTAMP " +
		"WHERE company_cd=/*companyCd*/ AND post_id =/*postId*/"
		)
	@Arguments({ "companyCd", "postId","postTagId","userId"})
	public int updatePostInfoTag(Integer companyCd, Integer postId, String postTagId, String userId);
	
	/**
	 * 投稿情報本文更新<BR/>
	 * <BR/>
	 *
	 * @param companyCd		会社コード
	 * @param postId	投稿ID
	 * @param postBody　投稿本文
	 * @param userId	　投稿ユーザ
	 * @return
	 *
	 */
	@Sql(
		"UPDATE post_info " +
		"SET " +
		"post_body=/*postBody*/, " +
		"upd_user=/*userId*/, " +
		"upd_date = CURRENT_TIMESTAMP " +
		"WHERE company_cd=/*companyCd*/ AND post_id =/*postId*/"
		)
	@Arguments({ "companyCd", "postId","postBody","userId"})
	public int updatePostInfoBody(Integer companyCd, Integer postId, String postBody, String userId);


	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(PostInfoDto postInfo);
	
	/**
	 * 投稿情報削除<BR/>
	 * <BR/>
	 *
	 * @param companyCd		会社コード
	 * @param postId	投稿ID
	 * @return
	 *
	 */
	@Sql(
		"DELETE FROM post_info " +
		"WHERE (company_cd = /*companyCd*/ AND post_id = /*postId*/) OR (company_cd = /*companyCd*/ AND post_owner_id = /*postId*/)"
		)
	@Arguments({ "companyCd", "postId","postBody","userId"})
	public int deletePostInfo(Integer companyCd, Integer postId);

}
