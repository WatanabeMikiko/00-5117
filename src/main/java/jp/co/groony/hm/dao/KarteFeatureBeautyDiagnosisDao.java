package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KarteFeatureBeautyDiagnosisDto;

/**
 * 電子カルテビューティー診断情報Dao
 * @author shirokawa
 */
@S2Dao(bean=KarteFeatureBeautyDiagnosisDto.class)
public interface KarteFeatureBeautyDiagnosisDao {

	/**
	 * @return
	 */
	public KarteFeatureBeautyDiagnosisDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param titleCategoryCd
	 * @param detailsCategoryCd
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "reservation_cd", "title_category_cd", "details_category_cd" })
	public KarteFeatureBeautyDiagnosisDto selectById(Integer companyCd, Integer officeCd, String termId,
			Long reservationCd, Integer titleCategoryCd, Integer detailsCategoryCd);

	/**
	 * 予約コードをキーに取得する。
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(
		"SELECT * " +
		"FROM karte_feature_beauty_diagnosis " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND term_id = /*termId*/ " +
		"AND reservation_cd = /*reservationCd*/ "
		)
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd" })
	public List<KarteFeatureBeautyDiagnosisDto> selectByReservationCd(Integer companyCd, Integer officeCd,
			String termId, Long reservationCd);

	/**
	 * カルテ特徴情報一覧取得（電子カルテアプリ送信用）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"bdt.title_category_cd, " +
				"bdt.title_category_name, " +
				"bdt.title_dsp_order, " +
				"bdt.title_kbn, " +
				"bdd.details_category_cd, " +
				"bdd.details_category_name, " +
				"bdd.details_dsp_order, " +
				"CASE bdt.title_kbn " +
					"WHEN '" + HmConst.BEAUTY_DETAILS_TITLEKBN_SINGLE + "' THEN COALESCE(kfbds2.details_selected, false) " +
					"WHEN '" + HmConst.BEAUTY_DETAILS_TITLEKBN_MULTIPLE + "' THEN COALESCE(kfbdm.details_selected, false) " +
					"ELSE false " +
				"END AS details_selected, " +
				"CASE bdt.title_kbn " +
					"WHEN '" + HmConst.BEAUTY_DETAILS_TITLEKBN_FREE + "' THEN kfbdf.details_text_free_answer " +
					" ELSE null " +
				"END AS details_text_free_answer " +
			"FROM " +
				"beauty_diagnosis_title bdt " +
			"LEFT JOIN " +
				"beauty_diagnosis_details bdd " +
			"ON " +
				"bdt.company_cd = bdd.company_cd " +
				"AND bdt.office_cd = bdd.office_cd " +
				"AND bdt.title_category_cd = bdd.title_category_cd " +
				"AND bdd.details_dsp_kbn = '" + HmConst.BEAUTY_DETAILS_USEKBN_01 + "' " +
				"AND NOT bdt.title_kbn = '" + HmConst.BEAUTY_DETAILS_TITLEKBN_FREE + "' " +
			"LEFT JOIN ( " +
				"SELECT DISTINCT " +
					"kfbds1.title_category_cd, " +
					"kfbds1.details_category_cd, " +
					"true AS details_selected " +
				"FROM ( " +
					"SELECT " +
						"kfbds.title_category_cd, " +
						"first_value(kfbds.details_category_cd) OVER(PARTITION BY kfbds.title_category_cd ORDER BY bdds.details_dsp_order) AS details_category_cd " +
					"FROM " +
						"reservation rs " +
					"LEFT JOIN " +
						"karte ks " +
					"ON " +
						"rs.company_cd =  ks.company_cd " +
						"AND rs.office_cd = ks.office_cd " +
						"AND rs.term_id =  ks.term_id " +
						"AND rs.reservation_cd = ks.reservation_cd " +
					"INNER JOIN " +
						"karte_feature_beauty_diagnosis kfbds " +
					"ON " +
						"ks.company_cd = kfbds.company_cd " +
						"AND ks.office_cd = kfbds.office_cd " +
						"AND ks.term_id = kfbds.term_id " +
						"AND ks.reservation_cd = kfbds.reservation_cd " +
					"INNER JOIN " +
						"beauty_diagnosis_title bdts " +
					"ON " +
						"bdts.company_cd = kfbds.company_cd " +
						"AND bdts.office_cd = kfbds.office_cd " +
						"AND bdts.title_category_cd = kfbds.title_category_cd " +
						"AND bdts.title_kbn = '" + HmConst.BEAUTY_DETAILS_TITLEKBN_SINGLE + "'" +
						"AND bdts.title_dsp_kbn = '" + HmConst.BEAUTY_TITLE_USEKBN_01 + "' " +
					"INNER JOIN " +
						"beauty_diagnosis_details bdds " +
					"ON " +
						"bdts.company_cd = bdds.company_cd " +
						"AND bdts.office_cd = bdds.office_cd " +
						"AND bdts.title_category_cd = bdds.title_category_cd " +
						"AND kfbds.details_category_cd = bdds.details_category_cd " +
						"AND bdds.details_dsp_kbn = '" + HmConst.BEAUTY_DETAILS_USEKBN_01 + "' " +
					"WHERE " +
						"rs.company_cd = /*companyCd*/ " +
						"AND rs.office_cd = /*officeCd*/ " +
						"AND rs.term_id = /*termId*/ " +
						"AND rs.reservation_cd = /*reservationCd*/ " +
						"AND NOT rs.delete_flag " +
				") kfbds1 " +
			") kfbds2 " +
			"ON " +
				"bdd.title_category_cd = kfbds2.title_category_cd " +
				"AND bdd.details_category_cd = kfbds2.details_category_cd " +
				"AND bdt.title_kbn = '" + HmConst.BEAUTY_DETAILS_TITLEKBN_SINGLE + "' " +
			"LEFT JOIN ( " +
				"SELECT " +
					"kfbdm.title_category_cd, " +
					"kfbdm.details_category_cd, " +
					"true AS details_selected " +
				"FROM " +
					"reservation rm " +
				"LEFT JOIN " +
					"karte km " +
				"ON " +
					"rm.company_cd =  km.company_cd " +
					"AND rm.office_cd = km.office_cd " +
					"AND rm.term_id =  km.term_id " +
					"AND rm.reservation_cd = km.reservation_cd " +
				"INNER JOIN " +
					"karte_feature_beauty_diagnosis kfbdm " +
				"ON " +
					"km.company_cd = kfbdm.company_cd " +
					"AND km.office_cd = kfbdm.office_cd " +
					"AND km.term_id = kfbdm.term_id " +
					"AND km.reservation_cd = kfbdm.reservation_cd " +
				"INNER JOIN " +
					"beauty_diagnosis_title bdtm " +
				"ON " +
					"bdtm.company_cd = kfbdm.company_cd " +
					"AND bdtm.office_cd = kfbdm.office_cd " +
					"AND bdtm.title_category_cd = kfbdm.title_category_cd " +
					"AND bdtm.title_kbn = '" + HmConst.BEAUTY_DETAILS_TITLEKBN_MULTIPLE + "' " +
					"AND bdtm.title_dsp_kbn = '" + HmConst.BEAUTY_TITLE_USEKBN_01 + "' " +
				"INNER JOIN " +
					"beauty_diagnosis_details bddm " +
				"ON " +
					"bdtm.company_cd = bddm.company_cd " +
					"AND bdtm.office_cd = bddm.office_cd " +
					"AND bdtm.title_category_cd = bddm.title_category_cd " +
					"AND kfbdm.details_category_cd = bddm.details_category_cd " +
					"AND bddm.details_dsp_kbn = '" + HmConst.BEAUTY_DETAILS_USEKBN_01 + "' " +
				"WHERE " +
					"rm.company_cd = /*companyCd*/ " +
					"AND rm.office_cd = /*officeCd*/ " +
					"AND rm.term_id = /*termId*/ " +
					"AND rm.reservation_cd = /*reservationCd*/ " +
					"AND NOT rm.delete_flag " +
			") kfbdm " +
			"ON " +
				"bdd.title_category_cd = kfbdm.title_category_cd " +
				"AND bdd.details_category_cd = kfbdm.details_category_cd " +
				"AND bdt.title_kbn = '" + HmConst.BEAUTY_DETAILS_TITLEKBN_MULTIPLE + "' " +
			"LEFT JOIN ( " +
				"SELECT " +
					"kfbdf.title_category_cd, " +
					"kfbdf.details_text_free_answer " +
				"FROM " +
					"reservation rf " +
				"LEFT JOIN " +
					"karte kf " +
				"ON " +
					"rf.company_cd = kf.company_cd " +
					"AND rf.office_cd = kf.office_cd " +
					"AND rf.term_id =  kf.term_id " +
					"AND rf.reservation_cd = kf.reservation_cd " +
				"INNER JOIN " +
					"karte_feature_beauty_diagnosis kfbdf " +
				"ON " +
					"kf.company_cd = kfbdf.company_cd " +
					"AND kf.office_cd = kfbdf.office_cd " +
					"AND kf.term_id = kfbdf.term_id " +
					"AND kf.reservation_cd = kfbdf.reservation_cd " +
					"AND kfbdf.details_category_cd = 0 " +
				"INNER JOIN " +
					"beauty_diagnosis_title bdtf " +
				"ON " +
					"bdtf.company_cd = kfbdf.company_cd " +
					"AND bdtf.office_cd = kfbdf.office_cd " +
					"AND bdtf.title_category_cd = kfbdf.title_category_cd " +
					"AND bdtf.title_kbn = '" + HmConst.BEAUTY_DETAILS_TITLEKBN_FREE + "' " +
					"AND bdtf.title_dsp_kbn = '" + HmConst.BEAUTY_TITLE_USEKBN_01 + "' " +
				"WHERE " +
					"rf.company_cd = /*companyCd*/ " +
					"AND rf.office_cd = /*officeCd*/ " +
					"AND rf.term_id = /*termId*/ " +
					"AND rf.reservation_cd = /*reservationCd*/ " +
					"AND NOT rf.delete_flag " +
			") kfbdf " +
			"ON " +
				"bdt.title_category_cd = kfbdf.title_category_cd " +
				"AND bdt.title_kbn = '" + HmConst.BEAUTY_DETAILS_TITLEKBN_FREE + "' " +
			"WHERE " +
				"bdt.company_cd = /*companyCd*/ " +
				"AND bdt.office_cd = /*officeCd*/ " +
				"AND bdt.title_dsp_kbn = '" + HmConst.BEAUTY_TITLE_USEKBN_01 + "' " +
			"ORDER BY " +
				"bdt.title_dsp_order ASC, bdd.details_dsp_order ASC ")
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd" })
	public List<KarteFeatureBeautyDiagnosisDto> selectKarteFeatureBeautyDiagnosisList(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * カルテ特徴情報一覧取得（表示用）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"bdt.title_category_cd, " +
				"bdt.title_category_name, " +
				"bdt.title_dsp_order, " +
				"bdt.title_kbn, " +
				"kfbd.details_category_cd, " +
				"bdd.details_category_name, " +
				"bdd.details_dsp_order, " +
				"kfbd.details_text_free_answer " +
			"FROM " +
				"reservation r " +
			"LEFT JOIN " +
				"karte k " +
			"ON " +
				"r.company_cd =  k.company_cd " +
				"AND r.office_cd = k.office_cd " +
				"AND r.term_id =  k.term_id " +
				"AND r.reservation_cd =  k.reservation_cd " +
			"INNER JOIN " +
				"beauty_diagnosis_title bdt " +
			"ON " +
				"r.company_cd = bdt.company_cd " +
				"AND r.office_cd = bdt.office_cd " +
				"AND bdt.title_dsp_kbn = '" + HmConst.BEAUTY_TITLE_USEKBN_01 + "' " +
			"LEFT JOIN " +
				"karte_feature_beauty_diagnosis kfbd " +
			"ON " +
				"k.company_cd = kfbd.company_cd " +
				"AND k.office_cd = kfbd.office_cd " +
				"AND k.term_id = kfbd.term_id " +
				"AND k.reservation_cd = kfbd.reservation_cd " +
				"AND bdt.title_category_cd = kfbd.title_category_cd " +
			"LEFT JOIN " +
				"beauty_diagnosis_details bdd " +
			"ON " +
				"bdt.company_cd = bdd.company_cd " +
				"AND bdt.office_cd = bdd.office_cd " +
				"AND bdt.title_category_cd = bdd.title_category_cd " +
				"AND bdd.details_dsp_kbn = '" + HmConst.BEAUTY_DETAILS_USEKBN_01 + "' " +
				"AND kfbd.details_category_cd = bdd.details_category_cd " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND r.term_id = /*termId*/ " +
				"AND r.reservation_cd = /*reservationCd*/ " +
				"AND NOT r.delete_flag " +
			"ORDER BY " +
				"bdt.title_dsp_order ASC, details_dsp_order ASC ")
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd" })
	public List<KarteFeatureBeautyDiagnosisDto> selectKarteFeatureBeautyDiagnosisDispList(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * @param karteFeatureBeautyDiagnosisDto
	 * @return
	 */
	public int insert(KarteFeatureBeautyDiagnosisDto karteFeatureBeautyDiagnosisDto);

	/**
	 * @param karteFeatureBeautyDiagnosisDto
	 * @return
	 */
	public int update(KarteFeatureBeautyDiagnosisDto karteFeatureBeautyDiagnosisDto);

	/**
	 * @param karteFeatureBeautyDiagnosisDto
	 * @return
	 */
	public int delete(KarteFeatureBeautyDiagnosisDto karteFeatureBeautyDiagnosisDto);

	/**
	 * 予約コードで削除
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"karte_feature_beauty_diagnosis " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND reservation_cd = /*reservationCd*/ ")
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd" })
	public int deleteByReservationCd(Integer companyCd, Integer officeCd, String termId, Long reservationCd);
	
	
	/**
	 * 
	 * @param companyCd
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	@Sql(	"select count(*) from  "
			+ "(select  "
			+ "r.reservation_cd , "
			+ "k.kya_kaiin_no , "
			+ "coalesce(string_agg(distinct(o.office_cd)::text,'/'),'') as officeCds,   "
			+ "coalesce(string_agg(distinct(o.of_name)::text,'/'),'') as officeNames,  "
			+ "to_char(r.reservation_date,'DD-MM-YYYY') as reservation_date , "
			+ "k.kokyaku_cd , "
			+ "k.kya_name "
			+ "from  "
			+ "reservation r "
			+ "inner join kokyaku k on k.kya_kaiin_no = r.kaiin_no and r.company_cd = k.company_cd  "
			+ "left join office o on o.office_cd = r.office_cd "
			+ "inner JOIN karte_feature_beauty_diagnosis kfbd					 "
			+ "ON r.company_cd = kfbd.company_cd 				 "
			+ "AND r.office_cd = kfbd.office_cd 				 "
			+ "AND r.term_id = kfbd.term_id 				 "
			+ "AND r.reservation_cd = kfbd.reservation_cd 				 "
			+ "AND NOT r.delete_flag "
			+ "and kfbd.company_cd = /*companyCd*/  and not r.delete_flag AND DATE_TRUNC('day', kfbd.upd_date) BETWEEN /*fromDate*/ AND /*toDate*/ "
			+ "group by r.reservation_cd, k.kokyaku_cd , r.reservation_date,r.company_cd,r.term_id,r.office_cd ) as aa"
			)
	@Arguments({"companyCd", "fromDate", "toDate"})
	public int getAllKokyakuDiagnosisAnswerCount(Integer companyCd, String fromDate, String toDate);
	
	

}
