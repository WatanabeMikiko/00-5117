/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 * 特定機材利用商品テーブル
 *
 */
@S2Dao(bean=GoodsSpecificEquipmentDto.class)
public interface GoodsSpecificEquipmentDao {

	/**
	 * @return
	 */
	public GoodsSpecificEquipmentDto[] selectAll();

	/**
	 * @param companyCd
	 * @param gdsGoodsId
	 * @param roundNo
	 * @param equipmentId
	 * @param gseSerialNumber
	 * @return
	 */
	@Sql(
			"select * from goods_specific_equipment " +
			"where " +
			"company_cd = /*companyCd*/ " +
			"and gds_goods_id = /*gdsGoodsId*/ " +
			"and round_no = /*roundNo*/ " +
			"and equipment_id = /*equipmentId*/ " +
			"and gse_serial_number = /*gseSerialNumber*/"
		)
	@Arguments({ "companyCd", "gdsGoodsId", "roundNo", "equipmentId", "gseSerialNumber" })
	public GoodsSpecificEquipmentDto selectById(Integer companyCd, String gdsGoodsId, Integer roundNo, Integer equipmentId, Integer gseSerialNumber);

	/**
	 * 商品コードにより特定機材一覧を取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
			"select " +
			"gse.*, " +
			"se.se_equipment_name, " +
			"ctd.ctd_name " +
			"from " +
			"goods_specific_equipment gse " +
			"inner join specific_equipment se on (gse.company_cd = se.company_cd and gse.equipment_id = se.equipment_id) " +
			"left join course_tickets_details ctd on (gse.company_cd = ctd.company_cd and gse.gds_goods_id = ctd.goods_id and gse.round_no = ctd.round_no) " +
			"where gse.company_cd = /*companyCd*/ and gse.gds_goods_id = /*goodsId*/ order by gse.round_no, gse.dsp_order"
		)
	@Arguments({ "companyCd", "goodsId" })
	public List<GoodsSpecificEquipmentDto> selectByGoodsId(Integer companyCd, String goodsId);

	/**
	 * 商品コードにより特定機材一覧を取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	@Sql( "SELECT " +
				"gse.*, " +
				"se.se_equipment_name, " +
				"mmfgd.smmfg_name " +			
			"FROM " +
				"goods_specific_equipment gse " +
			"INNER JOIN specific_equipment se " +
			"ON (gse.company_cd = se.company_cd " +
				"and gse.equipment_id = se.equipment_id) " +
			"LEFT JOIN monthly_membership_fee_goods_details mmfgd " +
			"ON (gse.company_cd = mmfgd.company_cd " +
				"AND gse.gds_goods_id = mmfgd.goods_id " +
				"AND gse.mmfgd_round_no = mmfgd.round_no) " +
			"WHERE " +
				"gse.company_cd = /*companyCd*/ " +
				"AND gse.gds_goods_id = /*goodsId*/ " +
			"ORDER BY " +
				"gse.mmfgd_round_no, " +
				"gse.dsp_order"
		)
	@Arguments({ "companyCd", "goodsId"})
	public List<GoodsSpecificEquipmentDto> selectByMmGoodsId(Integer companyCd, String goodsId);
	
	/**
	 * 商品コード、施術回数により特定機材一覧を取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @param roundNo
	 * @return
	 */
	@Sql(
			"select " +
			"gse.*, " +
			"se.se_equipment_name, " +
			"ctd.ctd_name " +
			"from " +
			"goods_specific_equipment gse " +
			"inner join specific_equipment se on (gse.company_cd = se.company_cd and gse.equipment_id = se.equipment_id) " +
			"left join course_tickets_details ctd on (gse.company_cd = ctd.company_cd and gse.gds_goods_id = ctd.goods_id and gse.round_no = ctd.round_no) " +
			"where gse.company_cd = /*companyCd*/ and gse.gds_goods_id = /*goodsId*/ and gse.round_no = /*roundNo*/ order by gse.dsp_order"
		)
	@Arguments({ "companyCd", "goodsId", "roundNo" })
	public List<GoodsSpecificEquipmentDto> selectByGoodsIdRoundNo(Integer companyCd, String goodsId, Integer roundNo);

	/**
	 * 機材IDにより最小の機材連番を取得
	 *
	 * @param companyCd
	 * @param gdsGoodsId
	 * @param roundNo
	 * @param equipmentId
	 * @return
	 */
	@Sql(
			"select " +
			"min(gse_serial_number) " +
			"from " +
			"goods_specific_equipment " +
			"where company_cd = /*companyCd*/ and gds_goods_id =/*gdsGoodsId*/ and round_no = /*roundNo*/ and equipment_id = /*equipmentId*/"
		)
	@Arguments({ "companyCd", "gdsGoodsId", "roundNo", "equipmentId" })
	public Integer selectMinSerialNumber(Integer companyCd, String gdsGoodsId, Integer roundNo, Integer equipmentId);

	/**
	 * 機材IDにより引数の機材連番以外の最小の機材連番を取得
	 *
	 * @param companyCd
	 * @param gdsGoodsId
	 * @param roundNo
	 * @param equipmentId
	 * @param gseSerialNumberList
	 * @return
	 */
	@Sql(
			"select " +
			"min(gse_serial_number) " +
			"from " +
			"goods_specific_equipment " +
			"where company_cd = /*companyCd*/ and gds_goods_id =/*gdsGoodsId*/ and round_no = /*roundNo*/ and equipment_id = /*equipmentId*/ and gse_serial_number not in /*gseSerialNumberList*/(1)"
		)
	@Arguments({ "companyCd", "gdsGoodsId", "roundNo", "equipmentId", "gseSerialNumberList" })
	public Integer selectMinSerialNumberByNotInSerialNumberList(Integer companyCd, String gdsGoodsId, Integer roundNo, Integer equipmentId, List<Integer> gseSerialNumberList);

	/**
	 * 店舗コードと商品コードにより特定機材一覧を取得
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @return
	 */
	@Sql(	"SELECT " +
				"gse.*, " +
				"se.se_equipment_name, " +
				"se.se_equipment_name_short " +
			"FROM " +
				"goods_specific_equipment gse " +
			"INNER JOIN " +
				"specific_equipment se " +
			"ON " +
				"se.company_cd = /*companyCd*/ " +
				"AND gse.equipment_id = se.equipment_id " +
			"INNER JOIN " +
				"specific_equipment_quantity seq " +
			"ON " +
				"seq.company_cd = /*companyCd*/ " +
				"AND seq.office_cd = /*officeCd*/ " +
				"AND se.equipment_id = seq.equipment_id " +
			"WHERE " +
				"gse.company_cd = /*companyCd*/ " +
				"AND gse.gds_goods_id = /*goodsId*/ ")
	@Arguments({"companyCd", "officeCd", "goodsId"})
	public List<GoodsSpecificEquipmentDto> selectByOfficeCdGoodsId(Integer companyCd, Integer officeCd, String goodsId);

	/**
	 * 店舗コードと商品コード、施術回数により特定機材一覧を取得
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param roundNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"gse.*, " +
				"se.se_equipment_name, " +
				"se.se_equipment_name_short " +
			"FROM " +
				"goods_specific_equipment gse " +
			"INNER JOIN " +
				"specific_equipment se " +
			"ON " +
				"se.company_cd = /*companyCd*/ " +
				"AND gse.equipment_id = se.equipment_id " +
			"INNER JOIN " +
				"specific_equipment_quantity seq " +
			"ON " +
				"seq.company_cd = /*companyCd*/ " +
				"AND seq.office_cd = /*officeCd*/ " +
				"AND se.equipment_id = seq.equipment_id " +
			"WHERE " +
				"gse.company_cd = /*companyCd*/ " +
				"AND gse.gds_goods_id = /*goodsId*/ " +
				"AND gse.round_no = /*roundNo*/ "
		)
	@Arguments({"companyCd", "officeCd", "goodsId", "roundNo"})
	public List<GoodsSpecificEquipmentDto> selectByOfficeCdGoodsIdRoundNo(Integer companyCd, Integer officeCd, String goodsId, Integer roundNo);
	
	/**
	 * 店舗コードと商品コード、施術回数により特定機材一覧を取得
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param mmfgdRoundNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"gse.*, " +
				"se.se_equipment_name, " +
				"se.se_equipment_name_short " +
			"FROM " +
				"goods_specific_equipment gse " +
			"INNER JOIN " +
				"specific_equipment se " +
			"ON " +
				"se.company_cd = /*companyCd*/ " +
				"AND gse.equipment_id = se.equipment_id " +
			"INNER JOIN " +
				"specific_equipment_quantity seq " +
			"ON " +
				"seq.company_cd = /*companyCd*/ " +
				"AND seq.office_cd = /*officeCd*/ " +
				"AND se.equipment_id = seq.equipment_id " +
			"WHERE " +
				"gse.company_cd = /*companyCd*/ " +
				"AND gse.gds_goods_id = /*goodsId*/ " +
				"AND gse.mmfgd_round_no = /*mmfgdRoundNo*/ "
		)
	@Arguments({"companyCd", "officeCd", "goodsId", "mmfgdRoundNo"})
	public List<GoodsSpecificEquipmentDto> selectByOfficeCdGoodsIdMmfgdRoundNo(Integer companyCd, Integer officeCd, String goodsId, Integer mmfgdRoundNo);


	/**
	 * @param goodsSpecificEquipmentDto
	 * @return
	 */
	public int insert(GoodsSpecificEquipmentDto goodsSpecificEquipmentDto);

	/**
	 * @param goodsSpecificEquipmentDto
	 * @return
	 */
	public int update(GoodsSpecificEquipmentDto goodsSpecificEquipmentDto);

	/**
	 * @param goodsSpecificEquipmentDto
	 * @return
	 */
	public int delete(GoodsSpecificEquipmentDto goodsSpecificEquipmentDto);

	/**
	 * 商品に紐付く特定機材を削除
	 *
	 * @param companyCd
	 * @param gdsGoodsId
	 * @return
	 */
	@Sql(
			"delete from goods_specific_equipment where company_cd = /*companyCd*/ and gds_goods_id = /*gdsGoodsId*/"
		)
	@Arguments({ "companyCd", "gdsGoodsId" })
	public Integer deleteByGoodsId(Integer companyCd, String gdsGoodsId);

	/**
	 * 商品に紐付く特定機材を取得
	 *
	 * @param companyCd
	 * @param gdsGoodsId
	 * @return
	 */
	@Sql(
        "select count(1) from goods_specific_equipment gse " +
        "inner join specific_equipment_quantity seq " +
        "on (gse.company_cd = seq.company_cd and gse.equipment_id = seq.equipment_id and seq.office_cd = /*officeCd*/) " +
        "where " +
        "gse.company_cd = /*companyCd*/ " +
        "and gse.gds_goods_id in /*gdsGoodsIdList*/('1')" +
        "and gse.round_no = 0 "
		)
	@Arguments({ "companyCd", "officeCd", "gdsGoodsIdList" })
	public int selectByGoodsIdList(Integer companyCd, Integer officeCd, List<String> gdsGoodsIdList);

	/**
	 * 利用コースチケットに紐付く特定機材を取得
	 *
	 * @param companyCd
	 * @param gdsGoodsId
	 * @return
	 */
	@Sql(
        "select count(1) from goods_specific_equipment gse " +
        "inner join specific_equipment_quantity seq " +
        "on (gse.company_cd = seq.company_cd and gse.equipment_id = seq.equipment_id and seq.office_cd = /*officeCd*/) " +
        "where " +
        "gse.company_cd = /*companyCd*/ " +
        "and gse.gds_goods_id = /*gdsGoodsId*/ " +
        "and gse.round_no = /*roundNo*/ "
		)
	@Arguments({ "companyCd", "officeCd", "gdsGoodsId", "roundNo" })
	public int selectBySalesCourseTicket(Integer companyCd, Integer officeCd, String gdsGoodsId, Integer roundNo);

	/**
	 * 利用した月額チケットに連動した特定装備の獲得
	 *
	 * @param companyCd
	 * @param gdsGoodsId
	 * @return
	 */
	@Sql(
        "SELECT count(1) from goods_specific_equipment gse " +
        "INNER JOIN specific_equipment_quantity seq " +
        	"ON (gse.company_cd = seq.company_cd " +
        	"AND gse.equipment_id = seq.equipment_id " +
        	"AND seq.office_cd = /*officeCd*/) " +
        "WHERE " +
        	"gse.company_cd = /*companyCd*/ " +
        	"AND gse.gds_goods_id = /*gdsGoodsId*/ " +
        	"AND gse.mmfgd_round_no = /*mmfgdRoundNo*/ "
		)
	@Arguments({ "companyCd", "officeCd", "gdsGoodsId", "mmfgdRoundNo" })
	public int selectBySalesMonthlyTicket(Integer companyCd, Integer officeCd, String gdsGoodsId, Integer mmfgdRoundNo);


}
