package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 継続率表日別 継続来店者DAO
 */
public interface Hmma02260Dao {

	/**
	 * 継続来店者(hmma02260_continuation_temp)テーブル作成
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 */
	@Sql(
		"SELECT create_hmma02260_continuation_temp(/*companyCd*/327, /*officeCd*/496, /*startDate*/'2017/11/15', /*endDate*/'2018/02/12') "
			)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public void selectCreateHmma02260ContinuationTemp(Integer companyCd, Integer officeCd, Date startDate, Date endDate);	

	/**
	 * 初来店者(hmma02260_first_visitors_temp)テーブルから会社コード・店舗コードをキーに取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"SELECT * \n" + 
		"FROM hmma02260_first_visitors_temp \n" + 
		"WHERE company_cd = /*companyCd*/327 \n" + 
		"AND office_cd = /*officeCd*/496 \n" + 
		"ORDER BY company_cd, office_cd, first_visit_date "
			)
	@Arguments( { "companyCd", "officeCd" })
	public List<Hmma02260FirstVisitorsTempDto> selectHmma02260FirstVisitorsTempList(Integer companyCd, Integer officeCd);	

	/**
	 * 継続来店者(hmma02260_continue_visitors_temp)テーブルから会社コード・店舗コードをキーに取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"SELECT * \n" + 
		"FROM hmma02260_continue_visitors_temp \n" + 
		"WHERE company_cd = /*companyCd*/327 \n" + 
		"AND office_cd = /*officeCd*/496 \n" + 
		"ORDER BY company_cd, office_cd, first_visit_date, continue_visit_date "
			)
	@Arguments( { "companyCd", "officeCd" })
	public List<Hmma02260ContinueVisitorsTempDto> selectHmma02260ContinueVisitorsTempList(Integer companyCd, Integer officeCd);	

	/**
	 * 初来店者(hmma02260_first_visitors_temp)テーブル削除
	 */
	@Sql("DROP TABLE hmma02260_first_visitors_temp ")
	public void deleteHmma02260FirstVisitorsTemp();	

	/**
	 * 継続来店者(hmma02260_continue_visitors_temp)テーブル削除
	 */
	@Sql("DROP TABLE hmma02260_continue_visitors_temp ")
	public void deleteHmma02260ContinueVisitorsTemp();	
}