package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * デバイス情報テーブルDTO
 * @author sekihara
 *
 */
@Bean(table="device_info")
public class DeviceInfoDto implements Serializable{
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -9153973360032606723L;

	
	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/
	
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 情報タイプ
	 */
	private String infoType;
	/**
	 * 識別子(文字)
	 */
	private String idString;
	/**
	 * 識別子(顧客コード)
	 */
	private Integer idNumber;
	/**
	 * デバイスUUID
	 */
	private String deviceUuid;
	/**
	 * デバイスOS
	 */
	private String deviceOsType;
	/**
	 * デバイスOSバージョン
	 */
	private String deviceOsVersion;
	/**
	 * デバイス名
	 */
	private String deviceName;
	/**
	 * アプリバージョン
	 */
	private String appVersion;
	/**
	 * PUSH用オブジェクトID
	 */
	private String pushObjectId;
	/**
	 * デバイストークン
	 */
	private String deviceToken;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日時
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日時
	 */
	private Timestamp timestamp;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return infoType
	 */
	@Column("info_type")
	public String getInfoType() {
		return infoType;
	}

	/**
	 * @param infoType セットする infoType
	 */
	public void setInfoType(String infoType) {
		this.infoType = infoType;
	}

	/**
	 * @return idString
	 */
	@Column("id_string")
	public String getIdString() {
		return idString;
	}

	/**
	 * @param idString セットする idString
	 */
	public void setIdString(String idString) {
		this.idString = idString;
	}

	/**
	 * @return idNumber
	 */
	@Column("id_number")
	public Integer getIdNumber() {
		return idNumber;
	}

	/**
	 * @param idNumberセットする idNumber
	 */
	public void setIdNumber(Integer idNumber) {
		this.idNumber = idNumber;
	}

	/**
	 * @return deviceUuid
	 */
	@Column("device_uuid")
	public String getDeviceUuid() {
		return deviceUuid;
	}

	/**
	 * @param deviceUuidセットする deviceUuid
	 */
	public void setDeviceUuid(String deviceUuid) {
		this.deviceUuid = deviceUuid;
	}

	/**
	 * @return deviceOsType
	 */
	@Column("device_os_type")
	public String getDeviceOsType() {
		return deviceOsType;
	}

	/**
	 * @param deviceOsTypeセットする deviceOsType
	 */
	public void setDeviceOsType(String deviceOsType) {
		this.deviceOsType = deviceOsType;
	}

	/**
	 * @return deviceOsVersion
	 */
	@Column("device_os_version")
	public String getDeviceOsVersion() {
		return deviceOsVersion;
	}

	/**
	 * @param deviceOsVersionセットする deviceOsVersion
	 */
	public void setDeviceOsVersion(String deviceOsVersion) {
		this.deviceOsVersion = deviceOsVersion;
	}

	/**
	 * @return deviceName
	 */
	@Column("device_name")
	public String getDeviceName() {
		return deviceName;
	}

	/**
	 * @param deviceNameセットする deviceName
	 */
	public void setDeviceName(String deviceName) {
		this.deviceName = deviceName;
	}

	/**
	 * @return appVersion
	 */
	@Column("app_version")
	public String getAppVersion() {
		return appVersion;
	}

	/**
	 * @param appVersionセットする appVersion
	 */
	public void setAppVersion(String appVersion) {
		this.appVersion = appVersion;
	}

	/**
	 * @return pushObjectId
	 */
	@Column("push_object_id")
	public String getPushObjectId() {
		return pushObjectId;
	}

	/**
	 * @param pushObjectIdセットする pushObjectId
	 */
	public void setPushObjectId(String pushObjectId) {
		this.pushObjectId = pushObjectId;
	}

	/**
	 * @return deviceToken
	 */
	@Column("device_token")
	public String getDeviceToken() {
		return deviceToken;
	}

	/**
	 * @param deviceTokenセットする deviceToken
	 */
	public void setDeviceToken(String deviceToken) {
		this.deviceToken = deviceToken;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUserセットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDateセットする regDate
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
	 * @param updUserセットする updUser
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
	 * @param timestampセットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
