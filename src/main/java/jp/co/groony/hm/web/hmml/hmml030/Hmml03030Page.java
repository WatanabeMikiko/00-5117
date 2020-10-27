package jp.co.groony.hm.web.hmml.hmml030;

import java.io.IOException;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01030Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02000Page;

/**
 * LMアプリ用会員ページ － 予約ログイン画面
 *
 *
 */
public class Hmml03030Page extends Hmml01030Page {
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ログイン画面からの戻りフラグ
	 */
	@PageScope
	public boolean loginReturnFlag;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmml03030Logic hmml03030Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

		this.loginReturnFlag = false;

		if(this.appPageRestoreData != null) {
			this.hmml03030Logic.restorePage(Hmml03030Page.class, this, this.appPageRestoreData);
			this.appPageRestoreData = null;
			this.loginReturnFlag = true;
		}

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {

		//マルチログイン対応後この画面は廃止
		if(this.isLmappMultiLogin()){
			return Hmml02000Page.class;
		}

		//必要項目の設定等を行う
		this.lmappSetSessionStatus(true, hmml03030Logic);

		this.logoutStatus = (Boolean)this.session.getAttribute( HmConst.LOGOUT_STATUS );

		if(this.logoutStatus == null){
			this.logoutStatus = true;
		}

		if(this.logoutStatus){
			if(this.loginReturnFlag) {
				//ログインしていない場合は戻る
				return Hmml03002Page.class;
			}else {
				this.appPageBackupData = this.hmml03030Logic.backupPage(Hmml03030Page.class, this);
				//まだログイン画面に遷移していない場合は遷移する
				return Hmml03090Page.class;
			}
		}else{
			// セッションから会員番号を取得
			if (this.kokyakuLoginDto == null) {
				this.kokyakuLoginDto = (KokyakuLoginDto)this.session.getAttribute(HmConst.HMML_LOGIN_USER_SESSION_KEY);
			}
			String kaiinNo = this.kokyakuLoginDto.getKyaKaiinNo();
			// 予約可能数のチェック
			if (!hmml01030Logic.isReservationOK(this.sCompanyCd,this.sOfficeCd,kaiinNo)) {
				//予約不可能の場合は戻る
				return Hmml03002Page.class;
			}
			//ログインされている場合は遷移先へ
			return Hmml03003Page.class;
		}

	}

}
