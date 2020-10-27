package jp.co.groony.hm.web.hmma.hmma028;


public enum CustomizeReservationReceptFunction {
	SERVICE_ON("on", true),
	SERVICE_OFF("off", false),
	;
	private String displayOnStr;
	private boolean displayOn;
	private CustomizeReservationReceptFunction(String value, boolean dispON) {
		this.displayOnStr = value;
		this.displayOn = dispON;
	}
	public static CustomizeReservationReceptFunction getCustom(String vlaue) {
		
		for(CustomizeReservationReceptFunction m : values())
			if(m.displayOnStr.equals(vlaue)) return m;
		
		return SERVICE_OFF;
	}
	public boolean getCustomDispON() {
		return this.displayOn;
	}

}
