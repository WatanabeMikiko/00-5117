/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author shirokawa
 *
 */
@Bean(table="news_letter_template")
public class NewsLetterTemplateDto implements Serializable{
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1970709314928456259L;

	/**
	 * 
	 */
	private Integer nltNo;

	/**
	 * 
	 */
	private Integer companyCd;

	/**
	 * 
	 */
	private String nltName;

	/**
	 * 
	 */
	private String nltTitle;

	/**
	 * 
	 */
	private String nltText;

	/**
	 * 
	 */
	private String nltImage;

	/**
	 * 
	 */
	private String nltSign;

	/**
	 * 
	 */
	private String nltTextFormat;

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

	/*----------------------------------------------*/
	/* 表示項目等									*/
	/*----------------------------------------------*/	
	/**
	 * 削除フラグ
	 */
	private boolean delflg;
	/**
	 * 画像URL
	 */
	private String imageUrl;
	/**
	 * 画像有無フラグ
	 */
	private boolean nltImageFlg;
	/**
	 * メルマガ名
	 */
	private String nltnlName;
	/**
	 * 更新ユーザ名
	 */
	private String updUserName;
	
	/**
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}

	/**
	 * @param delflg 設定する delflg
	 */
	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 * @return imageUrl
	 */
	public String getImageUrl() {
		return imageUrl;
	}

	/**
	 * @param imageUrl 設定する imageUrl
	 */
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	/**
	 * @return nltImageFlg
	 */
	public boolean isNltImageFlg() {
		return nltImageFlg;
	}

	/**
	 * @param nltImageFlg 設定する nltImageFlg
	 */
	public void setNltImageFlg(boolean nltImageFlg) {
		this.nltImageFlg = nltImageFlg;
	}

	/**
	 * @return nltnlName
	 */
	public String getNltnlName() {
		return nltnlName;
	}

	/**
	 * @param nltnlName 設定する nltnlName
	 */
	public void setNltnlName(String nltnlName) {
		this.nltnlName = nltnlName;
	}

	/**
	 * @return updUserName
	 */
	public String getUpdUserName() {
		return updUserName;
	}

	/**
	 * @param updUserName 設定する updUserName
	 */
	public void setUpdUserName(String updUserName) {
		this.updUserName = updUserName;
	}

	/**
	 * @return nltNo
	 */
	@Column("nlt_no")
	public Integer getNltNo() {
		return nltNo;
	}

	/**
	 * @param nltNo 設定する nltNo
	 */
	public void setNltNo(Integer nltNo) {
		this.nltNo = nltNo;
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
	 * @return nltName
	 */
	@Column("nlt_name")
	public String getNltName() {
		return nltName;
	}

	/**
	 * @param nltName 設定する nltName
	 */
	public void setNltName(String nltName) {
		this.nltName = nltName;
	}

	/**
	 * @return nltTitle
	 */
	@Column("nlt_title")
	public String getNltTitle() {
		return nltTitle;
	}

	/**
	 * @param nltTitle 設定する nltTitle
	 */
	public void setNltTitle(String nltTitle) {
		this.nltTitle = nltTitle;
	}

	/**
	 * @return nltText
	 */
	@Column("nlt_text")
	public String getNltText() {
		return nltText;
	}

	/**
	 * @param nltText 設定する nltText
	 */
	public void setNltText(String nltText) {
		this.nltText = nltText;
	}

	/**
	 * @return nltImage
	 */
	@Column("nlt_image")
	public String getNltImage() {
		return nltImage;
	}

	/**
	 * @param nltImage 設定する nltImage
	 */
	public void setNltImage(String nltImage) {
		this.nltImage = nltImage;
	}

	/**
	 * @return nltSign
	 */
	@Column("nlt_sign")
	public String getNltSign() {
		return nltSign;
	}

	/**
	 * @param nltSign 設定する nltSign
	 */
	public void setNltSign(String nltSign) {
		this.nltSign = nltSign;
	}

	/**
	 * @return nltTextFormat
	 */
	@Column("nlt_text_format")
	public String getNltTextFormat() {
		return nltTextFormat;
	}

	/**
	 * @param nltTextFormat 設定する nltTextFormat
	 */
	public void setNltTextFormat(String nltTextFormat) {
		this.nltTextFormat = nltTextFormat;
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

}
