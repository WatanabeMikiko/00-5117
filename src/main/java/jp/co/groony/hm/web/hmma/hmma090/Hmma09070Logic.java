/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.dao.CreditSettleActingInfoDao;
import jp.co.groony.hm.dto.CreditSettleActingInfoDto;


/**
 * 決済代行会社設定
 *
 * @author ikemoto
 */
public class Hmma09070Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * クレジット決済画面への遷移情報DAO
	 *
	 */
	public CreditSettleActingInfoDao creditSettleActingInfoDao;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * クレジット決済画面への遷移情報の取得
	 */
	public CreditSettleActingInfoDto getCreditSettleActingInfoDto(Integer companyCd) {
		return creditSettleActingInfoDao.selectById(companyCd);
	}

	/**
	 * クレジット決済画面への遷移情報の更新
	 * @param page
	 */
	public void doUpdate(Hmma09070Page page) {

		CreditSettleActingInfoDto creditSettleActingInfoDto = new CreditSettleActingInfoDto();
		creditSettleActingInfoDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		creditSettleActingInfoDto.setCsaiSettleUrl(page.csaiSettleUrl);
		creditSettleActingInfoDto.setCsaiContractCode(page.csaiContractCode);

		if (creditSettleActingInfoDao.selectById(page.getHansokuUserDto().getCompanyCd()) == null) {

			creditSettleActingInfoDao.insert(creditSettleActingInfoDto);
		} else {

			creditSettleActingInfoDao.update(creditSettleActingInfoDto);
		}

	}
}
