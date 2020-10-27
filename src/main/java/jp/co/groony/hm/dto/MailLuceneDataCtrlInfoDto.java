/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.util.Date;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ジョイントメールLuceneデータ処理コントローラ情報TBL　DTO
 * @author ootsubo
 *
 */
@Bean(table="mail_lucene_data_ctrl_info")
public class MailLuceneDataCtrlInfoDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7717718472842995166L;

	/**
	 * キー
	 */
	private Integer id;

	/**
	 * タスク監視インターバル
	 */
	private Integer tskInterval;

	/**
	 * プロセス死活フラグ
	 */
	private boolean processActive;

	/**
	 * タスクの起動フラグ
	 */
	private boolean stopFlg;

	/**
	 * 更新日付
	 */
	private Date updDate;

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
	 * @return processActive
	 */
	@Column("process_active")
	public boolean isProcessActive() {
		return processActive;
	}

	/**
	 * @param processActive 設定する processActive
	 */
	public void setProcessActive(boolean processActive) {
		this.processActive = processActive;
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

}
