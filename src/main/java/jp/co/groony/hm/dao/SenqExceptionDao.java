/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SenqExceptionDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author T.Anzawa
 *
 */
@S2Dao(bean=SenqExceptionDto.class)
public interface SenqExceptionDao {

	/**
	 * @return
	 */
	public SenqExceptionDto[] selectAll();

	/**
	 * @param dto
	 * @return
	 */
	public int insert(SenqExceptionDto dto);

	/**
	 * バッチインサート
	 * @param dto
	 * @return
	 */
	public int insertBatch(List<SenqExceptionDto> senqeExceptionDtoList);

	/**
	 * @param dto
	 * @return
	 */
	public int update(SenqExceptionDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(SenqExceptionDto dto);

	/**
	 * アンケート番号で削除
	 * @param enqNo
	 * @return
	 */
	@Sql("DELETE FROM senq_exception WHERE company_cd = /*companyCd*/ and enq_no = /*enqNo*/")
	@Arguments( { "companyCd", "enqNo"})
	public int deleteByEnqNo(Integer companyCd, Integer enqNo);

}
