package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.sql.Date;

import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonLogic.Maeuke;

public class Hmma21CommonDto implements Serializable {

	/**
	 * 
	 */
	private static final long	serialVersionUID	= -4798318458735411027L;

	public Integer companyCd;
	public Integer officeCd;
	public String haUserId;
	public String openDateStart;
	public String openDateEnd;
	public Date kijyunDate;
	public String haUserName;
	public Maeuke maeuke;

	public Hmma21CommonDto(Integer companyCd, Integer officeCd, String openDateStart, String openDateEnd, Date kijyunDate, Maeuke maeuke, String haUserName) {
		this.companyCd = companyCd;
		this.officeCd = officeCd;
		this.openDateStart = openDateStart;
		this.openDateEnd = openDateEnd;
		this.kijyunDate = kijyunDate;
		this.haUserId = null;
		this.maeuke = maeuke;
		this.haUserName = haUserName;
	}
	public Hmma21CommonDto(Integer companyCd, Integer officeCd, String openDateStart, String openDateEnd, Date kijyunDate, String haUserId, Maeuke maeuke, String haUserName) {
		this.companyCd = companyCd;
		this.officeCd = officeCd;
		this.openDateStart = openDateStart;
		this.openDateEnd = openDateEnd;
		this.kijyunDate = kijyunDate;
		this.haUserId = haUserId;
		this.maeuke = maeuke;
		this.haUserName = haUserName;
	}
}
