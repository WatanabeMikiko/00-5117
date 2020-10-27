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
@Bean(table="reservation_oshirase_category")
public class ReservationOshiraseCategoryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2000196908184863620L;

	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer reservationOshiraseId;
	/**
	 *
	 */
	private Integer reservationOshiraseCategoryCd;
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

//DB以外

	/**
	 * カテゴリ名
	 */
	private String rocCategoryName;

	/**
	 * カテゴリごとのお知らせ件数
	 */
	private int oshiraseCnt;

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
	 * @return reservationOshiraseId
	 */
	@Column("reservation_oshirase_id")
	public Integer getReservationOshiraseId() {
		return reservationOshiraseId;
	}

	/**
	 * @param reservationOshiraseId セットする reservationOshiraseId
	 */
	public void setReservationOshiraseId(Integer reservationOshiraseId) {
		this.reservationOshiraseId = reservationOshiraseId;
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

	/**
	 * @return rocCategoryName
	 */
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
	 * @return oshiraseCnt
	 */
	public int getOshiraseCnt() {
		return oshiraseCnt;
	}

	/**
	 * @param oshiraseCnt セットする oshiraseCnt
	 */
	public void setOshiraseCnt(int oshiraseCnt) {
		this.oshiraseCnt = oshiraseCnt;
	}

}
