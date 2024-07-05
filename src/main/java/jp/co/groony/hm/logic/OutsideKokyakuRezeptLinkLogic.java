package jp.co.groony.hm.logic;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.zip.ZipException;

import javax.persistence.RollbackException;
import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.NotSupportedException;
import javax.transaction.SystemException;

import org.apache.log4j.Logger;

import au.com.bytecode.opencsv.CSVReader;
import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuOfficeMappingDao;
import jp.co.groony.hm.dao.KokyakuRezeptDao;
import jp.co.groony.hm.dao.OcrKokyakuEditTermDao;
import jp.co.groony.hm.dao.OcrTmpCdToKokyakuCdDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.RezeptImportKokyakuCsvDao;
import jp.co.groony.hm.dao.RezeptLinkCsvErrDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuOfficeMappingDto;
import jp.co.groony.hm.dto.KokyakuRezeptDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.RezeptImportKokyakuCsvDto;
import jp.co.groony.hm.dto.RezeptLinkCsvErrDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrPasswordZip;
import jp.co.groony.util.GrStr;
import jp.co.groony.util.GrZip4j;


/**
 * 他社レセコン csv顧客連携ロジック
 */
public class OutsideKokyakuRezeptLinkLogic {

	private static Logger logger = Logger.getLogger(OutsideKokyakuRezeptLinkLogic.class);

	private static String ENC = "UTF-8";

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/

	/**
	 * タスクパラメータの会社コードを設定
	 */
	private Integer companyCd;

	/**
	 * タスクパラメータの店舗コードを設定
	 */
	private Integer officeCd;

	/**
	 * 他社連携レセコン 会社識別子
	 */
	private String outsideRezeptLinkKey;

	/**
	 * 他社レセコン連携 会社、店舗の識別子（csv格納フォルダ名）
	 */
	private String outsideRezeptCsvDir;

	/**
	 * 他社レセコン連携 csvZIPパスワード
	 */
	private String outsideRezeptCsvPass;

	/**
	 * 作業フォルダ
	 */
	private String OUTSIDE_REZEPT_DATA_ROOTDIR = null;

	/**
	 * ダミーのタスクID
	 */
	private Integer dtaskId = null;

	/**
	 * 携帯メールドメイン
	 * メールアドレス区分の取得用
	 */
	private List<HanyouMastDto> mailDomainList;

	/**
	 * csvLine2db()で処理した顧客連携キー
	 * hmms09006の戻り用に保持
	 */
	private String rezeptLinkKey_csvLine2db;

	/**
	 * テーブル[rezept_link_csv_err]の[file_kbn]
	 */
	private Integer fileKbn;

/*----------------------------------------------*/
/* メンバ変数（Logic）							*/
/*----------------------------------------------*/

	/**
	 * 顧客共通ロジック
	 */
	public KokyakuLogic kokyakuLogic;

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

	/**
	 * 会社 Dao
	 */
	public CompanyDao companyDao;

	/**
	 * オフィス Dao
	 */
	public OfficeDao officeDao;

	/**
	 * OCR顧客編集中テーブルDao
	 */
	public OcrKokyakuEditTermDao ocrKokyakuEditTermDao;


 	/**
 	 * OCR仮顧客紐付けコードテーブルDao
 	 */
 	public OcrTmpCdToKokyakuCdDao ocrTmpCdToKokyakuCdDao;

	/**
	 * 顧客DAO(S2コンポーネント)
	 */
	public KokyakuDao kokyakuDao;
	/**
	 * 顧客所属店舗マッピング DAO
	 */
	public KokyakuOfficeMappingDao kokyakuOfficeMappingDao;
	/**
	 * 顧客 他社レセコン連携DAO(S2コンポーネント)
	 */
	public KokyakuRezeptDao kokyakuRezeptDao;

	/**
	 * 他社レセコン連携 顧客 CSVファイル取り込みDAO(S2コンポーネント)
	 */
	public RezeptImportKokyakuCsvDao rezeptImportKokyakuCsvDao;

	/**
	 * 他社レセコン連携 CSV連携エラーDAO(S2コンポーネント)
	 */
	public RezeptLinkCsvErrDao rezeptLinkCsvErrDao;

	/**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;


/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * csv顧客連携 レセコン→PKへの取込
	 *
	 * @param zipFileName
	 * @param fileKbn テーブル[rezept_link_csv_err]の[file_kbn]
	 * @return
	 * @throws IOException
	 */
	public boolean regKokyakuByZIP(String zipFileName, Integer fileKbn) throws IOException {

		this.fileKbn = fileKbn;

		//エラーファイル名
		String errFileName = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyyMMddHHmmssSSS") + "-" + GrStr.makeRandomString(4) + ".csv";

		//データファイル拡張子無し
		String dataFileName = GrFile.getNoExtencionFileName(zipFileName);

		String zipPath = this.OUTSIDE_REZEPT_DATA_ROOTDIR + File.separator + this.outsideRezeptCsvDir + File.separator + "rezept"+ File.separator + "customers" + File.separator + zipFileName;
		String unzipPath = this.OUTSIDE_REZEPT_DATA_ROOTDIR + File.separator + this.outsideRezeptCsvDir + File.separator + "pk"+ File.separator + "tmp" + File.separator + dataFileName;
		String csvPath = unzipPath + File.separator + dataFileName + ".csv";

		//####### zip解凍
		try {
			//パスワード付きunzip
			GrZip4j.unzip(zipPath, unzipPath, this.outsideRezeptCsvPass);

		} catch (Exception e) {
			//解凍エラー
			List<RezeptLinkCsvErrDto> allErrDtoList = new ArrayList<RezeptLinkCsvErrDto>();

			//rezept_import_kokyaku_csv更新
			this.updRezeptImportKokyakuCsv(zipFileName, null, null, null, errFileName, null, 3, null, null, null);

			//エラーDTO
			String msg = "連携データzipファイルのunzipエラー（" + zipFileName + "）";
			logger.error("[regKokyakuByZIP]他社レセコン連携 レセコン顧客取り込み " + msg + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, zipFileName, 1, msg, null, null, "パスワード付きunzip");
			allErrDtoList.add((RezeptLinkCsvErrDto)ol.get(1));

			//rezept_link_csv_err登録
			this.insRezeptLinkCsvErr((RezeptLinkCsvErrDto)ol.get(1));

			try {

				//zipファイル削除
				GrFile.del(zipPath);

			} catch (Exception ee) {

				//エラーDTO
				String msg2 = "連携データzipファイルのunzipエラー zipファイル削除エラー（" + zipFileName + "）";
				logger.error("[regKokyakuByZIP]他社レセコン連携 レセコン顧客取り込み " + msg2 + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
				List<Object> ol2 = this.createRezeptLinkCsvErrDto(errFileName, zipFileName, 2, msg2, null, null, "zipファイル削除");
				allErrDtoList.add((RezeptLinkCsvErrDto)ol2.get(1));

				//rezept_link_csv_err登録
				this.insRezeptLinkCsvErr((RezeptLinkCsvErrDto)ol2.get(1));

			}

			//エラーファイル出力
			this.createErrCSVFile(errFileName, allErrDtoList);
			allErrDtoList.clear();
			allErrDtoList = null;

			return false;
		}

		//####### zipファイル削除
		try {
			//zipファイル削除
			GrFile.del(zipPath);
		} catch (Exception ee) {

			//削除エラー
			List<RezeptLinkCsvErrDto> allErrDtoList = new ArrayList<RezeptLinkCsvErrDto>();

			//rezept_import_kokyaku_csv更新
			this.updRezeptImportKokyakuCsv(zipFileName, null, null, null, errFileName, null, 3, null, null, null);

			//エラーDTO
			String msg = "連携データzipファイル削除エラー（" + zipFileName + "）";
			logger.error("[regKokyakuByZIP]他社レセコン連携 レセコン顧客取り込み " + msg + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, zipFileName, 1, msg, null, null, "zipファイル削除");
			allErrDtoList.add((RezeptLinkCsvErrDto)ol.get(1));

			//rezept_link_csv_err登録
			this.insRezeptLinkCsvErr((RezeptLinkCsvErrDto)ol.get(1));
			//エラーファイル出力
			this.createErrCSVFile(errFileName, allErrDtoList);
			allErrDtoList.clear();
			allErrDtoList = null;

			return false;
		}


		//###### csvデータの取り出し
		CSVReader csvReader = null;
		FileInputStream is = null;
		InputStreamReader in = null;
		List<String[]> csvLines = null;
		try {

			//csv読み込み
			is = new FileInputStream(csvPath);
			in = new InputStreamReader(is, ENC);

			csvReader = new CSVReader( in );
			csvLines = csvReader.readAll();

		} catch (Exception e) {
			//ファイルオープンエラー
			List<RezeptLinkCsvErrDto> allErrDtoList = new ArrayList<RezeptLinkCsvErrDto>();

			//rezept_import_kokyaku_csv更新
			this.updRezeptImportKokyakuCsv(zipFileName, null, null, null, errFileName, null, 3, null, null, null);

			//エラーDTO
			String msg = "連携データcsvファイルのオープンエラー（" + zipFileName + "）";
			logger.error("[regKokyakuByZIP]他社レセコン連携 レセコン顧客取り込み " + msg + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, zipFileName, 1, msg, null, null, "csv読み込み");
			allErrDtoList.add((RezeptLinkCsvErrDto)ol.get(1));

			//rezept_link_csv_err登録
			this.insRezeptLinkCsvErr((RezeptLinkCsvErrDto)ol.get(1));

			try {

				//csvファイル削除
				GrFile.del(unzipPath);

			} catch (Exception ee) {

				//エラーDTO
				String msg2 = "連携データcsvファイルのオープンエラー削除エラー（" + zipFileName + "）";
				logger.error("[regKokyakuByZIP]他社レセコン連携 レセコン顧客取り込み " + msg2 + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
				List<Object> ol2 = this.createRezeptLinkCsvErrDto(errFileName, zipFileName, 2, msg2, null, null, "csvファイル削除");
				allErrDtoList.add((RezeptLinkCsvErrDto)ol2.get(1));

				//rezept_link_csv_err登録
				this.insRezeptLinkCsvErr((RezeptLinkCsvErrDto)ol2.get(1));
			}

			//エラーファイル出力
			this.createErrCSVFile(errFileName, allErrDtoList);
			allErrDtoList.clear();
			allErrDtoList = null;

			return false;

        } finally {
        	csvReader.close();
            in.close();
            is.close();

			try {
				//csvファイル削除
				GrFile.del(unzipPath);

			} catch (Exception ee) {
				logger.error("[executeTask]他社レセコン連携 レセコン顧客取り込み 処理完了済み 連携データcsvファイルの削除エラー（" + zipFileName + "）" + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			}
        }


		// インポートCSVファイルの行数を取得
		int allcnt = csvLines == null ? 0 : csvLines.size();

		//rezept_import_kokyaku_csv更新
		this.updRezeptImportKokyakuCsv(zipFileName, null, allcnt, null, null, null, 1, null, GrDate.getSysTimestamp(), null);


		//##### 1行ごとの処理
		int idx = 0;
		List<Object> ol = null;
		//新規登録顧客連携データ（顧客連携キー含む）リスト
		KokyakuRezeptDto ins_kokyakuRezeptDto = null;
		List<KokyakuRezeptDto> ins_kokyakuRezeptDtoList = new ArrayList<KokyakuRezeptDto>();
		//エラーリスト
		List<RezeptLinkCsvErrDto> errDtoList = null;
		List<RezeptLinkCsvErrDto> allErrDtoList = new ArrayList<RezeptLinkCsvErrDto>();
		//処理済み件数
		int commit_cnt = 0;
		for( String[] line : csvLines ) {

			idx++;
			ins_kokyakuRezeptDto = null;
			errDtoList = null;

			//項目数の不足
			if (line == null || line.length < 5) {

				logger.error("[regKokyakuByZIP]他社レセコン連携 レセコン顧客取り込み " + idx + "行目（" + zipFileName + "）" +"項目数の不足" + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
				continue;
			}

			//チェックしてDB登録（保険者、負担割合など細かいチェックはレセコンでやってるので、ここではチェックしない）
			try {
				ol = this.csvLine2db(line, errFileName, idx);
				ins_kokyakuRezeptDto = (KokyakuRezeptDto)ol.get(0);
				errDtoList = (List<RezeptLinkCsvErrDto>)ol.get(1);

				try{
					Thread.sleep(200);
                }catch(InterruptedException e){}

			} catch (Exception e) {

				String msg = e.getMessage() + " " + idx + "行目（" + zipFileName + "）";
				logger.error("[regKokyakuByZIP]他社レセコン連携 レセコン顧客取り込み " + msg + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
				//連携ID
				String linkId = GrStr.trim(line[0]);
				//レセコン患者識別コード
				String outsideRezeptKokyakuCd = GrStr.trim(line[4]);

				List<Object> ol2 = this.createRezeptLinkCsvErrDto(errFileName, linkId, 1, msg, null, outsideRezeptKokyakuCd, "DB登録");
				allErrDtoList.add((RezeptLinkCsvErrDto)ol2.get(1));

				//Exceptionの場合も処理済としてカウントする
				commit_cnt++;
				//10件ごとに件数更新
				if ((idx%10) == 0) {
					//rezept_import_kokyaku_csv更新
					this.updRezeptImportKokyakuCsv(zipFileName, commit_cnt, allcnt, allErrDtoList.size(), null, null, null, null, null, null);
				}

				continue;
			}

			//新規登録エラー無し
			if (ins_kokyakuRezeptDto != null && (errDtoList == null || errDtoList.size() == 0)) {

				//顧客連携キー保持
				ins_kokyakuRezeptDtoList.add(ins_kokyakuRezeptDto);

			//更新エラー無し
			} else if (ins_kokyakuRezeptDto == null && (errDtoList == null || errDtoList.size() == 0)) {
				//処理無し

			//エラー有
			} else if (errDtoList != null && errDtoList.size() > 0) {

				//エラーリスト保持
				allErrDtoList.addAll(errDtoList);

			} else {
				logger.error("[executeTask]他社レセコン連携 レセコン顧客取り込み 通常ありえない ロジックの不具合" + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			}

			commit_cnt++;
			//10件ごとに件数更新
			if ((idx%10) == 0) {
				//rezept_import_kokyaku_csv更新
				this.updRezeptImportKokyakuCsv(zipFileName, commit_cnt, allcnt, allErrDtoList.size(), null, null, null, null, null, null);
			}
		}


		//エラーファイル出力
		if (allErrDtoList.size() > 0) {

			//rezept_link_csv_err登録
			this.insBatchRezeptLinkCsvErr(allErrDtoList);

			//ファイル出力
			this.createErrCSVFile(errFileName, allErrDtoList);
		} else {
			//エラー無し
			errFileName = null;
		}

		//顧客連携キーファイル出力
		String rezeptLinkKeyFileName = null;
		//fileKbn が「1」（レセコン→PK 未連携顧客連携の場合）のみ連携キーcsvファイル作成
		//（fileKbn が「4」（レセコン→PK 顧客連携の場合）はhttpレスポンスで顧客連携キーを返すので不要）
		if (ins_kokyakuRezeptDtoList.size() > 0 && 1 == fileKbn) {
			rezeptLinkKeyFileName = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyyMMddHHmmssSSS") + "-" + GrStr.makeRandomString(4);
			this.createRezeptLinkKeyCSVFile(rezeptLinkKeyFileName, ins_kokyakuRezeptDtoList);
		}

		//rezept_import_kokyaku_csv更新
		this.updRezeptImportKokyakuCsv(zipFileName, commit_cnt, allcnt, allErrDtoList.size(), errFileName, rezeptLinkKeyFileName, 2, null, null, GrDate.getSysTimestamp());


		ol = null;
		ins_kokyakuRezeptDtoList.clear();
		ins_kokyakuRezeptDtoList = null;
		errDtoList = null;
		allErrDtoList.clear();
		allErrDtoList = null;

		return true;

	}

	/**
	 * 管理レコードの更新
	 * 進捗管理するため、CSVファイルごとにDB登録
	 * ※NULLの値は更新しない
	 *
	 * @param fileName CSVファイル名
	 * @param finishedCount データ処理済み件数
	 * @param recordCount データ件数
	 * @param errorCount エラー件数
	 * @param errorFileName エラーファイル名
	 * @param linkKeyFileName 顧客連携キーCSVファイル名
	 * @param status 0：処理待ち、1：処理中、2:処理済み（データエラー有も含む）、3:ファイルオープンエラー終了
	 * @param dtaskId ダイナミックタスクのID
	 * @param startTimestamp 処理開始日時
	 * @param endTimestamp 処理終了日時
	 */
	public void updRezeptImportKokyakuCsv(String fileName,
			Integer finishedCount, Integer recordCount, Integer errorCount,
			String errorFileName, String linkKeyFileName, Integer status, Integer dtaskId, Timestamp startTimestamp, Timestamp endTimestamp) {

		this.rezeptImportKokyakuCsvDao.updateByKey(this.companyCd, this.officeCd, fileName,
			finishedCount, recordCount, errorCount, errorFileName, linkKeyFileName, status, dtaskId, startTimestamp, endTimestamp, HmConst.BATCH_SYSTEM_USERID);
	}

	/**
	 * rezept_link_csv_err登録
	 *
	 * @param rezeptLinkCsvErrDto
	 */
	public void insRezeptLinkCsvErr(RezeptLinkCsvErrDto rezeptLinkCsvErrDto) {
		this.rezeptLinkCsvErrDao.insert(rezeptLinkCsvErrDto);
	}

	/**
	 * rezept_link_csv_err登録
	 *
	 * @param rezeptLinkCsvErrDtoList
	 */
	public void insBatchRezeptLinkCsvErr(List<RezeptLinkCsvErrDto> rezeptLinkCsvErrDtoList) {
		this.rezeptLinkCsvErrDao.insertBatch(rezeptLinkCsvErrDtoList);
	}

	/**
	 * csv1行ごとの処理
	 * 入力チェック
	 * DB登録
	 *
	 * @param line データ1行
	 * @param errFileName エラーcsvファイル名
	 * @param rowNum データファイルの行番号
	 *
	 * @return 顧客連携データ（顧客連携キー含む）、エラーリスト
	 * @throws ParseException
	 * @throws SystemException
	 * @throws NotSupportedException
	 * @throws RollbackException
	 * @throws HeuristicRollbackException
	 * @throws HeuristicMixedException
	 * @throws SecurityException
	 * @throws IllegalStateException
	 */
	public List<Object> csvLine2db(String[] line, String errFileName, int rowNum) throws ParseException, NotSupportedException, SystemException, IllegalStateException, SecurityException, HeuristicMixedException, HeuristicRollbackException, RollbackException {

		this.rezeptLinkKey_csvLine2db = "";

		List<RezeptLinkCsvErrDto> errList = new ArrayList<RezeptLinkCsvErrDto>();
		int branchNumber = 1;

		//連携ID
		String linkId = GrStr.trim(line[0]);
		//先頭に何か文字が入ることがあるので除く
		if (!GrStr.isBlank(linkId)) {
			int idx = linkId.indexOf("20");
			if (idx > 0 && linkId.length() > idx) {
				linkId = linkId.substring(linkId.indexOf("20"));
			}
		}

		//----患者
		//操作区分
		String opeKbn = GrStr.trim(line[1]);
		//顧客連携キー
		String rezeptLinkKey = GrStr.trim(line[2]);
		//PK顧客識別コード
		String kokyakuCd = GrStr.trim(line[3]);
		//レセコン患者識別コード
		String outsideRezeptKokyakuCd = GrStr.trim(line[4]);

		//エラー備考
		String errMemo = kokyakuCd;

		//kokyaku項目
		//名前（姓）
		String kyaNameSei = GrStr.trim(line[5]);
		errMemo = errMemo + ":" + kyaNameSei;
		if (GrStr.getByteLength(kyaNameSei, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "名前（姓）が最大文字数を超えてます（全角50文字以内）", rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//名前（名）
		String kyaNameMei = GrStr.trim(line[6]);
		errMemo = errMemo + ":" + kyaNameMei;
		if (GrStr.getByteLength(kyaNameMei, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "名前（名）が最大文字数を超えてます（全角50文字以内）", rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//フリガナ
		String kyaFurigana = GrStr.trim(line[7]);
		if (kyaFurigana != null) {
			kyaFurigana = GrStr.hankakuKatakanaToZenkakuKatakana(kyaFurigana);
			kyaFurigana = kyaFurigana.replace(" ", "　");
		}
		errMemo = errMemo + ":" + kyaFurigana;
		if (GrStr.getByteLength(kyaFurigana, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "フリガナが最大文字数を超えてます（全角50文字以内）", rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//性別
		String kyaSex = GrStr.trim(line[8]);
		//生年月日
		String kyaBirthday = GrStr.trim(line[9]);
		//郵便番号
		String kyaPostNo1 = GrStr.trim(line[10]);
		//都道府県コード
		String kyaAddCd = GrStr.trim(line[11]);
		//住所１
		String kyaAddress1 = GrStr.trim(line[12]);
		if (GrStr.getByteLength(kyaAddress1, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "住所１が最大文字数を超えてます（全角50文字以内）", rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//住所２
		String kyaAddress2 = GrStr.trim(line[13]);
		if (GrStr.getByteLength(kyaAddress2, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "住所２が最大文字数を超えてます（全角50文字以内）", rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//住所３
		String kyaAddress3 = GrStr.trim(line[14]);
		if (GrStr.getByteLength(kyaAddress3, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "住所３が最大文字数を超えてます（全角50文字以内）", rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//電話番号1
		String kyaMTel1 = GrStr.trim(line[15]);
		//電話番号2
		String kyaTel1 = GrStr.trim(line[16]);
		//Mailアドレス
		String kyaMailAddress = GrStr.trim(line[17]);
		//アドレス区分
		String makKbn = HmConst.MAK_KBN_PC;
		if (!GrStr.isBlank(kyaMailAddress) && this.mailDomainList != null) {
			//メールドメイン取得
			String itemCd = kyaMailAddress.substring(kyaMailAddress.indexOf("@"));
			for (HanyouMastDto hanyouMastDto : this.mailDomainList) {
				if (hanyouMastDto.getItemCd().equals(itemCd)) {
					makKbn = HmConst.MAK_KBN_MB;
					break;
				}
			}
		}

		//DM設定
		String kyaDmFlg = GrStr.trim(line[18]);


		//kokyaku_rezept項目
		//保険者情報の有無
		String insuranceFlg = GrStr.trim(line[19]);

		//--- 保険情報
		//保険開始日
		String medicalDate = GrStr.trim(line[20]);
		//保険者番号
		String insuranceNumber = GrStr.trim(line[21]);
		//記号
		String insSymbol = GrStr.trim(line[22]);
		if (insSymbol != null) {
			insSymbol = insSymbol.trim();
		}
		//番号
		String insNumber = GrStr.trim(line[23]);
		if (insNumber != null) {
			insNumber = insNumber.trim();
		}
		//資格取得日
		String licenseDate = GrStr.trim(line[24]);
		//期限
		String licenseLimitDate = GrStr.trim(line[25]);
		//事業所名
		String insOfficeName = GrStr.trim(line[26]);
		if (GrStr.getByteLength(insOfficeName, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "事業所名が最大文字数を超えてます（全角50文字以内）", rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//事業所住所
		String insOfficeAddress = GrStr.trim(line[27]);
		if (GrStr.getByteLength(insOfficeAddress, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "事業所住所が最大文字数を超えてます（全角50文字以内）", rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//続柄
		String relationshipKbn = GrStr.trim(line[28]);
		//負担割合
		String burdenRatioKbn = GrStr.trim(line[29]);
		//--- 被保険者・世帯主
		//名前（姓）
		String insuredNameSei = GrStr.trim(line[30]);
		if (GrStr.getByteLength(insuredNameSei, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "被保険者・世帯主 名前（姓）が最大文字数を超えてます（全角50文字以内）", rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//名前（名）
		String insuredNameMei = GrStr.trim(line[31]);
		if (GrStr.getByteLength(insuredNameMei, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "被保険者・世帯主 名前（名）が最大文字数を超えてます（全角50文字以内）", rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//フリガナ
		String insuredNameKana = GrStr.trim(line[32]);
		if (insuredNameKana != null) {
			insuredNameKana = GrStr.hankakuKatakanaToZenkakuKatakana(insuredNameKana);
			insuredNameKana = insuredNameKana.replace(" ", "　");
		}
		if (GrStr.getByteLength(insuredNameKana, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "被保険者・世帯主 フリガナが最大文字数を超えてます（全角50文字以内）", rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//性別
		String insuredGenderKbn = GrStr.trim(line[33]);
		//郵便番号
		String insuredPostNo = GrStr.trim(line[34]);
		//都道府県コード
		String insuredAddCd = GrStr.trim(line[35]);
		//住所１
		String insuredAddress1 = GrStr.trim(line[36]);
		if (GrStr.getByteLength(insuredAddress1, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "被保険者・世帯主 住所１が最大文字数を超えてます（全角50文字以内）", rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//住所２
		String insuredAddress2 = GrStr.trim(line[37]);
		if (GrStr.getByteLength(insuredAddress2, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "被保険者・世帯主 住所２が最大文字数を超えてます（全角50文字以内）", rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//住所３
		String insuredAddress3 = GrStr.trim(line[38]);
		if (GrStr.getByteLength(insuredAddress3, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "被保険者・世帯主 住所３が最大文字数を超えてます（全角50文字以内）", rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//電話番号
		String insuredTel = GrStr.trim(line[39]);

		//---
		//医療助成の有無
		String assistFlg = GrStr.trim(line[40]);

		//--- 医療助成
		//助成種別
		String assistType = GrStr.trim(line[41]);
		//患者負担
		String assistBurdenRatio = GrStr.trim(line[42]);
		//公費番号
		String assistPublicNumber = GrStr.trim(line[43]);
		//受給者番号
		String assistRecipientNumber = GrStr.trim(line[44]);
		//開始日
		String assistLicenseDate = GrStr.trim(line[45]);
		//期限
		String assistLimitDate = GrStr.trim(line[46]);

		//--
		//保険者種別
		String insuranceType = GrStr.trim(line[47]);
		//保険者名
		String insuranceName = GrStr.trim(line[48]);


		//エラーがあれば終了
		if (errList.size() > 0) {

			List<Object> ol = new ArrayList<Object>();
			ol.add(null);
			ol.add(errList);
			return ol;
		}



		//##### 顧客DTO
		KokyakuDto kokyakuDto = new KokyakuDto();
		//会社コード
		kokyakuDto.setCompanyCd(this.companyCd);
		//名前（姓）
		kokyakuDto.setKyaNameSei(kyaNameSei);
		//名前（名）
		kokyakuDto.setKyaNameMei(kyaNameMei);
		//顧客名
		kokyakuDto.setKyaName(this.getName(kyaNameSei, kyaNameMei));
		//フリガナ
		kokyakuDto.setKyaFurigana(kyaFurigana);
		//性別
		kokyakuDto.setKyaSex(kyaSex);
		//生年月日
		if (!GrStr.isBlank(kyaBirthday)) {
			kokyakuDto.setKyaBirthday(GrDate.strToDate2(kyaBirthday));
		}
		//郵便番号
		kokyakuDto.setKyaPostNo1(kyaPostNo1);
		//都道府県コード
		kokyakuDto.setKyaAddCd(kyaAddCd);
		//住所１
		kokyakuDto.setKyaAddress1(kyaAddress1);
		//住所２
		kokyakuDto.setKyaAddress2(kyaAddress2);
		//住所３
		kokyakuDto.setKyaAddress3(kyaAddress3);
		//電話番号1
		kokyakuDto.setKyaMTel1(kyaMTel1);
		//電話番号2
		kokyakuDto.setKyaTel1(kyaTel1);
		//Mailアドレス
		kokyakuDto.setKyaMailAddress(kyaMailAddress);
		//アドレス区分
		if (!GrStr.isBlank(kyaMailAddress)) {
			kokyakuDto.setMakKbn(makKbn);
		}
		//DM設定
		if ("1".equals(kyaDmFlg)) {
			kokyakuDto.setKyaDmFlg(true);
		} else {
			kokyakuDto.setKyaDmFlg(false);
		}


		//####### 所属店舗
		KokyakuOfficeMappingDto kokyakuOfficeMappingDto = new KokyakuOfficeMappingDto();
		// 会社コード
		kokyakuOfficeMappingDto.setCompanyCd(this.companyCd);
		// 店舗コード
		kokyakuOfficeMappingDto.setOfficeCd(this.officeCd);


		//###### 顧客 他社レセコン連携DTO
		KokyakuRezeptDto kokyakuRezeptDto = new KokyakuRezeptDto();
		//会社コード
		kokyakuRezeptDto.setCompanyCd(this.companyCd);
		//顧客連携キー
		kokyakuRezeptDto.setRezeptLinkKey(rezeptLinkKey);
		//PK顧客識別コード
		//kokyakuRezeptDto.setKokyakuCd(kokyakuCd);
		//レセコン患者識別コード
		kokyakuRezeptDto.setOutsideRezeptKokyakuCd(outsideRezeptKokyakuCd);
		//保険者情報の有無
		if ("1".equals(insuranceFlg)) {
			kokyakuRezeptDto.setInsuranceFlg(true);
		} else {
			kokyakuRezeptDto.setInsuranceFlg(false);
		}
		//保険開始日
		if (!GrStr.isBlank(medicalDate)) {
			kokyakuRezeptDto.setMedicalDate(GrDate.strToTimestamp(medicalDate, "yyyy/MM/dd"));
		}
		//保険者番号
		kokyakuRezeptDto.setInsuranceNumber(insuranceNumber);
		//記号
		kokyakuRezeptDto.setInsSymbol(insSymbol);
		//番号
		kokyakuRezeptDto.setInsNumber(insNumber);
		//資格取得日
		if (!GrStr.isBlank(licenseDate)) {
			kokyakuRezeptDto.setLicenseDate(GrDate.strToTimestamp(licenseDate, "yyyy/MM/dd"));
		}
		//期限
		if (!GrStr.isBlank(licenseLimitDate)) {
			kokyakuRezeptDto.setLicenseLimitDate(GrDate.strToTimestamp(licenseLimitDate, "yyyy/MM/dd"));
		}
		//事業所名
		kokyakuRezeptDto.setInsOfficeName(insOfficeName);
		//事業所住所
		kokyakuRezeptDto.setInsOfficeAddress(insOfficeAddress);
		//続柄
		kokyakuRezeptDto.setRelationshipKbn(relationshipKbn);
		//負担割合
		kokyakuRezeptDto.setBurdenRatioKbn(burdenRatioKbn);
		//--- 被保険者・世帯主
		//名前（姓）
		kokyakuRezeptDto.setInsuredNameSei(insuredNameSei);
		//名前（名）
		kokyakuRezeptDto.setInsuredNameMei(insuredNameMei);
		//フリガナ
		kokyakuRezeptDto.setInsuredNameKana(insuredNameKana);
		//性別
		kokyakuRezeptDto.setInsuredGenderKbn(insuredGenderKbn);
		//郵便番号
		kokyakuRezeptDto.setInsuredPostNo(insuredPostNo);
		//都道府県コード
		kokyakuRezeptDto.setInsuredAddCd(insuredAddCd);
		//住所１
		kokyakuRezeptDto.setInsuredAddress1(insuredAddress1);
		//住所２
		kokyakuRezeptDto.setInsuredAddress2(insuredAddress2);
		//住所３
		kokyakuRezeptDto.setInsuredAddress3(insuredAddress3);
		//電話番号
		kokyakuRezeptDto.setInsuredTel(insuredTel);
		//医療助成の有無
		if ("1".equals(assistFlg)) {
			kokyakuRezeptDto.setAssistFlg(true);
		} else {
			kokyakuRezeptDto.setAssistFlg(false);
		}
		//助成種別
		kokyakuRezeptDto.setAssistType(assistType);
		//患者負担
		kokyakuRezeptDto.setAssistBurdenRatio(assistBurdenRatio);
		//公費番号
		kokyakuRezeptDto.setAssistPublicNumber(assistPublicNumber);
		//受給者番号
		kokyakuRezeptDto.setAssistRecipientNumber(assistRecipientNumber);
		//開始日
		if (!GrStr.isBlank(assistLicenseDate)) {
			kokyakuRezeptDto.setAssistLicenseDate(GrDate.strToTimestamp(assistLicenseDate, "yyyy/MM/dd"));
		}
		//期限
		if (!GrStr.isBlank(assistLimitDate)) {
			kokyakuRezeptDto.setAssistLimitDate(GrDate.strToTimestamp(assistLimitDate, "yyyy/MM/dd"));
		}
		//保険者名
		kokyakuRezeptDto.setInsuranceName(insuranceName);
		//保険者種別
		kokyakuRezeptDto.setInsuranceType(insuranceType);


		//新規登録顧客連携データ（顧客連携キー含む）
		KokyakuRezeptDto ins_kokyakuRezeptDto = null;

		//操作区分によりDB登録
		//登録
		if ("I".equals(opeKbn) || "N".equals(opeKbn)) {

			//未登録
			KokyakuRezeptDto chKokyakuRezeptDto = this.kokyakuRezeptDao.selectByRezeptLinkKey(this.companyCd, rezeptLinkKey);
			if (chKokyakuRezeptDto == null) {

				//会員番号
				kokyakuDto.setKyaKaiinNo(this.kokyakuLogic.createKaiinNo());
				try {
					ins_kokyakuRezeptDto = this.insertKokyaku(kokyakuDto, kokyakuOfficeMappingDto, kokyakuRezeptDto);
				}catch (Exception e) {
					List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, e.getMessage(), rowNum, outsideRezeptKokyakuCd, errMemo);
					branchNumber = (Integer)ol.get(0);
					errList.add((RezeptLinkCsvErrDto)ol.get(1));
				}

			//登録済
			} else {

				try {
					//対象顧客を更新
					kokyakuDto.setKokyakuCd(chKokyakuRezeptDto.getKokyakuCd());
					kokyakuDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
					kokyakuDto.setTimestamp(GrDate.getSysTimestamp());
					this.kokyakuDao.updateRezeptColumn(kokyakuDto);

					kokyakuRezeptDto.setKokyakuCd(chKokyakuRezeptDto.getKokyakuCd());
					kokyakuRezeptDto.setRezeptLinkKey(chKokyakuRezeptDto.getRezeptLinkKey());
					kokyakuRezeptDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
					kokyakuRezeptDto.setTimestamp(GrDate.getSysTimestamp());
					this.kokyakuRezeptDao.updateNoExclusion(kokyakuRezeptDto);

					//所属店舗が無ければ登録
					KokyakuOfficeMappingDto chKokyakuOfficeMappingDto = this.kokyakuOfficeMappingDao.selectByKey(this.companyCd, this.officeCd, chKokyakuRezeptDto.getKokyakuCd());
					if (chKokyakuOfficeMappingDto == null) {
						kokyakuOfficeMappingDto.setKokyakuCd(chKokyakuRezeptDto.getKokyakuCd());
						kokyakuOfficeMappingDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
						kokyakuOfficeMappingDto.setRegDate(GrDate.getSysTimestamp());
						kokyakuOfficeMappingDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
						kokyakuOfficeMappingDto.setTimestamp(GrDate.getSysTimestamp());
						this.kokyakuOfficeMappingDao.insert(kokyakuOfficeMappingDto);
					}
				}catch (Exception e) {
					List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, e.getMessage(), rowNum, outsideRezeptKokyakuCd, errMemo);
					branchNumber = (Integer)ol.get(0);
					errList.add((RezeptLinkCsvErrDto)ol.get(1));
				}

			}

		//更新
		} else if ("U".equals(opeKbn)){

			//未連携
			if (GrStr.isBlank(rezeptLinkKey)) {

				//レセコン患者識別コードで検索 存在しなければ登録
				KokyakuRezeptDto chKokyakuRezeptDto = this.kokyakuRezeptDao.selectByOutsideRezeptKokyakuCd(this.companyCd, outsideRezeptKokyakuCd);
				if (chKokyakuRezeptDto == null) {

					//会員番号
					kokyakuDto.setKyaKaiinNo(this.kokyakuLogic.createKaiinNo());
					try {
						ins_kokyakuRezeptDto = this.insertKokyaku(kokyakuDto, kokyakuOfficeMappingDto, kokyakuRezeptDto);
					}catch (Exception e) {
						List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, e.getMessage(), rowNum, outsideRezeptKokyakuCd, errMemo);
						branchNumber = (Integer)ol.get(0);
						errList.add((RezeptLinkCsvErrDto)ol.get(1));
					}

				//レセコン患者識別コードで登録有なら更新(レセコンで連携完了前に患者を更新。ファイルは日付でソートして処理してるのでPK上では連携キー有)
				} else {

					try {
						//対象顧客を更新
						kokyakuDto.setKokyakuCd(chKokyakuRezeptDto.getKokyakuCd());
						kokyakuDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
						kokyakuDto.setTimestamp(GrDate.getSysTimestamp());
						this.kokyakuDao.updateRezeptColumn(kokyakuDto);

						kokyakuRezeptDto.setKokyakuCd(chKokyakuRezeptDto.getKokyakuCd());
						kokyakuRezeptDto.setRezeptLinkKey(chKokyakuRezeptDto.getRezeptLinkKey());
						kokyakuRezeptDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
						kokyakuRezeptDto.setTimestamp(GrDate.getSysTimestamp());
						this.kokyakuRezeptDao.updateNoExclusion(kokyakuRezeptDto);

						//所属店舗が無ければ登録
						KokyakuOfficeMappingDto chKokyakuOfficeMappingDto = this.kokyakuOfficeMappingDao.selectByKey(this.companyCd, this.officeCd, chKokyakuRezeptDto.getKokyakuCd());
						if (chKokyakuOfficeMappingDto == null) {
							kokyakuOfficeMappingDto.setKokyakuCd(chKokyakuRezeptDto.getKokyakuCd());
							kokyakuOfficeMappingDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
							kokyakuOfficeMappingDto.setRegDate(GrDate.getSysTimestamp());
							kokyakuOfficeMappingDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
							kokyakuOfficeMappingDto.setTimestamp(GrDate.getSysTimestamp());
							this.kokyakuOfficeMappingDao.insert(kokyakuOfficeMappingDto);
						}
					}catch (Exception e) {
						List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, e.getMessage(), rowNum, outsideRezeptKokyakuCd, errMemo);
						branchNumber = (Integer)ol.get(0);
						errList.add((RezeptLinkCsvErrDto)ol.get(1));
					}

				}

			//連携済み
			} else {
				//顧客コード
				int idx = rezeptLinkKey.indexOf("-");
				String linkedKokyakuCdStr = rezeptLinkKey.substring(idx+1, rezeptLinkKey.length());
				int linkedKokyakuCd = Integer.parseInt(linkedKokyakuCdStr);

				try {
					//対象顧客を更新
					kokyakuDto.setKokyakuCd(linkedKokyakuCd);
					kokyakuDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
					kokyakuDto.setTimestamp(GrDate.getSysTimestamp());
					this.kokyakuDao.updateRezeptColumn(kokyakuDto);

					kokyakuRezeptDto.setKokyakuCd(linkedKokyakuCd);
					kokyakuRezeptDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
					kokyakuRezeptDto.setTimestamp(GrDate.getSysTimestamp());
					this.kokyakuRezeptDao.updateNoExclusion(kokyakuRezeptDto);

					//所属店舗が無ければ登録
					KokyakuOfficeMappingDto chKokyakuOfficeMappingDto = this.kokyakuOfficeMappingDao.selectByKey(this.companyCd, this.officeCd, linkedKokyakuCd);
					if (chKokyakuOfficeMappingDto == null) {
						kokyakuOfficeMappingDto.setKokyakuCd(linkedKokyakuCd);
						kokyakuOfficeMappingDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
						kokyakuOfficeMappingDto.setRegDate(GrDate.getSysTimestamp());
						kokyakuOfficeMappingDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
						kokyakuOfficeMappingDto.setTimestamp(GrDate.getSysTimestamp());
						this.kokyakuOfficeMappingDao.insert(kokyakuOfficeMappingDto);
					}
				}catch (Exception e) {
					List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, e.getMessage(), rowNum, outsideRezeptKokyakuCd, errMemo);
					branchNumber = (Integer)ol.get(0);
					errList.add((RezeptLinkCsvErrDto)ol.get(1));
				}
			}

		//削除
		} else if ("D".equals(opeKbn)){
			//連携済なら削除
			if (!GrStr.isBlank(rezeptLinkKey)) {

				//顧客コード
				int idx = rezeptLinkKey.indexOf("-");
				String linkedKokyakuCdStr = rezeptLinkKey.substring(idx+1, rezeptLinkKey.length());
				int linkedKokyakuCd = Integer.parseInt(linkedKokyakuCdStr);

				try {
					this.kokyakuDao.deleteByKokyakuCd(this.companyCd, linkedKokyakuCd);
					this.kokyakuOfficeMappingDao.deleteByKokyakuCd(this.companyCd, linkedKokyakuCd);
					//kokyaku_rezeptは外部キーで消える
				}catch (Exception e) {
					List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, e.getMessage(), rowNum, outsideRezeptKokyakuCd, errMemo);
					branchNumber = (Integer)ol.get(0);
					errList.add((RezeptLinkCsvErrDto)ol.get(1));
				}
			}

		}

		//csvファイル出力で使用するため連携IDを保持
		if (ins_kokyakuRezeptDto != null) {
			ins_kokyakuRezeptDto.setLinkId(linkId);
		}

		List<Object> ol = new ArrayList<Object>();
		ol.add(ins_kokyakuRezeptDto);
		ol.add(errList);


		//csvLine2db()で処理した顧客連携キー
		//hmms09006の戻り用に保持
		if (!GrStr.isBlank(rezeptLinkKey)) {
			this.rezeptLinkKey_csvLine2db = rezeptLinkKey;
		} else if (kokyakuRezeptDto != null && !GrStr.isBlank(kokyakuRezeptDto.getRezeptLinkKey())) {
			this.rezeptLinkKey_csvLine2db = kokyakuRezeptDto.getRezeptLinkKey();
		} else if (ins_kokyakuRezeptDto != null && !GrStr.isBlank(ins_kokyakuRezeptDto.getRezeptLinkKey())) {
			this.rezeptLinkKey_csvLine2db = ins_kokyakuRezeptDto.getRezeptLinkKey();
		}

		return ol;
	}

	/**
	 * 顧客情報の登録
	 *
	 * @param kokyakuDto
	 * @param kokyakuOfficeMappingDto
	 * @param kokyakuRezeptDto
	 * @return 顧客連携データ（顧客連携キー含む）
	 */
	public KokyakuRezeptDto insertKokyaku(KokyakuDto kokyakuDto, KokyakuOfficeMappingDto kokyakuOfficeMappingDto, KokyakuRezeptDto kokyakuRezeptDto) {

		kokyakuDto.setKyaKbn("1");

		//メールアドレスがあれば、メール配信ONで登録
		if (!GrStr.isBlank(kokyakuDto.getKyaMailAddress())) {
			//メルマガ購読フラグ
			kokyakuDto.setMgFlg(true);
			//アフターフォローメール購読フラグ
			kokyakuDto.setAfmailFlg(true);
			//ニュースレター購読フラグ
			kokyakuDto.setNlmailFlg(true);
			//アンケート通知メールフラグ
			kokyakuDto.setEnqFlg(true);
		}
		//DM宛先に部署名を表示フラグ
		kokyakuDto.setKyaBsyoDmFlg(false);
		//DM宛先に役職名を表示フラグ
		kokyakuDto.setKyaYakusyokuDmFlg(false);
		//DM宛先に勤務先名を表示フラグ
		kokyakuDto.setKyaKinmuSakiDmFlg(false);


		kokyakuDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		kokyakuDto.setRegDate(GrDate.getSysTimestamp());
		kokyakuDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		kokyakuDto.setTimestamp(GrDate.getSysTimestamp());
		this.kokyakuDao.insert(kokyakuDto);
		int ins_kokyakuCd = this.kokyakuDao.getCurrvalKokyakuCdSeq();

		kokyakuOfficeMappingDto.setKokyakuCd(ins_kokyakuCd);
		kokyakuOfficeMappingDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		kokyakuOfficeMappingDto.setRegDate(GrDate.getSysTimestamp());
		kokyakuOfficeMappingDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		kokyakuOfficeMappingDto.setTimestamp(GrDate.getSysTimestamp());
		this.kokyakuOfficeMappingDao.insert(kokyakuOfficeMappingDto);

		kokyakuRezeptDto.setKokyakuCd(ins_kokyakuCd);
		//顧客連携キー（PK、レセコンで共通の顧客識別子）
		String ins_rezeptLinkKey = this.outsideRezeptLinkKey+"-"+ins_kokyakuCd;
		kokyakuRezeptDto.setRezeptLinkKey(ins_rezeptLinkKey);
		kokyakuRezeptDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		kokyakuRezeptDto.setRegDate(GrDate.getSysTimestamp());
		kokyakuRezeptDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		kokyakuRezeptDto.setTimestamp(GrDate.getSysTimestamp());
		this.kokyakuRezeptDao.insert(kokyakuRezeptDto);

		return kokyakuRezeptDto;
	}

	/**
	 * CSV連携エラーDTO作成
	 *
	 * @param errFileName
	 * @param linkId
	 * @param branchNumber
	 * @param msg
	 * @param rowNum ファイル内の行番号
	 * @param outsideRezeptKokyakuCd レセコン側患者識別コード
	 * @param errMemo 備考（顧客名、顧客コードなど）
	 * @return 連携IDの枝番、CSV連携エラーDTO
	 */
	public List<Object> createRezeptLinkCsvErrDto(String errFileName, String linkId, int branchNumber, String msg, Integer rowNum, String outsideRezeptKokyakuCd, String errMemo) {

		RezeptLinkCsvErrDto rezeptLinkCsvErrDto = new RezeptLinkCsvErrDto();
		//会社コード
		rezeptLinkCsvErrDto.setCompanyCd(this.companyCd);
		//店舗コード
		rezeptLinkCsvErrDto.setOfficeCd(this.officeCd);
		//エラーファイル名
		rezeptLinkCsvErrDto.setErrorFileName(errFileName);
		//ファイル区分
		rezeptLinkCsvErrDto.setFileKbn(this.fileKbn);
		//連携ID（CSVファイルの行で一意に振られる）
		rezeptLinkCsvErrDto.setLinkId(linkId);
		//link_idの枝番
		rezeptLinkCsvErrDto.setBranchNumber(branchNumber);
		//エラー内容
		rezeptLinkCsvErrDto.setErrMsg(msg);
		//ファイル内の行番号
		rezeptLinkCsvErrDto.setRowNum(rowNum);
		//レセコン側患者識別コード
		rezeptLinkCsvErrDto.setOutsideRezeptKokyakuCd(outsideRezeptKokyakuCd);
		//備考（顧客名、顧客コードなど）
		rezeptLinkCsvErrDto.setErrMemo(GrStr.headStrings(errMemo, 100));
		//登録ユーザ
		rezeptLinkCsvErrDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		//登録日付
		rezeptLinkCsvErrDto.setRegDate(GrDate.getSysTimestamp());
		//更新ユーザ
		rezeptLinkCsvErrDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		//更新日付
		rezeptLinkCsvErrDto.setTimestamp(GrDate.getSysTimestamp());

		List<Object> ol = new ArrayList<Object>();
		branchNumber++;

		ol.add(branchNumber);
		ol.add(rezeptLinkCsvErrDto);

		return ol;
	}

	/**
	 * 管理レコードの登録
	 * 進捗管理するため、CSVファイルごとにDB登録
	 * @param fileName
	 */
	public boolean regRezeptImportKokyakuCsv(String fileName) {

		//登録済み
		int cnt = this.rezeptImportKokyakuCsvDao.selectCntByKey(this.companyCd, this.officeCd, fileName);
		if (cnt > 0) {
			return false;
		}

		RezeptImportKokyakuCsvDto rezeptImportKokyakuCsvDto = new RezeptImportKokyakuCsvDto();

		//会社コード
		rezeptImportKokyakuCsvDto.setCompanyCd(this.companyCd);
		//店舗コード
		rezeptImportKokyakuCsvDto.setOfficeCd(this.officeCd);
		//CSVファイル名
		rezeptImportKokyakuCsvDto.setFileName(fileName);
		//データ処理済み件数
		rezeptImportKokyakuCsvDto.setFinishedCount(0);
		//データ件数
		rezeptImportKokyakuCsvDto.setRecordCount(0);
		//エラー件数
		rezeptImportKokyakuCsvDto.setErrorCount(0);
		//エラーファイル名
		rezeptImportKokyakuCsvDto.setErrorFileName(null);
		//顧客連携キーCSVファイル名
		rezeptImportKokyakuCsvDto.setLinkKeyFileName(null);
		//登録ユーザ
		rezeptImportKokyakuCsvDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		//登録日付
		rezeptImportKokyakuCsvDto.setRegDate(GrDate.getSysTimestamp());
		//更新ユーザ
		rezeptImportKokyakuCsvDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		//更新日付
		rezeptImportKokyakuCsvDto.setTimestamp(GrDate.getSysTimestamp());
		//0：処理待ち、1：処理中、2:処理済み（データエラー有も含む）、3:ファイルオープンエラー終了
		rezeptImportKokyakuCsvDto.setStatus(0);
		//ダイナミックタスクのID
		rezeptImportKokyakuCsvDto.setDtaskId(this.dtaskId);


		this.rezeptImportKokyakuCsvDao.insert(rezeptImportKokyakuCsvDto);

		return true;
	}


	/**
	 * エラーファイルの出力
	 *
	 * @param errFileName
	 * @param rezeptLinkCsvErrDtoList
	 * @throws IOException
	 */
	public void createErrCSVFile(String errFileName, List<RezeptLinkCsvErrDto> rezeptLinkCsvErrDtoList) throws IOException {

		try {
			String tmpDirName = this.OUTSIDE_REZEPT_DATA_ROOTDIR + File.separator + this.outsideRezeptCsvDir + File.separator + "pk"+ File.separator + "tmp";
			String dirOutName = this.OUTSIDE_REZEPT_DATA_ROOTDIR + File.separator + this.outsideRezeptCsvDir + File.separator + "rezept" + File.separator + "customers_err";

			// エクスポートCSVファイルライターの生成
			CSVWriter csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(tmpDirName + File.separator + errFileName), ENC ), ',');
			List<String> oneLineData = new ArrayList<String>();

			try {
				for (RezeptLinkCsvErrDto rezeptLinkCsvErrDto : rezeptLinkCsvErrDtoList) {

					//連携ID
					oneLineData.add(rezeptLinkCsvErrDto.getLinkId());
					//エラー内容
					if (rezeptLinkCsvErrDto.getErrMsg().length() > 1000) {
						oneLineData.add(rezeptLinkCsvErrDto.getErrMsg().substring(0, 1000));
					} else {
						oneLineData.add(rezeptLinkCsvErrDto.getErrMsg());
					}

					// CSV出力
					csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );
					oneLineData.clear();
				}
			} finally {

				if( null != csvWriter ) {
					csvWriter.close();	//エクスポートCSVファイルのクローズ
				}
			}


			csvWriter = null;
			oneLineData = null;

			//レセコン向けフォルダに移動
			GrFile.moveFile(tmpDirName + File.separator + errFileName, dirOutName + File.separator + errFileName);

		} catch (Exception e) {

			logger.info("[createErrCSVFile]他社レセコン連携 レセコン顧客取り込み エラーcsv出力エラー[会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			logger.info("[createErrCSVFile] " + e.getMessage());
		}
	}

	/**
	 * 顧客連携キーファイルの出力
	 *
	 * @param rezeptLinkKeyFileName
	 * @param ins_kokyakuRezeptDtoList
	 * @throws IOException
	 */
	public void createRezeptLinkKeyCSVFile(String rezeptLinkKeyFileName, List<KokyakuRezeptDto> ins_kokyakuRezeptDtoList) throws IOException {

		try {
			String tmpDirName = this.OUTSIDE_REZEPT_DATA_ROOTDIR + File.separator + this.outsideRezeptCsvDir + File.separator + "pk"+ File.separator + "tmp";
			String dirOutName = OUTSIDE_REZEPT_DATA_ROOTDIR + File.separator + this.outsideRezeptCsvDir + File.separator + "pk" + File.separator + "linkage_key";

			// エクスポートCSVファイルライターの生成
			CSVWriter csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(tmpDirName + File.separator + rezeptLinkKeyFileName + ".csv"), ENC ), ',');
			List<String> oneLineData = new ArrayList<String>();

			try {
				for (KokyakuRezeptDto kokyakuRezeptDto : ins_kokyakuRezeptDtoList) {

					//顧客連携キー無し
					if (GrStr.isBlank(kokyakuRezeptDto.getRezeptLinkKey())) {
						logger.error("[executeTask]他社レセコン連携 レセコン顧客取り込み 顧客連携キーcsv出力 顧客連携キー無し 通常ありえない ロジックの不具合（顧客コード" + kokyakuRezeptDto.getKokyakuCd() + "）" + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
						break;
					}

					//連携ID
					oneLineData.add(kokyakuRezeptDto.getLinkId());
					//顧客連携キー
					oneLineData.add(kokyakuRezeptDto.getRezeptLinkKey());
					//レセコン患者識別コード
					oneLineData.add(kokyakuRezeptDto.getOutsideRezeptKokyakuCd());

					// CSV出力
					csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );
					oneLineData.clear();
				}
			} finally {
				if( null != csvWriter ) {
					csvWriter.close();	//エクスポートCSVファイルのクローズ
				}
			}

			csvWriter = null;
			oneLineData = null;

			//レセコン向けフォルダに移動
			GrFile.moveFile(tmpDirName + File.separator + rezeptLinkKeyFileName + ".csv", dirOutName + File.separator + rezeptLinkKeyFileName + ".csv");

		} catch (Exception e) {

			logger.info("[createRezeptLinkKeyCSVFile]他社レセコン連携 レセコン顧客取り込み 顧客連携キーcsv出力エラー[会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			logger.info("[createRezeptLinkKeyCSVFile] " + e.getMessage());
		}
	}

	/**
	 * エラー無しを削除
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param fileName
	 * @return
	 */
	public int delNoErrRezeptImportKokyakuCsv(Integer companyCd, Integer officeCd, String fileName) {
		return this.rezeptImportKokyakuCsvDao.deleteNoErr(companyCd, officeCd, fileName);
	}

	/**
	 * 管理レコードからエラー件数を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param fileName
	 * @return
	 */
	public int getErrorCount(Integer companyCd, Integer officeCd, String fileName) {
		return this.rezeptImportKokyakuCsvDao.selectErrorCount(companyCd, officeCd, fileName);
	}


	/**
	 * 名前取得
	 * @param sei
	 * @param mei
	 * @return
	 */
	private String getName(String sei, String mei){

		if( GrStr.isBlank(sei) ){
			if( GrStr.isBlank(mei) ){
				return "";
			}else{
				return mei;
			}
		}else{
			if( GrStr.isBlank(mei) ){
				return sei;
			}else{
				return sei + "　" + mei;
			}
		}
	}

	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	public void setOutsideRezeptLinkKey(String outsideRezeptLinkKey) {
		this.outsideRezeptLinkKey = outsideRezeptLinkKey;
	}

	public void setOutsideRezeptCsvDir(String outsideRezeptCsvDir) {
		this.outsideRezeptCsvDir = outsideRezeptCsvDir;
	}

	public void setOutsideRezeptCsvPass(String outsideRezeptCsvPass) {
		this.outsideRezeptCsvPass = outsideRezeptCsvPass;
	}

	public void setOUTSIDE_REZEPT_DATA_ROOTDIR(String oUTSIDE_REZEPT_DATA_ROOTDIR) {
		OUTSIDE_REZEPT_DATA_ROOTDIR = oUTSIDE_REZEPT_DATA_ROOTDIR;
	}

	public void setDtaskId(Integer dtaskId) {
		this.dtaskId = dtaskId;
	}

	public void setMailDomainList(List<HanyouMastDto> mailDomainList) {
		this.mailDomainList = mailDomainList;
	}

	public String getRezeptLinkKey_csvLine2db() {
		return rezeptLinkKey_csvLine2db;
	}

	/**
	 * 他社レセコン連携
	 * 対象店舗のcsvファイルを追加
	 *
	 * @param officeDto
	 * @param OUTSIDE_REZEPT_DATA_ROOTDIR 連携csvファイルフォルダ
	 * @param office_tmp_dir_map 店舗とtmpフォルダの紐付け
	 * @param office_current_file_name_map 店舗と書き込み中ファイル名（拡張子無し）
	 * @param csv_file_data_row_map ファイルフルパスとデータ件数
	 * @param office_csv_writer_map 作業中のcsvWriter
	 * @throws UnsupportedEncodingException
	 * @throws FileNotFoundException
	 */
	private void addRezeptOfficeFile(OfficeDto officeDto, String OUTSIDE_REZEPT_DATA_ROOTDIR,
			HashMap<Integer, String> office_tmp_dir_map, HashMap<Integer, String> office_current_file_name_map,
			HashMap<String, Integer> csv_file_data_row_map, HashMap<Integer, CSVWriter> office_csv_writer_map, HashMap<String, String> csv_file_data_password_map) throws UnsupportedEncodingException, FileNotFoundException {

		Integer officeCd = officeDto.getOfficeCd();

		//対象店舗のファイル名の保持とデータ件数の初期化
		office_tmp_dir_map.put(officeCd, OUTSIDE_REZEPT_DATA_ROOTDIR + File.separator + officeDto.getOutsideRezeptCsvDir() + File.separator + "pk" + File.separator + "tmp");

		//対象店舗のcsvファイルを作成
		this.rezeptOfficeFile(officeDto, office_tmp_dir_map, office_current_file_name_map, csv_file_data_row_map, office_csv_writer_map, csv_file_data_password_map);

	}

	/**
	 * 他社レセコン連携
	 * 対象店舗の現在のファイルを閉じて、新しいファイルを追加
	 *
	 * @param officeDto
	 * @param office_tmp_dir_map
	 * @param office_current_file_name_map
	 * @param csv_file_data_row_map
	 * @param office_csv_writer_map
	 * @throws IOException
	 */
	private void addRezeptNewOfficeFile(OfficeDto officeDto,
			HashMap<Integer, String> office_tmp_dir_map, HashMap<Integer, String> office_current_file_name_map,
			HashMap<String, Integer> csv_file_data_row_map, HashMap<Integer, CSVWriter> office_csv_writer_map, HashMap<String, String> csv_file_data_password_map) throws IOException {

		Integer officeCd = officeDto.getOfficeCd();

		//今のファイルを閉じる
		office_csv_writer_map.get(officeCd).close();

		//対象店舗のcsvファイルを作成
		this.rezeptOfficeFile(officeDto, office_tmp_dir_map, office_current_file_name_map, csv_file_data_row_map, office_csv_writer_map, csv_file_data_password_map);
	}

	/**
	 * 他社レセコン連携
	 * 対象店舗のcsvファイルを作成
	 * @param officeDto
	 * @param office_tmp_dir_map 店舗とtmpフォルダの紐付け
	 * @param office_current_file_name_map 店舗と書き込み中ファイル名（拡張子無し）
	 * @param csv_file_data_row_map ファイルフルパスとデータ件数
	 * @param office_csv_writer_map 作業中のcsvWriter
	 * @param csv_file_data_password_map ファイルフルパスとzipパスワード
	 * @throws UnsupportedEncodingException
	 * @throws FileNotFoundException
	 */
	private void rezeptOfficeFile(OfficeDto officeDto,
			HashMap<Integer, String> office_tmp_dir_map, HashMap<Integer, String> office_current_file_name_map,
			HashMap<String, Integer> csv_file_data_row_map, HashMap<Integer, CSVWriter> office_csv_writer_map, HashMap<String, String> csv_file_data_password_map) throws UnsupportedEncodingException, FileNotFoundException {

		Integer officeCd = officeDto.getOfficeCd();

		try{
			Thread.sleep(2);
		}catch(InterruptedException e){}

		//新しいファイル名（拡張子無し）
		office_current_file_name_map.put(officeCd, GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyyMMddHHmmssSSS") + "-" + GrStr.makeRandomString(4));
		String filePath = office_tmp_dir_map.get(officeCd) + File.separator + office_current_file_name_map.get(officeCd) + ".csv";

		//ファイルに出力されるデータ数の初期化
		csv_file_data_row_map.put(filePath, 0);
		//ファイルフルパスとzipパスワード
		csv_file_data_password_map.put(filePath, officeDto.getOutsideRezeptCsvPass());

		//対象店舗のCSVファイルライター保持
		office_csv_writer_map.put(officeCd, new CSVWriter(new OutputStreamWriter(new FileOutputStream(filePath), "UTF-8" ), ','));
	}

	/**
	 * 他社レセコン連携 作業フォルダ
	 * @param outsideRezeptCd
	 * @return
	 * @throws IOException
	 */
	public String getOutsideRezeptCsvFolder(String outsideRezeptCd) throws IOException {

		HmProp hmProp = new HmProp();
		String OUTSIDE_REZEPT_DATA_ROOTDIR = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)+ File.separator +
				"rezept" + File.separator + "file-link" + File.separator;

		//honet用
		if ("1".equals(outsideRezeptCd)) {
			OUTSIDE_REZEPT_DATA_ROOTDIR += "honet";
		//れ・セボーン用
		} else if ("2".equals(outsideRezeptCd)) {
			OUTSIDE_REZEPT_DATA_ROOTDIR += "recebon";
		} else {
			return null;
		}

		return OUTSIDE_REZEPT_DATA_ROOTDIR;
	}

	/**
	 * 他社レセコン連携用csvファイル(パスワード付きzip)作成（顧客1件） PK→レセコンへ出力
	 *
	 * @param companyCd
	 * @param kokyaku_data_list KokyakuDtoとKokyakuRezeptDtoのリスト
	 * @param haUserId
	 * @throws IOException
	 * @throws ZipException
	 */
	public void createKokyakuRezeptCsv(Integer companyCd, List<HashMap<String, Object>> kokyaku_data_list, String haUserId) throws ZipException, IOException {

		Timestamp timestamp = GrDate.getSysTimestamp();
	    Integer officeCd = null;
	    String currnt_csv_file_name = null;

	    //作業フォルダ
		String OUTSIDE_REZEPT_DATA_ROOTDIR = null;
		CompanyDto companyDto = companyDao.selectById(companyCd);
		if (companyDto != null && !GrStr.isBlank(companyDto.getOutsideRezeptCd())) {
			OUTSIDE_REZEPT_DATA_ROOTDIR = this.getOutsideRezeptCsvFolder(companyDto.getOutsideRezeptCd());
		}
		if (GrStr.isBlank(OUTSIDE_REZEPT_DATA_ROOTDIR)) {
			return;
		}

	    //1ファイル最大10000件

		//店舗ごとのtmpフォルダ
		HashMap<Integer, String> office_tmp_dir_map = new HashMap<Integer, String>();
		//店舗ごとの書き込み中ファイル名（拡張子無し）
		HashMap<Integer, String> office_current_file_name_map = new HashMap<Integer, String>();
		//ファイルフルパスとデータ件数
		HashMap<String, Integer> csv_file_data_row_map = new HashMap<String, Integer>();
		//ファイルフルパスとzipパスワード
		HashMap<String, String> csv_file_data_password_map = new HashMap<String, String>();
	    //店舗ごとのファイル作成
	    HashMap<Integer, CSVWriter> office_csv_writer_map = new HashMap<Integer, CSVWriter>();

	    List<OfficeDto> officeDtoList = null;

	    //顧客ループ
	    //所属店舗のファイルに出力
	    //10000件超えたら。ファイルをcloseして、ファイルを新しく作る
	    //処理が終わったら
	    //作ったファイルをレセコン向けフォルダに移動
		List<String> oneLineData = null;
		KokyakuDto kokyakuDto = null;
		KokyakuRezeptDto kokyakuRezeptDto = null;
		String linkId = "";

		//顧客ループ
		for (HashMap<String, Object> kokyaku_data : kokyaku_data_list) {
			kokyakuDto = (KokyakuDto)kokyaku_data.get("KokyakuDto");
			//顧客が存在しない
			if (kokyakuDto == null) {
				continue;
			}

			kokyakuRezeptDto = (KokyakuRezeptDto)kokyaku_data.get("KokyakuRezeptDto");

			//顧客連携キーが無ければ飛ばす
			if (GrStr.isBlank(kokyakuRezeptDto.getRezeptLinkKey())) {
				continue;
			}

			//顧客CSVデータ
			oneLineData = this.dtoToOneLineData(kokyakuRezeptDto.getCsvOpeKbn(), null, kokyakuDto, kokyakuRezeptDto);

			//所属店舗のファイルに出力
			officeDtoList = this.officeDao.selectOutsideRezeptKeyByKokyakuCd(kokyakuDto.getCompanyCd(), kokyakuDto.getKokyakuCd());
			for (OfficeDto officeDto : officeDtoList) {

				officeCd = officeDto.getOfficeCd();

				//店舗のcsvWriterが無ければmapに追加
				if (office_csv_writer_map.get(officeCd) == null) {
					this.addRezeptOfficeFile(officeDto, OUTSIDE_REZEPT_DATA_ROOTDIR, office_tmp_dir_map, office_current_file_name_map, csv_file_data_row_map, office_csv_writer_map, csv_file_data_password_map);
				}

				//カレントファイル名（拡張子無し）
				currnt_csv_file_name = office_current_file_name_map.get(officeCd);
				//データ件数
				int idx = csv_file_data_row_map.get(office_tmp_dir_map.get(officeCd) + File.separator + currnt_csv_file_name + ".csv");

				//最大行数を超えた
				if (idx >= 10000) {

					//現在のファイルを閉じて、新しいファイル作成
					this.addRezeptNewOfficeFile(officeDto, office_tmp_dir_map, office_current_file_name_map, csv_file_data_row_map, office_csv_writer_map, csv_file_data_password_map);

					//カレントファイル名（拡張子無し）
					currnt_csv_file_name = office_current_file_name_map.get(officeCd);
					idx = 0;
				}

				//連携ID
				linkId = currnt_csv_file_name + "-" + String.format("%04d", idx);
				oneLineData.set(0, linkId);

				// CSV出力
				office_csv_writer_map.get(officeCd).writeNext( (String[])oneLineData.toArray( new String[0] ) );

				//カレントファイルの行数カウントアップ
				idx++;
				csv_file_data_row_map.put(office_tmp_dir_map.get(officeCd) + File.separator + currnt_csv_file_name + ".csv", idx);

				try{
					Thread.sleep(100);
				}catch(InterruptedException e){}

			}
			officeDtoList.clear();
			officeDtoList = null;
			oneLineData.clear();
			oneLineData = null;
			kokyakuDto = null;
			kokyakuRezeptDto = null;

		}

		//開いてるファイルを全て閉じる
		for (Integer key : office_csv_writer_map.keySet()) {
			office_csv_writer_map.get(key).close();
		}

		//csvファイルをzip
		List<String> srcFileNames = null;
		String zipPath = "";
		for (String key : csv_file_data_row_map.keySet()) {

			//パスワード付きzip
			srcFileNames = new ArrayList<String>();
			srcFileNames.add(key);
			zipPath = key.replace("tmp", "customers");
			zipPath = zipPath.replace("csv", "zip");

			GrPasswordZip.zip(zipPath, srcFileNames, csv_file_data_password_map.get(key));

			//tmpファイルを削除
			GrFile.del(key);
		}


	}

	/**
	 * 他社レセコン連携
	 * 顧客CSVデータ1行
	 * @param opeKbn
	 * @param linkId
	 * @param kokyakuDto
	 * @param kokyakuRezeptDto
	 * @return
	 * @throws ParseException
	 */
	public Object[] oneLineDataToDto(String[] line) throws ParseException {

		Object[] obj = new Object[2];
		KokyakuDto kokyakuDto = new KokyakuDto();
		KokyakuRezeptDto kokyakuRezeptDto = new KokyakuRezeptDto();
		obj[0] = kokyakuDto;
		obj[1] = kokyakuRezeptDto;

		//連携ID
		//String linkId = GrStr.trim(line[0]);

		//----患者
		//操作区分
		//String opeKbn = GrStr.trim(line[1]);
		//顧客連携キー
		//String rezeptLinkKey = GrStr.trim(line[2]);
		//PK顧客識別コード
		//String kokyakuCd = GrStr.trim(line[3]);
		//レセコン患者識別コード
		//String outsideRezeptKokyakuCd = GrStr.trim(line[4]);

		//kokyaku項目
		//名前（姓）
		String kyaNameSei = GrStr.trim(line[5]);
		kokyakuDto.setKyaNameSei(kyaNameSei);

		//名前（名）
		String kyaNameMei = GrStr.trim(line[6]);
		kokyakuDto.setKyaNameMei(kyaNameMei);
		kokyakuDto.setKyaName(this.getName(kyaNameSei, kyaNameMei));
		//フリガナ
		String kyaFurigana = GrStr.trim(line[7]);
		if (kyaFurigana != null) {
			kyaFurigana = GrStr.hankakuKatakanaToZenkakuKatakana(kyaFurigana);
			kyaFurigana = kyaFurigana.replace(" ", "　");
		}
		kokyakuDto.setKyaFurigana(kyaFurigana);
		//性別
		String kyaSex = GrStr.trim(line[8]);
		kokyakuDto.setKyaSex(kyaSex);
		//生年月日
		String kyaBirthday = GrStr.trim(line[9]);
		if (!GrStr.isBlank(kyaBirthday)) {
			kokyakuDto.setKyaBirthday(GrDate.strToDate2(kyaBirthday));
		}
		//郵便番号
		String kyaPostNo1 = GrStr.trim(line[10]);
		kokyakuDto.setKyaPostNo1(kyaPostNo1);
		//都道府県コード
		String kyaAddCd = GrStr.trim(line[11]);
		kokyakuDto.setKyaAddCd(kyaAddCd);
		//住所１
		String kyaAddress1 = GrStr.trim(line[12]);
		kokyakuDto.setKyaAddress1(kyaAddress1);
		//住所２
		String kyaAddress2 = GrStr.trim(line[13]);
		kokyakuDto.setKyaAddress2(kyaAddress2);
		//住所３
		String kyaAddress3 = GrStr.trim(line[14]);
		kokyakuDto.setKyaAddress3(kyaAddress3);
		//電話番号1
		String kyaMTel1 = GrStr.trim(line[15]);
		kokyakuDto.setKyaMTel1(kyaMTel1);
		//電話番号2
		String kyaTel1 = GrStr.trim(line[16]);
		kokyakuDto.setKyaTel1(kyaTel1);
		/*
		//Mailアドレス
		String kyaMailAddress = GrStr.trim(line[17]);
		//アドレス区分
		String makKbn = HmConst.MAK_KBN_PC;
		if (!GrStr.isBlank(kyaMailAddress) && this.mailDomainList != null) {
			//メールドメイン取得
			String itemCd = kyaMailAddress.substring(kyaMailAddress.indexOf("@"));
			for (HanyouMastDto hanyouMastDto : this.mailDomainList) {
				if (hanyouMastDto.getItemCd().equals(itemCd)) {
					makKbn = HmConst.MAK_KBN_MB;
					break;
				}
			}
		}
		*/
		//DM設定
		//String kyaDmFlg = GrStr.trim(line[18]);
		//kokyaku_rezept項目
		//保険者情報の有無
		String insuranceFlg = GrStr.trim(line[19]);
		if ("1".equals(insuranceFlg)) {
			kokyakuRezeptDto.setInsuranceFlg(true);
		} else {
			kokyakuRezeptDto.setInsuranceFlg(false);
		}

		//--- 保険情報
		//保険開始日
		String medicalDate = GrStr.trim(line[20]);
		if (!GrStr.isBlank(medicalDate)) {
			kokyakuRezeptDto.setMedicalDate(GrDate.strToTimestamp(medicalDate, "yyyy/MM/dd"));
		}
		//保険者番号
		String insuranceNumber = GrStr.trim(line[21]);
		kokyakuRezeptDto.setInsuranceNumber(insuranceNumber);
		//記号
		String insSymbol = GrStr.trim(line[22]);
		if (insSymbol != null) {
			insSymbol = insSymbol.trim();
		}
		kokyakuRezeptDto.setInsSymbol(insSymbol);
		//番号
		String insNumber = GrStr.trim(line[23]);
		if (insNumber != null) {
			insNumber = insNumber.trim();
		}
		kokyakuRezeptDto.setInsNumber(insNumber);
		//資格取得日
		String licenseDate = GrStr.trim(line[24]);
		if (!GrStr.isBlank(licenseDate)) {
			kokyakuRezeptDto.setLicenseDate(GrDate.strToTimestamp(licenseDate, "yyyy/MM/dd"));
		}
		//期限
		String licenseLimitDate = GrStr.trim(line[25]);
		if (!GrStr.isBlank(licenseLimitDate)) {
			kokyakuRezeptDto.setLicenseLimitDate(GrDate.strToTimestamp(licenseLimitDate, "yyyy/MM/dd"));
		}
		//事業所名
		String insOfficeName = GrStr.trim(line[26]);
		kokyakuRezeptDto.setInsOfficeName(insOfficeName);
		//事業所住所
		String insOfficeAddress = GrStr.trim(line[27]);
		kokyakuRezeptDto.setInsOfficeAddress(insOfficeAddress);
		//続柄
		String relationshipKbn = GrStr.trim(line[28]);
		kokyakuRezeptDto.setRelationshipKbn(relationshipKbn);
		//負担割合
		String burdenRatioKbn = GrStr.trim(line[29]);
		kokyakuRezeptDto.setBurdenRatioKbn(burdenRatioKbn);
		//--- 被保険者・世帯主
		//名前（姓）
		String insuredNameSei = GrStr.trim(line[30]);
		kokyakuRezeptDto.setInsuredNameSei(insuredNameSei);
		//名前（名）
		String insuredNameMei = GrStr.trim(line[31]);
		kokyakuRezeptDto.setInsuredNameMei(insuredNameMei);
		//フリガナ
		String insuredNameKana = GrStr.trim(line[32]);
		if (insuredNameKana != null) {
			insuredNameKana = GrStr.hankakuKatakanaToZenkakuKatakana(insuredNameKana);
			insuredNameKana = insuredNameKana.replace(" ", "　");
		}
		kokyakuRezeptDto.setInsuredNameKana(insuredNameKana);
		//性別
		String insuredGenderKbn = GrStr.trim(line[33]);
		kokyakuRezeptDto.setInsuredGenderKbn(insuredGenderKbn);
		//郵便番号
		String insuredPostNo = GrStr.trim(line[34]);
		kokyakuRezeptDto.setInsuredPostNo(insuredPostNo);
		//都道府県コード
		String insuredAddCd = GrStr.trim(line[35]);
		kokyakuRezeptDto.setInsuredAddCd(insuredAddCd);
		//住所１
		String insuredAddress1 = GrStr.trim(line[36]);
		kokyakuRezeptDto.setInsuredAddress1(insuredAddress1);
		//住所２
		String insuredAddress2 = GrStr.trim(line[37]);
		kokyakuRezeptDto.setInsuredAddress2(insuredAddress2);
		//住所３
		String insuredAddress3 = GrStr.trim(line[38]);
		kokyakuRezeptDto.setInsuredAddress3(insuredAddress3);
		//電話番号
		String insuredTel = GrStr.trim(line[39]);
		kokyakuRezeptDto.setInsuredTel(insuredTel);

		//---
		//医療助成の有無
		String assistFlg = GrStr.trim(line[40]);
		if ("1".equals(assistFlg)) {
			kokyakuRezeptDto.setAssistFlg(true);
		} else {
			kokyakuRezeptDto.setAssistFlg(false);
		}

		//--- 医療助成
		//助成種別
		String assistType = GrStr.trim(line[41]);
		kokyakuRezeptDto.setAssistType(assistType);
		//患者負担
		String assistBurdenRatio = GrStr.trim(line[42]);
		kokyakuRezeptDto.setAssistBurdenRatio(assistBurdenRatio);
		//公費番号
		String assistPublicNumber = GrStr.trim(line[43]);
		kokyakuRezeptDto.setAssistPublicNumber(assistPublicNumber);
		//受給者番号
		String assistRecipientNumber = GrStr.trim(line[44]);
		kokyakuRezeptDto.setAssistRecipientNumber(assistRecipientNumber);
		//開始日
		String assistLicenseDate = GrStr.trim(line[45]);
		if (!GrStr.isBlank(assistLicenseDate)) {
			kokyakuRezeptDto.setAssistLicenseDate(GrDate.strToTimestamp(assistLicenseDate, "yyyy/MM/dd"));
		}
		//期限
		String assistLimitDate = GrStr.trim(line[46]);
		if (!GrStr.isBlank(assistLimitDate)) {
			kokyakuRezeptDto.setAssistLimitDate(GrDate.strToTimestamp(assistLimitDate, "yyyy/MM/dd"));
		}

		//--
		//保険者種別
		String insuranceType = GrStr.trim(line[47]);
		kokyakuRezeptDto.setInsuranceType(insuranceType);
		//保険者名
		String insuranceName = GrStr.trim(line[48]);
		kokyakuRezeptDto.setInsuranceName(insuranceName);

		//保険証の切替
		String insuranceSwitchFlg = GrStr.trim(line[49]);
		if (GrStr.isBlank(insuranceSwitchFlg) || "0".equals(insuranceSwitchFlg)) {
			kokyakuRezeptDto.setInsuranceSwitchFlg(false);
		} else {
			kokyakuRezeptDto.setInsuranceSwitchFlg(true);
		}

		return obj;
	}



	/**
	 * 他社レセコン連携
	 * 顧客CSVデータ1行
	 * @param opeKbn
	 * @param linkId
	 * @param kokyakuDto
	 * @param kokyakuRezeptDto
	 * @return
	 */
	public List<String> dtoToOneLineData(String opeKbn, String linkId, KokyakuDto kokyakuDto, KokyakuRezeptDto kokyakuRezeptDto) {

		List<String> oneLineData = new ArrayList<String>();

		//連携ID
		oneLineData.add(linkId);

		//%%%%%% 患者 %%%%%%
		// 操作区分
		oneLineData.add(opeKbn);
		//顧客連携キー
		oneLineData.add(kokyakuRezeptDto.getRezeptLinkKey());
		//PK顧客識別コード
		oneLineData.add(kokyakuRezeptDto.getKokyakuCd().toString());
		//レセコン患者識別コード
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getOutsideRezeptKokyakuCd()));
		//名前（姓）
		oneLineData.add(GrStr.trim(kokyakuDto.getKyaNameSei()));
		//名前（名）
		oneLineData.add(GrStr.trim(kokyakuDto.getKyaNameMei()));
		//フリガナ
		oneLineData.add(GrStr.trim(kokyakuDto.getKyaFurigana()));
		//性別
		oneLineData.add(GrStr.trim(kokyakuDto.getKyaSex()));
		//生年月日
		if (kokyakuDto.getKyaBirthday() != null) {
			oneLineData.add(GrDate.dateToStr(kokyakuDto.getKyaBirthday(), "yyyy/MM/dd"));
		} else {
			oneLineData.add("");
		}
		//郵便番号
		oneLineData.add(GrStr.trim(kokyakuDto.getKyaPostNo1()));
		//都道府県コード
		oneLineData.add(GrStr.trim(kokyakuDto.getKyaAddCd()));
		//住所１
		oneLineData.add(GrStr.trim(kokyakuDto.getKyaAddress1()));
		//住所２
		oneLineData.add(GrStr.trim(kokyakuDto.getKyaAddress2()));
		//住所３
		oneLineData.add(GrStr.trim(kokyakuDto.getKyaAddress3()));
		//電話番号1
		oneLineData.add(GrStr.trim(kokyakuDto.getKyaMTel1()));
		//電話番号2
		oneLineData.add(GrStr.trim(kokyakuDto.getKyaTel1()));
		//Mailアドレス
		oneLineData.add(GrStr.trim(kokyakuDto.getKyaMailAddress()));
		//DM設定
		oneLineData.add(GrStr.boolToStr(kokyakuDto.isKyaDmFlg()));

		//保険者情報の有無
		oneLineData.add(GrStr.boolToStr(kokyakuRezeptDto.isInsuranceFlg()));

		//%%%%%% 保険情報 %%%%%%
		//保険開始日
		if (kokyakuRezeptDto.getMedicalDate() != null) {
			oneLineData.add(GrDate.timestampToStr(kokyakuRezeptDto.getMedicalDate(), "yyyy/MM/dd"));
		} else {
			oneLineData.add("");
		}
		//保険者番号
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getInsuranceNumber()));
		//記号
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getInsSymbol()));
		//番号
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getInsNumber()));
		//資格取得日
		if (kokyakuRezeptDto.getLicenseDate() != null) {
			oneLineData.add(GrDate.timestampToStr(kokyakuRezeptDto.getLicenseDate(), "yyyy/MM/dd"));
		} else {
			oneLineData.add("");
		}
		//期限
		if (kokyakuRezeptDto.getLicenseLimitDate() != null) {
			oneLineData.add(GrDate.timestampToStr(kokyakuRezeptDto.getLicenseLimitDate(), "yyyy/MM/dd"));
		} else {
			oneLineData.add("");
		}
		//事業所名
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getInsOfficeName()));
		//事業所住所
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getInsOfficeAddress()));
		//続柄
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getRelationshipKbn()));
		//負担割合
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getBurdenRatioKbn()));

		//%%%%%% 被保険者・世帯主 %%%%%%
		//名前（姓）
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getInsuredNameSei()));
		//名前（名）
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getInsuredNameMei()));
		//フリガナ
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getInsuredNameKana()));
		//性別
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getInsuredGenderKbn()));
		//郵便番号
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getInsuredPostNo()));
		//都道府県コード
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getInsuredAddCd()));
		//住所１
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getInsuredAddress1()));
		//住所２
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getInsuredAddress2()));
		//住所３
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getInsuredAddress3()));
		//電話番号
		oneLineData.add(GrStr.trim(kokyakuRezeptDto.getInsuredTel()));

		//医療助成の有無
		oneLineData.add(GrStr.boolToStr(kokyakuRezeptDto.isAssistFlg()));

		//%%%%%% 医療助成 %%%%%%
		//助成種別
		if (!GrStr.isBlank(kokyakuRezeptDto.getAssistType())) {
			oneLineData.add(kokyakuRezeptDto.getAssistType());
		} else {
			oneLineData.add("");
		}
		//患者負担
		if (!GrStr.isBlank(kokyakuRezeptDto.getAssistBurdenRatio())) {
			oneLineData.add(kokyakuRezeptDto.getAssistBurdenRatio());
		} else {
			oneLineData.add("");
		}
		//公費番号
		if (!GrStr.isBlank(kokyakuRezeptDto.getAssistPublicNumber())) {
			oneLineData.add(kokyakuRezeptDto.getAssistPublicNumber());
		} else {
			oneLineData.add("");
		}
		//受給者番号
		if (!GrStr.isBlank(kokyakuRezeptDto.getAssistRecipientNumber())) {
			oneLineData.add(kokyakuRezeptDto.getAssistRecipientNumber());
		} else {
			oneLineData.add("");
		}
		//開始日
		if (kokyakuRezeptDto.getAssistLicenseDate() != null) {
			oneLineData.add(GrDate.timestampToStr(kokyakuRezeptDto.getAssistLicenseDate(), "yyyy/MM/dd"));
		} else {
			oneLineData.add("");
		}
		//期限
		if (kokyakuRezeptDto.getAssistLimitDate() != null) {
			oneLineData.add(GrDate.timestampToStr(kokyakuRezeptDto.getAssistLimitDate(), "yyyy/MM/dd"));
		} else {
			oneLineData.add("");
		}

		//保険者種別（レセコン側では未使用なので空）
		oneLineData.add("");
		//保険者名（レセコン側では未使用なので空）
		oneLineData.add("");

		//保険証の切替
		if (kokyakuRezeptDto.isInsuranceSwitchFlg()) {
			oneLineData.add("1");
		} else {
			oneLineData.add("0");
		}

		return oneLineData;
	}

}
