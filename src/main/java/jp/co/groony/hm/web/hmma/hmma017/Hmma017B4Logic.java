/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import jp.co.groony.hm.dao.KokyakuMileageDao;
import jp.co.groony.hm.dto.KokyakuMileageDto;

/**
 * 顧客詳細：顧客マイレージG表示
 *
 * @author tamura
 */
public class Hmma017B4Logic extends Hmma017Logic {

	 /*----------------------------------------------*/
	 /* メンバ変数 */
	 /*----------------------------------------------*/

	/**
	 * 顧客マイレージDAO
	 */
	public KokyakuMileageDao kokyakuMileageDao;

	/**
	 * 顧客マイレージ件数の取得
	 */
	public int getKmMileageCnt(final Hmma017B4Page page) {

		return kokyakuMileageDao.selectCntById(page.kyaMileageNo);
	}

	/**
	 * 顧客マイレージリストの取得
	 */
	public List<KokyakuMileageDto> getKmMileageItems(final Hmma017B4Page page, int dispCntFrom, int dispCnt) {

		return kokyakuMileageDao.selectListById(page.kyaMileageNo, page.sortType017B4, dispCntFrom, dispCnt);
	}
}
