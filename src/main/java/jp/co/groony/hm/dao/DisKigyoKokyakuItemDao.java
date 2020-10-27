/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.DisKigyoKokyakuItemDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * 用途別顧客情報表示項目(企業）DAO
 * @author Administrator
 */
@S2Dao(bean=DisKigyoKokyakuItemDto.class)
public interface DisKigyoKokyakuItemDao {

	/**
	 * @return
	 */
	public List<DisKigyoKokyakuItemDto> selectAll();

	/**
	 * @param companyCd
	 * @param dkiYoutoKbn
	 * @return
	 */
	@Arguments( { "company_cd", "dki_youto_kbn" })
	public DisKigyoKokyakuItemDto selectById(Integer companyCd,String dkiYoutoKbn);
	
	/**
	 * 会社コードにより情報取得
	 * @param companyCd
	 * @return
	 */
	@Arguments( { "company_cd" })
	public List<DisKigyoKokyakuItemDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(DisKigyoKokyakuItemDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(DisKigyoKokyakuItemDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(DisKigyoKokyakuItemDto dto);

}
