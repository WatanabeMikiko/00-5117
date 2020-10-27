package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.TreatmentTimeDto;


/**
 * 測定施術時間Dao
 * @author y.matsuura
 *
 */
@S2Dao(bean=TreatmentTimeDto.class)
public interface TreatmentTimeDao{

	/**
	 * @param treatmentTimeDto
	 * @return
	 */
	public int insert(	TreatmentTimeDto treatmentTimeDto);

	/**
	 * @param treatmentTimeGoodsProcessDto
	 * @return
	 */
	public int update(	TreatmentTimeDto treatmentTimeDto);

	/**
	 * @param treatmentTimeGoodsProcessDto
	 * @return
	 */
	public int delete(	TreatmentTimeDto treatmentTimeDto);

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param reservationDetailsCd
	 * @return
	 */
	@Arguments( { "company_cd", "office_cd", "term_id", "reservation_cd", "reservation_details_cd" })
	public TreatmentTimeDto selectById(Integer companyCd, Integer officeCd, String termId, Long reservationCd, Long reservationDetailsCd);


	/**
	 * 測定施術時間の取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param reservationDetailsCd
	 * @return
	 */
	@Sql(
		"SELECT " +
				"company_cd as company_cd, " +
				"office_cd as office_cd, " +
				"term_id as term_id, " +
				"ha_user_id as ha_user_id, " +
				"reservation_cd as reservation_cd, " +
				"reservation_details_cd as reservation_details_cd, " +
				"zikkou_flag as zikkou_flag, " +
				"treatment_start_time as treatment_start_time, " +
				"treatment_time as treatment_time, " +
				"delete_flag as delete_flag " +
		 "FROM treatment_time " +
         "WHERE company_cd = /*companyCd*/ " +
           "AND office_cd = /*officeCd*/ " +
           "AND term_id = /*termId*/ " +
           "AND reservation_cd = /*reservationCd*/ " +
           "AND reservation_details_cd = /*reservationDetailsCd*/ " +
           "AND delete_flag = false "
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd", "reservationDetailsCd" })
	public TreatmentTimeDto selectTreatmentTime(Integer companyCd,
			Integer officeCd, String termId, Long reservationCd,
			Long reservationDetailsCd);


	/**
	 * 予約の取消し
	 *
	 * @param companyCd
	 * @param salKaiinNo
	 * @return
	 */
	@Sql(
        "update treatment_time set delete_flag = true " +
        "where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and term_id = /*termId*/ and reservation_cd = /*reservationCd*/"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" })
	public void updateCancelReservation(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE treatment_time tb1 " +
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