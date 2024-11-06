package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;
import org.seasar.teeda.extension.util.UploadedFile;

@Bean(table="reservation_text_management")
public class ReservationTextManagementDto implements Serializable {

	private static final long serialVersionUID = 8273815283999162944L;
	private Integer companyCd;
	private Integer officeCd;
	private String reservationCalenderPageText;
	private String reservationConfirmationPageText;
	private String reservationCompletePageText;
	private String reservationCompleteMailTextForCustomer;
	private String reservationCompleteMailTextForStaff;

	/**
	 * true:Livemembers予約画面に施術目安時間を表示
	 */
	private boolean displayServiceTimeFlg;

	/**
	 * true:Livemembers予約画面に料金を表示
	 */
	private boolean displayServicePriceFlg;

	/**
	 * 予約キャンセル期限（予約時間の○時間前までキャンセル可能）
	 */
	private Integer cancelLimitTimeHour;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日付
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 更新日付
	 */
	private Timestamp timestamp;

	/**
	 * 会員ページ予約受付フラグ（true：有効、false：無効）
	 */
	private boolean kaiinPageReservationFlag;

	/**
	 * 顧客電話番号必須 true
	 */
	private boolean requiredKokyakuTel;

	/**
	 * バナーpush通知のダイナミックタスクID
	 */
	private Integer banerPushDtaskId;

	/**
	 * 予約完了画面のheadタグ追加文字列（リマーケティングタグなど）
	 */
	private String completionHeadTag;

	/**
	 * メールに表示する店舗名 1:店舗名のみ、2:会社名 店舗名、3:会社名のみ
	 */
	private Integer mailTenpoNameKbn;

	/**
	 * 新規予約フォームフラグ（true：有効、false：無効）
	 */
	private boolean newReservationFormFlg;

	/**
	 * トラッキングタグ（LM全ページに出力）
	 */
	private String truckingHeadTag;

	/**
	 * TOPログインフラグ（true：有効、false：無効）
	 */
	private boolean topLoginFlg;

	/**
	 * 担当者自動振り分けフラグ（true：有効、false：無効）
	 */
	private boolean autoStaffAssignFlg;

	/**
	 * Flag for display_history_price_flg (true: enabled, false: disabled)
	 */
	private boolean displayHistoryPriceFlg;

	/**
	 * 診察券有効
	 */
	private boolean patientRegistrationCardEnable;
	/**
	 * 診察券画像絶対URL
	 */
	private String patientRegistrationCardImgUrl;

	/**
	 * 緯度、経度
	 */
	private String geocode;

	/**
	 * GPS予約確認用商品ID
	 */
	private String gpsReservationGoodsId;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/

	/**
	 * オフィス名
	 */
	private String ofName;

	/**
	 * 表示用オフィス名
	 * 略称有り：略称/略称無し：オフィス名
	 */
	private String ofNameDisp;

	/**
	 * LiveMembers商品価格表示区分(0:税込 1:税抜)
	 * officeテーブル
	 */
	private String lmGoodsDispTaxKbn;

	/**
	 * 同一顧客予約可能数
	 * reservation_possible_countテーブル
	 */
	private Integer possibleCount;

	/**
	 * オンタイムから予約不可時間
	 * pos_system_manageテーブル
	 */
	private Integer psmReservationImpossibleOnTime;

	/**
	 * プッシュ通知 予約メール事前通知 true
	 */
	private boolean pushJizenTuuchiFlg = false;

	/**
	 * プッシュ通知 お知らせ更新 true
	 */
	private boolean pushOshiraseUpdateFlg = false;

	/**
	 * プッシュ通知 バナー更新 true
	 */
	private boolean pushBanerUpdateFlg = false;

	/**
	 * 店舗紹介タイトル
	 */
	private String syoukaiTitle;

	/**
	 * 店舗紹介文
	 */
	private String syoukaiText;

	/**
	 * 店舗紹介 定休日
	 */
	private String syoukaiTeikilyuubiText;

	/**
	 * 店舗紹介 営業時間
	 */
	private String syoukaiEigiyouJikanText;

	/**
	 * 店舗紹介 最寄り駅
	 */
	private String syoukaiMoyoriEkiText;

	/**
	 * 店舗紹介 地図
	 */
	private String syoukaiMapUrl;

	/**
	 * 店舗紹介 アクセス
	 */
	private String syoukaiAccessText;

	/**
	 * 店舗紹介 外観内観画像_1 絶対URL
	 */
	private String syoukaiSubImgUrl1;

	 /**
	 * 店舗紹介 外観内観画像_2 絶対URL
	 */
	private String syoukaiSubImgUrl2;

	 /**
	 * 店舗紹介 外観内観画像_3 絶対URL
	 */
	private String syoukaiSubImgUrl3;

	 /**
	 * 店舗紹介 外観内観画像_4 絶対URL
	 */
	private String syoukaiSubImgUrl4;

	 /**
	 * 店舗紹介 外観内観画像_5 絶対URL
	 */
	private String syoukaiSubImgUrl5;

	/**
	 * 店舗紹介 アイキャッチ画像 絶対URL
	 */
	private String syoukaiEyeCatchingImgUrl;

	/**
	 * メイン画像アップロードファイル
	 */
	private UploadedFile syoukaiMainImgFile;

	/**
	 * メイン画像 絶対URL
	 */
	private String syoukaiMainImgUrl;

	/**
	 * バナー画像リンクURL
	 */
	private String imgBanerLinkUrl;

	/**
	 * バナー画像 絶対URL
	 */
	private String imgBanerImgUrl;

	/**
	 * テキストバナー
	 */
	private String textBanerText;

	/**
	 * バナー更新日時
	 */
	private Timestamp banerUpdDate;

	/**
	 * 新規予約フォームフラグ（true：有効、false：無効）
	 * 設定画面での更新用
	 */
	private boolean newReservationFormFlgCol;

	/**
	 * 診察券画像有無
	 */
	private boolean attachPatientRegistrationCardImgFlg;

	/**
	 * 診察券画像アップロードファイル
	 */
	private UploadedFile patientRegistrationCardImgFile;

	/**
	 * 診察券画像一時パス
	 */
	private String patientRegistrationCardImgTempPath;


	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	@Column("reservation_calender_page_text")
	public String getReservationCalenderPageText() {
		return reservationCalenderPageText;
	}

	public void setReservationCalenderPageText(
			String reservationCalenderPageText) {
		this.reservationCalenderPageText = reservationCalenderPageText;
	}

	@Column("reservation_complete_page_text")
	public String getReservationCompletePageText() {
		return reservationCompletePageText;
	}

	public void setReservationCompletePageText(
			String reservationCompletePageText) {
		this.reservationCompletePageText = reservationCompletePageText;
	}

	@Column("reservation_complete_mail_text_for_customer")
	public String getReservationCompleteMailTextForCustomer() {
		return reservationCompleteMailTextForCustomer;
	}

	public void setReservationCompleteMailTextForCustomer(
			String reservationCompleteMailTextForCustomer) {
		this.reservationCompleteMailTextForCustomer = reservationCompleteMailTextForCustomer;
	}

	@Column("reservation_complete_mail_text_for_staff")
	public String getReservationCompleteMailTextForStaff() {
		return reservationCompleteMailTextForStaff;
	}

	public void setReservationCompleteMailTextForStaff(
			String reservationCompleteMailTextForStaff) {
		this.reservationCompleteMailTextForStaff = reservationCompleteMailTextForStaff;
	}

	/**
	 * @return displayServiceTimeFlg
	 */
	public boolean isDisplayServiceTimeFlg() {
		return displayServiceTimeFlg;
	}

	/**
	 * @param displayServiceTimeFlg セットする displayServiceTimeFlg
	 */
	public void setDisplayServiceTimeFlg(boolean displayServiceTimeFlg) {
		this.displayServiceTimeFlg = displayServiceTimeFlg;
	}

	/**
	 * @return displayServicePriceFlg
	 */
	public boolean isDisplayServicePriceFlg() {
		return displayServicePriceFlg;
	}

	/**
	 * @param displayServicePriceFlg セットする displayServicePriceFlg
	 */
	public void setDisplayServicePriceFlg(boolean displayServicePriceFlg) {
		this.displayServicePriceFlg = displayServicePriceFlg;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate 設定する regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser 設定する updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return ofNameDisp
	 */
	public String getOfNameDisp() {
		return ofNameDisp;
	}

	/**
	 * @param ofNameDisp セットする ofNameDisp
	 */
	public void setOfNameDisp(String ofNameDisp) {
		this.ofNameDisp = ofNameDisp;
	}

	/**
	 * @return cancelLimitTimeHour
	 */
	public Integer getCancelLimitTimeHour() {
		return cancelLimitTimeHour;
	}

	/**
	 * @param cancelLimitTimeHour セットする cancelLimitTimeHour
	 */
	public void setCancelLimitTimeHour(Integer cancelLimitTimeHour) {
		this.cancelLimitTimeHour = cancelLimitTimeHour;
	}

	/**
	 * @return reservationConfirmationPageText
	 */
	public String getReservationConfirmationPageText() {
		return reservationConfirmationPageText;
	}

	/**
	 * @param reservationConfirmationPageText セットする reservationConfirmationPageText
	 */
	public void setReservationConfirmationPageText(
			String reservationConfirmationPageText) {
		this.reservationConfirmationPageText = reservationConfirmationPageText;
	}

	/**
	 * @return kaiinPageReservationFlag
	 */
	public boolean isKaiinPageReservationFlag() {
		return kaiinPageReservationFlag;
	}

	/**
	 * @param kaiinPageReservationFlag セットする kaiinPageReservationFlag
	 */
	public void setKaiinPageReservationFlag(boolean kaiinPageReservationFlag) {
		this.kaiinPageReservationFlag = kaiinPageReservationFlag;
	}

	/**
	 * @return requiredKokyakuTel
	 */
	public boolean isRequiredKokyakuTel() {
		return requiredKokyakuTel;
	}

	/**
	 * @param requiredKokyakuTel セットする requiredKokyakuTel
	 */
	public void setRequiredKokyakuTel(boolean requiredKokyakuTel) {
		this.requiredKokyakuTel = requiredKokyakuTel;
	}

	/**
	 * @return lmGoodsDispTaxKbn
	 */
	public String getLmGoodsDispTaxKbn() {
		return lmGoodsDispTaxKbn;
	}

	/**
	 * @param lmGoodsDispTaxKbn セットする lmGoodsDispTaxKbn
	 */
	public void setLmGoodsDispTaxKbn(String lmGoodsDispTaxKbn) {
		this.lmGoodsDispTaxKbn = lmGoodsDispTaxKbn;
	}

	/**
	 * @return possibleCount
	 */
	public Integer getPossibleCount() {
		return possibleCount;
	}

	/**
	 * @param possibleCount セットする possibleCount
	 */
	public void setPossibleCount(Integer possibleCount) {
		this.possibleCount = possibleCount;
	}

	/**
	 * @return psmReservationImpossibleOnTime
	 */
	public Integer getPsmReservationImpossibleOnTime() {
		return psmReservationImpossibleOnTime;
	}

	/**
	 * @param psmReservationImpossibleOnTime セットする psmReservationImpossibleOnTime
	 */
	public void setPsmReservationImpossibleOnTime(
			Integer psmReservationImpossibleOnTime) {
		this.psmReservationImpossibleOnTime = psmReservationImpossibleOnTime;
	}

	/**
	 * @return pushJizenTuuchiFlg
	 */
	public boolean isPushJizenTuuchiFlg() {
		return pushJizenTuuchiFlg;
	}
	/**
	 * @param pushJizenTuuchiFlg セットする pushJizenTuuchiFlg
	 */
	public void setPushJizenTuuchiFlg(boolean pushJizenTuuchiFlg) {
		this.pushJizenTuuchiFlg = pushJizenTuuchiFlg;
	}

	/**
	 * @return pushOshiraseUpdateFlg
	 */
	public boolean isPushOshiraseUpdateFlg() {
		return pushOshiraseUpdateFlg;
	}
	/**
	 * @param pushOshiraseUpdateFlg セットする pushOshiraseUpdateFlg
	 */
	public void setPushOshiraseUpdateFlg(boolean pushOshiraseUpdateFlg) {
		this.pushOshiraseUpdateFlg = pushOshiraseUpdateFlg;
	}

	/**
	 * @return pushBanerUpdateFlg
	 */
	public boolean isPushBanerUpdateFlg() {
		return pushBanerUpdateFlg;
	}
	/**
	 * @param pushBanerUpdateFlg セットする pushBanerUpdateFlg
	 */
	public void setPushBanerUpdateFlg(boolean pushBanerUpdateFlg) {
		this.pushBanerUpdateFlg = pushBanerUpdateFlg;
	}

	/**
	 * @return syoukaiTitle
	 */
	public String getSyoukaiTitle() {
		return syoukaiTitle;
	}
	/**
	 * @param syoukaiTitle セットする syoukaiTitle
	 */
	public void setSyoukaiTitle(String syoukaiTitle) {
		this.syoukaiTitle = syoukaiTitle;
	}

	/**
	 * @return syoukaiText
	 */
	public String getSyoukaiText() {
		return syoukaiText;
	}
	/**
	 * @param syoukaiText セットする syoukaiText
	 */
	public void setSyoukaiText(String syoukaiText) {
		this.syoukaiText = syoukaiText;
	}

	/**
	 * @return syoukaiTeikilyuubiText
	 */
	public String getSyoukaiTeikilyuubiText() {
		return syoukaiTeikilyuubiText;
	}
	/**
	 * @param syoukaiTeikilyuubiText セットする syoukaiTeikilyuubiText
	 */
	public void setSyoukaiTeikilyuubiText(String syoukaiTeikilyuubiText) {
		this.syoukaiTeikilyuubiText = syoukaiTeikilyuubiText;
	}

	/**
	 * @return syoukaiEigiyouJikanText
	 */
	public String getSyoukaiEigiyouJikanText() {
		return syoukaiEigiyouJikanText;
	}
	/**
	 * @param syoukaiEigiyouJikanText セットする syoukaiEigiyouJikanText
	 */
	public void setSyoukaiEigiyouJikanText(String syoukaiEigiyouJikanText) {
		this.syoukaiEigiyouJikanText = syoukaiEigiyouJikanText;
	}
	/**
	 * @return syoukaiMoyoriEkiText
	 */

	public String getSyoukaiMoyoriEkiText() {
		return syoukaiMoyoriEkiText;
	}
	/**
	 * @param syoukaiMoyoriEkiText セットする syoukaiMoyoriEkiText
	 */
	public void setSyoukaiMoyoriEkiText(String syoukaiMoyoriEkiText) {
		this.syoukaiMoyoriEkiText = syoukaiMoyoriEkiText;
	}

	/**
	 * @return syoukaiMapUrl
	 */
	public String getSyoukaiMapUrl() {
		return syoukaiMapUrl;
	}
	/**
	 * @param syoukaiMapUrl セットする syoukaiMapUrl
	 */
	public void setSyoukaiMapUrl(String syoukaiMapUrl) {
		this.syoukaiMapUrl = syoukaiMapUrl;
	}

	/**
	 * @return syoukaiAccessText
	 */
	public String getSyoukaiAccessText() {
		return syoukaiAccessText;
	}
	/**
	 * @param syoukaiAccessText セットする syoukaiAccessText
	 */
	public void setSyoukaiAccessText(String syoukaiAccessText) {
		this.syoukaiAccessText = syoukaiAccessText;
	}

	/**
	 * @return syoukaiSubImgUrl1
	 */
	public String getSyoukaiSubImgUrl1() {
		return syoukaiSubImgUrl1;
	}
	/**
	 * @param syoukaiSubImgUrl1 セットする syoukaiSubImgUrl1
	 */
	public void setSyoukaiSubImgUrl1(String syoukaiSubImgUrl1) {
		this.syoukaiSubImgUrl1 = syoukaiSubImgUrl1;
	}

	/**
	 * @return syoukaiSubImgUrl2
	 */
	public String getSyoukaiSubImgUrl2() {
		return syoukaiSubImgUrl2;
	}
	/**
	 * @param syoukaiSubImgUrl2 セットする syoukaiSubImgUrl2
	 */
	public void setSyoukaiSubImgUrl2(String syoukaiSubImgUrl2) {
		this.syoukaiSubImgUrl2 = syoukaiSubImgUrl2;
	}

	/**
	 * @return syoukaiSubImgUrl3
	 */
	public String getSyoukaiSubImgUrl3() {
		return syoukaiSubImgUrl3;
	}
	/**
	 * @param syoukaiSubImgUrl3 セットする syoukaiSubImgUrl3
	 */
	public void setSyoukaiSubImgUrl3(String syoukaiSubImgUrl3) {
		this.syoukaiSubImgUrl3 = syoukaiSubImgUrl3;
	}

	/**
	 * @return syoukaiSubImgUrl4
	 */
	public String getSyoukaiSubImgUrl4() {
		return syoukaiSubImgUrl4;
	}
	/**
	 * @param syoukaiSubImgUrl4 セットする syoukaiSubImgUrl4
	 */
	public void setSyoukaiSubImgUrl4(String syoukaiSubImgUrl4) {
		this.syoukaiSubImgUrl4 = syoukaiSubImgUrl4;
	}

	/**
	 * @return syoukaiSubImgUrl5
	 */
	public String getSyoukaiSubImgUrl5() {
		return syoukaiSubImgUrl5;
	}
	/**
	 * @param syoukaiSubImgUrl5 セットする syoukaiSubImgUrl5
	 */
	public void setSyoukaiSubImgUrl5(String syoukaiSubImgUrl5) {
		this.syoukaiSubImgUrl5 = syoukaiSubImgUrl5;
	}

	/**
	 * @return syoukaiEyeCatchingImgUrl
	 */
	public String getSyoukaiEyeCatchingImgUrl() {
		return syoukaiEyeCatchingImgUrl;
	}
	/**
	 * @param syoukaiEyeCatchingImgUrl セットする syoukaiEyeCatchingImgUrl
	 */
	public void setSyoukaiEyeCatchingImgUrl(String syoukaiEyeCatchingImgUrl) {
		this.syoukaiEyeCatchingImgUrl = syoukaiEyeCatchingImgUrl;
	}

	/**
	 * @return syoukaiMainImgFile
	 */
	public UploadedFile getSyoukaiMainImgFile() {
		return syoukaiMainImgFile;
	}
	/**
	 * @param syoukaiMainImgFile セットする syoukaiMainImgFile
	 */
	public void setSyoukaiMainImgFile(UploadedFile syoukaiMainImgFile) {
		this.syoukaiMainImgFile = syoukaiMainImgFile;
	}

	/**
	 * @return syoukaiMainImgUrl
	 */
	public String getSyoukaiMainImgUrl() {
		return syoukaiMainImgUrl;
	}
	/**
	 * @param syoukaiMainImgUrl セットする syoukaiMainImgUrl
	 */
	public void setSyoukaiMainImgUrl(String syoukaiMainImgUrl) {
		this.syoukaiMainImgUrl = syoukaiMainImgUrl;
	}

	/**
	 * @return imgBanerLinkUrl
	 */
	public String getImgBanerLinkUrl() {
		return imgBanerLinkUrl;
	}
	/**
	 * @param imgBanerLinkUrl セットする imgBanerLinkUrl
	 */
	public void setImgBanerLinkUrl(String imgBanerLinkUrl) {
		this.imgBanerLinkUrl = imgBanerLinkUrl;
	}

	/**
	 * @return imgBanerImgUrl
	 */
	public String getImgBanerImgUrl() {
		return imgBanerImgUrl;
	}
	/**
	 * @param imgBanerImgUrl セットする imgBanerImgUrl
	 */
	public void setImgBanerImgUrl(String imgBanerImgUrl) {
		this.imgBanerImgUrl = imgBanerImgUrl;
	}

	/**
	 * @return textBanerText
	 */
	public String getTextBanerText() {
		return textBanerText;
	}
	/**
	 * @param textBanerText セットする textBanerText
	 */
	public void setTextBanerText(String textBanerText) {
		this.textBanerText = textBanerText;
	}

	public Timestamp getBanerUpdDate() {
		return banerUpdDate;
	}

	public void setBanerUpdDate(Timestamp banerUpdDate) {
		this.banerUpdDate = banerUpdDate;
	}

	public String getCompletionHeadTag() {
		return completionHeadTag;
	}

	public void setCompletionHeadTag(String completionHeadTag) {
		this.completionHeadTag = completionHeadTag;
	}

	public Integer getMailTenpoNameKbn() {
		return mailTenpoNameKbn;
	}

	public void setMailTenpoNameKbn(Integer mailTenpoNameKbn) {
		this.mailTenpoNameKbn = mailTenpoNameKbn;
	}

	public boolean isNewReservationFormFlg() {
		return newReservationFormFlg;
	}

	public void setNewReservationFormFlg(boolean newReservationFormFlg) {
		this.newReservationFormFlg = newReservationFormFlg;
	}

	public String getTruckingHeadTag() {
		return truckingHeadTag;
	}

	public void setTruckingHeadTag(String truckingHeadTag) {
		this.truckingHeadTag = truckingHeadTag;
	}

	public boolean isTopLoginFlg() {
		return topLoginFlg;
	}

	public void setTopLoginFlg(boolean topLoginFlg) {
		this.topLoginFlg = topLoginFlg;
	}

	public boolean isNewReservationFormFlgCol() {
		return newReservationFormFlgCol;
	}

	public void setNewReservationFormFlgCol(boolean newReservationFormFlgCol) {
		this.newReservationFormFlgCol = newReservationFormFlgCol;
	}

	/**
	 * @return autoStaffAssignFlg
	 */
	@Column("auto_staff_assign_flg")
	public boolean isAutoStaffAssignFlg() {
		return autoStaffAssignFlg;
	}

	/**
	 * @param autoStaffAssignFlg セットする autoStaffAssignFlg
	 */
	public void setAutoStaffAssignFlg(boolean autoStaffAssignFlg) {
		this.autoStaffAssignFlg = autoStaffAssignFlg;
	}

	/**
	 * @return displayHistoryPriceFlg
	 */
	@Column("display_history_price_flg")
	public boolean isDisplayHistoryPriceFlg() {
		return displayHistoryPriceFlg;
	}

	/**
	 * @param displayHistoryPriceFlg セットする displayHistoryPriceFlg
	 */
	public void setDisplayHistoryPriceFlg(boolean displayHistoryPriceFlg) {
		this.displayHistoryPriceFlg = displayHistoryPriceFlg;
	}

	/**
	 * @return patientRegistrationCardEnable
	 */
	@Column("patient_registration_card_enable")
	public boolean isPatientRegistrationCardEnable() {
		return patientRegistrationCardEnable;
	}

	/**
	 * @param patientRegistrationCardEnable セットする patientRegistrationCardEnable
	 */
	public void setPatientRegistrationCardEnable(boolean patientRegistrationCardEnable) {
		this.patientRegistrationCardEnable = patientRegistrationCardEnable;
	}

	/**
	 * @return patientRegistrationCardImgUrl
	 */
	@Column("patient_registration_card_img_url")
	public String getPatientRegistrationCardImgUrl() {
		return patientRegistrationCardImgUrl;
	}

	/**
	 * @param patientRegistrationCardImgUrl セットする patientRegistrationCardImgUrl
	 */
	public void setPatientRegistrationCardImgUrl(String patientRegistrationCardImgUrl) {
		this.patientRegistrationCardImgUrl = patientRegistrationCardImgUrl;
	}

	/**
	 * @return attachPatientRegistrationCardImgFlg
	 */
	public boolean isAttachPatientRegistrationCardImgFlg() {
		return attachPatientRegistrationCardImgFlg;
	}

	/**
	 * @param attachPatientRegistrationCardImgFlg セットする attachPatientRegistrationCardImgFlg
	 */
	public void setAttachPatientRegistrationCardImgFlg(boolean attachPatientRegistrationCardImgFlg) {
		this.attachPatientRegistrationCardImgFlg = attachPatientRegistrationCardImgFlg;
	}

	/**
	 * @return patientRegistrationCardImgFile
	 */
	public UploadedFile getPatientRegistrationCardImgFile() {
		return patientRegistrationCardImgFile;
	}

	/**
	 * @param patientRegistrationCardImgFile セットする patientRegistrationCardImgFile
	 */
	public void setPatientRegistrationCardImgFile(UploadedFile patientRegistrationCardImgFile) {
		this.patientRegistrationCardImgFile = patientRegistrationCardImgFile;
	}

	/**
	 * @return patientRegistrationCardImgTempPath
	 */
	public String getPatientRegistrationCardImgTempPath() {
		return patientRegistrationCardImgTempPath;
	}

	/**
	 * @param patientRegistrationCardImgTempPath セットする patientRegistrationCardImgTempPath
	 */
	public void setPatientRegistrationCardImgTempPath(String patientRegistrationCardImgTempPath) {
		this.patientRegistrationCardImgTempPath = patientRegistrationCardImgTempPath;
	}

	/**
	 * @return geocode
	 */
	@Column("geocode")
	public String getGeocode() {
		return geocode;
	}

	/**
	 * @param geocode セットする geocode
	 */
	public void setGeocode(String geocode) {
		this.geocode = geocode;
	}

	/**
	 * @return gpsReservationGoodsId
	 */
	@Column("gps_reservation_goods_id")
	public String getGpsReservationGoodsId() {
		return gpsReservationGoodsId;
	}

	/**
	 * @param gpsReservationGoodsId セットする gpsReservationGoodsId
	 */
	public void setGpsReservationGoodsId(String gpsReservationGoodsId) {
		this.gpsReservationGoodsId = gpsReservationGoodsId;
	}

}
