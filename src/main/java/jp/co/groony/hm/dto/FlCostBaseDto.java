/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author shimajiri
 *
 */
@Bean(table="fl_cost_base")
public class FlCostBaseDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 1172948588894726098L;

	/**
	 *
	 */
	private Integer itemCd;

	/**
	 *
	 */
	private Integer materialCost;

	/**
	 *
	 */
	private Integer personnelExpenses;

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
	private Timestamp updDate;

	/**
	 * @return itemCd
	 */
	@Column("item_cd")
	public Integer getItemCd() {
		return itemCd;
	}

	/**
	 * @param itemCd 設定する itemCd
	 */
	public void setItemCd(Integer itemCd) {
		this.itemCd = itemCd;
	}

	/**
	 * @return materialCost
	 */
	@Column("material_cost")
	public Integer getMaterialCost() {
		return materialCost;
	}

	/**
	 * @param materialCost 設定する materialCost
	 */
	public void setMaterialCost(Integer materialCost) {
		this.materialCost = materialCost;
	}

	/**
	 * @return personnelExpenses
	 */
	@Column("personnel_expenses")
	public Integer getPersonnelExpenses() {
		return personnelExpenses;
	}

	/**
	 * @param personnelExpenses 設定する personnelExpenses
	 */
	public void setPersonnelExpenses(Integer personnelExpenses) {
		this.personnelExpenses = personnelExpenses;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate 設定する updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

}
