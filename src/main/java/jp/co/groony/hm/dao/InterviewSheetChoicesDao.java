/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.InterviewSheetChoicesAnswersDto;
import jp.co.groony.hm.dto.InterviewSheetChoicesDto;

/**
 * @author Nidhi
 *
 */
@S2Dao(bean=InterviewSheetChoicesDto.class)
public interface InterviewSheetChoicesDao {
	/**
	 * @param companyCd
	 * @param interviewSheetQuestionCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"  choices.company_cd " +
			", choices.interview_sheet_question_cd " +
			", choices.interview_sheet_choices_cd " +
			", choices.choices_text " +
			", choices.dsp_order " +
			", choices.dsp_kbn " +
			", choices.delete_flg " +
			", choices.reg_user " +
			", choices.reg_date " +
			", choices.upd_user " +
			", choices.upd_date " +
		"FROM " +
			"interview_sheet_choices choices " +
		"WHERE " +
			"choices.company_cd = /*companyCd*/ " +
	        "AND choices.interview_sheet_question_cd = /*interviewSheetQuestionCd*/  " +
			"AND choices.delete_flg = false " +
		"ORDER BY choices.company_cd, choices.dsp_order, choices.interview_sheet_question_cd, choices.interview_sheet_choices_cd "
			)
	@Arguments({ "companyCd", "interviewSheetQuestionCd" })
	public List<InterviewSheetChoicesDto> selectChoicesByCompanyQuestion(Integer companyCd, Integer interviewSheetQuestionCd);

	/**
	 * @param companyCd
	 * @param interviewSheetQuestionCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"    company_cd " +
			"    ,interview_sheet_question_cd " +
			"    ,interview_sheet_choices_cd " +
			"    ,interview_sheet_choices_cd AS rdo_btn_value " +
			"    ,choices_text " +
			"    ,dsp_order " +
			"FROM " +
			"    interview_sheet_choices " +
			"WHERE " +
			"    company_cd = /*companyCd*/ " +
			"    AND interview_sheet_question_cd = /*interviewSheetQuestionCd*/ " +
			"    AND delete_flg = false " +
			"    AND dsp_kbn = '0' " +
			" ORDER BY " +
			"     company_cd " +
			"     ,dsp_order " +
			"     ,interview_sheet_question_cd " +
			"     ,interview_sheet_choices_cd "
			)
	@Arguments({ "companyCd", "interviewSheetQuestionCd" })
	public List<InterviewSheetChoicesAnswersDto> selectChoicesByQuestion(Integer companyCd, Integer interviewSheetQuestionCd);

	/**
	 * @param companyCd
	 * @param interviewSheetQuestionCd
	 * @param interviewSheetChoicesCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"    choices_text " +
			"FROM " +
			"    interview_sheet_choices " +
			"WHERE " +
			"    company_cd = /*companyCd*/ " +
			"    AND interview_sheet_question_cd = /*interviewSheetQuestionCd*/ " +
			"    AND interview_sheet_choices_cd = /*interviewSheetChoicesCd*/ " +
			"    AND delete_flg = false " +
			"    AND dsp_kbn = '0' " 
			)
	@Arguments({ "companyCd", "interviewSheetQuestionCd", "interviewSheetChoicesCd" })
	public String getChoiceText(Integer companyCd, Integer interviewSheetQuestionCd, Integer interviewSheetChoicesCd);

	/**
	 * @param companyCd
	 * @param interviewSheetQuestionCd
	 * @param interviewSheetChoicesCd
	 * @return
	 */
	@Sql(
        "select count(company_cd) from interview_sheet_choices where company_cd = /*companyCd*/ " +
        "and interview_sheet_question_cd = /*interviewSheetQuestionCd*/  " +
        "and interview_sheet_choices_cd = /*interviewSheetChoicesCd*/  " +
		"and delete_flg = false "
		)
	@Arguments({ "companyCd", "interviewSheetQuestionCd", "interviewSheetChoicesCd" })
	public Integer selectByChoiceUpdateCount(Integer companyCd, Integer interviewSheetQuestionCd, Integer interviewSheetChoicesCd );

	/**
	 * @param companyCd
	 * @param interviewSheetQuestionCd
	 * @param dspOrder
	 * @return
	 */
	@Sql(
        "select count(company_cd) from interview_sheet_choices where company_cd = /*companyCd*/ " +
        "and interview_sheet_question_cd = /*interviewSheetQuestionCd*/  " +
        "and dsp_order = /*dspOrder*/  " +
		"and delete_flg = false "
		)
	@Arguments({ "companyCd", "interviewSheetQuestionCd", "dspOrder" })
	public Integer selectByChoiceCount(Integer companyCd, Integer interviewSheetQuestionCd, Integer dspOrder );

	/**
	 * @param companyCd
	 * @param interviewSheetQuestionCd
	 * @return
	 */
	@Sql(
		"select count(company_cd) from interview_sheet_choices where company_cd = /*companyCd*/ " +
		        "and interview_sheet_question_cd = /*interviewSheetQuestionCd*/  " +
				"and delete_flg = false "
			)
	@Arguments({ "companyCd", "interviewSheetQuestionCd" })
	public Integer selectCount(Integer companyCd, Integer interviewSheetQuestionCd );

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
				"interview_sheet_choices " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"/*IF questionKbn != null*/AND question_kbn = /*questionKbn*/ /*END*/ " +
				"/*IF dspKbn != null*/AND dsp_kbn = /*dspKbn*/ /*END*/ " +
				"and delete_flg = false ")
	@Arguments({"companyCd", "questionKbn", "dspKbn"})
	public List<InterviewSheetChoicesDto> selectByCompanyCd(Integer companyCd, String questionKbn, String dspKbn);

	/**
	 * @param interviewSheetChoicesDto
	 * @return
	 */
	@NoPersistentProperty("interviewSheetChoicesCd")
	public int insert(InterviewSheetChoicesDto interviewSheetChoicesDto);

	/**
	 * @param interviewSheetChoicesDto
	 * @return
	 */
	public int update(InterviewSheetChoicesDto interviewSheetChoicesDto);

	/**
	 * 削除フラグの更新
	 * @param companyCd		会社コード
	 * @param interviewSheetQuestionCd		問診票設問コード
	 * @param interviewSheetChoicesCd		問診票選択肢コード
	 * @param deleteFlg		削除フラグ
	 * @param userId		更新ユーザ
	 * @return count
	 * @author nidhi
	 */
	@Sql(
			"UPDATE " +
				"interview_sheet_choices " +
			"SET " +
				"delete_flg = /*deleteFlg*/, " +
				"upd_user = /*userId*/, " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND interview_sheet_question_cd = /*interviewSheetQuestionCd*/ " +
				"AND interview_sheet_choices_cd = /*interviewSheetChoicesCd*/ "
			)
	@Arguments({ "companyCd", "interviewSheetQuestionCd", "interviewSheetChoicesCd", "deleteFlg", "userId"})
	public int updateDeleteFlg(Integer companyCd, Integer interviewSheetQuestionCd, Integer interviewSheetChoicesCd, boolean deleteFlg, String userId );

	/**
	 * @param interviewSheetChoicesDto
	 * @return
	 */
	public int delete(InterviewSheetChoicesDto interviewSheetChoicesDto);

}
