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
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;

/**
 * 予約特定機材
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ReservationSpecificEquipmentDto.class)
public interface ReservationSpecificEquipmentDao {

	/**
	 * @return
	 */
	public ReservationSpecificEquipmentDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param reservationSpecificEquipmentCd
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "reservation_cd",
			"reservation_specific_equipment_cd" })
	public ReservationSpecificEquipmentDto selectById(Integer companyCd,
			Integer officeCd, String termId, Long reservationCd,
			Integer reservationSpecificEquipmentCd);


	/**
	 * 期間内の予約特定機材を取得する。
	 * @param companyCd 　    会社コード
	 * @param officeCd        オフィスコード
	 * @param tantouId        担当ID
	 * @param reservationDate 予約日
	 * @param startTime       開始日時
	 * @param endTime         終了日時
	 * @return
	 */
	@Sql(	"SELECT rse.* " +
			  "FROM reservation r "+
			  "INNER JOIN reservation_specific_equipment rse " +
			  "ON rse.company_cd = /*companyCd*/ " +
			  "AND rse.office_cd = /*officeCd*/ " +
			  "AND r.term_id = rse.term_id " +
			  "AND r.reservation_cd = rse.reservation_cd " +
			  "AND NOT rse.rse_delete_flag " +
			  "/*IF startTime != null*/AND rse.rse_end_time > /*startTime*//*END*/ " +
			  "/*IF endTime != null*/AND rse.rse_start_time < /*endTime*//*END*/ " +
			  "/*IF equipmentIdList != null && equipmentIdList.size() > 0*/AND rse.equipment_id IN /*equipmentIdList*/(0) /*END*/ " +
			  "WHERE r.company_cd = /*companyCd*/ " +
			   "AND r.office_cd = /*officeCd*/ " +
			  "/*IF tantouId != null*/AND r.tantou_id = /*tantouId*//*END*/ " +
			  "/*IF reservationDate != null*/AND r.reservation_date = /*reservationDate*//*END*/ " +
			  "/*IF beforeOfficeCd != null && beforeTermId != null && beforeReservationCd != null*/" +
			   "AND NOT (r.office_cd = /*beforeOfficeCd*/ AND r.term_id = /*beforeTermId*/ AND r.reservation_cd = /*beforeReservationCd*/) " +
			  "/*END*/" +
			   "AND NOT r.delete_flag " +
		  "ORDER BY r.reservation_start_time ASC, r.reservation_end_time ASC, r.tantou_id ASC "
			)
	@Arguments( { "companyCd", "officeCd", "tantouId", "reservationDate", "startTime", "endTime", "beforeOfficeCd", "beforeTermId", "beforeReservationCd", "equipmentIdList" } )
	public List<ReservationSpecificEquipmentDto> selectReservationSpecificEquipmentByPeriod(
			Integer companyCd, Integer officeCd, String tantouId, Timestamp reservationDate, Timestamp startTime, Timestamp endTime,
			Integer beforeOfficeCd, String beforeTermId, Long beforeReservationCd, List<Integer> equipmentIdList);

	/**
	 * 予約内での最大予約特定機材コードを取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"COALESCE(MAX(reservation_specific_equipment_cd), 0) " +
			"FROM " +
				"reservation_specific_equipment " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND reservation_cd = /*reservationCd*/ ")
	@Arguments({"companyCd", "officeCd", "termId", "reservationCd"})
	public Integer selectMaxReservationSpecificEquipmentCd(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * 予約コードから取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"rse.*, " +
				"seq.seq_equipment_quantity as seq_equipment_quantity " +
			"FROM " +
				"reservation_specific_equipment rse " +
				"left outer join specific_equipment_quantity seq on (rse.company_cd = seq.company_cd and rse.equipment_id = seq.equipment_id and rse.office_cd = seq.office_cd) " +
			"WHERE " +
				"rse.company_cd = /*companyCd*/ " +
				"AND rse.office_cd = /*officeCd*/ " +
				"AND rse.term_id = /*termId*/ " +
				"AND rse.reservation_cd = /*reservationCd*/ " +
				"AND rse.rse_delete_flag != true"
		)
	@Arguments({"companyCd", "officeCd", "termId", "reservationCd"})
	public List<ReservationSpecificEquipmentDto> selectByReservationCd(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * @param reservationSpecificEquipmentDto
	 * @return
	 */
	public int insert(
			ReservationSpecificEquipmentDto reservationSpecificEquipmentDto);

	/**
	 * @param reservationSpecificEquipmentDto
	 * @return
	 */
	public int update(
			ReservationSpecificEquipmentDto reservationSpecificEquipmentDto);

	/**
	 * @param reservationSpecificEquipmentDto
	 * @return
	 */
	public int delete(
			ReservationSpecificEquipmentDto reservationSpecificEquipmentDto);



	/**
	 * 特定機材利用商品テーブルから商品コードをキーに特定機材を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param roundNo
	 * @param rseStartTime 予約開始時間 'yyyymmdd HH24MISS'
	 * @param rseEndTime 予約終了時間 'yyyymmdd HH24MISS'
	 * @return
	 */
	@Sql(
        "select " +
        "gse.company_cd as company_cd, " +
        "gse.gds_goods_id as gds_goods_id, " +
        "gse.round_no as round_no, " +
        "gse.equipment_id as equipment_id, " +
        "gse.gse_serial_number as gse_serial_number, " +
        "se.se_equipment_name as rse_equipment_name, " +
        "se.se_equipment_name_short as rse_equipment_name_short, " +
        "seq.seq_equipment_quantity as seq_equipment_quantity, " +
        "to_timestamp(/*rseStartTime*/, 'yyyy-mm-dd hh24:mi:ss') as rseStartTime, " +
        "to_timestamp(/*rseEndTime*/, 'yyyy-mm-dd hh24:mi:ss') as rseEndTime " +
        "from " +
        "goods_specific_equipment gse " +
        "inner join specific_equipment se on (gse.company_cd = se.company_cd and gse.equipment_id = se.equipment_id) " +
		"inner join specific_equipment_quantity seq on (gse.company_cd = seq.company_cd and gse.equipment_id = seq.equipment_id and seq.office_cd = /*officeCd*/) " +
        "where gse.company_cd = /*companyCd*/ " +
        "and gse.gds_goods_id = /*goodsId*/ " +
        "and gse.round_no = /*roundNo*/ " +
        "and gse.mmfgd_round_no = /*mmfgdRoundNo*/ " +
        "order by gse.dsp_order"
				)
	@Arguments({"companyCd", "officeCd", "goodsId", "roundNo", "mmfgdRoundNo", "rseStartTime", "rseEndTime"})
	public List<ReservationSpecificEquipmentDto> selectGoodsSpecificByGoodsId(Integer companyCd, Integer officeCd, String goodsId, Integer roundNo, Integer mmfgdRoundNo, Timestamp rseStartTime, Timestamp rseEndTime);

	/**
	 * 特定機材利用商品テーブルから商品コードをキーに特定機材を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param mmfgdRoundNo
	 * @param rseStartTime 予約開始時間 'yyyymmdd HH24MISS'
	 * @param rseEndTime 予約終了時間 'yyyymmdd HH24MISS'
	 * @return
	 */
	@Sql(
        "select " +
        "gse.company_cd as company_cd, " +
        "gse.gds_goods_id as gds_goods_id, " +
        "gse.mmfgd_round_no as mmfgd_round_no, " +
        "gse.equipment_id as equipment_id, " +
        "gse.gse_serial_number as gse_serial_number, " +
        "se.se_equipment_name as rse_equipment_name, " +
        "se.se_equipment_name_short as rse_equipment_name_short, " +
        "seq.seq_equipment_quantity as seq_equipment_quantity, " +
        "to_timestamp(/*rseStartTime*/, 'yyyy-mm-dd hh24:mi:ss') as rseStartTime, " +
        "to_timestamp(/*rseEndTime*/, 'yyyy-mm-dd hh24:mi:ss') as rseEndTime " +
        "from " +
        "goods_specific_equipment gse " +
        "inner join specific_equipment se on (gse.company_cd = se.company_cd and gse.equipment_id = se.equipment_id) " +
		"inner join specific_equipment_quantity seq on (gse.company_cd = seq.company_cd and gse.equipment_id = seq.equipment_id and seq.office_cd = /*officeCd*/) " +
        "where gse.company_cd = /*companyCd*/ " +
        "and gse.gds_goods_id = /*goodsId*/ " +
        "and gse.mmfgd_round_no = /*mmfgdRoundNo*/ " +
        "order by gse.dsp_order"
				)
	@Arguments({"companyCd", "officeCd", "goodsId", "mmfgdRoundNo", "rseStartTime", "rseEndTime"})
	public List<ReservationSpecificEquipmentDto> selectmmGoodsSpecificByGoodsId(Integer companyCd, Integer officeCd, String goodsId, Integer mmfgdRoundNo, Timestamp rseStartTime, Timestamp rseEndTime);

	/**
	 * 当日分の予約特定機材を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param rseStartTime
	 * @param rseEndTime
	 * @return
	 */
	@Sql(
        "select " +
        "rse.company_cd as company_cd, " +
        "rse.office_cd as office_cd, " +
        "rse.term_id as term_id, " +
        "rse.reservation_cd as reservation_cd, " +
        "rse.gds_goods_id as gds_goods_id, " +
        "rse.equipment_id as equipment_id, " +
        "rse.gse_serial_number as gse_serial_number, " +
        "rse.rse_start_time as rse_start_time, " +
        "rse.rse_end_time as rse_end_time, " +
        "rse.reservation_date as reservation_date, " +
        "rse.reservation_specific_equipment_cd as reservation_specific_equipment_cd, " +
        "rse.reservation_details_cd as reservation_details_cd, " +
        "rse.sales_course_tickets_no as sales_course_tickets_no, " +
        "rse.round_no as round_no, " +
    	"rse.smmft_office_cd as smmft_office_cd, " +
    	"rse.smmft_term_id as smmft_term_id, " +
    	"rse.smmft_smmfg_no as smmft_smmfg_no, " +
    	"rse.smmft_regist_kbn as smmft_regist_kbn, " +
    	"rse.smmft_smmfp_no as smmft_smmfp_no, " +
    	"rse.smmft_smmft_no as smmft_smmft_no, " +
    	"rse.smmft_org_round_no as smmft_org_round_no, " +
        "r.completed_flag as rse_completed_flag, " +
        "kvi.kvi_visit_count as rse_kvi_visit_count, " +
        "r.nominate_flg as rse_nominate_flg, " +
        "r.kya_name as equipment_kya_name, " +
        "r.kya_name_sei as kya_name_sei, " +
        "r.kya_name_mei as kya_name_mei, " +
        "r.kya_sex as kya_sex, " +
        "r.kya_tel as kya_tel, " +
        "r.kaiin_no as kaiin_no, " +
        "r.manager_reg_flg as rse_manager_reg_flg, " +
		"/*IF startTime != null*/EXTRACT(EPOCH FROM date_trunc('minute',rse.rse_start_time - to_timestamp(/*startTime*/,'YYYY-MM-DD HH24:MI:SS') ) ) / 60 AS relative_start_minute,/*END*/ " +
		"EXTRACT(EPOCH FROM date_trunc('minute',rse.rse_end_time - rse.rse_start_time) ) / 60 AS reservation_minute " +
        "from " +
        "reservation_specific_equipment rse " +
        "left join specific_equipment_quantity seq on (rse.company_cd = seq.company_cd and seq.office_cd = rse.office_cd and rse.equipment_id = seq.equipment_id) " +
        "inner join reservation r on (rse.company_cd = r.company_cd and rse.office_cd = r.office_cd and rse.term_id = r.term_id and rse.reservation_cd = r.reservation_cd) " +
        "left join kokyaku_visit_info kvi on (r.company_cd = kvi.company_cd and r.office_cd = kvi.office_cd and r.kaiin_no = kvi.kvi_kaiin_no) " +
        "where " +
        "r.delete_flag = false " +
        "and rse.rse_delete_flag = false " +
        "and rse.company_cd = /*companyCd*/ " +
        "and rse.office_cd = /*officeCd*/ " +
        "and to_char(rse.reservation_date, 'yyyymmdd') = /*reservationDate*/ " +
        "and to_char(rse.rse_start_time, 'yyyymmdd HH24MIss') < /*rseStartTime*/ " +
        "and to_char(rse.rse_end_time, 'yyyymmdd HH24MIss') > /*rseEndTime*/ " +
        "/*IF equipmentIdList != null*/and rse.equipment_id in /*equipmentIdList*/(1)/*END*/ " +
        "/*IF excludeReservationCd != null*/and rse.reservation_cd != /*excludeReservationCd*//*END*/ " +
        "order by seq.dsp_order is null asc, seq.dsp_order, seq.seq_equipment_quantity is null asc, rse.equipment_id," +
        "rse.rse_start_time, rse.rse_end_time, " +
        "rse.office_cd, rse.term_id, rse.reservation_cd, rse.gds_goods_id, rse.equipment_id, rse.gse_serial_number"
				)
	@Arguments({"companyCd", "officeCd", "reservationDate", "rseStartTime", "rseEndTime", "equipmentIdList", "excludeReservationCd", "startTime"})
	public List<ReservationSpecificEquipmentDto> selectReservation2AllEquipment(Integer companyCd, Integer officeCd,
			String reservationDate, String rseStartTime, String rseEndTime, List<Integer> equipmentIdList, Integer excludeReservationCd, Timestamp startTime);



	/**
	 * 予約詳細により特定機材を取得（通常技術用）
	 *
	 * 最初のselectは予約詳細に紐付く特定機材
	 * unionのselectは予約後、バークエンドで商品に追加された特定機材
	 *
	 * @param db
	 * @param reservationDetailDto
	 * @return
	 */
	@Sql(
        "select " +
        "company_cd, " +
        "/*reservationDetailsDto.officeCd*/ as office_cd, " +
        "/*reservationDetailsDto.termId*/ as term_id, " +
        "/*reservationDetailsDto.reservationCd*/ as reservation_cd, " +
        "gds_goods_id, " +
        "equipment_id, " +
        "gse_serial_number, " +
        "se_equipment_name as rse_equipment_name, " +
        "se_equipment_name_short as rse_equipment_name_short, " +
        "rse_start_time, " +
        "rse_end_time, " +
        "dsp_order, " +
        "reservation_details_cd, " +
        "round_no, " +
        "rse_delete_flag, " +
        "reservation_specific_equipment_cd, " +
        "seq_equipment_quantity " +
        "from " +
        "( " +
        "select " +
        "rse.company_cd as company_cd, " +
        "rse.gds_goods_id as gds_goods_id, " +
        "rse.equipment_id as equipment_id, " +
        "rse.gse_serial_number as gse_serial_number, " +
        "case " +
        "when gse.se_equipment_name is not null then gse.se_equipment_name else rse.rse_equipment_name " +
        "end as se_equipment_name, " +
        "case " +
        "when gse.se_equipment_name_short is not null then gse.se_equipment_name_short else rse.rse_equipment_name_short " +
        "end as se_equipment_name_short, " +
        "rse.rse_start_time as rse_start_time, " +
        "rse.rse_end_time as rse_end_time, " +
        "gse.dsp_order, " +
        "rse.reservation_details_cd, " +
        "rse.round_no, " +
        "rse.rse_delete_flag as rse_delete_flag, " +
        "rse.reservation_specific_equipment_cd as reservation_specific_equipment_cd, " +
        "gse.seq_equipment_quantity as seq_equipment_quantity " +
        "from " +
        "reservation_specific_equipment rse " +
        "left join " +
        "( " +
        "select " +
        "gse.company_cd as company_cd, " +
        "gse.gds_goods_id as gds_goods_id, " +
        "gse.equipment_id as equipment_id, " +
        "gse.gse_serial_number as gse_serial_number, " +
        "se.se_equipment_name as se_equipment_name, " +
        "se.se_equipment_name_short as se_equipment_name_short, " +
        "gse.dsp_order, " +
        "gse.round_no, " +
        "seq.seq_equipment_quantity " +
        "from " +
        "goods_specific_equipment gse " +
        "inner join specific_equipment se on (gse.company_cd = se.company_cd and gse.equipment_id = se.equipment_id) " +
        "inner join specific_equipment_quantity seq on (gse.company_cd = seq.company_cd and gse.equipment_id = seq.equipment_id and seq.office_cd = /*reservationDetailsDto.officeCd*/) " +
        "where gse.company_cd = /*reservationDetailsDto.companyCd*/ " +
        "and gse.gds_goods_id = /*reservationDetailsDto.goodsId*/ " +
        "and gse.round_no = 0 " +
        "and gse.mmfgd_round_no = 0 " +
        ") gse on (rse.company_cd = gse.company_cd and rse.gds_goods_id = gse.gds_goods_id and rse.round_no = gse.round_no and rse.equipment_id = gse.equipment_id and rse.gse_serial_number = gse.gse_serial_number) " +
        "where " +
        "rse.rse_delete_flag = false and rse.company_cd = /*reservationDetailsDto.companyCd*/ and rse.office_cd = /*reservationDetailsDto.officeCd*/ and rse.term_id = /*reservationDetailsDto.termId*/ and rse.reservation_cd = /*reservationDetailsDto.reservationCd*/ " +
        "and rse.reservation_details_cd = /*reservationDetailsDto.reservationDetailsCd*/ " +
        "and rse.gds_goods_id = /*reservationDetailsDto.goodsId*/ " +
        "and rse.round_no = 0 " +
        "and COALESCE(rse.smmft_org_round_no, 0) = 0 " +
        "union " +
        "select " +
        "gse.company_cd as company_cd, " +
        "gse.gds_goods_id as gds_goods_id, " +
        "gse.equipment_id as equipment_id, " +
        "gse.gse_serial_number as gse_serial_number, " +
        "se.se_equipment_name as se_equipment_name, " +
        "se.se_equipment_name_short as se_equipment_name_short, " +
        "null as rse_start_time, " +
        "null as rse_end_time, " +
        "gse.dsp_order, " +
        "null as reservation_details_cd, " +
        "gse.round_no, " +
        "true as rse_delete_flag, " +
        "null as reservation_specific_equipment_cd, " +
        "seq.seq_equipment_quantity " +
        "from " +
        "goods_specific_equipment gse " +
        "inner join specific_equipment se on (gse.company_cd = se.company_cd and gse.equipment_id = se.equipment_id) " +
        "inner join specific_equipment_quantity seq on (gse.company_cd = seq.company_cd and gse.equipment_id = seq.equipment_id and seq.office_cd = /*reservationDetailsDto.officeCd*/) " +
        "where gse.company_cd = /*reservationDetailsDto.companyCd*/ " +
        "and gse.gds_goods_id = /*reservationDetailsDto.goodsId*/ " +
        "and gse.round_no = 0 " +
        "and gse.mmfgd_round_no = 0 " +
        "and not exists " +
        "(select 1 from reservation_specific_equipment " +
        "where rse_delete_flag = false and company_cd = /*reservationDetailsDto.companyCd*/ and office_cd = /*reservationDetailsDto.officeCd*/ and term_id = /*reservationDetailsDto.termId*/ and reservation_cd = /*reservationDetailsDto.reservationCd*/ and reservation_details_cd = /*reservationDetailsDto.reservationDetailsCd*/ " +
        "and company_cd = gse.company_cd and gds_goods_id = gse.gds_goods_id and round_no = gse.round_no and equipment_id = gse.equipment_id and gse_serial_number = gse.gse_serial_number) " +
        ") as t1 " +
        "order by dsp_order is null asc, dsp_order, equipment_id, gse_serial_number"
				)
	@Arguments({"reservationDetailsDto"})
	public List<ReservationSpecificEquipmentDto> selectReservationEquipmentByReservationGoods(ReservationDetailsDto reservationDetailsDto);


	/**
	 * 予約詳細により特定機材を取得（コースチケット用）
	 *
	 * 最初のselectは販売済コースチケット明細に紐付く特定機材
	 * unionのselectは予約後、バークエンドで商品に追加された特定機材
	 *
	 * @param db
	 * @param reservationDetailDto
	 * @return
	 */
	@Sql(
        "select " +
        "company_cd, " +
        "/*salesCourseTicketsDetailsDto.reserveOfficeCd*/ as office_cd, " +
        "/*salesCourseTicketsDetailsDto.reserveTermId*/ as term_id, " +
        "/*salesCourseTicketsDetailsDto.reservationCd*/ as reservation_cd, " +
        "gds_goods_id, " +
        "equipment_id, " +
        "gse_serial_number, " +
        "se_equipment_name as rse_equipment_name, " +
        "se_equipment_name_short as rse_equipment_name_short, " +
        "rse_start_time, " +
        "rse_end_time, " +
        "dsp_order, " +
        "sales_course_tickets_no, " +
        "round_no, " +
        "rse_delete_flag, " +
        "reservation_specific_equipment_cd, " +
        "seq_equipment_quantity " +
        "from " +
        "( " +
        "select " +
        "rse.company_cd as company_cd, " +
        "rse.gds_goods_id as gds_goods_id, " +
        "rse.equipment_id as equipment_id, " +
        "rse.gse_serial_number as gse_serial_number, " +
        "case " +
        "when gse.se_equipment_name is not null then gse.se_equipment_name else rse.rse_equipment_name " +
        "end as se_equipment_name, " +
        "case " +
        "when gse.se_equipment_name_short is not null then gse.se_equipment_name_short else rse.rse_equipment_name_short " +
        "end as se_equipment_name_short, " +
        "rse.rse_start_time as rse_start_time, " +
        "rse.rse_end_time as rse_end_time, " +
        "gse.dsp_order, " +
        "rse.sales_course_tickets_no, " +
        "rse.round_no, " +
        "rse.rse_delete_flag as rse_delete_flag, " +
        "rse.reservation_specific_equipment_cd as reservation_specific_equipment_cd, " +
        "gse.seq_equipment_quantity as seq_equipment_quantity " +
        "from " +
        "reservation_specific_equipment rse " +
        "left join " +
        "( " +
        "select " +
        "gse.company_cd as company_cd, " +
        "gse.gds_goods_id as gds_goods_id, " +
        "gse.equipment_id as equipment_id, " +
        "gse.gse_serial_number as gse_serial_number, " +
        "se.se_equipment_name as se_equipment_name, " +
        "se.se_equipment_name_short as se_equipment_name_short, " +
        "gse.dsp_order, " +
        "gse.round_no, " +
        "seq.seq_equipment_quantity " +
        "from " +
        "goods_specific_equipment gse " +
        "inner join specific_equipment se on (gse.company_cd = se.company_cd and gse.equipment_id = se.equipment_id) " +
        "inner join specific_equipment_quantity seq on (gse.company_cd = seq.company_cd and gse.equipment_id = seq.equipment_id and seq.office_cd = /*salesCourseTicketsDetailsDto.reserveOfficeCd*/) " +
        "where gse.company_cd = /*salesCourseTicketsDetailsDto.companyCd*/ " +
        "and gse.gds_goods_id = /*salesCourseTicketsDetailsDto.goodsId*/ " +
        "and gse.round_no = /*salesCourseTicketsDetailsDto.salesRoundNo*/ " +
        ") gse on (rse.company_cd = gse.company_cd and rse.gds_goods_id = gse.gds_goods_id and rse.round_no = gse.round_no and rse.equipment_id = gse.equipment_id and rse.gse_serial_number = gse.gse_serial_number) " +
        "where " +
        "rse.rse_delete_flag = false and rse.company_cd = /*salesCourseTicketsDetailsDto.companyCd*/ and rse.office_cd = /*salesCourseTicketsDetailsDto.reserveOfficeCd*/ and rse.term_id = /*salesCourseTicketsDetailsDto.reserveTermId*/ and rse.reservation_cd = /*salesCourseTicketsDetailsDto.reservationCd*/ " +
        "and rse.sales_course_tickets_no = /*salesCourseTicketsDetailsDto.salesCourseTicketsNo*/ " +
        "and rse.gds_goods_id = /*salesCourseTicketsDetailsDto.goodsId*/ " +
        "and rse.round_no = /*salesCourseTicketsDetailsDto.salesRoundNo*/ " +
        "union " +
        "select " +
        "gse.company_cd as company_cd, " +
        "gse.gds_goods_id as gds_goods_id, " +
        "gse.equipment_id as equipment_id, " +
        "gse.gse_serial_number as gse_serial_number, " +
        "se.se_equipment_name as se_equipment_name, " +
        "se.se_equipment_name_short as se_equipment_name_short, " +
        "null as rse_start_time, " +
        "null as rse_end_time, " +
        "gse.dsp_order, " +
        "null as sales_course_tickets_no, " +
        "gse.round_no, " +
        "true as rse_delete_flag, " +
        "null as reservation_specific_equipment_cd, " +
        "seq.seq_equipment_quantity " +
        "from " +
        "goods_specific_equipment gse " +
        "inner join specific_equipment se on (gse.company_cd = se.company_cd and gse.equipment_id = se.equipment_id) " +
        "inner join specific_equipment_quantity seq on (gse.company_cd = seq.company_cd and gse.equipment_id = seq.equipment_id and seq.office_cd = /*salesCourseTicketsDetailsDto.reserveOfficeCd*/) " +
        "where gse.company_cd = /*salesCourseTicketsDetailsDto.companyCd*/ " +
        "and gse.gds_goods_id = /*salesCourseTicketsDetailsDto.goodsId*/ " +
        "and gse.round_no = /*salesCourseTicketsDetailsDto.salesRoundNo*/ " +
        "and not exists " +
        "(select 1 from reservation_specific_equipment " +
        "where rse_delete_flag = false and company_cd = /*salesCourseTicketsDetailsDto.companyCd*/ and office_cd = /*salesCourseTicketsDetailsDto.reserveOfficeCd*/ and term_id = /*salesCourseTicketsDetailsDto.reserveTermId*/ and reservation_cd = /*salesCourseTicketsDetailsDto.reservationCd*/ and sales_course_tickets_no = /*salesCourseTicketsDetailsDto.salesCourseTicketsNo*/ " +
        "and company_cd = gse.company_cd and gds_goods_id = gse.gds_goods_id and round_no = gse.round_no and equipment_id = gse.equipment_id and gse_serial_number = gse.gse_serial_number) " +
        ") as t1 " +
        "order by dsp_order is null asc, dsp_order, equipment_id, gse_serial_number"
				)
	@Arguments({"salesCourseTicketsDetailsDto"})
	public List<ReservationSpecificEquipmentDto> selectReservationEquipmentByReservationCourseTickets(SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto);

	/**
	 * 予約詳細により特定機材を取得（月会費用）
	 *
	 * 最初のselectは販売済月会費明細に紐付く特定機材
	 * unionのselectは予約後、バークエンドで商品に追加された特定機材
	 *
	 * @param db
	 * @param reservationDetailDto
	 * @return
	 */
	@Sql(
        "SELECT " +
        		"company_cd, " +
        		"/*salesMonthlyMembershipFeeTicketsDto.reserveOfficeCd*/ as office_cd, " +
        		"/*salesMonthlyMembershipFeeTicketsDto.reserveTermId*/ as term_id, " +
        		"/*salesMonthlyMembershipFeeTicketsDto.reservationCd*/ as reservation_cd, " +
        		"gds_goods_id, " +
        		"equipment_id, " +
        		"gse_serial_number, " +
        		"se_equipment_name as rse_equipment_name, " +
        		"se_equipment_name_short as rse_equipment_name_short, " +
        		"rse_start_time, " +
        		"rse_end_time, " +
        		"dsp_order, " +
        		"smmft_smmfg_no, " +
        		"smmft_regist_kbn, " +
        		"smmft_smmfp_no, " +
        		"smmft_smmft_no, " +
        		"smmft_org_round_no, " +
        		"rse_delete_flag, " +
        		"reservation_specific_equipment_cd, " +
        		"seq_equipment_quantity " +
        "FROM " +
        "( " +
        "SELECT " +
        	"rse.company_cd as company_cd, " +
        	"rse.gds_goods_id as gds_goods_id, " +
        	"rse.equipment_id as equipment_id, " +
        	"rse.gse_serial_number as gse_serial_number, " +
        "CASE " +
        	"WHEN " +
        		"gse.se_equipment_name is not null THEN gse.se_equipment_name else rse.rse_equipment_name " +
        	"END as se_equipment_name, " +
        "CASE " +
        	"WHEN "+
        		"gse.se_equipment_name_short is not null THEN gse.se_equipment_name_short else rse.rse_equipment_name_short " +
        	"END as se_equipment_name_short, " +
        	"rse.rse_start_time as rse_start_time, " +
        	"rse.rse_end_time as rse_end_time, " +
        	"gse.dsp_order, " +
        	"rse.smmft_smmfg_no, " +
        	"rse.smmft_regist_kbn, " +
        	"rse.smmft_smmfp_no, " +
        	"rse.smmft_smmft_no, " +
        	"rse.smmft_org_round_no, " +
        	"rse.rse_delete_flag as rse_delete_flag, " +
        	"rse.reservation_specific_equipment_cd as reservation_specific_equipment_cd, " +
        	"gse.seq_equipment_quantity as seq_equipment_quantity " +
        "FROM " +
        	"reservation_specific_equipment rse " +
        "LEFT JOIN " +
        "( " +
        "SELECT " +
        	"gse.company_cd as company_cd, " +
        	"gse.gds_goods_id as gds_goods_id, " +
        	"gse.equipment_id as equipment_id, " +
        	"gse.gse_serial_number as gse_serial_number, " +
        	"se.se_equipment_name as se_equipment_name, " +
        	"se.se_equipment_name_short as se_equipment_name_short, " +
        	"gse.dsp_order, " +
        	"gse.mmfgd_round_no, " +
        	"seq.seq_equipment_quantity " +
        "FROM " +
        	"goods_specific_equipment gse " +
        "INNER JOIN specific_equipment se " +
        	"ON (gse.company_cd = se.company_cd " +
        	"AND gse.equipment_id = se.equipment_id) " +
        "INNER JOIN specific_equipment_quantity seq " +
        	"ON (gse.company_cd = seq.company_cd " +
        	"AND gse.equipment_id = seq.equipment_id " +
        	"AND seq.office_cd = /*salesMonthlyMembershipFeeTicketsDto.reserveOfficeCd*/) " +
        "WHERE gse.company_cd = /*salesMonthlyMembershipFeeTicketsDto.companyCd*/ " +
        	"AND gse.gds_goods_id = /*salesMonthlyMembershipFeeTicketsDto.goodsId*/ " +
        	"AND gse.mmfgd_round_no = /*salesMonthlyMembershipFeeTicketsDto.orgRoundNo*/ " +
        ") gse ON (rse.company_cd = gse.company_cd " +
        	"AND rse.gds_goods_id = gse.gds_goods_id " +
        	"AND rse.smmft_org_round_no = gse.mmfgd_round_no " +
        	"AND rse.equipment_id = gse.equipment_id " +
        	"AND rse.gse_serial_number = gse.gse_serial_number) " +
        "WHERE " +
        	"rse.rse_delete_flag = false and rse.company_cd = /*salesMonthlyMembershipFeeTicketsDto.companyCd*/ and rse.office_cd = /*salesMonthlyMembershipFeeTicketsDto.reserveOfficeCd*/ and rse.term_id = /*salesMonthlyMembershipFeeTicketsDto.reserveTermId*/ and rse.reservation_cd = /*salesMonthlyMembershipFeeTicketsDto.reservationCd*/ " +
        	"AND rse.gds_goods_id = /*salesMonthlyMembershipFeeTicketsDto.goodsId*/ " +
        	"AND rse.smmft_smmfg_no = /*salesMonthlyMembershipFeeTicketsDto.smmfgNo*/ " +
        	"AND rse.smmft_smmfp_no = /*salesMonthlyMembershipFeeTicketsDto.smmfpNo*/ " +
        	"AND rse.smmft_smmft_no = /*salesMonthlyMembershipFeeTicketsDto.smmftNo*/ " +
        	"AND rse.smmft_regist_kbn = /*salesMonthlyMembershipFeeTicketsDto.registKbn*/ " +
        	"AND rse.smmft_org_round_no = /*salesMonthlyMembershipFeeTicketsDto.orgRoundNo*/ " +
        "UNION " +
        "SELECT " +
        	"gse.company_cd as company_cd, " +
        	"gse.gds_goods_id as gds_goods_id, " +
        	"gse.equipment_id as equipment_id, " +
        	"gse.gse_serial_number as gse_serial_number, " +
        	"se.se_equipment_name as se_equipment_name, " +
        	"se.se_equipment_name_short as se_equipment_name_short, " +
        	"null as rse_start_time, " +
        	"null as rse_end_time, " +
        	"gse.dsp_order, " +
        	"null as smmft_smmfg_no, " +
        	"null as smmft_regist_kbn, " +
        	"null as smmft_smmfp_no, " +
        	"null as smmft_smmft_no, " +
        	"gse.mmfgd_round_no, " +
        	"true as rse_delete_flag, " +
        	"null as reservation_specific_equipment_cd, " +
        	"seq.seq_equipment_quantity " +
        "FROM " +
        	"goods_specific_equipment gse " +
        "INNER JOIN specific_equipment se " +
        	"ON (gse.company_cd = se.company_cd " +
        	"AND gse.equipment_id = se.equipment_id) " +
        "INNER JOIN specific_equipment_quantity seq " +
        	"ON (gse.company_cd = seq.company_cd "+
        	"AND gse.equipment_id = seq.equipment_id " +
        	"AND seq.office_cd = /*salesMonthlyMembershipFeeTicketsDto.reserveOfficeCd*/) " +
        "WHERE " +
        	"gse.company_cd = /*salesMonthlyMembershipFeeTicketsDto.companyCd*/ " +
        	"AND gse.gds_goods_id = /*salesMonthlyMembershipFeeTicketsDto.goodsId*/ " +
        	"AND gse.mmfgd_round_no = /*salesMonthlyMembershipFeeTicketsDto.orgRoundNo*/ " +
        	"AND not exists " +
        "(select 1 from reservation_specific_equipment " +
        "WHERE " +
        	"rse_delete_flag = false " +
        	"AND company_cd = /*salesMonthlyMembershipFeeTicketsDto.companyCd*/ " +
        	"AND office_cd = /*salesMonthlyMembershipFeeTicketsDto.reserveOfficeCd*/ " +
        	"AND term_id = /*salesMonthlyMembershipFeeTicketsDto.reserveTermId*/ " +
        	"AND reservation_cd = /*salesMonthlyMembershipFeeTicketsDto.reservationCd*/ " +
        	"AND smmft_smmfg_no = /*salesMonthlyMembershipFeeTicketsDto.smmfgNo*/  " +
        	"AND smmft_regist_kbn = /*salesMonthlyMembershipFeeTicketsDto.registKbn*/ " +
        	"AND smmft_smmfp_no = /*salesMonthlyMembershipFeeTicketsDto.smmfpNo*/ " +
        	"AND smmft_smmft_no = /*salesMonthlyMembershipFeeTicketsDto.smmftNo*/ " +
        	"AND company_cd = gse.company_cd " +
        	"AND gds_goods_id = gse.gds_goods_id " +
        	"AND smmft_org_round_no = gse.mmfgd_round_no " +
        	"AND equipment_id = gse.equipment_id " +
        	"AND gse_serial_number = gse.gse_serial_number) " +
        ") as t1 " +
        "ORDER BY " +
        	"dsp_order is null asc, " +
        	"dsp_order, " +
        	"equipment_id, " +
        	"gse_serial_number"
				)
	@Arguments({"salesMonthlyMembershipFeeTicketsDto"})
	public List<ReservationSpecificEquipmentDto> selectReservationEquipmentByReservationMonthlyTickets(SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto);
	/**
	 * 予約明細削除フラグ更新
	 *
	 * @param reservationDto
	 * @param userId
	 * @return
	 */
	@Sql(
		"UPDATE reservation_specific_equipment " +
           "SET rse_delete_flag = true, " +
               "upd_user = /*userId*/, " +
               "upd_date = CURRENT_TIMESTAMP " +
         "WHERE company_cd = /*reservationDto.companyCd*/ " +
           "AND office_cd = /*reservationDto.officeCd*/ " +
           "AND term_id = /*reservationDto.termId*/ " +
           "AND reservation_cd = /*reservationDto.reservationCd*/"
				)
	@Arguments({"reservationDto", "userId"})
	public void updateReservationSpecificEquipmentDeleteFlag(ReservationDto reservationDto, String userId);

	/**
	 * 使用日時更新（通常技術用）
	 *
	 * @param reservationDto
	 * @param userId
	 * @return
	 */
	@Sql(
		"UPDATE reservation_specific_equipment " +
           "SET rse_start_time = /*reservationSpecificEquipmentDto.rseStartTime*/, " +
               "rse_end_time = /*reservationSpecificEquipmentDto.rseEndTime*/, " +
               "rse_delete_flag = /*reservationSpecificEquipmentDto.rseDeleteFlag*/, " +
               "reservation_date = /*reservationSpecificEquipmentDto.reservationDate*/, " +
               "upd_user = /*userId*/, " +
               "upd_date = CURRENT_TIMESTAMP " +
         "WHERE company_cd = /*reservationSpecificEquipmentDto.companyCd*/ " +
           "AND office_cd = /*reservationSpecificEquipmentDto.officeCd*/ " +
           "AND term_id = /*reservationSpecificEquipmentDto.termId*/ " +
           "AND reservation_cd = /*reservationSpecificEquipmentDto.reservationCd*/ " +
           "AND reservation_specific_equipment_cd = /*reservationSpecificEquipmentDto.reservationSpecificEquipmentCd*/"
				)
	@Arguments({"reservationSpecificEquipmentDto", "userId"})
	public void updateReservationSpecificEquipmentDateTime(ReservationSpecificEquipmentDto reservationSpecificEquipmentDto, String userId);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE reservation_specific_equipment tb1 " +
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
