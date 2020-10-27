/**
 * 店舗、担当ごと利用チケット帳票
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * 店舗、担当ごと利用チケット帳票 利用チケット Dto
 *
 * @author abe
 */
public class SalesReportUsedTicketItemDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3243137157085174001L;


	/**
	 * 販売時施術時間
	 */
//	private Timestamp working_mins;
	private Long working_mins;

	/**
	 * 売上金額
	 */
	private Long sale_proceeds;
	/**
	 * 利用人数
	 */
	private Long head_count;

	/**
	 * 利用済み金額
	 */
	private Long used_price;
	/**
	 * 商品ID
	 */
	private String goodsId;
	/**
	 * 商品名
	 */
	private String goodsName;

	/**
	 * 売上日付
	 */
	private Timestamp salOpenDate;

	/**
	 * 利用済み金額(BigDecimal)
	 */
	private BigDecimal used_price_dec;

	/**
	 * @return working_mins
	 */
	public Long getWorking_mins() {
		return working_mins;
	}
	/**
	 * @param working_mins 設定する
	 */
	public void setWorking_mins(Long working_mins) {
		this.working_mins = working_mins;
	}

	/**
	 * @return sale_proceeds
	 */
	public Long getSale_proceeds() {
		return sale_proceeds;
	}
	/**
	 * @param sale_proceeds 設定する
	 */
	public void setSale_proceeds(Long sale_proceeds) {
		this.sale_proceeds = sale_proceeds;
	}

	/**
	 * @return head_count
	 */
	public Long getHead_count() {
		return head_count;
	}
	/**
	 * @param head_count 設定する
	 */
	public void setHead_count(Long head_count) {
		this.head_count = head_count;
	}

	/**
	 * @return used_price
	 */
	public Long getUsed_price() {
		return used_price;
	}
	/**
	 * @param used_price 設定する
	 */
	public void setUsed_price(Long used_price) {
		this.used_price = used_price;
	}

	/**
	 * @return goodsId
	 */
	public String getGoodsId() {
		return goodsId;
	}
	/**
	 * @param goodsId 設定する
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
	 * @param goodsId 設定する
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	public Timestamp getSalOpenDate() {
		return salOpenDate;
	}
	public void setSalOpenDate(Timestamp salOpenDate) {
		this.salOpenDate = salOpenDate;
	}

	/**
	 * @return used_price_dec
	 */
	public BigDecimal getUsed_price_dec() {
		return used_price_dec;
	}

	/**
	 * @param used_price_dec セットする used_price_dec
	 */
	public void setUsed_price_dec(BigDecimal used_price_dec) {
		this.used_price_dec = used_price_dec;
	}

}

