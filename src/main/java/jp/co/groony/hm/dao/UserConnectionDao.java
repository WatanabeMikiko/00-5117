/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.UserConnectionDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * PKユーザログイン履歴TBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=UserConnectionDto.class)
public interface UserConnectionDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 */
	public List<UserConnectionDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param accessKey
	 * @param companyCd
	 * @param userId
	 * @return
	 */
	@Arguments( { "company_cd", "login_date" })
	public UserConnectionDto selectById(Integer companyCd, Timestamp loginDate);

	/**
	 * 会社単位の最新10件分のデータを取得
	 * @param companyCd
	 * @param loginDate
	 * @return
	 */
	@Sql(
			"SELECT " +
				"uc.*, " +
				"uc.ha_user_id AS loginUserId, " +
				"(SELECT hu.ha_user_name FROM hansoku_user hu WHERE hu.company_cd = /*companyCd*/ AND hu.ha_user_id = uc.ha_user_id ) loginUserName " +
			"FROM " +
				"user_connection uc " +
			"WHERE " +
				"uc.company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"uc.login_date DESC " +
			"OFFSET 0 LIMIT 10 "
			)
	@Arguments( { "companyCd" })
	public List<UserConnectionDto> selectNewLogByCompanyCd(Integer companyCd);

	/**
	 * 過去10件以前のデータを取得
	 * @param companyCd
	 * @param loginDate
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"user_connection " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"login_date DESC " +
			"OFFSET 10 "
			)
	@Arguments( { "companyCd" })
	public List<UserConnectionDto> selectOldLogByCompanyCd(Integer companyCd);

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 */
	public int insert(UserConnectionDto connection);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 */
	public int update(UserConnectionDto connection);

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 */
	public int delete(UserConnectionDto connection);

/*------------------------------------------------------------*/
/* ログイン情報保存cookie内文字列の操作(hansoku_userより複製) */
/*------------------------------------------------------------*/
	/**
	 * 会社＋担当者による検索（最新１件）
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"user_connection " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/ " +
			"ORDER BY " +
				"login_date DESC " +
			"OFFSET 0 LIMIT 1 "
			)
	@Arguments( { "companyCd", "haUserId" })
	public UserConnectionDto selectByCookieSaveInfo( Integer companyCd, String haUserId );

	/**
	 * ログイン情報保存cookie内文字列を更新
	 * （旧クッキー内文字列を条件にする）
	 * @param haLoginInfoCookieStr
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"user_connection " +
			"SET " +
				"ha_login_info_cookie_str = /*newStr*/ " +
			"WHERE " +
				"ha_login_info_cookie_str = /*oldStr*/ "
			)
	@Arguments( { "newStr", "oldStr" })
	public int updateCookieSaveInfoByRandStrReadOnly( String newStr, String oldStr );

	/**
	 * ログイン情報保存cookie内文字列を更新
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"user_connection " +
			"SET " +
				"ha_login_info_cookie_str = /*newStr*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/ "
			)
	@Arguments( { "newStr", "companyCd", "haUserId" })
	public int updateCookieSaveInfoByHaUserId( String newStr, Integer companyCd, String haUserId );
}
