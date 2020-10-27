package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.ReplyAnswerNoteDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=ReplyAnswerNoteDto.class)
public interface ReplyAnswerNoteDao {

	public ReplyAnswerNoteDto[] selectAll();

	@Arguments({ "company_cd", "enq_no", "reply_no", "enqq_no" })
	public ReplyAnswerNoteDto selectById(Integer companyCd, Integer enqNo,
			Integer replyNo, Integer enqqNo);

	public int insert(ReplyAnswerNoteDto replyAnswerNote);

	public int update(ReplyAnswerNoteDto replyAnswerNote);

	public int delete(ReplyAnswerNoteDto replyAnswerNote);

	/**
	 * 返答番号による削除
	 * @return
	 */
	@Sql(
			"delete from reply_answer_note where " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"enq_no = /*enqNo*/ " +
				"AND " +
				"reply_no = /*replyNo*/"
			)
	@Arguments( { "companyCd", "enqNo", "replyNo" })
	public int deleteByReplyNo( Integer companyCd, Integer enqNo, Integer replyNo );

}
