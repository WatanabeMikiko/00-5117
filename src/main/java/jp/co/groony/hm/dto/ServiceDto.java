/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * アプリサービステーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="service")
public class ServiceDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -9101455317507681302L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * サービスコード
	 */
	private String serviceCd;

	/**
	 * サービスグループコード
	 */
	private String srvGrpCd;

	/**
	 * サービス名
	 */
	private String serviceName;

	/**
	 * サービスメニューの遷移先URL
	 */
	private String serviceUrl;

	/**
	 * サービスの遷移先画面ID
	 */
	private String srvPageId;

	/**
	 * サイドメニュー画像ファイル名
	 */
	private String srvMenuImg;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日付
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 更新日付
	 */
	private Timestamp timestamp;
	
/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * @return serviceCd
	 */
	@Column("service_cd")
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
	 * @return srvGrpCd
	 */
	@Column("srv_grp_cd")
	public String getSrvGrpCd() {
		return srvGrpCd;
	}

	/**
	 * @param srvGrpCd 設定する srvGrpCd
	 */
	public void setSrvGrpCd(String srvGrpCd) {
		this.srvGrpCd = srvGrpCd;
	}

	/**
	 * @return serviceName
	 */
	@Column("service_name")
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
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate 設定する regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser 設定する updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @return srvMenuImg
	 */
	@Column("srv_menu_img")
	public String getSrvMenuImg() {
		return srvMenuImg;
	}

	/**
	 * @param srvMenuImg 設定する srvMenuImg
	 */
	public void setSrvMenuImg(String srvMenuImg) {
		this.srvMenuImg = srvMenuImg;
	}

	/**
	 * @return srvPageId
	 */
	@Column("srv_page_id")
	public String getSrvPageId() {
		return srvPageId;
	}

	/**
	 * @param srvPageId 設定する srvPageId
	 */
	public void setSrvPageId(String srvPageId) {
		this.srvPageId = srvPageId;
	}
	
	/**
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	@Column("service_url")
	public String getServiceUrl() {
		return serviceUrl;
	}

	public void setServiceUrl(String serviceUrl) {
		this.serviceUrl = serviceUrl;
	}
}
