/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 配信メールマガジンTBL DTO
 * @author T.Anzawa
 *
 */
@Bean(table="send_mail_magazine")
public class SendMailMagazineDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1071820159979367791L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/	
	/**
	 * 
	 */
	private Integer smgNo;

	/**
	 * 
	 */
	private Integer mgNo;

	/**
	 * 
	 */
	private Integer companyCd;

	/**
	 * 
	 */
	private String smgTitle;

	/**
	 * 
	 */
	private String smgText;

	/**
	 * 
	 */
	private String smgImage;

	/**
	 * 
	 */
	private String smgFooter;

	/**
	 * 
	 */
	private String smgSendKbn;
	
	/**
	 * 
	 */
	private Timestamp smgSendDatetime;

	/**
	 * 
	 */
	private String smgSendStatus;

	/**
	 * 
	 */
	private Integer smgSendAllcnt;

	/**
	 * 
	 */
	private Integer smgSendCnt;

	/**
	 * 
	 */
	private Integer smgSendErrcnt;

	/**
	 * 
	 */
	private Integer mmtNo;

	/**
	 * 
	 */
	private Integer smgDtaskId;

	/**
	 * 
	 */
	private boolean smgDelflg;

	/**
	 * 
	 */
	private String smgNote;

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
	private boolean smgQuitLink;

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
	private boolean smgSendStatusPlan;

	/**
	 * 
	 */
	private String smgTextFormat;

	
	
/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/	
	/**
	 * 配信区分名称
	 */
	private String smgSendKbnName;
	/**
	 * 配信ステータス名称
	 */
	private String smgSendStatusName;
	/**
	 * メルマガ名
	 */
	private String smgMgName;
	/**
	 * 配信メルマガ添付画像有無フラグ
	 */
	private boolean smgImageFlg;
	/**
	 * 配信メルマガ添付画像URL
	 */
	private String smgImageUrl;
	
	/**
	 * 最終更新者
	 */
	private String updUserName;
	
	/**
	 * クローン
	 */
	public SendMailMagazineDto clone() {
		
		SendMailMagazineDto smgDto = new SendMailMagazineDto();
		
		smgDto.smgNo = this.smgNo;
		smgDto.mgNo = this.mgNo;
		smgDto.companyCd = this.companyCd;
		smgDto.smgTitle = this.smgTitle;
		smgDto.smgText = this.smgText;
		smgDto.smgImage = this.smgImage;
		smgDto.smgFooter = this.smgFooter;
		smgDto.smgSendKbn = this.smgSendKbn;
		smgDto.smgSendDatetime = this.smgSendDatetime;
		smgDto.smgSendStatus = this.smgSendStatus;
		smgDto.smgSendAllcnt = this.smgSendAllcnt;
		smgDto.smgSendCnt = this.smgSendCnt;
		smgDto.smgSendErrcnt = this.smgSendErrcnt;
		smgDto.mmtNo = this.mmtNo;
		smgDto.smgDtaskId = this.smgDtaskId;
		smgDto.smgDelflg = this.smgDelflg;
		smgDto.smgNote = this.smgNote;
		smgDto.regUser = this.regUser;
		smgDto.regDate = this.regDate;
		smgDto.updUser = this.updUser;
		smgDto.timestamp = this.timestamp;
		smgDto.smgSendKbnName = this.smgSendKbnName;
		smgDto.smgSendStatusName = this.smgSendStatusName;
		smgDto.smgMgName = this.smgMgName;
		smgDto.smgImageFlg = this.smgImageFlg;
		smgDto.smgImageUrl = this.smgImageUrl;
		smgDto.mgFromMadd = this.mgFromMadd;
		smgDto.mgFromName = this.mgFromName;
		smgDto.smgTextFormat = this.smgTextFormat;
		smgDto.smgQuitLink = this.smgQuitLink;
		
		return smgDto;
	}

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
	 * @return smgNo
	 */
	@Column("smg_no")
	public Integer getSmgNo() {
		return smgNo;
	}

	/**
	 * @param smgNo 設定する smgNo
	 */
	public void setSmgNo(Integer smgNo) {
		this.smgNo = smgNo;
	}

	/**
	 * @return mgNo
	 */
	@Column("mg_no")
	public Integer getMgNo() {
		return mgNo;
	}

	/**
	 * @param mgNo 設定する mgNo
	 */
	public void setMgNo(Integer mgNo) {
		this.mgNo = mgNo;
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
	 * @return smgTitle
	 */
	@Column("smg_title")
	public String getSmgTitle() {
		return smgTitle;
	}

	/**
	 * @param smgTitle 設定する smgTitle
	 */
	public void setSmgTitle(String smgTitle) {
		this.smgTitle = smgTitle;
	}

	/**
	 * @return smgText
	 */
	@Column("smg_text")
	public String getSmgText() {
		return smgText;
	}

	/**
	 * @param smgText 設定する smgText
	 */
	public void setSmgText(String smgText) {
		this.smgText = smgText;
	}

	/**
	 * @return smgImage
	 */
	@Column("smg_image")
	public String getSmgImage() {
		return smgImage;
	}

	/**
	 * @param smgImage 設定する smgImage
	 */
	public void setSmgImage(String smgImage) {
		this.smgImage = smgImage;
	}

	/**
	 * @return smgFooter
	 */
	@Column("smg_footer")
	public String getSmgFooter() {
		return smgFooter;
	}

	/**
	 * @param smgFooter 設定する smgFooter
	 */
	public void setSmgFooter(String smgFooter) {
		this.smgFooter = smgFooter;
	}

	/**
	 * @return smgSendKbn
	 */
	@Column("smg_send_kbn")
	public String getSmgSendKbn() {
		return smgSendKbn;
	}

	/**
	 * @param smgSendKbn 設定する smgSendKbn
	 */
	public void setSmgSendKbn(String smgSendKbn) {
		this.smgSendKbn = smgSendKbn;
	}

	/**
	 * @return smgSendDatetime
	 */
	@Column("smg_send_datetime")
	public Timestamp getSmgSendDatetime() {
		return smgSendDatetime;
	}

	/**
	 * @param smgSendDatetime 設定する smgSendDatetime
	 */
	public void setSmgSendDatetime(Timestamp smgSendDatetime) {
		this.smgSendDatetime = smgSendDatetime;
	}

	/**
	 * @return smgSendStatus
	 */
	@Column("smg_send_status")
	public String getSmgSendStatus() {
		return smgSendStatus;
	}

	/**
	 * @param smgSendStatus 設定する smgSendStatus
	 */
	public void setSmgSendStatus(String smgSendStatus) {
		this.smgSendStatus = smgSendStatus;
	}

	/**
	 * @return smgSendAllcnt
	 */
	@Column("smg_send_allcnt")
	public Integer getSmgSendAllcnt() {
		return smgSendAllcnt;
	}

	/**
	 * @param smgSendAllcnt 設定する smgSendAllcnt
	 */
	public void setSmgSendAllcnt(Integer smgSendAllcnt) {
		this.smgSendAllcnt = smgSendAllcnt;
	}

	/**
	 * @return smgSendCnt
	 */
	@Column("smg_send_cnt")
	public Integer getSmgSendCnt() {
		return smgSendCnt;
	}

	/**
	 * @param smgSendCnt 設定する smgSendCnt
	 */
	public void setSmgSendCnt(Integer smgSendCnt) {
		this.smgSendCnt = smgSendCnt;
	}

	/**
	 * @return smgSendErrcnt
	 */
	@Column("smg_send_errcnt")
	public Integer getSmgSendErrcnt() {
		return smgSendErrcnt;
	}

	/**
	 * @param smgSendErrcnt 設定する smgSendErrcnt
	 */
	public void setSmgSendErrcnt(Integer smgSendErrcnt) {
		this.smgSendErrcnt = smgSendErrcnt;
	}

	/**
	 * @return mmtNo
	 */
	@Column("mmt_no")
	public Integer getMmtNo() {
		return mmtNo;
	}

	/**
	 * @param mmtNo 設定する mmtNo
	 */
	public void setMmtNo(Integer mmtNo) {
		this.mmtNo = mmtNo;
	}

	/**
	 * @return dtaskId
	 */
	@Column("smg_dtask_id")
	public Integer getSmgDtaskId() {
		return smgDtaskId;
	}

	/**
	 * @param dtaskId 設定する dtaskId
	 */
	public void setSmgDtaskId(Integer smgDtaskId) {
		this.smgDtaskId = smgDtaskId;
	}

	/**
	 * @return smgDelflg
	 */
	@Column("smg_delflg")
	public boolean isSmgDelflg() {
		return smgDelflg;
	}

	/**
	 * @param smgDelflg 設定する smgDelflg
	 */
	public void setSmgDelflg(boolean smgDelflg) {
		this.smgDelflg = smgDelflg;
	}

	/**
	 * @return smgNote
	 */
	public String getSmgNote() {
		return smgNote;
	}

	/**
	 * @param smgNote 設定する smgNote
	 */
	public void setSmgNote(String smgNote) {
		this.smgNote = smgNote;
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

	public String getSmgSendStatusName() {
		return smgSendStatusName;
	}

	public void setSmgSendStatusName(String smgSendStatusName) {
		this.smgSendStatusName = smgSendStatusName;
	}

	public String getSmgMgName() {
		return smgMgName;
	}

	public void setSmgMgName(String smgMgName) {
		this.smgMgName = smgMgName;
	}

	public boolean isSmgImageFlg() {
		return smgImageFlg;
	}

	public void setSmgImageFlg(boolean smgImageFlg) {
		this.smgImageFlg = smgImageFlg;
	}

	public String getSmgImageUrl() {
		return smgImageUrl;
	}

	public void setSmgImageUrl(String smgImageUrl) {
		this.smgImageUrl = smgImageUrl;
	}

	public String getSmgSendKbnName() {
		return smgSendKbnName;
	}

	public void setSmgSendKbnName(String smgSendKbnName) {
		this.smgSendKbnName = smgSendKbnName;
	}

	/**
	 * @return mgFromMadd
	 */
	@Column("mg_from_madd")
	public String getMgFromMadd() {
		return mgFromMadd;
	}

	/**
	 * @param mgFromMadd 設定する mgFromMadd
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
	 * @param mgFromName 設定する mgFromName
	 */
	public void setMgFromName(String mgFromName) {
		this.mgFromName = mgFromName;
	}

	/**
	 * @return smgSendStatusPlan
	 */
	@Column("smg_send_status_plan")
	public boolean isSmgSendStatusPlan() {
		return smgSendStatusPlan;
	}

	/**
	 * @param smgSendStatusPlan 設定する smgSendStatusPlan
	 */
	public void setSmgSendStatusPlan(boolean smgSendStatusPlan) {
		this.smgSendStatusPlan = smgSendStatusPlan;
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
	 * @return smgTextFormat
	 */
	public String getSmgTextFormat() {
		return smgTextFormat;
	}

	/**
	 * @param smgTextFormat 設定する smgTextFormat
	 */
	public void setSmgTextFormat(String smgTextFormat) {
		this.smgTextFormat = smgTextFormat;
	}

	/**
	 * @return smgQuitLink
	 */
	public boolean isSmgQuitLink() {
		return smgQuitLink;
	}

	/**
	 * @param smgQuitLink 設定する smgQuitLink
	 */
	public void setSmgQuitLink(boolean smgQuitLink) {
		this.smgQuitLink = smgQuitLink;
	}

}
