/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * よく使う商品 商品登録 商品一覧フレーム
 * @author abe
 *
 */
public class Hmma02463Page extends Hmma024Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02463Logic hmma02463Logic;

	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 検索結果有無
	 */
	@PageScope
	public boolean searchResult;

	/**
	 * 商品グループ
	 */
	@PageScope
	public String goodsGroup;

	/**
	 * 商品 Dto 一覧
	 */
	@PageScope
	public List<GoodsDto> goodsItems;

	/**
	 * 商品 Index
	 * 	 */
	@PageScope
	public Integer goodsIndex;

	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 商品ID
	 */
	@PageScope
	public String gdsGoodsId;

	/**
	 * 売上区分
	 */
	@PageScope
	public String gdsSalesKbn02463;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化
	 * @return Class
	 */
	public Class<?> initialize() {
		return null;
	}

	/**
	 * 描画前
	 * @return Class
	 */
	public Class<?> prerender() {

		this.searchResult = false;

		if(null == this.goodsGroup) {
			// 表示順が最初の商品グループ 取得
    		//売上区分を条件に追加
    		if (GrStr.isBlank(gdsSalesKbn02463)) {
    			this.goodsGroup = this.hmma02463Logic.getGoodsGroupFirst(this.hansokuUserDto.getCompanyCd(), this.officeCd);
    		} else {
    			this.goodsGroup = this.hmma02463Logic.getGoodsGroupFirstBySalesKbn(this.hansokuUserDto.getCompanyCd(), this.officeCd, gdsSalesKbn02463);
    		}
		}

		if (GrStr.isBlank(this.goodsGroup)) {
			return null;
		}

		//売上区分を検索条件に追加
		if (GrStr.isBlank(gdsSalesKbn02463)) {

			this.goodsItems = this.hmma02463Logic.getGoodsList(this.hansokuUserDto.getCompanyCd(), this.officeCd, this.goodsGroup);
		} else {

			this.goodsItems = this.hmma02463Logic.getGoodsListBySalesKbn(this.hansokuUserDto.getCompanyCd(), this.officeCd, this.goodsGroup, gdsSalesKbn02463);
		}

		if(0 < this.goodsItems.size())
			this.searchResult = true;

		return null;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 商品グループのオンクリック
	 * @return JavaScript文字列
	 */
	public String getdoGoodsSelectLinkOnclick() {
		return "selectGoods(this, '" + this.goodsItems.get(this.goodsIndex).getGdsGoodsName() + "','"
										+ this.goodsItems.get(this.goodsIndex).getGdsGoodsId() + "','" + this.goodsItems.get(this.goodsIndex).getGdsSalesKbn() + "');";
	}

	/**
	 * 売上区分 ICON 指定 スタイル名 取得
	 * @return スタイル名
	 */
	public String geticoSalesKbnStyleClass() {
		String salesKbn = this.goodsItems.get(this.goodsIndex).getGdsSalesKbn();

		if(HmConst.GOODS_SALES_KBN_TECH.equals(salesKbn))
			return "icoTeq";
		else
			return "icoGoods";
	}

}
