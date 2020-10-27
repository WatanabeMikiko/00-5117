package jp.co.groony.hm.web.hmma.hmma090;

import java.util.Comparator;

import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.util.GrStr;

/**
 *  スタッフのシフト － フリガナ、ユーザ名でソート
 *
 * @author ikemoto
 *
 */
public class StaffShiftNameComparator implements Comparator {

	/**
	 * 昇順
	 */
	public static final String ASC = "ASC";
	/**
	 * 降順
	 */
	public static final String DESC = "DESC";

	private SortOrder sortOrder;

	/**
	 * CSV出力区分
	 */
	public static enum SortOrder {
		/**
		 * 昇順
		 */
		ASC,
		/**
		 * 降順
		 */
		DESC,
	}

	/**
	 * コンストラクタ
	 *
	 * @param sortOrder
	 */
	public StaffShiftNameComparator(SortOrder sortOrder) {
		super();
		this.sortOrder = sortOrder;
	}

	public int compare(Object s, Object t) {

		int comp = 0;

		//フリガナでソート
		if (this.sortOrder == SortOrder.ASC) {
			comp = GrStr.compareToString(((HaUserHolidayTimeDto) s).getStaffNameFurigana(), ((HaUserHolidayTimeDto) t).getStaffNameFurigana());
		} else {
			comp = GrStr.compareToString(((HaUserHolidayTimeDto) t).getStaffNameFurigana(), ((HaUserHolidayTimeDto) s).getStaffNameFurigana());
		}
		if (comp != 0) {
			return comp;
		}

		//ユーザ名でソート
		if (this.sortOrder == SortOrder.ASC) {
			comp = GrStr.compareToString(((HaUserHolidayTimeDto) s).getStaffName(), ((HaUserHolidayTimeDto) t).getStaffName());
		} else {
			comp = GrStr.compareToString(((HaUserHolidayTimeDto) t).getStaffName(), ((HaUserHolidayTimeDto) s).getStaffName());
		}
		if (comp != 0) {
			return comp;
		}

		//日付でソート
		if (this.sortOrder == SortOrder.ASC) {
			return ((HaUserHolidayTimeDto) s).getHuhDay().compareTo(((HaUserHolidayTimeDto) t).getHuhDay());
		} else {
			return ((HaUserHolidayTimeDto) t).getHuhDay().compareTo(((HaUserHolidayTimeDto) s).getHuhDay());
		}

	}

}
