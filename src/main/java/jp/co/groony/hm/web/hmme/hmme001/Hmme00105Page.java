package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.web.hmme.HmmePage;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * ECサイト － 商品カゴ画面
 *
 *  @author ikemoto
 *
 */
public class Hmme00105Page extends HmmePage {

	/**
	 * 商品オプション
	 */
	public List<BuyGoodsOptionDto> noteItems;
	public String title;
	public String element;

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/**
	 * 商品リスト
	 */
	@PageScope
	public List<BuyGoodsDto> buyGoodsDtoItems;
	@PageScope
	public int buyGoodsDtoIndex;

	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 顧客グループ金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer kgaGoodsPrice;

	/**
	 * 商品ID
	 */
	@PageScope
	public String gdsGoodsId;

	/**
	 * 数量
	 */
	@PageScope
	public Integer amount;

	/**
	 * 小計
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer subtotal;

	@PageScope
	public String notes;
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmme00105Logic hmme00105Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 */
	public Class<? extends HmmePage> initialize() throws IOException {

    	//会社コード、オフィスコードをセッションから取得
    	getCompanyParamFromSession();

		officeName = hmme00105Logic.getOfficeName(eOfficeCd);

    	//タイトル
    	titleValue = "買い物カゴ│" + officeName;

    	//画像の取得
    	hmme00105Logic.setEcProperty(this);

    	//商品情報、小計を設定
    	hmme00105Logic.initGoodsBasketDetail(eCompanyCd, eOfficeCd, getGoodsBasket());
    	buyGoodsDtoItems = hmme00105Logic.getBuyGoodsDtoList();
        subtotal = hmme00105Logic.getSubtotal();

		return null;
	}



	/**
	 * 描画前処理
	 * @return Class
	 */
	public Class<? extends HmmePage> prerender() {

    	//カテゴリリスト
    	goodsGroupDtoItems = hmme00105Logic.getGoodsGroupDtoList(this);

    	//ログインユーザ名
    	if (ecKokyakuLoginDto.getKyaName() != null) {
        	loginUserName = ecKokyakuLoginDto.getKyaName();
    	} else {
        	loginUserName = ecKokyakuLoginDto.getKyaMailAddress();
    	}

		//レイアウト情報設定
		this.setInfoForLayout();

//		List<BuyGoodsTitleDto> list = new ArrayList<BuyGoodsTitleDto>();
//		BuyGoodsTitleDto work;
//		work = new BuyGoodsTitleDto();
//		work.setTitle("タイトル１");
//		work.setElement("タイトル１内容１");
//		list.add(work);
//		work = new BuyGoodsTitleDto();
//        work.setTitle("タイトル２");
//		work.setElement("タイトル２内容２");
//		list.add(work);
//		work = new BuyGoodsTitleDto();
//        work.setTitle("タイトル３");
//		work.setElement("タイトル３内容３");
//		list.add(work);
//		work = new BuyGoodsTitleDto();
//        work.setTitle("タイトル４");
//		work.setElement("タイトル４内容４");
//		list.add(work);
//		work = new BuyGoodsTitleDto();
//        work.setTitle("タイトル５");
//		work.setElement("タイトル５内容５");
//		list.add(work);
//        noteItems = buyGoodsDtoItems.get(0).getNoteList();


		return null;
	}

	/**
	 * カゴの商品を1件削除
	 * @return
	 */
	public Class<?> doDelGoods() {

        //購入商品をDBから削除
        BuyGoodsDto buyGoodsDto = buyGoodsDtoItems.get(buyGoodsDtoIndex);
        hmme00105Logic.delGooodsFromSessionDBCart(eCompanyCd, eOfficeCd, buyGoodsDto.getGdsGoodsId(), buyGoodsDto.getAmount(), session.getId());

		buyGoodsDtoItems.remove(buyGoodsDtoIndex);
		//セッションからも削除
//		removeGoods(buyGoodsDtoIndex);
		//セッション情報再設定
		resetGoodsBasket(buyGoodsDtoItems);

		//小計の再計算
    	hmme00105Logic.initGoodsBasketDetail(eCompanyCd, eOfficeCd, getGoodsBasket());
    	buyGoodsDtoItems = hmme00105Logic.getBuyGoodsDtoList();
        subtotal = hmme00105Logic.getSubtotal();

		return null;
	}

	/**
	 * レジへ進むボタン処理
	 * @return
	 */
	public Class<?> doHmme00106() {

		//カゴを空にして戻るボタンで戻って再び注文
   		List<BuyGoodsDto> buyGoodsDtoList = getGoodsBasket();
		if (buyGoodsDtoList == null || buyGoodsDtoList.size() == 0) {
    		return Hmme00105Page.class;
		}

		return Hmme00106Page.class;
	}

	/**
	 * 削除ボタンの押下
	 * @return
	 */
	public String getDoDelGoodsLinkOnclick() {

		if (buyGoodsDtoItems != null) {

			if (this.getLayout() == null) {
				return 	"linkSubmit('hmme00105Form:buyGoodsDtoItems:" + this.buyGoodsDtoIndex + ":doDelGoods');";
			} else {
				return 	"linkSubmit('includeChildBody:hmme00105Form:buyGoodsDtoItems:" + this.buyGoodsDtoIndex + ":doDelGoods');";
			}
		} else {
			return "";
		}
	}

	/**
	 * 商品サムネイル画像
	 * @return
	 */
	public String getthumbnailImageSrc() throws IOException {

		if (buyGoodsDtoItems != null) {
			return getGoodsThumbnailImageSrc(this, buyGoodsDtoItems.get(buyGoodsDtoIndex).getThumbnailImageUrl());
		}

		return null;
	}

	/**
	 * 単価×数量
	 * @return
	 */
	@NumberConverter(pattern="#,###")
	public Integer getAmountPrice() {

		if (buyGoodsDtoItems != null) {

			return buyGoodsDtoItems.get(buyGoodsDtoIndex).getAmount() * buyGoodsDtoItems.get(buyGoodsDtoIndex).getKgaGoodsPrice();
		} else {
			return null;
		}
	}

	/**
	 * 買い物かごが空
	 */
	public boolean isEmptyBasket() {

		if (buyGoodsDtoItems == null || buyGoodsDtoItems.size() == 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		super.getLayout();

		if (this.isLayoutTemplate1()) {

			return null;

		} else if (this.isLayoutTemplate2()) {

			return HMME_LAYOUT_2_HTML;

		} else if (this.isLayoutTemplate3()) {

			return HMME_LAYOUT_3_HTML;

		} else {

			return null;
		}

	}
	/**
	 * html側で一行表示する際の内側ループでオプションタイトル＆内容のリストを返す
	 * @return noteItems
	 */
	public List<BuyGoodsOptionDto> getNoteItems() {
		return buyGoodsDtoItems.get(buyGoodsDtoIndex).getNoteList();
	}
}

