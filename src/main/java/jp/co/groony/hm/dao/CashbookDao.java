/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CashbookDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author s.hanzawa
 *
 */
@S2Dao(bean=CashbookDto.class)
public interface CashbookDao {

	
	/**
	 * 共通で使用するSQL文(仕訳帳形式用)
	 */
	public static final String SELECT_CASHBOOK_COMMON_SQL_JOURNAL =
			"FROM " +
			"cashbook " +
			"WHERE " +
			"company_cd = /*companyCd*/ " +
			"/*IF officeCd!=null*/AND office_cd = /*officeCd*//*END*/  " +
			"/*IF officeCd==null*/AND office_cd in /*schOfficeCdList*/(1,2)/*END*/  " +
			"AND to_char(create_date, 'yyyymmddhh24miss') >= /*searchFromDate*/ " +
			"AND to_char(create_date, 'yyyymmddhh24miss') < /*searchToDate*/ " +
			"AND (note = 'manual' or journal_name = '売上' )" +
			"AND delete_flag = false ";

	/**
	 * 共通で使用するSQL文(現金出納形式用)
	 */
	public static final String SELECT_CASHBOOK_COMMON_SQL_CASHBOOK =
			"FROM " +
			"cashbook " +
			"WHERE " +
			"company_cd = /*companyCd*/ " +
			"/*IF officeCd!=null*/AND office_cd = /*officeCd*//*END*/  " +
			"/*IF officeCd==null*/AND office_cd in /*schOfficeCdList*/(1,2)/*END*/  " +
			"/*IF managementType==2*/AND note = 'manual'/*END*/  " +
			"AND to_char(create_date, 'yyyymmddhh24miss') >= /*searchFromDate*/ " +
			"AND to_char(create_date, 'yyyymmddhh24miss') < /*searchToDate*/ " +
			"AND delete_flag = false ";

	/**
	 * 共通で使用するSQL文(仕訳帳形式用)
	 */
	public static final String SELECT_CASHBOOK_COMMON_SQL =
		"/*IF !outputFormFlag*/" + SELECT_CASHBOOK_COMMON_SQL_JOURNAL + "/*END*/  " +
		"/*IF outputFormFlag*/" + SELECT_CASHBOOK_COMMON_SQL_CASHBOOK + "/*END*/  ";

	/**
	 * 全件検索SQL
	 * 
	 * @return
	 */
	public CashbookDto[] selectAll();

	/**
	 * プライマリーKey検索SQL
	 * 
	 * @param companyCd      会社コード
	 * @param officeCd       店舗コード
	 * @param ptTermId       端末ID
	 * @param cashbookCd
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "pt_term_id", "cashbook_cd" })
	public CashbookDto selectById(Integer companyCd, Integer officeCd,
			String ptTermId, Long cashbookCd);

	/**
	 * 会社コード、店舗コード検索SQL
	 * 
	 * @param companyCd       会社コード
	 * @param officeCd        店舗コード
	 * @param schOfficeCdList 検索可能店舗コードリスト
	 * @param searchFromDate  検索開始日時
	 * @param searchToDate    検索終了日時
	 * @param dispCntFrom     検索開始行数
	 * @param dispCnt         検索終了行数
	 * @param managementType  現在有効なmanagement_type(ドロア在高管理(1)・別管理(2))
	 * @param outputFormFlag  出力方法選択(現金出納形式(true)・仕訳帳形式(false))
	 * @return
	 */
	@Sql(
		"SELECT " +
		"* " +
		", CASE WHEN pt_term_id = '0' THEN 0 ELSE 1 END AS balance " +
		SELECT_CASHBOOK_COMMON_SQL +
		"ORDER BY office_cd, create_date, balance, cashbook_cd, reg_date " +
		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
			)
	@Arguments({ "companyCd", "officeCd", "schOfficeCdList", "searchFromDate", "searchToDate", "dispCntFrom", "dispCnt", "managementType", "outputFormFlag" })
	public List<CashbookDto> selectCashbookListLimit(
			Integer companyCd, Integer officeCd, List<Integer> schOfficeCdList, String searchFromDate, String searchToDate, int dispCntFrom, int dispCnt, int managementType, boolean outputFormFlag);

	/**
	 * 会社コード、店舗コード検索SQL
	 * 
	 * @param companyCd       会社コード
	 * @param officeCd        店舗コード
	 * @param schOfficeCdList 検索可能店舗コードリスト
	 * @param searchFromDate  検索開始日時
	 * @param searchToDate    検索終了日時
	 * @param dispCnt         検索行数
	 * @param managementType  現在有効なmanagement_type(ドロア在高管理(1)・別管理(2))
	 * @param outputFormFlag  出力方法選択(現金出納形式(true)・仕訳帳形式(false))
	 * @return
	 */
	@Sql(
		"SELECT " +
		"* " +
		", CASE WHEN pt_term_id = '0' THEN 0 ELSE 1 END AS balance " +
		SELECT_CASHBOOK_COMMON_SQL +
		"ORDER BY office_cd, create_date, balance, cashbook_cd, reg_date " +
		"LIMIT /*dispCnt*/10"
			)
	@Arguments({ "companyCd", "officeCd", "schOfficeCdList", "searchFromDate", "searchToDate", "dispCnt", "managementType", "outputFormFlag" })
	public List<CashbookDto> selectPrevCashbookListLimit(
			Integer companyCd, Integer officeCd, List<Integer> schOfficeCdList, String searchFromDate, String searchToDate, int dispCnt, int managementType, boolean outputFormFlag);

	/**
	 * @param companyCd       会社コード
	 * @param officeCd        店舗コード
	 * @param schOfficeCdList 検索可能店舗コードリスト
	 * @param searchFromDate  検索開始日時
	 * @param searchToDate    検索終了日時
	 * @param managementType  現在有効なmanagement_type(ドロア在高管理(1)・別管理(2))
	 * @param outputFormFlag  出力方法選択(現金出納形式(true)・仕訳帳形式(false))
	 * @return
	 */
	@Sql(
			"SELECT " +
			"* " +
			", CASE WHEN pt_term_id = '0' THEN 0 ELSE 1 END AS balance " +
			SELECT_CASHBOOK_COMMON_SQL +
			"ORDER BY office_cd, create_date, balance, cashbook_cd, reg_date "
			)
	@Arguments({ "companyCd", "officeCd", "schOfficeCdList", "searchFromDate", "searchToDate", "managementType", "outputFormFlag" })
	public List<CashbookDto> selectCashbookListAll(
			Integer companyCd, Integer officeCd, List<Integer> schOfficeCdList, String searchFromDate, String searchToDate, int managementType, boolean outputFormFlag);

	/**
	 * 出納簿件数
	 *
	 * @param companyCd       会社コード
	 * @param officeCd        店舗コード
	 * @param schOfficeCdList 検索可能店舗コードリスト
	 * @param searchFromDate  検索開始日時
	 * @param searchToDate    検索終了日時
	 * @param managementType  現在有効なmanagement_type(ドロア在高管理(1)・別管理(2))
	 * @param outputFormFlag  出力方法選択(現金出納形式(true)・仕訳帳形式(false))
	 * @return
	 */
	@Sql(
        "select count(1) " +
		SELECT_CASHBOOK_COMMON_SQL

		)
	@Arguments({ "companyCd", "officeCd", "schOfficeCdList", "searchFromDate", "searchToDate", "managementType", "outputFormFlag" })
	public int selectCashbookCnt(
			Integer companyCd, Integer officeCd, List<Integer> schOfficeCdList, String searchFromDate, String searchToDate, int managementType, boolean outputFormFlag);

	/**
	 * 入出金額合計取得
	 *
	 * @param companyCd       会社コード
	 * @param officeCd        店舗コード
	 * @param schOfficeCdList 検索可能店舗コードリスト
	 * @param searchFromDate  検索開始日時
	 * @param searchToDate    検索終了日時
	 * @param managementType  現在有効なmanagement_type(ドロア在高管理(1)・別管理(2))
	 * @param outputFormFlag  出力方法選択(現金出納形式(true)・仕訳帳形式(false))
	 * @return
	 */
	@Sql(
			"select * " +
			"from " +
			"(SELECT sum(amount) as input_amount_summary " +
			SELECT_CASHBOOK_COMMON_SQL +
			" AND amount_kbn = '1') INPUT, " +
			"(SELECT sum(amount) as output_amount_summary " +
			SELECT_CASHBOOK_COMMON_SQL +
			" AND amount_kbn = '2') OUTPUT, " +
			"(SELECT sum(amount) as total_amount_summary " +
			SELECT_CASHBOOK_COMMON_SQL +
			") TOTAL "
		)
	@Arguments({ "companyCd", "officeCd", "schOfficeCdList", "searchFromDate", "searchToDate", "managementType", "outputFormFlag" })
	public CashbookDto selectCashbookAmountSummary(
			Integer companyCd, Integer officeCd, List<Integer> schOfficeCdList, String searchFromDate, String searchToDate, int managementType, boolean outputFormFlag);

	/**
	 * 追加
	 * @param cashbookDto
	 * @return
	 */
	public int insert(CashbookDto cashbookDto);

	/**
	 * 更新
	 * @param cashbookDto
	 * @return
	 */
	public int update(CashbookDto cashbookDto);

	/**
	 * 削除
	 * @param cashbookDto
	 * @return
	 */
	public int delete(CashbookDto cashbookDto);

	/**
	 * 売掛入金取消 商品券釣銭の作成判定
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param receivableOfficeCd
	 * @param receivableTermId
	 * @param receivableSalesNo
	 * @return true:作成済,false:未作成
	 */
	@Sql(
			"SELECT COUNT(1) > 0 \r\n" + 
			"FROM cashbook \r\n" + 
			"WHERE company_cd = /*companyCd*/327 \r\n" + 
			"AND cancel_hp_change_office_cd = /*officeCd*/496 \r\n" + 
			"AND cancel_hp_change_term_id = /*termId*/'1' \r\n " + 
			"AND cancel_hp_change_sales_no = /*salesNo*/2200135 "
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo" })
	public boolean isCancelHpChange(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

}
