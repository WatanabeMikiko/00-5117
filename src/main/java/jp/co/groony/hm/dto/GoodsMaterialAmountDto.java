/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author fukuie
 *
 */
@Bean(table="goods_material_amount")
public class GoodsMaterialAmountDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = -8389418711134157914L;

	/**
	 *
	 */
	private Integer companyCd;

	/**
	 *
	 */
	private String goodsId;

	/**
	 *
	 */
	private int materialCd;

	/**
	 *
	 */
	private int officeCd;

	/**
	 *
	 */
	private Integer materialAmount;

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
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId 設定する goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * @return materialCd
	 */
	@Column("material_cd")
	public int getMaterialCd() {
		return materialCd;
	}

	/**
	 * @param materialCd 設定する materialCd
	 */
	public void setMaterialCd(int materialCd) {
		this.materialCd = materialCd;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public int getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd 設定する officeCd
	 */
	public void setOfficeCd(int officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return materialAmount
	 */
	@Column("material_amount")
	public Integer getMaterialAmount() {
		return materialAmount;
	}

	/**
	 * @param materialAmount 設定する materialAmount
	 */
	public void setMaterialAmount(Integer materialAmount) {
		this.materialAmount = materialAmount;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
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
	 * @param regDate 設定する regDate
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
	 * @param updUser 設定する updUser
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
	 * @param updDate 設定する updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
