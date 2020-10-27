package jp.co.groony.hm.batch.statical.hmma.hmma016;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.List;

import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;




/**
 * ディスク使用容量更新バッチ
 *
 * @author ootsubo
 *
 */
public abstract class Hmma01697STask extends HmSTask {

	/**
	 * Logger
	 */
    private static Logger clog = Logger.getLogger(Hmma01697STask.class);

    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();

	/**
	 * アクティブスレッド数
	 */
    private int threadCnt = 0;

	/**
	 * 購入サービステーブルDAO
	 */
	public KounyuServiceDao kouSrvDao;

    /**
     * バッチ処理の実行
     * @throws Exception
     */
    public void executeTask() {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {
			// DB更新
			this.updDiscUsedSize();

		} catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

	/**
	 * スレッド発行
	 *
	 */
	public void updDiscUsedSize() throws IOException {

		clog.info("■■■■■ディスク使用容量更新START■■■■■");

		boolean wBootFlg = false;
		String wbootFilePath = hmProp.rPropStr( "stask.calcdisc.wbootfile.path" );
		try {

	   		// ディスク使用容量更新タスクの２重起動制御ファイルの確認
			if( true == GrFile.isExistFile( wbootFilePath ) ) {
				clog.error( "ディスク使用容量更新タスクの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
				wBootFlg = true;
				clog.info("■■■■■ディスク使用容量更新END■■■■■");
				return;		//プロセス終了
			} else {
				//２重起動制御ファイルの生成
					Writer fw = new OutputStreamWriter( new FileOutputStream( wbootFilePath ), "UTF-8" );
					fw.write( GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ) );
					fw.close();
					clog.info( "２重起動制御ファイル[" + wbootFilePath + "]を生成しました。" );
			}

			// 購入サービスのある全ての会社コードを取得
			List<Integer> companyCdList = this.kouSrvDao.selectAllCompanyCd();

			// スレッド数（会社数）
//			this.threadCnt = 1;
			this.threadCnt = companyCdList.size();

			// 会社ループ
			for( Integer companyCd : companyCdList ) {

//				// debug!!
//				if( 3 != companyCd ) {
//					continue;
//				}

				Hmma01698STask hmma01698STask = new Hmma01698STask( companyCd, this );

				hmma01698STask.start();

				//負荷が掛かるので待ち
				Thread.sleep(10000);
			}

	        // 子スレッドの終了を待つ
	        this.waitSync();

		} catch( Exception e ) {

			this.exceptionPrint(e);

		} finally {

	        //２重起動制御ファイルの削除
	        if(false == wBootFlg){
				try {
		    		GrFile.del(wbootFilePath);
		    		clog.info("２重起動制御ファイルを削除しました。");
				} catch (IOException e) {
					this.exceptionPrint(e);
				}
	        }
		}

		clog.info("■■■■■ディスク使用容量更新END■■■■■");
	}

	/**
	 * 子スレッドの処理終了時に実行される
	 *
	 */
	public synchronized void delSync( Integer companyCd ) {

		clog.debug("[delSync]【子スレッド：" + companyCd + 	"】からの通知【処理終了】");
        // 同期オブジェクトの削除
        this.threadCnt--;
        try {
          notify();
        } catch (Exception e) {
          clog.error("####################◆" + companyCd + "◆ delSync()  ######################");
          this.exceptionPrint(e);
        }
	}

	/**
	 * 子スレッドの終了まで待機する
	 *
	 */
	public synchronized void waitSync() {

		clog.debug("◆[waitSync]全子スレッドの終了まで待機。");
        // 同期オブジェクトの待ち合わせ（子がすべて終了するまで待つ）
        while( 0 < this.threadCnt ) {
          try {
            wait();
          } catch (Exception e) {
        	  clog.error("#################### waitSync()  ######################");
        	  this.exceptionPrint(e);
          }
        }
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
