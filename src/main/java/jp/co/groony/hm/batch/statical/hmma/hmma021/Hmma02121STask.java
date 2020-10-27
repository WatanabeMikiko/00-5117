package jp.co.groony.hm.batch.statical.hmma.hmma021;

import java.io.IOException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.SalesCompleteEmailAddressDao;
import jp.co.groony.hm.dto.SalesCompleteEmailAddressDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;

/**
 * 売上レポートメール登録タスク
 * @author shirokawa
 */
public abstract class Hmma02121STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmma02121STask.class);

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	private HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * 売上レポートメールアドレスDAO
	 */
	private SalesCompleteEmailAddressDao salesCompleteEmailAddressDao;

	/**
	 * バッチ処理の実行
	 * @throws IOException
	 */
	public void executeTask() throws IOException {

		clog.info("[executeTask]売上レポートメール登録タスクのメイン処理を開始します。 ");

		//初期化
		boolean exceptionFlg = false;

		try {
			//売上レポートメール登録タスク 送信タスク登録処理
			this.dtaskRegist();

		} catch (Exception e) {
			this.exceptionPrint(e);
		} finally {

			if( exceptionFlg ) {
				clog.error("[executeTask]売上レポートメール登録タスクを終了します。(予期しない例外)");
			} else {
				clog.info("[executeTask]売上レポートメール登録タスクを終了します。(停止指示により正常終了)");
			}
		}

		clog.info("[executeTask]売上レポートメール登録タスクのメイン処理を終了します。 ");
	}

	/**
	 * 売上レポートメール登録タスク 送信タスク登録処理
	 */
	public void dtaskRegist() throws Exception {

		Calendar nowCal = Calendar.getInstance();
		nowCal.add(Calendar.MINUTE, 5);
		nowCal.set(Calendar.SECOND, 0);
		nowCal.set(Calendar.MILLISECOND, 0);

		//会社コード毎にメール送信時刻を取得する
		List<SalesCompleteEmailAddressDto> salesCompleteEmailAddressDtoList = this.salesCompleteEmailAddressDao.selectCompanyCdMailSendTime();

		//ダイナミックタスク登録
		for(SalesCompleteEmailAddressDto salesCompleteEmailAddressDto : salesCompleteEmailAddressDtoList) {
			Integer companyCd = salesCompleteEmailAddressDto.getCompanyCd();
			Time mailSendTime = salesCompleteEmailAddressDto.getMailSendTime();
			try {
				Calendar sendCal = Calendar.getInstance();
				sendCal.set(Calendar.HOUR_OF_DAY, Integer.parseInt(GrDate.timeToStr(salesCompleteEmailAddressDto.getMailSendTime(), "HH")));
				sendCal.set(Calendar.MINUTE, Integer.parseInt(GrDate.timeToStr(salesCompleteEmailAddressDto.getMailSendTime(), "mm")));
				if(sendCal.compareTo(nowCal) < 0) {
					sendCal.add(Calendar.DATE, 1);
				}
				//POS同期（下り）一時テーブル作成タスクのパラメータ作成
				List<String> dtParamList = new ArrayList<String>();
				//会社コード
				dtParamList.add(companyCd.toString());
				//メール送信時刻
				dtParamList.add(GrDate.timeToStr(salesCompleteEmailAddressDto.getMailSendTime(), "HH:mm"));
				//営業日
				dtParamList.add(GrDate.timestampToStr(GrDate.calendarToTimestamp(sendCal), "yyyy/MM/dd"));
				//ダイナミックタスク登録日時
				String dtSpecifiedTime = GrDate.timestampToStr(GrDate.calendarToTimestamp(sendCal), "yyyy/MM/dd HH:mm");
				//日時指定起動売上レポートメール登録タスク 送信タスク登録処理
				Integer dtaskId = this.hmDynamicTaskLogic.registTimerBootDTask("hmma02122", companyCd, dtSpecifiedTime, "売上レポートメール", dtParamList, HmConst.BATCH_SYSTEM_USERID);
				clog.info("売上レポートメール登録タスク 送信タスク登録処理完了 dtaskId:" + dtaskId + " dtSpecifiedTime:" + dtSpecifiedTime + " companyCd:" + companyCd + " mailSendTime:" + mailSendTime);
			}catch(Exception e) {
				clog.error("売上レポートメール登録タスク 送信タスク登録処理でException発生 companyCd:" + companyCd + " mailSendTime:" + mailSendTime);
				this.exceptionPrint(e);
			}

		}

	}

	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint(Exception e) {
		clog.error("############################################################");
		clog.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i = 0, n = elements.length; i < n; i++) {
			clog.error(elements[i].getFileName() + ":"
					+ elements[i].getLineNumber() + " ==> "
					+ elements[i].getMethodName() + "()");
		}
		clog.error("############################################################");
	}

	/**
	 * @param hmDynamicTaskLogic セットする hmDynamicTaskLogic
	 */
	public void setHmDynamicTaskLogic(HmDynamicTaskLogic hmDynamicTaskLogic) {
		this.hmDynamicTaskLogic = hmDynamicTaskLogic;
	}

	/**
	 * @param salesCompleteEmailAddressDao セットする salesCompleteEmailAddressDao
	 */
	public void setSalesCompleteEmailAddressDao(SalesCompleteEmailAddressDao salesCompleteEmailAddressDao) {
		this.salesCompleteEmailAddressDao = salesCompleteEmailAddressDao;
	}

}
