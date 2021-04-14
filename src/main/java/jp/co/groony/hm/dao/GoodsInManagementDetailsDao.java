package jp.co.groony.hm.dao;

import java.util.List;
import java.util.Map;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.GoodsInManagementDetailsDto;

/**
 * 商品入庫管理DAO
 *
 */
@S2Dao(bean=GoodsInManagementDetailsDto.class)
public interface GoodsInManagementDetailsDao {

	public GoodsInManagementDetailsDto[] selectAll();

	@NoPersistentProperty({"goodsInNo"})
	public int insert(GoodsInManagementDetailsDto goodsInManagementDetailsDto);

	public int update(GoodsInManagementDetailsDto goodsInManagementDetailsDto);

	public int delete(GoodsInManagementDetailsDto goodsInManagementDetailsDto);

	/**
	 * 商品情報の追加
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"INSERT INTO goods_in_management_details " +
			"(company_cd, office_cd, term_id, goods_id, goods_name, goods_group, goods_group_name, goods_sales_kbn, " +
			"goods_in_ope, goods_in_date, goods_in_plan_cnt, " +
			"reg_user, reg_date, upd_user, upd_date, supplier_cd, order_goods_cost) " +
		"VALUES " +
			"(/*companyCd*/, /*officeCd*/, /*termId*/, /*goodsId*/, /*goodsName*/, /*goodsGroup*/, /*goodsGroupName*/, /*goodsSalesKbn*/, " +
			"/*goodsInOpe*/, CURRENT_TIMESTAMP, /*goodsInPlanCnt*/, " +
			"/*UserId*/, CURRENT_TIMESTAMP, /*UserId*/, CURRENT_TIMESTAMP, /*supplierCd*/, /*orderGoodsCost*/ ) "
	)
	@Arguments({ "companyCd", "officeCd", "termId", "goodsId", "goodsName", "goodsGroup", "goodsGroupName", "goodsSalesKbn", "goodsInOpe", "goodsInPlanCnt", "UserId", "supplierCd", "orderGoodsCost"})
	public int insertGoodsInfo(	Integer companyCd, Integer officeCd, String termId, String goodsId, String goodsName, String goodsGroup, String goodsGroupName, String goodsSalesKbn,
								Integer goodsInOpe, Integer goodsInPlanCnt, String UserId, Integer supplierCd, Double orderGoodsCost);

	/**
	 * 商品情報の追加
	 * @param sessionId
	 * @param goodsOrderTarget
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"INSERT INTO goods_in_management_details (" +
			"company_cd, " +
			"office_cd, " +
			"term_id, " +
			"goods_id, " +
			"goods_name, " +
			"goods_group, " +
			"goods_group_name, " +
			"goods_sales_kbn, " +
			"goods_in_ope, " +
			"goods_in_date, " +
			"goods_in_plan_cnt, " +
			"reg_user, " +
			"reg_date, " +
			"upd_user, " +
			"upd_date" +
		") " +
		"SELECT " +
			"gst.company_cd, " +
			"gst.office_cd, " +
			"/*termId*/		AS term_id, " +
			"gst.goods_id, " +
			"gst.goods_name, " +
			"gst.goods_group, " +
			"git.goods_group_name, " +
			"gst.goods_sales_kbn, " +
			"/*goodsInOpe*/		AS goods_in_ope, " +
			"current_timestamp	AS goods_in_date, " +
			"0					AS goods_in_plan_cnt, " +
			"/*haUserId*/		AS reg_user, " +
			"current_timestamp	AS reg_date, " +
			"/*haUserId*/		AS upd_user, " +
			"current_timestamp	AS upd_date " +
		"FROM " +
			"goods_select_temp				AS gst " +
			"LEFT JOIN " +
			"goods_in_management_details	AS oim " +
				"ON /*sessionId*/				= oim.session_id " +
					"gst.company_cd				= oim.company_cd " +
					"AND gst.office_cd			= oim.office_cd " +
					"AND gst.goods_id			= oim.goods_id " +
					"AND gst.goods_sales_kbn	= oim.goods_sales_kbn " +
			"LEFT JOIN " +
			"goods_in_out_input_temp	AS git " +
				"ON gst.session_id				= git.session_id " +
					"AND gst.company_cd			= git.company_cd " +
					"AND gst.office_cd			= git.office_cd " +
					"AND gst.goods_id			= git.goods_id " +
					"AND gst.goods_sales_kbn	= git.goods_sales_kbn " +
		"WHERE " +
			"gst.session_id					= /*sessionId*/ " +
			"AND gst.goods_select_target	= /*goodsSelectTarget*/ " +
			"AND oim.goods_id IS NULL "
	)
	@Arguments( { "sessionId", "termId", "goodsInOpe", "goodsSelectTarget", "haUserId" })
	public int insertGoodsFromGoodsSelectTemp(String sessionId, String termId, Integer goodsInOpe, Boolean goodsSelectTarget, String haUserId) ;

	/**
	 * 店舗ごとの件数取得
	 * @param companyCd
	 * @param officeCd
	 * @param goodsSalesKbn
	 * @param schGoodsName
	 * @param authTarget
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"goods_in_management_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"/*IF goodsSalesKbn != null*/AND goods_sales_kbn = /*goodsSalesKbn*/ /*END*/ " +
				"/*IF schGoodsName  != null*/AND (goods_name LIKE '%' || /*schGoodsName*/ || '%' OR goods_name_kana LIKE '%' || /*schGoodsName*/ || '%') /*END*/ " +
				"/*IF authTarget  != null*/AND goods_auth_target = CAST(/*authTarget*/ as boolean)/*END*/ "
	)
	@Arguments({ "companyCd", "officeCd", "goodsSalesKbn", "schGoodsName", "authTarget" })
	public int selectCountByOfficeCd(Integer companyCd, Integer officeCd, String goodsSalesKbn, String schGoodsName, String authTarget);

	/**
	 * 指定商品の有無取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(*) " +
			"FROM " +
				"goods_in_management_details " +
			"WHERE " +
				"company_cd		= /*companyCd*/ " +
				"AND office_cd	= /*officeCd*/ " +
				"/*IF goodsSalesKbn != null*/	AND goods_sales_kbn	= /*goodsSalesKbn*/	/*END*/ " +
				"/*IF goodsId  != null*/		AND goods_id 		= /*goodsId*/		/*END*/ ")
	@Arguments({ "companyCd", "officeCd", "goodsSalesKbn" , "goodsId" })
	public int getCountByGoods(Integer companyCd, Integer officeCd, String goodsSalesKbn, String goodsId);

	/**
	 * 指定商品の有無取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"goods_in_no " +
			"FROM " +
				"goods_in_management_details " +
			"WHERE " +
				"company_cd				= /*companyCd*/ " +
				"AND office_cd			= /*officeCd*/ " +
				"AND goods_sales_kbn	= /*goodsSalesKbn*/ " +
				"AND goods_id 			= /*goodsId*/ " +
				"AND goods_in_ope		= /*goodsInOpe*/ " +
				"/*IF orderGoodsCost != null*/ " +
					"AND order_goods_cost = /*orderGoodsCost*/ " +
				"--ELSE " +
					"AND order_goods_cost IS NULL " +
				"/*END*/")
	@Arguments({ "companyCd", "officeCd", "goodsSalesKbn" , "goodsId", "goodsInOpe", "orderGoodsCost"})
	public Integer getGoodsInNoByGoodsIndex(Integer companyCd, Integer officeCd, String goodsSalesKbn, String goodsId, Integer goodsInOpe, Double orderGoodsCost);

	/**
	 * 入庫数（予定）の加算
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param goodsSalesKbn
	 * @param goodsId
	 * @param goodsInOpe
	 * @param goodsMoveCntDelta
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"goods_in_management_details " +
			"SET " +
				"goods_in_result_cnt	= /*goodsInResultCnt*/, " +
				"goods_stockout_cnt		= /*goodsStockoutCnt*/, " +
				"goods_auth_target		= CAST(/*goodsAuthTarget*/ as boolean), " +
				"upd_user				= /*updUserId*/, " +
				"upd_date				= CURRENT_TIMESTAMP " +
			"WHERE " +
				"goods_in_no = /*goodsInNo*/ ")
	@Arguments( {				 "goodsInNo",		"goodsInResultCnt",		  "goodsStockoutCnt",	    "goodsAuthTarget",		"updUserId"})
	public int updateData(Integer goodsInNo, Integer goodsInResultCnt, Integer goodsStockoutCnt, Boolean goodsAuthTarget, String updUserId);

	/**
	 * 入庫数（予定）の加算
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param goodsSalesKbn
	 * @param goodsId
	 * @param goodsInOpe
	 * @param goodsMoveCntDelta
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"goods_in_management_details " +
			"SET " +
				"goods_in_plan_cnt = goods_in_plan_cnt + /*goodsInPlanCntDelta*/ " +
			"WHERE " +
				"company_cd				= /*companyCd*/ " +
				"AND office_cd			= /*officeCd*/ " +
				"AND goods_sales_kbn	= /*goodsSalesKbn*/ " +
				"AND goods_id 			= /*goodsId*/ " +
				"AND goods_in_ope		= /*goodsInOpe*/ " +
				"/*IF orderGoodsCost != null*/ " +
					"AND order_goods_cost = /*orderGoodsCost*/ " +
				"--ELSE " +
					"AND order_goods_cost IS NULL " +
			"/*END*/")
	@Arguments( {"companyCd", "officeCd", "goodsSalesKbn", "goodsId", "goodsInOpe", "goodsInPlanCntDelta", "orderGoodsCost"})
	public int updateGoodsInPlanCnt(Integer companyCd, Integer officeCd, String goodsSalesKbn, String goodsId, Integer goodsInOpe, Integer goodsInPlanCntDelta, Double orderGoodsCost);

	/**
	 * 承認モードの設定
	 * @param companyCd
	 * @param officeCd
	 * @param reqUserId
	 * @param authUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_in_management_details " +
			"SET " +
				"req_user		= /*reqUserId*/, " +
				"req_date		= CURRENT_TIMESTAMP, " +
				"auth_user		= /*authUserId*/, " +
				"auth_date		= null, " +
				"upd_protect	= TRUE, " +
				"upd_user		= /*reqUserId*/, " +
				"upd_date		= CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd		= /*companyCd*/ " +
				"AND office_cd	= /*officeCd*/ ")
	@Arguments({ "companyCd", "officeCd", "reqUserId", "authUserId"})
	public Integer updateSetAuthMode(Integer companyCd, Integer officeCd, String reqUserId, String authUserId);

	/**
	 * 承認モードの解除
	 * @param companyCd
	 * @param officeCd
	 * @param authUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_in_management_details " +
			"SET " +
				"req_user		= null, " +
				"req_date		= null, " +
				"auth_user		= null, " +
				"auth_date		= null, " +
				"upd_protect	= FALSE, " +
				"upd_user		= /*reqUserId*/, " +
				"upd_date		= CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd		= /*companyCd*/ " +
				"AND office_cd	= /*officeCd*/ " +
				"AND req_user	= /*reqUserId*/ ")
	@Arguments({ "companyCd", "officeCd", "reqUserId"})
	public Integer updateUnsetAuthMode(Integer companyCd, Integer officeCd, String reqUserId);

	/**
	 * 承認データの更新
	 * @param companyCd
	 * @param officeCd
	 * @param reqUserId
	 * @param authUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_in_management_details " +
			"SET " +
				"goods_in_result_sum	= goods_in_result_sum + goods_in_result_cnt, " +
				"goods_stockout_sum		= goods_stockout_sum  + goods_stockout_cnt, " +
				"goods_auth_target		= FALSE, " +
				"upd_user				= /*authUserId*/, " +
				"upd_date				= CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd				= /*companyCd*/ " +
				"AND office_cd			= /*officeCd*/ " +
				"AND auth_user			= /*authUserId*/ " +
				"AND goods_auth_target	= TRUE ")
	@Arguments({ "companyCd", "officeCd", "authUserId"})
	public Integer updateAuthData(Integer companyCd, Integer officeCd, String authUserId);

	/**
	 * 承認モードの確認
	 * @param companyCd
	 * @param officeCd
	 * @param reqUserId
	 * @param authUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_in_management_details " +
			"SET " +
				"goods_in_result_cnt	= 0, " +
				"goods_stockout_cnt		= 0, " +
				"auth_date				= CURRENT_TIMESTAMP, " +
				"upd_protect			= FALSE, " +
				"upd_user				= /*authUserId*/, " +
				"upd_date				= CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd		= /*companyCd*/ " +
				"AND office_cd	= /*officeCd*/ " +
				"AND auth_user	= /*authUserId*/ ")
	@Arguments({ "companyCd", "officeCd", "authUserId"})
	public Integer updateConfAuthMode(Integer companyCd, Integer officeCd, String authUserId);

	/**
	 * 店舗ごとのデータ取得
	 * @param companyCd
	 * @param officeCd
	 * @param goodsSalesKbn
	 * @param schGoodsName
	 * @param dispCntFrom
	 * @param dispCnt
	 * @param authTarget
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"goods_in_management_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"/*IF goodsSalesKbn != null*/AND goods_sales_kbn = /*goodsSalesKbn*/ /*END*/ " +
				"/*IF schGoodsName  != null*/AND (goods_name LIKE '%' || /*schGoodsName*/ || '%' OR goods_name_kana LIKE '%' || /*schGoodsName*/ || '%') /*END*/ " +
				"/*IF authTarget  != null*/AND goods_auth_target = CAST(/*authTarget*/ as boolean)/*END*/ " +
			"ORDER BY " +
				"reg_date DESC, " +
				"goods_name ASC, " +
				"goods_sales_kbn ASC, " +
				"goods_group ASC, " +
				"goods_id ASC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "companyCd", "officeCd", "goodsSalesKbn", "schGoodsName", "dispCntFrom", "dispCnt", "authTarget" })
	public List<GoodsInManagementDetailsDto> selectItemsByOfficeCd(
			Integer companyCd, Integer officeCd, String goodsSalesKbn, String schGoodsName, int dispCntFrom, int dispCnt, String authTarget);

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
				"goods_in_management_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND auth_user = /*authUserId*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND goods_auth_target = TRUE ")
	@Arguments({ "companyCd", "officeCd", "authUserId" })
	public List<GoodsInManagementDetailsDto> selectAuthDataList(Integer companyCd, Integer officeCd, String authUserId);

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
			"psat.schemaname=(select schemaname from pg_stat_user_tables where relname = 'goods_in_management_details') " +
			"AND psat.relname='goods_in_management_details' " +
			"AND psat.relid=pd.objoid " +
			"AND pd.objsubid<>0 " +
			"AND pd.objoid=pa.attrelid " +
			"AND pd.objsubid=pa.attnum " +
		"ORDER BY " +
			"pd.objsubid "
		)
	public List<Map<String, String>> getColumnInfo();

	/**
	 * 入庫完了商品（入庫残数ゼロ）の管理リストからの削除
	 * @return
	 */
	@Sql(
		"DELETE " +
		"FROM " +
			"goods_in_management_details " +
		"WHERE " +
			"company_cd				= /*companyCd*/ " +
			"AND office_cd			= /*officeCd*/ " +
			"AND goods_in_plan_cnt - (goods_in_result_sum + goods_stockout_sum) = 0 "
		)
	@Arguments({ "companyCd", "officeCd" })
	public int deleteGoodsInBackorderCntZeroItems(Integer companyCd, Integer officeCd);

	/**
	 * 1件データ取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"goods_in_management_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
			"ORDER BY " +
				"reg_date DESC " +
			"LIMIT 1 ")
	@Arguments({ "companyCd", "officeCd" })
	public GoodsInManagementDetailsDto selectItem(Integer companyCd, Integer officeCd);

	/**
	 * 入庫一覧CSV出力
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"SELECT * " +
		"FROM( " +
			"SELECT " +
				"TO_CHAR(gimd.goods_in_date, 'YYYY/MM/DD HH24:MI') AS goodsInDate " +								//日付
				",'注文'AS goodsInOpe " + 																			//事象
				",g.gds_public_goods_cd AS publicGoodsCd " +														//商品コード
				",gimd.goods_name AS goodsName " +																	//商品名
				",'1' AS kbn " +																					//区分(店販:1,業務:2)
				",o.of_name AS ofName " +																			//店舗名
				",COALESCE(gimd.goods_in_plan_cnt, 0) :: text AS goodsInPlanCnt " +									//発注数
				",COALESCE(gd.gdd_goods_cost, 0) :: text AS goodsCost " +											//単価
				",(COALESCE(gimd.goods_in_plan_cnt, 0) * COALESCE(gd.gdd_goods_cost, 0)) :: text AS orderValue " +	//発注額
				",translate(stk.tax_kbn, '012', '102') AS taxKbn " +												//税種別(税別:0,税込:1)
				",CASE WHEN g.gds_goods_tax_cd IS NULL THEN ctr.ctr_rate " +
				"      ELSE gt.goods_tax_rate " +
				" END :: text AS taxRate " +																		//消費税率
				",CASE WHEN stk.tax_kbn = '0' THEN " +																//外税
				"           CASE WHEN g.gds_goods_tax_cd IS NULL THEN " +
				"                     TRUNC(COALESCE(gimd.goods_in_plan_cnt, 0) * COALESCE(gd.gdd_goods_cost, 0) * ctr.ctr_rate / (100 + ctr.ctr_rate)) " +
				"                WHEN g.gds_goods_tax_cd IS NOT NULL THEN " +
				"                     TRUNC(COALESCE(gimd.goods_in_plan_cnt, 0) * COALESCE(gd.gdd_goods_cost, 0) * gt.goods_tax_rate / (100 + gt.goods_tax_rate)) " +
				"           END " +
				"      WHEN stk.tax_kbn = '1' THEN " +																//内税
				"           CASE WHEN g.gds_goods_tax_cd IS NULL THEN " +
				"                     TRUNC(COALESCE(gimd.goods_in_plan_cnt, 0) * COALESCE(gd.gdd_goods_cost, 0) * ctr.ctr_rate / 100) " +
				"                WHEN g.gds_goods_tax_cd IS NOT NULL THEN " +
				"                     TRUNC(COALESCE(gimd.goods_in_plan_cnt, 0) * COALESCE(gd.gdd_goods_cost, 0) * gt.goods_tax_rate / 100) " +
				"           END " +
				"      WHEN stk.tax_kbn = '2'  THEN 0 " +
				"      ELSE 0 " +
				" END :: text AS tax " +																			//消費税額 ※切捨て
				",o.of_sort_no " +
				",g.gds_goods_name_kana AS kana " +
				",gimd.goods_id " +
			"FROM goods_in_management_details gimd " +

			"LEFT JOIN office o " +
			"ON o.company_cd = gimd.company_cd " +
			"AND o.office_cd = gimd.office_cd " +

			"LEFT JOIN goods g " +
			"ON g.company_cd = gimd.company_cd " +
			"AND g.gds_goods_id = gimd.goods_id " +

			"LEFT JOIN goods_details gd " +
			"ON gd.company_cd = gimd.company_cd " +
			"AND gd.gdd_goods_id = gimd.goods_id " +
			"AND gd.office_cd = gimd.office_cd " +

			"LEFT JOIN sales_tax_kbn stk " +
			"ON stk.company_cd = gimd.company_cd " +
			"AND stk.office_cd = gimd.office_cd " +
			"AND stk.sales_kbn = translate(gimd.goods_sales_kbn, '123', '122') " +

			"LEFT JOIN goods_tax gt " +
			"ON gt.company_cd = g.company_cd " +
			"AND gt.goods_tax_cd = g.gds_goods_tax_cd " +

			"LEFT JOIN consumption_tax_rate ctr " +
			"ON ctr.company_cd = gimd.company_cd " +
			"AND date_trunc('day', gimd.goods_in_date) BETWEEN ctr.ctr_start_date AND ctr.ctr_end_date " +

			"WHERE gimd.company_cd = /*companyCd*/ " +
			"AND gimd.goods_in_ope = '11' " + //注文のみ
			"AND gimd.goods_sales_kbn = '2' " +
			"AND EXISTS ( " +
				"SELECT 1 " +
				"FROM tenpo_group_mapping tgm " +
				"WHERE tgm.company_cd = gimd.company_cd " +
				"AND tgm.office_cd = gimd.office_cd " +
				"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			") " +
			"UNION ALL " +
			"SELECT " +
				"TO_CHAR(gimd.goods_in_date, 'YYYY/MM/DD HH24:MI') AS goodsInDate " +								//日付
				",'注文'AS goodsInOpe " + 																			//事象
				",g.gw_public_goods_cd AS publicGoodsCd " +															//商品コード
				",gimd.goods_name AS goodsName " +																	//商品名
				",'2' AS kbn " +																					//区分(店販:1,業務:2)
				",o.of_name AS ofName " +																			//店舗名
				",COALESCE(gimd.goods_in_plan_cnt, 0) :: text AS goodsInPlanCnt " +									//発注数
				",COALESCE(gd.gwd_goods_cost, 0) :: text AS goodsCost " +											//単価
				",(COALESCE(gimd.goods_in_plan_cnt, 0) * COALESCE(gd.gwd_goods_cost, 0)) :: text AS orderValue " +	//発注額
				",translate(stk.tax_kbn, '012', '102') AS taxKbn " +												//税種別(税別:0,税込:1)
				",ctr.ctr_rate :: text AS taxRate " +																//消費税率
				",CASE WHEN stk.tax_kbn = '0' THEN " +																//外税
				"             TRUNC(COALESCE(gimd.goods_in_plan_cnt, 0) * COALESCE(gd.gwd_goods_cost, 0) * ctr.ctr_rate / (100 + ctr.ctr_rate)) " +
				"      WHEN stk.tax_kbn = '1' THEN " +																//内税
				"             TRUNC(COALESCE(gimd.goods_in_plan_cnt, 0) * COALESCE(gd.gwd_goods_cost, 0) * ctr.ctr_rate / 100) " +
				"      WHEN stk.tax_kbn = '2'  THEN 0 " +
				"      ELSE 0 " +
				" END :: text AS tax " +																			//消費税額 ※切捨て
				",o.of_sort_no " +
				",g.gw_goods_work_name_kana AS kana " +
				",gimd.goods_id " +
			"FROM goods_in_management_details gimd " +

			"LEFT JOIN office o " +
			"ON o.company_cd = gimd.company_cd " +
			"AND o.office_cd = gimd.office_cd " +

			"LEFT JOIN goods_work g " +
			"ON g.company_cd = gimd.company_cd " +
			"AND g.gw_goods_work_id = gimd.goods_id " +

			"LEFT JOIN goods_work_details gd " +
			"ON gd.company_cd = gimd.company_cd " +
			"AND gd.gwd_goods_work_id = gimd.goods_id " +
			"AND gd.office_cd = gimd.office_cd " +

			"LEFT JOIN sales_tax_kbn stk " +
			"ON stk.company_cd = gimd.company_cd " +
			"AND stk.office_cd = gimd.office_cd " +
			"AND stk.sales_kbn = translate(gimd.goods_sales_kbn, '123', '122') " +

			"LEFT JOIN consumption_tax_rate ctr " +
			"ON ctr.company_cd = gimd.company_cd " +
			"AND date_trunc('day', gimd.goods_in_date) BETWEEN ctr.ctr_start_date AND ctr.ctr_end_date " +

			"WHERE gimd.company_cd = /*companyCd*/ " +
			"AND gimd.goods_in_ope = '11' " + //注文のみ
			"AND gimd.goods_sales_kbn = '3' " +
			"AND EXISTS ( " +
				"SELECT 1 " +
				"FROM tenpo_group_mapping tgm " +
				"WHERE tgm.company_cd = gimd.company_cd " +
				"AND tgm.office_cd = gimd.office_cd " +
				"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			") " +
		") a " +
		"ORDER BY of_sort_no, goodsInDate DESC, publicGoodsCd, kana, kbn, goods_id "
	)
	@Arguments({ "companyCd", "tenpoGroupNo" })
	public List<Map<String, String>> selectInCsv(Integer companyCd, String tenpoGroupNo);

	/**
	 * 入庫NOシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('goods_in_management_details_goods_in_no_seq') AS SEQ")
	public Integer getCurrvalGoodsInNoSeq();

	/**
	 * 入庫数（予定）更新
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param goodsInNo
	 * @param goodsInPlanCnt
	 * @param userId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_in_management_details " +
			"SET " +
				"goods_in_plan_cnt = /*goodsInPlanCnt*/, " +
				"upd_user = /*userId*/, " +
				"upd_date = current_timestamp " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND goods_in_no = /*goodsInNo*/ ")
	@Arguments({"companyCd", "officeCd", "termId", "goodsInNo", "goodsInPlanCnt", "userId"})
	public int updateGoodsInPlanCntById(Integer companyCd, Integer officeCd, String termId, Integer goodsInNo, Integer goodsInPlanCnt, String userId);

	/**
	 * 主キーで取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param goodsInNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"goods_in_management_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND goods_in_no = /*goodsInNo*/ ")
	@Arguments({"companyCd", "officeCd", "termId", "goodsInNo"})
	public GoodsInManagementDetailsDto selectById(Integer companyCd, Integer officeCd, String termId, Integer goodsInNo);

}
