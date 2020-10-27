/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.dao.TenpoSalesListDao;
import jp.co.groony.hm.dto.TenpoSalesListDto;

/**
 * 店舗別売上一覧－日別ロジッククラス
 * @author kakuta
 *
 */
public class Hmma021M1Logic extends Hmma021Logic {

	/**
	 * 店舗別売上一覧DAO
	 */
	public transient TenpoSalesListDao tenpoSalesListDao;

	/**
	 * 店舗別売上一覧取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param kijyunDate
	 * @return
	 */
	public List<TenpoSalesListDto> getDailyTenpoSalesList(Integer companyCd, Date kijyunDate) {
		return this.tenpoSalesListDao.selectById(companyCd, kijyunDate, kijyunDate);
	}

}
