/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import jp.co.groony.hm.dao.MailSenderDao;
import jp.co.groony.hm.dto.MailSenderDto;

/**
 * 送信元履歴一覧画面
 * @author kakuta
 *
 */
public class Hmma02246Logic extends Hmma022Logic {

	/**
	 * 送信元履歴TBL DAO
	 */
	public MailSenderDao mailSenderDao;

	/**
	 * 送信元履歴一覧取得
	 * @param
	 * @return
	 */
	public List<MailSenderDto> selectMailSender(final Integer companyCd){

		return this.mailSenderDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 送信元削除
	 * @param
	 * @return
	 */
	public int deleteMailSender(final Hmma02246Page page){

		return this.mailSenderDao.delete(page.mailSenderItems.get(page.mailSenderIndex));
	}

}
