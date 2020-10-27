package jp.co.groony.hm.batch.dynamic.hmms.hmms080;

import java.io.IOException;

import javax.transaction.UserTransaction;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.PosSyncDownManagementDao;
import jp.co.groony.hm.dto.PosSyncDownManagementDto;
import jp.co.groony.hm.logic.PosSyncDownLogic;
import jp.co.groony.util.GrStr;


/**
 * POS同期（下り）一時テーブル作成タスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author shirokawa
*/
public class Hmms08090DTask extends HmDTask{

	/**
	 * 子クラス用のロガー
	 */
	private static Logger clog = Logger.getLogger(Hmms08090DTask.class);

	/**
	 * 会社コード（パラメータ）
	 */
	private Integer pCompanyCd;

	/**
	 * オフィスコード（パラメータ）
	 */
	private Integer pOfficeCd;

	/**
	 * 端末ID（パラメータ）
	 */
	private String pTermId;

	/**
	 * POS同期（下り）制御データ
	 */
	private PosSyncDownManagementDto psdm;

	/**
	 * POS同期（下り）制御テーブルDAO
	 */
	private PosSyncDownManagementDao posSyncDownManagementDao;

	/**
	 * 同期処理（下り）ロジック
	 */
	private PosSyncDownLogic posSyncDownLogic;

	/**
	 * ユーザートランザクション
	 */
	private UserTransaction userTransaction;

	/**
	 * キャンセル有無
	 */
	private boolean cancelFlg;

	/**
	 * 予期しない例外有無
	 */
	private boolean exceptionFlg;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 */
	public Hmms08090DTask(String name) {

		// スレッド名称を設定
		super(name);
	}

	/**
	 * タスクメイン処理
	 * @return
	 * 　本タスクではtrue（正常終了）のみ
	 * @throws
	 * 　本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 *
	 */
	public boolean executeTask() throws Exception{

		clog.info("[executeTask]POS同期（下り）一時テーブル作成タスクを開始します。---------------------------------------------");

		try {

			// タスク初期処理
			if( true == this.initProc() ) {

				//一時テーブルを作成する
				this.psdm = this.posSyncDownLogic.createTempTable(psdm, this.userTransaction);

				//一時テーブル準備完了フラグにtrueを設定
				this.psdm.setTempTableReadyFlag(true);

				//POS同期（下り）制御のデータを更新する
				this.psdm.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
				this.posSyncDownManagementDao.update(psdm);

			} else {
				this.cancelFlg = true;
			}

		} catch( Exception e ) {

			this.exceptionPrint( e );
			clog.error("[executeTask]POS同期（下り）一時テーブル作成タスク 予期しない例外発生 会社コード:" + this.pCompanyCd + " オフィスコード:" + this.pOfficeCd + " 端末ID:" + this.pTermId);
			this.exceptionFlg = true;

		} finally {

			if( this.exceptionFlg ) {
				clog.error("[executeTask]POS同期（下り）一時テーブル作成タスクを終了します。（予期しない例外）--------------------------");
			} else if( this.cancelFlg ) {
				clog.warn("[executeTask]POS同期（下り）一時テーブル作成タスクを終了します。（キャンセル）-------------------------------");
			} else {
				clog.info("[executeTask]POS同期（下り）一時テーブル作成タスクを終了します。（正常）-------------------------------------");
			}

		}

		return true;
	}

	/**
	 * タスク初期処理
	 * ※トランザクション
	 * @return
	 * 		true : 正常
	 * 		false : タスクキャンセル（のため）
	 * @throws IOException
	 */
	public boolean initProc() throws IOException{

		// タスクパラメータを設定
		this.pCompanyCd = this.getDtParamInteger(1);
		this.pOfficeCd = this.getDtParamInteger(2);
		this.pTermId = this.getDtParamString(3);

		//タスクパラメータチェック
		if(this.pCompanyCd == null || this.pOfficeCd == null || GrStr.isBlank(this.pTermId)){
			clog.error("[initProc]POS同期（下り）一時テーブル作成タスク タスクパラメータ不正 会社コード:" + this.pCompanyCd + " オフィスコード:" + this.pOfficeCd + " 端末ID:" + this.pTermId);
			return false;
		}

		//POS同期（下り）制御のデータを取得する
		this.psdm = this.posSyncDownManagementDao.selectById(this.pCompanyCd, this.pOfficeCd, this.pTermId);
		//POS同期（下り）制御のデータが無い場合
		if(this.psdm == null){
			clog.error("[initProc]POS同期（下り）一時テーブル作成タスク 制御のデータが存在しない 会社コード:" + this.pCompanyCd + " オフィスコード:" + this.pOfficeCd + " 端末ID:" + this.pTermId);
			return false;
		}
		//終了している場合
		if(this.psdm.isSyncEndFlg()){
			clog.error("[initProc]POS同期（下り）一時テーブル作成タスク 同期が終了している 会社コード:" + this.pCompanyCd + " オフィスコード:" + this.pOfficeCd + " 端末ID:" + this.pTermId  + " テーブル名:" + this.psdm.getTableName());
			return false;
		}

		clog.info("[initProc]POS同期（下り）一時テーブル作成タスク 初期処理完了 会社コード:" + this.pCompanyCd + " オフィスコード:" + this.pOfficeCd + " 端末ID:" + this.pTermId + " テーブル名:" + this.psdm.getTableName() + " 件数:" + this.psdm.getSyncDataCount());

		return true;
	}


	/**
	 * @return posSyncDownManagementDao
	 */
	public PosSyncDownManagementDao getPosSyncDownManagementDao() {
		return posSyncDownManagementDao;
	}

	/**
	 * @param posSyncDownManagementDao セットする posSyncDownManagementDao
	 */
	public void setPosSyncDownManagementDao(
			PosSyncDownManagementDao posSyncDownManagementDao) {
		this.posSyncDownManagementDao = posSyncDownManagementDao;
	}

	/**
	 * @return posSyncDownLogic
	 */
	public PosSyncDownLogic getPosSyncDownLogic() {
		return posSyncDownLogic;
	}

	/**
	 * @param posSyncDownLogic セットする posSyncDownLogic
	 */
	public void setPosSyncDownLogic(PosSyncDownLogic posSyncDownLogic) {
		this.posSyncDownLogic = posSyncDownLogic;
	}

	/**
	 * @return userTransaction
	 */
	public UserTransaction getUserTransaction() {
		return userTransaction;
	}

	/**
	 * @param userTransaction セットする userTransaction
	 */
	public void setUserTransaction(UserTransaction userTransaction) {
		this.userTransaction = userTransaction;
	}

}