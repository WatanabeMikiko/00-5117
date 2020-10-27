/**
 * 売上管理
 * 店舗-割引 画面
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DiscountTicketDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.SalesReportDiscountDto;
import jp.co.groony.hm.dto.SalesReportDiscountGoodsDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketGoodsDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketTotalDto;
import jp.co.groony.hm.dto.SalesReportDiscountTotalDto;
import jp.co.groony.hm.dto.SpecialDiscountDto;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.hm.logic.HmCsvLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 店舗-割引
 *
 * @author abe
 */
public class Hmma021C4Page extends Hmma021Page {


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021C4";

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
	 * 出力終了年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd;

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

	/*----------------------------------------------*/
	/* 特別クーポン割引 名称						*/
	/*----------------------------------------------*/
	/**
	 * 特別クーポン割引(商品割引) 名称
	 */
	@PageScope
	public List<SpecialDiscountDto> spGoodsNameItems;
	/**
	 * 特別クーポン割引(合計割引) 名称
	 */
	@PageScope
	public List<SpecialDiscountDto> spTotalNameItems;

	/*----------------------------------------------*/
	/* 割引券割引 名称						*/
	/*----------------------------------------------*/
	/**
	 * 割引券割引(商品割引) 名称
	 */
	@PageScope
	public List<DiscountTicketDto> dtGoodsTitleItems;
	/**
	 * 割引券割引(合計割引) 名称
	 */
	@PageScope
	public List<DiscountTicketDto> dtTotalTitleItems;

	/*----------------------------------------------*/
	/* 割引データ									*/
	/*----------------------------------------------*/
	/**
	 * 割引 月別
	 */
	@PageScope
	public List<SalesReportDiscountDto> salesDiscountItems;

	/*----------------------------------------------*/
	/* Teeda用(SalesReportDiscountDto)				*/
	/*----------------------------------------------*/
	/**
	 * 売上営業日
	 */
	@PageScope
	@TimestampConverter(pattern="d")
	public Timestamp salOpenDate;
	/**
	 * 総割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long discount_all;
	/**
	 * 総来客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long total_head;
	/**
	 * 一般割引 技術割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long discount_tech;
	/**
	 * 一般割引 店販割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long discount_sell;
	/**
	 * 一般割引 チケット割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long discount_ticket;
	/**
	 * 一般割引 合計割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long discount_total;
	/**
	 * POSクーポン割引 技術割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long discount_coupon_tech;
	/**
	 * POSクーポン割引 店販割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long discount_coupon_sell;
	/**
	 * POSクーポン割引 チケット割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long discount_coupon_ticket;
	/**
	 * POSクーポン割引 合計割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long coupon_total;
	/**
	 * ポイント割引 合計割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long use_point;
	/**
	 * 社販割引 合計割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long discount_company;

	/**
	 * マイレージ割引 合計割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long discount_kokyaku_mileage;


	/**
	 * 特定クーポン(商品割引)割引 List
	 */
	@PageScope
	public List<SalesReportDiscountGoodsDto> specialGoodsItems;
	/**
	 * 特定クーポン(商品割引)割引
	 */
	@PageScope
	public SalesReportDiscountGoodsDto specialGoods;

	/**
	 * 特定クーポン(合計割引)割引 List
	 */
	@PageScope
	public List<SalesReportDiscountTotalDto> specialTotalItems;
	/**
	 * 特定クーポン(合計割引)割引
	 */
	@PageScope
	public SalesReportDiscountTotalDto specialTotal;

	/**
	 * 特定クーポン割引名称
	 */
	@PageScope
	public String	specialDiscountName;
	/**
	 * 特定クーポン 技術割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long	spDiscountTech;
	/**
	 * 特定クーポン 店販割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long	spDiscountSell;
	/**
	 * 特定クーポン チケット割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long	spDiscountTicket;
	/**
	 * 特定クーポン 合計割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long	spDiscount;


	/**
	 * 割引券(商品割引)割引 List
	 */
	@PageScope
	public List<SalesReportDiscountTicketGoodsDto> discountTicketGoodsItems;
	/**
	 * 割引券(商品割引)割引
	 */
	@PageScope
	public SalesReportDiscountTicketGoodsDto discountTicketGoods;

	/**
	 * 割引券(合計割引)割引 List
	 */
	@PageScope
	public List<SalesReportDiscountTicketTotalDto> discountTicketTotalItems;
	/**
	 * 割引券(合計割引)割引
	 */
	@PageScope
	public SalesReportDiscountTicketTotalDto discountTicketTotal;

	/**
	 * 割引券割引名称
	 */
	@PageScope
	public String discountTicketTitle;
	/**
	 * 割引券 技術割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long	discountTicketTech;
	/**
	 * 割引券 店販割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long	discountTicketSell;
	/**
	 * 割引券 チケット割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long	discountTicketTicket;
	/**
	 * 割引券 合計割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long	discountTicketAll;


	/*----------------------------------------------*/
	/* 割引 合計値用								*/
	/*----------------------------------------------*/
	/**
	 * 割引 合計値 データ
	 */
	@PageScope
	public SalesReportDiscountDto totalDiscountDto;
	/**
	 * 総割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalDiscountAll;
	/**
	 * 総来客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalHead;
	/**
	 * 一般割引 技術割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalDiscountTech;
	/**
	 * 一般割引 店販割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalDiscountSell;
	/**
	 * 一般割引 チケット割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalDiscountTicket;
	/**
	 * 一般割引 合計割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalDiscountTotal;
	/**
	 * POSクーポン割引 技術割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalDiscountCouponTech;
	/**
	 * POSクーポン割引 店販割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalDiscountCouponSell;
	/**
	 * POSクーポン割引 チケット割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalDiscountCouponTicket;
	/**
	 * POSクーポン割引 合計割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalCouponTotal;
	/**
	 * ポイント割引 合計割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalUsePoint;

	/**
	 * 社販割引 合計割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalDiscountCompany;

	/**
	 * マイレージ割引 合計割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalDiscountKm;

	/**
	 * 特定クーポン(商品割引)割引
	 */
	@PageScope
	public List<SalesReportDiscountGoodsDto>	totalSpecialGoodsItems;

	/**
	 * 特定クーポン(合計割引)割引
	 */
	@PageScope
	public List<SalesReportDiscountTotalDto>	totalSpecialTotalItems;

	/**
	 * 割引券(商品割引)割引
	 */
	@PageScope
	public List<SalesReportDiscountTicketGoodsDto>	totalDiscountTicketGoodsItems;

	/**
	 * 割引券(合計割引)割引
	 */
	@PageScope
	public List<SalesReportDiscountTicketTotalDto>	totalDiscountTicketTotalItems;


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

	/*----------------------------------------------*/
	/* メンバ変数 									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma021C4Logic hmma021C4Logic;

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
		this.yearItems = this.hmma021C4Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
		//出力期間のチェック
		if (this.analyzeSta == null)
			this.analyzeSta = GrDate.addDate(GrDate.getSysTimestamp(), -1);
		if (this.analyzeEnd == null)
			this.analyzeEnd = GrDate.addDate(GrDate.getSysTimestamp(), -1);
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
	public Class<?> prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// カレンダー日付選択時処理
		if( true == this.monthlySelected ) {
			this.doSerch();
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		// 店舗切替時処理
		if( true == this.listSelected ){
			this.doSerch();
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		this.listSelected = false;
		this.monthlySelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		// カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}


	/**
	 * データ検索処理
	 * @return
	 */
	private void doSerch() {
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
//		this.outputMonth = this.kijyuntuki;
		// 報告者名
		this.reportUserName = this.hansokuUserDto.getHaUserName();
		// 作成日
		this.reportDate = GrDate.getSysDate();
		// 曜日取得
		this.reportWeekDsp = GrDate.getDayOfWeek( this.reportDate );
		// オフィスコード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		// 会社コード
		Integer companyCd = this.hansokuUserDto.getCompanyCd();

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
		Timestamp endTs = GrDate.calendarToTimestamp(edCal);
		this.kijyuntuki = Integer.toString(this.year) + "/" + Integer.toString(this.month);
		// 出力対象月
		this.outputMonth = this.kijyuntuki;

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
					if(this.month != Integer.valueOf(GrDate.timestampToStr(endTs,"MM"))){
						this.analyzeSta = endTs;
						this.analyzeEnd = endTs;
					}
					else {
						this.analyzeSta = endTs;
						this.analyzeEnd = endTs;
					}
				}
			}
		}

		// 当月末日を表示するためセット
		if( this.month != Integer.valueOf(GrDate.timestampToStr(this.analyzeSta,"MM"))){
			this.analyzeSta = endTs;
			this.analyzeSta_2 = endTs;
			this.analyzeSta_3 = endTs;
		}

		if( this.month != Integer.valueOf(GrDate.timestampToStr(this.analyzeEnd,"MM"))){
			this.analyzeEnd = endTs;
			this.analyzeEnd_2 = endTs;
			this.analyzeEnd_3 = endTs;
		}

		//this.realTimeSummaryFlg = this.hmma021C4Logic.isRealTimeSummary(companyCd, GrDate.timestampToStr(tsDate, "yyyyMMdd"));

//		//売上集計作成
//		this.hmma021C4Logic.createSalesDailySummary(companyCd, officeCd, GrDate.timestampToStr(tsDate, "yyyyMMdd"), GrDate.timestampToStr(GrDate.calendarToTimestamp(edCal), "yyyyMMdd"), this.getHansokuUserDto().getHaUserId());

		if (hmma021C4Logic.isNoExecuteWebSalesDailySummary(this.hansokuUserDto.getCompanyCd())) {
			//未集計データの有無を確認
			this.salesUnattended = this.hmma021C4Logic.isSalesUnattended(companyCd, officeCd, GrDate.timestampToStr(tsDate, "yyyyMMdd"), GrDate.timestampToStr(GrDate.calendarToTimestamp(edCal), "yyyyMMdd"), this.hansokuUserDto.getHaUserId());
		}

		// 割引 月別
		this.salesDiscountItems = new ArrayList<SalesReportDiscountDto>(28);

		// 特別クーポン割引(商品割引) 名称取得
		this.spGoodsNameItems = this.hmma021C4Logic.selectSalesGoodsSpecialDiscountName(companyCd, officeCd, tsDate, GrDate.calendarToTimestamp(edCal));

		// 特別クーポン割引(合計割引) 名称取得
		this.spTotalNameItems = this.hmma021C4Logic.selectSalesTotalSpecialDiscountName(companyCd, officeCd, tsDate, GrDate.calendarToTimestamp(edCal));

		// 割引券割引(商品割引) 名称取得
		this.dtGoodsTitleItems = this.hmma021C4Logic.selectSalesGoodsDiscountTicketTitle(companyCd, officeCd, tsDate, GrDate.calendarToTimestamp(edCal));

		// 割引券割引(合計割引) 名称取得
		this.dtTotalTitleItems = this.hmma021C4Logic.selectSalesTotalDiscountTicketTitle(companyCd, officeCd, tsDate, GrDate.calendarToTimestamp(edCal));

		while( 0 >= stCal.compareTo(edCal) ) {

			// 店舗ごと日別 割引 取得
			SalesReportDiscountDto salesReportDiscountDto = this.hmma021C4Logic.selectSalesDiscountDays(companyCd, officeCd, tsDate);
			salesReportDiscountDto.setSalOpenDate(tsDate);

			// 特別クーポン割引(商品割引)
			List<SalesReportDiscountGoodsDto> specialGoodsItems = new ArrayList<SalesReportDiscountGoodsDto>();
			for(SpecialDiscountDto spGoodsName : spGoodsNameItems) {

				// 特別クーポン割引(商品割引) 取得
				SalesReportDiscountGoodsDto spGoodsItem =
						this.hmma021C4Logic.selectSalesGoodsSpecialDiscountDays(companyCd, officeCd, tsDate, spGoodsName.getSpecialDiscountId());

				spGoodsItem.setSpecialDiscountId(spGoodsName.getSpecialDiscountId());		// 特別クーポン割引ID
				spGoodsItem.setSpecialDiscountName(spGoodsName.getSpecialDiscountName());	// 特別クーポン割引名称
				specialGoodsItems.add(spGoodsItem);

			}	// End of for

			// 特別クーポン割引(合計割引)
			List<SalesReportDiscountTotalDto> specialTotalItems = new ArrayList<SalesReportDiscountTotalDto>();
			for(SpecialDiscountDto spTotalName : spTotalNameItems) {

				// 特別クーポン割引(合計割引) 取得
				SalesReportDiscountTotalDto spTotalItem =
					this.hmma021C4Logic.selectSalesTotalSpecialDiscountDays(companyCd, officeCd, tsDate, spTotalName.getSpecialDiscountId());

				spTotalItem.setSpecialDiscountId(spTotalName.getSpecialDiscountId());
				spTotalItem.setSpecialDiscountName(spTotalName.getSpecialDiscountName());
				specialTotalItems.add(spTotalItem);

			}	// End of for

			salesReportDiscountDto.setSpecialGoodsItems(specialGoodsItems);
			salesReportDiscountDto.setSpecialGoodsCount(specialGoodsItems.size());

			salesReportDiscountDto.setSpecialTotalItems(specialTotalItems);
			salesReportDiscountDto.setSpecialTotalCount(specialTotalItems.size());

			//this.salesDiscountItems.add(salesReportDiscountDto);




			// 割引券割引(商品割引)
			List<SalesReportDiscountTicketGoodsDto> discountTicketGoodsItems = new ArrayList<SalesReportDiscountTicketGoodsDto>();
			for(DiscountTicketDto dtGoodsTitle : dtGoodsTitleItems) {

				// 割引券割引(商品割引) 取得
				SalesReportDiscountTicketGoodsDto dtGoodsItem =
						this.hmma021C4Logic.selectSalesGoodsDiscountTicketDays(companyCd, officeCd, tsDate, dtGoodsTitle.getDiscountTicketId());

				dtGoodsItem.setDiscountTicketId(dtGoodsTitle.getDiscountTicketId());		// 割引券ID
				dtGoodsItem.setDiscountTicketTitle(dtGoodsTitle.getDiscountTicketTitle());	// 割引券名称
				discountTicketGoodsItems.add(dtGoodsItem);

			}	// End of for

			// 割引券割引(合計割引)
			List<SalesReportDiscountTicketTotalDto> discountTicketTotalItems = new ArrayList<SalesReportDiscountTicketTotalDto>();
			for(DiscountTicketDto dtTotalTitle : dtTotalTitleItems) {

				// 割引券割引(合計割引) 取得
				SalesReportDiscountTicketTotalDto dtTotalItem =
					this.hmma021C4Logic.selectSalesTotalDiscountTicketDays(companyCd, officeCd, tsDate, dtTotalTitle.getDiscountTicketId());

				dtTotalItem.setDiscountTicketId(dtTotalTitle.getDiscountTicketId());
				dtTotalItem.setDiscountTicketTitle(dtTotalTitle.getDiscountTicketTitle());
				discountTicketTotalItems.add(dtTotalItem);

			}	// End of for

			salesReportDiscountDto.setDiscountTicketGoodsItems(discountTicketGoodsItems);
			salesReportDiscountDto.setDiscountTicketGoodsCount(discountTicketGoodsItems.size());

			salesReportDiscountDto.setDiscountTicketTotalItems(discountTicketTotalItems);
			salesReportDiscountDto.setDiscountTicketTotalCount(discountTicketTotalItems.size());

			this.salesDiscountItems.add(salesReportDiscountDto);



			stCal.add(Calendar.DATE, 1);	// 1日加算
			tsDate = GrDate.calendarToTimestamp(stCal);
		}

		// 割引 合計値算出
		this.totalDiscountAll = 0L;				// 総割引
		this.totalHead = 0L;					// 総来客数
		this.totalDiscountTech = 0L;			// 一般割引 技術割引
		this.totalDiscountSell = 0L;			// 一般割引 店販割引
		this.totalDiscountTicket = 0L;			// 一般割引 チケット割引
		this.totalDiscountTotal = 0L;			// 一般割引 合計割引
		this.totalDiscountCouponTech = 0L;		// POSクーポン割引 技術割引
		this.totalDiscountCouponSell = 0L;		// POSクーポン割引 店販割引
		this.totalDiscountCouponTicket = 0L;	// POSクーポン割引 チケット割引
		this.totalCouponTotal = 0L;				// POSクーポン割引 合計割引
		this.totalUsePoint = 0L;				// ポイント割引 合計割引
		this.totalDiscountCompany = 0L;			// 社販割引 合計割引
		this.totalDiscountKm = 0L;				// マイレージ割引　合計割引
		// 特定クーポン(商品割引)割引
		this.totalSpecialGoodsItems = new ArrayList<SalesReportDiscountGoodsDto>();
		// 特定クーポン(合計割引)割引
		this.totalSpecialTotalItems = new ArrayList<SalesReportDiscountTotalDto>();

		// 割引券(商品割引)割引
		this.totalDiscountTicketGoodsItems = new ArrayList<SalesReportDiscountTicketGoodsDto>();
		// 割引券(合計割引)割引
		this.totalDiscountTicketTotalItems = new ArrayList<SalesReportDiscountTicketTotalDto>();

		for(SalesReportDiscountDto discountDto : this.salesDiscountItems) {
			this.totalDiscountAll += discountDto.getDiscount_all();
			this.totalHead += discountDto.getTotal_head();
			this.totalDiscountTech += discountDto.getDiscount_tech();
			this.totalDiscountSell += discountDto.getDiscount_sell();
			this.totalDiscountTicket += discountDto.getDiscount_ticket();
			this.totalDiscountTotal += discountDto.getDiscount_total();
			this.totalDiscountCouponTech += discountDto.getDiscount_coupon_tech();
			this.totalDiscountCouponSell += discountDto.getDiscount_coupon_sell();
			this.totalDiscountCouponTicket += discountDto.getDiscount_coupon_ticket();
			this.totalCouponTotal += discountDto.getCoupon_total();
			this.totalUsePoint += discountDto.getUse_point();
			this.totalDiscountCompany += discountDto.getDiscount_company();
			this.totalDiscountKm += discountDto.getDiscount_kokyaku_mileage();
			// 特定クーポン(商品割引)割引
			List<SalesReportDiscountGoodsDto> itemList = discountDto.getSpecialGoodsItems();
			if(0 == this.totalSpecialGoodsItems.size() &&  0 < itemList.size() ) {
				for(int i=0 ; i < itemList.size(); i++) {
					SalesReportDiscountGoodsDto tmpItem = new SalesReportDiscountGoodsDto();
					tmpItem.setSpDiscountSell(0L);
					tmpItem.setSpDiscountTech(0L);
					tmpItem.setSpDiscountTicket(0L);
					this.totalSpecialGoodsItems.add(tmpItem);
				}
			}
			int index = 0;
			for(SalesReportDiscountGoodsDto srcItem : itemList) {
				SalesReportDiscountGoodsDto totalItem = this.totalSpecialGoodsItems.get(index);
				index++;

				totalItem.setSpecialDiscountId(srcItem.getSpecialDiscountId());
				totalItem.setSpecialDiscountName(srcItem.getSpecialDiscountName());
				totalItem.setSpDiscountTech(totalItem.getSpDiscountTech() + srcItem.getSpDiscountTech());
				totalItem.setSpDiscountSell(totalItem.getSpDiscountSell() + srcItem.getSpDiscountSell());
				totalItem.setSpDiscountTicket(totalItem.getSpDiscountTicket() + srcItem.getSpDiscountTicket());
			}
			// 特定クーポン(合計割引)割引
			List<SalesReportDiscountTotalDto> totalItemList = discountDto.getSpecialTotalItems();
			if(0 == this.totalSpecialTotalItems.size() &&  0 < totalItemList.size() ) {
				for(int i=0 ; i < totalItemList.size(); i++) {
					SalesReportDiscountTotalDto tmpItem = new SalesReportDiscountTotalDto();
					tmpItem.setSpDiscount(0L);
					this.totalSpecialTotalItems.add(tmpItem);
				}
			}
			index = 0;
			for(SalesReportDiscountTotalDto srcItem : totalItemList) {
				SalesReportDiscountTotalDto totalItem = this.totalSpecialTotalItems.get(index);
				index++;

				totalItem.setSpecialDiscountId(srcItem.getSpecialDiscountId());
				totalItem.setSpecialDiscountName(srcItem.getSpecialDiscountName());
				totalItem.setSpDiscount(totalItem.getSpDiscount() + srcItem.getSpDiscount());
			}



			// 割引券(商品割引)割引
			List<SalesReportDiscountTicketGoodsDto> itemList2 = discountDto.getDiscountTicketGoodsItems();
			if(0 == this.totalDiscountTicketGoodsItems.size() &&  0 < itemList2.size() ) {
				for(int i=0 ; i < itemList2.size(); i++) {
					SalesReportDiscountTicketGoodsDto tmpItem = new SalesReportDiscountTicketGoodsDto();
					tmpItem.setDiscountTicketSell(0L);
					tmpItem.setDiscountTicketTech(0L);
					tmpItem.setDiscountTicketTicket(0L);
					this.totalDiscountTicketGoodsItems.add(tmpItem);
				}
			}
			int index2 = 0;
			for(SalesReportDiscountTicketGoodsDto srcItem : itemList2) {
				SalesReportDiscountTicketGoodsDto totalItem = this.totalDiscountTicketGoodsItems.get(index2);
				index2++;

				totalItem.setDiscountTicketId(srcItem.getDiscountTicketId());
				totalItem.setDiscountTicketTitle(srcItem.getDiscountTicketTitle());
				totalItem.setDiscountTicketTech(totalItem.getDiscountTicketTech() + srcItem.getDiscountTicketTech());
				totalItem.setDiscountTicketSell(totalItem.getDiscountTicketSell() + srcItem.getDiscountTicketSell());
				totalItem.setDiscountTicketTicket(totalItem.getDiscountTicketTicket() + srcItem.getDiscountTicketTicket());
			}
			// 割引券(合計割引)割引
			List<SalesReportDiscountTicketTotalDto> totalItemList2 = discountDto.getDiscountTicketTotalItems();
			if(0 == this.totalDiscountTicketTotalItems.size() &&  0 < totalItemList2.size() ) {
				for(int i=0 ; i < totalItemList2.size(); i++) {
					SalesReportDiscountTicketTotalDto tmpItem = new SalesReportDiscountTicketTotalDto();
					tmpItem.setDiscountTicketAll(0L);
					this.totalDiscountTicketTotalItems.add(tmpItem);
				}
			}
			index2 = 0;
			for(SalesReportDiscountTicketTotalDto srcItem : totalItemList2) {
				SalesReportDiscountTicketTotalDto totalItem = this.totalDiscountTicketTotalItems.get(index2);
				index2++;

				totalItem.setDiscountTicketId(srcItem.getDiscountTicketId());
				totalItem.setDiscountTicketTitle(srcItem.getDiscountTicketTitle());
				totalItem.setDiscountTicketAll(totalItem.getDiscountTicketAll() + srcItem.getDiscountTicketAll());
			}
		}

		// 割引 合計値 データ
		this.totalDiscountDto = new SalesReportDiscountDto();
		this.totalDiscountDto.setDiscount_all(this.totalDiscountAll);
		this.totalDiscountDto.setTotal_head(this.totalHead);		// 総来客数
		this.totalDiscountDto.setDiscount_tech(this.totalDiscountTech);				// 一般割引 技術割引
		this.totalDiscountDto.setDiscount_sell(this.totalDiscountSell);				// 一般割引 店販割引
		this.totalDiscountDto.setDiscount_ticket(this.totalDiscountTicket);			// 一般割引 チケット割引
		this.totalDiscountDto.setDiscount_total(this.totalDiscountTotal);			// 一般割引 合計割引
		this.totalDiscountDto.setDiscount_coupon_tech(this.totalDiscountCouponTech);		// POSクーポン割引 技術割引
		this.totalDiscountDto.setDiscount_coupon_sell(this.totalDiscountCouponSell);		// POSクーポン割引 店販割引
		this.totalDiscountDto.setDiscount_coupon_ticket(this.totalDiscountCouponTicket);	// POSクーポン割引 チケット割引
		this.totalDiscountDto.setCoupon_total(this.totalCouponTotal);				// POSクーポン割引 合計割引
		this.totalDiscountDto.setUse_point(this.totalUsePoint);						// ポイント割引 合計割引
		this.totalDiscountDto.setDiscount_company(this.totalDiscountCompany);		// 社販割引 合計割引
		this.totalDiscountDto.setDiscount_kokyaku_mileage(this.totalDiscountKm);	// マイレージ割引　合計割引
		// 特定クーポン(商品割引)割引
		this.totalDiscountDto.setSpecialGoodsItems(this.totalSpecialGoodsItems);
		this.totalDiscountDto.setSpecialGoodsCount(this.totalSpecialGoodsItems.size());
		// 特定クーポン(合計割引)割引
		this.totalDiscountDto.setSpecialTotalItems(this.totalSpecialTotalItems);
		this.totalDiscountDto.setSpecialTotalCount(this.totalSpecialTotalItems.size());

		// 割引券(商品割引)割引
		this.totalDiscountDto.setDiscountTicketGoodsItems(this.totalDiscountTicketGoodsItems);
		this.totalDiscountDto.setDiscountTicketGoodsCount(this.totalDiscountTicketGoodsItems.size());
		// 割引券(合計割引)割引
		this.totalDiscountDto.setDiscountTicketTotalItems(this.totalDiscountTicketTotalItems);
		this.totalDiscountDto.setDiscountTicketTotalCount(this.totalDiscountTicketTotalItems.size());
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
	@TakeOver(type = TakeOverType.NEVER)
	public void doExport() throws Exception {

		if (this.salesDiscountItems != null && !this.salesDiscountItems.isEmpty()) {

			HmCsvInterface impl = new HmCsvByDiscountImpl(
					this.totalSpecialGoodsItems, this.totalSpecialTotalItems,
					this.totalDiscountTicketGoodsItems, this.totalDiscountTicketTotalItems,
					this.salesDiscountItems, this.totalDiscountDto,
					HmCsvByDiscountImpl.SelectType.TYPE_NONE, this.reportDate,
					false, false);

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
			HmCsvLogic csvLogic = new HmCsvLogic(this.facesContext, this.response,
					impl);

			// CSV出力
			csvLogic.execute(dir, builder.toString(), browser);
		}

	}

	/**
	 * PDF印刷
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		this.pdfPrintFlg = false;

		// tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		// pdfデータ生成
		this.hmma021C4Logic.createPdf( "店舗売上報告－割引 (" + this.outputMonth + ")",
										this.tmpFolder,
										this.selectTenpoGroupName,
										this.outputMonth,
										this.reportUserName,
										GrDate.dateToStr( this.reportDate, "yyyy/MM/dd") + "(" + this.reportWeekDsp + ")",
										this.salesDiscountItems,
										this.totalDiscountDto);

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
		return "selectMonthlyCalendar('hmma021C4Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C4Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C4Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C4Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C4Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C4Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C4Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C4Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C4Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C4Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C4Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C4Form'," + this.label + ",12)";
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

