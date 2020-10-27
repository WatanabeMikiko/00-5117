/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 新規会員クーポン表示画面
 */
package jp.co.groony.hm.web.hmml.hmml007;

import java.sql.Timestamp;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;

/**
 * PC用会員ページ － 新規会員クーポン表示画面
 *
 * @author abe
 *
 */
public class Hmml00700Page extends HmmlPage {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/
    /**
     * クーポンアクセスキー
     */
	@PageScope
    public String couponKey;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

    /**
     * 端末ID
     */
	@PageScope
    public String termId;

    /**
     * 発行クーポン番号
     */
	@PageScope
    public Integer pctPrintCouponNo;

    /**
     * クーポンアクセスキー（ランダムな文字列）
     */
	@PageScope
    public String pctCouponKey;

    /**
     * 発行時タイトル
     */
	@PageScope
    public String pctTitle;

    /**
     * 発行時割引種別
     */
	@PageScope
    public String pctWariSyu;

    /**
     * 商品名
     */
	@PageScope
    public String gdsName;

    /**
     * 発行時割引区分
     */
	@PageScope
    public String pctDiscountKbn;

    /**
     * 発行時割引円
     */
	@PageScope
	@NumberConverter(pattern = "#,##0")
    public Integer pctDiscountPrice;

    /**
     * 発行時割引％引き
     */
	@PageScope
    public Integer pctDiscountPercent;

    /**
     * 発行時適応期限有無
     */
	@PageScope
    public boolean pctLimitFlg;

    /**
     * 発行時適応期限
     */
	@PageScope
    public Timestamp pctLimitDate;

    /**
     * 発行時適応期限 年
     */
	@PageScope
    public String pctLimitDateYy;

    /**
     * 発行時適応期限 月
     */
	@PageScope
    public String pctLimitDateMm;

    /**
     * 発行時適応期限 日
     */
	@PageScope
    public String pctLimitDateDd;

    /**
     * 発行時適応期限 曜日
     */
	@PageScope
    public String pctLimitDateWeek;

	/**
     * クーポン内容（新規会員用）
     */
	@PageScope
    public String mcTextHtml;

	/**
	 * 会員向け会社名
	 */
	@PageScope
	public String coKaiinSyaMei;

	/**
	 * 店舗名
	 */
	@PageScope
	public String coOfficeMei;

	/**
	 * 電話番号
	 */
	@PageScope
	public String coOfficeTelNo;

	/**
	 * 住所
	 */
	@PageScope
	public String coOfficeAddress;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

    /**
     * クーポンエラーフラグ
     */
	@PageScope
    public boolean errCouponFlag;

    /**
     * クーポン使用済みフラグ
     */
	@PageScope
    public boolean usedCouponFlag;


	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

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
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml00700Logic hmml00700Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<?> initialize() {

		if (this.redirectPreviewFlag) {
			hmml00700Logic.setPreviewCoupon(this);
			return null;
		}

		//既に取得した場合はなにもしない
		if (GrStr.isBlank(this.couponKey)) {
			this.errCouponFlag = true;
		} else {
			this.errCouponFlag = false;

			try {
				String[] ckArr = this.couponKey.split("-");

				this.sCompanyCd = Integer.parseInt(ckArr[0]);
				this.sOfficeCd = Integer.parseInt(ckArr[1]);
				this.termId = ckArr[2];
				this.pctPrintCouponNo = Integer.parseInt(ckArr[3]);
				this.pctCouponKey = ckArr[4];

				hmml00700Logic.setCoupon(this);

			} catch (Exception e) {
				this.errCouponFlag = true;
			}
		}
		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<?> prerender() {
		this.hasMessages = FacesMessageUtil.hasMessages();

		return null;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 発行時割引種別 会計
	 * @return true:会計、false:以外
	 */
	public boolean isPctWariSyuAccount() {

		return HmConst.MC_WARI_SYU_ACCOUNT.equals(this.pctWariSyu);

	}

	/**
	 * 発行時割引種別 商品
	 * @return true:商品、false:以外
	 */
	public boolean isPctWariSyuGoods() {

		return HmConst.MC_WARI_SYU_GOODS.equals(this.pctWariSyu);

	}

	/**
	 * 発行時割引区分 円
	 * @return true:円、false:以外
	 */
	public boolean isPctDiscountKbnPrice() {

		return HmConst.MC_DISCOUNT_KBN_YEN.equals(this.pctDiscountKbn);

	}

	/**
	 * 発行時割引区分 パーセント
	 * @return true:パーセント、false:以外
	 */
	public boolean isPctDiscountKbnPercent() {

		return HmConst.MC_DISCOUNT_KBN_PERCENT.equals(this.pctDiscountKbn);

	}

	/**
	 * 割引が0か判定
	 * @return true:割引が0、false:割引が0以外
	 */
	public boolean isPctDiscountZero() {

		if ( this.isPctDiscountKbnPrice() ) return (this.pctDiscountPrice == null || this.pctDiscountPrice == 0);
		if ( this.isPctDiscountKbnPercent() ) return (this.pctDiscountPercent == null || this.pctDiscountPercent == 0);

		return false;
	}

	/**
	 * 注意書き表示可否
	 */
	public boolean getmcTextHtmlDisp(){
		return !GrStr.isBlank(this.mcTextHtml);
	}
}
