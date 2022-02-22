/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約日時選択画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.NewReservationFormDto;
import jp.co.groony.hm.dto.NewReservationFormTimeDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmml.HmmlDataDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml010.ReservationTimeDto.ReservStatus;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;



/**
 * 新規予約フォーム 店舗、予約日時選択
 *
 * @author ikemoto
 *
 */
public class Hmml01010Page extends Hmml01002Page {

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmml01010Page.class);


	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * フォーム番号（パラメータ）
	 */
	@SubapplicationScope
	public Integer sFormNo;

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * フォームタイトル
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String formTitle;

	/**
	 * フォームタイトル画像URL
	 */
	@PageScope
	public String formTitleImageUrl;

	/**
	 * 同意文タイトル
	 */
	@PageScope
	public String agreementTitle;

	/**
	 * 同意文
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String agreementText;

	/**
	 * 同意書ファイルURL
	 */
	@PageScope
	public String agreementUrl;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 店舗住所
	 */
	@PageScope
	public String ofAddress;

	/**
	 * 店舗電話番号
	 */
	@PageScope
	public String ofTel1;

	/**
	 * 店舗紹介 地図
	 */
	@PageScope
	public String syoukaiMapUrl;

	/**
	 * ヘッダメッセージ
	 * セッションタイムアウトなど
	 * （エラー発生時に画面を触れないようにした allMessagesは予約時のチェックでしようするので別にした）
	 */
	@PageScope
	public String header_err_msg;

	/**
	 * カスタマイズトラッキングタグ
	 */
	@PageScope
	public String customizeTruckingHeadTag;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 店舗数
	 */
	@SubapplicationScope
	public int officeCnt;

	/**
	 * header_err_msg エラーメッセージ表示
	 */
	@PageScope
	public boolean errFlg;

	/**
	 * 予約完了 true
	 */
	@SubapplicationScope
	public boolean resCmpFlg;

	/**
	 * 予約時間単位を取得
	 */
	@SubapplicationScope
	public Integer rsvMinVal;

	/**
	 * メンテナンスメッセージ
	 */
	@PageScope
	public String maintenanceMsg;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/


	/**
	 * 画面ロジック
	 */
	public transient Hmml01010Logic hmml01010Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 * @throws ParseException
	 */
	public Class<? extends HmmlPage> initialize() {


		if(null == this.sCompanyCd || null == this.sFormNo) {
			this.errFlg = true;
			this.header_err_msg = "URLが正しくありません。";
			return null;
		}

		//新規予約フォームの有無
		NewReservationFormDto newReservationFormDto = this.hmml01010Logic.getNewReservationFormDto(this.sCompanyCd, this.sFormNo);
		if(newReservationFormDto == null) {
			this.errFlg = true;
			this.header_err_msg = "予約登録はご利用できません。（新規予約フォーム無効）";
			return null;
		}
		newReservationFormDto = null;

		this.session.setAttribute(HmmlPage.SESSION_OFFICE_CD_NAME, this.sOfficeCd);

		// 表示ページ番号初期化
		this.dspPageNo = 0;

		// 予約日に現在日付を設定
		this.reservationDate = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR");

		// 予約可能範囲期間
		this.getPsmAvailableReserveTerm();

		//ライブメンバーズアクセスログ登録
		try {
			if (this.getClass().getName().contains("Hmml01010Page")) {
				this.hmml01010Logic.insLmAccessLog(this.sCompanyCd, 4, request, this.getUserAgent(true));
			}
		} catch (Exception e) {
			clog.warn("ライブメンバーズアクセスログ登録失敗", e);
		}

		// メンテナンスメッセージ取得
		String mntMsgDispFlg = this.hmCommonLogic.getStrParam(null, null, HmConst.HMMAINTENANCEMESSAGE_DISP_FLG);
		if (HmConst.PARAM_ON.equals(mntMsgDispFlg)) {
			this.maintenanceMsg = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML01010_MAINTENANCEMESSAGE);
		}

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws ParseException
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws ParseException, IOException {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			this.errFlg = true;
			this.header_err_msg = "セッションタイムアウトが発生しました。最初から入力をやり直してください。";
			return null;
		}

		if(null == this.sCompanyCd || null == this.sFormNo || null == this.sOfficeCd) {
			this.errFlg = true;
			this.header_err_msg = "セッションタイムアウトが発生しました。最初から入力をやり直してください。";
			return null;
		}

		//予約登録済
		if (this.resCmpFlg) {
			this.errFlg = true;
			this.header_err_msg = "予約の登録は完了しています。無効な操作です。";
			return null;
		}

		this.truckingHeadTag = "";
		//新規予約フォーム有効
		boolean newReservationFormFlg = false;
		ReservationTextManagementDto reservationTextManagementDto = this.hmml01010Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {
			newReservationFormFlg = reservationTextManagementDto.isNewReservationFormFlg();
			this.truckingHeadTag = reservationTextManagementDto.getTruckingHeadTag();
			this.syoukaiMapUrl = reservationTextManagementDto.getSyoukaiMapUrl();
		}
		reservationTextManagementDto = null;

		//カスタマイズトラッキングタグ設定
		this.setCustomizeTruckingHeadTag(this.sCompanyCd);

		if (!newReservationFormFlg) {

			this.errFlg = true;
			this.header_err_msg = "予約登録はご利用できません。（新規予約フォームが無効）";
			return null;
		}

		//営業時間の登録有無
		if (!this.hmml01010Logic.isExistsChangeDateTime(this.sCompanyCd, this.sOfficeCd)) {

			this.errFlg = true;
			this.header_err_msg = "予約登録はご利用できません。（営業時間の登録なし）";
			return null;
		}

		//新規予約フォーム
		NewReservationFormDto newReservationFormDto = this.hmml01010Logic.getNewReservationFormDto(this.sCompanyCd, this.sFormNo);
		if (newReservationFormDto != null) {
			//フォームタイトル
			this.formTitle = newReservationFormDto.getFormTitle();
			//フォームタイトル画像URL
			if (!GrStr.isBlank(newReservationFormDto.getFormTitleImage())) {
				this.formTitleImageUrl =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + "/" +
					HmConst.COMPANY_FOLDER_NAME + "/" +
					this.sCompanyCd + "/" + HmConst.LM_FOLDER_NAME + "/" + HmConst.LM_NEW_FORM_FOLDER_NAME + "/" +
					this.sFormNo + "/" + newReservationFormDto.getFormTitleImage();
			}
			//同意文タイトル
			this.agreementTitle = newReservationFormDto.getAgreementTitle();
			//同意文
			this.agreementText = newReservationFormDto.getAgreementText();
			//同意書ファイルURL
			this.agreementUrl = newReservationFormDto.getAgreementUrl();
		}
		newReservationFormDto = null;

		//店舗
		OfficeDto officeDto = this.hmml01010Logic.getOfficeDto(this.sCompanyCd, this.sOfficeCd);
		if (officeDto != null) {

			//店舗名
			this.ofName = officeDto.getOfName();
			//店舗住所
			this.ofAddress = officeDto.getOfAddress();
			//店舗電話番号
			this.ofTel1 = officeDto.getOfTel1();
		}
		officeDto = null;

		//予約商品
		this.rsvGoodsGroupDtoItems = this.hmml01010Logic.getRsvGoodsGroupDtoList(this.sCompanyCd, this.sFormNo, this.sOfficeCd);
		if(null == this.rsvGoodsGroupDtoItems) {
			this.errFlg = true;
			this.header_err_msg = "予約登録はご利用できません。（商品無効）";
			return null;
		}

		// 選択されたサービスに要する時間
		this.serviceTotalTime = hmml01010Logic.getServiceTotalTimeIncludeMitei(this.rsvMiteiItems, this.rsvGoodsGroupDtoItems);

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

		List<String> goodsIdList = this.hmml01010Logic.getSelectedGoodsID(this.rsvGoodsGroupDtoItems); // 選択商品ID取得
		this.hmmlDataDto.setGoodsIdList(goodsIdList);

		this.hmmlDataDto.setCompanyCd(this.sCompanyCd);
		this.hmmlDataDto.setOfficeCd(this.sOfficeCd);


		//新規予約フォーム  予約受付時間
		List<NewReservationFormTimeDto> newReservationFormTimeDtoList = this.hmml01010Logic.getNewReservationFormTimeDtoList(this.sCompanyCd, this.sFormNo, this.sOfficeCd);
		if (newReservationFormTimeDtoList.size() == 0) {

			this.errFlg = true;
			this.header_err_msg = "予約登録はご利用できません。（受付時間未登録）";
			return null;
		}

		// 現在日の取得(時間は切り捨て)
		Timestamp dspStartTs = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR");
		// 画面表示上の開始日を計算
		if(0 < this.dspPageNo)
			dspStartTs = GrDate.addDate(dspStartTs, this.dspPageNo * 7);

		Date dispStartDate = GrDate.timestampToDate(dspStartTs);
		Date dispEndDate = GrDate.addDate(dispStartDate, 6);

		// 一番早い営業開始時刻と一番遅い営業終了時刻を初期化
		this.hmml01002Logic.initOpenCloseTime(this, this.sCompanyCd, this.sOfficeCd, dispStartDate, dispEndDate);


		//受付開始時間
		Time formStartTime = null;
		//最終受付終了時間
		Time formEndTime = null;
		for (NewReservationFormTimeDto newReservationFormTimeDto: newReservationFormTimeDtoList) {
			if(formStartTime == null || newReservationFormTimeDto.getStartTime().compareTo(formStartTime) < 0) {
				formStartTime = newReservationFormTimeDto.getStartTime();
			}
			if(formEndTime == null || newReservationFormTimeDto.getEndTime().compareTo(formEndTime) > 0) {
				formEndTime = newReservationFormTimeDto.getEndTime();
			}
		}
		Calendar startTime = GrDate.cnvTime2Calendar(formStartTime);
		Timestamp formEndTimestamp = GrDate.calendarToTimestamp(GrDate.cnvTimestampTime2Calendar(dspStartTs, formEndTime));

		//予約可否チェックのため最終受付終了時間+作業時間を保持
		//作業時間
		Timestamp sv_total = GrDate.calendarToTimestamp(this.serviceTotalTime);
		//作業時間（時）
		int sv_h = Integer.parseInt(GrDate.timestampToStr(sv_total, "H"));
		//作業時間（分）
		int sv_m = Integer.parseInt(GrDate.timestampToStr(sv_total, "m"));

		//作業時間の登録無し
		if (sv_h == 0 && sv_m == 0) {

			this.errFlg = true;
			this.header_err_msg = "予約登録はご利用できません。（商品作業時間の登録無し）";
			return null;
		}

		//最終受付終了時間+作業時間を保持
		Timestamp res_ch_time = GrDate.addHourTimestamp(formEndTimestamp, sv_h);
		res_ch_time = GrDate.addMinuteTimestamp(res_ch_time, sv_m);
		Time serviceEndTime = GrDate.strToTime(GrDate.timestampToStr(res_ch_time, "HH:mm"), "HH:mm");


		//最終時間をリストに表示させるため+1分
		formEndTimestamp = GrDate.addMinuteTimestamp(formEndTimestamp, 1);
		formEndTime = GrDate.strToTime(GrDate.timestampToStr(formEndTimestamp, "HH:mm"), "HH:mm");
		Calendar endTime = GrDate.cnvTime2Calendar(formEndTime);

		//営業開始時間を受付開始時間で上書き
		if (GrDate.checkTime(this.fastOpenTime, formStartTime)) {
			this.fastOpenTime = formStartTime;
		}

		//this.lateCloseTimeは時間軸の表示に使われるので受付終了時間で上書き
		if (GrDate.checkTime(serviceEndTime, this.lateCloseTime)) {
			this.lateCloseTime = serviceEndTime;
		}

		// 一番早い営業開始時刻と一番遅い営業終了時刻を初期化
		this.hmml01002Logic.setOpenCloseTime(this.fastOpenTime, this.lateCloseTime);

		// 予約日の営業開始時刻と営業終了時刻を設定
		this.hmml01002Logic.setReservDayOpenCloseTime(this, this.reservationDate);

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
			dTitle.dayOfWeek = dspStartCal.get(Calendar.DAY_OF_WEEK);
			dTitle.weekStr = "(" + GrDate.getDayOfWeekStr(dTitle.dayOfWeek) + ")";
			dateTitleItems.add(dTitle);
			dspStartCal.add(Calendar.DATE, 1);
		}

		/**
		 * 時刻表示データ（開店から終了までの予約時間単位）
		 */
		timeTitleItems = new ArrayList<TimeTitleData>();


		SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");

		// 予約時間単位を取得（受付時間の最小単位）
		this.rsvMinVal = this.hmml01010Logic.getResrvMinuteValue(newReservationFormTimeDtoList, sv_total);

		// 予約受付開始時間の調整(分を予約時間単位にまるめる)
		int stMm = startTime.get(Calendar.MINUTE);
		int diffMm = (stMm / rsvMinVal) * rsvMinVal;
		if(0 < (stMm % rsvMinVal)) {
			diffMm += rsvMinVal;
		}
		startTime.set(Calendar.MINUTE, diffMm);

		//１営業日分の予約タイムリストを作成する
		while( startTime.before(endTime)) {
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
		int rsvMargin = this.hmml01002Logic.getResrvMarginValue(this.sCompanyCd);

		// オンタイムから予約不可時間を取得
		int psmReservationImpossibleOnTime = this.hmml01010Logic.getPsmReservationImpossibleOnTime(this.sCompanyCd, this.sOfficeCd);

		//指名無し枠数を取得
		int notNominateCapacity = this.hmml01010Logic.getScNotNominateCapacity(this.sCompanyCd, this.sOfficeCd);

		//店舗座席数を取得
		int seatCount = this.hmml01010Logic.getScSeatCount(this.sCompanyCd, this.sOfficeCd);

		this.ticketsSelectedFlg = false;

		// 予約タイムリスト取得(１週間分)
		this.settingResvTime( dspStartTs, rsvMargin, rsvMinVal, psmReservationImpossibleOnTime, notNominateCapacity, seatCount);

		//予約タイムリスト 受付時間以外を削除
		int[] delCnt = new int[7];
		delCnt[0] = this.fixResvTimeList(this.resvTime01Items, newReservationFormTimeDtoList, dateTitleItems.get(0).dayOfWeek);
		delCnt[1] = this.fixResvTimeList(this.resvTime02Items, newReservationFormTimeDtoList, dateTitleItems.get(1).dayOfWeek);
		delCnt[2] = this.fixResvTimeList(this.resvTime03Items, newReservationFormTimeDtoList, dateTitleItems.get(2).dayOfWeek);
		delCnt[3] = this.fixResvTimeList(this.resvTime04Items, newReservationFormTimeDtoList, dateTitleItems.get(3).dayOfWeek);
		delCnt[4] = this.fixResvTimeList(this.resvTime05Items, newReservationFormTimeDtoList, dateTitleItems.get(4).dayOfWeek);
		delCnt[5] = this.fixResvTimeList(this.resvTime06Items, newReservationFormTimeDtoList, dateTitleItems.get(5).dayOfWeek);
		delCnt[6] = this.fixResvTimeList(this.resvTime07Items, newReservationFormTimeDtoList, dateTitleItems.get(6).dayOfWeek);
		//0以外の最小値を削除行数とする
		int delmin = 0;
		for (int i = 0; i < 7; i++) {
			if (delCnt[i] != 0 && (delmin == 0 || delmin > delCnt[i])) {
				delmin = delCnt[i];
			}
		}
		//営業時間の削除有り
		if (delmin > 0) {

			//受付時間以外を削除
			TimeTitleData tTitle = null;
			Iterator<TimeTitleData> itr = this.timeTitleItems.iterator();
			while(itr.hasNext()){
				tTitle = (TimeTitleData)itr.next();
				Time t = GrDate.strToTime(tTitle.timeStr, "HH:mm");
				boolean existFlg = false;
				for (NewReservationFormTimeDto newReservationFormTimeDto : newReservationFormTimeDtoList) {
					//対象時間内
					if(t.compareTo(newReservationFormTimeDto.getStartTime()) >= 0 && newReservationFormTimeDto.getEndTime().compareTo(t) >= 0){
						existFlg = true;
						break;
					}
				}
				if (!existFlg) {
					itr.remove();
				}
			}
			itr = null;
		}


		this.hasMessages = FacesMessageUtil.hasMessages();

		return null;
	}

	/**
	 * 予約可能範囲期間 取得
	 */
	public void getPsmAvailableReserveTerm() {
		this.psmAvailableReserveTerm = this.hmml01010Logic.getPsmAvailableReserveTerm( this.sCompanyCd, this.sOfficeCd );
		this.dispTermWeek = (this.psmAvailableReserveTerm / 7);
		this.availableDaysOnWeek = (this.psmAvailableReserveTerm % 7);
	}

	/**
	 * カスタマイズトラッキングタグ設定（新規予約フォームの予約完了以外用）
	 * @param companyCd
	 */
	private void setCustomizeTruckingHeadTag(Integer companyCd) {
		String customizeTruckingHeadTagParam = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMML01009_14_CUSTOMIZE_TRUCKING_HEAD_TAG);
		if(GrStr.isBlank(customizeTruckingHeadTagParam)) {
			//パラメータが存在しない場合設定なし
			this.customizeTruckingHeadTag = null;
		}else {
			//パラメータが存在する場合そのタグを設定する

			//現状置換処理は無し

			//パラメータのタグを設定
			this.customizeTruckingHeadTag = customizeTruckingHeadTagParam;
		}
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return null;
	}

	/**
	 * 予約タイムリスト 受付時間以外を削除
	 *
	 * @param resvTimeItems
	 * @param newReservationFormTimeDtoList
	 * @param dayOfWeek Calendar.DAY_OF_WEEK
	 * @return 削除行数
	 */
	private int fixResvTimeList(List<ReservationTimeDto> resvTimeItems, List<NewReservationFormTimeDto> newReservationFormTimeDtoList, int dayOfWeek) {

		//予約不可
		if (resvTimeItems.size() == 1 && resvTimeItems.get(0).getRowCount() != 0) {
			return 0;
		}

		int delCnt = 0;

		//予約タイムリスト 受付時間以外を削除
		ReservationTimeDto reservationTimeDto = null;
		Iterator<ReservationTimeDto> itr = resvTimeItems.iterator();
		while(itr.hasNext()){
		    reservationTimeDto = (ReservationTimeDto)itr.next();
		    Time r_startTime = GrDate.strToTime(GrDate.timestampToStr(reservationTimeDto.getStartTime(), "HH:mm"), "HH:mm");

		    boolean existFlg = false;
		    boolean weektFlg = false;
			for (NewReservationFormTimeDto newReservationFormTimeDto : newReservationFormTimeDtoList) {
				//対象時間内
				if(r_startTime.compareTo(newReservationFormTimeDto.getStartTime()) >= 0 && newReservationFormTimeDto.getEndTime().compareTo(r_startTime) >= 0) {
					existFlg = true;

					if (this.isReserveAbleWeek(newReservationFormTimeDto, dayOfWeek)) {
						weektFlg = true;
					}
				}
			}
			//対象曜日無し
			if (!weektFlg) {
				reservationTimeDto.setReservStatusNgNewForm();
			}
			if (!existFlg) {
				itr.remove();
				delCnt++;
			}
		}
		itr = null;

		return delCnt;
	}

	/**
	 * 曜日による予約可否
	 * @param newReservationFormTimeDto
	 * @param dayOfWeek
	 * @return
	 */
	private boolean isReserveAbleWeek(NewReservationFormTimeDto newReservationFormTimeDto, int dayOfWeek) {

		switch ( dayOfWeek ) {
			case Calendar.SUNDAY:
				return newReservationFormTimeDto.isSunFlg();
			case Calendar.MONDAY:
				return newReservationFormTimeDto.isMonFlg();
			case Calendar.TUESDAY:
				return newReservationFormTimeDto.isTueFlg();
			case Calendar.WEDNESDAY:
				return newReservationFormTimeDto.isWedFlg();
			case Calendar.THURSDAY:
				return newReservationFormTimeDto.isThursFlg();
			case Calendar.FRIDAY:
				return newReservationFormTimeDto.isFriFlg();
			case Calendar.SATURDAY:
				return newReservationFormTimeDto.isSatFlg();
			default:
				return false;
	    }
	}

	/**
	 * フォームタイトル画像の有無
	 * @return
	 */
	public boolean isNullFormTitleImage() {
		return GrStr.isBlank(this.formTitleImageUrl);
	}

	/**
	 * フォームタイトル画像URL
	 * @return
	 */
	public String getformTitleImageSrc() {
		return this.formTitleImageUrl;
	}

	/**
	 * フォームタイトルの有無
	 * @return
	 */
	public boolean isNullFormTitle() {
		return GrStr.isBlank(this.formTitle);
	}

	/**
	 * 同意文タイトルの有無
	 * @return
	 */
	public boolean isNullAgreementTitle() {
		return GrStr.isBlank(this.agreementTitle);
	}

	/**
	 * 同意文の有無
	 * @return
	 */
	public boolean isNullAgreementText() {
		return GrStr.isBlank(this.agreementText);
	}

	/**
	 * 同意書ファイルURLの有無
	 * @return
	 */
	public boolean isNullAgreementUrl() {
		return GrStr.isBlank(this.agreementUrl);
	}

	public String getagreementUrlHref() {
		return this.agreementUrl;
	}

	/**
	 * 店舗住所の有無
	 * @return
	 */
	public boolean isNullOfAddress() {
		return GrStr.isBlank(this.ofAddress);
	}

	/**
	 * 店舗電話番号の有無
	 * @return
	 */
	public boolean isNullOfTel1() {
		return GrStr.isBlank(this.ofTel1);
	}

	/**
	 *
	 * @return
	 */
	public String getofTel1LinkHref() {
		return "tel:" + this.ofTel1.replaceAll("-", "");
	}

	/**
	 * 店舗紹介 地図の有無
	 * @return
	 */
	public boolean isNullSyoukaiMapUrl() {
		return GrStr.isBlank(this.syoukaiMapUrl);
	}

	/**
	 * 対象店舗が１つ(true)
	 * @return
	 */
	public boolean isOneOffice() {
		return this.officeCnt == 1;
	}

	/**
	 * 月タイトルリストの最後
	 * @return
	 */
	public boolean isMonthTitleItemsLast() {
		return (this.monthTitleItems.size() == this.monthTitleIndex+1);
	}

	/**
	 * 曜日クラス
	 * @param idx
	 * @return
	 */
	private String weekClass(int idx) {

		if (this.dateTitleItems == null) {
			return "";
		}

		if (this.dateTitleItems.get(idx).dayOfWeek == 1) {
			return "sun";
		} else if (this.dateTitleItems.get(idx).dayOfWeek == 7) {
			return "sat";
		} else {
			return "";
		}
	}

	/**
	 * 曜日の色（日付）
	 * @return
	 */
	public String getdayOfWeekClass() {
		return this.weekClass(dateTitleIndex);
	}

	/**
	 * 曜日の色（時間）1週目
	 *
	 * @return
	 */
	public String getweekTime1Class() {
		return this.weekClass(0);
	}

	/**
	 * 曜日の色（時間）2週目
	 *
	 * @return
	 */
	public String getweekTime2Class() {
		return this.weekClass(1);
	}

	/**
	 * 曜日の色（時間）3週目
	 *
	 * @return
	 */
	public String getweekTime3Class() {
		return this.weekClass(2);
	}

	/**
	 * 曜日の色（時間）4週目
	 *
	 * @return
	 */
	public String getweekTime4Class() {
		return this.weekClass(3);
	}

	/**
	 * 曜日の色（時間）5週目
	 *
	 * @return
	 */
	public String getweekTime5Class() {
		return this.weekClass(4);
	}

	/**
	 * 曜日の色（時間）6週目
	 *
	 * @return
	 */
	public String getweekTime6Class() {
		return this.weekClass(5);
	}

	/**
	 * 曜日の色（時間）7週目
	 *
	 * @return
	 */
	public String getweekTime7Class() {
		return this.weekClass(6);
	}

	/**
	 * 休業日
	 * @return
	 */
	private boolean isresvTimeItemsHoliday(List<ReservationTimeDto> resvTimeItems) {

		if (resvTimeItems == null) {
			return false;
		}
		//休業日
		//if (resvTimeItems.size() == 1 && resvTimeItems.get(0).getRowCount() != 0 && resvTimeItems.get(0).isHoliday()) {
		if (resvTimeItems.size() == 1 && resvTimeItems.get(0).getRowCount() != 0 && ReservStatus.NG_HOLIDAY == resvTimeItems.get(0).getReservStatus()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 予約不可能日(30日より前)
	 * @return
	 */
	private boolean isresvTimeItemsOverDay(List<ReservationTimeDto> resvTimeItems) {

		if (resvTimeItems == null) {
			return false;
		}
		//休業日
		if (resvTimeItems.size() == 1 && resvTimeItems.get(0).getRowCount() != 0 &&
				(resvTimeItems.get(0).isOverDay() || ReservStatus.NG_HOLIDAY_STAFF == resvTimeItems.get(0).getReservStatus())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 休業日 1週目
	 * @return
	 */
	public boolean isresvTime01ItemsHoliday() {
		return this.isresvTimeItemsHoliday(this.resvTime01Items);
	}

	/**
	 * 休業日 2週目
	 * @return
	 */
	public boolean isresvTime02ItemsHoliday() {
		return this.isresvTimeItemsHoliday(this.resvTime02Items);
	}

	/**
	 * 休業日 3週目
	 * @return
	 */
	public boolean isresvTime03ItemsHoliday() {
		return this.isresvTimeItemsHoliday(this.resvTime03Items);
	}

	/**
	 * 休業日 4週目
	 * @return
	 */
	public boolean isresvTime04ItemsHoliday() {
		return this.isresvTimeItemsHoliday(this.resvTime04Items);
	}

	/**
	 * 休業日 5週目
	 * @return
	 */
	public boolean isresvTime05ItemsHoliday() {
		return this.isresvTimeItemsHoliday(this.resvTime05Items);
	}

	/**
	 * 休業日 6週目
	 * @return
	 */
	public boolean isresvTime06ItemsHoliday() {
		return this.isresvTimeItemsHoliday(this.resvTime06Items);
	}

	/**
	 * 休業日 7週目
	 * @return
	 */
	public boolean isresvTime07ItemsHoliday() {
		return this.isresvTimeItemsHoliday(this.resvTime07Items);
	}

	/**
	 * 予約不可能日 1週目
	 * @return
	 */
	public boolean isresvTime01ItemsOverDay() {
		return this.isresvTimeItemsOverDay(this.resvTime01Items);
	}

	/**
	 * 予約不可能日 2週目
	 * @return
	 */
	public boolean isresvTime02ItemsOverDay() {
		return this.isresvTimeItemsOverDay(this.resvTime02Items);
	}

	/**
	 * 予約不可能日 3週目
	 * @return
	 */
	public boolean isresvTime03ItemsOverDay() {
		return this.isresvTimeItemsOverDay(this.resvTime03Items);
	}

	/**
	 * 予約不可能日 4週目
	 * @return
	 */
	public boolean isresvTime04ItemsOverDay() {
		return this.isresvTimeItemsOverDay(this.resvTime04Items);
	}

	/**
	 * 予約不可能日 5週目
	 * @return
	 */
	public boolean isresvTime05ItemsOverDay() {
		return this.isresvTimeItemsOverDay(this.resvTime05Items);
	}

	/**
	 * 予約不可能日 6週目
	 * @return
	 */
	public boolean isresvTime06ItemsOverDay() {
		return this.isresvTimeItemsOverDay(this.resvTime06Items);
	}

	/**
	 * 予約不可能日 7週目
	 * @return
	 */
	public boolean isresvTime07ItemsOverDay() {
		return this.isresvTimeItemsOverDay(this.resvTime07Items);
	}


	/**
	 * 時間 1週目
	 * @return
	 */
	public String getresvTime01ItemsTimeStr() {
		if (this.timeTitleItems.get(this.resvTime01Index) == null) return "";
		return this.timeTitleItems.get(this.resvTime01Index).timeStr;
	}

	/**
	 * 時間 2週目
	 * @return
	 */
	public String getresvTime02ItemsTimeStr() {
		if (this.timeTitleItems.get(this.resvTime02Index) == null) return "";
		return this.timeTitleItems.get(this.resvTime02Index).timeStr;
	}

	/**
	 * 時間 3週目
	 * @return
	 */
	public String getresvTime03ItemsTimeStr() {
		if (this.timeTitleItems.get(this.resvTime03Index) == null) return "";
		return this.timeTitleItems.get(this.resvTime03Index).timeStr;
	}

	/**
	 * 時間 4週目
	 * @return
	 */
	public String getresvTime04ItemsTimeStr() {
		if (this.timeTitleItems.get(this.resvTime04Index) == null) return "";
		return this.timeTitleItems.get(this.resvTime04Index).timeStr;
	}

	/**
	 * 時間 5週目
	 * @return
	 */
	public String getresvTime05ItemsTimeStr() {
		if (this.timeTitleItems.get(this.resvTime05Index) == null) return "";
		return this.timeTitleItems.get(this.resvTime05Index).timeStr;
	}

	/**
	 * 時間 6週目
	 * @return
	 */
	public String getresvTime06ItemsTimeStr() {
		if (this.timeTitleItems.get(this.resvTime06Index) == null) return "";
		return this.timeTitleItems.get(this.resvTime06Index).timeStr;
	}

	/**
	 * 時間 7週目
	 * @return
	 */
	public String getresvTime07ItemsTimeStr() {
		if (this.timeTitleItems.get(this.resvTime07Index) == null) return "";
		return this.timeTitleItems.get(this.resvTime07Index).timeStr;
	}

	/**
	 * 共通予約登録確認画面遷移処理
	 * @return Class
	 */
	public Class<? extends HmmlPage> comHmml01003(ReservationTimeDto resrvTimeTbl) {

		// 予約日
		this.reservationDate = resrvTimeTbl.getDate();

		// 予約開始時間 reservationStartTime
		this.reservationStartTime = resrvTimeTbl.getStartTime();
		// 予約終了時間 reservationEndTime
		Calendar calEdTime = GrDate.cnvTimestampTime2Calendar(this.reservationStartTime, GrDate.timestampToTime(this.reservationStartTime));

		calEdTime.add(Calendar.HOUR_OF_DAY, this.serviceTotalTime.get(Calendar.HOUR_OF_DAY));
		calEdTime.add(Calendar.MINUTE, this.serviceTotalTime.get(Calendar.MINUTE));
		calEdTime.add(Calendar.SECOND, this.serviceTotalTime.get(Calendar.SECOND));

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

		return Hmml01011Page.class;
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
	 * 予約タイムテーブル01の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getDoHmml01003c01LinkOnclick(){
		return "linkSubmit('hmml01010Form:resvTime01Items:" + this.resvTime01Index + ":doHmml01003c01');";
	}

	/**
	 * 予約タイムテーブル02の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getDoHmml01003c02LinkOnclick(){
		return "linkSubmit('hmml01010Form:resvTime02Items:" + this.resvTime02Index + ":doHmml01003c02');";
	}

	/**
	 * 予約タイムテーブル03の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getDoHmml01003c03LinkOnclick(){
		return "linkSubmit('hmml01010Form:resvTime03Items:" + this.resvTime03Index + ":doHmml01003c03');";
	}

	/**
	 * 予約タイムテーブル04の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getDoHmml01003c04LinkOnclick(){
		return "linkSubmit('hmml01010Form:resvTime04Items:" + this.resvTime04Index + ":doHmml01003c04');";
	}
	/**
	 * 予約タイムテーブル05の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getDoHmml01003c05LinkOnclick(){
		return "linkSubmit('hmml01010Form:resvTime05Items:" + this.resvTime05Index + ":doHmml01003c05');";
	}

	/**
	 * 予約タイムテーブル06の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getDoHmml01003c06LinkOnclick(){
		return "linkSubmit('hmml01010Form:resvTime06Items:" + this.resvTime06Index + ":doHmml01003c06');";
	}

	/**
	 * 予約タイムテーブル07の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getDoHmml01003c07LinkOnclick(){
		return "linkSubmit('hmml01010Form:resvTime07Items:" + this.resvTime07Index + ":doHmml01003c07');";
	}
}