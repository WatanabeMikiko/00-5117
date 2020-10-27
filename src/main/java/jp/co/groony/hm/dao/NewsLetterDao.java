/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.NewsLetterDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author shirokawa
 *
 */
@S2Dao(bean=NewsLetterDto.class)
public interface NewsLetterDao {

	/**
	 * @return
	 */
	public List<NewsLetterDto> selectAll();

	/**
	 * @param companyCd
	 * @param rfgCd
	 * @param nlNo
	 * @param tenpoGroupNo
	 * @return
	 */
	@Arguments( { "company_cd", "tenpo_group_no", "rfg_cd", "nl_no"})
	public NewsLetterDto selectById(Integer companyCd, Integer tenpoGroupNo, Integer rfgCd,
			Integer nlNo);

	/**
	 * 会社コード、RFMグループ検索
	 * @return
	 */
	@Sql("SELECT *," +
		 "GET_ITEM_NAME('0000000064'/* HmConst.HCD_NEWS_LETTER_SEND_KBN*/, nl_send_kbn) AS nlSendKbnDsp " +
		 "FROM news_letter " +
		 "WHERE company_cd = /*companyCd*/ AND rfg_cd = /*rfgCd*/ AND tenpo_group_no = /*tenpoGroupNo*/")
	@Arguments( { "companyCd" , "tenpoGroupNo" , "rfgCd" })
	public List<NewsLetterDto> selectByCompanyCdTenpoGroupNoRfgCd(Integer companyCd, Integer tenpoGroupNo, Integer rfgCd);
	
	/**
	 * 指定期間に配信予定のニュースレターを取得する
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param staTs
	 * @param endTs
	 * @param thisMonth
	 * @param monthAstride
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM ( " +
				"SELECT " +
					"nl.*, " +
					"/*IF !monthAstride*/ " +
					"to_timestamp(to_char(cast(/*staTs*/ As date),'YYYY-MM') || '-' || nl.nl_send_day , 'YYYY-MM-DD') " +
					"--ELSE " +
					"CASE WHEN cast(nl.nl_send_day AS integer) >= cast(to_char(cast(/*staTs*/ As date),'DD') AS integer) THEN " +
						"to_date(to_char(cast(/*staTs*/ As date),'YYYY-MM') || '-' || nl.nl_send_day , 'YYYY-MM-DD') " +
					"ELSE " +
						"to_date(to_char(cast(/*endTs*/ As date),'YYYY-MM') || '-' || nl.nl_send_day , 'YYYY-MM-DD') " +
					"END " +
					"/*END*/ AS nl_send_date " +
				"FROM ( " +
					"SELECT " +
						"nl1.*, " +
						"CASE " +
							"WHEN nl1.nl_send_kbn = '1' THEN true " +
							"WHEN nl1.nl_send_kbn = '2' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 3 = 1 THEN true " +
							"WHEN nl1.nl_send_kbn = '3' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 6 = 1 THEN true " +
							"ELSE false " +
						"END AS nl_send_jan_flg, " +
						"CASE " +
							"WHEN nl1.nl_send_kbn = '1' THEN true " +
							"WHEN nl1.nl_send_kbn = '2' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 3 = 2 THEN true " +
							"WHEN nl1.nl_send_kbn = '3' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 6 = 2 THEN true " +
							"ELSE false " +
						"END AS nl_send_feb_flg, " +
						"CASE " +
							"WHEN nl1.nl_send_kbn = '1' THEN true " +
							"WHEN nl1.nl_send_kbn = '2' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 3 = 0 THEN true " +
							"WHEN nl1.nl_send_kbn = '3' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 6 = 3 THEN true " +
							"ELSE false " +
						"END AS nl_send_mar_flg, " +
						"CASE " +
							"WHEN nl1.nl_send_kbn = '1' THEN true " +
							"WHEN nl1.nl_send_kbn = '2' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 3 = 1 THEN true " +
							"WHEN nl1.nl_send_kbn = '3' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 6 = 4 THEN true " +
							"ELSE false " +
						"END AS nl_send_apr_flg, " +
						"CASE " +
							"WHEN nl1.nl_send_kbn = '1' THEN true " +
							"WHEN nl1.nl_send_kbn = '2' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 3 = 2 THEN true " +
							"WHEN nl1.nl_send_kbn = '3' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 6 = 5 THEN true " +
							"ELSE false " +
						"END AS nl_send_may_flg, " +
						"CASE " +
							"WHEN nl1.nl_send_kbn = '1' THEN true " +
							"WHEN nl1.nl_send_kbn = '2' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 3 = 0 THEN true " +
							"WHEN nl1.nl_send_kbn = '3' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 6 = 0 THEN true " +
							"ELSE false " +
						"END AS nl_send_jun_flg, " +
						"CASE " +
							"WHEN nl1.nl_send_kbn = '1' THEN true " +
							"WHEN nl1.nl_send_kbn = '2' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 3 = 1 THEN true " +
							"WHEN nl1.nl_send_kbn = '3' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 6 = 1 THEN true " +
							"ELSE false " +
						"END AS nl_send_jul_flg," +
						"CASE " +
							"WHEN nl1.nl_send_kbn = '1' THEN true " +
							"WHEN nl1.nl_send_kbn = '2' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 3 = 2 THEN true " +
							"WHEN nl1.nl_send_kbn = '3' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 6 = 2 THEN true " +
							"ELSE false " +
						"END AS nl_send_aug_flg, " +
						"CASE " +
							"WHEN nl1.nl_send_kbn = '1' THEN true " +
							"WHEN nl1.nl_send_kbn = '2' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 3 = 0 THEN true " +
							"WHEN nl1.nl_send_kbn = '3' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 6 = 3 THEN true " +
							"ELSE false " +
						"END AS nl_send_sep_flg, " +
						"CASE " +
							"WHEN nl1.nl_send_kbn = '1' THEN true " +
							"WHEN nl1.nl_send_kbn = '2' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 3 = 1 THEN true " +
							"WHEN nl1.nl_send_kbn = '3' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 6 = 4 THEN true " +
							"ELSE false " +
						"END AS nl_send_oct_flg, " +
						"CASE " +
							"WHEN nl1.nl_send_kbn = '1' THEN true " +
							"WHEN nl1.nl_send_kbn = '2' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 3 = 2 THEN true " +
							"WHEN nl1.nl_send_kbn = '3' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 6 = 5 THEN true " +
							"ELSE false " +
						"END AS nl_send_nov_flg, " +
						"CASE " +
							"WHEN nl1.nl_send_kbn = '1' THEN true " +
							"WHEN nl1.nl_send_kbn = '2' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 3 = 0 THEN true " +
							"WHEN nl1.nl_send_kbn = '3' AND cast(to_char(nl1.nl_send_basic_date,'MM') AS integer) % 6 = 0 THEN true " +
							"ELSE false " +
						"END AS nl_send_dec_flg " +
					"FROM " +
						"news_letter nl1 " +
				") nl " +
				"WHERE " +
					"nl.company_cd = /*companyCd*/ " +
					"AND tenpo_group_no = /*tenpoGroupNo*/ " +
					"/*IF !monthAstride*/ " +//月跨り無しの時の条件
					"AND cast(nl.nl_send_day AS integer) BETWEEN cast(to_char(cast(/*staTs*/ As date),'DD') AS integer) AND cast(to_char(cast(/*endTs*/ As date),'DD') AS integer) " +
					"/*IF thisMonth == 1*/AND nl.nl_send_jan_flg /*END*/ " +
					"/*IF thisMonth == 2*/AND nl.nl_send_feb_flg /*END*/ " +
					"/*IF thisMonth == 3*/AND nl.nl_send_mar_flg /*END*/ " +
					"/*IF thisMonth == 4*/AND nl.nl_send_apr_flg /*END*/ " +
					"/*IF thisMonth == 5*/AND nl.nl_send_may_flg /*END*/ " +
					"/*IF thisMonth == 6*/AND nl.nl_send_jun_flg /*END*/ " +
					"/*IF thisMonth == 7*/AND nl.nl_send_jul_flg /*END*/ " +
					"/*IF thisMonth == 8*/AND nl.nl_send_aug_flg /*END*/ " +
					"/*IF thisMonth == 9*/AND nl.nl_send_sep_flg /*END*/ " +
					"/*IF thisMonth ==10*/AND nl.nl_send_oct_flg /*END*/ " +
					"/*IF thisMonth ==11*/AND nl.nl_send_nov_flg /*END*/ " +
					"/*IF thisMonth ==12*/AND nl.nl_send_dec_flg /*END*/ " +
					"--ELSE " +//月跨り有りの条件
					"AND ( " +
						"cast(nl.nl_send_day AS integer) >= cast(to_char(cast(/*staTs*/ As date),'DD') AS integer) " +
						"/*IF thisMonth == 1*/AND nl.nl_send_jan_flg /*END*/ " +
						"/*IF thisMonth == 2*/AND nl.nl_send_feb_flg /*END*/ " +
						"/*IF thisMonth == 3*/AND nl.nl_send_mar_flg /*END*/ " +
						"/*IF thisMonth == 4*/AND nl.nl_send_apr_flg /*END*/ " +
						"/*IF thisMonth == 5*/AND nl.nl_send_may_flg /*END*/ " +
						"/*IF thisMonth == 6*/AND nl.nl_send_jun_flg /*END*/ " +
						"/*IF thisMonth == 7*/AND nl.nl_send_jul_flg /*END*/ " +
						"/*IF thisMonth == 8*/AND nl.nl_send_aug_flg /*END*/ " +
						"/*IF thisMonth == 9*/AND nl.nl_send_sep_flg /*END*/ " +
						"/*IF thisMonth ==10*/AND nl.nl_send_oct_flg /*END*/ " +
						"/*IF thisMonth ==11*/AND nl.nl_send_nov_flg /*END*/ " +
						"/*IF thisMonth ==12*/AND nl.nl_send_dec_flg /*END*/ " +
						"OR " +
						"cast(nl.nl_send_day AS integer) < cast(to_char(cast(/*endTs*/ As date),'DD') AS integer) " +
						"/*IF thisMonth ==12*/AND nl.nl_send_jan_flg /*END*/ " +
						"/*IF thisMonth == 1*/AND nl.nl_send_feb_flg /*END*/ " +
						"/*IF thisMonth == 2*/AND nl.nl_send_mar_flg /*END*/ " +
						"/*IF thisMonth == 3*/AND nl.nl_send_apr_flg /*END*/ " +
						"/*IF thisMonth == 4*/AND nl.nl_send_may_flg /*END*/ " +
						"/*IF thisMonth == 5*/AND nl.nl_send_jun_flg /*END*/ " +
						"/*IF thisMonth == 6*/AND nl.nl_send_jul_flg /*END*/ " +
						"/*IF thisMonth == 7*/AND nl.nl_send_aug_flg /*END*/ " +
						"/*IF thisMonth == 8*/AND nl.nl_send_sep_flg /*END*/ " +
						"/*IF thisMonth == 9*/AND nl.nl_send_oct_flg /*END*/ " +
						"/*IF thisMonth ==10*/AND nl.nl_send_nov_flg /*END*/ " +
						"/*IF thisMonth ==11*/AND nl.nl_send_dec_flg /*END*/ " +
					") " +
					"/*END*/ " +
			") nls " +
			"WHERE " +
				"EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"news_letter_period nlp " +
					"WHERE " +
						"nlp.company_cd = /*companyCd*/ " +
						"AND nlp.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND cast(nls.nl_send_date AS timestamp) BETWEEN nlp.psm_news_letter_start AND nlp.psm_news_letter_end " +
				")" +
			"ORDER BY " +
				"nls.nl_send_date ASC,nls.nl_send_hour ASC,nls.nl_send_min ASC "
		)
	@Arguments( { "companyCd", "tenpoGroupNo", "staTs", "endTs", "thisMonth", "monthAstride" })
	public List<NewsLetterDto> selectPortalNewsLetter(Integer companyCd, Integer tenpoGroupNo, Timestamp staTs, Timestamp endTs, Integer thisMonth, boolean monthAstride);

	/**
	 * 契約区分がデモ用（5）以外を取得
	 * @return
	 */
	@Sql(
		"SELECT nl.* " +
		  "FROM news_letter nl " +
	"INNER JOIN company c " +
			"ON nl.company_cd = c.company_cd " +
		" WHERE c.co_keiyaku_kbn <> '" + HmConst.KH_KBN_DEMO + "' "
		)
	public List<NewsLetterDto> selectAllNotDemo();

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("nlNo")
	public int insert(NewsLetterDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(NewsLetterDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(NewsLetterDto dto);
	
	/**
	 * ニュースレター番号シーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('news_letter_nl_no_seq') AS SEQ")
	public Integer getCurrvalNlNoSeq();
	
	/**
	 * ニュースレター本文、署名の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql(	"UPDATE " +
				"news_letter " +
			"SET " +
				"nl_text = /*nlText*/, " +
				"nl_sign =/*nlSign*/ " +
			"WHERE " +
				"nl_no=/*nlNo*/ ")
	@Arguments( {"nlNo", "nlText", "nlSign"})
	public int updateTextAndSign(Integer nlNo, String nlText, String nlSign);
	
}
