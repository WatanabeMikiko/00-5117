/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author matsuda
 *
 */
@Bean(table="tenpo_group")
public class TenpoGroupDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5363813258831324795L;

	/**
	 * 店舗グループNO
	 */
	private Integer tenpoGroupNo;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗グループ名
	 */
	private String tenpoGroupName;

	/**
	 * 店舗グループ区分（全店：0、単独：1）
	 */
	private String tenpoGroupKbn;

	/**
	 * 親店舗グループNO
	 */
	private Integer oyaTenpoGroupNo;

	/**
	 * 説明
	 */
	private String note;

	/**
	 * rf値
	 */
	private String rfValue;

	/**
	 * 表示順序
	 */
	private Integer dspOrder;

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
	 * 更新ユーザ
	 */
	private Timestamp timestamp;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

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
			this.timestamp = timestamp;
		}
	}

	/**
	 * 店舗グループ名
	 */
	private String tenpoGroupNameDisp;

	/**
	 * true 選択
	 */
	private boolean selectedFlg;

	/**
	 * 表示順序（変更前）
	 */
	private Integer dspOrderBackup;

	/**
	 * @return tenpoGroupNo
	 */
	@Column("tenpo_group_no")
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	/**
	 * @param tenpoGroupNo 設定する tenpoGroupNo
	 */
	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return tenpoGroupName
	 */
	@Column("tenpo_group_name")
	public String getTenpoGroupName() {
		return tenpoGroupName;
	}

	/**
	 * @param tenpoGroupName 設定する tenpoGroupName
	 */
	public void setTenpoGroupName(String tenpoGroupName) {
		this.tenpoGroupName = tenpoGroupName;
	}

	/**
	 * @return tenpoGroupKbn
	 */
	@Column("tenpo_group_kbn")
	public String getTenpoGroupKbn() {
		return tenpoGroupKbn;
	}

	/**
	 * @param tenpoGroupKbn 設定する tenpoGroupKbn
	 */
	public void setTenpoGroupKbn(String tenpoGroupKbn) {
		this.tenpoGroupKbn = tenpoGroupKbn;
	}

	/**
	 * @return oyaTenpoGroupNo
	 */
	@Column("oya_tenpo_group_no")
	public Integer getOyaTenpoGroupNo() {
		return oyaTenpoGroupNo;
	}

	/**
	 * @param oyaTenpoGroupNo 設定する oyaTenpoGroupNo
	 */
	public void setOyaTenpoGroupNo(Integer oyaTenpoGroupNo) {
		this.oyaTenpoGroupNo = oyaTenpoGroupNo;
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
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return note
	 */
	public String getNote() {
		return note;
	}

	/**
	 * @param note 設定する note
	 */
	public void setNote(String note) {
		this.note = note;
	}

	/**
	 * @return rfValue
	 */
	public String getRfValue() {
		return rfValue;
	}

	/**
	 * @param rfValue 設定する rfValue
	 */
	public void setRfValue(String rfValue) {
		this.rfValue = rfValue;
	}

	/**
	 * @return tenpoGroupNameDisp
	 */
	@Column("tenpo_group_name_disp")
	public String getTenpoGroupNameDisp() {
		return tenpoGroupNameDisp;
	}

	/**
	 * @param tenpoGroupNameDisp 設定する tenpoGroupNameDisp
	 */
	public void setTenpoGroupNameDisp(String tenpoGroupNameDisp) {
		this.tenpoGroupNameDisp = tenpoGroupNameDisp;
	}

	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return selectedFlg
	 */
	public boolean isSelectedFlg() {
		return selectedFlg;
	}

	/**
	 * @param selectedFlg セットする selectedFlg
	 */
	public void setSelectedFlg(boolean selectedFlg) {
		this.selectedFlg = selectedFlg;
	}

	/**
	 * @return dspOrder
	 */
	@Column("dsp_order")
	public Integer getDspOrder() {
		return dspOrder;
	}

	/**
	 * @param dspOrder セットする dspOrder
	 */
	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}

	/**
	 * @return dspOrderBackup
	 */
	public Integer getDspOrderBackup() {
		return dspOrderBackup;
	}

	/**
	 * @param dspOrderBackup セットする dspOrder
	 */
	public void setDspOrderBackup(Integer dspOrderBackup) {
		this.dspOrderBackup = dspOrderBackup;
	}
}
