package jp.co.groony.hm.batch.statical.hmmk.hmmk000;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;

import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;

/**
 * 会員登録空メールバッチ
 * @author shirokawa
 */
public abstract class Hmmk00004STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmmk00004STask.class);

	/**
	 * 会員登録メール受信ロジック
	 */
	public Hmmk000EmpKaiinMailReceiver kaiinMailReceiver;

	/**
	 * バッチ処理の実行
	 * @throws Exception
	 */
	public void executeTask() throws Exception {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		boolean wBootFlg = false;
		String wbootFilePath = this.kaiinMailReceiver.hmProp.rPropStr( "stask.kaiinMail.wbootfile.path" );

   		// 契約追加・解約バッチの２重起動制御ファイルの確認
		if( true == GrFile.isExistFile( wbootFilePath ) ) {
			clog.error( "会員登録空メールバッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
			wBootFlg = true;
			clog.info("■■■■■会員登録空メールバッチEND■■■■■");
			return;		//プロセス終了
		} else {
			//２重起動制御ファイルの生成
			Writer fw = new OutputStreamWriter( new FileOutputStream( wbootFilePath ), "UTF-8" );
			fw.write( GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ) );
			fw.close();
			clog.info( "２重起動制御ファイル[" + wbootFilePath + "]を生成しました。" );
		}

		try {
			this.kaiinMailReceiver.init();
			// メール受信
			this.receiveMail();
		}catch (Exception e) {
			this.exceptionPrint(e);
		} finally {

	        //２重起動制御ファイルの削除
	        if(false == wBootFlg){
				try {
		    		clog.info("２重起動制御ファイルを削除開始。"+GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ));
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
	 * メール受信
	 *
	 */
	public void receiveMail() throws IOException {
		clog.info("■■■■■会員登録空メールバッチSTART■■■■■");

		kaiinMailReceiver.cnt = 0;
		try {
			while(kaiinMailReceiver.cnt < 10) {
				kaiinMailReceiver.cnt++;
				kaiinMailReceiver.retryFlg = false;
				this.kaiinMailReceiver.receiveProc();
				if (!kaiinMailReceiver.retryFlg) break;
			}
		} catch( Exception e ) {
			// 例外が発生した場合、ログを出力して処理を継続する
			this.exceptionPrint( e );
		}

		clog.info("■■■■■会員登録空メールバッチEND■■■■■");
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
