package jp.co.groony.hm.batch.statical.hmma.hmma006;

import java.io.IOException;

import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;

import org.apache.log4j.Logger;




/**
 * メルマガ空メールバッチ
 * 
 * @author ikemoto
 * 
 */
public abstract class Hmma00600STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma00600STask.class);
    
    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();
	
	/**
	 * 登録メール受信ロジック
	 */
	public Hmma006EmpRegMailReceiver regMailReceiver;
	
	/**
	 * 解除メール受信ロジック
	 */
	public Hmma006EmpQuitMailReceiver quitMailReceiver;
	
	/**
	 * HM共通ロジック
	 */
	public HmCommonLogic hmCommonLogic;
	
    /**
     * バッチ処理の実行
     * @throws Exception 
     */
    public void executeTask() throws Exception {
    	
		clog.info("[executeTask]タスクのメイン処理を開始します。 ");
    	
		try {
			this.regMailReceiver.init();
			this.quitMailReceiver.init();
			// メール受信
			this.txReceiveMail();
			
		} catch (Exception e) {
			this.exceptionPrint(e);
		}
		
		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }
    
    /**
     * ダミーメソッド
     * DBのトランザクションをautocommitにさせるため
     *
     */
    public void dummyProc(){
    	
    }
    
	/**
	 * メール受信処理
	 *
	 */
	public void txReceiveMail() throws IOException {
		
		clog.info("■■■■■メール受信処理（メルマガ空メール）START■■■■■");
				
		try {
			this.regMailReceiver.receiveProc();
			this.quitMailReceiver.receiveProc();
			
		} catch( Exception e ) {
			// 例外が発生した場合、ログを出力して処理を継続する
			this.exceptionPrint( e );
		}
			
		
		clog.info("■■■■■メール受信処理（メルマガ空メール）END■■■■■");
	}
	
    /**
     * 例外ログ出力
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
