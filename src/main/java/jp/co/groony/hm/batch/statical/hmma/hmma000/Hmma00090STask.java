package jp.co.groony.hm.batch.statical.hmma.hmma000;

import java.io.IOException;

import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.UserConnectionDao;
import jp.co.groony.hm.logic.HmCommonLogic;

import org.apache.log4j.Logger;




/**
 * ユーザ接続情報削除バッチ
 * 
 * ※10/10/19 ootsubo 削除予定。
 * 　削除した際、cronの設定からも削除する（現在はコメントとなっている。）。
 * 
 * @author ikemoto
 * 
 */
public abstract class Hmma00090STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma00090STask.class);
    
    /**
	 * パラメータの取得
	 */
	public HmCommonLogic hmCommonLogic;
    
	/**
	 * ユーザ接続情報テーブルDAO
	 */
	public UserConnectionDao userConnectionDao;
	
    /**
     * バッチ処理の実行
     * @throws Exception 
     */
    public void executeTask() {
    	
		clog.info("[executeTask]タスクのメイン処理を開始します。 ");
    	
		try {
			// DB更新
			this.deleteConnectionInfo();
			
		} catch (Exception e) {
			this.exceptionPrint(e);
		}
		
		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

	/**
	 * 更新処理
	 *
	 */
	public void deleteConnectionInfo() throws IOException {
		
		clog.info("■■■■■ユーザ接続情報の削除START■■■■■");
		
//		Date tD = GrDate.addMinute(
//				GrDate.getSysDate(), -1*hmCommonLogic.getIntegerParam(null, null, "hmma00090STask.user.connection.time"));
//		
//		userConnectionDao.deleteUserConnectionInfo(GrDate.dateToStr(tD, "yyyyMMddkkmmss"));
		
		clog.info("■■■■■ユーザ接続情報の削除END■■■■■");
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
