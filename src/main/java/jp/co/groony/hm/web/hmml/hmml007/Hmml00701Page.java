/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * バックエンド(HMMA)からの新規会員クーポン表示
 */
package jp.co.groony.hm.web.hmml.hmml007;

import java.sql.Timestamp;

import jp.co.groony.hm.web.hmml.HmmlPage;

import org.seasar.teeda.extension.annotation.scope.RedirectScope;

/**
 * PC用会員ページ － 新規会員クーポン表示画面へのリダイレクト
 *
 * @author abe
 *
 */
public class Hmml00701Page extends HmmlPage {

	/*----------------------------------------------*/
	/* データ項目									*/
	/*----------------------------------------------*/

	/**
	 * プレビューフラグ
	 */
	@RedirectScope
	public boolean redirectPreviewFlag;
	/**
	 * 会社コード
	 */
	@RedirectScope
	public Integer redirectCompanyCd;

	/**
	 * 発行時タイトル
	 */
	@RedirectScope
	public String redirectPctTitle;

	/**
	 * 発行時割引種別
	 */
	@RedirectScope
	public String redirectPctWariSyu;

	/**
	 * 商品名
	 */
	@RedirectScope
	public String redirectGdsName;

	/**
	 * 発行時割引区分
	 */
	@RedirectScope
	public String redirectPctDiscountKbn;

	/**
	 * 発行時割引円
	 */
	@RedirectScope
	public Integer redirectPctDiscountPrice;

	/**
	 * 発行時割引％引き
	 */
	@RedirectScope
	public Integer redirectPctDiscountPercent;

	/**
	 * 発行時適応期限有無
	 */
	@RedirectScope
	public boolean redirectPctLimitFlg;

	/**
	 * 発行時適応期限
	 */
	@RedirectScope
	public Timestamp redirectPctLimitDate;

	/**
	 * クーポン内容（新規会員用）
	 */
	@RedirectScope
	public String redirectMcTextHtml;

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
	public Class<?> prerender() {

		return null;
	}

	/**
	 * 新規会員クーポン表示画面遷移
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml00700() {

		this.redirectPreviewFlag = true;

		return Hmml00700Page.class;
	}

}
