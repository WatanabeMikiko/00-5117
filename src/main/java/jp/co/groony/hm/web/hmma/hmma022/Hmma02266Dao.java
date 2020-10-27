package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 継続率表 初来店者DAO
 */
public interface Hmma02266Dao {

	/**
	 * 初来店者取得
	 */
	@Sql(
		"SELECT \n" + 
		"	k.kokyaku_cd AS visitingkokyakuCd \n" + 
		"	, k.kya_name AS visitingCustomers \n" + 
		"FROM kokyaku k \n" + 
		"WHERE k.company_cd = /*companyCd*/327 \n" + 
		"AND k.kya_kaiin_no IN ( \n" + 
		"	SELECT kaiin_no \n" + 
		"	FROM first_visit_open_date \n" + 
		"	WHERE company_cd = /*companyCd*/327 \n" + 
		"	AND office_cd = /*officeCd*/496 \n" + 
		"	AND fv_open_date BETWEEN /*firstVisitStartDate*/'2018/01/01' AND /*firstVisitEndDate*/'2018/01/01' \n" + 
		") \n" + 
		"ORDER BY k.kya_furigana \n"
			)
	@Arguments( { "companyCd", "officeCd", "firstVisitStartDate", "firstVisitEndDate" })
	public List<Hmma02266CustomersDto> selectHmma02266KokyakuList(Integer companyCd, Integer officeCd,
			Date firstVisitStartDate, Date firstVisitEndDate);	
}