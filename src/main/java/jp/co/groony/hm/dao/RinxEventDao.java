package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.RinxEventDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * リンクスイベントDao
 * @author k.sekihara
 *
 */
@S2Dao(bean=RinxEventDto.class)
public interface RinxEventDao {

	/**
	 * 一覧件数
	 * @param companyCd
	 * @param schEventTitle
	 * @param schYear
	 * @param schMonth
	 * @param schTargetDataKbnList
	 * @param schUserRoleList
	 * @return
	 */
	@Sql(
		"select count(1) from rinx_event e " +
		"where " +
		"e.company_cd = /*companyCd*/ " +
		"/*IF schEventTitle != null*/and e.event_title like /*schEventTitle*//*END*/ " +
		"/*IF schYear != null*/and (tochar(e.event_start_date, 'yyyy') = /*schYear*/ or tochar(e.event_end_date, 'yyyy') = /*schYear*/)/*END*/ " +
		"/*IF schMonth != null*/and (tochar(e.event_start_date, 'mm') = /*schMonth*/ or tochar(e.event_end_date, 'mm') = /*schMonth*/)/*END*/ " +
		"/*IF schTargetDataKbnList != null*/and e.target_data_kbn in /*schTargetDataKbnList*/('1','2')/*END*/ " +
		"/*IF schUserRoleList != null*/ " +
		"and exists (select 1 from rinx_event_user_role ro where e.company_cd = ro.company_cd and e.event_id = ro.event_id and ro.user_role_cd in (/*schUserRoleList*/(1,2))) " +
		"/*END*/"
			)
	@Arguments( {"companyCd","schEventTitle", "schYear", "schMonth", "schTargetDataKbnList", "schUserRoleList"})
	public int selectListCnt(Integer companyCd, String schEventTitle, String schYear, String schMonth, List<String> schTargetDataKbnList, List<Integer> schUserRoleList);

	/**
	 * 一覧
	 * @param companyCd
	 * @param schEventTitle
	 * @param schYear
	 * @param schMonth
	 * @param schTargetDataKbnList
	 * @param schUserRoleList
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(

		"select * from rinx_event e " +
		"where " +
		"e.company_cd = /*companyCd*/ " +
		"/*IF schEventTitle != null*/and e.event_title like /*schEventTitle*//*END*/ " +
		"/*IF schYear != null*/and (tochar(e.event_start_date, 'yyyy') = /*schYear*/ or tochar(e.event_end_date, 'yyyy') = /*schYear*/)/*END*/ " +
		"/*IF schMonth != null*/and (tochar(e.event_start_date, 'mm') = /*schMonth*/ or tochar(e.event_end_date, 'mm') = /*schMonth*/)/*END*/ " +
		"/*IF schTargetDataKbnList != null*/and e.target_data_kbn in /*schTargetDataKbnList*/('1','2')/*END*/ " +
		"/*IF schUserRoleList != null*/ " +
		"and exists (select 1 from rinx_event_user_role ro where e.company_cd = ro.company_cd and e.event_id = ro.event_id and ro.user_role_cd in (/*schUserRoleList*/(1,2))) " +
		"/*END*/" +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_SENDDATE_ASC*/ORDER BY e.event_start_date ASC, e.event_id/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_SENDDATE_DESC*/ORDER BY e.event_start_date DESC, e.event_id/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_TITLE_ASC*/ORDER BY e.event_title ASC, e.event_id/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SMG_TITLE_DESC*/ORDER BY e.event_title DESC, e.event_id/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_ITEM_CD_ASC*/ORDER BY e.target_data_kbn ASC, e.event_id/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_STMG_ITEM_CD_DESC*/ORDER BY e.target_data_kbn DESC, e.event_id/*END*/ " +

		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "
			)
	@Arguments( {"companyCd","schEventTitle", "schYear", "schMonth", "schTargetDataKbnList", "schUserRoleList", "sortType", "dispCntFrom", "dispCnt"})
	public List<RinxEventDto> selectList(Integer companyCd, String schEventTitle, String schYear, String schMonth, List<String> schTargetDataKbnList, List<Integer> schUserRoleList,
			String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 開催年月で取得
	 *
	 * @param eventYYYYMM
	 * @param companyCd
	 * @param notEventId このeventId以外
	 * @return
	 */
	@Sql(
		"select * from rinx_event " +
		"where " +
		"(tochar(event_start_date, 'yyyymm') = /*eventYYYYMM*/ or tochar(event_end_date, 'yyyymm') = /*eventYYYYMM*/) " +
		"/*IF companyCd != null*/and company_cd = /*companyCd*//*END*/ " +
		"/*IF notEventId != null*/and event_id != /*notEventId*//*END*/ " +
		"order by company_cd, event_id "
			)
	@Arguments( {"eventYYYYMM", "companyCd", "notEventId"})
	public List<RinxEventDto> selectByYYYYMM(String eventYYYYMM, Integer companyCd, Integer notEventId);

	/**
	 * イベントIDで取得
	 *
	 * @param companyCd
	 * @param eventId
	 * @return
	 */
	@Sql(
		"select * from rinx_event where company_cd = /*companyCd*/ and event_id = /*eventId*/"
			)
	@Arguments( {"companyCd", "eventId"})
	public RinxEventDto selectByEventId(Integer companyCd, Integer eventId);

	/**
	 * 開催年月、イベント、チームで売上集計
	 *
	 * @param companyCd
	 * @param eventId
	 * @param eventTeamId
	 * @param targetDataKbn
	 * @param eventYYYYMM
	 * @return
	 */
	@Sql(
		"SELECT \r\n" +
		"	/*IF targetDataKbn == 1*/COALESCE(sum(ss.sale_proceeds), 0) \r\n/*END*/" +
		"	/*IF targetDataKbn != 1*/COALESCE(sum(ss.sale_proceeds - ss.sale_proceeds_receivable), 0) \r\n/*END*/" +
		"FROM sales_staff ss \r\n" +

		//店舗の絞込み
		"INNER JOIN ( \r\n" +
		"	SELECT company_cd, office_cd \r\n" +
		"	FROM rinx_event_team_office \r\n" +
		"	WHERE company_cd = /*companyCd*/ \r\n" +
		"	AND event_id = /*eventId*/ \r\n" +
		"	AND event_team_id = /*eventTeamId*/ \r\n" +
		"	UNION \r\n" +
		"	SELECT distinct gmap.company_cd, gmap.office_cd \r\n" +
		"	FROM rinx_event_group_map gmap \r\n" +
		"	INNER JOIN rinx_event_team_group tg \r\n" +
		"	ON tg.company_cd = gmap.company_cd \r\n" +
		"	AND tg.rinx_event_group_cd = gmap.rinx_event_group_cd \r\n" +
		"	WHERE tg.company_cd = /*companyCd*/ \r\n" +
		"	AND tg.event_id = /*eventId*/ \r\n" +
		"	AND tg.event_team_id = /*eventTeamId*/ \r\n" +
		") t_office \r\n" +
		"ON t_office.company_cd = ss.company_cd " +
		"AND t_office.office_cd = ss.office_cd \r\n" +

		//職種の絞込み
		"/*IF rinxEventUserRoleFlag*/" +
		"INNER JOIN ( \r\n" +
		"	SELECT company_cd, ha_user_id \r\n" +
		"	FROM hansoku_user \r\n" +
		"	WHERE company_cd = /*companyCd*/ \r\n" +
		"	AND user_role_cd IN ( \r\n" +
		"		SELECT user_role_cd \r\n" +
		"		FROM rinx_event_user_role \r\n" +
		"		WHERE company_cd = /*companyCd*/ \r\n" +
		"		AND event_id = /*eventId*/ \r\n" +
		"	)" +
		") as t_staff \r\n" +
		"ON t_staff.company_cd = ss.company_cd \r\n" +
		"AND t_staff.ha_user_id = ss.ha_user_id \r\n" +
		"/*END*/ " +

		//売上の絞込み
		"INNER JOIN sales_details sd \r\n" +
		"ON sd.company_cd = /*companyCd*/ \r\n" +
		"AND sd.company_cd = ss.company_cd \r\n" +
		"AND sd.office_cd = ss.office_cd \r\n" +
		"AND sd.sad_term_id = ss.term_id \r\n" +
		"AND sd.sales_no = ss.sales_no \r\n" +
		"AND sd.sales_details_no = ss.sales_details_no \r\n" +

		"WHERE ss.company_cd = /*companyCd*/ \r\n" +
		"AND sd.sad_open_date BETWEEN /*eventStartDate*/ AND /*eventEndDate*/ \r\n" +

		//対象データ 新規売上	11:新規(コース)、12:新規(CA)、13:新規(CA戻り)、14:新規(お試し)、15:新規(お試し当月戻り)、30:新規(都度)
		"/*IF targetDataKbn == 3*/and sd.koumoku_kbn in ('11', '12', '13', '14', '15', '30') \r\n/*END*/" +
		//対象データ 追加売上	20:追加、21:追加(お試し後)
		"/*IF targetDataKbn == 4*/and sd.koumoku_kbn in ('20', '21') \r\n/*END*/"
		//対象データ 売上・アビリティは絞込みなし

			)
	@Arguments( {"companyCd", "eventId", "eventTeamId", "targetDataKbn", "eventStartDate", "eventEndDate", "rinxEventUserRoleFlag"})
	public float selectSumByEventIdEventTeamId(Integer companyCd, Integer eventId, Integer eventTeamId, String targetDataKbn,
			Timestamp eventStartDate, Timestamp eventEndDate, boolean rinxEventUserRoleFlag);

	/**
	 * アビリティ実来店数取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param eventId
	 * @param eventTeamId
	 * @param eventYYYYMM
	 * @param rinxEventUserRoleFlag
	 * @return
	 */
	@Sql(
		"SELECT COALESCE(SUM(s.sal_head_count), 0) AS cnt \r\n" + 
		"FROM sales s \r\n" + 
		"\r\n" + 
		"WHERE company_cd = /*companyCd*/327 \r\n" + 
		"AND s.sal_open_date BETWEEN /*eventStartDate*/ AND /*eventEndDate*/ \r\n" + 

		//自店舗紹介を除く
		"AND s.sal_kaiin_no in ( \r\n" + 
		"	SELECT kya_kaiin_no FROM kokyaku \r\n" + 
		"	WHERE company_cd = /*companyCd*/327 \r\n" + 
		"	AND (kya_douki IN ( \r\n" + 
		"		SELECT item_cd FROM c_hanyou_mast \r\n" + 
		"		WHERE company_cd = /*companyCd*/327 \r\n" + 
		"		AND hanyou_cd = '" + HmConst.HCD_RAITEN_CD + "' \r\n" + 
		"		AND (item_value1 is null OR item_value1 != '" + HmConst.DOUKI_JITENPO_SHOUKAI + "') \r\n" + 
		"	) OR kya_douki IS NULL) \r\n" + 
		") \r\n" + 

		//店舗の絞込み
		"AND s.office_cd IN ( \r\n" + 
		"	SELECT reto.office_cd FROM rinx_event_team_office reto \r\n" + 
		"	WHERE reto.company_cd = /*companyCd*/327 \r\n" + 
		"	AND reto.event_id = /*eventId*/20 \r\n" + 
		"	AND reto.event_team_id = /*eventTeamId*/32 \r\n" + 
		"	UNION \r\n" + 
		"	SELECT DISTINCT regm.office_cd FROM rinx_event_team_group retg \r\n" + 
		"\r\n" + 
		"	INNER JOIN rinx_event_group_map regm \r\n" + 
		"	ON regm.company_cd = /*companyCd*/327 \r\n" + 
		"	AND regm.company_cd = retg.company_cd \r\n" + 
		"	AND regm.rinx_event_group_cd = retg.rinx_event_group_cd \r\n" + 
		"\r\n" + 
		"	WHERE retg.company_cd = /*companyCd*/327 \r\n" + 
		"	AND retg.event_id = /*eventId*/20 \r\n" + 
		"	AND retg.event_team_id = /*eventTeamId*/32 \r\n" + 
		") \r\n" + 

		//売上の絞込み
		"AND EXISTS ( \r\n" + 
		"	SELECT 1 FROM sales_details sd \r\n" + 
		"	WHERE sd.company_cd = /*companyCd*/327 \r\n" + 
		"	AND sd.company_cd = s.company_cd \r\n" + 
		"	AND sd.office_cd = s.office_cd \r\n" + 
		"	AND sd.sad_term_id = s.sal_term_id \r\n" + 
		"	AND sd.sales_no = s.sales_no \r\n" + 
		//対象データ 新規売上	11:新規(コース)、12:新規(CA)、13:新規(CA戻り)、14:新規(お試し)、15:新規(お試し当月戻り)、30:新規(都度)
		"	AND sd.koumoku_kbn in ('11', '12', '13', '14', '15', '30') \r\n" +
		") \r\n" + 

		//職種の絞込み
		"/*IF rinxEventUserRoleFlag*/" +
		"AND EXISTS ( \r\n" + 
		"	SELECT 1 FROM sales_staff ss \r\n" + 
		"\r\n" + 
		"	INNER JOIN hansoku_user hu \r\n" + 
		"	ON hu.company_cd = /*companyCd*/327 \r\n" + 
		"	AND hu.user_role_cd in ( \r\n" + 
		"		SELECT user_role_cd \r\n" + 
		"		FROM rinx_event_user_role \r\n" + 
		"		WHERE company_cd = /*companyCd*/327 \r\n" + 
		"		AND event_id = /*eventId*/20 \r\n" + 
		"	) \r\n" + 
		"	AND hu.company_cd = ss.company_cd \r\n" + 
		"	AND hu.ha_user_id = ss.ha_user_id \r\n" + 
		"\r\n" + 
		"	WHERE ss.company_cd = /*companyCd*/ \r\n" + 
		"	AND ss.company_cd = s.company_cd \r\n" + 
		"	AND ss.office_cd = s.office_cd \r\n" + 
		"	AND ss.term_id = s.sal_term_id \r\n" + 
		"	AND ss.sales_no = s.sales_no \r\n" +
		") " +
		"/*END*/ "
			)
	@Arguments( {"companyCd", "eventId", "eventTeamId", "targetDataKbn", "eventStartDate", "eventEndDate", "rinxEventUserRoleFlag"})
	public int getAbilityCount(Integer companyCd, Integer eventId, Integer eventTeamId, String targetDataKbn,
			Timestamp eventStartDate, Timestamp eventEndDate, boolean rinxEventUserRoleFlag);

	/**
	 * 売掛金支払金額取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param eventId
	 * @param eventTeamId
	 * @param targetDataKbn
	 * @param eventYYYYMM
	 * @param rinxEventUserRoleFlag
	 * @return
	 */
	@Sql(
		"SELECT COALESCE(SUM(hpd.receivable_cash + hpd.receivable_credit + hpd.receivable_ticket + hpd.receivable_remittance + hpd.receivable_transfer + hpd.receivable_change), 0) as payment\r\n" + 
		"FROM hire_purchase_details hpd\r\n" + 
		"\r\n" + 
		//売上の絞込み
		"/*IF rinxEventUserRoleFlag || targetDataKbn == 3 || targetDataKbn == 4*/" +
		"INNER JOIN sales_details sd\r\n" + 
		"ON sd.company_cd = /*companyCd*/327\r\n" + 
		"AND sd.company_cd = hpd.company_cd\r\n" + 
		"AND sd.office_cd = hpd.office_cd\r\n" + 
		"AND sd.sad_term_id = hpd.term_id\r\n" + 
		"AND sd.sales_no = hpd.sales_no\r\n" + 
		"AND sd.sales_details_no = hpd.sales_details_no\r\n" + 
		"\r\n" + 
		"/*END*/" +
		//チームの絞込み
		"INNER JOIN (\r\n" + 
		"	SELECT company_cd, office_cd\r\n" + 
		"	FROM rinx_event_team_office\r\n" + 
		"	WHERE company_cd = /*companyCd*/327\r\n" + 
		"	AND event_id = /*eventId*/21\r\n" + 
		"	AND event_team_id = /*eventTeamId*/0\r\n" + 
		"	UNION\r\n" + 
		"	SELECT distinct gmap.company_cd, gmap.office_cd\r\n" + 
		"	FROM rinx_event_group_map gmap\r\n" + 
		"	INNER JOIN rinx_event_team_group tg\r\n" + 
		"	ON tg.company_cd = gmap.company_cd\r\n" + 
		"	AND tg.rinx_event_group_cd = gmap.rinx_event_group_cd\r\n" + 
		"	WHERE tg.company_cd = /*companyCd*/327\r\n" + 
		"	AND tg.event_id = /*eventId*/21\r\n" + 
		"	AND tg.event_team_id = /*eventTeamId*/34\r\n" + 
		") t_office\r\n" + 
		"ON t_office.company_cd = hpd.company_cd\r\n" + 
		"AND t_office.office_cd = hpd.office_cd\r\n" + 
		"\r\n" + 
		//職種の絞込み
		"/*IF rinxEventUserRoleFlag*/" +
		"INNER JOIN (\r\n" + 
		"	SELECT company_cd, ha_user_id\r\n" + 
		"	FROM hansoku_user\r\n" + 
		"	WHERE company_cd = /*companyCd*/327\r\n" + 
		"	AND user_role_cd IN (\r\n" + 
		"		select user_role_cd\r\n" + 
		"		from rinx_event_user_role\r\n" + 
		"		where company_cd = /*companyCd*/327\r\n" + 
		"		and event_id = /*eventId*/21\r\n" + 
		"	)\r\n" + 
		") t_staff\r\n" + 
		"ON t_staff.company_cd = sd.company_cd\r\n" + 
		"AND t_staff.ha_user_id = sd.sales_goods_tantou_id\r\n" + 
		"\r\n" + 
		"/*END*/ " +
		"WHERE hpd.company_cd = /*companyCd*/327\r\n" + 
		"AND DATE_TRUNC('day', hpd.receivable_date) BETWEEN /*eventStartDate*/ AND /*eventEndDate*/ \r\n" +
		"AND hpd.cancel_ticket_flag = false \r\n" +
		//対象データ 新規売上	11:新規(コース)、12:新規(CA)、13:新規(CA戻り)、14:新規(お試し)、15:新規(お試し当月戻り)、30:新規(都度)
		"/*IF targetDataKbn == 3*/and sd.koumoku_kbn in ('11', '12', '13', '14', '15', '30') \r\n/*END*/" +
		//対象データ 追加売上	20:追加、21:追加(お試し後)
		"/*IF targetDataKbn == 4*/and sd.koumoku_kbn in ('20', '21') \r\n/*END*/"
		//対象データ 売上・アビリティは絞込みなし
			)
	@Arguments( {"companyCd", "eventId", "eventTeamId", "targetDataKbn", "eventStartDate", "eventEndDate", "rinxEventUserRoleFlag"})
	public int getReceivablePayment(Integer companyCd, Integer eventId, Integer eventTeamId, String targetDataKbn,
			Timestamp eventStartDate, Timestamp eventEndDate, boolean rinxEventUserRoleFlag);
	
	/**
	 * インポート売掛金支払金額取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param eventId
	 * @param eventTeamId
	 * @param eventYYYYMM
	 * @param rinxEventUserRoleFlag
	 * @return
	 */
	@Sql(
		"SELECT COALESCE(SUM(hpid.receivable_cash + hpid.receivable_credit + hpid.receivable_ticket + hpid.receivable_remittance + hpid.receivable_transfer + hpid.receivable_change), 0) as payment\r\n" + 
		"FROM hire_purchase_import_details hpid\r\n" + 
		"\r\n" + 
		//チームの絞込み
		"INNER JOIN (\r\n" + 
		"	SELECT company_cd, office_cd\r\n" + 
		"	FROM rinx_event_team_office\r\n" + 
		"	WHERE company_cd = /*companyCd*/327\r\n" + 
		"	AND event_id = /*eventId*/21\r\n" + 
		"	AND event_team_id = /*eventTeamId*/34\r\n" + 
		"	UNION\r\n" + 
		"	SELECT distinct gmap.company_cd, gmap.office_cd\r\n" + 
		"	FROM rinx_event_group_map gmap\r\n" + 
		"	INNER JOIN rinx_event_team_group tg\r\n" + 
		"	ON tg.company_cd = gmap.company_cd\r\n" + 
		"	AND tg.rinx_event_group_cd = gmap.rinx_event_group_cd\r\n" + 
		"	WHERE tg.company_cd = /*companyCd*/327\r\n" + 
		"	AND tg.event_id = /*eventId*/21\r\n" + 
		"	AND tg.event_team_id = /*eventTeamId*/34\r\n" + 
		") t_office\r\n" + 
		"ON t_office.company_cd = hpid.company_cd\r\n" + 
		"AND t_office.office_cd = hpid.office_cd\r\n" + 
		"\r\n" + 
		//職種の絞込み 
		"/*IF rinxEventUserRoleFlag*/" +
		"INNER JOIN (\r\n" + 
		"	SELECT company_cd, ha_user_id\r\n" + 
		"	FROM hansoku_user\r\n" + 
		"	WHERE company_cd = /*companyCd*/327\r\n" + 
		"	AND user_role_cd IN (\r\n" + 
		"		select user_role_cd\r\n" + 
		"		from rinx_event_user_role\r\n" + 
		"		where company_cd = /*companyCd*/327\r\n" + 
		"		and event_id = /*eventId*/21\r\n" + 
		"	)\r\n" + 
		") t_staff\r\n" + 
		"ON t_staff.company_cd = hpid.company_cd\r\n" + 
		"AND t_staff.ha_user_id = hpid.user_id\r\n" + 
		"\r\n" + 
		"/*END*/ " +
		"WHERE hpid.company_cd = /*companyCd*/327\r\n" + 
		"AND DATE_TRUNC('day', hpid.receivable_date) BETWEEN /*eventStartDate*/ AND /*eventEndDate*/ \r\n" +
		"AND hpid.cancel_ticket_flag = false "
			)
	@Arguments( {"companyCd", "eventId", "eventTeamId", "eventStartDate", "eventEndDate", "rinxEventUserRoleFlag"})
	public int getReceivableImportPayment(Integer companyCd, Integer eventId, Integer eventTeamId,
			Timestamp eventStartDate, Timestamp eventEndDate, boolean rinxEventUserRoleFlag);

	/**
	 * チケット解約返金額取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param eventId
	 * @param eventTeamId
	 * @param eventYYYYMM
	 * @param rinxEventUserRoleFlag
	 * @return
	 */
	@Sql(
		"SELECT COALESCE(SUM(s.sal_sale_proceeds - s.sal_sale_proceeds_receivable), 0)\r\n" + 
		"FROM sales s\r\n" + 
		"\r\n" + 
		"INNER JOIN sales_course_tickets sct\r\n" + 
		"ON sct.company_cd = /*companyCd*/327\r\n" + 
		"AND sct.company_cd = s.company_cd\r\n" + 
		"AND sct.cancel_office_cd = s.office_cd\r\n" + 
		"AND sct.cancel_term_id = s.sal_term_id\r\n" + 
		"AND sct.cancel_sales_no= s.sales_no\r\n" + 
		"\r\n" + 
		"INNER JOIN sales_details sd\r\n" + 
		"ON sd.company_cd = /*companyCd*/327\r\n" + 
		"AND sd.company_cd = sct.company_cd\r\n" + 
		"AND sd.office_cd = sct.sales_office_cd\r\n" + 
		"AND sd.sad_term_id = sct.sales_term_id\r\n" + 
		"AND sd.sales_no= sct.sales_no\r\n" + 
		"AND sd.sales_details_no= sct.sales_details_no\r\n" + 
		"\r\n" + 
		//店舗の絞込み
		"INNER JOIN ( \r\n" + 
		"	SELECT company_cd, office_cd \r\n" + 
		"	FROM rinx_event_team_office \r\n" + 
		"	WHERE company_cd = /*companyCd*/327 \r\n" + 
		"	AND event_id = /*eventId*/20 \r\n" + 
		"	AND event_team_id = /*eventTeamId*/32 \r\n" + 
		"	UNION \r\n" + 
		"	SELECT distinct gmap.company_cd, gmap.office_cd \r\n" + 
		"	FROM rinx_event_group_map gmap \r\n" + 
		"	INNER JOIN rinx_event_team_group tg \r\n" + 
		"	ON tg.company_cd = gmap.company_cd \r\n" + 
		"	AND tg.rinx_event_group_cd = gmap.rinx_event_group_cd \r\n" + 
		"	WHERE tg.company_cd = /*companyCd*/327 \r\n" + 
		"	AND tg.event_id = /*eventId*/20 \r\n" + 
		"	AND tg.event_team_id = /*eventTeamId*/32 \r\n" + 
		") t_office \r\n" + 
		"ON t_office.company_cd = s.company_cd \r\n" + 
		"AND t_office.office_cd = s.office_cd \r\n" + 
		"\r\n" + 
		//職種の絞込み
		"/*IF rinxEventUserRoleFlag*/" +
		"INNER JOIN (\r\n" + 
		"	SELECT company_cd, ha_user_id \r\n" + 
		"	FROM hansoku_user \r\n" + 
		"	WHERE company_cd = /*companyCd*/327 \r\n" + 
		"	AND user_role_cd IN ( \r\n" + 
		"		SELECT user_role_cd \r\n" + 
		"		FROM rinx_event_user_role \r\n" + 
		"		WHERE company_cd = /*companyCd*/327 \r\n" + 
		"		AND event_id = /*eventId*/20 \r\n" + 
		"	)\r\n" + 
		") as t_staff \r\n" + 
		"ON t_staff.company_cd = sd.company_cd \r\n" + 
		"AND t_staff.ha_user_id = sd.sales_goods_tantou_id \r\n" + 
		"\r\n" + 
		"/*END*/ " +
		"WHERE s.company_cd = /*companyCd*/327\r\n" + 
		"AND s.sales_tickets_kbn = '1' \r\n" + 	//チケット解約
		"AND s.sal_open_date BETWEEN /*eventStartDate*/ AND /*eventEndDate*/ "
			)
	@Arguments( {"companyCd", "eventId", "eventTeamId", "eventStartDate", "eventEndDate", "rinxEventUserRoleFlag"})
	public int getCancelTicketAmount(Integer companyCd, Integer eventId, Integer eventTeamId,
			Timestamp eventStartDate, Timestamp eventEndDate, boolean rinxEventUserRoleFlag);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("eventId")
	public int insert(RinxEventDto rinxEventDto);

	/**
	 * イベントIDシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('rinx_event_event_id_seq') AS SEQ")
	public Integer getCurrvalRinxEventEventIdSeq();

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(RinxEventDto rinxEventDto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(RinxEventDto rinxEventDto);


	/**
	 * バナー画像更新
	 * @param companyCd
	 * @param eventId
	 * @param eventBanner
	 * @return
	 */
	@Sql(
		"update rinx_event set event_banner = /*eventBanner*/ where company_cd = /*companyCd*/ and event_id = /*eventId*/"
			)
	@Arguments( {"companyCd","eventId", "eventBanner"})
	public int updateEventBanner(Integer companyCd, Integer eventId, String eventBanner);

	/**
	 * 一覧用バナー画像更新
	 * @param companyCd
	 * @param eventId
	 * @param eventBanner
	 * @return
	 */
	@Sql(
		"update rinx_event set list_banner = /*listBanner*/ where company_cd = /*companyCd*/ and event_id = /*eventId*/"
			)
	@Arguments( {"companyCd","eventId", "listBanner"})
	public int updateListBanner(Integer companyCd, Integer eventId, String listBanner);

	/**
	 * キーで削除
	 *
	 * @param companyCd
	 * @param eventId
	 * @return
	 */
	@Sql(
        "delete from rinx_event " +
        "where " +
        "company_cd = /*companyCd*/ and event_id = /*eventId*/ "
			)
	@Arguments( { "companyCd", "eventId"})
	public int deleteById(Integer companyCd, Integer eventId);

	/**
	 * イベント一覧を取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param limit
	 * @param offset
	 * @param eventId
	 * @param eventStartYear
	 * @param eventStartMonth
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"SELECT re.* \r\n" + 
		"FROM rinx_event re \r\n" + 
		"WHERE re.company_cd = /*companyCd*/327 \r\n" + 
		"/*IF eventId != null*/AND re.event_id = /*eventId*/21 \r\n/*END*/" + 
		"/*IF eventStartYear != null*/AND TO_CHAR(re.event_start_date, 'yyyy') = /*eventStartYear*/'2018' \r\n/*END*/" + 
		"/*IF eventStartMonth != null*/AND TO_CHAR(re.event_start_date, 'mm') = /*eventStartMonth*/'01' \r\n/*END*/" + 
		"AND re.event_id IN ( \r\n" + 
		"	SELECT reto.event_id\r\n" + 
		"	FROM rinx_event_team_office reto \r\n" + 
		"	WHERE reto.company_cd = /*companyCd*/327 \r\n" + 
		"	AND reto.office_cd IN ( \r\n" +
		"		SELECT tgm.office_cd \r\n" + 
		"		FROM hansoku_user hu \r\n" + 
		"		INNER JOIN tenpo_group_mapping tgm \r\n" + 
		"		ON hu.company_cd = tgm.company_cd \r\n" + 
		"		AND COALESCE(hu.rinx_feed_tenpo_group_no, hu.tenpo_group_no) = tgm.tenpo_group_no \r\n" + 
		"		WHERE hu.company_cd = /*companyCd*/327 \r\n" + 
		"		AND hu.ha_user_id = /*userId*/'kakuta3' \r\n" +
		"	) \r\n" + 
		"	UNION \r\n" + 
		"	SELECT retg.event_id \r\n" + 
		"	FROM rinx_event_team_group retg \r\n" + 
		"	INNER JOIN rinx_event_group_map regm \r\n" + 
		"	ON regm.company_cd = retg.company_cd \r\n" + 
		"	AND regm.rinx_event_group_cd = retg.rinx_event_group_cd \r\n" + 
		"	WHERE regm.company_cd = /*companyCd*/327 \r\n" + 
		"	AND regm.office_cd IN ( \r\n" +
		"		SELECT tgm.office_cd \r\n" + 
		"		FROM hansoku_user hu \r\n" + 
		"		INNER JOIN tenpo_group_mapping tgm \r\n" + 
		"		ON hu.company_cd = tgm.company_cd \r\n" + 
		"		AND COALESCE(hu.rinx_feed_tenpo_group_no, hu.tenpo_group_no) = tgm.tenpo_group_no \r\n" + 
		"		WHERE hu.company_cd = /*companyCd*/327 \r\n" + 
		"		AND hu.ha_user_id = /*userId*/'kakuta3' \r\n" +
		"	) \r\n" + 
		") \r\n" + 
		"/*IF eventId == null && eventStartYear == null && eventStartMonth == null*/" +
		"AND TO_CHAR(event_end_date, 'yyyyMM') <= TO_CHAR(current_date, 'yyyyMM') \r\n" +
		"/*END*/" +
		"ORDER BY re.event_start_date DESC, re.event_id\r\n" +
		"/*IF limit != null*/LIMIT /*limit*/10 \r\n/*END*/" + 
		"/*IF offset != null*/OFFSET /*offset*/0 \r\n/*END*/"
			)
	@Arguments( { "companyCd", "limit", "offset", "eventId", "eventStartYear", "eventStartMonth", "userId"})
	public List<RinxEventDto> selectListByCompanyCd(Integer companyCd, Integer limit, Integer offset, Integer eventId,
			String eventStartYear, String eventStartMonth, String userId);
}
