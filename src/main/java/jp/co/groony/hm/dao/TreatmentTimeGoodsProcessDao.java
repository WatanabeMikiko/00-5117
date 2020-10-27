package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.TreatmentTimeGoodsProcessDto;

/**
 * 商品工程測定施術時間Dao
 * @author y.matsuura
 *
 */
@S2Dao(bean=TreatmentTimeGoodsProcessDto.class)
public interface TreatmentTimeGoodsProcessDao {

	/**
	 * @param treatmentTimeGoodsProcessDto
	 * @return
	 */
	public int insert(TreatmentTimeGoodsProcessDto treatmentTimeGoodsProcessDto);

	/**
	 * @param treatmentTimeGoodsProcessDto
	 * @return
	 */
	public int update(TreatmentTimeGoodsProcessDto treatmentTimeGoodsProcessDto);

	/**
	 * @param treatmentTimeGoodsProcessDto
	 * @return
	 */
	public int delete(TreatmentTimeGoodsProcessDto treatmentTimeGoodsProcessDto);

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param reservationGoodsProcessChargeDto
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "reservation_cd", "reservation_goods_process_charge_no" })
	public TreatmentTimeGoodsProcessDto selectById(
			Integer companyCd, Integer officeCd, String termId, Integer reservationCd, Integer reservationGoodsProcessChargeDto);


	/**
	 * 商品工程測定施術時間の取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param reservationGoodsProcessChargeDto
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
				"reservation_goods_process_charge_no as reservation_goods_process_charge_no, " +
				"zikkou_flag as zikkou_flag, " +
				"treatment_start_time as treatment_start_time, " +
				"treatment_time as treatment_time, " +
				"delete_flag as delete_flag " +
		 "FROM treatment_time_goods_process " +
         "WHERE company_cd = /*companyCd*/ " +
           "AND office_cd = /*officeCd*/ " +
           "AND term_id = /*termId*/ " +
           "AND reservation_cd = /*reservationCd*/ " +
           "AND reservation_goods_process_charge_no = /*reservationGoodsProcessChargeNo*/ " +
           "AND delete_flag = false "
			)
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd", "reservationGoodsProcessChargeNo" })
	public TreatmentTimeGoodsProcessDto selectTreatmentTimeGdsPrc(
			Integer companyCd, Integer officeCd, String termId, Integer reservationCd, Integer reservationGoodsProcessChargeDto);




	/**
	 * 予約の取消し
	 *
	 * @param companyCd
	 * @param salKaiinNo
	 * @return
	 */
	@Sql(
        "update treatment_time_goods_process set delete_flag = true " +
        "where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and term_id = /*termId*/ and reservation_cd = /*reservationCd*/"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" })
	public void updateCancelReservation(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

}