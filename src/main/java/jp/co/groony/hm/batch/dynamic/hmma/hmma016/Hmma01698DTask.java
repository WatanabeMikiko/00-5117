package jp.co.groony.hm.batch.dynamic.hmma.hmma016;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.List;

import javax.mail.Address;
import javax.mail.Header;
import javax.mail.Message;
import javax.mail.Message.RecipientType;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.Part;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeUtility;
import javax.mail.internet.ParseException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.MailBccDao;
import jp.co.groony.hm.dao.MailCcDao;
import jp.co.groony.hm.dao.MailDataTransitionDao;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dao.MailToDao;
import jp.co.groony.hm.dao.ReceiptMailDataDao;
import jp.co.groony.hm.dao.RmdLuceneIndexAddDao;
import jp.co.groony.hm.dao.SendMailDataDao;
import jp.co.groony.hm.dao.SmdLuceneIndexAddDao;
import jp.co.groony.hm.dto.MailBccDto;
import jp.co.groony.hm.dto.MailCcDto;
import jp.co.groony.hm.dto.MailDataTransitionDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailToDto;
import jp.co.groony.hm.dto.ReceiptMailDataDto;
import jp.co.groony.hm.dto.RmdLuceneIndexAddDto;
import jp.co.groony.hm.dto.SendMailDataDto;
import jp.co.groony.hm.dto.SmdLuceneIndexAddDto;
import jp.co.groony.hm.logic.HmMailDataIOLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.hmma016.MailInfoDto;
import jp.co.groony.mail.AttachmentsExtractor;
import jp.co.groony.mail.FirstPlainPartExtractor;
import jp.co.groony.mail.MailUtility;
import jp.co.groony.mail.MultipartUtility;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;

import au.com.bytecode.opencsv.CSVReader;


/**
 * メールデータインポートタスク(EML)
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author ootsubo
*/
public class Hmma01698DTask extends HmDTask{

	/**
	 * 設定項目判断値(受信)
	 */
	private final String RECEIVE_DATA = "1";
	
	/**
	 * アドレスの取得に失敗した際の登録アドレス固定文言
	 */
	private static final String NO_ADDRESS_DEFAULT_STR = "no address";

	/**
	 * 差出人名の取得に失敗した際の登録差出人名の固定文言
	 */
	private static final String NO_FROMNAME_DEFAULT_STR = "no name";

	/**
	 * 子クラス用のロガー
	 */
    private static Logger clog = Logger.getLogger(Hmma01698DTask.class);

    /**
     * 処理結果ファイルのライター
     */
	private BufferedWriter resultWriter;

    /**
     * 会社コード（パラメータ）
     */
    private Integer pCompanyCd;

    /**
     * 文字コード（パラメータ）
     */
    private String pImpCharset;

    /**
     * メール種類（パラメータ）
     */
    private String pImpMailFormat;

    /**
     * アプリ番号（パラメータ）
     */
    private Integer pImpMpaNo;

    /**
     * フォルダ番号（パラメータ）
     */
    private Integer pImpMpfNo;

    /**
     * ファイル名（パラメータ）
     */
    private String pImpFileName;

    /**
     * インポートデータファイル形式（パラメータ）
     */
    private String pImpDataFormat;

    /**
     * 状況番号（パラメータ）
     */
    private Integer pImpMpsNo;

    /**
     * インポートエラー有無
     */
	private boolean importErrFlg;

    /**
     * キャンセル有無
     */
	private boolean cancelFlg;

	/**
	 * 予期しない例外有無
	 */
	private boolean exceptionFlg;

	/**
	 * メールデータ移行管理TBL DAO
	 */
	private MailDataTransitionDao mailDataTransitionDao;

	/**
	 * メールデータインポート・エクスポートに関する共通ロジック
	 */
	private HmMailDataIOLogic hmMailDataIOLogic;

	/**
	 * 受信メールデータTBL DAO
	 */
	private ReceiptMailDataDao receiptMailDataDao;

	/**
	 * 送信メールデータTBL DAO
	 */
	private SendMailDataDao sendMailDataDao;

	/**
	 * 宛先(TO)TBL DAO
	 */
	private MailToDao mailToDao;

	/**
	 * 宛先(CC)TBL DAO
	 */
	private MailCcDao mailCcDao;

	/**
	 * 宛先(BCC)TBL DAO
	 */
	private MailBccDao mailBccDao;

	/**
	 * ジョイントメールフォルダTBL DAO
	 */
	private MailProFolderDao mailProFolderDao;

	/**
	 * 受信メールluceneインデックス更新予定データTBL DAO
	 */
	private RmdLuceneIndexAddDao rmdLuceneIndexAddDao;

	/**
	 * 送信メールluceneインデックス更新予定データTBL DAO
	 */
	private SmdLuceneIndexAddDao smdLuceneIndexAddDao;

	/**
	 * 添付ファイル名リスト
	 * @return
	 */
	private List<String> attachFileNameList;

	/**
	 * CIDとそれに紐付くファイル名格納ハッシュテーブル
	 */
	private Hashtable<String, String> cidKeyFileHt;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 */
	public Hmma01698DTask(String name) {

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
	public boolean executeTask() throws Exception{

		clog.info("[executeTask]メールデータインポートタスクを開始します。---------------------------------------------");

		// 初期化
		this.cancelFlg = false;
		this.exceptionFlg = false;
		this.importErrFlg = false;

		// カウンタ
		int allcnt = 0;		//インポート予定件数
		int endcnt = 0;		//処理済み件数（正常、エラー含むトータル処理件数）
		int errcnt = 0;		//処理エラー件数

		CSVReader csvReader = null;
		List<ImportMailDataDto> mailDataList = null;
		try {
			// タスク初期処理
			if( true == this.initProc() ) {

				if( true == GrStr.isBlank( this.pImpDataFormat ) ) {
					// 入力データファイル形式を指定していない場合
					// emlの場合
					mailDataList = this.analyzeEml( this.hmMailDataIOLogic.getImportFilePath( this.pCompanyCd, this.pImpFileName ) );
				} else if( true == HmConst.IMPORT_DATA_OUT_FORMAT_EML.equals( this.pImpDataFormat ) ) {
					// emlの場合
					mailDataList = this.analyzeEml( this.hmMailDataIOLogic.getImportFilePath( this.pCompanyCd, this.pImpFileName ) );
				}

				// インポートファイル数を取得
				allcnt = mailDataList == null ? 0 : mailDataList.size();

				writeResultFile( "インポート予定件数 = " + String.valueOf( allcnt ) + "件" );
				this.mailDataTransitionDao.updateImportAllcnt(
						this.pCompanyCd,
						Integer.valueOf(allcnt),
						HmConst.BATCH_SYSTEM_USERID );

				if( null == mailDataList ) {
					return true;
				}

				//////////////////////////////////////////////////////////////
				// インポートループ
				//////////////////////////////////////////////////////////////
		    	int end = 0;
				// 10/07/10 ootsubo ext3 ディレクトリ上限対応
				// フォルダ情報取得
		    	ImportMailDataDto tempMailDataDto = this.settingStorageFolderInfo();
		    	String storageFolderName = tempMailDataDto.getStorageFolderName();
		    	Integer storageFolderCnt = tempMailDataDto.getStorageFolderCnt();
				for( ImportMailDataDto importMailDataDto : mailDataList ) {
					importMailDataDto.setStorageFolderName( storageFolderName );
					importMailDataDto.setStorageFolderCnt( storageFolderCnt );

					if( end > 0 ) {
						break;
					}

					try {
						String valiMessage;

						// データ処理
						if( null != ( valiMessage = this.validateData( importMailDataDto ) ) ) {
			        		writeResultFile( "データエラーのためインポートしません[" + importMailDataDto.getFileName() + "]" + valiMessage );
							this.importErrFlg = true;
							errcnt += 1;
							continue;
						}

						// 1ファイルずつ処理
						this.messageContentProc( importMailDataDto );

						// 10/07/10 ootsubo ext3 ディレクトリ上限対応
						if( HmConst.MPF_DIRECTORY_LIMIT <= importMailDataDto.getStorageFolderCnt() ) {
							if( 4 < importMailDataDto.getStorageFolderName().length() ) {
				   				importMailDataDto.setStorageFolderName(
				   						storageFolderName.substring( 0, 4 ) + ( Integer.parseInt( importMailDataDto.getStorageFolderName().substring( 4 ) ) + 1 ) );
				   			} else {
				   				importMailDataDto.setStorageFolderName(
				   						importMailDataDto.getStorageFolderName() + "2" );
				   			}
				   			importMailDataDto.setStorageFolderCnt( 1 );
						} else {
							importMailDataDto.setStorageFolderCnt( importMailDataDto.getStorageFolderCnt() + 1 );
						}
						storageFolderName = importMailDataDto.getStorageFolderName();
						storageFolderCnt = importMailDataDto.getStorageFolderCnt();

		        	} catch( NotSingleRowUpdatedRuntimeException e ) {
						this.exceptionPrint( e );
						this.importErrFlg = true;
						errcnt += 1;
						clog.error("[executeTask]インポート処理で排他制御エラー[" + importMailDataDto.getFileName() + "]");
						writeResultFile("インポート処理で排他制御エラー[" + importMailDataDto.getFileName() + "]");
		        		continue;
		        	} catch( Exception e ) {
						this.exceptionPrint( e );
						this.importErrFlg = true;
						errcnt += 1;
						clog.error("[executeTask]インポート処理で予期しない例外発生[" + importMailDataDto.getFileName() + "]");
						writeResultFile("インポート処理で予期しない例外発生[" + importMailDataDto.getFileName() + "]");
		        		continue;
		        	} finally {
		        		endcnt++;
			        	if( ( 0 != endcnt && 0 == endcnt%100 ) || ( allcnt == endcnt ) ) {
				        	// 進捗を更新
			        		this.updImportProgress( allcnt, endcnt, errcnt );
			        		writeResultFile("インポート中 ： " + String.valueOf(endcnt) + "件完了（内" + String.valueOf(errcnt) + "件エラー）");
			        	}
		        	}
				}

				// 10/07/10 ootsubo ext3 ディレクトリ上限対応
				// フォルダ情報更新
				this.updateStorageFolderInfo( storageFolderName, storageFolderCnt-1 );

			} else {
				this.cancelFlg = true;
			}

		} catch( Exception e ) {
			this.exceptionPrint( e );
			clog.error("[executeTask]予期しない例外発生[会社CD=" + this.pCompanyCd + "]");
			this.exceptionFlg = true;

		} finally {

			try {
				//タスク終了処理
				this.endProc();
			} catch( Exception e ) {
				this.exceptionPrint( e );
				clog.error("[executeTask]タスク終了処理で例外発生[会社CD=" + this.pCompanyCd + "]");
				this.exceptionFlg = true;
			}

			if( this.exceptionFlg ) {
				writeResultFile("メールデータインポート処理完了（予期しない例外）");
				clog.error("[executeTask]メールデータインポートタスクを終了します。（予期しない例外）--------------------------");
			} else if( this.cancelFlg ) {
				writeResultFile("メールデータインポート処理完了（キャンセル）");
				clog.warn("[executeTask]メールデータインポートタスクを終了します。（キャンセル）-------------------------------");
			} else if( this.importErrFlg ) {
				writeResultFile("メールデータインポート処理完了（エラーあり）");
				clog.warn("[executeTask]メールデータインポートタスクを終了します。（エラーあり）---------------------------");
			} else {
				writeResultFile("メールデータインポート処理完了（正常）");
				clog.info("[executeTask]メールデータインポートタスクを終了します。（正常）-------------------------------------");
			}

			if( null != csvReader ) {
				// インポートCSVファイルのクローズ
				csvReader.close();
			}
			if( null != this.resultWriter ) {
				// 処理結果ファイルのクローズ
				this.resultWriter.close();
			}
		}

		return true;
	}

	/**
	 * メール格納対象のフォルダ情報を設定する
	 * 10/07/10 ootsubo ext3 ディレクトリ上限対応
	 *
	 */
	private ImportMailDataDto settingStorageFolderInfo() {

		ImportMailDataDto importMailDataDto = new ImportMailDataDto();

		MailProFolderDto mailProFolderDto = this.mailProFolderDao.selectById( this.pCompanyCd, this.pImpMpaNo, this.pImpMpfNo );

		if( true == RECEIVE_DATA.equals( this.pImpMailFormat ) ) {
			if( true == GrStr.isBlank( mailProFolderDto.getMpfStorageRecvName() ) ) {

				int storageCnt =
			   		this.receiptMailDataDao.selectCntByMpf(
			   				mailProFolderDto.getCompanyCd(),
			   				mailProFolderDto.getMpaNo(),
			   				mailProFolderDto.getMpfNo() );

		   		if( HmConst.MPF_DIRECTORY_LIMIT <= storageCnt ) {
		   			importMailDataDto.setStorageFolderName( HmConst.RECV_MAIL_FOLDER_NAME + "2" );
		   			importMailDataDto.setStorageFolderCnt( 1 );
			   	} else {
			   		importMailDataDto.setStorageFolderName( HmConst.RECV_MAIL_FOLDER_NAME );
			   		importMailDataDto.setStorageFolderCnt( storageCnt + 1 );
			   	}

			} else {

				if( HmConst.MPF_DIRECTORY_LIMIT <= mailProFolderDto.getMpfStorageRecvCnt() ) {
		   			if( HmConst.RECV_MAIL_FOLDER_NAME.length() < mailProFolderDto.getMpfStorageRecvName().length() ) {
		   				importMailDataDto.setStorageFolderName(
		   						HmConst.RECV_MAIL_FOLDER_NAME + ( Integer.parseInt( mailProFolderDto.getMpfStorageRecvName().substring( 4 ) ) + 1 ) );
		   			} else {
		   				importMailDataDto.setStorageFolderName(
		   						mailProFolderDto.getMpfStorageRecvName() + "2" );
		   			}
		   			importMailDataDto.setStorageFolderCnt( 1 );
			   	} else {
			   		importMailDataDto.setStorageFolderName( mailProFolderDto.getMpfStorageRecvName() );
			   		importMailDataDto.setStorageFolderCnt( mailProFolderDto.getMpfStorageRecvCnt() + 1 );
			   	}
			}

		} else {

			if( true == GrStr.isBlank( mailProFolderDto.getMpfStorageSendName() ) ) {
		   		int storageCnt =
			   		this.sendMailDataDao.selectCntByMpf(
			   				mailProFolderDto.getCompanyCd(),
			   				mailProFolderDto.getMpaNo(),
			   				mailProFolderDto.getMpfNo() );

		   		if( HmConst.MPF_DIRECTORY_LIMIT <= storageCnt ) {
		   			importMailDataDto.setStorageFolderName( HmConst.SEND_MAIL_FOLDER_NAME + "2" );
		   			importMailDataDto.setStorageFolderCnt( 1 );
			   	} else {
			   		importMailDataDto.setStorageFolderName( HmConst.SEND_MAIL_FOLDER_NAME );
			   		importMailDataDto.setStorageFolderCnt( storageCnt + 1 );
			   	}
		   	} else {
		   		if( HmConst.MPF_DIRECTORY_LIMIT <= mailProFolderDto.getMpfStorageSendCnt() ) {
		   			if( HmConst.SEND_MAIL_FOLDER_NAME.length() < mailProFolderDto.getMpfStorageSendName().length() ) {
		   				importMailDataDto.setStorageFolderName(
		   						HmConst.SEND_MAIL_FOLDER_NAME + ( Integer.parseInt( mailProFolderDto.getMpfStorageSendName().substring( 4 ) ) + 1 ) );
		   			} else {
		   				importMailDataDto.setStorageFolderName(
		   						mailProFolderDto.getMpfStorageSendName() + "2" );
		   			}
		   			importMailDataDto.setStorageFolderCnt( 1 );
			   	} else {
			   		importMailDataDto.setStorageFolderName( mailProFolderDto.getMpfStorageSendName() );
			   		importMailDataDto.setStorageFolderCnt( mailProFolderDto.getMpfStorageSendCnt() + 1 );
			   	}
		   	}
		}

		return importMailDataDto;
	}

	/**
	 * メール格納対象のフォルダ情報の更新
	 * 10/07/10 ootsubo ext3 ディレクトリ上限対応
	 *
	 */
	private void updateStorageFolderInfo( final String storageFolderName, final Integer storageFolderCnt ) {

		if( true == RECEIVE_DATA.equals( this.pImpMailFormat ) ) {
		   	this.mailProFolderDao.updateStorageInfoRecv(
		   			this.pCompanyCd, this.pImpMpaNo, this.pImpMpfNo,
		   			storageFolderName, storageFolderCnt );
		} else {
			this.mailProFolderDao.updateStorageInfoSend(
					this.pCompanyCd, this.pImpMpaNo, this.pImpMpfNo,
					storageFolderName, storageFolderCnt );
		}
	}

	/**
	 * emlファイル解析
	 * @return
	 */
	private List<ImportMailDataDto> analyzeEml( final String filePath ) throws IOException, MessagingException {

		// ZIPファイルを展開
		String outDir = filePath;
		int idx = outDir.lastIndexOf( File.separator );
		outDir = outDir.substring( 0, idx+1 );
		String tenkaiDir = outDir + GrFile.getNoExtencionFileName( filePath );
		GrFile.unZip( filePath, outDir );

		List<ImportMailDataDto> ret = new ArrayList<ImportMailDataDto>();

		String[] list = new File( tenkaiDir ).list();
		for( String fileName : list ) {

			// emlファイル以外は無視
			if( false == GrFile.isParamExtensionFile( fileName, "[eE][mM][lL]" ) ) {
				continue;
			}

			// "日付時刻","差出人","宛先","CC","BCC","件名","本文(text)","本文(html)","担当者","コメント"
			ImportMailDataDto importMailDataDto = new ImportMailDataDto();

			FileInputStream is = new FileInputStream( tenkaiDir + File.separator + fileName );

			MimeMessage message = new MimeMessage( null, is );

			// 日付時刻
			Timestamp dateTime = this.receiveDate( message );

			// 差出人
			InternetAddress addrFrom = null;
		   	String fromAdd = null;
		   	String fromName = null;
		   	try {

		   		try {
			   		addrFrom = (InternetAddress)message.getFrom()[0];
			   		fromAdd = addrFrom.getAddress().replace( "\"", "" );			// 差出人アドレス
		   		} catch( Exception e ) {

		   		}

		   		String[] from = message.getHeader( "from" );
		   		if( 0 <= from[0].toLowerCase().indexOf( "=?iso-2022-jp?b?" ) ) {

		   			if( true == GrStr.isBlank( fromAdd ) ) {
		   				fromAdd = MailUtility.getAddressFromHeader( from[0] );
			   		}
			   		fromName =  GrStr.convForSomeEncode( MailUtility.jisToXWindowsIso2022Jp( from[0] ) );
		   		} else {
		   			if( false == GrStr.isBlank( addrFrom.getPersonal() ) ) {
		   				fromName = GrStr.convForSomeEncode( addrFrom.getPersonal() );
		   			} else if( false == GrStr.isBlank( fromAdd ) ) {
		   				fromName = fromAdd;
		   			}
		   		}
		   	} catch( Exception e ) {
//				if( null != addrFrom && null != addrFrom.getPersonal() ) {
//					fromName = GrStr.convForSomeEncode( addrFrom.getPersonal() );	// 差出人名
//				}
				fromName = fromAdd;
		   	}
		   	if( true == GrStr.isBlank( fromAdd ) ) {
		   		fromAdd = NO_ADDRESS_DEFAULT_STR;
		   	}
		   	if( true == GrStr.isBlank( fromName ) ) {
		   		fromAdd = NO_FROMNAME_DEFAULT_STR;
		   	}

			// 宛先(TO)
			List<String> toAddList = new ArrayList<String>();					// 宛先アドレスリスト
		   	List<String> toNameList = new ArrayList<String>();					// 宛先名リスト
		   	List<String[]> toInfoList = new ArrayList<String[]>();				// 宛先 アドレス・名称リスト
		   	List<String> toInfoXmlList = new ArrayList<String>();				// 宛先 アドレス・名称リスト(xml保存形式)
		   	try {
		   		Address[] addrsTo = message.getRecipients( RecipientType.TO );
			   	if( null != addrsTo ) {
				   	for( int loop = 0; loop < addrsTo.length; loop++ ) {
				   		InternetAddress addrTo = (InternetAddress)addrsTo[loop];
				   		toAddList.add( addrTo.getAddress().replace( "\"", "" ) );
				   		String toPersonal = GrStr.convForSomeEncode( MailUtility.decodeText( addrTo.getPersonal() ) );
				   		toNameList.add( toPersonal );
				   		if( false == GrStr.isBlank( toPersonal ) ) {
				   			toInfoList.add( new String[]{ addrTo.getAddress().replace( "\"", "" ), toPersonal } );
				   		} else {
				   			toInfoList.add( new String[]{ addrTo.getAddress().replace( "\"", "" ) } );
				   		}
				   		toInfoXmlList.add(
				   				( GrStr.isBlank( toPersonal ) == false ? toPersonal + "【" + addrTo.getAddress().replace( "\"", "" ) + "】" : addrTo.getAddress().replace( "\"", "" )  ) );
				   	}
			   	}
		   	} catch( Exception e ) {
		   	}

			// 宛先(CC)
			List<String> ccAddList = new ArrayList<String>();					// CCアドレス
		   	List<String> ccNameList = new ArrayList<String>();					// CC名
		   	List<String[]> ccInfoList = new ArrayList<String[]>();				// CC アドレス・名称リスト
		   	List<String> ccInfoXmlList = new ArrayList<String>();				// 宛先 アドレス・名称リスト(xml保存形式)
		   	try {
			   	Address[] addrsCc = message.getRecipients( RecipientType.CC );
			   	if( null != addrsCc ) {
			   		for( int loop = 0; loop < addrsCc.length; loop++ ) {
			   			InternetAddress addCc = (InternetAddress)addrsCc[loop];
			            ccAddList.add( addCc.getAddress().replace( "\"", "" ) );
			            String ccPersonal = GrStr.convForSomeEncode( MailUtility.decodeText( addCc.getPersonal() ) );
			            ccNameList.add( ccPersonal );
			            if( false == GrStr.isBlank( ccPersonal ) ) {
				   			ccInfoList.add( new String[]{ addCc.getAddress().replace( "\"", "" ), ccPersonal } );
				   		} else {
				   			ccInfoList.add( new String[]{ addCc.getAddress().replace( "\"", "" ) } );
				   		}
			            ccInfoXmlList.add(
				   				( GrStr.isBlank( ccPersonal ) == false ? ccPersonal + "【" + addCc.getAddress().replace( "\"", "" ) + "】" : addCc.getAddress().replace( "\"", "" )  ) );
			   		}
			   	}
		   	} catch( Exception e ) {
		   	}

			// 宛先(BCC)
		   	List<String> bccAddList = new ArrayList<String>();					// BCCアドレス
		   	List<String> bccNameList = new ArrayList<String>();					// BCC名
		   	List<String[]> bccInfoList = new ArrayList<String[]>();				// BCC アドレス・名称リスト
		   	List<String> bccInfoXmlList = new ArrayList<String>();				// 宛先 アドレス・名称リスト(xml保存形式)
		   	try {
		   		Address[] addrsBcc = message.getRecipients( RecipientType.BCC );
			   	if( null != addrsBcc ) {
			   		for( int loop = 0; loop < addrsBcc.length; loop++ ) {
			   			InternetAddress addBcc = (InternetAddress)addrsBcc[loop];
			            bccAddList.add( addBcc.getAddress().replace( "\"", "" ) );
			            String bccPersonal = GrStr.convForSomeEncode( MailUtility.decodeText( addBcc.getPersonal() ) );
			            bccNameList.add( bccPersonal );
			            if( false == GrStr.isBlank( bccPersonal ) ) {
				   			bccInfoList.add( new String[]{ addBcc.getAddress().replace( "\"", "" ), bccPersonal } );
				   		} else {
				   			bccInfoList.add( new String[]{ addBcc.getAddress().replace( "\"", "" ) } );
				   		}
			            bccInfoXmlList.add(
				   				( GrStr.isBlank( bccPersonal ) == false ? bccPersonal + "【" + addBcc.getAddress().replace( "\"", "" ) + "】" : addBcc.getAddress().replace( "\"", "" )  ) );
			   		}
			   	}
		   	} catch( Exception e ) {
		   	}

			// 件名
			String[] subs = message.getHeader( "subject" );
			String subject = "無題";
			try {
				subject = GrStr.convForSomeEncode( MailUtility.decodeText( subs[0] ) );
			} catch( Exception e ) {
				subject = GrStr.convForSomeEncode( MailUtility.decodeText( message.getSubject() ) );
			}

		   	// 本文
		   	String bodyText = "";
		   	String bodyHtml = "";
		   	String bodyContentType = null;
		   	try {

		   		// 本文取得
		   		// html
		   		FirstPlainPartExtractor texthtml = new FirstPlainPartExtractor( "text/html" );
	        	MultipartUtility.process(message, texthtml);
	        	bodyHtml = GrStr.convForSomeEncode( texthtml.getText() );
	        	// plain
		        FirstPlainPartExtractor textPlain = new FirstPlainPartExtractor( "text/plain" );
		        MultipartUtility.process(message, textPlain);
		        bodyText = GrStr.convForSomeEncode( textPlain.getText() );
		        if( false == GrStr.isBlank( bodyHtml ) ) {
		        	bodyContentType = HmConst.CONTENT_TYPE_HTML;
		        } else {
			        bodyContentType = HmConst.CONTENT_TYPE_PLAIN;
		        }

		   	} catch( IOException e ) {
		   	}

			// "日付時刻","差出人","宛先","CC","BCC","件名","本文(text)","本文(html)"
		   	importMailDataDto.setDateTime( dateTime );
		   	importMailDataDto.setFromAdd( fromAdd );
		   	importMailDataDto.setFromName( fromName );
		   	importMailDataDto.setToAddList( toAddList );
		   	importMailDataDto.setToNameList( toNameList );
		   	importMailDataDto.setToInfoList( toInfoList );
		   	importMailDataDto.setToInfoXmlList( toInfoXmlList );
		   	importMailDataDto.setCcAddList( ccAddList );
		   	importMailDataDto.setCcNameList( ccNameList );
		   	importMailDataDto.setCcInfoList( ccInfoList );
		   	importMailDataDto.setCcInfoXmlList( ccInfoXmlList );
		   	importMailDataDto.setBccAddList( bccAddList );
		   	importMailDataDto.setBccNameList( bccNameList );
		   	importMailDataDto.setBccInfoList( bccInfoList );
		   	importMailDataDto.setBccInfoXmlList( bccInfoXmlList );
		   	importMailDataDto.setSubject( subject );
		   	importMailDataDto.setBodyText( bodyText );
		   	importMailDataDto.setBodyHtml( bodyHtml );
		   	importMailDataDto.setBodyContentType( bodyContentType );
		   	importMailDataDto.setMessage( message );
		   	importMailDataDto.setFileName( fileName );

		   	ret.add( importMailDataDto );
		}

		return ret;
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
		this.pImpCharset = this.getDtParamString(2);
		this.pImpMailFormat = this.getDtParamString(3);
		this.pImpMpaNo = this.getDtParamInteger(4);
		this.pImpMpfNo = this.getDtParamInteger(5);
		this.pImpFileName = this.getDtParamString(6);
		this.pImpDataFormat = this.getDtParamString(7);
		this.pImpMpsNo = this.getDtParamInteger(8);

		writeResultFile("メールデータインポート処理開始");

		// メールデータ移行管理レコードの取得
		MailDataTransitionDto mailDataTransitionDto =
			this.mailDataTransitionDao.selectById( this.pCompanyCd );

		//インポートステータスの更新
		if( true == HmConst.MAIL_IMPEXP_STS_INDICATE.equals( mailDataTransitionDto.getMailImportStatus() ) ) {
			//[処理指示]　→　[処理中]に更新
			this.mailDataTransitionDao.updateImportStatus( this.pCompanyCd, HmConst.MAIL_IMPEXP_STS_IN, HmConst.BATCH_SYSTEM_USERID );
		} else {
			//[処理指示]でなければタスク終了（データ論理エラー）
			clog.error("[initProc]インポートステータス不正[" + mailDataTransitionDto.getMailImportStatus() + "]");
			return false;
		}

		clog.info("[initProc]メールデータインポートタスク初期処理完了[会社CD=" + this.pCompanyCd + "]");

		return true;
	}

	/**
	 * データチェック
	 * @return
	 * 		エラーなし : null
	 * 		エラーあり : エラーメッセージ文字列
	 * @throws IOException
	 */
	private String validateData( final ImportMailDataDto importMailDataDto ) throws IOException{

		String retMessage = "";

		// 日時[必須]
		if( null == importMailDataDto.getDateTime() ) {
			retMessage += "{日時：取得できません}";
		}

		// 差出人アドレス[必須]
		if( true == GrStr.isBlank( importMailDataDto.getFromAdd() ) ) {
			retMessage += "{差出人アドレス：取得できません}";
		} else {
			if( false == GrStr.isMatchRegularExpression( importMailDataDto.getFromAdd(), HmConst.PATTERN_MAIL_ADDRESS ) ) {
//				retMessage += "{差出人アドレス：書式エラー}";
			} else if ( 500 < importMailDataDto.getFromAdd().length() ) {
				retMessage += "{差出人アドレス：文字数オーバー}";
			}
		}

		// 差出人名称
		if( true == GrStr.isBlank( importMailDataDto.getFromName() ) ) {
			retMessage += "{差出人名称：取得できません}";
		} else {
			if ( 500 < importMailDataDto.getFromName().length() ) {
				retMessage += "{差出人名称：文字数オーバー}";
			}
		}

		// 宛先(TO)
		boolean toAddNoEntryFlg = false;
		if( null == importMailDataDto.getToInfoList()
				|| 0 == importMailDataDto.getToInfoList().size() ) {
			toAddNoEntryFlg = true;
		}
		for( String[] toInfo : importMailDataDto.getToInfoList() ) {
			if( 0 == toInfo.length ) {
				toAddNoEntryFlg = true;
			} else if( 1 == toInfo.length ) {
				if( false == GrStr.isMatchRegularExpression( toInfo[0], HmConst.PATTERN_MAIL_ADDRESS ) ) {
					if( 0 > toInfo[0].indexOf( "undisclosed-recipients" ) ) {
	//					retMessage += "{宛先(TO)アドレス：書式エラー}";
					}
				} else if ( 500 < toInfo[0].length() ) {
					retMessage += "{宛先(TO)アドレス：文字数オーバー}";
				}
			} else if( 2 == toInfo.length ) {
				if( false == GrStr.isMatchRegularExpression( toInfo[1], HmConst.PATTERN_MAIL_ADDRESS ) ) {
					if( 0 > toInfo[0].indexOf( "undisclosed-recipients" ) ) {
	//					retMessage += "{宛先(TO)アドレス：書式エラー}";
					}
				} else if ( 500 < toInfo[0].length() ) {
					retMessage += "{宛先(TO)アドレス：文字数オーバー}";
				}
				if ( 500 < toInfo[1].length() ) {
					retMessage += "{宛先(TO名称：文字数オーバー}";
				}
			}
		}

		// 宛先(CC)
		boolean ccAddNoEntryFlg = false;
		if( null == importMailDataDto.getCcInfoList()
				|| 0 == importMailDataDto.getCcInfoList().size() ) {
			ccAddNoEntryFlg = true;
		}
		for( String[] ccInfo : importMailDataDto.getCcInfoList() ) {
			if( 0 == ccInfo.length ) {
				ccAddNoEntryFlg = true;
			} else if( 1 == ccInfo.length ) {
				if( false == GrStr.isMatchRegularExpression( ccInfo[0], HmConst.PATTERN_MAIL_ADDRESS ) ) {
	//					retMessage += "{宛先(CC)アドレス：書式エラー}";
				} else if ( 500 < ccInfo[0].length() ) {
					retMessage += "{宛先(CC)アドレス：文字数オーバー}";
				}
			} else if( 2 == ccInfo.length ) {
				if( false == GrStr.isMatchRegularExpression( ccInfo[1], HmConst.PATTERN_MAIL_ADDRESS ) ) {
					if( 0 > ccInfo[0].indexOf( "undisclosed-recipients" ) ) {
	//					retMessage += "{宛先(CC)アドレス：書式エラー}";
					}
				} else if ( 500 < ccInfo[0].length() ) {
					retMessage += "{宛先(CC)アドレス：文字数オーバー}";
				}
				if ( 500 < ccInfo[1].length() ) {
					retMessage += "{宛先(CC名称：文字数オーバー}";
				}
			}
		}

		// 宛先(BCC)
		boolean bccAddNoEntryFlg = false;
		if( null == importMailDataDto.getBccInfoList()
				|| 0 == importMailDataDto.getBccInfoList().size() ) {
			bccAddNoEntryFlg = true;
		}
		for( String[] bccInfo : importMailDataDto.getBccInfoList() ) {
			if( 0 == bccInfo.length ) {
				bccAddNoEntryFlg = true;
			} else if( 1 == bccInfo.length ) {
				if( false == GrStr.isMatchRegularExpression( bccInfo[0], HmConst.PATTERN_MAIL_ADDRESS ) ) {
	//					retMessage += "{宛先(BCC)アドレス：書式エラー}";
				} else if ( 500 < bccInfo[0].length() ) {
					retMessage += "{宛先(BCC)アドレス：文字数オーバー}";
				}
			} else if( 2 == bccInfo.length ) {
				if( false == GrStr.isMatchRegularExpression( bccInfo[1], HmConst.PATTERN_MAIL_ADDRESS ) ) {
					if( 0 > bccInfo[0].indexOf( "undisclosed-recipients" ) ) {
	//					retMessage += "{宛先(BCC)アドレス：書式エラー}";
					}
				} else if ( 500 < bccInfo[0].length() ) {
					retMessage += "{宛先(BCC)アドレス：文字数オーバー}";
				}
				if ( 500 < bccInfo[1].length() ) {
					retMessage += "{宛先(BCC名称：文字数オーバー}";
				}
			}
		}
		if( true == RECEIVE_DATA.equals( this.pImpMailFormat ) ) {
			if( true == toAddNoEntryFlg &&
					true == ccAddNoEntryFlg ) {
				retMessage += "{宛先：未設定}";
			}
		} else {
			if( true == toAddNoEntryFlg &&
					true == ccAddNoEntryFlg &&
					true == bccAddNoEntryFlg ) {
				retMessage += "{宛先：未設定}";
			}
		}

		// 件名
		if( 1000 < importMailDataDto.getSubject().length() ) {
			retMessage += "{件名：文字数オーバー}";
		}

		if( true == GrStr.isBlank( retMessage ) ) {
			return null;
		} else {
			return retMessage;
		}
	}

	/**
	 * メールデータインポート処理(1emlファイル）
	 * ※トランザクション
	 * @throws IOException
	 */
	public void importMail( final ImportMailDataDto importMailDataDto ) throws IOException, InterruptedException, MessagingException {

		HmProp hmProp = new HmProp();

	   	String dateStrXml = null;

	   	AttachmentsExtractor ae = new AttachmentsExtractor();
        MultipartUtility.process(importMailDataDto.getMessage(), ae);
        boolean appendFlg = false;
        for (int i = 0; i < ae.getCount(); i++) {
    		String cids[] = ae.getHeaderInfo( i, "Content-ID" );
    		String cid = null;
    		if( null != cids && 0 < cids.length ) {
    			cid = cids[0];
    		}
    		if( true == GrStr.isBlank( cid ) ) {
    			appendFlg = true;
    		}
        }

		if( true == RECEIVE_DATA.equals( this.pImpMailFormat ) ) {

			// 受信メールデータTBL登録
			Integer maxRmdNo = this.receiptMailDataDao.selMaxRmdNo( this.pCompanyCd );
			ReceiptMailDataDto rmdDto = new ReceiptMailDataDto();
			rmdDto.setCompanyCd( this.pCompanyCd );
			rmdDto.setRmdNo( maxRmdNo + 1 );
			rmdDto.setRmdReceptDate( importMailDataDto.getDateTime() );
			if( true == GrStr.isBlank( importMailDataDto.getSubject() ) ) {
				rmdDto.setRmdSubject( "無題" );
			} else {
				if( 950 <= importMailDataDto.getSubject().length() ) {
		    		rmdDto.setRmdSubject( importMailDataDto.getSubject().substring( 0, 950 ) + "..." );
		    	} else {
		    		rmdDto.setRmdSubject( importMailDataDto.getSubject() );
		    	}
			}
			rmdDto.setRmdFromAdd( importMailDataDto.getFromAdd() );
			rmdDto.setRmdFromName( importMailDataDto.getFromName() );
			rmdDto.setMpaNo( this.pImpMpaNo );
			rmdDto.setMpfNo( this.pImpMpfNo );
			rmdDto.setMpsNo( this.pImpMpsNo );
			rmdDto.setHaUserId( null );
			rmdDto.setRmdComment( null );
			rmdDto.setRmdReadedFlg( true );
			rmdDto.setRmdAppendFlg( appendFlg );
			rmdDto.setRmdStorageRecvName( importMailDataDto.getStorageFolderName() );
			rmdDto.setRegUser( HmConst.BATCH_SYSTEM_USERID );
			rmdDto.setRegDate( GrDate.getSysTimestamp() );
			rmdDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
			rmdDto.setTimestamp( GrDate.getSysTimestamp() );
			this.receiptMailDataDao.insert( rmdDto );

			importMailDataDto.setMdNo( rmdDto.getRmdNo() );
			dateStrXml = GrDate.timestampToStr( rmdDto.getRmdReceptDate(), "yyyy/MM/dd HH:mm:ss" );

	    	// luceneインデックス更新予定TBLへの登録を行う。
		   	this.insertLuceneIndexAddRmd( rmdDto );

		} else {

			// 送信メールデータTBL登録
//			Integer maxSmdNo = this.sendMailDataDao.selMaxSmdNo( this.pCompanyCd );
			SendMailDataDto smdDto = new SendMailDataDto();
			smdDto.setCompanyCd( this.pCompanyCd );
			String query = "SELECT NEXTVAL('send_mail_data_smd_no_" + this.pCompanyCd + "_seq') AS seq";
			smdDto.setSmdNo( this.sendMailDataDao.getNextvalSendMailDataSmdNoSeq( query ) );
			smdDto.setSmdSendDate( importMailDataDto.getDateTime() );
			if( true == GrStr.isBlank( importMailDataDto.getSubject() ) ) {
				smdDto.setSmdSubject( "無題" );
			} else {
				if( 950 <= importMailDataDto.getSubject().length() ) {
					smdDto.setSmdSubject( importMailDataDto.getSubject().substring( 0, 950 ) + "..." );
		    	} else {
		    		smdDto.setSmdSubject( importMailDataDto.getSubject() );
		    	}
			}
			smdDto.setMpaNo( this.pImpMpaNo );
			smdDto.setMpfNo( this.pImpMpfNo );
			smdDto.setMpsNo( this.pImpMpsNo );
			smdDto.setHaUserId( null );
			smdDto.setSmdComment( null );
			smdDto.setSmdAppendFlg( appendFlg );
			smdDto.setSmdStorageSendName( importMailDataDto.getStorageFolderName() );
			smdDto.setRegUser( HmConst.BATCH_SYSTEM_USERID );
			smdDto.setRegDate( GrDate.getSysTimestamp() );
			smdDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
			smdDto.setTimestamp( GrDate.getSysTimestamp() );
			this.sendMailDataDao.insert( smdDto );

			// 宛先(TO)TBL登録
			for( String[] toInfos : importMailDataDto.getToInfoList() ) {
				String toAdd = "";
				String toName = "";
				if( 1 == toInfos.length ) {
					toAdd = toInfos[0];
					toName = toInfos[0];
				} else if( 2 == toInfos.length ) {
					toAdd = toInfos[0];
					toName = toInfos[1];
				}
				MailToDto mailToDto = new MailToDto();
				mailToDto.setCompanyCd( this.pCompanyCd );
				mailToDto.setSmdNo( smdDto.getSmdNo() );
				mailToDto.setMtName( toName );
				mailToDto.setMtAddress( toAdd );
				mailToDto.setRegUser( HmConst.BATCH_SYSTEM_USERID );
				mailToDto.setRegDate( GrDate.getSysTimestamp() );
				mailToDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
				mailToDto.setTimestamp( GrDate.getSysTimestamp() );
				this.mailToDao.insert( mailToDto );
			}
			// 宛先(CC)TBL登録
			for( String[] ccInfos : importMailDataDto.getCcInfoList() ) {
				String ccAdd = "";
				String ccName = "";
				if( 1 == ccInfos.length ) {
					ccAdd = ccInfos[0];
					ccName = ccInfos[0];
				} else if( 2 == ccInfos.length ) {
					ccAdd = ccInfos[0];
					ccName = ccInfos[1];
				}
				MailCcDto mailCcDto = new MailCcDto();
				mailCcDto.setCompanyCd( this.pCompanyCd );
				mailCcDto.setSmdNo( smdDto.getSmdNo() );
				mailCcDto.setMcName( ccName );
				mailCcDto.setMcAddress( ccAdd );
				mailCcDto.setRegUser( HmConst.BATCH_SYSTEM_USERID );
				mailCcDto.setRegDate( GrDate.getSysTimestamp() );
				mailCcDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
				mailCcDto.setTimestamp( GrDate.getSysTimestamp() );
				this.mailCcDao.insert( mailCcDto );
			}
			// 宛先(BCC)TBL登録
			for( String[] bccInfos : importMailDataDto.getBccInfoList() ) {
				String bccAdd = "";
				String bccName = "";
				if( 1 == bccInfos.length ) {
					bccAdd = bccInfos[0];
					bccName = bccInfos[0];
				} else if( 2 == bccInfos.length ) {
					bccAdd = bccInfos[0];
					bccName = bccInfos[1];
				}
				MailBccDto mailBccDto = new MailBccDto();
				mailBccDto.setCompanyCd( this.pCompanyCd );
				mailBccDto.setSmdNo( smdDto.getSmdNo() );
				mailBccDto.setMbName( bccName );
				mailBccDto.setMbAddress( bccAdd );
				mailBccDto.setRegUser( HmConst.BATCH_SYSTEM_USERID );
				mailBccDto.setRegDate( GrDate.getSysTimestamp() );
				mailBccDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
				mailBccDto.setTimestamp( GrDate.getSysTimestamp() );
				this.mailBccDao.insert( mailBccDto );
			}

			importMailDataDto.setMdNo( smdDto.getSmdNo() );
		   	dateStrXml = GrDate.timestampToStr( smdDto.getSmdSendDate(), "yyyy/MM/dd HH:mm:ss" );

	    	// luceneインデックス更新予定TBLへの登録を行う。
			this.insertLuceneIndexAddSmd( smdDto );
		}

        // メール内容をXML形式で保存
    	MailInfoDto miDto =
    		new MailInfoDto(
    				dateStrXml,																	// 日時
    				importMailDataDto.getToInfoXmlList(),										// 宛先(TO)情報
    				importMailDataDto.getToAddList(),											// 宛先(TO)アドレス
    				importMailDataDto.getCcInfoXmlList(),										// 宛先(CC)情報
    				importMailDataDto.getCcAddList(),											// 宛先(CC)アドレス
    				importMailDataDto.getBccInfoXmlList(),										// 宛先(BCC)情報
					importMailDataDto.getBccAddList(),											// 宛先(BCC)アドレス
					importMailDataDto.getFromName(),											// 差出人名
    				importMailDataDto.getFromAdd(),												// 差出人アドレス
    				true == GrStr.isBlank( importMailDataDto.getSubject() ) ? "無題" : importMailDataDto.getSubject(),						// 件名
    				null,//body.replace( "\n", "\r\n" ),												// 本文
    				importMailDataDto.getBodyContentType()													// 本文部のコンテンツタイプ
    				);

	   	// メール情報保持xmlファイルパス
    	String filePass =
    		hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.pCompanyCd +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			this.pImpMpaNo +
    		File.separator +
    		this.pImpMpfNo +
    		File.separator +
    		importMailDataDto.getStorageFolderName() +
    		File.separator +
    		importMailDataDto.getMdNo();

    	GrFile.makeDirectory( filePass );

		// シリアライズ
		String serFileName = filePass + File.separator + importMailDataDto.getMdNo() + ".xml";
		boolean serRet = this.serialize( serFileName, miDto, 1 );
		if( false == serRet ) {
			clog.info("[importMail]FileNotFoundException発生の為、メールデータxmlファイル出力せず。[path = '"+serFileName+"']");
		}

		// 本文部ファイルに出力
		if( false == HmConst.CONTENT_TYPE_PLAIN.equals( importMailDataDto.getBodyContentType() ) ) {
    		try {
	        	// htmlを出力
    			this.outputHtml( importMailDataDto );
    		} catch( Exception e ) {
    			this.exceptionPrint( e );
    			// htmlとしてのメール内容の保存に失敗した場合はtextとして保存する。
    			importMailDataDto.setBodyContentType( HmConst.CONTENT_TYPE_PLAIN );
    		}
    		// 本文部をtxtファイルに出力
    		if( false == GrStr.isBlank( importMailDataDto.getBodyText() ) ) {
    			importMailDataDto.setBodyText( importMailDataDto.getBodyText().replace( "\n", "\r\n" ) );
    			this.outputBodyText( importMailDataDto );
    		}
    	} else {
    		// 本文部をtxtファイルに出力
    		if( false == GrStr.isBlank( importMailDataDto.getBodyText() ) ) {
    			importMailDataDto.setBodyText( importMailDataDto.getBodyText().replace( "\n", "\r\n" ) );
    			this.outputBodyText( importMailDataDto );
    		}
    	}

    	// ヘッダ情報をtxtファイルに出力
    	this.outputAllHeadersInfo( importMailDataDto );
	}

	/**
	 *　メッセージコンテンツ処理
	 */
	protected void messageContentProc( final ImportMailDataDto importMailDataDto )
	throws MessagingException, IOException, InterruptedException {

		// メールデータ取得
        this.importMail( importMailDataDto );

        // 添付ファイル保存処理
        this.attachFileNameList = new ArrayList<String>();
        AttachmentsExtractor ae = new AttachmentsExtractor();
        MultipartUtility.process(importMailDataDto.getMessage(), ae);
        for (int i = 0; i < ae.getCount(); i++) {
        	try {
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
        		this.attachmentPartProc( importMailDataDto, ae.getInputStream(i), ae.getFileName(i), cid );
        	} catch( IOException e ) {
        	}
        }
	}

	/**
	 *　添付ファイルの保存処理
	 * @throws MessagingException
	 * @throws IOException
	 *  ※「public」指定は、外部公開関数としてではなく、トランザクション単位とするため。
	 */
	public void attachmentPartProc( ImportMailDataDto importMailDataDto, InputStream inputStream, String fileName, String cid )
	throws MessagingException, IOException {

		if( null != cid ) {
			cid = cid.toLowerCase();
		}

		String attachFileName = GrStr.convForSomeEncode( MimeUtility.decodeText( fileName ) );

		// 添付ファイル格納フォルダの作成
		String attachFolder = this.editAttachFolder( importMailDataDto, cid );
		if( false == GrFile.makeDirectory( attachFolder ) ){
			clog.error( "#####添付ファイル格納ディレクトリを作成出来ませんでした。#####" );
//			clog.error( "会社コード：" + this.mpaDto.getCompanyCd() );
//			clog.error( "アプリコード：" + this.mpaDto.getMpaNo() );
//			clog.error( "UID：" + this.rmdUid );
//			clog.error( "######################################################################" );
		}

		// 添付ファイルの保存処理　
		// ※同名ファイルがある場合は上書きされる。(上書きさせたくない場合は、editAttachFilename()を子クラスでオーバーライドで)
		InputStream inBuffer = null;
		String attachPath = "";
		if( true == GrStr.isBlank( cid ) ) {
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
	protected String editAttachFolder( final ImportMailDataDto importMailDataDto, String cid ) throws IOException {

		String filePass = null;
		String folderName = HmConst.ATTACH_FOLDER_NAME;
		if( false == GrStr.isBlank( cid ) ) {
			folderName = HmConst.MAIL_HTML_IMG_FOLDER_NAME;
		}

		HmProp hmProp = new HmProp();

		try {
	    	// メール情報保持ディレクトリパス
	    	filePass =
	    		hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator  +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				this.pCompanyCd +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator  +
				this.pImpMpaNo +
	    		File.separator +
	    		this.pImpMpfNo +
	    		File.separator +
	    		importMailDataDto.getStorageFolderName() +
	    		File.separator +
	    		importMailDataDto.getMdNo() +
	    		File.separator +
	    		folderName;

		} catch( IOException e ) {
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

		String retStr = this.getAttachFileName( attachFileName, this.attachFileNameList );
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
	 * XMLファイル シリアライズ
	 * @param serFileName
	 * @param miDto
	 * @return
	 */
	private boolean serialize( final String serFileName, final MailInfoDto miDto, int cnt ) throws InterruptedException {

		if( 10 < cnt ) {
			return false;
		}

		cnt++;

		boolean ret = false;
		try {
			GrFile.serialize( serFileName, miDto );
			return true;
		} catch( FileNotFoundException e ) {
			this.exceptionPrint( e );
			Thread.sleep(1000);
			ret = serialize( serFileName, miDto, cnt );
		}

		return ret;
	}

	/**
	 * 進捗更新（インポート済み件数、エラー件数、進捗(%)）
	 * ※トランザクション
	 */
	public void updImportProgress(final int allcnt, final int endcnt, final int errcnt) {

    	this.mailDataTransitionDao.updateImportCnt(this.pCompanyCd, new Integer(endcnt), HmConst.BATCH_SYSTEM_USERID);
    	this.mailDataTransitionDao.updateImportErrcnt(this.pCompanyCd, new Integer(errcnt), HmConst.BATCH_SYSTEM_USERID);

    	// 進捗(%)
		int per = 0;
    	if( 0 != allcnt || 0 != ( endcnt + errcnt ) ) {
    		// 計算用に変換
    		BigDecimal bTotalCnt = new BigDecimal( allcnt );
    		BigDecimal bTotalImportEndCnt = new BigDecimal( endcnt + errcnt );

    		// 四捨五入
    		BigDecimal bPer = ( ( bTotalImportEndCnt.multiply( new BigDecimal(100) ) ).divide( bTotalCnt, BigDecimal.ROUND_HALF_UP ) );
    		per = bPer.intValue();
    		if( 100 == per ) {
    			// このタイミングでは100%にしない。ステータスを処理済みに更新するのと同じタイミングで100%にする。
    			per = 99;
    		}
    	}
    	this.mailDataTransitionDao.updateImportPercent( this.pCompanyCd, per, HmConst.BATCH_SYSTEM_USERID );

		return;
	}

	/**
	 * タスク終了処理
	 * ※トランザクション
	 */
	public void endProc() throws IOException {

		// インポートステータスの更新
		if( this.exceptionFlg || this.importErrFlg ) {
			// [処理エラー]に更新
			this.mailDataTransitionDao.updateImportStatus( this.pCompanyCd, HmConst.MAIL_IMPEXP_STS_ERREND, HmConst.BATCH_SYSTEM_USERID );
		} else if(this.cancelFlg) {
			//[ 処理キャンセル]に更新
			this.mailDataTransitionDao.updateImportStatus( this.pCompanyCd, HmConst.MAIL_IMPEXP_STS_CANCEL, HmConst.BATCH_SYSTEM_USERID );
		} else {
			// [処理済み]に更新
			this.mailDataTransitionDao.updateImportStatus( this.pCompanyCd, HmConst.MAIL_IMPEXP_STS_END, HmConst.BATCH_SYSTEM_USERID );
		}
		// 進捗を100%に更新
		this.mailDataTransitionDao.updateImportPercent( this.pCompanyCd, 100, HmConst.BATCH_SYSTEM_USERID );
		// インポート日時を更新
		this.mailDataTransitionDao.updateImportDatetime( this.pCompanyCd, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID, this.pImpFileName );

		clog.info("[endProc]メールデータインポートタスク終了処理完了[会社CD:" + this.pCompanyCd + "]" );

		return;
	}

	/**
	 * 処理結果ファイルの書き込み
	 * @throws IOException
	 * @throws FileNotFoundException
	 * @throws UnsupportedEncodingException
	 */
	private void writeResultFile(final String text) throws IOException{

		if(null == this.resultWriter){
			this.resultWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.hmMailDataIOLogic.getImportResultFilePath(this.pCompanyCd)), "UTF-8"));
		}

		String now = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy/MM/dd HH:mm:ss");

		this.resultWriter.write("[" + now + "]" + text);
		this.resultWriter.newLine();
		this.resultWriter.flush();
	}

	/**
	 * 本文部をtxtファイルに出力
	 * (text/plain)
	 * @param message
	 */
	private void outputBodyText( final ImportMailDataDto importMailDataDto )
	throws UnsupportedEncodingException, FileNotFoundException, IOException {

		HmProp hmProp = new HmProp();

		String bodyTxtFilePath =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.pCompanyCd +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			this.pImpMpaNo +
    		File.separator +
    		this.pImpMpfNo +
    		File.separator +
    		importMailDataDto.getStorageFolderName() +
    		File.separator +
    		importMailDataDto.getMdNo() +
    		File.separator +
    		importMailDataDto.getMdNo() + ".txt";

		Writer fw = new OutputStreamWriter( new FileOutputStream( bodyTxtFilePath ), "utf-8" );

	    fw.write( importMailDataDto.getBodyText() );
		fw.close();
	}

	/**
	 * htmlファイルを出力
	 * (text/html)
	 * @param message
	 */
	private void outputHtml( final ImportMailDataDto importMailDataDto )
	throws UnsupportedEncodingException, FileNotFoundException, IOException {

		HmProp hmProp = new HmProp();

		String bodyHtmlFilePath =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.pCompanyCd +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			this.pImpMpaNo +
    		File.separator +
    		this.pImpMpfNo +
    		File.separator +
    		importMailDataDto.getStorageFolderName() +
    		File.separator +
    		importMailDataDto.getMdNo() +
    		File.separator +
    		importMailDataDto.getMdNo() + ".html";

		Writer fw = new OutputStreamWriter( new FileOutputStream( bodyHtmlFilePath ), "utf-8" );
	    fw.write( this.htmlEdit( importMailDataDto ) );
		fw.close();
	}

	/**
	 * html編集
	 * ・scriptタグの除去
	 * ・charsetの設定(utf-8)
	 * @param str
	 * @return
	 */
	private String htmlEdit( final ImportMailDataDto importMailDataDto ) throws IOException {

		if( true == GrStr.isBlank( importMailDataDto.getBodyHtml() ) ) {
			return importMailDataDto.getBodyHtml();
		}

		String ret = "";
		String[] lines = importMailDataDto.getBodyHtml().split("\r\n");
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
				this.pCompanyCd +
				"/" +
				HmConst.MAIL_FOLDER_NAME +
				"/" +
				this.pImpMpaNo +
				"/" +
				this.pImpMpfNo +
	    		"/" +
	    		importMailDataDto.getStorageFolderName() +
	    		"/" +
	    		importMailDataDto.getMdNo() +
	    		"/" +
	    		HmConst.MAIL_HTML_IMG_FOLDER_NAME;

			// 09/11/09 Content-ID画像を設定
			int imgTagIdx = 0;
			int cidIdx = 0;
			int endIdx = 0;
			Hashtable<String, String> fileKeyCidHt = new Hashtable<String, String>();
			// CIDとそれに紐付くファイル名格納ハッシュテーブル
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

				final String cid = ret.substring( cidIdx, endIdx );

				// Content-IDからファイル名を取得
				String fileName = "";
				try {
					fileName = getCIDFileName( importMailDataDto.getMessage(), cid );
					if( false == GrStr.isBlank( fileName ) ) {
						fileName = fileName.replace( "\"", "" );
					} else {
						fileName = cid;
					}
				} catch( Exception e ) {
					continue;
				}

				// ファイル名の重複を防止する。
				// ※同じ画像が二つ張られている場合、CIDも同じ場合がある。
				if( null == this.cidKeyFileHt ) {
					this.cidKeyFileHt = new Hashtable<String, String>();
				}
				if( null == this.cidKeyFileHt.get( cid ) ) {
					fileName = this.getPrimaryFileName( fileName, fileKeyCidHt );
				}
				fileKeyCidHt.put( fileName, cid );
				if( null == this.cidKeyFileHt.get( cid ) ) {
					this.cidKeyFileHt.put( cid, fileName );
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
			this.exceptionPrint( e );
		}

		return ret;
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
	    	this.exceptionPrint( e );
	    	return cid;
	    }
 	    return null;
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
	 * ヘッダ情報をtxtファイルに出力
	 * @param message
	 */
	private void outputAllHeadersInfo( final ImportMailDataDto importMailDataDto )
	throws MessagingException, UnsupportedEncodingException, FileNotFoundException, IOException {

		HmProp hmProp = new HmProp();

		String headerFilePath =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.pCompanyCd +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			this.pImpMpaNo +
    		File.separator +
    		this.pImpMpfNo +
    		File.separator +
    		importMailDataDto.getStorageFolderName() +
    		File.separator +
    		importMailDataDto.getMdNo() +
    		File.separator +
    		HmConst.RECV_MAIL_HEADER_FILE_NAME + importMailDataDto.getMdNo() + ".txt";

		Enumeration allHeaders = importMailDataDto.getMessage().getAllHeaders();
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
	 * 受信メールluceneインデックス更新予定データ登録
	 * @param rmdDto
	 */
	private void insertLuceneIndexAddRmd( final ReceiptMailDataDto rmdDto ) throws IOException {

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
		HmProp hmProp = new HmProp();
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
	 * 送信メールluceneインデックス更新予定データ登録
	 * @param rmdDto
	 */
	private void insertLuceneIndexAddSmd( final SendMailDataDto smdDto ) throws IOException {

		SmdLuceneIndexAddDto dto =
			this.smdLuceneIndexAddDao.selectById( smdDto.getCompanyCd(), smdDto.getMpaNo(), smdDto.getSmdNo() );
		if( null != dto ) {
			this.smdLuceneIndexAddDao.delete( dto );
		}

		SmdLuceneIndexAddDto sliaDto = new SmdLuceneIndexAddDto();
		sliaDto.setCompanyCd( smdDto.getCompanyCd() );
		sliaDto.setMpaNo( smdDto.getMpaNo() );
		sliaDto.setSmdNo( smdDto.getSmdNo() );
		sliaDto.setUpdKbn( HmConst.MAIL_LUCENE_INDEX_UPD_KBN_INS );
		sliaDto.setRegUser( "system" );
		sliaDto.setRegDate( GrDate.getSysTimestamp() );
		sliaDto.setUpdUser( "system" );
		sliaDto.setTimestamp( GrDate.getSysTimestamp() );
		// 10/07/14 ootsubo
		sliaDto.setMpfNo( smdDto.getMpfNo() );
		HmProp hmProp = new HmProp();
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
		sliaDto.setLucenePath( lucenePath );
		sliaDto.setStorageSendName( smdDto.getSmdStorageSendName() );

    	this.smdLuceneIndexAddDao.insert( sliaDto );
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * @param mailDataTransitionDao 設定する mailDataTransitionDao
	 */
	public void setMailDataTransitionDao(MailDataTransitionDao mailDataTransitionDao) {
		this.mailDataTransitionDao = mailDataTransitionDao;
	}

	/**
	 * @param hmMailDataIOLogic 設定する hmMailDataIOLogic
	 */
	public void setHmMailDataIOLogic(HmMailDataIOLogic hmMailDataIOLogic) {
		this.hmMailDataIOLogic = hmMailDataIOLogic;
	}

	/**
	 * @param receiptMailDataDao 設定する receiptMailDataDao
	 */
	public void setReceiptMailDataDao(ReceiptMailDataDao receiptMailDataDao) {
		this.receiptMailDataDao = receiptMailDataDao;
	}

	/**
	 * @param sendMailDataDao 設定する sendMailDataDao
	 */
	public void setSendMailDataDao(SendMailDataDao sendMailDataDao) {
		this.sendMailDataDao = sendMailDataDao;
	}

	/**
	 * @param mailBccDao 設定する mailBccDao
	 */
	public void setMailBccDao(MailBccDao mailBccDao) {
		this.mailBccDao = mailBccDao;
	}

	/**
	 * @param mailCcDao 設定する mailCcDao
	 */
	public void setMailCcDao(MailCcDao mailCcDao) {
		this.mailCcDao = mailCcDao;
	}

	/**
	 * @param mailToDao 設定する mailToDao
	 */
	public void setMailToDao(MailToDao mailToDao) {
		this.mailToDao = mailToDao;
	}

	/**
	 * @param rmdLuceneIndexAddDao 設定する rmdLuceneIndexAddDao
	 */
	public void setRmdLuceneIndexAddDao(RmdLuceneIndexAddDao rmdLuceneIndexAddDao) {
		this.rmdLuceneIndexAddDao = rmdLuceneIndexAddDao;
	}

	/**
	 * @param smdLuceneIndexAddDao 設定する smdLuceneIndexAddDao
	 */
	public void setSmdLuceneIndexAddDao(SmdLuceneIndexAddDao smdLuceneIndexAddDao) {
		this.smdLuceneIndexAddDao = smdLuceneIndexAddDao;
	}

	/**
	 * @param mailProFolderDao 設定する mailProFolderDao
	 */
	public void setMailProFolderDao(MailProFolderDao mailProFolderDao) {
		this.mailProFolderDao = mailProFolderDao;
	}

}