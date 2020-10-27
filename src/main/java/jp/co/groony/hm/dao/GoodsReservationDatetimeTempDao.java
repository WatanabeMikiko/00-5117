/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Time;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.GoodsReservationDatetimeTempDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 商品予約可能日時テンポラリ DAO
 * @author kakuta
 *
 */
@S2Dao(bean=GoodsReservationDatetimeTempDto.class)
public interface GoodsReservationDatetimeTempDao {

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	public GoodsReservationDatetimeTempDto[] selectAll();

	/**
	 * @author kakuta
	 *
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param grdNo
	 * @return
	 */
	@Arguments({ "session_id", "company_cd", "office_cd", "goods_id", "grd_no" })
	public GoodsReservationDatetimeTempDto selectById(String sessionId,
			Integer companyCd, Integer officeCd, String goodsId, Integer grdNo);

	/**
	 * @author kakuta
	 * @param sessionId
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"SELECT COUNT(1) " +
		"FROM goods_reservation_datetime_temp grdt " +

		"LEFT JOIN office o " +
		"ON grdt.company_cd = o.company_cd " +
		"AND grdt.office_cd = o.office_cd " +

		"LEFT JOIN goods g " +
		"ON grdt.company_cd = g.company_cd " +
		"AND grdt.goods_id = g.gds_goods_id " +

		"WHERE grdt.session_id = /*sessionId*/ " +
		"AND grdt.company_cd = /*companyCd*/ " +
		"AND grdt.del_flg = false " +
		"/*IF schOfficeCd != null && schOfficeCd != ''*/AND grdt.office_cd = /*schOfficeCd*//*END*/ " +
		"/*IF schGoodsName != null && schGoodsName != ''*/AND g.gds_goods_name LIKE '%' || /*schGoodsName*/ || '%'/*END*/ "
			)
	@Arguments( {"sessionId", "companyCd", "schOfficeCd", "schGoodsName" })
	public int selectCountByCompanyCd(String sessionId, Integer companyCd, Integer schOfficeCd, String schGoodsName);

	/**
	 * @author kakuta
	 * @param sessionId
	 * @param companyCd
	 * @param dispCntFrom
	 * @param dispCnt
	 * @param schOfficeCd
	 * @param schGoodsName
	 * @return
	 */
	@Sql(
		"SELECT " +
			"grdt.*, " +
			"o.of_name, " +
			"gg.goods_group_name, " +
			"g.gds_goods_name, " +
			"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
		"FROM goods_reservation_datetime_temp grdt " +

		"LEFT JOIN office o " +
		"ON grdt.company_cd = o.company_cd " +
		"AND grdt.office_cd = o.office_cd " +

		"LEFT JOIN goods g " +
		"ON grdt.company_cd = g.company_cd " +
		"AND grdt.goods_id = g.gds_goods_id " +

		"LEFT JOIN goods_group gg " +
		"ON g.company_cd = gg.company_cd " +
		"AND g.gds_goods_group = gg.goods_group " +

		"WHERE grdt.session_id = /*sessionId*/ " +
		"AND grdt.company_cd = /*companyCd*/ " +
		"AND grdt.del_flg = false " +
		"/*IF schOfficeCd != null && schOfficeCd != ''*/AND grdt.office_cd = /*schOfficeCd*//*END*/ " +
		"/*IF schGoodsName != null && schGoodsName != ''*/AND g.gds_goods_name LIKE '%' || /*schGoodsName*/ || '%'/*END*/ " +
		"ORDER BY o.of_sort_no, grdt.office_cd,  grdt.grd_date,  grdt.grd_start_time,  grdt.grd_end_time, gg.dsp_order, g.gds_goods_name_kana, g.gds_goods_name, g.gds_goods_id " +
		"/*IF dispCntFrom > -1 && dispCnt > -1*/OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*//*END*/ "
			)
	@Arguments( {"sessionId", "companyCd", "schOfficeCd", "schGoodsName", "dispCntFrom", "dispCnt" })
	public List<GoodsReservationDatetimeTempDto> selectByCompanyCd(
			String sessionId, Integer companyCd, Integer schOfficeCd, String schGoodsName, int dispCntFrom, int dispCnt);

	/**
	 * @author kakuta
	 *
	 * @param goodsReservationDatetimeTempDto
	 * @return
	 */
	@NoPersistentProperty("grdNo")
	public int insert(GoodsReservationDatetimeTempDto goodsReservationDatetimeTempDto);

	/**
	 * @author kakuta
	 *
	 * @param sessionId
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"INSERT INTO goods_reservation_datetime_temp( " +
			"session_id, company_cd, office_cd, goods_id, grd_no, grd_date, grd_start_time, grd_end_time) " +
		"SELECT /*sessionId*/, company_cd, office_cd, goods_id, grd_no, grd_date, grd_start_time, grd_end_time " +
		"FROM goods_reservation_datetime grd " +
		"WHERE grd.company_cd = /*companyCd*/ "
			)
	@Arguments( {"sessionId", "companyCd" })
	public int insertGoodsReservationDatetime(String sessionId, Integer companyCd);

	/**
	 * @author kakuta
	 *
	 * @param sessionId
	 * @param companyCd
	 * @param officeCdList
	 * @param grdDateStart
	 * @param grdDateEnd
	 * @param grdStartTime
	 * @param grdEndTime
	 * @param weekList
	 * @param dowList
	 * @return
	 */
	@Sql(
		"INSERT INTO goods_reservation_datetime_temp( " +
			"session_id, " +
			"company_cd, " +
			"office_cd, " +
			"goods_id, " +
			"grd_date, " +
			"grd_start_time, " +
			"grd_end_time, " +
			"add_flg ) " +
		"SELECT " +
			"/*sessionId*/'DB42D1AE28DDD28BD93D6BEE26B04261' AS session_id, " +
			"o.company_cd AS company_cd, " +
			"o.office_cd AS office_cd, " +
			"/*goodsId*/'0-0-1663' AS goods_id, " +
			"d.grd_date, " +
			"d.grd_start_time, " +
			"d.grd_end_time, " +
			"true AS add_flg " +
		"FROM ( " +
			"SELECT " +
				"CAST(CAST(/*grdDateStart*/'2014/03/01' AS DATE) + (cast('1 days' AS INTERVAL) * days_count) AS TIMESTAMP) AS grd_date, " +
				"CAST(CAST(/*grdDateStart*/'2014/03/01' AS DATE) + (cast('1 days' AS INTERVAL) * days_count) AS TIMESTAMP) + CAST(/*grdStartTime*/'10:00' AS TIME) AS grd_start_time, " +
				"CAST(CAST(/*grdDateStart*/'2014/03/01' AS DATE) + (cast('1 days' AS INTERVAL) * days_count) AS TIMESTAMP) + CAST(/*grdEndTime*/'11:00' AS TIME) AS grd_end_time " +
			"FROM days " +
			"WHERE CAST(/*grdDateStart*/'2014/03/01' AS DATE) + (cast('1 days' AS INTERVAL) * days_count) <= CAST(/*grdDateEnd*/'2014/04/30' AS DATE) " +
			"AND TRUNC(EXTRACT(DAY FROM CAST(/*grdDateStart*/'2014/03/01' AS DATE) + (cast('1 days' AS INTERVAL) * days_count)) / 7 + 0.999) IN /*weekList*/(1) " +
			"AND EXTRACT(DOW FROM CAST(/*grdDateStart*/'2014/03/01' AS DATE) + (cast('1 days' AS INTERVAL) * days_count)) + 1 IN /*dowList*/(1) " +
			") d " +
		"LEFT JOIN ( " +
			"SELECT * " +
			"FROM office " +
			"WHERE company_cd = /*companyCd*/310 " +
			"AND office_cd IN /*officeCdList*/(295) " +
			") o " +
		"ON true " +
		"ORDER BY o.office_cd, d.grd_date, d.grd_start_time, d.grd_end_time "
			)
	@Arguments( {"sessionId", "companyCd", "officeCdList", "goodsId", "grdDateStart", "grdDateEnd", "grdStartTime", "grdEndTime", "weekList", "dowList" })
	public int insertDate(
			String sessionId, Integer companyCd, List<Integer> officeCdList, String goodsId,
			Timestamp grdDateStart, Timestamp grdDateEnd, Time grdStartTime, Time grdEndTime,
			List<Integer> weekList, List<Integer> dowList);

	/**
	 * @author kakuta
	 *
	 * @param goodsReservationDatetimeTempDto
	 * @return
	 */
	public int update(
			GoodsReservationDatetimeTempDto goodsReservationDatetimeTempDto);

	/**
	 * @author kakuta
	 *
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param grdNo
	 * @return
	 */
	@Sql(
		"UPDATE goods_reservation_datetime_temp " +
		"SET del_flg = true " +
		"WHERE session_id = /*sessionId*/ " +
		"AND company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND goods_id = /*goodsId*/ " +
		"AND grd_no = /*grdNo*/ "
			)
	@Arguments({ "sessionId", "companyCd", "officeCd", "goodsId", "grdNo" })
	public int updateDelFlg(
			String sessionId, Integer companyCd, Integer officeCd, String goodsId, Integer grdNo);

	/**
	 * @author kakuta
	 *
	 * @param goodsReservationDatetimeTempDto
	 * @return
	 */
	public int delete(
			GoodsReservationDatetimeTempDto goodsReservationDatetimeTempDto);

	/**
	 * @author kakuta
	 *
	 * @param sessionId
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"DELETE FROM goods_reservation_datetime_temp " +
		"WHERE session_id = /*sessionId*/ " +
		"AND company_cd = /*companyCd*/ "
			)
	@Arguments({ "sessionId", "companyCd" })
	public int deleteByCompanyCd(String sessionId, Integer companyCd);

	/**
	 * 同一(商品ID・商品予約可能日付・商品予約可能開始時刻・商品予約可能終了時刻)レコードを削除
	 * @author kakuta
	 * 
	 * @param sessionId
	 * @param companyCd
	 */
	@Sql(
		"DELETE FROM goods_reservation_datetime_temp a " +
		"WHERE session_id = /*sessionId*/ " +
		"AND company_cd = /*companyCd*/ " +
		"AND NOT EXISTS ( " +
			"SELECT 1 FROM ( " +
				"SELECT company_cd, office_cd, goods_id, grd_date, grd_start_time, grd_end_time, MIN(grd_no) AS grd_no, COUNT(1) " +
				"FROM goods_reservation_datetime_temp " +
				"WHERE session_id = /*sessionId*/ " +
				"AND company_cd = /*companyCd*/ " +
				"GROUP BY company_cd, office_cd, goods_id, grd_date, grd_start_time, grd_end_time " +
				"ORDER BY grd_date  " +
			") b " +
			"WHERE a.company_cd = b.company_cd " +
			"AND a.office_cd = b.office_cd " +
			"AND a.goods_id = b.goods_id " +
			"AND a.grd_no = b.grd_no " +
		")"
			)
	@Arguments({ "sessionId", "companyCd" })
	public void deleteOverlapRecord(String sessionId, Integer companyCd);
}
