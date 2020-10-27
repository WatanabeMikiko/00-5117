package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.HirePurchaseImportDetailsCreditDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

@S2Dao(bean=HirePurchaseImportDetailsCreditDto.class)
public interface HirePurchaseImportDetailsCreditDao {
	/**
	 * インポート売掛金支払履歴（クレジットカード・電子マネー）を１件取得する
	 * @param companyCd
	 * @param officeCd
	 * @param hirePurchaseImportNo
	 * @param hpRoundNo
	 * @return
	 */
	@Arguments({"company_cd", "office_cd", "hire_purchase_import_no", "hp_round_no"})
	public List<HirePurchaseImportDetailsCreditDto> selectByRound(Integer companyCd, Integer officeCd, Integer hirePurchaseImportNo, Integer hpRoundNo);

	/**
	 * インポート売掛金支払履歴（クレジットカード・電子マネー）を１件登録する
	 * @param dto
	 * @return
	 */
	public int insert(HirePurchaseImportDetailsCreditDto dto);
}
