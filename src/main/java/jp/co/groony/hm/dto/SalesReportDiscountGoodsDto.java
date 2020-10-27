/**
 * 店舗、担当ごと割引帳票
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;

/**
 * 店舗、担当ごと割引帳票 特定名目割引(商品割引) Dto
 *
 * @author abe
 */
public class SalesReportDiscountGoodsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7704705963537481362L;

	/**
	 * 特別割引名目ID
	 */
	private Integer	specialDiscountId;

	/**
	 * 特別割引名目
	 */
	private String	specialDiscountName;

	/**
	 * 技術割引
	 */
	private Long	spDiscountTech;

	/**
	 * 店販割引
	 */
	private Long	spDiscountSell;

	/**
	 * チケット割引
	 */
	private Long	spDiscountTicket;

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
	public void setSpDiscountTech(Long spDiscountTech) {
		this.spDiscountTech = spDiscountTech;
	}
	public Long getSpDiscountTech() {
		return spDiscountTech;
	}

	/**
	 * 店販割引
	 */
	public void setSpDiscountSell(Long spDiscountSell) {
		this.spDiscountSell = spDiscountSell;
	}
	public Long getSpDiscountSell() {
		return spDiscountSell;
	}

	/**
	 * チケット割引
	 */
	public void setSpDiscountTicket(Long spDiscountTicket) {
		this.spDiscountTicket = spDiscountTicket;
	}
	public Long getSpDiscountTicket() {
		return spDiscountTicket;
	}

	/**
	 * 売上営業日
	 */
	public Date getSalOpenDate() {
		return salOpenDate;
	}
	public void setSalOpenDate(Date salOpenDate) {
		this.salOpenDate = salOpenDate;
	}

}

