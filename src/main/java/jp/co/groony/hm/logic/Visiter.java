package jp.co.groony.hm.logic;


public enum Visiter {
	NEW_CUSTOMER(true, "新規"), REGULAR_CUSTOMER(false, "リピーター"), ;
	private boolean status;
	private String str;

	private Visiter(boolean status, String statusString) {
		this.status = status;
		this.str = statusString;
	}

	public static Visiter getVisiter(boolean status) {
		for (Visiter m : values()) {
			if (m.status == status)
				return m;
		}
		return REGULAR_CUSTOMER;
	}

	public String ofString() {
		return str;
	}

}
