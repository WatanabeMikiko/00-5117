package jp.co.groony.hm.web.hmml.hmml030;

import java.io.IOException;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPreView;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01004Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02003Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02004Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02005Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02006Page;
import jp.co.groony.util.GrStr;

/**
 * LMアプリ用会員ページ － 予約登録完了画面
 *
 *
 */
public class Hmml03004Page extends Hmml01004Page{

	//officeテーブル
	/**
	 * 電話番号１
	 */
	@PageScope
	public String ofTel1;

	/**
	 * 予約 担当スタッフ 画像無し
	 */
	@PageScope
	public boolean displayStaffPicUnknown;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml03004Logic hmml03004Logic;

	/**
	 * レビューの評価星数
	 */
	@PageScope
	public Integer ratingStar;

	/**
	 * レビューコメント
	 */
	@PageScope
	public String reviewComment;

	/**
	 * レビューモーダル表示フラグ
	 */
	@PageScope
	public boolean reviewModalDisplayFlag = false;

	/**
	 * レビュー後モーダル表示フラグ
	 */
	@PageScope
	public boolean afterReviewModalDisplayFlag = false;

	/**
	 * レビュー後のLMアプリのストアのリンクフラグ
	 */
	@PageScope
	public boolean reviewStoreLinkFlag = false;

	/**
	 * レビュー後のLMアプリのストアのリンク先
	 */
	@PageScope
	public String reviewStoreLinkUrl = null;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	@Override
	public Class<? extends HmmlPage> initialize() {

		//顧客LiveMembersアプリ登録情報を取得
		KokyakuLmappRegistrationDto kokyakuLmappRegistrationDto = this.hmml03004Logic.getKokyakuLmappRegistration(this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getOfficeCd(), this.kokyakuLoginDto.getKokyakuCd(), this.kokyakuLoginDto.getAppPassword());

		if(kokyakuLmappRegistrationDto != null) {

			//顧客LiveMembersアプリ登録情報の予約完了回数を1増やして更新する
			kokyakuLmappRegistrationDto.setReservationCompletedCount(kokyakuLmappRegistrationDto.getReservationCompletedCount() + 1);
			kokyakuLmappRegistrationDto.setUpdUser(Integer.valueOf(this.kokyakuLoginDto.getKokyakuCd()).toString());
			this.hmml03004Logic.updateKokyakuLmappRegistration(kokyakuLmappRegistrationDto);

			//レビュー要求フラグがtrueかつ予約完了回数が3以上の場合レビューモーダルを表示する
			if(kokyakuLmappRegistrationDto.isReviewRequestFlag() && kokyakuLmappRegistrationDto.getReservationCompletedCount() >= 3) {
				this.reviewModalDisplayFlag = true;
				this.afterReviewModalDisplayFlag = false;
				this.reviewStoreLinkFlag = false;
			}

		}

		return webClassToLmappClass(super.initialize());
	}

	@Override
	public Class<? extends HmmlPage> prerender() throws IOException {

		Class<? extends HmmlPage> ret = webClassToLmappClass(super.prerender());

		//必要項目の設定等を行う
		this.lmappSetSessionStatus(true, hmml03004Logic);

		// 予約機能使用可能判定
		this.availableReservation = this.hmml03004Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);
		if(!this.availableReservation) {
			if(this.isLmappMultiLogin()) {
				return Hmml02004Page.class;
			}else {
				return Hmml02003Page.class;
			}
		}

		OfficeDto office = this.hmml03004Logic.getOffice(this.sCompanyCd, this.sOfficeCd);
		this.ofTel1 = office.getOfTel1();

		if(null == this.hmmlDataDto.getRsvStaffImagePath())
			this.displayStaffPicUnknown = true;		// 担当スタッフ画像未登録
		else
			this.displayStaffPicUnknown = false;

		// メール送信失敗時は担当指定なし画像を使用する
		if (true == this.mailSendFailFlg) {
			this.displayStaffPicUnknown = true;
		}

		return ret;
	}

	/**
	 * ホーム
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml02003() {
		this.lmappSessionStatusRecovery();
		return Hmml02003Page.class;
	}

	/**
	 * お店トップ
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml02004() {
		this.lmappSessionStatusRecovery();
		return Hmml02004Page.class;
	}

	/**
	 * 地図
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml02005() {
		this.lmappSessionStatusRecovery();
		return Hmml02005Page.class;
	}

	/**
	 * お知らせ
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml02006() {
		this.lmappSessionStatusRecovery();
		return Hmml02006Page.class;
	}

	/**
	 * レビューの送信ボタン
	 * @return
	 */
	public Class<? extends HmmlPage> doSendReview() {

		this.lmappSessionStatusRecovery();

		this.reviewModalDisplayFlag = false;

		if(this.ratingStar == null) {
			this.ratingStar = 0;
		}

		//顧客LiveMembersアプリ登録情報を取得
		KokyakuLmappRegistrationDto kokyakuLmappRegistrationDto = this.hmml03004Logic.getKokyakuLmappRegistration(this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getOfficeCd(), this.kokyakuLoginDto.getKokyakuCd(), this.kokyakuLoginDto.getAppPassword());

		if(kokyakuLmappRegistrationDto != null) {

			//顧客LiveMembersアプリ登録情報のレビュー要求フラグをfalseに更新する
			kokyakuLmappRegistrationDto.setReviewRequestFlag(false);
			kokyakuLmappRegistrationDto.setUpdUser(Integer.valueOf(this.kokyakuLoginDto.getKokyakuCd()).toString());
			this.hmml03004Logic.updateKokyakuLmappRegistration(kokyakuLmappRegistrationDto);

			//レビューを記録
			this.hmml03004Logic.loggingReview(kokyakuLmappRegistrationDto, this.ratingStar, this.reviewComment);

			if(this.ratingStar < 4) {
				//評価1～3の場合、評価後のモーダルを表示。
				this.afterReviewModalDisplayFlag = true;
				this.reviewStoreLinkFlag = false;
			}else {
				//評価4～5の場合、ストアへリンクさせる。
				if(this.isiPhone() || this.isMacOriPad()) {
					this.reviewStoreLinkUrl = HmConst.LMAPP_URL_APPLE_APP_STORE;
				}else {
					this.reviewStoreLinkUrl = HmConst.LMAPP_URL_GOOGLE_PLAY;
				}
				this.afterReviewModalDisplayFlag = false;
				this.reviewStoreLinkFlag = true;
			}

		}

		return null;
	}

	/**
	 * レビューのレビューしないボタン
	 * @return
	 */
	public Class<? extends HmmlPage> doNoReview() {

		this.lmappSessionStatusRecovery();

		this.reviewModalDisplayFlag = false;
		this.afterReviewModalDisplayFlag = false;
		this.reviewStoreLinkFlag = false;

		//顧客LiveMembersアプリ登録情報を取得
		KokyakuLmappRegistrationDto kokyakuLmappRegistrationDto = this.hmml03004Logic.getKokyakuLmappRegistration(this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getOfficeCd(), this.kokyakuLoginDto.getKokyakuCd(), this.kokyakuLoginDto.getAppPassword());

		if(kokyakuLmappRegistrationDto != null) {

			//顧客LiveMembersアプリ登録情報のレビュー要求フラグをfalseに更新する
			kokyakuLmappRegistrationDto.setReviewRequestFlag(false);
			kokyakuLmappRegistrationDto.setUpdUser(Integer.valueOf(this.kokyakuLoginDto.getKokyakuCd()).toString());
			this.hmml03004Logic.updateKokyakuLmappRegistration(kokyakuLmappRegistrationDto);

		}

		return null;
	}

	@Override
	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

	/**
	 * 担当スタッフ画像 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getrsvStaffImageSrc() throws IOException {
		String imageFileName = this.hmmlDataDto.getRsvStaffImagePath();
		String imageUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +  "/" + HmConst.COMPANY_FOLDER_NAME + "/"+ this.sCompanyCd +"/" + HmConst.USER_FOLDER_NAME +"/"
				+ this.hmmlDataDto.getRsvStaffDataDir() + "/" + HmConst.USER_IMG_FOLDER_NAME + "/" + imageFileName;

		return imageUrl;
	}

	/**
	 * 電話番号があるか
	 * @return
	 */
	public boolean isExistOfTel(){
		if(GrStr.isBlank(this.ofTel1))return false;
		if(GrStr.isBlank(this.ofTel1.replaceAll("[^0-9]","")))return false;
		return true;
	}

	/**
	 * 電話番号のリンク
	 * @return
	 */
	public String getOfTelLinkHref(){
		return "tel:" + this.ofTel1.replaceAll("[^0-9]","");
	}

	/**
	 * 他のご予約内容の確認 リンク
	 * @return String
	 * @throws IOException
	 */
	@Override
	public String getgoOtherReservHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		if(HmPreView.ON == preViewStatus) return preViewStatus.getMySelfHref();
		return "../../hmml/hmml025/hmml02500.html" + this.getUrlParamForApp() +
				"&openOfficeCd=" + this.registReservationOfficeCd +
				"&openTermId=" + this.registReservationTermId +
				"&openReservationCd=" + this.registReservationReservationCd;
	}
}
