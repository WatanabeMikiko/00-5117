/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma027/Hmma02700Page.java,v 1.14 2010/09/06 08:40:40 anzawa Exp $
 * VERSION   : $Revision: 1.14 $
 * DATE      : $Date: 2010/09/06 08:40:40 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma027;

import java.io.IOException;
import java.text.ParseException;

import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import org.seasar.framework.exception.SRuntimeException;

/**
 * 目標管理
 * @author fukuie
 *
 */
public class Hmma02700Page extends Hmma027Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 定数		    								*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02700Logic hmma02700Logic;

	/*----------------------------------------------*/
	/* 表示項目 										*/
	/*----------------------------------------------*/

	/**
	 * 一番新しい入力している年月
	 */
	public String maxMonth;

	/*----------------------------------------------*/
	/* ページ遷移操作情報								*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 保持項目										*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ajax変数										*/
	/*----------------------------------------------*/

	/**
	 * 店舗グループNO
	 */
	public String tenpoGNo;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma027_hmma02700";

	/*----------------------------------------------*/
	/* メソッド 									*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception, IOException, MessagingException {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//店舗グループセット
		this.initTenpoGroup(false);

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		this.maxMonth = this.hmma02700Logic.getObjectivesLastMonth(this.getHansokuUserDto().getCompanyCd(),officeCd );
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 選択店舗の目標の最終登録期年月を取得
	 * @return n期のyyyy年MM月
	 */
	public String ajaxChangeDate() throws ParseException{
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.tenpoGNo));
		String res = "";
		res = this.hmma02700Logic.getObjectivesLastMonth(this.getHansokuUserDto().getCompanyCd(), officeCd);
		String[] ret = {res,""};
		return JSON.encode(ret);
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/
	/**
	 * 入力ボタン
	 */
	public Class doHmma02706Input(){

		this.screenMode = HmConst.SALES_OBJECTIVES_INPUT_MODE;

		//１ヶ月の売上単位目標入力へ遷移
		return Hmma02706Page.class;
	}

	/**
	 * 編集/確認ボタン
	 */
	public Class doHmma02706Edit(){

		this.screenMode = HmConst.SALES_OBJECTIVES_VIEW_MODE;

		//１ヶ月の売上単位目標入力へ遷移
		return Hmma02706Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * メッセージ制御のダイナミックプロパティ
	 * @return
	 */
	public String getDispMessageTrueStyle() {
		String strRet = "";
		if (GrStr.nullChanged(this.maxMonth,"") == "") {
			strRet = "display:none;";
		}
		return strRet;
	}

	/**
	 * メッセージ制御のダイナミックプロパティ
	 * @return
	 */
	public String getDispMessageFalseStyle() {
		String strRet = "";
		if (GrStr.nullChanged(this.maxMonth,"") != "") {
			strRet = "display:none;";
		}
		return strRet;
	}


	public String getMaxDispTrueStyle() {
		String strRet = "";
		if (this.maxMonth == null) {
			strRet = "display:none;";
		}
		return strRet;
	}

	public String getMaxDispFalseStyle() {
		String strRet = "";
		if (this.maxMonth != null) {
			strRet = "display:none;";
		}
		return strRet;
	}


	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
