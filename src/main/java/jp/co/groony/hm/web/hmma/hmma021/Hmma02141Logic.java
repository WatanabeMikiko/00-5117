/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.util.List;

import jp.co.groony.hm.dao.SalesDetailsExpDao;
import jp.co.groony.hm.dto.SalesDetailsExpDto;

/**
 * 購入明細（レシートデータ）
 * @author matuda
 *
 */
public class Hmma02141Logic extends Hmma021Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 売上明細テーブル拡張Dao
	 */
	public SalesDetailsExpDao salesDetailsExpDao;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/


	/**
	 * 売上明細情報リスト取得
	 * @param companyCd
	 * @param officeCd
	 * @param sadTermId
	 * @param salesNo
	 * @param cutGdsNameSize
	 * @return List<SalesDetailsExpDto>
	 */
	public List<SalesDetailsExpDto> getSalesDetailsExpLis( Integer companyCd, Integer officeCd, String sadTermId, Integer salesNo, int cutGdsNameSize ){

//		//売上明細情報リスト取得
//		return this.salesDetailsExpDao.selectBySalesNo(companyCd, officeCd, sadTermId, salesNo, cutGdsNameSize);

		// 売上明細、コースチケット利用情報リスト取得
		return this.salesDetailsExpDao.selectSalesDetailsAndCourseTicketBySalesNo(companyCd, officeCd, sadTermId, salesNo, cutGdsNameSize);
	}




}
