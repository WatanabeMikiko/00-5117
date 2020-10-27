package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別クレジット・電子マネー売上集計DTO
 */
@Bean(table="sales_card_type_daily_summary")
public class SalesCardTypeDailySummaryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4840799223801090506L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 営業日
	 */
	private String openDate;
	/**
	 * カード種類コード
	 */
	private String cardTypeCd;
	/**
	 * カード名
	 */
	private String usedCardName;
	/**
	 * 利用件数
	 */
	private Long usedCardCount;
	/**
	 * 利用額
	 */
	private Long usedCardPrice;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日時
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日時
	 */
	private Timestamp timestamp;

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
	 * @return openDate
	 */
	@Column("open_date")
	public String getOpenDate() {
		return openDate;
	}

	/**
	 * @param openDate セットする openDate
	 */
	public void setOpenDate(String openDate) {
		this.openDate = openDate;
	}

	/**
	 * @return cardTypeCd
	 */
	@Column("card_type_cd")
	public String getCardTypeCd() {
		return cardTypeCd;
	}

	/**
	 * @param cardTypeCd セットする cardTypeCd
	 */
	public void setCardTypeCd(String cardTypeCd) {
		this.cardTypeCd = cardTypeCd;
	}

	/**
	 * @return usedCardName
	 */
	@Column("used_card_name")
	public String getUsedCardName() {
		return usedCardName;
	}

	/**
	 * @param usedCardName セットする usedCardName
	 */
	public void setUsedCardName(String usedCardName) {
		this.usedCardName = usedCardName;
	}

	/**
	 * @return usedCardCount
	 */
	@Column("used_card_count")
	public Long getUsedCardCount() {
		return usedCardCount;
	}

	/**
	 * @param usedCardCount セットする usedCardCount
	 */
	public void setUsedCardCount(Long usedCardCount) {
		this.usedCardCount = usedCardCount;
	}

	/**
	 * @return usedCardPrice
	 */
	@Column("used_card_price")
	public Long getUsedCardPrice() {
		return usedCardPrice;
	}

	/**
	 * @param usedCardPrice セットする usedCardPrice
	 */
	public void setUsedCardPrice(Long usedCardPrice) {
		this.usedCardPrice = usedCardPrice;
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

}
