package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.dao.TenpoSalesListDao;
import jp.co.groony.hm.dto.TenpoSalesListDto;
import jp.co.groony.util.GrDate;

/**
 * 店舗別売上一覧－月別ロジッククラス
 * @author kakuta
 *
 */
public class Hmma021M2Logic extends Hmma021Logic {

	/**
	 * 店舗別売上一覧DAO
	 */
	public transient TenpoSalesListDao tenpoSalesListDao;

	/**
	 * 店舗別売上一覧取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param year
	 * @param month
	 * @return
	 */
	public List<TenpoSalesListDto> getMonthlyTenpoSalesList(Integer companyCd, Integer year, Integer month) {

		Date startDate = GrDate.changeDate(year, month, 1);
		Date endDate = GrDate.changeDate(year, month, GrDate.getManthEnd(year, month));

		return this.tenpoSalesListDao.selectById(companyCd, startDate, endDate);
	}

}
