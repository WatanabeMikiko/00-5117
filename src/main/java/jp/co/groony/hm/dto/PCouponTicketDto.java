/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/dto/PCouponTicketDto.java,v 1.3 2010/09/02 05:47:53 anzawa Exp $
 * VERSION   : $Revision: 1.3 $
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
 * 発行クーポン券dto
 * @author shirokawa
 */
@Bean(table="p_coupon_ticket")
public class PCouponTicketDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1793562982734588962L;

	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/
	
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * オフィスコード
	 */
	private Integer officeCd;

	/**
	 * 端末ID
	 */
	private String termId;

	/**
	 * 発行クーポン番号
	 */
	private Integer pctPrintCouponNo;

	/**
	 * クーポンマスタ番号
	 */
	private Integer pctCouponMastNo;

	/**
	 * 店舗グループNO
	 */
	private Integer tenpoGroupNo;

	/**
	 * 商品ID(会計クーポンの場合はNULL）
	 */
	private String goodsId;

	/**
	 * 発行時タイトル
	 */
	private String pctTitle;

	/**
	 * クーポン区分
	 */
	private String pctCouponKbn;

	/**
	 * 発行時適応期限有無
	 */
	private Boolean pctLimitFlg;

	/**
	 * 発行時適応期限
	 */
	private Timestamp pctLimitDate;

	/**
	 * 発行時割引種別
	 */
	private String pctWariSyu;

	/**
	 * 発行時割引区分
	 */
	private String pctDiscountKbn;

	/**
	 * 発行時割引円
	 */
	private Integer pctDiscountPrice;

	/**
	 * 発行時割引％引き
	 */
	private Integer pctDiscountPercent;

	/**
	 * 発行時レシートに印字する備考
	 */
	private String pctNote;

	/**
	 * 発行売上No
	 */
	private Integer pctIssueSalesNo;
	
	/**
	 * クーポンアクセスキー（ランダムな文字列）
	 */
	private String pctCouponKey;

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
	 * 同期No
	 */
	private Integer syncNo;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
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
	 * @param officeCd 設定する officeCd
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
	 * @param termId 設定する termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return pctPrintCouponNo
	 */
	@Column("pct_print_coupon_no")
	public Integer getPctPrintCouponNo() {
		return pctPrintCouponNo;
	}

	/**
	 * @param pctPrintCouponNo 設定する pctPrintCouponNo
	 */
	public void setPctPrintCouponNo(Integer pctPrintCouponNo) {
		this.pctPrintCouponNo = pctPrintCouponNo;
	}

	/**
	 * @return pctCouponMastNo
	 */
	@Column("pct_coupon_mast_no")
	public Integer getPctCouponMastNo() {
		return pctCouponMastNo;
	}

	/**
	 * @param pctCouponMastNo 設定する pctCouponMastNo
	 */
	public void setPctCouponMastNo(Integer pctCouponMastNo) {
		this.pctCouponMastNo = pctCouponMastNo;
	}

	/**
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId 設定する goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * @return pctTitle
	 */
	@Column("pct_title")
	public String getPctTitle() {
		return pctTitle;
	}

	/**
	 * @param pctTitle 設定する pctTitle
	 */
	public void setPctTitle(String pctTitle) {
		this.pctTitle = pctTitle;
	}

	/**
	 * @return pctCouponKbn
	 */
	@Column("pct_coupon_kbn")
	public String getPctCouponKbn() {
		return pctCouponKbn;
	}

	/**
	 * @param pctCouponKbn 設定する pctCouponKbn
	 */
	public void setPctCouponKbn(String pctCouponKbn) {
		this.pctCouponKbn = pctCouponKbn;
	}

	/**
	 * @return pctLimitFlg
	 */
	@Column("pct_limit_flg")
	public Boolean isPctLimitFlg() {
		return pctLimitFlg;
	}

	/**
	 * @param pctLimitFlg 設定する pctLimitFlg
	 */
	public void setPctLimitFlg(Boolean pctLimitFlg) {
		this.pctLimitFlg = pctLimitFlg;
	}

	/**
	 * @return pctLimitDate
	 */
	@Column("pct_limit_date")
	public Timestamp getPctLimitDate() {
		return pctLimitDate;
	}

	/**
	 * @param pctLimitDate 設定する pctLimitDate
	 */
	public void setPctLimitDate(Timestamp pctLimitDate) {
		this.pctLimitDate = pctLimitDate;
	}

	/**
	 * @return pctWariSyu
	 */
	@Column("pct_wari_syu")
	public String getPctWariSyu() {
		return pctWariSyu;
	}

	/**
	 * @param pctWariSyu 設定する pctWariSyu
	 */
	public void setPctWariSyu(String pctWariSyu) {
		this.pctWariSyu = pctWariSyu;
	}

	/**
	 * @return pctDiscountKbn
	 */
	@Column("pct_discount_kbn")
	public String getPctDiscountKbn() {
		return pctDiscountKbn;
	}

	/**
	 * @param pctDiscountKbn 設定する pctDiscountKbn
	 */
	public void setPctDiscountKbn(String pctDiscountKbn) {
		this.pctDiscountKbn = pctDiscountKbn;
	}

	/**
	 * @return pctDiscountPrice
	 */
	@Column("pct_discount_price")
	public Integer getPctDiscountPrice() {
		return pctDiscountPrice;
	}

	/**
	 * @param pctDiscountPrice 設定する pctDiscountPrice
	 */
	public void setPctDiscountPrice(Integer pctDiscountPrice) {
		this.pctDiscountPrice = pctDiscountPrice;
	}

	/**
	 * @return pctDiscountPercent
	 */
	@Column("pct_discount_percent")
	public Integer getPctDiscountPercent() {
		return pctDiscountPercent;
	}

	/**
	 * @param pctDiscountPercent 設定する pctDiscountPercent
	 */
	public void setPctDiscountPercent(Integer pctDiscountPercent) {
		this.pctDiscountPercent = pctDiscountPercent;
	}

	/**
	 * @return pctNote
	 */
	@Column("pct_note")
	public String getPctNote() {
		return pctNote;
	}

	/**
	 * @param pctNote 設定する pctNote
	 */
	public void setPctNote(String pctNote) {
		this.pctNote = pctNote;
	}

	/**
	 * @return pctIssueSalesNo
	 */
	@Column("pct_issue_sales_no")
	public Integer getPctIssueSalesNo() {
		return pctIssueSalesNo;
	}

	/**
	 * @param pctIssueSalesNo 設定する pctIssueSalesNo
	 */
	public void setPctIssueSalesNo(Integer pctIssueSalesNo) {
		this.pctIssueSalesNo = pctIssueSalesNo;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate 設定する updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return syncNo
	 */
	@Column("sync_no")
	public Integer getSyncNo() {
		return syncNo;
	}

	/**
	 * @param syncNo 設定する syncNo
	 */
	public void setSyncNo(Integer syncNo) {
		this.syncNo = syncNo;
	}

	/**
	 * @return tenpoGroupNo
	 */
	@Column("tenpo_group_no")
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	/**
	 * @param tenpoGroupNo 設定する tenpoGroupNo
	 */
	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}

	/**
	 * @return pctCouponKey
	 */
	@Column("pct_coupon_key")
	public String getPctCouponKey() {
		return pctCouponKey;
	}

	/**
	 * @param pctCouponKey 設定する pctCouponKey
	 */
	public void setPctCouponKey(String pctCouponKey) {
		this.pctCouponKey = pctCouponKey;
	}

}
