/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * アンケートテーブル拡張DAO
 * @author T.Anzawa
 *
 */
public class EnqueteExpDto extends EnqueteDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = 977761420455875781L;

	/**
	 * メールSubject
	 */
	private String senqSubject;
	/**
	 * 配信ステータス
	 */
	private String senqSendStatus;
	/**
	 * 配信ステータス名称
	 */
	private String senqSendStatusName;
	/**
	 * 配信区分
	 */
	private String senqSendKbn;

	/**
	 * 公開終了日
	 */
	private Timestamp enqCloseDate;

	/**
	 * 公開終了時間（時)
	 */
	private String enqCloseTimeHour;

	/**
	 * 公開終了時間（時)
	 */
	private String enqCloseTimeMin;



	public String getSenqSendStatus() {
		return senqSendStatus;
	}

	public void setSenqSendStatus(String senqSendStatus) {
		this.senqSendStatus = senqSendStatus;
	}

	public String getSenqSendStatusName() {
		return senqSendStatusName;
	}

	public void setSenqSendStatusName(String senqSendStatusName) {
		this.senqSendStatusName = senqSendStatusName;
	}

	public String getSenqSubject() {
		return senqSubject;
	}

	public void setSenqSubject(String senqSubject) {
		this.senqSubject = senqSubject;
	}

	public String getSenqSendKbn() {
		return senqSendKbn;
	}

	public void setSenqSendKbn(String senqSendKbn) {
		this.senqSendKbn = senqSendKbn;
	}

	/**
	 * @return enqCloseDate
	 */
	public Timestamp getEnqCloseDate() {
		return enqCloseDate;
	}

	/**
	 * @param enqCloseDate 設定する enqCloseDate
	 */
	public void setEnqCloseDate(Timestamp enqCloseDate) {
		this.enqCloseDate = enqCloseDate;
	}

	/**
	 * @return enqCloseTimeHour
	 */
	public String getEnqCloseTimeHour() {
		return enqCloseTimeHour;
	}

	/**
	 * @param enqCloseTimeHour 設定する enqCloseTimeHour
	 */
	public void setEnqCloseTimeHour(String enqCloseTimeHour) {
		this.enqCloseTimeHour = enqCloseTimeHour;
	}

	/**
	 * @return enqCloseTimeMin
	 */
	public String getEnqCloseTimeMin() {
		return enqCloseTimeMin;
	}

	/**
	 * @param enqCloseTimeMin 設定する enqCloseTimeMin
	 */
	public void setEnqCloseTimeMin(String enqCloseTimeMin) {
		this.enqCloseTimeMin = enqCloseTimeMin;
	}


}