package jp.co.groony.hm.batch.statical.hmmb.hmmb056;

import java.io.IOException;

import javax.mail.MessagingException;

import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;

import org.apache.log4j.Logger;


/**
 * 掲示板 - 画像メール受信タスク
 * 
 * スレッド処理で受信処理
 * 
 * @author shimajiri:2010/05/31
*/
public class Hmmb05604STask extends HmSTask{
	
	/**
	 * 子クラス用のロガー
	 */
    private static Logger clog = Logger.getLogger(Hmmb05604STask.class);
    
    /**
     * 
     */
    public Hmmb056MailReceiver hmmb056MailReceiver;
    
	/**
	 * HM共通ロジック
	 */
	public HmCommonLogic hmCommonLogic;
	
    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();
	/**
	 * タスクメイン処理
	 * @author shimajiri
	 */
	public void executeTask() throws IOException {
    	
		clog.info("[executeTask]タスクのメイン処理を開始します。 ");
    	
		try {
			this.hmmb056MailReceiver.init();
			// メール受信
			this.txReceive();

		} catch (Exception e) {
			this.exceptionPrint(e);
		}
		
		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }
	
	
	/**
	 * メール受信
	 * @param mpaDto
	 */
	public void txReceive() throws MessagingException,IOException {
		
		this.hmmb056MailReceiver.receiveProc();
		
	}
	
	/**
	 * 例外ログ出力
	 * @author shimajiri;2010/05/25
	 * @param e
	 */
	protected void exceptionPrint( Exception e ){
        clog.error("############################################################");
        clog.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
            clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        clog.error("############################################################");
    }
	

}