/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma02410Page.java,v 1.2 2010/08/02 10:02:33 anzawa Exp $
 * VERSION   : $Revision: 1.2 $
 * DATE      : $Date: 2010/08/02 10:02:33 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuGroupGoodsAmountDto;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 顧客グループごと商品価格詳細
 * @author ikemoto
 */
public class Hmma02424Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 商品ID
	 */
	@PageScope
	public String goodsId;

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客グループごと商品金額
	 */
	@PageScope
	public List<KokyakuGroupGoodsAmountDto> refKokyakuGroupGoodsAmountItems;
	@PageScope
	public int refKokyakuGroupGoodsAmountIndex;

	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;

	/**
	 * 顧客グループごと商品金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer kgaGoodsPrice;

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
	public transient Hmma02424Logic hmma02424Logic;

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

		this.goodsName = goodsDto4Upd.getGdsGoodsName();

		//顧客グループごと金額取得
		refKokyakuGroupGoodsAmountItems = hmma02424Logic.selectByKgaGoodsId(this.hansokuUserDto.getCompanyCd(), goodsId);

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
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getGoodsDetailsrowStyleClass() {

		//奇数行
		return (refKokyakuGroupGoodsAmountIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;

	}

	/**
	 * 顧客グループごと送料の有無
	 * @return
	 */
	public boolean isFreePostage() {

		if (refKokyakuGroupGoodsAmountItems != null && refKokyakuGroupGoodsAmountItems.size() > 0) {
			if (refKokyakuGroupGoodsAmountItems.get(refKokyakuGroupGoodsAmountIndex).isKgaPostageFreeFlg()) {
				return true;
			} else {
				return false;
			}
		} else {
			return false;
		}
	}
}
