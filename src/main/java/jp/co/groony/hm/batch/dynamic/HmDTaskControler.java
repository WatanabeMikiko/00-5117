package jp.co.groony.hm.batch.dynamic;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.DtaskCtrlInfoDao;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dto.DtaskCtrlInfoDto;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrThread;

import org.apache.log4j.Logger;
import org.seasar.framework.container.S2Container;
import org.seasar.framework.container.factory.SingletonS2ContainerFactory;
import org.seasar.framework.exception.SQLRuntimeException;



/**
 * ダイナミックタスクコントローラ
 *
 * @author T.Anzawa
 *
 */
public class HmDTaskControler {

    private static Logger log = Logger.getLogger(HmDTaskControler.class);

    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();

	/**
	 * S2コンテナ(Singleton)
	 */
	private static S2Container container;

	/**
	 * ２重起動制御フラグ
	 * true : ２重起動
	 */
	private static boolean wBootFlg = false;

	/**
	 * diconパス
	 */
	private static String diconPath;

	/**
	 * メインメソッド
	 * @param args
	 */
	public static void main(String[] args) {


		log.info("********************ダイナミックタスクコントローラ起動********************");

		//diconパスの設定
		diconPath = args[0];

		try {
			//S2コンテナの生成と初期化
			SingletonS2ContainerFactory.setConfigPath(diconPath);
			SingletonS2ContainerFactory.init();
			container = SingletonS2ContainerFactory.getContainer();
		} catch( Exception e ) {
			log.error(e);
			return;
		}

		sendProcessInfoMail(
				"DTASKコントローラ起動",
				"DTASKコントローラが起動されました。" );

		final String STOP_KBN_WBOOTFILE = "1";
		final String STOP_KBN_ERRORFILE = "2";
		final String STOP_KBN_STOPFLG = "3";
		final String STOP_KBN_INTERRUPTED = "4";
		final String STOP_KBN_OUT_OF_MEMORY = "5";
		final String STOP_KBN_DB_CONNECTION_ERR = "6";
		String stopKbn = "";

		try {

    		//ダイナミックタスクコントローラの２重起動制御ファイルの確認
    		String wbootFilePath = hmProp.rPropStr("dtask.controler.wbootfile.path");
    		if(GrFile.isExistFile(wbootFilePath)){
    			log.error("ダイナミックタスクコントローラの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了");
    			wBootFlg = true;
    			stopKbn = STOP_KBN_WBOOTFILE;
    			return;		//プロセス終了
    		}else{
    			//２重起動制御ファイルの生成
   				Writer fw = new OutputStreamWriter(new FileOutputStream(wbootFilePath), "UTF-8");
   				fw.write(GrDate.getSysDateTimeStr("yyyy/MM/dd HH:mm"));
   				fw.close();
   	    		log.info("２重起動制御ファイル[" + wbootFilePath + "]を生成しました。");
    		}

    		//ダイナミックタスクコントローラのエラーファイルの確認
    		String errFilePath = hmProp.rPropStr("dtask.controler.errfile.path");
    		if(GrFile.isExistFile(errFilePath)){
    			log.error("ダイナミックタスクコントローラのエラーファイル[" + errFilePath + "]が存在します。全タスクの状態を確認して下さい。⇒プロセス終了");
    			stopKbn = STOP_KBN_ERRORFILE;
    			return;		//プロセス終了
    		}

			//各DAOコンポーネントの取得
    		DtaskCtrlInfoDao dtciDao = (DtaskCtrlInfoDao) container.getComponent("DtaskCtrlInfoDao");
    		DynamicTaskDao dtDao = (DynamicTaskDao) container.getComponent("DynamicTaskDao");

        	//タスク監視ループ
    		DtaskCtrlInfoDto dtciDto = null;
        	while(true){

        		//ダイナミックタスクコントローラ情報を取得
        		dtciDto = dtciDao.selectById(1);

        		//再起動対象時間ならば、起動中のタスクが無いことを確認して終了する
        		//当日すでに停止している場合はやらない
        		String currentTaskTime = GrDate.getSysDateTimeStr("HH:mm");
        		String lastShutdownDate = GrDate.timestampToStr(dtciDto.getLastShutdownDate(), "yyyy/MM/dd");
        		if(currentTaskTime.compareTo(dtciDto.getShutdownFromTime()) >= 0 && currentTaskTime.compareTo(dtciDto.getShutdownToTime()) <= 0
        				&& !lastShutdownDate.equals(GrDate.getSysDateTimeStr("yyyy/MM/dd"))){
        			//実行中のタスクを取得
        			List<DynamicTaskDto> runTaskDtoList = dtDao.selectAllRunningTask();
        			if (runTaskDtoList.size() == 0) {
        				log.info("********************メモリ解放のため停止********************");
        				dtciDao.updateShutdownDate(1);
        				break;
        			}
        			runTaskDtoList = null;
        		}
        		currentTaskTime = null;
        		lastShutdownDate = null;

        		//タスク（スレッド）情報のログ出力
    			log.debug(GrThread.getAllThreadsStr("タスク監視：Activeタスク情報"));

	        	//ダイナミックタスクコントローラ停止指示のチェック
	        	if(dtciDto.isStopFlg()){
	        		log.info("ダイナミックタスクコントローラの停止指示がありました");
	        		stopKbn = STOP_KBN_STOPFLG;
	        		break;	//ループをブレイクしてプロセスを終了する
	        	}

				//未終了の全タスク情報を取得
	        	List<DynamicTaskDto> dtDtoList = dtDao.selectAllNotEnd();

	        	//タスクの起動制御
	        	String threadId = null;
	        	for(DynamicTaskDto dtDto : (List<DynamicTaskDto>) dtDtoList){

	        		//スレッドIDの生成
	        		threadId = dtDto.getFunctionId() + dtDto.getCompanyCd() + dtDto.getDtaskId();

	        		log.debug("[" + threadId + "]タスク監視：controlCd=" + dtDto.getDtControlCd() + ",status=" + dtDto.getDtStatus());

	        		if(HmConst.TK_CTRCD_NONDELAY.equals(dtDto.getDtControlCd())){
		        		//即時起動
	        			if(HmConst.TK_STS_INIT.equals(dtDto.getDtStatus())){
	        				nonDelayTaskBoot(dtDto);
	        			}else{
	        				log.debug("[" + threadId + "]タスク監視：タスクが起動中ためタスク起動処理は行いません");
	        			}

		        	}else if(HmConst.TK_CTRCD_TIMER_ONCE.equals(dtDto.getDtControlCd())){
		        		//日時指定起動
	        			if(HmConst.TK_STS_INIT.equals(dtDto.getDtStatus())){
			        		timerOnceTaskBoot(dtDto);
	        			}else{
	        				log.debug("[" + threadId + "]タスク監視：タスクが起動中のためタスク起動処理は行いません");
	        			}

		        	}else if(HmConst.TK_CTRCD_STOP.equals(dtDto.getDtControlCd())){
		        		//停止指示
		        		if(!HmConst.TK_STS_INIT.equals(dtDto.getDtStatus())){
		        			taskStop(dtDto);
		        		}else{
	        				log.debug("[" + threadId + "]タスク監視：タスクが起動中ではないためタスク停止処理は行いません");
		        		}

	        		}else{
	        			log.warn("#####タスク監視：無効なタスク制御コードです#####");	//プロセスは終了しない
		        	}
	        		threadId = null;
	        	}

	        	dtDtoList = null;
				//インターバル
				Thread.sleep(dtciDto.getTskInterval().intValue());
				dtciDto = null;

			}//タスク監視ループ END
		} catch (InterruptedException e) {
			log.error("##########ダイナミックタスクコントローラのメインスレッドに誰かが割込みをかけました##########");
			exceptionPrint(e);
			stopKbn = STOP_KBN_INTERRUPTED;

		} catch( OutOfMemoryError e ) {
			log.error("########out of memory発生！！#########out of memory発生！！########out of memory発生！！#######");
			exceptionPrint(e);
			stopKbn = STOP_KBN_OUT_OF_MEMORY;

		} catch( SQLRuntimeException e ) {
			String msg = e.getMessage();
			if (msg != null &&
					(msg.indexOf("SQLState=08000") != -1
					|| msg.indexOf("SQLState=08003") != -1
					|| msg.indexOf("SQLState=08001") != -1
					|| msg.indexOf("SQLState=08006") != -1
					|| msg.indexOf("SQLState=08004") != -1)
					) {
    			log.error("########DB接続エラー発生！！#########DB接続エラー発生！！########DB接続エラー発生！！#######");
    			exceptionPrint(e);
    			stopKbn = STOP_KBN_DB_CONNECTION_ERR;
			}

		} catch (Exception e) {
			log.error("##########ダイナミックタスクコントローラで予測しない例外が発生しました##########");
			exceptionPrint(e);

			//障害ファイルの生成
			try {
	    		String errFilePath = hmProp.rPropStr("dtask.controler.errfile.path");
				Writer fw = new OutputStreamWriter(new FileOutputStream(errFilePath), "UTF-8");
				fw.write(GrDate.getSysDateTimeStr("yyyy/MM/dd HH:mm"));

				fw.write("\r\n");
				StringWriter sw = new StringWriter();;
				PrintWriter  pw = new PrintWriter(sw);
				e.printStackTrace(pw);
				fw.write(sw.toString());

				fw.close();
			} catch (IOException ioe) {
				exceptionPrint(ioe);
			}

		} finally {
    		//一応、アクティブなスレッドが無くなるまで待ち合わせる。
    		//[理由]ログでバッチスケジューラ終了と出力されても、スレッドが残っていればプロセスは終了しないのでややこしいから
    		while(isExistActiveTask()){
    			log.info(GrThread.getAllThreadsStr("全タスクの終了を待ち合わせます"));
    			//ちょっと待つ
    			try {
					Thread.sleep(5000);
				} catch (InterruptedException e) {
					exceptionPrint(e);
				}
    		}
    		log.info("タスクの終了待ち完了");

    		if( true == stopKbn.equals( STOP_KBN_WBOOTFILE ) ) {
            	sendProcessInfoMail(
        				"DTASKコントローラ停止",
        				"2重起動制御ファイルが存在する為、DTASKコントローラが停止されました。" );
            } else if( true == stopKbn.equals( STOP_KBN_ERRORFILE ) ) {
            	sendProcessInfoMail(
        				"DTASKコントローラ停止",
        				"エラーファイルが存在する為、DTASKコントローラが停止されました。" );
            } else if( true == stopKbn.equals( STOP_KBN_STOPFLG ) ) {
            	sendProcessInfoMail(
        				"DTASKコントローラ停止",
        				"停止指示により、DTASKコントローラが停止されました。" );
            } else if( true == stopKbn.equals( STOP_KBN_INTERRUPTED ) ) {
            	sendProcessInfoMail(
        				"DTASKコントローラ停止",
        				"メインスレッドに割り込みが発生した為、DTASKコントローラが停止されました。" );
            } else if( true == stopKbn.equals( STOP_KBN_OUT_OF_MEMORY ) ) {
            	sendProcessInfoMail(
        				"PK：ダイナミックタスクでout of memory発生",
        				"ダイナミックタスクで生成するスレッドが起動しない可能性あるため、しばらくの間監視したほうがいい。MNの動作が遅ければMN再起動。" );

            } else if( true == stopKbn.equals( STOP_KBN_DB_CONNECTION_ERR ) ) {
            	sendProcessInfoMail(
        				"DTASKコントローラ停止",
        				"DBとの接続ができません。" );
            } else {
            	sendProcessInfoMail(
        				"DTASKコントローラ停止",
        				"何らかの原因により、DTASKコントローラが停止されました。" );
            }

    		//S2コンテナの破棄
            container.destroy();

            //２重起動制御ファイルの削除
            if(false == wBootFlg){
	    		String wbootFilePath;
				try {
					wbootFilePath = hmProp.rPropStr("dtask.controler.wbootfile.path");
		    		GrFile.del(wbootFilePath);
		    		log.info("２重起動制御ファイルを削除しました。");
				} catch (IOException e) {
					exceptionPrint(e);
				}
            }

            log.info("********************ダイナミックタスクコントローラ終了********************");
        }
	}

	/**
	 * タスクの即時起動処理
	 * @param dtDto
	 */
	private static void nonDelayTaskBoot(DynamicTaskDto dtDto) {

		log.debug("nonDelayTaskBoot() START");

		//スレッド名（「機能ID」＋「会社コード」＋「タスクID」）の生成
		String threadName = dtDto.getFunctionId() + dtDto.getCompanyCd() + dtDto.getDtaskId();

		log.info("[" + threadName + "]タスクの即時起動処理を開始します");

		//該当タスクをスレッドとして起動する
		if(!GrThread.isActiveThread(threadName))	//一応チェック
		{
			//コンポーネント名(＝機能ID)でコンポーネントを取得
			HmDTask thread = (HmDTask) container.getComponent(dtDto.getFunctionId());
        	//タスク情報設定
        	thread.setName(threadName);					//スレッド名
        	thread.setDtaskId(dtDto.getDtaskId());		//タスクID
        	thread.setDiconPath(diconPath);				//diconパス

        	log.info("[" + threadName + "]タスクスレッドをスタートします");
			thread.start();

		}else{
    		log.info("[" + threadName + "]タスクスレッドがActiveなため、タスクスレッドのスタートは行いません");
		}

		log.info("[" + threadName + "]タスクの即時起動処理を終了します");
		log.debug("nonDelayTaskBoot() END");
	}

	/**
	 * タスクの日時指定起動処理
	 * @param dtDto
	 */
	private static void timerOnceTaskBoot(DynamicTaskDto dtDto) {

		log.debug("timerOnceTaskBoot() START : specifiedTime=" + dtDto.getDtSpecifiedTime());

		//該当タスクをスレッドとして起動する
		if(GrDate.getSysDateTimeStr("yyyy/MM/dd HH:mm").compareTo(dtDto.getDtSpecifiedTime()) >= 0 ){

			//スレッド名（「機能ID」＋「会社コード」＋「タスクID」）の生成
			String threadName = dtDto.getFunctionId() + dtDto.getCompanyCd() + dtDto.getDtaskId();

			log.info("[" + threadName + "]タスクの日時指定起動処理を開始します（指定時刻=" + dtDto.getDtSpecifiedTime() + "）");

			if(!GrThread.isActiveThread(threadName))	//一応チェック
			{
				//コンポーネント名(＝機能ID)でコンポーネントを取得
				HmDTask thread = (HmDTask) container.getComponent(dtDto.getFunctionId());
	        	//タスク情報設定
	        	thread.setName(threadName);					//スレッド名
	        	thread.setDtaskId(dtDto.getDtaskId());		//タスクID
	        	thread.setDiconPath(diconPath);				//diconパス
	        	//スレッドスタート
	        	log.info("[" + threadName + "]タスクスレッドをスタートします");
    			thread.start();

			}else{
        		log.info("[" + threadName + "]タスクスレッドがActiveなため、タスクスレッドのスタートは行いません");
    		}

			log.info("[" + threadName + "]タスクの日時指定起動処理を終了します");
		}

		log.debug("timerOnceTaskBoot() END");
	}

	/**
	 * タスクの停止処理
	 * ※停止するタイミングは、タスククラス側の実装によります。
	 *
	 * @param dtDto
	 */
	private static void taskStop(DynamicTaskDto dtDto) {

		log.debug("taskStop() START");

		//スレッド名（「機能ID」＋「会社コード」＋「タスクID」）の生成
		String threadName = dtDto.getFunctionId() + dtDto.getCompanyCd() + dtDto.getDtaskId();

		log.info("[" + threadName + "]タスクの停止処理を開始します");

		//停止指示されたスレッドを取得
		Thread thread = GrThread.getThreadByName(threadName);
		if(null == thread){
			log.info("[" + threadName + "]タスクスレッドが存在しないため、タスクスレッドの停止処理は行いません");
		}else{
			log.info("[" + threadName + "]停止スレッド情報：" + thread);
			//スレッドに割り込み
			thread.interrupt();
		}

		log.info("[" + threadName + "]タスクの停止処理を終了します");
		log.debug("taskStop() END");

	}

	/**
	 * アクティブなタスク（スレッド）があるかどうか
	 */
	public static boolean isExistActiveTask() {

      boolean flg = false;

      int count = Thread.activeCount();

      Thread[] list = new Thread[count];
      int n = Thread.enumerate(list);

      for (int i = 0; i < n; i++) {
    	  if("hm".equals(list[i].getName().substring(0, 2))){
    		  flg = true;
    		  break;
    	  }
      }

      //該当なし
      return flg;

   }

    /**
     * 例外ログ出力
     */
    private static void exceptionPrint( Throwable e ){
        log.error("############################################################");
        log.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
            log.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        log.error("############################################################");
    }

    /**
     * プロセスの死活状態を管理者にメールで送信する。
     * 09/12/18 ootsubo
     */
    private static void sendProcessInfoMail( final String subject, final String body ) {

    	try {
    		HmCommonLogic hmCommonLogic = (HmCommonLogic)container.getComponent("hmCommonLogic");

    		String sendFlg = hmCommonLogic.getStrParam( null, null, "dtask.process.info.send.flg" );
    		if( false == "1".equals( sendFlg ) ) {
    			return;
    		}

	    	HmMailSender hmMailSender = (HmMailSender)container.getComponent("hmMailSender");

	    	hmMailSender.setSmtpSvrInfo();

			String rootUrl = hmProp.rPropStr("hm.webapp.root");
			String kankyou = "開発";
	    	try {
				kankyou = rootUrl.substring(rootUrl.indexOf("//") + 2, rootUrl.indexOf("."));
	    	} catch( Exception e ) {
	    		//Exceptionが発生した場合はスルーする。
	    	}

			String sendListStr = hmCommonLogic.getStrParam( null, null, "dtask.process.info.send.address" );
			List<String> sendToList = new ArrayList<String>();
			String[] adds = sendListStr.split( ";" );
			for( String str : adds ) {
				sendToList.add( str );
			}

			//送信情報設定
			hmMailSender.setSendMailInfo(
					subject + "(" + kankyou + "環境)",
					body + "\n\n(" + kankyou + "環境)",
					sendToList,
					"dTaskProcessInfo@power-k.jp",
					"DTASK起動情報",
					null,
					null,
					null);

			hmMailSender.send();
    	} catch( Exception e ) {
    		exceptionPrint(e);
    	}
    }
}
