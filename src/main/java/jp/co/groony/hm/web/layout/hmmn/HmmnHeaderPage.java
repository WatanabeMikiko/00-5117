/**
 * 
 */
package jp.co.groony.hm.web.layout.hmmn;

import java.net.InetAddress;
import java.net.UnknownHostException;

import org.seasar.framework.aop.annotation.RemoveSession;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * Hmmnヘッダー
 * 
 * @author T.Anzawa
 *
 */
public class HmmnHeaderPage {
	
	/**
	 * ログイン者名
	 */
	private String taName;

	/**
	 * ホスト名
	 */
	public String hostName;

	/**
	 * @return
	 */
	public Class initialize() {
		try {
			InetAddress local = InetAddress.getLocalHost();
			this.hostName = local.getHostName();
		} catch( UnknownHostException e ) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * ログアウト処理
	 * @return
	 */
	@RemoveSession(name={"tantouEigyouDto"})
	@TakeOver(type=TakeOverType.NEVER)
	public Class doLogout() {
		
		//ログイン画面に遷移
		return jp.co.groony.hm.web.hmmn.hmmn000.Hmmn00000Page.class;
	}
	
	/**
	 * @return
	 */
	public Class prerender() {
		
		return null;
	}

	public String getTaName() {
		return taName;
	}

	public void setTaName(String taName) {
		this.taName = taName;
	}



}
