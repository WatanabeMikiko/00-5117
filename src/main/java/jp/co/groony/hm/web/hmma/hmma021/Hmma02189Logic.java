/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.dao.SalesDailySummaryDao;
import jp.co.groony.hm.dao.SalesReportTenpoDao;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;


/**
 * 消化チケット（営業日報、営業月報）
 * @author ikemoto
 *
 */
public class Hmma02189Logic extends HmmaLogic {

	/**
	 * 店舗ごと帳票出力用Dao
	 */
	public SalesReportTenpoDao salesTenpoFormDao;

	public SalesDailySummaryDao salesDailySummaryDao;

	/**
	 * 店舗 チケットごと利用（日単位） 件数
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付（開始）
	 * @param 対象日付（終了）
	 * @return チケットごと売上金額
	 */
	public int selectCntTicketSalesDetailsDtoList(Integer companyCd, Integer officeCd, Timestamp s_date, Timestamp e_date, String schUseTicketName, boolean useOnlyFlg) {

		return this.salesTenpoFormDao.selectCntTicketUsedSalesDetailsDtoList(companyCd, officeCd,
				GrDate.rdownTimestamp(s_date, "HOUR"), GrDate.rdownTimestamp(e_date, "HOUR"),
				schUseTicketName, useOnlyFlg);

	}

	/**
	 * 店舗 チケットごと利用（日単位） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付（開始）
	 * @param 対象日付（終了）
	 * @return チケットごと売上金額
	 */
	public List<Map<String, Object>> selectTicketSalesDetailsDtoList(Integer companyCd, Integer officeCd, Timestamp s_date, Timestamp e_date, String schUseTicketName, boolean useOnlyFlg,
			String sortType, int dispCntFrom, int dispCnt) {

		return this.salesTenpoFormDao.selectTicketUsedSalesDetailsDtoList(companyCd, officeCd,
				GrDate.rdownTimestamp(s_date, "HOUR"), GrDate.rdownTimestamp(e_date, "HOUR"),
				schUseTicketName, useOnlyFlg, sortType, dispCntFrom, dispCnt);

	}

}
