/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ステップメール特定商品の優先順位
 *
 * @author h.ikemoto
 *
 */
@Bean(table="step_mail_goods_rank")
public class StepMailGoodsRankDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 7658349633152475410L;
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
	private Integer stgrRankNo;
	/**
	 *
	 */
	private String stgrGoodsId;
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

	//以下、DB以外の項目

	/**
	 * 商品名
	 */
	private String gdsGoodsName;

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
	 * @return stgrRankNo
	 */
	@Column("stgr_rank_no")
	public Integer getStgrRankNo() {
		return stgrRankNo;
	}

	/**
	 * @param stgrRankNo セットする stgrRankNo
	 */
	public void setStgrRankNo(Integer stgrRankNo) {
		this.stgrRankNo = stgrRankNo;
	}

	/**
	 * @return stgrGoodsId
	 */
	@Column("stgr_goods_id")
	public String getStgrGoodsId() {
		return stgrGoodsId;
	}

	/**
	 * @param stgrGoodsId セットする stgrGoodsId
	 */
	public void setStgrGoodsId(String stgrGoodsId) {
		this.stgrGoodsId = stgrGoodsId;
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
	 * @return gdsGoodsName
	 */
	public String getGdsGoodsName() {
		return gdsGoodsName;
	}

	/**
	 * @param gdsGoodsName セットする gdsGoodsName
	 */
	public void setGdsGoodsName(String gdsGoodsName) {
		this.gdsGoodsName = gdsGoodsName;
	}

}
