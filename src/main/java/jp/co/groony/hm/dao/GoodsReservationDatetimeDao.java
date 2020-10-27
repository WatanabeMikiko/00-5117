/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.GoodsReservationDatetimeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 商品予約可能日時 DAO
 * @author kakuta
 *
 */
@S2Dao(bean=GoodsReservationDatetimeDto.class)
public interface GoodsReservationDatetimeDao {

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public GoodsReservationDatetimeDto[] selectAll();

	/**
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param grdNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "goods_id", "grd_no" })
	public GoodsReservationDatetimeDto selectById(Integer companyCd,
			Integer officeCd, String goodsId, Integer grdNo);

	/**
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param grdNo
	 * @return
	 */
	@Sql(
		"SELECT grd.* " +
		"FROM goods_reservation_datetime grd " +
		"WHERE grd.company_cd = /*companyCd*/ " +
		"AND grd.office_cd = /*officeCd*/ " +
		"AND grd.goods_id = /*goodsId*/ " +
		"AND grd.grd_date = /*grdDate*/ " +
		"ORDER BY grd.company_cd, grd.office_cd, grd.goods_id, grd.grd_date, grd.grd_start_time "
			)
	@Arguments({ "companyCd", "officeCd", "goodsId", "grdDate" })
	public List<GoodsReservationDatetimeDto> selectByGrdDate(Integer companyCd, Integer officeCd, String goodsId, Timestamp grdDate);

	/**
	 * @author kakuta
	 * 
	 * @param goodsReservationDatetimeDto
	 * @return
	 */
	public int insert(GoodsReservationDatetimeDto goodsReservationDatetimeDto);

	/**
	 * @author kakuta
	 * 
	 * @param sessionId
	 * @param companyCd
	 * @param userId
	 * @return
	 */
	@Sql(
		"INSERT INTO goods_reservation_datetime( " +
			"company_cd, office_cd, goods_id, grd_no, " +
			"grd_date, grd_start_time, grd_end_time, " +
			"reg_user, reg_date, upd_user, upd_date ) " +
		"SELECT " +
			"grdt.company_cd, grdt.office_cd, grdt.goods_id, grdt.grd_no, " +
			"grdt.grd_date, grdt.grd_start_time, grdt.grd_end_time, " + 
			"/*userId*/, current_timestamp, /*userId*/, current_timestamp " +
		"FROM goods_reservation_datetime_temp grdt " +
		"WHERE grdt.session_id = /*sessionId*/ " +
		"AND grdt.company_cd = /*companyCd*/ " +
		"AND grdt.add_flg = true "
			)
	@Arguments( {"sessionId", "companyCd", "userId" })
	public int insertGoodsReservationDatetimeTemp(String sessionId, Integer companyCd, String userId);

	/**
	 * @author kakuta
	 * 
	 * @param goodsReservationDatetimeDto
	 * @return
	 */
	public int update(GoodsReservationDatetimeDto goodsReservationDatetimeDto);

	/**
	 * @author kakuta
	 * 
	 * @param goodsReservationDatetimeDto
	 * @return
	 */
	public int delete(GoodsReservationDatetimeDto goodsReservationDatetimeDto);


	/**
	 * @author kakuta
	 * @param sessionId
	 * @param companyCd
	 * 
	 * @param goodsReservationDatetimeDto
	 * @return
	 */
	@Sql(
		"DELETE FROM goods_reservation_datetime grd " +
		"USING goods_reservation_datetime_temp grdt " +
		"WHERE grd.company_cd = grdt.company_cd " +
		"AND grd.office_cd = grdt.office_cd " +
		"AND grd.goods_id = grdt.goods_id " +
		"AND grd.grd_no = grdt.grd_no " +
		"AND grdt.session_id = /*sessionId*/ " +
		"AND grdt.company_cd = /*companyCd*/ " +
		"AND grdt.del_flg = true "
			)
	@Arguments( {"sessionId", "companyCd" })
	public int deleteGoodsReservationDatetimeTemp(String sessionId, Integer companyCd);

	/**
	 * 同一(商品ID・商品予約可能日付・商品予約可能開始時刻・商品予約可能終了時刻)レコードを削除
	 * @author kakuta
	 * 
	 * @param companyCd
	 */
	@Sql(
		"DELETE FROM goods_reservation_datetime a " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND NOT EXISTS ( " +
			"SELECT 1 FROM ( " +
				"SELECT company_cd, office_cd, goods_id, grd_date, grd_start_time, grd_end_time, MIN(grd_no) AS grd_no, COUNT(1) " +
				"FROM goods_reservation_datetime " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd, office_cd, goods_id, grd_date, grd_start_time, grd_end_time " +
				"ORDER BY grd_date  " +
			") b " +
			"WHERE a.company_cd = b.company_cd " +
			"AND a.office_cd = b.office_cd " +
			"AND a.goods_id = b.goods_id " +
			"AND a.grd_no = b.grd_no " +
		") "
			)
	@Arguments( {"companyCd" })
	public void deleteOverlapRecord(Integer companyCd);
}
