/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.RaitenDoukiMonthlySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 月別初回来店動機集計
 * @author a.satou
 *
 */
@S2Dao(bean=RaitenDoukiMonthlySummaryDto.class)
public interface RaitenDoukiMonthlySummaryDao {

	/**
	 * @return
	 */
	public RaitenDoukiMonthlySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param openDate
	 * @return
	 */
	@Sql("select raiten_douki_monthly_summary.office_cd, "
			+ " sum(visit_count_new_disease) visit_count_new_disease, "
			+ " sum(visit_count_cali_onew_disease) visit_count_cali_onew_disease "
		+ "from "
			+ "raiten_douki_monthly_summary "
		+ "inner join tenpo_group_mapping "
		+ "on raiten_douki_monthly_summary.office_cd = tenpo_group_mapping.office_cd "
		+ "where "
			+ "raiten_douki_monthly_summary.company_cd = /*company_cd*/0 and "
			+ "/*IF tenpo_group_no != null*/ tenpo_group_mapping.tenpo_group_no = /*tenpo_group_no*/0 and /*END*/"
			+ "raiten_douki_monthly_summary.open_month >= /*openMonthStart*/'00000000' and "
			+ "raiten_douki_monthly_summary.open_month <= /*openMonthEnd*/'00000000' "
		+ "group by raiten_douki_monthly_summary.office_cd "
		+ "order by raiten_douki_monthly_summary.office_cd "
		+ "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "company_cd", "tenpo_group_no", "openMonthStart", "openMonthEnd", "dispCntFrom", "dispCnt" })
	public List<RaitenDoukiMonthlySummaryDto> selectRaitenDoukiMonthlyBySum(Integer companyCd, Integer tenpoGroupNo, String openMonthStart, String openMonthEnd, int dispCntFrom, int dispCnt);

	/**
	 * 主キーで削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"raiten_douki_monthly_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_month = /*openMonth*/ ")
	@Arguments({"companyCd", "officeCd", "openMonth"})
	public int deleteById(Integer companyCd ,Integer officeCd ,String openMonth);

	/**
	 * 月別 来店動機集計を登録
	 * @param companyCd
	 * @param officeCd
	 * @param hanyouCd
	 * @param openDate
	 * @return
	 */
	@Sql(
		"INSERT INTO " +
			"raiten_douki_monthly_summary( " +
			"company_cd, office_cd, hanyou_cd, item_cd, open_month, item_name, " +
			"dsp_order, new_patient_disp_flag, car_insurance_new_disp_flag, " +
			"visit_count_new_disease, visit_count_cali_onew_disease, " +
			"reg_user, reg_date, upd_user, upd_date " +
			") " +
			"SELECT " +
				"a.*  " +
				",CASE WHEN a.new_patient_disp_flag = true THEN COALESCE(b.visit_count_new_disease, 0) else 0 end visit_count_new_disease " +
				",CASE WHEN a.car_insurance_new_disp_flag = true THEN COALESCE(c.visit_count_cali_onew_disease, 0) else 0 end visit_count_cali_onew_disease " +
				", 'system', current_timestamp, 'system', current_timestamp " +
			"FROM ( " +
			"SELECT " +
				"chm.company_cd  " +
				",ord.office_cd  " +
				",chm.hanyou_cd  " +
				",chm.item_cd " +
				",SubString(/*openMonth*/, 1, 6) as open_month " +
				",chm.item_name " +
				",ord.dsp_order " +
				",ord.new_patient_disp_flag " +
				",ord.car_insurance_new_disp_flag " +
			"FROM c_hanyou_mast chm " +
			"INNER JOIN office_raiten_doki ord " +
				"ON ord.company_cd = chm.company_cd " +
				"AND ord.hanyou_cd = chm.hanyou_cd " +
				"AND ord.item_cd = chm.item_cd " +
			"WHERE chm.company_cd = /*companyCd*/ " +
				"AND chm.hanyou_cd = '0000000001' " +
				"AND ord.office_cd = /*officeCd*/ " +
				"AND ord.dsp_flag = true " +
			") a  " +
			"LEFT JOIN ( " +
				"SELECT " +
					"a.kya_douki  " +
					",COUNT(1) AS visit_count_new_disease " +
				"FROM ( " +
					"SELECT " +
						"s.kya_douki " +
						",s.sal_kaiin_no " +
					"FROM sales s " +
					"WHERE s.kya_douki IS NOT NULL  " +
					"AND s.sal_open_date BETWEEN /*openDate*/ and /*endDate*/ " +
					"AND EXISTS ( " +
						//当月に来院された患者(ユニーク数)
						"SELECT 1 " +
						"FROM reservation r " +
						"WHERE r.company_cd = /*companyCd*/ " +
							"AND r.office_cd = /*officeCd*/ " +
							"AND s.sal_kaiin_no IS NOT NULL " +
							"AND r.company_cd = s.company_cd " +
							"AND r.sal_office_cd = s.office_cd " +
							"AND r.sal_term_id = s.sal_term_id " +
							"AND r.sales_no = s.sales_no " +
							"AND r.medical_detail_kbn = '1') " +
					"AND NOT EXISTS ( " +
						//返品元を除く
						"SELECT 1 " +
						"FROM sales sal " +
						"WHERE sal.company_cd = /*companyCd*/ " +
							"AND sal.office_cd = /*officeCd*/ " +
//							"AND sal.sal_open_date BETWEEN /*openDate*/ and /*endDate*/ " +
							"AND sal.company_cd = s.company_cd " +
							"AND sal.sal_returned_office_cd = s.office_cd " +
							"AND sal.sal_returned_term_id = s.sal_term_id " +
							"AND sal.sal_returned_resheet_no = s.sales_no) " +
					"AND COALESCE(sal_returned_resheet_no, 0) = 0 " +  //返品以外
					"AND sal_head_count > 0 " +  // 売掛金支払・チケット解約を除く
				"GROUP BY s.kya_douki, s.sal_kaiin_no) a " +
			"GROUP BY a.kya_douki " +
			") b " +
			"ON " +
			"b.kya_douki = a.item_cd " +
			"LEFT JOIN ( " +
					"SELECT " +
						"a.kya_douki " +
						",COUNT(1) AS visit_count_cali_onew_disease " +
					"FROM ( " +
						"SELECT " +
							"s.kya_douki " +
							",s.sal_kaiin_no " +
						"FROM sales s " +
						"WHERE s.kya_douki IS NOT NULL " +
						"AND s.sal_open_date BETWEEN /*openDate*/ and /*endDate*/ " +
						"AND EXISTS ( " +
							//当月に来院された患者(ユニーク数)
							"SELECT 1 " +
							"FROM sales_details sd " +
							"WHERE sd.company_cd = /*companyCd*/ " +
							"AND sd.office_cd = /*officeCd*/ " +
							"AND sad_open_date BETWEEN /*openDate*/ and /*endDate*/ " +
							"AND sd.company_cd = s.company_cd " +
							"AND sd.office_cd = s.office_cd " +
							"AND sd.sad_term_id = s.sal_term_id " +
							"AND sd.sales_no = s.sales_no " +
							"AND sd.medical_kbn = '3') " +
							"AND NOT EXISTS ( " +
							//返品元を除く
							"SELECT 1 " +
							"FROM sales sal " +
							"WHERE sal.company_cd = /*companyCd*/ " +
								"AND sal.office_cd = /*officeCd*/ " +
//								"AND sal.sal_open_date BETWEEN /*openDate*/ and /*endDate*/ " +
								"AND sal.company_cd = s.company_cd " +
								"AND sal.sal_returned_office_cd = s.office_cd " +
								"AND sal.sal_returned_term_id = s.sal_term_id " +
								"AND sal.sal_returned_resheet_no = s.sales_no) " +
						"AND COALESCE(sal_returned_resheet_no, 0) = 0 " +  //返品以外
						"AND sal_head_count > 0 " +  // 売掛金支払・チケット解約を除く
						"GROUP BY s.kya_douki, s.sal_kaiin_no) a " +
					"GROUP BY a.kya_douki " +
			") c " +
		"ON  " +
		"c.kya_douki = a.item_cd "
		)
	@Arguments({ "companyCd", "officeCd", "hanyouCd", "openMonth", "openDate", "endDate" })
	public int insertRaitenDoki(Integer companyCd, Integer officeCd, String hanyouCd, String openMonth, String openDate, String endDate);

	/**
	 * 月別 新患数 来店動機集計を取得
	 * @param companyCd
	 * @param officeCd
	 * @param hanyouCd
	 * @param openDate
	 * @return
	 */
	@Sql(
		"SELECT " +
			"a.*  " +
			",COALESCE(b.visit_count_new_disease, 0) as visitCountNewDisease " +
		"FROM ( " +
			"SELECT " +
				"chm.company_cd  " +
				",ord.office_cd  " +
				",chm.hanyou_cd  " +
				",chm.item_cd " +
				",SubString(/*openMonth*/, 1, 6) as open_month " +
				",chm.item_name " +
				",ord.dsp_order " +
				",ord.new_patient_disp_flag " +
				",ord.car_insurance_new_disp_flag " +
			"FROM c_hanyou_mast chm " +
			"INNER JOIN office_raiten_doki ord " +
				"ON ord.company_cd = chm.company_cd " +
				"AND ord.hanyou_cd = chm.hanyou_cd " +
				"AND ord.item_cd = chm.item_cd " +
			"WHERE chm.company_cd = /*companyCd*/ " +
				"AND chm.hanyou_cd = '0000000001' " +
				"AND ord.office_cd = /*officeCd*/ " +
				"AND ord.dsp_flag = true " +
				"AND ord.new_patient_disp_flag = true " +
			") a  " +
			"LEFT JOIN ( " +
				"SELECT item_cd , visit_count_new_disease " +
				"FROM raiten_douki_monthly_summary rdms " +
				"WHERE company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND hanyou_cd = '0000000001' " +
				"AND open_month = SubString(/*openMonth*/, 1, 6) " +
			") b " +
			"ON b.item_cd = a.item_cd " +
			"ORDER BY a.item_cd "
		)
	@Arguments({ "companyCd", "officeCd", "hanyouCd", "openMonth", "openDate", "endDate" })
	public List<RaitenDoukiMonthlySummaryDto> selectVisitCountNewDiseaseList(Integer companyCd, Integer officeCd, String hanyouCd, String openMonth, String openDate, String endDate);

	/**
	 * 月別 自賠責新規 来店動機集計を取得
	 * @param companyCd
	 * @param officeCd
	 * @param hanyouCd
	 * @param openDate
	 * @return
	 */
	@Sql(
		"SELECT " +
			"a.*  " +
			",COALESCE(b.visit_count_cali_onew_disease, 0) as visitCountCaliOnewDisease " +
		"FROM ( " +
			"SELECT " +
				"chm.company_cd  " +
				",ord.office_cd  " +
				",chm.hanyou_cd  " +
				",chm.item_cd " +
				",SubString(/*openMonth*/, 1, 6) as open_month " +
				",chm.item_name " +
				",ord.dsp_order " +
				",ord.new_patient_disp_flag " +
				",ord.car_insurance_new_disp_flag " +
			"FROM c_hanyou_mast chm " +
			"INNER JOIN office_raiten_doki ord " +
				"ON ord.company_cd = chm.company_cd " +
				"AND ord.hanyou_cd = chm.hanyou_cd " +
				"AND ord.item_cd = chm.item_cd " +
			"WHERE chm.company_cd = /*companyCd*/ " +
				"AND chm.hanyou_cd = '0000000001' " +
				"AND ord.office_cd = /*officeCd*/ " +
				"AND ord.dsp_flag = true " +
				"AND ord.car_insurance_new_disp_flag = true " +
			") a  " +
			"LEFT JOIN ( " +
				"SELECT " +
					"a.kya_douki " +
					",COUNT(1) AS visit_count_cali_onew_disease  " +
				"FROM ( " +
					"SELECT " +
						"s.kya_douki " +
						",s.sal_kaiin_no " +
					"FROM sales s " +
					"WHERE s.kya_douki IS NOT NULL " +
					"AND s.sal_open_date BETWEEN /*openDate*/ and /*endDate*/ " +
					"AND EXISTS ( " +
						//当月に来院された患者(ユニーク数)
						"SELECT 1 " +
						"FROM sales_details sd " +
						"WHERE sd.company_cd = /*companyCd*/ " +
						"AND sd.office_cd = /*officeCd*/ " +
						"AND sad_open_date BETWEEN /*openDate*/ and /*endDate*/ " +
						"AND sd.company_cd = s.company_cd " +
						"AND sd.office_cd = s.office_cd " +
						"AND sd.sad_term_id = s.sal_term_id " +
						"AND sd.sales_no = s.sales_no " +
						"AND sd.medical_kbn = '3') " +
						"AND NOT EXISTS ( " +
						//返品元を除く
						"SELECT 1 " +
						"FROM sales sal " +
						"WHERE sal.company_cd = /*companyCd*/ " +
							"AND sal.office_cd = /*officeCd*/ " +
							"AND sal.sal_open_date BETWEEN /*openDate*/ and /*endDate*/ " +
							"AND sal.company_cd = s.company_cd " +
							"AND sal.sal_returned_office_cd = s.office_cd " +
							"AND sal.sal_returned_term_id = s.sal_term_id " +
							"AND sal.sal_returned_resheet_no = s.sales_no) " +
					"AND COALESCE(sal_returned_resheet_no, 0) = 0 " +  //返品以外
					"AND sal_head_count > 0 " +  // 売掛金支払・チケット解約を除く
				"GROUP BY s.kya_douki, s.sal_kaiin_no) a " +
			"GROUP BY a.kya_douki " +
			") b " +
		"ON b.kya_douki = a.item_cd " +
		"ORDER BY a.item_cd "

		)
	@Arguments({ "companyCd", "officeCd", "hanyouCd", "openMonth", "openDate", "endDate" })
	public List<RaitenDoukiMonthlySummaryDto> selectVisitCountCaliOnewDiseaseList(Integer companyCd, Integer officeCd, String hanyouCd, String openMonth, String openDate, String endDate);

	/**
	 * 月別 新患数 来店動機名を取得
	 * @param companyCd
	 * @param officeCd
	 * @param hanyouCd
	 * @param date
	 * @return
	 */
	@Sql(
		"SELECT " +
			"rdms.item_name " +
		"FROM raiten_douki_monthly_summary rdms " +
		"WHERE rdms.company_cd = /*companyCd*/ " +
			"AND rdms.hanyou_cd = /*hanyouCd*/ " +
			"AND rdms.office_cd = /*officeCd*/ " +
			"AND rdms.new_patient_disp_flag = true " +
			"AND rdms.open_month = /*date*/ " +
			"ORDER BY rdms.item_cd "
		)
	@Arguments({ "companyCd", "officeCd", "hanyouCd", "date"})
	public List<RaitenDoukiMonthlySummaryDto> selectVisitCountNewDiseaseNameList(Integer companyCd, Integer officeCd, String hanyouCd, String date);

	/**
	 * 月別 自賠責新規 来店動機名を取得
	 * @param companyCd
	 * @param officeCd
	 * @param hanyouCd
	 * @param date
	 * @return
	 */
	@Sql(
		"SELECT " +
			"rdms.item_name " +
		"FROM raiten_douki_monthly_summary rdms " +
		"WHERE rdms.company_cd = /*companyCd*/ " +
			"AND rdms.hanyou_cd = /*hanyouCd*/ " +
			"AND rdms.office_cd = /*officeCd*/ " +
			"AND rdms.car_insurance_new_disp_flag = true " +
			"AND rdms.open_month = /*date*/ " +
			"ORDER BY rdms.item_cd "
		)
	@Arguments({ "companyCd", "officeCd", "hanyouCd", "date"})
	public List<RaitenDoukiMonthlySummaryDto> selectVisitCountCaliOnewDiseaseNameList(Integer companyCd, Integer officeCd, String hanyouCd, String date);

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param hanyouCd
	 * @param itemCd
	 * @param openMonth
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "hanyou_cd", "item_cd", "open_month" })
	public RaitenDoukiMonthlySummaryDto selectById(Integer companyCd, Integer officeCd, String hanyouCd, String itemCd,
			String openMonth);

	/**
	 * @param raitenDoukiMonthlySummaryDto
	 * @return
	 */
	public int insert(RaitenDoukiMonthlySummaryDto raitenDoukiMonthlySummaryDto);

	/**
	 * @param raitenDoukiMonthlySummaryDto
	 * @return
	 */
	public int update(RaitenDoukiMonthlySummaryDto raitenDoukiMonthlySummaryDto);

	/**
	 * @param raitenDoukiMonthlySummaryDto
	 * @return
	 */
	public int delete(RaitenDoukiMonthlySummaryDto raitenDoukiMonthlySummaryDto);

}
