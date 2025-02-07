/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約日時選択画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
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
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPreView;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.web.hmml.HmmlDataDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml010.ReservationTimeDto.ReservStatus;
import jp.co.groony.util.GrDate;

/**
 * PC用会員ページ － 予約日時選択画面
 *
 * @author abe
 *
 */
public class Hmml01002Page extends Hmml010Page {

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
	 * 店舗代表電話番号(画面表示用)
	 */
	@PageScope
	public String telNumberStr;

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

	@PageScope
	public List<TimeTitleData> timeTitleItems;

	/**
	 * Teedaが使用する変数
	 */
	@PageScope
	public Integer timeTitleIndex;
	@PageScope
	public String  timeStr;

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
	public String reservationCalenderPageText;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml01002Logic hmml01002Logic;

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

	@SubapplicationScope
	public HmPreView preViewStatus;

	/**
	 * カスタマイズ：電話問い合わせ誘導抑止有無
	 */
	@SubapplicationScope
	public String suppressAskByTel;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 * @throws ParseException
	 */
	public Class<? extends HmmlPage> initialize() throws ParseException {

		if(HmPreView.CALENDER == preViewStatus) {
			this.session.setAttribute( HmConst.LOGOUT_STATUS, false );
			this.rsvGoodsGroupDtoItems = new ArrayList<RsvGoodsGroupDto>();
		}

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
		this.dspPageNo = 0;

//		// 一番早い営業開始時刻と一番遅い営業終了時刻を初期化
//		hmml01002Logic.initOpenCloseTime(this, this.sCompanyCd, this.sOfficeCd);

		// 予約日に現在日付を設定
		this.reservationDate = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR");

		// 予約可能範囲期間
		this.getPsmAvailableReserveTerm();

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws ParseException
	 */
	public Class<? extends HmmlPage> prerender() throws ParseException, IOException {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		if(null == this.sCompanyCd || null == this.sOfficeCd || null == this.rsvGoodsGroupDtoItems) {
			return Hmml01000Page.class;
		}

		// カスタマイズ：電話問い合わせ誘導抑止有無取得
		this.suppressAskByTel = this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.HMML_CUSTOMIZE_SUPPRESS_ASK_BY_TEL);

		// カスタマイズ：電話問い合わせ誘導抑止有無をLogicクラスに設定
		this.hmml01002Logic.setSuppressAskByTel(this.isSuppressAskByTel());

		// HMML共通データ設定
		if(null == this.hmmlDataDto) {
			this.hmmlDataDto = new HmmlDataDto();
			// 店舗代表電話番号
			telNumberStr = null;
		}
		else {
			// 店舗代表電話番号
			telNumberStr = this.hmmlDataDto.getOfTel1();
		}

		// スタイル指定
		this.hmmlDataDto.setStyleColor("reserve");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setDisplayReservation(true);	// レイアウト予約 表示
		this.hmmlDataDto.setRsvTantouId(this.tantouId);	// 担当スタッフID
		this.hmmlDataDto.setRsvStaffName(this.tantouName);	// 担当スタッフ名
		this.hmmlDataDto.setRsvStaffNameFurigana(this.tantouNameFurigana);	// 担当スタッフ名ふりがな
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
		hmml01002Logic.initOpenCloseTime(this, this.sCompanyCd, this.sOfficeCd, dispStartDate, dispEndDate);

		// 一番早い営業開始時刻と一番遅い営業終了時刻を初期化
		hmml01002Logic.setOpenCloseTime(this.fastOpenTime, this.lateCloseTime);

		// 予約日の営業開始時刻と営業終了時刻を設定
		hmml01002Logic.setReservDayOpenCloseTime(this, this.reservationDate);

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
			mTitle.colsValue = 7;
			monthTitleItems.add(mTitle);
		} else {
			int cols = cnt + 1;
			mTitle.colsValue = cols;
			monthTitleItems.add(mTitle);

			yearVal = dspEndCal.get(Calendar.YEAR);
			monthVal = dspEndCal.get(Calendar.MONTH) + 1;

			mTitle = new MonthTitleData();
			mTitle.yearStr = yearVal.toString();
			mTitle.monthStr = monthVal.toString();
			mTitle.colsValue = 7 - cols;
			monthTitleItems.add(mTitle);
		}

		/**
		 * 日付 日（日付、曜日）の繰り返し 常に7件
		 */
		dateTitleItems = new ArrayList<DateTitleData>();
		for(int i=0; i < 7; i++){
			DateTitleData dTitle = new DateTitleData();
			Integer dayVal = dspStartCal.get(Calendar.DATE);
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
		int rsvMinVal = hmml01002Logic.getResrvMinuteValue(this.sCompanyCd, this.sOfficeCd);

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
		int rsvMargin = hmml01002Logic.getResrvMarginValue(this.sCompanyCd);

		// オンタイムから予約不可時間を取得
		int psmReservationImpossibleOnTime = hmml01002Logic.getPsmReservationImpossibleOnTime(this.sCompanyCd, this.sOfficeCd);

		//指名無し枠数を取得
		int notNominateCapacity = hmml01002Logic.getScNotNominateCapacity(this.sCompanyCd, this.sOfficeCd);

		//店舗座席数を取得
		int seatCount = hmml01002Logic.getScSeatCount(this.sCompanyCd, this.sOfficeCd);

		// 予約タイムリスト取得(１週間分)
		if(HmPreView.CALENDER != preViewStatus) {
			this.settingResvTime( dspStartTs, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount );
		} else {
			//プレビューの場合、お電話にてお問い合わせくださいを表示する。
			List<ReservationTimeDto> list = hmml01002Logic.getOverDayData(dspStartTs, rsvMinVal);
			this.resvTime01Items = list;
			this.resvTime02Items = list;
			this.resvTime03Items = list;
			this.resvTime04Items = list;
			this.resvTime05Items = list;
			this.resvTime06Items = list;
			this.resvTime07Items = list;
		}

		// ログインしたお客様の会社と選択された店舗番号で文言を取得する。
		ReservationTextManagementDto reservationTextManagementDto = hmml01002Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if(reservationTextManagementDto == null) reservationTextManagementDto = new ReservationTextManagementDto();
		reservationCalenderPageText = reservationTextManagementDto.getReservationCalenderPageText();

		this.hasMessages = FacesMessageUtil.hasMessages();

		return null;
	}

	/**
	 * 予約可能範囲期間 取得
	 */
	private void getPsmAvailableReserveTerm() {
		this.psmAvailableReserveTerm = this.hmml01002Logic.getPsmAvailableReserveTerm( this.sCompanyCd, this.sOfficeCd );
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
	 * @throws ParseException
	 */
	protected void settingResvTime( Timestamp dspStartTs, int rsvMargin, int rsvMinVal, int psmReservationImpossibleOnTime, int notNominateCapacity, int seatCount ) throws ParseException {

		// 選択されたサービス(商品)
		// 選択されたサービスに要する時間
		List<ReservationDetailsDto> serviceItems = null;
		List<ReservationDetailsDto> serviceMonthlyMembershipItems = null;
		if (this.ticketsSelectedFlg == false && this.monthlyMembershipFeePaymentSelectedFlg == false) {
			serviceItems = hmml01002Logic.getServiceItemListIncludeMitei(this.rsvMiteiItems, this.rsvGoodsGroupDtoItems);
		} else if(this.monthlyMembershipFeePaymentSelectedFlg == false) {
			serviceItems = hmml01002Logic.getServiceItemListIncludeCourseTickets(this.rsvGoodsGroupDtoItems, this.rsvCourseTicketItems);
		} else if(this.ticketsSelectedFlg == false) {
			serviceMonthlyMembershipItems = hmml01002Logic.getServiceItemListIncludeMonthlyMembershipFeePayment(this.rsvGoodsGroupDtoItems, this.rsvMonthlyMembershipFeePaymentItems);
		} else if(this.ticketsSelectedFlg == true && this.monthlyMembershipFeePaymentSelectedFlg == true) {
			serviceItems = hmml01002Logic.getServiceItemListIncludeCourseTickets(this.rsvGoodsGroupDtoItems, this.rsvCourseTicketItems);
			serviceMonthlyMembershipItems = hmml01002Logic.getServiceItemListIncludeMonthlyMembershipFeePayment(this.rsvGoodsGroupDtoItems, this.rsvMonthlyMembershipFeePaymentItems);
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
			this.resvTime01Items = hmml01002Logic.getResrvTimeList(this.sCompanyCd, this.sOfficeCd, this.tantouId, dspStartTs, this.serviceTotalTime, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems,this.selectedSalesMonthlyMembershipFeeTicketsDtoItems,this.multipleTantouItems);
			dspStartTs = GrDate.addDate(dspStartTs, 1);
			this.resvTime02Items = hmml01002Logic.getResrvTimeList(this.sCompanyCd, this.sOfficeCd, this.tantouId, dspStartTs, this.serviceTotalTime, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems,this.selectedSalesMonthlyMembershipFeeTicketsDtoItems,this.multipleTantouItems);
			dspStartTs = GrDate.addDate(dspStartTs, 1);
			this.resvTime03Items = hmml01002Logic.getResrvTimeList(this.sCompanyCd, this.sOfficeCd, this.tantouId, dspStartTs, this.serviceTotalTime, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems,this.selectedSalesMonthlyMembershipFeeTicketsDtoItems,this.multipleTantouItems);
			dspStartTs = GrDate.addDate(dspStartTs, 1);
			this.resvTime04Items = hmml01002Logic.getResrvTimeList(this.sCompanyCd, this.sOfficeCd, this.tantouId, dspStartTs, this.serviceTotalTime, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems,this.selectedSalesMonthlyMembershipFeeTicketsDtoItems,this.multipleTantouItems);
			dspStartTs = GrDate.addDate(dspStartTs, 1);
			this.resvTime05Items = hmml01002Logic.getResrvTimeList(this.sCompanyCd, this.sOfficeCd, this.tantouId, dspStartTs, this.serviceTotalTime, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems,this.selectedSalesMonthlyMembershipFeeTicketsDtoItems,this.multipleTantouItems);
			dspStartTs = GrDate.addDate(dspStartTs, 1);
			this.resvTime06Items = hmml01002Logic.getResrvTimeList(this.sCompanyCd, this.sOfficeCd, this.tantouId, dspStartTs, this.serviceTotalTime, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems,this.selectedSalesMonthlyMembershipFeeTicketsDtoItems,this.multipleTantouItems);
			dspStartTs = GrDate.addDate(dspStartTs, 1);
			this.resvTime07Items = hmml01002Logic.getResrvTimeList(this.sCompanyCd, this.sOfficeCd, this.tantouId, dspStartTs, this.serviceTotalTime, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems,this.selectedSalesMonthlyMembershipFeeTicketsDtoItems,this.multipleTantouItems);

		} else {

			List<List<ReservationTimeDto>> tempList = new ArrayList<List<ReservationTimeDto>>();
			for( int i=0; i < 7; i++ ) {
				if( i < this.availableDaysOnWeek ) {
					tempList.add( hmml01002Logic.getResrvTimeList(this.sCompanyCd, this.sOfficeCd, this.tantouId, dspStartTs, this.serviceTotalTime,  rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems,this.multipleTantouItems) );
				} else {
					tempList.add( hmml01002Logic.getOverDayData(dspStartTs, rsvMinVal) );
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

		// カレンダー文言設定画面より遷移した場合には予約時間帯のボタンの設定を再設定する。
		if (HmPreView.CALENDER == preViewStatus) {
			this.telNumberStr = preViewStatus.ofTel1;
			ReservationTimeDto reservationTimeDto = new ReservationTimeDto();
			reservationTimeDto.setReservStatus(ReservStatus.NG_OVER_SEAT);
			for (int i = 0; i < timeTitleItems.size(); i++) {
				this.resvTime01Items.add(reservationTimeDto);
				this.resvTime02Items.add(reservationTimeDto);
				this.resvTime03Items.add(reservationTimeDto);
				this.resvTime04Items.add(reservationTimeDto);
				this.resvTime05Items.add(reservationTimeDto);
				this.resvTime06Items.add(reservationTimeDto);
				this.resvTime07Items.add(reservationTimeDto);
			}
		}
		String reserveTelDispKbn = this.hmml01002Logic.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.RESERVE_TEL_DISP_KBN);
		if (reserveTelDispKbn == null) {
			reserveTelDispKbn = HmConst.RESERVE_TEL_DISP_KBN_TEL;
		}
		for (ReservationTimeDto rtDto: this.resvTime01Items) {
			rtDto.setReserveTelDispKbn(reserveTelDispKbn);
		}
		for (ReservationTimeDto rtDto: this.resvTime02Items) {
			rtDto.setReserveTelDispKbn(reserveTelDispKbn);
		}
		for (ReservationTimeDto rtDto: this.resvTime03Items) {
			rtDto.setReserveTelDispKbn(reserveTelDispKbn);
		}
		for (ReservationTimeDto rtDto: this.resvTime04Items) {
			rtDto.setReserveTelDispKbn(reserveTelDispKbn);
		}
		for (ReservationTimeDto rtDto: this.resvTime05Items) {
			rtDto.setReserveTelDispKbn(reserveTelDispKbn);
		}
		for (ReservationTimeDto rtDto: this.resvTime06Items) {
			rtDto.setReserveTelDispKbn(reserveTelDispKbn);
		}
		for (ReservationTimeDto rtDto: this.resvTime07Items) {
			rtDto.setReserveTelDispKbn(reserveTelDispKbn);
		}
	}

	/**
	 * 予約担当選択画面へ戻る
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01001() {

		if(HmPreView.ON == preViewStatus || HmPreView.CALENDER == preViewStatus || HmPreView.CONFIRMATION == preViewStatus){
			return null;
		}

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		// 担当者未定モード
		if (this.hmml01001SkipFlg) {
			return Hmml01000Page.class;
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
			if (!hmml01002Logic.isReservationOK(this.sCompanyCd,this.sOfficeCd,this.kaiinNo)) {

				Integer count = hmml01002Logic.getReservationPossibleCount();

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

		if(this.serviceTotalTime != null) {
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
	 * 予約タイムテーブル01 予約登録確認画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01003c01() {

		ReservationTimeDto resrvTimeTbl = this.resvTime01Items.get(this.resvTime01Index);

		return comHmml01003(resrvTimeTbl);
	}

	/**
	 * 予約タイムテーブル02 予約登録確認画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01003c02() {

		ReservationTimeDto resrvTimeTbl = this.resvTime02Items.get(this.resvTime02Index);

		return comHmml01003(resrvTimeTbl);
	}

	/**
	 * 予約タイムテーブル03 予約登録確認画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01003c03() {

		ReservationTimeDto resrvTimeTbl = this.resvTime03Items.get(this.resvTime03Index);

		return comHmml01003(resrvTimeTbl);
	}

	/**
	 * 予約タイムテーブル04 予約登録確認画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01003c04() {

		ReservationTimeDto resrvTimeTbl = this.resvTime04Items.get(this.resvTime04Index);

		return comHmml01003(resrvTimeTbl);
	}

	/**
	 * 予約タイムテーブル05 予約登録確認画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01003c05() {

		ReservationTimeDto resrvTimeTbl = this.resvTime05Items.get(this.resvTime05Index);

		return comHmml01003(resrvTimeTbl);
	}

	/**
	 * 予約タイムテーブル06 予約登録確認画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01003c06() {

		ReservationTimeDto resrvTimeTbl = this.resvTime06Items.get(this.resvTime06Index);

		return comHmml01003(resrvTimeTbl);
	}

	/**
	 * 予約タイムテーブル07 予約登録確認画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01003c07() {

		ReservationTimeDto resrvTimeTbl = this.resvTime07Items.get(this.resvTime07Index);

		return comHmml01003(resrvTimeTbl);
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
			return null;
		}

		if( 0 < this.dspPageNo ) {
			this.dspPageNo--;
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
			return null;
		}

		if( this.dispTermWeek > this.dspPageNo ) {
			dspPageNo++;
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
	 * 時間列のスタイル文字列を取得
	 * @return スタイル文字列
	 */
	public String getTimeClassValueClass(){
		return this.timeTitleItems.get(this.timeTitleIndex).timeStyle;
	}

	/**
	 * 予約タイムテーブル01のスタイル文字列を取得
	 * @return スタイル文字列
	 */
	public String getSts01ClassValueClass(){
		return this.resvTime01Items.get(this.resvTime01Index).getRowStyle();
	}

	/**
	 * 予約タイムテーブル01の行の高さを取得(休日の場合のみ使用する)
	 * @return 高さスタイル文字列
	 */
	public String getRow01HeightValueStyle(){
		Integer rowPx =  this.resvTime01Items.get(this.resvTime01Index).getRowHeight();
		String retStr = "height:" + rowPx.toString() + "px;";
		return retStr;
	}

	/**
	 * 予約タイムテーブル01の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getDoHmml01003c01LinkOnclick(){
		return "linkSubmit('includeChildBody:hmml01002Form:resvTime01Items:" + this.resvTime01Index + ":doHmml01003c01');";
	}

	/**
	 * 予約タイムテーブル02のスタイル文字列を取得
	 * @return スタイル文字列
	 */
	public String getSts02ClassValueClass(){
		return this.resvTime02Items.get(this.resvTime02Index).getRowStyle();
	}

	/**
	 * 予約タイムテーブル02の行の高さを取得(休日の場合のみ使用する)
	 * @return 高さスタイル文字列
	 */
	public String getRow02HeightValueStyle(){
		Integer rowPx =  this.resvTime02Items.get(this.resvTime02Index).getRowHeight();
		String retStr = "height:" + rowPx.toString() + "px;";
		return retStr;
	}

	/**
	 * 予約タイムテーブル02の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getDoHmml01003c02LinkOnclick(){
		return "linkSubmit('includeChildBody:hmml01002Form:resvTime02Items:" + this.resvTime02Index + ":doHmml01003c02');";
	}

	/**
	 * 予約タイムテーブル03のスタイル文字列を取得
	 * @return スタイル文字列
	 */
	public String getSts03ClassValueClass(){
		return this.resvTime03Items.get(this.resvTime03Index).getRowStyle();
	}

	/**
	 * 予約タイムテーブル03の行の高さを取得(休日の場合のみ使用する)
	 * @return 高さスタイル文字列
	 */
	public String getRow03HeightValueStyle(){
		Integer rowPx =  this.resvTime03Items.get(this.resvTime03Index).getRowHeight();
		String retStr = "height:" + rowPx.toString() + "px;";
		return retStr;
	}

	/**
	 * 予約タイムテーブル03の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getDoHmml01003c03LinkOnclick(){
		return "linkSubmit('includeChildBody:hmml01002Form:resvTime03Items:" + this.resvTime03Index + ":doHmml01003c03');";
	}

	/**
	 * 予約タイムテーブル04のスタイル文字列を取得
	 * @return スタイル文字列
	 */
	public String getSts04ClassValueClass(){
		return this.resvTime04Items.get(this.resvTime04Index).getRowStyle();
	}

	/**
	 * 予約タイムテーブル04の行の高さを取得(休日の場合のみ使用する)
	 * @return 高さスタイル文字列
	 */
	public String getRow04HeightValueStyle(){
		Integer rowPx =  this.resvTime04Items.get(this.resvTime04Index).getRowHeight();
		String retStr = "height:" + rowPx.toString() + "px;";
		return retStr;
	}

	/**
	 * 予約タイムテーブル04の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getDoHmml01003c04LinkOnclick(){
		return "linkSubmit('includeChildBody:hmml01002Form:resvTime04Items:" + this.resvTime04Index + ":doHmml01003c04');";
	}

	/**
	 * 予約タイムテーブル05のスタイル文字列を取得
	 * @return スタイル文字列
	 */
	public String getSts05ClassValueClass(){
		return this.resvTime05Items.get(this.resvTime05Index).getRowStyle();
	}

	/**
	 * 予約タイムテーブル05の行の高さを取得(休日の場合のみ使用する)
	 * @return 高さスタイル文字列
	 */
	public String getRow05HeightValueStyle(){
		Integer rowPx =  this.resvTime05Items.get(this.resvTime05Index).getRowHeight();
		String retStr = "height:" + rowPx.toString() + "px;";
		return retStr;
	}

	/**
	 * 予約タイムテーブル05の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getDoHmml01003c05LinkOnclick(){
		return "linkSubmit('includeChildBody:hmml01002Form:resvTime05Items:" + this.resvTime05Index + ":doHmml01003c05');";
	}

	/**
	 * 予約タイムテーブル06のスタイル文字列を取得
	 * @return スタイル文字列
	 */
	public String getSts06ClassValueClass(){
		return this.resvTime06Items.get(this.resvTime06Index).getRowStyle();
	}

	/**
	 * 予約タイムテーブル06の行の高さを取得(休日の場合のみ使用する)
	 * @return 高さスタイル文字列
	 */
	public String getRow06HeightValueStyle(){
		Integer rowPx =  this.resvTime06Items.get(this.resvTime06Index).getRowHeight();
		String retStr = "height:" + rowPx.toString() + "px;";
		return retStr;
	}

	/**
	 * 予約タイムテーブル06の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getDoHmml01003c06LinkOnclick(){
		return "linkSubmit('includeChildBody:hmml01002Form:resvTime06Items:" + this.resvTime06Index + ":doHmml01003c06');";
	}

	/**
	 * 予約タイムテーブル07のスタイル文字列を取得
	 * @return スタイル文字列
	 */
	public String getSts07ClassValueClass(){
		return this.resvTime07Items.get(this.resvTime07Index).getRowStyle();
	}
	/**
	 * 予約タイムテーブル07の行の高さを取得(休日の場合のみ使用する)
	 * @return 高さスタイル文字列
	 */
	public String getRow07HeightValueStyle(){
		Integer rowPx =  this.resvTime07Items.get(this.resvTime07Index).getRowHeight();
		String retStr = "height:" + rowPx.toString() + "px;";
		return retStr;
	}

	/**
	 * 予約タイムテーブル07の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getDoHmml01003c07LinkOnclick(){
		return "linkSubmit('includeChildBody:hmml01002Form:resvTime07Items:" + this.resvTime07Index + ":doHmml01003c07');";
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

	/**
	 * カスタマイズ：電話問い合わせ誘導抑止有無を返す
	 * @return boolean
	 */
	public boolean isSuppressAskByTel() {
		return (null != this.suppressAskByTel && this.suppressAskByTel.equals(HmConst.HM_CUSTOMIZE_ON)) ? true : false;
	}
}
