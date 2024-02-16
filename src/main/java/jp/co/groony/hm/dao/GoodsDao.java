/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/dao/GoodsDao.java,v 1.24 2010/07/22 09:52:10 anzawa Exp $
 * VERSION   : $Revision: 1.24 $
 * DATE      : $Date: 2010/07/22 09:52:10 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDto;

/**
 * 商品テーブルDAO
 * @author T.Anzawa
 */
@S2Dao(bean=GoodsDto.class)
public interface GoodsDao {

	/**
	 * @return
	 */
	public GoodsDto[] selectAll();

	/**
	 *
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "goodsId"})
	public GoodsDto selectById(Integer companyCd, String goodsId);

	/**
	 * 商品管理 更新用
	 * @return
	 */
	@Sql(
        "SELECT " +
        "	*, " +
        "	(SELECT goods_group_name FROM goods_group WHERE company_cd = g.company_cd AND goods_group = g.gds_goods_group) AS gdsGoodsGroupName, " +
        "	(SELECT tenpo_group_name FROM tenpo_group WHERE tenpo_group_no = g.tenpo_group_no ) AS tenpoGroupName, " +
        "	(SELECT item_name FROM hanyou_mast WHERE hanyou_cd = '0000000096' AND item_cd = g.gds_sales_kbn ) AS gdsSalesKbnName, " +
        "	gs.section_cd, gs.section_name " +
        "FROM goods g " +
        "left outer join goods_group gg " +
        "on (gg.company_cd = g.company_cd and gg.goods_group = g.gds_goods_group) " +
        "left outer join goods_section gs " +
        "on (gs.section_cd = gg.section_cd) " +
        "WHERE " +
        "	g.company_cd = /*companyCd*/1 AND g.gds_goods_id = /*goodsId*/1 "
        )
	@Arguments( { "companyCd", "goodsId"})
	public GoodsDto selectGoodsForUpdate(Integer companyCd, String goodsId);

	/**
	 * 商品金額、価格入力フラグ、ポイント区分、手動設定ポイント、ポイント区分名称付き（一括設定の場合のみ有効）
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "goodsId"})
	public GoodsDto selectById2(Integer companyCd, String goodsId);

	/**
	 * 売上データから商品データ取得（過去の商品用）
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	sad.sad_goods_id AS sadGoodsId," +
			"	sad_goods_name AS gdsGoodsName " +
			"FROM " +
			"	sales_details sad " +
			"WHERE " +
			"	sad.company_cd = /*companyCd*/ " +
			"	AND sad.sad_goods_id = /*goodsId*/ " +
			"ORDER BY sad.reg_date DESC " +
			"LIMIT 1 "
			)
	@Arguments( { "companyCd", "goodsId" } )
	public GoodsDto selectSalGdsById( Integer companyCd, String goodsId );


	/**
	 * 会社コードで取得
	 */
	@SqlFile
	@Arguments( { "companyCd" })
	public List<GoodsDto> selByCompanyCd(Integer companyCd);

	/**
	 * 会社コードで取得
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"goods g " +
			"WHERE " +
				"g.company_cd = /*companyCd*/ " +
			"AND g.gds_goods_group = /*gdsGoodsGroup*/ "
			)
	@Arguments( { "companyCd", "gdsGoodsGroup" })
	public List<GoodsDto> selByGdsGoodsGroup(Integer companyCd, String gdsGoodsGroup);

	/**
	 * 会社コード、商品グループ、売上区分で取得（サービス表示の商品のみ）
	 */
	@Sql(
			"SELECT " +
				"* " +
				",CASE WHEN stk.tax_kbn = '1' THEN  " +																//税抜
				"	             TRUNC(COALESCE(gd.gdd_goods_price, 0) * ctr.ctr_rate / 100)  " +
				"	      ELSE 0  " +
				"	 END :: text AS tax " +
				",gd.gdd_price_input_flg " +
			"FROM " +
				"goods g " +
			"LEFT OUTER JOIN " +
			"    goods_details gd " +
			"ON  g.gds_goods_id = gd.gdd_goods_id " +
			"LEFT JOIN " +
				"consumption_tax_rate ctr  " +
			"ON ctr.company_cd = g.company_cd  " +

			"INNER JOIN sales_tax_kbn stk  " +
			"ON stk.company_cd = g.company_cd  " +
			"AND stk.office_cd = /*officeCd*/  " +
			"AND stk.sales_kbn = g.gds_sales_kbn  " +

			"WHERE " +
				"g.company_cd = /*companyCd*/ " +
			"AND g.gds_goods_group = /*goodsGroup*/ " +
			"AND g.gds_sales_kbn = /*salesKbn*/ " +
			"AND (" +
			"        (" +
			"            g.gds_service_disp_flg = '0'" +
			"        and g.gds_service_disp_kbn = true" +
			"        )" +
			"    or  (" +
			"            g.gds_service_disp_flg = '1'" +
			"        and gd.gdd_livemembers_exclude_shop = true" +
			"        )" +
			"    ) " +
			"AND gd.office_cd = /*officeCd*/ " +
			"and to_char(COALESCE(ctr_end_date, '2999-01-01 00:00:00'), 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') " +
			"and to_char(ctr_start_date, 'yyyymmdd') <= to_char(current_timestamp, 'yyyymmdd') " +
			"ORDER BY g.gds_goods_name_kana, g.gds_goods_name, gds_goods_id "
			)
	@Arguments( { "companyCd", "goodsGroup", "salesKbn", "officeCd" })
	public List<GoodsDto> selByGoodsGroupAndSalesKbnServiceDisp(Integer companyCd, String goodsGroup, String salesKbn, Integer officeCd);

	/** OMGカスタマイズ オプション商品以外の商品を取得
	 * 会社コード、商品グループ、売上区分で取得（サービス表示の商品のみ）
	 *
	 */
	@Sql(
			"SELECT " +
			"g.* " +
			", gd.gdd_last_reservation_time " +
			", gd.gdd_price_input_flg " +
			"FROM " +
				"goods g " +
			"LEFT JOIN " +
				"goods_option_mapping gom " +
			"ON " +
				"g.gds_goods_id = gom.opt_goods_id " +
			"LEFT OUTER JOIN " +
			"    goods_details gd " +
			"ON  g.gds_goods_id = gd.gdd_goods_id " +
			"WHERE " +
				"g.company_cd = /*companyCd*/ " +
			"AND g.gds_goods_group = /*goodsGroup*/ " +
			"AND g.gds_sales_kbn = /*salesKbn*/ " +
			"AND (" +
			"        (" +
			"            g.gds_service_disp_flg = '0'" +
			"        and g.gds_service_disp_kbn = true" +
			"        )" +
			"    or  (" +
			"            g.gds_service_disp_flg = '1'" +
			"        and gd.gdd_livemembers_exclude_shop = true" +
			"        )" +
			"    ) " +
			"AND gom.opt_goods_id IS NULL " +
			"AND gd.office_cd = /*officeCd*/ " +
			"ORDER BY g.gds_goods_name_kana, g.gds_goods_name, g.gds_goods_id "
		)
	@Arguments( { "companyCd", "goodsGroup", "salesKbn", "officeCd" })
	public List<GoodsDto> selByGoodsGroupAndSalesKbnServiceDisp_ignoreOption(Integer companyCd, String goodsGroup, String salesKbn, Integer officeCd);
	// OMGカスタマイズ


	/** OMGカスタマイズ
	 * 会社コード、商品グループ、売上区分で取得（サービス表示の商品のみ）
	 * 引数で受け取った商品IDに紐付くオプション商品のみ取得する
	 */
	@Sql(
			"SELECT " +
			"g.* " +
			", gd.gdd_last_reservation_time " +
			", gd.gdd_price_input_flg " +
			"FROM " +
				"goods g " +

			"left outer join goods_details gd on (gd.company_cd = g.company_cd and gd.office_cd = /*officeCd*/ and gd.gdd_goods_id = g.gds_goods_id) " +

			"INNER JOIN " +
				"(" +
					"SELECT " +
					"DISTINCT gds_goods_id " +
					"FROM " +
						"goods gg " +
					"INNER JOIN " +
						"goods_option_mapping gom " +
					"ON " +
						"gg.gds_goods_id = gom.opt_goods_id " +
						"AND gg.company_cd = gom.company_cd " +
					"WHERE " +
						"gg.company_cd = /*companyCd*/ " +
						"AND gg.gds_goods_group = /*goodsGroup*/ " +
						"AND gg.gds_sales_kbn = /*salesKbn*/ " +
						"AND gg.gds_service_disp_kbn = true " +
						"AND gom.rlt_goods_id in /*goodsIDList*/(1) " +
				") " + "tmp " +
			"ON " +
			"g.gds_goods_id = tmp.gds_goods_id " +
			"AND g.company_cd = /*companyCd*/ " +
			"ORDER BY g.gds_goods_name_kana, g.gds_goods_name, g.gds_goods_id "
			)
	@Arguments( { "companyCd", "goodsGroup", "salesKbn","goodsIdList", "officeCd" })
	public List<GoodsDto> selByGoodsGroupAndSalesKbnServiceDispAndGoodsID(Integer companyCd, String goodsGroup, String salesKbn, List<String> goodsIdList, Integer officeCd);

	/**
	 * 商品グループコードで件数取得
	 */
	@Sql("SELECT count(1) FROM goods WHERE company_cd = /*companyCd*/1 AND gds_goods_group = /*gdsGoodsGroup*/'1'")
	@Arguments( { "companyCd", "gdsGoodsGroup" })
	public int selCntByGgrp(Integer companyCd, String gdsGoodsGroup);

	/**
	 * 商品グループ内指定商品チェック
	 * @param companyCd 			[必須] 会社コード
	 * @param companyCd 			[必須] 店舗グループ
	 * @param schGoodsGroup			[任意]　商品グループID　null：全商品グループ指定
	 * @param gdsGoodsId			[必須]　商品ＩＤ
	 * @return 商品存在する：1　存在しない：0
	 */
	@Sql(
		"SELECT " +
			"count(1) " +
		"FROM " +
			"goods gs " +
		"INNER JOIN " +
			"tenpo_group_mapping tgm " +
		"ON " +
			"gs.tenpo_group_no = tgm.tenpo_group_no " +
		"WHERE " +
			"gs.company_cd = /*companyCd*/ " +
		"AND " +
			"tgm.office_cd = /*officeCd*/ " +
			" /*IF gdsGoodsGroup!=null && gdsGoodsGroup!='' */ AND gs.gds_goods_group = /*gdsGoodsGroup*/ /*END*/" +
			" AND gs.gds_goods_id = /*gdsGoodsId*/ "
		)
	@Arguments( { "companyCd", "officeCd", "gdsGoodsGroup", "gdsGoodsId" } )
	public int selCheckGroupByGoodsId(Integer companyCd, Integer officeCd, String gdsGoodsGroup, String gdsGoodsId);

	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@SqlFile
	@Arguments( {"skey"})
	public int selCntBySchKey(GoodsSKey skey);

	/**
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@SqlFile
	@Arguments( { "skey", "sortType", "dispCntFrom", "dispCnt" })
	public List<GoodsDto> selPageBySchKey(GoodsSKey skey, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 商品名によるデータ件数取得
	 * @return
	 */
	@Sql("SELECT count(1) FROM goods WHERE company_cd = /*companyCd*/ AND gds_goods_name = /*goodsName*/ AND gds_goods_group = /*goodsGroup*/ ")
	@Arguments( {"companyCd", "goodsName","goodsGroup"})
	public int selCntByGoodsName(Integer companyCd, String goodsName,String goodsGroup);

	/**
	 * 商品名によるデータ取得取得
	 * ※論理的に1レコードのみが取得される。
	 * @return
	 */
	@Sql("SELECT * FROM goods WHERE company_cd = /*companyCd*/ AND gds_goods_name = /*goodsName*/")
	@Arguments( {"companyCd", "goodsName"})
	public GoodsDto selByGoodsName(Integer companyCd, String goodsName);

	/**
	 * 商品名によるデータ取得取得
	 * ※論理的に1レコードのみが取得される。
	 * @return
	 */
	@Sql("SELECT * FROM goods WHERE company_cd = /*companyCd*/ AND TRANSLATE(gds_goods_name, '　 ', '') = TRANSLATE(/*goodsName*/, '　 ', '')")
	@Arguments( {"companyCd", "goodsName"})
	public GoodsDto selByGoodsName2(Integer companyCd, String goodsName);

	/**
	 * HPBクーポン名によるデータ取得取得
	 * ※論理的に1レコードのみが取得される。
	 * @return
	 */
	@Sql("SELECT * FROM goods WHERE company_cd = /*companyCd*/ AND TRANSLATE(hpb_coupon_name, '　 ', '') = TRANSLATE(/*hpbCouponName*/, '　 ', '')")
	@Arguments( {"companyCd", "hpbCouponName"})
	public GoodsDto selByHpbCouponName(Integer companyCd, String hpbCouponName);

	/**
	 * 商品リスト取得
	 * @param companyCd 			[必須]	会社コード
	 * @param schGoodsGroup			[任意]　商品グループID
	 * @param cutSalGdsNameSize		[任意]　商品名のカットサイズ
	 * @return 商品リスト 商品グループ表示順 + 商品カナ昇順
	 */
	@Sql("SELECT " +
			"gs.*, " +
			"/*IF cutGdsGoodsNameSize!=null */ " +
			"CASE WHEN /*cutGdsGoodsNameSize*/15 < CHAR_LENGTH( gs.gds_goods_name ) " +
			"     THEN SUBSTR( gs.gds_goods_name,1,/*cutGdsGoodsNameSize*/15) || '...' " +
			"     ELSE COALESCE(gs.gds_goods_name, '　') " +
			"END AS gdsCutGoodsNameDsp, " +
			"/*END*/" +
			"gg.goods_group_name AS gdsGoodsGroupName " +
		"FROM " +
			"goods gs " +
		"LEFT OUTER JOIN " +
			"goods_group gg " +
		"ON " +
			"gs.company_cd = gg.company_cd " +
		"AND " +
			"gs.gds_goods_group = gg.goods_group " +
		"INNER JOIN " +
			"tenpo_group_mapping tgm " +
		"ON " +
			"gs.tenpo_group_no = tgm.tenpo_group_no " +
		"WHERE " +
			"gs.company_cd = /*companyCd*/ " +
		"AND " +
			"tgm.office_cd = /*officeCd*/ " +
			"/*IF schGoodsGroup!=null && schGoodsGroup!='' */ AND gg.goods_group = /*schGoodsGroup*/ /*END*/" +
		"ORDER BY gg.dsp_order ASC , gs.gds_goods_name_kana ASC , gs.gds_goods_id ASC ")
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "cutGdsGoodsNameSize" })
	public List<GoodsDto> selectByGgrpNameCut(Integer companyCd, Integer officeCd, String schGoodsGroup, Integer cutGdsGoodsNameSize );

	/**
	 * 商品リスト取得(過去の商品)
	 * @param companyCd 			[必須]	会社コード
	 * @param cutSalGdsNameSize		[任意]　商品名のカットサイズ
	 * @return 商品リスト 商品グループ表示順 + 商品カナ昇順
	 */
	@Sql("SELECT " +
			"gop1.gds_goods_id as gdsGoodsId, " +
			"/*IF cutGdsGoodsNameSize!=null */ CASE WHEN /*cutGdsGoodsNameSize*/ < CHAR_LENGTH( gop1.gds_goods_name ) THEN SUBSTR( gop1.gds_goods_name,1,/*cutGdsGoodsNameSize*/) || '...' ELSE COALESCE(gop1.gds_goods_name, '　') END AS gdsCutGoodsNameDsp, /*END*/" +
			"gop1.gds_goods_name as gdsGoodsName " +
		"FROM  " +
			"goods_of_period gop1 " +
		"INNER JOIN ( " +
			"SELECT company_cd, gds_goods_id, MAX(op_start_date) AS op_start_date " +
			"FROM goods_of_period " +
			"WHERE company_cd = /*companyCd*/ " +
			"GROUP BY company_cd, gds_goods_id ) gop2 " +
		"ON gop1.company_cd = gop2.company_cd " +
		"AND gop1.gds_goods_id = gop2.gds_goods_id " +
		"AND gop1.op_start_date = gop2.op_start_date " +
		"AND to_char(gop1.op_end_date, 'YYYYMMDD') <> '99991231' " +

		// 2010/10/27 hamada add start
		// 過去の商品を取得する際にofficeCdを見ていなかったため追加
		"INNER JOIN " +
			"tenpo_group_mapping tgm " +
		"ON gop1.company_cd = tgm.company_cd " +
		"AND gop1.tenpo_group_no = tgm.tenpo_group_no " +
		"WHERE tgm.office_cd = /*officeCd*/ " +
		// end
		"ORDER BY gdsGoodsName ASC , gdsGoodsId ASC ")
	@Arguments( { "companyCd", "officeCd", "cutGdsGoodsNameSize" })
	public List<GoodsDto> selectByGgrpNameCutByOld(Integer companyCd, Integer officeCd , Integer cutGdsGoodsNameSize );

	/**
	 * 商品リスト取得（店舗、商品グループ指定）
	 * @param companyCd 			[必須]	会社コード
	 * @param officeCd 				[必須]	オフィスコード
	 * @param schGoodsGroup			[必須]　商品グループID
	 * @return 商品リスト 商品カナ昇順
	 */
	@Sql(	"SELECT " +
				"gs.*, COALESCE(gd.working_hours, gg.working_hours) AS workingHours " +
			"FROM " +
				"goods gs " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"gs.tenpo_group_no = tgm.tenpo_group_no " +
			"INNER JOIN " +
				"goods_details gd " +
			"ON " +
				"gs.company_cd = gd.company_cd " +
			"AND " +
				"gs.gds_goods_id = gd.gdd_goods_id " +
			"AND " +
				"tgm.office_cd = gd.office_cd " +
			"LEFT JOIN " +
				"goods_group gg " +
			"ON " +
				"gs.company_cd = gg.company_cd " +
			"AND " +
				"gs.gds_goods_group = gg.goods_group " +
			"WHERE " +
				"gs.company_cd = /*companyCd*/ " +
				"AND gs.gds_goods_group = /*schGoodsGroup*/ " +
				"AND tgm.office_cd = /*officeCd*/ " +
			"ORDER BY " +
				"gs.gds_goods_name_kana ASC, " +
				"gs.gds_goods_id ASC "
				)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup" })
	public List<GoodsDto> selectByGoodsGroup(Integer companyCd, Integer officeCd, String schGoodsGroup);

	/**
	 * 商品リスト取得（店舗、商品グループ指定）
	 * @param companyCd 			[必須]	会社コード
	 * @param officeCd 				[必須]	オフィスコード
	 * @param schGoodsGroup			[必須]　商品グループID
	 * @param salesKbn			[必須]　売上区分
	 * @return 商品リスト 商品カナ昇順
	 */
	@Sql(	"SELECT " +
				"gs.* " +
			"FROM " +
				"goods gs " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"gs.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE " +
				"gs.company_cd = /*companyCd*/ " +
				"AND gs.gds_goods_group = /*schGoodsGroup*/ " +
				"AND gs.gds_sales_kbn = /*salesKbn*/ " +
				"AND tgm.office_cd = /*officeCd*/ " +
			"ORDER BY " +
				"gs.gds_goods_name_kana ASC, " +
				"gs.gds_goods_id ASC "
				)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "salesKbn" })
	public List<GoodsDto> selectByGoodsGroupAndSalesKbn(Integer companyCd, Integer officeCd, String schGoodsGroup, String salesKbn);

	/**
	 * 店販用商品リストの取得
	 * @param companyCd
	 * @param salesKbn
	 * @return
	 */
	@Sql(	"SELECT * FROM goods " +
			"WHERE company_cd = /*companyCd*/ AND gds_sales_kbn = /*salesKbn*/ AND tenpo_group_no = /*tenpoGroupNo*/ " +
			"ORDER BY gds_goods_name ASC, gds_goods_id ASC")
	@Arguments( {"companyCd", "salesKbn", "tenpoGroupNo", "goodsGroup"})
	public List<GoodsDto> selectGoodsSellList(Integer companyCd, String salesKbn, Integer tenpoGroupNo);

	/**
	 * 商品リスト取得
	 * @param companyCd 			[必須] 会社コード
	 * @param officeCd 				[必須] オフィスコード
	 * @param schGoodsGroup			[任意]　商品グループID
	 * @return 商品リスト 商品カナ昇順
	 */
	@Sql("SELECT " +
			"COUNT(1) " +
		"FROM " +
			"goods gs " +
		"LEFT OUTER JOIN " +
			"goods_group gg " +
		"ON " +
			"gs.company_cd = gg.company_cd " +
		"AND " +
			"gs.gds_goods_group = gg.goods_group " +
		"INNER JOIN " +
			"tenpo_group_mapping tgm " +
		"ON " +
			"gs.tenpo_group_no = tgm.tenpo_group_no " +
		"WHERE " +
			"gs.company_cd = /*companyCd*/ " +
		"AND " +
			"tgm.office_cd = /*officeCd*/ " +
		"/*IF schGoodsGroup!=null && schGoodsGroup!='' */ AND gg.goods_group = /*schGoodsGroup*/ /*END*/")
	@Arguments({ "companyCd", "officeCd", "schGoodsGroup" })
	public Integer selectCountByGoodsGroup(Integer companyCd, Integer officeCd, String schGoodsGroup);

//	/**
//	 * 商品リスト取得
//	 * @param companyCd 			[必須] 会社コード
//	 * @param officeCd 				[必須] オフィスコード
//	 * @param schGoodsGroup			[任意]　商品グループID
//	 * @return 商品リスト 商品カナ昇順
//	 */
//	@Sql("SELECT " +
//			"gs.* " +
//		"FROM " +
//			"goods gs " +
//		"LEFT OUTER JOIN " +
//			"goods_group gg " +
//		"ON " +
//			"gs.company_cd = gg.company_cd " +
//		"AND " +
//			"gs.gds_goods_group = gg.goods_group " +
//		"INNER JOIN " +
//			"tenpo_group_mapping tgm " +
//		"ON " +
//			"gs.tenpo_group_no = tgm.tenpo_group_no " +
//		"WHERE " +
//			"gs.company_cd = /*companyCd*/ " +
//		"AND " +
//			"tgm.office_cd = /*officeCd*/ " +
//			"/*IF schGoodsGroup!=null && schGoodsGroup!='' */ AND gg.goods_group = /*schGoodsGroup*/ /*END*/" +
//		"ORDER BY gg.dsp_order ASC , gs.gds_goods_name_kana ASC , gs.gds_goods_id ASC " +
//		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
//	@Arguments({ "companyCd", "officeCd", "schGoodsGroup", "dispCntFrom", "dispCnt" })
//	public List<GoodsDto> selectByGoodsGroup2(
//			Integer companyCd, Integer officeCd, String schGoodsGroup, Integer dispCntFrom, Integer dispCnt);

	/**
	 * 最大または最小売上商品取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param maxFlag
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
			"SELECT " +
				"gds.* " +
			"FROM ( " +
				"SELECT " +
					"DISTINCT ON(gop.company_cd,gop.gds_goods_id) " +
					"gop.company_cd, " +
					"gop.gds_goods_group, " +
					"gop.gds_goods_name, " +
					"gop.gds_goods_name_kana, " +
					"gop.gds_goods_kashira, " +
					"gop.gds_goods_image, " +
					"gop.reg_user, " +
					"gop.reg_date, " +
					"gop.upd_user, " +
					"gop.upd_date, " +
					"gop.gds_recomend_flg, " +
					"gop.gds_goods_id, " +
					"gop.tenpo_group_no, " +
					"gop.gds_goods_price_flg, " +
					"gop.gds_point_flg, " +
					"gop.gds_sale_flg, " +
					"gop.gds_timesale_flg " +
				"FROM " +
					"goods_of_period gop " +
				"WHERE " +
					"gop.company_cd = /*companyCd*/ " +
					"AND to_char(cast(/*startDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') < to_char(gop.op_end_date,'" + HmConst.FORMAT_YYYYMMDD + "')  " +
					"AND to_char(cast(/*endDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') >= to_char(gop.op_start_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
				"ORDER BY " +
					"gop.company_cd ASC,gop.gds_goods_id ASC,gop.op_start_date DESC " +
			") gds " +
			"LEFT JOIN ( " +
				"SELECT " +
					"sad.sad_goods_id,SUM(sad.sad_goods_total) AS total " +
				"FROM " +
					"sales sal " +
				"INNER JOIN " +
					"sales_details sad " +
				"ON " +
					"sad.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = sad.office_cd " +
					"AND sal.sales_no = sad.sales_no " +
					"AND sal.sal_term_id = sad.sad_term_id " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' " +
					"AND to_char(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') BETWEEN " +
							"to_char(cast(/*startDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') " +
							"AND to_char(cast(/*endDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND sal.office_cd = tgm.office_cd " +
					") " +
				"GROUP BY " +
					"sad.sad_goods_id " +
			") salsad " +
			"ON " +
				"gds.gds_goods_id = salsad.sad_goods_id " +
			"ORDER BY " +
				"COALESCE(salsad.total,0) /*IF maxFlag*/DESC--ELSEASC/*END*/, " +
				"gds.gds_goods_id ASC " +
			"LIMIT 1 " +
			"OFFSET 0 "
			)
	@Arguments({ "companyCd", "tenpoGroupNo", "maxFlag", "startDate", "endDate" })
	public GoodsDto selectGoodsMaxMin(Integer companyCd,Integer tenpoGroupNo,boolean maxFlag,Timestamp startDate,Timestamp endDate);

	/**
	 * レコメンド分析の1位の商品を取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param gdsTenpoGroupNo
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(	"SELECT " +
				"gds.* " +
			"FROM " +
				"goods gds " +
			"LEFT JOIN ( " +
				"SELECT " +
					"sad.sad_goods_id,SUM(sad.sad_amount) AS amount " +
				"FROM " +
					"sales sal " +
				"INNER JOIN " +
					"sales_details sad " +
				"ON " +
					"sad.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = sad.office_cd " +
					"AND sal.sales_no = sad.sales_no " +
					"AND sal.sal_term_id = sad.sad_term_id " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' " +
					"AND sal.sal_open_date BETWEEN cast(/*startDate*/ AS timestamp) AND cast(/*endDate*/ AS timestamp) " +
					"AND sal.sal_consumer_kbn = /*consumerKbn*/ " +
					"AND EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND sal.office_cd = tgm.office_cd " +
					") " +
				"GROUP BY " +
					"sad.sad_goods_id " +
			") salsad " +
			"ON " +
				"gds.gds_goods_id = salsad.sad_goods_id " +
			"WHERE " +
				"gds.company_cd = /*companyCd*/ " +
				"AND gds.tenpo_group_no IN /*gdsTenpoGroupNo*/('1') " +
				"AND COALESCE(salsad.amount,0) > 0 " +
			"ORDER BY " +
				"COALESCE(salsad.amount,0) DESC, " +
				"gds.gds_goods_id ASC " +
			"LIMIT 1 " +
			"OFFSET 0 "
			)
	@Arguments({ "companyCd", "tenpoGroupNo", "gdsTenpoGroupNo", "startDate", "endDate", "consumerKbn" })
	public GoodsDto selectRecommendFirst(Integer companyCd,Integer tenpoGroupNo,List<Integer> gdsTenpoGroupNo,Timestamp startDate,Timestamp endDate,String consumerKbn);


	/**
	 * @param dto
	 * @return
	 */
	public int insert(GoodsDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(GoodsDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int updateList(List<GoodsDto> list);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(GoodsDto dto);

	/**
	 * 会社コードによる削除
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"goods " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments( {"companyCd"})
	public int deleteByCompanyCd(Integer companyCd);

	/**
	 * 商品IDシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('goods_gds_goods_id_seq') AS SEQ")
	public String getCurrvalGoodsIdSeq();

	/**
	 * 商品IDシーケンスネクスト取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('goods_gds_goods_id_seq') AS SEQ")
	public String getNextvalGoodsIdSeq();

	/**
	 * ECサイトでの商品（ログインしている場合）
	 * 顧客が所属している顧客グループで金額が設定されている商品
	 * 金額は顧客グループで登録されているうち、最安値を使う
	 */
	public static final String GOODS_EC_SQL_STR =
            "FROM " +
            "( " +
            "select g.*, " +
            "gd.gdd_goods_price, " +
            "gd.gdd_point_kbn, " +
            "gd.gdd_manual_point " +
            "from goods g " +
            "inner join tenpo_group_mapping tgm on (g.company_cd = /*companyCd*/ and tgm.office_cd = /*officeCd*/ and g.tenpo_group_no = tgm.tenpo_group_no) " +
            "left join goods_details gd on (g.company_cd = gd.company_cd and g.gds_goods_id = gd.gdd_goods_id and tgm.office_cd = gd.office_cd) " +
            "where g.gds_kokyaku_grp_amount_flg = true " +
            "and g.gds_sales_kbn = '2' " +
            ") g, " +
            "( " +
            "select gg.goods_group as goods_group, gg.goods_group_name as goods_group_name from goods_group gg inner join tenpo_group_mapping tgm on (gg.tenpo_group_no = tgm.tenpo_group_no) " +
            "where gg.company_cd = /*companyCd*/ " +
            "and tgm.office_cd = /*officeCd*/ " +
            ") gdg, " +
            "( " +
            "select ga.kga_goods_id as kga_goods_id, min(ga.kga_goods_price) as kga_goods_price " +
            "from kokyaku_group_goods_amount ga, kokyaku_kanri_group_link gl " +
            "where ga.company_cd = /*companyCd*/ " +
            "and gl.kokyaku_cd = /*kokyakuCd*/ " +
            "and ga.kokyaku_group_code = gl.kokyaku_group_code " +
            "group by ga.kga_goods_id " +
            ") gda, " +
            "( " +
            "select ga.kga_goods_id as kga_goods_id, " +
            "case when count(case when ga.kga_postage_free_flg = true then 1 else null end) > 0 then true else false end as kga_postage_free_flg " +
            "from kokyaku_group_goods_amount ga, kokyaku_kanri_group_link gl " +
            "where ga.company_cd = /*companyCd*/ " +
            "and gl.kokyaku_cd = /*kokyakuCd*/ " +
            "and ga.kokyaku_group_code = gl.kokyaku_group_code " +
            "group by ga.kga_goods_id " +
            ") gdp " +
            "where " +
            "g.gds_goods_group = gdg.goods_group " +
            "and g.gds_goods_id = gda.kga_goods_id " +
            "and g.gds_goods_id = gdp.kga_goods_id " +
            "/*IF goodsGroup!=null*/and gdg.goods_group = /*goodsGroup*/ /*END*/ " +
            "/*IF searchKeyWord!=null*/and (g.gds_goods_name like '%' || /*searchKeyWord*/ || '%' or g.gds_goods_text like '%' || /*searchKeyWord*/ || '%') /*END*/";

	/**
	 * ECサイトでの商品（ログインしてない場合）
	 * ECサイトのデフォルト顧客グループ（kokyaku_kanri_group.ec_new_kokyaku_attache_flgがtrue）で金額が登録されている商品が対象
	 */
	public static final String NO_LOGIN_GOODS_EC_SQL_STR =
            "FROM " +
            "( " +
            "select g.*, " +
            "gd.gdd_goods_price, " +
            "gd.gdd_point_kbn, " +
            "gd.gdd_manual_point " +
            "from goods g " +
            "inner join tenpo_group_mapping tgm on (g.company_cd = /*companyCd*/ and tgm.office_cd = /*officeCd*/ and g.tenpo_group_no = tgm.tenpo_group_no) " +
            "left join goods_details gd on (g.company_cd = gd.company_cd and g.gds_goods_id = gd.gdd_goods_id and tgm.office_cd = gd.office_cd) " +
            "where g.gds_kokyaku_grp_amount_flg = true " +
            "and g.gds_sales_kbn = '2' " +
            ") g, " +
            "( " +
            "select gg.goods_group as goods_group, gg.goods_group_name as goods_group_name from goods_group gg inner join tenpo_group_mapping tgm on (gg.tenpo_group_no = tgm.tenpo_group_no) " +
            "where gg.company_cd = /*companyCd*/ " +
            "and tgm.office_cd = /*officeCd*/ " +
            ") gdg, " +
            "( " +
            "select ga.kga_goods_id as kga_goods_id, min(ga.kga_goods_price) as kga_goods_price " +
            "from kokyaku_group_goods_amount ga, kokyaku_kanri_group kkg " +
            "where ga.company_cd = /*companyCd*/ " +
            "and kkg.company_cd = /*companyCd*/ " +
            "and kkg.ec_new_kokyaku_attache_flg = true " +
            "and ga.kokyaku_group_code = kkg.kokyaku_group_code " +
            "group by ga.kga_goods_id " +
            ") gda, " +
            "( " +
            "select ga.kga_goods_id as kga_goods_id, " +
            "case when count(case when ga.kga_postage_free_flg = true then 1 else null end) > 0 then true else false end as kga_postage_free_flg " +
            "from kokyaku_group_goods_amount ga, kokyaku_kanri_group kkg " +
            "where ga.company_cd = /*companyCd*/ " +
            "and kkg.company_cd = /*companyCd*/ " +
            "and kkg.ec_new_kokyaku_attache_flg = true " +
            "and ga.kokyaku_group_code = kkg.kokyaku_group_code " +
            "group by ga.kga_goods_id " +
            ") gdp " +
            "where " +
            "g.gds_goods_group = gdg.goods_group " +
            "and g.gds_goods_id = gda.kga_goods_id " +
            "and g.gds_goods_id = gdp.kga_goods_id " +
            "/*IF goodsGroup!=null*/and gdg.goods_group = /*goodsGroup*/ /*END*/ " +
            "/*IF searchKeyWord!=null*/and (g.gds_goods_name like '%' || /*searchKeyWord*/ || '%' or g.gds_goods_text like '%' || /*searchKeyWord*/ || '%') /*END*/";

	/**
	 * ECサイトでの商品（ログインしている場合）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
            "select " +
            "g.*, " +
            "gda.kga_goods_price, " +
            "gdp.kga_postage_free_flg, " +
            "gdg.goods_group, " +
            "gdg.goods_group_name " +
            GOODS_EC_SQL_STR +
            "order by g.gds_goods_name_kana, g.gds_goods_name " +
            "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
			)
	@Arguments({ "companyCd", "officeCd", "kokyakuCd", "goodsGroup", "searchKeyWord", "dispCntFrom", "dispCnt"})
	public List<GoodsDto> selectGoodsListECPrice(Integer companyCd, Integer officeCd, Integer kokyakuCd, String goodsGroup, String searchKeyWord, int dispCntFrom, int dispCnt);

	/**
	 * ECサイトでの商品（ログインしてない場合）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
            "select " +
            "g.*, " +
            "gda.kga_goods_price, " +
            "gdp.kga_postage_free_flg, " +
            "gdg.goods_group, " +
            "gdg.goods_group_name " +
            NO_LOGIN_GOODS_EC_SQL_STR +
            "order by g.gds_goods_name_kana, g.gds_goods_name " +
            "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
			)
	@Arguments({ "companyCd", "officeCd", "goodsGroup", "searchKeyWord", "dispCntFrom", "dispCnt"})
	public List<GoodsDto> selectNoLoginGoodsListECPrice(Integer companyCd, Integer officeCd, String goodsGroup, String searchKeyWord, int dispCntFrom, int dispCnt);

	/**
	 * ECサイトでの商品件数（ログインしている場合）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
            "select count(1) " + GOODS_EC_SQL_STR
			)
	@Arguments({ "companyCd", "officeCd", "kokyakuCd", "goodsGroup", "searchKeyWord"})
	public int selectGoodsECPriceCount(Integer companyCd, Integer officeCd, Integer kokyakuCd, String goodsGroup, String searchKeyWord);

	/**
	 * ECサイトでの商品件数（ログインしてない場合）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
            "select count(1) " + NO_LOGIN_GOODS_EC_SQL_STR
			)
	@Arguments({ "companyCd", "officeCd", "goodsGroup", "searchKeyWord"})
	public int selectNoLoginGoodsECPriceCount(Integer companyCd, Integer officeCd, String goodsGroup, String searchKeyWord);

	/**
	 * ECサイトでの商品（ログインしている場合）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
            "select " +
            "g.*, " +
            "gda.kga_goods_price, gdp.kga_postage_free_flg " + GOODS_EC_SQL_STR +
            "and g.gds_goods_id = /*gdsGoodsId*/"
			)
	@Arguments({ "companyCd", "officeCd", "kokyakuCd", "gdsGoodsId"})

	public GoodsDto selectGoodsECPrice(Integer companyCd, Integer officeCd, Integer kokyakuCd, String gdsGoodsId);

	/**
	 * ECサイトでの商品（ログインしてない場合）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
            "select " +
            "g.*, " +
            "gda.kga_goods_price, gdp.kga_postage_free_flg " + NO_LOGIN_GOODS_EC_SQL_STR +
            "and g.gds_goods_id = /*gdsGoodsId*/"
			)
	@Arguments({ "companyCd", "officeCd", "gdsGoodsId"})

	public GoodsDto selectNoLoginGoodsECPrice(Integer companyCd, Integer officeCd, String gdsGoodsId);

//	/**
//	 * よく使う商品 商品一覧を取得
//	 * @param 会社コード
//	 * @param オフィスコード
//	 * @param 売上区分
//	 * @return 商品リスト
//	 */
//	@Sql(
//		"SELECT g2.company_cd, g2.office_cd, g2.gds_goods_group, g2.gds_goods_id, COALESCE(SUM(sd2.sad_amount), 0)," +
//			"gg2.dsp_order,  g2.gds_goods_name, g2.gds_goods_name_kana, g2.gdd_price_input_flg, " +
//			"COALESCE(g2.working_hours, gg2.working_hours) AS working_hours " +
//		"FROM " +
//		"(" +
//			"SELECT " +
//				"g.*," +
//				"tgm.office_cd, gd.gdd_goods_price, gd.gdd_point_kbn, gd.gdd_manual_point, gd.gdd_price_input_flg," +
//				"gd.gdd_sale_active, gd.gdd_sale_price_kbn, gd.gdd_sale_price, gd.gdd_sale_percent," +
//				"gd.gdd_sale_term_from, gd.gdd_sale_term_to, gd.working_hours "+
//			"FROM goods g " +
//			"INNER JOIN tenpo_group_mapping tgm "+
//				"ON g.company_cd = /*companyCd*/ AND tgm.office_cd = /*officeCd*/ AND g.tenpo_group_no = tgm.tenpo_group_no " +
//			"INNER JOIN goods_details gd " +
//				"ON g.company_cd = gd.company_cd AND g.gds_goods_id = gd.gdd_goods_id AND tgm.office_cd = gd.office_cd AND (gd.gdd_price_input_flg = true OR gd.gdd_goods_price IS NOT NULL) " +
////			"WHERE g.gds_sales_kbn = /*salesKbn*/ "+
//		") g2 " +
//		"LEFT JOIN sales_details sd2 " +
////			"( SELECT sd.* FROM sales_details sd WHERE sd.company_cd = /*companyCd*/ AND sd.office_cd = /*officeCd*/ AND sd.sad_open_date >= CAST(current_date - CAST('1 months' AS INTERVAL) AS date) ) sd2 " +
//			"ON g2.company_cd = sd2.company_cd AND g2.office_cd = sd2.office_cd AND g2.gds_goods_id = sd2.sad_goods_id AND sd2.sad_open_date >= CAST(current_date - CAST('1 months' AS INTERVAL) AS date) " +
//		"INNER JOIN " +
//			"( SELECT gg.* FROM goods_group gg LEFT JOIN tenpo_group_mapping tgm ON gg.company_cd = tgm.company_cd AND gg.tenpo_group_no = tgm.tenpo_group_no WHERE gg.company_cd = /*companyCd*/ AND tgm.office_cd = /*officeCd*/ ORDER BY gg.dsp_order ) gg2 "+
//			"ON g2.company_cd = gg2.company_cd AND g2.gds_goods_group = gg2.goods_group " +
//		"GROUP BY g2.company_cd, g2.office_cd, g2.gds_goods_group, g2.gds_goods_id," +
//				"gg2.dsp_order, g2.gds_goods_name, g2.gds_goods_name_kana, g2.gdd_price_input_flg," +
//				"g2.working_hours, gg2.working_hours " +
//		"ORDER BY COALESCE(SUM(sd2.sad_amount), 0) DESC, gg2.dsp_order, g2.gds_goods_name_kana, g2.gds_goods_name OFFSET 0 LIMIT 18"
//		)
//	@Arguments({ "companyCd", "officeCd" })
//	public List<GoodsDto> selByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 店舗グループで使用可能な商品件数（1 or 0）
	 * @param 会社コード
	 * @param 店舗グループ
	 * @param 商品ID
	 */
	@Sql(
        "SELECT " +
        "count(1) " +
        "FROM " +
        "goods gd " +
        "WHERE " +
        "gd.company_cd = /*companyCd*/ " +
        "and gd.gds_goods_id = /*goodsId*/ " +
        "and tenpo_group_no in /*tenpoGroupNoList*/(1)"
		)
	@Arguments({ "companyCd", "tenpoGroupNoList", "goodsId" })
	public int selectCntByTenpoGroupNo(Integer companyCd, List<Integer> tenpoGroupNoList, String goodsId);


	/**
	 * 店舗グループ（配下の店舗グループ含む）、商品グループ、売上区分から取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param goodsGroup
	 * @param salesKbn
	 * @return
	 */
	@Sql(	"SELECT " +
				"g.* " +
			"FROM " +
				"goods g " +
			"WHERE " +
				"g.company_cd = /*companyCd*/ " +
				"AND g.gds_sales_kbn = /*salesKbn*/ " +
				"AND g.gds_goods_group = /*goodsGroup*/ " +
				"AND EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgm1 " +
					"INNER JOIN " +
						"tenpo_group_mapping tgm2 " +
					"ON " +
						"tgm1.company_cd = tgm2.company_cd " +
						"AND tgm1.office_cd = tgm2.office_cd " +
					"WHERE " +
						"tgm1.company_cd = /*companyCd*/ " +
						"AND tgm1.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND tgm2.tenpo_group_no = g.tenpo_group_no " +
				") " +
			"ORDER BY " +
				"g.gds_goods_name_kana ASC, " +
				"g.gds_goods_id ASC ")
	@Arguments( { "companyCd", "tenpoGroupNo", "goodsGroup", "salesKbn"})
	public List<GoodsDto> selectByTenpoGroupNoGoodsGroupSalesKbn(Integer companyCd, Integer tenpoGroupNo, String goodsGroup, String salesKbn);

	/**
	 * 商品グループ、売上区分から取得
	 * @param companyCd
	 * @param goodsGroup
	 * @param salesKbn
	 * @return
	 */
	@Sql(	"SELECT " +
				"g.* " +
			"FROM " +
				"goods g " +
			"WHERE " +
				"g.company_cd = /*companyCd*/ " +
				"AND g.gds_sales_kbn = /*salesKbn*/ " +
				"AND g.gds_ticket_kbn = /*gdsTicketKbn*/ " +
				"AND g.gds_goods_group = /*goodsGroup*/ " +
			"ORDER BY " +
				"g.gds_goods_name_kana ASC, " +
				"g.gds_goods_id ASC ")
	@Arguments( { "companyCd", "goodsGroup", "salesKbn", "gdsTicketKbn" })
	public List<GoodsDto> selectByGoodsGroupSalesKbn(Integer companyCd, String goodsGroup, String salesKbn, String gdsTicketKbn);

	/**
	 * 検索キー項目によるデータ件数取得（業務を含まない）
	 * @return
	 */
	@SqlFile
	@Arguments( {"skey"})
	public int selCntBySchKeyNotGoodsWork(GoodsSKey skey);

	/**
	 * 検索キー項目によるページデータ検索（業務を含まない）
	 * ステップメールの登録有無も取得
	 *
	 * @return
	 */
	@SqlFile
	@Arguments( { "skey", "officeCd", "sortType", "dispCntFrom", "dispCnt" })
	public List<GoodsDto> selPageBySchKeyNotGoodsWork(GoodsSKey skey, Integer officeCd, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 商品コードから商品を取得
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
		"select * from goods where company_cd = /*companyCd*/ and gds_goods_id = /*goodsId*/"
			)
	@Arguments( { "companyCd", "goodsId" } )
	public GoodsDto selectByGoodsId( Integer companyCd, String goodsId );

	/**
	 * 商品在庫数の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
        "select " +
        "COALESCE(gsd.goods_stock_cnt,0) + COALESCE(gio.goods_in_cnt,0) - COALESCE(gio.goods_out_cnt,0) AS goods_stock_cnt " +
        "from goods_stocktaking_details gsd " +
        "LEFT JOIN " +
        "(SELECT " +
        "goods_id, " +
        "COALESCE(SUM(goods_in_cnt),0) AS goods_in_cnt, " +
        "COALESCE(SUM(goods_out_cnt),0) AS goods_out_cnt " +
        "FROM " +
        "goods_in_out " +
        "WHERE " +
        "company_cd = /*companyCd*/ " +
        "AND office_cd = /*officeCd*/ " +
        "AND goods_stocktaking_no IS NULL " +
        "GROUP BY " +
        "goods_id " +
        ") gio " +
        "ON " +
        "(gsd.goods_id = gio.goods_id) " +
        "where " +
        "company_cd = /*companyCd*/ and office_cd = /*officeCd*/ " +
        "AND goods_stocktaking_no = ( " +
        "SELECT " +
        "goods_stocktaking_no " +
        "FROM " +
        "goods_stocktaking " +
        "WHERE " +
        "company_cd = /*companyCd*/ " +
        "AND office_cd = /*officeCd*/ " +
        "AND goods_stocktaking_status_kbn = '2' " +
        "ORDER BY " +
        "goods_stocktaking_date DESC " +
        "LIMIT 1 " +
        ") " +
        "AND gsd.goods_id = /*goodsId*/"
			)
	@Arguments( { "companyCd", "officeCd", "goodsId" } )
	public Integer selectGoodsStock( Integer companyCd, Integer officeCd, String goodsId );

	/**
     * 商品略称を取得する
     *
     * @param db
     * @param companyCd
     * @param goodsId
     * @return
     */
	@Sql(
        "SELECT " +
            "  g.gds_goods_name " +
            ", g.gds_abbreviate_goods_name " +
        "FROM " +
            "goods g " +
        "WHERE " +
            "g.company_cd = /*companyCd*/ " +
        "AND " +
            "g.gds_goods_id = /*goodsId*/")
	@Arguments( { "companyCd", "goodsId" } )
    public List<GoodsDto> getGdsAbbreviateGoodsName(Integer companyCd, String goodsId);

	/**
	 * 公開商品コードで取得
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"goods g " +
			"WHERE " +
				"g.company_cd = /*companyCd*/ " +
			"AND g.gds_public_goods_cd = /*gdsPublicGoodsCd*/ "
			)
	@Arguments( { "companyCd", "gdsPublicGoodsCd" })
	public List<GoodsDto> selByGdsPublicGoodsCd(Integer companyCd, String gdsPublicGoodsCd);

	/**
	 * 公開商品コードで取得
	 */
	@Sql(
			"SELECT gds_goods_id, gds_goods_name, gds_goods_group, gds_ticket_kbn " +
			"FROM " +
				"goods g " +
			"WHERE " +
				"g.company_cd = /*companyCd*/ " +
			"AND g.gds_public_goods_cd = /*gdsPublicGoodsCd*/ "
			)
	@Arguments( { "companyCd", "gdsPublicGoodsCd" })
	public List<GoodsDto> selectSimpleByGdsPublicGoodsCd(Integer companyCd, String gdsPublicGoodsCd);

	/**
	 * 商品個別消費税を更新する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param memo
	 * @param userId
	 * @return
	 */
	@Sql(
		"update goods " +
		"set gds_goods_tax_cd = /*gds_goods_tax_cd*/ " +
		"where company_cd = /*company_cd*/ " +
		"and gds_goods_id = /*gds_goods_id*/ "
	)
	@Arguments( { "company_cd", "gds_goods_id", "gds_goods_tax_cd" })
	public Integer updateGdsGoodsTaxCd(Integer companyCd, String gds_goods_id, Integer gds_goods_tax_cd);

	/**
	 * 商品のイメージ画像を取得
	 */
	@Sql("select gds_goods_id, gds_goods_image from goods " +
			"where company_cd = /*companyCd*/ and gds_goods_image is not null" +
			" /*IF baseDate!=null */ " +
				"AND upd_date > /*baseDate*/ " +
			"/*END*/")
	@Arguments({ "companyCd", "baseDate" })
	public List<GoodsDto> selectByImage(Integer companyCd, Timestamp baseDate);

	/**
	 * チケット登録されている商品の数を取得する
	 * @param companyCd
	 * @return
	 */
	@Sql(" SELECT " +
			"  COUNT(*) " +
			" FROM " +
			"  goods " +
			" WHERE " +
			"  company_cd = /*companyCd*/ " +
			" AND gds_ticket_kbn IN ('" + HmConst.GDS_TICKET_KBN_COURSE_TICKET + "', '" + HmConst.GDS_TICKET_KBN_CHARGE_TICKET + "') ")
	@Arguments({ "companyCd" })
	public Integer selectCntByTicket(Integer companyCd);


	/**
	 * 公開商品コードを取得する
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
		"SELECT gds_public_goods_cd from goods where company_cd = /*companyCd*/ and gds_goods_id = /*goodsId*/"
			)
	@Arguments({ "companyCd", "goodsId" })
	public String selectPublicGoodsCdByKey(Integer companyCd, String goodsId);


	/**
	 * 商品件数取得する
	 * @param companyCd
	 * @param schGoodsName
	 * @param schGoodsGroup
	 * @return
	 */
	@Sql(
		"SELECT COUNT(1) " +
		"FROM goods g " +
		"WHERE g.company_cd = /*companyCd*/ " +
		"/*IF schGoodsName!=null*/AND g.gds_goods_name LIKE '%' || /*schGoodsName*/ || '%'/*END*/ " +
		"/*IF schGoodsGroup!=null*/AND g.gds_goods_group = /*schGoodsGroup*//*END*/ "
		)
	@Arguments({ "companyCd", "schGoodsName", "schGoodsGroup" })
	public int selectGoodsCount(Integer companyCd, String schGoodsName, String schGoodsGroup);

	/**
	 * 商品一覧(領収書区分付)を取得する
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"SELECT g.* " +
		"      ,gg.goods_group_name AS gdsGoodsGroupName " +
		"      ,rgg.receipt_grouping_cd " +
		"FROM goods g " +

		"LEFT JOIN goods_group gg " +
		"ON g.company_cd = gg.company_cd " +
		"AND g.gds_goods_group = gg.goods_group " +

		"LEFT JOIN receipt_grouping_goods rgg " +
		"ON g.company_cd =rgg.company_cd " +
		"AND g.gds_goods_id = rgg.goods_id " +

		"WHERE g.company_cd = /*companyCd*/ " +
		"/*IF schGoodsName!=null*/AND g.gds_goods_name LIKE '%' || /*schGoodsName*/ || '%'/*END*/ " +
		"/*IF schGoodsGroup!=null*/AND g.gds_goods_group = /*schGoodsGroup*//*END*/ " +
		"ORDER BY g.gds_goods_name_kana, g.gds_goods_name " +
		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "
		)
	@Arguments({ "companyCd", "schGoodsName", "schGoodsGroup", "dispCntFrom", "dispCnt" })
	public List<GoodsDto> selectGoodsReceiptGroupingCdList(Integer companyCd, String schGoodsName, String schGoodsGroup, int dispCntFrom, int dispCnt);

	/**
	 * 新商品個別消費税コードで更新
	 * @param companyCd
	 * @param supplierCd
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods g " +
			"SET " +
				"gds_goods_tax_cd = CASE ggpn.goods_tax_cd_new WHEN 0 THEN null ELSE ggpn.goods_tax_cd_new END, " +
				"upd_user = /*haUserId*/, " +
				"upd_date = current_timestamp, " +
				"sync_kbn = 'X'" +
			"FROM " +
				"goods_goods_price_new ggpn " +
			"WHERE " +
				"g.company_cd = /*companyCd*/ " +
				"AND g.company_cd = ggpn.company_cd " +
				"AND ggpn.office_cd = 0 " +
				"AND g.gds_goods_id = ggpn.goods_id " +
				"AND ggpn.goods_tax_cd_new IS NOT NULL ")
	@Arguments({ "companyCd", "haUserId" })
	public int updateGoodsTaxCd(Integer companyCd, String haUserId);

	/**
	 *
	 * @return
	 */
	@Sql("select * from goods  WHERE company_cd = /*companyCd*/")
	@Arguments( { "companyCd"})
	public List<GoodsDto> readGoodsNameBy(Integer companyCd);

	/**
	 * 商品コードから商品を取得
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
		"SELECT * FROM goods WHERE gds_goods_id = /*goodsId*/ AND company_cd=/*companyCd*/")
	@Arguments( {"companyCd","goodsId" } )
	public GoodsDto selectGoodsId(Integer companyCd,String goodsId);


		//ビューティーラッシュ add 2021/02/08 start

	@Sql(	"SELECT " +
			"gs.* " +
		"FROM " +
			"goods gs " +

		"WHERE " +
			"gs.company_cd = /*companyCd*/ " +
			"AND gs.gds_sales_kbn = /*salesKbn*/ "
			)
	@Arguments( { "companyCd", "salesKbn" })
	public List<GoodsDto> getCourseTickets(Integer companyCd, String salesKbn);
 	//ビューティーラッシュ add 2021/02/10 end

    /**
     * 会社コードを指定し、会社コード、商品ID、公開商品コードのリストを取得する
     * 商品管理-チャージチケットエクスポート用
     * @param companyCd
     * @return 会社コード、商品ID、公開商品コードだけが格納されたGoodsDtoリスト
     */
    @Sql("SELECT " +
            "gs.company_cd, gs.gds_goods_id, gs.gds_public_goods_cd " +
         "FROM goods gs " +
         "WHERE gs.company_cd = /*companyCd*/"   )
    @Arguments	( { "companyCd" } )
    public List<GoodsDto> selectGdsPublicGoodsCdList(Integer companyCd);

}
