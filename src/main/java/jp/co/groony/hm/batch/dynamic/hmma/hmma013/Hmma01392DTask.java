package jp.co.groony.hm.batch.dynamic.hmma.hmma013;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.SendEnqControlDao;
import jp.co.groony.hm.dao.SendEnqControlExpDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.SendEnqControlExpDto;
import jp.co.groony.hm.dto.SendEnqueteDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.framework.container.S2Container;
import org.seasar.framework.container.factory.S2ContainerFactory;



/**
 * アンケート配信タスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author hamada
*/
public class Hmma01392DTask extends Thread{

	/**
	 * S2コンテナ(Singleton) ※DI可能なため実はいらなかった
	 */
	private S2Container container;

	/**
	 * diconパス　※ダイナミックタスクコントローラから設定される
	 */
	private String diconPath;

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma01392DTask.class);

    //アンケートコード（パラメータ）
    private Integer pEnqNo;

    //会社コード（パラメータ）
    private Integer pCompanyCd;

    //配信アンケート情報（タスク開始時の情報）
    private SendEnqueteDto senqDto;

    //配信対象ドメイン名
    private String domainName;

	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	private HmMailSender hmMailSender;

	//配信アンケート送信管理TBLより送信対象(送信ステータスが送信済み以外)を取得
	private List<SendEnqControlExpDto> secEDtoList;

	//カウンタ
	private int wSendEndCnt = 0;		//正常送信件数（ワーク）
	private int wSendErrCnt = 0;		//送信エラー件数（ワーク）

	private Integer dtaskId;
	/**
	 * 呼び出し元親クラス
	 */
	private Hmma01390DTask hmma01390DTask;

	/**
	 * Hmサブシステム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	public HmProp hmProp;

	/**
	 * アンケート通知メール送信管理TBL DAO(S2コンポーネント)
	 */
	private SendEnqControlDao sendEnqControlDao;

	/**
	 * 顧客テーブルDAO
	 */
	public transient KokyakuDao kokyakuDao;

	/**
	 * アンケート通知メール送信管理TBL拡張 DAO(S2コンポーネント)
	 */
	private SendEnqControlExpDao sendEnqControlExpDao;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param dtaskId
	 * @param domainName
	 * @param pEnqNo
	 * @param senqDto
	 * @param hmma01390DTask
	 * @param diconPath
	 * @param pCompanyCd
	 */
	public Hmma01392DTask(Integer dtaskId, String domainName, Integer pEnqNo, SendEnqueteDto senqDto,
			Hmma01390DTask hmma01390DTask, String diconPath, Integer pCompanyCd) {

		this.dtaskId = dtaskId;
		this.domainName = domainName;
		this.pEnqNo = pEnqNo;
		this.senqDto = senqDto;
//		this.secEDtoList = secEDtoList;
		this.hmma01390DTask = hmma01390DTask;
		this.diconPath = diconPath;
		this.pCompanyCd = pCompanyCd;

		//スレッドの追加を親に知らせる
		this.hmma01390DTask.addSync(this.domainName);

		//S2コンテナの作成と初期化
		//2010/05/20 ikemoto シングルトンやめる。具体的に何かあったわけではないが、ジョイントメールの受信バッチで
		//シングルトンだと不備があったので（受信オブジェクトのメンバが上書きされてる？）
		/*
		SingletonS2ContainerFactory.setConfigPath(this.diconPath);
		SingletonS2ContainerFactory.init();
		container = SingletonS2ContainerFactory.getContainer();
		*/
		container = S2ContainerFactory.create(this.diconPath);

    	this.hmMailSender = (HmMailSender)container.getComponent("hmMailSender");
    	this.hmCommonLogic = (HmCommonLogic)container.getComponent("hmCommonLogic");
    	this.hmProp = (HmProp)container.getComponent("hmProp");
    	this.sendEnqControlDao = (SendEnqControlDao)container.getComponent("SendEnqControlDao");
    	this.kokyakuDao = (KokyakuDao)container.getComponent("KokyakuDao");
		this.sendEnqControlExpDao = (SendEnqControlExpDao)container.getComponent("SendEnqControlExpDao");

		//本システムのSMTPサーバ情報を設定
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.senqDto.getSenqTextFormat())) {

			//テキストメール
			this.hmMailSender.setSmtpSvrInfo();
		} else {
			//HTMLメール
    		this.hmMailSender.setSmtpSvrInfo(
        		this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.address"),	// SMTPサーバアドレス
        		this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.id"),				// サーバ認証ID
        		this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.pass"),			// サーバ認証パスワード
        		this.hmMailSender.hmCommonLogic.getStrParam(null, null, "mail.encode"),		// 文字エンコード
        		// 10/01/28 ootsubo ↓変更
        		this.hmCommonLogic.getStrParam(null, null, "smtp.auth"),			// 認証必要の有無
        		"false",															// デバッグの有無
        		HmConst.CONTENT_TYPE_HTML, this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.port"), true);
		}

	}

	/**
	 * アンケート配信タスク処理
	 * @return
	 * 　本タスクではtrue（正常終了）のみ
	 * @throws
	 * 　本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 *
	 */
	public void run() {

		try{

			//HTML内のファイルパスを取得
    		List<String> htmlImgFileList =
    			hmCommonLogic.getFilePathFromHtmlImg(this.senqDto.getSenqText() + this.senqDto.getSenqFooter());

    	   	//配信エラーの許容数（この回数を超えた場合はメールを配信しない）
    	   	int limitErrCnt = this.hmCommonLogic.getIntegerParam( null, null, "err.mail.limit.count" );
    		//////////////////////////////////////////////////////////////
    		// 送信ループ
    		//////////////////////////////////////////////////////////////
    	   	String pause = "0";
			//待ちドメインがなければ待機処理は無し
			if (!GrStr.isBlank(this.domainName)) {
				pause = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_WAIT_SEC, this.domainName);
			}
			// 何秒待つかを取得
			Integer intSleepMillis = this.hmCommonLogic.getIntegerParam( null, null, "enq.sendsleep.millis" );
			// 何件毎にsleepしレコードを取得するかを取得
			Integer intSleepCount = this.hmCommonLogic.getIntegerParam( null, null, "enq.sendsleep.count" );
			// 処理カウント
			Integer intLoopCount = 0;
			// ループ回数
			Integer intTotalLoop = 0;

			if (GrStr.isBlank(this.domainName)) {
				intTotalLoop = this.sendEnqControlExpDao.selSendTargetNoWaitCareerCount(this.pCompanyCd, this.pEnqNo);
			} else {
				intTotalLoop = this.sendEnqControlExpDao.selSendTargetWaitCareerCount(this.pCompanyCd, this.pEnqNo, this.domainName);
			}
			if (intSleepCount > 0 ) {
				intTotalLoop = (int) Math.ceil(intTotalLoop.doubleValue() / intSleepCount.doubleValue());
			} else {
				intSleepCount = intTotalLoop;
				intTotalLoop = 1;
			}

			//エラー受信メールアドレス
			String errMailReciverAddress = this.hmCommonLogic.getStrParam( null, null, HmConst.HMMA006_ERR_MAIL_RECIVER_ADDRESS );

			//返信不可文章
			String mailNotReplyBody;
			if (HmConst.SMG_SEND_FORMAT_HTML.equals(this.senqDto.getSenqTextFormat())) {
				mailNotReplyBody = HmConst.HTML_BR_TAG + this.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_HTML_BODY);
			} else {
				mailNotReplyBody = HmConst.NEW_LINE + this.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_TEXT_BODY);
			}

			do {

				// 取得した秒数でsleep
				if (intLoopCount > 0) Thread.sleep(intSleepMillis);

				if (GrStr.isBlank(this.domainName)) {
					this.secEDtoList = this.sendEnqControlExpDao.selSendTargetNoWaitCareer(this.pCompanyCd, this.pEnqNo, 0, intSleepCount);
				} else {
					this.secEDtoList = this.sendEnqControlExpDao.selSendTargetWaitCareer(this.pCompanyCd, this.pEnqNo, this.domainName, 0, intSleepCount);
				}

				if (this.secEDtoList.size() <= 0 || intLoopCount > 10000 ) break;

				for(SendEnqControlExpDto secEDto : (List<SendEnqControlExpDto>) secEDtoList){

					try{
						//送信先設定
						List<String> sendToList = new ArrayList<String>();
						sendToList.add(secEDto.getKyaMailAddress());

						//送信情報設定
						this.hmMailSender.setSendMailInfo(
								this.senqDto.getSenqSubject(),
								this.editBody(this.senqDto, secEDto, mailNotReplyBody),
								sendToList,
								secEDto.getSenqFromMadd(),
								secEDto.getSenqFromName(),
								null,
								htmlImgFileList,
								errMailReciverAddress);

						//送信命令
						this.hmMailSender.send();

						hmma01390DTask.addTotalSendEndCnt(this.domainName);
						this.wSendEndCnt += 1;

						//配信アンケート送信管理TBLレコードの送信ステータスを「送信済み」に設定
						this.updSecSendStatus(secEDto, HmConst.SMC_SEND_STATUS_FIN, this.hmMailSender.getMessageId());

						//待ちドメインがなければ待機処理は無し
						if (!GrStr.isBlank(this.domainName)) {
							//設定された期間待機
							Thread.sleep(new Long(pause));
						}

					}catch(Exception e){
						this.exceptionPrint(e);
						clog.error("◆" + this.dtaskId + "◆[run]送信処理で例外発生【子スレッド：" + this.domainName + 	"】[配信アンケート番号=" + this.pEnqNo + ", 顧客メルアド=" + secEDto.getKyaMailAddress() + "]");
						hmma01390DTask.setSendErrFlg(this.domainName);
						hmma01390DTask.addTotalSendErrCnt(this.domainName);

						//メールアドレスごとにメール配信エラー回数を更新
						kokyakuDao.updateErrCount(this.pCompanyCd, secEDto.getKyaMailAddress());

						//メールの配信希望を無効にする。
						/*
						List<KokyakuDto> kList = kokyakuDao.selectByMailAdress(secEDto.getKyaMailAddress());
						for(KokyakuDto kDto: (List<KokyakuDto>) kList){
							//配信エラー回数が許容数を超えている
							if (kDto.getKyaMailSendErrorCount() > limitErrCnt) {
							kokyakuDao.updateMailFlg(kDto.getKokyakuCd());
							}
						}
						*/
						KokyakuDto kDto = kokyakuDao.selByMailAddress(secEDto.getCompanyCd(), secEDto.getKyaMailAddress());
						//配信エラー回数が許容数を超えている
						if (kDto.getKyaMailSendErrorCount() > limitErrCnt) {
							kokyakuDao.updateMailFlg(this.pCompanyCd, kDto.getKokyakuCd());
						}

		        		//配信アンケート送信管理TBLレコードの送信ステータスを「送信エラー」に設定
						this.updSecSendStatus(secEDto, HmConst.SMC_SEND_STATUS_ERROR, this.hmMailSender.getMessageId());
						this.wSendErrCnt += 1;
						continue;
		        	} finally {
		        		//配信アンケート送信管理TBLレコードの処理ステータスをtrueに設定
		        		this.sendEnqControlExpDao.updateSecSendProc(this.pEnqNo, secEDto.getKokyakuCd(), this.pCompanyCd, true);
		        	}
				}//送信ループエンド
				this.secEDtoList = null;
				intLoopCount++;
			} while (intLoopCount < intTotalLoop);

		}catch(Exception e){
			this.exceptionPrint(e);
			clog.error("◆" + this.dtaskId + "◆[run]予期しない例外発生【子スレッド：" + this.domainName + 	"】[配信アンケート番号=" + this.pEnqNo + "]");
			hmma01390DTask.setExceptionFlg(this.domainName);

		}finally{

	        clog.info("◆" + this.dtaskId + "◆[run]【子スレッド：" + this.domainName + 	"】[run]更新OK[送信済み件数:" + this.wSendEndCnt + ",送信エラー件数:" + this.wSendErrCnt + "]");

			//S2コンテナの破棄
            this.container.destroy();

    		//スレッドの終了を親に知らせる
    		this.hmma01390DTask.delSync(this.domainName);

        	this.hmMailSender = null;
        	this.hmCommonLogic = null;
        	this.hmProp = null;
        	this.sendEnqControlDao = null;
        	this.kokyakuDao = null;
		}

	}


	/**
	 * 配信アンケート送信管理TBLレコードの送信ステータスと送信メールアドレスと送信日時の更新
	 * ※トランザクション
	 */
	public void updSecSendStatus(final SendEnqControlExpDto secEDto, final String secSendStatus, final String messageId) {

		this.sendEnqControlDao.updateSecSendStatus(this.pCompanyCd, secEDto.getEnqNo(), secEDto.getKokyakuCd(), secSendStatus, secEDto.getKyaMailAddress(), messageId, HmConst.BATCH_SYSTEM_USERID);

		return;
	}

	/**
	 * BODY編集
	 * 置換、本文とフッターの結合
	 */

	/**
	 * BODY編集
	 * 置換、本文とフッターの結合
	 */
	private String editBody(final SendEnqueteDto senqDto, final SendEnqControlExpDto secEDto, final String mailNotReplyBody){

		if( null == senqDto.getSenqText() ) {
			return null;
		}

		String outStr = null;

		//本文置換
		String senqTextRep = null;
		if(!GrStr.isBlank(secEDto.getKyaName())){
			senqTextRep = senqDto.getSenqText().replace( HmConst.SENQ_REPLACE_NAME, secEDto.getKyaName() );
		}else{
			//顧客名が登録されていない場合はメールアドレスを設定
			senqTextRep = senqDto.getSenqText().replace( HmConst.SENQ_REPLACE_NAME, secEDto.getKyaMailAddress());
		}
		//回答キー置換
		senqTextRep = senqTextRep.replace( HmConst.SENQ_REPLACE_REPKEY, secEDto.getSecRepKey());

		if(null != senqDto.getSenqFooter()){
			outStr = senqTextRep + HmConst.NEW_LINE + HmConst.NEW_LINE + HmConst.NEW_LINE + this.senqDto.getSenqFooter();
		}else{
			outStr = senqTextRep;
		}

		//本文に返信不可の文章を追加
		outStr += mailNotReplyBody;

		return outStr;
	}


    /**
     * 例外ログ出力
     */
    protected void exceptionPrint( Exception e ){
        clog.error("◆" + this.dtaskId + "◆【子スレッド：" + this.domainName + 	"】#################");
        clog.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
            clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        clog.error("############################################################");
    }

}
