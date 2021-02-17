package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.OrderListInputTempSaveDataDto;

/**
 * 注文リスト入力一時保存データDAO
 * @author shirokawa
 */
@S2Dao(bean=OrderListInputTempSaveDataDto.class)
public interface OrderListInputTempSaveDataDao {

	/**
	 * @return
	 */
	public OrderListInputTempSaveDataDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @param goodsId
	 * @param goodsSalesKbn
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "ha_user_id", "goods_id", "goods_sales_kbn" })
	public OrderListInputTempSaveDataDto selectById(Integer companyCd, Integer officeCd, String haUserId,
			String goodsId, String goodsSalesKbn);

	/**
	 * 該当ユーザのデータが存在するか？
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @return
	 */
	@Sql(	"SELECT " +
				"EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"order_list_input_temp_save_data " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND office_cd = /*officeCd*/ " +
						"AND ha_user_id = /*haUserId*/ " +
				")")
	@Arguments({"companyCd", "officeCd", "haUserId"})
	public boolean selectExistsByHaUserId(Integer companyCd, Integer officeCd, String haUserId);

	/**
	 * @param orderListInputTempSaveDataDto
	 * @return
	 */
	public int insert(OrderListInputTempSaveDataDto orderListInputTempSaveDataDto);

	/**
	 * 注文リスト入力一時テーブルからインサートする
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @return
	 */
	@Sql(	"INSERT INTO " +
				"order_list_input_temp_save_data( " +
					"company_cd, " +
					"office_cd, " +
					"ha_user_id, " +
					"goods_id, " +
					"goods_sales_kbn, " +
					"goods_name, " +
					"goods_name_kana, " +
					"goods_group, " +
					"goods_group_name, " +
					"goods_stock_cnt, " +
					"goods_proper_stock_cnt, " +
					"order_cnt, " +
					"order_cnt_input_flg, " +
					"supplier_cd, " +
					"supplier_name, " +
					"supplier_name_kana, " +
					"supplier_tel, " +
					"supplier_fax, " +
					"supplier_mail_address, " +
					"supplier_address, " +
					"upd_protect, " +
					"order_goods_cost, " +
					"reg_user, " +
					"reg_date, " +
					"upd_user, " +
					"upd_date " +
				") " +
			"SELECT " +
				"company_cd, " +
				"office_cd, " +
				"/*haUserId*/ AS ha_user_id, " +
				"goods_id, " +
				"goods_sales_kbn, " +
				"goods_name, " +
				"goods_name_kana, " +
				"goods_group, " +
				"goods_group_name, " +
				"goods_stock_cnt, " +
				"goods_proper_stock_cnt, " +
				"order_cnt, " +
				"order_cnt_input_flg, " +
				"supplier_cd, " +
				"supplier_name, " +
				"supplier_name_kana, " +
				"supplier_tel, " +
				"supplier_fax, " +
				"supplier_mail_address, " +
				"supplier_address, " +
				"upd_protect, " +
				"order_goods_cost, " +
				"/*haUserId*/ AS reg_user, " +
				"current_timestamp AS reg_date , " +
				"/*haUserId*/ AS upd_user , " +
				"current_timestamp AS upd_date " +
			"FROM " +
				"order_list_input_temp " +
			"WHERE " +
				"session_id = /*sessionId*/ " +
				"AND company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ ")
	@Arguments({"sessionId", "companyCd", "officeCd", "haUserId"})
	public int insertFromOrderListInputTemp(String sessionId, Integer companyCd, Integer officeCd, String haUserId);

	/**
	 * @param orderListInputTempSaveDataDto
	 * @return
	 */
	public int update(OrderListInputTempSaveDataDto orderListInputTempSaveDataDto);

	/**
	 * @param orderListInputTempSaveDataDto
	 * @return
	 */
	public int delete(OrderListInputTempSaveDataDto orderListInputTempSaveDataDto);

	/**
	 * 該当ユーザのデータを削除する
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"order_list_input_temp_save_data " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND ha_user_id = /*haUserId*/ ")
	@Arguments({"companyCd", "officeCd", "haUserId"})
	public int deleteByHaUserId(Integer companyCd, Integer officeCd, String haUserId);

}
