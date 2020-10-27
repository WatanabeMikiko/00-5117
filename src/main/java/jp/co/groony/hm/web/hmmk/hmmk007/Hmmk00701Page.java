/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmk/hmmk007/Hmmk00700Page.java,v 1.1 2010/09/02 05:47:53 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/09/02 05:47:53 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmk.hmmk007;

import java.sql.Timestamp;

import jp.co.groony.hm.web.hmmk.HmmkPage;

import org.seasar.teeda.extension.annotation.scope.RedirectScope;

/**
 * 新規会員クーポン プレビューインターフェイス ページ
 * 
 * @author kakuta
 */
public class Hmmk00701Page extends HmmkPage {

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
/* メソッド											*/
/*----------------------------------------------*/	
	/**
	 * 初期処理
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		return null;
	}

	/**
	 * 新規会員クーポン表示画面遷移
	 * @return
	 */
	public Class doHmmk00700() {
		
		this.redirectPreviewFlag = true;
		
		return Hmmk00700Page.class;
	}

}
