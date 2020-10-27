package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsMonthlySalesJissekiTotaleDto;
import jp.co.groony.hm.dto.HikakuJissekiDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=GoodsMonthlySalesJissekiTotaleDto.class)
public interface GoodsMonthlySalesJissekiTotaleExpDao {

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

        "goods_monthly_sales_amount(company_cd, gds_goods_id, tenpo.office_cd, /*targetMonth1*/, /*schGoodsGroup*/) as salCnt1, " +
        "goods_monthly_sales_price(company_cd, gds_goods_id,  tenpo.office_cd, /*targetMonth1*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotal1, " +
        "goods_monthly_sales_amount(company_cd, gds_goods_id, tenpo.office_cd, /*targetMonth1*/, /*schGoodsGroup*/) as salCnt2, " +
        "goods_monthly_sales_price(company_cd, gds_goods_id,  tenpo.office_cd, /*targetMonth1*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotal2 " +

        "from " +
        "(" +
		"  SELECT gop1.* " +
		"  FROM goods_of_period gop1 " +

		"  INNER JOIN ( " +
		"    SELECT company_cd, gds_goods_id, MAX(op_start_date) AS op_start_date " +
		"    FROM goods_of_period " +
		"    WHERE company_cd = /*companyCd*/ " +
		"    AND TO_CHAR(op_start_date, 'YYYYMMDD') <= (/*targetMonth1*/ || '31') " +
		"    AND (TO_CHAR(op_end_date, 'YYYYMMDD') >= (/*targetMonth1*/ || '01') OR op_end_date = '9999-12-31 00:00:00') " +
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
		"/*IF schGoodsGroup!=null && !\"0\".equals(schGoodsGroup)*/ " +
        "and gds_goods_group = /*schGoodsGroup*/ " +
		"/*END*/" +
		"/*IF selGdsGoodsId != null */" +
        "and gds_goods_id = /*selGdsGoodsId*/ " +
        "/*END*/" +

        ") as slt " +
    	"order by  gds_goods_name_kana asc , kbnCd asc, thOfficeCd asc , thTenpoGroupNo asc"
	)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "cutGdsGoodsNameSize", "targetMonth1", "tenpoGroupNo", "selGdsGoodsId" , "isZeinuki" })
	public List<HikakuJissekiDto> selectJissekiTotal(Integer companyCd, Integer officeCd, String schGoodsGroup, Integer cutGdsGoodsNameSize, String targetMonth1,
			Integer tenpoGroupNo, String selGdsGoodsId, boolean isZeinuki  );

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
			"    AND TO_CHAR(op_start_date, 'YYYYMMDD') <= (/*targetMonth1*/ || '31') " +
			"    AND (TO_CHAR(op_end_date, 'YYYYMMDD') >= (/*targetMonth1*/ || '01') OR op_end_date = '9999-12-31 00:00:00') " +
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
			"/*IF schGoodsGroup!=null && !\"0\".equals(schGoodsGroup)*/  " +
	        "AND gds_goods_group = /*schGoodsGroup*/ " +
			"/*END*/" +
			"/*IF selGdsGoodsId != null */" +
	        "AND gds_goods_id = /*selGdsGoodsId*/ " +
	        "/*END*/" +

	    ") AS slt " +
      	"order by  thOfficeCd asc , thTenpoGroupNo asc"
	)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "cutGdsGoodsNameSize", "targetMonth1", "tenpoGroupNo" })
	public List<HikakuJissekiDto> selectJissekiTotalTenpoGroup(Integer companyCd, Integer officeCd, String schGoodsGroup, Integer cutGdsGoodsNameSize, String targetMonth1, Integer tenpoGroupNo );

}
