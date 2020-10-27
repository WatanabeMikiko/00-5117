/**
 * 店舗、担当ごと利用チケット帳票
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;


/**
 * 店舗、担当ごと利用チケット帳票 Dto
 *
 * @author abe
 */
public class SalesReportUsedTicketDto  implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4763277431198226527L;


	/**
	 * 売上営業日
	 */
	private Timestamp salOpenDate;
	/**
	 * 総利用額
	 */
	private Long total_used_price;
	/**
	 * 総利用額(BigDecimal)
	 */
	private BigDecimal total_used_price_dec;
	/**
	 * 総来客数
	 */
	private Long total_head;


	// ----- 利用チケット -----
	/**
	 * 利用コースチケット
	 */
	private List<SalesReportUsedTicketItemDto>	courseTicketItems;

	/**
	 * 利用コースチケット件数
	 */
	private int courseTicketCount;

	/**
	 * 利用チャージチケット
	 */
	private List<SalesReportUsedTicketItemDto>	chargeTicketItems;

	/**
	 * 利用チャージチケット件数
	 */
	private int chargeTicketCount;



	/**
	 * @return salOpenDate
	 */
	public Timestamp getSalOpenDate() {
		return salOpenDate;
	}

	/**
	 * @param salOpenDate 設定する
	 */
	public void setSalOpenDate(Timestamp salOpenDate) {
		this.salOpenDate = salOpenDate;
	}

	/**
	 * @return total_used_price
	 */
	public Long getTotal_used_price() {
		return total_used_price;
	}
	/**
	 * @param total_used_price 設定する
	 */
	public void setTotal_used_price(Long total_used_price) {
		this.total_used_price = total_used_price;
	}

	/**
	 * @return total_head
	 */
	public Long getTotal_head() {
		return total_head;
	}
	/**
	 * @param total_head 設定する
	 */
	public void setTotal_head(Long total_head) {
		this.total_head = total_head;
	}


	/**
	 * @return courseTicketItems
	 */
	public List<SalesReportUsedTicketItemDto> getCourseTicketItems() {
		return courseTicketItems;
	}
	/**
	 * @param courseTicketItems 設定する
	 */
	public void setCourseTicketItems(List<SalesReportUsedTicketItemDto> courseTicketItems) {
		this.courseTicketItems = courseTicketItems;
	}

	/**
	 * @return courseTicketCount
	 */
	public int getCourseTicketCount() {
		return courseTicketCount;
	}
	/**
	 * @param courseTicketCount 設定する
	 */
	public void setCourseTicketCount(int courseTicketCount) {
		this.courseTicketCount = courseTicketCount;
	}

	/**
	 * @return chargeTicketItems
	 */
	public List<SalesReportUsedTicketItemDto> getChargeTicketItems() {
		return chargeTicketItems;
	}
	/**
	 * @param chargeTicketItems 設定する
	 */
	public void setChargeTicketItems(List<SalesReportUsedTicketItemDto> chargeTicketItems) {
		this.chargeTicketItems = chargeTicketItems;
	}

	/**
	 * @return chargeTicketCount
	 */
	public int getChargeTicketCount() {
		return chargeTicketCount;
	}
	/**
	 * @param chargeTicketCount 設定する
	 */
	public void setChargeTicketCount(int chargeTicketCount) {
		this.chargeTicketCount = chargeTicketCount;
	}

	/**
	 * @return total_used_price_dec
	 */
	public BigDecimal getTotal_used_price_dec() {
		return total_used_price_dec;
	}

	/**
	 * @param total_used_price_dec セットする total_used_price_dec
	 */
	public void setTotal_used_price_dec(BigDecimal total_used_price_dec) {
		this.total_used_price_dec = total_used_price_dec;
	}

}
