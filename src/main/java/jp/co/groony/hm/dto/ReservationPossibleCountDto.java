/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author n.shinki
 *
 */
@Bean(table="reservation_possible_count")
public class ReservationPossibleCountDto  implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7996596024607527535L;

	/*-----------------------------------------------*/
	/*-ＤＢ用										-*/
	/*-----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 予約可能数
	 */
	private Integer possibleCount;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 更新日
	 */
	private Timestamp timestamp;

	/*-----------------------------------------------*/
	/*-表示用										-*/
	/*-----------------------------------------------*/
	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * 表示用店舗名
	 */
	private String ofNameDisp;

	/*-----------------------------------------------*/
	/*-メソッド										-*/
	/*-----------------------------------------------*/
	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){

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
	 * @return possibleCount
	 */
	@Column("possible_count")
	public Integer getPossibleCount() {
		return possibleCount;
	}

	/**
	 * @param possibleCount 設定する possibleCount
	 */
	public void setPossibleCount(Integer possibleCount) {
		this.possibleCount = possibleCount;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate 設定する updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}
	/**
	 * @return officeName
	 */
	public String getOfName() {
		return ofName;
	}
	/**
	 * @param officeName 設定する officeName
	 */
	public void setOfName(String officeName) {
		this.ofName = officeName;
	}
	/**
	 * @return officeNameDisp
	 */
	public String getOfNameDisp() {
		return ofNameDisp;
	}
	/**
	 * @param officeNameDisp 設定する officeNameDisp
	 */
	public void setOfNameDisp(String officeNameDisp) {
		this.ofNameDisp = officeNameDisp;
	}
}
