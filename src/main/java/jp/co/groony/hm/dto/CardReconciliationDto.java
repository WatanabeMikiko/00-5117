/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * クレジットカード消込テーブル
 *
 * @author t.minamikawa
 *
 */
@Bean(table="card_reconciliation")
public class CardReconciliationDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 669244994755245280L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private int companyCd;

	/**
	 * 営業所コード
	 */
	private Integer officeCd;

	/**
	 * 端末ID
	 */
	private String crTermId;

	/**
	 * 消込番号
	 */
	private Integer cardReconciliationNo;

	/**
	 * レシート番号
	 */
	private Integer salesNo;

	/**
	 * カード種別コード
	 */
	private Integer cardTypeCd;

	/**
	 * 会員番号
	 */
	private String kaiinNo;

	/**
	 * 支払日
	 */
	private Timestamp paidDate;

	/**
	 * 支払金額
	 */
	private Integer paidAmount;

	/**
	 * 入金額
	 */
	private Integer depositAmount;

	/**
	 * 残高
	 */
	private Integer remainderAmount;

	/**
	 * 備考
	 */
	private String note;

	/**
	 * 作業者
	 */
	private String shopOperator;

	/**
	 * 消込処理フラグ
	 */
	private boolean reconciliationFlag;

	/**
	 * 消込処理日
	 */
	private Timestamp reconciliationDate;

	/**
	 * 売上区分（通常技術）フラグ
	 */
	private boolean technicFlag;

	/**
	 * 売上区分（店販）フラグ
	 */
	private boolean storeSalesFlag;

	/**
	 * 売上区分（コースチケット）フラグ
	 */
	private boolean courseTicketFlag;

	/**
	 * 売上区分（チャージチケット）フラグ
	 */
	private boolean chargeTicketFlag;

	/**
	 * 返品フラグ
	 */
	private boolean returnedFlag;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 登録日付
	 *
	 */
	private Timestamp regDate;

	/**
	 * 更新日付
	 */
	private Timestamp timestamp;


	/**
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * 消込日付　一括更新フラグ
	 */
	private boolean setChk;

	/**
	 * 消込解除フラグ
	 */
	private boolean cancelFlag;
	/**
	 * 顧客名
	 */
	private String updUserName;

	/**
	 * インポート売掛金フラグ
	 */
	private boolean importReceivableFlg;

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
	 * @param officeCd セットする
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return crTermId
	 */
	@Column("cr_term_id")
	public String getCrTermId() {
		return crTermId;
	}

	/**
	 * @param crTermId セットする
	 */
	public void setCrTermId(String crTermId) {
		this.crTermId = crTermId;
	}

	/**
	 * @return cardReconciliationNo
	 */
	@Column("card_reconciliation_no")
	public Integer getCardReconciliationNo() {
		return cardReconciliationNo;
	}

	/**
	 * @param cardReconciliationNo セットする
	 */
	public void setCardReconciliationNo(Integer cardReconciliationNo) {
		this.cardReconciliationNo = cardReconciliationNo;
	}

	/**
	 * @return salesNo
	 */
	@Column("sales_no")
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNo セットする
	 */
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}

	/**
	 * @return cardTypeCd
	 */
	@Column("card_type_cd")
	public Integer getCardTypeCd() {
		return cardTypeCd;
	}

	/**
	 * @param cardTypeCd セットする
	 */
	public void setCardTypeCd(Integer cardTypeCd) {
		this.cardTypeCd = cardTypeCd;
	}

	/**
	 * @return kaiinNo
	 */
	@Column("kaiin_no")
	public String getKaiinNo() {
		return kaiinNo;
	}

	/**
	 * @param kaiinNo セットする
	 */
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
	}

	/**
	 * @return paidDate
	 */
	@Column("paid_date")
	public Timestamp getPaidDate() {
		return paidDate;
	}

	/**
	 * @param paidDate セットする
	 */
	public void setPaidDate(Timestamp paidDate) {
		this.paidDate = paidDate;
	}

	/**
	 * @return paidAmount depositAmount
	 */
	@Column("paid_amount")
	public Integer getPaidAmount() {
		return paidAmount;
	}

	/**
	 * @param paidAmount セットする
	 */
	public void setPaidAmount(Integer paidAmount) {
		this.paidAmount = paidAmount;
	}

	/**
	 * @return depositAmount
	 */
	@Column("deposit_amount")
	public Integer getDepositAmount() {
		return depositAmount;
	}

	/**
	 * @param depositAmount セットする
	 */
	public void setDepositAmount(Integer depositAmount) {
		this.depositAmount = depositAmount;
	}

	/**
	 * @return note
	 */
	@Column("note")
	public String getNote() {
		return note;
	}

	/**
	 * @param note セットする
	 */
	public void setNote(String note) {
		this.note = note;
	}


	/**
	 * @return shopOperator
	 */
	@Column("shop_operator")
	public String getShopOperator() {
		return shopOperator;
	}

	/**
	 * @param shopOperator セットする
	 */
	public void setShopOperator(String shopOperator) {
		this.shopOperator = shopOperator;
	}

	/**
	 * @return reconciliationFlag
	 */
	@Column("reconciliation_flag")
	public boolean getReconciliationFlag() {
		return reconciliationFlag;
	}

	/**
	 * @param reconciliationFlag セットする
	 */
	public void setReconciliationFlag(boolean reconciliationFlag) {
		this.reconciliationFlag = reconciliationFlag;
	}

	/**
	 * @return reconciliationDate
	 */
	@Column("reconciliation_date")
	public Timestamp getReconciliationDate() {
		return reconciliationDate;
	}

	/**
	 * @param reconciliationDate セットする
	 */
	public void setReconciliationDate(Timestamp reconciliationDate) {
		this.reconciliationDate = reconciliationDate;
	}

	/**
	 * @return technicFlag
	 */
	@Column("technic_flag")
	public boolean getTechnicFlag() {
		return technicFlag;
	}

	/**
	 * @param technicFlag セットする
	 */
	public void setTechnicFlag(boolean technicFlag) {
		this.technicFlag = technicFlag;
	}

	/**
	 * @return storeSalesFlag
	 */
	@Column("store_sales_flag")
	public boolean getStoreSalesFlag() {
		return storeSalesFlag;
	}

	/**
	 * @param storeSalesFlag セットする
	 */
	public void setStoreSalesFlag(boolean storeSalesFlag) {
		this.storeSalesFlag = storeSalesFlag;
	}

	/**
	 * @return courseTicketFlag
	 */
	@Column("course_ticket_flag")
	public boolean getCourseTicketFlag() {
		return courseTicketFlag;
	}

	/**
	 * @param courseTicketFlag セットする
	 */
	public void setCourseTicketFlag(boolean courseTicketFlag) {
		this.courseTicketFlag = courseTicketFlag;
	}

	/**
	 * @return chargeTicketFlag
	 */
	@Column("charge_ticket_flag")
	public boolean getChargeTicketFlag() {
		return chargeTicketFlag;
	}

	/**
	 * @param courseTicketFlag セットする
	 */
	public void setChargeTicketFlag(boolean chargeTicketFlag) {
		this.chargeTicketFlag = chargeTicketFlag;
	}

	/**
	 * @return returnedFlag
	 */
	@Column("returned_flag")
	public boolean getReturnedFlag() {
		return returnedFlag;
	}

	/**
	 * @param courseTicketFlag セットする
	 */
	public void setReturnedFlag(boolean returnedFlag) {
		this.returnedFlag = returnedFlag;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param RegUser セットする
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
	 * @param kyaName セットする kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return kyaName
	 */
	@Column("kya_name")
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param setChk セットする setChk
	 */
	public void setSetChk(boolean setChk) {
		this.setChk = setChk;
	}

	/**
	 * @return setChk
	 */
	@Column("set_chk")
	public boolean isSetChk() {
		return setChk;
	}

	/**
	 * @param cancelFlag セットする cancelFlag
	 */
	public void setCancelFlag(boolean cancelFlag) {
		this.cancelFlag = cancelFlag;
	}

	/**
	 * @return cancelFlag
	 */
	@Column("cancel_flag")
	public boolean isCancelFlag() {
		return cancelFlag;
	}

	/**
	 * @param remainderAmount セットする remainderAmount
	 */
	public void setRemainderAmount(Integer remainderAmount) {
		this.remainderAmount = remainderAmount;
	}

	/**
	 * @return remainderAmount
	 */
	@Column("remainder_amount")
	public Integer getRemainderAmount() {
		return remainderAmount;
	}

	/**
	 * @param updUserName セットする updUserName
	 */
	public void setUpdUserName(String updUserName) {
		this.updUserName = updUserName;
	}

	/**
	 * @return updUserName
	 */
	@Column("upd_user_name")
	public String getUpdUserName() {
		return updUserName;
	}

	/**
	 * @return importReceivableFlg
	 */
	@Column("import_receivable_flg")
	public boolean isImportReceivableFlg() {
		return importReceivableFlg;
	}

	/**
	 * @param importReceivableFlg セットする importReceivableFlg
	 */
	public void setImportReceivableFlg(boolean importReceivableFlg) {
		this.importReceivableFlg = importReceivableFlg;
	}
}