/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma050;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MpfGadgetDispDao;
import jp.co.groony.hm.dao.PortalDispGadgetDao;
import jp.co.groony.hm.dao.RssGadgetDispDao;
import jp.co.groony.hm.dto.PortalDispGadgetDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;




/**
 * マイポータル ロジック
 * @author ootsubo
 *
 */
public class Hmma05000Logic extends Hmma050Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * マイポータル表示ガジェットTBL DAO
	 */
	public PortalDispGadgetDao portalDispGadgetDao;
	
	/**
	 * ガジェット上で表示するメールフォルダTBL DAO
	 */
	public MpfGadgetDispDao mpfGadgetDispDao;
	
	/**
	 * RSS表示ガジェットTBL DAO
	 */
	public RssGadgetDispDao rssGadgetDispDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * マイポータル表示ガジェット取得
	 * @return
	 */
	public List<PortalDispGadgetDto> selectPortalDispGadget
	( final Integer companyCd, final String haUserId, final Integer pdgDispColumn ) {
		
		return this.portalDispGadgetDao.selectByDispColumn( companyCd, haUserId, pdgDispColumn );
	}
	
	/**
	 * ガジェットの位置情報を更新する。
	 * ※排他制御なし・即時コミット
	 * @param page
	 */
	public void updGadgetDispInfo( final Hmma05000Page page ) {
		
		String[] dispInfoArray = page.dispInfo.split( "&" );
		int pdgDispColumn = 1;
		int pdgDispOrder = 0;
		int pdgDispOrder1 = 0;
		int pdgDispOrder2 = 0;
		int pdgDispOrder3 = 0;
		String gadgetCd = null;
		
		for( String str : dispInfoArray ) {
			
			gadgetCd = str.substring( str.indexOf( "=" ) + 1 );
			
			if( true == HmConst.GADGET_DISP_COLUMN_1.equals( str.substring( 0, 5 ) ) ) {
				pdgDispColumn = 1;
				pdgDispOrder1++;
				pdgDispOrder = pdgDispOrder1;
			} else if( true == HmConst.GADGET_DISP_COLUMN_2.equals( str.substring( 0, 5 ) ) ) {
				pdgDispColumn = 2;
				pdgDispOrder2++;
				pdgDispOrder = pdgDispOrder2;
			} else if( true == HmConst.GADGET_DISP_COLUMN_3.equals( str.substring( 0, 5 ) ) ) {
				pdgDispColumn = 3;
				pdgDispOrder3++;
				pdgDispOrder = pdgDispOrder3;
			}
			
			if( true == GrStr.isBlank( gadgetCd ) ) {
				continue;
			}
			
			this.portalDispGadgetDao.updateDispInfo(
					pdgDispColumn, 
					pdgDispOrder, 
					GrDate.getSysTimestamp(),
					page.getHansokuUserDto().getCompanyCd(), 
					page.getHansokuUserDto().getHaUserId(), 
					gadgetCd );
		}
	}
	
	/**
	 * ガジェットの表示情報を削除する。
	 * ※排他制御なし・即時コミット
	 * @param page
	 */
	public void delGadgetDispInfo( final Hmma05000Page page ) {
		
		if( true == GrStr.isBlank( page.delTargetGadgetCd ) ) {
			// パラメータ不正により何もせずreturn
			return;
		}
		
		// DBから削除
		this.portalDispGadgetDao.deleteByGadgetCd(  
				page.getHansokuUserDto().getCompanyCd(), 
				page.getHansokuUserDto().getHaUserId(), 
				page.delTargetGadgetCd );
		
		if( true == HmConst.GADGET_CD_NEWMAIL.equals( page.delTargetGadgetCd ) ) {
			// 新着メールガジェットを削除時、ガジェットに表示する対象のフォルダ情報も削除する。
			this.mpfGadgetDispDao.deleteByHaUserId( page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId() );
		} else if( true == HmConst.GADGET_CD_RSS.equals( page.delTargetGadgetCd ) ) {
			// RSS表示ガジェットを削除時、ガジェットに表示する対象のRSS情報も削除する。
			this.rssGadgetDispDao.deleteByHaUserId( page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId() );
		}
	}
}
