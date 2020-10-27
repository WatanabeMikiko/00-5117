/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.MailProAppDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * ジョイントメールアプリテーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MailProAppDto.class)
public interface MailProAppDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<MailProAppDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	@Sql(
			"SELECT" +
				"* " +
			"FROM " +
				"mail_pro_app " +
			"WHERE " +
				"company_cd = /*companyCd*/ and mpa_no = /*mpaNo*/"
		)
	@Arguments( { "companyCd", "mpaNo" })
	public MailProAppDto selectById(int companyCd, Integer mpaNo);

	/**
	 * 会社コードで取得
	 * @return
	 */
	@Sql(
			"SELECT" +
				"* " +
			"FROM " +
				"mail_pro_app " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"/*IF mpaCompDelFlg != null*/AND mpa_comp_del_flg = /*mpaCompDelFlg*//*END*/ " +
			"ORDER BY " +
				"mpa_no "
		)
	@Arguments( { "companyCd", "mpaCompDelFlg" })
	public List<MailProAppDto> selectByCompany(Integer companyCd, Boolean mpaCompDelFlg );



	/**
	 * メールアプリ番号シーケンスカレント取得
	 * @return
	 * @author ootsubo
	 */
	@Sql("SELECT CURRVAL('mail_pro_app_mpa_no_seq') AS SEQ")
	public int getCurrvalMpaNoCdSeq();

	/**
	 * メールアドレスによる件数
	 * @param dto
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"mail_pro_app " +
			"WHERE " +
				"company_cd != /*companyCd*/ "  +
				"AND " +
				"mpa_mail_address = /*mpaMailAddress*/ " +
				"AND " +
				"mpa_comp_del_flg = false "
			)
	@Arguments( {"companyCd", "mpaMailAddress"})
	public int selectByAddress( Integer companyCd, String mpaMailAddress );

	/**
	 * ユーザごとのアプリ参照権限による取得
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"mpa.*, " +
				"mu.disp_order as mpaDispOrder " +
			"FROM " +
				"mail_pro_app mpa " +
				"JOIN mpa_user mu on mpa.mpa_no = mu.mpa_no AND mu.ha_user_id = /*haUserId*/ " +
			"WHERE " +
				"mpa.company_cd = /*companyCd*/ "  +
				"/*IF targetLimitFrom != null*/AND mu.disp_order >= /*targetLimitFrom*//*END*/ " +
				"/*IF targetLimitTo != null*/AND mu.disp_order <= /*targetLimitTo*//*END*/ " +
				"AND " +
				"mpa_comp_del_flg = false " +
			"ORDER BY " +
				"mu.disp_order asc, mpa.mpa_no asc "
			)
	@Arguments( {"companyCd", "haUserId", "targetLimitFrom", "targetLimitTo" } )
	public List<MailProAppDto> selectByUserAuth( Integer companyCd, String haUserId, Integer targetLimitFrom, Integer targetLimitTo );

//	/**
//	 * POP3サーバ名リストを取得
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"pop3_server " +
//			"FROM " +
//				"mail_pro_app " +
//			"GROUP BY " +
//				"pop3_server "
//			)
//	@Arguments( {"pop3Server"})
//	public List<String> selectPop3ServerList();
//
//	/**
//	 * POP3サーバ名単位で取得
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"* " +
//			"FROM " +
//				"mail_pro_app " +
//			"WHERE " +
//				"pop3_server = /*pop3Server*/ "
//			)
//	@Arguments( {"pop3Server"})
//	public List<MailProAppDto> selectByPop3Server( String pop3Server );

	/**
	 * 最終受信UIDで取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"mail_pro_app " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpa_latest_rec_uid = /*mpaLatestRecUid*/ "
		)
	@Arguments( { "companyCd", "mpaNo", "mpaLatestRecUid" })
	public int selectCntByLatestRecUid(Integer companyCd, Integer mpaNo, String mpaLatestRecUid );

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("mpaNo")
	public int insert(MailProAppDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(MailProAppDto dto);

	/**
	 * 最終受信メール情報更新
	 * @param dto
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"mail_pro_app " +
			"SET " +
				"mpa_latest_rec_idx = /*lastIdx*/, " +
				"mpa_latest_rec_uid = /*lastUid*/, " +
				"mpa_latest_receive = /*mpaLatestReceive*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ "
			)
	@Arguments( {"companyCd", "mpaNo", "lastIdx", "lastUid", "mpaLatestReceive"})
	public int updateLatestRecInfo( Integer companyCd, Integer mpaNo, Integer lastIdx, String lastUid, Timestamp mpaLatestReceive );

	/**
	 * 削除フラグの更新
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"mail_pro_app " +
			"SET " +
				"mpa_comp_del_flg = true " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpa_comp_del_flg = false "
			)
	@Arguments({ "companyCd", "mpaNo" })
	public int updateCompDelFlg( Integer companyCd, Integer mpaNo );

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(MailProAppDto dto);

	/**
	 * 会社コードによる削除
	 * @param dto
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"DELETE FROM " +
				"mail_pro_app " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments( {"companyCd"})
	public int deleteByCompanyCd(Integer companyCd);
}
