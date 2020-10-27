package jp.co.groony.hm.batch.statical.hmma.hmma052;

import java.io.IOException;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.ScheduleDao;
import jp.co.groony.hm.dto.ScheduleDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;

import org.apache.log4j.Logger;


/**
 * スケジュールメール送信タスク
 * 
 * スレッド処理で送信処理
 * 
 * @author shimajiri:2010/05/25
*/
public class Hmma05200STask extends HmSTask{
	
	/**
	 * 子クラス用のロガー
	 */
    private static Logger clog = Logger.getLogger(Hmma05200STask.class);
    
    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();

    /**
     * スケジュールDao
     * @author shimajiri
     */
    public ScheduleDao scheduleDao;
    
	/**
	 * タスクメイン処理
	 * @author shimajiri
	 */
	public void executeTask() throws IOException {
    	
		clog.info("[executeTask]タスクのメイン処理を開始します。 ");
    	
		try {
			// メール送信
			this.transitMail();
			
		} catch (Exception e) {
			this.exceptionPrint(e);
		}
		
		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }
	/**
	 * 送信スレッド実行処理
	 * @author shimajiri;2010/05/25
	 */
	public void transitMail (){	
		
		try {
			// SQL引数を設定
			Timestamp timestamp = GrDate.getSysTimestamp();
			// SQL引数（日にち）
			String day = GrDate.timestampToStr(timestamp, "yyyy/MM/dd");
			Timestamp date = GrDate.strToTimestamp(day, "yyyy/MM/dd");
			// SQL引数（時刻）
			String times = GrDate.timestampToStr(timestamp, "HH:mm");
			Time time = GrDate.strToTime(times, "HH:mm");
			
			// スケジュール一覧
			List<ScheduleDto> scheduleList = 
				this.scheduleDao.selectByScheduleBatch( date, time );
			
			for( ScheduleDto scheduleDto : scheduleList ) {
				
				Hmma05201STask hmma05201STask = new Hmma05201STask( scheduleDto );
				
				hmma05201STask.start();
			}
		} catch( Exception e ) {
			
			this.exceptionPrint(e);
			
		} finally {
		
		}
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