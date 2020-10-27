/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.util.List;

import jp.co.groony.hm.dao.NewsLetterTemplateDao;
import jp.co.groony.hm.dto.NewsLetterTemplateDto;

/**
 * ニュースレター登録（テンプレート選択）
 * @author shirokawa
 *
 */
public class Hmma02625IfLogic extends Hmma026Logic {
	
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
	public List<NewsLetterTemplateDto> selectNltPage(final Hmma02625IfPage page){
	
		return this.newsLetterTemplateDao.selPageBySchKey(
				page.getHansokuUserDto().getCompanyCd(),
				page.schNltName,
				page.sortType02625,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
		
	}
	
}
