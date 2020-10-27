/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ChangeDateTimeDto;

/**
 * 営業時間 ページ
 */
public class Hmma09021Page extends Hmma090Page  {
	
	/**
	 * Logger
	 */
	@SuppressWarnings("unused")
	private static Logger logger = Logger.getLogger(Hmma09021Page.class);

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*
	 * 月曜日
	 */
	/**
	 * 月曜日営業開始時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp mondayOpen;
	/**
	 * 月曜日営業終了時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp mondayClose;
	/**
	 * 月曜日午前午後切替時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp mondayAmPmSwitchingTime;
	/**
	 * 月曜日営業日切替時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp mondaySwitchingTime;
	/**
	 * 月曜日予約可能開始時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp mondayRsPossibleSta;
	/**
	 * 月曜日予約可能終了時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp mondayRsPossibleEnd;
	/**
	 * 月曜日稼動率
	 */
	@PageScope
	@NumberConverter(pattern="0.0",target="doUpdateToTime")
	@Required(target="doUpdateToTime")
	public Float mondayOperatingRate;
	/**
	 * 月曜日定休日ラジオボタン
	 */
	@PageScope
	@Required
	public String mondayTeikyuRadio;
	/**
	 * 月曜日定休日 特定曜日第1
	 */
	@PageScope
	public boolean mondayTeikyu1;
	/**
	 * 月曜日定休日 特定曜日第2
	 */
	@PageScope
	public boolean mondayTeikyu2;
	/**
	 * 月曜日定休日 特定曜日第3
	 */
	@PageScope
	public boolean mondayTeikyu3;
	/**
	 * 月曜日定休日 特定曜日第4
	 */
	@PageScope
	public boolean mondayTeikyu4;
	/**
	 * 月曜日定休日 特定曜日第5
	 */
	@PageScope
	public boolean mondayTeikyu5;

	/*
	 * 火曜日
	 */
	/**
	 * 火曜日営業開始時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp tuesdayOpen;
	/**
	 * 火曜日営業終了時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp tuesdayClose;
	/**
	 * 火曜日午前午後切替時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp tuesdayAmPmSwitchingTime;
	/**
	 * 火曜日営業日切替時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp tuesdaySwitchingTime;
	/**
	 * 火曜日予約可能開始時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp tuesdayRsPossibleSta;
	/**
	 * 火曜日予約可能終了時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp tuesdayRsPossibleEnd;
	/**
	 * 火曜日稼動率
	 */
	@PageScope
	@NumberConverter(pattern="0.0",target="doUpdateToTime")
	public Float tuesdayOperatingRate;
	/**
	 * 火曜日定休日ラジオボタン
	 */
	@PageScope
	@Required
	public String tuesdayTeikyuRadio;
	/**
	 * 火曜日定休日 特定曜日第1
	 */
	@PageScope
	public boolean tuesdayTeikyu1;
	/**
	 * 火曜日定休日 特定曜日第2
	 */
	@PageScope
	public boolean tuesdayTeikyu2;
	/**
	 * 火曜日定休日 特定曜日第3
	 */
	@PageScope
	public boolean tuesdayTeikyu3;
	/**
	 * 火曜日定休日 特定曜日第4
	 */
	@PageScope
	public boolean tuesdayTeikyu4;
	/**
	 * 火曜日定休日 特定曜日第5
	 */
	@PageScope
	public boolean tuesdayTeikyu5;

	/*
	 * 水曜日
	 */
	/**
	 * 水曜日営業開始時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp wednesdayOpen;
	/**
	 * 水曜日営業終了時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp wednesdayClose;
	/**
	 * 火曜日午前午後切替時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp wednesdayAmPmSwitchingTime;
	/**
	 * 水曜日営業日切替時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp wednesdaySwitchingTime;
	/**
	 * 水曜日予約可能開始時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp wednesdayRsPossibleSta;
	/**
	 * 水曜日予約可能終了時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp wednesdayRsPossibleEnd;
	/**
	 * 水曜日稼動率
	 */
	@PageScope
	@NumberConverter(pattern="0.0",target="doUpdateToTime")
	public Float wednesdayOperatingRate;
	/**
	 * 水曜日定休日ラジオボタン
	 */
	@PageScope
	@Required
	public String wednesdayTeikyuRadio;
	/**
	 * 水曜日定休日 特定曜日第1
	 */
	@PageScope
	public boolean wednesdayTeikyu1;
	/**
	 * 水曜日定休日 特定曜日第2
	 */
	@PageScope
	public boolean wednesdayTeikyu2;
	/**
	 * 水曜日定休日 特定曜日第3
	 */
	@PageScope
	public boolean wednesdayTeikyu3;
	/**
	 * 水曜日定休日 特定曜日第4
	 */
	@PageScope
	public boolean wednesdayTeikyu4;
	/**
	 * 水曜日定休日 特定曜日第5
	 */
	@PageScope
	public boolean wednesdayTeikyu5;

	/*
	 * 木曜日
	 */
	/**
	 * 木曜日営業開始時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp thursdayOpen;
	/**
	 * 木曜日営業終了時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp thursdayClose;
	/**
	 * 木曜日午前午後切替時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp thursdayAmPmSwitchingTime;
	/**
	 * 木曜日営業日切替時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp thursdaySwitchingTime;
	/**
	 * 木曜日予約可能開始時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp thursdayRsPossibleSta;
	/**
	 * 木曜日予約可能終了時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp thursdayRsPossibleEnd;
	/**
	 * 木曜日稼動率
	 */
	@PageScope
	@NumberConverter(pattern="0.0",target="doUpdateToTime")
	public Float thursdayOperatingRate;
	/**
	 * 木曜日定休日ラジオボタン
	 */
	@PageScope
	@Required
	public String thursdayTeikyuRadio;
	/**
	 * 木曜日定休日 特定曜日第1
	 */
	@PageScope
	public boolean thursdayTeikyu1;
	/**
	 * 木曜日定休日 特定曜日第2
	 */
	@PageScope
	public boolean thursdayTeikyu2;
	/**
	 * 木曜日定休日 特定曜日第3
	 */
	@PageScope
	public boolean thursdayTeikyu3;
	/**
	 * 木曜日定休日 特定曜日第4
	 */
	@PageScope
	public boolean thursdayTeikyu4;
	/**
	 * 木曜日定休日 特定曜日第5
	 */
	@PageScope
	public boolean thursdayTeikyu5;

	/*
	 * 金曜日
	 */
	/**
	 * 金曜日営業開始時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp fridayOpen;
	/**
	 * 金曜日営業終了時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp fridayClose;
	/**
	 * 金曜日午前午後切替時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp fridayAmPmSwitchingTime;
	/**
	 * 金曜日営業日切替時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp fridaySwitchingTime;
	/**
	 * 金曜日予約可能開始時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp fridayRsPossibleSta;
	/**
	 * 金曜日予約可能終了時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp fridayRsPossibleEnd;
	/**
	 * 金曜日稼動率
	 */
	@PageScope
	@NumberConverter(pattern="0.0",target="doUpdateToTime")
	public Float fridayOperatingRate;
	/**
	 * 金曜日定休日ラジオボタン
	 */
	@PageScope
	@Required
	public String fridayTeikyuRadio;
	/**
	 * 金曜日定休日 特定曜日第1
	 */
	@PageScope
	public boolean fridayTeikyu1;
	/**
	 * 金曜日定休日 特定曜日第2
	 */
	@PageScope
	public boolean fridayTeikyu2;
	/**
	 * 金曜日定休日 特定曜日第3
	 */
	@PageScope
	public boolean fridayTeikyu3;
	/**
	 * 金曜日定休日 特定曜日第4
	 */
	@PageScope
	public boolean fridayTeikyu4;
	/**
	 * 金曜日定休日 特定曜日第5
	 */
	@PageScope
	public boolean fridayTeikyu5;

	/*
	 * 土曜日
	 */
	/**
	 * 土曜日営業開始時刻
	 */
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	@PageScope
	public Timestamp saturdayOpen;
	/**
	 * 土曜日営業終了時刻
	 */
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	@PageScope
	public Timestamp saturdayClose;
	/**
	 * 土曜日午前午後切替時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp saturdayAmPmSwitchingTime;
	/**
	 * 土曜日営業日切替時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp saturdaySwitchingTime;
	/**
	 * 土曜日予約可能開始時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp saturdayRsPossibleSta;
	/**
	 * 土曜日予約可能終了時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp saturdayRsPossibleEnd;
	/**
	 * 土曜日稼動率
	 */
	@PageScope
	@NumberConverter(pattern="0.0",target="doUpdateToTime")
	public Float saturdayOperatingRate;
	/**
	 * 土曜日定休日ラジオボタン
	 */
	@PageScope
	@Required
	public String saturdayTeikyuRadio;
	/**
	 * 土曜日定休日 特定曜日第1
	 */
	@PageScope
	public boolean saturdayTeikyu1;
	/**
	 * 土曜日定休日 特定曜日第2
	 */
	@PageScope
	public boolean saturdayTeikyu2;
	/**
	 * 土曜日定休日 特定曜日第3
	 */
	@PageScope
	public boolean saturdayTeikyu3;
	/**
	 * 土曜日定休日 特定曜日第4
	 */
	@PageScope
	public boolean saturdayTeikyu4;
	/**
	 * 土曜日定休日 特定曜日第5
	 */
	@PageScope
	public boolean saturdayTeikyu5;

	/*
	 * 日曜日
	 */
	/**
	 * 日曜日営業開始時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp sundayOpen;
	/**
	 * 日曜日営業終了時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp sundayClose;
	/**
	 * 日曜日午前午後切替時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp sundayAmPmSwitchingTime;
	/**
	 * 日曜日営業日切替時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp sundaySwitchingTime;
	/**
	 * 日曜日予約可能開始時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp sundayRsPossibleSta;
	/**
	 * 日曜日予約可能終了時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm",target="doUpdateToTime")
	public Timestamp sundayRsPossibleEnd;
	/**
	 * 日曜日稼動率
	 */
	@PageScope
	@NumberConverter(pattern="0.0",target="doUpdateToTime")
	public Float sundayOperatingRate;
	/**
	 * 日曜日定休日ラジオボタン
	 */
	@PageScope
	@Required
	public String sundayTeikyuRadio;
	/**
	 * 日曜日定休日 特定曜日第1
	 */
	@PageScope
	public boolean sundayTeikyu1;
	/**
	 * 日曜日定休日 特定曜日第2
	 */
	@PageScope
	public boolean sundayTeikyu2;
	/**
	 * 日曜日定休日 特定曜日第3
	 */
	@PageScope
	public boolean sundayTeikyu3;
	/**
	 * 日曜日定休日 特定曜日第4
	 */
	@PageScope
	public boolean sundayTeikyu4;
	/**
	 * 日曜日定休日 特定曜日第5
	 */
	@PageScope
	public boolean sundayTeikyu5;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer selectOffice;
	/**
	 * 店舗名
	 */
	@PageScope
	public String officeName;

	/*----------------------------------------------*/
	/* 更新用保持リスト								*/
	/*----------------------------------------------*/
	/**
	 * 営業時間リスト
	 */
	@PageScope
	public List<ChangeDateTimeDto> changeDateTimeList;

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09021";
	/**
	 * 画面ロジック
	 */
	public transient Hmma09021Logic hmma09021Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09021Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09021Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//定休日・通常営業時間の設定
		this.format();

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws ParseException{
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		//this.setAuthority();

		return null;

	}

	/**
	 * 初期化処理
	 * @author shimajiri;2010/12/09
	 */
	public void format(){

		//店舗名
		this.officeName = this.hmma09021Logic.officeDao.selectById(this.selectOffice).getOfName();

		//月曜
		this.mondaySwitchingTime = null;
		this.mondayOpen = null;
		this.mondayClose = null;
		this.mondayAmPmSwitchingTime = null;				//月曜日午前午後切替時刻
		this.mondayRsPossibleSta = null;
		this.mondayRsPossibleEnd = null;
		this.mondayOperatingRate = null;					//月曜日稼動率
		this.mondayTeikyuRadio = TEIKYU_RADIO_NONE;
		this.mondayTeikyu1 = false;
		this.mondayTeikyu2 = false;
		this.mondayTeikyu3 = false;
		this.mondayTeikyu4 = false;
		this.mondayTeikyu5 = false;

		//火曜
		this.tuesdaySwitchingTime = null;
		this.tuesdayOpen = null;
		this.tuesdayClose = null;
		this.tuesdayAmPmSwitchingTime = null;				//火曜日午前午後切替時刻
		this.tuesdayRsPossibleSta = null;
		this.tuesdayRsPossibleEnd = null;
		this.tuesdayOperatingRate = null;					//火曜日稼動率
		this.tuesdayTeikyuRadio = TEIKYU_RADIO_NONE;
		this.tuesdayTeikyu1 = false;
		this.tuesdayTeikyu2 = false;
		this.tuesdayTeikyu3 = false;
		this.tuesdayTeikyu4 = false;
		this.tuesdayTeikyu5 = false;

		//水曜
		this.wednesdaySwitchingTime = null;
		this.wednesdayOpen = null;
		this.wednesdayClose = null;
		this.wednesdayAmPmSwitchingTime = null;			//水曜日午前午後切替時刻
		this.wednesdayRsPossibleSta = null;
		this.wednesdayRsPossibleEnd = null;
		this.wednesdayOperatingRate = null;				//水曜日稼動率
		this.wednesdayTeikyuRadio = TEIKYU_RADIO_NONE;
		this.wednesdayTeikyu1 = false;
		this.wednesdayTeikyu2 = false;
		this.wednesdayTeikyu3 = false;
		this.wednesdayTeikyu4 = false;
		this.wednesdayTeikyu5 = false;

		//木曜
		this.thursdaySwitchingTime = null;
		this.thursdayOpen = null;
		this.thursdayClose = null;
		this.thursdayAmPmSwitchingTime = null;				//木曜日午前午後切替時刻
		this.thursdayRsPossibleSta = null;
		this.thursdayRsPossibleEnd = null;
		this.thursdayOperatingRate = null;					//木曜日稼動率
		this.thursdayTeikyuRadio = TEIKYU_RADIO_NONE;
		this.thursdayTeikyu1 = false;
		this.thursdayTeikyu2 = false;
		this.thursdayTeikyu3 = false;
		this.thursdayTeikyu4 = false;
		this.thursdayTeikyu5 = false;

		//金曜
		this.fridaySwitchingTime = null;
		this.fridayOpen = null;
		this.fridayClose = null;
		this.fridayAmPmSwitchingTime = null;				//金曜日午前午後切替時刻
		this.fridayRsPossibleSta = null;
		this.fridayRsPossibleEnd = null;
		this.fridayOperatingRate = null;					//金曜日稼動率
		this.fridayTeikyuRadio = TEIKYU_RADIO_NONE;
		this.fridayTeikyu1 = false;
		this.fridayTeikyu2 = false;
		this.fridayTeikyu3 = false;
		this.fridayTeikyu4 = false;
		this.fridayTeikyu5 = false;

		//土曜
		this.saturdaySwitchingTime = null;
		this.saturdayOpen = null;
		this.saturdayClose = null;
		this.saturdayAmPmSwitchingTime = null;				//土曜日午前午後切替時刻
		this.saturdayRsPossibleSta = null;
		this.saturdayRsPossibleEnd = null;
		this.saturdayOperatingRate = null;					//土曜日稼動率
		this.saturdayTeikyuRadio = TEIKYU_RADIO_NONE;
		this.saturdayTeikyu1 = false;
		this.saturdayTeikyu2 = false;
		this.saturdayTeikyu3 = false;
		this.saturdayTeikyu4 = false;
		this.saturdayTeikyu5 = false;

		//日曜
		this.sundaySwitchingTime = null;
		this.sundayOpen = null;
		this.sundayClose = null;
		this.sundayAmPmSwitchingTime = null;				//日曜日午前午後切替時刻
		this.sundayRsPossibleSta = null;
		this.sundayRsPossibleEnd = null;
		this.sundayOperatingRate = null;					//日曜日稼動率
		this.sundayTeikyuRadio = TEIKYU_RADIO_NONE;
		this.sundayTeikyu1 = false;
		this.sundayTeikyu2 = false;
		this.sundayTeikyu3 = false;
		this.sundayTeikyu4 = false;
		this.sundayTeikyu5 = false;

		this.changeDateTimeList =
			this.hmma09021Logic.selectCdtList(this.getHansokuUserDto().getCompanyCd(), this.selectOffice);
		for (ChangeDateTimeDto cdtDto : this.changeDateTimeList) {
			try {
				if (HmConst.WEEK_MONDAY.equals(cdtDto.getCdtWeekCd())) {
					//月曜日
					this.mondaySwitchingTime = this.timeToTimestamp(cdtDto.getCdtSwitchingTime());
					this.mondayOpen = this.timeToTimestamp(cdtDto.getCdtStartTime());
					this.mondayClose = this.timeToTimestamp(cdtDto.getCdtEndTime());
					this.mondayAmPmSwitchingTime = this.timeToTimestamp(cdtDto.getAmPmSwitchingTime());	//午前午後切替時刻
					this.mondayRsPossibleSta = this.timeToTimestamp(cdtDto.getCdtReservationPossibleStartTime());
					this.mondayRsPossibleEnd = this.timeToTimestamp(cdtDto.getCdtReservationPossibleEndTime());
					this.mondayOperatingRate = cdtDto.getOperatingRate();	//稼働率
					if(cdtDto.getTeikyuFlg()){
						this.mondayTeikyuRadio = TEIKYU_RADIO_WEEKLY;
						this.mondayTeikyu1 = false;
						this.mondayTeikyu2 = false;
						this.mondayTeikyu3 = false;
						this.mondayTeikyu4 = false;
						this.mondayTeikyu5 = false;
					}else{
						this.mondayTeikyu1 = cdtDto.isTeikyuFirstFlg();
						this.mondayTeikyu2 = cdtDto.isTeikyuSecondFlg();
						this.mondayTeikyu3 = cdtDto.isTeikyuThirdFlg();
						this.mondayTeikyu4 = cdtDto.isTeikyuFourthFlg();
						this.mondayTeikyu5 = cdtDto.isTeikyuFifthFlg();
						if(this.mondayTeikyu1 || this.mondayTeikyu2 || this.mondayTeikyu3 || this.mondayTeikyu4 || this.mondayTeikyu5){
							this.mondayTeikyuRadio = TEIKYU_RADIO_SPECIFICATION;
						}else{
							this.mondayTeikyuRadio = TEIKYU_RADIO_NONE;
						}
					}

				} else if (HmConst.WEEK_TUESDAY.equals(cdtDto.getCdtWeekCd())) {
					//火曜日
					this.tuesdaySwitchingTime = this.timeToTimestamp(cdtDto.getCdtSwitchingTime());
					this.tuesdayOpen = this.timeToTimestamp(cdtDto.getCdtStartTime());
					this.tuesdayClose = this.timeToTimestamp(cdtDto.getCdtEndTime());
					this.tuesdayAmPmSwitchingTime = this.timeToTimestamp(cdtDto.getAmPmSwitchingTime());	//午前午後切替時刻
					this.tuesdayRsPossibleSta = this.timeToTimestamp(cdtDto.getCdtReservationPossibleStartTime());
					this.tuesdayRsPossibleEnd = this.timeToTimestamp(cdtDto.getCdtReservationPossibleEndTime());
					this.tuesdayOperatingRate = cdtDto.getOperatingRate();	//稼働率
					if(cdtDto.getTeikyuFlg()){
						this.tuesdayTeikyuRadio = TEIKYU_RADIO_WEEKLY;
						this.tuesdayTeikyu1 = false;
						this.tuesdayTeikyu2 = false;
						this.tuesdayTeikyu3 = false;
						this.tuesdayTeikyu4 = false;
						this.tuesdayTeikyu5 = false;
					}else{
						this.tuesdayTeikyu1 = cdtDto.isTeikyuFirstFlg();
						this.tuesdayTeikyu2 = cdtDto.isTeikyuSecondFlg();
						this.tuesdayTeikyu3 = cdtDto.isTeikyuThirdFlg();
						this.tuesdayTeikyu4 = cdtDto.isTeikyuFourthFlg();
						this.tuesdayTeikyu5 = cdtDto.isTeikyuFifthFlg();
						if(this.tuesdayTeikyu1 || this.tuesdayTeikyu2 || this.tuesdayTeikyu3 || this.tuesdayTeikyu4 || this.tuesdayTeikyu5){
							this.tuesdayTeikyuRadio = TEIKYU_RADIO_SPECIFICATION;
						}else{
							this.tuesdayTeikyuRadio = TEIKYU_RADIO_NONE;
						}
					}

				} else if (HmConst.WEEK_WEDNESDAY.equals(cdtDto.getCdtWeekCd())) {
					//水曜日
					this.wednesdaySwitchingTime = this.timeToTimestamp(cdtDto.getCdtSwitchingTime());
					this.wednesdayOpen = this.timeToTimestamp(cdtDto.getCdtStartTime());
					this.wednesdayClose = this.timeToTimestamp(cdtDto.getCdtEndTime());
					this.wednesdayAmPmSwitchingTime = this.timeToTimestamp(cdtDto.getAmPmSwitchingTime());	//午前午後切替時刻
					this.wednesdayRsPossibleSta = this.timeToTimestamp(cdtDto.getCdtReservationPossibleStartTime());
					this.wednesdayRsPossibleEnd = this.timeToTimestamp(cdtDto.getCdtReservationPossibleEndTime());
					this.wednesdayOperatingRate = cdtDto.getOperatingRate();	//稼働率
					if(cdtDto.getTeikyuFlg()){
						this.wednesdayTeikyuRadio = TEIKYU_RADIO_WEEKLY;
						this.wednesdayTeikyu1 = false;
						this.wednesdayTeikyu2 = false;
						this.wednesdayTeikyu3 = false;
						this.wednesdayTeikyu4 = false;
						this.wednesdayTeikyu5 = false;
					}else{
						this.wednesdayTeikyu1 = cdtDto.isTeikyuFirstFlg();
						this.wednesdayTeikyu2 = cdtDto.isTeikyuSecondFlg();
						this.wednesdayTeikyu3 = cdtDto.isTeikyuThirdFlg();
						this.wednesdayTeikyu4 = cdtDto.isTeikyuFourthFlg();
						this.wednesdayTeikyu5 = cdtDto.isTeikyuFifthFlg();
						if(this.wednesdayTeikyu1 || this.wednesdayTeikyu2 || this.wednesdayTeikyu3 || this.wednesdayTeikyu4 || this.wednesdayTeikyu5){
							this.wednesdayTeikyuRadio = TEIKYU_RADIO_SPECIFICATION;
						}else{
							this.wednesdayTeikyuRadio = TEIKYU_RADIO_NONE;
						}
					}

				} else if (HmConst.WEEK_THURSDAY.equals(cdtDto.getCdtWeekCd())) {
					//木曜日
					this.thursdaySwitchingTime = this.timeToTimestamp(cdtDto.getCdtSwitchingTime());
					this.thursdayOpen = this.timeToTimestamp(cdtDto.getCdtStartTime());
					this.thursdayClose = this.timeToTimestamp(cdtDto.getCdtEndTime());
					this.thursdayAmPmSwitchingTime = this.timeToTimestamp(cdtDto.getAmPmSwitchingTime());	//午前午後切替時刻
					this.thursdayRsPossibleSta = this.timeToTimestamp(cdtDto.getCdtReservationPossibleStartTime());
					this.thursdayRsPossibleEnd = this.timeToTimestamp(cdtDto.getCdtReservationPossibleEndTime());
					this.thursdayOperatingRate = cdtDto.getOperatingRate();	//稼働率
					if(cdtDto.getTeikyuFlg()){
						this.thursdayTeikyuRadio = TEIKYU_RADIO_WEEKLY;
						this.thursdayTeikyu1 = false;
						this.thursdayTeikyu2 = false;
						this.thursdayTeikyu3 = false;
						this.thursdayTeikyu4 = false;
						this.thursdayTeikyu5 = false;
					}else{
						this.thursdayTeikyu1 = cdtDto.isTeikyuFirstFlg();
						this.thursdayTeikyu2 = cdtDto.isTeikyuSecondFlg();
						this.thursdayTeikyu3 = cdtDto.isTeikyuThirdFlg();
						this.thursdayTeikyu4 = cdtDto.isTeikyuFourthFlg();
						this.thursdayTeikyu5 = cdtDto.isTeikyuFifthFlg();
						if(this.thursdayTeikyu1 || this.thursdayTeikyu2 || this.thursdayTeikyu3 || this.thursdayTeikyu4 || this.thursdayTeikyu5){
							this.thursdayTeikyuRadio = TEIKYU_RADIO_SPECIFICATION;
						}else{
							this.thursdayTeikyuRadio = TEIKYU_RADIO_NONE;
						}
					}

				} else if (HmConst.WEEK_FRIDAY.equals(cdtDto.getCdtWeekCd())) {
					//金曜日
					this.fridaySwitchingTime = this.timeToTimestamp(cdtDto.getCdtSwitchingTime());
					this.fridayOpen = this.timeToTimestamp(cdtDto.getCdtStartTime());
					this.fridayClose = this.timeToTimestamp(cdtDto.getCdtEndTime());
					this.fridayAmPmSwitchingTime = this.timeToTimestamp(cdtDto.getAmPmSwitchingTime());	//午前午後切替時刻
					this.fridayRsPossibleSta = this.timeToTimestamp(cdtDto.getCdtReservationPossibleStartTime());
					this.fridayRsPossibleEnd = this.timeToTimestamp(cdtDto.getCdtReservationPossibleEndTime());
					this.fridayOperatingRate = cdtDto.getOperatingRate();	//稼働率
					if(cdtDto.getTeikyuFlg()){
						this.fridayTeikyuRadio = TEIKYU_RADIO_WEEKLY;
						this.fridayTeikyu1 = false;
						this.fridayTeikyu2 = false;
						this.fridayTeikyu3 = false;
						this.fridayTeikyu4 = false;
						this.fridayTeikyu5 = false;
					}else{
						this.fridayTeikyu1 = cdtDto.isTeikyuFirstFlg();
						this.fridayTeikyu2 = cdtDto.isTeikyuSecondFlg();
						this.fridayTeikyu3 = cdtDto.isTeikyuThirdFlg();
						this.fridayTeikyu4 = cdtDto.isTeikyuFourthFlg();
						this.fridayTeikyu5 = cdtDto.isTeikyuFifthFlg();
						if(this.fridayTeikyu1 || this.fridayTeikyu2 || this.fridayTeikyu3 || this.fridayTeikyu4 || this.fridayTeikyu5){
							this.fridayTeikyuRadio = TEIKYU_RADIO_SPECIFICATION;
						}else{
							this.fridayTeikyuRadio = TEIKYU_RADIO_NONE;
						}
					}

				} else if (HmConst.WEEK_SATURDAY.equals(cdtDto.getCdtWeekCd())) {
					//土曜日
					this.saturdaySwitchingTime = this.timeToTimestamp(cdtDto.getCdtSwitchingTime());
					this.saturdayOpen = this.timeToTimestamp(cdtDto.getCdtStartTime());
					this.saturdayClose = this.timeToTimestamp(cdtDto.getCdtEndTime());
					this.saturdayAmPmSwitchingTime = this.timeToTimestamp(cdtDto.getAmPmSwitchingTime());	//午前午後切替時刻
					this.saturdayRsPossibleSta = this.timeToTimestamp(cdtDto.getCdtReservationPossibleStartTime());
					this.saturdayRsPossibleEnd = this.timeToTimestamp(cdtDto.getCdtReservationPossibleEndTime());
					this.saturdayOperatingRate = cdtDto.getOperatingRate();	//稼働率
					if(cdtDto.getTeikyuFlg()){
						this.saturdayTeikyuRadio = TEIKYU_RADIO_WEEKLY;
						this.saturdayTeikyu1 = false;
						this.saturdayTeikyu2 = false;
						this.saturdayTeikyu3 = false;
						this.saturdayTeikyu4 = false;
						this.saturdayTeikyu5 = false;
					}else{
						this.saturdayTeikyu1 = cdtDto.isTeikyuFirstFlg();
						this.saturdayTeikyu2 = cdtDto.isTeikyuSecondFlg();
						this.saturdayTeikyu3 = cdtDto.isTeikyuThirdFlg();
						this.saturdayTeikyu4 = cdtDto.isTeikyuFourthFlg();
						this.saturdayTeikyu5 = cdtDto.isTeikyuFifthFlg();
						if(this.saturdayTeikyu1 || this.saturdayTeikyu2 || this.saturdayTeikyu3 || this.saturdayTeikyu4 || this.saturdayTeikyu5){
							this.saturdayTeikyuRadio = TEIKYU_RADIO_SPECIFICATION;
						}else{
							this.saturdayTeikyuRadio = TEIKYU_RADIO_NONE;
						}
					}

				} else if (HmConst.WEEK_SUNDAY.equals(cdtDto.getCdtWeekCd())) {
					//日曜日
					this.sundaySwitchingTime = this.timeToTimestamp(cdtDto.getCdtSwitchingTime());
					this.sundayOpen = this.timeToTimestamp(cdtDto.getCdtStartTime());
					this.sundayClose = this.timeToTimestamp(cdtDto.getCdtEndTime());
					this.sundayAmPmSwitchingTime = this.timeToTimestamp(cdtDto.getAmPmSwitchingTime());	//午前午後切替時刻
					this.sundayRsPossibleSta = this.timeToTimestamp(cdtDto.getCdtReservationPossibleStartTime());
					this.sundayRsPossibleEnd = this.timeToTimestamp(cdtDto.getCdtReservationPossibleEndTime());
					this.sundayOperatingRate = cdtDto.getOperatingRate();	//稼働率
					if(cdtDto.getTeikyuFlg()){
						this.sundayTeikyuRadio = TEIKYU_RADIO_WEEKLY;
						this.sundayTeikyu1 = false;
						this.sundayTeikyu2 = false;
						this.sundayTeikyu3 = false;
						this.sundayTeikyu4 = false;
						this.sundayTeikyu5 = false;
					}else{
						this.sundayTeikyu1 = cdtDto.isTeikyuFirstFlg();
						this.sundayTeikyu2 = cdtDto.isTeikyuSecondFlg();
						this.sundayTeikyu3 = cdtDto.isTeikyuThirdFlg();
						this.sundayTeikyu4 = cdtDto.isTeikyuFourthFlg();
						this.sundayTeikyu5 = cdtDto.isTeikyuFifthFlg();
						if(this.sundayTeikyu1 || this.sundayTeikyu2 || this.sundayTeikyu3 || this.sundayTeikyu4 || this.sundayTeikyu5){
							this.sundayTeikyuRadio = TEIKYU_RADIO_SPECIFICATION;
						}else{
							this.sundayTeikyuRadio = TEIKYU_RADIO_NONE;
						}
					}

				}
			} catch (Exception e) {
				continue;
			}
		}
	}

	/**
	 * 営業時間を設定する
	 *
	 * @return
	 */
	public Class doUpdateToTime() {

		//更新メソッドへ
		if (!this.hmma09021Logic.updateToTime(this)) {
			return null;
		}

		//メッセージ設定
		FacesMessageUtil.addInfoMessage("Iapp1902");

		return null;
	}

	/**
	 * TimeをTimestampに変換する。
	 *
	 * @param time
	 * @return 日時文字列
	 */
	public Timestamp timeToTimestamp(Time time) {

		if (time == null) {
			return null;
		}
		return new Timestamp(time.getTime());

	}

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

}
