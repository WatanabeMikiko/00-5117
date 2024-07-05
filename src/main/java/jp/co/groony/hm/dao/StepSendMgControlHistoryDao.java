/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.StepSendMgControlHistoryDto;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=StepSendMgControlHistoryDto.class)
public interface StepSendMgControlHistoryDao {

	/**
	 * @return
	 */
	public StepSendMgControlHistoryDto[] selectAll();

	/**
	 * @param stmgNo
	 * @param kokyakuCd
	 * @param stmgSendDatetime
	 * @return
	 */
	@Arguments({ "stmg_no", "kokyaku_cd", "stmg_send_datetime" })
	public StepSendMgControlHistoryDto selectById(Integer stmgNo,
			Integer kokyakuCd, Timestamp stmgSendDatetime);

	/**
	 * @param stepSendMgControlHistoryDto
	 * @return
	 */
	public int insert(StepSendMgControlHistoryDto stepSendMgControlHistoryDto);

	/**
	 * @param stepSendMgControlHistoryDto
	 * @return
	 */
	public int update(StepSendMgControlHistoryDto stepSendMgControlHistoryDto);

	/**
	 * @param stepSendMgControlHistoryDto
	 * @return
	 */
	public int delete(StepSendMgControlHistoryDto stepSendMgControlHistoryDto);

	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@Sql(

        "SELECT " +
        "	count(1) " +
        "FROM " +
        "	(SELECT * FROM step_send_mg_control_history WHERE stmg_no = /*stmgNo*/7 and to_char(stmg_send_datetime, 'yyyy/mm/dd HH24:MI:SS') = /*stmgSendDatetime*/ UNION ALL SELECT stmg_no,kokyaku_cd,company_cd,'1' AS stmc_send_status,reg_user,reg_date,upd_user,upd_date,NULL AS stmc_mail_address,stmg_send_datetime AS stmc_send_datetime,NULL AS stmc_message_id,NULL AS stmc_send_proc,stmg_send_datetime FROM step_oshirase_delivery WHERE stmg_no = /*stmgNo*/ ) smc LEFT OUTER JOIN kokyaku ko ON smc.kokyaku_cd = ko.kokyaku_cd " +
        "/*BEGIN*/ " +
        "WHERE " +
        "/*IF companyCd!=null*/smc.company_cd = /*companyCd*/1/*END*/ " +
        "/*IF schSmcMailAddress!=null*/AND (smc.stmc_mail_address LIKE '%' || /*schSmcMailAddress*/'@' || '%')/*END*/ " +
        "/*IF schKyaName!=null*/AND ((ko.kya_name LIKE '%' || /*schKyaName*/'顧客' || '%') or (ko.kya_furigana LIKE '%' || /*schKyaName*/'aaa' || '%'))/*END*/ " +
        "/*IF schSmcSendStatus!=null*/AND smc.stmc_send_status = /*schSmcSendStatus*/'9'/*END*/ " +
        "/*END*/"
	)
	@Arguments( {"companyCd", "stmgNo", "schSmcMailAddress", "schKyaName", "schSmcSendStatus", "stmgSendDatetime"})
	public int selCntBySchKey(Integer companyCd, Integer stmgNo, String schSmcMailAddress, String schKyaName, String schSmcSendStatus, String stmgSendDatetime);

	/**
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@Sql(
        "SELECT " +
        "	smc.*, " +
        "	GET_ITEM_NAME('0040000004'/* HmConst.HCD_SMC_SEND_STS*/, stmc_send_status) AS stmcSendStatusName, " +
        "	ko.kya_name AS kyaName, " +
        "	ko.kya_kbn AS kyaKbn " +
        "FROM " +
        "	(SELECT * FROM step_send_mg_control_history WHERE stmg_no = /*stmgNo*/7 and to_char(stmg_send_datetime, 'yyyy/mm/dd HH24:MI:SS') = /*stmgSendDatetime*/ UNION ALL SELECT stmg_no,kokyaku_cd,company_cd,'1' AS stmc_send_status,reg_user,reg_date,upd_user,upd_date,NULL AS stmc_mail_address,stmg_send_datetime AS stmc_send_datetime,NULL AS stmc_message_id,NULL AS stmc_send_proc,stmg_send_datetime FROM step_oshirase_delivery WHERE stmg_no = /*stmgNo*/ ) smc LEFT OUTER JOIN kokyaku ko ON smc.kokyaku_cd = ko.kokyaku_cd " +
        "/*BEGIN*/ " +
        "WHERE " +
        "/*IF companyCd!=null*/smc.company_cd = /*companyCd*/1/*END*/ " +
        "/*IF schSmcMailAddress!=null*/AND (smc.stmc_mail_address LIKE '%' || /*schSmcMailAddress*/'@' || '%')/*END*/ " +
        "/*IF schKyaName!=null*/AND ((ko.kya_name LIKE '%' || /*schKyaName*/'顧客' || '%') or (ko.kya_furigana LIKE '%' || /*schKyaName*/'aaa' || '%'))/*END*/ " +
        "/*IF schSmcSendStatus!=null*/AND smc.stmc_send_status = /*schSmcSendStatus*/'9'/*END*/ " +
        "/*END*/ " +
        "ORDER BY smc.stmc_send_datetime ASC, smc.stmc_mail_address ASC/*END*/ " +
        "OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10"
	)

	@Arguments( { "companyCd", "stmgNo", "schSmcMailAddress", "schKyaName", "schSmcSendStatus", "stmgSendDatetime", "dispCntFrom", "dispCnt" })
	public List<StepSendMgControlHistoryDto> selPageBySchKey(Integer companyCd, Integer stmgNo, String schSmcMailAddress, String schKyaName, String schSmcSendStatus, String stmgSendDatetime, int dispCntFrom, int dispCnt);


	/**
	 * MESSAGE-IDから参照
	 * @param smcMailAddress
	 * @param smcMessageId
	 * @return
	 */
	@Sql("SELECT * from step_send_mg_control_history where stmc_message_id=/*smcMessageId*/ AND stmc_mail_address=/*smcMailAddress*/")
	@Arguments( { "smcMailAddress", "smcMessageId" })
	public StepSendMgControlHistoryDto selectByMessageId(String smcMailAddress, String smcMessageId);

	/**
	 * MESSAGE-ID、メールアドレスによるステータスの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE step_send_mg_control_history SET stmc_send_status=/*smcSendStatus*/, upd_user=/*updUser*/ WHERE stmc_message_id=/*smcMessageId*/ AND stmc_mail_address=/*smcMailAddress*/")
	@Arguments( {"smcSendStatus", "smcMailAddress", "smcMessageId", "updUser"})
	public int updateSmcSendStatusByMessageId(String smcSendStatus, String smcMailAddress, String smcMessageId, String updUser);

	/**
	 * 誕生月顧客
	 */
	public static final String SELECT_STEP_MAIL_BIRTHDAY =
        "inner join " +
        "(select office_cd, sal_kaiin_no from sales t1 where company_cd = /*companyCd*/ " +
        "and sal_returned_flg = '0' " +
        "and sal_total >= 0 " +
        "and sal_company_sales_flag = false " +
        "and sal_kaiin_no is not null " +
        "and not exists " +
        "(select 1 from sales where t1.company_cd = sales.company_cd and t1.sales_no = sales.sal_returned_resheet_no " +
        "and t1.office_cd = sales.sal_returned_office_cd and t1.sal_term_id = sales.sal_returned_term_id) " +
        "and sal_sales_date = (select max(sal_sales_date) from sales t2 " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "and sal_returned_flg = '0' " +
        "and sal_total >= 0 " +
        "and sal_company_sales_flag = false " +
        "and sal_kaiin_no is not null " +
        "and not exists " +
        "(select 1 from sales where t2.company_cd = sales.company_cd and t2.sales_no = sales.sal_returned_resheet_no " +
        "and t2.office_cd = sales.sal_returned_office_cd and t2.sal_term_id = sales.sal_returned_term_id) " +
        "and t1.sal_kaiin_no = t2.sal_kaiin_no group by t2.sal_kaiin_no)) ksp " +
        "on (ksp.office_cd = /*officeCd*/ and kokyaku.kya_kaiin_no = ksp.sal_kaiin_no) " +
        "where " +
        "kokyaku.company_cd = /*companyCd*/ and kya_mail_address is not null and kya_birthday is not null and mg_flg = true " +
        "and to_char(to_timestamp(to_char(current_timestamp, 'yyyy') || to_char(kya_birthday, 'mm') || '01', 'yyyymmdd') - CAST(/*stepDay*/ || ' days' AS INTERVAL), 'mmdd') = to_char(current_timestamp, 'mmdd')";


	/**
	 * 誕生月顧客登録件数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param stmgNo
	 * @param sendStatus
	 * @param userId
	 * @param stepDay
	 * @return
	 */
	@Sql(
        "select count(1) from kokyaku " +
        SELECT_STEP_MAIL_BIRTHDAY
		)
	@Arguments( { "companyCd", "officeCd", "stepDay"})
	public int selectCntStepMailBirthday(Integer companyCd, Integer officeCd, Integer stepDay);

	/**
	 * 誕生月顧客登録
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param stmgNo
	 * @param sendStatus
	 * @param userId
	 * @param stepDay
	 * @param stmgSendDatetime
	 * @return
	 */
	@Sql(
        "insert into step_send_mg_control_history (stmg_no, kokyaku_cd, stmc_mail_address, company_cd, stmc_send_status, reg_user, reg_date, upd_user, upd_date, stmg_send_datetime) " +
        "select /*stmgNo*/, kokyaku_cd, kya_mail_address, /*companyCd*/, /*sendStatus*/, /*userId*/, current_timestamp, /*userId*/, current_timestamp, /*stmgSendDatetime*/ from kokyaku " +
        SELECT_STEP_MAIL_BIRTHDAY
		)
	@Arguments( { "companyCd", "officeCd", "stmgNo", "sendStatus", "userId", "stepDay", "stmgSendDatetime"})
	public int insertStepMailBirthday(Integer companyCd, Integer officeCd, Integer stmgNo, String sendStatus, String userId, Integer stepDay, Timestamp stmgSendDatetime);

	/**
	 * 新規、2回目、3回目来店顧客
	 */
	public static final String SELECT_STEP_MAIL_SALES_COMING =
        "inner join " +
        "(select sal_kaiin_no from sales s " +
        "where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ " +
        "and sal_returned_flg = '0' " +
        "and sal_total >= 0 " +
        "and sal_company_sales_flag = false " +
        "and sal_kaiin_no is not null " +
        "and not exists " +
        "(select 1 from sales where s.company_cd = sales.company_cd and s.sales_no = sales.sal_returned_resheet_no " +
        "and s.office_cd = sales.sal_returned_office_cd and s.sal_term_id = sales.sal_returned_term_id) " +
        "group by sal_kaiin_no " +
        "having count(1) = /*comeCnt*/ " +
        "and to_char(max(sal_sales_date) + CAST(/*stepDay*/ || ' days' AS INTERVAL), 'yyyymmdd') = to_char(current_timestamp, 'yyyymmdd')) ksp " +
        "on (kokyaku.kya_kaiin_no = ksp.sal_kaiin_no) " +
        "where " +
// 予約があれば対象に含めない：Where句にNOT IN 方式で追加
//      "kokyaku.company_cd = /*companyCd*/ and kya_mail_address is not null and mg_flg = true";
        "kokyaku.company_cd = /*companyCd*/ and kya_mail_address is not null and mg_flg = true " +
        "and sal_kaiin_no not in (select rsv.kaiin_no from reservation rsv where rsv.company_cd = /*companyCd*/ " +
        "and rsv.office_cd = /*officeCd*/ and to_char(current_timestamp - CAST(/*stepDay*/ || ' days' AS INTERVAL), 'yyyymmdd') < to_char(rsv.upd_date, 'yyyymmdd') " +
        "and to_char(current_timestamp, 'yyyymmdd') >= to_char(rsv.upd_date, 'yyyymmdd') " +
        "and rsv.delete_flag = false and rsv.kaiin_no is not null)";
// 予約があれば対象に含めない：Where句にNOT IN 方式で追加

	/**
	 * 新規、2回目、3回目来店顧客登録件数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param stmgNo
	 * @param sendStatus
	 * @param userId
	 * @param stepDay
	 * @param comeCnt
	 * @return
	 */
	@Sql(
        "select count(1) from kokyaku " +
        SELECT_STEP_MAIL_SALES_COMING
		)
	@Arguments( { "companyCd", "officeCd", "stepDay", "comeCnt"})
	public int selectCntStepMailSalesComing(Integer companyCd, Integer officeCd, Integer stepDay, Integer comeCnt);

	/**
	 * 新規、2回目、3回目来店顧客登録
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param stmgNo
	 * @param sendStatus
	 * @param userId
	 * @param stepDay
	 * @param comeCnt
	 * @param stmgSendDatetime
	 * @return
	 */
	@Sql(
        "insert into step_send_mg_control_history (stmg_no, kokyaku_cd, stmc_mail_address, company_cd, stmc_send_status, reg_user, reg_date, upd_user, upd_date, stmg_send_datetime) " +
        "select /*stmgNo*/, kokyaku_cd, kya_mail_address, /*companyCd*/, /*sendStatus*/, /*userId*/, current_timestamp, /*userId*/, current_timestamp, /*stmgSendDatetime*/ from kokyaku " +
        SELECT_STEP_MAIL_SALES_COMING
		)
	@Arguments( { "companyCd", "officeCd", "stmgNo", "sendStatus", "userId", "stepDay", "comeCnt", "stmgSendDatetime"})
	public int insertStepMailSalesComing(Integer companyCd, Integer officeCd, Integer stmgNo, String sendStatus, String userId, Integer stepDay, Integer comeCnt, Timestamp stmgSendDatetime);

	/**
	 * 4回目以降来店顧客
	 */
	public static final String SELECT_STEP_MAIL_SALES_REPEAT =
        "inner join " +
        "(select sal_kaiin_no from sales s " +
        "where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ " +
        "and sal_returned_flg = '0' " +
        "and sal_total >= 0 " +
        "and sal_company_sales_flag = false " +
        "and sal_kaiin_no is not null " +
        "and not exists " +
        "(select 1 from sales where s.company_cd = sales.company_cd and s.sales_no = sales.sal_returned_resheet_no " +
        "and s.office_cd = sales.sal_returned_office_cd and s.sal_term_id = sales.sal_returned_term_id) " +
        "group by sal_kaiin_no " +
        "having count(1) >= /*comeCnt*/ " +
        "and to_char(max(sal_sales_date) + CAST(/*stepDay*/ || ' days' AS INTERVAL), 'yyyymmdd') = to_char(current_timestamp, 'yyyymmdd')) ksp " +
        "on (kokyaku.kya_kaiin_no = ksp.sal_kaiin_no) " +
        "where " +
// 予約があれば対象に含めない：Where句にNOT IN 方式で追加
//      "kokyaku.company_cd = /*companyCd*/ and kya_mail_address is not null and mg_flg = true";
        "kokyaku.company_cd = /*companyCd*/ and kya_mail_address is not null and mg_flg = true " +
        "and sal_kaiin_no not in (select rsv.kaiin_no from reservation rsv where rsv.company_cd = /*companyCd*/ " +
        "and rsv.office_cd = /*officeCd*/ and to_char(current_timestamp - CAST(/*stepDay*/ || ' days' AS INTERVAL), 'yyyymmdd') < to_char(rsv.upd_date, 'yyyymmdd') " +
        "and to_char(current_timestamp, 'yyyymmdd') >= to_char(rsv.upd_date, 'yyyymmdd') " +
        "and rsv.delete_flag = false and rsv.kaiin_no is not null)";
// 予約があれば対象に含めない：Where句にNOT IN 方式で追加

	/**
	 * 4回目以降来店顧客登録件数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param stmgNo
	 * @param sendStatus
	 * @param userId
	 * @param stepDay
	 * @param comeCnt
	 * @return
	 */
	@Sql(
        "select count(1) from kokyaku " +
        SELECT_STEP_MAIL_SALES_REPEAT
		)
	@Arguments( { "companyCd", "officeCd", "stepDay", "comeCnt"})
	public int selectCntStepMailSalesRepeat(Integer companyCd, Integer officeCd, Integer stepDay, Integer comeCnt);

	/**
	 * 4回目以降来店顧客登録
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param stmgNo
	 * @param sendStatus
	 * @param userId
	 * @param stepDay
	 * @param comeCnt
	 * @param stmgSendDatetime
	 * @return
	 */
	@Sql(
        "insert into step_send_mg_control_history (stmg_no, kokyaku_cd, stmc_mail_address, company_cd, stmc_send_status, reg_user, reg_date, upd_user, upd_date, stmg_send_datetime) " +
        "select /*stmgNo*/, kokyaku_cd, kya_mail_address, /*companyCd*/, /*sendStatus*/, /*userId*/, current_timestamp, /*userId*/, current_timestamp, /*stmgSendDatetime*/ from kokyaku " +
        SELECT_STEP_MAIL_SALES_REPEAT
		)
	@Arguments( { "companyCd", "officeCd", "stmgNo", "sendStatus", "userId", "stepDay", "comeCnt", "stmgSendDatetime"})
	public int insertStepMailSalesRepeat(Integer companyCd, Integer officeCd, Integer stmgNo, String sendStatus, String userId, Integer stepDay, Integer comeCnt, Timestamp stmgSendDatetime);

	/**
	 * 特定商品購入顧客
	 */
	public static final String SELECT_STEP_MAIL_SALES_GOODS =
        "inner join " +
        "(select distinct " +
        "kg.kaiin_no as kaiin_no " +
        "from step_mail_goods_rank rank " +
        "inner join " +
        "(select " +
        "min(rnk.stgr_rank_no) as min_rank_no, s.sal_kaiin_no as kaiin_no " +
        "from sales_details sd " +
        "inner join sales s " +
        "on (sd.company_cd = s.company_cd and sd.sales_no = s.sales_no and sd.office_cd = s.office_cd and sd.sad_term_id = s.sal_term_id) " +
        "inner join step_mail_goods_rank rnk " +
        "on (sd.company_cd = rnk.company_cd and sd.office_cd = rnk.office_cd and sd.sad_goods_id = rnk.stgr_goods_id) " +
        "inner join step_send_mail_magazine ssmm " +
        "on (rnk.company_cd = ssmm.company_cd and rnk.office_cd = ssmm.office_cd and rnk.stgr_goods_id = ssmm.stmg_goods_id and ssmm.stmg_step_item_cd = 2 " +
        "and stmg_delflg != true and stmg_send_status != '7') " +
        "where sd.company_cd = /*companyCd*/ " +
        "and sd.office_cd = /*officeCd*/ " +
        "and s.sal_returned_flg = '0' " +
        "and s.sal_total >= 0 " +
        "and s.sal_company_sales_flag = false " +
        "and s.sal_kaiin_no is not null " +
        "and not exists " +
        "(select 1 from sales where s.company_cd = sales.company_cd and s.sales_no = sales.sal_returned_resheet_no " +
        "and s.office_cd = sales.sal_returned_office_cd and s.sal_term_id = sales.sal_returned_term_id) " +
        "and to_char(s.sal_sales_date + CAST(/*stepDay*/ || ' days' AS INTERVAL), 'yyyymmdd') = to_char(current_timestamp, 'yyyymmdd') " +
        "group by s.sal_kaiin_no, s.company_cd, s.sales_no, s.office_cd, s.sal_term_id) as kg " +
        "on (rank.stgr_rank_no = kg.min_rank_no) " +
        "where " +
        "rank.company_cd = /*companyCd*/ " +
        "and rank.office_cd = /*officeCd*/ " +
        "and rank.stgr_goods_id = /*goodsId*/) as ksp " +
        "on (kokyaku.kya_kaiin_no = ksp.kaiin_no) " +
        "where " +
        "kokyaku.company_cd = /*companyCd*/ and kya_mail_address is not null and mg_flg = true";

	/**
	 * 特定商品購入顧客登録件数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param stmgNo
	 * @param sendStatus
	 * @param userId
	 * @param stepDay
	 * @param goodsId
	 * @return
	 */
	@Sql(
        "select count(1) from kokyaku " +
        SELECT_STEP_MAIL_SALES_GOODS
		)
	@Arguments( { "companyCd", "officeCd", "stepDay", "goodsId"})
	public int selectCntStepMailGoods(Integer companyCd, Integer officeCd, Integer stepDay, String goodsId);

	/**
	 * 特定商品購入顧客登録
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param stmgNo
	 * @param sendStatus
	 * @param userId
	 * @param stepDay
	 * @param goodsId
	 * @param stmgSendDatetime
	 * @return
	 */
	@Sql(

        "insert into step_send_mg_control_history (stmg_no, kokyaku_cd, stmc_mail_address, company_cd, stmc_send_status, reg_user, reg_date, upd_user, upd_date, stmg_send_datetime) " +
        "select /*stmgNo*/, kokyaku_cd, kya_mail_address, /*companyCd*/, /*sendStatus*/, /*userId*/, current_timestamp, /*userId*/, current_timestamp, /*stmgSendDatetime*/ from kokyaku " +
        SELECT_STEP_MAIL_SALES_GOODS
		)
	@Arguments( { "companyCd", "officeCd", "stmgNo", "sendStatus", "userId", "stepDay", "goodsId", "stmgSendDatetime"})
	public int insertStepMailGoods(Integer companyCd, Integer officeCd, Integer stmgNo, String sendStatus, String userId, Integer stepDay, String goodsId, Timestamp stmgSendDatetime);

	/**
	 * メルマガ送信対象の件数取得（待ちドメインの携帯ユーザ以外）
	 * @param companyCd
	 * @param smgNo
	 */
	@Sql("SELECT COUNT(1) " +
			"FROM (SELECT * FROM step_send_mg_control_history WHERE stmg_no = /*stmgNo*/7 and to_char(stmg_send_datetime, 'yyyy/mm/dd HH24:MI:SS') = /*stmgSendDatetime*/ " +
				"and substr(stmc_mail_address, strpos(stmc_mail_address, '@')+1, 50) " +
				"not in (select item_cd from hanyou_mast where hanyou_cd = '0000000063')) smc " +
			"INNER JOIN kokyaku ko ON (smc.kokyaku_cd = ko.kokyaku_cd AND ko.mg_flg = true) " +
			"WHERE smc.company_cd = /*companyCd*/ and smc.stmc_send_status != /* HmConst.SMC_SEND_STATUS_FIN*/'1'" +
			"AND smc.stmc_send_proc = false "
			)
	@Arguments( {"companyCd", "stmgNo", "stmgSendDatetime"})
	public Integer selSendTargetNoWaitCareerCount(Integer companyCd, Integer stmgNo, String stmgSendDatetime);

	/**
	 * メルマガ送信対象の件数取得（待ちドメインの携帯ユーザのみ）
	 * @param companyCd
	 * @param smgNo
	 * @param carrDomain
	 */
	@Sql("SELECT COUNT(1) " +
			"FROM (SELECT * FROM step_send_mg_control_history WHERE stmg_no = /*stmgNo*/7 and to_char(stmg_send_datetime, 'yyyy/mm/dd HH24:MI:SS') = /*stmgSendDatetime*/ " +
			"and substr(stmc_mail_address, strpos(stmc_mail_address, '@')+1, 50) = /*carrDomain*/) smc " +
			"INNER JOIN kokyaku ko ON (smc.kokyaku_cd = ko.kokyaku_cd AND ko.mg_flg = true) " +
			"WHERE smc.company_cd = /*companyCd*/ and smc.stmc_send_status != /* HmConst.SMC_SEND_STATUS_FIN*/'1' " +
			"AND smc.stmc_send_proc = false "
			)
	@Arguments( {"companyCd", "stmgNo", "carrDomain", "stmgSendDatetime"})
	public Integer selSendTargetWaitCareerCount(Integer companyCd, Integer stmgNo, String carrDomain, String stmgSendDatetime);


	/**
	 * メルマガ送信対象の取得（待ちドメインの携帯ユーザ以外）
	 * @param companyCd
	 * @param smgNo
	 * @param dispCntFrom
	 * @param dispCnt
	 */
	@Sql(

        "SELECT " +
        "	smc.*, " +
        "	GET_ITEM_NAME('0040000004'/* HmConst.HCD_SMC_SEND_STS*/, stmc_send_status) AS smcSendStatusName, " +
        "	ko.kya_mail_address AS kyaMailAddress, " +
        "	ko.kya_name AS kyaName, " +
        "	ko.kya_pass AS kyaPass, " +
        "	smg.mg_from_madd AS mgFromMadd, " +
        "	smg.mg_from_name AS mgFromName " +
        "FROM " +
        "	(((SELECT * FROM step_send_mg_control_history WHERE stmg_no = /*stmgNo*/7 and to_char(stmg_send_datetime, 'yyyy/mm/dd HH24:MI:SS') = /*stmgSendDatetime*/ " +
        "   and substr(stmc_mail_address, strpos(stmc_mail_address, '@')+1, 50) not in (select item_cd from hanyou_mast where hanyou_cd = '0000000063')) smc " +
        "	INNER JOIN kokyaku ko ON smc.kokyaku_cd = ko.kokyaku_cd AND ko.mg_flg = true) " +
        "	INNER JOIN step_send_mail_magazine smg ON smc.stmg_no = smg.stmg_no) " +
        "WHERE " +
        "	smc.company_cd = /*companyCd*/ and smc.stmc_send_status != /* HmConst.SMC_SEND_STATUS_FIN*/'1' " +
        "AND smc.stmc_send_proc = false " +
        "ORDER BY smc.stmg_no,smc.kokyaku_cd " +
        "OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/"
	)
	@Arguments( {"companyCd", "stmgNo", "stmgSendDatetime", "dispCntFrom", "dispCnt"})
	public List<StepSendMgControlHistoryDto> selSendTargetNoWaitCareer(Integer companyCd, Integer stmgNo, String stmgSendDatetime, Integer dispCntFrom, Integer dispCnt);

	/**
	 * メルマガ送信対象の取得（待ちドメインの携帯ユーザのみ）
	 * @param companyCd
	 * @param smgNo
	 * @param carrDomain
	 * @param dispCntFrom
	 * @param dispCnt
	 */
	@Sql(

        "SELECT " +
        "	smc.*, " +
        "	GET_ITEM_NAME('0040000004'/* HmConst.HCD_SMC_SEND_STS*/, stmc_send_status) AS smcSendStatusName, " +
        "	ko.kya_mail_address AS kyaMailAddress, " +
        "	ko.kya_name AS kyaName, " +
        "	ko.kya_pass AS kyaPass, " +
        "	smg.mg_from_madd AS mgFromMadd, " +
        "	smg.mg_from_name AS mgFromName " +
        "FROM " +
        "	(((SELECT * FROM step_send_mg_control_history WHERE stmg_no = /*stmgNo*/7 and to_char(stmg_send_datetime, 'yyyy/mm/dd HH24:MI:SS') = /*stmgSendDatetime*/ " +
        "   and substr(stmc_mail_address, strpos(stmc_mail_address, '@')+1, 50) = /*carrDomain*/) smc " +
        "	INNER JOIN kokyaku ko ON smc.kokyaku_cd = ko.kokyaku_cd AND ko.mg_flg = true) " +
        "	INNER JOIN step_send_mail_magazine smg ON smc.stmg_no = smg.stmg_no) " +
        "WHERE " +
        "	smc.company_cd = /*companyCd*/ and smc.stmc_send_status != /* HmConst.SMC_SEND_STATUS_FIN*/'1' " +
        "AND smc.stmc_send_proc = false " +
        "ORDER BY smc.stmg_no,smc.kokyaku_cd " +
        "OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/"
	)
	@Arguments( {"companyCd", "stmgNo", "carrDomain", "stmgSendDatetime", "dispCntFrom", "dispCnt"})
	public List<StepSendMgControlHistoryDto> selSendTargetWaitCareer(Integer companyCd, Integer stmgNo, String carrDomain, String stmgSendDatetime, Integer dispCntFrom, Integer dispCnt);

	/**
	 * 送信処理ステータス更新
	 * @param smgNo
	 * @param kokyakuCd
	 * @param companyCd
	 * @param sendProc
	 * @param stmgSendDatetime
	 * @return
	 */
	@Sql("UPDATE step_send_mg_control_history SET stmc_send_proc = /*sendProc*/" +
			" WHERE company_cd = /*companyCd*/" +
			" AND stmg_no = /*stmgNo*/ and to_char(stmg_send_datetime, 'yyyy/mm/dd HH24:MI:SS') = /*stmgSendDatetime*/ " +
			"/*IF kokyakuCd!=null*/ AND kokyaku_cd = /*kokyakuCd*/ /*END*/"
			)
	@Arguments( {"stmgNo", "kokyakuCd", "companyCd", "sendProc", "stmgSendDatetime"})
	public int updateSmcSendProc(Integer stmgNo, Integer kokyakuCd, Integer companyCd , boolean sendProc, String stmgSendDatetime);

	/**
	 * 送信ステータス、MESSAGE-IDと送信メールアドレスと送信日時の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql(
		"UPDATE step_send_mg_control_history " +
		"SET stmc_message_id=/*smcMessageId*/, stmc_send_status=/*smcSendStatus*/, stmc_mail_address=/*smcMailAddress*/, " +
		"stmc_send_datetime=CURRENT_TIMESTAMP, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP " +
		"WHERE company_cd=/*companyCd*/ AND stmg_no=/*stmgNo*/ and to_char(stmg_send_datetime, 'yyyy/mm/dd HH24:MI:SS') = /*stmgSendDatetime*/ " +
		"AND kokyaku_cd=/*kokyakuCd*/")
	@Arguments( {"companyCd", "stmgNo", "kokyakuCd", "smcSendStatus", "smcMailAddress", "smcMessageId", "updUser", "stmgSendDatetime"})
	public int updateSmcSendStatus(Integer companyCd, Integer stmgNo, Integer kokyakuCd, String smcSendStatus, String smcMailAddress, String smcMessageId, String updUser, String stmgSendDatetime);

}
