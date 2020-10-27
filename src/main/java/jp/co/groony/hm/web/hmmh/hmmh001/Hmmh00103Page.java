/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmh/hmmh001/Hmmh00103Page.java,v 1.1 2010/06/17 08:21:30 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:21:30 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmh.hmmh001;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.OrderFormDetailsDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 注文情報入力
 * @author kakuta
 *
 */
public class Hmmh00103Page extends Hmmh001Page {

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
	 * 商品グループリスト
	 */
	@PageScope
	public List<GoodsGroupRow> goodsGroupRowItems;	
	
	/**
	 * 商品リスト
	 */
	@PageScope
	public List<GoodsRow> goodsRowItems;	
	
	/**
	 * 商品グループ名（表示用）
	 */
	@PageScope
	public String goodsGroupNameDisp;
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	

	/**
	 * 商品グループコード（リストから選択したもの）
	 */
	@SubapplicationScope
	public String targetGoodsGroup;
	
	/**
	 * 商品グループ名（リストから選択したもの）
	 */
	@SubapplicationScope
	public String targetGoodsGroupName;
	
	/**
	 * 商品コード（リストから選択したもの）
	 */
	@PageScope
	public String targetGoodsId;
		
	/**
	 * 注文商品文字列
	 */
	@SubapplicationScope
	public String orderFormString;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
	/**
	 * 商品グループ行インデックス
	 */
	public Integer goodsGroupRowIndex;	
	
	/**
	 * 商品グループ行
	 */
	public GoodsGroupRow goodsGroupRow;	
	
	/**
	 * 商品グループ列インデックス
	 */
	public Integer goodsGroupColIndex;
	
	/**
	 * 商品グループ列
	 */
	public List<GoodsGroupDto> goodsGroupColItems;
	
	/**
	 * 商品グループ
	 */
	public GoodsGroupDto goodsGroupCol;
	
	/**
	 * 商品グループコード
	 */
	public String goodsGroup;
	
	/**
	 * 商品グループ名
	 */
	public String goodsGroupName;
	
	/**
	 * 商品行インデックス
	 */
	public Integer goodsRowIndex;	
	
	/**
	 * 商品行
	 */
	public GoodsRow goodsRow;	
	
	/**
	 * 商品列インデックス
	 */
	public Integer goodsColIndex;
	
	/**
	 * 商品列
	 */
	public List<GoodsDetailsDto> goodsColItems;
	
	/**
	 * 商品
	 */
	public GoodsDto goodsCol;
	
	/**
	 * 商品コード
	 */
	public String gdsGoodsId;
	
	/**
	 * 商品名
	 */
	public String gdsGoodsName;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public Hmmh00103Logic hmmh00103Logic;
	
	/**
	 * 商品グループDTOリスト
	 */
	public List<GoodsGroupDto> goodsGroupList;
	
	/**
	 * 商品DTOリスト
	 */
	public List<GoodsDetailsDto> goodsList;
	
/*----------------------------------------------*/
/* ページ遷移操作情報								*/
/*----------------------------------------------*/
	
	/**
	 * 商品グループの１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit00103;
	
	/**
	 * 商品グループのページ番号
	 */
	@SubapplicationScope
	public int pageNum00103;
	
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00103;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00103;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00103;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00103;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00103;	
	
	/**
	 * 前へ表示用フラグ
	 */
	@SubapplicationScope
	public boolean dspPrevFlg00103;
	
	/**
	 * 次へ表示用フラグ
	 */
	@SubapplicationScope
	public boolean dspNextFlg00103;
	
	/**
	 * 商品の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit00103B;
	
	/**
	 * 商品グループのページ番号
	 */
	@SubapplicationScope
	public int pageNum00103B;
	
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00103B;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00103B;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00103B;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00103B;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00103B;	
	
	/**
	 * 前へ表示用フラグ
	 */
	@SubapplicationScope
	public boolean dspPrevFlg00103B;
	
	/**
	 * 次へ表示用フラグ
	 */
	@SubapplicationScope
	public boolean dspNextFlg00103B;
	
	/**
	 * 1:商品グループ一覧、2:商品一覧
	 */
	@SubapplicationScope
	public Integer listNo;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {
		
		this.goodsGroupSerch(false);
		
		//商品グループリストに商品グループを設定
		this.goodsGroupRowItems = hmmh00103Logic.setGoodsGroupRowItems(this.goodsGroupList);
		
		if (this.goodsGroupList.size() > 0) {
			
			if (this.targetGoodsGroup == null) {
				GoodsGroupDto ggDto = this.goodsGroupList.get(0);
				this.targetGoodsGroup = ggDto.getGoodsGroup();
				this.targetGoodsGroupName = ggDto.getGoodsGroupName();
			}
				
			this.goodsGroupNameDisp = this.targetGoodsGroupName;
			
			this.goodsSerch(false, this.targetGoodsGroup);
			
			this.goodsRowItems = hmmh00103Logic.setGoodsRowItems(this.goodsList);
			
		}
		
		if (this.orderFormDto.getOrderFormDetailsList() == null) {
			this.orderFormDto.setOrderFormDetailsList( new ArrayList<OrderFormDetailsDto>() );
		}
		
		this.orderFormString = 
			hmmh00103Logic.setOrderFormString(this.orderFormDto.getOrderFormDetailsList());
		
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
	 * 商品グループ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void goodsGroupSerch(final boolean initPageFlg){

		this.listNo = 1;
		
		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		// 全件数取得
		this.allDataCnt = 
			this.hmmh00103Logic.selectGoodsGroupCount(this);
		
		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
		
		this.dspPrevFlg00103 = this.dspPrevFlg;
		this.dspNextFlg00103 = this.dspNextFlg; 

		// 商品グループ一覧の取得（ページ単位）
		this.goodsGroupList = 
			hmmh00103Logic.selectGoodsGroup(this);
		
	}
	
	/**
	 * 商品一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void goodsSerch(final boolean initPageFlg, final String goodsGroup){

		this.listNo = 2;
		
		// ページ遷移操作情報セット
		this.settingPageNumInfoB();
		
		// 全件数取得
		this.allDataCnt = 
			this.hmmh00103Logic.selectGoodsCount(this, goodsGroup);
		
		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		this.dspPrevFlg00103B = this.dspPrevFlg;
		this.dspNextFlg00103B = this.dspNextFlg; 
		
		// 商品一覧の取得（ページ単位）
		this.goodsList = 
			hmmh00103Logic.selectGoods(this, goodsGroup);
		
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00103 == null ? 0 : this.page00103;
		this.clkPrevFlg = this.clkPrevFlg00103 == null ? false : this.clkPrevFlg00103;
		this.clkNextFlg = this.clkNextFlg00103 == null ? false : this.clkNextFlg00103;
		
		this.setPageLimit("6");
		
		this.page00103 = null;
		this.clkPrevFlg00103 = null;
		this.clkNextFlg00103 = null;
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfoB() {

		this.page = this.page00103B == null ? 0 : this.page00103B;
		this.clkPrevFlg = this.clkPrevFlg00103B == null ? false : this.clkPrevFlg00103B;
		this.clkNextFlg = this.clkNextFlg00103B == null ? false : this.clkNextFlg00103B;
		
		this.setPageLimit("12");
		
		this.page00103B = null;
		this.clkPrevFlg00103B = null;
		this.clkNextFlg00103B = null;
	}
	
	/**
	 * 商品グループクリック
	 * @return
	 */
	public Class doGoodsGroupClick() {
		
		this.goodsGroupNameDisp =  this.targetGoodsGroupName;
				
		this.goodsSerch(true, this.targetGoodsGroup);
		
		this.goodsRowItems = hmmh00103Logic.setGoodsRowItems(this.goodsList);
		
		return null;
	}
	
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		
		this.orderFormDto.setOrderFormDetailsList(
				hmmh00103Logic.setOrderFormDetailsList(
						this.orderFormDto.getOrderFormDetailsList(), 
						this.orderFormString));
		
		
		
		return Hmmh00103Page.class;
	}
				
	/**
	 * 注文情報確認画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="orderFormDto")
	public Class doHmmh00105() {
		
		this.orderFormDto.setOrderFormDetailsList(
				hmmh00103Logic.setOrderFormDetailsList(
						this.orderFormDto.getOrderFormDetailsList(), 
						this.orderFormString));
		
		//注文データの合計金額などを計算して必要な情報を設定する。
		this.orderFormLogic.calcOrderForm(this.orderFormDto);
		
		//注文情報確認画面に遷移
		return Hmmh00105Page.class;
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
    	
    	switch (this.listNo) {
    	case 1:
    		this.pageNum00103 = pageNum;
    		break;
    	case 2:
    		this.pageNum00103B = pageNum;
    		break;
    	}
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
    	
    	switch (this.listNo) {
    	case 1:
    		return this.pageNum00103;
    	case 2:
    		return this.pageNum00103B;
    	}
    	return 0;
	}
    
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
    	switch (this.listNo) {
    	case 1:
    		return this.pageLimit00103;
    	case 2:
    		return this.pageLimit00103B;
    	}
    	return "0";
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
    	switch (this.listNo) {
    	case 1:
    		this.pageLimit00103 = pageLimit;
    		break;
    	case 2:
    		this.pageLimit00103B = pageLimit;
    		break;
    	}
	}
    	
/*----------------------------------------------*/
/* ダイナミックプロパティ								*
/*----------------------------------------------*/	
	/**
	 * 商品グループクリック
	 * @return
	 */
	public String getGoodsGroupItemOnclick() {
		return "goodsGroupClick(" + this.goodsGroupRowIndex + "," + this.goodsGroupColIndex + ");";
	}
	
	/**
	 * 商品クリック
	 * @return
	 */
	public String getGoodsItemOnclick() {
		return "goodsClick(" + this.goodsRowIndex + "," + this.goodsColIndex + ");";
	}
}
