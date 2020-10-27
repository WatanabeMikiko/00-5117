/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 商品棚卸明細DTO
 * @author shirokawa
 *
 */
@Bean(table="goods_stocktaking_details")
public class GoodsStocktakingDetailsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8824997125491550269L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 棚卸NO
	 */
	private Integer goodsStocktakingNo;
	/**
	 * 商品ID(オフィスコード+"-"+端末ID+"-"+シリアル)
	 */
	private String goodsId;
	/**
	 * 商品CD
	 */
	private String goodsCd;
	/**
	 * 売上区分
	 */
	private String goodsSalesKbn;
	/**
	 * 商品名
	 */
	private String goodsName;
	/**
	 * 商品グループ
	 */
	private String goodsGroup;
	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;
	/**
	 * 前回在庫数
	 */
	@PageScope
	public Integer prevGoodsStockCnt;
	/**
	 * 今回仕入数
	 */
	@PageScope
	public Integer goodsInCnt;
	/**
	 * 今回販売数
	 */
	@PageScope
	public Integer goodsOutSalesCnt;
	/**
	 * 調整分
	 */
	@PageScope
	public Integer goodsOutDisposalCnt;
	/**
	 * 移動出庫数
	 */
	@PageScope
	public Integer goodsOutMoveCnt;
	/**
	 * 移動入庫数
	 */
	@PageScope
	public Integer goodsInMoveCnt;
	/**
	 * 棚卸時在庫数
	 */
	private Integer goodsStockCnt;
	/**
	 * 棚卸時在庫数入力フラグ（入力済：true、未入力：false）
	 */
	private Boolean goodsStockCntInputFlg;
	/**
	 * 現在在庫数（計算値）
	 */
	private Integer goodsStockCalcCnt;
	/**
	 * 在庫差分
	 */
	@PageScope
	public Integer deltaGoodsStockCnt;
	/**
	 * 備考
	 */
	@PageScope
	public String goodsStockNote;
	/**
	 * 削除された商品フラグ
	 */
	private Boolean goodsDeleteFlg;
	/**
	 * 依頼ユーザ
	 */
	private String	reqUser;
	/**
	 * 依頼付
	 */
	private Timestamp reqDate;
	/**
	 * 承認ユーザ
	 */
	private String	authUser;
	/**
	 * 承認日付
	 */
	private Timestamp authDate;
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
	 * レコード更新許可有無（false：更新可能、true：更新不可）
	 */
	private Boolean updProtect;

	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * 区分
	 */
	private Integer kbn;
	/**
	 * 店舗名
	 */
	private String officeName;
	/* Add end n.shinki 日本ビューティ対応 */

	/**
	 * 税種別
	 */
	private String taxKbn;
	/**
	 * 消費税率
	 */
	private Integer taxRate;

	/**
	 * 公開商品コード
	 */
	private String gdsPublicGoodsCd;
	
	/**
	 * 商品売価
	 */
	private Integer goodsPrice;
	/**
	 * 商品原価
	 */
	private Integer goodsCost;
	
	/**
	 * 現在在庫金額
	 */
	private Integer goodsStockMoney;
	/**
	 * 現在在庫原価
	 */
	private Integer goodsStockCost;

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
	 * @return goodsStocktakingNo
	 */
	@Column("goods_stocktaking_no")
	public Integer getGoodsStocktakingNo() {
		return goodsStocktakingNo;
	}

	/**
	 * @param goodsStocktakingNo セットする goodsStocktakingNo
	 */
	public void setGoodsStocktakingNo(Integer goodsStocktakingNo) {
		this.goodsStocktakingNo = goodsStocktakingNo;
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
	 * @return goodsCd
	 */
	public String getGoodsCd() {
		return goodsCd;
	}

	/**
	 * @param goodsCd セットする goodsCd
	 */
	public void setGoodsCd(String goodsCd) {
		this.goodsCd = goodsCd;
	}

	/**
	 * @return goodsSalesKbn
	 */
	@Column("goods_sales_kbn")
	public String getGoodsSalesKbn() {
		return goodsSalesKbn;
	}

	/**
	 * @param goodsSalesKbn セットする goodsSalesKbn
	 */
	public void setGoodsSalesKbn(String goodsSalesKbn) {
		this.goodsSalesKbn = goodsSalesKbn;
	}

	/**
	 * @return goodsName
	 */
	@Column("goods_name")
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * @param goodsName セットする goodsName
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * @return goodsGroup
	 */
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup セットする goodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 * @return goodsGroupName
	 */
	@Column("goods_group_name")
	public String getGoodsGroupName() {
		return goodsGroupName;
	}

	/**
	 * @param goodsGroupName セットする goodsGroupName
	 */
	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
	}

	/**
	 * @return prevGoodsStockCnt
	 */
	@Column("prev_goods_stock_cnt")
	public Integer getPrevGoodsStockCnt() {
		if ( null != prevGoodsStockCnt ) {
			return prevGoodsStockCnt;
		} else {
			return 0;
		}
	}

	/**
	 * @param prevGoodsStockCnt セットする prevGoodsStockCnt
	 */
	public void setPrevGoodsStockCnt(Integer prevGoodsStockCnt) {
		this.prevGoodsStockCnt = prevGoodsStockCnt;
	}

	/**
	 * @return goodsInCnt
	 */
	@Column("goods_in_cnt")
	public Integer getGoodsInCnt() {
		if ( null != goodsInCnt ) {
			return goodsInCnt;
		} else {
			return 0;
		}
	}

	/**
	 * @param goodsInCnt セットする goodsInCnt
	 */
	public void setGoodsInCnt(Integer goodsInCnt) {
		this.goodsInCnt = goodsInCnt;
	}

	/**
	 * @return goodsOutSalesCnt
	 */
	@Column("goods_out_sales_cnt")
	public Integer getGoodsOutSalesCnt() {
		if ( null != goodsOutSalesCnt ) {
			return goodsOutSalesCnt;
		} else {
			return 0;
		}
	}

	/**
	 * @param goodsOutSalesCnt セットする goodsOutSalesCnt
	 */
	public void setGoodsOutSalesCnt(Integer goodsOutSalesCnt) {
		this.goodsOutSalesCnt = goodsOutSalesCnt;
	}

	/**
	 * @return goodsOutDisposalCnt
	 */
	@Column("goods_out_disposal_cnt")
	public Integer getGoodsOutDisposalCnt() {
		if ( null != goodsOutDisposalCnt ) {
			return goodsOutDisposalCnt;
		} else {
			return 0;
		}
	}

	/**
	 * @param goodsOutDisposalCnt セットする goodsOutDisposalCnt
	 */
	public void setGoodsOutDisposalCnt(Integer goodsOutDisposalCnt) {
		this.goodsOutDisposalCnt = goodsOutDisposalCnt;
	}

	/**
	 * @return goodsOutMoveCnt
	 */
	@Column("goods_out_move_cnt")
	public Integer getGoodsOutMoveCnt() {
		if ( null != goodsOutMoveCnt ) {
			return goodsOutMoveCnt;
		} else {
			return 0;
		}
	}

	/**
	 * @param goodsOutMoveCnt セットする goodsOutMoveCnt
	 */
	public void setGoodsOutMoveCnt(Integer goodsOutMoveCnt) {
		this.goodsOutMoveCnt = goodsOutMoveCnt;
	}

	/**
	 * @return goodsInMoveCnt
	 */
	@Column("goods_in_move_cnt")
	public Integer getGoodsInMoveCnt() {
		if ( null != goodsInMoveCnt ) {
			return goodsInMoveCnt;
		} else {
			return 0;
		}
	}

	/**
	 * @param goodsInMoveCnt セットする goodsInMoveCnt
	 */
	public void setGoodsInMoveCnt(Integer goodsInMoveCnt) {
		this.goodsInMoveCnt = goodsInMoveCnt;
	}

	/**
	 * @return goodsStockCnt
	 */
	@Column("goods_stock_cnt")
	public Integer getGoodsStockCnt() {
		if ( null != goodsStockCnt ) {
			return goodsStockCnt;
		} else {
			return 0;
		}
	}

	/**
	 * @param goodsStockCnt セットする goodsStockCnt
	 */
	public void setGoodsStockCnt(Integer goodsStockCnt) {
		this.goodsStockCnt = goodsStockCnt;
	}

	/**
	 * @return goodsStockCntInputFlg
	 */
	@Column("goods_stock_cnt_input_flg")
	public Boolean getGoodsStockCntInputFlg() {
		return goodsStockCntInputFlg;
	}

	/**
	 * @param goodsStockCntInputFlg セットする goodsStockCntInputFlg
	 */
	public void setGoodsStockCntInputFlg(Boolean goodsStockCntInputFlg) {
		this.goodsStockCntInputFlg = goodsStockCntInputFlg;
	}

	/**
	 * @return goodsStockCalcCnt
	 */
	@Column("goods_stock_calc_cnt")
	public Integer getGoodsStockCalcCnt() {
		if ( null != goodsStockCalcCnt ) {
			return goodsStockCalcCnt;
		} else {
			return 0;
		}
	}

	/**
	 * @param goodsStockCalcCnt セットする goodsStockCalcCnt
	 */
	public void setGoodsStockCalcCnt(Integer goodsStockCalcCnt) {
		this.goodsStockCalcCnt = goodsStockCalcCnt;
	}

	/**
	 * @return deltaGoodsStockCnt
	 */
	@Column("delta_goods_stock_cnt")
	public Integer getDeltaGoodsStockCnt() {
		if ( null != deltaGoodsStockCnt ) {
			return deltaGoodsStockCnt;
		} else {
			return 0;
		}
	}

	/**
	 * @param deltaGoodsStockCnt セットする deltaGoodsStockCnt
	 */
	public void setDeltaGoodsStockCnt(Integer deltaGoodsStockCnt) {
		this.deltaGoodsStockCnt = deltaGoodsStockCnt;
	}

	/**
	 * @return goodsStockNote
	 */
	@Column("goods_stock_note")
	public String getGoodsStockNote() {
		return goodsStockNote;
	}

	/**
	 * @param goodsStockNote セットする goodsStockNote
	 */
	public void setGoodsStockNote(String goodsStockNote) {
		this.goodsStockNote = goodsStockNote;
	}

	/**
	 * @return goodsDeleteFlg
	 */
	@Column("goods_delete_flg")
	public Boolean getGoodsDeleteFlg() {
		return goodsDeleteFlg;
	}

	/**
	 * @param goodsDeleteFlg セットする goodsDeleteFlg
	 */
	public void setGoodsDeleteFlg(Boolean goodsDeleteFlg) {
		this.goodsDeleteFlg = goodsDeleteFlg;
	}

	/**
	 * @return reqUser
	 */
	@Column("req_user")
	public String getReqUser() {
		return reqUser;
	}

	/**
	 * @param reqUser セットする reqUser
	 */
	public void setReqUser(String reqUser) {
		this.reqUser = reqUser;
	}

	/**
	 * @return reqDate
	 */
	@Column("req_date")
	public Timestamp getReqDate() {
		return reqDate;
	}

	/**
	 * @param reqDate 設定する reqDate
	 */
	public void setReqDate(Timestamp reqDate) {
		this.reqDate = reqDate;
	}

	/**
	 * @return authUser
	 */
	@Column("auth_user")
	public String getAuthUser() {
		return authUser;
	}

	/**
	 * @param authUser セットする authUser
	 */
	public void setAuthUser(String authUser) {
		this.authUser = authUser;
	}

	/**
	 * @return authDate
	 */
	@Column("auth_date")
	public Timestamp getAuthDate() {
		return authDate;
	}

	/**
	 * @param authDate 設定する authDate
	 */
	public void setAuthDate(Timestamp authDate) {
		this.authDate = authDate;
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

	/**
	 * @return updProtect
	 */
	@Column("upd_protect")
	public Boolean getUpdProtect() {
		return updProtect;
	}

	/**
	 * @param updProtect セットする updProtect
	 */
	public void setUpdProtect(Boolean updProtect) {
		this.updProtect = updProtect;
	}

	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * @return kbn
	 */
	@Column("kbn")
	public Integer getKbn() {
		return kbn;
	}

	/**
	 * @param kbn セットする kbn
	 */
	public void setKbn(Integer kbn) {
		this.kbn = kbn;
	}

	/**
	 * @return OfficeName
	 */
	@Column("OfficeName")
	public String getOfficeName() {
		return officeName;
	}

	/**
	 * @param OfficeName セットする OfficeName
	 */
	public void setOfficeName(String officeName) {
		this.officeName = officeName;
	}
	/* Add end n.shinki 日本ビューティ対応 */

	/**
	 * @return taxKbn
	 */
	@Column("taxKbn")
	public String getTaxKbn() {
		return taxKbn;
	}

	/**
	 * @param taxKbn セットする taxKbn
	 */
	public void setTaxKbn(String taxKbn) {
		this.taxKbn = taxKbn;
	}

	/**
	 * @return taxRate
	 */
	@Column("taxRate")
	public Integer getTaxRate() {
		return taxRate;
	}

	/**
	 * @param taxRate セットする taxRate
	 */
	public void setTaxRate(Integer taxRate) {
		this.taxRate = taxRate;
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
	 * @return goodsStockMoney
	 */
	@Column("goods_stock_money")
	public Integer getGoodsStockMoney() {
		if(goodsStockMoney == null){
			return 0;
		}else{
			return goodsStockMoney;
		}
	}

	/**
	 * @param goodsStockMoney セットする goodsStockMoney
	 */
	public void setGoodsStockMoney(Integer goodsStockMoney) {
		this.goodsStockMoney = goodsStockMoney;
	}

	/**
	 * @return goodsStockCost
	 */
	@Column("goods_stock_cost")
	public Integer getGoodsStockCost() {
		if(goodsStockCost == null){
			return 0;
		}else{
			return goodsStockCost;
		}
	}

	/**
	 * @param goodsStockCost セットする goodsStockCost
	 */
	public void setGoodsStockCost(Integer goodsStockCost) {
		this.goodsStockCost = goodsStockCost;
	}

	/**
	 * @return goodsPrice
	 */
	@Column("goods_price")
	public Integer getGoodsPrice() {
		if(goodsPrice == null){
			return 0;
		}else{
			return goodsPrice;
		}
	}

	/**
	 * @param goodsPrice セットする goodsPrice
	 */
	public void setGoodsPrice(Integer goodsPrice) {
		this.goodsPrice = goodsPrice;
	}

	/**
	 * @return goodsCost
	 */
	@Column("goods_cost")
	public Integer getGoodsCost() {
		if(goodsCost == null){
			return 0;
		}else{
			return goodsCost;
		}
	}

	/**
	 * @param goodsCost セットする goodsCost
	 */
	public void setGoodsCost(Integer goodsCost) {
		this.goodsCost = goodsCost;
	}
}
