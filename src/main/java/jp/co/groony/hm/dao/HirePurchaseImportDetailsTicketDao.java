package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.HirePurchaseImportDetailsTicketDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

@S2Dao(bean=HirePurchaseImportDetailsTicketDto.class)
public interface HirePurchaseImportDetailsTicketDao {
	/**
	 * インポート売掛金支払履歴（商品券）を１件取得する
	 * @param companyCd
	 * @param officeCd
	 * @param hirePurchaseImportNo
	 * @param hpRoundNo
	 * @return
	 */
	@Arguments({"company_cd", "office_cd", "hire_purchase_import_no", "hp_round_no"})
	public List<HirePurchaseImportDetailsTicketDto> selectByRound(Integer companyCd, Integer officeCd, Integer hirePurchaseImportNo, Integer hpRoundNo);

	/**
	 * インポート売掛金支払履歴（商品券）を１件登録する
	 * @param dto
	 * @return
	 */
	public int insert(HirePurchaseImportDetailsTicketDto dto);
}
