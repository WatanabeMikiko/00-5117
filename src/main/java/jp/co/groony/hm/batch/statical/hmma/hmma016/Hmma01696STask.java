package jp.co.groony.hm.batch.statical.hmma.hmma016;

import java.io.File;
import java.io.IOException;
import java.security.Security;
import java.util.List;
import java.util.Properties;

import javax.mail.Flags;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Store;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTaskCommonLogic;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.MailProTemplateDao;
import jp.co.groony.hm.dao.ReceiptMailDataDao;
import jp.co.groony.hm.dao.RmdLuceneIndexAddDao;
import jp.co.groony.hm.dao.SaveSendMailDao;
import jp.co.groony.hm.dao.SendMailDataDao;
import jp.co.groony.hm.dao.SmdLuceneIndexAddDao;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.MailProTemplateDto;
import jp.co.groony.hm.dto.ReceiptMailDataDto;
import jp.co.groony.hm.dto.RmdLuceneIndexAddDto;
import jp.co.groony.hm.dto.SaveSendMailDto;
import jp.co.groony.hm.dto.SendMailDataDto;
import jp.co.groony.hm.dto.SmdLuceneIndexAddDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.mail.GrAuthentication;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.framework.container.S2Container;
import org.seasar.framework.container.factory.S2ContainerFactory;

import com.sun.mail.pop3.POP3Folder;




/**
 * メール削除バッチ（子スレッド）
 * 
 * @author ootsubo
 * 
 */
public class Hmma01696STask extends Thread {

	/**
	 * Logger
	 */
    private static Logger clog = Logger.getLogger(Hmma01696STask.class);
    
    /**
	 * S2コンテナ(非Singleton)
	 */
	private S2Container container;
	
	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();
	
	/**
	 * HM共通ロジック
	 */
	public HmCommonLogic hmCommonLogic;
	
	/**
	 * 会社テーブルDAO
	 */
	public CompanyDao companyDao;
	
	/**
	 * ジョイントメールアプリテーブルDAO
	 */
	public MailProAppDao mailProAppDao;
	
	/**
	 * 受信メールデータTBL DAO
	 */
	public ReceiptMailDataDao receiptMailDataDao;
	
	/**
	 * 送信メールデータTBL DAO
	 */
	public SendMailDataDao sendMailDataDao;
	
	/**
	 * メールテンプレートTBL DAO
	 */
	public MailProTemplateDao mailProTemplateDao;
	
	/**
	 * 未送信メールTBL DAO
	 */
	public SaveSendMailDao saveSendMailDao;
	
	/**
	 * 受信メールluceneインデックス更新予定データTBL DAO
	 */
	public RmdLuceneIndexAddDao rmdLuceneIndexAddDao;

	/**
	 * 送信メールluceneインデックス更新予定データTBL DAO
	 */
	public SmdLuceneIndexAddDao smdLuceneIndexAddDao;
	
	/**
	 * 受信処理対象会社
	 */
	public Integer companyCd;
	
	/**
	 * 呼び出し元親クラス
	 */
	private Hmma01695STask hmma01695STask;
	
	/**
	 * コンストラクタ
	 *
	 */
	public Hmma01696STask( Integer companyCd, Hmma01695STask hmma01695STask ) {
		
		// 親
		this.companyCd = companyCd;
		this.hmma01695STask = hmma01695STask;
		
		// S2コンテナの作成と初期化
		this.container = S2ContainerFactory.create( "jp/co/groony/hm/batch/statical/hmma/hmma016/hmma01695.dicon" );
		
    	this.hmCommonLogic = (HmCommonLogic)container.getComponent("HmCommonLogic");
    	this.companyDao = (CompanyDao)container.getComponent("CompanyDao");
    	this.mailProAppDao = (MailProAppDao)container.getComponent("MailProAppDao");
    	this.receiptMailDataDao = (ReceiptMailDataDao)container.getComponent("ReceiptMailDataDao");
    	this.sendMailDataDao = (SendMailDataDao)container.getComponent("SendMailDataDao");
    	this.mailProTemplateDao = (MailProTemplateDao)container.getComponent("MailProTemplateDao");
    	this.saveSendMailDao = (SaveSendMailDao)container.getComponent("SaveSendMailDao");
    	this.rmdLuceneIndexAddDao = (RmdLuceneIndexAddDao)container.getComponent("RmdLuceneIndexAddDao");
    	this.smdLuceneIndexAddDao = (SmdLuceneIndexAddDao)container.getComponent("SmdLuceneIndexAddDao");
	}

	/**
	 * runメソッド
	 *
	 */
	public void run() {
		
		try {
			
			// 受送信メール削除処理
			this.deleteMailData();
			
			// メールテンプレート削除処理
			this.deleteMptData();
			
			// 未送信メール削除処理
			this.deleteSsmData();
				
		} catch( Exception e ) {
			
			this.exceptionPrint(e);
			
		} finally {
		
    		// スレッドの終了を親に知らせる
			this.hmma01695STask.delSync( this.companyCd );
    		
			// containerで生成したインスタンスを破棄
			this.hmCommonLogic = null;
	    	this.companyDao = null;
	    	this.mailProAppDao = null;
	    	this.receiptMailDataDao = null;
	    	this.sendMailDataDao = null;
	    	this.mailProTemplateDao = null;
	    	this.saveSendMailDao = null;
	    	this.rmdLuceneIndexAddDao = null;
	    	this.smdLuceneIndexAddDao = null;
    		// コネクションプールを閉じる。
    		HmSTaskCommonLogic.closeConnectionPool( this.container );
    		// コンテナインスタンス破棄
    		this.container.destroy();
    		this.container = null;
		}
	}
	
	/**
	 * メール削除処理
	 * @throws IOException
	 */
	public void deleteMailData() throws IOException, MessagingException {
		
		String dataRoot = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		
      	// アプリ単位でループ
      	List<MailProAppDto> mpaList = this.mailProAppDao.selectByCompany( this.companyCd, null );
      	for( MailProAppDto mpaDto : mpaList ) {
      		
			// 受信データ処理-ここから################################################################
      		
      		boolean rmdErrorFlg = false;
      		
      		Store store = null;
      		Properties props = null;
      		Session session = null;
      		Folder folder = null;

      		// 受信データ
	      	List<ReceiptMailDataDto> rmdList =
	      		this.receiptMailDataDao.selectCompDelMail( mpaDto.getCompanyCd(), mpaDto.getMpaNo() );
	      	
      		// ごみ箱から削除時、メールサーバ上のメッセージも削除する場合
      		if( 0 < rmdList.size() && true == mpaDto.isMpaCompleteDeleteFlg() ) {
      			try {
      				// パラメータ設定
      				String connectionMode;
      				if( true == mpaDto.isPop3sFlg() ) {
      					props = this.settincPropertiesPop3s( mpaDto );
      					connectionMode = "pop3s";
      				} else {
      					props = this.settincPropertiesPop3( mpaDto );
      					connectionMode = "pop3";
      				}
      		        
      		        // セッション取得
      		        session = Session.getInstance(
      		        		props,	 
      		        		new GrAuthentication( mpaDto.getMpaAccount(), mpaDto.getMpaPassword() ) );
      		        
      		    	// ストア取得
      				store = session.getStore( connectionMode );
      		    	
      		    	// サーバ接続
      		    	if( true == mpaDto.isPop3sFlg() ) {
      		    		store.connect( mpaDto.getPop3Server(), Integer.parseInt( mpaDto.getPop3Port() ), mpaDto.getMpaAccount(), mpaDto.getMpaPassword() );
      		    	} else {
      		    		store.connect();
      		    	}
      		    	
      		      	// 受信フォルダ取得
  	                folder = store.getFolder( this.hmCommonLogic.getStrParam( null, null, "pop3.rcv.folder.name" ) );
      	            // 受信フォルダオープン
  	                folder.open( Folder.READ_WRITE );
  	                
      			} catch( Exception e ) {
      				// タイムアウト等でサーバ接続に失敗した場合はDBデータの削除はしない。
      				this.exceptionPrint( e );
      				rmdErrorFlg = true;
      			}
      		}
      		
      		if( false == rmdErrorFlg ) {
      			
		      	for( ReceiptMailDataDto rmdDto : rmdList ) {
		      		try {
			      		// 受信メールファイル削除
		      			this.deleteRmdDataLocal( rmdDto, dataRoot );
		      			
		      			if( 0 < rmdList.size() && true == mpaDto.isMpaCompleteDeleteFlg() ) {
		      				
	      	                POP3Folder pFolder = (POP3Folder)folder;
		      	            // メッセージ一覧を取得
//	      	                for( Message message : pFolder.getMessages() ) {
	      	                for( int i=pFolder.getMessageCount(); i > 0; i-- ) {
	      	                	
	      	                	Message message = pFolder.getMessage( i );
	      	                	
	      	                	if( true == GrStr.isBlank( rmdDto.getRmdUid() ) ) {
	      	                		break;
	      	                	}
	      	                	if( true == rmdDto.getRmdUid().equals( pFolder.getUID( message ) ) ) {
	      	                		message.setFlag( Flags.Flag.DELETED, true );
	      	                		break;
	      	                	}
	      	                }
	      	                
		      			}
		      			
		      		} catch( Exception e ) {
	      				// ファイル削除処理・lucene更新予定TBL登録に失敗した場合はDBデータの削除はしない。
		      			this.exceptionPrint( e );
		      			rmdErrorFlg = true;
		      		}
		      	}
		      	
	      	}
	      	if( null != folder ) {
	      		folder.close( true );
	      	}
	      	if( null != store ) {
	      		try {
		      		store.close();
		      		store = null;
                    props = null;
                    session = null;
	      		} catch( MessagingException e ) {
                	this.exceptionPrint( e );
                	store = null;
                	props = null;
                	session = null;
                	rmdErrorFlg = true;
                }
	      	}
	      	
	      	// 受信DBデータ削除
	      	if( false == rmdErrorFlg ) {
	      		// 10/12/27 ootsubo 過去に受信したメールを再受信しない為に、削除処理後のメールも論理削除のまま残す。
	      		if( true == mpaDto.isMpaCompleteDeleteFlg() ) {
	      			this.receiptMailDataDao.deleteCompDelMailByMpaNo( this.companyCd, mpaDto.getMpaNo() );
	      		}
	      		this.receiptMailDataDao.updateClearedFlg( this.companyCd, mpaDto.getMpaNo() );
	      	}
	      	
	      	// 10/12/27 ootsubo 最後に受信した情報を書き換えるとDBから削除したデータがサーバにある場合、
	      	// 再び受信してしまうので、以下の処理は行わない。
//            // 最終受信UIDを保存されているメールの最新のデータで更新する。
//            // メールボックス内のインデックスは更新しない。
//        	ReceiptMailDataDto rmdTempDto = 
//        		this.receiptMailDataDao.selectLatestUid( this.companyCd, mpaDto.getMpaNo() );
//        	if( null != rmdTempDto ) {
//	        	this.mailProAppDao.updateLatestRecInfo( 
//	        			this.companyCd, mpaDto.getMpaNo(), mpaDto.getMpaLatestRecIdx(), rmdTempDto.getRmdUid(), rmdTempDto.getRegDate() );
//        	}
	      	
			// 受信データ処理-ここまで################################################################

			// 送信データ処理-ここから################################################################
	      	
	      	// 送信データ
	      	List<SendMailDataDto> smdList =
	      		this.sendMailDataDao.selectCompDelMail( mpaDto.getCompanyCd(), mpaDto.getMpaNo() );
	      	for( SendMailDataDto smdDto : smdList ) {
	      		// 送信メールファイル削除
	      		this.deleteSmdDataLocal( smdDto, dataRoot );
	      	}
	      	// 送信DBデータ削除
	      	this.sendMailDataDao.deleteCompDelMailByMpaNo( this.companyCd, mpaDto.getMpaNo() );
	      	
			// 送信データ処理-ここまで################################################################
      	}
	}
	
	/**
	 * メールテンプレート削除処理
	 * @throws IOException
	 */
	public void deleteMptData() throws IOException, MessagingException {
		
      	// メールテンプレデータ
      	List<MailProTemplateDto> mptList =
      		this.mailProTemplateDao.selectCompDelMail( this.companyCd );
      	for( MailProTemplateDto mptDto : mptList ) {
      		// メールテンプレファイル削除
      		this.deleteMptDataLocal( mptDto );
      	}
      	// メールテンプレDBデータ削除
      	this.mailProTemplateDao.deleteCompDelMailByCompanyCd( this.companyCd );
	}
	
	/**
	 * 未送信メール削除処理
	 * @throws IOException
	 */
	public void deleteSsmData() throws IOException, MessagingException {
		
      	// 未送信メールデータ
      	List<SaveSendMailDto> ssmList =
      		this.saveSendMailDao.selectCompDelMail( this.companyCd );
      	for( SaveSendMailDto ssmDto : ssmList ) {
      		// 未送信メールファイル削除
      		this.deleteSsmDataLocal( ssmDto );
      	}
      	// 未送信メールDBデータ削除
      	this.saveSendMailDao.deleteCompDelMailByCompanyCd( this.companyCd );
	}
	
	/**
	 * 受信メールファイル削除
	 * @param rmdDto
	 * @param dataRoot
	 */
	private void deleteRmdDataLocal( final ReceiptMailDataDto rmdDto, final String dataRoot ) {
		
  		// メール格納ディレクトリ
  		String mailDataFile =
  			dataRoot +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			rmdDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			rmdDto.getMpaNo() +
    		File.separator +
    		rmdDto.getMpfNo() +
    		File.separator +
    		( rmdDto.getRmdStorageRecvName() == null ? HmConst.RECV_MAIL_FOLDER_NAME : rmdDto.getRmdStorageRecvName() ) +
    		File.separator +
    		rmdDto.getRmdNo();
	    // メール格納ディレクトリ削除
  		try {
  			GrFile.del( mailDataFile );
	    	// luceneインデックス更新予定TBLへの登録を行う。
			this.insertLuceneIndexAddRmd( rmdDto.getCompanyCd(), rmdDto.getMpaNo(), rmdDto.getRmdNo() );
  		} catch( Exception e ) {
  			//ログ出力して処理継続
			exceptionPrint(e);
			clog.warn("[hmma01698Proc]ジョイントメール ごみ箱内メール削除で例外発生[" + mailDataFile + "]");
		}
	}
	
	/**
	 * 受信メールluceneインデックス更新予定データ登録
	 * @param rmdDto
	 */
	private void insertLuceneIndexAddRmd( final Integer companyCd, final Integer mpaNo, final Integer rmdNo ) throws IOException {

		RmdLuceneIndexAddDto dto =
			this.rmdLuceneIndexAddDao.selectById( companyCd, mpaNo, rmdNo );
		if( null != dto ) {
			this.rmdLuceneIndexAddDao.delete( dto );
		}

		ReceiptMailDataDto rmdDto =
			this.receiptMailDataDao.selectById( companyCd, rmdNo );

		String lucenePath =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			rmdDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			rmdDto.getMpaNo() +
			File.separator  +
			rmdDto.getMpfNo() +
			File.separator  +
			rmdDto.getRmdStorageRecvName() +
			File.separator  +
			HmConst.LUCENE_ROOT;

		RmdLuceneIndexAddDto rliaDto = new RmdLuceneIndexAddDto();
		rliaDto.setCompanyCd( companyCd );
		rliaDto.setMpaNo( mpaNo );
		rliaDto.setRmdNo( rmdNo );
		rliaDto.setUpdKbn( HmConst.MAIL_LUCENE_INDEX_UPD_KBN_DEL );
		rliaDto.setRegUser( "system" );
		rliaDto.setRegDate( GrDate.getSysTimestamp() );
		rliaDto.setUpdUser( "system" );
		rliaDto.setTimestamp( GrDate.getSysTimestamp() );
		rliaDto.setMpfNo( rmdDto.getMpfNo() );
		rliaDto.setLucenePath( lucenePath );
		rliaDto.setLucenePathOld( lucenePath );
		rliaDto.setStorageRecvName( rmdDto.getRmdStorageRecvName() );

    	this.rmdLuceneIndexAddDao.insert( rliaDto );
	}
	
	/**
	 * 送信メールファイル削除
	 * @param rmdDto
	 * @param dataRoot
	 */
	private void deleteSmdDataLocal( final SendMailDataDto smdDto, final String dataRoot ) {
		
  		// メール格納ディレクトリ
  		String mailDataFile =
  			dataRoot +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			smdDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			smdDto.getMpaNo() +
    		File.separator +
    		smdDto.getMpfNo() +
    		File.separator +
    		( smdDto.getSmdStorageSendName() == null ? HmConst.SEND_MAIL_FOLDER_NAME : smdDto.getSmdStorageSendName() ) +
    		File.separator +
    		smdDto.getSmdNo();
	    // メール格納ディレクトリ削除
  		try {
  			GrFile.del( mailDataFile );
	    	// luceneインデックス更新予定TBLへの登録を行う。
			this.insertLuceneIndexAddSmd( smdDto.getCompanyCd(), smdDto.getMpaNo(), smdDto.getSmdNo() );
  		} catch( Exception e ) {
  			//ログ出力して処理継続
			exceptionPrint(e);
			clog.warn("[hmma01698Proc]ジョイントメール ごみ箱内メール削除で例外発生[" + mailDataFile + "]");
		}
	}

	/**
	 * 送信メールluceneインデックス更新予定データ登録
	 * @param rmdDto
	 */
	private void insertLuceneIndexAddSmd( final Integer companyCd, final Integer mpaNo, final Integer smdNo ) throws IOException {

		SmdLuceneIndexAddDto dto =
			this.smdLuceneIndexAddDao.selectById( companyCd, mpaNo, smdNo );
		if( null != dto ) {
			this.smdLuceneIndexAddDao.delete( dto );
		}

		SendMailDataDto smdDto =
			this.sendMailDataDao.selectById( companyCd, smdNo );

		String lucenePath =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			smdDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			smdDto.getMpaNo() +
			File.separator  +
			smdDto.getMpfNo() +
			File.separator  +
			smdDto.getSmdStorageSendName() +
			File.separator  +
			HmConst.LUCENE_ROOT;

		SmdLuceneIndexAddDto sliaDto = new SmdLuceneIndexAddDto();
		sliaDto.setCompanyCd( companyCd );
		sliaDto.setMpaNo( mpaNo );
		sliaDto.setSmdNo( smdNo );
		sliaDto.setUpdKbn( HmConst.MAIL_LUCENE_INDEX_UPD_KBN_DEL );
		sliaDto.setRegUser( "system" );
		sliaDto.setRegDate( GrDate.getSysTimestamp() );
		sliaDto.setUpdUser( "system" );
		sliaDto.setTimestamp( GrDate.getSysTimestamp() );
		sliaDto.setMpfNo( smdDto.getMpfNo() );
		sliaDto.setLucenePath( lucenePath );
		sliaDto.setLucenePathOld( lucenePath );
		sliaDto.setStorageSendName( smdDto.getSmdStorageSendName() );

    	this.smdLuceneIndexAddDao.insert( sliaDto );
	}
	
	/**
	 * プロパティ設定 POP3
	 * @return
	 */
	protected Properties settincPropertiesPop3( final MailProAppDto mpaDto ) {
		
		// 11/02/08 Systemプロパティを書き換えると、
		// 複数のアカウントを処理するJVMではメールの設定が上書きされる為、newするよう修正。
//		Properties props = System.getProperties();
		Properties props = new Properties( System.getProperties() );
		props.setProperty( "mail.pop3.socketFactory.class", "" );
		props.setProperty( "mail.pop3.socketFactory.fallback", "" );
		props.setProperty( "mail.smtp.host", mpaDto.getSmtpServer() );								// SMTPホスト
		props.setProperty( "mail.pop3.host", mpaDto.getPop3Server() );								// POP3ホスト
		props.setProperty( "mail.pop3.port", mpaDto.getPop3Port() );								// POP3ポート
		props.setProperty( "mail.pop3.connectiontimeout", this.hmCommonLogic.getStrParam( null, null, "pop3.connection.timeout" ) );	// POP3コネクションタイムアウト
        props.setProperty( "mail.pop3.timeout", this.hmCommonLogic.getStrParam( null, null, "pop3.timeout" ) );							// POP3タイムアウト
        props.setProperty( "mail.smtp.auth", "true" ); 								// SMTP認証（reply時に必要）
        props.setProperty( "mail.debug", "false" );									// デバッグ設定
        
        return props;
	}
	
	/**
	 * プロパティ設定 POP3S
	 * @return
	 */
	protected Properties settincPropertiesPop3s( final MailProAppDto mpaDto ) {
		
		Security.addProvider(new com.sun.net.ssl.internal.ssl.Provider());
		final String SSL_FACTORY = "javax.net.ssl.SSLSocketFactory";

		// 11/02/08 Systemプロパティを書き換えると、
		// 複数のアカウントを処理するJVMではメールの設定が上書きされる為、newするよう修正。
//		Properties props = System.getProperties();
		Properties props = new Properties( System.getProperties() );
		props.setProperty( "mail.pop3.socketFactory.class", SSL_FACTORY );
		props.setProperty( "mail.pop3.socketFactory.fallback", "false" );
		props.setProperty( "mail.pop3.host", mpaDto.getSmtpServer() );
		props.setProperty( "mail.pop3.port", mpaDto.getPop3Server() );
		props.setProperty( "mail.pop3.socketFactory.port", mpaDto.getPop3Server() );
		props.setProperty( "mail.pop3.connectiontimeout", this.hmCommonLogic.getStrParam( null, null, "pop3.connection.timeout" ) );		// POP3コネクションタイムアウト
	    props.setProperty( "mail.pop3.timeout", this.hmCommonLogic.getStrParam( null, null, "pop3.timeout" ) );							// POP3タイムアウト
	    props.setProperty( "mail.debug", "false" );											// デバッグ設定
        
        return props;
	}
	
	/**
	 * メールテンプレートファイル削除
	 * @param rmdDto
	 * @param dataRoot
	 */
	private void deleteMptDataLocal( final MailProTemplateDto mptDto ) throws IOException {
		
  		// メールテンプレ格納ディレクトリ
  		String mailDataFile =
  			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			mptDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			HmConst.MPT_FOLDER_NAME +
			File.separator +
			mptDto.getMptNo();
  		
	    // メールテンプレ格納ディレクトリ削除
  		try {
  			GrFile.del( mailDataFile );
  		} catch( Exception e ) {
  			//ログ出力して処理継続
			exceptionPrint(e);
			clog.warn("[hmma01698Proc]ジョイントメール メールテンプレート削除で例外発生[" + mailDataFile + "]");
		}
	}
	
	/**
	 * 未送信メールファイル削除
	 * @param rmdDto
	 * @param dataRoot
	 */
	private void deleteSsmDataLocal( final SaveSendMailDto ssmDto ) throws IOException {
		
  		// メールテンプレ格納ディレクトリ
  		String mailDataFile =
  			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			ssmDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			ssmDto.getMpaNo() +
			File.separator +
			HmConst.SAVE_MAIL_FOLDER_NAME +
			File.separator +
			ssmDto.getSsmNo();
  		
	    // メールテンプレ格納ディレクトリ削除
  		try {
  			GrFile.del( mailDataFile );
  		} catch( Exception e ) {
  			//ログ出力して処理継続
			exceptionPrint(e);
			clog.warn("[hmma01698Proc]ジョイントメール メールテンプレート削除で例外発生[" + mailDataFile + "]");
		}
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
