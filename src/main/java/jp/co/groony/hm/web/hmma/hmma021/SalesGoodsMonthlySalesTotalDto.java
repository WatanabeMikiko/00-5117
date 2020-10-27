/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.sql.Date;


/**
 * 商品別売上月報DTO
 * (営業日単位)
 * @author kakuta
 */
public class SalesGoodsMonthlySalesTotalDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4872174948191927809L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 店舗グループNO
	 */
	private Integer tenpoGroupNo;

	/**
	 * 商品コード
	 */
	private String gdsGoodsId;

	/**
	 * 商品グループ
	 */
	private String goodsGroup;

	/**
	 * 公開商品コード
	 */
	private String gdsPublicGoodsCd;

	/**
	 * 商品名
	 */
	private String gdsGoodsName;

	/**
	 * 集計月
	 */
	private String gmtMonth;

	/**
	 * 月別販売数合計
	 */
	private Integer gmtAmount;

	/**
	 * 月別売上高合計
	 */
	private Integer gmtSalePrice;

	/**
	 * 月別購入客数
	 */
	private Integer gmtHeadCount;

	/**
	 * 集計日
	 */
	private Date gdtDate;

	/**
	 * 日別販売数合計
	 */
	private Integer gdtAmount;
	
	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;

	/**
	 * @return companyCd
	 */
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
	 * @return tenpoGroupNo
	 */
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	/**
	 * @param tenpoGroupNo セットする tenpoGroupNo
	 */
	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}

	/**
	 * @return gdsGoodsId
	 */
	public String getGdsGoodsId() {
		return gdsGoodsId;
	}

	/**
	 * @param gdsGoodsId セットする gdsGoodsId
	 */
	public void setGdsGoodsId(String gdsGoodsId) {
		this.gdsGoodsId = gdsGoodsId;
	}

	/**
	 * @return gdsGoodsGroup
	 */
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param gdsGoodsGroup セットする gdsGoodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 * @return gdsPublicGoodsCd
	 */
	public String getGdsPublicGoodsCd() {
		return gdsPublicGoodsCd;
	}

	/**
	 * @param gdsPublicGoodsCd セットする gdsPublicGoodsCd
	 */
	public void setGdsPublicGoodsCd(String gdsPublicGoodsCd) {
		this.gdsPublicGoodsCd = gdsPublicGoodsCd;
	}

	/**
	 * @return gdsGoodsName
	 */
	public String getGdsGoodsName() {
		return gdsGoodsName;
	}

	/**
	 * @param gdsGoodsName セットする gdsGoodsName
	 */
	public void setGdsGoodsName(String gdsGoodsName) {
		this.gdsGoodsName = gdsGoodsName;
	}

	/**
	 * @return gmtMonth
	 */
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
	 * @return gmtHeadCount
	 */
	public Integer getGmtHeadCount() {
		return gmtHeadCount;
	}

	/**
	 * @param gmtHeadCount セットする gmtHeadCount
	 */
	public void setGmtHeadCount(Integer gmtHeadCount) {
		this.gmtHeadCount = gmtHeadCount;
	}

	/**
	 * @return gdtDate
	 */
	public Date getGdtDate() {
		return gdtDate;
	}

	/**
	 * @param gdtDate セットする gdtDate
	 */
	public void setGdtDate(Date gdtDate) {
		this.gdtDate = gdtDate;
	}

	/**
	 * @return gdtAmount
	 */
	public Integer getGdtAmount() {
		return gdtAmount;
	}

	/**
	 * @param gdtAmount セットする gdtAmount
	 */
	public void setGdtAmount(Integer gdtAmount) {
		this.gdtAmount = gdtAmount;
	}

	/**
	 * @return goodsGroupName
	 */
	public String getGoodsGroupName() {
		return goodsGroupName;
	}

	/**
	 * @param goodsGroupName セットする goodsGroupName
	 */
	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
	}
}
