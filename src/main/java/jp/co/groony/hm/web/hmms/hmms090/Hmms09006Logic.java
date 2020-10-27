/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms090;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.OcrKokyakuEditTermDao;
import jp.co.groony.hm.dao.OcrTmpCdToKokyakuCdDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.OcrTmpCdToKokyakuCdDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.OutsideKokyakuRezeptLinkLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;



/**
 * 他社レセコン連携
 * レセコン→PKへの顧客連携
 *
 * これはレセコン用（POSはs2axis2の[insertKokyakuRezept()、updateKokyakuRezept()、cancelKokyakuRezept()]でやってる）
 * ocrKbn=1なら、[OCR顧客編集中]のレコードを削除
 * operationKbn=1なら、[OCR仮顧客紐付けコード]を登録
 *
 */
public class Hmms09006Logic extends Hmms090Logic {


	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms09006Logic.class);

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* メンバ変数（Logic）							*/
/*----------------------------------------------*/

	/**
	 * 他社レセコン csv顧客連携ロジック
	 */
	public OutsideKokyakuRezeptLinkLogic outsideKokyakuRezeptLinkLogic;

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
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

 	/**
 	 * OCR顧客の後処理
 	 *
	 * 新規登録顧客なら仮コードと顧客コードの紐付けレコードを作成
     * 顧客編集中レコード、QR取込ファイルを削除
 	 *
 	 * @param companyCd
 	 * @param officeCd
 	 * @param exeKbn
 	 * @param tmpCd
 	 * @param editPkKokyakuCd
 	 * @param outsideRezeptKokyakuCd
 	 * @param rezeptLinkKey
 	 * @return
 	 * @throws IOException
 	 */
	public void ocrEndPost(Integer companyCd, Integer officeCd,
			String exeKbn, String tmpCd, String editPkKokyakuCd, String outsideRezeptKokyakuCd, String rezeptLinkKey) throws IOException {

		//新規登録なら[OCR仮顧客紐付けコード]を登録
		if (!"-1".equals(tmpCd) && outsideRezeptKokyakuCd != null) {

			Timestamp timestamp = GrDate.getSysTimestamp();

			OcrTmpCdToKokyakuCdDto ocrTmpCdToKokyakuCdDto = this.ocrTmpCdToKokyakuCdDao.selectById(companyCd, officeCd, exeKbn, tmpCd);
			if (ocrTmpCdToKokyakuCdDto == null) {

				ocrTmpCdToKokyakuCdDto = new OcrTmpCdToKokyakuCdDto();

				//会社コード
				ocrTmpCdToKokyakuCdDto.setCompanyCd(companyCd);
				//店舗コード
				ocrTmpCdToKokyakuCdDto.setOfficeCd(officeCd);
				//起動区分
				ocrTmpCdToKokyakuCdDto.setExeKbn(exeKbn);
				//仮コード
				ocrTmpCdToKokyakuCdDto.setTmpCd(tmpCd);
				//PK顧客コード
				ocrTmpCdToKokyakuCdDto.setKokyakuCd(null);
				//レセコン患者識別コード
				ocrTmpCdToKokyakuCdDto.setOutsideRezeptKokyakuCd(outsideRezeptKokyakuCd);
				//顧客連携キー
				ocrTmpCdToKokyakuCdDto.setRezeptLinkKey(rezeptLinkKey);
				ocrTmpCdToKokyakuCdDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
				ocrTmpCdToKokyakuCdDto.setRegDate(timestamp);
				ocrTmpCdToKokyakuCdDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
				ocrTmpCdToKokyakuCdDto.setTimestamp(timestamp);

				this.ocrTmpCdToKokyakuCdDao.insert(ocrTmpCdToKokyakuCdDto);

			} else {

				this.ocrTmpCdToKokyakuCdDao.updateRealCode(companyCd, officeCd, exeKbn, tmpCd, null, outsideRezeptKokyakuCd, rezeptLinkKey, HmConst.WEB_SYSTEM_USERID);
			}
		}

		//編集中患者番号
		String editOutsideRezeptKokyakuCd = null;
		if (!"-1".equals(tmpCd)) {
			editOutsideRezeptKokyakuCd = tmpCd;
		} else {
			editOutsideRezeptKokyakuCd = outsideRezeptKokyakuCd;
		}

		//[OCR顧客編集中]のレコードを削除
		this.ocrKokyakuEditTermDao.deleteById(companyCd, officeCd, exeKbn, editPkKokyakuCd, editOutsideRezeptKokyakuCd);


		//OCRでの取込ファイルを削除
		//ファイル名
		String zipFile = editOutsideRezeptKokyakuCd + ".zip";

		//他社連携レセコン種別
		String outsideRezeptCd = "";
		CompanyDto companyDto = this.companyDao.selectById(companyCd);
		if (companyDto != null) {
			outsideRezeptCd = companyDto.getOutsideRezeptCd();
		}
		companyDto = null;


		//他社レセコン連携 会社、店舗の識別子（csv格納フォルダ名）
		String outsideRezeptCsvDir = "";
		OfficeDto officeDto = this.officeDao.selectById(officeCd);
		if (officeDto != null) {
			outsideRezeptCsvDir = officeDto.getOutsideRezeptCsvDir();
		}
		officeDto = null;

		//作業フォルダパス
		String workDir = this.outsideKokyakuRezeptLinkLogic.getOutsideRezeptCsvFolder(outsideRezeptCd);
		if (!GrStr.isBlank(workDir) && !GrStr.isBlank(outsideRezeptCsvDir)) {
			String zipPath = workDir + File.separator + outsideRezeptCsvDir + File.separator + "rezept"+ File.separator + "ocr_data" + File.separator + zipFile;
			GrFile.del(zipPath);
		}
	}

	/**
	 * csv顧客連携
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param zipFileName
	 * @return
	 * @throws IOException
	 */
	public boolean kokyakuRezeptLink(int companyCd, int officeCd, String zipFileName) throws IOException {

		//他社連携レセコン種別
		String outsideRezeptCd = "";
		String outsideRezeptLinkKey = "";
		CompanyDto companyDto = this.companyDao.selectById(companyCd);
		if (companyDto != null) {
			outsideRezeptCd = companyDto.getOutsideRezeptCd();
			outsideRezeptLinkKey = companyDto.getOutsideRezeptLinkKey();
		}
		companyDto = null;

		//他社レセコン連携 会社、店舗の識別子（csv格納フォルダ名）
		String outsideRezeptCsvDir = "";
		//他社レセコン連携 csvZIPパスワード
		String outsideRezeptCsvPass = "";
		OfficeDto officeDto = this.officeDao.selectById(officeCd);
		if (officeDto != null) {
			outsideRezeptCsvDir = officeDto.getOutsideRezeptCsvDir();
			outsideRezeptCsvPass = officeDto.getOutsideRezeptCsvPass();
		}
		officeDto = null;

		//作業フォルダ
		String OUTSIDE_REZEPT_DATA_ROOTDIR = "";
		if (!GrStr.isBlank(outsideRezeptCd)) {
			OUTSIDE_REZEPT_DATA_ROOTDIR = this.outsideKokyakuRezeptLinkLogic.getOutsideRezeptCsvFolder(outsideRezeptCd);
		} else {
			logger.error("レセコン契約無し  [会社コード=" + companyCd + " 店舗コード=" + officeCd + "]");
			return false;
		}

		//ダミーのタスクID
		Integer dtaskId = null;


		//タスクパラメータの会社コードを設定
		this.outsideKokyakuRezeptLinkLogic.setCompanyCd(companyCd);

		//タスクパラメータの店舗コードを設定
		this.outsideKokyakuRezeptLinkLogic.setOfficeCd(officeCd);

		//他社連携レセコン 会社識別子
		this.outsideKokyakuRezeptLinkLogic.setOutsideRezeptLinkKey(outsideRezeptLinkKey);

		//他社レセコン連携 会社、店舗の識別子（csv格納フォルダ名）
		this.outsideKokyakuRezeptLinkLogic.setOutsideRezeptCsvDir(outsideRezeptCsvDir);

		//他社レセコン連携 csvZIPパスワード
		this.outsideKokyakuRezeptLinkLogic.setOutsideRezeptCsvPass(outsideRezeptCsvPass);

		//作業フォルダ
		this.outsideKokyakuRezeptLinkLogic.setOUTSIDE_REZEPT_DATA_ROOTDIR(OUTSIDE_REZEPT_DATA_ROOTDIR);

		//ダミーのタスクID
		this.outsideKokyakuRezeptLinkLogic.setDtaskId(dtaskId);

		//携帯メールドメイン メールアドレス区分の取得用
		this.outsideKokyakuRezeptLinkLogic.setMailDomainList(this.hanyouMastDao.selectByHanyouCd(HmConst.HCD_MOBILE_MAIL));


		//管理レコード登録
		boolean ret = this.outsideKokyakuRezeptLinkLogic.regRezeptImportKokyakuCsv(zipFileName);
		if (!ret) {
			logger.info("[executeTask]他社レセコン連携 OCR顧客取り込み 管理レコード登録済み 初期化（通常はありえない。サーバが落ちて処理が中断したとか？）" + zipFileName + " [会社コード=" + companyCd + " 店舗コード=" + officeCd + "]");
			this.outsideKokyakuRezeptLinkLogic.updRezeptImportKokyakuCsv(zipFileName, 0, 0, 0, "", "", 0, dtaskId, null, null);
		}

		//顧客取込
		boolean status = this.outsideKokyakuRezeptLinkLogic.regKokyakuByZIP(zipFileName, 4);
		if (status) {
			//管理レコードからエラーを確認
			int cnt = this.outsideKokyakuRezeptLinkLogic.getErrorCount(companyCd, officeCd, zipFileName);
			if (cnt > 0) {
				status = false;
			}
		}
		//エラーが無ければ、管理レコードを削除
		this.outsideKokyakuRezeptLinkLogic.delNoErrRezeptImportKokyakuCsv(companyCd, officeCd, zipFileName);

		return status;
	}

	/**
	 * 処理した顧客の顧客連携キー
	 * @return
	 */
	public String getRezeptLinkKey() {
		return this.outsideKokyakuRezeptLinkLogic.getRezeptLinkKey_csvLine2db();
	}


}
