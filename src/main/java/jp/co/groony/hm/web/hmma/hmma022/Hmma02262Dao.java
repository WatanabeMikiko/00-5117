package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 継続率表日別 継続来店者DAO
 */
public interface Hmma02262Dao {

	/**
	 * 継続来店者(hmma02262_continuation_temp)テーブル作成
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 */
	@Sql(
		"SELECT create_hmma02262_continuation_temp(/*companyCd*/327, /*officeCd*/496, /*startDate*/'2017/11/01') "
			)
	@Arguments( { "companyCd", "officeCd", "startDate" })
	public void selectCreateHmma02262ContinuationTemp(Integer companyCd, Integer officeCd, Date startDate);	

	/**
	 * 初来店者(hmma02262_first_visitors_temp)テーブルから会社コード・店舗コードをキーに取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"SELECT * \n" + 
		"FROM hmma02262_first_visitors_temp \n" + 
		"WHERE company_cd = /*companyCd*/327 \n" + 
		"AND office_cd = /*officeCd*/496 \n" + 
		"ORDER BY company_cd, office_cd, first_visit_month"
			)
	@Arguments( { "companyCd", "officeCd" })
	public List<Hmma02262FirstVisitorsTempDto> selectHmma02262FirstVisitorsTempList(Integer companyCd, Integer officeCd);	

	/**
	 * 継続来店者(hmma02262_continue_visitors_temp)テーブルから会社コード・店舗コードをキーに取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"SELECT * \n" + 
		"FROM hmma02262_continue_visitors_temp \n" + 
		"WHERE company_cd = /*companyCd*/327 \n" + 
		"AND office_cd = /*officeCd*/496 \n" + 
		"ORDER BY company_cd, office_cd, first_visit_month, continue_visit_month "
			)
	@Arguments( { "companyCd", "officeCd" })
	public List<Hmma02262ContinueVisitorsTempDto> selectHmma02262ContinueVisitorsTempList(Integer companyCd, Integer officeCd);	

	/**
	 * 初来店者(hmma02262_first_visitors_temp)テーブル削除
	 */
	@Sql("DROP TABLE hmma02262_first_visitors_temp ")
	public void deleteHmma02262FirstVisitorsTemp();	

	/**
	 * 継続来店者(hmma02262_continue_visitors_temp)テーブル削除
	 */
	@Sql("DROP TABLE hmma02262_continue_visitors_temp ")
	public void deleteHmma02262ContinueVisitorsTemp();	
}