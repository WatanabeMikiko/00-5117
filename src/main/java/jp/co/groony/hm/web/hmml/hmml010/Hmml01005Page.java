/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約日時選択画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.web.hmml.HmmlDataDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrDate;

/**
 * PC用会員ページ － 予約日時選択画面 (ホットヨガ,OMG用)
 *
 * @author kakuta
 *
 */
public class Hmml01005Page extends Hmml010Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp startTime;

	/**
	 * 終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp endTime;

	/**
	 * 表示ページ番号(0:現在、1:次週,..)
	 */
	@PageScope
	public Integer dspPageNo;
	
	/**
	 * ヘッダメッセージ
	 * セッションタイムアウトなど
	 * （エラー発生時に画面を触れないようにした allMessagesは予約時のチェックでしようするので別にした）
	 */
	@PageScope
	public String header_err_msg;
	
	/**
	 * header_err_msg エラーメッセージ表示
	 */
	@PageScope
	public boolean errFlg;

	/**
	 * 日付 月（年、月、列幅）の繰り返し 最大2件 通常1件
	 */
	public class MonthTitleData implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 8693310046152580633L;

		public String yearStr;
		public String monthStr;
		public Integer colsValue;
	}
	@PageScope
	public List<MonthTitleData> monthTitleItems;

	/**
	 * Teedaが使用する変数
	 */
	@PageScope
	public Integer monthTitleIndex;
	@PageScope
	public MonthTitleData monthTitle;
	@PageScope
	public String yearStr;
	@PageScope
	public String monthStr;

	/**
	 * 日付 日（日付、曜日）の繰り返し 常に7件
	 */
	public class DateTitleData implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = -4178927331414046589L;

		public Timestamp dateTs;
		public String dateStr;
		public String weekStr;
		public int rsvCnt;
	}
	@PageScope
	public List<DateTitleData> dateTitleItems;

	/**
	 * Teedaが使用する変数
	 */
	@PageScope
	public Integer dateTitleIndex;
	@PageScope
	public DateTitleData dateTitle;
	@PageScope
	public String dateStr;
	@PageScope
	public String weekStr;

	/**
	 * 時刻表示データ（開店から終了までの15分単位）
	 */
	public class TimeTitleData implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = -1553994603936103524L;

		public String timeStyle;
		public String timeStr;
	}
	@PageScope
	public List<TimeTitleData> timeTitleItems;

	/**
	 * 予約タイムリスト(当日から一週間分)
	 * （開店から終了までの15分単位 開始時刻、終了時刻、予約判定結果）
	 */
	@PageScope
	public List<ReservationTimeDto> resvTime01Items;
	@PageScope
	public List<ReservationTimeDto> resvTime02Items;
	@PageScope
	public List<ReservationTimeDto> resvTime03Items;
	@PageScope
	public List<ReservationTimeDto> resvTime04Items;
	@PageScope
	public List<ReservationTimeDto> resvTime05Items;
	@PageScope
	public List<ReservationTimeDto> resvTime06Items;
	@PageScope
	public List<ReservationTimeDto> resvTime07Items;

	/**
	 * 予約タイムリストインデックス Teedaが使用する変数
	 */
	@PageScope
	public Integer resvTime01Index;
	@PageScope
	public Integer resvTime02Index;
	@PageScope
	public Integer resvTime03Index;
	@PageScope
	public Integer resvTime04Index;
	@PageScope
	public Integer resvTime05Index;
	@PageScope
	public Integer resvTime06Index;
	@PageScope
	public Integer resvTime07Index;
	@PageScope
	public String  statusDsp;
	@PageScope
	public boolean reservation;
	@PageScope
	public boolean holiday;

	@PageScope
	public List<ReservationTimeDto> resvTimeItems;
	@PageScope
	public Integer resvTimeIndex;

	@PageScope
	public boolean initialFlg = false;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml01005Logic hmml01005Logic;

	/**
	 * 予約可能範囲期間 日数
	 */
	@PageScope
	public int psmAvailableReserveTerm = HmConst.PSM_AVAILABLE_RESERVE_TERM_DEFAULT;

	/**
	 * 予約可能範囲期間 週数
	 */
	@PageScope
	public int dispTermWeek = (HmConst.PSM_AVAILABLE_RESERVE_TERM_DEFAULT / 7);

	/**
	 * 予約可能範囲期間 表示する最後の週における、入力可能日数
	 */
	@PageScope
	public int availableDaysOnWeek = (HmConst.PSM_AVAILABLE_RESERVE_TERM_DEFAULT % 7);

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 * @throws ParseException
	 */
	public Class<? extends HmmlPage> initialize() throws ParseException {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		if(null == this.sCompanyCd || null == this.sOfficeCd || null == this.rsvGoodsGroupDtoItems) {
			return Hmml01000Page.class;
		}

		if(!this.isCheckCompanyCdOfficeCd()) {
			this.multipleTabWindowErrorFlag = true;
			return Hmml01000Page.class;
		}

		// 表示ページ番号初期化
		if(this.dspPageNoBackup == null || this.dspPageNoBackup == 0) {
			this.dspPageNo = 0;
			this.reservationDate = null;
		} else {
			this.dspPageNo = this.dspPageNoBackup;
		}

//		// 一番早い営業開始時刻と一番遅い営業終了時刻を初期化
//		hmml01005Logic.initOpenCloseTime(this, this.sCompanyCd, this.sOfficeCd);

		// 予約日に現在日付を設定
		if (this.reservationDate == null) {
			if (this.isCustomizeOMG()) {
				this.reservationDate = GrDate.rdownTimestamp(this.preferredDate, "HOUR");
				this.initialFlg = true;
			} else {
				this.reservationDate = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR");
			}
		}

		// 予約可能範囲期間
		this.getPsmAvailableReserveTerm();

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() throws ParseException, IOException{

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		if(null == this.sCompanyCd || null == this.sOfficeCd || null == this.rsvGoodsGroupDtoItems) {
			return Hmml01000Page.class;
		}

		// スタイル指定
		this.hmmlDataDto.setStyleColor("reserve");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setDisplayReservation(true);	// レイアウト予約 表示
		this.hmmlDataDto.setRsvTantouId(this.tantouId);	// 担当スタッフID
		this.hmmlDataDto.setRsvStaffName(this.tantouName);	// 担当スタッフ名
		this.hmmlDataDto.setRsvStaffImagePath(this.tantouImagePath);	// 担当スタッフ画像
		this.hmmlDataDto.setRsvStaffDataDir(this.tantouDataDir);	// 担当スタッフデータディレクトリ

		// 予約日付 時間設定
		this.hmmlDataDto.setRsvYy(null);
		this.hmmlDataDto.setRsvMm(null);
		this.hmmlDataDto.setRsvDd(null);
		this.hmmlDataDto.setRsvWeekDay(null);
		this.hmmlDataDto.setRsvStart(null);
		this.hmmlDataDto.setRsvEnd(null);

		// 現在日の取得(時間は切り捨て)
		Timestamp dspStartTs = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR");
		// 画面表示上の開始日を計算
		if(0 < this.dspPageNo)
			dspStartTs = GrDate.addDate(dspStartTs, this.dspPageNo * 7);

		Date dispStartDate = GrDate.timestampToDate(dspStartTs);
		Date dispEndDate = GrDate.addDate(dispStartDate, 6);

		// 一番早い営業開始時刻と一番遅い営業終了時刻を初期化
		hmml01005Logic.initOpenCloseTime(this, this.sCompanyCd, this.sOfficeCd, dispStartDate, dispEndDate);

		// 一番早い営業開始時刻と一番遅い営業終了時刻を初期化
		hmml01005Logic.setOpenCloseTime(this.fastOpenTime, this.lateCloseTime);

		// 予約日の営業開始時刻と営業終了時刻を設定
		hmml01005Logic.setReservDayOpenCloseTime(this, this.reservationDate);

//		// 現在日の取得(時間は切り捨て)
//		Timestamp dspStartTs = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR");
//		// 画面表示上の開始日を計算
//		if(0 < this.dspPageNo)
//			dspStartTs = GrDate.addDate(dspStartTs, this.dspPageNo * 7);

		/**
		 * 日付 月（年、月、列幅）の繰り返し 最大2件 通常1件
		 */
		Calendar dspStartCal = GrDate.cnvTimestamp2Calendar(dspStartTs);
		Integer yearVal = dspStartCal.get(Calendar.YEAR);
		Integer monthVal = dspStartCal.get(Calendar.MONTH);
		Calendar dspEndCal = (Calendar)dspStartCal.clone();
		int cnt;
		for( cnt=0; cnt < 6; cnt++) {
			dspEndCal.add(Calendar.DATE, 1);
			if(dspEndCal.get(Calendar.YEAR) != yearVal || dspEndCal.get(Calendar.MONTH) != monthVal)
				break;
		}

		monthTitleItems = new ArrayList<MonthTitleData>();
		MonthTitleData mTitle = new MonthTitleData();
		mTitle.yearStr = yearVal.toString();
		monthVal++;
		mTitle.monthStr = monthVal.toString();
		if(6 == cnt) {
			mTitle.colsValue = 9;
			monthTitleItems.add(mTitle);
		} else {
			// 年月欄の枠が月末日でズレている不具合解消 (css) m.fujwiara 2014/06/20
			int cols = cnt + 2;
			mTitle.colsValue = cols;
			monthTitleItems.add(mTitle);

			yearVal = dspEndCal.get(Calendar.YEAR);
			monthVal = dspEndCal.get(Calendar.MONTH) + 1;

			mTitle = new MonthTitleData();
			mTitle.yearStr = yearVal.toString();
			mTitle.monthStr = monthVal.toString();
			mTitle.colsValue = 9 - cols;
			monthTitleItems.add(mTitle);
		}

		/**
		 * 日付 日（日付、曜日）の繰り返し 常に7件
		 */
		dateTitleItems = new ArrayList<DateTitleData>();
		for(int i=0; i < 7; i++){
			DateTitleData dTitle = new DateTitleData();
			Integer dayVal = dspStartCal.get(Calendar.DATE);
			dTitle.dateTs = GrDate.calendarToTimestamp(dspStartCal);
			dTitle.dateStr = dayVal.toString();
			dTitle.weekStr = "(" + GrDate.getDayOfWeekStr(dspStartCal.get(Calendar.DAY_OF_WEEK)) + ")";
			dateTitleItems.add(dTitle);
			dspStartCal.add(Calendar.DATE, 1);
		}

		/**
		 * 時刻表示データ（開店から終了までの予約時間単位）
		 */
		timeTitleItems = new ArrayList<TimeTitleData>();

		Calendar startTime = this.calFastOpenTime;
		Calendar endTime = this.calLateCloseTime;

		SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");

		// 予約時間単位を取得
		int rsvMinVal = hmml01005Logic.getResrvMinuteValue(this.sCompanyCd, this.sOfficeCd);

		// 予約受付開始時間の調整(分を予約時間単位にまるめる)
		int stMm = startTime.get(Calendar.MINUTE);
		int diffMm = (stMm / rsvMinVal) * rsvMinVal;
		if(0 < (stMm % rsvMinVal)) {
			diffMm += rsvMinVal;
		}
		startTime.set(Calendar.MINUTE, diffMm);

		//１営業日分の予約タイムリストを作成する
		while( startTime.before(endTime) ) {
			String dspStr = sdf.format(GrDate.calendarToTimestamp(startTime));
			int minute =  startTime.get(Calendar.MINUTE);

			TimeTitleData tTitle = new TimeTitleData();
			tTitle.timeStr = dspStr;
			if(0 == minute)
				tTitle.timeStyle = "timeJust";
			else
				tTitle.timeStyle = null;

			timeTitleItems.add(tTitle);
			startTime.add(Calendar.MINUTE, rsvMinVal);	// 予約時間単位加算
		}

		// 予約マージン数を取得
		int rsvMargin = hmml01005Logic.getResrvMarginValue(this.sCompanyCd);

		// オンタイムから予約不可時間を取得
		int psmReservationImpossibleOnTime = hmml01005Logic.getPsmReservationImpossibleOnTime(this.sCompanyCd, this.sOfficeCd);

		//指名無し枠数を取得
		int notNominateCapacity = hmml01005Logic.getScNotNominateCapacity(this.sCompanyCd, this.sOfficeCd);

		//店舗座席数を取得
		int seatCount = hmml01005Logic.getScSeatCount(this.sCompanyCd, this.sOfficeCd);

		// 予約タイムリスト取得(１週間分)
		this.settingResvTime( dspStartTs, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount );

		this.hasMessages = FacesMessageUtil.hasMessages();

		return null;
	}

	/**
	 * 予約可能範囲期間 取得
	 */
	private void getPsmAvailableReserveTerm() {
		this.psmAvailableReserveTerm = this.hmml01005Logic.getPsmAvailableReserveTerm( this.sCompanyCd, this.sOfficeCd );
		this.dispTermWeek = (this.psmAvailableReserveTerm / 7);
		this.availableDaysOnWeek = (this.psmAvailableReserveTerm % 7);
	}

	/**
	 * 予約タイムリスト取得(１週間分)
	 * @param dspStartTs
	 * @param rsvMargin
	 * @param rsvMinVal
	 * @param psmReservationImpossibleOnTime
	 * @param notNominateCapacity
	 * @param seatCount
	 */
	private void settingResvTime( Timestamp dspStartTs, int rsvMargin, int rsvMinVal, int psmReservationImpossibleOnTime, int notNominateCapacity, int seatCount ) throws ParseException {

		// 選択されたサービス(商品)
		// 選択されたサービスに要する時間
		List<ReservationDetailsDto> serviceItems = null;
		List<ReservationDetailsDto> serviceMonthlyMembershipItems = null;
		if (this.ticketsSelectedFlg == false && this.monthlyMembershipFeePaymentSelectedFlg == false) {
			serviceItems = hmml01005Logic.getServiceItemListIncludeMitei(this.rsvMiteiItems, this.rsvGoodsGroupDtoItems);
		} else if (this.ticketsSelectedFlg == false){
			serviceMonthlyMembershipItems = hmml01005Logic.getServiceItemListIncludeMonthlyMembershipFeePayment(this.rsvGoodsGroupDtoItems, this.rsvMonthlyMembershipFeePaymentItems);
		} else if (this.monthlyMembershipFeePaymentSelectedFlg == false) {
			serviceItems = hmml01005Logic.getServiceItemListIncludeCourseTickets(this.rsvGoodsGroupDtoItems, this.rsvCourseTicketItems);
		} else if(this.ticketsSelectedFlg == true && this.monthlyMembershipFeePaymentSelectedFlg == true) {
			serviceItems = hmml01005Logic.getServiceItemListIncludeCourseTickets(this.rsvGoodsGroupDtoItems, this.rsvCourseTicketItems);
			serviceMonthlyMembershipItems = hmml01005Logic.getServiceItemListIncludeMonthlyMembershipFeePayment(this.rsvGoodsGroupDtoItems, this.rsvMonthlyMembershipFeePaymentItems);
		}

		List<String> goodsIdList = new ArrayList<String>();
		if(serviceItems != null) {
			for (ReservationDetailsDto rdDto : serviceItems) {
				goodsIdList.add((String)rdDto.getGoodsId());
			}
		}
		if(serviceMonthlyMembershipItems != null) {
			for (ReservationDetailsDto rdDto : serviceMonthlyMembershipItems) {
				goodsIdList.add((String)rdDto.getGoodsId());
			}
		}
		serviceItems = null;
		serviceMonthlyMembershipItems = null;

		if(this.dispTermWeek > this.dspPageNo) {
			this.resvTime01Items = hmml01005Logic.getResrvTimeList(this.sCompanyCd, this.sOfficeCd, this.tantouId, dspStartTs, this.serviceTotalTime, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems);
			dspStartTs = GrDate.addDate(dspStartTs, 1);
			this.resvTime02Items = hmml01005Logic.getResrvTimeList(this.sCompanyCd, this.sOfficeCd, this.tantouId, dspStartTs, this.serviceTotalTime, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems);
			dspStartTs = GrDate.addDate(dspStartTs, 1);
			this.resvTime03Items = hmml01005Logic.getResrvTimeList(this.sCompanyCd, this.sOfficeCd, this.tantouId, dspStartTs, this.serviceTotalTime, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems);
			dspStartTs = GrDate.addDate(dspStartTs, 1);
			this.resvTime04Items = hmml01005Logic.getResrvTimeList(this.sCompanyCd, this.sOfficeCd, this.tantouId, dspStartTs, this.serviceTotalTime, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems);
			dspStartTs = GrDate.addDate(dspStartTs, 1);
			this.resvTime05Items = hmml01005Logic.getResrvTimeList(this.sCompanyCd, this.sOfficeCd, this.tantouId, dspStartTs, this.serviceTotalTime, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems);
			dspStartTs = GrDate.addDate(dspStartTs, 1);
			this.resvTime06Items = hmml01005Logic.getResrvTimeList(this.sCompanyCd, this.sOfficeCd, this.tantouId, dspStartTs, this.serviceTotalTime, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems);
			dspStartTs = GrDate.addDate(dspStartTs, 1);
			this.resvTime07Items = hmml01005Logic.getResrvTimeList(this.sCompanyCd, this.sOfficeCd, this.tantouId, dspStartTs, this.serviceTotalTime, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems);
		} else {

			List<List<ReservationTimeDto>> tempList = new ArrayList<List<ReservationTimeDto>>();
			for( int i=0; i < 7; i++ ) {
				if( i < this.availableDaysOnWeek ) {
					tempList.add( hmml01005Logic.getResrvTimeList(this.sCompanyCd, this.sOfficeCd, this.tantouId, dspStartTs, this.serviceTotalTime, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems) );
				} else {
					tempList.add( hmml01005Logic.getOverDayData(dspStartTs, rsvMinVal) );
				}
				dspStartTs = GrDate.addDate(dspStartTs, 1);
			}

			this.resvTime01Items = tempList.get(0);
			this.resvTime02Items = tempList.get(1);
			this.resvTime03Items = tempList.get(2);
			this.resvTime04Items = tempList.get(3);
			this.resvTime05Items = tempList.get(4);
			this.resvTime06Items = tempList.get(5);
			this.resvTime07Items = tempList.get(6);
		}

		goodsIdList = null;

		if (this.isCustomizeHotyoga()) {
			this.resvTime01Items = this.hmml01005Logic.createResvTimeList(this, resvTime01Items);
			this.resvTime02Items = this.hmml01005Logic.createResvTimeList(this, resvTime02Items);
			this.resvTime03Items = this.hmml01005Logic.createResvTimeList(this, resvTime03Items);
			this.resvTime04Items = this.hmml01005Logic.createResvTimeList(this, resvTime04Items);
			this.resvTime05Items = this.hmml01005Logic.createResvTimeList(this, resvTime05Items);
			this.resvTime06Items = this.hmml01005Logic.createResvTimeList(this, resvTime06Items);
			this.resvTime07Items = this.hmml01005Logic.createResvTimeList(this, resvTime07Items);
		} else if (this.isCustomizeOMG()) {
			this.resvTime01Items = this.hmml01005Logic.createOmgResvTimeList(this, resvTime01Items);
			this.resvTime02Items = this.hmml01005Logic.createOmgResvTimeList(this, resvTime02Items);
			this.resvTime03Items = this.hmml01005Logic.createOmgResvTimeList(this, resvTime03Items);
			this.resvTime04Items = this.hmml01005Logic.createOmgResvTimeList(this, resvTime04Items);
			this.resvTime05Items = this.hmml01005Logic.createOmgResvTimeList(this, resvTime05Items);
			this.resvTime06Items = this.hmml01005Logic.createOmgResvTimeList(this, resvTime06Items);
			this.resvTime07Items = this.hmml01005Logic.createOmgResvTimeList(this, resvTime07Items);
		}

		this.dateTitleItems.get(0).rsvCnt =  this.resvTime01Items.size();
		this.dateTitleItems.get(1).rsvCnt =  this.resvTime02Items.size();
		this.dateTitleItems.get(2).rsvCnt =  this.resvTime03Items.size();
		this.dateTitleItems.get(3).rsvCnt =  this.resvTime04Items.size();
		this.dateTitleItems.get(4).rsvCnt =  this.resvTime05Items.size();
		this.dateTitleItems.get(5).rsvCnt =  this.resvTime06Items.size();
		this.dateTitleItems.get(6).rsvCnt =  this.resvTime07Items.size();

		if (this.reservationDate.equals(this.dateTitleItems.get(0).dateTs)) {
			this.resvTimeItems = this.resvTime01Items;
		} else if (this.reservationDate.equals(this.dateTitleItems.get(1).dateTs)) {
			this.resvTimeItems = this.resvTime02Items;
		} else if (this.reservationDate.equals(this.dateTitleItems.get(2).dateTs)) {
			this.resvTimeItems = this.resvTime03Items;
		} else if (this.reservationDate.equals(this.dateTitleItems.get(3).dateTs)) {
			this.resvTimeItems = this.resvTime04Items;
		} else if (this.reservationDate.equals(this.dateTitleItems.get(4).dateTs)) {
			this.resvTimeItems = this.resvTime05Items;
		} else if (this.reservationDate.equals(this.dateTitleItems.get(5).dateTs)) {
			this.resvTimeItems = this.resvTime06Items;
		} else if (this.reservationDate.equals(this.dateTitleItems.get(6).dateTs)) {
			this.resvTimeItems = this.resvTime07Items;
		} else {
			this.resvTimeItems = new ArrayList<ReservationTimeDto>();
		}

		if (this.isCustomizeOMG() && this.initialFlg) {
			this.resvTimeItems = this.hmml01005Logic.initialResvTimeList(this, resvTimeItems);
			this.initialFlg = false;
		}
	}

	/**
	 * 予約担当選択画面へ戻る
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01001() {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		if(this.isCustomizeOMG()){
			return Hmml01006Page.class; // OMG用希望条件選択画面へ遷移
		}
		return Hmml01001Page.class;
	}

	/**
	 * 共通予約登録確認画面遷移処理
	 * @return Class
	 */
	public Class<? extends HmmlPage> comHmml01003(ReservationTimeDto resrvTimeTbl) {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}
		if(null == this.serviceTotalTime){
			return Hmml01000Page.class;		// データエラー(ブラウザバック対策)
		}

		/* Add start n.shinki 予約の排他制御の修正 */
		if( false == logoutStatus ) {
			// セッションから会員番号を取得
			if (this.kokyakuLoginDto == null) {
				this.kokyakuLoginDto = (KokyakuLoginDto)this.session.getAttribute(HmConst.HMML_LOGIN_USER_SESSION_KEY);
			}
			this.kaiinNo = this.kokyakuLoginDto.getKyaKaiinNo();

			//sCompanyCdとsOfficeCdが上書きされる可能性があるのでここでチェックする。
			if(!this.isCheckCompanyCdOfficeCd()) {
				this.multipleTabWindowErrorFlag = true;
				return Hmml01000Page.class;
			}

			//セッションから会社コード、店舗コードを取得
			this.sCompanyCd = this.hmmlDataDto.getCompanyCd();
			this.sOfficeCd = this.hmmlDataDto.getOfficeCd();

			// 予約可能数のチェック
			if (!hmml01005Logic.isReservationOK(this.sCompanyCd,this.sOfficeCd,this.kaiinNo)) {

				Integer count = hmml01005Logic.getReservationPossibleCount();

				//予約不可能の場合、メッセージ表示
				List<Object> obj = new ArrayList<Object>();
				obj.add(count.toString());
				FacesMessageUtil.addWarnMessage("Wapp5006", obj.toArray());
				return null;
			}
		}
		/* Add end n.shinki 予約の排他制御の修正 */

		// 予約日
		this.reservationDate = resrvTimeTbl.getDate();
		
		if(this.selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
			//for validation of reservation date, effective start date and expiration date
			Date effectiveStrtDate = null;
			Date expirationDate = null;
			boolean diff = false;
			
			for(SalesMonthlyMembershipFeeTicketsDto ssmmft : this.selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
				effectiveStrtDate = ssmmft.getEffectiveStartDate();
				expirationDate = ssmmft.getExpirationDate();
				diff = isWithinRange(this.reservationDate, effectiveStrtDate, expirationDate);
				if(diff == false) {
					FacesMessageUtil.addWarnMessage("Wapp5024");
					return null;
				}
			}
		}

		// 予約開始時間 reservationStartTime
		this.reservationStartTime = resrvTimeTbl.getStartTime();
		// 予約終了時間 reservationEndTime
		Calendar calEdTime = GrDate.cnvTimestampTime2Calendar(this.reservationStartTime, GrDate.timestampToTime(this.reservationStartTime));

		if(serviceTotalTime != null) {
			calEdTime.add(Calendar.HOUR_OF_DAY, this.serviceTotalTime.get(Calendar.HOUR_OF_DAY));
			calEdTime.add(Calendar.MINUTE, this.serviceTotalTime.get(Calendar.MINUTE));
			calEdTime.add(Calendar.SECOND, this.serviceTotalTime.get(Calendar.SECOND));
		}
		
		this.reservationEndTime = GrDate.calendarToTimestamp(calEdTime);

		// HMML共通データ設定
		if(null == this.hmmlDataDto)
			this.hmmlDataDto = new HmmlDataDto();

		this.hmmlDataDto.setDisplayReservation(true);	// レイアウト予約 表示
		this.hmmlDataDto.setRsvStaffName(this.tantouName);	// 担当スタッフ名
		this.hmmlDataDto.setRsvStaffImagePath(this.tantouImagePath);	// 担当スタッフ画像
		// 予約日付 時間設定
		this.hmmlDataDto.setRsvYy(GrDate.timestampToStr(this.reservationStartTime, "yyyy"));
		this.hmmlDataDto.setRsvMm(GrDate.timestampToStr(this.reservationStartTime, "MMM"));
		this.hmmlDataDto.setRsvDd(GrDate.timestampToStr(this.reservationStartTime, "d"));
		this.hmmlDataDto.setRsvWeekDay("(" + GrDate.getDayOfWeek(this.reservationStartTime) + ")");
		this.hmmlDataDto.setRsvStart(GrDate.timestampToStr(this.reservationStartTime, "HH:mm"));
		this.hmmlDataDto.setRsvEnd(GrDate.timestampToStr(this.reservationEndTime, "HH:mm"));

		if( true == logoutStatus ) {
			// ログイン画面へ
			return Hmml01030Page.class;
		}

		return Hmml01003Page.class;
	}
	
	/**
	 * Function to check whether the reservation date is within
	 * the monthly subscription
	 */
	public boolean isWithinRange(Timestamp rsvDate, Date startDate, Date endDate) {
		   return !(rsvDate.before(startDate) || rsvDate.after(endDate));
	}

	/**
	 * 前の週へ
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01002p() {

		// 予約可能範囲期間 取得
		this.getPsmAvailableReserveTerm();

		if( this.dispTermWeek < this.dspPageNo ) {
			this.dspPageNo = 0;
			this.dspPageNoBackup = this.dspPageNo;
			return null;
		}

		if( 0 < this.dspPageNo ) {
			this.dspPageNo--;
			this.dspPageNoBackup = this.dspPageNo;
			this.reservationDate = GrDate.addDate(this.reservationDate, -7);
		}

		return null;
	}

	/**
	 * 次の週へ
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01002n() {

		// 予約可能範囲期間 取得
		this.getPsmAvailableReserveTerm();

		if( this.dispTermWeek < this.dspPageNo ) {
			this.dspPageNo = 0;
			this.dspPageNoBackup = this.dspPageNo;
			return null;
		}

		if( this.dispTermWeek > this.dspPageNo ) {
			this.dspPageNo++;
			this.dspPageNoBackup = this.dspPageNo;
			this.reservationDate = GrDate.addDate(this.reservationDate, 7);
		}

		return null;
	}

	/**
	 * 年月行の列数文字列を取得
	 * @return 列数文字列
	 */
	public String getColsValueColspan(){
		return this.monthTitleItems.get(this.monthTitleIndex).colsValue.toString();
	}

	/**
	 * 予約タイムテーブル 予約登録確認画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01003() {

		ReservationTimeDto resrvTimeTbl = this.resvTimeItems.get(this.resvTimeIndex);

		return comHmml01003(resrvTimeTbl);
	}

	public Class<? extends HmmlPage> doHmml01002d() {

		this.reservationDate = this.dateTitleItems.get(this.dateTitleIndex).dateTs;

		if (this.reservationDate.equals(this.dateTitleItems.get(0).dateTs)) {
			this.resvTimeItems = this.resvTime01Items;
		} else if (this.reservationDate.equals(this.dateTitleItems.get(1).dateTs)) {
			this.resvTimeItems = this.resvTime02Items;
		} else if (this.reservationDate.equals(this.dateTitleItems.get(2).dateTs)) {
			this.resvTimeItems = this.resvTime03Items;
		} else if (this.reservationDate.equals(this.dateTitleItems.get(3).dateTs)) {
			this.resvTimeItems = this.resvTime04Items;
		} else if (this.reservationDate.equals(this.dateTitleItems.get(4).dateTs)) {
			this.resvTimeItems = this.resvTime05Items;
		} else if (this.reservationDate.equals(this.dateTitleItems.get(5).dateTs)) {
			this.resvTimeItems = this.resvTime06Items;
		} else if (this.reservationDate.equals(this.dateTitleItems.get(6).dateTs)) {
			this.resvTimeItems = this.resvTime07Items;
		}
		return null;
	}

	/**
	 *
	 * @author kakuta
	 *
	 * @return
	 */
	public String getAnchorIdOnClick(){
		return "linkSubmit('includeChildBody:hmml01005Form:resvTimeItems:" + this.resvTimeIndex + ":doHmml01003');";
	}

	/**
	 *
	 * @author kakuta
	 *
	 * @return
	 */
	public String getDateStrLinkOnClick(){
		return "linkSubmit('includeChildBody:hmml01005Form:dateTitleItems:" + this.dateTitleIndex + ":doHmml01002d');";
	}

	/**
	 *
	 * @author kakuta
	 *
	 * @return
	 */
	public boolean getDoHmml01002dDisabled(){
		if (this.dateTitleItems.get(this.dateTitleIndex).rsvCnt == 0) {
			return true;
		}
		return false;
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

	/**
	 *
	 * @author kakuta
	 *
	 * @return
	 */
	public String getDaySelStyle(){

		if (this.dateTitleItems.get(this.dateTitleIndex).rsvCnt == 0) {
			return "width:88px; color:#848484; cursor:default;";
		}
		if (this.reservationDate.equals(this.dateTitleItems.get(this.dateTitleIndex).dateTs)) {
			return "width:88px; background-color:#AFFFEB; color:#44B095; border:1px outset #6CB7A3";
		}

		return "width:88px; background-color:#95E6D2; color:#FFFFFF; border:1px outset #6CB7A3";

	}

	/**
	 *
	 * @author kakuta
	 *
	 * @return
	 */
	public boolean isResvTimeAvailable(){
		if (this.resvTimeItems != null && this.resvTimeItems.size() > 0) {
			return true;
		}
		return false;
	}
}
