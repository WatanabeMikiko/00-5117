/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.MessageFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.HaUserHelpDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationGoodsProcessChargeDto;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesExpHistoryDto;
import jp.co.groony.hm.dto.SalesGroupDto;
import jp.co.groony.hm.logic.HaUserHolidayLogic;
import jp.co.groony.hm.web.hmma.hmma028.ReservationTimeDto.ReservStatus;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 *
 * 予約管理-予約確認・編集ダイアログ 親クラス
 * @author mcea-yamada
 *
 */
public abstract class AbsHmma028RegistReservationPage extends Hmma028Page {

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 * 時間帯ごとのスタイル名 00:01 ～ 06:00 スタイル名
	 */
	private static final String HOURSTYLECLASS_1 = "style_1";
	/**
	 * 時間帯ごとのスタイル名 06:01 ～ 12:00 スタイル名
	 */
	private static final String HOURSTYLECLASS_2 = "style_2";
	/**
	 * 時間帯ごとのスタイル名 12:01 ～ 18:00 スタイル名
	 */
	private static final String HOURSTYLECLASS_3 = "style_3";
	/**
	 * 時間帯ごとのスタイル名 18:01 ～ 24:00 スタイル名
	 */
	private static final String HOURSTYLECLASS_4 = "style_4";


	/**
	 * 顧客 性別 Icon スタイル名 男性
	 */
	private static final String ICO_SEX_US_MAN = "icoManUS";
	/**
	 * 顧客 性別 Icon スタイル名 女性
	 */
	private static final String ICO_SEX_US_WOMAN = "icoWomanUS";
	/**
	 * 顧客 性別 Icon スタイル名 その他
	 */
	private static final String ICO_SEX_US_OTHER = "icoOthersexUS";

	/**
	 * スタッフ 性別 Icon スタイル名 男性
	 */
	private static final String ICO_SEX_EP_MAN = "icoManEP";
	/**
	 * スタッフ 性別 Icon スタイル名 女性
	 */
	private static final String ICO_SEX_EP_WOMAN = "icoWomanEP";
	/**
	 * スタッフ 性別 Icon スタイル名 その他
	 */
	private static final String ICO_SEX_EP_OTHER = "icoOthersexEP";

	/**
	 * 予約登録確認ヘルプ時間外メッセージ
	 */
	private static final String reserveHelpOverTimeConfirmMsg = "ヘルプ時間外の施術担当者が含まれていますが、よろしいですか？";

	/**
	 * 予約登録確認ヘルプ中メッセージ
	 */
	private static final String reserveHelpConfirmMsg = "他店舗にヘルプ中の施術担当が含まれていますが、よろしいですか？";

	/**
	 * 予約登録確認メッセージ
	 */
	private static final String reserveConfirmMsg = "予約不可時間に該当しますが、よろしいですか？";

	/**
	 * 予約登録確認メッセージ
	 */
	private static final String medicalIntervalConfirmMsg = "次回の施術可能日が{0}以降となる施術が選択されました。予約を登録しますか？";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	//予約
	/**
	 * 予約年月日
	 * 担当選択でも使用するのでSubapplicationScope
	 */
	@SubapplicationScope
	@Required(target="doUpdate,doInsert,doSelectTantou,doHmma02814,doSelectGoodsTantou,doSpecificEquipmentUseTime")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doUpdate,doInsert,doSelectTantou,doHmma02814,doSelectGoodsTantou,doSpecificEquipmentUseTime")
	public Timestamp reservationDate;

	/**
	 * 開始時間
	 * 担当選択でも使用するのでSubapplicationScope
	 */
	@SubapplicationScope
	@Required(target="doUpdate,doInsert,doSelectTantou,doHmma02814,doSelectGoodsTantou,doSpecificEquipmentUseTime")
//	@TimestampConverter(pattern="HH:mm",target="doUpdate,doInsert,doSelectTantou,doHmma02814,doSelectGoodsTantou,doSpecificEquipmentUseTime")
	@TimestampConverter(pattern="HH:mm",target="doUpdate,doInsert,doSelectTantou,doHmma02814,doSelectGoodsTantou,doSpecificEquipmentUseTime,doHmma02840,doInsertMulti")
	public Timestamp reservationStartTime;

	/**
	 * 終了時間
	 * 担当選択でも使用するのでSubapplicationScope
	 */
	@SubapplicationScope
	@Required(target="doUpdate,doInsert,doSelectTantou,doHmma02814,doSelectGoodsTantou,doSpecificEquipmentUseTime")
//	@TimestampConverter(pattern="HH:mm",target="doUpdate,doInsert,doSelectTantou,doHmma02814,doSelectGoodsTantou,doSpecificEquipmentUseTime")
	@TimestampConverter(pattern="HH:mm",target="doUpdate,doInsert,doSelectTantou,doHmma02814,doSelectGoodsTantou,doSpecificEquipmentUseTime,doHmma02840,doInsertMulti")
	public Timestamp reservationEndTime;

	//担当者
	/**
	 * 担当者リスト
	 */
	@SubapplicationScope
	public List<HansokuUserExpReservationDto> tantouIdItems;

	/**
	 * 担当者ID
	 */
	@PageScope
	public String tantouId;

	/**
	 * 担当者名（メイン担当）
	 */
	@PageScope
	public String tantouName;

	/**
	 * 担当者名（メイン担当）（表示用に文字数制限）
	 */
	@PageScope
	public String tantouNameDsp;

	/**
	 * 商品ID
	 */
	@SubapplicationScope
	public List<String> goodsIdItems;

	@SubapplicationScope
	public Integer goodsIdItemsCnt;

	/**
	 * 商品グループ
	 */
	@SubapplicationScope
	public List<String> groupIdItems;

	/**
	 * 商品名
	 */
	@SubapplicationScope
	public List<String> goodsNameItems;

	/**
	 * カルテ
	 */
	@PageScope
	@Length(maximum=3000)
	public String kyaKarte;

	/**
	 * 編集前のカルテ
	 */
	@PageScope
	public String originalKyaKarte;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	//会員情報
	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kaiinNo;

	/**
	 * 公開会員番号
	 */
	@SubapplicationScope
	public String publicKaiinNo;

	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;

	/** #3235 ryu_noguchi add start	 */
	/**
	 * マイレージ名
	 */
	@SubapplicationScope
	public String mileageName;
	/** #3235 ryu_noguchi add end	 */

	/**
	 * 性別（表示用）
	 */
	@SubapplicationScope
	public String kyaSexDisp;

	/**
	 * 電話番号
	 */
	@SubapplicationScope
	public String kyaTel;

	/**
	 * 性別
	 */
	@SubapplicationScope
	public String kyaSex;

	/**
	 * 担当スタッフ 性別
	 */
	@SubapplicationScope
	public String haUserSex;

	/**
	 * ダイアログメッセージ
	 */
	@PageScope
	public String alertMessage;

	/**
	 * 指名フラグ
	 */
	@SubapplicationScope
	public boolean nominateFlg;

	/**
	 * コースチケット名
	 */
	public String goodsName;
	/**
	 * コースチケット回数
	 */
	public Integer salesRoundNo;
	/**
	 * コースチケット施術名
	 */
	public String ctdName;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String sagGoodsGroupName;

	/**
	 * 商品グループ合計金額（商品グループ割引後）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer sagGoodsGroupTotalDiscounted;

	/**
	 * 前回担当
	 */
	@PageScope
	public String tantouNameLastTime;

	/**
	 * 前々回担当
	 */
	@PageScope
	public String tantouNameLastButOne;

	/**
	 * 過去の注文合計（前回の売上合計）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer salTotalLastTime;

	/**
	 * 前回の注文内容
	 */
	@PageScope
	public List<SalesGroupDto> salesGroupLastTimeItems;

	/**
	 * 前回の利用コースチケット
	 */
	@PageScope
	public List<SalesCourseTicketsDetailsDto> lastSalesCourseTicketsDetailsDtoItems;

	//施術履歴
	/**
	 * 売上（施術履歴）リスト
	 */
	@PageScope
	public List<SalesExpHistoryDto> salesItems;

	/**
	 * 売上（施術履歴）インデックス
	 */
	@PageScope
	public Integer salesIndex;

	/**
	 * 売上営業日の年
	 */
	@PageScope
	public Integer salOpenDateYear;

	/**
	 * 売上営業日の月
	 */
	@PageScope
	public Integer salOpenDateMonth;

	/**
	 * 売上営業日の日
	 */
	@PageScope
	public Integer salOpenDateDay;

	/**
	 * 担当スタイリスト（文字数カット）
	 */
	@PageScope
	public String cutSalHaUserName;

	/**
	 * 売上合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer salTotal;

	/**
	 * 売上明細
	 */
	@PageScope
	public List<SalesDetailsDto> salesDetailsItems;

	/**
	 * 売上明細インデックス
	 */
	@PageScope
	public Integer salesDetailsIndex;

	/**
	 * 施術履歴の利用コースチケット
	 */
	@PageScope
	public List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoItems;
	/**
	 * 施術履歴の利用コースチケットインデックス
	 */
	@PageScope
	public Integer salesCourseTicketsDetailsDtoIndex;

	/**
	 * 商品名
	 */
	@PageScope
	public String sadGoodsName;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 特定機材を使う商品が選択されていればtrue
	 */
	@SubapplicationScope
	public boolean specificEquipmentUseFlg;

	/**
	 * ダイアログメッセージ表示フラグ
	 */
	@PageScope
	public boolean alertMessageFlg;

	/**
	 * 予約可能開始時間
	 */
	@SubapplicationScope
	public Timestamp startTime;

	/**
	 * 予約可能終了時間
	 */
	@SubapplicationScope
	public Timestamp endTime;

	/**
	 * 予約開始時間リスト
	 */
	@SubapplicationScope
	public List<HashMap<String, String>> startHourItems;

	/**
	 * 予約開始時間
	 */
	@SubapplicationScope
	@Required
	public String startHour;

	/**
	 * 予約開始時間（分）リスト
	 */
	@SubapplicationScope
	public List<HashMap<String, String>> startMinutesItems;

	/**
	 * 予約開始時間（分）
	 */
	@SubapplicationScope
	@Required
	public String startMinutes;

	/**
	 * 予約終了時間リスト
	 */
	@SubapplicationScope
	public List<HashMap<String, String>> endHourItems;

	/**
	 * 予約終了時間
	 */
	@SubapplicationScope
	@Required
	public String endHour;

	/**
	 * 予約終了時間（分）リスト
	 */
	@SubapplicationScope
	public List<HashMap<String, String>> endMinutesItems;

	/**
	 * 予約終了時間（分）
	 */
	@SubapplicationScope
	@Required
	public String endMinutes;

	/**
	 * 予約開始時間 目盛り リスト
	 */
	@SubapplicationScope
	public List<String> startHourScaleItems;

	/**
	 * 予約開始時間 目盛り
	 */
	@SubapplicationScope
	public String startHourScale;

	/**
	 * 予約開始時間 目盛り Index
	 */
	@SubapplicationScope
	public Integer startHourScaleIndex;

	/**
	 * 予約開始時間（分）目盛り リスト
	 */
	@SubapplicationScope
	public List<String> startMinutesScaleItems;

	/**
	 * 予約開始時間（分）目盛り
	 */
	@SubapplicationScope
	public String startMinutesScale;

	/**
	 * 予約開始時間（分）目盛り Index
	 */
	@SubapplicationScope
	public Integer startMinutesScaleIndex;

	/**
	 * 予約終了時間 目盛り リスト
	 */
	@SubapplicationScope
	public List<String> endHourScaleItems;

	/**
	 * 予約終了時間 目盛り
	 */
	@SubapplicationScope
	public String endHourScale;

	/**
	 * 予約終了時間 目盛り Index
	 */
	@SubapplicationScope
	public Integer endHourScaleIndex;

	/**
	 * 予約開始時間（分）目盛り リスト
	 */
	@SubapplicationScope
	public List<String> endMinutesScaleItems;

	/**
	 * 予約開始時間（分）目盛り
	 */
	@SubapplicationScope
	public String endMinutesScale;

	/**
	 * 予約開始時間（分）目盛り Index
	 */
	@SubapplicationScope
	public Integer endMinutesScaleIndex;

	/**
	 * 予約開始時間
	 */
	@SubapplicationScope
	public String stHh;

	/**
	 * 予約終了時間
	 */
	@SubapplicationScope
	public String edHh;

	/**
	 * 予約開始時間（分）
	 */
	@SubapplicationScope
	public String stMm;

	/**
	 * 予約終了時間（分）
	 */
	@SubapplicationScope
	public String edMm;

	/**
	 * 予約開始時間 目盛り 幅
	 */
	@SubapplicationScope
	public List<Integer> startEndHourScaleWidth;

	/**
	 * 予約更新の初期処理で
	 * 商品の有無により商品担当設定ボタンの表示を切り替える
	 */
	@PageScope
	public boolean updateGoodsTantouLinkFlg;
	public boolean updateGoodsTantouBtnFlg;

	/**
	 * 確認ダイアログヘルプ中メッセージ確認済みフラグ
	 */
	@PageScope
	public boolean confirmedHelpMessageFlg;

	/**
	 * 確認ダイアログヘルプ時間外メッセージ確認済みフラグ
	 */
	@PageScope
	public boolean confirmedHelpOutTimeMessageFlg;

	/**
	 * チェックメッセージ表示フラグ
	 */
	@PageScope
	public Boolean displayConfirmFlg;

	/**
	 * 予約登録確認メッセージ
	 */
	@PageScope
	public String reserveMessage;

	/**
	 * 予約ヘルプ中状況確認メッセージ
	 */
	@PageScope
	public String reserveHelpConfirmMessage;

	/**
	 * 予約ヘルプ時間外状況確認メッセージ
	 */
	@PageScope
	public String reserveHelpOutTimeConfirmMessage;

	/**
	 * 予約不可時間確認済フラグ
	 */
	@PageScope
	public Boolean impossibleReserveConfirmedFlg;

	/**
	 * 営業時間外メッセージ
	 */
	@PageScope
	public String offHourConfirmMessage;

	/**
	 * 営業時間外確認済フラグ
	 * アラートで「よろしいですか？」をOKした場合はtrue
	 */
	@PageScope
	public Boolean offHourConfirmedFlg;

	/**
	 * 満席確認メッセージ
	 */
	@PageScope
	public String ngOverSeatConfirmMessage;

	/**
	 * 満席確認済フラグ
	 * アラートで「よろしいですか？」をOKした場合はtrue
	 */
	@PageScope
	public Boolean ngOverSeatConfirmedFlg;

	/**
	 * 指名無し予約で空きスタッフ無し 確認メッセージ
	 */
	@PageScope
	public String noFreeStaffConfirmMessage;

	/**
	 * 指名無し予約で空きスタッフ無し 確認済フラグ
	 * アラートで「よろしいですか？」をOKした場合はtrue
	 */
	@PageScope
	public Boolean noFreeStaffConfirmedFlg;

	/**
	 * 全スタッフ予約対応数超過 確認メッセージ
	 */
	@PageScope
	public String ngOverLimitAllConfirmMessage;

	/**
	 * 全スタッフ予約対応数超過 確認済フラグ
	 * アラートで「よろしいですか？」をOKした場合はtrue
	 */
	@PageScope
	public Boolean ngOverLimitAllConfirmedFlg;

	/**
	 * 対応不可能商品確認メッセージ
	 */
	@PageScope
	public String ngServiceGoodsConfirmMessage;

	/**
	 * 対応不可能商品確認済フラグ
	 * アラートで「よろしいですか？」をOKした場合はtrue
	 */
	@PageScope
	public Boolean ngServiceGoodsConfirmedFlg;

	/**
	 * 最低施術間隔未経過メッセージ
	 */
	@PageScope
	public String medicalIntervalConfirmMessage;

	/**
	 * 最低施術間隔未経過確認済フラグ
	 * アラートで「よろしいですか？」をOKした場合はtrue
	 */
	@PageScope
	public Boolean medicalIntervalConfirmedFlg;

	/**
	 * 予約詳細リスト（商品工程担当者が入ってる）
	 */
	@SubapplicationScope
	public List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems;

	/**
	 * カルテ編集の権限フラグ
	 */
	@PageScope
	public boolean doKarteEditFlg;

	/**
	 * 予約表示中フラグ（予約表示中:true、カルテ表示中:false）
	 */
	@PageScope
	public boolean reservationDispFlg;

	/**
	 * 特定機材確認メッセージ
	 */
	@PageScope
	public String equipmentConfirmMessage;

	/**
	 * 特定機材確認済フラグ
	 * アラートで「よろしいですか？」をOKした場合はtrue
	 */
	@PageScope
	public Boolean equipmentConfirmedFlg;

	/** # 2825 ryu_noguchi add start	 */
	/**
	 * 予約履歴メール送信用フラグ
	 */
	@SubapplicationScope
	public boolean mailSendflg;
	/** # 2825 ryu_noguchi add end		 */

/*----------------------------------------------*/
/* Ajax											*/
/*----------------------------------------------*/
	/**
	 * カルテ
	 */
	@PageScope
	public String ajaxKarte;

	/**
	 * 顧客コード
	 */
	@PageScope
	public String ajaxKokyakuCd;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 選択したチケット詳細
	 */
	@SubapplicationScope
	public List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 休日チェックロジック
	 */
	public transient HaUserHolidayLogic haUserHolidayLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.windowCloseFlg = false;
		this.specificEquipmentUseFlg = false;

		initializeData();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
//		this.setInfoForLayout();

		//特定機材の有無
		this.specificEquipmentUseFlg = this.useSpecificEquipment();

		return null;
	}

	/**
	 * 初期データ設定
	 * @throws IOException
	 * @throws Exception
	 */
	protected abstract void initializeData() throws IOException, Exception;

	/**
	 * 営業開始前チェック
	 *
	 * @return
	 * @throws ParseException
	 */
	protected boolean isReservateDateErr() throws ParseException {
/*
		if(	(this.reservationStartTime.compareTo(this.startTime) < 0 ||
				this.reservationStartTime.compareTo(this.endTime) > 0 ||
				this.reservationEndTime.compareTo(this.startTime) < 0||
				this.reservationEndTime.compareTo(this.endTime) > 0 )
*/

    	//営業時間の取得
    	ChangeDateTimeDto changeDateTimeDto = getLogicClass().getChangeDateTime(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate);
    	//営業開始時間のチェック（営業終了時間のチェックは警告に変更）
		if(	(this.reservationStartTime.compareTo(changeDateTimeDto.getpStartDate()) < 0 ||
				this.reservationEndTime.compareTo(changeDateTimeDto.getpStartDate()) < 0)
			) {
			//営業開始前
			this.alertMessageFlg = true;
			this.alertMessage = "営業開始前の予約は登録できません。";
			return this.alertMessageFlg;
		}

		return this.alertMessageFlg;
	}

	/**
	 * 担当選択
	 * @return Class
	 * @throws ParseException
	 */
	public Class<?> doSelectTantou() throws ParseException {

		//ダイアログメッセージ表示フラグオフ
		this.alertMessageFlg = false;
		//予約可能時間、予約開始終了時間設定
		this.setStartEndTime();

		//予約日付チェック
		if (isReservateDateErr()) {
			return null;
		}

		//担当者が一人の場合は画面から入力した予約時間を設定
		setTimeToStuff();

		return  Hmma02813Page.class;
	}

	/**
	 * 予約可能時間、予約開始時間、予約終了時間設定
	 * @throws ParseException
	 */
	protected void setStartEndTime() throws ParseException {

		//時間一覧取得
		List<TimelyDto> timelyList = null;
		timelyList = this.getLogicClass().selectTimely(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate);

		ReservationStartEndTimeDto staEndTime = this.getLogicClass().getStartEndTime(timelyList);
		this.startTime = staEndTime.getStartTime();
		this.endTime = staEndTime.getEndTime();

		//予約開始時間と予約終了時間に日付を付けを設定する
		this.reservationStartTime = this.getLogicClass().combineReservationDateTime(this.reservationDate, this.reservationStartTime, this.startTime);
		this.reservationEndTime = this.getLogicClass().combineReservationDateTime(this.reservationDate, this.reservationEndTime, this.startTime);

		// スライダー
		setTimeSlider();
	}

	/**
	 * 予約開始、終了スライダー設定
	 */
	protected void setTimeSlider(){
		// 予約開始、終了スライダー設定
		Calendar startCal = GrDate.cnvTimestamp2Calendar(startTime);
		Calendar endCal = GrDate.cnvTimestamp2Calendar(endTime);
		Calendar rsvStartCal = GrDate.cnvTimestamp2Calendar(reservationStartTime);
		Calendar rsvEndCal = GrDate.cnvTimestamp2Calendar(reservationEndTime);
		SimpleDateFormat sdf = new SimpleDateFormat("HH");

		// 開始時間/終了時間 スライダー
		this.startHourItems = new ArrayList<HashMap<String, String>>();
		this.endHourItems = new ArrayList<HashMap<String, String>>();

		this.startHourScaleItems = new ArrayList<String>();
		this.endHourScaleItems = new ArrayList<String>();

		while( !startCal.after(endCal) ) {
			String dspStr = sdf.format(GrDate.calendarToTimestamp(startCal));
			this.startHourScaleItems.add(dspStr);
			this.endHourScaleItems.add(dspStr);
			HashMap<String, String> hashMap = new HashMap<String, String>();
			hashMap.put("label", dspStr);
			hashMap.put("value", dspStr);
			this.startHourItems.add(hashMap);
			this.endHourItems.add(hashMap);
			startCal.add(Calendar.HOUR, 1);	// 1時間加算
		}
		// スライダー初期設定値
		this.startHour = sdf.format(GrDate.calendarToTimestamp(rsvStartCal));
		this.endHour = sdf.format(GrDate.calendarToTimestamp(rsvEndCal));

		this.stHh = this.startHourScaleItems.get(0);
		this.edHh = this.startHourScaleItems.get(this.startHourScaleItems.size() - 1);

		// 開始時間(分)/終了時間(分) スライダー
		this.startMinutesItems = new ArrayList<HashMap<String, String>>();
		this.endMinutesItems = new ArrayList<HashMap<String, String>>();

		// 目盛り幅
		this.startEndHourScaleWidth = new ArrayList<Integer>();
		int hourMaxCount = this.startHourScaleItems.size();
		Integer width = 148 / hourMaxCount;
		Integer remainder = 148 - (width * hourMaxCount);

		width -= 1;
		for(int i=0 ; i < hourMaxCount ; i++) {
			if(0 < remainder) {
				this.startEndHourScaleWidth.add(width+1);
				remainder--;
			} else {
				this.startEndHourScaleWidth.add(width);
			}
		}

		this.startMinutesScaleItems = new ArrayList<String>();
		this.endMinutesScaleItems = new ArrayList<String>();

		for(int i=0; i < 60; i+=5) {
			HashMap<String, String> hashMap = new HashMap<String, String>();
			String mm = String.format("%1$02d", i);
			this.startMinutesScaleItems.add(mm);
			this.endMinutesScaleItems.add(mm);
			hashMap.put("label", mm);
			hashMap.put("value", mm);
			this.startMinutesItems.add(hashMap);
			this.endMinutesItems.add(hashMap);
		}

		this.stMm = this.startMinutesScaleItems.get(0);
		this.edMm = this.startMinutesScaleItems.get(this.startMinutesScaleItems.size() - 1);

		// スライダー初期設定値
		sdf = new SimpleDateFormat("mm");
		this.startMinutes = sdf.format(GrDate.calendarToTimestamp(rsvStartCal));
		this.endMinutes = sdf.format(GrDate.calendarToTimestamp(rsvEndCal));
	}

	/**
	 * 担当者が一人の場合は画面から入力した予約時間を設定
	 */
	protected void setTimeToStuff() {

		if (isExistsStuff() && !isExistsOtherStuff()) {
			for (HansokuUserExpReservationDto hansokuUserExpReservationDto : this.tantouIdItems) {
				if (haUserId.equals(hansokuUserExpReservationDto.getHaUserId())) {

					hansokuUserExpReservationDto.setReservationStartTimeStr(GrDate.timestampToStr(this.reservationStartTime, "HH:mm"));
					hansokuUserExpReservationDto.setReservationEndTimeStr(GrDate.timestampToStr(this.reservationEndTime, "HH:mm"));
					hansokuUserExpReservationDto.setNominateFlg(this.nominateFlg);
					break;
				}
			}
		}
	}

	/**
	 * 担当者の有無
	 *
	 * @return
	 */
	public boolean isExistsStuff() {

		if (GrStr.isBlank(this.tantouId)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 他担当者の有無
	 *
	 * @return
	 */
	public boolean isExistsOtherStuff() {

		if (getOtherStuffCnt() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 他担当者数
	 *
	 * @return
	 */
	public int getOtherStuffCnt() {

		int ucnt = 0;
		if (tantouIdItems != null) {
    		for (HansokuUserExpReservationDto hansokuUserExpReservationDto : tantouIdItems) {

    			if (!GrStr.isBlank(hansokuUserExpReservationDto.getReservationStartTimeStr()) && !GrStr.isBlank(hansokuUserExpReservationDto.getReservationEndTimeStr())) {

    				if (!hansokuUserExpReservationDto.getHaUserId().equals(this.tantouId)) {
    					ucnt++;
    				}
    			}
    		}
		}

		return ucnt;
	}

	/**
	 * 商品工程担当選択
	 * @return Class
	 * @throws ParseException
	 */
	public Class<?> doSelectGoodsTantou() throws ParseException {

		//ダイアログメッセージ表示フラグオフ
		this.alertMessageFlg = false;
		//予約可能時間、予約開始終了時間設定
		this.setStartEndTime();

		//予約日付チェック
		if (isReservateDateErr()) {
			return null;
		}

		//担当者が一人の場合は画面から入力した予約時間を設定
		setTimeToStuff();

		return  Hmma02816Page.class;
	}

	/**
	 * 特定機材時間変更
	 * @return Class
	 * @throws ParseException
	 */
	public Class<?> doSpecificEquipmentUseTime() throws ParseException {

		//ダイアログメッセージ表示フラグオフ
		this.alertMessageFlg = false;
		//予約可能時間、予約開始終了時間設定
		this.setStartEndTime();

		//予約日付チェック
		if (isReservateDateErr()) {
			return null;
		}

		//担当者が一人の場合は画面から入力した予約時間を設定
		setTimeToStuff();

		return  Hmma02821Page.class;
	}

	/**
	 * コースチケット選択
	 * @return Class
	 * @throws ParseException
	 */
	public Class<?> doHmma02814() throws ParseException {

		//予約可能時間、予約開始終了時間設定
		this.setStartEndTime();

		//予約日付チェック
		if (isReservateDateErr()) {
			return null;
		}

		//担当者が一人の場合は画面から入力した予約時間を設定
		setTimeToStuff();

		return  Hmma02814Page.class;
	}

	/**
	 * ロジッククラスを取得する
	 * @return
	 */
	protected abstract Hmma028RegistReservationLogic getLogicClass();

	/**
	 *
	 * @return
	 */
	protected boolean validate() throws Exception {

		//ダイアログメッセージ表示フラグオフ
		this.alertMessageFlg = false;
		//予約不可フラグオフ
		boolean impossibleReserveFlg = false;
		//ヘルプ中確認メッセージ表示フラグオフ
		boolean confirmHelpMessageFlg = false;
		//ヘルプ時間外確認済みフラグオフ
		boolean confirmHelpOutTimeMessageFlg = false;

		//確認メッセージ表示フラグオフ
		this.displayConfirmFlg = false;

    	//商品工程の担当者未設定チェック
		this.alertMessage =  this.getLogicClass().checkGoodsProcessTantou(this.goodsTantouReservationDetailsDtoItems);
		if (!GrStr.isBlank(this.alertMessage)) {
			return false;
		}

    	//メイン担当者が商品担当者に設定されていない
		this.alertMessage = this.checkExistsMainTantouGoods();
		if (!GrStr.isBlank(this.alertMessage)) {
			return false;
		}

		//予約可能時間、予約開始終了時間設定
		this.setStartEndTime();

		//営業開始前チェック
		if (isReservateDateErr()) {
			return false;
		}

		//担当者が一人の場合は画面から入力した予約時間を設定
		setTimeToStuff();

		//予約対応可能人数制限チェック
		int tanCnt = 0;

		for (HansokuUserExpReservationDto hansokuUserExpReservationDto : this.tantouIdItems) {
			//予約時間が入っている担当者のみ対象
			if (!GrStr.isBlank(hansokuUserExpReservationDto.getReservationStartTimeStr()) && !GrStr.isBlank(hansokuUserExpReservationDto.getReservationEndTimeStr())) {
        		tanCnt++;
			}
		}

		//予約管理アラート設定
		PosSystemManageDto posSystemManageDto = this.getLogicClass().getPosSystemManageDto(this.getHansokuUserDto().getCompanyCd(), this.officeCd);
		if (posSystemManageDto == null) {
			posSystemManageDto = new PosSystemManageDto();
        	posSystemManageDto.setPsmAlertSeatFull(false);
        	posSystemManageDto.setPsmAlertStaffHoliday(false);
            posSystemManageDto.setPsmAlertStaffTime(false);
            posSystemManageDto.setPsmAlertStaffGoods(false);
            posSystemManageDto.setPsmAlertMaxEquipment(false);
		}

		//勤怠管理が有効か判断
		boolean haUserAttendanceEnable = this.haUserHolidayLogic.isHaUserAttendanceEnable(this.getHansokuUserDto().getCompanyCd());

		//予約年月日で開始時間以降の予約Dtoを取得 担当者は指定せず全予約を取得する
		List<ReservationDto> rsvDtoList = this.getLogicClass().getTodayAllReservationDtoList(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate, this.reservationStartTime, this.reservationEndTime);

		//変更の場合、今までの予約が邪魔なのでリストから消す
		if(this.officeCd != null && this.termId != null && this.reservationCd != null){
			Iterator<ReservationDto> itr = rsvDtoList.iterator();
			ReservationDto rDto = null;
            while(itr.hasNext()){
                rDto = (ReservationDto)itr.next();
				if(this.officeCd.equals(rDto.getOfficeCd()) && this.termId.equals(rDto.getTermId()) && this.reservationCd.equals(rDto.getReservationCd())){
					itr.remove();
				}
				//外部予約の場合
				if(rDto.getReservationCd() == null
						&& this.officeCd.equals(rDto.getOfficeCd())
						&& this.termId.equals(rDto.getTermId())
						&& this.reservationCd.equals(rDto.gettReservationCd())){
					itr.remove();
				}
            }
		}

		//予約商品（利用コースチケット含む）の商品IDリスト
		//スタッフ対応不可能商品アラートが有効ならば、スタッフの取得条件に追加。
		List<String> reserveGoodsIdList = null;
   		if (posSystemManageDto.isPsmAlertStaffGoods()) {

    		//利用コースチケットの商品IDリスト
    		List<String> courseTicketsGoodsIdList = new ArrayList<String>();
    		if (this.selectedSalesCourseTicketsDetailsDtoItems != null) {
    			for(SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
    				courseTicketsGoodsIdList.add(salesCourseTicketsDetailsDto.getGoodsId());
    			}
    		}

    		reserveGoodsIdList = new ArrayList<String>();
    		if (this.goodsIdItems != null) {
    			reserveGoodsIdList.addAll(this.goodsIdItems);
    		}
    		if (courseTicketsGoodsIdList != null) {
    			reserveGoodsIdList.addAll(courseTicketsGoodsIdList);
    		}
		}

		List<ReservationTimeDto> rsvTimeList = null;
		List<HansokuUserDto> hansokuUserList = null;
		//true 満席エラー
		boolean ngOverSeatFlg = false;
		//true 全スタッフ予約対応数超過エラー
		boolean ngOverLimitAllFlg = false;
		//店舗座席数を取得
		int seatCount = this.getLogicClass().getScSeatCount(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate);
		try {


    		//予約時間帯のタイムリストを取得。
           	rsvTimeList = this.getLogicClass().getJudgeResrvTimeList(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate, this.reservationStartTime, this.reservationEndTime,
           			rsvDtoList, this.tantouIdItems, this.startTime, reserveGoodsIdList, seatCount, haUserAttendanceEnable, posSystemManageDto);

           	//タイムリストのステータスをチェック
        	for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {

   				//「満席」チェック
        		if (posSystemManageDto.isPsmAlertSeatFull()) {
    				if (!this.ngOverSeatConfirmedFlg && ReservStatus.NG_OVER_SEAT.equals(rsvTimeTbl.getReservStatus())) {
    					ngOverSeatFlg = true;
    				}
        		}

        		//「全スタッフ予約対応数超過」チェック
        		//予約時間外、ヘルプ時間外などのアラートで「よろしいですか？」をOKした場合はチェックしない
        		//if (!(impossibleReserveConfirmedFlg && confirmedHelpMessageFlg && confirmedHelpOutTimeMessageFlg)) {
    				if (!this.ngOverLimitAllConfirmedFlg && ReservStatus.NG_OVER_LIMIT_ALL.equals(rsvTimeTbl.getReservStatus())) {
            			ngOverLimitAllFlg = true;
    				}
        		//}
			}

//        	//「指名無し予約で空きスタッフ無し」チェック
//    		//指名無しの場合は、予約開始から作業終了までの予約を一人のスタッフが対応できるか確認
//    		if (tanCnt == 0) {
    			//アラートでOK押されてない
    			if (!this.noFreeStaffConfirmedFlg) {
        			//指名有り予約リスト
        			List<ReservationDto> staffRsvDtoList = new ArrayList<ReservationDto>();
        			for(ReservationDto rsvDto : rsvDtoList) {
        				if (rsvDto.getTantouId() != null) {
        					staffRsvDtoList.add(rsvDto.clone());
        				}
        			}

        			//未設定予約リスト
        			List<ReservationDto> freeStaffRsvDtoList = new ArrayList<ReservationDto>();
        			for(ReservationDto rsvDto : rsvDtoList) {
        				if (rsvDto.getTantouId() == null) {
        					freeStaffRsvDtoList.add(rsvDto.clone());
        				}
        			}

            		hansokuUserList = this.getLogicClass().getHansokuUserDtoList(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate,
            				this.reservationStartTime, this.reservationEndTime, reserveGoodsIdList);

        			//対応可能スタッフの検索
        			boolean statusOK = this.getLogicClass().searchFreeStaff(freeStaffRsvDtoList, staffRsvDtoList, freeStaffRsvDtoList.size(), 0,
        					this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate, this.reservationStartTime, this.reservationEndTime,
        					hansokuUserList, haUserAttendanceEnable, posSystemManageDto);

        			if (!statusOK) {
            			this.noFreeStaffConfirmMessage = "対応可能なスタッフが存在しません。\nよろしいですか？";
            			this.displayConfirmFlg=true;

            			return false;
        			}
    			}
//    		}
		} finally {
			if (rsvDtoList != null) {
    			rsvDtoList.clear();
    			rsvDtoList = null;
			}
			if (rsvTimeList != null) {
    			rsvTimeList.clear();
    			rsvTimeList = null;
			}
			if (hansokuUserList != null) {
    			hansokuUserList.clear();
    			hansokuUserList = null;
			}
		}

		for (HansokuUserExpReservationDto hansokuUserExpReservationDto : this.tantouIdItems) {

			//予約時間が入っている担当者のみ対象
			if (!GrStr.isBlank(hansokuUserExpReservationDto.getReservationStartTimeStr()) && !GrStr.isBlank(hansokuUserExpReservationDto.getReservationEndTimeStr())) {

    			Timestamp tantouStartTime = GrDate.strToTimestamp( "1970/01/01 " + hansokuUserExpReservationDto.getReservationStartTimeStr() + ":00", "yyyy/MM/dd HH:mm:ss");
    			Timestamp tantouEndTime = GrDate.strToTimestamp( "1970/01/01 " + hansokuUserExpReservationDto.getReservationEndTimeStr() + ":00", "yyyy/MM/dd HH:mm:ss");

        		tantouStartTime = this.getLogicClass().combineReservationDateTime(this.reservationDate, tantouStartTime, this.startTime);
        		tantouEndTime = this.getLogicClass().combineReservationDateTime(this.reservationDate, tantouEndTime, this.startTime);

        		//予約対応可能人数制限チェック
        		if(!this.getLogicClass().checkReservationCapacity(this.getHansokuUserDto().getCompanyCd(), this.officeCd,
        				hansokuUserExpReservationDto.getHaUserId(), this.reservationDate, tantouStartTime, tantouEndTime, this.termId,
        				this.reservationCd, this.reservationFrameKbn, this.frameMissMatch) ){
        			/*
        			Integer rCapa = this.getLogicClass().getReservationCapacity(this.getHansokuUserDto().getCompanyCd(), this.officeCd,
        					hansokuUserExpReservationDto.getHaUserId(), this.reservationFrameKbn, this.reservationDate);
        			*/
        			this.alertMessage = this.overlapErrMessage(this.getLogicClass().getHansokuUserDto(
        					this.getHansokuUserDto().getCompanyCd(), hansokuUserExpReservationDto.getHaUserId()));
        			return false;
        		}
			}
		}

		//「全スタッフ予約対応数超過」チェック
		if (ngOverLimitAllFlg) {
			this.ngOverLimitAllConfirmMessage = "全スタッフの対応可能人数合計を超えています。\nよろしいですか？";
			this.displayConfirmFlg=true;
			return false;
		}

    	//営業時間の取得
    	ChangeDateTimeDto changeDateTimeDto = getLogicClass().getChangeDateTime(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate);
    	//営業時間チェック
    	if (!offHourConfirmedFlg &&
    			(GrDate.checkTime(changeDateTimeDto.getpStartDate(), this.reservationStartTime)
    			|| GrDate.checkTime(this.reservationStartTime, changeDateTimeDto.getpEndDate())
    			|| GrDate.checkTime(changeDateTimeDto.getpStartDate(), this.reservationEndTime)
    			|| GrDate.checkTime(this.reservationEndTime, changeDateTimeDto.getpEndDate())) ) {

			this.offHourConfirmMessage = "営業時間外です。よろしいですか？";
			this.displayConfirmFlg=true;
			return false;
    	}

		//「満席」チェック
		if (ngOverSeatFlg) {
			this.ngOverSeatConfirmMessage = "座席数(" + seatCount + "席)をオーバーした予約が登録されます。\nよろしいですか？";
			this.displayConfirmFlg=true;
			return false;
		}

		//「スタッフ休日」、「スタッフ予約可能時間外」の対象スタッフ名
		String impossibleReserveStaffName = "";
		//「スタッフ休日」チェック
		if (!impossibleReserveConfirmedFlg && posSystemManageDto.isPsmAlertStaffHoliday()) {

			for (HansokuUserExpReservationDto hansokuUserExpReservationDto : this.tantouIdItems) {

    			//予約時間が入っている担当者のみ対象
    			if (!GrStr.isBlank(hansokuUserExpReservationDto.getReservationStartTimeStr()) && !GrStr.isBlank(hansokuUserExpReservationDto.getReservationEndTimeStr())) {

            		if(!this.haUserHolidayLogic.isNotImpossibleReserveDate(this.getHansokuUserDto().getCompanyCd(), this.officeCd,
            				hansokuUserExpReservationDto.getHaUserId(), this.reservationDate)) {
            			impossibleReserveStaffName += "\n【" + hansokuUserExpReservationDto.getHaUserName() + "】";
            		}
    			}
    		}
		}
		//「スタッフ予約可能時間外」チェック
		if (!impossibleReserveConfirmedFlg && !impossibleReserveFlg && posSystemManageDto.isPsmAlertStaffTime()) {

    		for (HansokuUserExpReservationDto hansokuUserExpReservationDto : this.tantouIdItems) {

    			//予約時間が入っている担当者のみ対象
    			if (!GrStr.isBlank(hansokuUserExpReservationDto.getReservationStartTimeStr()) && !GrStr.isBlank(hansokuUserExpReservationDto.getReservationEndTimeStr())) {

        			Timestamp tantouStartTime = GrDate.strToTimestamp( "1970/01/01 " + hansokuUserExpReservationDto.getReservationStartTimeStr() + ":00", "yyyy/MM/dd HH:mm:ss");
        			Timestamp tantouEndTime = GrDate.strToTimestamp( "1970/01/01 " + hansokuUserExpReservationDto.getReservationEndTimeStr() + ":00", "yyyy/MM/dd HH:mm:ss");

            		tantouStartTime = this.getLogicClass().combineReservationDateTime(this.reservationDate, tantouStartTime, this.startTime);
            		tantouEndTime = this.getLogicClass().combineReservationDateTime(this.reservationDate, tantouEndTime, this.startTime);

               		// 当日分の出勤レコード
            		HaUserHolidayTimeDto[] workdayList = null;
               		// 前日分の出勤レコード
            		HaUserHolidayTimeDto[] beforeDateWorkdayList = null;

            		// 予約日「当日」分のシフト
            		Date dtDate = null;
            		try {
            			dtDate = GrDate.timestampToDate(this.reservationDate);
            		} catch(ParseException e) {}

            		workdayList = this.getLogicClass().getHaUserWorkdayList(this.getHansokuUserDto().getCompanyCd(), this.officeCd,
            				hansokuUserExpReservationDto.getHaUserId(), dtDate, dtDate);

            		// 予約日「前日」分のシフト
            		// （時間が翌日（24時以降）になる予約のため）
            		Timestamp beforeDate = GrDate.addDate(this.reservationDate, -1);
            		try {
            			dtDate = GrDate.timestampToDate(beforeDate);
            		} catch(ParseException e) {}

            		beforeDateWorkdayList = this.getLogicClass().getHaUserWorkdayList(this.getHansokuUserDto().getCompanyCd(), this.officeCd,
            				hansokuUserExpReservationDto.getHaUserId(), dtDate, dtDate);

            		// 時間チェック
            		if(!this.haUserHolidayLogic.isNotImpossibleReserveTimeSpan(this.getHansokuUserDto().getCompanyCd(), this.officeCd,
            				hansokuUserExpReservationDto.getHaUserId(), this.reservationDate, tantouStartTime, tantouEndTime, workdayList, beforeDateWorkdayList, haUserAttendanceEnable)) {
            			impossibleReserveStaffName += "\n【" + hansokuUserExpReservationDto.getHaUserName() + "】";
            		}
    			}
			}
		}
		// 1人でも予約不可時間内であれば、確認メッセージを表示する
		if (!GrStr.isBlank(impossibleReserveStaffName)) {
			impossibleReserveFlg=true;
			this.reserveMessage = reserveConfirmMsg + impossibleReserveStaffName;
		}

		for (HansokuUserExpReservationDto hansokuUserExpReservationDto : this.tantouIdItems) {

			//予約時間が入っている担当者のみ対象
			if (!GrStr.isBlank(hansokuUserExpReservationDto.getReservationStartTimeStr()) && !GrStr.isBlank(hansokuUserExpReservationDto.getReservationEndTimeStr())) {

    			Timestamp tantouStartTime = GrDate.strToTimestamp( "1970/01/01 " + hansokuUserExpReservationDto.getReservationStartTimeStr() + ":00", "yyyy/MM/dd HH:mm:ss");
    			Timestamp tantouEndTime = GrDate.strToTimestamp( "1970/01/01 " + hansokuUserExpReservationDto.getReservationEndTimeStr() + ":00", "yyyy/MM/dd HH:mm:ss");

        		tantouStartTime = this.getLogicClass().combineReservationDateTime(this.reservationDate, tantouStartTime, this.startTime);
        		tantouEndTime = this.getLogicClass().combineReservationDateTime(this.reservationDate, tantouEndTime, this.startTime);

				// 他店舗ヘルプ状況を取得する
				List<HaUserHelpDto> lstOtherHelpUser = this.getLogicClass().selectListByOtherOfficeHelp(
						this.getHansokuUserDto().getCompanyCd(), officeCd, hansokuUserExpReservationDto.getHaUserId(), reservationDate);
				// 自店舗ヘルプ担当者を取得する
				List<HaUserHelpDto> lstHelpUser = this.getLogicClass().selectListByHelpUser(
						this.getHansokuUserDto().getCompanyCd(), officeCd, hansokuUserExpReservationDto.getHaUserId(), reservationDate);

				// 他店舗所属はヘルプユーザとみなす
				int nExistOffice = this.getLogicClass().existByHaUserIdOfficeCd(this.getHansokuUserDto().getCompanyCd(), officeCd, hansokuUserExpReservationDto.getHaUserId());
				boolean isHelpUser = nExistOffice == 0 ? true:false;

				// 担当者が他店へヘルプ中か確認する
				if (!confirmedHelpMessageFlg && !isHelpUser) {
					boolean blOtherOfficeHelp = false;
					for(HaUserHelpDto otherHelpDto : lstOtherHelpUser) {
						if (!hansokuUserExpReservationDto.getHaUserId().equals(otherHelpDto.getHaUserId())){
							continue;
						}

						Timestamp tmHelpStartTime = otherHelpDto.getHelpStartTime();
						Timestamp tmHelpEndTime = otherHelpDto.getHelpEndTime();

						// 移動時間設定がされているとき
						if(null != otherHelpDto.getTransitMinutes()) {
							// ヘルプ開始時間
							tmHelpStartTime = GrDate.addMinuteTimestamp(
									  tmHelpStartTime
									, otherHelpDto.getTransitMinutes() * -1);
							// ヘルプ終了時間
							tmHelpEndTime = GrDate.addMinuteTimestamp(
									  tmHelpEndTime
									, otherHelpDto.getTransitMinutes());
						}

						if(this.haUserHolidayLogic.isTimeScopeOverlap(
								  tmHelpStartTime
								, tmHelpEndTime
								, tantouStartTime
								, tantouEndTime)) {
							// ヘルプ時間に該当
							blOtherOfficeHelp = true;
							break;
						}
					}

					// 他店舗へヘルプ中
					if(blOtherOfficeHelp) {
						// 担当者の予約不可時間に該当する場合
						confirmHelpMessageFlg=true;
						this.reserveHelpConfirmMessage = reserveHelpConfirmMsg;
					}
				}

				// ヘルプユーザで予約可能であるときチェック
				if(!confirmedHelpOutTimeMessageFlg && isHelpUser) {
					boolean blChkHelpOk = false;
					for(HaUserHelpDto helpUserDto : lstHelpUser) {
						// ヘルプ担当者である場合、担当時間をチェックする
						if(this.haUserHolidayLogic.isTimeScope(
								  helpUserDto.getHelpStartTime()
								, helpUserDto.getHelpEndTime()
								, tantouStartTime
								, tantouEndTime
								, reservationDate)) {
							// ヘルプ時間内
							blChkHelpOk = true;
							break;
						}
					}
					if(!blChkHelpOk) {
						// 担当者の予約不可時間に該当する場合
						confirmHelpOutTimeMessageFlg=true;
						this.reserveHelpOutTimeConfirmMessage=reserveHelpOverTimeConfirmMsg;
					}
				}
			}
		}

		//店員の予約不可チェック,担当者が他店へヘルプ中チェック,担当者のヘルプ時間外チェックのいずれかのメッセージを表示する場合はnullを返却
		if (impossibleReserveFlg || confirmHelpMessageFlg || confirmHelpOutTimeMessageFlg){
			this.displayConfirmFlg=true;
			return false;
		}

		//担当者がいない場合の対応可能人数チェック
		if (tanCnt == 0) {
    		//予約対応可能人数制限チェック
    		if(!this.getLogicClass().checkReservationCapacity(this.getHansokuUserDto().getCompanyCd(), this.officeCd,
    				null, this.reservationDate, this.reservationStartTime, this.reservationEndTime, this.termId, this.reservationCd, this.reservationFrameKbn, this.frameMissMatch) ){

    			Integer rCapa = this.getLogicClass().getReservationCapacity(this.getHansokuUserDto().getCompanyCd(), this.officeCd, null, this.reservationFrameKbn, this.reservationDate);
    			this.alertMessageFlg = true;
    			this.alertMessage = "この時間帯の予約数が未設定枠数に達しているため、\nこれ以上の予約は登録できません。\n\n未設定枠数：" + rCapa.toString();
    			return false;
    		}
		}

   		//「ユーザごとの対応可能商品」チェック
   		if (posSystemManageDto.isPsmAlertStaffGoods()) {

        	HashMap<String, String> ngServiceGoodsMap = this.getLogicClass().createNgServiceGoodsMap(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.goodsTantouReservationDetailsDtoItems);
        	String noServiceGoods = "";
        	for(Map.Entry<String, String> e : ngServiceGoodsMap.entrySet()) {
                noServiceGoods += e.getValue() + "\n\n";
            }
        	if (!ngServiceGoodsConfirmedFlg && !GrStr.isBlank(noServiceGoods)) {
				this.ngServiceGoodsConfirmMessage = "対応不可能な商品が含まれています。よろしいですか？\n\n";
				this.ngServiceGoodsConfirmMessage += noServiceGoods;
    			this.displayConfirmFlg=true;
    			return false;
        	}
   		}

   		//「特定機材最大数超過 」チェック
   		if (posSystemManageDto.isPsmAlertMaxEquipment()) {

    		List<ReservationSpecificEquipmentDto> useReservationSpecificEquipmentDtoList = new ArrayList<ReservationSpecificEquipmentDto>();

    		//特定機材使用時間に予約日付を追加
    		//特定機材の登録（通常技術用）
    		if (this.goodsTantouReservationDetailsDtoItems != null) {
        		for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {

            		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationDetailsDto.getReservationSpecificEquipmentDtoItems()) {

            			if (reservationSpecificEquipmentDto.getRseDeleteFlag() != null && reservationSpecificEquipmentDto.getRseDeleteFlag()) {
            				continue;
            			}
                    	reservationSpecificEquipmentDto.setRseStartTime(GrDate.combineDateTime(this.reservationDate, reservationSpecificEquipmentDto.getRseStartTime(), "SECOND"));
                    	reservationSpecificEquipmentDto.setRseEndTime(GrDate.combineDateTime(this.reservationDate, reservationSpecificEquipmentDto.getRseEndTime(), "SECOND"));

               			useReservationSpecificEquipmentDtoList.add(reservationSpecificEquipmentDto);
            		}
        		}
    		}
    		//特定機材の登録（コースチケット用）
    		if (this.selectedSalesCourseTicketsDetailsDtoItems != null) {
        		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {

            		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : salesCourseTicketsDetailsDto.getReservationSpecificEquipmentDtoItems()) {

            			if (reservationSpecificEquipmentDto.getRseDeleteFlag() != null && reservationSpecificEquipmentDto.getRseDeleteFlag()) {
            				continue;
            			}
                    	reservationSpecificEquipmentDto.setRseStartTime(GrDate.combineDateTime(this.reservationDate, reservationSpecificEquipmentDto.getRseStartTime(), "SECOND"));
                    	reservationSpecificEquipmentDto.setRseEndTime(GrDate.combineDateTime(this.reservationDate, reservationSpecificEquipmentDto.getRseEndTime(), "SECOND"));

               			useReservationSpecificEquipmentDtoList.add(reservationSpecificEquipmentDto);
            		}
        		}
    		}

        	//特定機材最大数超過
    		//使用時間変更画面でアラートOKしてたらチェックしない
    		boolean reserveAlertOKFlg = true;
    		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : useReservationSpecificEquipmentDtoList) {
    			if (!reservationSpecificEquipmentDto.isReserveAlertOKFlg()) {
    				reserveAlertOKFlg = false;
    				break;
    			}
    		}
    		if (!reserveAlertOKFlg) {
        		String msg = this.getLogicClass().checkReservationEquipmentQuantity(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate, this.reservationCd,
        			useReservationSpecificEquipmentDtoList);

            	if (!equipmentConfirmedFlg && !GrStr.isBlank(msg)) {
    				this.equipmentConfirmMessage = msg;
        			this.displayConfirmFlg=true;
        			return false;
            	}
    		}
   		}

   		// 最低施術間隔チェック
   		if (this.reservationCd == null) { // 新規登録時のみ
   	   		if (this.medicalIntervalConfirmedFlg == null || !this.medicalIntervalConfirmedFlg) {
   	   	   		String limitDate = this.getLogicClass().checkMedicalInterval(this.getHansokuUserDto().getCompanyCd(), this.kaiinNo, this.goodsIdItems, this.selectedSalesCourseTicketsDetailsDtoItems, GrDate.timestampToStr(this.reservationDate, "yyyyMMdd"));
   	   	   		if (limitDate != null) {
   					this.medicalIntervalConfirmMessage = MessageFormat.format(medicalIntervalConfirmMsg, GrDate.dateToStr(GrDate.strToDate3(limitDate, "yyyyMMdd"), "M月d日"));
   	    			this.displayConfirmFlg = true;
   	    			return false;
   	   	   		}
   	   		}
   		}

		return true;
	}

	/**
	 * メイン担当者が商品担当者に設定されていなければエラーメッセージを返す
	 * @return
	 */
	private String checkExistsMainTantouGoods() {

    	//メイン担当者が商品担当者に設定されていない
    	if (!GrStr.isBlank(this.tantouId)) {
        	boolean mainExistsFlg = false;
        	for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
        		if (this.tantouId.equals(reservationDetailsDto.getReservationGoodsTantouId())) {
        			mainExistsFlg = true;
        			break;
        		}
        	}
        	if (this.goodsTantouReservationDetailsDtoItems.size() > 0 && !mainExistsFlg) {
        		return "メイン担当者(" + this.tantouName + ")が商品担当者として設定されていません。\n\n[施術工程担当]の設定ボタンをクリックしてメイン担当者が1つ以上の商品を担当するように変更してください。";
        	}

			// 商品の担当をメイン担当者に限定する対応
			if (GrStr.compareString(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, "responsible.main.only"), HmConst.PARAM_ON)) {
				mainExistsFlg = false;
				for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
					if (!this.tantouId.equals(reservationDetailsDto.getReservationGoodsTantouId())) {
						mainExistsFlg = true;
						break;
					}
					for (ProcessDetailsDto processDetailsDto : reservationDetailsDto.getProcessDetailsDtoItems()) {
						for (ReservationGoodsProcessChargeDto reservationGoodsProcessChardeDto : processDetailsDto.getReservationGoodsProcessChargeDtoItems()) {
							if (reservationGoodsProcessChardeDto != null && reservationGoodsProcessChardeDto.getProcessHaUserId() != null) {
								if (!this.tantouId.equals(reservationGoodsProcessChardeDto.getProcessHaUserId())) {
									mainExistsFlg = true;
									break;
								}
							}
						}
					}
				}
				if (this.goodsTantouReservationDetailsDtoItems.size() > 0 && mainExistsFlg) {
					return "メイン担当者(" + this.tantouName + ")以外の商品担当者が設定されています。\n\n[施術工程担当]の設定ボタンをクリックしてメイン担当者のみが商品を担当するように変更してください。";
				}
			}
    	}

    	return null;

	}

//	/**
//     * リストの中に同じユーザIDのスタッフがいるか判断する
//     * @param haUserId
//     * @param lstCheckStaff
//     * @return
//     */
//    private boolean isSameStaff(String haUserId, List<HansokuUserExpReservationDto> lstCheckStaff) {
//    	if(null == haUserId || "".equals(haUserId)) return true;
//    	for(HansokuUserExpReservationDto dtoStaff : lstCheckStaff) {
//    		if(dtoStaff.getHaUserId().equals(haUserId)) return true;
//    	}
//    	return false;
//    }

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * 売上明細の商品名の区切りの／を最後以外表示する
	 * @return
	 */
	public boolean isSadGoodsNameSlash(){
		return (this.salesDetailsIndex + 1) != this.salesDetailsItems.size();
	}

	/**
	 * 利用コースチケットの商品名の区切りの／を最後以外表示する
	 * @return
	 */
	public boolean isCourseTicketsGoodsNameSlash(){
		return (this.salesCourseTicketsDetailsDtoIndex + 1) != this.salesCourseTicketsDetailsDtoItems.size();
	}

	/**
	 * 売上明細の商品と利用コースチケットの商品名の区切りの／を最後以外表示する
	 * @return
	 */
	public boolean isSadCourseTicketsGoodsNameSlash(){
		if (this.salesDetailsItems != null && this.salesCourseTicketsDetailsDtoItems != null &&
				this.salesDetailsItems.size() > 0 && this.salesCourseTicketsDetailsDtoItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * よく使う商品一覧 iFrame Src
	 * @return URL
	 */
	public String getselectFrameSrc() {
		return "./hmma02812.html";

	}

	/**
	 * 開始時間のスタイルクラス
	 * @return クラス名
	 */
	public String getstHourScaleStyleClass(){
		String valueStr = this.startHourScaleItems.get(this.startHourScaleIndex);
		Integer hourValue = Integer.parseInt(valueStr);
		if(0 <= hourValue && hourValue < 6) {
			return HOURSTYLECLASS_1;
		} else if (6 <= hourValue && hourValue < 12) {
			return HOURSTYLECLASS_2;
		} else if (12 <= hourValue && hourValue < 18) {
			return HOURSTYLECLASS_3;
		} else {
			return HOURSTYLECLASS_4;
		}
	}

	/**
	 * 開始時間のスタイル
	 * @return スタイル
	 */
	public String getstHourScaleStyle(){
		int width = this.startEndHourScaleWidth.get(this.startHourScaleIndex);

		return "width:"+width+"px";
	}

	/**
	 * 終了時間のスタイルクラス
	 * @return クラス名
	 */
	public String getedHourScaleStyleClass(){
		String valueStr = this.endHourScaleItems.get(this.endHourScaleIndex);
		Integer hourValue = Integer.parseInt(valueStr);
		if(0 <= hourValue && hourValue < 6) {
			return HOURSTYLECLASS_1;
		} else if (6 <= hourValue && hourValue < 12) {
			return HOURSTYLECLASS_2;
		} else if (12 <= hourValue && hourValue < 18) {
			return HOURSTYLECLASS_3;
		} else {
			return HOURSTYLECLASS_4;
		}
	}

	/**
	 * 終了時間のスタイルクラス
	 * @return クラス名
	 */
	public String getedHourScaleStyle(){
		int width = this.startEndHourScaleWidth.get(this.endHourScaleIndex);

		return "width:"+width+"px";
	}

	/**
	 * 顧客 Icon スタイルクラス
	 * @return クラス名
	 */
	public String geticoSexUSStyleClass(){
		// 性別判定
		if(GrStr.isBlank(this.kyaSex))
			return ICO_SEX_US_OTHER;
		else if (this.kyaSex.equals(HmConst.SEX_MAN))
			return ICO_SEX_US_MAN;
		else if (this.kyaSex.equals(HmConst.SEX_WOMAN))
			return ICO_SEX_US_WOMAN;

		return ICO_SEX_US_OTHER;
	}

	/**
	 * スタッフ Icon スタイルクラス
	 * @return クラス名
	 */
	public String geticoSexEPStyleClass(){
		// 性別判定
		if(GrStr.isBlank(this.haUserSex))
			return ICO_SEX_EP_OTHER;
		else if (this.haUserSex.equals(HmConst.SEX_MAN))
			return ICO_SEX_EP_MAN;
		else if (this.haUserSex.equals(HmConst.SEX_WOMAN))
			return ICO_SEX_EP_WOMAN;

		return ICO_SEX_EP_OTHER;
	}

	/**
	 * 電話番号有無
	 * @return
	 */
	public boolean isKyaTelDisp() {

		if(!GrStr.isBlank(kyaTel)){
			return true;
		}

		return false;
	}

	/**
	 * 予約時間スライダーの表示可否
	 * @return
	 */
	public String gethourTimesliderClass() {

		if (isExistsOtherStuff()) {
			return "kamehamehaHm028";
		} else {
			return "";
		}
	}

	/**
	 * 予約時間スライダーの表示可否
	 * @return
	 */
	public String getminTimesliderClass() {

		if (isExistsOtherStuff()) {
			return "kamehamehaHm028";
		} else {
			return "";
		}
	}

	/**
	 * 商品担当ボタン
	 * @return
	 */
	public String getdoSelectGoodsTantouLinkClass() {

		if (this.goodsIdItems != null && this.goodsIdItems.size() > 0 || this.updateGoodsTantouLinkFlg) {
			this.updateGoodsTantouLinkFlg = false;
			return "btn_s btn_5c_s";
		} else {
			return "btn_s btn_5c_s_disabled";
		}
	}

	/**
	 * 商品担当ボタン
	 * @return
	 */
	public boolean getdoSelectGoodsTantouDisabled() {

		if (this.goodsIdItems != null && this.goodsIdItems.size() > 0 || this.updateGoodsTantouBtnFlg) {
			this.updateGoodsTantouBtnFlg = false;
			return false;
		} else {
			return true;
		}
	}

	/**
	 * カルテ更新
	 * @return
	 */
	public Class<?> doKarteUpdate(){
		//カルテ編集権限があるか
		this.doKarteEditFlg = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_POS, HmConst.FUNC_CD_KARTE_EDIT);
		if(this.doKarteEditFlg){
			this.originalKyaKarte = this.kyaKarte;
			this.reservationDispFlg = true;
			this.getLogicClass().updateKyaKarte(this.getHansokuUserDto().getCompanyCd(),this.kokyakuCd,this.kyaKarte,this.getHansokuUserDto());
		}else{
			this.reservationDispFlg = true;
		}
		return null;
	}

	/**
	 * カルテのリードオンリーの可否（権限が無いときリードオンリーにする）
	 * @return
	 */
	public boolean getKyaKarteReadonly(){
		return !this.doKarteEditFlg;
	}

	/**
	 * 施術履歴のクラス
	 * @return
	 */
	public String getHistoryBoxDivStyleClass(){
		String ret = "historyBox ";
		if(( this.salesIndex + 1) % 2 == 0)ret += "historyBoxWhite ";
		return ret;
	}


/*----------------------------------------------*/
/* Ajax											*/
/*----------------------------------------------*/
	/**
	 * カルテ更新
	 * @return
	 */
	public int doAjaxKarteUpdate() {
		int updateCnt = 0;
		//カルテ編集権限があるか
		this.doKarteEditFlg = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_POS, HmConst.FUNC_CD_KARTE_EDIT);
		if(this.doKarteEditFlg) {
			this.originalKyaKarte = this.ajaxKarte;
			this.reservationDispFlg = true;
			Integer ajax_kokyakuCd = Integer.parseInt(this.ajaxKokyakuCd);
			updateCnt = this.getLogicClass().updateKyaKarte(this.getHansokuUserDto().getCompanyCd(),ajax_kokyakuCd,this.ajaxKarte,this.getHansokuUserDto());
		} else {
			this.reservationDispFlg = true;
		}
		return updateCnt;
	}
	/**
	 * 予約日一覧取得
	 * @return
	 */
	public List<String> ajaxRegistKarte() {

		List<String> ret = new ArrayList<String>();

		if(null == this.ajaxKarte || null == this.ajaxKokyakuCd) {
			throw new SRuntimeException("Eapp0001");
		}

		if(1000 < this.ajaxKarte.length()) {
			// 最大文字数は 1000文字
			ret.add("NG");
			return ret;
		}

		int updateCnt = doAjaxKarteUpdate();

		if(0 < updateCnt)
			ret.add("OK");
		else
			ret.add("NG");

		return ret;
	}

	/**
	 * 予約商品、予約コースチケット中に特定機材を使うものがあればtrueを返す
	 *
	 * @return
	 */
	private boolean useSpecificEquipment() {

		//週品
		if (this.goodsTantouReservationDetailsDtoItems != null) {
			for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
				if (reservationDetailsDto.getReservationSpecificEquipmentDtoItems() != null && reservationDetailsDto.getReservationSpecificEquipmentDtoItems().size() > 0) {
					return true;
				}
			}
		}

		//コースチケット
		if (this.selectedSalesCourseTicketsDetailsDtoItems != null) {
			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
				if (salesCourseTicketsDetailsDto.getReservationSpecificEquipmentDtoItems() != null && salesCourseTicketsDetailsDto.getReservationSpecificEquipmentDtoItems().size() > 0) {
					return true;
				}
			}
		}

		return false;
	}

}
