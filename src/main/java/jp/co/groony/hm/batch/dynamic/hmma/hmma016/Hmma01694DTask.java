package jp.co.groony.hm.batch.dynamic.hmma.hmma016;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.MailBccDao;
import jp.co.groony.hm.dao.MailCcDao;
import jp.co.groony.hm.dao.MailDataTransitionDao;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dao.MailToDao;
import jp.co.groony.hm.dao.ReceiptMailDataDao;
import jp.co.groony.hm.dao.RmdLuceneIndexAddDao;
import jp.co.groony.hm.dao.SendMailDataDao;
import jp.co.groony.hm.dao.SmdLuceneIndexAddDao;
import jp.co.groony.hm.dto.HansokuUserDto;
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
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;

import au.com.bytecode.opencsv.CSVReader;


/**
 * メールデータインポートタスク(CSV)
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author ootsubo
*/
public class Hmma01694DTask extends HmDTask{

	/**
	 * 設定項目判断値(受信)
	 */
	private final String RECEIVE_DATA = "1";

	/**
	 * インポート処理に必要な項目数
	 */
	private final int COLUMN_CNT = 9;

	/**
	 * 子クラス用のロガー
	 */
    private static Logger clog = Logger.getLogger(Hmma01694DTask.class);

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
	 * 販促ユーザTBL DAO
	 */
	private HansokuUserDao hansokuUserDao;

	/**
	 * 受信メールluceneインデックス更新予定データTBL DAO
	 */
	private RmdLuceneIndexAddDao rmdLuceneIndexAddDao;

	/**
	 * 送信メールluceneインデックス更新予定データTBL DAO
	 */
	private SmdLuceneIndexAddDao smdLuceneIndexAddDao;

	/**
	 * ジョイントメールフォルダTBL DAO
	 */
	private MailProFolderDao mailProFolderDao;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 */
	public Hmma01694DTask(String name) {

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
		List<String[]> dataLines = null;
		try {
			// タスク初期処理
			if( true == this.initProc() ) {

				if( true == GrStr.isBlank( this.pImpDataFormat ) ) {
					// 入力データファイル形式を指定していない場合
					// インポートCSVファイルリーダーの生成
					csvReader = this.getCsvLine( this.hmMailDataIOLogic.getImportFilePath( this.pCompanyCd, this.pImpFileName ), this.pImpCharset );
					dataLines = csvReader.readAll();
				} else if( true == HmConst.IMPORT_DATA_OUT_FORMAT_CSV.equals( this.pImpDataFormat ) ) {
					// インポートCSVファイルリーダーの生成
					csvReader = this.getCsvLine( this.hmMailDataIOLogic.getImportFilePath( this.pCompanyCd, this.pImpFileName ), this.pImpCharset );
					dataLines = csvReader.readAll();
				}

				// インポートCSVファイルの行数を取得
				allcnt = dataLines == null ? 0 : dataLines.size();

				writeResultFile( "インポート予定件数 = " + String.valueOf( allcnt ) + "件" );
				this.mailDataTransitionDao.updateImportAllcnt(
						this.pCompanyCd,
						Integer.valueOf(allcnt),
						HmConst.BATCH_SYSTEM_USERID );

				if( null == dataLines ) {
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
				for( String[] dataLine : dataLines ) {

					if( end > 0 ) {
						break;
					}

					try {
						String valiMessage;

						// データ処理
						if( null != ( valiMessage = this.validateData( dataLine ) ) ) {
			        		writeResultFile( "データエラーのためインポートしません[" + String.valueOf(endcnt+1) + "件目]" + valiMessage );
							this.importErrFlg = true;
							errcnt += 1;
							continue;
						}

						// レコード処理
						this.importMail( dataLine, storageFolderName, storageFolderCnt );

						// 10/07/10 ootsubo ext3 ディレクトリ上限対応
						if( HmConst.MPF_DIRECTORY_LIMIT <= storageFolderCnt ) {
							if( 4 < storageFolderName.length() ) {
								storageFolderName = storageFolderName.substring( 0, 4 ) + ( Integer.parseInt( storageFolderName.substring( 4 ) ) + 1 );
				   			} else {
				   				storageFolderName =	storageFolderName + "2";
				   			}
							storageFolderCnt = 1;
						} else {
							storageFolderCnt = storageFolderCnt + 1;
						}

		        	} catch( NotSingleRowUpdatedRuntimeException e ) {
						this.exceptionPrint( e );
						this.importErrFlg = true;
						errcnt += 1;
						clog.error("[executeTask]インポート処理で排他制御エラー[" + String.valueOf(endcnt+1) + "件目]");
						writeResultFile("インポート処理で排他制御エラー[" + String.valueOf(endcnt+1) + "件目]");
		        		continue;
		        	} catch( Exception e ) {
						this.exceptionPrint( e );
						this.importErrFlg = true;
						errcnt += 1;
						clog.error("[executeTask]インポート処理で予期しない例外発生[" + String.valueOf(endcnt+1) + "件目]");
						writeResultFile("インポート処理で予期しない例外発生[" + String.valueOf(endcnt+1) + "件目]");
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
	private String validateData( final String[] csvline ) throws IOException{

		String retMessage = "";

		// 項目数チェック
		if( COLUMN_CNT != csvline.length ) {
			retMessage += "{項目数不正}";
		} else {
			String mailDate = null;
			String fromAddress = null;
			String toAddress = null;
			String ccAddress = null;
			String bccAddress = null;
			String subject = null;
			String tantou = null;
			String comment = null;

			mailDate = csvline[0];
			fromAddress = csvline[1];
			toAddress = csvline[2];
			ccAddress = csvline[3];
			bccAddress = csvline[4];
			subject = csvline[5];
			tantou = csvline[7];
			comment = csvline[8];

			// 日時[必須]
			if( true == GrStr.isBlank( mailDate ) ) {
				retMessage += "{日時：未設定}";
			} else {
				Timestamp timestamp = GrDate.strToTimestamp( mailDate, "yyyy/MM/dd HH:mm" );
				if( null == timestamp ) {
					retMessage += "{日時：書式エラー}";
				}
			}

			// 差出人アドレス[必須]
			if( true == GrStr.isBlank( fromAddress ) ) {
				retMessage += "{差出人アドレス：未設定}";
			} else {
				if( false == GrStr.isMatchRegularExpression( fromAddress, HmConst.PATTERN_MAIL_ADDRESS ) ) {
//					retMessage += "{差出人アドレス：書式エラー}";
				} else if ( 500 < fromAddress.length() ) {
					retMessage += "{差出人アドレス：文字数オーバー}";
				}
			}

			// 宛先(TO)
			boolean toAddNoEntryFlg = false;
			String[] toAddressArray = true == GrStr.isBlank( toAddress ) ? new String[0] : toAddress.split(";");
			// 宛先(TO)アドレス
			for( String toAddressChk : toAddressArray ) {
				if( false == GrStr.isMatchRegularExpression( toAddressChk, HmConst.PATTERN_MAIL_ADDRESS ) ) {
					if( 0 > toAddressChk.indexOf( "undisclosed-recipients" ) ) {
//						retMessage += "{宛先(TO)アドレス：書式エラー}";
					}
				} else if ( 500 < toAddressChk.length() ) {
					retMessage += "{宛先(TO)アドレス：文字数オーバー}";
				}
			}
			if( 0 == toAddressArray.length ) {
				toAddNoEntryFlg = true;
			}

			// 宛先(CC)
			boolean ccAddNoEntryFlg = false;
			String[] ccAddressArray = true == GrStr.isBlank( ccAddress ) ? new String[0] : ccAddress.split(";");
			// 宛先(CC)アドレス
			for( String ccAddressChk : ccAddressArray ) {
				if( false == GrStr.isMatchRegularExpression( ccAddressChk, HmConst.PATTERN_MAIL_ADDRESS ) ) {
//					retMessage += "{宛先(CC)アドレス：書式エラー}";
				} else if ( 500 < ccAddressChk.length() ) {
					retMessage += "{宛先(CC)アドレス：文字数オーバー}";
				}
			}
			if( 0 == ccAddressArray.length ) {
				ccAddNoEntryFlg = true;
			}

			// 宛先(BCC)
			boolean bccAddNoEntryFlg = false;
			if( false == RECEIVE_DATA.equals( this.pImpMailFormat ) ) {
				String[] bccAddressArray = true == GrStr.isBlank( bccAddress ) ? new String[0] : bccAddress.split(";");
				if( false == RECEIVE_DATA.equals( this.pImpMailFormat ) ) {
					// 宛先(BCC)アドレス
					for( String bccAddressChk : bccAddressArray ) {
						if( false == GrStr.isMatchRegularExpression( bccAddressChk, HmConst.PATTERN_MAIL_ADDRESS ) ) {
//							retMessage += "{宛先(BCC)アドレス：書式エラー}";
						} else if ( 500 < bccAddressChk.length() ) {
							retMessage += "{宛先(BCC)アドレス：文字数オーバー}";
						}
					}
					if( 0 == bccAddressArray.length ) {
						bccAddNoEntryFlg = true;
					}
				}
			}

			// 件名
			if( 1000 < subject.length() ) {
				retMessage += "{件名：文字数オーバー}";
			}

//			// 担当者
//			if( false == GrStr.isBlank( tantou ) ) {
//				if( 100 < tantou.length() ) {
//	//				retMessage += "{担当者：文字数オーバー}";
//				} else {
//					HansokuUserDto hansokuUserDto =
//						this.hansokuUserDao.selectByHaUserName( this.pCompanyCd, tantou );
//					if( null == hansokuUserDto ) {
//						retMessage += "{担当者：担当者データ未登録}";
//					}
//				}
//			}

			// コメント
			if( 5000 < comment.length() ) {
				retMessage += "{コメント：文字数オーバー}";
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
		}

		if( true == GrStr.isBlank( retMessage ) ) {
			return null;
		} else {
			return retMessage;
		}
	}

	/**
	 * メールデータインポート処理(1行）
	 * ※トランザクション
	 * @throws IOException
	 */
	public void importMail( final String[] csvline, final String storageFolderName, final Integer storageFolderCnt ) throws IOException, InterruptedException {

		// CSV情報の設定
		String mailDate = csvline[0];
		String fromAddress = csvline[1];
		String toAddress = csvline[2];
		String ccAddress = csvline[3];
		String bccAddress = csvline[4];
		String subject = csvline[5];
		String body = csvline[6];
		String tantou = csvline[7];
		String comment = csvline[8];

		HmProp hmProp = new HmProp();

		List<String> toAddList = new ArrayList<String>();					// 宛先アドレスリスト
	   	List<String> toInfoList = new ArrayList<String>();					// 宛先 アドレス・名称リスト
	   	List<String> ccAddList = new ArrayList<String>();					// CCアドレス
	   	List<String> ccInfoList = new ArrayList<String>();					// CC アドレス・名称リスト
	   	List<String> bccAddList = new ArrayList<String>();					// BCCアドレス
	   	List<String> bccInfoList = new ArrayList<String>();					// BCC アドレス・名称リスト

	   	Integer mdNo = null;
	   	String dateStrXml = null;
	   	String fromAddressXml = null;

	   	// 宛先(TO)情報作成
	   	if( false == GrStr.isBlank( toAddress ) ) {
	   		String[] address = toAddress.split(";");
	   		for( int i=0; i<address.length; i++ ) {
	   			if( false == GrStr.isBlank( address[i] ) ) {
	   				toAddList.add( address[i] );
	   			}
	   		}
	   	}
   		for( int i=0; i<toAddList.size(); i++ ) {
	   		toInfoList.add(	toAddList.get(i).replace( "\"", "" )  );

	   	}
	   	// 宛先(CC)情報作成
   		if( false == GrStr.isBlank( ccAddress ) ) {
	   		String[] address = ccAddress.split(";");
	   		for( int i=0; i<address.length; i++ ) {
	   			if( false == GrStr.isBlank( address[i] ) ) {
	   				ccAddList.add( address[i] );
	   			}
	   		}
	   	}
	   	for( int i=0; i<ccAddList.size(); i++ ) {
	   		ccInfoList.add( ccAddList.get(i).replace( "\"", "" )  );

	   	}
	   	// 宛先(BCC)情報作成
   		if( false == GrStr.isBlank( bccAddress ) ) {
	   		String[] address = bccAddress.split(";");
	   		for( int i=0; i<address.length; i++ ) {
	   			if( false == GrStr.isBlank( address[i] ) ) {
	   				bccAddList.add( address[i] );
	   			}
	   		}
	   	}
	   	for( int i=0; i<bccAddList.size(); i++ ) {
	   		bccInfoList.add( bccAddList.get(i).replace( "\"", "" )  );

	   	}

	   	String haUserId = null;
	   	if( false == GrStr.isBlank( tantou ) ) {
		   	HansokuUserDto hansokuUserDto =
				this.hansokuUserDao.selectByHaUserName( this.pCompanyCd, tantou );
			if( null != hansokuUserDto ) {
				haUserId = hansokuUserDto.getHaUserId();
			}
	   	}

		if( true == RECEIVE_DATA.equals( this.pImpMailFormat ) ) {

			// 受信メールデータTBL登録
			Integer maxRmdNo = this.receiptMailDataDao.selMaxRmdNo( this.pCompanyCd );
			ReceiptMailDataDto rmdDto = new ReceiptMailDataDto();
			rmdDto.setCompanyCd( this.pCompanyCd );
			rmdDto.setRmdNo( maxRmdNo + 1 );
			rmdDto.setRmdReceptDate( GrDate.strToTimestamp( mailDate, "yyyy/MM/dd HH:mm" ) );
			if( true == GrStr.isBlank( subject ) ) {
				rmdDto.setRmdSubject( "無題" );
			} else {
				if( 950 <= subject.length() ) {
		    		rmdDto.setRmdSubject( subject.substring( 0, 950 ) + "..." );
		    	} else {
		    		rmdDto.setRmdSubject( subject );
		    	}
			}
			rmdDto.setRmdFromAdd( fromAddress );
			rmdDto.setRmdFromName( fromAddress );
			rmdDto.setMpaNo( this.pImpMpaNo );
			rmdDto.setMpfNo( this.pImpMpfNo );
//			Integer mpsNo = this.mailProStatDao.selectByMpsName( this.pCompanyCd, this.pImpMpaNo, HmConst.MP_STD_STAT_YET );
			rmdDto.setMpsNo( this.pImpMpsNo );
			rmdDto.setHaUserId( haUserId );
			rmdDto.setRmdComment( comment );
			rmdDto.setRmdReadedFlg( true );
			rmdDto.setRmdStorageRecvName( storageFolderName );
			rmdDto.setRegUser( HmConst.BATCH_SYSTEM_USERID );
			rmdDto.setRegDate( GrDate.getSysTimestamp() );
			rmdDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
			rmdDto.setTimestamp( GrDate.getSysTimestamp() );
			this.receiptMailDataDao.insert( rmdDto );

			mdNo = rmdDto.getRmdNo();
			fromAddressXml = fromAddress;
			dateStrXml = GrDate.timestampToStr( rmdDto.getRmdReceptDate(), "yyyy/MM/dd HH:mm:ss" );

	    	// luceneインデックス更新予定TBLへの登録を行う。
		   	this.insertLuceneIndexAddRmd( rmdDto );

		} else {

			// 送信メールデータTBL登録
			SendMailDataDto smdDto = new SendMailDataDto();
			smdDto.setCompanyCd( this.pCompanyCd );
			String query = "SELECT NEXTVAL('send_mail_data_smd_no_" + this.pCompanyCd + "_seq') AS seq";
			smdDto.setSmdNo( this.sendMailDataDao.getNextvalSendMailDataSmdNoSeq( query ) );
			smdDto.setSmdSendDate( GrDate.strToTimestamp( mailDate, "yyyy/MM/dd HH:mm" ) );
			if( true == GrStr.isBlank( subject ) ) {
				smdDto.setSmdSubject( "無題" );
			} else {
				if( 950 <= subject.length() ) {
					smdDto.setSmdSubject( subject.substring( 0, 950 ) + "..." );
		    	} else {
		    		smdDto.setSmdSubject( subject );
		    	}
			}
			smdDto.setMpaNo( this.pImpMpaNo );
			smdDto.setMpfNo( this.pImpMpfNo );
			smdDto.setMpsNo( this.pImpMpsNo );
			smdDto.setHaUserId( haUserId );
			smdDto.setSmdComment( comment );
			smdDto.setSmdStorageSendName( storageFolderName );
			smdDto.setRegUser( HmConst.BATCH_SYSTEM_USERID );
			smdDto.setRegDate( GrDate.getSysTimestamp() );
			smdDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
			smdDto.setTimestamp( GrDate.getSysTimestamp() );
			this.sendMailDataDao.insert( smdDto );

			// 宛先(TO)TBL登録
			for( int i=0; i<toAddList.size(); i++ ) {
				MailToDto mailToDto = new MailToDto();
				mailToDto.setCompanyCd( this.pCompanyCd );
				mailToDto.setSmdNo( smdDto.getSmdNo() );
				mailToDto.setMtName( toAddList.get(i) );
				mailToDto.setMtAddress( toAddList.get(i) );
				mailToDto.setRegUser( HmConst.BATCH_SYSTEM_USERID );
				mailToDto.setRegDate( GrDate.getSysTimestamp() );
				mailToDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
				mailToDto.setTimestamp( GrDate.getSysTimestamp() );
				this.mailToDao.insert( mailToDto );
			}
			// 宛先(CC)TBL登録
			for( int i=0; i<ccAddList.size(); i++ ) {
				MailCcDto mailCcDto = new MailCcDto();
				mailCcDto.setCompanyCd( this.pCompanyCd );
				mailCcDto.setSmdNo( smdDto.getSmdNo() );
				mailCcDto.setMcName( ccAddList.get(i) );
				mailCcDto.setMcAddress( ccAddList.get(i) );
				mailCcDto.setRegUser( HmConst.BATCH_SYSTEM_USERID );
				mailCcDto.setRegDate( GrDate.getSysTimestamp() );
				mailCcDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
				mailCcDto.setTimestamp( GrDate.getSysTimestamp() );
				this.mailCcDao.insert( mailCcDto );
			}
			// 宛先(BCC)TBL登録
			for( int i=0; i<bccAddList.size(); i++ ) {
				MailBccDto mailBccDto = new MailBccDto();
				mailBccDto.setCompanyCd( this.pCompanyCd );
				mailBccDto.setSmdNo( smdDto.getSmdNo() );
				mailBccDto.setMbName( bccAddList.get(i) );
				mailBccDto.setMbAddress( bccAddList.get(i) );
				mailBccDto.setRegUser( HmConst.BATCH_SYSTEM_USERID );
				mailBccDto.setRegDate( GrDate.getSysTimestamp() );
				mailBccDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
				mailBccDto.setTimestamp( GrDate.getSysTimestamp() );
				this.mailBccDao.insert( mailBccDto );
			}

		   	mdNo = smdDto.getSmdNo();
			fromAddressXml = fromAddress;//mpaDto.getMpaMailAddress();
		   	dateStrXml = GrDate.timestampToStr( smdDto.getSmdSendDate(), "yyyy/MM/dd HH:mm:ss" );

	    	// luceneインデックス更新予定TBLへの登録を行う。
			this.insertLuceneIndexAddSmd( smdDto );
		}

        // メール内容をXML形式で保存
    	MailInfoDto miDto =
    		new MailInfoDto(
    				dateStrXml,																	// 日時
    				toInfoList,																	// 宛先(TO)情報
    				toAddList,																	// 宛先(TO)アドレス
    				ccInfoList,																	// 宛先(CC)情報
					ccAddList,																	// 宛先(CC)アドレス
					bccInfoList,																// 宛先(BCC)情報
					bccAddList,																	// 宛先(BCC)アドレス
    				null,																		// 差出人名
    				fromAddressXml,																// 差出人アドレス
    				true == GrStr.isBlank( subject ) ? "無題" : subject,						// 件名
    				null,//body.replace( "\n", "\r\n" ),												// 本文
    				HmConst.CONTENT_TYPE_PLAIN													// 本文部のコンテンツタイプ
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
    		storageFolderName +
    		File.separator +
    		mdNo;

    	GrFile.makeDirectory( filePass );

		// シリアライズ
		String serFileName = filePass + File.separator + mdNo + ".xml";
//		GrFile.serialize( serFileName, miDto );
		boolean serRet = this.serialize( serFileName, miDto, 1 );
		if( false == serRet ) {
//			throw new FileNotFoundException();
			clog.info("[importMail]FileNotFoundException発生の為、メールデータxmlファイル出力せず。[path = '"+serFileName+"']");
		}

		// 本文部をtxtファイルに出力
		body = body.replace( "\n", "\r\n" );
		this.outputBodyText( body, mdNo, storageFolderName );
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
			// 11/03/18 ootsubo ファイル作成と同期を取るよう修正
//			this.resultWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.hmMailDataIOLogic.getImportResultFilePath(this.pCompanyCd)), "UTF-8"));
			this.resultWriter = GrFile.getBufferedWriter( this.hmMailDataIOLogic.getImportResultFilePath( this.pCompanyCd ), "UTF-8", true );
		}

		String now = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy/MM/dd HH:mm:ss");

		this.resultWriter.write("[" + now + "]" + text);
		this.resultWriter.newLine();
		this.resultWriter.flush();
	}

	/**
	 * CSVReader作成
	 * @param
	 * @throws IOException
	 */
	private CSVReader getCsvLine(final String filePath, final String encode) throws IOException{

		CSVReader csvReader =
			new CSVReader(
					new InputStreamReader(
							new FileInputStream(filePath), encode ) );

		return csvReader;
	}

	/**
	 * 本文部をtxtファイルに出力
	 * (text/plain)
	 * @param message
	 */
	private void outputBodyText( final String body, final Integer mdNo, final String rsDirName )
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
    		rsDirName +
    		File.separator +
    		mdNo +
    		File.separator +
    		mdNo + ".txt";

		Writer fw = new OutputStreamWriter( new FileOutputStream( bodyTxtFilePath ), "utf-8" );

	    fw.write( body );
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
	 * @param hansokuUserDao 設定する hansokuUserDao
	 */
	public void setHansokuUserDao(HansokuUserDao hansokuUserDao) {
		this.hansokuUserDao = hansokuUserDao;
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