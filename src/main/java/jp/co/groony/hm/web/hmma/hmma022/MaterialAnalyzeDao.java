/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author shimajiri
 *
 */
@S2Dao(bean=MaterialAnalyzeDto.class)
public interface MaterialAnalyzeDao {

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	goods_id AS goodsId,mat_material_name as goodsName ,material_amount AS materialAmount " +
			"FROM " +
			"	material " +
			"JOIN goods_material " +
			"ON " +
			"	material.company_cd = goods_material.company_cd "+
			"AND " +
			"	mat_material_cd = goods_material.material_cd "+
			"WHERE " +
			"	material.company_cd = /*companyCd*/ "+
			"AND " +
			"	goods_id = /*goodsId*/ "+
			"GROUP BY " +
			"	goods_id ,mat_material_name,material_amount "
			)
	@Arguments( { "companyCd" ,"goodsId"})
	public List<MaterialAnalyzeDto> selectById(Integer companyCd,String goodsId);
	/**
	 * 
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	* " +
			"FROM " +
			"	material " +
			"WHERE " +
			"	company_cd = /*companyCd*/"
			)
	@Arguments( { "companyCd" })
	public List<MaterialAnalyzeDto> selectByCompanyCd(Integer companyCd);
	
	/**
	 * 
	 */
	@Sql(
			"SELECT " +
			"	gd.gds_goods_name AS goodsName , " +
			"	gd.gds_goods_id AS goodsId ," +
			"	gdm.material_cd AS materialCd ," +
			"	gdmam.material_amount as materialAmount " +
			"FROM " +
			"	 goods as gd " +
			"INNER JOIN " +
			"	goods_material as gdm " +
			"ON " +
			"	gd.gds_goods_id = gdm.goods_id " +
			"LEFT OUTER JOIN " +
			"	( " +
			"		SELECT " +
			"			company_cd,goods_id,material_cd,material_amount " +
			"		FROM " +
			"			goods_material_amount " +
			"		WHERE" +
			"			office_cd = /*officeCd*/ " +
			"		) as gdmam " +
			"ON " +
			"	gdm.company_cd = gdmam.company_cd " +
			"AND " +
			"	gdm.goods_id = gdmam.goods_id " +
			"AND " +
			"	gdm.material_cd = gdmam.material_cd " +
			"WHERE " +
			"	gd.company_cd = /*companyCd*/ " +
			"AND " +
			"	gdm.material_cd = /*materialCd*/"
		)
	@Arguments({"companyCd","materialCd","officeCd"})
	public List<MaterialAnalyzeDto> selectGoods(Integer companyCd,Integer materialCd,Integer officeCd); 

	/**
	 * 
	 */
	@Sql(
			"SELECT " +
				"goods.goodsName AS goodsName," +
				"goods.material_cd," +
				"goods.goods_id," +
				"sad.sumMaterialAmount ," +
				"sad.month " +
			"FROM " +
				"(" +
				"SELECT " +
					"sad.company_cd, " +
					"sad.sad_goods_id," +
					"sum(sad.sad_amount) AS sumMaterialAmount ," +
					"to_char(sad.sad_open_date,'"+ HmConst.FORMAT_YYYYMM + "') AS month " +
				"FROM " +
					"sales_details AS sad " +
				"WHERE " +
					"sad.company_cd = /*companyCd*/ " +
				"AND " +
					"sad.office_cd = /*officeCd*/ " +
			    "AND " +
			    	"to_char(sad.sad_open_date,'"+ HmConst.FORMAT_YYYYMM + "') = /*time*/ " +
			    "AND " +
			    	"sad.sad_open_date BETWEEN CAST(/*startTime*/ as date) AND CAST(/*endTime*/ as date) " +
			    "GROUP BY " +
			    	"month, sad.company_cd, sad.sad_goods_id " +
			    ") AS sad RIGHT OUTER JOIN " +
			    "(" +
		    	"SELECT " +
		    		"gds.company_cd ," +
		    		"gds.gds_goods_name as goodsName," +
		    		"gdm.material_cd," +
		    		"gdm.goods_id " +
		    	"FROM " +
		    		"goods as gds LEFT OUTER JOIN goods_material as gdm " +
		    	"ON " +
		    		"gds.company_cd = gdm.company_cd AND gds.gds_goods_id = gdm.goods_id " +
		    	"WHERE " +
		    		"gdm.material_cd = /*materialCd*/ " +
		    	"GROUP BY " +
		    		"gdm.goods_id,gdm.material_cd,gds.gds_goods_name ,gds.company_cd " +
			    ") as goods " +
			    "ON " +
			    	"goods.company_cd = sad.company_cd AND goods.goods_id = sad.sad_goods_id " +
			    "WHERE " +
			    	"goods.company_cd = /*companyCd*/ " +
			    "GROUP BY " +
			    	"sad.month, goods.goods_id, goods.material_cd, goods.goodsName, sad.sumMaterialAmount " +
			    "ORDER BY " +
			    	"goodsName, sad.month "
		)
	@Arguments({"companyCd","time","startTime","endTime","materialCd","officeCd"})
	public List<MaterialAnalyzeDataDto> selectGoodsAmount(Integer companyCd,String time,String startTime,String endTime,Integer materialCd,Integer officeCd); 
	/**
	 * 
	 */
	@Sql(
			"SELECT " +
				"monthly.month, " +
				"goodsIn.material_cd, " +   
				"COALESCE(sum(goodsIn.sumMaterialAmount),0) AS sumMaterialAmount " +    
			"FROM " +
				"( " +
					"SELECT " +
						"to_char(CAST(/*startTime*/ as date) + (cast('1 days' AS INTERVAL) * days_count), '" + HmConst.FORMAT_YYYYMM + "') AS month " +
					"FROM " +
						"days " +
					"WHERE " +
						"CAST(/*startTime*/ as date) + (cast('1 days' AS INTERVAL) * days_count) <= CAST(/*endTime*/ as date) " +
					"GROUP BY " +
						"month " +
				") as monthly " +
				"LEFT OUTER JOIN " +
				"( " +
					"SELECT " +
						"sum(sad.sad_amount * gma.material_amount) as sumMaterialAmount, " +
						"gma.material_cd, " +
						"to_char(s.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') as sal_open_date " +
					"FROM " +
						"sales as s " +  
					"INNER JOIN  " +
						"sales_details as sad " +  
					"ON " +
						"s.company_cd = sad.company_cd " +
					"AND " +
						"s.office_cd = sad.office_cd " +    
					"AND " +
						"s.sal_term_id = sad.sad_term_id " +    
					"INNER JOIN  " +
						"goods_material_amount as gma " +   
					"ON " +
						"sad.company_cd = gma.company_cd " +
					"AND " +
						"sad.office_cd = gma.office_cd " +    
					"AND " +
						"sad.sad_goods_id = gma.goods_id " +    
					"WHERE " +
						"s.company_cd = /*companyCd*/ " +
					"AND " +
						"s.office_cd = /*officeCd*/ " +
					"AND " + 
						"s.sal_open_date BETWEEN CAST(/*startTime*/ as date) AND CAST(/*endTime*/ as  date) " +
					"AND " +
						"s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"AND " +
						"sad.company_cd = /*companyCd*/ " +
					"AND " +
						"sad.office_cd = /*officeCd*/ " +
					"AND " + 
						"sad.sad_open_date BETWEEN CAST(/*startTime*/ as date) AND CAST(/*endTime*/ as  date) " +
					"AND " +
						"gma.material_cd = /*materialCd*/ " +
					"GROUP BY " +
						"material_cd, sal_open_date " +
				") as goodsIn " +
				"ON " +
					"monthly.month = goodsIn.sal_open_date " +
				"GROUP BY " +    
					"monthly.month,goodsIn.material_cd " +   
				"ORDER BY " +     
					"monthly.month "
			)
	@Arguments({"companyCd","materialCd","startTime","endTime","officeCd"})
	public List<MaterialAnalyzeDataDto> selectSumMaterial(Integer companyCd,Integer materialCd,String startTime,String endTime,Integer officeCd); 

}
