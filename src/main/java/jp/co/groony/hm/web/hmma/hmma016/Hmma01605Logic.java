/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.util.List;

import jp.co.groony.hm.dto.ReceiptMailDataDto;


/**
 * メール受信履歴
 * @author ootsubo
 *
 */
public class Hmma01605Logic extends Hmma016Logic {

	/**
	 * メールデータ全件数取得
	 * @return
	 */
	public int selectRmdCnt( final Hmma01605Page page, final Integer companyCd ) {
		
		return this.receiptMailDataDao.selectCntByAddress( companyCd, page.selMpaNo, page.mailAddressDisp );
	}
	
	/**
	 * メールデータ一覧取得
	 * @param
	 * @return
	 */
	public List<ReceiptMailDataDto> selectRmd( final Hmma01605Page page, final Integer companyCd ){
	
		return this.receiptMailDataDao.selectByAddress( 
				companyCd, 
				page.selMpaNo, 
				page.mailAddressDisp, 
				page.sortType01605,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}
}
