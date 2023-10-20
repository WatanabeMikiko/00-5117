/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma031;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CashbookDto;
import jp.co.groony.hm.dto.ConsumptionTaxRateDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 小口精算-出納帳一覧
 *
 * @author S.Kubota
 *
 */
public class Hmma03100Page extends Hmma031Page {

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/**
	 * 出力方法選択(現金出納形式(true)・仕訳帳形式(false))
	 */
	@SubapplicationScope
	@Required
	public Boolean outputFormatFlg;

	/**
	 * 検索条件（日(false)・月(true)）
	 */
	@SubapplicationScope
	@Required
	public Boolean schUsesLimitOverFlg;

	/**
	 * 一覧画面の表示日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	@Required(target = "doSerchDay,doExportDay,doPdfPrintDay")
	public Timestamp searchDate;

	/**
	 * 一覧画面の表示期間（開始）
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	@Required(target = "doSerchMonth,doExportMonth,doPdfPrintMonth")
	public Timestamp searchFromDate;

	/**
	 * 一覧画面の表示期間（終了）
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	@Required(target = "doSerchMonth,doExportMonth,doPdfPrintMonth")
	public Timestamp searchToDate;

	/**
	 * 店舗コード
	 */
	@Required
	@SubapplicationScope
	public Integer schOfficeCd;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String schOfficeName;

	/**
	 * 店舗リスト
	 */
	@SubapplicationScope
	public List<FormListDto> schOfficeCdItems;

	/**
	 * 店舗リスト(検索条件)
	 */
	@SubapplicationScope
	public List<Integer> schOfficeCdList = new ArrayList<Integer>();

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 出納簿リスト
	 */
	@PageScope
	public List<CashbookDto> cashbookDtoItems;

	/**
	 * 画面一覧のインデックス
	 */
	@PageScope
	public int cashbookDtoIndex;

	/**
	 * 出納簿リスト(エクスポート用)
	 */
	@PageScope
	public List<CashbookDto> cashbookDtoExportItems;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 入力日
	 */
	@PageScope
	public Date createDate;

	/**
	 * 仕訳科目
	 */
	@PageScope
	public String journalName;

	/**
	 * 取引先名
	 */
	@PageScope
	public String merchantName;

	/**
	 * 摘要項目
	 */
	@PageScope
	public String remarksName;

	/**
	 * 取引金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer amount;

	/**
	 * 入金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer inputAmount;

	/**
	 * 出金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer outputAmount;

	/**
	 * 備考
	 */
	@PageScope
	public String note;

	/**
	 * 店舗名
	 */
	@PageScope
	public String officeName;

	/**
	 * 仕訳科目(貸方)
	 */
	@PageScope
	public String creditJournalName;

	/**
	 * 仕訳科目(借方)
	 */
	@PageScope
	public String debitJournalName;

	/**
	 * 現金残高
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Long balanceAmount;

	/**
	 * 前のページの現金残高
	 */
	@PageScope
	public Integer prevBalanceAmount;

	/**
	 * 検索対象以前の現金残高
	 */
	@PageScope
	public Integer prevTermBalanceAmount;

	/**
	 * 消費税率
	 */
	@PageScope
	public Float consumptionTaxRate;

	/**
	 * 入金額(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer inputAmountSummary;

	/**
	 * 出金額(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer outputAmountSummary;

	/**
	 * 取引金額(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer totalAmountSummary;

	/**
	 * 入金額(合計)(エクスポート用)
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer inputAmountSummaryExport;

	/**
	 * 出金額(合計)(エクスポート用)
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer outputAmountSummaryExport;

	/**
	 * 取引金額(合計)(エクスポート用)
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer totalAmountSummaryExport;

	/*----------------------------------------------*/
	/* エクスポート                                 */
	/*----------------------------------------------*/

	/**
	 * テンポラリフォルダ(エクスポート)
	 */
	@PageScope
	public String tmpExportFolder = "";

	/*----------------------------------------------*/
	/* PDF印刷                                      */
	/*----------------------------------------------*/

	/**
	 * テンポラリフォルダ(PDF)
	 */
	@PageScope
	public String tmpPdfFolder = "";

	/**
	 * pdfのプリント時にtrue、画面のonroadでpdfを表示する（PDF印刷）
	 */
	@PageScope
	public boolean pdfPrintFlg = false;
	/**
	 * ユーザデータURL（PDF印刷）
	 */
	@PageScope
	public String hmDataUrl = "";

	/*----------------------------------------------*/
	/* 画面保持項目                                 */
	/*----------------------------------------------*/

	/**
	 * 管理方法（1:ドロア在高管理,2:別管理）
	 */
	@PageScope
	public Integer availableManagementType;

	/*----------------------------------------------*/
	/* 画面制御項目                                 */
	/*----------------------------------------------*/

	/**
	 * 初回表示フラグ
	 */
	@SubapplicationScope
	public boolean initFlg = true;

	/**
	 * 出納管理編集権限フラグ
	 */
	@PageScope
	public boolean authCashbookEdit;

	/*----------------------------------------------*/
	/* ページ遷移操作情報                           */
	/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page03100;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg03100;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum03100;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg03100;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg03100;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg03100;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg03100;

	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum03100;

	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit03100;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit03100Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit03100Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/*----------------------------------------------*/
	/* メンバ変数                                   */
	/*----------------------------------------------*/

	private final Timestamp MAX_DATE = GrDate.strToTimestamp("9999/12/31", "yyyy/MM/dd");

	/**
	 * 検索するFromの日付
	 */
	public Timestamp searchFromDateTmp;

	/**
	 * 検索するToの日付
	 */
	public Timestamp searchToDateTmp;

	/**
	 * 画面ロジック
	 */
	public transient Hmma03100Logic hmma03100Logic;

	/*----------------------------------------------*/
	/* メソッド                                     */
	/*----------------------------------------------*/

	/**
	 * 初期処理
	 *
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		this.isHaveAuthority();

		// 所属店舗グループ設定
		this.syozokuTenpoGroupName = this.hmma03100Logic.getTenpoGroupName(
				this.getHansokuUserDto().getTenpoGroupNo());

		// tempフォルダパスの生成（エクスポート用）
		if (GrStr.isBlank(this.tmpExportFolder)) {
			this.tmpExportFolder = "temp" + File.separator
					+ GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_"
					+ this.getHansokuUserDto().getCompanyCd() + "_"
					+ this.getHansokuUserDto().getHaUserId() + "_"
					+ GrStr.getRandomStr();
		}

		// tempフォルダパスの生成（PDF印刷）
		if (GrStr.isBlank(this.tmpPdfFolder)) {
			this.tmpPdfFolder = "temp" + "/" +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}

		// 現在有効なmanagement_typeの取得
		this.availableManagementType =
			this.hmma03100Logic.getAvailableManagementType(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return
	 */
	public Class<?> prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// 権限設定
		this.setAuthority();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit03100Items){
			this.pageLimit03100Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		}

		// 初回のみの処理
		if (this.initFlg) {

			// デフォルト設定：現金出納形式としておく
			this.outputFormatFlg = Boolean.TRUE;

//			// デフォルト設定：日付検索としておく
//			this.schUsesLimitOverFlg = Boolean.FALSE;
			// 期間検索のみを使う
			this.schUsesLimitOverFlg = Boolean.TRUE;

//			// 初期表示時、日検索のデフォルトに当日日付を設定する。
//			this.searchDate = this.setCurrentDate(false);

			// 初期表示時、月検索のデフォルトに当日日付を設定する。
			this.searchFromDate = this.setCurrentDate(false);
			this.searchToDate = this.setCurrentDate(false);

			// 店舗リスト(プルダウン)取得
			this.schOfficeCdItems
					= this.hmma03100Logic.getSchOfficeList(this);

			// 店舗リスト検索条件用に設定
			this.schOfficeCdList = new ArrayList<Integer>();
			for (FormListDto formListDto : this.schOfficeCdItems) {
//				this.schOfficeCdList.add(Integer.valueOf(formListDto.getValue()));
				this.schOfficeCd = Integer.valueOf(formListDto.getValue());
				break;
			}

			// 初期表示時も検索を実行する
			this.search(false);

			// フラグを更新
			this.initFlg = false;

		// 初回以外且つエラー再描画ではない場合再検索を行う。
		} else if (!this.facesContext.getMessages().hasNext()){
			// 月指定の場合
			if (this.schUsesLimitOverFlg) {

				// 表示開始年月が未指定の場合
				if (this.searchFromDate != null
						&& this.searchToDate != null) {

					if (this.cashbookDtoItems == null) {
						this.search(false);
					}
				}

			// 日指定の場合
			} else {
				// 表示年月日が未指定の場合
				if (this.searchDate != null) {
					// 自画面遷移(次へなど)にて再検索を行う。
					if (this.cashbookDtoItems == null) {
						this.search(false);
					}
				}
			}
		}

		return null;
	}

	/**
	 * 検索ボタン押下処理(日)
	 *
	 * @return
	 */
	public String doSerchDay() throws IOException {

		return this.doSerch();
	}

	/**
	 * 検索ボタン押下処理(月)
	 *
	 * @return
	 */
	public String doSerchMonth() throws IOException {

		return this.doSerch();
	}


	/**
	 * 検索ボタン押下処理
	 *
	 * @return
	 */
	private String doSerch() throws IOException {

		// 検索処理実行
		this.search(false);

		return null;
	}

	/**
	 *  エクスポートリンク押下処理(日)
	 *
	 * @throws IOException
	 */
	public void doExportDay() throws IOException {

		this.doExport();
	}

	/**
	 *  エクスポートリンク押下処理(月)
	 *
	 * @throws IOException
	 */
	public void doExportMonth() throws IOException {

		this.doExport();
	}

	/**
	 *  エクスポートリンク押下処理
	 *
	 * @throws IOException
	 */
	private void doExport() throws IOException {

		// 検索処理実行
		this.search(true);

		// ファイルの生成
		hmma03100Logic.createExportFile(
				tmpExportFolder, this, this.cashbookDtoExportItems);

		// ファイルパスの取得
		String filename = hmma03100Logic.getExportResultDirectoryPath(
				this.hansokuUserDto.getCompanyCd())
					+ File.separator
					+ this.tmpExportFolder
					+ File.separator
					+ HmConst.EXPDATA_CSV_PATH;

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
	 * PDF印刷リンク押下処理(日)
	 *
	 * @return
	 */
	public Class<?> doPdfPrintDay() throws Exception {

		return this.doPdfPrint();
	}

	/**
	 * PDF印刷リンク押下処理(月)
	 *
	 * @return
	 */
	public Class<?> doPdfPrintMonth() throws Exception {

		return this.doPdfPrint();
	}

	/**
	 * PDF印刷リンク押下処理
	 *
	 * @return
	 */
	private Class<?> doPdfPrint() throws Exception {

		// PDF印刷フラグを初期化
		this.pdfPrintFlg = false;

		// 検索処理実行
		this.search(true);

		// tmpフォルダの削除
		String dir = this.hmProp.rPropStr(
				HmConst.HM_DATA_ROOTDIR_PROPKEY)
					+ File.separator + HmConst.CAHSHBOOK_FOLDER_NAME
					+ File.separator + this.tmpPdfFolder;
		GrFile.del(dir);

		// pdfデータ生成
		this.hmma03100Logic.createPdf(
				this, tmpPdfFolder, this.outputFormatFlg ? "出納帳一覧" : "仕訳帳一覧", this.cashbookDtoExportItems);

		// PDF印刷フラグを表示するよう更新
		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド */
	/*----------------------------------------------*/

	@Override
	public Class<?> doHmma03100() {

		// 入力領域のクリア
		initInputField();

		return super.doHmma03100();
	}

	@Override
	public Class<?> doHmma03102() {

		// 入力領域のクリア
		initInputField();

		return super.doHmma03102();
	}

	@Override
	public Class<?> doHmma03103() {

		// 入力領域のクリア
		initInputField();

		return super.doHmma03103();
	}

	@Override
	public Class<?> doHmma03104() {

		// 入力領域のクリア
		initInputField();

		return super.doHmma03104();
	}

	@Override
	public Class<?> doHmma03105() {

		// 入力領域のクリア
		initInputField();

		return super.doHmma03105();
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ */
	/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {
		String ret = HmConst.CLASS_EVEN;

		// 奇数行
		if ((cashbookDtoIndex + 1) % 2 == 0) {

			ret = HmConst.CLASS_ODD;
		}

		return ret;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage031('03100','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage031('03100','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage031('03100','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage031('03100','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage031('03100','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage031('03100','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma03100Form:pageLimit03100Items:" + this.pageLimit03100Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit03100Items.get( this.pageLimit03100Index );

		this.pageLimit03100 = formListDto.getValue();

		//再検索
		this.search(false);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit03100Items.get( this.pageLimit03100Index );

		if( null == this.pageLimit03100 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit03100 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/*----------------------------------------------*/
	/* プロパティ                                   */
	/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {
		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum03100 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum03100;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit03100;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit03100 = pageLimit;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma03100Page.class;
	}

	/*----------------------------------------------*/
	/* privateメソッド                              */
	/*----------------------------------------------*/

	/**
	 * 権限設定
	 */
	private void setAuthority() {
		//出納管理編集権限取得
		this.authCashbookEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_CASHBOOK, HmConst.FUNC_CD_CASHBOOK_EDIT);
	}

	/**
	 * 検索日付未指定時設定処理
	 */
	private void setSearchDate() {

		// 月指定の場合
		if (this.schUsesLimitOverFlg) {

			// 検索日付を＋1日する。
			this.searchFromDateTmp = this.searchFromDate;
			if (!this.MAX_DATE.equals(this.searchToDate)) {
				this.searchToDateTmp = GrDate.addDate(this.searchToDate, 1);
			} else {
				this.searchToDateTmp = this.searchToDate;
			}

		// 日指定の場合
		} else {

			// 検索日付を＋1日する。
			this.searchFromDateTmp = this.searchDate;
			if (!this.MAX_DATE.equals(this.searchDate)) {
				this.searchToDateTmp = GrDate.addDate(this.searchDate, 1);
			} else {
				this.searchToDateTmp = this.searchDate;
			}
		}

	}

	/**
	 * 出納簿情報検索処理
	 * @param isExport ファイル出力フラグ
	 */
	private void search(boolean isExport) {

		this.setSearchDate();
		this.prevTermBalanceAmount = this.hmma03100Logic.getPrevTermCashbookAmountSummary(this);
		// ファイル出力の場合
		if (isExport) {

			// 指定された検索条件で出納簿を検索する(件数制限無し)
			this.cashbookDtoExportItems = hmma03100Logic.getCashbookListAll(this);

			// 出納簿一覧を出力用に編集する。
			this.editCashbookDto(this.cashbookDtoExportItems, isExport);

			// 合計金額を取得
			CashbookDto cashbookDto = this.hmma03100Logic.getCashbookAmountSummary(this);
			// 入金額サマリ
			this.inputAmountSummaryExport = cashbookDto.getInputAmountSummary() == null ? Integer.valueOf(0) : cashbookDto.getInputAmountSummary();
			// 出金額サマリ
			this.outputAmountSummaryExport = cashbookDto.getOutputAmountSummary() == null ? Integer.valueOf(0) : cashbookDto.getOutputAmountSummary();
			// 取引金額サマリ
//			this.totalAmountSummaryExport = cashbookDto.getTotalAmountSummary() == null ? Integer.valueOf(0) : cashbookDto.getTotalAmountSummary();
			this.totalAmountSummaryExport = this.inputAmountSummaryExport - this.outputAmountSummaryExport;
		} else {
			// ページ遷移操作情報セット
			this.settingPageNumInfo();

			// 全件数取得
			this.allDataCnt = this.hmma03100Logic.getCashbookCnt(this);
			if(this.outputFormatFlg) {	//現金出納形式の場合、繰越を考慮する。
				this.allDataCnt += 1; //繰越分1件追加
			}

			// ページ遷移情報を設定
			this.setPageMoveInfo(this.cashbookDtoItems == null ? false : true);

			// 指定された検索条件で出納簿を検索する(件数制限有り)
			this.cashbookDtoItems = this.hmma03100Logic.getCashbookListLimit(this);

			//前ページまでの残高を取得する
			this.prevBalanceAmount = this.hmma03100Logic.getPrevPageCashbookAmountSummary(this);

			// 出納簿一覧を出力用に編集する。
			this.editCashbookDto(this.cashbookDtoItems, isExport);

			// 合計金額を取得
			CashbookDto cashbookDto = this.hmma03100Logic.getCashbookAmountSummary(this);
			// 入金額サマリ
			this.inputAmountSummary = cashbookDto.getInputAmountSummary() == null ? Integer.valueOf(0) : cashbookDto.getInputAmountSummary();
			// 出金額サマリ
			this.outputAmountSummary = cashbookDto.getOutputAmountSummary() == null ? Integer.valueOf(0) : cashbookDto.getOutputAmountSummary();
			// 取引金額サマリ
//			this.totalAmountSummary = cashbookDto.getTotalAmountSummary() == null ? Integer.valueOf(0) : cashbookDto.getTotalAmountSummary();
			this.totalAmountSummary = this.inputAmountSummary - this.outputAmountSummary;
		}

		// PDF表示フラグ初期化(PDF印刷)
		this.pdfPrintFlg = false;

		// 検索条件の店舗名を設定
		this.schOfficeName = this.getOfficeName(schOfficeCd);

	}

	/**
	 * 出納簿一覧を出力用に編集する。
	 * 
	 * @param editCashbookDtoItems
	 * @param isExport
	 */
	private void editCashbookDto(List<CashbookDto> editCashbookDtoItems, boolean isExport) {

//		// 切り替え用店舗コード
//		Integer switchOfficeCd = null;
		// 切り替え用日付
		Date switchCreateDate = null;
		// 現金残高
		//前ページまでの残高をセット
		Long balanceAmount = Long.valueOf(0);
		if(!isExport) {
			balanceAmount = Long.valueOf(this.prevBalanceAmount);
		}
		// 税率の取得
		List<ConsumptionTaxRateDto> consumptionTaxRateDtoList
				= this.hmma03100Logic.getConsumptionTax(this.hansokuUserDto.getCompanyCd());
		// 表示用税率
		Float consumptionTaxRate = Float.valueOf("0.0");

		// 現金出納形式の場合、前の期間の現金残高をセットする
//		if (this.outputFormatFlg && editCashbookDtoItems.size() > 0 && this.prevTermBalanceAmount != 0) {
		if (this.outputFormatFlg && this.prevTermBalanceAmount != null) {
			if (isExport || this.pageNum03100 == 1) {
				editCashbookDtoItems.add(0, this.hmma03100Logic.createTransferCashbook(this));
			} else {
				balanceAmount += this.prevTermBalanceAmount;
			}
		}

		// 検索結果の編集
		for (CashbookDto cashbookDto : editCashbookDtoItems) {
			// 店舗名の取得
			cashbookDto.setOfficeName(this.getOfficeName(cashbookDto.getOfficeCd()));
//			// 店舗コード、または日付が切り替わったら初期化
//			if (!cashbookDto.getOfficeCd().equals(switchOfficeCd)) {
//				switchOfficeCd = cashbookDto.getOfficeCd();
//				balanceAmount = Long.valueOf(0);
//			}
			// 入出金の設定
			if ("1".equals(cashbookDto.getAmountKbn())) {
				// 入金へ取引金額を設定
				cashbookDto.setInputAmount(cashbookDto.getAmount());
				// 出金へ0を設定
				cashbookDto.setOutputAmount(Integer.valueOf(0));
				// 仕訳科目(借方)へ科目を設定
				cashbookDto.setDebitJournalName("現金");
				// 仕訳科目(貸方)へ科目を設定
				cashbookDto.setCreditJournalName(cashbookDto.getJournalName());
				// 現金残高へ加算
				balanceAmount += cashbookDto.getAmount();
			} else {
				// 入金へ0を設定
				cashbookDto.setInputAmount(Integer.valueOf(0));
				// 出金へ取引金額を設定
				cashbookDto.setOutputAmount(cashbookDto.getAmount());
				// 仕訳科目(借方)へ科目を設定
				cashbookDto.setDebitJournalName(cashbookDto.getJournalName());
				// 仕訳科目(貸方)へ科目を設定
				cashbookDto.setCreditJournalName("現金");
				// 現金残高を減算
				balanceAmount -= cashbookDto.getAmount();
			}
			//繰越データの場合、ここで現金残高を加算
			if (("auto").equals(cashbookDto.getNote()) && ("繰越").equals(cashbookDto.getRemarksName())) {
				balanceAmount += this.prevTermBalanceAmount;
			}
			// 現金残高を設定
			cashbookDto.setBalanceAmount(balanceAmount);

			// 日付が変わったら税率を取り直す
			if(!cashbookDto.getCreateDate().equals(switchCreateDate)) {
				switchCreateDate =  cashbookDto.getCreateDate();

				// 消費税率マスタから期間内の消費税率を取得する。
				Timestamp ctrEndDate = null;
				for (ConsumptionTaxRateDto consumptionTaxRateDto : consumptionTaxRateDtoList) {
					ctrEndDate = consumptionTaxRateDto.getCtrEndDate();
					if (ctrEndDate == null) {
						ctrEndDate = GrDate.strToTimestamp( "9999/12/31", "yyyy/MM/dd" );
					}
					if (GrDate.checkTime(consumptionTaxRateDto.getCtrStartDate(), GrDate.dateToTimestamp(switchCreateDate))
							|| GrDate.checkTime(GrDate.dateToTimestamp(switchCreateDate), ctrEndDate)) {
						continue;
					}
					consumptionTaxRate = consumptionTaxRateDto.getCtrRate();
				}
			}
			//つり銭準備金追加とレジ出金、商品券つり銭、現金返金の税率は0%にする。ドロア在高登録もか
			String journalName = cashbookDto.getJournalName();
			if (cashbookDto.JOURNAL_TYPE_TRANSFER.equals(journalName) || cashbookDto.JOURNAL_TYPE_TICKET_CHANGE.equals(journalName) || cashbookDto.JOURNAL_TYPE_CASH_REPAY.equals(journalName)) {
				// 消費税率を設定
				cashbookDto.setConsumptionTaxRate(0.0F);
			} else {
				// 消費税率を設定
				cashbookDto.setConsumptionTaxRate(consumptionTaxRate);
			}
		}
	}


	/**
	 * 店舗名をリスト内から取得する。
	 * @param officeCd 会社コード
	 * @return 会社名
	 */
	private String getOfficeName(Integer officeCd) {

		// 返却値：店舗名
		String officeName = StringUtils.EMPTY;
		// 引数が空の場合
		if (officeCd == null) {
			return officeName;
		}

		// 店舗名の取得
		for (FormListDto formListDto : this.schOfficeCdItems) {
			if (!formListDto.getValue().equals(String.valueOf(officeCd))) {
				continue;
			}
			officeName = formListDto.getLabel();
			break;
		}
		return officeName;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page03100 == null ? 0 : this.page03100;
		this.clkPrevFlg = this.clkPrevFlg03100 == null ? false : this.clkPrevFlg03100;
		this.clkNextFlg = this.clkNextFlg03100 == null ? false : this.clkNextFlg03100;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg03100 == null ? false : this.clkPrevBlockFlg03100;
		this.clkNextBlockFlg = this.clkNextBlockFlg03100 == null ? false : this.clkNextBlockFlg03100;
		this.clkLastFlg = this.clkLastFlg03100 == null ? false : this.clkLastFlg03100;
		this.lastPageNum = this.lastPageNum03100 == null ? 0 : this.lastPageNum03100;

		this.page03100 = null;
		this.clkPrevFlg03100 = null;
		this.clkNextFlg03100 = null;
		this.clkPrevBlockFlg03100 = null;
		this.clkNextBlockFlg03100 = null;
		this.clkLastFlg03100 = null;
		this.lastPageNum03100 = null;
	}
	/**
	 * 入力領域のクリアメソッド
	 */
	private void initInputField() {

		// 初回フラグ
		this.initFlg = true;
		// 出力方法選択
		this.outputFormatFlg = null;
		// 検索条件（日・月）→月検索のみとする
		this.schUsesLimitOverFlg = Boolean.TRUE;
		// 一覧画面の表示日
		this.searchDate = null;
		// 一覧画面の表示期間（開始）
		this.searchFromDate = null;
		// 一覧画面の表示期間（終了）
		this.searchToDate = null;
		// 店舗コード
//		this.schOfficeCd = Integer.valueOf(0);
		this.schOfficeCd = null;
		// 出納簿一覧検索結果
		this.cashbookDtoItems = null;
		// 出納簿一覧検索結果(ファイル出力用)
		this.cashbookDtoExportItems = null;
	}
}