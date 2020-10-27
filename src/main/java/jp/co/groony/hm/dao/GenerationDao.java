/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.GenerationDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 年代マスタテーブルDAO
 * @author n.shinki
 *
 */
@S2Dao(bean=GenerationDto.class)
public interface GenerationDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<GenerationDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @return
	 */
	@Arguments({"company_cd", "generation_cd"})
	public GenerationDto selectById(Integer companyCd, String generationCd);

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(GenerationDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(GenerationDto dto);

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(GenerationDto dto);


	/**
	 * 会社コードで検索
	 * @author kyoya
	 * @param companyCd
	 * @return
	 */
	@Sql(
			" SELECT " +
			"     * " +
			" FROM " +
			"   generation  " +
			" WHERE " +
			"   company_cd = /*companyCd*/ " +
			" ORDER BY " +
			"   dsp_order ASC, " +
			"   generation_cd ASC ")
	@Arguments({"companyCd"})
	public List<GenerationDto> selectListByCompanyCd(Integer companyCd);

	/**
	 * 指定された会社コードの年代コードの最大値を検索
	 * @author kyoya
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT COALESCE(MAX(lpad(generation_cd, 10, '0')), '0')" +
			" FROM generation" +
			" WHERE company_cd = /*companyCd*/"
	)
	@Arguments({"companyCd"})
	public String selectMaxGenerationCd(Integer companyCd);

	/**
	 * 比較演算子、年齢幅ソートで検索
	 * @author shinki
	 * @param companyCd
	 * @return
	 */
	@Sql(
			" SELECT " +
			"     * " +
			" FROM " +
			"   generation  " +
			" WHERE " +
			"   company_cd = /*companyCd*/ " +
			" ORDER BY " +
			"   operator_kbn DESC, " +
			"   gen_haba DESC ")
	@Arguments({"companyCd"})
	public List<GenerationDto> selectListByCompanyCdSortHabaDesc(Integer companyCd);

}
