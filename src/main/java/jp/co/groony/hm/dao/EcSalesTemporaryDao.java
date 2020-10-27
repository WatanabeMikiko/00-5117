/**
 *
 */
package jp.co.groony.hm.dao;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.EcSalesTemporaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=EcSalesTemporaryDto.class)
public interface EcSalesTemporaryDao {

	/**
	 * @return
	 */
	public EcSalesTemporaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param ecstNo
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"select * from ec_sales_temporary where company_cd = /*companyCd*/ and ecst_no = /*ecstNo*/ and office_cd = /*officeCd*/"
		)
	@Arguments({ "companyCd", "ecstNo", "officeCd" })
	public EcSalesTemporaryDto selectById(Integer companyCd, BigDecimal ecstNo, Integer officeCd);

	/**
	 * @param companyCd
	 * @param ecstNo
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"select * from ec_sales_temporary where company_cd = /*companyCd*/ and ecst_no = /*ecstNo*/ and office_cd = /*officeCd*/ and ecst_active_flg = false"
		)
	@Arguments({ "companyCd", "ecstNo", "officeCd" })
	public EcSalesTemporaryDto selectNotActiveById(Integer companyCd, BigDecimal ecstNo, Integer officeCd);

	/**
	 * @param ecSalesTemporaryDto
	 * @return
	 */
	public int insert(EcSalesTemporaryDto ecSalesTemporaryDto);

	/**
	 * @param ecSalesTemporaryDto
	 * @return
	 */
	public int update(EcSalesTemporaryDto ecSalesTemporaryDto);

	/**
	 * @param ecSalesTemporaryDto
	 * @return
	 */
	public int delete(EcSalesTemporaryDto ecSalesTemporaryDto);


	/**
	 * 状態の検索条件
	 */
	public static final String SEARCH_ECST_STATUS =
		"/*IF schEcstStatus ==1*/and est.ecst_status = /*schEcstStatus*//*END*/ " +
		"/*IF schEcstStatus ==2*/and est.ecst_status = /*schEcstStatus*//*END*/ " +
		"/*IF schEcstStatus ==3*/and est.ecst_status = /*schEcstStatus*//*END*/ " +
		"/*IF schEcstStatus ==4*/and est.ecst_status = /*schEcstStatus*//*END*/ " +
		"/*IF schEcstStatus ==5*/and est.delivery_complete_flg = true/*END*/ " +
		"/*IF schEcstStatus ==6*/and est.delivery_complete_flg = false/*END*/ " +
		"/*IF schEcstStatus ==7*/and est.sales_account_complete_flg = false/*END*/ " +
		"/*IF schEcstStatus ==8*/and est.sales_account_complete_flg = true/*END*/ ";

	/**
	 * 会社コード、検索条件により一覧件数取得
	 * @return
	 */
	@Sql(
		"select count(1) from ec_sales_temporary est " +
		"left outer join kokyaku k on (est.ecst_kokyaku_cd = k.kokyaku_cd) " +
		"left outer join office ofc on (est.office_cd = ofc.office_cd) " +
		"left outer join ec_sales_temporary_detail estd on (est.company_cd = estd.company_cd and est.office_cd = estd.office_cd and est.ecst_no = estd.ecst_no) " +
		"where " +
		"est.company_cd = /*companyCd*/ and est.ecst_active_flg = true " +
		"/*IF schOfficeCd !=null*/and  ofc.office_cd = /*schOfficeCd*//*END*/ " +
		"/*IF schEcstNo !=null*/and  est.ecst_no = /*schEcstNo*//*END*/ " +
		"/*IF schEcstSalesDateFrom !=null*/and  DATE_TRUNC('day', est.ecst_sales_date) >= /*schEcstSalesDateFrom*//*END*/ " +
		"/*IF schEcstSalesDateTo !=null*/and DATE_TRUNC('day', est.ecst_sales_date) <= /*schEcstSalesDateTo*//*END*/ " +
		SEARCH_ECST_STATUS +
		"/*IF schEcstKyaName !=null*/and (est.ecst_kya_name_sei || ' ' || ecst_kya_name_mei like '%' || /*schEcstKyaName*/ || '%' or est.ecst_kya_name_sei || '　' || ecst_kya_name_mei like '%' || /*schEcstKyaName*/ || '%')/*END*/ " +
		"/*IF schGoodsId !=null*/and  estd.ecstd_public_goods_cd like /*schGoodsId*/'' || '%'/*END*/ "
		)
	@Arguments( { "companyCd", "schEcstSalesDateFrom", "schEcstSalesDateTo", "schEcstStatus", "schEcstKyaName", "schEcstNo", "schOfficeCd", "schGoodsId" })
	public int selCountBySchKey(Integer companyCd,
			Timestamp schEcstSalesDateFrom, Timestamp schEcstSalesDateTo, String schEcstStatus, String schEcstKyaName, BigDecimal schEcstNo, Integer schOfficeCd, String schGoodsId);

	/**
	 * 会社コード、検索条件により一覧取得
	 * @return
	 */
	@Sql(
		"select distinct est.*, " +
		"k.kya_kbn as kya_kbn, " +

    	"case " +
    	"when 7 < char_length(ecst_kya_name_sei || ' ' || ecst_kya_name_mei) then " +
    		"substr(ecst_kya_name_sei || ' ' || ecst_kya_name_mei,1,7) || '...' " +
    	"else " +
    		"ecst_kya_name_sei || ' ' || ecst_kya_name_mei " +
    	"end as ecst_kya_name_cut, " +

    	"case " +
    	"when 8 < char_length(csp_delivery_company_name) then " +
    		"substr(csp_delivery_company_name,1,8) || '...' " +
    	"else " +
    		"csp_delivery_company_name " +
    	"end as csp_delivery_company_name_cut, " +

    	"case " +
    	"when 11 < char_length(ofc.of_name) then " +
    		"substr(ofc.of_name,1,11) || '...' " +
    	"else " +
    		"ofc.of_name " +
    	"end as of_name_cut " +

		"from ec_sales_temporary est " +
		"left outer join kokyaku k on (est.ecst_kokyaku_cd = k.kokyaku_cd) " +
		"left outer join office ofc on (est.office_cd = ofc.office_cd) " +
		"left outer join ec_sales_temporary_detail estd on (est.company_cd = estd.company_cd and est.office_cd = estd.office_cd and est.ecst_no = estd.ecst_no) " +
		"where " +
		"est.company_cd = /*companyCd*/ and est.ecst_active_flg = true " +
		"/*IF schOfficeCd !=null*/and  ofc.office_cd = /*schOfficeCd*//*END*/ " +
		"/*IF schEcstNo !=null*/and est.ecst_no = /*schEcstNo*//*END*/ " +
		"/*IF schEcstSalesDateFrom !=null*/and  DATE_TRUNC('day', est.ecst_sales_date) >= /*schEcstSalesDateFrom*//*END*/ " +
		"/*IF schEcstSalesDateTo !=null*/and DATE_TRUNC('day', est.ecst_sales_date) <= /*schEcstSalesDateTo*//*END*/ " +
		SEARCH_ECST_STATUS +
		"/*IF schEcstKyaName !=null*/and (est.ecst_kya_name_sei || ' ' || ecst_kya_name_mei like '%' || /*schEcstKyaName*/ || '%' or est.ecst_kya_name_sei || '　' || ecst_kya_name_mei like '%' || /*schEcstKyaName*/ || '%')/*END*/ " +
		"/*IF schGoodsId !=null*/and  estd.ecstd_public_goods_cd like /*schGoodsId*/'' || '%'/*END*/ " +
		"/*BEGIN*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_EC_SALES_TEMPORARY_SALES_DATE_ASC*/ ORDER BY ecst_sales_date ASC /*END*/" +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_EC_SALES_TEMPORARY_SALES_DATE_DESC*/ ORDER BY ecst_sales_date DESC /*END*/" +
		"/*END*/ " +
		"/*IF dispCntFrom > -1 && dispCnt > -1*/OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*//*END*/ "
		)
	@Arguments( { "companyCd", "schEcstSalesDateFrom", "schEcstSalesDateTo", "schEcstStatus", "schEcstKyaName", "schEcstNo", "schOfficeCd", "schGoodsId", "sortType", "dispCntFrom", "dispCnt" })
	public List<EcSalesTemporaryDto> selPageBySchKey(Integer companyCd,
			Timestamp schEcstSalesDateFrom, Timestamp schEcstSalesDateTo, String schEcstStatus, String schEcstKyaName, BigDecimal schEcstNo, Integer schOfficeCd, String schGoodsId,
			String sortType, int dispCntFrom, int dispCnt );


	/**
	 * 状態の更新
	 * @return
	 */
	@Sql(
		"update ec_sales_temporary set ecst_status = /*ecstStatus*/ where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and ecst_no = /*ecstNo*/"
		)
	@Arguments( { "companyCd", "officeCd", "ecstNo", "ecstStatus" })
	public int updateEcstStatusByKey(Integer companyCd, Integer officeCd, BigDecimal ecstNo, String ecstStatus);

	/**
	 * 配送完了に更新
	 * @return
	 */
	@Sql(
		"update ec_sales_temporary set delivery_complete_flg = true where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and ecst_no = /*ecstNo*/"
		)
	@Arguments( { "companyCd", "officeCd", "ecstNo" })
	public int updateDeliveryCompleteByKey(Integer companyCd, Integer officeCd, BigDecimal ecstNo);

	/**
	 * 売上計上済みに更新
	 * @return
	 */
	@Sql(
		"update ec_sales_temporary set sales_account_complete_flg = true where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and ecst_no = /*ecstNo*/"
		)
	@Arguments( { "companyCd", "officeCd", "ecstNo" })
	public int updateSalesAccountCompleteByKey(Integer companyCd, Integer officeCd, BigDecimal ecstNo);

	/**
	 * アクティブの更新
	 * @return
	 */
	@Sql(
		"update ec_sales_temporary set ecst_active_flg = /*ecstActiveFlg*/ where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and ecst_no = /*ecstNo*/"
		)
	@Arguments( { "companyCd", "officeCd", "ecstNo", "ecstActiveFlg" })
	public int updateEcstActiveFlgByKey(Integer companyCd, Integer officeCd, BigDecimal ecstNo, boolean ecstActiveFlg);


	/**
	 * 2日以前の非アクティブを削除
	 * @return
	 */
	@Sql(
		"delete from ec_sales_temporary where ecst_active_flg = false " +
		"and to_char(ecst_sales_date, 'yyyymmdd') <= to_char(current_timestamp + '-3 months', 'yyyymmdd')"
		)
	public int deleteNotActiveBefore3Months();

	/**
	 * アクティブの更新
	 * @return
	 */
	@Sql(
		"delete from ec_sales_temporary where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and ecst_no = /*ecstNo*/ and ecst_active_flg = false"
		)
	@Arguments( { "companyCd", "officeCd", "ecstNo" })
	public int deleteNotActiveByKey(Integer companyCd, Integer officeCd, BigDecimal ecstNo);

	@Sql(
		"select " +
			"count(1) " +
		"from ec_sales_temporary_detail as estd " +
		"left outer join ec_sales_temporary as est " +
		"on (est.company_cd = estd.company_cd and est.office_cd = estd.office_cd and est.ecst_no = estd.ecst_no) " +
		"where "+
			"estd.company_cd = /*companyCd*/ "+
			"/*IF schOfficeCd !=null*/and  estd.office_cd = /*schOfficeCd*//*END*/ " +
			"/*IF schEcstSalesDateFrom !=null*/and  DATE_TRUNC('day', est.ecst_sales_date) >= /*schEcstSalesDateFrom*//*END*/ " +
			"/*IF schEcstSalesDateTo !=null*/and DATE_TRUNC('day', est.ecst_sales_date) <= /*schEcstSalesDateTo*//*END*/ "
		)
	@Arguments( { "companyCd", "schOfficeCd", "schEcstSalesDateFrom", "schEcstSalesDateTo" })
	public int selectOutPutCSVdataByKey(Integer companyCd, Integer schOfficeCd, Timestamp schEcstSalesDateFrom, Timestamp schEcstSalesDateTo);

	/**
	 * 売上消費税移行対象データ取得
	 * @return
	 */
	@Sql(
		"select * " +
	    "from ec_sales_temporary " +
		"where ecst_active_flg = true " +
	    "and ecst_consumption_tax is null " +
		"and ecst_status <> '5' " +
	    "and company_cd = /*companyCd*/ " +
		"/*IF officeCd != null*/ AND office_cd = /*officeCd*/ /*END*/" +
		"/*IF startOpenDate != null*/ AND TO_CHAR(ecst_sales_date, 'YYYYMMDD') >= TO_CHAR(CAST(/*startOpenDate*/ AS DATE), 'YYYYMMDD') /*END*/" +
		"/*IF endOpenDate != null*/ AND TO_CHAR(ecst_sales_date, 'YYYYMMDD') <= TO_CHAR(CAST(/*endOpenDate*/ AS DATE), 'YYYYMMDD') /*END*/"
	)
	@Arguments( { "companyCd", "officeCd", "startOpenDate", "endOpenDate" })
	public List<EcSalesTemporaryDto> selectListForSalesTaxMigration(Integer companyCd, Integer officeCd, Date startOpenDate, Date endOpenDate);
}
