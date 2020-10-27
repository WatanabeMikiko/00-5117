/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.framework.container.annotation.tiger.Component;
import org.seasar.framework.container.annotation.tiger.InstanceType;

/**
 * 時間DTO
 * @author shirokawa
 *
 */
@Component(instance = InstanceType.SESSION)
public class TimelyDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6961090749561187812L;
	
	/**
	 * 時間
	 */
	private Timestamp timely;
	
	
	/**
	 * @return timely
	 */
	public Timestamp getTimely() {
		return timely;
	}

	/**
	 * @param timely セットする timely
	 */
	public void setTimely(Timestamp timely) {
		this.timely = timely;
	}
	
}
