package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="hire_purchase_sales_ticket")
public class HirePurchaseSalesTicketDto implements Serializable {
	/** 会社コード */
	private Integer companyCd;
	/** 店舗コード */
	private Integer officeCd;
	/** 顛末ＩＤ */
	private String termId;
	/** レシート番号 */
	private Integer salesNo;
	/** 商品券種類コード */
	private Integer ticketTypeCd;
	/** 商品券区分 */
	private String ticketKbn;
	/** 商品券名 */
	private String ticketName;
	/** 商品券金額 */
	private Integer ticketPrice;
	/** 預かり金 */
	private Integer deposit;
	/** つり銭 */
	private Integer change;
	/** 登録ユーザ */
	private String regUser;
	/** 登録日時 */
	private Timestamp regDate;
	/** 更新ユーザ */
	private String updUser;
	/** 更新日時 */
	private Timestamp updDate;

	/**
	 * 会社コードを取得する
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}
	/**
	 * 会社コードを設定する
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}
	/**
	 * 店舗コードを取得する
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}
	/**
	 * 店舗コードを設定する
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}
	/**
	 * 端末ＩＤを取得する
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}
	/**
	 * 端末ＩＤを設定する
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}
	/**
	 * レシート番号を取得する
	 * @return salesNo
	 */
	@Column("sales_no")
	public Integer getSalesNo() {
		return salesNo;
	}
	/**
	 * レシート番号を設定する
	 * @param salesNo セットする salesNo
	 */
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}
	/**
	 * 商品券種類コードを取得する
	 * @return ticketTypeCd
	 */
	@Column("ticket_type_cd")
	public Integer getTicketTypeCd() {
		return ticketTypeCd;
	}
	/**
	 * 商品券種類コードを設定する
	 * @param ticketTypeCd セットする ticketTypeCd
	 */
	public void setTicketTypeCd(Integer ticketTypeCd) {
		this.ticketTypeCd = ticketTypeCd;
	}
	/**
	 * 商品券区分を取得する
	 * @return ticketKbn
	 */
	@Column("ticket_kbn")
	public String getTicketKbn() {
		return ticketKbn;
	}
	/**
	 * 商品券区分を設定する
	 * @param ticketKbn セットする ticketKbn
	 */
	public void setTicketKbn(String ticketKbn) {
		this.ticketKbn = ticketKbn;
	}
	/**
	 * 商品券名を取得する
	 * @return ticketName
	 */
	@Column("ticket_name")
	public String getTicketName() {
		return ticketName;
	}
	/**
	 * 商品券名を設定する
	 * @param ticketName セットする ticketName
	 */
	public void setTicketName(String ticketName) {
		this.ticketName = ticketName;
	}
	/**
	 * 商品券金額を取得する
	 * @return ticketPrice
	 */
	@Column("ticket_price")
	public Integer getTicketPrice() {
		return ticketPrice;
	}
	/**
	 * 商品券金額を設定する
	 * @param ticketPrice セットする ticketPrice
	 */
	public void setTicketPrice(Integer ticketPrice) {
		this.ticketPrice = ticketPrice;
	}
	/**
	 * 預かり金を取得する
	 * @return deposit
	 */
	@Column("deposit")
	public Integer getDeposit() {
		return deposit;
	}
	/**
	 * 預かり金を設定する
	 * @param deposit セットする deposit
	 */
	public void setDeposit(Integer deposit) {
		this.deposit = deposit;
	}
	/**
	 * つり銭を取得する
	 * @return change
	 */
	@Column("change")
	public Integer getChange() {
		return change;
	}
	/**
	 * つり銭を設定する
	 * @param change セットする change
	 */
	public void setChange(Integer change) {
		this.change = change;
	}
	/**
	 * 登録ユーザを取得する
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}
	/**
	 * 登録ユーザを設定する
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}
	/**
	 * 登録日時を取得する
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}
	/**
	 * 登録日時を設定する
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}
	/**
	 * 更新ユーザを取得する
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}
	/**
	 * 更新ユーザを設定する
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}
	/**
	 * 更新日時を取得する
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}
	/**
	 * 更新日時を設定する
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}
}
