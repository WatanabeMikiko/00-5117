/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ApproachGoodsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * アプローチ商品の選択
 * @author ikemoto
 */
public class Hmma02481Page extends Hmma024Page {

	/*----------------------------------------------*/
	/* 画面表示									*/
	/*----------------------------------------------*/

	/**
	 * 商品グループリスト
	 */
	@PageScope
	public List<GoodsGroupDto> goodsGroupDtoItems;
	@PageScope
	public int goodsGroupDtoIndex;

	/**
	 * 商品一覧
	 */
	@PageScope
	public List<GoodsDto> goodsDtoItems;
	@PageScope
	public int goodsDtoIndex;

	/*----------------------------------------------*/
	/* 制御									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02401";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 選択した商品グループ
	 */
	public String selectGoodsGroup;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 選択アプローチ商品一覧
	 */
	@SubapplicationScope
	public List<GoodsDto> selected02481GoodsDtoItems;
	@PageScope
	public int selected02481GoodsDtoIndex;

	/**
	 * アプローチ商品対象店舗
	 */
	@SubapplicationScope
	public Integer officeCd02471;
	/**
	 * アプローチ商品対象店舗名
	 */
	@SubapplicationScope
	public String officeName02471;


	/**
	 * アプローチ商品対象店舗リストインデックス
	 */
	@SubapplicationScope
	public Integer editApproachGoods02471Index;

	/**
	 * 店舗ごとアプローチ商品明細リスト（バックアップ）
	 */
	@SubapplicationScope
	public List<ApproachGoodsDto> approachGoodsBackupItems;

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
	public transient Hmma02481Logic hmma02481Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.blnInitFlg = true;

		/*
		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		*/

		if (selected02481GoodsDtoItems == null) {
			selected02481GoodsDtoItems = new ArrayList<GoodsDto>();
		}

		//一括
		if (HmConst.REGISTER_ALL.equals(gdsApproachFlg)) {

			goodsGroupDtoItems = hmma02481Logic.getGoodsGroupDtoListByTenpoGroupNo(this, tenpoGroup,
					tenpoGroupLogic.getFollowers(this.getHansokuUserDto().getCompanyCd(), tenpoGroup));

		//店舗ごと
		} else {

			goodsGroupDtoItems = hmma02481Logic.getGoodsGroupDtoListByOfficeCd(this.getHansokuUserDto().getCompanyCd(), officeCd02471);
		}

		if(null == this.goodsDtoItems && goodsGroupDtoItems != null && goodsGroupDtoItems.size() > 0){
			//最初の商品グループを選択
			selectGoodsGroup = goodsGroupDtoItems.get(0).getGoodsGroup();
			// 商品一覧の取得
    		this.goodsDtoItems = this.hmma02481Logic.selectGoodsBySkey(this, goodsGroupDtoItems.get(0).getGoodsGroup());
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	public Class doSelectGoodsGroup(){

		selectGoodsGroup = goodsGroupDtoItems.get(goodsGroupDtoIndex).getGoodsGroup();
		// 商品一覧の取得
		this.goodsDtoItems = this.hmma02481Logic.selectGoodsBySkey(this, goodsGroupDtoItems.get(goodsGroupDtoIndex).getGoodsGroup());

		return null;
	}

	/**
	 * 商品の選択
	 */
	public Class doSelectGoods() {


		//選択済みに追加
		selected02481GoodsDtoItems.add(goodsDtoItems.get(goodsDtoIndex));

		return null;
	}

	/**
	 * 担当者の指名変更
	 * @return
	 */
	public Class doChangeDesignateHaUser() {
		return null;
	}

	/**
	 * 商品取消
	 * @return
	 */
	public Class doDeleteGoods() {

		//選択済みから削除
		for (int i = 0; i < selected02481GoodsDtoItems.size(); i++) {
			if (selected02481GoodsDtoItems.get(selected02481GoodsDtoIndex).getGdsGoodsId().equals(selected02481GoodsDtoItems.get(i).getGdsGoodsId())) {
				selected02481GoodsDtoItems.remove(i);
				break;
			}
		}

		return null;
	}

	/**
	 * 設定
	 * @return
	 */
	public Class doSetUp() {

		//遷移元画面に遷移
		Class page = null;

		//一括
		if (HmConst.REGISTER_ALL.equals(gdsApproachFlg)) {
    		if (this.editKbn == 0) {
    			page = Hmma02401Page.class;
    		} else if (this.editKbn == 1) {
    			page = Hmma02403Page.class;
    		}

    	//店舗ごと
		} else {

			page = Hmma02471Page.class;
		}

		return page;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class doBack() {

        selected02481GoodsDtoItems = null;

		//遷移元画面に遷移
		Class page = null;

		//一括
		if (HmConst.REGISTER_ALL.equals(gdsApproachFlg)) {
    		if (this.editKbn == null) {
    			// ifを抜ける。
    		} else if (this.editKbn == 0) {
    			page = Hmma02401Page.class;
    		} else if (this.editKbn == 1) {
    			page = Hmma02403Page.class;
    		}
    	//店舗ごと
		} else {

			page = Hmma02471Page.class;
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
		return "linkSubmit('includeChildBody:hmma02481Form:goodsGroupDtoItems:" + goodsGroupDtoIndex + ":doSelectGoodsGroup')";
	}

	/**
	 * 商品の選択
	 */
	public String getdoSelectGoodsLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma02481Form:goodsDtoItems:" + goodsDtoIndex + ":doSelectGoods')";
	}

	/**
	 * 選択済みの商品グループ
	 *
	 * @return クラス名
	 */
	public String getgoodsGroupRowStyleClass() {

		if (selectGoodsGroup == null) {
			return null;
		}

		if (selectGoodsGroup.equals(this.goodsGroupDtoItems.get(this.goodsGroupDtoIndex).getGoodsGroup())) {
			return "itemGroupSelected";
		} else {
			return null;
		}
	}

	/**
	 * すでに選択されている商品
	 * @return
	 */
	public boolean isSelectedGoods() {

		if (selected02481GoodsDtoItems == null) {
			return false;
		}
        for(GoodsDto goodsDto : (List<GoodsDto>) selected02481GoodsDtoItems) {
    		if (goodsDtoItems.get(goodsDtoIndex).getGdsGoodsId().equals(goodsDto.getGdsGoodsId())) {
    			return true;
    		}
		}

		return false;
	}

	/**
	 * 商品取消
	 * @return
	 */
	public String getdoDeleteGoodsLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma02481Form:selected02481GoodsDtoItems:" + selected02481GoodsDtoIndex + ":doDeleteGoods')";
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 商品グループ名の表示
	 *
	 * @return
	 */
	public String getgoodsGroupNameDsp() {
		return goodsGroupDtoItems.get(goodsGroupDtoIndex).getGoodsGroupName();
	}

	/**
	 * 商品名の表示
	 *
	 * @return
	 */
	public String getgdsGoodsNameDsp() {
		return goodsDtoItems.get(goodsDtoIndex).getGdsGoodsName();
	}

	/**
	 * 選択済み商品名の表示
	 *
	 * @return
	 */
	public String getselectedGdsGoodsNameDsp() {
		return selected02481GoodsDtoItems.get(selected02481GoodsDtoIndex).getGdsGoodsName();
	}

	/**
	 * 売上区分 ICON 指定 スタイル名 取得
	 * @return スタイル名
	 */
	public String getgdsSalesKbnIconStyleClass() {
		String salesKbn = this.goodsDtoItems.get(this.goodsDtoIndex).getGdsSalesKbn();

		if(HmConst.GOODS_SALES_KBN_TECH.equals(salesKbn))
			return "icoTeq";
		else
			return "icoGoods";
	}

	/**
	 * 売上区分 ICON 指定 スタイル名 取得（アプローチ商品）
	 * @return スタイル名
	 */
	public String getselectedGdsSalesKbnIconStyleClass() {
		String salesKbn = this.selected02481GoodsDtoItems.get(this.selected02481GoodsDtoIndex).getGdsSalesKbn();

		if(HmConst.GOODS_SALES_KBN_TECH.equals(salesKbn))
			return "icoTeq";
		else
			return "icoGoods";
	}

	/**
	 * アプローチ商品の有無
	 * @return
	 */
	public boolean isExistsApproachGoodsDtoItems() {

		if (selected02481GoodsDtoItems != null && selected02481GoodsDtoItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 対象店舗名の有無
	 * @return
	 */
	public boolean isExistsOfficeName() {

		if (officeName02471 != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品名の有無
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
