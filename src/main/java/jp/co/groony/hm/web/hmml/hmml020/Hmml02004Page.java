package jp.co.groony.hm.web.hmml.hmml020;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryDto;
import jp.co.groony.hm.dto.ReservationOshiraseDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.StepOshiraseCategoryDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.LoginKokyakuMemberRankDto;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03090Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;


/**
 * LiveMembersアプリ 店舗トップ
 * @author shirokawa
 */
public class Hmml02004Page extends HmmlPage{

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	//officeテーブル
	/**
	 * 電話番号１
	 */
	@PageScope
	public String ofTel1;
	/**
	 * 住所
	 */
	@PageScope
	public String ofAddress;

	//reservation_text_managementテーブル
	/**
	 * 店舗紹介タイトル
	 */
	@PageScope
	public String syoukaiTitle;
	/**
	 * 店舗紹介文
	 */
	@PageScope
	public String syoukaiText;
	/**
	 * 店舗紹介 定休日
	 */
	@PageScope
	public String syoukaiTeikilyuubiText;
	/**
	 * 店舗紹介 営業時間
	 */
	@PageScope
	public String syoukaiEigiyouJikanText;
	/**
	 * 店舗紹介 最寄り駅
	 */
	@PageScope
	public String syoukaiMoyoriEkiText;
	/**
	 * 店舗紹介 アクセス
	 */
	@PageScope
	public String syoukaiAccessText;
	/**
	 * メイン画像 絶対URL
	 */
	@PageScope
	public String syoukaiMainImgUrl;
	/**
	 * 店舗紹介 外観内観画像_1 絶対URL
	 */
	@PageScope
	public String syoukaiSubImgUrl1;
	 /**
	 * 店舗紹介 外観内観画像_2 絶対URL
	 */
	@PageScope
	public String syoukaiSubImgUrl2;
	 /**
	 * 店舗紹介 外観内観画像_3 絶対URL
	 */
	@PageScope
	public String syoukaiSubImgUrl3;
	 /**
	 * 店舗紹介 外観内観画像_4 絶対URL
	 */
	@PageScope
	public String syoukaiSubImgUrl4;
	 /**
	 * 店舗紹介 外観内観画像_5 絶対URL
	 */
	@PageScope
	public String syoukaiSubImgUrl5;
	/**
	 * バナー画像リンクURL
	 */
	@PageScope
	public String imgBanerLinkUrl;
	/**
	 * バナー画像 絶対URL
	 */
	@PageScope
	public String imgBanerImgUrl;
	/**
	 * テキストバナー
	 */
	@PageScope
	public String textBanerText;

	//お知らせ
	/**
	 * お知らせ一覧
	 */
	@PageScope
	public List<ReservationOshiraseDto> oshiraseDtoItems;
	@PageScope
	public int oshiraseDtoIndex;
	/**
	 * タイトル
	 */
	@PageScope
	public String roTitle;
	/**
	 * 本文（本文に含まれる画像リンクは絶対URL）
	 */
	@PageScope
	public String roText;
	/**
	 * 公開指定日時
	 */
	@TimestampConverter(pattern = "yyyy年M月d日")
	@PageScope
	public Timestamp roKoukaiDate;
	/**
	 * 投稿スタッフ名
	 */
	@PageScope
	public String roToukouUserName;
	/**
	 * アイキャッチ画像 絶対URL
	 */
	@PageScope
	public String roEyeCatchingImgUrl;

	/**
	 * 診察券画像絶対URL
	 */
	@PageScope
	public String patientRegistrationCardImgUrl;
	/**
	 * 診察券顧客名
	 */
	@PageScope
	public String patientRegistrationCardKyaName;
	/**
	 * 診察券番号
	 */
	@PageScope
	public String patientRegistrationCardNumber;
	/**
	 * 診察券バーコード画像絶対URL
	 */
	@PageScope
	public String patientRegistrationCardBarCodeImgUrl;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 直近の予約
	 */
	@PageScope
	public ReservationDto firstReservation;
	/**
	 * 直近の予約があるか？
	 */
	@PageScope
	public boolean existFirstReservation;

	/**
	 * 選択お知らせID
	 */
	@SubapplicationScope
	public Integer reservationOshiraseId;

	/**
	 * ステップメール番号
	 */
	@SubapplicationScope
	public Integer stmgNo;
	/**
	 * 配信日時
	 */
	@SubapplicationScope
	public Timestamp stmgSendDatetime;

	/**
	 * パスワード変更フラグ
	 */
	@PageScope
	public boolean passChangeFlg;
	/**
	 * 顧客のパスワード
	 */
	@PageScope
	public String kyaPass;

	/**
	 * 会員ランク機能フラグ
	 */
	@PageScope
	public boolean customizeMemberRankFlg;

	/**
	 * LiveMembersからの予約を許可（true:予約を許可）
	 */
	@PageScope
	public boolean memberRankReservationFlg;

	/**
	 * 会員ランク 有効期間終了間近フラグ
	 */
	@PageScope
	public boolean memberRankLimitNoticeFlg;
	/**
	 * 会員ランク名
	 */
	@PageScope
	public String memberRankName;
	/**
	 * 会員ランク 期限切れまでの日数
	 */
	@PageScope
	public int memberRankLimitDay;
	/**
	 * 会員ランク 期間終了日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp rankLimitEndDate;

	/**
	 * デジタル診察券カスタマイズ
	 */
	public boolean customizePatientRegistrationCard;

	/**
	 * デジタル診察券有効
	 */
	@PageScope
	public boolean patientRegistrationCardEnable;

	/**
	 * メンテナンスメッセージ
	 */
	@PageScope
	public String maintenanceMsg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml02004Logic hmml02004Logic;

	/**
	 * logger
	 */
	public static Logger clog = Logger.getLogger(Hmml02004Page.class);

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<?> initialize() {

		if(this.appPageRestoreData != null) {
			this.hmml02004Logic.restorePage(Hmml02004Page.class, this, this.appPageRestoreData);
			this.appPageRestoreData = null;
		}

		// メンテナンスメッセージ取得
		String mntMsgDispFlg = this.hmCommonLogic.getStrParam(null, null, HmConst.HMMAINTENANCEMESSAGE_DISP_FLG);
		if (HmConst.PARAM_ON.equals(mntMsgDispFlg)) {
			this.maintenanceMsg = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML02004_MAINTENANCEMESSAGE);
		}

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {

		this.lmappSetSessionStatus(true, this.hmml02004Logic);

		//マルチログイン対応後はログアウト状態を許さない
		if(this.isLmappMultiLogin() && (this.logoutStatus == null || this.logoutStatus)){
			return Hmml02000Page.class;
		}

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();

        //会員ランク 予約登録の可否
        if (this.customizeMemberRankFlg) {

        	//ログイン済み
        	if((this.logoutStatus == null || false == this.logoutStatus) && this.kokyakuLoginDto != null && this.kokyakuLoginDto.getKokyakuCd() != null) {

				LoginKokyakuMemberRankDto loginKokyakuMemberRankDto =
					this.hmml02004Logic.getLoginKokyakuMemberRankDto(this.sCompanyCd, this.kokyakuLoginDto.getKokyakuCd());
				if (loginKokyakuMemberRankDto != null) {

					this.memberRankReservationFlg = loginKokyakuMemberRankDto.isMemberRankReservationFlg();

					//会員ランク 有効期間終了間近フラグ
					this.memberRankLimitNoticeFlg = loginKokyakuMemberRankDto.isMemberRankLimitNoticeFlg();
					//会員ランク名
					this.memberRankName = loginKokyakuMemberRankDto.getMemberRankName();
					//会員ランク 期限切れまでの日数
					this.memberRankLimitDay = loginKokyakuMemberRankDto.getMemberRankLimitDay();
					//会員ランク 期間終了日
					this.rankLimitEndDate = loginKokyakuMemberRankDto.getRankLimitEndDate();

				} else {
					//予約登録不可
					this.memberRankReservationFlg = false;

					this.memberRankLimitNoticeFlg = false;
					this.memberRankName = null;
					this.memberRankLimitDay = 0;
					this.rankLimitEndDate = null;
				}
        	} else {
				this.memberRankReservationFlg = false;

				this.memberRankLimitNoticeFlg = false;
				this.memberRankName = null;
				this.memberRankLimitDay = 0;
				this.rankLimitEndDate = null;
        	}
        }

		// 予約機能使用可能判定
		this.availableReservation = this.hmml02004Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);

		OfficeDto office = this.hmml02004Logic.getOffice(this.sCompanyCd, this.sOfficeCd);
		if (office != null) {
			this.ofTel1 = office.getOfTel1();
			this.ofAddress = office.getOfAddress();
		}

		ReservationTextManagementDto rtm = this.hmml02004Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		this.syoukaiTitle = GrStr.newlineToBrtag(rtm.getSyoukaiTitle());
		this.syoukaiText = GrStr.newlineToBrtag(rtm.getSyoukaiText());
		if(!GrStr.isBlank(rtm.getSyoukaiTeikilyuubiText())){
			this.syoukaiTeikilyuubiText = GrStr.newlineToBrtag(rtm.getSyoukaiTeikilyuubiText());
		}else{
			this.syoukaiTeikilyuubiText = GrStr.newlineToBrtag(this.hmml02004Logic.getTeikilyuubi(this.sCompanyCd, this.sOfficeCd));
		}
		if(!GrStr.isBlank(rtm.getSyoukaiEigiyouJikanText())){
			this.syoukaiEigiyouJikanText = GrStr.newlineToBrtag(rtm.getSyoukaiEigiyouJikanText());
		}else{
			this.syoukaiEigiyouJikanText = GrStr.newlineToBrtag(this.hmml02004Logic.getEigiyouJikan(this.sCompanyCd, this.sOfficeCd));
		}
		this.syoukaiMoyoriEkiText = GrStr.newlineToBrtag(rtm.getSyoukaiMoyoriEkiText());
		this.syoukaiAccessText = GrStr.newlineToBrtag(rtm.getSyoukaiAccessText());
		this.syoukaiMainImgUrl = rtm.getSyoukaiMainImgUrl();
		this.syoukaiSubImgUrl1 = rtm.getSyoukaiSubImgUrl1();
		this.syoukaiSubImgUrl2 = rtm.getSyoukaiSubImgUrl2();
		this.syoukaiSubImgUrl3 = rtm.getSyoukaiSubImgUrl3();
		this.syoukaiSubImgUrl4 = rtm.getSyoukaiSubImgUrl4();
		this.syoukaiSubImgUrl5 = rtm.getSyoukaiSubImgUrl5();
		this.imgBanerLinkUrl = rtm.getImgBanerLinkUrl();
		this.imgBanerImgUrl = rtm.getImgBanerImgUrl();
		this.textBanerText = rtm.getTextBanerText();

		if(this.logoutStatus){
			this.firstReservation = null;
			this.existFirstReservation = false;
		}else{
			this.firstReservation = this.hmml02004Logic.getFirstReservation(this.kokyakuLoginDto, this.sOfficeCd);
			this.existFirstReservation = this.firstReservation != null;
		}

		this.oshiraseDtoItems = this.hmml02004Logic.getOshiraseDtoList(this.sCompanyCd, this.sOfficeCd, this.sKokyakuCd);

		if(this.passChangeFlg){
			this.kyaPass = this.hmml02004Logic.getKyaPass(this.sKokyakuCd);
		}

		//デジタル診察券カスタマイズ
		this.customizePatientRegistrationCard = HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.CUSTOMIZE_PATIENT_REGISTRATION_CARD));

		//デジタル診察券有効設定
		if(this.customizePatientRegistrationCard) {
			//デジタル診察券カスタマイズが有効の場合、設定に従う
			this.patientRegistrationCardEnable = rtm.isPatientRegistrationCardEnable();
			//デジタル診察券画像が設定されていない場合は無効にする。
			if(GrStr.isBlank(rtm.getPatientRegistrationCardImgUrl())) {
				this.patientRegistrationCardEnable = false;
			}
		}else {
			//デジタル診察券カスタマイズが無効の場合は無効
			this.patientRegistrationCardEnable = false;
		}

		//デジタル診察券有効時、各項目を設定
		if(this.patientRegistrationCardEnable) {
			//診察券画像絶対URL
			this.patientRegistrationCardImgUrl = rtm.getPatientRegistrationCardImgUrl();
			//診察券顧客名
			this.patientRegistrationCardKyaName = this.kokyakuLoginDto.getKyaName();
			//診察券番号
			this.patientRegistrationCardNumber = this.kokyakuLoginDto.getPatientRegistrationCardNumber();
			//診察券バーコード画像絶対URL
			this.patientRegistrationCardBarCodeImgUrl = this.hmml02004Logic.getKokyakuBarCodeImgUrl(this.sCompanyCd, this.sKokyakuCd, clog);

			//ランクアップカスタマイズが有効の時、条件により診察券画像絶対URLを差し替える
			if(HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.CUSTOMIZE_PATIENT_REGISTRATION_CARD_RANK_UP))){
				//ランクアップ診察券画像を取得
				String rankUpPatientRegistrationCardImgUrl =  this.hmml02004Logic.getRankUpPatientRegistrationCardImgUrl(this.sCompanyCd, this.sOfficeCd, this.kokyakuLoginDto.getKyaKaiinNo());
				//ランクアップ診察券画像が存在する場合は差し替える
				if(!GrStr.isBlank(rankUpPatientRegistrationCardImgUrl)) {
					this.patientRegistrationCardImgUrl = rankUpPatientRegistrationCardImgUrl;
				}
			}

		}

		return null;
	}

	/**
	 * ホーム
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml02003() {
		return Hmml02003Page.class;
	}

	/**
	 * 地図
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml02005() {
		return Hmml02005Page.class;
	}

	/**
	 * お知らせ
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml02006() {
		return Hmml02006Page.class;
	}

	/**
	 * スタッフ一覧
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml02008() {
		return Hmml02008Page.class;
	}

	/**
	 * ログイン
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml03090() {
		this.appPageBackupData = this.hmml02004Logic.backupPage(Hmml02004Page.class, this);
		return Hmml03090Page.class;
	}

	/**
	 * HMMLアプリ用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

	/**
	 * ホーム リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoHmml02003Href() throws IOException {
		return "../../hmml/hmml020/hmml02003.html" + this.getUrlParamForApp();
	}

	/**
	 * メニュー（予約） リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoHmml03000Href() throws IOException {
		return "../../hmml/hmml030/hmml03000.html" + this.getUrlParamForApp();
	}

	/**
	 * 予約確認 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoHmml02500Href() throws IOException {
		return "../../hmml/hmml025/hmml02500.html" + this.getUrlParamForApp();
	}

	/**
	 * 来店履歴 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoHmml02800Href() throws IOException {
		return "../../hmml/hmml028/hmml02800.html" + this.getUrlParamForApp();
	}

	/**
	 * MYプロフィール リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoHmml03071Href() throws IOException {
		return "../../hmml/hmml030/hmml03071.html" + this.getUrlParamForApp();
	}

	/**
	 * MYプロフィール（フッター） リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoHmml03071fHref() throws IOException {
		return "../../hmml/hmml030/hmml03071.html" + this.getUrlParamForApp();
	}

	/**
	 * 未使用コースチケット回数券 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoHmml03080Href() throws IOException {
		return "../../hmml/hmml030/hmml03080.html" + this.getUrlParamForApp();
	}

	/**
	 * チャージ・プリペイド金券残高 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoHmml03081Href() throws IOException {
		return "../../hmml/hmml030/hmml03081.html" + this.getUrlParamForApp();
	}

	/**
	 * 未使用月会費回数券 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoHmml03082Href() throws IOException {
		return "../../hmml/hmml030/hmml03082.html" + this.getUrlParamForApp();
	}
	
	/**
	 * メイン画像があるか
	 * @return
	 */
	public boolean isExistSyoukaiMainImg(){
		return !GrStr.isBlank(this.syoukaiMainImgUrl);
	}
	/**
	 * メイン画像のURL
	 * @return
	 */
	public String getSyoukaiMainImgSrc(){
		return this.syoukaiMainImgUrl;
	}

	/**
	 * バナー画像があるか
	 * @return
	 */
	public boolean isExistImgBanerImg(){
		return !GrStr.isBlank(this.imgBanerImgUrl);
	}
	/**
	 * バナー画像のURL
	 * @return
	 */
	public String getImgBanerImgSrc(){
		return this.imgBanerImgUrl;
	}
	/**
	 * バナー画像リンクがあるか
	 * @return
	 */
	public boolean isExistImgBanerLink(){
		return !GrStr.isBlank(this.imgBanerLinkUrl);
	}
	/**
	 * バナー画像リンクのURL
	 * @return
	 */
	public String getImgBanerLinkHref(){
		return this.imgBanerLinkUrl;
	}

	/**
	 * テキストバナーがあるか
	 * @return
	 */
	public boolean isExistTextBaner(){
		return !GrStr.isBlank(this.textBanerText);
	}

	/**
	 * 外観内観画像_1があるか
	 * @return
	 */
	public boolean isExistSyoukaiSubImg1(){
		return !GrStr.isBlank(this.syoukaiSubImgUrl1);
	}
	/**
	 * 外観内観画像_1のURL
	 * @return
	 */
	public String getSyoukaiSubImg1Src(){
		return this.syoukaiSubImgUrl1;
	}

	/**
	 * 外観内観画像_2があるか
	 * @return
	 */
	public boolean isExistSyoukaiSubImg2(){
		return !GrStr.isBlank(this.syoukaiSubImgUrl2);
	}
	/**
	 * 外観内観画像_2のURL
	 * @return
	 */
	public String getSyoukaiSubImg2Src(){
		return this.syoukaiSubImgUrl2;
	}

	/**
	 * 外観内観画像_3があるか
	 * @return
	 */
	public boolean isExistSyoukaiSubImg3(){
		return !GrStr.isBlank(this.syoukaiSubImgUrl3);
	}
	/**
	 * 外観内観画像_3のURL
	 * @return
	 */
	public String getSyoukaiSubImg3Src(){
		return this.syoukaiSubImgUrl3;
	}

	/**
	 * 外観内観画像_4があるか
	 * @return
	 */
	public boolean isExistSyoukaiSubImg4(){
		return !GrStr.isBlank(this.syoukaiSubImgUrl4);
	}
	/**
	 * 外観内観画像_4のURL
	 * @return
	 */
	public String getSyoukaiSubImg4Src(){
		return this.syoukaiSubImgUrl4;
	}

	/**
	 * 外観内観画像_5があるか
	 * @return
	 */
	public boolean isExistSyoukaiSubImg5(){
		return !GrStr.isBlank(this.syoukaiSubImgUrl5);
	}
	/**
	 * 外観内観画像_5のURL
	 * @return
	 */
	public String getSyoukaiSubImg5Src(){
		return this.syoukaiSubImgUrl5;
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
	 * 電話番号のリンク1
	 * @return
	 */
	public String getOfTelLink1Href(){
		return "tel:" + this.ofTel1.replaceAll("[^0-9]","");
	}
	/**
	 * 電話番号のリンク2
	 * @return
	 */
	public String getOfTelLink2Href(){
		return "tel:" + this.ofTel1.replaceAll("[^0-9]","");
	}

	/**
	 * 予約する リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoHmml03000fHref() throws IOException {
		return "../../hmml/hmml030/hmml03000.html" + this.getUrlParamForApp();
	}

	/**
	 * 次回の予約 リンク
	 * @return
	 */
	public String getgoHmml02500NextHref(){
		String ret = "../../hmml/hmml025/hmml02500.html" + this.getUrlParamForApp();
		if(this.firstReservation != null){
			ret += "&openOfficeCd=" + this.firstReservation.getOfficeCd()
				+ "&openTermId=" + this.firstReservation.getTermId()
				+ "&openReservationCd=" + this.firstReservation.getReservationCd();
		}
		return ret;
	}

	/**
	 * 次回予約の月
	 * @return
	 */
	@TimestampConverter(pattern = "M")
	public Timestamp getReservationMonth(){
		if(this.firstReservation != null) return this.firstReservation.getReservationStartTime();
		else return null;
	}
	/**
	 * 次回予約の日
	 * @return
	 */
	@TimestampConverter(pattern = "d")
	public Timestamp getReservationDay(){
		if(this.firstReservation != null) return this.firstReservation.getReservationStartTime();
		else return null;
	}
	/**
	 * 次回予約の曜日
	 * @return
	 */
	@TimestampConverter(pattern = "E")
	public Timestamp getReservationWeek(){
		if(this.firstReservation != null) return this.firstReservation.getReservationStartTime();
		else return null;
	}
	/**
	 * 次回予約の時
	 * @return
	 */
	@TimestampConverter(pattern = "HH")
	public Timestamp getReservationHour(){
		if(this.firstReservation != null) return this.firstReservation.getReservationStartTime();
		else return null;
	}
	/**
	 * 次回予約の分
	 * @return
	 */
	@TimestampConverter(pattern = "mm")
	public Timestamp getReservationMinute(){
		if(this.firstReservation != null) return this.firstReservation.getReservationStartTime();
		else return null;
	}

	/**
	 * 詳細画面遷移
	 *
	 * @return
	 */

	public Class<? extends HmmlPage> doHmml02007() {

		this.reservationOshiraseId = this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getReservationOshiraseId();
		this.stmgNo = this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getStmgNo();
		if(this.stmgNo != null) {
			this.stmgSendDatetime = this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoKoukaiDate();
		}

		return Hmml02007Page.class;
	}

	/**
	 * 「詳細へ」のJavaScript取得
	 *
	 * @return JavaScript文字列
	 */
	public String getdoHmml02007LinkOnclick() {
		return "linkSubmit('includeChildBody:hmml02004Form:oshiraseDtoItems:" + this.oshiraseDtoIndex + ":doHmml02007');";
	}

	/**
	 * アイキャッチ画像 有無
	 *
	 * @return
	 */
	public boolean isExistsRoEyeCatchingImgUrl() {
		return !GrStr.isBlank(this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoEyeCatchingImgUrl());
	}

	/**
	 * アイキャッチ画像
	 *
	 * @return
	 */
	public String getroEyeCatchingImgUrlSrc() {
		return this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoEyeCatchingImgUrl();
	}

	/**
	 * NEWアイコン
	 *
	 * @return
	 */
	public boolean isNewIcon() {

		if (this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoKoukaiDate() == null) {
			return false;
		}

		//投稿日が1週間以内
		int def = GrDate.differenceDays(GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "SECOND"), this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoKoukaiDate());
		if (def <= 7) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * カテゴリ名
	 *
	 * @return
	 */
	public String getcategoryName() {

		ReservationOshiraseDto reservationOshiraseDto = this.oshiraseDtoItems.get(this.oshiraseDtoIndex);

		String ret = "";

		//売上明細取得
		if(reservationOshiraseDto.getReservationOshiraseId() != null) {
			List<ReservationOshiraseCategoryDto> dtoList = this.hmml02004Logic.getOshiraseCategoryDtoList(
					reservationOshiraseDto.getCompanyCd(), reservationOshiraseDto.getReservationOshiraseId());
			if (dtoList != null) {
				int idx = 0;
				for (ReservationOshiraseCategoryDto dto : dtoList) {
					ret += dto.getRocCategoryName();

					if (dtoList.size()-1 != idx) {
						ret += "<span class='slash'>/</span>";
					}
					idx++;
				}
			}
		}else if(reservationOshiraseDto.getStmgNo() != null) {
			List<StepOshiraseCategoryDto> dtoList = this.hmml02004Logic.getStepOshiraseCategoryDtoList(
					reservationOshiraseDto.getCompanyCd(), reservationOshiraseDto.getStmgNo());
			if (dtoList != null) {
				int idx = 0;
				for (StepOshiraseCategoryDto dto : dtoList) {
					ret += dto.getRocCategoryName();

					if (dtoList.size()-1 != idx) {
						ret += "<span class='slash'>/</span>";
					}
					idx++;
				}
			}
		}

		return ret;
	}

	/**
	 * お知らせ有り
	 *
	 * @return
	 */
	public boolean isExistsOshirase() {
		if (this.oshiraseDtoItems != null && this.oshiraseDtoItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * HTMLタグ除去
	 *
	 * @return
	 */
	public String getReplaceRoText() {
		String s = this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoText();
		return s.replaceAll("<.+?>", "");
	}

	/**
	 * 診察券部分の背景に診察券画像を設定
	 * @return
	 */
	public String getPatientRegistrationCardDivStyle() {
		return "background-image:url('" + this.patientRegistrationCardImgUrl + "');";
	}

	/**
	 * 診察券バーコード画像src
	 * @return
	 */
	public String getPatientRegistrationCardBarCodeImgSrc() {
		if(this.patientRegistrationCardBarCodeImgUrl != null) {
			return this.patientRegistrationCardBarCodeImgUrl;
		}else {
			return "";
		}
	}

}