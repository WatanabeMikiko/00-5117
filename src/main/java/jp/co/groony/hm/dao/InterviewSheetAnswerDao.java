package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.InterviewSheetAnswerDto;
import jp.co.groony.hm.dto.KokyakuDto;

/**
 * 問診票回答 DAO
 * 
 * @author Sumukha
 *
 */
@S2Dao(bean = InterviewSheetAnswerDto.class)
public interface InterviewSheetAnswerDao {

	/**
	 * 全件検索
	 * 
	 * @return
	 */
	public List<InterviewSheetAnswerDto> selectAll();

	/**
	 * 会社コードによる件数検索
	 * 
	 * @param companyCd
	 * @return
	 * @author Sumukha
	 */
	@Sql("SELECT " + "count(1) " + "FROM " + "interview_sheet_answer " + "WHERE " + "company_cd = /*companyCd*/ ")
	@Arguments({ "companyCd" })
	public int selectInterviewSheetAnswerCntByCompanyCd(Integer companyCd);

	/**
	 * 会社コードによる件数検索
	 * 
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 * @author Nidhi
	 */
	@Sql(
			" SELECT " +
			"   Count(1) AS cnt " +
			" FROM " +
			"   ( " +
			"     SELECT " +
			"       Count(1) AS cnt " +
			"     FROM " +
			"       ( " +
			"         SELECT " +
			"           isa.company_cd, " +
			"           isa.kokyaku_cd, " +
			"           isa.interview_sheet_question_cd, " +
			"           isq.dsp_order AS interview_sheet_question_dsp_order, " +
			"           isq.question_kbn, " +
			"           isq.question_text, " +
			"           isc.choices_text " +
			"         FROM " +
			"           interview_sheet_answer isa " +
			"           LEFT JOIN interview_sheet_question isq ON isq.company_cd = isa.company_cd " +
			"           AND isq.interview_sheet_question_cd = isa.interview_sheet_question_cd " +
			"           LEFT JOIN interview_sheet_choices isc ON isc.company_cd = isa.company_cd " +
			"           AND isc.interview_sheet_question_cd = isa.interview_sheet_question_cd " +
			"           AND isc.interview_sheet_choices_cd = isa.interview_sheet_choices_cd " +
			"         WHERE " +
			"           isa.company_cd = /*companyCd*/ " +
			"           AND isa.kokyaku_cd = /*kokyakuCd*/ " +
			"           AND isa.delete_flg = false " +
			"       ) a " +
			"     GROUP BY " +
			"       company_cd, " +
			"       kokyaku_cd, " +
			"       interview_sheet_question_cd, " +
			"       question_text, " +
			"       interview_sheet_question_dsp_order, " +
			"       question_kbn " +
			"   ) b " 

			)
	@Arguments({ "companyCd","kokyakuCd" })
	public int countByCompanyKokyaku(Integer companyCd, Integer kokyakuCd);

	/**
	 * 会社コードによる検索
	 * 
	 * @param companyCd
	 * @return
	 * @author Nidhi
	 */
	@Sql(
			"SELECT company_cd " +
			"	,kokyaku_cd " +
			"	,interview_sheet_question_cd " +
			"	,question_text " +
			"	,interview_sheet_question_dsp_order " +
			"	,CASE " +
			"		WHEN question_kbn = '0' " +
			"			AND COUNT(interview_sheet_choices_cd) > 1 " +
			"			THEN ( " +
			"					SELECT choices_text " +
			"					FROM interview_sheet_choices " +
			"					WHERE interview_sheet_choices_cd = MIN(a.interview_sheet_choices_cd) " +
			"					) " +
			"		WHEN question_kbn = '0' " +
			"			AND ( " +
			"				MIN(interview_sheet_choices_cd) IS NULL " +
			"				OR MIN(interview_sheet_choices_cd) = 0 " +
			"				) " +
			"			THEN array_to_string(array_agg(choices_text_free_answer), ' ') " +
			"		WHEN question_kbn = '0' " +
			"			THEN array_to_string(array_agg(choices_text), ' ') " +
			"		WHEN question_kbn = '1' " +
			"			AND ( " +
			"				MIN(interview_sheet_choices_cd) IS NULL " +
			"				OR MIN(interview_sheet_choices_cd) = 0 " +
			"				) " +
			"			THEN array_to_string(array_agg(choices_text_free_answer), ' ') " +
			"		WHEN question_kbn = '1' " +
			"			THEN array_to_string(array_agg(choices_text), ', ') " +
			"		WHEN question_kbn = '2' " +
			"			AND MIN(choices_text_free_answer) IS NULL " +
			"			AND COUNT(interview_sheet_choices_cd) > 1 " +
			"			THEN array_to_string(array_agg(choices_text), ', ') " +
			"		WHEN question_kbn = '2' " +
			"			AND MIN(choices_text_free_answer) IS NULL " +
			"			AND ( " +
			"				MIN(interview_sheet_choices_cd) IS NOT NULL " +
			"				OR MIN(interview_sheet_choices_cd) != 0 " +
			"				) " +
			"			THEN array_to_string(array_agg(choices_text), ' ') " +
			"		WHEN question_kbn = '2' " +
			"			THEN array_to_string(array_agg(choices_text_free_answer), ' ') " +
			"		ELSE array_to_string(array_agg(choices_text), ' ') " +
			"		END AS choices_text_free_answer " +
			"FROM ( " +
			"	SELECT isa.company_cd " +
			"		,isa.kokyaku_cd " +
			"		,isa.interview_sheet_question_cd " +
			"		,isa.interview_sheet_choices_cd " +
			"		,isa.choices_text_free_answer " +
			"		,isq.dsp_order AS interview_sheet_question_dsp_order " +
			"		,isq.question_kbn " +
			"		,isq.question_text " +
			"		,isc.dsp_order AS interview_sheet_choices_dsp_order " +
			"		,isc.choices_text " +
			"	FROM interview_sheet_answer isa " +
			"	LEFT JOIN interview_sheet_question isq ON isq.company_cd = isa.company_cd " +
			"		AND isq.interview_sheet_question_cd = isa.interview_sheet_question_cd " +
			"	LEFT JOIN interview_sheet_choices isc ON isc.company_cd = isa.company_cd " +
			"		AND isc.interview_sheet_question_cd = isa.interview_sheet_question_cd " +
			"		AND isc.interview_sheet_choices_cd = isa.interview_sheet_choices_cd " +
			"	WHERE isa.company_cd = /*companyCd*/ " +
			"		AND isa.kokyaku_cd = /*kokyakuCd*/ " +
			"		AND isa.delete_flg = FALSE " +
			"	ORDER BY isa.company_cd " +
			"		, isa.kokyaku_cd " +
			"		, isa.interview_sheet_question_cd " +
			"		, isc.dsp_order " +
			"	) a " +
			"GROUP BY company_cd " +
			"	,kokyaku_cd " +
			"	,interview_sheet_question_cd " +
			"	,question_text " +
			"	,interview_sheet_question_dsp_order " +
			"	,question_kbn " +
			"ORDER BY company_cd " +
			"	,kokyaku_cd " +
			"	,interview_sheet_question_dsp_order " +
			"/*IF dispCntFrom > -1 && dispCnt > -1*/OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/10/*END*/ "
			)
	@Arguments({ "companyCd", "kokyakuCd", "dispCntFrom", "dispCnt" })
	public List<InterviewSheetAnswerDto> selectInterviewSheetAnswerByCompanyCd(Integer companyCd, Integer kokyakuCd, int dispCntFrom, int dispCnt);

	/**
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
		"SELECT " +
			"  answer.company_cd " +
			", answer.kokyaku_cd " +
			", answer.interview_sheet_question_cd " +
			", answer.interview_sheet_choices_cd " +
			", answer.choices_text_free_answer " +
			", question.dsp_order " +
		"FROM " +
			"interview_sheet_answer answer " +
		"LEFT JOIN interview_sheet_question question ON question.company_cd = answer.company_cd " +
			"AND question.interview_sheet_question_cd = answer.interview_sheet_question_cd " +
		"WHERE " +
			"answer.company_cd = /*companyCd*/ " +
	        "AND answer.kokyaku_cd = /*kokyakuCd*/  " +
			"AND answer.delete_flg = false " +
			"AND question.delete_flg = false " +
			"AND question.dsp_kbn = '0' " +
			"AND ( " +
			"	CASE " +
			"		WHEN question.question_kbn = '0' " +
			"			or question.question_kbn = '1' THEN ( " +
			"			SELECT " +
			"				COUNT(interview_sheet_question_cd) " +
			"			FROM " +
			"				interview_sheet_choices " +
			"			WHERE company_cd = answer.company_cd " +
			"			AND interview_sheet_question_cd = answer.interview_sheet_question_cd) " +
			"		ELSE 1 " +
			"	END ) > 0 " +
		"ORDER BY question.dsp_order, answer.company_cd, answer.kokyaku_cd, answer.interview_sheet_question_cd"
			)
	@Arguments({ "companyCd", "kokyakuCd" })
	public List<InterviewSheetAnswerDto> selectAnswersForUser(Integer companyCd, Integer kokyakuCd);

	/**
	 * 会社コードによる件数検索
	 * 
	 * @param companyCd
	 * @param kokyakuCd
	 * @param interviewSheetQuestionCd
	 * @return
	 */
	@Sql(
			" SELECT count(1) " +
			" FROM interview_sheet_answer " +
			" WHERE company_cd = /*companyCd*/ " +
			" 	AND kokyaku_cd = /*kokyakuCd*/ " +
			" 	AND interview_sheet_question_cd = /*interviewSheetQuestionCd*/ " 
			)
	@Arguments({ "companyCd", "kokyakuCd", "interviewSheetQuestionCd" })
	public int answersCountForQuestion(Integer companyCd, Integer kokyakuCd, Integer interviewSheetQuestionCd);

	/**
	 * 登録
	 * 
	 * @param dto
	 * @return
	 */
	public int insert(InterviewSheetAnswerDto dto);

	/**
	 * 更新
	 * 
	 * @param dto
	 * @return
	 */
	public int update(InterviewSheetAnswerDto dto);

	/**
	 * 削除フラグの更新
	 * @param companyCd		会社コード
	 * @param kokyakuCd		顧客コード
	 * @param interviewSheetQuestionCd		問診票設問コード
	 * @param interviewSheetChoicesCd		問診票選択肢コード(問診票選択肢コード:0は自由回答)
	 * @param choicesTextFreeAnswer		自由回答
	 * @return count
	 * @author nidhi
	 */
	@Sql(
			"UPDATE " +
				"interview_sheet_answer " +
			"SET " +
				"interview_sheet_choices_cd = /*interviewSheetChoicesCd*/, " +
				"choices_text_free_answer = /*choicesTextFreeAnswer*/, " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ " +
				"AND interview_sheet_question_cd = /*interviewSheetQuestionCd*/ "
			)
	@Arguments({ "companyCd", "kokyakuCd", "interviewSheetQuestionCd", "interviewSheetChoicesCd", "choicesTextFreeAnswer"})
	public int updateAnswer(Integer companyCd, Integer kokyakuCd, Integer interviewSheetQuestionCd, Integer interviewSheetChoicesCd, String choicesTextFreeAnswer );

	/**
	 * 削除フラグの更新
	 * @param companyCd		会社コード
	 * @param kokyakuCd		顧客コード
	 * @param interviewSheetQuestionCd		問診票設問コード
	 * @param deleteFlg		削除フラグ
	 * @param userId		更新ユーザ
	 * @return count
	 * @author nidhi
	 */
	@Sql(
			"UPDATE " +
				"interview_sheet_answer " +
			"SET " +
				"delete_flg = /*deleteFlg*/, " +
				"upd_user = /*userId*/, " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ " +
				"AND interview_sheet_question_cd = /*interviewSheetQuestionCd*/ "
			)
	@Arguments({ "companyCd", "kokyakuCd", "interviewSheetQuestionCd", "deleteFlg", "userId"})
	public int updateDeleteFlg(Integer companyCd, Integer kokyakuCd, Integer interviewSheetQuestionCd, boolean deleteFlg, String userId );

	/**
	 * 削除
	 * 
	 * @param dto
	 * @return
	 */
	public int delete(InterviewSheetAnswerDto dto);

	/**
	 * 削除
	 * @param companyCd		会社コード
	 * @param kokyakuCd		顧客コード
	 * @param interviewSheetQuestionCd		問診票設問コード
	 * @return count
	 * @author nidhi
	 */
	@Sql(
			"DELETE FROM " +
				"interview_sheet_answer " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ " +
				"AND interview_sheet_question_cd = /*interviewSheetQuestionCd*/ "
			)
	@Arguments({ "companyCd", "kokyakuCd", "interviewSheetQuestionCd" })
	public int deleteQuestion(Integer companyCd, Integer kokyakuCd, Integer interviewSheetQuestionCd );
	
	
	/**
	 * 
	 * @param companyCd
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	@Sql( 	"select count(*) from (select isa.kokyaku_cd "
			+ "from interview_sheet_answer isa "
			+ "where isa.company_cd = /*companyCd*/38 "
			+ "and isa.delete_flg = false "
			+ "group by isa.kokyaku_cd "
			+ "having MAX(DATE_TRUNC('day', isa.upd_date)) between /*fromDate*/ AND /*toDate*/) as a "
		)
	@Arguments({"companyCd", "fromDate", "toDate"})
	public int getAllKokyakuInterviewAnswerSheetCount(Integer companyCd, String fromDate, String toDate);
	
	

}
