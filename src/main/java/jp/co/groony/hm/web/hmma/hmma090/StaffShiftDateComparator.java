package jp.co.groony.hm.web.hmma.hmma090;

import java.util.Comparator;

import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.util.GrStr;

/**
 *  スタッフのシフト － 日付、フリガナ、ユーザ名でソート
 *
 * @author ikemoto
 *
 */
public class StaffShiftDateComparator implements Comparator {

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
	public StaffShiftDateComparator(SortOrder sortOrder) {
		super();
		this.sortOrder = sortOrder;
	}

	public int compare(Object s, Object t) {

		int comp = 0;

		//日付でソート
		if (this.sortOrder == SortOrder.ASC) {
			comp = ((HaUserHolidayTimeDto) s).getHuhDay().compareTo(((HaUserHolidayTimeDto) t).getHuhDay());
		} else {
			comp = ((HaUserHolidayTimeDto) t).getHuhDay().compareTo(((HaUserHolidayTimeDto) s).getHuhDay());
		}
		if (comp != 0) {
			return comp;
		}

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
			return GrStr.compareToString(((HaUserHolidayTimeDto) s).getStaffName(), ((HaUserHolidayTimeDto) t).getStaffName());
		} else {
			return GrStr.compareToString(((HaUserHolidayTimeDto) t).getStaffName(), ((HaUserHolidayTimeDto) s).getStaffName());
		}

	}
}
