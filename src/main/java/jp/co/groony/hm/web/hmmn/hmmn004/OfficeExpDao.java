/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn004;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 営業所・店舗DAO
 * @author h.takahashi
 */
@S2Dao(bean=OfficeExpDto.class)
public interface OfficeExpDao {

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"  office_cd " +
			", company_cd " +
			", COALESCE(of_s_name, of_name) AS office_nm " +
			", false                        AS use_recept_link " +
			", false                        AS use_alert_disp " +
			", ''                           AS login_id " +
			", ''                           AS login_password " +
			"FROM " +
			"  office " +
			"WHERE " +
			"  company_cd = /*companyCd*/ " +
			"ORDER BY " +
			"  of_sort_no" +
			", office_cd"
			)
	@Arguments("company_cd")
	public List<OfficeExpDto> selectByCoCd(Integer companyCd);

}
