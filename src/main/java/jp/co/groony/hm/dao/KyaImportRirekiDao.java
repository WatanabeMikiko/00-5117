/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KyaImportRirekiDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author Administrator
 *
 */
@S2Dao(bean=KyaImportRirekiDto.class)
public interface KyaImportRirekiDao {

	/**
	 * @return
	 */
	public List<KyaImportRirekiDto> selectAll();

	/**
	 * PKEY検索
	 * @return
	 */
	@Arguments("kir_id")
	public KyaImportRirekiDto selectById(Integer kirId);

	/**
	 * 会社コード検索
	 * @param companyCd
	 * @return 新しい順
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"kya_import_rireki " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"kir_id DESC "
			)
	@Arguments("company_cd")
	public List<KyaImportRirekiDto> selectByCompanyCd(Integer companyCd);
	
	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("kirId")
	public int insert(KyaImportRirekiDto dto);
	
	/**
	 * @param dto
	 * @return
	 */
	public int update(KyaImportRirekiDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(KyaImportRirekiDto dto);

}
