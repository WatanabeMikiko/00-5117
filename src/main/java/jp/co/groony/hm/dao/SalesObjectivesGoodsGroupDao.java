/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.SalesObjectivesGoodsGroupDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 売上目標（商品グループ単位）DAO
 * @author fukuie
 */
@S2Dao(bean=SalesObjectivesGoodsGroupDto.class)
public interface SalesObjectivesGoodsGroupDao {

	/**
	 * @return
	 */
	public SalesObjectivesGoodsGroupDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param goodsGroup
	 * @param objectivesDate
	 * @return
	 */
	@Arguments( { "company_cd", "office_cd", "goods_group", "objectives_date" })
	public SalesObjectivesGoodsGroupDto selectById(Integer companyCd, Integer officeCd,
			String goodsGroup, Timestamp objectivesDate);
	
	/**
	 * 初回売上目標データ取得
	 */
	@Sql(
			"SELECT objectives_date " +
			"FROM sales_objectives_goods_group " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"ORDER BY objectives_date ASC " +
			"limit 1 "
			)
	@Arguments( { "companyCd", "officeCd" } )
	public Timestamp selByFast( Integer companyCd,Integer officeCd );
	
	/**
	 * 最新日付売上目標データ取得
	 */
	@Sql(
			"SELECT objectives_date " +
			"FROM sales_objectives_goods_group " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"ORDER BY objectives_date DESC " +
			"limit 1 "
			)
	@Arguments( { "companyCd", "officeCd" } )
	public Timestamp selByLast( Integer companyCd,Integer officeCd );
	
	/**
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT to_char(objectives_date,'YYYY-MM') AS yearMonth " +
			"FROM sales_objectives_goods_group " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_Cd = /*officeCd*/ " +
			"ORDER BY objectives_date DESC " +
			"LIMIT 1 "
	)
	@Arguments( { "companyCd", "officeCd" })
	public String selectToDate(Integer companyCd, Integer officeCd);
	
	
	
	/**
	 * 月間日別商品グループ別売上取得
	 * @param skey　:会社コード　オフィスコード　集計月の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"sogg.company_cd, " +
				"sogg.office_cd, " +
				"gg.goods_group, " +
				"day.open_date AS objectives_date, " +
				"sogg.objectives_proceeds AS objectivesProceeds, " +
				"sogg.reg_user, " +
				"sogg.reg_date, " +
				"sogg.upd_user, " +
				"sogg.upd_date " +
			"FROM (" +
				"SELECT " +
					"gg1.goods_group,gg1.dsp_order " +
				"FROM " +
					"goods_group gg1 " +
				"INNER JOIN " + 
					"tenpo_group_mapping tgm " + 
				"ON " + 
					"gg1.tenpo_group_no = tgm.tenpo_group_no " + 
				"WHERE " +
					"gg1.company_cd = /*companyCd*/ " + 
					"AND tgm.office_cd = /*officeCd*/ " +
			") gg " +
			"CROSS JOIN (" +
				"SELECT " +
					"to_timestamp(to_char(to_date(/*date*/, 'YYYY-MM-DD') + (cast('1 days' AS INTERVAL) * days_count),'YYYY-MM-DD'),'YYYY-MM-DD') AS open_date  " +
				"FROM " +
					"days " +
				"WHERE " +
					"days_count < " +
						"case date_part('month', to_date(/*date*/, 'YYYY-MM-DD')) " +
							"when 1 then 31 " +
							"when 2 then " +
								"case date_part('doy', to_date(to_char(to_date(/*date*/, 'YYYY-MM-DD'), 'yyyy-12-31'), 'yyyy-mm-dd')) " +
									"when 365 then 28 " +
									"else 29 " +
								"end " +
							"when 3 then 31 " +
							"when 4 then 30 " +
							"when 5 then 31 " +
							"when 6 then 30 " +
							"when 7 then 31 " +
							"when 8 then 31 " +
							"when 9 then 30 " +
							"when 10 then 31 " +
							"when 11 then 30 " +
							"when 12 then 31 " +
						"end " +
				") AS day " +
			"LEFT JOIN " +
				"sales_objectives_goods_group sogg " +
			"ON " +
				"sogg.company_cd = /*companyCd*/ " +
				"AND sogg.office_cd = /*officeCd*/ " +
				"AND sogg.goods_group = gg.goods_group " +
				"AND sogg.objectives_date = day.open_date " +
			"ORDER BY " +
				"day.open_date ASC,gg.dsp_order ASC "
			)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<SalesObjectivesGoodsGroupDto> selectSalesObjectivesMonth( Integer companyCd,Integer officeCd, Timestamp date );

	/**
	 * 月間日別商品グループ別売上取得
	 * @param skey　:会社コード　オフィスコード　集計月の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"gg.goods_group, " +
				"SUM(sogg.objectives_proceeds) AS totalObjectivesProceeds " +
			"FROM (" +
				"SELECT " +
					"gg1.goods_group,gg1.dsp_order " +
				"FROM " +
					"goods_group gg1 " +
				"INNER JOIN " + 
					"tenpo_group_mapping tgm " + 
				"ON " + 
					"gg1.tenpo_group_no = tgm.tenpo_group_no " + 
				"WHERE " +
					"gg1.company_cd = /*companyCd*/ " + 
					"AND tgm.office_cd = /*officeCd*/ " +
			") gg " +
			"LEFT JOIN " +
				"sales_objectives_goods_group sogg " +
			"ON " +
				"sogg.company_cd = /*companyCd*/ " +
				"AND sogg.office_cd = /*officeCd*/ " +
				"AND sogg.goods_group = gg.goods_group " +
				"AND to_char(sogg.objectives_date,'YYYY-MM') = to_char(to_date(/*date*/,'YYYY-MM-DD'),'YYYY-MM') " +
			"GROUP BY gg.goods_group,gg.dsp_order " +
			"ORDER BY " +
				"gg.dsp_order ASC "
			)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<SalesObjectivesGoodsGroupDto> selectTotalSalesObjectivesMonth( Integer companyCd,Integer officeCd, Timestamp date );
	
	/**
	 * @param dto
	 * @return
	 */
	public int insert(SalesObjectivesGoodsGroupDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(SalesObjectivesGoodsGroupDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(SalesObjectivesGoodsGroupDto dto);
	
	/**
	 * @param 
	 * @return
	 */
	@Sql(
			"DELETE " +
			"FROM sales_objectives_goods_group " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND goods_group = /*goodsGroup*/ " +
			"AND to_char(objectives_date,'YYYY-MM-DD') = to_char(to_date(/*date*/,'YYYY-MM-DD'),'YYYY-MM-DD') "

	)
	@Arguments({ "companyCd", "officeCd", "goodsGroup","date" })
	public int deleteGoods(Integer companyCd,Integer officeCd,String goodsGroup,Timestamp date);

}
