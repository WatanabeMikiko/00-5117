/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;

/**
 * 施術履歴DTO
 * @author h.yamada
 *
 */
public class SalesHistoryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5165539371488897469L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * オフィスコード
	 */
	private Integer officeCd;

	/**
	 * 端末ID
	 */
	private String termId;

	/**
	 * 売上No
	 */
	private Integer salesNo;

	/**
	 * 売上日時
	 */
	private Timestamp salSalesDate;

	/**
	 * 営業日
	 */
	private Date salOpenDate;

	/**
     * 店舗名
     */
    private String ofName;

    /**
	 * 商品名
	 */
	private String sadGoodsName;

	/**
     * 利用されたコースチケット名
     */
    private String courseTickets;

    /**
	 * 担当スタイリスト
	 */
	private String salHaUserName;

	/**
	 * 担当スタイリスト(文字切出)
	 */
	private String cutSalHaUserName;

	/**
	 * 金額
	 */
	private Integer salPrice;

	/**
	 * 金額(フォーマット)
	 */
	private String fmtSalPrice;

	/**
	 * 売上金額
	 */
	private String salSaleProceeds;

	/**
     * 売上時チャージ利用料金（複数チャージチケット利用できるので合計値）
     */
    private Integer usedChargePrice;

    /**
     * レシート番号
     */
    private String receiptNo;

    /**
     * メモ
     */
    private String salMemo;

    /**
     * サービスごとのインデックス
     */
    private Integer serviceIdx;

    /**
     * サービス詳細ごとのインデックス
     */
    private Integer serviceDtlIdx;

    /**
     * サービスごとの最初の行判定
     */
    private boolean serviceFirstRow;

    /**
     * サービスの数
     */
    private Integer serviceCnt;

    /**
     * 割引額(フォーマット文字列)
     */
    private String fmtDiscountPrice;

    /**
     * 割引額
     */
    private Integer discountPrice;

	/**
	 * 施術履歴用 画面表示 施術スタッフリスト
	 * キー
	 * tantouSex;
	 * tantouName;
	 * tantouNameCut;
	 * tantouId;
	 */
	private List<HashMap<String, String>> staffList;

    /**
     * クローン
     */
    public SalesHistoryDto clone() {
    	SalesHistoryDto dt = new SalesHistoryDto();
    	dt.companyCd = this.companyCd;
    	dt.officeCd = this.officeCd;
    	dt.termId = this.termId;
    	dt.salesNo = this.salesNo;
		dt.salSalesDate = this.salSalesDate;
		dt.ofName = this.ofName;
		dt.sadGoodsName = this.sadGoodsName;
		dt.courseTickets = this.courseTickets;
		dt.salHaUserName = this.salHaUserName;
		dt.salPrice = this.salPrice;
		dt.salSaleProceeds = this.salSaleProceeds;
		dt.usedChargePrice = this.usedChargePrice;
		dt.receiptNo = this.receiptNo;
		dt.salMemo = this.salMemo;
		dt.serviceIdx = this.serviceIdx;
		dt.serviceDtlIdx = this.serviceDtlIdx;
		dt.cutSalHaUserName = this.cutSalHaUserName;
		dt.serviceFirstRow = this.serviceFirstRow;
		dt.serviceCnt = this.serviceCnt;
		dt.discountPrice = this.discountPrice;
		dt.fmtDiscountPrice = this.fmtDiscountPrice;
		dt.salOpenDate = this.salOpenDate;
		return dt;
	}

	/**
	 * @return salSalesDate
	 */
	public Timestamp getSalSalesDate() {
		return salSalesDate;
	}

	/**
	 * @param salSalesDate セットする salSalesDate
	 */
	public void setSalSalesDate(Timestamp salSalesDate) {
		this.salSalesDate = salSalesDate;
	}

	/**
	 * @return ofName
	 */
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
	 * @return sadGoodsName
	 */
	public String getSadGoodsName() {
		return sadGoodsName;
	}

	/**
	 * @param sadGoodsName セットする sadGoodsName
	 */
	public void setSadGoodsName(String sadGoodsName) {
		this.sadGoodsName = sadGoodsName;
	}

	/**
	 * @return courseTickets
	 */
	public String getCourseTickets() {
		return courseTickets;
	}

	/**
	 * @param courseTickets セットする courseTickets
	 */
	public void setCourseTickets(String courseTickets) {
		this.courseTickets = courseTickets;
	}

	/**
	 * @return salHaUserName
	 */
	public String getSalHaUserName() {
		return salHaUserName;
	}

	/**
	 * @param salHaUserName セットする salHaUserName
	 */
	public void setSalHaUserName(String salHaUserName) {
		this.salHaUserName = salHaUserName;
	}

	/**
	 * @return salPrice
	 */
	public Integer getSalPrice() {
		return salPrice;
	}

	/**
	 * @param salPrice セットする salPrice
	 */
	public void setSalPrice(Integer salPrice) {
		this.salPrice = salPrice;
	}

	/**
	 * @return usedChargePrice
	 */
	public Integer getUsedChargePrice() {
		return usedChargePrice;
	}

	/**
	 * @param usedChargePrice セットする usedChargePrice
	 */
	public void setUsedChargePrice(Integer usedChargePrice) {
		this.usedChargePrice = usedChargePrice;
	}

	/**
	 * @return receiptNo
	 */
	public String getReceiptNo() {
		return receiptNo;
	}

	/**
	 * @param receiptNo セットする receiptNo
	 */
	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}

	/**
	 * @return serviceIdx
	 */
	public Integer getServiceIdx() {
		return serviceIdx;
	}

	/**
	 * @param serviceIdx セットする serviceIdx
	 */
	public void setServiceIdx(Integer serviceIdx) {
		this.serviceIdx = serviceIdx;
	}

	/**
	 * @return cutSalHaUserName
	 */
	public String getCutSalHaUserName() {
		return cutSalHaUserName;
	}

	/**
	 * @param cutSalHaUserName セットする cutSalHaUserName
	 */
	public void setCutSalHaUserName(String cutSalHaUserName) {
		this.cutSalHaUserName = cutSalHaUserName;
	}

	/**
	 * @return serviceFirstRow
	 */
	public boolean isServiceFirstRow() {
		return serviceFirstRow;
	}

	/**
	 * @param serviceFirstRow セットする serviceFirstRow
	 */
	public void setServiceFirstRow(boolean serviceFirstRow) {
		this.serviceFirstRow = serviceFirstRow;
	}

	/**
	 * @return serviceCnt
	 */
	public Integer getServiceCnt() {
		return serviceCnt;
	}

	/**
	 * @param serviceCnt セットする serviceCnt
	 */
	public void setServiceCnt(Integer serviceCnt) {
		this.serviceCnt = serviceCnt;
	}

	/**
	 * @return serviceDtlIdx
	 */
	public Integer getServiceDtlIdx() {
		return serviceDtlIdx;
	}

	/**
	 * @param serviceDtlIdx セットする serviceDtlIdx
	 */
	public void setServiceDtlIdx(Integer serviceDtlIdx) {
		this.serviceDtlIdx = serviceDtlIdx;
	}

	/**
	 * @return companyCd
	 */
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
	 * @return salMemo
	 */
	public String getSalMemo() {
		return salMemo;
	}

	/**
	 * @param salMemo セットする salMemo
	 */
	public void setSalMemo(String salMemo) {
		this.salMemo = salMemo;
	}

	/**
	 * @return salSaleProceeds
	 */
	public String getSalSaleProceeds() {
		return salSaleProceeds;
	}

	/**
	 * @param salSaleProceeds セットする salSaleProceeds
	 */
	public void setSalSaleProceeds(String salSaleProceeds) {
		this.salSaleProceeds = salSaleProceeds;
	}

	/**
	 * @return fmtDiscountPrice
	 */
	public String getFmtDiscountPrice() {
		return fmtDiscountPrice;
	}

	/**
	 * @param fmtDiscountPrice セットする fmtDiscountPrice
	 */
	public void setFmtDiscountPrice(String fmtDiscountPrice) {
		this.fmtDiscountPrice = fmtDiscountPrice;
	}

	/**
	 * @param discountPrice セットする discountPrice
	 */
	public void setDiscountPrice(Integer discountPrice) {
		this.discountPrice = discountPrice;
	}

	/**
	 * @return discountPrice
	 */
	public Integer getDiscountPrice() {
		return discountPrice;
	}

	/**
	 * @return fmtSalPrice
	 */
	public String getFmtSalPrice() {
		return fmtSalPrice;
	}

	/**
	 * @param fmtSalPrice セットする fmtSalPrice
	 */
	public void setFmtSalPrice(String fmtSalPrice) {
		this.fmtSalPrice = fmtSalPrice;
	}

	/**
	 * @return salOpenDate
	 */
	public Date getSalOpenDate() {
		return salOpenDate;
	}

	/**
	 * @param salOpenDate セットする salOpenDate
	 */
	public void setSalOpenDate(Date salOpenDate) {
		this.salOpenDate = salOpenDate;
	}

	/**
	 * @return staffList
	 */
	public List<HashMap<String, String>> getStaffList() {
		return staffList;
	}

	/**
	 * @param staffList セットする staffList
	 */
	public void setStaffList(List<HashMap<String, String>> staffList) {
		this.staffList = staffList;
	}


}
