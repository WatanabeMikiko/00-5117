/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CardTypeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=CardTypeDto.class)
public interface CardTypeDao {

	/**
	 * @return
	 */
	public CardTypeDto[] selectAll();

	/**
	 * @param companyCd
	 * @param cardTypeCd
	 * @return
	 */
	@Sql(
        "select * from card_type where company_cd = /*companyCd*/ and card_type_cd = /*cardTypeCd*/"
		)
	@Arguments({ "companyCd", "cardTypeCd" })
	public CardTypeDto selectById(Integer companyCd, Integer cardTypeCd);

	/**
	 * @param companyCd
	 * @param cardBrand
	 * @return
	 */
	@Sql(
	        "select * from card_type where company_cd = /*companyCd*/ and card_brand = /*cardBrand*/"
			)
	@Arguments({ "companyCd", "cardBrand" })
	public List<CardTypeDto> selectByBrand(Integer companyCd, String cardBrand);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"select * from card_type where company_cd = /*companyCd*/ order by disp_order"
			)
	@Arguments({ "companyCd" })
	public List<CardTypeDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param cardTypeDto
	 * @return
	 */
	@NoPersistentProperty("cardTypeCd")
	public int insert(CardTypeDto cardTypeDto);

	/**
	 * @param cardTypeDto
	 * @return
	 */
	public int update(CardTypeDto cardTypeDto);

	/**
	 * @param cardTypeDto
	 * @return
	 */
	public int delete(CardTypeDto cardTypeDto);

}
