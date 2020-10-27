/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.EnqTemplateDao;
import jp.co.groony.hm.dto.EnqTemplateDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * アンケートメールテンプレート一覧画面
 * @author ikemoto
 *
 */
public class Hmma01390Logic extends HmmaLogic {
	
	/**
	 * アンケートメールテンプレートテーブル共通DAO
	 */
	public EnqTemplateDao enqTemplateDao;

	/**
	 * アンケートメールテンプレート全件数取得
	 * @return
	 */
	public int selectEnqtDataCnt(Integer companyCd, String schEnqtName) {

		return this.enqTemplateDao.selCntBySchKey(companyCd, schEnqtName);
	}
	
	/**
	 * アンケートメールテンプレート一覧取得
	 * @param
	 * @return
	 */
	public List<EnqTemplateDto> selectEnqtPage(final Hmma01390Page page){
	
		return this.enqTemplateDao.selPageBySchKey(
				page.getHansokuUserDto().getCompanyCd(),
				page.schEnqtName,
				page.sortType01390,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * メルマガテンプレート削除
	 * @param
	 * @return
	 */
	public int deleteEnqt(final List<EnqTemplateDto> enqTemplateItems){
	
		int delCnt = 0;
        for(EnqTemplateDto enqtDto : (List<EnqTemplateDto>) enqTemplateItems){
        	//削除チェックありなら削除
        	if(true == enqtDto.isDelflg()){
        		try{
        			//DB削除
        			this.enqTemplateDao.delete(enqtDto);
        			delCnt++;
        		}catch (NotSingleRowUpdatedRuntimeException e){
	    			//排他エラー
	    			delCnt = 0;	//初期化
	    			List<Object> olist = new ArrayList<Object>();
	    			olist.add(enqtDto.getEnqtName() + "[enqtNo=" + enqtDto.getEnqtNo() + "]");
	    			throw new SRuntimeException("Wapp0007", olist.toArray());
        		}
        	}
        }

		return delCnt;
	}
	
}
