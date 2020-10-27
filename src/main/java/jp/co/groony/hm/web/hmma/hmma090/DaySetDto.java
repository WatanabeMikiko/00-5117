package jp.co.groony.hm.web.hmma.hmma090;

import java.io.Serializable;
import java.util.List;

public class DaySetDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4799529978539095098L;

	public String staffName;
	public String staffNameFurigana;

	public List<StaffCellDto> staffCellItems;
}
