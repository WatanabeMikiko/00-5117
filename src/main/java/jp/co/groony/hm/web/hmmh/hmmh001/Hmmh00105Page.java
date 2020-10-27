/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmh/hmmh001/Hmmh00105Page.java,v 1.1 2010/06/17 08:21:31 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:21:31 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmh.hmmh001;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.OrderFormDetailsDto;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 注文情報確認
 * @author kakuta
 *
 */
public class Hmmh00105Page extends Hmmh001Page {

/*----------------------------------------------*/
/* メンバ変数										*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 注文明細リスト
	 */
	@PageScope
	public List<OrderFormDetailsDto> orderFormDetailsItems;	
	/**
	 * 合計数量
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;△#,##0")
	public Integer totalAmount;
	/**
	 * 合計金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;△#,##0")
	public Integer total;
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 注文商品文字列
	 */
	@PageScope
	public String orderFormString;
		
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
	/**
	 * 注文明細リストインデックス 
	 */
	public Integer orderFormDetailsIndex;	
	
	/**
	 * 商品名
	 */
	public String goodsId;
	
	/**
	 * 商品名
	 */
	public String goodsName;
	
	/**
	 * 数量
	 */
	@NumberConverter(pattern="#,##0;△#,##0")
	public Integer amount;
	
	/**
	 * 注文時商品価格
	 */
	@NumberConverter(pattern="#,##0;△#,##0")
	public Integer goodsPrice;
	
	/**
	 * 注文時商品合計金額(セール・タイムセール適用後、商品割引適用後)
	 */
	@NumberConverter(pattern="#,##0;△#,##0")
	public Integer goodsTotal;
		
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public Hmmh00105Logic hmmh00105Logic;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ユーザ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit00105;
	
	/**
	 * ユーザ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00105;
	
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00105;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00105;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00105;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00105;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00105;	
		
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {
		
		this.totalAmount = orderFormLogic.getTotalAmount(this.orderFormDto);
		this.total = this.orderFormDto.getTotal();
				
		if (this.orderFormDto.getOrderFormDetailsList() == null) {
			this.orderFormDto.setOrderFormDetailsList( new ArrayList<OrderFormDetailsDto>() );
		}
		
		this.setOrderFormDetailsItems(false);
		
		this.orderFormString = 
			hmmh00105Logic.setOrderFormString(this.orderFormDto.getOrderFormDetailsList());
		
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
	 * 注文一覧設定処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void setOrderFormDetailsItems(final boolean initPageFlg){

		List<OrderFormDetailsDto> ofdList = new ArrayList<OrderFormDetailsDto>();
		
		if (this.orderFormDto.getOrderFormDetailsList() == null) {
			this.orderFormDto.setOrderFormDetailsList( new ArrayList<OrderFormDetailsDto>() );
		}
		
		for (OrderFormDetailsDto ofdDto : this.orderFormDto.getOrderFormDetailsList()) {
			
			//注文済の場合は追加しない。
			if (Boolean.TRUE.equals(ofdDto.getPreOrderFlag())) {
				continue;
			}
			
			ofdList.add(ofdDto);
		}
		
		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		// 全件数取得
		this.allDataCnt = ofdList.size();
		
		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
		
		this.orderFormDetailsItems = new ArrayList<OrderFormDetailsDto>();
		if (this.allDataCnt == 0) {
			return;
		}
		
		for (int i = (this.dispCntFrom-1); i < this.dispCntTo; i++ ) {
			
			this.orderFormDetailsItems.add(ofdList.get(i));
		}
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00105 == null ? 0 : this.page00105;
		this.clkPrevFlg = this.clkPrevFlg00105 == null ? false : this.clkPrevFlg00105;
		this.clkNextFlg = this.clkNextFlg00105 == null ? false : this.clkNextFlg00105;
		
		this.page00105 = null;
		this.clkPrevFlg00105 = null;
		this.clkNextFlg00105 = null;
	}
	
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {

		this.orderFormDto.setOrderFormDetailsList(
				hmmh00105Logic.setOrderFormDetailsList(
						this.orderFormDto.getOrderFormDetailsList(), 
						this.orderFormString));
		
		return Hmmh00105Page.class;
	}
	
	/**
	 * テーブル番号入力画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="orderFormDto")
	public Class doOrderFinal() {
				
		this.orderFormDto.setOrderFormDetailsList(
				hmmh00105Logic.setOrderFormDetailsList(
						this.orderFormDto.getOrderFormDetailsList(), 
						this.orderFormString));
		
		hmmh00105Logic.registerOrderForm(this.orderFormDto);
		
		//テーブル番号入力画面に遷移
		return Hmmh00100Page.class;
	}
		
	/**
	 * 注文情報入力画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="orderFormDto")
	public Class doHmmh00103() {
				
		this.orderFormDto.setOrderFormDetailsList(
				hmmh00105Logic.setOrderFormDetailsList(
						this.orderFormDto.getOrderFormDetailsList(), 
						this.orderFormString));
				
		//注文情報入力画面に遷移
		return Hmmh00103Page.class;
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
		this.pageNum00105 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00105;
	}
    
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit00105;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00105 = pageLimit;
	}
    
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getIniPageLimit(){
		
		return 5;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ								*
/*----------------------------------------------*/	
	/**
	 * 注文明細クリック
	 * @return
	 */
	public String getOrderDetailOnclick() {
		return "orderDetailClick('" + this.goodsId + "','" + this.goodsName + "','" 
			+ orderFormDetailsIndex + "');";
	}
	
	/**
	 * 注文明細行name
	 * @return
	 */
	public String getOrderFormDetailsRowName() {
		return "OrderFormDetailsRow_"  + this.goodsId ;
	}	
}
