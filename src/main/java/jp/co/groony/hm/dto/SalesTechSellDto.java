/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;

/**
 * 技術・店販別売上DTO
 * @author kakuta
 *
 */
public class SalesTechSellDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7172642324395406743L;

	/**
	 * 売上営業月
	 */
	private String monthly;
	
	/**
	 * 売上営業日
	 */
	private Date salOpenDate;

	/**
	 * 客数
	 */
	private Integer salHeadCount;
	
	/**
	 * 技術：金種別：現金
	 */
	private Integer salDepositCashSum1;

	/**
	 * 技術：金種別：クレジット
	 */
	private Integer salDepositCreditSum1;

	/**
	 * 技術：金種別：金券
	 */
	private Integer salDepositTicketSum1;
	
	/**
	 * 技術：金種別：売掛金
	 */
	private Integer salDepositReceivableSum1;

	/**
	 * 店販：金種別：現金
	 */
	private Integer salDepositCashSum2;

	/**
	 * 店販：金種別：クレジット
	 */
	private Integer salDepositCreditSum2;

	/**
	 * 店販：金種別：金券
	 */
	private Integer salDepositTicketSum2;

	/**
	 * 店販：金種別：売掛金
	 */
	private Integer salDepositReceivableSum2;

	/**
	 * 合計：金種別：現金
	 */
	private Integer salDepositCashSum3;

	/**
	 * 合計：金種別：クレジット
	 */
	private Integer salDepositCreditSum3;

	/**
	 * 合計：金種別：金券
	 */
	private Integer salDepositTicketSum3;

	/**
	 * 合計：金種別：売掛金
	 */
	private Integer salDepositReceivableSum3;

	/**
	 * 客数累計
	 */
	private Integer salHeadCountCumulative = 0;
	/**
	 * 技術累計：金種別：現金
	 */
	private Integer salDepositCashSumCumulative1 = 0;
	/**
	 * 技術累計：金種別：クレジット
	 */
	private Integer salDepositCreditSumCumulative1 = 0;
	/**
	 * 技術累計：金種別：金券
	 */
	private Integer salDepositTicketSumCumulative1 = 0;
	/**
	 * 技術累計：金種別：売掛金
	 */
	private Integer salDepositReceivableSumCumulative1 = 0;
	/**
	 * 店販累計：金種別：現金
	 */
	private Integer salDepositCashSumCumulative2 = 0;
	/**
	 * 店販累計：金種別：クレジット
	 */
	private Integer salDepositCreditSumCumulative2 = 0;
	/**
	 * 店販累計：金種別：金券
	 */
	private Integer salDepositTicketSumCumulative2 = 0;
	/**
	 * 店販累計：金種別：売掛金
	 */
	private Integer salDepositReceivableSumCumulative2 = 0;
	/**
	 * 合計累計：金種別：現金
	 */
	private Integer salDepositCashSumCumulative3 = 0;
	/**
	 * 合計累計：金種別：クレジット
	 */
	private Integer salDepositCreditSumCumulative3 = 0;
	/**
	 * 合計累計：金種別：金券
	 */
	private Integer salDepositTicketSumCumulative3 = 0;
	/**
	 * 合計累計：金種別：売掛金
	 */
	private Integer salDepositReceivableSumCumulative3 = 0;

	/**
	 * 技術：合計
	 */
	private Integer salesTechCashAll;

	/**
	 * 技術：合計
	 */
	private Integer salesTechCreditAll;

	/**
	 * 技術：合計
	 */
	private Integer salesTechTicketAll;

	/**
	 * 技術：合計
	 */
	private Integer salesTechReceivableAll;

	/**
	 * 技術：合計
	 */
	private Integer salesTechAll;

	/**
	 * 店販：合計
	 */
	private Integer salesSellCashAll;

	/**
	 * 店販：合計
	 */
	private Integer salesSellCreditAll;

	/**
	 * 店販：合計
	 */
	private Integer salesSellTicketAll;

	/**
	 * 店販：合計
	 */
	private Integer salesSellReceivableAll;

	/**
	 * 店販：合計
	 */
	private Integer salesSellAll;

	/**
	 * 合計：合計
	 */
	private Integer salesTotalCashAll;

	/**
	 * 合計：合計
	 */
	private Integer salesTotalCreditAll;

	/**
	 * 合計：合計
	 */
	private Integer salesTotalTicketAll;

	/**
	 * 合計：合計
	 */
	private Integer salesTotalReceivableAll;

	/**
	 * 合計：合計
	 */
	private Integer salesTotalAll;

	/**
	 * @return monthly
	 */
	public String getMonthly() {
		return monthly;
	}

	/**
	 * @param monthly セットする monthly
	 */
	public void setMonthly(String monthly) {
		this.monthly = monthly;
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
	 * @return salDepositCashSum1
	 */
	public Integer getSalDepositCashSum1() {
		return salDepositCashSum1;
	}

	/**
	 * @param salDepositCashSum1 セットする salDepositCashSum1
	 */
	public void setSalDepositCashSum1(Integer salDepositCashSum1) {
		this.salDepositCashSum1 = salDepositCashSum1;
	}

	/**
	 * @return salDepositCreditSum1
	 */
	public Integer getSalDepositCreditSum1() {
		return salDepositCreditSum1;
	}

	/**
	 * @param salDepositCreditSum1 セットする salDepositCreditSum1
	 */
	public void setSalDepositCreditSum1(Integer salDepositCreditSum1) {
		this.salDepositCreditSum1 = salDepositCreditSum1;
	}

	/**
	 * @return salDepositTicketSum1
	 */
	public Integer getSalDepositTicketSum1() {
		return salDepositTicketSum1;
	}

	/**
	 * @param salDepositTicketSum1 セットする salDepositTicketSum1
	 */
	public void setSalDepositTicketSum1(Integer salDepositTicketSum1) {
		this.salDepositTicketSum1 = salDepositTicketSum1;
	}

	/**
	 * @return salDepositCashSum2
	 */
	public Integer getSalDepositCashSum2() {
		return salDepositCashSum2;
	}

	/**
	 * @param salDepositCashSum2 セットする salDepositCashSum2
	 */
	public void setSalDepositCashSum2(Integer salDepositCashSum2) {
		this.salDepositCashSum2 = salDepositCashSum2;
	}

	/**
	 * @return salDepositCreditSum2
	 */
	public Integer getSalDepositCreditSum2() {
		return salDepositCreditSum2;
	}

	/**
	 * @param salDepositCreditSum2 セットする salDepositCreditSum2
	 */
	public void setSalDepositCreditSum2(Integer salDepositCreditSum2) {
		this.salDepositCreditSum2 = salDepositCreditSum2;
	}

	/**
	 * @return salDepositTicketSum2
	 */
	public Integer getSalDepositTicketSum2() {
		return salDepositTicketSum2;
	}

	/**
	 * @param salDepositTicketSum2 セットする salDepositTicketSum2
	 */
	public void setSalDepositTicketSum2(Integer salDepositTicketSum2) {
		this.salDepositTicketSum2 = salDepositTicketSum2;
	}

	/**
	 * @return salDepositCashSum3
	 */
	public Integer getSalDepositCashSum3() {
		return salDepositCashSum3;
	}

	/**
	 * @param salDepositCashSum3 セットする salDepositCashSum3
	 */
	public void setSalDepositCashSum3(Integer salDepositCashSum3) {
		this.salDepositCashSum3 = salDepositCashSum3;
	}

	/**
	 * @return salDepositCreditSum3
	 */
	public Integer getSalDepositCreditSum3() {
		return salDepositCreditSum3;
	}

	/**
	 * @param salDepositCreditSum3 セットする salDepositCreditSum3
	 */
	public void setSalDepositCreditSum3(Integer salDepositCreditSum3) {
		this.salDepositCreditSum3 = salDepositCreditSum3;
	}

	/**
	 * @return salDepositTicketSum3
	 */
	public Integer getSalDepositTicketSum3() {
		return salDepositTicketSum3;
	}

	/**
	 * @param salDepositTicketSum3 セットする salDepositTicketSum3
	 */
	public void setSalDepositTicketSum3(Integer salDepositTicketSum3) {
		this.salDepositTicketSum3 = salDepositTicketSum3;
	}

	/**
	 * @return salesTechAll
	 */
	public Integer getSalesTechAll() {
		return salesTechAll;
	}

	/**
	 * @param salesTechAll セットする salesTechAll
	 */
	public void setSalesTechAll(Integer salesTechAll) {
		this.salesTechAll = salesTechAll;
	}

	/**
	 * @return salesSellAll
	 */
	public Integer getSalesSellAll() {
		return salesSellAll;
	}

	/**
	 * @param salesSellAll セットする salesSellAll
	 */
	public void setSalesSellAll(Integer salesSellAll) {
		this.salesSellAll = salesSellAll;
	}

	/**
	 * @return salesTotalAll
	 */
	public Integer getSalesTotalAll() {
		return salesTotalAll;
	}

	/**
	 * @param salesTotalAll セットする salesTotalAll
	 */
	public void setSalesTotalAll(Integer salesTotalAll) {
		this.salesTotalAll = salesTotalAll;
	}


	/**
	 * @return salesTechCashAll
	 */
	public Integer getSalesTechCashAll() {
		return salesTechCashAll;
	}

	/**
	 * @param salesTechCashAll セットする salesTechCashAll
	 */
	public void setSalesTechCashAll(Integer salesTechCashAll) {
		this.salesTechCashAll = salesTechCashAll;
	}

	/**
	 * @return salesTechCreditAll
	 */
	public Integer getSalesTechCreditAll() {
		return salesTechCreditAll;
	}

	/**
	 * @param salesTechCreditAll セットする salesTechCreditAll
	 */
	public void setSalesTechCreditAll(Integer salesTechCreditAll) {
		this.salesTechCreditAll = salesTechCreditAll;
	}

	/**
	 * @return salesTechTicketAll
	 */
	public Integer getSalesTechTicketAll() {
		return salesTechTicketAll;
	}

	/**
	 * @param salesTechTicketAll セットする salesTechTicketAll
	 */
	public void setSalesTechTicketAll(Integer salesTechTicketAll) {
		this.salesTechTicketAll = salesTechTicketAll;
	}

	/**
	 * @return salesSellCashAll
	 */
	public Integer getSalesSellCashAll() {
		return salesSellCashAll;
	}

	/**
	 * @param salesSellCashAll セットする salesSellCashAll
	 */
	public void setSalesSellCashAll(Integer salesSellCashAll) {
		this.salesSellCashAll = salesSellCashAll;
	}

	/**
	 * @return salesSellCreditAll
	 */
	public Integer getSalesSellCreditAll() {
		return salesSellCreditAll;
	}

	/**
	 * @param salesSellCreditAll セットする salesSellCreditAll
	 */
	public void setSalesSellCreditAll(Integer salesSellCreditAll) {
		this.salesSellCreditAll = salesSellCreditAll;
	}

	/**
	 * @return salesSellTicketAll
	 */
	public Integer getSalesSellTicketAll() {
		return salesSellTicketAll;
	}

	/**
	 * @param salesSellTicketAll セットする salesSellTicketAll
	 */
	public void setSalesSellTicketAll(Integer salesSellTicketAll) {
		this.salesSellTicketAll = salesSellTicketAll;
	}

	/**
	 * @return salesTotalCashAll
	 */
	public Integer getSalesTotalCashAll() {
		return salesTotalCashAll;
	}

	/**
	 * @param salesTotalCashAll セットする salesTotalCashAll
	 */
	public void setSalesTotalCashAll(Integer salesTotalCashAll) {
		this.salesTotalCashAll = salesTotalCashAll;
	}

	/**
	 * @return salesTotalCreditAll
	 */
	public Integer getSalesTotalCreditAll() {
		return salesTotalCreditAll;
	}

	/**
	 * @param salesTotalCreditAll セットする salesTotalCreditAll
	 */
	public void setSalesTotalCreditAll(Integer salesTotalCreditAll) {
		this.salesTotalCreditAll = salesTotalCreditAll;
	}

	/**
	 * @return salesTotalTicketAll
	 */
	public Integer getSalesTotalTicketAll() {
		return salesTotalTicketAll;
	}

	/**
	 * @param salesTotalTicketAll セットする salesTotalTicketAll
	 */
	public void setSalesTotalTicketAll(Integer salesTotalTicketAll) {
		this.salesTotalTicketAll = salesTotalTicketAll;
	}
	
	/**
	 * @return salHeadCount
	 */
	public Integer getSalHeadCount() {
		return salHeadCount;
	}

	/**
	 * @param salHeadCount セットする salHeadCount
	 */
	public void setSalHeadCount(Integer salHeadCount) {
		this.salHeadCount = salHeadCount;
	}
	/**
	 * @return salDepositTotalSum1
	 */
	public Integer getSalDepositTotalSum1() {
		return salDepositCashSum1 +  salDepositCreditSum1 + salDepositTicketSum1 + salDepositReceivableSum1;
	}

	/**
	 * @return salDepositTotalSum2
	 */
	public Integer getSalDepositTotalSum2() {
		return salDepositCashSum2 +  salDepositCreditSum2 + salDepositTicketSum2 + salDepositReceivableSum2;
	}

	/**
	 * @return salDepositTotalSum3
	 */
	public Integer getSalDepositTotalSum3() {
		return salDepositCashSum3 +  salDepositCreditSum3 + salDepositTicketSum3 + salDepositReceivableSum3;
	}
	/**
	 * @return salDepositTotalSumCumulative1
	 */
	public Integer getSalDepositTotalSumCumulative1() {
		return salDepositCashSumCumulative1 +  salDepositCreditSumCumulative1 + salDepositTicketSumCumulative1 + salDepositReceivableSumCumulative1;
	}

	/**
	 * @return salDepositTotalSumCumulative2
	 */
	public Integer getSalDepositTotalSumCumulative2() {
		return salDepositCashSumCumulative2 +  salDepositCreditSumCumulative2 + salDepositTicketSumCumulative2 + salDepositReceivableSumCumulative2;
	}

	/**
	 * @return salDepositTotalSumCumulative3
	 */
	public Integer getSalDepositTotalSumCumulative3() {
		return salDepositCashSumCumulative3 +  salDepositCreditSumCumulative3 + salDepositTicketSumCumulative3 + salDepositReceivableSumCumulative3;
	}

	/**
	 * @param salDepositReceivableSum1 セットする salDepositReceivableSum1
	 */
	public void setSalDepositReceivableSum1(Integer salDepositReceivableSum1) {
		this.salDepositReceivableSum1 = salDepositReceivableSum1;
	}

	/**
	 * @return salDepositReceivableSum1
	 */
	public Integer getSalDepositReceivableSum1() {
		return salDepositReceivableSum1;
	}

	/**
	 * @param salDepositReceivableSum2 セットする salDepositReceivableSum2
	 */
	public void setSalDepositReceivableSum2(Integer salDepositReceivableSum2) {
		this.salDepositReceivableSum2 = salDepositReceivableSum2;
	}

	/**
	 * @return salDepositReceivableSum2
	 */
	public Integer getSalDepositReceivableSum2() {
		return salDepositReceivableSum2;
	}

	/**
	 * @param salDepositReceivableSum3 セットする salDepositReceivableSum3
	 */
	public void setSalDepositReceivableSum3(Integer salDepositReceivableSum3) {
		this.salDepositReceivableSum3 = salDepositReceivableSum3;
	}

	/**
	 * @return salDepositReceivableSum3
	 */
	public Integer getSalDepositReceivableSum3() {
		return salDepositReceivableSum3;
	}

	/**
	 * @param salesTechReceivableAll セットする salesTechReceivableAll
	 */
	public void setSalesTechReceivableAll(Integer salesTechReceivableAll) {
		this.salesTechReceivableAll = salesTechReceivableAll;
	}

	/**
	 * @return salesTechReceivableAll
	 */
	public Integer getSalesTechReceivableAll() {
		return salesTechReceivableAll;
	}

	/**
	 * @param salesSellReceivableAll セットする salesSellReceivableAll
	 */
	public void setSalesSellReceivableAll(Integer salesSellReceivableAll) {
		this.salesSellReceivableAll = salesSellReceivableAll;
	}

	/**
	 * @return salesSellReceivableAll
	 */
	public Integer getSalesSellReceivableAll() {
		return salesSellReceivableAll;
	}

	/**
	 * @param salesTotalReceivableAll セットする salesTotalReceivableAll
	 */
	public void setSalesTotalReceivableAll(Integer salesTotalReceivableAll) {
		this.salesTotalReceivableAll = salesTotalReceivableAll;
	}

	/**
	 * @return salesTotalReceivableAll
	 */
	public Integer getSalesTotalReceivableAll() {
		return salesTotalReceivableAll;
	}

	/**
	 * @return salHeadCountCumulative
	 */
	public Integer getSalHeadCountCumulative() {
		return salHeadCountCumulative;
	}

	/**
	 * @param salHeadCountCumulative セットする salHeadCountCumulative
	 */
	public void setSalHeadCountCumulative(Integer salHeadCountCumulative) {
		this.salHeadCountCumulative = salHeadCountCumulative;
	}

	/**
	 * @return salDepositCashSumCumulative1
	 */
	public Integer getSalDepositCashSumCumulative1() {
		return salDepositCashSumCumulative1;
	}

	/**
	 * @param salDepositCashSumCumulative1 セットする salDepositCashSumCumulative1
	 */
	public void setSalDepositCashSumCumulative1(Integer salDepositCashSumCumulative1) {
		this.salDepositCashSumCumulative1 = salDepositCashSumCumulative1;
	}

	/**
	 * @return salDepositCreditSumCumulative1
	 */
	public Integer getSalDepositCreditSumCumulative1() {
		return salDepositCreditSumCumulative1;
	}

	/**
	 * @param salDepositCreditSumCumulative1 セットする salDepositCreditSumCumulative1
	 */
	public void setSalDepositCreditSumCumulative1(Integer salDepositCreditSumCumulative1) {
		this.salDepositCreditSumCumulative1 = salDepositCreditSumCumulative1;
	}

	/**
	 * @return salDepositTicketSumCumulative1
	 */
	public Integer getSalDepositTicketSumCumulative1() {
		return salDepositTicketSumCumulative1;
	}

	/**
	 * @param salDepositTicketSumCumulative1 セットする salDepositTicketSumCumulative1
	 */
	public void setSalDepositTicketSumCumulative1(Integer salDepositTicketSumCumulative1) {
		this.salDepositTicketSumCumulative1 = salDepositTicketSumCumulative1;
	}

	/**
	 * @return salDepositReceivableSumCumulative1
	 */
	public Integer getSalDepositReceivableSumCumulative1() {
		return salDepositReceivableSumCumulative1;
	}

	/**
	 * @param salDepositReceivableSumCumulative1 セットする salDepositReceivableSumCumulative1
	 */
	public void setSalDepositReceivableSumCumulative1(Integer salDepositReceivableSumCumulative1) {
		this.salDepositReceivableSumCumulative1 = salDepositReceivableSumCumulative1;
	}

	/**
	 * @return salDepositCashSumCumulative2
	 */
	public Integer getSalDepositCashSumCumulative2() {
		return salDepositCashSumCumulative2;
	}

	/**
	 * @param salDepositCashSumCumulative2 セットする salDepositCashSumCumulative2
	 */
	public void setSalDepositCashSumCumulative2(Integer salDepositCashSumCumulative2) {
		this.salDepositCashSumCumulative2 = salDepositCashSumCumulative2;
	}

	/**
	 * @return salDepositCreditSumCumulative2
	 */
	public Integer getSalDepositCreditSumCumulative2() {
		return salDepositCreditSumCumulative2;
	}

	/**
	 * @param salDepositCreditSumCumulative2 セットする salDepositCreditSumCumulative2
	 */
	public void setSalDepositCreditSumCumulative2(Integer salDepositCreditSumCumulative2) {
		this.salDepositCreditSumCumulative2 = salDepositCreditSumCumulative2;
	}

	/**
	 * @return salDepositTicketSumCumulative2
	 */
	public Integer getSalDepositTicketSumCumulative2() {
		return salDepositTicketSumCumulative2;
	}

	/**
	 * @param salDepositTicketSumCumulative2 セットする salDepositTicketSumCumulative2
	 */
	public void setSalDepositTicketSumCumulative2(Integer salDepositTicketSumCumulative2) {
		this.salDepositTicketSumCumulative2 = salDepositTicketSumCumulative2;
	}

	/**
	 * @return salDepositReceivableSumCumulative2
	 */
	public Integer getSalDepositReceivableSumCumulative2() {
		return salDepositReceivableSumCumulative2;
	}

	/**
	 * @param salDepositReceivableSumCumulative2 セットする salDepositReceivableSumCumulative2
	 */
	public void setSalDepositReceivableSumCumulative2(Integer salDepositReceivableSumCumulative2) {
		this.salDepositReceivableSumCumulative2 = salDepositReceivableSumCumulative2;
	}

	/**
	 * @return salDepositCashSumCumulative3
	 */
	public Integer getSalDepositCashSumCumulative3() {
		return salDepositCashSumCumulative3;
	}

	/**
	 * @param salDepositCashSumCumulative3 セットする salDepositCashSumCumulative3
	 */
	public void setSalDepositCashSumCumulative3(Integer salDepositCashSumCumulative3) {
		this.salDepositCashSumCumulative3 = salDepositCashSumCumulative3;
	}

	/**
	 * @return salDepositCreditSumCumulative3
	 */
	public Integer getSalDepositCreditSumCumulative3() {
		return salDepositCreditSumCumulative3;
	}

	/**
	 * @param salDepositCreditSumCumulative3 セットする salDepositCreditSumCumulative3
	 */
	public void setSalDepositCreditSumCumulative3(Integer salDepositCreditSumCumulative3) {
		this.salDepositCreditSumCumulative3 = salDepositCreditSumCumulative3;
	}

	/**
	 * @return salDepositTicketSumCumulative3
	 */
	public Integer getSalDepositTicketSumCumulative3() {
		return salDepositTicketSumCumulative3;
	}

	/**
	 * @param salDepositTicketSumCumulative3 セットする salDepositTicketSumCumulative3
	 */
	public void setSalDepositTicketSumCumulative3(Integer salDepositTicketSumCumulative3) {
		this.salDepositTicketSumCumulative3 = salDepositTicketSumCumulative3;
	}

	/**
	 * @return salDepositReceivableSumCumulative3
	 */
	public Integer getSalDepositReceivableSumCumulative3() {
		return salDepositReceivableSumCumulative3;
	}

	/**
	 * @param salDepositReceivableSumCumulative3 セットする salDepositReceivableSumCumulative3
	 */
	public void setSalDepositReceivableSumCumulative3(Integer salDepositReceivableSumCumulative3) {
		this.salDepositReceivableSumCumulative3 = salDepositReceivableSumCumulative3;
	}
}
