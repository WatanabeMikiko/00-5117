/**
 *
 */
package jp.co.groony.hm.dto;
import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;

/**
 * @author shimajiri
 *
 */
@Bean(table="fl_cost_base")
public class FlCostDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = 3520981947474501054L;

	/**
	 *
	 */
	private Integer materialCost;

	/**
	 *
	 */
	private Integer personnelExpenses;

	/**
	 * @return materialCost
	 */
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
	public Integer getPersonnelExpenses() {
		return personnelExpenses;
	}

	/**
	 * @param personnelExpenses 設定する personnelExpenses
	 */
	public void setPersonnelExpenses(Integer personnelExpenses) {
		this.personnelExpenses = personnelExpenses;
	}


}
