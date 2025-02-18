package jp.co.groony.hm.batch.statical.hmma.hmma006;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;

import org.apache.log4j.Logger;

import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;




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

		boolean wBootFlg = false;
		String wbootFilePath = hmProp.rPropStr( "stask.hmma00600.wbootfile.path" );
		try {
	   		// メール受信タスクの２重起動制御ファイルの確認
			if( true == GrFile.isExistFile( wbootFilePath ) ) {
				clog.error( "メール受信処理（メルマガ空メール）の２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
				wBootFlg = true;
				clog.info("■■■■■メール受信処理（メルマガ空メール）END■■■■■");
				return;		//プロセス終了
			} else {
				//２重起動制御ファイルの生成
				Writer fw = new OutputStreamWriter( new FileOutputStream( wbootFilePath ), "UTF-8" );
				fw.write( GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ) );
				fw.close();
				clog.info( "２重起動制御ファイル[" + wbootFilePath + "]を生成しました。" );
			}
			this.regMailReceiver.init();
			this.quitMailReceiver.init();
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
