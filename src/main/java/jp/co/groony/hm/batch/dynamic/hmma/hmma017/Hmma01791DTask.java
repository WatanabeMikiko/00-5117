package jp.co.groony.hm.batch.dynamic.hmma.hmma017;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.zip.ZipException;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dao.GenerationDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupLinkDao;
import jp.co.groony.hm.dao.KokyakuOfficeMappingDao;
import jp.co.groony.hm.dao.KokyakuRezeptDao;
import jp.co.groony.hm.dao.KyaImportRirekiDao;
import jp.co.groony.hm.dao.MailGroupDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GenerationDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;
import jp.co.groony.hm.dto.KokyakuOfficeMappingDto;
import jp.co.groony.hm.dto.KokyakuRezeptDto;
import jp.co.groony.hm.dto.KyaImportRirekiDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.hm.logic.OutsideKokyakuRezeptLinkLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrCipher;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import au.com.bytecode.opencsv.CSVReader;

/**
 * 顧客データインポートタスク
 *
 * ※HmTaskを継承する。 ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author ootsubo
 */
public class Hmma01791DTask extends HmDTask {

	/**
	 * 子クラス用のロガー
	 */
	private static Logger clog = Logger.getLogger(Hmma01791DTask.class);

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
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 顧客グループ管理テーブルDAO
	 */
	public KokyakuKanriGroupDao kokyakuKanriGroupDao;

	/**
	 * 顧客グループ管理リンクテーブルDAO
	 */
	public KokyakuKanriGroupLinkDao kokyakuKanriGroupLinkDao;

	/**
	 * 販促ユーザテーブルDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * メールグループDAO
	 */
	public MailGroupDao mailGroupDao;

	/**
	 * 顧客インポート履歴DAO
	 */
	public KyaImportRirekiDao kyaImportRirekiDao;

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
	 * エラーメッセージ(重複専用)
	 */
	private String valiSameMessage;

	/**
	 * 顧客インポートＩＤ
	 */
	private String kirSearchKey;

	/**
	 * Hmサブシステム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * 顧客共通ロジック
	 */
	public transient KokyakuLogic kokyakuLogic;

	/**
	 * 年代マスタTBL DAO
	 */
	public GenerationDao generationDao;

	/**
	 * パラメータマスタ（会社単位）DAO
	 */
	public CParamMastDao cParamMastDao;

	/**
	 * 店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 顧客所属店舗マッピングDAO
	 */
	public KokyakuOfficeMappingDao kokyakuOfficeMappingDao;

	/**
	 * 配信フラグFALSE
	 */
	public static final String DELIVERY_FLG_FALSE = "0";
	/**
	 * 配信フラグTRUE
	 */
	public static final String  DELIVERY_FLG_TRUE = "1";

	/**
	 * 限定検索設定
	 */
	private boolean isLimitedDisplayKokyaku1;

	/**
	 * インポート実施ユーザーの所属店舗リスト
	 */
	private List<OfficeDto> officeList;

	/**
	 * 他社レセコン連携の種別
	 */
	public String outsideRezeptCd;
	/**
	 * 他社レセコン連携の有無
	 */
	private boolean outsideRezeptLinkFlg;

	/**
	 * 他社連携レセコン 会社識別
	 */
	private String outsideRezeptLinkKey;

	/**
	 * 顧客 他社レセコン連携DAO(S2コンポーネント)
	 */
	public KokyakuRezeptDao kokyakuRezeptDao;

	/**
	 * 他社レセコン連携
	 * CSV連携ファイル出力データリスト
	 */
	private List<HashMap<String, Object>> kokyaku_data_list;

	/**
	 * 他社レセコン csv顧客連携ロジック
	 */
	public OutsideKokyakuRezeptLinkLogic outsideKokyakuRezeptLinkLogic;

	/**
	 *保険 続柄（本人：1、家族：2、退職世帯主別/準世帯主：3）
	 */
	private  List<FormListDto> relationshipKbnItems;
	/**
	 *保険 負担割合（3割：1、未収10割：2、就学前2割：3、前期高齢1割：4、前期高齢2割：5、前期高齢3割：6、...
	 */
	private List<FormListDto> burdenRatioKbnItems;

	/**
	 * 記号・番号の暗号化キー
	 */
	private GrCipher grCipher;

	/**
	 * コンストラクタ ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name：スレッド名称
	 * @param companyCd：会社コード
	 */
	public Hmma01791DTask(String name) {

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

		clog.info("[executeTask]顧客データインポートタスクを開始します。---------------------------------------------");

		try {

			// 初期処理
			this.cancelFlg = this.initProc();

			if( false == this.cancelFlg ) {
				// 顧客データインポート
				this.importKokyaku();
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
	 * 顧客データインポート
	 *
	 */
	public void importKokyaku() throws IOException {

		final DynamicTaskDto dtDto =
			this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final Integer companyCd = Integer.valueOf( dtDto.getDtParam1() );	// 会社コード
		final String encodeKbn = dtDto.getDtParam4();						// エンコード区分
		final String importType = dtDto.getDtParam5();						// インポートタイプ
		final String colRefStr = dtDto.getDtParam7();						// 顧客項目との関連付け

		// インポートファイルパス
		String kyaImpTmpFilePath = this.getCsvTempFilePath();

		FileInputStream is = new FileInputStream( kyaImpTmpFilePath );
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

		// 限定検索設定を確認する
		CParamMastDto param = this.cParamMastDao.selectById(companyCd, HmConst.LIMITED_DISPLAY_KOKYAKU1);
		this.isLimitedDisplayKokyaku1 = (param != null && HmConst.PARAM_ON.equals(param.getParamValue()));

		//他社レセコン連携
		//csv連携ファイルは店舗ごとに作るので、所属店舗が必要
		if (this.outsideRezeptLinkFlg) {
			this.isLimitedDisplayKokyaku1 = true;
		}

		// 限定検索設定が有効の場合、インポート実施ユーザーの所属店舗を取得する
		if (this.isLimitedDisplayKokyaku1) this.officeList = this.officeDao.selectByUserId2(companyCd, dtDto.getRegUser());

		// 初期化
		this.cancelFlg = false;
		this.exceptionFlg = false;
		this.importErrFlg = false;
		// カウンタ
		int allcnt = 0;		//インポート予定件数（CSVファイル行数）
//		int endcnt = 0;		//処理済み件数（正常、エラー含むトータル処理件数）
		int errcnt = 0;		//処理エラー件数
		CSVReader csvReader = new CSVReader( in );
		List<String[]> csvLines = null;

		try {
			csvLines = csvReader.readAll();
			// インポートCSVファイルの行数を取得
			allcnt = csvLines == null ? 0 : csvLines.size();
			writeResultFile( "インポート予定件数 = " + String.valueOf( allcnt ) + "件" );

			int idx = 1;
			for( String[] line : csvLines ) {

				try {
					this.valiMessage = "";
					this.valiSameMessage = "";

	            	// 1レコードのカラム単位でリスト作成。
					Object[] list_array = this.reOrderColumns(Arrays.asList( line ), colRefStr);
	            	List<String> kyaColumns = (List<String>)list_array[0];
	            	List<String> kokyakuRezeptColumns = (List<String>)list_array[1];

	            	//テンプレートの項目のチェック
	            	if( this.templateCheck(kyaColumns, idx) ){
						errcnt += 1;
	            		writeResultFile( "テンプレートの項目のためインポートしません[行番号=" + String.valueOf(idx) + "]" + this.valiMessage );
	            	}else{

		            	// 登録処理
		            	this.insertKokyaku( kyaColumns, importType, companyCd, kokyakuRezeptColumns );
		            	if( true == HmConst.IMPORT_TYPE_OVERWRITE.equals( importType ) ){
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
		            	}else if(true == HmConst.IMPORT_TYPE_NOT_OVERWRITE.equals( importType ) ||
		               			true == HmConst.IMPORT_TYPE_NO_CHECK_INSERT.equals( importType )){
		            		//同一データ上書き無し
			            	if( false == GrStr.isBlank( this.valiMessage )  ) {
			            		this.importErrFlg = true;
								errcnt += 1;
			            		writeResultFile( "データエラーのためインポートしません[行番号=" + String.valueOf(idx) + "]" + this.valiSameMessage + this.valiMessage );
			            	}
		            	}

		            	//他社レセコン連携
		            	if (this.outsideRezeptLinkFlg) {
							//300件ごとにCSV連携ファイルを出力する
							if (kokyaku_data_list.size() >=300) {
								//csvファイル出力(パスワード付きzip)
								this.outsideKokyakuRezeptLinkLogic.createKokyakuRezeptCsv(companyCd, this.kokyaku_data_list, HmConst.BATCH_SYSTEM_USERID);
								this.kokyaku_data_list.clear();
							}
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
					if( ( 0 != idx && 0 == idx%100 ) || ( allcnt == idx ) ) {
			        	// 進捗を更新
						this.companyDao.updateImpPercent( companyCd, idx * 100 / csvLines.size(), HmConst.BATCH_SYSTEM_USERID, GrFile.getFileName(kyaImpTmpFilePath) );
		        		writeResultFile("インポート中 ： " + String.valueOf(idx) + "件完了（内" + String.valueOf(errcnt) + "件エラー）");
		        	}

					idx++;
	        	}
            }

			//他社レセコン連携
			if (this.outsideRezeptLinkFlg) {
				if (this.kokyaku_data_list.size() > 0) {
					//csvファイル出力(パスワード付きzip)
					this.outsideKokyakuRezeptLinkLogic.createKokyakuRezeptCsv(companyCd, this.kokyaku_data_list, HmConst.BATCH_SYSTEM_USERID);
					this.kokyaku_data_list.clear();
				}
			}

			//履歴データセット
			KyaImportRirekiDto dto = new KyaImportRirekiDto();
			dto.setCompanyCd( companyCd );				//会社コード
			dto.setKirSearchKey(this.kirSearchKey);		//顧客インポート履歴ＩＤ（インポート指示時間 +　ログイン者ＩＤ）
			dto.setKirDspTime(dtDto.getDtParam6());		//顧客インポート時間
			this.kyaImportRirekiDao.insert(dto);

            // 処理結果ファイル出力
//            this.outResultFile( companyCd, idx-1, idx-errorCnt-1, sb.toString() );

			this.updLastImpFileName( companyCd );

            clog.info("[initProc]顧客データ登録完了[会社コード=" + companyCd + "]");

        } catch( IOException e ) {
        	this.exceptionPrint(e);
        	csvReader.close();
            in.close();
        	is.close();
            this.exceptionFlg = true;
        } finally {
        	csvReader.close();
            in.close();
            is.close();
        }
	}

	/**
	 * 顧客項目の関連付けにより項目の並び順を変える
	 *
	 * @param kyaColumns
	 * @param colRefStr
	 * @return Objectの配列 0:顧客、1:他社レセコン保険者情報
	 */
	private Object[] reOrderColumns(List<String> kyaColumns, String colRefStr) {

		//顧客
		List<String> bufList = new ArrayList<String>();
		//他社レセコン保険者情報
		List<String> outside_rezept_bufList = new ArrayList<String>();

		String[] colNum = colRefStr.split(",");
		Integer idx = null;

        //顧客コード
		if (!GrStr.isBlank(colNum[0])) {
			idx = new Integer(colNum[0]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}

		//顧客区分
		if (!GrStr.isBlank(colNum[1])) {
			idx = new Integer(colNum[1]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}

        //当社担当コード
		if (!GrStr.isBlank(colNum[2])) {
			idx = new Integer(colNum[2]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}


		//2017/06/09 sekihara 顧客グループ追加。以下のindexが１つずつずれる
		 //顧客グループ
		if (!GrStr.isBlank(colNum[3])) {
			idx = new Integer(colNum[3]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
		/*
        //顧客名
		if (!GrStr.isBlank(colNum[2])) {
			idx = new Integer(colNum[2]);
			bufList.add(kyaColumns.get(idx));
		} else {
			bufList.add("");
		}
		*/
        //顧客名（姓）
		if (!GrStr.isBlank(colNum[4])) {
			idx = new Integer(colNum[4]);
			bufList.add(kyaColumns.get(idx));
		} else {
			bufList.add("");
		}
        //顧客名（名）
		if (!GrStr.isBlank(colNum[5])) {
			idx = new Integer(colNum[5]);
			bufList.add(kyaColumns.get(idx));
		} else {
			bufList.add("");
		}
        //顧客名（フリガナ）
		if (!GrStr.isBlank(colNum[6])) {
			idx = new Integer(colNum[6]);
			bufList.add(GrStr.cnvZenkaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
		//2010/08/21 ikemoto 顧客から敬称を削除。以下のindexが１つずつずれる
		/*
        //顧客敬称
		if (!GrStr.isBlank(colNum[6])) {
			idx = new Integer(colNum[6]);
			bufList.add(kyaColumns.get(idx));
		} else {
			bufList.add("");
		}
		*/
        //性別
		if (!GrStr.isBlank(colNum[7])) {
			idx = new Integer(colNum[7]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //血液型
		if (!GrStr.isBlank(colNum[8])) {
			idx = new Integer(colNum[8]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //郵便番号
		if (!GrStr.isBlank(colNum[9])) {
			idx = new Integer(colNum[9]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
		/*
        //【郵便番号２のため空白】
		bufList.add("");
		*/
        //都道府県
		if (!GrStr.isBlank(colNum[10])) {
			idx = new Integer(colNum[10]);
			bufList.add(kyaColumns.get(idx));
		} else {
			bufList.add("");
		}
        //住所１
		if (!GrStr.isBlank(colNum[11])) {
			idx = new Integer(colNum[11]);
			bufList.add(GrStr.cnvZenkaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //住所２
		if (!GrStr.isBlank(colNum[12])) {
			idx = new Integer(colNum[12]);
			bufList.add(GrStr.cnvZenkaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //住所３
		if (!GrStr.isBlank(colNum[13])) {
			idx = new Integer(colNum[13]);
			bufList.add(GrStr.cnvZenkaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //年代
		if (!GrStr.isBlank(colNum[14])) {
			idx = new Integer(colNum[14]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //誕生日/設立日
		if (!GrStr.isBlank(colNum[15])) {
			idx = new Integer(colNum[15]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //電話番号
		if (!GrStr.isBlank(colNum[16])) {
			idx = new Integer(colNum[16]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
		/*
        //【電話番号２のため空白】
		bufList.add("");
        //【電話番号３のため空白】
		bufList.add("");
		*/
        //携帯番号
		if (!GrStr.isBlank(colNum[17])) {
			idx = new Integer(colNum[17]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
		/*
        //【携帯番号２のため空白】
		bufList.add("");
        //【携帯番号３のため空白】
		bufList.add("");
		*/
        //FAX番号
		if (!GrStr.isBlank(colNum[18])) {
			idx = new Integer(colNum[18]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
		/*
        //【FAX番号２のため空白】
		bufList.add("");
        //【FAX番号３のため空白】
		bufList.add("");
		*/
        //ホームページURL
		if (!GrStr.isBlank(colNum[19])) {
			idx = new Integer(colNum[19]);
			bufList.add(kyaColumns.get(idx));
		} else {
			bufList.add("");
		}
        //メールアドレス
		if (!GrStr.isBlank(colNum[20])) {
			idx = new Integer(colNum[20]);
			bufList.add(kyaColumns.get(idx));
		} else {
			bufList.add("");
		}
        //アドレス区分
		if (!GrStr.isBlank(colNum[21])) {
			idx = new Integer(colNum[21]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
		/*
        //【メールグループのため空白】
		bufList.add("");
		*/
        //会員番号
		if (!GrStr.isBlank(colNum[22])) {
			idx = new Integer(colNum[22]);
			bufList.add(kyaColumns.get(idx));
		} else {
			bufList.add("");
		}
        //職業コード
		if (!GrStr.isBlank(colNum[23])) {
			idx = new Integer(colNum[23]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //勤務先名
		if (!GrStr.isBlank(colNum[24])) {
			idx = new Integer(colNum[24]);
			bufList.add(GrStr.cnvZenkaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //部署
		if (!GrStr.isBlank(colNum[25])) {
			idx = new Integer(colNum[25]);
			bufList.add(GrStr.cnvZenkaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //役職
		if (!GrStr.isBlank(colNum[26])) {
			idx = new Integer(colNum[26]);
			bufList.add(GrStr.cnvZenkaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //勤務先郵便番号
		if (!GrStr.isBlank(colNum[27])) {
			idx = new Integer(colNum[27]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
		/*
        //【勤務先郵便番号のため空白】
		bufList.add("");
		*/
        //勤務先都道府県
		if (!GrStr.isBlank(colNum[28])) {
			idx = new Integer(colNum[28]);
			bufList.add(kyaColumns.get(idx));
		} else {
			bufList.add("");
		}
        //勤務先住所1
		if (!GrStr.isBlank(colNum[29])) {
			idx = new Integer(colNum[29]);
			bufList.add(GrStr.cnvZenkaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //勤務先住所2
		if (!GrStr.isBlank(colNum[30])) {
			idx = new Integer(colNum[30]);
			bufList.add(GrStr.cnvZenkaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //勤務先住所3
		if (!GrStr.isBlank(colNum[31])) {
			idx = new Integer(colNum[31]);
			bufList.add(GrStr.cnvZenkaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //勤務先電話
		if (!GrStr.isBlank(colNum[32])) {
			idx = new Integer(colNum[32]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}
		/*
        //【勤務先電話２のため空白】
		bufList.add("");
        //【勤務先電話３のため空白】
		bufList.add("");
		*/
        //カルテ
		if (!GrStr.isBlank(colNum[33])) {
			idx = new Integer(colNum[33]);
			bufList.add(kyaColumns.get(idx));
		} else {
			bufList.add("");
		}

        //ポイント残高
		if (!GrStr.isBlank(colNum[34])) {
            try {
    			idx = new Integer(colNum[34]);
    			bufList.add(kyaColumns.get(idx));
            } catch (NumberFormatException e){
            	bufList.add("");
            }
		} else {
			bufList.add("");
		}

		//最新来店日
		if (!GrStr.isBlank(colNum[35])) {
			idx = new Integer(colNum[35]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}

		//login Password
		if (!GrStr.isBlank(colNum[36])) {
			idx = new Integer(colNum[36]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}

		//ＤＭ配信有無
		if (!GrStr.isBlank(colNum[37])) {
			idx = new Integer(colNum[37]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}

		//メルマガ配信有無
		if (!GrStr.isBlank(colNum[38])) {
			idx = new Integer(colNum[38]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}

		// アフターフォローメール配信有無
		if (!GrStr.isBlank(colNum[39])) {
			idx = new Integer(colNum[39]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}

		// ニュースレター配信有無
		if (!GrStr.isBlank(colNum[40])) {
			idx = new Integer(colNum[40]);
			bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
		} else {
			bufList.add("");
		}

		int col_idx = 41;

		//他社レセコン連携の項目
		if (this.outsideRezeptLinkFlg) {

			//施術開始日
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//保険者情報の有無
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//保険証の切替
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
			} else {
				outside_rezept_bufList.add("0");
			}
			col_idx++;
			//保険者番号
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//保険者種別
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(kyaColumns.get(idx));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//保険者名
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(kyaColumns.get(idx));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//記号
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(kyaColumns.get(idx));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//番号
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(kyaColumns.get(idx));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//資格取得日
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//期限
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//事業所名
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(kyaColumns.get(idx));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//事業所住所
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(kyaColumns.get(idx));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//続柄
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//負担割合
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//被保険者・世帯主 名前（姓
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(kyaColumns.get(idx));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//被保険者・世帯主 名前（名
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(kyaColumns.get(idx));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//被保険者・世帯主 フリガナ
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(GrStr.cnvZenkaku(kyaColumns.get(idx)));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//被保険者・世帯主 性別
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//被保険者・世帯主 郵便番号
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//被保険者・世帯主 都道府県
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(kyaColumns.get(idx));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//被保険者・世帯主 住所１
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(GrStr.cnvZenkaku(kyaColumns.get(idx)));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//被保険者・世帯主 住所２
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(GrStr.cnvZenkaku(kyaColumns.get(idx)));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//被保険者・世帯主 住所３
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(GrStr.cnvZenkaku(kyaColumns.get(idx)));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//被保険者・世帯主 電話番号
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
			//医療助成の有無
			if (!GrStr.isBlank(colNum[col_idx])) {
				idx = new Integer(colNum[col_idx]);
				outside_rezept_bufList.add(GrStr.zenkakuToHankaku(kyaColumns.get(idx)));
			} else {
				outside_rezept_bufList.add("");
			}
			col_idx++;
		}

		Object[] list_array = new Object[2];
		//顧客
		list_array[0] = bufList;
		//他社レセコン保険者情報
		list_array[1] = outside_rezept_bufList;

		return list_array;
	}

	/**
	 * テンプレート項目チェック
	 * @param kyaColumns CSVカラム
	 * @param idx CSV行番号
	 * @return テンプレートのカラムtrue インサートデータfalse
	 */
	private boolean templateCheck(List<String> kyaColumns , int idx){

		//1行目1列目2列目のチェック
		if( 1 == idx && "顧客コード".equals(kyaColumns.get(0)) ) return true;
		return false;
	}


	/**
	 * 顧客データ登録
	 * @param kyaColumns
	 * @param importType
	 * @param companyCd
	 * @param kokyakuRezeptColumns 顧客 他社レセコン連携 保険情報
	 * @throws ParseException
	 * @throws NoSuchPaddingException
	 * @throws NoSuchAlgorithmException
	 * @throws BadPaddingException
	 * @throws IllegalBlockSizeException
	 * @throws InvalidKeyException
	 * @throws IOException
	 * @throws ZipException
	 */
	private void insertKokyaku( final List<String> kyaColumns, final String importType, final Integer companyCd, List<String> kokyakuRezeptColumns ) throws ParseException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException, NoSuchAlgorithmException, NoSuchPaddingException, ZipException, IOException {

//		Integer kokyakuCd = null;
//		boolean sameMailAddress = false;
		boolean existKaiinNo = false;

		// validation
		List<KokyakuKanriGroupLinkDto> kokyakuKanriGroupLinkDtoList = new ArrayList<KokyakuKanriGroupLinkDto>();
		KokyakuDto kokyakuDto = this.validateData( companyCd, importType, kyaColumns, kokyakuKanriGroupLinkDtoList);

		//他社レセコン連携
		KokyakuRezeptDto kokyakuRezeptDto = null;
		if (this.outsideRezeptLinkFlg && kokyakuDto != null && !kokyakuDto.isImportError()) {

			//顧客 他社レセコン連携 保険情報
			//データチェック
			kokyakuRezeptDto = this.kokyakuRezeptValidateData( companyCd, importType, kokyakuRezeptColumns, kokyakuDto);
		}

		if( null == kokyakuDto ){
			return;
		}
		//顧客新規登録:true
		boolean kokyakuInsFlg = true;

		try {
			// エラー
			if( true == kokyakuDto.isImportError() ) {
				return;
			}

			//他社レセコン連携 保険者情報エラー
			if (this.outsideRezeptLinkFlg) {
				if (kokyakuRezeptDto.isImportError()) {
					return;
				}
			}

			// データ取込 重複チェックあり 同一データSKIP
			if( true == HmConst.IMPORT_TYPE_NOT_OVERWRITE.equals( importType ) ) {
				// 顧客CDチェック
				if( null != kokyakuDto.getKokyakuCd() ) {
						this.valiMessage += "{顧客コード：空白にしてください}";
						existKaiinNo = true;
						return;
				}
				// メールアドレス重複チェック
				if( null != kokyakuDto.getKyaMailAddress() ) {
					List<KokyakuDto> li1 =
						this.kokyakuDao.selectByKyaMailAddress( companyCd, kokyakuDto.getKyaMailAddress() );
					if( 0 < li1.size() ) {
//						kokyakuCd = li1.get(0).getKokyakuCd();
//						sameMailAddress = true;
						this.valiMessage += "{メールアドレス：重複}";
						return;
					}
				}
				// 登録上限チェック
				boolean isLimitOver = this.validateAddLimit( companyCd );
				if( true == isLimitOver ) {
					kokyakuDto.setImportError( true );
					this.valiMessage += "{登録上限数オーバー}";
					return;
				}

				//会員番号
				kokyakuDto.setKyaKaiinNo(this.kokyakuLogic.createKaiinNo());
				//年齢、年代、仮の生年月日設定
				kokyakuDto = this.kokyakuLogic.mathcKokyakuAge(kokyakuDto);

				// 顧客の新規登録
				this.kokyakuDao.insert( kokyakuDto );

				// 新規登録で自動登録した顧客コードを取得
				Integer newKokyakuCd = this.kokyakuDao.getCurrvalKokyakuCdSeq();
				// 顧客コードセット
				kokyakuDto.setKokyakuCd(newKokyakuCd);

				//顧客グループ新規登録
				for(KokyakuKanriGroupLinkDto kokyakuKanriGroupLinkDto : kokyakuKanriGroupLinkDtoList){
					kokyakuKanriGroupLinkDto.setKokyakuCd(newKokyakuCd);
					this.kokyakuKanriGroupLinkDao.insert(kokyakuKanriGroupLinkDto);
				}

				// 顧客所属店舗マッピングの登録
				registKokyakuOfficeMapping(kokyakuDto);

			}else if( true == HmConst.IMPORT_TYPE_OVERWRITE.equals( importType ) ) {//データ更新
				// 顧客CDチェック
				if( null == kokyakuDto.getKokyakuCd() ) {
					this.valiMessage += "{顧客コード：記載なし}";
					return;
				}else{
					existKaiinNo = true;
				}
//				// メールアドレス重複チェック
//				if( null != kokyakuDto.getKyaMailAddress() ) {
//					List<KokyakuDto> li1 =
//						this.kokyakuDao.selectByKyaMailAddress( companyCd, kokyakuDto.getKyaMailAddress() );
//					if( 0 < li1.size() ) {
//						kokyakuCd = li1.get(0).getKokyakuCd();
//						sameMailAddress = true;
//					}
//				}
				//重複条件時、UPDATE
				KokyakuDto nowDataDto = new KokyakuDto();
				if( true == existKaiinNo ) {
//				if( true == sameMailAddress || true == existKaiinNo ) {
//					if( sameMailAddress == true && existKaiinNo == false ) {
//						nowDataDto =
//							this.kokyakuDao.selByMailAddress( companyCd, kokyakuDto.getKyaMailAddress() );
//					}else{
//						nowDataDto =
//							this.kokyakuDao.selectByCompanyKokyaku( companyCd, kokyakuDto.getKokyakuCd() );
//					}
					nowDataDto = this.kokyakuDao.selectByCompanyKokyaku( companyCd, kokyakuDto.getKokyakuCd() );
					if( null == nowDataDto ) {
						this.valiMessage += "{顧客コード：一致データなし}";
						return;
					}
					// update用DTOにCSVデータをセットする
					KokyakuDto updDto =
						this.setUpdateDto( nowDataDto, kokyakuDto, importType );
					//年齢、年代、仮の生年月日設定
					kokyakuDto = this.kokyakuLogic.mathcKokyakuAge(kokyakuDto);
					//顧客CDをSET
					updDto.setKokyakuCd(kokyakuDto.getKokyakuCd())  ;
					// 更新
					this.kokyakuDao.update( updDto );
					kokyakuInsFlg = false;

					//顧客グループコード更新登録
					this.kokyakuKanriGroupLinkDao.deleteByKokyakuCd(kokyakuDto.getKokyakuCd());
					for(KokyakuKanriGroupLinkDto kokyakuKanriGroupLinkDto : kokyakuKanriGroupLinkDtoList){
						this.kokyakuKanriGroupLinkDao.insert(kokyakuKanriGroupLinkDto);
					}


				} else {	//重複がないのでINSERT
					// 登録上限チェック
					boolean isLimitOver = this.validateAddLimit( companyCd );
					if( true == isLimitOver ) {
						kokyakuDto.setImportError( true );
						this.valiMessage += "{登録上限数オーバー}";
						return;
					}

					//会員番号
					kokyakuDto.setKyaKaiinNo(this.kokyakuLogic.createKaiinNo());
					//年齢、年代、仮の生年月日設定
					kokyakuDto = this.kokyakuLogic.mathcKokyakuAge(kokyakuDto);

					this.kokyakuDao.insert( kokyakuDto );

					// 新規登録で自動登録した顧客コードを取得
					Integer newKokyakuCd = this.kokyakuDao.getCurrvalKokyakuCdSeq();
					// 顧客コードセット
					kokyakuDto.setKokyakuCd(newKokyakuCd);

					//顧客グループ新規登録
					for(KokyakuKanriGroupLinkDto kokyakuKanriGroupLinkDto : kokyakuKanriGroupLinkDtoList){
						kokyakuKanriGroupLinkDto.setKokyakuCd(newKokyakuCd);
						this.kokyakuKanriGroupLinkDao.insert(kokyakuKanriGroupLinkDto);
					}

					// 顧客所属店舗マッピングの登録
					registKokyakuOfficeMapping(kokyakuDto);

				}

			//データ取込 重複チェックなし
			} else if( true == HmConst.IMPORT_TYPE_NO_CHECK_INSERT.equals( importType ) ) {
				// 登録上限チェック
				boolean isLimitOver = this.validateAddLimit( companyCd );
				if( true == isLimitOver ) {
					kokyakuDto.setImportError( true );
					this.valiMessage += "{登録上限数オーバー}";
					return;
				}

				//会員番号
				kokyakuDto.setKyaKaiinNo(this.kokyakuLogic.createKaiinNo());
				//年齢、年代、仮の生年月日設定
				kokyakuDto = this.kokyakuLogic.mathcKokyakuAge(kokyakuDto);

				this.kokyakuDao.insert( kokyakuDto );

				// 新規登録で自動登録した顧客コードを取得
				Integer newKokyakuCd = this.kokyakuDao.getCurrvalKokyakuCdSeq();
				// 顧客コードセット
				kokyakuDto.setKokyakuCd(newKokyakuCd);

				//顧客グループコード新規登録
				for(KokyakuKanriGroupLinkDto kokyakuKanriGroupLinkDto : kokyakuKanriGroupLinkDtoList){
					kokyakuKanriGroupLinkDto.setKokyakuCd(newKokyakuCd);
					this.kokyakuKanriGroupLinkDao.insert(kokyakuKanriGroupLinkDto);
				}

				// 顧客所属店舗マッピングの登録
				registKokyakuOfficeMapping(kokyakuDto);

			}
		} catch( Exception e ) {
			this.exceptionPrint(e);
			kokyakuDto.setImportError( true );
			this.exceptionFlg = true;
		}

		//他社レセコン連携
		if (this.outsideRezeptLinkFlg && !this.exceptionFlg) {

			//他社レセコン連携の顧客更新
			kokyakuRezeptDto = this.updateOutsideRezeptLink(kokyakuDto, kokyakuRezeptDto, kokyakuInsFlg);

			//CSVファイル出力データリストに追加
			HashMap<String, Object> kokyaku_data = new HashMap<String, Object>();
			kokyaku_data.put("KokyakuDto", kokyakuDto);
			kokyaku_data.put("KokyakuRezeptDto", kokyakuRezeptDto);
			this.kokyaku_data_list.add(kokyaku_data);

		}


		return;
	}

//	/**
//     * Lucene検索に必要なデータ作成
//     * @param rmdDto
//     * @param miDto
//     * @throws IOException
//     */
//    public void makeLuceneData( final KokyakuDto kDto )
//    throws IOException {
//
//    	String luceneRootPath =
//    		this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
//			File.separator  +
//			HmConst.COMPANY_FOLDER_NAME +
//			File.separator +
//			kDto.getCompanyCd() +
//			File.separator +
//			HmConst.KKANRI_FOLDER_NAME +
//			File.separator +
//			kDto.getKyaStorageFolderName() +
//			File.separator +
//			HmConst.LUCENE_ROOT;
//
//
//    	String searchData = "";
//        //顧客名
//        if (!GrStr.isBlank(kDto.getKyaName())) {
//        	searchData += kDto.getKyaName();
//        }
//        //フリ仮名
//        if (!GrStr.isBlank(kDto.getKyaFurigana())) {
//        	searchData += kDto.getKyaFurigana();
//        }
//        //郵便番号
//        if (!GrStr.isBlank(kDto.getKyaPostNo1())) {
//        	searchData += kDto.getKyaPostNo1();
//        }
//        //都道府県
//        if (!GrStr.isBlank(kDto.getKyaAddCd())) {
//        	HanyouMastDto hDto = hanyouMastDao.selectById(HmConst.HCD_AREA_CD, kDto.getKyaAddCd());
//        	searchData += hDto.getItemName();
//        }
//        //住所１
//        if (!GrStr.isBlank(kDto.getKyaAddress1())) {
//        	searchData += kDto.getKyaAddress1();
//        }
//        //住所2
//        if (!GrStr.isBlank(kDto.getKyaAddress2())) {
//        	searchData += kDto.getKyaAddress2();
//        }
//        //住所3
//        if (!GrStr.isBlank(kDto.getKyaAddress3())) {
//        	searchData += kDto.getKyaAddress3();
//        }
//        //生年月日
//        if (kDto.getKyaBirthday() != null) {
//        	searchData += GrDate.dateToStr(kDto.getKyaBirthday(), "yyyy'年'M'月'd'日'");
//        }
//        //メールアドレス
//        if (!GrStr.isBlank(kDto.getKyaMailAddress())) {
//        	searchData += kDto.getKyaMailAddress();
//        }
//        //備考
//        if (!GrStr.isBlank(kDto.getKyaBikou())) {
//        	searchData += kDto.getKyaBikou();
//        }
//
//    	// データファイルの作成***********
//    	// データファイルパス
//    	String docPath =
//    		luceneRootPath +
//    		File.separator +
//    		HmConst.LUCENE_DATA_FOLDER;
//
//    	this.makeDocumentFile(
//    			docPath,
//    			kDto.getKokyakuCd().toString(),
//    			searchData);
//
//    	// インデックスファイルの作成***********
//	   	// インデックスファイルパス
//    	String indexPath =
//    		luceneRootPath +
//    		File.separator +
//    		HmConst.LUCENE_INDEX_FOLDER;
//
//    	this.makeIndexFile(
//    			indexPath,
//    			kDto.getKokyakuCd().toString(),
//    			searchData);
//    }
//
//    /**
//	 * データファイル作成
//	 * @param docPath
//	 * @param mpaDto
//	 * @param rmdDto
//	 * @param miDto
//	 * @throws IOException
//	 */
//	private void makeDocumentFile(	final String docPath, final String fileName, String searchData )
//	throws IOException {
//
//	    // 書き込みストリームバッファ
//        BufferedWriter bw = null;
//        // 書き込みストリームのクローズ
//        if(bw != null){
//            bw.flush();
//            bw.close();
//        }
//
//		try {
//	        // 書き込みストリームの生成
//			GrFile.makeDirectory( docPath );
//			Writer fw = new OutputStreamWriter( new FileOutputStream( docPath + File.separator + fileName + ".txt" ), "UTF-8" );
//	        bw = new BufferedWriter( fw );
//
//	        //顧客データ
//	        searchData = GrStr.isBlank( searchData ) == true ? "" : searchData.replace( " ", "　" );
//	        bw.write(searchData);
//		} catch( Exception e ) {
//
//		} finally {
//		    // 書き込みストリームのクローズ
//		    if(bw != null){
//		        bw.flush();
//		        bw.close();
//		    }
//		}
//	}
//	/**
//	 * インデックスファイル作成
//	 * @param indexPath
//	 * @param mpaDto
//	 * @param rmdDto
//	 * @param miDto
//	 * @throws IOException
//	 */
//	public void makeIndexFile( final String indexPath, final String fileName, String searchData )
//	throws IOException {
//
//	    // 既存の場合、2重にインデックスが作成されるのでドキュメント削除
//	    this.defenseDoubleMakeIndex( indexPath, fileName, 1 );
//
//	    IndexWriter writer = this.openIndexWriter( indexPath, 1, false );
//	    writer.setMergeFactor(100);
//	    writer.setMaxBufferedDocs(100);
//	    if( null == writer ) {
//	    	clog.info( "インデックス作成失敗----indexPath：" + indexPath + " ファイル名：" + fileName );
//	    	return;
//	    }
//
//	    try {
//	        // ドキュメント設定
//	        Document doc = new Document();
//	        doc.add( new Field( "filepath", indexPath + "\\" + fileName + ".txt", Field.Store.YES, Index.NOT_ANALYZED ) );
//	        doc.add( new Field( "filename", fileName, Field.Store.YES, Index.NOT_ANALYZED ) );
//
//	        //顧客データ
//	        searchData = GrStr.isBlank( searchData ) == true ? "" : searchData.replace( " ", "　" );
//	        doc.add( new Field( "searchData", searchData, Field.Store.YES, Index.ANALYZED ) );
//
//	        // 登録
//	        writer.addDocument(doc);
//	        writer.expungeDeletes();
//			writer.optimize();
//	    } catch( Exception e ) {
//	    	clog.info( "インデックス作成失敗----indexPath：" + indexPath + " ファイル名：" + fileName );
//	    } finally {
//	    	writer.close();
//	    }
//	}
//
//	/**
//	 * 既存のインデックスが２重に作成されるのを回避
//	 * @param indexPath
//	 * @param cnt
//	 * @return
//	 * @throws IOException
//	 * @throws InterruptedException
//	 */
//	private void defenseDoubleMakeIndex( final String indexPath, final String fileName, int cnt )
//	throws IOException {
//
//		IndexReader reader = null;
//		try {
//			reader = IndexReader.open( indexPath );
//		} catch( FileNotFoundException e ) {
//			clog.info( "インデックスファイルが存在しない----indexPath：" + indexPath );
//			return;
//		}
//
//		try {
//			Term t = new Term( "filename", fileName );
//		    reader.deleteDocuments(t);
//		} catch( LockObtainFailedException e ) {
//			if( cnt > 10 ) {
//				clog.error( "インデックスファイルロックの為削除失敗----indexPath：" + indexPath + " ファイル名：" + fileName );
//				return;
//			}
//			try {
//				Thread.sleep(500);
//			} catch( InterruptedException ee ) {
//
//	    	}
//			this.defenseDoubleMakeIndex( indexPath, fileName, cnt+1 );
//		} finally {
//			reader.close();
//		}
//	}
//
//	/**
//	 * IndexWriter Open
//	 * @param indexPath
//	 * @param cnt
//	 * @return
//	 * @throws IOException
//	 * @throws InterruptedException
//	 */
//	public IndexWriter openIndexWriter( final String indexPath, int cnt, final boolean updateFlg )
//	throws IOException {
//
//		IndexWriter writer = null;
//
//		try {
//			writer = new IndexWriter( indexPath, new HmMailLuceneAnalyzer( 1, 3 ), updateFlg, MaxFieldLength.UNLIMITED );
//	    } catch( FileNotFoundException e ) {
//	    	writer = this.openIndexWriter( indexPath, cnt+1, true );
//	    } catch( LockObtainFailedException ee ) {
//	    	if( cnt > 10 ) {
//	    		clog.error( "インデックスファイルロックの為、WriterOpen失敗----indexPath：" + indexPath );
//				return null;
//			}
//			try {
//				Thread.sleep(500);
//			} catch( InterruptedException eee ) {
//
//	    	}
//			writer = this.openIndexWriter( indexPath, cnt+1, false );
//	    }
//
//	    // 待ちを入れてもロックされている場合は、
//	    // ロックファイルを削除したほうが良いかもしれない。
//
//	    return writer;
//	}


	/**
	 * update用DTOにCSVデータをセット
	 * @param nowDataDto
	 * @param csvDataDto
	 * @return
	 */
	private KokyakuDto setUpdateDto( KokyakuDto nowDataDto, KokyakuDto csvDataDto, final String importType ) {

		nowDataDto.setKyaKbn( csvDataDto.getKyaKbn() );						// 1.顧客区分
		nowDataDto.setKyaTantouCd( csvDataDto.getKyaTantouCd() );			// 2.担当者コード（当社担当者）
		nowDataDto.setKyaName( csvDataDto.getKyaName() );					// 3.社名・個人名 *
		nowDataDto.setKyaNameSei( csvDataDto.getKyaNameSei() );				// 4.顧客名(姓)
		nowDataDto.setKyaNameMei( csvDataDto.getKyaNameMei() );				// 5.顧客名(名)
		nowDataDto.setKyaFurigana( csvDataDto.getKyaFurigana() );			// 6.フリガナ
		nowDataDto.setKyaKeisyo( csvDataDto.getKyaKeisyo() );				// 7.敬称 *
		nowDataDto.setKyaSex( csvDataDto.getKyaSex() );						// 8.性別
		nowDataDto.setKyaBType( csvDataDto.getKyaBType() );					// 9.血液型
		nowDataDto.setKyaPostNo1( csvDataDto.getKyaPostNo1() );				// 10.郵便番号
		nowDataDto.setKyaAddCd( csvDataDto.getKyaAddCd() );					// 12.都道府県コード
		nowDataDto.setKyaAddress1( csvDataDto.getKyaAddress1() );			// 13.住所1
		nowDataDto.setKyaAddress2( csvDataDto.getKyaAddress2() );			// 14.住所2
		nowDataDto.setKyaAddress3( csvDataDto.getKyaAddress3() );			// 15.住所3
		nowDataDto.setKyaNendai( csvDataDto.getKyaNendai() );				// 16.年代
		nowDataDto.setKyaBirthday( csvDataDto.getKyaBirthday() );			// 17.誕生日(設立日)
		nowDataDto.setKyaTel1( csvDataDto.getKyaTel1() );					// 18.電話番号
		nowDataDto.setKyaMTel1( csvDataDto.getKyaMTel1() );					// 21.携帯電話番号
		nowDataDto.setKyaFax1( csvDataDto.getKyaFax1() );					// 24.FAX番号
		nowDataDto.setKyaHpUrl( csvDataDto.getKyaHpUrl() );					// 27.ホームページアドレス
		nowDataDto.setKyaMailAddress( csvDataDto.getKyaMailAddress() );		// 28.メールアドレス
		nowDataDto.setMakKbn( csvDataDto.getMakKbn() );						// 29.メールアドレス区分
		nowDataDto.setKyaMailGrpCd( csvDataDto.getKyaMailGrpCd() );			// 30.メールグループコード*
		nowDataDto.setKyaPublicKaiinNo( csvDataDto.getKyaPublicKaiinNo() );	// 31.公開会員番号
		nowDataDto.setKyaSyokugyoCd( csvDataDto.getKyaSyokugyoCd() );		// 32.職業コード
		nowDataDto.setKyaKinmuSakiMei( csvDataDto.getKyaKinmuSakiMei() );	// 33.勤務先名
		nowDataDto.setKyaBsyo( csvDataDto.getKyaBsyo() );					// 34.部署
		nowDataDto.setKyaYakusyoku( csvDataDto.getKyaYakusyoku() );			// 35.役職
		nowDataDto.setKyaKinmuSakiPost1( csvDataDto.getKyaKinmuSakiPost1() );	// 36.勤務先郵便番号
		nowDataDto.setKyaKinmuSakiAddCd( csvDataDto.getKyaKinmuSakiAddCd() );	// 38.勤務先都道府県コード
		nowDataDto.setKyaKinmuSakiAdd1( csvDataDto.getKyaKinmuSakiAdd1() );	// 39.勤務先住所1
		nowDataDto.setKyaKinmuSakiAdd2( csvDataDto.getKyaKinmuSakiAdd2() );	// 40.勤務先住所2
		nowDataDto.setKyaKinmuSakiAdd3( csvDataDto.getKyaKinmuSakiAdd3() );	// 41.勤務先住所3
		nowDataDto.setKyaKinmuSakiTel1( csvDataDto.getKyaKinmuSakiTel1() );	// 42.勤務先電話番号
		nowDataDto.setKyaKarte( csvDataDto.getKyaKarte() );					// 45.カルテ
		nowDataDto.setKyaPoint(csvDataDto.getKyaPoint() );					// 46.Point
		nowDataDto.setKyaPass( csvDataDto.getKyaPass() );					// ログインパスワード
		nowDataDto.setKyaGyosyuCd( csvDataDto.getKyaGyosyuCd() );			// 46.業種
		nowDataDto.setKyaRenmei1Sei( csvDataDto.getKyaRenmei1Sei() );		// 47.連名1（姓）
		nowDataDto.setKyaRenmei1Mei( csvDataDto.getKyaRenmei1Mei() );		// 48.連名1（名）
		nowDataDto.setKyaRenmei2Sei( csvDataDto.getKyaRenmei2Sei() );		// 49.連名2（姓）
		nowDataDto.setKyaRenmei2Mei( csvDataDto.getKyaRenmei2Mei() );		// 50.連名2（名）
		nowDataDto.setKyaRenmei3Sei( csvDataDto.getKyaRenmei3Sei() );		// 51.連名3（姓）
		nowDataDto.setKyaRenmei3Mei( csvDataDto.getKyaRenmei3Mei() );		// 52.連名3（名）
		nowDataDto.setKyaRenmei4Sei( csvDataDto.getKyaRenmei4Sei() );		// 53.連名3（姓）
		nowDataDto.setKyaRenmei4Mei( csvDataDto.getKyaRenmei4Mei() );		// 54.連名3（名）
		nowDataDto.setKyaTanName( csvDataDto.getKyaTanName() );				// 55.担当者名
		nowDataDto.setKyaTanMail( csvDataDto.getKyaTanMail() );				// 56.担当者メールアドレス
		nowDataDto.setKyaTanTel1( csvDataDto.getKyaTanTel1() );				// 57.担当者電話番号
		nowDataDto.setKyaTanMTel1( csvDataDto.getKyaTanMTel1() );			// 60.担当者携帯電話番号
		nowDataDto.setKyaTanAge( csvDataDto.getKyaTanAge() );				// 63.担当者年齢
		nowDataDto.setKyaTanSex( csvDataDto.getKyaTanSex() );				// 64.担当者性別
		nowDataDto.setKyaTanBsyo( csvDataDto.getKyaTanBsyo() );				// 65.担当部署名
		nowDataDto.setKyaTanBuka( csvDataDto.getKyaTanBuka() );				// 66.担当部課名
		nowDataDto.setKyaTanYaku( csvDataDto.getKyaTanYaku() );				// 67.担当者役職
		nowDataDto.setKyaTanBikou( csvDataDto.getKyaTanBikou() );			// 68.担当者備考
		nowDataDto.setKyaKetName( csvDataDto.getKyaKetName() );				// 69.決裁者名
		nowDataDto.setKyaKetMail( csvDataDto.getKyaKetMail() );				// 70.決裁者メールアドレス
		nowDataDto.setKyaKetTel1( csvDataDto.getKyaKetTel1() );				// 71.決裁者電話番号
		nowDataDto.setKyaKetMTel1( csvDataDto.getKyaKetMTel1() );			// 74.決裁者携帯電話番号
		nowDataDto.setKyaKetAge( csvDataDto.getKyaKetAge() );				// 77.決裁者年齢
		nowDataDto.setKyaKetSex( csvDataDto.getKyaKetSex() );				// 78.決裁者性別
		nowDataDto.setKyaKetBsyo( csvDataDto.getKyaKetBsyo() );				// 79.決裁者部署名
		nowDataDto.setKyaKetBuka( csvDataDto.getKyaKetBuka() );				// 80.決裁者部課名
		nowDataDto.setKyaKetYaku( csvDataDto.getKyaKetYaku() );				// 81.決裁者役職
		nowDataDto.setKyaKetBikou( csvDataDto.getKyaKetBikou() );			// 82.決裁者備考
		nowDataDto.setKyaDaiName( csvDataDto.getKyaDaiName() );				// 83.代表者名
		nowDataDto.setKyaDaiMail( csvDataDto.getKyaDaiMail() );				// 84.代表者メールアドレス
		nowDataDto.setKyaDaiTel1( csvDataDto.getKyaDaiTel1() );				// 85.代表者電話番号
		nowDataDto.setKyaDaiMTel1( csvDataDto.getKyaDaiMTel1() );			// 88.代表者携帯電話番号
		nowDataDto.setKyaDaiAge( csvDataDto.getKyaDaiAge() );				// 91.代表者年齢
		nowDataDto.setKyaDaiSex( csvDataDto.getKyaDaiSex() );				// 92.代表者性別
		nowDataDto.setKyaDaiYaku( csvDataDto.getKyaDaiYaku() );				// 93.代表者役職
		nowDataDto.setKyaDaiBikou( csvDataDto.getKyaDaiBikou() );			// 94.代表者備考
		nowDataDto.setKyaShohon( csvDataDto.getKyaShohon() );				// 95.資本金
		nowDataDto.setKyaEmp( csvDataDto.getKyaEmp() );						// 96.従業員数
		nowDataDto.setKyaNensyou( csvDataDto.getKyaNensyou() );				// 97.年商
		nowDataDto.setKyaLastPurchaseDate( csvDataDto.getKyaLastPurchaseDate() );	// 98.最終購入日
		nowDataDto.setDmAddressKbn( csvDataDto.getDmAddressKbn() );			// 99.DM宛先に表示する住所区分
		nowDataDto.setKyaDmFlg(csvDataDto.isKyaDmFlg());					//100.DM配信有無
		nowDataDto.setMgFlg(csvDataDto.isMgFlg());							//101.メルマガ配信有無
		nowDataDto.setAfmailFlg(csvDataDto.isAfmailFlg());					//102.アフターフォローメール購読フラグ
		nowDataDto.setNlmailFlg(csvDataDto.isNlmailFlg());					//103.ニュースレター購読フラグ
		nowDataDto.setKirSearchKey( this.kirSearchKey );					// 更新時に顧客インポート履歴検索キーも更新

		return nowDataDto;
	}

	/**
	 * データチェック
	 *
	 */
	private KokyakuDto validateData( final Integer companyCd, final String importType, final List<String> kyaColumns, List<KokyakuKanriGroupLinkDto> kokyakuKanriGroupLinkDtoList ) {

		KokyakuDto kokyakuDto = new KokyakuDto();

		// カラム数チェック 09-07-12カラムチェック多いときのみに変更matuda
		final int allColumnCnt = 99;
		if( allColumnCnt < kyaColumns.size() ) {
			kokyakuDto.setImportError( true );
			this.valiMessage += "{項目数超過}";
		}

		// カラム数分ループ　※カラムの詳細については\doc\7.DB\顧客インポート項目.xlsxを参照
		int idx = 1;
		// 顧客区分
		String kyaKbn = null;
		// 顧客名登録フラグ
		boolean isInsKyaName = false;
		// メールアドレス登録フラグ
		boolean isInsMailAddress = false;
		// 自動メール区分
		String mailKbn = null;
		//都道府県コード
		String areaCd = null;

		try {
			for( String columnData : kyaColumns ) {

				// 書式チェック(全角+全角・半角スペース)
				boolean isZenkakuAllSpace = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_ZENKAKU_ALL_SPACE );
				// 書式チェック(全角カタカナ+全角半角スペース)
				boolean isZenkakuKatakana = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_ZENKAKU_KATAKANA_ZENKAKKO );
				// 書式チェック(半角数字)
				boolean isHankakuSuji = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_HNKAKU_SUJI );
				// 書式チェック(半角英数字)
				boolean isHankakuEiSuji = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_HNKAKU_EISUJI );
				// 書式チェック(半角英数字+記号)
				boolean isHankakuEiSujiKigou = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU );
				// 書式チェック(URL)
				boolean isUrl = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_URL );
				// 書式チェック(メールアドレス)
				boolean isMailAddress = GrStr.isMatchRegularExpression( columnData, HmConst.EMAIL_VALIDATOR_PATTERN_CHECK );
				columnData = false == GrStr.isBlank( columnData ) ? columnData : null;


				switch( idx ) {

//				// 1.会社コード
//				case 1:
//					// 存在チェック(会社)
//					CompanyDto companyDto =
//						this.companyDao.selectById( Integer.valueOf( columnData ) );
//					if( null == companyDto ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//					}
//					// 自社以外の会社コードの場合
//					if( false == companyCd.equals( Integer.valueOf( columnData ) ) ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//					}
//					kokyakuDto.setCompanyCd( Integer.valueOf( columnData ) );
//					break;
//
				// 1.顧客コード
				case 1:
					if( true == HmConst.IMPORT_TYPE_NOT_OVERWRITE.equals( importType ) ||
						true == HmConst.IMPORT_TYPE_NO_CHECK_INSERT.equals( importType )) {
						if( GrStr.isBlank( columnData ) == false ) {
							// エラー
							kokyakuDto.setImportError( true );
							this.valiMessage += "{顧客コード：空白ではありません}";
							return null;
						}
					}else if( true == HmConst.IMPORT_TYPE_OVERWRITE.equals( importType ) ) {
						if( ( GrStr.isBlank( columnData ) == true ) || false == isHankakuSuji && null != columnData ) {
							// エラー
							kokyakuDto.setImportError( true );
							this.valiMessage += "{顧客コード：書式エラー}";
						}
						kokyakuDto.setKokyakuCd(Integer.valueOf(columnData));
					}
					break;

				// 2.顧客区分
				case 2:
					// 存在チェック(汎用マスタ)
					if( false == this.isRealizeHanyou( HmConst.HCD_KOKYAKU_KBN, columnData ) ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{顧客区分：データ不正}";
					}
					kyaKbn = columnData;
					kokyakuDto.setKyaKbn( columnData );
					break;

				// 3.当社担当コード
				case 3:
					// 存在チェック(販促ユーザ)
					HansokuUserDto hansokuUserDto =
						this.hansokuUserDao.selectById( companyCd, columnData );
					if( null == hansokuUserDto && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{当社担当コード：データ不正}";
					}
					kokyakuDto.setKyaTantouCd( columnData );
					break;

				// 4.顧客グループ
				case 4:
					if(columnData != null){
						String[] kokyakugroupList = columnData.split(":", 0);
						 for(String kokyakugroup : kokyakugroupList){
							 if(GrStr.isMatchRegularExpression( kokyakugroup, HmConst.PATTERN_HNKAKU_SUJI )){
								 if(kokyakuKanriGroupDao.selectByIdAndcompanyCd(Integer.parseInt(kokyakugroup),companyCd)!= null){
									// 存在チェック(顧客グループコード)
									 KokyakuKanriGroupLinkDto kokyakuKanriGroupLinkDto = new KokyakuKanriGroupLinkDto();
									 kokyakuKanriGroupLinkDto.setKokyakuGroupCode(Integer.parseInt(kokyakugroup));
									 kokyakuKanriGroupLinkDto.setKokyakuCd(kokyakuDto.getKokyakuCd());
									 kokyakuKanriGroupLinkDto.setRegUser( HmConst.BATCH_SYSTEM_USERID );
									 kokyakuKanriGroupLinkDto.setRegDate( GrDate.getSysTimestamp() );
									 kokyakuKanriGroupLinkDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
									 kokyakuKanriGroupLinkDto.setTimestamp( GrDate.getSysTimestamp() );
									 kokyakuKanriGroupLinkDtoList.add(kokyakuKanriGroupLinkDto);
								 } else {
									// 顧客管理グループテーブルに会社に属する顧客グループコードがなければエラー
									kokyakuDto.setImportError( true );
									this.valiMessage += "{顧客グループ：データ不正}";
									break;
								 }

							 } else {
								// 半角数値でなければ書式エラー
								kokyakuDto.setImportError( true );
								this.valiMessage += "{顧客グループ：書式エラー}";
								break;
							 }
						 }
					}
					 break;
				/*
				// 3.顧客名
				case 3:
					// 顧客区分[個人]の場合は入力された情報で登録しない(姓と名を結合した形で登録する)
					if( true == HmConst.KYA_KBN_KOJIN.equals( kyaKbn ) ) {
						break;
					} else if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) && null != columnData ) {
						// 顧客名登録フラグ
						isInsKyaName = true;
					}
					// 書式チェック(全角+全角・半角スペース)
					if( false == isZenkakuAllSpace && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{顧客名：書式エラー}";
					}
					kokyakuDto.setKyaName( columnData );
					break;
				*/
				// 5.顧客名(姓)
				case 5:
					/*2010/10/13 ikemoto 企業の場合は企業名を登録
					// 顧客区分[企業]の場合は登録しない
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						kokyakuDto.setKyaName( columnData );
						break;
					} else if( true == HmConst.KYA_KBN_KOJIN.equals( kyaKbn ) && null != columnData ) {
						// 顧客名登録フラグ
						isInsKyaName = true;
					}
					*/
					if(  null != columnData ) {
						// 顧客名登録フラグ
						isInsKyaName = true;
					}
					//-- 2014/8/27リリース 端末上顧客検索の改修 半角許可 書式チェックを行わない --
//					// 書式チェック(全角+全角・半角スペース)
//					if( false == isZenkakuAllSpace && null != columnData ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//						this.valiMessage += "{顧客名(姓)：書式エラー}";
//					}

					//2010/10/13 ikemoto 企業の場合は企業名を登録
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						kokyakuDto.setKyaName( columnData );
					} else {
						kokyakuDto.setKyaNameSei( columnData );
					}

					break;

				// 6.顧客名(名)
				case 6:
					// 顧客区分[企業]の場合は登録しない
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						break;
					} else if( true == HmConst.KYA_KBN_KOJIN.equals( kyaKbn ) && null != columnData ) {
						// 顧客名登録フラグ
						isInsKyaName = true;
					}
					//-- 2014/8/27リリース 端末上顧客検索の改修 書式チェックを行わない --
					// 書式チェック(全角+全角・半角スペース)
//					if( false == isZenkakuAllSpace && null != columnData ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//						this.valiMessage += "{顧客名(名)：書式エラー}";
//					}
					kokyakuDto.setKyaNameMei( columnData );
					break;

				// 7.フリガナ
				case 7:
					// 書式チェック(全角カタカナ+全角半角スペース)
					if( ( GrStr.isBlank( columnData ) == true ) || false == isZenkakuKatakana && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{フリガナ：書式エラー}";
					}

					kokyakuDto.setKyaFurigana( columnData );
					break;
				/*
				// 7.敬称
				case 7:
					// 企業の場合は登録しない→企業も登録可能09-05-10
//					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
//						break;
//					}
					kokyakuDto.setKyaKeisyo( columnData );
					break;
				*/
				// 8.性別
				case 8:
					// 企業の場合は登録しない
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						break;
					}
					// 存在チェック(汎用マスタ)
					if( false == this.isRealizeHanyou( HmConst.HCD_SEX_CD, columnData ) && null != columnData  ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{性別：データ不正}";
					}
					kokyakuDto.setKyaSex( columnData );
					break;

				// 9.血液型
				case 9:
					// 企業の場合は登録しない
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						break;
					}
					// 存在チェック(汎用マスタ)
					if( false == this.isRealizeHanyou( HmConst.HCD_BTYPE_CD, columnData ) && null != columnData  ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{血液型：データ不正}";
					}
					kokyakuDto.setKyaBType( columnData );
					break;

				// 10.郵便番号
				case 10:
					// 書式チェック(半角数字+記号)
					if( false == isHankakuEiSujiKigou && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{郵便番号：書式エラー}";
					}
					kokyakuDto.setKyaPostNo1( columnData );
					break;
				/*

				// 11. 郵便番号2
				case 11:
//					// 書式チェック(半角数字)
//					if( false == isHankakuSuji && null != columnData ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//						this.valiMessage += "{郵便番号2：書式エラー}";
//					}
//					kokyakuDto.setKyaPostNo2( columnData );
					break;
				*/
				// 11.都道府県
				case 11:
					//都道府県コード自動生成
					areaCd = null;
					if( false == GrStr.isBlank(columnData) ){
						areaCd = this.hanyouGetItemCd(HmConst.HCD_AREA_CD, columnData);
						if( GrStr.isBlank(areaCd) ){
							//エラー
							kokyakuDto.setImportError( true );
							this.valiMessage += "{都道府県：データ不正}";
						}else{
							//都道府県コードセット
							columnData = areaCd;
						}
					}
//					// 存在チェック(汎用マスタ)
//					if( false == this.isRealizeHanyou( HmConst.HCD_AREA_CD, columnData ) && null != columnData  ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//						this.valiMessage += "{都道府県：データ不正}";
//					}
					kokyakuDto.setKyaAddCd( columnData );
					break;

				// 12.住所1
				case 12:
					// 書式チェック(全角+全角・半角スペース)
					if( false == isZenkakuAllSpace && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{住所1：書式エラー}";
					}
					kokyakuDto.setKyaAddress1( columnData );
					break;

				// 13.住所2
				case 13:
					// 書式チェック(全角+全角・半角スペース)
					if( false == isZenkakuAllSpace && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{住所2：書式エラー}";
					}
					kokyakuDto.setKyaAddress2( columnData );
					break;

				// 14.住所3
				case 14:
					// 書式チェック(全角+全角・半角スペース)
					if( false == isZenkakuAllSpace && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{住所3：書式エラー}";
					}
					kokyakuDto.setKyaAddress3( columnData );
					break;

				// 15.年代
				case 15:
					// 企業の場合は登録しない
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						break;
					}
					// 存在チェック(年代マスタ)
//					if( false == this.isRealizeHanyou( HmConst.HCD_GENERATION_KBN, columnData ) && null != columnData  ) {
					if( false == this.isRealizeGeneration( companyCd, columnData ) && null != columnData  ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{年代：データ不正}";
					}
					kokyakuDto.setKyaNendai( columnData );
					break;

				// 16.誕生日(設立日)
				case 16:
					// 書式チェック(日付)
					if( null != columnData ) {
						columnData = columnData.replaceAll("-", "/");
					}
					if( false == GrDate.isParseDate( columnData, "yyyy/MM/dd" ) && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{誕生日(設立日)：書式エラー}";
						break;
					}
					kokyakuDto.setKyaBirthday( GrDate.strToDate2( columnData ) );
					break;

				// 17.電話番号
				case 17:
					// 書式チェック(半角数字+記号)
					if( false == isHankakuEiSujiKigou && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{電話番号：書式エラー}";
					}
					kokyakuDto.setKyaTel1( columnData );
					break;
				/*
				// 19.電話番号（市内局番）
				case 19:
//					// 書式チェック(半角数字)
//					if( false == isHankakuSuji && null != columnData ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//						this.valiMessage += "{電話番号（市内局番）：書式エラー}";
//					}
//					kokyakuDto.setKyaTel2( columnData );
					break;

				// 20.電話番号（加入者番号）
				case 20:
//					// 書式チェック(半角数字)
//					if( false == isHankakuSuji && null != columnData ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//						this.valiMessage += "{電話番号（加入者番号）：書式エラー}";
//					}
//					kokyakuDto.setKyaTel3( columnData );
					break;
				*/
				// 18.携帯電話番号
				case 18:
					// 企業の場合は登録しない
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						break;
					}
					// 書式チェック(半角数字+記号)
					if( false == isHankakuEiSujiKigou && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{携帯電話番号：書式エラー}";
					}
					kokyakuDto.setKyaMTel1( columnData );
					break;
				/*
				// 22.携帯電話番号（4～7桁）
				case 22:
//					// 企業の場合は登録しない
//					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
//						break;
//					}
//					// 書式チェック(半角数字)
//					if( false == isHankakuSuji && null != columnData ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//						this.valiMessage += "{携帯電話番号（4～7桁）：書式エラー}";
//					}
//					kokyakuDto.setKyaMTel2( columnData );
					break;

				// 23.携帯電話番号（8～11桁）
				case 23:
//					// 企業の場合は登録しない
//					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
//						break;
//					}
//					// 書式チェック(半角数字)
//					if( false == isHankakuSuji && null != columnData ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//						this.valiMessage += "{携帯電話番号（8～11桁）：書式エラー}";
//					}
//					kokyakuDto.setKyaMTel3( columnData );
					break;
				*/
				// 19.FAX番号
				case 19:
					// 書式チェック(半角数字+記号)
					if( false == isHankakuEiSujiKigou && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{FAX番号：書式エラー}";
					}
					kokyakuDto.setKyaFax1( columnData );
					break;
				/*
				// 25.FAX番号2
				case 25:
//					// 書式チェック(半角数字)
//					if( false == isHankakuSuji && null != columnData ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//						this.valiMessage += "{FAX番号2：書式エラー}";
//					}
//					kokyakuDto.setKyaFax2( columnData );
					break;

				// 26.FAX番号3
				case 26:
//					// 書式チェック(半角数字)
//					if( false == isHankakuSuji && null != columnData ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//						this.valiMessage += "{FAX番号3：書式エラー}";
//					}
//					kokyakuDto.setKyaFax3( columnData );
					break;
				*/
				// 20.ホームページURL
				case 20:
					// 書式チェック(URL)
					if( false == isUrl && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{ホームページURL：書式エラー}";
					}
					kokyakuDto.setKyaHpUrl( columnData );
					break;

				// 21.メールアドレス
				case 21:
					// 書式チェック(メールアドレス)
					if( false == isMailAddress && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{メールアドレス：書式エラー}";
					}
					if( null != columnData ) {
						//メールアドレス区分必須
						isInsMailAddress = true;
						//メールドメイン取得
						String itemCd = columnData.substring(columnData.indexOf("@"));
						//汎用マスター携帯ドメイン一覧チェック
						String mobile = this.hanyouGetItemName(HmConst.HCD_MOBILE_MAIL, itemCd);
						if( GrStr.isBlank(mobile) ){
							mailKbn = HmConst.MAK_KBN_PC;
						}else{
							mailKbn = HmConst.MAK_KBN_MB;
						}
					}

					kokyakuDto.setKyaMailAddress( columnData );
					//ＣＳＶファイルメール区分項目「,」項目が無い時の対応
					kokyakuDto.setMakKbn( mailKbn );
					break;

				// 22.メールアドレス区分
				case 22:
					// 存在チェック(汎用マスタ)
					if( false == this.isRealizeHanyou( HmConst.HCD_TARGET_KBN, columnData ) && null != columnData  ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{メールアドレス区分：データ不正}";
					}
					// メールアドレス登録時のみアドレス区分は必須登録
					if( true == isInsMailAddress && GrStr.isBlank(columnData)) {
						//メール区分指定ない場合自動生成の区分を使用
						columnData = mailKbn;
					}

					kokyakuDto.setMakKbn( columnData );
					break;
				/*
				// 30.メールグループ
				case 30:
					// 書式チェック(半角数字)
					Integer mailGrpCd = null;
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{メールグループ：データ不正}";
					} else if( true == isHankakuSuji && null != columnData ) {
						mailGrpCd = Integer.valueOf( columnData );
					}
					// 存在チェック(メールグループ)
					if( null != columnData ) {
						MailGroupDto mailGroupDto =
							this.mailGroupDao.selectById( Integer.valueOf( columnData ) );
						if( null == mailGroupDto ) {
							// エラー
							kokyakuDto.setImportError( true );
							this.valiMessage += "{メールグループ：データ不正}";
						}
					}
					kokyakuDto.setKyaMailGrpCd( mailGrpCd );
					break;
				*/
				// 23.会員番号
				case 23:
					// 企業の場合は登録しない→企業も登録可能09-05-10
//					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
//						break;
//					}
//					// 書式チェック(半角英数)
//					if( false == isHankakuEiSuji && null != columnData ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//						this.valiMessage += "{会員番号：書式エラー}";
//					}
//					kokyakuDto.setKyaKaiinNo( columnData );
					// 書式チェック(半角英数字+記号)
					if( false == isHankakuEiSujiKigou && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{会員番号：書式エラー}";
					}
					kokyakuDto.setKyaPublicKaiinNo( columnData );
					break;

				// 24.職業コード
				case 24:
					// 企業の場合は登録しない
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						break;
					}
					// 存在チェック(汎用マスタ)
					if( false == this.isRealizeHanyou( HmConst.HCD_JOB_CD, columnData ) && null != columnData  ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{職業コード：データ不正}";
					}
					kokyakuDto.setKyaSyokugyoCd( columnData );
					break;

				// 25.勤務先名
				case 25:
					// 企業の場合は登録しない
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						break;
					}
					kokyakuDto.setKyaKinmuSakiMei( columnData );
					break;

				// 26.部署
				case 26:
					// 企業の場合は登録しない
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						break;
					}
					kokyakuDto.setKyaBsyo( columnData );
					break;

				// 27.役職
				case 27:
					// 企業の場合は登録しない
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						break;
					}
					kokyakuDto.setKyaYakusyoku( columnData );
					break;

				// 28.勤務先郵便番号
				case 28:
					// 企業の場合は登録しない
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						break;
					}
					// 書式チェック(半角数字+記号)
					if( false == isHankakuEiSujiKigou && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{勤務先郵便番号：書式エラー}";
					}
					kokyakuDto.setKyaKinmuSakiPost1( columnData );
					break;
				/*
				// 37.勤務先郵便番号2
				case 37:
//					// 企業の場合は登録しない
//					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
//						break;
//					}
//					// 書式チェック(半角数字)
//					if( false == isHankakuSuji && null != columnData ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//						this.valiMessage += "{勤務先郵便番号2：書式エラー}";
//					}
//					kokyakuDto.setKyaKinmuSakiPost2( columnData );
					break;
				*/
				// 29.勤務先都道府県コード
				case 29:
					// 企業の場合は登録しない
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						break;
					}
					//都道府県コード自動生成
					areaCd = null;
					if( false == GrStr.isBlank(columnData) ){
						areaCd = this.hanyouGetItemCd(HmConst.HCD_AREA_CD, columnData);
						if( GrStr.isBlank(areaCd) ){
							//エラー
							kokyakuDto.setImportError( true );
							this.valiMessage += "{勤務先都道府県コード：データ不正}";

						}else{
							//都道府県コードセット
							columnData = areaCd;
						}
					}
//					// 存在チェック(汎用マスタ)
//					if( false == this.isRealizeHanyou( HmConst.HCD_AREA_CD, columnData ) && null != columnData  ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//						this.valiMessage += "{勤務先都道府県コード：データ不正}";
//					}
					kokyakuDto.setKyaKinmuSakiAddCd( columnData );
					break;

				// 30.勤務先住所1
				case 30:
					// 企業の場合は登録しない
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						break;
					}
					// 書式チェック(全角+全角・半角スペース)
					if( false == isZenkakuAllSpace && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{勤務先住所1：書式エラー}";
					}
					kokyakuDto.setKyaKinmuSakiAdd1( columnData );
					break;

				// 31.勤務先住所2
				case 31:
					// 企業の場合は登録しない
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						break;
					}
					// 書式チェック(全角+全角・半角スペース)
					if( false == isZenkakuAllSpace && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{勤務先住所2：書式エラー}";
					}
					kokyakuDto.setKyaKinmuSakiAdd2( columnData );
					break;

				// 32.勤務先住所3
				case 32:
					// 企業の場合は登録しない
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						break;
					}
					// 書式チェック(全角+全角・半角スペース)
					if( false == isZenkakuAllSpace && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{勤務先住所3：書式エラー}";
					}
					kokyakuDto.setKyaKinmuSakiAdd3( columnData );
					break;

				// 33.勤務先電話番号
				case 33:
					// 企業の場合は登録しない
					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
						break;
					}
					// 書式チェック(半角数字+記号)
					if( false == isHankakuEiSujiKigou && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{勤務先電話番号：書式エラー}";
					}
					kokyakuDto.setKyaKinmuSakiTel1( columnData );
					break;
				/*
				// 43.勤務先電話番号2
				case 43:
//					// 企業の場合は登録しない
//					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
//						break;
//					}
//					// 書式チェック(半角数字)
//					if( false == isHankakuSuji && null != columnData ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//						this.valiMessage += "{勤務先電話番号2：書式エラー}";
//					}
//					kokyakuDto.setKyaKinmuSakiTel2( columnData );
					break;

				// 44.勤務先電話番号3
				case 44:
//					// 企業の場合は登録しない
//					if( true == HmConst.KYA_KBN_KIGYO.equals( kyaKbn ) ) {
//						break;
//					}
//					// 書式チェック(半角数字)
//					if( false == isHankakuSuji && null != columnData ) {
//						// エラー
//						kokyakuDto.setImportError( true );
//						this.valiMessage += "{勤務先電話番号3：書式エラー}";
//					}
//					kokyakuDto.setKyaKinmuSakiTel3( columnData );
					break;
				*/
//				// 32.備考
//				case 32:
//					kokyakuDto.setKyaBikou( columnData );
//					break;
				// 34.カルテ
				case 34:
					kokyakuDto.setKyaKarte( columnData );
					break;

				// 35.ポイント残高
				case 35:

					// 書式チェック(半角数字)
					if( false == isHankakuSuji && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{ポイント残高：書式エラー}";
					} else {
    					if (columnData != null) {
    						if (columnData.length() > 9) {
        						// エラー
        						kokyakuDto.setImportError( true );
        						this.valiMessage += "{ポイント残高：9桁を超えています}";
        						break;
    						}
    						kokyakuDto.setKyaPoint( new Integer(columnData) );
    					}
					}
					break;

				// 36.最新来店日
				case 36:
					// 書式チェック(日付)
					if( false == GrDate.isParseDate( columnData, "yyyy/MM/dd HH:mm" ) && null != columnData ) {
						if( false == GrDate.isParseDate( columnData, "yyyy/MM/dd" ) && null != columnData ) {
							// エラー
							kokyakuDto.setImportError( true );
							this.valiMessage += "{最新来店日：書式エラー}";
							break;
						}
					} else {
						kokyakuDto.setKyaLastPurchaseDate( GrDate.cnvStr2Timestamp( columnData, "yyyy/MM/dd HH:mm" ) );
						break;
					}

					kokyakuDto.setKyaLastPurchaseDate( GrDate.cnvStr2Timestamp( columnData, "yyyy/MM/dd" ) );
					break;

				// 37.login password
				case 37:
					// 書式チェック(半角数字+記号)
					if( false == isHankakuEiSujiKigou && null != columnData ) {
						// エラー
						kokyakuDto.setImportError( true );
						this.valiMessage += "{ログインパスワード：書式エラー}";
					}
					kokyakuDto.setKyaPass(columnData);
					break;
				// 38.ＤＭ配信有無
				case 38:
					if(columnData != null){
						if(columnData.equals(DELIVERY_FLG_TRUE)){
							kokyakuDto.setKyaDmFlg(true);
						} else if (columnData.equals(DELIVERY_FLG_FALSE)) {
							kokyakuDto.setKyaDmFlg(false);
						} else {
							// エラー
							kokyakuDto.setImportError( true );
							this.valiMessage += "{ＤＭ配信有無：書式エラー}";
						}
					} else {
						kokyakuDto.setKyaDmFlg(true);
					}
					break;
				// 39.メルマガ/ステップメール配信有無
				case 39:
					if( columnData == null) {
						if(isInsMailAddress) {
							//メールアドレスの登録があるときはtrue
							kokyakuDto.setMgFlg(true);
						}else{
							//メールアドレスの登録がないときはfalse
							kokyakuDto.setMgFlg(false);
						}
					} else {
						if(columnData.equals(DELIVERY_FLG_TRUE)){
							if(!isInsMailAddress) {
								//メールアドレスがなくてtrueの場合はエラー
								kokyakuDto.setImportError( true );
								this.valiMessage += "{メルマガ/ステップメール配信有無：データ不正}";
							}
							kokyakuDto.setMgFlg(true);
						} else if (columnData.equals(DELIVERY_FLG_FALSE)) {
							kokyakuDto.setMgFlg(false);
						} else {
							// エラー
							kokyakuDto.setImportError( true );
							this.valiMessage += "{メルマガ/ステップメール配信有無：書式エラー}";
						}
					}
					break;
					// 40.アフターフォローメール購読フラグ
					case 40:
						if( columnData == null) {
							if(isInsMailAddress) {
								//メールアドレスの登録があるときはtrue
								kokyakuDto.setAfmailFlg(true);
							}else{
								//メールアドレスの登録がないときはfalse
								kokyakuDto.setAfmailFlg(false);
							}
						} else {
							if(columnData.equals(DELIVERY_FLG_TRUE)){
								if(!isInsMailAddress) {
									//メールアドレスがなくてtrueの場合はエラー
									kokyakuDto.setImportError( true );
									this.valiMessage += "{アフターフォローメール配信有無：データ不正}";
								}
								kokyakuDto.setAfmailFlg(true);
							} else if (columnData.equals(DELIVERY_FLG_FALSE)) {
								kokyakuDto.setAfmailFlg(false);
							} else {
								// エラー
								kokyakuDto.setImportError( true );
								this.valiMessage += "{アフターフォローメール配信有無：書式エラー}";
							}
						}
						break;
					// 41.ニュースレター購読フラグ
					case 41:
						if( columnData == null) {
							if(isInsMailAddress) {
								//メールアドレスの登録があるときはtrue
								kokyakuDto.setNlmailFlg(true);
							}else{
								//メールアドレスの登録がないときはfalse
								kokyakuDto.setNlmailFlg(false);
							}
						} else {
							if(columnData.equals(DELIVERY_FLG_TRUE)){
								if(!isInsMailAddress) {
									//メールアドレスがなくてtrueの場合はエラー
									kokyakuDto.setImportError( true );
									this.valiMessage += "{ニュースレター配信有無：データ不正}";
								}
								kokyakuDto.setNlmailFlg(true);
							} else if (columnData.equals(DELIVERY_FLG_FALSE)) {
								kokyakuDto.setNlmailFlg(false);
							} else {
								// エラー
								kokyakuDto.setImportError( true );
								this.valiMessage += "{ニュースレター配信有無：書式エラー}";
							}
						}
						break;

				}

				idx++;
			}
		} catch( NumberFormatException nfe ) {
			this.exceptionPrint(nfe);
			kokyakuDto.setImportError( true );
		} catch( Exception e ) {
			this.exceptionPrint(e);
			kokyakuDto.setImportError( true );
			return kokyakuDto;
		}


		//会社コード登録
		CompanyDto companyDto =
			this.companyDao.selectById( companyCd );
		if( null == companyDto ) {
			// エラー
			kokyakuDto.setImportError( true );
		}
		kokyakuDto.setCompanyCd( companyCd );

		// 顧客区分が[個人]の場合の顧客名設定
		if( true == HmConst.KYA_KBN_KOJIN.equals( kyaKbn ) ) {
			if( null != kokyakuDto.getKyaNameSei() &&  null != kokyakuDto.getKyaNameMei() ) {
				kokyakuDto.setKyaName( kokyakuDto.getKyaNameSei() + "　" + kokyakuDto.getKyaNameMei() );
			} else if( null != kokyakuDto.getKyaNameSei() &&  null == kokyakuDto.getKyaNameMei() ) {
				kokyakuDto.setKyaName( kokyakuDto.getKyaNameSei() );
			} else if( null == kokyakuDto.getKyaNameSei() &&  null != kokyakuDto.getKyaNameMei() ) {
				kokyakuDto.setKyaName( kokyakuDto.getKyaNameMei() );
			}
		}
		// メールアドレス登録時の設定
		if( true == isInsMailAddress ) {
			kokyakuDto.setEnqFlg( true );
		}
		// 担当者登録日付
		if( false == GrStr.isBlank( kokyakuDto.getKyaTanName() ) ) {
			kokyakuDto.setKyaTanRegDate( GrDate.getSysDate() );
		}
		// 決裁者登録日付
		if( false == GrStr.isBlank( kokyakuDto.getKyaKetName() ) ) {
			kokyakuDto.setKyaKetRegDate( GrDate.getSysDate() );
		}
		// 代表者登録日付
		if( false == GrStr.isBlank( kokyakuDto.getKyaDaiName() ) ) {
			kokyakuDto.setKyaDaiRegDate( GrDate.getSysDate() );
		}

		kokyakuDto.setRegUser( HmConst.BATCH_SYSTEM_USERID );
		kokyakuDto.setRegDate( GrDate.getSysTimestamp() );
		kokyakuDto.setUpdUser( HmConst.BATCH_SYSTEM_USERID );
		kokyakuDto.setTimestamp( GrDate.getSysTimestamp() );

		// 顧客名またはメールアドレスのいずれかが入力されていなければエラー
		if( false == isInsKyaName && false == isInsMailAddress ) {
			kokyakuDto.setImportError( true );
		}

		// 顧客インポート履歴ＩＤセット
		kokyakuDto.setKirSearchKey( this.kirSearchKey );

		return kokyakuDto;
	}

	/**
	 * 汎用マスタデータの存在チェック
	 * @param hanyouCd
	 * @param itemCd
	 * @return
	 */
	private boolean isRealizeHanyou( String hanyouCd, String itemCd ) {

		HanyouMastDto hanyouMastDto =
			this.hanyouMastDao.selectByPKey( hanyouCd, itemCd );
		if( null != hanyouMastDto ) {
			// 存在する場合
			return true;
		}

		return false;
	}

	/**
	 * 顧客登録の上限数チェック
	 * @return
	 * 		true  : 許可しない
	 * 		false : 許可する
	 */
	private boolean validateAddLimit( final Integer companyCd ) {

		// 顧客登録数の上限判断
		CompanyDto companyDto =
			this.companyDao.selectById( companyCd );

		HanyouMastDto hanyouMastDto =
			this.hanyouMastDao.selectById( HmConst.HCD_KOKYAKU_RECORD_CNT, String.valueOf( companyDto.getCoKokyakuRecordCnt() ) );
		int kokyakuCnt = this.kokyakuDao.selectByCompanyCd( companyCd );
		int limitCnt = Integer.valueOf( hanyouMastDto.getItemName() );
		if( kokyakuCnt >= limitCnt ) {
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

	/**
	 * 汎用ネーム取得
	 * @param hanyouCd
	 * @param itemCd
	 */
	private String hanyouGetItemName( String hanyouCd, final String itemCd ){

		HanyouMastDto dto = this.hanyouMastDao.selectById(hanyouCd, itemCd);

		return null == dto ? null : dto.getItemName();
	}


//	/**
//	 * 処理結果ファイル出力
//	 *
//	 */
//	private void outResultFile
//	( final Integer companyCd, final int allCnt, final int insCnt, final String errorInfo ) {
//
//		FileOutputStream fos = null;
//		OutputStreamWriter osw = null;
//		BufferedWriter bw = null;
//
//		try {
//			// 処理結果ファイルパス
//			String retFilePath = this.getRetFilePath();
//			if( false == GrFile.isExistFile( retFilePath ) ) {
//				GrFile.makeDirectory( retFilePath );
//			}
////			// フォルダごと削除して作り直す
////			GrFile.del( retFilePath );
////			GrFile.makeDirectory( retFilePath );
//			String retFile = retFilePath + File.separator + HmConst.RESULT_TXT_PATH;
//			// 以前の結果ファイルを削除
//			GrFile.del( retFile );
//
//			fos = new FileOutputStream( retFile, true );
//			osw = new OutputStreamWriter( fos, "UTF-8" );
//			bw = new BufferedWriter( osw );
//
//			// 処理結果ファイル出力
//			bw.write( "インポート顧客情報 " + allCnt + "件中" + insCnt + "件登録されました。　\n\n" );
//			if( false == GrStr.isBlank( errorInfo ) ) {
//				bw.write( "以下の顧客情報が登録されませんでした。\n" + errorInfo );
//			}
//
//			// 会社テーブルのインポートファイル名を更新
//			this.updLastImpFileName( companyCd );
//
//		} catch( Exception ex )  {
//			this.exceptionPrint(ex);
//			this.exceptionFlg = true;
//		} finally {
//			try {
//				// 処理状況テキストファイル閉じる
//				bw.close();
//				osw.close();
//				fos.close();
//			} catch( Exception e ) {
//				this.exceptionPrint(e);
//				this.exceptionFlg = true;
//			}
//		}
//
//		clog.info("[initProc]顧客データインポート処理結果ファイル出力完了[会社コード=" + companyCd + "]");
//	}

	/**
	 * タスク初期処理 ※トランザクション
	 *
	 * @return true : 正常 false :
	 *         タスクキャンセル（配信データなしまたは削除フラグ=trueまたは配信ステータス論理エラーのため）
	 * @throws NoSuchPaddingException
	 * @throws NoSuchAlgorithmException
	 */
	private boolean initProc() throws IOException, NoSuchAlgorithmException, NoSuchPaddingException {

		writeResultFile("顧客データインポート処理開始");

		final DynamicTaskDto dtDto =
			this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final Integer companyCd = Integer.valueOf( dtDto.getDtParam1() );	// 会社コード
		final String haUserId =  dtDto.getDtParam2();						// 販促ユーザID
		this.kirSearchKey = dtDto.getDtParam6() + "_" + haUserId;					// 顧客インポート履歴ＩＤ（インポート指示時間 + 販促ユーザID）

		// アプリ利用会社情報の取得
		CompanyDto companyDto =
			this.companyDao.selectById( companyCd );

		// アプリ利用会社情報のチェック
		if( null == companyDto ) {
			clog.warn("[initProc]会社情報なし");
			return true;
		}

        //他社レセコン連携の有無
		this.outsideRezeptCd = companyDto.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        	this.outsideRezeptLinkKey = companyDto.getOutsideRezeptLinkKey();

        	this.kokyaku_data_list = new ArrayList<HashMap<String, Object>>();

			//保険 続柄
			this.relationshipKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_RELATIONSHIP_KBN);
			//保険 負担割合
			this.burdenRatioKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_BURDEN_RATIO_KBN);

			//記号・番号の暗号化キー
			HanyouMastDto hanyouMastDto = this.hanyouMastDao.selectByPKey(HmConst.HCD_OUTSIDE_REZEPT_ENCRYPT_KEY, this.outsideRezeptCd);
			if (hanyouMastDto != null && !GrStr.isBlank(hanyouMastDto.getItemName())) {
				this.grCipher = new GrCipher(hanyouMastDto.getItemName());
			}

        }

		// 顧客データインポートステータスの更新
		if( true == HmConst.IMPORT_STATUS_INPECTED.equals( companyDto.getInportStatus() ) ) {
			// [処理予定] → [処理中]に更新
			this.companyDao.updateImportStatus( companyCd, HmConst.IMPORT_STATUS_IN, HmConst.BATCH_SYSTEM_USERID );
		} else {
			// [処理予定]でなければタスク終了（データ論理エラー）
			clog.error( "[initProc]顧客データステータス不正[" + companyDto.getInportStatus() + "]");
			return true;
		}

		// 顧客データインポート日時の更新
		this.companyDao.updateImportDatetime( companyCd, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID );

		// 顧客データインポートエラー件数を初期化
		this.companyDao.updateImportErrCnt( companyCd, 0, HmConst.BATCH_SYSTEM_USERID );

		clog.info("[initProc]顧客データインポートタスク初期処理完了[会社コード=" + companyCd + "]");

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
			this.companyDao.updateImportStatus( companyCd,	HmConst.IMPORT_STATUS_ERREND, HmConst.BATCH_SYSTEM_USERID );
			writeResultFile("顧客データインポート処理完了（予期しない例外）");
		} else if( true == this.cancelFlg ) {
			// [キャンセル]に更新
			this.companyDao.updateImportStatus( companyCd, HmConst.IMPORT_STATUS_CANCEL, HmConst.BATCH_SYSTEM_USERID );
			writeResultFile("顧客データインポート処理完了（キャンセル）");
		} else if( this.importErrFlg ) {
			this.companyDao.updateImportStatus( companyCd, HmConst.IMPORT_STATUS_ERREND, HmConst.BATCH_SYSTEM_USERID );
			writeResultFile("顧客データインポート処理完了（エラーあり）");
			clog.warn("[executeTask]メールデータインポートタスクを終了します。（エラーあり）---------------------------");
		} else {
			// [処理完了]に更新
			this.companyDao.updateImportStatus( companyCd, HmConst.IMPORT_STATUS_END, HmConst.BATCH_SYSTEM_USERID );
			writeResultFile("顧客データインポート処理完了（正常）");
		}

		clog.info("[initProc]顧客データインポートタスク終了処理完了[会社コード=" + companyCd + "]");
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
			HmConst.KKANRI_FOLDER_NAME +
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
			HmConst.KKANRI_FOLDER_NAME +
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
			HmConst.IMPORT_DATA_TEMP_FOLDER_NAME +
			File.separator +
			fileName;

		return retFilePath;
	}

//	/**
//	 * CSVファイルコピー
//	 *
//	 */
//	private void copyCsvFile() throws IOException {
//
//		final DynamicTaskDto dtDto =
//			this.dtDao.selectById(this.dtaskId);
//		// パラメータ取得
//		final String fileName = dtDto.getDtParam3();	// インポートファイル名
//
//		GrFile.copyFile( this.getCsvTempFilePath(), this.getRetFilePath() + File.separator + fileName );
//	}

	/**
	 * 会社テーブルのインポートファイル名を更新
	 *
	 */
	private void updLastImpFileName( final Integer companyCd ) {

		final DynamicTaskDto dtDto =
			this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final String fileName = dtDto.getDtParam3();	// インポートファイル名

		this.companyDao.updateImpFile( companyCd, fileName, HmConst.BATCH_SYSTEM_USERID );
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
//			this.resultWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream( this.getRetFilePath() ), "UTF-8"));
			this.resultWriter = GrFile.getBufferedWriter( this.getRetFilePath(), "UTF-8", true );
		}

		String now = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy/MM/dd HH:mm:ss");

		this.resultWriter.write("[" + now + "]" + text);
		this.resultWriter.newLine();
		this.resultWriter.flush();
	}

	/* Add start n.shinki 年代マスタの設定 */
	/**
	 * 年代マスタの存在チェック
	 * @param companyCd
	 * @param generationCd
	 * @return
	 */
	private boolean isRealizeGeneration( Integer companyCd, String generationCd ) {

		GenerationDto generationDto =
			this.generationDao.selectById( companyCd, generationCd );
		if( null != generationDto ) {
			// 存在する場合
			return true;
		}

		return false;
	}
	/* Add end n.shinki 年代マスタの設定 */

	/**
	 * 顧客所属店舗マッピングを登録する
	 * @param kokyaku 顧客情報
	 */
	private void registKokyakuOfficeMapping(KokyakuDto kokyaku) {
		// 顧客のインポートが正常終了し限定検索設定が有効の場合、登録した顧客をインポート実施ユーザーの所属店舗に登録する
		if (!kokyaku.isImportError() && this.isLimitedDisplayKokyaku1) {
			for (OfficeDto office : officeList) {
				// 顧客所属店舗マッピングを作成する
				KokyakuOfficeMappingDto mapping = new KokyakuOfficeMappingDto();
				mapping.setCompanyCd(kokyaku.getCompanyCd());
				mapping.setKokyakuCd(kokyaku.getKokyakuCd());
				mapping.setOfficeCd(office.getOfficeCd());
				mapping.setOfNameDisp(office.getOfNameDisp());
				mapping.setRegDate(kokyaku.getRegDate());
				mapping.setRegUser(kokyaku.getRegUser());
				mapping.setTimestamp(kokyaku.getTimestamp());
				mapping.setUpdUser(kokyaku.getUpdUser());
				mapping.setKaiinNo(kokyaku.getKyaKaiinNo());
				this.kokyakuOfficeMappingDao.insert(mapping);
			}
		}
		return;
	}

	/**
	 * 顧客 他社レセコン連携 保険情報
	 * データチェック
	 * @throws ParseException
	 *
	 */
	private KokyakuRezeptDto kokyakuRezeptValidateData( final Integer companyCd, final String importType, final List<String> kokyakuRezeptColumns, KokyakuDto kokyakuDto) throws ParseException {

		KokyakuRezeptDto kokyakuRezeptDto = new KokyakuRezeptDto();


		// カラム数分ループ　※カラムの詳細については\doc\7.DB\顧客インポート項目.xlsxを参照
		int idx = 1;
		//都道府県コード
		String areaCd = null;

		try {
			for( String columnData : kokyakuRezeptColumns ) {

				// 書式チェック(全角+全角・半角スペース)
				boolean isZenkakuAllSpace = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_ZENKAKU_ALL_SPACE );
				// 書式チェック(全角カタカナ+全角半角スペース)
				boolean isZenkakuKatakana = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_ZENKAKU_KATAKANA_ZENKAKKO );
				// 書式チェック(半角数字)
				boolean isHankakuSuji = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_HNKAKU_SUJI );
				// 書式チェック(半角英数字)
				boolean isHankakuEiSuji = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_HNKAKU_EISUJI );
				// 書式チェック(半角英数字+記号)
				boolean isHankakuEiSujiKigou = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU );
				// 書式チェック(URL)
				boolean isUrl = GrStr.isMatchRegularExpression( columnData, HmConst.PATTERN_URL );
				columnData = false == GrStr.isBlank( columnData ) ? columnData : null;


				switch( idx ) {

				//施術開始日
				case 1:
					if(GrStr.isBlank(columnData)) {
						kokyakuRezeptDto.setMedicalDate(GrDate.rdownTimestamp(GrDate.getSysTimestamp(),"HOUR"));
					} else {

						// 書式チェック(日付)
						columnData = columnData.replaceAll("-", "/");
						if( false == GrDate.isParseDate( columnData, "yyyy/MM/dd" ) && null != columnData ) {
							// エラー
							kokyakuRezeptDto.setImportError( true );
							this.valiMessage += "{施術開始日：書式エラー}";
						} else {
							kokyakuRezeptDto.setMedicalDate(GrDate.strToTimestamp(columnData, "yyyy/MM/dd"));
						}
					}
					break;

				//保険者情報の有無
				case 2:
					if(GrStr.isBlank(columnData)) {
						kokyakuRezeptDto.setInsuranceFlg(false);
						kokyakuRezeptDto.setImportError(true);
						this.valiMessage += "{保険者情報の有無：データ不正}";
					} else {
						if ("0".equals(columnData)) {
							kokyakuRezeptDto.setInsuranceFlg(false);
						} else if ("1".equals(columnData)) {
							kokyakuRezeptDto.setInsuranceFlg(true);
						} else {
							kokyakuRezeptDto.setInsuranceFlg(false);
							kokyakuRezeptDto.setImportError(true);
							this.valiMessage += "{保険者情報の有無：データ不正}";
						}
					}
					break;

				//保険証の切替
				case 3:
					if(GrStr.isBlank(columnData)) {
						kokyakuRezeptDto.setInsuranceSwitchFlg(false);
						kokyakuRezeptDto.setImportError(true);
						this.valiMessage += "{保険証の切替：データ不正}";
					} else {
						if ("0".equals(columnData)) {
							kokyakuRezeptDto.setInsuranceSwitchFlg(false);
						} else if ("1".equals(columnData)) {
							kokyakuRezeptDto.setInsuranceSwitchFlg(true);
						} else {
							kokyakuRezeptDto.setInsuranceSwitchFlg(false);
							kokyakuRezeptDto.setImportError(true);
							this.valiMessage += "{保険証の切替：データ不正}";
						}
					}
					break;

				//保険者番号
				case 4:
					if (kokyakuRezeptDto.isInsuranceFlg()) {

						if (!GrStr.isBlank(columnData) && !isHankakuSuji) {
							// エラー
							kokyakuRezeptDto.setImportError( true );
							this.valiMessage += "{保険者番号：書式エラー}";
						} else {
							if (!GrStr.isBlank(columnData)) {
								kokyakuRezeptDto.setInsuranceNumber(columnData);
							}
						}
					}
					break;

				//保険者種別
				case 5:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						kokyakuRezeptDto.setInsuranceType(columnData);
					}
					break;

				//保険者名
				case 6:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						kokyakuRezeptDto.setInsuranceName(columnData);
					}
					break;

				//記号
				case 7:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						kokyakuRezeptDto.setInsSymbol(columnData);
					}
					break;

				//番号
				case 8:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						kokyakuRezeptDto.setInsNumber(columnData);
					}
					break;

				//資格取得日
				case 9:
					if(kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {

						// 書式チェック(日付)
						columnData = columnData.replaceAll("-", "/");
						if( false == GrDate.isParseDate( columnData, "yyyy/MM/dd" ) && null != columnData ) {
							// エラー
							kokyakuRezeptDto.setImportError( true );
							this.valiMessage += "{資格取得日：書式エラー}";
						} else {
							kokyakuRezeptDto.setLicenseDate(GrDate.strToTimestamp(columnData, "yyyy/MM/dd"));
						}
					}
					break;

				//期限
				case 10:
					if(kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {

						// 書式チェック(日付)
						columnData = columnData.replaceAll("-", "/");
						if( false == GrDate.isParseDate( columnData, "yyyy/MM/dd" ) && null != columnData ) {
							// エラー
							kokyakuRezeptDto.setImportError( true );
							this.valiMessage += "{期限：書式エラー}";
						} else {
							kokyakuRezeptDto.setLicenseLimitDate(GrDate.strToTimestamp(columnData, "yyyy/MM/dd"));
						}
					}
					break;

				//事業所名
				case 11:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						kokyakuRezeptDto.setInsOfficeName(columnData);
					}
					break;

				//事業所住所
				case 12:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						kokyakuRezeptDto.setInsOfficeAddress(columnData);
					}
					break;

				//続柄
				case 13:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData) && !GrStr.isBlank(kokyakuRezeptDto.getInsuranceNumber())) {
						//保険者番号で対象の続柄リスト
						List<FormListDto> list = this.hmCommonLogic.getRelationshipKbnList(this.outsideRezeptCd, this.relationshipKbnItems, kokyakuRezeptDto.getInsuranceNumber());
						boolean exists_flg = false;
						for (FormListDto formListDto : list) {
							if (formListDto.getValue().equals(columnData)) {
								exists_flg = true;
								break;
							}
						}
						if (!exists_flg) {
							// エラー
							String buf = "続柄["+columnData+"]";
							for (FormListDto formListDto : this.relationshipKbnItems) {
								if (formListDto.getValue().equals(columnData)) {
									buf = formListDto.getLabel();
									break;
								}
							}
							kokyakuRezeptDto.setImportError( true );
							this.valiMessage += "{続柄：保険者番号["+kokyakuRezeptDto.getInsuranceNumber()+"]で"+buf+"は登録できません。}";

						}
					}
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						kokyakuRezeptDto.setRelationshipKbn(columnData);
					}
					break;

				//負担割合
				case 14:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData) && !GrStr.isBlank(kokyakuRezeptDto.getInsuranceNumber())) {
						//保険者番号で対象の負担割合リスト
						List<FormListDto> list = this.hmCommonLogic.getBurdenRatioKbnList(this.outsideRezeptCd, this.burdenRatioKbnItems, kokyakuRezeptDto.getInsuranceNumber());
						boolean exists_flg = false;
						for (FormListDto formListDto : list) {
							if (formListDto.getValue().equals(columnData)) {
								exists_flg = true;
								break;
							}
						}
						if (!exists_flg) {
							// エラー
							String buf = "負担割合["+columnData+"]";
							for (FormListDto formListDto : this.burdenRatioKbnItems) {
								if (formListDto.getValue().equals(columnData)) {
									buf = formListDto.getLabel();
									break;
								}
							}
							kokyakuRezeptDto.setImportError( true );
							this.valiMessage += "{負担割合：保険者番号["+kokyakuRezeptDto.getInsuranceNumber()+"]で"+buf+"は登録できません。}";
						}
					}
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						kokyakuRezeptDto.setBurdenRatioKbn(columnData);
					}
					break;

				//被保険者・世帯主 名前（姓
				case 15:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						kokyakuRezeptDto.setInsuredNameSei(columnData);
					}
					break;

				//被保険者・世帯主 名前（名
				case 16:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						kokyakuRezeptDto.setInsuredNameMei(columnData);
					}
					break;

				//被保険者・世帯主 フリガナ
				case 17:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						// 書式チェック(全角カタカナ+全角半角スペース)
						if( ( GrStr.isBlank( columnData ) == true ) || false == isZenkakuKatakana && null != columnData ) {
							// エラー
							kokyakuRezeptDto.setImportError( true );
							this.valiMessage += "{被保険者・世帯主 フリガナ：書式エラー}";
						}
						kokyakuRezeptDto.setInsuredNameKana( columnData );
					}
					break;

				//被保険者・世帯主 性別
				case 18:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						// 存在チェック(汎用マスタ)
						if( false == this.isRealizeHanyou( HmConst.HCD_SEX_CD, columnData ) && null != columnData  ) {
							// エラー
							kokyakuRezeptDto.setImportError( true );
							this.valiMessage += "{被保険者・世帯主 性別：データ不正}";
						}
						kokyakuRezeptDto.setInsuredGenderKbn( columnData );
					}
					break;

				//被保険者・世帯主 郵便番号
				case 19:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						// 書式チェック(半角数字+記号)
						if( false == isHankakuEiSujiKigou && null != columnData ) {
							// エラー
							kokyakuRezeptDto.setImportError( true );
							this.valiMessage += "{被保険者・世帯主 郵便番号：書式エラー}";
						}
						kokyakuRezeptDto.setInsuredPostNo( columnData );
					}
					break;

				//被保険者・世帯主 都道府県
				case 20:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						//都道府県コード自動生成
						areaCd = null;
						if( false == GrStr.isBlank(columnData) ){
							areaCd = this.hanyouGetItemCd(HmConst.HCD_AREA_CD, columnData);
							if( GrStr.isBlank(areaCd) ){
								//エラー
								kokyakuRezeptDto.setImportError( true );
								this.valiMessage += "{被保険者・世帯主 都道府県：データ不正}";
							}else{
								//都道府県コードセット
								columnData = areaCd;
							}
						}
						kokyakuRezeptDto.setInsuredAddCd( columnData );
					}
					break;

				//被保険者・世帯主 住所１
				case 21:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						// 書式チェック(全角+全角・半角スペース)
						if( false == isZenkakuAllSpace && null != columnData ) {
							// エラー
							kokyakuRezeptDto.setImportError( true );
							this.valiMessage += "{被保険者・世帯主 住所１：書式エラー}";
						}
						kokyakuRezeptDto.setInsuredAddress1( columnData );
					}
					break;

				//被保険者・世帯主 住所２
				case 22:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						// 書式チェック(全角+全角・半角スペース)
						if( false == isZenkakuAllSpace && null != columnData ) {
							// エラー
							kokyakuRezeptDto.setImportError( true );
							this.valiMessage += "{被保険者・世帯主 住所２：書式エラー}";
						}
						kokyakuRezeptDto.setInsuredAddress2( columnData );
					}
					break;

				//被保険者・世帯主 住所３
				case 23:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						// 書式チェック(全角+全角・半角スペース)
						if( false == isZenkakuAllSpace && null != columnData ) {
							// エラー
							kokyakuRezeptDto.setImportError( true );
							this.valiMessage += "{被保険者・世帯主 住所３：書式エラー}";
						}
						kokyakuRezeptDto.setInsuredAddress3( columnData );
					}
					break;

				//被保険者・世帯主 電話番号
				case 24:
					if (kokyakuRezeptDto.isInsuranceFlg() && !GrStr.isBlank(columnData)) {
						// 書式チェック(半角数字+記号)
						if( false == isHankakuEiSujiKigou && null != columnData ) {
							// エラー
							kokyakuRezeptDto.setImportError( true );
							this.valiMessage += "{被保険者・世帯主 電話番号：書式エラー}";
						}
						kokyakuRezeptDto.setInsuredTel( columnData );
					}
					break;
				//医療助成の有無
				case 25:
					if(GrStr.isBlank(columnData)) {
						kokyakuRezeptDto.setAssistFlg(false);
					} else {
						if ("0".equals(columnData)) {
							kokyakuRezeptDto.setAssistFlg(false);
						} else if ("1".equals(columnData)) {
							kokyakuRezeptDto.setAssistFlg(true);
						} else {
							kokyakuRezeptDto.setAssistFlg(false);
							kokyakuRezeptDto.setImportError(true);
							this.valiMessage += "{医療助成の有無：データ不正}";
						}
					}
					break;

				}

				idx++;
			}
		} catch( NumberFormatException nfe ) {
			this.exceptionPrint(nfe);
			kokyakuRezeptDto.setImportError( true );
		} catch( Exception e ) {
			this.exceptionPrint(e);
			kokyakuRezeptDto.setImportError( true );
			return kokyakuRezeptDto;
		}


		if (kokyakuRezeptDto.isInsuranceFlg()) {
			//他社レセコン連携 入力チェック
			kokyakuRezeptDto = this.validateDataOutsideRezeptLink(kokyakuDto, kokyakuRezeptDto);

			// 就学前のチェック
			List<HashMap<String, String>> checkRelationshipMapList = this.hmCommonLogic.checkKodomo(
					kokyakuRezeptDto.getRelationshipKbn(), kokyakuRezeptDto.getBurdenRatioKbn(), kokyakuRezeptDto.getInsuranceNumber(), kokyakuDto.getKyaBirthday(), kokyakuRezeptDto.getMedicalDate());
			//エラー
			for (HashMap<String, String> chk_map : checkRelationshipMapList) {
				if ("e".equals(chk_map.get("kbn"))) {
					this.valiMessage += "{"+chk_map.get("msg")+"}";
					kokyakuRezeptDto.setImportError( true );
				}
			}
		}

		return kokyakuRezeptDto;
	}

	/**
	 * 他社レセコン連携 入力チェック
	 *
	 * @param page
	 * @throws SRuntimeException
	 * @throws ParseException
	 */
	private KokyakuRezeptDto validateDataOutsideRezeptLink(KokyakuDto kokyakuDto, KokyakuRezeptDto kokyakuRezeptDto){

		String insuranceStr = "保険者情報ありの場合は、";
		String Eapp0048Str = "を入力してください。";

		//患者名は必須
		if (GrStr.isBlank(kokyakuDto.getKyaNameSei()) || GrStr.isBlank(kokyakuDto.getKyaNameMei())) {
			this.valiMessage += "{"+insuranceStr+"患者の名前"+Eapp0048Str+"}";
			kokyakuRezeptDto.setImportError( true );
		}
		//患者の性別は必須
		if (GrStr.isBlank(kokyakuDto.getKyaSex())) {
			this.valiMessage += "{"+insuranceStr+"患者の性別"+Eapp0048Str+"}";
			kokyakuRezeptDto.setImportError( true );
		}

		//生年月日は必須
		if (kokyakuDto.getKyaBirthday() == null) {
			this.valiMessage += "{"+insuranceStr+"患者の生年月日"+Eapp0048Str+"}";
			kokyakuRezeptDto.setImportError( true );
		}

		//住所は必須（郵便番号、番地、アパート・マンションは任意）
		if (GrStr.isBlank(kokyakuDto.getKyaAddress1()) || GrStr.isBlank(kokyakuDto.getKyaAddCd())) {
			this.valiMessage += "{"+insuranceStr+"患者の住所（都道府県、住所１）"+Eapp0048Str+"}";
			kokyakuRezeptDto.setImportError( true );
		}

		//保険者番号は必須
		if (GrStr.isBlank(kokyakuRezeptDto.getInsuranceNumber())) {
			this.valiMessage += "{"+insuranceStr+"保険者番号"+Eapp0048Str+"}";
			kokyakuRezeptDto.setImportError( true );
		}
/*
		//保険者番号の存在確認
		String[] buf = page.hmmaCommonLogic.getInsuranceName(page.outsideRezeptCd, page.insuranceNumber);
		if (buf == null) {
			throw new SRuntimeException("Eapp117w");
		}
*/
		//資格取得日（取得日＞期限日でエラー）
		if (kokyakuRezeptDto.getLicenseDate() != null && kokyakuRezeptDto.getLicenseLimitDate() != null) {
			if (GrDate.checkTime(kokyakuRezeptDto.getLicenseDate(), kokyakuRezeptDto.getLicenseLimitDate())) {
				this.valiMessage += "{資格期限日は資格取得日以降の日付で入力してください。}";
				kokyakuRezeptDto.setImportError( true );
			}
		}

		//続柄は必須
		if (GrStr.isBlank(kokyakuRezeptDto.getRelationshipKbn())) {
			this.valiMessage += "{"+insuranceStr+"続柄"+Eapp0048Str+"}";
			kokyakuRezeptDto.setImportError( true );
		}

		//負担割合は必須
		if (GrStr.isBlank(kokyakuRezeptDto.getBurdenRatioKbn())) {
			this.valiMessage += "{"+insuranceStr+"負担割合"+Eapp0048Str+"}";
			kokyakuRezeptDto.setImportError( true );
		}

		//続柄が本人以外なら被保険者は必須（名前、住所、性別）
		if (!"1".equals(kokyakuRezeptDto.getRelationshipKbn())) {
			//名前は必須
			if (GrStr.isBlank(kokyakuRezeptDto.getInsuredNameSei()) || GrStr.isBlank(kokyakuRezeptDto.getInsuredNameMei())) {
				this.valiMessage += "{被保険者の名前"+Eapp0048Str+"}";
				kokyakuRezeptDto.setImportError( true );
			}
			//フリガナは必須
			if (GrStr.isBlank(kokyakuRezeptDto.getInsuredNameKana())) {
				this.valiMessage += "{被保険者のフリガナ"+Eapp0048Str+"}";
				kokyakuRezeptDto.setImportError( true );
			}
			//性別は必須
			if (GrStr.isBlank(kokyakuRezeptDto.getInsuredGenderKbn())) {
				this.valiMessage += "{被保険者の性別"+Eapp0048Str+"}";
				kokyakuRezeptDto.setImportError( true );
			}
			//住所は必須（郵便番号、番地、アパート・マンションは任意）
			if (GrStr.isBlank(kokyakuRezeptDto.getInsuredAddress1()) || GrStr.isBlank(kokyakuRezeptDto.getInsuredAddCd())) {
				this.valiMessage += "{被保険者の住所（都道府県、住所１）"+Eapp0048Str+"}";
				kokyakuRezeptDto.setImportError( true );
			}
		}

		//保険種別
		String insuranceType = this.hmCommonLogic.getInsuranceType(this.outsideRezeptCd, kokyakuRezeptDto.getInsuranceNumber());

		//後期高齢は番号(8桁)必須
		if ("10".equals(insuranceType) && (GrStr.isBlank(kokyakuRezeptDto.getInsNumber()) || kokyakuRezeptDto.getInsNumber().length() != 8)) {
			this.valiMessage += "{後期高齢は番号(8桁)"+Eapp0048Str+"}";
			kokyakuRezeptDto.setImportError( true );
		}

		//船員かつ続柄が本人以外かつ負担0割ならエラー
		if ("03".equals(insuranceType) && !"1".equals(kokyakuRezeptDto.getRelationshipKbn()) && "11".equals(kokyakuRezeptDto.getBurdenRatioKbn())) {
			this.valiMessage += "{船員0割は続柄が本人以外で登録できません。}";
			kokyakuRezeptDto.setImportError( true );
		}

		return kokyakuRezeptDto;
	}

	/**
	 * 他社レセコン連携の顧客更新
	 *
	 * @param kokyakuDto
	 * @param kokyakuRezeptDto
	 * @param kokyakuInsFlg 顧客新規登録:true
	 * @return
	 * @throws UnsupportedEncodingException
	 * @throws BadPaddingException
	 * @throws IllegalBlockSizeException
	 * @throws InvalidKeyException
	 * @throws NoSuchPaddingException
	 * @throws NoSuchAlgorithmException
	 */
	private KokyakuRezeptDto updateOutsideRezeptLink(KokyakuDto kokyakuDto, KokyakuRezeptDto tmp_kokyakuRezeptDto, boolean kokyakuInsFlg) throws InvalidKeyException, IllegalBlockSizeException, BadPaddingException, UnsupportedEncodingException, NoSuchAlgorithmException, NoSuchPaddingException {

		boolean insFlg = false;

		KokyakuRezeptDto kokyakuRezeptDto = this.kokyakuRezeptDao.selectByKokyakuCd(kokyakuDto.getCompanyCd(), kokyakuDto.getKokyakuCd());
		if (kokyakuRezeptDto == null) {
			insFlg = true;

			kokyakuRezeptDto = new KokyakuRezeptDto();
			kokyakuRezeptDto.setCompanyCd(kokyakuDto.getCompanyCd());
			kokyakuRezeptDto.setKokyakuCd(kokyakuDto.getKokyakuCd());

			//顧客連携キー（PK、レセコンで共通の顧客識別子）
			kokyakuRezeptDto.setRezeptLinkKey(this.outsideRezeptLinkKey+"-"+kokyakuDto.getKokyakuCd());
			//登録ユーザ
			kokyakuRezeptDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
			//登録日付
			kokyakuRezeptDto.setRegDate(GrDate.getSysTimestamp());
		}

		//保険者情報の有無
		kokyakuRezeptDto.setInsuranceFlg(tmp_kokyakuRezeptDto.isInsuranceFlg());
		//保険開始日
		kokyakuRezeptDto.setMedicalDate(tmp_kokyakuRezeptDto.getMedicalDate());
		//更新ユーザ
		kokyakuRezeptDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		//更新日付
		kokyakuRezeptDto.setTimestamp(GrDate.getSysTimestamp());

		//保険情報有
		if (tmp_kokyakuRezeptDto.isInsuranceFlg()) {

			//保険者番号
			kokyakuRezeptDto.setInsuranceNumber(tmp_kokyakuRezeptDto.getInsuranceNumber());

			//記号（暗号化した値で保存される）
			if (!GrStr.isBlank(tmp_kokyakuRezeptDto.getInsSymbol())) {
				if (this.grCipher != null) {
					kokyakuRezeptDto.setInsSymbol(this.grCipher.encryptHexString(tmp_kokyakuRezeptDto.getInsSymbol()));
				} else {
					kokyakuRezeptDto.setInsSymbol(tmp_kokyakuRezeptDto.getInsSymbol());
				}
			} else {
				kokyakuRezeptDto.setInsSymbol(null);
			}
			//番号（暗号化した値で保存される）
			if (!GrStr.isBlank(tmp_kokyakuRezeptDto.getInsNumber())) {
				if (this.grCipher != null) {
					kokyakuRezeptDto.setInsNumber(this.grCipher.encryptHexString(tmp_kokyakuRezeptDto.getInsNumber()));
				} else {
					kokyakuRezeptDto.setInsNumber(tmp_kokyakuRezeptDto.getInsNumber());
				}
			} else {
				kokyakuRezeptDto.setInsNumber(null);
			}
			//保険 資格取得日
			kokyakuRezeptDto.setLicenseDate(tmp_kokyakuRezeptDto.getLicenseDate());
			//保険 期限
			kokyakuRezeptDto.setLicenseLimitDate(tmp_kokyakuRezeptDto.getLicenseLimitDate());
			//保険 事業所名
			kokyakuRezeptDto.setInsOfficeName(tmp_kokyakuRezeptDto.getInsOfficeName());
			//保険 事業所住所
			kokyakuRezeptDto.setInsOfficeAddress(tmp_kokyakuRezeptDto.getInsOfficeAddress());
			//保険 続柄（本人：1、家族：2、退職世帯主別/準世帯主：3）
			kokyakuRezeptDto.setRelationshipKbn(tmp_kokyakuRezeptDto.getRelationshipKbn());
			//保険 負担割合（3割：1、未収10割：2、就学前2割：3、前期高齢1割：4、前期高齢2割：5、前期高齢3割：6、...
			kokyakuRezeptDto.setBurdenRatioKbn(tmp_kokyakuRezeptDto.getBurdenRatioKbn());

			//続柄が本人で被保険者が未入力なら患者の値を入れる
			boolean himselfFlg = "1".equals(tmp_kokyakuRezeptDto.getRelationshipKbn());
			//被保険者・世帯主 名前（姓）
			if (himselfFlg && GrStr.isBlank(tmp_kokyakuRezeptDto.getInsuredNameSei())) {
				kokyakuRezeptDto.setInsuredNameSei(kokyakuDto.getKyaNameSei());
			} else {
				kokyakuRezeptDto.setInsuredNameSei(tmp_kokyakuRezeptDto.getInsuredNameSei());
			}
			//被保険者・世帯主 名前（名）
			if (himselfFlg && GrStr.isBlank(tmp_kokyakuRezeptDto.getInsuredNameMei())) {
				kokyakuRezeptDto.setInsuredNameMei(kokyakuDto.getKyaNameMei());
			} else {
				kokyakuRezeptDto.setInsuredNameMei(tmp_kokyakuRezeptDto.getInsuredNameMei());
			}
			//被保険者・世帯主 フリガナ
			if (himselfFlg && GrStr.isBlank(tmp_kokyakuRezeptDto.getInsuredNameKana())) {
				kokyakuRezeptDto.setInsuredNameKana(kokyakuDto.getKyaFurigana());
			} else {
				kokyakuRezeptDto.setInsuredNameKana(tmp_kokyakuRezeptDto.getInsuredNameKana());
			}
			//被保険者・世帯主 性別（男：1、女：2）
			if (himselfFlg && GrStr.isBlank(tmp_kokyakuRezeptDto.getInsuredGenderKbn())) {
				kokyakuRezeptDto.setInsuredGenderKbn(kokyakuDto.getKyaSex());
			} else {
				kokyakuRezeptDto.setInsuredGenderKbn(tmp_kokyakuRezeptDto.getInsuredGenderKbn());
			}
			//被保険者・世帯主 郵便番号
			if (himselfFlg && GrStr.isBlank(tmp_kokyakuRezeptDto.getInsuredPostNo())) {
				kokyakuRezeptDto.setInsuredPostNo(kokyakuDto.getKyaPostNo1());
			} else {
				kokyakuRezeptDto.setInsuredPostNo(tmp_kokyakuRezeptDto.getInsuredPostNo());
			}
			//被保険者・世帯主 都道府県コード
			if (himselfFlg && GrStr.isBlank(tmp_kokyakuRezeptDto.getInsuredAddCd())) {
				kokyakuRezeptDto.setInsuredAddCd(kokyakuDto.getKyaAddCd());
			} else {
				kokyakuRezeptDto.setInsuredAddCd(tmp_kokyakuRezeptDto.getInsuredAddCd());
			}
			//被保険者・世帯主 住所１
			if (himselfFlg && GrStr.isBlank(tmp_kokyakuRezeptDto.getInsuredAddress1())) {
				kokyakuRezeptDto.setInsuredAddress1(kokyakuDto.getKyaAddress1());
			} else {
				kokyakuRezeptDto.setInsuredAddress1(tmp_kokyakuRezeptDto.getInsuredAddress1());
			}
			//被保険者・世帯主 住所２
			if (himselfFlg && GrStr.isBlank(tmp_kokyakuRezeptDto.getInsuredAddress2())) {
				kokyakuRezeptDto.setInsuredAddress2(kokyakuDto.getKyaAddress2());
			} else {
				kokyakuRezeptDto.setInsuredAddress2(tmp_kokyakuRezeptDto.getInsuredAddress2());
			}
			//被保険者・世帯主 住所３
			if (himselfFlg && GrStr.isBlank(tmp_kokyakuRezeptDto.getInsuredAddress3())) {
				kokyakuRezeptDto.setInsuredAddress3(kokyakuDto.getKyaAddress3());
			} else {
				kokyakuRezeptDto.setInsuredAddress3(tmp_kokyakuRezeptDto.getInsuredAddress3());
			}
			//被保険者・世帯主 電話番号
			if (himselfFlg && GrStr.isBlank(tmp_kokyakuRezeptDto.getInsuredTel())) {
				//携帯番号を優先
				if (!GrStr.isBlank(kokyakuDto.getKyaMTel1())) {
					kokyakuRezeptDto.setInsuredTel(kokyakuDto.getKyaMTel1());
				} else if (!GrStr.isBlank(kokyakuDto.getKyaTel1())) {
					kokyakuRezeptDto.setInsuredTel(kokyakuDto.getKyaTel1());
				}
			} else {
				kokyakuRezeptDto.setInsuredTel(tmp_kokyakuRezeptDto.getInsuredTel());
			}
			//医療助成の有無
			kokyakuRezeptDto.setAssistFlg(tmp_kokyakuRezeptDto.isAssistFlg());
			//保険者名
			kokyakuRezeptDto.setInsuranceName(tmp_kokyakuRezeptDto.getInsuranceName());
			//保険者種別
			kokyakuRezeptDto.setInsuranceType(tmp_kokyakuRezeptDto.getInsuranceType());

			//保険証の切替
			//顧客新規登録なら切替無し
			if (kokyakuInsFlg) {
				kokyakuRezeptDto.setInsuranceSwitchFlg(false);
			} else {
				kokyakuRezeptDto.setInsuranceSwitchFlg(tmp_kokyakuRezeptDto.isInsuranceSwitchFlg());
				if (kokyakuRezeptDto.isInsuranceSwitchFlg()) {
					//前回保険証切替指示日を更新
					kokyakuRezeptDto.setInsuranceSwitchLastTime(GrDate.getSysTimestamp());
				}
			}

		} else {

			kokyakuRezeptDto.setInsuranceNumber(null);
			kokyakuRezeptDto.setInsSymbol(null);
			kokyakuRezeptDto.setInsNumber(null);
			kokyakuRezeptDto.setLicenseDate(null);
			kokyakuRezeptDto.setLicenseLimitDate(null);
			kokyakuRezeptDto.setInsOfficeName(null);
			kokyakuRezeptDto.setInsOfficeAddress(null);
			kokyakuRezeptDto.setRelationshipKbn(null);
			kokyakuRezeptDto.setBurdenRatioKbn(null);
			kokyakuRezeptDto.setInsuredNameSei(null);
			kokyakuRezeptDto.setInsuredNameMei(null);
			kokyakuRezeptDto.setInsuredNameKana(null);
			kokyakuRezeptDto.setInsuredGenderKbn(null);
			kokyakuRezeptDto.setInsuredPostNo(null);
			kokyakuRezeptDto.setInsuredAddCd(null);
			kokyakuRezeptDto.setInsuredAddress1(null);
			kokyakuRezeptDto.setInsuredAddress2(null);
			kokyakuRezeptDto.setInsuredAddress3(null);
			kokyakuRezeptDto.setInsuredTel(null);
			kokyakuRezeptDto.setAssistFlg(false);
			kokyakuRezeptDto.setInsuranceName(null);
			kokyakuRezeptDto.setInsuranceType(null);
			kokyakuRezeptDto.setAssistType(null);
			kokyakuRezeptDto.setAssistBurdenRatio(null);
			kokyakuRezeptDto.setAssistPublicNumber(null);
			kokyakuRezeptDto.setAssistRecipientNumber(null);
			kokyakuRezeptDto.setAssistLicenseDate(null);
			kokyakuRezeptDto.setAssistLimitDate(null);

		}

		String opeKbn = "U";
		if (insFlg) {
			this.kokyakuRezeptDao.insert(kokyakuRezeptDto);
			opeKbn = "I";
		} else {
			this.kokyakuRezeptDao.updateNoExclusion(kokyakuRezeptDto);
		}
		kokyakuRezeptDto.setCsvOpeKbn(opeKbn);

		return kokyakuRezeptDto;
	}
}