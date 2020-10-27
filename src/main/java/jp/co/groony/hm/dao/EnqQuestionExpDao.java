/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.EnqQuestionExpDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * アンケート設問TBL 拡張DTO
 * @author T.Anzawa
 *
 */
@S2Dao(bean=EnqQuestionExpDto.class)
public interface EnqQuestionExpDao {

	/**
	 * @param
	 * @return
	 */
	@Sql("SELECT *, GET_ITEM_NAME('0130000002'/* HmConst.HCD_ENQQ_QKBN*/, enqq_kbn) AS enqqKbnName FROM enq_question WHERE company_cd = /*companyCd*/ and enq_no = /*enqNo*/ ORDER BY enqq_disp_order")
	@Arguments({"companyCd", "enqNo"})
	public List<EnqQuestionExpDto> selByEnqNo(Integer companyCd, Integer enqNo);

}
