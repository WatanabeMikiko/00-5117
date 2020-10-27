/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dto.DynamicTaskDto;

/**
 * 他社レセコン
 * 未連携顧客をレセコンへ出力 詳細
 *
 * @author ikemoto
 *
 */
public class Hmma01774Logic extends Hmma017Logic {

	/**
	 * ダイナミックタスク情報DAO
	 */
	public DynamicTaskDao dynamicTaskDao;

	/**
	 *
	 * @return
	 */
	public DynamicTaskDto getDynamicTaskDto(Integer dtaskId) {
		return this.dynamicTaskDao.selectById(dtaskId);
	}
}
