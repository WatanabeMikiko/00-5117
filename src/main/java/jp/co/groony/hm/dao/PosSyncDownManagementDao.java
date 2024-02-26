package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.PosSyncDownManagementDto;

/**
 * POS同期（下り）制御テーブルDAO
 * @author shirokawa
 */
@S2Dao(bean=PosSyncDownManagementDto.class)
public interface PosSyncDownManagementDao {

	/**
	 * @return
	 */
	public PosSyncDownManagementDto[] selectAll();

	/**
	 * 主キーから取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"pos_sync_down_management " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ ")
	@Arguments({ "companyCd", "officeCd", "termId" })
	public PosSyncDownManagementDto selectById(Integer companyCd, Integer officeCd, String termId);

	/**
	 * 同期対象テーブルのデータ取得
	 * @return
	 */
	@Sql(
		"SELECT ( " +
			"( " +
				"SELECT " +
					"COUNT(1) " +
				"FROM " +
					"/*$posSyncDownManagementDto.tableName*/ tbl " +
				"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/INNER JOIN kokyaku_office_mapping km USING(company_cd, kokyaku_cd)/*END*/ " +
				"WHERE " +
					"( " +
						"tbl.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
						"AND " +
						"tbl.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
					") " +
					"/*IF posSyncDownManagementDto.companyFlag*/AND tbl.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.officeFlag*/AND tbl.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/AND km.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
			") " +
			"/*IF !posSyncDownManagementDto.firstSyncFlag*/ " +//初回同期の時は削除データを対象外にする
			"+ " +
			"( " +
				"SELECT " +
					"COUNT(1) " +
				"FROM " +
					"/*$posSyncDownManagementDto.delHistoryTableName*/ tbldel " +
				"WHERE " +
					"( " +
						"tbldel.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
						"AND " +
						"tbldel.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
					") " +
					"/*IF posSyncDownManagementDto.companyFlag*/AND tbldel.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.officeFlag*/AND tbldel.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
			") " +
			"/*END*/ " +
		") "
	)
	@Arguments({"posSyncDownManagementDto"})
	public Integer selectCountSyncData(PosSyncDownManagementDto posSyncDownManagementDto);

	/*
	 * 開始 テーブル専用の同期対象テーブルのデータ取得
	 */

	/**
	 * 同期対象テーブルのデータ取得
	 * 販売済コースチケット用
	 * チケットを持っている顧客の所属店舗が同期するPOS店舗と一致していれば対象にする
	 *
	 * @return
	 */
	@Sql(
		"SELECT ( " +
			"( " +
				"SELECT " +
					"COUNT(1) " +
				"FROM " +
					"sales_course_tickets tbl " +
				"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/ " +
				"INNER JOIN kokyaku ON (kokyaku.company_cd = tbl.company_cd and kokyaku.kya_kaiin_no = tbl.kaiin_no) " +
				"INNER JOIN kokyaku_office_mapping km ON (km.company_cd = kokyaku.company_cd and km.kokyaku_cd = kokyaku.kokyaku_cd) " + // 顧客所属店舗マッピングとJOIN
				"/*END*/ " +

				"WHERE " +
					"( " +
						"tbl.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
						"AND " +
						"tbl.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
					") " +
					"/*IF posSyncDownManagementDto.companyFlag*/AND tbl.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.officeFlag*/AND tbl.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/AND km.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
			") " +
			"/*IF !posSyncDownManagementDto.firstSyncFlag*/ " +//初回同期の時は削除データを対象外にする
			"+ " +
			"( " +
				"SELECT " +
					"COUNT(1) " +
				"FROM " +
					"/*$posSyncDownManagementDto.delHistoryTableName*/ tbldel " +
				"WHERE " +
					"( " +
						"tbldel.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
						"AND " +
						"tbldel.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
					") " +
					"/*IF posSyncDownManagementDto.companyFlag*/AND tbldel.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.officeFlag*/AND tbldel.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
			") " +
			"/*END*/ " +
		") "
	)
	@Arguments({"posSyncDownManagementDto"})
	public Integer selectCountSyncData_sales_course_tickets(PosSyncDownManagementDto posSyncDownManagementDto);


	/**
	 * 同期対象テーブルのデータ取得
	 * 販売済コースチケット明細用
	 * チケットを持っている顧客の所属店舗が同期するPOS店舗と一致していれば対象にする
	 *
	 * @return
	 */
	@Sql(
		"SELECT ( " +
			"( " +
				"SELECT " +
					"COUNT(1) " +
				"FROM " +
					"sales_course_tickets_details tbl " +
				"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/ " +
				"INNER JOIN sales_course_tickets sct ON (sct.company_cd = tbl.company_cd and sct.office_cd = tbl.office_cd and sct.term_id = tbl.term_id and sct.sales_course_tickets_no = tbl.sales_course_tickets_no) " +
				"INNER JOIN kokyaku ON (kokyaku.company_cd = sct.company_cd and kokyaku.kya_kaiin_no = sct.kaiin_no) " +
				"INNER JOIN kokyaku_office_mapping km ON (km.company_cd = kokyaku.company_cd and km.kokyaku_cd = kokyaku.kokyaku_cd) " + // 顧客所属店舗マッピングとJOIN
				"/*END*/ " +

				"WHERE " +
					"( " +
						"tbl.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
						"AND " +
						"tbl.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
					") " +
					"/*IF posSyncDownManagementDto.companyFlag*/AND tbl.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.officeFlag*/AND tbl.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/AND km.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
			") " +
			"/*IF !posSyncDownManagementDto.firstSyncFlag*/ " +//初回同期の時は削除データを対象外にする
			"+ " +
			"( " +
				"SELECT " +
					"COUNT(1) " +
				"FROM " +
					"/*$posSyncDownManagementDto.delHistoryTableName*/ tbldel " +
				"WHERE " +
					"( " +
						"tbldel.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
						"AND " +
						"tbldel.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
					") " +
					"/*IF posSyncDownManagementDto.companyFlag*/AND tbldel.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.officeFlag*/AND tbldel.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
			") " +
			"/*END*/ " +
		") "
	)
	@Arguments({"posSyncDownManagementDto"})
	public Integer selectCountSyncData_sales_course_tickets_details(PosSyncDownManagementDto posSyncDownManagementDto);

	/**
	 * 同期対象テーブルのデータ取得
	 * 販売済コースチケット明細(会計前保存用)用
	 * チケットを持っている顧客の所属店舗が同期するPOS店舗と一致していれば対象にする
	 *
	 * @return
	 */
	@Sql(
		"SELECT ( " +
			"( " +
				"SELECT " +
					"COUNT(1) " +
				"FROM " +
					"sales_course_tickets_details_tmp tbl " +
				"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/ " +
				"INNER JOIN sales_course_tickets sct ON (sct.company_cd = tbl.company_cd and sct.office_cd = tbl.office_cd and sct.term_id = tbl.term_id and sct.sales_course_tickets_no = tbl.sales_course_tickets_no) " +
				"INNER JOIN kokyaku ON (kokyaku.company_cd = sct.company_cd and kokyaku.kya_kaiin_no = sct.kaiin_no) " +
				"INNER JOIN kokyaku_office_mapping km ON (km.company_cd = kokyaku.company_cd and km.kokyaku_cd = kokyaku.kokyaku_cd) " + // 顧客所属店舗マッピングとJOIN
				"/*END*/ " +

				"WHERE " +
					"( " +
						"tbl.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
						"AND " +
						"tbl.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
					") " +
					"/*IF posSyncDownManagementDto.companyFlag*/AND tbl.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.officeFlag*/AND tbl.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/AND km.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
			") " +
			"/*IF !posSyncDownManagementDto.firstSyncFlag*/ " +//初回同期の時は削除データを対象外にする
			"+ " +
			"( " +
				"SELECT " +
					"COUNT(1) " +
				"FROM " +
					"/*$posSyncDownManagementDto.delHistoryTableName*/ tbldel " +
				"WHERE " +
					"( " +
						"tbldel.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
						"AND " +
						"tbldel.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
					") " +
					"/*IF posSyncDownManagementDto.companyFlag*/AND tbldel.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.officeFlag*/AND tbldel.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
			") " +
			"/*END*/ " +
		") "
	)
	@Arguments({"posSyncDownManagementDto"})
	public Integer selectCountSyncData_sales_course_tickets_details_tmp(PosSyncDownManagementDto posSyncDownManagementDto);

	/**
	 * 同期対象テーブルのデータ取得
	 * 所属店舗が同期するPOS店舗と一致している顧客のみ対象にする
	 * 会員番号で判断
	 *
	 * 現状medical_interval_manage専用
	 * @return
	 */
	@Sql(
		"SELECT ( " +
				"( " +
					"SELECT " +
						"COUNT(1) " +
					"FROM " +
						"/*$posSyncDownManagementDto.tableName*/ tbl " +
					"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/ " +
					"INNER JOIN kokyaku_office_mapping km ON (km.company_cd = tbl.company_cd and km.kaiin_no = tbl.kaiin_no) " + // 顧客所属店舗マッピングとJOIN
					"/*END*/ " +

					"WHERE " +
						"( " +
							"tbl.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
							"AND " +
							"tbl.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
						") " +
						"/*IF posSyncDownManagementDto.companyFlag*/AND tbl.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
						"/*IF posSyncDownManagementDto.officeFlag*/AND tbl.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
						"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/AND km.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
				") " +
				"/*IF !posSyncDownManagementDto.firstSyncFlag*/ " +//初回同期の時は削除データを対象外にする
				"+ " +
				"( " +
					"SELECT " +
						"COUNT(1) " +
					"FROM " +
						"/*$posSyncDownManagementDto.delHistoryTableName*/ tbldel " +
					"WHERE " +
						"( " +
							"tbldel.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
							"AND " +
							"tbldel.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
						") " +
						"/*IF posSyncDownManagementDto.companyFlag*/AND tbldel.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
						"/*IF posSyncDownManagementDto.officeFlag*/AND tbldel.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
				") " +
				"/*END*/ " +
			") "
		)
	@Arguments({"posSyncDownManagementDto"})
	public Integer selectCountSyncData_by_kaiin_no(PosSyncDownManagementDto posSyncDownManagementDto);

	/**
	 * 同期対象テーブルのデータ取得
	 * 所属店舗が同期するPOS店舗と一致している顧客のみ対象にする
	 * 顧客コードで判断
	 *
	 * 現状kokyaku_member_rank、kokyaku_rezept専用
	 * @return
	 */
	@Sql(
		"SELECT ( " +
				"( " +
					"SELECT " +
						"COUNT(1) " +
					"FROM " +
						"/*$posSyncDownManagementDto.tableName*/ tbl " +
					"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/ " +
					"INNER JOIN kokyaku_office_mapping km ON (km.company_cd = tbl.company_cd and km.kokyaku_cd = tbl.kokyaku_cd) " + // 顧客所属店舗マッピングとJOIN
					"/*END*/ " +

					"WHERE " +
						"( " +
							"tbl.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
							"AND " +
							"tbl.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
						") " +
						"/*IF posSyncDownManagementDto.companyFlag*/AND tbl.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
						"/*IF posSyncDownManagementDto.officeFlag*/AND tbl.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
						"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/AND km.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
				") " +
				"/*IF !posSyncDownManagementDto.firstSyncFlag*/ " +//初回同期の時は削除データを対象外にする
				"+ " +
				"( " +
					"SELECT " +
						"COUNT(1) " +
					"FROM " +
						"/*$posSyncDownManagementDto.delHistoryTableName*/ tbldel " +
					"WHERE " +
						"( " +
							"tbldel.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
							"AND " +
							"tbldel.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
						") " +
						"/*IF posSyncDownManagementDto.companyFlag*/AND tbldel.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
						"/*IF posSyncDownManagementDto.officeFlag*/AND tbldel.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
				") " +
				"/*END*/ " +
			") "
		)
	@Arguments({"posSyncDownManagementDto"})
	public Integer selectCountSyncData_by_kokyaku_cd(PosSyncDownManagementDto posSyncDownManagementDto);

	/*
	 * 終了 テーブル専用の同期対象テーブルのデータ取得
	 */

	/**
	 * 同期対象テーブルのデータの存在可否取得
	 * @return
	 */
	@Sql(
		"SELECT " +
			"EXISTS( " +
				"SELECT " +
					"1 " +
				"FROM " +
					"/*$posSyncDownManagementDto.tableName*/ tbl " +
				"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/INNER JOIN kokyaku_office_mapping km USING(company_cd, kokyaku_cd)/*END*/ " +
				"WHERE " +
					"( " +
						"tbl.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
						"AND " +
						"tbl.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
					") " +
					"/*IF posSyncDownManagementDto.companyFlag*/AND tbl.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.officeFlag*/AND tbl.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/AND km.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
			") " +
			"OR " +
			"EXISTS( " +
				"SELECT " +
					"1 " +
				"FROM " +
					"/*$posSyncDownManagementDto.delHistoryTableName*/ tbldel " +
				"WHERE " +
					"( " +
						"tbldel.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
						"AND " +
						"tbldel.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
					") " +
					"/*IF posSyncDownManagementDto.companyFlag*/AND tbldel.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.officeFlag*/AND tbldel.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
			") ")
	@Arguments({"posSyncDownManagementDto"})
	public boolean selectExistsSyncData(PosSyncDownManagementDto posSyncDownManagementDto);

	/**
	 * 同期対象テーブルのデータの存在可否取得
	 * 販売済コースチケット用
	 * チケットを持っている顧客の所属店舗が同期するPOS店舗と一致していれば対象にする
	 *
	 * @return
	 */
	@Sql(
		"SELECT " +
			"EXISTS( " +
				"SELECT " +
					"1 " +
				"FROM " +
					"sales_course_tickets tbl " +
				"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/ " +
				"INNER JOIN kokyaku ON (kokyaku.company_cd = tbl.company_cd and kokyaku.kya_kaiin_no = tbl.kaiin_no) " +
				"INNER JOIN kokyaku_office_mapping km ON (km.company_cd = kokyaku.company_cd and km.kokyaku_cd = kokyaku.kokyaku_cd) " + // 顧客所属店舗マッピングとJOIN
				"/*END*/ " +

				"WHERE " +
					"( " +
						"tbl.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
						"AND " +
						"tbl.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
					") " +
					"/*IF posSyncDownManagementDto.companyFlag*/AND tbl.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.officeFlag*/AND tbl.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/AND km.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
			") " +
			"OR " +
			"EXISTS( " +
				"SELECT " +
					"1 " +
				"FROM " +
					"/*$posSyncDownManagementDto.delHistoryTableName*/ tbldel " +
				"WHERE " +
					"( " +
						"tbldel.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
						"AND " +
						"tbldel.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
					") " +
					"/*IF posSyncDownManagementDto.companyFlag*/AND tbldel.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.officeFlag*/AND tbldel.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
			") ")
	@Arguments({"posSyncDownManagementDto"})
	public boolean selectExistsSyncData_sales_course_tickets(PosSyncDownManagementDto posSyncDownManagementDto);


	/**
	 * 同期対象テーブルのデータの存在可否取得
	 * 販売済コースチケット明細用
	 * チケットを持っている顧客の所属店舗が同期するPOS店舗と一致していれば対象にする
	 *
	 * @return
	 */
	@Sql(
		"SELECT " +
			"EXISTS( " +
				"SELECT " +
					"1 " +
				"FROM " +
					"sales_course_tickets_details tbl " +
				"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/ " +
				"INNER JOIN sales_course_tickets sct ON (sct.company_cd = tbl.company_cd and sct.office_cd = tbl.office_cd and sct.term_id = tbl.term_id and sct.sales_course_tickets_no = tbl.sales_course_tickets_no) " +
				"INNER JOIN kokyaku ON (kokyaku.company_cd = sct.company_cd and kokyaku.kya_kaiin_no = sct.kaiin_no) " +
				"INNER JOIN kokyaku_office_mapping km ON (km.company_cd = kokyaku.company_cd and km.kokyaku_cd = kokyaku.kokyaku_cd) " + // 顧客所属店舗マッピングとJOIN
				"/*END*/ " +

				"WHERE " +
					"( " +
						"tbl.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
						"AND " +
						"tbl.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
					") " +
					"/*IF posSyncDownManagementDto.companyFlag*/AND tbl.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.officeFlag*/AND tbl.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/AND km.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
			") " +
			"OR " +
			"EXISTS( " +
				"SELECT " +
					"1 " +
				"FROM " +
					"/*$posSyncDownManagementDto.delHistoryTableName*/ tbldel " +
				"WHERE " +
					"( " +
						"tbldel.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
						"AND " +
						"tbldel.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
					") " +
					"/*IF posSyncDownManagementDto.companyFlag*/AND tbldel.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.officeFlag*/AND tbldel.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
			") ")
	@Arguments({"posSyncDownManagementDto"})
	public boolean selectExistsSyncData_sales_course_tickets_details(PosSyncDownManagementDto posSyncDownManagementDto);

	/**
	 * 同期対象テーブルのデータの存在可否取得
	 * 販売済コースチケット明細(会計前保存用)用
	 * チケットを持っている顧客の所属店舗が同期するPOS店舗と一致していれば対象にする
	 *
	 * @return
	 */
	@Sql(
		"SELECT " +
			"EXISTS( " +
				"SELECT " +
					"1 " +
				"FROM " +
					"sales_course_tickets_details_tmp tbl " +
				"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/ " +
				"INNER JOIN sales_course_tickets sct ON (sct.company_cd = tbl.company_cd and sct.office_cd = tbl.office_cd and sct.term_id = tbl.term_id and sct.sales_course_tickets_no = tbl.sales_course_tickets_no) " +
				"INNER JOIN kokyaku ON (kokyaku.company_cd = sct.company_cd and kokyaku.kya_kaiin_no = sct.kaiin_no) " +
				"INNER JOIN kokyaku_office_mapping km ON (km.company_cd = kokyaku.company_cd and km.kokyaku_cd = kokyaku.kokyaku_cd) " + // 顧客所属店舗マッピングとJOIN
				"/*END*/ " +

				"WHERE " +
					"( " +
						"tbl.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
						"AND " +
						"tbl.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
					") " +
					"/*IF posSyncDownManagementDto.companyFlag*/AND tbl.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.officeFlag*/AND tbl.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/AND km.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
			") " +
			"OR " +
			"EXISTS( " +
				"SELECT " +
					"1 " +
				"FROM " +
					"/*$posSyncDownManagementDto.delHistoryTableName*/ tbldel " +
				"WHERE " +
					"( " +
						"tbldel.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
						"AND " +
						"tbldel.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
					") " +
					"/*IF posSyncDownManagementDto.companyFlag*/AND tbldel.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
					"/*IF posSyncDownManagementDto.officeFlag*/AND tbldel.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
			")")
	@Arguments({"posSyncDownManagementDto"})
	public boolean selectExistsSyncData_sales_course_tickets_details_tmp(PosSyncDownManagementDto posSyncDownManagementDto);

	/**
	 * 同期対象テーブルのデータの存在可否取得
	 * 所属店舗が同期するPOS店舗と一致していの顧客のみ対象にする
	 * 会員番号で判断
	 *
	 * @return
	 */
	@Sql(
		"SELECT " +
				"EXISTS( " +
					"SELECT " +
						"1 " +
					"FROM " +
						"/*$posSyncDownManagementDto.tableName*/ tbl " +
					"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/ " +
					"INNER JOIN kokyaku_office_mapping km ON (km.company_cd = tbl.company_cd and km.kaiin_no = tbl.kaiin_no) " + // 顧客所属店舗マッピングとJOIN
					"/*END*/ " +

					"WHERE " +
						"( " +
							"tbl.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
							"AND " +
							"tbl.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
						") " +
						"/*IF posSyncDownManagementDto.companyFlag*/AND tbl.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
						"/*IF posSyncDownManagementDto.officeFlag*/AND tbl.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
						"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/AND km.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
				") " +
				"OR " +
				"EXISTS( " +
					"SELECT " +
						"1 " +
					"FROM " +
						"/*$posSyncDownManagementDto.delHistoryTableName*/ tbldel " +
					"WHERE " +
						"( " +
							"tbldel.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
							"AND " +
							"tbldel.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
						") " +
						"/*IF posSyncDownManagementDto.companyFlag*/AND tbldel.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
						"/*IF posSyncDownManagementDto.officeFlag*/AND tbldel.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
				")"
		)
	@Arguments({"posSyncDownManagementDto"})
	public boolean selectExistsSyncData_by_kaiin_no(PosSyncDownManagementDto posSyncDownManagementDto);

	/**
	 * 同期対象テーブルのデータの存在可否取得
	 * 所属店舗が同期するPOS店舗と一致している顧客のみ対象にする
	 * 顧客コードで判断
	 *
	 * @return
	 */
	@Sql(
		"SELECT " +
				"EXISTS( " +
					"SELECT " +
						"1 " +
					"FROM " +
						"/*$posSyncDownManagementDto.tableName*/ tbl " +
					"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/ " +
					"INNER JOIN kokyaku_office_mapping km ON (km.company_cd = tbl.company_cd and km.kokyaku_cd = tbl.kokyaku_cd) " + // 顧客所属店舗マッピングとJOIN
					"/*END*/ " +

					"WHERE " +
						"( " +
							"tbl.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
							"AND " +
							"tbl.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
						") " +
						"/*IF posSyncDownManagementDto.companyFlag*/AND tbl.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
						"/*IF posSyncDownManagementDto.officeFlag*/AND tbl.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
						"/*IF posSyncDownManagementDto.kokyakuOfficeSearchFlag*/AND km.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
				") " +
				"OR " +
				"EXISTS( " +
					"SELECT " +
						"1 " +
					"FROM " +
						"/*$posSyncDownManagementDto.delHistoryTableName*/ tbldel " +
					"WHERE " +
						"( " +
							"tbldel.sync_key_date > /*posSyncDownManagementDto.syncKeyDateStart*/ " +
							"AND " +
							"tbldel.sync_key_date <= /*posSyncDownManagementDto.syncKeyDateEnd*/ " +
						") " +
						"/*IF posSyncDownManagementDto.companyFlag*/AND tbldel.company_cd = /*posSyncDownManagementDto.companyCd*//*END*/ " +
						"/*IF posSyncDownManagementDto.officeFlag*/AND tbldel.office_cd = /*posSyncDownManagementDto.officeCd*//*END*/ " +
				")"
		)
	@Arguments({"posSyncDownManagementDto"})
	public boolean selectExistsSyncData_by_kokyaku_cd(PosSyncDownManagementDto posSyncDownManagementDto);

	/**
	 * @param posSyncDownManagementDto
	 * @return
	 */
	public int insert(PosSyncDownManagementDto posSyncDownManagementDto);

	/**
	 * @param posSyncDownManagementDto
	 * @return
	 */
	public int update(PosSyncDownManagementDto posSyncDownManagementDto);

	/**
	 * @param posSyncDownManagementDto
	 * @return
	 */
	public int delete(PosSyncDownManagementDto posSyncDownManagementDto);

}
