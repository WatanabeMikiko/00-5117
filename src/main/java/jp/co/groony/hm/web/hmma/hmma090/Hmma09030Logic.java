/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SeatCountDao;
import jp.co.groony.hm.dto.SeatCountDto;
import jp.co.groony.util.GrDate;


/**
 * 営業設定 座席数 (店舗別) ロジック
 */
public class Hmma09030Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 客席DAO
	 */
	public SeatCountDao seatCountDao;

	/**
	 * 店舗TBL Dao
	 */
	public OfficeDao officeDao;

	/**
	 * 現在の座席設定をselect
	 * @param companyCd
	 * @param officeCd
	 */
	public SeatCountDto selectSeat(Integer companyCd ,Integer officeCd){
		return this.seatCountDao.selectSeat(companyCd, officeCd, GrDate.getSysDate());
	}
}
