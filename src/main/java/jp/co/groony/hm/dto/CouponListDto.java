
/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * @author shirokawa
 * 発行クーポン一覧DTO
 */
public class CouponListDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -6849404674683138561L;

	/**
	 * クーポンマスタ番号
	 */
	private Integer pctCouponMastNo;

	/**
	 * 発行時タイトル
	 */
	private String pctTitle;

	/**
	 * 発行時自動設定or手動設定
	 */
	private String pctCouponKbn;

	/**
	 * 発行時適応期限有無
	 */
	private boolean pctLimitFlg;

	/**
	 * 発行時適応期限
	 */
	private Timestamp pctLimitDate;

	/**
	 * 発行時割引種別
	 */
	private String pctWariSyu;

	/**
	 * 商品名
	 */
	private String gdsGoodsName;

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
	 * 店舗グループNO
	 */
	private Integer tenpoGroupNo;

	/**
	 * 発行時タイトル（表示用）
	 */
	private String pctTitleDisp;

	/**
	 * 発行時割引種別・商品名 or 会計（表示用）
	 */
	private String pctWariSyuGoodsDisp;

	/**
	 * 発行時割引区分・～円引 or ～％引（表示用）
	 */
	private String pctDiscountDisp;

	/**
	 * データフラグ（リンク判断に使用）
	 * true:データ有り false:データ無し
	 */
	private boolean clDataFlg;


	public String getPctWariSyuGoodsDisp() {
		return pctWariSyuGoodsDisp;
	}

	public void setPctWariSyuGoodsDisp(String pctWariSyuGoodsDisp) {
		this.pctWariSyuGoodsDisp = pctWariSyuGoodsDisp;
	}

	public String getPctDiscountDisp() {
		return pctDiscountDisp;
	}

	public void setPctDiscountDisp(String pctDiscountDisp) {
		this.pctDiscountDisp = pctDiscountDisp;
	}

	public Integer getPctDiscountPercent() {
		return pctDiscountPercent;
	}

	public void setPctDiscountPercent(Integer pctDiscountPercent) {
		this.pctDiscountPercent = pctDiscountPercent;
	}

	public Integer getPctDiscountPrice() {
		return pctDiscountPrice;
	}

	public void setPctDiscountPrice(Integer pctDiscountPrice) {
		this.pctDiscountPrice = pctDiscountPrice;
	}

	public String getPctDiscountKbn() {
		return pctDiscountKbn;
	}

	public void setPctDiscountKbn(String pctDiscountKbn) {
		this.pctDiscountKbn = pctDiscountKbn;
	}

	public String getGdsGoodsName() {
		return gdsGoodsName;
	}

	public void setGdsGoodsName(String gdsGoodsName) {
		this.gdsGoodsName = gdsGoodsName;
	}

	public String getPctWariSyu() {
		return pctWariSyu;
	}

	public void setPctWariSyu(String pctWariSyu) {
		this.pctWariSyu = pctWariSyu;
	}

	public String getPctCouponKbn() {
		return pctCouponKbn;
	}

	public void setPctCouponKbn(String pctCouponKbn) {
		this.pctCouponKbn = pctCouponKbn;
	}

	public String getPctTitle() {
		return pctTitle;
	}

	public void setPctTitle(String pctTitle) {
		this.pctTitle = pctTitle;
	}

	public Integer getPctCouponMastNo() {
		return pctCouponMastNo;
	}

	public void setPctCouponMastNo(Integer pctCouponMastNo) {
		this.pctCouponMastNo = pctCouponMastNo;
	}

	public String getPctTitleDisp() {
		return pctTitleDisp;
	}

	public void setPctTitleDisp(String pctTitleDisp) {
		this.pctTitleDisp = pctTitleDisp;
	}

	public Timestamp getPctLimitDate() {
		return pctLimitDate;
	}

	public void setPctLimitDate(Timestamp pctLimitDate) {
		this.pctLimitDate = pctLimitDate;
	}

	public boolean isPctLimitFlg() {
		return pctLimitFlg;
	}

	public void setPctLimitFlg(boolean pctLimitFlg) {
		this.pctLimitFlg = pctLimitFlg;
	}

	public String getPctNote() {
		return pctNote;
	}

	public void setPctNote(String pctNote) {
		this.pctNote = pctNote;
	}

	public boolean isClDataFlg() {
		return clDataFlg;
	}

	public void setClDataFlg(boolean clDataFlg) {
		this.clDataFlg = clDataFlg;
	}

	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}

}
