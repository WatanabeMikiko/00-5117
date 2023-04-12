/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/dao/GoodsDetailsDao.java,v 1.2 2010/06/17 08:35:43 anzawa Exp $
 * VERSION   : $Revision: 1.2 $
 * DATE      : $Date: 2010/06/17 08:35:43 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDetailsDto;

/**
 * 商品明細DAO
 *
 * @author kakuta
 */
@S2Dao(bean=GoodsDetailsDto.class)
public interface GoodsDetailsDao {

	/**
	 * 全件取得
	 * @return 商品明細DTO（配列）
	 */
	public GoodsDetailsDto[] selectAll();

	/**
	 * キーを条件に取得
	 * @param companyCd		会社コード
	 * @param gddGoodsId	商品コード
	 * @param officeCd		オフィスコード
	 * @return 商品明細DTO（配列）
	 */
	@Sql(
		"select * from goods_details where company_cd = /*companyCd*/ and gdd_goods_id = /*gddGoodsId*/ and office_cd = /*officeCd*/"
			)
	@Arguments( { "companyCd", "gddGoodsId", "officeCd"})
	public GoodsDetailsDto selectById(Integer companyCd, String gddGoodsId, Integer officeCd);

	/**
	 * キーを条件に取得
	 * @param companyCd		会社コード
	 * @param gddGoodsId	商品コード
	 * @return 商品明細DTO（配列）
	 */
	@Arguments( { "company_cd", "gdd_goods_id"})
	public List<GoodsDetailsDto> selectByCompanyCdId(Integer companyCd, String gddGoodsId);

	/**
	 * 同一業務用商品IDの設定
	 * @param companyCd		会社コード
	 * @param gddGoodsId	商品コード
	 * @param officeCd		オフィスコード
	 * @param commonGoodsId	同一業務用商品ID
	 * @return なし
	 */
	@Sql(
		"UPDATE " +
			"goods_details " +
		"SET " +
			"gdd_common_goods_id = tgm /*commonGoodsId*/ " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND gdd_goods_id = /*gddGoodsId*/ " +
			"AND office_cd = /*officeCd*/ "
			)
	@Arguments( {"company_cd", "gdd_goods_id", "office_cd", "gdd_common_goods_id"})
	public void setGddCommonGoodsId(Integer companyCd, String gddGoodsId, Integer officeCd, Integer commonGoodsId);

	/**
	 * 店舗グループNOを条件にオフィスコードのみの商品明細を取得
	 * @param tenpoGroupNo	店舗グループNO
	 * @return 商品明細DTO（配列）
	 */
	@Sql(
		"SELECT " +
			"o.company_cd, " +
			"tgm.office_cd, " +
			"o.of_name, " +
			"false as gdd_price_input_flg, " +
			"'0' as gdd_point_kbn, " +
			"o.of_use_pos_term, " +
			"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			",false AS total_time_kbn " +
		"FROM " +
			"tenpo_group_mapping tgm " +
		"INNER JOIN " +
			"office o " +
		"ON " +
			"tgm.office_cd = o.office_cd " +
		"WHERE " +
			"tenpo_group_no = /*tenpoGroupNo*/ " +
		"ORDER BY " +
			"o.of_sort_no, o.office_cd"
			)
	@Arguments( {"tenpoGroupNo"})
	public List<GoodsDetailsDto> selectByTenpoGroupNo(Integer tenpoGroupNo);

	/**
	 * 店舗グループNOを条件に取得
	 * @param companyCd		会社コード
	 * @param gddGoodsId	商品コード
	 * @param tenpoGroupNo	店舗グループNO
	 * @return 商品明細DTO（配列）
	 */
	@Sql(
		"SELECT " +
			"o.company_cd, " +
			"gd.gdd_goods_id, " +
			"tgm.office_cd, " +
			"o.of_name, " +
			"o.of_use_pos_term, " +
			"gd.gdd_goods_price, " +
			"gd.gdd_price_input_flg, " +
			"gd.gdd_point_kbn, " +
			"gd.gdd_manual_point, " +
			"gd.gdd_sale_active, " +
			"gd.gdd_sale_price_kbn, " +
			"gd.gdd_sale_price, " +
			"gd.gdd_sale_percent, " +
			"gd.gdd_sale_term_from, " +
			"gd.gdd_sale_term_to, " +
			"gd.gdd_timesale_active, " +
			"gd.gdd_timesale_price_kbn, " +
			"gd.gdd_timesale_price, " +
			"gd.gdd_timesale_percent, " +
			"gd.gdd_timesale_time_from, " +
			"gd.gdd_timesale_time_to, " +
			"gd.gdd_timesale_ope_kbn, " +
			"gd.gdd_timesale_week_mon, " +
			"gd.gdd_timesale_week_tue, " +
			"gd.gdd_timesale_week_wed, " +
			"gd.gdd_timesale_week_thu, " +
			"gd.gdd_timesale_week_fri, " +
			"gd.gdd_timesale_week_sat, " +
			"gd.gdd_timesale_week_sun, " +
			"gd.gdd_timesale_ope_term_from, " +
			"gd.gdd_timesale_ope_term_to, " +
			"gd.reg_user, " +
			"gd.reg_date, " +
			"gd.upd_user, " +
			"gd.upd_date, " +
			"get_item_name('0240000004'/* HmConst.HCD_GOODSPOINT_KBN*/, gd.gdd_point_kbn) AS gddPointKbnName, " +
			"gd.gdd_supplier_cd, " +
			"(SELECT supplier_name FROM supplier WHERE company_cd = gd.company_cd AND supplier_cd = gd.gdd_supplier_cd) AS gddSupplierName, " +
			"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			", COALESCE(gd.gdd_goods_cost, 0) AS gdd_goods_cost " +
			", gd.gds_sales_kbn " +
			", gd.total_time_kbn " +
		"FROM ( " +
			"SELECT " +
				"* " +
			"FROM " +
			  	"tenpo_group_mapping " +
			"WHERE " +
				"tenpo_group_no = /*tenpoGroupNo*/ " +
			") tgm " +
		"LEFT JOIN ( " +
			"SELECT " +
				"company_cd, " +
				"office_cd, " +
				"gdd_goods_id, " +
				"gdd_goods_price, " +
				"gdd_goods_cost, " +
				"'0' AS gds_sales_kbn, " +
				"gdd_price_input_flg, " +
				"gdd_point_kbn, " +
				"gdd_manual_point, " +
				"gdd_sale_active, " +
				"gdd_sale_price_kbn, " +
				"gdd_sale_price, " +
				"gdd_sale_percent, " +
				"gdd_sale_term_from, " +
				"gdd_sale_term_to, " +
				"gdd_timesale_active, " +
				"gdd_timesale_price_kbn, " +
				"gdd_timesale_price, " +
				"gdd_timesale_percent, " +
				"gdd_timesale_time_from, " +
				"gdd_timesale_time_to, " +
				"gdd_timesale_ope_kbn, " +
				"gdd_timesale_week_mon, " +
				"gdd_timesale_week_tue, " +
				"gdd_timesale_week_wed, " +
				"gdd_timesale_week_thu, " +
				"gdd_timesale_week_fri, " +
				"gdd_timesale_week_sat, " +
				"gdd_timesale_week_sun, " +
				"gdd_timesale_ope_term_from, " +
				"gdd_timesale_ope_term_to, " +
				"gdd_supplier_cd, " +
//				"gdd_goods_exclude_shop, " +
				"reg_user, " +
				"reg_date, " +
				"upd_user, " +
				"upd_date, " +
				"total_time_kbn " +
			"FROM " +
				"goods_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"gdd_goods_id = /*gddGoodsId*/ " +
			"UNION ALL " +
			"SELECT " +
				"company_cd, " +
				"office_cd, " +
				"gwd_goods_work_id AS gdd_goods_id, " +
				"0 AS gdd_goods_price, " +
				"gwd_goods_cost AS gdd_goods_cost, " +
				"'" + HmConst.GOODS_SALES_KBN_WORK + "' AS gds_sales_kbn, " +
				"NULL AS gdd_price_input_flg, " +
				"NULL AS gdd_point_kbn, " +
				"NULL AS gdd_manual_point, " +
				"NULL AS gdd_sale_active, " +
				"NULL AS gdd_sale_price_kbn, " +
				"NULL AS gdd_sale_price, " +
				"NULL AS gdd_sale_percent, " +
				"NULL AS gdd_sale_term_from, " +
				"NULL AS gdd_sale_term_to, " +
				"NULL AS gdd_timesale_active, " +
				"NULL AS gdd_timesale_price_kbn, " +
				"NULL AS gdd_timesale_price, " +
				"NULL AS gdd_timesale_percent, " +
				"NULL AS gdd_timesale_time_from, " +
				"NULL AS gdd_timesale_time_to, " +
				"NULL AS gdd_timesale_ope_kbn, " +
				"NULL AS gdd_timesale_week_mon, " +
				"NULL AS gdd_timesale_week_tue, " +
				"NULL AS gdd_timesale_week_wed, " +
				"NULL AS gdd_timesale_week_thu, " +
				"NULL AS gdd_timesale_week_fri, " +
				"NULL AS gdd_timesale_week_sat, " +
				"NULL AS gdd_timesale_week_sun, " +
				"NULL AS gdd_timesale_ope_term_from, " +
				"NULL AS gdd_timesale_ope_term_to, " +
				"gwd_supplier_cd AS gdd_supplier_cd, " +
//				"false AS gdd_goods_exclude_shop, " +
				"reg_user, " +
				"reg_date, " +
				"upd_user, " +
				"upd_date, " +
				"NULL AS total_time_kbn " +
			"FROM " +
				"goods_work_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"gwd_goods_work_id = /*gddGoodsId*/ " +
			") gd " +
		"ON " +
			"tgm.office_cd = gd.office_cd " +
		"INNER JOIN " +
			"office o " +
		"ON " +
			"tgm.office_cd = o.office_cd " +
//		"WHERE " +
//			"gd.gdd_goods_exclude_shop = false " +
		"ORDER BY " +
			"o.of_sort_no, o.office_cd"
			)
	@Arguments( {"companyCd", "gddGoodsId", "tenpoGroupNo"})
	public List<GoodsDetailsDto> selectByTenpoGroupNo2(Integer companyCd, String gddGoodsId, Integer tenpoGroupNo);

	/**
	 * 店舗グループNOを条件に取得
	 * @param companyCd		会社コード
	 * @param gddGoodsId	商品コード
	 * @param tenpoGroupNo	店舗グループNO
	 * @return 商品明細DTO（配列）
	 */
	@Sql(
		"SELECT " +
			"o.company_cd,gd.gdd_goods_id,tgm.office_cd," +
			"o.of_name,o.of_use_pos_term," +
			"gd.gdd_goods_price,gd.gdd_price_input_flg," +
			"gd.gdd_point_kbn,gd.gdd_manual_point," +
			"gd.gdd_sale_active,gd.gdd_sale_price_kbn," +
			"gd.gdd_sale_price,gd.gdd_sale_percent," +
			"gd.gdd_sale_term_from,gd.gdd_sale_term_to," +
			"gd.gdd_timesale_active,gd.gdd_timesale_price_kbn," +
			"gd.gdd_timesale_price,gd.gdd_timesale_percent," +
			"gd.gdd_timesale_time_from,gd.gdd_timesale_time_to," +
			"gd.gdd_timesale_ope_kbn," +
			"gd.gdd_timesale_week_mon,gd.gdd_timesale_week_tue," +
			"gd.gdd_timesale_week_wed,gd.gdd_timesale_week_thu," +
			"gd.gdd_timesale_week_fri,gd.gdd_timesale_week_sat,gd.gdd_timesale_week_sun," +
			"gd.gdd_timesale_ope_term_from,gd.gdd_timesale_ope_term_to," +
			"gd.gdd_same_goods_work_id," +
			"gd.reg_user,gd.reg_date,gd.upd_user,gd.upd_date," +
			"gd.working_hours,gg.working_hours AS groupWorkingHours," +
			"gd.gdd_last_reservation_time," +
			"get_item_name('0240000004'/* HmConst.HCD_GOODSPOINT_KBN*/, gd.gdd_point_kbn) AS gddPointKbnName, " +
			"gd.gdd_supplier_cd, " +
			"(SELECT supplier_name FROM supplier WHERE company_cd = gd.company_cd AND supplier_cd = gd.gdd_supplier_cd) AS gddSupplierName, " +
			"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
//			", gdd_goods_exclude_shop " +
			", gdd_livemembers_exclude_shop " +
			", COALESCE(gd.gdd_goods_cost, 0) AS gdd_goods_cost " +
			", total_time_kbn " +
		"FROM tenpo_group_mapping tgm " +
			"INNER JOIN goods_details gd ON gd.company_cd = tgm.company_cd AND gd.office_cd = tgm.office_cd AND gd.gdd_goods_id = /*gddGoodsId*/ " +
			"INNER JOIN office o ON o.office_cd = tgm.office_cd " +
			"INNER JOIN goods_group gg ON gg.company_cd = tgm.company_cd AND gg.goods_group = /*gddGoodsGroup*/ " +
		"WHERE tgm.tenpo_group_no = /*tenpoGroupNo*/ AND tgm.company_cd = /*companyCd*/ " +
		"ORDER BY o.of_sort_no, tgm.office_cd ASC"
			)
	@Arguments( {"companyCd", "gddGoodsId", "gddGoodsGroup", "tenpoGroupNo"})
	public List<GoodsDetailsDto> selectWorkingHoursByTenpoGroup(Integer companyCd, String gddGoodsId, String gddGoodsGroup, Integer tenpoGroupNo);

	/**
	 * 商品リスト取得
	 * @param companyCd 			[必須] 会社コード
	 * @param officeCd 				[必須] オフィスコード
	 * @param schGoodsGroup			[任意]　商品グループID
	 * @param dispCntFrom			[任意]　オフセット
	 * @param dispCnt				[任意]　リミット
	 * @return 商品リスト 商品カナ昇順
	 */
	@Sql("SELECT " +
			"g.company_cd, " +
			"g.gds_goods_id, " +
			"g.gds_goods_name, " +
			"g.gds_goods_group, " +
			"gg.goods_group_name as gds_goods_group_name, " +
			"gd.* " +
		"FROM " +
			"goods g " +
		"LEFT OUTER JOIN " +
			"goods_group gg " +
		"ON " +
			"g.company_cd = gg.company_cd " +
		"AND " +
			"g.gds_goods_group = gg.goods_group " +
		"LEFT OUTER JOIN " +
			"( SELECT * FROM goods_details gd " +
			   "WHERE gd.company_cd = /*companyCd*/ " +
			     "AND gd.office_cd = /*officeCd*/ ) gd " +
		"ON " +
			"g.company_cd = gd.company_cd " +
		"AND " +
			"g.gds_goods_id = gd.gdd_goods_id " +
		"INNER JOIN " +
			"tenpo_group_mapping tgm " +
		"ON " +
			"g.tenpo_group_no = tgm.tenpo_group_no " +
		"WHERE " +
			"g.company_cd = /*companyCd*/ " +
		"AND " +
			"tgm.office_cd = /*officeCd*/ " +
		"/*IF schGoodsGroup!=null && schGoodsGroup!='' */ AND gg.goods_group = /*schGoodsGroup*/ /*END*/" +
		"ORDER BY " +
			"gg.dsp_order ASC , g.gds_goods_name_kana ASC , g.gds_goods_id ASC " +
		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "companyCd", "officeCd", "schGoodsGroup", "dispCntFrom", "dispCnt" })
	public List<GoodsDetailsDto> selectByGoodsGroup(
			Integer companyCd, Integer officeCd, String schGoodsGroup, Integer dispCntFrom, Integer dispCnt);

	/**
	 * 商品リスト取得
	 * @param companyCd 			[必須] 会社コード
	 * @param officeCd 				[必須] オフィスコード
	 * @param schGoodsGroup			[任意]　商品グループID
	 * @param dispCntFrom			[任意]　オフセット
	 * @param dispCnt				[任意]　リミット
	 * @return 商品リスト 商品カナ昇順
	 */
	@Sql(
		"SELECT " +
			"g.company_cd, " +
			"g.gds_goods_id, " +
			"g.gds_goods_name, " +
			"g.gds_goods_group, " +
			"gg.goods_group_name as gds_goods_group_name, " +
			"gd.* " +
			",gg.working_hours AS groupWorkingHours " +
			",g.gds_sales_kbn " +
			",g.gds_goods_tax_cd " +
			",gt.goods_tax_rate AS gddGoodsPriceTaxRate " +
			",COALESCE(stk.tax_kbn, '0') AS stk_tax_kbn " +
			",gt.vat_relief_flag " +
		"FROM goods g " +

		"LEFT JOIN goods_group gg " +
		"ON g.company_cd = gg.company_cd " +
		"AND g.gds_goods_group = gg.goods_group " +

		"LEFT JOIN ( " +
			"SELECT * FROM goods_details gd " +
			"WHERE gd.company_cd = /*companyCd*/ " +
			"AND gd.office_cd = /*officeCd*/ " +
		") gd " +
		"ON g.company_cd = gd.company_cd " +
		"AND g.gds_goods_id = gd.gdd_goods_id " +

		"LEFT JOIN goods_tax gt " +
		"ON g.company_cd = gt.company_cd " +
		"AND g.gds_goods_tax_cd = gt.goods_tax_cd " +

		"LEFT JOIN sales_tax_kbn stk " +
		"ON g.company_cd = stk.company_cd " +
		"AND gd.office_cd = stk.office_cd " +
		"AND g.gds_sales_kbn = stk.sales_kbn " +

		"WHERE g.company_cd = /*companyCd*/ " +
		"AND g.gds_goods_id = /*goodsId*/ "
		)
	@Arguments({ "companyCd", "officeCd", "goodsId" })
	public GoodsDetailsDto selectByGoodsId(Integer companyCd, Integer officeCd, String goodsId);

	/**
	 * 商品リスト取得
	 * @param companyCd 			[必須] 会社コード
	 * @param officeCd 				[必須] オフィスコード
	 * @param schGoodsGroup			[任意]　商品グループID
	 * @param dispCntFrom			[任意]　オフセット
	 * @param dispCnt				[任意]　リミット
	 * @return 商品リスト 商品カナ昇順
	 */
	@Sql("SELECT * FROM " +
            "(SELECT * FROM ( " +
	             "SELECT g.company_cd, " +
		    			"g.gds_goods_id, " +
		    			"g.gds_goods_name, " +
		    			"g.gds_goods_group, " +
		    			"gg.goods_group_name as gds_goods_group_name, " +
		    			"gd.* " +
		    	   "FROM goods g " +
		    	  "INNER JOIN tenpo_group_mapping tgm " +
		    		 "ON g.company_cd = /*companyCd*/ " +
		    		"AND tgm.office_cd = /*officeCd*/ " +
		    		"AND g.tenpo_group_no = tgm.tenpo_group_no " +
		    	   "LEFT JOIN goods_details gd " +
		    		 "ON g.company_cd = gd.company_cd " +
		    		"AND g.gds_goods_id = gd.gdd_goods_id " +
		    		"AND tgm.office_cd = gd.office_cd ) g " +
              "WHERE gdd_timesale_active = true " +
                "AND gdd_timesale_ope_kbn = '1' " +
             "UNION ALL " +
             "SELECT * FROM ( " +
	             "SELECT g.company_cd, " +
			 			"g.gds_goods_id, " +
			 			"g.gds_goods_name, " +
			 			"g.gds_goods_group, " +
			 			"gg.goods_group_name as gds_goods_group_name, " +
			 			"gd.* " +
			 	   "FROM goods g " +
			 	  "INNER JOIN tenpo_group_mapping tgm " +
			 		 "ON g.company_cd = /*companyCd*/ " +
			 		"AND tgm.office_cd = /*officeCd*/ " +
			 		"AND g.tenpo_group_no = tgm.tenpo_group_no " +
			 	   "LEFT JOIN goods_details gd " +
			 		 "ON g.company_cd = gd.company_cd " +
			 		"AND g.gds_goods_id = gd.gdd_goods_id " +
			 		"AND tgm.office_cd = gd.office_cd ) g " +
              "WHERE gdd_timesale_active = true " +
                "AND gdd_timesale_ope_kbn = '2' " +
                "AND gdd_timesale_week_mon = /*mon*/ " +
                "AND gdd_timesale_week_tue = /*tue*/ " +
                "AND gdd_timesale_week_wed = /*wed*/ " +
                "AND gdd_timesale_week_thu = /*thu*/ " +
                "AND gdd_timesale_week_fri = /*fri*/ " +
                "AND gdd_timesale_week_sat = /*sat*/ " +
                "AND gdd_timesale_week_sun = /*sun*/ " +
             "UNION ALL " +
             "SELECT * FROM ( " +
	             "SELECT g.company_cd, " +
			 			"g.gds_goods_id, " +
			 			"g.gds_goods_name, " +
			 			"g.gds_goods_group, " +
			 			"gg.goods_group_name as gds_goods_group_name, " +
			 			"gd.* " +
			 	   "FROM goods g " +
			 	  "INNER JOIN tenpo_group_mapping tgm " +
			 		 "ON g.company_cd = /*companyCd*/ " +
			 		"AND tgm.office_cd = /*officeCd*/ " +
			 		"AND g.tenpo_group_no = tgm.tenpo_group_no " +
			 	   "LEFT JOIN goods_details gd " +
			 		 "ON g.company_cd = gd.company_cd " +
			 		"AND g.gds_goods_id = gd.gdd_goods_id " +
			 		"AND tgm.office_cd = gd.office_cd ) g " +
              "WHERE gdd_timesale_active = true " +
                "AND gdd_timesale_ope_kbn = '3' " +
                "AND to_char(gdd_timesale_ope_term_from, 'YYYYMMDD') <= to_char(/*targetDate*/::timestamp, 'YYYYMMDD') " +
                "AND to_char(/*targetDate*/::timestamp, 'YYYYMMDD') <= to_char(gdd_timesale_ope_term_to, 'YYYYMMDD') " +
            ")as a " +
        "WHERE current_date + gdd_timesale_time_from <= /*targetDate*/ " +
          "AND /*targetDate*/ <= CASE WHEN gdd_timesale_time_from < gdd_timesale_time_to " +
                                  "THEN current_date + gdd_timesale_time_to " +
                                  "ELSE current_date + gdd_timesale_time_to + '1 day' " +
                             "END")
	@Arguments({ "companyCd", "officeCd", "mon", "tue", "wed", "thu", "fri", "sat", "sun", "targetDate" })
	public List<GoodsDetailsDto> selectByTimeSales(
			Integer companyCd, Integer officeCd,
			Boolean mon, Boolean tue, Boolean wed, Boolean thu, Boolean fri, Boolean sat, Boolean sun,
			Timestamp targetDate);

	/**
	 * オフィスコードを条件に商品リスト取得
	 * @param companyCd 			[必須] 会社コード
	 * @param officeCd 				[必須] オフィスコード
	 * @param regUser				[必須] 登録ユーザ
	 * @return 商品明細リスト
	 */
	@Sql("SELECT gd.*, " +
                "/*officeCd*/ as office_cd, " +
                "/*regUser*/ as  reg_user, " +
                "current_timestamp as  reg_date, " +
                "/*regUser*/ as  upd_user, " +
                "current_timestamp as  upd_date " +
           "FROM ( " +
                "SELECT gd1.* " +
                  "FROM ( " +
                       "SELECT company_cd, gdd_goods_id, " +
                              "CASE WHEN gds_goods_price_flg = '0' THEN COALESCE(gdd_goods_price, 0) ELSE 0 END as gdd_goods_price, " +
                              "CASE WHEN gds_goods_price_flg = '0' THEN gdd_price_input_flg ELSE false END as gdd_price_input_flg, " +
                              "CASE WHEN gds_point_flg = '0' THEN gdd_point_kbn ELSE '0' END as gdd_point_kbn, " +
                              "CASE WHEN gds_point_flg = '0' THEN gdd_manual_point ELSE 0 END as gdd_manual_point, " +
                              "CASE WHEN gds_sale_flg = '0' THEN gdd_sale_active ELSE false END as gdd_sale_active, " +
                              "CASE WHEN gds_sale_flg = '0' THEN gdd_sale_price_kbn ELSE null END as gdd_sale_price_kbn, " +
                              "CASE WHEN gds_sale_flg = '0' THEN gdd_sale_price ELSE null END as gdd_sale_price, " +
                              "CASE WHEN gds_sale_flg = '0' THEN gdd_sale_percent ELSE null END as gdd_sale_percent, " +
                              "CASE WHEN gds_sale_flg = '0' THEN gdd_sale_term_from ELSE null END as gdd_sale_term_from, " +
                              "CASE WHEN gds_sale_flg = '0' THEN gdd_sale_term_to ELSE null END as gdd_sale_term_to, " +
                              "CASE WHEN gds_timesale_flg = '0' THEN gdd_timesale_active ELSE false END as gdd_timesale_active, " +
                              "CASE WHEN gds_timesale_flg = '0' THEN gdd_timesale_price_kbn ELSE null END as gdd_timesale_price_kbn, " +
                              "CASE WHEN gds_timesale_flg = '0' THEN gdd_timesale_price ELSE null END as gdd_timesale_price, " +
                              "CASE WHEN gds_timesale_flg = '0' THEN gdd_timesale_percent ELSE null END as gdd_timesale_percent, " +
                              "CASE WHEN gds_timesale_flg = '0' THEN gdd_timesale_time_from ELSE null END as gdd_timesale_time_from, " +
                              "CASE WHEN gds_timesale_flg = '0' THEN gdd_timesale_time_to ELSE null END as gdd_timesale_time_to, " +
                              "CASE WHEN gds_timesale_flg = '0' THEN gdd_timesale_ope_kbn ELSE null END as gdd_timesale_ope_kbn, " +
                              "CASE WHEN gds_timesale_flg = '0' THEN gdd_timesale_week_mon ELSE false END as gdd_timesale_week_mon, " +
                              "CASE WHEN gds_timesale_flg = '0' THEN gdd_timesale_week_tue ELSE false END as gdd_timesale_week_tue, " +
                              "CASE WHEN gds_timesale_flg = '0' THEN gdd_timesale_week_wed ELSE false END as gdd_timesale_week_wed, " +
                              "CASE WHEN gds_timesale_flg = '0' THEN gdd_timesale_week_thu ELSE false END as gdd_timesale_week_thu, " +
                              "CASE WHEN gds_timesale_flg = '0' THEN gdd_timesale_week_fri ELSE false END as gdd_timesale_week_fri, " +
                              "CASE WHEN gds_timesale_flg = '0' THEN gdd_timesale_week_sat ELSE false END as gdd_timesale_week_sat, " +
                              "CASE WHEN gds_timesale_flg = '0' THEN gdd_timesale_week_sun ELSE false END as gdd_timesale_week_sun, " +
                              "CASE WHEN gds_timesale_flg = '0' THEN gdd_timesale_ope_term_from ELSE null END as gdd_timesale_ope_term_from, " +
                              "CASE WHEN gds_timesale_flg = '0' THEN gdd_timesale_ope_term_to ELSE null END as gdd_timesale_ope_term_to " +
                              ",CASE WHEN total_time_flg = '0' THEN total_time_kbn ELSE false END as total_time_kbn " +
                              ",CASE WHEN gds_service_disp_flg = '0' THEN gdd_livemembers_exclude_shop ELSE false END as gdd_livemembers_exclude_shop " +	//全店商品登録時LiveMembers非表示店舗フラグ
                              ",CASE WHEN COUNT(1) OVER (PARTITION BY gdd_goods_id, working_hours) = (SELECT COUNT(1)-1 FROM office WHERE company_cd = /*companyCd*/) THEN working_hours ELSE null END as working_hours " +	//作業時間
                              ",CASE WHEN COUNT(1) OVER (PARTITION BY gdd_goods_id, gdd_last_reservation_time) = (SELECT COUNT(1)-1 FROM office WHERE company_cd = /*companyCd*/) THEN gdd_last_reservation_time ELSE null END as gdd_last_reservation_time " +	//最終予約時間
                              ",CASE WHEN COUNT(1) OVER (PARTITION BY gdd_goods_id, gdd_goods_cost) = (SELECT COUNT(1)-1 FROM office WHERE company_cd = /*companyCd*/) THEN COALESCE(gdd_goods_cost, 0) ELSE 0 END as gdd_goods_cost " +	//商品原価
                              ",CASE WHEN gds_supplier_flg = '0' THEN gdd_supplier_cd ELSE null END as gdd_supplier_cd " +	//仕入先コード
                         "FROM (SELECT gd.*, " +
                                      "g.gds_goods_price_flg, " +
                                      "g.gds_point_flg, " +
                                      "g.gds_sale_flg, " +
                                      "g.gds_timesale_flg " +
                                      ",g.total_time_flg " +
                                      ",g.gds_service_disp_flg " +
                                      ",g.gds_supplier_flg " +
                                 "FROM goods_details gd " +
                           "INNER JOIN ( SELECT g.* " +
                                          "FROM goods g " +
                                    "INNER JOIN tenpo_group_mapping tgm " +
                                            "ON g.company_cd = tgm.company_cd " +
                                           "AND g.tenpo_group_no = tgm.tenpo_group_no " +
                                           "AND tgm.company_cd = /*companyCd*/ " +
                                           "AND tgm.office_cd = /*officeCd*/ " +
                                      ") g " +
                                   "ON g.company_cd = gd.company_cd " +
                                  "AND g.gds_goods_id = gd.gdd_goods_id )gd " +
                       ") gd1 " +
             "LEFT JOIN ( " +
                       "SELECT company_cd, gdd_goods_id " +
                         "FROM goods_details " +
                        "WHERE  company_cd = /*companyCd*/ " +
                          "AND office_cd = /*officeCd*/ " +
                       ") gd2 " +
                    "ON gd1.company_cd = gd2.company_cd " +
                   "AND gd1.gdd_goods_id = gd2.gdd_goods_id " +
                 "WHERE gd2.gdd_goods_id is null " +
                ") gd " +
         "GROUP BY company_cd, gdd_goods_id, gdd_goods_price, gdd_price_input_flg, " +
                  "gdd_point_kbn, gdd_manual_point, " +
                  "gdd_sale_active, gdd_sale_price_kbn, gdd_sale_price, gdd_sale_percent, " +
                  "gdd_sale_term_from, gdd_sale_term_to, " +
                  "gdd_timesale_active, gdd_timesale_price_kbn, gdd_timesale_price, gdd_timesale_percent, " +
                  "gdd_timesale_time_from, gdd_timesale_time_to, " +
                  "gdd_timesale_ope_kbn, " +
                  "gdd_timesale_week_mon, gdd_timesale_week_tue, gdd_timesale_week_wed, gdd_timesale_week_thu, " +
                  "gdd_timesale_week_fri, gdd_timesale_week_sat, gdd_timesale_week_sun, " +
                  "gdd_timesale_ope_term_from, gdd_timesale_ope_term_to, total_time_kbn " +
                  ",gdd_livemembers_exclude_shop, working_hours, gdd_last_reservation_time, gdd_goods_cost, gdd_supplier_cd " +
         "ORDER BY gd.company_cd, gd.gdd_goods_id ")
	@Arguments({ "companyCd", "officeCd", "regUser" })
	public List<GoodsDetailsDto> selectAddGoodsDetails(Integer companyCd, Integer officeCd, String regUser);

	/**
	 * 会計時入力フラグリスト取得
	 * @author shimajiri;2010/10/21
	 * @param goodsIdList
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT gdd_goods_id, office_cd ,gdd_price_input_flg " +
			"FROM goods_details " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND gdd_goods_id = /*goodsIdList*/ " +
			"ORDER BY gdd_goods_id "
	)
	@Arguments({"goodsIdList","companyCd"})
	public List<GoodsDetailsDto> selectByComCdGoodsId(String goodsIdList,Integer companyCd);

	/**
	 * 店舗グループを条件に商品リスト取得
	 * @param companyCd 			[必須] 会社コード
	 * @param officeCd 				[必須] オフィスコード
	 * @param tenpoGroupNo			[必須] 店舗グループNO
	 * @return 商品明細リスト
	 */
	@Sql(
			"SELECT gd.* " +
              "FROM goods_details gd " +
        "INNER JOIN ( SELECT g.* " +
                       "FROM goods g " +
                 "INNER JOIN tenpo_group_mapping tgm " +
                         "ON g.company_cd = tgm.company_cd " +
                        "AND g.tenpo_group_no = tgm.tenpo_group_no " +
                        "AND tgm.company_cd = /*companyCd*/ " +
                        "AND tgm.office_cd = /*officeCd*/ " +
                        "AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
                   ") g " +
               "ON g.company_cd = gd.company_cd " +
              "AND g.gds_goods_id = gd.gdd_goods_id " +
              "AND gd.company_cd = /*companyCd*/ " +
              "AND gd.office_cd = /*officeCd*/ "
	)
	@Arguments({ "companyCd", "officeCd", "tenpoGroupNo" })
	public List<GoodsDetailsDto> selectListByTenpoGroupNo(Integer companyCd, Integer officeCd, Integer tenpoGroupNo);

	// 2010/10/14 hamada add
	/**
	 *  更新処理前用のDELETE文
	 */
	@Sql(
		" DELETE FROM goods_details" +
		" WHERE company_cd = /*companyCd*/" +
		" AND gdd_goods_id = /*goodsId*/")
	@Arguments({ "companyCd", "goodsId" })
	public int deleteBeforInsert(Integer companyCd, String goodsId);

	/**
	 * @param 商品明細DTO
	 * @return 件数
	 */
	public int insert(GoodsDetailsDto dto);

	/**
	 * @param 商品明細DTOリスト
	 * @return 件数
	 */
	public int insertList(List<GoodsDetailsDto> list);

	/**
	 * @param 商品明細DTO
	 * @return 件数
	 */
	public int update(GoodsDetailsDto dto);

	/**
	 * @param 商品明細DTOリスト
	 * @return 件数
	 */
	public int updateList(List<GoodsDetailsDto> list);

	/**
	 * 仕入先コードを消す
	 * @param companyCd
	 * @param supplierCd
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_details " +
			"SET " +
				"gdd_supplier_cd = null, " +
				"upd_user = /*haUserId*/, " +
				"upd_date = current_timestamp " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND gdd_supplier_cd = /*supplierCd*/ ")
	@Arguments({ "companyCd", "supplierCd", "haUserId" })
	public int updateSupplierCdNull(Integer companyCd, Integer supplierCd, String haUserId);

	/**
	 * 同一商品IDを設定する
	 * @param companyCd
	 * @param gddGoodsId
	 * @param officeCd
	 * @param gddSameGoodsWorkId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_details " +
			"SET " +
				"gdd_same_goods_work_id = /*gddSameGoodsWorkId*/ " +
			"WHERE " +
				"company_cd			= /*companyCd*/ " +
				"AND gdd_goods_id	= /*gddGoodsId*/ " +
				"AND office_cd		= /*officeCd*/ "
	)
	@Arguments({ "companyCd", "gddGoodsId", "officeCd", "gddSameGoodsWorkId" })
	public int updateSameGoodsWorkId(Integer companyCd, String gddGoodsId, Integer officeCd, String gddSameGoodsWorkId);

	/**
	 * @param 商品明細DTO
	 * @return
	 */
	public int delete(GoodsDetailsDto dto);

	/**
	 * @param 商品明細DTOリスト
	 * @return
	 */
	public int deleteList(List<GoodsDetailsDto> list);

	/**
	 * セール設定有りのレコード数取得
	 * @param companyCd 			[必須] 会社コード
	 * @param goodsId 				[必須] 商品ID
	 * @return セール設定有りのレコード数
	 */
	@Sql(
		"select count(1) from goods_details where company_cd = /*companyCd*/ and gdd_goods_id = /*goodsId*/ and gdd_sale_active = true"
	)
	@Arguments({ "companyCd", "goodsId" })
	public int selectSaleActiveCnt(Integer companyCd, String goodsId);

	/**
	 * タイムセール設定有りのレコード数取得
	 * @param companyCd 			[必須] 会社コード
	 * @param goodsId 				[必須] 商品ID
	 * @return タイムセール設定有りのレコード数
	 */
	@Sql(
		"select count(1) from goods_details where company_cd = /*companyCd*/ and gdd_goods_id = /*goodsId*/ and gdd_timesale_active = true"
	)
	@Arguments({ "companyCd", "goodsId" })
	public int selectTimesaleActiveCnt(Integer companyCd, String goodsId);

// ################################################## エクスポート処理に関するクエリ ここから ##################################################
	/**
	 * 店舗グループNOを条件に取得（エクスポート用データ）
	 * @param companyCd		会社コード
	 * @param gddGoodsId	商品コード
	 * @param tenpoGroupNo	店舗グループNO
	 * @return 商品明細DTO（配列）
	 */
	@Sql(
		"SELECT " +
			"count(1) " +
		"FROM " +
			"goods g " +
		"LEFT JOIN  " +
			"goods_details gd " +
		"ON " +
			"g.company_cd = gd.company_cd " +
		"AND " +
			"g.gds_goods_id = gd.gdd_goods_id " +
		"LEFT JOIN " +
			"goods_group gg " +
		"ON " +
			"g.company_cd =  gg.company_cd " +
		"AND " +
			"g.gds_goods_group = gg.goods_group " +
		"LEFT JOIN  " +
			"office o " +
		"ON " +
			"gd.office_cd =  o.office_cd " +
		"WHERE " +
			"g.company_cd = /*companyCd*/ " +
			"/*IF tenpoGroupNo != null*/AND g.tenpo_group_no = /*tenpoGroupNo*//*END*/ "
			)
	@Arguments( {"companyCd", "tenpoGroupNo"})
	public int selectByTenpoGroupNoExportCnt(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * 店舗グループNOを条件に取得（エクスポート用データ）
	 * @param companyCd		会社コード
	 * @param gddGoodsId	商品コード
	 * @param tenpoGroupNo	店舗グループNO
	 * @return 商品明細DTO（配列）
	 */
	@Sql(
		"SELECT " +
			"g.company_cd, " +
			"gd.office_cd, " +
			"o.of_name, " +
			"g.gds_goods_id, " +
			"g.tenpo_group_no, " +
			"g.gds_goods_group, " +
			"gg.goods_group_name as gds_goods_group_name, " +
			"g.gds_goods_name, " +
			"g.gds_goods_name_kana, " +
			"CASE  " +
				"WHEN gds_goods_price_flg = '1' " +
				"THEN (SELECT gdd_goods_price FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 ) " +
				"ELSE gd.gdd_goods_price END gdd_goods_price, " +
			"gds_point_flg, " +
			"gd.gdd_price_input_flg, " +
			"g.gds_goods_price_flg, " +
			"(SELECT tenpo_group_name FROM tenpo_group WHERE tenpo_group_no = g.tenpo_group_no ) AS tenpo_group_name, " +
			"(SELECT tenpo_group_kbn FROM tenpo_group WHERE tenpo_group_no = g.tenpo_group_no ) AS tenpo_group_kbn, " +
			"g.gds_sales_kbn, " +

			"(SELECT gdd_point_kbn FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 ) AS gddPointKbn, " +
			"(SELECT gdd_manual_point FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 ) AS gddManualPoint, " +
			"get_item_name('0240000004'/* HmConst.HCD_GOODSPOINT_KBN*/, (SELECT gdd_point_kbn FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 )) AS gddPointKbnName, " +

			"(SELECT psm_point_active " +
					   "FROM pos_system_manage psm " +
				 "INNER JOIN tenpo_group_mapping tgm " +
						 "ON psm.company_cd = tgm.company_cd " +
						"AND psm.office_cd = tgm.office_cd " +
					  "WHERE psm.company_cd = g.company_cd " +
						"AND tgm.tenpo_group_no = g.tenpo_group_no " +
						"AND psm.psm_point_active = true " +
						"AND psm.psm_point_target = '2' LIMIT 1) AS pointSystemGoods, " +
			"g.gds_public_goods_cd, " +
			"g.gds_goods_tax_cd, " +
			"gt.goods_tax_name, " +
			"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			", COALESCE(gd.gdd_goods_cost, 0) AS gdd_goods_cost " +
		"FROM " +
			"goods g " +
		"LEFT JOIN  " +
			"goods_details gd " +
		"ON " +
			"g.company_cd = gd.company_cd " +
		"AND " +
			"g.gds_goods_id = gd.gdd_goods_id " +
		"LEFT JOIN  " +
			"goods_group gg " +
		"ON " +
			"g.company_cd =  gg.company_cd " +
		"AND " +
			"g.gds_goods_group = gg.goods_group " +
		"LEFT JOIN  " +
			"office o " +
		"ON " +
			"gd.office_cd =  o.office_cd " +
		"LEFT JOIN  " +
			"goods_tax gt " +
		"ON " +
			"g.gds_goods_tax_cd =  gt.goods_tax_cd " +
		"WHERE " +
			"g.company_cd = /*companyCd*/ " +
			"/*IF tenpoGroupNo != null*/AND g.tenpo_group_no = /*tenpoGroupNo*//*END*/ " +
//		"/*IF sortType==null*/ORDER BY g.gds_goods_name_kana ASC, g.gds_goods_name ASC, g.gds_goods_id ASC/*END*/ " +
		"/*IF sortType==null*/ORDER BY o.of_sort_no ASC, gd.office_cd ASC, gg.dsp_order ASC, g.gds_public_goods_cd ASC, g.gds_goods_id ASC /*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSID_ASC*/ORDER BY g.gds_public_goods_cd ASC, g.gds_goods_id ASC, g.gds_goods_name_kana ASC, g.gds_goods_name ASC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSID_DESC*/ORDER BY g.gds_public_goods_cd DESC, g.gds_goods_id DESC, g.gds_goods_name_kana ASC, g.gds_goods_name ASC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_ASC*/ORDER BY g.gds_goods_name_kana ASC, g.gds_goods_name ASC, g.gds_public_goods_cd ASC, g.gds_goods_id ASC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_DESC*/ORDER BY g.gds_goods_name_kana DESC, g.gds_goods_name ASC, g.gds_public_goods_cd ASC, g.gds_goods_id ASC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSPRICE_ASC*/ORDER BY gd.gdd_goods_price ASC, g.gds_goods_name_kana ASC, g.gds_goods_name ASC, g.gds_public_goods_cd ASC, g.gds_goods_id ASC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSPRICE_DESC*/ORDER BY gd.gdd_goods_price DESC, g.gds_goods_name_kana ASC, g.gds_goods_name ASC, g.gds_public_goods_cd ASC, g.gds_goods_id ASC/*END*/ " +
		"/*IF dispCntFrom > -1 && dispCnt > -1*/OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*//*END*/ "
			)
	@Arguments( {"companyCd", "tenpoGroupNo", "sortType", "dispCntFrom", "dispCnt" })
	public List<GoodsDetailsDto> selectByTenpoGroupNoExport(Integer companyCd, Integer tenpoGroupNo, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 店舗グループNOを条件に取得
	 * @param companyCd		会社コード
	 * @param gddGoodsId	商品コード
	 * @param tenpoGroupNo	店舗グループNO
	 * @return 商品明細DTO（配列）
	 */
	@Sql(
		"SELECT " +
			"g.company_cd, " +
			"gd.office_cd, " +
			"o.of_name, " +
			"g.gds_goods_id, " +
			"g.tenpo_group_no, " +
			"g.gds_goods_group, " +
			"gg.goods_group_name as gds_goods_group_name, " +
			"g.gds_goods_name, " +
			"g.gds_goods_name_kana, " +
			"g.gds_public_goods_cd, " +
			"gd.gdd_goods_price, " +
			"g.gds_goods_tax_cd, " +
			"(SELECT tenpo_group_name FROM tenpo_group WHERE tenpo_group_no = g.tenpo_group_no ) AS tenpoGroupName " +
			", gd.gdd_goods_cost " +
			", g.gds_sales_kbn " +
			", CASE WHEN (g.gds_service_disp_flg ='0' AND g.gds_service_disp_kbn = true) OR (g.gds_service_disp_flg = '1' AND gd.gdd_livemembers_exclude_shop = true) THEN '1' ELSE '2' END AS livemembers_disp_kbn "+
		"FROM " +
			"goods g " +
		"LEFT JOIN " +
			"goods_details gd " +
		"ON " +
			"g.company_cd = gd.company_cd " +
		"AND " +
			"g.gds_goods_id = gd.gdd_goods_id " +
		"LEFT JOIN " +
			"goods_group gg " +
		"ON " +
			"g.company_cd =  gg.company_cd " +
		"AND " +
			"g.gds_goods_group = gg.goods_group " +
		"LEFT JOIN " +
			"office o " +
		"ON " +
			"gd.office_cd =  o.office_cd " +
		"WHERE " +
			"g.company_cd = /*companyCd*/ " +
		"AND " +
			"g.tenpo_group_no = /*tenpoGroupNo*/ " +
		"ORDER BY " +
			"o.of_sort_no, gd.office_cd, gg.dsp_order, g.gds_goods_id "
			)
	@Arguments( {"companyCd", "tenpoGroupNo"})
	public List<GoodsDetailsDto> selectByTenpoGroupNoExp(Integer companyCd, Integer tenpoGroupNo);

// ################################################## エクスポート処理に関するクエリ ここまで ##################################################

	/**
	 * 新商品金額で更新
	 * @param companyCd
	 * @param supplierCd
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_details gd " +
			"SET " +
				"gdd_goods_price = coalesce(ggpn.goods_price_new, gd.gdd_goods_price), " +
				"gdd_goods_cost = coalesce(ggpn.goods_cost_new, gd.gdd_goods_cost), " +
				"upd_user = /*haUserId*/, " +
				"upd_date = current_timestamp, " +
				"sync_kbn = 'X' " +
			"FROM ( " +
				// 一括
				"SELECT gd.company_cd, gd.gdd_goods_id, gd.office_cd, gd.gdd_price_input_flg, " +
					"gd.gdd_goods_price, ggpn.goods_price_new, ggpn.office_cd AS ggpn_office_cd, ggpn.goods_cost_new " +
				"FROM goods_details gd " +

				"INNER JOIN goods_goods_price_new ggpn " +
				"ON gd.company_cd = ggpn.company_cd " +
				"AND ggpn.office_cd = 0 " +
				"AND gd.gdd_goods_id = ggpn.goods_id " +
				"AND (ggpn.goods_price_new IS NOT NULL OR goods_cost_new IS NOT NULL) " +

				"WHERE gd.company_cd = /*companyCd*/ " +
				"AND gd.gdd_price_input_flg = false " +

				// 店舗ごと
				"UNION ALL " +
				"SELECT gd.company_cd, gd.gdd_goods_id, gd.office_cd, gd.gdd_price_input_flg, " +
					"gd.gdd_goods_price, ggpn.goods_price_new, ggpn.office_cd AS ggpn_office_cd, ggpn.goods_cost_new " +
				"FROM goods_details gd " +

				"INNER JOIN goods_goods_price_new ggpn " +
				"ON gd.company_cd = ggpn.company_cd " +
				"AND gd.office_cd = ggpn.office_cd " +
				"AND gd.gdd_goods_id = ggpn.goods_id " +
				"AND (ggpn.goods_price_new IS NOT NULL OR goods_cost_new IS NOT NULL) " +

				"WHERE gd.company_cd = /*companyCd*/ " +
				"AND gd.gdd_price_input_flg = false " +

				"ORDER BY company_cd, gdd_goods_id, office_cd " +
			") ggpn " +
			"WHERE gd.company_cd = ggpn.company_cd " +
			"AND gd.gdd_goods_id = ggpn.gdd_goods_id " +
			"AND gd.office_cd = ggpn.office_cd "
		)
				@Arguments({ "companyCd", "haUserId" })
	public int updateGoodsPriceNew(Integer companyCd, String haUserId);

	/**
	 * List取得
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
			"SELECT gd.office_cd, gd.gdd_goods_price, gd.gdd_price_input_flg " +
			"FROM " +
				"goods_details gd " +
			"INNER JOIN " +
				"office o " +
			"ON " +
				"o.office_cd = gd.office_cd " +
			"WHERE " +
				"gd.company_cd = /*companyCd*/  " +
				"AND gd.gdd_goods_id = /*goodsId*/ " +
			"and EXISTS 	( " +
				"SELECT 1 FROM process_details pd " +
					"WHERE " +
					"pd.company_cd = gd.company_cd " +
					"AND pd.office_cd = gd.office_cd " +
					"AND  pd.prc_goods_id = gd.gdd_goods_id " +
				" )" +
			"ORDER BY " +
				"o.of_sort_no, o.office_cd"
	)
	@Arguments({ "companyCd", "goodsId" })
	public List<GoodsDetailsDto> getOfficeAndPriceList(Integer companyCd, String goodsId);

	/**
	 * 店舗Gr取得
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
	"SELECT g.tenpo_group_no " +
	"FROM goods g " +
		"LEFT JOIN goods_details gd " +
			"ON g.company_cd = gd.company_cd " +
			"AND g.gds_goods_id = gd.gdd_goods_id " +
	"WHERE " +
		"g.company_cd = /*companyCd*/ " +
		"AND g.gds_goods_id = /*goodsId*/ "
	)
	@Arguments({ "companyCd", "goodsId" })
	public int getTenpoGrByGoodsId(Integer companyCd, String goodsId);

	/**
	 * 店舗グループNOを条件に取り扱い対象外の商品を取得
	 * @param tenpoGroupNoList	店舗グループNOリスト
	 * @return 商品明細DTO（配列）
	 */
	@Sql(
			"SELECT " +
			"    DISTINCT g.gds_goods_id " +
			"FROM " +
			"    tenpo_group_mapping tgm " +
			"    INNER JOIN " +
			"        goods g " +
			"    ON  g.company_cd = tgm.company_cd " +
			"    LEFT JOIN " +
			"        goods_details gd " +
			"    ON  tgm.company_cd = gd.company_cd " +
			"    AND tgm.office_cd = gd.office_cd " +
			"    AND g.gds_goods_id = gd.gdd_goods_id " +
			"WHERE " +
			"    g.company_cd = /*companyCd*/ " +
			"AND tgm.tenpo_group_no IN /*tenpoGroupNoList*/(1) " +
			"AND gd.gdd_goods_id IS NULL " +
			"ORDER BY " +
			"    gds_goods_id "
			)
	@Arguments( {"companyCd", "tenpoGroupNoList"})
	public List<GoodsDetailsDto> selectForGoodsExcludeShop(Integer companyCd, ArrayList<Integer> tenpoGroupNoList);

	/**
	 * 引数の商品リストの中で金額が「会計時に入力」の商品件数を返す
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsIdList
	 * @return
	 */
	@Sql(
		"select count(1) from goods_details " +
		"where " +
		"company_cd = /*companyCd*/ and office_cd = /*officeCd*/ " +
		"and gdd_goods_id in /*goodsIdList*/('a') " +
		"and gdd_price_input_flg = true"
			)
	@Arguments( {"companyCd", "officeCd", "goodsIdList"})
	public int selectCountPriceInputFlg(Integer companyCd, Integer officeCd, List<String> goodsIdList);

	/**
	 * 主キーのレコード存在チェック
	 * @author kakuta
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 商品ID
	 * @return true:存在する、false:存在しない
	 */
	@Sql(
		"SELECT COUNT(1) > 0 " +
		"FROM goods_details " +
		"WHERE company_cd = /*companyCd*/327 " +
		"AND office_cd = /*officeCd*/496 " +
		"AND gdd_goods_id = /*goodsId*/'0-0-7825'"
			)
	@Arguments( {"companyCd", "officeCd", "goodsId"})
	public boolean isPKey(Integer companyCd, Integer officeCd, String goodsId);


	/**
	 * 店舗リスト以外のレコードを削除する。
	 * @author kakuta
	 *
	 * @param 会社コード
	 * @param 店舗コードリスト
	 * @param 商品ID
	 */
	@Sql(
		"DELETE FROM goods_details " +
		"WHERE company_cd = /*companyCd*/327 " +
		"AND office_cd NOT IN /*officeCdList*/(496) " +
		"AND gdd_goods_id = /*goodsId*/'0-0-7825'"
			)
	@Arguments({ "companyCd", "officeCdList", "goodsId" })
	public void deleteByNotOfficeCdList(Integer companyCd, List<Integer> officeCdList, String goodsId);

	/**
	 * 店舗グループNOと商品IDを条件にトータル時間算出区分取得
	 * @param 会社コード
	 * @param 商品ID
	 * @param tenpoGroupNo	店舗グループNO
	 * @return 商品明細DTO（配列）
	 */
	@Sql(
		"SELECT DISTINCT " +
			"o.company_cd, " +
			"o.office_cd, " +
			"o.of_name, " +
			"COALESCE(o.of_s_name, o.of_name) AS of_name_disp " +
			", gd.total_time_kbn " +
		"FROM " +
			"tenpo_group_mapping tgm " +
		"INNER JOIN " +
			"office o " +
		"ON " +
			"tgm.office_cd = o.office_cd " +
		"LEFT JOIN goods_details gd " +
		"ON " +
			"gd.company_cd = o.company_cd " +
			"AND gd.office_cd = o.office_cd " +
		"WHERE " +
			"o.company_cd = /*companyCd*/ " +
			"AND tenpo_group_no = /*tenpoGroupNo*/ " +
			"AND gd.gdd_goods_id = /*goodsId*/ " +
		"ORDER BY " +
			"o.office_cd "
			)
	@Arguments( {"companyCd","tenpoGroupNo", "goodsId"})
	public List<GoodsDetailsDto> selectByTotalTimeKbn(Integer companyCd, Integer tenpoGroupNo, String goodsId);

	/**
	 * キーを条件に仕入先名付きで取得
	 * @param companyCd
	 * @param gddGoodsId
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"gdd.*, " +
				"sup.supplier_name AS gdd_supplier_name " +
			"FROM " +
				"goods_details gdd " +
			"LEFT JOIN " +
				"supplier sup " +
			"ON " +
				"gdd.company_cd = sup.company_cd " +
				"AND gdd.gdd_supplier_cd = sup.supplier_cd " +
			"WHERE " +
				"gdd.company_cd = /*companyCd*/ " +
				"AND gdd.gdd_goods_id = /*gddGoodsId*/ " +
				"AND gdd.office_cd = /*officeCd*/ " )
	@Arguments( { "companyCd", "gddGoodsId", "officeCd"})
	public GoodsDetailsDto selectSupplierNameById(Integer companyCd, String gddGoodsId, Integer officeCd);

}