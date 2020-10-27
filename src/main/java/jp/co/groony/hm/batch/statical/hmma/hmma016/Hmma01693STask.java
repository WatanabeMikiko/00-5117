package jp.co.groony.hm.batch.statical.hmma.hmma016;

import java.io.IOException;
import java.util.List;

import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailReceiver;
import jp.co.groony.hm.batch.statical.HmSTaskCommonLogic;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.framework.container.S2Container;
import org.seasar.framework.container.factory.S2ContainerFactory;




/**
 * メール受信バッチ 子スレッド
 * 
 * @author ootsubo
 * 
 */
public class Hmma01693STask extends Thread {

	/**
	 * Logger
	 */
    private static Logger clog = Logger.getLogger(Hmma01693STask.class);
    
    /**
	 * S2コンテナ(非Singleton)
	 */
	private S2Container container;
	
	/**
	 * メール受信ロジック
	 */
	public HmMailReceiver hmMailReceiver;
	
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
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;
	
	/**
	 * 受信処理対象会社
	 */
	public Integer companyCd;
	
	/**
	 * pop3サーバ名
	 */
	public String pop3ServerName;
	
	/**
	 * 呼び出し元親クラス
	 */
	private Hmma01691STask hmma01691STask;
	
	/**
	 * コンストラクタ
	 *
	 */
//	public Hmma01693STask( String pop3ServerName, Hmma01691STask hmma01691STask ) {
	public Hmma01693STask( Integer companyCd, Hmma01691STask hmma01691STask ) {
		
		// 親
		this.companyCd = companyCd;
//		this.pop3ServerName = pop3ServerName;
		this.hmma01691STask = hmma01691STask;
		
		// S2コンテナの作成と初期化
		// シングルトンにしてしまうとhmMailReceiverのインスタンスがアカウント毎に作られず、正しくメール処理が走らない。
//		SingletonS2ContainerFactory.setConfigPath( "jp/co/groony/hm/batch/statical/hmma/hmma016/hmma01691.dicon" );
//		SingletonS2ContainerFactory.init();
//		this.container = SingletonS2ContainerFactory.getContainer();
		this.container = S2ContainerFactory.create( "jp/co/groony/hm/batch/statical/hmma/hmma016/hmma01691.dicon" );
		
    	this.hmMailReceiver = (HmMailReceiver)container.getComponent("HmMailReceiver");
    	this.hmCommonLogic = (HmCommonLogic)container.getComponent("HmCommonLogic");
    	this.companyDao = (CompanyDao)container.getComponent("CompanyDao");
    	this.mailProAppDao = (MailProAppDao)container.getComponent("MailProAppDao");
    	this.hanyouMastDao = (HanyouMastDao)container.getComponent("HanyouMastDao");
	}

	/**
	 * メール受信処理
	 *
	 */
	public void run() {
		
		try {
		
			// ジョイントメールアプリ情報取得
//			List<MailProAppDto> mpaDtoList = this.mailProAppDao.selectByPop3Server( this.pop3ServerName );
			List<MailProAppDto> mpaDtoList = this.mailProAppDao.selectByCompany( this.companyCd, false );
			
			final String pop3ConnectionTimeout = 
				this.hmCommonLogic.getStrParam( null, null, "pop3.connection.timeout" );				// POP3コネクションタイムアウト
			final String pop3Timeout = this.hmCommonLogic.getStrParam( null, null, "pop3.timeout" );	// POP3タイムアウト
			final String rcvFolderName = 
				this.hmCommonLogic.getStrParam( null, null, "pop3.rcv.folder.name" );					// POP3受信フォルダ名
			final String mailEncode = this.hmCommonLogic.getStrParam( null, null, "mail.encode" );	// 文字エンコード
			
			for( MailProAppDto mpaDto : mpaDtoList ) {
				
				// POP3ポート
				final String pop3Port = 
					GrStr.isBlank( mpaDto.getPop3Port() ) == true  ? this.hmCommonLogic.getStrParam( null, null, "pop3.port" ) : mpaDto.getPop3Port();
				
				// メールBOXサイズチェック
				boolean sizeOver = this.checkMailBoxSize( mpaDto.getCompanyCd() );
				if( true == sizeOver ) {
					clog.info( "[メール受信]" + "会社コード：" + mpaDto.getCompanyCd() + "　アプリ：" + mpaDto.getMpaName() + "(" + mpaDto.getMpaNo() + ")" );
					clog.info( "メールディスクに空き容量が無い為、受信処理不可" );
					continue;
				}
//				// 10/07/06 ootsubo ext3 ディレクトリ上限対応
//				// 10/07/10 2次対応済み
//				int cnt = 
//					this.hmMailReceiver.receiptMailDataDao.selectLimitOverFolderCnt( this.companyCd, mpaDto.getMpaNo(), HmConst.EXT3_DIRECTORY_LIMIT );
//				if( HmConst.EXT3_DIRECTORY_LIMIT <= cnt ) {
//					clog.info( "[メール受信]" + "会社コード：" + mpaDto.getCompanyCd() + "　アプリ：" + mpaDto.getMpaName() + "(" + mpaDto.getMpaNo() + ")" );
//					clog.info( "格納されているメール数が上限(25,000件)に達しているフォルダが存在する為、受信処理不可。" );
//					continue;
//				}
				
				this.hmMailReceiver.popSvrInfo( 
						mpaDto, pop3Port, pop3ConnectionTimeout, pop3Timeout, 
						rcvFolderName, mailEncode);
				
				try {
					// メール受信
					this.txReceive();
					
				} catch( Exception e ) {
					// 例外が発生した場合、ログを出力して処理を継続する
					this.exceptionPrint( e );
				}
			}
			
			// ##############################################################################
			
		} catch( Exception e ) {
			
			this.exceptionPrint(e);
			
		} finally {
		
    		// スレッドの終了を親に知らせる
//    		this.hmma01691STask.delSync( this.pop3ServerName );
			this.hmma01691STask.delSync( this.companyCd );
    		
			// containerで生成したインスタンスを破棄
			this.hmMailReceiver = null;
	    	this.hmCommonLogic = null;
	    	this.companyDao = null;
	    	this.mailProAppDao = null;
	    	this.hanyouMastDao = null;
    		// コネクションプールを閉じる。
    		HmSTaskCommonLogic.closeConnectionPool( this.container );
    		// コンテナインスタンス破棄
    		this.container.destroy();
    		this.container = null;
    		
		}
	}
	
	/**
	 * メール受信
	 * @param mpaDto
	 */
	public void txReceive() throws MessagingException, IOException {
		
		this.hmMailReceiver.receiveProc();
	}
	
	/**
	 * メールBOXサイズチェック
	 * @param companyCd
	 * @param mailBoxSizeKbn
	 * @return true:サイズ超過
	 */
	public boolean checkMailBoxSize( final Integer companyCd ) throws IOException {
		
		CompanyDto comDto = 
			this.companyDao.selectById( companyCd );
		
		if( null == comDto ) {
			return true;
		}
		
		long fileSize = 0;
		CompanyDto companyDto = this.companyDao.selectById( companyCd );
		if( null != companyDto && null != companyDto.getCoMailBoxUsedSize() ) {
			fileSize = companyDto.getCoMailBoxUsedSize().longValue();
		}
		long mailBoxSizeLimit = this.getMailBoxSize( comDto.getCoMailBoxSize() ); 
		
		if( mailBoxSizeLimit < fileSize  ) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * 汎用マスタからメールBOXサイズを取得
	 * @param mailBoxSizeKbn
	 * @return
	 */
	private long getMailBoxSize( final Integer mailBoxSizeKbn ) {
		
		if( null == mailBoxSizeKbn ) {
			return 0;
		}
		
		HanyouMastDto hmDto = 
			this.hanyouMastDao.selectById(HmConst.HCD_MAIL_BOX_SIZE, String.valueOf(mailBoxSizeKbn));
		
		if( null == hmDto ) {
			return 0;
		}
		
		if( true == HmConst.MAIL_BOX_SIZE_KBN_500M.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_500M;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_1G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_1G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_1_5G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_1_5G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_2G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_2G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_2_5G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_2_5G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_3G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_3G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_5G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_5G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_10G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_10G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_15G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_15G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_20G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_20G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_25G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_25G;
		} else if( true == HmConst.MAIL_BOX_SIZE_KBN_30G.equals( hmDto.getItemCd() ) ) {
			return HmConst.MAIL_BOX_SIZE_30G;
		}
		
		return 0;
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
