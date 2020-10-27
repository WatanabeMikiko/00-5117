/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationStaffDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ReservationStaffDto.class)
public interface ReservationStaffDao {

	/**
	 * @return
	 */
	public ReservationStaffDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"select * from  reservation_staff " +
		"where " +
		"company_cd = /*companyCd*/ " +
		"and office_cd = /*officeCd*/ " +
		"and term_id = /*termId*/ " +
		"and reservation_cd = /*reservationCd*/ " +
		"and ha_user_id = /*haUserId*/"
			)
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd", "haUserId" })
	public ReservationStaffDto selectById(Integer companyCd, Integer officeCd, String termId, Integer reservationCd, String haUserId);

	/**
	 * 予約コードにより論理削除されていない担当者取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 *
	 * @return
	 */
	@Sql(
		"select rsf.*, " +
		"hup.ha_user_name, hup.ha_user_sex, hup.reservation_capacity, ur.user_role_name " +
		"from reservation_staff rsf " +
        "left outer join hansoku_user_of_period hup on " +
        "(rsf.company_cd = hup.company_cd and rsf.ha_user_id = hup.ha_user_id and " +
        "to_char(hup.op_start_date, 'yyyymmdd') <= to_char(rsf.upd_date, 'yyyymmdd') and to_char(hup.op_end_date, 'yyyymmdd') > to_char(rsf.upd_date, 'yyyymmdd')) " +
        "left outer join user_role ur on (ur.company_cd = hup.company_cd and ur.user_role_cd = hup.user_role_cd) " +
		"where rsf.company_cd = /*companyCd*/ and rsf.office_cd = /*officeCd*/ and rsf.term_id = /*termId*/ and rsf.reservation_cd = /*reservationCd*/ and delete_flg = false"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" })
	public List<ReservationStaffDto> selectByReservationCd( Integer companyCd,Integer officeCd, String termId, Long reservationCd);

	/**
	 * 予約コードにより取得（削除フラグtrueを含む）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 *
	 * @return
	 */
	@Sql(
		"select * from reservation_staff " +
		"where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and term_id = /*termId*/ and reservation_cd = /*reservationCd*/"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" })
	public List<ReservationStaffDto> selectByReservationCdWithDelete( Integer companyCd,Integer officeCd, String termId, Long reservationCd);

	/**
	 * 予約コードにより件数取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 *
	 * @return
	 */
	@Sql(
		"select count(1) from reservation_staff " +
		"where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and term_id = /*termId*/ and reservation_cd = /*reservationCd*/ and delete_flg != true"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" })
	public int selectCountByReservationCd( Integer companyCd,Integer officeCd, String termId, Long reservationCd);


	/**
	 * @param reservationStaffDto
	 * @return
	 */
	public int insert(ReservationStaffDto reservationStaffDto);

	/**
	 * @param reservationStaffDto
	 * @return
	 */
	public int update(ReservationStaffDto reservationStaffDto);

	/**
	 * @param reservationStaffDto
	 * @return
	 */
	public int delete(ReservationStaffDto reservationStaffDto);

	/**
	 * 予約コードにより削除
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 *
	 * @return
	 */
	@Sql(
		"delete from reservation_staff " +
		"where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and term_id = /*termId*/ and reservation_cd = /*reservationCd*/"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" })
	public void deleteByReservationCd( Integer companyCd,Integer officeCd, String termId, Long reservationCd);

	/**
	 * 予約の取消し
	 *
	 * @param companyCd
	 * @param salKaiinNo
	 * @return
	 */
	@Sql(
        "update reservation_staff set delete_flg = true " +
        "where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and term_id = /*termId*/ and reservation_cd = /*reservationCd*/"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" })
	public void updateCancelReservation(Integer companyCd, Integer officeCd, String termId, Integer reservationCd);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE reservation_staff tb1 " +
		"SET sync_kbn = '9', " +
			"upd_user = '" + HmConst.BATCH_SYSTEM_USERID + "', " +
			"upd_date = CURRENT_TIMESTAMP " +
		"FROM data_archive_reservation tb2 " +
		"WHERE tb1.company_cd = tb2.company_cd " +
			"AND tb1.office_cd = tb2.office_cd " +
			"AND tb1.term_id = tb2.term_id " +
			"AND tb1.reservation_cd = tb2.reservation_cd " +
			"AND tb1.sync_key_date != '1900-01-01 00:00:00' AND tb1.sync_kbn != '9' " // 同期外や対処済みを除く
	)
	@Arguments({})
	public void updateDataArchiveSyncKbn();
}
