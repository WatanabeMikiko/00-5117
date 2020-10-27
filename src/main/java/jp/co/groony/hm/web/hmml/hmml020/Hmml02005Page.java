package jp.co.groony.hm.web.hmml.hmml020;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03090Page;
import jp.co.groony.util.GrStr;

/**
 * LiveMembersアプリ 店舗地図
 *
 * @author ikemoto
 */
public class Hmml02005Page extends HmmlPage{

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗紹介 地図
	 */
	public String syoukaiMapUrl;

	/**
	 * 店舗紹介 アクセス
	 */
	public String syoukaiAccessText;


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml02005Logic hmml02005Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<?> initialize() {

		if(this.appPageRestoreData != null) {
			this.hmml02005Logic.restorePage(Hmml02005Page.class, this, this.appPageRestoreData);
			this.appPageRestoreData = null;
		}

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {

		this.lmappSetSessionStatus(true, this.hmml02005Logic);

		//マルチログイン対応後はログアウト状態を許さない
		if(this.isLmappMultiLogin() && (this.logoutStatus == null || this.logoutStatus)){
			return Hmml02000Page.class;
		}

		ReservationTextManagementDto rtm = this.hmml02005Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		this.syoukaiMapUrl = rtm.getSyoukaiMapUrl();
		this.syoukaiAccessText = GrStr.newlineToBrtag(rtm.getSyoukaiAccessText());

		return null;
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class<? extends HmmlPage> doBackPage() {
		return Hmml02004Page.class;
	}

	/**
	 * ログイン
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml03090() {
		this.appPageBackupData = this.hmml02005Logic.backupPage(Hmml02005Page.class, this);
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
	 * 地図有無
	 * @return
	 */
	public boolean isExistSyoukaiMap(){
		return !GrStr.isBlank(this.syoukaiMapUrl);
	}

	/**
	 * アクセス有無
	 * @return
	 */
	public boolean isExistSyoukaiAccessText(){
		return !GrStr.isBlank(this.syoukaiAccessText);
	}
}