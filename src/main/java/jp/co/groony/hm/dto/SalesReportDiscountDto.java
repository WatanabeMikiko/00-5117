/**
 * 店舗、担当ごと割引帳票
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;


/**
 * 店舗、担当ごと割引帳票 Dto
 *
 * @author abe
 */
public class SalesReportDiscountDto  implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2004597243376587050L;

//	/**
//	 * 特定名目割引(商品割引)クラス
//	 */
//	public final class SpecialGoodsItem implements Serializable {
//
//		/**
//		 * serialVersionUID
//		 */
//		private static final long serialVersionUID = -7704705963537481362L;
//
//		private Integer	specialDiscountId;		// 特別割引名目ID
//		private String	specialDiscountName;	// 特別割引名目
//		private Long	sp_discount_tech;		// 技術割引
//		private Long	sp_discount_sell;		// 店販割引
//		private Long	sp_discount_ticket;		// チケット割引
//
//		// 特別割引名目ID
//		public void setSpecialDiscountId(Integer specialDiscountId) {
//			this.specialDiscountId = specialDiscountId;
//		}
//		public Integer getSpecialDiscountId() {
//			return specialDiscountId;
//		}
//
//		// 特別割引名目
//		public void setSpecialDiscountName(String specialDiscountName) {
//			this.specialDiscountName = specialDiscountName;
//		}
//		public String getSpecialDiscountName() {
//			return specialDiscountName;
//		}
//
//		// 技術割引
//		public void setSp_discount_tech(Long sp_discount_tech) {
//			this.sp_discount_tech = sp_discount_tech;
//		}
//		public Long getSp_discount_tech() {
//			return sp_discount_tech;
//		}
//
//		// 店販割引
//		public void setSp_discount_sell(Long sp_discount_sell) {
//			this.sp_discount_sell = sp_discount_sell;
//		}
//		public Long getSp_discount_sell() {
//			return sp_discount_sell;
//		}
//
//		// チケット割引
//		public void setSp_discount_ticket(Long sp_discount_ticket) {
//			this.sp_discount_ticket = sp_discount_ticket;
//		}
//		public Long getSp_discount_ticket() {
//			return sp_discount_ticket;
//		}
//
//	}
//
//	/**
//	 * 特定名目割引(合計割引)クラス
//	 */
//	public final class SpecialTotalItem implements Serializable {
//
//		/**
//		 * serialVersionUID
//		 */
//		private static final long serialVersionUID = 7197026204415738592L;
//
//		private Integer	specialDiscountId;		// 特別割引名目ID
//		private String	specialDiscountName;	// 特別割引名目
//		private Long	sp_discount;			// 合計割引
//
//		// 特別割引名目ID
//		public void setSpecialDiscountId(Integer specialDiscountId) {
//			this.specialDiscountId = specialDiscountId;
//		}
//		public Integer getSpecialDiscountId() {
//			return specialDiscountId;
//		}
//
//		// 特別割引名目
//		public void setSpecialDiscountName(String specialDiscountName) {
//			this.specialDiscountName = specialDiscountName;
//		}
//		public String getSpecialDiscountName() {
//			return specialDiscountName;
//		}
//
//		// 技術割引
//		public void setSp_discount(Long sp_discount) {
//			this.sp_discount = sp_discount;
//		}
//		public Long getSp_discount() {
//			return sp_discount;
//		}
//	}

	/**
	 * 売上営業日
	 */
	private Timestamp salOpenDate;
	/**
	 * 総割引
	 */
	private Long discount_all;
	/**
	 * 総来客数
	 */
	private Long total_head;
	/**
	 * 一般割引 技術割引
	 */
	private Long discount_tech;
	/**
	 * 一般割引 店販割引
	 */
	private Long discount_sell;
	/**
	 * 一般割引 チケット割引
	 */
	private Long discount_ticket;
	/**
	 * 一般割引 合計割引
	 */
	private Long discount_total;
	/**
	 * POSクーポン割引 技術割引
	 */
	private Long discount_coupon_tech;
	/**
	 * POSクーポン割引 店販割引
	 */
	private Long discount_coupon_sell;
	/**
	 * POSクーポン割引 チケット割引
	 */
	private Long discount_coupon_ticket;
	/**
	 * POSクーポン割引 合計割引
	 */
	private Long coupon_total;
	/**
	 * ポイント割引 合計割引
	 */
	private Long use_point;
	/**
	 * 社販割引 合計割引
	 */
	private Long discount_company;
	/**
	 * マイレージ割引 合計割引
	 */
	private Long discount_kokyaku_mileage;

	// ----- 特定名目割引 -----
	/**
	 * 特定名目(商品割引)割引
	 */
	private List<SalesReportDiscountGoodsDto>	specialGoodsItems;

	/**
	 * 特定名目(商品割引)割引数
	 */
	private int specialGoodsCount;

	/**
	 * 特定名目(合計割引)割引
	 */
	private List<SalesReportDiscountTotalDto>	specialTotalItems;

	/**
	 * 特定名目(合計割引)割引数
	 */
	private int specialTotalCount;

	// ----- 割引券割引 -----
	/**
	 * 割引券(商品割引)割引
	 */
	private List<SalesReportDiscountTicketGoodsDto> discountTicketGoodsItems;

	/**
	 * 割引券(商品割引)割引数
	 */
	private int discountTicketGoodsCount;

	/**
	 * 割引券(合計割引)割引
	 */
	private List<SalesReportDiscountTicketTotalDto> discountTicketTotalItems;

	/**
	 * 割引券(合計割引)割引数
	 */
	private int discountTicketTotalCount;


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
	 * @return discount_all
	 */
	public Long getDiscount_all() {
		return discount_all;
	}
	/**
	 * @param setDiscount_all 設定する
	 */
	public void setDiscount_all(Long discount_all) {
		this.discount_all = discount_all;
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
	 * @return discount_tech
	 */
	public Long getDiscount_tech() {
		return discount_tech;
	}
	/**
	 * @param discount_tech 設定する
	 */
	public void setDiscount_tech(Long discount_tech) {
		this.discount_tech = discount_tech;
	}

	/**
	 * @return discount_sell
	 */
	public Long getDiscount_sell() {
		return discount_sell;
	}
	/**
	 * @param discount_sell 設定する
	 */
	public void setDiscount_sell(Long discount_sell) {
		this.discount_sell = discount_sell;
	}

	/**
	 * @return discount_ticket
	 */
	public Long getDiscount_ticket() {
		return discount_ticket;
	}
	/**
	 * @param discount_ticket 設定する
	 */
	public void setDiscount_ticket(Long discount_ticket) {
		this.discount_ticket = discount_ticket;
	}

	/**
	 * @return discount_total
	 */
	public Long getDiscount_total() {
		return discount_total;
	}
	/**
	 * @param discount_total 設定する
	 */
	public void setDiscount_total(Long discount_total) {
		this.discount_total = discount_total;
	}

	/**
	 * @return discount_coupon_tech
	 */
	public Long getDiscount_coupon_tech() {
		return discount_coupon_tech;
	}
	/**
	 * @param discount_coupon_tech 設定する
	 */
	public void setDiscount_coupon_tech(Long discount_coupon_tech) {
		this.discount_coupon_tech = discount_coupon_tech;
	}

	/**
	 * @return discount_coupon_sell
	 */
	public Long getDiscount_coupon_sell() {
		return discount_coupon_sell;
	}
	/**
	 * @param discount_coupon_sell 設定する
	 */
	public void setDiscount_coupon_sell(Long discount_coupon_sell) {
		this.discount_coupon_sell = discount_coupon_sell;
	}

	/**
	 * @return discount_coupon_ticket
	 */
	public Long getDiscount_coupon_ticket() {
		return discount_coupon_ticket;
	}
	/**
	 * @param discount_coupon_ticket 設定する
	 */
	public void setDiscount_coupon_ticket(Long discount_coupon_ticket) {
		this.discount_coupon_ticket = discount_coupon_ticket;
	}

	/**
	 * @return coupon_total
	 */
	public Long getCoupon_total() {
		return coupon_total;
	}
	/**
	 * @param coupon_total 設定する
	 */
	public void setCoupon_total(Long coupon_total) {
		this.coupon_total = coupon_total;
	}

	/**
	 * @return use_point
	 */
	public Long getUse_point() {
		return use_point;
	}
	/**
	 * @param use_point 設定する
	 */
	public void setUse_point(Long use_point) {
		this.use_point = use_point;
	}

	/**
	 * @return discount_company
	 */
	public Long getDiscount_company() {
		return discount_company;
	}
	/**
	 * @param discount_company 設定する
	 */
	public void setDiscount_company(Long discount_company) {
		this.discount_company = discount_company;
	}

	// ----- 特定名目割引 -----
	/**
	 * @return specialGoodsItems
	 */
	public List<SalesReportDiscountGoodsDto> getSpecialGoodsItems() {
		return specialGoodsItems;
	}
	/**
	 * @param specialGoodsItems 設定する
	 */
	public void setSpecialGoodsItems(List<SalesReportDiscountGoodsDto> specialGoodsItems) {
		this.specialGoodsItems = specialGoodsItems;
	}

	/**
	 * @return specialGoodsCount
	 */
	public int getSpecialGoodsCount() {
		return specialGoodsCount;
	}
	/**
	 * @param specialGoodsCount 設定する
	 */
	public void setSpecialGoodsCount(int specialGoodsCount) {
		this.specialGoodsCount = specialGoodsCount;
	}

	/**
	 * @return specialTotalItems
	 */
	public List<SalesReportDiscountTotalDto> getSpecialTotalItems() {
		return specialTotalItems;
	}
	/**
	 * @param specialTotalItems 設定する
	 */
	public void setSpecialTotalItems(List<SalesReportDiscountTotalDto> specialTotalItems) {
		this.specialTotalItems = specialTotalItems;
	}

	/**
	 * @return specialTotalCount
	 */
	public int getSpecialTotalCount() {
		return specialTotalCount;
	}
	/**
	 * @param specialTotalCount 設定する
	 */
	public void setSpecialTotalCount(int specialTotalCount) {
		this.specialTotalCount = specialTotalCount;
	}

	// ----- 割引券割引 -----
	/**
	 * @return discountTicketGoodsItems
	 */
	public List<SalesReportDiscountTicketGoodsDto> getDiscountTicketGoodsItems() {
		return discountTicketGoodsItems;
	}
	/**
	 * @param discountTicketGoodsItems 設定する
	 */
	public void setDiscountTicketGoodsItems(List<SalesReportDiscountTicketGoodsDto> discountTicketGoodsItems) {
		this.discountTicketGoodsItems = discountTicketGoodsItems;
	}

	/**
	 * @return discountTicketGoodsCount
	 */
	public int getDiscountTicketGoodsCount() {
		return discountTicketGoodsCount;
	}
	/**
	 * @param discountTicketGoodsCount 設定する
	 */
	public void setDiscountTicketGoodsCount(int discountTicketGoodsCount) {
		this.discountTicketGoodsCount = discountTicketGoodsCount;
	}

	/**
	 * @return discountTicketTotalItems
	 */
	public List<SalesReportDiscountTicketTotalDto> getDiscountTicketTotalItems() {
		return discountTicketTotalItems;
	}
	/**
	 * @param discountTicketTotalItems 設定する
	 */
	public void setDiscountTicketTotalItems(List<SalesReportDiscountTicketTotalDto> discountTicketTotalItems) {
		this.discountTicketTotalItems = discountTicketTotalItems;
	}

	/**
	 * @return discountTicketTotalCount
	 */
	public int getDiscountTicketTotalCount() {
		return discountTicketTotalCount;
	}
	/**
	 * @param discountTicketTotalCount 設定する
	 */
	public void setDiscountTicketTotalCount(int discountTicketTotalCount) {
		this.discountTicketTotalCount = discountTicketTotalCount;
	}

	/**
	 * @return discount_kokyaku_mileage
	 */
	public Long getDiscount_kokyaku_mileage() {
		return discount_kokyaku_mileage;
	}

	/**
	 * @param discount_kokyaku_mileage セットする discount_kokyaku_mileage
	 */
	public void setDiscount_kokyaku_mileage(Long discount_kokyaku_mileage) {
		this.discount_kokyaku_mileage = discount_kokyaku_mileage;
	}

}
