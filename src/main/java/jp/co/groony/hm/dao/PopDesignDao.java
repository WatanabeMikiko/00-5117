/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PopDesignDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=PopDesignDto.class)
public interface PopDesignDao {

	/**
	 * @return
	 */
	public PopDesignDto[] selectAll();

	/**
	 * @param pcNo
	 * @param pdNo
	 * @return
	 */
	@Arguments( { "pc_no", "pd_no" })
	public PopDesignDto selectById(Integer pcNo, Integer pdNo);

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("pdNo")
	public int insert(PopDesignDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(PopDesignDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(PopDesignDto dto);

	/**
	 * カテゴリNoにより検索
	 * @param pcNo
	 * @param hmDataUrl
	 * @return
	 */
	@Sql(
		"SELECT " +
    		"*, " +
    		"/*hmRootUrl*/ || '" + HmConst.POP_IMG_FOLDER_NAME + "' || '/' || PC_NO  || '/' || PD_IMAGE AS IMAGE_URL " +
		"FROM " +
			"POP_DESIGN " +
		"WHERE " +
			"PC_NO = /*pcNo*/" +
		" ORDER BY PD_DISP_ORDER" +
		" OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10"
		)
	@Arguments( { "pcNo", "hmRootUrl", "dispCntFrom", "dispCnt"})
	public List<PopDesignDto> selectByCategoryNo(Integer pcNo, String hmRootUrl, int dispCntFrom, int dispCnt);

	/**
	 * デザインNoにより検索
	 * @param pcNo
	 * @param pdNo
	 * @param hmDataUrl
	 * @return
	 */
	@Sql(
		"SELECT " +
    		"DES.*, " +
    		"CAT.PC_NAME, " +
    		"/*hmRootUrl*/ || DES.PC_NO  || '/' || PD_IMAGE AS IMAGE_URL " +
		"FROM " +
			"POP_CATEGORY CAT, POP_DESIGN DES " +
		"WHERE " +
			"CAT.PC_NO = DES.PC_NO " +
			"AND DES.PC_NO = /*pcNo*/ " +
			"AND DES.PD_NO = /*pdNo*/ "
		)
	@Arguments( { "pcNo", "pdNo", "hmRootUrl"})
	public PopDesignDto selectByDesignNo(Integer pcNo, Integer pdNo, String hmRootUrl);


	@Sql(
		"SELECT " +
			"count(*) " +
		"FROM " +
			"POP_DESIGN " +
		"WHERE PC_NO IS NOT NULL " +
			"/*IF pcNo!=null*/" +
			"AND PC_NO = /*pcNo*/ " +
			"/*END*/ "
		)
	@Arguments( { "pcNo"})
	public Integer selectedCategoryCount(Integer pcNo);

	/**
	 * 名前による検索
	 * @param TaName
	 * @return
	 */
	@Arguments("pd_name")
	public List<PopDesignDto> selectByName(String pdName);

	/**
	 * ページデータ検索
	 * @return
	 */
	@Sql(
		"SELECT "+
			"cat.pc_name, " +
			"des.* "+
		" FROM " +
			"pop_category cat, pop_design des " +
		"where cat.pc_no = des.pc_no " +
		"/*IF pcNo!=null*/ " +
		"and des.pc_no = /*pcNo*/ " +
		"/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_DTP_CA_NAME_ASC*/ ORDER BY cat.pc_name ASC, des.pc_no, des.pd_disp_order, des.pd_no/*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_DTP_CA_NAME_DESC*/ ORDER BY cat.pc_name DESC, des.pc_no, des.pd_disp_order, des.pd_no/*END*/" +
		" OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
		)
	@Arguments( { "pcNo", "sortType", "dispCntFrom", "dispCnt" })
	public List<PopDesignDto> selPageByAll(Integer pcNo, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * デザイン番号のキー取得
	 * @return
	 */
	@Sql( "SELECT CURRVAL('pop_design_pd_no_seq') AS seq ")
	public Integer getCurrvalPdNoSeq();

	/**
	 * カテゴリごとの最大表示順序
	 * @param pcNo
	 * @param pdNo
	 * @param hmDataUrl
	 * @return
	 */
	@Sql(
		"SELECT max(pd_disp_order) from pop_design where pc_no=/*pcNo*/"
		)
	@Arguments( { "pcNo" })
	public Integer selectMaxDispOrderByPcNo(Integer pcNo);

	/**
	 * カテゴリごとの最大表示順序（自分以外）
	 * @param pcNo
	 * @param pdNo
	 * @param hmDataUrl
	 * @return
	 */
	@Sql(
		"SELECT max(pd_disp_order) from pop_design where pc_no=/*pcNo*/ and pd_no != /*pdNo*/"
		)
	@Arguments( { "pcNo", "pdNo" })
	public Integer selectMaxDispOrderByPcNoNotInclude(Integer pcNo, Integer pdNo);

}
