/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesStaffTaxDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * スタッフ売上消費税DAO
 * @author t.obara
 *
 */
@S2Dao(bean=SalesStaffTaxDto.class)
public interface SalesStaffTaxDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<SalesStaffTaxDto> selectAll();

	/**
	 * 単一検索
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesStaffNo
	 * @param registKbn
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "sales_staff_no", "regist_kbn" })
	public SalesStaffTaxDto selectById(Integer companyCd, Integer officeCd,
			String termId, Integer salesStaffNo, String registKbn);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(SalesStaffTaxDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(SalesStaffTaxDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(SalesStaffTaxDto dto);

	/**
	 * レシート番号に紐づくレコードを削除する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql("DELETE FROM sales_staff_tax " +
			"WHERE" +
			"  company_cd = /*company_cd*/ " +
			"  and office_cd = /*office_cd*/ " +
			"  and term_id = /*term_id*/ " +
			"  and sales_staff_no = /*sales_staff_no*/ " +
			"  and regist_kbn = /*regist_kbn*/ "
	)
	@Arguments( { "company_cd", "office_cd", "term_id", "sales_staff_no", "regist_kbn" })
	public int deleteBySalesStaffNo(Integer companyCd
			, Integer officeCd
			, String termId
			, Integer sales_staff_no
			, String regist_kbn);

	/**
	 * スタッフ売上がないスタッフ売上消費税を削除する
	 * @return
	 */
	@Sql(" DELETE " +
			" FROM " +
			"  sales_staff_tax sst " +
			" WHERE  " +
			"  NOT EXISTS ( " +
			"   SELECT 'X' FROM sales_staff ss " +
			"   WHERE  " +
			"     sst.company_cd = ss.company_cd " +
			" 	AND sst.office_cd = ss.office_cd " +
			" 	AND sst.term_id = ss.term_id " +
			" 	AND sst.sales_staff_no = ss.sales_staff_no " +
			" 	AND sst.regist_kbn = ss.regist_kbn " +
			" )")
	public int deleteNotExistSalesStaff();

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE sales_staff_tax tb1 " +
		"SET sync_kbn = '9', " +
			"upd_user = '" + HmConst.BATCH_SYSTEM_USERID + "', " +
			"upd_date = CURRENT_TIMESTAMP " +
		"FROM data_archive_sales_staff tb2 " +
		"WHERE tb1.company_cd = tb2.company_cd " +
			"AND tb1.office_cd = tb2.office_cd " +
			"AND tb1.term_id = tb2.term_id " +
			"AND tb1.sales_staff_no = tb2.sales_staff_no " +
			"AND tb1.sync_key_date != '1900-01-01 00:00:00' AND tb1.sync_kbn != '9' " // 同期外や対処済みを除く
	)
	@Arguments({})
	public void updateDataArchiveSyncKbn();
	
	/**
	 * 月額券を解約した場合の販売人員税の合算。
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesStaffNo
	 * @param registKbn
	 * @return
	 */
	@Sql( "SELECT " +
					"COUNT(1) " +
				"FROM " +
					"sales_staff_tax sst " +
				"INNER JOIN sales_staff ss " +
						"ON ss.company_cd = sst.company_cd " +
						"AND ss.office_cd = sst.office_cd " +
						"AND ss.term_id = sst.term_id " +
						"AND ss.sales_staff_no = sst.sales_staff_no " +
						"AND ss.regist_kbn = sst.regist_kbn " +
				"WHERE " +
					"ss.company_cd = /*companyCd*/  " +
					"AND ss.office_cd =  /*OfficeCd*/  " +
					"AND ss.term_id = /*termId*/ " +
					"AND ss.sales_no = /*salesNo*/ " +
					"AND ss.sales_details_no = /*salesDetailsNo*/ " +
					"AND ss.regist_kbn =/*registKbn*/ "
			)
	@Arguments({ "companyCd", "OfficeCd", "termId",  "salesNo",  "salesDetailsNo", "registKbn"})
	public int countSalesStaffTaxSmmfp(Integer companyCd, Integer OfficeCd, String termId, Integer salesNo, Integer salesDetailsNo, String registKbn);
	
	/**
	 * 月会費の解約時にスタッフ売上消費税を取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @param registKbn
	 * @return
	 */
	@Sql( "SELECT  " +
				"* FROM " +
					"sales_staff_tax sst " +
				"INNER JOIN " +
					"sales_staff  ss " +
				"ON sst.company_cd =ss.company_cd " +
						"AND sst.office_cd = ss.office_cd  " +
						"AND sst.term_id = ss.term_id  " +
						"AND sst.sales_staff_no = ss.sales_staff_no  " +
						"AND sst.regist_kbn = ss.regist_kbn " +
				"WHERE " +
					"sst.company_cd =  /*companyCd*/  " +
					"AND sst.office_cd = /*OfficeCd*/  " +
					"AND sst.term_id =/*termId*/ " +
					"AND ss.sales_no =/*salesNo*/ " +
					"AND ss.sales_details_no =/*salesDetailsNo*/ " +
					"AND ss.regist_kbn =/*registKbn*/ "
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo",  "salesDetailsNo", "registKbn"})
	public List<SalesStaffTaxDto> selectSalesStaffTaxSmmfp(Integer companyCd, Integer OfficeCd, String termId, Integer salesNo, Integer salesDetailsNo, String registKbn);
}
