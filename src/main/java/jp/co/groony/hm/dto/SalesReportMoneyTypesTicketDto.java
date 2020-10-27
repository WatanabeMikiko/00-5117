/**
 * 店舗、担当ごと金種別帳票
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 金種別売上 チケット（コース or チャージ）ごとの売上クラス
 *
 */
public class SalesReportMoneyTypesTicketDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -623488167748722220L;

	private String	goodsId;			// 商品ID
	private String	goodsName;			// 商品名
	private Long	goodsSales;			// 売上額
	private Long	goodsHeadCount;		// 客数
	private boolean courseTicket;		// コースチケット:true その他:false

	/**
	 * 売上日付
	 */
	private Timestamp salOpenDate;

	public SalesReportMoneyTypesTicketDto() {
		this.goodsSales = 0L;
		this.goodsHeadCount = 0L;
	}

	// 商品ID
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}
	public String getGoodsId() {
		return goodsId;
	}

	// 商品名
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}
	public String getGoodsName() {
		return goodsName;
	}

	// 売上額
	public void setGoodsSales(Long goodsSales) {
		this.goodsSales = goodsSales;
	}
	public Long getGoodsSales() {
		return goodsSales;
	}

	// 客数
	public void setGoodsHeadCount(Long goodsHeadCount) {
		this.goodsHeadCount = goodsHeadCount;
	}
	public Long getGoodsHeadCount() {
		return goodsHeadCount;
	}

	// コースチケット
	public void setCourseTicket(boolean courseTicket) {
		this.courseTicket = courseTicket;
	}
	public boolean isCourseTicket() {
		return courseTicket;
	}

	public Timestamp getSalOpenDate() {
		return salOpenDate;
	}

	public void setSalOpenDate(Timestamp salOpenDate) {
		this.salOpenDate = salOpenDate;
	}

}
