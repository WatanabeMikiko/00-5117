/**
 * 売上管理
 * 担当-チケット利用 画面
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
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
import jp.co.groony.hm.dto.SalesReportUsedTicketDto;
import jp.co.groony.hm.dto.SalesReportUsedTicketItemDto;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.hm.logic.HmCsvLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 *  担当-チケット利用
 *
 * @author abe
 *
 */
public class Hmma021D5Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021D5";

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


	/*----------------------------------------------*/
	/* チケット利用データ							*/
	/*----------------------------------------------*/
	/**
	 * 利用コースチケット名称
	 */
	@PageScope
	public List<GoodsDto> courseTicketNameItems;

	/**
	 * 利用チャージチケット名称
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
	/* チケット利用データ							*/
	/*----------------------------------------------*/
	/**
	 * チケット利用 月別
	 */
	@PageScope
	public List<SalesReportUsedTicketDto> salesUsedTicketItems;

	/**
	 * チケット利用 月別 Index
	 */
	@PageScope
	public Integer salesUsedTicketIndex;

	/*----------------------------------------------*/
	/* Teeda用(SalesReportUsedTicketDto)			*/
	/*----------------------------------------------*/
	/**
	 * 売上営業日
	 */
	@PageScope
	@TimestampConverter(pattern="d")
	public Timestamp salOpenDate;
	/**
	 * 総利用額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long total_used_price;
	/**
	 * 総来客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long total_head;
	/**
	 * 販売時施術時間
	 */
//	@PageScope
//	@TimestampConverter(pattern="mm")
//	public Timestamp working_mins;
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long working_mins;
	/**
	 * 売上金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sale_proceeds;
	/**
	 * 利用人数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long head_count;
	/**
	 * 利用済み金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long used_price;

	/**
	 * 利用コースチケット List
	 */
	@PageScope
	public List<SalesReportUsedTicketItemDto> courseTicketItems;
	/**
	 * 利用コースチケット
	 */
	@PageScope
	public SalesReportUsedTicketItemDto courseTicket;
	/**
	 * 利用チャージチケット List
	 */
	@PageScope
	public List<SalesReportUsedTicketItemDto> chargeTicketItems;
	/**
	 * 利用チャージチケット Index
	 */
	@PageScope
	public Integer chargeTicketIndex;
	/**
	 * 利用チャージチケット
	 */
	@PageScope
	public SalesReportUsedTicketItemDto chargeTicket;


	/*----------------------------------------------*/
	/* 利用チケット 合計値用						*/
	/*----------------------------------------------*/
	/**
	 * 利用チケット 合計値 データ
	 */
	@PageScope
	public SalesReportUsedTicketDto totalUsedTicketDto;
	/**
	 * 総利用額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalUsedPrice;
	/**
	 * 総利用額(BigDecimal)
	 */
	@PageScope
	public BigDecimal totalUsedPriceDec;
	/**
	 * 総来客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalHead;

	/**
	 * 利用コースチケット
	 */
	@PageScope
	public List<SalesReportUsedTicketItemDto> totalCourseUsedTicketItems;

	/**
	 * 利用チャージチケット
	 */
	@PageScope
	public List<SalesReportUsedTicketItemDto> totalChargeUsedTicketItems;

	/**
	 * 利用チャージチケット Index
	 */
	@PageScope
	public Integer totalChargeUsedTicketIndex;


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
	public transient Hmma021D5Logic hmma021D5Logic;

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
		this.yearItems = this.hmma021D5Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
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
		this.serch();

		//予約変更履歴カスタマイズ判定
		this.reservationChangeLogFlg = this.hmCommonLogic.isCustomizeReservationChangeLog(this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * 描画前処理
	 * @return Class
	 * @throws InterruptedException
	 * @throws NumberFormatException
	 */
	public Class<?> prerender() throws ParseException, NumberFormatException, InterruptedException {


		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.searchDataFlag = false;	// データ検索フラグ

		// カレンダー日付選択時処理
		if( true == this.monthlySelected ) {
			this.serch();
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
			this.serch();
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
//			this.schHaUserIdItems = this.hmma021D5Logic.getHaUserNameFormList(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.schTenpoGroup));
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			this.schHaUserIdItems = this.hmma021D5Logic.getHaUserNameFormList(this.getHansokuUserDto().getCompanyCd(), officeCd, tsDate, GrDate.calendarToTimestamp(edCal));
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
	 * @throws InterruptedException
	 */
	private void serch() throws NumberFormatException, ParseException, InterruptedException {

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

		// 担当者リスト作成
		if(null == this.schHaUserIdItems) {
			this.schHaUserIdItems = this.hmma021D5Logic.getHaUserNameFormList(companyCd, officeCd, tsDate, GrDate.calendarToTimestamp(edCal));
		}

		// 職種
		this.haUserRoleName = this.hmma021D5Logic.selectUserRoleName(companyCd, this.schHaUserId);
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

		// 利用コースチケット 名称取得
		this.courseTicketNameItems = this.hmma021D5Logic.selectTantouSalesUsedCourseTicketName(companyCd, officeCd, tsDate, GrDate.calendarToTimestamp(edCal), this.schHaUserId);

		// チケット利用 月別
		this.salesUsedTicketItems = new ArrayList<SalesReportUsedTicketDto>(28);

		try {

			//テンポラリテーブル作成
			this.hmma021D5Logic.createTemporaryTable(companyCd, officeCd, GrDate.timestampToStr(tsDate, "yyyyMMdd"), GrDate.timestampToStr(edData, "yyyyMMdd"));

			// 利用チャージチケット 名称取得
			this.chargeTicketNameItems = this.hmma021D5Logic.selectTantouSalesUsedChargeTicketName(companyCd, officeCd, tsDate, GrDate.calendarToTimestamp(edCal), this.schHaUserId);

			while( 0 >= stCal.compareTo(edCal) ) {

				// 利用コースチケット
				Long courseUsedPrice = 0L;
				Long courseUsedHead = 0L;
				List<SalesReportUsedTicketItemDto> courseTicketItems = new ArrayList<SalesReportUsedTicketItemDto>();
				for( GoodsDto courseDto : this.courseTicketNameItems) {

					// 店舗ごと日別 コースチケット別 施術時間、利用額、客数 取得
					SalesReportUsedTicketItemDto courseTicket = this.hmma021D5Logic.selectTantouSalesUsedCourseTicketDays(companyCd, officeCd, tsDate, this.schHaUserId, courseDto.getGdsGoodsId());

					courseUsedPrice += courseTicket.getSale_proceeds();
					courseUsedHead += courseTicket.getHead_count();

					courseTicket.setGoodsId(courseDto.getGdsGoodsId());		// 商品ID
					courseTicket.setGoodsName(courseDto.getGdsGoodsName());	// 商品名
					courseTicket.setUsed_price(0L);

					courseTicketItems.add(courseTicket);
				}

				// 利用チャージチケット
				Long chargeUsedPrice = 0L;
				BigDecimal chargeUsedPriceDec = BigDecimal.ZERO;
				Long chargeUsedHead = 0L;
				List<SalesReportUsedTicketItemDto> chargeTicketItems = new ArrayList<SalesReportUsedTicketItemDto>();
				for( GoodsDto chargeDto : this.chargeTicketNameItems) {

					// 店舗ごと日別 チャージチケット別 施術時間、利用額、客数 取得
					SalesReportUsedTicketItemDto chargeTicket = this.hmma021D5Logic.selectTantouSalesUsedChargeTicketDays(companyCd, officeCd, tsDate, this.schHaUserId, chargeDto.getGdsGoodsId());

					chargeUsedPrice += chargeTicket.getUsed_price();
					chargeUsedPriceDec = chargeUsedPriceDec.add(chargeTicket.getUsed_price_dec());
					chargeUsedHead += chargeTicket.getHead_count();

					chargeTicket.setGoodsId(chargeDto.getGdsGoodsId());		// 商品ID
					chargeTicket.setGoodsName(chargeDto.getGdsGoodsName());	// 商品名
					chargeTicket.setSale_proceeds(0L);

					chargeTicketItems.add(chargeTicket);
				}

				SalesReportUsedTicketDto salesReportUsedTicketDto = new SalesReportUsedTicketDto();
				// 売上営業日
				salesReportUsedTicketDto.setSalOpenDate(tsDate);
				// コースチケット
				salesReportUsedTicketDto.setCourseTicketItems(courseTicketItems);
				salesReportUsedTicketDto.setCourseTicketCount(courseTicketItems.size());
				// チャージチケット
				salesReportUsedTicketDto.setChargeTicketItems(chargeTicketItems);
				salesReportUsedTicketDto.setChargeTicketCount(chargeTicketItems.size());

				// 総利用額
				salesReportUsedTicketDto.setTotal_used_price(courseUsedPrice + chargeUsedPrice);
				salesReportUsedTicketDto.setTotal_used_price_dec(new BigDecimal(courseUsedPrice).add(chargeUsedPriceDec));
				// 総来客数
				salesReportUsedTicketDto.setTotal_head(courseUsedHead + chargeUsedHead);

				this.salesUsedTicketItems.add(salesReportUsedTicketDto);


				stCal.add(Calendar.DATE, 1);	// 1日加算
				tsDate = GrDate.calendarToTimestamp(stCal);

			}	// End of while


		} finally {

			//テンポラリテーブル削除
			this.hmma021D5Logic.dropTemporaryTable();
		}

		// 利用チケット 合計値算出
		this.totalUsedPrice = 0L;				// 総利用額
		this.totalUsedPriceDec = BigDecimal.ZERO;// 総利用額(BigDecimal)
		this.totalHead = 0L;					// 総来客数
		// 利用コースチケット
		this.totalCourseUsedTicketItems = new ArrayList<SalesReportUsedTicketItemDto>();
		// 利用チャージチケット
		this.totalChargeUsedTicketItems = new ArrayList<SalesReportUsedTicketItemDto>();

		for(SalesReportUsedTicketDto usedDto : this.salesUsedTicketItems) {

			this.totalUsedPrice += usedDto.getTotal_used_price();		// 総利用額
			this.totalUsedPriceDec = this.totalUsedPriceDec.add(usedDto.getTotal_used_price_dec());// 総利用額(BigDecimal)
			this.totalHead += usedDto.getTotal_head();					// 総来客数

			// 利用コースチケット
			List<SalesReportUsedTicketItemDto> courseItemList = usedDto.getCourseTicketItems();
			if(0 == this.totalCourseUsedTicketItems.size() &&  0 < courseItemList.size() ) {
				for(int i=0 ; i < courseItemList.size(); i++) {
					SalesReportUsedTicketItemDto tmpItem = new SalesReportUsedTicketItemDto();
					tmpItem.setWorking_mins(0L);
					tmpItem.setHead_count(0L);
					tmpItem.setSale_proceeds(0L);
					tmpItem.setUsed_price(0L);
					this.totalCourseUsedTicketItems.add(tmpItem);
				}
			}
			int index = 0;
//			Calendar totalCalMm = Calendar.getInstance();

			for(SalesReportUsedTicketItemDto srcItem : courseItemList) {

				SalesReportUsedTicketItemDto totalItem = this.totalCourseUsedTicketItems.get(index);
				index++;

				totalItem.setHead_count(totalItem.getHead_count() + srcItem.getHead_count());
				totalItem.setSale_proceeds(totalItem.getSale_proceeds() + srcItem.getSale_proceeds());
				totalItem.setUsed_price(totalItem.getUsed_price() + srcItem.getUsed_price());

//				totalCalMm.clear();
//				totalCalMm.add(Calendar.MINUTE, GrDate.TimestampToMinute(totalItem.getWorking_mins()));
//				totalCalMm.add(Calendar.MINUTE, GrDate.TimestampToMinute(srcItem.getWorking_mins()));
//				totalItem.setWorking_mins(GrDate.calendarToTimestamp(totalCalMm));
				totalItem.setWorking_mins(totalItem.getWorking_mins() + srcItem.getWorking_mins());
			}

			// 利用チャージチケット
			List<SalesReportUsedTicketItemDto> chargeItemList = usedDto.getChargeTicketItems();
			if(0 == this.totalChargeUsedTicketItems.size() &&  0 < chargeItemList.size() ) {
				for(int i=0 ; i < chargeItemList.size(); i++) {
					SalesReportUsedTicketItemDto tmpItem = new SalesReportUsedTicketItemDto();
					tmpItem.setWorking_mins(0L);
					tmpItem.setHead_count(0L);
					tmpItem.setSale_proceeds(0L);
					tmpItem.setUsed_price(0L);
					tmpItem.setUsed_price_dec(BigDecimal.ZERO);
					this.totalChargeUsedTicketItems.add(tmpItem);
				}
			}
			index = 0;

			for(SalesReportUsedTicketItemDto srcItem : chargeItemList) {

				SalesReportUsedTicketItemDto totalItem = this.totalChargeUsedTicketItems.get(index);
				index++;

				totalItem.setHead_count(totalItem.getHead_count() + srcItem.getHead_count());
				totalItem.setSale_proceeds(totalItem.getSale_proceeds() + srcItem.getSale_proceeds());
				totalItem.setUsed_price(totalItem.getUsed_price() + srcItem.getUsed_price());
				totalItem.setUsed_price_dec(totalItem.getUsed_price_dec().add(srcItem.getUsed_price_dec()));

//				totalCalMm.clear();
//				totalCalMm.add(Calendar.MINUTE, GrDate.TimestampToMinute(totalItem.getWorking_mins()));
//				totalCalMm.add(Calendar.MINUTE, GrDate.TimestampToMinute(srcItem.getWorking_mins()));
//				totalItem.setWorking_mins(GrDate.calendarToTimestamp(totalCalMm));
			}

		}	// End of for

		// 利用チケット合計値 データ
		this.totalUsedTicketDto = new SalesReportUsedTicketDto();
		this.totalUsedTicketDto.setTotal_used_price(this.totalUsedPrice);
		this.totalUsedTicketDto.setTotal_used_price_dec(this.totalUsedPriceDec);
		this.totalUsedTicketDto.setTotal_head(this.totalHead);
		this.totalUsedTicketDto.setCourseTicketItems(this.totalCourseUsedTicketItems);
		this.totalUsedTicketDto.setCourseTicketCount(this.totalCourseUsedTicketItems.size());
		this.totalUsedTicketDto.setChargeTicketItems(this.totalChargeUsedTicketItems);
		this.totalUsedTicketDto.setChargeTicketCount(this.totalChargeUsedTicketItems.size());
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

		if (this.salesUsedTicketItems != null && !this.salesUsedTicketItems.isEmpty()) {

			HmCsvInterface impl = new HmCsvByUsedTicketImpl(
					this.courseTicketNameItems, this.chargeTicketNameItems,
					this.salesUsedTicketItems, this.totalUsedTicketDto,
					HmCsvByDiscountImpl.SelectType.TYPE_NONE, this.reportDate,
					false, false, true);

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
			HmCsvLogic csvLogic = new HmCsvLogic(this.facesContext,
					this.response, impl);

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
		this.hmma021D5Logic.createPdf( "担当売上報告－チケット利用 (" + this.outputMonth + ")",
										this.tmpFolder,
										this.haUserName,		// 氏名
										this.haUserRoleName,	// 職種
										this.outputMonth,		// 年月
										this.reportUserName,	// 報告者
										GrDate.dateToStr( this.reportDate, "yyyy/MM/dd") + "(" + this.reportWeekDsp + ")",	// 作成日
										this.salesUsedTicketItems,
										this.totalUsedTicketDto);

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
		return "selectMonthlyCalendar('hmma021D5Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D5Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D5Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D5Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D5Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D5Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D5Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D5Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D5Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D5Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D5Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021D5Form'," + this.label + ",12)";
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

	/**
	 * 総利用額 日別
	 * @return
	 */
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long getSalesUsedTicketTotalUsedPriceDisp() {
		if(this.salesUsedTicketItems == null || this.salesUsedTicketItems.get(this.salesUsedTicketIndex) == null || this.salesUsedTicketItems.get(this.salesUsedTicketIndex).getTotal_used_price_dec() == null)return null;
		return this.salesUsedTicketItems.get(this.salesUsedTicketIndex).getTotal_used_price_dec().setScale(0, BigDecimal.ROUND_HALF_UP).longValue();
	}

	/**
	 * チャージチケット利用金額（小数第二位を四捨五入して小数第一位まで表示）
	 * @return
	 */
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Double getChargeTicketUsedPriceDisp() {
		if(this.chargeTicketItems == null || this.chargeTicketItems.get(this.chargeTicketIndex) == null || this.chargeTicketItems.get(this.chargeTicketIndex).getUsed_price_dec() == null)return null;
		return this.chargeTicketItems.get(this.chargeTicketIndex).getUsed_price_dec().setScale(1, BigDecimal.ROUND_HALF_UP).doubleValue();
	}

	/**
	 * 総利用額
	 */
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long getTotalUsedPriceDecDisp() {
		if(this.totalUsedPriceDec == null)return null;
		return this.totalUsedPriceDec.setScale(0, BigDecimal.ROUND_HALF_UP).longValue();
	}

	/**
	 * チャージチケット利用金額合計（小数第二位を四捨五入して小数第一位まで表示）
	 * @return
	 */
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Double getTotalChargeTicketUsedPriceDisp() {
		if(this.totalChargeUsedTicketItems.get(this.totalChargeUsedTicketIndex).getUsed_price_dec() == null)return null;
		return this.totalChargeUsedTicketItems.get(this.totalChargeUsedTicketIndex).getUsed_price_dec().setScale(1, BigDecimal.ROUND_HALF_UP).doubleValue();
	}

}
