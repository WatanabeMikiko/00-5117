package jp.co.groony.hm.web.hmml.hmml020;

import java.io.IOException;
import java.util.List;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03090Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * LiveMembersアプリ ホーム
 * @author shirokawa
 */
public class Hmml02003Page extends HmmlPage {

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmml02001Page.class);

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 顧客コード
	 */
	@PageScope
	public Integer kokyakuCd;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 予約件数
	 */
	@PageScope
	public int reservationCount;

	/**
	 * 予約ページ設定一覧
	 */
	@PageScope
	public List<ReservationTextManagementDto> rtmItems;
	/**
	 * 予約ページ設定一覧インデックス
	 */
	@PageScope
	public int rtmIndex;
	/**
	 * オフィス名
	 */
	@PageScope
	public String ofName;
	/**
	 * 店舗紹介 最寄り駅
	 */
	@PageScope
	public String syoukaiMoyoriEkiText;

	/**
	 * 顧客名称
	 */
	@PageScope
	public String kyaName;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml02003Logic hmml02003Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<?> initialize() {

		if(this.appPageRestoreData != null) {
			this.hmml02003Logic.restorePage(Hmml02003Page.class, this, this.appPageRestoreData);
			this.appPageRestoreData = null;
		}

		//ライブメンバーズアクセスログ登録
		try {
			this.hmml02003Logic.insLmAccessLog(this.sCompanyCd, 3, request, this.getUserAgent(true));
		} catch (Exception e) {
			clog.warn("ライブメンバーズアクセスログ登録失敗", e);
		}

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {

		this.lmappSetSessionStatus(false, this.hmml02003Logic);

		if(this.logoutStatus){
			if(this.sKokyakuCd == null && this.kokyakuCd != null){
				this.sKokyakuCd = this.kokyakuCd;
				this.session.setAttribute(SESSION_KOKYAKU_CD_NAME, this.sKokyakuCd);
			}
		}else{
			if(!this.kokyakuLoginDto.getKokyakuCd().equals(this.sKokyakuCd)){
				this.sKokyakuCd = this.kokyakuLoginDto.getKokyakuCd();
				this.session.setAttribute(SESSION_KOKYAKU_CD_NAME, this.sKokyakuCd);
			}
		}

		if(this.sKokyakuCd == null){
			return Hmml02000Page.class;
		}

		if(this.sCompanyCd == null){
			KokyakuLoginDto kyaDto = this.hmml02003Logic.getKokyakuByKokyakuCd(this.sKokyakuCd);
			this.sCompanyCd = kyaDto.getCompanyCd();
			this.session.setAttribute(SESSION_COMPANY_CD_NAME, this.sCompanyCd);
		}

		this.sOfficeCd = null;
		this.session.removeAttribute(SESSION_OFFICE_CD_NAME);

		if(this.logoutStatus){
			this.reservationCount = 0;
		}else{
			this.reservationCount = this.hmml02003Logic.getCntReservation(this.sCompanyCd, this.kokyakuLoginDto.getKyaKaiinNo());
		}

		this.rtmItems = this.hmml02003Logic.selectLmappOfficeList(this.sCompanyCd, this.sKokyakuCd);

		if(this.rtmItems == null || this.rtmItems.size() == 0){
			//店舗登録
			return Hmml02009Page.class;
		}

		return null;
	}

	/**
	 * 店舗選択
	 * @return Class
	 */
	public Class<? extends HmmlPage> doOfficeSelect() {

		this.sCompanyCd = this.rtmItems.get(this.rtmIndex).getCompanyCd();
		this.session.setAttribute(SESSION_COMPANY_CD_NAME, this.sCompanyCd);
		this.sOfficeCd = this.rtmItems.get(this.rtmIndex).getOfficeCd();
		this.session.setAttribute(SESSION_OFFICE_CD_NAME, this.sOfficeCd);

		return Hmml02004Page.class;
	}

	/**
	 * 系列店追加
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml02009() {
		return Hmml02009Page.class;
	}

	/**
	 * LiveMembersとは
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml02010() {
		return Hmml02010Page.class;
	}

	/**
	 * ログイン
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml03090() {
		this.appPageBackupData = this.hmml02003Logic.backupPage(Hmml02003Page.class, this);
		return Hmml03090Page.class;
	}

	/**
	 * HMMLアプリ用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_APP_LAYOUT_HTML;
	}

	/**
	 * 予約有り
	 * @return
	 */
	public boolean isReservation(){
		return this.reservationCount > 0;
	}

	/**
	 * 店舗のリンク
	 * @return
	 */
	public String getRtmLinkOnClick(){
		return "linkSubmit('includeChildBody:hmml02003Form:rtmItems:" + this.rtmIndex + ":doOfficeSelect');";
	}

	/**
	 * アイキャッチ画像表示するか？
	 * @return
	 */
	public boolean isSyoukaiEyeCatchingImg(){
		return !GrStr.isBlank(this.rtmItems.get(this.rtmIndex).getSyoukaiEyeCatchingImgUrl());
	}

	/**
	 * アイキャッチ画像URL
	 * @return
	 */
	public String getSyoukaiEyeCatchingImgSrc(){
		return this.rtmItems.get(this.rtmIndex).getSyoukaiEyeCatchingImgUrl();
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
	 * 前回来店日時
	 * @return
	 */
	public String getLastVisit(){
		SalesDto salse =  hmml02003Logic.getLastVisit(sCompanyCd, this.rtmItems.get(this.rtmIndex).getOfficeCd(), this.kokyakuLoginDto.getKyaKaiinNo());
		if(salse != null){
			return GrDate.timestampToStr(salse.getSalSalesDate(), "yyyy年MM月dd日");
		}else{
			return "";
		}
	}

	/**
	 * ストアリンクのリンク先
	 * @return
	 */
	public String getStoreLinkHref() {
		if(this.isAndroid()) {
			return "https://play.google.com/store/apps/details?id=jp.co.groony.livemembers";
		}else if(this.isiPhone()) {
			return "https://itunes.apple.com/jp/app/id1286973217";
		}else if(this.isiPad()) {
			return "https://itunes.apple.com/jp/app/id1286973217";
		}else {
			return "https://livemembers.page.link/store";
		}
	}

}
