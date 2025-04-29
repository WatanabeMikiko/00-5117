/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.DeleteCompanyTablesDto;

/**
 * 会社削除時にレコードを削除するテーブルDAO
 */
@S2Dao(bean=DeleteCompanyTablesDto.class)
public interface DeleteCompanyTablesDao {

	/**
	 * 会社単位で削除するテーブルのリストを取得する。
	 * @return
	 */
	@Sql("SELECT * FROM delete_company_tables WHERE company_flag ORDER BY order_no")
	public List<DeleteCompanyTablesDto> selectByCompanyFlag();

	/**
	 * 店舗単位で削除するテーブルのリストを取得する。
	 * @return
	 */
	@Sql("SELECT * FROM delete_company_tables WHERE office_flag ORDER BY order_no")
	public List<DeleteCompanyTablesDto> selectByOfficeFlag();
}
