/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="step_send_mail_magazine")
public class StepSendMailMagazineDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -2851171535918968626L;
	/**
	 *
	 */
	private Integer stmgNo;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer officeCd;
	/**
	 *
	 */
	private Integer stmgStepItemCd;
	/**
	 *
	 */
	private String stmgTitle;
	/**
	 *
	 */
	private String stmgText;
	/**
	 *
	 */
	private boolean stmgImage;
	/**
	 *
	 */
	private String stmgFooter;
	/**
	 *
	 */
	private Integer stmgStepDay;
	/**
	 *
	 */
	private Timestamp stmgSendDatetime;
	/**
	 *
	 */
	private String stmgSendStatus;
	/**
	 *
	 */
	private Integer stmgSendCnt;
	/**
	 *
	 */
	private Integer stmgSendErrcnt;
	/**
	 *
	 */
	private Integer mmtNo;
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
	 *
	 */
	private String mgFromMadd;
	/**
	 *
	 */
	private String mgFromName;
	/**
	 *
	 */
	private String stmgTextFormat;
	/**
	 *
	 */
	private String stmgGoodsId;
	/**
	 *
	 */
	private boolean stmgDelflg;

	/**
	 * メールフラグ
	 */
	private boolean stmgMailFlag;
	/**
	 * お知らせフラグ
	 */
	private boolean stmgOshiraseFlag;
	/**
	 * お知らせタイトル
	 */
	private String stmgOshiraseTitle;
	/**
	 * お知らせ本文（本文に含まれる画像リンクは絶対URL）
	 */
	private String stmgOshiraseText;
	/**
	 * お知らせ投稿店舗コード
	 */
	private Integer stmgOshiraseToukouOfficeCd;
	/**
	 * お知らせ投稿店舗名
	 */
	private String stmgOshiraseToukouOfficeName;
	/**
	 * お知らせ投稿スタッフID
	 */
	private String stmgOshiraseToukouUserId;
	/**
	 * お知らせ投稿スタッフ名
	 */
	private String stmgOshiraseToukouUserName;
	/**
	 * お知らせアイキャッチ画像 絶対URL
	 */
	private String stmgOshiraseEyeCatchingImgUrl;

	//以下、DB以外

	/**
	 * 更新ユーザ名
	 */
	private String updUserName;

	/**
	 * 配信ステータス名
	 */
	private String stmgSendStatusName;

	/**
	 *
	 */
	private boolean stmgSendStatusPlan;

	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * 商品名
	 */
	private String gdsGoodsName;

	/**
	 * 配信停止
	 */
	private boolean stopMailFlg;

	/**
	 * @return stmgNo
	 */
	@Column("stmg_no")
	public Integer getStmgNo() {
		return stmgNo;
	}

	/**
	 * @param stmgNo セットする stmgNo
	 */
	public void setStmgNo(Integer stmgNo) {
		this.stmgNo = stmgNo;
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
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return stmgStepItemCd
	 */
	@Column("stmg_step_item_cd")
	public Integer getStmgStepItemCd() {
		return stmgStepItemCd;
	}

	/**
	 * @param stmgStepItemCd セットする stmgStepItemCd
	 */
	public void setStmgStepItemCd(Integer stmgStepItemCd) {
		this.stmgStepItemCd = stmgStepItemCd;
	}

	/**
	 * @return stmgTitle
	 */
	@Column("stmg_title")
	public String getStmgTitle() {
		return stmgTitle;
	}

	/**
	 * @param stmgTitle セットする stmgTitle
	 */
	public void setStmgTitle(String stmgTitle) {
		this.stmgTitle = stmgTitle;
	}

	/**
	 * @return stmgText
	 */
	@Column("stmg_text")
	public String getStmgText() {
		return stmgText;
	}

	/**
	 * @param stmgText セットする stmgText
	 */
	public void setStmgText(String stmgText) {
		this.stmgText = stmgText;
	}

	/**
	 * @return stmgImage
	 */
	@Column("stmg_image")
	public boolean isStmgImage() {
		return stmgImage;
	}

	/**
	 * @param stmgImage セットする stmgImage
	 */
	public void setStmgImage(boolean stmgImage) {
		this.stmgImage = stmgImage;
	}

	/**
	 * @return stmgFooter
	 */
	@Column("stmg_footer")
	public String getStmgFooter() {
		return stmgFooter;
	}

	/**
	 * @param stmgFooter セットする stmgFooter
	 */
	public void setStmgFooter(String stmgFooter) {
		this.stmgFooter = stmgFooter;
	}

	/**
	 * @return stmgStepDay
	 */
	@Column("stmg_step_day")
	public Integer getStmgStepDay() {
		return stmgStepDay;
	}

	/**
	 * @param stmgStepDay セットする stmgStepDay
	 */
	public void setStmgStepDay(Integer stmgStepDay) {
		this.stmgStepDay = stmgStepDay;
	}

	/**
	 * @return stmgSendDatetime
	 */
	@Column("stmg_send_datetime")
	public Timestamp getStmgSendDatetime() {
		return stmgSendDatetime;
	}

	/**
	 * @param stmgSendDatetime セットする stmgSendDatetime
	 */
	public void setStmgSendDatetime(Timestamp stmgSendDatetime) {
		this.stmgSendDatetime = stmgSendDatetime;
	}

	/**
	 * @return stmgSendStatus
	 */
	@Column("stmg_send_status")
	public String getStmgSendStatus() {
		return stmgSendStatus;
	}

	/**
	 * @param stmgSendStatus セットする stmgSendStatus
	 */
	public void setStmgSendStatus(String stmgSendStatus) {
		this.stmgSendStatus = stmgSendStatus;
	}

	/**
	 * @return stmgSendCnt
	 */
	@Column("stmg_send_cnt")
	public Integer getStmgSendCnt() {
		return stmgSendCnt;
	}

	/**
	 * @param stmgSendCnt セットする stmgSendCnt
	 */
	public void setStmgSendCnt(Integer stmgSendCnt) {
		this.stmgSendCnt = stmgSendCnt;
	}

	/**
	 * @return stmgSendErrcnt
	 */
	@Column("stmg_send_errcnt")
	public Integer getStmgSendErrcnt() {
		return stmgSendErrcnt;
	}

	/**
	 * @param stmgSendErrcnt セットする stmgSendErrcnt
	 */
	public void setStmgSendErrcnt(Integer stmgSendErrcnt) {
		this.stmgSendErrcnt = stmgSendErrcnt;
	}

	/**
	 * @return mmtNo
	 */
	@Column("mmt_no")
	public Integer getMmtNo() {
		return mmtNo;
	}

	/**
	 * @param mmtNo セットする mmtNo
	 */
	public void setMmtNo(Integer mmtNo) {
		this.mmtNo = mmtNo;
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
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return mgFromMadd
	 */
	@Column("mg_from_madd")
	public String getMgFromMadd() {
		return mgFromMadd;
	}

	/**
	 * @param mgFromMadd セットする mgFromMadd
	 */
	public void setMgFromMadd(String mgFromMadd) {
		this.mgFromMadd = mgFromMadd;
	}

	/**
	 * @return mgFromName
	 */
	@Column("mg_from_name")
	public String getMgFromName() {
		return mgFromName;
	}

	/**
	 * @param mgFromName セットする mgFromName
	 */
	public void setMgFromName(String mgFromName) {
		this.mgFromName = mgFromName;
	}

	/**
	 * @return stmgTextFormat
	 */
	@Column("stmg_text_format")
	public String getStmgTextFormat() {
		return stmgTextFormat;
	}

	/**
	 * @param stmgTextFormat セットする stmgTextFormat
	 */
	public void setStmgTextFormat(String stmgTextFormat) {
		this.stmgTextFormat = stmgTextFormat;
	}

	/**
	 * @return stmgGoodsId
	 */
	@Column("stmg_goods_id")
	public String getStmgGoodsId() {
		return stmgGoodsId;
	}

	/**
	 * @param stmgGoodsId セットする stmgGoodsId
	 */
	public void setStmgGoodsId(String stmgGoodsId) {
		this.stmgGoodsId = stmgGoodsId;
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
	 * @return stmgSendStatusName
	 */
	public String getStmgSendStatusName() {
		return stmgSendStatusName;
	}

	/**
	 * @param stmgSendStatusName セットする stmgSendStatusName
	 */
	public void setStmgSendStatusName(String stmgSendStatusName) {
		this.stmgSendStatusName = stmgSendStatusName;
	}

	/**
	 * @return stmgSendStatusPlan
	 */
	public boolean isStmgSendStatusPlan() {
		return stmgSendStatusPlan;
	}

	/**
	 * @param stmgSendStatusPlan セットする stmgSendStatusPlan
	 */
	public void setStmgSendStatusPlan(boolean stmgSendStatusPlan) {
		this.stmgSendStatusPlan = stmgSendStatusPlan;
	}

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return gdsGoodsName
	 */
	public String getGdsGoodsName() {
		return gdsGoodsName;
	}

	/**
	 * @param gdsGoodsName セットする gdsGoodsName
	 */
	public void setGdsGoodsName(String gdsGoodsName) {
		this.gdsGoodsName = gdsGoodsName;
	}

	/**
	 * @return stmgDelflg
	 */
	public boolean isStmgDelflg() {
		return stmgDelflg;
	}

	/**
	 * @param stmgDelflg セットする stmgDelflg
	 */
	public void setStmgDelflg(boolean stmgDelflg) {
		this.stmgDelflg = stmgDelflg;
	}

	/**
	 * @return stopMailFlg
	 */
	public boolean isStopMailFlg() {
		return stopMailFlg;
	}

	/**
	 * @param stopMailFlg セットする stopMailFlg
	 */
	public void setStopMailFlg(boolean stopMailFlg) {
		this.stopMailFlg = stopMailFlg;
	}

	/**
	 * @return stmgMailFlag
	 */
	@Column("stmg_mail_flag")
	public boolean isStmgMailFlag() {
		return stmgMailFlag;
	}

	/**
	 * @param stmgMailFlag セットする stmgMailFlag
	 */
	public void setStmgMailFlag(boolean stmgMailFlag) {
		this.stmgMailFlag = stmgMailFlag;
	}

	/**
	 * @return stmgOshiraseFlag
	 */
	@Column("stmg_oshirase_flag")
	public boolean isStmgOshiraseFlag() {
		return stmgOshiraseFlag;
	}

	/**
	 * @param stmgOshiraseFlag セットする stmgOshiraseFlag
	 */
	public void setStmgOshiraseFlag(boolean stmgOshiraseFlag) {
		this.stmgOshiraseFlag = stmgOshiraseFlag;
	}

	/**
	 * @return stmgOshiraseTitle
	 */
	@Column("stmg_oshirase_title")
	public String getStmgOshiraseTitle() {
		return stmgOshiraseTitle;
	}

	/**
	 * @param stmgOshiraseTitle セットする stmgOshiraseTitle
	 */
	public void setStmgOshiraseTitle(String stmgOshiraseTitle) {
		this.stmgOshiraseTitle = stmgOshiraseTitle;
	}

	/**
	 * @return stmgOshiraseText
	 */
	@Column("stmg_oshirase_text")
	public String getStmgOshiraseText() {
		return stmgOshiraseText;
	}

	/**
	 * @param stmgOshiraseText セットする stmgOshiraseText
	 */
	public void setStmgOshiraseText(String stmgOshiraseText) {
		this.stmgOshiraseText = stmgOshiraseText;
	}

	/**
	 * @return stmgOshiraseToukouOfficeCd
	 */
	@Column("stmg_oshirase_toukou_office_cd")
	public Integer getStmgOshiraseToukouOfficeCd() {
		return stmgOshiraseToukouOfficeCd;
	}

	/**
	 * @param stmgOshiraseToukouOfficeCd セットする stmgOshiraseToukouOfficeCd
	 */
	public void setStmgOshiraseToukouOfficeCd(Integer stmgOshiraseToukouOfficeCd) {
		this.stmgOshiraseToukouOfficeCd = stmgOshiraseToukouOfficeCd;
	}

	/**
	 * @return stmgOshiraseToukouOfficeName
	 */
	@Column("stmg_oshirase_toukou_office_name")
	public String getStmgOshiraseToukouOfficeName() {
		return stmgOshiraseToukouOfficeName;
	}

	/**
	 * @param stmgOshiraseToukouOfficeName セットする stmgOshiraseToukouOfficeName
	 */
	public void setStmgOshiraseToukouOfficeName(String stmgOshiraseToukouOfficeName) {
		this.stmgOshiraseToukouOfficeName = stmgOshiraseToukouOfficeName;
	}

	/**
	 * @return stmgOshiraseToukouUserId
	 */
	@Column("stmg_oshirase_toukou_user_id")
	public String getStmgOshiraseToukouUserId() {
		return stmgOshiraseToukouUserId;
	}

	/**
	 * @param stmgOshiraseToukouUserId セットする stmgOshiraseToukouUserId
	 */
	public void setStmgOshiraseToukouUserId(String stmgOshiraseToukouUserId) {
		this.stmgOshiraseToukouUserId = stmgOshiraseToukouUserId;
	}

	/**
	 * @return stmgOshiraseToukouUserName
	 */
	@Column("stmg_oshirase_toukou_user_name")
	public String getStmgOshiraseToukouUserName() {
		return stmgOshiraseToukouUserName;
	}

	/**
	 * @param stmgOshiraseToukouUserName セットする stmgOshiraseToukouUserName
	 */
	public void setStmgOshiraseToukouUserName(String stmgOshiraseToukouUserName) {
		this.stmgOshiraseToukouUserName = stmgOshiraseToukouUserName;
	}

	/**
	 * @return stmgOshiraseEyeCatchingImgUrl
	 */
	@Column("stmg_oshirase_eye_catching_img_url")
	public String getStmgOshiraseEyeCatchingImgUrl() {
		return stmgOshiraseEyeCatchingImgUrl;
	}

	/**
	 * @param stmgOshiraseEyeCatchingImgUrl セットする stmgOshiraseEyeCatchingImgUrl
	 */
	public void setStmgOshiraseEyeCatchingImgUrl(String stmgOshiraseEyeCatchingImgUrl) {
		this.stmgOshiraseEyeCatchingImgUrl = stmgOshiraseEyeCatchingImgUrl;
	}

}
