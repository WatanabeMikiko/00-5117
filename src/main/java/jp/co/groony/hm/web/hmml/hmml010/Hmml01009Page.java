/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約日時選択画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.net.URLEncoder;
import java.text.ParseException;
import java.util.List;
import java.util.Map;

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
 * 新規予約フォーム 店舗選択
 *
 * @author ikemoto
 *
 */
public class Hmml01009Page extends Hmml010Page {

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
	 * 店舗リスト
	 */
	@PageScope
	public List<OfficeDto> officeDtoItems;
	@PageScope
	public int officeDtoIndex;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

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
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmml01009Logic hmml01009Logic;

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
		NewReservationFormDto newReservationFormDto = this.hmml01009Logic.getNewReservationFormDto(this.sCompanyCd, this.sFormNo);
		if(newReservationFormDto == null) {
			this.errFlg = true;
			this.header_err_msg = "予約登録はご利用できません。（新規予約フォーム無効）";
			return null;
		}
		newReservationFormDto = null;

		this.session.setAttribute(HmmlPage.SESSION_COMPANY_CD_NAME, this.sCompanyCd);
		this.session.setAttribute( HmConst.LOGOUT_STATUS, false );

		List<Integer> officeCdList = this.hmml01009Logic.getOfficeCdList(this.sCompanyCd, this.sFormNo);
		if (officeCdList == null || officeCdList.size() == 0) {

			this.errFlg = true;
			this.header_err_msg = "予約登録はご利用できません。（店舗の登録無し）";
			return null;

		//店舗が１つだけ
		} else if (officeCdList != null && officeCdList.size() == 1) {
			this.officeCnt = 1;
			this.sOfficeCd = officeCdList.get(0);
			this.session.setAttribute(HmmlPage.SESSION_OFFICE_CD_NAME, this.sOfficeCd);
			try {
				@SuppressWarnings("unchecked")
				Map<String, String[]> paramMap = request.getParameterMap();
				StringBuilder query = new StringBuilder();
				for (Map.Entry<String, String[]> entry : paramMap.entrySet()) {
					String key = URLEncoder.encode(entry.getKey(), "UTF-8");
					for (String value : entry.getValue()) {
						if (query.length() > 0) query.append("&");
						query.append(key).append("=").append(URLEncoder.encode(value, "UTF-8"));
					}
				}
				String url = "hmml01010.html";
				if (query.length() > 0) url += "?" + query.toString();
				response.sendRedirect(url);
				return null;
			} catch (IOException e) {
				throw new RuntimeException("リダイレクト失敗", e);
			}
		}

		this.officeCnt = officeCdList.size();

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws ParseException
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws ParseException, IOException {

		if (this.errFlg) {
			return null;
		}

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			this.errFlg = true;
			this.header_err_msg = "セッションタイムアウトが発生しました。最初から入力をやり直してください。";
			return null;
		}

		if(null == this.sCompanyCd || null == this.sFormNo) {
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

		//新規予約フォーム
		NewReservationFormDto newReservationFormDto = this.hmml01009Logic.getNewReservationFormDto(this.sCompanyCd, this.sFormNo);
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

		//店舗リスト
		this.officeDtoItems = this.hmml01009Logic.getOfficeDtoList(this.sCompanyCd, this.sFormNo);

		//トラッキングタグ
		ReservationTextManagementDto reservationTextManagementDto = this.hmml01009Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {
			this.truckingHeadTag = reservationTextManagementDto.getTruckingHeadTag();
		} else {
			this.truckingHeadTag = "";
		}

		//カスタマイズトラッキングタグ設定
		this.setCustomizeTruckingHeadTag(this.sCompanyCd);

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
	 * 予約日時選択画面へ
	 * @return
	 */
	public String getdoHmml01010Href() {
		return "hmml01010.html?sCompanyCd=" + this.sCompanyCd + "&sFormNo=" + this.sFormNo + "&sOfficeCd=" + this.officeDtoItems.get(this.officeDtoIndex).getOfficeCd();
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
}
