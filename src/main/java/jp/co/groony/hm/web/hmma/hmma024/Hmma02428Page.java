/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDetailsDao;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * Live Membersへの表示設定参照画面
 * @author k.watabe
 *
 */
public class Hmma02428Page extends Hmma024Page {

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
	 * 画面表示用 商品明細Dto
	 */
	public class GoodsDetailsListDto {
		public Integer companyCd;					// 会社コード
		public Integer officeCd;					// オフィスコード
		public String ofNameDisp;					// 表示用店舗名
		public String gddGoodsId;					// 商品ID
		public Boolean gddLivemembersExcludeShop;	// LiveMembers非表示店舗フラグ
	}

	/**
	 * 商品明細Dtoリスト
	 */
	@PageScope
	public List<GoodsDetailsListDto> goodsDetailsDtoItems;

	/**
	 * 商品明細リストIndex
	 */
	@PageScope
	public int goodsDetailsDtoIndex;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String groupName;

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

		//商品情報の取得
		this.goodsDto4Upd =
			this.goodsLogic.selGoodsById(this.getHansokuUserDto().getCompanyCd(), this.goodsId);

		this.goodsName = this.goodsDto4Upd.getGdsGoodsName();

		//商品詳細情報の取得
		this.goodsDetailsItems =
			this.goodsLogic.selGoodsDetailsWorkingHoursByTenpoGroup(
					goodsDto4Upd.getCompanyCd(), goodsDto4Upd.getGdsGoodsId(), goodsDto4Upd.getGdsGoodsGroup(), goodsDto4Upd.getTenpoGroupNo());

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

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getgoodsDetailsRowsClass() {
		String ret = (goodsDetailsDtoIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
		return ret;
	}
}