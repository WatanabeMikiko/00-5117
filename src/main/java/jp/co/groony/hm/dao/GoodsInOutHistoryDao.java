/**
 * 商品入出庫変更履歴テーブル
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.GoodsInOutHistoryDto;

/**
 * 商品入出庫変更履歴DAO
 * @author kubotaa
 *
 */
@S2Dao(bean=GoodsInOutHistoryDto.class)
public interface GoodsInOutHistoryDao {

	public GoodsInOutHistoryDto[] selectAll();

	public int insert(GoodsInOutHistoryDto goodsInOutHistory);
//	public int insert(GoodsInOutDto goodsInOutDto);

	public int update(GoodsInOutHistoryDto goodsInOutHistory);

	public int delete(GoodsInOutHistoryDto goodsInOutHistory);

	/**
	 * 商品入出庫変更履歴情報のデータ取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"CASE WHEN (gh.goods_sales_kbn='3' ) THEN " +
					"CASE WHEN (gwd.gwd_goods_cost IS NULL OR gwd.gwd_goods_cost=0) THEN COALESCE(gds.gdd_goods_cost,0) "+
					"ELSE COALESCE(gwd.gwd_goods_cost,0) " +
					"END " +
				"ELSE " +
					"CASE WHEN (gh.goods_sales_kbn='2') THEN COALESCE(gds.gdd_goods_cost, 0) "+
					"ELSE COALESCE(gds.gdd_goods_price, 0) " +
					"END " +
				"END AS gdd_goods_price, " +
				"gh.goods_in_out_cnt * (" +
					"CASE WHEN gh.goods_sales_kbn='3' THEN " +
						"CASE WHEN (gwd.gwd_goods_cost IS NULL OR gwd.gwd_goods_cost=0) THEN COALESCE(gds.gdd_goods_cost,0) "+
						"ELSE COALESCE(gwd.gwd_goods_cost,0) " +
						"END " +
					"ELSE " +
						"CASE WHEN gh.goods_sales_kbn='2' THEN COALESCE(gds.gdd_goods_cost, 0) "+
						"ELSE COALESCE(gds.gdd_goods_price, 0) " +
						"END " +
					"END) AS goods_price, " +
				"CASE WHEN (gh.public_goods_cd is null OR gh.public_goods_cd = '') AND gh.goods_sales_kbn != '3' THEN " +
					"CASE WHEN (g.gds_public_goods_cd IS NOT NULL AND g.gds_public_goods_cd != '') THEN "+
						"CASE WHEN (gh.goods_in_out_ope=21 OR gh.goods_in_out_ope=12) THEN g.gds_public_goods_cd " +
						"ELSE gh.public_goods_cd " +
						"END "+
					"ELSE gh.public_goods_cd " +
					"END " +
				"ELSE gh.public_goods_cd " +
				"END AS public_goods_cd, " +
				"gio.goods_out_sales_cnt AS goods_out_cnt, " +
				"CASE WHEN (gh.public_goods_cd is null OR gh.public_goods_cd = '' ) THEN " +
					"CASE WHEN gh.goods_sales_kbn = '3' AND gw.gw_public_goods_cd IS NOT NULL AND gw.gw_public_goods_cd != '' THEN gw.gw_public_goods_cd " +
					"ELSE " +
						"CASE WHEN (g.gds_public_goods_cd IS NOT NULL AND g.gds_public_goods_cd != '') THEN g.gds_public_goods_cd "+
						"ELSE gh.goods_id " +
						"END " +
					"END " +
				"ELSE gh.public_goods_cd " +
				"END AS product_code , " +
				"CASE " +
					"WHEN gh.goods_in_out_ope = 23 AND EXISTS (SELECT o.of_name FROM office o WHERE gh.to_shop_name=o.office_cd::text LIMIT 1) THEN " +
						"(SELECT o.of_name FROM office o WHERE gh.to_shop_name=o.office_cd::text LIMIT 1) " +
					"WHEN gh.goods_in_out_ope = 13 AND EXISTS (SELECT o.of_name FROM office o WHERE gh.to_shop_name=o.office_cd::text LIMIT 1) THEN " +
						"(SELECT of_name o FROM office o WHERE gh.to_shop_name=o.office_cd::text LIMIT 1) " +
					"ELSE  " +
						"(SELECT o.of_name FROM office o WHERE o.office_cd=gh.office_cd LIMIT 1) " +
					"END as shop, " +
				"CASE WHEN EXISTS(SELECT of_name FROM office WHERE gh.to_shop_name=office_cd::text LIMIT 1) THEN " +
					"(SELECT of_name FROM office WHERE gh.to_shop_name=office_cd::text LIMIT 1) " +
				"ELSE gh.to_shop_name " +
				"END as to_shop_name, " +
				"CASE WHEN EXISTS(SELECT of_name FROM office WHERE gh.from_shop_name=office_cd::text LIMIT 1) THEN " +
					"(SELECT of_name FROM office WHERE gh.from_shop_name=office_cd::text LIMIT 1) " +
				"ELSE gh.from_shop_name " +
				"END as from_shop_name, " +
				"sup.supplier_name, " +

				"gh.company_cd, " +
				"gh.office_cd, " +
				"gh.term_id, " +
				"gh.goods_in_out_no, " +
				"gh.goods_in_out_kbn, " +
				"gh.goods_id, " +
				"gh.goods_name, " +
				"gh.goods_group, " +
				"gh.goods_group_name, " +
				"gh.goods_sales_kbn , " +
				"gh.goods_in_out_ope , " +
				"gh.goods_in_out_date, " +
				"gh.goods_in_out_cnt, " +
				"gh.reg_user, " +
				"gh.reg_date, " +
				"gh.upd_user, " +
				"gh.upd_date, " +
				"gh.from_shop_name, " +
				"gh.to_shop_name, " +
				"gh.public_goods_cd, " +
				"gh.supplier_cd, " +
				"gioc.gioc_order_goods_cost AS order_goods_cost, " +
				"CASE "+
					"WHEN gioc.gioc_in_goods_cost != 0 THEN gioc.gioc_in_goods_cost " +
					"WHEN gioc.gioc_out_goods_cost != 0  THEN gioc.gioc_out_goods_cost " +
					"ELSE null " +
				"END AS total_order_goods_cost " +
			"FROM goods_in_out_history AS gh  " +

			"LEFT JOIN goods AS g " +
			"ON gh.company_cd = g.company_cd " +
			"AND gh.goods_id = g.gds_goods_id "+

			"LEFT JOIN  goods_details gds " +
			"ON gds.company_cd = g.company_cd " +
			"AND gds.office_cd = gh.office_cd " +
			"AND gds.gdd_goods_id = g.gds_goods_id "+

			"LEFT JOIN goods_work AS gw " +
			"ON gw.company_cd = gh.company_cd " +
			"AND gw.gw_goods_work_id = gh.goods_id " +

			"LEFT JOIN goods_work_details AS gwd "+
			"ON gwd.company_cd = gh.company_cd " +
			"AND gwd.office_cd = gh.office_cd " +
			"AND gwd.gwd_goods_work_id = gh.goods_id " +

			"LEFT JOIN (" +
				"SELECT DISTINCT company_cd,office_cd,goods_id,goods_sales_kbn,goods_out_sales_cnt "+
				"FROM goods_in_out_input_temp" +
			") gio " +
			"ON gio.company_cd = gh.company_cd " +
			"AND gio.office_cd = gh.office_cd " +
			"AND gio.goods_id = gh.goods_id " +
			"AND gio.goods_sales_kbn = gh.goods_sales_kbn " +

			"LEFT JOIN supplier sup " +
			"ON gh.company_cd = sup.company_cd " +
			"AND gh.supplier_cd = sup.supplier_cd " +

			"LEFT JOIN ( " +
			"SELECT " +
				"company_cd, office_cd, term_id, goods_in_out_no, MAX(goods_cost) AS gioc_order_goods_cost " +
				",SUM(goods_in_cnt * goods_cost) AS gioc_in_goods_cost " +
				",SUM(goods_out_cnt * goods_cost) AS gioc_out_goods_cost " +
			"FROM goods_in_out_cost " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"GROUP BY company_cd, office_cd, term_id, goods_in_out_no " +
			" ) gioc " +
			"ON gh.company_cd = gioc.company_cd " +
			"AND gh.office_cd = gioc.office_cd " +
			"AND gh.term_id = gioc.term_id " +
			"AND gh.goods_in_out_no = gioc.goods_in_out_no " +

			"WHERE gh.company_cd = /*companyCd*/ " +
			"/*IF goodsSalesAndReturnCategory == null*/AND gh.goods_in_out_ope not in (12,21) /*END*/ " +
			"/*IF shopName == null  && officeCd != 0*/AND (gh.office_cd = /*officeCd*/ OR gh.from_shop_name = /*strOfficeCd*/ OR gh.to_shop_name = /*strOfficeCd*/) /*END*/ "+
			"/*IF isSameShop != null && officeCd != 0*/AND (gh.office_cd = /*officeCd*/ OR (gh.office_cd = /*officeCd*/ AND (gh.from_shop_name = /*strOfficeCd*/ OR gh.to_shop_name = /*strOfficeCd*/ ))) /*END*/"+
			"/*IF shopName != null && isSameShop == null */ AND ( gh.office_cd::text in  /*shopName*/('123') /*IF officeCd != 0*/AND ((gh.from_shop_name = /*strOfficeCd*/ OR gh.to_shop_name = /*strOfficeCd*/ )) " +
			"OR gh.office_cd =  /*officeCd*/ /*END*/ AND ((gh.from_shop_name in /*shopName*/('123') OR gh.to_shop_name in /*shopName*/('123') ))) /*END*/ " +
			"/*IF goodsSalesKbn != null*/AND gh.goods_sales_kbn = /*goodsSalesKbn*/ /*END*/ " +
			"/*IF schGoodsNameMulti != null*/AND (gh.goods_name IN /*schGoodsNameMulti*/('1'))  " +
			"-- ELSE /*IF schGoodsName != null*/AND (gh.goods_name LIKE '%' || /*schGoodsName*/ || '%') /*END*/ " +
			"/*END*/ " +
			"/*IF workStartTime != null */AND date_trunc('minute', gh.goods_in_out_date) >=/*workStartTime*/ /*END*/ "+
			"/*IF workEndTime != null */AND date_trunc('minute', gh.goods_in_out_date) <=/*workEndTime*/ /*END*/ "+
			"/*IF productId != null*/AND ( gw.gw_public_goods_cd LIKE '%' || /*productId*/ || '%' OR g.gds_public_goods_cd LIKE '%' || /*productId*/ || '%'"+
			" OR gh.public_goods_cd LIKE '%' || /*productId*/ || '%') /*END*/"+
			"/*IF workCategory != null && workCategory.length > 0 */AND gh.goods_in_out_ope IN /*workCategory*/('1') /*END*/"+
			"/*IF supplierCd != null*/AND sup.supplier_cd = /*supplierCd*/ /*END*/ " +
			"AND NOT (gh.goods_sales_kbn = '3' AND gh.goods_in_out_ope = 21)" +

			"/*IF salesFlg != null */"+
			"UNION " +
			"SELECT " +
				"CASE WHEN (gin.goods_sales_kbn='3' ) THEN " +
					"CASE WHEN (gwd1.gwd_goods_cost IS NULL OR gwd1.gwd_goods_cost=0) THEN COALESCE(gds1.gdd_goods_cost,0) "+
					"ELSE COALESCE(gwd1.gwd_goods_cost,0) " +
					"END " +
				"ELSE " +
					"CASE WHEN (gin.goods_sales_kbn='2')THEN COALESCE(gds1.gdd_goods_cost, 0) "+
					"ELSE COALESCE(gds1.gdd_goods_price, 0) " +
					"END " +
				"END AS gdd_goods_price, "+
				"((CASE WHEN gin.goods_in_cnt IS NULL OR gin.goods_in_cnt = 0 THEN gin.goods_out_cnt ELSE goods_in_cnt END) * (" +
					"CASE WHEN (gin.goods_sales_kbn='3' ) THEN " +
						"CASE WHEN (gwd1.gwd_goods_cost IS NULL OR gwd1.gwd_goods_cost=0) THEN COALESCE(gds1.gdd_goods_cost,0) "+
						"ELSE COALESCE(gwd1.gwd_goods_cost,0) " +
						"END " +
					"ELSE " +
						"CASE WHEN (gin.goods_sales_kbn='2') THEN COALESCE(gds1.gdd_goods_cost, 0) "+
						"ELSE COALESCE(gds1.gdd_goods_price, 0) " +
						"END " +
					"END)) AS goods_price, " +
				"CASE WHEN gin.goods_sales_kbn = '3' THEN gw1.gw_public_goods_cd " +
				"ELSE g1.gds_public_goods_cd " +
				"END AS public_goods_cd," +
			" gin.goods_out_cnt AS goods_out_cnt, " +
			"(CASE WHEN (gin.goods_id IS NULL OR gin.goods_id = '') THEN " +
				"CASE WHEN gin.goods_sales_kbn = '3' THEN  gw1.gw_public_goods_cd " +
				"ELSE g1.gds_public_goods_cd " +
				"END " +
			"ELSE gin.goods_id " +
			"END) AS product_code , " +
			"(SELECT o.of_name FROM office o WHERE o.office_cd=gin.office_cd LIMIT 1)  AS shop, " +
			"NULL AS to_shop_name," +
			"NULL AS from_shop_name, " +
			"sup.supplier_name, " +

			"gin.company_cd AS company_cd, " +
			"gin.office_cd AS office_cd, " +
			"gin.term_id AS  term_id, " +
			"gin.goods_in_out_no AS goods_in_out_no, " +
			"gin.goods_in_out_kbn, " +
			"gin.goods_id, " +
			"gin.goods_name, " +
			"gin.goods_group, " +
			"gin.goods_group_name, " +
			"gin.goods_sales_kbn , " +
			"gin.goods_in_out_ope , " +
			"gin.goods_in_out_date, " +
			"CASE WHEN gin.goods_in_cnt IS NULL OR gin.goods_in_cnt=0 THEN gin.goods_out_cnt " +
			"ELSE goods_in_cnt END AS goods_in_out_count, " +
			"gin.reg_user, " +
			"gin.reg_date, " +
			"gin.upd_user, " +
			"gin.upd_date, " +
			"null as from_shop_name, " +
			"null as to_shop_name, " +
			"null as public_goods_cd, " +
			"gin.supplier_cd, " +
			"gioc.gioc_order_goods_cost AS order_goods_cost, "+
			"CASE "+
				"WHEN gioc.gioc_in_goods_cost != 0 THEN gioc.gioc_in_goods_cost " +
				"WHEN gioc.gioc_out_goods_cost != 0  THEN gioc.gioc_out_goods_cost " +
				"ELSE null " +
			"END AS total_order_goods_cost " +
			"FROM goods_in_out AS gin " +

			"LEFT OUTER JOIN goods AS g1 " +
			"ON gin.company_cd = g1.company_cd " +
			"AND gin.goods_id = g1.gds_goods_id " +

			"LEFT OUTER JOIN goods_work AS gw1 " +
			"ON gw1.company_cd = gin.company_cd " +
			"AND gw1.gw_goods_work_id = gin.goods_id " +

			"LEFT JOIN goods_work_details AS gwd1 " +
			"ON gwd1.company_cd = gin.company_cd " +
			"AND gwd1.office_cd = gin.office_cd " +
			"AND gwd1.gwd_goods_work_id = gin.goods_id " +

			"LEFT JOIN (SELECT gdd_goods_price,gdd_goods_cost, gdd_goods_id,company_cd,office_cd FROM goods_details ) AS gds1 " +
			"ON gds1.company_cd=gin.company_cd " +
			"AND gds1.office_cd=gin.office_cd " +
			"AND gds1.gdd_goods_id = gin.goods_id  " +

			"LEFT JOIN supplier sup " +
			"ON gin.company_cd = sup.company_cd " +
			"AND gin.supplier_cd = sup.supplier_cd " +

			"LEFT JOIN ( " +
				"SELECT " +
					"company_cd, office_cd, term_id, goods_in_out_no, MAX(goods_cost) AS gioc_order_goods_cost " +
					",SUM(goods_in_cnt * goods_cost) AS gioc_in_goods_cost " +
					",SUM(goods_out_cnt * goods_cost) AS gioc_out_goods_cost " +
				"FROM goods_in_out_cost " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
				"GROUP BY company_cd, office_cd, term_id, goods_in_out_no " +
			" ) gioc " +
			"ON gin.company_cd = gioc.company_cd " +
			"AND gin.office_cd = gioc.office_cd " +
			"AND gin.term_id = gioc.term_id " +
			"AND gin.goods_in_out_no = gioc.goods_in_out_no " +

			"WHERE gin.company_cd = /*companyCd*/ " +
			"/*IF officeCd != 0*/ AND gin.office_cd=/*officeCd*/ /*END*/ " +
			"/*IF goodsSalesAndReturnCategory != null && goodsSalesAndReturnCategory.length>0 */ AND gin.goods_in_out_ope in /*goodsSalesAndReturnCategory*/('1')/*END*/ "+
			"/*IF shopName != null*/ AND gin.office_cd::text in /*shopName*/('123') /*END*/ "+
			"/*IF goodsSalesKbn != null*/AND gin.goods_sales_kbn = /*goodsSalesKbn*/ /*END*/ " +
			"/*IF schGoodsNameMulti != null*/AND (gin.goods_name IN /*schGoodsNameMulti*/('1'))  " +
			"-- ELSE /*IF schGoodsName != null*/AND (gin.goods_name LIKE '%' || /*schGoodsName*/ || '%') /*END*/ " +
			"/*END*/ " +
			"/*IF workStartTime != null */AND date_trunc('minute', gin.reg_date) >=/*workStartTime*/ /*END*/"+
			"/*IF workEndTime != null */AND date_trunc('minute', gin.reg_date) <=/*workEndTime*/ /*END*/ "+

			"/*IF productId != null*/AND ( gw1.gw_public_goods_cd LIKE '%' || /*productId*/ || '%' OR g1.gds_public_goods_cd LIKE '%' || /*productId*/ || '%'"+
			" OR gin.goods_id LIKE '%' || /*productId*/ || '%') /*END*/" +
			"/*END*/" +
			"/*IF supplierCd != null*/AND sup.supplier_cd = /*supplierCd*/ /*END*/ " +

		"ORDER BY " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSID_ASC*/ product_code ASC /*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSID_DESC*/ product_code DESC /*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_ASC*/ goods_name ASC /*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_DESC*/ goods_name DESC /*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODS_PRICE_ASC*/ goods_price ASC /*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODS_PRICE_DESC*/ goods_price DESC /*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODS_RATE_ASC*/ gdd_goods_price ASC /*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODS_RATE_DESC*/ gdd_goods_price DESC /*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODS_QUANTITY_ASC*/ goods_in_out_cnt ASC /*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODS_QUANTITY_DESC*/ goods_in_out_cnt DESC /*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_ASC*/ goods_in_out_date ASC /*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_DESC*/ goods_in_out_date DESC /*END*/ " +
		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "companyCd", "officeCd", "goodsSalesKbn", "schGoodsName", "dispCntFrom", "dispCnt" ,"productId",
		"workStartTime","workEndTime","shopName","workCategory","sortType","salesFlg","goodsSalesAndReturnCategory","strOfficeCd","isSameShop","supplierCd","schGoodsNameMulti"})
	public List<GoodsInOutHistoryDto> selectItemsByOfficeCd(Integer companyCd, Integer officeCd, String goodsSalesKbn,
			String schGoodsName, int dispCntFrom, int dispCnt,String productId,Timestamp workStartTime,
			Timestamp workEndTime,String[] shopName,Integer[] workCategory,String sortType,String salesFlg,
			Integer[] goodsSalesAndReturnCategory,String strOfficeCd,String isSameShop,Integer supplierCd, String[] schGoodsNameMulti);

	/**
	 * テーブルのカラム情報を取得
	 * @return
	 */
	@Sql("SELECT " +
			"psat.relname	as TABLE_NAME, " +
			"pa.attname		as COLUMN_NAME, " +
			"pd.description	as COLUMN_COMMENT " +
		"FROM " +
			"pg_stat_all_tables	psat " +
			",pg_description	pd " +
			",pg_attribute		pa " +
		"WHERE " +
			"psat.schemaname=(select schemaname from pg_stat_user_tables where relname = 'goods_in_out_history') " +
			"AND psat.relname='goods_in_out_input_temp' " +
			"AND psat.relid=pd.objoid " +
			"AND pd.objsubid<>0 " +
			"AND pd.objoid=pa.attrelid " +
			"AND pd.objsubid=pa.attnum " +
		"ORDER BY " +
			"pd.objsubid "
		)
	public List<Map<String, String>> getColumnInfo();

}
