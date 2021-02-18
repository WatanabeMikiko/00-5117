/**
 * 商品選択操作DTO
 * @author kubota
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="goods_select_temp")
public class GoodsSelectTempDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2711431728552564629L;

	/**
	 * セッションＩＤ
	 */
	private String sessionId;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 商品コード
	 */
	private String goodsId;
	/**
	 * 商品区分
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
	 * 在庫数
	 */
	private Integer goodsStockCnt;
	/**
	 * 適正在庫数
	 */
	private Integer goodsProperStockCnt;
	/**
	 * 商品選択有無
	 */
	private Boolean goodsSelectTarget;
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
	 * 公開商品コード
	 */
	private String publicGoodsCd;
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

	@Column("session_id")
	public String getSessionId() {
		return sessionId;
	}

	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	@Column("goods_sales_kbn")
	public String getGoodsSalesKbn() {
		return goodsSalesKbn;
	}

	public void setGoodsSalesKbn(String goodsSalesKbn) {
		this.goodsSalesKbn = goodsSalesKbn;
	}

	@Column("goods_name")
	public String getGoodsName() {
		return goodsName;
	}

	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	@Column("goods_name_kana")
	public String getGoodsNameKana() {
		return goodsNameKana;
	}

	public void setGoodsNameKana(String goodsNameKana) {
		this.goodsNameKana = goodsNameKana;
	}

	@Column("goods_group")
	public String getGoodsGroup() {
		return goodsGroup;
	}

	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	@Column("goods_group_name")
	public String getGoodsGroupName() {
		return goodsGroupName;
	}

	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
	}

	@Column("goods_stock_cnt")
	public Integer getGoodsStockCnt() {
		return goodsStockCnt;
	}

	public void setGoodsStockCnt(Integer goodsStockCnt) {
		this.goodsStockCnt = goodsStockCnt;
	}

	@Column("goods_proper_stock_cnt")
	public Integer getGoodsProperStockCnt() {
		return goodsProperStockCnt;
	}

	public void setGoodsProperStockCnt(Integer goodsProperStockCnt) {
		this.goodsProperStockCnt = goodsProperStockCnt;
	}

	@Column("goods_select_target")
	public Boolean getGoodsSelectTarget() {
		return goodsSelectTarget;
	}

	public void setGoodsSelectTarget(Boolean goodsSelectTarget) {
		this.goodsSelectTarget = goodsSelectTarget;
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
	 * @param publicGoodsCd セットする publicGoodsCd
	 */
	public void setPublicGoodsCd(String publicGoodsCd) {
		this.publicGoodsCd = publicGoodsCd;
	}

	/**
	 * @return publicGoodsCd
	 */
	public String getPublicGoodsCd() {
		return publicGoodsCd;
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

}
