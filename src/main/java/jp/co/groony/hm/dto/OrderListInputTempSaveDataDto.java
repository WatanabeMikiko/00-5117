package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 注文リスト入力一時保存データDTO
 * @author shirokawa
 */
@Bean(table="order_list_input_temp_save_data")
public class OrderListInputTempSaveDataDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4220479451386933328L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * ユーザID
	 */
	private String haUserId;
	/**
	 * 商品ID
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
	 * 在庫数
	 */
	private Integer goodsStockCnt;
	/**
	 * 適正在庫数
	 */
	private Integer goodsProperStockCnt;
	/**
	 * 注文数
	 */
	private Integer orderCnt;
	/**
	 * 注文数入力フラグ（入力済：true、未入力：false）
	 */
	private Boolean orderCntInputFlg;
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
	 * 仕入先電話番号
	 */
	private String supplierTel;
	/**
	 * 仕入先FAX番号
	 */
	private String supplierFax;
	/**
	 * 仕入先メールアドレス
	 */
	private String supplierMailAddress;
	/**
	 * 仕入先住所
	 */
	private String supplierAddress;
	/**
	 * レコード更新許可フラグ
	 */
	private Boolean updProtect;
	/**
	 * 注文商品原価
	 */
	private Double orderGoodsCost;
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
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId セットする haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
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
	@Column("goods_name_kana")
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
	@Column("goods_group")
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
	 * @return orderCnt
	 */
	@Column("order_cnt")
	public Integer getOrderCnt() {
		return orderCnt;
	}

	/**
	 * @param orderCnt セットする orderCnt
	 */
	public void setOrderCnt(Integer orderCnt) {
		this.orderCnt = orderCnt;
	}

	/**
	 * @return orderCntInputFlg
	 */
	@Column("order_cnt_input_flg")
	public Boolean getOrderCntInputFlg() {
		return orderCntInputFlg;
	}

	/**
	 * @param orderCntInputFlg セットする orderCntInputFlg
	 */
	public void setOrderCntInputFlg(Boolean orderCntInputFlg) {
		this.orderCntInputFlg = orderCntInputFlg;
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
	 * @return supplierTel
	 */
	@Column("supplier_tel")
	public String getSupplierTel() {
		return supplierTel;
	}

	/**
	 * @param supplierTel セットする supplierTel
	 */
	public void setSupplierTel(String supplierTel) {
		this.supplierTel = supplierTel;
	}

	/**
	 * @return supplierFax
	 */
	@Column("supplier_fax")
	public String getSupplierFax() {
		return supplierFax;
	}

	/**
	 * @param supplierFax セットする supplierFax
	 */
	public void setSupplierFax(String supplierFax) {
		this.supplierFax = supplierFax;
	}

	/**
	 * @return supplierMailAddress
	 */
	@Column("supplier_mail_address")
	public String getSupplierMailAddress() {
		return supplierMailAddress;
	}

	/**
	 * @param supplierMailAddress セットする supplierMailAddress
	 */
	public void setSupplierMailAddress(String supplierMailAddress) {
		this.supplierMailAddress = supplierMailAddress;
	}

	/**
	 * @return supplierAddress
	 */
	@Column("supplier_address")
	public String getSupplierAddress() {
		return supplierAddress;
	}

	/**
	 * @param supplierAddress セットする supplierAddress
	 */
	public void setSupplierAddress(String supplierAddress) {
		this.supplierAddress = supplierAddress;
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
	 * @return orderGoodsCost
	 */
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
