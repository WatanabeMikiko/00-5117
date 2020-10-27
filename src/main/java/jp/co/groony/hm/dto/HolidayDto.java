/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 休日TBL DTO
 * @author ootsubo
 *
 */
@Bean(table="holiday")
public class HolidayDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -836906036238827555L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 休日
	 */
	private Timestamp holHoliday;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日付
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 更新日付
	 */
	private Timestamp timestamp;
	
	/**
	 * 
	 */
	private String weekText;
	
	/**
	 * 自動登録フラグ
	 */
	private boolean autoRegFlg;
	
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	
	/**
	 * 取消フラグ
	 */
	private boolean cancelFlg;

	/*-------------------------------*/
	/*-表示項目制御用insertFlg		-*/
	/*-------------------------------*/
	/**
	 * 
	 */
	private boolean insFlg;
	
	/**
	 * 
	 * @author shimajiri;2010/12/09
	 */
	private boolean salesFlg;
	
	/*-------------------------------*/
	/*-								-*/
	/*-------------------------------*/
	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd 設定する officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate,	String updUser, Timestamp timestamp){
		
		//登録者
		if(null != regUser){
			this.regUser = regUser;	
		}
		//登録日付
		if(null != regDate){
			this.regDate = regDate;	
		}
		//更新者
		if(null != updUser){
			this.updUser = updUser;	
		}
		//更新日付
		if(null != timestamp){
			this.timestamp = timestamp;	
		}
		
	}

	/**
	 * @return holHoliday
	 */
	@Column("hol_holiday")
	public Timestamp getHolHoliday() {
		return holHoliday;
	}

	/**
	 * @param holHoliday 設定する holHoliday
	 */
	public void setHolHoliday(Timestamp holHoliday) {
		this.holHoliday = holHoliday;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate 設定する regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser 設定する updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return auto_reg_flg
	 */
	@Column("auto_reg_flg")
	public boolean isAutoRegFlg() {
		return autoRegFlg;
	}

	/**
	 * @param auto_reg_flg 設定する auto_reg_flg
	 */
	public void setAutoRegFlg(boolean autoRegFlg) {
		this.autoRegFlg = autoRegFlg;
	}

	/**
	 * @return weekText
	 */
	public String getWeekText() {
		return weekText;
	}

	/**
	 * @param weekText 設定する weekText
	 */
	public void setWeekText(String weekText) {
		this.weekText = weekText;
	}
	
	/**
	 * @return cancelFlg
	 */
	public boolean isCancelFlg() {
		return cancelFlg;
	}

	/**
	 * @param cancelFlg セットする cancelFlg
	 */
	public void setCancelFlg(boolean cancelFlg) {
		this.cancelFlg = cancelFlg;
	}
	
	/*-------------------------------*/
	/*-表示項目制御用				-*/
	/*-------------------------------*/
	/**
	 * @return insFlg
	 */
	public boolean isInsFlg() {
		return insFlg;
	}

	/**
	 * @param insFlg 設定する insFlg
	 */
	public void setInsFlg(boolean insFlg) {
		this.insFlg = insFlg;
	}

	/**
	 * @author shimajiri;2010/12/09
	 * @return salesFlg
	 */
	public boolean isSalesFlg() {
		return salesFlg;
	}

	/**
	 * @author shimajiri;2010/12/09
	 * @param salesFlg セットする salesFlg
	 */
	public void setSalesFlg(boolean salesFlg) {
		this.salesFlg = salesFlg;
	}

}
