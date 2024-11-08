package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.HirePurchaseDetailsDto;

/**
 * 売掛金支払履歴DAO
 */
@S2Dao(bean=HirePurchaseDetailsDto.class)
public interface HirePurchaseDetailsDao {

	/**
	 * 全件検索
	 * @return
	 */
	public HirePurchaseDetailsDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "sales_no", "sales_details_no", "hp_round_no" })
	public HirePurchaseDetailsDto selectById(Integer companyCd, Integer officeCd,
			String termId, Integer salesNo, Integer salesDetailsNo, Integer hpRoundNo);



	/**
	 * 履歴数を伝票番号から取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDeatailsNo
	 * @return
	 */
	@Sql(
	"SELECT  " +
		"COUNT(1) as rireki_cnt " +
	"FROM  " +
	    "hire_purchase_details hpd  " +
	"WHERE  " +
	    "hpd.company_cd = /*companyCd*/  " +
	    "/*IF officeCd!=null*/AND hpd.office_cd = /*officeCd*//*END*/ " +
	    "/*IF termId!=null*/AND hpd.term_id = /*termId*//*END*/ " +
	    "/*IF salesNo!=null*/AND hpd.sales_no = /*salesNo*//*END*/ " +
	    "AND hpd.receivable_date IS NOT NULL "
//	    "/*IF salesDetailsNo!=null*/AND hpd.sales_details_no = /*salesDetailsNo*//*END*/ "
	)
	@Arguments( { "companyCd" , "officeCd" , "termId" , "salesNo" , "salesDetailsNo" })
	public Integer selectAcountsReceivableGoodsPaymentCount(Integer companyCd, Integer officeCd, String termId, Integer salesNo,Integer salesDetailsNo);

	/**
	 * 売掛インポートの履歴数を取得
	 * @param companyCd
	 * @param officeCd
	 * @param hirePurchaseImportNo
	 * @return
	 */
	@Sql(
	"SELECT  " +
		"COUNT(1) as rireki_cnt " +
	"FROM  " +
	    "hire_purchase_import_details hpid  " +
	"WHERE  " +
	    "hpid.company_cd = /*companyCd*/  " +
	    "/*IF officeCd!=null*/AND hpid.office_cd = /*officeCd*//*END*/ " +
	    "/*IF hirePurchaseImportNo!=null*/AND hpid.hire_purchase_import_no = /*hirePurchaseImportNo*//*END*/ " +
	    "AND hpid.receivable_date IS NOT NULL "
	)
	@Arguments({"companyCd", "officeCd", "hirePurchaseImportNo"})
	public Integer selectImportReceivableCount(Integer companyCd, Integer officeCd, Integer hirePurchaseImportNo);

	/**
	 * 履歴を伝票番号から取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(
	    "SELECT   " +
		"hpd.*,  " +
		"sa.sal_ha_user_id as sal_user_id," +
		"hu.ha_user_name as shopOperator,  " +
		"(hpd.receivable_cash  + hpd.receivable_credit + hpd.receivable_ticket + hpd.receivable_remittance + hpd.receivable_transfer + hpd.receivable_change) as payment_amount,  " +
		"(hpd.receivable - (hpd.receivable_cash  + hpd.receivable_credit + hpd.receivable_ticket" +
		" + hpd.receivable_remittance + hpd.receivable_transfer + hpd.receivable_change)) as accounts_receivable_balance  " +
		",hu2.ha_user_name as cancelOperator " +
	"FROM   " +
	    "hire_purchase_details hpd   " +
		"LEFT JOIN (SELECT sales.company_cd,sales.office_cd,sales.sal_term_id,sales.sales_no,sales.sal_ha_user_id,sales.sal_kya_name FROM sales) sa ON   " +
		"sa.company_cd = hpd.company_cd " +
		"AND sa.office_cd = hpd.receivable_office_cd " +
		"AND sa.sal_term_id = hpd.receivable_term_id " +
		"AND sa.sales_no = hpd.receivable_sales_no " +
		"LEFT JOIN (SELECT hansoku_user.company_cd,hansoku_user.ha_user_name,hansoku_user.ha_user_id FROM hansoku_user) hu ON   " +
		"hu.company_cd = hpd.company_cd " +
		"AND hu.ha_user_id = sa.sal_ha_user_id " +
		"LEFT JOIN (SELECT hansoku_user.company_cd,hansoku_user.ha_user_name,hansoku_user.ha_user_id FROM hansoku_user) hu2 ON   " +
		"hu2.company_cd = hpd.company_cd " +
		"AND hu2.ha_user_id = hpd.cancel_user " +
	"WHERE   " +
	    "hpd.company_cd = /*companyCd*/ " +
	    "AND hpd.office_cd = /*officeCd*/  " +
	    "AND hpd.term_id = /*termId*/  " +
	    "AND hpd.sales_no = /*salesNo*/  " +
	    "AND hpd.sales_details_no = /*salesDetailsNo*/ " +
	    "AND hpd.receivable_date IS NOT NULL " +
	    "ORDER BY hp_round_no " +
		"/*IF dispCnt!=0*/ OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"

	)
	@Arguments( { "companyCd" , "officeCd" , "termId" , "salesNo" , "salesDetailsNo", "dispCntFrom", "dispCnt" })
	public List<HirePurchaseDetailsDto> selectAcountsReceivableGoodsPaymentList(
			Integer companyCd,
			Integer officeCd,
			String termId,
			Integer salesNo,
			Integer salesDetailsNo,
			int dispCntFrom,
			int dispCnt
	);

	/**
	 * 売掛インポートの履歴を取得
	 * @param companyCd
	 * @param officeCd
	 * @param hirePurchaseImportNo
	 * @return
	 */
	@Sql(
		"SELECT " +
		"    hpid.company_cd, " +
		"    hpid.office_cd, " +
		"    '' AS term_id, " +
		"    null AS sales_no, " +
		"    null AS sales_details_no, " +
		"    hpid.hp_round_no, " +
		"    hpid.receivable_office_cd, " +
		"    hpid.receivable_term_id, " +
		"    hpid.receivable_sales_no, " +
		"    hpid.receivable_receipt_order, " +
		"    hpid.receivable_receipt_format, " +
		"    hpid.receivable, " +
		"    hpid.receivable_cash, " +
		"    hpid.receivable_credit, " +
		"    hpid.receivable_ticket, " +
		"    hpid.receivable_remittance, " +
		"    hpid.receivable_transfer, " +
		"    hpid.receivable_change, " +
		"    hpid.receivable_date, " +
		"    hpid.delete_flg, " +
		"    hpid.reg_user, " +
		"    hpid.reg_date, " +
		"    hpid.upd_user, " +
		"    hpid.upd_date, " +
		"    hpid.sync_key_date, " +
		"    hpid.sync_kbn, " +
		"    hpid.user_id AS sal_user_id, " +
		"    hu.ha_user_name AS shopOperator, " +
		"    (hpid.receivable_cash + hpid.receivable_credit + hpid.receivable_ticket + hpid.receivable_remittance + hpid.receivable_transfer + hpid.receivable_change) AS payment_amount, " +
		"    (hpid.receivable - (hpid.receivable_cash + hpid.receivable_credit + hpid.receivable_ticket + hpid.receivable_remittance + hpid.receivable_transfer + hpid.receivable_change)) AS accounts_receivable_balance " +
		"    ,hpid.hire_purchase_import_no " +		//売掛インポートNO
		"    ,hpid.cancel_from_receivable_flag " +	//売掛入金取消元フラグ
		"    ,hpid.cancel_to_round_no " +			//売掛入金取消先支払回
		"    ,hpid.cancel_to_receivable_flag " +	//売掛入金取消先フラグ
		"    ,hpid.cancel_from_round_no " +			//売掛入金取消元支払回
		"    ,hpid.cancel_user " + 					//掛入金取消ユーザ
		"    ,hpid.cancel_date " +					//売掛入金取消日時
		"	 ,hu2.ha_user_name as cancelOperator " +
		"FROM " +
		"    hire_purchase_import_details hpid " +
		"    LEFT JOIN " +
		"        ( " +
		"            SELECT " +
		"                hansoku_user.company_cd, " +
		"                hansoku_user.ha_user_name, " +
		"                hansoku_user.ha_user_id " +
		"            FROM " +
		"                hansoku_user " +
		"        ) hu " +
		"    ON  hu.company_cd = hpid.company_cd " +
		"    AND hu.ha_user_id = hpid.user_id " +
		"    LEFT JOIN " +
		"        ( " +
		"            SELECT " +
		"                hansoku_user.company_cd, " +
		"                hansoku_user.ha_user_name, " +
		"                hansoku_user.ha_user_id " +
		"            FROM " +
		"                hansoku_user " +
		"        ) hu2 " +
		"    ON  hu2.company_cd = hpid.company_cd " +
		"    AND hu2.ha_user_id = hpid.cancel_user " +
		"WHERE " +
		"    hpid.company_cd = /*companyCd*/ " +
		"AND hpid.office_cd = /*officeCd*/ " +
		"AND hpid.hire_purchase_import_no = /*hirePurchaseImportNo*/ " +
	    "AND hpid.receivable_date IS NOT NULL " +
	    "ORDER BY hp_round_no " +
		"/*IF dispCnt!=0*/ OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	)
	@Arguments({"companyCd", "officeCd", "hirePurchaseImportNo", "dispCntFrom", "dispCnt"})
	public List<HirePurchaseDetailsDto> selectImportReceivableList(
			Integer companyCd,
			Integer officeCd,
			Integer hirePurchaseImportNo,
			int dispCntFrom,
			int dispCnt
	);

	/**
	 * 担当IDをSalesから取得
	 * @param companyCd
	 * @param salesNo
	 * @return
	 */
	@Sql(
		"SELECT  DISTINCT " +
			"sa.sal_ha_user_id " +
		"FROM hire_purchase as hp " +
			"JOIN (SELECT sales.company_cd,sales.office_cd,sales.sal_term_id,sales.sales_no,sales.sal_ha_user_id,sales.sal_kya_name FROM sales) sa ON  " +
			"sa.company_cd = hp.company_cd  " +
			"AND sa.office_cd = hp.office_cd " +
			"AND sa.sal_term_id = hp.term_id " +
			"AND sa.sales_no = hp.sales_no " +
		"WHERE " +
			"hp.company_cd = /*companyCd*/ " +
			"AND hp.office_cd = /*officeCd*/ " +
			"AND hp.term_id = /*termId*/ " +
			"AND hp.sales_no = /*salesNo*/ "
	)
	@Arguments( { "companyCd" , "officeCd" , "termId" , "salesNo" })
	public String getShopOperatorId(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 担当名をhansoku_userから取得
	 * @param companyCd
	 * @param salesNo
	 * @return
	 */
	@Sql(
		"SELECT  DISTINCT " +
			"ha_user_name " +
		"FROM hansoku_user " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND ha_user_id = /*haUserId*/ "
	)
	@Arguments( { "companyCd" , "haUserId" })
	public String getShopOperatorById(Integer companyCd, String haUserId);
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(HirePurchaseDetailsDto hirePurchaseDetailsDto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(HirePurchaseDetailsDto hirePurchaseDetailsDto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(HirePurchaseDetailsDto hirePurchaseDetailsDto);

	/**
	 * 最新支払日を取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Sql(
		"SELECT MAX(receivable_date) \r\n" +
		"FROM hire_purchase_details \r\n" +
		"WHERE company_cd = /*companyCd*/ \r\n" +
		"AND office_cd = /*officeCd*/ \r\n" +
		"AND term_id = /*termId*/ \r\n" +
		"AND sales_no = /*salesNo*/ \r\n" +
		"AND sales_details_no = /*salesDetailsNo*/ \r\n" +
		"AND receivable_date IS NOT NULL \r\n" +
		"AND cancel_from_receivable_flag = FALSE \r\n" +
		"AND cancel_to_receivable_flag = FALSE "
	)
	@Arguments( { "companyCd" , "officeCd" , "termId" , "salesNo" , "salesDetailsNo" })
	public Timestamp getReceivableDateMax(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo);

	/**
	 * 売掛入金取消金額を取得
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
		"SELECT \r\n" +
		"    COALESCE(SUM(receivable_cash),0) AS receivable_cash, \r\n" +
		"    COALESCE(SUM(receivable_credit),0) AS receivable_credit, \r\n" +
		"    COALESCE(SUM(receivable_ticket),0) AS receivable_ticket, \r\n" +
		"    COALESCE(SUM(receivable_remittance),0) AS receivable_remittance, \r\n" +
		"    COALESCE(SUM(receivable_transfer),0) AS receivable_transfer, \r\n" +
		"    COALESCE(SUM(receivable_change),0) AS receivable_change \r\n" +
		"FROM ( \r\n" +
		"	SELECT \r\n" +
		"	    hpd.receivable_cash, \r\n" +
		"	    hpd.receivable_credit, \r\n" +
		"	    hpd.receivable_ticket, \r\n" +
		"	    hpd.receivable_remittance, \r\n" +
		"	    hpd.receivable_transfer, \r\n" +
		"	    hpd.receivable_change \r\n" +
		"	FROM hire_purchase_details hpd \r\n" +
		"	WHERE hpd.company_cd = /*companyCd*/327 \r\n" +
		"	AND hpd.receivable_office_cd = /*officeCd*/496 \r\n" +
		"	AND hpd.receivable_term_id = '0' \r\n" +
		"	AND hpd.cancel_ticket_flag = false \r\n" +
		"	AND hpd.cancel_to_receivable_flag = true \r\n" +
		"	AND hpd.cancel_date BETWEEN /*startDate*/'2018/07/01' AND /*endDate*/'2018/07/31' \r\n" +
		"	UNION ALL\r\n" +
		"	SELECT \r\n" +
		"	    hpid.receivable_cash, \r\n" +
		"	    hpid.receivable_credit, \r\n" +
		"	    hpid.receivable_ticket, \r\n" +
		"	    hpid.receivable_remittance, \r\n" +
		"	    hpid.receivable_transfer, \r\n" +
		"	    hpid.receivable_change \r\n" +
		"	FROM hire_purchase_import_details hpid \r\n" +
		"	WHERE hpid.company_cd = /*companyCd*/327 \r\n" +
		"	AND hpid.receivable_office_cd = /*officeCd*/496 \r\n" +
		"	AND hpid.receivable_term_id = '0' \r\n" +
		"	AND hpid.cancel_ticket_flag = false \r\n" +
		"	AND hpid.cancel_to_receivable_flag = true \r\n" +
		"	AND hpid.cancel_date BETWEEN /*startDate*/'2018/07/01' AND /*endDate*/'2018/07/31'\r\n" +
		") a "
	)
	@Arguments( { "companyCd" , "officeCd" , "startDate" , "endDate" })
	public Map<String, Integer> getTotalCancelReceivable(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate);

	/**
	 * 月額利用券解約時のハイヤー購入明細の集計です。
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Sql( "SELECT  " +
					"COUNT(1) " +
				"FROM " +
					"hire_purchase_details " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND term_id =/*termId*/ " +
					"AND sales_no =/*salesNo*/ " +
					"AND sales_details_no =/*salesDetailsNo*/ "
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo", "salesDetailsNo"})
	public int countHirePurchaseDetailsSmmfp(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo);

	/**
	 * 月会費を解約する際の売掛金支払履歴を取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Sql( "SELECT  " +
				"* FROM " +
					"hire_purchase_details " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND term_id =/*termId*/ " +
					"AND sales_no =/*salesNo*/ " +
					"AND sales_details_no =/*salesDetailsNo*/ "
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo", "salesDetailsNo"})
	public HirePurchaseDetailsDto selectHirePurchaseDetailsSmmfp(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo);

	/**
	 * ダミー入金フラグの更新
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @param hpRoundNo
	 * @param paymentDummyFlag
	 * @return
	 */
	@Sql(
		"UPDATE " +
			"hire_purchase_details " +
		"SET " +
			"dummy_payment_flag = /*dummyPaymentFlag*/, " +
			"upd_user = /*haUserId*/, " +
			"upd_date = current_timestamp " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND term_id =/*termId*/ " +
		"AND sales_no =/*salesNo*/ " +
		"AND sales_details_no =/*salesDetailsNo*/ " +
		"AND hp_round_no =/*hpRoundNo*/ "
	)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo", "salesDetailsNo", "hpRoundNo", "dummyPaymentFlag", "haUserId"})
	public int updateDummyFlagPayment(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo, Integer hpRoundNo, boolean dummyPaymentFlag, String haUserId);
}
