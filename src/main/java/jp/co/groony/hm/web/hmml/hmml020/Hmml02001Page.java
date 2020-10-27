package jp.co.groony.hm.web.hmml.hmml020;

import java.io.IOException;

import javax.faces.internal.FacesMessageUtil;

import org.apache.log4j.Logger;
import org.seasar.framework.aop.annotation.RemoveSession;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.web.hmml.HmmlPage;

/**
 * LiveMembersアプリ用オートログイン
 * @author shirokawa
 */
public class Hmml02001Page extends HmmlPage {

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmml02001Page.class);

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 顧客コード
	 */
	@PageScope
	public Integer kokyakuCd;

	/**
	 * アプリ用パスワード
	 */
	@PageScope
	public String appPassword;

	/**
	 * パスワード
	 */
	@PageScope
	public String kyaPassword;

	/**
	 * リターンコード
	 */
	@PageScope
	public Integer ret;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml02001Logic hmml02001Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<?> initialize() {

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() {

		this.logoutStatus = true;
		doLogin();

		if(this.logoutStatus){
			// ログアウト処理
			this.session.setAttribute( HmConst.LOGOUT_STATUS, true );
			this.logoutStatus = true;
			clearKokyakuLoginDto();
			clearHmmlDataDto();
		}

		//ライブメンバーズアクセスログ登録
		try {
			if(this.sCompanyCd != null) {
				this.hmml02001Logic.insLmAccessLog(this.sCompanyCd, 3, request, this.getUserAgent(true));
			}
		} catch (Exception e) {
			clog.warn("ライブメンバーズアクセスログ登録失敗", e);
		}

		return null;
	}

	/**
	 * ログイン処理
	 * @return Class
	 */
	public void doLogin() {

		KokyakuLoginDto kyaDto = null;

		this.ret = null;

		//マルチログイン対応かどうかで処理を分ける
		if(this.isLmappMultiLogin()) {
			this.ret = 0;
			//ログイン処理
			try {
				kyaDto = this.hmml02001Logic.loginProcByCompanyCdOfficeCdKokyakuCdAppPassword(this.companyCd, this.officeCd, this.kokyakuCd, this.appPassword);
			} catch(SRuntimeException e) {
				FacesMessageUtil.addInfoMessage(e.getMessageCode());
				this.ret = -99;
				return;
			}

			// 顧客ログイン情報をセッションスコープのメンバに設定
			this.kokyakuLoginDto.setKokyakuCd(kyaDto.getKokyakuCd());		// 顧客コード
			this.kokyakuLoginDto.setCompanyCd(kyaDto.getCompanyCd());		// 会社コード
			this.kokyakuLoginDto.setOfficeCd(kyaDto.getOfficeCd());			// 店舗コード
			this.kokyakuLoginDto.setKyaName(kyaDto.getKyaName());			// 顧客名
			this.kokyakuLoginDto.setKyaNameSei(kyaDto.getKyaNameSei());			// 顧客名
			this.kokyakuLoginDto.setKyaNameMei(kyaDto.getKyaNameMei());			// 顧客名
			this.kokyakuLoginDto.setKyaFurigana(kyaDto.getKyaFurigana());	// フリガナ
			this.kokyakuLoginDto.setKyaMailAddress(kyaDto.getKyaMailAddress());	// メールアドレス
			this.kokyakuLoginDto.setKyaKaiinNo(kyaDto.getKyaKaiinNo());		// 会員番号
			this.kokyakuLoginDto.setKyaPublicKaiinNo(kyaDto.getKyaPublicKaiinNo());//公開会員番号

			this.kokyakuLoginDto.setKyaLastPurchaseDate(kyaDto.getKyaLastPurchaseDate());	// 最終購入日

			this.kokyakuLoginDto.setKyaPoint(kyaDto.getKyaPoint());		// 累計ポイント
			this.kokyakuLoginDto.setKyaMyTenpo(kyaDto.getKyaMyTenpo());		// マイ店舗（オフィスコード）

			this.kokyakuLoginDto.setPatientRegistrationCardNumber(kyaDto.getPatientRegistrationCardNumber());//診察券番号

			// sessionにセット
			this.session.setAttribute(HmConst.HMML_LOGIN_USER_SESSION_KEY, this.kokyakuLoginDto);

			this.session.setAttribute( HmConst.LOGOUT_STATUS, false );
			this.logoutStatus = false;

			this.sCompanyCd = kyaDto.getCompanyCd();
			this.session.setAttribute(SESSION_COMPANY_CD_NAME, this.sCompanyCd);
			this.sKokyakuCd = kyaDto.getKokyakuCd();
			this.session.setAttribute(SESSION_KOKYAKU_CD_NAME, this.sKokyakuCd);
			this.sOfficeCd = kyaDto.getOfficeCd();
			this.session.setAttribute(SESSION_OFFICE_CD_NAME, this.sOfficeCd);

		}else {
			//ログイン処理（従来処理）
			try {
				kyaDto = this.hmml02001Logic.loginProcByKokyakuCd(this.kokyakuCd, this.kyaPassword);
			} catch(SRuntimeException e) {
				FacesMessageUtil.addInfoMessage(e.getMessageCode());
				return;
			}

			// 顧客ログイン情報をセッションスコープのメンバに設定
			this.kokyakuLoginDto.setKokyakuCd(kyaDto.getKokyakuCd());		// 顧客コード
			this.kokyakuLoginDto.setCompanyCd(kyaDto.getCompanyCd());		// 会社コード
			this.kokyakuLoginDto.setKyaName(kyaDto.getKyaName());			// 顧客名
			this.kokyakuLoginDto.setKyaNameSei(kyaDto.getKyaNameSei());			// 顧客名
			this.kokyakuLoginDto.setKyaNameMei(kyaDto.getKyaNameMei());			// 顧客名
			this.kokyakuLoginDto.setKyaFurigana(kyaDto.getKyaFurigana());	// フリガナ
			this.kokyakuLoginDto.setKyaMailAddress(kyaDto.getKyaMailAddress());	// メールアドレス
			this.kokyakuLoginDto.setKyaKaiinNo(kyaDto.getKyaKaiinNo());		// 会員番号
			this.kokyakuLoginDto.setKyaPublicKaiinNo(kyaDto.getKyaPublicKaiinNo());//公開会員番号

			this.kokyakuLoginDto.setKyaLastPurchaseDate(kyaDto.getKyaLastPurchaseDate());	// 最終購入日

			this.kokyakuLoginDto.setKyaPoint(kyaDto.getKyaPoint());		// 累計ポイント
			this.kokyakuLoginDto.setKyaMyTenpo(kyaDto.getKyaMyTenpo());		// マイ店舗（オフィスコード）

			// sessionにセット
			this.session.setAttribute(HmConst.HMML_LOGIN_USER_SESSION_KEY, this.kokyakuLoginDto);

			this.session.setAttribute( HmConst.LOGOUT_STATUS, false );
			this.logoutStatus = false;

			this.sCompanyCd = kyaDto.getCompanyCd();
			this.session.setAttribute(SESSION_COMPANY_CD_NAME, this.sCompanyCd);
			this.sKokyakuCd = kyaDto.getKokyakuCd();
			this.session.setAttribute(SESSION_KOKYAKU_CD_NAME, this.sKokyakuCd);

		}

	}

	/**
	 * Sessinの顧客ログイン情報をクリア
	 */
	@RemoveSession(name="HMML_LOGIN_USER_SESSION_KEY")
	public void clearKokyakuLoginDto() {
		this.kokyakuLoginDto = null;
	}

	/**
	 * SessinのHMML共通データをクリア
	 */
	@RemoveSession(name="HMML_COMMON_DATA_SESSION_KEY")
	public void clearHmmlDataDto() {
		this.hmmlDataDto = null;
	}

	/**
	 * ブラウザでテストする用
	 * @return String
	 * @throws IOException
	 */
	public String getgoHmml02002Href() throws IOException {
		if(this.isLmappMultiLogin()) {
			return "../../hmml/hmml020/hmml02012.html" + this.getUrlParamForApp() + "&companyCd=" + this.companyCd + "&officeCd=" + this.officeCd + "&kokyakuCd=" + this.kokyakuCd;
		}else {
			return "../../hmml/hmml020/hmml02002.html" + this.getUrlParamForApp();
		}
	}

}
