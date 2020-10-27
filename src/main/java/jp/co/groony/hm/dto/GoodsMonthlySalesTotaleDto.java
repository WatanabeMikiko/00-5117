/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 商品別月別売上集計DTO
 * @author h.ikemoto
 *
 */
@Bean(table="goods_monthly_sales_totale")
public class GoodsMonthlySalesTotaleDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1309679120564195813L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 商品ID(オフィスコード+"-"+端末ID+"-"+シリアル)
	 */
	private String gmtGoodsId;
	/**
	 * 集計月
	 */
	private String gmtMonth;
	/**
	 * 販売数合計
	 */
	private Integer gmtAmount;
	/**
	 * 売上高合計
	 */
	private Integer gmtSalePrice;
	/**
	 * 商品グループ
	 */
	private String gmtGoodsGroup;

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
	 * @return gmtGoodsId
	 */
	@Column("gmt_goods_id")
	public String getGmtGoodsId() {
		return gmtGoodsId;
	}

	/**
	 * @param gmtGoodsId セットする gmtGoodsId
	 */
	public void setGmtGoodsId(String gmtGoodsId) {
		this.gmtGoodsId = gmtGoodsId;
	}

	/**
	 * @return gmtMonth
	 */
	@Column("gmt_month")
	public String getGmtMonth() {
		return gmtMonth;
	}

	/**
	 * @param gmtMonth セットする gmtMonth
	 */
	public void setGmtMonth(String gmtMonth) {
		this.gmtMonth = gmtMonth;
	}

	/**
	 * @return gmtAmount
	 */
	@Column("gmt_amount")
	public Integer getGmtAmount() {
		return gmtAmount;
	}

	/**
	 * @param gmtAmount セットする gmtAmount
	 */
	public void setGmtAmount(Integer gmtAmount) {
		this.gmtAmount = gmtAmount;
	}

	/**
	 * @return gmtSalePrice
	 */
	@Column("gmt_sale_price")
	public Integer getGmtSalePrice() {
		return gmtSalePrice;
	}

	/**
	 * @param gmtSalePrice セットする gmtSalePrice
	 */
	public void setGmtSalePrice(Integer gmtSalePrice) {
		this.gmtSalePrice = gmtSalePrice;
	}

	/**
	 * @return gmtGoodsGroup
	 */
	@Column("gmt_goods_group")
	public String getGmtGoodsGroup() {
		return gmtGoodsGroup;
	}

	/**
	 * @param gmtGoodsGroup セットする gmtGoodsGroup
	 */
	public void setGmtGoodsGroup(String gmtGoodsGroup) {
		this.gmtGoodsGroup = gmtGoodsGroup;
	}

}
