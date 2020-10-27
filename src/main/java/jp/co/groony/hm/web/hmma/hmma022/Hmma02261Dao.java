package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 継続率表週別 継続来店者DAO
 */
public interface Hmma02261Dao {

	/**
	 * 継続来店者(hmma02261_continuation_temp)テーブル作成
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 */
	@Sql(
		"SELECT create_hmma02261_continuation_temp(/*companyCd*/327, /*officeCd*/496, /*startDate*/'2017/11/15') "
			)
	@Arguments( { "companyCd", "officeCd", "startDate" })
	public void selectCreateHmma02261ContinuationTemp(Integer companyCd, Integer officeCd, Date startDate);	

	/**
	 * 初来店者(hmma02261_first_visitors_temp)テーブルから会社コード・店舗コードをキーに取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"SELECT * \n" + 
		"FROM hmma02261_first_visitors_temp \n" + 
		"WHERE company_cd = /*companyCd*/327 \n" + 
		"AND office_cd = /*officeCd*/496 \n" + 
		"ORDER BY company_cd, office_cd, first_visit_start_date, first_visit_end_date "
			)
	@Arguments( { "companyCd", "officeCd" })
	public List<Hmma02261FirstVisitorsTempDto> selectHmma02261FirstVisitorsTempList(Integer companyCd, Integer officeCd);	

	/**
	 * 継続来店者(hmma02261_continue_visitors_temp)テーブルから会社コード・店舗コードをキーに取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"SELECT * \n" + 
		"FROM hmma02261_continue_visitors_temp \n" + 
		"WHERE company_cd = /*companyCd*/327 \n" + 
		"AND office_cd = /*officeCd*/496 \n" + 
		"ORDER BY company_cd, office_cd, first_visit_start_date, first_visit_end_date, continue_visit_start_date, continue_visit_end_date "
			)
	@Arguments( { "companyCd", "officeCd" })
	public List<Hmma02261ContinueVisitorsTempDto> selectHmma02261ContinueVisitorsTempList(Integer companyCd, Integer officeCd);	

	/**
	 * 初来店者(hmma02261_first_visitors_temp)テーブル削除
	 */
	@Sql("DROP TABLE hmma02261_first_visitors_temp ")
	public void deleteHmma02261FirstVisitorsTemp();	

	/**
	 * 継続来店者(hmma02261_continue_visitors_temp)テーブル削除
	 */
	@Sql("DROP TABLE hmma02261_continue_visitors_temp ")
	public void deleteHmma02261ContinueVisitorsTemp();	
}