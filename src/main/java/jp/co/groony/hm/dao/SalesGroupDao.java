/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesGroupDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 売上グループDao
 * @author shirokawa
 *
 */
@S2Dao(bean=SalesGroupDto.class)
public interface SalesGroupDao {

	/**
	 * @return
	 */
	public SalesGroupDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param goodsGroup
	 * @return
	 */
	@Arguments( { "company_cd", "office_cd", "term_id", "sales_no",
			"goods_group" })
	public SalesGroupDto selectById(Integer companyCd, Integer officeCd,
			String termId, Integer salesNo, String goodsGroup);

	/**
	 * 売上番号から取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"sales_group " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND sales_no = /*salesNo*/ "
			)
	@Arguments( { "companyCd", "officeCd", "termId", "salesNo" })
	public List<SalesGroupDto> selectBySalesNo(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 組番号から取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"sg.company_cd, " +
				"sg.office_cd, " +
				"sg.term_id, " +
				"sg.goods_group, " +
				"sg.sag_goods_group_name, " +
				"SUM(sg.sag_goods_group_total) AS sag_goods_group_total, " +
				"SUM(sg.sag_goods_group_total_discounted) AS sag_goods_group_total_discounted " +
			"FROM " +
				"sales_group sg " +
			"INNER JOIN " +
				"sales s " +
			"ON " +
				"sg.company_cd = s.company_cd " +
			"AND " +
				"sg.office_cd = s.office_cd " +
			"AND " +
				"sg.term_id = s.sal_term_id " +
			"AND " +
				"sg.sales_no = s.sales_no " +
			"WHERE " +
				"sg.company_cd = /*companyCd*/ " +
			"AND " +
				"sg.office_cd = /*officeCd*/ " +
			"AND " +
				"sg.term_id = /*termId*/ " +
			"AND " +
				"s.sal_group_no = /*salGroupNo*/ " +
			"AND " +
				"s.sal_kaiin_no = /*salKaiinNo*/ " +
			"GROUP BY " +
				"sg.company_cd, " +
				"sg.office_cd, " +
				"sg.term_id, " +
				"sg.goods_group, " +
				"sg.sag_goods_group_name "
			)
	@Arguments( { "companyCd", "officeCd", "termId", "salGroupNo", "salKaiinNo" })
	public List<SalesGroupDto> selectBySalGroupNo(Integer companyCd, Integer officeCd, String termId, Integer salGroupNo, String salKaiinNo);

	/**
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(SalesGroupDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(SalesGroupDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(SalesGroupDto dto);


	/**
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"sales_group " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND sales_no = /*salesNo*/ "
			)
	@Arguments( { "company_cd", "office_cd", "term_id", "sales_no" })
	public int deleteBySalesNo (Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE sales_group tb1 " +
		"SET sync_kbn = '9', " +
			"upd_user = '" + HmConst.BATCH_SYSTEM_USERID + "', " +
			"upd_date = CURRENT_TIMESTAMP " +
		"FROM data_archive_sales tb2 " +
		"WHERE tb1.company_cd = tb2.company_cd " +
			"AND tb1.office_cd = tb2.office_cd " +
			"AND tb1.term_id = tb2.term_id " +
			"AND tb1.sales_no = tb2.sales_no " +
			"AND tb1.sync_key_date != '1900-01-01 00:00:00' AND tb1.sync_kbn != '9' " // 同期外や対処済みを除く
	)
	@Arguments({})
	public void updateDataArchiveSyncKbn();
	
	/**
	 * 月額チケット解約時の販売商品の累計。
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql( "SELECT  " +
					"COUNT(1) " +
				"FROM " +
					"sales_group " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND term_id =/*termId*/ " +
					"AND sales_no =/*salesNo*/ "
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo"})
	public int countSalesGroupSmmfp(Integer companyCd, Integer officeCd, String termId, Integer salesNo);
	
	/**
	 * 月会費チケットの解約時に販売グループを取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql( "SELECT " +
				"* FROM " +
					"sales_group sg " +
				"INNER JOIN " +
					"sales_monthly_membership_fee_goods smmfg " +
					"ON sg.company_cd = smmfg.company_cd " +
					"AND sg.office_cd = smmfg.office_cd " +
					"AND sg.term_id = smmfg.term_id " +
					"AND sg.goods_group = smmfg.goods_group " +
				"WHERE " +
					"sg.company_cd = /*companyCd*/ " +
					"AND sg.office_cd = /*officeCd*/ " +
					"AND sg.term_id =/*termId*/ " +
					"AND sg.sales_no =/*salesNo*/ "
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo"})
	public SalesGroupDto selectSalesGroupSmmfp(Integer companyCd, Integer officeCd, String termId, Integer salesNo);
}
