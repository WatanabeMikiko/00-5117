package jp.co.groony.hm.batch.dynamic.hmma.hmma026;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.AutoMarketingDao;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.AutoMarketingDto;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;


/**
 * 自動マーケティング期間終了通知メール配信タスク
 * 
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *  
 * @author T.Anzawa
*/
public class Hmma02691DTask extends HmDTask{

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma02691DTask.class);
    
    //会社コード（パラメータ）
    private Integer companyCd;
    
    //店舗グループNo（パラメータ）
    private Integer tenpoGroupNo;
    
    //販売促進ユーザ情報（タスク開始時の情報）
    private List<HansokuUserDto> huItems;
    
    //会社情報（タスク開始時の情報）
    private CompanyDto companyDto;
    
    //POS管理情報（タスク開始時の情報）
    private AutoMarketingDto amDto;
    
    //店舗グループ情報（タスク開始時の情報）
    private TenpoGroupDto tgDto;
    
    //キャンセル有無
	private boolean cancelFlg;

    //送信エラー有無
	private boolean sendErrFlg;
	
	//予期しない例外有無
	private boolean exceptionFlg;
	
	/**
	 * 販売促進ユーザDAO(S2コンポーネント)
	 */
	private HansokuUserDao hansokuUserDao;	
	
	/**
	 * 会社TBL DAO(S2コンポーネント)
	 */
	private CompanyDao companyDao;
	
	/**
	 * 自動マーケティングDAO(S2コンポーネント)
	 */
	private AutoMarketingDao autoMarketingDao;
	
	/**
	 * 店舗グループDAO(S2コンポーネント)
	 */
	private TenpoGroupDao tenpoGroupDao;
	
	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	private HmMailSender hmMailSender;
	
	public HmProp hmProp;
	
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
	public Hmma02691DTask(String name) {

		//スレッド名称を設定
		super(name);
	}


	/**
	 * 自動マーケティング期間終了通知メール配信タスク処理
	 * @return 
	 * 　本タスクではtrue（正常終了）のみ
	 * @throws 
	 * 　本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 * 
	 */
	public boolean executeTask() throws Exception{

		clog.info("[executeTask]自動マーケティング期間終了通知メール配信タスクを開始します。---------------------------------------------");

		//初期化
		this.cancelFlg = false;
		this.sendErrFlg = false;
		this.exceptionFlg = false;
		
		//カウンタ
		int totalSendEndCnt = 0;	//トータル正常送信済み件数
		
		try{
			if(this.initProc()){	//タスク初期処理
        	   	
    			clog.info("[executeTask]自動マーケティング期間終了通知メール送信ループ開始");

        		//////////////////////////////////////////////////////////////
        		// 送信ループ
        		//////////////////////////////////////////////////////////////
		        for(HansokuUserDto huDto : (List<HansokuUserDto>) huItems){

		        	try{
		        		
		        		//送信先設定
		        		List<String> sendToList = new ArrayList<String>();
		        		sendToList.add(huDto.getHaUserMail());
		        		
		        		//件名設定
		        		String subject = this.hmCommonLogic.getStrParam(null, null, "hmma02691.mail.subject");
		        		
		        		//本文設定
		        		String text = this.hmCommonLogic.getStrParam(null, null, "hmma02691.mail.text");
		        		text = this.replaceMessage(text, this.companyDto, this.tgDto, this.amDto);
		        		
		        		//送信情報設定
		        		this.hmMailSender.setSendMailInfo(
		        				subject, 
		        				text,
		        				sendToList,
		        				this.hmCommonLogic.getStrParam(null, null, "webmaster.address"),
		        				this.hmCommonLogic.getStrParam(null, null, "hmma02691.mail.sender"),
		        				null, null, this.hmCommonLogic.getStrParam( null, null, HmConst.HMMA006_ERR_MAIL_RECIVER_ADDRESS ));
		        		
		        		
		        		//送信命令
		        		this.hmMailSender.send();
		        		totalSendEndCnt += 1;
		        		
		        	}catch(Exception e){
						this.exceptionPrint(e);
						clog.error("[executeTask]送信処理で例外発生[会社コード=" + this.companyCd + ", 担当者メルアド=" + huDto.getHaUserMail() + "]");
						this.sendErrFlg = true;
                		
		        		continue;
		        	}
		        	
		        }//送信ループエンド
    			clog.info("[executeTask]自動マーケティング期間終了通知メール送信ループ終了");
	
			}else{
				this.cancelFlg = true;
			}

		}catch(Exception e){
			this.exceptionPrint(e);
			clog.error("[executeTask]予期しない例外発生[会社コード=" + this.companyCd + ", 店舗グループNO=" + this.tenpoGroupNo + "]" );
			this.exceptionFlg = true;
			
		}finally{
			try{
				//タスク終了処理
				this.endProc(totalSendEndCnt);
			}catch(Exception e){
				this.exceptionPrint(e);
				clog.error("[executeTask]タスク終了処理で例外発生[会社コード=" + this.companyCd + ", 店舗グループNO=" + this.tenpoGroupNo + "]" );
				this.exceptionFlg = true;
			}

			if(this.exceptionFlg){
				clog.error("[executeTask]自動マーケティング期間終了通知メール配信タスクを終了します。（予期しない例外）--------------------------");
			}else if(this.cancelFlg){
				clog.warn("[executeTask]自動マーケティング期間終了通知メール配信タスクを終了します。（キャンセル）-------------------------------");
			}else if(this.sendErrFlg){
				clog.warn("[executeTask]自動マーケティング期間終了通知メール配信タスクを終了します。（送信エラーあり）---------------------------");
			}else{
				clog.info("[executeTask]自動マーケティング期間終了通知メール配信タスクを終了します。（正常）-------------------------------------");
			}
		}

		return true;
	}
	
	/**
	 * メッセージのキーワード置き換え
	 * @author shirokawa
	 * 
	 * @param message
	 * @param companyDto
	 * @param tenpoGroupDto
	 * @param autoMarketingDto
	 * @return
	 */
	protected String replaceMessage(
			String message, CompanyDto companyDto, TenpoGroupDto tenpoGroupDto, AutoMarketingDto autoMarketingDto) throws IOException{
		if (message == null) {
			return null;
		}
		if(companyDto != null){
			message = message.replace("{coSyaMei}", GrStr.nullChanged(companyDto.getCoSyaMei(), ""));
			String coLoginUrl = null;
			if( false == GrStr.isBlank( companyDto.getCoLoginUrl() ) ) {
				coLoginUrl = hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + companyDto.getCoLoginUrl();
			}else{
				coLoginUrl = hmProp.rPropStr("hmma.webapp.view.url") + "hmma/hmma000/hmma00000.html?companyCd=" + companyDto.getCompanyCd();
			}
			message = message.replace("{aloginUrl}", GrStr.nullChanged(coLoginUrl, ""));
		}
		if(tenpoGroupDto != null){
			message = message.replace("{tenpoGroupName}", GrStr.nullChanged(tenpoGroupDto.getTenpoGroupName(), ""));
		}
		if(autoMarketingDto != null){
			message = message.replace("{psmAutoMarketingPFrom}", GrStr.nullChanged(GrDate.dateToStr(autoMarketingDto.getPsmAutoMarketingPFrom(), "yyyy/M/d"), ""));
			message = message.replace("{psmAutoMarketingPTo}", GrStr.nullChanged(GrDate.dateToStr(autoMarketingDto.getPsmAutoMarketingPTo(), "yyyy/M/d"), ""));
		}
		return message;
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
		
		//タスクパラメータの店舗グループNOを設定
		this.tenpoGroupNo = this.getDtParamInteger(2);
				
		//会社情報の取得
		this.companyDto = this.companyDao.selectById(this.companyCd);
		
		//自動マーケティング情報の取得
		this.amDto = this.autoMarketingDao.selectById(this.tenpoGroupNo);
		
		//店舗グループ情報の取得
		this.tgDto = this.tenpoGroupDao.selectById(this.tenpoGroupNo);
		
		//会社コードにより、会社の管理者を取得
		this.huItems = this.hansokuUserDao.selectAutoMarketingEndSend(this.companyCd, this.tenpoGroupNo, this.amDto.getUpdUser());
		
		//本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();//テキストメール
		
		//システム共通プロパティファイルのインスタンス生成
		this.hmProp = new HmProp();
		
		clog.info("[initProc]自動マーケティング期間終了通知メール配信タスク初期処理完了[会社コード番号=" + this.companyCd + ", 店舗グループNO=" + this.tenpoGroupNo + "]" );
		
		return true;
	}
	
	
	/**
	 * タスク終了処理
	 * ※トランザクション
	 */

	public void endProc(final int totalSendEndCnt){
		
		clog.info("[endProc]自動マーケティング期間終了通知メール配信タスク終了処理完了[会社コード番号=" + this.companyCd + ", 店舗グループNO=" + this.tenpoGroupNo + "]" );
		
		return;
	}



	public void setHmMailSender(HmMailSender hmMailSender) {
		this.hmMailSender = hmMailSender;
	}


	public void setCompanyDao(CompanyDao companyDao) {
		this.companyDao = companyDao;
	}


	public void setHuDao(HansokuUserDao hansokuUserDao) {
		this.hansokuUserDao = hansokuUserDao;
	}


	public void setAmDao(AutoMarketingDao autoMarketingDao) {
		this.autoMarketingDao = autoMarketingDao;
	}
	
	
	public void setTgDao(TenpoGroupDao tenpoGroupDao) {
		this.tenpoGroupDao = tenpoGroupDao;
	}
	
}