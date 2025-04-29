/**
 *
 */
package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.ProcedureCall;

import jp.co.groony.hm.dto.DeleteCompanyOfficeRecDto;
import jp.co.groony.hm.dto.DeleteCompanyRecDto;

/**
 *
 * 店舗単位でレコードを削除DAO
 *
 */
public interface DeleteCompanyRecDao {

	/**
	 * 会社単位でレコードを削除呼び出し
	 * @param companyCd
	 * @return
	 */
	@ProcedureCall("delete_company_rec")
	public void deleteCompanyRec(DeleteCompanyRecDto dto);

	/**
	 * 店舗単位でレコードを削除呼び出し
	 * @param companyCd
	 * @return
	 */
	@ProcedureCall("delete_company_office_rec")
	public void deleteCompanyOfficeRec(DeleteCompanyOfficeRecDto dto);
}
