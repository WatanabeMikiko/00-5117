package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;

/**
 * Hmma02271リピート率集計Dao
 * 葉山一色様カスタマイズ
 * @author shirokawa
 */
@S2Dao(bean=Hmma02271RepeatRateDto.class)
public interface Hmma02271RepeatRateDao {

	/**
	 * Hmma02271リピート率集計一時テーブル作成
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 */
	@Sql(	"CREATE TEMPORARY TABLE hmma02271_repeat_rate_temp ( " +
				"company_cd integer NOT NULL, " +
				"office_cd integer NOT NULL, " +
				"reservation_date timestamp without time zone, " +
				"kaiin_no character varying(20), " +
				"kya_name character varying(100), " +
				"tantou_id character varying(30), " +
				"end_date timestamp without time zone, " +
				"CONSTRAINT hmma02271_repeat_rate_temp_pkey PRIMARY KEY (company_cd, office_cd, reservation_date, kaiin_no) " +
			") ")
	public int createHmma02271RepeatRateTemp();

	/**
	 * Hmma02271リピート率集計一時テーブル削除
	 */
	@Sql("DROP TABLE IF EXISTS hmma02271_repeat_rate_temp ")
	public void deleteHmma02271RepeatRateTemp();

	/**
	 * Hmma02271リピート率集計一時テーブルに新患インサート
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(	"INSERT INTO " +
				"hmma02271_repeat_rate_temp " +
			"SELECT DISTINCT ON(r.company_cd, r.office_cd, r.reservation_date, r.kaiin_no) " +
				"r.company_cd, " +
				"r.office_cd, " +
				"r.reservation_date, " +
				"r.kaiin_no, " +
				"r.kya_name, " +
				"first_value(r.tantou_id) OVER( " +
					"PARTITION BY r.reservation_date,r.kaiin_no " +
					"ORDER BY hu.tantou_non_priority_flag ASC, r.reservation_start_time ASC " +
				") AS tantou_id " +
			"FROM " +
				"reservation r " +
			"LEFT JOIN " +
				"hansoku_user hu " +
			"ON " +
				"r.company_cd = hu.company_cd " +
				"AND r.tantou_id = hu.ha_user_id " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND r.completed_flag " +
				"AND NOT r.delete_flag " +
				"AND r.medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' " +
				"AND extract(year from r.reservation_date) = /*year*/ " +
				"AND extract(month from r.reservation_date) = /*month*/ ")
	@Arguments({"companyCd", "officeCd", "year", "month"})
	public int insertHmma02271RepeatRateTempSinkan(Integer companyCd, Integer officeCd, int year,int month);

	/**
	 * Hmma02271リピート率集計一時テーブル全件取得
	 * @return
	 */
	@Sql("SELECT * FROM hmma02271_repeat_rate_temp ")
	public List<Hmma02271RepeatRateDto> selectHmma02271RepeatRateTempAll();

	/**
	 * Hmma02271リピート率集計一時テーブル集計終了年月日アップデート
	 * @param list
	 * @return
	 */
	@Sql(	"UPDATE " +
				"hmma02271_repeat_rate_temp " +
			"SET " +
				"end_date = /*endDate*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND reservation_date = /*reservationDate*/ " +
				"AND kaiin_no = /*kaiinNo*/ ")
	@Arguments({"companyCd", "officeCd", "reservationDate", "kaiinNo", "endDate"})
	public void updateHmma02271RepeatRateTempEndDate(Integer companyCd, Integer officeCd, Timestamp reservationDate, String kaiinNo, Timestamp endDate);

	/**
	 * Hmma02271リピート率集計一時テーブルから集計する
	 * @return
	 */
	@Sql(	"SELECT " +
				"sinkan.company_cd, " +
				"sinkan.office_cd, " +
				"sinkan.reservation_date, " +
				"sinkan.kaiin_no, " +
				"COALESCE(kya.kya_name, sinkan.kya_name) AS kya_name, " +
				"sinkan.tantou_id, " +
				"sinkan_tantou.ha_user_name AS tantou_name, " +
				"1 + COALESCE(sairai_cnt.cnt, 0) AS repeat_count, " +
				"last_tan.tantou_id AS last_tantou_id, " +
				"last_tan.ha_user_name AS last_tantou_name " +
			"FROM " +
				"hmma02271_repeat_rate_temp sinkan " +
			"LEFT JOIN " +
				"kokyaku kya " +
			"ON " +
				"kya.company_cd = /*companyCd*/ " +
				"AND sinkan.company_cd = kya.company_cd " +
				"AND sinkan.kaiin_no = kya.kya_kaiin_no " +
			"LEFT JOIN ( " +
				"SELECT DISTINCT " +
					"sinkan_huop.ha_user_id, " +
					"first_value(sinkan_huop.ha_user_name) OVER( " +
						"PARTITION BY sinkan_huop.ha_user_id " +
						"ORDER BY sinkan_huop.op_end_date DESC " +
					") AS ha_user_name " +
				"FROM " +
					"hansoku_user_of_period sinkan_huop " +
				"WHERE " +
					"sinkan_huop.company_cd = /*companyCd*/ " +
			") sinkan_tantou " +
			"ON " +
				"sinkan.tantou_id = sinkan_tantou.ha_user_id " +
			"LEFT JOIN ( " +
				"SELECT " +
					"cnt_sinkan.kaiin_no, " +
					"count(DISTINCT cnt_rsv.reservation_date) AS cnt " +
				"FROM " +
					"hmma02271_repeat_rate_temp cnt_sinkan " +
				"INNER JOIN " +
					"reservation cnt_rsv " +
				"ON " +
					"cnt_rsv.company_cd = /*companyCd*/ " +
					"AND cnt_sinkan.company_cd = cnt_rsv.company_cd " +
					"AND cnt_sinkan.office_cd = cnt_rsv.office_cd " +
					"AND cnt_sinkan.kaiin_no = cnt_rsv.kaiin_no " +
					"AND cnt_rsv.reservation_date BETWEEN (cnt_sinkan.reservation_date + interval '1 days') AND cnt_sinkan.end_date " +
					"AND cnt_rsv.completed_flag " +
					"AND NOT cnt_rsv.delete_flag " +
					"AND cnt_rsv.medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAIRAI + "' " +
				"GROUP BY " +
					"cnt_sinkan.kaiin_no " +
			") sairai_cnt " +
			"ON " +
				"sinkan.kaiin_no = sairai_cnt.kaiin_no " +
			"LEFT JOIN ( " +
				"SELECT " +
					"last_tantou.kaiin_no, " +
					"last_tantou.tantou_id, " +
					"last_tan_hu.ha_user_name " +
				"FROM ( " +
					"SELECT DISTINCT " +
						"tan_sinkan.kaiin_no, " +
						"first_value(tan_rsv.tantou_id) OVER( " +
							"PARTITION BY tan_sinkan.kaiin_no " +
							"ORDER BY tan_rsv.reservation_date DESC, tan_hu.tantou_non_priority_flag ASC, tan_rsv.reservation_start_time ASC " +
						") AS tantou_id " +
					"FROM " +
						"hmma02271_repeat_rate_temp tan_sinkan " +
					"INNER JOIN " +
						"reservation tan_rsv " +
					"ON " +
						"tan_rsv.company_cd = /*companyCd*/ " +
						"AND tan_sinkan.company_cd = tan_rsv.company_cd " +
						"AND tan_sinkan.office_cd = tan_rsv.office_cd " +
						"AND tan_sinkan.kaiin_no = tan_rsv.kaiin_no " +
						"AND tan_rsv.reservation_date BETWEEN tan_sinkan.reservation_date AND tan_sinkan.end_date " +
						"AND tan_rsv.completed_flag " +
						"AND NOT tan_rsv.delete_flag " +
						"AND tan_rsv.medical_detail_kbn IN ('" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "', '" + HmConst.MEDICAL_DETAIL_KUBUN_SAIRAI + "') " +
					"LEFT JOIN " +
						"hansoku_user tan_hu " +
					"ON " +
						"tan_hu.company_cd = /*companyCd*/ " +
						"AND tan_rsv.company_cd = tan_hu.company_cd " +
						"AND tan_rsv.tantou_id = tan_hu.ha_user_id " +
				") last_tantou " +
				"LEFT JOIN ( " +
					"SELECT DISTINCT " +
						"last_tan_huop.ha_user_id, " +
						"first_value(last_tan_huop.ha_user_name) OVER( " +
							"PARTITION BY last_tan_huop.ha_user_id " +
							"ORDER BY last_tan_huop.op_end_date DESC " +
						") AS ha_user_name " +
					"FROM " +
						"hansoku_user_of_period last_tan_huop " +
					"WHERE " +
						"last_tan_huop.company_cd = /*companyCd*/ " +
				") last_tan_hu " +
				"ON " +
					"last_tantou.tantou_id = last_tan_hu.ha_user_id " +
			") last_tan " +
			"ON " +
				"sinkan.kaiin_no = last_tan.kaiin_no " +
			"ORDER BY " +
				"sinkan.reservation_date ")
	@Arguments("companyCd")
	public List<Hmma02271RepeatRateDto> selectHmma02271RepeatRateTally(Integer companyCd);

}
