package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HaUserNotGoodsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * スタッフ対応不可能商品Dao
 * @author shirokawa
 */
@S2Dao(bean=HaUserNotGoodsDto.class)
public interface HaUserNotGoodsDao {

	/**
	 * @return
	 */
	public HaUserNotGoodsDto[] selectAll();

	/**
	 * @param companyCd
	 * @param haUserId
	 * @param hungGoodsId
	 * @return
	 */
	@Arguments({ "company_cd", "ha_user_id", "hung_goods_id" })
	public HaUserNotGoodsDto selectById(Integer companyCd, String haUserId,
			String hungGoodsId);

	/**
	 * ユーザIDから対応不可能商品リストを取得する
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(	"SELECT " +
				"g.* " +
			"FROM " +
				"ha_user_not_goods hung " +
			"INNER JOIN " +
				"goods g " +
			"ON " +
				"g.company_cd = /*companyCd*/ " +
				"AND g.gds_goods_id = hung.hung_goods_id " +
			"WHERE " +
				"hung.company_cd = /*companyCd*/ " +
				"AND hung.ha_user_id = /*haUserId*/ ")
	@Arguments({ "companyCd", "haUserId" })
	public List<GoodsDto> selectGoodsListByHaUserId(Integer companyCd, String haUserId);

	/**
	 * ユーザID、商品コードにより対応可否を返す
	 * true:対応可
	 * @param companyCd
	 * @param haUserId
	 * @param goodsId
	 * @return
	 */
	@Sql(	"SELECT " +
				"case when count(1) > 0 then false else true end " +
			"FROM " +
				"ha_user_not_goods hung " +
			"INNER JOIN " +
				"goods g " +
			"ON " +
				"g.company_cd = /*companyCd*/ " +
				"AND g.gds_goods_id = hung.hung_goods_id " +
			"WHERE " +
				"hung.company_cd = /*companyCd*/ " +
				"AND hung.ha_user_id = /*haUserId*/ " +
				"AND hung.hung_goods_id = /*goodsId*/ ")
	@Arguments({ "companyCd", "haUserId", "goodsId" })
	public boolean selectGoodsListByHaUserIdAndGoodsId(Integer companyCd, String haUserId, String goodsId);


	/**
	 * 対応不可能商品IDリスト
	 * @param companyCd
	 * @param haUserIdList 店舗内の全スタッフ
	 * @param goodsIdList 予約商品
	 * @return
	 */
	@Sql(
		"select hung_goods_id from ha_user_not_goods " +
		"where " +
		"company_cd = /*companyCd*/ " +
		"and ha_user_id in /*haUserIdList*/('user1', 'user2') " +
		"and hung_goods_id in /*goodsIdList*/('bbb', 'aaa') " +
		"order by hung_goods_id"
		)
	@Arguments({ "companyCd", "haUserIdList", "goodsIdList" })
	public List<String> selectNoHandleGoodsIdList(Integer companyCd, List<String> haUserIdList, List<String> goodsIdList);

	/**
	 * @param haUserNotGoodsDto
	 * @return
	 */
	public int insert(HaUserNotGoodsDto haUserNotGoodsDto);

	/**
	 * リストからインサート
	 * @param haUserNotGoodsDtoList
	 * @return
	 */
	public int insertList(List<HaUserNotGoodsDto> haUserNotGoodsDtoList);

	/**
	 * @param haUserNotGoodsDto
	 * @return
	 */
	public int update(HaUserNotGoodsDto haUserNotGoodsDto);

	/**
	 * @param haUserNotGoodsDto
	 * @return
	 */
	public int delete(HaUserNotGoodsDto haUserNotGoodsDto);

	/**
	 * ユーザIDから全ての対応不可能商品を削除する
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"ha_user_not_goods " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND ha_user_id = /*haUserId*/ ")
	@Arguments({ "companyCd", "haUserId" })
	public int deleteByHaUserId(Integer companyCd, String haUserId);

}
