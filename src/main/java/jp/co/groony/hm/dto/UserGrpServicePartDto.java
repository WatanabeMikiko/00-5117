/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 販促ユーザグループサービス権限TBL DTO
 * @author Administrator
 *
 */
@Bean(table="user_grp_service_part")
public class UserGrpServicePartDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6943729138287551990L;

	/**
	 * 販促ユーザグループコード
	 */
	private Integer haUserGrpCd;

	/**
	 * サービスコード
	 */
	private String serviceCd;

	/**
	 * 権限コード
	 */
	private String funcCd;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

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
	 * @return haUserGrpCd
	 */
	@Column("ha_user_grp_cd")
	public Integer getHaUserGrpCd() {
		return haUserGrpCd;
	}

	/**
	 * @param haUserGrpCd 設定する haUserGrpCd
	 */
	public void setHaUserGrpCd(Integer haUserGrpCd) {
		this.haUserGrpCd = haUserGrpCd;
	}

	/**
	 * @return serviceCd
	 */
	@Column("service_cd")
	public String getServiceCd() {
		return serviceCd;
	}

	/**
	 * @param serviceCd 設定する serviceCd
	 */
	public void setServiceCd(String serviceCd) {
		this.serviceCd = serviceCd;
	}

	/**
	 * @return funcCd
	 */
	@Column("func_cd")
	public String getFuncCd() {
		return funcCd;
	}

	/**
	 * @param funcCd 設定する funcCd
	 */
	public void setFuncCd(String funcCd) {
		this.funcCd = funcCd;
	}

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
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
