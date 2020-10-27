/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 来店動機反響分析Dao
 * @author hyamada
 *
 */
@S2Dao(bean=RaitenDokiHankyoBunsekiDto.class)
public interface RaitenDokiHankyoBunsekiDao {

	/**
	 * 期間来店動機抽出SQL
	 */
	public static String RAITEN_DOKI_KOKYAKU_QUERY =
		" SELECT " +
		"   k.company_cd " +
		"   , k.kokyaku_cd " +
		"   , k.kya_kaiin_no " +
		"   , k.kya_douki " +
		"   , k.kya_douki_date  " +
		" FROM " +
		"   kokyaku k  " +
		" WHERE " +
		"   NOT k.kya_douki IS NULL  " +
		"   AND k.company_cd = /*companyCd*/  " +
		"   AND tochar(k.kya_douki_date, 'yyyy-MM-dd') >= /*analyzeSta*/  " +
		"   AND tochar(k.kya_douki_date, 'yyyy-MM-dd') <= /*analyzeEnd*/ ";

	/**
	 * 反響数取得クエリ
	 */
	public static final String HANKYO_COUNT_QUERY =
		" SELECT " +
		"   k.company_cd " +
		"   , k.kya_douki " +
		"   , COUNT(k.kokyaku_cd) AS cnt  " +
		" FROM " +
		"   (  " +
		RAITEN_DOKI_KOKYAKU_QUERY +
		"   ) k  " +
		"       /*IF isKokyakuOffice */ " +
		"       INNER JOIN tenpo_group_mapping tgm ON " +
		"          k.company_cd = tgm.company_cd " +
		"       AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
		"       INNER JOIN kokyaku_office_mapping kom ON " +
		"        k.company_cd = kom.company_cd " +
		"       AND k.kokyaku_cd = kom.kokyaku_cd " +
		"       AND kom.office_cd = tgm.office_cd " +
		"       /*END*/" +
		" GROUP BY " +
		"   k.company_cd " +
		"   , k.kya_douki ";

	/**
	 * 予約数取得クエリ
	 */
	public static final String RESERVATION_COUNT_QUERY =
		"     SELECT " +
		"       rcnt.company_cd " +
		"       , rcnt.kya_douki " +
		"       , COUNT(rcnt.kokyaku_cd) AS reservation_cnt  " +
		"     FROM " +
		"       (  " +
		"         SELECT DISTINCT " +
		"           k.company_cd " +
		"           , k.kya_douki " +
		"           , r.office_cd " +
		"           , k.kokyaku_cd  " +
		"         FROM " +
		"           (  " +
		RAITEN_DOKI_KOKYAKU_QUERY +
		"           ) k  " +
		"           LEFT OUTER JOIN (  " +
		"             SELECT " +
		"               r.company_cd " +
		"               , r.office_cd " +
		"               , r.kaiin_no " +
		"               , MIN(r.reservation_date)  " +
		"             FROM " +
		"               reservation r  " +
		"             WHERE " +
		"               r.company_cd = /*companyCd*/  " +
		"               AND tochar(r.reservation_date, 'yyyy-MM-dd') >= /*analyzeSta*/  " +
		"               AND tochar(r.reservation_date, 'yyyy-MM-dd') <= /*analyzeEnd*/ " +
		"             GROUP BY " +
		"               r.company_cd " +
		"              , r.office_cd " +
		"              , r.kaiin_no " +
		"           ) r  " +
		"             ON k.company_cd = r.company_cd  " +
		"             AND k.kya_kaiin_no = r.kaiin_no  " +
		"       ) rcnt " +
		"       /*IF isKokyakuOffice */ " +
		"       INNER JOIN kokyaku_office_mapping kom ON " +
		"        rcnt.company_cd = kom.company_cd " +
		"       AND rcnt.kokyaku_cd = kom.kokyaku_cd " +
		"       AND rcnt.office_cd = kom.office_cd " +
		"       /*END*/" +
		"     WHERE " +
		"       NOT rcnt.office_cd IS NULL  " +
		"       AND EXISTS (  " +
		"         SELECT " +
		"           'X'  " +
		"         FROM " +
		"           tenpo_group_mapping tgm  " +
		"         WHERE " +
		"           rcnt.company_cd = tgm.company_cd  " +
		"           AND rcnt.office_cd = tgm.office_cd  " +
		"           AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
		"       )  " +
		"     GROUP BY " +
		"       rcnt.company_cd " +
		"       , rcnt.kya_douki ";

	/**
	 * 実来店数取得クエリ
	 */
	public static final String SALES_COUNT_QUERY =
		" SELECT " +
		"     scnt.company_cd " +
		"   , scnt.kya_douki " +
		"   , SUM(scnt.sal_sale_proceeds) AS sales_proceeds " +
		"   , COUNT(scnt.kokyaku_cd) AS cnt  " +
		" FROM " +
		"   (  " +
		"     SELECT  " +
		"       k.company_cd " +
		"       , k.kya_douki " +
		"       , r.office_cd " +
		"       , k.kokyaku_cd " +
		"       , r.sal_sale_proceeds  " +
		"     FROM " +
		"       (  " +
		RAITEN_DOKI_KOKYAKU_QUERY +
		"       ) k  " +
		"       LEFT OUTER JOIN (  " +
		"         SELECT " +
		"           r.company_cd " +
		"           , r.office_cd " +
		"           , r.kaiin_no " +
		"           ,CASE WHEN /*isZeinuki*/ THEN s.sal_sale_proceeds - s.sal_consumption_tax " +
		"           ELSE s.sal_sale_proceeds " +
		"           END sal_sale_proceeds " +
		"         FROM " +
		"           reservation r  " +
		"         LEFT OUTER JOIN sales s  " +
		"             ON r.company_cd = s.company_cd  " +
		"             AND r.sal_office_cd = s.office_cd  " +
		"             AND r.sal_term_id = s.sal_term_id  " +
		"             AND r.sales_no = s.sales_no  " +
		"         WHERE " +
		"			r.company_cd = /*companyCd*/ " +
		"           AND r.reservation_start_time = (  " +
		"             SELECT " +
		"               MIN(reservation_start_time)  " +
		"             FROM " +
		"               reservation tmp  " +
		"             WHERE " +
		"               r.company_cd = tmp.company_cd  " +
		"               AND r.office_cd = tmp.office_cd  " +
		"               AND r.kaiin_no = tmp.kaiin_no  " +
		"               AND tmp.company_cd = /*companyCd*/  " +
		"               AND tochar(tmp.reservation_date, 'yyyy-MM-dd') >= /*analyzeSta*/  " +
		"               AND tochar(tmp.reservation_date, 'yyyy-MM-dd') <= /*analyzeEnd*/  " +
		"               AND tmp.completed_flag = true " +
		"           )  " +
		"         ORDER BY " +
		"           r.company_cd " +
		"           , r.office_cd " +
		"           , r.kaiin_no " +
		"       ) r  " +
		"         ON k.company_cd = r.company_cd  " +
		"         AND k.kya_kaiin_no = r.kaiin_no " +
		"   ) scnt  " +
		"       /*IF isKokyakuOffice */ " +
		"       INNER JOIN kokyaku_office_mapping kom ON " +
		"        scnt.company_cd = kom.company_cd " +
		"       AND scnt.kokyaku_cd = kom.kokyaku_cd " +
		"       AND scnt.office_cd = kom.office_cd " +
		"       /*END*/" +
		" WHERE " +
		"   NOT scnt.office_cd IS NULL  " +
		"   AND EXISTS (  " +
		"     SELECT " +
		"       'X'  " +
		"     FROM " +
		"       tenpo_group_mapping tgm  " +
		"     WHERE " +
		"       scnt.company_cd = tgm.company_cd  " +
		"       AND scnt.office_cd = tgm.office_cd  " +
		"       AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
		"   )  " +
		" GROUP BY " +
		"   scnt.company_cd " +
		"   , scnt.kya_douki ";

	/**
	 * 契約数取得クエリ
	 */
	public static final String KEIYAKU_COUNT_QUERY =
		" SELECT " +
		"     kcnt.company_cd " +
		"   , kcnt.kya_douki " +
		"   , SUM(kcnt.sal_sale_proceeds) AS sales_proceeds " +
		"   , COUNT(kcnt.kokyaku_cd) AS cnt  " +
		" FROM " +
		"   (  " +
		"     SELECT  " +
		"       k.company_cd " +
		"       , k.kya_douki " +
		"       , r.office_cd " +
		"       , k.kokyaku_cd " +
		"       , r.sal_sale_proceeds  " +
		"     FROM " +
		"       (  " +
		RAITEN_DOKI_KOKYAKU_QUERY +
		"       ) k  " +
		"       LEFT OUTER JOIN (  " +
		"         SELECT " +
		"             r.company_cd " +
		" 		   ,r.office_cd " +
		" 		   ,r.kaiin_no " +
		"          ,CASE WHEN /*isZeinuki*/ THEN COALESCE(SUM(sd.sad_sale_proceeds), 0) - COALESCE(SUM(sdt.consumption_tax), 0) " +
		"           ELSE SUM(sd.sad_sale_proceeds) " +
		"           END sal_sale_proceeds " +
		"         FROM " +
		"           reservation r  " +
		" 		LEFT OUTER JOIN sales s ON " +
		" 		  r.company_cd = s.company_cd " +
		" 		AND r.sal_office_cd = s.office_cd " +
		" 		AND r.sal_term_id = s.sal_term_id " +
		" 		AND r.sales_no = s.sales_no " +
		" 		INNER JOIN sales_details sd ON  " +
		" 		 s.company_cd = sd.company_cd " +
		" 		 AND s.office_cd = sd.office_cd " +
		" 		 AND s.sal_term_id = sd.sad_term_id " +
		" 		 AND s.sales_no = sd.sales_no " +
		" 		 AND sd.sad_ticket_kbn IN ('" + HmConst.GDS_TICKET_KBN_COURSE_TICKET + "', '" + HmConst.GDS_TICKET_KBN_CHARGE_TICKET + "') " +
		"       INNER JOIN sales_details_tax sdt  ON " +
		"         sd.company_cd = sdt.company_cd " +
		"       AND sd.office_cd = sdt.office_cd " +
		"       AND sd.sad_term_id = sdt.term_id " +
		"       AND sd.sales_no = sdt.sales_no " +
		"       AND sd.sales_details_no = sdt.sales_details_no " +
		" 		WHERE " +
		"			r.company_cd = /*companyCd*/ " +
		"           AND r.reservation_start_time = ( " +
		" 		  	SELECT MIN(reservation_start_time) FROM reservation tmp " +
		" 			WHERE " +
		" 			  r.company_cd = tmp.company_cd " +
		" 			AND r.office_cd = tmp.office_cd " +
		" 			AND r.kaiin_no = tmp.kaiin_no " +
		" 			AND tmp.company_cd = /*companyCd*/  " +
		"             AND tochar(tmp.reservation_date, 'yyyy-MM-dd') >= /*analyzeSta*/  " +
		"             AND tochar(tmp.reservation_date, 'yyyy-MM-dd') <= /*analyzeEnd*/  " +
		" 		    AND tmp.completed_flag = true " +
		" 		  ) " +
		" 		  GROUP BY " +
		" 		  r.company_cd " +
		" 		   ,r.office_cd " +
		" 		   ,r.kaiin_no " +
		"       ) r  " +
		"         ON k.company_cd = r.company_cd  " +
		"         AND k.kya_kaiin_no = r.kaiin_no " +
		"   ) kcnt  " +
		"       /*IF isKokyakuOffice */ " +
		"       INNER JOIN kokyaku_office_mapping kom ON " +
		"        kcnt.company_cd = kom.company_cd " +
		"       AND kcnt.kokyaku_cd = kom.kokyaku_cd " +
		"       AND kcnt.office_cd = kom.office_cd " +
		"       /*END*/" +
		" WHERE " +
		"   NOT kcnt.office_cd IS NULL  " +
		"   AND EXISTS (  " +
		"     SELECT " +
		"       'X'  " +
		"     FROM " +
		"       tenpo_group_mapping tgm  " +
		"     WHERE " +
		"       kcnt.company_cd = tgm.company_cd  " +
		"       AND kcnt.office_cd = tgm.office_cd  " +
		"       AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
		"   )  " +
		" GROUP BY " +
		"   kcnt.company_cd " +
		"   , kcnt.kya_douki " ;

	/**
	 * リストを取得する
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param analyzeSta
	 * @param analyzeEnd
	 * @param raitenDokiGroupCd
	 * @param isZeinuki
	 * @param isKokyakuOffice
	 * @return
	 */
	@Sql(
			" SELECT " +
			"     chm.item_name AS raitenDokiName " +
			"   , rdg.raiten_doki_group_nm AS raitenDokiGroupName " +
			"   , COALESCE( hankyo.cnt , 0 ) AS hankyoCount " +
			"   , COALESCE( rcnt.reservation_cnt , 0 ) AS reservationCount  " +
			"   , COALESCE( scnt.cnt , 0 ) AS raitenCount  " +
			"   , COALESCE( scnt.sales_proceeds , 0 ) AS firstTotalSales  " +
			"   , COALESCE( kcnt.cnt , 0 ) AS keiyakuCount  " +
			"   , COALESCE( kcnt.sales_proceeds , 0 ) AS firstKeiyakuTotalSales  " +
			" FROM " +
			"   (  " +
			"     SELECT DISTINCT " +
			"       k.company_cd " +
			"       , k.kya_douki  " +
			"     FROM " +
			"       kokyaku k  " +
			"     INNER JOIN (" +
			"       SELECT " +
			"         company_cd " +
			"        ,item_cd " +
			"       FROM " +
			"         office_raiten_doki ord " +
			"       WHERE " +
			"         ord.hanyou_cd = '" + HmConst.HCD_RAITEN_CD + "' " +
			"       AND dsp_flag = true " +
			"       AND EXISTS ( " +
			"          SELECT " +
			"            'X'  " +
			"          FROM " +
			"            tenpo_group_mapping tgm  " +
			"          WHERE " +
			"            ord.company_cd = tgm.company_cd  " +
			"          AND ord.office_cd = tgm.office_cd  " +
			"          AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"       )  " +
			"     ) ord ON " +
			"       k.company_cd = ord.company_cd " +
			"     AND k.kya_douki = ord.item_cd " +
			"     WHERE " +
			"       NOT k.kya_douki IS NULL  " +
			"       AND k.company_cd = /*companyCd*/  " +
			"       AND tochar(k.kya_douki_date, 'yyyy-MM-dd') >= /*analyzeSta*/  " +
			"       AND tochar(k.kya_douki_date, 'yyyy-MM-dd') <= /*analyzeEnd*/ " +
			"   ) k  " +
			// 反響数
			"   LEFT OUTER JOIN (  " +
			HANKYO_COUNT_QUERY +
			"   ) hankyo  " +
			"     ON k.company_cd = hankyo.company_cd  " +
			"     AND k.kya_douki = hankyo.kya_douki " +
			// 予約数
			"   LEFT OUTER JOIN (  " +
			RESERVATION_COUNT_QUERY +
			"   ) rcnt  " +
			"     ON k.company_cd = rcnt.company_cd  " +
			"     AND k.kya_douki = rcnt.kya_douki " +
			// 実来店数
			"   LEFT OUTER JOIN (  " +
			SALES_COUNT_QUERY +
			"   ) scnt  " +
			"     ON k.company_cd = scnt.company_cd  " +
			"     AND k.kya_douki = scnt.kya_douki " +
			// 契約数
			"   LEFT OUTER JOIN (  " +
			KEIYAKU_COUNT_QUERY +
			"   ) kcnt  " +
			"     ON k.company_cd = kcnt.company_cd  " +
			"     AND k.kya_douki = kcnt.kya_douki " +

			" LEFT OUTER JOIN c_hanyou_mast chm ON " +
			"  k.company_cd = chm.company_cd " +
			" AND chm.hanyou_cd = '" +  HmConst.HCD_RAITEN_CD + "' " +
			" AND k.kya_douki = chm.item_cd " +
			" LEFT OUTER JOIN raiten_doki_group_mapping rdgm ON " +
			"  chm.company_cd = rdgm.company_cd " +
			" AND chm.hanyou_cd = rdgm.hanyou_cd " +
			" AND chm.item_cd = rdgm.item_cd " +
			" LEFT OUTER JOIN raiten_doki_group rdg ON " +
			"  rdgm.company_cd = rdg.company_cd " +
			" AND rdgm.raiten_doki_group_cd = rdg.raiten_doki_group_cd " +
			"/*IF raitenDokiGroupCd != null */" +
			" WHERE " +
			"   rdgm.raiten_doki_group_cd = /*raitenDokiGroupCd*/ " +
			"/*END*/" +
			" ORDER BY  " +
			"  rdg.dsp_order ASC, chm.dsp_order ASC ")
	@Arguments({ "companyCd", "tenpoGroupNo", "analyzeSta", "analyzeEnd", "raitenDokiGroupCd", "isZeinuki", "isKokyakuOffice" })
	public List<RaitenDokiHankyoBunsekiDto> selectList(
			Integer companyCd, Integer tenpoGroupNo, String analyzeSta, String analyzeEnd
			,Integer raitenDokiGroupCd, boolean isZeinuki, boolean isKokyakuOffice);
}
