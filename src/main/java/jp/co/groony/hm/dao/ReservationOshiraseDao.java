/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.ReservationOshiraseDto;

/**
 * LiveMembers お知らせ
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ReservationOshiraseDto.class)
public interface ReservationOshiraseDao {


	/**
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	@Sql(
        "select ro.*, u.ha_user_sex from reservation_oshirase ro " +
        "left outer join hansoku_user u " +
        "on (u.company_cd = ro.company_cd and u.ha_user_id = ro.ro_toukou_user_id) " +
        "where ro.company_cd = /*companyCd*/ " +
        "and ro.reservation_oshirase_id = /*reservationOshiraseId*/ "
			)
	@Arguments({ "companyCd", "reservationOshiraseId" })
	public ReservationOshiraseDto selectById(Integer companyCd, Integer reservationOshiraseId);


	public static final String SELECT_LIST_WHERE =
        "where " +
        "ro.company_cd = /*companyCd*/ " +

        //所属店舗で公開しているもののみ
        "and (ro.ro_range_kbn = '2' OR exists (select 1 from reservation_oshirase_office roo " +
		" INNER JOIN tenpo_group_mapping tgm ON " +
		"   roo.company_cd = tgm.company_cd " +
		" AND roo.office_cd = tgm.office_cd " +
		" INNER JOIN hansoku_user hu ON " +
		"  tgm.company_cd = hu.company_cd " +
		" AND tgm.tenpo_group_no = hu.tenpo_group_no " +
        "where " +
        "roo.company_cd = ro.company_cd and roo.reservation_oshirase_id = ro.reservation_oshirase_id " +
		"and hu.ha_user_id = /*haUserId*/) ) " +

        //公開期間
		"/*IF fromKoukaiDate != null*/ " +
			"and ro_koukai_date is not null and to_char(ro_koukai_date, 'yyyymmdd') >= /*fromKoukaiDate*/ " +
		"/*END*/ " +
		"/*IF toKoukaiDate != null*/ " +
			"and ro_koukai_date is not null and to_char(ro_koukai_date, 'yyyymmdd') <= /*toKoukaiDate*/ " +
		"/*END*/ " +

		//状況 公開予定
		"/*IF \"1\".equals(stateKbn)*/ " +
			"and ro_koukai_kbn = '3' " +
			"and to_char(ro_koukai_date, 'yyyymmdd hh24:mi') > to_char(current_timestamp, 'yyyymmdd hh24:mi') " +
		"/*END*/ " +

		//状況 非公開
		"/*IF \"3\".equals(stateKbn)*/ " +
			"and ro_koukai_kbn = '1' " +
		"/*END*/ " +

		//状況 公開済
		"/*IF \"2\".equals(stateKbn)*/ " +
			"and (ro_koukai_kbn = '2' or ro_koukai_kbn = '3') " +
			"and to_char(ro_koukai_date, 'yyyymmdd hh24:mi') <= to_char(current_timestamp, 'yyyymmdd hh24:mi') " +
		"/*END*/ " +

		//投稿者（店舗）
		"/*IF toukouOfficeCd != null*/ " +
			"and ro_toukou_office_cd = /*toukouOfficeCd*/ " +
		"/*END*/ " +

		//投稿者（スタッフ）
		"/*IF toukouUserId != null*/ " +
			"and ro_toukou_user_id = /*toukouUserId*/ " +
		"/*END*/ " +

		//公開範囲（店舗）
		"/*IF koukaiOfficeCd != null*/ " +
            "and exists (select 1 from reservation_oshirase_office roo " +
            "where " +
            "roo.company_cd = ro.company_cd and roo.reservation_oshirase_id = ro.reservation_oshirase_id " +
            "and roo.office_cd = /*koukaiOfficeCd*/) " +
            "and ro.ro_range_kbn = '1' " +
		"/*END*/ " +

		//公開範囲（顧客）
		"/*IF koukaiKyaName != null*/ " +
            "and exists (select 1 from reservation_oshirase_kokyaku rok " +
            "inner join kokyaku ko on (ko.company_cd = rok.company_cd and ko.kokyaku_cd = rok.kokyaku_cd " +
            "and ((replace(replace( " +
            "translate(lower(trim(ko.kya_name)), " +
            "'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', " +
            "'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
            ", '　', ''), ' ', '') LIKE '%' || /*koukaiKyaName*/ || '%') " +
            "or (replace(replace(trim(ko.kya_furigana), '　', ''), ' ', '') LIKE '%' || /*koukaiKyaName*/ || '%')) " +
            ") " +
            "where " +
            "rok.company_cd = ro.company_cd and rok.reservation_oshirase_id = ro.reservation_oshirase_id) " +
            "and ro.ro_range_kbn = '2' " +
		"/*END*/ " +

		//カテゴリ
		"/*IF categoryCd != null*/ " +
            "and exists (select 1 from reservation_oshirase_category roc " +
            "where " +
            "roc.company_cd = ro.company_cd and roc.reservation_oshirase_id = ro.reservation_oshirase_id " +
            "and roc.reservation_oshirase_category_cd = /*categoryCd*/) " +
		"/*END*/ " +

		//タイトル
		"/*IF title != null*/ " +
			"and replace(replace( " +
            "translate(lower(trim(ro_title)), " +
            "'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', " +
            "'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
            ", '　', ''), ' ', '') LIKE '%' || /*title*/ || '%' " +
		"/*END*/ ";


	/**
	 * 一覧件数
	 *
	 * @param companyCd
	 * @param haUserId
	 * @param fromKoukaiDate yyyymmdd
	 * @param toKoukaiDate yyyymmdd
	 * @param stateKbn
	 * @param toukouOfficeCd
	 * @param toukouUserId
	 * @param koukaiOfficeCd
	 * @param koukaiKyaName
	 * @param categoryCd
	 * @param title
	 * @return
	 */
	@Sql(
        "select " +
        "count(1) " +
        "from reservation_oshirase ro " +

        SELECT_LIST_WHERE

			)
	@Arguments( { "companyCd", "haUserId", "fromKoukaiDate", "toKoukaiDate", "stateKbn", "toukouOfficeCd", "toukouUserId", "koukaiOfficeCd", "koukaiKyaName", "categoryCd", "title"})
	public int selectListCnt(Integer companyCd, String haUserId, String fromKoukaiDate, String toKoukaiDate, String stateKbn,
			Integer toukouOfficeCd, String toukouUserId, Integer koukaiOfficeCd, String koukaiKyaName, Integer categoryCd, String title);

	/**
	 * 一覧
	 *
	 * @param companyCd
	 * @param haUserId
	 * @param fromKoukaiDate yyyymmdd
	 * @param toKoukaiDate yyyymmdd
	 * @param stateKbn
	 * @param toukouOfficeCd
	 * @param toukouUserId
	 * @param koukaiOfficeCd
	 * @param koukaiKyaName
	 * @param categoryCd
	 * @param title
	 * @return
	 */
	@Sql(
        "select " +
        "ro.company_cd, " +
        "ro.reservation_oshirase_id, " +
        "ro.ro_title, " +
        "ro.ro_koukai_kbn, " +
        "ro.ro_koukai_date, " +
        "ro.ro_toukou_office_cd, " +
        "ro.ro_toukou_office_name, " +
        "ro.ro_toukou_user_id, " +
        "ro.ro_toukou_user_name, " +
        "ro.upd_date, " +
        "ro.ro_range_kbn," +
        "u.ha_user_sex, " +
        "case when (ro_koukai_kbn = '3' and to_char(ro_koukai_date, 'yyyymmdd hh24:mi') > to_char(current_timestamp, 'yyyymmdd hh24:mi')) then '1' " +
        "when (ro_koukai_kbn = '1') then '3' " +
        "when ((ro_koukai_kbn = '2' or ro_koukai_kbn = '3') and to_char(ro_koukai_date, 'yyyymmdd hh24:mi') <= to_char(current_timestamp, 'yyyymmdd hh24:mi')) then '2' " +
        "end as state_kbn " +

        "from reservation_oshirase ro " +
        "left outer join hansoku_user u " +
        "on (u.company_cd = ro.company_cd and u.ha_user_id = ro.ro_toukou_user_id) " +

        SELECT_LIST_WHERE +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_STAT_ASC*/ORDER BY state_kbn ASC, ro.reservation_oshirase_id/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MP_STAT_DESC*/ORDER BY state_kbn DESC, ro.reservation_oshirase_id DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_SENDDATE_ASC*/ORDER BY ro.ro_koukai_date ASC, ro.reservation_oshirase_id/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_SENDDATE_DESC*/ORDER BY ro.ro_koukai_date DESC, ro.reservation_oshirase_id DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_COMPANY_TIMESTAMP_ASC*/ORDER BY ro.upd_date ASC, ro.reservation_oshirase_id/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_COMPANY_TIMESTAMP_DESC*/ORDER BY ro.upd_date DESC, ro.reservation_oshirase_id DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_TITLE_ASC*/ORDER BY ro.ro_title ASC, ro.reservation_oshirase_id/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_TITLE_DESC*/ORDER BY ro.ro_title DESC, ro.reservation_oshirase_id DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_OFFICE_NAME_ASC*/ORDER BY ro.ro_toukou_office_name ASC, ro.reservation_oshirase_id/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_OFFICE_NAME_DESC*/ORDER BY ro.ro_toukou_office_name DESC, ro.reservation_oshirase_id DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TA_NAME_ASC*/ORDER BY ro.ro_toukou_user_name ASC, ro.reservation_oshirase_id/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TA_NAME_DESC*/ORDER BY ro.ro_toukou_user_name DESC, ro.reservation_oshirase_id DESC/*END*/ " +

		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "

			)
	@Arguments( { "companyCd", "haUserId", "fromKoukaiDate", "toKoukaiDate", "stateKbn", "toukouOfficeCd", "toukouUserId", "koukaiOfficeCd", "koukaiKyaName", "categoryCd", "title", "sortType", "dispCntFrom", "dispCnt"})
	public List<ReservationOshiraseDto> selectList(Integer companyCd, String haUserId, String fromKoukaiDate, String toKoukaiDate, String stateKbn,
			Integer toukouOfficeCd, String toukouUserId, Integer koukaiOfficeCd, String koukaiKyaName, Integer categoryCd, String title,
			String sortType, int dispCntFrom, int dispCnt);



	/**
	 * お知らせIDシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('reservation_oshirase_reservation_oshirase_id_seq') AS SEQ")
	public Integer getCurrvalOshiraseIdSeq();

	/**
	 * @param reservationOshiraseDto
	 * @return
	 */
	@NoPersistentProperty("reservationOshiraseId")
	public int insert(ReservationOshiraseDto reservationOshiraseDto);

	/**
	 * @param reservationOshiraseDto
	 * @return
	 */
	public int update(ReservationOshiraseDto reservationOshiraseDto);

	/**
	 * @param reservationOshiraseDto
	 * @return
	 */
	public int delete(ReservationOshiraseDto reservationOshiraseDto);

	/**
	 * キーで削除
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	@Sql(
        "delete from reservation_oshirase " +
        "where " +
        "company_cd = /*companyCd*/ and reservation_oshirase_id = /*reservationOshiraseId*/ "
			)
	@Arguments( { "companyCd", "reservationOshiraseId"})
	public int deleteById(Integer companyCd, Integer reservationOshiraseId);

	/**
	 * 公開予定、公開済で指定された登録件数を超えている会社
	 *
	 * @param limitCnt
	 * @return
	 */
	@Sql(
        "select company_cd from reservation_oshirase " +
        "where " +
        "ro_koukai_kbn != '1' " +
        "group by company_cd " +
        "having count(1) > /*limitCnt*/ " +
        "order by company_cd"
			)
	@Arguments( { "limitCnt"})
	public List<ReservationOshiraseDto> selectCompanyKoukaiLimitOver(Integer limitCnt);

	/**
	 * 公開予定、公開済で指定された登録件数を超えている公開日が古いお知らせ
	 *
	 * @param companyCd
	 * @param limitCnt
	 * @return
	 */
	@Sql(
        "select company_cd, reservation_oshirase_id from reservation_oshirase " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "and ro_koukai_kbn != '1' " +
        "order by ro_koukai_date desc, upd_date desc " +
        "OFFSET /*limitCnt*/"
			)
	@Arguments( { "companyCd", "limitCnt"})
	public List<ReservationOshiraseDto> selectKoukaiLimitOverByCompanyCd(Integer companyCd, Integer limitCnt);

	/**
	 * 公開予定、公開済で指定された登録件数を超えている公開日が古いお知らせを削除
	 *
	 * @param companyCd
	 * @param limitCnt
	 * @return
	 */
	@Sql(
        "delete from reservation_oshirase ro " +
        "using " +
        "(select company_cd, reservation_oshirase_id from reservation_oshirase " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "and ro_koukai_kbn != '1' " +
        "order by ro_koukai_date desc, upd_date desc " +
        "OFFSET /*limitCnt*/) as del_ro " +
        "where " +
        "ro.company_cd = del_ro.company_cd " +
        "and ro.reservation_oshirase_id = del_ro.reservation_oshirase_id"
			)
	@Arguments( { "companyCd", "limitCnt"})
	public int deleteKoukaiLimitOverByCompanyCd(Integer companyCd, Integer limitCnt);

	/**
	 * 非公開で更新日が6ヶ月経過しているお知らせ
	 *
	 * @return
	 */
	@Sql(
        "select company_cd, reservation_oshirase_id from reservation_oshirase " +
        "where " +
        "ro_koukai_kbn = '1' " +
        "and upd_date + CAST('6 months' AS INTERVAL) < current_timestamp " +
        "order by company_cd, reservation_oshirase_id"
			)
	public List<ReservationOshiraseDto> selectHikoukaiOver6Month();

	/**
	 * 非公開で更新日が6ヶ月経過しているお知らせを削除
	 *
	 * @return
	 */
	@Sql(
        "delete from reservation_oshirase " +
        "where " +
        "ro_koukai_kbn = '1' " +
        "and upd_date + CAST('6 months' AS INTERVAL) < current_timestamp"
			)
	public int deleteHikoukaiOver6Month();


	/**
	 * LiveMembers お知らせ一覧
	 */
	public static final String SELECT_BY_KOKYAKU_WHERE =
		"FROM ( " +
			"SELECT " +
				"ro.company_cd, " +
				"ro.reservation_oshirase_id, " +
				"null AS stmg_no, " +
				"ro.ro_title, " +
				"ro.ro_text, " +
				"ro.ro_koukai_kbn, " +
				"ro.ro_koukai_date, " +
				"ro.ro_toukou_office_cd, " +
				"ro.ro_toukou_office_name, " +
				"ro.ro_toukou_user_id, " +
				"ro.ro_toukou_user_name, " +
				"ro.ro_eye_catching_img_url, " +
				"ro.reg_user, " +
				"ro.reg_date, " +
				"ro.upd_user, " +
				"ro.upd_date, " +
				"ro.push_dtask_id, " +
				"ro.ro_range_kbn " +
	        "from reservation_oshirase ro " +
	        "where " +
	        "ro.company_cd = /*companyCd*/ " +
	        "and (ro.ro_koukai_kbn = '2' or ro.ro_koukai_kbn = '3') " +
	        "and ro.ro_koukai_date is not null and ro.ro_koukai_date <= current_timestamp " +

			"/*IF officeCd != null*/ " +
	        "and (ro.ro_range_kbn = '2' OR exists (select 1 from reservation_oshirase_office roo " +
	        "where " +
	        "roo.office_cd = /*officeCd*/ " +
	        "and ro.company_cd = roo.company_cd and ro.reservation_oshirase_id = roo.reservation_oshirase_id) ) " +
			"/*END*/ " +

			"/*IF kokyakuCd != null*/ " +
	        "and (ro.ro_range_kbn = '1' OR exists (select 1 from reservation_oshirase_kokyaku rok " +
	        "where " +
	        "rok.kokyaku_cd = /*kokyakuCd*/ " +
	        "and ro.company_cd = rok.company_cd and ro.reservation_oshirase_id = rok.reservation_oshirase_id) ) " +
			"/*END*/ " +

			//カテゴリ条件 カテゴリ有り
			"/*IF categoryCd != null && categoryCd != @jp.co.groony.hm.HmConst@UNSET_CATEGORY_CD*/ " +
	        "and exists (select 1 from reservation_oshirase_category roc " +
	        "where " +
	        "roc.reservation_oshirase_category_cd = /*categoryCd*/ " +
	        "and ro.company_cd = roc.company_cd and ro.reservation_oshirase_id = roc.reservation_oshirase_id) " +
			"/*END*/ " +

			//カテゴリ条件 カテゴリ未設定のみ
			"/*IF categoryCd != null && categoryCd == @jp.co.groony.hm.HmConst@UNSET_CATEGORY_CD*/ " +
	        "and not exists (select 1 from reservation_oshirase_category roc " +
	        "where " +
	        "ro.company_cd = roc.company_cd and ro.reservation_oshirase_id = roc.reservation_oshirase_id) " +
			"/*END*/ " +

			//投稿者条件 投稿者有り
			"/*IF toukouUserId != null && toukouUserId != @jp.co.groony.hm.HmConst@UNSET_TOUKOU_USER_ID*/ " +
	        "and ro.ro_toukou_user_id = /*toukouUserId*/ " +
			"/*END*/ " +

			//投稿者条件 投稿者未設定のみ
			"/*IF toukouUserId != null && toukouUserId == @jp.co.groony.hm.HmConst@UNSET_TOUKOU_USER_ID*/ " +
	        "and ro.ro_toukou_user_id is null " +
			"/*END*/ " +

			//除外お知らせID
			"/*IF exclusionReservationOshiraseId != null*/ " +
			"and not ro.reservation_oshirase_id = /*exclusionReservationOshiraseId*/ " +
			"/*END*/ " +

			"UNION ALL " +
			"SELECT " +
				"sod.company_cd, " +
				"null AS reservation_oshirase_id, " +
				"sod.stmg_no, " +
				"stmg.stmg_oshirase_title AS ro_title, " +
				"stmg.stmg_oshirase_text AS ro_text, " +
				"null AS ro_koukai_kbn, " +
				"sod.stmg_send_datetime AS ro_koukai_date, " +
				"stmg.stmg_oshirase_toukou_office_cd AS ro_toukou_office_cd, " +
				"stmg.stmg_oshirase_toukou_office_name AS ro_toukou_office_name, " +
				"stmg.stmg_oshirase_toukou_user_id AS ro_toukou_user_id, " +
				"stmg.stmg_oshirase_toukou_user_name AS ro_toukou_user_name, " +
				"stmg.stmg_oshirase_eye_catching_img_url AS ro_eye_catching_img_url, " +
				"stmg.reg_user, " +
				"stmg.reg_date, " +
				"stmg.upd_user, " +
				"stmg.upd_date, " +
				"null AS push_dtask_id, " +
				"null AS ro_range_kbn " +
			"FROM " +
				"step_oshirase_delivery sod " +
			"INNER JOIN " +
				"step_send_mail_magazine stmg " +
			"ON " +
				"stmg.company_cd = /*companyCd*/ " +
				"AND sod.company_cd = stmg.company_cd " +
				"AND sod.stmg_no = stmg.stmg_no " +
			"WHERE " +
				"sod.company_cd = /*companyCd*/ " +
				"AND sod.kokyaku_cd = /*kokyakuCd*/ " +

				"/*IF officeCd != null*/ " +
				"AND stmg.office_cd = /*officeCd*/ " +
				"/*END*/ " +

				//カテゴリ条件 カテゴリ有り
				"/*IF categoryCd != null && categoryCd != @jp.co.groony.hm.HmConst@UNSET_CATEGORY_CD*/ " +
				"AND EXISTS ( " +
					"SELECT " +
						"1 " +
					"FROM " +
						"step_oshirase_category soc " +
					"WHERE " +
						"soc.company_cd = /*companyCd*/ " +
						"AND soc.reservation_oshirase_category_cd = /*categoryCd*/ " +
						"AND stmg.company_cd = soc.company_cd " +
						"AND stmg.stmg_no = soc.stmg_no " +
				") " +
				"/*END*/ " +

				//カテゴリ条件 カテゴリ未設定のみ
				"/*IF categoryCd != null && categoryCd == @jp.co.groony.hm.HmConst@UNSET_CATEGORY_CD*/ " +
				"AND NOT EXISTS ( " +
					"SELECT " +
						"1 " +
					"FROM " +
						"step_oshirase_category soc " +
					"WHERE " +
						"soc.company_cd = /*companyCd*/ " +
						"AND stmg.company_cd = soc.company_cd " +
						"AND stmg.stmg_no = soc.stmg_no " +
				") " +
				"/*END*/ " +

				//投稿者条件 投稿者有り
				"/*IF toukouUserId != null && toukouUserId != @jp.co.groony.hm.HmConst@UNSET_TOUKOU_USER_ID*/ " +
				"AND stmg.stmg_oshirase_toukou_user_id = /*toukouUserId*/ " +
				"/*END*/ " +

				//投稿者条件 投稿者未設定のみ
				"/*IF toukouUserId != null && toukouUserId == @jp.co.groony.hm.HmConst@UNSET_TOUKOU_USER_ID*/ " +
				"AND stmg.stmg_oshirase_toukou_user_id IS NULL " +
				"/*END*/ " +

		") ro " +
		"" +
		"" +
		"" +
		"";




	/**
	 * LiveMembers お知らせ一覧件数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param categoryCd
	 * @param toukouUserId
	 * @return
	 */
	@Sql(
        "select count(1) " +

        SELECT_BY_KOKYAKU_WHERE

			)
	@Arguments( { "companyCd", "officeCd", "kokyakuCd",  "categoryCd",  "toukouUserId", "exclusionReservationOshiraseId"})
	public int selectCntByKokyaku(Integer companyCd, Integer officeCd, Integer kokyakuCd, Integer categoryCd, String toukouUserId, Integer exclusionReservationOshiraseId);


	/**
	 * LiveMembers お知らせ一覧
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param categoryCd
	 * @param toukouUserId
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
        "select " +
        "ro.company_cd, " +
        "ro.reservation_oshirase_id, " +
        "ro.stmg_no, " +
        "ro.ro_title, " +
        "ro.ro_text, " +
        "ro.ro_koukai_kbn, " +
        "ro.ro_koukai_date, " +
        "ro.ro_toukou_office_cd, " +
        "ro.ro_toukou_office_name, " +
        "ro.ro_toukou_user_id, " +
        "ro.ro_toukou_user_name, " +
        "ro.ro_eye_catching_img_url " +

        SELECT_BY_KOKYAKU_WHERE +

		"/*IF sort_date_asc_flg*/ORDER BY ro.ro_koukai_date ASC /*END*/" +
		"/*IF !sort_date_asc_flg*/ORDER BY ro.ro_koukai_date DESC /*END*/" +

		"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 "

			)
	@Arguments( { "companyCd", "officeCd", "kokyakuCd",  "categoryCd",  "toukouUserId", "exclusionReservationOshiraseId", "sort_date_asc_flg", "dispCntFrom", "dispCnt"})
	public List<ReservationOshiraseDto> selectByKokyaku(Integer companyCd, Integer officeCd, Integer kokyakuCd, Integer categoryCd, String toukouUserId, Integer exclusionReservationOshiraseId,
			boolean sort_date_asc_flg, int dispCntFrom, int dispCnt);

	/**
	 * 投稿者ごとのお知らせ件数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
        "select " +
        "ro.ro_toukou_user_id, ro.ro_toukou_user_name, count(1) as oshirase_cnt " +
        "from reservation_oshirase ro " +

        "where " +
        "ro.company_cd = /*companyCd*/ " +
        "and (ro.ro_koukai_kbn = '2' or ro.ro_koukai_kbn = '3') " +
        "and ro.ro_koukai_date is not null and ro.ro_koukai_date <= current_timestamp " +

		"/*IF officeCd != null*/ " +
        "and (ro.ro_range_kbn = '1' OR exists (select 1 from reservation_oshirase_office roo " +
        "where " +
        "roo.office_cd = /*officeCd*/ " +
        "and ro.company_cd = roo.company_cd and ro.reservation_oshirase_id = roo.reservation_oshirase_id) ) " +
		"/*END*/ " +

		"/*IF kokyakuCd != null*/ " +
        "and (ro.ro_range_kbn = '1' OR exists (select 1 from reservation_oshirase_kokyaku rok " +
        "where " +
        "rok.kokyaku_cd = /*kokyakuCd*/ " +
        "and ro.company_cd = rok.company_cd and ro.reservation_oshirase_id = rok.reservation_oshirase_id) ) " +
		"/*END*/ " +

		//カテゴリ条件 カテゴリ有り
		"/*IF categoryCd != null && categoryCd != @jp.co.groony.hm.HmConst@UNSET_CATEGORY_CD*/ " +
        "and exists (select 1 from reservation_oshirase_category roc " +
        "where " +
        "roc.reservation_oshirase_category_cd = /*categoryCd*/ " +
        "and ro.company_cd = roc.company_cd and ro.reservation_oshirase_id = roc.reservation_oshirase_id) " +
		"/*END*/ " +

		//カテゴリ条件 カテゴリ未設定のみ
		"/*IF categoryCd != null && categoryCd == @jp.co.groony.hm.HmConst@UNSET_CATEGORY_CD*/ " +
        "and not exists (select 1 from reservation_oshirase_category roc " +
        "where " +
        "ro.company_cd = roc.company_cd and ro.reservation_oshirase_id = roc.reservation_oshirase_id) " +
		"/*END*/ " +

        "group by ro.ro_toukou_user_id, ro.ro_toukou_user_name " +
        "order by ro.ro_toukou_user_name, ro.ro_toukou_user_id"
			)
	@Arguments( { "companyCd", "officeCd", "kokyakuCd", "categoryCd"})
	public List<ReservationOshiraseDto> selectOshiraseCntGroupByToukouUserId(Integer companyCd, Integer officeCd, Integer kokyakuCd, Integer categoryCd);


	/**
	 * push通知のダイナミックタスクID更新
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param pushDtaskId
	 * @return
	 */
	@Sql(
		"update reservation_oshirase set push_dtask_id = /*pushDtaskId*/ " +
        "where company_cd = /*companyCd*/ " +
        "and reservation_oshirase_id = /*reservationOshiraseId*/ "
			)
	@Arguments({ "companyCd", "reservationOshiraseId", "pushDtaskId" })
	public int updatePushDtaskId(Integer companyCd, Integer reservationOshiraseId, Integer pushDtaskId);

	/**
	 * ステップメール LiveMembersお知らせ配信をLiveMembers お知らせDTOで取得する
	 * @param companyCd
	 * @param stmgNo
	 * @param stmgSendDatetime
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"sod.company_cd, " +
				"null AS reservation_oshirase_id, " +
				"sod.stmg_no, " +
				"stmg.stmg_oshirase_title AS ro_title, " +
				"stmg.stmg_oshirase_text AS ro_text, " +
				"null AS ro_koukai_kbn, " +
				"sod.stmg_send_datetime AS ro_koukai_date, " +
				"stmg.stmg_oshirase_toukou_office_cd AS ro_toukou_office_cd, " +
				"stmg.stmg_oshirase_toukou_office_name AS ro_toukou_office_name, " +
				"stmg.stmg_oshirase_toukou_user_id AS ro_toukou_user_id, " +
				"stmg.stmg_oshirase_toukou_user_name AS ro_toukou_user_name, " +
				"stmg.stmg_oshirase_eye_catching_img_url AS ro_eye_catching_img_url, " +
				"stmg.reg_user, " +
				"stmg.reg_date, " +
				"stmg.upd_user, " +
				"stmg.upd_date, " +
				"null AS push_dtask_id, " +
				"null AS ro_range_kbn, " +
				"u.ha_user_sex " +
			"FROM " +
				"step_oshirase_delivery sod " +
			"INNER JOIN " +
				"step_send_mail_magazine stmg " +
			"ON " +
				"stmg.company_cd = /*companyCd*/ " +
				"AND sod.company_cd = stmg.company_cd " +
				"AND sod.stmg_no = stmg.stmg_no " +
			"LEFT JOIN " +
				"hansoku_user u " +
			"ON " +
				"u.company_cd = /*companyCd*/ " +
				"AND sod.company_cd = u.company_cd " +
				"AND stmg.stmg_oshirase_toukou_user_id = u.ha_user_id " +
			"WHERE " +
				"sod.company_cd = /*companyCd*/ " +
				"AND sod.stmg_no = /*stmgNo*/ " +
				"AND sod.stmg_send_datetime = /*stmgSendDatetime*/ " +
				"AND sod.kokyaku_cd = /*kokyakuCd*/ ")
	@Arguments({"companyCd", "stmgNo", "stmgSendDatetime", "kokyakuCd"})
	public ReservationOshiraseDto selectStmgById(Integer companyCd, Integer stmgNo, Timestamp stmgSendDatetime, Integer kokyakuCd);
}
