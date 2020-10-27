package jp.co.groony.hm;

import java.io.Serializable;

public enum HmPreView implements Serializable {
	ON("on") {
		@Override
		public String getMySelfHref() {
			return "#";
		}
	},
	CONFIRMATION("confirmation") {
		@Override
		public String getMySelfHref() {
			return "#";
		}
	},
	CALENDER("cal") {
		@Override
		public String getMySelfHref() {
			return "#";
		}
	},
	OFF("off") {
		@Override
		public String getMySelfHref() {
			return null;
		}
	},
	;

	private String val;
	public final String elapsed = "99";

	public final String kyaName = "お客様名";
	public final String kyaKaiinNo = "01234567890";
	public final String kyaPublicKaiinNo = "9876543210";
	public final String kyaPoint = "0";


	public final String syaMei = "プレビュー会社名";
	public final String ofName = "プレビュー店舗名";
	public final String ofPosNo1 = "1234-5678";
	public final String ofAddressDisp = "都道府県市町村区マンション名";
	public final String ofTel1 = "012-3456-7890";

	public final String rsvMm = "12";
	public final String rsvDd = "24";
	public final String rsvWeek = "(月)";
	public final String rsvStartTime = "10:00";
	public final String rsvEndTime = "11:00";
	public final String rsvWorkTimeHour = "1";
	public final String rsvWorkTimeMinute = "30";
	public final String rsvServiceList = "プレビュー商品１　⁄　プレビュー商品２";

	public abstract String getMySelfHref();

	private HmPreView(String val) {
		this.val = val;
	}

	static public HmPreView getPreViewStatus(String val) {
		if (val == null)
			return OFF;
		for (HmPreView m : values()) {
			if (m.val.equals(val))
				return m;
		}
		return OFF;
	}
}
