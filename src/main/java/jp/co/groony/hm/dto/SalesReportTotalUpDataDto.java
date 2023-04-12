/**
 * 集計帳票
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 集計帳票 会計ごとデータ用 Dto
 *
 * @author abe
 */
public class SalesReportTotalUpDataDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3320366667412954655L;

	public static class TaxGroupDataDto implements Serializable {
		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = -7819278403393757844L;
		/**
		 * 税率表示文字
		 */
		public String taxName = "";
		/**
		 * 税率
		 */
		public Float taxRate;
		/**
		 * 売上
		 */
		public Long salesProceeds;
		/**
		 * 税金
		 */
		public Long salesTax;

		/**
		 * @return taxName
		 */
		public String getTaxName() {
			return this.taxName;
		}
		/**
		 * @param taxName セットする taxName
		 */
		public void setTaxName(String taxName) {
			this.taxName = taxName;
		}

		/**
		 * @return taxRate
		 */
		public Float getTaxRate() {
			return this.taxRate;
		}
		/**
		 * @param taxRate セットする taxRate
		 */
		public void setTaxRate(Float taxRate) {
			this.taxRate = taxRate;
			if (taxRate == 0) {
				this.setTaxName("非課税");
			} else {
				this.setTaxName(taxRate + "%対象");
			}
		}

		/**
		 * @return taxRate
		 */
		public Long getSalesProceeds() {
			return this.salesProceeds;
		}
		/**
		 * @param taxRate セットする taxRate
		 */
		public void setSalesProceeds(Long salesProceeds) {
			this.salesProceeds = salesProceeds;
		}

		/**
		 * @return taxRate
		 */
		public Long getSalesTax() {
			return this.salesTax;
		}
		/**
		 * @param taxRate セットする taxRate
		 */
		public void setSalesTax(Long salesTax) {
			this.salesTax = salesTax;
		}

	}

	/**
	 * 指名
	 */
	public static final String SAL_NOMINATE = "指名";
	/**
	 * フリー
	 */
	public static final String SAL_NOMINATE_FREE = "フリー";
	/**
	 * 指名/フリー以外(社販)
	 */
	public static final String SAL_NOMINATE_OTHER = "－";

	/**
	 * 会社コード
	 */
	private Integer company_cd;
	/**
	 * オフィスコード
	 */
	private Integer office_cd;
	/**
	 * 端末ID
	 */
	private String sal_term_id;
	/**
	 * 売上No
	 */
	private Integer sales_no;
	/**
	 * 店舗名
	 */
	private String of_name;
	/**
	 * 売上日時
	 */
	private Timestamp sal_sales_date;
	/**
	 * 売上営業日
	 */
	private Date sal_open_date;
	/**
	 * 会員番号
	 */
	private String sal_kaiin_no;
	/**
	 * 顧客名
	 */
	private String kya_name;
	/**
	 * 初回来店日
	 */
	private Date fv_open_date;
	/**
	 * 社販
	 */
	private Boolean sal_company_sales_flag;
	/**
	 * 担当者
	 */
	private String sal_ha_user_name;
	/**
	 * 指名フラグ
	 */
	private Boolean sal_nominate_flg;
	/**
	 * 指名/フリー
	 */
	private String sal_nominate_flg_name;
	/**
	 * 施術時間
	 */
	private Long sal_working_mins;
	/**
	 * 商品合計金額
	 */
	private Long sal_goods_discount_subtotal;
	/**
	 * 売上小計
	 */
	private Long sal_subtotal;
	/**
	 * 送料
	 */
	private Long salPostage;
	/**
	 * 手数料
	 */
	private Long salSettlementFee;
	/**
	 * 総割引額
	 */
	private Long sal_discount_all;
	/**
	 * 利用ポイント
	 */
	private Long sal_use_point;
	/**
	 * 売上金額
	 */
	private Long sal_sale_proceeds;
	/**
	 * 消費税額
	 */
	private Long sal_consumption_tax;
	/**
	 * 売上金額[現金]
	 */
	private Long sal_sale_proceeds_cash;
	/**
	 * 売上金額[クレジット]
	 */
	private Long sal_sale_proceeds_credit;
	/**
	 * 売上金額[金券]
	 */
	private Long sal_sale_proceeds_ticket;
	/**
	 * 売上金額[売掛金]
	 */
	private Long sal_sale_proceeds_receivable;
	/**
	 * 月会費利用
	 */
	private Long sal_monthly_used;
	/**
	 * コースチケット利用
	 */
	private Long sal_course_used;
	/**
	 * 利用チャージ
	 */
	private Long sal_use_charge;
	/**
	 * 売上金額[非課税商品券売上]
	 */
	private Long sal_sale_proceeds_taxfree;
	/**
	 * レジ担当
	 */
	private String reg_user_name;
	/**
	 * 組客のレシート番号
	 */
	private Integer sal_group_sales_no;
	/**
	 * 売上金額[利用チャージ]
	 */
	private Long sale_proceeds_charge;

	/**
	 * 商品 List
	 */
	private List<SalesReportTotalUpGoodsDto> salReportTotalUpGoodsDtoItems;

	/**
	 * 税金種別 List
	 */
	private List<TaxGroupDataDto> taxGroupDataDtoItems = new ArrayList<TaxGroupDataDto>();

	// 前受け機能対応にて追加（項目追加）
	/**
	 * 前受け金（非DB項目）
	 */
	private Integer sal_deposit;

	/**
	 * 組番号
	 */
	private Integer salGroupNo;
	/**
	 * 組客支払者会員番号
	 */
	private String salKumikyakuPayerKaiinNo;
	/**
	 * 合算回数
	 */
	private Integer salCombineAddCount;
	/**
	 * クレジット合算回数
	 */
	private Integer salCombineRenewCount;
	/**
	 * 合算会計回数（予約テーブル）
	 */
	private Integer rsvSalesCombineCnt;

	/**
	 * 返品元レシート番号
	 */
	private Integer salReturnedResheetNo;

	/**
	 * 返品元オフィスコード
	 */
	private Integer salReturnedOfficeCd;

	/**
	 * 返品元端末ID
	 */
	private String salReturnedTermId;

	/**
	 * 解約販売済月会費番号
	 */
	private Integer cancelSalesmonthlyTicketsNo;
	/**
	 * 解約販売済コースチケット番号
	 */
	private Integer cancelSalesCourseTicketsNo;

	/**
	 * 解約販売済チャージチケット番号
	 */
	private Integer cancelSalesChargeTicketsNo;


	/**
	 * 売掛金入金レシート番号
	 */
	private String accountsReceivableResheetNo;

	/**
	 * 税率グループ  総売上額
	 */
	private Map<String, List<Long>> taxGroupSales = new HashMap<String, List<Long>>();

	/**
	 * 公開会員番号
	 */
	private String kya_public_kaiin_no;

	/**
	 * @return company_cd
	 */
	public Integer getCompany_cd() {
		return company_cd;
	}
	/**
	 * @param company_cd 設定する
	 */
	public void setCompany_cd(Integer company_cd) {
		this.company_cd = company_cd;
	}

	/**
	 * @return office_cd
	 */
	public Integer getOffice_cd() {
		return office_cd;
	}
	/**
	 * @param office_cd 設定する
	 */
	public void setOffice_cd(Integer office_cd) {
		this.office_cd = office_cd;
	}

	/**
	 * @return sal_term_id
	 */
	public String getSal_term_id() {
		return sal_term_id;
	}
	/**
	 * @param sal_term_id 設定する
	 */
	public void setSal_term_id(String sal_term_id) {
		this.sal_term_id = sal_term_id;
	}

	/**
	 * @return sales_no
	 */
	public Integer getSales_no() {
		return sales_no;
	}
	/**
	 * @param office_cd 設定する
	 */
	public void setSales_no(Integer sales_no) {
		this.sales_no = sales_no;
	}

	/**
	 * @return of_name
	 */
	public String getOf_name() {
		return of_name;
	}
	/**
	 * @param of_name 設定する
	 */
	public void setOf_name(String of_name) {
		this.of_name = of_name;
	}

	/**
	 * @return sal_sales_date
	 */
	public Timestamp getSal_sales_date() {
		return sal_sales_date;
	}
	/**
	 * @param sal_sales_date 設定する
	 */
	public void setSal_sales_date(Timestamp sal_sales_date) {
		this.sal_sales_date = sal_sales_date;
	}

	/**
	 * @return sal_open_date
	 */
	public Date getSal_open_date() {
		return sal_open_date;
	}
	/**
	 * @param sal_open_date セットする sal_open_date
	 */
	public void setSal_open_date(Date sal_open_date) {
		this.sal_open_date = sal_open_date;
	}

	/**
	 * @return sal_kaiin_no
	 */
	public String getSal_kaiin_no() {
		return sal_kaiin_no;
	}
	/**
	 * @param sal_kaiin_no 設定する
	 */
	public void setSal_kaiin_no(String sal_kaiin_no) {
		this.sal_kaiin_no = sal_kaiin_no;
	}

	/**
	 * @return kya_name
	 */
	public String getKya_name() {
		return kya_name;
	}
	/**
	 * @param kya_name 設定する
	 */
	public void setKya_name(String kya_name) {
		this.kya_name = kya_name;
	}

	/**
	 * @return sal_company_sales_flag
	 */
	public Boolean getSal_company_sales_flag() {
		return sal_company_sales_flag;
	}
	/**
	 * @param sal_company_sales_flag 設定する
	 */
	public void setSal_company_sales_flag(Boolean sal_company_sales_flag) {
		this.sal_company_sales_flag = sal_company_sales_flag;
	}

	/**
	 * @return sal_ha_user_name
	 */
	public String getSal_ha_user_name() {
		return sal_ha_user_name;
	}
	/**
	 * @param sal_ha_user_name 設定する
	 */
	public void setSal_ha_user_name(String sal_ha_user_name) {
		this.sal_ha_user_name = sal_ha_user_name;
	}

	/**
	 * @return sal_nominate_flg
	 */
	public Boolean getSal_nominate_flg() {
		return sal_nominate_flg;
	}
	/**
	 * @param sal_nominate_flg 設定する
	 */
	public void setSal_nominate_flg(Boolean sal_nominate_flg) {
		this.sal_nominate_flg = sal_nominate_flg;
	}

	/**
	 * @return sal_nominate_flg_name
	 */
	public String getSal_nominate_flg_name() {
		return sal_nominate_flg_name;
	}
	/**
	 * @param sal_nominate_flg_name 設定する
	 */
	public void setSal_nominate_flg_name(String sal_nominate_flg_name) {
		this.sal_nominate_flg_name = sal_nominate_flg_name;
	}

	/**
	 * @return sal_working_mins
	 */
	public Long getSal_working_mins() {
		return sal_working_mins;
	}
	/**
	 * @param sal_working_mins 設定する
	 */
	public void setSal_working_mins(Long sal_working_mins) {
		this.sal_working_mins = sal_working_mins;
	}

	/**
	 * @return sal_goods_discount_subtotal
	 */
	public Long getSal_goods_discount_subtotal() {
		return sal_goods_discount_subtotal;
	}
	/**
	 * @param sal_goods_discount_subtotal 設定する
	 */
	public void setSal_goods_discount_subtotal(Long sal_goods_discount_subtotal) {
		this.sal_goods_discount_subtotal = sal_goods_discount_subtotal;
	}

	/**
	 * @return sal_subtotal
	 */
	public Long getSal_subtotal() {
		return sal_subtotal;
	}
	/**
	 * @param sal_subtotal セットする sal_subtotal
	 */
	public void setSal_subtotal(Long sal_subtotal) {
		this.sal_subtotal = sal_subtotal;
	}

	/**
	 * @return sal_discount_all
	 */
	public Long getSal_discount_all() {
		return sal_discount_all;
	}
	/**
	 * @param sal_discount_all 設定する
	 */
	public void setSal_discount_all(Long sal_discount_all) {
		this.sal_discount_all = sal_discount_all;
	}

	/**
	 * @return sal_sale_proceeds
	 */
	public Long getSal_sale_proceeds() {
		return sal_sale_proceeds;
	}
	/**
	 * @param sal_sale_proceeds 設定する
	 */
	public void setSal_sale_proceeds(Long sal_sale_proceeds) {
		this.sal_sale_proceeds = sal_sale_proceeds;
	}

	/**
	 * @return sal_consumption_tax
	 */
	public Long getSal_consumption_tax() {
		return sal_consumption_tax;
	}
	/**
	 * @param sal_consumption_tax 設定する
	 */
	public void setSal_consumption_tax(Long sal_consumption_tax) {
		this.sal_consumption_tax = sal_consumption_tax;
	}


	/**
	 * @return sal_sale_proceeds_cash
	 */
	public Long getSal_sale_proceeds_cash() {
		return sal_sale_proceeds_cash;
	}
	/**
	 * @param sal_sale_proceeds_cash 設定する
	 */
	public void setSal_sale_proceeds_cash(Long sal_sale_proceeds_cash) {
		this.sal_sale_proceeds_cash = sal_sale_proceeds_cash;
	}

	/**
	 * @return sal_sale_proceeds_credit
	 */
	public Long getSal_sale_proceeds_credit() {
		return sal_sale_proceeds_credit;
	}
	/**
	 * @param sal_sale_proceeds_credit 設定する
	 */
	public void setSal_sale_proceeds_credit(Long sal_sale_proceeds_credit) {
		this.sal_sale_proceeds_credit = sal_sale_proceeds_credit;
	}

	/**
	 * @return sal_sale_proceeds_ticket
	 */
	public Long getSal_sale_proceeds_ticket() {
		return sal_sale_proceeds_ticket;
	}
	/**
	 * @param sal_sale_proceeds_ticket 設定する
	 */
	public void setSal_sale_proceeds_ticket(Long sal_sale_proceeds_ticket) {
		this.sal_sale_proceeds_ticket = sal_sale_proceeds_ticket;
	}


	/**
	 * @return sal_sale_proceeds_receivable
	 */
	public Long getSal_sale_proceeds_receivable() {
		return sal_sale_proceeds_receivable;
	}
	/**
	 * @param sal_sale_proceeds_receivable 設定する
	 */
	public void setSal_sale_proceeds_receivable(Long sal_sale_proceeds_receivable) {
		this.sal_sale_proceeds_receivable = sal_sale_proceeds_receivable;
	}

	/**
	 * @return sal_course_used
	 */
	public Long getSal_course_used() {
		return sal_course_used;
	}
	/**
	 * @param sal_course_used 設定する
	 */
	public void setSal_course_used(Long sal_course_used) {
		this.sal_course_used = sal_course_used;
	}

	/**
	 * @return sal_monthly_used
	 */
	public Long getSal_monthly_used() {
		return sal_monthly_used;
	}
	/**
	 * @param sal_monthly_used 設定する
	 */
	public void setSal_monthly_used(Long sal_monthly_used) {
		this.sal_monthly_used = sal_monthly_used;
	}
	/**
	 * @return salReportTotalUpGoodsDtoItems
	 */
	public List<SalesReportTotalUpGoodsDto> getSalReportTotalUpGoodsDtoItems() {
		return salReportTotalUpGoodsDtoItems;
	}

	/**
	 * @param salReportTotalUpGoodsDtoItems 設定する
	 */
	public void setSalReportTotalUpGoodsDtoItems(List<SalesReportTotalUpGoodsDto> salReportTotalUpGoodsDtoItems) {
		this.salReportTotalUpGoodsDtoItems = salReportTotalUpGoodsDtoItems;
	}
	/**
	 * @return salPostage
	 */
	public Long getSalPostage() {
		return salPostage;
	}
	/**
	 * @param salPostage セットする salPostage
	 */
	public void setSalPostage(Long salPostage) {
		this.salPostage = salPostage;
	}
	/**
	 * @return salSettlementFee
	 */
	public Long getSalSettlementFee() {
		return salSettlementFee;
	}
	/**
	 * @param salSettlementFee セットする salSettlementFee
	 */
	public void setSalSettlementFee(Long salSettlementFee) {
		this.salSettlementFee = salSettlementFee;
	}
	/**
	 * @param sal_use_charge セットする sal_use_charge
	 */
	public void setSal_use_charge(Long sal_use_charge) {
		this.sal_use_charge = sal_use_charge;
	}
	/**
	 * @return sal_use_charge
	 */
	public Long getSal_use_charge() {
		return sal_use_charge;
	}
	/**
	 * @param sal_sale_proceeds_taxfree セットする sal_sale_proceeds_taxfree
	 */
	public void setSal_sale_proceeds_taxfree(Long sal_sale_proceeds_taxfree) {
		this.sal_sale_proceeds_taxfree = sal_sale_proceeds_taxfree;
	}
	/**
	 * @return sal_sale_proceeds_taxfree
	 */
	public Long getSal_sale_proceeds_taxfree() {
		return sal_sale_proceeds_taxfree;
	}
	/**
	 * @param reg_user_name セットする reg_user_name
	 */
	public void setReg_user_name(String reg_user_name) {
		this.reg_user_name = reg_user_name;
	}
	/**
	 * @return reg_user_name
	 */
	public String getReg_user_name() {
		return reg_user_name;
	}
	/**
	 * @param sal_group_sales_no セットする sal_group_sales_no
	 */
	public void setSal_group_sales_no(Integer sal_group_sales_no) {
		this.sal_group_sales_no = sal_group_sales_no;
	}
	/**
	 * @return sal_group_sales_no
	 */
	public Integer getSal_group_sales_no() {
		return sal_group_sales_no;
	}

	// 前受け機能対応にて追加（項目追加）

	/**
	 * 前受け金（非DB項目） setter
	 *
	 * @param Integer
	 */
	public void setSal_deposit(Integer sal_deposit) {
		this.sal_deposit = sal_deposit;
	}

	/**
	 * 前受け金（非DB項目） getter
	 *
	 * @return Integer
	 */
	public Integer getSal_deposit() {
		return sal_deposit;
	}
	/**
	 * @return sale_proceeds_charge
	 */
	public Long getSale_proceeds_charge() {
		return sale_proceeds_charge;
	}
	/**
	 * @param sale_proceeds_charge セットする sale_proceeds_charge
	 */
	public void setSale_proceeds_charge(Long sale_proceeds_charge) {
		this.sale_proceeds_charge = sale_proceeds_charge;
	}
	/**
	 * @return salGroupNo
	 */
	public Integer getSalGroupNo() {
		return salGroupNo;
	}
	/**
	 * @param salGroupNo セットする salGroupNo
	 */
	public void setSalGroupNo(Integer salGroupNo) {
		this.salGroupNo = salGroupNo;
	}
	/**
	 * @return salKumikyakuPayerKaiinNo
	 */
	public String getSalKumikyakuPayerKaiinNo() {
		return salKumikyakuPayerKaiinNo;
	}
	/**
	 * @param salKumikyakuPayerKaiinNo セットする salKumikyakuPayerKaiinNo
	 */
	public void setSalKumikyakuPayerKaiinNo(String salKumikyakuPayerKaiinNo) {
		this.salKumikyakuPayerKaiinNo = salKumikyakuPayerKaiinNo;
	}
	/**
	 * @return salCombineAddCount
	 */
	public Integer getSalCombineAddCount() {
		return salCombineAddCount;
	}
	/**
	 * @param salCombineAddCount セットする salCombineAddCount
	 */
	public void setSalCombineAddCount(Integer salCombineAddCount) {
		this.salCombineAddCount = salCombineAddCount;
	}
	/**
	 * @return salCombineRenewCount
	 */
	public Integer getSalCombineRenewCount() {
		return salCombineRenewCount;
	}
	/**
	 * @param salCombineRenewCount セットする salCombineRenewCount
	 */
	public void setSalCombineRenewCount(Integer salCombineRenewCount) {
		this.salCombineRenewCount = salCombineRenewCount;
	}
	/**
	 * @return rsvSalesCombineCnt
	 */
	public Integer getRsvSalesCombineCnt() {
		return rsvSalesCombineCnt;
	}
	/**
	 * @param rsvSalesCombineCnt セットする rsvSalesCombineCnt
	 */
	public void setRsvSalesCombineCnt(Integer rsvSalesCombineCnt) {
		this.rsvSalesCombineCnt = rsvSalesCombineCnt;
	}
	/**
	 * @return salReturnedResheetNo
	 */
	public Integer getSalReturnedResheetNo() {
		return salReturnedResheetNo;
	}
	/**
	 * @param salReturnedResheetNo セットする salReturnedResheetNo
	 */
	public void setSalReturnedResheetNo(Integer salReturnedResheetNo) {
		this.salReturnedResheetNo = salReturnedResheetNo;
	}
	/**
	 * @return salReturnedOfficeCd
	 */
	public Integer getSalReturnedOfficeCd() {
		return salReturnedOfficeCd;
	}
	/**
	 * @param salReturnedOfficeCd セットする salReturnedOfficeCd
	 */
	public void setSalReturnedOfficeCd(Integer salReturnedOfficeCd) {
		this.salReturnedOfficeCd = salReturnedOfficeCd;
	}
	/**
	 * @return salReturnedTermId
	 */
	public String getSalReturnedTermId() {
		return salReturnedTermId;
	}
	/**
	 * @param salReturnedTermId セットする salReturnedTermId
	 */
	public void setSalReturnedTermId(String salReturnedTermId) {
		this.salReturnedTermId = salReturnedTermId;
	}
	/**
	 * @return cancelSalesCourseTicketsNo
	 */
	public Integer getCancelSalesCourseTicketsNo() {
		return cancelSalesCourseTicketsNo;
	}
	/**
	 * @param cancelSalesCourseTicketsNo セットする cancelSalesCourseTicketsNo
	 */
	public void setCancelSalesCourseTicketsNo(Integer cancelSalesCourseTicketsNo) {
		this.cancelSalesCourseTicketsNo = cancelSalesCourseTicketsNo;
	}
	/**
	 * @return cancelSalesmonthlyTicketsNo
	 */
	public Integer getCancelSalesmonthlyTicketsNo() {
		return cancelSalesmonthlyTicketsNo;
	}
	/**
	 * @param cancelSalesmonthlyTicketsNo セットする cancelSalesmonthlyTicketsNo
	 */
	public void setCancelSalesmonthlyTicketsNo(Integer cancelSalesmonthlyTicketsNo) {
		this.cancelSalesmonthlyTicketsNo = cancelSalesmonthlyTicketsNo;
	}
	/**
	 * @return cancelSalesChargeTicketsNo
	 */
	public Integer getCancelSalesChargeTicketsNo() {
		return cancelSalesChargeTicketsNo;
	}
	/**
	 * @param cancelSalesChargeTicketsNo セットする cancelSalesChargeTicketsNo
	 */
	public void setCancelSalesChargeTicketsNo(Integer cancelSalesChargeTicketsNo) {
		this.cancelSalesChargeTicketsNo = cancelSalesChargeTicketsNo;
	}
	/**
	 * @return accountsReceivableSalesNo
	 */
	public String getAccountsReceivableResheetNo() {
		return accountsReceivableResheetNo;
	}
	/**
	 * @param accountsReceivableResheetNo セットする accountsReceivableResheetNo
	 */
	public void setAccountsReceivableResheetNo(String accountsReceivableResheetNo) {
		this.accountsReceivableResheetNo = accountsReceivableResheetNo;
	}
	/**
	 * @return sal_use_point
	 */
	public Long getSal_use_point() {
		return sal_use_point;
	}
	/**
	 * @param sal_use_point セットする sal_use_point
	 */
	public void setSal_use_point(Long sal_use_point) {
		this.sal_use_point = sal_use_point;
	}

	/**
	 * @return taxGroupSales
	 */
	public Map<String, List<Long>> getTaxGroupSales() {
		return taxGroupSales;
	}
	/**
	 * @param taxGroupSales セットする taxGroupSales
	 */
	public void setTaxGroupSales(Map<String, List<Long>> taxGroupSales) {
		this.taxGroupSales = taxGroupSales;
	}
	/**
	 * @param taxRate , tax, proceeds
	 */
	public void addTaxGroupSalesTax(String taxRate, Long tax) {
		if (this.taxGroupSales.get(taxRate) == null) {
			initTaxGroupSalesMap(taxRate);
		}
		this.taxGroupSales.get(taxRate).set(0, this.taxGroupSales.get(taxRate).get(0) +tax);
	}
	public void addTaxGroupSalesProceeds(String taxRate, Long proceeds) {
		if (this.taxGroupSales.get(taxRate) == null) {
			initTaxGroupSalesMap(taxRate);
		}
		this.taxGroupSales.get(taxRate).set(1, this.taxGroupSales.get(taxRate).get(1) +proceeds);
	}

	public void initTaxGroupSalesMap(String taxRate) {
	    List<Long> initList = new ArrayList<Long>();
	    initList.add(new Long(0));
	    initList.add(new Long(0));

	    this.taxGroupSales.put(taxRate, initList);
	}
	/**
	 * @return taxGroupDataDtoItems
	 */
	public List<TaxGroupDataDto> getTaxGroupDataDtoItems() {
		return taxGroupDataDtoItems;
	}

	/**
	 * @param taxGroupDataDtoItems 設定する
	 */
	public void setTaxGroupDataDtoItems(List<TaxGroupDataDto> taxGroupDataDtoItems) {
		this.taxGroupDataDtoItems = taxGroupDataDtoItems;
	}


	/**
	 * @param Sort Class
	 */
	class SortByTaxRate implements Comparator<TaxGroupDataDto>
	{
	    // Used for sorting in ascending order of
	    // roll number
	    public int compare(TaxGroupDataDto a, TaxGroupDataDto b)
	    {
	    	if (a.getTaxRate() < b.getTaxRate()) {
	    		return 1;
	    	} else if (a.getTaxRate() < b.getTaxRate()) {
	    		return -1;
	    	} else {
	    		return 0;
	    	}
	    }
	}

	/**
	 * @param taxGroupDataDtoItems Sortする
	 */
	public void sortTaxGroupDataDtoItemsByTaxRate() {
		this.taxGroupDataDtoItems = new ArrayList<TaxGroupDataDto>();

		for(String key : this.taxGroupSales.keySet()) {
			TaxGroupDataDto taxGroupDataDto = new TaxGroupDataDto();
			taxGroupDataDto.setTaxRate(Float.parseFloat(key));
			taxGroupDataDto.setSalesTax(this.taxGroupSales.get(key).get(0));
			taxGroupDataDto.setSalesProceeds(this.taxGroupSales.get(key).get(1));
			this.taxGroupDataDtoItems.add(taxGroupDataDto);
		}

		Collections.sort(this.taxGroupDataDtoItems, new SortByTaxRate());
	}
	/**
	 * @return kya_public_kaiin_no
	 */
	public String getKya_public_kaiin_no() {
		return kya_public_kaiin_no;
	}
	/**
	 * @param kya_public_kaiin_no セットする kya_public_kaiin_no
	 */
	public void setKya_public_kaiin_no(String kya_public_kaiin_no) {
		this.kya_public_kaiin_no = kya_public_kaiin_no;
	}
	/**
	 * @return fv_open_Date
	 */
	public Date getFv_open_date() {
		return fv_open_date;
	}
	/**
	 * @param fv_open_Date セットする fv_open_Date
	 */
	public void setFv_open_date(Date fv_open_Date) {
		this.fv_open_date = fv_open_Date;
	}
}
