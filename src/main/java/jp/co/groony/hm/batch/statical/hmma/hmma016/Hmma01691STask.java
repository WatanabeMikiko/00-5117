package jp.co.groony.hm.batch.statical.hmma.hmma016;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;




/**
 * メール受信バッチ
 *
 * @author ootsubo
 *
 */
public abstract class Hmma01691STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma01691STask.class);

    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();

	/**
	 * 会社テーブルDAO
	 */
	public CompanyDao companyDao;

	/**
	 * ジョイントメールアプリテーブルDAO
	 */
	public MailProAppDao mailProAppDao;

	/**
	 * アクティブスレッド数
	 */
    private int threadCnt = 0;

    /**
     * バッチ処理の実行
     * @throws Exception
     */
    public void executeTask() throws Exception {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {
			// メール受信
			this.receiveMail();

		} catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

	/**
	 * メール受信処理
	 *
	 */
	public void receiveMail() throws IOException {

		clog.info("■■■■■メール受信処理START■■■■■");

		// 11/02/18 ootsubo
		// 2重起動制御ファイル生成から20分経過してもプロセスが終わっていない場合は、強制的に終了させる為、起動時間を保持。
		Timestamp startTs = GrDate.getSysTimestamp();

		boolean wBootFlg = false;
		String wbootFilePath = hmProp.rPropStr( "stask.mailrec.wbootfile.path" );
		try {

	   		// メール受信タスクの２重起動制御ファイルの確認
			if( true == GrFile.isExistFile( wbootFilePath ) ) {
				clog.error( "メール受信タスクの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
				wBootFlg = true;
				clog.info("■■■■■メール受信処理END■■■■■");
				return;		//プロセス終了
			} else {
				//２重起動制御ファイルの生成
					Writer fw = new OutputStreamWriter( new FileOutputStream( wbootFilePath ), "UTF-8" );
//					fw.write( GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ) );
					fw.write( GrDate.timestampToStr( startTs, "yyyy/MM/dd HH:mm:sss" ) );
					fw.close();
					clog.info( "２重起動制御ファイル[" + wbootFilePath + "]を生成しました。" );
			}

			// ジョイントメールを購入している会社一覧
			List<CompanyDto> companyList =
				this.companyDao.selectByKounyuService( HmConst.SERVICE_CD_PRO );

//			this.threadCnt = 1;
			this.threadCnt = companyList.size();

			for( CompanyDto companyDto : companyList ) {

//				// debug!!
//				if( 3 != companyDto.getCompanyCd() ) {
//					continue;
//				}

				Hmma01693STask hmma01693STask = new Hmma01693STask( companyDto.getCompanyCd(), this );

				hmma01693STask.start();

				//負荷が掛かるので待ち
				Thread.sleep(10000);
			}

	        // 子スレッドの終了を待つ
//			this.waitSync();
	        this.waitSync( startTs );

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

		clog.info("■■■■■メール受信処理END■■■■■");
	}

	/**
	 * 子スレッドの処理終了時に実行される
	 *
	 */
	public synchronized void delSync( Integer compnayCd ) {

//		clog.debug("[delSync]【子スレッド：" + compnayCd + 	"】からの通知【処理終了】");
		clog.info("[delSync]【子スレッド：" + compnayCd + 	"】からの通知【処理終了】");
        // 同期オブジェクトの削除
        this.threadCnt--;
        try {
          notify();
        } catch (Exception e) {
          clog.error("####################◆" +compnayCd + "◆ delSync()  ######################");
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
	 * 子スレッドの終了まで待機する
	 *
	 */
	public synchronized void waitSync( Timestamp startTs ) {

		clog.debug("◆[waitSync]全子スレッドの終了まで待機。");
        // 同期オブジェクトの待ち合わせ（子がすべて終了するまで待つ）
        while( 0 < this.threadCnt ) {
          try {

            wait();

    		// 11/02/18 ootsubo
    		// 2重起動制御ファイル生成から20分経過してもプロセスが終わっていない場合は、強制的に終了させる。
    		if( -1 == GrDate.addMinuteTimestamp( startTs, 20 ).compareTo( GrDate.getSysTimestamp() ) ) {

    			clog.error("#################### threadCnt=" + this.threadCnt + "：起動から20分経過した為プロセスを終了させる。 ######################");
    			this.threadCnt = 0;
    		}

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
