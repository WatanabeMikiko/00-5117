/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.ReservationOshiraseCategoryDto;

/**
 * LiveMembers お知らせのカテゴリー
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ReservationOshiraseCategoryDto.class)
public interface ReservationOshiraseCategoryDao {

	/**
	 * お知らせに紐付くカテゴリ
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	@Sql(
        "select roc.*, " +
        "rocm.roc_category_name " +
        "from reservation_oshirase_category roc " +
        "inner join reservation_oshirase_category_mst rocm " +
        "on (rocm.company_cd = roc.company_cd and rocm.reservation_oshirase_category_cd = roc.reservation_oshirase_category_cd) " +
        "where " +
        "roc.company_cd = /*companyCd*/ " +
        "and roc.reservation_oshirase_id = /*reservationOshiraseId*/ " +
        "order by rocm.roc_order"
			)
	@Arguments({ "companyCd", "reservationOshiraseId" })
	public List<ReservationOshiraseCategoryDto> selectByOshiraseId(Integer companyCd, Integer reservationOshiraseId);


	/**
	 * @param reservationOshiraseCategoryDto
	 * @return
	 */
	public int insert(
			ReservationOshiraseCategoryDto reservationOshiraseCategoryDto);

	/**
	 * バッチ登録
	 *
	 * @param reservationOshiraseCategoryDtoList
	 * @return
	 */
	public int insertBatch(List<ReservationOshiraseCategoryDto> reservationOshiraseCategoryDtoList);


	/**
	 * @param reservationOshiraseCategoryDto
	 * @return
	 */
	public int update(
			ReservationOshiraseCategoryDto reservationOshiraseCategoryDto);

	/**
	 * @param reservationOshiraseCategoryDto
	 * @return
	 */
	public int delete(
			ReservationOshiraseCategoryDto reservationOshiraseCategoryDto);

	/**
	 * お知らせに紐付くカテゴリ削除
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	@Sql(
        "delete from reservation_oshirase_category " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "and reservation_oshirase_id = /*reservationOshiraseId*/ "
			)
	@Arguments({ "companyCd", "reservationOshiraseId" })
	public int deleteByOshiraseId(Integer companyCd, Integer reservationOshiraseId);

	/**
	 * カテゴリごとのお知らせ件数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
        "select " +
        "rocm.reservation_oshirase_category_cd, rocm.roc_category_name, count(1) as oshirase_cnt " +
        "from reservation_oshirase ro " +

        "left outer join reservation_oshirase_category roc " +
        "on (roc.company_cd = ro.company_cd and roc.reservation_oshirase_id = ro.reservation_oshirase_id) " +
        "left outer join reservation_oshirase_category_mst rocm " +
        "on (rocm.company_cd = roc.company_cd and rocm.reservation_oshirase_category_cd = roc.reservation_oshirase_category_cd) " +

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

		//投稿者条件 投稿者有り
		"/*IF toukouUserId != null && toukouUserId != @jp.co.groony.hm.HmConst@UNSET_TOUKOU_USER_ID*/ " +
        "and ro.ro_toukou_user_id = /*toukouUserId*/ " +
		"/*END*/ " +

		//投稿者条件 投稿者未設定のみ
		"/*IF toukouUserId != null && toukouUserId == @jp.co.groony.hm.HmConst@UNSET_TOUKOU_USER_ID*/ " +
        "and ro.ro_toukou_user_id is null " +
		"/*END*/ " +

        "group by rocm.reservation_oshirase_category_cd, rocm.roc_category_name, rocm.roc_order " +
        "order by rocm.roc_order"
			)
	@Arguments( { "companyCd", "officeCd", "kokyakuCd", "toukouUserId"})
	public List<ReservationOshiraseCategoryDto> selectOshiraseCntGroupByCategoryCd(Integer companyCd, Integer officeCd, Integer kokyakuCd, String toukouUserId);
}
