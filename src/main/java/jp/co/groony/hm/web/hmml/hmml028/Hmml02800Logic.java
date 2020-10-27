/**
 *
 */
package jp.co.groony.hm.web.hmml.hmml028;

import java.util.List;

import jp.co.groony.hm.dao.SalesDetailsExpDao;
import jp.co.groony.hm.dto.SalesDetailsExpDto;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;



/**
 * LMアプリ用会員ページ － 来店履歴表示画面　ロジック
 *
 * @author ikemoto
 *
 */
public class Hmml02800Logic extends HmmlAppLogic {

	/**
	 * 売上明細テーブル拡張Dao
	 */
	public SalesDetailsExpDao salesDetailsExpDao;

	/**
	 * 売上明細情報リスト取得
	 * @param companyCd
	 * @param officeCd
	 * @param sadTermId
	 * @param salesNo
	 * @return List<SalesDetailsExpDto>
	 */
	public List<SalesDetailsExpDto> getSalesDetailsExpDataList( Integer companyCd, Integer officeCd, String sadTermId, Integer salesNo ){
		//売上明細情報リスト取得
		return this.salesDetailsExpDao.selectSalesDetailsAndCourseTicketBySalesNo(companyCd, officeCd, sadTermId, salesNo, 100);

	}

}