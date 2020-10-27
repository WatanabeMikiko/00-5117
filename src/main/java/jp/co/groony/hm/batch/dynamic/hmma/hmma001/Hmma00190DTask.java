package jp.co.groony.hm.batch.dynamic.hmma.hmma001;

import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;

import au.com.bytecode.opencsv.CSVReader;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HaUserDataTransitionDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HaUserDataTransitionDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.logic.HmHansokuUserLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;


/**
 * 販促ユーザ情報インポートタスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author ootsubo
*/
public class Hmma00190DTask extends HmDTask{

	/**
	 * 子クラス用のロガー
	 */
    private static Logger clog = Logger.getLogger(Hmma00190DTask.class);

    /**
     * 処理結果ファイルのライター
     */
	private BufferedWriter resultWriter;

    /**
     * 会社コード（パラメータ）
     */
    private Integer pCompanyCd;

    /**
     * 登録ユーザID（パラメータ）
     */
    private String pUserId;

    /**
     * 文字コード（パラメータ）
     */
    private String pImpCharset;

    /**
     * インポートタイプ（パラメータ）
     */
    private String pImpType;

    /**
     * ファイル名（パラメータ）
     */
    private String pImpFileName;

    /**
     * 項目との関連付（パラメータ）
     */
    private String colRefStr;

    /**
     * 店舗グループNO（パラメータ）
     */
    private Integer pImpTenpoGroupNo;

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
	 * 販促ユーザデータ移行管理TBL DAO
	 */
	private HaUserDataTransitionDao haUserDataTransitionDao;

	/**
	 * 販促ユーザTBL DAO
	 */
	private HansokuUserDao hansokuUserDao;

	/**
	 * 汎用マスタTBL DAO
	 */
	private HanyouMastDao hanyouMastDao;

	/**
	 * 販促ユーザ共通ロジック
	 */
	private HmHansokuUserLogic hmHansokuUserLogic;

	/**
	 * 会社TBL DAO
	 */
	private CompanyDao companyDao;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 */
	public Hmma00190DTask(String name) {

		// スレッド名称を設定
		super(name);
	}

	/**
	 * 汎用マスタからアプリケーション利用アカウント数を取得
	 * @param appAccunt
	 * @return
	 */
	private int getAppAccunt( final Integer appAccunt ) {

		HanyouMastDto hmDto =
			this.hanyouMastDao.selectById(HmConst.HCD_APP_ACCUNT, String.valueOf(appAccunt));

		if( null != hmDto ) {
			if( HmConst.APP_ACCUNT_KBN_3.equals( hmDto.getItemCd() ) ) {
				return HmConst.APP_ACCUNT_LIMIT3;
			} else if( HmConst.APP_ACCUNT_KBN_6.equals( hmDto.getItemCd() ) ) {
				return HmConst.APP_ACCUNT_LIMIT6;
			} else if( HmConst.APP_ACCUNT_KBN_9.equals( hmDto.getItemCd() ) ) {
				return HmConst.APP_ACCUNT_LIMIT9;
			}
		}

		return appAccunt == null ? 0 : appAccunt;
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

		clog.info("[executeTask]ユーザ情報インポートタスクを開始します。---------------------------------------------");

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

				// ユーザ登録上限数を取得
				CompanyDto companyDto = this.companyDao.selectById( this.pCompanyCd );
				int limitCnt = this.getAppAccunt(companyDto.getCoAppAccunt());
				// 現在登録されているユーザ数を取得
				int insertedCnt = this.hansokuUserDao.selectCntByCompanyCd( this.pCompanyCd, null, null, null, null, null, null );
//				// インポートCSVファイルの行数を取得
//				allcnt =
//					GrFile.getTextLine( this.hmHansokuUserLogic.getImportFilePath( this.pCompanyCd ), this.pImpCharset );
				// インポートCSVファイルリーダーの生成
				csvReader = this.getCsvLine( this.hmHansokuUserLogic.getImportFilePath( this.pCompanyCd, this.pUserId, this.pImpFileName ), this.pImpCharset );
				csvLines = csvReader.readAll();
				csvReader.close();
				// インポートCSVファイルの行数を取得
				allcnt = csvLines == null ? 0 : csvLines.size();
				writeResultFile( "インポート予定件数 = " + String.valueOf( allcnt ) + "件" );
				this.haUserDataTransitionDao.updateImportAllcnt(
						this.pCompanyCd,
						Integer.valueOf(allcnt),
						HmConst.BATCH_SYSTEM_USERID );

				if( null == csvLines ) {
					return true;
				}

				// インポートしようとしているユーザ数が登録上限数内の場合
				if( limitCnt >= ( insertedCnt + allcnt ) ) {

					// インポートCSVファイルリーダーの生成
					csvReader =
						new CSVReader(
								new InputStreamReader(
										new FileInputStream(
												this.hmHansokuUserLogic.getImportFilePath( this.pCompanyCd, this.pUserId, this.pImpFileName ) ),
												this.pImpCharset) );

					//////////////////////////////////////////////////////////////
					// インポートループ
					//////////////////////////////////////////////////////////////
					for( String[] csvline : csvLines ) {
						try {

							//2010/06/05 ikemoto 項目の関連付け
							csvline = reOrderColumns(csvline);

							// データチェック
							String valiMessage;
							if( null != ( valiMessage = this.validateData( csvline ) ) ) {
				        		writeResultFile( "データエラーのためインポートしません[行番号=" + String.valueOf(endcnt+1) + "]" + valiMessage );
								this.importErrFlg = true;
								errcnt += 1;
								continue;
							}

							// レコード処理
							this.impotrHaUserRecode( csvline );

			        	} catch( NotSingleRowUpdatedRuntimeException e ) {
							this.exceptionPrint( e );
							this.importErrFlg = true;
							errcnt += 1;
							clog.error("[executeTask]インポート処理で排他制御エラー[行番号=" + String.valueOf(endcnt+1) + "]");
			        		continue;
			        	} catch( Exception e ) {
							this.exceptionPrint( e );
							this.importErrFlg = true;
							errcnt += 1;
							clog.error("[executeTask]インポート処理で予期しない例外発生[行番号=" + String.valueOf(endcnt+1) + "]");
			        		continue;
			        	} finally {
			        		endcnt++;
				        	if( ( 0 != endcnt && 0 == endcnt%100 ) || ( allcnt == endcnt ) ) {
					        	// 進捗を更新
				        		this.updImportProgress( allcnt, endcnt, errcnt );
				        		writeResultFile("インポート中 ： " + endcnt + "件完了（内" + String.valueOf(errcnt) + "件エラー）");
				        	}
			        	}
					}
				} else {
					writeResultFile("登録上限数を超過するためインポート出来ません。（登録上限数：" + String.valueOf(limitCnt) + "件　現在の登録ユーザ数：" + String.valueOf(insertedCnt) + "件）");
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
				writeResultFile("ユーザ情報インポート処理完了（予期しない例外）");
				clog.error("[executeTask]ユーザ情報インポートタスクを終了します。（予期しない例外）--------------------------");
			} else if( this.cancelFlg ) {
				writeResultFile("ユーザ情報インポート処理完了（キャンセル）");
				clog.warn("[executeTask]ユーザ情報インポートタスクを終了します。（キャンセル）-------------------------------");
			} else if( this.importErrFlg ) {
				writeResultFile("ユーザ情報インポート処理完了（エラーあり）");
				clog.warn("[executeTask]ユーザ情報インポートタスクを終了します。（エラーあり）---------------------------");
			} else {
				writeResultFile("ユーザ情報インポート処理完了（正常）");
				clog.info("[executeTask]ユーザ情報通知メール配信タスクを終了します。（正常）-------------------------------------");
			}

			if( null != csvReader ) {
				// インポートCSVファイルのクローズ
				csvReader.close();
				csvReader = null;
			}
			if( null != this.resultWriter ) {
				// 処理結果ファイルのクローズ
				this.resultWriter.close();
			}
		}

		return true;
	}


	/**
	 * 顧客項目の関連付けにより項目の並び順を変える
	 *
	 * @param kyaColumns
	 * @param colRefStr
	 * @return
	 */
	private String[] reOrderColumns(String[] usrColumns) {

		List<String> bufList = new ArrayList<String>();
		String[] retStr = new String[5];

		String[] colNum = this.colRefStr.split(",");
		Integer idx = null;

        //名前
		if (!GrStr.isBlank(colNum[0])) {
			idx = new Integer(colNum[0]);
			bufList.add(usrColumns[idx]);
		} else {
			bufList.add("");
		}
        //ログインID
		if (!GrStr.isBlank(colNum[1])) {
			idx = new Integer(colNum[1]);
			bufList.add(usrColumns[idx]);
		} else {
			bufList.add("");
		}
        //パスワード
		if (!GrStr.isBlank(colNum[2])) {
			idx = new Integer(colNum[2]);
			bufList.add(usrColumns[idx]);
		} else {
			bufList.add("");
		}
        //メールアドレス
		if (!GrStr.isBlank(colNum[3])) {
			idx = new Integer(colNum[3]);
			bufList.add(usrColumns[idx]);
		} else {
			bufList.add("");
		}
        //備考
		if (!GrStr.isBlank(colNum[4])) {
			idx = new Integer(colNum[4]);
			bufList.add(usrColumns[idx]);
		} else {
			bufList.add("");
		}

		for (int i = 0; i < bufList.size(); i++) {
			retStr[i] = bufList.get(i);
		}
		return retStr;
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
		this.pImpType = this.getDtParamString(3);
		this.pImpFileName = this.getDtParamString(4);
		this.colRefStr = this.getDtParamString(5);						// 顧客項目との関連付け
		this.pImpTenpoGroupNo = this.getDtParamInteger(6);	//店舗グループNO
		this.pUserId = this.getDtParamString(7);	//登録ユーザID

		writeResultFile("ユーザ情報インポート処理開始");

		// 販促ユーザ情報移行管理レコードの取得
		HaUserDataTransitionDto haUserDataTransitionDto =
			this.haUserDataTransitionDao.selectById( this.pCompanyCd );

		//インポートステータスの更新
		if( true == HmConst.HAUSER_IMPEXP_STS_INDICATE.equals( haUserDataTransitionDto.getHaImportStatus() ) ) {
			//[処理指示]　→　[処理中]に更新
			this.haUserDataTransitionDao.updateImportStatus( this.pCompanyCd, HmConst.HAUSER_IMPEXP_STS_IN, HmConst.BATCH_SYSTEM_USERID );
		} else {
			//[処理指示]でなければタスク終了（データ論理エラー）
			clog.error("[initProc]インポートステータス不正[" + haUserDataTransitionDto.getHaImportStatus() + "]");
			return false;
		}

		clog.info("[initProc]ユーザ情報インポートタスク初期処理完了[会社CD=" + this.pCompanyCd + "]");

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
		if( 5 != csvline.length ) {
			retMessage += "{項目数不正}";
		} else {
			// 1.名前[必須]
			String haUserName = csvline[0];
			if( true == GrStr.isBlank( haUserName ) ) {
				retMessage += "{名前：未設定}";
			} else if( 100 < haUserName.length() ) {
				retMessage += "{名前：文字数オーバー}";
			}

			// 2.ログインID[必須]
			String haUserId = csvline[1];
			if( true == GrStr.isBlank( haUserId ) ) {
				retMessage += "{ログインID：未設定}";
			} else if( false == GrStr.isMatchRegularExpression( haUserId, "[0-9a-zA-Z]+(-[0-9a-zA-Z]+)*" ) ) {
				retMessage += "{ログインID：書式エラー}";
			} else if( 30 < haUserId.length() ) {
				retMessage += "{ログインID：文字数オーバー}";
			}
			HansokuUserDto haUserDto =
				this.hansokuUserDao.selectById( this.pCompanyCd, haUserId );
			if( null != haUserDto ) {
				if( true == HmConst.HAUSER_IMP_TYPE_NOT_OVERWRITE.equals( this.pImpType ) ){
					retMessage += "{ログインID：重複}";
				}
			}

			// 3.パスワード[必須]
			String haPass = csvline[2];
			if( true == GrStr.isBlank( haPass ) ) {
				retMessage += "{パスワード：未設定}";
			} else if( false == GrStr.isMatchRegularExpression( haPass, HmConst.PATTERN_HA_USER_IDPASS ) ) {
				retMessage += "{パスワード：書式エラー}";
			} else if( 30 < haPass.length() ) {
				retMessage += "{パスワード：文字数オーバー}";
			}

			// 4.メールアドレス[任意]
			String haUserMail = csvline[3];
			if( false == GrStr.isBlank( haUserMail ) ) {
				if( false == GrStr.isMatchRegularExpression( haUserMail, HmConst.PATTERN_MAIL_ADDRESS ) ) {
					retMessage += "{メールアドレス：書式エラー}";
				} else if ( 100 < haUserMail.length() ) {
					retMessage += "{メールアドレス：文字数オーバー}";
				}
			}

			// 5.備考[任意]
			String haUserBikou = csvline[4];
			if( false == GrStr.isBlank( haUserBikou ) ) {
				if ( 1000 < haUserBikou.length() ) {
					retMessage += "{備考：文字数オーバー}";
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
	 * 販促ユーザインポート処理(1行）
	 * ※トランザクション
	 * @throws IOException
	 */
	public void impotrHaUserRecode( String[] csvline ) throws IOException,NotSingleRowUpdatedRuntimeException{

		// CSV情報の設定
		String haUserName = csvline[0];
		String haUserId = csvline[1];
		String haPass = csvline[2];
		String haUserMail = csvline[3];
		String haUserBikou = csvline[4];

		HansokuUserDto haUserDto =
			this.hansokuUserDao.selectById( this.pCompanyCd, haUserId );
		if( null == haUserDto ) {
			// 登録処理
			HansokuUserDto haUserInsDto = new HansokuUserDto();
			haUserInsDto.setCompanyCd( this.pCompanyCd );
			haUserInsDto.setHaUserName( haUserName );
			haUserInsDto.setHaUserId( haUserId );
			haUserInsDto.setHaPass( haPass );
			if (!GrStr.isBlank(haUserMail)) {
				haUserInsDto.setHaUserMail( haUserMail );
			} else {
				haUserInsDto.setHaUserMail(null);
			}
			haUserInsDto.setRoleKbn( HmConst.USER_ROLE_NORMAL );
			if (!GrStr.isBlank(haUserBikou)) {
				haUserInsDto.setHaUserBikou( haUserBikou );
			} else {
				haUserInsDto.setHaUserBikou(null);
			}
			haUserInsDto.setRegUser( HmConst.BATCH_SYSTEM_USERID );
			haUserInsDto.setRegDate( GrDate.getSysTimestamp() );
			haUserInsDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
			haUserInsDto.setTimestamp( GrDate.getSysTimestamp() );
			haUserInsDto.setHaPassUpdDate( GrDate.getSysTimestamp() );
			haUserInsDto.setHaTodoTakeOverKbn( HmConst.TI_TAKE_OVER_KBN_AUTO );
			haUserInsDto.setTenpoGroupNo( this.pImpTenpoGroupNo );					//店舗グループNO
			haUserInsDto.setReservationWebPriority(this.hansokuUserDao.selectMaxReservationWebPriorityByCompanyCd(this.pCompanyCd) + 1);//WEB予約優先順位設定
			// 登録
			this.hansokuUserDao.insert( haUserInsDto );

		} else {
			if( true == HmConst.HAUSER_IMP_TYPE_OVERWRITE.equals( this.pImpType ) ) {
				// インポート区分が「上書き」の場合は更新。
				if( false == haUserDto.getHaPass().equals( haPass ) ) {
					haUserDto.setHaPassUpdDate( GrDate.getSysTimestamp() );
				}
				haUserDto.setHaUserName( haUserName );
				haUserDto.setHaUserId( haUserId );
				haUserDto.setHaPass( haPass );
				if (!GrStr.isBlank(haUserMail)) {
					haUserDto.setHaUserMail( haUserMail );
				} else {
					haUserDto.setHaUserMail(null);
				}
				if (!GrStr.isBlank(haUserBikou)) {
					haUserDto.setHaUserBikou( haUserBikou );
				} else {
					haUserDto.setHaUserBikou(null);
				}
				haUserDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
				// 更新（排他制御エラーは上位でキャッチ）
				this.hansokuUserDao.update( haUserDto );
			}else{
				//何もしない
/*データ件数によっては処理結果ファイルが膨大になる可能性があるため出力しないことにする・・
				writeResultFile("同一ログインIDデータがあるため登録しません。[ログインID=" + haUserId + "]");
*/
			}
		}
	}

	/**
	 * 進捗更新（インポート済み件数、エラー件数、進捗(%)）
	 * ※トランザクション
	 */
	public void updImportProgress(final int allcnt, final int endcnt, final int errcnt) {

    	this.haUserDataTransitionDao.updateImportCnt(this.pCompanyCd, new Integer(endcnt), HmConst.BATCH_SYSTEM_USERID);
    	this.haUserDataTransitionDao.updateImportErrcnt(this.pCompanyCd, new Integer(errcnt), HmConst.BATCH_SYSTEM_USERID);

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
    	this.haUserDataTransitionDao.updateImportPercent( this.pCompanyCd, per, HmConst.BATCH_SYSTEM_USERID );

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
			this.haUserDataTransitionDao.updateImportStatus( this.pCompanyCd, HmConst.HAUSER_IMPEXP_STS_ERREND, HmConst.BATCH_SYSTEM_USERID );
		} else if(this.cancelFlg) {
			//[ 処理キャンセル]に更新
			this.haUserDataTransitionDao.updateImportStatus( this.pCompanyCd, HmConst.HAUSER_IMPEXP_STS_CANCEL, HmConst.BATCH_SYSTEM_USERID );
		} else {
			// [処理済み]に更新
			this.haUserDataTransitionDao.updateImportStatus( this.pCompanyCd, HmConst.HAUSER_IMPEXP_STS_END, HmConst.BATCH_SYSTEM_USERID );
		}
		// 進捗を100%に更新
		this.haUserDataTransitionDao.updateImportPercent( this.pCompanyCd, 100, HmConst.BATCH_SYSTEM_USERID );
		// インポート日時を更新
		this.haUserDataTransitionDao.updateImportDatetime( this.pCompanyCd, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID, this.pImpFileName );

		clog.info("[endProc]ユーザ情報インポートタスク終了処理完了[会社CD:" + this.pCompanyCd + "]" );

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
//			this.resultWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.hmHansokuUserLogic.getImportResultFilePath(this.pCompanyCd)), "UTF-8"));
			this.resultWriter = GrFile.getBufferedWriter( this.hmHansokuUserLogic.getImportResultFilePath( this.pCompanyCd ), "UTF-8", true );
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
	 * @param haUserDataTransitionDao 設定する haUserDataTransitionDao
	 */
	public void setHaUserDataTransitionDao(
			HaUserDataTransitionDao haUserDataTransitionDao) {
		this.haUserDataTransitionDao = haUserDataTransitionDao;
	}

	/**
	 * @param hansokuUserDao 設定する hansokuUserDao
	 */
	public void setHansokuUserDao(HansokuUserDao hansokuUserDao) {
		this.hansokuUserDao = hansokuUserDao;
	}

	/**
	 * @param companyDao 設定する companyDao
	 */
	public void setCompanyDao(CompanyDao companyDao) {
		this.companyDao = companyDao;
	}

	/**
	 * @param hmHansokuUserLogic 設定する hmHansokuUserLogic
	 */
	public void setHmHansokuUserLogic(HmHansokuUserLogic hmHansokuUserLogic) {
		this.hmHansokuUserLogic = hmHansokuUserLogic;
	}

	/**
	 * @param hanyouMastDao 設定する hanyouMastDao
	 */
	public void setHanyouMastDao(HanyouMastDao hanyouMastDao) {
		this.hanyouMastDao = hanyouMastDao;
	}
}