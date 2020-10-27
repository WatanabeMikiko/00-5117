/**
 *
 */
package jp.co.groony.hm.web.layout.hmmb;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;

import jp.co.groony.hm.web.hmmb.HmmbPage;

/**
 * Hmmb layout
 * @author ootsubo
 *
 */
public class HmmbLayoutPage extends HmmbPage{

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * ユーザ名
	 */
	public String haUserName;
	
/*----------------------------------------------*/
/* デバッグ用変数								*/
/*----------------------------------------------*/
	/**
	 * ホスト名
	 */
	public String hostName;

	/**
	 * IP
	 */
	public String hostAddress;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		this.haUserName = this.getHansokuUserDto().getHaUserName();
		
		// 11/02/03 ootsubo debug用 アプリサーバのIP・ホスト名を画面に表示。
		try {
			InetAddress local = InetAddress.getLocalHost();
			this.hostName = local.getHostName();
			this.hostAddress = local.getHostAddress();
		} catch( UnknownHostException e ) {
			e.printStackTrace();
		}
		
		return null;
	}
	

	/**
	 * 
	 */
	public String getlogoutHref() throws IOException{
		return 
		this.hmCommonLogic.getViewUrl() + "hmmb/hmmb000/hmmb00000.html" 
		+ this.getUrlDefaultParamHmmb()
		+ "&logoutFlg=true";
	}
}
