/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.Serializable;
import java.util.List;

import jp.co.groony.hm.dto.ServiceFuncMapDto;

/**
 * サービス権限情報DTO
 * @author ootsubo
 *
 */
public class ServiceFuncInfoDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 6472044114551148321L;

	/**
	 * サービスコード
	 */
	private String serviceCd;

	/**
	 * サービス名
	 */
	private String serviceName;
	
	/**
	 * 入力に関する説明
	 */
	private String explain;
	
	/**
	 * サービス権限リスト
	 */
	private List<ServiceFuncMapDto> srvFuncMapItems;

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
	 * @return srvFuncMapItems
	 */
	public List<ServiceFuncMapDto> getSrvFuncMapItems() {
		return srvFuncMapItems;
	}

	/**
	 * @param srvFuncMapItems 設定する srvFuncMapItems
	 */
	public void setSrvFuncMapItems(List<ServiceFuncMapDto> srvFuncMapItems) {
		this.srvFuncMapItems = srvFuncMapItems;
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
	 * @return explain
	 */
	public String getExplain() {
		return explain;
	}

	/**
	 * @param explain 設定する explain
	 */
	public void setExplain(String explain) {
		this.explain = explain;
	}
}
