/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.util.List;

import jp.co.groony.hm.dto.SendMailDataDto;


/**
 * メール送信履歴
 * @author ootsubo
 *
 */
public class Hmma01604Logic extends Hmma016Logic {

	/**
	 * メールデータ全件数取得
	 * @return
	 */
	public int selectSmdCnt( final Hmma01604Page page, final Integer companyCd ) {
		
		return this.sendMailDataDao.selectCntByAddress( companyCd, page.selMpaNo, page.mailAddressDisp );
	}
	
	/**
	 * メールデータ一覧取得
	 * @param
	 * @return
	 */
	public List<SendMailDataDto> selectSmd( final Hmma01604Page page, final Integer companyCd ){
	
		return this.sendMailDataDao.selectByAddress( 
				companyCd, 
				page.selMpaNo, 
				page.mailAddressDisp, 
				page.sortType01604,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}
}
