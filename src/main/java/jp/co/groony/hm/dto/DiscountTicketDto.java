/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 割引マスタdto
 * @author t.mukaiyama
 */
@Bean(table="discount_ticket")
public class DiscountTicketDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7653327804055276792L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 割引券ID
	 */
	private Integer discountTicketId;
	/**
	 * 割引券名称
	 */
	private String discountTicketTitle;
	/**
	 * 割引内容(割引区分)
	 */
	private String discountTicketKbn;
	/**
	 * 割引額
	 */
	private Integer discountTicketPrice;
	/**
	 * 割引率
	 */
	private Integer discountTicketPercent;
	/**
	 * 割引範囲(割引種別)
	 */
	private String discountTicketSyu;
	/**
	 * 表示順序
	 */
	private Integer dispOrder;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日付
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日付
	 */
	private Timestamp timestamp;
	/**
	 * ポイント利用
	 */
	private Integer discountTicketUsePoint;

	/**
	 * @return 会社コードを返す
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param 会社コードをセットする
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return 割引券IDを返す
	 */
	@Column("discount_ticket_id")
	public Integer getDiscountTicketId() {
		return discountTicketId;
	}

	/**
	 * @param 割引マスタIDをセットする
	 */
	public void setDiscountTicketId(Integer discountTicketId) {
		this.discountTicketId = discountTicketId;
	}

	/**
	 * @return 割引券名称を返す
	 */
	@Column("discount_ticket_title")
	public String getDiscountTicketTitle() {
		return discountTicketTitle;
	}

	/**
	 * @param 割引券名称をセットする
	 */
	public void setDiscountTicketTitle(String discountTicketTitle) {
		this.discountTicketTitle = discountTicketTitle;
	}

	/**
	 * @return 割引内容(割引区分)を返す
	 */
	@Column("discount_ticket_kbn")
	public String getDiscountTicketKbn() {
		return discountTicketKbn;
	}

	/**
	 * @param 割引内容(割引区分)をセットする
	 */
	public void setDiscountTicketKbn(String discountTicketKbn) {
		this.discountTicketKbn = discountTicketKbn;
	}

	/**
	 * @return 割引額を返す
	 */
	@Column("discount_ticket_price")
	public Integer getDiscountTicketPrice() {
		return discountTicketPrice;
	}

	/**
	 * @param 割引額をセットする
	 */
	public void setDiscountTicketPrice(Integer discountTicketPrice) {
		this.discountTicketPrice = discountTicketPrice;
	}

	/**
	 * @return 割引率を返す
	 */
	@Column("discount_ticket_percent")
	public Integer getDiscountTicketPercent() {
		return discountTicketPercent;
	}

	/**
	 * @param 割引率をセットする
	 */
	public void setDiscountTicketPercent(Integer discountTicketPercent) {
		this.discountTicketPercent = discountTicketPercent;
	}

	/**
	 * @return 割引範囲(割引種別)を返す
	 */
	@Column("discount_ticket_syu")
	public String getDiscountTicketSyu() {
		return discountTicketSyu;
	}

	/**
	 * @param 割引範囲(割引種別)をセットする
	 */
	public void setDiscountTicketSyu(String discountTicketSyu) {
		this.discountTicketSyu = discountTicketSyu;
	}

	/**
	 * @return 表示順序を返す
	 */
	@Column("disp_order")
	public Integer getDispOrder() {
		return dispOrder;
	}

	/**
	 * @param 表示順序をセットする
	 */
	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

	/**
	 * @return 登録ユーザを帰す
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param 登録ユーザをセットする
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return 登録日付を返す
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param 登録日付をセットする
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return 更新ユーザを帰す
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param 更新ユーザをセットする
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return 更新日付を返す
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param 更新日付をセットする
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return ポイント利用を返す
	 */
	public Integer getDiscountTicketUsePoint() {
		return discountTicketUsePoint;
	}

	/**
	 * @param ポイント利用をセットする
	 */
	public void setDiscountTicketUsePoint(Integer discountTicketUsePoint) {
		this.discountTicketUsePoint = discountTicketUsePoint;
	}

}
