/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma029;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;

/**
 * 商品グループ 拡張DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=TenpoGroupExpDto.class)
public interface TenpoGroupExpDao {

	/**
	 * 所属店舗グループ取得
	 * @author matuda
	 * @return
	 */
	@Sql(
			"SELECT " +
//				"COALESCE" +
//				"(" +
//					"(" +
//						"SELECT " +
//							"of.of_s_name AS of_short_name " +
//						"FROM " +
//							" tenpo_group_mapping tgm1 " +
//							" INNER JOIN office of " +
//								"ON tgm1.office_cd = of.office_cd " +
//							" INNER JOIN tenpo_group tg1 " +
//								"ON tgm1.tenpo_group_no = tg1.tenpo_group_no " +
//						"WHERE " +
//							" tgm1.tenpo_group_no = tg.tenpo_group_no " +
//							" AND tg1.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' " +
//					"),tg.tenpo_group_name ) as tenpo_group_name_disp, " +
				"COALESCE(office_name.of_s_name, tg.tenpo_group_name) as tenpo_group_name_disp " +
				", tg.* " +
//				"/*IF cutTenpoGroupNameSize != null */" +
//					"," +
//					"CASE WHEN /*cutTenpoGroupNameSize*/ < CHAR_LENGTH( tg.tenpo_group_name ) THEN " +
//						"SUBSTR( tg.tenpo_group_name,1,/*cutTenpoGroupNameSize*/) || '...' " +
//					"ELSE " +
//						"COALESCE(tg.tenpo_group_name, '　') " +
//					"END AS tenpoGroupCutNameDsp " +
//				"/*END*/ " +

				", SUBSTR( " +
    				//単独店舗
    				"case when tg.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' then " +
    				"COALESCE( " +
    					"(SELECT " +
    						"of.of_s_name " +
    					"FROM " +
    						" tenpo_group_mapping tgm1 " +
    						" INNER JOIN office of " +
    							"ON tgm1.office_cd = of.office_cd " +
    					"WHERE " +
    						" tgm1.tenpo_group_no = tg.tenpo_group_no) " +
    					",tg.tenpo_group_name " +
    				") " +

    				//店舗グループ
    				"else " +
    					"tg.tenpo_group_name " +
    				"end " +
    			", 1, /*cutTenpoGroupNameSize*/) AS tenpoGroupCutNameDsp " +

			"FROM " +
				"tenpo_group tg INNER JOIN hansoku_user hu ON tg.tenpo_group_no = hu.tenpo_group_no " +

			//店舗略称の取得
			"left outer join tenpo_group_mapping office_name_map " +
			"on (tg.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' and office_name_map.company_cd = tg.company_cd and office_name_map.tenpo_group_no = tg.tenpo_group_no) " +
			"left outer join office office_name " +
			"on (office_name.company_cd = office_name_map.company_cd and office_name.office_cd = office_name_map.office_cd) " +

			"WHERE " +
				"hu.company_cd = /*companyCd*/ " +
				"AND " +
				"hu.ha_user_id = /*haUserId*/ "
			)
	@Arguments( { "companyCd", "haUserId", "cutTenpoGroupNameSize"})
	public TenpoGroupExpDto selectSyozokuTenpoGroupExp( Integer companyCd, String haUserId, Integer cutTenpoGroupNameSize);

	/**
	 * 店舗グループリスト取得（子グループ店舗）
	 * @author matuda
	 * @return
	 */
	@Sql(
			"SELECT " +
				"DISTINCT tg1.* " +
				", COALESCE(tg1.tenpo_group_kbn, '0') AS tenpo_group_kbn_dsp_order " +
//				"/*IF cutTenpoGroupNameSize != null */" +
//					"," +
//					"CASE WHEN /*cutTenpoGroupNameSize*/ < CHAR_LENGTH( tg1.tenpo_group_name ) THEN " +
//						"SUBSTR( tg1.tenpo_group_name,1,/*cutTenpoGroupNameSize*/) || '...' " +
//					"ELSE " +
//						"COALESCE(tg1.tenpo_group_name, '　') " +
//					"END AS tenpoGroupCutNameDsp " +
//				"/*END*/ " +

				", SUBSTR( " +
    				//単独店舗
    				"case when tg1.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' then " +
    				"COALESCE( " +
    					"(SELECT " +
    						"of.of_s_name " +
    					"FROM " +
    						" tenpo_group_mapping tgm1 " +
    						" INNER JOIN office of " +
    							"ON tgm1.office_cd = of.office_cd " +
    					"WHERE " +
    						" tgm1.tenpo_group_no = tg1.tenpo_group_no) " +
    					",tg1.tenpo_group_name " +
    				") " +

    				//店舗グループ
    				"else " +
    					"tg1.tenpo_group_name " +
    				"end " +
    			", 1, /*cutTenpoGroupNameSize*/) AS tenpoGroupCutNameDsp " +

				",(" +
					"SELECT " +
						"MIN(of.of_sort_no)" +
					"FROM " +
						"tenpo_group_mapping tgm " +
					"INNER JOIN " +
						"office of " +
					"ON " +
						"tgm.office_cd = of.office_cd " +
					"WHERE " +
						"tgm.tenpo_group_no = tg1.tenpo_group_no" +
				") AS of_sort_no, " +
				"(" +
					"SELECT " +
						"MIN(of.office_cd)" +
					"FROM " +
						"tenpo_group_mapping tgm " +
					"INNER JOIN " +
						"office of " +
					"ON " +
						"tgm.office_cd = of.office_cd " +
					"WHERE " +
						"tgm.tenpo_group_no = tg1.tenpo_group_no" +
				") AS office_cd "  +
//				"COALESCE" +
//				"(" +
//					"(" +
//						"SELECT " +
//							"ofs.of_s_name AS of_short_name " +
//						"FROM " +
//							" tenpo_group_mapping tgms " +
//							" INNER JOIN office ofs " +
//								"ON tgms.office_cd = ofs.office_cd " +
//							" INNER JOIN tenpo_group tgs " +
//								"ON tgms.tenpo_group_no = tgs.tenpo_group_no " +
//						"WHERE " +
//							" tgms.tenpo_group_no = tg1.tenpo_group_no " +
//							" AND tgs.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' " +
//					"),tg1.tenpo_group_name" +
//				") as tenpo_group_name_disp " +
				", COALESCE(office_name.of_s_name, tg1.tenpo_group_name) as tenpo_group_name_disp " +

			"FROM " +
				"tenpo_group tg1 " +
			"LEFT JOIN " +
				"tenpo_group_mapping tgm1 " +
			"ON " +
				"tg1.company_cd = tgm1.company_cd " +
				"AND tg1.tenpo_group_no = tgm1.tenpo_group_no " +
			"LEFT JOIN " +
				"tenpo_group_mapping tgm2 " +
			"ON " +
				"tgm1.company_cd = tgm2.company_cd " +
				"AND tgm1.office_cd = tgm2.office_cd " +

			//店舗略称の取得
			"left outer join tenpo_group_mapping office_name_map " +
			"on (tg1.tenpo_group_kbn = '"+ HmConst.TENPO_GROUP_KBN_ONE +"' and office_name_map.company_cd = tg1.company_cd and office_name_map.tenpo_group_no = tg1.tenpo_group_no) " +
			"left outer join office office_name " +
			"on (office_name.company_cd = office_name_map.company_cd and office_name.office_cd = office_name_map.office_cd) " +

			"WHERE " +
				"tg1.company_cd = /*companyCd*/ " +//直下の店舗グループ
				"AND tg1.oya_tenpo_group_no = /*tenpoGroupNo*/ " +
				"OR " +
				"tg1.company_cd = /*companyCd*/ " +//所属している単独店舗
				"AND tgm2.tenpo_group_no = /*tenpoGroupNo*/ " +
				"AND tg1.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
				"AND NOT EXISTS ( " +//但し、直下の店舗グループに所属している単独店舗は含まない
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group tg3 " +
					"INNER JOIN " +
						"tenpo_group_mapping tgm3 " +
					"ON " +
						"tg3.company_cd = tgm3.company_cd " +
						"AND tg3.tenpo_group_no = tgm3.tenpo_group_no " +
					"WHERE " +
						"tg3.company_cd = /*companyCd*/ " +
						"AND tg3.oya_tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND tgm1.company_cd = tgm3.company_cd " +
						"AND tgm1.office_cd = tgm3.office_cd " +
				") " +
			"ORDER BY " +
				"tenpo_group_kbn_dsp_order, " +
				"tg1.dsp_order, " +
				"of_sort_no ASC," +
				"office_cd ASC"
			)
	@Arguments( { "companyCd", "tenpoGroupNo", "cutTenpoGroupNameSize"})
	public List<TenpoGroupExpDto> selectGroupTenpoByTenpoGroup( Integer companyCd, Integer tenpoGroupNo, Integer cutTenpoGroupNameSize);

}
