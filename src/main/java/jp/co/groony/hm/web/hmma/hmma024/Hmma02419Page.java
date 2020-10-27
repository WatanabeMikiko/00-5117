package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDetailsDao;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 仕入先詳細
 * @author shirokawa
 */
public class Hmma02419Page extends Hmma024Page {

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
	/**
	 * 業務商品明細リストIndex
	 */
	@PageScope
	public int goodsWorkDetailsIndex;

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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02419Logic hmma02419Logic;

	/**
	 * 商品明細TBL DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 画面ID
	 */
//	private static final String PAGE_ID = "hmma_hmma024_hmma02419";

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

		if(HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsSalesKbn)){
			//商品情報の取得
			this.goodsWorkDto4Upd =
				this.goodsWorkLogic.selGoodsWorkById(this.getHansokuUserDto().getCompanyCd(), this.goodsWorkId);

			this.goodsWorkName = goodsWorkDto4Upd.getGwGoodsWorkName();

			//商品詳細情報の取得
			this.goodsWorkDetailsItems =
				this.goodsWorkLogic.selGoodsWorkDetailsByTenpoGroup(
						goodsWorkDto4Upd.getCompanyCd(), goodsWorkDto4Upd.getGwGoodsWorkId(), goodsWorkDto4Upd.getTenpoGroupNo());
		}else{
			//商品情報の取得
			this.goodsDto4Upd =
				this.goodsLogic.selGoodsById(this.getHansokuUserDto().getCompanyCd(), this.goodsId);

			this.goodsName = goodsDto4Upd.getGdsGoodsName();

			//商品詳細情報の取得
			this.goodsDetailsItems =
				this.goodsLogic.selGoodsDetailsByTenpoGroupNo2(
						goodsDto4Upd.getCompanyCd(), goodsDto4Upd.getGdsGoodsId(), goodsDto4Upd.getTenpoGroupNo());
		}
		
//		this.gddSupplierName = "";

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

//	/**
//	 * POS端末有り
//	 */
//	public boolean isPosTenpo() {
//
//		return goodsDetailsItems.get(goodsDetailsIndex).isOfUsePosTerm();
//	}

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
	 * POS端末が無ければ非表示（業務商品用）
	 * @return　cssのクラス名
	 */
	public String getGoodsWorkDetailsrowStyle() {

		if (goodsWorkDetailsItems.get(goodsWorkDetailsIndex).isOfUsePosTerm()) {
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
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ（業務商品用）
	 * @return　cssのクラス名
	 */
	public String getGoodsWorkDetailsrowClass() {

		String ret = "";

		if (goodsWorkDetailsItems.get(goodsWorkDetailsIndex).isOfUsePosTerm()) {
    		ret = (dspIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
    		dspIndex++;
		}
		return ret;
	}
	
}
