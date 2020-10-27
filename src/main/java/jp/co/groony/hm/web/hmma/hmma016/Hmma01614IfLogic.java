/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.util.List;

import jp.co.groony.hm.dto.KokyakuDto;




/**
 * アドレス選択
 * @author ootsubo
 *
 */
public class Hmma01614IfLogic extends Hmma016Logic {

	/**
	 * 顧客全件数取得
	 * @return
	 */
	public int selectKokyakuCnt( final Hmma01614IfPage page, final Integer companyCd ) {
		
		Integer mailGrpCd = page.kyaMailGrpCd != null ? Integer.valueOf( page.kyaMailGrpCd ) : null;
		
		return this.kokyakuDao.selCntMailAddressNotNull( 
				companyCd, 
				page.kyaNameCond, 
				page.kyaMailAddressCond,
				mailGrpCd );
	}
	
	/**
	 * 顧客一覧取得
	 * @param
	 * @return
	 */
	public List<KokyakuDto> selectKokyaku( final Hmma01614IfPage page, final Integer companyCd ) {
		
		Integer mailGrpCd = page.kyaMailGrpCd != null ? Integer.valueOf( page.kyaMailGrpCd ) : null;
		
		return this.kokyakuDao.selMailAddressNotNull( 
				companyCd, 
				page.kyaNameCond, 
				page.kyaMailAddressCond,
				mailGrpCd, 
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}
}
