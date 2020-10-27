/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * プライバシーポリシー画面
 */
package jp.co.groony.hm.web.hmml.hmml002;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;

/**
 *  PC用会員ページ － プライバシーポリシー画面
 *
 * @author abe
 *
 */
public class Hmml00200Page extends HmmlPage {

	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

		// スタイル指定
		this.hmmlDataDto.setStyleColor("pp");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setDisplayReservation(false);	// レイアウト予約 非表示

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() {
		this.hasMessages = FacesMessageUtil.hasMessages();

		return null;
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

}
