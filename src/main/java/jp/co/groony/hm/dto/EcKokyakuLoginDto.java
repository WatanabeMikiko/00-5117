/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.framework.container.annotation.tiger.Component;
import org.seasar.framework.container.annotation.tiger.InstanceType;

/**
 * @author Administrator
 *
 */
@Bean(table="kokyaku")
@Component(instance = InstanceType.SESSION)
public class EcKokyakuLoginDto extends KokyakuDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -5187193930496796684L;
	/**
	 * ECサイトオフィスコード
	 */
	private Integer officeCd;

	/**
	 * 注文番号
	 */
	private BigDecimal orderNo;

	/**
	 * @return officeCd
	 */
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
	 * @return orderNo
	 */
	public BigDecimal getOrderNo() {
		return orderNo;
	}

	/**
	 * @param orderNo セットする orderNo
	 */
	public void setOrderNo(BigDecimal orderNo) {
		this.orderNo = orderNo;
	}

}
