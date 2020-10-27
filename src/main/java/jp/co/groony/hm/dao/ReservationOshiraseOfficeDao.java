/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ReservationOshiraseOfficeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * LiveMembers お知らせ 公開店舗
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ReservationOshiraseOfficeDto.class)
public interface ReservationOshiraseOfficeDao {

	/**
	 * 引数店舗以外の公開店舗数
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param officeCdList
	 * @return
	 */
	@Sql(
        "select count(1) from reservation_oshirase_office " +
        "where company_cd = /*companyCd*/ " +
        "and reservation_oshirase_id = /*reservationOshiraseId*/ " +
		"and office_cd not in /*officeCdList*/(295) "
			)
	@Arguments({ "companyCd", "reservationOshiraseId", "officeCdList" })
	public int selectCntByNotInOfficeCd(Integer companyCd, Integer reservationOshiraseId, List<Integer> officeCdList);

	/**
	 * お知らせに紐付く公開店舗数
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	@Sql(
        "select count(1) from reservation_oshirase_office " +
        "where company_cd = /*companyCd*/ " +
        "and reservation_oshirase_id = /*reservationOshiraseId*/ "
			)
	@Arguments({ "companyCd", "reservationOshiraseId" })
	public int selectCntByOshiraseId(Integer companyCd, Integer reservationOshiraseId);

	/**
	 * お知らせに紐付く公開店舗
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param limitCnt
	 * @return
	 */
	@Sql(
        "select roo.*, " +
        "office.of_name " +
        "from reservation_oshirase_office roo " +
        "inner join office " +
        "on (office.company_cd = roo.company_cd and office.office_cd = roo.office_cd) " +
        "where " +
        "roo.company_cd = /*companyCd*/ " +
        "and roo.reservation_oshirase_id = /*reservationOshiraseId*/ " +
        "order by office.of_sort_no " +
		"/*IF limitCnt != null*/ " +
        	"limit /*limitCnt*/ " +
		"/*END*/ "
			)
	@Arguments({ "companyCd", "reservationOshiraseId", "limitCnt" })
	public List<ReservationOshiraseOfficeDto> selectByOshiraseId(Integer companyCd, Integer reservationOshiraseId, Integer limitCnt);

	/**
	 * @param reservationOshiraseOfficeDto
	 * @return
	 */
	public int insert(ReservationOshiraseOfficeDto reservationOshiraseOfficeDto);

	/**
	 * バッチ登録
	 *
	 * @param reservationOshiraseOfficeDtoList
	 * @return
	 */
	public int insertBatch(List<ReservationOshiraseOfficeDto> reservationOshiraseOfficeDtoList);

	/**
	 * @param reservationOshiraseOfficeDto
	 * @return
	 */
	public int update(ReservationOshiraseOfficeDto reservationOshiraseOfficeDto);

	/**
	 * @param reservationOshiraseOfficeDto
	 * @return
	 */
	public int delete(ReservationOshiraseOfficeDto reservationOshiraseOfficeDto);

	/**
	 * お知らせに紐付く公開店舗削除
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	@Sql(
        "delete from reservation_oshirase_office " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "and reservation_oshirase_id = /*reservationOshiraseId*/ "
			)
	@Arguments({ "companyCd", "reservationOshiraseId" })
	public int deleteByOshiraseId(Integer companyCd, Integer reservationOshiraseId);
}
