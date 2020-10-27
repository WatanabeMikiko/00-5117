/**
 * 担当ごと帳票
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 担当ごと帳票出力用 Dto
 *
 * @author abe
 */
public class SalesReportTantouDto  implements Serializable  {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 990420306421343464L;

//--------------------------------------------------------------------------------------
//### 7.4  店販売上
	/**
	 * 総店販売上
	 */
	private Long sell_proceeds;
	/**
	 * 店販客数
	 */
	private Long sell_count;

	/**
	 * 総店販売上消費税
	 */
	private Long sell_consumption_tax;



	/**
	 * @return sell_proceeds
	 */
	public Long getSell_proceeds() {
		return sell_proceeds;
	}
	/**
	 * @param sell_proceeds 設定する
	 */
	public void setSell_proceeds(Long sell_proceeds) {
		this.sell_proceeds = sell_proceeds;
	}

	/**
	 * @return sell_count
	 */
	public Long getSell_count() {
		return sell_count;
	}
	/**
	 * @param sell_head 設定する
	 */
	public void setSell_count(Long sell_count) {
		this.sell_count = sell_count;
	}

	/**
	 * @return sell_consumption_tax
	 */
	public Long getSell_consumption_tax() {
		return sell_consumption_tax;
	}
	/**
	 * @param sell_consumption_tax セットする sell_consumption_tax
	 */
	public void setSell_consumption_tax(Long sell_consumption_tax) {
		this.sell_consumption_tax = sell_consumption_tax;
	}




//--------------------------------------------------------------------------------------
//### 7.5  技術別
	/**
	 * 会社コード(GROUP BY用)
	 */
	private Integer company_cd;
	/**
	 * 総技術売上
	 */
	private Long tech_proceeds;
	/**
	 * 技術客数
	 */
	private Long tech_count;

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
	 * @return tech_proceeds
	 */
	public Long getTech_proceeds() {
		return tech_proceeds;
	}
	/**
	 * @param tech_proceeds 設定する
	 */
	public void setTech_proceeds(Long tech_proceeds) {
		this.tech_proceeds = tech_proceeds;
	}

	/**
	 * @return tech_count
	 */
	public Long getTech_count() {
		return tech_count;
	}
	/**
	 * @param tech_count 設定する
	 */
	public void setTech_count(Long tech_count) {
		this.tech_count = tech_count;
	}


//--------------------------------------------------------------------------------------
//### 7.6  指名別技術
	/**
	 * 指名技術
	 */
	private Long nominate_tech;
	/**
	 * 指名料
	 */
	private Long nominate_price;
	/**
	 * 指名客数
	 */
	private Long nominate_count;

	/**
	 * 指名技術消費税
	 */
	private Long nominate_tech_tax;
	/**
	 * 指名料消費税
	 */
	private Long nominate_price_tax;




	/**
	 * @return nominate_tech
	 */
	public Long getNominate_tech() {
		return nominate_tech;
	}
	/**
	 * @param nominate_tech 設定する
	 */
	public void setNominate_tech(Long nominate_tech) {
		this.nominate_tech = nominate_tech;
	}

	/**
	 * @return nominate_price
	 */
	public Long getNominate_price() {
		return nominate_price;
	}
	/**
	 * @param nominate_price 設定する
	 */
	public void setNominate_price(Long nominate_price) {
		this.nominate_price = nominate_price;
	}

	/**
	 * @return nominate_count
	 */
	public Long getNominate_count() {
		return nominate_count;
	}
	/**
	 * @param nominate_count 設定する
	 */
	public void setNominate_count(Long nominate_count) {
		this.nominate_count = nominate_count;
	}

	/**
	 * @return nominate_tech_tax
	 */
	public Long getNominate_tech_tax() {
		return nominate_tech_tax;
	}
	/**
	 * @param nominate_tech_tax セットする nominate_tech_tax
	 */
	public void setNominate_tech_tax(Long nominate_tech_tax) {
		this.nominate_tech_tax = nominate_tech_tax;
	}



/**
	 * @return nominate_price_tax
	 */
	public Long getNominate_price_tax() {
		return nominate_price_tax;
	}
	/**
	 * @param nominate_price_tax セットする nominate_price_tax
	 */
	public void setNominate_price_tax(Long nominate_price_tax) {
		this.nominate_price_tax = nominate_price_tax;
	}




	//--------------------------------------------------------------------------------------
//### 7.7  フリー別技術
	/**
	 * フリー技術売上
	 */
	private Long free_tech;
	/**
	 * フリー客数
	 */
	private Long free_count;
	/**
	 * フリー技術売上消費税
	 */
	private Long free_tech_tax;


	/**
	 * @return free_tech
	 */
	public Long getFree_tech() {
		return free_tech;
	}
	/**
	 * @param free_tech 設定する
	 */
	public void setFree_tech(Long free_tech) {
		this.free_tech = free_tech;
	}

	/**
	 * @return free_count
	 */
	public Long getFree_count() {
		return free_count;
	}
	/**
	 * @param free_count 設定する
	 */
	public void setFree_count(Long free_count) {
		this.free_count = free_count;
	}


/**
	 * @return free_tech_tax
	 */
	public Long getFree_tech_tax() {
		return free_tech_tax;
	}
	/**
	 * @param free_tech_tax セットする free_tech_tax
	 */
	public void setFree_tech_tax(Long free_tech_tax) {
		this.free_tech_tax = free_tech_tax;
	}




	//--------------------------------------------------------------------------------------
//### 7.8  チケット売上
	/**
	 * 総チケット売上
	 */
	private Long ticket_sales;
	/**
	 * チケット客数
	 */
	private Long ticket_count;
	/**
	 * 総チケット売上消費税
	 */
	private Long ticket_sales_tax;


	/**
	 * @return sale_ticket
	 */
	public Long getTicket_sales() {
		return ticket_sales;
	}
	/**
	 * @param sale_ticket 設定する
	 */
	public void setTicket_sales(Long ticket_sales) {
		this.ticket_sales = ticket_sales;
	}

	/**
	 * @return ticket_count
	 */
	public Long getTicket_count() {
		return ticket_count;
	}
	/**
	 * @param ticket_count 設定する
	 */
	public void setTicket_count(Long ticket_count) {
		this.ticket_count = ticket_count;
	}

	/**
	 * @return ticket_sales_tax
	 */
	public Long getTicket_sales_tax() {
		return ticket_sales_tax;
	}
	/**
	 * @param ticket_sales_tax セットする ticket_sales_tax
	 */
	public void setTicket_sales_tax(Long ticket_sales_tax) {
		this.ticket_sales_tax = ticket_sales_tax;
	}




	//--------------------------------------------------------------------------------------
//###  7.11  再来店率データ
	/**
	 * 初来店区分
	 */
	private String firstVisitKbn;

	/**
	 * 初来店人数
	 */
	private Integer firstVisit;

	/**
	 * 再来店人数
	 */
	private Integer revisitTotalCount;

	/**
	 * 再来店率
	 */
	private BigDecimal revisitTotalPercent;



	/**
	 * @return firstVisitKbn
	 */
	public String getFirstVisitKbn() {
		return firstVisitKbn;
	}
	/**
	 * @param firstVisitKbn セットする firstVisitKbn
	 */
	public void setFirstVisitKbn(String firstVisitKbn) {
		this.firstVisitKbn = firstVisitKbn;
	}
	/**
	 * @return firstVisit
	 */
	public Integer getFirstVisit() {
		return firstVisit;
	}
	/**
	 * @param firstVisit 設定する firstVisit
	 */
	public void setFirstVisit(Integer firstVisit) {
		this.firstVisit = firstVisit;
	}
	/**
	 * @return revisitTotalCount
	 */
	public Integer getRevisitTotalCount() {
		return revisitTotalCount;
	}
	/**
	 * @param revisitTotalCount 設定する revisitTotalCount
	 */
	public void setRevisitTotalCount(Integer revisitTotalCount) {
		this.revisitTotalCount = revisitTotalCount;
	}
	/**
	 * @return revisitTotalPercent
	 */
	public BigDecimal getRevisitTotalPercent() {
		return revisitTotalPercent;
	}
	/**
	 * @param revisitTotalPercent 設定する revisitTotalPercent
	 */
	public void setRevisitTotalPercent(BigDecimal revisitTotalPercent) {
		this.revisitTotalPercent = revisitTotalPercent;
	}


//--------------------------------------------------------------------------------------
//### 7.12  アプローチ商品
	/**
	 * アプローチ商品ID
	 */
	private String approach_goods_id;
	/**
	 * アプローチ商品名
	 */
	private String gds_goods_name;
	/**
	 * アプローチ成約件数
	 */
	private Long trueCount;
	/**
	 * アプローチ未成約件数
	 */
	private Long falseCount;



	/**
	 * @return approach_goods_id
	 */
	public String getApproach_goods_id() {
		return approach_goods_id;
	}
	/**
	 * @param gds_goods_name 設定する
	 */
	public void setApproach_goods_id(String approach_goods_id) {
		this.approach_goods_id = approach_goods_id;
	}

	/**
	 * @return gds_goods_name
	 */
	public String getGds_goods_name() {
		return gds_goods_name;
	}
	/**
	 * @param gds_goods_name 設定する
	 */
	public void setGds_goods_name(String gds_goods_name) {
		this.gds_goods_name = gds_goods_name;
	}

	/**
	 * @return trueCount
	 */
	public Long getTrueCount() {
		return trueCount;
	}
	/**
	 * @param trueCount 設定する
	 */
	public void setTrueCount(Long trueCount) {
		this.trueCount = trueCount;
	}

	/**
	 * @return falseCount
	 */
	public Long getFalseCount() {
		return falseCount;
	}
	/**
	 * @param falseCount 設定する
	 */
	public void setFalseCount(Long falseCount) {
		this.falseCount = falseCount;
	}

	//--------------------------------------------------------------------------------------
	//### 7.13  ヘルプ売上
	/**
	 * ヘルプ日
	 */
	private String help_date;
	/**
	 * オフィスコード
	 */
	private Integer help_office_cd;
	/**
	 * オフィス名
	 */
	private String help_office_name;
	/**
	 * 売上
	 */
	private Long help_sub_total;



	/**
	 * @param help_date 設定する
	 */
	public void setHelp_date(String help_date) {
		this.help_date = help_date;
	}
	/**
	 * @return help_date
	 */
	public String getHelp_date() {
		return help_date;
	}
	/**
	 * @param help_office_cd 設定する
	 */
	public void setHelp_office_cd(Integer help_office_cd) {
		this.help_office_cd = help_office_cd;
	}
	/**
	 * @return help_office_cd
	 */
	public Integer getHelp_office_cd() {
		return help_office_cd;
	}
	/**
	 * @param help_office_name 設定する
	 */
	public void setHelp_office_name(String help_office_name) {
		this.help_office_name = help_office_name;
	}
	/**
	 * @return help_office_name
	 */
	public String getHelp_office_name() {
		return help_office_name;
	}
	/**
	 * @param help_sub_total 設定する
	 */
	public void setHelp_sub_total(Long help_sub_total) {
		this.help_sub_total = help_sub_total;
	}
	/**
	 * @return help_sub_total
	 */
	public Long getHelp_sub_total() {
		return help_sub_total;
	}



}
