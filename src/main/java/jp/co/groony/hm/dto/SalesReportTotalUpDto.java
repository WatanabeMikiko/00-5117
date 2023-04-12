/**
 * 集計帳票
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * 集計帳票 データ取得用 Dto
 *
 * @author abe
 */
public class SalesReportTotalUpDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3865493426725417367L;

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
	 * 売上金額[金券]＋利用チャージ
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
	 * 売上明細No
	 */
	private Integer sales_details_no;
	/**
	 * 商品名
	 */
	private String sad_goods_name;
	/**
	 * 回目 + ". " + 販売時施術名称
	 */
	private String sales_round_no_ctd_name;
	/**
	 * 数量
	 */
	private Integer sad_amount;
	/**
	 * 価格
	 */
	private Integer sad_goods_price;
	/**
	 * 商品割引
	 */
	private Integer sad_discount_all;
	/**
	 * 商品合計
	 */
	private Integer sad_goods_total;
	/**
	 * 月会費利用
	 */
	private Integer sad_monthly_used;
	/**
	 * コースチケット利用
	 */
	private Integer sad_course_used;
	/**
	 * 商品ごと施術時間(スタッフ売上 施術時間)
	 */
	private Long sad_working_mins;
	/**
	 * 商品ごと施術担当者名
	 */
	private String sad_ha_user_name;
	/**
	 * 商品ごと指名フラグ(予約施術担当者の指名フラグ)
	 */
	private Boolean sad_nominate_flg;
	/**
	 * 商品の売上区分
	 */
	private String gds_sales_kbn;

	// 前受け機能対応にて追加（項目追加）
	/**
	 * 前受け金
	 */
	private Integer sal_deposit;
	/**
	 * 売上時消費税率
	 */
	private Integer sal_tax_rate;
	/**
	 * チケット区分（明細データ）
	 */
	private String sad_tckt_kbn;
	/**
	 * 割引（明細データ）
	 */
	private Integer sad_discount;
	/**
	 * 商品売上（明細データ）
	 */
	private Integer sad_proceeds;
	/**
	 * 利用プレミア（明細データ）
	 */
	private Integer sad_use_prem;
	/**
	 * 利用プレミア控除（明細データ）
	 */
	private Integer sad_ded_prem;
	/**
	 * 売上金額[利用チャージ]
	 */
	private Integer sale_proceeds_charge;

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
	 * 明細なしフラグ（売上明細、月間チケット利用がない場合に真となる）
	 */
	private boolean noneDetailsFlag;

	
	/**
	 * setting noneDetailsSubscriptionFlag true
	 */
	private boolean noneDetailsSubscriptionFlag;
	/**
	 * 売上時商品消費税率
	 */
	private float consumption_tax_rate;

	/**
	 * 売上時商品消費税額
	 */
	private Long consumption_tax;

	/**
	 * 軽減税率フラグ
	 */
	private Boolean vat_relief_flag;

	private String discountTicketTitle;

	private Integer discountTicketAll;

	/**
	 * 公開商品コード
	 */
	private String gds_public_goods_cd;

	/**
	 * 公開会員番号
	 */
	private String kya_public_kaiin_no;

	/**
	 * 初回来店日
	 */
	private Date fv_open_date;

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
	 * @return sales_details_no
	 */
	public Integer getSales_details_no() {
		return sales_details_no;
	}
	/**
	 * @param sales_details_no 設定する
	 */
	public void setSales_details_no(Integer sales_details_no) {
		this.sales_details_no = sales_details_no;
	}

	/**
	 * @return sad_goods_name
	 */
	public String getSad_goods_name() {
		return sad_goods_name;
	}
	/**
	 * @param sad_goods_name 設定する
	 */
	public void setSad_goods_name(String sad_goods_name) {
		this.sad_goods_name = sad_goods_name;
	}

	/**
	 * @return sad_amount
	 */
	public Integer getSad_amount() {
		return sad_amount;
	}
	/**
	 * @param sad_amount 設定する
	 */
	public void setSad_amount(Integer sad_amount) {
		this.sad_amount = sad_amount;
	}

	/**
	 * @return sad_goods_price
	 */
	public Integer getSad_goods_price() {
		return sad_goods_price;
	}
	/**
	 * @param sad_goods_price 設定する
	 */
	public void setSad_goods_price(Integer sad_goods_price) {
		this.sad_goods_price = sad_goods_price;
	}

	/**
	 * @return sad_discount_all
	 */
	public Integer getSad_discount_all() {
		return sad_discount_all;
	}
	/**
	 * @param sad_discount_all 設定する
	 */
	public void setSad_discount_all(Integer sad_discount_all) {
		this.sad_discount_all = sad_discount_all;
	}

	/**
	 * @return sad_goods_total
	 */
	public Integer getSad_goods_total() {
		return sad_goods_total;
	}
	/**
	 * @param sad_goods_total 設定する
	 */
	public void setSad_goods_total(Integer sad_goods_total) {
		this.sad_goods_total = sad_goods_total;
	}

	/**
	 * @return sad_course_used
	 */
	public Integer getSad_course_used() {
		return sad_course_used;
	}
	/**
	 * @param sad_course_used 設定する
	 */
	public void setSad_course_used(Integer sad_course_used) {
		this.sad_course_used = sad_course_used;
	}

	/**
	 * @return sad_monthly_used
	 */
	public Integer getSad_monthly_used() {
		return sad_monthly_used;
	}
	/**
	 * @param sad_monthly_used 設定する
	 */
	public void setSad_monthly_used(Integer sad_monthly_used) {
		this.sad_monthly_used = sad_monthly_used;
	}
	/**
	 * @return sad_working_mins
	 */
	public Long getSad_working_mins() {
		return sad_working_mins;
	}
	/**
	 * @param sad_working_mins 設定する
	 */
	public void setSad_working_mins(Long sad_working_mins) {
		this.sad_working_mins = sad_working_mins;
	}

	/**
	 * @return sad_ha_user_name
	 */
	public String getSad_ha_user_name() {
		return sad_ha_user_name;
	}
	/**
	 * @param sad_ha_user_name 設定する
	 */
	public void setSad_ha_user_name(String sad_ha_user_name) {
		this.sad_ha_user_name = sad_ha_user_name;
	}

	/**
	 * @return sad_nominate_flg
	 */
	public Boolean getSad_nominate_flg() {
		return sad_nominate_flg;
	}
	/**
	 * @param sad_nominate_flg 設定する
	 */
	public void setSad_nominate_flg(Boolean sad_nominate_flg) {
		this.sad_nominate_flg = sad_nominate_flg;
	}

	/**
	 * @return gds_sales_kbn
	 */
	public String getGds_sales_kbn() {
		return gds_sales_kbn;
	}
	/**
	 * @param sal_term_id 設定する
	 */
	public void setGds_sales_kbn(String gds_sales_kbn) {
		this.gds_sales_kbn = gds_sales_kbn;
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
	 * 前受け金 setter
	 *
	 * @param Integer
	 */
	public void setSal_deposit(Integer sal_deposit) {
		this.sal_deposit = sal_deposit;
	}

	/**
	 * 前受け金 getter
	 *
	 * @return Integer
	 */
	public Integer getSal_deposit() {
		return sal_deposit;
	}

	/**
	 * 売上時消費税率 setter
	 *
	 * @param Integer
	 */
	public void setSal_tax_rate(Integer sal_tax_rate) {
		this.sal_tax_rate = sal_tax_rate;
	}

	/**
	 * 売上時消費税率 getter
	 *
	 * @return Integer
	 */
	public Integer getSal_tax_rate() {
		return sal_tax_rate;
	}

	/**
	 * チケット区分（明細データ） setter
	 *
	 * @param String
	 */
	public void setSad_tckt_kbn(String sad_tckt_kbn) {
		this.sad_tckt_kbn = sad_tckt_kbn;
	}

	/**
	 * チケット区分（明細データ） getter
	 *
	 * @return String
	 */
	public String getSad_tckt_kbn() {
		return sad_tckt_kbn;
	}

	/**
	 * 割引（明細データ） setter
	 *
	 * @param Integer
	 */
	public void setSad_discount(Integer sad_discount) {
		this.sad_discount = sad_discount;
	}

	/**
	 * 割引（明細データ） getter
	 *
	 * @return Integer
	 */
	public Integer getSad_discount() {
		return sad_discount;
	}

	/**
	 * 商品売上（明細データ） setter
	 *
	 * @param Integer
	 */
	public void setSad_proceeds(Integer sad_proceeds) {
		this.sad_proceeds = sad_proceeds;
	}

	/**
	 * 商品売上（明細データ） getter
	 *
	 * @return Integer
	 */
	public Integer getSad_proceeds() {
		return sad_proceeds;
	}

	/**
	 * 利用プレミア（明細データ） setter
	 *
	 * @param Integer
	 */
	public void setSad_use_prem(Integer sad_use_prem) {
		this.sad_use_prem = sad_use_prem;
	}

	/**
	 * 利用プレミア（明細データ） getter
	 *
	 * @return Integer
	 */
	public Integer getSad_use_prem() {
		return sad_use_prem;
	}

	/**
	 * 利用プレミア控除（明細データ） setter
	 *
	 * @param Integer
	 */
	public void setSad_ded_prem(Integer sad_ded_prem) {
		this.sad_ded_prem = sad_ded_prem;
	}

	/**
	 * 利用プレミア控除（明細データ） getter
	 *
	 * @return Integer
	 */
	public Integer getSad_ded_prem() {
		return sad_ded_prem;
	}
	/**
	 * @return sale_proceeds_charge
	 */
	public Integer getSale_proceeds_charge() {
		return sale_proceeds_charge;
	}
	/**
	 * @param sale_proceeds_charge セットする sale_proceeds_charge
	 */
	public void setSale_proceeds_charge(Integer sale_proceeds_charge) {
		this.sale_proceeds_charge = sale_proceeds_charge;
	}
	/**
	 * @return sales_round_no_ctd_name
	 */
	public String getSales_round_no_ctd_name() {
		return sales_round_no_ctd_name;
	}
	/**
	 * @param sales_round_no_ctd_name セットする sales_round_no_ctd_name
	 */
	public void setSales_round_no_ctd_name(String sales_round_no_ctd_name) {
		this.sales_round_no_ctd_name = sales_round_no_ctd_name;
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
	 * @return accountsReceivableResheetNo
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
	 * @return noneDetailsFlag
	 */
	public boolean isNoneDetailsFlag() {
		return noneDetailsFlag;
	}
	/**
	 * @param noneDetailsFlag セットする noneDetailsFlag
	 */
	public void setNoneDetailsFlag(boolean noneDetailsFlag) {
		this.noneDetailsFlag = noneDetailsFlag;
	}
	
	/**
	 * @return noneDetailsSubscriptionFlag
	 */
	public boolean isNoneDetailsSubscriptionFlag() {
		return noneDetailsSubscriptionFlag;
	}
	/**
	 * @param noneDetailsSubscriptionFlag セットする noneDetailsSubscriptionFlag
	 */
	public void setNoneDetailsSubscriptionFlag(boolean noneDetailsSubscriptionFlag) {
		this.noneDetailsSubscriptionFlag = noneDetailsSubscriptionFlag;
	}

	/**
	 * @return consumption_tax_rate
	 */
	public float getConsumptionTaxRate() {
		return consumption_tax_rate;
	}
	/**
	 * @param consumption_tax_rate セットconsumption_tax_rate
	 */
	public void setConsumptionTaxRate(float consumption_tax_rate) {
		this.consumption_tax_rate = consumption_tax_rate;
	}

	/**
	 * @return consumption_tax
	 */
	public Long getConsumptionTax() {
		return consumption_tax;
	}
	/**
	 * @param consumption_tax セットconsumption_tax
	 */
	public void setConsumptionTax(Long consumption_tax) {
		this.consumption_tax = consumption_tax;
	}

	/**
	 * @return vat_relief_flag
	 */
	public Boolean getVatReliefFlag() {
		return vat_relief_flag;
	}
	/**
	 * @param vat_relief_flag 設定する
	 */
	public void setVatReliefFlag(Boolean vat_relief_flag) {
		this.vat_relief_flag = vat_relief_flag;
	}
	public String getDiscountTicketTitle() {
		return discountTicketTitle;
	}
	public void setDiscountTicketTitle(String discountTicketTitle) {
		this.discountTicketTitle = discountTicketTitle;
	}
	public Integer getDiscountTicketAll() {
		return discountTicketAll;
	}
	public void setDiscountTicketAll(Integer discountTicketAll) {
		this.discountTicketAll = discountTicketAll;
	}
	/**
	 * @return gds_public_goods_cd
	 */
	public String getGds_public_goods_cd() {
		return gds_public_goods_cd;
	}
	/**
	 * @param gds_public_goods_cd セットする gds_public_goods_cd
	 */
	public void setGds_public_goods_cd(String gds_public_goods_cd) {
		this.gds_public_goods_cd = gds_public_goods_cd;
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
	 * @return fv_open_date
	 */
	public Date getFv_open_date() {
		return fv_open_date;
	}
	/**
	 * @param fv_open_date セットする fv_open_date
	 */
	public void setFv_open_date(Date fv_open_date) {
		this.fv_open_date = fv_open_date;
	}

}
