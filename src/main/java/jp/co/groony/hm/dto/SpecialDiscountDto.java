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
@Bean(table="special_discount")
public class SpecialDiscountDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 4667989228187385102L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 特別割引名目ID
	 */
	private Integer specialDiscountId;
	/**
	 * 特別割引名目
	 */
	private String specialDiscountName;
	/**
	 * 特別割引範囲
	 */
	private String specialDiscountRange;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日付
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日付
	 */
	private Timestamp timestamp;
	/**
	 * 表示順序
	 */
	private Integer dispOrder;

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
	 * @return specialDiscountId
	 */
	@Column("special_discount_id")
	public Integer getSpecialDiscountId() {
		return specialDiscountId;
	}

	/**
	 * @param specialDiscountId セットする specialDiscountId
	 */
	public void setSpecialDiscountId(Integer specialDiscountId) {
		this.specialDiscountId = specialDiscountId;
	}

	/**
	 * @return specialDiscountName
	 */
	@Column("special_discount_name")
	public String getSpecialDiscountName() {
		return specialDiscountName;
	}

	/**
	 * @param specialDiscountName セットする specialDiscountName
	 */
	public void setSpecialDiscountName(String specialDiscountName) {
		this.specialDiscountName = specialDiscountName;
	}

	/**
	 * @return specialDiscountRange
	 */
	@Column("special_discount_range")
	public String getSpecialDiscountRange() {
		return specialDiscountRange;
	}

	/**
	 * @param specialDiscountRange セットする specialDiscountRange
	 */
	public void setSpecialDiscountRange(String specialDiscountRange) {
		this.specialDiscountRange = specialDiscountRange;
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

}
