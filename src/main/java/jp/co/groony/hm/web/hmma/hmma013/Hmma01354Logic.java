/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.List;

import jp.co.groony.hm.dao.ReplyAnswerNoteDao;
import jp.co.groony.hm.dao.ReplyEnqueteDao;
import jp.co.groony.hm.dto.EnqQuestionDto;
import jp.co.groony.hm.dto.ReplyAnswerNoteDto;
import jp.co.groony.util.GrDate;


/**
 * アンケート返答
 * @author ikemoto
 *
 */
public class Hmma01354Logic extends Hmma013Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 質問ごと備考DAO
	 */
	public ReplyAnswerNoteDao replyAnswerNoteDao;

	/**
	 * アンケート返答DAO
	 */
	public ReplyEnqueteDao replyEnqueteDao;



/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 備考更新
	 * @return
	 */
	public void doUpdateNote( final Integer companyCd, final Integer enqNo, final Integer replyNo,
			final List<EnqQuestionDto> enqqItems, final String repNote, final String userId) {

		//質問ごとの備考
		this.replyAnswerNoteDao.deleteByReplyNo(companyCd, enqNo, replyNo);

		ReplyAnswerNoteDto replyAnswerNoteDto;
		for( EnqQuestionDto enqQuestionDto : enqqItems ) {

			replyAnswerNoteDto = new ReplyAnswerNoteDto();
			replyAnswerNoteDto.setCompanyCd(companyCd);
			replyAnswerNoteDto.setEnqNo(enqNo);
			replyAnswerNoteDto.setEnqqNo(enqQuestionDto.getEnqqNo());
			replyAnswerNoteDto.setRanNote(enqQuestionDto.getRanNote());
			replyAnswerNoteDto.setReplyNo(replyNo);
			replyAnswerNoteDto.setRegUser(userId);
			replyAnswerNoteDto.setRegDate(GrDate.getSysTimestamp());
			replyAnswerNoteDto.setUpdUser(userId);
			replyAnswerNoteDto.setUpdDate(GrDate.getSysTimestamp());
			this.replyAnswerNoteDao.insert(replyAnswerNoteDto);
		}

		replyAnswerNoteDto = null;

		//回答者への備考更新
		replyEnqueteDao.updateRepNote(companyCd, replyNo, repNote);
	}

}
