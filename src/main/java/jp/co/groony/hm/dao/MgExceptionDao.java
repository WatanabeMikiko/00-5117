/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MgExceptionDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author T.Anzawa
 *
 */
@S2Dao(bean=MgExceptionDto.class)
public interface MgExceptionDao {

	/**
	 * @return
	 */
	public List<MgExceptionDto> selectAll();

	/**
	 * メルマガ単位のデータ件数取得
	 * @return
	 */
	@Sql("SELECT count(*) FROM mg_exception WHERE company_cd=/*companyCd*/ and mg_no =/*mgNo*/")
	@Arguments( {"companyCd", "mgNo"})
	public int selCntByMgNo(Integer companyCd, Integer mgNo);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(MgExceptionDto dto);

	/**
	 * バッチインサート
	 * @param dto
	 * @return
	 */
	public int insertBatch(List<MgExceptionDto> mgExceptionDtoList);

	/**
	 * @param dto
	 * @return
	 */
	public int update(MgExceptionDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(MgExceptionDto dto);
	/**
	 * メルマガ番号で削除
	 * @param mgNo
	 * @return
	 */
	@Sql("DELETE FROM mg_exception WHERE company_cd = /*companyCd*/ and mg_no = /*mgNo*/")
	@Arguments( { "companyCd", "mgNo"})
	public int deleteByMgNo(Integer companyCd, Integer mgNo);

}
