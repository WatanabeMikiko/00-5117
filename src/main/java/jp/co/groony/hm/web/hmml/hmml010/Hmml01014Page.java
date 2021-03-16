/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 会員規約 画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;

import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.NewReservationFormDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrStr;

/**
 * 新規予約フォーム プライバシーポリシー
 *
 * @author ikemoto
 *
 */
public class Hmml01014Page extends Hmml010Page {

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
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * フォーム番号（パラメータ）
	 */
	@SubapplicationScope
	public Integer sFormNo;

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

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmml01014Logic hmml01014Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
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
	 * 描画前処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			this.errFlg = true;
			this.header_err_msg = "セッションタイムアウトが発生しました。";
			return null;
		}

		if(null == this.sCompanyCd || null == this.sOfficeCd) {
			this.errFlg = true;
			this.header_err_msg = "セッションタイムアウトが発生しました。";
			return null;
		}

		ReservationTextManagementDto reservationTextManagementDto = this.hmml01014Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {
			this.truckingHeadTag = reservationTextManagementDto.getTruckingHeadTag();
			this.syoukaiMapUrl = reservationTextManagementDto.getSyoukaiMapUrl();
		}
		reservationTextManagementDto = null;

		//カスタマイズトラッキングタグ設定
		this.setCustomizeTruckingHeadTag(this.sCompanyCd);

		//新規予約フォーム
		NewReservationFormDto newReservationFormDto = this.hmml01014Logic.getNewReservationFormDto(this.sCompanyCd, this.sFormNo);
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
		OfficeDto officeDto = this.hmml01014Logic.getOfficeDto(this.sCompanyCd, this.sOfficeCd);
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

	public String getsyoukaiMapHref() {
		return this.syoukaiMapUrl;
	}

}

