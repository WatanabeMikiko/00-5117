/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDto;

/**
 * トータル時間算出ページクラス
 *
 */
public class Hmma024D2Page extends Hmma024Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 商品明細 Dao
	 */
	public transient GoodsDetailsDao goodsDetailsDao;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 店舗名(表示用)
	 */
	@PageScope
	public String ofNameDisp;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String groupName;

	/**
	 * 商品明細リストIndex
	 */
	@PageScope
	public int goodsDetailsTempIndex;

	/**
	 * 商品明細リスト
	 */
	@PageScope
	public List<GoodsDetailsDto> goodsDetailsTempItems;

	/**
	 * トータル時間算出店舗選択一覧
	 */
	@SubapplicationScope
	public List<GoodsDetailsDto> selectedGoodsDetailsListItems;

	/**
	 * 商品ID
	 */
	@SubapplicationScope
	public String goodsId4Param;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化処理
	 * @return Class
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.blnInitFlg = true;

		//所属店舗グループが変更された場合に店舗一覧を取り直す
		if ((this.tenpoGroup != null && this.tenpoGroupHid != null && !tenpoGroupHid.equals(tenpoGroup)) || goodsDetailsItems == null) {
			this.goodsDetailsItems = this.goodsDetailsDao.selectByTenpoGroupNo(Integer.valueOf(this.tenpoGroup));
		}
		//バックアップ
		this.goodsDetailsTempItems = new ArrayList<GoodsDetailsDto>();
		for (GoodsDetailsDto gdDto : this.goodsDetailsItems) {
			this.goodsDetailsTempItems.add(gdDto.clone());
		}
		return null;
	}

	/**
	 * 描画前処理
	 * @return Class
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 設定ボタン処理
	 * @return Class
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg, goodsDetailsTempItems, selectedGoodsDetailsListItems, goodsId4Param")
	public Class<?> doSetValue() {
		this.goodsDetailsItems = this.goodsDetailsTempItems;
		this.selectedGoodsDetailsListItems = this.goodsDetailsTempItems;
		//遷移元画面に遷移
		Class<?> page = null;
		if (this.editKbn == null) {
			this.goodsId = this.goodsDto4Upd.getGdsGoodsId();
			return Hmma02402Page.class;
		} else if (this.editKbn == 0) {
			page = Hmma02401Page.class;
		} else if (this.editKbn == 1) {
			page = Hmma02403Page.class;
		}
		return page;
	}

	/**
	 * 遷移元画面に遷移
	 * @return Class
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809  + ",blnInitFlg,goodsId, goodsId4Param")
	public Class<?> doBack() {
		// 遷移元画面に遷移
		if (this.editKbn == null) {
			this.goodsId = this.goodsDto4Upd.getGdsGoodsId();
			return Hmma02402Page.class;
		} else if (this.editKbn == 0) {
			return Hmma02401Page.class;
		} else if (this.editKbn == 1) {
			return Hmma02403Page.class;
		}
		return null;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getgoodsDetailsRowsClass() {
		String ret = (goodsDetailsTempIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
		return ret;
	}

	/*----------------------------------------------*/
	/* レイアウト									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return レイアウトHTML名
	 */
	public String getLayout(){
		return HmConst.HMMA_LAYOUT_HTML;
	}
}