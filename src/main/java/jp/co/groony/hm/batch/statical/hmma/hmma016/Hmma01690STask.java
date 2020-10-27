package jp.co.groony.hm.batch.statical.hmma.hmma016;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KounyuServiceDao;

import org.apache.log4j.Logger;




/**
 * メール格納ディレクトリ使用サイズ更新バッチ
 * ※10/12/20 ootsubo 別クラス(Hmma01697STask)に処理を移行した為、当バッチは廃止。
 * 
 * @author ootsubo
 * 
 */
public abstract class Hmma01690STask extends HmSTask {

	/**
	 * Logger
	 */
    private static Logger clog = Logger.getLogger(Hmma01690STask.class);
    
	/**
	 * 会社テーブルDAO
	 */
	public CompanyDao companyDao;
	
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
			this.txUpdMailBoxUsedSize();
			
		} catch (Exception e) {
			this.exceptionPrint(e);
		}
		
		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

	/**
	 * 更新処理
	 *
	 */
	public void txUpdMailBoxUsedSize() throws IOException {
		
		clog.info("■■■■■メールBOX使用容量更新START■■■■■");
		
		// ジョイントメールを使用している会社一覧取得
		Integer[] companyCdArray = 
			this.kouSrvDao.selectCompanyCdByServiceCd( HmConst.SERVICE_CD_PRO );
		
		// スレッド数（会社数）
		this.threadCnt = companyCdArray.length;
		
		// 会社ループ
		for( Integer companyCd : companyCdArray ) {
			
			Hmma01694STask hmma01694STask = new Hmma01694STask( companyCd, this );
			
			hmma01694STask.start();
		}
		
        // 子スレッドの終了を待つ
        this.waitSync();
		
		clog.info("■■■■■メールBOX使用容量更新END■■■■■");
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
