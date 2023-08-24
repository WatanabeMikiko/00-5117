/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author Nidhi
 *
 */
@Bean(table = "interview_sheet_question")
public class InterviewSheetQuestionDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -3235518619797031388L;

	/**
	 * 会社コード
	 */
	public Integer companyCd;

	/**
	 * 問診票設問コード
	 */
	public Integer interviewSheetQuestionCd;

	/**
	 * 設問
	 */
	public String questionText;

	/**
	 * 回答区分、0:単一回答、1:複数回答、2:自由回答
	 */
	public String questionKbn;

	/**
	 * 必須フラグ、true:必須、false:任意
	 */
	public boolean requiredFlag;

	/**
	 * 表示順序
	 */
	public Integer dspOrder;

	/**
	 * 表示区分、0:表示、1:非表示
	 */
	public String dspKbn;

	/**
	 * 削除フラグ、true:削除済、false:未削除
	 */
	public boolean deleteFlg;

	/**
	 * 登録ユーザ
	 */
	public String regUser;
	/**
	 * 登録日付
	 */
	public Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	public String updUser;

	/**
	 * 更新日付
	 */
	public Timestamp timestamp;
	
	/**
	 * group choice cds
	 */
	public String choiceCds;
	
	/**
	 *  group choice texts
	 */
	public String choiceTexts;
	
	/**
	 * ファイル名
	 */
	public String fileName;
	
	/**
	 * ファイルタイトル
	 */
	public String fileTitle;

	/**
	 * 会社コードを取得します。
	 * 
	 * @return 会社コード
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * 会社コードを設定します。
	 * 
	 * @param companyCd 会社コード
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return the interviewSheetQuestionCd
	 */
	@Column("interview_sheet_question_cd")
	public Integer getInterviewSheetQuestionCd() {
		return interviewSheetQuestionCd;
	}

	/**
	 * @param interviewSheetQuestionCd the interviewSheetQuestionCd to set
	 */
	public void setInterviewSheetQuestionCd(Integer interviewSheetQuestionCd) {
		this.interviewSheetQuestionCd = interviewSheetQuestionCd;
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
	 * @return the dspKbn
	 */
	@Column("dsp_kbn")
	public String getDspKbn() {
		return dspKbn;
	}

	/**
	 * @param dspKbn the dspKbn to set
	 */
	public void setDspKbn(String dspKbn) {
		this.dspKbn = dspKbn;
	}

	/**
	 * @return the deleteFlg
	 */
	@Column("delete_flg")
	public boolean isDeleteFlg() {
		return deleteFlg;
	}

	/**
	 * @param deleteFlg the deleteFlg to set
	 */
	public void setDeleteFlg(boolean deleteFlg) {
		this.deleteFlg = deleteFlg;
	}

	/**
	 * 登録ユーザを取得します。
	 * 
	 * @return 登録ユーザ
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * 登録ユーザを設定します。
	 * 
	 * @param regUser 登録ユーザ
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * 登録日付を取得します。
	 * 
	 * @return 登録日付
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * 登録日付を設定します。
	 * 
	 * @param regDate 登録日付
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * 更新ユーザを取得します。
	 * 
	 * @return 更新ユーザ
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * 更新ユーザを設定します。
	 * 
	 * @param updUser 更新ユーザ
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
	 * @return group choice cds
	 */
	public String getChoiceCds() {
		return choiceCds;
	}

	/**
	 * @param group choice cds
	 */
	public void setChoiceCds(String choiceCds) {
		this.choiceCds = choiceCds;
	}
	
	/**
	 * @return group choice texts
	 */
	public String getChoiceTexts() {
		return choiceTexts;
	}

	/**
	 * @param group choice texts
	 */
	public void setChoiceTexts(String choiceTexts) {
		this.choiceTexts = choiceTexts;
	}
	//for interview answer sheet 

	/**
	 * @return the fileName
	 */
	public String getFileName() {
		return fileName;
	}

	/**
	 * @param fileName the fileName to set
	 */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	/**
	 * @return the fileTitle
	 */
	public String getFileTitle() {
		return fileTitle;
	}

	/**
	 * @param fileTitle the fileTitle to set
	 */
	public void setFileTitle(String fileTitle) {
		this.fileTitle = fileTitle;
	}
	
}
