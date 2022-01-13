package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Date;
import java.text.ParseException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.SeikyuToukeiDailySummaryDto;
import jp.co.groony.hm.dto.SeikyuToukeiDailySummaryReceiptDto;
import jp.co.groony.hm.web.hmma.hmma000.Hmma00000Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

public class Hmma021O0Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 基準日曜日
	 */
	@PageScope
	public String kijyunWeekDsp;

	/**
	 * 請求統計日別リスト - レセプト健康保険
	 */
	@PageScope
	public List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiDailyReceiptKenkouItems;

	/**
	 * 請求統計日別リスト - レセプト医療助成
	 */
	@PageScope
	public List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiDailyReceiptIryouItems;

	/**
	 * 請求統計日別リスト - レセプト健康保険合計
	 */
	@PageScope
	public List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiDailyReceiptKenkouTotalItems;

	/**
	 * 請求統計日別リスト - レセプト医療助成合計
	 */
	@PageScope
	public List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiDailyReceiptIryouTotalItems;

	/**
	 * 請求統計日別（大項目）リスト - レセプト
	 */
	@PageScope
	public List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiDailyPrimaryItemReceiptItems;

	/**
	 * 請求統計日別リスト - 自費
	 */
	@PageScope
	public List<SeikyuToukeiDailySummaryDto> seikyuToukeiDailyZihiItems;

	/**
	 * 請求統計日別（自費合計）リスト - 自費
	 */
	@PageScope
	public List<SeikyuToukeiDailySummaryDto> seikyuToukeiDailyZihiTotalItems;

	/**
	 * 請求統計日別リスト - 総合計
	 */
	@PageScope
	public List<SeikyuToukeiDailySummaryReceiptDto> seikyuToukeiTotalDailyItems;
	/**
	 * レセコン種別名
	 */
	@PageScope
	public String receiptKindName;
	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;
	/**
	 * カルテ枚数
	 */
	@PageScope
	public Integer karteCount;
	/**
	 * 来院数
	 */
	@PageScope
	public Integer visitCount;
	/**
	 * 総負傷数
	 */
	@PageScope
	public Integer totalInjuredCount;
	/**
	 * １部位
	 */
	@PageScope
	public Integer onePart;
	/**
	 * ２部位
	 */
	@PageScope
	public Integer twoPart;
	/**
	 * ３部位
	 */
	@PageScope
	public Integer threePart;
	/**
	 * ４部位
	 */
	@PageScope
	public Integer fourPart;
	/**
	 * ５部位以上
	 */
	@PageScope
	public Integer fiveOrMorePart;
	/**
	 * 窓口負担額(POS会計)
	 */
	@PageScope
	public Integer copaymentAmountPos;
	/**
	 * 窓口負担額
	 */
	@PageScope
	public Integer copaymentAmount;
	/**
	 * 請求額
	 */
	@PageScope
	public Integer billingAmount;
	/**
	 * 総金額
	 */
	@PageScope
	public Integer totalAmount;
	/**
	 * 平均来院回数表示用
	 */
	@PageScope
	public String karteOfVisitCountRateDsp;
	/**
	 * 平均負傷数表示用
	 */
	@PageScope
	public String karteOfInjuredCountRateDsp;
	/**
	 * 平均金額表示用
	 */
	@PageScope
	public String karteOfTotalAmountRateDsp;
	/**
	 * 総来院数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalHeadCount;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 月間リスト選択した事を示すフラグ（年リストOR月リスト）
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 年(基準年)
	 */
	@SubapplicationScope
	public Integer year;

	/**
	 * 内訳選択区分（1:基準月 2:前月 3:前年月 ）
	 */
	@SubapplicationScope
	public String selMonthlyKbn;

	/**
	 * 月(基準月)
	 */
	@SubapplicationScope
	public Integer month;

	/**
	 * 年リスト（売上データ初年度～現年度まで）
	 */
	@PageScope
	public List<FormListDto> yearItems;

	/**
	 * 年リスト 表示ラベル
	 */
	@PageScope
	public String label;

	/**
	 * 年リスト 表示開始位置
	 */
	@PageScope
	public Integer calendarDispIndex;

	// ---------カレンダー表示用--------
	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;
	/**
	 * 選択可能最小日
	 */
	@PageScope
	public Date selMinDate;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma021O0Logic hmma021O0Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma021_hmma021O0";

	/*----------------------------------------------*/
	/*PDF印刷										*/
	/*----------------------------------------------*/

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

	/**
	 * 作成日(現在日付)
	 */
	@PageScope
	public Date reportDate;

	/**
	 * 報告者名
	 */
	@PageScope
	public String reportUserName;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 店舗登録なしの時対応
		if (!this.isTenpo()) {
			throw new SRuntimeException("Wapp0015");
		}

		//年リスト取得
		this.yearItems = this.hmma021O0Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());

		//初期年取得(現年)
		if (null == this.year)
			this.year = Integer.valueOf(GrDate.timestampToStr(GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyy"));
		//初期月取得(現月)
		if (null == this.month)
			this.month = Integer.valueOf(GrDate.timestampToStr(GrDate.addDate(GrDate.getSysTimestamp(), -1), "MM"));

		//店舗グループセット
		this.initTenpoGroup(false);

		//日付が設定されていない場合設定
		if (this.kijyunDate == null) {
			this.kijyunDate = GrDate.addDate(GrDate.getSysDate(), -1);
		}

		//曜日設定
		this.kijyunWeekDsp = GrDate.getDayOfWeek(this.kijyunDate);

		//カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		this.selMinDate = this.hmma021O0Logic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

		// PDF作成日
		this.reportDate = GrDate.getSysDate();
		// PDF報告者名
		this.reportUserName = this.hansokuUserDto.getHaUserName();
		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		//分析表作成
		this.createAnalyze();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 * @throws ParseException
	 */
	public Class<?> prerender() throws ParseException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//カレンダー日付選択時処理
		if (true == this.calendarSelected) {
			this.doSelectOpenDate();
		}

		//表示件数リスト選択時処理
		if (true == this.listSelected) {
			this.doCreate();
		}

		this.calendarSelected = false;
		this.listSelected = false;

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * 集計表作成
	 */
	public void createAnalyze() {
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		//健康保険
		this.seikyuToukeiDailyReceiptKenkouItems = this.hmma021O0Logic.getSeikyuToukeiDailySummaryReceiptKenkouList(this.hansokuUserDto.getCompanyCd(),officeCd,this.kijyunDate);
		//医療助成
		this.seikyuToukeiDailyReceiptIryouItems = this.hmma021O0Logic.getSeikyuToukeiDailySummaryReceiptIryouList(this.hansokuUserDto.getCompanyCd(),officeCd,this.kijyunDate);
		//レセコン大項目リスト
		this.seikyuToukeiDailyPrimaryItemReceiptItems = this.hmma021O0Logic.getSeikyuToukeiDailySummaryReceiptList(this.hansokuUserDto.getCompanyCd(),officeCd,this.kijyunDate, HmConst.SEIKYU_TOUKEI_SUMMARY_PRIMARY_ITEM);
		//自費
		this.seikyuToukeiDailyZihiItems = this.hmma021O0Logic.getSeikyuToukeiDailySummaryList(this.hansokuUserDto.getCompanyCd(),officeCd,this.kijyunDate, HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM);
		//自費合計
		this.seikyuToukeiDailyZihiTotalItems = this.hmma021O0Logic.getSeikyuToukeiDailySummaryList(this.hansokuUserDto.getCompanyCd(),officeCd,this.kijyunDate, HmConst.SEIKYU_TOUKEI_SUMMARY_PRIMARY_ITEM);
		//健康保険合計
		this.seikyuToukeiDailyReceiptKenkouTotalItems = this.hmma021O0Logic.seikyuToukeiReceiptSum(this.seikyuToukeiDailyReceiptKenkouItems, HmConst.SEIKYU_TOUKEI_SUMMARY_KENKOUHOKEN_ID);
		//窓口負担額(POS会計)を取得
		this.seikyuToukeiDailyReceiptKenkouTotalItems = this.hmma021O0Logic.getCopaymentAmountPos(seikyuToukeiDailyReceiptKenkouTotalItems, this.hansokuUserDto.getCompanyCd(), officeCd, GrDate.dateToTimestamp(this.kijyunDate));
		//医療助成合計
		this.seikyuToukeiDailyReceiptIryouTotalItems = this.hmma021O0Logic.seikyuToukeiReceiptSum(this.seikyuToukeiDailyReceiptIryouItems, HmConst.SEIKYU_TOUKEI_SUMMARY_IRYOUZYOSEI_ID);
		//総合計
		this.seikyuToukeiTotalDailyItems = this.hmma021O0Logic.getSeikyuToukeiTotal(this.seikyuToukeiDailyReceiptKenkouTotalItems, this.seikyuToukeiDailyReceiptIryouTotalItems, this.seikyuToukeiDailyPrimaryItemReceiptItems, this.seikyuToukeiDailyZihiTotalItems);
		//総来院人数
		this.totalHeadCount = this.hmma021O0Logic.getTotalHeadCountDays(this.hansokuUserDto.getCompanyCd(), officeCd, GrDate.dateToTimestamp(this.kijyunDate));
	}

	/**
	 * 表作成ボタン（非表示、年・月変更時押される）
	 * @return
	 */
	public Class<?> doCreate() throws ParseException {

		//選択店舗グループ名取得
		this.setTenpoGroupName();

		//店舗来店集計表作成
		this.createAnalyze();

		return null;

	}

	/**
	 * 画面遷移
	 * @return
	 */
	public Class<?> doHmma00000() {

		return Hmma00000Page.class;
	}
	/**
	 * 請求統計表－月別 画面遷移
	 *
	 * @return
	 */
	public Class<?> doHmma021O1(){
		//請求統計表－月別 画面に遷移
		return Hmma021O1Page.class;
	}

	/**
	 * 再集計ボタン処理
	 * @return
	 */
	public Class<?> doCreateSummary(){
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		//実行中タスクの確認
		boolean executionFlag = this.hmma021O0Logic.executionTaskCheck(this.hansokuUserDto.getCompanyCd(), officeCd, this.kijyunDate);
		if(executionFlag) {
			FacesMessageUtil.addErrorMessage("Iapp1238");
			return null;
		}
		//実行処理
		this.hmma021O0Logic.registSeikyuToukeiDTask(this.hansokuUserDto.getCompanyCd(), officeCd, GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"));
		FacesMessageUtil.addErrorMessage("Iapp1239");
		return null;
	}

	/**
	 * カレンダーの初期表示位置
	 * @return
	 */
	private void setCalendarDispIndex() {
		if (this.yearItems.size() <= 5) {
			this.calendarDispIndex = 0;
			return;
		}
		for (int index = 0; index < this.yearItems.size(); index++) {
			if (Integer.valueOf(this.yearItems.get(index).getLabel()).equals(this.year)) {
				Integer retIndex = index - 2;
				if (retIndex < 0) {
					this.calendarDispIndex = 0;
					return;
				} else if (retIndex > this.yearItems.size() - 5) {
					this.calendarDispIndex = this.yearItems.size() - 5;
					return;
				} else {
					this.calendarDispIndex = retIndex;
					return;
				}
			}
		}
		this.calendarDispIndex = 0;
	}

	/**
	 * 日付選択（カレンダー変更時）
	 *
	 * @return
	 */
	private void doSelectOpenDate() {

		//曜日設定
		this.kijyunWeekDsp = GrDate.getDayOfWeek(this.kijyunDate);

		//曜日設定
		this.kijyunWeekDsp = GrDate.getDayOfWeek(this.kijyunDate);

		//年、月設定（月間売上実績に戻った時用）
		this.year = Integer.valueOf(GrDate.dateToStr(this.kijyunDate, "yyyy"));
		this.month = Integer.valueOf(GrDate.dateToStr(this.kijyunDate, "MM"));

		//売上実績集計表作成
		this.createAnalyze();

	}

	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		this.kijyunDate = GrDate.addDate(this.kijyunDate, -1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		this.kijyunDate = GrDate.addDate(this.kijyunDate, 1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate() {

		if (this.selMinDate == null || GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMMDD)
				.compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMMDD)) <= 0) {
			return false;
		} else {
			return true;
		}

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate() {

		if (GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMMDD)
				.compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD)) >= 0) {
			return false;
		} else {
			return true;
		}

	}


	/**
	 * 請求統計日別リスト - レセプト健康保険リストの有無
	 * @return
	 */
	public boolean isSeikyuToukeiDailyReceiptKenkouDisp() {
		if (this.seikyuToukeiDailyReceiptKenkouItems != null && this.seikyuToukeiDailyReceiptKenkouItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 請求統計日別リスト - レセプト医療助成リストの有無
	 * @return
	 */
	public boolean isSeikyuToukeiDailyReceiptIryouDisp() {
		if (this.seikyuToukeiDailyReceiptIryouItems != null && this.seikyuToukeiDailyReceiptIryouItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 請求統計日別リスト - 自費リストの有無
	 * @return
	 */
	public boolean isSeikyuToukeiDailyZihiItemsDisp() {
		if (this.seikyuToukeiDailyZihiItems != null && this.seikyuToukeiDailyZihiItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 健康保険項目 縦サイズ
	 *
	 * @return
	 */
	public int getReceiptKenkouTitleRowspan() {
		if (this.isSeikyuToukeiDailyReceiptKenkouDisp()) {
			int cnt = this.seikyuToukeiDailyReceiptKenkouItems.size();
			return cnt + 1;
		} else {
			return 1;
		}
	}

	/**
	 * 医療助成項目 縦サイズ
	 *
	 * @return
	 */
	public int getReceiptIryouTitleRowspan() {
		if (this.isSeikyuToukeiDailyReceiptIryouDisp()) {
			int cnt = this.seikyuToukeiDailyReceiptIryouItems.size();
			return cnt + 1;
		} else {
			return 1;
		}
	}

	/**
	 * 自費項目 縦サイズ
	 *
	 * @return
	 */
	public int getZihiTitleRowspan() {
		if (this.isSeikyuToukeiDailyZihiItemsDisp()) {
			int cnt = this.seikyuToukeiDailyZihiItems.size();
			return cnt + 1;
		} else {
			return 1;
		}
	}

	/**
	 * CSV出力
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public void doExport() throws Exception {
		// ファイルの生成
		hmma021O0Logic.createExportFile(tmpFolder, this);

		// ファイルパスの取得
		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
				File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);
		this.response.setContentType( "binary/octet-stream" );

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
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
	 * PDF印刷
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		this.pdfPrintFlg = false;

		// tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator
				+ HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//表の列数
		int tableColumnCnt = 17;
		//表の列幅
		int tableWidth[] = {10,20,13,13,13,11,14,9,9,9,9,9,14,14,14,14,14};

		// pdfデータ生成
		this.hmma021O0Logic.createPdf("請求統計表（" + kijyunDate + "）", this.tmpFolder, this.reportUserName,
				GrDate.dateToStr(this.reportDate, "yyyy/MM/dd"), tableColumnCnt, tableWidth, this);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}


	/*----------------------------------------------*/
	/* レイアウト									*/
	/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return HMMAレイアウトHTML 文字列
	 */
	public String getLayout() {
		return HmConst.HMMA_LAYOUT_HTML;
	}

}
