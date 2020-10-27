/**
 * @author y.tamura;2014/08/06
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;
import org.seasar.dao.annotation.tiger.Id;
import org.seasar.dao.annotation.tiger.IdType;

/**
 * タブレット端末設定 DTO
 * @author y.tamura
 *
 */
@Bean(table = "tablet_term")
public class TabletTermDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8302205627625196942L;

	/*-------------------------------------------------------*/
	/*-	メンバ変数											-*/
	/*-------------------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * タブレット型名
	 */
	private String modelName;

	/**
	 * 端末ID
	 */
	@Id(value=IdType.SEQUENCE, allocationSize=1, sequenceName="tablet_term_tab_term_id_seq")
	private Long tabTermId;

	/**
	 * アプリ種別
	 */
	private Integer appType;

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

	/**
	 * 締め処理自動更新フラグ
	 */
	private boolean changeAutoUpdateFlag;

	/**
	 * 端末名
	 */
	private String termName;

	/**
	 * アップデート中フラグ
	 */
	private boolean updateFlag;

	/**
	 * 同期フラグ
	 */
	private boolean syncFlag;

	/**
	 * 同期No
	 */
	private Integer syncNo;

	/**
	 * 同期日
	 */
	private Timestamp syncDate;

	/**
	 * 端末バージョン
	 */
	private String termVersion;

	/*-------------------------------------------------------*/
	/*-	更新用画面保持項目									-*/
	/*-------------------------------------------------------*/
	/**
	 * 端末ID
	 */
	private String tabSerialIdPara;

	/*-------------------------------------------------------*/
	/*-	表示用画面保持項目									-*/
	/*-------------------------------------------------------*/
	/**
	 * アプリインストール（タブレット）用QRコード
	 */
	private String tabletQrUrl;

	/**
	 * 予約対応可能人数リスト(select option用データ)
	 *  担当者休日設定(スタッフ一覧)画面（hmma09081.html）で使用する
	 */
	private List<HashMap<String, String>> appTypeItems;

	/*-------------------------------------------------------*/
	/*-	メソッド											-*/
	/*-------------------------------------------------------*/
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
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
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
	 * @param regDate セットする regDate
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
	 * @param updUser セットする updUser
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
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return changeAutoUpdateFlag
	 */
	@Column("change_auto_update_flag")
	public boolean isChangeAutoUpdateFlag() {
		return changeAutoUpdateFlag;
	}

	/**
	 * @param changeAutoUpdateFlag セットする changeAutoUpdateFlag
	 */
	public void setChangeAutoUpdateFlag(boolean changeAutoUpdateFlag) {
		this.changeAutoUpdateFlag = changeAutoUpdateFlag;
	}

	/**
	 * @return termName
	 */
	@Column("term_name")
	public String getTermName() {
		return termName;
	}

	/**
	 * @param termName セットする termName
	 */
	public void setTermName(String termName) {
		this.termName = termName;
	}

	/**
	 * @return syncFlag
	 */
	@Column("sync_flag")
	public boolean isSyncFlag() {
		return syncFlag;
	}

	/**
	 * @param syncFlag セットする syncFlag
	 */
	public void setSyncFlag(boolean syncFlag) {
		this.syncFlag = syncFlag;
	}

	/**
	 * @return syncNo
	 */
	@Column("sync_no")
	public Integer getSyncNo() {
		return syncNo;
	}

	/**
	 * @param syncNo セットする syncNo
	 */
	public void setSyncNo(Integer syncNo) {
		this.syncNo = syncNo;
	}

	/**
	 * @return syncDate
	 */
	public Timestamp getSyncDate() {
		return syncDate;
	}

	/**
	 * @param syncDate セットする syncDate
	 */
	public void setSyncDate(Timestamp syncDate) {
		this.syncDate = syncDate;
	}

	/*-------------------------------------------------------*/
	/*-	メソッド											-*/
	/*-------------------------------------------------------*/
	/**
	 * @return tabSerialIdPara
	 */
	public String getTabSerialIdPara() {
		return tabSerialIdPara;
	}

	/**
	 * @param tabSerialIdPara セットする tabSerialIdPara
	 */
	public void setTabSerialIdPara(String tabSerialIdPara) {
		this.tabSerialIdPara = tabSerialIdPara;
	}

	/**
	 * @param termVersion セットする termVersion
	 */
	public void setTermVersion(String termVersion) {
		this.termVersion = termVersion;
	}

	/**
	 * @return termVersion
	 */
	public String getTermVersion() {
		return termVersion;
	}

	/**
	 * @return tabletQrUrl
	 */
	public String getTabletQrUrl() {
		return tabletQrUrl;
	}

	/**
	 * @param tabletQrUrl セットする tabletQrUrl
	 */
	public void setTabletQrUrl(String tabletQrUrl) {
		this.tabletQrUrl = tabletQrUrl;
	}

	/**
	 * @return tabTermId
	 */
	public Long getTabTermId() {
		return tabTermId;
	}

	/**
	 * @param tabTermId セットする tabTermId
	 */
	public void setTabTermId(Long tabTermId) {
		this.tabTermId = tabTermId;
	}

	public String getModelName() {
		return modelName;
	}

	public void setModelName(String modelName) {
		this.modelName = modelName;
	}

	public Integer getAppType() {
		return appType;
	}

	public void setAppType(Integer appType) {
		this.appType = appType;
	}

	public List<HashMap<String, String>> getAppTypeItems() {
		return appTypeItems;
	}

	public void setAppTypeItems(List<HashMap<String, String>> appTypeItems) {
		this.appTypeItems = appTypeItems;
	}

	public boolean isUpdateFlag() {
		return updateFlag;
	}

	public void setUpdateFlag(boolean updateFlag) {
		this.updateFlag = updateFlag;
	}

}
