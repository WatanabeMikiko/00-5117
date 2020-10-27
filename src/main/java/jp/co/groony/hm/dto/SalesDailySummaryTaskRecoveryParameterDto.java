package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 売上集計バッチ制御 リカバリー処理のパラメータDTO
 * @author shirokawa
 */
@Bean(table="sales_daily_summary_task_recovery_parameter")
public class SalesDailySummaryTaskRecoveryParameterDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6052122490403521035L;

	/**
	 * パラメータNO(主キー)
	 */
	private Integer parameterNo;
	/**
	 * 会社コード(NULL:会社指定無し)
	 */
	private Integer companyCd;
	/**
	 * 店舗コード(NULL:店舗指定無し)
	 */
	private Integer officeCd;
	/**
	 * 対象営業日(開始)
	 */
	private String startOpenDate;
	/**
	 * 対象営業日(終了)
	 */
	private String endOpenDate;
	/**
	 * リカバリーフラグ(true:処理済を無視する false:処理済を無視しない)
	 */
	private boolean recoveryFlag;

	/**
	 * @return parameterNo
	 */
	@Column("parameter_no")
	public Integer getParameterNo() {
		return parameterNo;
	}

	/**
	 * @param parameterNo セットする parameterNo
	 */
	public void setParameterNo(Integer parameterNo) {
		this.parameterNo = parameterNo;
	}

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
	 * @return startOpenDate
	 */
	@Column("start_open_date")
	public String getStartOpenDate() {
		return startOpenDate;
	}

	/**
	 * @param startOpenDate セットする startOpenDate
	 */
	public void setStartOpenDate(String startOpenDate) {
		this.startOpenDate = startOpenDate;
	}

	/**
	 * @return endOpenDate
	 */
	@Column("end_open_date")
	public String getEndOpenDate() {
		return endOpenDate;
	}

	/**
	 * @param endOpenDate セットする endOpenDate
	 */
	public void setEndOpenDate(String endOpenDate) {
		this.endOpenDate = endOpenDate;
	}

	/**
	 * @return recoveryFlag
	 */
	@Column("recovery_flag")
	public boolean isRecoveryFlag() {
		return recoveryFlag;
	}

	/**
	 * @param recoveryFlag セットする recoveryFlag
	 */
	public void setRecoveryFlag(boolean recoveryFlag) {
		this.recoveryFlag = recoveryFlag;
	}

}
