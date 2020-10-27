/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.List;

import jp.co.groony.hm.dao.MailSenderDao;
import jp.co.groony.hm.dto.MailSenderDto;

/**
 * 送信元履歴一覧画面
 * @author ikemoto
 *
 */
public class Hmma01340Logic extends Hmma013Logic {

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
	public int deleteMailSender(final Hmma01340Page page){

		return this.mailSenderDao.delete(page.senderItems.get(page.senderIndex));
	}

}
