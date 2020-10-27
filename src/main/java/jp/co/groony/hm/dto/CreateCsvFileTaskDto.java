package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * CSV作成バッチ制御DTO
 * @author k.nishikawa
 *
 */
@Bean(table="create_csv_file_task")
public class CreateCsvFileTaskDto {

	private Integer companyCd;
	private Integer procNo;
	private String paramCd;
	private String paramValue;
	private Integer tenpoGroupNo;
	private String procStat;
	private Timestamp procDate;
	private String procResultMsg;
	private String regUser;
	private Timestamp regDate;
	private String updUser;
	private Timestamp timestamp;

	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	@Column("proc_no")
	public Integer getProcNo() {
		return procNo;
	}

	public void setProcNo(Integer procNo) {
		this.procNo = procNo;
	}

	@Column("param_cd")
	public String getParamCd() {
		return paramCd;
	}

	public void setParamCd(String paramCd) {
		this.paramCd = paramCd;
	}

	@Column("param_value")
	public String getParamValue() {
		return paramValue;
	}

	public void setParamValue(String paramValue) {
		this.paramValue = paramValue;
	}

	@Column("tenpo_group_no")
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}

	@Column("proc_stat")
	public String getProcStat() {
		return procStat;
	}

	public void setProcStat(String procStat) {
		this.procStat = procStat;
	}

	@Column("proc_date")
	public Timestamp getProcDate() {
		return procDate;
	}

	public void setProcDate(Timestamp procDate) {
		this.procDate = procDate;
	}

	@Column("proc_result_msg")
	public String getProcResultMsg() {
		return procResultMsg;
	}

	public void setProcResultMsg(String procResultMsg) {
		this.procResultMsg = procResultMsg;
	}

	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
