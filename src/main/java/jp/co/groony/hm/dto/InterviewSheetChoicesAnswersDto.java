/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

/**
 * @author Nidhi
 *
 */
public class InterviewSheetChoicesAnswersDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4544918619797031388L;

	/**
	 * 会社コード
	 */
	public Integer companyCd;

	/**
	 * 顧客コード
	 */
	public Integer kokyakuCd;

	/**
	 * 問診票設問コード
	 */
	public Integer interviewSheetQuestionCd;

	/**
	 * 問診票選択肢コード
	 */
	public Integer interviewSheetChoicesCd;

	/**
	 * 問診票選択肢コード
	 */
	public Integer rdoBtnValue;

	/**
	 * 選択肢
	 */
	public String choicesText;

	/**
	 * 問診票選択肢コード(問診票選択肢コード:0は自由回答)
	 */
	public Integer choice;

	/**
	 * 問診票選択肢コード(問診票選択肢コード:0は自由回答)
	 */
	public boolean answerMultiChoiceChecked;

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

	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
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
	 * @return the interviewSheetChoicesCd
	 */
	public Integer getInterviewSheetChoicesCd() {
		return interviewSheetChoicesCd;
	}

	/**
	 * @param interviewSheetChoicesCd the interviewSheetChoicesCd to set
	 */
	public void setInterviewSheetChoicesCd(Integer interviewSheetChoicesCd) {
		this.interviewSheetChoicesCd = interviewSheetChoicesCd;
	}

	/**
	 * @return the rdoBtnValue
	 */
	public Integer getRdoBtnValue() {
		return rdoBtnValue;
	}

	/**
	 * @param rdoBtnValue the rdoBtnValue to set
	 */
	public void setRdoBtnValue(Integer rdoBtnValue) {
		this.rdoBtnValue = rdoBtnValue;
	}

	/**
	 * @return the choicesText
	 */
	public String getChoicesText() {
		return choicesText;
	}

	/**
	 * @param choicesText the choicesText to set
	 */
	public void setChoicesText(String choicesText) {
		this.choicesText = choicesText;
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
	 * @return the answerMultiChoiceChecked
	 */
	public boolean isAnswerMultiChoiceChecked() {
		return answerMultiChoiceChecked;
	}

	/**
	 * @param answerMultiChoiceChecked the answerMultiChoiceChecked to set
	 */
	public void setAnswerMultiChoiceChecked(boolean answerMultiChoiceChecked) {
		this.answerMultiChoiceChecked = answerMultiChoiceChecked;
	}
}