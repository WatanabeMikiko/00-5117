package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.StepOshiraseDeliveryDto;

/**
 * ステップメール LiveMembersお知らせ配信DAO
 * @author shirokawa
 */
@S2Dao(bean=StepOshiraseDeliveryDto.class)
public interface StepOshiraseDeliveryDao {

	/**
	 * @return
	 */
	public StepOshiraseDeliveryDto[] selectAll();

	/**
	 * 主キーで取得
	 * @param companyCd
	 * @param stmgNo
	 * @param stmgSendDatetime
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"step_oshirase_delivery " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND stmg_no = /*stmgNo*/ " +
				"AND stmg_send_datetime = /*stmgSendDatetime*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ ")
	@Arguments({ "companyCd", "stmgNo", "stmgSendDatetime", "kokyakuCd" })
	public StepOshiraseDeliveryDto selectById(Integer companyCd, Integer stmgNo, Timestamp stmgSendDatetime, Integer kokyakuCd);

	/**
	 * ステップメール番号,配信日時で検索
	 * @param companyCd
	 * @param stmgNo
	 * @param stmgSendDatetime
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(	"SELECT " +
				"sod.*, " +
				"kl.fcm_token " +
			"FROM " +
				"step_oshirase_delivery sod " +
			"INNER JOIN " +
				"kokyaku_lmapp kl " +
			"ON " +
				"sod.company_cd = kl.company_cd " +
				"AND sod.kokyaku_cd = kl.kokyaku_cd " +
				"AND kl.fcm_token IS NOT NULL " +
			"WHERE " +
				"sod.company_cd = /*companyCd*/ " +
				"AND sod.stmg_no = /*stmgNo*/ " +
				"AND sod.stmg_send_datetime = /*stmgSendDatetime*/ " +
			"ORDER BY " +
				"sod.company_cd, sod.stmg_no, sod.stmg_send_datetime, sod.kokyaku_cd " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({"companyCd", "stmgNo", "stmgSendDatetime", "dispCntFrom", "dispCnt"})
	public List<StepOshiraseDeliveryDto> selectByStmgNoStmgSendDatetime(Integer companyCd, Integer stmgNo, Timestamp stmgSendDatetime, int dispCntFrom, int dispCnt);

	/**
	 * ステップメール番号から件数取得
	 * @param companyCd
	 * @param stmgNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"count(*) " +
			"FROM " +
				"step_oshirase_delivery " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND stmg_no = /*stmgNo*/ ")
	@Arguments({"companyCd", "stmgNo"})
	public int selectCntByStmgNo(Integer companyCd, Integer stmgNo);

	/**
	 * @param stepOshiraseDeliveryDto
	 * @return
	 */
	public int insert(StepOshiraseDeliveryDto stepOshiraseDeliveryDto);

	/**
	 * @param stepOshiraseDeliveryDto
	 * @return
	 */
	public int update(StepOshiraseDeliveryDto stepOshiraseDeliveryDto);

	/**
	 * push結果更新
	 * @param companyCd
	 * @param stmgNo
	 * @param stmgSendDatetime
	 * @param kokyakuCd
	 * @param pushResults
	 * @param pushDate
	 * @return
	 */
	@Sql(	"UPDATE " +
				"step_oshirase_delivery " +
			"SET " +
				"push_results = /*pushResults*/, " +
				"push_date = /*pushDate*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND stmg_no = /*stmgNo*/ " +
				"AND stmg_send_datetime = /*stmgSendDatetime*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ ")
	@Arguments({"companyCd", "stmgNo", "stmgSendDatetime", "kokyakuCd", "pushResults", "pushDate"})
	public int updatePushResults(Integer companyCd, Integer stmgNo, Timestamp stmgSendDatetime, Integer kokyakuCd, String pushResults, Timestamp pushDate);

	/**
	 * @param stepOshiraseDeliveryDto
	 * @return
	 */
	public int delete(StepOshiraseDeliveryDto stepOshiraseDeliveryDto);

	/**
	 * 30日経過したステップメールLiveMembersお知らせを削除する
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"step_oshirase_delivery " +
			"WHERE " +
				"stmg_send_datetime + CAST('30 days' AS INTERVAL) < current_timestamp ")
	public int delete30DaySelapsed();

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
		"/*IF !lmappMultiLogin*/inner join kokyaku_lmapp kl on (kl.company_cd = kokyaku.company_cd and kl.kokyaku_cd = kokyaku.kokyaku_cd and kl.fcm_token is not null)/*END*/ " +
		"where " +
		"kokyaku.company_cd = /*companyCd*/ and kya_birthday is not null " +
		"and to_char(to_timestamp(to_char(current_timestamp, 'yyyy') || to_char(kya_birthday, 'mm') || '01', 'yyyymmdd') - CAST(/*stepDay*/ || ' days' AS INTERVAL), 'mmdd') = to_char(current_timestamp, 'mmdd')" +
		"/*IF lmappMultiLogin*/AND EXISTS(SELECT 1 FROM kokyaku_lmapp_registration klr WHERE kokyaku.company_cd = klr.company_cd AND klr.office_cd = /*officeCd*/ AND kokyaku.kokyaku_cd = klr.kokyaku_cd AND NOT klr.delete_flag AND klr.app_status_kbn = '" + HmConst.KOKYAKU_LMAPP_REGISTRATION_USE + "' " +
			"AND EXISTS(" + 
			"SELECT 1 FROM kokyaku k WHERE klr.company_cd = k.company_cd AND klr.kokyaku_cd = k.kokyaku_cd AND k.lmapp_push_flg)" + 
			")/*END*/ ";

	/**
	 * 誕生月顧客登録件数
	 * @param companyCd
	 * @param officeCd
	 * @param stepDay
	 * @return
	 */
	@Sql(
		"select count(1) from kokyaku " +
		SELECT_STEP_MAIL_BIRTHDAY
		)
	@Arguments( { "companyCd", "officeCd", "stepDay", "lmappMultiLogin"})
	public int selectCntStepMailBirthday(Integer companyCd, Integer officeCd, Integer stepDay, boolean lmappMultiLogin);

	/**
	 * 誕生月顧客登録
	 * @param companyCd
	 * @param officeCd
	 * @param stmgNo
	 * @param userId
	 * @param stepDay
	 * @param stmgSendDatetime
	 * @return
	 */
	@Sql(
		"INSERT INTO step_oshirase_delivery (company_cd, stmg_no, stmg_send_datetime, kokyaku_cd, reg_user, reg_date, upd_user, upd_date) " +
		"SELECT /*companyCd*/, /*stmgNo*/, /*stmgSendDatetime*/, kokyaku.kokyaku_cd, /*userId*/, current_timestamp, /*userId*/, current_timestamp FROM kokyaku " +
		SELECT_STEP_MAIL_BIRTHDAY
		)
	@Arguments( { "companyCd", "officeCd", "stmgNo", "userId", "stepDay", "stmgSendDatetime", "lmappMultiLogin"})
	public int insertStepMailBirthday(Integer companyCd, Integer officeCd, Integer stmgNo, String userId, Integer stepDay, Timestamp stmgSendDatetime, boolean lmappMultiLogin);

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
		"/*IF !lmappMultiLogin*/inner join kokyaku_lmapp kl on (kl.company_cd = kokyaku.company_cd and kl.kokyaku_cd = kokyaku.kokyaku_cd and kl.fcm_token is not null)/*END*/ " +
		"where " +
// 予約があれば対象に含めない：Where句にNOT IN 方式で追加
		"kokyaku.company_cd = /*companyCd*/ " +
		"and sal_kaiin_no not in (select rsv.kaiin_no from reservation rsv where rsv.company_cd = /*companyCd*/ " +
		"and rsv.office_cd = /*officeCd*/ and to_char(current_timestamp - CAST(/*stepDay*/ || ' days' AS INTERVAL), 'yyyymmdd') < to_char(rsv.upd_date, 'yyyymmdd') " +
		"and to_char(current_timestamp, 'yyyymmdd') >= to_char(rsv.upd_date, 'yyyymmdd') " +
		"and rsv.delete_flag = false and rsv.kaiin_no is not null)" +
		"/*IF lmappMultiLogin*/AND EXISTS(SELECT 1 FROM kokyaku_lmapp_registration klr WHERE kokyaku.company_cd = klr.company_cd AND klr.office_cd = /*officeCd*/ AND kokyaku.kokyaku_cd = klr.kokyaku_cd AND NOT klr.delete_flag AND klr.app_status_kbn = '" + HmConst.KOKYAKU_LMAPP_REGISTRATION_USE + "' " +
			"AND EXISTS(" + 
			"SELECT 1 FROM kokyaku k WHERE klr.company_cd = k.company_cd AND klr.kokyaku_cd = k.kokyaku_cd AND k.lmapp_push_flg)" + 
			")/*END*/ ";
// 予約があれば対象に含めない：Where句にNOT IN 方式で追加

	/**
	 * 新規、2回目、3回目来店顧客登録件数
	 * @param companyCd
	 * @param officeCd
	 * @param stepDay
	 * @param comeCnt
	 * @return
	 */
	@Sql(
		"select count(1) from kokyaku " +
		SELECT_STEP_MAIL_SALES_COMING
		)
	@Arguments( { "companyCd", "officeCd", "stepDay", "comeCnt", "lmappMultiLogin"})
	public int selectCntStepMailSalesComing(Integer companyCd, Integer officeCd, Integer stepDay, Integer comeCnt, boolean lmappMultiLogin);

	/**
	 * 新規、2回目、3回目来店顧客登録
	 * @param companyCd
	 * @param officeCd
	 * @param stmgNo
	 * @param userId
	 * @param stepDay
	 * @param comeCnt
	 * @param stmgSendDatetime
	 * @return
	 */
	@Sql(
		"INSERT INTO step_oshirase_delivery (company_cd, stmg_no, stmg_send_datetime, kokyaku_cd, reg_user, reg_date, upd_user, upd_date) " +
		"SELECT /*companyCd*/, /*stmgNo*/, /*stmgSendDatetime*/, kokyaku.kokyaku_cd, /*userId*/, current_timestamp, /*userId*/, current_timestamp FROM kokyaku " +
		SELECT_STEP_MAIL_SALES_COMING
		)
	@Arguments( { "companyCd", "officeCd", "stmgNo", "userId", "stepDay", "comeCnt", "stmgSendDatetime", "lmappMultiLogin"})
	public int insertStepMailSalesComing(Integer companyCd, Integer officeCd, Integer stmgNo, String userId, Integer stepDay, Integer comeCnt, Timestamp stmgSendDatetime, boolean lmappMultiLogin);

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
		"/*IF !lmappMultiLogin*/inner join kokyaku_lmapp kl on (kl.company_cd = kokyaku.company_cd and kl.kokyaku_cd = kokyaku.kokyaku_cd and kl.fcm_token is not null)/*END*/ " +
		"where " +
// 予約があれば対象に含めない：Where句にNOT IN 方式で追加
		"kokyaku.company_cd = /*companyCd*/ " +
		"and sal_kaiin_no not in (select rsv.kaiin_no from reservation rsv where rsv.company_cd = /*companyCd*/ " +
		"and rsv.office_cd = /*officeCd*/ and to_char(current_timestamp - CAST(/*stepDay*/ || ' days' AS INTERVAL), 'yyyymmdd') < to_char(rsv.upd_date, 'yyyymmdd') " +
		"and to_char(current_timestamp, 'yyyymmdd') >= to_char(rsv.upd_date, 'yyyymmdd') " +
		"and rsv.delete_flag = false and rsv.kaiin_no is not null)" +
// 予約があれば対象に含めない：Where句にNOT IN 方式で追加
		"/*IF lmappMultiLogin*/AND EXISTS(SELECT 1 FROM kokyaku_lmapp_registration klr WHERE kokyaku.company_cd = klr.company_cd AND klr.office_cd = /*officeCd*/ AND kokyaku.kokyaku_cd = klr.kokyaku_cd AND NOT klr.delete_flag AND klr.app_status_kbn = '" + HmConst.KOKYAKU_LMAPP_REGISTRATION_USE + "' " +
			"AND EXISTS(" + 
			"SELECT 1 FROM kokyaku k WHERE klr.company_cd = k.company_cd AND klr.kokyaku_cd = k.kokyaku_cd AND k.lmapp_push_flg)" + 
			")/*END*/ ";

	/**
	 * 4回目以降来店顧客登録件数
	 * @param companyCd
	 * @param officeCd
	 * @param stepDay
	 * @param comeCnt
	 * @return
	 */
	@Sql(
		"select count(1) from kokyaku " +
		SELECT_STEP_MAIL_SALES_REPEAT
		)
	@Arguments( { "companyCd", "officeCd", "stepDay", "comeCnt", "lmappMultiLogin"})
	public int selectCntStepMailSalesRepeat(Integer companyCd, Integer officeCd, Integer stepDay, Integer comeCnt, boolean lmappMultiLogin);

	/**
	 * 4回目以降来店顧客登録
	 * @param companyCd
	 * @param officeCd
	 * @param stmgNo
	 * @param userId
	 * @param stepDay
	 * @param comeCnt
	 * @param stmgSendDatetime
	 * @return
	 */
	@Sql(
		"INSERT INTO step_oshirase_delivery (company_cd, stmg_no, stmg_send_datetime, kokyaku_cd, reg_user, reg_date, upd_user, upd_date) " +
		"SELECT /*companyCd*/, /*stmgNo*/, /*stmgSendDatetime*/, kokyaku.kokyaku_cd, /*userId*/, current_timestamp, /*userId*/, current_timestamp FROM kokyaku " +
		SELECT_STEP_MAIL_SALES_REPEAT
		)
	@Arguments( { "companyCd", "officeCd", "stmgNo", "userId", "stepDay", "comeCnt", "stmgSendDatetime", "lmappMultiLogin"})
	public int insertStepMailSalesRepeat(Integer companyCd, Integer officeCd, Integer stmgNo, String userId, Integer stepDay, Integer comeCnt, Timestamp stmgSendDatetime, boolean lmappMultiLogin);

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
		"/*IF !lmappMultiLogin*/inner join kokyaku_lmapp kl on (kl.company_cd = kokyaku.company_cd and kl.kokyaku_cd = kokyaku.kokyaku_cd and kl.fcm_token is not null)/*END*/ " +
		"where " +
		"kokyaku.company_cd = /*companyCd*/ " +
		"/*IF lmappMultiLogin*/AND EXISTS(SELECT 1 FROM kokyaku_lmapp_registration klr WHERE kokyaku.company_cd = klr.company_cd AND klr.office_cd = /*officeCd*/ AND kokyaku.kokyaku_cd = klr.kokyaku_cd AND NOT klr.delete_flag AND klr.app_status_kbn = '" + HmConst.KOKYAKU_LMAPP_REGISTRATION_USE + "' " + 
			"AND EXISTS(" + 
			"SELECT 1 FROM kokyaku k WHERE klr.company_cd = k.company_cd AND klr.kokyaku_cd = k.kokyaku_cd AND k.lmapp_push_flg)" + 
			")/*END*/ ";

	/**
	 * 特定商品購入顧客登録件数
	 * @param companyCd
	 * @param officeCd
	 * @param stepDay
	 * @param goodsId
	 * @return
	 */
	@Sql(
		"select count(1) from kokyaku " +
		SELECT_STEP_MAIL_SALES_GOODS
		)
	@Arguments( { "companyCd", "officeCd", "stepDay", "goodsId", "lmappMultiLogin"})
	public int selectCntStepMailGoods(Integer companyCd, Integer officeCd, Integer stepDay, String goodsId, boolean lmappMultiLogin);

	/**
	 * 特定商品購入顧客登録
	 * @param companyCd
	 * @param officeCd
	 * @param stmgNo
	 * @param userId
	 * @param stepDay
	 * @param goodsId
	 * @param stmgSendDatetime
	 * @return
	 */
	@Sql(
		"INSERT INTO step_oshirase_delivery (company_cd, stmg_no, stmg_send_datetime, kokyaku_cd, reg_user, reg_date, upd_user, upd_date) " +
		"SELECT /*companyCd*/, /*stmgNo*/, /*stmgSendDatetime*/, kokyaku.kokyaku_cd, /*userId*/, current_timestamp, /*userId*/, current_timestamp FROM kokyaku " +
		SELECT_STEP_MAIL_SALES_GOODS
		)
	@Arguments( { "companyCd", "officeCd", "stmgNo", "userId", "stepDay", "goodsId", "stmgSendDatetime", "lmappMultiLogin"})
	public int insertStepMailGoods(Integer companyCd, Integer officeCd, Integer stmgNo, String userId, Integer stepDay, String goodsId, Timestamp stmgSendDatetime, boolean lmappMultiLogin);

}
