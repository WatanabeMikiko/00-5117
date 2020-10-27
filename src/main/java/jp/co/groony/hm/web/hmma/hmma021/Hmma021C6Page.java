/**
 * 売上管理
 * 店舗-期限切れ 画面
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
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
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
 * 店舗-期限切れ
 *
 * @author abe
 */
public class Hmma021C6Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021C6";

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
	/* 期限切れチケット名称データ					*/
	/*----------------------------------------------*/
	/**
	 * 期限切れコースチケット名称
	 */
	@PageScope
	public List<GoodsDto> courseTicketNameItems;

	/**
	 * 期限切れチャージチケット名称
	 */
	@PageScope
	public List<GoodsDto> chargeTicketNameItems;

	/*----------------------------------------------*/
	/* Teeda用(GoodsDto)							*/
	/*----------------------------------------------*/
	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;

	/*----------------------------------------------*/
	/* 期限切れチケットデータ						*/
	/*----------------------------------------------*/
	/**
	 * チケット利用 月別
	 */
	@PageScope
	public List<SalesReportTicketExpiredDto> salesTicketExpiredItems;

	/*----------------------------------------------*/
	/* Teeda用(SalesReportTicketExpiredDto)			*/
	/*----------------------------------------------*/
	/**
	 * 売上営業日
	 */
	@PageScope
	@TimestampConverter(pattern="d")
	public Timestamp salOpenDate;
	/**
	 * 総期限切れ額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long total_limit_price;
	/**
	 * 総件数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long total_limit_count;

	/**
	 * 期限切れ額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long limit_price;
	/**
	 * 件数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long limit_count;
	/**
	 * 商品ID
	 */
	@PageScope
	public String goodsId;
	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 期限切れコースチケット List
	 */
	@PageScope
	public List<SalesReportTicketExpiredDto.TicketExpiredItem> courseTicketItems;
	/**
	 * 期限切れコースチケット
	 */
	@PageScope
	public SalesReportTicketExpiredDto.TicketExpiredItem courseTicket;

	/**
	 * 期限切れチャージチケット List
	 */
	@PageScope
	public List<SalesReportTicketExpiredDto.TicketExpiredItem> chargeTicketItems;
	/**
	 * 期限切れチャージチケット
	 */
	@PageScope
	public SalesReportTicketExpiredDto.TicketExpiredItem chargeTicket;



	/*----------------------------------------------*/
	/* 期限切れチケット 合計値用					*/
	/*----------------------------------------------*/
	/**
	 * 期限切れチケット 合計値 データ
	 */
	@PageScope
	public SalesReportTicketExpiredDto totalTicketExpiredDto;

	/**
	 * 総期限切れ額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalLimitPrice;
	/**
	 * 総件数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalLimitCount;


	/**
	 * 期限切れコースチケット
	 */
	@PageScope
	public List<SalesReportTicketExpiredDto.TicketExpiredItem> totalCourseExpiredItems;

	/**
	 * 期限切れチャージチケット
	 */
	@PageScope
	public List<SalesReportTicketExpiredDto.TicketExpiredItem> totalChargeExpiredItems;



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
	public transient Hmma021C6Logic hmma021C6Logic;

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
		this.yearItems = this.hmma021C6Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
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
//		// 出力月取得
//		// 出力年取得
//		if(this.year != Integer.valueOf(GrDate.timestampToStr(this.analyzeSta,"yyyy"))){
//			this.year = Integer.valueOf(GrDate.timestampToStr(GrDate.addDate(this.analyzeSta, 0),"yyyy"));
//		}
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
		this.outputMonth = this.kijyuntuki;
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

		// 期限切れコースチケット 名称取得
		this.courseTicketNameItems = this.hmma021C6Logic.selectLimitCourseTicketName(companyCd, officeCd, tsDate, GrDate.calendarToTimestamp(edCal));

		// 期限切れチャージチケット 名称取得
		this.chargeTicketNameItems = this.hmma021C6Logic.selectLimitChargeTicketName(companyCd, officeCd, tsDate, GrDate.calendarToTimestamp(edCal));


		// チケット利用 月別
		this.salesTicketExpiredItems = new ArrayList<SalesReportTicketExpiredDto>(28);

		while( 0 >= stCal.compareTo(edCal) ) {

			// 期限切れコースチケット
			Long courseLimitCount = 0L;
			Long courseLimitAmount = 0L;
			List<SalesReportTicketExpiredDto.TicketExpiredItem> courseTicketItems = new ArrayList<SalesReportTicketExpiredDto.TicketExpiredItem>();
			for( GoodsDto courseDto : this.courseTicketNameItems) {

				// 店舗ごと日別 コースチケット期限切れ件数 取得
				Long count = this.hmma021C6Logic.selectLimitCourseTicketCount(companyCd, officeCd, tsDate, courseDto.getGdsGoodsId());
				// 店舗ごと日別 コースチケット期限切れ金額 取得
				Long amount = this.hmma021C6Logic.selectLimitCourseTicketPrice(companyCd, officeCd, tsDate, courseDto.getGdsGoodsId());

				courseLimitCount += count;
				courseLimitAmount += amount;

				SalesReportTicketExpiredDto.TicketExpiredItem courseTicket = new SalesReportTicketExpiredDto().new TicketExpiredItem();

				courseTicket.setGoodsId(courseDto.getGdsGoodsId());		// 商品ID
				courseTicket.setGoodsName(courseDto.getGdsGoodsName());	// 商品名
				courseTicket.setLimit_count(count);		// 期限切れ件数
				courseTicket.setLimit_price(amount);	// 期限切れ額

				courseTicketItems.add(courseTicket);
			}

			// 期限切れチャージチケット
			Long chargeLimitCount = 0L;
			Long chargeLimitAmount = 0L;
			List<SalesReportTicketExpiredDto.TicketExpiredItem> chargeTicketItems = new ArrayList<SalesReportTicketExpiredDto.TicketExpiredItem>();
			for( GoodsDto chargeDto : this.chargeTicketNameItems) {

				 // 店舗ごと日別 チャージチケット期限切れ件数 取得
				Long count = this.hmma021C6Logic.selectLimitChargeTicketCount(companyCd, officeCd, tsDate, chargeDto.getGdsGoodsId());
				 // 店舗ごと日別 チャージチケット期限切れ金額 取得
				Long amount = this.hmma021C6Logic.selectLimitChargeTicketPrice(companyCd, officeCd, tsDate, chargeDto.getGdsGoodsId());

				chargeLimitCount += count;
				chargeLimitAmount += amount;

				SalesReportTicketExpiredDto.TicketExpiredItem chargeTicket = new SalesReportTicketExpiredDto().new TicketExpiredItem();

				chargeTicket.setGoodsId(chargeDto.getGdsGoodsId());		// 商品ID
				chargeTicket.setGoodsName(chargeDto.getGdsGoodsName());	// 商品名
				chargeTicket.setLimit_count(count);		// 期限切れ件数
				chargeTicket.setLimit_price(amount);	// 期限切れ額

				chargeTicketItems.add(chargeTicket);
			}

			SalesReportTicketExpiredDto salesReportTicketExpiredDto = new SalesReportTicketExpiredDto();
			// 売上営業日
			salesReportTicketExpiredDto.setSalOpenDate(tsDate);
			// コースチケット
			salesReportTicketExpiredDto.setCourseTicketItems(courseTicketItems);
			salesReportTicketExpiredDto.setCourseTicketCount(courseTicketItems.size());
			// チャージチケット
			salesReportTicketExpiredDto.setChargeTicketItems(chargeTicketItems);
			salesReportTicketExpiredDto.setChargeTicketCount(chargeTicketItems.size());

			// 総期限切れ額
			salesReportTicketExpiredDto.setTotal_limit_price(courseLimitAmount + chargeLimitAmount);
			// 総件数
			salesReportTicketExpiredDto.setTotal_limit_count(courseLimitCount + chargeLimitCount);

			this.salesTicketExpiredItems.add(salesReportTicketExpiredDto);

			stCal.add(Calendar.DATE, 1);	// 1日加算
			tsDate = GrDate.calendarToTimestamp(stCal);

		}	// End of while

		// 期限切れチケット 合計値算出
		this.totalLimitCount = 0L;				// 総件数
		this.totalLimitPrice = 0L;				// 総期限切れ額
		// 期限切れコースチケット
		this.totalCourseExpiredItems = new ArrayList<SalesReportTicketExpiredDto.TicketExpiredItem>();
		// 期限切れチャージチケット
		this.totalChargeExpiredItems = new ArrayList<SalesReportTicketExpiredDto.TicketExpiredItem>();

		for(SalesReportTicketExpiredDto expDto : this.salesTicketExpiredItems) {

			this.totalLimitCount += expDto.getTotal_limit_count();		// 総件数
			this.totalLimitPrice += expDto.getTotal_limit_price();		// 総期限切れ額

			// コースチケット
			List<SalesReportTicketExpiredDto.TicketExpiredItem> courseItemList = expDto.getCourseTicketItems();
			if(0 == this.totalCourseExpiredItems.size() &&  0 < courseItemList.size() ) {
				for(int i=0 ; i < courseItemList.size(); i++) {
					SalesReportTicketExpiredDto.TicketExpiredItem tmpItem = new SalesReportTicketExpiredDto().new TicketExpiredItem();
					tmpItem.setLimit_count(0L);
					tmpItem.setLimit_price(0L);
					this.totalCourseExpiredItems.add(tmpItem);
				}
			}
			int index = 0;

			for(SalesReportTicketExpiredDto.TicketExpiredItem srcItem : courseItemList) {

				SalesReportTicketExpiredDto.TicketExpiredItem totalItem = this.totalCourseExpiredItems.get(index);
				index++;

				totalItem.setLimit_count(totalItem.getLimit_count() + srcItem.getLimit_count());
				totalItem.setLimit_price(totalItem.getLimit_price() + srcItem.getLimit_price());
			}

			// チャージチケット
			List<SalesReportTicketExpiredDto.TicketExpiredItem> chargeItemList = expDto.getChargeTicketItems();
			if(0 == this.totalChargeExpiredItems.size() &&  0 < chargeItemList.size() ) {
				for(int i=0 ; i < chargeItemList.size(); i++) {
					SalesReportTicketExpiredDto.TicketExpiredItem tmpItem = new SalesReportTicketExpiredDto().new TicketExpiredItem();
					tmpItem.setLimit_count(0L);
					tmpItem.setLimit_price(0L);
					this.totalChargeExpiredItems.add(tmpItem);
				}
			}
			index = 0;

			for(SalesReportTicketExpiredDto.TicketExpiredItem srcItem : chargeItemList) {

				SalesReportTicketExpiredDto.TicketExpiredItem totalItem = this.totalChargeExpiredItems.get(index);
				index++;

				totalItem.setLimit_count(totalItem.getLimit_count() + srcItem.getLimit_count());
				totalItem.setLimit_price(totalItem.getLimit_price() + srcItem.getLimit_price());
			}

		}	// End of for

		// 利用チケット合計値 データ
		this.totalTicketExpiredDto = new SalesReportTicketExpiredDto();
		this.totalTicketExpiredDto.setTotal_limit_count(this.totalLimitCount);
		this.totalTicketExpiredDto.setTotal_limit_price(this.totalLimitPrice);
		this.totalTicketExpiredDto.setCourseTicketItems(this.totalCourseExpiredItems);
		this.totalTicketExpiredDto.setCourseTicketCount(this.totalCourseExpiredItems.size());
		this.totalTicketExpiredDto.setChargeTicketItems(this.totalChargeExpiredItems);
		this.totalTicketExpiredDto.setChargeTicketCount(this.totalChargeExpiredItems.size());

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
		this.hmma021C6Logic.createPdf( "店舗売上報告－チケット期限切れ (" + this.outputMonth + ")",
										this.tmpFolder,
										this.selectTenpoGroupName,
										this.outputMonth,
										this.reportUserName,
										GrDate.dateToStr( this.reportDate, "yyyy/MM/dd") + "(" + this.reportWeekDsp + ")",
										this.salesTicketExpiredItems,
										this.totalTicketExpiredDto);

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
		return "selectMonthlyCalendar('hmma021C6Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C6Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C6Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C6Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C6Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C6Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C6Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C6Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C6Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C6Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C6Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021C6Form'," + this.label + ",12)";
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
