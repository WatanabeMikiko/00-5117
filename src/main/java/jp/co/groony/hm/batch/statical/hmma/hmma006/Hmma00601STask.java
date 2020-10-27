package jp.co.groony.hm.batch.statical.hmma.hmma006;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;

import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;




/**
 * 配信エラーメール受信バッチ
 * 
 * @author ikemoto
 * 
 */
public abstract class Hmma00601STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma00601STask.class);
    
    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();
	
	/**
	 * 配信エラーメール受信ロジック
	 */
	public Hmma006ErrMailReceiver errMailReceiver;
	
    /**
     * バッチ処理の実行
     * @throws Exception 
     */
    public void executeTask() throws Exception {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		boolean wBootFlg = false;
		String wbootFilePath = hmProp.rPropStr( "stask.errmail.wbootfile.path" );
		try {
	   		// メール受信タスクの２重起動制御ファイルの確認
			if( true == GrFile.isExistFile( wbootFilePath ) ) {
				clog.error( "配信エラーメール受信バッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
				wBootFlg = true;
				clog.info("■■■■■配信エラーメール受信バッチEND■■■■■");
				return;		//プロセス終了
			} else {
				//２重起動制御ファイルの生成
				Writer fw = new OutputStreamWriter( new FileOutputStream( wbootFilePath ), "UTF-8" );
				fw.write( GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ) );
				fw.close();
				clog.info( "２重起動制御ファイル[" + wbootFilePath + "]を生成しました。" );
			}
			this.errMailReceiver.init();
			// メール受信
			this.txReceiveMail();
		} catch (Exception e) {
			this.exceptionPrint(e);
		} finally {
	        //２重起動制御ファイルの削除
	        if(false == wBootFlg){
				try {
		    		GrFile.del(wbootFilePath);
		    		clog.info("２重起動制御ファイルを削除しました。");
				} catch (IOException e) {
					exceptionPrint(e);
				}
	        }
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
		
		clog.info("■■■■■メール受信処理（配信エラーメール受信）START■■■■■");
				
		try {
			this.errMailReceiver.receiveProc();
			
		} catch( Exception e ) {
			// 例外が発生した場合、ログを出力して処理を継続する
			this.exceptionPrint( e );
		}
			
		
		clog.info("■■■■■メール受信処理（配信エラーメール受信）END■■■■■");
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
