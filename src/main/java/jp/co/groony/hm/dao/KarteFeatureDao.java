package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KarteFeatureDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * カルテ特徴情報 DAO
 * @author shirokawa
 */
@S2Dao(bean=KarteFeatureDto.class)
public interface KarteFeatureDao {

	/**
	 * @return
	 */
	public KarteFeatureDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param titleCategoryCd
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "reservation_cd",
			"title_category_cd" })
	public KarteFeatureDto selectById(Integer companyCd, Integer officeCd,
			String termId, Long reservationCd, Integer titleCategoryCd);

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
				"bdd.details_category_cd, " +
				"bdd.details_category_name, " +
				"bdd.details_dsp_order, " +
				// refs #7974 「Beauty診断」回答の初期値をサーバに問合せる
				"CASE WHEN (kf.company_cd IS NOT NULL OR k2.company_cd IS NOT NULL) " +
					"THEN true ELSE false END AS details_selected " +
				// "kf.company_cd IS NOT NULL AS details_selected " +
				// refs #7974 「Beauty診断」回答の初期値をサーバに問合せる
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
				"beauty_diagnosis_details bdd " +
			"ON " +
				"bdt.company_cd = bdd.company_cd " +
				"AND bdt.office_cd = bdd.office_cd " +
				"AND bdt.title_category_cd = bdd.title_category_cd " +
				"AND bdd.details_dsp_kbn = '" + HmConst.BEAUTY_DETAILS_USEKBN_01 + "' " +
			"LEFT JOIN " +
				"karte_feature kf " +
			"ON " +
				"k.company_cd = kf.company_cd " +
				"AND k.office_cd = kf.office_cd " +
				"AND k.term_id = kf.term_id " +
				"AND k.reservation_cd = kf.reservation_cd " +
				"AND bdt.title_category_cd = kf.title_category_cd " +
				"AND bdd.details_category_cd = kf.details_category_cd " +
			// refs #7974 「Beauty診断」回答の初期値をサーバに問合せる
			"LEFT JOIN(" +		// 条件１：該当カルテが新規扱いであること。（新規でない場合には顧客コードを空に）
				"SELECT DISTINCT r.company_cd, r.office_cd, r.term_id, r.reservation_cd, " +
					"CASE WHEN k.company_cd IS NULL THEN r.kaiin_no ELSE NULL END AS kaiin_no " +
				"FROM reservation r " +
				"LEFT JOIN karte_feature k USING(company_cd, office_cd, term_id, reservation_cd)" +
			")nk ON r.company_cd = nk.company_cd AND r.office_cd = nk.office_cd " +
				"AND r.term_id = nk.term_id AND r.reservation_cd = nk.reservation_cd " +
			"LEFT JOIN(" +		// 条件２：該当顧客の最近更新したカルテ特徴情報を使用する。
				"SELECT kf.company_cd, r.kaiin_no, kf.title_category_cd, kf.details_category_cd FROM(" +
					"SELECT kf.* FROM karte_feature kf JOIN(" +
						"SELECT kf.company_cd, kf.office_cd, kf.term_id, kf.reservation_cd, r.kaiin_no, " +
							"r.reservation_date, kf.upd_date " +
						"FROM karte_feature kf " +
						"JOIN (SELECT * FROM reservation WHERE kaiin_no = (" +
							"SELECT kaiin_no FROM reservation " +
							"WHERE company_cd = /*companyCd*/ AND office_cd = /*officeCd*/ " +
								"AND term_id = /*termId*/ AND reservation_cd = /*reservationCd*/ " +
						")) r USING(company_cd, office_cd, term_id, reservation_cd) " +
						"JOIN kokyaku k ON r.company_cd = k.company_cd AND r.kaiin_no = k.kya_kaiin_no " +
						"WHERE kf.company_cd = /*companyCd*/ AND kf.office_cd = /*officeCd*/ " +
						"GROUP BY kf.company_cd, kf.office_cd, kf.term_id, kf.reservation_cd, r.kaiin_no, " +
							"r.reservation_date, kf.upd_date " +
					//	"ORDER BY kf.upd_date DESC LIMIT 1" +
						"ORDER BY r.reservation_date DESC, kf.upd_date DESC LIMIT 1" + // 直近の意味合いを更新日で無く来店日を指す
					")lk USING(company_cd, office_cd, term_id, reservation_cd)" +
				")kf JOIN reservation r USING(company_cd, office_cd, term_id, reservation_cd)" +
			")k2 ON k2.company_cd = nk.company_cd AND k2.kaiin_no = nk.kaiin_no " +
				"AND k2.title_category_cd = bdt.title_category_cd AND k2.details_category_cd = bdd.details_category_cd " +
			// refs #7974 「Beauty診断」回答の初期値をサーバに問合せる
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND r.term_id = /*termId*/ " +
				"AND r.reservation_cd = /*reservationCd*/ " +
				"AND NOT r.delete_flag " +
			"ORDER BY " +
				"bdt.title_dsp_order ASC, bdd.details_dsp_order ASC ")
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd" })
	public List<KarteFeatureDto> selectKarteFeatureList(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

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
				"bdd.details_category_cd, " +
				"bdd.details_category_name " +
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
				"karte_feature kf " +
			"ON " +
				"k.company_cd = kf.company_cd " +
				"AND k.office_cd = kf.office_cd " +
				"AND k.term_id = kf.term_id " +
				"AND k.reservation_cd = kf.reservation_cd " +
				"AND bdt.title_category_cd = kf.title_category_cd " +
			"LEFT JOIN " +
				"beauty_diagnosis_details bdd " +
			"ON " +
				"bdt.company_cd = bdd.company_cd " +
				"AND bdt.office_cd = bdd.office_cd " +
				"AND bdt.title_category_cd = bdd.title_category_cd " +
				"AND bdd.details_dsp_kbn = '" + HmConst.BEAUTY_DETAILS_USEKBN_01 + "' " +
				"AND kf.details_category_cd = bdd.details_category_cd " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND r.term_id = /*termId*/ " +
				"AND r.reservation_cd = /*reservationCd*/ " +
				"AND NOT r.delete_flag " +
			"ORDER BY " +
				"bdt.title_dsp_order ASC")
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd" })
	public List<KarteFeatureDto> selectKarteFeatureDisp(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * @param karteFeatureDto
	 * @return
	 */
	public int insert(KarteFeatureDto karteFeatureDto);

	/**
	 * @param karteFeatureDto
	 * @return
	 */
	public int update(KarteFeatureDto karteFeatureDto);

	/**
	 * @param karteFeatureDto
	 * @return
	 */
	public int delete(KarteFeatureDto karteFeatureDto);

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
				"karte_feature " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND reservation_cd = /*reservationCd*/ ")
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd" })
	public int deleteByReservationCd(Integer companyCd, Integer officeCd, String termId, Long reservationCd);
}
