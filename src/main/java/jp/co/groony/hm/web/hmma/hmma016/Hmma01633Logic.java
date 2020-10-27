/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;






/**
 * 動的レスポンス処理
 * @author ootsubo
 *
 */
public class Hmma01633Logic extends Hmma016Logic {
	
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
