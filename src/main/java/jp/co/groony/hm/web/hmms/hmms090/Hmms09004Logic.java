/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms090;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.NotSupportedException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuOfficeMappingDao;
import jp.co.groony.hm.dao.KokyakuRezeptDao;
import jp.co.groony.hm.dao.OcrKokyakuEditTermDao;
import jp.co.groony.hm.dao.OcrTmpCdToKokyakuCdDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.RezeptImportKokyakuCsvDao;
import jp.co.groony.hm.dao.RezeptLinkCsvErrDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuOfficeMappingDto;
import jp.co.groony.hm.dto.KokyakuRezeptDto;
import jp.co.groony.hm.dto.OcrKokyakuEditTermDto;
import jp.co.groony.hm.dto.OcrTmpCdToKokyakuCdDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.RezeptImportKokyakuCsvDto;
import jp.co.groony.hm.dto.RezeptLinkCsvErrDto;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.hm.logic.OutsideKokyakuRezeptLinkLogic;
import jp.co.groony.util.GrCipher;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrPasswordZip;
import jp.co.groony.util.GrStr;
import jp.co.groony.util.GrZip4j;

import org.apache.log4j.Logger;

import au.com.bytecode.opencsv.CSVReader;
import au.com.bytecode.opencsv.CSVWriter;



/**
 * 他社レセコン連携
 * OCR csv連携ファイルの取込
 *
 *
 */
public class Hmms09004Logic extends Hmms090Logic {

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/

	private static String ENC = "UTF-8";

	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms09004Logic.class);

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
	 * 起動元区分
	 * 1：POSでのOCR呼び出し
	 * 0：レセコン（OCRも含む）での呼び出し
	 */
	private String exeKbn;

	/**
	 * レセコン機種
	 */
	private String outsideRezeptCd;

	/**
	 * テーブル「rezept_link_csv_err」のfile_kbn
	 * 2:OCR（POSで起動）
	 * 3:OCR（レセコンで起動）
	 */
	private int rezeptLinkCsvErrDto_fileKbn;

	/**
	 *保険 続柄（本人：1、家族：2、退職世帯主別/準世帯主：3）
	 */
	private  List<FormListDto> relationshipKbnItems;
	/**
	 *保険 負担割合（3割：1、未収10割：2、就学前2割：3、前期高齢1割：4、前期高齢2割：5、前期高齢3割：6、...
	 */
	private List<FormListDto> burdenRatioKbnItems;

	/**
	 * zipファイル名
	 */
	private String zipFileName;

/*----------------------------------------------*/
/* メンバ変数（Logic）							*/
/*----------------------------------------------*/

	/**
	 * 他社レセコン csv顧客連携ロジック
	 */
	public OutsideKokyakuRezeptLinkLogic outsideKokyakuRezeptLinkLogic;

	/**
	 * 顧客共通ロジックO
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
	 * 顧客 DAO
	 */
	public KokyakuDao kokyakuDao;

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
	 * 顧客所属店舗マッピング DAO
	 */
	public KokyakuOfficeMappingDao kokyakuOfficeMappingDao;

 	/**
 	 * 他社レセコン OCR顧客編集中テーブル
 	 */
 	public OcrKokyakuEditTermDao ocrKokyakuEditTermDao;

 	/**
 	 * 他社レセコン OCR仮顧客紐付けコードテーブル
 	 */
 	public OcrTmpCdToKokyakuCdDao ocrTmpCdToKokyakuCdDao;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 作業フォルダ
	 *
	 * @param outsideRezeptCd
	 * @return
	 * @throws IOException
	 */
	public String getOutsideRezeptCsvFolder(String outsideRezeptCd) throws IOException {
		return this.outsideKokyakuRezeptLinkLogic.getOutsideRezeptCsvFolder(outsideRezeptCd);
	}

	/**
	 * 会社情報の取得
	 *
	 * @return
	 */
	public CompanyDto getCompanyDto(int companyCd) {
		return this.companyDao.selectById(companyCd);
	}

	/**
	 * 店舗情報の取得
	 *
	 * @return
	 */
	public OfficeDto getOfficeDto(int officeCd) {
		return this.officeDao.selectById(officeCd);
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
	 * zipファイルを解凍してcsvを取り出す
	 * csv1ファイルごとの処理
	 *
	 * @return
	 * @throws IOException
	 * @throws RollbackException
	 * @throws HeuristicRollbackException
	 * @throws HeuristicMixedException
	 * @throws SystemException
	 * @throws NotSupportedException
	 * @throws ParseException
	 * @throws SecurityException
	 * @throws IllegalStateException
	 */
	public boolean regKokyakuByZIP() throws IOException, IllegalStateException, SecurityException, ParseException, NotSupportedException, SystemException, HeuristicMixedException, HeuristicRollbackException, RollbackException {

		String systimeStr = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyyMMddHHmmssSSS");
		//エラーファイル名
		String errFileName = systimeStr + "-" + GrStr.makeRandomString(4) + ".csv";

		//データファイル拡張子無し
		String dataFileName = GrFile.getNoExtencionFileName(this.zipFileName);


		//データ格納フォルダ
		String exeDir = "";
		if ("1".equals(exeKbn)) {
			exeDir = "pk";
		} else {
			exeDir = "rezept";
		}

		String zipPath = this.OUTSIDE_REZEPT_DATA_ROOTDIR + File.separator + this.outsideRezeptCsvDir + File.separator + "ocr" + File.separator + exeDir + File.separator + "customers" + File.separator + this.zipFileName;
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
			this.updRezeptImportKokyakuCsv(this.zipFileName, null, null, null, errFileName, null, 3, null, null, null);

			//エラーDTO
			String msg = "連携データzipファイルのunzipエラー（" + this.zipFileName + "）";
			logger.error("[regKokyakuByZIP]他社レセコン連携 OCR顧客取り込み " + msg + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, this.zipFileName, 1, msg, null, null, "パスワード付きunzip");
			allErrDtoList.add((RezeptLinkCsvErrDto)ol.get(1));

			//rezept_link_csv_err登録
			this.insRezeptLinkCsvErr((RezeptLinkCsvErrDto)ol.get(1));

			try {

				//zipファイル削除
				GrFile.del(zipPath);

			} catch (Exception ee) {

				//エラーDTO
				String msg2 = "連携データzipファイルのunzipエラー zipファイル削除エラー（" + this.zipFileName + "）";
				logger.error("[regKokyakuByZIP]他社レセコン連携 OCR顧客取り込み " + msg2 + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
				List<Object> ol2 = this.createRezeptLinkCsvErrDto(errFileName, this.zipFileName, 2, msg2, null, null, "zipファイル削除");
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
			this.updRezeptImportKokyakuCsv(this.zipFileName, null, null, null, errFileName, null, 3, null, null, null);

			//エラーDTO
			String msg = "連携データzipファイル削除エラー（" + this.zipFileName + "）";
			logger.error("[regKokyakuByZIP]他社レセコン連携 OCR顧客取り込み " + msg + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, this.zipFileName, 1, msg, null, null, "削除エラー");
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
			this.updRezeptImportKokyakuCsv(this.zipFileName, null, null, null, errFileName, null, 3, null, null, null);

			//エラーDTO
			String msg = "連携データcsvファイルのオープンエラー（" + this.zipFileName + "）";
			logger.error("[regKokyakuByZIP]他社レセコン連携 OCR顧客取り込み " + msg + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, this.zipFileName, 1, msg, null, null, "csv読み込み");
			allErrDtoList.add((RezeptLinkCsvErrDto)ol.get(1));

			//rezept_link_csv_err登録
			this.insRezeptLinkCsvErr((RezeptLinkCsvErrDto)ol.get(1));

			try {

				//csvファイル削除
				GrFile.del(unzipPath);

			} catch (Exception ee) {

				//エラーDTO
				String msg2 = "連携データcsvファイルのオープンエラー削除エラー（" + this.zipFileName + "）";
				logger.error("[regKokyakuByZIP]他社レセコン連携 OCR顧客取り込み " + msg2 + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
				List<Object> ol2 = this.createRezeptLinkCsvErrDto(errFileName, this.zipFileName, 2, msg2, null, null, "csvファイル削除");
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
				logger.error("[executeTask]他社レセコン連携 OCR顧客取り込み 処理完了済み 連携データcsvファイルの削除エラー（" + this.zipFileName + "）" + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			}
        }


		// インポートCSVファイルの行数を取得
		int allcnt = csvLines == null ? 0 : csvLines.size();

		//rezept_import_kokyaku_csv更新
		this.updRezeptImportKokyakuCsv(this.zipFileName, null, allcnt, null, null, null, 1, null, GrDate.getSysTimestamp(), null);


		//##### 1行ごとの処理
		int idx = 0;
		List<Object> ol = null;
		//顧客連携データ（顧客連携キー含む）リスト
		KokyakuRezeptDto kokyakuRezeptDto = null;
		KokyakuDto kokyakuDto = null;
		List<KokyakuRezeptDto> kokyakuRezeptDtoList = new ArrayList<KokyakuRezeptDto>();
		//エラーリスト
		List<RezeptLinkCsvErrDto> errDtoList = null;
		List<RezeptLinkCsvErrDto> allErrDtoList = new ArrayList<RezeptLinkCsvErrDto>();

		//csv連携ファイル作成用
		List<HashMap<String, Object>> kokyaku_data_list = new ArrayList<HashMap<String, Object>>();
		HashMap<String, Object> kokyaku_data = null;

		//顧客がいない件数
		int not_exists_cnt = 0;

		//処理済み件数
		int commit_cnt = 0;

		//OCR顧客編集中フラグ
		boolean editFlg = false;

		//POS対象顧客コード
		String editPkKokyakuCd = "0";
		//レセコン対象患者番号
		String editOutsideRezeptKokyakuCd = "0";

		if (allcnt > 0) {

			String[] line = csvLines.get(0);

			//連携ID
			String linkId = systimeStr + "-" + String.format("%04d", idx);

			idx++;
			errDtoList = null;

			//項目数の不足
			if (line == null || line.length < 5) {

				logger.error("[regKokyakuByZIP]他社レセコン連携 OCR顧客取り込み " + idx + "行目（" + this.zipFileName + "）" +"項目数の不足" + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
				return false;
			}


			//チェックしてDB登録（保険者、負担割合など細かいチェックはレセコンでやってるので、ここではチェックしない）
			try {

				//POS起動
				if ("1".equals(this.exeKbn)) {
					//顧客コード
					editPkKokyakuCd = GrStr.trim(line[0]);
				//レセコン起動
				} else {
					//レセコン患者識別コード
					editOutsideRezeptKokyakuCd = GrStr.trim(line[3]);
				}

				//OCR顧客編集中か否か
				OcrKokyakuEditTermDto ocrKokyakuEditTermDto = this.ocrKokyakuEditTermDao.selectById(this.companyCd, this.officeCd, this.exeKbn, editPkKokyakuCd, editOutsideRezeptKokyakuCd);
				if (ocrKokyakuEditTermDto != null) {
					editFlg = true;
				}

				//############ csvからDB登録して顧客dtoを返す（editFlg==trueならDB登録しない）
				ol = this.csvLine2db(line, errFileName, idx, linkId, editFlg);
				kokyakuDto = (KokyakuDto)ol.get(0);
				kokyakuRezeptDto = (KokyakuRezeptDto)ol.get(1);
				errDtoList = (List<RezeptLinkCsvErrDto>)ol.get(2);

				//csv連携ファイル作成用
				kokyaku_data = new HashMap<String, Object>();
				kokyaku_data.put("KokyakuDto", kokyakuDto);
				kokyaku_data.put("KokyakuRezeptDto", kokyakuRezeptDto);
				kokyaku_data_list.add(kokyaku_data);

				if (kokyakuDto == null) {
					not_exists_cnt++;
				}

				try{
					Thread.sleep(200);
				}catch(InterruptedException e){}

			} catch (Exception e) {

				String msg = e.getMessage() + " " + idx + "行目（" + this.zipFileName + "）";
				logger.error("[regKokyakuByZIP]他社レセコン連携 OCR顧客取り込み " + msg + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
				//レセコン患者識別コード
				String outsideRezeptKokyakuCd = GrStr.trim(line[3]);

				List<Object> ol2 = this.createRezeptLinkCsvErrDto(errFileName, linkId, 1, msg, null, outsideRezeptKokyakuCd, "DB登録");
				allErrDtoList.add((RezeptLinkCsvErrDto)ol2.get(1));

				//Exceptionの場合も処理済としてカウントする
				commit_cnt++;
				this.updRezeptImportKokyakuCsv(this.zipFileName, commit_cnt, allcnt, allErrDtoList.size(), errFileName, null, 2, null, null, GrDate.getSysTimestamp());

				return false;
			}

		}


		//対象顧客
		if (kokyakuRezeptDto != null) {
			kokyakuRezeptDtoList.add(kokyakuRezeptDto);
		}
		//エラー有
		if (errDtoList != null && errDtoList.size() > 0) {
			//エラーリスト保持
			allErrDtoList.addAll(errDtoList);
		}

		//顧客編集中なら顧客画面取込用のcsvファイルを出力して終了
		if (editFlg) {

			if (kokyakuDto != null && kokyakuRezeptDto != null) {
				this.createOcrCSVFile(kokyakuDto, kokyakuRezeptDto, editPkKokyakuCd, editOutsideRezeptKokyakuCd);
			}

		//編集中で無ければ、csvレセコン連携ファイルを作る
		} else {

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

			if (kokyakuRezeptDtoList.size() > 0) {

				//csvファイル出力(パスワード付きzip)
				this.outsideKokyakuRezeptLinkLogic.createKokyakuRezeptCsv(this.companyCd, kokyaku_data_list, HmConst.BATCH_SYSTEM_USERID);
			}
		}

		//rezept_import_kokyaku_csv更新
		this.updRezeptImportKokyakuCsv(this.zipFileName, commit_cnt, allcnt, allErrDtoList.size(), errFileName, null, 2, null, null, GrDate.getSysTimestamp());


		ol = null;
		errDtoList = null;
		allErrDtoList.clear();
		allErrDtoList = null;

		if (not_exists_cnt > 0) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * csv1行ごとの処理
	 * 入力チェック
	 * DB登録
	 *
	 * @param line データ1行
	 * @param errFileName エラーcsvファイル名
	 * @param rowNum データファイルの行番号
	 * @param editFlg true:顧客編集中ならDBに登録更新しないでOCRの読取内容をcsvファイルに出力する
	 *
	 * @return kokyakuDto,kokyakuRezeptDto,エラーリスト
	 * @throws ParseException
	 * @throws SystemException
	 * @throws NotSupportedException
	 * @throws RollbackException
	 * @throws HeuristicRollbackException
	 * @throws HeuristicMixedException
	 * @throws SecurityException
	 * @throws IllegalStateException
	 * @throws NoSuchPaddingException
	 * @throws NoSuchAlgorithmException
	 * @throws UnsupportedEncodingException
	 * @throws BadPaddingException
	 * @throws IllegalBlockSizeException
	 * @throws InvalidKeyException
	 */
	public List<Object> csvLine2db(String[] line, String errFileName, int rowNum, String linkId, boolean editFlg) throws ParseException, NotSupportedException, SystemException, IllegalStateException, SecurityException, HeuristicMixedException, HeuristicRollbackException, RollbackException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException, UnsupportedEncodingException {

		List<RezeptLinkCsvErrDto> errList = new ArrayList<RezeptLinkCsvErrDto>();
		int branchNumber = 1;

		//######## csvから値を取得 ########

		//新規顧客フラグ（新規：1、更新0）
		String newFlg = GrStr.trim(line[1]);

		//顧客コード
		String kokyakuCdStr = GrStr.trim(line[0]);
		Integer kokyakuCd = 0;
		//更新の場合は顧客コード有り
		if ("0".equals(newFlg) && !GrStr.isBlank(kokyakuCdStr)) {
			kokyakuCd = Integer.parseInt(kokyakuCdStr);
		}

		//顧客連携キー
		String rezeptLinkKey = GrStr.trim(line[2]);

		//レセコン患者識別コード
		String outsideRezeptKokyakuCd = GrStr.trim(line[3]);
		//保険証の切替（1：切替、0：切替でない）
		String insSwitching = GrStr.trim(line[4]);

		//エラー備考
		String errMemo = kokyakuCdStr;

		//kokyaku項目
		//姓
		String kyaNameSei = GrStr.trim(line[5]);
		errMemo = errMemo + ":" + kyaNameSei;
		if (GrStr.getByteLength(kyaNameSei, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "名前（姓）が最大文字数を超えてます（全角50文字以内）" + kyaNameSei, rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//名
		String kyaNameMei = GrStr.trim(line[6]);
		errMemo = errMemo + ":" + kyaNameMei;
		if (GrStr.getByteLength(kyaNameMei, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "名前（名）が最大文字数を超えてます（全角50文字以内）" + kyaNameMei, rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//フリガナ（姓）
		String kyaFuriganaSei = GrStr.trim(line[7]);
		//フリガナ（名）
		String kyaFuriganaMei = GrStr.trim(line[8]);
		String kyaFurigana = kyaFuriganaSei + " " + kyaFuriganaMei;
		if (!GrStr.isBlank(GrStr.trim(kyaFurigana))) {
			kyaFurigana = GrStr.hankakuKatakanaToZenkakuKatakana(kyaFurigana);
			kyaFurigana = kyaFurigana.replace(" ", "　");
		}
		errMemo = errMemo + ":" + kyaFurigana;
		if (GrStr.getByteLength(kyaFurigana, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "フリガナが最大文字数を超えてます（全角50文字以内）" + kyaFurigana, rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//性別
		String kyaSex = GrStr.trim(line[9]);
		//生年月日
		String kyaBirthday = GrStr.trim(line[10]);



		//kokyaku_rezept項目
		//保険者情報の有無
		String insuranceFlg = "1";

		//--- 保険情報
		//資格取得日
		String licenseDate = GrStr.trim(line[11]);
		//資格終了日
		String licenseLimitDate = GrStr.trim(line[12]);
		//--- 被保険者・世帯主
		//被保険者名（姓）
		String insuredNameSei = GrStr.trim(line[13]);
		errMemo = errMemo + ":" + insuredNameSei;
		if (GrStr.getByteLength(insuredNameSei, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "被保険者・世帯主 名前（姓）が最大文字数を超えてます（全角50文字以内）" + insuredNameSei, rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//被保険者名（名）
		String insuredNameMei = GrStr.trim(line[14]);
		errMemo = errMemo + ":" + insuredNameMei;
		if (GrStr.getByteLength(insuredNameMei, ENC) > 100) {
			List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "被保険者・世帯主 名前（名）が最大文字数を超えてます（全角50文字以内）" + insuredNameMei, rowNum, outsideRezeptKokyakuCd, errMemo);
			branchNumber = (Integer)ol.get(0);
			errList.add((RezeptLinkCsvErrDto)ol.get(1));
		}
		//被保険者住所
		String insuredAddress = GrStr.trim(line[15]);
		//都道府県コード
		String insuredAddCd = "";
		//住所１
		String insuredAddress1 = "";
		//住所２
		String insuredAddress2 = "";
		//住所３
		String insuredAddress3 = "";
		//郵便番号
		String insuredPostNo = "";
		if (!GrStr.isBlank(insuredAddress)) {


			insuredAddress = GrStr.cnvZenkaku(insuredAddress);

			//都道府県コード
			String insuredAdd = "";
			int addIdx = 0;
			if (insuredAddress.indexOf("東京都") != -1) {
				addIdx = insuredAddress.indexOf("東京都")+3;
			} else if (insuredAddress.indexOf("北海道") != -1) {
				addIdx = insuredAddress.indexOf("北海道")+3;
			} else if (insuredAddress.indexOf("府") != -1) {
				addIdx = insuredAddress.indexOf("府")+1;
			} else if (insuredAddress.indexOf("県") != -1) {
				addIdx = insuredAddress.indexOf("県")+1;
			}
			if (addIdx > 0) {
				insuredAdd = insuredAddress.substring(0, addIdx);
			}
			//コード取得
			if (!GrStr.isBlank(insuredAdd)) {
				List<HanyouMastDto> hanyouMastDtoList = hmCommonLogic.hanyouMastDao.selectItemCdByItemName(HmConst.HCD_AREA_CD, insuredAdd);
				if (hanyouMastDtoList != null && hanyouMastDtoList.size() > 0) {
					HanyouMastDto hanyouMastDto = hanyouMastDtoList.get(0);
					insuredAddCd = hanyouMastDto.getItemCd();
				}
			}
			//都道府県無し
			if (GrStr.isBlank(insuredAddCd)) {
				addIdx = 0;
			}

			//文字数制限は大まかにチェック(300文字)
			if (GrStr.getByteLength(insuredAddress.substring(addIdx+1, insuredAddress.length()), ENC) > 300) {
				List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "被保険者・世帯主 住所が最大文字数を超えてます（全角150文字以内）" + insuredAddress, rowNum, outsideRezeptKokyakuCd, errMemo);
				branchNumber = (Integer)ol.get(0);
				errList.add((RezeptLinkCsvErrDto)ol.get(1));
			} else {

				//住所１
				//「市川市」「郡山市」などのように1文字目に「市・区・郡」の文字が含まれるものを対象にしないため+1
				int mergin = 1;
				insuredAddress1 = insuredAddress.substring(addIdx+mergin, insuredAddress.length());

				int idx1 = 0;
				if (insuredAddress1.lastIndexOf("市") != -1) {
					idx1 = insuredAddress1.lastIndexOf("市")+1+mergin;
				}
				if (insuredAddress1.lastIndexOf("区") != -1) {
					idx1 = insuredAddress1.lastIndexOf("区")+1+mergin;
				}
				if (insuredAddress1.lastIndexOf("郡") != -1) {
					idx1 = insuredAddress1.lastIndexOf("郡")+1+mergin;
				}
				if (insuredAddress1.lastIndexOf("市郡") != -1) {
					idx1 = insuredAddress1.lastIndexOf("市郡")+2+mergin;
				} else if (insuredAddress1.lastIndexOf("郡市") != -1 ) {
					idx1 = insuredAddress1.lastIndexOf("郡市")+2+mergin;
				} else if (insuredAddress1.lastIndexOf("市市") != -1 ) {
					idx1 = insuredAddress1.lastIndexOf("市市")+2+mergin;
				} else if (insuredAddress1.lastIndexOf("郡山市") != -1 ) {
					idx1 = insuredAddress1.lastIndexOf("郡山市")+2+mergin;
				}
				//「市・区・郡」をまとめて住所１に入れる
				if (idx1 > 0) {
					idx1 += addIdx;
					insuredAddress1 = insuredAddress.substring(addIdx, idx1);
				} else {
					insuredAddress1 = "";
				}

				insuredAddress2 = insuredAddress.substring(idx1, insuredAddress.length());

				//町が２つ以上有れば、最初の町を住所１に含める
				if (insuredAddress2.indexOf("町") != insuredAddress2.lastIndexOf("町")) {
					int idx1_2 = insuredAddress2.indexOf("町")+1;
					insuredAddress1 += insuredAddress2.substring(0, idx1_2);
					insuredAddress2 = insuredAddress2.substring(idx1_2, insuredAddress2.length());
				}


				//郵便番号
				insuredPostNo = GrStr.getZipCodeByAddress(insuredAdd, insuredAddress1, insuredAddress2);

				//住所２
				//郵便番号検索にあわせて「市・区」に「町」を結合
				//数字より前を「町」と判断する
				String[] num = {"０","１","２","３","４","５","６","７","８","９"};
				int imin = insuredAddress2.length();
				for (int i = 0; i < num.length; i++) {
					if (insuredAddress2.indexOf(num[i]) != -1 && imin > insuredAddress2.indexOf(num[i])) {
						imin = insuredAddress2.indexOf(num[i]);
					}
				}
				if (imin < insuredAddress2.length()) {
					insuredAddress1 += insuredAddress2.substring(0, imin);
					insuredAddress2 = insuredAddress2.substring(imin, insuredAddress2.length());
				}

				//住所３
				//マンション名の区別が出来ない。空白が入るか不明だが空白で分割
				int idx2 = 0;
				if (insuredAddress2.indexOf("　") != -1) {
					idx2 = insuredAddress2.indexOf("　");
				}
				if (idx1 < idx2) {
					insuredAddress2 = insuredAddress2.substring(idx1, idx2);
					insuredAddress3 = insuredAddress.substring(idx2, insuredAddress.length());
				}

				//入力チェック
				if (GrStr.getByteLength(insuredAddress1, ENC) > 100) {
					List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "被保険者・世帯主 住所１が最大文字数を超えてます（全角50文字以内）" + insuredAddress1, rowNum, outsideRezeptKokyakuCd, errMemo);
					branchNumber = (Integer)ol.get(0);
					errList.add((RezeptLinkCsvErrDto)ol.get(1));
				}
				if (GrStr.getByteLength(insuredAddress2, ENC) > 100) {
					List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "被保険者・世帯主 住所２が最大文字数を超えてます（全角50文字以内）" + insuredAddress2, rowNum, outsideRezeptKokyakuCd, errMemo);
					branchNumber = (Integer)ol.get(0);
					errList.add((RezeptLinkCsvErrDto)ol.get(1));
				}
				if (GrStr.getByteLength(insuredAddress3, ENC) > 100) {
					List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "被保険者・世帯主 住所３が最大文字数を超えてます（全角50文字以内）" + insuredAddress3, rowNum, outsideRezeptKokyakuCd, errMemo);
					branchNumber = (Integer)ol.get(0);
					errList.add((RezeptLinkCsvErrDto)ol.get(1));
				}


			}
		}

		//本人/家族
		String relationshipKbn = GrStr.trim(line[16]);
		//負担割合
		String burdenRatioKbn = GrStr.trim(line[17]);
		//保険者番号
		String insuranceNumber = GrStr.trim(line[18]);
		//保険者種別
		String insuranceType = "";
		//保険者名
		String insuranceName = "";
		if (!GrStr.isBlank(insuranceNumber)) {
			//保険者名、保険種別
			String[] ref = this.hmCommonLogic.getInsuranceName(this.outsideRezeptCd, insuranceNumber);
			if (ref != null) {
				insuranceName = ref[0];
				insuranceType = ref[1];


				List<FormListDto> list = null;
				boolean exists_flg = false;
				//続柄のチェック
				//保険者番号で対象の続柄リスト
				list = this.hmCommonLogic.getRelationshipKbnList(this.outsideRezeptCd, this.relationshipKbnItems, insuranceNumber);
				for (FormListDto formListDto : list) {
					if (formListDto.getValue().equals(relationshipKbn)) {
						exists_flg = true;
						break;
					}
				}
				if (!exists_flg) {
					// エラー
					String buf = "";
					for (FormListDto formListDto : this.relationshipKbnItems) {
						if (formListDto.getValue().equals(relationshipKbn)) {
							buf = formListDto.getLabel();
							break;
						}
					}
					List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "保険者番号[" + insuranceNumber + "]で続柄[" + buf + "]は登録できません", rowNum, outsideRezeptKokyakuCd, errMemo);
					branchNumber = (Integer)ol.get(0);
					errList.add((RezeptLinkCsvErrDto)ol.get(1));

					//続柄未選択で登録する
					relationshipKbn = null;
				}
				list = null;

				//負担割合のチェック
				//保険者番号で対象の負担割合リスト
				list = this.hmCommonLogic.getBurdenRatioKbnList(this.outsideRezeptCd, this.burdenRatioKbnItems, insuranceNumber);
				exists_flg = false;
				for (FormListDto formListDto : list) {
					if (formListDto.getValue().equals(burdenRatioKbn)) {
						exists_flg = true;
						break;
					}
				}
				if (!exists_flg) {
					// エラー
					String buf = "";
					for (FormListDto formListDto : this.burdenRatioKbnItems) {
						if (formListDto.getValue().equals(burdenRatioKbn)) {
							buf = formListDto.getLabel();
							break;
						}
					}
					List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "保険者番号[" + insuranceNumber + "]で負担割合[" + buf + "]は登録できません", rowNum, outsideRezeptKokyakuCd, errMemo);
					branchNumber = (Integer)ol.get(0);
					errList.add((RezeptLinkCsvErrDto)ol.get(1));

					//負担割合未選択で登録する
					burdenRatioKbn = null;
				}
				list = null;

			//保険者番号が無効
			} else {

				//続柄
				relationshipKbn = null;
				//負担割合
				burdenRatioKbn = null;

				List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "保険者番号に間違いがあります。（続柄、負担割合も無効になります） " + insuranceNumber, rowNum, outsideRezeptKokyakuCd, errMemo);
				branchNumber = (Integer)ol.get(0);
				errList.add((RezeptLinkCsvErrDto)ol.get(1));
			}

			//
			// 就学前のチェック
			if ("3".equals(burdenRatioKbn)) {
				//続柄、生年月日が無ければエラー
				if (GrStr.isBlank(relationshipKbn) || GrStr.isBlank(kyaBirthday)) {

					List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "続柄または、生年月日が無いため、保険者番号[" + insuranceNumber + "]で負担割合[就学前2割]は登録できません", rowNum, outsideRezeptKokyakuCd, errMemo);
					branchNumber = (Integer)ol.get(0);
					errList.add((RezeptLinkCsvErrDto)ol.get(1));

					//負担割合未選択で登録する
					burdenRatioKbn = null;
				} else {

					List<HashMap<String, String>> checkRelationshipMapList = this.hmCommonLogic.checkKodomo(
							relationshipKbn, burdenRatioKbn, insuranceNumber, GrDate.strToDate2(kyaBirthday), GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR"));
					//エラー
					String errMsg = null;
					for (HashMap<String, String> chk_map : checkRelationshipMapList) {
						if ("e".equals(chk_map.get("kbn"))) {
							errMsg = chk_map.get("msg");
							break;
						}
					}
					if (errMsg != null) {
						List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, errMsg, rowNum, outsideRezeptKokyakuCd, errMemo);
						branchNumber = (Integer)ol.get(0);
						errList.add((RezeptLinkCsvErrDto)ol.get(1));

						//負担割合未選択で登録する
						burdenRatioKbn = null;
					}
				}
			}
		}

		//記号
		String insSymbol = GrStr.trim(line[19]);
		//番号
		String insNumber = GrStr.trim(line[20]);


		//記号・番号の暗号化キー
		GrCipher grCipher = null;
		if (!GrStr.isBlank(insSymbol) || !GrStr.isBlank(insNumber)) {
			HanyouMastDto hanyouMastDto = this.hmCommonLogic.hanyouMastDao.selectByPKey(HmConst.HCD_OUTSIDE_REZEPT_ENCRYPT_KEY, this.outsideRezeptCd);
			if (hanyouMastDto != null && !GrStr.isBlank(hanyouMastDto.getItemName())) {
				grCipher = new GrCipher(hanyouMastDto.getItemName());
			}
		}
		//記号（暗号化した値で保存される）
		if (!GrStr.isBlank(insSymbol)) {
			if (grCipher != null) {
				insSymbol = grCipher.encryptHexString(insSymbol);
			}
		}
		//番号（暗号化した値で保存される）
		if (!GrStr.isBlank(insNumber)) {
			if (grCipher != null) {
				insNumber = grCipher.encryptHexString(insNumber);
			}
		}

		//---
		//医療助成の有無
		String assistFlg = "0";

		//エラーがあれば終了
		/*
		if (errList.size() > 0) {

			List<Object> ol = new ArrayList<Object>();
			ol.add(null);
			ol.add(errList);
			return ol;
		}
		*/

		//レセコン側患者識別コード（新規登録時の仮コード）
		String tmp_outsideRezeptKokyakuCd = null;


		//######## DTO作成 ###########
		//##### 顧客DTO
		KokyakuDto kokyakuDto = null;
		//顧客編集中ならcsvに出力するだけなので空のDTO
		if (editFlg) {
			kokyakuDto = new KokyakuDto();

		//編集中で無いのでDBに登録する用のDTO
		} else {
			//######## 新規顧客の場合は仮コードから顧客番号を取得 #########
			if ("1".equals(newFlg)) {

				//OCR仮顧客紐付けコードテーブルから、顧客（患者）コードを取得
				String tmpCd = "";
				//POS起動
				if ("1".equals(this.exeKbn)) {
					//顧客コード
					tmpCd = kokyakuCdStr;
				//レセコン起動
				} else {
					//レセコン患者識別コード（新規なので仮コードは保持してレセコン患者識別コードはnull）
					tmpCd = outsideRezeptKokyakuCd;
					tmp_outsideRezeptKokyakuCd = tmpCd;
					outsideRezeptKokyakuCd = null;
				}
				OcrTmpCdToKokyakuCdDto ocrTmpCdToKokyakuCdDto = this.ocrTmpCdToKokyakuCdDao.selectById(this.companyCd, this.officeCd, this.exeKbn, tmpCd);
				//仮コードとの紐付けが無い場合はエラー
				if (ocrTmpCdToKokyakuCdDto == null) {

					List<Object> ole = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "対象顧客が存在しない" + insuredAddress3, rowNum, tmpCd, errMemo);
					branchNumber = (Integer)ole.get(0);
					errList.add((RezeptLinkCsvErrDto)ole.get(1));

					List<Object> ol = new ArrayList<Object>();
					ol.add(null);

					KokyakuRezeptDto kokyakuRezeptDto = new KokyakuRezeptDto();
					kokyakuRezeptDto.setCompanyCd(companyCd);
					kokyakuRezeptDto.setKokyakuCd(kokyakuCd);
					//csvファイル出力で使用するため連携IDを保持
					kokyakuRezeptDto.setLinkId(linkId);
					ol.add(kokyakuRezeptDto);
					ol.add(errList);

					return ol;
				}

				//紐付けから顧客コードを取得
				KokyakuRezeptDto newKokyakuRezeptDto = null;
				//POS起動
				if ("1".equals(this.exeKbn) && ocrTmpCdToKokyakuCdDto.getKokyakuCd() != null) {
					newKokyakuRezeptDto = this.kokyakuRezeptDao.selectByKokyakuCd(this.companyCd, ocrTmpCdToKokyakuCdDto.getKokyakuCd());
				//レセコン起動
				} else if ("0".equals(this.exeKbn) && ocrTmpCdToKokyakuCdDto.getOutsideRezeptKokyakuCd() != null) {
					newKokyakuRezeptDto = this.kokyakuRezeptDao.selectByOutsideRezeptKokyakuCd(this.companyCd, ocrTmpCdToKokyakuCdDto.getOutsideRezeptKokyakuCd());
					//新規での仮コードを登録済のレセコン側患者識別コードで上書き
					outsideRezeptKokyakuCd = ocrTmpCdToKokyakuCdDto.getOutsideRezeptKokyakuCd();
				}
				//顧客コード設定
				if (newKokyakuRezeptDto != null && newKokyakuRezeptDto.getKokyakuCd() != null) {
					kokyakuCd = newKokyakuRezeptDto.getKokyakuCd();
				}
			}
		}

		//対象顧客
		if (kokyakuCd != 0) {
			kokyakuDto = this.kokyakuDao.selectById(this.companyCd, kokyakuCd);
		}

		//POSからの起動で顧客が未登録ならエラー
		if (kokyakuDto == null && "1".equals(this.exeKbn)) {
			List<Object> ole = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, "対象顧客が存在しない" + insuredAddress3, rowNum, kokyakuCd.toString(), errMemo);
			branchNumber = (Integer)ole.get(0);
			errList.add((RezeptLinkCsvErrDto)ole.get(1));

			List<Object> ol = new ArrayList<Object>();
			ol.add(null);

			KokyakuRezeptDto kokyakuRezeptDto = new KokyakuRezeptDto();
			kokyakuRezeptDto.setCompanyCd(companyCd);
			kokyakuRezeptDto.setKokyakuCd(kokyakuCd);
			//csvファイル出力で使用するため連携IDを保持
			kokyakuRezeptDto.setLinkId(linkId);
			ol.add(kokyakuRezeptDto);
			ol.add(errList);

			return ol;
		}

		if (kokyakuDto == null) {
			//レセコンからの起動ならレセコン側患者識別コードで顧客を探す
			if ("0".equals(this.exeKbn) && outsideRezeptKokyakuCd != null) {
				KokyakuRezeptDto tmp_kokyakuRezeptDto = this.kokyakuRezeptDao.selectByOutsideRezeptKokyakuCd(this.companyCd, outsideRezeptKokyakuCd);
				if (tmp_kokyakuRezeptDto != null) {
					kokyakuDto = this.kokyakuDao.selectById(this.companyCd, tmp_kokyakuRezeptDto.getKokyakuCd());
					if (kokyakuDto != null) {
						kokyakuCd = kokyakuDto.getKokyakuCd();
					}
				}
				tmp_kokyakuRezeptDto = null;
			}
		}
		//未登録（未連携）
		if (kokyakuDto == null) {
			kokyakuDto = new KokyakuDto();
			kokyakuDto.setCompanyCd(this.companyCd);
		}

		//エラーがあっても顧客登録する
		//桁数オーバーは切り捨てる


		//名前（姓）
		if (!GrStr.isBlank(kyaNameSei)) {
			kokyakuDto.setKyaNameSei(GrStr.headStrings(kyaNameSei, 50));
		}
		//名前（名）
		if (!GrStr.isBlank(kyaNameMei)) {
			kokyakuDto.setKyaNameMei(GrStr.headStrings(kyaNameMei, 50));
		}
		//顧客名
		String kyaName = this.getName(kyaNameSei, kyaNameMei);
		if (!GrStr.isBlank(kyaName)) {
			kokyakuDto.setKyaName(GrStr.headStrings(kyaName, 100));
		}
		//フリガナ
		if (!GrStr.isBlank(kyaFurigana)) {
			kokyakuDto.setKyaFurigana(GrStr.headStrings(kyaFurigana, 100));
		}
		//性別
		if (!GrStr.isBlank(kyaSex)) {
			kokyakuDto.setKyaSex(kyaSex);
		}
		//生年月日
		if (!GrStr.isBlank(kyaBirthday)) {
			kokyakuDto.setKyaBirthday(GrDate.strToDate2(kyaBirthday));
		}

		//####### 所属店舗
		KokyakuOfficeMappingDto kokyakuOfficeMappingDto = new KokyakuOfficeMappingDto();
		// 会社コード
		kokyakuOfficeMappingDto.setCompanyCd(this.companyCd);
		// 店舗コード
		kokyakuOfficeMappingDto.setOfficeCd(this.officeCd);


		//###### 顧客 他社レセコン連携DTO
		KokyakuRezeptDto kokyakuRezeptDto = null;
		//顧客編集中ならcsvに出力するだけなので空のDTO
		if (editFlg) {
			kokyakuRezeptDto = new KokyakuRezeptDto();

		//編集中で無いのでDBに登録する用のDTO
		} else {

			//顧客未登録（レセコン→PKに顧客連携されて無い場合）
			if (kokyakuCd != 0) {
				kokyakuRezeptDto = this.kokyakuRezeptDao.selectByKokyakuCd(this.companyCd, kokyakuCd);
			}
			if (kokyakuRezeptDto == null) {
				//レセコンからの起動なら、念のためレセコン患者番号でも検索してみる
				if ("0".equals(this.exeKbn) && outsideRezeptKokyakuCd != null) {
					kokyakuRezeptDto = this.kokyakuRezeptDao.selectByOutsideRezeptKokyakuCd(this.companyCd, outsideRezeptKokyakuCd);
				}
				if (kokyakuRezeptDto == null) {
					kokyakuRezeptDto = new KokyakuRezeptDto();
					kokyakuRezeptDto.setCompanyCd(this.companyCd);
				}
			}
		}

		//顧客連携キー
		if (GrStr.isBlank(kokyakuRezeptDto.getRezeptLinkKey()) && !GrStr.isBlank(rezeptLinkKey)) {
			kokyakuRezeptDto.setRezeptLinkKey(rezeptLinkKey);
		}
		//レセコン患者識別コード
		if (GrStr.isBlank(kokyakuRezeptDto.getOutsideRezeptKokyakuCd()) && !GrStr.isBlank(outsideRezeptKokyakuCd)) {
			kokyakuRezeptDto.setOutsideRezeptKokyakuCd(outsideRezeptKokyakuCd);
		}
		//保険者情報の有無
		kokyakuRezeptDto.setInsuranceFlg(true);
		//保険者番号
		if (!GrStr.isBlank(insuranceNumber)) {
			kokyakuRezeptDto.setInsuranceNumber(insuranceNumber);
			//保険者名
			kokyakuRezeptDto.setInsuranceName(insuranceName);
			//保険者種別
			kokyakuRezeptDto.setInsuranceType(insuranceType);
		} else {
			kokyakuRezeptDto.setInsuranceNumber(null);
			kokyakuRezeptDto.setInsuranceName(null);
			kokyakuRezeptDto.setInsuranceType(null);
		}


		//記号（暗号化した値で保存される）
		if (!GrStr.isBlank(insSymbol)) {
			kokyakuRezeptDto.setInsSymbol(insSymbol);
		} else {
			kokyakuRezeptDto.setInsSymbol(null);
		}
		//番号（暗号化した値で保存される）
		if (!GrStr.isBlank(insNumber)) {
			kokyakuRezeptDto.setInsNumber(insNumber);
		} else {
			kokyakuRezeptDto.setInsNumber(null);
		}
		//資格取得日
		if (!GrStr.isBlank(licenseDate)) {
			kokyakuRezeptDto.setLicenseDate(GrDate.strToTimestamp(licenseDate, "yyyy/MM/dd"));
		} else {
			kokyakuRezeptDto.setLicenseDate(null);
		}
		//期限
		if (!GrStr.isBlank(licenseLimitDate)) {
			kokyakuRezeptDto.setLicenseLimitDate(GrDate.strToTimestamp(licenseLimitDate, "yyyy/MM/dd"));
		} else {
			kokyakuRezeptDto.setLicenseLimitDate(null);
		}
		//続柄
		if (!GrStr.isBlank(relationshipKbn)) {
			kokyakuRezeptDto.setRelationshipKbn(relationshipKbn);
		} else {
			kokyakuRezeptDto.setRelationshipKbn(null);
		}
		//負担割合
		if (!GrStr.isBlank(burdenRatioKbn)) {
			kokyakuRezeptDto.setBurdenRatioKbn(burdenRatioKbn);
		} else {
			kokyakuRezeptDto.setBurdenRatioKbn(null);
		}
		//--- 被保険者・世帯主
		//名前（姓）
		if (!GrStr.isBlank(insuredNameSei)) {
			kokyakuRezeptDto.setInsuredNameSei(GrStr.headStrings(insuredNameSei, 50));
		}
		//名前（名）
		if (!GrStr.isBlank(insuredNameMei)) {
			kokyakuRezeptDto.setInsuredNameMei(GrStr.headStrings(insuredNameMei, 50));
		}
		//都道府県、住所１があれば更新前の値を上書き
		if (!GrStr.isBlank(insuredAddCd) || !GrStr.isBlank(insuredAddress1)) {
			kokyakuRezeptDto.setInsuredAddCd(null);
			kokyakuRezeptDto.setInsuredAddress1(null);
			kokyakuRezeptDto.setInsuredAddress2(null);
			kokyakuRezeptDto.setInsuredAddress3(null);
			kokyakuRezeptDto.setInsuredPostNo(null);
		}
		//都道府県コード
		if (!GrStr.isBlank(insuredAddCd)) {
			kokyakuRezeptDto.setInsuredAddCd(insuredAddCd);
		}
		//住所１
		if (!GrStr.isBlank(insuredAddress1)) {
			kokyakuRezeptDto.setInsuredAddress1(GrStr.headStrings(insuredAddress1, 100));
		}
		//住所２
		if (!GrStr.isBlank(insuredAddress2)) {
			kokyakuRezeptDto.setInsuredAddress2(GrStr.headStrings(insuredAddress2, 100));
		}
		//住所３
		if (!GrStr.isBlank(insuredAddress3)) {
			kokyakuRezeptDto.setInsuredAddress3(GrStr.headStrings(insuredAddress3, 100));
		}
		//郵便番号
		if (!GrStr.isBlank(insuredPostNo)) {
			kokyakuRezeptDto.setInsuredPostNo(insuredPostNo);
		}

		//続柄が本人
		if ("1".equals(kokyakuRezeptDto.getRelationshipKbn())) {
			//患者名（姓）が無くて被保険者名（姓）がある
			if (GrStr.isBlank(kokyakuDto.getKyaNameSei()) && !GrStr.isBlank(kokyakuRezeptDto.getInsuredNameSei())) {
				kokyakuDto.setKyaNameSei(kokyakuRezeptDto.getInsuredNameSei());
			//患者名（姓）があって被保険者名名（姓）が無い
			} else if (!GrStr.isBlank(kokyakuDto.getKyaNameSei()) && GrStr.isBlank(kokyakuRezeptDto.getInsuredNameSei())) {
				kokyakuRezeptDto.setInsuredNameSei(kokyakuDto.getKyaNameSei());
			}

			//患者名（名）が無くて被保険者名（名）がある
			if (GrStr.isBlank(kokyakuDto.getKyaNameMei()) && !GrStr.isBlank(kokyakuRezeptDto.getInsuredNameMei())) {
				kokyakuDto.setKyaNameMei(kokyakuRezeptDto.getInsuredNameMei());
			//患者名名（名）があって被保険者名名（名）が無い
			} else if (!GrStr.isBlank(kokyakuDto.getKyaNameMei()) && GrStr.isBlank(kokyakuRezeptDto.getInsuredNameMei())) {
				kokyakuRezeptDto.setInsuredNameMei(kokyakuDto.getKyaNameMei());
			}

			kyaName = this.getName(kokyakuDto.getKyaNameSei(), kokyakuDto.getKyaNameMei());
			if (!GrStr.isBlank(kyaName)) {
				kokyakuDto.setKyaName(GrStr.headStrings(kyaName, 100));
			}

			//被保険者フリガナ
			if (!GrStr.isBlank(kokyakuDto.getKyaFurigana())) {
				kokyakuRezeptDto.setInsuredNameKana(kokyakuDto.getKyaFurigana());
			}

			//被保険者性別
			//患者の性別があって、被保険者の性別が無い
			if (!GrStr.isBlank(kokyakuDto.getKyaSex()) && GrStr.isBlank(kokyakuRezeptDto.getInsuredGenderKbn())) {
				kokyakuRezeptDto.setInsuredGenderKbn(kokyakuDto.getKyaSex());
			}

			//被保険者の都道府県、住所１があれば患者の住所を上書き
			if (!GrStr.isBlank(kokyakuRezeptDto.getInsuredAddCd()) || !GrStr.isBlank(kokyakuRezeptDto.getInsuredAddress1())) {
				kokyakuDto.setKyaAddCd(kokyakuRezeptDto.getInsuredAddCd());
				kokyakuDto.setKyaAddress1(kokyakuRezeptDto.getInsuredAddress1());
				kokyakuDto.setKyaAddress2(kokyakuRezeptDto.getInsuredAddress2());
				kokyakuDto.setKyaAddress3(kokyakuRezeptDto.getInsuredAddress3());
				kokyakuDto.setKyaPostNo1(kokyakuRezeptDto.getInsuredPostNo());
			}
		}

		//患者氏名が無い場合
		if (GrStr.isBlank(kokyakuDto.getKyaNameSei())) {
			kokyakuDto.setKyaNameSei("新規フリー１");
		}
		if (GrStr.isBlank(kokyakuDto.getKyaName())) {
			kokyakuDto.setKyaName("新規フリー１");
		}
		if (GrStr.isBlank(kokyakuDto.getKyaFurigana())) {
			kokyakuDto.setKyaFurigana("シンキフリーイチ");
		}
		//患者性別が無い場合
		if (GrStr.isBlank(kokyakuDto.getKyaSex())) {
			//デフォルト男性
			kokyakuDto.setKyaSex(HmConst.SEX_MAN);
		}


		//保険証の切替（1：切替、0：切替でない）
		if ("1".equals(insSwitching)) {
			kokyakuRezeptDto.setInsuranceSwitchFlg(true);
			//前回保険証切替指示日を更新
			kokyakuRezeptDto.setInsuranceSwitchLastTime(GrDate.getSysTimestamp());
		} else {
			kokyakuRezeptDto.setInsuranceSwitchFlg(false);
		}

		//######## 顧客編集中で無ければDB登録 ########
		if (!editFlg) {
			try {

				Timestamp timestamp = GrDate.getSysTimestamp();

				//顧客登録
				if (kokyakuDto.getKokyakuCd() == null) {
					kokyakuDto.setKyaKbn(HmConst.KYA_KBN_KOJIN);
					kokyakuDto.setMgFlg(false);
					kokyakuDto.setAfmailFlg(false);
					kokyakuDto.setNlmailFlg(false);
					kokyakuDto.setEnqFlg(false);
					kokyakuDto.setKyaBsyoDmFlg(false);
					kokyakuDto.setKyaYakusyokuDmFlg(false);
					kokyakuDto.setKyaKinmuSakiDmFlg(false);
					kokyakuDto.setKyaKaiinNo(this.kokyakuLogic.createKaiinNo());
					kokyakuDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
					kokyakuDto.setRegDate(timestamp);
					kokyakuDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
					kokyakuDto.setTimestamp(timestamp);
					this.kokyakuDao.insert(kokyakuDto);
					kokyakuCd = this.kokyakuDao.getCurrvalKokyakuCdSeq();
					kokyakuDto.setKokyakuCd(kokyakuCd);

				//顧客更新
				} else {
					kokyakuDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
					kokyakuDto.setTimestamp(GrDate.getSysTimestamp());
					this.kokyakuDao.updateRezeptColumn(kokyakuDto);
				}

				//保険者情報登録
				if (kokyakuRezeptDto.getKokyakuCd() == null) {
					kokyakuRezeptDto.setKokyakuCd(kokyakuCd);
					kokyakuRezeptDto.setMedicalDate(GrDate.rdownTimestamp(timestamp, "HOUR"));
					kokyakuRezeptDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
					kokyakuRezeptDto.setRegDate(timestamp);
					kokyakuRezeptDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
					kokyakuRezeptDto.setTimestamp(timestamp);
					kokyakuRezeptDto.setRezeptLinkKey(this.outsideRezeptLinkKey+"-"+kokyakuCd);
					this.kokyakuRezeptDao.insert(kokyakuRezeptDto);

				//保険者情報更新
				} else {
					kokyakuRezeptDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
					kokyakuRezeptDto.setTimestamp(timestamp);
					this.kokyakuRezeptDao.updateNoExclusion(kokyakuRezeptDto);

				}

				//所属店舗が無ければ登録
				KokyakuOfficeMappingDto chKokyakuOfficeMappingDto = this.kokyakuOfficeMappingDao.selectByKey(this.companyCd, this.officeCd, kokyakuCd);
				if (chKokyakuOfficeMappingDto == null) {
					// 顧客コード
					kokyakuOfficeMappingDto.setKokyakuCd(kokyakuCd);
					kokyakuOfficeMappingDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
					kokyakuOfficeMappingDto.setRegDate(timestamp);
					kokyakuOfficeMappingDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
					kokyakuOfficeMappingDto.setTimestamp(timestamp);
					this.kokyakuOfficeMappingDao.insert(kokyakuOfficeMappingDto);
				}
				chKokyakuOfficeMappingDto = null;

				//OCR更新日時
				this.kokyakuRezeptDao.updateOcrUpdDate(kokyakuRezeptDto);

			}catch (Exception e) {
				List<Object> ol = this.createRezeptLinkCsvErrDto(errFileName, linkId, branchNumber, e.getMessage(), rowNum, outsideRezeptKokyakuCd, errMemo);
				branchNumber = (Integer)ol.get(0);
				errList.add((RezeptLinkCsvErrDto)ol.get(1));
			}
		}

		//csvファイル出力で使用するため連携IDを保持
		kokyakuRezeptDto.setLinkId(linkId);

		//CSV連携 操作区分
		kokyakuRezeptDto.setCsvOpeKbn("U");

		List<Object> ol = new ArrayList<Object>();
		ol.add(kokyakuDto);
		ol.add(kokyakuRezeptDto);
		ol.add(errList);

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
		rezeptLinkCsvErrDto.setFileKbn(this.rezeptLinkCsvErrDto_fileKbn);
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
	 * タスク初期処理 ※トランザクション
	 *
	 * @return true : 正常 false :
	 *         タスクキャンセル（配信データなしまたは削除フラグ=trueまたは配信ステータス論理エラーのため）
	 * @throws IOException
	 */
	public boolean initProc(int companyCd, int officeCd,
			String outsideRezeptLinkKey, String outsideRezeptCsvDir, String outsideRezeptCsvPass, String workDir, String zipFileName, String exeKbn, String outsideRezeptCd) throws IOException {

		// タスクパラメータの会社コードを設定
		this.companyCd = companyCd;
		// タスクパラメータの店舗コードを設定
		this.officeCd = officeCd;


		//他社連携レセコン 会社識別子
		this.outsideRezeptLinkKey = outsideRezeptLinkKey;

		//他社レセコン連携 会社、店舗の識別子（csv格納フォルダ名）
		this.outsideRezeptCsvDir = outsideRezeptCsvDir;

		//他社レセコン連携 csvZIPパスワード
		this.outsideRezeptCsvPass = outsideRezeptCsvPass;

		//作業フォルダ
		this.OUTSIDE_REZEPT_DATA_ROOTDIR = workDir;

		//起動元区分
		this.exeKbn = exeKbn;

		//レセコン機種
		this.outsideRezeptCd = outsideRezeptCd;

		//ファイル区分
		if ("1".equals(exeKbn)) {
			this.rezeptLinkCsvErrDto_fileKbn = 2;
		} else if ("0".equals(exeKbn)) {
			this.rezeptLinkCsvErrDto_fileKbn = 3;
		}

		//zipファイル名
		this.zipFileName = zipFileName;

		//保険 続柄
		this.relationshipKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_RELATIONSHIP_KBN);
		//保険 負担割合
		this.burdenRatioKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_BURDEN_RATIO_KBN);


		//管理レコード登録
		boolean ret = this.regRezeptImportKokyakuCsv(this.zipFileName);
		if (!ret) {
			logger.info("[executeTask]他社レセコン連携 OCR顧客取り込み 管理レコード登録済み 初期化（通常はありえない。サーバが落ちて処理が中断したとか？）" + this.zipFileName + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			this.updRezeptImportKokyakuCsv(this.zipFileName, 0, 0, 0, "", "", 0, this.dtaskId, null, null);
		}

		return true;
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

		//POSでの呼び出しならエラーファイルを作らない
		if ("1".equals(this.exeKbn)) {
			return;
		}
		try {
			String tmpDirName = this.OUTSIDE_REZEPT_DATA_ROOTDIR + File.separator + this.outsideRezeptCsvDir + File.separator + "pk"+ File.separator + "tmp";
			String dirOutName = this.OUTSIDE_REZEPT_DATA_ROOTDIR + File.separator + this.outsideRezeptCsvDir + File.separator + "ocr" + File.separator + "rezept" + File.separator + "customers_err";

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

			logger.info("[createErrCSVFile]他社レセコン連携 OCR顧客取り込み エラーcsv出力エラー[会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			logger.info("[createErrCSVFile] " + e.getMessage());
		}
	}

	/**
	 * OCR取込変換ファイルの出力
	 * フォーマットはcsv顧客連携と同じ
	 *
	 * @param kokyakuDto
	 * @param kokyakuRezeptDto
	 * @param editPkKokyakuCd
	 * @param editOutsideRezeptKokyakuCd
	 * @throws IOException
	 */
	public void createOcrCSVFile(KokyakuDto kokyakuDto, KokyakuRezeptDto kokyakuRezeptDto, String editPkKokyakuCd, String editOutsideRezeptKokyakuCd) throws IOException {

		//作業ディレクトリ
		String execDir = "";
		//ファイル名（拡張子無し）
		String csvFileName = "";

		//POS起動
		if ("1".equals(this.exeKbn)) {
			execDir = "pk";
			csvFileName = editPkKokyakuCd;
		//レセコン起動
		} else {
			execDir = "rezept";
			csvFileName = editOutsideRezeptKokyakuCd;
		}

		try {
			String tmpDirName = this.OUTSIDE_REZEPT_DATA_ROOTDIR + File.separator + this.outsideRezeptCsvDir + File.separator + "pk"+ File.separator + "tmp";
			String dirOutName = OUTSIDE_REZEPT_DATA_ROOTDIR + File.separator + this.outsideRezeptCsvDir + File.separator + execDir + File.separator + "ocr_data";

			//テンポラリファイル名
			String tmpFileName = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyyMMddHHmmssSSS") + "-" + GrStr.makeRandomString(4) + ".csv";
			// エクスポートCSVファイルライターの生成
			CSVWriter csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(tmpDirName + File.separator + tmpFileName + ".csv"), ENC ), ',');
			List<String> oneLineData = null;

			try {


				//顧客連携キー
				kokyakuRezeptDto.setRezeptLinkKey("0");
				//PK顧客識別コード
				kokyakuRezeptDto.setKokyakuCd(0);
				//レセコン患者識別コード
				kokyakuRezeptDto.setOutsideRezeptKokyakuCd("0");

				// CSV出力
				oneLineData = this.outsideKokyakuRezeptLinkLogic.dtoToOneLineData("", "", kokyakuDto, kokyakuRezeptDto);
				csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );
				oneLineData.clear();

			} finally {
				if( null != csvWriter ) {
					csvWriter.close();	//エクスポートCSVファイルのクローズ
				}
			}

			csvWriter = null;
			oneLineData = null;

			//zipファイル作成
			//ファイル名を顧客（患者）コードに変更
			GrFile.del(tmpDirName + File.separator + csvFileName + ".csv");
			GrFile.rename(tmpDirName + File.separator + tmpFileName + ".csv", tmpDirName + File.separator + csvFileName + ".csv");
			//csvをzip
			List<String> srcFileNames = new ArrayList<String>();
			srcFileNames.add(tmpDirName + File.separator + csvFileName + ".csv");
			GrPasswordZip.zip(tmpDirName + File.separator + csvFileName + ".zip", srcFileNames, this.outsideRezeptCsvPass);
			//圧縮前csvを削除
			GrFile.del(tmpDirName + File.separator + csvFileName + ".csv");

			//zipをテンポラリから本番フォルダへ移動
			GrFile.del(dirOutName + File.separator + csvFileName + ".zip");
			GrFile.moveFile(tmpDirName + File.separator + csvFileName + ".zip", dirOutName + File.separator + csvFileName + ".zip");

		} catch (Exception e) {

			logger.error("[createRezeptLinkKeyCSVFile]他社レセコン連携 OCR取込変換ファイルの出力エラー[会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			logger.error("[createRezeptLinkKeyCSVFile] " + e.getMessage());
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
}
