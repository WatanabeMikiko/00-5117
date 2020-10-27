/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author Administrator
 *
 */
@Bean(table="dynamic_task")
public class DynamicTaskDto implements Serializable{


	/**
	 *
	 */
	private static final long serialVersionUID = 4677197279706932955L;
/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 *
	 */
	private Integer dtaskId;
	/**
	 * 機能ID（dTaskApp.diconに指定したタスクのコンポーネント名を指定する。）
	 */
	private String functionId;

	/**
	 *
	 */
	private Integer companyCd;

	/**
	 *
	 */
	private String dtControlCd;

	/**
	 *
	 */
	private String dtStatus;

	/**
	 *
	 */
	private String dtSpecifiedTime;

	/**
	 *
	 */
	private String dtNote;

	/**
	 *
	 */
	private Boolean wbootFlg;

	/**
	 *
	 */
	private String dtParam1;

	/**
	 *
	 */
	private String dtParam2;

	/**
	 *
	 */
	private String dtParam3;

	/**
	 *
	 */
	private String dtParam4;

	/**
	 *
	 */
	private String dtParam5;

	/**
	 *
	 */
	private String dtParam6;

	/**
	 *
	 */
	private String dtParam7;

	/**
	 *
	 */
	private String dtParam8;

	/**
	 *
	 */
	private String dtParam9;

	/**
	 *
	 */
	private String dtParam10;

	/**
	 *
	 */
	private String regUser;

	/**
	 *
	 */
	private Timestamp regDate;

	/**
	 *
	 */
	private String updUser;

	/**
	 *
	 */
	private Timestamp timestamp;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * ダイナミックタスク制御コード名称
	 */
	private String dtControlCdName;
	/**
	 * ダイナミックタスクステータス名称
	 */
	private String dtStatusName;

	private boolean delFlg;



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
	 * @return dtaskId
	 */
	@Column("dtask_id")
	public Integer getDtaskId() {
		return dtaskId;
	}

	/**
	 * @param dtaskId 設定する dtaskId
	 */
	public void setDtaskId(Integer dtaskId) {
		this.dtaskId = dtaskId;
	}

	/**
	 * @return functionId
	 */
	@Column("function_id")
	public String getFunctionId() {
		return functionId;
	}

	/**
	 * @param functionId 設定する functionId
	 */
	public void setFunctionId(String functionId) {
		this.functionId = functionId;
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
	 * @return dtControlCd
	 */
	@Column("dt_control_cd")
	public String getDtControlCd() {
		return dtControlCd;
	}

	/**
	 * @param dtControlCd 設定する dtControlCd
	 */
	public void setDtControlCd(String dtControlCd) {
		this.dtControlCd = dtControlCd;
	}

	/**
	 * @return dtStatus
	 */
	@Column("dt_status")
	public String getDtStatus() {
		return dtStatus;
	}

	/**
	 * @param dtStatus 設定する dtStatus
	 */
	public void setDtStatus(String dtStatus) {
		this.dtStatus = dtStatus;
	}

	/**
	 * @return dtSpecifiedTime
	 */
	@Column("dt_specified_time")
	public String getDtSpecifiedTime() {
		return dtSpecifiedTime;
	}

	/**
	 * @param dtSpecifiedTime 設定する dtSpecifiedTime
	 */
	public void setDtSpecifiedTime(String dtSpecifiedTime) {
		this.dtSpecifiedTime = dtSpecifiedTime;
	}

	/**
	 * @return dtNote
	 */
	@Column("dt_note")
	public String getDtNote() {
		return dtNote;
	}

	/**
	 * @param dtNote 設定する dtNote
	 */
	public void setDtNote(String dtNote) {
		this.dtNote = dtNote;
	}

	/**
	 * @return wbootFlg
	 */
	@Column("wboot_flg")
	public Boolean getWbootFlg() {
		return wbootFlg;
	}

	/**
	 * @param wbootFlg 設定する wbootFlg
	 */
	public void setWbootFlg(Boolean wbootFlg) {
		this.wbootFlg = wbootFlg;
	}

	/**
	 * @return dtParam1
	 */
	@Column("dt_param1")
	public String getDtParam1() {
		return dtParam1;
	}

	/**
	 * @param dtParam1 設定する dtParam1
	 */
	public void setDtParam1(String dtParam1) {
		this.dtParam1 = dtParam1;
	}

	/**
	 * @return dtParam2
	 */
	@Column("dt_param2")
	public String getDtParam2() {
		return dtParam2;
	}

	/**
	 * @param dtParam2 設定する dtParam2
	 */
	public void setDtParam2(String dtParam2) {
		this.dtParam2 = dtParam2;
	}

	/**
	 * @return dtParam3
	 */
	@Column("dt_param3")
	public String getDtParam3() {
		return dtParam3;
	}

	/**
	 * @param dtParam3 設定する dtParam3
	 */
	public void setDtParam3(String dtParam3) {
		this.dtParam3 = dtParam3;
	}

	/**
	 * @return dtParam4
	 */
	@Column("dt_param4")
	public String getDtParam4() {
		return dtParam4;
	}

	/**
	 * @param dtParam4 設定する dtParam4
	 */
	public void setDtParam4(String dtParam4) {
		this.dtParam4 = dtParam4;
	}

	/**
	 * @return dtParam5
	 */
	@Column("dt_param5")
	public String getDtParam5() {
		return dtParam5;
	}

	/**
	 * @param dtParam5 設定する dtParam5
	 */
	public void setDtParam5(String dtParam5) {
		this.dtParam5 = dtParam5;
	}

	/**
	 * @return dtParam6
	 */
	@Column("dt_param6")
	public String getDtParam6() {
		return dtParam6;
	}

	/**
	 * @param dtParam6 設定する dtParam6
	 */
	public void setDtParam6(String dtParam6) {
		this.dtParam6 = dtParam6;
	}

	/**
	 * @return dtParam7
	 */
	@Column("dt_param7")
	public String getDtParam7() {
		return dtParam7;
	}

	/**
	 * @param dtParam7 設定する dtParam7
	 */
	public void setDtParam7(String dtParam7) {
		this.dtParam7 = dtParam7;
	}

	/**
	 * @return dtParam8
	 */
	@Column("dt_param8")
	public String getDtParam8() {
		return dtParam8;
	}

	/**
	 * @param dtParam8 設定する dtParam8
	 */
	public void setDtParam8(String dtParam8) {
		this.dtParam8 = dtParam8;
	}

	/**
	 * @return dtParam9
	 */
	@Column("dt_param9")
	public String getDtParam9() {
		return dtParam9;
	}

	/**
	 * @param dtParam9 設定する dtParam9
	 */
	public void setDtParam9(String dtParam9) {
		this.dtParam9 = dtParam9;
	}

	/**
	 * @return dtParam10
	 */
	@Column("dt_param10")
	public String getDtParam10() {
		return dtParam10;
	}

	/**
	 * @param dtParam10 設定する dtParam10
	 */
	public void setDtParam10(String dtParam10) {
		this.dtParam10 = dtParam10;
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


	public String getDtControlCdName() {
		return dtControlCdName;
	}


	public void setDtControlCdName(String dtControlCdName) {
		this.dtControlCdName = dtControlCdName;
	}


	public String getDtStatusName() {
		return dtStatusName;
	}


	public void setDtStatusName(String dtStatusName) {
		this.dtStatusName = dtStatusName;
	}


	/**
	 * @return delFlg
	 */
	public boolean isDelFlg() {
		return delFlg;
	}


	/**
	 * @param delFlg 設定する delFlg
	 */
	public void setDelFlg(boolean delFlg) {
		this.delFlg = delFlg;
	}

}
