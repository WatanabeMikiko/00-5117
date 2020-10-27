/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.CreditSettlePostageAreaDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dto.CreditSettlePostageAreaDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;


/**
 * 送料新規追加 都道府県別送料
 *
 * @author ikemoto
 */
public class Hmma09076Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * クレジット：都道府県別の送料DAO
	 *
	 */
	public CreditSettlePostageAreaDao creditSettlePostageAreaDao;

	/**
	 * 汎用マスタDAO
	 *
	 */
	public HanyouMastDao hanyouMastDao;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/


	public List<FormListDto> getLocalAreaList() {

		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		formList.add(new FormListDto("全て", "999999"));

		List<HanyouMastDto> hanyouMastDtoList = hanyouMastDao.selectLocalArea();
		for (HanyouMastDto hanyouMastDto : hanyouMastDtoList) {

			formList.add(new FormListDto(hanyouMastDto.getItemName(), hanyouMastDto.getItemCd()));
		}

		return formList;
	}

	/**
	 * 都道府県リストの取得
	 * @param page
	 */
	public List<CreditSettlePostageAreaDto> getEmptyList() {

		return creditSettlePostageAreaDao.selectEmptyList();

	}

	/**
	 * 都道府県リストのコピー
	 * @param page
	 */
	public List<CreditSettlePostageAreaDto> copyCreditSettlePostageAreaDtoList(List<CreditSettlePostageAreaDto> list) {

		List<CreditSettlePostageAreaDto> retlist = new ArrayList<CreditSettlePostageAreaDto>();

		for (CreditSettlePostageAreaDto creditSettlePostageAreaDto : list) {

			retlist.add(creditSettlePostageAreaDto.clone());
		}
		return retlist;
	}

}
