/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesDetailsExpDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * 売上明細テーブル拡張DAO
 * @author matuda
 *
 */
@S2Dao(bean=SalesDetailsExpDto.class)
public interface SalesDetailsExpDao {

	/**
	 * レシート番号による売上明細情報取得（売上仕様変更：主キー）
	 * @author matuda
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "officeCd", "sadTermId", "salesNo", "cutGdsNameSize" })
	public List<SalesDetailsExpDto> selectBySalesNo( Integer companyCd, Integer officeCd, String sadTermId, Integer salesNo, int cutGdsNameSize );


	/**
	 * レシート番号による売上明細、コースチケット利用情報取得
	 * @param companyCd : 会社コード
	 * @param officeCd ： オフィスコード
	 * @param sadTermId : 端末ID
	 * @param salesNo : レシート番号
	 * @param cutGdsNameSize : 商品名の文字数
	 * @return List<SalesDetailsExpDto>
	 */
	@Sql(
		// コースチケット以外(売上明細)
		"SELECT " +
			"CASE WHEN /*cutGdsNameSize*/10 < CHAR_LENGTH( sd.sad_goods_name ) THEN SUBSTR( sd.sad_goods_name,1,/*cutGdsNameSize*/10) || '...' ELSE sd.sad_goods_name END AS sadCutGoodsNameDsp " +
			",(sad_goods_price - coalesce(sad_sale_price, 0) - (CASE WHEN coalesce(sad_sale_percent, 0) > 0 THEN sad_goods_price * coalesce(sad_sale_percent, 0) / 100 ELSE 0 END) - coalesce(sad_time_sale_price, 0) " +
				"- (CASE WHEN coalesce(sad_time_sale_percent, 0) > 0 THEN sad_goods_price * coalesce(sad_time_sale_percent, 0) / 100 ELSE 0 END)) AS salDataPrice " +
			",((sad_goods_price - coalesce(sad_sale_price, 0) - (CASE WHEN coalesce(sad_sale_percent, 0) > 0 THEN sad_goods_price * coalesce(sad_sale_percent, 0) / 100 ELSE 0 END) - coalesce(sad_time_sale_price, 0) " +
				"- (CASE WHEN coalesce(sad_time_sale_percent, 0) > 0 THEN sad_goods_price * coalesce(sad_time_sale_percent, 0) / 100 ELSE 0 END)) * sd.sad_amount) AS salDataSubtotal " +
			",sd.company_cd " +
			",sd.office_cd " +
			",sd.sad_term_id " +
			",sd.sales_no " +
			",sd.sales_details_no " +
			",sd.sad_goods_name " +
			",sd.sad_amount " +
			",coalesce(sd.sad_discount, 0) + coalesce(sd.sad_special_discount_goods, 0) + coalesce(sd.sad_discount_ticket_goods, 0) as sad_discount " +
			",sd.sad_goods_total " +
		"FROM " +
			"sales_details sd " +
		"WHERE " +
			"sd.company_cd = /*companyCd*/ " +
			"AND sd.office_cd = /*officeCd*/ " +
			"AND sd.sad_term_id = /*sadTermId*/ " +
			"AND sd.sales_no = /*salesNo*/ " +
		"UNION ALL " +
		// コースチケット利用
		"SELECT " +
			"CASE WHEN /*cutGdsNameSize*/10 < CHAR_LENGTH( (sct.goods_name || ' ' || sctd.sales_round_no || '.' || sctd.ctd_name) ) THEN SUBSTR( (sct.goods_name || ' ' || sctd.sales_round_no || '.' || sctd.ctd_name),1,/*cutGdsNameSize*/10) || '...' ELSE (sct.goods_name || ' ' || sctd.sales_round_no || '.' || sctd.ctd_name) END AS sadCutGoodsNameDsp " +
			",0 AS salDataPrice " +
			",0 AS salDataSubtotal " +
			",sctd.company_cd AS company_cd " +
			",sctd.used_office_cd AS office_cd " +
			",sctd.used_term_id AS sad_term_id " +
			",sctd.used_sales_no AS sales_no " +
			",sctd.sales_round_no AS sales_details_no " +
			",sct.goods_name AS sad_goods_name " +
			",1 AS sad_amount " +
			",0 AS sad_discount " +
			",0 AS sad_goods_total " +
		"FROM " +
			"sales_course_tickets_details sctd " +
		"INNER JOIN " +
			"sales_course_tickets sct " +
		"ON " +
				"sct.company_cd = sctd.company_cd " +
			"AND sct.office_cd = sctd.office_cd " +
			"AND sct.term_id = sctd.term_id " +
			"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
		"WHERE " +
			"sctd.company_cd = /*companyCd*/ " +
			"AND sctd.used_office_cd = /*officeCd*/ " +
			"AND sctd.used_term_id = /*sadTermId*/ " +
			"AND sctd.used_sales_no = /*salesNo*/ " +
			"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
		"UNION ALL " + 
		// 月額チケット利用
		"SELECT " + 
			"CASE WHEN /*cutGdsNameSize*/10 < CHAR_LENGTH( (smmfg.goods_name || ' ' || smmft.round_no || '.' || smmft.smmfg_name) ) THEN SUBSTR( (smmfg.goods_name || ' ' || smmft.round_no || '.' || smmft.smmfg_name),1,/*cutGdsNameSize*/10) || '...' ELSE (smmfg.goods_name || ' ' || smmft.round_no || '.' || smmft.smmfg_name) END as sadCutGoodsNameDsp , " + 
			"0 as salDataPrice , " + 
			"0 as salDataSubtotal , " + 
			"smmft.company_cd as company_cd , " + 
			"smmft.used_office_cd as office_cd , " + 
			"smmft.used_term_id as sad_term_id , " + 
			"smmft.used_sales_no as sales_no , " + 
			"smmft.round_no as sales_details_no , " + 
			"smmfg.goods_name as sad_goods_name , " + 
			"1 as sad_amount , " + 
			"0 as sad_discount , " + 
			"0 as sad_goods_total " + 
		"FROM " + 
			"sales_monthly_membership_fee_tickets smmft " + 
		"INNER JOIN sales_monthly_membership_fee_goods smmfg " +
		"ON " + 
			"smmfg.company_cd = smmft.company_cd " + 
			"AND smmfg.office_cd = smmft.office_cd " + 
			"AND smmfg.term_id = smmft.term_id " + 
			"AND smmfg.smmfg_no = smmft.smmfg_no " + 
		"INNER JOIN sales_monthly_membership_fee_payment smmfp ON " + 
			"smmfp.company_cd = smmft.company_cd " + 
			"AND smmfp.office_cd = smmft.office_cd " + 
			"AND smmfp.term_id = smmft.term_id " + 
			"AND smmfp.regist_kbn = smmft.regist_kbn " + 
			"AND smmfp.smmfg_no = smmft.smmfg_no " + 
			"AND smmfp.smmfp_no = smmft.smmfp_no " + 
		"WHERE " + 
			"smmft.company_cd = /*companyCd*/ " +
			"AND smmft.used_office_cd = /*officeCd*/ " +
			"AND smmft.used_term_id = /*sadTermId*/ " +
			"AND smmft.used_sales_no = /*salesNo*/ " +
			"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
		"ORDER BY " + 
			"sales_details_no asc " 
		)
	@Arguments( { "companyCd", "officeCd", "sadTermId", "salesNo", "cutGdsNameSize" })
	public List<SalesDetailsExpDto> selectSalesDetailsAndCourseTicketBySalesNo( Integer companyCd, Integer officeCd, String sadTermId, Integer salesNo, int cutGdsNameSize );

}
