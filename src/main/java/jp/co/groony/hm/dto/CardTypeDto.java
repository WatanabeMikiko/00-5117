/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="card_type")
public class CardTypeDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -1371388137250319553L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer cardTypeCd;
	/**
	 *
	 */
	private String cardName;
	/**
	 *
	 */
	private String cardKbn;
	/**
	 *
	 */
	private String regUser;
	/**
	 *
	 */
	private Timestamp regDate;
	/**
	 *
	 */
	private String updUser;
	/**
	 *
	 */
	private Timestamp timestamp;
	/**
	 *
	 */
	private Integer dispOrder;
	/**
	 *
	 */
	// 20140617 ADD T.Ohuchi
	private String cardBrand;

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
	 * @return cardTypeCd
	 */
	@Column("card_type_cd")
	public Integer getCardTypeCd() {
		return cardTypeCd;
	}

	/**
	 * @param cardTypeCd セットする cardTypeCd
	 */
	public void setCardTypeCd(Integer cardTypeCd) {
		this.cardTypeCd = cardTypeCd;
	}

	/**
	 * @return cardName
	 */
	@Column("card_name")
	public String getCardName() {
		return cardName;
	}

	/**
	 * @param cardName セットする cardName
	 */
	public void setCardName(String cardName) {
		this.cardName = cardName;
	}

	/**
	 * @return cardKbn
	 */
	@Column("card_kbn")
	public String getCardKbn() {
		return cardKbn;
	}

	/**
	 * @param cardKbn セットする cardKbn
	 */
	public void setCardKbn(String cardKbn) {
		this.cardKbn = cardKbn;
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
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return dispOrder
	 */
	@Column("disp_order")
	public Integer getDispOrder() {
		return dispOrder;
	}

	/**
	 * @param dispOrder セットする dispOrder
	 */
	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

	// 20140617 ADD T.Ohuchi
	/**
	 * @return cardBrand
	 */
	@Column("card_brand")
	public String getCardBrand() {
		return cardBrand;
	}

	/**
	 * @param cardBrand セットする cardBrand
	 */
	public void setCardBrand(String cardBrand) {
		this.cardBrand = cardBrand;
	}


}
