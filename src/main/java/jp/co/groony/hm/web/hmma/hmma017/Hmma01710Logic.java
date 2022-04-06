/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import jp.co.groony.hm.dao.InterviewSheetAnswerDao;
import jp.co.groony.hm.dto.DisKojinKokyakuItemDto;
import jp.co.groony.hm.dto.InterviewSheetAnswerDto;

/**
 * インタビューシート回答
 * 
 * @author Sumukha
 *
 */
public class Hmma01710Logic extends Hmma017Logic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * インタビューシート回答 DAO
	 */
	public InterviewSheetAnswerDao interviewSheetAnswerDao;

	/**
	 * 全項目表示設定
	 * 
	 * @param page
	 */
	public DisKojinKokyakuItemDto itemAllTrue(final Hmma01710Page page) {

		DisKojinKokyakuItemDto itemDto = new DisKojinKokyakuItemDto();
		itemDto.setDkoRegDate(true);
		itemDto.setDkoName(true);
		itemDto.setDkoFurigana(true);
		itemDto.setDkoSex(true);
		itemDto.setDkoBType(true);
		itemDto.setDkoBirthday(true);
		itemDto.setDkoKaiinNo(true);
		return itemDto;

	}

	/**
	 * インタビューシート回答プ全件数取得
	 * 
	 * @return
	 */
	public int selectInterviewSheetAnswerCnt(final Integer companyCd, final Integer kokyakuCd) {

		return this.interviewSheetAnswerDao.countByCompanyKokyaku(companyCd, kokyakuCd);
	}

	/**
	 * インタビューシート回答覧取得
	 * 
	 * @param
	 * @return
	 */
	public List<InterviewSheetAnswerDto> selectInterviewSheetAnswer(final Hmma01710Page page, final Integer companyCd,
			final Integer kokyakuCd) {

		int cntFrom = (page.dispCntTo - page.dispCntFrom + 1);

		return this.interviewSheetAnswerDao.selectInterviewSheetAnswerByCompanyCd(companyCd, kokyakuCd,
				page.sortType01710, page.dispCntFrom - 1, cntFrom);
	}
}
