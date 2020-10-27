/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 消費税増税の商品金額事前変更DTO
 * @author kakuta
 *
 */
public class GoodsGoodsPriceNewInputDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3075660867854199264L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 商品ID
	 */
	private String gdsGoodsId;
	/**
	 * 商品グループ
	 */
	private String goodsGroup;
	/**
	 * 商品名
	 */
	private String gdsGoodsName;
	/**
	 * 商品金額フラグ（0：一括、1：店舗ごと）
	 */
	private String gdsGoodsPriceFlg;
	/**
	 * 売上区分
	 */
	private String gdsSalesKbn;
	/**
	 * チケット（回数券）区分
	 */
	private String gdsTicketKbn;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 店舗名
	 */
	private String ofName;
	/**
	 * 商品金額(税込)
	 */
	private Integer gddGoodsPrice;
	/**
	 * 新商品金額(税込)
	 */
	private Integer goodsPriceNew;
	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;
	/**
	 * 商品グループ表示順序
	 */
	private Integer ggDspOrder;
	/**
	 * 回目
	 */
	private Integer roundNo;
	/**
	 * 施術名称
	 */
	private String ctdName;
	/**
	 * 施術時間
	 */
	private Timestamp workingMins;
	/**
	 * 利用金額
	 */
	private Integer availablePrice;
	/**
	 * 新利用金額
	 */
	private Integer availablePriceNew;
	/**
	 * 工程ID
	 */
	private Integer processId;
	/**
	 * 工程名称
	 */
	private String processName;
	/**
	 * 工程詳細表示順序
	 */
	private Integer pdDispOrder;
	/**
	 * 金額分配率区分（1:円、2:%）
	 */
	private Integer moneyDivisionKbn;
	/**
	 * 金額分配率
	 */
	private Integer moneyDivision;
	/**
	 * 新金額分配率
	 */
	private Integer moneyDivisionNew;
	/**
	 * 商品個別消費税コード
	 */
	private Integer gdsGoodsTaxCd;
	/**
	 * 新商品個別消費税コード
	 */
	private Integer goodsTaxCdNew;
	/**
	 * 商品原価
	 */
	private Integer gddGoodsCost;
	/**
	 * 新商品原価
	 */
	private Integer goodsCostNew;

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
	 * @param gdsGoodsId セットする gdsGoodsId
	 */
	public void setGdsGoodsId(String gdsGoodsId) {
		this.gdsGoodsId = gdsGoodsId;
	}

	/**
	 * @return gdsGoodsId
	 */
	public String getGdsGoodsId() {
		return gdsGoodsId;
	}

	/**
	 * @param goodsGroup セットする gdsGoodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 * @return goodsGroup
	 */
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param gdsGoodsName セットする gdsGoodsName
	 */
	public void setGdsGoodsName(String gdsGoodsName) {
		this.gdsGoodsName = gdsGoodsName;
	}

	/**
	 * @return gdsGoodsName
	 */
	public String getGdsGoodsName() {
		return gdsGoodsName;
	}

	/**
	 * @param gdsGoodsPriceFlg セットする gdsGoodsPriceFlg
	 */
	public void setGdsGoodsPriceFlg(String gdsGoodsPriceFlg) {
		this.gdsGoodsPriceFlg = gdsGoodsPriceFlg;
	}

	/**
	 * @return gdsGoodsPriceFlg
	 */
	public String getGdsGoodsPriceFlg() {
		return gdsGoodsPriceFlg;
	}

	/**
	 * @param gdsSalesKbn セットする gdsSalesKbn
	 */
	public void setGdsSalesKbn(String gdsSalesKbn) {
		this.gdsSalesKbn = gdsSalesKbn;
	}

	/**
	 * @return gdsSalesKbn
	 */
	public String getGdsSalesKbn() {
		return gdsSalesKbn;
	}

	/**
	 * @param gdsTicketKbn セットする gdsTicketKbn
	 */
	public void setGdsTicketKbn(String gdsTicketKbn) {
		this.gdsTicketKbn = gdsTicketKbn;
	}

	/**
	 * @return gdsTicketKbn
	 */
	public String getGdsTicketKbn() {
		return gdsTicketKbn;
	}

	/**
	 * @param goodsPrice セットする goodsPrice
	 */
	public void setGddGoodsPrice(Integer gddGoodsPrice) {
		this.gddGoodsPrice = gddGoodsPrice;
	}

	/**
	 * @return goodsPrice
	 */
	public Integer getGddGoodsPrice() {
		return gddGoodsPrice;
	}

	/**
	 * @param goodsGroupName セットする goodsGroupName
	 */
	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
	}

	/**
	 * @return goodsGroupName
	 */
	public String getGoodsGroupName() {
		return goodsGroupName;
	}

	/**
	 * @param ggDspOrder セットする ggDspOrder
	 */
	public void setGgDspOrder(Integer ggDspOrder) {
		this.ggDspOrder = ggDspOrder;
	}

	/**
	 * @return ggDspOrder
	 */
	public Integer getGgDspOrder() {
		return ggDspOrder;
	}

	/**
	 * @param roundNo セットする roundNo
	 */
	public void setRoundNo(Integer roundNo) {
		this.roundNo = roundNo;
	}

	/**
	 * @return roundNo
	 */
	public Integer getRoundNo() {
		return roundNo;
	}

	/**
	 * @param ctdName セットする ctdName
	 */
	public void setCtdName(String ctdName) {
		this.ctdName = ctdName;
	}

	/**
	 * @return ctdName
	 */
	public String getCtdName() {
		return ctdName;
	}

	/**
	 * @param workingMins セットする workingMins
	 */
	public void setWorkingMins(Timestamp workingMins) {
		this.workingMins = workingMins;
	}

	/**
	 * @return workingMins
	 */
	public Timestamp getWorkingMins() {
		return workingMins;
	}

	/**
	 * @param availablePrice セットする availablePrice
	 */
	public void setAvailablePrice(Integer availablePrice) {
		this.availablePrice = availablePrice;
	}

	/**
	 * @return availablePrice
	 */
	public Integer getAvailablePrice() {
		return availablePrice;
	}

	/**
	 * @param pdDispOrder セットする pdDispOrder
	 */
	public void setPdDispOrder(Integer pdDispOrder) {
		this.pdDispOrder = pdDispOrder;
	}

	/**
	 * @return pdDispOrder
	 */
	public Integer getPdDispOrder() {
		return pdDispOrder;
	}

	/**
	 * @param moneyDivision セットする moneyDivision
	 */
	public void setMoneyDivision(Integer moneyDivision) {
		this.moneyDivision = moneyDivision;
	}

	/**
	 * @return moneyDivision
	 */
	public Integer getMoneyDivision() {
		return moneyDivision;
	}

	/**
	 * @param moneyDivisionKbn セットする moneyDivisionKbn
	 */
	public void setMoneyDivisionKbn(Integer moneyDivisionKbn) {
		this.moneyDivisionKbn = moneyDivisionKbn;
	}

	/**
	 * @return moneyDivisionKbn
	 */
	public Integer getMoneyDivisionKbn() {
		return moneyDivisionKbn;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param processId セットする processId
	 */
	public void setProcessId(Integer processId) {
		this.processId = processId;
	}

	/**
	 * @return processId
	 */
	public Integer getProcessId() {
		return processId;
	}

	/**
	 * @param processName セットする processName
	 */
	public void setProcessName(String processName) {
		this.processName = processName;
	}

	/**
	 * @return processName
	 */
	public String getProcessName() {
		return processName;
	}

	/**
	 * @param goodsPriceNew セットする goodsPriceNew
	 */
	public void setGoodsPriceNew(Integer goodsPriceNew) {
		this.goodsPriceNew = goodsPriceNew;
	}

	/**
	 * @return goodsPriceNew
	 */
	public Integer getGoodsPriceNew() {
		return goodsPriceNew;
	}

	/**
	 * @param moneyDivisionNew セットする moneyDivisionNew
	 */
	public void setMoneyDivisionNew(Integer moneyDivisionNew) {
		this.moneyDivisionNew = moneyDivisionNew;
	}

	/**
	 * @return moneyDivisionNew
	 */
	public Integer getMoneyDivisionNew() {
		return moneyDivisionNew;
	}

	/**
	 * @param availablePriceNew セットする availablePriceNew
	 */
	public void setAvailablePriceNew(Integer availablePriceNew) {
		this.availablePriceNew = availablePriceNew;
	}

	/**
	 * @return availablePriceNew
	 */
	public Integer getAvailablePriceNew() {
		return availablePriceNew;
	}

	/**
	 * @return gdsGoodsTaxCd
	 */
	public Integer getGdsGoodsTaxCd() {
		return gdsGoodsTaxCd;
	}

	/**
	 * @param gdsGoodsTaxCd セットする gdsGoodsTaxCd
	 */
	public void setGdsGoodsTaxCd(Integer gdsGoodsTaxCd) {
		this.gdsGoodsTaxCd = gdsGoodsTaxCd;
	}

	/**
	 * @return goodsTaxCdNew
	 */
	public Integer getGoodsTaxCdNew() {
		return goodsTaxCdNew;
	}

	/**
	 * @param goodsTaxCdNew セットする goodsTaxCdNew
	 */
	public void setGoodsTaxCdNew(Integer goodsTaxCdNew) {
		this.goodsTaxCdNew = goodsTaxCdNew;
	}

	/**
	 * @return gddGoodsCost
	 */
	public Integer getGddGoodsCost() {
		return gddGoodsCost;
	}

	/**
	 * @param gddGoodsCost 設定する gddGoodsCost
	 */
	public void setGddGoodsCost(Integer gddGoodsCost) {
		this.gddGoodsCost = gddGoodsCost;
	}

	/**
	 * @return goodsCostNew
	 */
	public Integer getGoodsCostNew() {
		return goodsCostNew;
	}

	/**
	 * @param goodsCostNew セットする goodsCostNew
	 */
	public void setGoodsCostNew(Integer goodsCostNew) {
		this.goodsCostNew = goodsCostNew;
	}
}
