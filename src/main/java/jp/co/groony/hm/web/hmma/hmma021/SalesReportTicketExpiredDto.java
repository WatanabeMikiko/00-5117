/**
 * 店舗ごとチケット期限切れ帳票
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

/**
 * 店舗ごとチケット期限切れ帳票 Dto
 *
 * @author abe
 */
public class SalesReportTicketExpiredDto  implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1405021274503346190L;

	/**
	 * 期限切れチケットクラス
	 */
	public final class TicketExpiredItem implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = -3605767841767185311L;

		/**
		 * 期限切れ額
		 */

		private Long limit_price;
		/**
		 * 件数
		 */
		private Long limit_count;

		/**
		 * 商品ID
		 */
		private String goodsId;
		/**
		 * 商品名
		 */
		private String goodsName;

		/**
		 * @return limit_price
		 */
		public Long getLimit_price() {
			return limit_price;
		}
		/**
		 * @param limit_price 設定する
		 */
		public void setLimit_price(Long limit_price) {
			this.limit_price = limit_price;
		}

		/**
		 * @return limit_count
		 */
		public Long getLimit_count() {
			return limit_count;
		}
		/**
		 * @param limit_count 設定する
		 */
		public void setLimit_count(Long limit_count) {
			this.limit_count = limit_count;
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

	}


	/**
	 * 売上営業日
	 */
	private Timestamp salOpenDate;
	/**
	 * 総期限切れ額
	 */
	private Long total_limit_price;
	/**
	 * 総件数
	 */
	private Long total_limit_count;


	// ----- 期限切れチケット -----
	/**
	 * 期限切れコースチケット
	 */
	private List<TicketExpiredItem>	courseTicketItems;

	/**
	 * 期限切れコースチケット件数
	 */
	private int courseTicketCount;

	/**
	 * 期限切れチャージチケット
	 */
	private List<TicketExpiredItem>	chargeTicketItems;

	/**
	 * 期限切れチャージチケット件数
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
	 * @return total_limit_price
	 */
	public Long getTotal_limit_price() {
		return total_limit_price;
	}
	/**
	 * @param total_limit_price 設定する
	 */
	public void setTotal_limit_price(Long total_limit_price) {
		this.total_limit_price = total_limit_price;
	}

	/**
	 * @return total_limit_count
	 */
	public Long getTotal_limit_count() {
		return total_limit_count;
	}
	/**
	 * @param total_limit_count 設定する
	 */
	public void setTotal_limit_count(Long total_limit_count) {
		this.total_limit_count = total_limit_count;
	}


	/**
	 * @return courseTicketItems
	 */
	public List<TicketExpiredItem> getCourseTicketItems() {
		return courseTicketItems;
	}
	/**
	 * @param courseTicketItems 設定する
	 */
	public void setCourseTicketItems(List<TicketExpiredItem> courseTicketItems) {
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
	public List<TicketExpiredItem> getChargeTicketItems() {
		return chargeTicketItems;
	}
	/**
	 * @param chargeTicketItems 設定する
	 */
	public void setChargeTicketItems(List<TicketExpiredItem> chargeTicketItems) {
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

}
