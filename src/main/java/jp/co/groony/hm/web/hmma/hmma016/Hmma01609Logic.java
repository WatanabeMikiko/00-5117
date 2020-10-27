/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.util.List;

import jp.co.groony.hm.dto.MailProTemplateDto;


/**
 * メールテンプレート一覧
 * @author ootsubo
 *
 */
public class Hmma01609Logic extends Hmma016Logic {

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
	public List<MailProTemplateDto> selectMpt( final Hmma01609Page page, final Integer companyCd ){
	
		return this.mailProTemplateDao.selectMptByCompanyCd( 
				companyCd, 
				page.mptNameCond == null ? null : '%' + page.mptNameCond + '%',
				page.mptCatNoCond == null ? null : Integer.valueOf( page.mptCatNoCond ),
				page.sortType01609,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}
	
	/**
	 * メールテンプレ削除
	 * @return
	 */
	public int deleteMpt( final Hmma01609Page page ) {
		
		int cnt = 0;
		
		for( MailProTemplateDto mptDto : page.mptItems ) {
			
			if( true == mptDto.isSelectFlg() ) {
				
				// 10/12/20 ootsubo 論理削除に変更
//				this.mailProTemplateDao.delete( mailProTemplateDto );
				mptDto.setMptCompDelFlg( true );
				cnt += this.mailProTemplateDao.updateCompDelFlg( mptDto.getCompanyCd(), mptDto.getMptNo() );
			}
		}
		
		return cnt;
	}
}
