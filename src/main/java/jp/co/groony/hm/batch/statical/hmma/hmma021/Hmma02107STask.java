package jp.co.groony.hm.batch.statical.hmma.hmma021;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.DailyRegistCountDao;

/**
 * 日別登録数（LiveMembers登録数、メール登録数）作成バッチ
 * @author shirokawa
 */
public abstract class Hmma02107STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmma02107STask.class);

	/**
	 * 日別登録数（LiveMembers登録数、メール登録数）DAO
	 */
	public DailyRegistCountDao dailyRegistCountDao;

	/**
	 * バッチ処理の実行
	 */
	public void executeTask() {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {
			//日別登録数（LiveMembers登録数、メール登録数）作成
			this.createDailyRegistCount();

		} catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
	}

	/**
	 * 日別登録数（LiveMembers登録数、メール登録数）作成
	 */
	public void createDailyRegistCount() throws Exception {

		clog.info("■■■■■日別登録数（LiveMembers登録数、メール登録数）作成START■■■■■");

		try{

			//昨日のデータが無いときのみ処理を行う
			if(!this.dailyRegistCountDao.selectIsExistsYesterday()){
				//昨日のデータを作成インサートする
				this.dailyRegistCountDao.insertYesterday(HmConst.BATCH_SYSTEM_USERID);
			}else{
				clog.warn("日別登録数（LiveMembers登録数、メール登録数）作成：データありのため処理を行わない。");
			}

		}catch(Exception e){
			this.exceptionPrint(e);
		}

		clog.info("■■■■■日別登録数（LiveMembers登録数、メール登録数）作成END■■■■■");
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
