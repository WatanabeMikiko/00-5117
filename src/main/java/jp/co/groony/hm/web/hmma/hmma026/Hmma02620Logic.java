/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.NewsLetterTemplateDao;
import jp.co.groony.hm.dto.NewsLetterTemplateDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * ニュースレターテンプレート一覧画面
 * @author shirokawa
 *
 */
public class Hmma02620Logic extends HmmaLogic {
	
	/**
	 * ニュースレターテンプレートテーブルDAO
	 */
	public NewsLetterTemplateDao newsLetterTemplateDao;

	/**
	 * ニュースレターテンプレート全件数取得
	 * @return
	 */
	public int selectNltDataCnt(Integer companyCd, String schNltName) {

		return this.newsLetterTemplateDao.selCntBySchKey(companyCd, schNltName);
	}
	
	/**
	 * ニュースレターテンプレート一覧取得
	 * @param
	 * @return
	 */
	public List<NewsLetterTemplateDto> selectNltPage(final Hmma02620Page page){
	
		return this.newsLetterTemplateDao.selPageBySchKey(
				page.getHansokuUserDto().getCompanyCd(),
				page.schNltName,
				page.sortType02620,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
		
	}

	/**
	 * ニュースレターテンプレート削除
	 * @param
	 * @return
	 */
	public int deleteNlt(final List<NewsLetterTemplateDto> nlTemplateItems){
	
		int delCnt = 0;
        for(NewsLetterTemplateDto nltDto : (List<NewsLetterTemplateDto>) nlTemplateItems){
        	//削除チェックありなら削除
        	if(true == nltDto.isDelflg()){
        		try{
        			//DB削除
        			this.newsLetterTemplateDao.delete(nltDto);
        			delCnt++;
        		}catch (NotSingleRowUpdatedRuntimeException e){
	    			//排他エラー
	    			delCnt = 0;	//初期化
	    			List<Object> olist = new ArrayList<Object>();
	    			olist.add(nltDto.getNltName() + "[nltNo=" + nltDto.getNltNo() + "]");
	    			throw new SRuntimeException("Wapp0007", olist.toArray());
        		}
        	}
        }

		return delCnt;
	}
	
}
