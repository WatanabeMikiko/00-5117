package jp.co.groony.hm.web.hmma.hmma021;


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
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 会計詳細エクスポート
 */
public class Hmma021P0Page extends Hmma021Page {

	/**
	 * 画面ロジック
	 */
	public transient Hmma021P0Logic Hmma021P0Logic;

	/**
	 * アプリ利用会社共通ロジック
	 */
	public transient CompanyLogic companyLogic;

	//this is to show the
	public String showAccountReceivableDisp;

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

	//tenpo group name
	@PageScope
	public String tenpoGroupName;

	/**
	 * エクスポート最終日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/M/d")
	public Timestamp exportToDate;

	/**
	 * this is for displaying the start date and end date
	 */
	@PageScope
	public String dateRangeDisp;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma021_Hmma021P0";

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

		//set the tenpo group name
		String sDate = " - ";
		String eDate = " - ";
		this.setTenpoGroupName();
		if (this.analyzeSta != null)
			sDate =  GrDate.timestampToStr(this.analyzeSta, HmConst.FORMAT_YYYYMMDD);
		if(this.analyzeEnd != null)
			eDate =  GrDate.timestampToStr(this.analyzeEnd, HmConst.FORMAT_YYYYMMDD);

		if(this.analyzeSta != null || this.analyzeEnd != null) this.dateRangeDisp = sDate + " ～ " + eDate;
		else this.dateRangeDisp = "";
		this.showAccountReceivableDisp = HmConst.DSP_KBN_ON.equals(this.showAccountReceivable) ? "表示" : "非表示";

		// 会社情報取得
		CompanyDto coDto = this.hmKokyakuDataIOLogic.selectKokyakuDataTransitionSalesDetails(this.hansokuUserDto.getCompanyCd());

		// 画面表示項目を設定
		this.exportStatusName = coDto.getKokyakuExportStatusName();
		this.exportDatetime = coDto.getSalesExportDatetime();
		this.exportResult = coDto.getKokyakuExportResult();

		// プログレスバー表示フラグ設定
		this.expProgressDspFlg = false;
		if (null != coDto && (HmConst.EXPORT_STATUS_EXPECTED.equals(coDto.getSalesExportStatus())
				|| HmConst.EXPORT_STATUS_IN.equals(coDto.getSalesExportStatus()))) {
			// ステータスが「処理中」または「処理指示」の場合に表示する。
			this.expProgressDspFlg = true;
		}

		// 過去にCSV出力を行ったかどうか(出力されたCSVファイルが存在するかどうか)
		boolean exsistsCsvFile = this.hmKokyakuDataIOLogic.isExistSalesExportFile(this.getHansokuUserDto().getCompanyCd());
		if (true == exsistsCsvFile) {
			this.exportFileName = "expdata.csv";
		}

		//check for validity of values like date and store number. If there are no values then go back to hmma021C9
		if (this.Hmma021P0Logic.validateData(this.schTenpoGroup,this.analyzeSta, this.analyzeEnd, this.targetSalesNo) == 0)
			return null;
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

		// 項目チェック
		if (this.Hmma021P0Logic.validateData(this.schTenpoGroup,this.analyzeSta, this.analyzeEnd, "") == 0)
			return null;

		this.Hmma021P0Logic.export(this);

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
		String filename = this.hmKokyakuDataIOLogic.getSalesExportFilePath(this.hansokuUserDto.getCompanyCd());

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

		if (this.hmKokyakuDataIOLogic.isExistSalesExportFile(this.getHansokuUserDto().getCompanyCd())) {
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

		if (this.hmKokyakuDataIOLogic.isExistSalesExportFile(this.getHansokuUserDto().getCompanyCd())) {
			// エクスポートファイルが存在する場合に有効。
			return false;
		} else {
			return true;
		}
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
		String ret = this.companyLogic.getCompanyById(this.hansokuUserDto.getCompanyCd()).getSalesExportStatus();
		return ret;
	}
}
