package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Date;
import java.text.DecimalFormat;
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
import jp.co.groony.hm.dto.SeikyuToukeiMonthlySummaryDto;
import jp.co.groony.hm.dto.SeikyuToukeiMonthlySummaryReceiptDto;
import jp.co.groony.hm.web.hmma.hmma000.Hmma00000Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

public class Hmma021O1Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 請求統計月別リスト - レセプト健康保険
	 */
	@PageScope
	public List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiMonthlyReceiptKenkouItems;

	/**
	 * 請求統計月別リスト - レセプト医療助成
	 */
	@PageScope
	public List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiMonthlyReceiptIryouItems;

	/**
	 * 請求統計月別リスト - レセプト健康保険合計
	 */
	@PageScope
	public List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiMonthlyReceiptKenkouTotalItems;

	/**
	 * 請求統計月別リスト - レセプト医療助成合計
	 */
	@PageScope
	public List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiMonthlyReceiptIryouTotalItems;

	/**
	 * 請求統計月別（大項目）リスト - レセプト
	 */
	@PageScope
	public List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiMonthlyPrimaryItemReceiptItems;

	/**
	 * 請求統計月別リスト - 自費
	 */
	@PageScope
	public List<SeikyuToukeiMonthlySummaryDto> seikyuToukeiMonthlyZihiItems;

	/**
	 * 請求統計月別（合計）リスト - 自費
	 */
	@PageScope
	public List<SeikyuToukeiMonthlySummaryDto> seikyuToukeiMonthlyZihiTotalItems;

	/**
	 * 請求統計月別リスト - 総合計
	 */
	@PageScope
	public List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiTotalMonthlyItems;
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
	public boolean monthlySelected;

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

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma021O1Logic hmma021O1Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma021_hmma021O1";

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
	public Class<?> initialize() throws IOException, Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//年リスト取得
		this.yearItems = this.hmma021O1Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());

		//初期年取得(現年)
		if( null == this.year )this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyy"));
		//初期月取得(現月)
		if( null == this.month )this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "MM"));

		//店舗グループセット
		this.initTenpoGroup(false);

		// PDF作成日
		this.reportDate = GrDate.getSysDate();
		// PDF報告者名
		this.reportUserName = this.hansokuUserDto.getHaUserName();
		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		//分析表作成
		this.createAnalyze(false);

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
		if( true == this.monthlySelected ) {
			this.doCreate();
		}

		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			this.doCreate();
		}

		this.monthlySelected = false;
		this.listSelected = false;

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * 集計表作成
	 */
	public void createAnalyze(final boolean initPageFlg)throws ParseException{
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//検索月の設定
		Date tsOpenDate = GrDate.changeDate(year, month, 1);
		Date endDate = GrDate.changeDate(year, month, GrDate.getManthEnd(year, month));

		//健康保険
		this.seikyuToukeiMonthlyReceiptKenkouItems = this.hmma021O1Logic.getSeikyuToukeiMonthlySummaryReceiptKenkouList(this.hansokuUserDto.getCompanyCd(),officeCd,tsOpenDate);
		//医療助成
		this.seikyuToukeiMonthlyReceiptIryouItems = this.hmma021O1Logic.getSeikyuToukeiMonthlySummaryReceiptIryouList(this.hansokuUserDto.getCompanyCd(),officeCd,tsOpenDate);
		//レセコン大項目リスト
		this.seikyuToukeiMonthlyPrimaryItemReceiptItems = this.hmma021O1Logic.getSeikyuToukeiMonthlySummaryReceiptList(this.hansokuUserDto.getCompanyCd(),officeCd,tsOpenDate, HmConst.SEIKYU_TOUKEI_SUMMARY_PRIMARY_ITEM);
		//自費
		this.seikyuToukeiMonthlyZihiItems = this.hmma021O1Logic.getSeikyuToukeiDailySummaryList(this.hansokuUserDto.getCompanyCd(),officeCd,tsOpenDate, HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM);
		//自費合計
		this.seikyuToukeiMonthlyZihiTotalItems = this.hmma021O1Logic.getSeikyuToukeiDailySummaryList(this.hansokuUserDto.getCompanyCd(),officeCd,tsOpenDate, HmConst.SEIKYU_TOUKEI_SUMMARY_PRIMARY_ITEM);
		//健康保険合計
		this.seikyuToukeiMonthlyReceiptKenkouTotalItems = this.hmma021O1Logic.seikyuToukeiReceiptSum(this.seikyuToukeiMonthlyReceiptKenkouItems, HmConst.SEIKYU_TOUKEI_SUMMARY_KENKOUHOKEN_ID);
		//窓口負担額(POS会計)を取得
		this.seikyuToukeiMonthlyReceiptKenkouTotalItems = this.hmma021O1Logic.getCopaymentAmountPos(seikyuToukeiMonthlyReceiptKenkouTotalItems, this.hansokuUserDto.getCompanyCd(), officeCd, GrDate.dateToTimestamp(tsOpenDate), GrDate.dateToTimestamp(endDate));
		//医療助成合計
		this.seikyuToukeiMonthlyReceiptIryouTotalItems = this.hmma021O1Logic.seikyuToukeiReceiptSum(this.seikyuToukeiMonthlyReceiptIryouItems, HmConst.SEIKYU_TOUKEI_SUMMARY_IRYOUZYOSEI_ID);

		//総合計
		this.seikyuToukeiTotalMonthlyItems = this.hmma021O1Logic.getSeikyuToukeiTotal(this.seikyuToukeiMonthlyReceiptKenkouTotalItems, this.seikyuToukeiMonthlyReceiptIryouTotalItems, this.seikyuToukeiMonthlyPrimaryItemReceiptItems, this.seikyuToukeiMonthlyZihiTotalItems);
		//総来院人数
		this.totalHeadCount = this.hmma021O1Logic.getTotalHeadCountDays(this.hansokuUserDto.getCompanyCd(), officeCd, GrDate.dateToTimestamp(tsOpenDate), GrDate.dateToTimestamp(endDate));
	}

	/**
	 * 表作成ボタン（非表示、年・月変更時押される）
	 * @return
	 */
	public Class<?> doCreate()throws ParseException{

		//選択店舗グループ名取得
		this.setTenpoGroupName();

		//店舗来店集計表作成
		this.createAnalyze(true);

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
	 * 請求統計表－日別 画面遷移
	 *
	 * @return
	 */
	public Class<?> doHmma021O0(){
		//請求統計表－日別 画面に遷移
		return Hmma021O0Page.class;
	}

	/**
	 * 再集計ボタン処理
	 * @return
	 */
	public Class<?> doCreateSummary(){
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		//集計対象日付
		Date aggrDate = GrDate.changeDate(this.year, this.month, 1);
		String stAggrDate = GrDate.dateToStr(aggrDate, "yyyyMM");
		//実行中タスクの確認
		boolean executionFlag = this.hmma021O1Logic.executionTaskCheck(this.hansokuUserDto.getCompanyCd(), officeCd, aggrDate);
		if(executionFlag) {
			FacesMessageUtil.addErrorMessage("Iapp1238");
			return null;
		}
		//実行処理
		this.hmma021O1Logic.registSeikyuToukeiDTask(this.hansokuUserDto.getCompanyCd(), officeCd, stAggrDate);
		FacesMessageUtil.addErrorMessage("Iapp1239");
		return null;
	}

	/**
	 * カレンダーの初期表示位置
	 * @return
	 */
	private void setCalendarDispIndex() {
		if(this.yearItems.size() <= 5){
			this.calendarDispIndex = 0;
			return;
		}
		for(int index = 0 ; index < this.yearItems.size() ; index++){
			if(Integer.valueOf(this.yearItems.get(index).getLabel()).equals(this.year)){
				Integer retIndex = index -2;
				if(retIndex < 0){
					this.calendarDispIndex = 0;
					return;
				}else if(retIndex > this.yearItems.size() - 5){
					this.calendarDispIndex = this.yearItems.size() - 5;
					return;
				}else{
					this.calendarDispIndex = retIndex;
					return;
				}
			}
		}
		this.calendarDispIndex = 0;
	}

	/*----------------------------------------------*/
	/* カレンダー ダイナミックプロパティ			*/
	/*----------------------------------------------*/

	/**
	 * カレンダーの年のタイトルの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarTitleStyleClass() {
		if(this.year.equals(Integer.valueOf(this.label))) return "titleNow";
		else return "title";
	}

	/**
	 * カレンダーの１月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJanLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの２月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの３月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの４月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの５月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの６月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの７月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの８月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの９月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１０月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１１月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１２月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJanAOnclick() {
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O1Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O1Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O1Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O1Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O1Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O1Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O1Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O1Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O1Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O1Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O1Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021O1Form'," + this.label + ",12)";
	}

	/**
	 * 請求統計日別リスト - レセプト健康保険リストの有無
	 * @return
	 */
	public boolean isSeikyuToukeiMonthlyReceiptKenkouDisp() {
		if (this.seikyuToukeiMonthlyReceiptKenkouItems != null && this.seikyuToukeiMonthlyReceiptKenkouItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 請求統計日別リスト - レセプト医療助成リストの有無
	 * @return
	 */
	public boolean isSeikyuToukeiMonthlyReceiptIryouDisp() {
		if (this.seikyuToukeiMonthlyReceiptIryouItems != null && this.seikyuToukeiMonthlyReceiptIryouItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 請求統計日別リスト - 自費リストの有無
	 * @return
	 */
	public boolean isSeikyuToukeiMonthlyZihiItemsDisp() {
		if (this.seikyuToukeiMonthlyZihiItems != null && this.seikyuToukeiMonthlyZihiItems.size() > 0) {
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
		if (this.isSeikyuToukeiMonthlyReceiptKenkouDisp()) {
			int cnt = this.seikyuToukeiMonthlyReceiptKenkouItems.size();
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
		if (this.isSeikyuToukeiMonthlyReceiptIryouDisp()) {
			int cnt = this.seikyuToukeiMonthlyReceiptIryouItems.size();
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
		if (this.isSeikyuToukeiMonthlyZihiItemsDisp()) {
			int cnt = this.seikyuToukeiMonthlyZihiItems.size();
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
		hmma021O1Logic.createExportFile(tmpFolder, this);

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
		this.hmma021O1Logic.createPdf("請求統計表（" + this.year + "/" + this.month + "）", this.tmpFolder, this.reportUserName,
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
	public String getLayout(){
		return HmConst.HMMA_LAYOUT_HTML;
	}

}
