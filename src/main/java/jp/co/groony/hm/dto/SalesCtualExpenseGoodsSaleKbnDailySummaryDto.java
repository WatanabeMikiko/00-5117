/**
 *
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別実費・物販区分集計
 * @author a.satou
 *
 */
@Bean(table="sales_ctual_expense_goods_sale_kbn_daily_summary")
public class SalesCtualExpenseGoodsSaleKbnDailySummaryDto {

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 汎用コード
	 */
	private String hanyouCd;
	/**
	 * アイテムコード
	 */
	private String itemCd;
	/**
	 * 営業日
	 */
	private String openDate;
	/**
	 * アイテム名
	 */
	private String itemName;
	/**
	 * 並び順
	 */
	private Integer dspOrder;
	/**
	 * 売上金額[現金]
	 */
	private Long salesAmountCash;
	/**
	 * 売上金額[クレジット]
	 */
	private Long salesAmountCredit;
	/**
	 * 売上金額
	 */
	private Long salesAmount;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日時
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日時
	 */
	private Timestamp timeStamp;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return hanyouCd
	 */
	@Column("hanyou_cd")
	public String getHanyouCd() {
		return hanyouCd;
	}

	/**
	 * @param hanyouCd セットする hanyouCd
	 */
	public void setHanyouCd(String hanyouCd) {
		this.hanyouCd = hanyouCd;
	}

	/**
	 * @return itemCd
	 */
	@Column("item_cd")
	public String getItemCd() {
		return itemCd;
	}

	/**
	 * @param itemCd セットする itemCd
	 */
	public void setItemCd(String itemCd) {
		this.itemCd = itemCd;
	}

	/**
	 * @return openDate
	 */
	@Column("open_date")
	public String getOpenDate() {
		return openDate;
	}

	/**
	 * @param openDate セットする openDate
	 */
	public void setOpenDate(String openDate) {
		this.openDate = openDate;
	}

	/**
	 * @return itemName
	 */
	@Column("item_name")
	public String getItemName() {
		return itemName;
	}

	/**
	 * @param itemName セットする itemName
	 */
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	/**
	 * @return dspOrder
	 */
	@Column("dsp_order")
	public Integer getDspOrder() {
		return dspOrder;
	}

	/**
	 * @param dspOrder セットする dspOrder
	 */
	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}

	/**
	 * @return salesAmountCash
	 */
	@Column("sales_amount_cash")
	public Long getSalesAmountCash() {
		return salesAmountCash;
	}

	/**
	 * @param salesAmountCash セットする salesAmountCash
	 */
	public void setSalesAmountCash(Long salesAmountCash) {
		this.salesAmountCash = salesAmountCash;
	}

	/**
	 * @return salesAmountCredit
	 */
	@Column("sales_amount_credit")
	public Long getSalesAmountCredit() {
		return salesAmountCredit;
	}

	/**
	 * @param salesAmountCredit セットする salesAmountCredit
	 */
	public void setSalesAmountCredit(Long salesAmountCredit) {
		this.salesAmountCredit = salesAmountCredit;
	}

	/**
	 * @return salesAmount
	 */
	@Column("sales_amount")
	public Long getSalesAmount() {
		return salesAmount;
	}

	/**
	 * @param salesAmount セットする salesAmount
	 */
	public void setSalesAmount(Long salesAmount) {
		this.salesAmount = salesAmount;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return timeStamp
	 */
	@Column("upd_date")
	public Timestamp getTimeStamp() {
		return timeStamp;
	}

	/**
	 * @param timeStamp セットする timeStamp
	 */
	public void setTimeStamp(Timestamp timeStamp) {
		this.timeStamp = timeStamp;
	}

}
