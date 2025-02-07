package jp.co.groony.hm.web.hmml.hmml030;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01015Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02000Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02004Page;

/**
 * LMアプリ用会員ページ － 同行者設定
 * @author shirokawa
 */
public class Hmml03015Page extends Hmml01015Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml03015Logic hmml03015Logic;

/*----------------------------------------------*/
/* メソッド */
/*----------------------------------------------*/

	/**
	 * initialize
	 */
	@Override
	public Class<? extends HmmlPage> initialize() {

		if(this.appPageRestoreData != null) {
			this.hmml03015Logic.restorePage(Hmml03015Page.class, this, this.appPageRestoreData);
			this.appPageRestoreData = null;
		}

		return webClassToLmappClass(super.initialize());
	}

	/**
	 * prerender
	 */
	@Override
	public Class<? extends HmmlPage> prerender() throws IOException {
		Class<? extends HmmlPage> ret = webClassToLmappClass(super.prerender());

		//必要項目の設定等を行う
		this.lmappSetSessionStatus(true, this.hmml03015Logic);

		//マルチログイン対応後はログアウト状態を許さない
		if(this.isLmappMultiLogin() && (this.logoutStatus == null || this.logoutStatus)){
			return Hmml02000Page.class;
		}

		// 予約機能使用可能判定
		this.availableReservation = this.hmml03015Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);
		if(!this.availableReservation) {
			return Hmml02004Page.class;
		}

		return ret;
	}

	@Override
	public Class<? extends HmmlPage> doBack() {
		return webClassToLmappClass(super.doBack());
	}

	@Override
	public Class<? extends HmmlPage> doNoAccompany() {
		return webClassToLmappClass(super.doNoAccompany());
	}

	@Override
	public Class<? extends HmmlPage> doAccompany() {
		return webClassToLmappClass(super.doAccompany());
	}

	@Override
	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

}
