/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.dao.StaffSalesListDao;
import jp.co.groony.hm.dto.StaffSalesListDto;
import jp.co.groony.util.GrDate;

/**
 * スタッフ別売上一覧－月別ページクラス
 * @author kakuta
 *
 */
public class Hmma021M4Logic extends Hmma021Logic {

	/**
	 * スタッフ別売上一覧DAO
	 */
	public transient StaffSalesListDao staffSalesListDao;

	/**
	 * スタッフ別売上一覧取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param year
	 * @param month
	 * @return
	 */
	public List<StaffSalesListDto> getMonthlyStaffSalesList(Integer companyCd, Integer year, Integer month) {

		Date startDate = GrDate.changeDate(year, month, 1);
		Date endDate = GrDate.changeDate(year, month, GrDate.getManthEnd(year, month));

		return this.staffSalesListDao.selectById(companyCd, startDate, endDate);
	}

}
