/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * POSポータルコメントイベントDTO
 * @author shirokawa
 */
@Bean(table="pos_portal_comment_event")
public class PosPortalCommentEventDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2700038617207314403L;
	
	/**
	 * イベント月
	 */
	private Integer ppceMonth;
	/**
	 * イベント名
	 */
	private String ppceName;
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
	private Timestamp updDate;

	/**
	 * @return ppceMonth
	 */
	@Column("ppce_month")
	public Integer getPpceMonth() {
		return ppceMonth;
	}

	/**
	 * @param ppceMonth セットする ppceMonth
	 */
	public void setPpceMonth(Integer ppceMonth) {
		this.ppceMonth = ppceMonth;
	}

	/**
	 * @return ppceName
	 */
	@Column("ppce_name")
	public String getPpceName() {
		return ppceName;
	}

	/**
	 * @param ppceName セットする ppceName
	 */
	public void setPpceName(String ppceName) {
		this.ppceName = ppceName;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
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
	 * @param regDate セットする regDate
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
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

}
