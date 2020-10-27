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
@Bean(table="goods_rank_by_rf_kbn")
public class GoodsRankByRfKbnDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -3968800023896790980L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer officeCd;
	/**
	 *
	 */
	private String grrRfKbn;
	/**
	 *
	 */
	private Integer grrAmount;
	/**
	 *
	 */
	private String grrGoodsId;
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
	 * @return officeCd
	 */
	@Column("office_cd")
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
	 * @return grrRfKbn
	 */
	@Column("grr_rf_kbn")
	public String getGrrRfKbn() {
		return grrRfKbn;
	}

	/**
	 * @param grrRfKbn セットする grrRfKbn
	 */
	public void setGrrRfKbn(String grrRfKbn) {
		this.grrRfKbn = grrRfKbn;
	}

	/**
	 * @return grrAmount
	 */
	@Column("grr_amount")
	public Integer getGrrAmount() {
		return grrAmount;
	}

	/**
	 * @param grrAmount セットする grrAmount
	 */
	public void setGrrAmount(Integer grrAmount) {
		this.grrAmount = grrAmount;
	}

	/**
	 * @return grrGoodsId
	 */
	@Column("grr_goods_id")
	public String getGrrGoodsId() {
		return grrGoodsId;
	}

	/**
	 * @param grrGoodsId セットする grrGoodsId
	 */
	public void setGrrGoodsId(String grrGoodsId) {
		this.grrGoodsId = grrGoodsId;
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
