/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 会員登録完了画面
 */
package jp.co.groony.hm.web.hmml.hmml001;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01003Page;
import jp.co.groony.util.GrStr;

/**
 * PC用会員ページ － 会員登録完了画面
 *
 * @author abe
 *
 */
public class Hmml00102Page extends Hmml001Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 顧客 姓
	 */
	@PageScope
	public String kyaNameSei;

	/**
	 * 顧客 名
	 */
	@PageScope
	public String kyaNameMei;

	/**
	 * 顧客 フリガナ
	 */
	@PageScope
	public String kyaFurigana;

	/**
	 * 顧客 パスワード
	 */
	@PageScope
	public String kyaPass;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * hmml01001スキップフラグ
	 */
	@PageScope
	public boolean hmml01001SkipFlg;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

		// 担当者未定モード [パラメータ] hmml01001.skip = "on" でスキップ
		if (GrStr.compareString(this.hmCommonLogic.getStrParam(this.sCompanyCd, null, "hmml01001.skip"), HmConst.PARAM_ON)) {
			this.hmml01001SkipFlg = true;
		} else {
			this.hmml01001SkipFlg = false;
		}

		// スタイル指定
		this.hmmlDataDto.setStyleColor("signup");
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
	 * 次へ
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01003() {

//		System.out.println("tempRegistNum=" + this.tempRegistNum.toString());

		return Hmml01003Page.class;
	}

	/**
	 * ご予約の続き リンク
	 * @return String
	 */
	public String getReservRegistUri() {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml010/hmml01003.html?tempRegistNum=" + this.tempRegistNum.toString();
	}


	/**
	 * ご予約内容のご確認へ リンク
	 * @return String
	 */
	public String getGoReservHref() {
		return getReservRegistUri();
	}

	/**
	 * 予約を続ける リンク
	 * @return String
	 */
	public String getGoReservRegistHref() {
		return getReservRegistUri();
	}


	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

}
