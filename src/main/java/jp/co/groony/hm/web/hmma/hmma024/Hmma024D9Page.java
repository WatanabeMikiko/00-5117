/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma02410Page.java,v 1.2 2010/08/02 10:02:33 anzawa Exp $
 * VERSION   : $Revision: 1.2 $
 * DATE      : $Date: 2010/08/02 10:02:33 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.GoodsWorkLinkDto;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 業務商品紐付詳細
 * @author a.satou
 */
public class Hmma024D9Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面表示項目									*/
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
	 * 商品ID
	 */
	@SubapplicationScope
	public String goodsId4Param;

	/**
	 * 業務商品名
	 */
	@SubapplicationScope
	public String goodsWorkNameDisp;

	/**
	 * 業務商品一覧インデックス
	 */
	@PageScope
	public Integer goodsWorkLinkIndex;

	/**
	 * 業務商品リスト
	 */
	@PageScope
	public List<GoodsWorkDto> goodsWorkDtoItems;
	@PageScope
	public int goodsWorkDtoIndex;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma024D9Logic hmma024D9Logic;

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

		//アプローチ商品の取得
		goodsWorkLinkItems = hmma024D9Logic.getGoodsWorkLinkDtoList(goodsDto4Upd.getTenpoGroupNo(), goodsDto4Upd.getGdsGoodsId());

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
	public String getGoodsDetailsrowClass() {

		String ret = "";

		if (goodsWorkLinkItems.get(goodsWorkLinkIndex).isOfUsePosTerm()) {
    		ret = (dspIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
    		dspIndex++;
		}
		return ret;
	}

	/**
	 * 業務商品名
	 * @return
	 */
	public String getgoodsWorkNameDsp() {
		return goodsWorkLinkItems.get(goodsWorkLinkIndex).getGoodsWorkDtoItems().get(goodsWorkDtoIndex).getGwGoodsWorkName();
	}

	/**
	 * 業務商品商品一覧の最後か否か
	 * @return
	 */
	public boolean isLastgoodsWorkLinkDtoItems() {

		if (goodsWorkLinkItems.get(goodsWorkLinkIndex).getGoodsWorkDtoItems() == null) {
			return true;
		}
		if (goodsWorkLinkItems.get(goodsWorkLinkIndex).getGoodsWorkDtoItems().size()-1 == goodsWorkDtoIndex) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 業務商品の有無
	 *
	 * @return
	 */
	public boolean isExistsOfficeGoodsWorkLinkItems() {

		if (goodsWorkLinkItems.get(goodsWorkLinkIndex).getGoodsWorkDtoItems() != null &&
				goodsWorkLinkItems.get(goodsWorkLinkIndex).getGoodsWorkDtoItems().size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品名の有無
	 * @return
	 */
	public boolean isExistsGoodsName() {
		if (goodsName != null) {
			return true;
		} else {
			return false;
		}
	}
}
