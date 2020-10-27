/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;
import java.util.Map;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.OrderListDetailsDto;

/**
 * 注文リスト明細DAO
 * @author shirokawa
 */
@S2Dao(bean=OrderListDetailsDto.class)
public interface OrderListDetailsDao {

	/**
	 * @return
	 */
	public OrderListDetailsDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param orderListNo
	 * @param goodsId
	 * @param goodsSalesKbn
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "order_list_no", "goods_id",
			"goods_sales_kbn" })
	public OrderListDetailsDto selectById(Integer companyCd, Integer officeCd,
			Integer orderListNo, String goodsId, String goodsSalesKbn);

	/**
	 * 注文リストNOから件数取得
	 * @param companyCd
	 * @param officeCd
	 * @param orderListNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"order_list_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND order_list_no = /*orderListNo*/ " +
				"/*IF inputFlg*/AND order_cnt > 0 /*END*/ ")
	@Arguments({ "companyCd", "officeCd", "orderListNo", "inputFlg" })
	public int selectCntByOrderListNo(Integer companyCd, Integer officeCd, Integer orderListNo, boolean inputFlg);

	/**
	 * 注文リストNOから取得
	 * @param companyCd
	 * @param officeCd
	 * @param orderListNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"order_list_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND order_list_no = /*orderListNo*/ " +
				"/*IF inputFlg*/AND order_cnt > 0 /*END*/ " +
			"ORDER BY " +
				"goods_name_kana ASC, " +
				"goods_name ASC, " +
				"supplier_name_kana ASC, " +
				"supplier_name ASC, " +
				"supplier_cd ASC, " +
				"goods_sales_kbn ASC, " +
				"goods_id ASC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "companyCd", "officeCd", "orderListNo", "inputFlg", "dispCntFrom", "dispCnt" })
	public List<OrderListDetailsDto> selectByOrderListNo(Integer companyCd, Integer officeCd, Integer orderListNo, boolean inputFlg, int dispCntFrom, int dispCnt);

	/**
	 * @param orderListDetailsDto
	 * @return
	 */
	public int insert(OrderListDetailsDto orderListDetailsDto);

	/**
	 * @param orderListDetailsDto
	 * @return
	 */
	public int update(OrderListDetailsDto orderListDetailsDto);

	/**
	 * @param orderListDetailsDto
	 * @return
	 */
	public int delete(OrderListDetailsDto orderListDetailsDto);

	/**
	 * テーブルのカラム情報を取得
	 * @return
	 */
	@Sql("SELECT " +
			"psat.relname	as TABLE_NAME, " +
			"pa.attname		as COLUMN_NAME, " +
			"pd.description	as COLUMN_COMMENT " +
		"FROM " +
			"pg_stat_all_tables	psat " +
			",pg_description	pd " +
			",pg_attribute		pa " +
		"WHERE " +
			"psat.schemaname=(select schemaname from pg_stat_user_tables where relname = 'goods_in_out_input_temp') " +
			"AND psat.relname='order_list_details' " +
			"AND psat.relid=pd.objoid " +
			"AND pd.objsubid<>0 " +
			"AND pd.objoid=pa.attrelid " +
			"AND pd.objsubid=pa.attnum " +
		"ORDER BY " +
			"pd.objsubid "
		)
	public List<Map<String, String>> getColumnInfo();

	/**
	 * 商品入庫管理テーブルの入庫NOを設定する
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param goodsSalesKbn
	 * @param orderListNo
	 * @param gimdTermId
	 * @param gimdGoodsInNo
	 * @param userId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"order_list_details " +
			"SET " +
				"gimd_office_cd = /*gimdOfficeCd*/, " +
				"gimd_term_id = /*gimdTermId*/, " +
				"gimd_goods_in_no = /*gimdGoodsInNo*/, " +
				"upd_user = /*userId*/, " +
				"upd_date = current_timestamp " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND goods_id = /*goodsId*/ " +
				"AND goods_sales_kbn = /*goodsSalesKbn*/ " +
				"AND order_list_no = /*orderListNo*/ ")
	@Arguments({"companyCd", "officeCd", "goodsId", "goodsSalesKbn", "orderListNo", "gimdOfficeCd", "gimdTermId", "gimdGoodsInNo", "userId"})
	public int updateGimdGoodsInNo(Integer companyCd, Integer officeCd, String goodsId, String goodsSalesKbn, Integer orderListNo,
			Integer gimdOfficeCd, String gimdTermId, Integer gimdGoodsInNo, String userId);

	/**
	 * 注文数を更新する
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param goodsSalesKbn
	 * @param orderListNo
	 * @param orderCnt
	 * @param userId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"order_list_details " +
			"SET " +
				"order_cnt = /*orderCnt*/, " +
				"upd_user = /*userId*/, " +
				"upd_date = current_timestamp " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND goods_id = /*goodsId*/ " +
				"AND goods_sales_kbn = /*goodsSalesKbn*/ " +
				"AND order_list_no = /*orderListNo*/ ")
	@Arguments({"companyCd", "officeCd", "goodsId", "goodsSalesKbn", "orderListNo", "orderCnt", "userId"})
	public int updateOrderCnt(Integer companyCd, Integer officeCd, String goodsId, String goodsSalesKbn, Integer orderListNo,
			Integer orderCnt, String userId);
}
