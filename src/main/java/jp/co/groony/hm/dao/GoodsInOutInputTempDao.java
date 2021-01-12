/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;
import java.util.Map;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsInOutInputTempDto;

/**
 * 商品入出庫入力一時テーブルDAO
 * @author shirokawa
 *
 */
@S2Dao(bean=GoodsInOutInputTempDto.class)
public interface GoodsInOutInputTempDao {

	/**
	 * @return
	 */
	public GoodsInOutInputTempDto[] selectAll();

	/**
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param goodsSalesKbn
	 * @return
	 */
	@Arguments({ "session_id", "company_cd", "office_cd", "goods_id", "goods_sales_kbn" })
	public GoodsInOutInputTempDto selectById(String sessionId, Integer companyCd, Integer officeCd, String goodsId, String goodsSalesKbn);

	/**
	 * @param sessionId
	 * @return
	 */
	@Arguments({ "session_id" })
	public GoodsInOutInputTempDto[] selectBySessionId(String sessionId) ;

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
				"goods_in_out_input_temp " +
			"WHERE " +
				"session_id = /*sessionId*/ " +
				"AND company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"/*IF goodsSalesKbn != null*/AND goods_sales_kbn = /*goodsSalesKbn*/ /*END*/ " +
				"/*IF schGoodsName != null*/AND (goods_name LIKE '%' || /*schGoodsName*/ || '%' OR goods_name_kana LIKE '%' || /*schGoodsName*/ || '%') /*END*/ " +
				"/*IF schSupplierCd != null*/AND supplier_cd = /*schSupplierCd*/ /*END*/ ")
	@Arguments({ "sessionId", "companyCd", "officeCd", "goodsSalesKbn" , "schGoodsName", "schSupplierCd" })
	public int selectCountBySessionIdOfficeCd(String sessionId,Integer companyCd, Integer officeCd, String goodsSalesKbn, String schGoodsName, Integer schSupplierCd);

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
				"goods_in_out_input_temp " +
			"WHERE " +
				"session_id = /*sessionId*/ " +
				"AND company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"/*IF goodsSalesKbn != null*/AND goods_sales_kbn = /*goodsSalesKbn*/ /*END*/ " +
				"/*IF schGoodsName != null*/AND (goods_name LIKE '%' || /*schGoodsName*/ || '%' OR goods_name_kana LIKE '%' || /*schGoodsName*/ || '%') /*END*/ " +
				"/*IF schGoodsGroupName != null*/AND goods_group_name = /*schGoodsGroupName*/ /*END*/ " +
				"/*IF schSupplierCd != null*/AND supplier_cd = /*schSupplierCd*/ /*END*/ ")
	@Arguments({ "sessionId", "companyCd", "officeCd", "goodsSalesKbn" , "schGoodsName", "schGoodsGroupName", "schSupplierCd" })
	public int selectCountBySessionIdOfficeGroupCd(String sessionId,Integer companyCd, Integer officeCd, String goodsSalesKbn, String schGoodsName, String schGoodsGroupName, Integer schSupplierCd);


	/**
	 * 店舗ごとのデータ取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql("SELECT " +
			"gt.session_id, " +
			"gt.company_cd, " +
			"gt.office_cd, " +
			"gt.goods_id, " +
			"gt.goods_sales_kbn, " +
			"gt.goods_name, " +
			"gt.goods_group, " +
			"gt.goods_group_name, " +
			"gt.goods_stock_cnt, " +
			"gt.now_goods_in_cnt, " +
			"gt.now_goods_out_cnt, " +
			"gt.today_goods_in_cnt, " +
			"gt.today_goods_out_cnt, " +
			"gt.goods_proper_stock_cnt, " +
			"gt.goods_name_kana, " +
			"gt.goods_in_order_cnt, " +
			"gt.goods_in_return_cnt, " +
			"gt.goods_in_move_office_cnt, " +
			"gt.goods_in_move_sales_cnt, " +
			"gt.goods_out_sales_cnt, " +
			"gt.goods_out_disposal_cnt, " +
			"gt.goods_out_move_office_cnt, " +
			"gt.goods_out_move_sales_cnt, " +
			"gt.goods_in_cnt, " +
			"gt.goods_out_cnt, " +
			"goods_order_target, " +
			"gt.public_goods_cd, " +
			"gt.gsd_goods_stock_cnt, " +
			"gt.goods_stock_money, " +
			"gt.goods_stock_cost, " +
			"CASE WHEN gt.goods_stock_cnt = null OR gt.goods_proper_stock_cnt = null THEN " +
				"0 " +
			"ELSE " +
				"CASE WHEN gt.goods_proper_stock_cnt > gt.goods_stock_cnt THEN " +
					"gt.goods_proper_stock_cnt - gt.goods_stock_cnt " +
				"ELSE " +
					"0 " +
				"END " +
			"END AS goods_stock_short_cnt, " +
			"gt.supplier_cd, " +
			"gt.supplier_name, " +
			"gt.supplier_name_kana " +
		"FROM " +
			"goods_in_out_input_temp gt " +
		"WHERE " +
			"gt.session_id = /*sessionId*/ " +
			"AND gt.company_cd = /*companyCd*/ " +
			"AND gt.office_cd = /*officeCd*/ " +
			"/*IF goodsSalesKbn != null*/AND gt.goods_sales_kbn = /*goodsSalesKbn*/ /*END*/ " +
			"/*IF schGoodsName != null*/AND (gt.goods_name LIKE '%' || /*schGoodsName*/ || '%' OR gt.goods_name_kana LIKE '%' || /*schGoodsName*/ || '%') /*END*/ " +
			"/*IF schSupplierCd != null*/AND gt.supplier_cd = /*schSupplierCd*/ /*END*/ " +
			"/*IF goodsOrderTarget != null*/AND gt.goods_order_target = /*goodsOrderTarget*/ /*END*/ " +
		"ORDER BY " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSID_ASC*/gt.public_goods_cd ASC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSID_DESC*/gt.public_goods_cd DESC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_ASC*/gt.goods_name_kana ASC, goods_name ASC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_DESC*/gt.goods_name_kana DESC, goods_name DESC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODS_STOCK_SHORT_CNT_ASC*/goods_stock_short_cnt ASC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODS_STOCK_SHORT_CNT_DESC*/goods_stock_short_cnt DESC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SUPPLIERNAME_ASC*/gt.supplier_name_kana ASC, gt.supplier_name ASC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SUPPLIERNAME_DESC*/gt.supplier_name_kana DESC, gt.supplier_name DESC, /*END*/ " +
			"gt.goods_sales_kbn ASC, " +
			"gt.goods_group ASC, " +
			"gt.goods_id ASC " +
		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "sessionId", "companyCd", "officeCd", "goodsSalesKbn", "schGoodsName", "schSupplierCd", "sortType", "dispCntFrom", "dispCnt", "goodsOrderTarget" })
	public List<GoodsInOutInputTempDto> selectBySessionIdOfficeCd(String sessionId,Integer companyCd, Integer officeCd, String goodsSalesKbn, String schGoodsName, Integer schSupplierCd,
			String sortType, int dispCntFrom, int dispCnt, String goodsOrderTarget);

	/**
	 * 店舗ごとのデータ取得（商品グループ追加）
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql("SELECT " +
			"gt.session_id, " +
			"gt.company_cd, " +
			"gt.office_cd, " +
			"gt.goods_id, " +
			"gt.goods_sales_kbn, " +
			"gt.goods_name, " +
			"gt.goods_group, " +
			"gt.goods_group_name, " +
			"gt.goods_stock_cnt, " +
			"gt.now_goods_in_cnt, " +
			"gt.now_goods_out_cnt, " +
			"gt.today_goods_in_cnt, " +
			"gt.today_goods_out_cnt, " +
			"gt.goods_proper_stock_cnt, " +
			"gt.goods_name_kana, " +
			"gt.goods_in_order_cnt, " +
			"gt.goods_in_return_cnt, " +
			"gt.goods_in_move_office_cnt, " +
			"gt.goods_in_move_sales_cnt, " +
			"gt.goods_out_sales_cnt, " +
			"gt.goods_out_disposal_cnt, " +
			"gt.goods_out_move_office_cnt, " +
			"gt.goods_out_move_sales_cnt, " +
			"gt.goods_in_cnt, " +
			"gt.goods_out_cnt, " +
			"goods_order_target, " +
			"gt.public_goods_cd, " +
			"gt.gsd_goods_stock_cnt, " +
			"gt.goods_stock_money, " +
			"gt.goods_stock_cost, " +
			"CASE WHEN gt.goods_stock_cnt = null OR gt.goods_proper_stock_cnt = null THEN " +
				"0 " +
			"ELSE " +
				"CASE WHEN gt.goods_proper_stock_cnt > gt.goods_stock_cnt THEN " +
					"gt.goods_proper_stock_cnt - gt.goods_stock_cnt " +
				"ELSE " +
					"0 " +
				"END " +
			"END AS goods_stock_short_cnt, " +
			"gt.supplier_cd, " +
			"gt.supplier_name, " +
			"gt.supplier_name_kana, " +
			"gt.save_move_goods_flag " +
		"FROM " +
			"goods_in_out_input_temp gt " +
		"WHERE " +
			"gt.session_id = /*sessionId*/ " +
			"AND gt.company_cd = /*companyCd*/ " +
			"AND gt.office_cd = /*officeCd*/ " +
			"/*IF goodsSalesKbn != null*/AND gt.goods_sales_kbn = /*goodsSalesKbn*/ /*END*/ " +
			"/*IF schGoodsName != null*/AND (gt.goods_name LIKE '%' || /*schGoodsName*/ || '%' OR gt.goods_name_kana LIKE '%' || /*schGoodsName*/ || '%') /*END*/ " +
			"/*IF schGoodsGroupName != null*/AND gt.goods_group_name = /*schGoodsGroupName*/ /*END*/ " +
			"/*IF schSupplierCd != null*/AND gt.supplier_cd = /*schSupplierCd*/ /*END*/ " +
			"/*IF goodsOrderTarget != null*/AND gt.goods_order_target = /*goodsOrderTarget*/ /*END*/ " +
		"ORDER BY " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSID_ASC*/gt.public_goods_cd ASC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSID_DESC*/gt.public_goods_cd DESC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_ASC*/gt.goods_name_kana ASC, goods_name ASC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_DESC*/gt.goods_name_kana DESC, goods_name DESC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODS_GROUP_NAME_ASC*/gt.goods_group_name ASC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODS_GROUP_NAME_DESC*/gt.goods_group_name DESC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODS_STOCK_SHORT_CNT_ASC*/goods_stock_short_cnt ASC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODS_STOCK_SHORT_CNT_DESC*/goods_stock_short_cnt DESC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SUPPLIERNAME_ASC*/gt.supplier_name_kana ASC, gt.supplier_name ASC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SUPPLIERNAME_DESC*/gt.supplier_name_kana DESC, gt.supplier_name DESC, /*END*/ " +
			"gt.goods_sales_kbn ASC, " +
			"gt.goods_group ASC, " +
			"gt.goods_id ASC " +
		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "sessionId", "companyCd", "officeCd", "goodsSalesKbn", "schGoodsName", "schGoodsGroupName", "schSupplierCd", "sortType", "dispCntFrom", "dispCnt", "goodsOrderTarget" })
	public List<GoodsInOutInputTempDto> selectBySessionIdOfficeGroupCd(String sessionId,Integer companyCd, Integer officeCd, String goodsSalesKbn, String schGoodsName, String schGoodsGroupName, Integer schSupplierCd,
			String sortType, int dispCntFrom, int dispCnt, String goodsOrderTarget);

	/**
	 * 一括出力機能の選択データ抽出
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql("SELECT " +
			"gt.session_id, " +
			"gt.company_cd, " +
			"gt.office_cd, " +
			"gt.goods_id, " +
			"gt.goods_sales_kbn, " +
			"gt.goods_name, " +
			"gt.goods_group, " +
			"gt.goods_group_name, " +
			"gt.goods_stock_cnt, " +
			"gt.now_goods_in_cnt, " +
			"gt.now_goods_out_cnt, " +
			"gt.today_goods_in_cnt, " +
			"gt.today_goods_out_cnt, " +
			"gt.goods_proper_stock_cnt, " +
			"gt.goods_name_kana, " +
			"gt.goods_in_order_cnt, " +
			"gt.goods_in_return_cnt, " +
			"gt.goods_in_move_office_cnt, " +
			"gt.goods_in_move_sales_cnt, " +
			"gt.goods_out_sales_cnt, " +
			"gt.goods_out_disposal_cnt, " +
			"gt.goods_out_move_office_cnt, " +
			"gt.goods_out_move_sales_cnt, " +
			"gt.goods_in_cnt, " +
			"gt.goods_out_cnt, " +
			"goods_order_target, " +
			"gt.public_goods_cd, " +
			"gt.gsd_goods_stock_cnt, " +
			"gt.goods_stock_money, " +
			"gt.goods_stock_cost, " +
			"CASE WHEN gt.goods_stock_cnt = null OR gt.goods_proper_stock_cnt = null THEN " +
				"0 " +
			"ELSE " +
				"CASE WHEN gt.goods_proper_stock_cnt > gt.goods_stock_cnt THEN " +
					"gt.goods_proper_stock_cnt - gt.goods_stock_cnt " +
				"ELSE " +
					"0 " +
				"END " +
			"END AS goods_stock_short_cnt, " +
			"gt.supplier_cd, " +
			"gt.supplier_name, " +
			"gt.supplier_name_kana, " +
			"gt.save_move_goods_flag " +
		"FROM " +
			"goods_in_out_input_temp gt " +
		"WHERE " +
			"gt.session_id = /*sessionId*/ " +
			"AND gt.company_cd = /*companyCd*/ " +
			"AND gt.office_cd = /*officeCd*/ " +
			"AND gt.save_move_goods_flag = true " +
			"/*IF goodsSalesKbn != null*/AND gt.goods_sales_kbn = /*goodsSalesKbn*/ /*END*/ " +
		"ORDER BY " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSID_ASC*/gt.public_goods_cd ASC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSID_DESC*/gt.public_goods_cd DESC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_ASC*/gt.goods_name_kana ASC, goods_name ASC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_DESC*/gt.goods_name_kana DESC, goods_name DESC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODS_GROUP_NAME_ASC*/gt.goods_group_name ASC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODS_GROUP_NAME_DESC*/gt.goods_group_name DESC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODS_STOCK_SHORT_CNT_ASC*/goods_stock_short_cnt ASC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODS_STOCK_SHORT_CNT_DESC*/goods_stock_short_cnt DESC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SUPPLIERNAME_ASC*/gt.supplier_name_kana ASC, gt.supplier_name ASC, /*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SUPPLIERNAME_DESC*/gt.supplier_name_kana DESC, gt.supplier_name DESC, /*END*/ " +
			"gt.goods_sales_kbn ASC, " +
			"gt.goods_group ASC, " +
			"gt.goods_id ASC " )
	@Arguments({ "sessionId", "companyCd", "officeCd", "goodsSalesKbn" })
	public List<GoodsInOutInputTempDto> selectBySessionIdOfficeBulkOutput(String sessionId,Integer companyCd, Integer officeCd, String goodsSalesKbn );

	/**
	 * @param goodsInOutInputTempDto
	 * @return
	 */
	public int insert(GoodsInOutInputTempDto goodsInOutInputTempDto);

	/**
	 * 商品入出庫入力一時テーブル作成
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @return
	 */
	@Sql(	// CONSTRAINT pk_goods_in_out_input_temp PRIMARY KEY (session_id, company_cd, office_cd, goods_id, goods_sales_kbn)を保障する必要あり
			"INSERT INTO goods_in_out_input_temp " +
			"(" +
				"session_id, "					+	/* (1)セッションＩＤ */
				"company_cd, "					+	/* (2)会社コード */
				"office_cd, "					+	/* (3)店舗コード */
				"goods_id, "					+	/* (4)商品ＩＤ(オフィスコード+"-"+端末ID+"-"+シリアル) */
				"goods_sales_kbn, "				+	/* (5)商品区分 */
				"goods_name, "					+	/* (6)商品名(漢字) */
				"goods_name_kana, "				+	/* (7)商品名(カナ) */
				"goods_group, "					+	/* (8)商品グループコード */
				"goods_group_name, "			+	/* (9)商品グループ名 */
				"public_goods_cd, "				+	/* (30)公開商品コード 2014/05/26追加 */
				"goods_in_cnt, "				+	/* (10)入庫総数 */
				"goods_in_order_cnt, "			+	/* (11)注文入庫数 */
				"goods_in_return_cnt, "			+	/* (12)返品入庫数 */
				"goods_in_move_office_cnt, "	+	/* (13)移動入庫数(店舗間) */
				"goods_in_move_sales_cnt, "		+	/* (14)移動入庫数(商品区分) */
				"goods_out_cnt, "				+	/* (15)出庫総数 */
				"goods_out_sales_cnt, "			+	/* (16)販売出庫数 */
				"goods_out_disposal_cnt, "		+	/* (17)調整出庫数 */
				"goods_out_move_office_cnt, "	+	/* (18)移動出庫数(店舗間) */
				"goods_out_move_sales_cnt, "	+	/* (19)移動出庫数(商品区分) */
				"now_goods_in_cnt, "			+	/* (20)今回の入庫数 */
				"now_goods_out_cnt, "			+	/* (21)今回の出庫数 */
				"today_goods_in_cnt, "			+	/* (22)今日の入庫数 */
				"today_goods_out_cnt, "			+	/* (23)今日の出庫数 */
				"goods_stock_cnt, "				+	/* (24)在庫数(理論) */
				"goods_proper_stock_cnt, "		+	/* (25)在庫数(適正) */
				"reg_user, "					+	/* (26)登録ユーザ */
				"reg_date, "					+	/* (27)登録日 */
				"upd_user, "					+	/* (28)更新ユーザ */
				"upd_date"						+	/* (29)更新日 */
				",gsd_goods_stock_cnt"			+	/* (30)繰越数 */
				",goods_stock_money"			+	/* 在庫金額 */
				",goods_stock_cost"				+	/* 在庫原価 */
				",supplier_cd " 				+	/* 仕入先コード */
				",supplier_name " 				+	/* 仕入先名 */
				",supplier_name_kana " 			+	/* 仕入先名フリガナ */
			") " +
			"SELECT " +
				// セッション情報
				"/*sessionId*/	AS session_id, " +												/* (1)セッションＩＤ */
				// 店舗情報
				"/*companyCd*/	AS company_cd, " +												/* (2)会社コード */
				"/*officeCd*/   AS office_cd, " +												/* (3)店舗コード */
				// 商品情報
				"goods.goods_id, "			+													/* (4)商品ＩＤ */
				"goods.goods_sales_kbn, "	+													/* (5)商品区分 */
				"goods.goods_name, "		+													/* (6)商品名(漢字) */
				"goods.goods_name_kana, "	+													/* (7)商品名(カナ) */
				"goods.goods_group, "		+													/* (8)商品グループコード */
				"goods.goods_group_name, "	+													/* (9)商品グループ名 */
				"goods.public_goods_cd, "	+													/* (30)公開商品コード 2014/05/26追加 */
				// 入出庫情報
				"SUM(COALESCE(gio.goods_in_cnt,0))				AS goods_in_cnt, "				+	/* (10)入庫総数 */
				"SUM(COALESCE(gio.goods_in_order_cnt,0))			AS goods_in_order_cnt, "		+	/* (11)注文入庫数 */
				"SUM(COALESCE(gio.goods_in_return_cnt,0))		AS goods_in_return_cnt, "		+	/* (12)返品入庫数 */
				"SUM(COALESCE(gio.goods_in_move_office_cnt,0))	AS goods_in_move_office_cnt, "	+	/* (13)移動入庫数(店舗間) */
				"SUM(COALESCE(gio.goods_in_move_sales_cnt,0))	AS goods_in_move_sales_cnt, "	+	/* (14)移動入庫数(商品区分) */
				"SUM(COALESCE(gio.goods_out_cnt,0))				AS goods_out_cnt, "				+	/* (15)出庫総数 */
				"SUM(COALESCE(gio.goods_out_sales_cnt,0))		AS goods_out_sales_cnt, "		+	/* (16)販売出庫数 */
				"SUM(COALESCE(gio.goods_out_disposal_cnt,0))		AS goods_out_disposal_cnt, "	+	/* (17)調整出庫数 */
				"SUM(COALESCE(gio.goods_out_move_office_cnt,0))	AS goods_out_move_office_cnt, "	+	/* (18)移動出庫数(店舗間) */
				"SUM(COALESCE(gio.goods_out_move_sales_cnt,0))	AS goods_out_move_sales_cnt, "	+	/* (19)移動出庫数(商品区分) */
				"0											AS now_goods_in_cnt, "			+	/* (20)今回の入庫数 */
				"0											AS now_goods_out_cnt, "			+	/* (21)今回の出庫数 */
				"SUM(COALESCE(giot.goods_in_cnt,0))				AS today_goods_in_cnt, "		+	/* (22)今日の入庫数 */
				"SUM(COALESCE(giot.goods_out_cnt,0))				AS today_goods_out_cnt, "		+	/* (23)今日の出庫数 */
				// 在庫情報
				"SUM(COALESCE(gsd.goods_stock_cnt,0) + COALESCE(gio.goods_in_cnt,0) - COALESCE(gio.goods_out_cnt,0)) " +
				"											AS goods_stock_cnt, "			+	/* (24)在庫数(理論) */
				"SUM(COALESCE(gps.goods_proper_stock_cnt,0))		AS goods_proper_stock_cnt, "	+	/* (25)在庫数(適正) */
				// ＤＢレコード管理情報
				"/*haUserId*/ AS reg_user, "		+											/* (26)登録ユーザ */
				"current_timestamp AS reg_date, "	+											/* (27)登録日 */
				"/*haUserId*/ AS upd_user, "		+											/* (28)更新ユーザ */
				"current_timestamp AS upd_date "	+											/* (29)更新日 */
				",SUM(COALESCE(gsd.goods_stock_cnt,0)) AS gsd_goods_stock_cnt "					+	/* (30)繰越数 */
				",SUM((COALESCE(gsd.goods_stock_cnt,0) + COALESCE(gio.goods_in_cnt,0) - COALESCE(gio.goods_out_cnt,0)) * COALESCE(goods.goods_price,0)) " +
				"											AS goods_stock_money "			+	/* 在庫金額 */
				",SUM((COALESCE(gsd.goods_stock_cnt,0) + COALESCE(gio.goods_in_cnt,0) - COALESCE(gio.goods_out_cnt,0) - COALESCE(gsc.gsc_goods_stock_cnt,0)) * COALESCE(goods.goods_cost,0) + COALESCE(gsc.gsc_order_goods_cost,0)) " +
				"											AS goods_stock_cost "			+	/* 在庫原価 */
				",goods.supplier_cd "														+	/* 仕入先コード */
				",goods.supplier_name "														+	/* 仕入先名 */
				",goods.supplier_name_kana "												+	/* 仕入先名フリガナ */
			"FROM " +
			"( " +
				/* （１）自会社取扱い商品（店販）リスト */
				"SELECT " +
					// 商品情報
					"g.company_cd			AS company_cd, "		+								/* 会社コード */
					"gd.office_cd			AS office_cd, "			+								/* オフィスコード */
					"g.gds_goods_id			AS goods_id, "			+								/* (1)セッションＩＤ */
					"g.gds_sales_kbn		AS goods_sales_kbn, "	+								/* (5)商品区分 */
					"g.gds_goods_name		AS goods_name, "		+								/* (6)商品名(漢字) */
					"g.gds_goods_name_kana	AS goods_name_kana, "	+								/* (7)商品名(カナ) */
					"g.tenpo_group_no, "							+								/* 店舗グループ */
					"gg.goods_group, "								+								/* (8)商品グループコード */
					"gg.goods_group_name, "							+								/* (9)商品グループ名 */
					"g.gds_public_goods_cd	AS public_goods_cd "	+								/* (30)公開商品コード 2014/05/26追加 */
					",gd.gdd_goods_price    AS goods_price "		+								/* 商品金額 */
					",gd.gdd_goods_cost     AS goods_cost "		+									/* 商品原価 */
					"/*IF officeCd != 0*/ " +
						",sup.supplier_cd AS supplier_cd "			+								/* 仕入先コード */
						",sup.supplier_name "						+								/* 仕入先名 */
						",sup.supplier_name_kana "					+								/* 仕入先名フリガナ */
					"--ELSE " +
						",cast(null AS integer) AS supplier_cd "	+								/* 仕入先コード */
						",cast(null AS text) AS supplier_name "		+								/* 仕入先名 */
						",cast(null AS text) AS supplier_name_kana "+								/* 仕入先名フリガナ */
					"/*END*/ " +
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
				"/*IF officeCd != 0*/ " +
					"LEFT JOIN " +
						"supplier sup " +
					"ON " +
						"gd.company_cd = sup.company_cd " +
						"AND gd.gdd_supplier_cd = sup.supplier_cd " +
						"AND gd.office_cd = /*officeCd*/ " +
				"/*END*/ " +
				"WHERE " +
					"g.company_cd			= /*companyCd*/ "							+	// 会社コードで絞込み
					"AND g.gds_sales_kbn	= '" + HmConst.GOODS_SALES_KBN_SELL + "' "	+	// 商品区分で絞込み（商品区分「技術」もあるので絞り込む必要あり）
				"UNION ALL " +
				/* （２）自会社取扱い商品（業務）リスト */
				"SELECT " +
					// 商品情報
					"gw.company_cd				AS company_cd, "		+							/* 会社コード */
					"gwd.office_cd				AS office_cd, "			+							/* オフィスコード */
					"gw.gw_goods_work_id		AS goods_id, "			+							/* (1)セッションＩＤ */
					"gw.gw_sales_kbn			AS goods_sales_kbn, "	+							/* (5)商品区分 */
					"gw.gw_goods_work_name		AS goods_name, "		+							/* (6)商品名(漢字) */
					"gw.gw_goods_work_name_kana	AS goods_name_kana, "	+							/* (7)商品名(カナ) */
					"gw.tenpo_group_no, "								+							/* 店舗グループ */
					"ggw.goods_group_work		AS goods_group, "		+							/* (8)商品グループコード */
					"ggw.goods_group_work_name	AS goods_group_name, "	+							/* (9)商品グループ名 */
					"gw.gw_public_goods_cd 		AS public_goods_cd "	+							/* (30)公開商品コード 2014/05/26追加 */
					",0							AS goods_price "		+							/* 商品金額 */
					",gwd.gwd_goods_cost		AS goods_cost "			+							/* 商品原価 */
					"/*IF officeCd != 0*/ " +
						",sup.supplier_cd "								+							/* 仕入先コード */
						",sup.supplier_name "							+							/* 仕入先名 */
						",sup.supplier_name_kana "						+							/* 仕入先名フリガナ */
					"--ELSE " +
						",cast(null AS integer) AS supplier_cd "		+							/* 仕入先コード */
						",cast(null AS text) AS supplier_name "			+							/* 仕入先名 */
						",cast(null AS text) AS supplier_name_kana "	+							/* 仕入先名フリガナ */
					"/*END*/ " +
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
				"/*IF officeCd != 0*/ " +
					"LEFT JOIN " +
						"supplier sup " +
					"ON " +
						"gwd.company_cd = sup.company_cd " +
						"AND gwd.gwd_supplier_cd = sup.supplier_cd " +
						"AND gwd.office_cd = /*officeCd*/ " +
				"/*END*/ " +
				"WHERE " +
					"gw.company_cd			= /*companyCd*/ " +								// 会社コードで絞込み
//					"AND ggw.gw_sales_kbn	= '" + HmConst.GOODS_SALES_KBN_WORK + "' "	+	// 商品区分で絞込み（2014.03.7の段階で自明なため指定省略可能）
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
									"/*IF officeCd != 0*/AND office_cd	= /*officeCd*/ /*END*/" +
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
					"AND goods.office_cd		= gsd.office_cd "		+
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
					"COALESCE(SUM(goods_out_cnt),0)	AS goods_out_cnt, "	+																/* (15)出庫総数 */
					"COALESCE(SUM(CASE WHEN goods_in_out_ope = " + HmConst.GOODS_IN_OUT_OPERATION_IN_ORDER +		" THEN goods_in_cnt  ELSE 0 END),0) AS goods_in_order_cnt, "		+	/* (11)注文入庫数,				Code:11 */
					"COALESCE(SUM(CASE WHEN goods_in_out_ope = " + HmConst.GOODS_IN_OUT_OPERATION_IN_RETRUN +		" THEN goods_in_cnt  ELSE 0 END),0) AS goods_in_return_cnt, "		+	/* (12)返品入庫数,				Code:12 */
					"COALESCE(SUM(CASE WHEN goods_in_out_ope = " + HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_OFFICE +	" THEN goods_in_cnt  ELSE 0 END),0) AS goods_in_move_office_cnt, "	+	/* (13)移動入庫数(店舗間),		Code:13 */
					"COALESCE(SUM(CASE WHEN goods_in_out_ope = " + HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_SALES +	" THEN goods_in_cnt  ELSE 0 END),0) AS goods_in_move_sales_cnt, "	+	/* (14)移動入庫数(商品区分),	Code:14 */
					"COALESCE(SUM(CASE WHEN goods_in_out_ope = " + HmConst.GOODS_IN_OUT_OPERATION_OUT_SALES +		" THEN goods_out_cnt ELSE 0 END),0) AS goods_out_sales_cnt, "		+	/* (16)販売出庫数,				Code:21 */
					"COALESCE(SUM(CASE WHEN goods_in_out_ope = " + HmConst.GOODS_IN_OUT_OPERATION_OUT_DISPOSAL +	" THEN goods_out_cnt ELSE 0 END),0) AS goods_out_disposal_cnt, "	+	/* (17)調整出庫数,				Code:22 */
					"COALESCE(SUM(CASE WHEN goods_in_out_ope = " + HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_OFFICE +	" THEN goods_out_cnt ELSE 0 END),0) AS goods_out_move_office_cnt, " +	/* (18)移動出庫数(店舗間),		Code:23 */
					"COALESCE(SUM(CASE WHEN goods_in_out_ope = " + HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_SALES +	" THEN goods_out_cnt ELSE 0 END),0) AS goods_out_move_sales_cnt "	+	/* (19)移動出庫数(商品区分),	Code:24 */
				"FROM " +
					"goods_in_out " +
				"WHERE " +
					"company_cd		= /*companyCd*/ "																+	// 会社コードで絞込み
					"/*IF officeCd != 0*/AND office_cd	= /*officeCd*/ /*END*/"										+	// 店舗コードで絞込み
					"AND goods_stocktaking_no IS NULL "																+	// 棚卸管理番号なしで絞込み
					"/*IF fromDate != null*/AND /*fromDate*/ <= to_char(goods_in_out_date,'YYYY/MM/DD') /*END*/ "	+	// 期間指定の場合に開始日で絞込み
					"/*IF toDate   != null*/AND to_char(goods_in_out_date,'YYYY/MM/DD') <= /*toDate*/   /*END*/ "	+	// 期間指定の場合に終了日で絞込み
				"GROUP BY " +
					"goods_id, "		+
					"goods_sales_kbn, "		+
					"office_cd "	+
			") gio " +
				"ON " +
					"goods.goods_id				= gio.goods_id " 		+
					"AND goods.goods_sales_kbn	= gio.goods_sales_kbn " 		+
					"AND goods.office_cd		= gio.office_cd "	+
			/* （６）入出庫数（今日）の追加 */
			"LEFT JOIN " +
			"( " +
				"SELECT " +
					// 入出庫情報
					"goods_id, "										+																/* (4)商品ＩＤ */
					"goods_sales_kbn, "									+																/* (5)商品区分 */
					"office_cd, "										+																/* オフィスコード */
					"COALESCE(SUM(goods_in_cnt),0)	AS goods_in_cnt, "	+																/* (22)今日の入庫数 */
					"COALESCE(SUM(goods_out_cnt),0)	AS goods_out_cnt "	+																/* (23)今日の出庫数 */
				"FROM " +
					"goods_in_out " +
				"WHERE " +
					"company_cd		= /*companyCd*/ "																+	// 会社コードで絞込み
					"/*IF officeCd != 0*/AND office_cd	= /*officeCd*/ /*END*/"										+	// 店舗コードで絞込み
					"AND to_char(goods_in_out_date,'YYYYMMDD') = to_char(current_date,'YYYYMMDD') "					+	// 今日の入出庫情報に絞り込む
				"GROUP BY " +
					"goods_id, "		+
					"goods_sales_kbn, "		+
					"office_cd "	+
			") giot " +
				"ON " +
					"goods.goods_id				= giot.goods_id "			+
					"AND goods.goods_sales_kbn	= giot.goods_sales_kbn "	+
					"AND goods.office_cd		= giot.office_cd "	+
			/* （７）適正在庫数の追加 */
			"LEFT JOIN " +
			"( " +
				// 在庫情報
				"SELECT " +
					"company_cd, " +
					"office_cd, " +
					"goods_id, " +
					"goods_sales_kbn, " +
					"SUM(goods_proper_stock_cnt) AS goods_proper_stock_cnt " +											// 全店選択時の棚卸時総在庫数を求める
				"FROM " +
					"goods_proper_stock " +
				"GROUP BY " +
					"company_cd, office_cd, goods_id, goods_sales_kbn " +
			") gps " +
				"ON " +
					"    goods.company_cd		= gps.company_cd "						+
					"AND goods.office_cd 		= gps.office_cd "						+
					"AND goods.goods_id			= gps.goods_id "						+
					"AND goods.goods_sales_kbn	= gps.goods_sales_kbn "					+
			/* （８）商品在庫原価の追加 */
			"LEFT JOIN " +
			"( " +
				"SELECT " +
					"company_cd, " +
					"office_cd, " +
					"goods_id, " +
					"SUM(goods_in_cnt - goods_out_cnt) AS gsc_goods_stock_cnt, " +
					"SUM((goods_in_cnt - goods_out_cnt) * order_goods_cost) AS gsc_order_goods_cost " +
				"FROM goods_stock_cost " +
				"WHERE " +
					"company_cd		= /*companyCd*/ "																+	// 会社コードで絞込み
					"/*IF officeCd != 0*/AND office_cd	= /*officeCd*/ /*END*/ "									+	// 店舗コードで絞込み
					"AND stock_out_flag = false " +
					"AND delete_flag = false " +
				"GROUP BY " +
					"company_cd, office_cd, goods_id " +
			") gsc " +
				"ON " +
					"	 goods.company_cd 		= gsc.company_cd " 	+
					"AND goods.office_cd 		= gsc.office_cd " 	+
					"AND goods.goods_id			= gsc.goods_id "	+
			"WHERE " +
				"goods.company_cd		= /*companyCd*/ "																+	// 会社コードで絞込み
				"/*IF officeCd != 0*/AND goods.office_cd	= /*officeCd*/ /*END*/ "									+	// 店舗コードで絞込み
			"GROUP BY " +
				"goods.goods_id, "			+													/* (4)商品ＩＤ */
				"goods.goods_sales_kbn, "	+													/* (5)商品区分 */
				"goods.goods_name, "		+													/* (6)商品名(漢字) */
				"goods.goods_name_kana, "	+													/* (7)商品名(カナ) */
				"goods.goods_group, "		+													/* (8)商品グループコード */
				"goods.goods_group_name, "	+													/* (9)商品グループ名 */
				"goods.public_goods_cd, "	+													/* (30)公開商品コード */
				"goods.supplier_cd, "		+													/* 仕入先コード */
				"goods.supplier_name, "		+													/* 仕入先名 */
				"goods.supplier_name_kana "														/* 仕入先名フリガナ */
	)
	@Arguments( { "sessionId", "companyCd", "officeCd", "haUserId", "fromDate", "toDate"})
	public int insertInputList(String sessionId, Integer companyCd, Integer officeCd, String haUserId, String fromDate, String toDate);

	/**
	 * @param goodsInOutInputTempDto
	 * @return
	 */
	public int update(GoodsInOutInputTempDto goodsInOutInputTempDto);

	/**
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param goodsSalesKbn
	 * @param goodsMoveCntDelta
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"goods_in_out_input_temp " +
			"SET " +
				"goods_in_move_sales_cnt = goods_in_move_sales_cnt + /*goodsMoveCntDelta*/ " +
			"WHERE " +
				"session_id				= /*sessionId*/ " +
				"AND company_cd			= /*companyCd*/ " +
				"AND office_cd			= /*officeCd*/ " +
				"AND goods_id			= /*goodsId*/ " +
				"AND goods_sales_kbn	= /*goodsSalesKbn*/ "
	)
	@Arguments( {							   "sessionId",       "companyCd",       "officeCd",      "goodsId",      "goodsSalesKbn",       "goodsMoveCntDelta"})
	public int updateGoodsInMoveSalesCnt(String sessionId, Integer companyCd, Integer officeCd, String goodsId, String goodsSalesKbn, Integer goodsMoveCntDelta);

	/**
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param goodsSalesKbn
	 * @param goodsMoveCntDelta
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"goods_in_out_input_temp " +
			"SET " +
				"goods_out_move_sales_cnt = goods_out_move_sales_cnt + /*goodsMoveCntDelta*/ " +
			"WHERE " +
				"session_id				= /*sessionId*/ " +
				"AND company_cd			= /*companyCd*/ " +
				"AND office_cd			= /*officeCd*/ " +
				"AND goods_id			= /*goodsId*/ " +
				"AND goods_sales_kbn	= /*goodsSalesKbn*/ "
	)
	@Arguments( {							    "sessionId",       "companyCd",       "officeCd",      "goodsId",      "goodsSalesKbn",       "goodsMoveCntDelta"})
	public int updateGoodsOutMoveSalesCnt(String sessionId, Integer companyCd, Integer officeCd, String goodsId, String goodsSalesKbn, Integer goodsMoveCntDelta);

	/**
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param goodsSalesKbn
	 * @param goodsMoveCntDelta
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"goods_in_out_input_temp " +
			"SET " +
				"goods_in_move_office_cnt = goods_in_move_office_cnt + /*goodsMoveCntDelta*/ " +
			"WHERE " +
				"session_id				= /*sessionId*/ " +
				"AND company_cd			= /*companyCd*/ " +
				"AND office_cd			= /*officeCd*/ " +
				"AND goods_id			= /*goodsId*/ " +
				"AND goods_sales_kbn	= /*goodsSalesKbn*/ "
	)
	@Arguments( {							    "sessionId",       "companyCd",       "officeCd",      "goodsId",      "goodsSalesKbn",       "goodsMoveCntDelta"})
	public int updateGoodsInMoveOfficeCnt(String sessionId, Integer companyCd, Integer officeCd, String goodsId, String goodsSalesKbn, Integer goodsMoveCntDelta);

	/**
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param goodsSalesKbn
	 * @param goodsMoveCntDelta
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"goods_in_out_input_temp " +
			"SET " +
				"goods_out_move_office_cnt = goods_out_move_office_cnt + /*goodsMoveCntDelta*/ " +
			"WHERE " +
				"session_id				= /*sessionId*/ " +
				"AND company_cd			= /*companyCd*/ " +
				"AND office_cd			= /*officeCd*/ " +
				"AND goods_id			= /*goodsId*/ " +
				"AND goods_sales_kbn	= /*goodsSalesKbn*/ "
	)
	@Arguments( {							     "sessionId",       "companyCd",       "officeCd",      "goodsId",      "goodsSalesKbn",       "goodsMoveCntDelta"})
	public int updateGoodsOutMoveOfficeCnt(String sessionId, Integer companyCd, Integer officeCd, String goodsId, String goodsSalesKbn, Integer goodsMoveCntDelta);

	/**
	 * @param goodsInOutInputTempDto
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"goods_in_out_input_temp " +
			"SET " +
				"/*IF goodsOutDisposalCnt	!= null*/goods_out_disposal_cnt		= /*goodsOutDisposalCnt*/,		/*END*/ " +
				"/*IF goodsOutMoveOfficeCnt	!= null*/goods_out_move_office_cnt	= /*goodsOutMoveOfficeCnt*/,	/*END*/ " +
				"/*IF goodsOutMoveSalesCnt	!= null*/goods_out_move_sales_cnt	= /*goodsOutMoveSalesCnt*/,		/*END*/ " +
				"/*IF goodsInMoveOfficeCnt	!= null*/goods_in_move_office_cnt	= /*goodsInMoveOfficeCnt*/,		/*END*/ " +
				"/*IF goodsInMoveSalesCnt	!= null*/goods_in_move_sales_cnt	= /*goodsInMoveSalesCnt*/,		/*END*/ " +
				"/*IF goodsOrderTarget		!= null*/goods_order_target			= /*goodsOrderTarget*/,			/*END*/ " +
				"/*IF updUser				!= null*/upd_user					= /*updUser*/,					/*END*/ " +
				"session_id = session_id " +
			"WHERE " +
				"session_id				= /*sessionId*/ " +
				"AND company_cd			= /*companyCd*/ " +
				"AND office_cd			= /*officeCd*/ " +
				"AND goods_id			= /*goodsId*/ " +
				"AND goods_sales_kbn	= /*goodsSalesKbn*/ "
	)
	@Arguments( {					"sessionId",       "companyCd",       "officeCd",      "goodsId",      "goodsSalesKbn",       "goodsOutDisposalCnt",       "goodsOutMoveOfficeCnt",       "goodsOutMoveSalesCnt",       "goodsInMoveOfficeCnt",       "goodsInMoveSalesCnt",       "goodsOrderTarget",      "updUser"})
	public int updateSetWhere(String sessionId, Integer companyCd, Integer officeCd, String goodsId, String goodsSalesKbn, Integer goodsOutDisposalCnt, Integer goodsOutMoveOfficeCnt, Integer goodsOutMoveSalesCnt, Integer goodsInMoveOfficeCnt, Integer goodsInMoveSalesCnt, Boolean goodsOrderTarget, String updUser);

	/**
	 * @param goodsInOutInputTempDto
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"goods_in_out_input_temp " +
			"SET " +
			"/*IF goodsOutDisposalCnt	!= null*/goods_out_disposal_cnt		= /*goodsOutDisposalCnt*/,		/*END*/ " +
			"/*IF goodsOutMoveOfficeCnt	!= null*/goods_out_move_office_cnt	= /*goodsOutMoveOfficeCnt*/,	/*END*/ " +
			"/*IF goodsOutMoveSalesCnt	!= null*/goods_out_move_sales_cnt	= /*goodsOutMoveSalesCnt*/,		/*END*/ " +
			"/*IF goodsInMoveOfficeCnt	!= null*/goods_in_move_office_cnt	= /*goodsInMoveOfficeCnt*/,		/*END*/ " +
			"/*IF goodsInMoveSalesCnt	!= null*/goods_in_move_sales_cnt	= /*goodsInMoveSalesCnt*/,		/*END*/ " +
			"/*IF goodsOrderTarget		!= null*/goods_order_target			= /*goodsOrderTarget*/,			/*END*/ " +
			"/*IF updUser				!= null*/upd_user					= /*updUser*/,					/*END*/ " +
			"save_move_goods_flag		= /*saveMoveGoodsFlag*/,  " +
			"session_id = session_id " +
		"WHERE " +
			"session_id				= /*sessionId*/ " +
			"AND company_cd			= /*companyCd*/ " +
			"AND office_cd			= /*officeCd*/ " +
			"AND goods_id			= /*goodsId*/ " +
			"AND goods_sales_kbn	= /*goodsSalesKbn*/ "
)
@Arguments( {					"sessionId",       "companyCd",       "officeCd",      "goodsId",      "goodsSalesKbn",       "goodsOutDisposalCnt",       "goodsOutMoveOfficeCnt",       "goodsOutMoveSalesCnt",       "goodsInMoveOfficeCnt",       "goodsInMoveSalesCnt",       "goodsOrderTarget",      "updUser", "saveMoveGoodsFlag" })
public int updateSetWhereMoveGoodsFlag(String sessionId, Integer companyCd, Integer officeCd, String goodsId, String goodsSalesKbn, Integer goodsOutDisposalCnt, Integer goodsOutMoveOfficeCnt, Integer goodsOutMoveSalesCnt, Integer goodsInMoveOfficeCnt, Integer goodsInMoveSalesCnt, Boolean goodsOrderTarget, String updUser, boolean saveMoveGoodsFlag );

/**
 * @param goodsInOutInputTempDto
 * @return
 */
@Sql(
		"UPDATE " +
			"goods_in_out_input_temp " +
		"SET " +
				"goods_order_target = FALSE " +
			"WHERE " +
				"session_id				= /*sessionId*/ " +
				"AND company_cd			= /*companyCd*/ " +
				"AND office_cd			= /*officeCd*/ " +
				"AND goods_order_target	= TRUE "
	)
	@Arguments( {"sessionId", "companyCd", "officeCd"} )
	public int updateResetGoodsOrderTarget(String sessionId, Integer companyCd, Integer officeCd);

	/**
	 * @param goodsInOutInputTempDto
	 * @return
	 */
	public int delete(GoodsInOutInputTempDto goodsInOutInputTempDto);

	/**
	 * セッションIDが一致するレコードをすべて削除
	 * @param sessionId セッションID
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"goods_in_out_input_temp " +
			"WHERE " +
				"session_id = /*sessionId*/ "
			)
	@Arguments( {"sessionId"})
	public void deleteAllSelect(String sessionId);

	/**
	 * 5時間前のレコードを削除
	 * @return
	 */
	@Sql("DELETE FROM goods_in_out_input_temp WHERE to_char(reg_date, 'yyyymmddhh24miss') < to_char(current_timestamp + '-5 hours', 'yyyymmddhh24miss')")
	public void delete5Hour();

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
			"psat.schemaname=(select schemaname from pg_stat_user_tables where relname = 'goods_in_out_input_temp') " +
			"AND psat.relname='goods_in_out_input_temp' " +
			"AND psat.relid=pd.objoid " +
			"AND pd.objsubid<>0 " +
			"AND pd.objoid=pa.attrelid " +
			"AND pd.objsubid=pa.attnum " +
		"ORDER BY " +
			"pd.objsubid "
		)
	public List<Map<String, String>> getColumnInfo();

	/**
	 * 店舗毎の商品グループ名のデータ取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql("SELECT " +
			"goods_group as GROUP_CD," +
			"goods_group_name as GROUP_NAME " +
		"FROM " +
			"goods_in_out_input_temp " +
		"WHERE " +
			"session_id = /*sessionId*/ " +
			"AND company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
		"GROUP BY goods_group, goods_group_name " +
		"ORDER BY goods_group ASC, goods_group_name ASC"
		)
	@Arguments({ "sessionId", "companyCd", "officeCd" })
	public List<Map<String, String>> selectBySessionIdOfficeGroupName(String sessionId,Integer companyCd, Integer officeCd );
}
