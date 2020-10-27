/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ReplyEnqueteDao;
import jp.co.groony.hm.dto.ReplyEnqueteDto;


/**
 * アンケート回答一覧
 * @author T.Anzawa
 *
 */
public class Hmma01330Logic extends Hmma013Logic {

	/**
	 * アンケート返答TBLのDAO
	 */
	public ReplyEnqueteDao replyEnqueteDao;

	/**
	 * 回答一覧全件数取得
	 * @return
	 */
	public int selReplyEnqueteCnt(final Hmma01330Page page) {

		return this.replyEnqueteDao.selCntBySchKey(page.getHansokuUserDto().getCompanyCd(), page.enqNo4Param, page.schRepMail, page.schRepName);
	}

	/**
	 * 配信顧客一覧取得
	 * ※ソートはメルアド（昇順）+ 顧客名（昇順）+ 登録日付（降順）
	 * @param
	 * @return
	 */
	public List<ReplyEnqueteDto> selReplyEnquetePage(final Hmma01330Page page){

		return this.replyEnqueteDao.selPageBySchKey(page.getHansokuUserDto().getCompanyCd(),
				page.enqNo4Param,
				page.schRepMail, page.schRepName,
				HmConst.SORT_REGDATE_ASC,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}


}
