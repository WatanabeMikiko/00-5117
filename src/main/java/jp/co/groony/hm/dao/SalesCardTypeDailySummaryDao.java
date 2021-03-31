/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.SalesCardTypeDailySummaryDto;

/**
 * @author s.miki
 *
 */
@S2Dao(bean=SalesCardTypeDailySummaryDto.class)
public interface SalesCardTypeDailySummaryDao {

	/**
	 * @return
	 */
	public SalesCardTypeDailySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param cardTypeCd
	 * @return
	 */
	@Sql("select "
			+"card_type_cd, "
			+"max(used_card_name) used_card_name, "
			+"sum(used_card_count) used_card_count, "
			+"sum(used_card_price) used_card_price "
		+"from ( "
			+"SELECT "
			+"  card_type_cd "
			+", first_value(used_card_name) OVER (PARTITION BY card_type_cd ORDER BY open_date DESC) AS used_card_name "
			+", used_card_count "
			+", used_card_price "
			+", open_date "
			+"FROM sales_card_type_daily_summary "
			+"WHERE company_cd = /*company_cd*/0 "
			+"AND office_cd = /*office_cd*/0 "
			+"AND open_date >= /*open_date_start*/'00000000' "
			+"AND open_date <= /*open_date_end*/'00000000' "
		+ ") a "
		+"group by "
			+"card_type_cd "
		+"order by "
			+"card_type_cd ")
	@Arguments({ "company_cd", "office_cd", "open_date_start", "open_date_end" })
	public List<SalesCardTypeDailySummaryDto> selectById(Integer companyCd, Integer officeCd, String openDateStart,
			String openDateEnd);

	/**
	 * @param salesCardTypeDailySummaryDto
	 * @return
	 */
	public int insert(SalesCardTypeDailySummaryDto salesCardTypeDailySummaryDto);

	/**
	 * @param salesCardTypeDailySummaryDto
	 * @return
	 */
	public int update(SalesCardTypeDailySummaryDto salesCardTypeDailySummaryDto);

	/**
	 * @param salesCardTypeDailySummaryDto
	 * @return
	 */
	public int delete(SalesCardTypeDailySummaryDto salesCardTypeDailySummaryDto);

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_card_type_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

}
