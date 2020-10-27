/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MgTmpIndividualDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author ikemoto
 *
 */
@S2Dao(bean=MgTmpIndividualDto.class)
public interface MgTmpIndividualDao {

	/**
	 * @return
	 */
	public List<MgTmpIndividualDto> selectAll();

	/**
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(MgTmpIndividualDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(MgTmpIndividualDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(MgTmpIndividualDto dto);

	/**
	 * セッションIDで削除
	 * @param sessionId
	 * @return
	 */
	@Sql("DELETE FROM mg_tmp_individual WHERE session_id = /*sessionId*/")
	@Arguments( { "sessionId"})
	public int deleteBySessionId(String sessionId);

	/**
	 * セッションIDで件数取得
	 * メール対象者のみ
	 *
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"SELECT count(1) FROM mg_tmp_individual tmp, kokyaku ko " +
			"WHERE " +
			"tmp.session_id = /*sessionId*/ " +
			"and tmp.kokyaku_cd = ko.kokyaku_cd " +
			"AND ko.kya_mail_address IS NOT NULL " +
			"AND ko.mg_flg = TRUE "
	)
	@Arguments( { "sessionId"})
	public int selectCountBySessionIdMailNotNull(String sessionId);

	/**
	 * セッションIDで件数取得
	 *
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"SELECT count(1) FROM mg_tmp_individual tmp " +
			"WHERE " +
			"tmp.session_id = /*sessionId*/ "
	)
	@Arguments( { "sessionId"})
	public int selectCountBySessionId(String sessionId);

	/**
	 * セッションIDで検索
	 * メール対象者のみ
	 * 登録順で表示するため登録日付でソート
	 *
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"SELECT tmp.*, ko.company_cd as company_cd, substr(ko.kya_name, 1, 18) as kya_name_cut, ko.kya_name as kya_name, ko.kya_mail_address as kya_mail_address, " +
			"coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) as kyaCutAddressDsp, " +
			"ko.kya_kbn as kya_kbn " +
			"FROM mg_tmp_individual tmp, kokyaku ko " +
			"WHERE " +
			"tmp.session_id = /*sessionId*/ " +
			"and tmp.kokyaku_cd = ko.kokyaku_cd " +
			"AND ko.kya_mail_address IS NOT NULL " +
			"AND ko.mg_flg = TRUE " +
			"order by tmp.reg_date, ko.kya_name " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	)
	@Arguments( { "sessionId", "dispCntFrom", "dispCnt"})
	public List<MgTmpIndividualDto> selectBySessionIdMailNotNull(String sessionId, int dispCntFrom, int dispCnt);

	/**
	 * セッションIDで検索
	 * 登録順で表示するため登録日付でソート
	 *
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"SELECT tmp.*, ko.company_cd as company_cd, substr(ko.kya_name, 1, 18) as kya_name_cut, ko.kya_name as kya_name, ko.kya_mail_address as kya_mail_address, " +
			"coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) as kyaCutAddressDsp, " +
			"ko.kya_kbn as kya_kbn, " +
			"ko.kya_sex as kya_sex, " +
			"ko.kya_tel1 as kya_tel1, " +
			"ko.kya_m_tel1 as kya_m_tel1 " +
			"FROM mg_tmp_individual tmp, kokyaku ko " +
			"WHERE " +
			"tmp.session_id = /*sessionId*/ " +
			"and tmp.kokyaku_cd = ko.kokyaku_cd " +
			"order by tmp.reg_date, ko.kya_name " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	)
	@Arguments( { "sessionId", "dispCntFrom", "dispCnt"})
	public List<MgTmpIndividualDto> selectBySessionId(String sessionId, int dispCntFrom, int dispCnt);

	/**
	 * セッションIDと会社コードで検索
	 * 登録順で表示するため登録日付でソート
	 *
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"SELECT tmp.*, ko.company_cd as company_cd, substr(ko.kya_name, 1, 18) as kya_name_cut, ko.kya_name as kya_name, ko.kya_mail_address as kya_mail_address, " +
			"coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) as kyaCutAddressDsp, " +
			"ko.kya_kbn as kya_kbn " +
			", CASE " +
				"WHEN ko.kya_pass is not null " +
				"THEN 0 " +
				"ELSE 1 " +
				"END as is_live_members, " +
			"chm.item_name as kya_douki_disp, " +
			"kvi.kvi_visit_count as kvi_visit_count, " +
			"CASE " +
				"WHEN kvi.kvi_visit_count is null " +
				"THEN 0 " +
				"ELSE 1 " +
				"END as kvi_visit_count_flag, " +
			"sal.total as total, " +
			"CASE " +
				"WHEN sal.total is null " +
				"THEN 0 " +
				"ELSE 1 " +
				"END as total_flag " +
			"FROM mg_tmp_individual tmp, kokyaku ko " +
			"LEFT OUTER JOIN c_hanyou_mast chm ON chm.company_cd = ko.company_cd AND chm.hanyou_cd = '0000000001' AND chm.item_cd = ko.kya_douki " +
			"LEFT OUTER JOIN ( " +
				"SELECT company_cd, kvi_kaiin_no, sum(kvi_visit_count) kvi_visit_count " +
				"FROM kokyaku_visit_info " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd, kvi_kaiin_no " +
			") kvi ON kvi.company_cd = ko.company_cd AND kvi.kvi_kaiin_no = ko.kya_kaiin_no " +
			"LEFT OUTER JOIN ( " +
				"SELECT company_cd, sal_kaiin_no, sum(sal_total) total " +
				"FROM sales " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd, sal_kaiin_no " +
			") sal ON sal.company_cd = ko.company_cd AND sal.sal_kaiin_no = ko.kya_kaiin_no " +
			"WHERE " +
			"tmp.session_id = /*sessionId*/ " +
			"and tmp.kokyaku_cd = ko.kokyaku_cd " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/order by tmp.reg_date, ko.kya_name/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_SALES_ASC*/ORDER BY total_flag ASC, total ASC, kya_public_kaiin_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_SALES_DESC*/ORDER BY total_flag DESC, total DESC, kya_public_kaiin_no DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_VISIT_COUNT_ASC*/ORDER BY kvi_visit_count_flag ASC, kvi_visit_count ASC, kya_public_kaiin_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_VISIT_COUNT_DESC*/ORDER BY kvi_visit_count_flag DESC, kvi_visit_count DESC, kya_public_kaiin_no DESC/*END*/ " +
            "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	)
	@Arguments( { "sessionId", "dispCntFrom", "dispCnt", "companyCd", "sortType"})
	public List<MgTmpIndividualDto> selectBySessionIdAndCompanyCd(String sessionId, int dispCntFrom, int dispCnt, int companyCd, String sortType);

	/**
	 * セッションIDと会社コードで検索
	 * 登録順で表示するため登録日付でソート
	 * ※顧客毎の累計売上金額を連結すると、過去売上の多い会社では性能異常なのでこちらを使用すること！
	 * ※来店回数およびソートも廃止
	 * パラメータ「pos.customize.esalon」
	 *
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"SELECT tmp.*, ko.company_cd as company_cd, substr(ko.kya_name, 1, 18) as kya_name_cut, ko.kya_name as kya_name, ko.kya_mail_address as kya_mail_address, " +
			"coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) as kyaCutAddressDsp, " +
			"ko.kya_kbn as kya_kbn " +
			", CASE " +
				"WHEN ko.kya_pass is not null " +
				"THEN 0 " +
				"ELSE 1 " +
				"END as is_live_members, " +
			"chm.item_name as kya_douki_disp, " +
			"0 as kvi_visit_count, " +
			"0 as kvi_visit_count_flag, " +
			"null as total, " +
			"null as total_flag " +
			"FROM mg_tmp_individual tmp, kokyaku ko " +
			"LEFT OUTER JOIN c_hanyou_mast chm ON chm.company_cd = ko.company_cd AND chm.hanyou_cd = '0000000001' AND chm.item_cd = ko.kya_douki " +
			"WHERE " +
			"tmp.session_id = /*sessionId*/ " +
			"and tmp.kokyaku_cd = ko.kokyaku_cd " +
            "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	)
	@Arguments( { "sessionId", "dispCntFrom", "dispCnt", "companyCd", "sortType"})
	public List<MgTmpIndividualDto> selectBySessionIdAndCompanyCdNoSales(String sessionId, int dispCntFrom, int dispCnt, int companyCd, String sortType);

	/**
	 * セッションID、顧客番号で検索
	 * @param sessionId
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"SELECT tmp.*, ko.company_cd as company_cd, substr(ko.kya_name, 1, 18) as kya_name_cut, ko.kya_name as kya_name, ko.kya_mail_address as kya_mail_address FROM mg_tmp_individual tmp, kokyaku ko " +
			"WHERE " +
			"tmp.session_id = /*sessionId*/ " +
			"and tmp.kokyaku_cd = /*kokyakuCd*/ " +
			"and tmp.kokyaku_cd = ko.kokyaku_cd "
	)
	@Arguments( { "sessionId", "kokyakuCd"})
	public MgTmpIndividualDto selectBySessionIdKokyakuNo(String sessionId, Integer kokyakuCd);

	/**
	 * 配信リストからテンポラリ配信リストへ登録
	 * @param mgNo
	 * @param companyCd
	 * @param userId
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"insert into mg_tmp_individual (kokyaku_cd, reg_user, reg_date, upd_user, upd_date, session_id) " +
            "select kokyaku_cd, /*userId*/, current_timestamp, /*userId*/, current_timestamp, /*sessionId*/ " +
            "from mg_individual where company_cd = /*companyCd*/ and mg_no = /*mgNo*/ " +
            "and not exists (select 1 from mail_rejection_kokyaku mrk where " +
            "mrk.company_cd = mg_individual.company_cd and mrk.mg_no = mg_individual.mg_no and mrk.kokyaku_cd = mg_individual.kokyaku_cd)"
			)
	@Arguments( { "mgNo", "companyCd", "userId", "sessionId"})
	public void insertMgTmpIndividualByReal(int mgNo, int  companyCd, String userId, String sessionId);

	/**
	 * お知らせ顧客リストからテンポラリ配信リストへ登録
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param sessionId
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"insert into mg_tmp_individual (kokyaku_cd, reg_user, reg_date, upd_user, upd_date, session_id) " +
            "select rok.kokyaku_cd, rok.reg_user, rok.reg_date, /*haUserId*/, current_timestamp, /*sessionId*/ " +
            "from reservation_oshirase_kokyaku rok " +
            "where " +
            "rok.company_cd = /*companyCd*/ and rok.reservation_oshirase_id = /*reservationOshiraseId*/ "
			)
	@Arguments( { "companyCd", "reservationOshiraseId", "sessionId", "haUserId"})
	public void insertByOshiraseKokyaku(Integer companyCd, Integer reservationOshiraseId, String sessionId, String haUserId);


	/**
	 * バックアップからテンポラリ配信リストへ登録
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"insert into mg_tmp_individual (kokyaku_cd, reg_user, reg_date, upd_user, upd_date, session_id) " +
            "select kokyaku_cd, reg_user, reg_date, upd_user, upd_date, session_id " +
            "from mg_bak_individual where session_id = /*sessionId*/ "
			)
	@Arguments( {"sessionId"})
	public void insertMgTmpIndividualByBak(String sessionId);

	/**
	 * 5時間前のレコードを削除
	 * @return
	 */
	@Sql("delete from mg_tmp_individual where to_char(reg_date, 'yyyymmddhh24miss') < to_char(current_timestamp + '-5 hours', 'yyyymmddhh24miss')")
	public int delete5Hour();
}
