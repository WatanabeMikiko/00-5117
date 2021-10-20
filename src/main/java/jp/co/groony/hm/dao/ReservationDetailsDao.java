/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationDetailsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 予約詳細Dao
 * @author shirokawa
 *
 */
@S2Dao(bean=ReservationDetailsDto.class)
public interface ReservationDetailsDao {

	/**
	 * @return
	 */
	public ReservationDetailsDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param reservationDetailsCd
	 * @return
	 */
	@Sql(
		"select * from reservation_details " +
		"where " +
		"company_cd = /*companyCd*/ " +
		"and office_cd = /*officeCd*/ " +
		"and term_id = /*termId*/ " +
		"and reservation_cd = /*reservationCd*/ " +
		"and reservation_details_cd = /*reservationDetailsCd*/"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd", "reservationDetailsCd" })
	public ReservationDetailsDto selectById(Integer companyCd,
			Integer officeCd, String termId, Long reservationCd,
			Long reservationDetailsCd);

	/**
	 * 予約コードから取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(
		"select rd.*, g.gds_goods_name as goods_name from reservation_details rd " +
		"left outer join goods g on (g.company_cd = rd.company_cd and g.gds_goods_id = rd.goods_id) " +
		"where " +
		"rd.company_cd = /*companyCd*/ " +
		"and rd.office_cd = /*officeCd*/ " +
		"and rd.term_id = /*termId*/ " +
		"and rd.reservation_cd = /*reservationCd*/ " +
		"and rd.delete_flag != true"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" })
	public List<ReservationDetailsDto> selectByReservationCd(Integer companyCd,
			Integer officeCd, String termId, Long reservationCd);

	/**
	 * 予約コードから取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(
		"select rd.*, g.gds_goods_name as goods_name from reservation_details rd " +
		"left outer join goods g on (g.company_cd = rd.company_cd and g.gds_goods_id = rd.goods_id) " +
		"where " +
		"rd.company_cd = /*companyCd*/ " +
		"and rd.office_cd = /*officeCd*/ " +
		"and rd.reservation_cd IN /*reservationCdList*/(0,0) " +
		"and rd.delete_flag != true " +
		"order by rd.reservation_cd, rd.reservation_details_cd"
			)
	@Arguments( { "companyCd", "officeCd", "reservationCdList" })
	public List<ReservationDetailsDto> selectByReservationCdList(Integer companyCd,
			Integer officeCd, List<Long> reservationCdList);

	/**
	 * 予約から予約詳細と商品グループ名を取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"rd.*,gg.goods_group_name " +
			"FROM " +
				"reservation_details rd " +
			"INNER JOIN " +
				"goods_group gg " +
			"ON " +
				"rd.company_cd = gg.company_cd " +
				"AND rd.goods_group = gg.goods_group " +
			"WHERE " +
				"rd.company_cd = /*companyCd*/ " +
				"AND rd.office_cd = /*officeCd*/ " +
				"AND rd.term_id = /*termId*/ " +
				"AND rd.reservation_cd = /*reservationCd*/ " +
				"AND NOT rd.delete_flag "
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" })
	public List<ReservationDetailsDto> selectByReservation(Integer companyCd,Integer officeCd, String termId, Long reservationCd);

	/**
	 * 予約から予約詳細と商品グループ名を取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"count(1) " +
			"FROM " +
				"reservation_details rd " +
			"INNER JOIN " +
				"goods_group gg " +
			"ON " +
				"rd.company_cd = gg.company_cd " +
				"AND rd.goods_group = gg.goods_group " +
			"WHERE " +
				"rd.company_cd = /*companyCd*/ " +
				"AND rd.office_cd = /*officeCd*/ " +
				"AND rd.term_id = /*termId*/ " +
				"AND rd.reservation_cd = /*reservationCd*/ " +
				"AND NOT rd.delete_flag "
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" })
	public int selectCntByReservation(Integer companyCd,Integer officeCd, String termId, Long reservationCd);

	/**
	 * 予約から予約詳細と商品グループ名、商品名を取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param orderFlg ORDER BY句の有無フラグ
	 * @return
	 */
	@Sql(	"SELECT " +
				"rd.*,gg.goods_group_name AS goodsGroupName,gds.gds_goods_name AS goodsName " +
			"FROM " +
				"reservation_details rd " +
			"LEFT JOIN " +
				"goods gds " +
			"ON " +
				"gds.company_cd = rd.company_cd " +
				"AND gds.gds_goods_id = rd.goods_id " +
			"LEFT JOIN " +
				"goods_group gg " +
			"ON " +
				"gg.company_cd = rd.company_cd " +
				"AND gg.goods_group = rd.goods_group " +
			"WHERE " +
				"rd.company_cd = /*companyCd*/ " +
				"AND rd.office_cd = /*officeCd*/ " +
				"AND rd.term_id = /*termId*/ " +
				"AND rd.reservation_cd = /*reservationCd*/ " +
				"AND NOT rd.delete_flag " +
			"/*IF orderFlg == true*/ " +
				"ORDER BY " +
					"gg.dsp_order, gds.gds_goods_name_kana, gds.gds_goods_name " +
			"/*END*/ "
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd", "orderFlg" })
	public List<ReservationDetailsDto> selectGoodsByReservation(Integer companyCd,Integer officeCd, String termId, Long reservationCd, boolean orderFlg);

	@Sql(
			"SELECT " +
				"rd.*,gg.goods_group_name AS goodsGroupName,gds.gds_goods_name AS goodsName " +
			"FROM " +
				"(" +
				" SELECT " +
				"   trd.company_cd " +
				"   , trd.office_cd " +
				"   , tr.term_id " +
				"   , trd.t_reservation_cd AS reservation_cd " +
				"   , trd.t_reservation_details_cd AS reservation_details_cd" +
				"   , 1 AS reservation_goods_amount " +
				"   , g.gds_goods_group AS goods_group " +
				"   , g.gds_goods_id AS goods_id " +
				"   , false AS delete_flag " +
				" FROM " +
				"   tentative_reservation_details trd  " +
				"   INNER JOIN tentative_reservation tr  " +
				"     ON trd.t_reservation_cd = tr.t_reservation_cd  " +
				"   LEFT OUTER JOIN goods g  " +
				"     ON trd.company_cd = g.company_cd  " +
				"     AND trd.goods_id = g.gds_goods_id " +
				") rd " +
			"LEFT JOIN " +
				"goods gds " +
			"ON " +
				"gds.company_cd = rd.company_cd " +
				"AND gds.gds_goods_id = rd.goods_id " +
			"LEFT JOIN " +
				"goods_group gg " +
			"ON " +
				"gg.company_cd = rd.company_cd " +
				"AND gg.goods_group = rd.goods_group " +
			"WHERE " +
				"rd.company_cd = /*companyCd*/ " +
				"AND rd.office_cd = /*officeCd*/ " +
				"AND rd.term_id = /*termId*/ " +
				"AND rd.reservation_cd = /*reservationCd*/ " +
			"/*IF orderFlg == true*/ " +
				"ORDER BY " +
					"gg.dsp_order, gds.gds_goods_name_kana, gds.gds_goods_name " +
			"/*END*/ ")
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd", "orderFlg" })
	public List<ReservationDetailsDto> selectGoodsByTentativeReservation(Integer companyCd,Integer officeCd, String termId, Long reservationCd, boolean orderFlg);

	/**
	 * 予約明細コードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('reservation_details_reservation_details_cd_seq') AS SEQ")
	public Long getCurrvalReservationCdSeq();

	/**
	 * 予約明細コードシーケンスNEXT取得
	 * @return
	 */
	@Sql("SELECT nextval('reservation_details_reservation_details_cd_seq') AS SEQ")
	public Long getNextReservationCdSeq();

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("reservationDetailsCd")
	public int insert(ReservationDetailsDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(ReservationDetailsDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(ReservationDetailsDto dto);

	/**
	 * 予約の取消し
	 *
	 * @param companyCd
	 * @param salKaiinNo
	 * @return
	 */
	@Sql(
        "update reservation_details set delete_flag = true " +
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
		"UPDATE reservation_details tb1 " +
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
