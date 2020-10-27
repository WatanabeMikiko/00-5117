/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PopDataDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author kakuta
 *
 */
@S2Dao(bean=PopDataDto.class)
public interface PopDataDao {

	/**
	 * @return
	 */
	public PopDataDto[] selectAll();

	/**
	 * @param pcNo
	 * @param pdNo
	 * @param pdtNo
	 * @return
	 */
	@Arguments( { "pc_no", "pd_no", "pdt_no" })
	public PopDataDto selectById(Integer pcNo, Integer pdNo, Integer pdtNo);

	/**
	 * @param pcNo
	 * @param pdNo
	 * @param pdtNo
	 * @return
	 */
	@Sql(
			"SELECT " +
	    		"COUNT(1) " +
			"FROM " +
				"pop_data " +
			"WHERE " +
				"pc_no = /*pc_no*/ " +
			"AND " +
				"pd_no = /*pd_no*/ " +
			"AND " +
				"pdt_no = /*pdt_no*/ "
			)
	@Arguments( { "pc_no", "pd_no", "pdt_no" })
	public Integer selectCntById(Integer pcNo, Integer pdNo, Integer pdtNo);

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("pdtNo")
	public int insert(PopDataDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(PopDataDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(PopDataDto dto);

	/**
	 * カテゴリNoにより検索
	 * @param pcNo
	 * @param hmDataUrl
	 * @return
	 */
	@Sql(
		"SELECT " +
    		"*, " +
    		"/*hmDataUrl*/ || '" + HmConst.COMPANY_FOLDER_NAME + "/' || /*companyCd*/ || '/" + HmConst.POP_IMG_FOLDER_NAME + "/' || pdt_no || '/" + HmConst.POP_THUMBNAIL_FILE_NAME + "' AS IMAGE_URL " +
		"FROM " +
			"pop_data " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
		"AND " +
			"pc_no = /*pcNo*/ " +
		"ORDER BY " +
			"pc_no, pd_no, pdt_no" +
		" OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10"
		)
	@Arguments({ "pcNo", "hmDataUrl", "companyCd", "dispCntFrom", "dispCnt" })
	public List<PopDataDto> selectByCategoryNo(Integer pcNo, String hmDataUrl, String companyCd, int dispCntFrom, int dispCnt);


	@Sql(
		"SELECT " +
			"count(*) " +
		"FROM " +
			"pop_data " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
		"AND " +
			"pc_no = /*pcNo*/ "
		)
	@Arguments({ "pcNo", "companyCd" })
	public Integer getSelectedCategoryNoCount(Integer pcNo, String companyCd);


	/**
	 * データ番号シーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('pop_data_pdt_no_seq') AS SEQ")
	public Integer getCurrvalPdtNoSeq();
}
