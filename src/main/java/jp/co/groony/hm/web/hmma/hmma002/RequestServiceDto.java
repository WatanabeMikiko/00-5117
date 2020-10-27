/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.io.Serializable;


/**
 * 追加依頼、解約依頼のサービスDTO
 * 
 * @author h.ikemoto
 *
 */
public class RequestServiceDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1192148730174927458L;

	/**
	 * 選択
	 */
	public boolean checked;

	/**
	 * サービスカテゴリコード（契約単位）
	 */
	public String serviceCatCd;

	/**
	 * サービスカテゴリ名（契約単位）
	 */
	public String serviceCatName;

	/**
	 * サービスコード（アプリケーション単位）
	 */
	public String serviceCd;

	/**
	 * サービスカテゴリ名（アプリケーション単位）
	 */
	public String serviceName;

	/**
	 * @return serviceCatCd
	 */
	public String getServiceCatCd() {
		return serviceCatCd;
	}

	/**
	 * @param serviceCatCd 設定する serviceCatCd
	 */
	public void setServiceCatCd(String serviceCatCd) {
		this.serviceCatCd = serviceCatCd;
	}

	/**
	 * @return serviceCatName
	 */
	public String getServiceCatName() {
		return serviceCatName;
	}

	/**
	 * @param serviceCatName 設定する serviceCatName
	 */
	public void setServiceCatName(String serviceCatName) {
		this.serviceCatName = serviceCatName;
	}

	/**
	 * @return serviceName
	 */
	public String getServiceName() {
		return serviceName;
	}

	/**
	 * @param serviceName 設定する serviceName
	 */
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	/**
	 * @return serviceCd
	 */
	public String getServiceCd() {
		return serviceCd;
	}

	/**
	 * @param serviceCd 設定する serviceCd
	 */
	public void setServiceCd(String serviceCd) {
		this.serviceCd = serviceCd;
	}

	/**
	 * @return checked
	 */
	public boolean isChecked() {
		return checked;
	}

	/**
	 * @param checked 設定する checked
	 */
	public void setChecked(boolean checked) {
		this.checked = checked;
	}

}
