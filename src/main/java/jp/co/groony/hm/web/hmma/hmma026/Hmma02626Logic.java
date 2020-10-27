/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;



import jp.co.groony.hm.dao.NewsLetterTemplateDao;
import jp.co.groony.hm.dto.NewsLetterTemplateDto;

/**
 * テンプレート詳細画面ロジッククラス
 * @author shirokawa
 *
 */
public class Hmma02626Logic extends Hmma026Logic {	
	/**
	 * ニュースレターテンプレートテーブルDAO
	 */
	public NewsLetterTemplateDao newsLetterTemplateDao;
	
	/**
	 * ニュースレターテンプレート取得
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public NewsLetterTemplateDto selectNewsLetterTemplate(final Integer nltNo){
		return this.newsLetterTemplateDao.selectById(nltNo);
	}
	
}
