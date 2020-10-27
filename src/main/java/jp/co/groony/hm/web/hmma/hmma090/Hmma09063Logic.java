/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.EcCustomerMailBodyDao;
import jp.co.groony.hm.dto.EcCustomerMailBodyDto;



/**
 * ECサイト 自動送信メール内容
 *
 * @author ikemoto
 */
public class Hmma09063Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * ECサイト購入者宛て手続き完了メール
	 */
	public EcCustomerMailBodyDao ecCustomerMailBodyDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 手続き完了メールリストの取得
	 */
	public List<EcCustomerMailBodyDto> getEcCustomerMailBodyDtoList(Integer companyCd) {
		return ecCustomerMailBodyDao.selectByCompanyCd(companyCd);
	}

}
