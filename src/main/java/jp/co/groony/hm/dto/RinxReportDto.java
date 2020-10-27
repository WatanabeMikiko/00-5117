package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;

/**
 * RINX様向け専用帳票データDTO
 * @author t.kitagawa
 */
public class RinxReportDto implements Serializable, Comparable<RinxReportDto> {

	/** serialVersionUID */
	private static final long serialVersionUID = -6141211295038804494L;

	/** 会社コード */
	private Integer companyCd;

	/** 店舗コード */
	private Integer officeCd;

	/** 端末ID */
	private String termId;

	/** レシート番号 */
	private Integer salesNo;

	/** 売上明細番号 */
	private Integer salesDetailsNo;

	/** 売上営業日 */
	private Date openDate;

	/** 契約日 */
	private Date contractDate;

	/** 会員番号 */
	private String kaiinNo;

	/** 顧客名 */
	private String kyaName;

	/** 商品ID */
	private String goodsId;

	/** 商品名 */
	private String goodsName;

	/** 担当者ID */
	private String haUserId;

	/** 担当者名 */
	private String haUserName;

	/** 売上金額 */
	private Integer saleProceeds;

	/** 売上金額[現金] */
	private Integer saleProceedsCash;

	/** 売上金額[クレジット] */
	private Integer saleProceedsCredit;

	/** 売上金額[金券] */
	private Integer saleProceedsTicket;

	/** 売上金額[売掛金] */
	private Integer saleProceedsReceivable;

	/** 項目区分 */
	private String koumokuKbn;

	/** 項目区分名称 */
	private String koumokuKbnName;

	/** 表示順(0:現金, 1:クレジットカード・電子マネー, 2:商品券) */
	private Integer dispOrder;

	/** 表示順(金種ごとの表示順) */
	private Integer typeOrder;

	/** 会計単位で使用したクレジットカード・電子マネーの数、または商品券の枚数 */
	private Integer typeCount;

	/** お役立ちフラグ */
	private Boolean usefulFlag;

	/** 紹介フラグ */
	private Boolean introductionFlag;

	/** 来店動機 */
	private String officeVisitDouki;

	/** 来店回数 */
	private Integer officeVisitCnt;

	/** チケット状況区分 */
	private Integer salesTicketsKbn;

	/** 入金 */
	private Integer payment;

	/** 連番 */
	private Integer rowNo;

	/** 売掛金入金 */
	private Integer receivablePayment;

	/** 追加総額 */
	private Integer addAmount;

	/** 追加件数 */
	private Integer addCount;

	/** 目標金額 */
	private Integer objectivesProceeds;

	/** 目標まで */
	private Integer untilObjectivesProceeds;

	/** 担当者別新規単価 */
	private Integer haUserNewUnitPrice;

	/** 売上金額合計 */
	private Integer totalSaleProceeds;

	/** 売上金額[売掛金]合計 */
	private Integer totalSaleProceedsReceivable;

	/** 入金区分：種別 */
	private String paymentType;

	/** 入金区分：種別名称 */
	private String paymentTypeName;

	/** 入金区分 */
	private String paymentKbn;

	/** 入金区分名称 */
	private String paymentKbnName;

	/** 追加総額合計 */
	private Long addAmountTotal;

	/** 追加件数合計 */
	private Integer addCountTotal;

	/** 目標金額合計 */
	private Long objectivesProceedsTotal;

	/** 目標まで合計 */
	private Long untilObjectivesProceedsTotal;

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
	 * @return salesDetailsNo
	 */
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
	 * @return openDate
	 */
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
	 * @return contractDate
	 */
	public Date getContractDate() {
		return contractDate;
	}

	/**
	 * @param contractDate セットする contractDate
	 */
	public void setContractDate(Date contractDate) {
		this.contractDate = contractDate;
	}

	/**
	 * @return kaiinNo
	 */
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
	 * @return kyaName
	 */
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName セットする kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return goodsId
	 */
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
	 * @return haUserId
	 */
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId セットする haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return haUserName
	 */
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
	 * @return saleProceeds
	 */
	public Integer getSaleProceeds() {
		return saleProceeds;
	}

	/**
	 * @param saleProceeds セットする saleProceeds
	 */
	public void setSaleProceeds(Integer saleProceeds) {
		this.saleProceeds = saleProceeds;
	}

	/**
	 * @return saleProceedsCash
	 */
	public Integer getSaleProceedsCash() {
		return saleProceedsCash;
	}

	/**
	 * @param saleProceedsCash セットする saleProceedsCash
	 */
	public void setSaleProceedsCash(Integer saleProceedsCash) {
		this.saleProceedsCash = saleProceedsCash;
	}

	/**
	 * @return saleProceedsCredit
	 */
	public Integer getSaleProceedsCredit() {
		return saleProceedsCredit;
	}

	/**
	 * @param saleProceedsCredit セットする saleProceedsCredit
	 */
	public void setSaleProceedsCredit(Integer saleProceedsCredit) {
		this.saleProceedsCredit = saleProceedsCredit;
	}

	/**
	 * @return saleProceedsTicket
	 */
	public Integer getSaleProceedsTicket() {
		return saleProceedsTicket;
	}

	/**
	 * @param saleProceedsTicket セットする saleProceedsTicket
	 */
	public void setSaleProceedsTicket(Integer saleProceedsTicket) {
		this.saleProceedsTicket = saleProceedsTicket;
	}

	/**
	 * @return saleProceedsReceivable
	 */
	public Integer getSaleProceedsReceivable() {
		return saleProceedsReceivable;
	}

	/**
	 * @param saleProceedsReceivable セットする saleProceedsReceivable
	 */
	public void setSaleProceedsReceivable(Integer saleProceedsReceivable) {
		this.saleProceedsReceivable = saleProceedsReceivable;
	}

	/**
	 * @return koumokuKbn
	 */
	public String getKoumokuKbn() {
		return koumokuKbn;
	}

	/**
	 * @param koumokuKbn セットする koumokuKbn
	 */
	public void setKoumokuKbn(String koumokuKbn) {
		this.koumokuKbn = koumokuKbn;
	}

	/**
	 * @return koumokuKbnName
	 */
	public String getKoumokuKbnName() {
		return koumokuKbnName;
	}

	/**
	 * @param koumokuKbnName セットする koumokuKbnName
	 */
	public void setKoumokuKbnName(String koumokuKbnName) {
		this.koumokuKbnName = koumokuKbnName;
	}

	/**
	 * @return dispOrder
	 */
	public Integer getDispOrder() {
		return dispOrder;
	}

	/**
	 * @param dispOrder セットする dispOrder
	 */
	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

	/**
	 * @return typeOrder
	 */
	public Integer getTypeOrder() {
		return typeOrder;
	}

	/**
	 * @param typeOrder セットする typeOrder
	 */
	public void setTypeOrder(Integer typeOrder) {
		this.typeOrder = typeOrder;
	}

	/**
	 * @return typeCount
	 */
	public Integer getTypeCount() {
		return typeCount;
	}

	/**
	 * @param typeCount セットする typeCount
	 */
	public void setTypeCount(Integer typeCount) {
		this.typeCount = typeCount;
	}

	/**
	 * @return paymentType
	 */
	public String getPaymentType() {
		return paymentType;
	}

	/**
	 * @param paymentType セットする paymentType
	 */
	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}

	/**
	 * @return paymentTypeName
	 */
	public String getPaymentTypeName() {
		return paymentTypeName;
	}

	/**
	 * @param paymentTypeName セットする paymentTypeName
	 */
	public void setPaymentTypeName(String paymentTypeName) {
		this.paymentTypeName = paymentTypeName;
	}

	/**
	 * @return paymentKbn
	 */
	public String getPaymentKbn() {
		return paymentKbn;
	}

	/**
	 * @param paymentKbn セットする paymentKbn
	 */
	public void setPaymentKbn(String paymentKbn) {
		this.paymentKbn = paymentKbn;
	}

	/**
	 * @return paymentKbnName
	 */
	public String getPaymentKbnName() {
		return paymentKbnName;
	}

	/**
	 * @param paymentKbnName セットする paymentKbnName
	 */
	public void setPaymentKbnName(String paymentKbnName) {
		this.paymentKbnName = paymentKbnName;
	}

	/**
	 * @return usefulFlag
	 */
	public Boolean getUsefulFlag() {
		return usefulFlag;
	}

	/**
	 * @param usefulFlag セットする usefulFlag
	 */
	public void setUsefulFlag(Boolean usefulFlag) {
		this.usefulFlag = usefulFlag;
	}

	/**
	 * @return introductionFlag
	 */
	public Boolean getIntroductionFlag() {
		return introductionFlag;
	}

	/**
	 * @param introductionFlag セットする introductionFlag
	 */
	public void setIntroductionFlag(Boolean introductionFlag) {
		this.introductionFlag = introductionFlag;
	}

	/**
	 * @return officeVisitDouki
	 */
	public String getOfficeVisitDouki() {
		return officeVisitDouki;
	}

	/**
	 * @param officeVisitDouki セットする officeVisitDouki
	 */
	public void setOfficeVisitDouki(String officeVisitDouki) {
		this.officeVisitDouki = officeVisitDouki;
	}

	/**
	 * @return officeVisitCnt
	 */
	public Integer getOfficeVisitCnt() {
		return officeVisitCnt;
	}

	/**
	 * @param officeVisitCnt セットする officeVisitCnt
	 */
	public void setOfficeVisitCnt(Integer officeVisitCnt) {
		this.officeVisitCnt = officeVisitCnt;
	}

	/**
	 * @return salesTicketsKbn
	 */
	public Integer getSalesTicketsKbn() {
		return salesTicketsKbn;
	}

	/**
	 * @param salesTicketsKbn セットする salesTicketsKbn
	 */
	public void setSalesTicketsKbn(Integer salesTicketsKbn) {
		this.salesTicketsKbn = salesTicketsKbn;
	}

	/**
	 * @return payment
	 */
	public Integer getPayment() {
		return payment;
	}

	/**
	 * @param payment セットする payment
	 */
	public void setPayment(Integer payment) {
		this.payment = payment;
	}

	/**
	 * @return rowNo
	 */
	public Integer getRowNo() {
		return rowNo;
	}

	/**
	 * @param rowNo セットする rowNo
	 */
	public void setRowNo(Integer rowNo) {
		this.rowNo = rowNo;
	}

	/**
	 * @return receivablePayment
	 */
	public Integer getReceivablePayment() {
		return receivablePayment;
	}

	/**
	 * @param receivablePayment セットする receivablePayment
	 */
	public void setReceivablePayment(Integer receivablePayment) {
		this.receivablePayment = receivablePayment;
	}

	/**
	 * @return addAmount
	 */
	public Integer getAddAmount() {
		return addAmount;
	}

	/**
	 * @param addAmount セットする addAmount
	 */
	public void setAddAmount(Integer addAmount) {
		this.addAmount = addAmount;
	}

	/**
	 * @return getAddCount
	 */
	public Integer getAddCount() {
		return addCount;
	}

	/**
	 * @param addCount セットする addCount
	 */
	public void setAddCount(Integer addCount) {
		this.addCount = addCount;
	}

	/**
	 * @return objectivesProceeds
	 */
	public Integer getObjectivesProceeds() {
		return objectivesProceeds;
	}

	/**
	 * @param objectivesProceeds セットする objectivesProceeds
	 */
	public void setObjectivesProceeds(Integer objectivesProceeds) {
		this.objectivesProceeds = objectivesProceeds;
	}

	/**
	 * @return untilObjectivesProceeds
	 */
	public Integer getUntilObjectivesProceeds() {
		return untilObjectivesProceeds;
	}

	/**
	 * @param untilObjectivesProceeds セットする untilObjectivesProceeds
	 */
	public void setUntilObjectivesProceeds(Integer untilObjectivesProceeds) {
		this.untilObjectivesProceeds = untilObjectivesProceeds;
	}

	/**
	 * @return addAmountTotal
	 */
	public Long getaddAmountTotal() {
		return addAmountTotal;
	}

	/**
	 * @param addAmountTotal セットする addAmountTotals
	 */
	public void setAddAmountTotal(Long addAmountTotal) {
		this.addAmountTotal = addAmountTotal;
	}

	/**
	 * @return addCountTotal
	 */
	public Integer getAddCountTotal() {
		return addCountTotal;
	}

	/**
	 * @param addCountTotal セットする addCountTotal
	 */
	public void setAddCountTotal(Integer addCountTotal) {
		this.addCountTotal = addCountTotal;
	}

	/**
	 * @return objectivesProceedsTotal
	 */
	public Long getObjectivesProceedsTotal() {
		return objectivesProceedsTotal;
	}

	/**
	 * @param objectivesProceedsTotal セットする objectivesProceedsTotal
	 */
	public void setObjectivesProceedsTotal(Long objectivesProceedsTotal) {
		this.objectivesProceedsTotal = objectivesProceedsTotal;
	}

	/**
	 * @return untilObjectivesProceedsTotal
	 */
	public Long getUntilObjectivesProceedsTotal() {
		return untilObjectivesProceedsTotal;
	}

	/**
	 * @param untilObjectivesProceedsTotal セットする untilObjectivesProceedsTotal
	 */
	public void setUntilObjectivesProceedsTotal(Long untilObjectivesProceedsTotal) {
		this.untilObjectivesProceedsTotal = untilObjectivesProceedsTotal;
	}


	/**
	 * RINX様向け専用帳票データDTOの金額項目同士を加算する
	 * @param o
	 */
	public void add(RinxReportDto o) {
		if (o == null) return;
		this.saleProceeds           = add(this.saleProceeds          , o.saleProceeds);
		this.saleProceedsCash       = add(this.saleProceedsCash      , o.saleProceedsCash);
		this.saleProceedsCredit     = add(this.saleProceedsCredit    , o.saleProceedsCredit);
		this.saleProceedsTicket     = add(this.saleProceedsTicket    , o.saleProceedsTicket);
		this.saleProceedsReceivable = add(this.saleProceedsReceivable, o.saleProceedsReceivable);
		return;
	}

	/**
	 * Integer 同士の加算を行う
	 * @param o1 加算されるオブジェクト
	 * @param o2 加算するオブジェクト
	 * @return 加算結果
	 */
	private Integer add(Integer o1, Integer o2) {
		Integer a = (o1 == null) ? 0 : o1;
		Integer b = (o2 == null) ? 0 : o2;
		return a + b;
	}

	/**
	 * RINX様向け専用帳票データDTOの金額項目同士を減算する
	 * @param o
	 */
	public void sub(RinxReportDto o) {
		if (o == null) return;
		this.saleProceeds           = sub(this.saleProceeds          , o.saleProceeds);
		this.saleProceedsCash       = sub(this.saleProceedsCash      , o.saleProceedsCash);
		this.saleProceedsCredit     = sub(this.saleProceedsCredit    , o.saleProceedsCredit);
		this.saleProceedsTicket     = sub(this.saleProceedsTicket    , o.saleProceedsTicket);
		this.saleProceedsReceivable = sub(this.saleProceedsReceivable, o.saleProceedsReceivable);
		return;
	}

	/**
	 * Integer 同士の減算を行う
	 * @param o1 減算されるオブジェクト
	 * @param o2 減算するオブジェクト
	 * @return 減算結果
	 */
	private Integer sub(Integer o1, Integer o2) {
		Integer a = (o1 == null) ? 0 : o1;
		Integer b = (o2 == null) ? 0 : o2;
		return a - b;
	}

	public Integer getHaUserNewUnitPrice() {
		return haUserNewUnitPrice;
	}

	public void setHaUserNewUnitPrice(Integer haUserNewUnitPrice) {
		this.haUserNewUnitPrice = haUserNewUnitPrice;
	}

	public Integer getTotalSaleProceeds() {
		return totalSaleProceeds;
	}

	public void setTotalSaleProceeds(Integer totalSaleProceeds) {
		this.totalSaleProceeds = totalSaleProceeds;
	}

	public Integer getTotalSaleProceedsReceivable() {
		return totalSaleProceedsReceivable;
	}

	public void setTotalSaleProceedsReceivable(Integer totalSaleProceedsReceivable) {
		this.totalSaleProceedsReceivable = totalSaleProceedsReceivable;
	}

	public Integer getUsefulFlagDisp() {
		if (this.usefulFlag == null) return null;
		return (this.usefulFlag) ? 1 : 0;
	}

	public void setUsefulFlagDisp(Integer usefulFlagDisp) {
		if (usefulFlagDisp == null) this.usefulFlag = null;
		else this.usefulFlag = (usefulFlagDisp == 1) ? true : false;
	}

	/**
	 *
	 */
	public int compareTo(RinxReportDto o) {
		if (this.kyaName != null || o.getKyaName() != null) {
			if (this.kyaName != null && o.getKyaName() == null) return 1;
			if (this.kyaName == null && o.getKyaName() != null) return -1;
			if (!this.kyaName.equals(o.getKyaName()))     return this.kyaName.compareTo(o.getKyaName());
		}
		String a = (this.koumokuKbn   == null) ? "zz" : this.koumokuKbn;
		String b = (o.getKoumokuKbn() == null) ? "zz" : o.getKoumokuKbn();
		if (!a.equals(b)) return a.compareTo(b);
		if (!this.dispOrder.equals(o.getDispOrder())) return this.dispOrder.compareTo(o.getDispOrder());
		if (!this.typeOrder.equals(o.getTypeOrder())) return this.typeOrder.compareTo(o.getTypeOrder());
		return this.paymentKbn.compareTo(o.getPaymentKbn());
	}

	public boolean equals(Object o) {
		if (o instanceof RinxReportDto) return (compareTo((RinxReportDto)o) == 0);
		return false;
	}

	public RinxReportDto cloneBaseInfo() {
		RinxReportDto result = new RinxReportDto();
		result.setCompanyCd(this.getCompanyCd());
		result.setOfficeCd(this.getOfficeCd());
		result.setTermId(this.getTermId());
		result.setSalesNo(this.getSalesNo());
		result.setKaiinNo(this.getKaiinNo());
		result.setKyaName(this.getKyaName());
		result.setKoumokuKbn(this.getKoumokuKbn());
		result.setKoumokuKbnName(this.getKoumokuKbnName());
		result.setDispOrder(this.getDispOrder());
		result.setTypeOrder(this.getTypeOrder());
		result.setPaymentKbn(this.getPaymentKbn());
		result.setPaymentKbnName(this.getPaymentKbnName());
		result.setPaymentType(this.getPaymentType());
		result.setPaymentTypeName(this.getPaymentTypeName());
		result.setUsefulFlag(this.getUsefulFlag());
		return result;
	}
}
