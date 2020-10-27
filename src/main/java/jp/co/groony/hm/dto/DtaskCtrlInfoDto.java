/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author Administrator
 *
 */
@Bean(table="dtask_ctrl_info")
public class DtaskCtrlInfoDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -6258593563105214251L;

	/**
	 *
	 */
	private Integer id;

	/**
	 *
	 */
	private Integer tskInterval;

	/**
	 *
	 */
	private boolean processActive;

	/**
	 * true=停止指示
	 */
	private boolean stopFlg;

	/**
	 * 更新日時
	 */
	private Date updDate;

	/**
	 * 再起動日時
	 */
	private Timestamp lastShutdownDate;

	/**
	 * @return lastShutdownDate
	 */
	@Column("last_shutdown_date")
	public Timestamp getLastShutdownDate() {
		return lastShutdownDate;
	}

	/**
	 * @param lastShutdownDate セットする lastShutdownDate
	 */
	public void setLastShutdownDate(Timestamp lastShutdownDate) {
		this.lastShutdownDate = lastShutdownDate;
	}

	/**
	 * @return shutdownFromTime
	 */
	@Column("shutdown_from_time")
	public String getShutdownFromTime() {
		return shutdownFromTime;
	}

	/**
	 * @param shutdownFromTime セットする shutdownFromTime
	 */
	public void setShutdownFromTime(String shutdownFromTime) {
		this.shutdownFromTime = shutdownFromTime;
	}

	/**
	 * @return shutdownToTime
	 */
	@Column("shutdown_to_time")
	public String getShutdownToTime() {
		return shutdownToTime;
	}

	/**
	 * @param shutdownToTime セットする shutdownToTime
	 */
	public void setShutdownToTime(String shutdownToTime) {
		this.shutdownToTime = shutdownToTime;
	}

	/**
	 *
	 */
	private String shutdownFromTime;

	/**
	 *
	 */
	private String shutdownToTime;

	/**
	 * @return id
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * @param id 設定する id
	 */
	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * @return tskInterval
	 */
	@Column("tsk_interval")
	public Integer getTskInterval() {
		return tskInterval;
	}

	/**
	 * @param tskInterval 設定する tskInterval
	 */
	public void setTskInterval(Integer tskInterval) {
		this.tskInterval = tskInterval;
	}

	/**
	 * @return stopFlg
	 */
	@Column("stop_flg")
	public boolean isStopFlg() {
		return stopFlg;
	}

	/**
	 * @param stopFlg 設定する stopFlg
	 */
	public void setStopFlg(boolean stopFlg) {
		this.stopFlg = stopFlg;
	}

	/**
	 * @return updDate
	 */
	@Column("upd_date")
	public Date getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate 設定する updDate
	 */
	public void setUpdDate(Date updDate) {
		this.updDate = updDate;
	}

	@Column("process_active")
	public boolean isProcessActive() {
		return processActive;
	}

	public void setProcessActive(boolean dtcProcessSts) {
		this.processActive = dtcProcessSts;
	}

}
