/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 除外店舗の選択
 *
 * @author Y.Nakagawa
 * @since 2014.07.11
 */
public class Hmma024B1Page extends Hmma024Page {

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma024_hmma024B1";

	/**
	 * 選択除外店舗一覧
	 */
	@SubapplicationScope
	public List<FormListDto> selected024B1ExcludeShopDtoItems;
	@PageScope
	public int selected024B1ExcludeShopDtoIndex;

	/**
	 * 店舗一覧
	 */
	@SubapplicationScope
	public List<FormListDto> tenpoDtoItems;
	@PageScope
	public int tenpoDtoIndex;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

	/**
	 * @return
	 */
	public Class initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.blnInitFlg = true;

		if (tenpoDtoItems == null) {
			tenpoDtoItems = new ArrayList<FormListDto>();
		}

		if (selected024B1ExcludeShopDtoItems == null) {
			selected024B1ExcludeShopDtoItems = new ArrayList<FormListDto>();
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

		tenpoDtoItems = this.tenpoGroupLogic.getTenpoGroupShortNameLis(
				this.getHansokuUserDto().getCompanyCd(),
				this.getHansokuUserDto().getHaUserId(),
				false,
				false,
				true);

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 店舗の選択
	 */
	public Class doSelectShop() {


		//選択済みに追加
		selected024B1ExcludeShopDtoItems.add(tenpoDtoItems.get(tenpoDtoIndex));

		return null;
	}

	/**
	 * 店舗取消
	 * @return
	 */
	public Class doDeleteShop() {

		//選択済みから削除
		for (int i = 0; i < selected024B1ExcludeShopDtoItems.size(); i++) {
			if (selected024B1ExcludeShopDtoItems.get(selected024B1ExcludeShopDtoIndex).getLabel().equals(selected024B1ExcludeShopDtoItems.get(i).getLabel())) {
				selected024B1ExcludeShopDtoItems.remove(i);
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

		if (HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsSalesKbn)) {
			List<GoodsWorkDetailsDto> goodsWorkDetailsList = goodsWorkDetailsDao.selectByTenpoGroupNo(Integer.valueOf(this.tenpoGroupWork));
			int idx = 0;
			for (GoodsWorkDetailsDto gdDto : goodsWorkDetailsList) {
				if (this.goodsWorkDetailsItems == null) {
					break;
				}
				for (GoodsWorkDetailsDto gdDto2 : this.goodsWorkDetailsItems) {
					if (gdDto.getOfficeCd().equals(gdDto2.getOfficeCd())) {
						goodsWorkDetailsList.set(idx, gdDto2);
						break;
					}
				}
				idx++;
			}
			this.goodsWorkDetailsItems = goodsWorkDetailsList;
		} else{
			List<GoodsDetailsDto> goodsDetailsList = goodsDetailsDao.selectByTenpoGroupNo(Integer.valueOf(this.tenpoGroup));
			int idx = 0;
			for (GoodsDetailsDto gdDto : goodsDetailsList) {
				if (this.goodsDetailsItems == null) {
					break;
				}
				for (GoodsDetailsDto gdDto2 : this.goodsDetailsItems) {
					if (gdDto.getOfficeCd().equals(gdDto2.getOfficeCd())) {
						goodsDetailsList.set(idx, gdDto2);
						break;
					}
				}
				idx++;
			}
			this.goodsDetailsItems = goodsDetailsList;
		}

		//遷移元画面に遷移
		Class page = null;

   		if (this.editKbn == 0) {
   			page = Hmma02401Page.class;
   		} else if (this.editKbn == 1) {
   			if (HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsSalesKbn)) {
   	   			page = Hmma02417Page.class;
   			} else {
   	   			page = Hmma02403Page.class;
   			}
   		}

		return page;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class doBack() {

        selected024B1ExcludeShopDtoItems = null;

		//遷移元画面に遷移
		Class page = null;

   		if (this.editKbn == null) {
   			// ifを抜ける。
   		} else if (this.editKbn == 0) {
   			page = Hmma02401Page.class;
   		} else if (this.editKbn == 1) {
   			if (HmConst.GOODS_SALES_KBN_WORK.equals(this.goodsSalesKbn)) {
   	   			page = Hmma02417Page.class;
   			} else {
   	   			page = Hmma02403Page.class;
   			}
   		}

		return page;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 店舗の選択
	 */
	public String getdoSelectShopLinkOnclick() {
		return "linkSubmit('includeChildBody:Hmma024B1Form:tenpoDtoItems:" + tenpoDtoIndex + ":doSelectShop')";
	}

	/**
	 * すでに選択されている店舗
	 * @return
	 */
	public boolean isSelectedShop() {

		if (selected024B1ExcludeShopDtoItems == null) {
			return false;
		}
        for(FormListDto formListDto : (List<FormListDto>) selected024B1ExcludeShopDtoItems) {
    		if (tenpoDtoItems.get(tenpoDtoIndex).getLabel().equals(formListDto.getLabel())) {
    			return true;
    		}
		}

		return false;
	}

	/**
	 * 商品取消
	 * @return
	 */
	public String getdoDeleteShopLinkOnclick() {
		return "linkSubmit('includeChildBody:Hmma024B1Form:selected024B1ExcludeShopDtoItems:" + selected024B1ExcludeShopDtoIndex + ":doDeleteShop')";
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 店舗名の表示
	 *
	 * @return
	 */
	public String getgdsShopNameDsp() {
		return tenpoDtoItems.get(tenpoDtoIndex).getLabel();
	}

	/**
	 * 選択済み店舗名の表示
	 *
	 * @return
	 */
	public String getselectedGdsShopNameDsp() {
		return selected024B1ExcludeShopDtoItems.get(selected024B1ExcludeShopDtoIndex).getLabel();
	}

	/**
	 * 除外店舗の有無
	 * @return
	 */
	public boolean isExistsExcludeShopDtoItems() {

		if (selected024B1ExcludeShopDtoItems != null && selected024B1ExcludeShopDtoItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}
}
