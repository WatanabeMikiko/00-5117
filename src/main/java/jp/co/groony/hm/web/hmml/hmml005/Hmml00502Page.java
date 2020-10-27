/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約取消し結果画面
 */
package jp.co.groony.hm.web.hmml.hmml005;

import java.io.IOException;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.LoginKokyakuMemberRankDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 *  PC用会員ページ － 予約取消し結果画面
 *
 * @author abe
 *
 */
public class Hmml00502Page extends HmmlPage {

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

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml00502Logic hmml00502Logic;


	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();
        if (this.customizeMemberRankFlg) {

			LoginKokyakuMemberRankDto loginKokyakuMemberRankDto =
				this.hmml00502Logic.getLoginKokyakuMemberRankDto(this.sCompanyCd, this.kokyakuLoginDto.getKokyakuCd());
			if (loginKokyakuMemberRankDto != null) {

				this.memberRankReservationFlg = loginKokyakuMemberRankDto.isMemberRankReservationFlg();
			} else {
				//予約登録不可
				this.memberRankReservationFlg = false;
			}
        }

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
	 * 他のご予約内容の確認 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoOtherReservHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml005/hmml00500.html" + this.getUrlParam();
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

}
