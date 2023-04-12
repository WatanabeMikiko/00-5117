package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.PointAddAddDto;

/**
 * ポイント付与２
 * @author kakuta
 */
@S2Dao(bean=PointAddAddDto.class)
public interface PointAddAddDao {

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	public PointAddAddDto[] selectAll();

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param paaNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "paa_no" })
	public PointAddAddDto selectById(Integer companyCd, Integer officeCd,
			String termId, Integer paaNo);

	/**
	 *
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM point_add_add " +
			"WHERE add_flag ='false' "
	)
	public List<PointAddAddDto> selectByAddFlagFalse();

	/**
	 * @author kakuta
	 *
	 * @param pointAddAddDto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	@NoPersistentProperty("paaNo")
	public int insert(PointAddAddDto pointAddAddDto);

	/**
	 * @author kakuta
	 *
	 * @param pointAddAddDto
	 * @return
	 */
	public int update(PointAddAddDto pointAddAddDto);

	/**
	 * @author kakuta
	 *
	 * @param pointAddAddDto
	 * @return
	 */
	public int delete(PointAddAddDto pointAddAddDto);

	/**
	 * 代替売上番号により件数取得
	 *
	 * @return
	 */
	@Sql(
        "select count(1) from point_add_add " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "and sub_sal_office_cd = /*officeCd*/ " +
        "and sub_sal_term_id = /*termId*/ " +
        "and sub_sales_no = /*salesNo*/"
	)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo" })
	public int selectCntBySubSalesNo(Integer companyCd, Integer officeCd, String termId, Integer salesNo);
	
	/**
	 * 月額定期券を解約した場合のポイント加算の累計です。
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql( "SELECT  " +
					"COUNT(1) " +
				"FROM " +
					"point_add_add " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND term_id =/*termId*/ " +
					"AND sales_no =/*salesNo*/ "
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo"})
	public int countPointAddAddSmmfp(Integer companyCd, Integer officeCd, String termId, Integer salesNo);
	
	/**
	 * 月額定期券を解約する場合のポイント加算の削除について
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql( "DELETE  " +
				"FROM " +
					"point_add_add " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND term_id =/*termId*/ " +
					"AND sales_no =/*salesNo*/ "
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo"})
	public int deletePointAddAddSmmfp(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

}
