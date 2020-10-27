/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 新工程詳細金額分配率DTO
 * @author kakuta
 *
 */
@Bean(table="process_details_money_division_new")
public class ProcessDetailsMoneyDivisionNewDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8883868212179290144L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 商品ID(オフィスコード+"-"+端末ID+"-"+シリアル)
	 */
	private String goodsId;
	/**
	 * 工程ID
	 */
	private Integer processId;
	/**
	 * 金額分配率
	 */
	private Integer moneyDivisionNew;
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

	/*----------------------------------------------*/
	/* 表示項目等									*/
	/*----------------------------------------------*/

	/**
	 * 表示順序
	 */
	private Integer pdDispOrder;
	/**
	 * 工程名称
	 */
	private String processName;
	/**
	 * 金額分配率区分
	 */
	private Integer moneyDivisionKbn;
	/**
	 * 旧金額分配率
	 */
	private Integer moneyDivisionOld;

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
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId セットする goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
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
	 * @return moneyDivisionNew
	 */
	@Column("money_division_new")
	public Integer getMoneyDivisionNew() {
		return moneyDivisionNew;
	}

	/**
	 * @param moneyDivisionNew セットする moneyDivisionNew
	 */
	public void setMoneyDivisionNew(Integer moneyDivisionNew) {
		this.moneyDivisionNew = moneyDivisionNew;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @param pdDispOrder セットする pdDispOrder
	 */
	public void setPdDispOrder(Integer pdDispOrder) {
		this.pdDispOrder = pdDispOrder;
	}

	/**
	 * @return pdDispOrder
	 */
	public Integer getPdDispOrder() {
		return pdDispOrder;
	}

	/**
	 * @param processName セットする processName
	 */
	public void setProcessName(String processName) {
		this.processName = processName;
	}

	/**
	 * @return processName
	 */
	public String getProcessName() {
		return processName;
	}

	/**
	 * @param moneyDivisionKbn セットする moneyDivisionKbn
	 */
	public void setMoneyDivisionKbn(Integer moneyDivisionKbn) {
		this.moneyDivisionKbn = moneyDivisionKbn;
	}

	/**
	 * @return moneyDivisionKbn
	 */
	public Integer getMoneyDivisionKbn() {
		return moneyDivisionKbn;
	}

	/**
	 * @param moneyDivisionOld セットする moneyDivisionOld
	 */
	public void setMoneyDivisionOld(Integer moneyDivisionOld) {
		this.moneyDivisionOld = moneyDivisionOld;
	}

	/**
	 * @return moneyDivisionOld
	 */
	public Integer getMoneyDivisionOld() {
		return moneyDivisionOld;
	}

}
