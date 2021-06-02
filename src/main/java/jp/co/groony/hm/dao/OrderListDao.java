/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.OrderListDto;

/**
 * 注文リストDAO
 * @author shirokawa
 */
@S2Dao(bean=OrderListDto.class)
public interface OrderListDao {

	/**
	 * @return
	 */
	public OrderListDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param orderListNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "order_list_no" })
	public OrderListDto selectById(Integer companyCd, Integer officeCd, Integer orderListNo);

	/**
	 * オフィスコードで件数取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) " +
			"FROM " +
				"order_list " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ ")
	@Arguments({ "companyCd", "officeCd" })
	public int selectCntByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * オフィスコードでリスト取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"order_list " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
			"ORDER BY " +
				"upd_date DESC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ ")
	@Arguments({ "companyCd", "officeCd", "dispCntFrom", "dispCnt" })
	public List<OrderListDto> selectByOfficeCd(Integer companyCd, Integer officeCd, int dispCntFrom, int dispCnt);

	/**
	 * 予約コードシーケンスを取得する
	 * @return company_cd
	 */
	@Sql( "SELECT NEXTVAL('order_list_order_list_no_seq') AS seq")
	public Integer getNextvalOrderListNoSeq();

	/**
	 * 予約コードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('order_list_order_list_no_seq') AS seq")
	public Integer getCurrvalOrderListNoSeq();

	/**
	 * @param orderListDto
	 * @return
	 */
	@NoPersistentProperty("orderListNo")
	public int insert(OrderListDto orderListDto);

	/**
	 * @param orderListDto
	 * @return
	 */
	public int update(OrderListDto orderListDto);

	/**
	 * @param orderListDto
	 * @return
	 */
	public int delete(OrderListDto orderListDto);

	/**
	 * 承認モードの設定
	 * @param orderListNo
	 * @param reqUserId
	 * @param authUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"order_list " +
			"SET " +
				"req_user	= /*reqUserId*/, " +
				"req_date	= CURRENT_TIMESTAMP, " +
				"auth_user	= /*authUserId*/, " +
				"auth_date	= null, " +
				"upd_user	= /*reqUserId*/, " +
				"upd_date	= CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd			= /*companyCd*/ " +
				"AND office_cd		= /*officeCd*/ " +
				"AND order_list_no	= /*orderListNo*/ ")
	@Arguments({ "companyCd", "officeCd", "orderListNo", "reqUserId", "authUserId"})
	public Integer updateSetAuthMode(Integer companyCd, Integer officeCd, Integer orderListNo, String reqUserId, String authUserId);

	/**
	 * 承認モードの解除
	 * @param orderListNo
	 * @param authUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"order_list " +
			"SET " +
				"req_user	= null, " +
				"req_date	= null, " +
				"auth_user	= null, " +
				"auth_date	= null, " +
				"upd_user	= /*reqUserId*/, " +
				"upd_date	= CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd			= /*companyCd*/ " +
				"AND office_cd		= /*officeCd*/ " +
				"AND order_list_no	= /*orderListNo*/ " +
				"/*IF reqUserId!=null*/AND req_user		= /*reqUserId*/ /*END*/")
	@Arguments({ "companyCd", "officeCd", "orderListNo", "reqUserId"})
	public Integer updateUnsetAuthMode(Integer companyCd, Integer officeCd,Integer orderListNo, String reqUserId);

	/**
	 * 承認モードの確認
	 * @param orderListNo
	 * @param reqUserId
	 * @param authUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"order_list " +
			"SET " +
				"auth_date	= CURRENT_TIMESTAMP, " +
				"upd_user	= /*authUserId*/, " +
				"upd_date	= CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd			= /*companyCd*/ " +
				"AND office_cd		= /*officeCd*/ " +
				"AND order_list_no	= /*orderListNo*/ " +
				"AND auth_user		= /*authUserId*/ ")
	@Arguments({ "companyCd", "officeCd", "orderListNo", "authUserId"})
	public Integer updateConfAuthMode(Integer companyCd, Integer officeCd, Integer orderListNo, String authUserId);
}
