package jp.co.groony.hm.batch.dynamic.hmma.hmma060;

import java.io.IOException;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.logic.HaUserAttendanceAgrregateLogic;

/**
 * 勤怠管理集計タスク
 *
 * @author kakuta
 *
 */
public class Hmma06004DTask extends HmDTask {

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma06004DTask.class);

    //キャンセル有無
	private boolean cancelFlg;

	//予期しない例外有無
	private boolean exceptionFlg;

	/**
	 * 会社コード（パラメータ）
	 */
	private String pCompanyCd;

	/**
	 * 開始日（パラメータ）
	 */
    private String pFromDate;

    /**
     * 終了日（パラメータ）
     */
    private String pToDate;

	/**
	 * 販促ユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * haUserAttendanceAgrregateLogic
	 */
	public HaUserAttendanceAgrregateLogic haUserAttendanceAgrregateLogic;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 */
	public Hmma06004DTask(String name) {
		//スレッド名称を設定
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
	@Override
	public boolean executeTask() throws Exception {

		clog.info("[executeTask]勤怠管理集計タスクを開始します。---------------------------------------------");

		try{
			if(initProc()){	//タスク初期処理
				//会社コード
				Integer companyCd = Integer.parseInt(this.pCompanyCd);
				//ユーザID
				 String haUserId  = null;
				//みなし残業フラグ
				boolean deemedOvertimeFlag = HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(
						companyCd, null, HmConst.HMMA_DEEMED_OVERTIME));
				List<HansokuUserDto> userList = hansokuUserDao.selectUser(companyCd);
				for (HansokuUserDto user : userList) {
					haUserId = user.getHaUserId();
					//集計月作成
					haUserAttendanceAgrregateLogic.processAttendance(this.pCompanyCd,  haUserId,
							this.pFromDate.toString(),  this.pToDate.toString(), deemedOvertimeFlag);
				}
			} else {
				cancelFlg = true;
			}
		} catch(Exception e) {
				exceptionPrint(e);
				clog.error("[executeTask]予期しない例外発生[会社CD=" + this.pCompanyCd + ",開始日=" + this.pFromDate + "終了日=" + this.pToDate + "]");
				exceptionFlg = true;

		} finally {
				try{
					//タスク終了処理
					endProc();
				}catch(Exception e){
					exceptionPrint(e);
					clog.error("[executeTask]タスク終了処理で例外発生[会社CD=" + this.pCompanyCd + ",開始日=" + this.pFromDate + "終了日=" + this.pToDate + "]");
					exceptionFlg = true;
				}

				if(exceptionFlg){
					clog.error("[executeTask]勤怠管理集計タスクを終了します。（予期しない例外）--------------------------");
				}else if(cancelFlg){
					clog.warn("[executeTask]勤怠管理集計タスクを終了します。（キャンセル）-------------------------------");
				}else{
					clog.info("[executeTask]勤怠管理集計タスクを終了します。（正常）-------------------------------------");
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
	private boolean initProc() {

		// タスクパラメータ１の会社コードを設定
		this.pCompanyCd = getDtParamString(1);

		// タスクパラメータ２の出力対象を設定
		this.pFromDate = getDtParamString(2);

		// タスクパラメータ3の店舗コードを設定
		this.pToDate = getDtParamString(3);

		clog.info("[initProc]勤怠管理集計タスク初期処理完了[会社CD=" + this.pCompanyCd + ",開始日=" + this.pFromDate + "終了日=" + this.pToDate + "]" );

		return true;
	}

	/**
	 * タスク終了処理
	 * ※トランザクション
	 */
	private void endProc() {

		clog.info("[endProc]勤怠管理集計タスク終了処理完了[会社CD:" + pCompanyCd + "]" );

		return;
	}

}
