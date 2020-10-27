/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.CreditSettlePostageDao;
import jp.co.groony.hm.dto.CreditSettlePostageDto;


/**
 * 送料一覧
 *
 * @author ikemoto
 */
public class Hmma09074Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * クレジット送料DAO
	 *
	 */
	public CreditSettlePostageDao creditSettlePostageDao;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * クレジット決済画面への遷移情報の更新
	 * @param page
	 */
	public List<CreditSettlePostageDto> getCreditSettlePostageDtoList(Integer companyCd) {

		return creditSettlePostageDao.selectByCompanyCd(companyCd);
	}

	/**
	 * １件削除
	 * @param page
	 */
	public void deleteCreditSettlePostageDto(Integer companyCd, Integer cspPostageCd) {

		CreditSettlePostageDto creditSettlePostageDto = new CreditSettlePostageDto();
		creditSettlePostageDto.setCompanyCd(companyCd);
		creditSettlePostageDto.setCspPostageCd(cspPostageCd);
		creditSettlePostageDao.delete(creditSettlePostageDto);
	}
}
