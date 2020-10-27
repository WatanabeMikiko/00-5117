/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 分割払DTO
 *
 * @author kakuta
 *
 */
@Bean(table="hire_purchase")
public class HirePurchaseDto  implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6754644701373119271L;


	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 端末ID
	 */
	private String termId;
	/**
	 * レシート番号
	 */
	private Integer salesNo;
	/**
	 * 売上明細NO
	 */
	private Integer salesDetailsNo;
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
	 * 金額（単価）
	 */
	private Integer goodsPrice;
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
	 * 支払い済回数
	 */
	private Integer paidCount;
	/**
	 * 支払い済金額
	 */
	private Integer paidTotal;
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
	 * 売掛金支払日
	 */
	private Timestamp receivableDate;
	/**
	 * 完済日
	 */
	private Timestamp receivableCompletedDate;
	/**
	 * 完済フラグ
	 */
	private Boolean receivableCompletedFlg;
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
	 * 削除フラグ
	 */
	private Boolean deleteFlg;
	/**
	 * 送金金額
	 */
	private Integer receivableRemittance;
	/**
	 * 振込金額
	 */
	private Integer receivableTransfer;
	/**
	 * 振替金額
	 */
	private Integer receivableChange;

	/*----------------------------------------------*/
	/* 表示項目等									*/
	/*----------------------------------------------*/

	/**
	 * 顧客名
	 */
	private String kyaName;
	/**
	 * 顧客名ふりがな
	 */
	private String kyaFurigana;
	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;
	/**
	 * 売掛金
	 */
	private Integer accountsReceivable;
	/**
	 * 支払金額 表示用（支払金額 - 頭金）
	 */
	private Integer dspPaidTotal;
	/**
	 * 顧客区分
	 */
	private String kyaKbn;
	/**
	 * 売掛インポートNO
	 */
	private Integer hirePurchaseImportNo;
	/**
	 * 購入店舗名
	 */
	private String ofName;
	/**
	 * 売上日
	 */
	private Date openDate;
	/**
	 * ユーザ名
	 */
	private String haUserName;
	/**
	 * 契約担当
	 */
	private String salesGoodsTantouName;
	/**
	 * 購入日(初回掛発生日)
	 */
	private Date sadOpenDate;
	/**
	 * 最終売掛発生日
	 */
	private Timestamp lastReceivableDate;
	/**
	 * 売掛合計
	 */
	private Integer kokyakuTotal;
	/**
	 * 入金額合計
	 */
	private Integer kokyakuPaidTotal;
	/**
	 * 売掛金総残高
	 */
	private Integer kokyakuReceivable;
	/**
	 * 初回掛発生日
	 */
	private Timestamp kokyakuSadOpenDate;
	/**
	 * 初回入金日
	 */
	private Timestamp kokyakuHandselDate;
	/**
	 * 最終入金日
	 */
	private Timestamp kokyakuReceivableLastUpdate;
	/**
	 * 最終掛発生日
	 */
	private Timestamp kokyakuLastReceivableDate;
	/**
	 * 公開商品コード
	 */
	private String gdsPublicGoodsCd;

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
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return salesNo
	 */
	@Column("sales_no")
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNo セットする salesNo
	 */
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}

	/**
	 * @return salesDetailsNo
	 */
	@Column("sales_details_no")
	public Integer getSalesDetailsNo() {
		return salesDetailsNo;
	}

	/**
	 * @param salesDetailsNo セットする salesDetailsNo
	 */
	public void setSalesDetailsNo(Integer salesDetailsNo) {
		this.salesDetailsNo = salesDetailsNo;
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

	public String getKyaName() {
		return kyaName;
	}

	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @param receivable_completed_flg セットする receivable_completed_flg
	 */
	public void setReceivableCompletedFlg(Boolean receivableCompletedFlg) {
		this.receivableCompletedFlg = receivableCompletedFlg;
	}

	/**
	 * @return receivable_completed_flg
	 */
	public Boolean getReceivableCompletedFlg() {
		return receivableCompletedFlg;
	}

	/**
	 * @param receivable_completed_date セットする receivable_completed_date
	 */
	public void setReceivableCompletedDate(Timestamp receivableCompletedDate) {
		this.receivableCompletedDate = receivableCompletedDate;
	}

	/**
	 * @return receivable_completed_date
	 */
	public Timestamp getReceivableCompletedDate() {
		return receivableCompletedDate;
	}

	/**
	 * @param receivable_last_update セットする receivable_last_update
	 */
	public void setReceivableLastUpdate(Timestamp receivableLastUpdate) {
		this.receivableLastUpdate = receivableLastUpdate;
	}

	/**
	 * @return receivable_last_update
	 */
	public Timestamp getReceivableLastUpdate() {
		return receivableLastUpdate;
	}

	/**
	 * @param paid_count セットする paid_count
	 */
	public void setPaidCount(Integer paidCount) {
		this.paidCount = paidCount;
	}

	/**
	 * @return paid_count
	 */
	public Integer getPaidCount() {
		return paidCount;
	}

	/**
	 * @param paid_total セットする paid_total
	 */
	public void setPaidTotal(Integer paidTotal) {
		this.paidTotal = paidTotal;
	}

	/**
	 * @return paid_total
	 */
	public Integer getPaidTotal() {
		return paidTotal;
	}

	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return kokyakuCd
	 */
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param goodsPrice セットする goodsPrice
	 */
	public void setGoodsPrice(Integer goodsPrice) {
		this.goodsPrice = goodsPrice;
	}

	/**
	 * @return goodsPrice
	 */
	public Integer getGoodsPrice() {
		return goodsPrice;
	}

	/**
	 * @param accountsReceivable セットする accountsReceivable
	 */
	public void setAccountsReceivable(Integer accountsReceivable) {
		this.accountsReceivable = accountsReceivable;
	}

	/**
	 * @return accountsReceivable
	 */
	public Integer getAccountsReceivable() {
		return accountsReceivable;
	}

	/**
	 * @param kyaFurigana セットする kyaFurigana
	 */
	public void setKyaFurigana(String kyaFurigana) {
		this.kyaFurigana = kyaFurigana;
	}

	/**
	 * @return kyaFurigana
	 */
	public String getKyaFurigana() {
		return kyaFurigana;
	}
	/**
	 * @param dspPaidTotal セットする dspPaidTotal
	 */
	public void setDspPaidTotal(Integer dspPaidTotal) {
		this.dspPaidTotal = dspPaidTotal;
	}

	/**
	 * @return dspPaidTotal
	 */
	@Column("dsp_paid_total")
	public Integer getDspPaidTotal() {
		return dspPaidTotal;
	}

	/**
	 * @return kyaKbn
	 */
	@Column("kya_kbn")
	public String getKyaKbn() {
		return kyaKbn;
	}

	/**
	 * @param kyaKbn セットする kyaKbn
	 */
	public void setKyaKbn(String kyaKbn) {
		this.kyaKbn = kyaKbn;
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
	 * @return ofName
	 */
	@Column("of_name")
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return openDate
	 */
	@Column("open_date")
	public Date getOpenDate() {
		return openDate;
	}

	/**
	 * @param openDate セットする openDate
	 */
	public void setOpenDate(Date openDate) {
		this.openDate = openDate;
	}

	/**
	 * @return haUserName
	 */
	@Column("ha_user_name")
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserName セットする haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * @return receivableRemittance
	 */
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

	/**
	 * @return sadOpenDate
	 */
	@Column("sad_open_date")
	public Date getSadOpenDate() {
		return sadOpenDate;
	}

	/**
	 * @param sadOpenDate セットする sadOpenDate
	 */
	public void setSadOpenDate(Date sadOpenDate) {
		this.sadOpenDate = sadOpenDate;
	}

	/**
	 * @return lastReceivableDate
	 */
	@Column("last_receivable_date")
	public Timestamp getLastReceivableDate() {
		return lastReceivableDate;
	}

	/**
	 * @param lastReceivableDate セットする lastReceivableDate
	 */
	public void setLastReceivableDate(Timestamp lastReceivableDate) {
		this.lastReceivableDate = lastReceivableDate;
	}

	/**
	 * @return kokyakuTotal
	 */
	public Integer getKokyakuTotal() {
		return kokyakuTotal;
	}

	/**
	 * @param kokyakuTotal セットする kokyakuTotal
	 */
	public void setKokyakuTotal(Integer kokyakuTotal) {
		this.kokyakuTotal = kokyakuTotal;
	}

	/**
	 * @return kokyakuPaidTotal
	 */
	public Integer getKokyakuPaidTotal() {
		return kokyakuPaidTotal;
	}

	/**
	 * @param kokyakuPaidTotal セットする kokyakuPaidTotal
	 */
	public void setKokyakuPaidTotal(Integer kokyakuPaidTotal) {
		this.kokyakuPaidTotal = kokyakuPaidTotal;
	}

	/**
	 * @return kokyakuReceivable
	 */
	public Integer getKokyakuReceivable() {
		return kokyakuReceivable;
	}

	/**
	 * @param kokyakuReceivable セットする kokyakuReceivable
	 */
	public void setKokyakuReceivable(Integer kokyakuReceivable) {
		this.kokyakuReceivable = kokyakuReceivable;
	}

	/**
	 * @return kokyakuHandselDate
	 */
	public Timestamp getKokyakuHandselDate() {
		return kokyakuHandselDate;
	}

	/**
	 * @param kokyakuHandselDate セットする kokyakuHandselDate
	 */
	public void setKokyakuHandselDate(Timestamp kokyakuHandselDate) {
		this.kokyakuHandselDate = kokyakuHandselDate;
	}

	/**
	 * @return kokyakuReceivableLastUpdate
	 */
	public Timestamp getKokyakuReceivableLastUpdate() {
		return kokyakuReceivableLastUpdate;
	}

	/**
	 * @param kokyakuReceivableLastUpdate セットする kokyakuReceivableLastUpdate
	 */
	public void setKokyakuReceivableLastUpdate(Timestamp kokyakuReceivableLastUpdate) {
		this.kokyakuReceivableLastUpdate = kokyakuReceivableLastUpdate;
	}

	/**
	 * @return kokyakuLastReceivableDate
	 */
	public Timestamp getKokyakuLastReceivableDate() {
		return kokyakuLastReceivableDate;
	}

	/**
	 * @param kokyakuLastReceivableDate セットする kokyakuLastReceivableDate
	 */
	public void setKokyakuLastReceivableDate(Timestamp kokyakuLastReceivableDate) {
		this.kokyakuLastReceivableDate = kokyakuLastReceivableDate;
	}

	/**
	 * @return kokyakuSadOpenDate
	 */
	public Timestamp getKokyakuSadOpenDate() {
		return kokyakuSadOpenDate;
	}

	/**
	 * @param kokyakuSadOpenDate セットする kokyakuSadOpenDate
	 */
	public void setKokyakuSadOpenDate(Timestamp kokyakuSadOpenDate) {
		this.kokyakuSadOpenDate = kokyakuSadOpenDate;
	}

	/**
	 * @return gdsPublicGoodsCd
	 */
	public String getGdsPublicGoodsCd() {
		return gdsPublicGoodsCd;
	}

	/**
	 * @param gdsPublicGoodsCd セットする gdsPublicGoodsCd
	 */
	public void setGdsPublicGoodsCd(String gdsPublicGoodsCd) {
		this.gdsPublicGoodsCd = gdsPublicGoodsCd;
	}
}