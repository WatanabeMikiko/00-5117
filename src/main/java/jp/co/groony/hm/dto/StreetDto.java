package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 街角DTO
 * @author t.kitagawa
 *
 */
@Bean(table = "street")
public class StreetDto implements Serializable, Comparable<StreetDto> {
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3830681032619933497L;

	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 街角ID
	 */
	private Integer streetId;
	/**
	 * 街角名
	 */
	private String streetMei;
	/**
	 * 街角名（カナ）
	 */
	private String streetKana;
	/**
	 * 街角名（英字）
	 */
	private String streetName;
	/**
	 * 表示順序
	 */
	private Integer dspOrder;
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
	private Timestamp updDate;


	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 *companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return streetId
	 */
	@Column("street_id")
	public Integer getStreetId() {
		return streetId;
	}

	/**
	 * @param streetId セットする streetId
	 */
	public void setStreetId(Integer streetId) {
		this.streetId = streetId;
	}

	/**
	 * @return streetMei
	 */
	@Column("street_mei")
	public String getStreetMei() {
		return streetMei;
	}

	/**
	 * @param streetMei セットする streetMei
	 */
	public void setStreetMei(String streetMei) {
		this.streetMei = streetMei;
	}

	/**
	 * @return streetKana
	 */
	@Column("street_kana")
	public String getStreetKana() {
		return streetKana;
	}

	/**
	 * @param streetKana セットする streetKana
	 */
	public void setStreetKana(String streetKana) {
		this.streetKana = streetKana;
	}

	/**
	 * @return streetName
	 */
	@Column("street_name")
	public String getStreetName() {
		return streetName;
	}

	/**
	 * @param streetName セットする streetName
	 */
	public void setStreetName(String streetName) {
		this.streetName = streetName;
	}

	/**
	 * @return dspOrder
	 */
	public Integer getDspOrder() {
		return dspOrder;
	}

	/**
	 * @param dspOrder セットする dspOrder
	 */
	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUserセットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDateセットする regDate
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
	 * @param updUserセットする updUser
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
	 * @param updDateセットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	public int compareTo(StreetDto o) {
		if (this.getDspOrder().equals(o.getDspOrder())) return this.getStreetId().compareTo(o.getStreetId());
		return this.getDspOrder().compareTo(o.getDspOrder());
	}
}
