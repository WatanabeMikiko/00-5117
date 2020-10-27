/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 注文リストDTO
 * @author shirokawa
 */
@Bean(table="order_list")
public class OrderListDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4935328063716408765L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 注文リストNo
	 */
	private Integer orderListNo;
	/**
	 * 作業者名（regUserより求めえる）
	 */
	private String tantouName;
	/**
	 * 承認ユーザ
	 */
	private String	authUser;
	private String	authUserName;
	/**
	 * 承認日付
	 */
	private Timestamp authDate;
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
	 * 依頼ユーザ
	 */
	private String reqUser;
	/**
	 * 依頼日付
	 */
	private Timestamp reqDate;

	//表示項目等
	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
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
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return orderListNo
	 */
	@Column("order_list_no")
	public Integer getOrderListNo() {
		return orderListNo;
	}

	/**
	 * @param orderListNo セットする orderListNo
	 */
	public void setOrderListNo(Integer orderListNo) {
		this.orderListNo = orderListNo;
	}

	/**
	 * @return authUser
	 */
	@Column("auth_user")
	public String getAuthUser() {
		return authUser;
	}

	/**
	 * @param authUser セットする authUser
	 */
	public void setAuthUser(String authUser) {
		this.authUser = authUser;
	}

	/**
	 * @return authUserName
	 */
	public String getAuthUserName() {
		return authUserName;
	}

	/**
	 * @param authUserName セットする authUserName
	 */
	public void setAuthUserName(String authUserName) {
		this.authUserName = authUserName;
	}

	/**
	 * @return tantouName
	 */
	public String getTantouName() {
		return tantouName;
	}

	/**
	 * @param tantouName セットする tantouName
	 */
	public void setTantouName(String tantouName) {
		this.tantouName = tantouName;
	}

	/**
	 * @return authDate
	 */
	@Column("auth_date")
	public Timestamp getAuthDate() {
		return authDate;
	}

	/**
	 * @param authDate セットする authDate
	 */
	public void setAuthDate(Timestamp authDate) {
		this.authDate = authDate;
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
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}

	/**
	 * @param delflg セットする delflg
	 */
	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 * @return reqUser
	 */
	@Column("req_user")
	public String getReqUser() {
		return reqUser;
	}

	/**
	 * @param reqUser セットする reqUser
	 */
	public void setReqUser(String reqUser) {
		this.reqUser = reqUser;
	}

	/**
	 * @return reqDate
	 */
	@Column("req_date")
	public Timestamp getReqDate() {
		return reqDate;
	}

	/**
	 * @param reqDate セットする reqDate
	 */
	public void setReqDate(Timestamp reqDate) {
		this.reqDate = reqDate;
	}

}
