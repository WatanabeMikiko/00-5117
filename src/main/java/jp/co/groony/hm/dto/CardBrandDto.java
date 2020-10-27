/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * @author T.Ohuchi
 *
 */
public class CardBrandDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 450242965119267013L;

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
	// 20140617 ADD T.Ohuchi
	private String cardBrand;

	/**
	 *
	 */
	private String cardBrandForIns;

	/**
	 * @return companyCd
	 */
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
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	// 20140617 ADD T.Ohuchi
	/**
	 * @return cardBrand
	 */
	public String getCardBrand() {
		return cardBrand;
	}


	/**
	 * @param cardBrand セットする cardBrand
	 */
	public void setCardBrand(String cardBrand) {

		this.cardBrand = cardBrand;

	}


	/**
	 * @return cardBrandForIns
	 */
	public String getCardBrandForIns() {
		return cardBrandForIns;
	}

	/**
	 * @param cardBrandForIns セットする cardBrandForIns
	 */
	public void setCardBrandForIns(String cardBrandForIns) {
		this.cardBrandForIns = cardBrandForIns;
	}


}
