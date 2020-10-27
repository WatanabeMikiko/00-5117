/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.util.List;

import jp.co.groony.hm.dto.KokyakuKanriGroupDto;


/**
 * メールグループ一覧
 * @author ootsubo
 *
 */
public class Hmma01615Logic extends Hmma016Logic {

	/**
	 * メールグループ全件数取得
	 * @return
	 */
	public int selectMailGrpCnt( final Integer companyCd ) {
		
		return this.kokyakuKanriGroupDao.selectKokyakuKanriGroupCntByCompanyCd( companyCd );
	}
	
	/**
	 * メールグループ一覧取得
	 * @param
	 * @return
	 */
	public List<KokyakuKanriGroupDto> selectMailGrp( final Hmma01615Page page, final Integer companyCd ) {
		
		if( 1 < page.pageNum01615 ) {
			page.dispCntFrom--;
		}
		int cntFrom = (page.dispCntTo-page.dispCntFrom+1)-1;
		
		return this.kokyakuKanriGroupDao.selectKokyakuKanriGroupByCompanyCd(
				companyCd,
				page.sortType01615, 
				(page.dispCntFrom-1), 
				cntFrom);
	}
	
//	/**
//	 * メールグループ削除
//	 * @param
//	 * @return 削除件数
//	 */
//	public int doDelete( final MailGroupDto mailGroupDto ) {
//		
//		int cnt = 0;
//		try {
//			// メールグループ削除
//			cnt = this.mailGroupDao.delete( mailGroupDto );
//		} catch ( NotSingleRowUpdatedRuntimeException e ) {
//			//排他エラー
//			throw new SRuntimeException("Wapp0001");
//		}
//		
//		return cnt;
//	}
}
