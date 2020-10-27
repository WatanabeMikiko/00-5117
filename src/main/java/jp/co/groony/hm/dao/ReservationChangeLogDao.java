/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ReservationChangeLogDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 予約変更履歴
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ReservationChangeLogDto.class)
public interface ReservationChangeLogDao {

	/**
	 * 次の履歴番号の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(
			"SELECT COALESCE(max(reservation_change_log_no), 0)+1 FROM reservation_change_log " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND term_id = /*termId*/ " +
			"AND reservation_cd = /*reservationCd*/ "
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" })
	public int selectNextChangeLogNo(Integer companyCd, Integer officeCd,
			String termId, Long reservationCd);

	/**
	 * 会社、店舗でメール未配信のみ
	 * リリース前の履歴（差分比較用）は除く
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
            "select t1.* from reservation_change_log t1 " +
            "where " +
            "t1.company_cd = /*companyCd*/ and t1.office_cd = /*officeCd*/ " +
            "and t1.operation_kbn != 9 " +
            "and not exists ( " +
            "select 1 from reservation_change_log_send t2 " +
            "where " +
            "t1.company_cd = t2.company_cd and t1.office_cd = t2.office_cd and t1.term_id = t2.term_id and t1.reservation_cd = t2.reservation_cd " +
            "and t1.reservation_change_log_no = t2.reservation_change_log_no and t1.operation_term_id = t2.operation_term_id " +
            ") " +
            "order by t1.reg_date "
			)
	@Arguments( { "companyCd", "officeCd" })
	public List<ReservationChangeLogDto> selectUnsentMail(Integer companyCd, Integer officeCd);

	/**
	 * 履歴ごと
	 * 同期のタイミングによりreservation_change_log_noが重複する可能性があるため
	 * 最後のレコードを1件取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param reservationChangeLogNo
	 * @return
	 */
	@Sql(
            "select * from reservation_change_log " +
            "where " +
            "company_cd = /*companyCd*/ and office_cd = /*officeCd*/ " +
            "and term_id = /*termId*/ " +
            "and reservation_cd = /*reservationCd*/ " +
            "and reservation_change_log_no = /*reservationChangeLogNo*/ " +
            "order by reg_date desc limit 1"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd", "reservationChangeLogNo" })
	public ReservationChangeLogDto selectByKey(Integer companyCd, Integer officeCd, String termId, Long reservationCd, Integer reservationChangeLogNo);

	/**
	 * @param reservationChangeLogDto
	 * @return
	 */
	public int insert(ReservationChangeLogDto reservationChangeLogDto);

	/**
	 * 登録から3ヶ月経過した履歴の削除
	 *
	 * @return
	 */
	@Sql(
            "delete from reservation_change_log where to_char(reg_date, 'yyyymmdd') < to_char(current_timestamp + '-3 months', 'yyyymmdd')"
			)
	public int delete_3months_ago();

	/**
	 * 当日の予約に対する履歴件数
	 * リリース前の履歴（差分比較用）は除く
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationDate
	 * @return
	 */
	@Sql(
		"select count(1) " +
			"from reservation_change_log rl " +
			"where " +
			"rl.company_cd = /*companyCd*/ and rl.office_cd = /*officeCd*/ " +
			"and rl.operation_kbn != 9 " +
			"and to_char(rl.reservation_date, 'yyyymmdd') = /*reservationDate*/ " +
			"/*IF tantouId != null*/" +
				"/*IF \"指名無し\".equals(tantouId)*/ " +
					"and rl.tantou_id is null " +
				"-- ELSE " +
					"and rl.tantou_id = /*tantouId*/ " +
				"/*END*/" +
			"/*END*/"
			)
	@Arguments( { "companyCd", "officeCd", "reservationDate", "tantouId"})
	public int selectCntByReservationDate(Integer companyCd, Integer officeCd, String reservationDate, String tantouId);

	/**
	 * 当日の予約に対する履歴
	 * リリース前の履歴（差分比較用）は除く
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationDate
	 * @return
	 */
	@Sql(
		"select " +
			"rl.company_cd, " +
			"rl.office_cd, " +
			"rl.term_id, " +
			"rl.reservation_cd, " +
			"rl.reservation_change_log_no, " +
			"rl.reservation_date, " +
			"rl.reservation_start_time, " +
			"rl.reservation_end_time, " +
			"rl.kaiin_no, " +
			"rl.kya_name_sei, " +
			"rl.kya_name_mei, " +
			"rl.tantou_id, " +
			"rl.tantou_name, " +
			"rl.reg_date, " +
			"rl.reg_user_name, " +
			"hu.ha_user_sex as upd_user_gen, " +
			"rl.operation_kbn, " +
			"rl.operation_term_id " +
			"from reservation_change_log rl " +
			"left outer join hansoku_user hu on (hu.company_cd = rl.company_cd and hu.ha_user_id = rl.reg_user)" +
			"where " +
			"rl.company_cd = /*companyCd*/ and rl.office_cd = /*officeCd*/ " +
			"and rl.operation_kbn != 9 " +
			"and to_char(rl.reservation_date, 'yyyymmdd') = /*reservationDate*/ " +
			"/*IF tantouId != null*/" +
				"/*IF \"指名無し\".equals(tantouId)*/ " +
					"and rl.tantou_id is null " +
				"-- ELSE " +
					"and rl.tantou_id = /*tantouId*/ " +
				"/*END*/" +
			"/*END*/" +

			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/order by rl.reg_date desc/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/order by rl.reg_date asc/*END*/ "+

            "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "
			)
	@Arguments( { "companyCd", "officeCd", "reservationDate", "tantouId", "dispCntFrom", "dispCnt", "sortType"})
	public List<ReservationChangeLogDto> selectByReservationDate(Integer companyCd, Integer officeCd, String reservationDate, String tantouId, int dispCntFrom, int dispCnt, String sortType);


	/**
	 * 店舗、当日の担当者リストを取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @return
	 */
	@Sql(
		"select " +
		"rhu.tantou_id, " +
		"rhu.tantou_name " +
		"from " +
		"(select " +
		"distinct company_cd, office_cd, tantou_id, tantou_name " +
		"from reservation_change_log " +
		"where " +
		"company_cd = /*companyCd*/ " +
		"and office_cd = /*officeCd*/ " +
		"and to_char(reservation_date, 'yyyymmdd') = /*reservationDate*/) as rhu " +
		"left outer join ha_user_dsp_order hdo " +
		"on (hdo.company_cd = rhu.company_cd and hdo.ha_user_id = rhu.tantou_id and hdo.office_cd = rhu.office_cd) " +
		"order by (case when rhu.tantou_id is null then 0 else 1 end), hdo.dsp_order, hdo.ha_user_id"
			)
	@Arguments( { "companyCd", "officeCd", "reservationDate" })
	public List<ReservationChangeLogDto> selectTantouList(Integer companyCd, Integer officeCd, String reservationDate);

}
