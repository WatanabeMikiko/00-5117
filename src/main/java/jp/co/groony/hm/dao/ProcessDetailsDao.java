/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.ProcessDetailsDto;

/**
 * 工程詳細DAO
 *
 * @author kakuta
 */
@S2Dao(bean=ProcessDetailsDto.class)
public interface ProcessDetailsDao {

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	public ProcessDetailsDto[] selectAll();

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param prcGoodsId
	 * @param processId
	 * @return
	 */
	@Sql(	"SELECT * " +
			"FROM process_details " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND prc_goods_id = /*prcGoodsId*/ " +
			"AND process_id = /*processId*/ "

			)
	@Arguments( { "companyCd", "officeCd", "prcGoodsId", "processId" })
	public ProcessDetailsDto selectById(Integer companyCd, Integer officeCd,
			String prcGoodsId, Integer processId);

//	/**
//	 * 商品単位の工程一覧の取得
//	 *
//	 * @param companyCd
//	 * @param goodsId
//	 */
//	@Sql(
//		"SELECT " +
//			"p.process_name, " +
//			"pd.company_cd, " +
//			"pd.office_cd, " +
//			"pd.prc_goods_id, " +
//			"pd.process_id, " +
//			"pd.disp_order, " +
//			"pd.money_division, " +
//			"pd.work_point, " +
//			"pd.delete_flg, " +
//			"pd.reg_user, " +
//			"pd.reg_date, " +
//			"pd.upd_user, " +
//			"pd.upd_date, " +
//			"pd.money_division_kbn, " +
//			"pd.process_set_flg " +
//		"FROM " +
//			"process_details pd " +
//			"LEFT JOIN process p " +
//			"ON p.company_cd = pd.company_cd " +
//			"AND p.process_id = pd.process_id " +
//		"WHERE " +
//			"pd.company_cd = /*companyCd*/ " +
//			"AND pd.prc_goods_id = /*goodsId*/ " +
//			"AND pd.delete_flg = true " +
//		"ORDER BY pd.office_cd "
//	)
//	@Arguments({ "companyCd", "goodsId" })
//	public List<ProcessDetailsDto> getProcessListByGoodsId(Integer companyCd,String goodsId);

	/**
	 * 商品単位の工程一覧の取得
	 *
	 * @param companyCd
	 * @param goodsId
	 */
	@Sql(
		"SELECT " +
			"p.process_name, " +
			"pd.company_cd, " +
			"pd.office_cd, " +
			"pd.prc_goods_id, " +
			"pd.process_id, " +
			"pd.disp_order, " +
			"pd.money_division, " +
			"pd.work_point, " +
			"pd.delete_flg, " +
			"pd.reg_user, " +
			"pd.reg_date, " +
			"pd.upd_user, " +
			"pd.upd_date, " +
			"pd.money_division_kbn, " +
			"pd.process_set_flg " +
		"FROM " +
			"process_details pd " +
			"LEFT JOIN process p " +
			"ON p.company_cd = pd.company_cd " +
			"AND p.office_cd = pd.office_cd " +
			"AND p.process_id = pd.process_id " +
		"WHERE " +
			"pd.company_cd = /*companyCd*/ " +
			"AND pd.office_cd = /*officeCd*/ " +
			"AND pd.prc_goods_id = /*goodsId*/ " +
			"AND pd.delete_flg = false " +
		"ORDER BY disp_order "
	)
	@Arguments({ "companyCd", "officeCd", "goodsId" })
	public List<ProcessDetailsDto> getProcessListByGoodsIdAndOfficeCd(Integer companyCd, Integer officeCd, String goodsId);


//	/**
//	 * 商品IDから商品価格の取得
//	 *
//	 * @param companyCd
//	 * @param goodsId
//	 */
//	@Sql(
//		"SELECT " +
//			"gd.gdd_goods_price AS goods_price " +
//		"FROM " +
//			"process_details pd " +
//			"LEFT JOIN goods_details gd " +
//			"ON gd.company_cd = pd.company_cd " +
//			"AND gd.office_cd = pd.office_cd " +
//			"AND gd.gdd_goods_id = pd.prc_goods_id " +
//		"WHERE " +
//			"pd.company_cd = /*companyCd*/ " +
//			"AND pd.office_cd = /*officeCd*/ " +
//			"AND pd.prc_goods_id = /*goodsId*/ " +
//		"ORDER BY pd.disp_order"
//	)
//	@Arguments({ "companyCd", "officeCd", "goodsId" })
//	public Integer getGoodsPriceByGoodsId(Integer companyCd,Integer officeCd,String goodsId);

//	/**
//	 * 商品関連数の取得
//	 *
//	 * @param companyCd
//	 * @param goodsId
//	 */
//	@Sql(
//		"SELECT " +
//			"COUNT(1) AS CNT " +
//		"FROM process p " +
//			"LEFT JOIN process_details pd " +
//				"ON p.company_cd = pd.company_cd " +
//				"AND p.process_id = pd.process_id " +
//				"AND p.office_cd = pd.office_cd " +
//			"LEFT JOIN goods_details gd " +
//				"ON gd.company_cd = p.company_cd AND gd.gdd_goods_id = pd.prc_goods_id " +
//		"WHERE " +
//			"pd.company_cd = /*companyCd*/ AND gd.gdd_goods_id = /*goodsId*/ "
//	)
//	@Arguments({ "companyCd", "goodsId" })
//	public int getItemNumById(Integer companyCd,String goodsId);

	/**
	 * 商品関連数の取得
	 *
	 * @param companyCd
	 * @param processId
	 */
	@Sql(
		"SELECT " +
			"COUNT(1) AS cnt " +
		"FROM process p " +
			"LEFT JOIN process_details pd " +
			"ON p.company_cd = pd.company_cd " +
			"AND p.process_id = pd.process_id " +
			"AND p.office_cd = pd.office_cd " +
		"WHERE " +
			"p.company_cd = /*companyCd*/ " +
			"AND pd.process_id = /*processId*/ "
	)
	@Arguments({ "companyCd", "processId" })
	public int getItemNumByProcessId(Integer companyCd,Integer processId);

	/**
	 * 工程IDから商品IDの取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param processId
	 */
	@Sql(
		"SELECT " +
			"pd.prc_goods_id " +
		"FROM " +
			"process_details pd " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND process_id = /*processId*/"
	)
	@Arguments({ "companyCd", "officeCd", "processId" })
	public String getGoodsIdByPID(Integer companyCd, Integer officeCd, Integer processId);


	/**
	 * @author kakuta
	 *
	 * @param processDetailsDto
	 * @return
	 */
	public int insert(ProcessDetailsDto processDetailsDto);

	/**
	 * @author kakuta
	 *
	 * @param processDetailsDto
	 * @return
	 */
	public int insertList(List<ProcessDetailsDto> processDetailsList);

	/**
	 * @author kakuta
	 *
	 * @param processDetailsDto
	 * @return
	 */
	public int update(ProcessDetailsDto processDetailsDto);

	/**
	 * @author kakuta
	 *
	 * @param processDetailsDto
	 * @return
	 */
	public int delete(ProcessDetailsDto processDetailsDto);

	/**
	 * 新金額分配率で更新
	 * @param companyCd
	 * @param supplierCd
	 * @return
	 */
	@Sql(	"UPDATE " +
				"process_details pd " +
			"SET " +
				"money_division = pdmdn.money_division_new, " +
				"upd_user = /*haUserId*/, " +
				"upd_date = current_timestamp, " +
				"sync_kbn = 'X' " +
			"FROM ( " +
				// 一括
				"SELECT gd.company_cd, gd.gdd_goods_id, pd.process_id, gd.office_cd, gd.gdd_price_input_flg, " +
					"pd.money_division, pdmdn.money_division_new, pdmdn.process_id AS pdmdn_process_id " +
				"FROM goods_details gd " +

				"INNER JOIN process_details pd " +
				"ON gd.company_cd = pd.company_cd " +
				"AND gd.office_cd = pd.office_cd " +
				"AND gd.gdd_goods_id = pd.prc_goods_id " +

				"INNER JOIN process_details_money_division_new pdmdn " +
				"ON pd.company_cd = pdmdn.company_cd " +
				"AND pdmdn.office_cd = 0 " +
				"AND pd.prc_goods_id = pdmdn.goods_id " +
				"AND pd.process_id = pdmdn.process_id " +

				"WHERE gd.company_cd = /*companyCd*/ " +
				"AND gd.gdd_price_input_flg = false " +

				// 店舗ごと
				"UNION ALL " +
				"SELECT gd.company_cd, gd.gdd_goods_id, pd.process_id, gd.office_cd, gd.gdd_price_input_flg, " +
					"pd.money_division, pdmdn.money_division_new, pdmdn.process_id AS pdmdn_process_id " +
				"FROM goods_details gd " +

				"INNER JOIN process_details pd " +
				"ON gd.company_cd = pd.company_cd " +
				"AND gd.office_cd = pd.office_cd " +
				"AND gd.gdd_goods_id = pd.prc_goods_id " +

				"INNER JOIN process_details_money_division_new pdmdn " +
				"ON pd.company_cd = pdmdn.company_cd " +
				"AND pd.office_cd = pdmdn.office_cd " +
				"AND pd.prc_goods_id = pdmdn.goods_id " +
				"AND pd.process_id = pdmdn.process_id " +

				"WHERE gd.company_cd = /*companyCd*/ " +
				"AND gd.gdd_price_input_flg = false " +

				"ORDER BY company_cd, gdd_goods_id, process_id, office_cd " +
			") pdmdn " +
			"WHERE pd.company_cd = pdmdn.company_cd " +
			"AND pd.prc_goods_id = pdmdn.gdd_goods_id " +
			"AND pd.process_id = pdmdn.process_id " +
			"AND pd.office_cd = pdmdn.office_cd "
		)
				@Arguments({ "companyCd", "haUserId" })
	public int updateMoneyDivisionNew(Integer companyCd, String haUserId);

	/**
	 * 商品コードをキーに商品工程を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
        "select pd.*, p.process_name " +
        "from process_details pd " +
        "inner join process p " +
        "on (pd.company_cd = p.company_cd " +
        "and pd.office_cd = p.office_cd " +
        "and pd.process_id = p.process_id " +
        "and p.delete_flg != true) " +
        "where " +
        "pd.company_cd = /*companyCd*/ " +
        "and pd.office_cd = /*officeCd*/ " +
        "and pd.prc_goods_id = /*goodsId*/ " +
        "and pd.delete_flg != true " +
        "order by pd.disp_order"
			)
	@Arguments( { "companyCd", "officeCd", "goodsId" })
	public List<ProcessDetailsDto> selectByGoodsId(Integer companyCd, Integer officeCd, String goodsId);

	/**
	 * 商品工程詳細更新
	 * @return
	 */
	@Sql(	"UPDATE " +
				"process_details " +
			"SET " +
				  "disp_order = /*dispOrder*/, " +
				  "money_division = /*moneyDivision*/, " +
				  "work_point = /*workPoint*/, " +
				  "upd_user = /*updUser*/, " +
				  "upd_date = /*updDate*/, " +
				  "money_division_kbn = /*moneyDivisionKbn*/ " +
			"WHERE company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND prc_goods_id = /*prcGoodsId*/ " +
				"AND process_id = /*processId*/ "
	)
	@Arguments({ "companyCd", "officeCd", "prcGoodsId", "processId", "dispOrder", "moneyDivision", "workPoint", "updUser", "updDate", "moneyDivisionKbn" })
	public int updateGoodsProcessDetails(
			Integer companyCd,
			Integer officeCd,
			String prcGoodsId,
			Integer processId,
			Integer dispOrder,
			Integer moneyDivision,
			Integer workPoint,
			String updUser,
			Timestamp updDate,
			Integer moneyDivisionKbn);

	/**
	 * 一括List取得
	 *
	 * @return
	 */
	@Sql(
		"SELECT " +
			"pd.company_cd, /*officeCd*/ AS office_cd, pd.prc_goods_id, pd.process_id, " +
			"pd.disp_order, pd.money_division, pd.work_point, " +
			"pd.delete_flg, pd.money_division_kbn, pd.process_set_flg, " +
			"/*haUserId*/ AS reg_user, MAX(current_timestamp) AS reg_date, " +
			"/*haUserId*/ AS upd_user, MAX(current_timestamp) AS upd_date, " +
			"COUNT(1) AS pd_cnt " +
		"FROM ( " +
			"SELECT pd.* " +
			"FROM process_details pd " +

			"INNER JOIN ( " +
				"SELECT g.* " +
				"FROM goods g " +

				"INNER JOIN tenpo_group_mapping tgm " +
				"ON g.company_cd = tgm.company_cd " +
				"AND g.tenpo_group_no = tgm.tenpo_group_no " +
				"AND tgm.company_cd = /*companyCd*/ " +
				"AND tgm.office_cd = /*officeCd*/ ) g " +

			"ON g.company_cd = pd.company_cd " +
			"AND g.gds_goods_id = pd.prc_goods_id ) pd " +

		"WHERE pd.company_cd = /*companyCd*/ " +
		"GROUP BY pd.company_cd, pd.prc_goods_id, pd.process_id, " +
				"pd.disp_order, pd.money_division, pd.work_point, " +
				"pd.delete_flg, pd.money_division_kbn, pd.process_set_flg " +
		"HAVING pd.process_set_flg = '0' AND pd.delete_flg = false " +
		"ORDER BY pd.company_cd, pd.prc_goods_id, pd.process_id "
	)
	@Arguments({ "companyCd", "officeCd", "haUserId" })
	public List<ProcessDetailsDto> selectAddProcessDetailsList(Integer companyCd, Integer officeCd, String haUserId);

	/**
	 * @author kakuta
	 *
	 * @param processDetailsDto
	 * @return
	 */
	@Sql(
		"UPDATE process_details " +
		"SET delete_flg=true, upd_user=/*haUserId*/, upd_date=current_timestamp " +
		"WHERE company_cd=/*companyCd*/ AND office_cd=/*officeCd*/ AND prc_goods_id=/*goodsId*/ "
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "haUserId" })
	public int updateDeleteFlgUnit(Integer companyCd, Integer officeCd, String goodsId, String haUserId);

	/**
	 * @author kakuta
	 *
	 * @param processDetailsDto
	 * @return
	 */
	@Sql(
		"UPDATE process_details " +
		"SET delete_flg=true, upd_user=/*haUserId*/, upd_date=current_timestamp " +
		"WHERE company_cd=/*companyCd*/ AND prc_goods_id=/*goodsId*/ "
	)
	@Arguments( { "companyCd", "goodsId", "haUserId" })
	public int updateDeleteFlgAll(Integer companyCd, String goodsId, String haUserId);

	/**
	 * 商品コードにより削除
	 *
	 * @return
	 */
	@Sql(
		"delete from process_details " +
		"where company_cd=/*companyCd*/ AND prc_goods_id=/*goodsId*/ "
	)
	@Arguments( { "companyCd", "goodsId" })
	public int deleteByGoodsId(Integer companyCd, String goodsId);

}
