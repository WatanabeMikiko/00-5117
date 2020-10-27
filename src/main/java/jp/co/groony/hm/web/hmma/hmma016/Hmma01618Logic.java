/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.util.List;

import jp.co.groony.hm.dto.KokyakuDto;


/**
 * メールアドレス一覧
 * @author ootsubo
 *
 */
public class Hmma01618Logic extends Hmma016Logic {
	
	/**
	 * 顧客全件数取得
	 * @return
	 */
	public int selectMailGrpCnt( final Hmma01618Page page ) {
		
		return this.kokyakuDao.selCntByMailGroup( 
				page.getHansokuUserDto().getCompanyCd(), 
				page.selMailGrpCd, 
				page.kyaNameCond01618, 
				page.kyaMailAddressCond01618 );
	}
	
	/**
	 * 顧客一覧取得
	 * @param
	 * @return
	 */
	public List<KokyakuDto> selectMailGrp( final Hmma01618Page page, final Integer companyCd, final Integer addCutSize, final Integer mailCutSize ){
		
		return this.kokyakuDao.selByMailGroup(
				addCutSize,
				mailCutSize,
				companyCd, 
				page.selMailGrpCd, 
				page.kyaNameCond01618, 
				page.kyaMailAddressCond01618,
				page.sortType01618,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}
}
