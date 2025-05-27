/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Timestamp;

import javax.faces.context.FacesContext;

import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.helper.DownloadHelper;
import jp.co.groony.hm.logic.CompanyLogic;
import jp.co.groony.util.GrStr;

/**
 * 問診票エクスポート
 */
public class Hmma017E1Page extends Hmma017Page {

	/**
	 * 画面ロジック
	 */
	public transient Hmma017E1Logic hmma017E1Logic;

	/**
	 * アプリ利用会社共通ロジック
	 */
	public transient CompanyLogic companyLogic;

	/**
	 * エクスポート日時
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd HH:mm")
	public Timestamp exportDatetime;

	/**
	 * プログレスバー表示フラグ
	 */
	@PageScope
	public boolean expProgressDspFlg;
	/**
	 * 最終エクスポートファイル名
	 */
	public String exportFileName;
	/**
	 * 処理ステータス名称
	 */
	@PageScope
	public String exportStatusName;
	/**
	 * エクスポート処理結果
	 */
	@PageScope
	public String exportResult;

	/**
	 * メール画像アップロード有無（ロード後ページ内移動用フラグ）
	 */
	@PageScope
	public boolean OffsetTop = false;

	/**
	 * エクスポート開始日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/M/d")
	public Timestamp exportFromDate;

	/**
	 * エクスポート最終日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/M/d")
	public Timestamp exportToDate;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma017E1";

	private FacesContext facesContext;

	private DownloadHelper downloadHelper;

	public Class<?> initialize() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// エクスポートボタン押下時のスクロール先フラグOFF
		this.OffsetTop = false;

		// 画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return
	 */
	public Class<?> prerender() throws IOException {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		// レイアウト情報設定
		this.setInfoForLayout();

		// 会社情報取得
		CompanyDto coDto = this.hmKokyakuDataIOLogic.selectKokyakuDataTransitionIsa(this.hansokuUserDto.getCompanyCd());

		// 画面表示項目を設定
		this.exportStatusName = coDto.getKokyakuExportStatusName();
		this.exportDatetime = coDto.getIsaExportDatetime();
		this.exportResult = coDto.getKokyakuExportResult();
		// プログレスバー表示フラグ設定
		this.expProgressDspFlg = false;
		if (null != coDto && (HmConst.EXPORT_STATUS_EXPECTED.equals(coDto.getIsaExportStatus())
				|| HmConst.EXPORT_STATUS_IN.equals(coDto.getIsaExportStatus()))) {
			// ステータスが「処理中」または「処理指示」の場合に表示する。
			this.expProgressDspFlg = true;
		}

		// 過去にCSV出力を行ったかどうか(出力されたCSVファイルが存在するかどうか)
		boolean exsistsCsvFile = this.hmKokyakuDataIOLogic
				.isExistIsaExportFile(this.getHansokuUserDto().getCompanyCd());
		if (true == exsistsCsvFile) {
			this.exportFileName = "expdata.csv";
		}

		return null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {
		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * エクスポートボタン
	 *
	 * @return
	 */
	public Class<?> doExport() throws IOException {

		//vacuum実行中チェック
		this.hmma017E1Logic.checkVacuum();

		// 項目チェック
		if (this.hmma017E1Logic.validateDates(this) == 0)
			return null;

		// check if any data even exists in the database before inserting or starting
		// dynamic task
		if (this.hmma017E1Logic.checkIfAnyDataExists(this) == 0)
			return null;

		this.hmma017E1Logic.export(this);

		// エクスポートボタン押下時のスクロール先フラグON
		this.OffsetTop = true;
		return null;
	}

	/**
	 *
	 * csvファイルダウンロード
	 *
	 * @throws IOException
	 */
	public void doDownload() throws IOException {
		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator
				+ HmConst.COMPANY_FOLDER_NAME + File.separator + this.hansokuUserDto.getCompanyCd() + File.separator
				+ HmConst.INTERVIEW_SHEET_FOLDER_NAME + File.separator + HmConst.EXPORT_DATA_FOLDER_NAME
				+ File.separator + HmConst.EXPDATA_CSV_PATH;

		// エクスポートボタン押下時のスクロール先フラグOFF
		this.OffsetTop = false;

		final File file = new File(filename);
		this.response.setContentType("binary/octet-stream");
		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser(file.getName());
		if (false == GrStr.isBlank(ret)) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader("Content-Disposition", disHeader);
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

	/**
	 * ダウンロードボタンのダイナミックプロパティ
	 *
	 * @return
	 */
	public boolean getDoDownloadDisabled() throws IOException {

		if (this.hmKokyakuDataIOLogic.isExistIsaExportFile(this.getHansokuUserDto().getCompanyCd())) {
			// エクスポートファイルが存在する場合に有効。
			return false;
		} else {
			return true;
		}
	}

	/**
	 * ダウンロードリンクボタンのダイナミックプロパティ
	 *
	 * @return
	 */
	public boolean getDoDownloadLinkDisabled() throws IOException {

		if (this.hmKokyakuDataIOLogic.isExistIsaExportFile(this.getHansokuUserDto().getCompanyCd())) {
			// エクスポートファイルが存在する場合に有効。
			return false;
		} else {
			return true;
		}
	}

	/**
	 * メールチェックボックスのdisabledダイナミックプロパティ
	 *
	 * @return
	 * @throws IOException
	 */
	public boolean getMailFlgDisabled() throws IOException {
		return !this.doHmma017MailRefAuthFlg;
	}

	public DownloadHelper getDownloadHelper() {
		return downloadHelper;
	}

	public FacesContext getFacesContext() {
		return facesContext;
	}

	public void setDownloadHelper(DownloadHelper downloadHelper) {
		this.downloadHelper = downloadHelper;
	}

	public void setFacesContext(FacesContext facesContext) {
		this.facesContext = facesContext;
	}

	/**
	 * Ajaxエクスポートステータス取得
	 *
	 * @return exportStatus
	 */
	public String ajaxStatus() {

		// 存在チェック
		String ret = this.companyLogic.getCompanyById(this.hansokuUserDto.getCompanyCd()).getIsaExportStatus();
		return ret;
	}
}
