package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ステップメール LiveMembersお知らせのカテゴリー DTO
 * @author shirokawa
 */
@Bean(table="step_oshirase_category")
public class StepOshiraseCategoryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8144839562931204772L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * ステップメール番号
	 */
	private Integer stmgNo;
	/**
	 * カテゴリーコード
	 */
	private Integer reservationOshiraseCategoryCd;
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
	private Timestamp timestamp;

	//DB以外
	/**
	 * カテゴリ名
	 */
	private String rocCategoryName;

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
	 * @return stmgNo
	 */
	@Column("stmg_no")
	public Integer getStmgNo() {
		return stmgNo;
	}

	/**
	 * @param stmgNo セットする stmgNo
	 */
	public void setStmgNo(Integer stmgNo) {
		this.stmgNo = stmgNo;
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
	public void setReservationOshiraseCategoryCd(Integer reservationOshiraseCategoryCd) {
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

}
