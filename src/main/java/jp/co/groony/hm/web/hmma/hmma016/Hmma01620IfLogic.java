/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.util.List;

import jp.co.groony.hm.dto.MailProTemplateDto;




/**
 * メールテンプレート参照
 * @author ootsubo
 *
 */
public class Hmma01620IfLogic extends Hmma016Logic {

	/**
	 * メールテンプレ全件数取得
	 * @return
	 */
	public int selectMptCnt( final Integer companyCd, final String mptNameCond, final String mptCatNoCond ) {
		
		return this.mailProTemplateDao.selectMptCntByCompanyCd( 
				companyCd, 
				mptNameCond == null ? null : '%' + mptNameCond + '%', 
				mptCatNoCond == null ? null : Integer.valueOf( mptCatNoCond ) );
	}
	
	/**
	 * メールテンプレ一覧取得
	 * @param
	 * @return
	 */
	public List<MailProTemplateDto> selectMpt( final Hmma01620IfPage page, final Integer companyCd ){
	
		return this.mailProTemplateDao.selectMptByCompanyCd( 
				companyCd, 
				page.mptNameCond == null ? null : '%' + page.mptNameCond + '%',
				page.mptCatNoCond == null ? null : Integer.valueOf( page.mptCatNoCond ),
				page.sortType01620If,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}
}
