/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsStocktakingDetailsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 商品棚卸明細DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=GoodsStocktakingDetailsDto.class)
public interface GoodsStocktakingDetailsDao {

	/**
	 * @return
	 */
	public GoodsStocktakingDetailsDto[] selectAll();

	/**
	 * @param goodsStocktakingDetailsDto
	 * @return
	 */
	public int update(GoodsStocktakingDetailsDto goodsStocktakingDetailsDto);

	/**
	 * @param goodsStocktakingDetailsDto
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_stocktaking_details " +
			"SET " +
				"goods_in_cnt			= /*goodsInCnt*/, " +
				"goods_out_sales_cnt	= /*goodsOutSalesCnt*/, " +
				"goods_out_disposal_cnt	= /*goodsOutDisposalCnt*/, " +
				"goods_out_move_cnt		= /*goodsOutMoveCnt*/, " +
				"goods_in_move_cnt		= /*goodsInMoveCnt*/ " +
			"WHERE " +
				"company_cd					= /*companyCd*/ " +
				"AND office_cd				= /*officeCd*/ " +
				"AND goods_stocktaking_no	= /*goodsStocktakingNo*/ " +
				"AND goods_sales_kbn		= /*goodsSalesKbn*/ " +
				"AND goods_id				= /*goodsId*/"
	)
	@Arguments({ "companyCd", "officeCd", "goodsStocktakingNo", "goodsId", "goodsSalesKbn", "goodsInCnt", "goodsOutSalesCnt", "goodsOutDisposalCnt", "goodsOutMoveCnt", "goodsInMoveCnt" })
	public int updateAddData(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo, String goodsId, String goodsSalesKbn, Integer goodsInCnt, Integer goodsOutSalesCnt, Integer goodsOutDisposalCnt, Integer goodsOutMoveCnt, Integer goodsInMoveCnt);

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param goodsStocktakingNo
	 * @param goodsId
	 * @param goodsSalesKbn
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "goods_stocktaking_no", "goods_id", "goods_sales_kbn" })
	public GoodsStocktakingDetailsDto selectById(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo, String goodsId, String goodsSalesKbn);

	/**
	 * 棚卸NOから件数取得
	 * @param companyCd
	 * @param officeCd
	 * @param goodsStocktakingNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"goods_stocktaking_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND goods_stocktaking_no = /*goodsStocktakingNo*/ " +
				"/*IF goodsSalesKbn != null*/AND goods_sales_kbn = /*goodsSalesKbn*/ /*END*/ ")
	@Arguments({ "companyCd", "officeCd", "goodsStocktakingNo", "goodsSalesKbn" })
	public int selectCntByGoodsStocktakingNo(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo, String goodsSalesKbn);

	/**
	 * 棚卸NOから取得
	 * @param companyCd
	 * @param officeCd
	 * @param goodsStocktakingNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"gsd.* " +
				",g.gds_public_goods_cd " +
			"FROM " +
				"goods_stocktaking_details gsd " +

			"LEFT JOIN (" +
			"SELECT company_cd, gds_goods_id, gds_public_goods_cd " +
			"FROM goods " +
			"WHERE company_cd = /*companyCd*/ " +
			"UNION " +
			"SELECT company_cd, gw_goods_work_id, gw_public_goods_cd " +
			"FROM goods_work " +
			"WHERE company_cd = /*companyCd*/ " +
			") g " +
			"ON g.company_cd = gsd.company_cd " +
			"AND g.gds_goods_id = gsd.goods_id " +

			"WHERE " +
				"gsd.company_cd = /*companyCd*/ " +
				"AND gsd.office_cd = /*officeCd*/ " +
				"AND gsd.goods_stocktaking_no = /*goodsStocktakingNo*/ " +
				"/*IF goodsSalesKbn != null*/AND gsd.goods_sales_kbn = /*goodsSalesKbn*/ /*END*/ " +
			"ORDER BY " +
				"(g.gds_public_goods_cd IS NULL OR g.gds_public_goods_cd = '') ASC, " +
				"COALESCE(g.gds_public_goods_cd, '') ASC, " +
				"gsd.goods_sales_kbn ASC, " +
				"gsd.goods_group ASC, " +
				"gsd.goods_id ASC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ ")
	@Arguments({ "companyCd", "officeCd", "goodsStocktakingNo", "goodsSalesKbn", "dispCntFrom", "dispCnt" })
	public List<GoodsStocktakingDetailsDto> selectByGoodsStocktakingNo(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo, String goodsSalesKbn, int dispCntFrom, int dispCnt);

	/**
	 * 棚卸明細作成するSELECT
	 */
	public static final String MAKE_DETAILS_LIST_SELECT =
		"SELECT " +
			"/*companyCd*/ AS company_cd, " +
			"/*officeCd*/ AS office_cd, " +
			"/*goodsStocktakingNo*/ AS goods_stocktaking_no, " +
			"CASE WHEN goods.goods_id IS NOT NULL " +
				"THEN goods.goods_id " +
				"ELSE gsdgio.goods_id " +
			"END AS goods_id, " +
			"CASE WHEN goods.goods_id IS NOT NULL " +
				"THEN goods.goods_sales_kbn " +
				"ELSE gsdgio.goods_sales_kbn " +
			"END AS goods_sales_kbn, " +
			"CASE WHEN goods.goods_id IS NOT NULL " +
				"THEN goods.goods_name " +
				"ELSE gsdgio.goods_name " +
			"END AS goods_name, " +
			"CASE WHEN goods.goods_id IS NOT NULL " +
				"THEN goods.goods_group " +
				"ELSE gsdgio.goods_group " +
			"END AS goods_group, " +
			"CASE WHEN goods.goods_id IS NOT NULL " +
				"THEN goods.goods_group_name " +
				"ELSE gsdgio.goods_group_name " +
			"END AS goods_group_name, " +
			"CASE WHEN goods.goods_id IS NOT NULL " +
				"THEN COALESCE(gsdgio.goods_stock_calc_cnt,0) " +
				"ELSE 0 " +
			"END AS goods_stock_cnt, " +
			"CASE WHEN goods.goods_id IS NOT NULL " +
				"THEN false " +
				"ELSE true " +
			"END AS goods_stock_cnt_input_flg, " +
			"COALESCE(gsdgio.goods_stock_calc_cnt,0) AS goods_stock_calc_cnt, " +
			"CASE WHEN goods.goods_id IS NOT NULL " +
				"THEN false " +
				"ELSE true " +
			"END AS goods_delete_flg, " +
			"/*haUserId*/ AS reg_user, " +
			"current_timestamp AS reg_date, " +
			"/*haUserId*/ AS upd_user, " +
			"current_timestamp AS upd_date " +
		"FROM ( " +
			"SELECT " +
				"gandgw.goods_id, " +
				"gandgw.goods_sales_kbn, " +
				"gandgw.goods_name, " +
				"gandgw.goods_group, " +
				"gandgw.goods_group_name " +
			"FROM ( " +
				"SELECT " +
					"g.gds_goods_id AS goods_id, " +
					"g.gds_sales_kbn AS goods_sales_kbn, " +
					"g.gds_goods_name AS goods_name, " +
					"g.tenpo_group_no, " +
					"gg.goods_group, " +
					"gg.goods_group_name " +
				"FROM " +
					"goods g " +
				"LEFT JOIN " +
					"goods_group gg " +
				"ON " +
					"gg.company_cd = /*companyCd*/ " +
					"AND g.gds_goods_group = gg.goods_group " +
					"AND g.tenpo_group_no = gg.tenpo_group_no " +
				"WHERE " +
					"g.company_cd = /*companyCd*/ " +
					"AND g.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +
					"AND g.reg_date <= /*goodsStocktakingDate*/ " +
				"UNION ALL " +
				"SELECT " +
					"gw.gw_goods_work_id AS goods_id, " +
					"gw.gw_sales_kbn AS goods_sales_kbn, " +
					"gw.gw_goods_work_name AS goods_name, " +
					"gw.tenpo_group_no, " +
					"ggw.goods_group_work AS goods_group, " +
					"ggw.goods_group_work_name AS goods_group_name " +
				"FROM " +
					"goods_work gw " +
				"LEFT JOIN " +
					"goods_group_work ggw " +
				"ON " +
					"ggw.company_cd = /*companyCd*/ " +
					"AND gw.gw_goods_group_work = ggw.goods_group_work " +
					"AND gw.tenpo_group_no = ggw.tenpo_group_no " +
				"WHERE " +
					"gw.company_cd = /*companyCd*/ " +
					"AND gw.reg_date <= /*goodsStocktakingDate*/ " +
			") gandgw " +
			"/*IF officeCd != 0*/INNER JOIN /*END*/ " +
				"/*IF officeCd != 0*/tenpo_group_mapping tgm /*END*/ " +
			"/*IF officeCd != 0*/ON /*END*/ " +
				"/*IF officeCd != 0*/tgm.company_cd = /*companyCd*/ /*END*/ " +
				"/*IF officeCd != 0*/AND tgm.office_cd = /*officeCd*/ /*END*/ " +
				"/*IF officeCd != 0*/AND gandgw.tenpo_group_no = tgm.tenpo_group_no /*END*/ " +
		") goods " +
		"FULL JOIN ( " +
			"SELECT " +
				"CASE WHEN gio.goods_id IS NOT NULL " +
					"THEN gio.goods_id " +
					"ELSE gsd.goods_id " +
				"END AS goods_id, " +
				"CASE WHEN gio.goods_id IS NOT NULL " +
					"THEN gio.goods_sales_kbn " +
					"ELSE gsd.goods_sales_kbn " +
				"END AS goods_sales_kbn, " +
				"COALESCE(gsd.goods_stock_cnt,0) + COALESCE(gio.goods_stock_cnt,0) AS goods_stock_calc_cnt, " +
				"CASE WHEN gio.goods_id IS NOT NULL " +
					"THEN giol.goods_name " +
					"ELSE gsd.goods_name " +
				"END AS goods_name, " +
				"CASE WHEN gio.goods_id IS NOT NULL " +
					"THEN giol.goods_group " +
					"ELSE gsd.goods_group " +
				"END AS goods_group, " +
				"CASE WHEN gio.goods_id IS NOT NULL " +
					"THEN giol.goods_group_name " +
					"ELSE gsd.goods_group_name " +
				"END AS goods_group_name " +
			"FROM ( " +
				"SELECT " +
					"goods_id, " +
					"goods_sales_kbn, " +
					"goods_stock_cnt, " +
					"goods_name, " +
					"goods_group, " +
					"goods_group_name " +
				"FROM " +
					"goods_stocktaking_details " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND goods_stocktaking_no = ( " +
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
					"AND NOT goods_delete_flg " +
			") gsd " +
			"FULL JOIN ( " +
				"SELECT " +
					"goods_id, " +
					"goods_sales_kbn, " +
					"COALESCE(SUM(goods_in_cnt),0) - COALESCE(SUM(goods_out_cnt),0) AS goods_stock_cnt " +
				"FROM " +
					"goods_in_out " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"/*IF officeCd != 0*/AND office_cd = /*officeCd*/ /*END*/ " +
					"AND goods_in_out_date <= /*goodsStocktakingDate*/ " +
					"AND goods_stocktaking_no IS NULL " +
				"GROUP BY " +
					"goods_id, " +
					"goods_sales_kbn " +
			") gio " +
			"ON " +
				"gsd.goods_id = gio.goods_id " +
				"AND gsd.goods_sales_kbn = gio.goods_sales_kbn " +
			"LEFT JOIN ( " +
				"SELECT DISTINCT " +
					"gio1.goods_id, " +
					"gio1.goods_sales_kbn, " +
					"gio1.goods_name, " +
					"gio1.goods_group, " +
					"gio1.goods_group_name " +
				"FROM " +
					"goods_in_out gio1 " +
				"INNER JOIN ( " +
					"SELECT " +
						"goods_id, " +
						"goods_sales_kbn, " +
						"MAX(goods_in_out_date) AS goods_in_out_date " +
					"FROM " +
						"goods_in_out " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"/*IF officeCd != 0*/AND office_cd = /*officeCd*/ /*END*/ " +
						"AND goods_in_out_date <= /*goodsStocktakingDate*/ " +
					"GROUP BY " +
						"goods_id, " +
						"goods_sales_kbn " +
				") giolast " +
				"ON " +
					"gio1.goods_id = giolast.goods_id " +
					"AND gio1.goods_sales_kbn = giolast.goods_sales_kbn " +
					"AND gio1.goods_in_out_date = giolast.goods_in_out_date " +
				"WHERE " +
					"gio1.company_cd = /*companyCd*/ " +
					"/*IF officeCd != 0*/AND gio1.office_cd = /*officeCd*/ /*END*/ " +
			") giol " +
			"ON " +
				"gio.goods_id = giol.goods_id " +
				"AND gio.goods_sales_kbn = giol.goods_sales_kbn " +
		") gsdgio " +
		"ON " +
			"goods.goods_id = gsdgio.goods_id " +
			"AND goods.goods_sales_kbn = gsdgio.goods_sales_kbn ";

	/**
	 * 商品棚卸明細データ作成した場合のリスト取得
	 * @param companyCd
	 * @param officeCd
	 * @param goodsStocktakingNo
	 * @param haUserId
	 * @param goodsStocktakingDate
	 * @return
	 */
	@Sql(MAKE_DETAILS_LIST_SELECT)
	@Arguments({ "companyCd", "officeCd", "goodsStocktakingNo", "haUserId", "goodsStocktakingDate" })
	public List<GoodsStocktakingDetailsDto> selectMakeDetailsList(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo, String haUserId, Timestamp goodsStocktakingDate);

	/**
	 * @param goodsStocktakingDetailsDto
	 * @return
	 */
	public int insert(GoodsStocktakingDetailsDto goodsStocktakingDetailsDto);

	/**
	 * 商品棚卸明細データ作成
	 * @param companyCd
	 * @param officeCd
	 * @param goodsStocktakingNo
	 * @param haUserId
	 * @return
	 */
	@Sql(	"INSERT INTO goods_stocktaking_details (" +
				"company_cd, " +
				"office_cd, " +
				"goods_stocktaking_no, " +
				"goods_id, " +
				"goods_sales_kbn, " +
				"goods_name, " +
				"goods_group, " +
				"goods_group_name, " +
				"goods_stock_cnt, " +
				"goods_stock_cnt_input_flg, " +
				"goods_stock_calc_cnt, " +
				"goods_delete_flg, " +
				"reg_user, " +
				"reg_date, " +
				"upd_user, " +
				"upd_date" +
			") " +
			MAKE_DETAILS_LIST_SELECT
			)
	@Arguments({ "companyCd", "officeCd", "goodsStocktakingNo", "haUserId", "goodsStocktakingDate" })
	public int insertMakeDetailsList(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo, String haUserId, Timestamp goodsStocktakingDate);

	/**
	 * 商品棚卸明細データ追加（在庫管理改修時の追加情報項目）
	 * @param companyCd
	 * @param officeCd
	 * @param goodsStocktakingNo
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_stocktaking_details " +
			"SET " +
				"prev_goods_stock_cnt	= /*prevGoodsStockCnt*/, " +
				"delta_goods_stock_cnt	= /*deltaGoodsStockCnt*/, " +
				"goods_stock_money		= /*goodsStockMoney*/, " +
				"goods_stock_cost		= /*goodsStockCost*/, " +
				"goods_price			= /*goodsPrice*/, " +
				"goods_cost				= /*goodsCost*/, " +
				"upd_user				= /*userId*/, " +
				"upd_date				= CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd				= /*officeCd*/ " +
				"AND goods_id				= /*goodsId*/ " +
				"AND goods_sales_kbn		= /*goodsSalesKbn*/ " +
				"AND goods_stocktaking_no	= /*goodsStocktakingNo*/ " +
				"AND goods_delete_flg 		= FALSE")
	@Arguments({ "companyCd", "officeCd", "goodsId", "goodsSalesKbn", "goodsStocktakingNo", "prevGoodsStockCnt", "deltaGoodsStockCnt", 
		"goodsStockMoney", "goodsStockCost", "goodsPrice", "goodsCost", "userId" })
	public int updateGoodsAddInfo(
			Integer companyCd, Integer officeCd, String goodsId, String goodsSalesKbn, Integer goodsStocktakingNo, 
			Integer prevGoodsStockCnt, Integer deltaGoodsStockCnt, Integer goodsStockMoney, Integer goodsStockCost, Integer goodsPrice, Integer goodsCost, String userId);

	/**
	 * 在庫金額、在庫原価の取得
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param goodsSalesKbn
	 * @param goodsStocktakingNo
	 * @param goodsStocktakingDate
	 */
	@Sql(	"SELECT " +
				"  /*companyCd*/  AS company_cd " +												/* 会社コード */
				", /*officeCd*/   AS office_cd " +												/* 店舗コード */
				", /*goodsStocktakingNo*/   AS goodsStocktakingNo " +							/* 棚卸NO */
				", goods.goods_id "			+													/* 商品ＩＤ */
				", goods.goods_sales_kbn "	+													/* 商品区分 */
				", SUM((COALESCE(gsd.goods_stock_cnt,0) + COALESCE(gio.goods_in_cnt,0) - COALESCE(gio.goods_out_cnt,0)) * COALESCE(goods.goods_price,0)) " +
				"											AS goods_stock_money "			+	/* 在庫金額 */
				", SUM((COALESCE(gsd.goods_stock_cnt,0) + COALESCE(gio.goods_in_cnt,0) - COALESCE(gio.goods_out_cnt,0)) * COALESCE(goods.goods_cost,0)) " +
				"											AS goods_stock_cost "			+	/* 在庫原価 */
				", COALESCE(goods.goods_price,0)  AS goods_price " +	/* 商品売価 */
				", COALESCE(goods.goods_cost,0)   AS goods_cost " +		/* 商品原価 */
			"FROM " +
			"( " +
				/* （１）自会社取扱い商品（店販）リスト */
				"SELECT " +
					// 商品情報
					"  g.company_cd				AS company_cd "			+								/* 会社コード */
					", gd.office_cd				AS office_cd "			+								/* オフィスコード */
					", g.gds_goods_id			AS goods_id "			+								/* 商品ＩＤ */
					", g.gds_sales_kbn			AS goods_sales_kbn "	+								/* 商品区分 */
					", g.tenpo_group_no			AS tenpo_group_no "		+								/* 店舗グループ */
					", gd.gdd_goods_price       AS goods_price "		+								/* 商品金額 */
					", gd.gdd_goods_cost        AS goods_cost "		+									/* 商品原価 */
				"FROM " +
					"goods g " +
				"LEFT JOIN " +																// 商品（店販用）テーブルを基準とする
					"goods_group gg " +
				"ON " +
					"    g.company_cd			= gg.company_cd "		+				// 会社コードで絞込み
					"AND g.gds_goods_group		= gg.goods_group "		+				// 商品グループ名を付与するために指定
					"AND g.tenpo_group_no		= gg.tenpo_group_no "	+				// 〃
				"LEFT JOIN " +																// 商品明細テーブルを結合する
					"goods_details gd " +
				"ON ( " +
					"g.company_cd   = gd.company_cd " +
				"AND " +
					"g.gds_goods_id = gd.gdd_goods_id " +
				") " +
				"WHERE " +
					"g.company_cd			= /*companyCd*/ "							+	// 会社コードで絞込み
					"AND g.gds_sales_kbn	= '" + HmConst.GOODS_SALES_KBN_SELL + "' "	+	// 商品区分で絞込み（商品区分「技術」もあるので絞り込む必要あり）
				"UNION ALL " +
				/* （２）自会社取扱い商品（業務）リスト */
				"SELECT " +
					// 商品情報
					"  gw.company_cd			AS company_cd "			+							/* 会社コード */
					", gwd.office_cd			AS office_cd "			+							/* オフィスコード */
					", gw.gw_goods_work_id		AS goods_id "			+							/* 商品ＩＤ */
					", gw.gw_sales_kbn			AS goods_sales_kbn "	+							/* 商品区分 */
					", gw.tenpo_group_no		AS tenpo_group_no "		+							/* 店舗グループ */
					", 0						AS goods_price "		+							/* 商品金額 */
					", gwd.gwd_goods_cost		AS goods_cost "			+							/* 商品原価 */
				"FROM " +
					"goods_work gw " +
				"LEFT JOIN " +																// 商品（業務用）テーブルを基準とする
					"goods_group_work ggw " +
				"ON " +
					"    gw.company_cd			= ggw.company_cd "			+			// 会社コードで絞込み
					"AND gw.gw_goods_group_work	= ggw.goods_group_work "	+			// 商品グループ名を付与するために指定
					"AND gw.tenpo_group_no		= ggw.tenpo_group_no "		+			// 〃
				"LEFT JOIN " +																// 商品明細テーブルを結合する
					"goods_work_details gwd " +
				"ON ( " +
					"gw.company_cd       = gwd.company_cd " +
				"AND " +
					"gw.gw_goods_work_id = gwd.gwd_goods_work_id " +
				") " +
				"WHERE " +
					"gw.company_cd			= /*companyCd*/ " +								// 会社コードで絞込み
			") goods " +
			/* （３）自店舗管理商品の絞込み */
			"/*IF officeCd != 0*/INNER JOIN /*END*/" +													// 店舗グループマッピング（店舗グループと店舗の関連定義）にない商品は排除される
				"/*IF officeCd != 0*/tenpo_group_mapping tgm /*END*/" +
				"/*IF officeCd != 0*/ON /*END*/" +
					"/*IF officeCd != 0*/goods.company_cd			= tgm.company_cd      /*END*/"	+	// 会社コードで絞込み
					"/*IF officeCd != 0*/AND goods.office_cd		= tgm.office_cd       /*END*/"	+	// 店舗コードで絞込み（店舗コードが未指定の場合[全店指定]は絞込みなしを追加 2014.03.07 kubota）
					"/*IF officeCd != 0*/AND goods.tenpo_group_no	= tgm.tenpo_group_no /*END*/"	+	// 店舗グループで絞込み
			/* （４）棚卸情報の追加 */
			"LEFT JOIN " +
			"( " +
				// 在庫情報
				"SELECT " +
					"/*IF officeCd != 0*/goods_stocktaking_no, /*END*/" +
					"/*IF officeCd == 0*/0 AS goods_stocktaking_no, /*END*/" +
					"company_cd, " +
					"office_cd, " +
					"goods_id, " +
					"goods_sales_kbn, " +
					"SUM(goods_stock_cnt) AS goods_stock_cnt " +											// 全店選択時の棚卸時総在庫数を求める
				"FROM " +
					"goods_stocktaking_details " +
				"WHERE " +
					"goods_stocktaking_no IN " +
					"( " +
						"SELECT " +
							"T1.goods_stocktaking_no " +
						"FROM " +
							"goods_stocktaking AS T1 " +
							"INNER JOIN " +
							"( " +
								"SELECT " +
									"office_cd AS F1, MAX(goods_stocktaking_date) AS F2 " +
								"FROM " +
									"goods_stocktaking " +
								"WHERE " +
									"company_cd							= /*companyCd*/ " +
									"/*IF officeCd != 0*/AND office_cd	= /*officeCd*/ /*END*/ " +
									"AND goods_stocktaking_status_kbn	= '" + HmConst.GOODS_STOCKTAKING_STATUS_KBN_END + "' " +
								"GROUP BY " +
									"office_cd " +
							") AS Q1 " +
								"ON " +
									"Q1.F1=T1.office_cd " +
									"AND Q1.F2=T1.goods_stocktaking_date " +
					") " +
				"GROUP BY /*IF officeCd != 0*/goods_stocktaking_no, /*END*/company_cd, office_cd, goods_id, goods_sales_kbn " +
			") gsd " +
			"ON " +
				"    goods.company_cd		= gsd.company_cd "		+
				"AND goods.office_cd 		= gsd.office_cd "		+
				"AND goods.goods_id			= gsd.goods_id "		+
				"AND goods.goods_sales_kbn	= gsd.goods_sales_kbn "	+
			/* （５）入出庫数（未棚卸）の追加 */
			"LEFT JOIN " +
			"( " +
				"SELECT " +
					// 入出庫情報
					"goods_id, "										+																/* (4)商品ＩＤ */
					"goods_sales_kbn, "									+																/* (5)商品区分 */
					"office_cd, "										+																/* オフィスコード */
					"COALESCE(SUM(goods_in_cnt),0)	AS goods_in_cnt, "	+																/* (10)入庫総数 */
					"COALESCE(SUM(goods_out_cnt),0)	AS goods_out_cnt "	+	/* (19)移動出庫数(商品区分),	Code:24 */
				"FROM " +
					"goods_in_out " +
				"WHERE " +
					"company_cd		= /*companyCd*/ "																+	// 会社コードで絞込み
					"/*IF officeCd != 0*/AND office_cd	= /*officeCd*/ /*END*/"										+	// 店舗コードで絞込み
					"AND goods_stocktaking_no IS NULL "																+	// 棚卸管理番号なしで絞込み
					"AND goods_in_out_date <= /*goodsStocktakingDate*/ " +
				"GROUP BY " +
					"goods_id, "		+
					"goods_sales_kbn, "		+
					"office_cd "	+
			") gio " +
			"ON " +
				"goods.goods_id				= gio.goods_id " 		+
				"AND goods.goods_sales_kbn	= gio.goods_sales_kbn " 		+
				"AND goods.office_cd		= gio.office_cd "	+
			"WHERE " + 
				"goods.company_cd = /*companyCd*/ " + 
			"/*IF officeCd != 0*/AND " + 
				"goods.office_cd = /*officeCd*/ /*END*/ " + 
			"AND " + 
				"goods.goods_id = /*goodsId*/ " + 
			"AND " + 
				"goods.goods_sales_kbn = /*goodsSalesKbn*/ " + 
			"GROUP BY " +
				"goods.goods_id, "			+													/* 商品ＩＤ */
				"goods.goods_sales_kbn, "			+											/* 商品区分 */
				"goods.goods_price, "			+												/* 商品売価 */
				"goods.goods_cost "																/* 商品原価 */
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "goodsSalesKbn", "goodsStocktakingNo", "goodsStocktakingDate" })
	public GoodsStocktakingDetailsDto selectGoodsStockMoneyAndCost(
			Integer companyCd, Integer officeCd, String goodsId, String goodsSalesKbn, Integer goodsStocktakingNo, Timestamp goodsStocktakingDate);

	/**
	 * 商品削除済みをキャンセルする（商品削除扱いにしない）
	 * @param companyCd
	 * @param officeCd
	 * @param goodsStocktakingNo
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_stocktaking_details " +
			"SET " +
				"goods_stock_cnt = goods_stock_calc_cnt, " +
				"goods_stock_cnt_input_flg = false, " +
				"goods_delete_flg = false " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND goods_stocktaking_no = /*goodsStocktakingNo*/ " +
				"AND goods_delete_flg ")
	@Arguments({ "companyCd", "officeCd", "goodsStocktakingNo" })
	public int updateGoodsDeleteCancel(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo);

	/**
	 * @param goodsStocktakingDetailsDto
	 * @return
	 */
	public int delete(GoodsStocktakingDetailsDto goodsStocktakingDetailsDto);

	/**
	 * 承認の設定
	 * @param companyCd
	 * @param officeCd
	 * @param goodsStocktakingNo
	 * @param reqUserId
	 * @param authUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_stocktaking_details " +
			"SET " +
				"req_user		= /*reqUserId*/, " +
				"req_date		= CURRENT_TIMESTAMP, " +
				"auth_user		= /*authUserId*/, " +
				"auth_date		= null, " +
				"upd_protect	= true " +
			"WHERE " +
				"company_cd					= /*companyCd*/ " +
				"AND office_cd				= /*officeCd*/ " +
				"AND goods_stocktaking_no	= /*goodsStocktakingNo*/ ")
	@Arguments({ "companyCd", "officeCd", "goodsStocktakingNo", "reqUserId", "authUserId"})
	public Integer updateSetAuthMode(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo, String reqUserId, String authUserId);

	/**
	 * 承認の解除
	 * @param companyCd
	 * @param officeCd
	 * @param goodsStocktakingNo
	 * @param authUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_stocktaking_details " +
			"SET " +
				"req_user		= null, " +
				"req_date		= null, " +
				"auth_user		= null, " +
				"auth_date		= null, " +
				"upd_protect	= false " +
			"WHERE " +
				"company_cd		= /*companyCd*/ " +
				"AND office_cd	= /*officeCd*/ " +
				"AND goods_stocktaking_no	= /*goodsStocktakingNo*/ " +
				"AND req_user	= /*reqUserId*/ ")
	@Arguments({ "companyCd", "officeCd", "goodsStocktakingNo", "reqUserId"})
	public Integer updateUnsetAuthMode(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo, String reqUserId);

	/**
	 * 承認の確認
	 * @param companyCd
	 * @param officeCd
	 * @param goodsStocktakingNo
	 * @param reqUserId
	 * @param authUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_stocktaking_details " +
			"SET " +
				"auth_date		= CURRENT_TIMESTAMP, " +
				"upd_protect	= false " +
			"WHERE " +
				"company_cd		= /*companyCd*/ " +
				"AND office_cd	= /*officeCd*/ " +
				"AND goods_stocktaking_no	= /*goodsStocktakingNo*/ " +
				"AND auth_user	= /*authUserId*/ ")
	@Arguments({ "companyCd", "officeCd", "goodsStocktakingNo", "authUserId"})
	public Integer updateConfAuthMode(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo, String authUserId);

	@Sql(
		"SELECT " +
			"company_cd, " +
			"/*IF officeCd != 0*/office_cd, /*END*/ " +
			"goods_id, " +
			"goods_sales_kbn, " +
			"/*goodsStocktakingNo*/ AS goods_stocktaking_no, " +
			"SUM(CASE WHEN goods_in_out_ope=" + HmConst.GOODS_IN_OUT_OPERATION_IN_ORDER +			" THEN goods_in_cnt  ELSE 0 END) AS goods_in_cnt, " +
			"SUM(CASE WHEN goods_in_out_ope=" + HmConst.GOODS_IN_OUT_OPERATION_OUT_SALES +			" THEN goods_out_cnt ELSE 0 END) AS goods_out_sales_cnt, " +
			"SUM(CASE WHEN goods_in_out_ope=" + HmConst.GOODS_IN_OUT_OPERATION_OUT_DISPOSAL +		" THEN goods_out_cnt ELSE 0 END) AS goods_out_disposal_cnt, " +
			"SUM(CASE WHEN goods_in_out_ope=" + HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_OFFICE +	" THEN goods_out_cnt ELSE 0 END) AS goods_out_move_cnt, " +
			"SUM(CASE WHEN goods_in_out_ope=" + HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_OFFICE +		" THEN goods_in_cnt  ELSE 0 END) AS goods_in_move_cnt " +
		"FROM " +
			"goods_in_out " +
		"WHERE " +
			"company_cd			= /*companyCd*/ " +
				"/*IF officeCd != 0*/AND " +
			"office_cd			= /*officeCd*/ /*END*/ " +
				"AND " +
			"goods_stocktaking_no IS NULL " +
				"AND " +
			"goods_in_out_date	<= CURRENT_TIMESTAMP " +
		"GROUP BY " +
			"company_cd, " +
			"/*IF officeCd != 0*/office_cd, /*END*/ " +
			"goods_id, " +
			"goods_sales_kbn "
	)
	@Arguments({ "companyCd", "officeCd", "goodsStocktakingNo"})
	public List<GoodsStocktakingDetailsDto> selectAddData(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo);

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
			"psat.schemaname=(select schemaname from pg_stat_user_tables where relname = 'goods_stocktaking_details') " +
			"AND psat.relname='goods_stocktaking_details' " +
			"AND psat.relid=pd.objoid " +
			"AND pd.objsubid<>0 " +
			"AND pd.objoid=pa.attrelid " +
			"AND pd.objsubid=pa.attnum " +
		"ORDER BY " +
			"pd.objsubid "
		)
	public List<Map<String, String>> getColumnInfo();

	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * 月次棚卸CSV用
	 * @author n.shinki
	 *
	 * @param companyCd
	 * @param outputDate
	 * @return
	 */
	@Sql(
			"SELECT " +
				"office.company_cd AS companyCd " +
				",3 AS kbn " +
				",office.output_office_cd  AS officeCd " +
				",office.of_name AS officeName " +
				",'                         ' AS goodsCd " +
				",'                                    ' AS goodsName " +
				",0  AS goodsStockCnt " +
				",'' AS taxKbn "+
				",0 AS taxRate "+
			"FROM " +
				"office " +
			"WHERE " +
				"office.company_cd = /*companyCd*/ " +
			"UNION " +
			"SELECT " +
				"gdsStk.company_cd AS companyCd " +
				",10 AS kbn " +
				",of.output_office_cd AS officeCd " +
				",of.of_name AS officeName " +
				",CASE goods_sales_kbn " +
				"  WHEN '2' THEN COALESCE(gds.gds_public_goods_cd,'') " +
				"  WHEN '3' THEN COALESCE(gdsw.gw_public_goods_cd,'') " +
				"  ELSE '' " +
				"  END AS goodsCd " +
				",dtl.goods_name AS goodsName " +
				",dtl.goods_stock_cnt AS goodsStockCnt " +
				",CASE dtl.goods_sales_kbn " +
				"  WHEN '3' THEN '0' " +
				"  ELSE stk.tax_kbn " +
				"  END AS taxKbn " +
				",CASE stk.tax_kbn IS NULL " +
				"  WHEN TRUE THEN '0' " +
				"  ELSE " +
				"    CASE stk.tax_kbn " +
				"      WHEN '2' THEN '0' " +
				"      ELSE COALESCE(gt.goods_tax_rate, ctr.ctr_rate, '0') " +
				"      END " +
				"  END AS taxRate " +
			"FROM " +
				"goods_stocktaking AS gdsStk " +
				"INNER JOIN " +
				"goods_stocktaking_details AS dtl " +
				"ON " +
					"gdsStk.company_cd = dtl.company_cd " +
				"AND gdsStk.office_cd = dtl.office_cd " +
				"AND gdsStk.goods_stocktaking_no = dtl.goods_stocktaking_no " +
				"INNER JOIN " +
				"office AS of " +
				"ON gdsStk.company_cd = of.company_cd " +
				"AND gdsStk.office_cd = of.office_cd " +
				"LEFT JOIN " +
				"goods AS gds " +
				"ON dtl.company_cd = gds.company_cd " +
				"AND dtl.goods_id = gds.gds_goods_id " +
				"LEFT JOIN goods_work AS gdsw " +
				"ON dtl.company_cd = gdsw.company_cd " +
				"AND dtl.goods_id = gdsw.gw_goods_work_id " +
				"AND dtl.goods_sales_kbn = gdsw.gw_sales_kbn " +
				"LEFT JOIN sales_tax_kbn AS stk " +
				"ON gdsStk.company_cd = stk.company_cd " +
				"AND gdsStk.office_cd = stk.office_cd " +
				"AND dtl.goods_sales_kbn = stk.sales_kbn " +
				"LEFT JOIN goods_tax AS gt " +
				"ON gdsStk.company_cd = gt.company_cd " +
				"AND gds.gds_goods_tax_cd = gt.goods_tax_cd " +
				"LEFT JOIN consumption_tax_rate AS ctr " +
				"ON gdsStk.company_cd = ctr.company_cd " +
				"AND to_char(ctr.ctr_start_date, 'YYYYMMDD') <= /*outputDate*/ " +
				"AND ( ctr.ctr_end_date is null OR to_char(ctr.ctr_end_date, 'YYYYMMDD') >= /*outputDate*/ ) " +

			"WHERE " +
				"to_char(gdsStk.goods_stocktaking_date, 'YYYYMMDD') = /*outputDate*/ " +
				"AND gdsStk.company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"kbn, officeCd, goodsCd asc "
		)
		@Arguments({ "companyCd", "outputDate"})
		public List<GoodsStocktakingDetailsDto> selectMonthlyCsvData(Integer companyCd, String outputDate);
	/* Add end n.shinki 日本ビューティ対応 */

}
