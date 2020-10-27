/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SpecificEquipmentQuantityDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 * 特定機材数量テーブル
 *
 */
@S2Dao(bean=SpecificEquipmentQuantityDto.class)
public interface SpecificEquipmentQuantityDao {

	/**
	 * @return
	 */
	public SpecificEquipmentQuantityDto[] selectAll();

	/**
	 * @param companyCd
	 * @param equipmentId
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"select * from specific_equipment_quantity where company_cd = /*companyCd*/ and equipment_id = /*equipmentId*/ and office_cd = /*officeCd*/"
		)
	@Arguments({ "companyCd", "equipmentId", "officeCd" })
	public SpecificEquipmentQuantityDto selectById(Integer companyCd,
			Integer equipmentId, Integer officeCd);

	/**
	 * 特定機材IDにより対象店舗分を取得（数量が設定されていないものは数量０で取得
	 *
	 * @param companyCd
	 * @param equipmentId
	 * @return
	 */
	@Sql(
			"select " +
			"office.company_cd, " +
			"office.office_cd, " +
			"office.of_name, " +
			"seq.equipment_id, " +
			"coalesce(seq.seq_equipment_quantity, 0) as seq_equipment_quantity, " +
			"seq.dsp_order, " +
			"seq.reg_user, " +
			"seq.reg_date, " +
			"seq.upd_user, " +
			"seq.upd_date, " +
			"case when seq.seq_equipment_quantity is null then true else false end as no_use_flg, " +
			"COALESCE(office.of_s_name, office.of_name) AS of_name_disp " +
			"from " +
			"tenpo_group_mapping tgm " +
			"inner join office on (tgm.office_cd = office.office_cd) " +
			"left join specific_equipment_quantity seq on (seq.company_cd = /*companyCd*/ and seq.equipment_id = /*equipmentId*/ and tgm.office_cd = seq.office_cd) " +
			"where " +
			"tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"order by office.of_sort_no, office.office_cd"
		)
	@Arguments({ "companyCd", "tenpoGroupNo", "equipmentId" })
	public List<SpecificEquipmentQuantityDto> selectByEquipmentId(Integer companyCd, Integer tenpoGroupNo, Integer equipmentId);

	/**
	 * 特定機材IDにより対象店舗分を取得
	 *
	 * @param companyCd
	 * @param equipmentId
	 * @return
	 */
	@Sql(
			"select " +
			"office.company_cd, " +
			"office.office_cd, " +
			"office.of_name, " +
			"seq.equipment_id, " +
			"coalesce(seq.seq_equipment_quantity, 0) as seq_equipment_quantity, " +
			"seq.dsp_order, " +
			"seq.reg_user, " +
			"seq.reg_date, " +
			"seq.upd_user, " +
			"seq.upd_date, " +
			"COALESCE(office.of_s_name, office.of_name) AS of_name_disp " +
			"from " +
			"tenpo_group_mapping tgm " +
			"inner join office on (tgm.office_cd = office.office_cd) " +
			"inner join specific_equipment_quantity seq on (seq.company_cd = /*companyCd*/ and seq.equipment_id = /*equipmentId*/ and tgm.office_cd = seq.office_cd) " +
			"where " +
			"tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"order by office.of_sort_no, office.office_cd"
		)
	@Arguments({ "companyCd", "tenpoGroupNo", "equipmentId" })
	public List<SpecificEquipmentQuantityDto> selectByEquipmentIdInner(Integer companyCd, Integer tenpoGroupNo, Integer equipmentId);

	/**
	 * 店舗コードにより特定機材一覧を取得
	 * 店舗ごと機材数量が0ならば非表示
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"select " +
			"seq.company_cd, " +
			"seq.equipment_id, " +
			"seq.office_cd, " +
			"se.se_equipment_name, " +
			"seq.seq_equipment_quantity, " +
			"seq.dsp_order, " +
			"seq.reg_user, " +
			"seq.reg_date, " +
			"seq.upd_user, " +
			"seq.upd_date " +
			"from specific_equipment_quantity seq " +
			"inner join specific_equipment se on (seq.company_cd = se.company_cd and seq.equipment_id = se.equipment_id) " +
			"where seq.company_cd = /*companyCd*/ " +
			"and seq.office_cd = /*officeCd*/ " +
			"order by (seq.dsp_order is null), seq.dsp_order, seq.equipment_id"
		)
	@Arguments({ "companyCd", "officeCd" })
	public List<SpecificEquipmentQuantityDto> selectByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * @param specificEquipmentQuantityDto
	 * @return
	 */
	public int insert(SpecificEquipmentQuantityDto specificEquipmentQuantityDto);

	/**
	 * @param specificEquipmentQuantityDto
	 * @return
	 */
	public int update(SpecificEquipmentQuantityDto specificEquipmentQuantityDto);

	/**
	 * @param specificEquipmentQuantityDto
	 * @return
	 */
	public int delete(SpecificEquipmentQuantityDto specificEquipmentQuantityDto);

}
