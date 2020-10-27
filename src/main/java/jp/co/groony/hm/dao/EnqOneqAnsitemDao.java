/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.EnqOneqAnsitemDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 *
 * @author T.Anzawa
 *
 */
@S2Dao(bean=EnqOneqAnsitemDto.class)
public interface EnqOneqAnsitemDao {

	/**
	 * @return
	 */
	public List<EnqOneqAnsitemDto> selectAll();

	/**
	 * @return
	 */
	@Sql("SELECT * FROM enq_oneq_ansitem WHERE company_cd = /*companyCd*/ and enqq_no = /*enqqNo*/ ORDER BY aitem_disp_order")
	@Arguments({"companyCd","enqqNo"})
	public List<EnqOneqAnsitemDto> selByEnqqNo(Integer companyCd, Integer enqqNo);

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("aitemNo")
	public int insert(EnqOneqAnsitemDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(EnqOneqAnsitemDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(EnqOneqAnsitemDto dto);

}
