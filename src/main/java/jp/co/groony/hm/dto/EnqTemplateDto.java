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
@Bean(table="enq_template")
public class EnqTemplateDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = 6085025247622464962L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 *
	 */
	private Integer enqtNo;

	/**
	 *
	 */
	private Integer companyCd;

	/**
	 *
	 */
	private String enqtName;

	/**
	 *
	 */
	private String enqtTitle;

	/**
	 *
	 */
	private String enqtText;

	/**
	 *
	 */
	private String enqtImage;

	/**
	 *
	 */
	private String enqtFooter;

	/**
	 *
	 */
	private String enqtTextFormat;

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
	private boolean enqtImageFlg;

	/**
	 * 更新ユーザ名
	 */
	private String updUserName;

	/**
	 * テンプレート名(文字数制限)
	 */
	private String enqtNameCut;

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
	@Column("enqt_no")
	public Integer getEnqtNo() {
		return enqtNo;
	}

	/**
	 * @param enqtNo 設定する enqtNo
	 */
	public void setEnqtNo(Integer enqtNo) {
		this.enqtNo = enqtNo;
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
	@Column("enqt_name")
	public String getEnqtName() {
		return enqtName;
	}

	/**
	 * @param enqtName 設定する enqtName
	 */
	public void setEnqtName(String enqtName) {
		this.enqtName = enqtName;
	}

	/**
	 * @return enqtTitle
	 */
	@Column("enqt_title")
	public String getEnqtTitle() {
		return enqtTitle;
	}

	/**
	 * @param enqtTitle 設定する enqtTitle
	 */
	public void setEnqtTitle(String enqtTitle) {
		this.enqtTitle = enqtTitle;
	}

	/**
	 * @return enqtText
	 */
	@Column("enqt_text")
	public String getEnqtText() {
		return enqtText;
	}

	/**
	 * @param enqtText 設定する enqtText
	 */
	public void setEnqtText(String enqtText) {
		this.enqtText = enqtText;
	}

	/**
	 * @return enqtImage
	 */
	@Column("enqt_image")
	public String getEnqtImage() {
		return enqtImage;
	}

	/**
	 * @param enqtImage 設定する enqtImage
	 */
	public void setEnqtImage(String enqtImage) {
		this.enqtImage = enqtImage;
	}

	/**
	 * @return enqtFooter
	 */
	@Column("enqt_footer")
	public String getEnqtFooter() {
		return enqtFooter;
	}

	/**
	 * @param enqtFooter 設定する enqtFooter
	 */
	public void setEnqtFooter(String enqtFooter) {
		this.enqtFooter = enqtFooter;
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

	public boolean isEnqtImageFlg() {
		return enqtImageFlg;
	}

	public void setEnqtImageFlg(boolean enqtImageFlg) {
		this.enqtImageFlg = enqtImageFlg;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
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
	 * @return enqtTextFormat
	 */
	public String getEnqtTextFormat() {
		return enqtTextFormat;
	}

	/**
	 * @param enqtTextFormat 設定する enqtTextFormat
	 */
	public void setEnqtTextFormat(String enqtTextFormat) {
		this.enqtTextFormat = enqtTextFormat;
	}

	/**
	 * @return enqtNameCut
	 */
	public String getEnqtNameCut() {
		return enqtNameCut;
	}

	/**
	 * @param enqtNameCut 設定する enqtNameCut
	 */
	public void setEnqtNameCut(String enqtNameCut) {
		this.enqtNameCut = enqtNameCut;
	}

}
