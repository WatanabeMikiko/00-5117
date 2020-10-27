/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 会員情報変更完了画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 *  PC用会員ページ － 会員情報変更完了画面
 *
 * @author abe
 *
 */
public class Hmml01072Page extends HmmlPage {


	/**
	 * 会員ランク機能フラグ
	 */
	@PageScope
	public boolean customizeMemberRankFlg;

	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

		// スタイル指定
		this.hmmlDataDto.setStyleColor("profile");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setDisplayReservation(false);	// レイアウト予約 非表示


        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();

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
	 * 戻る処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<?> doBack() throws IOException {

		//会員ランクなら来店履歴へ遷移
		if (customizeMemberRankFlg) {

			response.sendRedirect("../../hmml/hmml008/hmml00800.html" + this.getUrlParam());
			this.facesContext.responseComplete();

			return null;

		} else {

			return Hmml01000Page.class;
		}

	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

}
