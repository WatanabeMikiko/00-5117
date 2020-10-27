package jp.co.groony.hm.batch.dynamic.hmma.hmma021;

import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.SalesCompleteEmailAddressDao;
import jp.co.groony.hm.dao.SalesMailDao;
import jp.co.groony.hm.dto.SalesCompleteEmailAddressDto;
import jp.co.groony.hm.dto.SalesMailDto;
import jp.co.groony.util.GrDate;

/**
 * 売上レポートメール送信タスク
 * @author shirokawa
 */
public class Hmma02122DTask extends HmDTask{

	/**
	 * 子クラス用のロガー
	 */
	private static Logger clog = Logger.getLogger(Hmma02122DTask.class);

	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	private HmMailSender hmMailSender;

	/**
	 * 売上レポートメールアドレスDAO
	 */
	private SalesCompleteEmailAddressDao salesCompleteEmailAddressDao;

	/**
	 * 売上レポートメールDAO
	 */
	private SalesMailDao salesMailDao;

	/**
	 * 会社コード（パラメータ）
	 */
	private Integer pCompanyCd;

	/**
	 * メール送信時刻（パラメータ）
	 */
	private Time pMailSendTime;

	/**
	 * 営業日（パラメータ）
	 */
	private Date pOpenDate;

	/**
	 * 売上レポートメールアドレスリスト
	 */
	private List<SalesCompleteEmailAddressDto> salesCompleteEmailAddressDtoList;

	/**
	 * キャンセル有無
	 */
	private boolean cancelFlg;

	/**
	 * 予期しない例外有無
	 */
	private boolean exceptionFlg;

	/**
	 * 数値整形用
	 */
	private final static DecimalFormat df = new DecimalFormat("#,##0");

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 */
	public Hmma02122DTask(String name) {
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
	@Override
	public boolean executeTask() throws Exception {

		clog.info("[executeTask]売上レポートメール送信タスクを開始します。---------------------------------------------");

		try {

			// タスク初期処理
			if( true == this.initProc() ) {

				//集計
				String body = this.bodyProc();

				//メールアドレス毎に送信
				for(SalesCompleteEmailAddressDto salesCompleteEmailAddressDto : this.salesCompleteEmailAddressDtoList) {
					// サーバ情報設定
					this.hmMailSender.setSmtpSvrInfo();

					//利用会社担当者への送信
					List<String> sendToList = new ArrayList<String>();
					//宛先
					sendToList.add(salesCompleteEmailAddressDto.getEmail());

					//送信情報を設定
					this.hmMailSender.setSendMailInfo(
							GrDate.dateToStr(this.pOpenDate, "MM月dd日") + "　" +
							GrDate.timeToStr(this.pMailSendTime, "HH:mm") + "の売上",			//件名
							body,																//内容
							sendToList,															//宛先(TO)
							this.hmCommonLogic.getStrParam(null, null, "webmaster.address"),	//送信者アドレス
							this.hmCommonLogic.getStrParam(null, null, "webmaster.address"),	//送信者名
							null, null, null);

					//送信
					this.hmMailSender.send();
				}

			} else {
				this.cancelFlg = true;
			}

		} catch( Exception e ) {

			this.exceptionPrint( e );
			clog.error("[executeTask]売上レポートメール送信タスク 予期しない例外発生 会社コード:" + this.pCompanyCd + " メール送信時刻:" + this.pMailSendTime + " 営業日:" + this.pOpenDate);
			this.exceptionFlg = true;

		} finally {

			if( this.exceptionFlg ) {
				clog.error("[executeTask]売上レポートメール送信タスクを終了します。（予期しない例外）--------------------------");
			} else if( this.cancelFlg ) {
				clog.warn("[executeTask]売上レポートメール送信タスクを終了します。（キャンセル）-------------------------------");
			} else {
				clog.info("[executeTask]売上レポートメール送信タスクを終了します。（正常）-------------------------------------");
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
		this.pMailSendTime = GrDate.strToTime(this.getDtParamString(2), "HH:mm");
		this.pOpenDate = null;
		try {
			this.pOpenDate = GrDate.strToDate2(this.getDtParamString(3));
		}catch(Exception e) {
		}

		//タスクパラメータチェック
		if(this.pCompanyCd == null || this.pMailSendTime == null || this.pOpenDate == null){
			clog.error("[initProc]売上レポートメール送信タスク タスクパラメータ不正 会社コード:" + this.pCompanyCd + " メール送信時刻:" + this.pMailSendTime + " 営業日:" + this.pOpenDate);
			return false;
		}

		this.salesCompleteEmailAddressDtoList = this.salesCompleteEmailAddressDao.selectByCompanyCdMailSendTime(this.pCompanyCd, this.pMailSendTime);

		if(this.salesCompleteEmailAddressDtoList == null || this.salesCompleteEmailAddressDtoList.size() == 0){
			clog.error("[initProc]売上レポートメール送信タスク 送信メールアドレスが存在しない 会社コード:" + this.pCompanyCd + " メール送信時刻:" + this.pMailSendTime + " 営業日:" + this.pOpenDate);
			return false;
		}

		clog.info("[initProc]売上レポートメール送信タスク 初期処理完了 会社コード:" + this.pCompanyCd + " メール送信時刻:" + this.pMailSendTime + " 営業日:" + this.pOpenDate);

		return true;
	}

	/**
	 * 本文作成
	 * @return
	 */
	public String bodyProc() {

		//全店舗売上 本日合計
		Long todayTotal = 0l;
		//全店舗売上 当月合計
		Long monthTotal = 0l;

		//集計
		List<SalesMailDto> salesMailList = this.salesMailDao.selectSalesMail(this.pCompanyCd, this.pOpenDate);


		//店舗毎処理
		StringBuilder officeSb = new StringBuilder();
		for(SalesMailDto salesMail : salesMailList) {

			officeSb.append("店舗名   :");
			officeSb.append(salesMail.getOfNameDisp());
			officeSb.append(HmConst.NEW_LINE);

			officeSb.append("本日売上 :");
			officeSb.append(this.formatValue(salesMail.getTodaySales(), "円"));
			officeSb.append(HmConst.NEW_LINE);

			officeSb.append("終了人数 :");
			officeSb.append(this.formatValue(salesMail.getEndCnt(), "人"));
			officeSb.append(HmConst.NEW_LINE);

			officeSb.append("来店人数 :");
			officeSb.append(this.formatValue(salesMail.getVisitCnt(), "人"));
			officeSb.append(HmConst.NEW_LINE);

			officeSb.append("予約残数 :");
			officeSb.append(this.formatValue(salesMail.getRsvRemainCnt(), "人"));
			officeSb.append(HmConst.NEW_LINE);

			officeSb.append("月売上   :");
			officeSb.append(this.formatValue(salesMail.getMonthSales(), "円"));
			officeSb.append(HmConst.NEW_LINE);

			officeSb.append("--------------------------");
			officeSb.append(HmConst.NEW_LINE);

			todayTotal += salesMail.getTodaySales();
			monthTotal += salesMail.getMonthSales();
		}

		//全店処理
		StringBuilder retSb = new StringBuilder();
		retSb.append("--------------------------");
		retSb.append(HmConst.NEW_LINE);
		retSb.append("全店舗売上");
		retSb.append(HmConst.NEW_LINE);
		retSb.append("本日合計 :");
		retSb.append(this.formatValue(todayTotal, "円"));
		retSb.append(HmConst.NEW_LINE);
		retSb.append("当月合計 :");
		retSb.append(this.formatValue(monthTotal, "円"));
		retSb.append(HmConst.NEW_LINE);
		retSb.append("==========================");
		retSb.append(HmConst.NEW_LINE);

		retSb.append(officeSb);
		retSb.append(HmConst.NEW_LINE);
		retSb.append(this.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_TEXT_BODY));

		return retSb.toString();
	}


	/**
	 * 数値整形
	 * @param val
	 * @param unitName
	 * @return
	 */
	private String formatValue(Long val,String unitName) {
		int len = 16;
		String str = df.format(val) + unitName;
		try{
			len -= str.getBytes("SJIS").length;
			for(; len > 0 ; len--) {
				str = " " + str;
			}
		}catch(Exception e) {
		}
		return str;
	}

	/**
	 * @param hmMailSender セットする hmMailSender
	 */
	public void setHmMailSender(HmMailSender hmMailSender) {
		this.hmMailSender = hmMailSender;
	}

	/**
	 * @param salesCompleteEmailAddressDao セットする salesCompleteEmailAddressDao
	 */
	public void setSalesCompleteEmailAddressDao(SalesCompleteEmailAddressDao salesCompleteEmailAddressDao) {
		this.salesCompleteEmailAddressDao = salesCompleteEmailAddressDao;
	}

	/**
	 * @param salesMailDao セットする salesMailDao
	 */
	public void setSalesMailDao(SalesMailDao salesMailDao) {
		this.salesMailDao = salesMailDao;
	}

}
