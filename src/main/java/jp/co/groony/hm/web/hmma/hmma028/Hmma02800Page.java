/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationMemoDto;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.ReservationStaffDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.dto.WaitingCancelReservationDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 予約管理TOP
 *
 * @author shirokawa
 */
public class Hmma02800Page extends AbsHmma028RegistReservationPage {
	/*----------------------------------------------*/
	/* 定数 */
	/*----------------------------------------------*/
	/**
	 * タイムラインの高さ
	 */
	private static final Integer TIME_LINE_HEIGHT = 40;

	/**
	 * 時間枠(1時間)の幅
	 */
	private static final Integer TIME_LINE_WIDTH = 104;

	/**
	 * 60分の横幅(104px)と60分の比率
	 */
	private static final double H_RATE = 104d / 60d;

	/**
	 * スタッフ 性別 スタイル 男性
	 */
	private static final String ICO_SEX_EP_MAN = "icoManEP";
	/**
	 * スタッフ 性別 スタイル 女性
	 */
	private static final String ICO_SEX_EP_WOMAN = "icoWomanEP";
	/**
	 * スタッフ 性別 スタイル その他
	 */
	private static final String ICO_SEX_EP_OTHER = "icoOthersexEP";

	/**
	 * スタッフ 休日
	 */
	private static final String STAFF_HOLIDAY = "Holiday_icon";

	/**
	 * スタッフ シフト
	 */
	private static final String STAFF_SHIFT = "Shift_icon";

	/**
	 * スタッフ 勤務開始時間
	 */
	private static final String STAFF_SHIFT_START = "Shift_Start_icon";

	/**
	 * スタッフ 勤務終了時間
	 */
	private static final String STAFF_SHIFT_END = "Shift_End_icon";
	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 販促ユーザリスト
	 */
	@PageScope
	public List<HansokuUserExpReservationDto> tantouReservationItems;

	/**
	 * 販促ユーザリストインデックス
	 */
	@PageScope
	public Integer tantouReservationIndex;

	/**
	 * 予約対応可能人数
	 */
	@PageScope
	public Integer reservationCapacity;

	/**
	 * 予約リスト
	 */
	@PageScope
	public List<ReservationDto> reservationItems;

	/**
	 * 予約リストインデックス
	 */
	@PageScope
	public Integer reservationIndex;

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

	/**
	 * 予約詳細、表示表示用商品グループ名
	 */
	@PageScope
	public String abbreviateName;

	/**
	 * 指名フラグ
	 */
	@PageScope
	public boolean nominateFlg;

	/**
	 * 予約管理登録フラグ
	 */
	@PageScope
	public boolean managerRegFlg;

	/**
	 * 未設定予約リスト
	 */
	@PageScope
	public List<ReservationDto> notSetReservationItems;

	/**
	 * 未設定予約リストインデックス
	 */
	@PageScope
	public Integer notSetReservationIndex;

	/**
	 * 未設定予約行数
	 */
	@PageScope
	public Integer notSetReservationLines;

	/**
	 * 時間一覧リスト
	 */
	@PageScope
	public List<TimelyDto> timelyItems;

	/**
	 * 時間一覧リストインデックス
	 */
	@PageScope
	public Integer timelyIndex;

	/**
	 * 時間
	 */
	@PageScope
	@TimestampConverter(pattern = "HH:mm")
	public Timestamp timely;

	/**
	 * 表示開始時間
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd HH:mm")
	public Timestamp startTime;

	/**
	 * 表示終了時間
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd HH:mm")
	public Timestamp endTime;

	/**
	 * CTI着信有り時メッセージ
	 */
	@PageScope
	public String ctiMessage;

	/**
	 * スタッフ別VIEW スタッフ選択用のリスト
	 */
	@PageScope
	public List<FormListDto> choiceHaUserIdItems;
	@SubapplicationScope
	@Required(target = "doChoiceHaUserId,doStaffViewPrevDate,doStaffViewNextDate,doCreate")
	public String choiceHaUserId;

	/**
	 * スタッフ別VIEW [全体]タブのユーザID
	 */
	protected static final String STAFF_VIEW_NORMAL_VIEW_USER_ID = "@@@@@@";

	/**
	 * スタッフ別VIEW [未設定]のユーザID
	 */
	private static final String STAFF_VIEW_NO_SELECT_STAFF_ID = "-1";

	/**
	 * スタッフ別VIEW ダミーのユーザID
	 */
	private static final String STAFF_VIEW_NO_SELECT_STAFF_ID_DUMMY = "-9";

	/**
	 * 商品部門別VIEW 部門選択用のリスト
	 */
	@PageScope
	public List<FormListDto> choiceGoodsSectionCdItems;
	@SubapplicationScope
	@Required(target = "doChoiceGoodsSectionCd,doCreate")
	public String choiceGoodsSectionCd;

	/**
	 * 商品部門VIEW [全体]の部門コード
	 */
	private static final String GOODS_SECTION_VIEW_NORMAL_VIEW_SECTION_CD = "-1";

	/**
	 * 商品部門VIEW ダミーの部門コード
	 */
	private static final String GOODS_SECTION_VIEW_NORMAL_VIEW_SECTION_CD_DUMMY = "-9";

	/**
	 * シフトリスト
	 */
	@PageScope
	public List<HaUserHolidayTimeDto> workdayItems;

	/**
	 * シフトリストインデックス
	 */
	@PageScope
	public Integer workdayIndex;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 検索条件店舗グループコード（ajaxパラメータ）
	 */
	@PageScope
	public String ajaxSchTenpoGroup;

	/**
	 * 選択した日付の年（ajaxパラメータ）
	 */
	@PageScope
	public String ajaxOpenDateYear;

	/**
	 * 選択した日付の月（ajaxパラメータ）
	 */
	@PageScope
	public String ajaxOpenDateMonth;

	/**
	 * ウィンドウの縦スクロール値
	 */
	@PageScope
	public BigDecimal scrollWindowTop;

	/**
	 * 予約の横スクロール値
	 */
	@PageScope
	public Integer scrollReserveNoteValue;

	/**
	 * スクロールリセットフラグ
	 */
	@PageScope
	public boolean scrollResetFlg;

	/**
	 * 指名無し枠数
	 */
	@PageScope
	public Integer scNotNominateCapacity;

	/**
	 * 予約メモ用会社コード
	 */
	@PageScope
	public Integer reservationMemoCompanyCd;
	/**
	 * 予約メモ用オフィスコード
	 */
	@PageScope
	public Integer reservationMemoOfficeCd;
	/**
	 * 予約メモ用予約年月日
	 */
	@PageScope
	public Timestamp reservationMemoReservationDate;
	/**
	 * 予約メモ用ユーザID
	 */
	@PageScope
	public String reservationMemoHaUserId;
	/**
	 * 予約メモテキスト
	 */
	@PageScope
	public String reservationMemoText;

	/**
	 * 契約書機能有効フラグ（画面遷移用のボタンの表示するかどうかに使用する）
	 */
	@PageScope
	public boolean contractEnableFlg;

	/**
	 * 概要書面・契約書一覧画面の検索項目 予約日（開始）
	 */
	@SubapplicationScope
	public Timestamp schReservationDateStart;
	/**
	 * 概要書面・契約書一覧画面の検索項目 予約日（終了）
	 */
	@SubapplicationScope
	public Timestamp schReservationDateEnd;

	/**
	 * ドラックした予約ボタン 担当者インデックス tantouReservationIndexに対応
	 */
	@PageScope
	public Integer onDragTantouReservationIndex;
	/**
	 * ドラックした予約ボタン 予約インデックス reservationIndexに対応
	 */
	@PageScope
	public Integer onDragReservationIndex;
	/**
	 * ドラックした予約ボタン 担当者未設定予約インデックス notSetReservationIndexに対応
	 */
	@PageScope
	public Integer onDragNotSetReservationIndex;
	/**
	 * ドラックした予約ボタン キャンセル待ち予約インデックス
	 */
	@PageScope
	public Integer onDragWaitingCancelReservationIndex;

	/**
	 * 削除するキャンセル待ち予約のインデックス
	 */
	@PageScope
	public Integer waitingCancelReservationDeleteIndex;

	/**
	 * ドラックした予約ボタン 座標(top)
	 */
	@PageScope
	public Float onDragPositionTop;
	/**
	 * ドラックした予約ボタン 座標(left)
	 */
	@PageScope
	public Float onDragPositionLeft;

	/**
	 * trueでメイン担当の移動不可メッセージ表示
	 */
	@PageScope
	public boolean msgPost00808UpdateDorg3;

	/**
	 * 予約の会社コード ドラッグ開始ajax
	 */
	@PageScope
	public Integer ajaxCompanyCd;

	/**
	 * 予約の店舗コード ドラッグ開始ajax
	 */
	@PageScope
	public Integer ajaxOfficeCd;

	/**
	 * 予約の端末ID ドラッグ開始ajax
	 */
	@PageScope
	public String ajaxTermId;

	/**
	 * 予約の予約コード ドラッグ開始ajax
	 */
	@PageScope
	public Long ajaxReservationCd;

	/**
	 * 予約をドロップした位置の時間枠のid属性（WEB予約枠か否かの判断で使用）
	 */
	@PageScope
	public String dropTimeFrameId;

	/**
	 * ドラッグを無効 過去担当者の予約
	 */
	@PageScope
	public boolean invalidDragFlg;

	/**
	 * 店舗休日
	 */
	@PageScope
	public boolean tenpoHolidayFlg;

	/**
	 * true Eサロン
	 */
	@PageScope
	public boolean isCustomizeESALON = false;

	/**
	 * 店員休日 Dao
	 */
	public transient HaUserHolidayTimeDao haUserHolidayTimeDao;
	/**
	 * 店員休日時間dto
	 */
	@SubapplicationScope
	public HaUserHolidayTimeDto targetDto;

	/**
	 * 選択した日付
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp weekDate;

	/**
	 * 選択した日付
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Date wDate;

	/**
	 * tochar フォーマット文字列 年月日
	 */
	public static final String FORMAT_YYYYMMDD = "yyyy/MM/dd";
	/**
	 * 終了時間操作不可（開始時間+サービス時間=終了時間で連動して動く）
	 */
	@PageScope
	public boolean endTimeBlock;

	/**
	 * 定員休日時間dao
	 */
	public transient HaUserHolidayTimeDao holidayTimeDao;

	/**
	 * 予約詳細で更新された予約開始時間(hh:mm)
	 */
	@PageScope
	public String update_reservationStartTime;

	@PageScope
	public List<WaitingCancelReservationDto> waitingCancelReservationItems;

	@PageScope
	public Integer waitingCancelReservationIndex;

	/** ドラッグエリアの上端 */
	@PageScope
	public Integer dragAreaTop;

	/** ドラッグエリアの左端 */
	@PageScope
	public Integer dragAreaLeft;

	/** ドラッグエリアの幅 */
	@PageScope
	public Integer dragAreaWidth;

	/**
	 * カルテ帯表示カスタマイズフラグ
	 */
	@PageScope
	public boolean customizeOpkartedispFlag;

	/**
	 * Mリハ予約メモカスタマイズフラグ
	 */
	@SubapplicationScope
	public boolean mrihaRsvMemoCustomizeFlg;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma028_hmma02800";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02800Logic hmma02800Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if (!this.isTenpo()) {
			throw new SRuntimeException("Wapp0015");
		}

		// 日付が設定されていない場合設定
		if (this.openDate == null) {
			this.openDate = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR");
		}

		// 日付が設定されていない場合設定
		if (this.weekDate == null) {
			this.openDate = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR");
		}
		// Eサロン
		this.isCustomizeESALON = hmCommonLogic.isCustomizeESALON(this.getHansokuUserDto().getCompanyCd());

		//カルテ帯表示カスタマイズフラグ設定
		String reservationCustomizeOpkartedisp =
				this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.RESERVATION_CUSTOMIZE_OPKARTEDISP);
		this.customizeOpkartedispFlag = HmConst.PARAM_ON.equals(reservationCustomizeOpkartedisp);

		// 店舗グループセット
		this.initTenpoGroup(false);

		// 予約表の表示形式
		this.masterViewKbn = this.hmma02800Logic.selectReservationViewKbn(this.getHansokuUserDto().getCompanyCd(),
				this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)));
		this.viewKbn = this.masterViewKbn;

		// 予約確認表作成
		this.createReservationTable(true, true);

		// スクロールリセットフラグオン
		this.scrollResetFlg = true;
		// ウィンドウの縦スクロール値初期化
		if(this.scrollWindowTop == null){
			this.scrollWindowTop = BigDecimal.ZERO;
		}
		// 予約の横スクロール値初期化
		this.scrollReserveNoteValue = 0;

		// 契約書機能有効フラグ
		this.contractEnableFlg = this.hmma02800Logic.isContractEnableFlg(this.getHansokuUserDto().getCompanyCd());

		// 終了時間操作不可（開始時間+サービス時間=終了時間で連動して動く）
		this.endTimeBlock = GrStr.compareString(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(),
				null, "resevation.endtime.block"), HmConst.HM_CUSTOMIZE_ON);

		// #2825 ryu_noguchi add
		this.mailSendflg = this.hmma02800Logic.getReservationMailSend(this.hansokuUserDto.getCompanyCd(), this.officeCd);

		//Mリハ予約メモカスタマイズフラグ取得
		this.mrihaRsvMemoCustomizeFlg = this.hmCommonLogic.isMrihaRsvMemoCustomize(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return
	 */
	public Class<?> prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// 店舗登録なしの時対応
		if (!this.isTenpo()) {
			return null;
		}

			// パラメータ初期化
			this.initParam();

			// 店舗グループ名設定
			this.setTenpoGroupName();

		// 予約メモ設定
		this.reservationMemoCompanyCd = this.getHansokuUserDto().getCompanyCd();
		this.reservationMemoOfficeCd = this.tenpoGroupLogic
				.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		this.reservationMemoReservationDate = this.openDate;
		this.reservationMemoHaUserId = this.getHansokuUserDto().getHaUserId();
		ReservationMemoDto rMemo = this.hmma02800Logic.selectReservationMemo(this.reservationMemoCompanyCd,
				this.reservationMemoOfficeCd, this.reservationMemoReservationDate);
		if (rMemo != null) {
			this.reservationMemoText = rMemo.getMemoText();
		} else {
			this.reservationMemoText = null;
		}

		if (!GrStr.isBlank(this.ctiTelNo)) {
			if (GrStr.isBlank(this.ctiKokyakuCd)) {
				this.ctiMessage = String.format("電話番号[%s]より着信あり　顧客マスタ該当なし", this.ctiTelNo);
			} else {
				String[] kokyakuCdList = this.ctiKokyakuCd.split(",");
				if (kokyakuCdList.length > 1) {
					this.ctiMessage = String.format("電話番号[%s]より着信あり　顧客マスタ複数該当あり", this.ctiTelNo);
				} else {
					KokyakuDto kokyakuDto = this.hmma02800Logic.kokyakuDao.selectByCompanyKokyaku(
							this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(kokyakuCdList[0]));
					if (kokyakuDto != null) {
						this.ctiMessage = String.format("電話番号[%s]より着信あり　%s 様", this.ctiTelNo, kokyakuDto.getKyaName());
					} else {
						this.ctiMessage = String.format("電話番号[%s]より着信あり　顧客コード[%s] 様", this.ctiTelNo, kokyakuCdList[0]);
					}
				}
			}
		} else {
			this.ctiMessage = null;
		}

		// 店舗休日
		// 選択中の単独店舗グループコードから店舗コード取得
		Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		HolidayDto holidayDto = this.hmma02800Logic.getHolidayDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
				this.openDate);
		if (holidayDto != null) {
			this.tenpoHolidayFlg = true;
		} else {
			this.tenpoHolidayFlg = false;
		}

		boolean aaa = this.mrihaRsvMemoCustomizeFlg;

		return null;
	}

	/**
	 * スタッフ別VIEW スタッフ選択
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<?> doChoiceHaUserId() throws Exception {

		// 予約確認表作成
		this.createReservationTable(true, false);
		return null;
	}

	/**
	 * スタッフ別VIEW 前ボタン
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<?> doStaffViewPrevDate() throws Exception {
		return this.dayPrevNext(-Hmma02800Logic.STAFF_VIEW_DISP_DAYS);
	}

	/**
	 * スタッフ別VIEW 後ボタン
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<?> doStaffViewNextDate() throws Exception {
		return this.dayPrevNext(Hmma02800Logic.STAFF_VIEW_DISP_DAYS);
	}

	/**
	 * スタッフ別VIEW 表示日付前後ボタン押下
	 */
	private Class<?> dayPrevNext(int days) throws Exception {

		this.openDate = GrDate.addDate(this.openDate, days);

		// 予約確認表作成
		this.createReservationTable(true, false);
		return null;
	}

	/**
	 * 予約表作成
	 *
	 * @throws Exception
	 */
	private void createReservationTable(boolean isUpdateReservation, boolean isUpdateWaitingCancelReservation) throws Exception {

		// 選択中の単独店舗グループコードから店舗コード取得
		Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		ReservationStartEndTimeDto staEndTime = null;

		// 時間一覧取得
		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.masterViewKbn)) {
			// 期間内の最小開始時間、最大終了時間
			this.timelyItems = this.hmma02800Logic.selectStaffViewTimely(this.getHansokuUserDto().getCompanyCd(),
					schOfficeCd, this.openDate);
		} else {
			this.timelyItems = this.hmma02800Logic.selectTimely(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.openDate);
		}

		// 表示開始終了時間設定
		staEndTime = this.hmma02800Logic.getStartEndTime(this.timelyItems);
		this.startTime = staEndTime.getStartTime();
		this.endTime = staEndTime.getEndTime();

		// 担当者DTO
		// スタッフ別VIEWでの選択スタッフ
		HansokuUserExpReservationDto choiceHansokuUserDto = null;
		// 日ごと未設定の対応可能人数
		HashMap<Integer, Integer> scNotNominateCapacityMap = null;

		if (isUpdateReservation) {
			// スタッフ別VIEWのタブ
			if (this.hmma02800Logic.isStaffView(this.masterViewKbn)) {

				// 日ごと未設定の対応可能人数
				scNotNominateCapacityMap = this.hmma02800Logic
						.getScNotNominateCapacityMap(this.getHansokuUserDto().getCompanyCd(), schOfficeCd, this.openDate);
				boolean scNotNominateCapacityMapFlg = false;
				if (scNotNominateCapacityMap != null) {
					scNotNominateCapacityMapFlg = true;
				}

				// スタッフ選択用リスト
				this.choiceHaUserIdItems = null;
				this.choiceHaUserIdItems = new ArrayList<FormListDto>();

				List<HansokuUserExpReservationDto> staffList = this.hmma02800Logic.selectHansokuHelpReservationStaffList(
						this.getHansokuUserDto().getCompanyCd(), schOfficeCd, this.openDate,
						this.timelyItems.get(0).getTimely(), this.masterViewKbn, scNotNominateCapacityMapFlg);

				// 未設定のユーザIDに-1いれとく
				for (HansokuUserExpReservationDto hansokuUserExpReservationDto : staffList) {
					if (hansokuUserExpReservationDto.getHaUserId() == null) {
						hansokuUserExpReservationDto.setHaUserId(STAFF_VIEW_NO_SELECT_STAFF_ID);
						break;
					}
				}
				// スタッフ選択リストに保持
				for (HansokuUserExpReservationDto hansokuUserExpReservationDto : staffList) {
					this.choiceHaUserIdItems.add(new FormListDto(
							this.hmma02800Logic.getNameShort(hansokuUserExpReservationDto.getHaUserName(),
									hansokuUserExpReservationDto.getHaUserNameShort()),
							hansokuUserExpReservationDto.getHaUserId()));
				}

				// スタッフタブが2つ以上あれば、「全体」タブを追加
				if (this.choiceHaUserIdItems.size() > 1) {
					// 全体予約
					this.choiceHaUserIdItems.add(0, new FormListDto("全体", STAFF_VIEW_NORMAL_VIEW_USER_ID));
					HansokuUserExpReservationDto allReservationDto = new HansokuUserExpReservationDto();
					allReservationDto.setHaUserId(STAFF_VIEW_NORMAL_VIEW_USER_ID);
					staffList.add(0, allReservationDto);
				}

				if (this.choiceHaUserIdItems.size() == 0) {
					this.choiceHaUserId = STAFF_VIEW_NO_SELECT_STAFF_ID_DUMMY;
				}

				// 選択スタッフ
				if (this.choiceHaUserId == null) {
					if (staffList.size() > 0) {
						choiceHansokuUserDto = staffList.get(0);
					}
				} else {
					boolean existsFlg = false;
					for (HansokuUserExpReservationDto hansokuUserExpReservationDto : staffList) {
						if (GrStr.compareString(hansokuUserExpReservationDto.getHaUserId(), this.choiceHaUserId)) {
							choiceHansokuUserDto = hansokuUserExpReservationDto;
							existsFlg = true;
							break;
						}
					}
					if (!existsFlg) {
						// スタッフのリストに含まれて居なければ、リストの先頭
						if (staffList.size() > 0) {
							choiceHansokuUserDto = null;
							choiceHansokuUserDto = staffList.get(0);
						}
					}
				}

				// 「全体」を選択
				if (choiceHansokuUserDto == null
						|| STAFF_VIEW_NORMAL_VIEW_USER_ID.equals(choiceHansokuUserDto.getHaUserId())) {
					// 標準VIEW
					this.viewKbn = Hmma02800Logic.NORMAL_VIEW;
				} else {
					// スタッフ別VIEW
					this.viewKbn = Hmma02800Logic.STAFF_VIEW;
				}

			} else if (this.hmma02800Logic.isGoodsSectionView(this.masterViewKbn)) {
				// 商品部門別VIEWのタブ

				// 部門選択用のリスト
				this.choiceGoodsSectionCdItems = null;
				this.choiceGoodsSectionCdItems = new ArrayList<FormListDto>();

				// 全体予約
				this.choiceGoodsSectionCdItems.add(new FormListDto("全体", GOODS_SECTION_VIEW_NORMAL_VIEW_SECTION_CD));

				// 未設定の対応可能人数
				int scNotNominateCapacity = this.hmma02800Logic
						.getScNotNominateCapacity(this.getHansokuUserDto().getCompanyCd(), schOfficeCd, this.openDate);
				boolean scNotNominateCapacityMapFlg = false;
				if (scNotNominateCapacity > 0) {
					scNotNominateCapacityMapFlg = true;
				}

				// 当日スタッフ
				List<String> userIdList = new ArrayList<String>();
				List<HansokuUserExpReservationDto> staffList = this.hmma02800Logic.selectHansokuHelpReservationStaffList(
						this.getHansokuUserDto().getCompanyCd(), schOfficeCd, this.openDate,
						this.timelyItems.get(0).getTimely(), this.masterViewKbn, scNotNominateCapacityMapFlg);
				for (HansokuUserExpReservationDto hansokuUserExpReservationDto : staffList) {
					userIdList.add(hansokuUserExpReservationDto.getHaUserId());
				}

				// 「部門全体」で設定されたスタッフ数
				int cnt = this.hmma02800Logic.getCountAllSectionAttache(this.getHansokuUserDto().getCompanyCd(),
						userIdList);
				if (cnt > 0) {
					// 全商品部門
					this.choiceGoodsSectionCdItems.addAll(
							this.hmma02800Logic.getGoodsSectionFormListDto(this.getHansokuUserDto().getCompanyCd()));
				} else {
					// スタッフと紐付く商品部門
					this.choiceGoodsSectionCdItems.addAll(this.hmma02800Logic
							.getGoodsSectionByStaffFormListDto(this.getHansokuUserDto().getCompanyCd(), userIdList));
				}

				// 選択商品部門
				if (this.choiceGoodsSectionCd == null) {
					if (this.choiceGoodsSectionCdItems.size() > 0) {
						this.choiceGoodsSectionCd = this.choiceGoodsSectionCdItems.get(0).getValue();
					}
				}

				// 「全体」を選択
				if (this.choiceGoodsSectionCd == null
						|| GOODS_SECTION_VIEW_NORMAL_VIEW_SECTION_CD.equals(this.choiceGoodsSectionCd)) {
					// 標準VIEW
					this.viewKbn = Hmma02800Logic.NORMAL_VIEW;
				} else {
					// 商品部門別VIEW
					this.viewKbn = Hmma02800Logic.GOODS_SECTION_VIEW;
				}
			}

			// 時間一覧取得
			// スタッフ別VIEW
			if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
				// 期間内の最小開始時間、最大終了時間
				this.timelyItems = this.hmma02800Logic.selectStaffViewTimely(this.getHansokuUserDto().getCompanyCd(),
						schOfficeCd, this.openDate);
			} else {
				this.timelyItems = this.hmma02800Logic.selectTimely(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
						this.openDate);
			}

			// 表示開始終了時間設定
			staEndTime = this.hmma02800Logic.getStartEndTime(this.timelyItems);
			this.startTime = staEndTime.getStartTime();
			this.endTime = staEndTime.getEndTime();

			// スタッフと紐付く予約の取得
			// スタッフ別VIEW
			if (this.hmma02800Logic.isStaffView(this.viewKbn)) {

				this.tantouReservationItems = null;
				if (choiceHansokuUserDto != null) {

					// 未設定
					if (STAFF_VIEW_NO_SELECT_STAFF_ID.equals(choiceHansokuUserDto.getHaUserId())) {
						choiceHansokuUserDto.setHaUserId(null);
					}

					// 日付ごとの予約一覧を取得
					// this.tantouReservationItemsを日付のリストとして使う
					this.tantouReservationItems = this.hmma02800Logic.selectStaffViewTantouReservation(
							this.getHansokuUserDto().getCompanyCd(), schOfficeCd, this.openDate,
							this.timelyItems.get(0).getTimely(), this.viewKbn, scNotNominateCapacityMap,
							choiceHansokuUserDto, this.isCustomizeESALON);

				} else {
					this.tantouReservationItems = new ArrayList<HansokuUserExpReservationDto>();
				}

				// 未設定枠非表示
				// ※スタッフ別VIEWでは、notSetReservationItemsを使わない。未設定の予約でもtantouReservationItemsを使う
				this.notSetReservationItems = null;
				this.scNotNominateCapacity = 0;

				// 商品部門コードは必須なのでダミーで-9入れとく
				this.choiceGoodsSectionCd = GOODS_SECTION_VIEW_NORMAL_VIEW_SECTION_CD_DUMMY;

			} else if (this.hmma02800Logic.isGoodsSectionView(this.viewKbn)) {
				// 商品部門別VIEW

				// 選択商品部門に紐付くスタッフを取得
				List<HansokuUserDto> hansokuUserDtoList = this.hmma02800Logic.getGoodsSectionStaff(
						this.getHansokuUserDto().getCompanyCd(), schOfficeCd, Integer.parseInt(this.choiceGoodsSectionCd));

				List<String> userIdList = new ArrayList<String>();
				for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {
					userIdList.add(hansokuUserDto.getHaUserId());
				}

				// スタッフの予約
				// 指名無しの予約なら商品部門が一致する予約
				this.standardAndGoodsSectionView(schOfficeCd, Integer.parseInt(this.choiceGoodsSectionCd),
						this.isCustomizeESALON);

				// 指名無しの予約が含まれない
				if (this.notSetReservationItems == null || this.notSetReservationItems.size() == 0) {
					// 未設定枠非表示
					this.notSetReservationItems = null;
					this.scNotNominateCapacity = 0;
				}

				// 商品部門スタッフ以外を外す
				Iterator<HansokuUserExpReservationDto> itr = this.tantouReservationItems.iterator();
				while (itr.hasNext()) {

					HansokuUserExpReservationDto hansokuUserExpReservationDto = itr.next();

					boolean existFlg = false;
					for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {
						if (GrStr.compareString(hansokuUserDto.getHaUserId(), hansokuUserExpReservationDto.getHaUserId())) {
							existFlg = true;
							break;
						}
					}
					if (!existFlg) {
						itr.remove();
					}
				}

				// スタッフIDは必須なのでダミーで-9入れとく
				this.choiceHaUserId = STAFF_VIEW_NO_SELECT_STAFF_ID_DUMMY;

			} else {
				// 標準VIEW
				this.standardAndGoodsSectionView(schOfficeCd, null, this.isCustomizeESALON);

				// スタッフ別VIEW以外
				if (!this.hmma02800Logic.isStaffView(this.masterViewKbn)) {
					// スタッフIDは必須なのでダミーで-9入れとく
					this.choiceHaUserId = STAFF_VIEW_NO_SELECT_STAFF_ID_DUMMY;
				}
				// 商品部門別VIEW以外
				if (!this.hmma02800Logic.isGoodsSectionView(this.masterViewKbn)) {
					// 商品部門コードは必須なのでダミーで-9入れとく
					this.choiceGoodsSectionCd = GOODS_SECTION_VIEW_NORMAL_VIEW_SECTION_CD_DUMMY;
				}
			}
		}

		// キャンセル待ちデータの取得
		if (isCustomizeRinx() && isUpdateWaitingCancelReservation) {
			// キャンセル待ち予約を取得する
			this.waitingCancelReservationItems = this.hmma02800Logic.selectWaitingCancelReservationList(this.getHansokuUserDto().getCompanyCd(), schOfficeCd);
		}
	}

	/**
	 * 標準VIEW、または商品部門VIEWで[全体]タブが選択されてるときの予約表示
	 *
	 * @param schOfficeCd
	 *            選択店舗
	 * @param schSectionCd
	 *            商品部門コード
	 * @param refDiscountFlg
	 *            true 売上で登録された割引を参照する（Eサロン用）
	 * @throws Exception
	 */
	private void standardAndGoodsSectionView(Integer schOfficeCd, Integer schSectionCd, boolean refDiscountFlg)
			throws Exception {

		// 販促ユーザリストとその予約を取得
		this.tantouReservationItems = this.hmma02800Logic.selectTantouReservation(
				this.getHansokuUserDto().getCompanyCd(), schOfficeCd, this.openDate,
				this.timelyItems.get(0).getTimely(), this.viewKbn, schSectionCd, refDiscountFlg, this.customizeOpkartedispFlag, this.mrihaRsvMemoCustomizeFlg);

		// 未設定予約を取得
		this.notSetReservationItems = this.hmma02800Logic.selectNotSetReservation(
				this.getHansokuUserDto().getCompanyCd(), schOfficeCd, this.openDate,
				this.timelyItems.get(0).getTimely(), schSectionCd, refDiscountFlg, this.customizeOpkartedispFlag, this.mrihaRsvMemoCustomizeFlg);

		// 指名無し枠数を取得
		this.scNotNominateCapacity = this.hmma02800Logic
				.getScNotNominateCapacity(this.getHansokuUserDto().getCompanyCd(), schOfficeCd, this.openDate);

		// 未設定予約リミット設定
		this.notSetReservationLines = 0;
		for (ReservationDto reDto : this.notSetReservationItems) {
			if (reDto.getDispLine() != null && notSetReservationLines < reDto.getDispLine() + 1) {
				notSetReservationLines = reDto.getDispLine() + 1;
			}
			// if(reDto.isTentativeFlg()) notSetReservationLines++;
		}
		if (this.notSetReservationLines < this.scNotNominateCapacity) {
			this.notSetReservationLines = this.scNotNominateCapacity;
		}
	}

	/**
	 * 表作成ボタン（非表示、日付変更時押される）
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<?> doCreate() throws Exception {

		// 予約確認表作成
		this.createReservationTable(true, true);

		this.ctiTelNo = null;
		this.ctiKokyakuCd = null;

		return null;

	}

	/**
	 * 店舗の変更
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<?> doChangeTenpo() throws Exception {

		// 予約表の表示形式
		this.masterViewKbn = this.hmma02800Logic.selectReservationViewKbn(this.getHansokuUserDto().getCompanyCd(),
				this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)));
		this.viewKbn = this.masterViewKbn;

		// リスト、選択項目のクリア
		this.choiceHaUserIdItems = null;
		this.choiceHaUserId = null;
		this.choiceGoodsSectionCdItems = null;
		this.choiceGoodsSectionCd = null;

		return doCreate();
	}

	/**
	 * hpb予約同期エラーのエラー通知画面
	 *
	 * @return
	 */
	public Class<?> doHmma02830() {
		this.schReservationDateStart = this.openDate;
		this.schReservationDateEnd = this.openDate;
		return Hmma02830Page.class;
	}

	/**
	 * HPB予約同期エラーのエラー通知画面遷移ボタン
	 *
	 * @return
	 */
	public Class<?> doHmma02808() {
		this.schReservationDateStart = this.openDate;
		this.schReservationDateEnd = this.openDate;
		return Hmma02808Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {
		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 店舗切り替えボタン表示可否
	 *
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup() {

		if (!HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn)) {
			// 表示
			return true;
		} else {
			// 非表示
			return false;
		}

	}

	/**
	 * 選択した日付の月
	 *
	 * @return
	 */
	public String getopenDateMonth() {
		return GrDate.timestampToStr(this.openDate, "M");

	}

	/**
	 * 選択した日付の日
	 *
	 * @return
	 */
	public String getopenDateDay() {
		return GrDate.timestampToStr(this.openDate, "d");
	}

	/**
	 * 選択した日付の曜日
	 */
	public String getopenDateWeek() {
		return GrDate.getDayOfWeek(this.openDate);
	}

	/**
	 * 今日の日付を[M月d日(曜)]の形にする
	 *
	 * @return
	 */
	public String gettoday() {
		// 今日の日付を取得
		Timestamp todayTs = GrDate.getSysTimestamp();
		// 曜日設定
		String week = GrDate.getDayOfWeek(todayTs);
		return GrDate.timestampToStr(todayTs, "M月d日") + "(" + week + ")";
	}

	/**
	 * 選択した日が今日
	 *
	 * @return
	 */
	public boolean isSelectToday() {
		return GrDate.timestampToStr(this.openDate, HmConst.FORMAT_YYYYMMDD)
				.equals(GrDate.timestampToStr(GrDate.getSysTimestamp(), HmConst.FORMAT_YYYYMMDD));
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ */
	/*----------------------------------------------*/

	/**
	 * 表の高さ
	 */
	private Integer containerHeight() {

		// 表上部の時刻とスクロールバー
		Integer height = 26;
		// 担当者未設定行の高さ
		if (this.isScNotNominateCapacityFlg()) {
			height = height + (TIME_LINE_HEIGHT * this.notSetReservationLines);
		}
		// 担当者ごとの高さ
		for (HansokuUserExpReservationDto hurDto : tantouReservationItems) {
			Integer capacity = hurDto.getRsvDspLines();
			height = height + (TIME_LINE_HEIGHT * capacity);
		}

		return height;
	}

	/**
	 * 表の高さ
	 *
	 * @return
	 */
	public String getreserveContainerStyle() {
		// 表上部の時刻とスクロールバー
		Integer height = this.containerHeight();
		return "height:" + height.toString() + "px;";
	}

	/**
	 * 表の高さ 予約ボタンのドラッグエリア 表の高さから時間の高さを引く
	 *
	 * @return
	 */
	public String getdragAreaStyle() {
		// 表上部の時刻とスクロールバー
		Integer height = this.containerHeight();
		height -= 26;
		return "height:" + height.toString() + "px;";
	}

	/**
	 * スクロール部分の横幅
	 *
	 * @return
	 */
	public String getreserveNoteStyle() {
		Integer width = this.timelyItems.size() * TIME_LINE_WIDTH + 1;
		Integer left = 0;
		return "width:" + width + "px;left:" + left + "px;";
	}

	/**
	 * スクロール部分の横幅
	 *
	 * @return
	 */
	public String gettimeBarModStyle() {
		Integer width = this.timelyItems.size() * TIME_LINE_WIDTH + 1;
		Integer left = 0;
		return "width:" + width + "px;left:" + left + "px;";
	}

	/**
	 * 時間の画像設定
	 *
	 * @return
	 */
	public String gettimelyImg1Src() {
		String time = GrDate.timestampToStr(this.timelyItems.get(this.timelyIndex).getTimely(), "HH");
		if (time.equals("00"))
			time = "24";
		return "../../../img/hmma028/timeline/bg_timeline" + time + ".png";
	}

	/**
	 * 時間の画像設定
	 *
	 * @return
	 */
	public String gettimelyImg2Src() {
		String time = GrDate.timestampToStr(this.timelyItems.get(this.timelyIndex).getTimely(), "HH");
		if (time.equals("00"))
			time = "24";
		return "../../../img/hmma028/timeline/bg_timeline" + time + ".png";
	}

	/**
	 * 担当者の予約 name属性
	 *
	 * @return
	 */
	public String getreservationName() {

		ReservationDto reservationDto = this.tantouReservationItems.get(this.tantouReservationIndex)
				.getReservationItems().get(this.reservationIndex);

		return "tantouReservationItems:" + this.tantouReservationIndex + ":reservationItems:" + this.reservationIndex
				+ ":(" + reservationDto.getCompanyCd() + ":" + reservationDto.getOfficeCd() + ":"
				+ reservationDto.getTermId() + ":" + reservationDto.getReservationCd() + ")";
	}

	/**
	 * 担当者の予約のStyle設定（表示場所、横サイズ設定）
	 *
	 * @return
	 */
	public String getreservationStyle() {

		// 該当予約を取得
		ReservationDto rDto = this.reservationItems.get(this.reservationIndex);
		// 表示ライン未設定は表示しない
		if (rDto.getDispLine() == null)
			return "display:none;";
		// 横サイズ（予約時間）
		Integer width = Double.valueOf(rDto.getReservationMinute().doubleValue() * H_RATE).intValue() - 8;

		// ドラッグ時の予約チェックでalertが出ている場合は、ドラッグされた位置で表示
		if (this.onDragTantouReservationIndex != null
				&& this.tantouReservationIndex.equals(this.onDragTantouReservationIndex)
				&& this.onDragReservationIndex != null && this.reservationIndex.equals(this.onDragReservationIndex)
				&& this.onDragPositionTop != null && this.onDragPositionLeft != null) {

			return "top:" + this.onDragPositionTop + "px;left:" + this.onDragPositionLeft + "px;width:" + width + "px;";

		} else {
			// 縦配置（表示ライン）
			Integer top = TIME_LINE_HEIGHT * rDto.getDispLine();
			// 縦配置（予約開始時間）
			Integer left = Double.valueOf(rDto.getRelativeStartMinute().doubleValue() * H_RATE).intValue();

			return "top:" + top + "px;left:" + left + "px;width:" + width + "px;";
		}
	}

	/**
	 * 担当者の予約のClass設定（予約部分の色）
	 *
	 * @return
	 */
	public String getreservationStyleClass() {
		String ret = "reserveBox ";

		// 該当予約を取得
		ReservationDto rDto = this.reservationItems.get(this.reservationIndex);

		// ドラッグ可
		ret += draggableClass(rDto);

		// 会計済みの場合
		if (rDto.isCompletedFlag()) {
			ret += "cuted";
			return ret;
		}

		// キャンセル
		if (rDto.isCancelFlag()) {
			ret += "cancel";
			return ret;
		}

		// 仮予約 または LiveMembersの場合
		if (rDto.isTentativeFlg() || !rDto.isManagerRegFlg()) {
			ret += "tentative";
			return ret;
		}

		// 新規顧客の場合
		if (rDto.getKviVisitCount() == null || rDto.getKviVisitCount() == 0)
			ret += "newcustomer";
		// 上記以外の場合
		else
			ret += "normal";

		return ret;
	}

	/**
	 * ドラッグ可スタイル名
	 *
	 * @param rDto
	 * @return
	 */
	private String draggableClass(ReservationDto rDto) {

		// 会計済み、仮予約ならドラッグ不可
		if (rDto.isCompletedFlag() || rDto.isTentativeFlg()) {
			return "";
		} else {
			return "draggableClass092ejf2 ";
		}
	}

	/**
	 * 担当者未設定予約 name属性
	 *
	 * @return
	 */
	public String getnotSetReservationName() {
		return "notSetReservationItems:" + this.notSetReservationIndex;
	}

	/**
	 * 担当者未設定予約のStyle設定（表示場所、縦サイズ設定）
	 *
	 * @return
	 */
	public String getnotSetReservationStyle() {

		// 該当予約を取得
		ReservationDto reDto = this.notSetReservationItems.get(this.notSetReservationIndex);
		// 表示ライン未設定は表示しない
		if (reDto.getDispLine() == null)
			return "display:none;";
		// 横サイズ（予約時間）
		Integer width = Double.valueOf(reDto.getReservationMinute().doubleValue() * H_RATE).intValue() - 8;

		// ドラッグ時の予約チェックでalertが出ている場合は、ドラッグされた位置で表示
		if (this.onDragNotSetReservationIndex != null
				&& this.notSetReservationIndex.equals(this.onDragNotSetReservationIndex)
				&& this.onDragPositionTop != null && this.onDragPositionLeft != null) {

			return "top:" + this.onDragPositionTop + "px;left:" + this.onDragPositionLeft + "px;width:" + width + "px;";

		} else {
			// 縦配置（表示ライン）
			Integer top = TIME_LINE_HEIGHT * reDto.getDispLine();
			// 縦配置（予約開始時間）
			Integer left = Double.valueOf(reDto.getRelativeStartMinute().doubleValue() * H_RATE).intValue();

			return "top:" + top + "px;left:" + left + "px;width:" + width + "px;";
		}
	}

	/**
	 * 担当者未設定予約のClass設定（予約部分の色）
	 *
	 * @return
	 */
	public String getnotSetReservationStyleClass() {

		String ret = "reserveBox ";

		// 該当予約を取得
		ReservationDto rDto = this.notSetReservationItems.get(this.notSetReservationIndex);

		// ドラッグ可
		ret += draggableClass(rDto);

		// キャンセル
		if (rDto.isCancelFlag()) {
			ret += "cancel";
			return ret;
		}

		// 仮予約 または LiveMembersの場合
		if (rDto.isTentativeFlg() || !rDto.isManagerRegFlg()) {
			ret += "tentative";
			return ret;
		}

		// 会計済みの場合
		if (rDto.isCompletedFlag())
			ret += "cuted";
		// 新規顧客の場合
		else if (rDto.getKviVisitCount() == null || rDto.getKviVisitCount() == 0)
			ret += "newcustomer";
		// 上記以外の場合
		else
			ret += "normal";

		return ret;
	}

	/**
	 * 未設定行の担当者名部分の高さ設定
	 *
	 * @return
	 */
	public String getmisetteiReservationTantouColumnStyle() {
		Integer height = this.notSetReservationLines * TIME_LINE_HEIGHT - 1;
		return "height:" + height + "px;";
	}

	/**
	 * 時間(xx:00)高さ設定
	 *
	 * @return
	 */
	public String getmisetteiTimelyJustSelectStyle() {
		Integer height = this.notSetReservationLines * TIME_LINE_HEIGHT - 1;
		return "height:" + height + "px;";
	}

	/**
	 * 時間(xx:30)高さ設定
	 *
	 * @return
	 */
	public String getmisetteiTimelyHalfSelectStyle() {
		Integer height = this.notSetReservationLines * TIME_LINE_HEIGHT - 1;
		return "height:" + height + "px;";
	}

	/**
	 * 時間(xx:00)onclick設定
	 *
	 * @return
	 */
	public String getmisetteiTimelyJustSelectOnclick() {

		// 指名無し枠数「0」は選択不可
		if (this.scNotNominateCapacity == 0)
			return "";

		// 過去の担当者は選択不可
		if (this.tantouReservationIndex != null
				&& this.tantouReservationItems.get(this.tantouReservationIndex).isKakoTantouFlg())
			return "";

		// 選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		// 担当者IDを設定
		String tantouId = this.tantouReservationIndex == null ? ""
				: this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId();
		// 担当者名を設定
		String tantouName = this.tantouReservationIndex == null ? "未設定"
				: this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserName();

		// 選択日付を設定
		String date = null;
		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			date = GrDate.timestampToStr(
					this.tantouReservationItems.get(this.tantouReservationIndex).getReservationDate(),
					HmConst.FORMAT_YYYYMMDD);
		} else {
			date = GrDate.timestampToStr(this.openDate, HmConst.FORMAT_YYYYMMDD);
		}

		// 選択時間を設定
		String timely = GrDate.timestampToStr(this.timelyItems.get(this.timelyIndex).getTimely(), "HH");
		// 会員選択ダイアログを開く
		return "openKaiinDialog('" + Hmma02800Page.RESERVATION_DIALOG_KBN_NEW + "'," + officeCd + ",'" + tantouId
				+ "','" + tantouName + "','" + date + "','" + timely + ":00', '"
				+ Hmma02800Page.RESERVATION_FRAME_KBN_MANAGER + "');";
	}

	/**
	 * 時間(xx:30)onclick設定
	 *
	 * @return
	 */
	public String getmisetteiTimelyHalfSelectOnclick() {

		// 指名無し枠数「0」は選択不可
		if (this.scNotNominateCapacity == 0)
			return "";

		// 過去の担当者は選択不可
		if (this.tantouReservationIndex != null
				&& this.tantouReservationItems.get(this.tantouReservationIndex).isKakoTantouFlg())
			return "";

		// 選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		// 担当者IDを設定
		String tantouId = this.tantouReservationIndex == null ? ""
				: this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId();
		// 担当者名を設定
		String tantouName = this.tantouReservationIndex == null ? "未設定"
				: this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserName();

		// 選択日付を設定
		String date = null;
		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			date = GrDate.timestampToStr(
					this.tantouReservationItems.get(this.tantouReservationIndex).getReservationDate(),
					HmConst.FORMAT_YYYYMMDD);
		} else {
			date = GrDate.timestampToStr(this.openDate, HmConst.FORMAT_YYYYMMDD);
		}

		// 選択時間を設定
		String timely = GrDate.timestampToStr(this.timelyItems.get(this.timelyIndex).getTimely(), "HH");
		// 会員選択ダイアログを開く
		return "openKaiinDialog('" + Hmma02800Page.RESERVATION_DIALOG_KBN_NEW + "'," + officeCd + ",'" + tantouId
				+ "','" + tantouName + "','" + date + "','" + timely + ":30', '"
				+ Hmma02800Page.RESERVATION_FRAME_KBN_MANAGER + "');";
	}

	/**
	 * 担当者名のタイトル
	 *
	 * @return
	 */
	public String gettantouReservationTantouNameCellTitle() {
		return this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserName();
	}

	/**
	 * 担当者行の担当者名部分の高さ設定
	 *
	 * @return
	 */
	public String gettantouReservationTantouColumnStyle() {
		// 予約対応可能人数を設定
		Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
		Integer height = rc * TIME_LINE_HEIGHT - 1;
		return "height:" + height + "px;";
	}

	/**
	 * スタッフTRクラス名の設定<BR>
	 * ※休日スタッフグレーダウン対応<BR>
	 *
	 * @return クラス名
	 */
	public String gettantouReservationReservationColumnClass() {
		// 休日グレーダウン対応
		if (this.tantouReservationItems.get(this.tantouReservationIndex).isImpossibleReserveDate()) {
			return "reserveCell normalReserve";
		} else {
			return "reserveCell disableReserve";
		}
	}

	/**
	 * 未設定TRクラス名の設定<BR>
	 * ※休日スタッフグレーダウン対応<BR>
	 *
	 * @return クラス名
	 */
	public String getmisetteiReservationReservationColumnClass() {
		// 休日グレーダウン対応
		if (this.tenpoHolidayFlg) {
			return "misettei disableReserve";
		} else {
			return "misettei";
		}
	}

	/**
	 * 時間(xx:00)高さ設定
	 *
	 * @return
	 */
	public String gettimelyJustSelectStyle() {
		// 予約対応可能人数を設定
		Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();

		// WEB予約可能人数を引く
		if (this.tantouReservationItems.get(this.tantouReservationIndex).getWebFrameLimit() != null) {
			rc -= this.tantouReservationItems.get(this.tantouReservationIndex).getWebFrameLimit();
		}

		Integer height = rc * TIME_LINE_HEIGHT - 1;
		return "height:" + height + "px;";
	}

	/**
	 * 時間(xx:30)高さ設定
	 *
	 * @return
	 */
	public String gettimelyHalfSelectStyle() {
		// 予約対応可能人数を設定 未設定は5
		Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();

		// WEB予約可能人数を引く
		if (this.tantouReservationItems.get(this.tantouReservationIndex).getWebFrameLimit() != null) {
			rc -= this.tantouReservationItems.get(this.tantouReservationIndex).getWebFrameLimit();
		}

		Integer height = rc * TIME_LINE_HEIGHT - 1;
		return "height:" + height + "px;";
	}

	/**
	 * 時間(xx:00)onclick設定
	 *
	 * @return
	 */
	public String gettimelyJustSelectOnclick() {

		// 営業開始前チェックエラーのalert
		String preOpenCheckAlert = preOpenCheckAlert(this.tantouReservationItems.get(this.tantouReservationIndex),
				this.timelyItems.get(this.timelyIndex), false);
		if (!GrStr.isBlank(preOpenCheckAlert)) {
			return preOpenCheckAlert;
		}

		// 過去の担当者は選択不可
		if (this.tantouReservationIndex != null
				&& this.tantouReservationItems.get(this.tantouReservationIndex).isKakoTantouFlg())
			return "";

		// 選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		// 担当者IDを設定
		String tantouId = this.tantouReservationIndex == null ? ""
				: this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId();
		// 担当者名を設定
		String tantouName = this.tantouReservationIndex == null ? "未設定"
				: this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserName();

		// 選択日付を設定
		String date = null;
		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			date = GrDate.timestampToStr(
					this.tantouReservationItems.get(this.tantouReservationIndex).getReservationDate(),
					HmConst.FORMAT_YYYYMMDD);
		} else {
			date = GrDate.timestampToStr(this.openDate, HmConst.FORMAT_YYYYMMDD);
		}

		// 選択時間を設定
		String timely = GrDate.timestampToStr(this.timelyItems.get(this.timelyIndex).getTimely(), "HH");
		// 会員選択ダイアログを開く
		return "openKaiinDialog('" + Hmma02800Page.RESERVATION_DIALOG_KBN_NEW + "'," + officeCd + ",'" + tantouId
				+ "','" + tantouName + "','" + date + "','" + timely + ":00', '"
				+ Hmma02800Page.RESERVATION_FRAME_KBN_MANAGER + "');";
	}

	/**
	 * 時間(xx:30)onclick設定
	 *
	 * @return
	 */
	public String gettimelyHalfSelectOnclick() {

		// 営業開始前チェックエラーのalert
		String preOpenCheckAlert = preOpenCheckAlert(this.tantouReservationItems.get(this.tantouReservationIndex),
				this.timelyItems.get(this.timelyIndex), true);
		if (!GrStr.isBlank(preOpenCheckAlert)) {
			return preOpenCheckAlert;
		}

		// 過去の担当者は選択不可
		if (this.tantouReservationIndex != null
				&& this.tantouReservationItems.get(this.tantouReservationIndex).isKakoTantouFlg())
			return "";

		// 選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		// 担当者IDを設定
		String tantouId = this.tantouReservationIndex == null ? ""
				: this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId();
		// 担当者名を設定
		String tantouName = this.tantouReservationIndex == null ? "未設定"
				: this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserName();

		// 選択日付を設定
		String date = null;
		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			date = GrDate.timestampToStr(
					this.tantouReservationItems.get(this.tantouReservationIndex).getReservationDate(),
					HmConst.FORMAT_YYYYMMDD);
		} else {
			date = GrDate.timestampToStr(this.openDate, HmConst.FORMAT_YYYYMMDD);
		}

		// 選択時間を設定
		String timely = GrDate.timestampToStr(this.timelyItems.get(this.timelyIndex).getTimely(), "HH");
		// 会員選択ダイアログを開く
		return "openKaiinDialog('" + Hmma02800Page.RESERVATION_DIALOG_KBN_NEW + "'," + officeCd + ",'" + tantouId
				+ "','" + tantouName + "','" + date + "','" + timely + ":30', '"
				+ Hmma02800Page.RESERVATION_FRAME_KBN_MANAGER + "');";
	}

	/**
	 * 担当者の予約onclick設定
	 *
	 * @return
	 */
	public String getReservationButtonOnclick() {

		// 該当予約を取得
		ReservationDto rDto = this.reservationItems.get(this.reservationIndex);

		// オフィスコードを設定
		Integer officeCd = this.reservationItems.get(this.reservationIndex).getOfficeCd();
		// 端末IDを設定
		String termId = this.reservationItems.get(this.reservationIndex).getTermId();
		// 予約コードを設定
		Long reservationCd = this.reservationItems.get(this.reservationIndex).getReservationCd();
		// 担当者IDを設定
		String haUserId = this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId();
		// 担当者名を設定
		String haUserName = this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserName();

		// タイムチャート上の予約枠
		boolean frameWebRegFlg = false;
		if (this.tantouReservationItems.get(this.tantouReservationIndex).getWebFrameLimit() != null) {
			if (rDto.getDispLine() != null && this.tantouReservationItems.get(this.tantouReservationIndex)
					.getWebFrameLimit() >= rDto.getDispLine() + 1) {
				frameWebRegFlg = true;
			} else {
				frameWebRegFlg = false;
			}
		}

		boolean frameMissMatch = this.tantouReservationItems.get(this.tantouReservationIndex).isFrameMissMatch();
		if (rDto.isTentativeFlg()) {
			// 選択日付を設定
			String date = GrDate.timestampToStr(rDto.getReservationDate(), HmConst.FORMAT_YYYYMMDD);
			// 選択時間を設定
			String timely = GrDate.timestampToStr(rDto.getReservationStartTime(), "HH:mm");

			// 仮予約会員選択ダイアログを開く
			return "openTentativeKaiinDialog(" + officeCd + ",'" + termId + "','" + haUserId + "','" + haUserName
					+ "', " + reservationCd + ",'" + date + "','" + timely + "')";
		} else {
			// 予約確認・編集ダイアログを開く
			return "openReservationDialog('" + Hmma02800Page.RESERVATION_DIALOG_KBN_EDIT + "'," + officeCd + ",'"
					+ termId + "'," + reservationCd + ",'" + haUserId + "','" + haUserName + "', '" + frameWebRegFlg
					+ "', '" + frameMissMatch + "');";
		}
	}

	/**
	 * 担当者未設定予約onclick設定
	 *
	 * @return
	 */
	public String getnotSetReservationButtonOnclick() {

		// 該当予約を取得
		ReservationDto rDto = this.notSetReservationItems.get(this.notSetReservationIndex);

		// オフィスコードを設定
		Integer officeCd = this.notSetReservationItems.get(this.notSetReservationIndex).getOfficeCd();
		// 端末IDを設定
		String termId = this.notSetReservationItems.get(this.notSetReservationIndex).getTermId();
		// 予約コードを設定
		Long reservationCd = this.notSetReservationItems.get(this.notSetReservationIndex).getReservationCd();
		// 担当者IDを設定
		String haUserId = "";
		// 担当者名を設定
		String haUserName = "未設定";
		if (rDto.isTentativeFlg()) {

			// 選択日付を設定
			String date = GrDate.timestampToStr(rDto.getReservationDate(), HmConst.FORMAT_YYYYMMDD);
			// 選択時間を設定
			String timely = GrDate.timestampToStr(rDto.getReservationStartTime(), "HH:mm");

			// 仮予約会員選択ダイアログを開く
			return "openTentativeKaiinDialog(" + officeCd + ",'" + termId + "','" + haUserId + "','" + haUserName
					+ "', " + reservationCd + ",'" + date + "','" + timely + "')";
		} else {
			// 予約確認・編集ダイアログを開く
			return "openReservationDialog('" + Hmma02800Page.RESERVATION_DIALOG_KBN_EDIT + "'," + officeCd + ",'"
					+ termId + "'," + reservationCd + ",'" + haUserId + "','" + haUserName + "', 'false', 'true');";
		}
	}

	/**
	 * アイコン表示エリアのスタイル(未設定)
	 *
	 * @return
	 */
	public String getNoSetWrapperStyle() {
		// 該当予約を取得
		ReservationDto rDto = this.notSetReservationItems.get(this.notSetReservationIndex);
		return getIconAreaWidth(rDto);
	}

	/**
	 * アイコンセンタリングポジションのスタイル(未設定)
	 *
	 * @return
	 */
	public String getNoSetWrapabsoluteStyle() {
		// 該当予約を取得
		ReservationDto rDto = this.notSetReservationItems.get(this.notSetReservationIndex);
		return getIconAreaWidth(rDto);
	}

	/**
	 * アイコン表示エリアのスタイル
	 *
	 * @return
	 */
	public String getWrapperStyle() {
		// 該当予約を取得
		ReservationDto rDto = this.reservationItems.get(this.reservationIndex);
		return getIconAreaWidth(rDto);
	}

	/**
	 * アイコンセンタリングポジションのスタイル
	 *
	 * @return
	 */
	public String getWrapabsoluteStyle() {
		// 該当予約を取得
		ReservationDto rDto = this.reservationItems.get(this.reservationIndex);
		return getIconAreaWidth(rDto);
	}

	/**
	 * 予約アイコンの幅をスタイルを取得する
	 *
	 * @param rDto
	 * @return
	 */
	private String getIconAreaWidth(ReservationDto rDto) {
		String width = "";
		Integer w = 15;
		Integer cnt = 0;
		if (rDto.isNominateFlg())
			cnt++;
		if (rDto.isTentativeFlg()) {
			cnt++;
		} else {
			if (!rDto.isManagerRegFlg())
				cnt++;
			if (null != rDto.getTentativeDataKbn())
				cnt++;
		}

		BigDecimal bdW = new BigDecimal(w);
		bdW = bdW.multiply(new BigDecimal(cnt));
		if (cnt > 0) {
			width = "width:" + String.valueOf(bdW.intValue()) + "px";
		}
		return width;
	}

	/**
	 * WEB予約枠の高さ設定
	 *
	 * @return
	 */
	public String gettimelyJustWebSelectStyle() {
		// WEB予約可能人数を設定
		Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getWebFrameLimit();
		Integer height_padding = 0;
		if (this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines() == rc) {
			height_padding = -1;
		}
		Integer height = rc * TIME_LINE_HEIGHT + height_padding;
		return "height:" + height + "px;";
	}

	/**
	 * WEB予約枠の高さ設定
	 *
	 * @return
	 */
	public String gettimelyHalfWebSelectStyle() {
		// WEB予約可能人数を設定
		Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getWebFrameLimit();
		Integer height_padding = 0;
		if (this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines() == rc) {
			height_padding = -1;
		}
		Integer height = rc * TIME_LINE_HEIGHT + height_padding;
		return "height:" + height + "px;";
	}

	/**
	 * WEB予約の有効
	 *
	 * @return
	 */
	public boolean isAbleWebReservation() {

		if (this.tantouReservationItems.get(this.tantouReservationIndex).getReservationCapacityWeb() != null) {

			if (this.tantouReservationItems.get(this.tantouReservationIndex).getReservationCapacityWeb() > 0) {
				return true;
			} else {
				return false;
			}
		} else {
			return false;
		}
	}

	/**
	 * WEB予約枠 時間(xx:00)onclick設定
	 *
	 * @return
	 */
	public String gettimelyJustWebSelectOnclick() {

		// 営業開始前チェックエラーのalert
		String preOpenCheckAlert = preOpenCheckAlert(this.tantouReservationItems.get(this.tantouReservationIndex),
				this.timelyItems.get(this.timelyIndex), false);
		if (!GrStr.isBlank(preOpenCheckAlert)) {
			return preOpenCheckAlert;
		}

		// 過去の担当者は選択不可
		if (this.tantouReservationIndex != null
				&& this.tantouReservationItems.get(this.tantouReservationIndex).isKakoTantouFlg())
			return "";

		// 選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		// 担当者IDを設定
		String tantouId = this.tantouReservationIndex == null ? ""
				: this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId();
		// 担当者名を設定
		String tantouName = this.tantouReservationIndex == null ? "未設定"
				: this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserName();

		// 選択日付を設定
		String date = null;
		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			date = GrDate.timestampToStr(
					this.tantouReservationItems.get(this.tantouReservationIndex).getReservationDate(),
					HmConst.FORMAT_YYYYMMDD);
		} else {
			date = GrDate.timestampToStr(this.openDate, HmConst.FORMAT_YYYYMMDD);
		}

		// 選択時間を設定
		String timely = GrDate.timestampToStr(this.timelyItems.get(this.timelyIndex).getTimely(), "HH");
		// 会員選択ダイアログを開く
		return "openKaiinDialog('" + Hmma02800Page.RESERVATION_DIALOG_KBN_NEW + "'," + officeCd + ",'" + tantouId
				+ "','" + tantouName + "','" + date + "','" + timely + ":00', '"
				+ Hmma02800Page.RESERVATION_FRAME_KBN_WEB + "');";
	}

	/**
	 * WEB予約枠 時間(xx:30)onclick設定
	 *
	 * @return
	 */
	public String gettimelyHalfWebSelectOnclick() {

		// 営業開始前チェックエラーのalert
		String preOpenCheckAlert = preOpenCheckAlert(this.tantouReservationItems.get(this.tantouReservationIndex),
				this.timelyItems.get(this.timelyIndex), true);
		if (!GrStr.isBlank(preOpenCheckAlert)) {
			return preOpenCheckAlert;
		}

		// 過去の担当者は選択不可
		if (this.tantouReservationIndex != null
				&& this.tantouReservationItems.get(this.tantouReservationIndex).isKakoTantouFlg())
			return "";

		// 選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		// 担当者IDを設定
		String tantouId = this.tantouReservationIndex == null ? ""
				: this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId();
		// 担当者名を設定
		String tantouName = this.tantouReservationIndex == null ? "未設定"
				: this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserName();

		// 選択日付を設定
		String date = null;
		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			date = GrDate.timestampToStr(
					this.tantouReservationItems.get(this.tantouReservationIndex).getReservationDate(),
					HmConst.FORMAT_YYYYMMDD);
		} else {
			date = GrDate.timestampToStr(this.openDate, HmConst.FORMAT_YYYYMMDD);
		}

		// 選択時間を設定
		String timely = GrDate.timestampToStr(this.timelyItems.get(this.timelyIndex).getTimely(), "HH");
		// 会員選択ダイアログを開く
		return "openKaiinDialog('" + Hmma02800Page.RESERVATION_DIALOG_KBN_NEW + "'," + officeCd + ",'" + tantouId
				+ "','" + tantouName + "','" + date + "','" + timely + ":30', '"
				+ Hmma02800Page.RESERVATION_FRAME_KBN_WEB + "');";
	}
	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 指名無し枠数が0以上なら「ture」、それ以外は「false」。
	 *
	 * @return
	 */
	public boolean isScNotNominateCapacityFlg() {

		if (this.scNotNominateCapacity > 0 || (notSetReservationItems != null && notSetReservationItems.size() > 0))
			return true;
		return false;
	}

	/**
	 * 外部アイコン表示判定
	 *
	 * @return
	 */
	public boolean isGaibuFlg() {
		// 該当予約を取得
		ReservationDto rDto = this.reservationItems.get(this.reservationIndex);
		if (rDto.isTentativeFlg() || null != rDto.getTentativeDataKbn())
			return true;
		if (!rDto.isGaibuResFlg() && rDto.isLivememResFlg())
			return true;
		return false;
	}

	/**
	 * 外部アイコン表示判定(未設定)
	 *
	 * @return
	 */
	public boolean isNoSetGaibuFlg() {
		// 該当予約を取得
		ReservationDto rDto = this.notSetReservationItems.get(this.notSetReservationIndex);
		if (rDto.isTentativeFlg() || null != rDto.getTentativeDataKbn())
			return true;
		if (!rDto.isGaibuResFlg() && rDto.isLivememResFlg())
			return true;
		return false;
	}

	/**
	 * LiveMembersアイコン表示判定
	 *
	 * @return
	 */
	public boolean isLiveMembers() {
		// 該当予約を取得
		ReservationDto rDto = this.reservationItems.get(this.reservationIndex);
		if (!rDto.isTentativeFlg() && !rDto.isLivememResFlg() && rDto.isGaibuResFlg())
			return true;
		return false;
	}

	/**
	 * LiveMembersアイコン表示判定(未設定)
	 *
	 * @return
	 */
	public boolean isNoSetLiveMembers() {
		// 該当予約を取得
		ReservationDto rDto = this.notSetReservationItems.get(this.notSetReservationIndex);
		if (!rDto.isTentativeFlg() && !rDto.isLivememResFlg() && rDto.isGaibuResFlg())
			return true;
		return false;
	}

	/**
	 * 契約書の権限フラグ
	 */
	public boolean isHmma02830AuthFlg() {
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma028_hmma02830",
				"hmma_hmma028_hmma02830");
	}

	/**
	 * 割引設定フラグ
	 *
	 * @return
	 */
	public boolean isSettingDiscountFlg() {
		if (this.notSetReservationIndex == null) {
			// 該当予約を取得
			ReservationDto rDto = this.reservationItems.get(this.reservationIndex);
			return rDto.isSettingDiscountFlg();
		} else {
			// 該当予約を取得
			ReservationDto rDto = this.notSetReservationItems.get(this.notSetReservationIndex);
			return rDto.isSettingDiscountFlg();
		}
	}

	/**
	 * 会計済みフラグ
	 *
	 * @return
	 */
	public boolean isCompletedFlag() {
		if (this.notSetReservationIndex == null) {
			// 該当予約を取得
			ReservationDto rDto = this.reservationItems.get(this.reservationIndex);
			return rDto.isCompletedFlag();
		} else {
			// 該当予約を取得
			ReservationDto rDto = this.notSetReservationItems.get(this.notSetReservationIndex);
			return rDto.isCompletedFlag();
		}
	}

	/**
	 * 未会計フラグ
	 *
	 * @return
	 */
	public boolean isNonCompletedFlag() {
		if (this.notSetReservationIndex == null) {
			// 該当予約を取得
			ReservationDto rDto = this.reservationItems.get(this.reservationIndex);
			return !rDto.isCompletedFlag();
		} else {
			// 該当予約を取得
			ReservationDto rDto = this.notSetReservationItems.get(this.notSetReservationIndex);
			return !rDto.isCompletedFlag();
		}
	}

	/**
	 * 割引ありフラグ
	 *
	 * @return
	 */
	public boolean isDiscountFlg() {
		if (this.notSetReservationIndex == null) {
			// 該当予約を取得
			ReservationDto rDto = this.reservationItems.get(this.reservationIndex);
			return rDto.isDiscountFlg();
		} else {
			// 該当予約を取得
			ReservationDto rDto = this.notSetReservationItems.get(this.notSetReservationIndex);
			return rDto.isDiscountFlg();
		}
	}

	/**
	 * 割引なしフラグ
	 *
	 * @return
	 */
	public boolean isNonDiscountFlg() {
		if (this.notSetReservationIndex == null) {
			// 該当予約を取得
			ReservationDto rDto = this.reservationItems.get(this.reservationIndex);
			return !rDto.isDiscountFlg();
		} else {
			// 該当予約を取得
			ReservationDto rDto = this.notSetReservationItems.get(this.notSetReservationIndex);
			return !rDto.isDiscountFlg();
		}
	}

	/**
	 * カルテ帯の表示可否
	 * @return
	 */
	public boolean isOpKarteDisp() {
		if(!this.customizeOpkartedispFlag) return false;
		if (this.notSetReservationIndex == null) {
			// 該当予約を取得
			ReservationDto rDto = this.reservationItems.get(this.reservationIndex);
			return rDto.isKarteMemoFlag();
		} else {
			// 該当予約を取得
			ReservationDto rDto = this.notSetReservationItems.get(this.notSetReservationIndex);
			return rDto.isKarteMemoFlag();
		}
	}

	/**
	 * 未設定予約枠スタイルクラス
	 *
	 * @return
	 */
	public String getNotSetReservationBoxStyleClass() {
		// 該当予約を取得
		ReservationDto rDto = this.notSetReservationItems.get(this.notSetReservationIndex);
		if (rDto.isSettingDiscountFlg()) {
			return "ml20";
		} else if(this.customizeOpkartedispFlag && rDto.isKarteMemoFlag()) {
			return "ml20";
		} else {
			return null;
		}
	}

	/**
	 * 予約枠スタイルクラス
	 *
	 * @return
	 */
	public String getReservationBoxStyleClass() {
		// 該当予約を取得
		ReservationDto rDto = this.reservationItems.get(this.reservationIndex);
		if (rDto.isSettingDiscountFlg()) {
			return "ml20";
		} else if(this.customizeOpkartedispFlag && rDto.isKarteMemoFlag()) {
			return "ml20";
		} else {
			return null;
		}
	}
	/**
	 * 	予約メモ(電子カルテメモ)入力有無
	 *
	 * @return
	 */
	public boolean isRsvMemoExistDisp() {
		if (this.notSetReservationIndex == null) {
			// 該当予約を取得
			ReservationDto rDto = this.reservationItems.get(this.reservationIndex);
			return rDto.isKarteMemoFlag();
		} else {
			// 該当予約を取得
			ReservationDto rDto = this.notSetReservationItems.get(this.notSetReservationIndex);
			return rDto.isKarteMemoFlag();
		}
	}

	/*----------------------------------------------*/
	/* ajax */
	/*----------------------------------------------*/

	/**
	 * 祝日一覧取得
	 *
	 * @return
	 */
	public List<Integer> ajaxGetPublicHoliday() {

		if (this.ajaxOpenDateYear == null || this.ajaxOpenDateMonth == null)
			throw new SRuntimeException("Eapp0001");

		return this.hmma02800Logic.selectPublicHoliday(Integer.valueOf(this.ajaxOpenDateYear), Integer.valueOf(this.ajaxOpenDateMonth));
	}

	/**
	 * 定休日・店休日一覧取得
	 *
	 * @return
	 */
	public List<Integer> ajaxGetHoliday() {

		if (null == this.ajaxSchTenpoGroup || this.ajaxOpenDateYear == null || this.ajaxOpenDateMonth == null)
			throw new SRuntimeException("Eapp0001");

		// 選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.ajaxSchTenpoGroup));

		return this.hmma02800Logic.selectHoliday(this.getHansokuUserDto().getCompanyCd(), officeCd,
				Integer.valueOf(this.ajaxOpenDateYear), Integer.valueOf(this.ajaxOpenDateMonth));
	}

	/**
	 * 予約日一覧取得
	 *
	 * @return
	 */
	public List<Integer> ajaxGetReservationDate() {

		if (null == this.ajaxSchTenpoGroup || this.ajaxOpenDateYear == null || this.ajaxOpenDateMonth == null)
			throw new SRuntimeException("Eapp0001");

		// 選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.ajaxSchTenpoGroup));

		return this.hmma02800Logic.selectReservationDate(this.getHansokuUserDto().getCompanyCd(), officeCd,
				Integer.valueOf(this.ajaxOpenDateYear), Integer.valueOf(this.ajaxOpenDateMonth));

	}

	/**
	 * 予約メモ登録日一覧取得
	 *
	 * @return
	 */
	public List<Integer> ajaxGetReservationMemoDate() {

		if (null == this.ajaxSchTenpoGroup || this.ajaxOpenDateYear == null || this.ajaxOpenDateMonth == null)
			throw new SRuntimeException("Eapp0001");

		// 選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.ajaxSchTenpoGroup));

		return this.hmma02800Logic.selectReservationMemoDate(this.getHansokuUserDto().getCompanyCd(), officeCd,
				Integer.valueOf(this.ajaxOpenDateYear), Integer.valueOf(this.ajaxOpenDateMonth));

	}

	/**
	 * 予約メモ設定
	 *
	 * @return
	 * @throws UnsupportedEncodingException
	 */
	public boolean ajaxSetReservationMemo() throws UnsupportedEncodingException {

		if (this.reservationMemoCompanyCd == null || this.reservationMemoOfficeCd == null
				|| this.reservationMemoReservationDate == null || GrStr.isBlank(this.reservationMemoHaUserId)) {
			throw new SRuntimeException("Eapp0001");
		}

		this.reservationMemoText = java.net.URLDecoder.decode(this.reservationMemoText, "UTF-8");

		int cnt = this.hmma02800Logic.setReservationMemo(this.reservationMemoCompanyCd, this.reservationMemoOfficeCd,
				this.reservationMemoReservationDate, this.reservationMemoText, this.reservationMemoHaUserId);

		return cnt > 0;

	}

	/**
	 * 予約ボタンドラッグ終了
	 *
	 * @throws Exception
	 */
	public Class<?> doDragStop() throws Exception {

		// ドロップした縦位置（HansokuUserExpReservationDto.rsvDspLinesの値に対応。）
		// 各スタッグごとに0から始まる。
		// 予約ボタン相対。3行目に有る予約の場合、縦方向に動いてなければrsvDspLinesは2。この予約を1行上に移動したらdropDispLineは2-1=1、5行上に移動したらdropDispLineは2-5=-3
		// 2行下なら2+2=4
		int dropDispLine = (int) (Math.round(this.onDragPositionTop / TIME_LINE_HEIGHT.doubleValue()));

		// 選択中の単独店舗グループコードから店舗コード取得
		Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		//予約単位時間を取得
		int reservationUnitTime = this.hmma02800Logic.getReservationUnitTime(this.getHansokuUserDto().getCompanyCd(), schOfficeCd);

		// ドロップした位置の予約開始時間（日付が予約表示開始日）
		Double relativeStartMinute = this.onDragPositionLeft / H_RATE;
		Timestamp dropReservationStartTime = GrDate.addMinuteTimestamp(this.startTime, relativeStartMinute.intValue());
		dropReservationStartTime = this.hmma02800Logic.roundMin(dropReservationStartTime, reservationUnitTime);

		// 移動元スタッフ
		HansokuUserExpReservationDto srcHansokuUserDto = null;

		// 移動先スタッフ
		HansokuUserExpReservationDto destHansokuUserDto = null;
		// this.tantouReservationItemsのインデックス
		Integer dropStopTantouIndex = null;
		// 予約
		ReservationDto reservationDto = null;
		// 予約詳細
		List<ReservationDetailsDto> reservationDetailsDtoList = null;
		// 予約コースチケット
		List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoList = null;
		// 予約月会費
		List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoList = null;

		// 予約施術担当者
		List<ReservationStaffDto> reservationStaffDtoList = null;
		// 予約特定機材
		List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoList = null;

		// 更新予約詳細リスト（予約チェックが通った後にDB更新する）
		List<ReservationDetailsDto> updateReservationDetailsDtoList = null;
		// 登録予約スタッフリスト（予約チェックが通った後にDB更新する）
		List<ReservationStaffDto> insertReservationStaffDtoList = new ArrayList<ReservationStaffDto>();
		// 更新予約スタッフリスト（予約チェックが通った後にDB更新する）
		List<ReservationStaffDto> updateReservationStaffDtoList = new ArrayList<ReservationStaffDto>();
		// 予約特定機材（予約チェックが通った後にDB更新する）
		List<ReservationSpecificEquipmentDto> updateReservationSpecificEquipmentDtoList = null;

		// キャンセル待ち予約
		WaitingCancelReservationDto waitingCancelReservationDto = null;

		boolean isCreateNewReservation = false;

		// スタッフ指定の予約をドラッグした場合
		if (this.onDragTantouReservationIndex != null && this.onDragReservationIndex != null) {

			// 移動先スタッフのインデックス
			dropStopTantouIndex = this.onDragTantouReservationIndex;
			Integer idx = null;
			HansokuUserExpReservationDto hansokuUserExpReservationDto = null;

			// this.onDragPositionTopが正なら、下方向へドラッグ
			if (this.onDragPositionTop >= 0) {
				// ドラッグした予約の担当者から下に位置するドロップ位置のスタッフを探す
				for (int i = this.onDragTantouReservationIndex; i < this.tantouReservationItems.size(); i++) {

					hansokuUserExpReservationDto = this.tantouReservationItems.get(i);
					for (int n = 0; n < hansokuUserExpReservationDto.getRsvDspLines(); n++) {

						if (idx == null) {
							idx = 0;
						} else {
							idx++;
						}

						if (idx == dropDispLine) {
							break;
						}
					}

					if (idx == dropDispLine) {
						break;
					}
					dropStopTantouIndex++;
				}
			} else {
				// 上方向へドラッグ
				// ドラッグした予約の担当者から上に位置するドロップ位置のスタッフを探す
				for (int i = this.onDragTantouReservationIndex; i >= 0; i--) {

					hansokuUserExpReservationDto = this.tantouReservationItems.get(i);
					for (int n = 0; n < hansokuUserExpReservationDto.getRsvDspLines(); n++) {

						if (idx == null) {
							idx = 0;
							break;
						} else {
							idx--;
						}

						if (idx == dropDispLine) {
							break;
						}
					}

					if (idx == dropDispLine) {
						break;
					}
					dropStopTantouIndex--;
				}
			}

			// ドラッグした予約
			reservationDto = this.tantouReservationItems.get(this.onDragTantouReservationIndex).getReservationItems()
					.get(this.onDragReservationIndex);
			reservationDto = this.hmma02800Logic.getReservationDto(reservationDto.getCompanyCd(),
					reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
			// 予約詳細
			reservationDetailsDtoList = this.hmma02800Logic.getReservationDetailsDtoList(reservationDto.getCompanyCd(),
					reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
			// 予約コースチケット
			salesCourseTicketsDetailsDtoList = this.hmma02800Logic.getSalesCourseTicketsDetailsDtoList(
					reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(),
					reservationDto.getReservationCd());
			// 予約月会費
			salesMonthlyMembershipFeeTicketsDtoList = this.hmma02800Logic.getSalesMonthlyMembershipFeeTicketsDtoList(
					reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(),
					reservationDto.getReservationCd());
			// 予約施術担当者
			reservationStaffDtoList = this.hmma02800Logic.getReservationStaffDtoList(reservationDto.getCompanyCd(),
					reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
			// 予約特定機材
			reservationSpecificEquipmentDtoList = this.hmma02800Logic.getReservationSpecificEquipmentDtoList(
					reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(),
					reservationDto.getReservationCd());

			// 移動元スタッフ
			srcHansokuUserDto = this.tantouReservationItems.get(this.onDragTantouReservationIndex);

			// 移動元スタッフがメイン担当
			boolean srcStaffMainFlg = false;
			if (srcHansokuUserDto.getHaUserId() != null
					&& srcHansokuUserDto.getHaUserId().equals(reservationDto.getTantouId())) {
				srcStaffMainFlg = true;
			}

			// 移動元スタッフの予約
			ReservationStaffDto srcReservationStaffDto = null;
			for (ReservationStaffDto reservationStaffDto : reservationStaffDtoList) {
				if (reservationStaffDto.getHaUserId().equals(srcHansokuUserDto.getHaUserId())) {
					srcReservationStaffDto = reservationStaffDto;
					break;
				}
			}
			// 移動元のスタッフ予約が未登録（liveMembersで登録された予約）
			if (srcReservationStaffDto == null && !GrStr.isBlank(reservationDto.getTantouId())) {

				srcReservationStaffDto = new ReservationStaffDto();
				// 会社コード
				srcReservationStaffDto.setCompanyCd(reservationDto.getCompanyCd());
				// オフィスコード
				srcReservationStaffDto.setOfficeCd(reservationDto.getOfficeCd());
				// 端末ID
				srcReservationStaffDto.setTermId(reservationDto.getTermId());
				// 予約コード
				srcReservationStaffDto.setReservationCd(reservationDto.getReservationCd());
				// 施術担当者ID
				srcReservationStaffDto.setHaUserId(reservationDto.getTantouId());
				// 開始時間
				srcReservationStaffDto.setReservationStartTime(reservationDto.getReservationStartTime());
				// 終了時間
				srcReservationStaffDto.setReservationEndTime(reservationDto.getReservationEndTime());
				// 削除フラグ
				srcReservationStaffDto.setDeleteFlg(false);
				// 登録ユーザ
				srcReservationStaffDto.setRegUser(this.getHansokuUserDto().getHaUserId());
				// 登録日付
				srcReservationStaffDto.setRegDate(GrDate.getSysTimestamp());
				// 更新ユーザ
				srcReservationStaffDto.setUpdUser(this.getHansokuUserDto().getHaUserId());
				// 更新日付
				srcReservationStaffDto.setTimestamp(GrDate.getSysTimestamp());
				// 指名フラグ
				// 2016-06-08 指名フラグは「マスタメンテ/施術担当者の指定設定」で”無し”が設定されてる場合は true
				// にしてはならない
				if (this.hmma02800Logic.getReservationNominateFlg(reservationDto.getCompanyCd()) == true) {
					srcReservationStaffDto.setNominateFlg(true);
				} else {
					srcReservationStaffDto.setNominateFlg(false);
				}
				reservationStaffDtoList.add(srcReservationStaffDto);
				insertReservationStaffDtoList.add(srcReservationStaffDto);
			}

			// スタッフ間のドラッグ（スタッフ別VIEWの場合は未設定の予約もここで扱う）
			if (dropStopTantouIndex >= 0) {

				// 移動先スタッフ
				destHansokuUserDto = this.tantouReservationItems.get(dropStopTantouIndex);

				// 過去スタッフへのドロップは無効
				if (destHansokuUserDto.isKakoTantouFlg()) {
					this.invalidDragFlg = true;
					return null;
				}

				// スタッフ変更有り
				if (!GrStr.compareString(srcHansokuUserDto.getHaUserId(), destHansokuUserDto.getHaUserId())) {

					// 移動元スタッフを予約から削除
					srcReservationStaffDto.setDeleteFlg(true);
					srcReservationStaffDto.setUpdUser(this.getHansokuUserDto().getHaUserId());
					updateReservationStaffDtoList.add(srcReservationStaffDto);

					// 移動先スタッフの予約
					ReservationStaffDto destReservationStaffDto = null;
					// 削除済みで残っている移動先スタッフの予約
					ReservationStaffDto deleteFlgDestReservationStaffDto = null;
					// 移動先スタッフが予約に含まれる
					boolean staffExists = false;
					for (ReservationStaffDto reservationStaffDto : reservationStaffDtoList) {
						if (reservationStaffDto.getHaUserId().equals(destHansokuUserDto.getHaUserId())) {
							if (reservationStaffDto.getDeleteFlg()) {
								deleteFlgDestReservationStaffDto = reservationStaffDto;
							} else {
								staffExists = true;
								destReservationStaffDto = reservationStaffDto;
							}
						}
					}

					// 移動先スタッフが予約に含まれなければ、予約に追加
					if (!staffExists) {

						// 削除済みで残っていれば、削除を取消して更新
						if (deleteFlgDestReservationStaffDto != null) {
							// 移動元の予約時間（分）
							int opeTime = GrDate.differenceMinutes(srcReservationStaffDto.getReservationEndTime(),
									srcReservationStaffDto.getReservationStartTime());
							// 開始時間
							deleteFlgDestReservationStaffDto.setReservationStartTime(dropReservationStartTime);
							// 終了時間
							deleteFlgDestReservationStaffDto.setReservationEndTime(GrDate.addMinuteTimestamp(
									deleteFlgDestReservationStaffDto.getReservationStartTime(), opeTime));
							// 削除フラグ
							deleteFlgDestReservationStaffDto.setDeleteFlg(false);
							// 更新ユーザ
							deleteFlgDestReservationStaffDto.setUpdUser(this.getHansokuUserDto().getHaUserId());
							// 指名フラグ
							deleteFlgDestReservationStaffDto.setNominateFlg(srcReservationStaffDto.getNominateFlg());
							updateReservationStaffDtoList.add(deleteFlgDestReservationStaffDto);

						} else {
							// 削除済みが無ければ登録

							ReservationStaffDto reservationStaffDto = new ReservationStaffDto();

							// 会社コード
							reservationStaffDto.setCompanyCd(srcReservationStaffDto.getCompanyCd());
							// オフィスコード
							reservationStaffDto.setOfficeCd(srcReservationStaffDto.getOfficeCd());
							// 端末ID
							reservationStaffDto.setTermId(srcReservationStaffDto.getTermId());
							// 予約コード
							reservationStaffDto.setReservationCd(srcReservationStaffDto.getReservationCd());
							// 施術担当者ID
							reservationStaffDto.setHaUserId(destHansokuUserDto.getHaUserId());

							// 移動元の予約時間（分）
							int opeTime = GrDate.differenceMinutes(srcReservationStaffDto.getReservationEndTime(),
									srcReservationStaffDto.getReservationStartTime());
							// 開始時間
							reservationStaffDto.setReservationStartTime(dropReservationStartTime);
							// 終了時間
							reservationStaffDto.setReservationEndTime(
									GrDate.addMinuteTimestamp(reservationStaffDto.getReservationStartTime(), opeTime));
							// 削除フラグ
							reservationStaffDto.setDeleteFlg(false);
							// 登録ユーザ
							reservationStaffDto.setRegUser(this.getHansokuUserDto().getHaUserId());
							// 登録日付
							reservationStaffDto.setRegDate(GrDate.getSysTimestamp());
							// 更新ユーザ
							reservationStaffDto.setUpdUser(this.getHansokuUserDto().getHaUserId());
							// 更新日付
							reservationStaffDto.setTimestamp(GrDate.getSysTimestamp());
							// 指名フラグ
							reservationStaffDto.setNominateFlg(srcReservationStaffDto.getNominateFlg());

							reservationStaffDtoList.add(reservationStaffDto);

							insertReservationStaffDtoList.add(reservationStaffDto);
						}

					} else {
						// 移動先スタッフが予約に含まれれば、予約開始時間は変更せず、終了時間に移動元スタッフの時間を加算

						// 移動元の予約時間（分）
						int opeTime = GrDate.differenceMinutes(srcReservationStaffDto.getReservationEndTime(),
								srcReservationStaffDto.getReservationStartTime());
						// 終了時間
						destReservationStaffDto.setReservationEndTime(
								GrDate.addMinuteTimestamp(destReservationStaffDto.getReservationEndTime(), opeTime));
						destReservationStaffDto.setUpdUser(this.getHansokuUserDto().getHaUserId());
						updateReservationStaffDtoList.add(destReservationStaffDto);
					}

					// 移動元スタッフがメイン担当者
					if (srcStaffMainFlg) {

						// 予約の担当者を変更
						reservationDto.setTantouId(destHansokuUserDto.getHaUserId());

						// 商品担当者を移動先スタッフに変更
						for (ReservationDetailsDto reservationDetailsDto : reservationDetailsDtoList) {
							reservationDetailsDto.setReservationGoodsTantouId(destHansokuUserDto.getHaUserId());
							reservationDetailsDto.setReservationGoodsTantouName(destHansokuUserDto.getHaUserName());
						}
						updateReservationDetailsDtoList = reservationDetailsDtoList;

						// 特定機材の使用時間を変更
						for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationSpecificEquipmentDtoList) {
							// 移動元の予約時間（分）
							int opeTime = GrDate.differenceMinutes(reservationSpecificEquipmentDto.getRseEndTime(),
									reservationSpecificEquipmentDto.getRseStartTime());
							reservationSpecificEquipmentDto.setRseStartTime(dropReservationStartTime);
							reservationSpecificEquipmentDto.setRseEndTime(GrDate
									.addMinuteTimestamp(reservationSpecificEquipmentDto.getRseStartTime(), opeTime));
						}
						updateReservationSpecificEquipmentDtoList = reservationSpecificEquipmentDtoList;
					}

				} else {
					// スタッフの変更無し。時間のみ変更

					// スタッフ別VIEW
					if (this.hmma02800Logic.isStaffView(this.viewKbn)) {

						// 移動先日付
						destHansokuUserDto = this.tantouReservationItems.get(dropStopTantouIndex);

						// 予約日の変更

						// 予約
						reservationDto.setReservationDate(destHansokuUserDto.getReservationDate());
						Timestamp[] rDate = this.changeDate(reservationDto.getReservationDate(),
								reservationDto.getReservationStartTime(), reservationDto.getReservationEndTime(),
								dropReservationStartTime);
						reservationDto.setReservationStartTime(rDate[0]);
						reservationDto.setReservationEndTime(rDate[1]);
						// 予約スタッフ
						if (reservationStaffDtoList != null) {
							for (ReservationStaffDto reservationStaffDto : reservationStaffDtoList) {
								rDate = this.changeDate(reservationDto.getReservationDate(),
										reservationStaffDto.getReservationStartTime(),
										reservationStaffDto.getReservationEndTime(), dropReservationStartTime);
								reservationStaffDto.setReservationStartTime(rDate[0]);
								reservationStaffDto.setReservationEndTime(rDate[1]);
							}
						}
						updateReservationStaffDtoList = reservationStaffDtoList;

						// 予約特定機材
						for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationSpecificEquipmentDtoList) {

							if (reservationSpecificEquipmentDto.getRseStartTime() != null
									&& reservationSpecificEquipmentDto.getRseEndTime() != null) {
								rDate = this.changeDate(reservationDto.getReservationDate(),
										reservationSpecificEquipmentDto.getRseStartTime(),
										reservationSpecificEquipmentDto.getRseEndTime(), dropReservationStartTime);
								reservationSpecificEquipmentDto.setRseStartTime(rDate[0]);
								reservationSpecificEquipmentDto.setRseEndTime(rDate[1]);
							}
						}
						updateReservationSpecificEquipmentDtoList = reservationSpecificEquipmentDtoList;

					} else {

						// 移動元の予約時間（分）
						int opeTime = GrDate.differenceMinutes(srcReservationStaffDto.getReservationEndTime(),
								srcReservationStaffDto.getReservationStartTime());
						// 開始時間
						srcReservationStaffDto.setReservationStartTime(dropReservationStartTime);
						// 終了時間
						srcReservationStaffDto.setReservationEndTime(
								GrDate.addMinuteTimestamp(srcReservationStaffDto.getReservationStartTime(), opeTime));
						// 更新ユーザ
						srcReservationStaffDto.setUpdUser(this.getHansokuUserDto().getHaUserId());
						updateReservationStaffDtoList.add(srcReservationStaffDto);

						// 移動元スタッフがメイン担当者
						if (srcStaffMainFlg) {

							// 特定機材の使用時間を変更
							for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationSpecificEquipmentDtoList) {
								// 移動元の予約時間（分）
								opeTime = GrDate.differenceMinutes(reservationSpecificEquipmentDto.getRseEndTime(),
										reservationSpecificEquipmentDto.getRseStartTime());
								reservationSpecificEquipmentDto.setRseStartTime(dropReservationStartTime);
								reservationSpecificEquipmentDto.setRseEndTime(GrDate.addMinuteTimestamp(
										reservationSpecificEquipmentDto.getRseStartTime(), opeTime));
							}
							updateReservationSpecificEquipmentDtoList = reservationSpecificEquipmentDtoList;
						}
					}
				}

			} else {
				// 未設定へドラッグ
				// 複数担当の予約でメイン担当ならエラー
				if (srcStaffMainFlg) {

					int cnt = this.hmma02800Logic.getReservationStaffCount(reservationDto.getCompanyCd(),
							reservationDto.getOfficeCd(), reservationDto.getTermId(),
							reservationDto.getReservationCd());
					if (cnt > 1) {
						this.msgPost00808UpdateDorg3 = true;
						return null;
					} else {

						// 予約の担当者を未設定に変更
						reservationDto.setTantouId(null);
						reservationDto.setNominateFlg(false);

						// 移動元スタッフを予約から削除
						srcReservationStaffDto.setDeleteFlg(true);
						srcReservationStaffDto.setUpdUser(this.getHansokuUserDto().getHaUserId());
						updateReservationStaffDtoList.add(srcReservationStaffDto);

						// 商品担当者を未設定に変更
						for (ReservationDetailsDto reservationDetailsDto : reservationDetailsDtoList) {
							reservationDetailsDto.setReservationGoodsTantouId(null);
							reservationDetailsDto.setReservationGoodsTantouName(null);
						}
						updateReservationDetailsDtoList = reservationDetailsDtoList;

						// 特定機材の使用時間を変更
						for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationSpecificEquipmentDtoList) {
							// 移動元の予約時間（分）
							int opeTime = GrDate.differenceMinutes(reservationSpecificEquipmentDto.getRseEndTime(),
									reservationSpecificEquipmentDto.getRseStartTime());
							reservationSpecificEquipmentDto.setRseStartTime(dropReservationStartTime);
							reservationSpecificEquipmentDto.setRseEndTime(GrDate
									.addMinuteTimestamp(reservationSpecificEquipmentDto.getRseStartTime(), opeTime));
						}
						updateReservationSpecificEquipmentDtoList = reservationSpecificEquipmentDtoList;

						// 移動元の予約時間（分）
						int opeTime = GrDate.differenceMinutes(reservationDto.getReservationEndTime(),
								reservationDto.getReservationStartTime());
						// 開始時間
						reservationDto.setReservationStartTime(dropReservationStartTime);
						// 終了時間
						reservationDto.setReservationEndTime(
								GrDate.addMinuteTimestamp(reservationDto.getReservationStartTime(), opeTime));
					}

				} else {
					// メイン担当でない

					// 移動元スタッフを予約から削除
					srcReservationStaffDto.setDeleteFlg(true);
					srcReservationStaffDto.setUpdUser(this.getHansokuUserDto().getHaUserId());
					updateReservationStaffDtoList.add(srcReservationStaffDto);
				}
			}

			// 予約時間を変更
			// 予約開始時間：スタッフの最小予約開始時間、予約終了時間：スタッフの最大予約終了時間
			Timestamp reservationStartTime = null;
			Timestamp reservationEndTime = null;
			for (ReservationStaffDto reservationStaffDto : reservationStaffDtoList) {
				if (reservationStaffDto.getDeleteFlg()) {
					continue;
				}
				// 最小予約開始時間
				if (reservationStartTime == null
						|| GrDate.checkTime(reservationStartTime, reservationStaffDto.getReservationStartTime())) {
					reservationStartTime = reservationStaffDto.getReservationStartTime();
				}
				// 最大予約開始時間
				if (reservationEndTime == null
						|| !GrDate.checkTime(reservationEndTime, reservationStaffDto.getReservationEndTime())) {
					reservationEndTime = reservationStaffDto.getReservationEndTime();
				}
			}
			if (reservationStartTime != null) {
				reservationDto.setReservationStartTime(reservationStartTime);
			}
			if (reservationEndTime != null) {
				reservationDto.setReservationEndTime(reservationEndTime);
			}
			reservationDto.setUpdUser(this.getHansokuUserDto().getHaUserId());

			// 担当者未設定予約をドラッグした場合
		} else if (this.onDragNotSetReservationIndex != null) {

			if (dropDispLine > this.notSetReservationLines - 1) {

				// 移動先スタッフのインデックス
				dropStopTantouIndex = 0;
				Integer idx = null;

				for (HansokuUserExpReservationDto hansokuUserExpReservationDto : this.tantouReservationItems) {

					for (int n = 0; n < hansokuUserExpReservationDto.getRsvDspLines(); n++) {

						if (idx == null) {
							idx = this.notSetReservationLines;
						} else {
							idx++;
						}

						if (idx == dropDispLine) {
							break;
						}
					}

					if (idx == dropDispLine) {
						break;
					}
					dropStopTantouIndex++;
				}
			}

			// ドラッグした予約
			reservationDto = this.notSetReservationItems.get(this.onDragNotSetReservationIndex);

			// 予約詳細
			reservationDetailsDtoList = this.hmma02800Logic.getReservationDetailsDtoList(reservationDto.getCompanyCd(),
					reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
			// 予約コースチケット
			salesCourseTicketsDetailsDtoList = this.hmma02800Logic.getSalesCourseTicketsDetailsDtoList(
					reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(),
					reservationDto.getReservationCd());
			// 予約月会費
			salesMonthlyMembershipFeeTicketsDtoList = this.hmma02800Logic.getSalesMonthlyMembershipFeeTicketsDtoList(
					reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(),
					reservationDto.getReservationCd());
			// 予約施術担当者
			reservationStaffDtoList = this.hmma02800Logic.getReservationStaffDtoList(reservationDto.getCompanyCd(),
					reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
			// 予約特定機材
			reservationSpecificEquipmentDtoList = this.hmma02800Logic.getReservationSpecificEquipmentDtoList(
					reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(),
					reservationDto.getReservationCd());

			// 未設定からスタッフへドラッグ
			if (dropStopTantouIndex != null) {

				// 移動先スタッフ
				destHansokuUserDto = this.tantouReservationItems.get(dropStopTantouIndex);

				// 過去スタッフへのドロップは無効
				if (destHansokuUserDto.isKakoTantouFlg()) {
					this.invalidDragFlg = true;
					return null;
				}

				// 移動先スタッフの予約
				ReservationStaffDto destReservationStaffDto = null;
				// 削除済みが残っていれば取得
				for (ReservationStaffDto reservationStaffDto : reservationStaffDtoList) {
					if (reservationStaffDto.getHaUserId().equals(destHansokuUserDto.getHaUserId())) {
						destReservationStaffDto = reservationStaffDto;
						break;
					}
				}

				// 削除済みで残っていれば、削除を取消して更新
				if (destReservationStaffDto != null) {

					// 移動元の予約時間（分）
					int opeTime = GrDate.differenceMinutes(reservationDto.getReservationEndTime(),
							reservationDto.getReservationStartTime());
					// 開始時間
					destReservationStaffDto.setReservationStartTime(dropReservationStartTime);
					// 終了時間
					destReservationStaffDto.setReservationEndTime(
							GrDate.addMinuteTimestamp(destReservationStaffDto.getReservationStartTime(), opeTime));
					// 削除フラグ
					destReservationStaffDto.setDeleteFlg(false);
					// 更新ユーザ
					destReservationStaffDto.setUpdUser(this.getHansokuUserDto().getHaUserId());
					// 指名フラグ
					// 2016-06-08 指名フラグは「マスタメンテ/施術担当者の指定設定」で”無し”が設定されてる場合は true
					// にしてはならない
					if (this.hmma02800Logic.getReservationNominateFlg(reservationDto.getCompanyCd()) == true) {
						destReservationStaffDto.setNominateFlg(true);
					} else {
						destReservationStaffDto.setNominateFlg(false);
					}
					updateReservationStaffDtoList.add(destReservationStaffDto);

				} else {
					// 削除済みが無ければ登録

					destReservationStaffDto = new ReservationStaffDto();

					// 会社コード
					destReservationStaffDto.setCompanyCd(reservationDto.getCompanyCd());
					// オフィスコード
					destReservationStaffDto.setOfficeCd(reservationDto.getOfficeCd());
					// 端末ID
					destReservationStaffDto.setTermId(reservationDto.getTermId());
					// 予約コード
					destReservationStaffDto.setReservationCd(reservationDto.getReservationCd());
					// 施術担当者ID
					destReservationStaffDto.setHaUserId(destHansokuUserDto.getHaUserId());

					// 移動元の予約時間（分）
					int opeTime = GrDate.differenceMinutes(reservationDto.getReservationEndTime(),
							reservationDto.getReservationStartTime());
					// 開始時間
					destReservationStaffDto.setReservationStartTime(dropReservationStartTime);
					// 終了時間
					destReservationStaffDto.setReservationEndTime(
							GrDate.addMinuteTimestamp(destReservationStaffDto.getReservationStartTime(), opeTime));
					// 削除フラグ
					destReservationStaffDto.setDeleteFlg(false);
					// 登録ユーザ
					destReservationStaffDto.setRegUser(this.getHansokuUserDto().getHaUserId());
					// 登録日付
					destReservationStaffDto.setRegDate(GrDate.getSysTimestamp());
					// 更新ユーザ
					destReservationStaffDto.setUpdUser(this.getHansokuUserDto().getHaUserId());
					// 更新日付
					destReservationStaffDto.setTimestamp(GrDate.getSysTimestamp());
					// 指名フラグ
					// 2016-06-08 指名フラグは「マスタメンテ/施術担当者の指定設定」で”無し”が設定されてる場合は true
					// にしてはならない
					if (this.hmma02800Logic.getReservationNominateFlg(reservationDto.getCompanyCd()) == true) {
						destReservationStaffDto.setNominateFlg(true);
					} else {
						destReservationStaffDto.setNominateFlg(false);
					}

					reservationStaffDtoList.add(destReservationStaffDto);

					insertReservationStaffDtoList.add(destReservationStaffDto);
				}

				// 予約の担当者を変更
				reservationDto.setTantouId(destHansokuUserDto.getHaUserId());
				// 2016-06-08 指名フラグは「マスタメンテ/施術担当者の指定設定」で”無し”が設定されてる場合は true
				// にしてはならない
				if (this.hmma02800Logic.getReservationNominateFlg(reservationDto.getCompanyCd()) == true) {
					reservationDto.setNominateFlg(true);
				} else {
					reservationDto.setNominateFlg(false);
				}

				// 商品担当者を移動先スタッフに変更
				for (ReservationDetailsDto reservationDetailsDto : reservationDetailsDtoList) {
					reservationDetailsDto.setReservationGoodsTantouId(destHansokuUserDto.getHaUserId());
					reservationDetailsDto.setReservationGoodsTantouName(destHansokuUserDto.getHaUserName());
				}
				updateReservationDetailsDtoList = reservationDetailsDtoList;

				// 特定機材の使用時間を変更
				for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationSpecificEquipmentDtoList) {
					// 移動元の予約時間（分）
					int opeTime = GrDate.differenceMinutes(reservationSpecificEquipmentDto.getRseEndTime(),
							reservationSpecificEquipmentDto.getRseStartTime());
					reservationSpecificEquipmentDto.setRseStartTime(dropReservationStartTime);
					reservationSpecificEquipmentDto.setRseEndTime(
							GrDate.addMinuteTimestamp(reservationSpecificEquipmentDto.getRseStartTime(), opeTime));
				}
				updateReservationSpecificEquipmentDtoList = reservationSpecificEquipmentDtoList;

				// 予約時間を変更
				reservationDto.setReservationStartTime(destReservationStaffDto.getReservationStartTime());
				reservationDto.setReservationEndTime(destReservationStaffDto.getReservationEndTime());
				reservationDto.setUpdUser(this.getHansokuUserDto().getHaUserId());
			} else {
				// 時間のみ変更

				// 特定機材の使用時間を変更
				for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationSpecificEquipmentDtoList) {
					// 移動元の予約時間（分）
					int opeTime = GrDate.differenceMinutes(reservationSpecificEquipmentDto.getRseEndTime(),
							reservationSpecificEquipmentDto.getRseStartTime());
					reservationSpecificEquipmentDto.setRseStartTime(dropReservationStartTime);
					reservationSpecificEquipmentDto.setRseEndTime(
							GrDate.addMinuteTimestamp(reservationSpecificEquipmentDto.getRseStartTime(), opeTime));
				}
				updateReservationSpecificEquipmentDtoList = reservationSpecificEquipmentDtoList;

				// 移動元の予約時間（分）
				int opeTime = GrDate.differenceMinutes(reservationDto.getReservationEndTime(),
						reservationDto.getReservationStartTime());
				// 開始時間
				reservationDto.setReservationStartTime(dropReservationStartTime);
				// 終了時間
				reservationDto.setReservationEndTime(
						GrDate.addMinuteTimestamp(reservationDto.getReservationStartTime(), opeTime));
			}
		} else if (this.onDragWaitingCancelReservationIndex != null) { // キャンセル待ち予約をドラッグした場合
			// キャンセル待ちから本予約に移動した予約情報を取得
			waitingCancelReservationDto = this.waitingCancelReservationItems.get(this.onDragWaitingCancelReservationIndex);

			// ドロップした位置の担当者を特定する（呼び元で行っている座標計算と異なるので独自に計算を行う）
			int tantouIndex = (int) (Math.round((this.onDragPositionTop - this.dragAreaTop) / TIME_LINE_HEIGHT.doubleValue())); // （ドロップ位置のY座標 － ドラッグ領域のY座標） ／ ドラッグ領域内の時間セルの高さ
			String tantouId = null;
			if (this.notSetReservationLines <= tantouIndex) {
				List<String> haUserIdList = new ArrayList<String>();
				for (HansokuUserExpReservationDto tantou : this.tantouReservationItems) {
					for (int i = 0; i < tantou.getReservationCapacity(); ++i) haUserIdList.add(tantou.getHaUserId());
				}
				tantouId = haUserIdList.get(tantouIndex - this.notSetReservationLines);
			}

			// ドロップした位置の予約開始時刻を算出する（呼び元で行っている座標計算と異なるので独自に計算を行う）
			Integer margin = (this.scrollReserveNoteValue == 0) ? 1 : 0;
			relativeStartMinute = (this.onDragPositionLeft - this.dragAreaLeft + margin) / H_RATE;                       // 1. スクロールバーを考慮せず、ドラッグ領域左端からの相対時間を算出 -- ① ＝ ドロップ位置 － ドラッグ領域左端 ＋ マージン
			Timestamp reserveStartTime = GrDate.addMinuteTimestamp(this.startTime, relativeStartMinute.intValue());      // 2. ドラッグ領域の描画開始時刻に①を加算してドラッグ領域内の相対時刻を算出 -- ② ＝ ドラッグ領域左端の時刻 ＋ ①
			if (this.scrollReserveNoteValue > 0) {                                                                       // 3. スクロールバーによる時間移動量を算出：スクロールバーが移動していない場合はドラッグ領域内の相対時刻＝絶対時刻（＝予約開始時刻）となるので以下の 3.1 ～ 3.5 の処理はスキップする
				Double timelineWidth   = (double)(TIME_LINE_WIDTH * this.timelyItems.size() + 1);                        //   3.1. 時間割の全幅 ＝ TIME_LINE_WIDTH（時間表示画像の幅）ｘ 時間表示画像の枚数 ＋ マージン
				Double hideAreaWidth   = timelineWidth - this.dragAreaWidth.doubleValue();                               //   3.2. 隠れている領域の幅 ＝ 時間割の全幅 － ドラッグ領域の幅
				Double movingRatio     = this.scrollReserveNoteValue.doubleValue() / 1000d;                              //   3.3. スクロールバーの移動割合（hmma02800.js 内の処理において scrollReserveNoteValue の最大値が 1000 となるため scrollReserveNoteValue を 1000 で割ってスクロールバーの移動割合を算出）
				Double scrolledMinute  = hideAreaWidth * movingRatio / H_RATE + 0.5d;                                    //   3.4. スクロールバーによる時間移動量を算出 -- ③ ＝ 隠れている領域 ｘ スクロールバーの移動割合 （0.5d は四捨五入のために加算）
				reserveStartTime = GrDate.addMinuteTimestamp(reserveStartTime, scrolledMinute.intValue());               //   3.5. ②（＝ドラッグ領域内の相対時刻）に③（＝スクロールバーによる時間移動量）を加算して絶対時刻（＝予約開始時刻）を算出
			}
			reserveStartTime = this.hmma02800Logic.roundMin(reserveStartTime, reservationUnitTime);                                          // 4. 算出した予約開始時刻を５分単位に丸める

			// 算出した予約開始時刻に予約日の情報を追加する
			String datetime = GrDate.timestampToStr(this.openDate, "yyyy/MM/dd") + " " + GrDate.timestampToStr(reserveStartTime, "HH:mm:ss");
			reserveStartTime = GrDate.strToTimestamp(datetime, "yyyy/MM/dd HH:mm:ss");
			// 予約開始日時に作業時間を加算して予約終了日時を取得する
			Timestamp reserveEndTime = GrDate.addMinuteTimestamp(reserveStartTime, waitingCancelReservationDto.getWorkingMins());

			// 予約DTOを作成する
			reservationDto = new ReservationDto();
			reservationDto.setCompanyCd(waitingCancelReservationDto.getCompanyCd());
			reservationDto.setOfficeCd(waitingCancelReservationDto.getOfficeCd());
			reservationDto.setTermId(HmConst.POS_SERVER_TERM_ID);
			reservationDto.setReservationDate(openDate);
			reservationDto.setReservationStartTime(reserveStartTime);
			reservationDto.setReservationEndTime(reserveEndTime);
			reservationDto.setKaiinNo(waitingCancelReservationDto.getKaiinNo());
			reservationDto.setKyaName(waitingCancelReservationDto.getKyaName());
			reservationDto.setKyaNameSei(waitingCancelReservationDto.getKyaNameSei());
			reservationDto.setKyaNameMei(waitingCancelReservationDto.getKyaNameMei());
			reservationDto.setKyaSexDisp(waitingCancelReservationDto.getKyaSex());
			reservationDto.setKyaTel(waitingCancelReservationDto.getKyaTel());
			reservationDto.setTantouId(tantouId);
			reservationDto.setAbbreviateName(waitingCancelReservationDto.getAbbreviateName());
			reservationDto.setwReservationCd(waitingCancelReservationDto.getwReservationCd());
			reservationDto.setRegUser(this.getHansokuUserDto().getHaUserId());
			reservationDto.setRegDate(GrDate.getSysTimestamp());
			reservationDto.setUpdUser(reservationDto.getRegUser());
			reservationDto.setTimestamp(reservationDto.getRegDate());


			// 予約詳細DTOを作成する
			reservationDetailsDtoList = new ArrayList<ReservationDetailsDto>();
			salesCourseTicketsDetailsDtoList = new ArrayList<SalesCourseTicketsDetailsDto>();
			if (waitingCancelReservationDto.getSalesCourseTicketsNo() == null) {
				ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();
				reservationDetailsDto.setCompanyCd(reservationDto.getCompanyCd());
				reservationDetailsDto.setOfficeCd(reservationDto.getOfficeCd());
				reservationDetailsDto.setTermId(reservationDto.getTermId());
				reservationDetailsDto.setGoodsGroup(waitingCancelReservationDto.getGoodsGroup());
				reservationDetailsDto.setGoodsId(waitingCancelReservationDto.getGoodsId());
				reservationDetailsDto.setAbbreviateGoodsName(waitingCancelReservationDto.getAbbreviateName());
				reservationDetailsDto.setRegUser(reservationDto.getRegUser());
				reservationDetailsDto.setRegDate(reservationDto.getRegDate());
				reservationDetailsDto.setUpdUser(reservationDto.getUpdUser());
				reservationDetailsDto.setTimestamp(reservationDto.getTimestamp());

				reservationDetailsDtoList.add(reservationDetailsDto);
			} else {
				// 販売済みコースチケットを取得する
				salesCourseTicketsDetailsDtoList = this.hmma02800Logic.getSalesCourseTicketsDetailsDtoList(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
			}

			salesMonthlyMembershipFeeTicketsDtoList = new ArrayList<SalesMonthlyMembershipFeeTicketsDto>();
			if (waitingCancelReservationDto.getSalesCourseTicketsNo() == null) {
				ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();
				reservationDetailsDto.setCompanyCd(reservationDto.getCompanyCd());
				reservationDetailsDto.setOfficeCd(reservationDto.getOfficeCd());
				reservationDetailsDto.setTermId(reservationDto.getTermId());
				reservationDetailsDto.setGoodsGroup(waitingCancelReservationDto.getGoodsGroup());
				reservationDetailsDto.setGoodsId(waitingCancelReservationDto.getGoodsId());
				reservationDetailsDto.setAbbreviateGoodsName(waitingCancelReservationDto.getAbbreviateName());
				reservationDetailsDto.setRegUser(reservationDto.getRegUser());
				reservationDetailsDto.setRegDate(reservationDto.getRegDate());
				reservationDetailsDto.setUpdUser(reservationDto.getUpdUser());
				reservationDetailsDto.setTimestamp(reservationDto.getTimestamp());

				reservationDetailsDtoList.add(reservationDetailsDto);
			} else {
				// 販売済みコースチケットを取得する
				salesMonthlyMembershipFeeTicketsDtoList = this.hmma02800Logic.getSalesMonthlyMembershipFeeTicketsDtoList(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
			}

			// 特定機材利用商品を取得し、予約特定機材DTOを作成する
			List<GoodsSpecificEquipmentDto> goodsSpecificEquipmentList = this.hmma02800Logic.selectGoodsSpecificEquipmentList(waitingCancelReservationDto.getCompanyCd(), waitingCancelReservationDto.getGoodsId());
			reservationSpecificEquipmentDtoList = new ArrayList<ReservationSpecificEquipmentDto>();
			Integer seq = 0;
			for (GoodsSpecificEquipmentDto goodsSpecificEquipmentDto : goodsSpecificEquipmentList) {
				ReservationSpecificEquipmentDto reservationSpecificEquipmentDto = new ReservationSpecificEquipmentDto();
				reservationSpecificEquipmentDto.setCompanyCd(reservationDto.getCompanyCd());
				reservationSpecificEquipmentDto.setOfficeCd(reservationDto.getOfficeCd());
				reservationSpecificEquipmentDto.setTermId(reservationDto.getTermId());
				reservationSpecificEquipmentDto.setGdsGoodsId(waitingCancelReservationDto.getGoodsId());
				reservationSpecificEquipmentDto.setEquipmentId(goodsSpecificEquipmentDto.getEquipmentId());
				reservationSpecificEquipmentDto.setGseSerialNumber(goodsSpecificEquipmentDto.getGseSerialNumber());
				reservationSpecificEquipmentDto.setRseStartTime(reservationDto.getReservationStartTime());
				reservationSpecificEquipmentDto.setRseEndTime(reservationDto.getReservationEndTime());
				reservationSpecificEquipmentDto.setRegUser(reservationDto.getRegUser());
				reservationSpecificEquipmentDto.setRegDate(reservationDto.getRegDate());
				reservationSpecificEquipmentDto.setUpdUser(reservationDto.getUpdUser());
				reservationSpecificEquipmentDto.setUpdDate(reservationDto.getTimestamp());
				reservationSpecificEquipmentDto.setRseEquipmentName(goodsSpecificEquipmentDto.getSeEquipmentName());
				reservationSpecificEquipmentDto.setRseEquipmentNameShort(goodsSpecificEquipmentDto.getSeEquipmentNameShort());
				reservationSpecificEquipmentDto.setReservationDate(reservationDto.getReservationDate());
				reservationSpecificEquipmentDto.setReservationSpecificEquipmentCd(++seq);

				reservationSpecificEquipmentDtoList.add(reservationSpecificEquipmentDto);
			}

			// 予約施術担当者DTOを作成する
			reservationStaffDtoList = new ArrayList<ReservationStaffDto>();
			if (tantouId != null) {
				ReservationStaffDto reservationStaff = new ReservationStaffDto();
				reservationStaff.setCompanyCd(reservationDto.getCompanyCd());
				reservationStaff.setOfficeCd(reservationDto.getOfficeCd());
				reservationStaff.setTermId(reservationDto.getTermId());
				reservationStaff.setHaUserId(tantouId);
				reservationStaff.setReservationStartTime(reservationDto.getReservationStartTime());
				reservationStaff.setReservationEndTime(reservationDto.getReservationEndTime());
				reservationStaff.setDeleteFlg(false);
				reservationStaff.setRegUser(waitingCancelReservationDto.getRegUser());
				reservationStaff.setRegDate(waitingCancelReservationDto.getRegDate());
				reservationStaff.setUpdUser(waitingCancelReservationDto.getUpdUser());
				reservationStaff.setTimestamp(waitingCancelReservationDto.getUpdDate());
				reservationStaff.setNominateFlg(false);

				reservationStaffDtoList.add(reservationStaff);
			}

			// キャンセル待ち予約の本登録を行うためのフラグを立てる
			isCreateNewReservation = true;
		}

		// WEB予約枠にドロップ
		if ("timelyJustWebSelect".equals(this.dropTimeFrameId) || "timelyHalfWebSelect".equals(this.dropTimeFrameId)) {
			reservationDto.setWebRegFlg(true);
			this.reservationFrameKbn = Hmma028Page.RESERVATION_FRAME_KBN_WEB;
		} else {
			reservationDto.setWebRegFlg(false);
			this.reservationFrameKbn = Hmma028Page.RESERVATION_FRAME_KBN_MANAGER;
		}

		// 以下、予約チェック validate()を実行するための変数に値を設定
		// 予約明細に特定機材を設定
		for (ReservationDetailsDto reservationDetailsDto : reservationDetailsDtoList) {
			reservationDetailsDto
					.setReservationSpecificEquipmentDtoItems(new ArrayList<ReservationSpecificEquipmentDto>());
		}
		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationSpecificEquipmentDtoList) {
			if (reservationSpecificEquipmentDto.getReservationDetailsCd() == null) {
				continue;
			}
			for (ReservationDetailsDto reservationDetailsDto : reservationDetailsDtoList) {

				if (reservationDetailsDto.getCompanyCd().equals(reservationSpecificEquipmentDto.getCompanyCd())
						&& reservationDetailsDto.getOfficeCd().equals(reservationSpecificEquipmentDto.getOfficeCd())
						&& reservationDetailsDto.getTermId().equals(reservationSpecificEquipmentDto.getTermId())
						&& reservationDetailsDto.getReservationCd()
								.equals(reservationSpecificEquipmentDto.getReservationCd())
						&& reservationDetailsDto.getReservationDetailsCd()
								.equals(reservationSpecificEquipmentDto.getReservationDetailsCd().longValue())) {
					reservationDetailsDto.getReservationSpecificEquipmentDtoItems()
							.add(reservationSpecificEquipmentDto);
				}
			}
		}
		this.goodsTantouReservationDetailsDtoItems = reservationDetailsDtoList;

		// 予約コースチケットに特定機材を設定
		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : salesCourseTicketsDetailsDtoList) {
			salesCourseTicketsDetailsDto
					.setReservationSpecificEquipmentDtoItems(new ArrayList<ReservationSpecificEquipmentDto>());
		}

		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationSpecificEquipmentDtoList) {
			if (reservationSpecificEquipmentDto.getSalesCourseTicketsNo() == null) {
				continue;
			}
			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : salesCourseTicketsDetailsDtoList) {
				if (salesCourseTicketsDetailsDto.getCompanyCd().equals(reservationSpecificEquipmentDto.getCompanyCd())
						&& salesCourseTicketsDetailsDto.getReserveOfficeCd()
								.equals(reservationSpecificEquipmentDto.getOfficeCd())
						&& salesCourseTicketsDetailsDto.getReserveTermId()
								.equals(reservationSpecificEquipmentDto.getTermId())
						&& salesCourseTicketsDetailsDto.getReservationCd()
								.equals(reservationSpecificEquipmentDto.getReservationCd())
						&& salesCourseTicketsDetailsDto.getSalesCourseTicketsNo()
								.equals(reservationSpecificEquipmentDto.getSalesCourseTicketsNo())
						&& salesCourseTicketsDetailsDto.getSalesRoundNo()
								.equals(reservationSpecificEquipmentDto.getRoundNo())) {
					salesCourseTicketsDetailsDto.getReservationSpecificEquipmentDtoItems()
							.add(reservationSpecificEquipmentDto);
				}
			}
		}
		this.selectedSalesCourseTicketsDetailsDtoItems = salesCourseTicketsDetailsDtoList;

			// 予約月会費に特定機材を設定
			for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : salesMonthlyMembershipFeeTicketsDtoList) {
				salesMonthlyMembershipFeeTicketsDto
						.setReservationSpecificEquipmentDtoItems(new ArrayList<ReservationSpecificEquipmentDto>());
			}

			for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationSpecificEquipmentDtoList) {
				if (reservationSpecificEquipmentDto.getSmmftSmmfgNo() == null) {
					continue;
				}
			for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : salesMonthlyMembershipFeeTicketsDtoList) {
				if (salesMonthlyMembershipFeeTicketsDto.getCompanyCd().equals(reservationSpecificEquipmentDto.getCompanyCd())
						&& salesMonthlyMembershipFeeTicketsDto.getReserveOfficeCd()
								.equals(reservationSpecificEquipmentDto.getOfficeCd())
						&& salesMonthlyMembershipFeeTicketsDto.getReserveTermId()
								.equals(reservationSpecificEquipmentDto.getTermId())
						&& salesMonthlyMembershipFeeTicketsDto.getReservationCd()
								.equals(reservationSpecificEquipmentDto.getReservationCd())
						&& salesMonthlyMembershipFeeTicketsDto.getSmmfgNo()
								.equals(reservationSpecificEquipmentDto.getSmmftSmmfgNo())
						&& salesMonthlyMembershipFeeTicketsDto.getSmmfpNo()
								.equals(reservationSpecificEquipmentDto.getSmmftSmmfpNo())
						&& salesMonthlyMembershipFeeTicketsDto.getSmmftNo()
								.equals(reservationSpecificEquipmentDto.getSmmftSmmftNo())
						&& salesMonthlyMembershipFeeTicketsDto.getRegistKbn()
								.equals(reservationSpecificEquipmentDto.getSmmftRegistKbn())
						&& salesMonthlyMembershipFeeTicketsDto.getOrgRoundNo()
								.equals(reservationSpecificEquipmentDto.getSmmftOrgRoundNo())) {
					salesMonthlyMembershipFeeTicketsDto.getReservationSpecificEquipmentDtoItems()
							.add(reservationSpecificEquipmentDto);
				}
			}
		}

		this.selectedSalesMonthlyMembershipFeeTicketsDtoItems = salesMonthlyMembershipFeeTicketsDtoList;

		this.officeCd = reservationDto.getOfficeCd();
		this.termId = reservationDto.getTermId();
		this.kaiinNo = reservationDto.getKaiinNo();
		this.reservationCd = reservationDto.getReservationCd();
		this.reservationDate = reservationDto.getReservationDate();
		this.reservationStartTime = reservationDto.getReservationStartTime();
		this.reservationEndTime = reservationDto.getReservationEndTime();
		this.staffViewStartDate = this.openDate;

		this.tantouIdItems = new ArrayList<HansokuUserExpReservationDto>();
		HansokuUserExpReservationDto hansokuUserExpReservationDto = null;
		for (ReservationStaffDto reservationStaffDto : reservationStaffDtoList) {
			if (!reservationStaffDto.getDeleteFlg()) {
				hansokuUserExpReservationDto = new HansokuUserExpReservationDto();
				hansokuUserExpReservationDto.setHaUserId(reservationStaffDto.getHaUserId());
				for (HansokuUserExpReservationDto dto : this.tantouReservationItems) {
					if (GrStr.compareString(reservationStaffDto.getHaUserId(), dto.getHaUserId())) {
						hansokuUserExpReservationDto.setHaUserName(dto.getHaUserName());
						break;
					}
				}
				hansokuUserExpReservationDto.setReservationStartTimeStr(
						GrDate.timestampToStr(reservationStaffDto.getReservationStartTime(), "HH:mm"));
				hansokuUserExpReservationDto.setReservationEndTimeStr(
						GrDate.timestampToStr(reservationStaffDto.getReservationEndTime(), "HH:mm"));
				if (!GrStr.isBlank(hansokuUserExpReservationDto.getHaUserId())) {
					this.tantouIdItems.add(hansokuUserExpReservationDto);
				}
			}
		}

		this.goodsIdItems = new ArrayList<String>();
		for (ReservationDetailsDto reservationDetailsDto : reservationDetailsDtoList) {
			this.goodsIdItems.add(reservationDetailsDto.getGoodsId());
		}

		// 予約チェック
		if (!validate()) {
			if (!GrStr.isBlank(this.alertMessage)) {
				this.alertMessageFlg = true;
			}
			return null;
		}

		//変更前予約
		ReservationDto preReservationDto = null;

		//予約変更履歴カスタマイズ判定
		if (this.hmCommonLogic.isCustomizeReservationChangeLog(reservationDto.getCompanyCd())) {

			/* #2825 ryu_noguchi add */
			reservationDto.setMailSendFlg(this.mailSendflg);
			/* #2825 ryu_noguchi add */
    		//変更前予約
			preReservationDto = this.hmma02800Logic.getReservationDto(reservationDto.getCompanyCd(),
					reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());

    		//以前の履歴が登録されていない
    		int nextChangeLogNo = this.hmma02800Logic.reservationChangeLogDao.selectNextChangeLogNo(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
    		if (nextChangeLogNo == 1) {
    			//比較のため変更前の予約を登録しておく
        		this.hmma02800Logic.insertReservationChangeLog(9,
        				null, preReservationDto,
        				null, reservationDetailsDtoList, null, salesCourseTicketsDetailsDtoList, null, salesMonthlyMembershipFeeTicketsDtoList, this.getHansokuUserDto());
    		}

		}

		if (isCreateNewReservation) {
			// 予約登録
			this.hmma02800Logic.registReservation(waitingCancelReservationDto, reservationDto, reservationDetailsDtoList, salesCourseTicketsDetailsDtoList, salesMonthlyMembershipFeeTicketsDtoList, reservationSpecificEquipmentDtoList, reservationStaffDtoList);
		} else {
			// 予約更新
			this.hmma02800Logic.updateReservation(reservationDto);

			// 予約詳細更新
			if (updateReservationDetailsDtoList != null) {
				for (ReservationDetailsDto reservationDetailsDto : updateReservationDetailsDtoList) {
					this.hmma02800Logic.updateReservationDetails(reservationDetailsDto);
				}
			}

			// スタッフ予約登録、更新
			for (ReservationStaffDto reservationStaffDto : insertReservationStaffDtoList) {
				this.hmma02800Logic.insertReservationStaff(reservationStaffDto);
			}
			for (ReservationStaffDto reservationStaffDto : updateReservationStaffDtoList) {
				this.hmma02800Logic.updateReservationStaff(reservationStaffDto);
			}

			// 予約特定機材更新
			if (updateReservationSpecificEquipmentDtoList != null) {
				for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : updateReservationSpecificEquipmentDtoList) {
					this.hmma02800Logic.updateReservationSpecificEquipment(reservationSpecificEquipmentDto);
				}
			}

			//予約変更履歴（商品、コースチケットに変更は無いので、変更前、変更後は同じものを渡す）
			this.hmma02800Logic.insertReservationChangeLog(2,
					preReservationDto, reservationDto,
					reservationDetailsDtoList, reservationDetailsDtoList, salesCourseTicketsDetailsDtoList, salesCourseTicketsDetailsDtoList, salesMonthlyMembershipFeeTicketsDtoList, salesMonthlyMembershipFeeTicketsDtoList,  this.getHansokuUserDto());
		}

//		// 予約確認表作成
		this.createReservationTable(true, isCreateNewReservation);

		this.onDragTantouReservationIndex = null;
		this.onDragReservationIndex = null;
		this.onDragNotSetReservationIndex = null;
		this.onDragPositionTop = null;
		this.onDragPositionLeft = null;
		this.onDragWaitingCancelReservationIndex = null;

		return null;
	}

	/**
	 *
	 * @return 業種コード
	 */
	public Integer ajaxReservationStaffCount() {
		return this.hmma02800Logic.getReservationStaffCount(ajaxCompanyCd, ajaxOfficeCd, ajaxTermId, ajaxReservationCd);
	}

	@Override
	protected void initializeData() throws IOException, Exception {
		// TODO 自動生成されたメソッド・スタブ

	}

	@Override
	protected Hmma028RegistReservationLogic getLogicClass() {
		return hmma02800Logic;
	}

	/**
	 * CTI着信からの起動か否か
	 *
	 * @return
	 */
	public boolean isAutoOpenReservation() {
		if (GrStr.isBlank(this.ctiTelNo)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * true 予約表 マスターデータがスタッフ別VIEW
	 *
	 * @param viewKbn
	 * @return
	 */
	protected boolean isMasterStaffView() {

		return this.hmma02800Logic.isStaffView(this.masterViewKbn);
	}

	/**
	 * true 予約表 マスターデータが商品部門別VIEW
	 *
	 * @param viewKbn
	 * @return
	 */
	public boolean isMasterGoodsSectionView() {

		return this.hmma02800Logic.isGoodsSectionView(this.masterViewKbn);
	}

	/**
	 * true 予約表 スタッフ別VIEW
	 *
	 * @return
	 */
	public boolean isStaffView() {
		return this.hmma02800Logic.isStaffView(this.viewKbn);
	}

	/**
	 * true 予約表 商品部門別VIEW
	 *
	 * @return
	 */
	public boolean isGoodsSectionView() {
		return this.hmma02800Logic.isGoodsSectionView(this.viewKbn);
	}

	/**
	 * スタッフ別VIEW 縦軸 予約日付
	 *
	 * @return
	 */
	@TimestampConverter(pattern = "MM月dd日")
	public Timestamp getstaffViewReservationDate() {
		return this.tantouReservationItems.get(this.tantouReservationIndex).getReservationDate();
	}

	/**
	 * スタッフ別VIEW 縦軸 予約日付（曜日）
	 *
	 * @return
	 */
	public String getstaffViewReservationDateWeek() {
		return GrDate.getDayOfWeek(this.tantouReservationItems.get(this.tantouReservationIndex).getReservationDate());
	}

	/**
	 * スタッフ別VIEW 縦軸 予約日付（曜日色）
	 *
	 * @return
	 */
	public String getstaffViewReservationDateWeekStyleClass() {

		String weekNumber = GrDate
				.getDayOfWeekNumber(this.tantouReservationItems.get(this.tantouReservationIndex).getReservationDate());

		// 日曜
		if ("1".equals(weekNumber)) {
			return "week_color_sun";
		} else if ("7".equals(weekNumber)) {
			// 土曜
			return "week_color_sta";
		} else {
			return "";
		}
	}

	/**
	 * 予約表示開始日
	 *
	 * @return
	 */
	public String getstaffViewReservationDateFrom() {
		return GrDate.timestampToStr(this.openDate, "yyyy/MM/dd") + "(" + GrDate.getDayOfWeek(this.openDate) + ")";
	}

	/**
	 * 予約表示終了日
	 *
	 * @return
	 */
	public String getstaffViewReservationDateTo() {
		Timestamp rd = this.hmma02800Logic.staffViewDispDateTo(this.openDate);
		return GrDate.timestampToStr(rd, "yyyy/MM/dd") + "(" + GrDate.getDayOfWeek(rd) + ")";
	}

	/**
	 * 開始日時、終了日時の日付を第一引数の日付に変更する 開始時間はドラッグ先の時間 終了時間は開始から終了までの経過時間
	 *
	 * @param targetDate
	 *            変更日付
	 * @param startDate
	 *            変更前開始日時
	 * @param endDate
	 *            変更前終了日時
	 * @param dragTime
	 *            ドラッグ位置の時間
	 * @return 0番目：変更後開始日付、1番目：変更後終了日付
	 */
	private Timestamp[] changeDate(Timestamp targetDate, Timestamp startDateTime, Timestamp endDateTime,
			Timestamp dragTime) {

		Timestamp[] rDate = new Timestamp[2];

		String rDtyyyymmdd = null;
		// ドラッグ先が当日
		if (isTodayReservation(dragTime)) {
			rDtyyyymmdd = GrDate.timestampToStr(targetDate, "yyyy-MM-dd");
		} else {
			// 翌日
			rDtyyyymmdd = GrDate.timestampToStr(GrDate.addDate(targetDate, 1), "yyyy-MM-dd");
		}

		int opeMin = GrDate.differenceMinutes(endDateTime, startDateTime);
		String sthhmmss = GrDate.timestampToStr(dragTime, "HH:mm:ss");
		rDate[0] = GrDate.strToTimestamp(rDtyyyymmdd + sthhmmss, "yyyy-MM-dd" + "HH:mm:ss");

		rDate[1] = GrDate.addMinuteTimestamp(rDate[0], opeMin);

		return rDate;
	}

	/**
	 * 時間(xx:00)グレー表示
	 *
	 * @return
	 */
	public String gettimelyJustSelectClass() {

		return "timelyDiv"
				+ this.getReserveClassTimelySelect(this.tantouReservationItems.get(this.tantouReservationIndex),
						this.timelyItems.get(this.timelyIndex), false);
	}

	/**
	 * 時間(xx:30)グレー表示
	 *
	 * @return
	 */
	public String gettimelyHalfSelectClass() {

		return "timelyDiv"
				+ this.getReserveClassTimelySelect(this.tantouReservationItems.get(this.tantouReservationIndex),
						this.timelyItems.get(this.timelyIndex), true);
	}

	/**
	 * WEB予約枠の色 時間(xx:00)グレー表示
	 *
	 * @return クラス名
	 */
	public String gettimelyJustWebSelectClass() {

		String ngReserve = this.getReserveClassTimelySelect(
				this.tantouReservationItems.get(this.tantouReservationIndex), this.timelyItems.get(this.timelyIndex),
				false);
		if (!GrStr.isBlank(ngReserve)) {
			return "timelyDiv" + ngReserve;
		} else {
			// 休日グレーダウン対応
			if (this.tantouReservationItems.get(this.tantouReservationIndex).isImpossibleReserveDate()) {
				return "timelyDiv timelyJustDivNormal";
			} else {
				return "timelyDiv timelyJustDivDisable";
			}
		}
	}

	/**
	 * WEB予約枠の色 時間(xx:30)グレー表示
	 *
	 * @return クラス名
	 */
	public String gettimelyHalfWebSelectClass() {

		String ngReserve = this.getReserveClassTimelySelect(
				this.tantouReservationItems.get(this.tantouReservationIndex), this.timelyItems.get(this.timelyIndex),
				true);
		if (!GrStr.isBlank(ngReserve)) {
			return "timelyDiv" + ngReserve;
		} else {
			// 休日グレーダウン対応
			if (this.tantouReservationItems.get(this.tantouReservationIndex).isImpossibleReserveDate()) {
				return "timelyDiv timelyHalfDivNormal";
			} else {
				return "timelyDiv timelyHalfDivDisable";
			}
		}
	}

	/**
	 * 予約不可なら" noReserve"を返す
	 *
	 * @param hansokuUserExpReservationDto
	 *            予約表の縦軸
	 * @param timelyDto
	 *            横軸時間枠
	 * @param halfFlg
	 *            00分の枠ならfalse、30分枠ならtrue
	 * @return
	 */
	private String getReserveClassTimelySelect(HansokuUserExpReservationDto hansokuUserExpReservationDto,
			TimelyDto timelyDto, boolean halfFlg) {

		String okReserve = "";
		String ngReserve = " ngReserve";

		// 休日（trでグレーにしてる）
		if (!hansokuUserExpReservationDto.isImpossibleReserveDate()) {
			return okReserve;
		}

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			// 営業時間外
			if (!this.isOpenTime(hansokuUserExpReservationDto, timelyDto, halfFlg, true)) {
				return ngReserve;
			}
		}

		return okReserve;
	}

	/**
	 * 性別 ICON 切替 ダイナミックプロパティ
	 *
	 * @return cssクラス名
	 */
	public String getIcoSexStyleClass() {

		if (GrStr.isBlank(this.haUserSex)) {
			return ICO_SEX_EP_OTHER;
		} else if (HmConst.SEX_MAN.equals(this.haUserSex)) {
			return ICO_SEX_EP_MAN;
		} else if (HmConst.SEX_WOMAN.equals(this.haUserSex)) {
			return ICO_SEX_EP_WOMAN;
		} else {
			return ICO_SEX_EP_OTHER;
		}
	}

	/**
	 * 営業時間内ならtrue
	 *
	 * @param hansokuUserExpReservationDto
	 *            予約表の縦軸
	 * @param timelyDto
	 *            横軸時間枠
	 * @param halfFlg
	 *            00分の枠ならfalse、30分枠ならtrue
	 * @param endCheckFlg
	 *            trueで営業終了後もチェックする
	 * @return
	 */
	private boolean isOpenTime(HansokuUserExpReservationDto hansokuUserExpReservationDto, TimelyDto timelyDto,
			boolean halfFlg, boolean endCheckFlg) {

		// 営業開始日時（30分丸めで比較）
		String pStartDate = GrDate.timestampToStr(hansokuUserExpReservationDto.getpStartDateRound30Min(),
				"yyyyMMdd HH:mm");
		// 営業終了日時
		String pEndDate = GrDate.timestampToStr(hansokuUserExpReservationDto.getpEndDate(), "yyyyMMdd HH:mm");

		// 予約日
		Timestamp rd = hansokuUserExpReservationDto.getReservationDate();
		// 時間が翌日
		if (!GrDate.timestampToStr(this.openDate, "yyyyMMdd")
				.equals(GrDate.timestampToStr(timelyDto.getTimely(), "yyyyMMdd"))) {
			rd = GrDate.addDate(rd, 1);
		}
		// 枠の日時
		String dt = null;
		if (halfFlg) {
			dt = GrDate.timestampToStr(rd, "yyyyMMdd") + " " + GrDate.timestampToStr(timelyDto.getTimely(), "HH:30");
		} else {
			dt = GrDate.timestampToStr(rd, "yyyyMMdd") + " " + GrDate.timestampToStr(timelyDto.getTimely(), "HH:00");
		}

		// 営業開始前
		if (dt.compareTo(pStartDate) < 0) {
			return false;
		}
		// 営業終了後
		if (endCheckFlg && dt.compareTo(pEndDate) >= 0) {
			return false;
		}

		return true;
	}

	/**
	 * 営業開始前チェックエラーのalert
	 *
	 * @param hansokuUserExpReservationDto
	 *            予約表の縦軸
	 * @param timelyDto
	 *            横軸時間枠
	 * @param halfFlg
	 *            00分の枠ならfalse、30分枠ならtrue
	 * @return
	 */
	private String preOpenCheckAlert(HansokuUserExpReservationDto hansokuUserExpReservationDto, TimelyDto timelyDto,
			boolean halfFlg) {

		// スタッフ別VIEW、かつ営業時間前
		if (this.hmma02800Logic.isStaffView(this.viewKbn)
				&& !isOpenTime(hansokuUserExpReservationDto, timelyDto, halfFlg, false)) {
			return "alert('営業開始前の予約は登録できません。' );";
		}
		return "";
	}

	/**
	 * 時間枠が当日分ならtrue
	 *
	 * @param timelyDto
	 *            横軸時間枠
	 * @return
	 */
	private boolean isTodayReservation(Timestamp ts) {

		if (GrDate.timestampToStr(this.openDate, "yyyyMMdd").equals(GrDate.timestampToStr(ts, "yyyyMMdd"))) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * スタッフ別VIEW以外ならtrue、スタッフ別VIEWでスタッフの対応可能人数が1以上ならtrue
	 *
	 * （スタッフ別VIEWで対応可能人数0なら対象予約日の帯を非表示にする）
	 *
	 * @return
	 */
	public boolean isExceptStaffViewOrStaffViewCapacitEnable() {

		// スタッフ別VIEW以外ならtrue
		if (!this.hmma02800Logic.isStaffView(this.viewKbn)) {
			return true;
		} else {
			// 対応可能人数が1以上、または登録済みの予約有りならtrue
			if (this.tantouReservationItems.get(this.tantouReservationIndex).getReservationCapacity() >= 1
					|| (this.tantouReservationItems.get(this.tantouReservationIndex).getReservationItems() != null
							&& this.tantouReservationItems.get(this.tantouReservationIndex).getReservationItems()
									.size() > 0)) {
				return true;
			} else {
				return false;
			}
		}
	}

	/**
	 * スタッフ別VIEW スタッフ選択リストにスタッフが無い
	 *
	 * @return
	 */
	public boolean isZeroChoiceHaUserIdItems() {

		if (this.choiceHaUserIdItems == null || this.choiceHaUserIdItems.size() == 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品部門別VIEW 商品部門選択リストに商品部門が無い
	 *
	 * @return
	 */
	public boolean isZeroChoiceGoodsSectionCdItems() {

		if (this.choiceGoodsSectionCdItems == null || this.choiceGoodsSectionCdItems.size() == 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品部門別VIEW 商品部門選択
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<?> doChoiceGoodsSectionCd() throws Exception {

		// 予約確認表作成
		this.createReservationTable(true, false);
		return null;
	}

	/**
	 * スタッフ名
	 *
	 * @return
	 */
	public String getStaffName() {
		return this.hmma02800Logic.getNameShort(
				this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserName(),
				this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserNameShort());
	}

	/**
	 * スタッフ休日情報VIEW
	 *
	 * @return
	 */
	public String getstaffHoliStyleClass() {

		// 通常表示時
		if (!this.hmma02800Logic.isStaffView(this.viewKbn)) {
			// 店舗が当日休日ならスタッフ全員グレーアウト表示にするため休日予約不可フラグを上書き
			if (this.tenpoHolidayFlg) {
				this.tantouReservationItems.get(this.tantouReservationIndex).setImpossibleReserveDate(false);
			}
			if (this.tantouReservationItems.get(this.tantouReservationIndex).isImpossibleReserveDate()) {
				return null;
			} else {
				return STAFF_HOLIDAY;
			}
			// スタッフ別表示時
		} else {

			if (this.tantouReservationItems.get(this.tantouReservationIndex).isImpossibleReserveDate()) {
				return null;
			} else {
				return STAFF_HOLIDAY;
			}
		}
	}

	/**
	 * スタッフ未設定店舗休日情報VIEW
	 *
	 * @return
	 */
	public String getmisetteiStaffHoliStyleClass() {

		// 店舗が当日休日ならグレーアウト表示
		if (this.tenpoHolidayFlg) {
			return STAFF_HOLIDAY;
			// 当日休日ではないとき通常表示
		} else {
			return null;
		}
	}

	/**
	 * 担当者シフト勤務開始時間情報VIEW
	 *
	 * @return
	 */
	public String getstaffShiftStartStyleClass() {
		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);
					//シフトを取得

			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
				this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);
			if(this.workdayItems.size() != 0)
			{
				 return STAFF_SHIFT_START;

			} else {
				return null;
			}
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);
			if(this.workdayItems.size() != 0){
				 return STAFF_SHIFT_START;

			} else {
				return null;
			}
		}
	}

	/**
	 * スタッフ休憩時間情報VIEW
	 *
	 * @return
	 */
	public String getstaffRestTimeStyleClass() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				return STAFF_SHIFT;

			} else {
				return null;
			}
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				return STAFF_SHIFT;

			} else {
				return null;
			}
		}
	}

	/**
	 * 担当者シフト勤務終了時間情報VIEW
	 *
	 * @return
	 */
	public String getstaffShiftEndStyleClass() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);
			if(this.workdayItems.size() != 0){
				return STAFF_SHIFT_END;

			} else {
				return null;
			}
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);
			if(this.workdayItems.size() != 0){
				return STAFF_SHIFT_END;

			} else {
				return null;
			}
		}
	}

	public String getstaffRestTime2Style() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			//選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);

			this.workdayIndex = 0;
			if(this.workdayItems.size() != 0){
				if(this.workdayItems.get(workdayIndex).getHuhRestStartTime2() != null){

					// 営業開始日時
					// スタッフ別VIEW
					Timestamp openTime = GrDate.addDate(this.startTime, this.tantouReservationIndex);

					// 営業終了日時
					ChangeDateTimeDto dto = this.hmma02800Logic.getStartEndDto(companyCd, officeCd, GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekInt(targetDate).toString());

					Timestamp endDate = dto.getpEndDate();
					Timestamp closeTime = GrDate.combineDateTime(targetDate,
							endDate, "yyyy-MM-dd" + "HH:mm:ss");

					Timestamp stTime = GrDate.combineDateTime(targetDate, this.workdayItems.get(this.workdayIndex).getHuhRestStartTime2(), "yyyy-MM-dd" + "HH:mm:ss");
					Timestamp enTime = GrDate.combineDateTime(targetDate, this.workdayItems.get(this.workdayIndex).getHuhRestEndTime2(), "yyyy-MM-dd" + "HH:mm:ss");

					// 休憩終了時間が営業終了時間を超えていない場合
					if(closeTime.compareTo(enTime) >= 0) {
						int opeMin = GrDate.differenceMinutes(enTime, stTime);
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMin = opeMin + 1;
						Integer leftTime =endMin;

						Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";

					} else {
						// 休憩終了時間が営業終了時間を超えている場合
						// 営業終了時間＋1時間
						int closeWidth = this.timelyItems.size() * TIME_LINE_WIDTH + 1;
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMinit = closeWidth + 1;
						Integer leftTime =endMin;

						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer width = Double.valueOf(widthMinit - left).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					}
				} else {
					return null;
				}

			} else {
				return null;
			}
		} else {
			//選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);

			this.workdayIndex = 0;
			if(this.workdayItems.size() != 0){
				if(this.workdayItems.get(workdayIndex).getHuhRestStartTime2() != null){

					// 営業開始日時
					Timestamp openTime = this.startTime;

					// 営業終了日時
					ChangeDateTimeDto dto = this.hmma02800Logic.getStartEndDto(companyCd, officeCd, GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekInt(this.openDate).toString());

					Timestamp endDate = dto.getpEndDate();
					Timestamp closeTime = GrDate.combineDateTime(this.openDate,
							endDate, "yyyy-MM-dd" + "HH:mm:ss");

					Timestamp stTime = GrDate.combineDateTime(this.openDate, this.workdayItems.get(this.workdayIndex).getHuhRestStartTime2(), "yyyy-MM-dd" + "HH:mm:ss");
					Timestamp enTime = GrDate.combineDateTime(this.openDate, this.workdayItems.get(this.workdayIndex).getHuhRestEndTime2(), "yyyy-MM-dd" + "HH:mm:ss");

					// 休憩終了時間が営業終了時間を超えていない場合
					if(closeTime.compareTo(enTime) >= 0) {
						int opeMin = GrDate.differenceMinutes(enTime, stTime);
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMin = opeMin + 1;
						Integer leftTime =endMin;

						Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";

					} else {
						// 休憩終了時間が営業終了時間を超えている場合
						// 営業終了時間＋1時間
						int closeWidth = this.timelyItems.size() * TIME_LINE_WIDTH + 1;
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMinit = closeWidth + 1;
						Integer leftTime =endMin;

						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer width = Double.valueOf(widthMinit - left).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					}
				} else {
					return null;
				}

			} else {
				return null;
			}
		}
	}

	public String getstaffRestTime2StyleClass() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				return STAFF_SHIFT;

			} else {
				return null;
			}
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				return STAFF_SHIFT;

			} else {
				return null;
			}
		}
	}

	public String getstaffRestTime3Style() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			//選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);

			this.workdayIndex = 0;
			if(this.workdayItems.size() != 0){
				if(this.workdayItems.get(workdayIndex).getHuhRestStartTime3() != null){

					// 営業開始日時
					// スタッフ別VIEW
					Timestamp openTime = GrDate.addDate(this.startTime, this.tantouReservationIndex);

					// 営業終了日時
					ChangeDateTimeDto dto = this.hmma02800Logic.getStartEndDto(companyCd, officeCd, GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekInt(targetDate).toString());

					Timestamp endDate = dto.getpEndDate();
					Timestamp closeTime = GrDate.combineDateTime(targetDate,
							endDate, "yyyy-MM-dd" + "HH:mm:ss");

					Timestamp stTime = GrDate.combineDateTime(targetDate, this.workdayItems.get(this.workdayIndex).getHuhRestStartTime3(), "yyyy-MM-dd" + "HH:mm:ss");
					Timestamp enTime = GrDate.combineDateTime(targetDate, this.workdayItems.get(this.workdayIndex).getHuhRestEndTime3(), "yyyy-MM-dd" + "HH:mm:ss");

					// 休憩終了時間が営業終了時間を超えていない場合
					if(closeTime.compareTo(enTime) >= 0) {
						int opeMin = GrDate.differenceMinutes(enTime, stTime);
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMin = opeMin + 1;
						Integer leftTime =endMin;

						Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";

					} else {
						// 休憩終了時間が営業終了時間を超えている場合
						// 営業終了時間＋1時間
						int closeWidth = this.timelyItems.size() * TIME_LINE_WIDTH + 1;
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMinit = closeWidth + 1;
						Integer leftTime =endMin;

						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer width = Double.valueOf(widthMinit - left).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					}
				} else {
					return null;
				}

			} else {
				return null;
			}
		} else {
			//選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);

			this.workdayIndex = 0;
			if(this.workdayItems.size() != 0){
				if(this.workdayItems.get(workdayIndex).getHuhRestStartTime3() != null){

					// 営業開始日時
					Timestamp openTime = this.startTime;

					// 営業終了日時
					ChangeDateTimeDto dto = this.hmma02800Logic.getStartEndDto(companyCd, officeCd, GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekInt(this.openDate).toString());

					Timestamp endDate = dto.getpEndDate();
					Timestamp closeTime = GrDate.combineDateTime(this.openDate,
							endDate, "yyyy-MM-dd" + "HH:mm:ss");

					Timestamp stTime = GrDate.combineDateTime(this.openDate, this.workdayItems.get(this.workdayIndex).getHuhRestStartTime3(), "yyyy-MM-dd" + "HH:mm:ss");
					Timestamp enTime = GrDate.combineDateTime(this.openDate, this.workdayItems.get(this.workdayIndex).getHuhRestEndTime3(), "yyyy-MM-dd" + "HH:mm:ss");

					// 休憩終了時間が営業終了時間を超えていない場合
					if(closeTime.compareTo(enTime) >= 0) {
						int opeMin = GrDate.differenceMinutes(enTime, stTime);
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMin = opeMin + 1;
						Integer leftTime =endMin;

						Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";

					} else {
						// 休憩終了時間が営業終了時間を超えている場合
						// 営業終了時間＋1時間
						int closeWidth = this.timelyItems.size() * TIME_LINE_WIDTH + 1;
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMinit = closeWidth + 1;
						Integer leftTime =endMin;

						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer width = Double.valueOf(widthMinit - left).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					}
				} else {
					return null;
				}

			} else {
				return null;
			}
		}
	}

	public String getstaffRestTime3StyleClass() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				return STAFF_SHIFT;

			} else {
				return null;
			}
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				return STAFF_SHIFT;

			} else {
				return null;
			}
		}
	}

	/**
	 * スタッフ予約不可時間1情報VIEW
	 *
	 * @return
	 */
	public String getstaffImpossibleTime1StyleClass() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);
			if(this.workdayItems.size() != 0){
				return STAFF_SHIFT;

			} else {
				return null;
			}
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);
			if(this.workdayItems.size() != 0){
				return STAFF_SHIFT;

			} else {
				return null;
			}
		}
	}

	/**
	 * スタッフ予約不可時間2情報VIEW
	 *
	 * @return
	 */
	public String getstaffImpossibleTime2StyleClass() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);
			if(this.workdayItems.size() != 0){
				return STAFF_SHIFT;

			} else {
				return null;
			}
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);
			if(this.workdayItems.size() != 0){
				return STAFF_SHIFT;

			} else {
				return null;
			}
		}
	}

	/**
	 * スタッフ折衝・その他時間情報VIEW
	 *
	 * @return
	 */
	public String getstaffOtherTimeStyleClass() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);
			if(this.workdayItems.size() != 0){
				return STAFF_SHIFT;

			} else {
				return null;
			}
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);
			if(this.workdayItems.size() != 0){
				return STAFF_SHIFT;

			} else {
				return null;
			}
		}
	}

	/**
	 * 担当者シフト勤務開始時間のStyle設定（表示場所、横サイズ設定）
	 *
	 * @return
	 */
	public String getstaffShiftStartStyle() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			//選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);;
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);

			if(this.workdayItems.size() != 0){

				this.workdayIndex = 0;
				// 営業開始日時
				// スタッフ別VIEW
				Timestamp openTime = GrDate.addDate(this.startTime, this.tantouReservationIndex);

				// 勤務開始時間
				Timestamp stTime = GrDate.combineDateTime(targetDate,
						this.workdayItems.get(this.workdayIndex).getHuhWorkStartTime(), "yyyy-MM-dd" + "HH:mm:ss");

				// 開始位置は営業開始時間なので0をセット
				Integer sTime = 0;

				int opeMin = GrDate.differenceMinutes(stTime, openTime);
				// 営業開始時間と勤務開始時間が一緒の場合
				if(opeMin == 0) {
					double widthMin = opeMin;

					Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
					Integer left = Double.valueOf(sTime.doubleValue() * H_RATE).intValue();
					Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
					Integer height = rc * TIME_LINE_HEIGHT - 1;

					return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
				} else {
					double widthMin = opeMin + 1;

					Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
					Integer left = Double.valueOf(sTime.doubleValue() * H_RATE).intValue();
					Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
					Integer height = rc * TIME_LINE_HEIGHT - 1;

					return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
				}

			} else {

				return null;
			}
		} else {
			//選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);;
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);

			if(this.workdayItems.size() != 0){

				this.workdayIndex = 0;
				// 営業開始日時
				Timestamp openTime = this.startTime;
				// 勤務開始時間
				Timestamp stTime = GrDate.combineDateTime(this.openDate,
						this.workdayItems.get(this.workdayIndex).getHuhWorkStartTime(), "yyyy-MM-dd" + "HH:mm:ss");

				// 開始位置は営業開始時間なので0をセット
				Integer sTime = 0;

				int opeMin = GrDate.differenceMinutes(stTime, openTime);
				// 営業開始時間と勤務開始時間が一緒の場合
				if(opeMin == 0) {
					double widthMin = opeMin;

					Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
					Integer left = Double.valueOf(sTime.doubleValue() * H_RATE).intValue();
					Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
					Integer height = rc * TIME_LINE_HEIGHT - 1;

					return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
				} else {
					double widthMin = opeMin + 1;

					Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
					Integer left = Double.valueOf(sTime.doubleValue() * H_RATE).intValue();
					Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
					Integer height = rc * TIME_LINE_HEIGHT - 1;

					return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
				}

			} else {

				return null;
			}
		}
	}

	/**
	 * 担当者休憩時間のStyle設定（表示場所、横サイズ設定）
	 *
	 * @return
	 */
	public String getstaffRestTimeStyle() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			//選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);

			this.workdayIndex = 0;
			if(this.workdayItems.size() != 0){
				if(this.workdayItems.get(workdayIndex).getHuhRestStartTime() != null){

					// 営業開始日時
					// スタッフ別VIEW
					Timestamp openTime = GrDate.addDate(this.startTime, this.tantouReservationIndex);

					// 営業終了日時
					ChangeDateTimeDto dto = this.hmma02800Logic.getStartEndDto(companyCd, officeCd, GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekInt(targetDate).toString());

					Timestamp endDate = dto.getpEndDate();
					Timestamp closeTime = GrDate.combineDateTime(targetDate,
							endDate, "yyyy-MM-dd" + "HH:mm:ss");

					Timestamp stTime = GrDate.combineDateTime(targetDate, this.workdayItems.get(this.workdayIndex).getHuhRestStartTime(), "yyyy-MM-dd" + "HH:mm:ss");
					Timestamp enTime = GrDate.combineDateTime(targetDate, this.workdayItems.get(this.workdayIndex).getHuhRestEndTime(), "yyyy-MM-dd" + "HH:mm:ss");

					// 休憩終了時間が営業終了時間を超えていない場合
					if(closeTime.compareTo(enTime) >= 0) {
						int opeMin = GrDate.differenceMinutes(enTime, stTime);
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMin = opeMin + 1;
						Integer leftTime =endMin;

						Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";

					} else {
						// 休憩終了時間が営業終了時間を超えている場合
						// 営業終了時間＋1時間
						int closeWidth = this.timelyItems.size() * TIME_LINE_WIDTH + 1;
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMinit = closeWidth + 1;
						Integer leftTime =endMin;

						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer width = Double.valueOf(widthMinit - left).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					}
				} else {
					return null;
				}

			} else {
				return null;
			}
		} else {
			//選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);

			this.workdayIndex = 0;
			if(this.workdayItems.size() != 0){
				if(this.workdayItems.get(workdayIndex).getHuhRestStartTime() != null){

					// 営業開始日時
					Timestamp openTime = this.startTime;

					// 営業終了日時
					ChangeDateTimeDto dto = this.hmma02800Logic.getStartEndDto(companyCd, officeCd, GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekInt(this.openDate).toString());

					Timestamp endDate = dto.getpEndDate();
					Timestamp closeTime = GrDate.combineDateTime(this.openDate,
							endDate, "yyyy-MM-dd" + "HH:mm:ss");

					Timestamp stTime = GrDate.combineDateTime(this.openDate, this.workdayItems.get(this.workdayIndex).getHuhRestStartTime(), "yyyy-MM-dd" + "HH:mm:ss");
					Timestamp enTime = GrDate.combineDateTime(this.openDate, this.workdayItems.get(this.workdayIndex).getHuhRestEndTime(), "yyyy-MM-dd" + "HH:mm:ss");

					// 休憩終了時間が営業終了時間を超えていない場合
					if(closeTime.compareTo(enTime) >= 0) {
						int opeMin = GrDate.differenceMinutes(enTime, stTime);
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMin = opeMin + 1;
						Integer leftTime =endMin;

						Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";

					} else {
						// 休憩終了時間が営業終了時間を超えている場合
						// 営業終了時間＋1時間
						int closeWidth = this.timelyItems.size() * TIME_LINE_WIDTH + 1;
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMinit = closeWidth + 1;
						Integer leftTime =endMin;

						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer width = Double.valueOf(widthMinit - left).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					}
				} else {
					return null;
				}

			} else {
				return null;
			}
		}
	}

	/**
	 * 担当者シフト勤務終了時間のStyle設定（表示場所、横サイズ設定）
	 *
	 * @return
	 */
	public String getstaffShiftEndStyle() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);

			//選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);

			if(this.workdayItems.size() != 0){

				this.workdayIndex = 0;
				// 営業開始日時
				// スタッフ別VIEW
				Timestamp openTime = GrDate.addDate(this.startTime, this.tantouReservationIndex);

				// 営業終了日時
				// スタッフ別VIEW
				Timestamp endTime = GrDate.addDate(this.endTime, this.tantouReservationIndex);

				Timestamp enTime = GrDate.combineDateTime(targetDate,
						this.workdayItems.get(this.workdayIndex).getHuhWorkEndTime(), "yyyy-MM-dd" + "HH:mm:ss");

				int opeMin = GrDate.differenceMinutes(endTime, enTime);
				int endMin = GrDate.differenceMinutes(enTime, openTime);

				double widthMin = opeMin + 1;
				Integer leftTime =endMin;

				Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
				Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
				Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
				Integer height = rc * TIME_LINE_HEIGHT - 1;

				return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
			} else {
				return null;
			}
		} else {
			//選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);

			if(this.workdayItems.size() != 0){

				this.workdayIndex = 0;
				// 営業開始日時
				Timestamp openTime = this.startTime;

				// 営業終了日時
				Timestamp endTime = this.endTime;
				Timestamp enTime = GrDate.combineDateTime(this.openDate,
						this.workdayItems.get(this.workdayIndex).getHuhWorkEndTime(), "yyyy-MM-dd" + "HH:mm:ss");

				int opeMin = GrDate.differenceMinutes(endTime, enTime);
				int endMin = GrDate.differenceMinutes(enTime, openTime);

				double widthMin = opeMin + 1;
				Integer leftTime =endMin;

				Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
				Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
				Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
				Integer height = rc * TIME_LINE_HEIGHT - 1;

				return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
			} else {
				return null;
			}
		}
	}

	/**
	 * 担当者予約不可時間1のStyle設定（表示場所、横サイズ設定）
	 *
	 * @return
	 */
	public String getstaffImpossibleTime1Style() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			//選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			targetCal.add(Calendar.DATE, this.tantouReservationIndex);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);

			this.workdayIndex = 0;
			if(this.workdayItems.size() != 0){
				if(this.workdayItems.get(workdayIndex).getHuhReservationImpossibleFirstStartTime() != null){

					// 営業開始日時
					// スタッフ別VIEW
					Timestamp openTime  = GrDate.addDate(this.startTime, this.tantouReservationIndex);

					// 営業終了日時
					ChangeDateTimeDto dto = this.hmma02800Logic.getStartEndDto(companyCd, officeCd, GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekInt(targetDate).toString());

					Timestamp endDate = dto.getpEndDate();
					Timestamp closeTime = GrDate.combineDateTime(targetDate,
							endDate, "yyyy-MM-dd" + "HH:mm:ss");

					// 予約不可1開始時間
					Timestamp stTime = GrDate.combineDateTime(targetDate,
							this.workdayItems.get(this.workdayIndex).getHuhReservationImpossibleFirstStartTime(), "yyyy-MM-dd" + "HH:mm:ss");
					// 予約不可1終了時間
					Timestamp enTime = GrDate.combineDateTime(targetDate,
							this.workdayItems.get(this.workdayIndex).getHuhReservationImpossibleFirstEndTime(), "yyyy-MM-dd" + "HH:mm:ss");

					// 予約不可時間1が営業終了時間を超えていない場合
					if(closeTime.compareTo(enTime) >= 0) {
						int opeMin = GrDate.differenceMinutes(enTime, stTime);
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMin = opeMin + 1;
						Integer leftTime =endMin;

						Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					} else {
						// 予約不可時間1が営業終了時間を超えている場合
						// 営業終了時間＋1時間
						int closeWidth = this.timelyItems.size() * TIME_LINE_WIDTH + 1;
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMinit = closeWidth + 1;
						Integer leftTime =endMin;

						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer width = Double.valueOf(widthMinit - left).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					}
				} else {
					return null;
				}

			} else {
				return null;
			}
		} else {
			//選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);

			this.workdayIndex = 0;
			if(this.workdayItems.size() != 0){
				if(this.workdayItems.get(workdayIndex).getHuhReservationImpossibleFirstStartTime() != null){

					// 営業開始日時
					Timestamp openTime = this.startTime;

					// 営業終了日時
					ChangeDateTimeDto dto = this.hmma02800Logic.getStartEndDto(companyCd, officeCd, GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekInt(this.openDate).toString());

					Timestamp endDate = dto.getpEndDate();
					Timestamp closeTime = GrDate.combineDateTime(this.openDate,
							endDate, "yyyy-MM-dd" + "HH:mm:ss");

					// 予約不可1開始時間
					Timestamp stTime = GrDate.combineDateTime(this.openDate,
							this.workdayItems.get(this.workdayIndex).getHuhReservationImpossibleFirstStartTime(), "yyyy-MM-dd" + "HH:mm:ss");
					// 予約不可1終了時間
					Timestamp enTime = GrDate.combineDateTime(this.openDate,
							this.workdayItems.get(this.workdayIndex).getHuhReservationImpossibleFirstEndTime(), "yyyy-MM-dd" + "HH:mm:ss");

					// 予約不可時間1が営業終了時間を超えていない場合
					if(closeTime.compareTo(enTime) >= 0) {
						int opeMin = GrDate.differenceMinutes(enTime, stTime);
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMin = opeMin + 1;
						Integer leftTime =endMin;

						Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					} else {
						// 予約不可時間1が営業終了時間を超えている場合
						// 営業終了時間＋1時間
						int closeWidth = this.timelyItems.size() * TIME_LINE_WIDTH + 1;
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMinit = closeWidth + 1;
						Integer leftTime =endMin;

						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer width = Double.valueOf(widthMinit - left).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					}
				} else {
					return null;
				}

			} else {
				return null;
			}
		}
	}

	/**
	 * 担当者予約不可時間2のStyle設定（表示場所、横サイズ設定）
	 *
	 * @return
	 */
	public String getstaffImpossibleTime2Style() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			//選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);

			this.workdayIndex = 0;
			if(this.workdayItems.size() != 0){
				if(this.workdayItems.get(workdayIndex).getHuhReservationImpossibleSecondStartTime() != null){

					// 営業開始日時
					// スタッフ別VIEW
					Timestamp openTime = GrDate.addDate(this.startTime, this.tantouReservationIndex);

					// 営業終了日時
					ChangeDateTimeDto dto = this.hmma02800Logic.getStartEndDto(companyCd, officeCd, GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekInt(targetDate).toString());

					Timestamp endDate = dto.getpEndDate();
					Timestamp closeTime = GrDate.combineDateTime(targetDate,
							endDate, "yyyy-MM-dd" + "HH:mm:ss");

					// 予約不可2開始時間
					Timestamp stTime = GrDate.combineDateTime(targetDate,
							this.workdayItems.get(this.workdayIndex).getHuhReservationImpossibleSecondStartTime(), "yyyy-MM-dd" + "HH:mm:ss");
					// 予約不可2終了時間
					Timestamp enTime = GrDate.combineDateTime(targetDate,
							this.workdayItems.get(this.workdayIndex).getHuhReservationImpossibleSecondEndTime(), "yyyy-MM-dd" + "HH:mm:ss");

					// 予約不可時間2が営業終了時間を超えていない場合
					if(closeTime.compareTo(enTime) >= 0) {
						int opeMin = GrDate.differenceMinutes(enTime, stTime);
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMin = opeMin + 1;
						Integer leftTime =endMin;

						Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					} else {
						// 予約不可時間1が営業終了時間を超えている場合
						// 営業終了時間＋1時間
						int closeWidth = this.timelyItems.size() * TIME_LINE_WIDTH + 1;
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMinit = closeWidth + 1;
						Integer leftTime =endMin;

						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer width = Double.valueOf(widthMinit - left).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					}
				} else {
					return null;
				}

			} else {

				return null;
			}
		} else {
			//選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);

			this.workdayIndex = 0;
			if(this.workdayItems.size() != 0){
				if(this.workdayItems.get(workdayIndex).getHuhReservationImpossibleSecondStartTime() != null){

					// 営業開始日時
					Timestamp openTime = this.startTime;

					// 営業終了日時
					ChangeDateTimeDto dto = this.hmma02800Logic.getStartEndDto(companyCd, officeCd, GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekInt(this.openDate).toString());

					Timestamp endDate = dto.getpEndDate();
					Timestamp closeTime = GrDate.combineDateTime(this.openDate,
							endDate, "yyyy-MM-dd" + "HH:mm:ss");

					// 予約不可2開始時間
					Timestamp stTime = GrDate.combineDateTime(this.openDate,
							this.workdayItems.get(this.workdayIndex).getHuhReservationImpossibleSecondStartTime(), "yyyy-MM-dd" + "HH:mm:ss");
					// 予約不可2終了時間
					Timestamp enTime = GrDate.combineDateTime(this.openDate,
							this.workdayItems.get(this.workdayIndex).getHuhReservationImpossibleSecondEndTime(), "yyyy-MM-dd" + "HH:mm:ss");

					// 予約不可時間2が営業終了時間を超えていない場合
					if(closeTime.compareTo(enTime) >= 0) {
						int opeMin = GrDate.differenceMinutes(enTime, stTime);
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMin = opeMin + 1;
						Integer leftTime =endMin;

						Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					} else {
						// 予約不可時間1が営業終了時間を超えている場合
						// 営業終了時間＋1時間
						int closeWidth = this.timelyItems.size() * TIME_LINE_WIDTH + 1;
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMinit = closeWidth + 1;
						Integer leftTime =endMin;

						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer width = Double.valueOf(widthMinit - left).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					}
				} else {
					return null;
				}

			} else {

				return null;
			}
		}
	}

	/**
	 * 担当者折衝・その他時間のStyle設定（表示場所、横サイズ設定）
	 *
	 * @return
	 */
	public String getstaffOtherTimeStyle() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			//選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);

			this.workdayIndex = 0;
			if(this.workdayItems.size() != 0){
				if(this.workdayItems.get(workdayIndex).getHuhOtherStartTime() != null){

					// 営業開始日時
					// スタッフ別VIEW
					Timestamp openTime = GrDate.addDate(this.startTime, this.tantouReservationIndex);

					// 営業終了日時
					ChangeDateTimeDto dto = this.hmma02800Logic.getStartEndDto(companyCd, officeCd, GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekInt(targetDate).toString());

					Timestamp endDate = dto.getpEndDate();
					Timestamp closeTime = GrDate.combineDateTime(targetDate,
							endDate, "yyyy-MM-dd" + "HH:mm:ss");

					Timestamp stTime = GrDate.combineDateTime(targetDate, this.workdayItems.get(this.workdayIndex).getHuhOtherStartTime(), "yyyy-MM-dd" + "HH:mm:ss");
					Timestamp enTime = GrDate.combineDateTime(targetDate, this.workdayItems.get(this.workdayIndex).getHuhOtherEndTime(), "yyyy-MM-dd" + "HH:mm:ss");





					// 折衝・その他時間が営業終了時間を超えていない場合
					if(closeTime.compareTo(enTime) >= 0) {
						int opeMin = GrDate.differenceMinutes(enTime, stTime);
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMin = opeMin + 1;
						Integer leftTime =endMin;

						Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					} else {
						// 折衝・その他時間が営業終了時間を超えている場合
						// 営業終了時間＋1時間
						int closeWidth = this.timelyItems.size() * TIME_LINE_WIDTH + 1;
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMinit = closeWidth + 1;
						Integer leftTime =endMin;

						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer width = Double.valueOf(widthMinit - left).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					}
				} else {
					return null;
				}

			} else {

				return null;
			}
		} else {
			//選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);

			this.workdayIndex = 0;
			if(this.workdayItems.size() != 0){
				if(this.workdayItems.get(workdayIndex).getHuhOtherStartTime() != null){

					// 営業開始日時
					Timestamp openTime = this.startTime;

					// 営業終了日時
					ChangeDateTimeDto dto = this.hmma02800Logic.getStartEndDto(companyCd, officeCd, GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekInt(this.openDate).toString());

					Timestamp endDate = dto.getpEndDate();
					Timestamp closeTime = GrDate.combineDateTime(this.openDate,
							endDate, "yyyy-MM-dd" + "HH:mm:ss");

					Timestamp stTime = GrDate.combineDateTime(this.openDate, this.workdayItems.get(this.workdayIndex).getHuhOtherStartTime(), "yyyy-MM-dd" + "HH:mm:ss");
					Timestamp enTime = GrDate.combineDateTime(this.openDate, this.workdayItems.get(this.workdayIndex).getHuhOtherEndTime(), "yyyy-MM-dd" + "HH:mm:ss");

					// 折衝・その他時間が営業終了時間を超えていない場合
					if(closeTime.compareTo(enTime) >= 0) {
						int opeMin = GrDate.differenceMinutes(enTime, stTime);
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMin = opeMin + 1;
						Integer leftTime =endMin;

						Integer width = Double.valueOf(widthMin * H_RATE  ).intValue();
						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					} else {
						// 折衝・その他時間が営業終了時間を超えている場合
						// 営業終了時間＋1時間
						int closeWidth = this.timelyItems.size() * TIME_LINE_WIDTH + 1;
						int endMin = GrDate.differenceMinutes(stTime, openTime);

						double widthMinit = closeWidth + 1;
						Integer leftTime =endMin;

						Integer left = Double.valueOf(leftTime.doubleValue() * H_RATE).intValue();
						Integer width = Double.valueOf(widthMinit - left).intValue();
						Integer rc = this.tantouReservationItems.get(this.tantouReservationIndex).getRsvDspLines();
						Integer height = rc * TIME_LINE_HEIGHT - 1;

						return  "height:" + height + "px;left:" + left + "px;width:" + width + "px;";
					}
				} else {
					return null;
				}

			} else {

				return null;
			}
		}
	}

	/**
	 * スタッフ勤務終了時間が営業終了時間より前に設定されているかチェック
	 * @return
	 */
	public boolean isShiftEndTimeCheck() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);
			// 営業終了時間
			// スタッフ別VIEW
			Timestamp endTime = GrDate.addDate(this.endTime, this.tantouReservationIndex);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				if(this.workdayItems.get(workdayIndex).getHuhWorkEndTime() != null){
					Timestamp stTime = GrDate.combineDateTime(this.workdayItems.get(this.workdayIndex).getHuhDay(),
							this.workdayItems.get(this.workdayIndex).getHuhWorkEndTime(), "yyyy-MM-dd" + "HH:mm:ss");
					if(endTime.compareTo(stTime) < 0) {
						return false;
					} else {
						if (GrDate.differenceMinutes(this.workdayItems.get(workdayIndex).getHuhWorkEndTime(), endTime) < 0 ) {
							return true;
						} else {
							return false;
						}
					}
				} else {
					return false;
				}
			} else {
				return false;
			}
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);
			// 営業終了時間
			Timestamp endTime = this.endTime;

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				if(this.workdayItems.get(workdayIndex).getHuhWorkEndTime() != null){
					Timestamp stTime = GrDate.combineDateTime(this.workdayItems.get(this.workdayIndex).getHuhDay(),
							this.workdayItems.get(this.workdayIndex).getHuhWorkEndTime(), "yyyy-MM-dd" + "HH:mm:ss");
					if(endTime.compareTo(stTime) < 0) {
						return false;
					} else {
						if (GrDate.differenceMinutes(this.workdayItems.get(workdayIndex).getHuhWorkEndTime(), endTime) < 0 ) {
							return true;
						} else {
							return false;
						}
					}
				} else {
					return false;
				}
			} else {
				return false;
			}
		}
	}

	/**
	 * スタッフ休憩時間が営業終了時間より前に設定されているかチェック
	 * @return
	 */
	public boolean isRestTimeCheck() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);

			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);
			// 営業終了時間
			// スタッフ別VIEW
			Timestamp endTime  = GrDate.addDate(this.endTime, this.tantouReservationIndex);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				if(this.workdayItems.get(workdayIndex).getHuhRestStartTime() != null){
					Timestamp stTime = GrDate.combineDateTime(this.workdayItems.get(this.workdayIndex).getHuhDay(),
							this.workdayItems.get(this.workdayIndex).getHuhRestStartTime(), "yyyy-MM-dd" + "HH:mm:ss");
					if(endTime.compareTo(stTime) < 0) {
						return false;
					} else {
						if (GrDate.differenceMinutes(this.workdayItems.get(workdayIndex).getHuhRestStartTime(), endTime) < 0 ) {
							return true;
						} else {
							return false;
						}
					}

				} else {
					return false;
				}
			} else {
				return false;
			}
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);
			// 営業終了時間
			Timestamp endTime = this.endTime;

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				if(this.workdayItems.get(workdayIndex).getHuhRestStartTime() != null){
					Timestamp stTime = GrDate.combineDateTime(this.workdayItems.get(this.workdayIndex).getHuhDay(),
							this.workdayItems.get(this.workdayIndex).getHuhRestStartTime(), "yyyy-MM-dd" + "HH:mm:ss");
					if(endTime.compareTo(stTime) < 0) {
						return false;
					} else {
						if (GrDate.differenceMinutes(this.workdayItems.get(workdayIndex).getHuhRestStartTime(), endTime) < 0 ) {
							return true;
						} else {
							return false;
						}
					}

				} else {
					return false;
				}
			} else {
				return false;
			}
		}
	}

	public boolean isRestTime2Check() {
		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);

			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);
			// 営業終了時間
			// スタッフ別VIEW
			Timestamp endTime  = GrDate.addDate(this.endTime, this.tantouReservationIndex);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				if(this.workdayItems.get(workdayIndex).getHuhRestStartTime2() != null){
					Timestamp stTime = GrDate.combineDateTime(this.workdayItems.get(this.workdayIndex).getHuhDay(),
							this.workdayItems.get(this.workdayIndex).getHuhRestStartTime2(), "yyyy-MM-dd" + "HH:mm:ss");
					if(endTime.compareTo(stTime) < 0) {
						return false;
					} else {
						if (GrDate.differenceMinutes(this.workdayItems.get(workdayIndex).getHuhRestStartTime2(), endTime) < 0 ) {
							return true;
						} else {
							return false;
						}
					}

				} else {
					return false;
				}
			} else {
				return false;
			}
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);
			// 営業終了時間
			Timestamp endTime = this.endTime;

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				if(this.workdayItems.get(workdayIndex).getHuhRestStartTime2() != null){
					Timestamp stTime = GrDate.combineDateTime(this.workdayItems.get(this.workdayIndex).getHuhDay(),
							this.workdayItems.get(this.workdayIndex).getHuhRestStartTime2(), "yyyy-MM-dd" + "HH:mm:ss");
					if(endTime.compareTo(stTime) < 0) {
						return false;
					} else {
						if (GrDate.differenceMinutes(this.workdayItems.get(workdayIndex).getHuhRestStartTime2(), endTime) < 0 ) {
							return true;
						} else {
							return false;
						}
					}

				} else {
					return false;
				}
			} else {
				return false;
			}
		}

	}

	public boolean isRestTime3Check() {


		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);

			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);
			// 営業終了時間
			// スタッフ別VIEW
			Timestamp endTime  = GrDate.addDate(this.endTime, this.tantouReservationIndex);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				if(this.workdayItems.get(workdayIndex).getHuhRestStartTime3() != null){
					Timestamp stTime = GrDate.combineDateTime(this.workdayItems.get(this.workdayIndex).getHuhDay(),
							this.workdayItems.get(this.workdayIndex).getHuhRestStartTime3(), "yyyy-MM-dd" + "HH:mm:ss");
					if(endTime.compareTo(stTime) < 0) {
						return false;
					} else {
						if (GrDate.differenceMinutes(this.workdayItems.get(workdayIndex).getHuhRestStartTime3(), endTime) < 0 ) {
							return true;
						} else {
							return false;
						}
					}

				} else {
					return false;
				}
			} else {
				return false;
			}
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);
			// 営業終了時間
			Timestamp endTime = this.endTime;

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				if(this.workdayItems.get(workdayIndex).getHuhRestStartTime3() != null){
					Timestamp stTime = GrDate.combineDateTime(this.workdayItems.get(this.workdayIndex).getHuhDay(),
							this.workdayItems.get(this.workdayIndex).getHuhRestStartTime3(), "yyyy-MM-dd" + "HH:mm:ss");
					if(endTime.compareTo(stTime) < 0) {
						return false;
					} else {
						if (GrDate.differenceMinutes(this.workdayItems.get(workdayIndex).getHuhRestStartTime3(), endTime) < 0 ) {
							return true;
						} else {
							return false;
						}
					}

				} else {
					return false;
				}
			} else {
				return false;
			}
		}

	}

	/**
	 * スタッフ予約不可時間1が営業終了時間より前に設定されているかチェック
	 * @return
	 */
	public boolean isImpossibleTime1Check() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);
			// 営業終了時間
			// スタッフ別VIEW
			Timestamp endTime = GrDate.addDate(this.endTime, this.tantouReservationIndex);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				if(this.workdayItems.get(workdayIndex).getHuhReservationImpossibleFirstStartTime() != null){
					Timestamp stTime = GrDate.combineDateTime(this.workdayItems.get(this.workdayIndex).getHuhDay(),
							this.workdayItems.get(this.workdayIndex).getHuhReservationImpossibleFirstStartTime(), "yyyy-MM-dd" + "HH:mm:ss");
					if(endTime.compareTo(stTime) < 0) {
						return false;
					} else {
						if (GrDate.differenceMinutes(this.workdayItems.get(workdayIndex).getHuhReservationImpossibleFirstStartTime(), endTime) < 0 ) {
							return true;
						} else {
							return false;
						}
					}
				} else {
					return false;
				}
			} else {
				return false;
			}
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);
			// 営業終了時間
			Timestamp endTime = this.endTime;

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				if(this.workdayItems.get(workdayIndex).getHuhReservationImpossibleFirstStartTime() != null){
					Timestamp stTime = GrDate.combineDateTime(this.workdayItems.get(this.workdayIndex).getHuhDay(),
							this.workdayItems.get(this.workdayIndex).getHuhReservationImpossibleFirstStartTime(), "yyyy-MM-dd" + "HH:mm:ss");
					if(endTime.compareTo(stTime) < 0) {
						return false;
					} else {
						if (GrDate.differenceMinutes(this.workdayItems.get(workdayIndex).getHuhReservationImpossibleFirstStartTime(), endTime) < 0 ) {
							return true;
						} else {
							return false;
						}
					}
				} else {
					return false;
				}
			} else {
				return false;
			}
		}
	}

	/**
	 * スタッフ予約不可時間2が営業終了時間より前に設定されているかチェック
	 * @return
	 */
	public boolean isImpossibleTime2Check() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);

			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);
			// 営業終了時間
			// スタッフ別VIEW
			Timestamp endTime = GrDate.addDate(this.endTime, this.tantouReservationIndex);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				if(this.workdayItems.get(workdayIndex).getHuhReservationImpossibleSecondStartTime() != null){
					Timestamp stTime = GrDate.combineDateTime(this.workdayItems.get(this.workdayIndex).getHuhDay(),
							this.workdayItems.get(this.workdayIndex).getHuhReservationImpossibleSecondStartTime(), "yyyy-MM-dd" + "HH:mm:ss");
					if(endTime.compareTo(stTime) < 0) {
						return false;
					} else {
						if (GrDate.differenceMinutes(this.workdayItems.get(workdayIndex).getHuhReservationImpossibleSecondStartTime(), endTime) < 0 ) {
							return true;
						} else {
							return false;
						}
					}
				} else {
					return false;
				}
			} else {
				return false;
			}
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);
			// 営業終了時間
			Timestamp endTime = this.endTime;

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				if(this.workdayItems.get(workdayIndex).getHuhReservationImpossibleSecondStartTime() != null){
					Timestamp stTime = GrDate.combineDateTime(this.workdayItems.get(this.workdayIndex).getHuhDay(),
							this.workdayItems.get(this.workdayIndex).getHuhReservationImpossibleSecondStartTime(), "yyyy-MM-dd" + "HH:mm:ss");
					if(endTime.compareTo(stTime) < 0) {
						return false;
					} else {
						if (GrDate.differenceMinutes(this.workdayItems.get(workdayIndex).getHuhReservationImpossibleSecondStartTime(), endTime) < 0 ) {
							return true;
						} else {
							return false;
						}
					}
				} else {
					return false;
				}
			} else {
				return false;
			}
		}
	}

	/**
	 * スタッフ折衝・その他時間が営業終了時間より前に設定されているかチェック
	 * @return
	 */
	public boolean isOtherTimeCheck() {

		// スタッフ別VIEW
		if (this.hmma02800Logic.isStaffView(this.viewKbn)) {
			Timestamp targetDate = GrDate.addDate(this.openDate, this.tantouReservationIndex);
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);
			// 営業終了時間
			// スタッフ別VIEW
			Timestamp endTime = GrDate.addDate(this.endTime, this.tantouReservationIndex);

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(targetDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				if(this.workdayItems.get(workdayIndex).getHuhOtherStartTime() != null){
					Timestamp stTime = GrDate.combineDateTime(this.workdayItems.get(this.workdayIndex).getHuhDay(),
							this.workdayItems.get(this.workdayIndex).getHuhOtherStartTime(), "yyyy-MM-dd" + "HH:mm:ss");
					if(endTime.compareTo(stTime) < 0) {
						return false;
					} else {
						if (GrDate.differenceMinutes(this.workdayItems.get(workdayIndex).getHuhOtherStartTime(), endTime) < 0 ) {
							return true;
						} else {
							return false;
						}
					}
				} else {
					return false;
				}
			} else {
				return false;
			}
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			// 指定日の週CDと週次を求める
			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(this.openDate);
			Integer targetWeekOf = targetCal.get(Calendar.DAY_OF_WEEK_IN_MONTH);
			// 営業終了時間
			Timestamp endTime = this.endTime;

			//シフトを取得
			this.workdayItems = this.hmma02800Logic.getWorkdayListDto(this.getHansokuUserDto().getCompanyCd(), schOfficeCd,
					this.tantouReservationItems.get(this.tantouReservationIndex).getHaUserId(),
					GrDate.timestampToStr(this.openDate, "yyyyMMdd"), GrDate.getDayOfWeekNumber(this.openDate), targetWeekOf);
			if(this.workdayItems.size() != 0) {
				if(this.workdayItems.get(workdayIndex).getHuhOtherStartTime() != null){
					Timestamp stTime = GrDate.combineDateTime(this.workdayItems.get(this.workdayIndex).getHuhDay(),
							this.workdayItems.get(this.workdayIndex).getHuhOtherStartTime(), "yyyy-MM-dd" + "HH:mm:ss");
					if(endTime.compareTo(stTime) < 0) {
						return false;
					} else {
						if (GrDate.differenceMinutes(this.workdayItems.get(workdayIndex).getHuhOtherStartTime(), endTime) < 0 ) {
							return true;
						} else {
							return false;
						}
					}
				} else {
					return false;
				}
			} else {
				return false;
			}
		}
	}

	/**
	 * キャンセル待ち予約が存在するかどうかを確認する
	 * @return
	 */
	public boolean isExistsWaitingCancelReservation() {return (this.waitingCancelReservationItems != null && this.waitingCancelReservationItems.size() > 0);}

	/**
	 * キャンセル待ちの順番（画面表示用）を取得する
	 * @return キャンセル待ちの順番（画面表示用）
	 */
	public String getWaitingSeqNoDisp() {return getCurrentWaitingCancelReservationDto().getSeqNoDisp();}

	/**
	 * キャンセル待ちの顧客名を取得する
	 * @return キャンセル待ちの顧客名
	 */
	public String getWaitingKyaName() {return getCurrentWaitingCancelReservationDto().getKyaName();}

	/**
	 * キャンセル待ちの顧客の詳細画面への遷移リンクURIを取得する
	 * @return キャンセル待ちの顧客の詳細画面への遷移リンクURI
	 */
	public String getWaitingKokyakuLinkHref() {return "../hmma017/hmma01703.html?newwindow=true&kokyakuCd=" + getCurrentWaitingCancelReservationDto().getKokyakuCd();}

	/**
	 * キャンセル待ちの施術名（部位名）を取得する
	 * @return キャンセル待ちの施術名（部位名）
	 */
	public String getRequestAbbreviateName() {return getCurrentWaitingCancelReservationDto().getAbbreviateName();}

	/**
	 * キャンセル待ちの施術時間（画面表示用）を取得する
	 * @return キャンセル待ちの施術時間（画面表示用）
	 */
	public String getRequestWorkingHoursDisp() {return getCurrentWaitingCancelReservationDto().getWorkingHoursDisp();}

	/**
	 * キャンセル待ちの予約希望曜日を取得する
	 * @return キャンセル待ちの予約希望曜日
	 */
	public String getRequestWeekDayDisp() {return getCurrentWaitingCancelReservationDto().getRequestWeekDayDisp();}

	/**
	 * キャンセル待ちの予約希望時間帯（画面表示用）を取得する
	 * @return キャンセル待ちの予約希望時間帯（画面表示用）
	 */
	public String getRequestTimeKbnDisp() {return getCurrentWaitingCancelReservationDto().getRequestTimeKbnDisp();}

	/**
	 * キャンセル待ち予約 name属性
	 *
	 * @return
	 */
	public String getWaitingCancelReservationName() {
		return "waitingCancelReservationItems:" + this.waitingCancelReservationIndex;
	}

	/**
	 * キャンセル待ち予約の一覧全体のStyle設定（サイズ設定）
	 *
	 * @return
	 */
	public String getWaitingCancelReservationTableStyle() {
		// 横サイズ（予約時間）
		Integer width = 0;
		for (WaitingCancelReservationDto row : this.waitingCancelReservationItems) {
			int workingMins = row.getWorkingMins();
			if (workingMins < 75) workingMins = 75;
			width += calculateReserveBoxWidth(workingMins) + 20; // 予約BOXのサイズ＋左右のマージン10px*2
		}
		return "min-width: " + width + "px;";
	}

	/**
	 * キャンセル待ち予約のStyle設定（サイズ設定）
	 *
	 * @return
	 */
	public String getWaitingCancelReservationInfoStyle() {
		// 横サイズ（予約時間）
		Integer width = calculateReserveBoxWidth(getCurrentWaitingCancelReservationDto().getWorkingMins()) + 20; // 予約BOXのサイズ＋左右のマージン10px*2
		return "min-width: " + width + "px;";
	}

	/**
	 * キャンセル待ち予約のStyle設定（サイズ設定）
	 *
	 * @return
	 */
	public String getWaitingCancelReservationStyle() {
		// 横サイズ（予約時間）
		Integer width = calculateReserveBoxWidth(getCurrentWaitingCancelReservationDto().getWorkingMins());

		// ドラッグ時の予約チェックでalertが出ている場合は、ドラッグされた位置で表示
		if (this.onDragWaitingCancelReservationIndex != null
				&& this.waitingCancelReservationIndex.equals(this.onDragWaitingCancelReservationIndex)
				&& this.onDragPositionTop != null && this.onDragPositionLeft != null) {

			return "top:" + this.onDragPositionTop + "px;left:" + this.onDragPositionLeft + "px;width:" + width + "px;";
		} else {
			return "width: " + width + "px;";
		}
	}

	/**
	 * キャンセル待ち予約のStyle設定（サイズ設定）
	 *
	 * @return
	 */
	public String getWaitingCancelReservationCloneStyle() {
		// 横サイズ（予約時間）
		Integer width = calculateReserveBoxWidth(getCurrentWaitingCancelReservationDto().getWorkingMins());

		// ドラッグ時の予約チェックでalertが出ている場合は、ドラッグされた位置で表示
		if (this.onDragWaitingCancelReservationIndex != null
				&& this.waitingCancelReservationIndex.equals(this.onDragWaitingCancelReservationIndex)
				&& this.onDragPositionTop != null && this.onDragPositionLeft != null) {

			return "top:" + this.onDragPositionTop + "px;left:" + this.onDragPositionLeft + "px;width:" + width + "px;";
		} else {
			return "width: " + width + "px; opacity: 0.2;";
		}
	}

	/**
	 * キャンセル待ち予約のTitle設定
	 *
	 * @return
	 */
	public String getWaitingCancelReservationTitle() {
		WaitingCancelReservationDto dto = getCurrentWaitingCancelReservationDto();
		return dto.getKyaName() + "\n" + dto.getAbbreviateName();
	}

	/**
	 * キャンセル待ち予約Boxの幅を計算する
	 * @param minute キャンセル待ち予約の作業時間（分）
	 * @return キャンセル待ち予約Boxの幅
	 */
	private int calculateReserveBoxWidth(Integer minute) {return Double.valueOf(minute.doubleValue() * H_RATE).intValue() - 8;}

	/**
	 * 現在処理中のキャンセル待ち予約を取得する
	 * @return キャンセル待ち予約
	 */
	private WaitingCancelReservationDto getCurrentWaitingCancelReservationDto() {return this.waitingCancelReservationItems.get(this.waitingCancelReservationIndex);}

	/**
	 * キャンセル待ち予約の削除ボタン名を取得する
	 * @return
	 */
	public String getWaitingCancelDeleteName() {
		return "waitingCancelReservationDeleteButton:" + this.waitingCancelReservationIndex;
	}

	/**
	 * キャンセル待ち予約の削除ボタン名を表示する位置を取得する
	 * @return
	 */
	public String getWaitingCancelDeleteStyle() {
		return "margin-left: " + (calculateReserveBoxWidth(getCurrentWaitingCancelReservationDto().getWorkingMins()) - 1) + "px;";
	}

	/**
	 * キャンセル待ち予約の削除処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> doDeleteWaitingCancelReservation() throws Exception {
		// 削除対象のキャンセル待ち予約を取得する
		WaitingCancelReservationDto dto = this.waitingCancelReservationItems.get(this.waitingCancelReservationDeleteIndex);

		// キャンセル待ち予約の削除フラグを立てる
		dto.setDeleteFlag(true);
		dto.setUpdUser(this.hansokuUserDto.getHaUserId());
		dto.setUpdDate(GrDate.getSysTimestamp());

		// キャンセル待ち予約を更新する
		this.hmma02800Logic.updateWaitingCancelReservation(dto);

		// キャンセル待ち予約の削除対象インデックスをクリアする
		this.waitingCancelReservationDeleteIndex = null;

		// 予約表再作成
		createReservationTable(false, true);

		return null;
	}

	/**
	 * 予約表に予約単位時間別のクラスを付ける（予約単位時間毎の点線をいれるため）
	 * @return
	 */
	public String getReserveNoteTableStyleClass() {

		// 選択中の単独店舗グループコードから店舗コード取得
		Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		//予約単位時間を取得
		int reservationUnitTime = this.hmma02800Logic.getReservationUnitTime(this.getHansokuUserDto().getCompanyCd(), schOfficeCd);

		switch (reservationUnitTime) {
			case 5:
				return "unitTime5";
			case 10:
				return "unitTime10";
			case 15:
				return "unitTime15";
			case 20:
				return "unitTime20";
			case 30:
				return "unitTime30";
			case 60:
				return "unitTime60";
			default:
				return "unitTime30";
		}

	}
}
