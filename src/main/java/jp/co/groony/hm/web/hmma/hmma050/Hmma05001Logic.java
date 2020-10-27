/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma050;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GadgetDao;
import jp.co.groony.hm.dao.PortalDispGadgetDao;
import jp.co.groony.hm.dto.GadgetDto;
import jp.co.groony.hm.dto.PortalDispGadgetDto;
import jp.co.groony.util.GrDate;





/**
 * ガジェット追加 ロジック
 * @author ootsubo
 *
 */
public class Hmma05001Logic extends Hmma050Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * ガジェットTBL DAO
	 */
	public GadgetDao gadgetDao;
	
	public PortalDispGadgetDao portalDispGadgetDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * ガジェット一覧取得
	 * @return
	 */
	public List<GadgetDto> getGadgetList( final Integer companyCd, final String haUserId ) {
		
		List<String> notInGadgetList = new ArrayList<String>();
		notInGadgetList.add( HmConst.GADGET_CD_GANT );
		notInGadgetList.add( HmConst.GADGET_CD_PROJECTMEMBER );
		return this.gadgetDao.selectByHaUserId( companyCd, haUserId, notInGadgetList );
	}
	
	/**
	 * ガジェット追加処理
	 * @param gadgetDto
	 */
	public void doAddGadget( final Hmma05001Page page, final GadgetDto gadgetDto ) {
		
		// ガジェット追加につき、既存のガジェットの表示順序を一つ後ろにずらす。
		this.portalDispGadgetDao.updateDispOrder( 
				PDG_DISP_COLUMN_1, 
				GrDate.getSysTimestamp(), 
				page.getHansokuUserDto().getCompanyCd(), 
				page.getHansokuUserDto().getHaUserId() );
		
		PortalDispGadgetDto portalDispGadgetDto = new PortalDispGadgetDto();
		portalDispGadgetDto.setCompanyCd( page.getHansokuUserDto().getCompanyCd() );
		portalDispGadgetDto.setHaUserId( page.getHansokuUserDto().getHaUserId() );
		portalDispGadgetDto.setGadgetCd( gadgetDto.getGadgetCd() );
		portalDispGadgetDto.setServiceCd( gadgetDto.getServiceCd() );
		portalDispGadgetDto.setPdgDispColumn( PDG_DISP_COLUMN_1 );
		portalDispGadgetDto.setPdgDispOrder( 1 );
		portalDispGadgetDto.setRegUser( page.getHansokuUserDto().getHaUserId() );
		portalDispGadgetDto.setRegDate( GrDate.getSysTimestamp() );
		portalDispGadgetDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
		portalDispGadgetDto.setTimestamp( GrDate.getSysTimestamp() );
		
		// 表示ガジェットとして登録
		this.portalDispGadgetDao.insert( portalDispGadgetDto );
	}
}
