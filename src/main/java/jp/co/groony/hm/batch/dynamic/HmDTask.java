package jp.co.groony.hm.batch.dynamic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.framework.container.S2Container;
import org.seasar.framework.container.factory.SingletonS2ContainerFactory;
import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * ダイナミックタスクのスーパークラス
 * ※ダイナミックタスククラスはスレッドです。
 *
 * @author T.Anzawa
 *
 */
public abstract class HmDTask extends Thread{

    private static Logger log = Logger.getLogger(HmDTask.class);

	/**
	 * S2コンテナ(Singleton) ※DI可能なため実はいらなかった
	 */
	private S2Container container;

	/**
	 * タスクID　※ダイナミックタスクコントローラから設定される
	 */
	protected Integer dtaskId;

	/**
	 * diconパス　※ダイナミックタスクコントローラから設定される
	 */
	protected String diconPath;

	/**
	 * タスク終了ステータス　※内部制御用
	 * 0:終了(正常)　1:終了(停止指示)　2:終了(エラー)
	 */
	private int tkEndStatus = 0;

	/**
	 * タスクパラメータリスト ※内部で設定
	 */
	private List<String> dtParamList;

	/**
	 * エクスパンド向けカスタマイズパラメータ値
	 */
	public Boolean customizeExpandFlg;

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * タスクのコンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。
	 * 　引数(name)はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name　スレッド名
	 */
	public HmDTask(String name) {

		super(name);					//スレッド名　※ここで設定されるのはdiconのダミー値

		//S2コンテナの作成と初期化
		SingletonS2ContainerFactory.setConfigPath(this.diconPath);
		SingletonS2ContainerFactory.init();
		container = SingletonS2ContainerFactory.getContainer();
	}

	/**
	 * コンポーネントの取得
	 * ※コンテナを意識させないように、一応ラップする。→※DI可能なため実はいらなかった
	 *
	 * @param compornentName : コンポーネント名
	 */
	protected Object getCompornent(String compornentName){

		if(GrStr.isBlank(compornentName)) return null;

      	//コンポーネントの取得
        return container.getComponent(compornentName);
	}

	/**
	 * タスク停止指示のチェック
	 * ※一応ラップ。
	 */
	protected boolean taskStopCheck(){

		return Thread.interrupted();
	}

	/**
	 * タスクパラメータの取得（文字列）
	 * @param int index : 1～10
	 * @return パラメータなしの場合 : NULL
	 */
	protected String getDtParamString(int index){

		if(1 == index) return this.dtParamList.get(0);
		else if(2 == index) return this.dtParamList.get(1);
		else if(3 == index) return this.dtParamList.get(2);
		else if(4 == index) return this.dtParamList.get(3);
		else if(5 == index) return this.dtParamList.get(4);
		else if(6 == index) return this.dtParamList.get(5);
		else if(7 == index) return this.dtParamList.get(6);
		else if(8 == index) return this.dtParamList.get(7);
		else if(9 == index) return this.dtParamList.get(8);
		else if(10 == index) return this.dtParamList.get(9);
		else return null;
	}

	/**
	 * タスクパラメータの取得（数値）
	 * @param int index : 1～10
	 * @return パラメータなしの場合、数値変換不可の場合 : NULL
	 */
	protected Integer getDtParamInteger(int index){

		try{
			if(1 == index) return Integer.valueOf(this.dtParamList.get(0));
			else if(2 == index) return Integer.valueOf(this.dtParamList.get(1));
			else if(3 == index) return Integer.valueOf(this.dtParamList.get(2));
			else if(4 == index) return Integer.valueOf(this.dtParamList.get(3));
			else if(5 == index) return Integer.valueOf(this.dtParamList.get(4));
			else if(6 == index) return Integer.valueOf(this.dtParamList.get(5));
			else if(7 == index) return Integer.valueOf(this.dtParamList.get(6));
			else if(8 == index) return Integer.valueOf(this.dtParamList.get(7));
			else if(9 == index) return Integer.valueOf(this.dtParamList.get(8));
			else if(10 == index) return Integer.valueOf(this.dtParamList.get(9));
			else return null;

		}catch(NumberFormatException e){
			return null;
		}
	}

	/**
	 * スレッド処理
	 */
	public void run() {

		try{
			log.info("--------------------[run]タスクスレッド開始--------------------" );

			//タスク初期処理
			this.initTask();

			//タスク処理
			if(false == this.executeTask()){
				log.info("[run]タスクに割込み（割込みフラグの検知）が発生しました。" );

				//タスク終了ステータスの設定
				this.tkEndStatus = 1;

				//タスク終了
				return;
			}

			//タスク終了ステータスの設定
			this.tkEndStatus = 0;

		}catch(InterruptedException e){
			//executeTask()で発生した割込みを検知
    		log.info("[run]タスクに割込み（InterruptedException例外のキャッチ）が発生しました。" );

    		//タスク終了ステータスの設定
			this.tkEndStatus = 1;

			//タスク終了
			return;

		}catch(Exception e){
			//スレッドで発生した例外はとりあえずすべてキャッチ。
    		log.warn("#####[run]タスクで例外が発生しました#####" );
    		this.exceptionPrint(e);

    		//タスク終了ステータスの設定
			this.tkEndStatus = 2;

			//タスク終了
    		return;

		}finally{
			try{
				//デストロイメソッドのコール
				this.destroyTask();
			}catch(Exception e){
				//スレッドで発生した例外はとりえあずすべてキャッチ
	    		log.warn("#####[run]タスクの終了処理で例外が発生しました。タスクの状態が不正（起動中のまま）になっている可能性がありますので確認してください。#####" );
	    		this.exceptionPrint(e);
			}

    		log.info("--------------------[run]タスクスレッド終了--------------------" );
		}

	}

	/**
	 * タスクの初期処理処理
	 * ※とりあえずトランザクションにはしない
	 * @throws Exception
	 *
	 */
	private void initTask() throws Exception{

		log.info("[initTask]タスクの初期処理を開始します。 ");

		//ダイナミックタスク情報取得
		final DynamicTaskDao dtDao = (DynamicTaskDao) this.getCompornent("DynamicTaskDao");
		DynamicTaskDto dtDto = dtDao.selectById(this.dtaskId);

		//タスクパラメータ情報をメンバ変数に設定
		List<String> tmpList = new ArrayList<String>();
		tmpList.add(dtDto.getDtParam1());
		tmpList.add(dtDto.getDtParam2());
		tmpList.add(dtDto.getDtParam3());
		tmpList.add(dtDto.getDtParam4());
		tmpList.add(dtDto.getDtParam5());
		tmpList.add(dtDto.getDtParam6());
		tmpList.add(dtDto.getDtParam7());
		tmpList.add(dtDto.getDtParam8());
		tmpList.add(dtDto.getDtParam9());
		tmpList.add(dtDto.getDtParam10());
		this.dtParamList = tmpList;

		//タスク制御コードに従い設定
		if(HmConst.TK_CTRCD_TIMER_ONCE.equals(dtDto.getDtControlCd())){		//日時指定起動
			log.info("[initTask]タスクのステータスを「日時指定起動中」に変更します。 ");
			dtDto.setDtStatus(HmConst.TK_STS_TIMER_BOOT);

		}else if(HmConst.TK_CTRCD_NONDELAY.equals(dtDto.getDtControlCd())){		//即時起動
			log.info("[initTask]タスクのステータスを「即時起動中」に変更します。 ");
			dtDto.setDtStatus(HmConst.TK_STS_NONDELAY_BOOT);

		}else{
			log.warn("#####[initTask]不正なタスク制御コードです。(controlCd=" + dtDto.getDtControlCd() + ")#####");
			throw new Exception("[initTask]不正なタスク制御コードです。(controlCd=" + dtDto.getDtControlCd() + ")");
		}

		//システム情報の設定
		dtDto.setSysInfo(dtDto.getRegUser(), dtDto.getRegDate(), HmConst.BATCH_SYSTEM_USERID, dtDto.getTimestamp());

		//ダイナミックタスク情報の更新
		dtDao.update(dtDto);


		log.info("[initTask]タスクの初期処理を終了します。 ");
	}

	/**
	 * タスク処理
	 * 子クラスで実装する
	 * ※スレッドの停止をしたい場合
	 * 　停止したいタイミングでsleep()（wait(),join()）をコール。→InterruptedException発生
	 *
	 */
	public abstract boolean executeTask() throws Exception;

	/**
	 * タスクの終了処理
	 * ※トランザクションにはしない
	 * @throws Exception
	 *
	 */
	private void destroyTask() throws Exception{

		log.info("[destroyTask]タスクの終了処理を開始します。 ");

        //ダイナミックタスク情報取得
		final DynamicTaskDao dtDao = (DynamicTaskDao) this.getCompornent("DynamicTaskDao");
		DynamicTaskDto dtDto = dtDao.selectById(this.dtaskId);

		//変更内容の設定
		if(0 == this.tkEndStatus){
			//終了(正常)の場合
			log.info("[destroyTask]タスクのステータスを「終了(正常)」に変更します。 ");
			dtDto.setDtStatus(HmConst.TK_STS_END);		//ステータス=「終了(正常)」に設定
		}else if(1 == this.tkEndStatus){
			//終了(停止指示)の場合
			log.info("[destroyTask]タスクのステータスを「終了(停止指示)」に変更します。 ");
			dtDto.setDtStatus(HmConst.TK_STS_STOPEND);		//ステータス=「終了(停止指示)」に設定
		}else if(2 == this.tkEndStatus){
			//終了(エラー)の場合
			log.info("[destroyTask]タスクのステータスを「終了(エラー)」に変更します。 ");
			dtDto.setDtStatus(HmConst.TK_STS_ERREND);		//ステータス=「終了(エラー)」に設定
		}else{

		}
		dtDto.setSysInfo(dtDto.getRegUser(), dtDto.getRegDate(), HmConst.BATCH_SYSTEM_USERID, dtDto.getTimestamp());	//システム情報の設定

		//ダイナミックタスク情報の更新
		dtDao.update(dtDto);

		log.info("[destroyTask]タスクの終了処理を終了します。 ");
	}

    /**
     * 例外ログ出力
     */
    protected void exceptionPrint( Exception e ){
        log.error("############################################################");
        log.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
            log.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        log.error("############################################################");
    }

	public Integer getDtaskId() {
		return dtaskId;
	}

	public void setDtaskId(Integer dtaskId) {
		this.dtaskId = dtaskId;
	}

	public void setDiconPath(String diconPath) {
		this.diconPath = diconPath;
	}

	/**
	 * エクスパンド向けカスタマイズ判定を設定
	 * @return
	 */
	public boolean isCustomizeExpand(Integer companyCd) {

		String hmmaCustomizeExpand = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_CUSTOMIZE_EXPAND);
		if (hmmaCustomizeExpand != null && HmConst.PARAM_ON.equals(hmmaCustomizeExpand)) {
			this.customizeExpandFlg = Boolean.TRUE;
		} else {
			this.customizeExpandFlg = Boolean.FALSE;
		}

		return this.customizeExpandFlg;
	}

	/**
	 * PostgreSQLのメジャーバージョンを返す
	 *
	 * @param hmProp
	 * @return
	 */
	public int getPostgreSqlVersion(HmProp hmProp) {
		try {
			String resultString = hmProp.rPropStr(HmConst.DB_VERSION);
			if (resultString == null) {
				return 8;
			} else {
				return Integer.parseInt(resultString);
			}
		} catch (Exception e) {
			return 0;
		}
	}

	/**
	 * データベースのバージョンが9未満(8.x)であるかを判断 [事実上8.xの場合のみtrue]
	 *
	 * @return
	 */
	public boolean isDbVerUnder9() {
		int resultVar = this.getPostgreSqlVersion(new HmProp());
		if (resultVar < 8) {
			log.info("isDbVerUnder9()で異常値発生[" + resultVar + "]");
			return false;
		} else {
			if (resultVar < 9) {
				return true;
			}
		}
		return false;
	}
}
