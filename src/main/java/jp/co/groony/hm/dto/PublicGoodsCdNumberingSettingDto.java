package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 公開商品コード発番設定DTO
 * @author shirokawa
 */
@Bean(table="public_goods_cd_numbering_setting")
public class PublicGoodsCdNumberingSettingDto implements Serializable{
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 6312590831828991189L;
	
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 順番
	 */
	private Integer pgnsOrder;
	/**
	 * 部品コード
	 */
	private Integer pgnsPartsCd;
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
	 * @return pgnsOrder
	 */
	@Column("pgns_order")
	public Integer getPgnsOrder() {
		return pgnsOrder;
	}

	/**
	 * @param pgnsOrder セットする pgnsOrder
	 */
	public void setPgnsOrder(Integer pgnsOrder) {
		this.pgnsOrder = pgnsOrder;
	}

	/**
	 * @return pgnsPartsCd
	 */
	@Column("pgns_parts_cd")
	public Integer getPgnsPartsCd() {
		return pgnsPartsCd;
	}

	/**
	 * @param pgnsPartsCd セットする pgnsPartsCd
	 */
	public void setPgnsPartsCd(Integer pgnsPartsCd) {
		this.pgnsPartsCd = pgnsPartsCd;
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
