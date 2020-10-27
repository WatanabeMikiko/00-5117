/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.framework.container.annotation.tiger.Component;
import org.seasar.framework.container.annotation.tiger.InstanceType;

/**
 * 予約開始・終了時間DTO
 * @author shirokawa
 *
 */
@Component(instance = InstanceType.SESSION)
public class ReservationStartEndTimeDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -441324603941738709L;

	/**
	 * 開始時間
	 */
	private Timestamp startTime;
	
	/**
	 * 終了時間
	 */
	private Timestamp endTime;
	
	
	
	/**
	 * @return startTime
	 */
	public Timestamp getStartTime() {
		return startTime;
	}

	/**
	 * @param startTime セットする startTime
	 */
	public void setStartTime(Timestamp startTime) {
		this.startTime = startTime;
	}

	/**
	 * @return endTime
	 */
	public Timestamp getEndTime() {
		return endTime;
	}

	/**
	 * @param endTime セットする endTime
	 */
	public void setEndTime(Timestamp endTime) {
		this.endTime = endTime;
	}
	
}
