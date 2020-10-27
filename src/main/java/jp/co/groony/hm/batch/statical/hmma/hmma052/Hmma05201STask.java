package jp.co.groony.hm.batch.statical.hmma.hmma052;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dto.ScheduleDto;
import jp.co.groony.util.GrDate;

import org.apache.log4j.Logger;
import org.seasar.framework.container.S2Container;
import org.seasar.framework.container.factory.S2ContainerFactory;


/**
 * スケジュールメール送信バッチ　子スレッド
 *
 * @author shimajiri:2010/05/25
 */
public class Hmma05201STask extends Thread{

	/**
	 * Logger
	 */
	private static Logger clog = Logger.getLogger(Hmma05201STask.class);

	/**
	 * S2コンテナ(非Singleton)
	 */
	private S2Container container;

	/**
	 * スケジュールDto
	 */
	public ScheduleDto scheduleDto;
	/**
	 * メール送信処理クラス
	 */
	public HmMailSender hmMailSender;

	/**
	 * コンストラクタ
	 *
	 */
	public Hmma05201STask( ScheduleDto scheduleDto) {
		this.container = S2ContainerFactory.create( "jp/co/groony/hm/batch/statical/hmma/hmma052/hmma05200.dicon" );

		this.scheduleDto = scheduleDto;

		this.hmMailSender = (HmMailSender)this.container.getComponent("hmMailSender");

	}

	/**
	 * メール受信処理
	 *
	 */
	public void run() {

		try {


			try {
				// メール送信
				this.transitMail();

			} catch( Exception e ) {
				// 例外が発生した場合、ログを出力して処理を継続する
				this.exceptionPrint( e );
			}

			// ##############################################################################

		} catch( Exception e ) {

			this.exceptionPrint(e);

		} finally {

			// コンテナインスタンス破棄
			this.container.destroy();
		}
	}

	/**
	 * メール受信
	 * @author shimajiri
	 * @exception IOException MessagingException
	 */
	public void transitMail() {
		// サーバ情報設定
		this.hmMailSender.setSmtpSvrInfo();
		// 宛先となるアドレスを取得
		List<String> mailAdress = new ArrayList<String>();
		mailAdress.add(this.scheduleDto.getHaUserMail());
		// 会う人
		String meeting = this.scheduleDto.getSchMeetingPerson() != null ? this.scheduleDto.getSchMeetingPerson():this.scheduleDto.getKyaName();
		if(meeting == null){
			meeting = "";
		}
		// 行動区分
		String actionName = this.scheduleDto.getActionName();
		if(actionName == null){
			actionName = "";
		}
		// 本文設定
		String text =
			"内容:" + this.scheduleDto.getSchText() + "\n" +
			"開始日付:" + GrDate.timestampToStr(this.scheduleDto.getSchStartDate(),"yyyy年MM月dd日") + "\n" +
			"終了日付:" + GrDate.timestampToStr(this.scheduleDto.getSchEndDate(),"yyyy年MM月dd日") + "\n" +
			"開始時間:" + this.scheduleDto.getSchStartTime() + "\n" +
			"終了時間:" + this.scheduleDto.getSchEndTime() + "\n" +
			"行動区分:" + actionName + "\n" +
			"顧客名:" + meeting + "\n" +
			"カテゴリー名:" + this.scheduleDto.getCategoryName();

		// 送信情報を設定
		this.hmMailSender.setSendMailInfo(
				"スケジュールアラーム",														// 件名
				text,																		// 内容
				mailAdress, 																// 宛先(TO)
				null,																		// 宛先(CC)
				null,																		// 宛先(BCC)
				hmMailSender.hmCommonLogic.getStrParam(null, null, "webmaster.address"),// 送信者アドレス
				"スケジュール管理者", 														// 送信者名
				null,																		// 添付ファイル
				null,
				false,
				null,
				null
		);
		// 送信
		this.hmMailSender.send();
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