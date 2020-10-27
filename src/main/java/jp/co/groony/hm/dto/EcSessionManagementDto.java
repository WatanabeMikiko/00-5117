/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;

/**
 * @author s.miki
 *
 */
@Bean(table="ec_session_management")
public class EcSessionManagementDto implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2333725961189696790L;
	/**
	 * ログイン済みの顧客（顧客テーブルと紐づく）
	 */
	public Integer ecKokyakuCd;
	/**
	 * ログイン時にクッキーに保存するセッションIDと同じ値が格納される
	 */
	public String ecSessionId;

}
