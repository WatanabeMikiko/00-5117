/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 業務商品DTO
 * @author shirokawa
 */
@Bean(table="goods_work")
public class GoodsWorkDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8911825388739789047L;

	//DB項目
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 業務商品ID（オフィスコード+"-"+端末ID+"-"+シリアル）
	 */
	private String gwGoodsWorkId;
	/**
	 * 店舗グループ
	 */
	private Integer tenpoGroupNo;
	/**
	 * 業務商品グループ
	 */
	private String gwGoodsGroupWork;
	/**
	 * 業務商品名
	 */
	private String gwGoodsWorkName;
	/**
	 * フリガナ
	 */
	private String gwGoodsWorkNameKana;
	/**
	 * 頭文字
	 */
	private String gwGoodsWorkKashira;
	/**
	 * 売上区分
	 */
	private String gwSalesKbn;
	/**
	 * 仕入先フラグ（0：一括、1：店舗ごと）
	 */
	private String gwSupplierFlg;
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
	 * 公開商品コード
	 */
	private String gwPublicGoodsCd;
	/**
	 * メーカー品番
	 */
	private String gwManufacturerPartNumber;

	//表示用項目
	/**
	 * 店舗グループ名
	 */
	private String tenpoGroupName;
	/**
	 * 業務商品グループ名
	 */
	private String gwGoodsGroupWorkName;
	/**
	 * 編集可否フラグ
	 */
	private boolean editFlg;
	/**
	 * 商品原価フラグ（0：一括、1：店舗ごと）
	 */
	private String gwGoodsCostFlg;
	/**
	 * 使用回数算出区分
	 */
	private boolean goodsWorkUsageCountKbn;
	/**
	 * 使用回数算出表示順
	 */
	private Integer goodsWorkUsageCountDspOrder;
	/**
	 * 一括フラグ（t：一括、f：店舗ごと）
	 */
	private boolean allFlg;
	/**
	 * 業務商品ID（店舗コード+"-"+端末ID+"-"+シーケンス）
	 */
	private String goodsWorkId;

	public GoodsWorkDto clone() {

		GoodsWorkDto cloneDto = new GoodsWorkDto();

    	cloneDto.companyCd = this.companyCd;
    	if(this.gwGoodsWorkId != null){
    		cloneDto.gwGoodsWorkId = this.gwGoodsWorkId;
    	} else {
    		cloneDto.gwGoodsWorkId = this.goodsWorkId;
    	}
    	cloneDto.tenpoGroupNo = this.tenpoGroupNo;
    	cloneDto.gwGoodsGroupWork = this.gwGoodsGroupWork;
    	cloneDto.gwGoodsWorkName = this.gwGoodsWorkName;
    	cloneDto.gwGoodsCostFlg = this.gwGoodsCostFlg;
    	cloneDto.regUser = this.regUser;
    	cloneDto.regDate = this.regDate;
    	cloneDto.updUser = this.updUser;
    	cloneDto.timestamp = this.timestamp;

    	return cloneDto;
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
	 * @return gwGoodsWorkId
	 */
	@Column("gw_goods_work_id")
	public String getGwGoodsWorkId() {
		return gwGoodsWorkId;
	}

	/**
	 * @param gwGoodsWorkId セットする gwGoodsWorkId
	 */
	public void setGwGoodsWorkId(String gwGoodsWorkId) {
		this.gwGoodsWorkId = gwGoodsWorkId;
	}

	/**
	 * @return tenpoGroupNo
	 */
	@Column("tenpo_group_no")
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
	 * @return gwGoodsGroupWork
	 */
	@Column("gw_goods_group_work")
	public String getGwGoodsGroupWork() {
		return gwGoodsGroupWork;
	}

	/**
	 * @param gwGoodsGroupWork セットする gwGoodsGroupWork
	 */
	public void setGwGoodsGroupWork(String gwGoodsGroupWork) {
		this.gwGoodsGroupWork = gwGoodsGroupWork;
	}

	/**
	 * @return gwGoodsWorkName
	 */
	@Column("gw_goods_work_name")
	public String getGwGoodsWorkName() {
		return gwGoodsWorkName;
	}

	/**
	 * @param gwGoodsWorkName セットする gwGoodsWorkName
	 */
	public void setGwGoodsWorkName(String gwGoodsWorkName) {
		this.gwGoodsWorkName = gwGoodsWorkName;
	}

	/**
	 * @return gwGoodsWorkNameKana
	 */
	@Column("gw_goods_work_name_kana")
	public String getGwGoodsWorkNameKana() {
		return gwGoodsWorkNameKana;
	}

	/**
	 * @param gwGoodsWorkNameKana セットする gwGoodsWorkNameKana
	 */
	public void setGwGoodsWorkNameKana(String gwGoodsWorkNameKana) {
		this.gwGoodsWorkNameKana = gwGoodsWorkNameKana;
	}

	/**
	 * @return gwGoodsWorkKashira
	 */
	@Column("gw_goods_work_kashira")
	public String getGwGoodsWorkKashira() {
		return gwGoodsWorkKashira;
	}

	/**
	 * @param gwGoodsWorkKashira セットする gwGoodsWorkKashira
	 */
	public void setGwGoodsWorkKashira(String gwGoodsWorkKashira) {
		this.gwGoodsWorkKashira = gwGoodsWorkKashira;
	}

	/**
	 * @return gwSalesKbn
	 */
	@Column("gw_sales_kbn")
	public String getGwSalesKbn() {
		return gwSalesKbn;
	}

	/**
	 * @param gwSalesKbn セットする gwSalesKbn
	 */
	public void setGwSalesKbn(String gwSalesKbn) {
		this.gwSalesKbn = gwSalesKbn;
	}

	/**
	 * @return gwSupplierFlg
	 */
	public String getGwSupplierFlg() {
		return gwSupplierFlg;
	}

	/**
	 * @param gwSupplierFlg セットする gwSupplierFlg
	 */
	public void setGwSupplierFlg(String gwSupplierFlg) {
		this.gwSupplierFlg = gwSupplierFlg;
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
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){

		//登録者
		if(null != regUser){
			this.regUser = regUser;
		}
		//登録日付
		if(null != regDate){
			this.regDate = regDate;
		}
		//更新者
		if(null != updUser){
			this.updUser = updUser;
		}
		//更新日付
		if(null != timestamp){
			this.timestamp = timestamp;
		}
	}

	/**
	 * @return tenpoGroupName
	 */
	public String getTenpoGroupName() {
		return tenpoGroupName;
	}

	/**
	 * @param tenpoGroupName セットする tenpoGroupName
	 */
	public void setTenpoGroupName(String tenpoGroupName) {
		this.tenpoGroupName = tenpoGroupName;
	}

	/**
	 * @return gwGoodsGroupWorkName
	 */
	public String getGwGoodsGroupWorkName() {
		return gwGoodsGroupWorkName;
	}

	/**
	 * @param gwGoodsGroupWorkName セットする gwGoodsGroupWorkName
	 */
	public void setGwGoodsGroupWorkName(String gwGoodsGroupWorkName) {
		this.gwGoodsGroupWorkName = gwGoodsGroupWorkName;
	}

	/**
	 * @return editFlg
	 */
	public boolean isEditFlg() {
		return editFlg;
	}

	/**
	 * @param editFlg セットする editFlg
	 */
	public void setEditFlg(boolean editFlg) {
		this.editFlg = editFlg;
	}

	/**
	 * @return gwPublicGoodsCd
	 */
	@Column("gw_public_goods_cd")
	public String getGwPublicGoodsCd() {
		if (null != gwPublicGoodsCd) {
			return gwPublicGoodsCd;
		} else {
			return "";
		}
	}

	/**
	 * @param gwPublicGoodsCd セットする gwPublicGoodsCd
	 */
	public void setGwPublicGoodsCd(String gwPublicGoodsCd) {
		this.gwPublicGoodsCd = gwPublicGoodsCd;
	}

	/**
	 * @return gwManufacturerPartNumber
	 */
	@Column("gw_manufacturer_part_number")
	public String getGwManufacturerPartNumber() {
		return gwManufacturerPartNumber;
	}

	/**
	 * @param gwManufacturerPartNumber セットする gwManufacturerPartNumber
	 */
	public void setGwManufacturerPartNumber(String gwManufacturerPartNumber) {
		this.gwManufacturerPartNumber = gwManufacturerPartNumber;
	}

	/**
	 * @return gwGoodsCostFlg
	 */
	@Column("gw_goods_cost_flg")
	public String getGwGoodsCostFlg() {
		return gwGoodsCostFlg;
	}

	/**
	 * @param gwGoodsCostFlg セットする gwGoodsCostFlg
	 */
	public void setGwGoodsCostFlg(String gwGoodsCostFlg) {
		this.gwGoodsCostFlg = gwGoodsCostFlg;
	}

	/**
	 * @return goodsWorkUsageCountKbn
	 */
	@Column("usage_count_kbn")
	public boolean isGoodsWorkUsageCountKbn() {
		return goodsWorkUsageCountKbn;
	}

	/**
	 * @param goodsWorkUsageCountKbn セットする goodsWorkUsageCountKbn
	 */
	public void setGoodsWorkUsageCountKbn(boolean goodsWorkUsageCountKbn) {
		this.goodsWorkUsageCountKbn = goodsWorkUsageCountKbn;
	}

	/**
	 * @return goodsWorkUsageCountDspOrder
	 */
	@Column("usage_count_dsp_order")
	public Integer getGoodsWorkUsageCountDspOrder() {
		return goodsWorkUsageCountDspOrder;
	}

	/**
	 * @param goodsWorkUsageCountDspOrder セットする goodsWorkUsageCountDspOrder
	 */
	public void setGoodsWorkUsageCountDspOrder(Integer goodsWorkUsageCountDspOrder) {
		this.goodsWorkUsageCountDspOrder = goodsWorkUsageCountDspOrder;
	}

	/**
	 * @return allFlg
	 */
	public boolean isAllFlg() {
		return allFlg;
	}

	/**
	 * @param allFlg セットする allFlg
	 */
	public void setAllFlg(boolean allFlg) {
		this.allFlg = allFlg;
	}

	/**
	 * @return goodsWorkId
	 */
	public String getGoodsWorkId() {
		return goodsWorkId;
	}

	/**
	 * @param goodsWorkId セットする goodsWorkId
	 */
	public void setGoodsWorkId(String goodsWorkId) {
		this.goodsWorkId = goodsWorkId;
	}
}
