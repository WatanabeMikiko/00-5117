/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma009;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.DmSenderDao;
import jp.co.groony.hm.dto.DmSenderDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * DM差出人一覧画面
 * @author ikemoto
 *
 */
public class Hmma00900Logic extends HmmaLogic {
	
	/**
	 * DM差出人テーブル共通DAO
	 */
	public DmSenderDao dmSenderDao;

	/**
	 * DM差出人全件数取得
	 * @return
	 */
	public int selectDmsDataCnt(final Hmma00900Page page) {

		return this.dmSenderDao.selSearchCnt(
				page.getHansokuUserDto().getCompanyCd(),
				page.schDmsCoName,
				page.schDmsName,
				page.schDmsBusyo,
				page.schDmsBuka);
	}
	
	/**
	 * DM差出人一覧取得
	 * @param
	 * @return
	 */
	public List<DmSenderDto> selectDmsPage(final Hmma00900Page page){
	
		return this.dmSenderDao.selPageBySchKey(
				page.getHansokuUserDto().getCompanyCd(),
				page.schDmsCoName,
				page.schDmsName,
				page.schDmsBusyo,
				page.schDmsBuka,
				page.sortType00900,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * DM差出人削除
	 * @param
	 * @return
	 */
	public int deleteDms(final List<DmSenderDto> dmSenderItems){
	
		int delCnt = 0;
        for(DmSenderDto dmsDto : (List<DmSenderDto>) dmSenderItems){
        	//削除チェックありなら削除
        	if(true == dmsDto.isDelflg()){
        		try{
        			//DB削除
        			this.dmSenderDao.delete(dmsDto);
        			delCnt++;
        		}catch (NotSingleRowUpdatedRuntimeException e){
	    			//排他エラー
	    			delCnt = 0;	//初期化
	    			List<Object> olist = new ArrayList<Object>();
	    			olist.add(dmsDto.getDmsName() + "[dmsNo=" + dmsDto.getDmsNo() + "]");
	    			throw new SRuntimeException("Wapp0007", olist.toArray());
        		}
        	}
        }

		return delCnt;
	}
	
}
