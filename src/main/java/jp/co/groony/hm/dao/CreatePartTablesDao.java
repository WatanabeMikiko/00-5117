/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.CreatePartTablesDto;

import org.seasar.dao.annotation.tiger.ProcedureCall;

/**
 *
 * 会社ごとのパーティションテーブル作成
 * @author ikemoto
 *
 */
public interface CreatePartTablesDao {


	/**
	 * 会社ごとのパーティションテーブル作成呼び出し
	 * @param companyCd
	 * @return
	 */
	@ProcedureCall("create_company_part_tables")
	public void createCompanyPartTables(CreatePartTablesDto dto);

}
