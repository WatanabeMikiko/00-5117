package jp.co.groony.hm.batch.dynamic.hmma.hmma016;

import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.MailProTemplateDao;
import jp.co.groony.hm.dao.MailTemplateDataTransitionDao;
import jp.co.groony.hm.dto.MailProTemplateDto;
import jp.co.groony.hm.dto.MailTemplateDataTransitionDto;
import jp.co.groony.hm.logic.HmMailTemplateDataIOLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;

import au.com.bytecode.opencsv.CSVReader;


/**
 * メールテンプレートデータインポートタスク
 * 
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *  
 * @author ootsubo
*/
public class Hmma01696DTask extends HmDTask{

	/**
	 * 子クラス用のロガー
	 */
    private static Logger clog = Logger.getLogger(Hmma01696DTask.class);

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
     * ファイル名（パラメータ）
     */
    private String pImpFileName;
    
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
	 * メールテンプレートデータ移行管理TBL DAO
	 */
	private MailTemplateDataTransitionDao mailTemplateDataTransitionDao;
	
	/**
	 * メールテンプレートデータインポート・エクスポートに関する共通ロジック
	 */
	private HmMailTemplateDataIOLogic hmMailTemplateDataIOLogic;
	
	/**
	 * メールテンプレートテーブルDAO
	 */
	private MailProTemplateDao mailProTemplateDao;
	
	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 * 
	 * @param name	：スレッド名称
	 */	
	public Hmma01696DTask(String name) {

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

		clog.info("[executeTask]メールテンプレートデータインポートタスクを開始します。---------------------------------------------");

		// 初期化
		this.cancelFlg = false;
		this.exceptionFlg = false;
		this.importErrFlg = false;
		
		// カウンタ
		int allcnt = 0;		//インポート予定件数（CSVファイル行数）
		int endcnt = 0;		//処理済み件数（正常、エラー含むトータル処理件数）
		int errcnt = 0;		//処理エラー件数
		
		CSVReader csvReader = null;
		List<String[]> csvLines = null;
		try {
			// タスク初期処理
			if( true == this.initProc() ) {
				
				// インポートCSVファイルリーダーの生成
				csvReader = this.getCsvLine( this.hmMailTemplateDataIOLogic.getImportFilePath( this.pCompanyCd, this.pImpFileName ), this.pImpCharset );
				
				csvLines = csvReader.readAll();
				
				// インポートCSVファイルの行数を取得
				allcnt = csvLines == null ? 0 : csvLines.size();

				writeResultFile( "インポート予定件数 = " + String.valueOf( allcnt ) + "件" );
				this.mailTemplateDataTransitionDao.updateImportAllcnt( 
						this.pCompanyCd, 
						Integer.valueOf(allcnt), 
						HmConst.BATCH_SYSTEM_USERID );
				
				if( null == csvLines ) {
					return true;
				}
				
				//////////////////////////////////////////////////////////////
				// インポートループ
				//////////////////////////////////////////////////////////////
		    	int end = 0;
				for( String[] csvline : csvLines ) {
					
					if( end > 0 ) {
						break;
					}
					
					try {
						String valiMessage;
						
						// データ処理
						if( null != ( valiMessage = this.validateData( csvline ) ) ) {
			        		writeResultFile( "データエラーのためインポートしません[行番号=" + String.valueOf(endcnt+1) + "]" + valiMessage );
							this.importErrFlg = true;
							errcnt += 1;
							continue;
						}
						
						// レコード処理
						this.importMailTemplate( csvline );
			        		
		        	} catch( NotSingleRowUpdatedRuntimeException e ) {
						this.exceptionPrint( e );
						this.importErrFlg = true;
						errcnt += 1;
						clog.error("[executeTask]インポート処理で排他制御エラー[行番号=" + String.valueOf(endcnt+1) + "]");
						writeResultFile("インポート処理で排他制御エラー[行番号=" + String.valueOf(endcnt+1) + "]");
		        		continue;
		        	} catch( Exception e ) {
						this.exceptionPrint( e );
						this.importErrFlg = true;
						errcnt += 1;
						clog.error("[executeTask]インポート処理で予期しない例外発生[行番号=" + String.valueOf(endcnt+1) + "]");
						writeResultFile("インポート処理で予期しない例外発生[行番号=" + String.valueOf(endcnt+1) + "]");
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
				writeResultFile("メールテンプレートデータインポート処理完了（予期しない例外）");
				clog.error("[executeTask]メールテンプレートデータインポートタスクを終了します。（予期しない例外）--------------------------");
			} else if( this.cancelFlg ) {
				writeResultFile("メールテンプレートデータインポート処理完了（キャンセル）");
				clog.warn("[executeTask]メールテンプレートデータインポートタスクを終了します。（キャンセル）-------------------------------");
			} else if( this.importErrFlg ) {
				writeResultFile("メールテンプレートデータインポート処理完了（エラーあり）");
				clog.warn("[executeTask]メールテンプレートデータインポートタスクを終了します。（エラーあり）---------------------------");
			} else {
				writeResultFile("メールテンプレートデータインポート処理完了（正常）");
				clog.info("[executeTask]メールテンプレートデータインポートタスクを終了します。（正常）-------------------------------------");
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
		this.pImpFileName = this.getDtParamString(3);
		
		writeResultFile("メールテンプレートデータインポート処理開始");

		// メールテンプレートデータ移行管理レコードの取得
		MailTemplateDataTransitionDto mailTemplateDataTransitionDto = 
			this.mailTemplateDataTransitionDao.selectById( this.pCompanyCd );

		//インポートステータスの更新
		if( true == HmConst.MAIL_IMPEXP_STS_INDICATE.equals( mailTemplateDataTransitionDto.getMailTmpImportStatus() ) ) {
			//[処理指示]　→　[処理中]に更新
			this.mailTemplateDataTransitionDao.updateImportStatus( this.pCompanyCd, HmConst.MAIL_TEMPLATE_IMPEXP_STS_IN, HmConst.BATCH_SYSTEM_USERID );
		} else {
			//[処理指示]でなければタスク終了（データ論理エラー）
			clog.error("[initProc]インポートステータス不正[" + mailTemplateDataTransitionDto.getMailTmpImportStatus() + "]");
			return false;
		}

		clog.info("[initProc]メールテンプレートデータインポートタスク初期処理完了[会社CD=" + this.pCompanyCd + "]");
		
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
		if( 3 != csvline.length ) {
			retMessage += "{項目数不正}";
		} else {
			String mptName = null;
			String mptTitle = null;
			String mptText = null;
			
			mptName = csvline[0];
			mptTitle = csvline[1];
			mptText = csvline[2];
			
			// テンプレート名[必須]
			if( true == GrStr.isBlank( mptName ) ) {
				retMessage += "{テンプレート名：未設定}";
			} else {
				if( 100 < mptName.length() ) {
					retMessage += "{テンプレート名：文字数オーバー}";
				}
			}
			
			// 件名
			if( 400 < mptTitle.length() ) {
				retMessage += "{件名：文字数オーバー}";
			}
			
			// 本文
			if( 4000 < mptText.length() ) {
				retMessage += "{本文：文字数オーバー}";
			}
		}
		
		if( true == GrStr.isBlank( retMessage ) ) {
			return null; 
		} else {
			return retMessage;
		}
	}
	
	/**
	 * メールテンプレートデータインポート処理(1行）
	 * ※トランザクション
	 * @throws IOException 
	 */
	public void importMailTemplate( String[] csvline ) throws IOException, InterruptedException {

		// CSV情報の設定
		String mptName = csvline[0];
		String mptTitle = csvline[1];
		String mptText = csvline[2];
	   	
		// メールテンプレートデータTBL登録
		MailProTemplateDto mailProTemplateDto = new MailProTemplateDto();
		mailProTemplateDto.setCompanyCd( this.pCompanyCd );
		mailProTemplateDto.setMptName( mptName );
		mailProTemplateDto.setMptTitle( mptTitle );
		mailProTemplateDto.setMptText( mptText );
		mailProTemplateDto.setMptMailFormat( HmConst.SMG_SEND_FORMAT_TEXT );
		mailProTemplateDto.setRegUser( HmConst.BATCH_SYSTEM_USERID );
		mailProTemplateDto.setRegDate( GrDate.getSysTimestamp() );
		mailProTemplateDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
		mailProTemplateDto.setTimestamp( GrDate.getSysTimestamp() );
		
		this.mailProTemplateDao.insert( mailProTemplateDto );
	}
	
	/**
	 * 進捗更新（インポート済み件数、エラー件数、進捗(%)）
	 * ※トランザクション
	 */
	public void updImportProgress(final int allcnt, final int endcnt, final int errcnt) {

    	this.mailTemplateDataTransitionDao.updateImportCnt(this.pCompanyCd, new Integer(endcnt), HmConst.BATCH_SYSTEM_USERID);
    	this.mailTemplateDataTransitionDao.updateImportErrcnt(this.pCompanyCd, new Integer(errcnt), HmConst.BATCH_SYSTEM_USERID);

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
    	this.mailTemplateDataTransitionDao.updateImportPercent( this.pCompanyCd, per, HmConst.BATCH_SYSTEM_USERID );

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
			this.mailTemplateDataTransitionDao.updateImportStatus( this.pCompanyCd, HmConst.MAIL_TEMPLATE_IMPEXP_STS_ERREND, HmConst.BATCH_SYSTEM_USERID );
		} else if(this.cancelFlg) {
			//[ 処理キャンセル]に更新
			this.mailTemplateDataTransitionDao.updateImportStatus( this.pCompanyCd, HmConst.MAIL_TEMPLATE_IMPEXP_STS_CANCEL, HmConst.BATCH_SYSTEM_USERID );
		} else {
			// [処理済み]に更新
			this.mailTemplateDataTransitionDao.updateImportStatus( this.pCompanyCd, HmConst.MAIL_TEMPLATE_IMPEXP_STS_END, HmConst.BATCH_SYSTEM_USERID );
		}
		// 進捗を100%に更新
		this.mailTemplateDataTransitionDao.updateImportPercent( this.pCompanyCd, 100, HmConst.BATCH_SYSTEM_USERID );
		// インポート日時を更新
		this.mailTemplateDataTransitionDao.updateImportDatetime( this.pCompanyCd, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID, this.pImpFileName );
		
		clog.info("[endProc]メールテンプレートデータインポートタスク終了処理完了[会社CD:" + this.pCompanyCd + "]" );
		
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
//			this.resultWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.hmMailTemplateDataIOLogic.getImportResultFilePath(this.pCompanyCd)), "UTF-8"));
			this.resultWriter = GrFile.getBufferedWriter( this.hmMailTemplateDataIOLogic.getImportResultFilePath( this.pCompanyCd ), "UTF-8", true );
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
	 * @param mailProTemplateDao 設定する mailProTemplateDao
	 */
	public void setMailProTemplateDao(MailProTemplateDao mailProTemplateDao) {
		this.mailProTemplateDao = mailProTemplateDao;
	}

	/**
	 * @param hmMailTemplateDataIOLogic 設定する hmMailTemplateDataIOLogic
	 */
	public void setHmMailTemplateDataIOLogic(
			HmMailTemplateDataIOLogic hmMailTemplateDataIOLogic) {
		this.hmMailTemplateDataIOLogic = hmMailTemplateDataIOLogic;
	}

	/**
	 * @param mailTemplateDataTransitionDao 設定する mailTemplateDataTransitionDao
	 */
	public void setMailTemplateDataTransitionDao(
			MailTemplateDataTransitionDao mailTemplateDataTransitionDao) {
		this.mailTemplateDataTransitionDao = mailTemplateDataTransitionDao;
	}
}