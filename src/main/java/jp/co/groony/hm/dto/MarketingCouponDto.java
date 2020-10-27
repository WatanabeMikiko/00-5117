/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/dto/MarketingCouponDto.java,v 1.5 2010/09/02 05:47:53 anzawa Exp $
 * VERSION   : $Revision: 1.5 $
 * DATE      : $Date: 2010/09/02 05:47:53 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * マーケティングクーポンマスタTBL DTO
 * @author matsuda
 */
@Bean(table="marketing_coupon")
public class MarketingCouponDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2451580030533162827L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	
	/**
	 * 会社コード
	 */
	private int companyCd;

	/**
	 * クーポンマスタ番号
	 */
	private Integer mcCouponMastNo;

	/**
	 * タイトル（手動設定の場合のみ）
	 */
	private String mcTitle;

	/**
	 * クーポン区分
	 */
	private String mcCouponKbn;

	/**
	 * 商品ID（自動設定、または手動で割引種別が会計の場合はnull）
	 */
	private String mcGoodsId;

	/**
	 * 割引円
	 */
	private Integer mcDiscountPrice;

	/**
	 * 割引％引き
	 */
	private Integer mcDiscountPercent;

	/**
	 * レシートに印字する備考
	 */
	private String mcNote;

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
	 * 適応期限
	 */
	private Timestamp mcLimitDate;

	/**
	 * 適応期限有無
	 */
	private boolean mcLimitFlg;

	/**
	 * 割引種別
	 */
	private String mcWariSyu;

	/**
	 * 割引区分(１：円、２：％)
	 */
	private String mcDiscountKbn;
	
	/**
	 * 店舗グループNO
	 */
	private int tenpoGroupNo;
	
	/**
	 * クーポン内容（新規会員用）
	 */
	private String mcTextHtml;
	
	/**
	 * 有効
	 */
	private boolean mcActive;

/*----------------------------------------------*/
/* 表示項目等										*/
/*----------------------------------------------*/	

	/**
	 * @return mcActive
	 */
	public boolean isMcActive() {
		return mcActive;
	}

	/**
	 * @param mcActive セットする mcActive
	 */
	public void setMcActive(boolean mcActive) {
		this.mcActive = mcActive;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public int getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(int companyCd) {
		this.companyCd = companyCd;
	}
	
	/**
	 * @return mcCouponMastNo
	 */
	@Column("mc_coupon_mast_no")
	public Integer getMcCouponMastNo() {
		return mcCouponMastNo;
	}

	/**
	 * @param mcCouponMastNo 設定する mcCouponMastNo
	 */
	public void setMcCouponMastNo(Integer mcCouponMastNo) {
		this.mcCouponMastNo = mcCouponMastNo;
	}
	
	/**
	 * @return mcTitle
	 */
	@Column("mc_title")
	public String getMcTitle() {
		return mcTitle;
	}

	/**
	 * @param mcTitle 設定する mcTitle
	 */
	public void setMcTitle(String mcTitle) {
		this.mcTitle = mcTitle;
	}

	/**
	 * @return mcCouponKbn
	 */
	@Column("mc_coupon_kbn")
	public String getMcCouponKbn() {
		return mcCouponKbn;
	}

	/**
	 * @param mcCouponKbn 設定する mcCouponKbn
	 */
	public void setMcCouponKbn(String mcCouponKbn) {
		this.mcCouponKbn = mcCouponKbn;
	}

	/**
	 * @return mcGoodsId
	 */
	@Column("mc_goods_id")
	public String getMcGoodsId() {
		return mcGoodsId;
	}

	/**
	 * @param mcGoodsId 設定する mcGoodsId
	 */
	public void setMcGoodsId(String mcGoodsId) {
		this.mcGoodsId = mcGoodsId;
	}

	/**
	 * @return mcDiscountPrice
	 */
	@Column("mc_discount_price")
	public Integer getMcDiscountPrice() {
		return mcDiscountPrice;
	}

	/**
	 * @param mcDiscountPrice 設定する mcDiscountPrice
	 */
	public void setMcDiscountPrice(Integer mcDiscountPrice) {
		this.mcDiscountPrice = mcDiscountPrice;
	}

	/**
	 * @return mcDiscountPercent
	 */
	@Column("mc_discount_percent")
	public Integer getMcDiscountPercent() {
		return mcDiscountPercent;
	}

	/**
	 * @param mcDiscountPercent 設定する mcDiscountPercent
	 */
	public void setMcDiscountPercent(Integer mcDiscountPercent) {
		this.mcDiscountPercent = mcDiscountPercent;
	}

	/**
	 * @return mcNote
	 */
	@Column("mc_note")
	public String getMcNote() {
		return mcNote;
	}

	/**
	 * @param mcNote 設定する mcNote
	 */
	public void setMcNote(String mcNote) {
		this.mcNote = mcNote;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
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
	 * @param updUser 設定する updUser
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
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return mcEndDate
	 */
	@Column("mc_limit_date")
	public Timestamp getMcLimitDate() {
		return mcLimitDate;
	}

	/**
	 * @param mcLimitDate 設定する mcLimitDate
	 */
	public void setMcLimitDate(Timestamp mcLimitDate) {
		this.mcLimitDate = mcLimitDate;
	}

	/**
	 * @return mcLimitFlg
	 */
	@Column("mc_limit_flg")
	public boolean isMcLimitFlg() {
		return mcLimitFlg;
	}

	/**
	 * @param mcLimitFlg 設定する mcLimitFlg
	 */
	public void setMcLimitFlg(boolean mcLimitFlg) {
		this.mcLimitFlg = mcLimitFlg;
	}

	/**
	 * @return mcWariSyu
	 */
	@Column("mc_wari_syu")
	public String getMcWariSyu() {
		return mcWariSyu;
	}

	/**
	 * @param mcWariSyu 設定する mcWariSyu
	 */
	public void setMcWariSyu(String mcWariSyu) {
		this.mcWariSyu = mcWariSyu;
	}

	/**
	 * @return mcDiscountKbn
	 */
	@Column("mc_discount_kbn")
	public String getMcDiscountKbn() {
		return mcDiscountKbn;
	}

	/**
	 * @param mcDiscountKbn 設定する mcDiscountKbn
	 */
	public void setMcDiscountKbn(String mcDiscountKbn) {
		this.mcDiscountKbn = mcDiscountKbn;
	}
	
	/**
	 * @return tenpoGroupNo
	 */
	@Column("tenpo_group_no")
	public int getTenpoGroupNo() {
		return tenpoGroupNo;
	}
	
	/**
	 * @param tenpoGroupNo 設定する tenpoGroupNo
	 */
	public void setTenpoGroupNo(int tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}

	/**
	 * @return mcTextHtml
	 */
	@Column("mc_text_html")
	public String getMcTextHtml() {
		return mcTextHtml;
	}

	/**
	 * @param mcTextHtml 設定する mcTextHtml
	 */
	public void setMcTextHtml(String mcTextHtml) {
		this.mcTextHtml = mcTextHtml;
	}

}
