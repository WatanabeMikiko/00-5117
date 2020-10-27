/**
 * 
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="reply_answer_note")
public class ReplyAnswerNoteDto {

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
	private Integer replyNo;
	/**
	 * 
	 */
	private Integer enqqNo;
	/**
	 * 
	 */
	private String ranNote;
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
	private Timestamp updDate;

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
	 * @return enqNo
	 */
	@Column("enq_no")
	public Integer getEnqNo() {
		return enqNo;
	}

	/**
	 * @param enqNo セットする enqNo
	 */
	public void setEnqNo(Integer enqNo) {
		this.enqNo = enqNo;
	}

	/**
	 * @return replyNo
	 */
	@Column("reply_no")
	public Integer getReplyNo() {
		return replyNo;
	}

	/**
	 * @param replyNo セットする replyNo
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
	 * @param enqqNo セットする enqqNo
	 */
	public void setEnqqNo(Integer enqqNo) {
		this.enqqNo = enqqNo;
	}

	/**
	 * @return ranNote
	 */
	@Column("ran_note")
	public String getRanNote() {
		return ranNote;
	}

	/**
	 * @param ranNote セットする ranNote
	 */
	public void setRanNote(String ranNote) {
		this.ranNote = ranNote;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

}
