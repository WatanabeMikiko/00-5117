/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約日時選択画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.text.ParseException;

import javax.annotation.Resource;
import javax.transaction.UserTransaction;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.NewReservationFormDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;


/**
 * 新規予約フォーム 登録完了
 *
 * @author ikemoto
 *
 */
public class Hmml01013Page extends Hmml010Page {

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
	 * 新規予約フォーム商店
	 */
	public String reservBikou_Label = "その他ご要望など";
	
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
	 * ヘッダメッセージ
	 * セッションタイムアウトなど
	 * （エラー発生時に画面を触れないようにした allMessagesは予約時のチェックでしようするので別にした）
	 */
	@PageScope
	public String header_err_msg;

	/**
	 * 予約完了画面のheadタグ追加文字列（リマーケティングタグなど）
	 */
	@PageScope
	public String completionHeadTag;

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
	 * ユーザートランザクション
	 */
	@Resource
	public UserTransaction userTransaction;

	/**
	 * logger
	 */
	public static Logger clog = Logger.getLogger(Hmml01013Page.class);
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

		//新規予約フォーム有効
		ReservationTextManagementDto reservationTextManagementDto = this.hmml01012Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {
			this.syoukaiMapUrl = reservationTextManagementDto.getSyoukaiMapUrl();
			this.truckingHeadTag = reservationTextManagementDto.getTruckingHeadTag();

			//予約完了画面のheadタグ追加文字列（リマーケティングタグなど）
			this.completionHeadTag = reservationTextManagementDto.getCompletionHeadTag();
		}
		reservationTextManagementDto = null;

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

		//カスタマイズトラッキングタグ設定（予約完了）
		this.setCustomizeTruckingHeadTag(this.sCompanyCd, this.sOfficeCd, HmConst.POS_SERVER_TERM_ID, this.reservedReservationCd);

		return null;
	}


	/**
	 * カスタマイズトラッキングタグ設定（新規予約フォームの予約完了用）
	 * @param companyCd
	 */
	private void setCustomizeTruckingHeadTag(Integer companyCd, Integer officeCd, String termId, Long reservationCd) {
		String customizeTruckingHeadTagParam = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMML01009_14_CUSTOMIZE_COMPLETION_HEAD_TAG);
		if(GrStr.isBlank(customizeTruckingHeadTagParam)) {
			//パラメータが存在しない場合設定なし
			this.customizeTruckingHeadTag = null;
		}else {
			//パラメータが存在する場合そのタグを設定する

			//予約を取得し置換する値を作成する
			String reservationId = "";
			if(companyCd != null && officeCd != null && !GrStr.isBlank(termId) && reservationCd != null) {
				ReservationDto reservation = this.hmml01012Logic.reservationDao.selectById(companyCd, officeCd, termId, reservationCd);
				if(reservation != null) {
					reservationId = reservation.getOfficeCd() + "-" + reservation.getTermId() + "-" + reservation.getReservationCd();
				}
			}

			//置換する値を置換する
			customizeTruckingHeadTagParam = customizeTruckingHeadTagParam.replace("{reservationId}", reservationId);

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

}