/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.List;

import jp.co.groony.hm.dao.ReplyAnswerDao;
import jp.co.groony.hm.dto.ReplyAnswerDto;


/**
 * フリー回答参照ウインドウ
 * @author T.Anzawa
 *
 */
public class Hmma01355IfLogic extends Hmma013Logic {

	/**
	 * アンケート返答内容TBL DAO
	 */
	public ReplyAnswerDao replyAnswerDao;

	/**
	 * 全件数取得
	 * @return
	 */
	public int selReplyAnswerFreeCnt(final Hmma01355IfPage page) {

		return this.replyAnswerDao.selFreeAnsCntByEnqqNo(page.getHansokuUserDto().getCompanyCd(), page.enqqNo4Param);
	}

	/**
	 * @param
	 * @return
	 */
	public List<ReplyAnswerDto> selReplyAnswerFreePage(final Hmma01355IfPage page){

		return this.replyAnswerDao.selFreeAnsPageByEnqqNo(page.getHansokuUserDto().getCompanyCd(),
				page.enqqNo4Param,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}


}
