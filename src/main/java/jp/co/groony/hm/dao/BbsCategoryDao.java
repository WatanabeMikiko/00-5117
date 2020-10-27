package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.BbsCategoryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=BbsCategoryDto.class)
public interface BbsCategoryDao {


	/**
	 * 会社コードによるデータ取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"bbs_category " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"bbs_category_cd ASC"
			)
	@Arguments( { "companyCd" })
	public List<BbsCategoryDto> selectAllByCompanyCd(Integer companyCd);	
	
	
	/**
	 * 会社コードによる最大カテゴリ番号を取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"max(bbs_category_cd) " +
			"FROM " +
				"bbs_category " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments( { "companyCd" })
	public int selectMaxNo( Integer companyCd );	

	
	/**
	 * 
	 * @return
	 */
	public BbsCategoryDto[] selectAll();

	/**
	 * 
	 * @param companyCd
	 * @param bbsCategoryCd
	 * @return
	 */
	@Arguments( { "company_cd", "bbs_category_cd" })
	public BbsCategoryDto selectById(int companyCd, long bbsCategoryCd);

	/**
	 * 
	 * @param dto
	 * @return
	 */
	public int insert(BbsCategoryDto dto);

	/**
	 * 
	 * @param dto
	 * @return
	 */
	public int update(BbsCategoryDto dto);

	/**
	 * 
	 * @param dto
	 * @return
	 */
	public int delete(BbsCategoryDto dto);

}
