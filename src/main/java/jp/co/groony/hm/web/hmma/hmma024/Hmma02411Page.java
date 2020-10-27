/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma02411Page.java,v 1.2 2010/08/02 10:02:33 anzawa Exp $
 * VERSION   : $Revision: 1.2 $
 * DATE      : $Date: 2010/08/02 10:02:33 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * ポイント詳細
 * @author kakuta
 */
public class Hmma02411Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * オフィス名
	 */
	@PageScope
	public String ofName;
	/**
	 * 表示用オフィス名
	 */
	@PageScope
	public String ofNameDisp;
	/**
	 * 商品明細リストIndex
	 */
	@PageScope
	public int goodsDetailsIndex;
		
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 商品一覧項目（ポイント区分名称）
	 */
	@PageScope
	public String gddPointKbnName;
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma02407Logic hmma02407Logic;
	
	/**
	 * 商品明細TBL DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;
	
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02411";
		
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//商品情報の取得
		this.goodsDto4Upd = 
			this.goodsLogic.selGoodsById(this.getHansokuUserDto().getCompanyCd(), this.goodsId);
		
		this.goodsName = goodsDto4Upd.getGdsGoodsName();
		
		//商品詳細情報の取得
		this.goodsDetailsItems = 
			this.goodsLogic.selGoodsDetailsByTenpoGroupNo2(
					goodsDto4Upd.getCompanyCd(), goodsDto4Upd.getGdsGoodsId(), goodsDto4Upd.getTenpoGroupNo());
		
		return null;
	}
	
	/**
	 * @return
	 * @throws IOException 
	 */
	public Class prerender() throws IOException {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();
		
		return null;
	}
	/**
	 * ポイント手動判定
	 */
	public boolean isManualPoint(){
		GoodsDetailsDto gdDto = this.goodsDetailsItems.get(goodsDetailsIndex);
		return HmConst.GOODS_POINTKBN_MANUAL.equals( gdDto.getGddPointKbn() );
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	public String getGoodsDetailsrowStyleClass() {
		
		String ret = "";
		
		//奇数行
		if((goodsDetailsIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;
		
		return ret;
	}	
}
