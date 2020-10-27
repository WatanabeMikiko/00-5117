/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.dao.UserServiceDao;
import jp.co.groony.hm.dto.UserServiceDto;

/**
 * LM設定
 */
public class Hmma090M4Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * ユーザ個別使用サービス
	 */
	public transient UserServiceDao userServiceDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/


	/**
	 * ユーザ個別使用サービス取得
	 *
	 * @param companyCd
	 * @param haUserId
	 * @param serviceCd
	 * @return
	 */
	public UserServiceDto getUserServiceDto(Integer companyCd, String haUserId, String serviceCd) {
		return this.userServiceDao.selectById(haUserId, companyCd, serviceCd);
	}


}
