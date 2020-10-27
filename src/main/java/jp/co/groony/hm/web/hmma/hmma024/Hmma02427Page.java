/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * Live Membersへの表示設定画面
 * @author k.watabe
 *
 */
public class Hmma02427Page extends Hmma024Page {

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
		public Boolean gddLivemembersExcludeShop;	// サービス表示区分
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

		//所属店舗グループが変更された場合に店舗一覧を取り直す
		if ((this.tenpoGroup != null && this.tenpoGroupHid != null && !tenpoGroupHid.equals(tenpoGroup)) || goodsDetailsItems == null) {
			this.goodsDetailsItems =
				goodsDetailsDao.selectByTenpoGroupNo(Integer.valueOf(this.tenpoGroup));
		}

		// 商品明細Dtoリストに明細情報を設定
		this.goodsDetailsDtoItems = new ArrayList<GoodsDetailsListDto>();
		for (GoodsDetailsDto gdDto : this.goodsDetailsItems) {
			GoodsDetailsListDto goodsDetailsData = new GoodsDetailsListDto();
			goodsDetailsData.companyCd = gdDto.getCompanyCd();		// 会社コード
			goodsDetailsData.officeCd = gdDto.getOfficeCd();		// オフィスコード
			goodsDetailsData.ofNameDisp = gdDto.getOfNameDisp();	// 表示用店舗名
			goodsDetailsData.gddGoodsId = gdDto.getGddGoodsId();	// 商品ID
			// Live Membersの表示・非表示設定
			if (gdDto.isGddLivemembersExcludeShop() == null) {
				// 未設定の場合は表示設定
				goodsDetailsData.gddLivemembersExcludeShop = true;
			} else {
				// 設定されている場合は設定値をそのまま設定
				goodsDetailsData.gddLivemembersExcludeShop = gdDto.isGddLivemembersExcludeShop();
			}
			this.goodsDetailsDtoItems.add(goodsDetailsData);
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
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg")
	public Class<?> doSetValue() {

		for (GoodsDetailsListDto wtData : this.goodsDetailsDtoItems) {
			for (GoodsDetailsDto gdDto : this.goodsDetailsItems) {
				if(wtData.companyCd == gdDto.getCompanyCd() && wtData.officeCd == gdDto.getOfficeCd() && wtData.gddGoodsId == gdDto.getGddGoodsId()) {
					gdDto.setGddLivemembersExcludeShop(wtData.gddLivemembersExcludeShop);
					break;
				}
			}
		}

		//遷移元画面に遷移
		Class<?> page = null;
		if (this.editKbn == 0) {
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
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg")
	public Class<?> doBack() {
		// 遷移元画面に遷移
		if (this.editKbn == null) {
			return null;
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
		String ret = (goodsDetailsDtoIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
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