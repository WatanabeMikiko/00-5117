/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SpecificEquipmentDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 * 特定機材テーブル
 *
 */
@S2Dao(bean=SpecificEquipmentDto.class)
public interface SpecificEquipmentDao {

	/**
	 * @return
	 */
	public SpecificEquipmentDto[] selectAll();

	/**
	 * @param companyCd
	 * @param equipmentId
	 * @return
	 */
	@Sql(
			"select * from specific_equipment where company_cd = /*companyCd*/ and equipment_id = /*equipmentId*/"
		)
	@Arguments({ "companyCd", "equipmentId" })
	public SpecificEquipmentDto selectById(Integer companyCd,
			Integer equipmentId);


	/**
	 * 一覧検索件数
	 *
	 * @param companyCd
	 * @param schSeEquipmentName
	 * @param schSeEquipmentNameShort
	 * @param schSeEquipmentNameKashira
	 *
	 * @return
	 */
	@Sql(
			"select count(1) from specific_equipment where company_cd = /*companyCd*/ " +
			"/*IF schSeEquipmentName != null*/and ((se_equipment_name LIKE '%' || /*schSeEquipmentName*/ || '%') OR (se_equipment_name_furigana LIKE '%' || /*schSeEquipmentName*/ || '%'))/*END*/ " +
			"/*IF schSeEquipmentNameShort != null*/and (se_equipment_name_short LIKE '%' || /*schSeEquipmentNameShort*/ || '%')/*END*/ " +
			"/*IF schSeEquipmentNameKashira != null*/and (se_equipment_name_kashira ~ /*schSeEquipmentNameKashira*/)/*END*/ "
		)
	@Arguments({ "companyCd", "schSeEquipmentName", "schSeEquipmentNameShort", "schSeEquipmentNameKashira" })
	public int selCntBySchKey(Integer companyCd, String schSeEquipmentName, String schSeEquipmentNameShort, String schSeEquipmentNameKashira);

	/**
	 * 一覧検索
	 *
	 * @param companyCd
	 * @param schSeEquipmentName
	 * @param schSeEquipmentNameShort
	 * @param schSeEquipmentNameKashira
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 *
	 * @return
	 */
	@Sql(
			"select * from specific_equipment where company_cd = /*companyCd*/ " +
			"/*IF schSeEquipmentName != null*/and ((se_equipment_name LIKE '%' || /*schSeEquipmentName*/ || '%') OR (se_equipment_name_furigana LIKE '%' || /*schSeEquipmentName*/ || '%'))/*END*/ " +
			"/*IF schSeEquipmentNameShort != null*/and (se_equipment_name_short LIKE '%' || /*schSeEquipmentNameShort*/ || '%')/*END*/ " +
			"/*IF schSeEquipmentNameKashira != null*/and (se_equipment_name_kashira ~ /*schSeEquipmentNameKashira*/)/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SPECIFIC_EQUIPMENT_ASC*/ORDER BY se_equipment_name_furigana ASC, se_equipment_name ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SPECIFIC_EQUIPMENT_DESC*/ORDER BY se_equipment_name_furigana DESC, se_equipment_name DESC/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
		)
	@Arguments({ "companyCd", "schSeEquipmentName", "schSeEquipmentNameShort", "schSeEquipmentNameKashira", "sortType", "dispCntFrom", "dispCnt" })
	public List<SpecificEquipmentDto> selPageBySchKey(Integer companyCd, String schSeEquipmentName, String schSeEquipmentNameShort, String schSeEquipmentNameKashira,
			String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 会社コードにより取得
	 *
	 * @param companyCd
	 *
	 * @return
	 */
	@Sql(
			"select * from specific_equipment where company_cd = /*companyCd*/ order by se_equipment_name_furigana ASC, se_equipment_name ASC"
		)
	@Arguments({ "companyCd" })
	public List<SpecificEquipmentDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param specificEquipmentDto
	 * @return
	 */
	@NoPersistentProperty("equipmentId")
	public int insert(SpecificEquipmentDto specificEquipmentDto);

	/**
	 * @param specificEquipmentDto
	 * @return
	 */
	public int update(SpecificEquipmentDto specificEquipmentDto);

	/**
	 * @param specificEquipmentDto
	 * @return
	 */
	public int delete(SpecificEquipmentDto specificEquipmentDto);

	/**
	 * 機材IDシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('specific_equipment_equipment_id_seq') AS SEQ")
	public Integer getCurrvalEquipmentIdSeq();


	/**
	 * 予約管理で表示する特定機材の取得
	 *
	 * 最初のselectは特定機材がマスタに登録されている予約
	 * union以下のselectは、マスタに登録されていないが予約上存在する特定機材
	 *
	 * @param db
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate yyyymmdd
	 * @param rseStartTime yyyymmdd HH24MIss
	 * @param rseEndTime yyyymmdd HH24MIss
	 * @return
	 */
	@Sql(
        "select " +
        "equipment_id, " +
        "se_equipment_name, " +
        "case when se_equipment_name_short is not null then se_equipment_name_short else substr(se_equipment_name, 1, 5) end as se_equipment_name_short, " +
        "dsp_order, " +
        "seq_equipment_quantity, " +
        "del_mast_flg " +
        "from ( " +
        "select " +
        "se.equipment_id as equipment_id, " +
        "se.se_equipment_name as se_equipment_name, " +
        "se.se_equipment_name_short as se_equipment_name_short, " +
        "seq.dsp_order as dsp_order, " +
        "seq.seq_equipment_quantity as seq_equipment_quantity, " +
        "0 as del_mast_flg " +
        "from " +
        "specific_equipment_quantity seq " +
        "inner join specific_equipment se on (seq.company_cd = se.company_cd and seq.equipment_id = se.equipment_id) " +
        "left join (select jrse.company_cd, jrse.office_cd, jrse.equipment_id, count(1) as reservation_cnt " +
        "from " +
        "reservation_specific_equipment jrse, reservation jr " +
        "where " +
        "jrse.company_cd = jr.company_cd and jrse.office_cd = jr.office_cd and jrse.term_id = jr.term_id and jrse.reservation_cd = jr.reservation_cd " +
        "and jr.delete_flag = false " +
        "and jrse.rse_delete_flag = false " +
        "and jrse.company_cd = /*companyCd*/ " +
        "and jrse.office_cd = /*officeCd*/ " +
        "and to_char(jrse.reservation_date, 'yyyymmdd') = /*reservationDate*/ " +
        "and to_char(jrse.rse_start_time, 'yyyymmdd HH24MIss') < /*rseStartTime*/ " +
        "and to_char(jrse.rse_end_time, 'yyyymmdd HH24MIss') > /*rseEndTime*/ " +
        "group by jrse.company_cd, jrse.office_cd, jrse.equipment_id) rse " +
        "on (seq.company_cd = rse.company_cd and seq.office_cd = rse.office_cd and seq.equipment_id = rse.equipment_id) " +
        "where " +
        "seq.company_cd = /*companyCd*/ " +
        "and seq.office_cd = /*officeCd*/ " +
//        "and (seq.seq_equipment_quantity > 0 or rse.reservation_cnt > 0) " +
        "/*IF equipmentIdList != null*/and seq.equipment_id in /*equipmentIdList*/(1)/*END*/ " +
        "union " +
        "select " +
        "rse.equipment_id, " +
        "rse.rse_equipment_name as se_equipment_name, " +
        "rse.rse_equipment_name_short as se_equipment_name_short, " +
        "dsp_order, " +
        "seq_equipment_quantity, " +
        "1 as del_mast_flg " +
        "from " +
        "(select " +
        "jrse.company_cd, " +
        "jrse.office_cd, " +
        "jrse.equipment_id, " +
        "jrse.rse_equipment_name, " +
        "jrse.rse_equipment_name_short, " +
        "9999 as dsp_order, " +
        "0 as seq_equipment_quantity " +
        "from " +
        "reservation_specific_equipment jrse, reservation jr " +
        "where " +
        "jrse.company_cd = jr.company_cd and jrse.office_cd = jr.office_cd and jrse.term_id = jr.term_id and jrse.reservation_cd = jr.reservation_cd " +
        "and jr.delete_flag = false " +
        "and jrse.rse_delete_flag = false " +
        "and jrse.company_cd = /*companyCd*/ " +
        "and jrse.office_cd = /*officeCd*/ " +
        "/*IF equipmentIdList != null*/and jrse.equipment_id in /*equipmentIdList*/(1)/*END*/ " +
        "and to_char(jrse.reservation_date, 'yyyymmdd') = /*reservationDate*/ " +
        "and to_char(jrse.rse_start_time, 'yyyymmdd HH24MIss') < /*rseStartTime*/ " +
        "and to_char(jrse.rse_end_time, 'yyyymmdd HH24MIss') > /*rseEndTime*/ " +
		"group by jrse.company_cd, jrse.office_cd, jrse.equipment_id, jrse.rse_equipment_name, jrse.rse_equipment_name_short) rse " +
		"where " +
        "not exists ( " +
        "select 1 from specific_equipment_quantity seq " +
        "where seq.company_cd = rse.company_cd and  seq.office_cd = rse.office_cd and seq.equipment_id = rse.equipment_id " +
        ") " +
        ") as t1 " +
        "order by dsp_order is null asc , dsp_order, del_mast_flg, equipment_id"
		)
	@Arguments({ "companyCd", "officeCd", "reservationDate", "rseStartTime", "rseEndTime", "equipmentIdList" })
	public List<SpecificEquipmentDto> selectReservationSpecificEquipment(Integer companyCd, Integer officeCd,
			String reservationDate, String rseStartTime, String rseEndTime, List<Integer> equipmentIdList);

}
