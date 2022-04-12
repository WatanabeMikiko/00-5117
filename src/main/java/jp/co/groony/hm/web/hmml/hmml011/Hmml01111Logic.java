package jp.co.groony.hm.web.hmml.hmml011;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.InterviewSheetAnswerDao;
import jp.co.groony.hm.dao.InterviewSheetChoicesDao;
import jp.co.groony.hm.dao.InterviewSheetQuestionDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.InterviewSheetAnswerDto;
import jp.co.groony.hm.dto.InterviewSheetChoicesAnswersDto;
import jp.co.groony.hm.dto.InterviewSheetQuestionChoicesDto;
import jp.co.groony.util.GrStr;

/**
 * セルフ属性登録 顧客メールアドレス編集 ロジック
 * 
 * @author nidhi
 */
public class Hmml01111Logic extends Hmml011Logic {

	/**
	 * 顧客DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 問診票設問DAO
	 */
	public InterviewSheetQuestionDao interviewSheetQuestionDao;

	/**
	 * 問診票設問DAO
	 */
	public InterviewSheetChoicesDao interviewSheetChoicesDao;

	/**
	 * 問診票設問DAO
	 */
	public InterviewSheetAnswerDao interviewSheetAnswerDao;

	/**
	 * 問診票設問取得
	 * 
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public List<InterviewSheetChoicesAnswersDto> getChoicesByQuestion(Integer companyCd,
			Integer interviewSheetQuestionCd) {

		// Choices
		List<InterviewSheetChoicesAnswersDto> choices = this.interviewSheetChoicesDao.selectChoicesByQuestion(companyCd,
				interviewSheetQuestionCd);

		return choices;
	}

	/**
	 * 問診票設問取得
	 * 
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public int getQuestionsCount(Integer companyCd, Integer kokyakuCd) {

		int qCnt = this.interviewSheetQuestionDao.selectByCount(companyCd, kokyakuCd);

		return qCnt;
	}

	/**
	 * 問診票設問取得
	 * 
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public List<InterviewSheetQuestionChoicesDto> getQuestions(Integer companyCd, Integer kokyakuCd,
			Hmml01111Page page) {

		List<InterviewSheetQuestionChoicesDto> questionAnswerDtoList = this.interviewSheetQuestionDao
				.selectKokyakuQuestions(companyCd, (page.dispCntFrom - 1), (page.dispCntTo - page.dispCntFrom + 1));
		List<InterviewSheetAnswerDto> answers = new ArrayList<InterviewSheetAnswerDto>();
		if (page.interviewSheetAnswerDtoItems.size() <= 0) {

			page.interviewSheetAnswerDtoItems = this.interviewSheetAnswerDao.selectAnswersForUser(companyCd, kokyakuCd);
		}
		answers = page.interviewSheetAnswerDtoItems;
		List<InterviewSheetQuestionChoicesDto> questions = new ArrayList<InterviewSheetQuestionChoicesDto>();
		InterviewSheetChoicesAnswersDto choiceAns = new InterviewSheetChoicesAnswersDto();
		for (InterviewSheetQuestionChoicesDto questionAnswerDto : questionAnswerDtoList) {
			// Choices
			List<InterviewSheetChoicesAnswersDto> choices = this.interviewSheetChoicesDao.selectChoicesByQuestion(
					questionAnswerDto.getCompanyCd(), questionAnswerDto.getInterviewSheetQuestionCd());

			// Answers
			for (InterviewSheetAnswerDto answer : answers) {

				if (answer.getCompanyCd().equals(questionAnswerDto.getCompanyCd())
						&& answer.getKokyakuCd().equals(kokyakuCd) && answer.getInterviewSheetQuestionCd()
								.equals(questionAnswerDto.getInterviewSheetQuestionCd())) {
					if (HmConst.INTERVIEW_ANS_CHOICE_FREE.equals(questionAnswerDto.getQuestionKbn())
							&& !GrStr.isBlank(answer.getChoicesTextFreeAnswer())) {

						questionAnswerDto.setChoicesTextFreeAnswer(answer.getChoicesTextFreeAnswer());

					} else {
						for (int i = 0; i < choices.size(); i++) {
							if (answer.getCompanyCd().equals(choices.get(i).getCompanyCd())
									&& answer.getKokyakuCd().equals(kokyakuCd)
									&& answer.getInterviewSheetQuestionCd()
											.equals(choices.get(i).getInterviewSheetQuestionCd())
									&& choices.get(i).getInterviewSheetChoicesCd()
											.equals(answer.getInterviewSheetChoicesCd())) {

								choiceAns = new InterviewSheetChoicesAnswersDto();

								choiceAns.setCompanyCd(choices.get(i).getCompanyCd());
								choiceAns.setKokyakuCd(choices.get(i).getKokyakuCd());
								choiceAns.setInterviewSheetQuestionCd(choices.get(i).getInterviewSheetQuestionCd());
								choiceAns.setInterviewSheetChoicesCd(choices.get(i).getInterviewSheetChoicesCd());
								choiceAns.setRdoBtnValue(choices.get(i).getRdoBtnValue());
								choiceAns.setChoicesText(choices.get(i).getChoicesText());
								choiceAns.setChoice(answer.getInterviewSheetChoicesCd());
								choiceAns.setAnswerMultiChoiceChecked(true);

								choices.set(i, choiceAns);
							}
						}

						if (HmConst.INTERVIEW_ANS_CHOICE_SINGLE.equals(questionAnswerDto.getQuestionKbn())) {
							break;
						} else if (HmConst.INTERVIEW_ANS_CHOICE_FREE.equals(questionAnswerDto.getQuestionKbn())) {
							String text = "";
							if (!GrStr.isBlank(questionAnswerDto.getChoicesTextFreeAnswer())) {
								text = text + questionAnswerDto.getChoicesTextFreeAnswer();
							}

							if (!GrStr.isBlank(text)) {
								text = text + ", ";
							}

							if (!GrStr.isBlank(choiceAns.getChoicesText())) {
								text = text + choiceAns.getChoicesText();
							}

							questionAnswerDto.setChoicesTextFreeAnswer(text);
						}
					}
				}
			}

			if (HmConst.INTERVIEW_ANS_CHOICE_SINGLE.equals(questionAnswerDto.getQuestionKbn())) {
				questionAnswerDto.setQuestionKbnSingleFlag(true);
			} else if (HmConst.INTERVIEW_ANS_CHOICE_MULTIPLE.equals(questionAnswerDto.getQuestionKbn())) {
				questionAnswerDto.setQuestionKbnMultipleFlag(true);
			} else if (HmConst.INTERVIEW_ANS_CHOICE_FREE.equals(questionAnswerDto.getQuestionKbn())) {
				questionAnswerDto.setQuestionKbnFreeFlag(true);
			}

			questionAnswerDto.setChoiceItems(choices);

			questions.add(questionAnswerDto);
		}

		return questions;
	}
}