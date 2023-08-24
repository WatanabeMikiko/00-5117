/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.InterviewSheetQuestionDto;
import jp.co.groony.hm.dto.InterviewSheetQuestionChoicesDto;

/**
 * 問診票設問
 * 
 * @author Nidhi
 *
 */
@S2Dao(bean=InterviewSheetQuestionDto.class)
public interface InterviewSheetQuestionDao {
	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"  question.company_cd " +
			", question.interview_sheet_question_cd " +
			", question.question_text " +
			", question.question_kbn " +
			", question.required_flag " +
			", question.dsp_order " +
			", question.dsp_kbn " +
			", question.delete_flg " +
			", question.reg_user " +
			", question.reg_date " +
			", question.upd_user " +
			", question.upd_date " +
			", question.file_name " +
			", question.file_title " +
		"FROM " +
			"interview_sheet_question question " +
		"WHERE " +
			"question.company_cd = /*companyCd*/ " +
			"AND question.delete_flg = false " +
		"ORDER BY question.company_cd, question.dsp_order, question.interview_sheet_question_cd "
			)
	@Arguments({ "companyCd" })
	public List<InterviewSheetQuestionDto> selectQuestionsByCompanyCd(Integer companyCd);
	
	/**
	 * @param companyCd
	 * @param fromCnt
	 * @param toCnt
	 * @return
	 */
	@Sql(
			"select " +
			"	question.company_cd , " +
			"	question.interview_sheet_question_cd , " +
			"	question.question_text , " +
			"	question.question_kbn , " +
			"	question.dsp_order , " +
			"	question.required_flag, " +
			"	question.file_name , " +
			"	question.file_title  " +
			"from " +
			"	interview_sheet_question question " +
			"where " +
			"	question.company_cd = /*companyCd*/ " +
			"	and question.delete_flg = false " +
			"	and question.dsp_kbn = '0' " +
			"	and ( " +
			"	case " +
			"		when question.question_kbn = '0' " +
			"			or question.question_kbn = '1' then ( " +
			"			select " +
			"				count(interview_sheet_question_cd) " +
			"			from " +
			"				interview_sheet_choices " +
			"			where " +
			"				company_cd = /*companyCd*/ " +
			"				and interview_sheet_question_cd = question.interview_sheet_question_cd) " +
			"			else 1 " +
			"		end ) > 0 " +
			"order by " +
			"	question.dsp_order, " +
			"	question.company_cd, " +
			"	question.interview_sheet_question_cd " +
			"offset /*fromCnt*/ limit /*toCnt*/ "
			)
	@Arguments({ "companyCd", "fromCnt", "toCnt" })
	public List<InterviewSheetQuestionChoicesDto> selectKokyakuQuestions(Integer companyCd, int fromCnt, int toCnt);

	/**
	 * @param companyCd
	 * @param interviewSheetQuestionCd
	 * @return
	 */
	@Sql(
        "select count(company_cd) from interview_sheet_question where company_cd = /*companyCd*/ " +
        "and interview_sheet_question_cd = /*interviewSheetQuestionCd*/  " +
		"and delete_flg = false "
		)
	@Arguments({ "companyCd", "interviewSheetQuestionCd" })
	public Integer selectByQuestionUpdateCount(Integer companyCd, Integer interviewSheetQuestionCd );

	/**
	 * @param companyCd
	 * @param dspOrder
	 * @return
	 */
	@Sql(
        "select count(company_cd) from interview_sheet_question where company_cd = /*companyCd*/ " +
        "and dsp_order = /*dspOrder*/  " +
		"and delete_flg = false "
		)
	@Arguments({ "companyCd", "dspOrder" })
	public Integer selectByQuestionCount(Integer companyCd, Integer dspOrder );

	/**
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"select " +
			"	count(question.company_cd) " +
			"from " +
			"	interview_sheet_question question " +
			"left join interview_sheet_answer answer on " +
			"		answer.company_cd = question.company_cd " +
			"	and answer.kokyaku_cd = /*kokyakuCd*/ " +
			"	and answer.interview_sheet_question_cd = question.interview_sheet_question_cd " +
			"	and answer.interview_sheet_choices_cd = 0 " +
			"	and answer.delete_flg = false " +
			"	and question.question_kbn = '2' " +
			"where " +
			"	question.company_cd = /*companyCd*/ " +
			"	and question.delete_flg = false " +
			"	and question.dsp_kbn = '0' " +
			"	and ( " +
			"	case " +
			"		when question.question_kbn = '0' " +
			"			or question.question_kbn = '1' then ( " +
			"			select " +
			"				count(interview_sheet_question_cd) " +
			"			from " +
			"				interview_sheet_choices " +
			"			where " +
			"				company_cd = /*companyCd*/ " +
			"				and interview_sheet_question_cd = question.interview_sheet_question_cd) " +
			"			else 1 " +
			"		end ) > 0 "
			)
	@Arguments({ "companyCd", "kokyakuCd" })
	public Integer selectByCount(Integer companyCd, Integer kokyakuCd );

	/**
	 * 会社コードとオフィスコードから取得
	 * @param companyCd
	 * @param questionKbn
	 * @param dspKbn
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"interview_sheet_question " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"/*IF questionKbn != null*/AND question_kbn = /*questionKbn*/ /*END*/ " +
				"/*IF dspKbn != null*/AND dsp_kbn = /*dspKbn*/ /*END*/ " +
				"and delete_flg = false ")
	@Arguments({"companyCd", "questionKbn", "dspKbn"})
	public List<InterviewSheetQuestionDto> selectByCompanyCd(Integer companyCd, String questionKbn, String dspKbn);

	/**
	 * @param interviewSheetQuestionDto
	 * @return
	 */
	@NoPersistentProperty("interviewSheetQuestionCd")
	public int insert(InterviewSheetQuestionDto interviewSheetQuestionDto);

	/**
	 * @param interviewSheetQuestionDto
	 * @return
	 */
	public int update(InterviewSheetQuestionDto interviewSheetQuestionDto);

	/**
	 * 削除フラグの更新
	 * @param companyCd		会社コード
	 * @param interviewSheetQuestionCd		問診票設問コード
	 * @param deleteFlg		削除フラグ
	 * @param userId		更新ユーザ
	 * @return count
	 * @author nidhi
	 */
	@Sql(
			"UPDATE " +
				"interview_sheet_question " +
			"SET " +
				"delete_flg = /*deleteFlg*/, " +
				"upd_user = /*userId*/, " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND interview_sheet_question_cd = /*interviewSheetQuestionCd*/ "
			)
	@Arguments({ "companyCd", "interviewSheetQuestionCd", "deleteFlg", "userId"})
	public int updateDeleteFlg(Integer companyCd, Integer interviewSheetQuestionCd, boolean deleteFlg, String userId );

	/**
	 * @param interviewSheetQuestionDto
	 * @return
	 */
	public int delete(InterviewSheetQuestionDto interviewSheetQuestionDto);
	
	
	
	/**
	 * インタビューシート質問と回答
	 * @param companyCd 会社コード
	 * @param  separator 
	 * author Amit
	 */
	@Sql("select "
			+ "isq.interview_sheet_question_cd, "
			+ "isq.question_text, "
			+ "isq.question_kbn, "
			+ "string_agg(isc.interview_sheet_choices_cd::text,/*separator*/) as choiceCds, "
			+ "string_agg(isc.choices_text::text,/*separator*/) as choiceTexts "
			+ "from  "
			+ "interview_sheet_question isq  "
			+ "left join interview_sheet_choices isc on isc.interview_sheet_question_cd = isq.interview_sheet_question_cd and isc.delete_flg is false "
			+ "where /*IF companyCd != null*/ isq.company_cd = /*companyCd*/ /*END*/"
			+ "group by isq.interview_sheet_question_cd, isq.company_cd order by isq.interview_sheet_question_cd;"
			)
	@Arguments({ "companyCd", "separator"})
	public List<InterviewSheetQuestionDto> getGroupedInterviewQuestionWIthChoices(Integer companyCd, String separator );
	
	
	
	
	

}
