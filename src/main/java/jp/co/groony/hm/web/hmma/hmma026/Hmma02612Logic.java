/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.util.List;

import jp.co.groony.hm.dao.NewsLetterSenderDao;
import jp.co.groony.hm.dto.NewsLetterSenderDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * 送信元履歴一覧画面
 * @author shirokawa
 *
 */
public class Hmma02612Logic extends HmmaLogic {
	
	/**
	 * 送信元履歴TBL DAO
	 */
	public NewsLetterSenderDao newsLetterSenderDao;

	
	/**
	 * 送信元履歴一覧取得
	 * @param
	 * @return
	 */
	public List<NewsLetterSenderDto> selectMailSender(final Integer companyCd){
	
		return this.newsLetterSenderDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 送信元削除
	 * @param
	 * @return
	 */
	public int deleteMailSender(final Hmma02612Page page){
	
		return this.newsLetterSenderDao.delete(page.nlmailSenderItems.get(page.nlmailSenderIndex));
	}

}
