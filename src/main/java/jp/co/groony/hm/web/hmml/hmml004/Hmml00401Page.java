/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * パスワード送信結果画面
 */
package jp.co.groony.hm.web.hmml.hmml004;

import java.io.IOException;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmml.HmmlPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 *  PC用会員ページ － パスワード送信結果画面
 *
 * @author abe
 *
 */
public class Hmml00401Page extends HmmlPage {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml00401Logic hmml00401Logic;

	/**
	 * 会員ランク機能フラグ
	 */
	@PageScope
	public boolean customizeMemberRankFlg;

	/**
	 * TOPログインフラグ
	 */
	@PageScope
	public boolean topLoginFlg;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();

        //TOPログインフラグ
        this.topLoginFlg = false;
		ReservationTextManagementDto reservationTextManagementDto = this.hmml00401Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {
			this.topLoginFlg = reservationTextManagementDto.isTopLoginFlg();
		}

		// スタイル指定
		this.hmmlDataDto.setStyleColor("password");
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
	 * 新規ご予約 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoReservTopHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml010/hmml01000.html" + this.getUrlParam();
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

	/**
	 * ログインが必要
	 * @return
	 */
	public boolean isRequiredLogin() {

		return this.customizeMemberRankFlg || this.topLoginFlg;
	}
}
