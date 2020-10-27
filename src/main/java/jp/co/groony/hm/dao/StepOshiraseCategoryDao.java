package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.StepOshiraseCategoryDto;

/**
 * ステップメール LiveMembersお知らせのカテゴリー DAO
 * @author shirokawa
 */
@S2Dao(bean=StepOshiraseCategoryDto.class)
public interface StepOshiraseCategoryDao {

	/**
	 * @return
	 */
	public StepOshiraseCategoryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param stmgNo
	 * @param reservationOshiraseCategoryCd
	 * @return
	 */
	@Arguments({ "company_cd", "stmg_no", "reservation_oshirase_category_cd" })
	public StepOshiraseCategoryDto selectById(Integer companyCd, Integer stmgNo, Integer reservationOshiraseCategoryCd);

	/**
	 * お知らせに紐付くカテゴリ
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	@Sql(	"SELECT " +
				"soc.*, " +
				"rocm.roc_category_name " +
			"FROM " +
				"step_oshirase_category soc " +
			"INNER JOIN " +
				"reservation_oshirase_category_mst rocm " +
			"ON " +
				"rocm.company_cd = soc.company_cd " +
				"AND rocm.reservation_oshirase_category_cd = soc.reservation_oshirase_category_cd " +
			"WHERE " +
				"soc.company_cd = /*companyCd*/ " +
				"AND soc.stmg_no = /*stmgNo*/ " +
			"ORDER BY " +
				"rocm.roc_order ")
	@Arguments({ "companyCd", "stmgNo" })
	public List<StepOshiraseCategoryDto> selectByStmgNo(Integer companyCd, Integer stmgNo);

	/**
	 * @param stepOshiraseCategoryDto
	 * @return
	 */
	public int insert(StepOshiraseCategoryDto stepOshiraseCategoryDto);

	/**
	 * バッチ登録
	 *
	 * @param stepOshiraseCategoryDtoList
	 * @return
	 */
	public int insertBatch(List<StepOshiraseCategoryDto> stepOshiraseCategoryDtoList);

	/**
	 * @param stepOshiraseCategoryDto
	 * @return
	 */
	public int update(StepOshiraseCategoryDto stepOshiraseCategoryDto);

	/**
	 * @param stepOshiraseCategoryDto
	 * @return
	 */
	public int delete(StepOshiraseCategoryDto stepOshiraseCategoryDto);

	/**
	 * お知らせに紐付くカテゴリ削除
	 * @param companyCd
	 * @param stmgNo
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"step_oshirase_category " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND stmg_no = /*stmgNo*/ ")
	@Arguments({ "companyCd", "stmgNo" })
	public int deleteByStmgNo(Integer companyCd, Integer stmgNo);

}
