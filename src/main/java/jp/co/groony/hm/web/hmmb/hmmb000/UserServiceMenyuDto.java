/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb000;

import java.io.Serializable;

import jp.co.groony.hm.dto.UserServiceDto;

/**
 * ユーザサービス拡張DTO
 * @author shimajiri
 *
 */
public class UserServiceMenyuDto extends UserServiceDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3960569762668748850L;
	
	/**
	 * サービスの遷移先画面ID
	 */
	private String srvPageId;
	/**
	 * サービス名
	 */
	private String serviceName;

	/**
	 * @author shimajiri
	 * @return serviceName
	 */
	public String getServiceName() {
		return serviceName;
	}

	/**
	 * @author shimajiri
	 * @param serviceName 設定する serviceName
	 */
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	/**
	 * @author shimajiri
	 * @return srvPageId
	 */
	public String getSrvPageId() {
		return srvPageId;
	}

	/**
	 * @author shimajiri
	 * @param srvPageId 設定する srvPageId
	 */
	public void setSrvPageId(String srvPageId) {
		this.srvPageId = srvPageId;
	}
}
