/**
 * 売上管理
 * 担当-金種別売上[現金] 画面
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.SalesReportMoneyTypesDto;
import jp.co.groony.hm.dto.SalesReportMoneyTypesTicketDto;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.hm.logic.HmCsvLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 担当-金種別売上[現金]
 *
 * @author abe
 */
public class Hmma021D3Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021D3";

	/*----------------------------------------------*/
	/* PDF印刷										*/
	/*----------------------------------------------*/
	/**
	 * pdfのプリント時にtrue、画面のonloadでpdfを表示する（PDF印刷）
	 */
	@PageScope
	public boolean pdfPrintFlg = false;
	/**
	 * ユーザデータURL（PDF印刷）
	 */
	@PageScope
	public String hmDataUrl = "";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 出力開始年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta;

	/**
	 * 出力開始年月日2
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta_2;

	/**
	 * 出力開始年月日3
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta_3;

	/**
	 * 出力終了年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd;

	/**
	 * 出力終了年月日2
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd_2;

	/**
	 * 出力終了年月日3
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd_3;

	/**
	 * 氏名
	 */
	@PageScope
	public String haUserName;

	/**
	 * 職種
	 */
	@PageScope
	public String haUserRoleName;

	/**
	 * 出力対象月
	 */
	@PageScope
	public String outputMonth;

	/**
	 * 報告者名
	 */
	@PageScope
	public String reportUserName;

	/**
	 * 作成日(現在日付)
	 */
	@PageScope
	public Date reportDate;

	/**
	 * 作成日の曜日
	 */
	@PageScope
	public String reportWeekDsp;


	/**
	 * チケット売上の有無
	 */
	@PageScope
	public boolean existTicketSales;

	/**
	 * チケット売上の数
	 */
	@PageScope
	public int ticketSalesCount;

	/*----------------------------------------------*/
	/* 売上データ									*/
	/*----------------------------------------------*/
	/**
	 * 売上[現金] 月別
	 */
	@PageScope
	public List<SalesReportMoneyTypesDto> salesCashItems;

	/*----------------------------------------------*/
	/* Teeda用(SalesReportMoneyTypesDto)			*/
	/*----------------------------------------------*/
	/**
	 * 売上営業日
	 */
	@PageScope
	@TimestampConverter(pattern="d")
	public Timestamp salOpenDate;
	/**
	 * 総売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long total_sales;
	/**
	 * 総来客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long total_head;
	/**
	 * 金種別売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long total_money;
	/**
	 * 指名技術
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long nominate_tech;
	/**
	 * 指名料
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long nominate_price;
	/**
	 * 指名客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long nominate_count;
	/**
	 * フリー技術
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long free_tech;
	/**
	 * フリー客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long free_count;
	/**
	 * 入会金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long entrance_price;
	/**
	 * 店販金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sell_sales;
	/**
	 * 店販客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sell_count;
	/**
	 * 社販金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long company_sales;
	/**
	 * 社販客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long company_count;
	/**
	 * クレジット売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long total_credit;
	/**
	 * 金券売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long total_ticket;

	/**
	 * チケットごと売上 List
	 */
	@PageScope
	public List<SalesReportMoneyTypesTicketDto> ticketSalesItems;
	/**
	 * チケットごと売上
	 */
	@PageScope
	public SalesReportMoneyTypesTicketDto ticketSales;

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;
	/**
	 * 売上額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long goodsSales;
	/**
	 * 客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long goodsHeadCount;
	/**
	 * コースチケット
	 */
	@PageScope
	public boolean courseTicket;

	/*----------------------------------------------*/
	/* 売上[現金]合計値用							*/
	/*----------------------------------------------*/
	/**
	 * 売上[現金]合計値 データ
	 */
	@PageScope
	public SalesReportMoneyTypesDto totalCashDto;
	/**
	 * 売上[現金]合計値 総売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalCashSales;
	/**
	 * 売上[現金]合計値 総来客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalCashHead;
	/**
	 * 売上[現金]合計値 現金売上(金種別売上)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalCashMoney;
	/**
	 * 売上[現金]合計値 指名技術
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalCashNominateTech;
	/**
	 * 売上[現金]合計値 指名料
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalCashNominatePrice;
	/**
	 * 売上[現金]合計値 指名客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalCashNominateCount;
	/**
	 * 売上[現金]合計値 フリー技術
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalCashFreeTech;
	/**
	 * 売上[現金]合計値 フリー客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalCashFreeCount;
	/**
	 * 売上[現金]合計値 入会金
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalCashEntrancePrice;
	/**
	 * 売上[現金]合計値 店販金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalCashSellSales;
	/**
	 * 売上[現金]合計値 店販客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalCashSellCount;
	/**
	 * 売上[現金]合計値 社販金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalCashCompanySales;
	/**
	 * 売上[現金]合計値 社販客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalCashCompanyCount;
	/**
	 * 売上[現金]合計値 チケットごと売上
	 */
	@PageScope
	public List<SalesReportMoneyTypesTicketDto>	totalTicketCashItems;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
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

	/**
	 * 基準月
	 */
	@PageScope
	public String kijyuntuki;

	/**
	 * 担当者リスト
	 */
	@PageScope
	public List<FormListDto> schHaUserIdItems;

	/**
	 * 担当者
	 */
	@SubapplicationScope
	public String schHaUserId;


	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 月間リスト選択した事を示すフラグ（年リストOR月リスト）
	 */
	@PageScope
	public boolean monthlySelected;

	/**
	 * 店舗グループ選択フラグ
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 担当者選択フラグ
	 */
	@PageScope
	public boolean haUserListSelected;

	/**
	 * データ検索フラグ(検索を行っていない場合は false)
	 */
	@PageScope
	public boolean searchDataFlag;

	/*----------------------------------------------*/
	/* メンバ変数 									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma021D3Logic hmma021D3Logic;

	/*----------------------------------------------*/
	/* メソッド 									*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 * @throws IOException, Exception
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		// 年リスト取得
		this.yearItems = this.hmma021D3Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
		// 初期年取得(現年)
		if( null == this.year )
			this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyy"));
		// 初期月取得(現月)
		if( null == this.month )
			this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "MM"));
//		// 出力年取得
//		if(this.year != Integer.valueOf(GrDate.timestampToStr(this.analyzeSta,"yyyy"))){
//			this.year = Integer.valueOf(GrDate.timestampToStr(GrDate.addDate(this.analyzeSta, 0),"yyyy"));
//		}
//		// 出力月取得
//		if( this.month != Integer.valueOf(GrDate.timestampToStr(this.analyzeSta,"MM")))
//			this.month = Integer.valueOf(GrDate.timestampToStr(GrDate.addDate(this.analyzeSta, 0),"MM"));

		// 店舗グループセット
		this.initTenpoGroup(false);

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		// データ検索処理
		this.doSerch();

		//予約変更履歴カスタマイズ判定
		this.reservationChangeLogFlg = this.hmCommonLogic.isCustomizeReservationChangeLog(this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * 描画前処理
	 * @return Class
	 */
	public Class<?> prerender() throws ParseException{

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.searchDataFlag = false;	// データ検索フラグ

		// カレンダー日付選択時処理
		if( true == this.monthlySelected ) {
			this.doSerch();
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
			/* Add start n.shinki 担当別営業報告スタッフ表示 */
			this.schHaUserIdItems = null;
			/* Add end n.shinki 担当別営業報告スタッフ表示 */
		}

		// 店舗切替時処理
		if( true == this.listSelected ){
			// 選択店舗グループ名取得
			if( !GrStr.isBlank(this.schTenpoGroup) )
				this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

			this.schHaUserId = null;
			this.schHaUserIdItems = null;
		}

		// 担当者選択
		if( true == this.haUserListSelected ) {
			this.doSerch();
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}
		this.monthlySelected = false;
		this.listSelected = false;
		this.haUserListSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		// カレンダー初期位置設定
		this.setCalendarDispIndex();

		// 検索対象月の日付を生成
		Calendar stCal = Calendar.getInstance();
		stCal.clear();
		stCal.set(this.year, this.month - 1, 1);		// 当月始
		Calendar edCal = (Calendar)stCal.clone();
		if(this.isThisMonth()){
			edCal.set(Calendar.DATE, Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd")) );	//昨日
		}else{
			edCal.set(Calendar.DATE, edCal.getActualMaximum(Calendar.DAY_OF_MONTH));	// 当月末
		}

		Timestamp tsDate = GrDate.calendarToTimestamp(stCal);
		Timestamp edData = GrDate.calendarToTimestamp(edCal);

		// 基準日初期値セット
		if( null == this.kijyunDate ){
			if(this.isCustomizeDefaultToday()){
				this.kijyunDate = GrDate.getSysDate();
			}else{
				this.kijyunDate = GrDate.addDate(GrDate.getSysDate(), -1);
			}
		}

		// 出力開始日・終了日をセット
		if(this.analyzeSta == null){
			if(this.analyzeSta_2 == null && this.analyzeEnd_3 == null){
				if(this.kijyunDateStart != null){
					this.analyzeSta = new Timestamp(this.kijyunDateStart.getTime());
					this.analyzeEnd = new Timestamp(this.kijyunDateEnd.getTime());
				}
				else {
					if(this.month != Integer.valueOf(GrDate.timestampToStr(edData,"MM"))){
						this.analyzeSta = edData;
						this.analyzeEnd = edData;
					}
					else {
						this.analyzeSta = edData;
						this.analyzeEnd = edData;
					}
				}
			}
		}
		// 当月末日を表示するためセット
		if( this.month != Integer.valueOf(GrDate.timestampToStr(this.analyzeSta,"MM"))){
			this.analyzeSta = edData;
			this.analyzeSta_2 = edData;
			this.analyzeSta_3 = edData;
		}

		if( this.month != Integer.valueOf(GrDate.timestampToStr(this.analyzeEnd,"MM"))){
			this.analyzeEnd = edData;
			this.analyzeEnd_2 = edData;
			this.analyzeEnd_3 = edData;
		}

		// 担当者リスト作成
		if(null == this.schHaUserIdItems) {
//			this.schHaUserIdItems = this.hmma021D3Logic.getHaUserNameFormList(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.schTenpoGroup));
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			this.schHaUserIdItems = this.hmma021D3Logic.getHaUserNameFormList(this.getHansokuUserDto().getCompanyCd(), officeCd, tsDate, GrDate.calendarToTimestamp(edCal));
			/* Add start n.shinki 担当別営業報告スタッフ表示 */
			int exist=0;
			for ( int i = 0; i < this.schHaUserIdItems.size(); ++i ) {
				//選択されている担当者がリストに存在する場合
				if (this.schHaUserIdItems.get(i).getValue().equals(this.schHaUserId)){
					exist ++;
					break;
				}
			}
			if ( exist == 0 ){
				this.schHaUserId = null;
			}
			/* Add start n.shinki 担当別営業報告スタッフ表示 */
		}

		if(null != this.schHaUserId)
			this.searchDataFlag = true;	// データ検索フラグ

		return null;
	}

	/**
	 * データ検索処理
	 * @return
	 * @throws ParseException
	 * @throws NumberFormatException
	 */
	private void doSerch() throws NumberFormatException, ParseException {

		if(null == this.schHaUserId)
			return;

		// 選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )
			this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		// 年リスト+月リストから基準月セット
		if( this.month <= 9 ){
			this.kijyuntuki = Integer.toString(this.year) + "/0" + Integer.toString(this.month);
		}else{
			this.kijyuntuki = Integer.toString(this.year) + "/" + Integer.toString(this.month);
		}

		// 出力対象月
		this.outputMonth = this.kijyuntuki;
		// 報告者名
		this.reportUserName = this.hansokuUserDto.getHaUserName();
		// 作成日
		this.reportDate = GrDate.getSysDate();
		// 曜日取得
		this.reportWeekDsp = GrDate.getDayOfWeek( this.reportDate );
		// 会社コード
		Integer companyCd = this.hansokuUserDto.getCompanyCd();
		// 店舗コード
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 検索対象月の日付を生成
		Calendar stCal = Calendar.getInstance();
		stCal.clear();
		stCal.set(this.year, this.month - 1, 1);		// 当月始
		Calendar edCal = (Calendar)stCal.clone();
		if(this.isThisMonth()){
			edCal.set(Calendar.DATE, Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd")) );	//昨日
		}else{
			edCal.set(Calendar.DATE, edCal.getActualMaximum(Calendar.DAY_OF_MONTH));	// 当月末
		}

		Timestamp tsDate = GrDate.calendarToTimestamp(stCal);
		Timestamp edData = GrDate.calendarToTimestamp(edCal);

		// 基準日初期値セット
		if( null == this.kijyunDate ){
			if(this.isCustomizeDefaultToday()){
				this.kijyunDate = GrDate.getSysDate();
			}else{
				this.kijyunDate = GrDate.addDate(GrDate.getSysDate(), -1);
			}
		}

		// 出力開始日・終了日をセット
		if(this.analyzeSta == null){
			if(this.analyzeSta_2 == null && this.analyzeEnd_3 == null){
				if(this.kijyunDateStart != null){
					this.analyzeSta = new Timestamp(this.kijyunDateStart.getTime());
					this.analyzeEnd = new Timestamp(this.kijyunDateEnd.getTime());
				}
				else {
					if(this.month != Integer.valueOf(GrDate.timestampToStr(edData,"MM"))){
						this.analyzeSta = edData;
						this.analyzeEnd = edData;
					}
					else {
						this.analyzeSta = edData;
						this.analyzeEnd = edData;
					}
				}
			}
		}
		// 当月末日を表示するためセット
		if( this.month != Integer.valueOf(GrDate.timestampToStr(this.analyzeSta,"MM"))){
			this.analyzeSta = edData;
			this.analyzeSta_2 = edData;
			this.analyzeSta_3 = edData;
		}

		if( this.month != Integer.valueOf(GrDate.timestampToStr(this.analyzeEnd,"MM"))){
			this.analyzeEnd = edData;
			this.analyzeEnd_2 = edData;
			this.analyzeEnd_3 = edData;
		}

//		//売上集計作成
//		this.hmma021D3Logic.createSalesDailySummary(companyCd, officeCd, GrDate.timestampToStr(tsDate, "yyyyMMdd"), GrDate.timestampToStr(GrDate.calendarToTimestamp(edCal), "yyyyMMdd"), this.getHansokuUserDto().getHaUserId());

		// 担当者リスト作成
		if(null == this.schHaUserIdItems) {
			this.schHaUserIdItems = this.hmma021D3Logic.getHaUserNameFormList(companyCd, officeCd, tsDate, GrDate.calendarToTimestamp(edCal));
		}

		// 職種
		this.haUserRoleName = this.hmma021D3Logic.selectUserRoleName(companyCd, this.schHaUserId);
		if(null == this.haUserRoleName)
			this.haUserRoleName = "－";

		// 氏名(担当者の氏名)
		this.haUserName = null;
		for(FormListDto userDto : this.schHaUserIdItems) {
			if(this.schHaUserId.equals(userDto.getValue())) {
				this.haUserName = userDto.getLabel();
				break;
			}
		}
		if(null == this.haUserName)
			return;

		// 売上[現金] 月別
		this.salesCashItems = new ArrayList<SalesReportMoneyTypesDto>(28);

		// コースチケット名称(月別) 取得
		List<GoodsDto> goodsCourseList = this.hmma021D3Logic.selectTantouSalesCourseTicketName(companyCd, officeCd, tsDate, GrDate.calendarToTimestamp(edCal), this.schHaUserId);

		// チャージチケット名称(月別) 取得
		List<GoodsDto> goodsChargeList = this.hmma021D3Logic.selectTantouSalesChargeTicketName(companyCd, officeCd, tsDate, GrDate.calendarToTimestamp(edCal), this.schHaUserId);

		// チケット売上数
		this.ticketSalesCount = goodsCourseList.size() + goodsChargeList.size();
		if(0 < this.ticketSalesCount)
			this.existTicketSales = true;	// チケット売上 有り
		else
			this.existTicketSales = false;

		List<SalesReportMoneyTypesDto> salesReportCashDtoList = this.hmma021D3Logic.selectTantouSalesProceedsCashDays2(companyCd, officeCd, tsDate, edData, this.schHaUserId);

		while( 0 >= stCal.compareTo(edCal) ) {

			// 現金売上
			//SalesReportMoneyTypesDto salesReportCashDto = this.hmma021D3Logic.selectTantouSalesProceedsCashDays(companyCd, officeCd, tsDate, this.schHaUserId);
			SalesReportMoneyTypesDto salesReportCashDto = null;
			for(SalesReportMoneyTypesDto listDto : salesReportCashDtoList) {
				if(tsDate.equals(listDto.getSalOpenDate())) {
					salesReportCashDto = listDto;
					break;
				}
			}
			if(null == salesReportCashDto) {
				salesReportCashDto = new SalesReportMoneyTypesDto();
			}
			salesReportCashDto.setSalOpenDate(tsDate);

			// チケットごと売上
			List<SalesReportMoneyTypesTicketDto> ticketCashList = new ArrayList<SalesReportMoneyTypesTicketDto>();

			// コースチケット
			for(GoodsDto goodsDto : goodsCourseList) {

				// 現金
				SalesReportMoneyTypesTicketDto salesCash = this.hmma021D3Logic.selectTantouSalesCourseTicketCashDays(companyCd, officeCd, tsDate, this.schHaUserId, goodsDto.getGdsGoodsId());

				SalesReportMoneyTypesTicketDto cashTicketItem = new SalesReportMoneyTypesTicketDto();
				cashTicketItem.setCourseTicket(true);
				cashTicketItem.setGoodsId(goodsDto.getGdsGoodsId());
				cashTicketItem.setGoodsName(goodsDto.getGdsGoodsName());
				cashTicketItem.setGoodsSales(salesCash.getGoodsSales());
				cashTicketItem.setGoodsHeadCount(salesCash.getGoodsHeadCount());

				ticketCashList.add(cashTicketItem);

			}

			// チャージチケット
			for(GoodsDto goodsDto : goodsChargeList) {

				// 現金
				SalesReportMoneyTypesTicketDto salesCash = this.hmma021D3Logic.selectTantouSalesChargeTicketCashDays(companyCd, officeCd, tsDate, this.schHaUserId, goodsDto.getGdsGoodsId());

				SalesReportMoneyTypesTicketDto cashTicketItem = new SalesReportMoneyTypesTicketDto();
				cashTicketItem.setCourseTicket(false);
				cashTicketItem.setGoodsId(goodsDto.getGdsGoodsId());
				cashTicketItem.setGoodsName(goodsDto.getGdsGoodsName());
				cashTicketItem.setGoodsSales(salesCash.getGoodsSales());
				cashTicketItem.setGoodsHeadCount(salesCash.getGoodsHeadCount());

				ticketCashList.add(cashTicketItem);

			}

			// 現金
			salesReportCashDto.setTicketSalesItems(ticketCashList);
			salesReportCashDto.setTicketSalesCount(ticketCashList.size());
			this.salesCashItems.add(salesReportCashDto);

			stCal.add(Calendar.DATE, 1);	// 1日加算
			tsDate = GrDate.calendarToTimestamp(stCal);

		}

		// 売上[現金] 合計値算出
		this.totalCashSales = 0L;			// 売上[現金]合計値 総売上
		this.totalCashHead = 0L;			// 売上[現金]合計値 総来客数
		this.totalCashMoney = 0L;			// 売上[現金]合計値 現金売上
		this.totalCashNominateTech = 0L;	// 売上[現金]合計値 指名技術
		this.totalCashNominatePrice = 0L;	// 売上[現金]合計値 指名料
		this.totalCashNominateCount = 0L;	// 売上[現金]合計値 指名客数
		this.totalCashFreeTech = 0L;		// 売上[現金]合計値 フリー技術
		this.totalCashFreeCount = 0L;		// 売上[現金]合計値 フリー客数
		this.totalCashEntrancePrice = 0L;	// 売上[現金]合計値 入会金
		this.totalCashSellSales = 0L;		// 売上[現金]合計値 店販金額
		this.totalCashSellCount = 0L;		// 売上[現金]合計値 店販客数
		this.totalCashCompanySales = 0L;	// 売上[現金]合計値 社販金額
		this.totalCashCompanyCount = 0L;	// 売上[現金]合計値 社販客数
		// 売上[現金]合計値 チケットごと売上
		this.totalTicketCashItems = new ArrayList<SalesReportMoneyTypesTicketDto>();

		for(SalesReportMoneyTypesDto salesDto : this.salesCashItems) {
			this.totalCashSales += salesDto.getTotal_sales();				// 売上[現金]合計値 総売上
			this.totalCashHead += salesDto.getTotal_head();					// 売上[現金]合計値 総来客数
			this.totalCashMoney += salesDto.getTotal_money();				// 売上[現金]合計値 現金売上
			this.totalCashNominateTech += salesDto.getNominate_tech();		// 売上[現金]合計値 指名技術
			this.totalCashNominatePrice += salesDto.getNominate_price();	// 売上[現金]合計値 指名料
			this.totalCashNominateCount += salesDto.getNominate_count();	// 売上[現金]合計値 指名客数
			this.totalCashFreeTech += salesDto.getFree_tech();				// 売上[現金]合計値 フリー技術
			this.totalCashFreeCount += salesDto.getFree_count();			// 売上[現金]合計値 フリー客数
			this.totalCashEntrancePrice += salesDto.getEntrance_price();	// 売上[現金]合計値 入会金
			this.totalCashSellSales += salesDto.getSell_sales();			// 売上[現金]合計値 店販金額
			this.totalCashSellCount += salesDto.getSell_count();			// 売上[現金]合計値 店販客数
			this.totalCashCompanySales += salesDto.getCompany_sales();		// 売上[現金]合計値 社販金額
			this.totalCashCompanyCount += salesDto.getCompany_count();		// 売上[現金]合計値 社販客数
			// 売上[現金]合計値 チケットごと売上
			List<SalesReportMoneyTypesTicketDto> itemList = salesDto.getTicketSalesItems();
			if(null != itemList) {
				if(0 == this.totalTicketCashItems.size() &&  0 < itemList.size() ) {
					for(int i=0 ; i < itemList.size(); i++) {
						SalesReportMoneyTypesTicketDto tmpItem = new SalesReportMoneyTypesTicketDto();
						tmpItem.setGoodsHeadCount(0L);
						tmpItem.setGoodsSales(0L);
						this.totalTicketCashItems.add(tmpItem);
					}
				}
				int index = 0;
				for(SalesReportMoneyTypesTicketDto srcItem : itemList) {
					SalesReportMoneyTypesTicketDto totalItem = this.totalTicketCashItems.get(index);
					index++;

					totalItem.setGoodsSales(srcItem.getGoodsSales() + totalItem.getGoodsSales());
					totalItem.setGoodsHeadCount(srcItem.getGoodsHeadCount() + totalItem.getGoodsHeadCount());
					totalItem.setCourseTicket(srcItem.isCourseTicket());
					totalItem.setGoodsId(srcItem.getGoodsId());
					totalItem.setGoodsName(srcItem.getGoodsName());
				}
			}
		}

		// 売上[現金]合計値 データ
		this.totalCashDto = new SalesReportMoneyTypesDto ();
		this.totalCashDto.setTotal_sales(this.totalCashSales);
		this.totalCashDto.setTotal_head(this.totalCashHead);
		this.totalCashDto.setTotal_money(this.totalCashMoney);
		this.totalCashDto.setNominate_tech(this.totalCashNominateTech);
		this.totalCashDto.setNominate_price(this.totalCashNominatePrice);
		this.totalCashDto.setNominate_count(this.totalCashNominateCount);
		this.totalCashDto.setFree_tech(this.totalCashFreeTech);
		this.totalCashDto.setFree_count(this.totalCashFreeCount);
		this.totalCashDto.setEntrance_price(this.totalCashEntrancePrice);
		this.totalCashDto.setSell_sales(this.totalCashSellSales);
		this.totalCashDto.setSell_count(this.totalCashSellCount);
		this.totalCashDto.setCompany_sales(this.totalCashCompanySales);
		this.totalCashDto.setCompany_count(this.totalCashCompanyCount);
		this.totalCashDto.setTicketSalesItems(this.totalTicketCashItems);
		this.totalCashDto.setTicketSalesCount(this.totalTicketCashItems.size());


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

	/**
	 * CSV出力
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public void doExport() throws Exception {

		if (this.salesCashItems != null && !this.salesCashItems.isEmpty()) {

			HmCsvInterface impl = new HmCsvByPaymentImpl(this.totalTicketCashItems,
					this.salesCashItems, this.totalCashDto,
					HmCsvByPaymentImpl.SelectType.TYPE_CASH, this.reportDate, false,
					false, this.existTicketSales);

			// CSVファイル出力パスの作成
			StringBuilder builder = new StringBuilder(
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
			builder.append(File.separator);
			builder.append(HmConst.SALES_TOTAL_CHART_FOLDER_NAME);
			builder.append(File.separator);
			builder.append(this.tmpFolder);

			// ディレクトリパス
			String dir = builder.toString();

			builder.append(File.separator);
			builder.append(HmConst.EXPDATA_CSV_PATH);

			// ブラウザ用ファイル名
			String browser = getEncodedStringByBrowser(HmConst.EXPDATA_CSV_PATH);

			// CSV出力ロジックのインスタンス
			HmCsvLogic csvLogic = new HmCsvLogic(this.facesContext, this.response, impl);

			// CSV出力
			csvLogic.execute(dir, builder.toString(), browser);
		}

	}

	/**
	 * PDF印刷
	 *
	 * @return なし
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		if(true != this.searchDataFlag)
			return null;

		this.pdfPrintFlg = false;

		// tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		// pdfデータ生成
		this.hmma021D3Logic.createPdf( "担当売上報告－金種別売上－現金売上 (" + this.outputMonth + ")",
										this.tmpFolder,
										this.haUserName,		// 氏名
										this.haUserRoleName,	// 職種
										this.outputMonth,		// 年月
										this.reportUserName,	// 報告者
										GrDate.dateToStr( this.reportDate, "yyyy/MM/dd") + "(" + this.reportWeekDsp + ")",	// 作成日
										this.salesCashItems,
										this.totalCashDto);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/
	/**
	 * 店舗切り替えボタン表示可否判定
	 * @return true:表示、false:非表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			// 表示
			return true;
		}else{
			// 非表示
			return false;
		}

	}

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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D3Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D3Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D3Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D3Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D3Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D3Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D3Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D3Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D3Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D3Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D3Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D3Form'," + this.label + ",12)";
	}

	/**
	 * チケット売上[現金]の列数プロパティ
	 * @return チケット売上の列数(チケット数×2)
	 */
	public int getTicketCashSalesColumnColspan() {
		int columnNum = this.ticketSalesCount * 2;
		return columnNum;
    }

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return レイアウトファイル名
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month - 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month + 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

//		Date workDate = GrDate.changeDate(this.year, this.month, 1);
//		if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMM)) <= 0){
//			return false;
//		}else{
//			return true;
//		}

		return true;

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate(){

		//対象日が1日の場合、前月表示になるため月に+ 1した日付
		Date nextDate = GrDate.changeDate(this.year, this.month + 1, 1);

		Date workDate = GrDate.changeDate(this.year, this.month, 1);
		//基準年月が今月か？
		if (this.isThisMonth()) {

			if (GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM)
					.compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMM)) >= 0) {
				return false;
			//現在日付が1日の場合次へボタン不可
			} else if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		} else {
			//現在日付が1日の場合次へボタン不可
			if(GrDate.dateToStr(nextDate, HmConst.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		}
	}
}
