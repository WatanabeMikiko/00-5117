/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.CreatePartTablesDto;

import org.seasar.dao.annotation.tiger.ProcedureCall;

/**
 *
 * 会社ごとのパーティションテーブル削除
 * @author ikemoto
 *
 */
public interface DeletePartTablesDao {


	/**
	 * 会社ごとのパーティションテーブル削除呼び出し
	 * @param companyCd
	 * @return
	 */
	@ProcedureCall("delete_company_part_tables")
	public void deleteCompanyPartTables(CreatePartTablesDto dto);

}
