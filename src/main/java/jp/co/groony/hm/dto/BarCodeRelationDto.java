package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;

@Bean(table="barcode_relation")
public class BarCodeRelationDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4018499509498664781L;

	/**
	 *
	 */
	private Integer companyCd;

	/**
	 *
	 */
	private Integer officeCd;

	/**
	 *
	 */
	private String manufacturerPartNumber;

	/**
	 *
	 */
	private Integer kokyakuCd;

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
	public boolean barCodeValidFlg;

	public Integer getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	public Integer getOfficeCd() {
		return officeCd;
	}

	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	public String getManufacturerPartNumber() {
		return manufacturerPartNumber;
	}

	public void setManufacturerPartNumber(String manufacturerPartNumber) {
		this.manufacturerPartNumber = manufacturerPartNumber;
	}

	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	public String getRegUser() {
		return regUser;
	}

	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	public Timestamp getRegDate() {
		return regDate;
	}

	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	public String getUpdUser() {
		return updUser;
	}

	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

}
