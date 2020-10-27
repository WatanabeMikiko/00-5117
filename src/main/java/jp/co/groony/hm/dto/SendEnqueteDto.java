/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * アンケート通知メール配信TBL DTO
 * @author T.Anzawa
 *
 */
@Bean(table="send_enquete")
public class SendEnqueteDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5302450572047524789L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/	
	/**
	 * 
	 */
	private Integer enqNo;

	/**
	 * 
	 */
	private Integer companyCd;

	/**
	 * 
	 */
	private String senqTargetKbn;

	/**
	 * 
	 */
	private String senqTargetKokbn;

	/**
	 * 
	 */
	private String senqTargetTadd;

	/**
	 * 
	 */
	private String senqTargetSex;

	/**
	 * 
	 */
	private String senqTargetArea;

	/**
	 * 
	 */
	private String senqTargetJob;

	/**
	 * 
	 */
	private String senqTargetGene;
	
	/**
	 * 配信先（顧客グループ）
	 */
	private Integer senqTargetKyaKanriGrp;

	/**
	 * 
	 */
	private String senqSubject;

	/**
	 * 
	 */
	private String senqFooter;

	/**
	 * 
	 */
	private String senqFromMadd;

	/**
	 * 
	 */
	private String senqFromName;

	/**
	 * 
	 */
	private String senqText;

	/**
	 * 
	 */
	private String senqSendKbn;

	/**
	 * 
	 */
	private Timestamp senqSendDatetime;

	/**
	 * 
	 */
	private String senqSendStatus;

	/**
	 * 
	 */
	private Integer senqSendAllcnt;

	/**
	 * 
	 */
	private Integer senqSendCnt;

	/**
	 * 
	 */
	private Integer senqSendErrcnt;

	/**
	 * 
	 */
	private Integer senqDtaskId;
	
	/**
	 * アンケート通知メール書式
	 */
	private String senqTextFormat;
	
	/**
	 * キーワードAND OR
	 */
	private String senqTargetKeywordAndOr;
	
	/**
	 * キーワード
	 */
	private String senqTargetKeyword;
	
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
	 * 配信先区分名称
	 */
	private String senqTargetKbnName;
	/**
	 * 配信先（顧客区分）名称
	 */
	private String senqTargetKokbnName;
	/**
	 * 配信先（アドレス）名称
	 */
	private String senqTargetTaddName;
	/**
	 * 配信先（性別）名称
	 */
	private String senqTargetSexName;
	/**
	 * 配信先（エリア）名称
	 */
	private String senqTargetAreaName;
	/**
	 * 配信先（職業）名称
	 */
	private String senqTargetJobName;
	/**
	 * 配信先（年代）名称
	 */
	private String senqTargetGeneName;
	/**
	 * 配信先（顧客グループ）名称
	 */
	private String senqTargetKyaKanriGrpName;
	/**
	 * 配信区分名称
	 */
	private String senqSendKbnName;
	/**
	 * 配信ステータス名称
	 */
	private String senqSendStatusName;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * クローン
	 */
	public SendEnqueteDto clone() {
		
		SendEnqueteDto senqDto = new SendEnqueteDto();
		
		senqDto.enqNo = this.enqNo;
		senqDto.companyCd = this.companyCd;
		senqDto.senqTargetKbn = this.senqTargetKbn;
		senqDto.senqTargetKokbn = this.senqTargetKokbn;
		senqDto.senqTargetTadd = this.senqTargetTadd;
		senqDto.senqTargetSex = this.senqTargetSex;
		senqDto.senqTargetArea = this.senqTargetArea;
		senqDto.senqTargetJob = this.senqTargetJob;
		senqDto.senqTargetGene = this.senqTargetGene;
		senqDto.senqTargetKyaKanriGrp = this.senqTargetKyaKanriGrp;
		senqDto.senqSubject = this.senqSubject;
		senqDto.senqFooter = this.senqFooter;
		senqDto.senqFromMadd = this.senqFromMadd;
		senqDto.senqFromName = this.senqFromName;
		senqDto.senqText = this.senqText;
		senqDto.senqTextFormat = this.senqTextFormat;
		senqDto.senqSendKbn = this.senqSendKbn;
		senqDto.senqSendDatetime = this.senqSendDatetime;
		senqDto.senqSendStatus = this.senqSendStatus;
		senqDto.senqSendAllcnt = this.senqSendAllcnt;
		senqDto.senqSendCnt = this.senqSendCnt;
		senqDto.senqSendErrcnt = this.senqSendErrcnt;
		senqDto.senqDtaskId = this.senqDtaskId;
		senqDto.senqTargetKbnName = this.senqTargetKbnName;
		senqDto.senqTargetKokbnName = this.senqTargetKokbnName;
		senqDto.senqTargetTaddName = this.senqTargetTaddName;
		senqDto.senqTargetSexName = this.senqTargetSexName;
		senqDto.senqTargetAreaName = this.senqTargetAreaName;
		senqDto.senqTargetJobName = this.senqTargetJobName;
		senqDto.senqTargetGeneName = this.senqTargetGeneName;
		senqDto.senqTargetKyaKanriGrpName = this.senqTargetKyaKanriGrpName;
		senqDto.senqSendKbnName = this.senqSendKbnName;
		senqDto.senqSendStatusName = this.senqSendStatusName;
		senqDto.senqTargetKeywordAndOr = this.senqTargetKeywordAndOr;
		senqDto.senqTargetKeyword = this.senqTargetKeyword;
		senqDto.regUser = this.regUser;
		senqDto.regDate = this.regDate;
		senqDto.updUser = this.updUser;
		senqDto.timestamp = this.timestamp;
		
		return senqDto;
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
	 * @return enqNo
	 */
	@Column("enq_no")
	public Integer getEnqNo() {
		return enqNo;
	}

	/**
	 * @param enqNo 設定する enqNo
	 */
	public void setEnqNo(Integer enqNo) {
		this.enqNo = enqNo;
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
	 * @return senqTargetKbn
	 */
	@Column("senq_target_kbn")
	public String getSenqTargetKbn() {
		return senqTargetKbn;
	}

	/**
	 * @param senqTargetKbn 設定する senqTargetKbn
	 */
	public void setSenqTargetKbn(String senqTargetKbn) {
		this.senqTargetKbn = senqTargetKbn;
	}

	/**
	 * @return senqTargetKokbn
	 */
	@Column("senq_target_kokbn")
	public String getSenqTargetKokbn() {
		return senqTargetKokbn;
	}

	/**
	 * @param senqTargetKokbn 設定する senqTargetKokbn
	 */
	public void setSenqTargetKokbn(String senqTargetKokbn) {
		this.senqTargetKokbn = senqTargetKokbn;
	}

	/**
	 * @return senqTargetTadd
	 */
	@Column("senq_target_tadd")
	public String getSenqTargetTadd() {
		return senqTargetTadd;
	}

	/**
	 * @param senqTargetTadd 設定する senqTargetTadd
	 */
	public void setSenqTargetTadd(String senqTargetTadd) {
		this.senqTargetTadd = senqTargetTadd;
	}

	/**
	 * @return senqTargetSex
	 */
	@Column("senq_target_sex")
	public String getSenqTargetSex() {
		return senqTargetSex;
	}

	/**
	 * @param senqTargetSex 設定する senqTargetSex
	 */
	public void setSenqTargetSex(String senqTargetSex) {
		this.senqTargetSex = senqTargetSex;
	}

	/**
	 * @return senqTargetArea
	 */
	@Column("senq_target_area")
	public String getSenqTargetArea() {
		return senqTargetArea;
	}

	/**
	 * @param senqTargetArea 設定する senqTargetArea
	 */
	public void setSenqTargetArea(String senqTargetArea) {
		this.senqTargetArea = senqTargetArea;
	}

	/**
	 * @return senqTargetJob
	 */
	@Column("senq_target_job")
	public String getSenqTargetJob() {
		return senqTargetJob;
	}

	/**
	 * @param senqTargetJob 設定する senqTargetJob
	 */
	public void setSenqTargetJob(String senqTargetJob) {
		this.senqTargetJob = senqTargetJob;
	}

	/**
	 * @return senqTargetGene
	 */
	@Column("senq_target_gene")
	public String getSenqTargetGene() {
		return senqTargetGene;
	}

	/**
	 * @param senqTargetGene 設定する senqTargetGene
	 */
	public void setSenqTargetGene(String senqTargetGene) {
		this.senqTargetGene = senqTargetGene;
	}

	/**
	 * @return senqSubject
	 */
	@Column("senq_subject")
	public String getSenqSubject() {
		return senqSubject;
	}

	/**
	 * @param senqSubject 設定する senqSubject
	 */
	public void setSenqSubject(String senqSubject) {
		this.senqSubject = senqSubject;
	}

	/**
	 * @return senqFooter
	 */
	@Column("senq_footer")
	public String getSenqFooter() {
		return senqFooter;
	}

	/**
	 * @param senqFooter 設定する senqFooter
	 */
	public void setSenqFooter(String senqFooter) {
		this.senqFooter = senqFooter;
	}

	/**
	 * @return senqFromMadd
	 */
	@Column("senq_from_madd")
	public String getSenqFromMadd() {
		return senqFromMadd;
	}

	/**
	 * @param senqFromMadd 設定する senqFromMadd
	 */
	public void setSenqFromMadd(String senqFromMadd) {
		this.senqFromMadd = senqFromMadd;
	}

	/**
	 * @return senqFromName
	 */
	@Column("senq_from_name")
	public String getSenqFromName() {
		return senqFromName;
	}

	/**
	 * @param senqFromName 設定する senqFromName
	 */
	public void setSenqFromName(String senqFromName) {
		this.senqFromName = senqFromName;
	}

	/**
	 * @return senqText
	 */
	@Column("senq_text")
	public String getSenqText() {
		return senqText;
	}

	/**
	 * @param senqText 設定する senqText
	 */
	public void setSenqText(String senqText) {
		this.senqText = senqText;
	}

	/**
	 * @return senqSendKbn
	 */
	@Column("senq_send_kbn")
	public String getSenqSendKbn() {
		return senqSendKbn;
	}

	/**
	 * @param senqSendKbn 設定する senqSendKbn
	 */
	public void setSenqSendKbn(String senqSendKbn) {
		this.senqSendKbn = senqSendKbn;
	}

	/**
	 * @return senqSendDatetime
	 */
	@Column("senq_send_datetime")
	public Timestamp getSenqSendDatetime() {
		return senqSendDatetime;
	}

	/**
	 * @param senqSendDatetime 設定する senqSendDatetime
	 */
	public void setSenqSendDatetime(Timestamp senqSendDatetime) {
		this.senqSendDatetime = senqSendDatetime;
	}

	/**
	 * @return senqSendStatus
	 */
	@Column("senq_send_status")
	public String getSenqSendStatus() {
		return senqSendStatus;
	}

	/**
	 * @param senqSendStatus 設定する senqSendStatus
	 */
	public void setSenqSendStatus(String senqSendStatus) {
		this.senqSendStatus = senqSendStatus;
	}

	/**
	 * @return senqSendAllcnt
	 */
	@Column("senq_send_allcnt")
	public Integer getSenqSendAllcnt() {
		return senqSendAllcnt;
	}

	/**
	 * @param senqSendAllcnt 設定する senqSendAllcnt
	 */
	public void setSenqSendAllcnt(Integer senqSendAllcnt) {
		this.senqSendAllcnt = senqSendAllcnt;
	}

	/**
	 * @return senqSendCnt
	 */
	@Column("senq_send_cnt")
	public Integer getSenqSendCnt() {
		return senqSendCnt;
	}

	/**
	 * @param senqSendCnt 設定する senqSendCnt
	 */
	public void setSenqSendCnt(Integer senqSendCnt) {
		this.senqSendCnt = senqSendCnt;
	}

	/**
	 * @return senqSendErrcnt
	 */
	@Column("senq_send_errcnt")
	public Integer getSenqSendErrcnt() {
		return senqSendErrcnt;
	}

	/**
	 * @param senqSendErrcnt 設定する senqSendErrcnt
	 */
	public void setSenqSendErrcnt(Integer senqSendErrcnt) {
		this.senqSendErrcnt = senqSendErrcnt;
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

	/**
	 * @return senqDtaskId
	 */
	@Column("senq_dtask_id")
	public Integer getSenqDtaskId() {
		return senqDtaskId;
	}

	/**
	 * @param senqDtaskId 設定する senqDtaskId
	 */
	public void setSenqDtaskId(Integer senqDtaskId) {
		this.senqDtaskId = senqDtaskId;
	}

	public String getSenqTargetAreaName() {
		return senqTargetAreaName;
	}

	public void setSenqTargetAreaName(String senqTargetAreaName) {
		this.senqTargetAreaName = senqTargetAreaName;
	}

	public String getSenqTargetGeneName() {
		return senqTargetGeneName;
	}

	public void setSenqTargetGeneName(String senqTargetGeneName) {
		this.senqTargetGeneName = senqTargetGeneName;
	}

	public String getSenqTargetJobName() {
		return senqTargetJobName;
	}

	public void setSenqTargetJobName(String senqTargetJobName) {
		this.senqTargetJobName = senqTargetJobName;
	}

	public String getSenqTargetKbnName() {
		return senqTargetKbnName;
	}

	public void setSenqTargetKbnName(String senqTargetKbnName) {
		this.senqTargetKbnName = senqTargetKbnName;
	}

	public String getSenqTargetKokbnName() {
		return senqTargetKokbnName;
	}

	public void setSenqTargetKokbnName(String senqTargetKokbnName) {
		this.senqTargetKokbnName = senqTargetKokbnName;
	}

	public String getSenqTargetSexName() {
		return senqTargetSexName;
	}

	public void setSenqTargetSexName(String senqTargetSexName) {
		this.senqTargetSexName = senqTargetSexName;
	}

	public String getSenqTargetTaddName() {
		return senqTargetTaddName;
	}

	public void setSenqTargetTaddName(String senqTargetTaddName) {
		this.senqTargetTaddName = senqTargetTaddName;
	}

	public String getSenqSendKbnName() {
		return senqSendKbnName;
	}

	public void setSenqSendKbnName(String senqSendKbnName) {
		this.senqSendKbnName = senqSendKbnName;
	}

	public String getSenqSendStatusName() {
		return senqSendStatusName;
	}

	public void setSenqSendStatusName(String senqSendStatusName) {
		this.senqSendStatusName = senqSendStatusName;
	}

	/**
	 * @return senqTargetKyaKanriGrpName
	 */
	public String getSenqTargetKyaKanriGrpName() {
		return senqTargetKyaKanriGrpName;
	}

	/**
	 * @param senqTargetKyaKanriGrpName 設定する senqTargetKyaKanriGrpName
	 */
	public void setSenqTargetKyaKanriGrpName(String senqTargetKyaKanriGrpName) {
		this.senqTargetKyaKanriGrpName = senqTargetKyaKanriGrpName;
	}

	/**
	 * @return senqTargetKyaKanriGrp
	 */
	@Column("senq_target_kya_kanri_grp")
	public Integer getSenqTargetKyaKanriGrp() {
		return senqTargetKyaKanriGrp;
	}

	/**
	 * @param senqTargetKyaKanriGrp 設定する senqTargetKyaKanriGrp
	 */
	public void setSenqTargetKyaKanriGrp(Integer senqTargetKyaKanriGrp) {
		this.senqTargetKyaKanriGrp = senqTargetKyaKanriGrp;
	}

	
	@Column("senq_text_format")
	public String getSenqTextFormat() {
		return senqTextFormat;
	}

	public void setSenqTextFormat(String senqTextFormat) {
		this.senqTextFormat = senqTextFormat;
	}

	/**
	 * @return senqTargetKeyword
	 */
	public String getSenqTargetKeyword() {
		return senqTargetKeyword;
	}

	/**
	 * @param senqTargetKeyword 設定する senqTargetKeyword
	 */
	public void setSenqTargetKeyword(String senqTargetKeyword) {
		this.senqTargetKeyword = senqTargetKeyword;
	}

	/**
	 * @return senqTargetKeywordAndOr
	 */
	public String getSenqTargetKeywordAndOr() {
		return senqTargetKeywordAndOr;
	}

	/**
	 * @param senqTargetKeywordAndOr 設定する senqTargetKeywordAndOr
	 */
	public void setSenqTargetKeywordAndOr(String senqTargetKeywordAndOr) {
		this.senqTargetKeywordAndOr = senqTargetKeywordAndOr;
	}
}
