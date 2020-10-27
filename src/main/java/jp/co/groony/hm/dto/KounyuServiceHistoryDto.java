/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 購入サービス履歴テーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="kounyu_service_history")
public class KounyuServiceHistoryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -707607115672520560L;

	/**
	 * 契約報告コード
	 */
	private Integer khCd;

	/**
	 * サービスコード
	 */
	private String serviceCd;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * サービスグループコード
	 */
	private String srvGrpCd;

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
	 * 処理済日付
	 */
	private Timestamp kshSyoriDate;

	/**
	 * @return khCd
	 */
	@Column("kh_cd")
	public Integer getKhCd() {
		return khCd;
	}

	/**
	 * @param khCd 設定する khCd
	 */
	public void setKhCd(Integer khCd) {
		this.khCd = khCd;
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
	 * @return srvGrpCd
	 */
	@Column("srv_grp_cd")
	public String getSrvGrpCd() {
		return srvGrpCd;
	}

	/**
	 * @param srvGrpCd 設定する srvGrpCd
	 */
	public void setSrvGrpCd(String srvGrpCd) {
		this.srvGrpCd = srvGrpCd;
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

	/**
	 * @return kshSyoriDate
	 */
	public Timestamp getKshSyoriDate() {
		return kshSyoriDate;
	}

	/**
	 * @param kshSyoriDate 設定する kshSyoriDate
	 */
	public void setKshSyoriDate(Timestamp kshSyoriDate) {
		this.kshSyoriDate = kshSyoriDate;
	}
}
