package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 売掛入金一覧検索条件保持クラス
 * @author css m.fujiwara
 * @since 2014.06.17
 *
 */
public class ReceivableDto implements Serializable  {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4721496329488049202L;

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
	 * 売掛インポートNO
	 */
	private Integer hirePurchaseImportNo;
	/**
	 * 売掛金支払回
	 */
	private Integer hpRoundNo;
	/**
	 * 店舗名
	 */
	private String ofName;
	/**
	 * 会員番号
	 */
	private String kaiinNo;
	/**
	 * 顧客名
	 */
	private String kyaName;
	/**
	 * 商品コード
	 */
	private String goodsId;
	/**
	 * 商品名
	 */
	private String goodsName;
	/**
	 * 金額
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
	 * 支払日
	 */
	private Timestamp receivableDate;
	/**
	 * 頭金
	 */
	private Integer handsel;
	/**
	 * 売掛金入金
	 */
	private Integer receipts;
	/**
	 * 当日売掛金残高
	 */
	private Integer receivable;
	/**
	 * 前回売掛金入金日
	 */
	private Timestamp receivableLastUpdate;
	/**
	 * レジ担当者
	 */
	private String haUserName;
	/**
	 * 施術担当者
	 */
	private String salHaUserName;
	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;

	/**
	 * 顧客区分
	 */
	private String kyaKbn;

	/**
	 * 返品フラグ
	 */
	private boolean returnFlag;

	/**
	 * コースチケット解約フラグ
	 */
	private boolean courseCancelFlag;

	/**
	 * チャージチケット解約フラグ
	 */
	private boolean chargeCancelFlag;

	/**
	 * ダミー入金フラグ
	 */
	private boolean dummyPaymentFlag;
	/**
	 * 選択フラグ
	 */
	private boolean selectFlag;


	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}
	public Integer getCompanyCd() {
		return companyCd;
	}
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}
	public Integer getOfficeCd() {
		return officeCd;
	}
	public String getTermId() {
		return termId;
	}
	public void setTermId(String termId) {
		this.termId = termId;
	}
	public Integer getSalesNo() {
		return salesNo;
	}
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}
	public Integer getSalesDetailsNo() {
		return salesDetailsNo;
	}
	public void setSalesDetailsNo(Integer salesDetailsNo) {
		this.salesDetailsNo = salesDetailsNo;
	}
	public Integer getHirePurchaseImportNo() {
		return hirePurchaseImportNo;
	}
	public void setHirePurchaseImportNo(Integer hirePurchaseImportNo) {
		this.hirePurchaseImportNo = hirePurchaseImportNo;
	}
	public Integer getHpRoundNo() {
		return hpRoundNo;
	}
	public void setHpRoundNo(Integer hpRoundNo) {
		this.hpRoundNo = hpRoundNo;
	}
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}
	public String getOfName() {
		return ofName;
	}
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
	}
	public String getKaiinNo() {
		return kaiinNo;
	}
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}
	public String getKyaName() {
		return kyaName;
	}
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}
	public String getGoodsId() {
		return goodsId;
	}
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}
	public String getGoodsName() {
		return goodsName;
	}
	public void setGoodsPrice(Integer goodsPrice) {
		this.goodsPrice = goodsPrice;
	}
	public Integer getGoodsPrice() {
		return goodsPrice;
	}
	public void setAmount(Integer amount) {
		this.amount = amount;
	}
	public Integer getAmount() {
		return amount;
	}
	public void setTotal(Integer total) {
		this.total = total;
	}
	public Integer getTotal() {
		return total;
	}
	public void setReceivableDate(Timestamp receivableDate) {
		this.receivableDate = receivableDate;
	}
	public Timestamp getReceivableDate() {
		return receivableDate;
	}
	public void setHandsel(Integer handsel) {
		this.handsel = handsel;
	}
	public Integer getHandsel() {
		return handsel;
	}
	public void setReceipts(Integer receipts) {
		this.receipts = receipts;
	}
	public Integer getReceipts() {
		return receipts;
	}
	public void setReceivable(Integer receivable) {
		this.receivable = receivable;
	}
	public Integer getReceivable() {
		return receivable;
	}
	public void setReceivableLastUpdate(Timestamp receivableLastUpdate) {
		this.receivableLastUpdate = receivableLastUpdate;
	}
	public Timestamp getReceivableLastUpdate() {
		return receivableLastUpdate;
	}
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}
	public String getHaUserName() {
		return haUserName;
	}
	public void setSalHaUserName(String salHaUserName) {
		this.salHaUserName = salHaUserName;
	}
	public String getSalHaUserName() {
		return salHaUserName;
	}
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}
	/**
	 * @return kyaKbn
	 */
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
	 * @return returnFlag
	 */
	public boolean isReturnFlag() {
		return returnFlag;
	}

	/**
	 * @param returnFlag セットする returnFlag
	 */
	public void setReturnFlag(boolean returnFlag) {
		this.returnFlag = returnFlag;
	}

	/**
	 * @return courseCancelFlag
	 */
	public boolean isCourseCancelFlag() {
		return courseCancelFlag;
	}

	/**
	 * @param courseCancelFlag セットする courseCancelFlag
	 */
	public void setCourseCancelFlag(boolean courseCancelFlag) {
		this.courseCancelFlag = courseCancelFlag;
	}

	/**
	 * @return chargeCancelFlag
	 */
	public boolean isChargeCancelFlag() {
		return chargeCancelFlag;
	}

	/**
	 * @param chargeCancelFlag セットする chargeCancelFlag
	 */
	public void setChargeCancelFlag(boolean chargeCancelFlag) {
		this.chargeCancelFlag = chargeCancelFlag;
	}
	public boolean isDummyPaymentFlag() {
		return dummyPaymentFlag;
	}
	public void setDummyPaymentFlag(boolean dummyPaymentFlag) {
		this.dummyPaymentFlag = dummyPaymentFlag;
	}
	public boolean isSelectFlag() {
		return selectFlag;
	}
	public void setSelectFlag(boolean selectFlag) {
		this.selectFlag = selectFlag;
	}

}
