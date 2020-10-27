/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/dto/PCouponTicketHistoryDto.java,v 1.1 2010/09/02 05:47:53 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/09/02 05:47:53 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 発行クーポン券利用履歴DTO
 * 
 * @author kakuta
 */
@Bean(table="p_coupon_ticket_history")
public class PCouponTicketHistoryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3592066710133848883L;

	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/
	
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * オフィスコード
	 */
	private Integer officeCd;

	/**
	 * 端末ID
	 */
	private String termId;

	/**
	 * 発行クーポン番号
	 */
	private Integer pctPrintCouponNo;

	/**
	 * 発行クーポン履歴番号
	 */
	private Integer pctPrintCouponHistoryNo;

	/**
	 *  同期No
	 */
	private String pctUseKbn;

	/**
	 * 利用売上No
	 */
	private Integer pctUseSalesNo;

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
	 * 同期No
	 */
	private Integer syncNo;

	/**
	 * 利用オフィスコード
	 */
	private Integer pctUseOfficeCd;

	/**
	 * 利用端末ID
	 */
	private String pctUseTermId;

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
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId 設定する termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return pctPrintCouponNo
	 */
	@Column("pct_print_coupon_no")
	public Integer getPctPrintCouponNo() {
		return pctPrintCouponNo;
	}

	/**
	 * @param pctPrintCouponNo 設定する pctPrintCouponNo
	 */
	public void setPctPrintCouponNo(Integer pctPrintCouponNo) {
		this.pctPrintCouponNo = pctPrintCouponNo;
	}

	/**
	 * @return pctPrintCouponHistoryNo
	 */
	@Column("pct_print_coupon_history_no")
	public Integer getPctPrintCouponHistoryNo() {
		return pctPrintCouponHistoryNo;
	}

	/**
	 * @param pctPrintCouponHistoryNo 設定する pctPrintCouponHistoryNo
	 */
	public void setPctPrintCouponHistoryNo(Integer pctPrintCouponHistoryNo) {
		this.pctPrintCouponHistoryNo = pctPrintCouponHistoryNo;
	}

	/**
	 * @return pctUseKbn
	 */
	@Column("pct_use_kbn")
	public String getPctUseKbn() {
		return pctUseKbn;
	}

	/**
	 * @param pctUseKbn 設定する pctUseKbn
	 */
	public void setPctUseKbn(String pctUseKbn) {
		this.pctUseKbn = pctUseKbn;
	}

	/**
	 * @return pctUseSalesNo
	 */
	@Column("pct_use_sales_no")
	public Integer getPctUseSalesNo() {
		return pctUseSalesNo;
	}

	/**
	 * @param pctUseSalesNo 設定する pctUseSalesNo
	 */
	public void setPctUseSalesNo(Integer pctUseSalesNo) {
		this.pctUseSalesNo = pctUseSalesNo;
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
	 * @return syncNo
	 */
	@Column("sync_no")
	public Integer getSyncNo() {
		return syncNo;
	}

	/**
	 * @param syncNo 設定する syncNo
	 */
	public void setSyncNo(Integer syncNo) {
		this.syncNo = syncNo;
	}

	/**
	 * @return pctUseOfficeCd
	 */
	@Column("pct_use_office_cd")
	public Integer getPctUseOfficeCd() {
		return pctUseOfficeCd;
	}

	/**
	 * @param pctUseOfficeCd 設定する pctUseOfficeCd
	 */
	public void setPctUseOfficeCd(Integer pctUseOfficeCd) {
		this.pctUseOfficeCd = pctUseOfficeCd;
	}

	/**
	 * @return pctUseTermId
	 */
	@Column("pct_use_term_id")
	public String getPctUseTermId() {
		return pctUseTermId;
	}

	/**
	 * @param pctUseTermId 設定する pctUseTermId
	 */
	public void setPctUseTermId(String pctUseTermId) {
		this.pctUseTermId = pctUseTermId;
	}

}
