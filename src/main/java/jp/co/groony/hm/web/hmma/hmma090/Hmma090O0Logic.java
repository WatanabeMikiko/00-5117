/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.InterviewSheetQuestionDao;
import jp.co.groony.hm.dto.InterviewSheetQuestionDto;
import jp.co.groony.util.GrDate;

/**
 * 問診票設問 メンテナンス ロジック
 * 
 * @author Nidhi
 *
 */
public class Hmma090O0Logic extends Hmma090Logic {

	/**
	 * 問診票設問DAO
	 */
	public InterviewSheetQuestionDao interviewSheetQuestionDao;

	/**
	 * 問診票設問リストの取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<InterviewSheetQuestionDto> getInterviewSheetQuestionDtoList(Integer companyCd) {

		return interviewSheetQuestionDao.selectQuestionsByCompanyCd(companyCd);

	}

	/**
	 * 問診票設問リスト件数の取得
	 *
	 * @param companyCd
	 * @param interviewSheetQuestionCd
	 * @return
	 */
	public Integer getSelectByQuestionCount(Integer companyCd, Integer interviewSheetQuestionCd) {

		return interviewSheetQuestionDao.selectByQuestionUpdateCount(companyCd, interviewSheetQuestionCd);

	}

	/**
	 * 問診票設問の登録
	 */
	public void insInterviewSheetQuestion(final Hmma090O0Page page) {

		InterviewSheetQuestionDto interviewSheetQuestionDto = new InterviewSheetQuestionDto();

		interviewSheetQuestionDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		interviewSheetQuestionDto.setQuestionText(page.questionTextForIns);
		interviewSheetQuestionDto.setQuestionKbn(page.questionKbnForIns);
		interviewSheetQuestionDto.setRequiredFlag(page.requiredFlagForIns);
		interviewSheetQuestionDto.setDspOrder(page.dspOrderForIns);
		interviewSheetQuestionDto.setDspKbn(page.dspKbnForIns);
		interviewSheetQuestionDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		interviewSheetQuestionDto.setRegDate(GrDate.getSysTimestamp());
		interviewSheetQuestionDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		interviewSheetQuestionDto.setTimestamp(GrDate.getSysTimestamp());

		interviewSheetQuestionDao.insert(interviewSheetQuestionDto);

	}

	/**
	 * 問診票設問の更新
	 */
	public void updInterviewSheetQuestion(InterviewSheetQuestionDto interviewSheetQuestionDto, String userId) {

		interviewSheetQuestionDto.setUpdUser(userId);

		interviewSheetQuestionDao.update(interviewSheetQuestionDto);

	}

	/**
	 * 問診票設問の削除
	 */
	public void delInterviewSheetQuestion(Integer companyCd, Integer interviewSheetQuestionCd, boolean deleteFlg,
			String userId) {

		interviewSheetQuestionDao.updateDeleteFlg(companyCd, interviewSheetQuestionCd, deleteFlg, userId);

	}
}
