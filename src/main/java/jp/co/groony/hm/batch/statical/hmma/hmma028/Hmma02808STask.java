package jp.co.groony.hm.batch.statical.hmma.hmma028;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.Arrays;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.HpbWatchdogDao;
import jp.co.groony.hm.dto.HpbWatchdogDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * Batch for sending mail
 *
 * @author Sumukha
 *
 */
public abstract class Hmma02808STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmma02808STask.class);

	/**
	 * メール送信クラス
	 */
	public HmMailSender hmMailSender;

	/**
	 * HpbWatchdog DAO
	 */
	public HpbWatchdogDao hpbWatchdogDao;

	/**
	 * HpbWatchdogDtoList Items
	 */
	List<HpbWatchdogDto> hpbWatchdogDtoListItems;

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;
	
	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	private static HmProp hmProp = new HmProp();

	/**
	 * Execute the batch
	 * 
	 */
	public void executeTask() throws Exception {

		clog.info("[executeTask]タスクのメイン処理を開始します。START■■■■■ ");

		boolean wBootFlg = false;

		String dir = hmProp.rPropStr("stask.wbootfile.path");
		// String wbootFilePath =
		// "/var/www/default/hm-batch/hm-hmtl/stask/Hmma02808STaskWBoot.ctl";
		String wbootFilePath = dir + "Hmma02808STaskWBoot.ctl";

		// サポートデスクにアラートメールを送信バッチの２重起動制御ファイルの確認
		if (true == GrFile.isExistFile(wbootFilePath)) {
			clog.error("サポートデスクにアラートメールを送信バッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了");
			wBootFlg = true;
			clog.info("■■■■■サポートデスクにアラートメールを送信バッチEND■■■■■");
			return; // プロセス終了
		} else {
			// ２重起動制御ファイルの生成
			Writer fw = new OutputStreamWriter(new FileOutputStream(wbootFilePath), "UTF-8");
			fw.write(GrDate.getSysDateTimeStr("yyyy/MM/dd HH:mm"));
			fw.close();
			clog.info("２重起動制御ファイル[" + wbootFilePath + "]を生成しました。");
		}
		try {

			hpbWatchdogDtoListItems = null;

			// Fetching data from hpbWatchdog table
			this.hpbWatchdogDtoListItems = this.hpbWatchdogDao.selectHpbWatchdogData();
			for (HpbWatchdogDto hpbWatchdogDto : hpbWatchdogDtoListItems) {

				hpbWatchdogDto.setMailSendStatus(HmConst.HPB_WATCHDOG_MAIL_SEND_STATUS_SENDING);
				hpbWatchdogDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
				hpbWatchdogDao.update(hpbWatchdogDto);
				// sending mail
				sendSyncRemainderMail(hpbWatchdogDto);
				// updating after mail sent
				hpbWatchdogDto.setMailSendStatus(HmConst.HPB_WATCHDOG_MAIL_SEND_STATUS_SENT);
				hpbWatchdogDto.setMailSentDate(GrDate.getSysTimestamp());
				hpbWatchdogDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
				hpbWatchdogDao.update(hpbWatchdogDto);
			}
		} catch (Exception e) {
			this.exceptionPrint(e);
		} finally {

			// ２重起動制御ファイルの削除
			if (false == wBootFlg) {
				try {
					GrFile.del(wbootFilePath);
					clog.info("２重起動制御ファイルを削除しました。");
				} catch (IOException e) {
					exceptionPrint(e);
				}
			}
		}
		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
	}

	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint(Exception e) {
		clog.error("############################################################");
		clog.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i = 0, n = elements.length; i < n; i++) {
			clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> "
					+ elements[i].getMethodName() + "()");
		}
		clog.error("############################################################");
	}

	public void sendSyncRemainderMail(HpbWatchdogDto hpbWatchdogDto) {
		// サーバ情報設定
		this.hmMailSender.setSmtpSvrInfo();

		// 件名
		String subject = this.hmCommonLogic.getStrParam(null, null, "hmma02808STask.mail.subject");

		subject = subject.replace("[companyName]", hpbWatchdogDto.getCoSyaMei());
		subject = subject.replace("[officeName]", hpbWatchdogDto.getOfName());

		// 本文
		String body = this.hmCommonLogic.getStrParam(null, null, "hmma02808STask.mail.body");

		body = body.replace("[lastConnection]", hpbWatchdogDto.getLastPingDate().toString());
		body = body.replace("[companyCode]", hpbWatchdogDto.getCompanyCd().toString());
		body = body.replace("[companyName]", hpbWatchdogDto.getCoSyaMei());
		body = body.replace("[officeCode]", hpbWatchdogDto.getOfficeCd().toString());
		body = body.replace("[officeName]", hpbWatchdogDto.getOfName());

		if (hpbWatchdogDto.getMailSendStatus() == HmConst.HPB_WATCHDOG_MAIL_SEND_STATUS_SENDING) {
			// 送信先
			List<String> sendToList = Arrays
					.asList(this.hmCommonLogic.getStrParam(null, null, "hmma02808STask.mail.to.address").split(","));
			this.hmMailSender.setSendMailInfo(subject, // 件名
					body, // 内容 // 内容
					sendToList, // 宛先
					this.hmCommonLogic.getStrParam(null, null, "webmaster.address"), // 送信者アドレス
					this.hmCommonLogic.getStrParam(null, null, "webmaster.address"), // 送信者名
					null, // 添付ファイル
					null, null);
			// 送信
			this.hmMailSender.send();
		}
	}
}
