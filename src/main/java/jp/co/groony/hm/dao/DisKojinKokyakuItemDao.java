/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.DisKojinKokyakuItemDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * 用途別顧客情報表示項目(個人）DAO
 * @author Administrator
 *
 */
@S2Dao(bean=DisKojinKokyakuItemDto.class)
public interface DisKojinKokyakuItemDao {

	/**
	 * @return
	 */
	public List<DisKojinKokyakuItemDto> selectAll();

	/**
	 * @param companyCd
	 * @param dkoYoutoKbn
	 * @return
	 */
	@Arguments( { "company_cd", "dko_youto_kbn" })
	public DisKojinKokyakuItemDto selectById(Integer companyCd,String dkoYoutoKbn);
	
	/**
	 * 会社コードにより情報取得
	 * @param companyCd
	 * @return
	 */
	@Arguments( { "company_cd" })
	public List<DisKojinKokyakuItemDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(DisKojinKokyakuItemDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(DisKojinKokyakuItemDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(DisKojinKokyakuItemDto dto);

}
