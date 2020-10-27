/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 共通クーポンテンプレート
 *
 * @author h.ikemoto
 *
 */
@Bean(table="coupon_template")
public class CouponTemplateDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -7036884472653357759L;
	/**
	 *
	 */
	private Integer ctNo;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private String ctName;
	/**
	 *
	 */
	private String ctCouponHtml;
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
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}

	/**
	 * 削除選択
	 */
	private boolean delflg;

	/**
	 * 画像URL
	 */
	private String imageUrl;
	/**
	 * 画像有無フラグ
	 */
	private boolean mgctImageFlg;

	/**
	 * 更新ユーザ名
	 */
	private String updUserName;

	/**
	 * テンプレート名(文字数制限)
	 */
	private String ctNameCut;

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
	 * @return ctNo
	 */
	@Column("ct_no")
	public Integer getCtNo() {
		return ctNo;
	}

	/**
	 * @param ctNo セットする ctNo
	 */
	public void setCtNo(Integer ctNo) {
		this.ctNo = ctNo;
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
	 * @return ctName
	 */
	@Column("ct_name")
	public String getCtName() {
		return ctName;
	}

	/**
	 * @param ctName セットする ctName
	 */
	public void setCtName(String ctName) {
		this.ctName = ctName;
	}

	/**
	 * @return ctCouponHtml
	 */
	@Column("ct_coupon_html")
	public String getCtCouponHtml() {
		return ctCouponHtml;
	}

	/**
	 * @param ctCouponHtml セットする ctCouponHtml
	 */
	public void setCtCouponHtml(String ctCouponHtml) {
		this.ctCouponHtml = ctCouponHtml;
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
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @param delflg セットする delflg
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
	 * @param imageUrl セットする imageUrl
	 */
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	/**
	 * @return mgctImageFlg
	 */
	public boolean isMgctImageFlg() {
		return mgctImageFlg;
	}

	/**
	 * @param mgctImageFlg セットする mgctImageFlg
	 */
	public void setMgctImageFlg(boolean mgctImageFlg) {
		this.mgctImageFlg = mgctImageFlg;
	}

	/**
	 * @return updUserName
	 */
	public String getUpdUserName() {
		return updUserName;
	}

	/**
	 * @param updUserName セットする updUserName
	 */
	public void setUpdUserName(String updUserName) {
		this.updUserName = updUserName;
	}

	/**
	 * @return ctNameCut
	 */
	public String getCtNameCut() {
		return ctNameCut;
	}

	/**
	 * @param ctNameCut セットする ctNameCut
	 */
	public void setCtNameCut(String ctNameCut) {
		this.ctNameCut = ctNameCut;
	}


}
