/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.dao.InterviewSheetChoicesDao;
import jp.co.groony.hm.dao.InterviewSheetQuestionDao;
import jp.co.groony.hm.dto.InterviewSheetChoicesDto;
import jp.co.groony.hm.dto.InterviewSheetQuestionDto;
import jp.co.groony.util.GrDate;

/**
 * 問診票選択肢 メンテナンス ロジック
 * 
 * @author T.Ohuchi
 *
 */
public class Hmma090O1Logic extends Hmma090Logic {

	/**
	 * 問診票設問DAO
	 */
	public InterviewSheetChoicesDao interviewSheetChoicesDao;
	
	/**
	 * 問診票選択肢DAO
	 */
	public InterviewSheetQuestionDao interviewSheetQuestionDao;

	/**
	 * 問診票選択肢リストの取得
	 *
	 * @param companyCd
	 * @param interviewSheetQuestionCd
	 * @return
	 */
	public List<InterviewSheetChoicesDto> getInterviewSheetChoiceDtoList(Integer companyCd,
			Integer interviewSheetQuestionCd) {

		return interviewSheetChoicesDao.selectChoicesByCompanyQuestion(companyCd, interviewSheetQuestionCd);

	}

	/**
	 * 問診票選択肢リスト件数の取得
	 *
	 * @param companyCd
	 * @param interviewSheetQuestionCd
	 * @return
	 */
	public Integer getSelectCount(Integer companyCd, Integer interviewSheetQuestionCd) {

		return interviewSheetChoicesDao.selectCount(companyCd, interviewSheetQuestionCd);

	}

	/**
	 * 問診票選択肢リストの取得
	 *
	 * @param companyCd
	 * @param interviewSheetQuestionCd
	 * @param dspOrder
	 * @return
	 */
	public Integer getSelectChoiceUpdateCount(Integer companyCd, Integer interviewSheetQuestionCd, Integer dspOrder) {

		return interviewSheetChoicesDao.selectByChoiceCount(companyCd, interviewSheetQuestionCd, dspOrder);

	}

	/**
	 * 問診票選択肢の登録
	 */
	public void insInterviewSheetChoices(final Hmma090O1Page page) {

		InterviewSheetChoicesDto interviewSheetChoicesDto = new InterviewSheetChoicesDto();

		interviewSheetChoicesDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		interviewSheetChoicesDto.setInterviewSheetQuestionCd(page.interviewSheetQuestionCd);
		interviewSheetChoicesDto.setChoicesText(page.choicesTextForIns);
		interviewSheetChoicesDto.setDspOrder(page.dspOrderForIns);
		interviewSheetChoicesDto.setDspKbn(page.dspKbnForIns);
		interviewSheetChoicesDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		interviewSheetChoicesDto.setRegDate(GrDate.getSysTimestamp());
		interviewSheetChoicesDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		interviewSheetChoicesDto.setTimestamp(GrDate.getSysTimestamp());

		interviewSheetChoicesDao.insert(interviewSheetChoicesDto);

	}

	/**
	 * 問診票選択肢の更新
	 */
	public void updInterviewSheetChoices(InterviewSheetChoicesDto interviewSheetChoicesDto, String userId) {

		interviewSheetChoicesDto.setUpdUser(userId);

		interviewSheetChoicesDao.update(interviewSheetChoicesDto);

	}

	/**
	 * 問診票選択肢の削除
	 */
	public void delInterviewSheetChoices(Integer companyCd, Integer interviewSheetQuestionCd, Integer interviewSheetChoicesCd, boolean deleteFlg, String userId) {

		interviewSheetChoicesDao.updateDeleteFlg(companyCd, interviewSheetQuestionCd, interviewSheetChoicesCd, deleteFlg, userId);

	}

	/**
	 * 質問画像をアップロードします。
	 * 
	 * @param upFileQuestionary
	 * @param folderPath
	 * @param filename
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	public boolean uploadQuestioneryImageFile(final UploadedFile upFileQuestionary, String folderPath, String filename)
			throws SRuntimeException, IOException {

		StringBuffer sbPath = new StringBuffer();
		sbPath.append(folderPath);
		sbPath.append(filename);

		// アップロード
		this.hmCommonLogic.uploadFile(upFileQuestionary, sbPath.toString());
		return true;
	}

	/**
	 * 問診票設問の更新
	 */
	public void updInterviewSheetQuestion(InterviewSheetQuestionDto interviewSheetQuestionDto) {

		interviewSheetQuestionDao.update(interviewSheetQuestionDto);

	}
}
