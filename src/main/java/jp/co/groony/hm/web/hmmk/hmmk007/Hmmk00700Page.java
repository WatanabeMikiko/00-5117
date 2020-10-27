/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmk/hmmk007/Hmmk00700Page.java,v 1.1 2010/09/02 05:47:53 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/09/02 05:47:53 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmk.hmmk007;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;

/**
 * 新規会員クーポン表示 ページ
 * 
 * @author kakuta
 */
public class Hmmk00700Page extends HmmkPage {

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
     * 会社コード
     */
	@PageScope
    public Integer companyCd;
    
    /**
     * オフィスコード
     */
	@PageScope
    public Integer officeCd;
	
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
	@TimestampConverter(pattern="yyyy/MM/dd")
    public Timestamp pctLimitDate;
    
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
	 * 会社ロゴ
	 */
	@PageScope
	public String coLogoImage;
	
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
/* メンバ変数										*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmmk00700Logic hmmk00700Logic;
	
/*----------------------------------------------*/
/* メソッド											*/
/*----------------------------------------------*/	
	/**
	 * 初期処理
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {

		this.createIco(this.request);

		if (this.redirectPreviewFlag) {
			hmmk00700Logic.setPreviewCoupon(this);
			return null;
		}

		//既に取得した場合はなにもしない
		if (GrStr.isBlank(this.couponKey)) {
			this.errCouponFlag = true;
		} else {
			this.errCouponFlag = false;
			
			try {			
				String[] ckArr = this.couponKey.split("-");
				
				this.companyCd = Integer.parseInt(ckArr[0]);
				this.officeCd = Integer.parseInt(ckArr[1]);
				this.termId = ckArr[2];
				this.pctPrintCouponNo = Integer.parseInt(ckArr[3]);
				this.pctCouponKey = ckArr[4];
				
				hmmk00700Logic.setCoupon(this);
			
			} catch (Exception e) {
				this.errCouponFlag = true;
			} 
		}
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		return null;
	}

/*----------------------------------------------*/
/* プロパティ										*/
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
	 * 画像表示可否
	 */
	public boolean getlogoImageDisp(){
		return !GrStr.isBlank(this.coLogoImage);
	}

	/**
	 * 注意書き表示可否
	 */
	public boolean getmcTextHtmlDisp(){
		return !GrStr.isBlank(this.mcTextHtml);
	}

	public String getlogoImageSrc() throws IOException {
		//画像の存在チェック
		if(!GrFile.isExistFile(
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				this.companyCd +
				File.separator +
				HmConst.COMPANY_LOGO_FOLDER_NAME + 
				File.separator +
				this.coLogoImage)){
			return "";
		}
		
		//ダウンロードパスを設定
		String coLogoImageFilePath = 
			HmConst.COMPANY_FOLDER_NAME +
			"/" +
			this.companyCd +
			"/" +
			HmConst.COMPANY_LOGO_FOLDER_NAME;
		
		return "../hmmk009/hmmk00900.html?dataPath=" + coLogoImageFilePath + "/" + this.coLogoImage;
	}
	
}
