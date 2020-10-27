/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmh/hmmh001/Hmmh00101Page.java,v 1.1 2010/06/17 08:21:31 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:21:31 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmh.hmmh001;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HansokuUserDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 担当者選択
 * @author kakuta
 *
 */
public class Hmmh00101Page extends Hmmh001Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 担当者行リスト
	 */
	@PageScope
	public List<TantouRow> tantouRowItems;	
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	

	/**
	 * 担当者ID（ユーザID）
	 */
	public String tantouId;
	
	/**
	 * 担当者名（ユーザ名）
	 */
	public String tantouName;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
	/**
	 * 担当者行
	 */
	public TantouRow tantouRow;	
	
	/**
	 * 担当者列
	 */
	public List<HansokuUserDto> tantouColItems;
	
	/**
	 * 担当者
	 */
	public HansokuUserDto tantouCol;
	
	/**
	 * ユーザID
	 */
	public String haUserId;
	
	/**
	 * ユーザ名
	 */
	public String haUserName;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public Hmmh00101Logic hmmh00101Logic;
	
	/**
	 * 販売促進ユーザDTOリスト
	 */
	public List<HansokuUserDto> hansokuUserList;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ユーザ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit00101;
	
	/**
	 * ユーザ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00101;
	
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00101;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00101;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00101;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00101;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00101;	
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {
		
		this.haUserSerch(false);
		
		this.tantouRowItems = 
			hmmh00101Logic.setTantouRowItems(this.hansokuUserList);
		
		return null;
	}	

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		return null;
	}
	
	/**
	 * ユーザ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void haUserSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		// 全件数取得
		this.allDataCnt = 
			this.hmmh00101Logic.selectTantouCount(this);
		
		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 担当者一覧の取得（ページ単位）
		this.hansokuUserList = 
			hmmh00101Logic.selectTantou(this);
		
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00101 == null ? 0 : this.page00101;
		this.clkPrevFlg = this.clkPrevFlg00101 == null ? false : this.clkPrevFlg00101;
		this.clkNextFlg = this.clkNextFlg00101 == null ? false : this.clkNextFlg00101;
		
		this.page00101 = null;
		this.clkPrevFlg00101 = null;
		this.clkNextFlg00101 = null;
	}
	
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmmh00101Page.class;
	}
				
	/**
	 * 顧客種別選択画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="orderFormDto")
	public Class doHmmh00102() {
		
		this.orderFormDto.setHaUserId(tantouId);
		this.orderFormDto.setHaUserName(tantouName);
		
		if (orderFormDto.getOrderNo() != null) {
			
			//注文情報入力画面に遷移
			return Hmmh00103Page.class;
		}
		
		//顧客種別選択画面に遷移
		return Hmmh00102Page.class;
	}
	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMH_LAYOUT_HTML;
	}
	
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00101 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00101;
	}
    
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit00101;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00101 = pageLimit;
	}
    
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getIniPageLimit(){
		
		return 9;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ								*
/*----------------------------------------------*/	
	/**
	 * ユーザID設定
	 * @return
	 */
	public String getTantouOnclick() {
		return "doHmmh00102Submit('" + this.haUserId + "','" + this.haUserName + "');";
	}
}
