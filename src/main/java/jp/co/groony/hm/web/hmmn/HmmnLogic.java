/**
 * 
 */
package jp.co.groony.hm.web.hmmn;

import jp.co.groony.hm.HmLogic;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.ReceiptMailDao;
import jp.co.groony.hm.logic.HmServiceLogic;
import jp.co.groony.hm.logic.HmTantouEigyouLogic;

/**
 * 画面ロジッククラスのサブシステム階層スーパークラス
 * [Hmmnサブシステム]
 * @author ootsubo
 *
 */
public abstract class HmmnLogic extends HmLogic {

	/**
	 * 担当営業処理共通ロジック
	 */
	public transient HmTantouEigyouLogic hmTantouEigyouLogic; 
	
	/**
	 * サービス共通ロジック
	 */
	public transient HmServiceLogic hmServiceLogic; 
	
	/**
	 * メール送信処理クラス
	 */
	public HmMailSender hmMailSender;
	
	/**
	 * 契約報告登録・更新 通知メール受信設定Dao
	 */
	public ReceiptMailDao receiptMailDao;
}