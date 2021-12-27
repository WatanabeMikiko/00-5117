/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsProperStockTempDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author shirokawa
 *
 */
@S2Dao(bean=GoodsProperStockTempDto.class)
public interface GoodsProperStockTempDao {

	/**
	 * @return
	 */
	public GoodsProperStockTempDto[] selectAll();

	/**
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param goodsSalesKbn
	 * @return
	 */
	@Arguments({ "session_id", "company_cd", "office_cd", "goods_id",
			"goods_sales_kbn" })
	public GoodsProperStockTempDto selectById(String sessionId,
			Integer companyCd, Integer officeCd, String goodsId,
			String goodsSalesKbn);

	/**
	 * 店舗ごとの件数取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"goods_proper_stock_temp " +
			"WHERE " +
				"session_id = /*sessionId*/ " +
				"AND company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"/*IF goodsSalesKbn != null*/AND goods_sales_kbn = /*goodsSalesKbn*/ /*END*/ " +
				"/*IF schGoodsName != null*/AND (goods_name LIKE '%' || /*schGoodsName*/ || '%' OR goods_name_kana LIKE '%' || /*schGoodsName*/ || '%') /*END*/ ")
	@Arguments({ "sessionId", "companyCd", "officeCd", "goodsSalesKbn" , "schGoodsName" })
	public int selectCountBySessionIdOfficeCd(String sessionId,Integer companyCd, Integer officeCd, String goodsSalesKbn, String schGoodsName);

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
				"goods_proper_stock_temp " +
			"WHERE " +
				"session_id = /*sessionId*/ " +
				"AND company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"/*IF goodsSalesKbn != null*/AND goods_sales_kbn = /*goodsSalesKbn*/ /*END*/ " +
				"/*IF schGoodsName != null*/AND (goods_name LIKE '%' || /*schGoodsName*/ || '%' OR goods_name_kana LIKE '%' || /*schGoodsName*/ || '%') /*END*/ " +
			"ORDER BY " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_ASC*/goods_name_kana ASC, goods_name ASC, /*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_DESC*/goods_name_kana DESC, goods_name DESC, /*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LAST_WEEK_GOODS_OUT_CNT_ASC*/last_week_goods_out_cnt ASC, /*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LAST_WEEK_GOODS_OUT_CNT_DESC*/last_week_goods_out_cnt DESC, /*END*/ " + 
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LAST_MONTH_GOODS_OUT_CNT_ASC*/last_month_goods_out_cnt ASC, /*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LAST_MONTH_GOODS_OUT_CNT_DESC*/last_month_goods_out_cnt DESC, /*END*/ " + 
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_WEEKLY_AVERAGE_GOODS_OUT_CNT_ASC*/weekly_average_goods_out_cnt ASC, /*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_WEEKLY_AVERAGE_GOODS_OUT_CNT_DESC*/weekly_average_goods_out_cnt DESC, /*END*/ " + 
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MONTHLY_AVERAGE_GOODS_OUT_CNT_ASC*/monthly_average_goods_out_cnt ASC, /*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_MONTHLY_AVERAGE_GOODS_OUT_CNT_DESC*/monthly_average_goods_out_cnt DESC, /*END*/ " + 
				"goods_sales_kbn ASC, " +
				"goods_group ASC, " +
				"goods_id ASC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "sessionId", "companyCd", "officeCd", "goodsSalesKbn", "schGoodsName", "sortType", "dispCntFrom", "dispCnt" })
	public List<GoodsProperStockTempDto> selectBySessionIdOfficeCd(String sessionId,Integer companyCd, Integer officeCd, String goodsSalesKbn, String schGoodsName, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * @param goodsProperStockTempDto
	 * @return
	 */
	public int insert(GoodsProperStockTempDto goodsProperStockTempDto);

	/**
	 * 適正在庫一時テーブル作成
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @return
	 */
	@Sql(	"INSERT INTO goods_proper_stock_temp( " +
				"session_id, " +
				"company_cd, " +
				"office_cd, " +
				"goods_id, " +
				"goods_sales_kbn, " +
				"goods_name, " +
				"goods_name_kana, " +
				"goods_kashira, " +
				"goods_group, " +
				"goods_group_name, " +
				"last_month_goods_out_cnt, " +
				"last_week_goods_out_cnt, " +
				"monthly_average_goods_out_cnt, " +
				"weekly_average_goods_out_cnt, " +
				"goods_proper_stock_cnt, " +
				"reg_user, " +
				"reg_date, " +
				"upd_user, " +
				"upd_date " +
			") " +
			"SELECT " +
				"/*sessionId*/ AS session_id, " +
				"/*companyCd*/ AS company_cd, " +
				"/*officeCd*/ AS office_cd, " +
				"goods.goods_id, " +
				"goods.goods_sales_kbn, " +
				"goods.goods_name, " +
				"goods.goods_name_kana, " +
				"goods.goods_kashira, " +
				"goods.goods_group, " +
				"goods.goods_group_name, " +
				"COALESCE(giolm.last_month_goods_out_cnt,0) AS last_month_goods_out_cnt, " +
				"COALESCE(giolw.last_week_goods_out_cnt,0) AS last_week_goods_out_cnt, " +
				"COALESCE(gioam.monthly_average_goods_out_cnt,0) AS monthly_average_goods_out_cnt, " +
				"COALESCE(gioaw.weekly_average_goods_out_cnt,0) AS weekly_average_goods_out_cnt, " +
				"COALESCE(gps.goods_proper_stock_cnt,0) AS goods_proper_stock_cnt, " +
				"/*haUserId*/ AS reg_user, " +
				"current_timestamp AS reg_date, " +
				"/*haUserId*/ AS upd_user, " +
				"current_timestamp AS upd_date " +
			"FROM ( " +
				"SELECT " +
					"g.gds_goods_id AS goods_id, " +
					"g.gds_sales_kbn AS goods_sales_kbn, " +
					"g.gds_goods_name AS goods_name, " +
					"g.gds_goods_name_kana AS goods_name_kana, " +
					"g.gds_goods_kashira AS goods_kashira, " +
					"g.tenpo_group_no, " +
					"gg.goods_group, " +
					"gg.goods_group_name " +
				"FROM " +
					"goods g " +
				"LEFT JOIN " +
					"goods_group gg " +
				"ON " +
					"gg.company_cd = /*companyCd*/ " +
					"AND g.gds_goods_group = gg.goods_group " +
					"AND g.tenpo_group_no = gg.tenpo_group_no " +
				"WHERE " +
					"g.company_cd = /*companyCd*/ " +
					"AND g.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +
				"UNION ALL " +
				"SELECT " +
					"gw.gw_goods_work_id AS goods_id, " +
					"gw.gw_sales_kbn AS goods_sales_kbn, " +
					"gw.gw_goods_work_name AS goods_name, " +
					"gw.gw_goods_work_name_kana AS goods_name_kana, " +
					"gw.gw_goods_work_kashira AS goods_kashira, " +
					"gw.tenpo_group_no, " +
					"ggw.goods_group_work AS goods_group, " +
					"ggw.goods_group_work_name AS goods_group_name " +
				"FROM " +
					"goods_work gw " +
				"LEFT JOIN " +
					"goods_group_work ggw " +
				"ON " +
					"ggw.company_cd = /*companyCd*/ " +
					"AND gw.gw_goods_group_work = ggw.goods_group_work " +
					"AND gw.tenpo_group_no = ggw.tenpo_group_no " +
				"WHERE " +
					"gw.company_cd = /*companyCd*/ " +
			") goods " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"tgm.company_cd = /*companyCd*/ " +
				"AND tgm.office_cd = /*officeCd*/ " +
				"AND goods.tenpo_group_no = tgm.tenpo_group_no " +
			"LEFT JOIN " +
				"goods_proper_stock gps " +
			"ON " +
				"gps.company_cd = /*companyCd*/ " +
				"AND gps.office_cd = /*officeCd*/ " +
				"AND goods.goods_id = gps.goods_id " +
				"AND goods.goods_sales_kbn = gps.goods_sales_kbn " +
			"LEFT JOIN ( " +
				"SELECT " +
					"goods_id, " +
					"goods_sales_kbn, " +
					"SUM(goods_out_cnt) AS last_month_goods_out_cnt " +
				"FROM " +
					"goods_in_out " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND to_char(goods_in_out_date,'YYYYMM') = to_char(current_timestamp + '-1 months','YYYYMM') " +
				"GROUP BY " +
					"goods_id, " +
					"goods_sales_kbn " +
			") giolm " +
			"ON " +
				"goods.goods_id = giolm.goods_id " +
				"AND goods.goods_sales_kbn = giolm.goods_sales_kbn " +
			"LEFT JOIN ( " +
				"SELECT " +
					"goods_id, " +
					"goods_sales_kbn, " +
					"SUM(goods_out_cnt) AS last_week_goods_out_cnt " +
				"FROM " +
					"goods_in_out " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND to_char(goods_in_out_date,'IYYYIW') = to_char(current_timestamp + '-7 days','IYYYIW') " +
				"GROUP BY " +
					"goods_id, " +
					"goods_sales_kbn " +
			") giolw " +
			"ON " +
				"goods.goods_id = giolw.goods_id " +
				"AND goods.goods_sales_kbn = giolw.goods_sales_kbn " +
			"LEFT JOIN ( " +
				"SELECT " +
					"goods_id, " +
					"goods_sales_kbn, " +
					"AVG(month_goods_out_cnt) AS monthly_average_goods_out_cnt " +
				"FROM ( " +
					"SELECT " +
						"goods_id, " +
						"goods_sales_kbn, " +
						"to_char(goods_in_out_date,'YYYYMM') AS month_str, " +
						"SUM(goods_out_cnt) AS month_goods_out_cnt " +
					"FROM " +
						"goods_in_out " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND office_cd = /*officeCd*/ " +
						"AND NOT to_char(goods_in_out_date,'YYYYMM') = to_char(current_timestamp,'YYYYMM') " +
					"GROUP BY " +
						"goods_id, " +
						"goods_sales_kbn, " +
						"month_str " +
				") giosm " +
				"GROUP BY " +
					"goods_id, " +
					"goods_sales_kbn " +
			") gioam " +
			"ON " +
				"goods.goods_id = gioam.goods_id " +
				"AND goods.goods_sales_kbn = gioam.goods_sales_kbn " +
			"LEFT JOIN ( " +
				"SELECT " +
					"goods_id, " +
					"goods_sales_kbn, " +
					"CAST(AVG(weekly_goods_out_cnt) AS INTEGER) AS weekly_average_goods_out_cnt " +
				"FROM ( " +
					"SELECT " +
						"goods_id, " +
						"goods_sales_kbn, " +
						"to_char(goods_in_out_date,'IYYYIW') AS week_str, " +
						"SUM(goods_out_cnt) AS weekly_goods_out_cnt " +
					"FROM " +
						"goods_in_out " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND office_cd = /*officeCd*/ " +
						"AND NOT to_char(goods_in_out_date,'IYYYIW') = to_char(current_timestamp,'IYYYIW') " +
					"GROUP BY " +
						"goods_id, " +
						"goods_sales_kbn, " +
						"week_str " +
				") giosw " +
				"GROUP BY " +
					"goods_id, " +
					"goods_sales_kbn " +
			") gioaw " +
			"ON " +
				"goods.goods_id = gioaw.goods_id " +
				"AND goods.goods_sales_kbn = gioaw.goods_sales_kbn ")
	@Arguments( { "sessionId", "companyCd", "officeCd", "haUserId" })
	public int insertInputList(String sessionId, Integer companyCd, Integer officeCd, String haUserId);

	/**
	 * @param goodsProperStockTempDto
	 * @return
	 */
	public int update(GoodsProperStockTempDto goodsProperStockTempDto);

	/**
	 * @param goodsProperStockTempDto
	 * @return
	 */
	public int delete(GoodsProperStockTempDto goodsProperStockTempDto);
	
	/**
	 * セッションIDが一致するレコードをすべて削除
	 * @param sessionId セッションID
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"goods_proper_stock_temp " +
			"WHERE " +
				"session_id = /*sessionId*/ "
			)
	@Arguments( {"sessionId"})
	public void deleteAllSelect(String sessionId);

	/**
	 * 5時間前のレコードを削除
	 * @return
	 */
	@Sql("DELETE FROM goods_proper_stock_temp WHERE to_char(reg_date, 'yyyymmddhh24miss') < to_char(current_timestamp + '-5 hours', 'yyyymmddhh24miss')")
	public void delete5Hour();

}
