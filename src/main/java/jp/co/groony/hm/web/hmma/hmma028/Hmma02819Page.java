/**
 * 予約管理
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.util.List;

import jp.co.groony.hm.dto.GoodsGroupDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 予約管理ダイアログ ご予約 サービス 商品グループ選択フレーム
 * @author abe
 *
 */
public class Hmma02819Page extends Hmma028Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02810Logic hmma02810Logic;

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

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化
	 * @return Class
	 */
	public Class<?> initialize()  throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		return null;
	}

	/**
	 * 描画前
	 * @return Class
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 商品グループ Dto リスト 取得
		this.goodsGroupItems = this.hmma02810Logic.getGoodsGroupList(this.hansokuUserDto.getCompanyCd(), this.officeCd);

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
