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
import jp.co.groony.hm.dto.GoodsDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * アプローチ商品詳細
 * @author ikemoto
 */
public class Hmma02473Page extends Hmma024Page {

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
	 * アプローチ商品リストIndex
	 */
	@PageScope
	public int approachGoodsIndex;

	/**
	 * アプローチ商品リスト
	 */
	@PageScope
	public List<GoodsDto> officeApproachGoodsItems;
	@PageScope
	public int officeApproachGoodsIndex;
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
	public transient Hmma02473Logic hmma02473Logic;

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

		this.blnInitFlg = true;

		//商品情報の取得
		this.goodsDto4Upd =
			this.goodsLogic.selGoodsById(this.getHansokuUserDto().getCompanyCd(), this.goodsId);

		this.goodsName = goodsDto4Upd.getGdsGoodsName();

		//アプローチ商品の取得
		approachGoodsItems = hmma02473Logic.getApproachGoodsDtoList(goodsDto4Upd.getTenpoGroupNo(), goodsDto4Upd.getGdsGoodsId());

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
	 * POS端末有り
	 */
	public boolean isPosTenpo() {

		return approachGoodsItems.get(approachGoodsIndex).isOfUsePosTerm();
	}

	/**
	 * POS端末が無ければ非表示
	 * @return　cssのクラス名
	 */
	public String getGoodsDetailsrowStyle() {

		if (approachGoodsItems.get(approachGoodsIndex).isOfUsePosTerm()) {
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

		if (approachGoodsItems.get(approachGoodsIndex).isOfUsePosTerm()) {
    		ret = (dspIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
    		dspIndex++;
		}
		return ret;
	}

	/**
	 * アプローチ商品名
	 * @return
	 */
	public String getapproachGoodsNameDsp() {
		return approachGoodsItems.get(approachGoodsIndex).getOfficeApproachGoodsItems().get(officeApproachGoodsIndex).getGdsGoodsName();
	}

	/**
	 * アプローチ商品一覧の最後か否か
	 * @return
	 */
	public boolean isLastOfficeApproachGoodsItems() {

		if (approachGoodsItems.get(approachGoodsIndex).getOfficeApproachGoodsItems() == null) {
			return true;
		}
		if (approachGoodsItems.get(approachGoodsIndex).getOfficeApproachGoodsItems().size()-1 == officeApproachGoodsIndex) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * アプローチ商品の有無
	 *
	 * @return
	 */
	public boolean isExistsOfficeApproachGoodsItems() {

		if (approachGoodsItems.get(approachGoodsIndex).getOfficeApproachGoodsItems() != null &&
				approachGoodsItems.get(approachGoodsIndex).getOfficeApproachGoodsItems().size() > 0) {
			return true;
		} else {
			return false;
		}
	}

}
