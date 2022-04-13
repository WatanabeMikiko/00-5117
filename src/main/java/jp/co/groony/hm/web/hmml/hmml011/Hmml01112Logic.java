package jp.co.groony.hm.web.hmml.hmml011;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.InterviewSheetAnswerDao;
import jp.co.groony.hm.dao.InterviewSheetChoicesDao;
import jp.co.groony.hm.dto.InterviewSheetAnswerDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 問診票回答
 * 
 * @author Sumukha
 */
public class Hmml01112Logic extends Hmml011Logic {

	/**
	 * 問診票選択肢 DAO
	 */
	public InterviewSheetChoicesDao interviewSheetChoicesDao;
	/**
	 * 問診票回答 DAO
	 */
	public InterviewSheetAnswerDao interviewSheetAnswerDao;

	/**
	 * 問診票設問取得
	 * 
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public List<InterviewSheetAnswerDto> getQuestionsAnswers(
			List<InterviewSheetAnswerDto> interviewSheetAnswerDtoItems) {

		List<InterviewSheetAnswerDto> answers = new ArrayList<InterviewSheetAnswerDto>();

		interviewSheetAnswerDtoItems = sortAnswers(interviewSheetAnswerDtoItems);

		InterviewSheetAnswerDto interviewSheetAnswerDto = new InterviewSheetAnswerDto();
		Integer prevCompanyCd = 0, prevKokyakuCd = 0, prevInterviewSheetQuestionCd = 0, prevDspOrder = 0;
		boolean prevReqFlag = false;
		String prevQuestionText = "", prevQuestionKbn = "";
		StringBuilder ansText = new StringBuilder();

		for (int i = 0; i < interviewSheetAnswerDtoItems.size(); i++) {
			InterviewSheetAnswerDto answer = interviewSheetAnswerDtoItems.get(i);

			if (HmConst.INTERVIEW_ANS_CHOICE_MULTIPLE.equals(answer.getQuestionKbn())) {
				if (answer.getCompanyCd().equals(prevCompanyCd) && answer.getKokyakuCd().equals(prevKokyakuCd)
						&& answer.getInterviewSheetQuestionCd().equals(prevInterviewSheetQuestionCd)) {
					if (!GrStr.isBlank(ansText.toString())) {
						ansText.append(", ");
					}
					if (!GrStr.isBlank(answer.getChoicesTextFreeAnswer())) {
						ansText.append(answer.getChoicesTextFreeAnswer());
					}
				} else {

					if (HmConst.INTERVIEW_ANS_CHOICE_MULTIPLE.equals(prevQuestionKbn)) {
						interviewSheetAnswerDto = new InterviewSheetAnswerDto();

						interviewSheetAnswerDto.setCompanyCd(prevCompanyCd);
						interviewSheetAnswerDto.setKokyakuCd(prevKokyakuCd);
						interviewSheetAnswerDto.setInterviewSheetQuestionCd(prevInterviewSheetQuestionCd);
						interviewSheetAnswerDto.setQuestionText(prevQuestionText);
						interviewSheetAnswerDto.setQuestionKbn(HmConst.INTERVIEW_ANS_CHOICE_MULTIPLE);
						interviewSheetAnswerDto.setDspOrder(prevDspOrder);
						interviewSheetAnswerDto.setRequiredFlag(prevReqFlag);
						if (null != ansText && !GrStr.isBlank(ansText.toString())) {
							interviewSheetAnswerDto.setChoicesTextFreeAnswer(ansText.toString());
						}

						answers.add(interviewSheetAnswerDto);

						ansText = new StringBuilder();
					}

					if (!GrStr.isBlank(answer.getChoicesTextFreeAnswer())) {
						ansText.append(answer.getChoicesTextFreeAnswer());
					}
				}
			} else {

				if (HmConst.INTERVIEW_ANS_CHOICE_MULTIPLE.equals(prevQuestionKbn) && prevCompanyCd != 0
						&& prevKokyakuCd != 0 && prevInterviewSheetQuestionCd != 0) {
					interviewSheetAnswerDto = new InterviewSheetAnswerDto();

					interviewSheetAnswerDto.setCompanyCd(prevCompanyCd);
					interviewSheetAnswerDto.setKokyakuCd(prevKokyakuCd);
					interviewSheetAnswerDto.setInterviewSheetQuestionCd(prevInterviewSheetQuestionCd);
					interviewSheetAnswerDto.setQuestionText(prevQuestionText);
					interviewSheetAnswerDto.setQuestionKbn(HmConst.INTERVIEW_ANS_CHOICE_MULTIPLE);
					interviewSheetAnswerDto.setDspOrder(prevDspOrder);
					interviewSheetAnswerDto.setRequiredFlag(prevReqFlag);
					if (null != ansText && !GrStr.isBlank(ansText.toString())) {
						interviewSheetAnswerDto.setChoicesTextFreeAnswer(ansText.toString());
					}

					answers.add(interviewSheetAnswerDto);
					ansText = new StringBuilder();
				}

				if (!HmConst.INTERVIEW_ANS_CHOICE_MULTIPLE.equals(answer.getQuestionKbn())) {
					interviewSheetAnswerDto = new InterviewSheetAnswerDto();

					interviewSheetAnswerDto.setCompanyCd(answer.getCompanyCd());
					interviewSheetAnswerDto.setKokyakuCd(answer.getKokyakuCd());
					interviewSheetAnswerDto.setInterviewSheetQuestionCd(answer.getInterviewSheetQuestionCd());
					interviewSheetAnswerDto.setQuestionText(answer.getQuestionText());
					interviewSheetAnswerDto.setInterviewSheetChoicesCd(answer.getInterviewSheetChoicesCd());
					interviewSheetAnswerDto.setQuestionKbn(answer.getQuestionKbn());
					interviewSheetAnswerDto.setDspOrder(answer.getDspOrder());
					interviewSheetAnswerDto.setRequiredFlag(answer.isRequiredFlag());

					if (HmConst.INTERVIEW_ANS_CHOICE_SINGLE.equals(answer.getQuestionKbn())) {

						interviewSheetAnswerDto
								.setChoicesTextFreeAnswer(interviewSheetChoicesDao.getChoiceText(answer.getCompanyCd(),
										answer.getInterviewSheetQuestionCd(), answer.getInterviewSheetChoicesCd()));
					} else if (HmConst.INTERVIEW_ANS_CHOICE_FREE.equals(answer.getQuestionKbn())) {

						interviewSheetAnswerDto.setChoicesTextFreeAnswer(answer.getChoicesTextFreeAnswer());
					}

					answers.add(interviewSheetAnswerDto);
				}
			}

			// add last multiple choice answer
			if (i == (interviewSheetAnswerDtoItems.size() - 1)
					&& HmConst.INTERVIEW_ANS_CHOICE_MULTIPLE.equals(answer.getQuestionKbn())) {
				interviewSheetAnswerDto = new InterviewSheetAnswerDto();

				interviewSheetAnswerDto.setCompanyCd(answer.getCompanyCd());
				interviewSheetAnswerDto.setKokyakuCd(answer.getKokyakuCd());
				interviewSheetAnswerDto.setInterviewSheetQuestionCd(answer.getInterviewSheetQuestionCd());
				interviewSheetAnswerDto.setQuestionText(answer.getQuestionText());
				interviewSheetAnswerDto.setInterviewSheetChoicesCd(answer.getInterviewSheetChoicesCd());
				interviewSheetAnswerDto.setQuestionKbn(answer.getQuestionKbn());
				interviewSheetAnswerDto.setDspOrder(answer.getDspOrder());
				interviewSheetAnswerDto.setRequiredFlag(answer.isRequiredFlag());
				if (null != ansText && !GrStr.isBlank(ansText.toString())) {
					interviewSheetAnswerDto.setChoicesTextFreeAnswer(ansText.toString());
				}

				answers.add(interviewSheetAnswerDto);
			}

			prevCompanyCd = answer.getCompanyCd();
			prevKokyakuCd = answer.getKokyakuCd();
			prevInterviewSheetQuestionCd = answer.getInterviewSheetQuestionCd();
			prevQuestionText = answer.getQuestionText();
			prevReqFlag = answer.isRequiredFlag();
			prevQuestionKbn = answer.getQuestionKbn();
			prevDspOrder = answer.getDspOrder();
		}

		answers = sortAnswers(answers);

		return answers;
	}

	private List<InterviewSheetAnswerDto> sortAnswers(List<InterviewSheetAnswerDto> interviewSheetAnswers) {
		Collections.sort(interviewSheetAnswers, new Comparator<InterviewSheetAnswerDto>() {
			@Override
			public int compare(InterviewSheetAnswerDto lhs, InterviewSheetAnswerDto rhs) {
				int compRes1 = lhs.getDspOrder().compareTo(rhs.getDspOrder());
				if (compRes1 == 0) {
					int compRes2 = lhs.getCompanyCd().compareTo(rhs.getCompanyCd());
					if (compRes2 == 0) {
						int compRes3 = lhs.getKokyakuCd().compareTo(rhs.getKokyakuCd());
						if (compRes3 == 0) {
							return lhs.getInterviewSheetQuestionCd().compareTo(rhs.getInterviewSheetQuestionCd());
						} else {
							return compRes3;
						}
					} else {
						return compRes2;
					}
				}
				return compRes1;
			}
		});

		return interviewSheetAnswers;
	}

	/**
	 * 問診票回答リストの取得
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @param interviewSheetQuestionCd
	 * @return
	 */
	public Integer getAnswerUpdateCount(Integer companyCd, Integer kokyakuCd, Integer interviewSheetQuestionCd) {

		return interviewSheetAnswerDao.answersCountForQuestion(companyCd, kokyakuCd, interviewSheetQuestionCd);

	}

	/**
	 * 問診票選択肢の登録
	 */
	public void insInterviewSheetAnswer(InterviewSheetAnswerDto interviewSheetAnswerDto) {

		interviewSheetAnswerDto.setRegDate(GrDate.getSysTimestamp());
		interviewSheetAnswerDto.setTimestamp(GrDate.getSysTimestamp());

		interviewSheetAnswerDao.insert(interviewSheetAnswerDto);

	}

	/**
	 * 問診票選択肢の更新
	 */
	public void updInterviewSheetAnswer(InterviewSheetAnswerDto interviewSheetAnswerDto) {

		interviewSheetAnswerDao.updateAnswer(interviewSheetAnswerDto.getCompanyCd(),
				interviewSheetAnswerDto.getKokyakuCd(), interviewSheetAnswerDto.getInterviewSheetQuestionCd(),
				interviewSheetAnswerDto.getInterviewSheetChoicesCd(),
				interviewSheetAnswerDto.getChoicesTextFreeAnswer());

	}

	/**
	 * 問診票選択肢の削除
	 */
	public void updDeleteFlag(Integer companyCd, Integer kokyakuCd, Integer interviewSheetQuestionCd, boolean deleteFlg,
			String userId) {

		interviewSheetAnswerDao.updateDeleteFlg(companyCd, kokyakuCd, interviewSheetQuestionCd, deleteFlg, userId);

	}

	/**
	 * 問診票選択肢の削除
	 */
	public void delInterviewSheetAnswer(InterviewSheetAnswerDto interviewSheetAnswerDto) {

		interviewSheetAnswerDao.deleteQuestion(interviewSheetAnswerDto.getCompanyCd(),
				interviewSheetAnswerDto.getKokyakuCd(), interviewSheetAnswerDto.getInterviewSheetQuestionCd());

	}
}
