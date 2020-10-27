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
@S2Dao(bean=Hmma02203Dto.class)
public interface Hmma02203Dao {
	
	/**
	 * @return
	 */
	@Sql(	"SELECT" +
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
			"	AND sal1.sales_no = sd1.sales_no " +
			"	WHERE " +
			"		sal1.sal_consumer_kbn = /*customerKbn*/ AND" +
			"		sal1.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
			"	) AS sal " +
			"ON gds.company_cd = sal.company_cd AND gds.gds_goods_id = sal.sad_goods_id " +
			"WHERE gds.company_cd = /*companyCd*/ " +
			"GROUP BY gdsGoodsName ,sadGoodsId " +
			"ORDER BY sadAmount DESC " +
			"OFFSET 0 LIMIT /*limit*/ "
				)
	@Arguments( { "companyCd" ,"staTime" ,"endTime" ,"cutGdsGoodsNameSize","limit","customerKbn"})
	public List<Hmma02203Dto> selectByCompanyCd(Integer companyCd,Timestamp staTime,Timestamp endTime,Integer cutGdsGoodsNameSize,Integer limit,String customerKbn);

	

}
