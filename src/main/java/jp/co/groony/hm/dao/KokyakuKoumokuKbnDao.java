/**
 * 
 */
package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

import jp.co.groony.hm.dto.KokyakuKoumokuKbnDto;

/**
 * @author k.nishikawa
 *
 */
@S2Dao(bean=KokyakuKoumokuKbnDto.class)
public interface KokyakuKoumokuKbnDao {

	/**
	 * @return
	 */
	public KokyakuKoumokuKbnDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "kokyaku_cd" })
	public KokyakuKoumokuKbnDto selectById(Integer companyCd, Integer officeCd, Integer kokyakuCd);

	/**
	 * @param kokyakuKoumokuKbnDto
	 * @return
	 */
	public int insert(KokyakuKoumokuKbnDto kokyakuKoumokuKbnDto);

	/**
	 * @param kokyakuKoumokuKbnDto
	 * @return
	 */
	public int update(KokyakuKoumokuKbnDto kokyakuKoumokuKbnDto);

	/**
	 * @param kokyakuKoumokuKbnDto
	 * @return
	 */
	public int delete(KokyakuKoumokuKbnDto kokyakuKoumokuKbnDto);

}
