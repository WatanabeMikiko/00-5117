/**
 * @author shimajiri;2010/12/03
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * POSレジ端末設定 DTO
 * @author shimajiri
 *
 */
@Bean(table="pos_term")
public class PosTermDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 6324871670996240578L;

	/*-------------------------------------------------------*/
	/*-	メンバ変数											-*/
	/*-------------------------------------------------------*/
	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/
	/**
	 * 会社コード
	 * @author shimajiri;2010/12/03
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 * @author shimajiri;2010/12/03
	 */
	private Integer officeCd;

	/**
	 * 端末ID
	 * @author shimajiri;2010/12/03
	 */
	private String potTermId;

	/**
	 * 登録ユーザ
	 * @author shimajiri;2010/12/03
	 */
	private String regUser;

	/**
	 * 登録日付
	 * @author shimajiri;2010/12/03
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 * @author shimajiri;2010/12/03
	 */
	private String updUser;

	/**
	 * 更新日付
	 * @author shimajiri;2010/12/03
	 */
	private Timestamp timestamp;

	/**
	 * 締め処理自動更新フラグ
	 * @author shimajiri;2010/12/03
	 */
	private boolean changeAutoUpdateFlag;

	/**
	 * 端末名
	 * @author shimajiri;2010/12/03
	 */
	private String termName;

	/**
	 * 同期フラグ
	 * @author shimajiri;2010/12/03
	 */
	private boolean syncFlag;

	/**
	 * 同期No
	 * @author shimajiri;2010/12/03
	 */
	private Integer syncNo;

	/**
	 * 同期日
	 */
	private Timestamp syncDate;

	/**
	 * 機種区分
	 */
	private String potModelKbn;

	/**
	 * 端末バージョン
	 */
	private String termVersion;

	/**
	 * 端末OSバージョン
	 */
	private String termOsVersion;

	/**
	 * 端末バージョンチェックフラグ(ture:有効、false:無効)
	 */
	private boolean termVersionCheckFlag;

	/**
	 * OSバージョンチェックフラグ(ture:有効、false:無効)
	 */
	private boolean osVersionCheckFlag;

	/**
	 * 未同期チェックフラグ(ture:有効、false:無効)
	 */
	private boolean syncDateCheckFlag;

	/**
	 * テストモードフラグ(ture:有効、false:無効)
	 */
	private boolean testModeFlag;

	/**
	 * WEB管理ページからの売掛入金取消を反映するフラグ(ture:有効、false:無効)
	 */
	private boolean cancelReceivableApplyFlag;

	/*----------------------------------------------*/
	/* 表示項目等									*/
	/*----------------------------------------------*/
	/**
	 * 会社名
	 */
	private String coSyaMei;
	/**
	 * 店舗名
	 */
	private String ofName;
	/**
	 * テーブル名
	 */
	private String tableName;
	/**
	 * 同期日時(開始)
	 */
	private Timestamp syncKeyDateStart;
	/**
	 * 同期日時(終了)
	 */
	private Timestamp syncKeyDateEnd;
	/**
	 * 同期データ件数
	 */
	private Integer syncDataCount;
	/**
	 * POS同期(下り)制御更新日時
	 */
	private Timestamp psdmUpdDate;
	/**
	 * 顧客マッピングステータス
	 */
	private Integer kokyakuMappingStatus;
	/**
	 * 外部予約メール取り込み利用有無
	 */
	private boolean usingHpbReservationImportMail;

	/*-------------------------------------------------------*/
	/*-	更新用画面保持項目									-*/
	/*-------------------------------------------------------*/
	/**
	 * 端末ID
	 * @author shimajiri;2010/12/03
	 */
	private String potTermIdPara;

	/*-------------------------------------------------------*/
	/*-	メソッド											-*/
	/*-------------------------------------------------------*/
	/**
	 * @author shimajiri;2010/12/03
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @return potTermId
	 */
	@Column("pot_term_id")
	public String getPotTermId() {
		return potTermId;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @param potTermId セットする potTermId
	 */
	public void setPotTermId(String potTermId) {
		this.potTermId = potTermId;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @return changeAutoUpdateFlag
	 */
	@Column("change_auto_update_flag")
	public boolean isChangeAutoUpdateFlag() {
		return changeAutoUpdateFlag;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @param changeAutoUpdateFlag セットする changeAutoUpdateFlag
	 */
	public void setChangeAutoUpdateFlag(boolean changeAutoUpdateFlag) {
		this.changeAutoUpdateFlag = changeAutoUpdateFlag;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @return termName
	 */
	@Column("term_name")
	public String getTermName() {
		return termName;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @param termName セットする termName
	 */
	public void setTermName(String termName) {
		this.termName = termName;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @return syncFlag
	 */
	@Column("sync_flag")
	public boolean isSyncFlag() {
		return syncFlag;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @param syncFlag セットする syncFlag
	 */
	public void setSyncFlag(boolean syncFlag) {
		this.syncFlag = syncFlag;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @return syncNo
	 */
	@Column("sync_no")
	public Integer getSyncNo() {
		return syncNo;
	}

	/**
	 * @author shimajiri;2010/12/03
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
	/**
	 * @author shimajiri;2010/12/13
	 * @return potTermIdPara
	 */
	public String getPotTermIdPara() {
		return potTermIdPara;
	}

	/**
	 * @author shimajiri;2010/12/13
	 * @param potTermIdPara セットする potTermIdPara
	 */
	public void setPotTermIdPara(String potTermIdPara) {
		this.potTermIdPara = potTermIdPara;
	}

	/**
	 * @return potModelKbn
	 */
	public String getPotModelKbn() {
		return potModelKbn;
	}

	/**
	 * @param potModelKbn セットする potModelKbn
	 */
	public void setPotModelKbn(String potModelKbn) {
		this.potModelKbn = potModelKbn;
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
	 * @return coSyaMei
	 */
	public String getCoSyaMei() {
		return coSyaMei;
	}

	/**
	 * @param coSyaMei セットする coSyaMei
	 */
	public void setCoSyaMei(String coSyaMei) {
		this.coSyaMei = coSyaMei;
	}

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return tableName
	 */
	public String getTableName() {
		return tableName;
	}

	/**
	 * @param tableName セットする tableName
	 */
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	/**
	 * @return syncKeyDateStart
	 */
	public Timestamp getSyncKeyDateStart() {
		return syncKeyDateStart;
	}

	/**
	 * @param syncKeyDateStart セットする syncKeyDateStart
	 */
	public void setSyncKeyDateStart(Timestamp syncKeyDateStart) {
		this.syncKeyDateStart = syncKeyDateStart;
	}

	/**
	 * @return syncKeyDateEnd
	 */
	public Timestamp getSyncKeyDateEnd() {
		return syncKeyDateEnd;
	}

	/**
	 * @param syncKeyDateEnd セットする syncKeyDateEnd
	 */
	public void setSyncKeyDateEnd(Timestamp syncKeyDateEnd) {
		this.syncKeyDateEnd = syncKeyDateEnd;
	}

	/**
	 * @return syncDataCount
	 */
	public Integer getSyncDataCount() {
		return syncDataCount;
	}

	/**
	 * @param syncDataCount セットする syncDataCount
	 */
	public void setSyncDataCount(Integer syncDataCount) {
		this.syncDataCount = syncDataCount;
	}

	/**
	 * @return psdmUpdDate
	 */
	public Timestamp getPsdmUpdDate() {
		return psdmUpdDate;
	}

	/**
	 * @param psdmUpdDate セットする psdmUpdDate
	 */
	public void setPsdmUpdDate(Timestamp psdmUpdDate) {
		this.psdmUpdDate = psdmUpdDate;
	}

	/**
	 * @return kokyakuMappingStatus
	 */
	@Column("kokyaku_mapping_status")
	public Integer getKokyakuMappingStatus() {
		return kokyakuMappingStatus;
	}

	/**
	 * @param kokyakuMappingStatus セットする kokyakuMappingStatus
	 */
	public void setKokyakuMappingStatus(Integer kokyakuMappingStatus) {
		this.kokyakuMappingStatus = kokyakuMappingStatus;
	}

	/**
	 * @return termOsVersion
	 */
	@Column("term_os_version")
	public String getTermOsVersion() {
		return termOsVersion;
	}

	/**
	 * @param termOsVersion セットする termOsVersion
	 */
	public void setTermOsVersion(String termOsVersion) {
		this.termOsVersion = termOsVersion;
	}

	/**
	 * @return termVersionCheckFlag
	 */
	public boolean isTermVersionCheckFlag() {
		return termVersionCheckFlag;
	}

	/**
	 * @param termVersionCheckFlag セットする termVersionCheckFlag
	 */
	public void setTermVersionCheckFlag(boolean termVersionCheckFlag) {
		this.termVersionCheckFlag = termVersionCheckFlag;
	}

	/**
	 * @return osVersionCheckFlag
	 */
	public boolean isOsVersionCheckFlag() {
		return osVersionCheckFlag;
	}

	/**
	 * @param osVersionCheckFlag セットする osVersionCheckFlag
	 */
	public void setOsVersionCheckFlag(boolean osVersionCheckFlag) {
		this.osVersionCheckFlag = osVersionCheckFlag;
	}

	/**
	 * @return syncDateCheckFlag
	 */
	public boolean isSyncDateCheckFlag() {
		return syncDateCheckFlag;
	}

	/**
	 * @param syncDateCheckFlag セットする syncDateCheckFlag
	 */
	public void setSyncDateCheckFlag(boolean syncDateCheckFlag) {
		this.syncDateCheckFlag = syncDateCheckFlag;
	}

	/**
	 * @return testModeFlag
	 */
	public boolean isTestModeFlag() {
		return testModeFlag;
	}

	/**
	 * @param testModeFlag セットする testModeFlag
	 */
	public void setTestModeFlag(boolean testModeFlag) {
		this.testModeFlag = testModeFlag;
	}

	/**
	 * @return cancelReceivableApplyFlag
	 */
	public boolean isCancelReceivableApplyFlag() {
		return cancelReceivableApplyFlag;
	}

	/**
	 * @param cancelReceivableApplyFlag セットする cancelReceivableApplyFlag
	 */
	public void setCancelReceivableApplyFlag(boolean cancelReceivableApplyFlag) {
		this.cancelReceivableApplyFlag = cancelReceivableApplyFlag;
	}

	/**
	 * @return usingHpbReservationImportMail
	 */
	public boolean getUsingHpbReservationImportMail() {
		return usingHpbReservationImportMail;
	}

	/**
	 * @param usingHpbReservationImportMail セットする usingHpbReservationImportMail
	 */
	public void setUsingHpbReservationImportMail(boolean usingHpbReservationImportMail) {
		this.usingHpbReservationImportMail = usingHpbReservationImportMail;
	}

}
