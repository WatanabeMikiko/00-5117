/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk003;

import java.util.List;

import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.web.hmmk.HmmkLogic;



/**
 * モバイル－来店履歴確認　ロジック
 *
 * @author fukuie
 *
 */
public class Hmmk00300Logic extends HmmkLogic {

	/**
	 * 売上Dao
	 */
	public SalesDao salesDao;

	/**
	 * 会員の1年間の売上全件数取得
	 * @return
	 */
	public int selectSalesAllCnt(final Integer companyCd,final String kaiinNo) {

		return this.salesDao.selectCntByCoKaiinNo(companyCd,kaiinNo,isDbVerUnder9());
	}

	/**
	 *
	 * @param kokyakuCd
	 * @param kaiinNo
	 * @param page
	 * @return
	 */
	public List<SalesDto> getKoSales(Integer companyCd,String kaiinNo,final Hmmk00300Page page){

		return this.salesDao.selectByKoCd(companyCd,
											kaiinNo,
											(page.dispCntFrom-1),
											(page.dispCntTo-page.dispCntFrom+1),
											isDbVerUnder9(), page.sort_sales_date_asc_flg);
	}
}
