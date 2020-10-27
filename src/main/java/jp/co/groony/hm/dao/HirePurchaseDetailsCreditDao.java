package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.HirePurchaseDetailsCreditDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

@S2Dao(bean=HirePurchaseDetailsCreditDto.class)
public interface HirePurchaseDetailsCreditDao {
	/**
	 * 売掛金支払履歴（クレジットカード・電子マネー）を１件取得する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @param hpRoundNo
	 * @return
	 */
	@Arguments({"company_cd", "office_cd", "term_id", "sales_no", "sales_details_no", "hp_round_no"})
	public List<HirePurchaseDetailsCreditDto> selectByRound(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo, Integer hpRoundNo);

	/**
	 * 売掛金支払履歴（クレジットカード・電子マネー）を１件登録する
	 * @param dto
	 * @return
	 */
	public int insert(HirePurchaseDetailsCreditDto dto);
}
