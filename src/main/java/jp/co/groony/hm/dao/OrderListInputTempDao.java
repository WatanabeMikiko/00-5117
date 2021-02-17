/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.OrderListInputTempDto;

/**
 * 注文リスト入力一時DAO
 * @author shirokawa
 */
@S2Dao(bean=OrderListInputTempDto.class)
public interface OrderListInputTempDao {

	/**
	 * @return
	 */
	public OrderListInputTempDto[] selectAll();

	/**
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param goodsSalesKbn
	 * @return
	 */
	@Arguments({ "session_id", "company_cd", "office_cd", "goods_id",
			"goods_sales_kbn" })
	public OrderListInputTempDto selectById(String sessionId,
			Integer companyCd, Integer officeCd, String goodsId,
			String goodsSalesKbn);

	/**
	 * 店舗ごとの件数取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"order_list_input_temp " +
			"WHERE " +
				"session_id = /*sessionId*/ " +
				"AND company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ ")
	@Arguments({ "sessionId", "companyCd", "officeCd", "goodsSalesKbn" })
	public int selectCountBySessionIdOfficeCd(String sessionId,Integer companyCd, Integer officeCd);

	/**
	 * 店舗ごとのデータ取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"order_list_input_temp " +
			"WHERE " +
				"session_id = /*sessionId*/ " +
				"AND company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
			"ORDER BY " +
				"supplier_name_kana ASC, " +
				"supplier_name ASC, " +
				"supplier_cd ASC, " +
				"goods_sales_kbn ASC, " +
				"goods_name_kana ASC, " +
				"goods_name ASC, " +
				"goods_id ASC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "sessionId", "companyCd", "officeCd", "dispCntFrom", "dispCnt" })
	public List<OrderListInputTempDto> selectBySessionIdOfficeCd(String sessionId,Integer companyCd, Integer officeCd, int dispCntFrom, int dispCnt);

	/**
	 * 店舗ごとのデータ取得
	 *
	 * 仕入先コードがNULLなら商品管理で登録した仕入先コードを取得
	 *
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"olit.session_id, " +
                "olit.company_cd, " +
                "olit.office_cd, " +
                "olit.goods_id, " +
                "olit.goods_sales_kbn, " +
                "olit.goods_name, " +
                "olit.goods_name_kana, " +
                "olit.goods_group, " +
                "olit.goods_group_name, " +
                "olit.goods_stock_cnt, " +
                "olit.goods_proper_stock_cnt, " +
                "olit.order_cnt, " +
                "olit.order_cnt_input_flg, " +

                //仕入先コード
				"case when olit.supplier_cd is null then " +
				"case when olit.goods_sales_kbn = '2' then gd.gdd_supplier_cd else gwd.gwd_supplier_cd end " +
				"else olit.supplier_cd end as supplier_cd, " +

                "olit.reg_user, " +
                "olit.reg_date, " +
                "olit.upd_user, " +
                "olit.upd_date, " +
                "olit.upd_protect, " +
                "olit.order_goods_cost " +
			"FROM " +
				"order_list_input_temp olit " +

			//店販
			"left outer join goods_details gd " +
			"on (gd.company_cd = olit.company_cd and gd.office_cd = olit.office_cd and gd.gdd_goods_id = olit.goods_id and olit.goods_sales_kbn = '2') " +

			//業務
			"left outer join goods_work_details gwd " +
			"on (gwd.company_cd = olit.company_cd and gwd.office_cd = olit.office_cd and gwd.gwd_goods_work_id = olit.goods_id and olit.goods_sales_kbn = '3') " +

			"WHERE " +
				"olit.session_id = /*sessionId*/ " +
				"AND olit.company_cd = /*companyCd*/ " +
				"AND olit.office_cd = /*officeCd*/ " +
			"ORDER BY " +
				"olit.goods_name_kana ASC, " +
				"olit.goods_name ASC, " +
				"olit.supplier_name_kana ASC, " +
				"olit.supplier_name ASC, " +
				"olit.supplier_cd ASC, " +
				"olit.goods_sales_kbn ASC, " +
				"olit.goods_id ASC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "

	)
	@Arguments({ "sessionId", "companyCd", "officeCd", "dispCntFrom", "dispCnt" })
	public List<OrderListInputTempDto> selectDefaultSupplierCdBySessionIdOfficeCd(String sessionId,Integer companyCd, Integer officeCd, int dispCntFrom, int dispCnt);

	/**
	 * 店舗ごとのデータ取得
	 *
	 * 注文リストPDFで使用。order_list_input_tempの仕入先名が未登録なので、仕入先マスタと結合して仕入先名を取得
	 *
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"olit.session_id, " +
                "olit.company_cd, " +
                "olit.office_cd, " +
                "olit.goods_id, " +
                "olit.goods_sales_kbn, " +
                "olit.goods_name, " +
                "olit.goods_name_kana, " +
                "olit.goods_group, " +
                "olit.goods_group_name, " +
                "olit.goods_stock_cnt, " +
                "olit.goods_proper_stock_cnt, " +
                "coalesce(olit.order_cnt, 0) as order_cnt, " +
                "olit.order_cnt_input_flg, " +
                "olit.supplier_cd, " +

                "supplier.supplier_name, " +
                "supplier.supplier_name_kana, " +
                "supplier.supplier_tel, " +
                "supplier.supplier_fax, " +
                "supplier.supplier_mail_address, " +
                "supplier.supplier_address, " +

                "olit.reg_user, " +
                "olit.reg_date, " +
                "olit.upd_user, " +
                "olit.upd_date, " +
                "olit.upd_protect, " +
                "olit.order_goods_cost " +
			"FROM " +
				"order_list_input_temp olit " +

			"left outer join supplier on (supplier.company_cd = olit.company_cd and supplier.supplier_cd = olit.supplier_cd)" +

			"WHERE " +
				"olit.session_id = /*sessionId*/ " +
				"AND olit.company_cd = /*companyCd*/ " +
				"AND olit.office_cd = /*officeCd*/ " +
			"ORDER BY " +
				"olit.goods_name_kana ASC, " +
				"olit.goods_name ASC, " +
				"olit.supplier_name_kana ASC, " +
				"olit.supplier_name ASC, " +
				"olit.supplier_cd ASC, " +
				"olit.goods_sales_kbn ASC, " +
				"olit.goods_id ASC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "sessionId", "companyCd", "officeCd", "dispCntFrom", "dispCnt" })
	public List<OrderListInputTempDto> selectSupplierOrderListBySessionIdOfficeCd(String sessionId,Integer companyCd, Integer officeCd, int dispCntFrom, int dispCnt);

	/**
	 * @param orderListInputTempDto
	 * @return
	 */
	public int insert(OrderListInputTempDto orderListInputTempDto);

	/**
	 * 注文リスト入力一時データ作成
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @return
	 */
	@Sql(	"INSERT INTO order_list_input_temp (" +
				"session_id, " +
				"company_cd, " +
				"office_cd, " +
				"goods_id, " +
				"goods_sales_kbn, " +
				"goods_name, " +
				"goods_name_kana, " +
				"goods_group, " +
				"goods_group_name, " +
				"goods_stock_cnt, " +
				"goods_proper_stock_cnt, " +
				"order_cnt, " +
				"order_cnt_input_flg, " +
				"supplier_cd, " +
				"supplier_name, " +
				"supplier_name_kana, " +
				"supplier_tel, " +
				"supplier_fax, " +
				"supplier_mail_address, " +
				"supplier_address, " +
				"reg_user, " +
				"reg_date, " +
				"upd_user, " +
				"upd_date" +
			") " +
			"SELECT " +
				"/*sessionId*/ AS session_id, " +
				"/*companyCd*/ AS company_cd, " +
				"/*officeCd*/ AS office_cd," +
				"goods.goods_id, " +
				"goods.goods_sales_kbn, " +
				"goods.goods_name, " +
				"goods.goods_name_kana, " +
				"goods.goods_group, " +
				"goods.goods_group_name, " +
				"COALESCE(gsd.goods_stock_cnt,0) + COALESCE(gio.goods_in_cnt,0) - COALESCE(gio.goods_out_cnt,0) AS goods_stock_cnt, " +
				"COALESCE(gps.goods_proper_stock_cnt,0) AS goods_proper_stock_cnt, " +
				"CASE WHEN COALESCE(gps.goods_proper_stock_cnt,0) > (COALESCE(gsd.goods_stock_cnt,0) + COALESCE(gio.goods_in_cnt,0) - COALESCE(gio.goods_out_cnt,0)) THEN " +
					"COALESCE(gps.goods_proper_stock_cnt,0) - (COALESCE(gsd.goods_stock_cnt,0) + COALESCE(gio.goods_in_cnt,0) - COALESCE(gio.goods_out_cnt,0)) " +
				"ELSE " +
					"0 " +
				"END AS order_cnt, " +
				"false AS order_cnt_input_flg, " +
				"goods.supplier_cd, " +
				"s.supplier_name, " +
				"s.supplier_name_kana, " +
				"s.supplier_tel, " +
				"s.supplier_fax, " +
				"s.supplier_mail_address, " +
				"s.supplier_address, " +
				"/*haUserId*/ AS reg_user, " +
				"current_timestamp AS reg_date, " +
				"/*haUserId*/ AS upd_user, " +
				"current_timestamp AS upd_date " +
			"FROM ( " +
				"SELECT " +
					"g.gds_goods_id AS goods_id, " +
					"g.gds_sales_kbn AS goods_sales_kbn, " +
					"g.gds_goods_name AS goods_name, " +
					"g.gds_goods_name_kana AS goods_name_kana, " +
					"g.tenpo_group_no, " +
					"gd.gdd_supplier_cd AS supplier_cd, " +
					"gg.goods_group, " +
					"gg.goods_group_name " +
				"FROM " +
					"goods g " +
				"LEFT JOIN " +
					"goods_details gd " +
				"ON " +
					"gd.company_cd = /*companyCd*/ " +
					"AND gd.office_cd = /*officeCd*/ " +
					"AND g.gds_goods_id = gd.gdd_goods_id " +
				"LEFT JOIN " +
					"goods_group gg " +
				"ON " +
					"gg.company_cd = /*companyCd*/ " +
					"AND g.gds_goods_group = gg.goods_group " +
					"AND g.tenpo_group_no = gg.tenpo_group_no " +
				"WHERE " +
					"g.company_cd = /*companyCd*/ " +
					"AND g.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +
				"UNION ALL " +
				"SELECT " +
					"gw.gw_goods_work_id AS goods_id, " +
					"gw.gw_sales_kbn AS goods_sales_kbn, " +
					"gw.gw_goods_work_name AS goods_name, " +
					"gw.gw_goods_work_name_kana AS goods_name_kana, " +
					"gw.tenpo_group_no, " +
					"gwd.gwd_supplier_cd AS supplier_cd, " +
					"ggw.goods_group_work AS goods_group, " +
					"ggw.goods_group_work_name AS goods_group_name " +
				"FROM " +
					"goods_work gw " +
				"LEFT JOIN " +
					"goods_work_details gwd " +
				"ON " +
					"gwd.company_cd = /*companyCd*/ " +
					"AND gwd.office_cd = /*officeCd*/ " +
					"AND gw.gw_goods_work_id = gwd.gwd_goods_work_id " +
				"LEFT JOIN " +
					"goods_group_work ggw " +
				"ON " +
					"ggw.company_cd = /*companyCd*/ " +
					"AND gw.gw_goods_group_work = ggw.goods_group_work " +
					"AND gw.tenpo_group_no = ggw.tenpo_group_no " +
				"WHERE " +
					"gw.company_cd = /*companyCd*/ " +
			") goods " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"tgm.company_cd = /*companyCd*/ " +
				"AND tgm.office_cd = /*officeCd*/ " +
				"AND goods.tenpo_group_no = tgm.tenpo_group_no " +
			"LEFT JOIN " +
				"goods_stocktaking_details gsd " +
			"ON " +
				"gsd.company_cd = /*companyCd*/ " +
				"AND gsd.office_cd = /*officeCd*/ " +
				"AND gsd.goods_stocktaking_no = ( " +
					"SELECT " +
						"goods_stocktaking_no " +
					"FROM " +
						"goods_stocktaking " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND office_cd = /*officeCd*/ " +
						"AND goods_stocktaking_status_kbn = '" + HmConst.GOODS_STOCKTAKING_STATUS_KBN_END + "' " +
					"ORDER BY " +
						"goods_stocktaking_date DESC " +
					"LIMIT 1 " +
				") " +
				"AND goods.goods_id = gsd.goods_id " +
				"AND goods.goods_sales_kbn = gsd.goods_sales_kbn " +
			"LEFT JOIN ( " +
				"SELECT " +
					"goods_id, " +
					"goods_sales_kbn, " +
					"COALESCE(SUM(goods_in_cnt),0) AS goods_in_cnt, " +
					"COALESCE(SUM(goods_out_cnt),0) AS goods_out_cnt " +
				"FROM " +
					"goods_in_out " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND goods_stocktaking_no IS NULL " +
				"GROUP BY " +
					"goods_id, " +
					"goods_sales_kbn " +
			") gio " +
			"ON " +
				"goods.goods_id = gio.goods_id " +
				"AND goods.goods_sales_kbn = gio.goods_sales_kbn " +
			"LEFT JOIN " +
				"goods_proper_stock gps " +
			"ON " +
				"gps.company_cd = /*companyCd*/ " +
				"AND gps.office_cd = /*officeCd*/ " +
				"AND goods.goods_id = gps.goods_id " +
				"AND goods.goods_sales_kbn = gps.goods_sales_kbn " +
			"LEFT JOIN " +
				"supplier s " +
			"ON " +
				"s.company_cd = /*companyCd*/ " +
				"AND goods.supplier_cd = s.supplier_cd ")
	@Arguments( { "sessionId", "companyCd", "officeCd", "haUserId" })
	public int insertInputList(String sessionId, Integer companyCd, Integer officeCd, String haUserId);

	/**
	 * 注文リスト入力一時データ作成
	 * @param sessionId
	 * @param goodsOrderTarget
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"INSERT INTO order_list_input_temp (" +
			"session_id, " +
			"company_cd, " +
			"office_cd, " +
			"goods_id, " +
			"goods_sales_kbn, " +
			"goods_name, " +
			"goods_name_kana, " +
			"goods_group, " +
			"goods_group_name, " +
			"goods_stock_cnt, " +
			"goods_proper_stock_cnt, " +
			"reg_user, " +
			"reg_date, " +
			"upd_user, " +
			"upd_date" +
		") " +
		"SELECT " +
			"session_id, " +
			"company_cd, " +
			"office_cd, " +
			"goods_id, " +
			"goods_sales_kbn, " +
			"goods_name, " +
			"goods_name_kana, " +
			"goods_group, " +
			"goods_group_name, " +
			"goods_stock_cnt, " +
			"goods_proper_stock_cnt, " +
			"/*haUserId*/ AS reg_user, " +
			"current_timestamp AS reg_date, " +
			"/*haUserId*/ AS upd_user, " +
			"current_timestamp AS upd_date " +
		"FROM " +
			"goods_in_out_input_temp " +
		"WHERE " +
			"session_id = /*sessionId*/ " +
			"AND goods_order_target = /*goodsOrderTarget*/ "
	)
	@Arguments( { "sessionId", "goodsOrderTarget", "haUserId" })
	public int insertInputListFromGoodsInOutInputTemp(String sessionId, Boolean goodsOrderTarget, String haUserId);

	/**
	 * 注文リスト入力一時データ作成
	 * @param sessionId
	 * @param goodsOrderTarget
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"INSERT INTO order_list_input_temp (" +
			"session_id, " +
			"company_cd, " +
			"office_cd, " +
			"goods_id, " +
			"goods_sales_kbn, " +
			"goods_name, " +
			"goods_name_kana, " +
			"goods_group, " +
			"goods_group_name, " +
			"goods_stock_cnt, " +
			"goods_proper_stock_cnt, " +
			"reg_user, " +
			"reg_date, " +
			"upd_user, " +
			"upd_date" +
		") " +
		"SELECT " +
			"gst.session_id, " +
			"gst.company_cd, " +
			"gst.office_cd, " +
			"gst.goods_id, " +
			"gst.goods_sales_kbn, " +
			"gst.goods_name, " +
			"git.goods_name_kana, " +
			"gst.goods_group, " +
			"git.goods_group_name, " +
			"git.goods_stock_cnt, " +
			"git.goods_proper_stock_cnt, " +
			"/*haUserId*/		AS reg_user, " +
			"current_timestamp	AS reg_date, " +
			"/*haUserId*/		AS upd_user, " +
			"current_timestamp	AS upd_date " +
		"FROM " +
			"goods_select_temp		AS gst " +
			"LEFT JOIN " +
			"order_list_input_temp	AS olt " +
				"ON gst.session_id				= olt.session_id " +
					"AND gst.company_cd			= olt.company_cd " +
					"AND gst.office_cd			= olt.office_cd " +
					"AND gst.goods_id			= olt.goods_id " +
					"AND gst.goods_sales_kbn	= olt.goods_sales_kbn " +
			"LEFT JOIN " +
			"goods_in_out_input_temp	AS git " +
				"ON gst.session_id				= git.session_id " +
					"AND gst.company_cd			= git.company_cd " +
					"AND gst.office_cd			= git.office_cd " +
					"AND gst.goods_id			= git.goods_id " +
					"AND gst.goods_sales_kbn	= git.goods_sales_kbn " +
		"WHERE " +
			"gst.session_id = /*sessionId*/ " +
			"AND gst.goods_select_target = /*goodsSelectTarget*/ " +
			"AND olt.goods_id IS NULL "
	)
	@Arguments( { "sessionId", "goodsSelectTarget", "haUserId" })
	public int addInputListFromGoodsSelectTemp(String sessionId, Boolean goodsSelectTarget, String haUserId) ;

	/**
	 * 注文リスト入力一時保存データからインサート
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @param sessionId
	 * @param userId
	 * @return
	 */
	@Sql(	"INSERT INTO " +
				"order_list_input_temp( " +
					"session_id, " +
					"company_cd, " +
					"office_cd, " +
					"goods_id, " +
					"goods_sales_kbn, " +
					"goods_name, " +
					"goods_name_kana, " +
					"goods_group, " +
					"goods_group_name, " +
					"goods_stock_cnt, " +
					"goods_proper_stock_cnt, " +
					"order_cnt, " +
					"order_cnt_input_flg, " +
					"supplier_cd, " +
					"supplier_name, " +
					"supplier_name_kana, " +
					"supplier_tel, " +
					"supplier_fax, " +
					"supplier_mail_address, " +
					"supplier_address, " +
					"upd_protect, " +
					"order_goods_cost, " +
					"reg_user, " +
					"reg_date, " +
					"upd_user, " +
					"upd_date " +
				") " +
			"SELECT " +
				"/*sessionId*/ AS session_id, " +
				"company_cd, " +
				"office_cd, " +
				"goods_id, " +
				"goods_sales_kbn, " +
				"goods_name, " +
				"goods_name_kana, " +
				"goods_group, " +
				"goods_group_name, " +
				"goods_stock_cnt, " +
				"goods_proper_stock_cnt, " +
				"order_cnt, " +
				"order_cnt_input_flg, " +
				"supplier_cd, " +
				"supplier_name, " +
				"supplier_name_kana, " +
				"supplier_tel, " +
				"supplier_fax, " +
				"supplier_mail_address, " +
				"supplier_address, " +
				"upd_protect, " +
				"order_goods_cost, " +
				"/*userId*/ AS reg_user, " +
				"current_timestamp AS reg_date, " +
				"/*userId*/ AS upd_user, " +
				"current_timestamp AS upd_date " +
			"FROM " +
				"order_list_input_temp_save_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND ha_user_id = /*haUserId*/ ")
	@Arguments({"companyCd", "officeCd", "haUserId", "sessionId", "userId"})
	public int insertInputListFromSaveData(Integer companyCd, Integer officeCd, String haUserId, String sessionId, String userId);

	/**
	 * @param orderListInputTempDto
	 * @return
	 */
	public int update(OrderListInputTempDto orderListInputTempDto);

	/**
	 * 注文数リセット
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"order_list_input_temp " +
			"SET " +
				"order_cnt = " +
					"CASE WHEN goods_proper_stock_cnt > goods_stock_cnt THEN " +
						"goods_proper_stock_cnt - goods_stock_cnt " +
					"ELSE " +
						"0 " +
					"END, " +
				"order_cnt_input_flg = false, " +
				"upd_user = /*haUserId*/, " +
				"upd_date = current_timestamp " +
			"WHERE " +
				"session_id = /*sessionId*/ " +
				"AND company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ ")
	@Arguments( { "sessionId", "companyCd", "officeCd", "haUserId" })
	public int updateOrderCntReset(String sessionId, Integer companyCd, Integer officeCd, String haUserId);

	/**
	 * @param orderListInputTempDto
	 * @return
	 */
	public int delete(OrderListInputTempDto orderListInputTempDto);

	/**
	 * セッションIDが一致するレコードをすべて削除
	 * @param sessionId セッションID
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"order_list_input_temp " +
			"WHERE " +
				"session_id = /*sessionId*/ "
			)
	@Arguments( {"sessionId"})
	public void deleteAllSelect(String sessionId);

	/**
	 * セッションIDが一致するレコードをすべて削除
	 * @param sessionId セッションID
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"order_list_input_temp " +
			"WHERE " +
				"session_id = /*sessionId*/ " +
				"AND company_cd			= /*companyCd*/ " +
				"AND office_cd			= /*officeCd*/ " +
				"AND upd_user			= /*haUserId*/ " +
				"AND goods_id			= /*goodsId*/ " +
				"AND goods_sales_kbn	= /*goodsKbn*/ "
			)
	@Arguments( {"sessionId", "companyCd", "officeCd", "haUserId", "goodsId", "goodsKbn" })
	public void deleteInputData(String sessionId, Integer companyCd, Integer officeCd, String haUserId, String goodsId, String goodsKbn);

	/**
	 * 5時間前のレコードを削除
	 * @return
	 */
	@Sql("DELETE FROM order_list_input_temp WHERE to_char(reg_date, 'yyyymmddhh24miss') < to_char(current_timestamp + '-5 hours', 'yyyymmddhh24miss')")
	public void delete5Hour();

	/**
	 * 店舗ごとの商品原価を取得する。0とnullは除外する。
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"SELECT " +
		"  olit.* " +
		"  ,gd.goods_price " +
		"  ,gd.goods_cost " +
		"FROM order_list_input_temp olit " +

		"INNER JOIN (" +
			"SELECT " +
			"  g.company_cd, " +
			"  gd.office_cd, " +
			"  g.gds_goods_id AS goods_id, " +
			"  g.gds_sales_kbn AS goods_sales_kbn, " +
			"  COALESCE(gd.gdd_goods_price, 0) AS goods_price, " +
			"  COALESCE(gd.gdd_goods_cost, 0) AS goods_cost " +
			"FROM goods g " +
			"INNER JOIN goods_details gd " +
			"ON gd.company_cd = g.company_cd " +
			"AND gd.gdd_goods_id = g.gds_goods_id " +
			"AND gd.office_cd = /*officeCd*/ " +
			"WHERE g.company_cd = /*companyCd*/ " +
			"AND g.gds_sales_kbn = '2' " +
			"AND (gd.gdd_goods_price != 0 OR gd.gdd_goods_cost != 0) " +
			"UNION " +
			"SELECT " +
			"  gw.company_cd, " +
			"  gwd.office_cd, " +
			"  gw.gw_goods_work_id AS goods_id, " +
			"  gw.gw_sales_kbn AS sales_kbn, " +
			"  0 AS goods_price, " +
			"  COALESCE(gwd.gwd_goods_cost, 0) AS goods_cost " +
			"FROM goods_work gw " +
			"INNER JOIN goods_work_details gwd " +
			"ON gwd.company_cd = gw.company_cd " +
			"AND gwd.gwd_goods_work_id = gw.gw_goods_work_id " +
			"AND gwd.office_cd = /*officeCd*/ " +
			"WHERE gw.company_cd = /*companyCd*/ " +
			"AND gw.gw_sales_kbn = '3' " +
			"AND gwd.gwd_goods_cost != 0 " +
		") gd " +
		"ON gd.company_cd = olit.company_cd " +
		"AND gd.office_cd = olit.office_cd " +
		"AND gd.goods_id = olit.goods_id " +
		"AND gd.goods_sales_kbn = olit.goods_sales_kbn " +

		"WHERE olit.session_id = /*sessionId*/ " +
		"AND olit.company_cd = /*companyCd*/ " +
		"AND olit.office_cd = /*officeCd*/ "
	)
	@Arguments({ "sessionId", "companyCd", "officeCd" })
	public List<OrderListInputTempDto> selectGoodsCostBySessionIdOfficeCd(String sessionId,Integer companyCd, Integer officeCd);
}
