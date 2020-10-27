package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="goods_option_mapping")
public class GoodsOptionMappingDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 6618427957779567219L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * オプション商品ID
	 */
	private String optGoodsId;
	/**
	 * 商品ID
	 */
	private String rltGoodsId;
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
	private Timestamp updDate;

	/**
	 * 店舗グループNO
	 */
	private Integer tenpoGroupNo;

	// 表示用
	/**
	 * 公開商品コード
	 */
	private String taiouPublicGoodsCd;

	/**
	 * 商品グループ名称
	 */
	private String taiouGoodsGroupName;

	/**
	 * 商品名
	 */
	private String taiouGoodsName;

	/**
	 * 商品金額(税込)
	 */
	private Integer taiouGoodsPrice;

	/**
	 * 商品金額(税込)
	 */
	private Integer taiouGoodsCost;

	/**
	 * 商品金額フラグ（0：一括、1：店舗ごと）
	 */
	private Boolean taiouGoodsPriceFlg;

	/**
	 * 削除フラグ
	 */
	private Boolean taiouGoodsDeleteFlg;

	/**
	 * 価格入力フラグ（ture：価格を入力する。false：価格固定）
	 */
	private Boolean taiouGoodsPriceInputFlg;

	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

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

	@Column("opt_goods_id")
	public String getOptGoodsId() {
		return optGoodsId;
	}

	public void setOptGoodsId(String optGoodsId) {
		this.optGoodsId = optGoodsId;
	}

	@Column("rlt_goods_id")
	public String getRltGoodsId() {
		return rltGoodsId;
	}

	public void setRltGoodsId(String rltGoodsId) {
		this.rltGoodsId = rltGoodsId;
	}

	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	/**
	 * @return taiouGoodsGroupName
	 */
	public String getTaiouGoodsGroupName() {
		return taiouGoodsGroupName;
	}

	/**
	 * @param taiouGoodsGroupName セットする taiouGoodsGroupName
	 */
	public void setTaiouGoodsGroupName(String taiouGoodsGroupName) {
		this.taiouGoodsGroupName = taiouGoodsGroupName;
	}

	/**
	 * @return taiouGoodsName
	 */
	public String getTaiouGoodsName() {
		return taiouGoodsName;
	}

	/**
	 * @param taiouGoodsName セットする taiouGoodsName
	 */
	public void setTaiouGoodsName(String taiouGoodsName) {
		this.taiouGoodsName = taiouGoodsName;
	}

	/**
	 * @return taiouGoodsPrice
	 */
	public Integer getTaiouGoodsPrice() {
		return taiouGoodsPrice;
	}

	/**
	 * @param taiouGoodsPrice セットする taiouGoodsPrice
	 */
	public void setTaiouGoodsPrice(Integer taiouGoodsPrice) {
		this.taiouGoodsPrice = taiouGoodsPrice;
	}

	/**
	 * @return taiouGoodsCost
	 */
	public Integer getTaiouGoodsCost() {
		return taiouGoodsCost;
	}

	/**
	 * @param taiouGoodsCost セットする taiouGoodsCost
	 */
	public void setTaiouGoodsCost(Integer taiouGoodsCost) {
		this.taiouGoodsCost = taiouGoodsCost;
	}

	/**
taiouGoodsDeleteFlg
	 */
	public Boolean isTaiouGoodsDeleteFlg() {
		return taiouGoodsDeleteFlg;
	}

	/**
	 * @param taiouGoodsDeleteFlg セットする taiouGoodsDeleteFlg
	 */
	public void setTaiouGoodsDeleteFlg(Boolean taiouGoodsDeleteFlg) {
		this.taiouGoodsDeleteFlg = taiouGoodsDeleteFlg;
	}

	/**
	 * @return taiouGoodsPriceInputFlg
	 */
	public Boolean isTaiouGoodsPriceInputFlg() {
		return taiouGoodsPriceInputFlg;
	}

	/**
	 * @param taiouGoodsPriceInputFlg セットする taiouGoodsPriceInputFlg
	 */
	public void setTaiouGoodsPriceInputFlg(Boolean taiouGoodsPriceInputFlg) {
		this.taiouGoodsPriceInputFlg = taiouGoodsPriceInputFlg;
	}

	/**
	 * @return taiouGoodsPriceFlg
	 */
	public Boolean getTaiouGoodsPriceFlg() {
		return taiouGoodsPriceFlg;
	}

	/**
	 * @param taiouGoodsPriceFlg セットする taiouGoodsPriceFlg
	 */
	public void setTaiouGoodsPriceFlg(Boolean taiouGoodsPriceFlg) {
		this.taiouGoodsPriceFlg = taiouGoodsPriceFlg;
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
	 * @param taiouPublicGoodsCd セットする taiouPublicGoodsCd
	 */
	public void setTaiouPublicGoodsCd(String taiouPublicGoodsCd) {
		this.taiouPublicGoodsCd = taiouPublicGoodsCd;
	}

	/**
	 * @return taiouPublicGoodsCd
	 */
	public String getTaiouPublicGoodsCd() {
		return taiouPublicGoodsCd;
	}

}
