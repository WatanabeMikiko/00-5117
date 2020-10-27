/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb016;

import java.util.List;

import jp.co.groony.hm.dto.KokyakuDto;


/**
 * ジョイントメール - モバイル（メール一覧）
 * @author shimajiri:2010/09/02
 * 
 */
public class Hmmb01604AddLogic extends Hmmb016Logic{

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 顧客全件数取得
	 * @return
	 */
	public int selectKokyakuCnt( final Hmmb01604AddPage page, final Integer companyCd ) {
		
		Integer mailGrpCd = null;
//		Integer mailGrpCd = page.kyaMailGrpCd != null ? Integer.valueOf( page.kyaMailGrpCd ) : null;
		
		return this.kokyakuDao.selCntMailAddressNotNull( 
				companyCd, 
				page.kyaNameCond, 
				page.kyaMailAddressCond,
				mailGrpCd );
//		return this.kokyakuDao.selCntMailAddressNotNull( 
//				companyCd, 
//				null, 
//				null,
//				mailGrpCd );
	}
	
	/**
	 * 顧客一覧取得
	 * @param
	 * @return
	 */
	public List<KokyakuDto> selectKokyaku( final Hmmb01604AddPage page, final Integer companyCd ) {
		
		Integer mailGrpCd = null;
//		Integer mailGrpCd = page.kyaMailGrpCd != null ? Integer.valueOf( page.kyaMailGrpCd ) : null;
		
		return this.kokyakuDao.selMailAddressNotNull( 
				companyCd, 
				page.kyaNameCond, 
				page.kyaMailAddressCond,
				mailGrpCd, 
				(page.dispCntFrom-1), 
				// 20110131 shimajiri 表示件数を少なくするため変更
				Hmmb01604AddPage.ADDRESS_MAX_DISP );
//				(page.dispCntTo-page.dispCntFrom+1));
		
//		return this.kokyakuDao.selMailAddressNotNull( 
//				companyCd, 
//				null, 
//				null,
//				mailGrpCd, 
//				(page.dispCntFrom-1), 
//				(page.dispCntTo-page.dispCntFrom+1));
	}
}
