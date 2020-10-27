package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.GoodsSelectTempDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=GoodsSelectTempDto.class)
public interface GoodsSelectTempDao {
	/**
	 * 選択対象商品の一時データ作成
	 * @param sessionId
	 * @param goodsOrderTarget
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"INSERT INTO goods_select_temp (" +
			"session_id, " +
			"company_cd, " +
			"office_cd, " +
			"goods_id, " +
			"goods_sales_kbn, " +
			"goods_name, " +
			"goods_name_kana, " +
			"goods_group, " +
			"public_goods_cd, " +
			"reg_user, " +
			"reg_date, " +
			"upd_user, " +
			"upd_date" +
		") " +
		"SELECT " +
			"session_id, " +
			"company_cd, " +
			"office_cd, " +
			"goods_id, " +
			"goods_sales_kbn, " +
			"goods_name, " +
			"goods_name_kana, " +
			"goods_group, " +
			"public_goods_cd, " +
			"/*haUserId*/ AS reg_user, " +
			"current_timestamp AS reg_date, " +
			"/*haUserId*/ AS upd_user, " +
			"current_timestamp AS upd_date " +
		"FROM " +
			"goods_in_out_input_temp " +
		"WHERE " +
			"session_id = /*sessionId*/ " +
			"AND goods_order_target = /*goodsOrderTarget*/ "
	)
	@Arguments( { "sessionId", "goodsOrderTarget", "haUserId" })
	public int insertGoodsSelectFromGoodsInOutInputTemp(String sessionId, Boolean goodsOrderTarget, String haUserId);

	/**
	 * 選択対象商品の件数取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(*) " +
			"FROM " +
				"goods_select_temp " +
			"WHERE " +
				"session_id = /*sessionId*/ " +
				"AND company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"/*IF goodsSalesKbn != null*/AND goods_sales_kbn = /*goodsSalesKbn*/ /*END*/ " +
				"/*IF schGoodsName != null*/AND (goods_name LIKE '%' || /*schGoodsName*/ || '%' OR goods_name_kana LIKE '%' || /*schGoodsName*/ || '%') /*END*/ ")
	@Arguments({ "sessionId", "companyCd", "officeCd", "goodsSalesKbn" , "schGoodsName" })
	public int selectCountBySessionIdOfficeCd(String sessionId,Integer companyCd, Integer officeCd, String goodsSalesKbn, String schGoodsName);

	/**
	 * 選択対象商品のデータ取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"goods_select_temp " +
			"WHERE " +
				"session_id = /*sessionId*/ " +
				"AND company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"/*IF goodsSalesKbn != null*/AND goods_sales_kbn = /*goodsSalesKbn*/ /*END*/ " +
				"/*IF schGoodsName != null*/AND (goods_name LIKE '%' || /*schGoodsName*/ || '%' OR goods_name_kana LIKE '%' || /*schGoodsName*/ || '%') /*END*/ " +
			"ORDER BY " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSID_ASC*/public_goods_cd ASC, /*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSID_DESC*/public_goods_cd DESC, /*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_ASC*/goods_name_kana ASC, goods_name ASC, /*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_DESC*/goods_name_kana DESC, goods_name ASC, /*END*/ " +
				"goods_sales_kbn ASC, " +
				"goods_group ASC, " +
				"goods_id ASC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments( { "sessionId", "companyCd", "officeCd", "goodsSalesKbn", "schGoodsName", "sortType", "dispCntFrom", "dispCnt" })
	public List<GoodsSelectTempDto> selectBySessionIdOfficeCd(String sessionId, Integer companyCd, Integer officeCd, String goodsSalesKbn, String schGoodsName, String sortType, int dispCntFrom, int dispCnt) ;

	/**
	 * 選択対象商品のデータ取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_select_temp " +
			"SET " +
				"goods_select_target	= /*goodsSelectTarget*/, " +
				"upd_user				= /*updUser*/, " +
				"upd_date				= current_timestamp " +
			"WHERE " +
				"session_id = /*sessionId*/ " +
				"AND company_cd			= /*companyCd*/ " +
				"AND office_cd			= /*officeCd*/ " +
				"AND goods_id			= /*goodsId*/ " +
				"AND goods_sales_kbn	= /*goodsSalesKbn*/ ")
	@Arguments( { "sessionId", "companyCd", "officeCd", "goodsId", "goodsSalesKbn", "goodsSelectTarget", "updUser" })
	public int updateSetWhere(String sessionId, Integer companyCd, Integer officeCd, String goodsId, String goodsSalesKbn, Boolean goodsSelectTarget, String updUser) ;

	/**
	 * セッションIDが一致するレコードをすべて削除
	 * @param sessionId セッションID
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"goods_select_temp " +
			"WHERE " +
				"session_id = /*sessionId*/ " +
				"OR to_char(reg_date, 'yyyymmddhh24miss') < to_char(current_timestamp + '-5 hours', 'yyyymmddhh24miss') "
			)
	@Arguments( {"sessionId"})
	public void deleteAllSelect(String sessionId);

}
