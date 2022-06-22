package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesStaffGroupDailySummaryDto;

/**
 * 日別担当別商品グループ売上集計DAO
 * @author kakuta
 */
@S2Dao(bean=SalesStaffGroupDailySummaryDto.class)
public interface SalesStaffGroupDailySummaryDao {

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param haUserId
	 * @param goodsGroup
	 * @return
	 */
	@Sql("SELECT "
			+ "goods_group, "
			+ "max(sell_group_name) sell_group_name, "
			+ "sum(sell_group_sales) sell_group_sales, "
			+ "sum(sell_group_charge_tickets_used) sell_group_charge_tickets_used, "
			+ "sum(sell_group_count) sell_group_count, "
			+ "sum(sell_group_course_tickets_used) sell_group_course_tickets_used, "
			+ "sum(sell_group_kumi_count) sell_group_kumi_count "
		+ "FROM "
			+ "sales_staff_group_daily_summary "
		+ "WHERE "
			+ "company_cd = /*company_cd*/0 AND "
			+ "office_cd = /*office_cd*/0 AND "
			+ "open_date >= /*openDateStart*/'00000000' AND "
			+ "open_date <= /*openDateEnd*/'00000000' AND "
			+ "ha_user_id = /*ha_user_id*/'0' "
		+ "GROUP BY "
			+ "goods_group "
		+ "ORDER BY "
			+ "goods_group ASC")
	@Arguments({ "company_cd", "office_cd", "openDateStart", "openDateEnd", "ha_user_id" })
	public List<SalesStaffGroupDailySummaryDto> selectById(Integer companyCd,
			Integer officeCd, String openDateStart, String openDateEnd, String haUserId);

	/**
	 *
	 * @param salesStaffGroupDailySummaryDto
	 * @return
	 */
	public int insert(
			SalesStaffGroupDailySummaryDto salesStaffGroupDailySummaryDto);

	/**
	 *
	 * @param salesStaffGroupDailySummaryDto
	 * @return
	 */
	public int update(
			SalesStaffGroupDailySummaryDto salesStaffGroupDailySummaryDto);

	/**
	 *
	 * @param salesStaffGroupDailySummaryDto
	 * @return
	 */
	@Sql("delete from sales_staff_group_daily_summary")
	public int delete();

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_staff_group_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 店舗グループ番号で集計した値を取得する
	 * @param companyCd
	 * @param tenpGroupNo
	 * @param openDateStart
	 * @param openDateEnd
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"SELECT " +
			"ssgds.goods_group " +
			",max(ssgds.sell_group_name) AS sell_group_name " +
			"/*IF isZeinuki == null || !isZeinuki*/ " +
			",COALESCE(sum(ssgds.sell_group_sales), 0) AS sell_group_sales " +
			"/*END*/" +
			"/*IF isZeinuki != null && isZeinuki*/ " +
			",COALESCE(sum(ssgds.sell_group_sales), 0) - COALESCE(sum(ssgds.sell_group_sales_tax), 0) AS sell_group_sales " +
			"/*END*/" +
			",sum(ssgds.sell_group_count) sell_group_count " +	//客数
			",sum(ssgds.sell_group_kumi_count) sell_group_kumi_count " +	//組数
			",SUM(ssgds.sell_group_charge_tickets_used) AS sell_group_charge_tickets_used " +	//チャージチケット利用額
			",SUM(ssgds.sell_group_course_tickets_used) AS sell_group_course_tickets_used " +	//コースチケット利用額
		"FROM sales_staff_group_daily_summary ssgds  " +

		"INNER JOIN ( " +
			"SELECT " +
				"company_cd " +
				",office_cd " +
			"FROM tenpo_group_mapping tgm " +
			"WHERE tenpo_group_no = /*tenpo_group_no*/ " +

			"UNION " +
			"SELECT " +
				"tgm.company_cd " +
				",tgm.office_cd " +
			"FROM tenpo_group_mapping tgm  " +

			"INNER JOIN tenpo_group tg " +
			"ON  tgm.company_cd = tg.company_cd " +
			"AND tgm.tenpo_group_no = tg.tenpo_group_no     " +
			"AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ALL + "' " +
		") tgm " +
		"ON ssgds.company_cd = tgm.company_cd " +
		"AND ssgds.office_cd = tgm.office_cd " +

		"WHERE ssgds.company_cd = /*company_cd*/ " +
		"AND ssgds.open_date >= /*openDateStart*/ " +
		"AND ssgds.open_date <= /*openDateEnd*/ " +
		"AND ssgds.ha_user_id = /*ha_user_id*/ " +

		"GROUP BY ssgds.goods_group " +
		"ORDER BY ssgds.goods_group ASC "
	)
	@Arguments({ "company_cd", "tenpo_group_no", "openDateStart", "openDateEnd", "ha_user_id", "isZeinuki" })
	public List<SalesStaffGroupDailySummaryDto> selectByTenpoGroupNo(Integer companyCd,
			Integer tenpGroupNo, String openDateStart, String openDateEnd, String haUserId, Boolean isZeinuki);

	/**
	 * 店舗グループ番号で集計した値を取得する
	 * @param companyCd
	 * @param tenpGroupNo
	 * @param openDateStart
	 * @param openDateEnd
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"SELECT " +
			"ssgds.ha_user_id " +
			",ssgds.goods_group " +
			",max(ssgds.sell_group_name) AS sell_group_name " +
			"/*IF isZeinuki == null || !isZeinuki*/ " +
			",COALESCE(sum(ssgds.sell_group_sales), 0) AS sell_group_sales " +
			"/*END*/" +
			"/*IF isZeinuki != null && isZeinuki*/ " +
			",COALESCE(sum(ssgds.sell_group_sales), 0) - COALESCE(sum(ssgds.sell_group_sales_tax), 0) AS sell_group_sales " +
			"/*END*/" +
			",sum(ssgds.sell_group_count) sell_group_count " +	//客数
			",sum(ssgds.sell_group_kumi_count) sell_group_kumi_count " +	//組数
			",SUM(ssgds.sell_group_charge_tickets_used) AS sell_group_charge_tickets_used " +	//チャージチケット利用額
			",SUM(ssgds.sell_group_course_tickets_used) AS sell_group_course_tickets_used " +	//コースチケット利用額
		"FROM sales_staff_group_daily_summary ssgds  " +

		"INNER JOIN ( " +
			"SELECT " +
				"company_cd " +
				",office_cd " +
			"FROM tenpo_group_mapping tgm " +
			"WHERE tenpo_group_no = /*tenpo_group_no*/ " +

			"UNION " +
			"SELECT " +
				"tgm.company_cd " +
				",tgm.office_cd " +
			"FROM tenpo_group_mapping tgm  " +

			"INNER JOIN tenpo_group tg " +
			"ON  tgm.company_cd = tg.company_cd " +
			"AND tgm.tenpo_group_no = tg.tenpo_group_no     " +
			"AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ALL + "' " +
		") tgm " +
		"ON ssgds.company_cd = tgm.company_cd " +
		"AND ssgds.office_cd = tgm.office_cd " +

		"WHERE ssgds.company_cd = /*company_cd*/ " +
		"AND ssgds.open_date >= /*openDateStart*/ " +
		"AND ssgds.open_date <= /*openDateEnd*/ " +
		"/*IF haUserId != null && haUserId.size() > 0*/ " +
		"AND ssgds.ha_user_id IN /*haUserId*/('a') " +
		"--ELSE " +
		"AND ssgds.ha_user_id IN ('') " +
		"/*END*/ " +

		"GROUP BY ssgds.ha_user_id, ssgds.goods_group " +
		"ORDER BY ssgds.ha_user_id, ssgds.goods_group ASC "
	)
	@Arguments({ "company_cd", "tenpo_group_no", "openDateStart", "openDateEnd", "haUserId", "isZeinuki" })
	public List<SalesStaffGroupDailySummaryDto> selectByTenpoGroupNo2(Integer companyCd,
			Integer tenpGroupNo, String openDateStart, String openDateEnd, List<String> haUserId, Boolean isZeinuki);

	/**
	 * 部門ごとの金額を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param openDateStart
	 * @param openDateEnd
	 * @param haUserId
	 * @return
	 */
	@Sql(" SELECT " +
			"    gs.section_name " +
			"   ,COALESCE(sell_group_sales, 0) AS sell_group_sales " +
			" FROM ( " +
			" 	SELECT " +
			" 	  ssgds.company_cd " +
			" 	 ,gg.section_cd " +
			" 	 ,SUM(ssgds.sell_group_sales) AS sell_group_sales " +
			" 	FROM " +
			" 	 sales_staff_group_daily_summary ssgds " +
			" 	INNER JOIN goods_group gg ON " +
			" 	 ssgds.company_cd = gg.company_cd " +
			" 	AND ssgds.goods_group = gg.goods_group " +
			" 	WHERE " +
			" 	  ssgds.company_cd = /*company_cd*/ " +
			" 	AND ssgds.office_cd = /*office_cd*/ " +
			" 	AND ssgds.open_date >= /*openDateStart*/ " +
			" 	AND ssgds.open_date <= /*openDateEnd*/ " +
			" 	AND ssgds.ha_user_id = /*ha_user_id*/ " +
			" 	GROUP BY " +
			" 	  ssgds.company_cd " +
			" 	 ,gg.section_cd " +
			" ) ssgds " +
			" INNER JOIN goods_section gs ON " +
			"  ssgds.company_cd = gs.company_cd " +
			" AND ssgds.section_cd = gs.section_cd " +
			" ORDER BY " +
			"   gs.dsp_order ASC ")
	@Arguments({ "company_cd", "office_cd", "openDateStart", "openDateEnd", "ha_user_id" })
	public List<SalesStaffGroupDailySummaryDto> selectBySection(Integer companyCd,
			Integer officeCd, String openDateStart, String openDateEnd, String haUserId);

	/**
	 * テンポラリテーブルの生成 (sal_group_count_temp)<br>
	 * ・客数を売上のヘッドカウントでなく、有効売上の売上グループ件数でカウントして組客時の客数を正常化
	 *
	 * @param companyCd
	 *            会社コード
	 * @param startOpenDate
	 *            開始営業日（書式：YYYY-MM-DD）
	 * @param endOpenDate
	 *            終了営業日（書式：YYYY-MM-DD）
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"sal_group_count_temp AS " +
			"SELECT " +
				"sal.*, " +
				"sal_term_id AS sad_term_id, " +
				"sal_term_id AS term_id " +
			"FROM " +
				"sales sal " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
			"AND " +
				"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"AND " +
				"to_char(sal.sal_open_date,'yyyy-mm-dd') >= /*startOpenDate*/ " +
			"AND " +
				"to_char(sal.sal_open_date,'yyyy-mm-dd') <= /*endOpenDate*/ ")
	@Arguments({ "companyCd", "startOpenDate", "endOpenDate" })
	public void createTableSalGroupCountTemp(Integer companyCd, String startOpenDate, String endOpenDate);

	/**
	 * テンポラリテーブルから返品された売上の除去 (sal_group_count_temp)
	 *
	 */
	@Sql(	"DELETE FROM " +
				"sal_group_count_temp s1 " +
			"USING (" +
				"SELECT " +
					"company_cd, " +
					"sal_returned_office_cd AS office_cd, " +
					"sal_returned_term_id AS sal_term_id, " +
					"sal_returned_resheet_no AS sales_no " +
				"FROM " +
					"sal_group_count_temp " +
				"WHERE " +
					"(sal_returned_resheet_no != 0 OR sal_returned_resheet_no IS NULL)" +
			") s2 " +
			"WHERE " +
				"s1.company_cd = s2.company_cd " +
			"AND " +
				"s1.office_cd = s2.office_cd " +
			"AND " +
				"s1.sal_term_id = s2.sal_term_id " +
			"AND " +
				"s1.sales_no = s2.sales_no ")
	public void deleteTableSalGroupCountTempReturnedDest();

	/**
	 * テンポラリテーブルから返品売上の除去 (sal_group_count_temp)
	 *
	 */
	@Sql(	"DELETE FROM " +
				"sal_group_count_temp s1 " +
			"WHERE " +
				"(sal_returned_resheet_no != 0 OR sal_returned_resheet_no IS NULL) ")
	public void deleteTableSalGroupCountTempReturnedSrc();

	/**
	 * テンポラリテーブルのPK生成 (sal_group_count_temp)
	 *
	 */
	@Sql(	"ALTER TABLE " +
				"sal_group_count_temp " +
			"ADD CONSTRAINT " +
				"sal_group_count_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sal_term_id, sales_no) ")
	public void createTableSalGroupCountTempPkey();

	/**
	 * テンポラリテーブルの削除 (sal_group_count_temp)
	 *
	 */
	@Sql("DROP TABLE sal_group_count_temp ")
	public void deleteTableSalGroupCountTemp();

	/**
	 * テンポラリテーブルの生成 (sad_group_count_temp)<br>
	 * ・客数を売上のヘッドカウントでなく、有効売上の売上グループ件数でカウントして組客時の客数を正常化
	 *
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"sad_group_count_temp AS " +
			"SELECT " +
				"sad.*, " +
				"sad_term_id AS term_id " +
			"FROM " +
				"sales_details sad " +
			"JOIN " +
				"sal_group_count_temp " +
			"USING(company_cd, office_cd, sad_term_id, sales_no) ")
	@Arguments({})
	public void createTableSadGroupCountTemp();

	/**
	 * テンポラリテーブルのPK生成 (sad_group_count_temp)
	 *
	 */
	@Sql(	"ALTER TABLE " +
				"sad_group_count_temp " +
			"ADD CONSTRAINT " +
				"sad_group_count_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sad_term_id, sales_no, sales_details_no) ")
	public void createTableSadGroupCountTempPkey();

	/**
	 * テンポラリテーブルの削除 (sad_group_count_temp)
	 *
	 */
	@Sql("DROP TABLE sad_group_count_temp ")
	public void deleteTableSadGroupCountTemp();

	/**
	 * テンポラリテーブルの生成 (sas_group_count_temp)<br>
	 * ・客数を売上のヘッドカウントでなく、有効売上の売上グループ件数でカウントして組客時の客数を正常化
	 *
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"sas_group_count_temp AS " +
			"SELECT " +
				"sas.* " +
			"FROM " +
				"sales_staff sas " +
			"JOIN " +
				"sad_group_count_temp " +
			"USING(company_cd, office_cd, term_id, sales_no, sales_details_no) ")
	@Arguments({  })
	public void createTableSasGroupCountTemp();

	/**
	 * テンポラリテーブルのPK生成 (sad_group_count_temp)
	 *
	 */
	@Sql(	"ALTER TABLE " +
				"sas_group_count_temp " +
			"ADD CONSTRAINT " +
				"sas_group_count_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, term_id, sales_staff_no, regist_kbn) ")
	public void createTableSasGroupCountTempPkey();

	/**
	 * テンポラリテーブルの削除 (sad_group_count_temp)
	 *
	 */
	@Sql("DROP TABLE sas_group_count_temp ")
	public void deleteTableSasGroupCountTemp();
}
