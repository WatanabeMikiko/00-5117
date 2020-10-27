/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author shimajiri
 *
 */
@S2Dao(bean=RekomentDto.class)
public interface RekomentDao {
	
//	/**
//	 * @return
//	 */
//	@Sql(	"SELECT " +
//			"/*IF cutGdsGoodsNameSize!=null */ CASE WHEN /*cutGdsGoodsNameSize*/15 < CHAR_LENGTH( gds.gds_goods_name ) THEN SUBSTR( gds.gds_goods_name,1,/*cutGdsGoodsNameSize*/15) || '...' ELSE COALESCE(gds.gds_goods_name, '　') END AS gdsCutGoodsNameDsp, /*END*/" +
//			" gds.gds_goods_name as sadGoodsName," + 
//			"	COALESCE( SUM( sal.sad_amount ), 0 ) as sadAmount, " +
//			"	gds.gds_goods_id "+
//			"FROM "+
//			"	goods gds LEFT OUTER JOIN "+
//			"	( " +
//			"		SELECT "+
//			"			sd1.* "+
//			"		FROM "+
//			"			sales sal1 INNER JOIN sales_details sd1 " +
//			"		ON sal1.company_cd = sd1.company_cd " +
//			"		AND sal1.sales_no = sd1.sales_no "+
//			"		WHERE "+
//			"			sal1.sal_consumer_kbn = /*customerKbn*/ AND "+
//			"			sal1.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ "+
//			"		AND EXISTS ( " +
//			"			SELECT 1 FROM sales_details sd2 " +
//			"			WHERE sd2.company_cd = sd1.company_cd " +
//			"			AND sd2.sales_no = sd1.sales_no " +
//			"			AND sd2.sad_goods_id = /*goodsId*/ )	"+
//			"		)" +
//			"	AS sal ON gds.company_cd = sal.company_cd " +
//			"	AND gds.gds_goods_id = sal.sad_goods_id "+
//			"WHERE gds.gds_goods_id != /*goodsId*/ "+
//			"	and gds.company_cd = /*companyCd*/ "+
//			"GROUP BY sadGoodsName ,gds.gds_goods_id "+
//			"ORDER BY sadAmount DESC " +
//			"OFFSET 0 LIMIT /*limit*/ " 
//				)
//	@Arguments( { "companyCd" ,"staTime" ,"endTime","goodsId" ,"customerKbn","cutGdsGoodsNameSize","limit"})
//	public List<RekomentDto> selectOderRank(Integer companyCd,Timestamp staTime,Timestamp endTime,String goodsId,String customerKbn,Integer cutGdsGoodsNameSize,Integer limit);

	/**
	 * @return
	 */
	@Sql(	"SELECT " +
			"/*IF cutGdsGoodsNameSize!=null */ CASE WHEN /*cutGdsGoodsNameSize*/15 < CHAR_LENGTH( gds.gds_goods_name ) THEN SUBSTR( gds.gds_goods_name,1,/*cutGdsGoodsNameSize*/15) || '...' ELSE COALESCE(gds.gds_goods_name, '　') END AS gdsGoodsNameDsp, /*END*/" +
			"	gds.gds_goods_name as gdsGoodsName, " +
			"	COALESCE( SUM( sal.sad_amount ), 0 ) as sadAmount, " +
			"	gds.gds_goods_id as sadGoodsId " +
			"FROM " +
			"	goods gds LEFT OUTER JOIN " +
			"	(SELECT " +
			"	sd1.* " +
			"	FROM " +
			"		sales sal1 INNER JOIN sales_details sd1 " +
			"	ON sal1.company_cd = sd1.company_cd " +
			"	AND sal1.sal_term_id = sd1.sad_term_id " +
			"	AND sal1.office_cd = sd1.office_cd " +
			"	AND sal1.sales_no = sd1.sales_no " +
			"	INNER JOIN tenpo_group_mapping tgm " +
			"	ON sal1.office_cd = tgm.office_cd " +
			"	AND tgm.tenpo_group_no = /*schTenpoGroupNo*/ " +
			"	WHERE " +
			"		sal1.sal_consumer_kbn = /*customerKbn*/ AND " +
			"		sal1.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
			"	) AS sal " +
			"ON gds.company_cd = sal.company_cd AND gds.gds_goods_id = sal.sad_goods_id " +
			"WHERE gds.company_cd = /*companyCd*/ " +
			"AND gds.tenpo_group_no IN /*gdsTenpoGroupNo*/('aaaa') " +
			"GROUP BY gdsGoodsName ,sadGoodsId " +
			"HAVING COALESCE( SUM( sal.sad_amount ), 0 ) > 0 " +
			"ORDER BY sadAmount DESC ,sadGoodsId " +
			"/*IF limit!=null */ OFFSET 0 LIMIT /*limit*/  /*END*/ "
				)
	@Arguments( { "companyCd" ,"staTime" ,"endTime" ,"cutGdsGoodsNameSize","limit","customerKbn","gdsTenpoGroupNo","schTenpoGroupNo"})
	public List<RekomentDto> selectRank(Integer companyCd,Timestamp staTime,Timestamp endTime,Integer cutGdsGoodsNameSize,Integer limit,String customerKbn,Integer[] gdsTenpoGroupNo,Integer schTenpoGroupNo);


}
