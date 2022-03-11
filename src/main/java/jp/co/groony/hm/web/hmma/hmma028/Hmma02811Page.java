/**
 * 予約管理
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.util.GrDate;

/**
 * 予約管理ダイアログ ご予約 サービス 商品選択フレーム
 * @author abe
 *
 */
public class Hmma02811Page extends Hmma028Page {
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02811Logic hmma02811Logic;
	
	/**
	 * 会計済みフラグ
	 */
	@SubapplicationScope
	public boolean completedFlag;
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
	 */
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

		this.defaultMinute = this.getResevationDefaultMinute();

		return null;
	}

	/**
	 * 描画前
	 * @return Class
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.searchResult = false;

		if(null != this.goodsGroup) {
			// 商品グループ検索
			this.goodsItems = this.hmma02811Logic.getGoodsList(this.hansokuUserDto.getCompanyCd(), this.officeCd, this.goodsGroup);
			if(0 < this.goodsItems.size())
				this.searchResult = true;
		} else {
			// よく使う商品検索
			this.goodsItems = this.hmma02811Logic.getFrequentlyList(this.hansokuUserDto.getCompanyCd(), this.officeCd);
			if(0 >= this.goodsItems.size()) {
//				//よく使う商品テーブルにデータが存在しない場合
//				this.goodsItems = this.hmma02811Logic.getGoodsFrequentlyList(this.hansokuUserDto.getCompanyCd(), this.officeCd);
				this.goodsGroup = this.hmma02811Logic.getGoodsGroup(this.hansokuUserDto.getCompanyCd(), officeCd);
				if (this.goodsGroup != null) {
					this.goodsItems = this.hmma02811Logic.getGoodsList(this.hansokuUserDto.getCompanyCd(), this.officeCd, this.goodsGroup);
					if(0 < this.goodsItems.size()) this.searchResult = true;
				}
			} else {
				this.searchResult = true;
			}
		}

		if (this.goodsItems != null) {
			this.hmma02811Logic.addAdjustmentTime(this.goodsItems, this.hansokuUserDto.getCompanyCd(), this.haUserId);
		}

		return null;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 商品のオンクリック
	 * @return JavaScript文字列
	 */
	public String getdoGoodsSelectLinkOnclick() {
		if(Hmma028Page.RESERVATION_DIALOG_KBN_EDIT.equals(this.reservationDialogKbn) && completedFlag){
			return "";
		}
		else {
		return "selectGoods(this, '" + this.goodsItems.get(this.goodsIndex).getGdsGoodsName().replace("\\", "\\\\") + "'"
				+ ",'" + this.goodsItems.get(this.goodsIndex).getGdsGoodsId() + "'"
				+ ",'" + this.goodsItems.get(this.goodsIndex).getGdsGoodsGroup() + "'"
				+ ",'" + GrDate.timeToStr(this.goodsItems.get(this.goodsIndex).getWorkingHours(), "HH:mm") + "'"
				+ ",'" + this.goodsItems.get(this.goodsIndex).getAdjustmentTime() + "');";
	}
}}
