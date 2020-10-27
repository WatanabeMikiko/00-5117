/**
 *
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * LiveMembers お知らせ カテゴリーマスタ
 *
 * @author h.ikemoto
 *
 */
@Bean(table="reservation_oshirase_category_mst")
public class ReservationOshiraseCategoryMstDto {

	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer reservationOshiraseCategoryCd;
	/**
	 *
	 */
	private String rocCategoryName;
	/**
	 *
	 */
	private Integer rocOrder;
	/**
	 *
	 */
	private String rocCategoryKbn;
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
	 * @return reservationOshiraseCategoryCd
	 */
	@Column("reservation_oshirase_category_cd")
	public Integer getReservationOshiraseCategoryCd() {
		return reservationOshiraseCategoryCd;
	}

	/**
	 * @param reservationOshiraseCategoryCd セットする reservationOshiraseCategoryCd
	 */
	public void setReservationOshiraseCategoryCd(
			Integer reservationOshiraseCategoryCd) {
		this.reservationOshiraseCategoryCd = reservationOshiraseCategoryCd;
	}

	/**
	 * @return rocCategoryName
	 */
	@Column("roc_category_name")
	public String getRocCategoryName() {
		return rocCategoryName;
	}

	/**
	 * @param rocCategoryName セットする rocCategoryName
	 */
	public void setRocCategoryName(String rocCategoryName) {
		this.rocCategoryName = rocCategoryName;
	}

	/**
	 * @return rocOrder
	 */
	@Column("roc_order")
	public Integer getRocOrder() {
		return rocOrder;
	}

	/**
	 * @param rocOrder セットする rocOrder
	 */
	public void setRocOrder(Integer rocOrder) {
		this.rocOrder = rocOrder;
	}

	/**
	 * @return rocCategoryKbn
	 */
	@Column("roc_category_kbn")
	public String getRocCategoryKbn() {
		return rocCategoryKbn;
	}

	/**
	 * @param rocCategoryKbn セットする rocCategoryKbn
	 */
	public void setRocCategoryKbn(String rocCategoryKbn) {
		this.rocCategoryKbn = rocCategoryKbn;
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
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
