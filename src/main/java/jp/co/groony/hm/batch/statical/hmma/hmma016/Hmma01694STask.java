package jp.co.groony.hm.batch.statical.hmma.hmma016;

import java.io.File;
import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTaskCommonLogic;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dao.ReceiptMailDataDao;
import jp.co.groony.hm.dao.SendMailDataDao;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.ReceiptMailDataDto;
import jp.co.groony.hm.dto.SendMailDataDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.framework.container.S2Container;
import org.seasar.framework.container.factory.S2ContainerFactory;




/**
 * メール格納ディレクトリ使用サイズ更新バッチ 子スレッド
 * ※10/12/20 ootsubo 別クラス(Hmma01697STask)に処理を移行した為、当バッチは廃止。
 * 
 * @author ootsubo
 * 
 */
public class Hmma01694STask extends Thread {

	/**
	 * Logger
	 */
    private static Logger clog = Logger.getLogger(Hmma01694STask.class);
    
    /**
	 * S2コンテナ(非Singleton)
	 */
	private S2Container container;
    
    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();
    
	/**
	 * 会社テーブルDAO
	 */
	public CompanyDao companyDao;
	
	/**
	 * メールアカウントテーブルDAO
	 */
	public MailProAppDao mailProAppDao;
	
	/**
	 * メールフォルダテーブルDAO
	 */
	public MailProFolderDao mailProFolderDao;
	
	/**
	 * 受信メールTBL DAO
	 */
	public ReceiptMailDataDao receiptMailDataDao;
	
	/**
	 * 送信メールTBL DAO
	 */
	public SendMailDataDao sendMailDataDao;
	
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	
	/**
	 * 呼び出し元親クラス
	 */
	private Hmma01690STask hmma01690STask;
	
	/**
	 * コンストラクタ
	 *
	 */
	public Hmma01694STask( Integer CompanyCd, Hmma01690STask hmma01690STask ) {
		
		// 親
		this.companyCd = CompanyCd;
		this.hmma01690STask = hmma01690STask;
		
		this.container = S2ContainerFactory.create( "jp/co/groony/hm/batch/statical/hmma/hmma016/hmma01690.dicon" );
		
    	this.companyDao = (CompanyDao)container.getComponent("CompanyDao");
    	this.mailProAppDao = (MailProAppDao)container.getComponent("MailProAppDao");
    	this.mailProFolderDao = (MailProFolderDao)container.getComponent("MailProFolderDao");
    	this.receiptMailDataDao = (ReceiptMailDataDao)container.getComponent("ReceiptMailDataDao");
    	this.sendMailDataDao = (SendMailDataDao)container.getComponent("SendMailDataDao");
	}

	/**
	 * 更新処理
	 *
	 */
	public void run() {
		
		try {
		
			// 仕様ファイルサイズ
			long fileSize = 0;
			
			List<MailProAppDto> mpaList = this.mailProAppDao.selectByCompany( this.companyCd, false );
			
			// アカウントループ
			for( MailProAppDto mpaDto : mpaList ) {
				
				List<MailProFolderDto> mpfList = this.mailProFolderDao.selectByCompanyCd( mpaDto.getMpaNo(), companyCd );
				
				// フォルダループ
				for( MailProFolderDto mpfDto : mpfList ) {
					
					try {
					
						String mailFolPath =
							hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
							File.separator +
							HmConst.COMPANY_FOLDER_NAME +
							File.separator +
							companyCd +
							File.separator +
							HmConst.MAIL_FOLDER_NAME +
							File.separator +
							mpaDto.getMpaNo() +
							File.separator +
							mpfDto.getMpfNo();
						
						// ごみ箱フォルダの場合
						boolean dustBoxFlg = false;
						if( true == HmConst.MP_STD_FOLDER_BOX.equals( mpfDto.getMpfName() ) ) {
							dustBoxFlg = true;
						}
						
						fileSize += this.getFileSize( companyCd, mailFolPath, HmConst.LUCENE_ROOT, dustBoxFlg );
						
					} catch( IOException e ) {
						clog.error( "会社コード：" + this.companyCd );
						this.exceptionPrint( e );
					}
				}
			}
			
			clog.info( "会社コード：" + companyCd + "　メール格納フォルダサイズ：" + fileSize + "byte" );
			
			try {
				this.companyDao.updateMailBoxUsedSize( this.companyCd, fileSize );
			} catch( Exception e ) {
				// 例外発生時はログ出力を行い、何もせず次の処理へ
				clog.error( "会社コード：" + this.companyCd );
				this.exceptionPrint(e);
			}
			
		} catch( Exception e ) {
			
			this.exceptionPrint( e );
			
		} finally {
			
    		// スレッドの終了を親に知らせる
    		this.hmma01690STask.delSync( this.companyCd );
    		
			// containerで生成したインスタンスを破棄
    		this.companyDao = null;
        	this.mailProAppDao = null;
        	this.mailProFolderDao = null;
        	this.receiptMailDataDao = null;
        	this.sendMailDataDao = null;
    		// コネクションプールを閉じる。
    		HmSTaskCommonLogic.closeConnectionPool( this.container );
    		// コンテナインスタンス破棄
    		this.container.destroy();
    		this.container = null;
		}
	}
	
	/**
	 * ファイルのサイズを取得
	 * (対象がディレクトリの場合はディレクトリ内のファイルサイズの合計を返す)
	 * ※ディレクトリ内のファイル数が多いと重くてあまり使えない。
	 * @param path
	 * @return
	 */
	private long getFileSize ( Integer companyCd, String path, String outDirName, boolean dustBoxFlg ) {
		
		File file = new File(path);
		
		if(!file.exists()) return 0;
		
		long totalSize = 0;
		
		String[] list = new File( path ).list();
		
		for ( int i = 0 ; i < list.length ; i++ ) {
			String fullPath = path + File.separator + list[i];
			File fi = new File( fullPath );
			if ( fi.isFile() ) {
				totalSize += fi.length();
			} else {
				if( false == fi.getName().equals( outDirName ) ) {
					
					if( true == dustBoxFlg && true == GrStr.isNumeric( list[i] ) ) {
						if( 0 <= path.indexOf( HmConst.RECV_MAIL_FOLDER_NAME ) ) {
							ReceiptMailDataDto rmdDto = this.receiptMailDataDao.selectById( companyCd, Integer.valueOf( list[i] ) );
							if( null != rmdDto && true == rmdDto.isRmdCompDelFlg() ) {
								continue;
							}
						} else if( 0 <= path.indexOf( HmConst.SEND_MAIL_FOLDER_NAME ) ) {
							SendMailDataDto smdDto = this.sendMailDataDao.selectById( companyCd, Integer.valueOf( list[i] ) );
							if( null != smdDto && true == smdDto.isSmdCompDelFlg() ) {
								continue;
							}
						}
					}
					
					totalSize += getFileSize( companyCd, path + File.separator + list[i], outDirName, dustBoxFlg );
				}
			}
		}
		
		return totalSize;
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
