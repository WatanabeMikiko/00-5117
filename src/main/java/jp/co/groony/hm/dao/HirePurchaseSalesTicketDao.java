package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.HirePurchaseSalesTicketDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

@S2Dao(bean=HirePurchaseSalesTicketDto.class)
public interface HirePurchaseSalesTicketDao {
	/**
	 * 売掛金支払（商品券）を１件取得する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @param hpRoundNo
	 * @return
	 */
	@Arguments({"company_cd", "office_cd", "term_id", "sales_no"})
	public List<HirePurchaseSalesTicketDto> selectBySales(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 売掛金支払（商品券）を１件登録する
	 * @param dto
	 * @return
	 */
	public int insert(HirePurchaseSalesTicketDto dto);
}
