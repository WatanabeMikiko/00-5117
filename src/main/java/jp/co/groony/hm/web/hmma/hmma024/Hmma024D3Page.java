/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupWorkDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.GoodsWorkLinkDto;
import jp.co.groony.util.GrFile;

/**
 * 業務商品紐付ページクラス
 */
public class Hmma024D3Page extends Hmma024Page {

	/*----------------------------------------------*/
	/* 画面表示 */
	/*----------------------------------------------*/

	/**
	 * 業務商品グループリスト
	 */
	@PageScope
	public List<GoodsGroupWorkDto> goodsGroupWorkItems;
	@PageScope
	public int goodsGroupWorkIndex;

	/**
	 * 業務商品一覧
	 */
	@PageScope
	public List<GoodsWorkDto> goodsWorkDtoItems;
	@PageScope
	public int goodsWorkDtoIndex;

	/*----------------------------------------------*/
	/* 制御 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma024D3";

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 業務商品一覧インデックス
	 */
	@PageScope
	public Integer goodsWorkLinkIndex;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 選択した商品グループ
	 */
	public String selectGoodsGroup;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/**
	 * 業務商品紐付一覧
	 */
	@SubapplicationScope
	public List<GoodsWorkDto> selectedGoodsWorkListItems;
	@PageScope
	public int selectedGoodsWorkListIndex;

	/**
	 * 業務商品紐付一覧
	 */
	@SubapplicationScope
	public List<GoodsWorkLinkDto> selectedGoodsWorkLinkItems;
	@PageScope
	public int selectedGoodsWorkLinkIndex;

	/**
	 * 業務商品紐付対象店舗
	 */
	@SubapplicationScope
	public Integer officeCd024D4;
	/**
	 * 業務商品紐付対象店舗名
	 */
	@SubapplicationScope
	public String officeName024D4;

	/**
	 * 業務商品紐付対象店舗リストインデックス
	 */
	@SubapplicationScope
	public Integer editGoodsWork024D3Index;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;
	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma024D3Logic hmma024D3Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws IOException, Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.blnInitFlg = true;

		if(GrFile.getFnameFromUrl(this.previousViewId).equals("hmma024D4.html")){
			goodsWorkLinkFlg = "1";
		}

		if (this.selectedGoodsWorkLinkItems == null) {
			this.selectedGoodsWorkLinkItems = new ArrayList<GoodsWorkLinkDto>();
		}

		if (selectedGoodsWorkListItems == null) {
			selectedGoodsWorkListItems = new ArrayList<GoodsWorkDto>();
		}

		if (HmConst.REGISTER_ALL.equals(goodsWorkLinkFlg)) {	// 一括

			goodsGroupWorkItems = hmma024D3Logic.getGoodsGroupDtoListByTenpoGroupNo(this, tenpoGroup,
					tenpoGroupLogic.getFollowers(this.getHansokuUserDto().getCompanyCd(), tenpoGroup));

		} else {	// 店舗ごと

			goodsGroupWorkItems = hmma024D3Logic.getGoodsGroupDtoListByOfficeCd(this.getHansokuUserDto().getCompanyCd(),
					officeCd024D4);
		}

		if (null == this.goodsWorkDtoItems && goodsGroupWorkItems != null && goodsGroupWorkItems.size() > 0) {
			// 最初の商品グループを選択
			selectGoodsGroup = goodsGroupWorkItems.get(0).getGoodsGroupWork();
			// 商品一覧の取得
			this.goodsWorkDtoItems = this.hmma024D3Logic.selectGoodsBySkey(this,
					goodsGroupWorkItems.get(0).getGoodsGroupWork());
		}

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return
	 */
	public Class prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 検索一覧取得処理
	 *
	 * @param initPageFlg
	 * @param skey
	 */
	public Class doSelectGoodsGroup() {

		selectGoodsGroup = goodsGroupWorkItems.get(goodsGroupWorkIndex).getGoodsGroupWork();
		// 商品一覧の取得
		this.goodsWorkDtoItems = this.hmma024D3Logic.selectGoodsBySkey(this,
				goodsGroupWorkItems.get(goodsGroupWorkIndex).getGoodsGroupWork());

		return null;
	}

	/**
	 * 商品の選択
	 */
	public Class doSelectGoods() {

		if (isSelectedGoods()) {
			return null;
		}

		//選択済みに追加
		selectedGoodsWorkListItems.add(goodsWorkDtoItems.get(goodsWorkDtoIndex));

		return null;
	}

	/**
	 * 担当者の指名変更
	 *
	 * @return
	 */
	public Class doChangeDesignateHaUser() {
		return null;
	}

	/**
	 * 商品取消
	 *
	 * @return
	 */
	public Class doDeleteGoods() {

		// 選択済みから削除
		for (int i = 0; i < selectedGoodsWorkListItems.size(); i++) {
			if (selectedGoodsWorkListItems.get(selectedGoodsWorkListIndex).getGwGoodsWorkId().equals(selectedGoodsWorkListItems.get(i).getGwGoodsWorkId())) {
				selectedGoodsWorkListItems.remove(i);
				break;
			}
		}

		return null;
	}

	/**
	 * 設定
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",selectedGoodsWorkListItems, selectedGoodsWorkLinkItems, editGoodsWork024D3Index")
	public Class doSetUp() {

		// 遷移元画面に遷移
		Class page = null;

		selectedGoodsWorkLinkItems = goodsWorkLinkItems;

		if (HmConst.REGISTER_ALL.equals(this.goodsWorkLinkFlg)) {	// 一括
			if (this.editKbn == 0) {
				page = Hmma02401Page.class;
			} else if (this.editKbn == 1) {
				page = Hmma02403Page.class;
			}
		} else {	// 店舗ごと
			page = Hmma024D4Page.class;
		}
		return page;
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class doBack() {

		selectedGoodsWorkLinkItems = null;

		// 遷移元画面に遷移
		Class page = null;

		if (HmConst.REGISTER_ALL.equals(this.goodsWorkLinkFlg)) {	// 一括
			if (this.editKbn == null) {
				// ifを抜ける。
			} else if (this.editKbn == 0) {
				page = Hmma02401Page.class;
			} else if (this.editKbn == 1) {
				page = Hmma02403Page.class;
			}
		} else {	// 店舗ごと
			page = Hmma024D4Page.class;
		}
		return page;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 商品グループの選択
	 */
	public String getdoSelectGoodsGroupLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma024D3Form:goodsGroupWorkItems:" + goodsGroupWorkIndex
				+ ":doSelectGoodsGroup')";
	}

	/**
	 * 商品の選択
	 */
	public String getdoSelectGoodsLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma024D3Form:goodsWorkDtoItems:" + goodsWorkDtoIndex + ":doSelectGoods')";
	}

	/**
	 * 選択済みの商品グループ
	 *
	 * @return クラス名
	 */
	public String getgoodsGroupRowStyleClass() {

		if (selectGoodsGroup == null) {
			return "";
		}

		if (selectGoodsGroup.equals(this.goodsGroupWorkItems.get(this.goodsGroupWorkIndex).getGoodsGroupWork())) {
			return "itemGroupSelected";
		} else {
			return "";
		}
	}

	/**
	 * すでに選択されている商品
	 *
	 * @return
	 */
	public boolean isSelectedGoods() {

		if (selectedGoodsWorkListItems == null) {
			return false;
		}
		for (GoodsWorkDto gwDto : (List<GoodsWorkDto>) selectedGoodsWorkListItems) {
			if(goodsWorkDtoItems.get(goodsWorkDtoIndex).getGwGoodsWorkId() != null) {
				if (goodsWorkDtoItems.get(goodsWorkDtoIndex).getGwGoodsWorkId().equals(gwDto.getGwGoodsWorkId())) {
					return true;
				}
			} else if(goodsWorkDtoItems.get(goodsWorkDtoIndex).getGoodsWorkId() != null) {
				if (goodsWorkDtoItems.get(goodsWorkDtoIndex).getGoodsWorkId().equals(gwDto.getGwGoodsWorkId())) {
					return true;
				}
			}
		}

		return false;
	}

	/**
	 * 商品取消
	 *
	 * @return
	 */
	public String getdoDeleteGoodsLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma024D3Form:selectedGoodsWorkListItems:" + selectedGoodsWorkListIndex
				+ ":doDeleteGoods')";
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 商品グループ名の表示
	 *
	 * @return
	 */
	public String getGoodsGroupWorkName() {
		return goodsGroupWorkItems.get(goodsGroupWorkIndex).getGoodsGroupWorkName();
	}

	/**
	 * 商品名の表示
	 *
	 * @return
	 */
	public String getGwGoodsWorkName() {
		return goodsWorkDtoItems.get(goodsWorkDtoIndex).getGwGoodsWorkName();
	}

	/**
	 * 選択済み商品名の表示
	 *
	 * @return
	 */
	public String getSelectedGwGoodsWorkNameDsp() {
		return selectedGoodsWorkListItems.get(selectedGoodsWorkListIndex).getGwGoodsWorkName();
	}

	/**
	 * 業務商品紐付の有無
	 *
	 * @return
	 */
	public boolean isExistsSelectedgoodsWorkListItems() {

		if (selectedGoodsWorkListItems != null && selectedGoodsWorkListItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 対象店舗名の有無
	 *
	 * @return
	 */
	public boolean isExistsOfficeName() {

		if (officeName024D4 != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品名の有無
	 *
	 * @return
	 */
	public boolean isExistsGoodsName() {
		if (goodsName != null) {
			return true;
		} else {
			return false;
		}
	}
}
