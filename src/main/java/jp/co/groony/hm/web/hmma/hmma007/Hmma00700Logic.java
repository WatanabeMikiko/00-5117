/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma007;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.MgTemplateDao;
import jp.co.groony.hm.dto.MgTemplateDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * メルマガテンプレート一覧画面
 * @author T.Anzawa
 *
 */
public class Hmma00700Logic extends HmmaLogic {
	
	/**
	 * メルマガテンプレートテーブル共通DAO
	 */
	public MgTemplateDao mgTemplateDao;

	/**
	 * メルマガテンプレート全件数取得
	 * @return
	 */
	public int selectMgtDataCnt(Integer companyCd, String schMgtName) {

		return this.mgTemplateDao.selCntBySchKey(companyCd, schMgtName);
	}
	
	/**
	 * メルマガテンプレート一覧取得
	 * @param
	 * @return
	 */
	public List<MgTemplateDto> selectMgtPage(final Hmma00700Page page){
	
		return this.mgTemplateDao.selPageBySchKey(
				page.getHansokuUserDto().getCompanyCd(),
				page.schMgtName,
				page.sortType00700,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * メルマガテンプレート削除
	 * @param
	 * @return
	 */
	public int deleteMgt(final List<MgTemplateDto> mgTemplateItems){
	
		int delCnt = 0;
        for(MgTemplateDto mgtDto : (List<MgTemplateDto>) mgTemplateItems){
        	//削除チェックありなら削除
        	if(true == mgtDto.isDelflg()){
        		try{
        			//DB削除
        			this.mgTemplateDao.delete(mgtDto);
        			delCnt++;
        		}catch (NotSingleRowUpdatedRuntimeException e){
	    			//排他エラー
	    			delCnt = 0;	//初期化
	    			List<Object> olist = new ArrayList<Object>();
	    			olist.add(mgtDto.getMgtName() + "[mgtNo=" + mgtDto.getMgtNo() + "]");
	    			throw new SRuntimeException("Wapp0007", olist.toArray());
        		}
        	}
        }

		return delCnt;
	}
	
}
