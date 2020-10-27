/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * インポート売掛金DTO
 * @author k.watabe
 *
 */
@Bean(table="hire_purchase_import")
public class HirePurchaseImportDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5989943837690229021L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * インポート売掛NO
	 */
	private Integer hirePurchaseImportNo;
	/**
	 * 会員番号
	 */
	private String kaiinNo;
	/**
	 * 商品ID
	 */
	private String goodsId;
	/**
	 * 商品名
	 */
	private String goodsName;
	/**
	 * 数量
	 */
	private Integer amount;
	/**
	 * 合計金額
	 */
	private Integer total;
	/**
	 * 頭金
	 */
	private Integer handsel;
	/**
	 * 頭金支払[現金]
	 */
	private Integer handselCash;
	/**
	 * 頭金支払[クレジット]
	 */
	private Integer handselCredit;
	/**
	 * 頭金支払[金券]
	 */
	private Integer handselTicket;
	/**
	 * 頭金支払[利用ポイント]
	 */
	private Integer handselPoint;
	/**
	 * 頭金支払日
	 */
	private Timestamp handselDate;
	/**
	 * 支払済回数 (頭金含まず)
	 */
	private Integer paidCount;
	/**
	 * 支払済金額 (頭金含む)
	 */
	private Integer paidTotal;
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
	 * 最新支払日
	 */
	private Timestamp receivableLastUpdate;
	/**
	 * 売掛金支払完了日
	 */
	private Timestamp receivableCompletedDate;
	/**
	 * 売掛金支払完了フラグ
	 */
	private Boolean receivableCompletedFlg;
	/**
	 * 削除フラグ
	 */
	private Boolean deleteFlg;
	/**
	 * 売上区分
	 */
	private String salesKbn;
	/**
	 * チケット区分
	 */
	private String ticketKbn;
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
	private Timestamp updDate;
	/**
	 * 売掛金情報インポート時のエラーを示すフラグ
	 */
	private boolean importError;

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
	 * 契約担当ID(売掛金支払履歴は売上明細にある)
	 */
	private String salesGoodsTantouId;
	/**
	 * 契約担当名(売掛金支払履歴は売上明細にある)
	 */
	private String salesGoodsTantouName;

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
	 * @return kaiinNo
	 */
	@Column("kaiin_no")
	public String getKaiinNo() {
		return kaiinNo;
	}

	/**
	 * @param kaiinNo セットする kaiinNo
	 */
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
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
	 * @return goodsName
	 */
	@Column("goods_name")
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * @param goodsName セットする goodsName
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * @return amount
	 */
	public Integer getAmount() {
		return amount;
	}

	/**
	 * @param amount セットする amount
	 */
	public void setAmount(Integer amount) {
		this.amount = amount;
	}

	/**
	 * @return total
	 */
	public Integer getTotal() {
		return total;
	}

	/**
	 * @param total セットする total
	 */
	public void setTotal(Integer total) {
		this.total = total;
	}

	/**
	 * @return handsel
	 */
	public Integer getHandsel() {
		return handsel;
	}

	/**
	 * @param handsel セットする handsel
	 */
	public void setHandsel(Integer handsel) {
		this.handsel = handsel;
	}

	/**
	 * @return handselCash
	 */
	@Column("handsel_cash")
	public Integer getHandselCash() {
		return handselCash;
	}

	/**
	 * @param handselCash セットする handselCash
	 */
	public void setHandselCash(Integer handselCash) {
		this.handselCash = handselCash;
	}

	/**
	 * @return handselCredit
	 */
	@Column("handsel_credit")
	public Integer getHandselCredit() {
		return handselCredit;
	}

	/**
	 * @param handselCredit セットする handselCredit
	 */
	public void setHandselCredit(Integer handselCredit) {
		this.handselCredit = handselCredit;
	}

	/**
	 * @return handselTicket
	 */
	@Column("handsel_ticket")
	public Integer getHandselTicket() {
		return handselTicket;
	}

	/**
	 * @param handselTicket セットする handselTicket
	 */
	public void setHandselTicket(Integer handselTicket) {
		this.handselTicket = handselTicket;
	}

	/**
	 * @return handselPoint
	 */
	@Column("handsel_point")
	public Integer getHandselPoint() {
		return handselPoint;
	}

	/**
	 * @param handselPoint セットする handselPoint
	 */
	public void setHandselPoint(Integer handselPoint) {
		this.handselPoint = handselPoint;
	}

	/**
	 * @return handselDate
	 */
	@Column("handsel_date")
	public Timestamp getHandselDate() {
		return handselDate;
	}

	/**
	 * @param handselDate セットする handselDate
	 */
	public void setHandselDate(Timestamp handselDate) {
		this.handselDate = handselDate;
	}

	/**
	 * @return paidCount
	 */
	@Column("paid_count")
	public Integer getPaidCount() {
		return paidCount;
	}

	/**
	 * @param paidCount セットする paidCount
	 */
	public void setPaidCount(Integer paidCount) {
		this.paidCount = paidCount;
	}

	/**
	 * @return paidTotal
	 */
	@Column("paid_total")
	public Integer getPaidTotal() {
		return paidTotal;
	}

	/**
	 * @param paidTotal セットする paidTotal
	 */
	public void setPaidTotal(Integer paidTotal) {
		this.paidTotal = paidTotal;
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
	 * @return receivableLastUpdate
	 */
	@Column("receivable_last_update")
	public Timestamp getReceivableLastUpdate() {
		return receivableLastUpdate;
	}

	/**
	 * @param receivableLastUpdate セットする receivableLastUpdate
	 */
	public void setReceivableLastUpdate(Timestamp receivableLastUpdate) {
		this.receivableLastUpdate = receivableLastUpdate;
	}

	/**
	 * @return receivableCompletedDate
	 */
	@Column("receivable_completed_date")
	public Timestamp getReceivableCompletedDate() {
		return receivableCompletedDate;
	}

	/**
	 * @param receivableCompletedDate セットする receivableCompletedDate
	 */
	public void setReceivableCompletedDate(Timestamp receivableCompletedDate) {
		this.receivableCompletedDate = receivableCompletedDate;
	}

	/**
	 * @return receivableCompletedFlg
	 */
	@Column("receivable_completed_flg")
	public Boolean getReceivableCompletedFlg() {
		return receivableCompletedFlg;
	}

	/**
	 * @param receivableCompletedFlg セットする receivableCompletedFlg
	 */
	public void setReceivableCompletedFlg(Boolean receivableCompletedFlg) {
		this.receivableCompletedFlg = receivableCompletedFlg;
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
	 * @return salesKbn
	 */
	@Column("sales_kbn")
	public String getSalesKbn() {
		return salesKbn;
	}

	/**
	 * @param salesKbn セットする salesKbn
	 */
	public void setSalesKbn(String salesKbn) {
		this.salesKbn = salesKbn;
	}

	/**
	 * @return ticketKbn
	 */
	@Column("ticket_kbn")
	public String getTicketKbn() {
		return ticketKbn;
	}

	/**
	 * @param ticketKbn セットする ticketKbn
	 */
	public void setTicketKbn(String ticketKbn) {
		this.ticketKbn = ticketKbn;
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
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	/**
	 * @return importError
	 */
	public boolean isImportError() {
		return importError;
	}

	/**
	 * @param importError セットする importError
	 */
	public void setImportError(boolean importError) {
		this.importError = importError;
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
	 * @return salesGoodsTantouId
	 */
	@Column("sales_goods_tantou_id")
	public String getSalesGoodsTantouId() {
		return salesGoodsTantouId;
	}

	/**
	 * @param salesGoodsTantouId セットする salesGoodsTantouId
	 */
	public void setSalesGoodsTantouId(String salesGoodsTantouId) {
		this.salesGoodsTantouId = salesGoodsTantouId;
	}

	/**
	 * @return salesGoodsTantouName
	 */
	@Column("sales_goods_tantou_name")
	public String getSalesGoodsTantouName() {
		return salesGoodsTantouName;
	}

	/**
	 * @param salesGoodsTantouName セットする salesGoodsTantouName
	 */
	public void setSalesGoodsTantouName(String salesGoodsTantouName) {
		this.salesGoodsTantouName = salesGoodsTantouName;
	}
}