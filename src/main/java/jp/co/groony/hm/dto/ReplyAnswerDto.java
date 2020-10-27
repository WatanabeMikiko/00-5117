/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * アンケート返答内容
 * @author h.ikemoto
 *
 */
@Bean(table="reply_answer")
public class ReplyAnswerDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7551105245380121605L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/	
	/**
	 * 
	 */
	private Integer replyNo;
	
	private Integer replyAnswerNo;

	/**
	 * 
	 */
	private Integer enqqNo;

	/**
	 * 
	 */
	private Integer companyCd;

	/**
	 * 
	 */
	private Integer enqNo;

	/**
	 * 
	 */
	private String enqqKbn;

	/**
	 * 
	 */
	private Integer repOneqAitemNo;

	/**
	 * 
	 */
	private String repFreeqAns;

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
/* 表示項目										*/
/*----------------------------------------------*/	
	/**
	 * 設問テキスト
	 */
	private String repEnqqText;
	/**
	 * 択一回答項目テキスト
	 */
	private String repAitemText;
	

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
	 * @return replyNo
	 */
	@Column("reply_no")
	public Integer getReplyNo() {
		return replyNo;
	}

	/**
	 * @param replyNo 設定する replyNo
	 */
	public void setReplyNo(Integer replyNo) {
		this.replyNo = replyNo;
	}

	/**
	 * @return enqqNo
	 */
	@Column("enqq_no")
	public Integer getEnqqNo() {
		return enqqNo;
	}

	/**
	 * @param enqqNo 設定する enqqNo
	 */
	public void setEnqqNo(Integer enqqNo) {
		this.enqqNo = enqqNo;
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
	 * @return enqqKbn
	 */
	@Column("enqq_kbn")
	public String getEnqqKbn() {
		return enqqKbn;
	}

	/**
	 * @param enqqKbn 設定する enqqKbn
	 */
	public void setEnqqKbn(String enqqKbn) {
		this.enqqKbn = enqqKbn;
	}

	/**
	 * @return repOneqAitemNo
	 */
	@Column("rep_oneq_aitem_no")
	public Integer getRepOneqAitemNo() {
		return repOneqAitemNo;
	}

	/**
	 * @param repOneqAitemNo 設定する repOneqAitemNo
	 */
	public void setRepOneqAitemNo(Integer repOneqAitemNo) {
		this.repOneqAitemNo = repOneqAitemNo;
	}

	/**
	 * @return repFreeqAns
	 */
	@Column("rep_freeq_ans")
	public String getRepFreeqAns() {
		return repFreeqAns;
	}

	/**
	 * @param repFreeqAns 設定する repFreeqAns
	 */
	public void setRepFreeqAns(String repFreeqAns) {
		this.repFreeqAns = repFreeqAns;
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
	 * @return updDate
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

	public String getRepAitemText() {
		return repAitemText;
	}

	public void setRepAitemText(String repAitemText) {
		this.repAitemText = repAitemText;
	}

	public String getRepEnqqText() {
		return repEnqqText;
	}

	public void setRepEnqqText(String repEnqqText) {
		this.repEnqqText = repEnqqText;
	}

	/**
	 * @return replyAnswerNo
	 */
	@Column("reply_answer_no")
	public Integer getReplyAnswerNo() {
		return replyAnswerNo;
	}

	/**
	 * @param replyAnswerNo 設定する replyAnswerNo
	 */
	public void setReplyAnswerNo(Integer replyAnswerNo) {
		this.replyAnswerNo = replyAnswerNo;
	}

}
