/**
 *
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * インポート売掛金支払履歴DTO
 * @author k.watabe
 *
 */
@Bean(table="hire_purchase_import_details")
public class HirePurchaseImportDetailsDto {

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 売掛インポートNO
	 */
	private Integer hirePurchaseImportNo;
	/**
	 * 売掛金支払回
	 */
	private Integer hpRoundNo;
	/**
	 * 担当コード
	 */
	private String userId;
	/**
	 * 売掛金支払店舗コード
	 */
	private Integer receivableOfficeCd;
	/**
	 * 売掛金支払端末ID
	 */
	private String receivableTermId;
	/**
	 * 売掛金支払レシート番号
	 */
	private Integer receivableSalesNo;
	/**
	 * 売掛金支払レシート順序
	 */
	private Integer receivableReceiptOrder;
	/**
	 * レシートフォーマット
	 */
	private Integer receivableReceiptFormat;
	/**
	 * 売掛金
	 */
	private Integer receivable;
	/**
	 * 売掛金支払[現金]
	 */
	private Integer receivableCash;
	/**
	 * 売掛金支払[クレジット]
	 */
	private Integer receivableCredit;
	/**
	 * 売掛金支払[金券]
	 */
	private Integer receivableTicket;
	/**
	 * 売掛金支払日(営業日)
	 */
	private Timestamp receivableDate;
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
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日付
	 */
	private Timestamp timestamp;
	/**
	 * 同期日時
	 */
	private Timestamp syncKeyDate;
	/**
	 *  同期区分（同期済:0、要インサート:1、要アップデート:2、同期処理:3）
	 */
	private String syncKbn;

	/**
	 * 売掛金会計日時
	 */
	private Timestamp receivableAccountingDate;

	/**
	 * 売掛金支払[送金]
	 */
	private Integer receivableRemittance;
	/**
	 * 売掛金支払[振込]
	 */
	private Integer receivableTransfer;
	/**
	 * 売掛金支払[振替]
	 */
	private Integer receivableChange;
	/**
	 * チケット解約フラグ
	 */
	private boolean cancelTicketFlag;
	/**
	 * 売掛入金取消元フラグ
	 */
	private boolean cancelFromReceivableFlag;
	/**
	 * 売掛入金取消先支払回
	 */
	private Integer cancelToRoundNo;
	/**
	 * 売掛入金取消先フラグ
	 */
	private boolean cancelToReceivableFlag;
	/**
	 * 売掛入金取消元支払回
	 */
	private Integer cancelFromRoundNo;
	/**
	 * 売掛入金取消ユーザ
	 */
	private String cancelUser;
	/**
	 * 売掛入金取消日時
	 */
	private Timestamp cancelDate;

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
	 * @return hirePurchaseImportNo
	 */
	@Column("hire_purchase_import_no")
	public Integer getHirePurchaseImportNo() {
		return hirePurchaseImportNo;
	}

	/**
	 * @param hirePurchaseImportNo セットする hirePurchaseImportNo
	 */
	public void setHirePurchaseImportNo(Integer hirePurchaseImportNo) {
		this.hirePurchaseImportNo = hirePurchaseImportNo;
	}

	/**
	 * @return hpRoundNo
	 */
	@Column("hp_round_no")
	public Integer getHpRoundNo() {
		return hpRoundNo;
	}

	/**
	 * @param hpRoundNo セットする hpRoundNo
	 */
	public void setHpRoundNo(Integer hpRoundNo) {
		this.hpRoundNo = hpRoundNo;
	}

	/**
	 * @return userId
	 */
	@Column("user_id")
	public String getUserId() {
		return userId;
	}

	/**
	 * @param userId セットする userId
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}

	/**
	 * @return receivableOfficeCd
	 */
	@Column("receivable_office_cd")
	public Integer getReceivableOfficeCd() {
		return receivableOfficeCd;
	}

	/**
	 * @param receivableOfficeCd セットする receivableOfficeCd
	 */
	public void setReceivableOfficeCd(Integer receivableOfficeCd) {
		this.receivableOfficeCd = receivableOfficeCd;
	}

	/**
	 * @return receivableTermId
	 */
	@Column("receivable_term_id")
	public String getReceivableTermId() {
		return receivableTermId;
	}

	/**
	 * @param receivableTermId セットする receivableTermId
	 */
	public void setReceivableTermId(String receivableTermId) {
		this.receivableTermId = receivableTermId;
	}

	/**
	 * @return receivableSalesNo
	 */
	@Column("receivable_sales_no")
	public Integer getReceivableSalesNo() {
		return receivableSalesNo;
	}

	/**
	 * @param receivableSalesNo セットする receivableSalesNo
	 */
	public void setReceivableSalesNo(Integer receivableSalesNo) {
		this.receivableSalesNo = receivableSalesNo;
	}

	/**
	 * @return receivableReceiptOrder
	 */
	@Column("receivable_receipt_order")
	public Integer getReceivableReceiptOrder() {
		return receivableReceiptOrder;
	}

	/**
	 * @param receivableReceiptOrder セットする receivableReceiptOrder
	 */
	public void setReceivableReceiptOrder(Integer receivableReceiptOrder) {
		this.receivableReceiptOrder = receivableReceiptOrder;
	}

	/**
	 * @return receivableReceiptFormat
	 */
	@Column("receivable_receipt_format")
	public Integer getReceivableReceiptFormat() {
		return receivableReceiptFormat;
	}

	/**
	 * @param receivableReceiptFormat セットする receivableReceiptFormat
	 */
	public void setReceivableReceiptFormat(Integer receivableReceiptFormat) {
		this.receivableReceiptFormat = receivableReceiptFormat;
	}

	/**
	 * @return receivable
	 */
	public Integer getReceivable() {
		return receivable;
	}

	/**
	 * @param receivable セットする receivable
	 */
	public void setReceivable(Integer receivable) {
		this.receivable = receivable;
	}

	/**
	 * @return receivableCash
	 */
	@Column("receivable_cash")
	public Integer getReceivableCash() {
		return receivableCash;
	}

	/**
	 * @param receivableCash セットする receivableCash
	 */
	public void setReceivableCash(Integer receivableCash) {
		this.receivableCash = receivableCash;
	}

	/**
	 * @return receivableCredit
	 */
	@Column("receivable_credit")
	public Integer getReceivableCredit() {
		return receivableCredit;
	}

	/**
	 * @param receivableCredit セットする receivableCredit
	 */
	public void setReceivableCredit(Integer receivableCredit) {
		this.receivableCredit = receivableCredit;
	}

	/**
	 * @return receivableTicket
	 */
	@Column("receivable_ticket")
	public Integer getReceivableTicket() {
		return receivableTicket;
	}

	/**
	 * @param receivableTicket セットする receivableTicket
	 */
	public void setReceivableTicket(Integer receivableTicket) {
		this.receivableTicket = receivableTicket;
	}

	/**
	 * @return receivableDate
	 */
	@Column("receivable_date")
	public Timestamp getReceivableDate() {
		return receivableDate;
	}

	/**
	 * @param receivableDate セットする receivableDate
	 */
	public void setReceivableDate(Timestamp receivableDate) {
		this.receivableDate = receivableDate;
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
	 * @return syncKeyDate
	 */
	@Column("sync_key_date")
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}

	/**
	 * @param syncKeyDate セットする syncKeyDate
	 */
	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}

	/**
	 * @return syncKbn
	 */
	@Column("sync_kbn")
	public String getSyncKbn() {
		return syncKbn;
	}

	/**
	 * @param syncKbn セットする syncKbn
	 */
	public void setSyncKbn(String syncKbn) {
		this.syncKbn = syncKbn;
	}

	/**
	 * @return receivableRemittance
	 */
	@Column("receivable_remittance")
	public Integer getReceivableRemittance() {
		return receivableRemittance;
	}
	/**
	 * @param receivableRemittance セットする receivableRemittance
	 */
	public void setReceivableRemittance(Integer receivableRemittance) {
		this.receivableRemittance = receivableRemittance;
	}
	/**
	 * @return receivableTransfer
	 */
	@Column("receivable_transfer")
	public Integer getReceivableTransfer() {
		return receivableTransfer;
	}
	/**
	 * @param receivableTransfer セットする receivableTransfer
	 */
	public void setReceivableTransfer(Integer receivableTransfer) {
		this.receivableTransfer = receivableTransfer;
	}
	/**
	 * @return receivableChange
	 */
	@Column("receivable_change")
	public Integer getReceivableChange() {
		return receivableChange;
	}
	/**
	 * @param receivableChange セットする receivableChange
	 */
	public void setReceivableChange(Integer receivableChange) {
		this.receivableChange = receivableChange;
	}

	/**
	 * @return receivableAccountingDate
	 */
	public Timestamp getReceivableAccountingDate() {
		return receivableAccountingDate;
	}

	/**
	 * @param receivableAccountingDate セットする receivableAccountingDate
	 */
	public void setReceivableAccountingDate(Timestamp receivableAccountingDate) {
		this.receivableAccountingDate = receivableAccountingDate;
	}

	/**
	 * @return cancelTicketFlag
	 */
	public boolean isCancelTicketFlag() {
		return cancelTicketFlag;
	}

	/**
	 * @param cancelTicketFlag セットする cancelTicketFlag
	 */
	public void setCancelTicketFlag(boolean cancelTicketFlag) {
		this.cancelTicketFlag = cancelTicketFlag;
	}

	/**
	 * @return cancelFromReceivableFlag
	 */
	public boolean isCancelFromReceivableFlag() {
		return cancelFromReceivableFlag;
	}

	/**
	 * @param cancelFromReceivableFlag セットする cancelFromReceivableFlag
	 */
	public void setCancelFromReceivableFlag(boolean cancelFromReceivableFlag) {
		this.cancelFromReceivableFlag = cancelFromReceivableFlag;
	}

	/**
	 * @return cancelToRoundNo
	 */
	public Integer getCancelToRoundNo() {
		return cancelToRoundNo;
	}

	/**
	 * @param cancelToRoundNo セットする cancelToRoundNo
	 */
	public void setCancelToRoundNo(Integer cancelToRoundNo) {
		this.cancelToRoundNo = cancelToRoundNo;
	}

	/**
	 * @return cancelToReceivableFlag
	 */
	public boolean isCancelToReceivableFlag() {
		return cancelToReceivableFlag;
	}

	/**
	 * @param cancelToReceivableFlag セットする cancelToReceivableFlag
	 */
	public void setCancelToReceivableFlag(boolean cancelToReceivableFlag) {
		this.cancelToReceivableFlag = cancelToReceivableFlag;
	}

	/**
	 * @return cancelFromRoundNo
	 */
	public Integer getCancelFromRoundNo() {
		return cancelFromRoundNo;
	}

	/**
	 * @param cancelFromRoundNo セットする cancelFromRoundNo
	 */
	public void setCancelFromRoundNo(Integer cancelFromRoundNo) {
		this.cancelFromRoundNo = cancelFromRoundNo;
	}

	/**
	 * @return cancelUser
	 */
	public String getCancelUser() {
		return cancelUser;
	}

	/**
	 * @param cancelUser セットする cancelUser
	 */
	public void setCancelUser(String cancelUser) {
		this.cancelUser = cancelUser;
	}

	/**
	 * @return cancelDate
	 */
	public Timestamp getCancelDate() {
		return cancelDate;
	}

	/**
	 * @param cancelDate セットする cancelDate
	 */
	public void setCancelDate(Timestamp cancelDate) {
		this.cancelDate = cancelDate;
	}
}
