/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsStocktakingDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 商品棚卸DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=GoodsStocktakingDto.class)
public interface GoodsStocktakingDao {

	/**
	 * @return
	 */
	public GoodsStocktakingDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param goodsStocktakingNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "goods_stocktaking_no" })
	public GoodsStocktakingDto selectById(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo);

	/**
	 * オフィスコードから完了した棚卸一覧を取得（棚卸日時順）（集計棚卸含まない表示向け）
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"goods_stocktaking " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND goods_stocktaking_status_kbn = '" + HmConst.GOODS_STOCKTAKING_STATUS_KBN_END + "' " +
				"AND NOT goods_stocktaking_aggregate_flg " +
			"ORDER BY " +
				"goods_stocktaking_date DESC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "companyCd", "officeCd", "dispCntFrom", "dispCnt" })
	public List<GoodsStocktakingDto> selectEndListByOfficeCd(Integer companyCd, Integer officeCd, int dispCntFrom, int dispCnt);

	/**
	 * オフィスコードから完了した棚卸件数を取得（集計棚卸含まない表示向け）
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"goods_stocktaking " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND goods_stocktaking_status_kbn = '" + HmConst.GOODS_STOCKTAKING_STATUS_KBN_END + "' " +
				"AND NOT goods_stocktaking_aggregate_flg " )
	@Arguments({ "companyCd", "officeCd" })
	public int selectCntEndListByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * オフィスコードから中止を除く最後の棚卸を取得（集計棚卸含むシステム向け）
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"goods_stocktaking " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND NOT goods_stocktaking_status_kbn = '" + HmConst.GOODS_STOCKTAKING_STATUS_KBN_CANCEL + "' " +
			"ORDER BY " +
				"goods_stocktaking_date DESC " +
			"LIMIT 1 ")
	@Arguments({ "companyCd", "officeCd" })
	public GoodsStocktakingDto selectLastByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * オフィスコードから完了した最後の棚卸を取得（集計棚卸含まない表示向け）
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"goods_stocktaking " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND goods_stocktaking_status_kbn = '" + HmConst.GOODS_STOCKTAKING_STATUS_KBN_END + "' " +
				"AND NOT goods_stocktaking_aggregate_flg " +
			"ORDER BY " +
				"goods_stocktaking_date DESC " +
			"LIMIT 1 ")
	@Arguments({ "companyCd", "officeCd" })
	public GoodsStocktakingDto selectLastEndByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 棚卸NOシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('goods_stocktaking_goods_stocktaking_no_seq') AS SEQ")
	public Integer getCurrvalGoodsStocktakingNoSeq();

	/**
	 * @param goodsStocktakingDto
	 * @return
	 */
	@NoPersistentProperty("goodsStocktakingNo")
	public int insert(GoodsStocktakingDto goodsStocktakingDto);

	/**
	 * @param goodsStocktakingDto
	 * @return
	 */
	public int update(GoodsStocktakingDto goodsStocktakingDto);

	/**
	 * @param goodsStocktakingDto
	 * @return
	 */
	public int delete(GoodsStocktakingDto goodsStocktakingDto);

	/**
	 * 承認の設定
	 * @param companyCd
	 * @param officeCd
	 * @param goodsStocktakingNo
	 * @param reqUserId
	 * @param authUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_stocktaking " +
			"SET " +
				"req_user	= /*reqUserId*/, " +
				"req_date	= CURRENT_TIMESTAMP, " +
				"auth_user	= /*authUserId*/, " +
				"auth_date	= null, " +
				"upd_user	= /*reqUserId*/, " +
				"upd_date	= CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd					= /*companyCd*/ " +
				"AND office_cd				= /*officeCd*/ " +
				"AND goods_stocktaking_no	= /*goodsStocktakingNo*/ ")
	@Arguments({ "companyCd", "officeCd", "goodsStocktakingNo", "reqUserId", "authUserId"})
	public Integer updateSetAuthMode(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo, String reqUserId, String authUserId);

	/**
	 * 承認の解除
	 * @param companyCd
	 * @param officeCd
	 * @param goodsStocktakingNo
	 * @param authUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_stocktaking " +
			"SET " +
				"req_user	= null, " +
				"req_date	= null, " +
				"auth_user	= null, " +
				"auth_date	= null, " +
				"upd_user	= /*reqUserId*/, " +
				"upd_date	= CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd					= /*companyCd*/ " +
				"AND office_cd				= /*officeCd*/ " +
				"AND goods_stocktaking_no	= /*goodsStocktakingNo*/ " +
				"AND req_user				= /*reqUserId*/ ")
	@Arguments({ "companyCd", "officeCd", "goodsStocktakingNo", "reqUserId"})
	public Integer updateUnsetAuthMode(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo, String reqUserId);

	/**
	 * 承認の確認
	 * @param companyCd
	 * @param officeCd
	 * @param goodsStocktakingNo
	 * @param reqUserId
	 * @param authUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_stocktaking " +
			"SET " +
				"auth_date	= CURRENT_TIMESTAMP, " +
				"upd_user	= /*authUserId*/, " +
				"upd_date	= CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd					= /*companyCd*/ " +
				"AND office_cd				= /*officeCd*/ " +
				"AND goods_stocktaking_no	= /*goodsStocktakingNo*/ " +
				"AND auth_user				= /*authUserId*/ ")
	@Arguments({ "companyCd", "officeCd", "goodsStocktakingNo", "authUserId"})
	public Integer updateConfAuthMode(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo, String authUserId);

}
