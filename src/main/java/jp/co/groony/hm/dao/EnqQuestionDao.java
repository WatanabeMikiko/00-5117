/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.EnqQuestionDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * アンケート設問TBL DTO
 * @author T.Anzawa
 *
 */
@S2Dao(bean=EnqQuestionDto.class)
public interface EnqQuestionDao {

	/**
	 * @return
	 */
	public List<EnqQuestionDto> selectAll();

	/**
	 * @param enqqNo
	 * @return
	 */
	@Sql("SELECT * FROM enq_question WHERE company_cd = /*companyCd*/ and enqq_no = /*enqqNo*/")
	@Arguments({"companyCd", "enqqNo"})
	public EnqQuestionDto selectById(Integer companyCd, Integer enqqNo);

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("enqqNo")
	public int insert(EnqQuestionDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(EnqQuestionDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(EnqQuestionDto dto);

	/**
	 * アンケート番号で削除
	 * @return
	 */
	@Sql("DELETE FROM enq_question WHERE company_cd = /*companyCd*/ and enq_no = /*enqNo*/")
	@Arguments( {"companyCd", "enqNo"})
	public int deleteByEnqNo(Integer companyCd, Integer enqNo);

	/**
	 * アンケート設問番号シーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('enq_question_enqq_no_seq') AS SEQ")
	public Integer getCurrvalEnqqNoSeq();

	/**
	 * @param enqqNo
	 * @return
	 */
	@Sql(
			"select " +
            "eq.*, " +
            "ran.ran_note " +
            "from " +
            "enq_question eq left outer join reply_answer_note ran on " +
            "(eq.company_cd = ran.company_cd and eq.enq_no = ran.enq_no and eq.enqq_no = ran.enqq_no and ran.reply_no = /*replyNo*/) " +
            "where eq.company_cd = /*companyCd*/ " +
            "and eq.enq_no = /*enqNo*/"
			)
	@Arguments({"companyCd","enqNo", "replyNo"})
	public List<EnqQuestionDto> selectWithRepNoteByEnqNoReplyNo(Integer companyCd, Integer enqNo, Integer replyNo);
}
