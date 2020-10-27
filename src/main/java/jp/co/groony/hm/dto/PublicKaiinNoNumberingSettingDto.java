package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 公開会員番号発番設定DTO
 * @author shirokawa
 */
@Bean(table="public_kaiin_no_numbering_setting")
public class PublicKaiinNoNumberingSettingDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5797586163186697004L;
	
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 順番
	 */
	private Integer pknsOrder;
	/**
	 * 部品コード
	 */
	private Integer pknsPartsCd;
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
	 * @return pknsOrder
	 */
	@Column("pkns_order")
	public Integer getPknsOrder() {
		return pknsOrder;
	}

	/**
	 * @param pknsOrder セットする pknsOrder
	 */
	public void setPknsOrder(Integer pknsOrder) {
		this.pknsOrder = pknsOrder;
	}

	/**
	 * @return pknsPartsCd
	 */
	@Column("pkns_parts_cd")
	public Integer getPknsPartsCd() {
		return pknsPartsCd;
	}

	/**
	 * @param pknsPartsCd セットする pknsPartsCd
	 */
	public void setPknsPartsCd(Integer pknsPartsCd) {
		this.pknsPartsCd = pknsPartsCd;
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
