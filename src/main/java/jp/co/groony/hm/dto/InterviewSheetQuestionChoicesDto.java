/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.util.List;

/**
 * @author Nidhi
 *
 */
public class InterviewSheetQuestionChoicesDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4578918619797031388L;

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
	 * ファイル名
	 */
	public String fileName;
	
	/**
	 * ファイルタイトル
	 */
	public String fileTitle;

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
	 * 問診票選択肢
	 */
	public List<InterviewSheetChoicesAnswersDto> choiceItems;

	/**
	 * 単一回答フラグ、true:必須、false:任意
	 */
	public boolean questionKbnSingleFlag;

	/**
	 * 複数回答フラグ、true:必須、false:任意
	 */
	public boolean questionKbnMultipleFlag;

	/**
	 * 自由回答フラグ、true:必須、false:任意
	 */
	public boolean questionKbnFreeFlag;

	/**
	 * 自由回答
	 */
	public String choicesTextFreeAnswer;

	/**
	 * 問診票選択肢コード(問診票選択肢コード:0は自由回答)
	 */
	public Integer choice;

	/**
	 * Error Flag
	 */
	public boolean errorFlag;

	/**
	 * 会社コードを取得します。
	 * 
	 * @return 会社コード
	 */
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
	 * @return the choiceItems
	 */
	public List<InterviewSheetChoicesAnswersDto> getChoiceItems() {
		return choiceItems;
	}

	/**
	 * @param choiceItems the choiceItems to set
	 */
	public void setChoiceItems(List<InterviewSheetChoicesAnswersDto> choiceItems) {
		this.choiceItems = choiceItems;
	}

	/**
	 * @return the questionKbnSingleFlag
	 */
	public boolean isQuestionKbnSingleFlag() {
		return questionKbnSingleFlag;
	}

	/**
	 * @param questionKbnSingleFlag the questionKbnSingleFlag to set
	 */
	public void setQuestionKbnSingleFlag(boolean questionKbnSingleFlag) {
		this.questionKbnSingleFlag = questionKbnSingleFlag;
	}

	/**
	 * @return the questionKbnMultipleFlag
	 */
	public boolean isQuestionKbnMultipleFlag() {
		return questionKbnMultipleFlag;
	}

	/**
	 * @param questionKbnMultipleFlag the questionKbnMultipleFlag to set
	 */
	public void setQuestionKbnMultipleFlag(boolean questionKbnMultipleFlag) {
		this.questionKbnMultipleFlag = questionKbnMultipleFlag;
	}

	/**
	 * @return the questionKbnFreeFlag
	 */
	public boolean isQuestionKbnFreeFlag() {
		return questionKbnFreeFlag;
	}

	/**
	 * @param questionKbnFreeFlag the questionKbnFreeFlag to set
	 */
	public void setQuestionKbnFreeFlag(boolean questionKbnFreeFlag) {
		this.questionKbnFreeFlag = questionKbnFreeFlag;
	}

	/**
	 * @return the choicesTextFreeAnswer
	 */
	public String getChoicesTextFreeAnswer() {
		return choicesTextFreeAnswer;
	}

	/**
	 * @param choicesTextFreeAnswer the choicesTextFreeAnswer to set
	 */
	public void setChoicesTextFreeAnswer(String choicesTextFreeAnswer) {
		this.choicesTextFreeAnswer = choicesTextFreeAnswer;
	}

	/**
	 * @return the choice
	 */
	public Integer getChoice() {
		return choice;
	}

	/**
	 * @param choice the choice to set
	 */
	public void setChoice(Integer choice) {
		this.choice = choice;
	}

	/**
	 * @return the errorFlag
	 */
	public boolean isErrorFlag() {
		return errorFlag;
	}

	/**
	 * @param errorFlag the errorFlag to set
	 */
	public void setErrorFlag(boolean errorFlag) {
		this.errorFlag = errorFlag;
	}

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
