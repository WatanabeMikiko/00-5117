/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationOshiraseKokyakuDto;

/**
 * LiveMembers お知らせ 公開顧客
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ReservationOshiraseKokyakuDto.class)
public interface ReservationOshiraseKokyakuDao {

	/**
	 * お知らせに紐付く公開顧客数
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	@Sql(
        "select count(1) from reservation_oshirase_kokyaku " +
        "where company_cd = /*companyCd*/ " +
        "and reservation_oshirase_id = /*reservationOshiraseId*/ "
			)
	@Arguments({ "companyCd", "reservationOshiraseId" })
	public int selectCntByOshiraseId(Integer companyCd, Integer reservationOshiraseId);

	/**
	 * お知らせIDで検索
	 * 登録順で表示するため登録日付でソート
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
			"SELECT rok.*, ko.company_cd as company_cd, substr(ko.kya_name, 1, 18) as kya_name_cut, ko.kya_name as kya_name, ko.kya_mail_address as kya_mail_address, " +
			"coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) as kyaCutAddressDsp, " +
			"ko.kya_kbn as kya_kbn, " +
			"ko.kya_sex as kya_sex, " +
			"ko.kya_tel1 as kya_tel1, " +
			"ko.kya_m_tel1 as kya_m_tel1 " +
			"FROM reservation_oshirase_kokyaku rok, kokyaku ko " +
			"WHERE " +
			"rok.company_cd = /*companyCd*/ " +
			"and rok.reservation_oshirase_id = /*reservationOshiraseId*/ " +
			"and rok.company_cd = ko.company_cd " +
			"and rok.kokyaku_cd = ko.kokyaku_cd " +
			"order by rok.reg_date, ko.kya_name " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	)
	@Arguments( { "companyCd", "reservationOshiraseId", "dispCntFrom", "dispCnt"})
	public List<ReservationOshiraseKokyakuDto> selectByOshiraseId(Integer companyCd, Integer reservationOshiraseId, int dispCntFrom, int dispCnt);



	/**
	 * お知らせに紐付く公開顧客名
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param limitCnt
	 * @return
	 */
	@Sql(
        "select " +
        "kokyaku.kya_name " +
        "from reservation_oshirase_kokyaku rok " +
        "inner join kokyaku " +
        "on (kokyaku.company_cd = rok.company_cd and kokyaku.kokyaku_cd = rok.kokyaku_cd) " +
        "where " +
        "rok.company_cd = /*companyCd*/ " +
        "and rok.reservation_oshirase_id = /*reservationOshiraseId*/ " +
        "order by rok.reg_date " +
		"/*IF limitCnt != null*/ " +
        	"limit /*limitCnt*/ " +
		"/*END*/ "
			)
	@Arguments({ "companyCd", "reservationOshiraseId", "limitCnt" })
	public List<ReservationOshiraseKokyakuDto> selectNameByOshiraseId(Integer companyCd, Integer reservationOshiraseId, Integer limitCnt);

	/**
	 * 一時テーブルから登録
	 *
	 * @param companyCd
	 * @param oshiraseId
	 * @param sessionId
	 * @return
	 */
	@Sql(
        "insert into reservation_oshirase_kokyaku " +
        "(company_cd, reservation_oshirase_id, kokyaku_cd, " +
        "reg_user, reg_date, upd_user, upd_date) " +
        "select " +
        "/*companyCd*/, /*oshiraseId*/, kokyaku_cd, " +
        "reg_user, reg_date, upd_user, upd_date " +
        "from mg_tmp_individual " +
        "where session_id = /*sessionId*/"
			)
	@Arguments( { "companyCd", "oshiraseId", "sessionId"})
	public int insertByTempKokyaku(Integer companyCd, Integer oshiraseId, String sessionId);


	/**
	 * @param reservationOshiraseKokyakuDto
	 * @return
	 */
	public int insert(
			ReservationOshiraseKokyakuDto reservationOshiraseKokyakuDto);

	/**
	 * @param reservationOshiraseKokyakuDto
	 * @return
	 */
	public int update(
			ReservationOshiraseKokyakuDto reservationOshiraseKokyakuDto);

	/**
	 * @param reservationOshiraseKokyakuDto
	 * @return
	 */
	public int delete(
			ReservationOshiraseKokyakuDto reservationOshiraseKokyakuDto);

	/**
	 * お知らせに紐付く公開顧客削除
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	@Sql(
        "delete from reservation_oshirase_kokyaku " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "and reservation_oshirase_id = /*reservationOshiraseId*/ "
			)
	@Arguments({ "companyCd", "reservationOshiraseId" })
	public int deleteByOshiraseId(Integer companyCd, Integer reservationOshiraseId);

	/**
	 * お知らせIDで検索
	 * 対象顧客のトークン取得
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
			"SELECT rok.*, kl.fcm_token FROM reservation_oshirase_kokyaku rok " +
			"inner join kokyaku_lmapp kl on (kl.company_cd = rok.company_cd and kl.kokyaku_cd = rok.kokyaku_cd and kl.fcm_token is not null) " +
			"WHERE " +
			"rok.company_cd = /*companyCd*/ " +
			"and rok.reservation_oshirase_id = /*reservationOshiraseId*/ " +
			"AND EXISTS ( \r\n" +
			"	SELECT 1 \r\n" +
			"	FROM ( \r\n" +
			"		SELECT DISTINCT kom.company_cd, kom.kokyaku_cd \r\n" +
			"		FROM kokyaku_office_mapping kom \r\n" +
			"		INNER JOIN reservation_text_management rtm \r\n" +
			"		ON rtm.company_cd = /*companyCd*/23 \r\n" +
			"		AND rtm.push_oshirase_update_flg = true \r\n" +
			"		AND rtm.company_cd = kom.company_cd \r\n" +
			"		AND rtm.office_cd = kom.office_cd \r\n" +
			"	) kom2 \r\n" +
			"	WHERE kom2.company_cd = rok.company_cd \r\n" +
			"	AND kom2.kokyaku_cd = rok.kokyaku_cd \r\n" +
			") " +
			"order by rok.reg_date, rok.kokyaku_cd " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	)
	@Arguments( { "companyCd", "reservationOshiraseId", "dispCntFrom", "dispCnt"})
	public List<ReservationOshiraseKokyakuDto> selectTokenByOshiraseId(Integer companyCd, Integer reservationOshiraseId, int dispCntFrom, int dispCnt);

	/**
	 * push結果更新
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param kokyakuCd
	 * @param pushResults
	 * @param pushDate
	 * @return
	 */
	@Sql(
        "update reservation_oshirase_kokyaku set push_results = /*pushResults*/, push_date = /*pushDate*/ " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "and reservation_oshirase_id = /*reservationOshiraseId*/ " +
        "and kokyaku_cd = /*kokyakuCd*/ "
			)
	@Arguments({ "companyCd", "reservationOshiraseId", "kokyakuCd", "pushResults", "pushDate" })
	public int updatePushResults(Integer companyCd, Integer reservationOshiraseId, Integer kokyakuCd, String pushResults, Timestamp pushDate);

	/**
	 * 主キーで取得
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"reservation_oshirase_kokyaku " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND reservation_oshirase_id = /*reservationOshiraseId*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ ")
	@Arguments({"companyCd", "reservationOshiraseId", "kokyakuCd"})
	public ReservationOshiraseKokyakuDto selectById(Integer companyCd , Integer reservationOshiraseId , Integer kokyakuCd);

	/**
	 * お知らせ公開店舗から該当する顧客をインサートする
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param userId
	 * @return
	 */
	@Sql(	"INSERT INTO " +
				"reservation_oshirase_kokyaku( " +
					"company_cd, " +
					"reservation_oshirase_id, " +
					"kokyaku_cd, " +
					"reg_user, " +
					"reg_date, " +
					"upd_user, " +
					"upd_date " +
				") " +
			"SELECT " +
				"DISTINCT " +
				"roo.company_cd, " +
				"roo.reservation_oshirase_id, " +
				"/*IF lmappMultiLogin*/klr.kokyaku_cd, " +
				"--ELSE klo.kokyaku_cd,/*END*/ " +
				"/*userId*/ AS reg_user, " +
				"current_timestamp AS red_date, " +
				"/*userId*/ AS upd_user, " +
				"current_timestamp AS upd_date " +
			"FROM " +
				"reservation_oshirase_office roo " +
			"/*IF lmappMultiLogin*/ " +
			"INNER JOIN " +
				"kokyaku_lmapp_registration klr " +
			"ON " +
				"roo.company_cd = klr.company_cd " +
				"AND roo.office_cd = klr.office_cd " +
			"--ELSE " +
			"INNER JOIN " +
				"kokyaku_lmapp_office klo " +
			"ON " +
				"roo.company_cd = klo.company_cd " +
				"AND roo.office_cd = klo.office_cd " +
			"/*END*/ " +
			"WHERE " +
				"roo.company_cd = /*companyCd*/ " +
				"AND roo.reservation_oshirase_id = /*reservationOshiraseId*/ " +
				"AND EXISTS ( \r\n" +
				"	SELECT 1 \r\n" +
				"	FROM ( \r\n" +
				"		SELECT kom.company_cd, kom.office_cd, kom.kokyaku_cd \r\n" +
				"		FROM kokyaku_office_mapping kom \r\n" +
				"		INNER JOIN reservation_text_management rtm \r\n" +
				"		ON rtm.company_cd = /*companyCd*/23 \r\n" +
				"		AND rtm.push_oshirase_update_flg = true \r\n" +
				"		AND rtm.company_cd = kom.company_cd \r\n" +
				"		AND rtm.office_cd = kom.office_cd \r\n" +
				"	) kom2 \r\n" +
				"	WHERE kom2.company_cd = roo.company_cd \r\n" +
				"	AND kom2.office_cd = roo.office_cd \r\n" +
				"	AND kom2.kokyaku_cd = /*IF lmappMultiLogin*/klr.kokyaku_cd --ELSE klo.kokyaku_cd/*END*/ \r\n" +
				") "
	)
	@Arguments({"companyCd", "reservationOshiraseId", "userId", "lmappMultiLogin"})
	public int insertByReservationOshiraseOffice(Integer companyCd, Integer reservationOshiraseId, String userId, boolean lmappMultiLogin);

	/**
	 * お知らせIDからLMアプリの登録店舗コードリストを取得
	 *  LMアプリマルチログイン対応後
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	@Sql(	"SELECT " +
				"DISTINCT klr.office_cd " +
			"FROM " +
				"reservation_oshirase_kokyaku rok " +
			"INNER JOIN " +
				"kokyaku_lmapp_registration klr " +
			"ON " +
				"rok.company_cd = klr.company_cd " +
				"AND rok.kokyaku_cd = klr.kokyaku_cd " +
				"AND NOT klr.delete_flag " +
				"AND klr.app_status_kbn = '" + HmConst.KOKYAKU_LMAPP_REGISTRATION_USE + "' " +
				"AND EXISTS(" + 
					"SELECT " + 
						"1 " +
					"FROM " + 
						"kokyaku k " +
					"WHERE " + 
					"klr.company_cd = k.company_cd " +
					"AND klr.kokyaku_cd = k.kokyaku_cd " + 
					"AND k.lmapp_push_flg" +
				") " +
			"WHERE " +
				"rok.company_cd = /*companyCd*/ " +
				"AND rok.reservation_oshirase_id = /*reservationOshiraseId*/ ")
	@Arguments({"companyCd", "reservationOshiraseId"})
	public List<Integer> selectLmappOfficeCdByOshiraseId(Integer companyCd, Integer reservationOshiraseId);
}
