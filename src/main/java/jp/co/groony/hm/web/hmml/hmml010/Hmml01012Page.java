/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約日時選択画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.sql.Time;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.NewReservationFormDto;
import jp.co.groony.hm.dto.NewReservationFormOfficeDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;


/**
 * 新規予約フォーム 顧客登録 確認 予約登録
 *
 * @author ikemoto
 *
 */
public class Hmml01012Page extends Hmml01003Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * フォーム番号（パラメータ）
	 */
	@SubapplicationScope
	public Integer sFormNo;

	/**
	 * 予約済み予約コード
	 */
	@SubapplicationScope
	public Long reservedReservationCd;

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
	 * 顧客 姓
	 */
	@SubapplicationScope
	public String kyaNameSei;

	/**
	 * 顧客 名
	 */
	@SubapplicationScope
	public String kyaNameMei;

	/**
	 * 顧客 フリガナ
	 */
	@SubapplicationScope
	public String kyaFurigana;

	/**
	 * 性別
	 */
	@SubapplicationScope
	public String kyaSex;

	/**
	 * 生年月日 年
	 */
	@SubapplicationScope
	public Integer kyaBirthdayYear;

	/**
	 * 生年月日 月
	 */
	@SubapplicationScope
	public Integer kyaBirthdayMonth;

	/**
	 * 生年月日 日
	 */
	@SubapplicationScope
	public Integer kyaBirthdayDay;

	/**
	 * 電話番号
	 */
	@SubapplicationScope
	public String kyaTel1;

	/**
	 * 携帯番号
	 */
	@SubapplicationScope
	public String kyaMTel1;

	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	public String kyaMailAddress;

	/**
	 * パスワード
	 */
	@SubapplicationScope
	public String kyaPass;

	/**
	 * 予約要望
	 */
	@SubapplicationScope
	public String reservBikou;

	/**
	 * 注意事項
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String cautionText;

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
	 * 金額会計時に入力商品有り
	 */
	@PageScope
	public boolean priceInputFlg;
	
	/**
	 * 新規予約フォーム商店
	 */
	public String reservBikou_Label = "その他ご要望など";
	
	/**
	 * 予約チェックでのエラー true
	 */
	@PageScope
	public boolean yoyakuErr;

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
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmml01012Logic hmml01012Logic;

	/**
	 * logger
	 */
	public static Logger clog = Logger.getLogger(Hmml01012Page.class);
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

		//予約済み予約コードクリア
		this.reservedReservationCd = null;

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws ParseException
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {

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

		//新規予約フォーム有効
		ReservationTextManagementDto reservationTextManagementDto = this.hmml01012Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {
			this.truckingHeadTag = reservationTextManagementDto.getTruckingHeadTag();
			this.syoukaiMapUrl = reservationTextManagementDto.getSyoukaiMapUrl();
		}
		reservationTextManagementDto = null;

		//カスタマイズトラッキングタグ設定
		this.setCustomizeTruckingHeadTag(this.sCompanyCd);

		//新規予約フォーム
		NewReservationFormDto newReservationFormDto = this.hmml01012Logic.getNewReservationFormDto(this.sCompanyCd, this.sFormNo);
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
		}
		newReservationFormDto = null;
		
		if (null != this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.RESERVEBIKOU_LABEL)) {

			reservBikou_Label = this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.RESERVEBIKOU_LABEL);
		}
		//注意事項
		NewReservationFormOfficeDto newReservationFormOfficeDto = this.hmml01012Logic.getNewReservationFormOfficeDto(this.sCompanyCd, this.sFormNo, this.sOfficeCd);
		if (newReservationFormOfficeDto != null) {
			this.cautionText = newReservationFormOfficeDto.getCautionText();
		}
		newReservationFormOfficeDto = null;

		//店舗
		OfficeDto officeDto = this.hmml01012Logic.getOfficeDto(this.sCompanyCd, this.sOfficeCd);
		if (officeDto != null) {

			//店舗名
			this.ofName = officeDto.getOfName();
			//店舗住所
			this.ofAddress = officeDto.getOfAddress();
			//店舗電話番号
			this.ofTel1 = officeDto.getOfTel1();
		}
		officeDto = null;

		//金額会計時に入力商品有り
    	if (this.hmmlDataDto.getGoodsIdList() != null && this.hmmlDataDto.getGoodsIdList().size() > 0) {
    		this.priceInputFlg = this.hmml01003Logic.isCountPriceInputFlg(this.hmmlDataDto.getCompanyCd(), this.hmmlDataDto.getOfficeCd(), this.hmmlDataDto.getGoodsIdList());
    	} else {
    		this.priceInputFlg = false;
    	}

		// 一番早い予約可能開始時刻と一番遅い予約可能終了時刻を取得
		this.fastOpenTime = this.hmml01012Logic.getFastRsvTimeByCompanyCdOfficeCd(this.sCompanyCd, this.sOfficeCd);
		this.lateCloseTime = this.hmml01012Logic.getEndRsvTimeByCompanyCdOfficeCd(this.sCompanyCd, this.sOfficeCd);

		// 予約可能終了時間が翌日となるデータを検索し、存在すれば一番遅い予約可能終了時間とする
		Time nextDayEdTime = this.hmml01012Logic.getEndRsvTimeNextDayByCompanyCdOfficeCd(this.sCompanyCd, this.sOfficeCd);
		if(null != nextDayEdTime)
			this.lateCloseTime = nextDayEdTime;

		 // 一番早い営業開始時刻
		this.calFastOpenTime = GrDate.cnvTimestampTime2Calendar(this.reservationDate, this.fastOpenTime);
		 // 一番遅い営業終了時刻 (翌日を考慮)
		this.calLateCloseTime = GrDate.cnvTimestampTime2Calendar(this.reservationDate, this.lateCloseTime);
		if (this.calFastOpenTime != null && this.calLateCloseTime != null) {
    		// 終了時刻が開始時刻より前の場合は翌日にする
    		if (this.calFastOpenTime.after(this.calLateCloseTime))
    			this.calLateCloseTime.add(Calendar.DATE, 1);
		}

		return null;
	}

	/**
	 * 登録
	 * @return Class
	 * @throws Exception
	 */
	public Class<? extends HmmlPage> doHmml01013() throws Exception {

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


		// 選択されたサービス(商品)
		// 選択されたサービスに要する時間
		List<ReservationDetailsDto> serviceItems = null;
		serviceItems = this.hmml01003Logic.getServiceItemListIncludeMitei(null, this.rsvGoodsGroupDtoItems);

		List<String> goodsIdList = new ArrayList<String>();
		for (ReservationDetailsDto rdDto : serviceItems) {
			goodsIdList.add((String)rdDto.getGoodsId());
		}
		serviceItems = null;

		boolean nomination = !GrStr.isBlank(this.tantouId);//指名
		boolean autoStaffAssignFlg = false;//担当者自動振り分けフラグ
		ReservationTextManagementDto reservationTextManagementDto = this.hmml01003Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if(reservationTextManagementDto != null) {
			autoStaffAssignFlg = reservationTextManagementDto.isAutoStaffAssignFlg();
		}
		// 担当者自動振分設定フラグ
		if (!HmConst.PARAM_ON
				.equals(this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.HMMA090_AUTO_STAFF_ASSIGN_SETTING))) {
			autoStaffAssignFlg = false;
		}

		List<HansokuUserDto> tantouList;
		if(nomination) {
			//指名あり
			HansokuUserDto tantouDto = new HansokuUserDto();
			tantouDto.setHaUserId(this.tantouId);
			tantouDto.setHaUserName(this.tantouName);
			tantouList = new ArrayList<HansokuUserDto>();
			tantouList.add(tantouDto);
		}else {
			if(autoStaffAssignFlg) {
				//指名なし 担当者自動振り分けあり ヘルプを含む担当者を予約優先順で取得する
				tantouList = this.hmml01003Logic.getHansokuUserDtoList(this.sCompanyCd, this.sOfficeCd, goodsIdList);
			}else {
				//指名なし 担当者自動振り分けなし 処理用にidと名前がnullのデータを作る
				HansokuUserDto tantouDto = new HansokuUserDto();
				tantouDto.setHaUserId(null);
				tantouDto.setHaUserName(null);
				tantouList = new ArrayList<HansokuUserDto>();
				tantouList.add(tantouDto);
			}
		}

		//予約可能な担当者
		HansokuUserDto reservationTantou = null;

		for(HansokuUserDto tantou : tantouList) {

			ErrorMessageDto errorMessageTemp = new ErrorMessageDto();

			// 予約可能判定処理
			if(this.hmml01003Logic.isReservationCheck(this.sCompanyCd, this.sOfficeCd, tantou.getHaUserId(), this.reservationDate,
							this.reservationStartTime, this.serviceTotalTime, this.calFastOpenTime, this.calLateCloseTime, this.rsvGoodsGroupDtoItems,
							goodsIdList, null, null, null, this.rsvMinVal, errorMessageTemp)) {
				// 予約可能
				reservationTantou = tantou;
				break;
			}

		}

		if (reservationTantou == null) {

			//予約不可のエラーメッセージ
			//メッセージには「担当者の変更」とあるが、新規予約フォームは指名無しなので、表示するメッセージを変更する(HTML)
			//（[Eapp5005=営業時間が設定されていません。]は日時選択画面にチェックいれた。予約曜日で営業時間未設定でも予約不可で再度日時選択させる）
			this.yoyakuErr = true;

			return null;
		}

		this.tantouId = reservationTantou.getHaUserId();
		this.tantouName = reservationTantou.getHaUserName();

		//顧客、予約登録
		this.hmml01012Logic.insert(this, nomination);

		this.resCmpFlg = true;

		return Hmml01013Page.class;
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
	 * 電話番号リンク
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
	 * 予約日時の表示
	 * @return
	 */
	public String getreservationYear() {
		return GrDate.timestampToStr(this.reservationDate, "yyyy");
	}
	public String getreservationMonth() {
		return GrDate.timestampToStr(this.reservationDate, "MM");
	}
	public String getreservationDay() {
		return GrDate.timestampToStr(this.reservationDate, "dd");
	}
	public String getreservationWeek() {
		String wStr = "";
		String wNum = GrDate.getDayOfWeekNumber(this.reservationDate);
		if (!GrStr.isBlank(wNum)) {
			wStr = "("+GrDate.getDayOfWeekStr(Integer.parseInt(wNum))+")";
		}
		return wStr;
	}
	public String getreservationTime() {
		return GrDate.timestampToStr(this.reservationStartTime, "HH:mm");
	}

	/**
	 * 予約備考 改行表示
	 *
	 * @return
	 */
	@TextareaSeparatorCharacterConverter
	public String getreservBikouDsp() {
		return this.reservBikou;
	}

	/**
	 * 性別
	 * @return
	 */
	public String getkyaGender() {

		String gender = "";
		if (!GrStr.isBlank(this.kyaSex)) {
			if ("1".equals(this.kyaSex)) {
				gender = "男";
			} else if ("2".equals(this.kyaSex)) {
				gender = "女";
			}
		}
		return gender;
	}

	/**
	 * 生年月日有無
	 * @return
	 */
	public boolean isNullBirthday() {
		return kyaBirthdayYear == 0;
	}

	/**
	 * 注意事項有無
	 * @return
	 */
	public boolean isNullCautionText() {
		return GrStr.isBlank(this.cautionText);

	}

}