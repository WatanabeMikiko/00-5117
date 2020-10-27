package jp.co.groony.hm.batch.dynamic.hmma.hmma026;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.KokyakuExpRfmAnalyzeDao;
import jp.co.groony.hm.dao.NewsLetterDao;
import jp.co.groony.hm.dao.RfmGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.NewsLetterDto;
import jp.co.groony.hm.dto.RfmGroupDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;

import org.apache.log4j.Logger;


/**
 * ニュースレター配信タスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author T.Anzawa
*/
public class Hmma02690DTask extends HmDTask{

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma02690DTask.class);

    //会社コード（パラメータ）
    private Integer companyCd;
    //RFMグループ（パラメータ）
    private Integer rfgCd;
    //ニュースレター番号（パラメータ）
    private Integer nlNo;
    //店舗グループNO（パラメータ）
    private Integer tenpoGroupNo;

    //ニュースレター情報（タスク開始時の情報）
    private NewsLetterDto nlDto;

    //RFMグループ情報（タスク開始時の情報）
    private RfmGroupDto rfgDto;

    //キャンセル有無
	private boolean cancelFlg;

    //送信エラー有無
	private boolean sendErrFlg;

	//予期しない例外有無
	private boolean exceptionFlg;

// 20100325 Hamada Add Start

	//トータル正常送信済み件数
	private int totalSendEndCnt = 0;

	//トータル送信エラー件数
	private int totalSendErrCnt = 0;

	// アクティブスレッド数
    private int threadCnt = 0;

// 20100325 Hamada Add End

    /**
	 * ニュースレターDAO(S2コンポーネント)
	 */
	private NewsLetterDao newsLetterDao;
	/**
	 * RFMグループDAO(S2コンポーネント)
	 */
	private RfmGroupDao rfmGroupDao;
//	/**
//	 * メール送信クラス(S2コンポーネント)
//	 */
//	private HmMailSender hmMailSender;


	public HmProp hmProp;

	/**
	 * Hmサブシステム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * 顧客マスタ拡張DAO(RFM分析用)
	 */
	public transient KokyakuExpRfmAnalyzeDao kokyakuExpRfmAnalyzeDao;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 * @param companyCd　：　会社コード
	 */
	public Hmma02690DTask(String name) {

		//スレッド名称を設定
		super(name);
	}

// 20100325 Hamada Add Start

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

// 20100325 Hamada Add End

	/**
	 * ニュースレター配信タスク処理
	 * @return
	 * 　本タスクではtrue（正常終了）のみ
	 * @throws
	 * 　本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 *
	 */
	public boolean executeTask() throws Exception{

// 20100325 Hamada Add Start
		clog.info("◆" + this.dtaskId + "◆[executeTask]ニュースレター配信タスクを開始します。---------------------------------------------");

		//初期化
		this.cancelFlg = false;
		this.sendErrFlg = false;
		this.exceptionFlg = false;

		//カウンタ
		this.totalSendEndCnt = 0;	//トータル正常送信済み件数
		this.totalSendErrCnt = 0;	//トータル送信エラー件数
		//子スレッド
		Hmma02692DTask hmma02692DTask;

		try {
			if(this.initProc()){	//タスク初期処理
				//RF値により対象顧客情報取得
				// 20100325 Hamada Add Start
				// 本番用
//				Timestamp rDateFrom = GrDate.addDate(GrDate.getSysTimestamp(), 0-this.rfgDto.getRfgRFrom());
//				Timestamp rDateTo = GrDate.addDate(GrDate.getSysTimestamp(), 0-this.rfgDto.getRfgRTo());
//				Timestamp fDateFrom = GrDate.addDate(GrDate.getSysTimestamp(), 0-this.rfgDto.getRfvFDays());
//				Timestamp fDateTo = GrDate.getSysTimestamp();
				// テスト用
				//Timestamp rDateFrom = GrDate.getSysTimestamp();
				//Timestamp rDateTo = GrDate.getSysTimestamp();
				//Timestamp fDateFrom = GrDate.getSysTimestamp();
				//Timestamp fDateTo = GrDate.getSysTimestamp();

				// 20100325 Hamada Add End

				//HTML内のファイルパスを取得
        		//List<String> htmlImgFileList = hmCommonLogic.getFilePathFromHtmlImg(this.nlDto.getNlText() + this.nlDto.getNlSign());

        		// 20100325 Hamada Add Start
				// 本番用クエリ

//				// 2010/12/20 shimajiri アドレス入っている顧客のみ取得に変更
//        		List<KokyakuExpRfmAnalyzeDto> kyaexItems = 
//        			this.kokyakuExpRfmAnalyzeDao.selectByRfValueBatch(
//        					this.companyCd, this.tenpoGroupNo, rDateFrom, rDateTo, this.rfgDto.getRfgFFrom(), this.rfgDto.getRfgFTo(), fDateFrom, fDateTo, null, null, null, null, null, null, 0, 999999);
//        		List<KokyakuDto> kokyakuItems = new ArrayList<KokyakuDto>();
//        		for(KokyakuExpRfmAnalyzeDto kyaexDto:kyaexItems)kokyakuItems.add(kyaexDto.clone());
//        		// テスト用クエリ
//        		//List<KokyakuDto> kokyakuItems = this.kokyakuDao.selectByRfValueDummy(this.companyCd);
//        		// 20100325 Hamada Add End

				clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行開始（待ちドメイン以外の顧客が対象）");
				hmma02692DTask = 
					new Hmma02692DTask(this.dtaskId, "", this.nlNo, this.nlDto, this.rfgDto, this, this.diconPath, this.companyCd);
				hmma02692DTask.start();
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

//		        	//1ドメインごとの顧客リスト生成
//		        	List<KokyakuDto> kokyakuList = new ArrayList<KokyakuDto>();
//    		        for(KokyakuDto skoDto : (List<KokyakuDto>) kokyakuItems){
//    		        	//メールアドレスからドメインを取得
//        		        int doIdx = skoDto.getKyaMailAddress().indexOf("@");
//    		        	String domainName = skoDto.getKyaMailAddress().substring(doIdx+1, skoDto.getKyaMailAddress().length());
//    		        	//対象ドメインならば送信対象リストに追加し、送信フラグを立てる
//    		        	if (carrDomainDto.getValue().equals(domainName)) {
//    		        		skoDto.setWaitDomainFlg(true);
//    		        		kokyakuList.add(skoDto.clone());
//    		        	}
//    		        }
//    		        //1ドメインごとのメール送信実行
//    		        if (kokyakuList.size() > 0) {
//    		        	//Container.getComponentでやると例外が発生する場合があるのでNewした
//    		        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行開始（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
//
//    		        	hmma02692DTask = new Hmma02692DTask(this.dtaskId, carrDomainDto.getValue(), this.nlNo, this.nlDto,
//    		        			kokyakuList, this, this.diconPath, this.companyCd);
//    		        	hmma02692DTask.start();
//    		        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行終了（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
//    		        }
					clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行開始（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
		        	hmma02692DTask = new Hmma02692DTask(this.dtaskId, carrDomainDto.getValue(), this.nlNo, this.nlDto, this.rfgDto, this, this.diconPath, this.companyCd);
					hmma02692DTask.start();
					clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行終了（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
		        }

		        // 子スレッドの終了を待つ
		        this.waitSync();

//        		//////////////////////////////////////////////////////////////
//        		// 送信ループ（待ちドメイン以外の顧客が対象）
//        		//////////////////////////////////////////////////////////////
//	        	List<KokyakuDto> kokyakuList = new ArrayList<KokyakuDto>();
//		        for(KokyakuDto nlEDto : (List<KokyakuDto>) kokyakuItems){
//		        	//上の待ちドメインの顧客以外
//		        	if (!nlEDto.isWaitDomainFlg()) {
//   		        		kokyakuList.add(nlEDto.clone());
//		        	}
//		        }
//		        //待ちドメインメール送信実行
//		        if (kokyakuList.size() > 0) {
//		        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行開始（待ちドメイン以外の顧客が対象）");
//		        	hmma02692DTask = new Hmma02692DTask(this.dtaskId, "", this.nlNo, this.nlDto,
//		        			kokyakuList, this, this.diconPath, this.companyCd);
//		        	hmma02692DTask.start();
//		        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行終了（待ちドメイン以外の顧客が対象）");
//		        }
		        carrDomainList = null;
//		        kokyakuItems = null;

//		        // 子スレッドの終了を待つ
//		        this.waitSync();
			}else{
				this.cancelFlg = true;
			}
		}catch(Exception e){
			this.exceptionPrint(e);
			clog.error("◆" + this.dtaskId + "◆[executeTask]予期しない例外発生【親スレッド】[配信ニュースレター番号=" + this.nlNo + "]");
			this.exceptionFlg = true;

		}finally{
			try{
				//タスク終了処理
				this.endProc(totalSendEndCnt);
			}catch(Exception e){
				this.exceptionPrint(e);
				clog.error("◆" + this.dtaskId + "◆[executeTask]タスク終了処理で例外発生[配信ニュースレター番号=" + this.nlNo + "]");
				this.exceptionFlg = true;
			}

			if(this.exceptionFlg){
				clog.error("◆" + this.dtaskId + "◆[executeTask]ニュースレター配信タスクを終了します。（予期しない例外）--------------------------");
			}else if(this.cancelFlg){
				clog.warn("◆" + this.dtaskId + "◆[executeTask]ニュースレター配信タスクを終了します。（キャンセル）-------------------------------");
			}else if(this.sendErrFlg){
				clog.warn("◆" + this.dtaskId + "◆[executeTask]ニュースレター配信タスクを終了します。（送信エラーあり）---------------------------");
			}else{
				clog.info("◆" + this.dtaskId + "◆[executeTask]ニュースレター配信タスクを終了します。（正常）-------------------------------------");
			}
		}

		return true;

/*
		clog.info("[executeTask]ニュースレター配信タスクを開始します。---------------------------------------------");

		//初期化
		this.cancelFlg = false;
		this.sendErrFlg = false;
		this.exceptionFlg = false;

		//カウンタ
		int totalSendEndCnt = 0;	//トータル正常送信済み件数

		try{
			if(this.initProc()){	//タスク初期処理

				//RF値により対象顧客情報取得
				Timestamp rDateFrom = GrDate.addDate(GrDate.getSysTimestamp(), 0-this.rfgDto.getRfgRFrom());
				Timestamp rDateTo = GrDate.addDate(GrDate.getSysTimestamp(), 0-this.rfgDto.getRfgRTo());
				Timestamp fDateFrom = GrDate.addDate(GrDate.getSysTimestamp(), 0-this.rfgDto.getRfvFDays());
				Timestamp fDateTo = GrDate.getSysTimestamp();
				List<KokyakuDto> kokyakuItems = this.kokyakuDao.selectByRfValue(this.companyCd, rDateFrom, rDateTo, this.rfgDto.getRfgFFrom(), this.rfgDto.getRfgFTo(), fDateFrom, fDateTo);

				//HTML内のファイルパスを取得
        		List<String> htmlImgFileList = hmCommonLogic.getFilePathFromHtmlImg(this.nlDto.getNlText() + this.nlDto.getNlSign());

        	   	//配信エラーの許容数（この回数を超えた場合はメールを配信しない）
        	   	int limitErrCnt = this.hmCommonLogic.getIntegerParam( null, null, "err.mail.limit.count" );

    			clog.info("[executeTask]ニュースレター送信ループ開始");

        		//////////////////////////////////////////////////////////////
        		// 送信ループ
        		//////////////////////////////////////////////////////////////
		        for(KokyakuDto kokyakuDto : (List<KokyakuDto>) kokyakuItems){

		        	try{

		        		//送信先設定
		        		List<String> sendToList = new ArrayList<String>();
		        		sendToList.add(kokyakuDto.getKyaMailAddress());

		        		//送信情報設定
		        		this.hmMailSender.setSendMailInfo(
		        				this.nlDto.getNlTitle(),
		        				this.editBody(this.nlDto, kokyakuDto),
		        				sendToList,
		        				this.nlDto.getNlFromMadd(),
		        				this.nlDto.getNlFromName(),
		        				null, htmlImgFileList, this.hmCommonLogic.getStrParam( null, null, HmConst.HMMA006_ERR_MAIL_RECIVER_ADDRESS ));


		        		//送信命令
		        		this.hmMailSender.send();
		        		totalSendEndCnt += 1;

		        	}catch(Exception e){
						this.exceptionPrint(e);
						clog.error("[executeTask]送信処理で例外発生[ニュースレター番号=" + this.nlNo + ", 顧客メルアド=" + kokyakuDto.getKyaMailAddress() + "]");
						this.sendErrFlg = true;

                		//メールアドレスごとにメール配信エラー回数を更新
                		kokyakuDao.updateErrCount(kokyakuDto.getKyaMailAddress());

            			//メールの配信希望を無効にする。
                		List<KokyakuDto> kList = kokyakuDao.selectByMailAdress(kokyakuDto.getKyaMailAddress());
                		for(KokyakuDto kDto: (List<KokyakuDto>) kList){
                			//配信エラー回数が許容数を超えている
                			if (kDto.getKyaMailSendErrorCount() > limitErrCnt) {
                				kokyakuDao.updateMailFlg(kDto.getKokyakuCd());
                			}
                		}

		        		continue;
		        	}

		        }//送信ループエンド
    			clog.info("[executeTask]ニュースレター送信ループ終了");

			}else{
				this.cancelFlg = true;
			}

		}catch(Exception e){
			this.exceptionPrint(e);
			clog.error("[executeTask]予期しない例外発生[ニュースレター番号=" + this.nlNo + "]");
			this.exceptionFlg = true;

		}finally{
			try{
				//タスク終了処理
				this.endProc(totalSendEndCnt);
			}catch(Exception e){
				this.exceptionPrint(e);
				clog.error("[executeTask]タスク終了処理で例外発生[ニュースレター番号=" + this.nlNo + "]");
				this.exceptionFlg = true;
			}

			if(this.exceptionFlg){
				clog.error("[executeTask]ニュースレター配信タスクを終了します。（予期しない例外）--------------------------");
			}else if(this.cancelFlg){
				clog.warn("[executeTask]ニュースレター配信タスクを終了します。（キャンセル）-------------------------------");
			}else if(this.sendErrFlg){
				clog.warn("[executeTask]ニュースレター配信タスクを終了します。（送信エラーあり）---------------------------");
			}else{
				clog.info("[executeTask]ニュースレター配信タスクを終了します。（正常）-------------------------------------");
			}
		}

		return true;
*/
//		 20100325	Hamada Add End

	}



	/**
	 * タスク初期処理
	 * ※トランザクション
	 * @return
	 * 		true : 正常
	 * 		false : タスクキャンセル（配信データなしまたは削除フラグ=trueまたは配信ステータス論理エラーのため）
	 */
	public boolean initProc(){

		//タスクパラメータの会社コードを設定
		this.companyCd = this.getDtParamInteger(1);

		//タスクパラメータのRFMグループコードを設定
		this.rfgCd = this.getDtParamInteger(2);

		//タスクパラメータのニュースレター番号を設定
		this.nlNo = this.getDtParamInteger(3);

		//タスクパラメータの店舗グループNOを設定
		this.tenpoGroupNo = this.getDtParamInteger(4);

		//ニュースレター情報の取得
		this.nlDto = this.newsLetterDao.selectById(this.companyCd, this.tenpoGroupNo, this.rfgCd, this.nlNo);

		//RFMグループ情報の取得
		this.rfgDto = this.rfmGroupDao.selectById(this.companyCd, this.tenpoGroupNo, this.rfgCd);

		//システム共通プロパティファイルのインスタンス生成
		this.hmProp = new HmProp();

		clog.info("◆" + this.dtaskId + "[initProc]ニュースレター配信タスク初期処理完了[ニュースレター番号=" + this.nlNo + "]" );

		return true;
	}


	/**
	 * タスク終了処理
	 * ※トランザクション
	 */

	public void endProc(final int totalSendEndCnt){


		if(null == this.nlDto){
			//配信メルマガ情報またはメルマガ情報が無効の場合はなにもしない。
// 20100325 Hamada Add Start
//			clog.warn("[endProc]ニュースレター情報なし");
			clog.warn("◆" + this.dtaskId + "[endProc]ニュースレター情報なし" );
// 20100325 Hamada Add End
			return;
		}
// 20100325 Hamada Add Start
//		clog.info("[endProc]ニュースレター配信タスク終了処理完了[ニュースレター番号:" + this.nlNo + "]");
		clog.info("◆" + this.dtaskId + "[endProc]ニュースレター配信タスク終了処理完了[ニュースレター番号:" + this.nlNo + "]" );
// 20100325 Hamada Add End
		return;
	}

// 20100325 Hamada Add Start

	/**
	 * BODY編集
	 * 置換、本文とフッターの結合
	 */
/*
	private String editBody(final NewsLetterDto nlDto, final KokyakuDto kokyakuDto)
		throws IOException {

		String outStr = null;

		//本文置換
		String nlTextRep = null;
		if(!GrStr.isBlank(kokyakuDto.getKyaName())){
			nlTextRep = nlDto.getNlText().replace( HmConst.MG_REPLACE_NAME, kokyakuDto.getKyaName() );
		}else{
			//顧客名が登録されていない場合はメールアドレスを設定
			nlTextRep = nlDto.getNlText().replace( HmConst.MG_REPLACE_NAME, kokyakuDto.getKyaMailAddress());
		}

		if(null != nlDto.getNlSign()){
			if (this.nlDto.getNlTextFormat().equals(HmConst.SMG_SEND_FORMAT_TEXT)) {
				outStr = nlTextRep + HmConst.NEW_LINE + this.nlDto.getNlSign();
			} else {
				outStr = nlTextRep + HmConst.HTML_BR_TAG + this.nlDto.getNlSign();
			}
		}else{
			outStr = nlTextRep;
		}

		//HTMLメールの場合に画像URLを絶対パスに変更
		if (this.nlDto.getNlTextFormat().equals(HmConst.SMG_SEND_FORMAT_HTML)) {
			String dataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);
			dataUrl = dataUrl.replace("https", "http");
			outStr = outStr.replace("../../../../hm_data/", dataUrl);
			//font sizeタグがstyleで出力される
			//携帯でstyleが使えないのでstyleをfontタグに置換
    		outStr = outStr.replace("<span style=\"font-size: ", "<font size=\"");
    		outStr = outStr.replace("</span>", "</font>");
		}

		return outStr;
	}
*/
// 20100325 Hamada Add End

//	public void setHmMailSender(HmMailSender hmMailSender) {
//		this.hmMailSender = hmMailSender;
//	}


	public void setkokyakuExpRfmAnalyzeDao(KokyakuExpRfmAnalyzeDao kokyakuExpRfmAnalyzeDao) {
		this.kokyakuExpRfmAnalyzeDao = kokyakuExpRfmAnalyzeDao;
	}


	public void setNewsLetterDao(NewsLetterDao newsLetterDao) {
		this.newsLetterDao = newsLetterDao;
	}


	public void setRfmGroupDao(RfmGroupDao rfmGroupDao) {
		this.rfmGroupDao = rfmGroupDao;
	}

}