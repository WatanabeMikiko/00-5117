/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;



import jp.co.groony.hm.dao.NewsLetterTemplateDao;
import jp.co.groony.hm.dto.NewsLetterTemplateDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * テンプレート詳細画面ロジッククラス
 * @author shirokawa
 *
 */
public class Hmma02622Logic extends HmmaLogic {
	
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
