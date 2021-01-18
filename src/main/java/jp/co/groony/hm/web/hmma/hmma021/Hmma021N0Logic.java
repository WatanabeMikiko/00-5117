/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Date;
import java.util.List;

/**
 * 売上管理－店舗売上集計表－月別[モック用]ロジック
 * @author kakuta
 */
public class Hmma021N0Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 店舗実績集計表Dao
	 */
	public DiscountSummaryDao discountSummaryDto;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 割引集計表取得
	 *
	 * @param companyCd
	 * @param openDateSt
	 * @param openDateEd
	 * @param officeCdList
	 * @param dispCntFrom
	 * @param dispCntTo
	 * @return
	 */
	public List<DiscountSummaryDto> getDiscountList(Integer companyCd, Date openDateSt, Date openDateEd, List<Integer> officeCdList, Integer dispCntFrom, Integer dispCntTo){

		//月別売上実績取得
		List<DiscountSummaryDto> tjItems = this.discountSummaryDto.selOpenDate(companyCd, openDateSt, openDateEd, officeCdList, (dispCntFrom-1), (dispCntTo-dispCntFrom+1));

		return tjItems;
	}

	/**
	 * 割引集計表取得
	 *
	 * @param companyCd
	 * @param openDateSt
	 * @param openDateEd
	 * @param officeCdList
	 * @return
	 */
	public List<DiscountSummaryDto> getDiscountList(Integer companyCd, Date openDateSt, Date openDateEd, List<Integer> officeCdList){

		//月別売上実績取得
		List<DiscountSummaryDto> tjItems = this.discountSummaryDto.selOpenDate(companyCd, openDateSt, openDateEd, officeCdList, null, null);

		return tjItems;
	}

	/***
	 * 割引集計表件数取得
	 *
	 * @param companyCd
	 * @param openDate
	 * @param officeCdList
	 * @return
	 */
	public int getDiscountCount(Integer companyCd, Date openDateSt, Date openDateEd, List<Integer> officeCdList) {

		return this.discountSummaryDto.selCntOpenDate(companyCd, openDateSt, openDateEd, officeCdList);
	}
}
