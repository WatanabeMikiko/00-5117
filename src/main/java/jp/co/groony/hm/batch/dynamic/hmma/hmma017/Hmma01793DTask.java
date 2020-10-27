package jp.co.groony.hm.batch.dynamic.hmma.hmma017;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.ConsumerKbnDao;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PosTermDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDataTransitionDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dao.SalesDetailsTaxDao;
import jp.co.groony.hm.dao.SalesGroupDao;
import jp.co.groony.hm.dao.SalesTaxDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PosTermDto;
import jp.co.groony.hm.dto.SalesDataTransitionDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesGroupDto;
import jp.co.groony.hm.dto.SalesTaxDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;

import au.com.bytecode.opencsv.CSVReader;

/**
 * 顧客データインポートタスク
 *
 * ※HmTaskを継承する。 ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author hamada
 */
public class Hmma01793DTask extends HmDTask {

	/**
	 * 子クラス用のロガー
	 */
	private static Logger clog = Logger.getLogger(Hmma01793DTask.class);

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public HmProp hmProp;

	/**
	 * ダイナミックタスク制御テーブルDAO
	 */
	public DynamicTaskDao dtDao;

	/**
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 会社テーブルDAO
	 */
	public CompanyDao companyDao;

	/**
	 * 店舗テーブルDAO
	 */
	public OfficeDao officeDao;

	/**
	 * POS端末テーブルDAO
	 */
	public PosTermDao posTermDao;

	/**
	 * 売上データ移行管理TBL
	 */
	public SalesDataTransitionDao salesDataTransitionDao;

	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 販促ユーザテーブルDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 売上テーブルDAO
	 */
	public SalesDao salesDao;

	/**
	 * 売上消費税DAO
	 */
	public SalesTaxDao salesTaxDao;

	/**
	 * 売上明細テーブルDAO
	 */
	public SalesDetailsDao salesDetailDao;

	/**
	 * 売上グループテーブルDAO
	 */
	public SalesGroupDao salesGroupDao;

	/**
	 * 商品マスタテーブルDAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 年代種別テーブルDAO
	 */
	public ConsumerKbnDao consumerKbnDao;

	/**
	 * 売上明細消費税DAO
	 */
	public SalesDetailsTaxDao salesDetailsTaxDao;

	/**
	 * 予期しない例外有無
	 */
	private boolean exceptionFlg;

    /**
     * インポートエラー有無
     */
	private boolean importErrFlg;

    /**
     * キャンセル有無
     */
	private boolean cancelFlg;

    /**
     * 処理結果ファイルのライター
     */
	private BufferedWriter resultWriter;

	/**
	 * エラーメッセージ
	 */
	private String valiMessage;

	/**
	 * エラーメッセージ
	 */
	private String valiDetailMessage;

	/**
	 * エラーメッセージ(重複専用)
	 */
	private String valiSameMessage;

	/**
	 * エラーメッセージ(重複専用)
	 */
	private String valiSameDetaliMessage;

	/**
	 * Hmサブシステム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * salesデータのsalesNo
	 */
	public String[] salesNo;

	/**
	 * コンストラクタ ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name：スレッド名称
	 * @param companyCd：会社コード
	 */
	public Hmma01793DTask(String name) {

		// スレッド名称を設定
		super(name);
	}

	/**
	 * 顧客データインポートタスク処理
	 *
	 * @return 本タスクではtrue（正常終了）のみ
	 * @throws 本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 */
	public boolean executeTask() throws Exception {

		clog.info("[executeTask]売上データインポートタスクを開始します。---------------------------------------------");

		try {

			// 初期処理
			this.cancelFlg = this.initProc();

			if( false == this.cancelFlg ) {
				// 売上データインポート
				this.importSales();
			}
		} catch (Exception e) {
			this.exceptionPrint(e);
			this.exceptionFlg = true;
		} finally {
			// 終了処理
			this.endProc();

			if( null != this.resultWriter ) {
				// 処理結果ファイルのクローズ
				this.resultWriter.close();
			}
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");

		return true;
	}

	/**
	 * 売上データインポート
	 *
	 */
	public void importSales() throws IOException {

		final DynamicTaskDto dtDto =
			this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final Integer companyCd = Integer.valueOf( dtDto.getDtParam1() );	// 会社コード
		final String encodeKbn = dtDto.getDtParam5();						// エンコード区分
		final String importType = dtDto.getDtParam6();						// インポートタイプ
		final String colRefStr = dtDto.getDtParam8();						// 顧客項目との関連付け

		// 売上データインポートファイルパス
		String salesImpTmpFilePath = this.getCsvTempFilePath();

		FileInputStream is = new FileInputStream( salesImpTmpFilePath );
		InputStreamReader in;

		// エンコードの設定
		HanyouMastDto hanyouMastDto =
			this.hanyouMastDao.selectById( HmConst.HCD_KOKYKU_IMPORT_ENCODE, encodeKbn );
		String encode = null;
		if( null != hanyouMastDto ) {
			encode = hanyouMastDto.getItemName();
		}
		if( null != encode ) {
			in = new InputStreamReader( is, encode );
		} else {
			// 文字コード指定なしの場合、プラットフォームに依存したデフォルト文字コードで読み出される。
			in = new InputStreamReader( is );
		}

		// 売上明細データインポートファイルパス
		String salesDetailImpTmpFilePath = this.getCsvTempDetailFilePath();

		FileInputStream is2 = new FileInputStream( salesDetailImpTmpFilePath );
		InputStreamReader in2;

		// エンコードの設定
		if( null != hanyouMastDto ) {
			encode = hanyouMastDto.getItemName();
		}
		if( null != encode ) {
			in2 = new InputStreamReader( is2, encode );
		} else {
			// 文字コード指定なしの場合、プラットフォームに依存したデフォルト文字コードで読み出される。
			in2 = new InputStreamReader( is2 );
		}

		// 初期化
		this.cancelFlg = false;
		this.exceptionFlg = false;
		this.importErrFlg = false;
		// カウンタ
		int allSaleCnt = 0;			//売上データインポート予定件数（CSVファイル行数）
		int allDetailCnt = 0;		//売上明細データインポート予定件数（CSVファイル行数）
		int allCnt = 0;
//		int endcnt = 0;		//処理済み件数（正常、エラー含むトータル処理件数）
		int errcnt = 0;		//処理エラー件数
		CSVReader csvReader = new CSVReader( in );
		List<String[]> csvLines = null;

		CSVReader csvReader2 = new CSVReader( in2 );
		List<String[]> csvLines2 = null;

		try {
			csvLines = csvReader.readAll();

			csvLines2 = csvReader2.readAll();

			//売上データインポートCSVファイルの行数を取得
			allSaleCnt = csvLines == null ? 0 : csvLines.size();
			//売上明細データインポートCSVファイルの行数を取得
			allDetailCnt = csvLines2 == null ? 0 : csvLines2.size();
			//インポートCSVファイルの行数を取得
			allCnt = allSaleCnt + allDetailCnt;

			writeResultFile( "インポート予定件数 = " + String.valueOf( allCnt ) + "件" );

            clog.info("[initProc]売上データ登録開始[会社コード=" + companyCd + "]");

			int idx = 1;
			for( String[] line : csvLines ) {
				try {
					this.valiMessage = "";
					this.valiSameMessage = "";

	            	// 1レコードのカラム単位でリスト作成。
	            	List<String> salesColumns = this.reOrderColumns(Arrays.asList( line ), colRefStr);

	            	// 登録処理
	            	this.insertSales( salesColumns, importType, companyCd );
	            	if( true == HmConst.SALES_IMPEXP_TYPE_OVERWRITE.equals( importType ) ){
	            		//同一データ上書き
		            	if( false == GrStr.isBlank( this.valiMessage )  ) {
		            		this.importErrFlg = true;
							errcnt += 1;
		            		writeResultFile( "データエラーのためインポートしません[行番号=" + String.valueOf(idx) + "]" + this.valiMessage );
		            	}else{
			            	if( false == GrStr.isBlank( this.valiSameMessage )  ) {
			            		writeResultFile( "同一データ上書きしました[行番号=" + String.valueOf(idx) + "]" + this.valiSameMessage );
			            	}
		            	}
	            	}else{
	            		//同一データ上書き無し
		            	if( false == GrStr.isBlank( this.valiMessage )  ) {
		            		this.importErrFlg = true;
							errcnt += 1;
		            		writeResultFile( "データエラーのためインポートしません[行番号=" + String.valueOf(idx) + "]" + this.valiSameMessage + this.valiMessage );
		            	}
	            	}
				} catch( NotSingleRowUpdatedRuntimeException e ) {
					this.exceptionPrint( e );
					this.importErrFlg = true;
					errcnt += 1;
					clog.error("[executeTask]インポート処理で排他制御エラー[行番号=" + String.valueOf(idx) + "]");
					writeResultFile("インポート処理で排他制御エラー[行番号=" + String.valueOf(idx) + "]");
	        		continue;
	        	} catch( Exception e ) {
					this.exceptionPrint( e );
					this.importErrFlg = true;
					errcnt += 1;
					clog.error("[executeTask]インポート処理で予期しない例外発生[行番号=" + String.valueOf(idx) + "]");
					writeResultFile("インポート処理で予期しない例外発生[行番号=" + String.valueOf(idx) + "]");
	        		continue;

				} finally {
					if( ( 0 != idx && 0 == idx%100 ) || ( allSaleCnt == idx ) ) {
			        	// 進捗を更新
						this.salesDataTransitionDao.updateImpPercent( companyCd, idx * 100 / allCnt, HmConst.BATCH_SYSTEM_USERID, GrFile.getFileName(salesImpTmpFilePath),null );
		        		writeResultFile("売上データインポート中 ： " + String.valueOf(idx) + "件完了（内" + String.valueOf(errcnt) + "件エラー）");
		        	}
					idx++;
	        	}
            }

            clog.info("[initProc]売上データ登録完了[会社コード=" + companyCd + "]");

            clog.info("[initProc]売上明細データ登録開始[会社コード=" + companyCd + "]");

			int idx2 = 1;
			for( String[] line : csvLines2 ) {
				try {
					this.valiDetailMessage = "";
					this.valiSameDetaliMessage = "";

	            	// 1レコードのカラム単位でリスト作成。
	            	List<String> salesDetailColumns = this.reOrderDetailColumns(Arrays.asList( line ), colRefStr);

	            	// 登録処理
	            	this.insertSalesDetails( salesDetailColumns, importType, companyCd );
	            	if( true == HmConst.SALES_IMPEXP_TYPE_OVERWRITE.equals( importType ) ){
	            		//同一データ上書き
		            	if( false == GrStr.isBlank( this.valiDetailMessage )  ) {
		            		this.importErrFlg = true;
							errcnt += 1;
		            		writeResultFile( "データエラーのためインポートしません[行番号=" + String.valueOf(idx2) + "]" + this.valiDetailMessage );
		            	}else{
			            	if( false == GrStr.isBlank( this.valiSameDetaliMessage )  ) {
			            		writeResultFile( "同一データ上書きしました[行番号=" + String.valueOf(idx2) + "]" + this.valiSameDetaliMessage );
			            	}
		            	}
	            	}else{
	            		//同一データ上書き無し
		            	if( false == GrStr.isBlank( this.valiDetailMessage )  ) {
		            		this.importErrFlg = true;
							errcnt += 1;
		            		writeResultFile( "データエラーのためインポートしません[行番号=" + String.valueOf(idx2) + "]" + this.valiSameDetaliMessage + this.valiDetailMessage );
		            	}
	            	}
				} catch( NotSingleRowUpdatedRuntimeException e ) {
					this.exceptionPrint( e );
					this.importErrFlg = true;
					errcnt += 1;
					clog.error("[executeTask]インポート処理で排他制御エラー[行番号=" + String.valueOf(idx2) + "]");
					writeResultFile("インポート処理で排他制御エラー[行番号=" + String.valueOf(idx2) + "]");
	        		continue;
	        	} catch( Exception e ) {
					this.exceptionPrint( e );
					this.importErrFlg = true;
					errcnt += 1;
					clog.error("[executeTask]インポート処理で予期しない例外発生[行番号=" + String.valueOf(idx2) + "]");
					writeResultFile("インポート処理で予期しない例外発生[行番号=" + String.valueOf(idx2) + "]");
	        		continue;

				} finally {
					if( ( 0 != idx2 && 0 == idx2%100 ) || ( allDetailCnt == idx2 ) ) {
			        	// 進捗を更新
						if (((idx -1) + idx2) * 100 >= 100) {
							this.salesDataTransitionDao.updateImportStatus( companyCd, HmConst.SALES_IMPEXP_STS_END, HmConst.BATCH_SYSTEM_USERID );
						}
						this.salesDataTransitionDao.updateImpPercent( companyCd, ((idx -1) + idx2) * 100 / allCnt, HmConst.BATCH_SYSTEM_USERID, null, GrFile.getFileName(salesImpTmpFilePath) );
		        		writeResultFile("売上明細データインポート中 ： " + String.valueOf(idx2) + "件完了（内" + String.valueOf(errcnt) + "件エラー）");
		        	}
					idx2++;
	        	}
            }

			this.updLastImpFileName( companyCd );

            clog.info("[initProc]売上明細データ登録完了[会社コード=" + companyCd + "]");

        } catch( IOException e ) {
        	this.exceptionPrint(e);
        	csvReader.close();
        	csvReader2.close();
            in.close();
        	is.close();
            this.exceptionFlg = true;
        } finally {
        	csvReader.close();
        	csvReader2.close();
            in.close();
            is.close();
        }
	}

	/**
	 * 顧客項目の関連付けにより項目の並び順を変える
	 *
	 * @param salesColumns
	 * @param colRefStr
	 * @return
	 */
	private List<String> reOrderColumns(List<String> salesColumns, String colRefStr) {

		List<String> bufList = new ArrayList<String>();

		String[] colNum = colRefStr.split(",");
		Integer idx = null;

        //店舗コード
		if (!GrStr.isBlank(colNum[0])) {
			idx = new Integer(colNum[0]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //端末ID
		if (!GrStr.isBlank(colNum[1])) {
			idx = new Integer(colNum[1]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //レシート番号
		if (!GrStr.isBlank(colNum[2])) {
			idx = new Integer(colNum[2]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上日時
		if (!GrStr.isBlank(colNum[3])) {
			idx = new Integer(colNum[3]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //消費者種別
		if (!GrStr.isBlank(colNum[4])) {
			idx = new Integer(colNum[4]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //会員NO
		if (!GrStr.isBlank(colNum[5])) {
			idx = new Integer(colNum[5]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //来店人数
		if (!GrStr.isBlank(colNum[6])) {
			idx = new Integer(colNum[6]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //セール適応フラグ
		if (!GrStr.isBlank(colNum[7])) {
			idx = new Integer(colNum[7]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //担当者ID
		if (!GrStr.isBlank(colNum[8])) {
			idx = new Integer(colNum[8]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時消費税率
		if (!GrStr.isBlank(colNum[9])) {
			idx = new Integer(colNum[9]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上小計（セール・タイムセール後）
		if (!GrStr.isBlank(colNum[10])) {
			idx = new Integer(colNum[10]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //割引区分
		if (!GrStr.isBlank(colNum[11])) {
			idx = new Integer(colNum[11]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //～円割引
		if (!GrStr.isBlank(colNum[12])) {
			idx = new Integer(colNum[12]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //～％割引
		if (!GrStr.isBlank(colNum[13])) {
			idx = new Integer(colNum[13]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //預かり金（現金）
		if (!GrStr.isBlank(colNum[14])) {
			idx = new Integer(colNum[14]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //預かり金（クレジット）
		if (!GrStr.isBlank(colNum[15])) {
			idx = new Integer(colNum[15]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //預かり金（金券）
		if (!GrStr.isBlank(colNum[16])) {
			idx = new Integer(colNum[16]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //利用ポイント
		if (!GrStr.isBlank(colNum[17])) {
			idx = new Integer(colNum[17]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上合計
		if (!GrStr.isBlank(colNum[18])) {
			idx = new Integer(colNum[18]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //おつり
		if (!GrStr.isBlank(colNum[19])) {
			idx = new Integer(colNum[19]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //今回発生ポイント
		if (!GrStr.isBlank(colNum[20])) {
			idx = new Integer(colNum[20]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時累計ポイント
		if (!GrStr.isBlank(colNum[21])) {
			idx = new Integer(colNum[21]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //返品伝票区分
		if (!GrStr.isBlank(colNum[22])) {
			idx = new Integer(colNum[22]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //返品元レシート番号
		if (!GrStr.isBlank(colNum[23])) {
			idx = new Integer(colNum[23]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時ポイントシステム有効
		if (!GrStr.isBlank(colNum[24])) {
			idx = new Integer(colNum[24]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時ポイント対象
		if (!GrStr.isBlank(colNum[25])) {
			idx = new Integer(colNum[25]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時ポイント付与単価
		if (!GrStr.isBlank(colNum[26])) {
			idx = new Integer(colNum[26]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時ポイント付与単価％
		if (!GrStr.isBlank(colNum[27])) {
			idx = new Integer(colNum[27]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}

        //売上時ポイント付与区分
		if (!GrStr.isBlank(colNum[28])) {
			idx = new Integer(colNum[28]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}

        //売上時ポイント付与現金区分
		if (!GrStr.isBlank(colNum[29])) {
			idx = new Integer(colNum[29]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時ポイント付与クレジット区分
		if (!GrStr.isBlank(colNum[30])) {
			idx = new Integer(colNum[30]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時ポイント付与金券区分
		if (!GrStr.isBlank(colNum[31])) {
			idx = new Integer(colNum[31]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時ポイント付与ポイント区分
		if (!GrStr.isBlank(colNum[32])) {
			idx = new Integer(colNum[32]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時ポイント付与割引区分
		if (!GrStr.isBlank(colNum[33])) {
			idx = new Integer(colNum[33]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時ポイント付与クーポン区分
		if (!GrStr.isBlank(colNum[34])) {
			idx = new Integer(colNum[34]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //返品元店舗コード
		if (!GrStr.isBlank(colNum[35])) {
			idx = new Integer(colNum[35]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //返品元端末ID
		if (!GrStr.isBlank(colNum[36])) {
			idx = new Integer(colNum[36]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //割引額（会計割引）
		if (!GrStr.isBlank(colNum[37])) {
			idx = new Integer(colNum[37]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //クーポン割引額
		if (!GrStr.isBlank(colNum[38])) {
			idx = new Integer(colNum[38]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上小計（商品別割引後）
		if (!GrStr.isBlank(colNum[39])) {
			idx = new Integer(colNum[39]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //顧客担当コード
		if (!GrStr.isBlank(colNum[40])) {
			idx = new Integer(colNum[40]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上営業日
		if (!GrStr.isBlank(colNum[41])) {
			idx = new Integer(colNum[41]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //組番号
		if (!GrStr.isBlank(colNum[42])) {
			idx = new Integer(colNum[42]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //指名フラグ
		if (!GrStr.isBlank(colNum[43])) {
			idx = new Integer(colNum[43]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上小計（セール・タイムセール・割引前）
		if (!GrStr.isBlank(colNum[44])) {
			idx = new Integer(colNum[44]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //返品営業日
		if (!GrStr.isBlank(colNum[45])) {
			idx = new Integer(colNum[45]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時金券お釣り区分
		if (!GrStr.isBlank(colNum[46])) {
			idx = new Integer(colNum[46]);
			bufList.add(GrStr.zenkakuToHankaku(salesColumns.get(idx)));
		} else {
			bufList.add("");
		}

		return bufList;
	}

	private List<String> reOrderDetailColumns(List<String> salesDetailColumns, String colRefStr) {

		List<String> bufList = new ArrayList<String>();

		String[] colNum = colRefStr.split(",");
		Integer idx = null;

        //店舗コード
		if (!GrStr.isBlank(colNum[0])) {
			idx = new Integer(colNum[0]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //端末ID
		if (!GrStr.isBlank(colNum[1])) {
			idx = new Integer(colNum[1]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //レシート番号
		if (!GrStr.isBlank(colNum[2])) {
			idx = new Integer(colNum[2]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上明細NO
		if (!GrStr.isBlank(colNum[3])) {
			idx = new Integer(colNum[3]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //数量
		if (!GrStr.isBlank(colNum[4])) {
			idx = new Integer(colNum[4]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時商品価格
		if (!GrStr.isBlank(colNum[5])) {
			idx = new Integer(colNum[5]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //割引区分
		if (!GrStr.isBlank(colNum[6])) {
			idx = new Integer(colNum[6]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //円割引
		if (!GrStr.isBlank(colNum[7])) {
			idx = new Integer(colNum[7]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //％割引
		if (!GrStr.isBlank(colNum[8])) {
			idx = new Integer(colNum[8]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時セール価格
		if (!GrStr.isBlank(colNum[9])) {
			idx = new Integer(colNum[9]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時セール％引き
		if (!GrStr.isBlank(colNum[10])) {
			idx = new Integer(colNum[10]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時ポイント区分
		if (!GrStr.isBlank(colNum[11])) {
			idx = new Integer(colNum[11]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時手動設定ポイント
		if (!GrStr.isBlank(colNum[12])) {
			idx = new Integer(colNum[12]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時タイムセール価格
		if (!GrStr.isBlank(colNum[13])) {
			idx = new Integer(colNum[13]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時タイムセール％引き
		if (!GrStr.isBlank(colNum[14])) {
			idx = new Integer(colNum[14]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //割引額（商品割引）
		if (!GrStr.isBlank(colNum[15])) {
			idx = new Integer(colNum[15]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //クーポン割引額
		if (!GrStr.isBlank(colNum[16])) {
			idx = new Integer(colNum[16]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //クーポン割引数量
		if (!GrStr.isBlank(colNum[17])) {
			idx = new Integer(colNum[17]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //商品ID
		if (!GrStr.isBlank(colNum[18])) {
			idx = new Integer(colNum[18]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上時商品合計金額（セール・タイムセール適応後、商品割引適応後）
		if (!GrStr.isBlank(colNum[19])) {
			idx = new Integer(colNum[19]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //商品グループ
		if (!GrStr.isBlank(colNum[20])) {
			idx = new Integer(colNum[20]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //その他商品番号
		if (!GrStr.isBlank(colNum[21])) {
			idx = new Integer(colNum[21]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売上営業日
		if (!GrStr.isBlank(colNum[22])) {
			idx = new Integer(colNum[22]);
			bufList.add(GrStr.zenkakuToHankaku(salesDetailColumns.get(idx)));
		} else {
			bufList.add("");
		}
		return bufList;
	}

	/**
	 * 売上データ登録
	 * @param salesColumns
	 */
	private void insertSales
	( final List<String> salesColumns, final String importType, final Integer companyCd ) {

		boolean sameSalesNo = false;

		// validation
		SalesDto salesDto = this.validateData( companyCd, salesColumns );

		try {
			// エラー
			if( true == salesDto.isImportError() ) {
				return;
			}

			// レシート番号重複チェック
			if( null != salesDto.getSalesNo() ) {
				SalesDto li =
					this.salesDao.selectById( companyCd, salesDto.getOfficeCd(), salesDto.getSalTermId(), salesDto.getSalesNo() );
				if( null != li ) {
					sameSalesNo = true;
					this.valiSameMessage += "{レシート番号：重複}";
				}
			}
			// 同一データを上書きする場合
			if( true == HmConst.IMPORT_TYPE_OVERWRITE.equals( importType ) ) {
				// 複数レコードを扱うため、重複時に上書きを選択している時は一度delete文を発行し差分が発生しないようにする
				if( true == sameSalesNo ) {
					SalesDto nowDataDto =
						this.salesDao.selectById( companyCd, salesDto.getOfficeCd(), salesDto.getSalTermId(), salesDto.getSalesNo() );
					// 削除
					this.salesDetailsTaxDao.deleteBySalesNo(companyCd, salesDto.getOfficeCd(), salesDto.getSalTermId(), salesDto.getSalesNo());
					SalesTaxDto salesTaxDto = new SalesTaxDto();
					salesTaxDto.copyKey(nowDataDto);
					this.salesTaxDao.delete(salesTaxDto);
					this.salesDao.delete( nowDataDto );
				}
				this.salesDao.insertNoProperty( salesDto );
			} else if( false == HmConst.IMPORT_TYPE_OVERWRITE.equals( importType ) ) {
				if( true == sameSalesNo ) {
					// 上書きしない場合
					salesDto.setImportError( true );
					this.valiMessage += "{重復エラー}";
				}
				this.salesDao.insertNoProperty( salesDto );
			}

		} catch( Exception e ) {
			this.exceptionPrint(e);
			salesDto.setImportError( true );
			this.exceptionFlg = true;
		}
	}


	/**
	 * 売上明細データ登録
	 * @param salesDetailColumns
	 */
	private void insertSalesDetails
	( final List<String> salesDetailColumns, final String importType, final Integer companyCd ) {

		boolean sameSalesDetailNo = false;

		// validation
		SalesDetailsDto salesDetailsDto = this.validateDetailData( companyCd, salesDetailColumns );

		try {
			// エラー
			if( true == salesDetailsDto.isImportError() ) {
				return;
			}

			// 売上明細No重複チェック
			if( null != salesDetailsDto.getSalesNo() ) {
				SalesDetailsDto li =
					this.salesDetailDao.selectById( companyCd, salesDetailsDto.getOfficeCd(), salesDetailsDto.getSadTermId(),salesDetailsDto.getSalesNo(), salesDetailsDto.getSalesDetailsNo() );
				if( null != li ) {
					sameSalesDetailNo = true;
					this.valiSameDetaliMessage += "{売上明細No：重複}";
				}
			}
			// 同一データを上書きする場合
			if( true == HmConst.IMPORT_TYPE_OVERWRITE.equals( importType ) ) {
				this.salesDetailDao.insertNoProperty( salesDetailsDto );
			} else if( false == HmConst.IMPORT_TYPE_OVERWRITE.equals( importType ) ) {
				if( true == sameSalesDetailNo ) {
					// 上書きしない場合
					salesDetailsDto.setImportError( true );
					this.valiSameDetaliMessage += "{重復エラー}";
					return;
				}
				this.salesDetailDao.insertNoProperty( salesDetailsDto );
			}
			boolean blnResult = this.insertSalesGroup(companyCd
							,salesDetailsDto.getSalesNo()
							,salesDetailsDto.getOfficeCd()
							,salesDetailsDto.getSadTermId()
							,importType);

			if (blnResult == true) {
				salesDetailsDto.setImportError( true );
			}

		} catch( Exception e ) {
			this.exceptionPrint(e);
			salesDetailsDto.setImportError( true );
			this.exceptionFlg = true;
		}
	}

	private boolean insertSalesGroup(final Integer companyCd, final Integer salesNo
				, final Integer officeCd, final String termId
				, final String importType) {

		List<SalesDetailsDto> sdList = this.salesDetailDao.getSalesGroup(companyCd, salesNo, officeCd, termId);

		for (SalesDetailsDto sdDto : sdList) {
			SalesGroupDto sgDto = this.salesGroupDao.selectById(companyCd, officeCd
							, termId, salesNo, sdDto.getSadGoodsGroup().toString());
			if (sgDto == null) {
				SalesGroupDto salesGroupDto = new SalesGroupDto();
				salesGroupDto.setCompanyCd(companyCd);
				salesGroupDto.setOfficeCd(officeCd);
				salesGroupDto.setTermId(termId);
				salesGroupDto.setSalesNo(salesNo);
				salesGroupDto.setGoodsGroup(sdDto.getSadGoodsGroup().toString());
				salesGroupDto.setSagGoodsGroupTotal(sdDto.getSadGoodsTotal());
				salesGroupDto.setSagDiscountPrice(0);
				salesGroupDto.setSagDiscountPercent(0);
				salesGroupDto.setSagDiscount(0);
				salesGroupDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
				salesGroupDto.setRegDate(GrDate.getSysTimestamp());
				salesGroupDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
				salesGroupDto.setTimestamp(GrDate.getSysTimestamp());
				salesGroupDto.setSagGoodsGroupName(sdDto.getGoodsGroupName());
				salesGroupDto.setSagAmount(sdDto.getSadAmount());
				salesGroupDto.setSagGoodsGroupTotalDiscounted(sdDto.getSadGoodsTotal());
				salesGroupDto.setSagGoodsGroupSubtotal(sdDto.getSadGoodsPrice());
				this.salesGroupDao.insert(salesGroupDto);
//			} else {
//				this.valiSameDetaliMessage += "{売上商品グループ：重複}";
//				return true;
			}
		}
		return false;
	}



//	/**
//	 * update用DTOにCSVデータをセット
//	 * @param nowDataDto
//	 * @param csvDataDto
//	 * @return
//	 */
//	private SalesDto setUpdateDto( SalesDto nowDataDto, SalesDto csvDataDto ) {
//
//		nowDataDto.setOfficeCd(csvDataDto.getOfficeCd());									// 1.オフィスコード
//		nowDataDto.setSalTermId(csvDataDto.getSalTermId());									// 2.端末ID
//		nowDataDto.setSalSalesDate(csvDataDto.getSalSalesDate());							// 3.売上日時
//		nowDataDto.setSalConsumerKbn(csvDataDto.getSalConsumerKbn());						// 4.消費者種別
//		nowDataDto.setSalKaiinNo(csvDataDto.getSalKaiinNo());								// 5.会員No
//		nowDataDto.setSalHeadCount(csvDataDto.getSalHeadCount());							// 6.来店人数
//		nowDataDto.setSalSaleFlg(csvDataDto.isSalSaleFlg());								// 7.セール適応フラグ
//		nowDataDto.setSalHaUserId(csvDataDto.getSalHaUserId());								// 8.担当コード
//		nowDataDto.setSalConsumptionTaxRate(csvDataDto.getSalConsumptionTaxRate());			// 9.売上時消費税率
//		nowDataDto.setSalSubtotal(csvDataDto.getSalSubtotal());								// 10.売上小計（セール・タイムセール後）
//		nowDataDto.setSalDiscountKbn(csvDataDto.getSalDiscountKbn());						// 11.割引区分
//		nowDataDto.setSalDiscountPrice(csvDataDto.getSalDiscountPrice());					// 12.円割引
//		nowDataDto.setSalDiscountPercent(csvDataDto.getSalDiscountPercent());				// 13.％割引
//		nowDataDto.setSalDepositCash(csvDataDto.getSalDepositCash());						// 14.預かり金（現金）
//		nowDataDto.setSalDepositCredit(csvDataDto.getSalDepositCredit());					// 15.預かり金（クレジット）
//		nowDataDto.setSalDepositTicket(csvDataDto.getSalDepositTicket());					// 16.預かり金（金券）
//		nowDataDto.setSalUsePoint(csvDataDto.getSalUsePoint());								// 17.利用ポイント
//		nowDataDto.setSalTotal(csvDataDto.getSalTotal());									// 18.売上合計
//		nowDataDto.setSalChange(csvDataDto.getSalChange());									// 19.おつり
//		nowDataDto.setSalAccrualPoint(csvDataDto.getSalAccrualPoint());						// 20.今回発生ポイント
//		nowDataDto.setSalTotalPoint(csvDataDto.getSalTotalPoint());							// 21.売上時累計ポイント
//		nowDataDto.setSalReturnedFlg(csvDataDto.getSalReturnedFlg());						// 22.返品伝票区分（売上：0、返品：1、返品元：2）
//		nowDataDto.setSalReturnedResheetNo(csvDataDto.getSalReturnedResheetNo());			// 23.返品元レシート番号
//		nowDataDto.setSalPointTarget(csvDataDto.getSalPointTarget());						// 24.売上時ポイント対象
//		nowDataDto.setSalPointCreatePrice(csvDataDto.getSalPointTarget());					// 25.売上時ポイント付与単価
//		nowDataDto.setSalWeekCd(csvDataDto.getSalWeekCd());									// 26.曜日コード
//		nowDataDto.setSalPointCreatePercent(csvDataDto.getSalPointCreatePercent());			// 27.売上時ポイント付与単価％
//		nowDataDto.setSalPointCreateKbn(csvDataDto.getSalPointCreateKbn());					// 28.売上時ポイント付与区分
//		nowDataDto.setSalPointActive(csvDataDto.getSalPointActive());						// 29.売上時ポイントシステム有効
//		nowDataDto.setSalPointCashKbn(csvDataDto.getSalPointCashKbn());						// 30.売上時ポイント付与現金区分
//		nowDataDto.setSalPointCreditKbn(csvDataDto.getSalPointCreditKbn());					// 31.売上時ポイント付与クレジット区分
//		nowDataDto.setSalPointTicketKbn(csvDataDto.getSalPointTicketKbn());					// 32.売上時ポイント付与金券区分
//		nowDataDto.setSalPointPointKbn(csvDataDto.getSalPointPointKbn());					// 33.売上時ポイント付与ポイント区分
//		nowDataDto.setSalPointDiscountKbn(csvDataDto.getSalPointDiscountKbn());				// 34.売上時ポイント付与割引区分
//		nowDataDto.setSalPointCouponKbn(csvDataDto.getSalPointCouponKbn());					// 35.売上時ポイント付与クーポン区分
//		nowDataDto.setSalReturnedOfficeCd(csvDataDto.getSalReturnedOfficeCd());				// 36.返品元オフィスコード
//		nowDataDto.setSalReturnedTermId(csvDataDto.getSalReturnedTermId());					// 37.返品元端末ID
//		nowDataDto.setSalDiscount(csvDataDto.getSalDiscount());								// 38.割引額(会計割引)
//		nowDataDto.setSalDiscountCoupon(csvDataDto.getSalDiscountCoupon());					// 39.クーポン割引額
//		nowDataDto.setSalGoodsDiscountSubtotal(csvDataDto.getSalGoodsDiscountSubtotal());	// 40.売上小計
//		nowDataDto.setSalHaUserName(csvDataDto.getSalHaUserName());							// 41.担当名
//		nowDataDto.setSalKyaName(csvDataDto.getSalKyaName());								// 42.顧客名
//		nowDataDto.setSalKyaTantouCd(csvDataDto.getSalKyaTantouCd());						// 43.顧客担当コード
//		nowDataDto.setSalKyaTantouName(csvDataDto.getSalKyaTantouName());					// 44.顧客担当名
//		nowDataDto.setSalOpenDate(csvDataDto.getSalOpenDate());								// 45.売上営業日
//		nowDataDto.setSalGroupNo(csvDataDto.getSalGroupNo());								// 46.組番号
//		nowDataDto.setSalNominateFlg(csvDataDto.isSalNominateFlg());						// 47.指名フラグ
//		nowDataDto.setSalGoodsSubtotal(csvDataDto.getSalGoodsSubtotal());					// 48.売上小計
//		nowDataDto.setSalReturnedOpenDate(csvDataDto.getSalReturnedOpenDate());				// 49.返品営業日
//		nowDataDto.setSalTticketChangeKbn(csvDataDto.getSalTticketChangeKbn());				// 50.売上時金券お釣り区分
//
//		return nowDataDto;
//	}


//	/**
//	 * update用DTOにCSVデータをセット
//	 * @param nowDataDto
//	 * @param csvDataDto
//	 * @return
//	 */
//	private SalesDetailsDto setUpdateDetailDto( SalesDetailsDto nowDataDto, SalesDetailsDto csvDataDto ) {
//
//		nowDataDto.setOfficeCd(csvDataDto.getOfficeCd());								// 1.オフィスコード
//		nowDataDto.setSadTermId(csvDataDto.getSadTermId());								// 2.端末ID
//		nowDataDto.setSalesNo(csvDataDto.getSalesNo());									// 3.レシート番号
//		nowDataDto.setSalesDetailsNo(csvDataDto.getSalesDetailsNo());					// 4.売上明細No
//		nowDataDto.setSadAmount(csvDataDto.getSadAmount());								// 5.数量
//		nowDataDto.setSadGoodsPrice(csvDataDto.getSadGoodsPrice());						// 6.売上時商品価格
//		nowDataDto.setSadDiscountKbn(csvDataDto.getSadDiscountKbn());					// 7.割引区分
//		nowDataDto.setSadDiscountPrice(csvDataDto.getSadDiscountPrice());				// 8.円割引
//		nowDataDto.setSadDiscountPercent(csvDataDto.getSadDiscountPercent());			// 9.％割引
//		nowDataDto.setSadSalePrice(csvDataDto.getSadSalePrice());						// 10.売上時セール価格
//		nowDataDto.setSadSalePercent(csvDataDto.getSadSalePercent());					// 11.売上時セール％引き
//		nowDataDto.setSadPointKbn(csvDataDto.getSadPointKbn());							// 12.売上時ポイント区分
//		nowDataDto.setSadManualPoint(csvDataDto.getSadManualPoint());					// 13.売上時手動設定ポイント
//		nowDataDto.setSadTimeSalePrice(csvDataDto.getSadTimeSalePrice());				// 14.売上時タイムセール価格
//		nowDataDto.setSadTimeSalePercent(csvDataDto.getSadTimeSalePercent());			// 15.売上時タイムセール％引き
//		nowDataDto.setSadDiscount(csvDataDto.getSadDiscount());							// 16.割引額（商品割引）
//		nowDataDto.setSadDiscountCoupon(csvDataDto.getSadDiscountCoupon());				// 17.クーポン割引額
//		nowDataDto.setSadDiscountCouponAmount(csvDataDto.getSadDiscountCouponAmount());	// 18.クーポン割引数量
//		nowDataDto.setSadGoodsId(csvDataDto.getSadGoodsId());							// 19.商品ID
//		nowDataDto.setSadGoodsPrice(csvDataDto.getSadGoodsPrice());						// 20.売上時商品合計金額
//		nowDataDto.setSadGoodsName(csvDataDto.getSadGoodsName());						// 21.商品名
//		nowDataDto.setSadGoodsGroup(csvDataDto.getSadGoodsGroup());						// 22.商品グループ
//		nowDataDto.setSadOtherGoodsNo(csvDataDto.getSadOtherGoodsNo());					// 23.その他商品番号
//		nowDataDto.setSadOpenDate(csvDataDto.getSadOpenDate());							// 24.売上営業日
//
//		return nowDataDto;
//	}
//


	/**
	 * データチェック
	 *
	 */
	private SalesDto validateData( final Integer companyCd, final List<String> salesColumns ) {

		SalesDto salesDto = new SalesDto();

		// カラム数チェック 09-07-12カラムチェック多いときのみに変更matuda
		final int allColumnCnt = 47;
		if( allColumnCnt < salesColumns.size() ) {
			salesDto.setImportError( true );
			this.valiMessage += "{項目数超過}";
		}

		// カラム数分ループ　※カラムの詳細については\doc\7.DB\顧客インポート項目.xlsxを参照
		int idx = 1;
		// 店舗コード
		Integer officeCd = null;

		Integer returnedFlg = null;

		Date salesOpenDate = null;

		String haUserId = null;

		String kyaTantouCd = null;

		boolean pointActive = false;

		try {
			for( String columnData : salesColumns ) {
//
//				// 書式チェック(全角+全角・半角スペース)
//				boolean isZenkakuAllSpace = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_ZENKAKU_ALL_SPACE );
//				// 書式チェック(全角カタカナ+全角半角スペース)
//				boolean isZenkakuKatakana = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_ZENKAKU_KATAKANA );
				// 書式チェック(半角数字)
				boolean isHankakuSuji = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_HNKAKU_SUJI );
				// 書式チェック(半角英数字)
				boolean isHankakuEiSuji = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_HNKAKU_EISUJI );
//				// 書式チェック(半角英数字+記号)
//				boolean isHankakuEiSujiKigou = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU );
//				// 書式チェック(URL)
//				boolean isUrl = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_URL );
//				// 書式チェック(メールアドレス)
//				boolean isMailAddress = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_MAIL_ADDRESS );

				columnData = false == GrStr.isBlank( columnData ) ? columnData : null;


				switch( idx ) {
				// 1.店舗コード
				case 1:
					// 存在チェック(店舗コード)
					if( null != columnData &&  false == this.isRealizeOffice(companyCd, Integer.parseInt(columnData)) ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{店舗コード：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{店舗コード：必須項目}";
					}
					officeCd = Integer.parseInt(columnData);
					salesDto.setOfficeCd( Integer.parseInt(columnData) );
					break;
				// 2.端末ID
				case 2:
//					// 存在チェック(端末ID)
//					if( null != columnData && false == this.isRealizeTerm(companyCd,officeCd,columnData) ) {
//						// エラー
//						salesDto.setImportError( true );
//						this.valiMessage += "{端末ID：データ不正}";
//					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{端末ID：必須項目}";
					}
					salesDto.setSalTermId( columnData );
					break;
				// 3.レシート番号
				case 3:
					// 数字
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{レシート番号：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{レシート番号：必須項目}";
					}
					salesDto.setSalesNo( Integer.parseInt(columnData) );
					break;
				// 4.売上日時
				case 4:
					// 日付
					if( null != columnData && false == GrDate.isParseDate( columnData, "yyyy/MM/dd" ) ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上日時：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上日時：必須項目}";
					}
					salesDto.setSalSalesDate(GrDate.dateToTimestamp(GrDate.strToDate2(columnData)) );
					break;
				// 5.消費者種別
				case 5:
					// 消費者種別
					if (null != columnData) {
						if( false == isRealizeConsumerKbn(companyCd, columnData)) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{消費者種別：データ不正}";
						} else {
							salesDto.setSalConsumerKbn( columnData );
						}
					}
					break;
				// 6.会員NO
				case 6:
					// 会員NO
					KokyakuDto kokyakuDto =
						this.kokyakuDao.selectByKaiinNo(companyCd, columnData);
					if( null != columnData && null == kokyakuDto ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{会員NO：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{会員NO：必須項目}";
					}
					salesDto.setSalKaiinNo( columnData );
					salesDto.setSalKyaName( kokyakuDto.getKyaName() );

					break;
				// 7.来店人数
				case 7:
					// 来店人数
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{来店人数：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{来店人数：必須項目}";
					}
					salesDto.setSalHeadCount( Integer.parseInt(columnData) );
					break;
				// 8.セール適応フラグ
				case 8:
					// セール適応フラグ
					if( null != columnData && (!columnData.equals("true") && !columnData.equals("false")) ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{セール適応フラグ：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{セール適応フラグ：必須項目}";
					}
					if (columnData.equals("true")) {
						salesDto.setSalSaleFlg( true );
					} else if (columnData.equals("false")) {
						salesDto.setSalSaleFlg( false );
					}
					break;
				// 9.担当者ID
				case 9:
					// 担当者ID
					HansokuUserDto hansokuUserDto =
						this.hansokuUserDao.selectById(companyCd, columnData);
					if( null != columnData && null == hansokuUserDto ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{担当者ID：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{担当者ID：必須項目}";
					}
					haUserId = columnData;
					salesDto.setSalHaUserId( columnData );
					break;
				// 10.売上時消費税率
				case 10:
					// 売上時消費税率
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時消費税率：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時消費税率：必須項目}";
					}
					salesDto.setSalConsumptionTaxRate( Float.parseFloat(columnData) );
					break;
				// 11.売上小計
				case 11:
					// 売上小計
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上小計：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上小計：必須項目}";
					}
					salesDto.setSalSubtotal( Integer.parseInt(columnData) );
					break;
				// 12.割引区分
				case 12:
					// 割引区分
					if( null != columnData ) {
						if( !columnData.equals("1") && !columnData.equals("2")) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{割引区分：データ不正}";
						}
						salesDto.setSalDiscountKbn( columnData );
					}
					break;
				// 13.～円割引
				case 13:
					// ～円割引
					if (null != columnData) {
						if( false == isHankakuSuji) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{～円割引：データ不正}";
						}
						salesDto.setSalDiscountPrice(Integer.parseInt(columnData) );
					} else {
						// nullの場合0を指定
						salesDto.setSalDiscountPrice(0);
					}
					break;
				// 14.～％割引
				case 14:
					// ～％割引
					if (null != columnData) {
						if( false == isHankakuSuji) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{～％割引：データ不正}";
						}
						salesDto.setSalDiscountPercent(Integer.parseInt(columnData) );
					} else {
						// nullの場合0を指定
						salesDto.setSalDiscountPercent(0);
					}
					break;
				// 15.預かり金（現金）
				case 15:
					// 預かり金（現金）
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{預かり金（現金）：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{預かり金（現金）：必須項目}";
					}
					salesDto.setSalDepositCash( Integer.parseInt(columnData) );
					break;
				// 16.預かり金（クレジット）
				case 16:
					// 預かり金（クレジット）
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{預かり金（クレジット）：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{預かり金（クレジット）：必須項目}";
					}
					salesDto.setSalDepositCredit( Integer.parseInt(columnData) );
					break;
				// 17.預かり金（金券）
				case 17:
					// 預かり金（金券）
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{預かり金（金券）：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{預かり金（金券）：必須項目}";
					}
					salesDto.setSalDepositTicket( Integer.parseInt(columnData) );
					break;
				// 18.利用ポイント
				case 18:
					// 利用ポイント
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{利用ポイント：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{利用ポイント：必須項目}";
					}
					salesDto.setSalUsePoint( Integer.parseInt(columnData) );
					break;
				// 19.売上合計
				case 19:
					// 売上合計
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上合計：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上合計：必須項目}";
					}
					salesDto.setSalTotal( Integer.parseInt(columnData) );
					break;
				// 20.おつり
				case 20:
					// おつり
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{おつり：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{おつり：必須項目}";
					}
					salesDto.setSalChange( Integer.parseInt(columnData) );
					break;
				// 21.今回発生ポイント
				case 21:
					// 今回発生ポイント
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{今回発生ポイント：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{今回発生ポイント：必須項目}";
					}
					salesDto.setSalAccrualPoint( Integer.parseInt(columnData) );
					break;
				// 22.売上時累計ポイント
				case 22:
					// 売上時累計ポイント
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時累計ポイント：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時累計ポイント：必須項目}";
					}
					salesDto.setSalTotalPoint( Integer.parseInt(columnData) );
					break;
				// 23.返品伝票区分
				case 23:
					// 返品伝票区分
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{返品伝票区分：データ不正}";
					} else if (null != columnData && (Integer.parseInt(columnData) < 1 && Integer.parseInt(columnData) > 3)) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{返品伝票区分：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{返品伝票区分：必須項目}";
					}
					returnedFlg = Integer.parseInt(columnData);
					salesDto.setSalReturnedFlg( columnData );
					break;
				// 24.返品元レシート番号
				case 24:
					// 返品元レシート番号
					if (returnedFlg == 1) {
						if( null != columnData && false == isHankakuSuji ) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{返品元レシート番号：データ不正}";
						}
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{返品元レシート番号：返品伝票区分が1の場合必須}";
						}
					}
					salesDto.setSalReturnedResheetNo( Integer.parseInt(columnData) );
					break;
				// 25.売上時ポイントシステム有効
				case 25:
					// 売上時ポイントシステム有効
					if( null != columnData && (!columnData.equals("true") && !columnData.equals("false")) ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時ポイントシステム有効：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時ポイントシステム有効：必須}";
					}

					if (columnData.equals("true")) {
						pointActive = true;
					}
					salesDto.setSalPointActive( pointActive );
					break;
				// 26.売上時ポイント対象
				case 26:
					// 売上時ポイント対象
					if( (null != columnData && !columnData.equals("1") && !columnData.equals("2")) ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時ポイント対象：データ不正}";
					}
					if (pointActive == true) {
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{売上時ポイント対象：売上時ポイントシステム有効の場合必須}";
						}
					}
					salesDto.setSalPointTarget( columnData );
					break;
				// 27.売上時ポイント付与単価
				case 27:
					// 売上時ポイント付与単価
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時ポイント付与単価：データ不正}";
					}
					if (pointActive == true) {
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{売上時ポイント付与単価：売上時ポイントシステム有効の場合必須}";
						}
					}
					salesDto.setSalPointCreatePrice( Integer.parseInt(columnData) );
					break;
				// 28.売上時ポイント付与単価％
				case 28:
					// 売上時ポイント付与単価％
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時ポイント付与単価％：データ不正}";
					}
					if (pointActive == true) {
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{売上時ポイント付与単価％：売上時ポイントシステム有効の場合必須}";
						}
					}
					salesDto.setSalPointCreatePercent( Integer.parseInt(columnData) );
					break;
				// 29.売上時ポイント付与区分
				case 29:
					// 売上時ポイント付与区分
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時ポイント付与区分：データ不正}";
					}
					if (pointActive == true) {
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{売上時ポイント付与区分：売上時ポイントシステム有効の場合必須}";
						}
					}
					salesDto.setSalPointCreateKbn( columnData );
					break;
				// 30.売上時ポイント付与現金区分
				case 30:
					// 売上時ポイント付与現金区分
					if( null != columnData && (!columnData.equals("true") && !columnData.equals("false")) ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時ポイント付与現金区分：データ不正}";
					}
					if (pointActive == true) {
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{売上時ポイント付与現金区分：売上時ポイントシステム有効の場合必須}";
						}
					}
					// "true"以外はfalse
					if (columnData.equals("true")) {
						salesDto.setSalPointCashKbn( true );
					} else {
						salesDto.setSalPointCashKbn( false );
					}
					break;
				// 31.売上時ポイント付与クレジット区分
				case 31:
					// 売上時ポイント付与クレジット区分
					if( null != columnData && (!columnData.equals("true") && !columnData.equals("false")) ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時ポイント付与クレジット区分：データ不正}";
					}
					if (pointActive == true) {
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{売上時ポイント付与クレジット区分：売上時ポイントシステム有効の場合必須}";
						}
					}
					// "true"以外はfalse
					if (columnData.equals("true")) {
						salesDto.setSalPointCreditKbn( true );
					} else {
						salesDto.setSalPointCreditKbn( false );
					}
					break;
				// 32.売上時ポイント付与金券区分
				case 32:
					// 売上時ポイント付与金券区分
					if( null != columnData && (!columnData.equals("true") && !columnData.equals("false")) ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時ポイント付与金券区分：データ不正}";
					}
					if (pointActive == true) {
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{売上時ポイント付与金券区分：売上時ポイントシステム有効の場合必須}";
						}
					}
					// "true"以外はfalse
					if (columnData.equals("true")) {
						salesDto.setSalPointTicketKbn( true );
					} else {
						salesDto.setSalPointTicketKbn( false );
					}
					break;
				// 33.売上時ポイント付与ポイント区分
				case 33:
					// 売上時ポイント付与ポイント区分
					if( null != columnData && (!columnData.equals("true") && !columnData.equals("false")) ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時ポイント付与ポイント区分：データ不正}";
					}
					if (pointActive == true) {
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{売上時ポイント付与ポイント区分：売上時ポイントシステム有効の場合必須}";
						}
					}
					// "true"以外はfalse
					if (columnData.equals("true")) {
						salesDto.setSalPointPointKbn( true );
					} else {
						salesDto.setSalPointPointKbn( false );
					}
					break;
				// 34.売上時ポイント付与割引区分
				case 34:
					// 売上時ポイント付与割引区分
					if( null != columnData && (!columnData.equals("true") && !columnData.equals("false")) ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時ポイント付与割引区分：データ不正}";
					}
					if (pointActive == true) {
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{売上時ポイント付与割引区分：売上時ポイントシステム有効の場合必須}";
						}
					}
					// "true"以外はfalse
					if (columnData.equals("true")) {
						salesDto.setSalPointDiscountKbn( true );
					} else {
						salesDto.setSalPointDiscountKbn( false );
					}
					break;
				// 35.売上時ポイント付与クーポン区分
				case 35:
					// 売上時ポイント付与クーポン区分
					if( null != columnData && (!columnData.equals("true") && !columnData.equals("false")) ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時ポイント付与クーポン区分：データ不正}";
					}
					if (pointActive == true) {
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{売上時ポイント付与クーポン区分：売上時ポイントシステム有効の場合必須}";
						}
					}
					// "true"以外はfalse
					if (columnData.equals("true")) {
						salesDto.setSalPointCouponKbn( true );
					} else {
						salesDto.setSalPointCouponKbn( false );
					}
					break;
				// 36.返品元店舗コード
				case 36:
					// 返品元店舗コード
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{返品元店舗コード：データ不正}";
					}
					if (returnedFlg == 1) {
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{返品元店舗コード：売上時ポイントシステム有効の場合必須}";
						}
					}
					salesDto.setSalReturnedOfficeCd( Integer.parseInt(columnData) );
					break;
				// 37.返品元端末ID
				case 37:
					// 返品元端末ID
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{返品元端末ID：データ不正}";
					}
					if (returnedFlg == 1) {
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{返品元端末ID：売上時ポイントシステム有効の場合必須}";
						}
					}
					salesDto.setSalReturnedTermId( columnData );
					break;
				// 38.割引額(会計割引)
				case 38:
					// 割引額(会計割引)
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{割引額(合計割引)：データ不正}";
					}
					if (returnedFlg == 1) {
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{割引額(合計割引)：売上時ポイントシステム有効の場合必須}";
						}
					}
					salesDto.setSalDiscount( Integer.parseInt(columnData) );
					break;
				// 39.クーポン割引額
				case 39:
					// クーポン割引額
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{クーポン割引額：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{クーポン割引額：必須項目}";
					}
					salesDto.setSalDiscountCoupon( Integer.parseInt(columnData) );
					break;
				// 40.売上小計（商品別割引後）
				case 40:
					// 売上小計（商品別割引後）
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上小計（商品別割引後）：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上小計（商品別割引後）：必須項目}";
					}
					salesDto.setSalGoodsDiscountSubtotal( Integer.parseInt(columnData) );
					break;
				// 41.顧客担当コード
				case 41:
					// 顧客担当コード
					if( null != columnData && false == isHankakuEiSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{顧客担当コード：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{顧客担当コード：必須項目}";
					}
					kyaTantouCd = columnData;
					salesDto.setSalHaUserName( columnData );
					break;
				// 42.売上営業日
				case 42:
					// 売上営業日
					if( null != columnData && false == GrDate.isParseDate( columnData, "yyyy/MM/dd" ) ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上営業日：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上営業日：必須項目}";
					}
					salesOpenDate = GrDate.strToDate2( columnData);
					salesDto.setSalOpenDate( salesOpenDate );
					break;
				// 43.組番号
				case 43:
					// 組番号
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{組番号：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{組番号：必須項目}";
					}
					salesDto.setSalGroupNo( Integer.parseInt(columnData) );
					break;
				// 44.指名フラグ
				case 44:
					// 指名フラグ
					if( null != columnData && (!columnData.equals("true") && !columnData.equals("false"))) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{指名フラグ：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{指名フラグ：必須項目}";
					}
					if (columnData.equals("true")) {
						salesDto.setSalNominateFlg( true );
					} else if (columnData.equals("false")) {
						salesDto.setSalNominateFlg( false );
					}
					break;
				// 45.売上小計（セール・タイムセール・割引前）
				case 45:
					// 売上小計（セール・タイムセール・割引前）
					if( null != columnData && false == isHankakuSuji ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上小計（セール・タイムセール・割引前）：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上小計（セール・タイムセール・割引前）：必須項目}";
					}
					salesDto.setSalGoodsSubtotal( Integer.parseInt(columnData) );
					break;
				// 46.返品営業日
				case 46:
					if (returnedFlg == 1) {
						// 返品営業日
						if( null != columnData && false == GrDate.isParseDate( columnData, "yyyy/MM/dd" ) ) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{返品営業日：データ不正}";
						}
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDto.setImportError( true );
							this.valiMessage += "{返品営業日：返品伝票区分が1の場合必須}";
						}
					}
					salesDto.setSalReturnedOpenDate( GrDate.strToDate2( columnData) );
					break;
				// 47.売上時金券お釣り区分
				case 47:
					// 売上時金券お釣り区分
					if( null != columnData && (!columnData.equals("true") && !columnData.equals("false")) ) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時金券お釣り区分：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDto.setImportError( true );
						this.valiMessage += "{売上時金券お釣り区分：必須項目}";
					}
					if (columnData.equals("true")) {
						salesDto.setSalTticketChangeKbn( true );
					} else if (columnData.equals("false")) {
						salesDto.setSalTticketChangeKbn( false );
					}
					break;
				}

				idx++;
			}
		} catch( NumberFormatException nfe ) {
			this.exceptionPrint(nfe);
			salesDto.setImportError( true );
		} catch( Exception e ) {
			this.exceptionPrint(e);
			salesDto.setImportError( true );
			return salesDto;
		}


		//会社コード登録
		CompanyDto companyDto =
			this.companyDao.selectById( companyCd );
		if( null == companyDto ) {
			// エラー
			salesDto.setImportError( true );
		}
		salesDto.setCompanyCd( companyCd );

		salesDto.setRegUser( HmConst.BATCH_SYSTEM_USERID );
		salesDto.setRegDate( GrDate.getSysTimestamp() );
		salesDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
		salesDto.setTimestamp( GrDate.getSysTimestamp() );

		salesDto.setSalWeekCd(hanyouGetItemCd(HmConst.HCD_WEEK_CD,GrDate.getDayOfWeek(salesOpenDate)));

		HansokuUserDto hansokuUserDto = this.hansokuUserDao.selectById(companyCd, haUserId);

		salesDto.setSalHaUserName(hansokuUserDto.getHaUserName());

		HansokuUserDto hansokuUserDto2 = this.hansokuUserDao.selectById(companyCd, kyaTantouCd);

		salesDto.setSalKyaTantouName( hansokuUserDto2.getHaUserName() );

		return salesDto;
	}

	/**
	 * 明細データチェック
	 *
	 */
	private SalesDetailsDto validateDetailData( final Integer companyCd, final List<String> salesColumns ) {

		SalesDetailsDto salesDetailDto = new SalesDetailsDto();

		// カラム数チェック 09-07-12カラムチェック多いときのみに変更matuda
		final int allColumnCnt = 23;
		if( allColumnCnt < salesColumns.size() ) {
			salesDetailDto.setImportError( true );
			this.valiMessage += "{項目数超過}";
		}

		// カラム数分ループ　※カラムの詳細については\doc\7.DB\顧客インポート項目.xlsxを参照
		int idx = 1;
		// 店舗コード
		Integer officeCd = null;

		String salTermId = null;

		String goodsId = null;

		String discountKbn = null;

		try {
			for( String columnData : salesColumns ) {

//				// 書式チェック(全角+全角・半角スペース)
//				boolean isZenkakuAllSpace = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_ZENKAKU_ALL_SPACE );
//				// 書式チェック(全角カタカナ+全角半角スペース)
//				boolean isZenkakuKatakana = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_ZENKAKU_KATAKANA );
				// 書式チェック(半角数字)
				boolean isHankakuSuji = false;
				try {
					Integer.parseInt(columnData);
					isHankakuSuji = true;
				} catch (Exception e) {
					//Exceptionの場合、スルー
				}
//				boolean isHankakuSuji = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_HNKAKU_SUJI );
				// 書式チェック(半角英数字)
//				boolean isHankakuEiSuji = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_HNKAKU_EISUJI );
//				// 書式チェック(半角英数字+記号)
//				boolean isHankakuEiSujiKigou = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU );
//				// 書式チェック(URL)
//				boolean isUrl = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_URL );
//				// 書式チェック(メールアドレス)
//				boolean isMailAddress = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_MAIL_ADDRESS );
				// 書式商品ID
				boolean isGoodsId = GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_GOODS_ID);

				columnData = false == GrStr.isBlank( columnData ) ? columnData : null;

				switch( idx ) {
				// 1.店舗コード
				case 1:
					// 存在チェック(店舗コード)
					if( false == this.isRealizeOffice(companyCd, Integer.parseInt(columnData)) && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{店舗コード：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{店舗コード：必須項目}";
					}
					officeCd = Integer.parseInt(columnData);
					salesDetailDto.setOfficeCd( Integer.parseInt(columnData) );
					break;
				// 2.端末ID
				case 2:
//					// 存在チェック(端末ID)
//					if( false == this.isRealizeTerm(companyCd,officeCd,columnData) && null != columnData ) {
//						// エラー
//						salesDetailDto.setImportError( true );
//						this.valiDetailMessage += "{端末ID：データ不正}";
//					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{端末ID：必須項目}";
					}
					salTermId = columnData;
					salesDetailDto.setSadTermId( columnData );
					break;
				// 3.レシート番号
				case 3:
					// レシート番号
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{レシート番号：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{レシート番号：必須項目}";
					}
					// 存在チェック(レシート番号)
					if (null != columnData) {
						if (salesDao.selectCntBySalesNo(companyCd, salTermId, Integer.parseInt(columnData), isDbVerUnder9()) == 0 ) {
							// エラー
							salesDetailDto.setImportError( true );
							this.valiDetailMessage += "{レシート番号：不一致}";
						}
					}
					salesDetailDto.setSalesNo( Integer.parseInt(columnData) );
					break;
				// 4.売上明細No
				case 4:
					// 売上明細No
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{売上明細No：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{売上明細No：必須項目}";
					}
					salesDetailDto.setSalesDetailsNo( Integer.parseInt(columnData) );
					break;
				// 5.数量
				case 5:
					// 数量
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{数量：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{数量：必須項目}";
					}
					salesDetailDto.setSadAmount( Integer.parseInt(columnData) );
					break;
				// 6.売上時商品価格
				case 6:
					// 売上時商品価格
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{売上時商品価格：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{売上時商品価格：必須項目}";
					}
					salesDetailDto.setSadGoodsPrice( Integer.parseInt(columnData) );
					break;
				// 7.割引区分
				case 7:
					// 割引区分
					if (null != columnData) {
						if( !columnData.equals("1") && !columnData.equals("2") ) {
							// エラー
							salesDetailDto.setImportError( true );
							this.valiDetailMessage += "{割引区分：データ不正}";
						}
					}
					discountKbn = columnData;
					salesDetailDto.setSadDiscountKbn( columnData );
					break;
				// 8.円割引
				case 8:
					// 円割引
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{円割引：データ不正}";
					}
					if (discountKbn != null) {
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDetailDto.setImportError( true );
							this.valiDetailMessage += "{円割引：必須項目}";
						}
						salesDetailDto.setSadDiscountPrice( Integer.parseInt(columnData) );
					} else {
						salesDetailDto.setSadDiscountPrice(0);
					}
					break;
				// 9.％割引
				case 9:
					// ％割引
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{％割引：データ不正}";
					}
					if (discountKbn != null) {
						// 必須チェック
						if (null == columnData) {
							// エラー
							salesDetailDto.setImportError( true );
							this.valiDetailMessage += "{％割引：必須項目}";
						}
						salesDetailDto.setSadDiscountPercent( Integer.parseInt(columnData) );
					} else {
						salesDetailDto.setSadDiscountPercent(0);
					}
					break;
				// 10.売上時セール価格
				case 10:
					// 売上時セール価格
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{売上時セール価格：データ不正}";
					}
					if (columnData != null) {
						salesDetailDto.setSadSalePrice( Integer.parseInt(columnData) );
					} else {
						salesDetailDto.setSadSalePrice(0);
					}
					break;
				// 11.売上時セール％引き
				case 11:
					// 売上時セール％引き
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{売上時セール％引き：データ不正}";
					}
					if (columnData != null) {
						salesDetailDto.setSadSalePercent( Integer.parseInt(columnData) );
					} else {
						salesDetailDto.setSadSalePercent(0);
					}
					break;
				// 12.売上時ポイント区分
				case 12:
					// 売上時ポイント区分
					if( (!columnData.equals("0") && !columnData.equals("1") && !columnData.equals("2")) && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{売上時ポイント区分：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{売上時ポイント区分：必須項目}";
					}
					salesDetailDto.setSadPointKbn( columnData );
					break;
				// 13.売上時手動設定ポイント
				case 13:
					// 売上時手動設定ポイント
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{売上時手動設定ポイント：データ不正}";
					}
					if (columnData != null) {
						salesDetailDto.setSadManualPoint( Integer.parseInt(columnData) );
					} else {
						salesDetailDto.setSadManualPoint(0);
					}
					break;
				// 14.売上時タイムセール価格
				case 14:
					// 売上時タイムセール価格
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{売上時タイムセール価格：データ不正}";
					}
					if (columnData != null) {
						salesDetailDto.setSadTimeSalePrice( Integer.parseInt(columnData) );
					} else {
						salesDetailDto.setSadTimeSalePrice(0);
					}
					break;
				// 15.売上時タイムセール％引き
				case 15:
					// 売上時タイムセール％引き
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{売上時タイムセール％引き：データ不正}";
					}
					if (columnData != null) {
						salesDetailDto.setSadTimeSalePercent( Integer.parseInt(columnData) );
					} else {
						salesDetailDto.setSadTimeSalePercent(0);
					}
					break;
				// 16.割引額（商品割引）
				case 16:
					// 割引額（商品割引）
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{割引額（商品割引）：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{割引額（商品割引）：必須項目}";
					}
					salesDetailDto.setSadDiscount( Integer.parseInt(columnData) );
					break;
				// 17.クーポン割引額
				case 17:
					// クーポン割引額
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{クーポン割引額：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{クーポン割引額：必須項目}";
					}
					salesDetailDto.setSadDiscountCoupon( Integer.parseInt(columnData) );
					break;
				// 18.クーポン割引数量
				case 18:
					// クーポン割引数量
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{クーポン割引数量：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{クーポン割引数量：必須項目}";
					}
					salesDetailDto.setSadDiscountCouponAmount( Integer.parseInt(columnData) );
					break;
				// 19.商品ID
				case 19:
					// 商品ID
					if( false == isGoodsId && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{商品ID：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{商品ID：必須項目}";
					}
					goodsId = columnData;
					salesDetailDto.setSadGoodsId( columnData );
					break;
				// 20.売上時商品合計金額（セール・タイムセール適応後、商品割引適応後）
				case 20:
					// 売上時商品合計金額（セール・タイムセール適応後、商品割引適応後）
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{売上時商品合計金額（セール・タイムセール適応後、商品割引適応後）：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{売上時商品合計金額（セール・タイムセール適応後、商品割引適応後）：必須項目}";
					}
					salesDetailDto.setSadGoodsTotal( Integer.parseInt(columnData) );
					break;
				// 21.商品グループ
				case 21:
					// 商品グループ
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{商品グループ：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{商品グループ：必須項目}";
					}
					salesDetailDto.setSadGoodsGroup( columnData );
					break;
				// 22.その他商品番号
				case 22:
					// その他商品番号
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{その他商品番号：データ不正}";
					}
					// 必須チェック
					if (columnData != null) {
						salesDetailDto.setSadOtherGoodsNo( Integer.parseInt(columnData) );
					} else {
						salesDetailDto.setSadOtherGoodsNo(0);
					}
					break;
				// 23.売上営業日
				case 23:
					// 売上営業日
					if( false == GrDate.isParseDate( columnData, "yyyy/MM/dd" ) && null != columnData ) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{売上営業日：データ不正}";
					}
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesDetailDto.setImportError( true );
						this.valiDetailMessage += "{売上営業日：必須項目}";
					}
					salesDetailDto.setSadOpenDate( GrDate.strToDate2( columnData) );
					break;
				}
				idx++;
			}
		} catch( NumberFormatException nfe ) {
			this.exceptionPrint(nfe);
			salesDetailDto.setImportError( true );
		} catch( Exception e ) {
			this.exceptionPrint(e);
			salesDetailDto.setImportError( true );
			return salesDetailDto;
		}

		//会社コード登録
		CompanyDto companyDto =
			this.companyDao.selectById( companyCd );
		if( null == companyDto ) {
			// エラー
			salesDetailDto.setImportError( true );
		}
		salesDetailDto.setCompanyCd( companyCd );

		salesDetailDto.setRegUser( HmConst.BATCH_SYSTEM_USERID );
		salesDetailDto.setRegDate( GrDate.getSysTimestamp() );
		salesDetailDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
		salesDetailDto.setTimestamp( GrDate.getSysTimestamp() );

		GoodsDto goodsDto = this.goodsDao.selectById(companyCd, goodsId);
		if (null == goodsDto) {
			// エラー
			salesDetailDto.setImportError( true );
		}
		salesDetailDto.setSadGoodsName(goodsDto.getGdsGoodsName());

		return salesDetailDto;
	}


	/**
	 * 店舗コードの存在チェック
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	private boolean isRealizeOffice(Integer companyCd, Integer officeCd) {

		OfficeDto officeDto =
			this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);
		if ( null != officeDto ) {
			// 存在する場合
			return true;
		}

		return false;
	}

	/**
	 * 端末IDの存在チェック
	 * @param companyCd
	 * @param officeCd
	 * @param potTermId
	 * @return
	 */
	private boolean isRealizeTerm(Integer companyCd, Integer officeCd, String potTermId) {

		PosTermDto posTermDto =
			this.posTermDao.selectById(companyCd, officeCd, potTermId);
		if (null != posTermDto) {
			// 存在する場合
			return true;
		}

		return false;
	}

	/**
	 * 汎用マスタデータの存在チェック
	 * @param hanyouCd
	 * @param itemCd
	 * @return
	 */
	private boolean isRealizeHanyou( String hanyouCd, String itemCd ) {

		HanyouMastDto hanyouMastDto =
			this.hanyouMastDao.selectById( hanyouCd, itemCd );
		if( null != hanyouMastDto ) {
			// 存在する場合
			return true;
		}

		return false;
	}

	/**
	 * 年代種別の存在チェック
	 * @param companyCd
	 * @param consumerKbnCd
	 * @return
	 */
	private boolean isRealizeConsumerKbn(Integer companyCd, String consumerKbnCd) {

		ConsumerKbnDto consumerKbn = consumerKbnDao.selectByConsumerKbnCd(companyCd, consumerKbnCd);
		if(null != consumerKbn) {
			return true;
		}
		return false;
	}

	/**
	 * 汎用コード取得
	 * @param hanyouCd
	 * @param itemName
	 * @return hanyouCd内に 同一itemNameが存在する場合nullを返す。
	 */
	private String hanyouGetItemCd( String hanyouCd, final String itemName ){

		List<HanyouMastDto> lis = this.hanyouMastDao.selectItemCdByItemName(hanyouCd, itemName);

		return lis.size() == 1 ? lis.get(0).getItemCd() : null;
	}

//	/**
//	 * 汎用ネーム取得
//	 * @param hanyouCd
//	 * @param itemCd
//	 */
//	private String hanyouGetItemName( String hanyouCd, final String itemCd ){
//
//		HanyouMastDto dto = this.hanyouMastDao.selectById(hanyouCd, itemCd);
//
//		return null == dto ? null : dto.getItemName();
//	}

	/**
	 * タスク初期処理 ※トランザクション
	 *
	 * @return true : 正常 false :
	 *         タスクキャンセル（配信データなしまたは削除フラグ=trueまたは配信ステータス論理エラーのため）
	 */
	private boolean initProc() throws IOException {

		writeResultFile("売上データインポート処理開始");

		final DynamicTaskDto dtDto =
			this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final Integer companyCd = Integer.valueOf( dtDto.getDtParam1() );	// 会社コード
//		final String haUserId =  dtDto.getDtParam2();						// 販促ユーザID

		// アプリ利用会社情報の取得
		CompanyDto companyDto =
			this.companyDao.selectById( companyCd );

		// アプリ利用会社情報のチェック
		if( null == companyDto ) {
			clog.warn("[initProc]会社情報なし");
			return true;
		}


		// 売上データ移行情報取得
		SalesDataTransitionDto salesDataTransitionDao = this.salesDataTransitionDao.selectById(companyCd);


		// 売上データインポートステータスの更新
		if( true == HmConst.SALES_IMPEXP_STS_INDICATE.equals( salesDataTransitionDao.getSdtImportStatus() ) ) {
			// [処理予定] → [処理中]に更新
			this.salesDataTransitionDao.updateImportStatus( companyCd, HmConst.SALES_IMPEXP_STS_IN, HmConst.BATCH_SYSTEM_USERID );
		} else {
			// [処理予定]でなければタスク終了（データ論理エラー）
			clog.error( "[initProc]売上データステータス不正[" + salesDataTransitionDao.getSdtImportStatus() + "]");
			return true;
		}

		// 顧客データインポート日時の更新
		this.salesDataTransitionDao.updateImportDatetime( companyCd, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID );

		// 顧客データインポートエラー件数を初期化
		this.salesDataTransitionDao.updateImportErrCnt( companyCd, 0, HmConst.BATCH_SYSTEM_USERID );

		clog.info("[initProc]売上データインポートタスク初期処理完了[会社コード=" + companyCd + "]");

		return false;
	}

	/**
	 * タスク終了処理 ※トランザクション
	 */
	private void endProc() throws IOException {

		final DynamicTaskDto dtDto =
			this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final Integer companyCd = Integer.valueOf( dtDto.getDtParam1() );	// 会社コード

		// ステータスを更新
		if( true == this.exceptionFlg ) {
			// [処理完了（エラー有り）]に更新
			this.salesDataTransitionDao.updateImportStatus( companyCd,	HmConst.SALES_IMPEXP_STS_ERR, HmConst.BATCH_SYSTEM_USERID );
			writeResultFile("売上データインポート処理完了（予期しない例外）");
		} else if( true == this.cancelFlg ) {
			// [キャンセル]に更新
			this.salesDataTransitionDao.updateImportStatus( companyCd, HmConst.SALES_IMPEXP_STS_CANCEL, HmConst.BATCH_SYSTEM_USERID );
			writeResultFile("売上データインポート処理完了（キャンセル）");
		} else if( this.importErrFlg ) {
			this.salesDataTransitionDao.updateImportStatus( companyCd, HmConst.SALES_IMPEXP_STS_ERR, HmConst.BATCH_SYSTEM_USERID );
			writeResultFile("売上データインポート処理完了（エラーあり）");
			clog.warn("[executeTask]売上データインポートタスクを終了します。（エラーあり）---------------------------");
		} else {
			// [処理完了]に更新
			this.salesDataTransitionDao.updateImportStatus( companyCd, HmConst.SALES_IMPEXP_STS_END, HmConst.BATCH_SYSTEM_USERID );
			writeResultFile("売上データインポート処理完了（正常）");
		}

		clog.info("[initProc]売上データインポートタスク終了処理完了[会社コード=" + companyCd + "]");
	}

	/**
	 * 処理結果ファイル格納フォルダパス取得
	 * @param companyCd
	 * @return
	 */
	private String getRetFilePath() throws IOException {

		final DynamicTaskDto dtDto =
			this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final Integer companyCd = Integer.valueOf( dtDto.getDtParam1() );	// 会社コード

		String retFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator +
			HmConst.SALES_KANRI_FOLDER_NAME +
			File.separator +
			HmConst.IMPORT_DATA_FOLDER_NAME +
			File.separator +
			"result.txt";

		return retFilePath;
	}

	/**
	 * 処理結果ファイル格納フォルダパス取得（ディレクトリのみ）
	 * @param companyCd
	 * @return
	 */
	private String getRetFilePathDir() throws IOException {

		final DynamicTaskDto dtDto =
			this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final Integer companyCd = Integer.valueOf( dtDto.getDtParam1() );	// 会社コード

		String retFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator +
			HmConst.SALES_KANRI_FOLDER_NAME +
			File.separator +
			HmConst.IMPORT_DATA_FOLDER_NAME ;

		return retFilePath;
	}

	/**
	 * インポートCSVファイル一時格納フォルダフルパス取得
	 * @param companyCd
	 * @return
	 */
	private String getCsvTempFilePath() throws IOException {

		final DynamicTaskDto dtDto =
			this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final Integer companyCd = Integer.valueOf( dtDto.getDtParam1() );	// 会社コード
		final String haUserId = dtDto.getDtParam2();						// 販促ユーザID
		final String fileName = dtDto.getDtParam3();						// インポートファイル名

		String retFilePath =
			this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator +
			HmConst.USER_FOLDER_NAME +
			File.separator +
			haUserId +
			File.separator +
			HmConst.IMPORT_SALES_DATA_TEMP_FOLDER_NAME +
			File.separator +
			fileName;

		return retFilePath;
	}

	/**
	 * インポートCSVファイル一時格納フォルダフルパス取得
	 * @param companyCd
	 * @return
	 */
	private String getCsvTempDetailFilePath() throws IOException {

		final DynamicTaskDto dtDto =
			this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final Integer companyCd = Integer.valueOf( dtDto.getDtParam1() );	// 会社コード
		final String haUserId = dtDto.getDtParam2();						// 販促ユーザID
		final String fileName = dtDto.getDtParam4();						// インポートファイル名

		String retFilePath =
			this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator +
			HmConst.USER_FOLDER_NAME +
			File.separator +
			haUserId +
			File.separator +
			HmConst.IMPORT_SALES_DETAIL_DATA_TEMP_FOLDER_NAME +
			File.separator +
			fileName;

		return retFilePath;
	}



	/**
	 * 会社テーブルのインポートファイル名を更新
	 *
	 */
	private void updLastImpFileName( final Integer companyCd ) {

		final DynamicTaskDto dtDto =
			this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final String fileName = dtDto.getDtParam3();	// インポートファイル名

		final String detailFileName = dtDto.getDtParam4();	// インポートファイル名

		this.salesDataTransitionDao.updateImpFile( companyCd, fileName, HmConst.BATCH_SYSTEM_USERID );

		this.salesDataTransitionDao.updateImpDetailFile( companyCd, detailFileName, HmConst.BATCH_SYSTEM_USERID );
	}

	/**
	 * 処理結果ファイルの書き込み
	 * @throws IOException
	 * @throws FileNotFoundException
	 * @throws UnsupportedEncodingException
	 */
	private void writeResultFile(final String text) throws IOException{

		if(null == this.resultWriter){
			if(!GrFile.isExistFile(this.getRetFilePath())){
				//ディレクトリ生成
				GrFile.makeDirectory( this.getRetFilePathDir() );
				//空ファイル生成
				GrFile.createFile( this.getRetFilePath() );
			}
			// 11/03/18 ootsubo ファイル作成と同期を取るよう修正
			this.resultWriter = GrFile.getBufferedWriter( this.getRetFilePath(), "UTF-8", true );
		}

		String now = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy/MM/dd HH:mm:ss");

		this.resultWriter.write("[" + now + "]" + text);
		this.resultWriter.newLine();
		this.resultWriter.flush();
	}


}