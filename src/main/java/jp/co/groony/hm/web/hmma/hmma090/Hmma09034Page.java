/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.text.ParseException;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;

/**
 *
 * 座席・営業時間・休日メンテナンス
 * @author shimajiri
 *
 */
public class Hmma09034Page extends Hmma090Page  {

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
	 * 水曜日午前午後切替時刻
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
	 * 店舗名
	 */
	@PageScope
	public String officeName;

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09034";
	/**
	 * 画面ロジック
	 */
	public transient Hmma09034Logic hmma09034Logic;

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

		//店舗名
		this.officeName = this.hmma09034Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09034Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//定休日・通常営業時間の設定
		this.format();

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws ParseException{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		//this.setAuthority();

		return null;

	}
	/**
	 * 初期化処理
	 *
	 */
	public void format(){

		//営業開始時間
		this.mondayOpen = null;
		this.tuesdayOpen = null;
		this.wednesdayOpen = null;
		this.thursdayOpen = null;
		this.fridayOpen=null;
		this.saturdayOpen = null;
		this.sundayOpen = null;

		//営業終了時間
		this.mondayClose = null;
		this.tuesdayClose = null;
		this.wednesdayClose = null;
		this.thursdayClose = null;
		this.fridayClose = null;
		this.saturdayClose = null;
		this.sundayClose = null;

		//午前午後切替時刻
		this.mondayAmPmSwitchingTime = null;
		this.tuesdayAmPmSwitchingTime = null;
		this.wednesdayAmPmSwitchingTime = null;
		this.thursdayAmPmSwitchingTime = null;
		this.fridayAmPmSwitchingTime = null;
		this.saturdayAmPmSwitchingTime = null;
		this.sundayAmPmSwitchingTime = null;

		//営業日切替時刻
		this.mondaySwitchingTime = null;
		this.tuesdaySwitchingTime = null;
		this.wednesdaySwitchingTime = null;
		this.thursdaySwitchingTime = null;
		this.fridaySwitchingTime = null;
		this.saturdaySwitchingTime = null;
		this.sundaySwitchingTime = null;

		//予約可能開始時刻
		this.mondayRsPossibleSta = null;
		this.tuesdayRsPossibleSta = null;
		this.wednesdayRsPossibleSta = null;
		this.thursdayRsPossibleSta = null;
		this.fridayRsPossibleSta = null;
		this.saturdayRsPossibleSta = null;
		this.sundayRsPossibleSta = null;

		//予約可能終了時刻
		this.mondayRsPossibleEnd = null;
		this.tuesdayRsPossibleEnd = null;
		this.wednesdayRsPossibleEnd = null;
		this.thursdayRsPossibleEnd = null;
		this.fridayRsPossibleEnd = null;
		this.saturdayRsPossibleEnd = null;
		this.sundayRsPossibleEnd = null;

		//稼動率
		this.mondayOperatingRate = null;					//月曜日稼動率
		this.tuesdayOperatingRate = null;					//火曜日稼動率
		this.wednesdayOperatingRate = null;				//水曜日稼動率
		this.thursdayOperatingRate = null;					//木曜日稼動率
		this.fridayOperatingRate = null;					//金曜日稼動率
		this.saturdayOperatingRate = null;					//土曜日稼動率
		this.sundayOperatingRate = null;					//日曜日稼動率

		//定休日ラジオボタン
		this.mondayTeikyuRadio = TEIKYU_RADIO_NONE;
		this.tuesdayTeikyuRadio = TEIKYU_RADIO_NONE;
		this.wednesdayTeikyuRadio = TEIKYU_RADIO_NONE;
		this.thursdayTeikyuRadio = TEIKYU_RADIO_NONE;
		this.fridayTeikyuRadio = TEIKYU_RADIO_NONE;
		this.saturdayTeikyuRadio = TEIKYU_RADIO_NONE;
		this.sundayTeikyuRadio = TEIKYU_RADIO_NONE;

		//定休日 特定曜日第1
		this.mondayTeikyu1 = false;
		this.tuesdayTeikyu1 = false;
		this.wednesdayTeikyu1 = false;
		this.thursdayTeikyu1 = false;
		this.fridayTeikyu1 = false;
		this.saturdayTeikyu1 = false;
		this.sundayTeikyu1 = false;

		//定休日 特定曜日第2
		this.mondayTeikyu2 = false;
		this.tuesdayTeikyu2 = false;
		this.wednesdayTeikyu2 = false;
		this.thursdayTeikyu2 = false;
		this.fridayTeikyu2 = false;
		this.saturdayTeikyu2 = false;
		this.sundayTeikyu2 = false;

		//定休日 特定曜日第3
		this.mondayTeikyu3 = false;
		this.tuesdayTeikyu3 = false;
		this.wednesdayTeikyu3 = false;
		this.thursdayTeikyu3 = false;
		this.fridayTeikyu3 = false;
		this.saturdayTeikyu3 = false;
		this.sundayTeikyu3 = false;

		//定休日 特定曜日第4
		this.mondayTeikyu4 = false;
		this.tuesdayTeikyu4 = false;
		this.wednesdayTeikyu4 = false;
		this.thursdayTeikyu4 = false;
		this.fridayTeikyu4 = false;
		this.saturdayTeikyu4 = false;
		this.sundayTeikyu4 = false;

		//定休日 特定曜日第5
		this.mondayTeikyu5 = false;
		this.tuesdayTeikyu5 = false;
		this.wednesdayTeikyu5 = false;
		this.thursdayTeikyu5 = false;
		this.fridayTeikyu5 = false;
		this.saturdayTeikyu5 = false;
		this.sundayTeikyu5 = false;
	}

	/**
	 * 営業時間を更新
	 *
	 * @return
	 */
	public Class doUpdateToTime() throws ParseException{

		//更新メソッドへ
		if(!this.hmma09034Logic.updateToTime(this)) {
			return null;
		}

		//メッセージ設定
		FacesMessageUtil.addInfoMessage("Iapp1902");

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ									*/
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
