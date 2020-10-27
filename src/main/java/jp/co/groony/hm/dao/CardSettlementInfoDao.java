/**
 * 
 */
package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.CardSettlementInfoDto;

/**
 * クレジットカード決済情報DAO
 * @author kakuta
 */
@S2Dao(bean=CardSettlementInfoDto.class)
public interface CardSettlementInfoDao {

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public CardSettlementInfoDto[] selectAll();

	/**
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param crTermId
	 * @param salesNo
	 * @param cardSettlementCd
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "cr_term_id", "sales_no", "card_settlement_cd" })
	public CardSettlementInfoDto selectById(Integer companyCd, Integer officeCd, String crTermId, Integer salesNo,
			Integer cardSettlementCd);

	/**
	 * クレジットカード決済有無を判断
	 * @author kakuta
	 * 
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 端末ID
	 * @param レシートNo
	 * @return true:有、false:無
	 */
	@Sql(
		"SELECT COUNT(1) > 0 \r\n" + 
		"FROM card_settlement_info \r\n" + 
		"WHERE company_cd = /*companyCd*/327 \r\n" + 
		"AND office_cd = /*officeCd*/496 \r\n" + 
		"AND cr_term_id = /*crTermId*/'1' \r\n" + 
		"AND sales_no = /*salesNo*/2199858 "
			)
	@Arguments({ "companyCd", "officeCd", "crTermId", "salesNo" })
	public boolean isCardSettlementInfo(Integer companyCd, Integer officeCd, String crTermId, Integer salesNo);

	/**
	 * @author kakuta
	 * 
	 * @param cardSettlementInfoDto
	 * @return
	 */
	public int insert(CardSettlementInfoDto cardSettlementInfoDto);

	/**
	 * @author kakuta
	 * 
	 * @param cardSettlementInfoDto
	 * @return
	 */
	public int update(CardSettlementInfoDto cardSettlementInfoDto);

	/**
	 * @author kakuta
	 * 
	 * @param cardSettlementInfoDto
	 * @return
	 */
	public int delete(CardSettlementInfoDto cardSettlementInfoDto);

}
