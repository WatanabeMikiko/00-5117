/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PopDataPartsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author kakuta
 *
 */
@S2Dao(bean=PopDataPartsDto.class)
public interface PopDataPartsDao {

	/**
	 * @return
	 */
	public PopDataPartsDto[] selectAll();

	/**
	 * @param pcNo
	 * @param pdNo
	 * @param pdtNo
	 * @param pptNo
	 * @return
	 */
	@Arguments( { "pc_no", "pd_no", "pdt_no", "ppt_no" })
	public PopDataPartsDto selectById(Integer pcNo, Integer pdNo, Integer pdtNo, Integer pptNo);

	/**
	 * @param pcNo
	 * @param pdNo
	 * @param pdtNo
	 * @return
	 */
	@Arguments({ "pc_no", "pd_no", "pdt_no" })
	public List<PopDataPartsDto> selectByPdtNo(Integer pcNo, Integer pdNo, Integer pdtNo);

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("pptNo")
	public int insert(PopDataPartsDto dto);

	/**
	 * @param dto
	 * @return
	 */
	@Arguments( { "pcNo", "pdNo", "pdtNo", "pptNo" })
	public int update(PopDataPartsDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(PopDataPartsDto dto);

	/**
	 * カテゴリ番号、デザイン番号、データ番号を条件に削除
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"pop_data_parts " +
			"WHERE " +
				"pc_no = /*pcNo*/ " +
			"AND " +
				"pd_no = /*pdNo*/ " +
			"AND " +
				"pdt_no = /*pdtNo*/ "
			)
	@Arguments({ "pcNo", "pdNo", "pdtNo" })
	public int deleteById( Integer pcNo, Integer pdNo, Integer pdtNo );

	/**
	 * カテゴリ番号、デザイン番号、データ番号、パーツ番号を条件に削除
	 * 排他なし
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"pop_data_parts " +
			"WHERE " +
				"pc_no = /*pcNo*/ " +
			"AND " +
				"pd_no = /*pdNo*/ " +
			"AND " +
				"pdt_no = /*pdtNo*/ " +
			"AND " +
				"ppt_no = /*pptNo*/ "
			)
	@Arguments({ "pcNo", "pdNo", "pdtNo", "pptNo" })
	public int deleteBypptNo( Integer pcNo, Integer pdNo, Integer pdtNo , Integer pptNo );

	/**
	 * パーツ番号シーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('pop_data_parts_ppt_no_seq') AS SEQ")
	public Integer getCurrvalPptNoSeq();
}
