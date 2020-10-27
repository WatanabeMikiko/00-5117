/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HaUserHelpDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 販促ユーザヘルプテーブルDAO
 * @author seo
 *
 */
@S2Dao(bean=HaUserHelpDto.class)
public interface HaUserHelpDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<HaUserHelpDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param helpDate
	 * @param helpOfficeCd
	 * @param haUserId
	 * @param helpNo
	 * @return
	 */
	@Arguments( { "company_cd", "help_date", "help_office_cd", "ha_user_id", "help_no" })
	public HaUserHelpDto selectById(Integer companyCd, Timestamp helpDate, Integer helpOfficeCd, String haUserId, Integer helpNo);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(HaUserHelpDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(HaUserHelpDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(HaUserHelpDto dto);

	/**
	 * 会社コードと販促ユーザIDで今日以降のヘルプ情報を検索
	 * @author kyoya
	 * @param companyCd			会社コード
	 * @param haUserId			販促ユーザID
	 * @param sortType			ソート条件
	 * @return
	 */
	@Sql(
			"SELECT " +
				"huh.*, " +
				"office.of_name," +
				"COALESCE(office.of_s_name, office.of_name) AS of_name_disp " +
			" FROM ha_user_help AS huh" +
			" INNER JOIN office ON office.office_cd = huh.help_office_cd" +
			" WHERE huh.company_cd = /*companyCd*/ " +
			" AND huh.ha_user_id = /*haUserId*/ " +
			" AND to_char(huh.help_date, 'yyyyMMdd') >= to_char(now(), 'yyyyMMdd')" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HELPDATE_ASC*/ ORDER BY huh.help_date ASC, huh.help_start_time ASC, huh.help_end_time ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HELPDATE_DESC*/ ORDER BY huh.help_date DESC, huh.help_start_time ASC, huh.help_end_time ASC/*END*/ " +
	        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_SORT_NO_ASC*/ ORDER BY office.of_sort_no ASC, office.office_cd ASC, huh.help_start_time ASC, huh.help_end_time ASC/*END*/ " +
	        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OF_SORT_NO_DESC*/ ORDER BY office.of_sort_no DESC, office.office_cd DESC, huh.help_start_time ASC, huh.help_end_time ASC/*END*/ "
	)
	@Arguments( { "companyCd", "haUserId", "sortType" })
	public List<HaUserHelpDto> selectAfter(Integer companyCd, String haUserId, String sortType);

	/**
	 * 指定されたキーの同日ヘルプ番号の最大値を検索
	 * @author kyoya
	 * @param companyCd			会社コード
	 * @param helpDate			ヘルプ日
	 * @param helpOfficeCd		ヘルプ店舗コード
	 * @param haUserId			販促ユーザID
	 * @return
	 */
	@Sql(
			"SELECT COALESCE(MAX(help_no), 0)" +
			" FROM ha_user_help" +
			" WHERE company_cd = /*companyCd*/" +
			" AND help_date = /*helpDate*/" +
			" AND help_office_cd = /*helpOfficeCd*/" +
			" AND ha_user_id = /*haUserId*/"
	)
	@Arguments({"companyCd", "helpDate", "helpOfficeCd", "haUserId"})
	public Integer selectMaxHelpNo(Integer companyCd, Timestamp helpDate, Integer helpOfficeCd, String haUserId);

	/**
	 * 指定されたキー・期間におけるヘルプ情報の件数を検索
	 * @author kyoya
	 * @param companyCd			会社コード
	 * @param helpDate			ヘルプ日
	 * @param haUserId			販促ユーザID
	 * @param helpStartTime		ヘルプ開始時刻
	 * @param helpEndTime		ヘルプ終了時刻
	 * @return
	 */
	@Sql(
			"SELECT COUNT(1)" +
			" FROM ha_user_help" +
			" WHERE company_cd = /*companyCd*/" +
			" AND help_date = /*helpDate*/" +
			" AND ha_user_id = /*haUserId*/" +
			" AND CAST(/*helpStartTime*/'10:00' AS TIME) - CAST(COALESCE(/*transitMinutes*/, 0) || ' minutes' AS INTERVAL)" +
			"  < help_end_time + CAST(COALESCE(transit_minutes, 0) || ' minutes' AS INTERVAL)" +
			" AND CAST(/*helpEndTime*/'10:00' AS TIME) + CAST(COALESCE(/*transitMinutes*/, 0) || ' minutes' AS INTERVAL)" +
			"  > help_start_time - CAST(COALESCE(transit_minutes, 0) || ' minutes' AS INTERVAL)"

	)
	@Arguments({"companyCd", "helpDate", "haUserId", "helpStartTime", "helpEndTime", "transitMinutes"})
	public Integer selectCountOverlap(Integer companyCd, Timestamp helpDate, String haUserId, Time helpStartTime, Time helpEndTime, Integer transitMinutes);

	/**
	 * 指定期間のヘルプ情報を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
			" SELECT " +
			"     company_cd " +
			"   , help_date " +
			"   , help_office_cd " +
			"   , ha_user_id " +
			"   , help_no " +
			"   , help_start_time " +
			"   , help_end_time " +
			"   , transit_minutes " +
			" FROM " +
			"   ha_user_help  " +
			" WHERE " +
			"   to_char(help_date, '" + HmConst.FORMAT_YYYYMMDD + "') " +
			"  BETWEEN to_char(cast(/*startDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "')  AND " +
			"  to_char(cast(/*endDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "')" +
			"   AND company_cd = /*companyCd*/  " +
			"   AND help_office_cd = /*officeCd*/ " +
			"   AND ha_user_id = /*haUserId*/ " +
			" ORDER BY  " +
			"  help_date ASC, help_start_time ASC, help_end_time ASC ")
	@Arguments({"companyCd", "officeCd", "haUserId", "startDate", "endDate"})
	public List<HaUserHelpDto> selectListByHelpDateTerm(Integer companyCd, Integer officeCd, String haUserId, Date startDate, Date endDate);

	/**
	 * 指定店舗のヘルプユーザのリストを取得する
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @param helpDate
	 * @return
	 */
	@Sql(
			" SELECT " +
			"     company_cd " +
			"   , help_date " +
			"   , help_office_cd " +
			"   , ha_user_id " +
			"   , help_no " +
			"   , help_start_time " +
			"   , help_end_time " +
			"   , transit_minutes " +
			" FROM " +
			"   ha_user_help  " +
			" WHERE " +
			"   company_cd = /*companyCd*/ " +
			"   AND to_char(help_date, '" + HmConst.FORMAT_YYYYMMDD + "') = to_char(cast(/*helpDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "')  " +
			"   AND help_office_cd = /*officeCd*/  " +
			"   AND ha_user_id = /*haUserId*/  " +
			" ORDER BY " +
			"   help_no ")
	@Arguments({"companyCd", "officeCd", "haUserId", "helpDate"})
	public List<HaUserHelpDto> selectListByHelpUser(Integer companyCd, Integer officeCd, String haUserId, Date helpDate);


	/**
	 * 他店舗に出ているヘルプユーザのリストを取得する
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @param helpDate
	 * @return
	 */
	@Sql(
			" SELECT " +
			"     company_cd " +
			"   , help_date " +
			"   , help_office_cd " +
			"   , ha_user_id " +
			"   , help_no " +
			"   , help_start_time " +
			"   , help_end_time " +
			"   , transit_minutes " +
			" FROM " +
			"   ha_user_help  " +
			" WHERE " +
			"   company_cd = /*companyCd*/ " +
			"   AND to_char(help_date, '" + HmConst.FORMAT_YYYYMMDD + "') = to_char(cast(/*helpDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "')  " +
			"   AND NOT help_office_cd = /*officeCd*/  " +
			"   AND ha_user_id = /*haUserId*/  " +
			" ORDER BY " +
			"   help_no ")
	@Arguments({"companyCd", "officeCd", "haUserId", "helpDate"})
	public List<HaUserHelpDto> selectListByOtherOfficeHelp(Integer companyCd, Integer officeCd, String haUserId, Date helpDate);
}
