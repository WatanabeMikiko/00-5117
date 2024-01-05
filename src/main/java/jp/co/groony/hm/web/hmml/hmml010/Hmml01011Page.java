/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約日時選択画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.NewReservationFormDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;


/**
 * 新規予約フォーム 顧客登録
 *
 * @author ikemoto
 *
 */
public class Hmml01011Page extends Hmml010Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 顧客 姓
	 */
	@SubapplicationScope
	@Required(target="doHmml01012")
	@Length(maximum=50, target="doHmml01012")
	public String kyaNameSei;

	/**
	 * 顧客 名
	 */
	@SubapplicationScope
	@Required(target="doHmml01012")
	@Length(maximum=50, target="doHmml01012")
	public String kyaNameMei;

	/**
	 * 顧客 フリガナ
	 */
	@SubapplicationScope
	@Required(target="doHmml01012")
	@Length(maximum=100, target="doHmml01012")
	@RegularExpression( messageId="Eapp5015",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA, target="doHmml01012")
	public String kyaFurigana;

	/**
	 * 性別
	 */
	@SubapplicationScope
	public String kyaSex;

	/**
	 * 性別リスト
	 */
	@PageScope
	public List<FormListDto> kyaSexItems;

	/**
	 * 生年月日 年
	 */
	@SubapplicationScope
	@Required(target="doHmml01012")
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
	 * 生年月日 年リスト
	 */
	@PageScope
	public List<FormListDto> kyaBirthdayYearItems;

	/**
	 * 生年月日 月リスト
	 */
	@PageScope
	public List<FormListDto> kyaBirthdayMonthItems;

	/**
	 * 生年月日 日リスト
	 */
	@PageScope
	public List<FormListDto> kyaBirthdayDayItems;

	/**
	 * 電話番号
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doHmml01012")
	@RegularExpression(messageId="Eapp5023",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doHmml01012")
	public String kyaTel1;

	/**
	 * 携帯番号
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doHmml01012")
	@RegularExpression(messageId="Eapp5023",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doHmml01012")
	public String kyaMTel1;

	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	@Required(target="doHmml01012")
	@Length(maximum=100, target="doHmml01012")
	@Email(pattern=HmConst.EMAIL_VALIDATOR_PATTERN, target="doHmml01012")
	public String kyaMailAddress;

	/**
	 * パスワード
	 */
	@SubapplicationScope
	@Required(target="doHmml01012")
	@Length(maximum=30, target="doHmml01012")
	@RegularExpression( messageId="Eapp5019",pattern = HmConst.PATTERN_HNKAKU_EISUJI, target="doHmml01012")
	public String kyaPass;

	/**
	 * 予約要望
	 */
	@SubapplicationScope
	@Length(maximum=400, target="doHmml01012")
	public String reservBikou;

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
	 * 新規予約フォーム商店
	 */
	public String reservBikou_Label="その他ご要望など";
	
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
	 * 他社レセコン連携の有無
	 */
	@PageScope
	public boolean outsideRezeptLinkFlg;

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
	public transient Hmml01011Logic hmml01011Logic;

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

		this.kyaBirthdayYearItems = this.hmml01011Logic.getYearFormList();

		//「選択してください」を1990年の上に配置
		this.kyaBirthdayYearItems = this.hmml01011Logic.getYearFormList();
		FormListDto formListDto = null;
		for (int i = 0; i < this.kyaBirthdayYearItems.size(); i++) {
			formListDto = this.kyaBirthdayYearItems.get(i);
			if ("1990".equals(formListDto.getValue())) {
				this.kyaBirthdayYearItems.add(i, new FormListDto("選択してください", "0"));
				break;
			}
		}
		if (this.kyaBirthdayYear == null) {
			this.kyaBirthdayYear = 0;
		}

		this.kyaBirthdayMonthItems = this.hmml01011Logic.getMonthFormList();
		this.kyaBirthdayDayItems = this.hmml01011Logic.getDayFormList();

		// 性別リストの設定
		this.kyaSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);

        //他社レセコン連携の有無
        if (!GrStr.isBlank(this.getOutsideRezeptCd(this.sCompanyCd))) {
        	this.outsideRezeptLinkFlg = true;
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

		//新規予約フォーム有効
		ReservationTextManagementDto reservationTextManagementDto = this.hmml01011Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {
			this.truckingHeadTag = reservationTextManagementDto.getTruckingHeadTag();
			this.syoukaiMapUrl = reservationTextManagementDto.getSyoukaiMapUrl();
		}
		reservationTextManagementDto = null;

		//カスタマイズトラッキングタグ設定
		this.setCustomizeTruckingHeadTag(this.sCompanyCd);
		
		if (null != this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.RESERVEBIKOU_LABEL)) {

			reservBikou_Label = this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.RESERVEBIKOU_LABEL);
		}
		//新規予約フォーム
		NewReservationFormDto newReservationFormDto = this.hmml01011Logic.getNewReservationFormDto(this.sCompanyCd, this.sFormNo);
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

		//店舗
		OfficeDto officeDto = this.hmml01011Logic.getOfficeDto(this.sCompanyCd, this.sOfficeCd);
		if (officeDto != null) {

			//店舗名
			this.ofName = officeDto.getOfName();
			//店舗住所
			this.ofAddress = officeDto.getOfAddress();
			//店舗電話番号
			this.ofTel1 = officeDto.getOfTel1();
		}
		officeDto = null;

		return null;
	}

	/**
	 * 次へ
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01012() {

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

		String formName = "hmml01011Form";

		// データチェック

		//性別
		//他社レセコン連携
		if (this.outsideRezeptLinkFlg) {
			//患者の性別は必須
			if (GrStr.isBlank(this.kyaSex)) {
				Object[] args = {"値を入力してください(性別)"};
				this.facesMessageHelper.addErrorMessage(formName + ":kyaSex", "Eapp0051", args);
				return null;
			}
		}

		//生年月日不正日付
		if (this.kyaBirthdayYear != 0 || this.kyaBirthdayMonth != null || this.kyaBirthdayDay != null) {

			int y = 0, m= 0, d = 0;
			if (this.kyaBirthdayYear != null) {
				y = this.kyaBirthdayYear;
			}
			if (this.kyaBirthdayMonth != null) {
				m = this.kyaBirthdayMonth;
			}
			if (this.kyaBirthdayDay != null) {
				d = this.kyaBirthdayDay;
			}
			String birthdayStr = y + String.format("%02d", m) + String.format("%02d", d);
			if (!GrDate.isParseDate(birthdayStr, "yyyyMMdd")) {
				Object[] args = {"生年月日 日付が不正です"};
				this.facesMessageHelper.addErrorMessage(formName + ":kyaBirthdayYear", "Eapp0051", args);
				return null;
			}
		}

		//連絡先電話番号 両方入力無し
		if (GrStr.isBlank(this.kyaTel1) && GrStr.isBlank(this.kyaMTel1)) {
			Object[] args = {"電話番号か携帯番号のどちらかを入力してください"};
			this.facesMessageHelper.addErrorMessage(formName + ":kyaTel1", "Eapp0051", args);
			return null;
		}

		// メールアドレスの重複チェック
		if(this.hmml01011Logic.isNotUniqueMailAddress(this.sCompanyCd, this.kyaMailAddress)) {
			Object[] args = {"入力されたメールアドレスは既にご登録済のため、店舗までお電話にてご連絡ください"};
			this.facesMessageHelper.addErrorMessage(formName + ":kyaMailAddress", "Eapp0051", args);
			return null;
		}

		return Hmml01012Page.class;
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
	 * 新規予約フォームご要望ラベル
	 * @return
	 */
	public String getreservBikouTitle() {
		return this.reservBikou_Label;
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


}