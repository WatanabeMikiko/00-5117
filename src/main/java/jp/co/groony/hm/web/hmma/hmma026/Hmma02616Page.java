package jp.co.groony.hm.web.hmma.hmma026;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.logic.GoodsLogic;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 商品価格詳細
 * @author shirokawa
 */
public class Hmma02616Page extends Hmma026Page {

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
	 * 商品ID
	 */
	@SubapplicationScope
	public String goodsId;

	/**
	 * 商品名
	 */
	@SubapplicationScope
	public String goodsName;

	/**
	 * 商品明細リスト
	 */
	@SubapplicationScope
	public List<GoodsDetailsDto> goodsDetailsItems;

	/**
	 * 商品金額
	 */
	@SubapplicationScope
	public Integer gddGoodsPrice;

	/**
	 * 商品金額
	 */
	@SubapplicationScope
	public Integer gddGoodsCost;

	/**
	 * 金額手動入力フラグ
	 */
	@SubapplicationScope
	public boolean gddPriceInputFlg;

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
	 * 商品原価表示可否
	 */
	@PageScope
	public boolean dispGdsCostOnly;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 商品共通ロジック
	 */
	public transient GoodsLogic goodsLogic;

	/**
	 * 画面ID
	 */
//	private static final String PAGE_ID = "hmma_hmma026_hmma02616";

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
		GoodsDto gdsDto =
			this.goodsLogic.selGoodsById(this.getHansokuUserDto().getCompanyCd(), this.goodsId);

		this.goodsName = gdsDto.getGdsGoodsName();

		//商品詳細情報の取得
		this.goodsDetailsItems =
			this.goodsLogic.selGoodsDetailsByTenpoGroupNo2(
					gdsDto.getCompanyCd(), gdsDto.getGdsGoodsId(), Integer.valueOf(this.schTenpoGroup));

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

		String ret = "";

		//奇数行
		if((goodsDetailsIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}
}
