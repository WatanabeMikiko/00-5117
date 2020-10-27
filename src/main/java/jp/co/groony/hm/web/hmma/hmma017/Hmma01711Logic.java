/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;


/**
 * コースチケット履歴詳細
 * @author a.satou
 *
 */
public class Hmma01711Logic extends Hmma017Logic {

	/**
	 * 販売済コースチケットDTO
	 */
	public SalesCourseTicketsDao salesCourseTicketsDao;

	/**
	 *  販売済コースチケット明細DAO
	 */
	public SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

	/**
	 * コースチケット履歴件数を取得する
	 * @param companyCd
	 * @param kaiinNo
	 * @param limitOverFlag
	 * @param alreadyUsedFlag
	 * @return
	 */
	public int getUsedHistoryCount(Integer companyCd, String kaiinNo,  boolean limitOverFlag, boolean alreadyUsedFlag) {

		return this.salesCourseTicketsDao.selectHistoryCount(companyCd, kaiinNo, limitOverFlag, alreadyUsedFlag);
	}

	/**
	 * コースチケット履歴件数を取得する
	 * @param companyCd
	 * @param kaiinNo
	 * @param limitOverFlag
	 * @param alreadyUsedFlag
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	public List<SalesCourseTicketsDetailsDto> getUsedCancelLimitedDateSalesCourseTickets(Integer companyCd, String kaiinNo,  boolean limitOverFlag, boolean alreadyUsedFlag, int dispCntFrom, int dispCnt) {

		return salesCourseTicketsDao.selectHistoryList(companyCd, kaiinNo, limitOverFlag, alreadyUsedFlag, dispCntFrom, dispCnt);
	}

	/**
	 * コースチケットに対するレコードで残回数0回／返品済み／解約済み／有効期限切れ以外のレコード明細を取得
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	public List<SalesCourseTicketsDetailsDto> getselectHistory(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo) {

		return salesCourseTicketsDetailsDao.selectHistory(companyCd, officeCd, termId, salesCourseTicketsNo);
	}
}
