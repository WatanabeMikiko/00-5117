/**
 * CrListByDayDao.java
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CrListByDayDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * クレジットカード消込テーブルDAO
 * @author t.minamikawa
 *
 */
public interface CrListByDayDao {

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"SELECT " +
		"    list_date, " +
		"    SUM(list_paid_amount) AS list_paid_amount, " +
		"    SUM(list_deposit_amount) AS list_deposit_amount, " +
		"    SUM(list_zandaka_amount) AS list_zandaka_amount " +
		"FROM " +
		"( " +
		"select " +
			"reconciliation_date as list_date, " +
			"sum(paid_amount) as list_paid_amount, " +
			"sum(deposit_amount) as list_deposit_amount, " +
			"sum(paid_amount) - sum(deposit_amount) as list_zandaka_amount " +
		"from card_reconciliation " +
		"where company_cd = /*companyCd*/ " +
			"and reconciliation_flag = true " +
		"group by reconciliation_date " +
		"UNION ALL " +
		"select " +
			"reconciliation_date as list_date, " +
			"sum(paid_amount) as list_paid_amount, " +
			"sum(deposit_amount) as list_deposit_amount, " +
			"sum(paid_amount) - sum(deposit_amount) as list_zandaka_amount " +
		"from hire_purchase_import_card_reconciliation " +
		"where company_cd = /*companyCd*/ " +
			"and reconciliation_flag = true " +
		"group by reconciliation_date " +
		") sub " +
		"group by list_date " +
		"order by list_date desc "
	)
	@Arguments( { "company_cd" })
	public List<CrListByDayDto> selectCrListByCompanyId(Integer companyCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"SELECT " +
			"SUM(cnt) as cnt " +
		"FROM " +
		"( " +
			"select " +
				"count(1) as cnt, " +
			"reconciliation_date as list_date, " +
			"sum(paid_amount) as list_paid_amount, " +
			"sum(deposit_amount) as list_deposit_amount, " +
			"sum(paid_amount) - sum(deposit_amount) as list_zandaka_amount " +
		"from card_reconciliation " +
		"where company_cd = /*companyCd*/ " +
			"and reconciliation_flag = true " +
		"group by list_date " +
		"UNION ALL " +
		"select " +
			"count(1) as cnt, " +
			"reconciliation_date as list_date, " +
			"sum(paid_amount) as list_paid_amount, " +
			"sum(deposit_amount) as list_deposit_amount, " +
			"sum(paid_amount) - sum(deposit_amount) as list_zandaka_amount " +
		"from hire_purchase_import_card_reconciliation " +
		"where company_cd = /*companyCd*/ " +
		"and reconciliation_flag = true " +
		"group by list_date " +
		") sub "
			)
	@Arguments({"companyCd"})
	public int selectByCompanyCdCnt(Integer companyCd);

}