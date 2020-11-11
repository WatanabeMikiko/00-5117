/**
 * 商品入庫管理テーブル
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="goods_in_management_details")
public class GoodsInManagementDetailsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1948154916734574596L;

	/**
	 * 会社コード
	 */
	private Integer	companyCd;
	/**
	 * オフィスコード
	 */
	private Integer	officeCd;
	/**
	 * 端末ID
	 */
	private String	termId;
	/**
	 * 入庫NO
	 */
	private Integer	goodsInNo;
	/**
	 * 商品ID(オフィスコード+"-"+端末ID+"-"+シリアル)
	 */
	private String	goodsId;
	/**
	 * 商品CD
	 */
	private String	goodsCd;
	/**
	 * 商品名
	 */
	private String	goodsName;
	/**
	 * 商品区分
	 */
	private String	goodsSalesKbn;
	/**
	 * 商品グループ
	 */
	private String	goodsGroup;
	/**
	 * 商品グループ名
	 */
	private String	goodsGroupName;
	/**
	 * 入庫事象
	 */
	private Integer	goodsInOpe;
	private String	goodsInOpeName ;
	/**
	 * 在庫数(現状)
	 */
	private Integer	goodsStockBeforeCnt;
	/**
	 * 入庫日付
	 */
	private Timestamp goodsInDate;
	/**
	 * 入庫数(予定)
	 */
	private Integer	goodsInPlanCnt;
	/**
	 * 入庫数(実績)
	 */
	private Integer	goodsInResultCnt;
	/**
	 * 入庫数(累計)
	 */
	private Integer	goodsInResultSum;
	/**
	 * 欠品数(実績)
	 */
	private Integer	goodsStockoutCnt;
	/**
	 * 欠品数(累計)
	 */
	private Integer	goodsStockoutSum;
	/**
	 * 入庫残数
	 */
	private Integer	goodsInBackorderCnt;
	/**
	 * 在庫数(入庫後)
	 */
	private Integer	goodsStockAfterCnt;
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
	 * 承認有無
	 */
	private Boolean	goodsAuthTarget;
	/**
	 * 登録ユーザ
	 */
	private String	regUser;
	/**
	 * 登録日付
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String	updUser;
	/**
	 * 更新日付
	 */
	private Timestamp updDate;
	/**
	 * レコード更新許可有無（false：更新可能、true：更新不可）
	 */
	private Boolean updProtect;

	/**
	 * 仕入先CD
	 */
	private Integer supplierCd;

	/**
	 * 注文商品原価
	 */
	private Double orderGoodsCost;

	/*----------------------------------------------*/
	/* 表示項目等									*/
	/*----------------------------------------------*/
	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;

// -----------------------------------------------------------------------------

	/**
	 * @return goodsInOpeName
	 */
	public String getGoodsInOpeName() {
		return goodsInOpeName;
	}

	/**
	 * @param goodsInOpeName セットする goodsInOpeName
	 */
	public void setGoodsInOpeName(String goodsInOpeName) {
		this.goodsInOpeName = goodsInOpeName;
	}

	/**
	 * @return goodsInOpeName
	 */
	public Integer getGoodsStockBeforeCnt() {
		return goodsStockBeforeCnt;
	}

	/**
	 * @param goodsStockBeforeCnt セットする goodsStockBeforeCnt
	 */
	public void setGoodsStockBeforeCnt(Integer goodsStockBeforeCnt) {
		this.goodsStockBeforeCnt = goodsStockBeforeCnt;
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
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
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
	 * @return goodsInNo
	 */
	@Column("goods_in_no")
	public Integer getGoodsInNo() {
		return goodsInNo;
	}

	/**
	 * @param goodsInNo セットする goodsInNo
	 */
	public void setGoodsInNo(Integer goodsInNo) {
		this.goodsInNo = goodsInNo;
	}

	/**
	 * @return goodsInOpe
	 */
	@Column("goods_in_ope")
	public Integer getGoodsInOpe() {
		return goodsInOpe;
	}

	/**
	 * @param goodsInOpe セットする goodsInOpe
	 */
	public void setGoodsInOpe(Integer goodsInOpe) {
		this.goodsInOpe = goodsInOpe;
	}

	/**
	 * @return goodsInDate
	 */
	@Column("goods_in_date")
	public Timestamp getGoodsInDate() {
		return goodsInDate;
	}

	/**
	 * @param goodsInDate セットする goodsInDate
	 */
	public void setGoodsInDate(Timestamp goodsInDate) {
		this.goodsInDate = goodsInDate;
	}

	/**
	 * @return goodsInPlanCnt
	 */
	@Column("goods_in_plan_cnt")
	public Integer getGoodsInPlanCnt() {
		return goodsInPlanCnt;
	}

	/**
	 * @param goodsInPlanCnt セットする goodsInPlanCnt
	 */
	public void setGoodsInPlanCnt(Integer goodsInPlanCnt) {
		this.goodsInPlanCnt = goodsInPlanCnt;
	}

	/**
	 * @return goodsInResultCnt
	 */
	@Column("goods_in_result_cnt")
	public Integer getGoodsInResultCnt() {
		return goodsInResultCnt;
	}

	/**
	 * @param goodsInResultCnt セットする goodsInResultCnt
	 */
	public void setGoodsInResultCnt(Integer goodsInResultCnt) {
		this.goodsInResultCnt = goodsInResultCnt;
	}

	/**
	 * @return goodsInResultSum
	 */
	@Column("goods_in_result_sum")
	public Integer getGoodsInResultSum() {
		return goodsInResultSum;
	}

	/**
	 * @param goodsInResultSum セットする goodsInResultSum
	 */
	public void setGoodsInResultSum(Integer goodsInResultSum) {
		this.goodsInResultSum = goodsInResultSum;
	}

	/**
	 * @return goodsStockoutCnt
	 */
	@Column("goods_stockout_cnt")
	public Integer getGoodsStockoutCnt() {
		return goodsStockoutCnt;
	}

	/**
	 * @param goodsStockoutCnt セットする goodsStockoutCnt
	 */
	public void setGoodsStockoutCnt(Integer goodsStockoutCnt) {
		this.goodsStockoutCnt = goodsStockoutCnt;
	}

	/**
	 * @return goodsStockoutSum
	 */
	@Column("goods_stockout_sum")
	public Integer getGoodsStockoutSum() {
		return goodsStockoutSum;
	}

	/**
	 * @param goodsStockoutSum セットする goodsStockoutSum
	 */
	public void setGoodsStockoutSum(Integer goodsStockoutSum) {
		this.goodsStockoutSum = goodsStockoutSum;
	}

	/**
	 * @return goodsInBackorderCnt
	 */
	public Integer getGoodsInBackorderCnt() {
		return goodsInBackorderCnt;
	}

	/**
	 * @return goodsInBackorderCnt セットする goodsInBackorderCnt
	 */
	public void setGoodsInBackorderCnt(Integer goodsInBackorderCnt) {
		this.goodsInBackorderCnt = goodsInBackorderCnt;
	}

	/**
	 * @return goodsStockAfterCnt
	 */
	public Integer getGoodsStockAfterCnt() {
		return goodsStockAfterCnt;
	}

	/**
	 * @return goodsStockAfterCnt セットする goodsStockAfterCnt
	 */
	public void setGoodsStockAfterCnt(Integer goodsStockAfterCnt) {
		this.goodsStockAfterCnt = goodsStockAfterCnt;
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
	@Column("upd_date")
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
	 * @return goodsAuthTarget
	 */
	@Column("goods_auth_target")
	public Boolean getGoodsAuthTarget() {
		return goodsAuthTarget;
	}

	/**
	 * @param goodsAuthTarget セットする goodsAuthTarget
	 */
	public void setGoodsAuthTarget(Boolean goodsAuthTarget) {
		this.goodsAuthTarget = goodsAuthTarget;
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
	 * @param regDate 設定する regDate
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate 設定する updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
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

	/**
	 * 入庫情報が変更されている場合はtrue、変更されていないときfalse
	 * @return
	 */
	public boolean isEdit(){
		return true;
	}

	public boolean isDelflg() {
		return this.delflg;
	}

	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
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

	@Column("order_goods_cost")
	public Double getOrderGoodsCost() {
		return orderGoodsCost;
	}

	/**
	 * @param orderGoodsCost セットする orderGoodsCost
	 */
	public void setOrderGoodsCost(Double orderGoodsCost) {
		this.orderGoodsCost = orderGoodsCost;
	}


}
