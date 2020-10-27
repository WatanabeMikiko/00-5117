/**
 * 
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別チケット期限切れ集計DTO
 * @author kakuta
 *
 */
@Bean(table="sales_ticket_expiration_daily_summary")
public class SalesTicketExpirationDailySummaryDto {

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 営業日
	 */
	private String openDate;
	/**
	 * 商品ID
	 */
	private String goodsId;
	/**
	 * チケット名
	 */
	private String sellTicketName;
	/**
	 * 期限切れ額
	 */
	private Integer expirationValue;
	/**
	 * 期限切れ件数
	 */
	private Integer expirationCount;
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
	private Timestamp timestamp;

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
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId セットする goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * @return sellTicketName
	 */
	@Column("sell_ticket_name")
	public String getSellTicketName() {
		return sellTicketName;
	}

	/**
	 * @param sellTicketName セットする sellTicketName
	 */
	public void setSellTicketName(String sellTicketName) {
		this.sellTicketName = sellTicketName;
	}

	/**
	 * @return expirationValue
	 */
	@Column("expiration_value")
	public Integer getExpirationValue() {
		return expirationValue;
	}

	/**
	 * @param expirationValue セットする expirationValue
	 */
	public void setExpirationValue(Integer expirationValue) {
		this.expirationValue = expirationValue;
	}

	/**
	 * @return expirationCount
	 */
	@Column("expiration_count")
	public Integer getExpirationCount() {
		return expirationCount;
	}

	/**
	 * @param expirationCount セットする expirationCount
	 */
	public void setExpirationCount(Integer expirationCount) {
		this.expirationCount = expirationCount;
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
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
