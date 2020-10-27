package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.SalesTicketExpirationDailySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 日別チケット期限切れ集計DAO
 * @author kakuta
 *
 */
@S2Dao(bean=SalesTicketExpirationDailySummaryDto.class)
public interface SalesTicketExpirationDailySummaryDao {

	/**
	 * 
	 * @return
	 */
	public SalesTicketExpirationDailySummaryDto[] selectAll();

	/**
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param goodsId
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "open_date", "goods_id" })
	public SalesTicketExpirationDailySummaryDto selectById(Integer companyCd,
			Integer officeCd, String openDate, String goodsId);

	/**
	 * 
	 * @param salesTicketExpirationDailySummaryDto
	 * @return
	 */
	public int insert(
			SalesTicketExpirationDailySummaryDto salesTicketExpirationDailySummaryDto);

	/**
	 * 
	 * @param salesTicketExpirationDailySummaryDto
	 * @return
	 */
	public int update(
			SalesTicketExpirationDailySummaryDto salesTicketExpirationDailySummaryDto);

	/**
	 * @author kakuta
	 * 
	 * @param salesTicketExpirationDailySummaryDto
	 * @return
	 */
	public int delete(
			SalesTicketExpirationDailySummaryDto salesTicketExpirationDailySummaryDto);

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_ticket_expiration_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

}
