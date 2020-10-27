/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.EnqSimpleTotalDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * アンケート単純集計
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=EnqSimpleTotalDto.class)
public interface EnqSimpleTotalDao {

	/**
	 * 会社コード、回答項目番号による単純集計の取得
	 * @return
	 */
	@Sql(
        "SELECT " +
        "TOT.*, " +
        "AI.AITEM_TEXT " +
        "FROM " +
        "ENQ_ONEQ_ANSITEM AI, " +
        "ENQ_SIMPLE_TOTAL TOT " +
        "WHERE " +
        "AI.COMPANY_CD = TOT.COMPANY_CD " +
        "AND AI.AITEM_NO = TOT.AITEM_NO " +
        "AND AI.COMPANY_CD = /*companyCd*/ " +
        "AND TOT.ENQQ_NO = /*enqqNo*/ " +
        "ORDER BY AI.AITEM_DISP_ORDER"
		)
	@Arguments( { "companyCd", "enqqNo" })
	public List<EnqSimpleTotalDto> selectTotal(Integer companyCd, Integer enqqNo);


	/**
	 * @return
	 */
	public EnqSimpleTotalDto[] selectAll();

	/**
	 * @param dto
	 * @return
	 */
	public int insert(EnqSimpleTotalDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(EnqSimpleTotalDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(EnqSimpleTotalDto dto);

	/**
	 * アンケート番号で削除
	 */
	@Sql("DELETE FROM enq_simple_total WHERE company_cd = /*companyCd*/ and enq_no = /*enqNo*/")
	@Arguments({"companyCd","enqNo"})
	public int deleteByEnqNo(Integer companyCd, Integer enqNo);

}
