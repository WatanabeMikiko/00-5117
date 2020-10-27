/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.sql.Timestamp;

import jp.co.groony.hm.dao.EnqueteDao;
import jp.co.groony.util.GrDate;

/**
 * アンケート－アンケート編集　ロジック（公開終了日のみ）
 * @author ikemoto
 *
 */
public class Hmma013128Logic extends Hmma013Logic {

	/**
	 * アンケートTBL DAO
	 */
	public EnqueteDao enqueteDao;

	/**
	 * アンケート編集
	 * @param  ページクラス
	 */
	public int doUpdateCloseDate(final Hmma013128Page page)
	{
		int cnt = 0;	//更新結果件数

		Timestamp enqCloseDatetime;
		if( false == page.enqNoTermLimit ) {
			enqCloseDatetime = GrDate.combineDateTime(page.enqCloseDate, page.enqCloseTime, "SECOND");
		} else {
			enqCloseDatetime = GrDate.strToTimestamp( "9999/12/31 23:59:59", "yyyy/MM/dd hh:mm:sss" );
		}

		cnt = this.enqueteDao.updateEnqCloseDatetimeLimitFlg(page.getHansokuUserDto().getCompanyCd(), page.enqNo, enqCloseDatetime, page.enqNoTermLimit, page.getHansokuUserDto().getHaUserId());

		return cnt;

	}



}
