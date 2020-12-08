/**
 * 商品在庫管理テーブル
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 商品入出庫入力一時テーブルDTO
 * @author shirokawa
 *
 */
@Bean(table="goods_in_out_input_temp")
public class GoodsInOutInputTempDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 6195731218828706692L;

	/**
	 * セッションID
	 */
	private String sessionId;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 商品CD
	 */
	private String goodsCd;
	/**
	 * 商品ID(オフィスコード+"-"+端末ID+"-"+シリアル)
	 */
	private String goodsId;
	/**
	 * 売上区分
	 */
	private String goodsSalesKbn;
	/**
	 * 商品名
	 */
	private String goodsName;
	/**
	 * 商品名フリガナ
	 */
	private String goodsNameKana;
	/**
	 * 商品グループ
	 */
	private String goodsGroup;
	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;
	/**
	 * 現在在庫数
	 */
	private Integer goodsStockCnt;
	/**
	 * 今回入庫数
	 */
	private Integer nowGoodsInCnt;
	/**
	 * 今回出庫数
	 */
	private Integer nowGoodsOutCnt;
	/**
	 * 本日出庫数
	 */
	private Integer todayGoodsInCnt;
	/**
	 * 本日出庫数
	 */
	private Integer todayGoodsOutCnt;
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
	 * 繰越数
	 */
	private Integer gsdGoodsStockCnt;
	/**
	 * 公開商品コード
	 */
	private String publicGoodsCd;

	//画面使用項目（保存時入出庫データ記録有無判定用）
	/**
	 * 調整出庫数（変更前の値）
	 */
	private Integer goodsOutDisposalCntOld;

	/**
	 * 入庫総数
	 */
	private Integer goodsInCnt;
	/**
	 * 注文入庫数
	 */
	private Integer goodsInOrderCnt;
	/**
	 * 返品入庫数
	 */
	private Integer goodsInReturnCnt;
	/**
	 * 移動入庫数
	 */
	private Integer goodsInMoveCnt;
	/**
	 * 移動入庫数(店舗間)
	 */
	private Integer goodsInMoveOfficeCnt;
	/**
	 * 移動入庫数(商品区分)
	 */
	private Integer goodsInMoveSalesCnt;
	/**
	 * 出庫総数
	 */
	private Integer goodsOutCnt;
	/**
	 * 販売出庫数
	 */
	private Integer goodsOutSalesCnt;
	/**
	 * 調整出庫数
	 */
	private Integer goodsOutDisposalCnt;
	/**
	 * 移動出庫数
	 */
	private Integer goodsOutMoveCnt;
	/**
	 * 移動出庫数(店舗間)
	 */
	private Integer goodsOutMoveOfficeCnt;
	/**
	 * 移動出庫数(商品区分)
	 */
	private Integer goodsOutMoveSalesCnt;
	/**
	 * 適正在庫数
	 */
	private Integer goodsProperStockCnt;
	/**
	 * 注文対象有無
	 */
	private Boolean goodsOrderTarget;
	/**
	 * 現在在庫金額
	 */
	private Integer goodsStockMoney;
	/**
	 * 現在在庫原価
	 */
	private Integer goodsStockCost;

	/**
	 * 仕入先コード
	 */
	private Integer supplierCd;
	/**
	 * 仕入先名
	 */
	private String supplierName;
	/**
	 * 仕入先名フリガナ
	 */
	private String supplierNameKana;
	/**
	 * 商品出庫選択フラグ
	 */
	private boolean moveGoodsFlag;

	/**
	 * 商品移動数
	 */
	private Integer moveGoodsCnt;

	/**
	 * 商品削除フラグ
	 */
	private boolean moveGoodsDeleteFlag;

	/**
	 * 商品出庫選択保存フラグ
	 */
	private boolean saveMoveGoodsFlag;


	/**
	 * @return sessionId
	 */
	@Column("session_id")
	public String getSessionId() {
		return sessionId;
	}

	/**
	 * @param sessionId セットする sessionId
	 */
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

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
	 * @return goodsNameKana
	 */
	public String getGoodsNameKana() {
		return goodsNameKana;
	}

	/**
	 * @param goodsNameKana セットする goodsNameKana
	 */
	public void setGoodsNameKana(String goodsNameKana) {
		this.goodsNameKana = goodsNameKana;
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
	 * @return goodsStockCnt
	 */
	@Column("goods_stock_cnt")
	public Integer getGoodsStockCnt() {
		return goodsStockCnt;
	}

	/**
	 * @param goodsStockCnt セットする goodsStockCnt
	 */
	public void setGoodsStockCnt(Integer goodsStockCnt) {
		this.goodsStockCnt = goodsStockCnt;
	}

	/**
	 * @return nowGoodsInCnt
	 */
	@Column("now_goods_in_cnt")
	public Integer getNowGoodsInCnt() {
		return nowGoodsInCnt;
	}

	/**
	 * @param nowGoodsInCnt セットする nowGoodsInCnt
	 */
	public void setNowGoodsInCnt(Integer nowGoodsInCnt) {
		this.nowGoodsInCnt = nowGoodsInCnt;
	}

	/**
	 * @return nowGoodsOutCnt
	 */
	@Column("now_goods_out_cnt")
	public Integer getNowGoodsOutCnt() {
		return nowGoodsOutCnt;
	}

	/**
	 * @param nowGoodsOutCnt セットする nowGoodsOutCnt
	 */
	public void setNowGoodsOutCnt(Integer nowGoodsOutCnt) {
		this.nowGoodsOutCnt = nowGoodsOutCnt;
	}

	/**
	 * @return todayGoodsInCnt
	 */
	@Column("today_goods_in_cnt")
	public Integer getTodayGoodsInCnt() {
		return todayGoodsInCnt;
	}

	/**
	 * @param todayGoodsInCnt セットする todayGoodsInCnt
	 */
	public void setTodayGoodsInCnt(Integer todayGoodsInCnt) {
		this.todayGoodsInCnt = todayGoodsInCnt;
	}

	/**
	 * @return todayGoodsOutCnt
	 */
	@Column("today_goods_out_cnt")
	public Integer getTodayGoodsOutCnt() {
		return todayGoodsOutCnt;
	}

	/**
	 * @param todayGoodsOutCnt セットする todayGoodsOutCnt
	 */
	public void setTodayGoodsOutCnt(Integer todayGoodsOutCnt) {
		this.todayGoodsOutCnt = todayGoodsOutCnt;
	}

	/**
	 * @return goodsProperStockCnt
	 */
	@Column("goods_proper_stock_cnt")
	public Integer getGoodsProperStockCnt() {
		return goodsProperStockCnt;
	}

	/**
	 * @param goodsProperStockCnt セットする goodsProperStockCnt
	 */
	public void setGoodsProperStockCnt(Integer goodsProperStockCnt) {
		this.goodsProperStockCnt = goodsProperStockCnt;
	}

	/**
	 * @return goodsOrderTarget
	 */
	@Column("goods_order_target")
	public Boolean getGoodsOrderTarget() {
		return goodsOrderTarget;
	}

	/**
	 * @param goodsOrderTarget セットする goodsOrderTarget
	 */
	public void setGoodsOrderTarget(Boolean goodsOrderTarget) {
		this.goodsOrderTarget = goodsOrderTarget;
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
	 * @return goodsOutDisposalCntOld
	 */
	public Integer getGoodsOutDisposalCntOld() {
		return goodsOutDisposalCntOld;
	}

	/**
	 * @param goodsOutDisposalCntOld セットする goodsOutDisposalCntOld
	 */
	public void setGoodsOutDisposalCntOld(Integer goodsOutDisposalCntOld) {
		this.goodsOutDisposalCntOld = goodsOutDisposalCntOld;
	}

	/**
	 * @return goodsInCnt
	 */
	@Column("goods_in_cnt")
	public Integer getGoodsInCnt() {
		return goodsInCnt;
	}

	/**
	 * @param goodsInCnt セットする goodsInCnt
	 */
	public void setGoodsInCnt(Integer goodsInCnt) {
		this.goodsInCnt = goodsInCnt;
	}

	/**
	 * @return goodsInOrderCnt
	 */
	@Column("goods_in_order_cnt")
	public Integer getGoodsInOrderCnt() {
		return goodsInOrderCnt;
	}

	/**
	 * @param goodsInOrderCnt セットする goodsInOrderCnt
	 */
	public void setGoodsInOrderCnt(Integer goodsInOrderCnt) {
		this.goodsInOrderCnt = goodsInOrderCnt;
	}

	/**
	 * @return goodsInReturnCnt
	 */
	@Column("goods_in_return_cnt")
	public Integer getGoodsInReturnCnt() {
		return goodsInReturnCnt;
	}

	/**
	 * @param goodsInReturnCnt セットする goodsInReturnCnt
	 */
	public void setGoodsInReturnCnt(Integer goodsInReturnCnt) {
		this.goodsInReturnCnt = goodsInReturnCnt;
	}

	/**
	 * @return goodsInMoveOfficeCnt
	 */
	@Column("goods_in_move_office_cnt")
	public Integer getGoodsInMoveOfficeCnt() {
		return goodsInMoveOfficeCnt;
	}

	/**
	 * @param goodsInMoveOfficeCnt セットする goodsInMoveOfficeCnt
	 */
	public void setGoodsInMoveOfficeCnt(Integer goodsInMoveOfficeCnt) {
		this.goodsInMoveOfficeCnt = goodsInMoveOfficeCnt;
	}

	/**
	 * @return goodsInMoveSalesCnt
	 */
	@Column("goods_in_move_sales_cnt")
	public Integer getGoodsInMoveSalesCnt() {
		return goodsInMoveSalesCnt;
	}

	/**
	 * @param goodsInMoveSalesCnt セットする goodsInMoveSalesCnt
	 */
	public void setGoodsInMoveSalesCnt(Integer goodsInMoveSalesCnt) {
		this.goodsInMoveSalesCnt = goodsInMoveSalesCnt;
	}

	/**
	 * @return getGoodsInMoveCnt
	 */
	public Integer getGoodsInMoveCnt() {
		return goodsInMoveCnt;
	}

	/**
	 * @param goodsInMoveSalesCnt セットする goodsInMoveSalesCnt
	 */
	public void setGoodsInMoveCnt(Integer goodsInMoveOfficeCnt, Integer goodsInMoveSalesCnt) {
		this.goodsInMoveCnt = goodsInMoveOfficeCnt + goodsInMoveSalesCnt ;
	}

	/**
	 * @return goodsOutCnt
	 */
	@Column("goods_out_cnt")
	public Integer getGoodsOutCnt() {
		return goodsOutCnt;
	}

	/**
	 * @param goodsOutCnt セットする goodsOutCnt
	 */
	public void setGoodsOutCnt(Integer goodsOutCnt) {
		this.goodsOutCnt = goodsOutCnt;
	}

	/**
	 * @return goodsOutSalesCnt
	 */
	@Column("goods_out_sales_cnt")
	public Integer getGoodsOutSalesCnt() {
		return goodsOutSalesCnt;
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
		return goodsOutDisposalCnt;
	}

	/**
	 * @param goodsOutDisposalCnt セットする goodsOutDisposalCnt
	 */
	public void setGoodsOutDisposalCnt(Integer goodsOutDisposalCnt) {
		this.goodsOutDisposalCnt = goodsOutDisposalCnt;
	}

	/**
	 * @return goodsOutMoveOfficeCnt
	 */
	@Column("goods_out_move_office_cnt")
	public Integer getGoodsOutMoveOfficeCnt() {
		return goodsOutMoveOfficeCnt;
	}

	/**
	 * @param goodsOutMoveOfficeCnt セットする goodsOutMoveOfficeCnt
	 */
	public void setGoodsOutMoveOfficeCnt(Integer goodsOutMoveOfficeCnt) {
		this.goodsOutMoveOfficeCnt = goodsOutMoveOfficeCnt;
	}

	/**
	 * @return goodsOutMoveSalesCnt
	 */
	@Column("goods_out_move_sales_cnt")
	public Integer getGoodsOutMoveSalesCnt() {
		return goodsOutMoveSalesCnt;
	}

	/**
	 * @param goodsOutMoveSalesCnt セットする goodsOutMoveSalesCnt
	 */
	public void setGoodsOutMoveSalesCnt(Integer goodsOutMoveSalesCnt) {
		this.goodsOutMoveSalesCnt = goodsOutMoveSalesCnt;
	}

	/**
	 * @return getGoodsOutMoveCnt
	 */
	public Integer getGoodsOutMoveCnt() {
		return goodsOutMoveCnt;
	}

	/**
	 * @param goodsInMoveSalesCnt セットする goodsInMoveSalesCnt
	 */
	public void setGoodsOutMoveCnt(Integer goodsOutMoveOfficeCnt, Integer goodsOutMoveSalesCnt) {
		this.goodsOutMoveCnt = goodsOutMoveOfficeCnt + goodsOutMoveSalesCnt ;
	}

	/**
	 * 調整数が変更されている場合はtrue、変更されていないときfalse
	 * @return
	 */
	public boolean isGoodsOutDisposalEdit(){
		return !this.goodsOutDisposalCntOld.equals(this.goodsOutDisposalCnt);
	}

	/**
	 * @param publicGoodsCd セットする publicGoodsCd
	 */
	public void setPublicGoodsCd(String publicGoodsCd) {
		this.publicGoodsCd = publicGoodsCd;
	}

	/**
	 * @return publicGoodsCd
	 */
	@Column("public_goods_cd")
	public String getPublicGoodsCd() {
		return publicGoodsCd;
	}

	/**
	 * @return gsdGoodsStockCnt
	 */
	@Column("gsd_goods_stock_cnt")
	public Integer getGsdGoodsStockCnt() {
		return gsdGoodsStockCnt;
	}

	/**
	 * @param gsdGoodsStockCnt セットする gsdGoodsStockCnt
	 */
	public void setGsdGoodsStockCnt(Integer gsdGoodsStockCnt) {
		this.gsdGoodsStockCnt = gsdGoodsStockCnt;
	}

	/**
	 * @return goodsStockMoney
	 */
	@Column("goods_stock_money")
	public Integer getGoodsStockMoney() {
		return goodsStockMoney;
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
		return goodsStockCost;
	}

	/**
	 * @param goodsStockCost セットする goodsStockCost
	 */
	public void setGoodsStockCost(Integer goodsStockCost) {
		this.goodsStockCost = goodsStockCost;
	}

	/**
	 * @return supplierCd
	 */
	@Column("supplier_cd")
	public Integer getSupplierCd() {
		return supplierCd;
	}

	/**
	 * @param supplierCd セットする supplierCd
	 */
	public void setSupplierCd(Integer supplierCd) {
		this.supplierCd = supplierCd;
	}

	/**
	 * @return supplierName
	 */
	@Column("supplier_name")
	public String getSupplierName() {
		return supplierName;
	}

	/**
	 * @param supplierName セットする supplierName
	 */
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	/**
	 * @return supplierNameKana
	 */
	@Column("supplier_name_kana")
	public String getSupplierNameKana() {
		return supplierNameKana;
	}

	/**
	 * @param supplierNameKana セットする supplierNameKana
	 */
	public void setSupplierNameKana(String supplierNameKana) {
		this.supplierNameKana = supplierNameKana;
	}

	/**
	 * @return moveGoodsFlag
	 */
	public boolean isMoveGoodsFlag() {
		return moveGoodsFlag;
	}

	/**
	 * @param moveGoodsFlag セットする moveGoodsFlag
	 */
	public void setMoveGoodsFlag(boolean moveGoodsFlag) {
		this.moveGoodsFlag = moveGoodsFlag;
	}

	/**
	 * @return moveGoodsCnt
	 */
	public Integer getMoveGoodsCnt() {
		return moveGoodsCnt;
	}

	/**
	 * @param moveGoodsCnt セットする moveGoodsCnt
	 */
	public void setMoveGoodsCnt(Integer moveGoodsCnt) {
		this.moveGoodsCnt = moveGoodsCnt;
	}

	/**
	 * @return moveGoodsDeleteFlag
	 */
	public boolean isMoveGoodsDeleteFlag() {
		return moveGoodsDeleteFlag;
	}

	/**
	 * @param moveGoodsDeleteFlag セットする moveGoodsDeleteFlag
	 */
	public void setMoveGoodsDeleteFlag(boolean moveGoodsDeleteFlag) {
		this.moveGoodsDeleteFlag = moveGoodsDeleteFlag;
	}

	/**
	 * @return saveMoveGoodsFlag
	 */
	public boolean getSaveMoveGoodsFlag() {
		return saveMoveGoodsFlag;
	}

	/**
	 * @param saveMoveGoodsFlag セットする saveMoveGoodsFlag
	 */
	public void setSaveMoveGoodsFlag(boolean saveMoveGoodsFlag) {
		this.saveMoveGoodsFlag = saveMoveGoodsFlag;
	}

}
