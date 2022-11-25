/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.util.GrCopy;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 予約管理-複数担当者選択
 *
 * @author ikemoto
 *
 */
public class Hmma02813Page extends Hmma028Page {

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
	 * ドットの置換文字列
	 */
	private static final String DOT_STRING = "-DOT-";


	/**
	 * 予約年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp reservationDate;

	/**
	 * 開始時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp reservationStartTime;

	/**
	 * 終了時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp reservationEndTime;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 担当者リスト
	 */
	@SubapplicationScope
	public List<HansokuUserExpReservationDto> tantouIdItems;
	@PageScope
	public int tantouIdIndex;

	/**
	 * 担当者数
	 */
	@PageScope
	public int tantouIdItemsCnt;


	/**
	 * 予約可能開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp startTime;

	/**
	 * 予約可能終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp endTime;

	/**
	 * 予約可能時間リスト
	 */
	@PageScope
	public List<TimelyDto> timelyItems;
	@PageScope
	public Integer timelyIndex;

	/**
	 * 予約可能時間数
	 */
	@PageScope
	public int timelytemsCnt;

	/**
	 * 予約可能時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp timely;

	/**
	 * ダイアログメッセージ
	 */
	@PageScope
	public String alertMessage;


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
	 * 顧客施術担当
	 */
	@SubapplicationScope
	public boolean selectedPowerFlg;

	/**
	 * 指名フラグ
	 */
	@SubapplicationScope
	public boolean nominateFlg;

	/**
	 * 予約詳細リスト（商品工程担当者が入ってる）
	 */
	@SubapplicationScope
	public List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems;

	/**
	 * 仮予約フラグ
	 */
	@SubapplicationScope
	public boolean tentativeFlg;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ダイアログウィンドウ閉じるフラグ
	 */
	@PageScope
	public boolean windowCloseFlg;

	/**
	 * ダイアログメッセージ表示フラグ
	 */
	@PageScope
	public boolean alertMessageFlg;

	/**
	 * ウィンドウの縦スクロール値
	 */
	@PageScope
	public Integer scrollWindowTop;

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
	 * 施術担当者の指名設定
	 */
	@PageScope
	public boolean reservationNominateFlg;

	/**
	 * 終了時間操作不可（開始時間+サービス時間=終了時間で連動して動く）
	 */
	@PageScope
	public boolean endTimeBlock;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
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
	 * 会計済みフラグ
	 */
	@SubapplicationScope
	public boolean completedFlag;
	
	/**
	 * 顧客HPアドレス
	 */
	@PageScope
	public String kyaHpUrl;

	/**
	 * 選択したチケット詳細
	 */
	@SubapplicationScope
	public List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems;

	/**
	 * 担当者リスト（バックアップ）
	 */
	@PageScope
	public List<HansokuUserExpReservationDto> bkTantouIdItems;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02813Logic hmma02813Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 * @throws ParseException
	 */
	public Class<?> initialize() throws ParseException {

		//担当者数
		if (this.tantouIdItems != null) {
			tantouIdItemsCnt = this.tantouIdItems.size();
			//担当者リストをバックアップする
			List<HansokuUserExpReservationDto> huerList = new ArrayList<HansokuUserExpReservationDto>();
			for (HansokuUserExpReservationDto huerDto : this.tantouIdItems) {
				huerList.add((HansokuUserExpReservationDto)GrCopy.deepCopy(huerDto));
			}
			this.bkTantouIdItems = huerList;
		} else {
			tantouIdItemsCnt = 0;
		}

		//スクロールリセットフラグオン
		this.scrollResetFlg = true;
		//ウィンドウの縦スクロール値初期化
		this.scrollWindowTop = 0;
		//予約の横スクロール値初期化
		this.scrollReserveNoteValue = 0;

		//時間一覧取得
       	//スタッフ別VIEW
    	if (this.hmma02813Logic.isStaffView(this.viewKbn)) {
        	//期間内の最小開始時間、最大終了時間
        	this.timelyItems = this.hmma02813Logic.selectStaffViewTimely(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate);
    	} else {
    		this.timelyItems = this.hmma02813Logic.selectTimely(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate);
    	}

		ReservationStartEndTimeDto staEndTime = this.hmma02813Logic.getStartEndTime(this.timelyItems);
		this.startTime = staEndTime.getStartTime();
		this.endTime = staEndTime.getEndTime();

       	//スタッフ別VIEW
    	if (this.hmma02813Logic.isStaffView(this.viewKbn)) {
    		//startTime、endTimeの日付はカレンダーで選択日付なので、日付を対象日付に変更
    		int diff = GrDate.getBetweenDaysTS(this.startTime, this.reservationDate);
    		if (diff > 0) {
    			this.startTime = GrDate.addDate(this.startTime, diff);
    			this.endTime = GrDate.addDate(this.endTime, diff);
    		}
    	}

		//予約開始時間と予約終了時間に日付を付けを設定する
		this.reservationStartTime = this.hmma02813Logic.combineReservationDateTime(this.reservationDate, this.reservationStartTime, this.startTime);
		this.reservationEndTime = this.hmma02813Logic.combineReservationDateTime(this.reservationDate, this.reservationEndTime, this.endTime);

		if (this.timelyItems != null) {
			timelytemsCnt = this.timelyItems.size();
		} else {
			timelytemsCnt = 0;
		}
		
		// 顧客取得
		KokyakuDto kokyakuDto = this.hmma02813Logic.selectKokyaku(this.getHansokuUserDto().getCompanyCd(),
				this.kokyakuCd);
		// 顧客取得できなかった場合（基本的にありえないはず）
		if (kokyakuDto == null) {
			// ダイアログウィンドウを閉じる
			this.windowCloseFlg = true;
			return null;
		}
		// 顧客のHPアドレスを保持する
		this.kyaHpUrl = kokyakuDto.getKyaHpUrl();

		//施術担当者の指名設定
		this.reservationNominateFlg = this.hmma02813Logic.getReservationNominateFlg(this.getHansokuUserDto().getCompanyCd());

		//終了時間操作不可（開始時間+サービス時間=終了時間で連動して動く）
		this.endTimeBlock = GrStr.compareString(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, "resevation.endtime.block"), HmConst.HM_CUSTOMIZE_ON);

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//担当者名

		return null;
	}

	/**
	 * 保存
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<?> doUpdate02813() throws Exception {

		//「.」文字列の置換（javascriptで置換したものを戻す）
		if (this.haUserId != null) {
			this.haUserId = this.haUserId.replaceAll(DOT_STRING, ".");
		}

		//予約時間開始最小値
		Timestamp minStartTime = null;
		//予約時間最終了大値
		Timestamp maxEndTime = null;

		String chkTermId = null;
		Long chkReservationCd = null;
		if(Hmma028Page.RESERVATION_DIALOG_KBN_EDIT.equals(this.reservationDialogKbn)){
			chkTermId = this.termId;
			chkReservationCd = this.reservationCd;
		}

    	//営業時間の取得
    	ChangeDateTimeDto changeDateTimeDto = this.hmma02813Logic.getChangeDateTime(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate);

		//指名チェック数
		int nominateFlgCnt = 0;
   		//予約対応可能人数制限チェック
		int tanCnt = 0;
		for (HansokuUserExpReservationDto hansokuUserExpReservationDto : tantouIdItems) {

			//予約時間が入っている担当者のみ対象
			if (!GrStr.isBlank(hansokuUserExpReservationDto.getReservationStartTimeStr()) && !GrStr.isBlank(hansokuUserExpReservationDto.getReservationEndTimeStr())) {

    			Timestamp tantouStartTime = GrDate.strToTimestamp( "1970/01/01 " + hansokuUserExpReservationDto.getReservationStartTimeStr() + ":00", "yyyy/MM/dd HH:mm:ss");
    			Timestamp tantouEndTime = GrDate.strToTimestamp( "1970/01/01 " + hansokuUserExpReservationDto.getReservationEndTimeStr() + ":00", "yyyy/MM/dd HH:mm:ss");

        		tantouStartTime = this.hmma02813Logic.combineReservationDateTime(this.reservationDate, tantouStartTime, this.startTime);
        		tantouEndTime = this.hmma02813Logic.combineReservationDateTime(this.reservationDate, tantouEndTime, this.startTime);


            	//営業開始時間のチェック（営業終了時間のチェックは警告に変更）
        		if(	(tantouStartTime.compareTo(changeDateTimeDto.getpStartDate()) < 0 ||
        				tantouEndTime.compareTo(changeDateTimeDto.getpStartDate()) < 0)
        			) {
        			//営業開始前
        			this.alertMessageFlg = true;
        			this.alertMessage = "営業開始前の予約は登録できません。";
        			return null;
        		}

        		//開始・終了時間チェック
//        		if(!this.hmma02813Logic.checkReservationStartEnd(tantouStartTime, tantouEndTime)){
//        		boolean isSalesKbn = this.hmma02813Logic.isSalesKbn(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.groupIdItems, this.goodsIdItems);
//        		if(!this.hmma02813Logic.checkReservationStartEnd(tantouStartTime, tantouEndTime, isSalesKbn)) {
//        			//開始・終了時間エラー
//        			this.alertMessageFlg = true;
//        			this.alertMessage = "【" + hansokuUserExpReservationDto.getHaUserName() + "】予約開始時間と終了時間を正しく入力してください。";
//        			return null;
//        		}

        		//予約対応可能人数制限チェック
        		if(!this.hmma02813Logic.checkReservationCapacity(this.getHansokuUserDto().getCompanyCd(), this.officeCd,
        				hansokuUserExpReservationDto.getHaUserId(), this.reservationDate, tantouStartTime, tantouEndTime, chkTermId,
        				chkReservationCd, this.reservationFrameKbn, this.frameMissMatch) ){

        			/*
        			Integer rCapa = this.hmma02813Logic.getReservationCapacity(this.getHansokuUserDto().getCompanyCd(), this.officeCd,
        					hansokuUserExpReservationDto.getHaUserId(), this.reservationFrameKbn, this.reservationDate);
        			*/
        			this.alertMessageFlg = true;
        			this.alertMessage = this.overlapErrMessage(this.hmma02813Logic.getHansokuUserDto(
        					this.getHansokuUserDto().getCompanyCd(), hansokuUserExpReservationDto.getHaUserId()));

        			return null;
        		}

        		tanCnt++;

        		//予約時間開始最小値
        		if (minStartTime == null || tantouStartTime.compareTo(minStartTime) < 0) {
        			minStartTime = tantouStartTime;
        		}

        		//予約時間最終了大値
        		if (maxEndTime == null || tantouEndTime.compareTo(maxEndTime) > 0) {
        			maxEndTime = tantouEndTime;
        		}

        		//指名フラグがチェックされている
        		if (hansokuUserExpReservationDto.isNominateFlg()) {
        			nominateFlgCnt++;
        		}
			}
		}

		if (this.hmma02813Logic.getScNotNominateCapacity(this.getHansokuUserDto().getCompanyCd(), officeCd, this.reservationDate) == 0) {
			if (tanCnt == 0) {
    			this.alertMessageFlg = true;
    			this.alertMessage = "施術担当を選択してください。";
    			return null;
			}
		}

		//担当者が選択されている場合、予約時間を変更
		if (tanCnt > 0) {
    		this.reservationStartTime = minStartTime;
    		this.reservationEndTime = maxEndTime;
		}

		//担当者が選択されていない場合
		if (tanCnt == 0) {
			this.haUserId = null;
		}

		//一人でも指名フラグがON
		if (nominateFlgCnt > 0) {
			this.nominateFlg = true;
		} else {
			this.nominateFlg = false;
		}

    	//担当者が設定されていない商品があれば、メイン担当者を設定
    	if (!GrStr.isBlank(this.haUserId)) {
    		//担当者名
    		String haUserName = "";
    		for (HansokuUserExpReservationDto hansokuUserExpReservationDto : tantouIdItems) {
    			if (this.haUserId.equals(hansokuUserExpReservationDto.getHaUserId())) {
    				haUserName = hansokuUserExpReservationDto.getHaUserName();
    				break;
    			}
    		}
        	for (ReservationDetailsDto reservationDetailsDto : goodsTantouReservationDetailsDtoItems) {
        		if (reservationDetailsDto.getReservationGoodsTantouId() == null) {
                	reservationDetailsDto.setReservationGoodsTantouId(this.haUserId);
                	reservationDetailsDto.setReservationGoodsTantouName(haUserName);
        		}
    		}
    	}

    	if(this.tentativeFlg) {
    		// 仮予約
    		return Hmma02817Page.class;
    	} else {
    		return Hmma02804Page.class;
    	}
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class<?> doBack() {
		//担当者リストをバックアップから戻す
		this.tantouIdItems = this.bkTantouIdItems;
		if(this.tentativeFlg) {
    		// 仮予約
    		return Hmma02817Page.class;
    	} else {
    		return Hmma02804Page.class;
    	}
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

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
	 * スクロール部分の横幅
	 * @return
	 */
	public String getreserveNoteStyle(){
		Integer width = this.timelyItems.size() * 104 + 1;
		Integer left = 0;
		return "width:" + width + "px;left:" + left + "px;";
	}

	/**
	 * スクロール部分の横幅
	 * @return
	 */
	public String gettimeBarModStyle(){
		Integer width = this.timelyItems.size() * 104 + 1;
		Integer left = 0;
		return "width:" + width + "px;left:" + left + "px;";
	}

	/**
	 * 時間の画像設定
	 * @return
	 */
	public String gettimelyImg1Src(){
		String time = GrDate.timestampToStr(this.timelyItems.get(this.timelyIndex).getTimely(),"HH");
		if(time.equals("00"))time = "24";
		return "../../../img/hmma028/timeline/bg_timeline" + time + ".png";
	}

	/**
	 * 時間の画像設定
	 * @return
	 */
	public String gettimelyImg2Src(){
		String time = GrDate.timestampToStr(this.timelyItems.get(this.timelyIndex).getTimely(),"HH");
		if(time.equals("00"))time = "24";
		return "../../../img/hmma028/timeline/bg_timeline" + time + ".png";
	}


	/**
	 * ユーザID
	 */
	public String gethaUserId02813() {
		return tantouIdItems.get(tantouIdIndex).getHaUserId();
	}

	/**
	 * ユーザID
	 */
	public void sethaUserId02813(String haUserId02813) {
		tantouIdItems.get(tantouIdIndex).setHaUserId(haUserId02813);
	}

	/**
	 * ユーザ名
	 */
	public String gethaUserName02813() {
		return tantouIdItems.get(tantouIdIndex).getHaUserName();
	}

	/**
	 * ユーザ名
	 */
	public void sethaUserName02813(String haUserName02813) {
		tantouIdItems.get(tantouIdIndex).setHaUserName(haUserName02813);
	}

	/**
	 * ユーザ職種名
	 */
	public String getuserRoleName02813() {
		return tantouIdItems.get(tantouIdIndex).getUserRoleName();
	}

	/**
	 * ユーザ職種名
	 */
	public void setuserRoleName02813(String userRoleName02813) {
		tantouIdItems.get(tantouIdIndex).setUserRoleName(userRoleName02813);
	}

	/**
	 * 担当者アイコン
	 *
	 * @return
	 */
	public String getstuffIcon02813() {
		return this.hmma02813Logic.getstuffIcon(tantouIdItems.get(tantouIdIndex).getHaUserSex(), tantouIdItems.get(tantouIdIndex).getReservationCapacity());
	}

	/**
	 * 担当者アイコン
	 * （setter無いとエラーになるから作った）
	 *
	 * @return
	 */
	public void setstuffIcon02813(String stuffIcon02813) {

	}


	/**
	 * 予約開始時間(hh:mm)
	 */
	public String getreservationStartTimeStr02813() {
		return tantouIdItems.get(tantouIdIndex).getReservationStartTimeStr();
	}

	/**
	 * 予約開始時間(hh:mm)
	 */
	public void setreservationStartTimeStr02813(String reservationStartTimeStr02813) {
		tantouIdItems.get(tantouIdIndex).setReservationStartTimeStr(reservationStartTimeStr02813);
	}

	/**
	 * 予約終了時間(hh:mm)
	 */
	public String getreservationEndTimeStr02813() {
		return tantouIdItems.get(tantouIdIndex).getReservationEndTimeStr();
	}

	/**
	 * 予約終了時間(hh:mm)
	 */
	public void setreservationEndTimeStr02813(String reservationEndTimeStr02813) {
		tantouIdItems.get(tantouIdIndex).setReservationEndTimeStr(reservationEndTimeStr02813);
	}

	/**
	 * 顧客施術担当フラグ
	 */
	public Boolean isselectedPowerFlg02813() {
		return tantouIdItems.get(tantouIdIndex).isSelectedPowerFlg();
	}

	/**
	 * 顧客施術担当フラグ
	 */
	public void setselectedPowerFlg02813(Boolean selectedPowerFlg02813) {
		tantouIdItems.get(tantouIdIndex).setSelectedPowerFlg(selectedPowerFlg02813);
	}

	/**
	 * 指名フラグ
	 */
	public Boolean isnominateFlg02813() {
		return tantouIdItems.get(tantouIdIndex).isNominateFlg();
	}

	/**
	 * 指名フラグ
	 */
	public void setnominateFlg02813(Boolean nominateFlg02813) {
		tantouIdItems.get(tantouIdIndex).setNominateFlg(nominateFlg02813);
	}

	/**
	 * 顧客HPアドレス取得(ダイナミックプロパティ)
	 * @return 顧客HPアドレス文字列
	 */
	public String getKyaHpUrlLinkHref() {
		return this.kyaHpUrl;
	}
	
	/**
	 * 顧客HPアドレスを表示するビューティーラッシュカスタマイズか否か
	 * @return カスタマイズ設定有無
	 */
	public boolean isDispCustomerHpLink() {
		String param_value = this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA02813_CUSTOMIZE_DISP_CUSTOMERS_HP_LINK);
		if (null == param_value || ! HmConst.PARAM_ON.equals(param_value) ) {
			return false;
		}
		return true;
	}

}
