/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import jp.co.groony.hm.dto.MailProTemplateDto;







/**
 * メールテンプレート詳細
 * @author ootsubo
 *
 */
public class Hmma01621Logic extends Hmma016Logic {

	/**
	 * メールテンプレ情報取得
	 * @param companyCd
	 * @param mptNo
	 * @return
	 */
	public MailProTemplateDto selectMpt( final Integer companyCd, final Integer mptNo ) {
		
		return this.mailProTemplateDao.selectById( companyCd, mptNo );
	}
}
