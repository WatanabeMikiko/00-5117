/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.EnqCrossTotalDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * アンケートクロス集計
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=EnqCrossTotalDto.class)
public interface EnqCrossTotalDao {

	/**
	 * 会社コード、回答項目番号、基本項目によるクロス集計の取得
	 * @return
	 */
	@Sql(
        "SELECT " +
        "TOT.*, " +
        "AI.AITEM_TEXT " +
        "FROM " +
        "ENQ_ONEQ_ANSITEM AI, " +
        "ENQ_CROSS_TOTAL TOT " +
        "WHERE " +
        "AI.COMPANY_CD = TOT.COMPANY_CD " +
        "AND AI.AITEM_NO = TOT.AITEM_NO " +
        "AND AI.COMPANY_CD = /*companyCd*/ " +
        "AND TOT.ENQQ_NO = /*enqqNo*/ " +
        "AND TOT.ENQ_BITEM_KBN = /*enqBitemKbn*/ " +
        "AND TOT.BITEM_CDVAL = /*bitemCdval*/ " +
        "ORDER BY AI.AITEM_DISP_ORDER"
		)
	@Arguments( { "companyCd", "enqqNo", "enqBitemKbn", "bitemCdval" })
	public List<EnqCrossTotalDto> selectTotal(Integer companyCd, Integer enqqNo, String enqBitemKbn, String bitemCdval);


	/**
	 * @return
	 */
	public EnqCrossTotalDto[] selectAll();

	/**
	 * @param dto
	 * @return
	 */
	public int insert(EnqCrossTotalDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(EnqCrossTotalDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(EnqCrossTotalDto dto);

	/**
	 * アンケート番号で削除
	 */
	@Sql("DELETE FROM enq_cross_total WHERE company_cd = /*companyCd*/ and enq_no = /*enqNo*/")
	@Arguments({"companyCd","enqNo"})
	public int deleteByEnqNo(Integer companyCd, Integer enqNo);

}
