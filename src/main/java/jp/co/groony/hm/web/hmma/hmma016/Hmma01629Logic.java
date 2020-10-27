/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;



/**
 * メール ヘッダ情報表示画面　ロジック
 * @author ootsubo
 *
 */
public class Hmma01629Logic extends Hmma016Logic {
	
	/**
	 * メール情報取得
	 * @return
	 */
	public MailDataDto getMailData( final Integer companyCd, final Integer mailNo, final boolean smdFlg ) {
		
		// 受信データ
		if( false == smdFlg ) {
			return this.mailDataDao.selectRmdByRmdNo( companyCd, mailNo );
			
		// 送信データ
		} else {
			return this.mailDataDao.selectSmdBySmdNo( companyCd, mailNo );
		}
	}
}
