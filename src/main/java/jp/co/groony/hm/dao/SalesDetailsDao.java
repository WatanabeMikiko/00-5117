/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.RezeptLinkDto;
import jp.co.groony.hm.dto.SalesDetailsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 売上明細テーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=SalesDetailsDto.class)
public interface SalesDetailsDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<SalesDetailsDto> selectAll();

	/**
	 * 主キーによる検索（売上仕様変更：主キー）
	 * @param companyCd
	 * @param officeCd
	 * @param sadTermId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Arguments( { "company_cd", "office_cd", "sad_term_id", "sales_no","sales_details_no" })
	public SalesDetailsDto selectById(Integer companyCd, Integer officeCd,String sadTermId, Integer salesNo, Integer salesDetailsNo);

	/**
	 * 顧客コード、日付、会員No、売上Noで、売上詳細情報取得
	 * @author fukuie
	 * @param kokyakuCd
	 * @param salSalesDate
	 * @param kaiinNo
	 * @param salesNo
	 * @return
	 */
	@Sql(
			"SELECT s1.kokyaku_cd,s1.sales_no,s2.sad_goods_name ,s2.sad_goods_total AS sadGoodsTotal,sum(s2.sad_discount) AS sadDiscount " +
			"FROM " +
			"( " +
			"	SELECT ko.kokyaku_cd,sa.* " +
			"	FROM sales sa,kokyaku ko " +
			"	WHERE sa.company_cd = ko.company_cd " +
			"	AND ko.kokyaku_cd = /*kokyakuCd*/ " +
			"	AND sa.sal_kaiin_no = /*kaiinNo*/ " +
			"	AND sa.sales_no = /*salesNo*/ " +
			"	AND to_char(sal_sales_date,'yyyy/MM/dd') = /*salSalesDate*/ " +
			") s1,sales_details s2 " +
			"WHERE s1.company_cd = s2.company_cd " +
			"AND s1.sales_no = s2.sales_no " +
			"AND s1.office_cd = s2.office_cd " +
			"GROUP BY s1.kokyaku_cd,s2.sad_goods_name,s2.sad_goods_total,s1.sales_no "
			)
	@Arguments( { "kokyakuCd","salSalesDate","kaiinNo","salesNo" })
	public List<SalesDetailsDto>selectByKoSalDate(Integer kokyakuCd,String salSalesDate,String kaiinNo,Integer salesNo);

	/**
	 * 会員No、売上営業日で、売上詳細情報取得
	 * @param companyCd
	 * @param officeCd
	 * @param salKaiinNo
	 * @param salOpenDate
	 * @return
	 */
	@Sql(	"SELECT " +
				"sad.* " +
			"FROM " +
				"sales sal " +
			"INNER JOIN " +
				"sales_details sad " +
			"ON " +
				"sal.company_cd = sad.company_cd " +
				"AND sal.sales_no = sad.sales_no " +
				"AND sal.office_cd = sad.office_cd " +
				"AND sal.sal_term_id = sad.sad_term_id " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_kaiin_no = /*salKaiinNo*/ " +
				"AND sal.sal_open_date = /*salOpenDate*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				"/*IF haUserId != null*/AND sal.sal_ha_user_id = /*haUserId*//*END*/ " +
				"AND NOT EXISTS ( " +	//売掛金支払を除く
					"SELECT 1 FROM hire_purchase_receipt hpr " +
					"WHERE hpr.company_cd =sal.company_cd " +
					"AND hpr.office_cd = sal.office_cd " +
					"AND hpr.term_id = sal.sal_term_id " +
					"AND hpr.sales_no = sal.sales_no " +
				") " +
				"AND NOT EXISTS ( " +	//返品元を除く
					"SELECT 1 FROM sales s1 " +
					"WHERE s1.company_cd =sal.company_cd " +
					"AND s1.sal_returned_office_cd = sal.office_cd " +
					"AND s1.sal_returned_term_id = sal.sal_term_id " +
					"AND s1.sal_returned_resheet_no = sal.sales_no " +
				") " +
				"AND sal.sal_sale_proceeds >= 0 "	//返品・マイナス会計を除く
			)
	@Arguments( { "companyCd","officeCd","salKaiinNo","salOpenDate", "haUserId"})
	public List<SalesDetailsDto> selectByOpenDateKaiinNo(Integer companyCd,Integer officeCd,String salKaiinNo,Timestamp salOpenDate, String haUserId);

	/**
	 * 会員Noで、売上詳細情報取得
	 * @param companyCd
	 * @param salKaiinNo
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(	"SELECT sd.*, " +
				   "( SELECT gop.gds_goods_name " +
				      "FROM goods_of_period gop " +
				     "WHERE gop.company_cd = /*companyCd*/ " +
				       "AND gop.gds_goods_id = sd.sad_goods_id " +
				       "AND gop.op_start_date <= s2.sal_sales_date " +
				       "AND gop.op_end_date > s2.sal_sales_date ) gds_goods_name " +
			  "FROM (SELECT s. * " +
					  "FROM sales s " +
					 "WHERE s.company_cd = /*companyCd*/ " +
					   "AND s.sal_kaiin_no = /*salKaiinNo*/ " +
					   "AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_ASC*/ORDER BY s.sal_sales_date ASC, s.reg_date ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_DESC*/ORDER BY s.sal_sales_date DESC, s.reg_date DESC/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ ) s2 " +
			"INNER JOIN sales_details sd " +
			   "ON s2.company_cd = sd.company_cd " +
			  "AND s2.office_cd = sd.office_cd " +
			  "AND s2.sal_term_id = sd.sad_term_id " +
			  "AND s2.sales_no = sd.sales_no " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_ASC*/ORDER BY s2.sal_sales_date ASC, s2.reg_date ASC, sd.sales_details_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_DESC*/ORDER BY s2.sal_sales_date DESC, s2.reg_date DESC, sd.sales_details_no ASC/*END*/ "
			)
	@Arguments( { "companyCd", "salKaiinNo", "sortType", "dispCntFrom", "dispCnt" })
	public List<SalesDetailsDto> selectByCompanyCdSalKaiinNo(Integer companyCd, String salKaiinNo, String sortType, int dispCntFrom, int dispCnt);


	/**
	 * sales_detailsからsales_groupのデータを生成（インポート処理で使用）
	 * @param companyCd
	 * @param salesNo
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT" +
				" sds.sales_no"+
				",sds.company_cd" +
				",sds.office_cd" +
				",sds.sad_term_id" +
				",sds.sad_goods_group" +
				",gg.goods_group_name" +
				",sds.sad_amount" +
				",sds.sad_goods_price" +
				",sds.sad_goods_total" +
			" FROM" +
				" sales_details sds" +
			" INNER JOIN" +
				" goods_group gg" +
			" ON" +
				" gg.goods_group = sds.sad_goods_group" +
			" AND" +
				" gg.company_cd = sds.company_cd" +
			" WHERE" +
				" sds.company_cd = /*companyCd*/" +
			" AND" +
				" sds.sales_no = /*salesNo*/" +
			" AND" +
				" sds.office_cd = /*officeCd*/" +
			" AND" +
				" sds.sad_term_id = /*termId*/"
	)
	@Arguments( { "companyCd", "salesNo", "officeCd", "termId" })
	public List<SalesDetailsDto> getSalesGroup(Integer companyCd,Integer salesNo ,Integer officeCd, String termId);

	/**
	 * 売上Noから取得
	 * @param companyCd
	 * @param officeCd
	 * @param sadTermId
	 * @param salesNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"sales_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND sad_term_id = /*sadTermId*/ " +
				"AND sales_no = /*salesNo*/ "
	)
	@Arguments( { "companyCd", "officeCd", "sadTermId", "salesNo" })
	public List<SalesDetailsDto> selectBySalesNo(Integer companyCd, Integer officeCd, String sadTermId, Integer salesNo);

	/**
	 * 売上Noから取得 [売上明細でソート]
	 * @param companyCd
	 * @param officeCd
	 * @param sadTermId
	 * @param salesNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"sales_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND sad_term_id = /*sadTermId*/ " +
				"AND sales_no = /*salesNo*/ " +
			"ORDER BY sales_details_no "
	)
	@Arguments( { "companyCd", "officeCd", "sadTermId", "salesNo" })
	public List<SalesDetailsDto> selectBySalesNoSortSalesDetailsNo(Integer companyCd, Integer officeCd, String sadTermId, Integer salesNo);

	/**
	 * 売上Noから取得 [利用チャージ金額の逆順ソート]
	 * @param companyCd
	 * @param officeCd
	 * @param sadTermId
	 * @param salesNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"sales_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND sad_term_id = /*sadTermId*/ " +
				"AND sales_no = /*salesNo*/ " +
			"ORDER BY sad_use_charge DESC "
	)
	@Arguments( { "companyCd", "officeCd", "sadTermId", "salesNo" })
	public List<SalesDetailsDto> selectBySalesNoSortCharge(Integer companyCd, Integer officeCd, String sadTermId, Integer salesNo);

	/**
	 * 売上明細データシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('sales_details_sales_details_no_seq') AS SEQ")
	public Integer getCurrvalSalesDetailsNoSeq();

	/**
	 * 売上明細データシーケンス新規採番
	 * @return
	 */
	@Sql("SELECT NEXTVAL('sales_details_sales_details_no_seq') AS SEQ")
	public Integer getNextvalSalesDetailsNoSeq();

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	@NoPersistentProperty("salesDetailsNo")
	public int insert(SalesDetailsDto dto);

	/**
	 * 登録（インポート用）
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insertNoProperty(SalesDetailsDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(SalesDetailsDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(SalesDetailsDto dto);

	@Sql(	"DELETE FROM " +
				"sales_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND" +
				" office_cd = /*officeCd*/ " +
			"AND" +
				" sales_no = /*salesNo*/ "
		)
	@Arguments( { "salesNo" })
	public int deleteBySalesNo(Integer companyCd, Integer salesNo, Integer officeCd);

	/**
	 * 商品別日別集計処理対象売上日時
	 * @return
	 */
	@Sql(
        "select " +
        "max(upd_date) " +
        "from " +
        "sales_details " +
        "where " +
        "(sad_goods_daily_sales_totale_flg is null or sad_goods_daily_sales_totale_flg = false)" +
		"/*IF companyCd != null*/ and company_cd = /*companyCd*//*END*/"
	)
	@Arguments( { "companyCd" })
	public Timestamp getNoCommitGoodsDailyMaxUpdDate(Integer companyCd);

	/**
	 * 商品別月別集計処理対象売上日時
	 * @return
	 */
	@Sql(
        "select " +
        "max(upd_date) " +
        "from " +
        "sales_details " +
        "where " +
        "(sad_goods_monthly_sales_totale_flg is null or sad_goods_monthly_sales_totale_flg = false)" +
		"/*IF companyCd != null*/ and company_cd = /*companyCd*//*END*/ " +
        "AND sad_open_date != current_date " //当日は含めない
	)
	@Arguments( { "companyCd" })
	public Timestamp getNoCommitGoodsMonthlyMaxUpdDate(Integer companyCd);

	/**
	 * 商品別日別売上集計済みフラグを更新
	 * @return
	 */
	@Sql(
        "update sales_details sd " +
        "set sad_goods_daily_sales_totale_flg = true " +
        "FROM sales_details_tax sdt " +
        "where " +
        "sd.company_cd = sdt.company_cd " +
        "AND sd.office_cd = sdt.office_cd " +
        "AND sd.sad_term_id = sdt.term_id " +
        "AND sd.sales_no = sdt.sales_no " +
        "AND sd.sales_details_no = sdt.sales_details_no " +
        "AND to_char(sd.upd_date, 'YYYYMMDDHH24MISSMS') <= /*targetDateStr*/ " +
        "and (sd.sad_goods_daily_sales_totale_flg is null or sd.sad_goods_daily_sales_totale_flg = false)" +
		"/*IF companyCd != null*/ and sd.company_cd = /*companyCd*//*END*/"
		)
	@Arguments( { "targetDateStr", "companyCd" })
	public int updateGoodsDailySalesTotaleFlg(String targetDateStr, Integer companyCd);

	/**
	 * 商品別月別売上集計済みフラグを更新
	 * @return
	 */
	@Sql(
        "update sales_details sd " +
        "set sad_goods_monthly_sales_totale_flg = true " +
        "FROM sales_details_tax sdt " +
        "where " +
        "sd.company_cd = sdt.company_cd " +
        "AND sd.office_cd = sdt.office_cd " +
        "AND sd.sad_term_id = sdt.term_id " +
        "AND sd.sales_no = sdt.sales_no " +
        "AND sd.sales_details_no = sdt.sales_details_no " +
        "AND to_char(sd.upd_date, 'YYYYMMDDHH24MISSMS') <= /*targetDateStr*/ " +
        "and (sd.sad_goods_monthly_sales_totale_flg is null or sd.sad_goods_monthly_sales_totale_flg = false)" +
		"/*IF companyCd != null*/ and sd.company_cd = /*companyCd*//*END*/ " +
        "AND sd.sad_open_date != current_date " //当日は含めない
		)
	@Arguments( { "targetDateStr", "companyCd" })
	public int updateGoodsMonthlySalesTotaleFlg(String targetDateStr, Integer companyCd);

	/**
	 * 売上Noから取得
	 * @param companyCd
	 * @param officeCd
	 * @param sadTermId
	 * @param salesNo
	 * @return
	 */
	@Sql(" SELECT " +
			"     sd.company_cd AS company_cd " +
			"   , sd.office_cd AS office_cd " +
			"   , sd.sad_term_id AS sad_term_id " +
			"   , sd.sales_no AS sales_no " +
			"   , sd.sales_details_no AS sales_details_no " +
			"   , sd.sad_goods_price AS sad_goods_price " +
			"   , sd.sad_sale_proceeds AS sad_sale_proceeds " +
			"   , sd.sad_use_charge AS sad_use_charge " +
			"   , sd.sad_sale_price AS sad_sale_price " +
			"   , sd.sad_sale_percent AS sad_sale_percent " +
			"   , sd.sad_time_sale_price AS sad_time_sale_price " +
			"   , sd.sad_time_sale_percent AS sad_time_sale_percent " +
			"   , sd.sad_amount AS sad_amount " +
			"   , sd.sad_discount AS sad_discount " +
			"   , sd.sad_discount_coupon AS sad_discount_coupon " +
			"   , sd.sad_discount_all AS sad_discount_all " +
			"   , sd.sad_goods_name AS sad_goods_name " +
			"   , ss.ha_user_id as sales_goods_tantou_id " +
			"   , hu.ha_user_name as sales_goods_tantou_name " +
			"   , hu.ha_user_sex as sales_goods_tantou_sex" + 
			" FROM " +
			"   sales_details sd " +
			" LEFT OUTER JOIN sales_staff ss ON " + 
			"   (ss.company_cd = sd.company_cd " + 
			"   AND ss.office_cd = sd.office_cd " + 
			"   AND ss.term_id = sd.sad_term_id " + 
			"   AND ss.sales_no = sd.sales_no " + 
			"   AND ss.sales_details_no = sd.sales_details_no " + 
			"   AND ss.delete_flg != true " + 
			"   AND ss.allotment_rate > 0 " + 
			"and not exists ( " +
			"select " +
				"1 " +
			"from " +
				"sales s " +
			"where " +
				"s.company_cd = ss.company_cd " +
				"and s.sal_returned_office_cd = ss.office_cd " +
				"and s.sal_returned_term_id = ss.term_id " +
				"and s.sal_returned_resheet_no = ss.sales_no) " +
				") " +
			" LEFT OUTER JOIN hansoku_user hu ON  " +
			"   sd.company_cd = hu.company_cd " +
			"   AND ss.ha_user_id = hu.ha_user_id " +
			" WHERE " +
			"   sd.company_cd = /*companyCd*/  " +
			"   AND sd.office_cd = /*officeCd*/  " +
			"   AND sd.sad_term_id = /*sadTermId*/  " +
			"   AND sd.sales_no = /*salesNo*/ " +
			" ORDER BY " +
			"   sales_details_no ASC ")
	@Arguments( { "companyCd", "officeCd", "sadTermId", "salesNo" })
	public List<SalesDetailsDto> selectListBySalesNo(Integer companyCd, Integer officeCd, String sadTermId, Integer salesNo);

	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * 未集計の商品の消費税を取得
	 * @param targetDateStr 処理日
	 * @param companyCd 会社コード
	 * @return
	 */
	@Sql(
			"SELECT " +
			"     sd.company_cd AS companyCd " +
			"    ,sd.office_cd AS officeCd " +
			"    ,sd.sales_no AS salesNo " +
			"    ,sd.sales_details_no AS salesDetailNo " +
			"    ,sd.sad_goods_id AS sadGoodsId " +
			"    ,sd.sad_sale_proceeds AS sadSaleProceeds " +
			"    ,trunc(sad_sale_proceeds * ( " +
			"               SELECT sal_consumption_tax_rate " +
			"               FROM sales " +
			"               WHERE sd.company_cd = sales.company_cd " +
			"                 AND sd.office_cd=sales.office_cd " +
			"                 AND sd.sad_term_id=sales.sal_term_id " +
			"                 AND sd.sales_no=sales.sales_no " +
			"               LIMIT 1) " +
			"            / (100 + " +
			"                (SELECT sal_consumption_tax_rate " +
			"                 FROM sales " +
			"                 WHERE sd.company_cd = sales.company_cd " +
			"                   AND sd.office_cd=sales.office_cd " +
			"                   AND sd.sad_term_id=sales.sal_term_id " +
			"                   AND sd.sales_no=sales.sales_no " +
			"                 LIMIT 1))) AS detailTax " +
			"    ,sal.sal_consumption_tax AS salConsumptionTax " +
			"    ,sd.sad_open_date AS sadOpenDate " +
			"FROM sales_details sd " +
			"INNER JOIN sales sal " +
			"ON " +
			"      sd.company_cd = sal.company_cd " +
			"  AND sd.office_cd = sal.office_cd " +
			"  AND sd.sales_no = sal.sales_no " +
			"WHERE " +
			"to_char(sd.upd_date, 'YYYYMMDDHH24MISSMS') <= /*targetDateStr*/ " +
			"AND (sad_goods_daily_sales_totale_flg is null or sad_goods_daily_sales_totale_flg = false) " +
			"AND sd.company_cd = /*companyCd*/ " +
			"ORDER BY " +
			"    sd.office_cd " +
			"   ,sd.sales_no " +
			"   ,sd.sales_details_no " +
			" "
			)
	@Arguments( { "targetDateStr", "companyCd" })
	public List<SalesDetailsDto> selectConsumptionTax(String targetDateStr, Integer companyCd);
	/* Add end n.shinki 日本ビューティ対応 */


	/**
	 * 売上営業日からレセコン連携売上詳細情報取得
	 * @param companyCd
	 * @param officeCd
	 * @param salOpenDate
	 * @return
	 */
	@Sql(
			"SELECT " +
				"insr_cnt.insurance_kbn, " +	//保険区分
//				"CAST(kk.kokyaku_cd AS TEXT), " +	//顧客コード,
				"kk.kya_primary_kokyaku_cd, " +	//顧客コード(レセコン連携用顧客コード),
				"kk.kya_kaiin_no, " +			//患者ID
				"kk.kya_public_kaiin_no, " +	//公開会員番号
				"kk.kya_name, " +				//顧客名
				"kk.kya_furigana, " +			//フリガナ
				"kk.kya_sex, " +				//性別（1：男、2：女）
				"kk.kya_birthday, " + 			//誕生日（設立日）
				"kk.kya_post_no1, " + 			//郵便番号
				"kk.kya_add_cd, " +				//都道府県コード
				"kk.kya_address1, " +			//住所１
				"kk.kya_address2, " +			//住所２
				"kk.kya_address3, " +			//住所３
				"kk.kya_tel_search " +			//検索用電話番号

			"FROM ( " + //連携対象となる保険区分リストを集約

				"SELECT " +
					"company_cd, " +
					"sal_kaiin_no, " +
					"insurance_kbn, " +
					"count(*) " +
				"FROM ( " +	//連携対象となる保険区分のリスト

					"SELECT " +
						"sal.company_cd, " +
					   "(CASE " +
							"WHEN COALESCE(res.insurance_kbn, '0') != '0' THEN CAST(COALESCE(res.insurance_kbn, '0') AS integer) " + //レセコン連携保険区分
							"WHEN gg.sales_grouping_cd = '" + HmConst.SALES_GROUPING_CD_GROUP_OF_ACUPRESSURE_INSURANCE + "' THEN 1 " + //柔整(健康保険)
							"WHEN gg.sales_grouping_cd = '" + HmConst.SALES_GROUPING_CD_GROUP_OF_ACUPUNCTURE_INSURANCE_INSIDE + "' THEN 4 " + //鍼灸(健康保険)
							"WHEN gg.sales_grouping_cd = '" + HmConst.SALES_GROUPING_CD_GROUP_OF_ACUPUNCTURE_INSURANCE_VISIT + "' THEN 4 " + //鍼灸(健康保険)
							"WHEN gg.sales_grouping_cd = '" + HmConst.SALES_GROUPING_CD_GROUP_OF_TRAFFIC_ACCIDENT + "' THEN 0 " + //交通事故(柔整・鍼灸判別不明)
							"WHEN gg.sales_grouping_cd = '" + HmConst.SALES_GROUPING_CD_GROUP_OF_WORKMENS_ACCIDENT + "' THEN 0 " + //労働災害(柔整・鍼灸判別不明)
							"WHEN gg.sales_grouping_cd = '" + HmConst.SALES_GROUPING_CD_GROUP_OF_MEDICAL_SUBSIDY + "' THEN 0 " + //医療助成(柔整・鍼灸判別不明)
							"ELSE -1 " + //このケースはない
						"END) AS insurance_kbn, " +
						"sal.sal_kaiin_no " +
					"FROM " +
						"sales sal " +

					"INNER JOIN " +
						"sales_details sd " +
					"ON " +
						"sal.company_cd = sd.company_cd " +
					"AND " +
						"sal.office_cd = sd.office_cd " +
					"AND " +
						"sal.sal_term_id = sd.sad_term_id " +
					"AND " +
						"sal.sales_no = sd.sales_no " +

					"LEFT JOIN " +
						"reservation res " +
					"ON " +
						"sal.company_cd = res.company_cd " +
					"AND " +
						"sal.office_cd = res.sal_office_cd " +
					"AND " +
						"sal.sal_term_id = res.sal_term_id " +
					"AND " +
						"sal.sales_no = res.sales_no " +

					"INNER JOIN " +
						"goods gd " +
					"ON " +
						"sd.company_cd = gd.company_cd " +
					"AND " +
						"sd.sad_goods_id = gd.gds_goods_id " +

					"INNER JOIN " + //商品グループの絞込み
						"goods_group gg " +
					"ON " +
						"sal.company_cd = gg.company_cd " +
					"AND " +
						"sd.sad_goods_group = gg.goods_group " +

					"WHERE " + //会社コード、店舗コード、営業日を指定
						"sal.company_cd = /*companyCd*/ " +		 //会社コード
					"AND " +
						"sal.office_cd = /*officeCd*/ " +		 //店舗コード
					"AND " +
						"to_char(sal.sal_open_date,'yyyy-mm-dd') = /*salOpenDate*/ " + //営業日
					"AND " +
						"((gg.sales_grouping_cd " +				 //レセコン連携対象
					"IN	( " +
						"'" + HmConst.SALES_GROUPING_CD_GROUP_OF_ACUPRESSURE_INSURANCE + "', " + //柔整
						"'" + HmConst.SALES_GROUPING_CD_GROUP_OF_ACUPUNCTURE_INSURANCE_INSIDE + "', " + //鍼灸院内
						"'" + HmConst.SALES_GROUPING_CD_GROUP_OF_ACUPUNCTURE_INSURANCE_VISIT + "', " + //鍼灸訪問
						"'" + HmConst.SALES_GROUPING_CD_GROUP_OF_TRAFFIC_ACCIDENT + "', " + //交通事故
						"'" + HmConst.SALES_GROUPING_CD_GROUP_OF_WORKMENS_ACCIDENT + "', " + //労働災害
						"'" + HmConst.SALES_GROUPING_CD_GROUP_OF_MEDICAL_SUBSIDY + "' "  + //医療助成
					")) " +
					"OR " +
					"   (gd.gds_health_insurance_treatment_kbn = '1')) " +

				") insr " +

				"GROUP BY " +
					"company_cd, sal_kaiin_no, insurance_kbn " +

			") insr_cnt " +

			"LEFT JOIN " + //顧客情報の取得
				"kokyaku kk " +
			"ON " +
				"insr_cnt.company_cd = kk.company_cd " +
			"AND " +
				"insr_cnt.sal_kaiin_no = kk.kya_kaiin_no " +

			"ORDER BY " +
				"kk.kya_furigana, insr_cnt.insurance_kbn "

			)
	@Arguments( { "companyCd","officeCd","salOpenDate" })
	public List<RezeptLinkDto> selectRezeptLinkListByOpenDate(Integer companyCd,Integer officeCd,String salOpenDate);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE sales_details tb1 " +
		"SET sync_kbn = '9', " +
			"upd_user = '" + HmConst.BATCH_SYSTEM_USERID + "', " +
			"upd_date = CURRENT_TIMESTAMP " +
		"FROM data_archive_sales tb2 " +
		"WHERE tb1.company_cd = tb2.company_cd " +
			"AND tb1.office_cd = tb2.office_cd " +
			"AND tb1.sad_term_id = tb2.term_id " +
			"AND tb1.sales_no = tb2.sales_no " +
			"AND tb1.sync_key_date != '1900-01-01 00:00:00' AND tb1.sync_kbn != '9' " // 同期外や対処済みを除く
	)
	@Arguments({})
	public void updateDataArchiveSyncKbn();

	/**
	 * 期間売上テンポラリ作成 (sad_1day_temp) ... 1日分
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"sad_1day_temp AS " +
			"SELECT " +
				"* " +
			"FROM " +
				"sales_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND sad_open_date = /*openDate*/ ")
	@Arguments({ "companyCd", "officeCd", "openDate" })
	public void create1DayTemp(Integer companyCd, Integer officeCd, Timestamp openDate);

	/**
	 * 期間売上テンポラリ削除 (sad_1day_temp) ... 1日分
	 *
	 */
	@Sql("DROP TABLE IF EXISTS sad_1day_temp ")
	public void delete1DayTemp();

	/**
	 * 指定された顧客が特定の商品を購入した売上明細を取得する
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param goodsId 商品ID
	 * @return 売上明細の一覧
	 */
	@Sql( "SELECT d.*"
		+  " FROM sales_details d"
		+ " INNER JOIN sales s"
		+    " ON d.company_cd = s.company_cd"
		+   " AND d.office_cd = s.office_cd"
		+   " AND d.sad_term_id = s.sal_term_id"
		+   " AND d.sales_no = s.sales_no"
		+ " WHERE s.company_cd = /*companyCd*/"
		+   " AND s.sal_kaiin_no = /*kaiinNo*/"
		+   " AND d.sad_goods_id = /*goodsId*/"
		+ " ORDER BY"
		+       " d.sales_no"
		+      ", d.sales_details_no"
		)
	@Arguments({"companyCd", "kaiinNo", "goodsId"})
	public List<SalesDetailsDto> selectByGoods(Integer companyCd, String kaiinNo, String goodsId);
	
	/**
	 * 月額チケットを解約した場合の販売明細の集計です。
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
					"sales_details " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND sad_term_id =/*termId*/ " +
					"AND sales_no =/*salesNo*/ " +
					"AND sales_details_no =/*salesDetailsNo*/ " 
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo", "salesDetailsNo"})
	public int countSalesDatailsSmmfp(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo);
	
	/**
	 * 月額券の解約時の販売明細の削除。
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Sql( "DELETE  " +
				"FROM " +
					"sales_details " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND sad_term_id =/*termId*/ " +
					"AND sales_no =/*salesNo*/ " +
					"AND sales_details_no =/*salesDetailsNo*/ " 
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo", "salesDetailsNo"})
	public int deleteSalesDatailsSmmfp(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo);
}
