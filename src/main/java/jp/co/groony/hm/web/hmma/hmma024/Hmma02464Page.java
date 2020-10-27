/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dto.GoodsFrequentlyDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * よく使う商品 商品登録 よく使う商品 フレーム
 * @author abe
 *
 */
public class Hmma02464Page extends Hmma024Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02464Logic hmma02464Logic;

	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * よく使う商品リスト
	 */
	@PageScope
	public List<GoodsFrequentlyDto> goodsFrequentlyItems;

	/**
	 * よく使う商品 Index
	 */
	@PageScope
	public Integer goodsFrequentlyIndex;

	/**
	 * よく使う商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 売上区分
	 */
	@PageScope
	public String salesKbn;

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


		if(null != this.officeCd) {
			this.goodsFrequentlyItems = this.hmma02464Logic.selectByOfficeCd(this.hansokuUserDto.getCompanyCd(), this.officeCd);
		}

		return null;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
//	/**
//	 * 商品グループのオンクリック
//	 * @return JavaScript文字列
//	 */
//	public String getdoGoodsDeleteLinkOnclick() {
//		return "deleteGoods('" + this.goodsFrequentlyItems.get(this.goodsFrequentlyIndex).getGoodsId() + "');";
//	}
}
