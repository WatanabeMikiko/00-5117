/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * インタビューシート回答 Dto
 * 
 * @author Sumukha
 *
 */

@Bean(table = "interview_sheet_answer")
public class InterviewSheetAnswerDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5345655358831324795L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;

	/**
	 * 問診票設問コード
	 */
	private Integer interviewSheetQuestionCd;

	/**
	 * 問診票選択肢コード(問診票選択肢コード:0は自由回答)
	 */
	private Integer interviewSheetChoicesCd;

	/**
	 * 自由回答
	 */
	private String choicesTextFreeAnswer;

	/**
	 * 設問
	 */
	public String questionText;

	/**
	 * 回答区分、0:単一回答、1:複数回答、2:自由回答
	 */
	public String questionKbn;

	/**
	 * 表示順序
	 */
	public Integer dspOrder;

	/**
	 * 必須フラグ、true:必須、false:任意
	 */
	public boolean requiredFlag;

	/**
	 * 削除フラグ、true:削除済、false:未削除
	 */
	private boolean deleteFlg;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日付
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 更新日付
	 */
	private Timestamp timestamp;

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
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd 設定する kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return interviewSheetQuestionCd
	 */
	@Column("interview_sheet_question_cd")
	public Integer getInterviewSheetQuestionCd() {
		return interviewSheetQuestionCd;
	}

	/**
	 * @param interviewSheetQuestionCd 設定する interviewSheetQuestionCd
	 */
	public void setInterviewSheetQuestionCd(Integer interviewSheetQuestionCd) {
		this.interviewSheetQuestionCd = interviewSheetQuestionCd;
	}

	/**
	 * @return interviewSheetChoicesCd
	 */
	@Column("interview_sheet_choices_cd")
	public Integer getInterviewSheetChoicesCd() {
		return interviewSheetChoicesCd;
	}

	/**
	 * @param interviewSheetChoicesCd 設定する interviewSheetChoicesCd
	 */
	public void setInterviewSheetChoicesCd(Integer interviewSheetChoicesCd) {
		this.interviewSheetChoicesCd = interviewSheetChoicesCd;
	}

	/**
	 * @return choicesTextFreeAnswer
	 */
	@Column("choices_text_free_answer")
	public String getChoicesTextFreeAnswer() {
		return choicesTextFreeAnswer;
	}

	/**
	 * @param choicesTextFreeAnswer 設定する choicesTextFreeAnswer
	 */
	public void setChoicesTextFreeAnswer(String choicesTextFreeAnswer) {
		this.choicesTextFreeAnswer = choicesTextFreeAnswer;
	}

	/**
	 * @return the questionText
	 */
	@Column("question_text")
	public String getQuestionText() {
		return questionText;
	}

	/**
	 * @param questionText the questionText to set
	 */
	public void setQuestionText(String questionText) {
		this.questionText = questionText;
	}

	/**
	 * @return the questionKbn
	 */
	@Column("question_kbn")
	public String getQuestionKbn() {
		return questionKbn;
	}

	/**
	 * @param questionKbn the questionKbn to set
	 */
	public void setQuestionKbn(String questionKbn) {
		this.questionKbn = questionKbn;
	}

	/**
	 * @return the dspOrder
	 */
	@Column("dsp_order")
	public Integer getDspOrder() {
		return dspOrder;
	}

	/**
	 * @param dspOrder the dspOrder to set
	 */
	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}

	/**
	 * @return the requiredFlag
	 */
	@Column("required_flag")
	public boolean isRequiredFlag() {
		return requiredFlag;
	}

	/**
	 * @param requiredFlag the requiredFlag to set
	 */
	public void setRequiredFlag(boolean requiredFlag) {
		this.requiredFlag = requiredFlag;
	}

	/**
	 * @return deleteFlg
	 */
	@Column("delete_flg")
	public boolean getDeleteFlg() {
		return deleteFlg;
	}

	/**
	 * @param deleteFlg 設定する deleteFlg
	 */
	public void setDeleteFlg(boolean deleteFlg) {
		this.deleteFlg = deleteFlg;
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
