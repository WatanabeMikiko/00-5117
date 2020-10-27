/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma02410Page.java,v 1.2 2010/08/02 10:02:33 anzawa Exp $
 * VERSION   : $Revision: 1.2 $
 * DATE      : $Date: 2010/08/02 10:02:33 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDetailsDao;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 商品価格詳細
 * @author kakuta
 */
public class Hmma02410Page extends Hmma024Page {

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

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 商品明細リストIndex
	 * POS端末有りのみ表示するので行の色を変える場合にgoodsDetailsIndexを使わず
	 * この変数を使う
	 */
	@PageScope
	public int dspIndex;

	/**
	 * 商品原価閲覧権限
	 */
	@PageScope
	public boolean authBrowseCost;

	/**
	 * 商品原価表示可否
	 */
	@PageScope
	public boolean dispGdsCostOnly;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02410Logic hmma02410Logic;

	/**
	 * 商品明細TBL DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02410";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェク	トの再設定
		this.setSessionObjects();

		//商品情報の取得
		this.goodsDto4Upd =
			this.goodsLogic.selGoodsById(this.getHansokuUserDto().getCompanyCd(), this.goodsId);

		if(this.goodsDto4Upd != null){
			this.goodsName = goodsDto4Upd.getGdsGoodsName();

			//商品詳細情報の取得
			this.goodsDetailsItems =
				this.goodsLogic.selGoodsDetailsByTenpoGroupNo2(
						goodsDto4Upd.getCompanyCd(), goodsDto4Upd.getGdsGoodsId(), goodsDto4Upd.getTenpoGroupNo());
		}else{
			//商品情報の取得
			this.goodsWorkDto4Upd =
				this.goodsLogic.selGoodsWorkById(this.getHansokuUserDto().getCompanyCd(), this.goodsId);

			this.goodsName = goodsWorkDto4Upd.getGwGoodsWorkName();

			//商品詳細情報の取得
			this.goodsDetailsItems =
				this.goodsLogic.selGoodsDetailsByTenpoGroupNo2(
						goodsWorkDto4Upd.getCompanyCd(), goodsWorkDto4Upd.getGwGoodsWorkId(), goodsWorkDto4Upd.getTenpoGroupNo());
		}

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

		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * POS端末有り
	 */
	public boolean isPosTenpo() {

		return goodsDetailsItems.get(goodsDetailsIndex).isOfUsePosTerm();
	}

	/**
	 * POS端末が無ければ非表示
	 * @return　cssのクラス名
	 */
	public String getGoodsDetailsrowStyle() {

		if (goodsDetailsItems.get(goodsDetailsIndex).isOfUsePosTerm()) {
			return "";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getGoodsDetailsrowClass() {

		String ret = "";

		if (goodsDetailsItems.get(goodsDetailsIndex).isOfUsePosTerm()) {
    		ret = (dspIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
    		dspIndex++;
		}
		return ret;
	}

	/**
	 * 業務商品の場合true、それ以外false
	 * @return
	 */
	public boolean isGoodsSalesKbnWork(){
		return HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsDetailsItems.get(this.goodsDetailsIndex).getGdsSalesKbn());
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
	}
}
