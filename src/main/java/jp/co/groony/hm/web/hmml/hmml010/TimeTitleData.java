package jp.co.groony.hm.web.hmml.hmml010;

import java.io.Serializable;

/**
 * 時刻表示データ（開店から終了までの15分単位）
 */
public class TimeTitleData implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8875590751754809829L;

	public String timeStyle;
	public String timeStr;
}
