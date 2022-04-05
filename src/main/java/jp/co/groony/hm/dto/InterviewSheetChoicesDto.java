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
@Bean(table = "interview_sheet_choices")
public class InterviewSheetChoicesDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -2137718619797031388L;

	/**
	 * 会社コード
	 */
	public Integer companyCd;

	/**
	 * 問診票設問コード
	 */
	public Integer interviewSheetQuestionCd;

	/**
	 * 問診票選択肢コード
	 */
	public Integer interviewSheetChoicesCd;

	/**
	 * 選択肢
	 */
	public String choicesText;

	/**
	 * 表示順序
	 */
	private Integer dspOrder;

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
	 * @return the interviewSheetChoicesCd
	 */
	@Column("interview_sheet_choices_cd")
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
	 * @return the choicesText
	 */
	@Column("choices_text")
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
}
