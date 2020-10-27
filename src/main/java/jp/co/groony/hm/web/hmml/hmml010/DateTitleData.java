package jp.co.groony.hm.web.hmml.hmml010;

import java.io.Serializable;

/**
 * 日付 日（日付、曜日）の繰り返し 常に7件
 */
public class DateTitleData implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 711160142221914170L;

	public DateTitleData() {
	}

	public String dateStr;
	public String weekStr;

	/**
	 * 曜日
	 * Calendar.DAY_OF_WEEK
	 */
	public int dayOfWeek;

}
