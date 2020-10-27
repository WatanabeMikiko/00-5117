package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="rank_up_patient_registration_card_goods")
public class RankUpPatientRegistrationCardGoodsDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5618982880402075891L;

	/**
	 * companyCd
	 */
	private Integer companyCd;
	/**
	 * ruprcNo
	 */
	private Integer ruprcNo;
	/**
	 * goodsId
	 */
	private String goodsId;
	/**
	 * regUser
	 */
	private String regUser;
	/**
	 * regDate
	 */
	private Timestamp regDate;
	/**
	 * updUser
	 */
	private String updUser;
	/**
	 * updDate
	 */
	private Timestamp updDate;

	/**
	 * companyCd
	 * @return
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 *
	 * @param companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * ruprcNo
	 * @return
	 */
	@Column("ruprc_no")
	public Integer getRuprcNo() {
		return ruprcNo;
	}

	/**
	 *
	 * @param ruprcNo
	 */
	public void setRuprcNo(Integer ruprcNo) {
		this.ruprcNo = ruprcNo;
	}

	/**
	 * goodsId
	 * @return
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 *
	 * @param goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * regUser
	 * @return
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 *
	 * @param regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * regDate
	 * @return
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 *
	 * @param regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * updUser
	 * @return
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 *
	 * @param updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * updDate
	 * @return
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 *
	 * @param updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

}
