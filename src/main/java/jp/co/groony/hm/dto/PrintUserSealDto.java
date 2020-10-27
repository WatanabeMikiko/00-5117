/**
 * @author shimajiri;2011/02/07
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author shimajiri
 *
 */
@Bean(table="print_user_seal")
public class PrintUserSealDto implements Serializable {

	/*------------------------------------------*/
	/* 変数										*/
	/*------------------------------------------*/
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2389503134479465986L;

	/**
	 * シール番号
	 * @author shimajiri;2011/02/07
	 */
	private Integer pusNo;
	/**
	 * 会社コード
	 * @author shimajiri;2011/02/07
	 */
	private int companyCd;
	/**
	 * シール名
	 * @author shimajiri;2011/02/07
	 */
	private String pusName;
	/**
	 * 枚数
	 * @author shimajiri;2011/02/07
	 */
	private String labelCnt;
	/**
	 * 上余白
	 * @author shimajiri;2011/02/07
	 */
	private float ueYohaku;
	/**
	 * 左余白
	 * @author shimajiri;2011/02/07
	 */
	private float hidariYohaku;
	/**
	 * シール横幅
	 * @author shimajiri;2011/02/07
	 */
	private float sheYoko;
	/**
	 * シール縦幅
	 * @author shimajiri;2011/02/07
	 */
	private float sheTate;
	/**
	 * シール横間隔
	 * @author shimajiri;2011/02/07
	 */
	private float horizonSp;
	/**
	 * シール縦間隔
	 * @author shimajiri;2011/02/07
	 */
	private float verticalSp;
	/**
	 * 登録ユーザ
	 * @author shimajiri;2011/02/07
	 */
	private String regUser;
	/**
	 * 登録日付
	 * @author shimajiri;2011/02/07
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 * @author shimajiri;2011/02/07
	 */
	private String updUser;
	/**
	 * 更新日付
	 * @author shimajiri;2011/02/07
	 */
	private Timestamp timestamp;
	/**
	 * フォント
	 */
	private String pusFont;
	/**
	 * フォント（太字）
	 */
	private boolean pusFontStyle;
	/**
	 * 宛名住所テキスト表示位置
	 */
	private String pusAtesakiAddTextP;
	/**
	 * 宛名テキスト表示位置
	 */
	private String pusAtesakiTextP;
	/**
	 * 宛先住所フォントサイズ
	 */
	private BigDecimal pusFontSizeAteAddress;
	/**
	 * 宛先氏名フォントサイズ
	 */
	private BigDecimal pusFontSizeAte;

	/*------------------------------------------*/
	/* 画面表示用								*/
	/*------------------------------------------*/
	/*------------------------------------------*/
	/* メソッド									*/
	/*------------------------------------------*/
	/**
	 * @author shimajiri;2011/02/07
	 * @return pusNo
	 */
	@Column("pus_no")
	public Integer getPusNo() {
		return pusNo;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @param pusNo セットする pusNo
	 */
	public void setPusNo(Integer pusNo) {
		this.pusNo = pusNo;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @return companyCd
	 */
	@Column("company_cd")
	public int getCompanyCd() {
		return companyCd;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(int companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @return pusName
	 */
	@Column("pus_name")
	public String getPusName() {
		return pusName;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @param pusName セットする pusName
	 */
	public void setPusName(String pusName) {
		this.pusName = pusName;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @return labelCnt
	 */
	@Column("label_cnt")
	public String getLabelCnt() {
		return labelCnt;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @param labelCnt セットする labelCnt
	 */
	public void setLabelCnt(String labelCnt) {
		this.labelCnt = labelCnt;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @return ueYohaku
	 */
	@Column("ue_yohaku")
	public float getUeYohaku() {
		return ueYohaku;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @param ueYohaku セットする ueYohaku
	 */
	public void setUeYohaku(float ueYohaku) {
		this.ueYohaku = ueYohaku;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @return hidariYohaku
	 */
	@Column("hidari_yohaku")
	public float getHidariYohaku() {
		return hidariYohaku;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @param hidariYohaku セットする hidariYohaku
	 */
	public void setHidariYohaku(float hidariYohaku) {
		this.hidariYohaku = hidariYohaku;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @return sheYoko
	 */
	@Column("she_yoko")
	public float getSheYoko() {
		return sheYoko;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @param sheYoko セットする sheYoko
	 */
	public void setSheYoko(float sheYoko) {
		this.sheYoko = sheYoko;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @return sheTate
	 */
	@Column("she_tate")
	public float getSheTate() {
		return sheTate;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @param sheTate セットする sheTate
	 */
	public void setSheTate(float sheTate) {
		this.sheTate = sheTate;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @return horizonSp
	 */
	@Column("horizon_sp")
	public float getHorizonSp() {
		return horizonSp;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @param horizonSp セットする horizonSp
	 */
	public void setHorizonSp(float horizonSp) {
		this.horizonSp = horizonSp;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @return verticalSp
	 */
	@Column("vertical_sp")
	public float getVerticalSp() {
		return verticalSp;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @param verticalSp セットする verticalSp
	 */
	public void setVerticalSp(float verticalSp) {
		this.verticalSp = verticalSp;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @param timestamp セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return pusFont
	 */
	@Column("pus_font")
	public String getPusFont() {
		return pusFont;
	}

	/**
	 * @param pusFont セットする pusFont
	 */
	public void setPusFont(String pusFont) {
		this.pusFont = pusFont;
	}

	/**
	 * @return pusFontStyle
	 */
	@Column("pus_font_style")
	public boolean isPusFontStyle() {
		return pusFontStyle;
	}

	/**
	 * @param pusFontStyle セットする pusFontStyle
	 */
	public void setPusFontStyle(boolean pusFontStyle) {
		this.pusFontStyle = pusFontStyle;
	}

	/**
	 * @return pusAtesakiAddTextP
	 */
	@Column("pus_atesaki_add_text_p")
	public String getPusAtesakiAddTextP() {
		return pusAtesakiAddTextP;
	}

	/**
	 * @param pusAtesakiAddTextP セットする pusAtesakiAddTextP
	 */
	public void setPusAtesakiAddTextP(String pusAtesakiAddTextP) {
		this.pusAtesakiAddTextP = pusAtesakiAddTextP;
	}

	/**
	 * @return pusAtesakiTextP
	 */
	@Column("pus_atesaki_text_p")
	public String getPusAtesakiTextP() {
		return pusAtesakiTextP;
	}

	/**
	 * @param pusAtesakiTextP セットする pusAtesakiTextP
	 */
	public void setPusAtesakiTextP(String pusAtesakiTextP) {
		this.pusAtesakiTextP = pusAtesakiTextP;
	}

	/**
	 * @return pusFontSizeAteAddress
	 */
	@Column("pus_font_size_ate_address")
	public BigDecimal getPusFontSizeAteAddress() {
		return pusFontSizeAteAddress;
	}

	/**
	 * @param pusFontSizeAteAddress セットする pusFontSizeAteAddress
	 */
	public void setPusFontSizeAteAddress(BigDecimal pusFontSizeAteAddress) {
		this.pusFontSizeAteAddress = pusFontSizeAteAddress;
	}

	/**
	 * @return pusFontSizeAte
	 */
	@Column("pus_font_size_ate")
	public BigDecimal getPusFontSizeAte() {
		return pusFontSizeAte;
	}

	/**
	 * @param pusFontSizeAte セットする pusFontSizeAte
	 */
	public void setPusFontSizeAte(BigDecimal pusFontSizeAte) {
		this.pusFontSizeAte = pusFontSizeAte;
	}

}
