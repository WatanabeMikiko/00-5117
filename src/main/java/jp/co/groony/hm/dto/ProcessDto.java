/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 工程DTO
 *
 * @author kakuta
 */
@Bean(table="process")
public class ProcessDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7814542481137637065L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 工程ID
	 */
	private Integer processId;
	/**
	 * 工程名称
	 */
	private String processName;
	/**
	 * 工程名称カナ
	 */
	private String processNameKana;
	/**
	 * 削除フラグ
	 */
	private Boolean deleteFlg;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日付
	 */
	private Timestamp regDate;
	/**
	 * 登録日付
	 */
	private String updUser;
	/**
	 * 更新日付
	 */
	private Timestamp timestamp;
	/**
	 * 商品関連数
	 */
	private Integer itemNum;
	
	/**
	 * 一括設定フラグ
	 */
	private boolean allTenpoProcessFlg;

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
	 * @return processId
	 */
	@Column("process_id")
	public Integer getProcessId() {
		return processId;
	}

	/**
	 * @param processId セットする processId
	 */
	public void setProcessId(Integer processId) {
		this.processId = processId;
	}

	/**
	 * @return processName
	 */
	@Column("process_name")
	public String getProcessName() {
		return processName;
	}

	/**
	 * @param processName セットする processName
	 */
	public void setProcessName(String processName) {
		this.processName = processName;
	}

	/**
	 * @return processNameKana
	 */
	@Column("process_name_kana")
	public String getProcessNameKana() {
		return processNameKana;
	}

	/**
	 * @param processNameKana セットする processNameKana
	 */
	public void setProcessNameKana(String processNameKana) {
		this.processNameKana = processNameKana;
	}

	/**
	 * @return deleteFlg
	 */
	@Column("delete_flg")
	public Boolean getDeleteFlg() {
		return deleteFlg;
	}

	/**
	 * @param deleteFlg セットする deleteFlg
	 */
	public void setDeleteFlg(Boolean deleteFlg) {
		this.deleteFlg = deleteFlg;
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
	 * @param itemNum セットする itemNum
	 */
	public void setItemNum(Integer itemNum) {
		this.itemNum = itemNum;
	}

	/**
	 * @return itemNum
	 */
	public Integer getItemNum() {
		return itemNum;
	}

	/**
	 * @return allTenpoProcessFlg
	 */
	public boolean isAllTenpoProcessFlg() {
		return allTenpoProcessFlg;
	}

	/**
	 * @param allTenpoProcessFlg セットする allTenpoProcessFlg
	 */
	public void setAllTenpoProcessFlg(boolean allTenpoProcessFlg) {
		this.allTenpoProcessFlg = allTenpoProcessFlg;
	}

}
