package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;

/**
 * 販売促進アプリサービス店舗テーブル
 */
@Bean(table = "service_office")
public class ServiceOfficeDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/
	/**
	 * サービスコード
	 */
	private String serviceCd;

	/**
	 * 会社コード
	 */
	private int serviceCompanyCd;

	/**
	 * 営業所コード
	 */
	private int officeCd;

	/**
	 * 営業所コード
	 */
	private int serviceOfficeCd;

	/**
	 * 営業所名称
	 */
	private String serviceOfficeName;

	/**
	 * 利用フラグ
	 */
	private Boolean usedFlag;

	/**
	 * アカウント契約数
	 */
	private Integer serviceAccount;

	/**
	 * アカウント契約数
	 */
	private Boolean simpleFlag;

	/**
	 * 利用開始日
	 */
	private Timestamp startDate;

	/**
	 * 利用終了日
	 */
	private Timestamp endDate;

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
	private Timestamp updDate;

	/**
	 * 営業所コードチェック
	 */
	public boolean checked;

	/**
	 * 変更チェック
	 */
	public boolean change;

	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){

		//登録者
		if(null != regUser){
			this.regUser = regUser;
		}
		//登録日付
		if(null != regDate){
			this.regDate = regDate;
		}
		//更新者
		if(null != updUser){
			this.updUser = updUser;
		}
		//更新日付
		if(null != timestamp){
			this.updDate = timestamp;
		}
	}

	public String getServiceCd() {
		return serviceCd;
	}

	public void setServiceCd(String serviceCd) {
		this.serviceCd = serviceCd;
	}

	public int getServiceCompanyCd() {
		return serviceCompanyCd;
	}

	public void setServiceCompanyCd(int serviceCompanyCd) {
		this.serviceCompanyCd = serviceCompanyCd;
	}

	public int getOfficeCd() {
		return officeCd;
	}

	public void setOfficeCd(int officeCd) {
		this.officeCd = officeCd;
	}

	public int getServiceOfficeCd() {
		return serviceOfficeCd;
	}

	public void setServiceOfficeCd(int serviceOfficeCd) {
		this.serviceOfficeCd = serviceOfficeCd;
	}

	public String getServiceOfficeName() {
		return serviceOfficeName;
	}

	public void setServiceOfficeName(String serviceOfficeName) {
		this.serviceOfficeName = serviceOfficeName;
	}

	public Integer getServiceAccount() {
		return serviceAccount;
	}

	public void setServiceAccount(Integer serviceAccount) {
		this.serviceAccount = serviceAccount;
	}

	public Boolean getSimpleFlag() {
		return simpleFlag;
	}

	public void setSimpleFlag(Boolean simpleFlag) {
		this.simpleFlag = simpleFlag;
	}

	public Timestamp getStartDate() {
		return startDate;
	}

	public void setStartDate(Timestamp startDate) {
		this.startDate = startDate;
	}

	public Timestamp getEndDate() {
		return endDate;
	}

	public void setEndDate(Timestamp endDate) {
		this.endDate = endDate;
	}

	public String getRegUser() {
		return regUser;
	}

	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	public Timestamp getRegDate() {
		return regDate;
	}

	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	public String getUpdUser() {
		return updUser;
	}

	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	public Timestamp getUpdDate() {
		return updDate;
	}

	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	public Boolean getUsedFlag() {
		return usedFlag;
	}

	public void setUsedFlag(Boolean usedFlag) {
		this.usedFlag = usedFlag;
	}
}
