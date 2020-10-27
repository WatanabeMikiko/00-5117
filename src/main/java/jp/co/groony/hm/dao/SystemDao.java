/**
 *
 */
package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Sql;

/**
 * システムDAO
 *
 * @author ikemoto
 */
public interface SystemDao {

	/**
	 * IPアドレス取得
	 * @return
	 */
	@Sql("SELECT inet_server_addr()")
	public String getInetServerAddr();

}
