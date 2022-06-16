/**
 *
 */
package jp.co.groony.hm;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.net.URLEncoder;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.List;

import javax.mail.Address;
import javax.mail.Flags;
import javax.mail.Folder;
import javax.mail.Header;
import javax.mail.Message;
import javax.mail.Message.RecipientType;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.Part;
import javax.mail.Store;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeUtility;
import javax.mail.internet.ParseException;

import org.apache.log4j.Logger;

import com.sun.mail.pop3.POP3Folder;

import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.MailProDivideConditionDao;
import jp.co.groony.hm.dao.MailProDivideDao;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dao.MailProStatDao;
import jp.co.groony.hm.dao.ReceiptMailDataDao;
import jp.co.groony.hm.dao.RmdLuceneIndexAddDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.MailProDivideConditionDto;
import jp.co.groony.hm.dto.MailProDivideDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.ReceiptMailDataDto;
import jp.co.groony.hm.dto.RmdLuceneIndexAddDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.HmKokyakuKanriGroupLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.hmma016.MailInfoDto;
import jp.co.groony.mail.AttachmentsExtractor;
import jp.co.groony.mail.GrMailReceiver;
import jp.co.groony.mail.MailUtility;
import jp.co.groony.mail.MultipartUtility;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * メール受信クラスのシステム階層スーパークラス
 * ※ジョイントメール機能での受信処理に特化しているので、他機能では使えません。
 *
 * 基本的にこのソースは編集しないで下さい。
 * @author ootsubo
 *
 */
public class HmMailReceiver extends GrMailReceiver {

	/**
	 * Logger
	 */
	private static Logger logger = Logger.getLogger(HmMailReceiver.class);

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * 顧客グループ共通ロジック
	 */
	public transient HmKokyakuKanriGroupLogic hmKokyakuKanriGroupLogic;

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public HmProp hmProp;

	/**
	 * 受信メールデータテーブルDAO
	 */
	public ReceiptMailDataDao receiptMailDataDao;

//	/**
//	 * POP3受信メールUnique_id DAO
//	 */
//	public ReceiptMailUidDao receiptMailUidDao;

	/**
	 * ジョイントメールフォルダテーブルDAO
	 */
	public MailProFolderDao mailProFolderDao;

	/**
	 * ジョイントメール振分テーブルDAO
	 */
	public MailProDivideDao mailProDivideDao;

	/**
	 * ジョイントメール振分条件テーブルDAO
	 */
	public MailProDivideConditionDao mailProDivideConditionDao;

	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 顧客グループテーブルDAO
	 */
	public KokyakuKanriGroupDao kokyakuKanriGroupDao;

	/**
	 * ジョイントメールアプリ共通DAO
	 */
	public MailProAppDao mailProAppDao;

	/**
	 * ジョイントメールアプリ状況共通DAO
	 */
	public MailProStatDao mailProStatDao;

	/**
	 * 受信メールluceneインデックス作成予定データTBL DAO
	 */
	public RmdLuceneIndexAddDao rmdLuceneIndexAddDao;

	/**
	 * ジョイントメールアプリDTO
	 */
	private MailProAppDto mpaDto;

	/**
	 * ジョイントメールフォルダDTO
	 */
	private MailProFolderDto mailProFolderDto;

	/**
	 * 受信メール番号
	 */
	private Integer rmdNo;

	/**
	 * メール情報を一意に識別するID
	 */
	private String rmdUid;

	/**
	 * 受信日時
	 */
	private Timestamp recDate;

//	/**
//	 * 画面アプリからの受信指示を示すフラグ
//	 */
//	private boolean recByAppFlg;

	/**
	 * コンストラクタ
	 * @param hmProp
	 */
	public HmMailReceiver() {
		super();

		// システム共通プロパティファイルのインスタンス生成
		this.hmProp = new HmProp();
	}

	/**
	 * POPサーバ情報設定（画面操作による手動受信時に使用）
	 * @param pop3Account
	 * @param pop3Password
	 * @param rcvFolderName
	 * @param attachfFolder
	 */
	public void popSvrInfo( MailProAppDto mpaDto ) {

//		this.smtpHost = this.hmCommonLogic.getStrParam( null, null, "smtp.address" );		// SMTPサーバアドレス
		this.smtpHost = mpaDto.getSmtpServer();
//		this.pop3Host = this.hmCommonLogic.getStrParam( null, null, "pop3.address" );		// POP3サーバアドレス
		this.pop3Host = mpaDto.getPop3Server();
		this.pop3Port = 	// POP3ポート
			GrStr.isBlank( mpaDto.getPop3Port() ) == true  ? this.hmCommonLogic.getStrParam( null, null, "pop3.port" ) : mpaDto.getPop3Port();
//		this.pop3Account = mpaDto.getMpaPop3Account(); 										// POP3アカウント
		this.pop3Account = mpaDto.getMpaAccount();
//      this.pop3Password = mpaDto.getMpaPop3Password();									// POP3パスワード
		this.pop3Password = mpaDto.getMpaPassword();
		this.pop3ConnectionTimeout =
			this.hmCommonLogic.getStrParam( null, null, "pop3.connection.timeout_man" );		// POP3コネクションタイムアウト
		this.pop3Timeout = this.hmCommonLogic.getStrParam( null, null, "pop3.timeout_man" );	// POP3タイムアウト
		this.authFlg = "true";																// 認証必要の有無
		this.debugFlg = "false";															// デバッグの有無
		this.rcvFolderName =
			this.hmCommonLogic.getStrParam( null, null, "pop3.rcv.folder.name" );			// POP3受信フォルダ名
		this.mailEncode = this.hmCommonLogic.getStrParam( null, null, "mail.encode" );	// 文字エンコード
		this.pop3sFlg = mpaDto.isPop3sFlg();
		this.mpaDto = mpaDto;
//		this.recByAppFlg = true;
	}

	/**
	 * POPサーバ情報設定（バッチによる自動受信時に使用）
	 * @param pop3Account
	 * @param pop3Password
	 * @param rcvFolderName
	 * @param attachfFolder
	 */
	public void popSvrInfo(
			MailProAppDto mpaDto, String pop3Port, String pop3ConnectionTimeout, String pop3Timeout,
			String rcvFolderName, String mailEncode ) {

		this.smtpHost = mpaDto.getSmtpServer();
		this.pop3Host = mpaDto.getPop3Server();
		this.pop3Port = pop3Port;															// POP3ポート
		this.pop3Account = mpaDto.getMpaAccount();
		this.pop3Password = mpaDto.getMpaPassword();
		this.pop3ConnectionTimeout = pop3ConnectionTimeout;									// POP3コネクションタイムアウト
		this.pop3Timeout = pop3Timeout;														// POP3タイムアウト
		this.authFlg = "true";																// 認証必要の有無
		this.debugFlg = "false";															// デバッグの有無
		this.rcvFolderName = rcvFolderName;													// POP3受信フォルダ名
		this.mailEncode = mailEncode;														// 文字エンコード
		this.pop3sFlg = mpaDto.isPop3sFlg();
		this.mpaDto = mpaDto;
	}

	/**
	 * 受信処理
	 * (オーバーライド)
	 * @throws MessagingException
	 * @throws IOException
	 */
	protected void receive( Store store )
	throws MessagingException, IOException {

        Folder folder = null;

        // 受信予定件数・受信件数
        int recTarCnt = 0;
        int recCnt = 0;

        try {
        	// 受信フォルダ取得
            try {
                folder = store.getFolder( this.rcvFolderName );
            } catch( MessagingException e ) {
            	this.exceptionPrint( e );
            	return;
//                throw e;
            }
            // 受信フォルダオープン
            try {
                folder.open( Folder.READ_WRITE );
            } catch( MessagingException e ) {
            	this.exceptionPrint( e );
            	return;
//                throw e;
            }

            // メッセージ一覧を取得
            try {
            	// メールのフォルダ内のインデックス
            	Integer folIdx = null;

               	// 未受信のメールを取得
                Message messages[] = this.receiveTarget( folder );

                // 09/09/15 ootsubo
                // 画面からの受信指示時、10件以上メールが来ている場合は受信せず、
                // バッチによる受信に任せる。かどうか考え中。
//                if( false == this.recByAppFlg && 10 <= messages.length ) {
//                }

                for( int index = 0; index < messages.length; index++ ) {

                	// メッセージ取得
                    Message message = messages[index];

                    // 09/10/22
                    if( true == message.isExpunged() ) {
                    	continue;
                    }

                    folIdx = message.getMessageNumber();

                    // 最後に受信を行った日時より以前のメールは無視する。
                    this.recDate = this.receiveDate( message );
//                    if( null != this.recDate
//                    		&& null != this.mpaDto.getMpaLatestReceive()
//                    		&& ( 0 < this.mpaDto.getMpaLatestReceive().compareTo( this.recDate )
//                    				|| 0 > GrDate.getSysTimestamp().compareTo( this.recDate ) )
//                    ) {
//                    	// 指定期間経過で削除する設定の場合は、期間経過したメールをサーバから削除する
//                    	// 09/04/03 ootsubo ↑の機能は要望が出たら実装する
//                    	continue;
//                    }

            		// 受信したメールのUIDを取得し、受信済か新規受信かを判断する
                    if( true == this.isOldMail( message, (POP3Folder)folder ) ) {
                    	// 指定期間経過で削除する設定の場合は、期間経過したメールをサーバから削除する
                    	// 09/04/03 ootsubo ↑の機能は要望が出たら実装する
                    	continue;
                    }

                    recTarCnt++;

                    try {
                    	// メッセージコンテンツ処理
                    	this.messageContentProc( message );
                    } catch( Exception e ) {
                    	logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
                    	this.exceptionPrint( e );
//                    	throw e;
                    }

                    // 受信したメッセージは削除(削除を行うかどうかはアカウントごとの設定による)
                    if( false == this.mpaDto.isSaveRecMail() || null == this.rmdUid ) {
                    	message.setFlag( Flags.Flag.DELETED, true );
                    }

                    recCnt++;
                }

                // 最後に受信したメールのUIDとフォルダ内のインデックスをアカウント情報に登録する
                this.saveLatestRecMailInfo( folder, folIdx );

            } catch( MessagingException e ) {
            	logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
            	this.exceptionPrint( e );
//                throw e;
            }
        } finally {

        	// 10/02/10 ↓いつか利用者が増えた場合、ログの量が多くなりすぎるので、その際は以下をコメントアウトする。
        	if( recCnt > 0 || recTarCnt > 0) {
	        	logger.info( "-----------------------[メール受信]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
	        	logger.info( "-----------------------受信件数：" + recCnt + "/" + recTarCnt + "件");
        	}

        	// 受信フォルダのクローズ
            if( null != folder ) {
                try {
                    // 削除マークされたメールを実際に削除
                    folder.close( true );
                } catch( MessagingException e ) {
                	this.exceptionPrint( e );
//                    throw e;
                }
            }
        }
	}

	/**
	 * 未受信のメールのリストを返す
	 * @param folder
	 * @return
	 */
	private Message[] receiveTarget( final Folder folder ) throws MessagingException {

		try {
			if( 0 == folder.getMessageCount() ) {
				return new Message[0];
			}

			if( null == this.mpaDto.getMpaLatestRecIdx() ) {
				return folder.getMessages();
			}

//			int serachStartPoint = this.mpaDto.getMpaLatestRecIdx();
//			if( folder.getMessageCount() < serachStartPoint ) {
//				serachStartPoint = folder.getMessageCount();
//			}
//
//			int recStartPoint = 1;
//			for( int i=serachStartPoint; i > 0; i-- ) {
//
//				Message message = folder.getMessage( i );
//		    	POP3Folder pFolder = (POP3Folder)folder;
//		    	String uid = pFolder.getUID( message );
//		    	if( true == uid.equals( this.mpaDto.getMpaLatestRecUid() ) ) {
//		    		recStartPoint = i;
//		    		break;
//		    	}
//			}
//
//			return folder.getMessages( recStartPoint, folder.getMessageCount() );

			// 10/12/24 ootsubo ↑の処理は途中からサーバにメールを残さない設定にすると、
			// 全メールを受信済みかどうか判断処理させてしまう為、修正。
			// DBから削除してサーバに残したメールを再び受信してしまうのを回避する為、
			// サーバに残すメールをアプリから削除した場合は、論理削除にし、DBにデータを残して受信済みの判断に使用する。
			int recStartPoint = 1;
			for( int i=folder.getMessageCount(); i > 0; i-- ) {

				Message message = folder.getMessage( i );
		    	POP3Folder pFolder = (POP3Folder)folder;
		    	String uid = pFolder.getUID( message );
		    	int cnt = this.receiptMailDataDao.selectUidCntById( this.mpaDto.getCompanyCd(), uid );
		    	int lastRec = 0;
		    	if( 0 == cnt ) {
		    		lastRec = this.mailProAppDao.selectCntByLatestRecUid( this.mpaDto.getCompanyCd(), this.mpaDto.getMpaNo(), uid );
		    	}
				if( 0 < cnt || 0 < lastRec ) {
					recStartPoint = i;
					break;
				}
			}
			return folder.getMessages( recStartPoint + 1, folder.getMessageCount() );

		} catch( Exception e ) {
			logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
			this.exceptionPrint( e );
		}



		return folder.getMessages();
	}


	/**
	 * 受信日時の取得
	 */
	private Timestamp receiveDate( Message message ) throws MessagingException {

		try {
			// ヘッダからreceived情報取得
			String[] receivedInfo = message.getHeader("Received");

	        if( null != receivedInfo && 0 < receivedInfo.length ) {
	        	String[] infos = receivedInfo[0].split(";");
//	        	String[] infos = receivedInfo[receivedInfo.length-1].split(";");
	        	if( null != infos && 1 < infos.length ) {
	        		if( null != infos && 1 < infos.length ) {
		        		String[] subinfos = infos[1].split(",");
		        		String dateInfo = subinfos[0];
		        		if( 1 < subinfos.length  ) {
		        			dateInfo = subinfos[1];
		        		}
		        		dateInfo = dateInfo.replace( "\r", "" );
		        		dateInfo = dateInfo.replace( "\n", "" );
		        		dateInfo = dateInfo.replace( "\t", "" );
		        		dateInfo = dateInfo.trim();

		        		String[] strs = dateInfo.split(" ");
		        		String day = strs[0];
		        		String month = GrDate.getMonthNumeric( strs[1] );
		        		String year = strs[2];
		        		String time = strs[3];
		        		String dateStr = year + "/" + month + "/" + day + " " + time;
		        		Timestamp ret = GrDate.strToTimestamp( dateStr, "yyyy/MM/dd HH:mm:ss");

		        		try {
			        		int timelag = 0;
			        		if( 5 <= strs.length ) {
			        			if( 6 <= strs.length
			        					&& 0 > strs[5].toLowerCase().indexOf( "(jst)" ) ) {
				        			// グリニッジ時間との誤差を取得
				        			// +の値は減算してから9時間加算する。
				        			// -の値は加算してから9時間加算する。
			        				if( true == "+".equals( strs[4].substring( 0, 1 ) ) ) {
			        					timelag = Integer.parseInt( strs[4].substring( 1 ) );
			        				} else if( true == "-".equals( strs[4].substring( 0, 1 ) ) ) {
			        					timelag = Integer.parseInt( strs[4].substring( 1 ) ) * -1;
			        				} else {
			        					timelag = Integer.parseInt( strs[4] );
			        				}
				        			timelag = timelag / -100;
				        			ret = GrDate.addHourTimestamp( ret, ( timelag + 9 ) );
			        			} else {
			        				if( true == "+".equals( strs[4].substring( 0, 1 ) ) ) {
			        					timelag = Integer.parseInt( strs[4].substring( 1 ) );
			        				} else if( true == "-".equals( strs[4].substring( 0, 1 ) ) ) {
			        					timelag = Integer.parseInt( strs[4].substring( 1 ) ) * -1;
			        				} else {
			        					timelag = Integer.parseInt( strs[4] );
			        				}
				        			timelag = timelag / -100;
				        			ret = GrDate.addHourTimestamp( ret, ( timelag + 9 ) );
			        			}
			        		}
		        		} catch( Exception e ) {
		        			logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
		        			logger.error( "-----------------------受信日時　日本時間への補正失敗。" );
		        			this.exceptionPrint( e );
		        			// 日本日時への補正に失敗した場合は、ヘッダに表記された時刻のまま判断する。
		        			dateStr = year + "/" + month + "/" + day + " " + time;
			        		ret = GrDate.strToTimestamp( dateStr, "yyyy/MM/dd HH:mm:ss");
		        		}

		        		return ret;
	        		}
	        	}
	        } else {
	        	if( null != message.getReceivedDate() ) {
	        		return GrDate.dateToTimestamp( message.getReceivedDate() );
	        	}
	        }
		} catch( Exception e ) {
			logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
			logger.error( "-----------------------メールヘッダからの受信日付取得に失敗。以下メールヘッダ" );
			logger.error( message.getHeader("Received") );
			this.exceptionPrint( e );
		}

        // 受信日時情報が取れない場合は、送信日を返す。
		// 送信日も取れない場合はAPサーバのマシン日付を返す。
        Timestamp ret = GrDate.dateToTimestamp( message.getSentDate() );
        if( null == ret ) {
        	ret = GrDate.getSysTimestamp();
        }
        return ret;
	}

	/**
	 * 受信したメールのUIDを取得し、受信済か新規受信かを判断する
	 */
	private boolean isOldMail
	( final Message message, final POP3Folder pFolder ) throws MessagingException {

			if( null == pFolder.getUID(message) ) {
				this.rmdUid = null;
			} else {
				this.rmdUid = pFolder.getUID(message);

				// 10/12/27 ootsubo receiveTarget()でデータが存在するかチェックするよう修正したので、
				// ここではチェックせず、UIDの取得のみを行う。
//				int cnt = this.receiptMailDataDao.selectUidCntById( this.mpaDto.getCompanyCd(), this.rmdUid );
//				if( 0 < cnt ) {
//					return true;
//				}
			}
			return false;
	}

	/**
	 * アカウントごとに、最後に受信したメールの情報を保持する。
	 * ※ここでのアカウント情報更新時、更新時間を更新しない為、
	 * 　ジョイントメールの設定画面で古いデータが更新される可能性があるが、
	 * 　最終受信UID・メールINDEX・時間が過去のデータに戻されても、
	 * 　受信メールデータにUIDを持っていて、そこで受信済みのメールかどうか判断できるため、
	 * 　同じメールを重複して受信してしまう問題は無い。
	 */
	private void saveLatestRecMailInfo( final Folder folder, final Integer folIdx ) throws MessagingException {

		if( 0 == folder.getMessageCount() ) {
			return;
		}

		String lastUid = null;
		Message message = folder.getMessage( folder.getMessageCount() );
    	POP3Folder pFolder = (POP3Folder)folder;
    	lastUid = pFolder.getUID( message );

    	if( null != folIdx ) {
    		// メールボックスのインデックス
    		this.mpaDto.setMpaLatestRecIdx( folIdx );
    	}
    	// UID
		this.mpaDto.setMpaLatestRecUid( this.rmdUid == null ? lastUid : this.rmdUid );
		// 最終受信時間
		this.mpaDto.setMpaLatestReceive( GrDate.getSysTimestamp() );
		try {
			// 排他かけない！
			// ここでいちいち更新時間を更新していたら、
			// アカウント設定画面でしょっちゅう排他がかけられてしまって不便。
//			this.mailProAppDao.update( this.mpaDto );
			this.mailProAppDao.updateLatestRecInfo(
					this.mpaDto.getCompanyCd(),
					this.mpaDto.getMpaNo(),
					this.mpaDto.getMpaLatestRecIdx(),
					this.mpaDto.getMpaLatestRecUid(),
					this.mpaDto.getMpaLatestReceive() );
		} catch( Exception e  ) {
			logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
			logger.error( "-----------------------最終受信情報更新処理失敗。" );
			this.exceptionPrint( e );
		}
	}

	/**
	 * メッセージコンテンツ処理(拡張)
	 * (オーバーライド)
	 * @return エラーが発生した場合は false:を返す
	 */
	protected void messageContentProcExp( Message message )
	throws MessagingException, IOException {

       	// メール送受信情報取得

		// 受信日付
		Timestamp rmdReceptDate =
			GrDate.dateToTimestamp( this.recDate );

		// 件名
		this.subjectInfo( message );
		String rmdSubject = this.getSubject();

	   	// 差出人
	   	this.fromInfo( message );
	   	String rmdFromAdd = this.getFromAdd();
	   	String rmdFromName = this.getFromName();

	   	// 本文
	   	this.bodyInfo( message );
	   	String rmdBodyText = this.getBodyText();
	   	String rmdBodyHtml = this.getBodyHtml();
	   	String bodyContentType = this.getBodyContentType();

	   	// 宛先情報取得
	   	List<String> rmdToAddList = new ArrayList<String>();					// 宛先アドレスリスト
	   	List<String> rmdToNameList = new ArrayList<String>();					// 宛先名リスト
	   	List<String> rmdToInfoList = new ArrayList<String>();					// 宛先 アドレス・名称リスト
	   	List<String> rmdCcAddList = new ArrayList<String>();					// CCアドレス
	   	List<String> rmdCcNameList = new ArrayList<String>();					// CC名
	   	List<String> rmdCcInfoList = new ArrayList<String>();					// CC アドレス・名称リスト
	   	try {
	   		Address[] addrsTo = message.getRecipients( RecipientType.TO );
		   	if( null != addrsTo ) {
			   	for( int loop = 0; loop < addrsTo.length; loop++ ) {
			   		InternetAddress addrTo = (InternetAddress)addrsTo[loop];
			   		rmdToAddList.add( addrTo.getAddress().replace( "\"", "" ) );
			   		String toPersonal = GrStr.convForSomeEncode( MailUtility.decodeText( addrTo.getPersonal() ) );
			   		rmdToNameList.add( toPersonal );
			   		rmdToInfoList.add(
			   				( GrStr.isBlank( toPersonal ) == false ? toPersonal + "【" + addrTo.getAddress().replace( "\"", "" ) + "】" : addrTo.getAddress().replace( "\"", "" )  ) );
			   	}
		   	}
	   	} catch( Exception e ) {
	   		logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
	   		logger.error( "-----------------------宛先（TO）情報取得失敗。" );
	   	}
	   	try {
		   	Address[] addrsCc = message.getRecipients( RecipientType.CC );
		   	if( null != addrsCc ) {
		   		for( int loop = 0; loop < addrsCc.length; loop++ ) {
		   			InternetAddress addCc = (InternetAddress)addrsCc[loop];
		            rmdCcAddList.add( addCc.getAddress().replace( "\"", "" ) );
		            String ccPersonal = GrStr.convForSomeEncode( MailUtility.decodeText( addCc.getPersonal() ) );
		            rmdCcNameList.add( ccPersonal );
		            rmdCcInfoList.add(
		            		( GrStr.isBlank( ccPersonal ) == false ?  ccPersonal + "【" + addCc.getAddress().replace( "\"", "" ) + "】" : addCc.getAddress().replace( "\"", "" ) ) );
		   		}
		   	}
	   	} catch( Exception e ) {
	   		logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
	   		logger.error( "-----------------------宛先（CC）情報取得失敗。" );
	   	}
	   	if( ( null == rmdToAddList || 0 == rmdToAddList.size() )
	   			&& ( null == rmdCcAddList || 0 == rmdCcAddList.size() ) ) {
	   		rmdToAddList.add( "undisclosed-recipients" );
	   		rmdToInfoList.add( "undisclosed-recipients" );
	   	}
	   	// 当然BCCの情報は取れない

	   	// メールを解析し、振分け規則に従い保存先フォルダを設定する
	   	this.mailProFolderDto =
	   		this.analyzeRecMail(
	   				rmdSubject,
	   				rmdFromAdd,
	   				rmdFromName,
	   				rmdBodyText,
	   				rmdToInfoList,
	   				rmdCcInfoList );
	   	// 10/07/10 ootsubo ext3 ディレクトリ上限対応
	   	// 蓄積対象フォルダ内のファイル数チェック
	   	if( true == GrStr.isBlank( this.mailProFolderDto.getMpfStorageRecvName() ) ) {
	   		int storageCnt =
		   		this.receiptMailDataDao.selectCntByMpf(
		   				this.mailProFolderDto.getCompanyCd(),
		   				this.mailProFolderDto.getMpaNo(),
		   				this.mailProFolderDto.getMpfNo() );

	   		if( HmConst.MPF_DIRECTORY_LIMIT <= storageCnt ) {
	   			this.mailProFolderDto.setMpfStorageRecvName( HmConst.RECV_MAIL_FOLDER_NAME + "2" );
		   		this.mailProFolderDto.setMpfStorageRecvCnt( 1 );
		   	} else {
		   		this.mailProFolderDto.setMpfStorageRecvName( HmConst.RECV_MAIL_FOLDER_NAME );
		   		this.mailProFolderDto.setMpfStorageRecvCnt( storageCnt + 1 );
		   	}
	   	} else {
	   		if( HmConst.MPF_DIRECTORY_LIMIT <= this.mailProFolderDto.getMpfStorageRecvCnt() ) {
	   			if( HmConst.RECV_MAIL_FOLDER_NAME.length() < this.mailProFolderDto.getMpfStorageRecvName().length() ) {
	   				this.mailProFolderDto.setMpfStorageRecvName(
	   						HmConst.RECV_MAIL_FOLDER_NAME + ( Integer.parseInt( this.mailProFolderDto.getMpfStorageRecvName().substring( 4 ) ) + 1 ) );
	   			} else {
	   				this.mailProFolderDto.setMpfStorageRecvName(
	   						this.mailProFolderDto.getMpfStorageRecvName() + "2" );
	   			}
		   		this.mailProFolderDto.setMpfStorageRecvCnt( 1 );
		   	} else {
		   		this.mailProFolderDto.setMpfStorageRecvCnt( this.mailProFolderDto.getMpfStorageRecvCnt() + 1 );
		   	}
	   	}
	   	this.mailProFolderDao.updateStorageInfoRecv(
	   			this.mailProFolderDto.getCompanyCd(), this.mailProFolderDto.getMpaNo(), this.mailProFolderDto.getMpfNo(),
	   			this.mailProFolderDto.getMpfStorageRecvName(), this.mailProFolderDto.getMpfStorageRecvCnt() );


		String bodyHtml = this.getBodyHtml();
	   	AttachmentsExtractor ae = new AttachmentsExtractor();
        MultipartUtility.process(message, ae);
        boolean appendFlg = false;
        for (int i = 0; i < ae.getCount(); i++) {
    		String cids[] = ae.getHeaderInfo( i, "Content-ID" );
    		String cid = null;
    		if( null != cids && 0 < cids.length ) {
    			cid = cids[0];
    			if( null != cid ) {
        			cid = cid.replace( "<", "" );
        			cid = cid.replace( ">", "" );
        			cid = "cid:" + cid;
    			}
    		}
//    		if( true == GrStr.isBlank( cid ) ) {
//    			appendFlg = true;
//    		}
    		// Gmailでは添付ファイルにもContent-IDが設定されるのでcidでは添付ファイルか判別がつかなくなったので本文中にcidがないときに添付ファイルと判断する。
    		if (GrStr.isBlank(cid) || (bodyHtml != null && bodyHtml.indexOf("\"" + cid + "\"") == -1)) {
    			appendFlg = true;
    		}
        }

      	// DB登録
        String[] dNTs = message.getHeader( "Disposition-Notification-To" );
        String dispositionNotificationTo = null;
        if( null != dNTs && 0 < dNTs.length ) {
        	dispositionNotificationTo = dNTs[0];
        }

        String messageId = null;
        try {
	        if( null != message.getHeader( "Message-Id" )[0] ) {
	        	messageId = message.getHeader( "Message-Id" )[0];
	        }
        } catch( Exception e ) {
        }

	   	ReceiptMailDataDto rmdDto =
	   		this.insertRmd( rmdReceptDate, rmdSubject, rmdFromAdd, rmdFromName, appendFlg, dispositionNotificationTo, messageId );
	   	if( null == rmdDto ) {
	   		return;
	   	}
	   	// シーケンスのカレント取得
	   	this.rmdNo = rmdDto.getRmdNo();

	   	try {
	        // メール内容をXML形式で保存
	    	MailInfoDto miDto =
	    		new MailInfoDto(
	    				GrDate.timestampToStr( rmdDto.getRmdReceptDate(), "yyyy/MM/dd HH:mm:ss" ),	// 日時
	    				rmdToInfoList,																// 宛先(TO)情報
	    				rmdToAddList,																// 宛先(TO)アドレス
	    				rmdCcInfoList,																// 宛先(CC)情報
	    				rmdCcAddList,																// 宛先(CC)アドレス
	    				null,																		// 宛先(BCC)情報
	    				null,																		// 宛先(BCC)アドレス
	    				rmdFromName,																// 差出人名
	    				rmdFromAdd,																	// 差出人アドレス
	    				rmdSubject,																	// 件名
	    				null,																		// 本文
	    				bodyContentType																// 本文部のコンテンツタイプ
	    				);
	    	this.outPutMailDataFile( miDto );
	   	} catch( Exception e ) {
	   		logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
	   		logger.error( "-----------------------メール情報格納失敗。" );
	   		this.exceptionPrint( e );
	   	}

    	// 本文部ファイル出力
	   	try {
	    	if( false == HmConst.CONTENT_TYPE_PLAIN.equals( bodyContentType ) ) {
	    		try {
		        	// htmlを出力
		        	this.outputHtml( rmdBodyHtml, message );
	    		} catch( Exception e ) {
	    			this.exceptionPrint( e );
	    			// htmlとしてのメール内容の保存に失敗した場合はtextとして保存する。
	    			bodyContentType = HmConst.CONTENT_TYPE_PLAIN;
	    		}
	    		// 本文部をtxtファイルに出力
	    		if( false == GrStr.isBlank( rmdBodyText ) ) {
	    			this.outputBodyText( rmdBodyText );
	    		}
	    	} else {
	    		// 本文部をtxtファイルに出力
	    		if( false == GrStr.isBlank( rmdBodyText ) ) {
	    			this.outputBodyText( rmdBodyText );
	    		}
	    	}
	   	} catch( Exception e ) {
	   		logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
	   		logger.error( "-----------------------本文ファイル出力失敗。" );
	   		this.exceptionPrint( e );
	   	}

	   	try {
	    	// ヘッダ情報をtxtファイルに出力
	    	this.outputAllHeadersInfo( message );
	   	} catch( Exception e ) {
	   		logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
	   		logger.error( "-----------------------ヘッダ情報ファイル出力失敗。" );
	   		this.exceptionPrint( e );
	   	}

	   	try {
	    	// luceneインデックス生成予定TBLへの登録を行う。
	    	this.insertLuceneIndexAdd( rmdDto );
	   	} catch( Exception e ) {
	   		logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
	   		logger.error( "-----------------------Luceneインデックス更新予定TBL登録失敗。" );
	   		this.exceptionPrint( e );
	   	}

	}

	/**
	 * 受信メールluceneインデックス作成予定データ登録
	 * @param rmdDto
	 */
	private void insertLuceneIndexAdd( final ReceiptMailDataDto rmdDto ) throws IOException {

		RmdLuceneIndexAddDto dto =
			this.rmdLuceneIndexAddDao.selectById( rmdDto.getCompanyCd(), rmdDto.getMpaNo(), rmdDto.getRmdNo() );
		if( null != dto ) {
			this.rmdLuceneIndexAddDao.delete( dto );
		}

		RmdLuceneIndexAddDto rliaDto = new RmdLuceneIndexAddDto();
		rliaDto.setCompanyCd( rmdDto.getCompanyCd() );
		rliaDto.setMpaNo( rmdDto.getMpaNo() );
		rliaDto.setRmdNo( rmdDto.getRmdNo() );
		rliaDto.setUpdKbn( HmConst.MAIL_LUCENE_INDEX_UPD_KBN_INS );
		rliaDto.setRegUser( "system" );
		rliaDto.setRegDate( GrDate.getSysTimestamp() );
		rliaDto.setUpdUser( "system" );
		rliaDto.setTimestamp( GrDate.getSysTimestamp() );
		// 10/07/14 ootsubo
		rliaDto.setMpfNo( rmdDto.getMpfNo() );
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
		rliaDto.setLucenePath( lucenePath );
		rliaDto.setStorageRecvName( rmdDto.getRmdStorageRecvName() );

    	this.rmdLuceneIndexAddDao.insert( rliaDto );
	}

	/**
	 * メール内容をXML形式で保存
	 * @param miDto
	 * @throws IOException
	 */
	private void outPutMailDataFile( final MailInfoDto miDto ) throws IOException {

	   	// メール情報保持xmlファイルパス
    	String filePass =
    		this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.mpaDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			this.mpaDto.getMpaNo() +
    		File.separator +
    		this.mailProFolderDto.getMpfNo() +
    		File.separator +
    		this.mailProFolderDto.getMpfStorageRecvName() +
    		File.separator +
    		this.rmdNo;

    	GrFile.makeDirectory( filePass );

		// シリアライズ
		String serFileName = filePass + File.separator + this.rmdNo + ".xml";
    	GrFile.serialize( serFileName, miDto );
	}

    /**
     * メール解析
     * 設定されている振分け規則で保存先フォルダを設定する
     * ※ 09/12/22 ootsubo 大文字・小文字を区別させないよう修正するか検討中。
     * 10/07/10 ootsubo ext3 ディレクトリ上限対応
     * @param message
     * @return
     */
    private MailProFolderDto analyzeRecMail
    ( final String rmdSubject, final String rmdFromAdd, final String rmdFromName, final String rmdBody,
    		final List<String> rmdToInfoList, final List<String> rmdCcInfoList ) {

    	List<MailProDivideDto> mpdList =
    		this.mailProDivideDao.selectByCompanyCdMpaNo( this.mpaDto.getCompanyCd(), this.mpaDto.getMpaNo() );

    	Integer mpfNo = null;
    	for( MailProDivideDto mpdDto : mpdList ) {

    		List<MailProDivideConditionDto> mpdcList =
    			this.mailProDivideConditionDao.selectOnMpd( mpdDto.getCompanyCd(), mpdDto.getMpaNo(), mpdDto.getMpdNo() );

    		for( MailProDivideConditionDto mpdcDto : mpdcList ) {

    			// 差出人
    			if( true == HmConst.MPD_COND_SENDER.equals( mpdcDto.getMpdItem() ) ) {

    				// 名前
    				if( null == rmdFromName ) {
    					continue;
    				}

    				if( -1 < rmdFromName.indexOf( mpdcDto.getMpdText() ) ) {
    					return this.selectMpfDto( mpdDto.getCompanyCd(), mpdDto.getMpaNo(), mpdDto.getMpfNo() );
    				}

       				// アドレス
    				if( null == rmdFromAdd ) {
    					continue;
    				}

    				if( -1 < rmdFromAdd.indexOf( mpdcDto.getMpdText() ) ) {
    					return this.selectMpfDto( mpdDto.getCompanyCd(), mpdDto.getMpaNo(), mpdDto.getMpfNo() );
    				}

    			// 	宛先
    			} else if( true == HmConst.MPD_COND_TO.equals( mpdcDto.getMpdItem() ) ) {

    				if( null == rmdToInfoList ) {
    					continue;
    				}

    				for( String toInfo : rmdToInfoList ) {

    					if( null == toInfo ) {
    						continue;
    					}

    					if( -1 < toInfo.indexOf( mpdcDto.getMpdText() ) ) {
    						return this.selectMpfDto( mpdDto.getCompanyCd(), mpdDto.getMpaNo(), mpdDto.getMpfNo() );
    					}
    				}

    			// 件名
    			} else if( true == HmConst.MPD_COND_SUBJECT.equals( mpdcDto.getMpdItem() ) ) {

    				if( null == rmdSubject ) {
    					continue;
    				}

    				if( -1 < rmdSubject.indexOf( mpdcDto.getMpdText() ) ) {
    					return this.selectMpfDto( mpdDto.getCompanyCd(), mpdDto.getMpaNo(), mpdDto.getMpfNo() );
					}

    			// 本文
    			} else if( true == HmConst.MPD_COND_BODY.equals( mpdcDto.getMpdItem() ) ) {

    				if( null == rmdBody ) {
    					continue;
    				}

    				if( -1 < rmdBody.indexOf( mpdcDto.getMpdText() ) ) {
    					return this.selectMpfDto( mpdDto.getCompanyCd(), mpdDto.getMpaNo(), mpdDto.getMpfNo() );
					}

    	   		// CC
    			} else if( true == HmConst.MPD_COND_CC.equals( mpdcDto.getMpdItem() ) ) {

    				if( null == rmdCcInfoList ) {
    					continue;
    				}

    				for( String ccInfo : rmdCcInfoList ) {

    					if( null == ccInfo ) {
    						continue;
    					}

    					if( -1 < ccInfo.indexOf( mpdcDto.getMpdText() ) ) {
    						return this.selectMpfDto( mpdDto.getCompanyCd(), mpdDto.getMpaNo(), mpdDto.getMpfNo() );
    					}
    				}

    			// メールグループ
    			} else if( true == HmConst.MPD_COND_MAIL_GROUP.equals( mpdcDto.getMpdItem() ) ) {

    				KokyakuDto kyaDto =
    					this.kokyakuDao.selByMailAddress( this.mpaDto.getCompanyCd(), rmdFromAdd );

    				if( null == kyaDto ) {
    					continue;
    				}

    				KokyakuKanriGroupLinkDto kyaKanriGrpLinkDto =
    					this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpLink( kyaDto.getKyaMailGrpCd(), kyaDto.getKokyakuCd() );
    				if( null != kyaKanriGrpLinkDto ) {
    					return this.selectMpfDto( mpdDto.getCompanyCd(), mpdDto.getMpaNo(), mpdDto.getMpfNo() );
    				}
    			}
    		}
    	}

    	// デフォルトは[受信]フォルダ
    	mpfNo =
    		this.mailProFolderDao.selectByMpfName(
    			this.mpaDto.getCompanyCd(),
    			this.mpaDto.getMpaNo(),
    			HmConst.MP_STD_FOLDER_REC );

    	return this.selectMpfDto( this.mpaDto.getCompanyCd(), this.mpaDto.getMpaNo(), mpfNo );
    }

    /**
     * メールフォルダ情報取得
     * @param companyCd
     * @param mpaNo
     * @param mpfNo
     * @return
     */
    private MailProFolderDto selectMpfDto( final Integer companyCd, final Integer mpaNo, final Integer mpfNo ) {

    	return this.mailProFolderDao.selectById( companyCd, mpaNo, mpfNo );
    }

    /**
     * 受信メールデータDB登録
     * @param message
     * @return
     */
    private ReceiptMailDataDto insertRmd
    ( final Timestamp rmdReceptDate, final String rmdSubject, final String rmdFromAdd, final String rmdFromName,
    		final boolean appendFlg, final String dispositionNotificationTo, final String messageId )
    throws MessagingException {

    	ReceiptMailDataDto rmdDto = new ReceiptMailDataDto();

    	int maxRmdNo =
    		this.receiptMailDataDao.selMaxRmdNo( this.mpaDto.getCompanyCd() );	// 受信メール番号
    	rmdDto.setRmdNo( maxRmdNo + 1 );

    	rmdDto.setCompanyCd( this.mpaDto.getCompanyCd() );					// 会社コード
    	rmdDto.setRmdReceptDate(
    			rmdReceptDate == null ? GrDate.getSysTimestamp() : rmdReceptDate );	// 受信日付
    	if( 950 <= rmdSubject.length() ) {
			rmdDto.setRmdSubject( rmdSubject.substring( 0, 950 ) + "..." );	// 件名
		} else {
			rmdDto.setRmdSubject( rmdSubject );
		}

    	rmdDto.setRmdFromAdd( rmdFromAdd );									// 差出人アドレス
    	if( false == GrStr.isBlank( rmdFromName ) ) {
    		rmdDto.setRmdFromName( rmdFromName );							// 差出人名
    	} else {
    		// 差出人名が取得できない場合は、代わりにアドレスを差出人名として登録
    		rmdDto.setRmdFromName( rmdFromAdd );
    	}
        rmdDto.setMpaNo( this.mpaDto.getMpaNo() );
        rmdDto.setMpsNo( null );
        rmdDto.setMpfNo( this.mailProFolderDto.getMpfNo() );
        rmdDto.setRmdStorageRecvName( this.mailProFolderDto.getMpfStorageRecvName() );
//        KokyakuDto kyaDto =
//        	this.kokyakuDao.selByMailAddress( this.mpaDto.getCompanyCd(), rmdFromAdd );
//        if( null != kyaDto ) {
//        	rmdDto.setHaUserId( kyaDto.getKyaTantouCd() );
//        } else {
//        	rmdDto.setHaUserId( null );
//        }
        rmdDto.setHaUserId( null );

        // 09/05/26 ootsubo 受信時、状況をデフォルトで[未処理]に設定する。
        Integer mpsNo =
        	this.mailProStatDao.selectByMpsName( this.mpaDto.getCompanyCd(), this.mpaDto.getMpaNo(), HmConst.MP_STD_STAT_YET );
        rmdDto.setMpsNo( mpsNo );
        rmdDto.setRmdAppendFlg( appendFlg );
        rmdDto.setRmdComment( null );
        rmdDto.setRmdDelFlg( false );
        rmdDto.setRmdEmgFlg( false );
        rmdDto.setRmdUid( this.rmdUid );
        if( null != dispositionNotificationTo ) {
        	rmdDto.setRmdConfirmOpenFlg( true );
        	rmdDto.setRmdConfirmOpenStatus( HmConst.CONFIRM_OPEN_STATUS_YET );
        	rmdDto.setRmdConfirmOpenToAddress( dispositionNotificationTo );
        }
        rmdDto.setRmdOriginalMessageId( GrStr.isBlank( messageId ) == true ? "" : messageId );
        rmdDto.setRegUser( "system" );
        rmdDto.setRegDate( GrDate.getSysTimestamp() );
        rmdDto.setUpdUser( "system" );
        rmdDto.setTimestamp( GrDate.getSysTimestamp() );

        ReceiptMailDataDto tempDto = this.receiptMailDataDao.selectById( this.mpaDto.getCompanyCd(), rmdDto.getRmdNo() );
        // 既に登録済の場合
        if( null != tempDto ) {
        	return null;
        }

		try {
			this.receiptMailDataDao.insert( rmdDto );
		} catch(RuntimeException e) {
			logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
			logger.error( "-----------------------受信メール保存（インサート）失敗。" );
			logger.error("パラメータ 受信日付(rmdReceptDate)：" + rmdReceptDate);
			logger.error("パラメータ 差出人アドレス(rmdFromAdd)：" + rmdFromAdd);
			logger.error("パラメータ 差出人名(rmdFromName)：" + rmdFromName);
			logger.error("パラメータ 添付ファイル有無フラグ(appendFlg)：" + appendFlg);
			logger.error("パラメータ 開封確認返信先アドレス(dispositionNotificationTo)：" + dispositionNotificationTo);
			logger.error("パラメータ オリジナルメッセージID(messageId)：" + messageId);
			logger.error("会社コード：" + rmdDto.getCompanyCd());
			logger.error("受信日付：" + rmdDto.getRmdReceptDate());
			logger.error("件名：" + rmdDto.getRmdSubject());
			logger.error("差出人アドレス：" + rmdDto.getRmdFromAdd());
			logger.error("差出人名：" + rmdDto.getRmdFromName());
			logger.error("メールPROアプリ番号：" + rmdDto.getMpaNo());
			logger.error("メールPRO状態番号：" + rmdDto.getMpsNo());
			logger.error("メールPROフォルダ番号：" + rmdDto.getMpfNo());
			logger.error("受信メールデータ保存先フォルダ名：" + rmdDto.getRmdStorageRecvName());
			logger.error("ユーザID：" + rmdDto.getHaUserId());
			logger.error("添付ファイル有無フラグ：" + rmdDto.isRmdAppendFlg());
			logger.error("コメント：" + rmdDto.getRmdComment());
			logger.error("削除フラグ：" + rmdDto.isRmdDelFlg());
			logger.error("緊急フラグ：" + rmdDto.isRmdEmgFlg());
			logger.error("メール情報を一意に識別するID：" + rmdDto.getRmdUid());
			logger.error("開封確認要求フラグ：" + rmdDto.isRmdConfirmOpenFlg());
			logger.error("開封確認要求処理ステータス：" + rmdDto.getRmdConfirmOpenStatus());
			logger.error("開封確認返信先アドレス：" + rmdDto.getRmdConfirmOpenToAddress());
			logger.error("オリジナルメッセージID：" + rmdDto.getRmdOriginalMessageId());
			logger.error("登録ユーザ：" + rmdDto.getRegUser());
			logger.error("登録日付：" + rmdDto.getRegDate());
			logger.error("更新ユーザ：" + rmdDto.getUpdUser());
			logger.error("更新日付：" + rmdDto.getTimestamp());
			throw e;
		}

    	return rmdDto;
    }

	/**
	 *　添付ファイルの保存処理
	 * @throws MessagingException
	 * @throws IOException
	 *  ※「public」指定は、外部公開関数としてではなく、トランザクション単位とするため。
	 */
    @Override
	public void attachmentPartProc( InputStream inputStream, String fileName, String cid )
	throws MessagingException, IOException {

		if( null != cid ) {
			cid = cid.toLowerCase();
		}

		String attachFileName = GrStr.convForSomeEncode( MimeUtility.decodeText( fileName ) );

		// 添付ファイル格納フォルダの作成
		String attachFolder = this.editAttachFolder( cid );
		if( false == GrFile.makeDirectory( attachFolder ) ){
			this.error();
		}

		// 添付ファイルの保存処理　
		// ※同名ファイルがある場合は上書きされる。(上書きさせたくない場合は、editAttachFilename()を子クラスでオーバーライドで)
		InputStream inBuffer = null;
		String attachPath = "";
		// Gmailでは添付ファイルにもContent-IDが設定されるのでcidでは添付ファイルか判別がつかなくなったのでフォルダ名で判断する。
		if(attachFolder.indexOf(File.separator + HmConst.ATTACH_FOLDER_NAME) > -1) {
			attachPath = attachFolder + File.separator + this.editAttachFilename( attachFileName );
		} else {
			if( null != this.cidKeyFileHt ) {
				attachPath = attachFolder + File.separator + this.cidKeyFileHt.get( cid );
			} else {
				attachPath = attachFolder + File.separator + cid;
			}
		}

		FileOutputStream outFile = new FileOutputStream( attachPath );
		BufferedOutputStream outBuffer = new BufferedOutputStream( outFile );
		try{
			inBuffer = new BufferedInputStream( inputStream );
			int data;
			while( true ){
				if( -1 != ( data = inBuffer.read() ) ){
					outBuffer.write( data );
				}else{
					break;
				}
			}
		} catch( Exception e ) {
			this.exceptionPrint( e );
		} finally {
			// BufferedOutputStreamのクローズ
			if( null != outBuffer ){
				outBuffer.flush();
				outBuffer.close();
			}

			// BufferedInputStreamのクローズ
			if( null != inBuffer ) {
				inBuffer.close();
			}
		}
	}

	/**
	 *　添付ファイルフォルダ編集
	 */
	protected String editAttachFolder( String cid ) throws IOException {

		String filePass = null;
		String folderName = HmConst.ATTACH_FOLDER_NAME;
//		if( false == GrStr.isBlank( cid ) ) {
//			folderName = HmConst.MAIL_HTML_IMG_FOLDER_NAME;
//		}
		String bodyHtml = this.getBodyHtml();
		// Gmailでは添付ファイルにもContent-IDが設定されるのでcidでは添付ファイルか判別がつかなくなったので本文中にcidがあるときにHTMLメールの画像と判断する。
		if (!GrStr.isBlank(cid) && bodyHtml != null && bodyHtml.indexOf("\"" + cid + "\"") > -1) {
			folderName = HmConst.MAIL_HTML_IMG_FOLDER_NAME;
		}

		try {
	    	// メール情報保持ディレクトリパス
	    	filePass =
	    		hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator  +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				this.mpaDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator  +
				this.mpaDto.getMpaNo() +
	    		File.separator +
	    		this.mailProFolderDto.getMpfNo() +
	    		File.separator +
	    		this.mailProFolderDto.getMpfStorageRecvName() +
	    		File.separator +
	    		this.rmdNo +
	    		File.separator +
	    		folderName;

		} catch( IOException e ) {
			logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
	   		logger.error( "-----------------------Luceneインデックス更新予定TBL登録失敗。" );
			this.exceptionPrint( e );
			return null;
//			throw e;
		}

		return filePass;
	}

	/**
	 *　添付ファイル名編集
	 */
	protected String editAttachFilename( String attachFileName )
	throws IOException, ParseException {

		// encode後のバイト数を50バイト(UrlEncodeかけてない生の文字列)以内に編集する。
		String retStr =
			this.getAttachFileName(
					URLEncoder.encode( GrFile.cutFileNameByByteLength( attachFileName, 50 ), "utf-8" ),
					this.attachFileNameList );
		retStr = GrStr.convForSomeEncode( MailUtility.decodeText( retStr ) );
		this.attachFileNameList.add( retStr );

		return retStr;
	}

	/**
	 * 一意の添付ファイル名を返す
	 * ※ファイル名が重複した場合は末尾に連番を振る
	 * @param fileName
	 * @return
	 */
	protected String getAttachFileName( final String fileName, final List<String> attachFileNameList )
	throws IOException {

		String extNew = GrFile.getExtention( fileName );
		String noExtNameNew = GrFile.getNoExtencionFileName( fileName );

		Integer max = null;
		for( String oldFileName : attachFileNameList ) {

			String extOld = GrFile.getExtention( oldFileName );
			String noExtNameOld = GrFile.getNoExtencionFileName( oldFileName );

			if( -1 < noExtNameOld.indexOf( noExtNameNew )
					&& extNew.equals( extOld ) ) {

				String numStr =
					noExtNameOld.substring( noExtNameNew.length() );

				if( GrStr.isBlank( numStr ) ) {
					max = 0;
					continue;
				}

				// 末尾の文字が数値以外の場合は、無視する。
				// (マイナスや少数以下も無視)
				if( true == GrStr.isMatchRegularExpression( numStr, "^[0-9]+$" ) ) {

					if( null == max || max < Integer.valueOf( numStr ) ) {
						max = Integer.valueOf( numStr );
					}
				}
			}
		}

		if( null != max ) {
			max++;
			String retName = noExtNameNew + max.toString() + "." + extNew;
			return retName;
		} else {
			return fileName;
		}
	}

	/**
	 * 本文部をtxtファイルに出力
	 * (text/plain)
	 * @param message
	 */
	private void outputBodyText( final String body )
	throws UnsupportedEncodingException, FileNotFoundException, IOException {

		String bodyTxtFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.mpaDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			this.mpaDto.getMpaNo() +
    		File.separator +
    		this.mailProFolderDto.getMpfNo() +
    		File.separator +
    		this.mailProFolderDto.getMpfStorageRecvName() +
    		File.separator +
    		this.rmdNo +
    		File.separator +
    		this.rmdNo + ".txt";

		Writer fw = new OutputStreamWriter( new FileOutputStream( bodyTxtFilePath ), "utf-8" );

	    fw.write( body );
		fw.close();
	}

	/**
	 * html編集
	 * ・scriptタグの除去
	 * ・charsetの設定(utf-8)
	 * @param str
	 * @return
	 */
	private String htmlEdit( final String str, final Message message ) throws IOException {

		if( true == GrStr.isBlank( str ) ) {
			return str;
		}

		String ret = "";
		String[] lines = str.split("\r\n");
		boolean afterBodyFlg = false;
		int scriptFlg = 0;

		// htmlソース1行毎にループ
		for( String line : lines ) {

			// scriptタグ内の記述の場合
			if( 1 == scriptFlg ) {
				int idx = line.toLowerCase().indexOf( "</script>" );
				if( 0 <= idx ) {
					// タグが閉じられていたらscript内記述フラグを降ろす
					scriptFlg = 0;

					if( ( idx + 9 ) <= line.length() ) {
						ret += line.substring( idx + 9 ) + "\r\n";
					}
				}
				continue;
			}

			// bodyタグ以降の記述の場合
			if( true == afterBodyFlg ) {

				// scriptタグの開始と終了を判断する
				int tempFlg = this.scriptTagMatch( line.toLowerCase() );
				if( -1 < tempFlg ) {
					scriptFlg = tempFlg;
					continue;
				}

				ret += line + "\r\n";
				continue;
			}

			String temp = line;

			// scriptタグの開始と終了を判断する
			int tempFlg = this.scriptTagMatch( temp.toLowerCase() );
			if( -1 < tempFlg ) {
				scriptFlg = tempFlg;
				continue;
			}

			// <body>以降は<meta>タグは存在しないものとして処理する
			int bodySta = temp.toLowerCase().indexOf( "<body>" );
			if( 0 <= bodySta ) {
				afterBodyFlg = true;
			}

			// charsetをutf-8に設定
			if( 0 <= temp.toLowerCase().indexOf( "<meta http-equiv=\"content-type\" content=\"text/html; charset=" ) ) {
				int sta = temp.toLowerCase().indexOf( "<meta http-equiv=\"content-type\" content=\"text/html; charset=" );
				int end = temp.indexOf( ">", sta );
				String front = "";
				if( 0 < sta ) {
					front = temp.substring( 0, sta );
				}
				String rear = "";
				if( sta < end ) {
					rear = temp.substring( end+1 );
				}
				ret += front + "<meta http-equiv=\"Content-Type\" content=\"text/html; charset=utf-8\">" + rear + "\r\n";
				afterBodyFlg = true;
			} else if( 0 <= temp.toLowerCase().indexOf( "<meta content=\"text/html; charset=" ) ) {
				int sta = temp.toLowerCase().indexOf( "<meta content=\"text/html; charset=" );
				int end = temp.indexOf( ">", sta );
				String front = "";
				if( 0 < sta ) {
					front = temp.substring( 0, sta );
				}
				String rear = "";
				if( sta < end ) {
					rear = temp.substring( end+1 );
				}
				ret += front + "<meta http-equiv=\"Content-Type\" content=\"text/html; charset=utf-8\">"  + rear + "\r\n";
				afterBodyFlg = true;
			} else {
				ret += line + "\r\n";
			}
		}

		// html埋め込み画像処理
		try {
			String imageFilePath =
				HmConst.COMPANY_FOLDER_NAME +
				"/" +
				this.mpaDto.getCompanyCd() +
				"/" +
				HmConst.MAIL_FOLDER_NAME +
				"/" +
				this.mpaDto.getMpaNo() +
				"/" +
				this.mailProFolderDto.getMpfNo() +
	    		"/" +
	    		this.mailProFolderDto.getMpfStorageRecvName() +
	    		"/" +
	    		this.rmdNo +
	    		"/" +
	    		HmConst.MAIL_HTML_IMG_FOLDER_NAME;

			// 09/11/09 Content-ID画像を設定
			int imgTagIdx = 0;
			int cidIdx = 0;
			int endIdx = 0;
			Hashtable<String, String> fileKeyCidHt = new Hashtable<String, String>();
			while( -1 < endIdx ) {
				imgTagIdx = ret.indexOf( "<img", endIdx );
				if( 0 > imgTagIdx ) {
					break;
				}
				cidIdx = ret.indexOf( "cid:", imgTagIdx );
				if( 0 > cidIdx ) {
					break;
				}
				endIdx = ret.indexOf( "\"", cidIdx );
				if( 0 > endIdx ) {
					break;
				}

				// 10/07/23 ootsubo 大小文字の区別注意
				final String cid = ret.substring( cidIdx, endIdx );
				final String cidLowerCase = cid.toLowerCase();

				// Content-IDからファイル名を取得
				String fileName = "";
				try {
					fileName = getCIDFileName( message, cidLowerCase );
					if( false == GrStr.isBlank( fileName ) ) {
						fileName = fileName.replace( "\"", "" );
					} else {
						fileName = cidLowerCase;
					}
				} catch( Exception e ) {
					continue;
				}
				// ファイル名の重複を防止する。
				// ※同じ画像が二つ張られている場合、CIDも同じ場合がある。
				if( null == this.cidKeyFileHt ) {
					this.cidKeyFileHt = new Hashtable<String, String>();
				}
				if( null == this.cidKeyFileHt.get( cidLowerCase ) ) {
					fileName = this.getPrimaryFileName( fileName, fileKeyCidHt );
				}
				fileKeyCidHt.put( fileName, cidLowerCase );
				if( null == this.cidKeyFileHt.get( cidLowerCase ) ) {
					this.cidKeyFileHt.put( cidLowerCase, fileName );
				}

				String imagePath =
					"hmma01633.html" +
					"?printType=" + HmConst.PRINT_TYPE_BINARY +
					"&dataPath=" + imageFilePath + "/" + fileName;

				ret = ret.substring( 0, imgTagIdx ) + ret.substring( imgTagIdx, endIdx+1 ).replace( cid, imagePath ) + ret.substring( endIdx+1 );
			}
		} catch( Exception e ) {
			// CID画像の設定に失敗した場合は、×で表示。
			// 画像そのものは保持するので、何らかの対応が可。
			logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
	   		logger.error( "-----------------------html埋め込み画像処理失敗。" );
			this.exceptionPrint( e );
		}

		return ret;
	}

	/**
	 * 一意となるファイル名を返す
	 * @param descFileName
	 * @return
	 * @throws IOException
	 */
	private String getPrimaryFileName( final String descFileName, final Hashtable<String, String> fileKeyCidHt ) throws IOException {

		String fileName = GrFile.getNoExtencionFileName( descFileName );
		String fileExt = GrFile.getExtention( descFileName );
		String srcFileName = descFileName;
		// 既に同名のファイルが存在する場合は別名でアップロードする。
		int idx = 1;
		while( null != fileKeyCidHt.get( srcFileName ) ) {
			srcFileName = fileName + "_" + String.valueOf( idx ) + "." + fileExt;
			idx++;
		}

		return srcFileName;
	}

	/**
	 * CIDに紐づくファイル名を取得
	 * @param part
	 * @param handler
	 * @return
	 * @throws MessagingException
	 * @throws IOException
	 */
	public String getCIDFileName( Part part, final String cid ) throws Exception {
		Multipart mp;
		if (part.isMimeType("multipart/*")) {
			mp = (Multipart)part.getContent();
		} else {
			return null;
		}
	    try {
	        for (int i = 0; i < mp.getCount(); i++) {
	        	String cids[] = mp.getBodyPart(i).getHeader( "Content-ID" );
	        	if( null != cids && 0 < cids.length ) {
	        		String cidName = cids[0].replace( "<", "" );
	        		cidName = cidName.replace( ">", "" );
	        		cidName = cidName.toLowerCase();
	        		if( true == cid.replace( "cid:", "" ).equals( cidName ) ) {
	        			String cType[] = mp.getBodyPart(i).getHeader( "Content-Type" );
	        			if( null != cType && 0 < cType.length ) {
	        				String temp = cType[0];
	        				String retFileName = temp.substring( temp.indexOf( "name=" )+5 );
	        				return retFileName;
	        			} else {
	        				return null;
	        			}
	        		} else {
	        			String ret = getCIDFileName( mp.getBodyPart(i), cid );
	        			if( false == GrStr.isBlank( ret ) ) {
	        				return ret;
	        			}
	        		}
	        	} else {
        			String ret = getCIDFileName( mp.getBodyPart(i), cid );
        			if( false == GrStr.isBlank( ret ) ) {
        				return ret;
        			}
        		}
	        }
	    } catch( Exception e ) {
	    	logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
	   		logger.error( "-----------------------CIDに紐づくファイル名の取得失敗。" );
	    	this.exceptionPrint( e );
	    	return cid;
	    }
 	    return null;
	}

	/**
	 * scriptタグの開始と終了を判断する
	 * @param str
	 * @return
	 */
	private int scriptTagMatch( final String str ) {

		// scriptタグが開始された場合
		if( 0 <= str.indexOf( "<script" ) ) {
			// 同じ行でタグが閉じれていた場合はscript内記述フラグを降ろす
			if( ( 0 <= str.indexOf( "/>" ) )
					|| ( 0 <= str.indexOf( "</script>" ) ) ) {
				return 0;
			} else {
				// 次の行までscriptの記述が続いている場合
				return 1;
			}
		}

		return -1;
	}

	/**
	 * htmlファイルを出力
	 * (text/html)
	 * @param message
	 */
	private void outputHtml( final String body, final Message message )
	throws UnsupportedEncodingException, FileNotFoundException, IOException {

		String bodyHtmlFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.mpaDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			this.mpaDto.getMpaNo() +
    		File.separator +
    		this.mailProFolderDto.getMpfNo() +
    		File.separator +
    		this.mailProFolderDto.getMpfStorageRecvName() +
    		File.separator +
    		this.rmdNo +
    		File.separator +
    		this.rmdNo + ".html";

		Writer fw = new OutputStreamWriter( new FileOutputStream( bodyHtmlFilePath ), "utf-8" );

	    fw.write( this.htmlEdit( body, message ) );
		fw.close();
	}

	/**
	 * ヘッダ情報をtxtファイルに出力
	 * @param message
	 */
	private void outputAllHeadersInfo( Message message )
	throws MessagingException, UnsupportedEncodingException, FileNotFoundException, IOException {

		String headerFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.mpaDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			this.mpaDto.getMpaNo() +
    		File.separator +
    		this.mailProFolderDto.getMpfNo() +
    		File.separator +
    		this.mailProFolderDto.getMpfStorageRecvName() +
    		File.separator +
    		this.rmdNo +
    		File.separator +
    		HmConst.RECV_MAIL_HEADER_FILE_NAME + this.rmdNo + ".txt";

		Enumeration allHeaders = message.getAllHeaders();
		String headerInfo = "";
		Writer fw = new OutputStreamWriter( new FileOutputStream( headerFilePath ), "UTF-8" );
	    while( allHeaders.hasMoreElements() ) {
	      Header header = (Header)allHeaders.nextElement();
	      headerInfo += header.getName() + " : " + header.getValue() + "\n";
	    }

	    fw.write( headerInfo );
		fw.close();
	}

	/**
	 * エラーメッセージ表示
	 * @throws
	 *
	 */
	protected void error() {
		logger.error( "#####添付ファイル格納ディレクトリを作成出来ませんでした。#####" );
   		logger.error( "会社コード：" + this.mpaDto.getCompanyCd() );
   		logger.error( "アプリコード：" + this.mpaDto.getMpaNo() );
   		logger.error( "UID：" + this.rmdUid );
   		logger.error( "######################################################################" );
//		throw new SRuntimeException("Eapp0001");
	}

	/**
	 * エラーメッセージ表示
	 * @throws
	 *
	 */
	protected void error(Exception e) {
		this.exceptionPrint( e );
//		Object[] args = { e.getMessage() };
//		throw new SRuntimeException("Eapp0011",args);
	}

	/**
	 *　メッセージコンテンツ処理（Multipart以外）
	 *  ※業務子クラスで実装する。
	 */
	protected void mesContentNonMultiProc( Object objContent )
	throws MessagingException, IOException {

		// 業務子クラスで実装する。

	}


	/**
	 *　"text/plain"PARTの処理
	 *  ※業務子クラスで実装する。
	 */
	protected void textplainPartProc( Part part ) throws MessagingException, IOException {

//        logger.info("メール本文(添付ファイル付) [" + part.getContent().toString() + "]");

        // 業務子クラスで実装する。

	}

	/**
	 *　その他PARTの処理
	 *  ※業務子クラスで実装する。
	 */
	protected void otherPartProc( Part part ) throws MessagingException, IOException {

        // 業務子クラスで実装する。

	}

    /**
     * 例外ログ出力
     */
    protected void exceptionPrint( Exception e ){
    	logger.error("############################################################");
    	logger.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
        	logger.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        logger.error("############################################################");
    }

    /**
     * 例外ログ出力
     */
    protected void exceptionPrint(){
    	if( null != this.mpaDto ) {
    		logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
    	}
    }

    /**
     * 例外ログ出力(差出人名取得時エラー)
     */
    protected void exceptionPrintErrorGetFrom( Exception e ){
   		logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
   		logger.error( "-----------------------ヘッダからの差出人名取得に失敗。" );
    	this.exceptionPrint( e );
    }

    /**
     * 例外ログ出力(件名取得時エラー)
     */
    protected void exceptionPrintErrorGetSubject( Exception e ){
		logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
		logger.error( "-----------------------ヘッダからのsubject取得に失敗。" );
		this.exceptionPrint( e );
		logger.error( "-----------------------javax.mail.Message.getSubject()によりsubject取得。" );
    }

    /**
     * 例外ログ出力(本文取得時エラー)
     */
    protected void exceptionPrintErrorGetBody( Exception e ){
    	logger.error( "-----------------------[エラー]" + "会社コード：" + this.mpaDto.getCompanyCd() + "　アプリ：" + this.mpaDto.getMpaName() + "(" + this.mpaDto.getMpaNo() + ")" );
   		logger.error( "-----------------------本文取得処理に失敗。" );
   		this.exceptionPrint( e );
    }
}
