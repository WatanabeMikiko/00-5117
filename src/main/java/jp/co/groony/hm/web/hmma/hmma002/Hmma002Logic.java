/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma002;

import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;


/**
 * 各種設定共通ロジック
 * @author ikemoto
 *
 */
public class Hmma002Logic extends HmmaLogic {

	/**
	 * 汎用マスタ
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 利用会社DAO
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * ECサイトの契約有無
	 * @param companyCd
	 * @param serviceCd
	 * @return
	 */
	public boolean isEcSiteAble(Integer companyCd, String serviceCd) {
		KounyuServiceDto kounyuServiceDto = this.kounyuServiceDao.selectById(companyCd, serviceCd);
		if (kounyuServiceDto != null) {
			return true;
		} else {
			return false;
		}
	}

}
