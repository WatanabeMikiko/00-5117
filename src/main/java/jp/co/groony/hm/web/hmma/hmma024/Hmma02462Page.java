/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * よく使う商品 商品登録 商品グループ一覧フレーム
 * @author abe
 *
 */
public class Hmma02462Page extends Hmma024Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02462Logic hmma02462Logic;

	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 商品グループリスト
	 */
	@PageScope
	public List<GoodsGroupDto> goodsGroupItems;

	/**
	 * 商品グループ Index
	 */
	@PageScope
	public Integer goodsGroupIndex;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;

	/**
	 * 売上区分
	 */
	@PageScope
	public String gdsSalesKbn02462;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化
	 * @return Class
	 */
	public Class<?> initialize() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		return null;
	}

	/**
	 * 描画前
	 * @return Class
	 */
	public Class<?> prerender() {

		// 商品グループ Dto リスト 取得
		//売上区分を条件に追加
		if (GrStr.isBlank(gdsSalesKbn02462)) {

			this.goodsGroupItems = this.hmma02462Logic.getGoodsGroupList(this.hansokuUserDto.getCompanyCd(), this.officeCd);
		} else {

			this.goodsGroupItems = this.hmma02462Logic.getGoodsGroupListBySalesKbn(this.hansokuUserDto.getCompanyCd(), this.officeCd, gdsSalesKbn02462);
		}

		return null;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 商品グループのオンクリック
	 * @return JavaScript文字列
	 */
	public String getdoGoodsGroupSelectLinkOnclick() {
		return "selectGroup(this, '" + this.goodsGroupItems.get(this.goodsGroupIndex).getGoodsGroup() + "');";
	}
}
