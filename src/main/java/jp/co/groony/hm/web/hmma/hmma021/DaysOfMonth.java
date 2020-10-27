package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.sql.Date;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.util.GrDate;

public class DaysOfMonth implements Serializable {

	private static final long serialVersionUID = 8011563674447987922L;
	public String _1st;
	public String _2nd;
	public String _3rd;
	public String _4th;
	public String _5th;
	public String _6th;
	public String _7th;
	public String _8th;
	public String _9th;
	public String _10th;
	public String _11th;
	public String _12th;
	public String _13th;
	public String _14th;
	public String _15th;
	public String _16th;
	public String _17th;
	public String _18th;
	public String _19th;
	public String _20th;
	public String _21th;
	public String _22th;
	public String _23th;
	public String _24th;
	public String _25th;
	public String _26th;
	public String _27th;
	public String _28th;
	public String _29th;
	public String _30th;
	public String _31th;

	public boolean day28DispOn = false;
	public boolean day29DispOn = false;
	public boolean day30DispOn = false;
	public boolean day31DispOn = false;

	public void convertDaysToyyyyMMdd() {
		_1st = _1st.replace("-", "");
		_2nd = _2nd.replace("-", "");
		_3rd = _3rd.replace("-", "");
		_4th = _4th.replace("-", "");

		_4th = _4th.replace("-", "");
		_5th = _5th.replace("-", "");
		_6th = _6th.replace("-", "");
		_7th = _7th.replace("-", "");
		_8th = _8th.replace("-", "");
		_9th = _9th.replace("-", "");
		_10th = _10th.replace("-", "");
		_11th = _11th.replace("-", "");
		_12th = _12th.replace("-", "");
		_13th = _13th.replace("-", "");
		_14th = _14th.replace("-", "");
		_15th = _15th.replace("-", "");
		_16th = _16th.replace("-", "");
		_17th = _17th.replace("-", "");
		_18th = _18th.replace("-", "");
		_19th = _19th.replace("-", "");
		_20th = _20th.replace("-", "");
		_21th = _21th.replace("-", "");
		_22th = _22th.replace("-", "");
		_23th = _23th.replace("-", "");
		_24th = _24th.replace("-", "");
		_25th = _25th.replace("-", "");
		_26th = _26th.replace("-", "");
		_27th = _27th.replace("-", "");
		_28th = _28th.replace("-", "");
		if(_29th != null)
		_29th = _29th.replace("-", "");
		if(_30th != null)
		_30th = _30th.replace("-", "");
		if(_31th != null)
		_31th = _31th.replace("-", "");
	}
	public void setDaysOfMonth(String firstDayOfMonth) throws ParseException {
		int endDay = GrDate.getManthEnd(
				Integer.valueOf(firstDayOfMonth.substring(0, 4)),
				Integer.valueOf(firstDayOfMonth.substring(4, 6)));
		_1st = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(1)).toString();
		_2nd = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(2)).toString();
		_3rd = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(3)).toString();
		_4th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(4)).toString();
		_5th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(5)).toString();
		_6th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(6)).toString();
		_7th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(7)).toString();
		_8th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(8)).toString();
		_9th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(9)).toString();
		_10th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(10)).toString();
		_11th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(11)).toString();
		_12th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(12)).toString();
		_13th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(13)).toString();
		_14th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(14)).toString();
		_15th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(15)).toString();
		_16th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(16)).toString();
		_17th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(17)).toString();
		_18th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(18)).toString();
		_19th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(19)).toString();
		_20th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(20)).toString();
		_21th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(21)).toString();
		_22th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(22)).toString();
		_23th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(23)).toString();
		_24th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(24)).toString();
		_25th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(25)).toString();
		_26th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(26)).toString();
		_27th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(27)).toString();
		_28th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(28)).toString();

		if(28 == endDay) {
			day28DispOn = true;
			return; 
		}
		_29th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(29)).toString();
		if(29 == endDay) {
			day29DispOn = true;
			return ;
		}
		_30th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(30)).toString();
		if(30 == endDay) {
			day30DispOn = true;
			return;
		}
		_31th = GrDate.strToDate(
				firstDayOfMonth.substring(0, 4) + "-"
						+ firstDayOfMonth.substring(4, 6) + "-"
						+ String.valueOf(31)).toString();
		day31DispOn = true;
	}

	public Date[] getDateFromDaysOfMonth() throws ParseException {
		List<Date>result = new ArrayList<Date>();
		result.add(GrDate.strToDate(_1st));
		result.add(GrDate.strToDate(_2nd));
		result.add(GrDate.strToDate(_3rd));
		result.add(GrDate.strToDate(_4th));
		result.add(GrDate.strToDate(_5th));
		result.add(GrDate.strToDate(_6th));
		result.add(GrDate.strToDate(_7th));
		result.add(GrDate.strToDate(_8th));
		result.add(GrDate.strToDate(_9th));
		result.add(GrDate.strToDate(_10th));
		result.add(GrDate.strToDate(_11th));
		result.add(GrDate.strToDate(_12th));
		result.add(GrDate.strToDate(_13th));
		result.add(GrDate.strToDate(_14th));
		result.add(GrDate.strToDate(_15th));
		result.add(GrDate.strToDate(_16th));
		result.add(GrDate.strToDate(_17th));
		result.add(GrDate.strToDate(_18th));
		result.add(GrDate.strToDate(_19th));
		result.add(GrDate.strToDate(_20th));
		result.add(GrDate.strToDate(_21th));
		result.add(GrDate.strToDate(_22th));
		result.add(GrDate.strToDate(_23th));
		result.add(GrDate.strToDate(_24th));
		result.add(GrDate.strToDate(_25th));
		result.add(GrDate.strToDate(_26th));
		result.add(GrDate.strToDate(_27th));

		if (day28DispOn) {
			result.add(GrDate.strToDate(_28th));
			return (Date[])result.toArray(new Date[result.size()]);
		}
		if (day29DispOn) {
			result.add(GrDate.strToDate(_28th));
			result.add(GrDate.strToDate(_29th));
			return (Date[])result.toArray(new Date[result.size()]);
		}
		if (day30DispOn) {
			result.add(GrDate.strToDate(_28th));
			result.add(GrDate.strToDate(_29th));
			result.add(GrDate.strToDate(_30th));
			return (Date[])result.toArray(new Date[result.size()]);
		}
		result.add(GrDate.strToDate(_28th));
		result.add(GrDate.strToDate(_29th));
		result.add(GrDate.strToDate(_30th));
		result.add(GrDate.strToDate(_31th));
		return (Date[])result.toArray(new Date[result.size()]);
	}
	
	public DaysOfMonthTitle[] getDaysOfMonthTitle() {
		List<DaysOfMonthTitle> result = new ArrayList<DaysOfMonthTitle>();
		int end = 31;
		if(day28DispOn) end = 28;
		if(day29DispOn) end = 29;
		if(day30DispOn) end = 30;

		for(int i = 0; i < end; i++) {
			result.add(new DaysOfMonthTitle("販売数", "売上高合計"));
		}
		return (DaysOfMonthTitle[]) result.toArray(new DaysOfMonthTitle[result.size()]);
	}
	public class DaysOfMonthTitle implements Serializable {
		private static final long serialVersionUID = 8106801879920411715L;
		public DaysOfMonthTitle(String cntTitle, String totalTitle) {
			this.cntTitle = cntTitle;
			this.totalTitle = totalTitle;
		}
		public String cntTitle;
		public String totalTitle;
	}
}
