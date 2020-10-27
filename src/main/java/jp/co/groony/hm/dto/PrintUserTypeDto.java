/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author ikemoto
 *
 */
@Bean(table="print_user_type")
public class PrintUserTypeDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 870500132510502566L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 *
	 */
	private Integer companyCd;

	/**
	 *
	 */
	private Integer putNo;

	/**
	 *
	 */
	private String putName;

	/**
	 *
	 */
	private double putFormY;

	/**
	 *
	 */
	private double putFormX;

	/**
	 *
	 */
	private boolean putPrintDest;

	/**
	 *
	 */
	private boolean putTextDest;

	/**
	 *
	 */
	private String putAddWaku;

	/**
	 *
	 */
	private String putPostCardStr;

	/**
	 *
	 */
	private boolean putPostSp;

	/**
	 *
	 */
	private boolean putAtesaki;

	/**
	 *
	 */
	private boolean putSashi;

	/**
	 *
	 */
	private double putKouY;

	/**
	 *
	 */
	private double putKouX;

	/**
	 *
	 */
	private double putAddNoY;

	/**
	 *
	 */
	private double putAddNoX;

	/**
	 *
	 */
	private double putAtesakiY;

	/**
	 *
	 */
	private double putAtesakiX;

	/**
	 *
	 */
	private double putAtesakiAddY;

	/**
	 *
	 */
	private double putAtesakiAddX;

	/**
	 *
	 */
	private double putSashiY;

	/**
	 *
	 */
	private double putSashiX;

	/**
	 *
	 */
	private double putSashiAddY;

	/**
	 *
	 */
	private double putSashiAddX;

	/**
	 *
	 */
	private String putFont;

	/**
	 *
	 */
	private String putAtesakiTextP;

	/**
	 *
	 */
	private String putAtesakiAddTextP;

	/**
	 *
	 */
	private String putSashiTextP;

	/**
	 *
	 */
	private String putSashiAddTextP;

	/**
	 *
	 */
	private double putSashiAddNoY;

	/**
	 *
	 */
	private double putSashiAddNoX;

	/**
	 *
	 */
	private String regUser;

	/**
	 *
	 */
	private Timestamp regDate;

	/**
	 *
	 */
	private String updUser;

	/**
	 *
	 */
	private Timestamp timestamp;

	/**
	 * 宛先郵便番号フォントサイズ
	 */
	private BigDecimal putFontSizeAtePost;

	/**
	 * 宛先住所フォントサイズ
	 */
	private BigDecimal putFontSizeAteAddress;

	/**
	 * 宛先氏名フォントサイズ
	 */
	private BigDecimal putFontSizeAte;

	/**
	 * 差出人郵便番号フォントサイズ
	 */
	private BigDecimal putFontSizeSashiPost;

	/**
	 * 差出人住所フォントサイズ
	 */
	private BigDecimal putFontSizeSashiAddress;

	/**
	 * 差出人氏名フォントサイズ
	 */
	private BigDecimal putFontSizeSashi;

	/**
	 * フォント（太字）
	 */
	private boolean putFontStyle;

	/**
	 * 種類区分
	 */
	private String putTypeKbn;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;
	/**
	 * DMユーザ定義用紙一覧項目（印刷方向）
	 */
	private String putPrintDestStr;
	/**
	 * DMユーザ定義用紙一覧項目（テキスト方向）
	 */
	private String putTextDestStr;
	/**
	 * DMユーザ定義用紙一覧項目（郵便番号枠）
	 */
	private String putAddWakuStr;
	/**
	 * DMユーザ定義用紙一覧項目（切手スペース）
	 */
	private String putPostSpStr;
	/**
	 * DMユーザ定義用紙一覧項目（差出人）
	 */
	private String putAtesakiStr;
	/**
	 * DMユーザ定義用紙一覧項目（差出人）
	 */
	private String putSashiStr;

	/**
	 * キー情報設定
	 */
	public void setPkey(int companyCd, int putNo){

		this.companyCd = companyCd;
		this.putNo = putNo;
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
	 * @return putNo
	 */
	@Column("put_no")
	public Integer getPutNo() {
		return putNo;
	}

	/**
	 * @param putNo 設定する putNo
	 */
	public void setPutNo(Integer putNo) {
		this.putNo = putNo;
	}

	/**
	 * @return putName
	 */
	@Column("put_name")
	public String getPutName() {
		return putName;
	}

	/**
	 * @param putName 設定する putName
	 */
	public void setPutName(String putName) {
		this.putName = putName;
	}

	/**
	 * @return putFormY
	 */
	@Column("put_form_y")
	public double getPutFormY() {
		return putFormY;
	}

	/**
	 * @param putFormY 設定する putFormY
	 */
	public void setPutFormY(double putFormY) {
		this.putFormY = putFormY;
	}

	/**
	 * @return putFormX
	 */
	@Column("put_form_x")
	public double getPutFormX() {
		return putFormX;
	}

	/**
	 * @param putFormX 設定する putFormX
	 */
	public void setPutFormX(double putFormX) {
		this.putFormX = putFormX;
	}

	/**
	 * @return putPrintDest
	 */
	@Column("put_print_dest")
	public boolean isPutPrintDest() {
		return putPrintDest;
	}

	/**
	 * @param putPrintDest 設定する putPrintDest
	 */
	public void setPutPrintDest(boolean putPrintDest) {
		this.putPrintDest = putPrintDest;
	}

	/**
	 * @return putTextDest
	 */
	@Column("put_text_dest")
	public boolean isPutTextDest() {
		return putTextDest;
	}

	/**
	 * @param putTextDest 設定する putTextDest
	 */
	public void setPutTextDest(boolean putTextDest) {
		this.putTextDest = putTextDest;
	}

	/**
	 * @return putAddWaku
	 */
	@Column("put_add_waku")
	public String getPutAddWaku() {
		return putAddWaku;
	}

	/**
	 * @param putAddWaku 設定する putAddWaku
	 */
	public void setPutAddWaku(String putAddWaku) {
		this.putAddWaku = putAddWaku;
	}

	/**
	 * @return putPostSp
	 */
	@Column("put_post_sp")
	public boolean isPutPostSp() {
		return putPostSp;
	}

	/**
	 * @param putPostSp 設定する putPostSp
	 */
	public void setPutPostSp(boolean putPostSp) {
		this.putPostSp = putPostSp;
	}

	/**
	 * @return putAtesaki
	 */
	@Column("put_atesaki")
	public boolean isPutAtesaki() {
		return putAtesaki;
	}

	/**
	 * @param putAtesaki 設定する putAtesaki
	 */
	public void setPutAtesaki(boolean putAtesaki) {
		this.putAtesaki = putAtesaki;
	}

	/**
	 * @return putSashi
	 */
	@Column("put_sashi")
	public boolean isPutSashi() {
		return putSashi;
	}

	/**
	 * @param putSashi 設定する putSashi
	 */
	public void setPutSashi(boolean putSashi) {
		this.putSashi = putSashi;
	}

	/**
	 * @return putKouY
	 */
	@Column("put_kou_y")
	public double getPutKouY() {
		return putKouY;
	}

	/**
	 * @param putKouY 設定する putKouY
	 */
	public void setPutKouY(double putKouY) {
		this.putKouY = putKouY;
	}

	/**
	 * @return putKouX
	 */
	@Column("put_kou_x")
	public double getPutKouX() {
		return putKouX;
	}

	/**
	 * @param putKouX 設定する putKouX
	 */
	public void setPutKouX(double putKouX) {
		this.putKouX = putKouX;
	}

	/**
	 * @return putAddNoY
	 */
	@Column("put_add_no_y")
	public double getPutAddNoY() {
		return putAddNoY;
	}

	/**
	 * @param putAddNoY 設定する putAddNoY
	 */
	public void setPutAddNoY(double putAddNoY) {
		this.putAddNoY = putAddNoY;
	}

	/**
	 * @return putAddNoX
	 */
	@Column("put_add_no_x")
	public double getPutAddNoX() {
		return putAddNoX;
	}

	/**
	 * @param putAddNoX 設定する putAddNoX
	 */
	public void setPutAddNoX(double putAddNoX) {
		this.putAddNoX = putAddNoX;
	}

	/**
	 * @return putAtesakiY
	 */
	@Column("put_atesaki_y")
	public double getPutAtesakiY() {
		return putAtesakiY;
	}

	/**
	 * @param putAtesakiY 設定する putAtesakiY
	 */
	public void setPutAtesakiY(double putAtesakiY) {
		this.putAtesakiY = putAtesakiY;
	}

	/**
	 * @return putAtesakiX
	 */
	@Column("put_atesaki_x")
	public double getPutAtesakiX() {
		return putAtesakiX;
	}

	/**
	 * @param putAtesakiX 設定する putAtesakiX
	 */
	public void setPutAtesakiX(double putAtesakiX) {
		this.putAtesakiX = putAtesakiX;
	}

	/**
	 * @return putSashiY
	 */
	@Column("put_sashi_y")
	public double getPutSashiY() {
		return putSashiY;
	}

	/**
	 * @param putSashiY 設定する putSashiY
	 */
	public void setPutSashiY(double putSashiY) {
		this.putSashiY = putSashiY;
	}

	/**
	 * @return putSashiX
	 */
	@Column("put_sashi_x")
	public double getPutSashiX() {
		return putSashiX;
	}

	/**
	 * @param putSashiX 設定する putSashiX
	 */
	public void setPutSashiX(double putSashiX) {
		this.putSashiX = putSashiX;
	}

	/**
	 * @return putFont
	 */
	@Column("put_font")
	public String getPutFont() {
		return putFont;
	}

	/**
	 * @param putFont 設定する putFont
	 */
	public void setPutFont(String putFont) {
		this.putFont = putFont;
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

	public boolean isDelflg() {
		return delflg;
	}

	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	public String getPutAddWakuStr() {
		return putAddWakuStr;
	}

	public void setPutAddWakuStr(String putAddWakuStr) {
		this.putAddWakuStr = putAddWakuStr;
	}

	public String getPutAtesakiStr() {
		return putAtesakiStr;
	}

	public void setPutAtesakiStr(String putAtesakiStr) {
		this.putAtesakiStr = putAtesakiStr;
	}

	public String getPutPostSpStr() {
		return putPostSpStr;
	}

	public void setPutPostSpStr(String putPostSpStr) {
		this.putPostSpStr = putPostSpStr;
	}

	public String getPutPrintDestStr() {
		return putPrintDestStr;
	}

	public void setPutPrintDestStr(String putPrintDestStr) {
		this.putPrintDestStr = putPrintDestStr;
	}

	public String getPutSashiStr() {
		return putSashiStr;
	}

	public void setPutSashiStr(String putSashiStr) {
		this.putSashiStr = putSashiStr;
	}

	public String getPutTextDestStr() {
		return putTextDestStr;
	}

	public void setPutTextDestStr(String putTextDestStr) {
		this.putTextDestStr = putTextDestStr;
	}

	public double getPutAtesakiAddX() {
		return putAtesakiAddX;
	}

	public void setPutAtesakiAddX(double putAtesakiAddX) {
		this.putAtesakiAddX = putAtesakiAddX;
	}

	public double getPutAtesakiAddY() {
		return putAtesakiAddY;
	}

	public void setPutAtesakiAddY(double putAtesakiAddY) {
		this.putAtesakiAddY = putAtesakiAddY;
	}

	public double getPutSashiAddX() {
		return putSashiAddX;
	}

	public void setPutSashiAddX(double putSashiAddX) {
		this.putSashiAddX = putSashiAddX;
	}

	public double getPutSashiAddY() {
		return putSashiAddY;
	}

	public void setPutSashiAddY(double putSashiAddY) {
		this.putSashiAddY = putSashiAddY;
	}

	/**
	 * @return putAtesakiAddTextP
	 */
	public String getPutAtesakiAddTextP() {
		return putAtesakiAddTextP;
	}

	/**
	 * @param putAtesakiAddTextP 設定する putAtesakiAddTextP
	 */
	public void setPutAtesakiAddTextP(String putAtesakiAddTextP) {
		this.putAtesakiAddTextP = putAtesakiAddTextP;
	}

	/**
	 * @return putAtesakiTextP
	 */
	public String getPutAtesakiTextP() {
		return putAtesakiTextP;
	}

	/**
	 * @param putAtesakiTextP 設定する putAtesakiTextP
	 */
	public void setPutAtesakiTextP(String putAtesakiTextP) {
		this.putAtesakiTextP = putAtesakiTextP;
	}

	/**
	 * @return putSashiAddTextP
	 */
	public String getPutSashiAddTextP() {
		return putSashiAddTextP;
	}

	/**
	 * @param putSashiAddTextP 設定する putSashiAddTextP
	 */
	public void setPutSashiAddTextP(String putSashiAddTextP) {
		this.putSashiAddTextP = putSashiAddTextP;
	}

	/**
	 * @return putSashiTextP
	 */
	public String getPutSashiTextP() {
		return putSashiTextP;
	}

	/**
	 * @param putSashiTextP 設定する putSashiTextP
	 */
	public void setPutSashiTextP(String putSashiTextP) {
		this.putSashiTextP = putSashiTextP;
	}

	/**
	 * @return putSashiAddNoX
	 */
	public double getPutSashiAddNoX() {
		return putSashiAddNoX;
	}

	/**
	 * @param putSashiAddNoX 設定する putSashiAddNoX
	 */
	public void setPutSashiAddNoX(double putSashiAddNoX) {
		this.putSashiAddNoX = putSashiAddNoX;
	}

	/**
	 * @return putSashiAddNoY
	 */
	public double getPutSashiAddNoY() {
		return putSashiAddNoY;
	}

	/**
	 * @param putSashiAddNoY 設定する putSashiAddNoY
	 */
	public void setPutSashiAddNoY(double putSashiAddNoY) {
		this.putSashiAddNoY = putSashiAddNoY;
	}

	/**
	 * @return putPostCardStr
	 */
	@Column("put_post_card_str")
	public String getPutPostCardStr() {
		return putPostCardStr;
	}

	/**
	 * @param putPostCardStr 設定する putPostCardStr
	 */
	public void setPutPostCardStr(String putPostCardStr) {
		this.putPostCardStr = putPostCardStr;
	}

	/**
	 * @return putFontSizeAtePost
	 */
	@Column("put_font_size_ate_post")
	public BigDecimal getPutFontSizeAtePost() {
		return putFontSizeAtePost;
	}

	/**
	 * @param putFontSizeAtePost セットする putFontSizeAtePost
	 */
	public void setPutFontSizeAtePost(BigDecimal putFontSizeAtePost) {
		this.putFontSizeAtePost = putFontSizeAtePost;
	}

	/**
	 * @return putFontSizeAteAddress
	 */
	@Column("put_font_size_ate_address")
	public BigDecimal getPutFontSizeAteAddress() {
		return putFontSizeAteAddress;
	}

	/**
	 * @param putFontSizeAteAddress セットする putFontSizeAteAddress
	 */
	public void setPutFontSizeAteAddress(BigDecimal putFontSizeAteAddress) {
		this.putFontSizeAteAddress = putFontSizeAteAddress;
	}

	/**
	 * @return putFontSizeAte
	 */
	@Column("put_font_size_ate")
	public BigDecimal getPutFontSizeAte() {
		return putFontSizeAte;
	}

	/**
	 * @param putFontSizeAte セットする putFontSizeAte
	 */
	public void setPutFontSizeAte(BigDecimal putFontSizeAte) {
		this.putFontSizeAte = putFontSizeAte;
	}

	/**
	 * @return putFontSizeSashiPost
	 */
	@Column("put_font_size_sashi_post")
	public BigDecimal getPutFontSizeSashiPost() {
		return putFontSizeSashiPost;
	}

	/**
	 * @param putFontSizeSashiPost セットする putFontSizeSashiPost
	 */
	public void setPutFontSizeSashiPost(BigDecimal putFontSizeSashiPost) {
		this.putFontSizeSashiPost = putFontSizeSashiPost;
	}

	/**
	 * @return putFontSizeSashiAddress
	 */
	@Column("put_font_size_sashi_address")
	public BigDecimal getPutFontSizeSashiAddress() {
		return putFontSizeSashiAddress;
	}

	/**
	 * @param putFontSizeSashiAddress セットする putFontSizeSashiAddress
	 */
	public void setPutFontSizeSashiAddress(BigDecimal putFontSizeSashiAddress) {
		this.putFontSizeSashiAddress = putFontSizeSashiAddress;
	}

	/**
	 * @return putFontSizeSashi
	 */
	@Column("put_font_size_sashi")
	public BigDecimal getPutFontSizeSashi() {
		return putFontSizeSashi;
	}

	/**
	 * @param putFontSizeSashi セットする putFontSizeSashi
	 */
	public void setPutFontSizeSashi(BigDecimal putFontSizeSashi) {
		this.putFontSizeSashi = putFontSizeSashi;
	}

	/**
	 * @return putFontStyle
	 */
	@Column("put_font_style")
	public boolean isPutFontStyle() {
		return putFontStyle;
	}

	/**
	 * @param putFontStyle セットする putFontStyle
	 */
	public void setPutFontStyle(boolean putFontStyle) {
		this.putFontStyle = putFontStyle;
	}

	/**
	 * @return putTypeKbn
	 */
	@Column("put_type_kbn")
	public String getPutTypeKbn() {
		return putTypeKbn;
	}

	/**
	 * @param putTypeKbn セットする putTypeKbn
	 */
	public void setPutTypeKbn(String putTypeKbn) {
		this.putTypeKbn = putTypeKbn;
	}

}
