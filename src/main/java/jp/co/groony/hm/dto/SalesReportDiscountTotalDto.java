/**
 * 店舗、担当ごと割引帳票
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;

/**
 * 店舗、担当ごと割引帳票 特定名目割引(合計割引) Dto
 *
 * @author abe
 */
public class SalesReportDiscountTotalDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7197026204415738592L;

	/**
	 * 特別割引名目ID
	 */
	private Integer	specialDiscountId;

	/**
	 * 特別割引名目
	 */
	private String	specialDiscountName;

	/**
	 * 合計割引
	 */
	private Long	spDiscount;

	/**
	 * 売上営業日
	 */
	private Date	salOpenDate;

	/**
	 * 特別割引名目ID
	 */
	public void setSpecialDiscountId(Integer specialDiscountId) {
		this.specialDiscountId = specialDiscountId;
	}
	public Integer getSpecialDiscountId() {
		return specialDiscountId;
	}

	/**
	 * 特別割引名目
	 */
	public void setSpecialDiscountName(String specialDiscountName) {
		this.specialDiscountName = specialDiscountName;
	}
	public String getSpecialDiscountName() {
		return specialDiscountName;
	}

	/**
	 * 技術割引
	 */
	public void setSpDiscount(Long sp_discount) {
		this.spDiscount = sp_discount;
	}
	public Long getSpDiscount() {
		return spDiscount;
	}
	/**
	 * @return salOpenDate
	 */
	public Date getSalOpenDate() {
		return salOpenDate;
	}
	/**
	 * @param salOpenDate セットする salOpenDate
	 */
	public void setSalOpenDate(Date salOpenDate) {
		this.salOpenDate = salOpenDate;
	}

}

