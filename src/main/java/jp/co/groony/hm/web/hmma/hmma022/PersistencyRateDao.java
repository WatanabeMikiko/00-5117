/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;

/**
 * 初診率・継続率分析
 * @author nishiki
 *
 */
@S2Dao(bean=PersistencyRateDto.class)
public interface PersistencyRateDao {

	/**
	 * 店舗件数取得
	 * @param 会社コード、店舗グループNO
	 * @return
	 */
	@Sql(
		"SELECT COUNT(1) FROM ( " +
			"SELECT " +
				"DISTINCT tg1.company_cd AS company_cd, " +
				"tg1.tenpo_group_no AS tenpo_group_no, " +
				"tg1.tenpo_group_kbn AS tenpo_group_kbn, " +
				"tgm1.office_cd AS office_cd, " +
				"tg1.tenpo_group_name AS tenpo_group_name " +
			"FROM " +
				"tenpo_group tg1 " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm1 " +
			"ON " +
				"tg1.tenpo_group_no = tgm1.tenpo_group_no " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm2 " +
			"ON " +
				"tgm1.office_cd = tgm2.office_cd " +
			"WHERE " +
				"tg1.oya_tenpo_group_no = /*tenpoGroupNo*/ " +
				"OR tgm2.tenpo_group_no = /*tenpoGroupNo*/ " +
				"AND tg1.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
				"AND NOT EXISTS ( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group tg3 " +
					"INNER JOIN " +
						"tenpo_group_mapping tgm3 " +
					"ON " +
						"tg3.tenpo_group_no = tgm3.tenpo_group_no " +
					"WHERE " +
						"tg3.oya_tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND tgm1.office_cd = tgm3.office_cd " +
						"AND tg1.company_cd = /*companyCd*/ " +
				") " +
		") tg "
	)
	@Arguments( { "companyCd", "tenpoGroupNo"  })
	public int selectTenpoSuikeiCnt(Integer companyCd,Integer tenpoGroupNo);


	// 店舗テンポラリ tenpo_temp
	// 会社CD, 店舗グループで抽出
	/**
	 * 店舗テンポラリ作成
	 * @param companyCd 会社コード
	 * @param tenpoGroupNo 店舗グループNO
	 */
	@Sql("CREATE TEMPORARY TABLE tenpo_temp AS " +
			"SELECT " +
				"tenpo.company_cd " +
				",tenpo.tenpo_group_no " +
				",tenpo.tenpo_group_kbn " +
				",tenpo.office_cd " +
				",tenpo.tenpo_group_name " +
				",tenpo.of_s_name " +
			"FROM (" +
				"SELECT " +
					"tg.company_cd, " +
					"tg.tenpo_group_no, " +
					"tg.tenpo_group_kbn, " +
					"tgm.office_cd, " +
					"of.of_name AS tenpo_group_name, " +
					"of.of_s_name, " +
					"of.of_sort_no " +
				"FROM " +
					"tenpo_group tg " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm " +
				"ON " +
					"tgm.company_cd = /*companyCd*/ " +
					"AND tg.tenpo_group_no = tgm.tenpo_group_no " +
				"LEFT JOIN " +
					"office of " +
				"ON " +
					"of.company_cd = /*companyCd*/ " +
					"AND tgm.office_cd = of.office_cd " +
				"WHERE " +
					"tg.company_cd = /*companyCd*/ " +
					"AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
					"AND EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgme " +
						"WHERE " +
							"tgme.company_cd = /*companyCd*/ " +
							"AND tgme.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm.office_cd = tgme.office_cd " +
					") " +
			") tenpo "		// 店舗一覧
			// + "ORDER BY COALESCE(total_sal.total_suikei_uriage,0) DESC, tenpo.of_sort_no ASC, tenpo.office_cd ASC "
			// + "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "
		)
	@Arguments( { "companyCd", "tenpoGroupNo" })
	public void createTenpoTemp(Integer companyCd,Integer tenpoGroupNo);

	/**
	 * 店舗テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE tenpo_temp " +
			"ADD CONSTRAINT tenpo_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd) ")
	public void createTenpoTempPkey();

	/**
	 * 店舗テンポラリ削除
	 */
	@Sql("DROP TABLE tenpo_temp ")
	public void deleteTenpoTemp();


	// 予約テンポラリ reservation_temp
	// ⇒分析期間・対象会社CD・対象店舗・会計済で抽出
	/**
	 * 予約テンポラリ作成
	 * @param companyCd 会社コード
	 * @param startDate 分析開始日
	 * @param endDate 分析終了日
	 */

	@Sql("CREATE TEMPORARY TABLE reservation_temp AS " +
			"SELECT " +
				"r.company_cd, " +
				"r.office_cd, " +
				"r.kaiin_no, " +
				"r.sal_open_date, " +
				"r.medical_detail_kbn, " + //診療詳細区分(優先値)
				"r.medical_status_end_cnt " + //診療状況「終了」有無
			"FROM ( " +
				"SELECT " +
					"rv.company_cd, " +
					"rv.office_cd, " +
					"rv.kaiin_no, " +
					"sal.sal_open_date AS sal_open_date, " + //同一日の複数診療をGROUP BYで除外
					"MIN(rv.medical_detail_kbn) AS medical_detail_kbn, " + //1:新患 <2:再診 <3:再来
					"COUNT(CASE WHEN rv.medical_status = '" + HmConst.MEDICAL_END_OF_TREATMENT + "' THEN 1 ELSE NULL END) AS medical_status_end_cnt " + //終了有無
				"FROM " +
					"reservation rv " +
				"INNER JOIN " +
					"sales sal " +
				"ON " + 
					"rv.company_cd = sal.company_cd " +
				"AND " +
					"rv.sal_office_cd = sal.office_cd " +
				"AND " +
					"rv.sal_term_id = sal.sal_term_id " +
				"AND " +
					"rv.sales_no = sal.sales_no " +
				"AND " +
					"sal.company_cd = /*companyCd*/ " +
				// 分析範囲指定
				"AND " +
					"sal.sal_open_date >= /*startDate*/::date " +
				"AND " +
					"sal.sal_open_date < /*endDate*/::date " +

				"WHERE " +
					"rv.company_cd = /*companyCd*/ " +
				"AND " +
					"rv.completed_flag = true " +		// 会計済
				"AND " +
					"rv.kaiin_no IS NOT NULL " +
				"AND " +
					"rv.medical_detail_kbn <>  '" + HmConst.MEDICAL_DETAIL_KUBUN_NONE + "' " + // 診療区分「未設定」以外
				"AND " +
					"rv.medical_detail_kbn IS NOT NULL " +
				"AND " +
					"rv.medical_status IS NOT NULL " +
				"GROUP BY " +
					"rv.company_cd, " +
					"rv.office_cd, " +
					"rv.kaiin_no, " +
					"sal.sal_open_date " +

			") r " +
			"INNER JOIN " +
				"tenpo_temp t " +
			"ON " +
				"r.company_cd = t.company_cd " +
			"AND " +
				"r.office_cd = t.office_cd "
		)

	@Arguments( { "companyCd", "startDate", "endDate" })
	public void createReservationTemp(Integer companyCd, Timestamp startDate, Timestamp endDate);


	/**
	 * 予約テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE reservation_temp " +
			"ADD CONSTRAINT reservation_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, kaiin_no, sal_open_date, medical_detail_kbn) ")

	public void createReservationTempPkey();


	/**
	 * 予約テンポラリ削除
	 */
	@Sql("DROP TABLE reservation_temp ")
	public void deleteReservationTemp();


	//計算過程 calculation_process
	/**
	 * 計算過程テンポラリ作成
	 */
	@Sql(
	"CREATE TEMPORARY TABLE " + 
		"calculation_process " +
	"AS (" +
		"SELECT DISTINCT " +
			"rsv_tmp.company_cd, " +
			"rsv_tmp.office_cd, " +
			"rsv_tmp.kaiin_no, " +
			"rsv_tmp.sal_open_date, " + //初診用/継続用範囲の限定用
			"rsv_tmp.medical_detail_kbn, " +
			"rsv_tmp.medical_status_end_cnt, " + //完治用
			"rsv_add.medical_detail_kbn AS first_medical_detail_kbn " + //新患/再診/再来戻り数集計用
		"FROM " +
			"reservation_temp rsv_tmp " +
		"LEFT JOIN ( " +
			"SELECT " +
				"rsv.company_cd, " +
				"rsv.office_cd, " +
				"rsv.kaiin_no, " +
				"rsv.medical_detail_kbn " + //当月最初の診療区分
			"FROM " +
				"reservation_temp rsv " + //同一日の複数診療集約済み
			"WHERE " +
				"(company_cd, office_cd, kaiin_no, sal_open_date) " + //当月最初の診療日
			"IN (" +
				"SELECT " +
					"company_cd, " +
					"office_cd, " +
					"kaiin_no, " +
					"MIN(sal_open_date) AS sal_open_date " +
				"FROM " +
					"reservation_temp " +
				"GROUP BY " +
					"company_cd, " +
					"office_cd, " +
					"kaiin_no " +
			") " +
		") rsv_add " +
		"ON " +
			"rsv_tmp.company_cd = rsv_add.company_cd " + 
		"AND " +
			"rsv_tmp.office_cd = rsv_add.office_cd "  +
		"AND " +
			"rsv_tmp.kaiin_no = rsv_add.kaiin_no " +
		"WHERE " +
			"rsv_tmp.company_cd = /*companyCd*/ " + 
	") "

	)
	@Arguments( { "companyCd" })
	public void createCalculationProcess(Integer companyCd);

	/**
	 * 計算過程テンポラリ削除
	 */
	@Sql("DROP TABLE calculation_process ")
	public void deleteCalculationProcess();

	/**
	 * 初診率・継続率分析
	 * @param endDate 初診率対象範囲(＜ endDate(翌月1日))
	 * @return
	 */
	@Sql(		
		"SELECT " +
			//"company_cd, " +
			"array_to_string( " + //LONG配列だとなぜかエラーになるので文字列で返す
			"ARRAY[ " +
				"SUM(shinkan_0),  " + //新患
				"SUM(shinkan_1),  " +
				"SUM(shinkan_2),  " +
				"SUM(shinkan_3),  " +
				"SUM(shinkan_4),  " +
				"SUM(shinkan_5),  " +
				"SUM(shinkan_6),  " +
				"SUM(shinkan_7),  " +
				"SUM(shinkan_8),  " +
				"SUM(shinkan_9),  " +
				"SUM(shinkan_F),  " +
				"SUM(saishin_0),  " + //再診
				"SUM(saishin_1),  " +
				"SUM(saishin_2),  " +
				"SUM(saishin_3),  " +
				"SUM(saishin_4),  " +
				"SUM(saishin_5),  " +
				"SUM(saishin_6),  " +
				"SUM(saishin_7),  " +
				"SUM(saishin_8),  " +
				"SUM(saishin_9),  " +
				"SUM(saishin_F),  " +
				"SUM(sairai_0),  " + //再来
				"SUM(sairai_1),  " +
				"SUM(sairai_2),  " +
				"SUM(sairai_3),  " +
				"SUM(sairai_4),  " +
				"SUM(sairai_5),  " +
				"SUM(sairai_6),  " +
				"SUM(sairai_7),  " +
				"SUM(sairai_8),  " +
				"SUM(sairai_9),  " +
				"SUM(sairai_F) " +
			"], ',') " +
		"FROM ( " +

			"SELECT " +
				"company_cd, " +
				"office_cd, " +
				"kaiin_no, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' AND cnt.visit_count0 > 0 THEN 1 ELSE NULL END) AS shinkan_0, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAISHIN + "' AND cnt.visit_count0 > 0 THEN 1 ELSE NULL END) AS saishin_0, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAIRAI + "' AND cnt.visit_count0 > 0 THEN 1 ELSE NULL END) AS sairai_0, " +

				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' AND cnt.visit_count > 1 THEN 1 ELSE NULL END) AS shinkan_1, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' AND cnt.visit_count > 2 THEN 1 ELSE NULL END) AS shinkan_2, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' AND cnt.visit_count > 3 THEN 1 ELSE NULL END) AS shinkan_3, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' AND cnt.visit_count > 4 THEN 1 ELSE NULL END) AS shinkan_4, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' AND cnt.visit_count > 5 THEN 1 ELSE NULL END) AS shinkan_5, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' AND cnt.visit_count > 6 THEN 1 ELSE NULL END) AS shinkan_6, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' AND cnt.visit_count > 7 THEN 1 ELSE NULL END) AS shinkan_7, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' AND cnt.visit_count > 8 THEN 1 ELSE NULL END) AS shinkan_8, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' AND cnt.visit_count > 9 THEN 1 ELSE NULL END) AS shinkan_9, " +

				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAISHIN + "' AND cnt.visit_count > 1 THEN 1 ELSE NULL END) AS saishin_1, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAISHIN + "' AND cnt.visit_count > 2 THEN 1 ELSE NULL END) AS saishin_2, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAISHIN + "' AND cnt.visit_count > 3 THEN 1 ELSE NULL END) AS saishin_3, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAISHIN + "' AND cnt.visit_count > 4 THEN 1 ELSE NULL END) AS saishin_4, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAISHIN + "' AND cnt.visit_count > 5 THEN 1 ELSE NULL END) AS saishin_5, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAISHIN + "' AND cnt.visit_count > 6 THEN 1 ELSE NULL END) AS saishin_6, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAISHIN + "' AND cnt.visit_count > 7 THEN 1 ELSE NULL END) AS saishin_7, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAISHIN + "' AND cnt.visit_count > 8 THEN 1 ELSE NULL END) AS saishin_8, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAISHIN + "' AND cnt.visit_count > 9 THEN 1 ELSE NULL END) AS saishin_9, " +

				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAIRAI + "' AND cnt.visit_count > 1 THEN 1 ELSE NULL END) AS sairai_1, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAIRAI + "' AND cnt.visit_count > 2 THEN 1 ELSE NULL END) AS sairai_2, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAIRAI + "' AND cnt.visit_count > 3 THEN 1 ELSE NULL END) AS sairai_3, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAIRAI + "' AND cnt.visit_count > 4 THEN 1 ELSE NULL END) AS sairai_4, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAIRAI + "' AND cnt.visit_count > 5 THEN 1 ELSE NULL END) AS sairai_5, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAIRAI + "' AND cnt.visit_count > 6 THEN 1 ELSE NULL END) AS sairai_6, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAIRAI + "' AND cnt.visit_count > 7 THEN 1 ELSE NULL END) AS sairai_7, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAIRAI + "' AND cnt.visit_count > 8 THEN 1 ELSE NULL END) AS sairai_8, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAIRAI + "' AND cnt.visit_count > 9 THEN 1 ELSE NULL END) AS sairai_9, " +

				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' AND cnt.visit_countF > 0 THEN 1 ELSE NULL END) AS shinkan_F, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAISHIN + "' AND cnt.visit_countF > 0 THEN 1 ELSE NULL END) AS saishin_F, " +
				"COUNT(CASE WHEN cnt.first_medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAIRAI + "' AND cnt.visit_countF > 0 THEN 1 ELSE NULL END) AS sairai_F " +
			"FROM	( " +

				"SELECT " +
					"company_cd, " +
					"office_cd, " +
					"kaiin_no, " +
					"first_medical_detail_kbn, " +
					"count(CASE WHEN cp.sal_open_date  < /*endDate*/::date THEN 1 ELSE NULL END) AS visit_count0,  " + //初診数
					"count(*) AS visit_count, " + //継続数(新患/再診/再来ごとの戻り数)
					"count(CASE WHEN cp.medical_status_end_cnt > 0 THEN 1 ELSE NULL END) AS visit_countF " + //完治数

				"FROM " +
					"calculation_process cp " +
				"GROUP BY " +
					"company_cd, " +
					"office_cd, " +
					"kaiin_no, " +
					"first_medical_detail_kbn " +

				"HAVING " + //初診数 > 0 の顧客に限定
					"count(CASE WHEN cp.sal_open_date < /*endDate*/::date THEN 1 ELSE NULL END) > 0 " + 

			") cnt " +
			"GROUP BY " +
				"company_cd, " +
				"office_cd, " +
				"kaiin_no " +

		") total " +
		"GROUP BY " +
			"company_cd "

	)
	@Arguments( { "endDate" })
	public String selectAnalysisAll (Timestamp endDate);

}
