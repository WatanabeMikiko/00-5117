package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="hire_purchase_import_details_credit")
public class HirePurchaseImportDetailsCreditDto implements Serializable {
	/** 会社コード */
	private Integer companyCd;
	/** 店舗コード */
	private Integer officeCd;
	/** 売掛インポートNO */
	private Integer hirePurchaseImportNo;
	/** 売掛金支払回 */
	private Integer hpRoundNo;
	/** カード種類コード */
	private Integer cardTypeCd;
	/** カード名 */
	private String cardName;
	/** ブランド クレジット決済 */
	private String cardBrand;
	/** 決済利用区分 */
	private String cardSettlementKbn;
	/** 預かり金 */
	private Integer deposit;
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
	 * 売掛インポートNOを取得する
	 * @return hirePurchaseImportNo
	 */
	@Column("hire_purchase_import_no")
	public Integer getHirePurchaseImportNo() {
		return hirePurchaseImportNo;
	}
	/**
	 * 売掛インポートNOを設定する
	 * @param hirePurchaseImportNo セットする hirePurchaseImportNo
	 */
	public void setHirePurchaseImportNo(Integer hirePurchaseImportNo) {
		this.hirePurchaseImportNo = hirePurchaseImportNo;
	}
	/**
	 * 売掛金支払回を取得する
	 * @return hpRoundNo
	 */
	@Column("hp_round_no")
	public Integer getHpRoundNo() {
		return hpRoundNo;
	}
	/**
	 * 売掛金支払回を設定する
	 * @param hpRoundNo セットする hpRoundNo
	 */
	public void setHpRoundNo(Integer hpRoundNo) {
		this.hpRoundNo = hpRoundNo;
	}
	/**
	 * カード種類コードを取得する
	 * @return cardTypeCd
	 */
	@Column("card_type_cd")
	public Integer getCardTypeCd() {
		return cardTypeCd;
	}
	/**
	 * カード種類コードを設定する
	 * @param cardTypeCd セットする cardTypeCd
	 */
	public void setCardTypeCd(Integer cardTypeCd) {
		this.cardTypeCd = cardTypeCd;
	}
	/**
	 * カード名を取得する
	 * @return cardName
	 */
	@Column("card_name")
	public String getCardName() {
		return cardName;
	}
	/**
	 * カード名を設定する
	 * @param cardName セットする cardName
	 */
	public void setCardName(String cardName) {
		this.cardName = cardName;
	}
	/**
	 * ブランド クレジット決済を取得する
	 * @return cardBrand
	 */
	@Column("card_brand")
	public String getCardBrand() {
		return cardBrand;
	}
	/**
	 * ブランド クレジット決済を設定する
	 * @param cardBrand セットする cardBrand
	 */
	public void setCardBrand(String cardBrand) {
		this.cardBrand = cardBrand;
	}
	/**
	 * 決済利用区分を取得する
	 * @return cardSettlementKbn
	 */
	@Column("card_settlement_kbn")
	public String getCardSettlementKbn() {
		return cardSettlementKbn;
	}
	/**
	 * 決済利用区分を設定する
	 * @param cardSettlementKbn セットする cardSettlementKbn
	 */
	public void setCardSettlementKbn(String cardSettlementKbn) {
		this.cardSettlementKbn = cardSettlementKbn;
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
