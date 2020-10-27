package jp.co.groony.hm.web.hmma.hmma021;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDailySalesJissekiTotaleDto;
import jp.co.groony.hm.dto.HikakuJissekiDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=GoodsDailySalesJissekiTotaleDto.class)
public interface GoodsDailySalesJissekiTotaleExpDao {

	/**
	 * 売上集計の取得(全店売上レポートの商品別売上用）
	 * @param companyCd
	 * @param officeCd
	 * @param schGoodsGroup
	 * @param cutGdsGoodsNameSize
	 * @param targetDate
	 * @return
	 */
	@Sql(
		"select *, " +
		"case when (salCnt1 + salCnt2) > 0 then true else false end as dataFlg " +

		"from " +
        "(select " +

        "tenpo.company_cd_tenpo AS thCompanyCdTenpo, " +
        "tenpo.office_cd AS thOfficeCd, " +
		"tenpo.tenpo_group_no AS thTenpoGroupNo, " +
		"tenpo.tenpo_group_name AS thTenpoGroupName, " +
		"tenpo.tenpo_group_kbn AS thTenpoGroupKbn, " +

        "gds_goods_group, " +
        "gds_goods_id as kbnCd, " +
        "gds_goods_name as kbnName, " +
        "gds_goods_name_kana, " +
		"/*IF cutGdsGoodsNameSize!=null */ " +
		"CASE WHEN /*cutGdsGoodsNameSize*/15 < CHAR_LENGTH( gds_goods_name ) " +
		"     THEN SUBSTR( gds_goods_name,1,/*cutGdsGoodsNameSize*/15) || '...' " +
		"     ELSE COALESCE(gds_goods_name, '　') " +
		"END AS kbnCutNameDsp, " +
		"/*END*/" +
		"/*IF cutGdsGoodsNameSize==null */ " +
			"gds_goods_name as kbnCutNameDsp, " +
		"/*END*/" +

        "goods_daily_sales_amount(company_cd, gds_goods_id, tenpo.office_cd, /*targetDate1*/, /*schGoodsGroup*/) as salCnt1, " +
        "goods_daily_sales_price(company_cd,  gds_goods_id, tenpo.office_cd, /*targetDate1*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotal1, " +
	    "goods_daily_sales_amount(company_cd, gds_goods_id, tenpo.office_cd, /*targetDate1*/, /*schGoodsGroup*/) as salCnt2, " +
	    "goods_daily_sales_price(company_cd,  gds_goods_id, tenpo.office_cd, /*targetDate1*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotal2 " +

        "from " +
        "(" +
		"  SELECT gop1.* " +
		"  FROM goods_of_period gop1 " +

		"  INNER JOIN ( " +
		"    SELECT company_cd, gds_goods_id, MAX(op_start_date) AS op_start_date " +
		"    FROM goods_of_period " +
		"    WHERE company_cd = /*companyCd*/ " +
		"    AND TO_CHAR(op_start_date, 'YYYYMMDD') <= /*targetDate1*/ " +
		"    AND (TO_CHAR(op_end_date, 'YYYYMMDD') >= /*targetDate1*/ OR op_end_date = '9999-12-31 00:00:00') " +
		"    GROUP BY company_cd, gds_goods_id " +
		"  ) gop2 " +
		"  ON gop1.company_cd = gop2.company_cd " +
		"  AND gop1.gds_goods_id = gop2.gds_goods_id " +
		"  AND gop1.op_start_date = gop2.op_start_date" +
		") gop " +

        "LEFT JOIN " +
    	"( " +
		"SELECT " +
			"DISTINCT tg1.company_cd AS company_cd_tenpo, " +
			"tg1.tenpo_group_no AS tenpo_group_no, " +
			"tg1.tenpo_group_kbn AS tenpo_group_kbn, " +
			"tgm1.office_cd AS office_cd, " +
			"tg1.tenpo_group_name AS tenpo_group_name " +
		"FROM " +
			"tenpo_group tg1 " +
		"INNER JOIN " +
			"tenpo_group_mapping tgm1 " +
		"ON " +
			"tg1.tenpo_group_no = tgm1.tenpo_group_no " +
		"INNER JOIN " +
			"tenpo_group_mapping tgm2 " +
		"ON " +
			"tgm1.office_cd = tgm2.office_cd " +
		"WHERE " +
			"tg1.oya_tenpo_group_no = /*tenpoGroupNo*/ " +
			"OR tgm2.tenpo_group_no = /*tenpoGroupNo*/ " +
			"AND tg1.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
			"AND NOT EXISTS ( " +
				"SELECT " +
					"* " +
				"FROM " +
					"tenpo_group tg3 " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm3 " +
				"ON " +
					"tg3.tenpo_group_no = tgm3.tenpo_group_no " +
				"WHERE " +
					"tg3.oya_tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm1.office_cd = tgm3.office_cd " +
			") " +
		") tenpo " +		// 店舗一覧
		"ON tenpo.company_cd_tenpo = gop.company_cd " +
		"AND tenpo.company_cd_tenpo = /*companyCd*/ " +

        "where " +
        "company_cd = /*companyCd*/ " +
		"/*IF schGoodsGroup!=null && !\"0\".equals(schGoodsGroup)*/  " +
        "and gds_goods_group = /*schGoodsGroup*/ " +
		"/*END*/" +
		"/*IF selGdsGoodsId != null */" +
        "and gds_goods_id = /*selGdsGoodsId*/ " +
        "/*END*/" +

        ") as slt " +
        	"order by  gds_goods_name_kana asc , kbnCd asc, thOfficeCd asc , thTenpoGroupNo asc"
		)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "cutGdsGoodsNameSize", "targetDate1", "tenpoGroupNo", "selGdsGoodsId", "isZeinuki"  })
	public List<HikakuJissekiDto> selectJissekiTotal(Integer companyCd, Integer officeCd, String schGoodsGroup, Integer cutGdsGoodsNameSize, String targetDate1, Integer tenpoGroupNo, String selGdsGoodsId, boolean isZeinuki );

	/**
	 * 売上集計の取得(全店売上レポートの商品別売上用）
	 * @param companyCd
	 * @param officeCd
	 * @param schGoodsGroup
	 * @param cutGdsGoodsNameSize
	 * @param targetDate
	 * @return
	 */
	@Sql(
		"SELECT " +
			"slt.thCompanyCdTenpo, " +
			"slt.thOfficeCd, " +
			"slt.thTenpoGroupNo, " +
			"(SELECT COALESCE(o.of_s_name, o.of_name) " +
				"FROM office o " +
				"WHERE o.company_cd = slt.thCompanyCdTenpo " +
				"AND o.office_cd = slt.thOfficeCd) AS thTenpoGroupName, " +
			"slt.thTenpoGroupKbn, " +
			"'販売数' AS thUriCnt, " +
			"'売上高合計' AS thUriTotal " +
		"FROM " +

        "(SELECT DISTINCT " +

	        "tenpo.company_cd_tenpo AS thCompanyCdTenpo, " +
	        "tenpo.office_cd AS thOfficeCd, " +
			"tenpo.tenpo_group_no AS thTenpoGroupNo, " +
			"tenpo.tenpo_group_name AS thTenpoGroupName, " +
			"tenpo.tenpo_group_kbn AS thTenpoGroupKbn " +

			"FROM " +
	        "(" +
			"  SELECT gop1.* " +
			"  FROM goods_of_period gop1 " +

			"  INNER JOIN ( " +
			"    SELECT company_cd, gds_goods_id, MAX(op_start_date) AS op_start_date " +
			"    FROM goods_of_period " +
			"    WHERE company_cd = /*companyCd*/ " +
			"    AND TO_CHAR(op_start_date, 'YYYYMMDD') <= /*targetDate1*/ " +
			"    AND (TO_CHAR(op_end_date, 'YYYYMMDD') >= /*targetDate1*/ OR op_end_date = '9999-12-31 00:00:00') " +
			"    GROUP BY company_cd, gds_goods_id " +
			"  ) gop2 " +
			"  ON gop1.company_cd = gop2.company_cd " +
			"  AND gop1.gds_goods_id = gop2.gds_goods_id " +
			"  AND gop1.op_start_date = gop2.op_start_date" +
			") gop " +

			"LEFT JOIN ( " +

				"SELECT " +
					"DISTINCT tg1.company_cd AS company_cd_tenpo, " +
					"tg1.tenpo_group_no AS tenpo_group_no, " +
					"tg1.tenpo_group_kbn AS tenpo_group_kbn, " +
					"tgm1.office_cd AS office_cd, " +
					"tg1.tenpo_group_name AS tenpo_group_name " +
				"FROM " +
					"tenpo_group tg1 " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm1 " +
				"ON " +
					"tg1.tenpo_group_no = tgm1.tenpo_group_no " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm2 " +
				"ON " +
					"tgm1.office_cd = tgm2.office_cd " +
				"WHERE " +
					"tg1.oya_tenpo_group_no = /*tenpoGroupNo*/ " +
					"OR tgm2.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tg1.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
					"AND NOT EXISTS ( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group tg3 " +
						"INNER JOIN " +
							"tenpo_group_mapping tgm3 " +
						"ON " +
							"tg3.tenpo_group_no = tgm3.tenpo_group_no " +
						"WHERE " +
							"tg3.oya_tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm1.office_cd = tgm3.office_cd " +
					") " +
			") tenpo " +		// 店舗一覧

			"ON tenpo.company_cd_tenpo = gop.company_cd " +
			"AND tenpo.company_cd_tenpo = /*companyCd*/ " +

	        "WHERE company_cd = /*companyCd*/ " +
			"/*IF schGoodsGroup!=null && !\"0\".equals(schGoodsGroup)*/ " +
	        "AND gds_goods_group = /*schGoodsGroup*/ " +
			"/*END*/" +

		") AS slt " +
       	"order by  thOfficeCd asc , thTenpoGroupNo asc"
		)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "cutGdsGoodsNameSize", "targetDate1", "tenpoGroupNo"  })
	public List<HikakuJissekiDto> selectJissekiTotalTenpoGroup(Integer companyCd, Integer officeCd, String schGoodsGroup, Integer cutGdsGoodsNameSize, String targetDate1, Integer tenpoGroupNo );

	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * 売上集計の取得(日本ビューティ対応-日次明細CSV用）
	 * @param companyCd
	 * @param officeCd
	 * @param targetDate
	 * @return
	 */
	@Sql(
			"select " +
			" thCompanyCdTenpo, " +
			" thOfficeCd, " +
			" gdsSalesKbn, " +
			" thTenpoGroupName, " +
			" kbnCd, " +
			" kbnName, " +
			" sum(salCnt2) as salCnt1, " +
			" sum(salTotal2) as salTotal1, " +
			" sum(consumptionTax) as consumptionTax, " +
			" case when consumptionTaxKbn = '2' then '0' else consumptionTaxKbn end as consumptionTaxKbn, " +
			" consumptionTaxRate, " +
			" case when (sum(salCnt2) + sum(salTotal2)) > 0 then true else false end as dataFlg " +

			"from " +
	        "(select " +

	        "tenpo.company_cd_tenpo AS thCompanyCdTenpo, " +
	        "gds_sales_kbn AS gdsSalesKbn, " +
	        "(select output_office_cd from office where office_cd = tenpo.office_cd) AS thOfficeCd, " +
	        "tenpo.tenpo_group_name AS thTenpoGroupName, " +
	        "case when gds_sales_kbn = '1' then '' else gds_public_goods_cd end AS kbnCd, " +
	        "case when gds_sales_kbn = '1' then '' else gds_goods_name end AS kbnName, " +
		    "goods_daily_sales_amount(company_cd, gds_goods_id, tenpo.office_cd, /*targetDate1*/, /*schGoodsGroup*/) as salCnt2, " +
		    "goods_daily_sales_price(company_cd,  gds_goods_id, tenpo.office_cd, /*targetDate1*/, /*schGoodsGroup*/, false) as salTotal2, " +
		    "goods_daily_sales_consumption_tax(company_cd,  gds_goods_id, tenpo.office_cd, /*targetDate1*/) as consumptionTax, " +
		    "goods_daily_sales_consumption_tax_kbn(company_cd,  gds_goods_id, tenpo.office_cd, /*targetDate1*/) as consumptionTaxKbn, " +
		    "goods_daily_sales_consumption_tax_rate(company_cd,  gds_goods_id, tenpo.office_cd, /*targetDate1*/) as consumptionTaxRate " +

	        "from " +
	        "( " +
			"  SELECT gop1.* " +
			"  FROM goods_of_period gop1 " +

			"  INNER JOIN ( " +
			"    SELECT company_cd, gds_goods_id, MAX(op_start_date) AS op_start_date " +
			"    FROM goods_of_period " +
			"    WHERE company_cd = /*companyCd*/ " +
			"    AND TO_CHAR(op_start_date, 'YYYYMMDD') <= /*targetDate1*/ " +
			"    AND (TO_CHAR(op_end_date, 'YYYYMMDD') >= /*targetDate1*/ OR op_end_date = '9999-12-31 00:00:00') " +
			"    GROUP BY company_cd, gds_goods_id " +
			"  ) gop2 " +
			"  ON gop1.company_cd = gop2.company_cd " +
			"  AND gop1.gds_goods_id = gop2.gds_goods_id " +
			"  AND gop1.op_start_date = gop2.op_start_date" +
	        ") gop " +

	        "LEFT JOIN " +
	    	"( " +
	    	" select company_cd AS company_cd_tenpo, " +
	    	"        office_cd, " +
	    	"        of_name AS tenpo_group_name " +
	    	" from office " +
	    	" where company_cd = /*companyCd*/ " +
			") tenpo " +		// 店舗一覧
			"ON tenpo.company_cd_tenpo = gop.company_cd " +
			"AND tenpo.company_cd_tenpo = /*companyCd*/ " +
	        "where " +
	        "company_cd = /*companyCd*/ " +
	        ") as slt " +
	        " group by thCompanyCdTenpo, " +
	        "          gdsSalesKbn, " +
	        "          thOfficeCd, " +
	        "          thTenpoGroupName, " +
	        "          kbnCd, " +
	        "          kbnName, " +
	        "          consumptionTaxKbn, " +
	        "          consumptionTaxRate " +
	        "UNION " +
	        "SELECT " +
	        "     gds_io.company_cd AS thCompanyCdTenpo " +
	        "    ,of.output_office_cd AS thOfficeCd" +
	        "    ,'" + HmConst.GOODS_SALES_KBN_MOVE_BEAUTY +"' AS gdsSalesKbn" +
	        "    ,of.of_name AS thTenpoGroupName " +
	        "    ,(select gds.gds_public_goods_cd from goods gds where gds.company_cd = gds_io.company_cd and gds.gds_goods_id=gds_io.goods_id) AS kbnCd " +
	        "    ,gds_io.goods_name AS kbnName " +
	        "    ,sum(gds_io.goods_in_cnt) AS salCnt " +
	        "    ,0 as salTotal " +
	        "    ,0 as consumptionTax " +
	        "    ,null as consumptionTaxKbn " +
	        "    ,0 as consumptionTaxRate " +
	        "    ,true as dataFlg " +
	        "FROM goods_in_out gds_io " +
	        "INNER JOIN office of " +
	        "ON of.company_cd = gds_io.company_cd " +
	        "AND of.office_cd = gds_io.office_cd " +
	        "WHERE to_char(gds_io.goods_in_out_date, 'yyyymmdd') = /*targetDate1*/ " +
	        "  AND gds_io.goods_in_out_ope = '" + HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_OFFICE + "'" +
	        "  AND gds_io.company_cd = /*companyCd*/ " +
	        "GROUP BY thCompanyCdTenpo " +
	        "         ,thOfficeCd " +
	        "         ,gdsSalesKbn " +
	        "         ,thTenpoGroupName " +
	        "         ,kbnCd " +
	        "         ,kbnName " +
	        "         ,consumptionTaxKbn " +
	        "         ,consumptionTaxRate " +
	        "UNION " +
	        "SELECT " +
	        "     gds_io.company_cd AS thCompanyCdTenpo " +
	        "    ,of.output_office_cd AS thOfficeCd " +
	        "    ,'" + HmConst.GOODS_SALES_KBN_MOVE_BEAUTY +"' AS gdsSalesKbn" +
	        "    ,of.of_name AS thTenpoGroupName " +
	        "    ,(select gds.gds_public_goods_cd from goods gds where gds.company_cd = gds_io.company_cd and gds.gds_goods_id=gds_io.goods_id) AS kbnCd " +
	        "    ,gds_io.goods_name AS kbnName " +
	        "    ,sum(gds_io.goods_out_cnt) * -1 AS salCnt " +
	        "    ,0 as salTotal " +
	        "    ,0 as consumptionTax " +
	        "    ,null as consumptionTaxKbn " +
	        "    ,0 as consumptionTaxRate " +
	        "    ,true as dataFlg " +
	        "FROM goods_in_out gds_io " +
	        "INNER JOIN office of " +
	        "ON of.company_cd = gds_io.company_cd " +
	        "AND of.office_cd = gds_io.office_cd " +
	        "WHERE to_char(gds_io.goods_in_out_date, 'yyyymmdd') = /*targetDate1*/ " +
	        "  AND gds_io.goods_in_out_ope = '" + HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_OFFICE + "'" +
	        "  AND gds_io.company_cd = /*companyCd*/ " +
	        "GROUP BY thCompanyCdTenpo " +
	        "        ,thOfficeCd " +
	        "        ,gdsSalesKbn " +
	        "        ,thTenpoGroupName " +
	        "        ,kbnCd " +
	        "        ,kbnName " +
	        "        ,consumptionTaxKbn " +
	        "        ,consumptionTaxRate " +
	        "UNION " +
	        "SELECT " +
	        "       gds_io.company_cd AS thCompanyCdTenpo " +
	        "      ,of.output_office_cd AS thOfficeCd " +
	        "      ,'" + HmConst.GOODS_SALES_KBN_WORK_BEAUTY +"' AS gdsSalesKbn " +
	        "      ,of.of_name AS thTenpoGroupName " +
	        "      ,(select gdsw.gw_public_goods_cd from goods_work gdsw where gdsw.company_cd = gds_io.company_cd and gdsw.gw_goods_work_id=gds_io.goods_id) AS kbnCd " +
	        "      ,gds_io.goods_name AS kbnName " +
	        "      ,sum(gds_io.goods_out_cnt) AS salCnt " +
	        "      ,0 as salTotal " +
	        "      ,0 as consumptionTax " +
	        "      ,null as consumptionTaxKbn " +
	        "      ,0 as consumptionTaxRate " +
	        "      ,true as dataFlg " +
	        "FROM goods_in_out gds_io " +
	        "INNER JOIN office of " +
	        "ON of.company_cd = gds_io.company_cd " +
	        "AND of.office_cd = gds_io.office_cd " +
	        "WHERE to_char(gds_io.goods_in_out_date, 'yyyymmdd') = /*targetDate1*/ " +
	        "  AND gds_io.goods_in_out_ope = '" + HmConst.GOODS_IN_OUT_OPERATION_OUT_SALES + "'" +
	        "  AND gds_io.company_cd = /*companyCd*/ " +
	        "  AND gds_io.goods_sales_kbn ='" + HmConst.GOODS_SALES_KBN_WORK + "'" +
	        "GROUP BY thCompanyCdTenpo " +
	        "        ,thOfficeCd " +
	        "        ,gdsSalesKbn " +
	        "        ,thTenpoGroupName " +
	        "        ,kbnCd " +
	        "        ,kbnName " +
	        "        ,consumptionTaxKbn " +
	        "        ,consumptionTaxRate " +
	        "UNION " +
	        "SELECT " +
	        "       gds_io.company_cd AS thCompanyCdTenpo " +
	        "      ,of.output_office_cd AS thOfficeCd " +
	        "      ,'" + HmConst.GOODS_SALES_KBN_WORK_BEAUTY +"' AS gdsSalesKbn " +
	        "      ,of.of_name AS thTenpoGroupName " +
	        "      ,(select gdsw.gw_public_goods_cd from goods_work gdsw where gdsw.company_cd = gds_io.company_cd and gdsw.gw_goods_work_id=gds_io.goods_id) AS kbnCd " +
	        "      ,gds_io.goods_name AS kbnName " +
	        "      ,sum(gds_io.goods_out_cnt) AS salCnt " +
	        "      ,0 as salTotal " +
	        "      ,0 as consumptionTax " +
	        "      ,null as consumptionTaxKbn " +
	        "      ,0 as consumptionTaxRate " +
	        "      ,true as dataFlg " +
	        "FROM goods_in_out gds_io " +
	        "INNER JOIN office of " +
	        "ON of.company_cd = gds_io.company_cd " +
	        "AND of.office_cd = gds_io.office_cd " +
	        "WHERE to_char(gds_io.goods_in_out_date, 'yyyymmdd') = /*targetDate1*/ " +
	        "  AND gds_io.goods_in_out_ope = '" + HmConst.GOODS_IN_OUT_OPERATION_OUT_DISPOSAL + "'" +
	        "  AND gds_io.company_cd = /*companyCd*/ " +
	        "GROUP BY thCompanyCdTenpo " +
	        "        ,thOfficeCd " +
	        "        ,gdsSalesKbn " +
	        "        ,thTenpoGroupName " +
	        "        ,kbnCd " +
	        "        ,kbnName " +
	        "        ,consumptionTaxKbn " +
	        "        ,consumptionTaxRate " +
	        "order by  gdsSalesKbn asc, thOfficeCd asc, kbnCd asc"
		)
	@Arguments( { "companyCd", "targetDate1" })
	public List<HikakuJissekiDto> selectJissekiTotalToNitijiCsv(Integer companyCd, String targetDate1 );
	/* Add end n.shinki 日本ビューティ対応 */

}
