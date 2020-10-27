package jp.co.groony.hm.web.hmml.hmml010;

import java.io.Serializable;

/**
 * 日付 月（年、月、列幅）の繰り返し 最大2件 通常1件
 */
public class MonthTitleData implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6890981635086522099L;

	public String yearStr;
	public String monthStr;
	public Integer colsValue;
}
