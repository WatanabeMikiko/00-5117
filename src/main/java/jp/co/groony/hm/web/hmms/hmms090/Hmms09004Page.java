/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms090;

import java.io.File;

import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;

/**
 * 他社レセコン連携
 * OCR csv連携ファイルの取込
 *
 * パラメータ：
 * companyCd 会社コード
 * officeCd 店舗コード
 * exeKbn 起動元区分
 * zipFile zipファイル名（OCRで作成したファイル）
 * sendKbn（未使用） 保険証の取込後すぐに登録する場合：0、画像を保存して後から登録する場合：1
 *
 *
 * 戻り：
 * 成功 0
 * 失敗 -1
 *
 */
public class Hmms09004Page extends Hmms090Page {

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms09004Page.class);

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms09004Logic hmms09004Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms09004Page> prerender() throws Exception {

		boolean state = false;

		try{

			//会社コード
			String p_companyCd = this.request.getParameter( "companyCd" );
			int companyCd = 0;
			if (!GrStr.isBlank(p_companyCd)) {

				if (!this.isInteger(p_companyCd)) {
					this.errWrite("-1", "パラメータ：会社コード不正 " + p_companyCd);
					return null;
				}
			} else {
				this.errWrite("-1", "パラメータ：会社コード無し");
				return null;
			}
			companyCd = Integer.parseInt(p_companyCd);

			//店舗コード
			String p_officeCd = this.request.getParameter( "officeCd" );
			int officeCd = 0;
			if (!GrStr.isBlank(p_officeCd)) {

				if (!this.isInteger(p_officeCd)) {
					this.errWrite("-1", "パラメータ：店舗コード不正 " + p_officeCd + " (会社コード：" + companyCd + ")");
					return null;
				}
			} else {
				this.errWrite("-1", "パラメータ：店舗コード無し" + " (会社コード：" + companyCd + ")");
				return null;
			}
			officeCd = Integer.parseInt(p_officeCd);

			//起動元区分
			String exeKbn = this.request.getParameter( "exeKbn" );
			String exeDir = "";
			if (!GrStr.isBlank(exeKbn)) {

				if (!("1".equals(exeKbn) || "0".equals(exeKbn))) {
					this.errWrite("-1", "パラメータ：起動元区分不正 " + exeKbn + " (会社コード：" + companyCd + " 店舗コード：" + officeCd + ")");
					return null;
				}
				//データ格納フォルダ
				if ("1".equals(exeKbn)) {
					exeDir = "pk";
				} else {
					exeDir = "rezept";
				}
			} else {

				this.errWrite("-1", "パラメータ：起動元区分無し" + " (会社コード：" + companyCd + " 店舗コード：" + officeCd + ")");
				return null;
			}


			//他社連携レセコン種別
			String outsideRezeptCd = "";
			String outsideRezeptLinkKey = "";
			CompanyDto companyDto = this.hmms09004Logic.getCompanyDto(companyCd);
			if (companyDto != null) {
				outsideRezeptCd = companyDto.getOutsideRezeptCd();
				outsideRezeptLinkKey = companyDto.getOutsideRezeptLinkKey();
			} else {

				this.errWrite("-1", "会社無し" + " (会社コード：" + companyCd + ")");
				return null;
			}
			companyDto = null;

			if (GrStr.isBlank(outsideRezeptCd)) {
				this.errWrite("-1", "レセコン連携の契約無し" + " (会社コード：" + companyCd + ")");
				return null;
			}

			//他社レセコン連携 会社、店舗の識別子（csv格納フォルダ名）
			String outsideRezeptCsvDir = "";
			//他社レセコン連携 csvZIPパスワード
			String outsideRezeptCsvPass = "";
			OfficeDto officeDto = this.hmms09004Logic.getOfficeDto(officeCd);
			if (officeDto != null) {
				outsideRezeptCsvDir = officeDto.getOutsideRezeptCsvDir();
				outsideRezeptCsvPass = officeDto.getOutsideRezeptCsvPass();
			} else {

				this.errWrite("-1", "店舗無し" + " (会社コード：" + companyCd + " 店舗コード：" + officeCd + ")");
				return null;
			}
			officeDto = null;

			//作業フォルダパス
			String workDir = this.hmms09004Logic.getOutsideRezeptCsvFolder(outsideRezeptCd);
			//zipファイル名
			String zipFile = this.request.getParameter( "zipFile" );
			if (!GrStr.isBlank(zipFile)) {

				String zipPath = workDir + File.separator + outsideRezeptCsvDir + File.separator + "ocr"+ File.separator + exeDir+ File.separator + "customers" + File.separator + zipFile;
				if (!GrFile.isExistFile(zipPath)) {
					this.errWrite("-1", "パラメータ：zipファイルが存在しない " + zipPath + " (会社コード：" + companyCd + " 店舗コード：" + officeCd + ")");
					return null;
				}

				File file = new File(zipPath);
				//zipファイルか否か
				if (!GrFile.isParamExtensionFile(file, "[zZ][iI][pP]")) {
					this.errWrite("-1", "パラメータ：zipファイル名 拡張子がzipでない " + zipFile + " (会社コード：" + companyCd + " 店舗コード：" + officeCd + ")");
					return null;
				}

			} else {

				this.errWrite("-1", "パラメータ：zipファイル名無し" + " (会社コード：" + companyCd + " 店舗コード：" + officeCd + ")");
				return null;
			}

			//初期化
			this.hmms09004Logic.initProc(companyCd, officeCd, outsideRezeptLinkKey, outsideRezeptCsvDir, outsideRezeptCsvPass, workDir, zipFile, exeKbn, outsideRezeptCd);

			//zip取込
			state = this.hmms09004Logic.regKokyakuByZIP();

			//エラーが無ければ、管理レコードを削除
			this.hmms09004Logic.delNoErrRezeptImportKokyakuCsv(companyCd, officeCd, zipFile);

		}catch(Exception e){
			logger.error(this.getParameterLog(), e);

			//JSONデータ出力
			this.responseWrite("-1");
			//レスポンス出力が完了したことを通知
			this.responseComplete();
			return null;
		}

		if (state){

			//JSONデータ出力
			this.responseWrite("0");
		} else {

			//JSONデータ出力
			this.responseWrite("-1");
		}

		//レスポンス出力が完了したことを通知
		this.responseComplete();

		return null;
	}

	/**
	 * エラー設定
	 *
	 * @param errCode
	 * @param errMsg
	 * @throws Exception
	 */
	private void errWrite(String errCode, String errMsg) throws Exception {

		//JSONデータ出力
		this.responseWrite(errCode);

		//レスポンス出力が完了したことを通知
		this.responseComplete();

		//レセコン連携ログ
		logger.error(errMsg);
	}

	/**
	 * 整数パラメタチェック
	 */
	private boolean isInteger(String num) {

		if (num == null || num.length() == 0) {
			return false;
		} else {
			try {
				int n = Integer.parseInt(num);
				if (n > 0) {
					return true;
				} else {
					return false;
				}
			} catch (NumberFormatException e) {
				return false;
			}
		}

	}

}
