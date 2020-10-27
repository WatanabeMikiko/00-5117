/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuMemberRankDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 会員ランクと顧客の紐付け
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=KokyakuMemberRankDto.class)
public interface KokyakuMemberRankDao {

	/**
	 * 主キーで取得
	 *
	 * @param companyCd			会社コード
	 * @param kokyakuCd			顧客コード
	 * @return
	 */
	@Sql(
			"select * from kokyaku_member_rank " +
			"where " +
			"company_cd = /*companyCd*/ " +
			"and kokyaku_cd = /*kokyakuCd*/ "
	)
	@Arguments( { "companyCd", "kokyakuCd" })
	public KokyakuMemberRankDto selectByKey(Integer companyCd, Integer kokyakuCd);

	/**
	 * 主キーで取得
	 * 削除されていないもの
	 *
	 * @param companyCd			会社コード
	 * @param kokyakuCd			顧客コード
	 * @return
	 */
	@Sql(
			"select mr.member_rank_name, mr.member_rank_limit_flg, mr.member_rank_notice_day, mr.member_rank_reservation_flg, " +
			"kmr.* " +
			"from kokyaku_member_rank kmr " +
			"inner join member_rank mr " +
			"on (mr.company_cd = kmr.company_cd and mr.member_rank_cd = kmr.member_rank_cd) " +
			"where " +
			"kmr.company_cd = /*companyCd*/ " +
			"and kmr.kokyaku_cd = /*kokyakuCd*/ " +
			"and kmr.delete_flag != true"
	)
	@Arguments( { "companyCd", "kokyakuCd" })
	public KokyakuMemberRankDto selectByKeyNoDelete(Integer companyCd, Integer kokyakuCd);


	/**
	 * @param kokyakuMemberRankDto
	 * @return
	 */
	public int insert(KokyakuMemberRankDto kokyakuMemberRankDto);

	/**
	 * @param kokyakuMemberRankDto
	 * @return
	 */
	public int update(KokyakuMemberRankDto kokyakuMemberRankDto);

	/**
	 * 有効期限が切れた顧客と下位ランク
	 */
	public static final String SELECT_RANK_LIMIT_OVER_KOKYAKU =
		"select " +

		"current_timestamp as mrdh_down_timestamp, " +
		"k.company_cd, " +
		"k.kokyaku_cd, " +
		"before_rank.member_rank_cd as mrdh_before_member_rank_cd, " +
		"before_rank.member_rank_name as mrdh_before_member_rank_name, " +
		"before_rank.member_rank_number as mrdh_before_member_rank_number, " +
		"k.rank_limit_start_date as mrdh_before_rank_limit_start_date, " +
		"k.rank_limit_end_date as mrdh_before_rank_limit_end_date, " +
		"after_rank.member_rank_cd as mrdh_after_member_rank_cd, " +
		"after_rank.member_rank_name as mrdh_after_member_rank_name, " +
		"after_rank.member_rank_number as mrdh_after_member_rank_number, " +

		//変更後のランクに有効期間がある場合は現ランクの期間を引き継ぐ（期間開始はランクダウン当日）
		"case when (after_rank.member_rank_cd is not null and after_rank.member_rank_limit_flg) then " +
		"  date_trunc('day', current_timestamp) " +
		"else " +
		"  null " +
		"end as mrdh_after_rank_limit_start_date, " +
		//変更後のランクに有効期間がある場合は現ランクの期間を引き継ぐ（期間終了はランクダウン当日+現ランクの期間日数）
		"case when (after_rank.member_rank_cd is not null and after_rank.member_rank_limit_flg) then " +
		"  cast(cast(current_timestamp as date)+(cast(rank_limit_end_date as date)-cast(rank_limit_start_date as date)) as timestamp) " +
		"else " +
		"  null " +
		"end as mrdh_after_rank_limit_end_date, " +

		"'" + HmConst.BATCH_SYSTEM_USERID + "', current_timestamp, '" + HmConst.BATCH_SYSTEM_USERID + "', current_timestamp  " +

		"from kokyaku_member_rank k " +

		//ダウンしたランク
		"inner join " +
		"(select " +
		"kmr.company_cd, " +
		"kmr.kokyaku_cd, " +
		"max(down_r.member_rank_number) as down_rank_number " +
		"from kokyaku_member_rank kmr " +

		//現在のランク
		"inner join member_rank mk " +
		"on (mk.company_cd = kmr.company_cd and mk.member_rank_cd = kmr.member_rank_cd) " +

		//現在からの下位ランク
		"left outer join member_rank down_r " +
		"on (down_r.company_cd = mk.company_cd and down_r.member_rank_number < mk.member_rank_number) " +

		"where " +
		"kmr.company_cd = /*companyCd*/ " +
		"and kmr.delete_flag != true " +
		"and mk.member_rank_limit_flg = true " +
		"and rank_limit_end_date is not null " +
		"and to_char(rank_limit_end_date, 'yyyymmdd') < to_char(current_timestamp, 'yyyymmdd') " +

		"group by kmr.company_cd, kmr.kokyaku_cd) down_rank " +
		"on (down_rank.company_cd = k.company_cd and down_rank.kokyaku_cd = k.kokyaku_cd) " +

		//変更前ランク
		"left outer join member_rank before_rank " +
		"on (before_rank.company_cd = k.company_cd and before_rank.member_rank_cd = k.member_rank_cd) " +
		//変更後ランク
		"left outer join member_rank after_rank " +
		"on (after_rank.company_cd = k.company_cd and after_rank.member_rank_number = down_rank.down_rank_number) " +

		"where k.delete_flag != true";


	/**
	 * 有効期間が切れた顧客のランクダウン
	 *
	 * @param companyCd			会社コード
	 * @return
	 */
	@Sql(
		"update kokyaku_member_rank set " +
		"member_rank_cd = rank_down_kokyaku.mrdh_after_member_rank_cd, " +
		"rank_limit_start_date = rank_down_kokyaku.mrdh_after_rank_limit_start_date, " +
		"rank_limit_end_date = rank_down_kokyaku.mrdh_after_rank_limit_end_date, " +
		"upd_user = '" + HmConst.BATCH_SYSTEM_USERID + "', " +
		"upd_date = current_timestamp " +
		"from ( " +

		SELECT_RANK_LIMIT_OVER_KOKYAKU +

		") as rank_down_kokyaku " +
		"where " +
		"rank_down_kokyaku.mrdh_after_member_rank_cd is not null " +
		"and kokyaku_member_rank.company_cd = rank_down_kokyaku.company_cd " +
		"and kokyaku_member_rank.kokyaku_cd = rank_down_kokyaku.kokyaku_cd "

	)
	@Arguments( { "companyCd" })
	public int updateRankDown(Integer companyCd);

	/**
	 * ランクダウンで現ランクより低ランクが無い顧客の会員ランク紐付けを削除
	 *
	 * @param companyCd			会社コード
	 * @return
	 */
	@Sql(
		"delete from kokyaku_member_rank " +
		"using ( " +

		SELECT_RANK_LIMIT_OVER_KOKYAKU +

		") as rank_down_kokyaku " +
		"where " +
		"rank_down_kokyaku.mrdh_after_member_rank_cd is null " +
		"and kokyaku_member_rank.company_cd = rank_down_kokyaku.company_cd " +
		"and kokyaku_member_rank.kokyaku_cd = rank_down_kokyaku.kokyaku_cd "

	)
	@Arguments( { "companyCd" })
	public int deleteRankDown(Integer companyCd);

	/**
	 * ランクは有効期限が無いのにランクとの紐付けでは有効期間が設定されているものは、有効期間をnullで更新
	 * （ランクマスタで有効期限有→無しに更新すると、こうゆうデータができる）
	 *
	 * @param companyCd			会社コード
	 * @return
	 */
	@Sql(
		"update kokyaku_member_rank set rank_limit_start_date = null, rank_limit_end_date = null " +
		"where " +
		"company_cd = /*companyCd*/ " +
		"and (rank_limit_start_date is not null or rank_limit_end_date is not null) " +
		"and exists ( " +
		"select 1 from member_rank " +
		"where " +
		"member_rank.company_cd = kokyaku_member_rank.company_cd " +
		"and member_rank.member_rank_cd = kokyaku_member_rank.member_rank_cd " +
		"and member_rank.member_rank_limit_flg = false) "

	)
	@Arguments( { "companyCd" })
	public int updateRankLimitDateNull(Integer companyCd);

	/**
	 * 一括操作（登録）
	 *
	 * @param companyCd
	 * @param sessionId
	 * @param memberRankCd
	 * @param rankLimitStartDate
	 * @param rankLimitEndDate
	 * @param haUserId
	 *
	 * @return
	 */
	@Sql(
		"insert into kokyaku_member_rank ( " +
		"company_cd, " +
		"kokyaku_cd, " +
		"member_rank_cd, " +
		"rank_limit_start_date, " +
		"rank_limit_end_date, " +
		"reg_user, reg_date, upd_user, upd_date) " +
		"select " +
		"/*companyCd*/, " +
		"kati.kokyaku_cd, " +
		"/*memberRankCd*/, " +
		"/*rankLimitStartDate*/, " +
		"/*rankLimitEndDate*/, " +
		"/*haUserId*/, current_timestamp, /*haUserId*/, current_timestamp " +
		"FROM ko_atonece_tmp_individual kati " +
		"INNER JOIN kokyaku kkk " +
		"ON kkk.kokyaku_cd = kati.kokyaku_cd " +
		"AND kkk.company_cd = /*companyCd*/ " +
		"WHERE kati.session_id = /*sessionId*/ " +
		"AND NOT EXISTS ( " +
			"SELECT 1 " +
			"FROM kokyaku_member_rank kom " +
			"WHERE kom.kokyaku_cd = kati.kokyaku_cd " +
			"AND kom.company_cd = /*companyCd*/) "
	)
	@Arguments( { "companyCd","sessionId","memberRankCd","rankLimitStartDate","rankLimitEndDate","haUserId" })
	public int insertBundle(Integer companyCd, String sessionId, Integer memberRankCd, Timestamp rankLimitStartDate,Timestamp rankLimitEndDate, String haUserId);

	/**
	 * 一括操作（更新）
	 *
	 * @param companyCd
	 * @param sessionId
	 * @param memberRankCd
	 * @param rankLimitStartDate
	 * @param rankLimitEndDate
	 * @param haUserId
	 *
	 * @return
	 */
	@Sql(
		"update kokyaku_member_rank set " +
		"member_rank_cd = /*memberRankCd*/, " +
		"rank_limit_start_date = /*rankLimitStartDate*/, " +
		"rank_limit_end_date = /*rankLimitEndDate*/, " +
		"upd_user = /*haUserId*/, " +
		"upd_date = current_timestamp " +
		"from ko_atonece_tmp_individual kati " +
		"where " +
		"kokyaku_member_rank.company_cd = /*companyCd*/ " +
		"and kati.session_id = /*sessionId*/ " +
		"and kokyaku_member_rank.kokyaku_cd = kati.kokyaku_cd "
	)
	@Arguments( { "companyCd","sessionId","memberRankCd","rankLimitStartDate","rankLimitEndDate","haUserId" })
	public int updateBundle(Integer companyCd, String sessionId, Integer memberRankCd, Timestamp rankLimitStartDate,Timestamp rankLimitEndDate, String haUserId);

	/**
	 * 一括操作（削除）
	 *
	 * @param companyCd
	 * @param sessionId
	 *
	 * @return
	 */
	@Sql(
		"DELETE " +
		"FROM kokyaku_member_rank kom " +
		"USING ko_atonece_tmp_individual kati " +
		"WHERE kom.kokyaku_cd = kati.kokyaku_cd " +
		"AND kom.company_cd = /*companyCd*/ " +
		"AND kati.session_id = /*sessionId*/"
	)
	@Arguments( { "companyCd","sessionId" })
	public int deleteBundle(Integer companyCd, String sessionId);
}
