package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.dao.StaffSalesListDao;
import jp.co.groony.hm.dto.StaffSalesListDto;

/**
 * スタッフ別売上一覧－日別ページクラス
 * @author kakuta
 *
 */
public class Hmma021M3Logic extends Hmma021Logic {

	/**
	 * スタッフ別売上一覧DAO
	 */
	public transient StaffSalesListDao staffSalesListDao;

	/**
	 * スタッフ別売上一覧取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param kijyunDate
	 * @return
	 */
	public List<StaffSalesListDto> getDailyStaffSalesList(Integer companyCd, Date kijyunDate) {
		return this.staffSalesListDao.selectById(companyCd, kijyunDate, kijyunDate);
	}

}
