package jp.co.groony.hm.batch.dynamic.hmma.hmma022;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.AfterFollowMailDao;
import jp.co.groony.hm.dao.AfterFollowMailSendDao;
import jp.co.groony.hm.dto.AfterFollowMailDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;

import org.apache.log4j.Logger;


/**
 * アフターフォローメール送信タスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author kakuta
*/
public class Hmma02252DTask extends HmDTask{

	//子クラス用のロガー
	private static Logger clog = Logger.getLogger(Hmma02252DTask.class);

	//アフターフォローメール番号（パラメータ）
	private Integer pAfmNo;

	//キャンセル有無
	private boolean cancelFlg;

	//会社コード（パラメータ）
	private Integer pCompanyCd;

	//アフターフォローメールDTO
	private AfterFollowMailDto afmDto;

	//送信エラー有無
	private boolean sendErrFlg;

	//予期しない例外有無
	private boolean exceptionFlg;

	//トータル正常送信済み件数
	private int totalSendEndCnt = 0;

	//トータル送信エラー件数
	private int totalSendErrCnt = 0;

	// アクティブスレッド数
	private int threadCnt = 0;

	/**
	 * アフターフォローメールDAO(S2コンポーネント)
	 */
	private AfterFollowMailDao afterFollowMailDao;

	/**
	 * アフターフォローメール送信リストDAO(S2コンポーネント)
	 */
	private AfterFollowMailSendDao afterFollowMailSendDao;

	/**
	 * プロパティファイルクラス
	 */
	public transient HmProp hmProp;

	/**
	 * Hmサブシステム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 * @param companyCd　：　会社コード
	 */
	public Hmma02252DTask(String name) {

		//スレッド名称を設定
		super(name);
	}

	/**
	 * メール一件ごとの送信エラー時に子スレッドから実行される
	 */
	public synchronized void setSendErrFlg(String domainName) {
		clog.debug("◆" + this.dtaskId + "◆[setSendErrFlg]【子スレッド：" + domainName + 	"】からの通知【送信エラー】");
		this.sendErrFlg = true;
	}

	/**
	 * メール一件ごとの例外発生時に子スレッドから実行される
	 */
	public synchronized void setExceptionFlg(String domainName) {
		clog.debug("◆" + this.dtaskId + "◆[setExceptionFlg]【子スレッド：" + domainName + 	"】からの通知【例外発生】");
		this.exceptionFlg = true;
	}

	/**
	 * メール一件送信ごとに子スレッドから実行される
	 */
	public synchronized void addTotalSendEndCnt(String domainName) {
		clog.debug("◆" + this.dtaskId + "◆[addTotalSendEndCnt]【子スレッド：" + domainName + 	"】からの通知【送信完了。送信数のカウントアップ】");
		this.totalSendEndCnt++;
	}

	/**
	 * メール一件送信ごとに子スレッドから実行される
	 */
	public synchronized void addTotalSendErrCnt(String domainName) {
		clog.debug("◆" + this.dtaskId + "◆[addTotalSendErrCnt]【子スレッド：" + domainName + 	"】からの通知【送信エラー。送信エラー数のカウントアップ】");
		this.totalSendErrCnt++;
	}

	/**
	 * 子スレッドの生成時に実行される
	 *
	 */
	public synchronized void addSync(String domainName) {
		clog.debug("◆" + this.dtaskId + "◆[addSync]【子スレッド：" + domainName + 	"】からの通知【処理開始】");
		// 同期オブジェクトの追加
		this.threadCnt++;
	}

	/**
	 * 子スレッドの処理終了時に実行される
	 *
	 */
	public synchronized void delSync(String domainName) {
		clog.debug("◆" + this.dtaskId + "◆[delSync]【子スレッド：" + domainName + 	"】からの通知【処理終了】");
		// 同期オブジェクトの削除
		this.threadCnt--;
		try {
		  notify();
		} catch (Exception e) {
		  clog.error("####################◆" + this.dtaskId + "◆ delSync()  ######################");
		  this.exceptionPrint(e);
		}
	}

	/**
	 * 子スレッドの終了まで待機する
	 *
	 */
	public synchronized void waitSync() {

		clog.debug("◆" + this.dtaskId + "◆[waitSync]全子スレッドの終了まで待機。");
		// 同期オブジェクトの待ち合わせ（子がすべて終了するまで待つ）
		while (this.threadCnt > 0) {
		  try {
			wait();
		  } catch (Exception e) {
			  clog.error("####################◆" + this.dtaskId + "◆ waitSync()  ######################");
			  this.exceptionPrint(e);
		  }
		}
	}

	/**
	 * メルマガ配信タスク処理
	 * @return
	 * 　本タスクではtrue（正常終了）のみ
	 * @throws
	 * 　本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 *
	 */
	public boolean executeTask() throws Exception{

		clog.info("◆" + this.dtaskId + "◆[executeTask]アフターフォローメール送信タスクを開始します。---------------------------------------------");

		//初期化
		this.cancelFlg = false;
		this.sendErrFlg = false;
		this.exceptionFlg = false;

		//カウンタ
		this.totalSendEndCnt = 0;	//トータル正常送信済み件数
		this.totalSendErrCnt = 0;	//トータル送信エラー件数

		//子スレッド
		Thread hmma02253DTask;

		try{
			if(this.initProc()){	//タスク初期処理

				//////////////////////////////////////////////////////////////
				// 送信ループ（待ちドメイン以外の顧客が対象）
				//////////////////////////////////////////////////////////////

				clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行開始（待ちドメイン以外の顧客が対象）");
				hmma02253DTask = new Thread(new Hmma02253DTask(this.dtaskId, "", this.pAfmNo, this.afmDto, 
						this, this.diconPath, this.pCompanyCd));
				hmma02253DTask.start();
				clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行終了（待ちドメイン以外の顧客が対象）");

				// 子スレッドの終了を待つ
				this.waitSync();

			   	//待ちドメイン取得
				List<FormListDto> carrDomainList = hmCommonLogic.getFormList(null, HmConst.HCD_MAIL_WAIT_SEC);
				//////////////////////////////////////////////////////////////
				// 待ちドメインループ
				//　同じドメインに対してメールを連続して送らないようにするため
				//////////////////////////////////////////////////////////////
				for(FormListDto carrDomainDto : (List<FormListDto>) carrDomainList){
					//Container.getComponentでやると例外が発生する場合があるのでNewした
					clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行開始（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
					hmma02253DTask = 
						new Thread(new Hmma02253DTask(this.dtaskId, carrDomainDto.getValue(), this.pAfmNo, this.afmDto, 
								this, this.diconPath, this.pCompanyCd));
					hmma02253DTask.start();
					clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行終了（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
				}

				// 子スレッドの終了を待つ
				this.waitSync();

				carrDomainList = null;

			}else{
				this.cancelFlg = true;
			}

		}catch(Exception e){
			this.exceptionPrint(e);
			clog.error("◆" + this.dtaskId + "◆[executeTask]予期しない例外発生【親スレッド】[配信メルマガ番号=" + this.pAfmNo + "]");
			this.exceptionFlg = true;

		}finally{
			try{
				//タスク終了処理
				this.endProc();
			}catch(Exception e){
				this.exceptionPrint(e);
				clog.error("◆" + this.dtaskId + "◆[executeTask]タスク終了処理で例外発生[配信メルマガ番号=" + this.pAfmNo + "]");
				this.exceptionFlg = true;
			}

			if(this.exceptionFlg){
				clog.error("◆" + this.dtaskId + "◆[executeTask]アフターフォローメール送信タスクを終了します。（予期しない例外）--------------------------");
			}else if(this.cancelFlg){
				clog.warn("◆" + this.dtaskId + "◆[executeTask]アフターフォローメール送信タスクを終了します。（キャンセル）-------------------------------");
			}else if(this.sendErrFlg){
				clog.warn("◆" + this.dtaskId + "◆[executeTask]アフターフォローメール送信タスクを終了します。（送信エラーあり）---------------------------");
			}else{
				clog.info("◆" + this.dtaskId + "◆[executeTask]アフターフォローメール送信タスクを終了します。（正常）-------------------------------------");
			}
			hmma02253DTask = null;
		}

		return true;
	}



	/**
	 * タスク初期処理
	 * ※トランザクション
	 * @return
	 * 		true : 正常
	 * 		false : タスクキャンセル（送信データなしまたは配信ステータス論理エラーのため）
	 */
	public boolean initProc(){

		//タスクパラメータの配信メルマガコードを設定
		this.pAfmNo = this.getDtParamInteger(1);
		//タスクパラメータの会社コードを設定
		this.pCompanyCd = this.getDtParamInteger(2);

		//アフターフォローメール情報の取得
		this.afmDto = this.afterFollowMailDao.selectByCompanyCdAfmNo(this.pCompanyCd, this.pAfmNo);

		//アフターフォローメール情報のチェック
		if(null == this.afmDto){
			clog.warn("◆" + this.dtaskId + "◆[initProc]配信メルマガ情報なし");
			return false;
		}

		//送信ステータスの更新
		if(HmConst.AFM_SEND_STATUS_EXPECTED.equals(this.afmDto.getSendStatus())){
			//[送信予定]　→　[送信中]に更新
			this.afterFollowMailDao.updateSendStatus(this.pCompanyCd, this.pAfmNo, HmConst.AFM_SEND_STATUS_IN);
		}else{
			//[送信予定]or[送信済み（エラーあり）]でなければタスク終了（データ論理エラー）
			clog.error("◆" + this.dtaskId + "◆[initProc]送信ステータス不正[" + this.afmDto.getSendStatus() + "]");
			return false;
		}

		this.afmDto.setSendDatetime(GrDate.getSysTimestamp());
		this.afterFollowMailDao.updateSendDatetime(this.pCompanyCd, this.pAfmNo, afmDto.getSendDatetime());

		//エラー再送信時は送信エラー件数を初期化
		if(HmConst.AFM_SEND_STATUS_ERREND.equals(this.afmDto.getSendStatus())){
			this.afterFollowMailDao.updateSendErrcnt(this.pCompanyCd, this.pAfmNo, 0);
		}

		//アフターフォローメール送信処理フラグをfalseに設定
		this.afterFollowMailSendDao.updateSendProc(this.pAfmNo, null, this.pCompanyCd, false);

		this.afterFollowMailSendDao.updateMailAddress(this.pCompanyCd, this.pAfmNo, HmConst.BATCH_SYSTEM_USERID);

		//システム共通プロパティファイルのインスタンス生成
		this.hmProp = new HmProp();

		clog.info("◆" + this.dtaskId + "◆[initProc]アフターフォローメール送信タスク初期処理完了[アフターフォローメール番号=" + this.pAfmNo + "]" );

		return true;
	}

	/**
	 * アフターフォローメールの送信予定件数の登録
	 * ※トランザクション
	 */
	public void registSendMailControl() throws IOException {

		if(HmConst.AFM_SEND_STATUS_ERREND.equals(this.afmDto.getSendStatus())){
			//配信ステータス(タスク開始時)が[配信済み（エラーあり）]ならば、登録済みなので何もしない。
			clog.info("◆" + this.dtaskId + "◆[registSendMailControl]配信ステータス=配信済み（エラーあり）なので配信メルマガ送信管理TBLの登録は行いません。");
			return;
		}

		//配信メルマガ送信管理TBLに登録
		int smgKokyakuCnt = this.afterFollowMailSendDao.selSendTargetCount(this.afmDto.getCompanyCd(), this.pAfmNo);

		//送信予定件数の設定
		this.afterFollowMailDao.updateSendAllcnt(this.pCompanyCd, this.pAfmNo, smgKokyakuCnt);

		clog.info("◆" + this.dtaskId + "◆[registSendMailControl]配信メルマガ送信管理TBLの登録完了[" + smgKokyakuCnt + "件登録]");

		return;
	}

	/**
	 * 配信メルマガTBLの送信済み件数、送信エラー件数の更新
	 * ※トランザクション
	 */
	public void updSmgSendCntSendErrCnt(int sendEndCnt, int sendErrCnt){

		//現在値を取得
		AfterFollowMailDto afmDto = this.afterFollowMailDao.selectByCompanyCdAfmNo(this.pCompanyCd, this.pAfmNo);

		//現在値に加算して更新
		int uSendCnt = afmDto.getSendCnt().intValue() + sendEndCnt;
		int uSendErrCnt = afmDto.getSendErrcnt().intValue() + sendErrCnt;
		this.afterFollowMailDao.updateSendCnt(this.pCompanyCd, this.pAfmNo, uSendCnt);
		this.afterFollowMailDao.updateSendErrcnt(this.pCompanyCd, this.pAfmNo, uSendErrCnt);

		afmDto = null;

		return;
	}

	/**
	 * タスク終了処理
	 * ※トランザクション
	 */
	public void endProc(){

		if(null == this.afmDto){
			//配信メルマガ情報またはメルマガ情報が無効の場合はなにもしない。
			clog.warn("◆" + this.dtaskId + "◆[endProc]配信メルマガ情報なし");
			return;
		}

		// アフターフォローメールの送信済み件数、送信エラー件数の更新
		this.updSmgSendCntSendErrCnt(this.totalSendEndCnt, this.totalSendErrCnt);

		//送信ステータスを更新
		if(this.exceptionFlg || this.sendErrFlg){
			//[送信済み（エラーあり）]に更新
			this.afterFollowMailDao.updateSendStatus(this.pCompanyCd, this.pAfmNo, HmConst.AFM_SEND_STATUS_ERREND);
		}else if(this.cancelFlg){
			//[送信キャンセル]に更新
			this.afterFollowMailDao.updateSendStatus(this.pCompanyCd, this.pAfmNo, HmConst.AFM_SEND_STATUS_CANCEL);
		}else{
			//[送信済み]に更新
			this.afterFollowMailDao.updateSendStatus(this.pCompanyCd, this.pAfmNo, HmConst.AFM_SEND_STATUS_END);
		}
		clog.info("◆" + this.dtaskId + "◆[endProc]メルマガ配信タスク終了処理完了[アフターフォローメール番号:" + this.pAfmNo + "]" );

		this.hmProp = null;

		return;
	}

	public void setAfterFollowMailDao(AfterFollowMailDao afterFollowMailDao) {
		this.afterFollowMailDao = afterFollowMailDao;
	}


	public void setAfterFollowMailSendDao(AfterFollowMailSendDao afterFollowMailSendDao) {
		this.afterFollowMailSendDao = afterFollowMailSendDao;
	}
}