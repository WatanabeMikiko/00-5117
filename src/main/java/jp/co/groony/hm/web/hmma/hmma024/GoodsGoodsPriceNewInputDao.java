/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;

/**
 * 消費税増税の商品金額事前変更DAO
 * @author kakuta
 *
 */
@S2Dao(bean=GoodsGoodsPriceNewInputDto.class)
public interface GoodsGoodsPriceNewInputDao {

	/**
	 * 消費税増税の商品金額事前変更一覧取得
	 * @author kakuta
	 *
	 * @return
	 */
	@Sql(
		"SELECT COUNT(1) " +
		"FROM goods g " +

		"INNER JOIN " +
		"( SELECT company_cd, gdd_goods_id " +
			"FROM goods_details " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND gdd_price_input_flg = false " +
			"/*IF schOfficeCd!=null && schOfficeCd!='' */ AND office_cd = /*schOfficeCd*/ /*END*/" +
			"GROUP BY company_cd, gdd_goods_id ) gd " +
		"ON g.company_cd = gd.company_cd " +
		"AND g.gds_goods_id = gd.gdd_goods_id " +

		"WHERE g.company_cd = /*companyCd*/ " +
		"/*IF selectSalesKbnTab==@jp.co.groony.hm.web.hmma.hmma024.Hmma02484Page@SALES_KBN_TAB_TECH*/" +
		"AND g.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH  + "' " +
		"AND g.gds_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET  + "' " +
		"/*END*/" +
		"/*IF selectSalesKbnTab==@jp.co.groony.hm.web.hmma.hmma024.Hmma02484Page@SALES_KBN_TAB_SELL*/" +
		"AND g.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL  + "' " +
		"/*END*/" +
		"/*IF selectSalesKbnTab==@jp.co.groony.hm.web.hmma.hmma024.Hmma02484Page@SALES_KBN_TAB_COURSE_TICKETS*/" +
		"AND g.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH  + "' " +
		"AND g.gds_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_COURSE_TICKET  + "' " +
		"/*END*/" +
		"/*IF schGoodsName!=null && schGoodsName!='' */ AND ((g.gds_goods_name LIKE '%' || /*schGoodsName*/ || '%') OR (g.gds_goods_name_kana LIKE '%' || /*schGoodsName*/'ショウ' || '%')) /*END*/" +
		"/*IF schGoodsGroup!=null && schGoodsGroup!='' */ AND g.gds_goods_group = /*schGoodsGroup*/ /*END*/"
	)
	@Arguments( { "companyCd", "selectSalesKbnTab", "schGoodsName", "schGoodsGroup", "schOfficeCd" })
	public int selectCount(Integer companyCd, String selectSalesKbnTab, String schGoodsName, String schGoodsGroup, Integer schOfficeCd);

	/**
	 * 消費税増税の商品金額事前変更一覧取得
	 * @author kakuta
	 *
	 * @return
	 */
	@Sql(
			"SELECT * FROM ( " +
			// 一括
			"SELECT g.company_cd, g.gds_goods_id, g.gds_goods_group, g.gds_goods_name, g.gds_goods_name_kana, " +
					"g.tenpo_group_no, g.gds_goods_price_flg, g.gds_sales_kbn, g.gds_ticket_kbn, " +
					"0 as office_cd, null as of_name, gd.gdd_goods_price, gd.goods_price_new, " +
					"g.goods_group_name, g.gg_dsp_order, " +
					"ctd.round_no, ctd.ctd_name, ctd.working_mins, ctd.available_price, ctapn.available_price_new, " +
					"gd.process_name, gd.process_id, gd.pd_disp_order, gd.money_division_kbn, gd.money_division, gd.money_division_new, " +
					"g.gds_goods_tax_cd, gd.goods_tax_cd_new, " +
					"gd.gdd_goods_cost, gd.goods_cost_new " +
			"FROM " +
				"( SELECT g.*, gg.goods_group_name, gg.dsp_order as gg_dsp_order " +
					"FROM goods g " +

					"INNER JOIN " +
					"( SELECT company_cd, gdd_goods_id " +
						"FROM goods_details " +
						"WHERE company_cd = /*companyCd*/ " +
						"AND gdd_price_input_flg = false " +
						"/*IF schOfficeCd!=null && schOfficeCd!='' */ AND office_cd = /*schOfficeCd*/ /*END*/" +
						"GROUP BY company_cd, gdd_goods_id ) gd " +
					"ON g.company_cd = gd.company_cd " +
					"AND g.gds_goods_id = gd.gdd_goods_id " +

					"LEFT JOIN goods_group gg " +
					"ON g.company_cd = gg.company_cd " +
					"AND g.gds_goods_group = gg.goods_group " +

					"WHERE g.company_cd = /*companyCd*/ " +
					"/*IF selectSalesKbnTab==@jp.co.groony.hm.web.hmma.hmma024.Hmma02484Page@SALES_KBN_TAB_TECH*/" +
					"AND g.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH  + "' " +
					"AND g.gds_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET  + "' " +
					"/*END*/" +
					"/*IF selectSalesKbnTab==@jp.co.groony.hm.web.hmma.hmma024.Hmma02484Page@SALES_KBN_TAB_SELL*/" +
					"AND g.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL  + "' " +
					"/*END*/" +
					"/*IF selectSalesKbnTab==@jp.co.groony.hm.web.hmma.hmma024.Hmma02484Page@SALES_KBN_TAB_COURSE_TICKETS*/" +
					"AND g.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH  + "' " +
					"AND g.gds_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_COURSE_TICKET  + "' " +
					"/*END*/" +
					"/*IF schGoodsName!=null && schGoodsName!='' */ AND ((g.gds_goods_name LIKE '%' || /*schGoodsName*/ || '%') OR (g.gds_goods_name_kana LIKE '%' || /*schGoodsName*/'ショウ' || '%')) /*END*/" +
					"/*IF schGoodsGroup!=null && schGoodsGroup!='' */ AND g.gds_goods_group = /*schGoodsGroup*/ /*END*/" +
					"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_KBN_ASC*/ORDER BY g.gds_sales_kbn ASC, g.gds_ticket_kbn ASC, gg.dsp_order, g.gds_goods_name_kana ASC, g.gds_goods_name ASC, g.gds_goods_id/*END*/ " +
					"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_KBN_DESC*/ORDER BY g.gds_sales_kbn DESC, g.gds_ticket_kbn DESC, gg.dsp_order, g.gds_goods_name_kana DESC, g.gds_goods_name DESC, g.gds_goods_id/*END*/ " +
					"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/" +
				") g " +

				"LEFT JOIN " +
				"( SELECT gd.company_cd, gd.gdd_goods_id, MAX(gd.gdd_goods_price) AS gdd_goods_price, gd.gdd_price_input_flg, " +
						"MAX(ggpn.goods_price_new) AS goods_price_new, " +
						"p.process_name, pd.process_id, pd.disp_order as pd_disp_order, " +
						"MAX(pd.money_division_kbn) AS money_division_kbn, MAX(pd.money_division) AS money_division, MAX(pdmdn.money_division_new) AS money_division_new, " +
						"MAX(ggpn.goods_tax_cd_new) AS goods_tax_cd_new, " +
						"MAX(gd.gdd_goods_cost) AS gdd_goods_cost, MAX(ggpn.goods_cost_new) AS goods_cost_new " +
					"FROM goods_details gd " +

					"LEFT JOIN goods_goods_price_new ggpn " +
					"ON gd.company_cd = ggpn.company_cd " +
					"AND ggpn.office_cd = 0 " +
					"AND gd.gdd_goods_id = ggpn.goods_id " +

					"LEFT JOIN process_details pd " +
					"ON gd.company_cd = pd.company_cd " +
					"AND gd.office_cd = pd.office_cd " +
					"AND gd.gdd_goods_id = pd.prc_goods_id " +

					"LEFT JOIN process p " +
					"ON pd.company_cd = p.company_cd " +
					"AND pd.office_cd = p.office_cd " +
					"AND pd.process_id = p.process_id " +

					"LEFT JOIN process_details_money_division_new pdmdn " +
					"ON pd.company_cd = pdmdn.company_cd " +
					"AND pdmdn.office_cd = 0 " +
					"AND pd.prc_goods_id = pdmdn.goods_id " +
					"AND pd.process_id = pdmdn.process_id " +

					"WHERE gd.company_cd = /*companyCd*/ AND gd.gdd_price_input_flg = false " +
					"GROUP BY gd.company_cd, gd.gdd_goods_id, gd.gdd_price_input_flg, p.process_name, pd.process_id, pd.disp_order ) gd " +
				"ON g.company_cd = gd.company_cd " +
				"AND g.gds_goods_id = gd.gdd_goods_id " +

				"LEFT JOIN course_tickets_details ctd " +
				"ON g.company_cd = ctd.company_cd " +
				"AND g.gds_goods_id = ctd.goods_id " +

				"LEFT JOIN course_tickets_available_price_new ctapn " +
				"ON ctd.company_cd = ctapn.company_cd " +
				"AND ctd.goods_id = ctapn.goods_id " +
				"AND ctd.round_no = ctapn.round_no " +

				"WHERE g.company_cd = /*companyCd*/ " +
				"AND g.gds_goods_price_flg = '" + HmConst.REGISTER_ALL + "' " +
				"AND gd.gdd_price_input_flg = false " +
			// 店舗ごと(商品)
			"UNION ALL " +
			"SELECT g.company_cd, g.gds_goods_id, g.gds_goods_group, g.gds_goods_name, g.gds_goods_name_kana, " +
				"g.tenpo_group_no, g.gds_goods_price_flg, g.gds_sales_kbn, g.gds_ticket_kbn, " +
				"0 AS office_cd, null AS of_name, null AS gdd_goods_price, null AS goods_price_new, " +
				"g.goods_group_name, g.gg_dsp_order, " +
				"null AS round_no, null AS ctd_name, null AS working_mins, null AS available_price, null AS available_price_new, " +
				"null AS process_name, null AS process_id, null AS pd_disp_order, null AS money_division_kbn, null AS money_division, null AS money_division_new, " +
				"g.gds_goods_tax_cd, ggpn.goods_tax_cd_new, " +
				"null AS gdd_goods_cost, null AS goods_cost_new " +
			"FROM " +
				"( SELECT g.*, gg.goods_group_name, gg.dsp_order as gg_dsp_order " +
					"FROM goods g " +

					"INNER JOIN " +
					"( SELECT company_cd, gdd_goods_id " +
						"FROM goods_details " +
						"WHERE company_cd = /*companyCd*/ " +
						"AND gdd_price_input_flg = false " +
						"/*IF schOfficeCd!=null && schOfficeCd!='' */ AND office_cd = /*schOfficeCd*/ /*END*/" +
						"GROUP BY company_cd, gdd_goods_id ) gd " +
					"ON g.company_cd = gd.company_cd " +
					"AND g.gds_goods_id = gd.gdd_goods_id " +

					"LEFT JOIN goods_group gg " +
					"ON g.company_cd = gg.company_cd " +
					"AND g.gds_goods_group = gg.goods_group " +

					"WHERE g.company_cd = /*companyCd*/ " +
					"/*IF selectSalesKbnTab==@jp.co.groony.hm.web.hmma.hmma024.Hmma02484Page@SALES_KBN_TAB_TECH*/" +
					"AND g.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH  + "' " +
					"AND g.gds_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET  + "' " +
					"/*END*/" +
					"/*IF selectSalesKbnTab==@jp.co.groony.hm.web.hmma.hmma024.Hmma02484Page@SALES_KBN_TAB_SELL*/" +
					"AND g.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL  + "' " +
					"/*END*/" +
					"/*IF selectSalesKbnTab==@jp.co.groony.hm.web.hmma.hmma024.Hmma02484Page@SALES_KBN_TAB_COURSE_TICKETS*/" +
					"AND g.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH  + "' " +
					"AND g.gds_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_COURSE_TICKET  + "' " +
					"/*END*/" +
					"/*IF schGoodsName!=null && schGoodsName!='' */ AND ((g.gds_goods_name LIKE '%' || /*schGoodsName*/ || '%') OR (g.gds_goods_name_kana LIKE '%' || /*schGoodsName*/'ショウ' || '%')) /*END*/" +
					"/*IF schGoodsGroup!=null && schGoodsGroup!='' */ AND g.gds_goods_group = /*schGoodsGroup*/ /*END*/" +
					"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_KBN_ASC*/ORDER BY g.gds_sales_kbn ASC, g.gds_ticket_kbn ASC, gg.dsp_order, g.gds_goods_name_kana ASC, g.gds_goods_name ASC, g.gds_goods_id/*END*/ " +
					"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_KBN_DESC*/ORDER BY g.gds_sales_kbn DESC, g.gds_ticket_kbn DESC, gg.dsp_order, g.gds_goods_name_kana DESC, g.gds_goods_name DESC, g.gds_goods_id/*END*/ " +
					"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/" +
				")g " +
				"LEFT JOIN goods_goods_price_new ggpn " +
				"ON g.company_cd = ggpn.company_cd " +
				"AND 0 = ggpn.office_cd " +
				"AND g.gds_goods_id = ggpn.goods_id " +
				"WHERE g.company_cd = /*companyCd*/ " +
				"AND g.gds_goods_price_flg = '" + HmConst.REGISTER_UNIT + "' " +
			// 店舗ごと(商品明細)
			"UNION ALL " +
			"SELECT g.company_cd, g.gds_goods_id, g.gds_goods_group, g.gds_goods_name, g.gds_goods_name_kana, " +
				"g.tenpo_group_no, g.gds_goods_price_flg, g.gds_sales_kbn, g.gds_ticket_kbn, " +
				"gd.office_cd, gd.of_name, gd.gdd_goods_price, gd.goods_price_new, " +
				"g.goods_group_name, g.gg_dsp_order, " +
				"null AS round_no, null AS ctd_name, null AS working_mins, null AS available_price, null AS available_price_new, " +
				"gd.process_name, gd.process_id, gd.pd_disp_order, gd.money_division_kbn, gd.money_division, gd.money_division_new, " +
				"null AS gds_goods_tax_cd, null AS goods_tax_cd_new, " +
				"gd.gdd_goods_cost, gd.goods_cost_new " +
			"FROM " +
				"( SELECT g.*, gg.goods_group_name, gg.dsp_order as gg_dsp_order " +
					"FROM goods g " +

					"INNER JOIN " +
					"( SELECT company_cd, gdd_goods_id " +
						"FROM goods_details " +
						"WHERE company_cd = /*companyCd*/ " +
						"AND gdd_price_input_flg = false " +
						"/*IF schOfficeCd!=null && schOfficeCd!='' */ AND office_cd = /*schOfficeCd*/ /*END*/" +
						"GROUP BY company_cd, gdd_goods_id ) gd " +
					"ON g.company_cd = gd.company_cd " +
					"AND g.gds_goods_id = gd.gdd_goods_id " +

					"LEFT JOIN goods_group gg " +
					"ON g.company_cd = gg.company_cd " +
					"AND g.gds_goods_group = gg.goods_group " +

					"WHERE g.company_cd = /*companyCd*/ " +
					"/*IF selectSalesKbnTab==@jp.co.groony.hm.web.hmma.hmma024.Hmma02484Page@SALES_KBN_TAB_TECH*/" +
					"AND g.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH  + "' " +
					"AND g.gds_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET  + "' " +
					"/*END*/" +
					"/*IF selectSalesKbnTab==@jp.co.groony.hm.web.hmma.hmma024.Hmma02484Page@SALES_KBN_TAB_SELL*/" +
					"AND g.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL  + "' " +
					"/*END*/" +
					"/*IF selectSalesKbnTab==@jp.co.groony.hm.web.hmma.hmma024.Hmma02484Page@SALES_KBN_TAB_COURSE_TICKETS*/" +
					"AND g.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH  + "' " +
					"AND g.gds_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_COURSE_TICKET  + "' " +
					"/*END*/" +
					"/*IF schGoodsName!=null && schGoodsName!='' */ AND ((g.gds_goods_name LIKE '%' || /*schGoodsName*/ || '%') OR (g.gds_goods_name_kana LIKE '%' || /*schGoodsName*/'ショウ' || '%')) /*END*/" +
					"/*IF schGoodsGroup!=null && schGoodsGroup!='' */ AND g.gds_goods_group = /*schGoodsGroup*/ /*END*/" +
					"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_KBN_ASC*/ORDER BY g.gds_sales_kbn ASC, g.gds_ticket_kbn ASC, gg.dsp_order, g.gds_goods_name_kana ASC, g.gds_goods_name ASC, g.gds_goods_id/*END*/ " +
					"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_KBN_DESC*/ORDER BY g.gds_sales_kbn DESC, g.gds_ticket_kbn DESC, gg.dsp_order, g.gds_goods_name_kana DESC, g.gds_goods_name DESC, g.gds_goods_id/*END*/ " +
					"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/" +
				")g " +

				"LEFT JOIN " +
				"( SELECT gd.company_cd, gd.gdd_goods_id, gd.office_cd, gd.gdd_goods_price AS gdd_goods_price, gd.gdd_price_input_flg, " +
						"ggpn.goods_price_new AS goods_price_new, " +
						"p.process_name, pd.process_id, pd.disp_order as pd_disp_order, " +
						"pd.money_division_kbn, pd.money_division, pdmdn.money_division_new, o.of_name, " +
						"gd.gdd_goods_cost, ggpn.goods_cost_new " +
					"FROM goods_details gd " +

					"LEFT JOIN goods_goods_price_new ggpn " +
					"ON gd.company_cd = ggpn.company_cd " +
					"AND gd.office_cd = ggpn.office_cd " +
					"AND gd.gdd_goods_id = ggpn.goods_id " +

					"LEFT JOIN process_details pd " +
					"ON gd.company_cd = pd.company_cd " +
					"AND gd.office_cd = pd.office_cd " +
					"AND gd.gdd_goods_id = pd.prc_goods_id " +

					"LEFT JOIN office o " +
					"ON gd.company_cd = o.company_cd " +
					"AND gd.office_cd = o.office_cd " +

					"LEFT JOIN process p " +
					"ON pd.company_cd = p.company_cd " +
					"AND pd.office_cd = p.office_cd " +
					"AND pd.process_id = p.process_id " +

					"LEFT JOIN process_details_money_division_new pdmdn " +
					"ON pd.company_cd = pdmdn.company_cd " +
					"AND pd.office_cd = pdmdn.office_cd " +
					"AND pd.prc_goods_id = pdmdn.goods_id " +
					"AND pd.process_id = pdmdn.process_id " +

					"WHERE gd.company_cd = /*companyCd*/ AND gd.gdd_price_input_flg = false ) gd " +
				"ON g.company_cd = gd.company_cd " +
				"AND g.gds_goods_id = gd.gdd_goods_id " +

				"WHERE g.company_cd = /*companyCd*/ " +
				"AND g.gds_goods_price_flg = '" + HmConst.REGISTER_UNIT + "' " +
				"AND gd.gdd_price_input_flg = false " +
			") gu " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_KBN_ASC*/ORDER BY gu.gds_sales_kbn ASC, gu.gds_ticket_kbn ASC, gu.gg_dsp_order, gu.gds_goods_name_kana ASC, gu.gds_goods_name ASC, gu.gds_goods_id, gu.office_cd,  gu.round_no, gu.pd_disp_order/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_KBN_DESC*/ORDER BY gu.gds_sales_kbn DESC, gu.gds_ticket_kbn DESC, gu.gg_dsp_order, gu.gds_goods_name_kana DESC, gu.gds_goods_name DESC, gu.gds_goods_id, gu.office_cd,  gu.round_no, gu.pd_disp_order/*END*/ "
		)
	@Arguments( { "companyCd", "selectSalesKbnTab", "schGoodsName", "schGoodsGroup", "schOfficeCd", "sortType", "dispCntFrom", "dispCnt" })
	public  List<GoodsGoodsPriceNewInputDto> selectList(Integer companyCd, String selectSalesKbnTab, String schGoodsName, String schGoodsGroup, Integer schOfficeCd, String sortType, int dispCntFrom, int dispCnt);
}
