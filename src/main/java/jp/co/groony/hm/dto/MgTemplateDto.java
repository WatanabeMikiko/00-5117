/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author Administrator
 *
 */
@Bean(table="mg_template")
public class MgTemplateDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8282335561956114501L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/	
	/**
	 * 
	 */
	private Integer mgtNo;

	/**
	 * 
	 */
	private Integer companyCd;

	/**
	 * 
	 */
	private String mgtName;

	/**
	 * 
	 */
	private String mgtTitle;

	/**
	 * 
	 */
	private String mgtText;

	/**
	 * 
	 */
	private String mgtImage;

	/**
	 * 
	 */
	private String mgtFooter;

	/**
	 * 
	 */
	private String mgtTextFormat;
	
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
	private boolean mgtImageFlg;
	/**
	 * メルマガ名
	 */
	private String mgtMgName;
	
	/**
	 * 更新ユーザ名
	 */
	private String updUserName;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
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
	 * @return mgtNo
	 */
	@Column("mgt_no")
	public Integer getMgtNo() {
		return mgtNo;
	}

	/**
	 * @param mgtNo 設定する mgtNo
	 */
	public void setMgtNo(Integer mgtNo) {
		this.mgtNo = mgtNo;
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
	 * @return mgtName
	 */
	@Column("mgt_name")
	public String getMgtName() {
		return mgtName;
	}

	/**
	 * @param mgtName 設定する mgtName
	 */
	public void setMgtName(String mgtName) {
		this.mgtName = mgtName;
	}

	/**
	 * @return mgtTitle
	 */
	@Column("mgt_title")
	public String getMgtTitle() {
		return mgtTitle;
	}

	/**
	 * @param mgtTitle 設定する mgtTitle
	 */
	public void setMgtTitle(String mgtTitle) {
		this.mgtTitle = mgtTitle;
	}

	/**
	 * @return mgtText
	 */
	@Column("mgt_text")
	public String getMgtText() {
		return mgtText;
	}

	/**
	 * @param mgtText 設定する mgtText
	 */
	public void setMgtText(String mgtText) {
		this.mgtText = mgtText;
	}

	/**
	 * @return mgtImage
	 */
	@Column("mgt_image")
	public String getMgtImage() {
		return mgtImage;
	}

	/**
	 * @param mgtImage 設定する mgtImage
	 */
	public void setMgtImage(String mgtImage) {
		this.mgtImage = mgtImage;
	}

	/**
	 * @return mgtFooter
	 */
	@Column("mgt_footer")
	public String getMgtFooter() {
		return mgtFooter;
	}

	/**
	 * @param mgtFooter 設定する mgtFooter
	 */
	public void setMgtFooter(String mgtFooter) {
		this.mgtFooter = mgtFooter;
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

	public boolean isMgtImageFlg() {
		return mgtImageFlg;
	}

	public void setMgtImageFlg(boolean mgtImageFlg) {
		this.mgtImageFlg = mgtImageFlg;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public String getMgtMgName() {
		return mgtMgName;
	}

	public void setMgtMgName(String mgtMgName) {
		this.mgtMgName = mgtMgName;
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
	 * @return mgtTextFormat
	 */
	public String getMgtTextFormat() {
		return mgtTextFormat;
	}

	/**
	 * @param mgtTextFormat 設定する mgtTextFormat
	 */
	public void setMgtTextFormat(String mgtTextFormat) {
		this.mgtTextFormat = mgtTextFormat;
	}

}
